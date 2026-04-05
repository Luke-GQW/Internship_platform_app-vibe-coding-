package com.internship.service.student.impl;

import com.internship.dto.request.DailyLogSubmitRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.DailyLogResponse;
import com.internship.dto.response.PageResult;
import com.internship.entity.DailyLog;
import com.internship.repository.DailyLogRepository;
import com.internship.service.common.FileService;
import com.internship.service.student.DailyLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class DailyLogServiceImpl implements DailyLogService {

    @Autowired
    private DailyLogRepository dailyLogRepository;

    @Autowired
    private FileService fileService;

    @Override
    @Transactional
    public void submitDailyLog(Long studentId, DailyLogSubmitRequest request) {
        DailyLog log = new DailyLog();
        log.setStudentId(studentId);
        log.setInternshipId(request.getInternshipId());
        log.setLogDate(request.getLogDate());
        log.setWorkContent(request.getWorkContent());
        log.setSkillApply(request.getSkillApply());
        log.setProblemSolution(request.getProblemSolution());
        log.setReflection(request.getReflection());
        if (request.getAttachment() != null && !request.getAttachment().isEmpty()) {
            log.setAttachment(request.getAttachment());
        }
        log.setStatus(0); // 待审核
        log.setCreatedAt(LocalDateTime.now());
        log.setUpdatedAt(LocalDateTime.now());
        dailyLogRepository.save(log);
    }

    @Override
    public PageResult<DailyLogResponse> listMyLogs(Long studentId, PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<DailyLog> page = dailyLogRepository.findByStudentId(studentId, pageable);
        Page<DailyLogResponse> dtoPage = page.map(this::toResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public DailyLogResponse getDailyLogDetail(Long logId, Long studentId) {
        DailyLog log = dailyLogRepository.findById(logId)
                .orElseThrow(() -> new RuntimeException("日志不存在"));
        if (!log.getStudentId().equals(studentId)) {
            throw new RuntimeException("无权查看此日志");
        }
        return toResponse(log);
    }

    private DailyLogResponse toResponse(DailyLog log) {
        return DailyLogResponse.builder()
                .id(log.getId())
                .logDate(log.getLogDate())
                .workContent(log.getWorkContent())
                .skillApply(log.getSkillApply())
                .problemSolution(log.getProblemSolution())
                .reflection(log.getReflection())
                .attachment(log.getAttachment())
                .status(log.getStatus())
                .createdAt(log.getCreatedAt())
                .build();
    }
}