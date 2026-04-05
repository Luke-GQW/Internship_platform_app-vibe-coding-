package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "daily_log")
public class DailyLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "internship_id")
    private Long internshipId;

    @Column(name = "log_date")
    private LocalDate logDate;

    @Column(name = "work_content")
    private String workContent;

    @Column(name = "skill_apply")
    private String skillApply;

    @Column(name = "problem_solution")
    private String problemSolution;

    @Column(name = "reflection")
    private String reflection;

    @Column(name = "attachment", length = 200)
    private String attachment;

    @Column(name = "status")
    private Integer status; // 0待审核,1已通过,2已拒绝

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}