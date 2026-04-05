package com.internship.repository;

import com.internship.entity.Class;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClassRepository extends JpaRepository<Class, Long> {

    // 根据编码查询
    Optional<Class> findByCode(String code);

    // 根据名称查询
    Optional<Class> findByName(String name);
}