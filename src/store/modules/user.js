// src/store/modules/user.js
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import api from '../../api'

export const useUserStore = defineStore('user', () => {
  // 状态
  const token = ref(uni.getStorageSync('token') || '')
  const userId = ref(uni.getStorageSync('userId') || null)
  const role = ref(uni.getStorageSync('userRole') || '')
  const userInfo = ref(JSON.parse(uni.getStorageSync('userInfo') || '{}'))

  // 计算属性
  const isLoggedIn = computed(() => !!token.value)
  const isStudent = computed(() => role.value === 'student')
  const isTeacher = computed(() => role.value === 'teacher')
  const isEnterprise = computed(() => role.value === 'enterprise')

  // 方法：设置用户信息
  function setUserInfo(data) {
    token.value = data.token
    userId.value = data.userId
    role.value = data.role
    userInfo.value = data.userInfo || {}

    // 持久化存储
    uni.setStorageSync('token', data.token)
    uni.setStorageSync('userId', data.userId)
    uni.setStorageSync('userRole', data.role)
    if (data.userInfo) {
      uni.setStorageSync('userInfo', JSON.stringify(data.userInfo))
    }
  }

  // 方法：清除用户信息
  function clearUserInfo() {
    token.value = ''
    userId.value = null
    role.value = ''
    userInfo.value = {}

    uni.removeStorageSync('token')
    uni.removeStorageSync('userId')
    uni.removeStorageSync('userRole')
    uni.removeStorageSync('userInfo')
  }

  // 方法：更新用户信息（如修改个人资料后）
  async function updateUserInfo(updateData) {
    // 此处可调用后端接口更新信息，然后同步本地
    // 假设接口已调用成功，直接更新本地存储
    const newUserInfo = { ...userInfo.value, ...updateData }
    userInfo.value = newUserInfo
    uni.setStorageSync('userInfo', JSON.stringify(newUserInfo))
  }

  // 方法：刷新 token（如果后端支持 refresh token）
  async function refreshToken() {
    try {
      const res = await api.auth.refreshToken()
      if (res.code === 200) {
        const { token: newToken, refreshToken: newRefreshToken } = res.data
        token.value = newToken
        uni.setStorageSync('token', newToken)
        if (newRefreshToken) {
          uni.setStorageSync('refreshToken', newRefreshToken)
        }
        return true
      }
      return false
    } catch (err) {
      console.error('刷新token失败', err)
      return false
    }
  }

  // 方法：登出
  async function logout() {
    try {
      await api.auth.logout()
    } catch (err) {
      console.error('登出接口调用失败', err)
    } finally {
      clearUserInfo()
      // 跳转登录页
      uni.reLaunch({ url: '/pages/common/login' })
    }
  }

  return {
    // 状态
    token,
    userId,
    role,
    userInfo,
    // 计算属性
    isLoggedIn,
    isStudent,
    isTeacher,
    isEnterprise,
    // 方法
    setUserInfo,
    clearUserInfo,
    updateUserInfo,
    refreshToken,
    logout
  }
})