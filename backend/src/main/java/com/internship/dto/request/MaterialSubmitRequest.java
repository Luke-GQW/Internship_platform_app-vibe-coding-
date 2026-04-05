package com.internship.dto.request;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class MaterialSubmitRequest {

    @NotNull(message = "实习ID不能为空")
    private Long internshipId;

    @NotNull(message = "材料类型不能为空")
    private Integer type;   // 1实习协议,2实习报告等

    private String fileUrl; // 文件URL（上传后得到）

    private String contentText; // 文本内容

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline; // 截止日期
}