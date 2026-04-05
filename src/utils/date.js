// src/utils/date.js

/**
 * 格式化日期
 * @param {Date|string|number} date - 日期对象、时间戳或日期字符串
 * @param {string} format - 格式，默认 'yyyy-MM-dd HH:mm:ss'
 * @returns {string} 格式化后的日期字符串
 */
export const formatDate = (date, format = 'yyyy-MM-dd HH:mm:ss') => {
  if (!date) return ''
  let d = new Date(date)
  if (isNaN(d.getTime())) return ''

  const year = d.getFullYear()
  const month = d.getMonth() + 1
  const day = d.getDate()
  const hours = d.getHours()
  const minutes = d.getMinutes()
  const seconds = d.getSeconds()

  const padZero = (num) => (num < 10 ? '0' + num : num)

  return format
    .replace('yyyy', year)
    .replace('MM', padZero(month))
    .replace('dd', padZero(day))
    .replace('HH', padZero(hours))
    .replace('mm', padZero(minutes))
    .replace('ss', padZero(seconds))
}

/**
 * 获取相对时间描述（如“刚刚”、“5分钟前”等）
 * @param {Date|string|number} date - 日期
 * @returns {string} 相对时间描述
 */
export const timeAgo = (date) => {
  const now = new Date()
  const past = new Date(date)
  const diff = (now - past) / 1000 // 秒

  if (diff < 60) return '刚刚'
  if (diff < 3600) return `${Math.floor(diff / 60)}分钟前`
  if (diff < 86400) return `${Math.floor(diff / 3600)}小时前`
  if (diff < 2592000) return `${Math.floor(diff / 86400)}天前`
  return formatDate(past, 'yyyy-MM-dd')
}

/**
 * 判断是否为今日
 * @param {Date|string|number} date - 日期
 * @returns {boolean}
 */
export const isToday = (date) => {
  const today = new Date()
  const d = new Date(date)
  return d.getFullYear() === today.getFullYear() &&
    d.getMonth() === today.getMonth() &&
    d.getDate() === today.getDate()
}

/**
 * 获取本周的开始日期（周一）
 * @param {Date} date - 参考日期
 * @returns {Date}
 */
export const getWeekStart = (date = new Date()) => {
  const d = new Date(date)
  const day = d.getDay() // 0=周日
  const diff = (day === 0 ? 6 : day - 1) // 周一为起始
  d.setDate(d.getDate() - diff)
  return d
}