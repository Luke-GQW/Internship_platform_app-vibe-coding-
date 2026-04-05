package com.internship.service.teacher;

import com.internship.dto.request.PageQuery;
import com.internship.dto.response.EnterpriseBriefResponse;
import com.internship.dto.response.EnterpriseDetailResponse;
import com.internship.dto.response.PageResult;

public interface EnterpriseManageService {

    /**
     * 获取待审核的企业列表
     */
    PageResult<EnterpriseBriefResponse> getPendingEnterprises(PageQuery pageRequest);

    /**
     * 获取企业详细信息
     */
    EnterpriseDetailResponse getEnterpriseDetail(Long enterpriseId);

    /**
     * 审核通过企业
     */
    void approveEnterprise(Long enterpriseId, Long teacherId);

    /**
     * 拒绝企业
     */
    void rejectEnterprise(Long enterpriseId, Long teacherId, String reason);

    /**
     * 分页获取所有企业列表（支持筛选状态）
     */
    PageResult<EnterpriseBriefResponse> getAllEnterprises(Integer status, PageQuery pageRequest);
}