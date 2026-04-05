<template>
  <view class="weekly-report-container">
    <!-- 提交周报表单 -->
    <view class="card">
      <view class="title">提交周报</view>
      <view class="form-item">
        <text class="label">周开始日期</text>
        <picker mode="date" @change="onStartDateChange" :value="weekStartDate">
          <view class="picker">{{ weekStartDate || '请选择' }}</view>
        </picker>
      </view>
      <view class="form-item">
        <text class="label">周结束日期</text>
        <picker mode="date" @change="onEndDateChange" :value="weekEndDate">
          <view class="picker">{{ weekEndDate || '请选择' }}</view>
        </picker>
      </view>
      <view class="form-item">
        <text class="label">总结内容</text>
        <textarea v-model="summaryText" placeholder="本周工作总结" class="textarea"></textarea>
      </view>
      <button class="submit-btn" @click="submitReport">提交</button>
    </view>

    <!-- 周报列表 -->
    <view class="list-card">
      <view class="subtitle">我的周报</view>
      <view v-for="item in reports" :key="item.id" class="report-item" @click="viewDetail(item.id)">
        <text>{{ item.weekStartDate }} 至 {{ item.weekEndDate }} {{ getStatusText(item.status) }}</text>
        <text>{{ item.summaryText.slice(0, 50) }}...</text>
      </view>
      <view v-if="reports.length === 0" class="empty">暂无周报</view>
      <view class="load-more" v-if="hasMore" @click="loadMore">加载更多</view>
    </view>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import studentApi from '../../src/api/modules/student'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { submitWeeklyReport, getWeeklyReports } = studentApi

const weekStartDate = ref('')
const weekEndDate = ref('')
const summaryText = ref('')
const reports = ref([])
const page = ref(0)
const size = ref(10)
const hasMore = ref(true)

onMounted(async () => {
  await loadReports()
})

const loadReports = async (isRefresh = false) => {
  if (isRefresh) {
    page.value = 0
    reports.value = []
    hasMore.value = true
  }
  uni.showLoading({ title: '加载中...' })
  try {
    const res = await getWeeklyReports({ page: page.value, size: size.value })
    if (res.code === 200) {
      const newReports = res.data.content
      reports.value = [...reports.value, ...newReports]
      hasMore.value = !res.data.last
    }
  } catch (err) {
    uni.showToast({ title: err.message || '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const loadMore = () => {
  if (hasMore.value) {
    page.value++
    loadReports()
  }
}

const onStartDateChange = (e) => {
  weekStartDate.value = e.detail.value
}
const onEndDateChange = (e) => {
  weekEndDate.value = e.detail.value
}
const submitReport = async () => {
  if (!weekStartDate.value || !weekEndDate.value) {
    uni.showToast({ title: '请选择日期范围', icon: 'none' })
    return
  }
  if (!summaryText.value) {
    uni.showToast({ title: '请填写总结内容', icon: 'none' })
    return
  }
  const data = {
    weekStartDate: weekStartDate.value,
    weekEndDate: weekEndDate.value,
    summaryText: summaryText.value
  }
  uni.showLoading({ title: '提交中...' })
  try {
    const res = await submitWeeklyReport(data)
    if (res.code === 200) {
      uni.showToast({ title: '提交成功', icon: 'success' })
      weekStartDate.value = ''
      weekEndDate.value = ''
      summaryText.value = ''
      await loadReports(true)
    } else {
      uni.showToast({ title: res.message, icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: err.message || '提交失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}
const viewDetail = (id) => {
  uni.navigateTo({ url: `/pages/student/weekly-report/detail?id=${id}` })
}
const getStatusText = (status) => {
  const map = { 0: '待审核', 1: '通过', 2: '拒绝' }
  return map[status] || '未知'
}
</script>

<style scoped>
.weekly-report-container {
  padding: 30rpx;
  background: #f5f5f5;
  min-height: 100vh;
  padding-bottom: 120rpx; /* 为TabBar留出空间 */
}
.card, .list-card {
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
  margin-bottom: 30rpx;
}
.title, .subtitle {
  font-size: 36rpx;
  font-weight: bold;
  margin-bottom: 40rpx;
  text-align: center;
}
.subtitle {
  text-align: left;
  font-size: 32rpx;
}
.form-item {
  margin-bottom: 30rpx;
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
  border-bottom: 1px solid #eee;
  padding-bottom: 10rpx;
}
.textarea {
  width: 100%;
  background: #f9f9f9;
  border-radius: 10rpx;
  padding: 20rpx;
  font-size: 28rpx;
  height: 200rpx;
}
.submit-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  margin-top: 20rpx;
}
.report-item {
  padding: 20rpx;
  border-bottom: 1px solid #eee;
  background: #f9f9f9;
  margin-bottom: 10rpx;
  border-radius: 10rpx;
}
.load-more {
  text-align: center;
  color: #2c3e50;
  padding: 20rpx;
}
.empty {
  text-align: center;
  color: #999;
  padding: 40rpx;
}
</style>