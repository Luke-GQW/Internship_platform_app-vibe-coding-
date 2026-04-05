package com.internship.controller.enterprise;

import com.internship.dto.request.ApplicationHandleRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.ApplicationDetailResponse;
import com.internship.dto.response.ApplicationListResponse;
import com.internship.dto.response.PageResult;
import com.internship.security.UserDetailsImpl;
import com.internship.service.enterprise.ApplicationService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/enterprise/application")
@PreAuthorize("hasRole('ENTERPRISE')")
@Tag(name = "申请处理接口", description = "处理学生实习申请")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/list")
    @Operation(summary = "分页获取本企业的实习申请列表")
    public Result<PageResult<ApplicationListResponse>> listApplications(@Valid PageQuery pageRequest,
                                                                        @RequestParam(required = false) Integer status,
                                                                        @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<ApplicationListResponse> result = applicationService.listApplications(user.getId(), status, pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{applicationId}")
    @Operation(summary = "获取申请详情")
    public Result<ApplicationDetailResponse> getApplicationDetail(@PathVariable Long applicationId,
                                                                  @AuthenticationPrincipal UserDetailsImpl user) {
        ApplicationDetailResponse detail = applicationService.getApplicationDetail(applicationId, user.getId());
        return Result.success(detail);
    }

    @PutMapping("/{applicationId}")
    @Operation(summary = "处理申请（通过/拒绝）")
    public Result<?> handleApplication(@PathVariable Long applicationId,
                                       @Valid @RequestBody ApplicationHandleRequest request,
                                       @AuthenticationPrincipal UserDetailsImpl user) {
        applicationService.handleApplication(applicationId, user.getId(), request);
        return Result.success("处理完成");
    }
}