package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class StudentUpdateRequest {

    @NotBlank(message = "姓名不能为空")
    private String name;         // 学生姓名

    @NotBlank(message = "联系电话不能为空")
    private String phone;        // 联系电话

    @NotBlank(message = "邮箱不能为空")
    private String email;        // 邮箱

    private String avatar;        // 头像

    private Long departmentId;    // 院系ID
    private Long classId;         // 班级ID

    private String password;      // 密码（可选，为空则不修改）
}