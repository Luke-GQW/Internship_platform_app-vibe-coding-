// src/api/modules/teacher.js
import request from '../request'

export default {
  // 工作台
  getStats: () => request.get('/teacher/dashboard/stats'),
  getRecentTasks: (params) => request.get('/teacher/dashboard/tasks', params),
  getRecentReviews: (params) => request.get('/teacher/dashboard/reviews', params),
  
  // 审核相关
  getPendingList: (params) => request.get('/teacher/review/pending', params),
  reviewMaterial: (id, data) => request.post(`/teacher/review/material/${id}`, data),
  reviewEnterprise: (id, data) => request.post(`/teacher/review/enterprise/${id}`, data),
  reviewJob: (id, data) => request.post(`/teacher/review/job/${id}`, data),
  reviewInternship: (id, data) => request.post(`/teacher/review/internship/${id}`, data),
  getReviewHistory: (businessType, businessId) => request.get(`/teacher/review/history/${businessType}/${businessId}`),
  getAllReviewHistory: () => request.get('/teacher/review/history'),
  
  // 学生管理
  getMyStudents: (params) => request.get('/teacher/student/list', params),
  getStudentDetail: (id) => request.get(`/teacher/student/${id}`),
  getStudentDailyLogs: (studentId, params) => request.get(`/teacher/student/${studentId}/daily-logs`, params),
  getStudentWeeklyReports: (studentId, params) => request.get(`/teacher/student/${studentId}/weekly-reports`, params),
  getStudentMaterials: (studentId) => request.get(`/teacher/student/${studentId}/materials`),
  getStudentFeedbacks: (studentId) => request.get(`/teacher/student/${studentId}/feedbacks`),
  
  // 成绩评定
  getStudentsNeedAssessment: () => request.get('/teacher/assessment/students'),
  getAssessment: (internshipId) => request.get(`/teacher/assessment/${internshipId}`),
  submitAssessment: (data) => request.post('/teacher/assessment', data),
  
  // 待办任务
  getTasks: (params) => request.get('/teacher/task/list', params),
  getTaskDetail: (id) => request.get(`/teacher/task/${id}`),
  handleTask: (id) => request.put(`/teacher/task/${id}/handle`),
  getUnhandledCount: () => request.get('/teacher/task/count'),
  
  // 企业审核
  getEnterprises: (params) => request.get('/teacher/enterprise/list', params),
  getEnterpriseDetail: (id) => request.get(`/teacher/enterprise/${id}`),
  approveEnterprise: (id) => request.post(`/teacher/enterprise/${id}/approve`),
  rejectEnterprise: (id, reason) => request.post(`/teacher/enterprise/${id}/reject`, { reason })
}