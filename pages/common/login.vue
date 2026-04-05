<template>
  <view class="login-container">
    <view class="logo-area">
      <image src="/static/images/logo.png" class="logo" mode="aspectFit"></image>
      <text class="app-name">实习管理平台</text>
    </view>

    <view class="form-area">
      <!-- 登录类型选择 -->
      <view class="login-type">
        <text 
          :class="{ active: loginType === 'student' }" 
          @click="loginType = 'student'"
        >学生登录</text>
        <text 
          :class="{ active: loginType === 'teacher' }" 
          @click="loginType = 'teacher'"
        >教师登录</text>
        <text 
          :class="{ active: loginType === 'enterprise' }" 
          @click="loginType = 'enterprise'"
        >企业登录</text>
      </view>
      
      <view class="input-item">
        <text class="label">账号</text>
        <input 
          v-model="form.username" 
          type="text" 
          :placeholder="getPlaceholder()" 
          class="input"
          @blur="validateUsername"
        />
      </view>
      <view class="input-item">
        <text class="label">密码</text>
        <input 
          v-model="form.password" 
          type="password" 
          placeholder="请输入密码" 
          class="input"
          @blur="validatePassword"
        />
      </view>
      <view v-if="errorMsg" class="error-msg">{{ errorMsg }}</view>
      <button class="login-btn" @click="handleLogin">{{ getLoginText() }}</button>
    </view>

    <view class="other-actions">
      <text class="register-link" @click="goRegister">注册账号</text>
      <text class="wechat-login" @click="wechatLogin">微信登录</text>
    </view>
  </view>
</template>

<script setup>
import { ref } from 'vue'
import { useUserStore } from '../../src/store/modules/user'
import authApi from '../../src/api/modules/auth'

const userStore = useUserStore()

// 登录类型：student, teacher, enterprise
const loginType = ref('student')

const form = ref({
  username: '',
  password: ''
})
const errorMsg = ref('')

const validateUsername = () => {
  if (!form.value.username) {
    errorMsg.value = '账号不能为空'
    return false
  }
  errorMsg.value = ''
  return true
}

const validatePassword = () => {
  if (!form.value.password) {
    errorMsg.value = '密码不能为空'
    return false
  }
  errorMsg.value = ''
  return true
}

// 获取账号输入框占位符
const getPlaceholder = () => {
  switch (loginType.value) {
    case 'student':
      return '请输入学号'
    case 'teacher':
      return '请输入工号'
    case 'enterprise':
      return '请输入企业账号'
    default:
      return '请输入账号'
  }
}

// 获取登录按钮文本
const getLoginText = () => {
  switch (loginType.value) {
    case 'student':
      return '学生登录'
    case 'teacher':
      return '教师登录'
    case 'enterprise':
      return '企业登录'
    default:
      return '登录'
  }
}

const handleLogin = async () => {
  if (!validateUsername() || !validatePassword()) return
  
  console.log('Login form data:', form.value)
  console.log('Login type:', loginType.value)
  uni.showLoading({ title: '登录中...' })
  try {
    let res
    // 根据登录类型调用对应接口
    switch (loginType.value) {
      case 'student':
        console.log('Calling studentLogin API')
        res = await authApi.studentLogin(form.value)
        break
      case 'teacher':
        console.log('Calling teacherLogin API')
        res = await authApi.teacherLogin(form.value)
        break
      case 'enterprise':
        console.log('Calling enterpriseLogin API')
        res = await authApi.enterpriseLogin(form.value)
        break
      default:
        throw new Error('请选择登录类型')
    }
    
    console.log('Login API response:', res)
    if (res.code === 200) {
      // 保存用户信息和 token
      userStore.setUserInfo(res.data)
      uni.setStorageSync('token', res.data.token)
      uni.setStorageSync('userRole', res.data.role)
      uni.showToast({ title: '登录成功', icon: 'success' })
      // 根据角色跳转
      setTimeout(() => {
        redirectByRole(res.data.role)
      }, 1500)
    } else {
      errorMsg.value = res.message || '登录失败'
    }
  } catch (err) {
    console.error('Login error:', err)
    errorMsg.value = err.message || '网络错误'
  } finally {
    uni.hideLoading()
  }
}

const redirectByRole = (role) => {
  let url = ''
  switch (role) {
    case 'student':
      url = '/pages/student/internship'
      break
    case 'teacher':
      url = '/pages/teacher/dashboard'
      break
    case 'enterprise':
      url = '/pages/enterprise/profile'
      break
    default:
      url = '/pages/common/index'
  }
  uni.reLaunch({ url })
}

const wechatLogin = () => {
  uni.login({
    provider: 'weixin',
    success: async (loginRes) => {
      const { code } = loginRes
      uni.showLoading({ title: '登录中...' })
      try {
        const res = await authApi.wechatLogin({ code })
        if (res.code === 200) {
          userStore.setUserInfo(res.data)
          uni.setStorageSync('token', res.data.token)
          uni.setStorageSync('userRole', res.data.role)
          uni.showToast({ title: '登录成功', icon: 'success' })
          redirectByRole(res.data.role)
        } else {
          errorMsg.value = res.message || '微信登录失败'
        }
      } catch (err) {
        errorMsg.value = err.message || '网络错误'
      } finally {
        uni.hideLoading()
      }
    },
    fail: (err) => {
      errorMsg.value = '获取微信授权失败：' + err.errMsg
    }
  })
}

const goRegister = () => {
  uni.navigateTo({ url: '/pages/common/register' })
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 0 60rpx;
  box-sizing: border-box;
  display: flex;
  flex-direction: column;
  justify-content: center;
}
.logo-area {
  text-align: center;
  margin-bottom: 100rpx;
}
.logo {
  width: 160rpx;
  height: 160rpx;
}
.app-name {
  display: block;
  margin-top: 20rpx;
  font-size: 36rpx;
  font-weight: bold;
  color: #333;
}
.form-area {
  background: #fff;
  border-radius: 20rpx;
  padding: 40rpx;
  box-shadow: 0 4rpx 20rpx rgba(0,0,0,0.05);
}
/* 登录类型选择 */
.login-type {
  display: flex;
  margin-bottom: 40rpx;
  border-bottom: 1px solid #eee;
  padding-bottom: 20rpx;
}
.login-type text {
  flex: 1;
  text-align: center;
  font-size: 32rpx;
  color: #666;
  padding: 10rpx 0;
  border-bottom: 2px solid transparent;
}
.login-type text.active {
  color: #2c3e50;
  font-weight: bold;
  border-bottom-color: #2c3e50;
}
.input-item {
  margin-bottom: 40rpx;
  border-bottom: 1px solid #eee;
  padding-bottom: 10rpx;
}
.label {
  font-size: 28rpx;
  color: #666;
  display: block;
  margin-bottom: 10rpx;
}
.input {
  width: 100%;
  font-size: 32rpx;
  padding: 10rpx 0;
}
.error-msg {
  color: #ff4d4f;
  font-size: 26rpx;
  margin-bottom: 20rpx;
}
.login-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  font-size: 32rpx;
  margin-top: 40rpx;
}
.other-actions {
  margin-top: 60rpx;
  display: flex;
  justify-content: space-between;
  font-size: 28rpx;
  color: #2c3e50;
}
.register-link, .wechat-login {
  text-decoration: underline;
}
</style>