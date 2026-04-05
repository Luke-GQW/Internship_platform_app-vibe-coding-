package com.internship.controller.common;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.NoticeDetailResponse;
import com.internship.dto.response.NoticeListResponse;
import com.internship.dto.response.PageResult;
import com.internship.service.common.NoticeService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/notice")
@Tag(name = "公告通知接口", description = "公告列表、详情查询")
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping("/list")
    @Operation(summary = "分页获取公告列表")
    public Result<PageResult<NoticeListResponse>> listNotices(@Valid PageQuery pageRequest) {
        PageResult<NoticeListResponse> result = noticeService.getNoticeList(pageRequest);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    @Operation(summary = "获取公告详情")
    public Result<NoticeDetailResponse> getNoticeDetail(@PathVariable Long id) {
        NoticeDetailResponse detail = noticeService.getNoticeDetail(id);
        return Result.success(detail);
    }
}