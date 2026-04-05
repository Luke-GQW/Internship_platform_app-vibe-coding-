package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.NotNull;

@Data
public class ApplicationHandleRequest {

    @NotNull(message = "处理结果不能为空")
    private Integer result; // 1通过,2拒绝

    private String feedback; // 反馈意见（拒绝时可填写原因）
}