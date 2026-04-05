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
public class EnterpriseDetailResponse {

    private Long id;             // 企业ID
    private String name;         // 企业名称
    private String address;      // 企业地址
    private String contact;      // 联系人
    private String phone;        // 联系电话
    private String email;        // 邮箱
    private String businessLicense; // 营业执照
    private String industry;     // 所属行业
    private String scale;        // 企业规模
    private String introduction; // 企业简介
    private Integer status;       // 状态：0-待审核，1-已通过，2-已拒绝
    private String rejectReason; // 拒绝原因
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime auditTime; // 审核时间
}