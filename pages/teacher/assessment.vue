<template>
  <view class="container">
    <view class="list">
      <view v-for="student in students" :key="student.id" class="student-card" @click="showAssessment(student)">
        <view class="info">
          <text class="name">{{ student.name }}</text>
          <text class="number">{{ student.studentNumber }}</text>
        </view>
        <view class="score-area" v-if="student.score">
          <text class="score">{{ student.score }}</text>
          <text class="unit">分</text>
        </view>
        <view v-else class="score-area pending">
          <text>待评定</text>
        </view>
      </view>
      <view v-if="students.length === 0" class="empty">暂无需要评定的学生</view>
    </view>

    <uni-popup ref="popup" type="center">
      <view class="popup-content">
        <text class="popup-title">实习成绩评定</text>
        <view class="popup-body">
          <view class="student-info">
            <text>学生：{{ currentStudent.name }}</text>
            <text>学号：{{ currentStudent.studentNumber }}</text>
          </view>
          <view class="input-item">
            <text>成绩（0-100）</text>
            <input v-model="score" type="number" placeholder="请输入成绩" />
          </view>
          <view class="input-item">
            <text>评语</text>
            <textarea v-model="comment" placeholder="请输入评语" rows="4" />
          </view>
        </view>
        <view class="popup-footer">
          <button class="btn-cancel" @click="closePopup">取消</button>
          <button class="btn-submit" @click="submitAssessment">提交</button>
        </view>
      </view>
    </uni-popup>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import teacherApi from '../../src/api/modules/teacher'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getStudentsNeedAssessment, submitAssessment: submitAssessmentApi } = teacherApi

const students = ref([])
const currentStudent = ref({})
const score = ref('')
const comment = ref('')
const popup = ref(null)

const loadData = async () => {
  uni.showLoading({ title: '加载中...' })
  try {
    const res = await getStudentsNeedAssessment()
    if (res.code === 200) {
      students.value = res.data || []
    }
  } catch (err) {
    uni.showToast({ title: '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const showAssessment = (student) => {
  currentStudent.value = student
  score.value = student.score ? String(student.score) : ''
  comment.value = ''
  popup.value.open()
}

const closePopup = () => {
  popup.value.close()
}

const submitAssessment = async () => {
  if (!score.value) {
    uni.showToast({ title: '请输入成绩', icon: 'none' })
    return
  }
  const numScore = parseFloat(score.value)
  if (numScore < 0 || numScore > 100) {
    uni.showToast({ title: '成绩应在0-100之间', icon: 'none' })
    return
  }
  uni.showLoading({ title: '提交中...' })
  try {
    const res = await submitAssessmentApi({
      studentId: currentStudent.value.id,
      score: numScore,
      comment: comment.value
    })
    if (res.code === 200) {
      uni.showToast({ title: '评定成功', icon: 'success' })
      closePopup()
      loadData() // 刷新列表
    } else {
      uni.showToast({ title: res.message || '提交失败', icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: '网络错误', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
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
.list {
  background: #fff;
  border-radius: 20rpx;
  overflow: hidden;
}
.student-card {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 30rpx;
  border-bottom: 1px solid #f0f0f0;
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
  margin-top: 10rpx;
  display: block;
}
.score-area {
  font-size: 32rpx;
  color: #2c3e50;
}
.score-area.pending {
  color: #ff4d4f;
  font-size: 28rpx;
}
.unit {
  font-size: 24rpx;
}
.empty {
  text-align: center;
  padding: 100rpx;
  color: #999;
  font-size: 28rpx;
}
.popup-content {
  background: #fff;
  width: 600rpx;
  border-radius: 20rpx;
  overflow: hidden;
}
.popup-title {
  display: block;
  text-align: center;
  font-size: 36rpx;
  font-weight: bold;
  padding: 30rpx;
  border-bottom: 1px solid #eee;
}
.popup-body {
  padding: 30rpx;
}
.student-info {
  margin-bottom: 30rpx;
  font-size: 28rpx;
  color: #666;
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
.popup-footer {
  display: flex;
  border-top: 1px solid #eee;
}
.btn-cancel, .btn-submit {
  flex: 1;
  text-align: center;
  padding: 30rpx;
  font-size: 32rpx;
  background: #fff;
}
.btn-cancel {
  color: #999;
}
.btn-submit {
  color: #2c3e50;
  border-left: 1px solid #eee;
}
</style>