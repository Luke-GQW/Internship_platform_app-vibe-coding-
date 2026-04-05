package com.internship.service.student.impl;

import com.internship.dto.request.StudentUpdateRequest;
import com.internship.dto.response.StudentInfoResponse;
import com.internship.entity.Student;
import com.internship.repository.StudentRepository;
import com.internship.service.student.StudentInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentInfoServiceImpl implements StudentInfoService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public StudentInfoResponse getProfile(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("学生不存在"));
        return StudentInfoResponse.builder()
                .id(student.getId())
                .studentNumber(student.getStudentNumber())
                .name(student.getName())
                .gender(student.getGender())
                .phone(student.getPhone())
                .email(student.getEmail())
                .avatar(student.getAvatar())
                .departmentId(student.getDepartmentId())
                .classId(student.getClassId())
                .build();
    }

    @Override
    @Transactional
    public void updateProfile(Long studentId, StudentUpdateRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("学生不存在"));
        if (request.getName() != null) student.setName(request.getName());
        if (request.getPhone() != null) student.setPhone(request.getPhone());
        if (request.getEmail() != null) student.setEmail(request.getEmail());
        if (request.getAvatar() != null) student.setAvatar(request.getAvatar());
        if (request.getDepartmentId() != null) student.setDepartmentId(request.getDepartmentId());
        if (request.getClassId() != null) student.setClassId(request.getClassId());
        studentRepository.save(student);
    }
}