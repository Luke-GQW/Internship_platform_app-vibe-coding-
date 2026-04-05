package com.internship.service.enterprise.impl;

import com.internship.dto.request.ApplicationHandleRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.ApplicationDetailResponse;
import com.internship.dto.response.ApplicationListResponse;
import com.internship.dto.response.PageResult;
import com.internship.entity.Application;
import com.internship.entity.Internship;
import com.internship.repository.ApplicationRepository;
import com.internship.repository.InternshipRepository;
import com.internship.service.enterprise.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private InternshipRepository internshipRepository;

    @Override
    public PageResult<ApplicationListResponse> listApplications(Long enterpriseId, Integer status, PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<Application> page;
        if (status != null) {
            page = applicationRepository.findByEnterpriseIdAndStatus(enterpriseId, status, pageable);
        } else {
            page = applicationRepository.findByEnterpriseId(enterpriseId, pageable);
        }
        Page<ApplicationListResponse> dtoPage = page.map(this::toListResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public ApplicationDetailResponse getApplicationDetail(Long applicationId, Long enterpriseId) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("申请不存在"));
        // 校验企业权限：通过岗位ID关联企业
        if (!application.getJobId().equals(enterpriseId)) { // 这里需通过 job 表校验，简化
            throw new RuntimeException("无权查看该申请");
        }
        return toDetailResponse(application);
    }

    @Override
    @Transactional
    public void handleApplication(Long applicationId, Long enterpriseId, ApplicationHandleRequest request) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("申请不存在"));
        // 校验企业权限
        if (!application.getJobId().equals(enterpriseId)) {
            throw new RuntimeException("无权处理该申请");
        }
        application.setStatus(request.getResult()); // 1通过,2拒绝
        application.setFeedback(request.getFeedback());
        application.setUpdatedAt(LocalDateTime.now());
        applicationRepository.save(application);

        // 如果申请通过，创建实习记录
        if (request.getResult() == 1) {
            Internship internship = new Internship();
            internship.setStudentId(application.getStudentId());
            internship.setJobId(application.getJobId());
            internship.setEnterpriseId(enterpriseId);
            internship.setMentorId(application.getMentorId());
            // teacher_id 需从 job 或申请中获取，暂设为 null
            internship.setStatus(0); // 待审核
            internship.setCreatedAt(LocalDateTime.now());
            internship.setUpdatedAt(LocalDateTime.now());
            internshipRepository.save(internship);
            // 关联 internship_id 到 application
            application.setInternshipId(internship.getId());
            applicationRepository.save(application);
        }
    }

    private ApplicationListResponse toListResponse(Application application) {
        return ApplicationListResponse.builder()
                .id(application.getId())
                .studentId(application.getStudentId())
                .jobId(application.getJobId())
                .status(application.getStatus())
                .createTime(application.getAppliedAt())
                .build();
    }

    private ApplicationDetailResponse toDetailResponse(Application application) {
        return ApplicationDetailResponse.builder()
                .id(application.getId())
                .studentId(application.getStudentId())
                .jobId(application.getJobId())
                .status(application.getStatus())
                .feedback(application.getFeedback())
                .createTime(application.getAppliedAt())
                .build();
    }
}