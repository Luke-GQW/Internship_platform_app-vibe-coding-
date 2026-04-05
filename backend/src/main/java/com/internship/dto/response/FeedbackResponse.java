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
public class FeedbackResponse {

    private Long id;             // 反馈ID
    private String content;       // 反馈内容
    private String type;          // 反馈类型
    private Integer status;       // 状态：0-待处理，1-已处理
    private String reply;         // 回复内容
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime replyTime; // 回复时间
}