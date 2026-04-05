<template>
  <view class="score-container">
    <view class="card">
      <view class="title">实习成绩</view>
      <view class="score-item">
        <text class="label">最终成绩：</text>
        <text class="value">{{ finalScore || '暂无' }}</text>
      </view>
    </view>

    <view class="card">
      <view class="title">企业评价</view>
      <view v-if="enterpriseScore !== null" class="score-item">
        <text class="label">企业评分：</text>
        <text class="value">{{ enterpriseScore }}</text>
      </view>
      <view v-if="enterpriseComment" class="comment-item">
        <text class="label">评语：</text>
        <text class="value">{{ enterpriseComment }}</text>
      </view>
      <view v-else class="empty">暂无企业评价</view>
    </view>

    <view class="card">
      <view class="title">教师评价</view>
      <view v-if="teacherScore !== null" class="score-item">
        <text class="label">教师评分：</text>
        <text class="value">{{ teacherScore }}</text>
      </view>
      <view v-if="teacherComment" class="comment-item">
        <text class="label">评语：</text>
        <text class="value">{{ teacherComment }}</text>
      </view>
      <view v-else class="empty">暂无教师评价</view>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import studentApi from '../../src/api/modules/student'

const { getFinalScore, getAssessments } = studentApi

const finalScore = ref(null)
const enterpriseScore = ref(null)
const enterpriseComment = ref('')
const teacherScore = ref(null)
const teacherComment = ref('')

onMounted(async () => {
  await loadData()
})

const loadData = async () => {
  uni.showLoading({ title: '加载中...' })
  try {
    const [finalRes, assessRes] = await Promise.all([
      getFinalScore(),
      getAssessments()
    ])
    if (finalRes.code === 200) {
      finalScore.value = finalRes.data.finalScore
    }
    if (assessRes.code === 200) {
      enterpriseScore.value = assessRes.data.enterpriseScore
      enterpriseComment.value = assessRes.data.enterpriseComment
      teacherScore.value = assessRes.data.teacherScore
      teacherComment.value = assessRes.data.teacherComment
    }
  } catch (err) {
    uni.showToast({ title: err.message || '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}
</script>

<style scoped>
.score-container {
  padding: 30rpx;
  background: #f5f5f5;
  min-height: 100vh;
}
.card {
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
  margin-bottom: 30rpx;
}
.title {
  font-size: 36rpx;
  font-weight: bold;
  margin-bottom: 40rpx;
  text-align: center;
}
.score-item {
  font-size: 32rpx;
  margin-bottom: 20rpx;
}
.label {
  color: #666;
}
.value {
  font-weight: bold;
  color: #2c3e50;
}
.comment-item {
  margin-top: 20rpx;
}
.empty {
  text-align: center;
  color: #999;
  padding: 40rpx;
}
</style>