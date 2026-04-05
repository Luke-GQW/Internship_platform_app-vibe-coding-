package com.internship.repository;

import com.internship.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    Page<Job> findByEnterpriseId(Long enterpriseId, Pageable pageable);

    Page<Job> findByStatus(Integer status, Pageable pageable);

    @Query("SELECT j FROM Job j WHERE j.enterpriseId = :enterpriseId AND j.status = :status")
    Page<Job> findByEnterpriseIdAndStatus(@Param("enterpriseId") Long enterpriseId,
                                          @Param("status") Integer status,
                                          Pageable pageable);

    List<Job> findByEnterpriseIdAndStatus(Long enterpriseId, Integer status);
}