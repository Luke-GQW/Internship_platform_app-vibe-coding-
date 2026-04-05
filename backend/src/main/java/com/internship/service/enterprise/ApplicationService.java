package com.internship.service.enterprise;

import com.internship.dto.request.ApplicationHandleRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.ApplicationDetailResponse;
import com.internship.dto.response.ApplicationListResponse;
import com.internship.dto.response.PageResult;

public interface ApplicationService {

    /**
     * 分页获取本企业的实习申请列表
     */
    PageResult<ApplicationListResponse> listApplications(Long enterpriseId, Integer status, PageQuery pageRequest);

    /**
     * 获取申请详情
     */
    ApplicationDetailResponse getApplicationDetail(Long applicationId, Long enterpriseId);

    /**
     * 处理申请（通过/拒绝）
     */
    void handleApplication(Long applicationId, Long enterpriseId, ApplicationHandleRequest request);
}