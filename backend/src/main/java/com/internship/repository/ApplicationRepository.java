package com.internship.repository;

import com.internship.entity.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    Page<Application> findByJobId(Long jobId, Pageable pageable);

    Page<Application> findByStudentId(Long studentId, Pageable pageable);

    @Query("SELECT a FROM Application a WHERE a.jobId IN (SELECT j.id FROM Job j WHERE j.enterpriseId = :enterpriseId)")
    Page<Application> findByEnterpriseId(@Param("enterpriseId") Long enterpriseId, Pageable pageable);

    @Query("SELECT a FROM Application a WHERE a.jobId IN (SELECT j.id FROM Job j WHERE j.enterpriseId = :enterpriseId) " +
           "AND (:status IS NULL OR a.status = :status)")
    Page<Application> findByEnterpriseIdAndStatus(@Param("enterpriseId") Long enterpriseId,
                                                  @Param("status") Integer status,
                                                  Pageable pageable);

    Optional<Application> findByStudentIdAndJobId(Long studentId, Long jobId);

    List<Application> findByInternshipId(Long internshipId);
}