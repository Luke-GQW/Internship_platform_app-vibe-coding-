package com.internship.service.common.impl;

import com.internship.dto.response.LoginResponse;
import com.internship.security.JwtUtils;
import com.internship.security.UserDetailsImpl;
import com.internship.service.common.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public LoginResponse wechatLogin(String code) {
        // TODO: 实现微信登录逻辑
        // 1. 根据code获取openid
        // 2. 根据openid查询用户
        // 3. 如果用户不存在，创建新用户
        // 4. 生成JWT token
        // 5. 返回登录响应
        
        // 暂时返回模拟数据
        UserDetailsImpl userDetails = UserDetailsImpl.builder()
                .id(1L)
                .username("wechat_user")
                .password("")
                .role("student")
                .build();
        
        String token = jwtUtils.generateJwtToken(userDetails);
        
        return LoginResponse.builder()
                .token(token)
                .userId(userDetails.getId())
                .role(userDetails.getRole())
                .build();
    }
}