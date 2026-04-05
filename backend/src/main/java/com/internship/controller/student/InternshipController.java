package com.internship.controller.student;

import com.internship.dto.request.InternshipInfoRequest;
import com.internship.dto.response.InternshipDetailResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.InternshipService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/student/internship")
@PreAuthorize("hasRole('STUDENT')")
@Tag(name = "学生实习接口", description = "实习单位信息填报、实习状态查询")
public class InternshipController {

    @Autowired
    private InternshipService internshipService;

    @PostMapping("/fill")
    @Operation(summary = "填报实习单位信息")
    public Result<?> fillInternshipInfo(@Valid @RequestBody InternshipInfoRequest request,
                                        @AuthenticationPrincipal UserDetailsImpl user) {
        internshipService.fillInternshipInfo(user.getId(), request);
        return Result.success("填报成功");
    }

    @GetMapping("/detail")
    @Operation(summary = "查询当前实习详情")
    public Result<InternshipDetailResponse> getInternshipDetail(@AuthenticationPrincipal UserDetailsImpl user) {
        InternshipDetailResponse response = internshipService.getInternshipDetail(user.getId());
        return Result.success(response);
    }

    @GetMapping("/status")
    @Operation(summary = "查询实习状态")
    public Result<Integer> getInternshipStatus(@AuthenticationPrincipal UserDetailsImpl user) {
        Integer status = internshipService.getInternshipStatus(user.getId());
        return Result.success(status);
    }
}