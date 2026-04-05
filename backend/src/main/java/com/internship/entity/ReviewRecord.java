package com.internship.entity;

import lombok.Data;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "review_record")
public class ReviewRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "business_type")
    private Integer businessType; // 1实习,2材料,3岗位,4企业

    @Column(name = "business_id")
    private Long businessId;

    @Column(name = "reviewer_id")
    private Long reviewerId;

    @Column(name = "result")
    private Integer result; // 1通过,2拒绝

    @Column(name = "comment")
    private String comment;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}