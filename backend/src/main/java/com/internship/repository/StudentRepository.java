package com.internship.repository;

import com.internship.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentNumber(String studentNumber);

    Optional<Student> findByPhone(String phone);

    Optional<Student> findByEmail(String email);

    @Query("SELECT s FROM Student s WHERE s.studentNumber IN :studentNumbers")
    List<Student> findByStudentNumberIn(@Param("studentNumbers") List<String> studentNumbers);

    @Query("SELECT s FROM Student s WHERE s.studentNumber IN :studentNumbers AND (s.studentNumber LIKE %:keyword% OR s.name LIKE %:keyword%)")
    List<Student> findByStudentNumberInAndStudentNumberContainingOrNameContaining(@Param("studentNumbers") List<String> studentNumbers, @Param("keyword") String keyword1, @Param("keyword") String keyword2);
}