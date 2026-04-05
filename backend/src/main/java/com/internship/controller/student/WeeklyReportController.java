package com.internship.controller.student;

import com.internship.dto.request.WeeklyReportSubmitRequest;
import com.internship.dto.response.WeeklyReportResponse;
import com.internship.dto.response.PageResult;
import com.internship.dto.request.PageQuery;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.WeeklyReportService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/student/weekly-report")
@PreAuthorize("hasRole('STUDENT')")
@Tag(name = "周报接口", description = "周报提交、列表查询")
public class WeeklyReportController {

    @Autowired
    private WeeklyReportService weeklyReportService;

    @PostMapping("/submit")
    @Operation(summary = "提交周报")
    public Result<?> submitWeeklyReport(@Valid @RequestBody WeeklyReportSubmitRequest request,
                                        @AuthenticationPrincipal UserDetailsImpl user) {
        weeklyReportService.submitWeeklyReport(user.getId(), request);
        return Result.success("提交成功");
    }

    @GetMapping("/list")
    @Operation(summary = "分页获取我的周报列表")
    public Result<PageResult<WeeklyReportResponse>> listMyReports(@Valid PageQuery pageRequest,
                                                                @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<WeeklyReportResponse> result = weeklyReportService.listMyReports(user.getId(), pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{reportId}")
    @Operation(summary = "获取周报详情")
    public Result<WeeklyReportResponse> getWeeklyReportDetail(@PathVariable Long reportId,
                                                              @AuthenticationPrincipal UserDetailsImpl user) {
        WeeklyReportResponse detail = weeklyReportService.getWeeklyReportDetail(reportId, user.getId());
        return Result.success(detail);
    }
}