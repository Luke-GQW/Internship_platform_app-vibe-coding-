<template>
  <view class="container" v-if="student">
    <view class="student-info">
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
      <view v-for="log in dailyLogs" :key="log.id" class="log-card">
        <text class="date">{{ log.logDate }}</text>
        <text class="content">{{ log.workContent }}</text>
        <button class="view-btn" @click="viewLog(log)">查看详情</button>
      </view>
      <view v-if="dailyLogs.length === 0" class="empty">暂无日志</view>
    </view>

    <view class="list" v-if="activeTab === 'weekly'">
      <view v-for="report in weeklyReports" :key="report.id" class="report-card">
        <text class="date">{{ report.weekStartDate }} ~ {{ report.weekEndDate }}</text>
        <text class="content">{{ report.summaryText }}</text>
        <button class="view-btn" @click="viewReport(report)">查看详情</button>
      </view>
      <view v-if="weeklyReports.length === 0" class="empty">暂无周报</view>
    </view>

    <view class="evaluate-section">
      <view class="input-item">
        <text>评分（0-100）</text>
        <input v-model="score" type="number" placeholder="请输入分数" />
      </view>
      <view class="input-item">
        <text>评语</text>
        <textarea v-model="comment" placeholder="请输入评语" rows="4" />
      </view>
      <button class="submit-btn" @click="submitEvaluation">提交评价</button>
    </view>
  <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import enterpriseApi from '../../src/api/modules/enterprise'
import { formatDate } from '../../src/utils/date'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getStudentDetail, getStudentDailyLogs, getStudentWeeklyReports, evaluateStudent } = enterpriseApi

const studentId = ref('')
const student = ref(null)
const activeTab = ref('daily')
const dailyLogs = ref([])
const weeklyReports = ref([])
const score = ref('')
const comment = ref('')

const tabs = [
  { label: '实习日志', value: 'daily' },
  { label: '周报', value: 'weekly' }
]

onMounted(() => {
  const pages = getCurrentPages()
  const page = pages[pages.length - 1]
  studentId.value = page.$page.options.studentId
  loadStudentInfo()
})

const loadStudentInfo = async () => {
  if (!studentId.value) {
    uni.showToast({ title: '参数错误', icon: 'none' })
    return
  }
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

const loadDailyLogs = async () => {
  if (!studentId.value) return
  const res = await getStudentDailyLogs(studentId.value)
  if (res.code === 200) dailyLogs.value = res.data.content || []
}
const loadWeeklyReports = async () => {
  if (!studentId.value) return
  const res = await getStudentWeeklyReports(studentId.value)
  if (res.code === 200) weeklyReports.value = res.data.content || []
}

watch(activeTab, async (val) => {
  if (val === 'daily') await loadDailyLogs()
  if (val === 'weekly') await loadWeeklyReports()
}, { immediate: true })

const viewLog = (log) => {
  uni.navigateTo({ url: `/pages/enterprise/evaluation/log-detail?id=${log.id}` })
}
const viewReport = (report) => {
  uni.navigateTo({ url: `/pages/enterprise/evaluation/report-detail?id=${report.id}` })
}

const submitEvaluation = async () => {
  if (!score.value) {
    uni.showToast({ title: '请输入评分', icon: 'none' })
    return
  }
  const numScore = parseFloat(score.value)
  if (numScore < 0 || numScore > 100) {
    uni.showToast({ title: '评分应在0-100之间', icon: 'none' })
    return
  }
  uni.showLoading({ title: '提交中...' })
  try {
    const res = await evaluateStudent({
      studentId: studentId.value,
      score: numScore,
      comment: comment.value
    })
    if (res.code === 200) {
      uni.showToast({ title: '评价成功', icon: 'success' })
      setTimeout(() => {
        uni.navigateBack()
      }, 1500)
    } else {
      uni.showToast({ title: res.message || '评价失败', icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: '网络错误', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}
</script>

<style scoped>

.container {
  background: #f5f5f5;
  min-height: 100vh;
  padding: 20rpx;
}
.student-info {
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
  margin-bottom: 20rpx;
}
.log-card, .report-card {
  padding: 30rpx;
  border-bottom: 1px solid #f0f0f0;
}
.date {
  font-size: 28rpx;
  color: #999;
  display: block;
  margin-bottom: 10rpx;
}
.content {
  font-size: 28rpx;
  color: #666;
  display: block;
  margin-bottom: 20rpx;
}
.view-btn {
  background: #f0f0f0;
  color: #666;
  font-size: 26rpx;
  width: 140rpx;
  height: 60rpx;
  line-height: 60rpx;
  border-radius: 30rpx;
  padding: 0;
}
.evaluate-section {
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
}
.input-item {
  margin-bottom: 30rpx;
}
.input-item text {
  display: block;
  font-size: 28rpx;
  color: #333;
  margin-bottom: 10rpx;
}
.input-item input, .input-item textarea {
  width: 100%;
  border: 1px solid #ddd;
  border-radius: 10rpx;
  padding: 20rpx;
  font-size: 28rpx;
}
.submit-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  font-size: 32rpx;
  margin-top: 30rpx;
}
.empty {
  text-align: center;
  padding: 100rpx;
  color: #999;
  font-size: 28rpx;
}
</style>