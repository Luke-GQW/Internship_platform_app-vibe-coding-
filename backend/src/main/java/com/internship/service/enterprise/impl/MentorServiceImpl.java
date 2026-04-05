package com.internship.service.enterprise.impl;

import com.internship.dto.request.MentorAddRequest;
import com.internship.dto.request.MentorUpdateRequest;
import com.internship.dto.request.PageQuery;
import com.internship.dto.response.MentorDetailResponse;
import com.internship.dto.response.MentorListResponse;
import com.internship.dto.response.PageResult;
import com.internship.entity.EnterpriseMentor;
import com.internship.repository.EnterpriseMentorRepository;
import com.internship.service.enterprise.MentorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class MentorServiceImpl implements MentorService {

    @Autowired
    private EnterpriseMentorRepository mentorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void addMentor(Long enterpriseId, MentorAddRequest request) {
        // 检查用户名是否已存在
        if (mentorRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("用户名已存在");
        }
        EnterpriseMentor mentor = new EnterpriseMentor();
        mentor.setEnterpriseId(enterpriseId);
        mentor.setUsername(request.getUsername());
        mentor.setPassword(passwordEncoder.encode(request.getPassword()));
        mentor.setName(request.getName());
        mentor.setTitle(request.getPosition());
        mentor.setContactPhone(request.getPhone());
        mentor.setContactEmail(request.getEmail());
        mentor.setAchievements(request.getIntroduction());
        mentor.setStatus(1); // 启用
        mentor.setCreatedAt(LocalDateTime.now());
        mentor.setUpdatedAt(LocalDateTime.now());
        mentorRepository.save(mentor);
    }

    @Override
    @Transactional
    public void updateMentor(Long mentorId, Long enterpriseId, MentorUpdateRequest request) {
        EnterpriseMentor mentor = mentorRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("导师不存在"));
        if (!mentor.getEnterpriseId().equals(enterpriseId)) {
            throw new RuntimeException("无权修改该导师");
        }
        if (request.getName() != null) mentor.setName(request.getName());
        if (request.getPosition() != null) mentor.setTitle(request.getPosition());
        if (request.getPhone() != null) mentor.setContactPhone(request.getPhone());
        if (request.getEmail() != null) mentor.setContactEmail(request.getEmail());
        if (request.getIntroduction() != null) mentor.setAchievements(request.getIntroduction());
        if (request.getPassword() != null) {
            mentor.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        mentor.setUpdatedAt(LocalDateTime.now());
        mentorRepository.save(mentor);
    }

    @Override
    @Transactional
    public void deleteMentor(Long mentorId, Long enterpriseId) {
        EnterpriseMentor mentor = mentorRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("导师不存在"));
        if (!mentor.getEnterpriseId().equals(enterpriseId)) {
            throw new RuntimeException("无权删除该导师");
        }
        // 软删除：状态设为 0
        mentor.setStatus(0);
        mentor.setUpdatedAt(LocalDateTime.now());
        mentorRepository.save(mentor);
    }

    @Override
    public PageResult<MentorListResponse> listMentors(Long enterpriseId, PageQuery pageRequest) {
        Pageable pageable = pageRequest.toPageable();
        Page<EnterpriseMentor> page = mentorRepository.findByEnterpriseId(enterpriseId, pageable);
        Page<MentorListResponse> dtoPage = page.map(this::toListResponse);
        return PageResult.fromPage(dtoPage);
    }

    @Override
    public MentorDetailResponse getMentorDetail(Long mentorId, Long enterpriseId) {
        EnterpriseMentor mentor = mentorRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("导师不存在"));
        if (!mentor.getEnterpriseId().equals(enterpriseId)) {
            throw new RuntimeException("无权查看该导师");
        }
        return toDetailResponse(mentor);
    }

    private MentorListResponse toListResponse(EnterpriseMentor mentor) {
        return MentorListResponse.builder()
                .id(mentor.getId())
                .username(mentor.getUsername())
                .name(mentor.getName())
                .position(mentor.getTitle())
                .phone(mentor.getContactPhone())
                .status(mentor.getStatus())
                .createTime(mentor.getCreatedAt())
                .build();
    }

    private MentorDetailResponse toDetailResponse(EnterpriseMentor mentor) {
        return MentorDetailResponse.builder()
                .id(mentor.getId())
                .username(mentor.getUsername())
                .name(mentor.getName())
                .position(mentor.getTitle())
                .phone(mentor.getContactPhone())
                .email(mentor.getContactEmail())
                .introduction(mentor.getAchievements())
                .status(mentor.getStatus())
                .createTime(mentor.getCreatedAt())
                .updateTime(mentor.getUpdatedAt())
                .build();
    }
}