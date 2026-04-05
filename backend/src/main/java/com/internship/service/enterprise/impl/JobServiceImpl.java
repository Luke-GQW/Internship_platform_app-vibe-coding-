package com.internship.service.enterprise.impl;

import com.internship.dto.request.JobPublishRequest;
import com.internship.dto.request.JobUpdateRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.JobDetailResponse;
import com.internship.dto.response.JobListResponse;
import com.internship.dto.response.PageResult;
import com.internship.entity.Job;
import com.internship.repository.JobRepository;
import com.internship.service.enterprise.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Override
    @Transactional
    public void publishJob(Long enterpriseId, JobPublishRequest request) {
        Job job = new Job();
        job.setEnterpriseId(enterpriseId);
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setRequirement(request.getRequirement());
        job.setMajorRequirement(request.getMajorRequirement());
        job.setLocation(request.getLocation());
        job.setHeadcount(request.getHeadcount());
        job.setSalary(request.getSalary());
        job.setDeadline(request.getDeadline());
        job.setStatus(0); // 待审核
        job.setCreatedAt(LocalDateTime.now());
        job.setUpdatedAt(LocalDateTime.now());
        jobRepository.save(job);
    }

    @Override
    @Transactional
    public void updateJob(Long jobId, Long enterpriseId, JobUpdateRequest request) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("岗位不存在"));
        if (!job.getEnterpriseId().equals(enterpriseId)) {
            throw new RuntimeException("无权修改该岗位");
        }
        if (request.getTitle() != null) job.setTitle(request.getTitle());
        if (request.getDescription() != null) job.setDescription(request.getDescription());
        if (request.getRequirements() != null) job.setRequirement(request.getRequirements());
        if (request.getLocation() != null) job.setLocation(request.getLocation());
        if (request.getRecruitCount() != null) job.setHeadcount(request.getRecruitCount());
        if (request.getSalary() != null) job.setSalary(request.getSalary());
        if (request.getStatus() != null) job.setStatus(request.getStatus());
        job.setUpdatedAt(LocalDateTime.now());
        jobRepository.save(job);
    }

    @Override
    @Transactional
    public void deleteJob(Long jobId, Long enterpriseId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("岗位不存在"));
        if (!job.getEnterpriseId().equals(enterpriseId)) {
            throw new RuntimeException("无权下架该岗位");
        }
        // 下架岗位：状态设为 2
        job.setStatus(2);
        job.setUpdatedAt(LocalDateTime.now());
        jobRepository.save(job);
    }

    @Override
    public PageResult<JobListResponse> listJobs(Long enterpriseId, PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<Job> page = jobRepository.findByEnterpriseId(enterpriseId, pageable);
        Page<JobListResponse> dtoPage = page.map(this::toListResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public JobDetailResponse getJobDetail(Long jobId, Long enterpriseId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("岗位不存在"));
        if (!job.getEnterpriseId().equals(enterpriseId)) {
            throw new RuntimeException("无权查看该岗位");
        }
        return toDetailResponse(job);
    }

    private JobListResponse toListResponse(Job job) {
        return JobListResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .location(job.getLocation())
                .salary(job.getSalary())
                .recruitCount(job.getHeadcount())
                .status(job.getStatus())
                .createTime(job.getCreatedAt())
                .build();
    }

    private JobDetailResponse toDetailResponse(Job job) {
        return JobDetailResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .requirements(job.getRequirement())
                .location(job.getLocation())
                .recruitCount(job.getHeadcount())
                .salary(job.getSalary())
                .status(job.getStatus())
                .createTime(job.getCreatedAt())
                .build();
    }
}