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
public class WeeklyReportResponse {

    private Long id;
    private Long internshipId;
    private LocalDate weekStartDate;
    private LocalDate weekEndDate;
    private String summaryText;
    private Integer status;         // 0待审核,1通过,2拒绝
    private LocalDateTime createdAt;
}