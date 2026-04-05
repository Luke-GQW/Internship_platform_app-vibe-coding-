// src/composables/useAuth.js
import { useUserStore } from '../store'
import api from '../api'

export function useAuth() {
  const userStore = useUserStore()

  // 学生登录
  const studentLogin = async (username, password) => {
    try {
      const res = await api.auth.studentLogin({ username, password })
      if (res.code === 200) {
        userStore.setUserInfo(res.data)
        return { success: true, data: res.data }
      }
      return { success: false, message: res.message }
    } catch (err) {
      return { success: false, message: err.message || '登录失败' }
    }
  }

  // 教师登录
  const teacherLogin = async (username, password) => {
    try {
      const res = await api.auth.teacherLogin({ username, password })
      if (res.code === 200) {
        userStore.setUserInfo(res.data)
        return { success: true, data: res.data }
      }
      return { success: false, message: res.message }
    } catch (err) {
      return { success: false, message: err.message || '登录失败' }
    }
  }

  // 企业登录
  const enterpriseLogin = async (username, password) => {
    try {
      const res = await api.auth.enterpriseLogin({ username, password })
      if (res.code === 200) {
        userStore.setUserInfo(res.data)
        return { success: true, data: res.data }
      }
      return { success: false, message: res.message }
    } catch (err) {
      return { success: false, message: err.message || '登录失败' }
    }
  }

  // 微信登录
  const wechatLogin = async (code) => {
    try {
      const res = await api.auth.wechatLogin({ code })
      if (res.code === 200) {
        userStore.setUserInfo(res.data)
        return { success: true, data: res.data }
      }
      return { success: false, message: res.message }
    } catch (err) {
      return { success: false, message: err.message || '微信登录失败' }
    }
  }

  // 企业注册
  const enterpriseRegister = async (data) => {
    try {
      const res = await api.auth.enterpriseRegister(data)
      if (res.code === 200) {
        return { success: true, data: res.data }
      }
      return { success: false, message: res.message }
    } catch (err) {
      return { success: false, message: err.message || '注册失败' }
    }
  }

  // 登出
  const logout = async () => {
    await userStore.logout()
  }

  return {
    studentLogin,
    teacherLogin,
    enterpriseLogin,
    wechatLogin,
    enterpriseRegister,
    logout
  }
}