// src/composables/useFileUpload.js
import { ref } from 'vue'
import { useNotificationStore } from '@/store'

export function useFileUpload(options = {}) {
  const {
    uploadUrl = '/api/upload/file',
    maxSize = 10, // MB
    accept = '*'
  } = options

  const uploading = ref(false)
  const progress = ref(0)
  const fileUrl = ref('')
  const error = ref(null)

  const notification = useNotificationStore()

  // 上传文件
  const upload = (filePath) => {
    return new Promise((resolve, reject) => {
      uploading.value = true
      progress.value = 0
      error.value = null

      const uploadTask = uni.uploadFile({
        url: uploadUrl,
        filePath,
        name: 'file',
        success: (res) => {
          const data = JSON.parse(res.data)
          if (data.code === 200) {
            fileUrl.value = data.data.url
            resolve(data.data)
          } else {
            error.value = data.message
            reject(data)
          }
        },
        fail: (err) => {
          error.value = err.errMsg
          reject(err)
        },
        complete: () => {
          uploading.value = false
          progress.value = 0
        }
      })

      uploadTask.onProgressUpdate((res) => {
        progress.value = res.progress
      })
    })
  }

  // 选择文件并上传
  const chooseAndUpload = () => {
    return new Promise((resolve, reject) => {
      uni.chooseFile({
        count: 1,
        type: 'file',
        extension: accept === '*' ? [] : [accept],
        success: async (res) => {
          const file = res.tempFiles[0]
          if (file.size > maxSize * 1024 * 1024) {
            notification.error(`文件大小不能超过 ${maxSize}MB`)
            reject(new Error('文件过大'))
            return
          }
          try {
            const result = await upload(file.path)
            resolve(result)
          } catch (err) {
            reject(err)
          }
        },
        fail: (err) => {
          reject(err)
        }
      })
    })
  }

  // 选择图片并上传（快捷方法）
  const chooseImageAndUpload = () => {
    return new Promise((resolve, reject) => {
      uni.chooseImage({
        count: 1,
        success: async (res) => {
          const filePath = res.tempFilePaths[0]
          try {
            const result = await upload(filePath)
            resolve(result)
          } catch (err) {
            reject(err)
          }
        },
        fail: (err) => reject(err)
      })
    })
  }

  // 清除上传的文件
  const clear = () => {
    fileUrl.value = ''
    error.value = null
  }

  return {
    uploading,
    progress,
    fileUrl,
    error,
    upload,
    chooseAndUpload,
    chooseImageAndUpload,
    clear
  }
}