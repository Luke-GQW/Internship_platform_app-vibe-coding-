package com.internship.service.common;

import com.internship.entity.Department;
import java.util.List;

public interface DepartmentService {
    
    /**
     * 获取所有院系
     */
    List<Department> findAll();
    
    /**
     * 根据 ID 获取院系
     */
    Department findById(Long id);
    
    /**
     * 根据编码获取院系
     */
    Department findByCode(String code);
}
