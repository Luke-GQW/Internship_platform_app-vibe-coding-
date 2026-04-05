package com.internship.dto.request;

import lombok.Data;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;

@Data
public class EvaluationRequest {

    private Long mentorId; // 评价的导师ID（可选）

    @DecimalMin(value = "0.0", message = "评分不能小于0")
    @DecimalMax(value = "100.0", message = "评分不能大于100")
    private BigDecimal score; // 分数

    @NotBlank(message = "评价内容不能为空")
    private String comment; // 评语
}