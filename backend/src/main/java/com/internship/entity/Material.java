package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "material")
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "internship_id")
    private Long internshipId;

    @Column(name = "type")
    private Integer type; // 材料类型，如1实习协议，2实习报告等

    @Column(name = "file_url", length = 200)
    private String fileUrl;

    @Column(name = "content_text")
    private String contentText;

    @Column(name = "version")
    private Integer version;

    @Column(name = "deadline")
    private LocalDate deadline;

    @Column(name = "status")
    private Integer status; // 0待审核,1已通过,2已拒绝

    @Column(name = "reject_reason", length = 500)
    private String rejectReason;

    @Column(name = "mentor_id")
    private Long mentorId;

    @Column(name = "teacher_id")
    private Long teacherId;

    @Column(name = "last_editor")
    private Integer lastEditor; // 1学生,2教师,3企业导师

    @Column(name = "notify_at")
    private LocalDateTime notifyAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}