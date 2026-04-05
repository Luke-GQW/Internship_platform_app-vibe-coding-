package com.internship.repository;

import com.internship.entity.EnterpriseMentor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnterpriseMentorRepository extends JpaRepository<EnterpriseMentor, Long> {

    Optional<EnterpriseMentor> findByUsername(String username);

    List<EnterpriseMentor> findByEnterpriseId(Long enterpriseId);

    Page<EnterpriseMentor> findByEnterpriseId(Long enterpriseId, Pageable pageable);

    boolean existsByEnterpriseIdAndUsername(Long enterpriseId, String username);
}