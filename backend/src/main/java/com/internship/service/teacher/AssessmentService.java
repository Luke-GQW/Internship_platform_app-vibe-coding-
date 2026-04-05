package com.internship.service.teacher;

import com.internship.dto.request.AssessmentRequest;
import com.internship.dto.response.AssessmentResponse;
import com.internship.dto.response.StudentBriefResponse;

import java.util.List;

public interface AssessmentService {

    /**
     * 提交学生评定
     */
    void assessStudent(Long internshipId, String teacherId, AssessmentRequest request);

    /**
     * 获取学生评定详情
     */
    AssessmentResponse getAssessment(Long internshipId, String teacherId);

    /**
     * 获取需要评定的学生列表
     */
    List<StudentBriefResponse> getStudentsNeedAssessment(String teacherId);
}