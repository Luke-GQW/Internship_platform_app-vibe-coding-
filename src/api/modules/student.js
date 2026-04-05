// src/api/modules/student.js
import request from '../request'

export default {
  // 个人信息
  getProfile: () => request.get('/student/info/profile'),
  updateProfile: (data) => request.put('/student/info/profile', data),
  
  // 实习信息
  fillInternshipInfo: (data) => request.post('/student/internship/fill', data),
  getInternshipDetail: () => request.get('/student/internship/detail'),
  getInternshipStatus: () => request.get('/student/internship/status'),
  
  // 实习材料
  submitMaterial: (data) => request.post('/student/material/submit', data),
  getMaterials: () => request.get('/student/material/list'),
  getMaterialDetail: (id) => request.get(`/student/material/${id}`),
  
  // 实习日志
  submitDailyLog: (data) => request.post('/student/daily-log/submit', data),
  getDailyLogs: (params) => request.get('/student/daily-log/list', params),
  getDailyLogDetail: (id) => request.get(`/student/daily-log/${id}`),
  
  // 周报
  submitWeeklyReport: (data) => request.post('/student/weekly-report/submit', data),
  getWeeklyReports: (params) => request.get('/student/weekly-report/list', params),
  getWeeklyReportDetail: (id) => request.get(`/student/weekly-report/${id}`),
  
  // 反馈与成绩
  getFeedbacks: () => request.get('/student/feedback/list'),
  getFeedbacksByType: (type) => request.get(`/student/feedback/type/${type}`),
  getFinalScore: () => request.get('/student/score/internship'),
  getAssessments: () => request.get('/student/score/assessments')
}