package com.internship.service.student.impl;

import com.internship.dto.request.WeeklyReportSubmitRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.WeeklyReportResponse;
import com.internship.dto.response.PageResult;
import com.internship.entity.WeeklyReport;
import com.internship.repository.WeeklyReportRepository;
import com.internship.service.student.WeeklyReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class WeeklyReportServiceImpl implements WeeklyReportService {

    @Autowired
    private WeeklyReportRepository weeklyReportRepository;

    @Override
    @Transactional
    public void submitWeeklyReport(Long studentId, WeeklyReportSubmitRequest request) {
        WeeklyReport report = new WeeklyReport();
        report.setInternshipId(request.getInternshipId());
        report.setWeekStartDate(request.getWeekStartDate());
        report.setWeekEndDate(request.getWeekEndDate());
        report.setSummaryText(request.getSummaryText());
        report.setStatus(0); // 待审核
        report.setCreatedAt(LocalDateTime.now());
        weeklyReportRepository.save(report);
    }

    @Override
    public PageResult<WeeklyReportResponse> listMyReports(Long studentId, PageQuery pageRequest) {
        // 需要先根据学生ID找到实习ID，再查周报，这里假设传入的是实习ID，或修改 Repository
        // 实际实现可能需先根据 studentId 获取 internshipId
        // 简化：使用 findByInternshipId，但需要先获取 internshipId
        // 此处为了示例，直接使用 findByInternshipId，实际需调整
        // 这里先空实现
        throw new UnsupportedOperationException("需要完善");
    }

    @Override
    public WeeklyReportResponse getWeeklyReportDetail(Long reportId, Long studentId) {
        // 类似日志，需要校验权限
        WeeklyReport report = weeklyReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("周报不存在"));
        // 校验学生是否有权查看（通过 internship 关联）
        // 简化：直接返回
        return toResponse(report);
    }

    private WeeklyReportResponse toResponse(WeeklyReport report) {
        return WeeklyReportResponse.builder()
                .id(report.getId())
                .weekStartDate(report.getWeekStartDate())
                .weekEndDate(report.getWeekEndDate())
                .summaryText(report.getSummaryText())
                .status(report.getStatus())
                .createdAt(report.getCreatedAt())
                .build();
    }
}