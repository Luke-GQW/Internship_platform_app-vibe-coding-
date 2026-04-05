package com.internship.repository;

import com.internship.entity.Internship;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {

    Optional<Internship> findByStudentId(Long studentId);

    Page<Internship> findByStudentId(Long studentId, Pageable pageable);

    Page<Internship> findByTeacherId(Long teacherId, Pageable pageable);

    Page<Internship> findByEnterpriseId(Long enterpriseId, Pageable pageable);

    @Query("SELECT i FROM Internship i WHERE i.teacherId = :teacherId AND i.status = :status")
    Page<Internship> findByTeacherIdAndStatus(@Param("teacherId") Long teacherId,
                                              @Param("status") Integer status,
                                              Pageable pageable);

    List<Internship> findByEnterpriseId(Long enterpriseId);

    List<Internship> findByStatus(Integer status);
}