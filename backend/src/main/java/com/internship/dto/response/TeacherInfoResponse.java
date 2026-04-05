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
public class TeacherInfoResponse {

    private Long id;
    private String username;       // 工号
    private String name;           // 姓名
    private Integer gender;        // 1男,2女
    private String phone;
    private String email;
    private String avatar;
    private String idCard;         // 身份证号（脱敏显示）
    private Integer status;        // 状态
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}