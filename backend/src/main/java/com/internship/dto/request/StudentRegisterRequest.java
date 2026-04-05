package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.*;

@Data
public class StudentRegisterRequest {

    @NotBlank(message = "学号不能为空")
    @Size(min = 6, max = 20, message = "学号长度为6-20位")
    private String studentNumber;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度为6-20位")
    private String password;

    @NotBlank(message = "姓名不能为空")
    private String name;

    @NotNull(message = "性别不能为空")
    private Integer gender; // 1男,2女

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    @Email(message = "邮箱格式不正确")
    private String email;

    private Long departmentId; // 院系ID

    private Long classId;      // 班级ID
}