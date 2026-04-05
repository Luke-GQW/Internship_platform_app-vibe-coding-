package com.internship.repository;

import com.internship.entity.EnterpriseAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnterpriseAssessmentRepository extends JpaRepository<EnterpriseAssessment, Long> {

    // 根据实习ID查询
    Optional<EnterpriseAssessment> findByInternshipId(Long internshipId);

    // 根据企业ID查询
    List<EnterpriseAssessment> findByEnterpriseId(Long enterpriseId);

    // 根据导师ID查询
    List<EnterpriseAssessment> findByMentorId(Long mentorId);

    // 查询最新版本的评价（按版本倒序）
    @Query("SELECT e FROM EnterpriseAssessment e WHERE e.internshipId = :internshipId ORDER BY e.version DESC")
    List<EnterpriseAssessment> findLatestByInternshipId(@Param("internshipId") Long internshipId);
}