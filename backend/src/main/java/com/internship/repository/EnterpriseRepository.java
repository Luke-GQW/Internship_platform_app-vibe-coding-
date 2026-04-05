package com.internship.repository;

import com.internship.entity.Enterprise;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EnterpriseRepository extends JpaRepository<Enterprise, Long> {

    Optional<Enterprise> findByContactEmail(String email);

    Optional<Enterprise> findByCreditCode(String creditCode);

    Page<Enterprise> findByStatus(Integer status, Pageable pageable);
}