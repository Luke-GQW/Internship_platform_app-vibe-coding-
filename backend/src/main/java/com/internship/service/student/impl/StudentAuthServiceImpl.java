package com.internship.service.student.impl;

import com.internship.dto.response.LoginResponse;
import com.internship.repository.StudentRepository;
import com.internship.security.JwtUtils;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.StudentAuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class StudentAuthServiceImpl implements StudentAuthService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public LoginResponse login(String username, String password) {
        log.info("尝试登录 - 学号：{}, 密码：{}", username, password);
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password)
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateJwtToken((UserDetailsImpl) authentication.getPrincipal());

            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            log.info("登录成功 - 用户 ID: {}, 角色：{}", userDetails.getId(), userDetails.getRole());
            return LoginResponse.builder()
                    .token(jwt)
                    .userId(userDetails.getId())
                    .role(userDetails.getRole())
                    .build();
        } catch (BadCredentialsException e) {
            log.error("登录失败 - 凭证错误：{}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("登录失败 - 未知错误：{}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public LoginResponse wechatLogin(String code) {
        // 实际项目中需调用微信接口换取 openid，然后根据 openid 查询或创建用户
        // 这里简化处理，假设返回 openid 后查询 user_auth 表
        // 此处仅作示意
        throw new UnsupportedOperationException("微信登录尚未实现");
    }
}