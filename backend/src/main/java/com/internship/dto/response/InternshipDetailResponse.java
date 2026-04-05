package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InternshipDetailResponse {

    private Long id;
    private Long studentId;
    private String studentName;      // 学生姓名
    private String studentNumber;    // 学号
    private Long jobId;
    private String jobTitle;         // 岗位名称
    private Long enterpriseId;
    private String enterpriseName;   // 企业名称
    private Long mentorId;
    private String mentorName;       // 导师姓名
    private Long teacherId;
    private String teacherName;      // 指导教师姓名
    private Integer status;          // 0待审核,1进行中,2已结束,3驳回等
    private String auditComment;     // 审核意见
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal finalScore;   // 最终成绩
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}