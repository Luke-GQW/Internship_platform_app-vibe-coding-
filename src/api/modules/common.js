// src/api/modules/common.js
import request from '../request'

export default {
  // 数据字典
  getDictItems: (dictCode) => request.get(`/dict/items/${dictCode}`),
  getAllDictItems: () => request.get('/dict/items'),
  
  // 院系管理
  getDepartments: () => request.get('/department/list'),
  
  // 班级管理
  getClasses: () => request.get('/class/list'),
  
  // 企业列表（用于学生填报实习信息）
  getEnterprises: () => request.get('/enterprise/list'),
  getJobsByEnterprise: (enterpriseId) => request.get(`/enterprise/${enterpriseId}/jobs`),
  getMentorsByEnterprise: (enterpriseId) => request.get(`/enterprise/${enterpriseId}/mentors`),
  
  // 公告通知
  getNotices: (params) => request.get('/notice/list', params),
  getNoticeDetail: (id) => request.get(`/notice/${id}`),
  
  // 文件上传（使用 uni.uploadFile 单独处理，这里提供封装）
  uploadFile: (filePath, name = 'file') => {
    return new Promise((resolve, reject) => {
      const token = uni.getStorageSync('token')
      uni.uploadFile({
        url: `${BASE_URL}/upload/file`,
        filePath,
        name,
        header: {
          'Authorization': token ? `Bearer ${token}` : ''
        },
        success: (res) => {
          const data = JSON.parse(res.data)
          if (data.code === 200) {
            resolve(data)
          } else {
            reject(data)
          }
        },
        fail: (err) => reject(err)
      })
    })
  },
  
  uploadImage: (filePath) => {
    return new Promise((resolve, reject) => {
      const token = uni.getStorageSync('token')
      uni.uploadFile({
        url: `${BASE_URL}/upload/image`,
        filePath,
        name: 'file',
        header: {
          'Authorization': token ? `Bearer ${token}` : ''
        },
        success: (res) => {
          const data = JSON.parse(res.data)
          if (data.code === 200) {
            resolve(data)
          } else {
            reject(data)
          }
        },
        fail: (err) => reject(err)
      })
    })
  }
}