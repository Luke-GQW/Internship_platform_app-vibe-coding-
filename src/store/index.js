// src/store/index.js
import { createPinia } from 'pinia'
import { useUserStore } from './modules/user'
import { useAppStore } from './modules/app'
import { useNotificationStore } from './modules/notification'

const pinia = createPinia()

// 导出 pinia 实例和各个 store
export { pinia, useUserStore, useAppStore, useNotificationStore }

// 可选：导出默认对象，便于直接使用
export default pinia