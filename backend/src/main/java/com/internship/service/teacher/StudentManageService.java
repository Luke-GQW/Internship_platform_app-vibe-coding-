package com.internship.service.teacher;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.*;

import java.util.List;

public interface StudentManageService {

    /**
     * 获取所指导学生列表
     */
    List<StudentBriefResponse> getMyStudents(String teacherId, String keyword);

    /**
     * 分页获取学生的实习日志
     */
    PageResult<DailyLogResponse> getStudentDailyLogs(Long studentId, PageQuery pageRequest, String teacherId);

    /**
     * 分页获取学生的周报
     */
    PageResult<WeeklyReportResponse> getStudentWeeklyReports(Long studentId, PageQuery pageRequest, String teacherId);

    /**
     * 获取学生日志详情
     */
    DailyLogResponse getDailyLogDetail(Long studentId, Long logId, String teacherId);

    /**
     * 获取学生周报详情
     */
    WeeklyReportResponse getWeeklyReportDetail(Long studentId, Long reportId, String teacherId);
}