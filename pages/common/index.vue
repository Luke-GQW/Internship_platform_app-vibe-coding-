<template>
  <view class="splash-container">
    <image src="/static/images/splash.png" mode="aspectFill" class="splash-image"></image>
    <text class="loading-text">正在进入实习管理平台...</text>
  </view>
</template>

<script setup>
import { onMounted } from 'vue'

onMounted(() => {
  // 获取用户角色
  const token = uni.getStorageSync('token')
  const role = uni.getStorageSync('userRole')
  
  if (!token) {
    // 未登录，跳转登录页
    setTimeout(() => {
      uni.redirectTo({ url: '/pages/common/login' })
    }, 1000)
    return
  }
  
  // 根据角色跳转对应首页
  let targetUrl = ''
  switch (role) {
    case 'student':
      targetUrl = '/pages/student/internship'
      break
    case 'teacher':
      targetUrl = '/pages/teacher/dashboard'
      break
    case 'enterprise':
      targetUrl = '/pages/enterprise/profile'
      break
    default:
      targetUrl = '/pages/common/login'
  }
  
  setTimeout(() => {
    uni.reLaunch({ url: targetUrl })
  }, 1500)
})
</script>

<style scoped>
.splash-container {
  width: 100%;
  height: 100vh;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  background: #ffffff;
}
.splash-image {
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0;
  left: 0;
  z-index: 0;
}
.loading-text {
  position: relative;
  z-index: 1;
  font-size: 32rpx;
  color: #fff;
  background: rgba(0,0,0,0.6);
  padding: 20rpx 40rpx;
  border-radius: 50rpx;
  margin-top: 80vh;
}
</style>