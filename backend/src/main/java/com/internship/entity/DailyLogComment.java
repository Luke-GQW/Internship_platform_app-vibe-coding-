package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "daily_log_comment")
public class DailyLogComment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "daily_log_id")
    private Long dailyLogId;

    @Column(name = "commenter_id")
    private Long commenterId;

    @Column(name = "commenter_type")
    private Integer commenterType; // 1教师,2企业导师

    @Column(name = "comment_text")
    private String commentText;

    @Column(name = "score")
    private Integer score;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}