package com.internship.controller.teacher;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.EnterpriseBriefResponse;
import com.internship.dto.response.EnterpriseDetailResponse;
import com.internship.dto.response.PageResult;
import com.internship.security.UserDetailsImpl;
import com.internship.service.teacher.EnterpriseManageService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/teacher/enterprise")
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = "企业资质管理接口", description = "企业资质审核")
public class EnterpriseController {

    @Autowired
    private EnterpriseManageService enterpriseManageService;

    @GetMapping("/pending")
    @Operation(summary = "获取待审核的企业列表")
    public Result<PageResult<EnterpriseBriefResponse>> getPendingEnterprises(@Valid PageQuery pageRequest,
                                                                              @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<EnterpriseBriefResponse> result = enterpriseManageService.getPendingEnterprises(pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{enterpriseId}")
    @Operation(summary = "获取企业详细信息")
    public Result<EnterpriseDetailResponse> getEnterpriseDetail(@PathVariable Long enterpriseId,
                                                                @AuthenticationPrincipal UserDetailsImpl user) {
        EnterpriseDetailResponse detail = enterpriseManageService.getEnterpriseDetail(enterpriseId);
        return Result.success(detail);
    }

    @PostMapping("/{enterpriseId}/approve")
    @Operation(summary = "审核通过企业")
    public Result<?> approveEnterprise(@PathVariable Long enterpriseId,
                                       @AuthenticationPrincipal UserDetailsImpl user) {
        enterpriseManageService.approveEnterprise(enterpriseId, user.getId());
        return Result.success("审核通过");
    }

    @PostMapping("/{enterpriseId}/reject")
    @Operation(summary = "拒绝企业（需填写原因）")
    public Result<?> rejectEnterprise(@PathVariable Long enterpriseId,
                                      @RequestParam String reason,
                                      @AuthenticationPrincipal UserDetailsImpl user) {
        enterpriseManageService.rejectEnterprise(enterpriseId, user.getId(), reason);
        return Result.success("已拒绝");
    }

    @GetMapping("/list")
    @Operation(summary = "分页获取所有企业列表（支持筛选状态）")
    public Result<PageResult<EnterpriseBriefResponse>> getAllEnterprises(@RequestParam(required = false) Integer status,
                                                                         @Valid PageQuery pageRequest,
                                                                         @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<EnterpriseBriefResponse> result = enterpriseManageService.getAllEnterprises(status, pageRequest);
        return Result.success(result);
    }
}