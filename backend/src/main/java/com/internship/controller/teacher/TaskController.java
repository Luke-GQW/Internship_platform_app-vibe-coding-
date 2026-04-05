package com.internship.controller.teacher;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.PageResult;
import com.internship.dto.response.TaskResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.teacher.TaskService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/teacher/task")
@PreAuthorize("hasRole('TEACHER')")
@Tag(name = "待办任务接口", description = "待办任务查看与处理")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/list")
    @Operation(summary = "分页获取我的任务列表")
    public Result<PageResult<TaskResponse>> listMyTasks(@Valid PageQuery pageRequest,
                                                      @AuthenticationPrincipal UserDetailsImpl user) {
        PageResult<TaskResponse> result = taskService.listMyTasks(user.getId(), pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{taskId}")
    @Operation(summary = "获取待办任务详情")
    public Result<TaskResponse> getTaskDetail(@PathVariable Long taskId,
                                              @AuthenticationPrincipal UserDetailsImpl user) {
        TaskResponse detail = taskService.getTaskDetail(taskId, user.getId());
        return Result.success(detail);
    }

    @PutMapping("/{taskId}/handle")
    @Operation(summary = "处理待办任务（标记为已处理）")
    public Result<?> handleTask(@PathVariable Long taskId,
                                @AuthenticationPrincipal UserDetailsImpl user) {
        taskService.handleTask(taskId, user.getId());
        return Result.success("任务已处理");
    }

    @GetMapping("/count")
    @Operation(summary = "获取未处理任务数")
    public Result<Integer> getUnhandledCount(@AuthenticationPrincipal UserDetailsImpl user) {
        Integer count = taskService.getUnhandledCount(user.getId());
        return Result.success(count);
    }
}