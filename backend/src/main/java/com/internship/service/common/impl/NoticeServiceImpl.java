package com.internship.service.common.impl;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.NoticeDetailResponse;
import com.internship.dto.response.NoticeListResponse;
import com.internship.dto.response.PageResult;
import com.internship.entity.Notice;
import com.internship.repository.NoticeRepository;
import com.internship.service.common.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeRepository noticeRepository;

    @Override
    public PageResult<NoticeListResponse> getNoticeList(PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<Notice> page = noticeRepository.findPublishedNotices(LocalDateTime.now(), pageable);
        Page<NoticeListResponse> dtoPage = page.map(this::toListResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public NoticeDetailResponse getNoticeDetail(Long id) {
        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("公告不存在"));
        return toDetailResponse(notice);
    }

    private NoticeListResponse toListResponse(Notice notice) {
        return NoticeListResponse.builder()
                .id(notice.getId())
                .title(notice.getTitle())
                .author(notice.getPublisher())
                .publishTime(notice.getPublishedAt())
                .build();
    }

    private NoticeDetailResponse toDetailResponse(Notice notice) {
        return NoticeDetailResponse.builder()
                .id(notice.getId())
                .title(notice.getTitle())
                .content(notice.getContent())
                .author(notice.getPublisher())
                .publishTime(notice.getPublishedAt())
                .build();
    }
}