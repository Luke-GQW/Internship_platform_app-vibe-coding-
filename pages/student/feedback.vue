<template>
  <view class="feedback-container">
    <view class="card">
      <view class="title">我的反馈</view>
      <view v-for="item in feedbacks" :key="item.id" class="feedback-item">
        <view class="header">
          <text class="type">{{ getTypeName(item.businessType) }}</text>
          <text class="time">{{ item.createdAt }}</text>
        </view>
        <view class="content">{{ item.comment }}</view>
        <view class="result" :class="item.result === 1 ? 'pass' : 'reject'">
          {{ item.result === 1 ? '通过' : '拒绝' }}
        </view>
      </view>
      <view v-if="feedbacks.length === 0" class="empty">暂无反馈</view>
      <view class="load-more" v-if="hasMore" @click="loadMore">加载更多</view>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import studentApi from '../../src/api/modules/student'

const { getFeedbacks } = studentApi

const feedbacks = ref([])
const page = ref(0)
const size = ref(10)
const hasMore = ref(true)

onMounted(async () => {
  await loadFeedbacks()
})

const loadFeedbacks = async (isRefresh = false) => {
  if (isRefresh) {
    page.value = 0
    feedbacks.value = []
    hasMore.value = true
  }
  uni.showLoading({ title: '加载中...' })
  try {
    const res = await getFeedbacks({ page: page.value, size: size.value })
    if (res.code === 200) {
      const newFeedbacks = res.data.content
      feedbacks.value = [...feedbacks.value, ...newFeedbacks]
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
    loadFeedbacks()
  }
}

const getTypeName = (type) => {
  const map = { 1: '实习申请', 2: '材料审核', 3: '日志反馈', 4: '周报反馈' }
  return map[type] || '其他'
}
</script>

<style scoped>
.feedback-container {
  padding: 30rpx;
  background: #f5f5f5;
  min-height: 100vh;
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
.feedback-item {
  padding: 20rpx;
  border-bottom: 1px solid #eee;
  margin-bottom: 20rpx;
}
.header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10rpx;
}
.type {
  font-size: 28rpx;
  color: #2c3e50;
  font-weight: bold;
}
.time {
  font-size: 24rpx;
  color: #999;
}
.content {
  font-size: 28rpx;
  margin-bottom: 10rpx;
}
.result {
  font-size: 26rpx;
  text-align: right;
}
.pass {
  color: #52c41a;
}
.reject {
  color: #ff4d4f;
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