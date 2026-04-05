package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class AssessmentRequest {

    @NotNull(message = "评分不能为空")
    private Integer score;        // 评分

    @NotBlank(message = "评价内容不能为空")
    private String content;       // 评价内容

    private String suggestions;   // 建议
    private String attachment;    // 附件
}