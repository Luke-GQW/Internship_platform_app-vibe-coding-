package com.internship.service.teacher;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.PageResult;
import com.internship.dto.response.TaskResponse;

public interface TaskService {

    /**
     * 分页获取我的任务列表
     */
    PageResult<TaskResponse> listMyTasks(Long teacherId, PageQuery pageRequest);

    /**
     * 获取待办任务详情
     */
    TaskResponse getTaskDetail(Long taskId, Long teacherId);

    /**
     * 处理待办任务（标记为已处理）
     */
    void handleTask(Long taskId, Long teacherId);

    /**
     * 获取未处理任务数量
     */
    Integer getUnhandledCount(Long teacherId);

    /**
     * 生成待办任务（供其他模块调用）
     */
    void createTask(Long teacherId, String title, String content, Integer type, Long relatedId);
}