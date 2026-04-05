package com.internship.controller.student;

import com.internship.dto.request.LoginRequest;
import com.internship.dto.request.StudentRegisterRequest;
import com.internship.dto.request.WechatLoginRequest;
import com.internship.dto.response.LoginResponse;
import com.internship.service.student.StudentAuthService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/student/auth")
@Tag(name = "学生认证接口", description = "学生登录、微信登录")
public class StudentAuthController {

    @Autowired
    private StudentAuthService studentAuthService;

    @PostMapping("/login")
    @Operation(summary = "学生账号密码登录")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        LoginResponse response = studentAuthService.login(loginRequest.getUsername(), loginRequest.getPassword());
        return Result.success(response);
    }

    @PostMapping("/wechat-login")
    @Operation(summary = "学生微信登录")
    public Result<LoginResponse> wechatLogin(@Valid @RequestBody WechatLoginRequest request) {
        LoginResponse response = studentAuthService.wechatLogin(request.getCode());
        return Result.success(response);
    }
}