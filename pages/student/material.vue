<template>
  <view class="material-container">
    <view class="card">
      <view class="title">实习材料提交</view>
      <view class="form-item">
        <text class="label">材料类型</text>
        <picker @change="onTypeChange" :value="typeIndex" :range="types" range-key="name">
          <view class="picker">{{ selectedTypeName || '请选择类型' }}</view>
        </picker>
      </view>
      <view class="form-item">
        <text class="label">截止日期</text>
        <picker mode="date" @change="onDeadlineChange" :value="deadline">
          <view class="picker">{{ deadline || '请选择截止日期' }}</view>
        </picker>
      </view>
      <view class="form-item">
        <text class="label">文件</text>
        <view class="file-upload" @click="chooseFile">
          <text v-if="!fileUrl">点击上传文件</text>
          <text v-else>已选择：{{ fileName }}</text>
        </view>
      </view>
      <view class="form-item">
        <text class="label">文本内容（可选）</text>
        <textarea v-model="contentText" placeholder="可填写补充说明" class="textarea"></textarea>
      </view>
      <button class="submit-btn" @click="submitMaterial">提交</button>
    </view>

    <!-- 已提交材料列表 -->
    <view class="history-card">
      <view class="subtitle">已提交材料</view>
      <view v-for="item in materials" :key="item.id" class="history-item">
        <text>类型：{{ getTypeName(item.type) }} | 版本：v{{ item.version }}</text>
        <text>状态：{{ getStatusText(item.status) }}</text>
        <text v-if="item.rejectReason" class="reject-reason">拒绝原因：{{ item.rejectReason }}</text>
      </view>
      <view v-if="materials.length === 0" class="empty">暂无材料</view>
    </view>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import studentApi from '../../src/api/modules/student'
import commonApi from '../../src/api/modules/common'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { submitMaterial: submitMaterialApi, getMaterialList } = studentApi
const { uploadFile } = commonApi

const types = ref([
  { id: 1, name: '致家长的一封信' },
  { id: 2, name: '实习联系登记表' },
  { id: 3, name: '实习内容登记表' },
  { id: 4, name: '实习鉴定表' },
  { id: 5, name: '实习生评价表' }
])
const typeIndex = ref(-1)
const selectedTypeName = ref('')
const deadline = ref('')
const fileUrl = ref('')
const fileName = ref('')
const contentText = ref('')
const materials = ref([])

onMounted(async () => {
  await loadMaterials()
})

const loadMaterials = async () => {
  const res = await getMaterialList()
  if (res.code === 200) {
    materials.value = res.data
  }
}

const onTypeChange = (e) => {
  const idx = e.detail.value
  typeIndex.value = idx
  selectedTypeName.value = types.value[idx].name
}
const onDeadlineChange = (e) => {
  deadline.value = e.detail.value
}
const chooseFile = () => {
  uni.chooseFile({
    count: 1,
    success: async (res) => {
      const tempFilePath = res.tempFiles[0].path
      uni.showLoading({ title: '上传中...' })
      try {
        const uploadRes = await uploadFile(tempFilePath, 'material')
        if (uploadRes.code === 200) {
          fileUrl.value = uploadRes.data.url
          fileName.value = res.tempFiles[0].name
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
const submitMaterial = async () => {
  if (typeIndex.value === -1) {
    uni.showToast({ title: '请选择材料类型', icon: 'none' })
    return
  }
  if (!deadline.value) {
    uni.showToast({ title: '请选择截止日期', icon: 'none' })
    return
  }
  const data = {
    type: types.value[typeIndex.value].id,
    deadline: deadline.value,
    fileUrl: fileUrl.value,
    contentText: contentText.value
  }
  uni.showLoading({ title: '提交中...' })
  try {
    const res = await submitMaterialApi(data)
    if (res.code === 200) {
      uni.showToast({ title: '提交成功', icon: 'success' })
      // 刷新列表
      await loadMaterials()
      // 清空表单
      typeIndex.value = -1
      selectedTypeName.value = ''
      deadline.value = ''
      fileUrl.value = ''
      fileName.value = ''
      contentText.value = ''
    } else {
      uni.showToast({ title: res.message, icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: err.message || '提交失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}
const getTypeName = (type) => {
  const found = types.value.find(t => t.id === type)
  return found ? found.name : '未知'
}
const getStatusText = (status) => {
  const map = { 0: '待审核', 1: '已通过', 2: '已拒绝' }
  return map[status] || '未知'
}
</script>

<style scoped>
.material-container {
  padding: 30rpx;
  background: #f5f5f5;
  min-height: 100vh;
  padding-bottom: 120rpx; /* 为TabBar留出空间 */
}
.card, .history-card {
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
  font-size: 32rpx;
  text-align: left;
}
.form-item {
  margin-bottom: 30rpx;
  border-bottom: 1px solid #eee;
  padding-bottom: 20rpx;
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
}
.file-upload {
  background: #f9f9f9;
  padding: 20rpx;
  text-align: center;
  border: 1px dashed #ccc;
  border-radius: 10rpx;
  color: #2c3e50;
}
.textarea {
  width: 100%;
  height: 200rpx;
  background: #f9f9f9;
  border-radius: 10rpx;
  padding: 20rpx;
  font-size: 28rpx;
}
.submit-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  margin-top: 20rpx;
}
.history-item {
  margin-bottom: 20rpx;
  padding: 20rpx;
  background: #f9f9f9;
  border-radius: 10rpx;
}
.reject-reason {
  color: #ff4d4f;
  margin-top: 10rpx;
}
.empty {
  text-align: center;
  color: #999;
  padding: 40rpx;
}
</style>