package com.internship.service.common;

import com.internship.dto.response.NoticeDetailResponse;
import com.internship.dto.response.NoticeListResponse;
import com.internship.dto.response.PageResult;
import com.internship.dto.request.PageQuery;

public interface NoticeService {

    /**
     * 分页获取公告列表
     */
    PageResult<NoticeListResponse> getNoticeList(PageQuery pageRequest);

    /**
     * 获取公告详情
     */
    NoticeDetailResponse getNoticeDetail(Long id);
}