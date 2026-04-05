package com.internship.controller.enterprise;

import com.internship.dto.request.EnterpriseRegisterRequest;
import com.internship.dto.request.LoginRequest;
import com.internship.dto.response.LoginResponse;
import com.internship.security.JwtUtils;
import com.internship.security.UserDetailsImpl;
import com.internship.service.enterprise.EnterpriseAuthService;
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
@RequestMapping("/enterprise/auth")
@Tag(name = "企业认证接口", description = "企业注册、登录")
public class EnterpriseAuthController {

    @Autowired
    private EnterpriseAuthService enterpriseAuthService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/register")
    @Operation(summary = "企业注册")
    public Result<?> register(@Valid @RequestBody EnterpriseRegisterRequest request) {
        enterpriseAuthService.register(request);
        return Result.success("注册成功，请等待管理员审核");
    }

    @PostMapping("/login")
    @Operation(summary = "企业账号密码登录")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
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
}