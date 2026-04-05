package com.internship.security;

import com.internship.entity.EnterpriseMentor;
import com.internship.entity.Student;
import com.internship.entity.Teacher;
import com.internship.repository.EnterpriseMentorRepository;
import com.internship.repository.StudentRepository;
import com.internship.repository.TeacherRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private EnterpriseMentorRepository mentorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("加载用户：{}", username);
        
        // 1. 尝试学生登录（学号）
        Student student = studentRepository.findByStudentNumber(username).orElse(null);
        log.info("查询学生结果：{}", student != null ? "找到" : "未找到");
        if (student != null && student.getStatus() == 1) {
            String password = student.getPassword();
            log.info("学生密码格式：{}", password);
            // 检查密码是否已加密（DelegatingPasswordEncoder会添加前缀）
            if (password != null && !password.contains("$")) {
                // 明文密码，需要加密
                password = passwordEncoder.encode(password);
                student.setPassword(password);
                studentRepository.save(student);
                log.info("学生密码已加密");
            }
            log.info("返回学生用户详情：{}", student.getStudentNumber());
            return UserDetailsImpl.builder()
                    .id(student.getId())
                    .username(student.getStudentNumber())
                    .password(student.getPassword())
                    .role("student")
                    .build();
        }

        // 2. 尝试教师登录（工号）
        Teacher teacher = teacherRepository.findByUsername(username).orElse(null);
        log.info("查询教师结果：{}", teacher != null ? "找到" : "未找到");
        if (teacher != null && teacher.getStatus() == 1) {
            String password = teacher.getPassword();
            log.info("教师密码格式：{}", password);
            // 检查密码是否已加密（DelegatingPasswordEncoder会添加前缀）
            if (password != null && !password.contains("$")) {
                // 明文密码，需要加密
                password = passwordEncoder.encode(password);
                teacher.setPassword(password);
                teacherRepository.save(teacher);
                log.info("教师密码已加密");
            }
            log.info("返回教师用户详情：{}", teacher.getUsername());
            return UserDetailsImpl.builder()
                    .id(teacher.getId())
                    .username(teacher.getUsername())
                    .password(teacher.getPassword())
                    .role("teacher")
                    .build();
        }

        // 3. 尝试企业导师登录（导师账号）
        EnterpriseMentor mentor = mentorRepository.findByUsername(username).orElse(null);
        log.info("查询企业导师结果：{}", mentor != null ? "找到" : "未找到");
        if (mentor != null && mentor.getStatus() == 1) {
            String password = mentor.getPassword();
            log.info("企业导师密码格式：{}", password);
            // 检查密码是否已加密（DelegatingPasswordEncoder会添加前缀）
            if (password != null && !password.contains("$")) {
                // 明文密码，需要加密
                password = passwordEncoder.encode(password);
                mentor.setPassword(password);
                mentorRepository.save(mentor);
                log.info("企业导师密码已加密");
            }
            log.info("返回企业导师用户详情：{}", mentor.getUsername());
            return UserDetailsImpl.builder()
                    .id(mentor.getId())
                    .username(mentor.getUsername())
                    .password(mentor.getPassword())
                    .role("enterprise")
                    .build();
        }

        log.error("用户不存在或已被禁用：{}", username);
        throw new UsernameNotFoundException("用户不存在或已被禁用：" + username);
    }
}