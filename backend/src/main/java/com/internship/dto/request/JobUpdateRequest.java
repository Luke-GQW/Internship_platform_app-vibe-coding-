package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class JobUpdateRequest {

    @NotBlank(message = "岗位名称不能为空")
    private String title;         // 岗位名称

    @NotBlank(message = "岗位描述不能为空")
    private String description;   // 岗位描述

    @NotBlank(message = "岗位要求不能为空")
    private String requirements;  // 岗位要求

    @NotBlank(message = "工作地点不能为空")
    private String location;      // 工作地点

    @NotNull(message = "招聘人数不能为空")
    private Integer recruitCount; // 招聘人数

    @NotBlank(message = "薪资范围不能为空")
    private String salary;        // 薪资范围

    @NotBlank(message = "联系方式不能为空")
    private String contact;       // 联系方式

    @NotNull(message = "岗位状态不能为空")
    private Integer status;       // 状态：0-草稿，1-待审核，2-已发布，3-已下架
}