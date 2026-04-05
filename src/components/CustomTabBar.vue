<template>
  <view class="custom-tab-bar" :class="{ 'enterprise': userRole === 'enterprise' }">
    <!-- 学生TabBar -->
    <view v-if="userRole === 'student'" class="tab-bar-list">
      <view 
        v-for="(item, index) in studentTabBarList" 
        :key="index"
        class="tab-bar-item"
        :class="{ active: currentPath === item.pagePath }"
        @click="switchTab(item.pagePath)"
      >
        <image :src="currentPath === item.pagePath ? item.selectedIconPath : item.iconPath" class="tab-bar-icon"></image>
        <text class="tab-bar-text">{{ item.text }}</text>
      </view>
    </view>
    
    <!-- 教师TabBar -->
    <view v-else-if="userRole === 'teacher'" class="tab-bar-list">
      <view 
        v-for="(item, index) in teacherTabBarList" 
        :key="index"
        class="tab-bar-item"
        :class="{ active: currentPath === item.pagePath }"
        @click="switchTab(item.pagePath)"
      >
        <image :src="currentPath === item.pagePath ? item.selectedIconPath : item.iconPath" class="tab-bar-icon"></image>
        <text class="tab-bar-text">{{ item.text }}</text>
      </view>
    </view>
    
    <!-- 企业TabBar -->
    <view v-else-if="userRole === 'enterprise'" class="tab-bar-list">
      <view 
        v-for="(item, index) in enterpriseTabBarList" 
        :key="index"
        class="tab-bar-item"
        :class="{ active: currentPath === item.pagePath }"
        @click="switchTab(item.pagePath)"
      >
        <image :src="currentPath === item.pagePath ? item.selectedIconPath : item.iconPath" class="tab-bar-icon"></image>
        <text class="tab-bar-text">{{ item.text }}</text>
      </view>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useUserStore } from '../store/modules/user'

const userStore = useUserStore()
const currentPath = ref('')
const userRole = ref('')

// 学生TabBar列表
const studentTabBarList = [
  {
    pagePath: 'pages/student/internship',
    text: '实习',
    iconPath: 'static/c1.png',
    selectedIconPath: 'static/c1.png'
  },
  {
    pagePath: 'pages/student/dailylog',
    text: '日志',
    iconPath: 'static/c3.png',
    selectedIconPath: 'static/c3.png'
  },
  {
    pagePath: 'pages/student/weeklyreport',
    text: '周报',
    iconPath: 'static/c4.png',
    selectedIconPath: 'static/c4.png'
  },
  {
    pagePath: 'pages/student/material',
    text: '材料',
    iconPath: 'static/c2.png',
    selectedIconPath: 'static/c2.png'
  },
  {
    pagePath: 'pages/student/profile',
    text: '我的',
    iconPath: 'static/c7.png',
    selectedIconPath: 'static/c7.png'
  }
]

// 教师TabBar列表
const teacherTabBarList = [
  {
    pagePath: 'pages/teacher/dashboard',
    text: '工作台',
    iconPath: 'static/c1.png',
    selectedIconPath: 'static/c1.png'
  },
  {
    pagePath: 'pages/teacher/studentlist',
    text: '学生',
    iconPath: 'static/c3.png',
    selectedIconPath: 'static/c3.png'
  },
  {
    pagePath: 'pages/teacher/review',
    text: '审核',
    iconPath: 'static/c4.png',
    selectedIconPath: 'static/c4.png'
  },
  {
    pagePath: 'pages/teacher/assessment',
    text: '评定',
    iconPath: 'static/c2.png',
    selectedIconPath: 'static/c2.png'
  }
]

// 企业TabBar列表
const enterpriseTabBarList = [
  {
    pagePath: 'pages/enterprise/profile',
    text: '企业',
    iconPath: 'static/c1.png',
    selectedIconPath: 'static/c1.png'
  },
  {
    pagePath: 'pages/enterprise/studentlist',
    text: '学生',
    iconPath: 'static/c3.png',
    selectedIconPath: 'static/c3.png'
  },
  {
    pagePath: 'pages/enterprise/applicationlist',
    text: '申请',
    iconPath: 'static/c4.png',
    selectedIconPath: 'static/c4.png'
  },
  {
    pagePath: 'pages/enterprise/evaluation',
    text: '评价',
    iconPath: 'static/c2.png',
    selectedIconPath: 'static/c2.png'
  },
  {
    pagePath: 'pages/enterprise/joblist',
    text: '岗位',
    iconPath: 'static/c7.png',
    selectedIconPath: 'static/c7.png'
  }
]

// 切换Tab
const switchTab = (pagePath) => {
  uni.reLaunch({ url: '/' + pagePath })
}

// 获取当前页面路径
const getCurrentPath = () => {
  const pages = getCurrentPages()
  if (pages.length > 0) {
    currentPath.value = pages[pages.length - 1].route
  }
}

// 获取用户角色
const getUserRole = () => {
  userRole.value = uni.getStorageSync('userRole') || ''
  if (!userRole.value && userStore.userInfo) {
    userRole.value = userStore.userInfo.role || ''
  }
}

onMounted(() => {
  getUserRole()
  getCurrentPath()
})

// 监听用户信息变化
watch(
  () => userStore.userInfo,
  (newVal) => {
    if (newVal) {
      userRole.value = newVal.role || ''
    }
  },
  { deep: true }
)
</script>

<style scoped>
.custom-tab-bar {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  height: 100rpx;
  background-color: #ffffff;
  border-top: 1px solid #e8e8e8;
  display: flex;
  align-items: center;
  justify-content: space-around;
  z-index: 999;
}

.tab-bar-list {
  display: flex;
  width: 100%;
  height: 100%;
  align-items: center;
  justify-content: space-around;
}

.tab-bar-item {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 100%;
}

.tab-bar-icon {
  width: 50rpx;
  height: 50rpx;
  margin-bottom: 5rpx;
}

.tab-bar-text {
  font-size: 24rpx;
  color: #7A7E83;
}

.tab-bar-item.active .tab-bar-text {
  color: #2c3e50;
  font-weight: bold;
}

/* 企业TabBar样式 */
.custom-tab-bar.enterprise {
  background-color: #f8f8f8;
}
</style>