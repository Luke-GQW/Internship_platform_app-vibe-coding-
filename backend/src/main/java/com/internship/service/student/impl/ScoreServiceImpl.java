package com.internship.service.student.impl;

import com.internship.dto.response.ScoreResponse;
import com.internship.entity.EnterpriseAssessment;
import com.internship.entity.Internship;
import com.internship.entity.TeacherAssessment;
import com.internship.repository.EnterpriseAssessmentRepository;
import com.internship.repository.InternshipRepository;
import com.internship.repository.TeacherAssessmentRepository;
import com.internship.service.student.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ScoreServiceImpl implements ScoreService {

    @Autowired
    private InternshipRepository internshipRepository;

    @Autowired
    private EnterpriseAssessmentRepository enterpriseAssessmentRepository;

    @Autowired
    private TeacherAssessmentRepository teacherAssessmentRepository;

    @Override
    public ScoreResponse getFinalScore(Long studentId) {
        Internship internship = internshipRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("未找到实习信息"));
        BigDecimal finalScore = internship.getFinalScore();
        return ScoreResponse.builder()
                .finalScore(finalScore)
                .build();
    }

    @Override
    public ScoreResponse getAssessments(Long studentId) {
        Internship internship = internshipRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("未找到实习信息"));
        EnterpriseAssessment enterprise = enterpriseAssessmentRepository.findByInternshipId(internship.getId())
                .orElse(null);
        TeacherAssessment teacher = teacherAssessmentRepository.findByInternshipId(internship.getId())
                .orElse(null);
        return ScoreResponse.builder()
                .enterpriseScore(enterprise != null ? enterprise.getScore() : null)
                .enterpriseComment(enterprise != null ? enterprise.getContentText() : null)
                .teacherScore(teacher != null ? teacher.getScore() : null)
                .teacherComment(teacher != null ? teacher.getComment() : null)
                .build();
    }
}