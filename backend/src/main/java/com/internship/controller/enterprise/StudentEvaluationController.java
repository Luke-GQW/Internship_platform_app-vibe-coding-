package com.internship.controller.enterprise;

import com.internship.dto.request.EvaluationRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.DailyLogResponse;
import com.internship.dto.response.PageResult;
import com.internship.dto.response.StudentBriefResponse;
import com.internship.dto.response.WeeklyReportResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.enterprise.StudentEvaluationService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/enterprise/evaluation")
@PreAuthorize("hasRole('ENTERPRISE')")
@Tag(name = "学生评价接口", description = "查看学生日志/周报，对学生进行评价")
public class StudentEvaluationController {

    @Autowired
    private StudentEvaluationService studentEvaluationService;

    // 获取企业下所有实习学生列�?    @GetMapping("/students")
    @Operation(summary = "获取本企业实习学生列表")
    public Result<List<StudentBriefResponse>> getMyStudents(@AuthenticationPrincipal UserDetailsImpl user) {
        List<StudentBriefResponse> students = studentEvaluationService.getMyStudents(user.getId());
        return Result.success(students);
    }

    // 获取某个学生的日志列�?    @GetMapping("/student/{studentId}/daily-logs")
    @Operation(summary = "获取学生的实习日志列表")
    public Result<PageResult<DailyLogResponse>> getStudentDailyLogs(@PathVariable Long studentId,
                                                                    @Valid PageQuery pageRequest,
                                                                    @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<DailyLogResponse> result = studentEvaluationService.getStudentDailyLogs(studentId, user.getId(), pageRequest);
        return Result.success(result);
    }

    // 获取某个学生的周报列�?    @GetMapping("/student/{studentId}/weekly-reports")
    @Operation(summary = "获取学生的周报列表")
    public Result<PageResult<WeeklyReportResponse>> getStudentWeeklyReports(@PathVariable Long studentId,
                                                                            @Valid PageQuery pageRequest,
                                                                            @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<WeeklyReportResponse> result = studentEvaluationService.getStudentWeeklyReports(studentId, user.getId(), pageRequest);
        return Result.success(result);
    }

    // 获取日志详情
    @GetMapping("/daily-log/{logId}")
    @Operation(summary = "获取日志详情")
    public Result<DailyLogResponse> getDailyLogDetail(@PathVariable Long logId,
                                                      @AuthenticationPrincipal UserDetailsImpl user) {
        DailyLogResponse detail = studentEvaluationService.getDailyLogDetail(logId, user.getId());
        return Result.success(detail);
    }

    // 获取周报详情
    @GetMapping("/weekly-report/{reportId}")
    @Operation(summary = "获取周报详情")
    public Result<WeeklyReportResponse> getWeeklyReportDetail(@PathVariable Long reportId,
                                                              @AuthenticationPrincipal UserDetailsImpl user) {
        WeeklyReportResponse detail = studentEvaluationService.getWeeklyReportDetail(reportId, user.getId());
        return Result.success(detail);
    }

    // 对学生进行评�?    @PostMapping("/student/{studentId}")
    @Operation(summary = "对学生进行评价")
    public Result<?> evaluateStudent(@PathVariable Long studentId,
                                     @Valid @RequestBody EvaluationRequest request,
                                     @AuthenticationPrincipal UserDetailsImpl user) {
        studentEvaluationService.evaluateStudent(studentId, user.getId(), request);
        return Result.success("评价成功");
    }
}