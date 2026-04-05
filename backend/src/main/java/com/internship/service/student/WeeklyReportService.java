package com.internship.service.student;

import com.internship.dto.request.WeeklyReportSubmitRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.WeeklyReportResponse;
import com.internship.dto.response.PageResult;

public interface WeeklyReportService {

    /**
     * 提交周报
     */
    void submitWeeklyReport(Long studentId, WeeklyReportSubmitRequest request);

    /**
     * 分页获取我的周报列表
     */
    PageResult<WeeklyReportResponse> listMyReports(Long studentId, PageQuery pageRequest);

    /**
     * 获取周报详情
     */
    WeeklyReportResponse getWeeklyReportDetail(Long reportId, Long studentId);
}