package com.internship.service.common.impl;

import com.internship.entity.Department;
import com.internship.repository.DepartmentRepository;
import com.internship.service.common.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Override
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }
    
    @Override
    public Department findById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("院系不存在"));
    }
    
    @Override
    public Department findByCode(String code) {
        return departmentRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("院系不存在"));
    }
}
