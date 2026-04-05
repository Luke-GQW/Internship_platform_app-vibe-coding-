package com.internship.dto.request;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class JobPublishRequest {

    @NotBlank(message = "岗位名称不能为空")
    private String title;

    @NotBlank(message = "岗位描述不能为空")
    private String description;

    @NotBlank(message = "岗位要求不能为空")
    private String requirement;

    private String majorRequirement; // 专业要求

    @NotBlank(message = "工作地点不能为空")
    private String location;

    @NotNull(message = "招聘人数不能为空")
    private Integer headcount;

    private String salary; // 薪资待遇

    @NotNull(message = "截止日期不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline;
}