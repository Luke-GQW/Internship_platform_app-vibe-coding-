package com.internship.controller.teacher;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.DailyLogResponse;
import com.internship.dto.response.PageResult;
import com.internship.dto.response.StudentBriefResponse;
import com.internship.dto.response.WeeklyReportResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.teacher.StudentManageService;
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
@RequestMapping("/teacher/student")
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = "学生管理接口", description = "查看所指导学生列表、学生日�?周报")
public class StudentManageController {

    @Autowired
    private StudentManageService studentManageService;

    @GetMapping("/list")
    @Operation(summary = "获取所指导学生列表")
    public Result<List<StudentBriefResponse>> getMyStudents(@RequestParam(required = false) String keyword, @AuthenticationPrincipal UserDetailsImpl user) {
        List<StudentBriefResponse> students = studentManageService.getMyStudents(user.getUsername(), keyword);
        return Result.success(students);
    }

    @GetMapping("/{studentId}/daily-logs")
    @Operation(summary = "分页获取学生的实习日志")
    public Result<PageResult<DailyLogResponse>> getStudentDailyLogs(@PathVariable Long studentId,
                                                                    @Valid PageQuery pageRequest,
                                                                    @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<DailyLogResponse> result = studentManageService.getStudentDailyLogs(studentId, pageRequest, user.getUsername());
        return Result.success(result);
    }

    @GetMapping("/{studentId}/weekly-reports")
    @Operation(summary = "分页获取学生的周报")
    public Result<PageResult<WeeklyReportResponse>> getStudentWeeklyReports(@PathVariable Long studentId,
                                                                            @Valid PageQuery pageRequest,
                                                                            @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<WeeklyReportResponse> result = studentManageService.getStudentWeeklyReports(studentId, pageRequest, user.getUsername());
        return Result.success(result);
    }

    @GetMapping("/{studentId}/daily-log/{logId}")
    @Operation(summary = "获取学生日志详情")
    public Result<DailyLogResponse> getDailyLogDetail(@PathVariable Long studentId,
                                                      @PathVariable Long logId,
                                                      @AuthenticationPrincipal UserDetailsImpl user) {
        DailyLogResponse detail = studentManageService.getDailyLogDetail(studentId, logId, user.getUsername());
        return Result.success(detail);
    }

    @GetMapping("/{studentId}/weekly-report/{reportId}")
    @Operation(summary = "获取学生周报详情")
    public Result<WeeklyReportResponse> getWeeklyReportDetail(@PathVariable Long studentId,
                                                              @PathVariable Long reportId,
                                                              @AuthenticationPrincipal UserDetailsImpl user) {
        WeeklyReportResponse detail = studentManageService.getWeeklyReportDetail(studentId, reportId, user.getUsername());
        return Result.success(detail);
    }
}