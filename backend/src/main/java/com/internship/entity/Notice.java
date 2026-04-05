package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notice")
public class Notice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "content")
    private String content;

    @Column(name = "type")
    private Integer type; // 1系统公告,2实习通知等

    @Column(name = "image", length = 200)
    private String image;

    @Column(name = "publisher", length = 50)
    private String publisher;

    @Column(name = "target", length = 50)
    private String target; // all, student, teacher, enterprise

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}