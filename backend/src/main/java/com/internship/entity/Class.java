package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

/**
 * 注意：实体类名 Class 与 Java 关键字冲突，实际项目中应改为 Clazz 或 ClassEntity。
 * 表名通过 @Table(name = "class") 映射。
 */
@Data
@Entity
@Table(name = "class")
public class Class {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, length = 50)
    private String code;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "location", length = 200)
    private String location;

    @Column(name = "remark")
    private String remark;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}