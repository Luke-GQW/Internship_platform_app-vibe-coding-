package com.internship.service.enterprise;

import com.internship.dto.request.MentorAddRequest;
import com.internship.dto.request.MentorUpdateRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.MentorDetailResponse;
import com.internship.dto.response.MentorListResponse;
import com.internship.dto.response.PageResult;

public interface MentorService {

    /**
     * 添加导师
     */
    void addMentor(Long enterpriseId, MentorAddRequest request);

    /**
     * 修改导师信息
     */
    void updateMentor(Long mentorId, Long enterpriseId, MentorUpdateRequest request);

    /**
     * 删除导师
     */
    void deleteMentor(Long mentorId, Long enterpriseId);

    /**
     * 分页获取本企业导师列表
     */
    PageResult<MentorListResponse> listMentors(Long enterpriseId, PageQuery pageRequest);

    /**
     * 获取导师详情
     */
    MentorDetailResponse getMentorDetail(Long mentorId, Long enterpriseId);
}