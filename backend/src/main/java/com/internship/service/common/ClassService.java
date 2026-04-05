package com.internship.service.common;

import com.internship.entity.Class;
import java.util.List;

public interface ClassService {
    
    /**
     * 获取所有班级
     */
    List<Class> findAll();
    
    /**
     * 根据 ID 获取班级
     */
    Class findById(Long id);
    
    /**
     * 根据编码获取班级
     */
    Class findByCode(String code);
}
