package com.internship.service.enterprise;

import com.internship.dto.request.JobPublishRequest;
import com.internship.dto.request.JobUpdateRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.JobDetailResponse;
import com.internship.dto.response.JobListResponse;
import com.internship.dto.response.PageResult;

public interface JobService {

    /**
     * 发布岗位
     */
    void publishJob(Long enterpriseId, JobPublishRequest request);

    /**
     * 修改岗位信息
     */
    void updateJob(Long jobId, Long enterpriseId, JobUpdateRequest request);

    /**
     * 下架岗位
     */
    void deleteJob(Long jobId, Long enterpriseId);

    /**
     * 分页获取本企业岗位列表
     */
    PageResult<JobListResponse> listJobs(Long enterpriseId, PageQuery pageRequest);

    /**
     * 获取岗位详情
     */
    JobDetailResponse getJobDetail(Long jobId, Long enterpriseId);
}