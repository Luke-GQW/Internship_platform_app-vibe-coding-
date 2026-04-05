package com.internship.service.teacher;

import com.internship.dto.request.ReviewRequest;
import com.internship.dto.response.ReviewRecordResponse;

import java.util.List;
import java.util.Map;

public interface ReviewService {

    /**
     * 审核材料
     */
    void reviewMaterial(Long materialId, Long teacherId, ReviewRequest request);

    /**
     * 审核企业资质
     */
    void reviewEnterprise(Long enterpriseId, Long teacherId, ReviewRequest request);

    /**
     * 审核岗位
     */
    void reviewJob(Long jobId, Long teacherId, ReviewRequest request);

    /**
     * 审核实习信息
     */
    void reviewInternship(Long internshipId, Long teacherId, ReviewRequest request);

    /**
     * 获取所有待审核项（按类型分组）
     */
    Map<String, List<?>> getPendingList(Long teacherId);

    /**
     * 按类型获取待审核项
     */
    List<Map<String, Object>> getPendingListByType(Long teacherId, Integer type);

    /**
     * 获取某个业务的审核记录
     */
    List<ReviewRecordResponse> getReviewHistory(Integer businessType, Long businessId);

    /**
     * 获取所有历史审核记录
     */
    List<Map<String, Object>> getAllReviewHistory(Long teacherId);
}