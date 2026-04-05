package com.internship.service.student;

import com.internship.dto.request.StudentRegisterRequest;
import com.internship.dto.response.LoginResponse;

public interface StudentAuthService {

    /**
     * 学生账号密码登录
     */
    LoginResponse login(String username, String password);

    /**
     * 学生微信登录
     */
    LoginResponse wechatLogin(String code);
}