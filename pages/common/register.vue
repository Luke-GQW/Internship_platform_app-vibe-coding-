<template>
  <view class="register-container">
    <view class="title">企业注册</view>

    <view class="form-area">
      <view class="input-item">
        <text class="label">企业名称</text>
        <input v-model="form.companyName" placeholder="请输入企业名称" class="input" />
      </view>
      <view class="input-item">
        <text class="label">统一社会信用代码</text>
        <input v-model="form.creditCode" placeholder="请输入18位统一社会信用代码" class="input" />
      </view>
      <view class="input-item">
        <text class="label">联系人姓名</text>
        <input v-model="form.contactName" placeholder="请输入联系人姓名" class="input" />
      </view>
      <view class="input-item">
        <text class="label">联系人手机号</text>
        <input v-model="form.contactPhone" placeholder="请输入联系人手机号" class="input" />
      </view>
      <view class="input-item">
        <text class="label">联系人邮箱</text>
        <input v-model="form.contactEmail" placeholder="请输入联系人邮箱" class="input" />
      </view>
      <view class="input-item">
        <text class="label">密码</text>
        <input v-model="form.password" type="password" placeholder="6-20位密码" class="input" />
      </view>
      <view class="input-item">
        <text class="label">确认密码</text>
        <input v-model="confirmPassword" type="password" placeholder="请再次输入密码" class="input" />
      </view>
      <view class="input-item">
        <text class="label">企业类型</text>
        <input v-model="form.companyType" placeholder="请输入企业类型" class="input" />
      </view>
      <view class="input-item">
        <text class="label">所属行业</text>
        <input v-model="form.industry" placeholder="请输入所属行业" class="input" />
      </view>
      <view class="input-item">
        <text class="label">企业规模</text>
        <input v-model="form.scale" placeholder="请输入企业规模" class="input" />
      </view>
      <view class="input-item">
        <text class="label">企业简介</text>
        <textarea v-model="form.description" placeholder="请输入企业简介" class="textarea"></textarea>
      </view>
      <view v-if="errorMsg" class="error-msg">{{ errorMsg }}</view>
      <button class="register-btn" @click="handleRegister">注册</button>
    </view>

    <view class="login-link">
      <text @click="goLogin">已有账号？去登录</text>
    </view>
  </view>
</template>

<script setup>
import { ref } from 'vue'
import authApi from '../../src/api/modules/auth'

const form = ref({
  companyName: '',
  creditCode: '',
  contactName: '',
  contactPhone: '',
  contactEmail: '',
  password: '',
  companyType: '',
  industry: '',
  scale: '',
  description: ''
})
const confirmPassword = ref('')
const errorMsg = ref('')

const validate = () => {
  if (!form.value.companyName) {
    errorMsg.value = '企业名称不能为空'
    return false
  }
  if (!form.value.creditCode) {
    errorMsg.value = '统一社会信用代码不能为空'
    return false
  }
  if (form.value.creditCode.length !== 18) {
    errorMsg.value = '统一社会信用代码为18位'
    return false
  }
  if (!form.value.contactName) {
    errorMsg.value = '联系人姓名不能为空'
    return false
  }
  if (!form.value.contactPhone) {
    errorMsg.value = '联系人手机号不能为空'
    return false
  }
  const phoneReg = /^1[3-9]\d{9}$/
  if (!phoneReg.test(form.value.contactPhone)) {
    errorMsg.value = '手机号格式不正确'
    return false
  }
  if (form.value.contactEmail && !/^[^\s@]+@([^\s@]+\.)+[^\s@]+$/.test(form.value.contactEmail)) {
    errorMsg.value = '邮箱格式不正确'
    return false
  }
  if (!form.value.password) {
    errorMsg.value = '密码不能为空'
    return false
  }
  if (form.value.password.length < 6 || form.value.password.length > 20) {
    errorMsg.value = '密码长度需6-20位'
    return false
  }
  if (form.value.password !== confirmPassword.value) {
    errorMsg.value = '两次输入的密码不一致'
    return false
  }
  errorMsg.value = ''
  return true
}

const handleRegister = async () => {
  if (!validate()) return
  uni.showLoading({ title: '注册中...' })
  try {
    const res = await authApi.enterpriseRegister(form.value)
    if (res.code === 200) {
      uni.showToast({ title: '注册成功，请等待管理员审核', icon: 'success' })
      setTimeout(() => {
        uni.navigateTo({ url: '/pages/common/login' })
      }, 1500)
    } else {
      errorMsg.value = res.message || '注册失败'
    }
  } catch (err) {
    errorMsg.value = err.message || '网络错误'
  } finally {
    uni.hideLoading()
  }
}

const goLogin = () => {
  uni.navigateTo({ url: '/pages/common/login' })
}
</script>

<style scoped>
.register-container {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 40rpx 60rpx;
}
.title {
  font-size: 48rpx;
  font-weight: bold;
  text-align: center;
  margin-bottom: 60rpx;
  color: #2c3e50;
}
.form-area {
  background: #fff;
  border-radius: 20rpx;
  padding: 40rpx;
}
.input-item {
  margin-bottom: 30rpx;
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
.textarea {
  width: 100%;
  font-size: 32rpx;
  padding: 10rpx 0;
  min-height: 120rpx;
  border: 1px solid #eee;
  border-radius: 8rpx;
  padding: 10rpx;
}
.radio-group {
  display: flex;
}
.radio-label {
  margin-right: 40rpx;
}
.picker {
  font-size: 32rpx;
  padding: 10rpx 0;
  color: #333;
}
.error-msg {
  color: #ff4d4f;
  font-size: 26rpx;
  margin-bottom: 20rpx;
}
.register-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  font-size: 32rpx;
  margin-top: 40rpx;
}
.login-link {
  text-align: center;
  margin-top: 40rpx;
  font-size: 28rpx;
  color: #2c3e50;
}
</style>