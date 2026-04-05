// src/store/modules/notification.js
import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useNotificationStore = defineStore('notification', () => {
  // 状态：存储待展示的全局消息
  const messages = ref([])  // 每个消息对象包含 id, type, text, duration

  let nextId = 1

  // 方法：添加消息
  function addMessage({ type = 'info', text, duration = 2000 }) {
    const id = nextId++
    messages.value.push({ id, type, text, duration })
    // 自动移除
    setTimeout(() => {
      removeMessage(id)
    }, duration)
    return id
  }

  // 方法：移除消息
  function removeMessage(id) {
    const index = messages.value.findIndex(msg => msg.id === id)
    if (index !== -1) {
      messages.value.splice(index, 1)
    }
  }

  // 方法：清空所有消息
  function clearMessages() {
    messages.value = []
  }

  // 便捷方法：显示成功消息
  function success(text, duration = 2000) {
    return addMessage({ type: 'success', text, duration })
  }

  // 便捷方法：显示错误消息
  function error(text, duration = 2000) {
    return addMessage({ type: 'error', text, duration })
  }

  // 便捷方法：显示警告消息
  function warning(text, duration = 2000) {
    return addMessage({ type: 'warning', text, duration })
  }

  // 便捷方法：显示信息消息
  function info(text, duration = 2000) {
    return addMessage({ type: 'info', text, duration })
  }

  // 显示提示弹窗（uni.showToast 封装，但也可存入消息队列）
  function showToast(title, icon = 'none', duration = 2000) {
    uni.showToast({ title, icon, duration })
  }

  // 显示模态框
  function showModal(options) {
    return new Promise((resolve, reject) => {
      uni.showModal({
        ...options,
        success: (res) => resolve(res),
        fail: (err) => reject(err)
      })
    })
  }

  return {
    messages,
    addMessage,
    removeMessage,
    clearMessages,
    success,
    error,
    warning,
    info,
    showToast,
    showModal
  }
})