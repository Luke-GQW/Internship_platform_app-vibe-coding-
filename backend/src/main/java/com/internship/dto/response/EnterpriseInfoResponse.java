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
public class EnterpriseInfoResponse {

    private Long id;
    private String companyName;
    private String creditCode;
    private String companyType;
    private String industry;
    private String scale;
    private String contactName;
    private String contactPhone;
    private String contactEmail;
    private String logo;
    private String description;
    private Integer status;        // 0待审核,1通过,2拒绝
    private String rejectReason;   // 拒绝原因
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;
    private Long reviewerId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}