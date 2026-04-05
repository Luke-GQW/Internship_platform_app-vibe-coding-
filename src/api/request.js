// src/api/request.js
import { useUserStore } from '../store/modules/user'

// 环境变量配置（在 .env 文件中定义）
const BASE_URL = process.env.NODE_ENV === 'development' 
  ? 'http://localhost:8080/api' 
  : 'https://your-domain.com/api'

// 不需要携带 token 的接口白名单
const ignoreTokens = [
  '/student/auth/register',
  '/student/auth/login',
  '/teacher/auth/login',
  '/enterprise/auth/register',
  '/enterprise/auth/login',
  '/auth/wechat/login',
  '/auth/refresh',
  '/auth/logout'
]

// 请求队列（用于处理 token 刷新等，可根据需要扩展）
let isRefreshing = false
let requests = []

/**
 * 统一请求方法
 * @param {Object} options - uni.request 参数
 * @returns {Promise}
 */
const request = (options) => {
  return new Promise((resolve, reject) => {
    // 获取 token
    const token = uni.getStorageSync('token')
    const userStore = useUserStore()
    
    // 请求头添加 token
    const header = {
      'Content-Type': 'application/json',
      ...options.header
    }
    // 检查是否在白名单中，白名单内的接口不携带 token
    const isIgnoreToken = ignoreTokens.some(path => options.url.includes(path))
    console.log('Request URL:', options.url)
    console.log('Is in ignoreTokens:', isIgnoreToken)
    console.log('Token exists:', !!token)
    console.log('Token value:', token)
    if (token && !isIgnoreToken) {
      header['Authorization'] = `Bearer ${token}`
      console.log('Added Authorization header:', header['Authorization'])
    } else {
      console.log('No Authorization header added')
    }

    // 发起请求
    console.log('Request header:', header)
    console.log('Full request URL:', BASE_URL + options.url)
    uni.request({
      url: BASE_URL + options.url,
      method: options.method || 'GET',
      data: options.data,
      header,
      timeout: options.timeout || 30000,
      success: (res) => {
        const { statusCode, data } = res
        if (statusCode === 200) {
          // 根据后端约定，code=200 表示成功
          if (data.code === 200) {
            resolve(data)
          } else if (data.code === 401) {
            // token 过期或无效，尝试刷新 token
            if (!isRefreshing) {
              isRefreshing = true
              // 调用刷新 token 接口（假设有）
              refreshToken().then(newToken => {
                // 重新执行请求队列
                requests.forEach(cb => cb(newToken))
                requests = []
                // 重试当前请求
                retryRequest(options, resolve, reject)
              }).catch(() => {
                // 刷新失败，清除 token 并跳转登录页
                uni.removeStorageSync('token')
                uni.removeStorageSync('userRole')
                userStore.clearUserInfo()
                uni.showToast({ title: '登录已过期，请重新登录', icon: 'none' })
                setTimeout(() => {
                  uni.reLaunch({ url: '/pages/common/login' })
                }, 1500)
                reject(data)
              }).finally(() => {
                isRefreshing = false
              })
            } else {
              // 等待刷新完成
              requests.push((newToken) => {
                options.header = options.header || {}
                options.header['Authorization'] = `Bearer ${newToken}`
                retryRequest(options, resolve, reject)
              })
            }
          } else {
            // 其他业务错误
            reject(data)
          }
        } else if (statusCode === 401) {
          // 未认证，跳转登录
          uni.removeStorageSync('token')
          uni.removeStorageSync('userRole')
          userStore.clearUserInfo()
          uni.showToast({ title: '请先登录', icon: 'none' })
          setTimeout(() => {
            uni.reLaunch({ url: '/pages/common/login' })
          }, 1500)
          reject({ code: 401, message: '未授权' })
        } else if (statusCode === 403) {
          uni.showToast({ title: '无权限访问', icon: 'none' })
          reject({ code: 403, message: '无权限' })
        } else {
          uni.showToast({ title: '网络错误，请稍后重试', icon: 'none' })
          reject({ code: statusCode, message: '请求失败' })
        }
      },
      fail: (err) => {
        uni.showToast({ title: '网络连接失败', icon: 'none' })
        reject({ code: 500, message: '网络连接失败' })
      }
    })
  })
}

// 刷新 token（需根据后端接口实现）
const refreshToken = () => {
  return new Promise((resolve, reject) => {
    const refreshToken = uni.getStorageSync('refreshToken') // 如有 refreshToken
    if (!refreshToken) {
      reject(new Error('no refresh token'))
      return
    }
    uni.request({
      url: `${BASE_URL}/auth/refresh`,
      method: 'POST',
      data: { refreshToken },
      success: (res) => {
        if (res.statusCode === 200 && res.data.code === 200) {
          const { token, refreshToken: newRefreshToken } = res.data.data
          uni.setStorageSync('token', token)
          if (newRefreshToken) uni.setStorageSync('refreshToken', newRefreshToken)
          resolve(token)
        } else {
          reject(new Error('refresh failed'))
        }
      },
      fail: () => reject(new Error('refresh request failed'))
    })
  })
}

// 重试请求
const retryRequest = (options, resolve, reject) => {
  request(options).then(resolve).catch(reject)
}

// 导出请求方法
export default {
  get: (url, params) => request({ url, method: 'GET', data: params }),
  post: (url, data) => request({ url, method: 'POST', data }),
  put: (url, data) => request({ url, method: 'PUT', data }),
  delete: (url, params) => request({ url, method: 'DELETE', data: params })
}