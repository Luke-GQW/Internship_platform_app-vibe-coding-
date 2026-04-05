package com.internship.entity;

import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "dictionary")
public class Dictionary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "dict_code", length = 50)
    private String dictCode;

    @Column(name = "dict_name", length = 100)
    private String dictName;

    @Column(name = "item_code")
    private Integer itemCode;

    @Column(name = "item_name", length = 100)
    private String itemName;

    @Column(name = "parent_id")
    private Long parentId = 0L;

    @Column(name = "sort")
    private Integer sort = 0;

    @Column(name = "remark", length = 200)
    private String remark;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}