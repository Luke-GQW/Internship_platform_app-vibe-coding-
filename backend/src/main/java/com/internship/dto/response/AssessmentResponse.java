package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentResponse {

    private Long id;             // 评价ID
    private Long studentId;      // 学生ID
    private String studentName;  // 学生姓名
    private Integer score;        // 评分
    private String content;       // 评价内容
    private String suggestions;   // 建议
    private String attachment;    // 附件
    private String assessor;      // 评价人
    private Integer type;         // 评价类型：1-企业评价，2-教师评价
    private LocalDateTime createTime; // 创建时间
}