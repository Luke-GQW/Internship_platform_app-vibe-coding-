package com.internship.service.enterprise.impl;

import com.internship.dto.request.EnterpriseRegisterRequest;
import com.internship.dto.response.LoginResponse;
import com.internship.entity.Enterprise;
import com.internship.entity.EnterpriseMentor;
import com.internship.entity.ReviewRecord;
import com.internship.repository.EnterpriseRepository;
import com.internship.repository.EnterpriseMentorRepository;
import com.internship.repository.ReviewRecordRepository;
import com.internship.security.JwtUtils;
import com.internship.security.UserDetailsImpl;
import com.internship.service.enterprise.EnterpriseAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class EnterpriseAuthServiceImpl implements EnterpriseAuthService {

    @Autowired
    private EnterpriseRepository enterpriseRepository;

    @Autowired
    private EnterpriseMentorRepository mentorRepository;

    @Autowired
    private ReviewRecordRepository reviewRecordRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void register(EnterpriseRegisterRequest request) {
        // 检查企业信用代码是否已存在
        if (enterpriseRepository.findByCreditCode(request.getCreditCode()).isPresent()) {
            throw new RuntimeException("企业信用代码已存在");
        }

        // 创建企业对象
        Enterprise enterprise = new Enterprise();
        enterprise.setCompanyName(request.getCompanyName());
        enterprise.setCreditCode(request.getCreditCode());
        enterprise.setCompanyType(request.getCompanyType());
        enterprise.setIndustry(request.getIndustry());
        enterprise.setScale(request.getScale());
        enterprise.setContactName(request.getContactName());
        enterprise.setContactPhone(request.getContactPhone());
        enterprise.setContactEmail(request.getContactEmail());
        enterprise.setLogo(request.getLogo());
        enterprise.setDescription(request.getDescription());
        enterprise.setStatus(0); // 待审核
        enterprise.setSubmittedAt(LocalDateTime.now());
        enterprise.setCreatedAt(LocalDateTime.now());
        enterprise.setUpdatedAt(LocalDateTime.now());

        // 密码加密（注意：企业表没有密码字段，实际企业账号应该是企业联系人账号？但根据表设计，企业表没有密码字段，密码应该在 enterprise_mentor 表？）
        // 根据需求，企业注册时应创建企业主账号（企业本身），但企业表没有密码。这里假设企业表存储企业信息，登录凭证是 contact_email + 密码，
        // 但表结构中没有密码字段。可能需要调整：要么在企业表增加 password 字段，要么企业登录使用 enterprise_mentor 表（企业导师）作为主账号。
        // 按照常见设计，企业用户注册时，系统会创建企业记录，并同时创建一个企业管理员账号（导师），使用管理员账号登录。
        // 这里简化：企业注册时，自动创建企业管理员账号（contact_email 作为用户名，随机生成密码或使用注册时传入的密码），
        // 但需求未明确。为了演示，我们假设企业表没有密码，登录使用企业导师账号（EnterpriseMentor），企业本身不直接登录。
        // 因此，注册时除了创建企业，还应创建企业导师（管理员）账号。这里我们创建一个默认导师，密码需要传入。
        // 需要注入 EnterpriseMentorRepository。
        // 由于代码量限制，此处仅示意，实际实现需根据业务完善。
        // 保存企业
        enterpriseRepository.save(enterprise);
        
        // 创建审核记录
        ReviewRecord reviewRecord = new ReviewRecord();
        reviewRecord.setBusinessType(4); // 4表示企业审核
        reviewRecord.setBusinessId(enterprise.getId());
        reviewRecord.setReviewerId(null); // 未审核
        reviewRecord.setResult(0); // 0表示待审核
        reviewRecord.setComment("企业注册待审核");
        reviewRecord.setCreatedAt(LocalDateTime.now());
        reviewRecordRepository.save(reviewRecord);
        
        // 创建企业导师账号（管理员）
        EnterpriseMentor mentor = new EnterpriseMentor();
        mentor.setEnterpriseId(enterprise.getId());
        mentor.setUsername(request.getContactEmail()); // 使用联系人邮箱作为用户名
        mentor.setPassword(passwordEncoder.encode(request.getPassword())); // 加密密码
        mentor.setName(request.getContactName());
        mentor.setTitle("企业管理员");
        mentor.setContactPhone(request.getContactPhone());
        mentor.setContactEmail(request.getContactEmail());
        mentor.setStatus(0); // 禁用状态，等待企业审核通过后启用
        mentorRepository.save(mentor);
    }

    @Override
    public LoginResponse login(String username, String password) {
        // 企业登录：使用企业导师账号（EnterpriseMentor）或企业联系人邮箱？这里使用导师账号登录。
        // 由于企业登录逻辑在 UserDetailsServiceImpl 中统一处理，这里直接调用认证管理器。
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken((UserDetailsImpl) authentication.getPrincipal());

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return LoginResponse.builder()
                .token(jwt)
                .userId(userDetails.getId())
                .role(userDetails.getRole())
                .build();
    }
}