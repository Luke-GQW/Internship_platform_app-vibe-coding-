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
public class MentorListResponse {

    private Long id;             // 导师ID
    private String name;         // 导师姓名
    private String username;     // 登录账号
    private String phone;        // 联系电话
    private String position;     // 职位
    private Integer status;       // 状态：1-启用，0-禁用
    private LocalDateTime createTime; // 创建时间
}