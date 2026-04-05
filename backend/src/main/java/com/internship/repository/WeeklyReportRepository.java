package com.internship.repository;

import com.internship.entity.WeeklyReport;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface WeeklyReportRepository extends JpaRepository<WeeklyReport, Long> {

    // 根据实习ID查询所有周报
    List<WeeklyReport> findByInternshipId(Long internshipId);

    // 根据实习ID分页查询周报
    Page<WeeklyReport> findByInternshipId(Long internshipId, Pageable pageable);

    // 根据实习ID和状态查询
    List<WeeklyReport> findByInternshipIdAndStatus(Long internshipId, Integer status);

    // 查询指定日期范围内的周报
    List<WeeklyReport> findByWeekStartDateBetween(LocalDate start, LocalDate end);

    // 根据周报ID和实习ID查询（用于权限校验）
    Optional<WeeklyReport> findByIdAndInternshipId(Long id, Long internshipId);
}