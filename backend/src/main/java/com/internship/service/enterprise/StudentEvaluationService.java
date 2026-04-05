package com.internship.service.enterprise;

import com.internship.dto.request.EvaluationRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.*;

import java.util.List;

public interface StudentEvaluationService {

    /**
     * 获取本企业实习学生列表
     */
    List<StudentBriefResponse> getMyStudents(Long enterpriseId);

    /**
     * 获取学生的实习日志列表
     */
    PageResult<DailyLogResponse> getStudentDailyLogs(Long studentId, Long enterpriseId, PageQuery pageRequest);

    /**
     * 获取学生的周报列表
     */
    PageResult<WeeklyReportResponse> getStudentWeeklyReports(Long studentId, Long enterpriseId, PageQuery pageRequest);

    /**
     * 获取日志详情
     */
    DailyLogResponse getDailyLogDetail(Long logId, Long enterpriseId);

    /**
     * 获取周报详情
     */
    WeeklyReportResponse getWeeklyReportDetail(Long reportId, Long enterpriseId);

    /**
     * 对学生进行评价
     */
    void evaluateStudent(Long studentId, Long enterpriseId, EvaluationRequest request);
}