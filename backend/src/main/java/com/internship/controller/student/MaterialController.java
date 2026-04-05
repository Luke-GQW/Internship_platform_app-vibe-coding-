package com.internship.controller.student;

import com.internship.dto.request.MaterialSubmitRequest;
import com.internship.dto.response.MaterialDetailResponse;
import com.internship.security.UserDetailsImpl;
import com.internship.service.student.MaterialService;
import com.internship.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/student/material")
@PreAuthorize("hasRole('STUDENT')")
@Tag(name = "实习材料接口", description = "实习材料提交、版本管理")
public class MaterialController {

    @Autowired
    private MaterialService materialService;

    @PostMapping("/submit")
    @Operation(summary = "提交实习材料")
    public Result<?> submitMaterial(@Valid @RequestBody MaterialSubmitRequest request,
                                    @AuthenticationPrincipal UserDetailsImpl user) {
        materialService.submitMaterial(user.getId(), request);
        return Result.success("提交成功");
    }

    @GetMapping("/list")
    @Operation(summary = "获取我的材料列表")
    public Result<List<MaterialDetailResponse>> listMaterials(@AuthenticationPrincipal UserDetailsImpl user) {
        List<MaterialDetailResponse> list = materialService.listMaterials(user.getId());
        return Result.success(list);
    }

    @GetMapping("/{materialId}")
    @Operation(summary = "获取材料详情")
    public Result<MaterialDetailResponse> getMaterialDetail(@PathVariable Long materialId,
                                                            @AuthenticationPrincipal UserDetailsImpl user) {
        MaterialDetailResponse detail = materialService.getMaterialDetail(materialId, user.getId());
        return Result.success(detail);
    }
}