package com.internship.controller.common;

import com.internship.entity.Department;
import com.internship.service.common.DepartmentService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
@Tag(name = "院系管理接口", description = "院系列表查询")
public class DepartmentController {
    
    @Autowired
    private DepartmentService departmentService;
    
    @GetMapping("/list")
    @Operation(summary = "获取所有院系列表")
    public Result<List<Department>> getDepartments() {
        List<Department> departments = departmentService.findAll();
        return Result.success(departments);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "根据 ID 获取院系详情")
    public Result<Department> getDepartmentById(@PathVariable Long id) {
        Department department = departmentService.findById(id);
        return Result.success(department);
    }
}
