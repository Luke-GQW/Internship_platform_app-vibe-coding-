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
public class JobDetailResponse {

    private Long id;             // 岗位ID
    private String title;         // 岗位名称
    private String description;   // 岗位描述
    private String requirements;  // 岗位要求
    private String location;      // 工作地点
    private Integer recruitCount; // 招聘人数
    private String salary;        // 薪资范围
    private String contact;       // 联系方式
    private Integer status;       // 状态：0-草稿，1-待审核，2-已发布，3-已下架
    private String enterpriseName; // 企业名称
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime publishTime; // 发布时间
}