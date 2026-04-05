package com.internship.controller.common;

import com.internship.entity.Class;
import com.internship.service.common.ClassService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/class")
@Tag(name = "班级管理接口", description = "班级列表查询")
public class ClassController {
    
    @Autowired
    private ClassService classService;
    
    @GetMapping("/list")
    @Operation(summary = "获取所有班级列表")
    public Result<List<Class>> getClasses() {
        List<Class> classes = classService.findAll();
        return Result.success(classes);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取班级详情")
    public Result<Class> getClassById(@PathVariable Long id) {
        Class clazz = classService.findById(id);
        return Result.success(clazz);
    }
}
