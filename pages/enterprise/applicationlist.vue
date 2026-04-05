<template>
  <view class="container">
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

    <view class="list">
      <view v-for="app in applications" :key="app.id" class="app-card">
        <view class="header">
          <text class="student-name">{{ app.studentName }}</text>
          <text :class="['status', getStatusClass(app.status)]">{{ getStatusText(app.status) }}</text>
        </view>
        <view class="info">
          <text>岗位：{{ app.jobTitle }}</text>
          <text>学号：{{ app.studentNumber }}</text>
          <text>申请时间：{{ formatDate(app.appliedAt) }}</text>
        </view>
        <view class="footer" v-if="app.status === 0">
          <button class="btn-reject" @click="processApplication(app, 2)">拒绝</button>
          <button class="btn-pass" @click="processApplication(app, 1)">通过</button>
        </view>
      </view>
      <view v-if="applications.length === 0" class="empty">暂无申请</view>
    </view>

    <uni-load-more :status="loadingStatus" />
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue'
import enterpriseApi from '../../src/api/modules/enterprise'
import { formatDate } from '../../src/utils/date'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getApplications, handleApplication } = enterpriseApi

const activeTab = ref(0) // 0:全部,1:待处理,2:已通过,3:已拒绝
const applications = ref([])
const loadingStatus = ref('more')
const page = ref(0)
const size = 20
const hasMore = ref(true)

const tabs = [
  { label: '全部', value: 0 },
  { label: '待处理', value: 1 },
  { label: '已通过', value: 2 },
  { label: '已拒绝', value: 3 }
]

const loadData = async (reset = true) => {
  if (reset) {
    page.value = 0
    applications.value = []
    hasMore.value = true
  }
  if (!hasMore.value) return
  loadingStatus.value = 'loading'
  try {
    const status = activeTab.value === 0 ? undefined : activeTab.value - 1
    const res = await getApplications({ status, page: page.value, size })
    if (res.code === 200) {
      const { content, totalPages } = res.data
      applications.value = [...applications.value, ...content]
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

const processApplication = async (app, result) => {
  const title = result === 1 ? '通过' : '拒绝'
  uni.showModal({
    title: '确认处理',
    content: `确定${title}该申请吗？${result === 2 ? '请输入拒绝原因：' : ''}`,
    editable: result === 2,
    placeholderText: '请输入拒绝原因',
    success: async (res) => {
      if (res.confirm) {
        const feedback = result === 2 ? res.content : ''
        uni.showLoading({ title: '处理中...' })
        try {
          const handleRes = await handleApplication(app.id, { result, feedback })
          if (handleRes.code === 200) {
            uni.showToast({ title: `${title}成功`, icon: 'success' })
            loadData(true)
          } else {
            uni.showToast({ title: handleRes.message || '操作失败', icon: 'none' })
          }
        } catch (err) {
          uni.showToast({ title: '网络错误', icon: 'none' })
        } finally {
          uni.hideLoading()
        }
      }
    }
  })
}

const getStatusClass = (status) => {
  const map = {
    0: 'pending',
    1: 'pass',
    2: 'reject'
  }
  return map[status] || ''
}
const getStatusText = (status) => {
  const map = {
    0: '待处理',
    1: '已通过',
    2: '已拒绝'
  }
  return map[status] || '未知'
}

watch(activeTab, () => {
  loadData(true)
})
onMounted(() => {
  loadData(true)
})
</script>

<style scoped>
.container {
  background: #f5f5f5;
  min-height: 100vh;
  padding: 20rpx;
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
}
.app-card {
  padding: 30rpx;
  border-bottom: 1px solid #f0f0f0;
}
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20rpx;
}
.student-name {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
}
.status {
  font-size: 24rpx;
  padding: 4rpx 12rpx;
  border-radius: 30rpx;
}
.status.pending { background: #ffe6e6; color: #ff4d4f; }
.status.pass { background: #e6f7e6; color: #52c41a; }
.status.reject { background: #f0f0f0; color: #666; }
.info {
  font-size: 28rpx;
  color: #666;
  margin-bottom: 20rpx;
}
.info text {
  display: block;
  margin-bottom: 10rpx;
}
.footer {
  display: flex;
  justify-content: flex-end;
}
.btn-reject, .btn-pass {
  width: 120rpx;
  height: 60rpx;
  line-height: 60rpx;
  text-align: center;
  font-size: 28rpx;
  border-radius: 30rpx;
  margin-left: 20rpx;
  padding: 0;
}
.btn-reject {
  background: #fff;
  color: #ff4d4f;
  border: 1px solid #ff4d4f;
}
.btn-pass {
  background: #2c3e50;
  color: #fff;
}
.empty {
  text-align: center;
  padding: 100rpx;
  color: #999;
  font-size: 28rpx;
}
</style>