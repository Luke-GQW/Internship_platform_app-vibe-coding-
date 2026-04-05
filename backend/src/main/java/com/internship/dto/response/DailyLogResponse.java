package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyLogResponse {

    private Long id;
    private Long studentId;
    private Long internshipId;
    private LocalDate logDate;
    private String workContent;
    private String skillApply;
    private String problemSolution;
    private String reflection;
    private String attachment;      // 附件URL
    private Integer status;         // 0待审核,1通过,2拒绝
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}