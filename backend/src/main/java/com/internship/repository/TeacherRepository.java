package com.internship.repository;

import com.internship.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    Optional<Teacher> findByUsername(String username);

    Optional<Teacher> findByPhone(String phone);

    Optional<Teacher> findByEmail(String email);
}