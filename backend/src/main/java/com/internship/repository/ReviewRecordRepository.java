package com.internship.repository;

import com.internship.entity.ReviewRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRecordRepository extends JpaRepository<ReviewRecord, Long> {

    // 根据业务类型和业务ID查询审核记录
    List<ReviewRecord> findByBusinessTypeAndBusinessId(Integer businessType, Long businessId);

    // 分页查询某业务的审核记录
    Page<ReviewRecord> findByBusinessTypeAndBusinessId(Integer businessType, Long businessId, Pageable pageable);

    // 根据审核者ID查询
    List<ReviewRecord> findByReviewerId(Long reviewerId);

    // 查询最近的一条审核记录
    Optional<ReviewRecord> findFirstByBusinessTypeAndBusinessIdOrderByCreatedAtDesc(Integer businessType, Long businessId);
}