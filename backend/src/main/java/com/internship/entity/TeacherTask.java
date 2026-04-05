package com.internship.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "teacher_task")
public class TeacherTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "teacher_id")
    private Long teacherId;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "content")
    private String content;

    @Column(name = "type")
    private Integer type; // 1审核任务,2提醒

    @Column(name = "status")
    private Integer status; // 0未处理,1已处理

    @Column(name = "related_id")
    private Long relatedId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}