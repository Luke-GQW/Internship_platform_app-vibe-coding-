<template>
  <view class="container">
    <view class="form-area">
      <view class="input-item">
        <text class="label">企业名称</text>
        <input v-model="form.companyName" placeholder="请输入企业名称" />
      </view>
      <view class="input-item">
        <text class="label">统一社会信用代码</text>
        <input v-model="form.creditCode" placeholder="请输入信用代码" />
      </view>
      <view class="input-item">
        <text class="label">企业类型</text>
        <input v-model="form.companyType" placeholder="请输入企业类型" />
      </view>
      <view class="input-item">
        <text class="label">所属行业</text>
        <input v-model="form.industry" placeholder="请输入所属行业" />
      </view>
      <view class="input-item">
        <text class="label">企业规模</text>
        <input v-model="form.scale" placeholder="请输入企业规模" />
      </view>
      <view class="input-item">
        <text class="label">联系人姓名</text>
        <input v-model="form.contactName" placeholder="请输入联系人" />
      </view>
      <view class="input-item">
        <text class="label">联系人手机</text>
        <input v-model="form.contactPhone" placeholder="请输入手机号" />
      </view>
      <view class="input-item">
        <text class="label">联系人邮箱</text>
        <input v-model="form.contactEmail" placeholder="请输入邮箱" />
      </view>
      <view class="input-item">
        <text class="label">企业简介</text>
        <textarea v-model="form.description" placeholder="请输入企业简介" rows="4" />
      </view>
      <view class="status-info" v-if="enterprise.status !== undefined">
        <text>审核状态：</text>
        <text :class="getStatusClass(enterprise.status)">{{ getStatusText(enterprise.status) }}</text>
        <text v-if="enterprise.rejectReason" class="reject-reason">拒绝原因：{{ enterprise.rejectReason }}</text>
      </view>
      <button class="save-btn" @click="saveProfile">保存修改</button>
    </view>
    
    <view class="logout-section">
      <button class="logout-btn" @click="handleLogout">退出登录</button>
    </view>
    
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import enterpriseApi from '../../src/api/modules/enterprise'
import { useUserStore } from '../../src/store/modules/user'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getEnterpriseInfo, updateEnterpriseInfo } = enterpriseApi

const userStore = useUserStore()
const enterprise = ref({})
const form = ref({})

const loadData = async () => {
  uni.showLoading({ title: '加载中...' })
  try {
    const res = await getEnterpriseInfo()
    if (res.code === 200) {
      enterprise.value = res.data
      form.value = { ...res.data }
    }
  } catch (err) {
    uni.showToast({ title: '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const saveProfile = async () => {
  uni.showLoading({ title: '保存中...' })
  try {
    const res = await updateEnterpriseInfo(form.value)
    if (res.code === 200) {
      uni.showToast({ title: '保存成功', icon: 'success' })
      loadData()
    } else {
      uni.showToast({ title: res.message || '保存失败', icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: '网络错误', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const getStatusClass = (status) => {
  const map = {
    0: 'pending',
    1: 'pass',
    2: 'reject'
  }
  return map[status] || ''
}
const getStatusText = (status) => {
  const map = {
    0: '待审核',
    1: '已通过',
    2: '已拒绝'
  }
  return map[status] || '未知'
}

const handleLogout = async () => {
  uni.showModal({
    title: '确认退出',
    content: '确定要退出登录吗？',
    success: async (res) => {
      if (res.confirm) {
        await userStore.logout()
      }
    }
  })
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.container {
  background: #f5f5f5;
  min-height: 100vh;
  padding: 20rpx;
  padding-bottom: 120rpx; /* 为TabBar留出空间 */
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
input, textarea {
  width: 100%;
  font-size: 32rpx;
  padding: 10rpx 0;
}
.status-info {
  margin: 30rpx 0;
  font-size: 28rpx;
  color: #666;
}
.status-info .pending { color: #ff9800; }
.status-info .pass { color: #52c41a; }
.status-info .reject { color: #ff4d4f; }
.reject-reason {
  display: block;
  margin-top: 10rpx;
  color: #ff4d4f;
}
.save-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  font-size: 32rpx;
  margin-top: 40rpx;
}

.logout-section {
  margin-top: 40rpx;
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
}

.logout-btn {
  background: #ff4d4f;
  color: #fff;
  border-radius: 50rpx;
  font-size: 32rpx;
}
</style>