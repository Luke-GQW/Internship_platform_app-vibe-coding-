package com.internship.repository;

import com.internship.entity.Material;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {

    // 根据学生ID查询所有材料
    List<Material> findByStudentId(Long studentId);

    // 根据学生ID分页查询
    Page<Material> findByStudentId(Long studentId, Pageable pageable);

    // 根据实习ID查询
    List<Material> findByInternshipId(Long internshipId);

    // 根据实习ID和类型查询
    List<Material> findByInternshipIdAndType(Long internshipId, Integer type);

    // 查询待审核的材料（状态为0）
    List<Material> findByStatus(Integer status);

    // 根据教师ID查询需要审核的材料（教师所指导学生的材料）
    @Query("SELECT m FROM Material m WHERE m.teacherId = :teacherId AND m.status = 0")
    List<Material> findPendingMaterialsByTeacher(@Param("teacherId") Long teacherId);

    // 查询学生最新版本材料（按版本倒序）
    @Query("SELECT m FROM Material m WHERE m.studentId = :studentId AND m.type = :type ORDER BY m.version DESC")
    List<Material> findLatestVersionByStudentAndType(@Param("studentId") Long studentId, @Param("type") Integer type);
}