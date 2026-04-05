<template>
  <view class="feedback-item" :class="typeClass">
    <view class="feedback-header">
      <text class="feedback-title">{{ title }}</text>
      <text class="feedback-time">{{ formatDate(createdAt) }}</text>
    </view>
    <view class="feedback-content">
      <text>{{ content }}</text>
    </view>
    <view v-if="score !== undefined && score !== null" class="feedback-score">
      <text class="score-label">评分：</text>
      <text class="score-value">{{ score }}</text>
      <text class="score-unit">分</text>
    </view>
  </view>
</template>

<script setup>
import { computed } from 'vue'
import { formatDate } from '@/utils/date'

const props = defineProps({
  // 反馈类型：teacher, mentor, system
  type: {
    type: String,
    default: 'teacher'
  },
  // 标题
  title: {
    type: String,
    default: '反馈'
  },
  // 内容
  content: {
    type: String,
    required: true
  },
  // 评分（可选）
  score: {
    type: Number,
    default: null
  },
  // 创建时间
  createdAt: {
    type: String,
    default: ''
  }
})

const typeClass = computed(() => {
  return `feedback-${props.type}`
})
</script>

<style scoped>
.feedback-item {
  background: #fff;
  border-radius: 16rpx;
  padding: 30rpx;
  margin-bottom: 20rpx;
  box-shadow: 0 2rpx 8rpx rgba(0,0,0,0.05);
  border-left: 8rpx solid #2c3e50;
}
.feedback-teacher {
  border-left-color: #2c3e50;
}
.feedback-mentor {
  border-left-color: #ff9800;
}
.feedback-system {
  border-left-color: #52c41a;
}
.feedback-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20rpx;
}
.feedback-title {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
}
.feedback-time {
  font-size: 24rpx;
  color: #999;
}
.feedback-content {
  font-size: 28rpx;
  color: #666;
  line-height: 1.5;
  margin-bottom: 20rpx;
}
.feedback-score {
  border-top: 1px solid #f0f0f0;
  padding-top: 20rpx;
  display: flex;
  align-items: center;
}
.score-label {
  font-size: 26rpx;
  color: #666;
}
.score-value {
  font-size: 32rpx;
  font-weight: bold;
  color: #ff9800;
  margin-left: 10rpx;
}
.score-unit {
  font-size: 24rpx;
  color: #999;
  margin-left: 5rpx;
}
</style>