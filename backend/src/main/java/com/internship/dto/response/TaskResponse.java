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
public class TaskResponse {

    private Long id;
    private String title;
    private String content;
    private Integer type;    // 1审核任务,2提醒
    private Integer status;  // 0未处理,1已处理
    private Long relatedId;  // 关联业务ID
    private LocalDateTime createdAt;
}