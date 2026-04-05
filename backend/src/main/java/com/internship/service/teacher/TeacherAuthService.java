package com.internship.service.teacher;

import com.internship.dto.response.LoginResponse;

public interface TeacherAuthService {

    /**
     * 教师登录
     */
    LoginResponse login(String username, String password);
}