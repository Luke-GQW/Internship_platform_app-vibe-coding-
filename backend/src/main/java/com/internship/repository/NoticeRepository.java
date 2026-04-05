package com.internship.repository;

import com.internship.entity.Notice;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NoticeRepository extends JpaRepository<Notice, Long> {

    // 根据目标角色查询（all 或 指定角色）
    @Query("SELECT n FROM Notice n WHERE n.target = 'all' OR n.target = :target")
    Page<Notice> findByTarget(@Param("target") String target, Pageable pageable);

    // 查询已发布的公告（published_at <= now）
    @Query("SELECT n FROM Notice n WHERE n.publishedAt <= :now ORDER BY n.publishedAt DESC")
    List<Notice> findPublishedNotices(@Param("now") LocalDateTime now);

    // 分页查询已发布的公告
    @Query("SELECT n FROM Notice n WHERE n.publishedAt <= :now ORDER BY n.publishedAt DESC")
    Page<Notice> findPublishedNotices(@Param("now") LocalDateTime now, Pageable pageable);

    // 根据类型查询
    List<Notice> findByType(Integer type);
}