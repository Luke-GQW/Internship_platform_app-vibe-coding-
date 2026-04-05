package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "application")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "job_id")
    private Long jobId;

    @Column(name = "resume_id")
    private Long resumeId;

    @Column(name = "resume_file", length = 200)
    private String resumeFile;

    @Column(name = "status")
    private Integer status; // 0待处理,1通过,2拒绝

    @Column(name = "feedback")
    private String feedback;

    @Column(name = "mentor_id")
    private Long mentorId;

    @Column(name = "teacher_id")
    private Long teacherId;

    @Column(name = "internship_id")
    private Long internshipId;

    @Column(name = "applied_at")
    private LocalDateTime appliedAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}