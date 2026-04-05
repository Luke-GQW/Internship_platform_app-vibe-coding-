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
public class MaterialDetailResponse {

    private Long id;
    private Long studentId;
    private Long internshipId;
    private Integer type;           // 材料类型
    private String fileUrl;         // 文件URL
    private String contentText;     // 文本内容
    private Integer version;        // 版本号
    private LocalDate deadline;
    private Integer status;         // 0待审核,1通过,2拒绝
    private String rejectReason;
    private Long mentorId;
    private Long teacherId;
    private LocalDateTime notifyAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}