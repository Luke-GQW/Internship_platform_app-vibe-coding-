package com.internship.service.student;

import com.internship.dto.request.InternshipInfoRequest;
import com.internship.dto.response.InternshipDetailResponse;

public interface InternshipService {

    /**
     * 填报实习单位信息
     */
    void fillInternshipInfo(Long studentId, InternshipInfoRequest request);

    /**
     * 查询当前实习详情
     */
    InternshipDetailResponse getInternshipDetail(Long studentId);

    /**
     * 获取实习状态
     */
    Integer getInternshipStatus(Long studentId);
}