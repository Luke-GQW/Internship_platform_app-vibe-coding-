<template>
  <view class="container">
    <view class="header">
      <button class="add-btn" @click="showAddModal">发布岗位</button>
    </view>

    <view class="list">
      <view v-for="job in jobs" :key="job.id" class="job-card">
        <view class="header">
          <text class="title">{{ job.title }}</text>
          <text :class="['status', getStatusClass(job.status)]">{{ getStatusText(job.status) }}</text>
        </view>
        <view class="info">
          <text>地点：{{ job.location }}</text>
          <text>薪资：{{ job.salary }}</text>
          <text>人数：{{ job.headcount }}人</text>
          <text>截止：{{ job.deadline }}</text>
        </view>
        <view class="footer" v-if="job.status !== 2">
          <button class="btn-edit" @click="showEditModal(job)">编辑</button>
          <button class="btn-delete" @click="handleDeleteJob(job)">下架</button>
        </view>
      </view>
      <view v-if="jobs.length === 0" class="empty">暂无岗位</view>
    </view>

    <uni-load-more :status="loadingStatus" />

    <!-- 发布/编辑弹窗 -->
    <uni-popup ref="popup" type="center">
      <view class="popup-content">
        <text class="popup-title">{{ modalTitle }}</text>
        <view class="popup-body">
          <view class="input-item">
            <text>岗位名称</text>
            <input v-model="form.title" placeholder="请输入岗位名称" />
          </view>
          <view class="input-item">
            <text>岗位描述</text>
            <textarea v-model="form.description" placeholder="请输入岗位描述" rows="3" />
          </view>
          <view class="input-item">
            <text>岗位要求</text>
            <textarea v-model="form.requirement" placeholder="请输入岗位要求" rows="3" />
          </view>
          <view class="input-item">
            <text>专业要求</text>
            <input v-model="form.majorRequirement" placeholder="请输入专业要求" />
          </view>
          <view class="input-item">
            <text>工作地点</text>
            <input v-model="form.location" placeholder="请输入工作地点" />
          </view>
          <view class="input-item">
            <text>招聘人数</text>
            <input v-model="form.headcount" type="number" placeholder="请输入人数" />
          </view>
          <view class="input-item">
            <text>薪资待遇</text>
            <input v-model="form.salary" placeholder="例如 3000-5000元/月" />
          </view>
          <view class="input-item">
            <text>截止日期</text>
            <picker mode="date" @change="onDeadlineChange" :value="form.deadline">
              <view class="picker">{{ form.deadline || '请选择' }}</view>
            </picker>
          </view>
        </view>
        <view class="popup-footer">
          <button class="btn-cancel" @click="closePopup">取消</button>
          <button class="btn-submit" @click="submitJob">提交</button>
        </view>
      </view>
    </uni-popup>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import enterpriseApi from '../../src/api/modules/enterprise'
import { formatDate } from '../../src/utils/date'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getJobs, publishJob, updateJob, deleteJob } = enterpriseApi

const jobs = ref([])
const loadingStatus = ref('more')
const page = ref(0)
const size = 20
const hasMore = ref(true)
const popup = ref(null)
const modalTitle = ref('发布岗位')
const isEdit = ref(false)
const currentJobId = ref(null)
const form = ref({
  title: '',
  description: '',
  requirement: '',
  majorRequirement: '',
  location: '',
  headcount: '',
  salary: '',
  deadline: ''
})

const loadData = async (reset = true) => {
  if (reset) {
    page.value = 0
    jobs.value = []
    hasMore.value = true
  }
  if (!hasMore.value) return
  loadingStatus.value = 'loading'
  try {
    const res = await getJobs({ page: page.value, size })
    if (res.code === 200) {
      const { content, totalPages } = res.data
      jobs.value = [...jobs.value, ...content]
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

const showAddModal = () => {
  isEdit.value = false
  modalTitle.value = '发布岗位'
  form.value = {
    title: '',
    description: '',
    requirement: '',
    majorRequirement: '',
    location: '',
    headcount: '',
    salary: '',
    deadline: ''
  }
  popup.value.open()
}

const showEditModal = (job) => {
  isEdit.value = true
  modalTitle.value = '编辑岗位'
  currentJobId.value = job.id
  form.value = { ...job }
  popup.value.open()
}

const closePopup = () => {
  popup.value.close()
}

const onDeadlineChange = (e) => {
  form.value.deadline = e.detail.value
}

const submitJob = async () => {
  if (!form.value.title || !form.value.location || !form.value.headcount) {
    uni.showToast({ title: '请填写必填项', icon: 'none' })
    return
  }
  uni.showLoading({ title: '提交中...' })
  try {
    let res
    if (isEdit.value) {
      res = await updateJob(currentJobId.value, form.value)
    } else {
      res = await publishJob(form.value)
    }
    if (res.code === 200) {
      uni.showToast({ title: isEdit.value ? '修改成功' : '发布成功', icon: 'success' })
      closePopup()
      loadData(true)
    } else {
      uni.showToast({ title: res.message || '操作失败', icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: '网络错误', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const handleDeleteJob = (job) => {
  uni.showModal({
    title: '确认下架',
    content: `确定下架岗位“${job.title}”吗？`,
    success: async (res) => {
      if (res.confirm) {
        uni.showLoading({ title: '处理中...' })
        try {
          const deleteRes = await deleteJob(job.id)
          if (deleteRes.code === 200) {
            uni.showToast({ title: '下架成功', icon: 'success' })
            loadData(true)
          } else {
            uni.showToast({ title: deleteRes.message || '操作失败', icon: 'none' })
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
    0: '待审核',
    1: '已发布',
    2: '已下架'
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
.header {
  margin-bottom: 20rpx;
}
.add-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  font-size: 28rpx;
  width: 200rpx;
  height: 70rpx;
  line-height: 70rpx;
}
.list {
  background: #fff;
  border-radius: 20rpx;
  overflow: hidden;
}
.job-card {
  padding: 30rpx;
  border-bottom: 1px solid #f0f0f0;
}
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20rpx;
}
.title {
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
  display: inline-block;
  margin-right: 30rpx;
  margin-bottom: 10rpx;
}
.footer {
  display: flex;
  justify-content: flex-end;
}
.btn-edit, .btn-delete {
  width: 120rpx;
  height: 60rpx;
  line-height: 60rpx;
  text-align: center;
  font-size: 28rpx;
  border-radius: 30rpx;
  margin-left: 20rpx;
  padding: 0;
}
.btn-edit {
  background: #fff;
  color: #2c3e50;
  border: 1px solid #2c3e50;
}
.btn-delete {
  background: #fff;
  color: #ff4d4f;
  border: 1px solid #ff4d4f;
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
  max-height: 80vh;
  overflow-y: auto;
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
.picker {
  border: 1px solid #ddd;
  border-radius: 10rpx;
  padding: 20rpx;
  font-size: 28rpx;
  color: #333;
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