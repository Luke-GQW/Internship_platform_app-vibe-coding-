package com.internship.service.enterprise.impl;

import com.internship.dto.request.EvaluationRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.*;
import com.internship.entity.*;
import com.internship.repository.*;
import com.internship.service.enterprise.StudentEvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentEvaluationServiceImpl implements StudentEvaluationService {

    @Autowired
    private InternshipRepository internshipRepository;

    @Autowired
    private EnterpriseAssessmentRepository enterpriseAssessmentRepository;

    @Autowired
    private DailyLogRepository dailyLogRepository;

    @Autowired
    private WeeklyReportRepository weeklyReportRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<StudentBriefResponse> getMyStudents(Long enterpriseId) {
        // 获取该企业下所有进行中的实习学生
        List<Internship> internships = internshipRepository.findByEnterpriseId(enterpriseId);
        List<Long> studentIds = internships.stream()
                .map(Internship::getStudentId)
                .collect(Collectors.toList());
        List<Student> students = studentRepository.findAllById(studentIds);
        return students.stream()
                .map(this::toStudentBriefResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PageResult<DailyLogResponse> getStudentDailyLogs(Long studentId, Long enterpriseId, PageQuery pageRequest) {
        // 校验学生是否属于该企业
        if (!isStudentBelongToEnterprise(studentId, enterpriseId)) {
            throw new RuntimeException("该学生不属于本企业");
        }
        Pageable pageable = pageRequest.toPageable();
        Page<DailyLog> page = dailyLogRepository.findByStudentId(studentId, pageable);
        Page<DailyLogResponse> dtoPage = page.map(this::toDailyLogResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public PageResult<WeeklyReportResponse> getStudentWeeklyReports(Long studentId, Long enterpriseId, PageQuery pageRequest) {
        if (!isStudentBelongToEnterprise(studentId, enterpriseId)) {
            throw new RuntimeException("该学生不属于本企业");
        }
        Internship internship = internshipRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("该学生未实习"));
        Pageable pageable = pageRequest.toPageable();
        Page<WeeklyReport> page = weeklyReportRepository.findByInternshipId(internship.getId(), pageable);
        Page<WeeklyReportResponse> dtoPage = page.map(this::toWeeklyReportResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public DailyLogResponse getDailyLogDetail(Long logId, Long enterpriseId) {
        DailyLog log = dailyLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("日志不存在"));
        if (!isStudentBelongToEnterprise(log.getStudentId(), enterpriseId)) {
            throw new RuntimeException("无权查看此日志");
        }
        return toDailyLogResponse(log);
    }

    @Override
    public WeeklyReportResponse getWeeklyReportDetail(Long reportId, Long enterpriseId) {
        WeeklyReport report = weeklyReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("周报不存在"));
        // 通过实习ID获取学生ID，再校验企业权限
        Internship internship = internshipRepository.findById(report.getInternshipId())
                .orElseThrow(() -> new RuntimeException("实习不存在"));
        if (!isStudentBelongToEnterprise(internship.getStudentId(), enterpriseId)) {
            throw new RuntimeException("无权查看此周报");
        }
        return toWeeklyReportResponse(report);
    }

    @Override
    @Transactional
    public void evaluateStudent(Long studentId, Long enterpriseId, EvaluationRequest request) {
        // 获取学生的实习
        Internship internship = internshipRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("该学生未实习"));
        if (!internship.getEnterpriseId().equals(enterpriseId)) {
            throw new RuntimeException("无权评价该学生");
        }

        // 创建或更新企业评价
        EnterpriseAssessment assessment = enterpriseAssessmentRepository.findByInternshipId(internship.getId())
                .orElse(new EnterpriseAssessment());
        assessment.setInternshipId(internship.getId());
        assessment.setEnterpriseId(enterpriseId);
        assessment.setMentorId(request.getMentorId()); // 可选
        assessment.setScore(request.getScore());
        assessment.setContentText(request.getComment());
        // 版本管理：如果有旧版本，版本号+1
        if (assessment.getVersion() == null) {
            assessment.setVersion(1);
        } else {
            assessment.setVersion(assessment.getVersion() + 1);
        }
        assessment.setStatus(1); // 已提交
        assessment.setLastEditor(1); // 1企业
        assessment.setCreatedAt(LocalDateTime.now());
        enterpriseAssessmentRepository.save(assessment);
    }

    // 辅助方法：检查学生是否属于该企业（通过实习表）
    private boolean isStudentBelongToEnterprise(Long studentId, Long enterpriseId) {
        return internshipRepository.findByStudentId(studentId)
                .map(i -> i.getEnterpriseId().equals(enterpriseId))
                .orElse(false);
    }

    private StudentBriefResponse toStudentBriefResponse(Student student) {
        return StudentBriefResponse.builder()
                .id(student.getId())
                .studentNumber(student.getStudentNumber())
                .name(student.getName())
                .build();
    }

    private DailyLogResponse toDailyLogResponse(DailyLog log) {
        return DailyLogResponse.builder()
                .id(log.getId())
                .logDate(log.getLogDate())
                .workContent(log.getWorkContent())
                .skillApply(log.getSkillApply())
                .problemSolution(log.getProblemSolution())
                .reflection(log.getReflection())
                .attachment(log.getAttachment())
                .status(log.getStatus())
                .createdAt(log.getCreatedAt())
                .build();
    }

    private WeeklyReportResponse toWeeklyReportResponse(WeeklyReport report) {
        return WeeklyReportResponse.builder()
                .id(report.getId())
                .weekStartDate(report.getWeekStartDate())
                .weekEndDate(report.getWeekEndDate())
                .summaryText(report.getSummaryText())
                .status(report.getStatus())
                .createdAt(report.getCreatedAt())
                .build();
    }
}