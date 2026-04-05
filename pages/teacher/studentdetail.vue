<template>
  <view class="container" v-if="student">
    <view class="header">
      <image :src="student.avatar || '/static/images/default-avatar.png'" class="avatar"></image>
      <view class="info">
        <text class="name">{{ student.name }}</text>
        <text class="number">{{ student.studentNumber }}</text>
        <text class="class">{{ student.className || '' }}</text>
      </view>
    </view>

    <view class="tabs">
      <view 
        v-for="tab in tabs" 
        :key="tab.value" 
        class="tab-item" 
        :class="{ active: activeTab === tab.value }"
        @click="activeTab = tab.value"
      >
        {{ tab.label }}
      </view>
    </view>

    <view class="list" v-if="activeTab === 'daily'">
      <view v-for="log in dailyLogs" :key="log.id" class="item" @click="viewLog(log)">
        <text class="date">{{ log.logDate }}</text>
        <text class="content">{{ log.workContent }}</text>
        <text class="status" :class="getStatusClass(log.status)">{{ getStatusText(log.status) }}</text>
      </view>
      <view v-if="dailyLogs.length === 0" class="empty">暂无日志</view>
    </view>

    <view class="list" v-if="activeTab === 'weekly'">
      <view v-for="report in weeklyReports" :key="report.id" class="item" @click="viewReport(report)">
        <text class="date">{{ report.weekStartDate }} ~ {{ report.weekEndDate }}</text>
        <text class="content">{{ report.summaryText }}</text>
        <text class="status" :class="getStatusClass(report.status)">{{ getStatusText(report.status) }}</text>
      </view>
      <view v-if="weeklyReports.length === 0" class="empty">暂无周报</view>
    </view>

    <view class="list" v-if="activeTab === 'material'">
      <view v-for="material in materials" :key="material.id" class="item" @click="viewMaterial(material)">
        <text class="type">{{ getMaterialType(material.type) }}</text>
        <text class="version">v{{ material.version }}</text>
        <text class="status" :class="getStatusClass(material.status)">{{ getStatusText(material.status) }}</text>
      </view>
      <view v-if="materials.length === 0" class="empty">暂无材料</view>
    </view>

    <view class="feedback-section" v-if="activeTab === 'feedback'">
      <view v-for="feedback in feedbacks" :key="feedback.id" class="feedback-item">
        <text class="feedback-type">{{ feedback.businessTypeName }}</text>
        <text class="feedback-content">{{ feedback.comment }}</text>
        <text class="feedback-time">{{ formatDate(feedback.createdAt) }}</text>
      </view>
      <view v-if="feedbacks.length === 0" class="empty">暂无反馈</view>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import teacherApi from '../../src/api/modules/teacher'
import { formatDate } from '../../src/utils/date'

const { getStudentDetail, getStudentDailyLogs, getStudentWeeklyReports, getStudentMaterials, getStudentFeedbacks } = teacherApi

const studentId = ref('')
const student = ref(null)
const activeTab = ref('daily')
const dailyLogs = ref([])
const weeklyReports = ref([])
const materials = ref([])
const feedbacks = ref([])

const tabs = [
  { label: '实习日志', value: 'daily' },
  { label: '周报', value: 'weekly' },
  { label: '实习材料', value: 'material' },
  { label: '反馈', value: 'feedback' }
]

onMounted(() => {
  const pages = getCurrentPages()
  const page = pages[pages.length - 1]
  studentId.value = page.$page.options.id
  loadStudentInfo()
})

const loadStudentInfo = async () => {
  uni.showLoading({ title: '加载中...' })
  try {
    const res = await getStudentDetail(studentId.value)
    if (res.code === 200) student.value = res.data
  } catch (err) {
    uni.showToast({ title: '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

watch(activeTab, async (val) => {
  if (val === 'daily') await loadDailyLogs()
  if (val === 'weekly') await loadWeeklyReports()
  if (val === 'material') await loadMaterials()
  if (val === 'feedback') await loadFeedbacks()
}, { immediate: true })

const loadDailyLogs = async () => {
  const res = await getStudentDailyLogs(studentId.value)
  if (res.code === 200) dailyLogs.value = res.data.content || []
}
const loadWeeklyReports = async () => {
  const res = await getStudentWeeklyReports(studentId.value)
  if (res.code === 200) weeklyReports.value = res.data.content || []
}
const loadMaterials = async () => {
  const res = await getStudentMaterials(studentId.value)
  if (res.code === 200) materials.value = res.data || []
}
const loadFeedbacks = async () => {
  const res = await getStudentFeedbacks(studentId.value)
  if (res.code === 200) feedbacks.value = res.data || []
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
    1: '通过',
    2: '拒绝'
  }
  return map[status] || '未知'
}
const getMaterialType = (type) => {
  const map = { 1: '实习协议', 2: '实习报告' }
  return map[type] || '材料'
}
const viewLog = (log) => {
  uni.navigateTo({ url: `/pages/teacher/student-detail/log-detail?id=${log.id}` })
}
const viewReport = (report) => {
  uni.navigateTo({ url: `/pages/teacher/student-detail/report-detail?id=${report.id}` })
}
const viewMaterial = (material) => {
  uni.navigateTo({ url: `/pages/teacher/student-detail/material-detail?id=${material.id}` })
}
</script>

<style scoped>
.container {
  background: #f5f5f5;
  min-height: 100vh;
  padding: 20rpx;
}
.header {
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
  display: flex;
  align-items: center;
  margin-bottom: 20rpx;
}
.avatar {
  width: 100rpx;
  height: 100rpx;
  border-radius: 50%;
  margin-right: 20rpx;
}
.info {
  flex: 1;
}
.name {
  font-size: 36rpx;
  font-weight: bold;
  color: #333;
  display: block;
}
.number, .class {
  font-size: 28rpx;
  color: #999;
  margin-top: 10rpx;
  display: block;
}
.tabs {
  display: flex;
  background: #fff;
  border-radius: 20rpx;
  margin-bottom: 20rpx;
}
.tab-item {
  flex: 1;
  text-align: center;
  padding: 20rpx 0;
  font-size: 28rpx;
  color: #666;
  border-bottom: 2px solid transparent;
}
.tab-item.active {
  color: #2c3e50;
  border-bottom-color: #2c3e50;
}
.list {
  background: #fff;
  border-radius: 20rpx;
  overflow: hidden;
}
.item {
  padding: 20rpx;
  border-bottom: 1px solid #f0f0f0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.date {
  font-size: 28rpx;
  color: #333;
  width: 180rpx;
}
.content {
  flex: 1;
  font-size: 26rpx;
  color: #666;
  margin: 0 20rpx;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}
.version, .type {
  font-size: 26rpx;
  color: #999;
}
.status {
  font-size: 24rpx;
  padding: 4rpx 12rpx;
  border-radius: 30rpx;
}
.status.pending { background: #ffe6e6; color: #ff4d4f; }
.status.pass { background: #e6f7e6; color: #52c41a; }
.status.reject { background: #f0f0f0; color: #666; }
.feedback-item {
  background: #fff;
  border-radius: 20rpx;
  padding: 20rpx;
  margin-bottom: 20rpx;
}
.feedback-type {
  font-size: 28rpx;
  font-weight: bold;
  color: #333;
  display: block;
  margin-bottom: 10rpx;
}
.feedback-content {
  font-size: 28rpx;
  color: #666;
  display: block;
  margin-bottom: 10rpx;
}
.feedback-time {
  font-size: 24rpx;
  color: #999;
}
.empty {
  text-align: center;
  padding: 100rpx;
  color: #999;
  font-size: 28rpx;
}
</style>