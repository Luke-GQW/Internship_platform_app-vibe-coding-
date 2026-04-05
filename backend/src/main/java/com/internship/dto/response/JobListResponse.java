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
public class JobListResponse {

    private Long id;             // 岗位ID
    private String title;         // 岗位名称
    private String location;      // 工作地点
    private String salary;        // 薪资范围
    private Integer recruitCount; // 招聘人数
    private Integer status;       // 状态：0-草稿，1-待审核，2-已发布，3-已下架
    private Integer applicationCount; // 申请人数
    private LocalDateTime createTime; // 创建时间
}