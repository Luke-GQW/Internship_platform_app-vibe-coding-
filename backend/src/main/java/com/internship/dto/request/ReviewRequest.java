package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.NotNull;

@Data
public class ReviewRequest {

    @NotNull(message = "审核结果不能为空")
    private Integer result; // 1通过,2拒绝

    private String comment; // 审核意见（拒绝时必填，可另行校验）
}