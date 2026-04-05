package com.internship.service.student;

import com.internship.dto.response.ScoreResponse;

public interface ScoreService {

    /**
     * 获取实习最终成绩
     */
    ScoreResponse getFinalScore(Long studentId);

    /**
     * 获取企业评价和教师评价详情
     */
    ScoreResponse getAssessments(Long studentId);
}