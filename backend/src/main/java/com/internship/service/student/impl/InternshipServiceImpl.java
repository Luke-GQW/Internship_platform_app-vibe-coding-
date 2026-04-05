package com.internship.service.student.impl;

import com.internship.dto.request.InternshipInfoRequest;
import com.internship.dto.response.InternshipDetailResponse;
import com.internship.entity.Internship;
import com.internship.repository.InternshipRepository;
import com.internship.service.student.InternshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class InternshipServiceImpl implements InternshipService {

    @Autowired
    private InternshipRepository internshipRepository;

    @Override
    @Transactional
    public void fillInternshipInfo(Long studentId, InternshipInfoRequest request) {
        Optional<Internship> existing = internshipRepository.findByStudentId(studentId);
        Internship internship = existing.orElseGet(Internship::new);
        internship.setStudentId(studentId);
        internship.setEnterpriseId(request.getEnterpriseId());
        internship.setJobId(request.getJobId());
        internship.setMentorId(request.getMentorId());
        internship.setStartDate(request.getStartDate());
        internship.setEndDate(request.getEndDate());
        // 其他字段如 status 可设置初始值
        if (existing.isEmpty()) {
            internship.setStatus(0); // 待审核
        }
        internshipRepository.save(internship);
    }

    @Override
    public InternshipDetailResponse getInternshipDetail(Long studentId) {
        return internshipRepository.findByStudentId(studentId)
                .map(internship -> InternshipDetailResponse.builder()
                        .id(internship.getId())
                        .studentId(internship.getStudentId())
                        .enterpriseId(internship.getEnterpriseId())
                        .jobId(internship.getJobId())
                        .mentorId(internship.getMentorId())
                        .teacherId(internship.getTeacherId())
                        .status(internship.getStatus())
                        .startDate(internship.getStartDate())
                        .endDate(internship.getEndDate())
                        .finalScore(internship.getFinalScore())
                        .build())
                .orElse(null);
    }

    @Override
    public Integer getInternshipStatus(Long studentId) {
        return internshipRepository.findByStudentId(studentId)
                .map(Internship::getStatus)
                .orElse(null);
    }
}