// src/api/modules/auth.js
import request from '../request'

export default {
  // 学生登录
  studentLogin: (data) => request.post('/student/auth/login', data),
  
  // 教师登录
  teacherLogin: (data) => request.post('/teacher/auth/login', data),
  
  // 企业登录
  enterpriseLogin: (data) => request.post('/enterprise/auth/login', data),
  
  // 微信登录（统一接口）
  wechatLogin: (data) => request.post('/auth/wechat/login', data),
  
  // 企业注册
  enterpriseRegister: (data) => request.post('/enterprise/auth/register', data),
  
  // 刷新 token
  refreshToken: () => request.post('/auth/refresh', {}),
  
  // 退出登录
  logout: () => request.post('/auth/logout', {})
}