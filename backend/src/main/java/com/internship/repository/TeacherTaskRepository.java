package com.internship.repository;

import com.internship.entity.TeacherTask;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherTaskRepository extends JpaRepository<TeacherTask, Long> {

    // 根据教师ID查询所有任务
    List<TeacherTask> findByTeacherId(Long teacherId);

    // 分页查询教师任务
    Page<TeacherTask> findByTeacherId(Long teacherId, Pageable pageable);

    // 根据教师ID和状态查询（0未处理）
    List<TeacherTask> findByTeacherIdAndStatus(Long teacherId, Integer status);

    // 根据教师ID和类型查询
    List<TeacherTask> findByTeacherIdAndType(Long teacherId, Integer type);
}