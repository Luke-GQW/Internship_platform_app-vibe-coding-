<template>
  <view class="profile-container">
    <view class="avatar-section" @click="chooseAvatar">
      <image :src="avatarUrl || '/static/images/default-avatar.png'" class="avatar" mode="aspectFill"></image>
      <text class="change-avatar">点击更换头像</text>
    </view>

    <view class="form-section">
      <view class="form-item">
        <text class="label">学号</text>
        <text class="value">{{ studentInfo.studentNumber }}</text>
      </view>
      <view class="form-item">
        <text class="label">姓名</text>
        <input v-model="formData.name" placeholder="请输入姓名" />
      </view>
      <view class="form-item">
        <text class="label">性别</text>
        <radio-group @change="onGenderChange">
          <label class="radio-label"><radio value="1" :checked="formData.gender === 1" /> 男</label>
          <label class="radio-label"><radio value="2" :checked="formData.gender === 2" /> 女</label>
        </radio-group>
      </view>
      <view class="form-item">
        <text class="label">手机号</text>
        <input v-model="formData.phone" placeholder="请输入手机号" />
      </view>
      <view class="form-item">
        <text class="label">邮箱</text>
        <input v-model="formData.email" placeholder="请输入邮箱" />
      </view>
      <view class="form-item">
        <text class="label">院系</text>
        <picker @change="onDepartmentChange" :value="departmentIndex" :range="departments" range-key="name">
          <view class="picker">{{ selectedDepartmentName || '请选择' }}</view>
        </picker>
      </view>
      <view class="form-item">
        <text class="label">班级</text>
        <picker @change="onClassChange" :value="classIndex" :range="classes" range-key="name">
          <view class="picker">{{ selectedClassName || '请选择' }}</view>
        </picker>
      </view>
      <button class="save-btn" @click="saveProfile">保存修改</button>
    </view>
    
    <view class="logout-section">
      <button class="logout-btn" @click="handleLogout">退出登录</button>
    </view>
    
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useUserStore } from '../../src/store/modules/user'
import studentApi from '../../src/api/modules/student'
import commonApi from '../../src/api/modules/common'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getProfile: getStudentProfile, updateProfile: updateStudentProfile } = studentApi
const { getDepartments, getClasses, uploadFile } = commonApi

const userStore = useUserStore()
const studentInfo = ref({})
const formData = ref({
  name: '',
  gender: 1,
  phone: '',
  email: '',
  departmentId: null,
  classId: null
})
const avatarUrl = ref('')
const departments = ref([])
const departmentIndex = ref(-1)
const classes = ref([])
const classIndex = ref(-1)
const selectedDepartmentName = ref('')
const selectedClassName = ref('')

onMounted(async () => {
  await loadProfile()
  await loadDepartments()
})

const loadProfile = async () => {
  uni.showLoading({ title: '加载中...' })
  try {
    const res = await getStudentProfile()
    if (res.code === 200) {
      studentInfo.value = res.data
      formData.value = { ...res.data }
      avatarUrl.value = res.data.avatar
      // 加载班级选项（根据院系）
      if (res.data.departmentId) {
        await loadClassesByDept(res.data.departmentId)
      }
    }
  } catch (err) {
    uni.showToast({ title: err.message || '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const loadDepartments = async () => {
  const res = await getDepartments()
  if (res.code === 200) {
    departments.value = res.data
    if (formData.value.departmentId) {
      const idx = departments.value.findIndex(d => d.id === formData.value.departmentId)
      if (idx !== -1) {
        departmentIndex.value = idx
        selectedDepartmentName.value = departments.value[idx].name
      }
    }
  }
}

const loadClassesByDept = async (deptId) => {
  const res = await getClasses({ departmentId: deptId })
  if (res.code === 200) {
    classes.value = res.data
    if (formData.value.classId) {
      const idx = classes.value.findIndex(c => c.id === formData.value.classId)
      if (idx !== -1) {
        classIndex.value = idx
        selectedClassName.value = classes.value[idx].name
      }
    }
  }
}

const onDepartmentChange = async (e) => {
  const idx = e.detail.value
  departmentIndex.value = idx
  const selected = departments.value[idx]
  formData.value.departmentId = selected.id
  selectedDepartmentName.value = selected.name
  // 重新加载班级
  await loadClassesByDept(selected.id)
  formData.value.classId = null
  selectedClassName.value = ''
  classIndex.value = -1
}

const onClassChange = (e) => {
  const idx = e.detail.value
  classIndex.value = idx
  const selected = classes.value[idx]
  formData.value.classId = selected.id
  selectedClassName.value = selected.name
}

const onGenderChange = (e) => {
  formData.value.gender = parseInt(e.detail.value)
}

const chooseAvatar = () => {
  uni.chooseImage({
    count: 1,
    success: async (res) => {
      const tempFilePath = res.tempFilePaths[0]
      uni.showLoading({ title: '上传中...' })
      try {
        const uploadRes = await uploadFile(tempFilePath, 'avatar')
        if (uploadRes.code === 200) {
          avatarUrl.value = uploadRes.data.url
          formData.value.avatar = uploadRes.data.url
          uni.showToast({ title: '头像上传成功', icon: 'success' })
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

const saveProfile = async () => {
  uni.showLoading({ title: '保存中...' })
  try {
    const res = await updateStudentProfile(formData.value)
    if (res.code === 200) {
      uni.showToast({ title: '保存成功', icon: 'success' })
      // 更新本地存储的用户信息（如需）
    } else {
      uni.showToast({ title: res.message, icon: 'none' })
    }
  } catch (err) {
    uni.showToast({ title: err.message || '保存失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

const handleLogout = async () => {
  uni.showModal({
    title: '确认退出',
    content: '确定要退出登录吗？',
    success: async (res) => {
      if (res.confirm) {
        await userStore.logout()
      }
    }
  })
}
</script>

<style scoped>
.profile-container {
  padding: 30rpx;
  background: #f5f5f5;
  min-height: 100vh;
  padding-bottom: 120rpx; /* 为TabBar留出空间 */
}
.avatar-section {
  text-align: center;
  margin-bottom: 40rpx;
}
.avatar {
  width: 180rpx;
  height: 180rpx;
  border-radius: 50%;
  border: 4rpx solid #fff;
  box-shadow: 0 4rpx 12rpx rgba(0,0,0,0.1);
}
.change-avatar {
  display: block;
  font-size: 28rpx;
  color: #666;
  margin-top: 10rpx;
}
.form-section {
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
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
.value, .picker, input {
  font-size: 32rpx;
  color: #333;
}
.save-btn {
  background: #2c3e50;
  color: #fff;
  border-radius: 50rpx;
  margin-top: 40rpx;
}
.radio-label {
  margin-right: 40rpx;
}

.logout-section {
  margin-top: 40rpx;
  background: #fff;
  border-radius: 20rpx;
  padding: 30rpx;
}

.logout-btn {
  background: #ff4d4f;
  color: #fff;
  border-radius: 50rpx;
}
</style>