<template>
  <view class="dashboard-container">
    <!-- 顶部操作区 -->
    <view class="top-bar">
      <text class="welcome">欢迎，老师</text>
      <button class="logout-btn" @click="handleLogout">退出登录</button>
    </view>
    
    <!-- 统计卡片 -->
    <view class="stats-grid">
      <view class="stat-card" @click="goToPage('/pages/teacher/review')">
        <text class="stat-num">{{ stats.pendingReview }}</text>
        <text class="stat-label">待审核</text>
      </view>
      <view class="stat-card" @click="goToPage('/pages/teacher/studentlist')">
        <text class="stat-num">{{ stats.myStudents }}</text>
        <text class="stat-label">所指导学生</text>
      </view>
      <view class="stat-card" @click="goToPage('/pages/teacher/assessment')">
        <text class="stat-num">{{ stats.pendingAssessment }}</text>
        <text class="stat-label">待评定</text>
      </view>
      <view class="stat-card" @click="goToPage('/pages/teacher/dashboard')">
        <text class="stat-num">{{ stats.unhandledTasks }}</text>
        <text class="stat-label">待办任务</text>
      </view>
    </view>

    <!-- 待办任务列表 -->
    <view class="section">
      <view class="section-header">
        <text class="section-title">待办任务</text>
        <text class="more" @click="goToPage('/pages/teacher/dashboard')">更多</text>
      </view>
      <view class="task-list">
        <view v-for="task in tasks" :key="task.id" class="task-item" @click="handleTask(task)">
          <text class="task-title">{{ task.title }}</text>
          <text class="task-time">{{ formatDate(task.createdAt) }}</text>
        </view>
        <view v-if="tasks.length === 0" class="empty">暂无待办任务</view>
      </view>
    </view>

    <!-- 最近审核记录 -->
    <view class="section">
      <view class="section-header">
        <text class="section-title">最近审核</text>
        <text class="more" @click="goToPage('/pages/teacher/review')">更多</text>
      </view>
      <view class="review-list">
        <view v-for="record in recentReviews" :key="record.id" class="review-item">
          <text class="review-type">{{ getBusinessTypeName(record.businessType) }}</text>
          <text class="review-result" :class="record.result === 1 ? 'pass' : 'reject'">
            {{ record.result === 1 ? '通过' : '拒绝' }}
          </text>
          <text class="review-time">{{ formatDate(record.createdAt) }}</text>
        </view>
        <view v-if="recentReviews.length === 0" class="empty">暂无审核记录</view>
      </view>
    </view>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import teacherApi from '../../src/api/modules/teacher'
import { formatDate } from '../../src/utils/date'
import { useUserStore } from '../../src/store/modules/user'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const userStore = useUserStore()

const { getTeacherStats, getRecentTasks, getRecentReviews } = teacherApi

const stats = ref({
  pendingReview: 0,
  myStudents: 0,
  pendingAssessment: 0,
  unhandledTasks: 0
})
const tasks = ref([])
const recentReviews = ref([])

onMounted(async () => {
  await loadData()
})

const loadData = async () => {
  uni.showLoading({ title: '加载中...' })
  try {
    const [statsRes, tasksRes, reviewsRes] = await Promise.all([
      getTeacherStats(),
      getRecentTasks({ size: 5 }),
      getRecentReviews({ size: 5 })
    ])
    if (statsRes.code === 200) stats.value = statsRes.data
    if (tasksRes.code === 200) tasks.value = tasksRes.data.content || []
    if (reviewsRes.code === 200) recentReviews.value = reviewsRes.data.content || []
  } catch (err) {
    uni.showToast({ title: '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const goToPage = (url) => {
  uni.navigateTo({ url })
}

const handleTask = (task) => {
  // 根据任务类型跳转到对应处理页面
  if (task.type === 1) { // 审核任务
    uni.navigateTo({ url: `/pages/teacher/review/detail?id=${task.relatedId}` })
  } else {
    uni.showToast({ title: '查看详情', icon: 'none' })
  }
}

const getBusinessTypeName = (type) => {
  const map = { 1: '实习', 2: '材料', 3: '岗位', 4: '企业' }
  return map[type] || '未知'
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
</script>

<style scoped>
.dashboard-container {
  background: #f5f5f5;
  min-height: 100vh;
  padding: 20rpx;
  padding-bottom: 120rpx; /* 为TabBar留出空间 */
}

.top-bar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 40rpx;
}

.welcome {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
}

.logout-btn {
  background: #ff4d4f;
  color: #fff;
  border-radius: 50rpx;
  font-size: 28rpx;
  padding: 10rpx 20rpx;
  line-height: normal;
  height: auto;
}
.stats-grid {
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  margin-bottom: 40rpx;
}
.stat-card {
  background: #fff;
  width: calc(50% - 20rpx);
  margin-bottom: 20rpx;
  padding: 30rpx;
  border-radius: 20rpx;
  text-align: center;
  box-shadow: 0 2rpx 8rpx rgba(0,0,0,0.05);
}
.stat-num {
  font-size: 48rpx;
  font-weight: bold;
  color: #2c3e50;
  display: block;
}
.stat-label {
  font-size: 28rpx;
  color: #666;
  margin-top: 10rpx;
}
.section {
  background: #fff;
  border-radius: 20rpx;
  margin-bottom: 40rpx;
  padding: 20rpx;
}
.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-bottom: 20rpx;
  border-bottom: 1px solid #eee;
}
.section-title {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
}
.more {
  font-size: 28rpx;
  color: #2c3e50;
}
.task-item, .review-item {
  padding: 20rpx 0;
  border-bottom: 1px solid #f0f0f0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.task-title {
  font-size: 28rpx;
  color: #333;
}
.task-time, .review-time {
  font-size: 24rpx;
  color: #999;
}
.review-type {
  font-size: 28rpx;
  color: #333;
}
.review-result {
  font-size: 28rpx;
  margin-left: 20rpx;
}
.pass { color: #52c41a; }
.reject { color: #ff4d4f; }
.empty {
  text-align: center;
  padding: 40rpx;
  color: #999;
  font-size: 28rpx;
}
</style>