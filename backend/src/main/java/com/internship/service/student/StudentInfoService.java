package com.internship.service.student;

import com.internship.dto.request.StudentUpdateRequest;
import com.internship.dto.response.StudentInfoResponse;

public interface StudentInfoService {

    /**
     * 获取个人信息
     */
    StudentInfoResponse getProfile(Long studentId);

    /**
     * 修改个人信息
     */
    void updateProfile(Long studentId, StudentUpdateRequest request);
}