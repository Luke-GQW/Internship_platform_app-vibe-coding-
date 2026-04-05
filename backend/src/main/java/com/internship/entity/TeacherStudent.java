package com.internship.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "teacher_student")
public class TeacherStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "teacher_id", nullable = false)
    private String teacherId;

    @Column(name = "student_id", nullable = false)
    private String studentId;

    @Column(name = "role_type")
    private Integer roleType = 1; // 1指导教师,2审核教师

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}