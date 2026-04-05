package com.internship.service.student.impl;

import com.internship.dto.response.FeedbackResponse;
import com.internship.service.student.FeedbackService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FeedbackServiceImpl implements FeedbackService {

    @Override
    public void submitFeedback(Long studentId, String content, String type) {
        // TODO: 实现提交反馈逻辑
        // 1. 创建反馈记录
        // 2. 保存到数据库
    }

    @Override
    public List<FeedbackResponse> getStudentFeedbacks(Long studentId) {
        // TODO: 实现获取反馈列表逻辑
        // 1. 从数据库查询学生的反馈记录
        // 2. 转换为FeedbackResponse
        return new ArrayList<>();
    }

    @Override
    public List<FeedbackResponse> getAllFeedbacks(Long studentId) {
        // TODO: 实现获取所有反馈逻辑
        // 1. 从数据库查询学生的所有反馈记录
        // 2. 转换为FeedbackResponse
        return new ArrayList<>();
    }

    @Override
    public List<FeedbackResponse> getFeedbacksByType(Long studentId, Integer businessType) {
        // TODO: 实现根据业务类型获取反馈逻辑
        // 1. 从数据库查询学生的指定类型反馈记录
        // 2. 转换为FeedbackResponse
        return new ArrayList<>();
    }
}