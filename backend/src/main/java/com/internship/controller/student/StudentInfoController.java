package com.internship.controller.student;

import com.internship.dto.request.StudentUpdateRequest;
import com.internship.dto.response.StudentInfoResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.StudentInfoService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/student/info")
@PreAuthorize("hasRole('STUDENT')")
@Tag(name = "学生信息接口", description = "个人信息查看与修改")
public class StudentInfoController {

    @Autowired
    private StudentInfoService studentInfoService;

    @GetMapping("/profile")
    @Operation(summary = "查看个人信息")
    public Result<StudentInfoResponse> getProfile(@AuthenticationPrincipal UserDetailsImpl user) {
        StudentInfoResponse response = studentInfoService.getProfile(user.getId());
        return Result.success(response);
    }

    @PutMapping("/profile")
    @Operation(summary = "修改个人信息")
    public Result<?> updateProfile(@Valid @RequestBody StudentUpdateRequest request,
                                   @AuthenticationPrincipal UserDetailsImpl user) {
        studentInfoService.updateProfile(user.getId(), request);
        return Result.success("更新成功");
    }
}