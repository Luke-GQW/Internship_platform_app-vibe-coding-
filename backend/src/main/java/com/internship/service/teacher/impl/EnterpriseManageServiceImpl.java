package com.internship.service.teacher.impl;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.EnterpriseBriefResponse;
import com.internship.dto.response.EnterpriseDetailResponse;
import com.internship.dto.response.PageResult;
import com.internship.entity.Enterprise;
import com.internship.entity.EnterpriseMentor;
import com.internship.repository.EnterpriseMentorRepository;
import com.internship.repository.EnterpriseRepository;
import com.internship.service.teacher.EnterpriseManageService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class EnterpriseManageServiceImpl implements EnterpriseManageService {

    @Autowired
    private EnterpriseRepository enterpriseRepository;

    @Autowired
    private EnterpriseMentorRepository mentorRepository;

    @Override
    public PageResult<EnterpriseBriefResponse> getPendingEnterprises(PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<Enterprise> page = enterpriseRepository.findByStatus(0, pageable);
        Page<EnterpriseBriefResponse> dtoPage = page.map(this::toBriefResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public EnterpriseDetailResponse getEnterpriseDetail(Long enterpriseId) {
        Enterprise enterprise = enterpriseRepository.findById(enterpriseId)
                .orElseThrow(() -> new RuntimeException("企业不存在"));
        return toDetailResponse(enterprise);
    }

    @Override
    @Transactional
    public void approveEnterprise(Long enterpriseId, Long teacherId) {
        Enterprise enterprise = enterpriseRepository.findById(enterpriseId)
                .orElseThrow(() -> new RuntimeException("企业不存在"));
        enterprise.setStatus(1);
        enterprise.setReviewedAt(LocalDateTime.now());
        enterprise.setReviewerId(teacherId);
        enterpriseRepository.save(enterprise);
        
        // 企业审核通过后，启用该企业的所有导师账号
        List<EnterpriseMentor> mentors = mentorRepository.findByEnterpriseId(enterpriseId);
        for (EnterpriseMentor mentor : mentors) {
            mentor.setStatus(1);
            mentorRepository.save(mentor);
        }
    }

    @Override
    @Transactional
    public void rejectEnterprise(Long enterpriseId, Long teacherId, String reason) {
        Enterprise enterprise = enterpriseRepository.findById(enterpriseId)
                .orElseThrow(() -> new RuntimeException("企业不存在"));
        enterprise.setStatus(2);
        enterprise.setRejectReason(reason);
        enterprise.setReviewedAt(LocalDateTime.now());
        enterprise.setReviewerId(teacherId);
        enterpriseRepository.save(enterprise);
        
        // 企业审核拒绝后，禁用该企业的所有导师账号
        List<EnterpriseMentor> mentors = mentorRepository.findByEnterpriseId(enterpriseId);
        for (EnterpriseMentor mentor : mentors) {
            mentor.setStatus(0);
            mentorRepository.save(mentor);
        }
    }

    @Override
    public PageResult<EnterpriseBriefResponse> getAllEnterprises(Integer status, PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<Enterprise> page;
        if (status != null) {
            page = enterpriseRepository.findByStatus(status, pageable);
        } else {
            page = enterpriseRepository.findAll(pageable);
        }
        Page<EnterpriseBriefResponse> dtoPage = page.map(this::toBriefResponse);
        return PageResult.fromPage(dtoPage);
    }

    private EnterpriseBriefResponse toBriefResponse(Enterprise enterprise) {
        return EnterpriseBriefResponse.builder()
                .id(enterprise.getId())
                .name(enterprise.getCompanyName())
                .contact(enterprise.getContactName())
                .phone(enterprise.getContactPhone())
                .status(enterprise.getStatus())
                .createTime(enterprise.getCreatedAt())
                .build();
    }

    private EnterpriseDetailResponse toDetailResponse(Enterprise enterprise) {
        return EnterpriseDetailResponse.builder()
                .id(enterprise.getId())
                .name(enterprise.getCompanyName())
                .industry(enterprise.getIndustry())
                .scale(enterprise.getScale())
                .contact(enterprise.getContactName())
                .phone(enterprise.getContactPhone())
                .email(enterprise.getContactEmail())
                .status(enterprise.getStatus())
                .rejectReason(enterprise.getRejectReason())
                .createTime(enterprise.getCreatedAt())
                .auditTime(enterprise.getReviewedAt())
                .build();
    }
}