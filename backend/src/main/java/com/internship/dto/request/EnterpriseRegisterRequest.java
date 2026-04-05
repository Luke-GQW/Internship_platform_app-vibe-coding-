package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.*;

@Data
public class EnterpriseRegisterRequest {

    @NotBlank(message = "企业名称不能为空")
    private String companyName;

    @NotBlank(message = "统一社会信用代码不能为空")
    @Size(min = 18, max = 18, message = "统一社会信用代码为18位")
    private String creditCode;

    private String companyType;   // 企业类型

    private String industry;      // 所属行业

    private String scale;         // 企业规模

    @NotBlank(message = "联系人姓名不能为空")
    private String contactName;

    @NotBlank(message = "联系人手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String contactPhone;

    @Email(message = "邮箱格式不正确")
    private String contactEmail;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, message = "密码至少6位")
    private String password;      // 密码

    private String logo;          // Logo URL

    private String description;   // 企业简介
}