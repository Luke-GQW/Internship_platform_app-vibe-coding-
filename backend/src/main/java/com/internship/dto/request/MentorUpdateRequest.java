package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class MentorUpdateRequest {

    @NotBlank(message = "导师姓名不能为空")
    private String name;         // 导师姓名

    @NotBlank(message = "联系电话不能为空")
    private String phone;        // 联系电话

    @NotBlank(message = "邮箱不能为空")
    private String email;        // 邮箱

    @NotBlank(message = "职位不能为空")
    private String position;     // 职位

    private String department;   // 部门
    private String introduction; // 个人简介

    @NotNull(message = "状态不能为空")
    private Integer status;       // 状态：1-启用，0-禁用

    private String password;     // 登录密码（可选，为空则不修改）
}