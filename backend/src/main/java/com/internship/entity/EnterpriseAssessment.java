package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "enterprise_assessment")
public class EnterpriseAssessment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "internship_id")
    private Long internshipId;

    @Column(name = "enterprise_id")
    private Long enterpriseId;

    @Column(name = "mentor_id")
    private Long mentorId;

    @Column(name = "teacher_id")
    private Long teacherId;

    @Column(name = "score", precision = 5, scale = 2)
    private BigDecimal score;

    @Column(name = "content_text")
    private String contentText;

    @Column(name = "file_url", length = 200)
    private String fileUrl;

    @Column(name = "version")
    private Integer version;

    @Column(name = "status")
    private Integer status; // 0待提交,1已提交

    @Column(name = "last_editor")
    private Integer lastEditor; // 1企业,2教师

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}