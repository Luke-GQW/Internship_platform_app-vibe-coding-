// src/utils/validate.js

/**
 * 验证手机号
 * @param {string} phone
 * @returns {boolean}
 */
export const isPhone = (phone) => {
  const reg = /^1[3-9]\d{9}$/
  return reg.test(phone)
}

/**
 * 验证邮箱
 * @param {string} email
 * @returns {boolean}
 */
export const isEmail = (email) => {
  const reg = /^[^\s@]+@([^\s@]+\.)+[^\s@]+$/
  return reg.test(email)
}

/**
 * 验证身份证号（简单校验）
 * @param {string} idCard
 * @returns {boolean}
 */
export const isIdCard = (idCard) => {
  const reg = /^[1-9]\d{5}(18|19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}[\dXx]$/
  return reg.test(idCard)
}

/**
 * 验证密码强度（至少6位，包含数字和字母）
 * @param {string} password
 * @returns {boolean}
 */
export const isStrongPassword = (password) => {
  return /^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{6,}$/.test(password)
}

/**
 * 验证学号/工号（数字字母组合，6-20位）
 * @param {string} number
 * @returns {boolean}
 */
export const isStudentNumber = (number) => {
  return /^[A-Za-z0-9]{6,20}$/.test(number)
}

/**
 * 验证是否为空
 * @param {any} value
 * @returns {boolean}
 */
export const isEmpty = (value) => {
  if (value === null || value === undefined) return true
  if (typeof value === 'string') return value.trim() === ''
  if (Array.isArray(value)) return value.length === 0
  if (typeof value === 'object') return Object.keys(value).length === 0
  return false
}

/**
 * 验证是否为有效数字（包括整数和浮点数）
 * @param {any} value
 * @returns {boolean}
 */
export const isNumber = (value) => {
  return !isNaN(parseFloat(value)) && isFinite(value)
}

/**
 * 验证是否为整数
 * @param {any} value
 * @returns {boolean}
 */
export const isInteger = (value) => {
  return Number.isInteger(Number(value))
}

/**
 * 验证金额（最多两位小数）
 * @param {string|number} value
 * @returns {boolean}
 */
export const isAmount = (value) => {
  return /^\d+(\.\d{1,2})?$/.test(value)
}