package com.internship.controller.student;

import com.internship.dto.request.DailyLogSubmitRequest;
import com.internship.dto.response.DailyLogResponse;
import com.internship.dto.response.PageResult;
import com.internship.dto.request.PageQuery;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.DailyLogService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/student/daily-log")
@PreAuthorize("hasRole('STUDENT')")
@Tag(name = "实习日志接口", description = "实习日志提交、列表查询")
public class DailyLogController {

    @Autowired
    private DailyLogService dailyLogService;

    @PostMapping("/submit")
    @Operation(summary = "提交实习日志")
    public Result<?> submitDailyLog(@Valid @RequestBody DailyLogSubmitRequest request,
                                    @AuthenticationPrincipal UserDetailsImpl user) {
        dailyLogService.submitDailyLog(user.getId(), request);
        return Result.success("提交成功");
    }

    @GetMapping("/list")
    @Operation(summary = "分页获取我的日志列表")
    public Result<PageResult<DailyLogResponse>> listMyLogs(@Valid PageQuery pageRequest,
                                                         @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<DailyLogResponse> result = dailyLogService.listMyLogs(user.getId(), pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{logId}")
    @Operation(summary = "获取日志详情")
    public Result<DailyLogResponse> getDailyLogDetail(@PathVariable Long logId,
                                                      @AuthenticationPrincipal UserDetailsImpl user) {
        DailyLogResponse detail = dailyLogService.getDailyLogDetail(logId, user.getId());
        return Result.success(detail);
    }
}