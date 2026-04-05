package com.internship.repository;

import com.internship.entity.TeacherAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherAssessmentRepository extends JpaRepository<TeacherAssessment, Long> {

    // 根据实习ID查询
    Optional<TeacherAssessment> findByInternshipId(Long internshipId);

    // 根据教师ID查询
    List<TeacherAssessment> findByTeacherId(Long teacherId);
}