package com.internship.controller.enterprise;

import com.internship.dto.request.JobPublishRequest;
import com.internship.dto.request.JobUpdateRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.JobDetailResponse;
import com.internship.dto.response.JobListResponse;
import com.internship.dto.response.PageResult;
import com.internship.security.UserDetailsImpl;
import com.internship.service.enterprise.JobService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/enterprise/job")
@PreAuthorize("hasRole('ENTERPRISE')")
@Tag(name = "岗位管理接口", description = "岗位发布、修改、下架")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping("/publish")
    @Operation(summary = "发布岗位")
    public Result<?> publishJob(@Valid @RequestBody JobPublishRequest request,
                                @AuthenticationPrincipal UserDetailsImpl user) {
        jobService.publishJob(user.getId(), request);
        return Result.success("岗位发布成功，等待教师审核");
    }

    @PutMapping("/{jobId}")
    @Operation(summary = "修改岗位信息")
    public Result<?> updateJob(@PathVariable Long jobId,
                               @Valid @RequestBody JobUpdateRequest request,
                               @AuthenticationPrincipal UserDetailsImpl user) {
        jobService.updateJob(jobId, user.getId(), request);
        return Result.success("修改成功");
    }

    @DeleteMapping("/{jobId}")
    @Operation(summary = "下架岗位")
    public Result<?> deleteJob(@PathVariable Long jobId,
                               @AuthenticationPrincipal UserDetailsImpl user) {
        jobService.deleteJob(jobId, user.getId());
        return Result.success("下架成功");
    }

    @GetMapping("/list")
    @Operation(summary = "分页获取本企业岗位列表")
    public Result<PageResult<JobListResponse>> listJobs(@Valid PageQuery pageRequest,
                                                        @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<JobListResponse> result = jobService.listJobs(user.getId(), pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{jobId}")
    @Operation(summary = "获取岗位详情")
    public Result<JobDetailResponse> getJobDetail(@PathVariable Long jobId,
                                                  @AuthenticationPrincipal UserDetailsImpl user) {
        JobDetailResponse detail = jobService.getJobDetail(jobId, user.getId());
        return Result.success(detail);
    }
}