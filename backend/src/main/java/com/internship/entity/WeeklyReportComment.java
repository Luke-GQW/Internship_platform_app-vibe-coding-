package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "weekly_report_comment")
public class WeeklyReportComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "weekly_report_id", nullable = false)
    private Long weeklyReportId;

    @Column(name = "commenter_id", nullable = false)
    private Long commenterId;

    @Column(name = "commenter_type", columnDefinition = "enum('teacher','mentor')", nullable = false)
    private String commenterType; // teacher / mentor

    @Column(name = "comment_text")
    private String commentText;

    @Column(name = "score")
    private Integer score; // 可选评分

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}