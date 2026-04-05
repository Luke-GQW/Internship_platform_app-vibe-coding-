package com.internship.service.student.impl;

import com.internship.dto.request.MaterialSubmitRequest;
import com.internship.dto.response.MaterialDetailResponse;
import com.internship.entity.Material;
import com.internship.repository.MaterialRepository;
import com.internship.service.common.FileService;
import com.internship.service.student.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaterialServiceImpl implements MaterialService {

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private FileService fileService;

    @Override
    @Transactional
    public void submitMaterial(Long studentId, MaterialSubmitRequest request) {
        // 根据类型和版本逻辑，这里简单处理，每次提交新增一条记录
        Material material = new Material();
        material.setStudentId(studentId);
        material.setInternshipId(request.getInternshipId());
        material.setType(request.getType());
        // 设置文件URL（前端上传后传递）
        if (request.getFileUrl() != null) {
            material.setFileUrl(request.getFileUrl());
        }
        material.setContentText(request.getContentText());
        // 版本号：查询该学生该类型的最新版本号 + 1
        List<Material> latest = materialRepository.findLatestVersionByStudentAndType(studentId, request.getType());
        int newVersion = latest.isEmpty() ? 1 : latest.get(0).getVersion() + 1;
        material.setVersion(newVersion);
        material.setDeadline(request.getDeadline());
        material.setStatus(0); // 待审核
        material.setLastEditor(1); // 学生编辑
        material.setCreatedAt(LocalDateTime.now());
        material.setUpdatedAt(LocalDateTime.now());
        materialRepository.save(material);
    }

    @Override
    public List<MaterialDetailResponse> listMaterials(Long studentId) {
        return materialRepository.findByStudentId(studentId).stream()
                .map(this::toDetailResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MaterialDetailResponse getMaterialDetail(Long materialId, Long studentId) {
        Material material = materialRepository.findById(materialId)
                .orElseThrow(() -> new RuntimeException("材料不存在"));
        if (!material.getStudentId().equals(studentId)) {
            throw new RuntimeException("无权查看此材料");
        }
        return toDetailResponse(material);
    }

    private MaterialDetailResponse toDetailResponse(Material material) {
        return MaterialDetailResponse.builder()
                .id(material.getId())
                .type(material.getType())
                .fileUrl(material.getFileUrl())
                .contentText(material.getContentText())
                .version(material.getVersion())
                .deadline(material.getDeadline())
                .status(material.getStatus())
                .rejectReason(material.getRejectReason())
                .createdAt(material.getCreatedAt())
                .build();
    }
}