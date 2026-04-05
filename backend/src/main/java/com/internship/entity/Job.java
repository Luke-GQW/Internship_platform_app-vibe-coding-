package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "job")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "enterprise_id")
    private Long enterpriseId;

    @Column(name = "mentor_id")
    private Long mentorId;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "requirement")
    private String requirement;

    @Column(name = "major_requirement", length = 200)
    private String majorRequirement;

    @Column(name = "location", length = 200)
    private String location;

    @Column(name = "headcount")
    private Integer headcount;

    @Column(name = "salary", length = 50)
    private String salary;

    @Column(name = "deadline")
    private LocalDate deadline;

    @Column(name = "status")
    private Integer status; // 0待审核,1已发布,2已下架

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}