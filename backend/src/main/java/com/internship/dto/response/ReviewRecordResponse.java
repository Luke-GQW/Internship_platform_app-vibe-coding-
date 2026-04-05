package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewRecordResponse {

    private Long id;
    private Integer businessType; // 1实习,2材料,3岗位,4企业
    private Long businessId;
    private Long reviewerId;
    private String reviewerName;  // 可选，审核人姓名
    private Integer result;       // 1通过,2拒绝
    private String comment;
    private LocalDateTime createdAt;
}