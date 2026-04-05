package com.internship.service.enterprise;

import com.internship.dto.request.EnterpriseRegisterRequest;
import com.internship.dto.response.LoginResponse;

public interface EnterpriseAuthService {

    /**
     * 企业注册
     */
    void register(EnterpriseRegisterRequest request);

    /**
     * 企业登录
     */
    LoginResponse login(String username, String password);
}