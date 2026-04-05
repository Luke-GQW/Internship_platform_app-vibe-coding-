// src/store/modules/app.js
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useAppStore = defineStore('app', () => {
  // 状态
  const isLoading = ref(false)               // 全局加载状态
  const networkConnected = ref(true)          // 网络连接状态
  const theme = ref(uni.getStorageSync('theme') || 'light') // 主题：light/dark
  const version = ref('1.0.0')               // 应用版本

  // 计算属性
  const isDark = computed(() => theme.value === 'dark')

  // 方法：设置全局加载状态
  function setLoading(loading) {
    isLoading.value = loading
  }

  // 方法：设置网络状态
  function setNetworkConnected(connected) {
    networkConnected.value = connected
  }

  // 方法：切换主题
  function toggleTheme() {
    theme.value = theme.value === 'light' ? 'dark' : 'light'
    uni.setStorageSync('theme', theme.value)
    // 可在此触发动态样式变化，例如设置根元素 class
    const root = document.documentElement
    if (root) {
      root.classList.toggle('dark-theme', theme.value === 'dark')
    }
  }

  // 方法：设置主题
  function setTheme(themeValue) {
    if (themeValue === 'light' || themeValue === 'dark') {
      theme.value = themeValue
      uni.setStorageSync('theme', themeValue)
      const root = document.documentElement
      if (root) {
        if (themeValue === 'dark') {
          root.classList.add('dark-theme')
        } else {
          root.classList.remove('dark-theme')
        }
      }
    }
  }

  // 初始化网络监听
  function initNetworkListener() {
    uni.onNetworkStatusChange((res) => {
      networkConnected.value = res.isConnected
      if (!res.isConnected) {
        uni.showToast({ title: '网络连接已断开', icon: 'none', duration: 2000 })
      }
    })
    // 获取初始网络状态
    uni.getNetworkType({
      success: (res) => {
        networkConnected.value = res.networkType !== 'none'
      }
    })
  }

  return {
    isLoading,
    networkConnected,
    theme,
    version,
    isDark,
    setLoading,
    setNetworkConnected,
    toggleTheme,
    setTheme,
    initNetworkListener
  }
})