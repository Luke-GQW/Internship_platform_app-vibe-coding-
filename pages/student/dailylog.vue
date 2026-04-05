<template>
  <view class="daily-log-container">
    <!-- 提交日志表单 -->
    <view class="card">
      <view class="title">提交日志</view>
      <view class="form-item">
        <text class="label">日期</text>
        <picker mode="date" @change="onDateChange" :value="logDate">
          <view class="picker">{{ logDate || '请选择日期' }}</view>
        </picker>
      </view>
      <view class="form-item">
        <text class="label">工作内容</text>
        <textarea v-model="workContent" placeholder="今天做了什么" class="textarea"></textarea>
      </view>
      <view class="form-item">
        <text class="label">技能运用</text>
        <textarea v-model="skillApply" placeholder="用了哪些技能" class="textarea"></textarea>
      </view>
      <view class="form-item">
        <text class="label">问题与解决</text>
        <textarea v-model="problemSolution" placeholder="遇到了什么问题，如何解决" class="textarea"></textarea>
      </view>
      <view class="form-item">
        <text class="label">反思总结</text>
        <textarea v-model="reflection" placeholder="今天的收获与反思" class="textarea"></textarea>
      </view>
      <view class="form-item">
        <text class="label">附件</text>
        <view class="file-upload" @click="chooseAttachment">
          <text v-if="!attachmentUrl">点击上传附件</text>
          <text v-else>已上传：{{ attachmentName }}</text>
        </view>
      </view>
      <button class="submit-btn" @click="submitLog">提交</button>
    </view>

    <!-- 日志列表 -->
    <view class="list-card">
      <view class="subtitle">我的日志</view>
      <view v-for="item in logs" :key="item.id" class="log-item" @click="viewDetail(item.id)">
        <text>{{ item.logDate }} {{ getStatusText(item.status) }}</text>
        <text>{{ item.workContent.slice(0, 50) }}...</text>
      </view>
      <view v-if="logs.length === 0" class="empty">暂无日志</view>
      <view class="load-more" v-if="hasMore" @click="loadMore">加载更多</view>
    </view>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import studentApi from '../../src/api/modules/student'
import commonApi from '../../src/api/modules/common'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { submitDailyLog, getDailyLogs } = studentApi
const { uploadFile } = commonApi

const logDate = ref('')
const workContent = ref('')
const skillApply = ref('')
const problemSolution = ref('')
const reflection = ref('')
const attachmentUrl = ref('')
const attachmentName = ref('')
const logs = ref([])
const page = ref(0)
const size = ref(10)
const hasMore = ref(true)

onMounted(async () => {
  await loadLogs()
})

const loadLogs = async (isRefresh = false) => {
  if (isRefresh) {
    page.value = 0
    logs.value = []
    hasMore.value = true
  }
  uni.showLoading({ title: '加载中...' })
  try {
    const res = await getDailyLogs({ page: page.value, size: size.value })
    if (res.code === 200) {
      const newLogs = res.data.content
      logs.value = [...logs.value, ...newLogs]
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
    loadLogs()
  }
}

const onDateChange = (e) => {
  logDate.value = e.detail.value
}
const chooseAttachment = () => {
  uni.chooseFile({
    count: 1,
    success: async (res) => {
      const tempFilePath = res.tempFiles[0].path
      uni.showLoading({ title: '上传中...' })
      try {
        const uploadRes = await uploadFile(tempFilePath, 'daily')
        if (uploadRes.code === 200) {
          attachmentUrl.value = uploadRes.data.url
          attachmentName.value = res.tempFiles[0].name
          uni.showToast({ title: '上传成功', icon: 'success' })
        } else {
          uni.showToast({ title: uploadRes.message, icon: 'none' })
        }
      } catch (err) {
        uni.showToast({ title: '上传失败', icon: 'none' })
      } finally {
        uni.hideLoading()
      }
    }
  })
}
const submitLog = async () => {
  if (!logDate.value) {
    uni.showToast({ title: '请选择日期', icon: 'none' })
    return
  }
  if (!workContent.value) {
    uni.showToast({ title: '请填写工作内容', icon: 'none' })
    return
  }
  const data = {
    logDate: logDate.value,
    workContent: workContent.value,
    skillApply: skillApply.value,
    problemSolution: problemSolution.value,
    reflection: reflection.value,
    attachment: attachmentUrl.value
  }
  uni.showLoading({ title: '提交中...' })
  try {
    const res = await submitDailyLog(data)
    if (res.code === 200) {
      uni.showToast({ title: '提交成功', icon: 'success' })
      // 清空表单
      logDate.value = ''
      workContent.value = ''
      skillApply.value = ''
      problemSolution.value = ''
      reflection.value = ''
      attachmentUrl.value = ''
      attachmentName.value = ''
      // 刷新列表
      await loadLogs(true)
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
  uni.navigateTo({ url: `/pages/student/daily-log/detail?id=${id}` })
}
const getStatusText = (status) => {
  const map = { 0: '待审核', 1: '通过', 2: '拒绝' }
  return map[status] || '未知'
}
</script>

<style scoped>
.daily-log-container {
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
  height: 150rpx;
}
.file-upload {
  background: #f9f9f9;
  padding: 20rpx;
  text-align: center;
  border: 1px dashed #ccc;
  border-radius: 10rpx;
}
.submit-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  margin-top: 20rpx;
}
.log-item {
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