package com.internship.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentBriefResponse {

    private Long id;             // 学生ID
    private String studentNumber; // 学号
    private String name;         // 学生姓名
    private String major;        // 专业
    private String grade;        // 年级
    private String phone;        // 联系电话
    private String jobName;      // 实习岗位
    private Integer internshipStatus; // 实习状态
    private Integer roleType;    // 关系类型：1指导教师，2审核教师
}