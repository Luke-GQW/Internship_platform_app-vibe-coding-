// src/api/modules/enterprise.js
import request from '../request'

export default {
  // 企业信息
  getInfo: () => request.get('/enterprise/profile'),
  updateInfo: (data) => request.put('/enterprise/profile', data),
  
  // 岗位管理
  getJobs: (params) => request.get('/enterprise/job/list', params),
  getJobDetail: (id) => request.get(`/enterprise/job/${id}`),
  publishJob: (data) => request.post('/enterprise/job/publish', data),
  updateJob: (id, data) => request.put(`/enterprise/job/${id}`, data),
  deleteJob: (id) => request.delete(`/enterprise/job/${id}`),
  
  // 申请处理
  getApplications: (params) => request.get('/enterprise/application/list', params),
  getApplicationDetail: (id) => request.get(`/enterprise/application/${id}`),
  handleApplication: (id, data) => request.put(`/enterprise/application/${id}`, data),
  
  // 学生评价
  getMyStudents: (params) => request.get('/enterprise/evaluation/students', params),
  getStudentDetail: (id) => request.get(`/enterprise/evaluation/student/${id}`),
  getStudentDailyLogs: (studentId, params) => request.get(`/enterprise/evaluation/student/${studentId}/daily-logs`, params),
  getStudentWeeklyReports: (studentId, params) => request.get(`/enterprise/evaluation/student/${studentId}/weekly-reports`, params),
  submitEvaluation: (data) => request.post('/enterprise/evaluation', data),
  
  // 导师管理
  getMentors: (params) => request.get('/enterprise/mentor/list', params),
  getMentorDetail: (id) => request.get(`/enterprise/mentor/${id}`),
  addMentor: (data) => request.post('/enterprise/mentor/add', data),
  updateMentor: (id, data) => request.put(`/enterprise/mentor/${id}`, data),
  deleteMentor: (id) => request.delete(`/enterprise/mentor/${id}`)
}