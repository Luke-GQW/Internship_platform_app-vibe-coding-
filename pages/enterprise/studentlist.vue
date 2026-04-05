<template>
  <view class="container">
    <view class="list">
      <view v-for="student in students" :key="student.id" class="student-card" @click="goEvaluation(student)">
        <image :src="student.avatar || '/static/images/default-avatar.png'" class="avatar"></image>
        <view class="info">
          <text class="name">{{ student.name }}</text>
          <text class="number">{{ student.studentNumber }}</text>
          <text class="status" :class="getStatusClass(student.internshipStatus)">
            {{ getStatusText(student.internshipStatus) }}
          </text>
        </view>
        <view class="action">
          <text class="evaluate">评价</text>
        </view>
      </view>
      <view v-if="students.length === 0" class="empty">暂无实习学生</view>
    </view>

    <uni-load-more :status="loadingStatus" />
  <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import enterpriseApi from '../../src/api/modules/enterprise'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getMyStudents } = enterpriseApi

const students = ref([])
const loadingStatus = ref('more')
const page = ref(0)
const size = 20
const hasMore = ref(true)

const loadData = async (reset = true) => {
  if (reset) {
    page.value = 0
    students.value = []
    hasMore.value = true
  }
  if (!hasMore.value) return
  loadingStatus.value = 'loading'
  try {
    const res = await getMyStudents({ page: page.value, size })
    if (res.code === 200) {
      const { content, totalPages } = res.data
      students.value = [...students.value, ...content]
      hasMore.value = page.value + 1 < totalPages
      loadingStatus.value = hasMore.value ? 'more' : 'noMore'
      page.value++
    } else {
      uni.showToast({ title: res.message, icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: '加载失败', icon: 'none' })
  } finally {
    loadingStatus.value = 'more'
  }
}

const goEvaluation = (student) => {
  uni.navigateTo({ url: `/pages/enterprise/evaluation?studentId=${student.id}` })
}

const getStatusClass = (status) => {
  const map = {
    0: 'pending',
    1: 'active',
    2: 'ended'
  }
  return map[status] || ''
}
const getStatusText = (status) => {
  const map = {
    0: '待审核',
    1: '实习中',
    2: '已结束'
  }
  return map[status] || '未知'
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
}
.list {
  background: #fff;
  border-radius: 20rpx;
  overflow: hidden;
}
.student-card {
  display: flex;
  align-items: center;
  padding: 30rpx;
  border-bottom: 1px solid #f0f0f0;
}
.avatar {
  width: 80rpx;
  height: 80rpx;
  border-radius: 50%;
  margin-right: 20rpx;
}
.info {
  flex: 1;
}
.name {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
  display: block;
}
.number {
  font-size: 26rpx;
  color: #999;
  display: block;
  margin-top: 6rpx;
}
.status {
  font-size: 24rpx;
  padding: 4rpx 12rpx;
  border-radius: 30rpx;
  display: inline-block;
  margin-top: 10rpx;
}
.status.pending { background: #ffe6e6; color: #ff4d4f; }
.status.active { background: #e6f7e6; color: #52c41a; }
.status.ended { background: #f0f0f0; color: #666; }
.action {
  margin-left: 20rpx;
}
.evaluate {
  background: #2c3e50;
  color: #fff;
  padding: 10rpx 30rpx;
  border-radius: 30rpx;
  font-size: 28rpx;
}
.empty {
  text-align: center;
  padding: 100rpx;
  color: #999;
  font-size: 28rpx;
}
</style>