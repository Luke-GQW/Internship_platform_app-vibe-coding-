<script setup>
import { onLaunch, onShow, onHide } from '@dcloudio/uni-app'
import { useAppStore } from './src/store'

onLaunch(() => {
  console.log('App Launch')
  // 初始化网络监听
  const appStore = useAppStore()
  appStore.initNetworkListener()
})

onShow(() => {
  console.log('App Show')
})

onHide(() => {
  console.log('App Hide')
})
</script>

<style>
/* 全局样式 */
page {
  background-color: #f5f5f5;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Helvetica, Arial, sans-serif;
}
/* 暗色主题变量 */
.dark-theme page {
  background-color: #1a1a1a;
  color: #e5e5e5;
}
</style>