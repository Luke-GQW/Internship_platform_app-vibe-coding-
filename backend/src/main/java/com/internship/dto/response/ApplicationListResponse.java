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
public class ApplicationListResponse {

    private Long id;             // 申请ID
    private Long studentId;      // 学生ID
    private String studentName;  // 学生姓名
    private String studentNumber; // 学号
    private Long jobId;          // 岗位ID
    private String jobName;      // 岗位名称
    private Integer status;       // 状态：0-待处理，1-已通过，2-已拒绝
    private LocalDateTime createTime; // 创建时间
}