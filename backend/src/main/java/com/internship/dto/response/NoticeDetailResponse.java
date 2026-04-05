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
public class NoticeDetailResponse {

    private Long id;             // 公告ID
    private String title;         // 公告标题
    private String content;       // 公告内容
    private String author;        // 发布人
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime publishTime; // 发布时间
    private Integer status;       // 状态：0-草稿，1-已发布
}