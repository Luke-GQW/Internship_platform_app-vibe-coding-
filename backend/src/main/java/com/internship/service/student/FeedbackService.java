package com.internship.service.student;

import com.internship.dto.response.FeedbackResponse;

import java.util.List;

public interface FeedbackService {

    /**
     * 提交反馈
     */
    void submitFeedback(Long studentId, String content, String type);

    /**
     * 获取学生的反馈列表
     */
    List<FeedbackResponse> getStudentFeedbacks(Long studentId);

    /**
     * 获取所有反馈（按业务类型分组）
     */
    List<FeedbackResponse> getAllFeedbacks(Long studentId);

    /**
     * 根据业务类型获取反馈
     */
    List<FeedbackResponse> getFeedbacksByType(Long studentId, Integer businessType);
}