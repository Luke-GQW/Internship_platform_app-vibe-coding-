package com.internship.repository;

import com.internship.entity.DailyLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface DailyLogRepository extends JpaRepository<DailyLog, Long> {

    Page<DailyLog> findByStudentId(Long studentId, Pageable pageable);

    Page<DailyLog> findByInternshipId(Long internshipId, Pageable pageable);

    @Query("SELECT d FROM DailyLog d WHERE d.studentId = :studentId AND d.logDate BETWEEN :startDate AND :endDate")
    List<DailyLog> findByStudentIdAndDateRange(@Param("studentId") Long studentId,
                                               @Param("startDate") LocalDate startDate,
                                               @Param("endDate") LocalDate endDate);

    Optional<DailyLog> findByStudentIdAndLogDate(Long studentId, LocalDate logDate);

    Page<DailyLog> findByStudentIdAndStatus(Long studentId, Integer status, Pageable pageable);
}