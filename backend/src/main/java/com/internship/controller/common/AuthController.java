package com.internship.controller.common;

import com.internship.dto.request.LoginRequest;
import com.internship.dto.request.WechatLoginRequest;
import com.internship.dto.response.LoginResponse;
import com.internship.security.JwtUtils;
import com.internship.security.UserDetailsImpl;
import com.internship.service.common.AuthService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth")
@Tag(name = "认证接口", description = "用户登录、注册、退出等")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "用户名密码登录")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        // 执行认证（用户名可以是学�?工号/企业邮箱等）
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken((UserDetailsImpl) authentication.getPrincipal());

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        LoginResponse response = LoginResponse.builder()
                .token(jwt)
                .userId(userDetails.getId())
                .role(userDetails.getRole())
                .build();
        return Result.success(response);
    }

    @PostMapping("/wechat-login")
    @Operation(summary = "微信登录")
    public Result<LoginResponse> wechatLogin(@Valid @RequestBody WechatLoginRequest request) {
        // authService 负责根据 code 获取 openid 并查�?注册用户
        LoginResponse response = authService.wechatLogin(request.getCode());
        return Result.success(response);
    }

    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public Result<?> logout() {
        // 前端清除 token 即可，后端无需特殊处理
        return Result.success("退出成功");
    }
}