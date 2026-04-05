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
public class StudentInfoResponse {

    private Long id;
    private String studentNumber;  // 学号
    private String name;           // 姓名
    private Integer gender;        // 1男,2女
    private String phone;          // 手机号
    private String email;          // 邮箱
    private String avatar;         // 头像URL
    private Long departmentId;     // 院系ID
    private String departmentName; // 院系名称（可选，前端展示用）
    private Long classId;          // 班级ID
    private String className;      // 班级名称（可选）
    private Integer status;        // 状态
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}