package com.internship.entity;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_number", unique = true, length = 20)
    private String studentNumber;

    private String password;

    private String name;

    private Integer gender;

    @Column(name = "id_card", length = 18)
    private String idCard;

    private String phone;

    private String email;

    private String avatar;

    @Column(name = "department_id")
    private Long departmentId;

    @Column(name = "class_id")
    private Long classId;

    private Integer status = 1;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // 关联对象（可选）
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", insertable = false, updatable = false)
    private Department department;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "class_id", insertable = false, updatable = false)
    private Class clazz;
}