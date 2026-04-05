// src/utils/storage.js

/**
 * 存储数据
 * @param {string} key - 存储键名
 * @param {any} value - 存储值（会自动 JSON.stringify）
 * @returns {boolean} 是否存储成功
 */
export const setStorage = (key, value) => {
  try {
    const data = typeof value === 'object' ? JSON.stringify(value) : value
    uni.setStorageSync(key, data)
    return true
  } catch (e) {
    console.error('Storage set error:', e)
    return false
  }
}

/**
 * 获取数据
 * @param {string} key - 存储键名
 * @param {any} defaultValue - 默认值（获取失败时返回）
 * @returns {any} 获取的值（自动 JSON.parse）
 */
export const getStorage = (key, defaultValue = null) => {
  try {
    const value = uni.getStorageSync(key)
    if (value === undefined || value === null) return defaultValue
    try {
      return JSON.parse(value)
    } catch {
      return value
    }
  } catch (e) {
    console.error('Storage get error:', e)
    return defaultValue
  }
}

/**
 * 删除数据
 * @param {string} key - 存储键名
 * @returns {boolean} 是否删除成功
 */
export const removeStorage = (key) => {
  try {
    uni.removeStorageSync(key)
    return true
  } catch (e) {
    console.error('Storage remove error:', e)
    return false
  }
}

/**
 * 清空所有数据
 * @returns {boolean} 是否清空成功
 */
export const clearStorage = () => {
  try {
    uni.clearStorageSync()
    return true
  } catch (e) {
    console.error('Storage clear error:', e)
    return false
  }
}