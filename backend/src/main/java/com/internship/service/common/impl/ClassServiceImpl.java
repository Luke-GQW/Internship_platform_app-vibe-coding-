package com.internship.service.common.impl;

import com.internship.entity.Class;
import com.internship.repository.ClassRepository;
import com.internship.service.common.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassServiceImpl implements ClassService {
    
    @Autowired
    private ClassRepository classRepository;
    
    @Override
    public List<Class> findAll() {
        return classRepository.findAll();
    }
    
    @Override
    public Class findById(Long id) {
        return classRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("班级不存在"));
    }
    
    @Override
    public Class findByCode(String code) {
        return classRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("班级不存在"));
    }
}
