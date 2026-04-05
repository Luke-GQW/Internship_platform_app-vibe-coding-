package com.internship.dto.request;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class DailyLogSubmitRequest {

    @NotNull(message = "实习ID不能为空")
    private Long internshipId;

    @NotNull(message = "日志日期不能为空")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate logDate;

    @NotBlank(message = "工作内容不能为空")
    private String workContent;

    private String skillApply;        // 技能运用

    private String problemSolution;   // 问题与解决

    private String reflection;        // 反思总结

    private String attachment;        // 附件URL（可选）
}