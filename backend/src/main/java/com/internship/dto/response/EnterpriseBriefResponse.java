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
public class EnterpriseBriefResponse {

    private Long id;             // 企业ID
    private String name;         // 企业名称
    private String contact;      // 联系人
    private String phone;        // 联系电话
    private Integer status;       // 状态：0-待审核，1-已通过，2-已拒绝
    private LocalDateTime createTime; // 创建时间
}