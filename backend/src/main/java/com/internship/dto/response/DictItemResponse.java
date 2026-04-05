package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DictItemResponse {

    private String value;      // 字典项值
    private String label;      // 字典项标签
    private String code;       // 字典编码
    private Integer sort;      // 排序值
    private String remark;     // 备注
}