package com.internship.service.student;

import com.internship.dto.request.DailyLogSubmitRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.DailyLogResponse;
import com.internship.dto.response.PageResult;

public interface DailyLogService {

    /**
     * 提交实习日志
     */
    void submitDailyLog(Long studentId, DailyLogSubmitRequest request);

    /**
     * 分页获取我的日志列表
     */
    PageResult<DailyLogResponse> listMyLogs(Long studentId, PageQuery pageRequest);

    /**
     * 获取日志详情
     */
    DailyLogResponse getDailyLogDetail(Long logId, Long studentId);
}