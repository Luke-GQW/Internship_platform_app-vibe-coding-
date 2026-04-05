package com.internship.service.teacher.impl;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.PageResult;
import com.internship.dto.response.TaskResponse;
import com.internship.entity.TeacherTask;
import com.internship.repository.TeacherTaskRepository;
import com.internship.service.teacher.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TeacherTaskRepository teacherTaskRepository;

    @Override
    public PageResult<TaskResponse> listMyTasks(Long teacherId, PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<TeacherTask> page = teacherTaskRepository.findByTeacherId(teacherId, pageable);
        Page<TaskResponse> dtoPage = page.map(this::toResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public TaskResponse getTaskDetail(Long taskId, Long teacherId) {
        TeacherTask task = teacherTaskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("任务不存在"));
        if (!task.getTeacherId().equals(teacherId)) {
            throw new RuntimeException("无权查看此任务");
        }
        return toResponse(task);
    }

    @Override
    @Transactional
    public void handleTask(Long taskId, Long teacherId) {
        TeacherTask task = teacherTaskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("任务不存在"));
        if (!task.getTeacherId().equals(teacherId)) {
            throw new RuntimeException("无权处理此任务");
        }
        task.setStatus(1);
        teacherTaskRepository.save(task);
    }

    @Override
    public Integer getUnhandledCount(Long teacherId) {
        List<TeacherTask> tasks = teacherTaskRepository.findByTeacherIdAndStatus(teacherId, 0);
        return tasks.size();
    }

    @Override
    @Transactional
    public void createTask(Long teacherId, String title, String content, Integer type, Long relatedId) {
        TeacherTask task = new TeacherTask();
        task.setTeacherId(teacherId);
        task.setTitle(title);
        task.setContent(content);
        task.setType(type);
        task.setStatus(0);
        task.setRelatedId(relatedId);
        task.setCreatedAt(LocalDateTime.now());
        teacherTaskRepository.save(task);
    }

    private TaskResponse toResponse(TeacherTask task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .content(task.getContent())
                .type(task.getType())
                .status(task.getStatus())
                .relatedId(task.getRelatedId())
                .createdAt(task.getCreatedAt())
                .build();
    }
}