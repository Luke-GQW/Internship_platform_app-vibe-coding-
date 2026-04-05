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
public class MentorDetailResponse {

    private Long id;             // 导师ID
    private String name;         // 导师姓名
    private String username;     // 登录账号
    private String phone;        // 联系电话
    private String email;        // 邮箱
    private String position;     // 职位
    private String department;   // 部门
    private String introduction; // 个人简介
    private Integer status;       // 状态：1-启用，0-禁用
    private String enterpriseName; // 企业名称
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
}