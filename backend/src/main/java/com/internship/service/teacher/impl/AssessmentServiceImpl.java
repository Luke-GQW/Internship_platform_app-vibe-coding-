package com.internship.service.teacher.impl;

import com.internship.dto.request.AssessmentRequest;
import com.internship.dto.response.AssessmentResponse;
import com.internship.dto.response.StudentBriefResponse;
import com.internship.entity.*;
import com.internship.repository.*;
import com.internship.service.teacher.AssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssessmentServiceImpl implements AssessmentService {

    @Autowired
    private InternshipRepository internshipRepository;

    @Autowired
    private TeacherAssessmentRepository teacherAssessmentRepository;

    @Autowired
    private TeacherStudentRepository teacherStudentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    @Transactional
    public void assessStudent(Long internshipId, String teacherId, AssessmentRequest request) {
        Internship internship = internshipRepository.findById(internshipId)
                .orElseThrow(() -> new RuntimeException("实习不存在"));

        // 检查教师是否有权评定该学生
        Student student = studentRepository.findById(internship.getStudentId()).orElseThrow(() -> new RuntimeException("学生不存在"));
        if (!teacherStudentRepository.findByTeacherIdAndStudentId(teacherId, student.getStudentNumber()).isPresent()) {
            throw new RuntimeException("无权评定该学生");
        }

        TeacherAssessment assessment = teacherAssessmentRepository.findByInternshipId(internshipId)
                .orElse(new TeacherAssessment());
        assessment.setInternshipId(internshipId);
        assessment.setTeacherId(teacherId);
        assessment.setScore(BigDecimal.valueOf(request.getScore()));
        assessment.setComment(request.getContent());
        assessment.setCreatedAt(java.time.LocalDateTime.now());
        teacherAssessmentRepository.save(assessment);

        // 如果同时存在企业评价，可计算最终成绩（示例逻辑：教师与企业评分各占50%）
        // 实际业务可自行定义
        // 此处仅更新 final_score 字段（可选）
        // internship.setFinalScore(calculateFinalScore(internshipId));
        // internshipRepository.save(internship);
    }

    @Override
    public AssessmentResponse getAssessment(Long internshipId, String teacherId) {
        TeacherAssessment assessment = teacherAssessmentRepository.findByInternshipId(internshipId)
                .orElseThrow(() -> new RuntimeException("未找到评定记录"));
        return AssessmentResponse.builder()
                .id(assessment.getId())
                .score(assessment.getScore().intValue())
                .content(assessment.getComment())
                .createTime(assessment.getCreatedAt())
                .build();
    }

    @Override
    public List<StudentBriefResponse> getStudentsNeedAssessment(String teacherId) {
        // 获取教师所指导学生中，实习状态为进行中且未评定的学生
        List<TeacherStudent> relations = teacherStudentRepository.findByTeacherId(teacherId);
        List<String> studentNumbers = relations.stream()
                .map(TeacherStudent::getStudentId)
                .toList();

        List<Student> students = studentRepository.findByStudentNumberIn(studentNumbers);
        // 过滤出未评定的（例如没有教师评价记录）
        return students.stream()
                .filter(s -> {
                    Internship internship = internshipRepository.findByStudentId(s.getId()).orElse(null);
                    if (internship == null) return false;
                    return !teacherAssessmentRepository.findByInternshipId(internship.getId()).isPresent();
                })
                .map(this::toBriefResponse)
                .collect(Collectors.toList());
    }

    private StudentBriefResponse toBriefResponse(Student student) {
        return StudentBriefResponse.builder()
                .id(student.getId())
                .studentNumber(student.getStudentNumber())
                .name(student.getName())
                .build();
    }
}