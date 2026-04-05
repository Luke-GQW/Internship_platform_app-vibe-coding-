package com.internship.service.common;

import com.internship.dto.response.LoginResponse;

public interface AuthService {

    /**
     * 微信登录
     * @param code 微信登录code
     * @return 登录响应
     */
    LoginResponse wechatLogin(String code);
}