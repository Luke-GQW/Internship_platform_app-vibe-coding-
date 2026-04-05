// src/utils/constants.js

// 用户角色
export const ROLE = {
  STUDENT: 'student',
  TEACHER: 'teacher',
  ENTERPRISE: 'enterprise'
}

// 材料类型
export const MATERIAL_TYPE = {
  AGREEMENT: 1,  // 实习协议
  REPORT: 2      // 实习报告
}

// 审核状态
export const REVIEW_STATUS = {
  PENDING: 0,   // 待审核
  APPROVED: 1,  // 已通过
  REJECTED: 2   // 已拒绝
}

// 业务类型（用于审核记录）
export const BUSINESS_TYPE = {
  INTERNSHIP: 1,  // 实习
  MATERIAL: 2,    // 材料
  JOB: 3,         // 岗位
  ENTERPRISE: 4   // 企业
}

// 日志/周报状态
export const LOG_STATUS = {
  PENDING: 0,
  APPROVED: 1,
  REJECTED: 2
}

// 实习状态
export const INTERNSHIP_STATUS = {
  PENDING: 0,      // 待审核
  ACTIVE: 1,       // 进行中
  ENDED: 2,        // 已结束
  REJECTED: 3      // 驳回
}

// 申请状态
export const APPLICATION_STATUS = {
  PENDING: 0,      // 待处理
  APPROVED: 1,     // 通过
  REJECTED: 2      // 拒绝
}

// 性别
export const GENDER = {
  MALE: 1,
  FEMALE: 2
}

// 企业审核状态
export const ENTERPRISE_STATUS = {
  PENDING: 0,
  APPROVED: 1,
  REJECTED: 2
}

// 岗位状态
export const JOB_STATUS = {
  PENDING: 0,      // 待审核
  PUBLISHED: 1,    // 已发布
  OFFLINE: 2       // 已下架
}

// 分页默认值
export const PAGE_DEFAULT = {
  PAGE: 0,
  SIZE: 10
}

// 文件上传类型
export const UPLOAD_TYPE = {
  IMAGE: 'image',
  FILE: 'file',
  MATERIAL: 'material'
}

// 消息类型（通知）
export const NOTICE_TYPE = {
  SYSTEM: 1,
  INTERNSHIP: 2,
  REVIEW: 3
}

// 教师任务类型
export const TASK_TYPE = {
  REVIEW: 1,   // 审核任务
  REMIND: 2    // 提醒
}