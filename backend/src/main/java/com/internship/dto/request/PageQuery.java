package com.internship.dto.request;

import lombok.Data;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import javax.validation.constraints.Min;

@Data
public class PageQuery {

    @Min(value = 0, message = "页码不能小于0")
    private Integer page = 0; // 页码，从0开始

    @Min(value = 1, message = "每页大小不能小于1")
    private Integer size = 10; // 每页大小

    private String sort; // 排序字段，例如 "createdAt"

    private String order = "desc"; // 排序方向：asc/desc

    /**
     * 转换为 Spring Data JPA 的 Pageable 对象
     */
    public Pageable toPageable() {
        Sort.Direction direction = "asc".equalsIgnoreCase(order) ? Sort.Direction.ASC : Sort.Direction.DESC;
        if (sort != null && !sort.trim().isEmpty()) {
            return org.springframework.data.domain.PageRequest.of(page, size, Sort.by(direction, sort));
        } else {
            return org.springframework.data.domain.PageRequest.of(page, size);
        }
    }
}