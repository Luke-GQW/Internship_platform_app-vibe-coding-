package com.internship.repository;

import com.internship.entity.WeeklyReportComment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeeklyReportCommentRepository extends JpaRepository<WeeklyReportComment, Long> {

    // 根据周报ID查询所有评论
    List<WeeklyReportComment> findByWeeklyReportId(Long weeklyReportId);

    // 根据周报ID分页查询评论
    Page<WeeklyReportComment> findByWeeklyReportId(Long weeklyReportId, Pageable pageable);

    // 根据评论者ID和类型查询
    List<WeeklyReportComment> findByCommenterIdAndCommenterType(Long commenterId, String commenterType);

    // 查询某个周报的最新评论
    @Query("SELECT c FROM WeeklyReportComment c WHERE c.weeklyReportId = :weeklyReportId ORDER BY c.createdAt DESC")
    List<WeeklyReportComment> findLatestComments(@Param("weeklyReportId") Long weeklyReportId, Pageable pageable);
}