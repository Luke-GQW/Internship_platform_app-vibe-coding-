// src/utils/auth.js
import { getStorage } from './storage'
import { ROLE } from './constants'

/**
 * 获取当前用户角色
 * @returns {string|null}
 */
export const getUserRole = () => {
  return getStorage('userRole', null)
}

/**
 * 获取当前用户ID
 * @returns {number|null}
 */
export const getUserId = () => {
  return getStorage('userId', null)
}

/**
 * 获取当前用户信息
 * @returns {object|null}
 */
export const getUserInfo = () => {
  return getStorage('userInfo', null)
}

/**
 * 判断是否已登录
 * @returns {boolean}
 */
export const isLoggedIn = () => {
  return !!getStorage('token')
}

/**
 * 判断是否为指定角色
 * @param {string} role - 角色常量（ROLE.STUDENT 等）
 * @returns {boolean}
 */
export const hasRole = (role) => {
  const userRole = getUserRole()
  return userRole === role
}

/**
 * 判断是否为管理员（教师角色视为管理员）
 * @returns {boolean}
 */
export const isAdmin = () => {
  return hasRole(ROLE.TEACHER)
}

/**
 * 判断是否为普通用户（学生）
 * @returns {boolean}
 */
export const isStudent = () => {
  return hasRole(ROLE.STUDENT)
}

/**
 * 判断是否为企业用户
 * @returns {boolean}
 */
export const isEnterprise = () => {
  return hasRole(ROLE.ENTERPRISE)
}

/**
 * 检查权限（用于页面访问控制）
 * @param {Array<string>} allowedRoles - 允许的角色列表
 * @returns {boolean}
 */
export const hasAnyRole = (allowedRoles) => {
  if (!allowedRoles || allowedRoles.length === 0) return true
  const userRole = getUserRole()
  return allowedRoles.includes(userRole)
}

/**
 * 检查是否为当前用户（通过用户ID比较）
 * @param {number} targetUserId - 目标用户ID
 * @returns {boolean}
 */
export const isCurrentUser = (targetUserId) => {
  const userId = getUserId()
  return userId === targetUserId
}