package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {

    private List<T> content;      // 当前页数据
    private int page;             // 当前页码
    private int size;             // 每页大小
    private long totalElements;   // 总记录数
    private int totalPages;       // 总页数
    private boolean first;        // 是否第一页
    private boolean last;         // 是否最后一页

    /**
     * 从 Spring Data Page 对象构建 PageResult
     */
    public static <T> PageResult<T> fromPage(Page<T> page) {
        return PageResult.<T>builder()
                .content(page.getContent())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .first(page.isFirst())
                .last(page.isLast())
                .build();
    }
}