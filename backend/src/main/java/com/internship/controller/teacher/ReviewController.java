package com.internship.controller.teacher;

import com.internship.dto.request.ReviewRequest;
import com.internship.dto.response.ReviewRecordResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.teacher.ReviewService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/teacher/review")
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = "教师审核接口", description = "材料审核、实习单位审核、岗位审核")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    // 审核材料
    @PostMapping("/material/{materialId}")
    @Operation(summary = "审核实习材料")
    public Result<?> reviewMaterial(@PathVariable Long materialId,
                                    @Valid @RequestBody ReviewRequest request,
                                    @AuthenticationPrincipal UserDetailsImpl user) {
        reviewService.reviewMaterial(materialId, user.getId(), request);
        return Result.success("审核完成");
    }

    // 审核实习单位（企业）
    @PostMapping("/enterprise/{enterpriseId}")
    @Operation(summary = "审核企业资质")
    public Result<?> reviewEnterprise(@PathVariable Long enterpriseId,
                                      @Valid @RequestBody ReviewRequest request,
                                      @AuthenticationPrincipal UserDetailsImpl user) {
        reviewService.reviewEnterprise(enterpriseId, user.getId(), request);
        return Result.success("审核完成");
    }

    // 审核岗位
    @PostMapping("/job/{jobId}")
    @Operation(summary = "审核实习岗位")
    public Result<?> reviewJob(@PathVariable Long jobId,
                               @Valid @RequestBody ReviewRequest request,
                               @AuthenticationPrincipal UserDetailsImpl user) {
        reviewService.reviewJob(jobId, user.getId(), request);
        return Result.success("审核完成");
    }

    // 审核实习信息
    @PostMapping("/internship/{internshipId}")
    @Operation(summary = "审核实习信息")
    public Result<?> reviewInternship(@PathVariable Long internshipId,
                                     @Valid @RequestBody ReviewRequest request,
                                     @AuthenticationPrincipal UserDetailsImpl user) {
        reviewService.reviewInternship(internshipId, user.getId(), request);
        return Result.success("审核完成");
    }

    // 获取待审核列表
    @GetMapping("/pending")
    @Operation(summary = "获取待审核项（可按类型过滤）")
    public Result<?> getPendingList(@RequestParam(required = false) Integer type, @AuthenticationPrincipal UserDetailsImpl user) {
        if (type != null) {
            // 按类型返回对应列表
            List<?> list = reviewService.getPendingListByType(user.getId(), type);
            return Result.success(list);
        } else {
            // 返回所有类型的待审核项
            Map<String, List<?>> pendingMap = reviewService.getPendingList(user.getId());
            return Result.success(pendingMap);
        }
    }

    // 获取审核历史
    @GetMapping("/history/{businessType}/{businessId}")
    @Operation(summary = "获取某个业务的审核记录")
    public Result<List<ReviewRecordResponse>> getReviewHistory(@PathVariable Integer businessType,
                                                               @PathVariable Long businessId,
                                                               @AuthenticationPrincipal UserDetailsImpl user) {
        List<ReviewRecordResponse> records = reviewService.getReviewHistory(businessType, businessId);
        return Result.success(records);
    }

    // 获取所有历史审核记录
    @GetMapping("/history")
    @Operation(summary = "获取所有历史审核记录")
    public Result<List<Map<String, Object>>> getAllReviewHistory(@AuthenticationPrincipal UserDetailsImpl user) {
        List<Map<String, Object>> records = reviewService.getAllReviewHistory(user.getId());
        return Result.success(records);
    }
}