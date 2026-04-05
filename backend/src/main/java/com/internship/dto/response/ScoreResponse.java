package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScoreResponse {

    private BigDecimal finalScore;        // 最终成绩
    private BigDecimal enterpriseScore;   // 企业评分
    private String enterpriseComment;     // 企业评语
    private BigDecimal teacherScore;      // 教师评分
    private String teacherComment;        // 教师评语
}