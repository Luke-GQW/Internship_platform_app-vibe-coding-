package com.internship.service.teacher.impl;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.*;
import com.internship.entity.*;
import com.internship.repository.*;
import com.internship.service.teacher.StudentManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class StudentManageServiceImpl implements StudentManageService {

    @Autowired
    private TeacherStudentRepository teacherStudentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private DailyLogRepository dailyLogRepository;

    @Autowired
    private WeeklyReportRepository weeklyReportRepository;

    @Autowired
    private InternshipRepository internshipRepository;

    @Autowired
    private JobRepository jobRepository;

    @Override
    public List<StudentBriefResponse> getMyStudents(String teacherId, String keyword) {
        System.out.println("DEBUG: getMyStudents called with teacherId=" + teacherId + ", keyword=" + keyword);
        List<TeacherStudent> relations = teacherStudentRepository.findByTeacherId(teacherId);
        System.out.println("DEBUG: Found " + relations.size() + " relations for teacherId=" + teacherId);
        for (TeacherStudent relation : relations) {
            System.out.println("DEBUG: Relation - teacherId=" + relation.getTeacherId() + ", studentId=" + relation.getStudentId());
        }
        List<String> studentNumbers = relations.stream()
                .map(TeacherStudent::getStudentId)
                .toList();
        System.out.println("DEBUG: Student Numbers: " + studentNumbers);
        
        List<Student> students;
        if (keyword != null && !keyword.isEmpty()) {
            students = studentRepository.findByStudentNumberInAndStudentNumberContainingOrNameContaining(studentNumbers, keyword, keyword);
        } else {
            students = studentRepository.findByStudentNumberIn(studentNumbers);
        }
        System.out.println("DEBUG: Found " + students.size() + " students");
        
        // 创建学生ID到关系类型的映射
        Map<String, Integer> studentRoleTypeMap = relations.stream()
                .collect(Collectors.toMap(TeacherStudent::getStudentId, TeacherStudent::getRoleType, (existing, replacement) -> existing));
        
        List<StudentBriefResponse> result = students.stream()
                .map(student -> {
                    StudentBriefResponse response = toBriefResponse(student);
                    // 设置关系类型
                    Integer roleType = studentRoleTypeMap.get(student.getStudentNumber());
                    response.setRoleType(roleType);
                    System.out.println("DEBUG: Student " + student.getStudentNumber() + " roleType=" + roleType);
                    // 获取学生的实习状态
                    Internship internship = internshipRepository.findByStudentId(student.getId()).orElse(null);
                    if (internship != null) {
                        response.setInternshipStatus(internship.getStatus());
                        // 获取实习岗位名称
                        Long jobId = internship.getJobId();
                        if (jobId != null) {
                            Job job = jobRepository.findById(jobId).orElse(null);
                            if (job != null) {
                                response.setJobName(job.getTitle());
                            }
                        }
                    }
                    return response;
                })
                .collect(Collectors.toList());
        System.out.println("DEBUG: Returning " + result.size() + " students");
        return result;
    }

    @Override
    public PageResult<DailyLogResponse> getStudentDailyLogs(Long studentId, PageQuery pageRequest, String teacherId) {
        // 校验权限：教师是否有权查看该学生
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("学生不存在"));
        if (!teacherStudentRepository.findByTeacherIdAndStudentId(teacherId, student.getStudentNumber()).isPresent()) {
            throw new RuntimeException("无权查看该学生日志");
        }
        Pageable pageable = pageRequest.toPageable();
        Page<DailyLog> page = dailyLogRepository.findByStudentId(studentId, pageable);
        Page<DailyLogResponse> dtoPage = page.map(this::toDailyLogResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public PageResult<WeeklyReportResponse> getStudentWeeklyReports(Long studentId, PageQuery pageRequest, String teacherId) {
        // 校验权限
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("学生不存在"));
        if (!teacherStudentRepository.findByTeacherIdAndStudentId(teacherId, student.getStudentNumber()).isPresent()) {
            throw new RuntimeException("无权查看该学生周报");
        }
        // 需要先获取实习ID
        Internship internship = internshipRepository.findByStudentId(studentId)
                .orElseThrow(() -> new RuntimeException("该学生未开始实习"));
        Pageable pageable = pageRequest.toPageable();
        Page<WeeklyReport> page = weeklyReportRepository.findByInternshipId(internship.getId(), pageable);
        Page<WeeklyReportResponse> dtoPage = page.map(this::toWeeklyReportResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public DailyLogResponse getDailyLogDetail(Long studentId, Long logId, String teacherId) {
        // 校验权限
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("学生不存在"));
        if (!teacherStudentRepository.findByTeacherIdAndStudentId(teacherId, student.getStudentNumber()).isPresent()) {
            throw new RuntimeException("无权查看该学生日志");
        }
        DailyLog log = dailyLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("日志不存在"));
        if (!log.getStudentId().equals(studentId)) {
            throw new RuntimeException("日志不属于该学生");
        }
        return toDailyLogResponse(log);
    }

    @Override
    public WeeklyReportResponse getWeeklyReportDetail(Long studentId, Long reportId, String teacherId) {
        // 校验权限
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("学生不存在"));
        if (!teacherStudentRepository.findByTeacherIdAndStudentId(teacherId, student.getStudentNumber()).isPresent()) {
            throw new RuntimeException("无权查看该学生周报");
        }
        WeeklyReport report = weeklyReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("周报不存在"));
        // 可进一步校验是否属于该学生（通过实习）
        return toWeeklyReportResponse(report);
    }

    private StudentBriefResponse toBriefResponse(Student student) {
        return StudentBriefResponse.builder()
                .id(student.getId())
                .studentNumber(student.getStudentNumber())
                .name(student.getName())
                .phone(student.getPhone())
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
