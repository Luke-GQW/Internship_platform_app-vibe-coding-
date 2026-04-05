package com.internship.repository;

import com.internship.entity.TeacherStudent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherStudentRepository extends JpaRepository<TeacherStudent, Long> {

    // 根据教师ID查询所有关联关系
    List<TeacherStudent> findByTeacherId(String teacherId);

    // 根据教师ID分页查询学生
    Page<TeacherStudent> findByTeacherId(String teacherId, Pageable pageable);

    // 根据学生ID查询所有教师
    List<TeacherStudent> findByStudentId(String studentId);

    // 根据教师ID和角色类型查询
    List<TeacherStudent> findByTeacherIdAndRoleType(String teacherId, Integer roleType);

    // 查询某个教师是否有某个学生
    Optional<TeacherStudent> findByTeacherIdAndStudentId(String teacherId, String studentId);

    // 删除师生关系
    void deleteByTeacherIdAndStudentId(String teacherId, String studentId);
}