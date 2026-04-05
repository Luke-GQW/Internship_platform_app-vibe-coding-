<template>
  <view class="internship-container">
    <view class="card">
      <view class="title">实习信息填报</view>
      <view class="form-item">
        <text class="label">企业名称</text>
        <input v-model="companyName" placeholder="请输入企业名称" class="input" />
      </view>
      <view class="form-item">
        <text class="label">岗位</text>
        <input v-model="jobTitle" placeholder="请输入岗位名称" class="input" />
      </view>
      <view class="form-item">
        <text class="label">企业导师</text>
        <input v-model="mentorName" placeholder="请输入导师姓名" class="input" />
      </view>
      <view class="form-item">
        <text class="label">导师联系方式</text>
        <input v-model="mentorContact" placeholder="请输入导师联系方式" class="input" />
      </view>
      <view class="form-item">
        <text class="label">实习内容</text>
        <textarea v-model="internshipContent" placeholder="请输入实习内容" class="textarea" />
      </view>
      <view class="form-item">
        <text class="label">实习开始日期</text>
        <picker mode="date" @change="onStartDateChange" :value="startDate">
          <view class="picker">{{ startDate || '请选择日期' }}</view>
        </picker>
      </view>
      <view class="form-item">
        <text class="label">实习结束日期</text>
        <picker mode="date" @change="onEndDateChange" :value="endDate">
          <view class="picker">{{ endDate || '请选择日期' }}</view>
        </picker>
      </view>
      <button class="submit-btn" @click="submitInternship">提交</button>
    </view>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import studentApi from '../../src/api/modules/student'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { fillInternshipInfo, getInternshipDetail } = studentApi

const companyName = ref('')
const jobTitle = ref('')
const mentorName = ref('')
const mentorContact = ref('')
const internshipContent = ref('')
const startDate = ref('')
const endDate = ref('')

onMounted(async () => {
  // 如果已有实习信息，回显
  try {
    const res = await getInternshipDetail()
    if (res.code === 200 && res.data) {
      const data = res.data
      companyName.value = data.companyName || ''
      jobTitle.value = data.jobTitle || ''
      mentorName.value = data.mentorName || ''
      mentorContact.value = data.mentorContact || ''
      internshipContent.value = data.internshipContent || ''
      startDate.value = data.startDate
      endDate.value = data.endDate
    }
  } catch (err) {
    console.error('获取实习信息失败', err)
  }
})

const onStartDateChange = (e) => {
  startDate.value = e.detail.value
}
const onEndDateChange = (e) => {
  endDate.value = e.detail.value
}

const submitInternship = async () => {
  if (!companyName.value) {
    uni.showToast({ title: '请输入企业名称', icon: 'none' })
    return
  }
  if (!jobTitle.value) {
    uni.showToast({ title: '请输入岗位名称', icon: 'none' })
    return
  }
  if (!mentorName.value) {
    uni.showToast({ title: '请输入导师姓名', icon: 'none' })
    return
  }
  if (!mentorContact.value) {
    uni.showToast({ title: '请输入导师联系方式', icon: 'none' })
    return
  }
  if (!internshipContent.value) {
    uni.showToast({ title: '请输入实习内容', icon: 'none' })
    return
  }
  if (!startDate.value || !endDate.value) {
    uni.showToast({ title: '请选择实习日期', icon: 'none' })
    return
  }
  const data = {
    companyName: companyName.value,
    jobTitle: jobTitle.value,
    mentorName: mentorName.value,
    mentorContact: mentorContact.value,
    internshipContent: internshipContent.value,
    startDate: startDate.value,
    endDate: endDate.value
  }
  uni.showLoading({ title: '提交中...' })
  try {
    const res = await fillInternshipInfo(data)
    if (res.code === 200) {
      uni.showToast({ title: '提交成功', icon: 'success' })
    } else {
      uni.showToast({ title: res.message, icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: err.message || '提交失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}
</script>

<style scoped>
.internship-container {
  padding: 30rpx;
  background: #f5f5f5;
  min-height: 100vh;
  padding-bottom: 120rpx; /* 为TabBar留出空间 */
}
.card {
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
}
.title {
  font-size: 36rpx;
  font-weight: bold;
  margin-bottom: 40rpx;
  text-align: center;
}
.form-item {
  margin-bottom: 30rpx;
  border-bottom: 1px solid #eee;
  padding-bottom: 20rpx;
}
.label {
  font-size: 28rpx;
  color: #666;
  display: block;
  margin-bottom: 10rpx;
}
.picker {
  font-size: 32rpx;
  color: #333;
}
.input {
  font-size: 32rpx;
  color: #333;
  width: 100%;
  padding: 10rpx 0;
}
.textarea {
  font-size: 28rpx;
  color: #333;
  width: 100%;
  height: 200rpx;
  background: #f9f9f9;
  border-radius: 10rpx;
  padding: 20rpx;
  margin-top: 10rpx;
}
.submit-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  margin-top: 40rpx;
}
</style>