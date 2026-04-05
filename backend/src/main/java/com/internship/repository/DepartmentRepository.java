package com.internship.repository;

import com.internship.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // 根据编码查询
    Optional<Department> findByCode(String code);

    // 根据名称查询
    Optional<Department> findByName(String name);
}