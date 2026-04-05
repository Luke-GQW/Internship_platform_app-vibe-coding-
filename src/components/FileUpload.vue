<template>
  <view class="file-upload">
    <view class="upload-area" @click="chooseFile" v-if="!fileUrl">
      <view class="upload-icon">+</view>
      <text class="upload-text">{{ placeholder }}</text>
    </view>
    <view v-else class="file-preview">
      <image v-if="isImage" :src="fileUrl" mode="aspectFill" class="preview-image"></image>
      <view v-else class="file-info">
        <text class="file-name">{{ fileName }}</text>
        <text class="file-size">{{ fileSize }}</text>
      </view>
      <view class="delete-btn" @click="deleteFile">×</view>
    </view>
    <view v-if="uploading" class="upload-progress">
      <view class="progress-bar" :style="{ width: progress + '%' }"></view>
      <text class="progress-text">{{ progress }}%</text>
    </view>
  </view>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useNotificationStore } from '@/store'

const props = defineProps({
  // 上传地址（如果使用默认上传逻辑）
  action: {
    type: String,
    default: ''
  },
  // 初始文件URL
  value: {
    type: String,
    default: ''
  },
  // 占位文本
  placeholder: {
    type: String,
    default: '点击上传文件'
  },
  // 接受的文件类型（如 'image/*', 'application/pdf'）
  accept: {
    type: String,
    default: '*'
  },
  // 最大文件大小（MB）
  maxSize: {
    type: Number,
    default: 10
  }
})

const emit = defineEmits(['update:value', 'success', 'error'])

const fileUrl = ref(props.value)
const uploading = ref(false)
const progress = ref(0)
const fileName = ref('')
const fileSize = ref('')
const notification = useNotificationStore()

const isImage = computed(() => {
  return fileUrl.value && /\.(jpg|jpeg|png|gif|webp)$/i.test(fileUrl.value)
})

// 选择文件
const chooseFile = () => {
  uni.chooseFile({
    count: 1,
    type: 'file',
    extension: props.accept === '*' ? [] : [props.accept],
    success: (res) => {
      const file = res.tempFiles[0]
      if (file.size > props.maxSize * 1024 * 1024) {
        notification.error(`文件大小不能超过 ${props.maxSize}MB`)
        return
      }
      uploadFile(file)
    },
    fail: (err) => {
      notification.error('选择文件失败')
    }
  })
}

// 上传文件
const uploadFile = (file) => {
  uploading.value = true
  progress.value = 0
  fileName.value = file.name
  fileSize.value = (file.size / 1024).toFixed(2) + 'KB'

  // 使用默认上传逻辑（调用上传接口）
  const uploadTask = uni.uploadFile({
    url: props.action || '/api/upload/file',
    filePath: file.path,
    name: 'file',
    formData: {},
    success: (res) => {
      const data = JSON.parse(res.data)
      if (data.code === 200) {
        fileUrl.value = data.data.url
        emit('update:value', fileUrl.value)
        emit('success', data.data)
        notification.success('上传成功')
      } else {
        notification.error(data.message || '上传失败')
        emit('error', data)
      }
    },
    fail: (err) => {
      notification.error('上传失败，请检查网络')
      emit('error', err)
    },
    complete: () => {
      uploading.value = false
      progress.value = 0
    }
  })

  uploadTask.onProgressUpdate((res) => {
    progress.value = res.progress
  })
}

// 删除文件
const deleteFile = () => {
  fileUrl.value = ''
  emit('update:value', '')
  notification.info('已删除')
}
</script>

<style scoped>
.file-upload {
  width: 100%;
}
.upload-area {
  border: 1px dashed #ddd;
  border-radius: 12rpx;
  padding: 40rpx;
  text-align: center;
  background: #fafafa;
  cursor: pointer;
}
.upload-icon {
  font-size: 60rpx;
  color: #999;
  line-height: 1;
}
.upload-text {
  font-size: 28rpx;
  color: #999;
  margin-top: 10rpx;
  display: block;
}
.file-preview {
  position: relative;
  border: 1px solid #eee;
  border-radius: 12rpx;
  padding: 20rpx;
  background: #fff;
}
.preview-image {
  width: 200rpx;
  height: 200rpx;
  object-fit: cover;
  border-radius: 8rpx;
}
.file-info {
  flex: 1;
}
.file-name {
  font-size: 28rpx;
  color: #333;
  display: block;
  word-break: break-all;
}
.file-size {
  font-size: 24rpx;
  color: #999;
}
.delete-btn {
  position: absolute;
  top: 10rpx;
  right: 20rpx;
  width: 40rpx;
  height: 40rpx;
  background: #ff4d4f;
  color: #fff;
  border-radius: 50%;
  text-align: center;
  line-height: 40rpx;
  font-size: 32rpx;
  cursor: pointer;
}
.upload-progress {
  margin-top: 20rpx;
  background: #f0f0f0;
  border-radius: 10rpx;
  overflow: hidden;
  position: relative;
}
.progress-bar {
  height: 8rpx;
  background: #2c3e50;
  transition: width 0.2s;
}
.progress-text {
  position: absolute;
  right: 10rpx;
  top: -30rpx;
  font-size: 24rpx;
  color: #666;
}
</style>