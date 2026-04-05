package com.internship.service.teacher.impl;

import com.internship.dto.request.ReviewRequest;
import com.internship.dto.response.ReviewRecordResponse;
import com.internship.entity.*;
import com.internship.repository.*;
import com.internship.service.teacher.ReviewService;
import com.internship.service.teacher.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private EnterpriseRepository enterpriseRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private InternshipRepository internshipRepository;

    @Autowired
    private EnterpriseMentorRepository enterpriseMentorRepository;

    @Autowired
    private ReviewRecordRepository reviewRecordRepository;

    @Autowired
    private TaskService taskService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void reviewMaterial(Long materialId, Long teacherId, ReviewRequest request) {
        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new RuntimeException("材料不存在"));

        // 更新材料状态
        material.setStatus(request.getResult() == 1 ? 1 : 2);
        if (request.getResult() == 2) {
            material.setRejectReason(request.getComment());
        }
        material.setUpdatedAt(LocalDateTime.now());
        materialRepository.save(material);

        // 记录审核记录
        saveReviewRecord(2, materialId, teacherId, request.getResult(), request.getComment());

        // 生成教师待办（可选，如材料被拒绝通知学生等）
        // 这里示例生成一个待办任务给相关教师（如需要可通知其他教师）
    }

    @Override
    @Transactional
    public void reviewEnterprise(Long enterpriseId, Long teacherId, ReviewRequest request) {
        Enterprise enterprise = enterpriseRepository.findById(enterpriseId)
                .orElseThrow(() -> new RuntimeException("企业不存在"));

        enterprise.setStatus(request.getResult() == 1 ? 1 : 2);
        if (request.getResult() == 2) {
            enterprise.setRejectReason(request.getComment());
        }
        enterprise.setReviewedAt(LocalDateTime.now());
        enterprise.setReviewerId(teacherId);
        enterpriseRepository.save(enterprise);

        // 企业审核通过后，启用该企业的所有导师账号
        if (request.getResult() == 1) {
            List<EnterpriseMentor> mentors = enterpriseMentorRepository.findByEnterpriseId(enterpriseId);
            for (EnterpriseMentor mentor : mentors) {
                mentor.setStatus(1);
                enterpriseMentorRepository.save(mentor);
            }
        }

        saveReviewRecord(4, enterpriseId, teacherId, request.getResult(), request.getComment());
    }

    @Override
    @Transactional
    public void reviewJob(Long jobId, Long teacherId, ReviewRequest request) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("岗位不存在"));

        job.setStatus(request.getResult() == 1 ? 1 : 2);
        job.setUpdatedAt(LocalDateTime.now());
        jobRepository.save(job);

        saveReviewRecord(3, jobId, teacherId, request.getResult(), request.getComment());
    }

    @Override
    @Transactional
    public void reviewInternship(Long internshipId, Long teacherId, ReviewRequest request) {
        Internship internship = internshipRepository.findById(internshipId)
                .orElseThrow(() -> new RuntimeException("实习信息不存在"));

        // 更新实习状态
        internship.setStatus(request.getResult() == 1 ? 1 : 3); // 1进行中，3驳回
        if (request.getResult() == 3) {
            internship.setAuditComment(request.getComment());
        }
        internship.setTeacherId(teacherId);
        internship.setUpdatedAt(LocalDateTime.now());
        internshipRepository.save(internship);

        // 记录审核记录
        saveReviewRecord(5, internshipId, teacherId, request.getResult(), request.getComment());

        // 如果审核通过，检查并创建企业用户
        if (request.getResult() == 1) {
            // 获取实习信息中的企业和导师信息
            Long enterpriseId = internship.getEnterpriseId();
            Long mentorId = internship.getMentorId();

            // 只有当企业ID不为null时，才检查并创建企业用户
            if (enterpriseId != null) {
                // 检查是否已存在该企业的用户
                List<EnterpriseMentor> existingMentors = enterpriseMentorRepository.findByEnterpriseId(enterpriseId);
                if (existingMentors.isEmpty()) {
                    // 获取企业信息
                    Enterprise enterprise = enterpriseRepository.findById(enterpriseId)
                            .orElseThrow(() -> new RuntimeException("企业不存在"));

                    // 使用企业联系人的联系方式作为用户名
                    String contactPhone = enterprise.getContactPhone();
                    String contactEmail = enterprise.getContactEmail();
                    String username = contactPhone != null ? contactPhone : contactEmail;

                    if (username != null) {
                        // 检查用户名是否已存在
                        if (!enterpriseMentorRepository.findByUsername(username).isPresent()) {
                            // 创建企业导师账号
                            EnterpriseMentor mentor = new EnterpriseMentor();
                            mentor.setEnterpriseId(enterpriseId);
                            mentor.setUsername(username);
                            // 密码设置为联系方式的后四位
                            String password = username.length() >= 4 ? username.substring(username.length() - 4) : username;
                            mentor.setPassword(passwordEncoder.encode(password));
                            mentor.setName(enterprise.getContactName());
                            mentor.setTitle("企业管理员");
                            mentor.setContactPhone(contactPhone);
                            mentor.setContactEmail(contactEmail);
                            mentor.setStatus(1); // 启用状态
                            mentor.setCreatedAt(LocalDateTime.now());
                            mentor.setUpdatedAt(LocalDateTime.now());
                            enterpriseMentorRepository.save(mentor);
                        }
                    }
                }
            }
        }
    }

    @Override
    public Map<String, List<?>> getPendingList(Long teacherId) {
        // 实际业务中需根据教师权限获取待审核项，这里简化返回所有待审核
        Map<String, List<?>> pendingMap = new HashMap<>();
        pendingMap.put("materials", materialRepository.findByStatus(0));
        pendingMap.put("enterprises", enterpriseRepository.findByStatus(0, org.springframework.data.domain.PageRequest.of(0, 100)).getContent());
        pendingMap.put("jobs", jobRepository.findByStatus(0, org.springframework.data.domain.PageRequest.of(0, 100)).getContent());
        pendingMap.put("internships", internshipRepository.findByStatus(0));
        return pendingMap;
    }

    @Override
    public List<Map<String, Object>> getPendingListByType(Long teacherId, Integer type) {
        List<Map<String, Object>> result = new ArrayList<>();
        switch (type) {
            case 1:
                List<Internship> internships = internshipRepository.findByStatus(0);
                for (Internship internship : internships) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", internship.getId());
                    map.put("businessType", 1);
                    map.put("studentName", "学生"); // 实际业务中应从学生表获取
                    map.put("createdAt", internship.getCreatedAt());
                    result.add(map);
                }
                break;
            case 2:
                List<Material> materials = materialRepository.findByStatus(0);
                for (Material material : materials) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", material.getId());
                    map.put("businessType", 2);
                    map.put("materialType", material.getType());
                    map.put("version", material.getVersion());
                    map.put("createdAt", material.getCreatedAt());
                    result.add(map);
                }
                break;
            case 3:
                List<Job> jobs = jobRepository.findByStatus(0, org.springframework.data.domain.PageRequest.of(0, 100)).getContent();
                for (Job job : jobs) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", job.getId());
                    map.put("businessType", 3);
                    map.put("jobTitle", job.getTitle());
                    map.put("headcount", job.getHeadcount());
                    map.put("deadline", job.getDeadline());
                    result.add(map);
                }
                break;
            case 4:
                List<Enterprise> enterprises = enterpriseRepository.findByStatus(0, org.springframework.data.domain.PageRequest.of(0, 100)).getContent();
                for (Enterprise enterprise : enterprises) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", enterprise.getId());
                    map.put("businessType", 4);
                    map.put("companyName", enterprise.getCompanyName());
                    map.put("contactName", enterprise.getContactName());
                    map.put("contactPhone", enterprise.getContactPhone());
                    map.put("contactEmail", enterprise.getContactEmail());
                    map.put("createdAt", enterprise.getCreatedAt());
                    result.add(map);
                }
                break;
            default:
                break;
        }
        return result;
    }

    @Override
    public List<ReviewRecordResponse> getReviewHistory(Integer businessType, Long businessId) {
        List<ReviewRecord> records = reviewRecordRepository.findByBusinessTypeAndBusinessId(businessType, businessId);
        return records.stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<Map<String, Object>> getAllReviewHistory(Long teacherId) {
        List<ReviewRecord> records = reviewRecordRepository.findAll();
        List<Map<String, Object>> result = new ArrayList<>();
        for (ReviewRecord record : records) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", record.getId());
            map.put("businessType", record.getBusinessType());
            map.put("businessId", record.getBusinessId());
            map.put("result", record.getResult());
            map.put("comment", record.getComment());
            map.put("createdAt", record.getCreatedAt());
            // 根据业务类型获取相关信息
            switch (record.getBusinessType()) {
                case 1:
                    // 实习
                    Internship internship = internshipRepository.findById(record.getBusinessId()).orElse(null);
                    if (internship != null) {
                        map.put("studentName", "学生"); // 实际业务中应从学生表获取
                    }
                    break;
                case 2:
                    // 材料
                    Material material = materialRepository.findById(record.getBusinessId()).orElse(null);
                    if (material != null) {
                        map.put("materialType", material.getType());
                    }
                    break;
                case 3:
                    // 岗位
                    Job job = jobRepository.findById(record.getBusinessId()).orElse(null);
                    if (job != null) {
                        map.put("jobTitle", job.getTitle());
                    }
                    break;
                case 4:
                    // 企业
                    Enterprise enterprise = enterpriseRepository.findById(record.getBusinessId()).orElse(null);
                    if (enterprise != null) {
                        map.put("companyName", enterprise.getCompanyName());
                        map.put("contactName", enterprise.getContactName());
                        map.put("contactPhone", enterprise.getContactPhone());
                        map.put("contactEmail", enterprise.getContactEmail());
                    }
                    break;
                default:
                    break;
            }
            result.add(map);
        }
        return result;
    }

    private void saveReviewRecord(Integer businessType, Long businessId, Long reviewerId, Integer result, String comment) {
        ReviewRecord record = new ReviewRecord();
        record.setBusinessType(businessType);
        record.setBusinessId(businessId);
        record.setReviewerId(reviewerId);
        record.setResult(result);
        record.setComment(comment);
        record.setCreatedAt(LocalDateTime.now());
        reviewRecordRepository.save(record);
    }

    private ReviewRecordResponse toResponse(ReviewRecord record) {
        return ReviewRecordResponse.builder()
                .id(record.getId())
                .businessType(record.getBusinessType())
                .businessId(record.getBusinessId())
                .result(record.getResult())
                .comment(record.getComment())
                .createdAt(record.getCreatedAt())
                .build();
    }
}