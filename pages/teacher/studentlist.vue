<template>
  <view class="container">
    <view class="search-bar">
      <input v-model="keyword" placeholder="学号/姓名" @confirm="search" />
      <button @click="search">搜索</button>
    </view>

    <view class="list">
      <view v-for="student in students" :key="student.id" class="student-item" @click="goDetail(student)">
        <image :src="student.avatar || '/static/images/default-avatar.png'" class="avatar"></image>
        <view class="info">
          <text class="name">{{ student.name }}</text>
          <text class="number">{{ student.studentNumber }}</text>
        </view>
        <view class="status">
          <text :class="['tag', getInternshipStatusClass(student.internshipStatus)]">
            {{ getInternshipStatusText(student.internshipStatus) }}
          </text>
          <text :class="['role-tag', getRoleTypeClass(student.roleType)]">
            {{ getRoleTypeText(student.roleType) }}
          </text>
        </view>
      </view>
      <view v-if="students.length === 0" class="empty">暂无学生</view>
    </view>

    <uni-load-more :status="loadingStatus" />
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import teacherApi from '../../src/api/modules/teacher'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getMyStudents } = teacherApi

const keyword = ref('')
const students = ref([])
const loadingStatus = ref('more')

const loadData = async () => {
  loadingStatus.value = 'loading'
  try {
    const res = await getMyStudents({ keyword: keyword.value })
    if (res.code === 200) {
      students.value = res.data || []
      loadingStatus.value = students.value.length ? 'more' : 'noMore'
    } else {
      uni.showToast({ title: res.message, icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: '加载失败', icon: 'none' })
  } finally {
    loadingStatus.value = 'more'
  }
}

const search = () => {
  loadData()
}

const goDetail = (student) => {
  uni.navigateTo({ url: `/pages/teacher/student-detail/index?id=${student.id}` })
}

const getInternshipStatusClass = (status) => {
  const map = {
    0: 'pending',
    1: 'active',
    2: 'ended'
  }
  return map[status] || ''
}
const getInternshipStatusText = (status) => {
  const map = {
    0: '待审核',
    1: '实习中',
    2: '已结束'
  }
  return map[status] || '未知'
}

const getRoleTypeClass = (roleType) => {
  const map = {
    1: 'guide',
    2: 'review'
  }
  return map[roleType] || ''
}

const getRoleTypeText = (roleType) => {
  const map = {
    1: '指导教师',
    2: '审核教师'
  }
  return map[roleType] || ''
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
.search-bar {
  display: flex;
  align-items: center;
  background: #fff;
  border-radius: 20rpx;
  padding: 10rpx 20rpx;
  margin-bottom: 20rpx;
}
.search-bar input {
  flex: 1;
  height: 70rpx;
  font-size: 28rpx;
}
.search-bar button {
  width: 120rpx;
  height: 60rpx;
  line-height: 60rpx;
  font-size: 28rpx;
  background: #2c3e50;
  color: #fff;
  border-radius: 30rpx;
  margin: 0;
  padding: 0;
}
.list {
  background: #fff;
  border-radius: 20rpx;
  overflow: hidden;
}
.student-item {
  display: flex;
  align-items: center;
  padding: 20rpx;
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
}
.status {
  margin-left: 20rpx;
}
.tag {
  font-size: 24rpx;
  padding: 6rpx 16rpx;
  border-radius: 30rpx;
}
.tag.pending { background: #ffe6e6; color: #ff4d4f; }
.tag.active { background: #e6f7e6; color: #52c41a; }
.tag.ended { background: #f0f0f0; color: #666; }
.role-tag {
  font-size: 22rpx;
  padding: 4rpx 12rpx;
  border-radius: 30rpx;
  margin-top: 8rpx;
  display: block;
}
.role-tag.guide { background: #e6f7ff; color: #1890ff; }
.role-tag.review { background: #f6ffed; color: #52c41a; }
.empty {
  text-align: center;
  padding: 100rpx;
  color: #999;
  font-size: 28rpx;
}
</style>