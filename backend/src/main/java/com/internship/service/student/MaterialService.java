package com.internship.service.student;

import com.internship.dto.request.MaterialSubmitRequest;
import com.internship.dto.response.MaterialDetailResponse;

import java.util.List;

public interface MaterialService {

    /**
     * 提交实习材料
     */
    void submitMaterial(Long studentId, MaterialSubmitRequest request);

    /**
     * 获取学生的材料列表
     */
    List<MaterialDetailResponse> listMaterials(Long studentId);

    /**
     * 获取材料详情
     */
    MaterialDetailResponse getMaterialDetail(Long materialId, Long studentId);
}