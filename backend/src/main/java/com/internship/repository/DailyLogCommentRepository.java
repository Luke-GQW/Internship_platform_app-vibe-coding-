package com.internship.repository;

import com.internship.entity.DailyLogComment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DailyLogCommentRepository extends JpaRepository<DailyLogComment, Long> {

    // 根据日志ID查询所有评论
    List<DailyLogComment> findByDailyLogId(Long dailyLogId);

    // 根据日志ID分页查询评论
    Page<DailyLogComment> findByDailyLogId(Long dailyLogId, Pageable pageable);

    // 根据评论者ID和类型查询
    List<DailyLogComment> findByCommenterIdAndCommenterType(Long commenterId, Integer commenterType);

    // 查询某个日志的最新评论
    @Query("SELECT c FROM DailyLogComment c WHERE c.dailyLogId = :dailyLogId ORDER BY c.createdAt DESC")
    List<DailyLogComment> findLatestComments(@Param("dailyLogId") Long dailyLogId, Pageable pageable);
}