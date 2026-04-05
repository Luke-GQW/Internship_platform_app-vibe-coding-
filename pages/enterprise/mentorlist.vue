<template>
  <view class="container">
    <view class="header">
      <button class="add-btn" @click="showAddModal">添加导师</button>
    </view>

    <view class="list">
      <view v-for="mentor in mentors" :key="mentor.id" class="mentor-card">
        <view class="info">
          <text class="name">{{ mentor.name }}</text>
          <text class="username">账号：{{ mentor.username }}</text>
          <text class="title">职务：{{ mentor.title || '无' }}</text>
          <text class="phone">电话：{{ mentor.contactPhone }}</text>
        </view>
        <view class="actions">
          <button class="btn-edit" @click="showEditModal(mentor)">编辑</button>
          <button class="btn-delete" @click="deleteMentor(mentor)">删除</button>
        </view>
      </view>
      <view v-if="mentors.length === 0" class="empty">暂无导师</view>
    </view>

    <uni-load-more :status="loadingStatus" />

    <!-- 添加/编辑导师弹窗 -->
    <uni-popup ref="popup" type="center">
      <view class="popup-content">
        <text class="popup-title">{{ modalTitle }}</text>
        <view class="popup-body">
          <view class="input-item">
            <text>账号</text>
            <input v-model="form.username" placeholder="请输入账号" :disabled="isEdit" />
          </view>
          <view class="input-item" v-if="!isEdit">
            <text>密码</text>
            <input v-model="form.password" type="password" placeholder="请输入密码" />
          </view>
          <view class="input-item" v-if="isEdit">
            <text>新密码</text>
            <input v-model="form.password" type="password" placeholder="不修改请留空" />
          </view>
          <view class="input-item">
            <text>姓名</text>
            <input v-model="form.name" placeholder="请输入姓名" />
          </view>
          <view class="input-item">
            <text>职务</text>
            <input v-model="form.title" placeholder="请输入职务" />
          </view>
          <view class="input-item">
            <text>联系电话</text>
            <input v-model="form.contactPhone" placeholder="请输入电话" />
          </view>
          <view class="input-item">
            <text>联系邮箱</text>
            <input v-model="form.contactEmail" placeholder="请输入邮箱" />
          </view>
          <view class="input-item">
            <text>工作成就</text>
            <textarea v-model="form.achievements" placeholder="请输入工作成就" rows="3" />
          </view>
        </view>
        <view class="popup-footer">
          <button class="btn-cancel" @click="closePopup">取消</button>
          <button class="btn-submit" @click="submitMentor">提交</button>
        </view>
      </view>
    </uni-popup>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import enterpriseApi from '../../src/api/modules/enterprise'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getMentors, addMentor, updateMentor, deleteMentor } = enterpriseApi

const mentors = ref([])
const loadingStatus = ref('more')
const page = ref(0)
const size = 20
const hasMore = ref(true)
const popup = ref(null)
const modalTitle = ref('添加导师')
const isEdit = ref(false)
const currentMentorId = ref(null)
const form = ref({
  username: '',
  password: '',
  name: '',
  title: '',
  contactPhone: '',
  contactEmail: '',
  achievements: ''
})

const loadData = async (reset = true) => {
  if (reset) {
    page.value = 0
    mentors.value = []
    hasMore.value = true
  }
  if (!hasMore.value) return
  loadingStatus.value = 'loading'
  try {
    const res = await getMentors({ page: page.value, size })
    if (res.code === 200) {
      const { content, totalPages } = res.data
      mentors.value = [...mentors.value, ...content]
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
  modalTitle.value = '添加导师'
  form.value = {
    username: '',
    password: '',
    name: '',
    title: '',
    contactPhone: '',
    contactEmail: '',
    achievements: ''
  }
  popup.value.open()
}

const showEditModal = (mentor) => {
  isEdit.value = true
  modalTitle.value = '编辑导师'
  currentMentorId.value = mentor.id
  form.value = { ...mentor, password: '' } // 清空密码
  popup.value.open()
}

const closePopup = () => {
  popup.value.close()
}

const submitMentor = async () => {
  if (!isEdit.value && (!form.value.username || !form.value.password || !form.value.name)) {
    uni.showToast({ title: '请填写必填项', icon: 'none' })
    return
  }
  if (isEdit.value && !form.value.name) {
    uni.showToast({ title: '姓名不能为空', icon: 'none' })
    return
  }
  uni.showLoading({ title: '提交中...' })
  try {
    let res
    if (isEdit.value) {
      res = await updateMentor(currentMentorId.value, form.value)
    } else {
      res = await addMentor(form.value)
    }
    if (res.code === 200) {
      uni.showToast({ title: isEdit.value ? '修改成功' : '添加成功', icon: 'success' })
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

const deleteMentor = (mentor) => {
  uni.showModal({
    title: '确认删除',
    content: `确定删除导师“${mentor.name}”吗？`,
    success: async (res) => {
      if (res.confirm) {
        uni.showLoading({ title: '删除中...' })
        try {
          const deleteRes = await deleteMentor(mentor.id)
          if (deleteRes.code === 200) {
            uni.showToast({ title: '删除成功', icon: 'success' })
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
.mentor-card {
  padding: 30rpx;
  border-bottom: 1px solid #f0f0f0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.info {
  flex: 1;
}
.name {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
  display: block;
  margin-bottom: 10rpx;
}
.username, .title, .phone {
  font-size: 26rpx;
  color: #666;
  display: block;
  margin-bottom: 6rpx;
}
.actions {
  display: flex;
  flex-direction: column;
}
.btn-edit, .btn-delete {
  width: 120rpx;
  height: 60rpx;
  line-height: 60rpx;
  text-align: center;
  font-size: 28rpx;
  border-radius: 30rpx;
  margin-bottom: 10rpx;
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