package com.internship.dto.request;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class WeeklyReportSubmitRequest {

    @NotNull(message = "实习ID不能为空")
    private Long internshipId;

    @NotNull(message = "周开始日期不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate weekStartDate;

    @NotNull(message = "周结束日期不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate weekEndDate;

    @NotBlank(message = "周报内容不能为空")
    private String summaryText;
}