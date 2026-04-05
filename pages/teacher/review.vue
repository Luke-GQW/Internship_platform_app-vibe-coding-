<template>
  <view class="review-container">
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

    <!-- 待审核列表 -->
    <view v-if="activeTab !== 5" class="list">
      <view v-for="item in list" :key="item.id" class="item" @click="viewDetail(item)">
        <view class="item-header">
          <text class="title">{{ getTitle(item) }}</text>
          <text class="time">{{ formatDate(item.createdAt) }}</text>
        </view>
        <view class="item-content">
          <text>{{ getDesc(item) }}</text>
        </view>
        <view class="item-footer">
          <button class="btn-reject" @click.stop="handleReview(item, 2)">拒绝</button>
          <button class="btn-pass" @click.stop="handleReview(item, 1)">通过</button>
        </view>
      </view>
      <view v-if="list.length === 0" class="empty">暂无待审核项</view>
    </view>

    <!-- 历史审核记录 -->
    <view v-else class="list">
      <view v-for="item in historyList" :key="item.id" class="item">
        <view class="item-header">
          <text class="title">{{ getTitle(item) }}</text>
          <text class="time">{{ formatDate(item.createdAt) }}</text>
        </view>
        <view class="item-content">
          <text>{{ getDesc(item) }}</text>
          <text v-if="item.comment" class="comment">审核意见：{{ item.comment }}</text>
          <text class="result" :class="item.result === 1 ? 'pass' : 'reject'">
            审核结果：{{ item.result === 1 ? '通过' : '拒绝' }}
          </text>
        </view>
      </view>
      <view v-if="historyList.length === 0" class="empty">暂无历史审核记录</view>
    </view>
    <CustomTabBar />
  </view>
</template>

<script setup>
import { ref, watch, onMounted } from 'vue'
import teacherApi from '../../src/api/modules/teacher'
import { formatDate } from '../../src/utils/date'
import CustomTabBar from '../../src/components/CustomTabBar.vue'

const { getPendingList, reviewMaterial, reviewEnterprise, reviewJob, reviewInternship, getAllReviewHistory } = teacherApi

const tabs = [
  { label: '实习', value: 1 },
  { label: '材料', value: 2 },
  { label: '岗位', value: 3 },
  { label: '企业', value: 4 },
  { label: '历史', value: 5 }
]
const activeTab = ref(1)
const list = ref([])
const historyList = ref([])

const fetchList = async () => {
  uni.showLoading({ title: '加载中...' })
  try {
    if (activeTab.value === 5) {
      // 获取历史审核记录
      const res = await getAllReviewHistory()
      if (res.code === 200) {
        historyList.value = res.data || []
      }
    } else {
      // 获取待审核项
      const res = await getPendingList({ type: activeTab.value })
      if (res.code === 200) {
        list.value = res.data || []
      }
    }
  } catch (err) {
    uni.showToast({ title: '加载失败', icon: 'none' })
  } finally {
    uni.hideLoading()
  }
}

watch(activeTab, () => {
  fetchList()
}, { immediate: true })

const getTitle = (item) => {
  const map = {
    1: `实习申请 - ${item.studentName || '学生'}`,
    2: `材料提交 - ${item.materialType || '材料'}`,
    3: `岗位发布 - ${item.jobTitle || '岗位'}`,
    4: `企业注册 - ${item.companyName || '企业'}`
  }
  return map[item.businessType] || '待审核'
}

const getDesc = (item) => {
  if (item.businessType === 2) return `版本: ${item.version} | 提交时间: ${formatDate(item.createdAt)}`
  if (item.businessType === 3) return `招聘人数: ${item.headcount} | 截止: ${item.deadline}`
  if (item.businessType === 4) {
    let desc = `联系人: ${item.contactName || ''} | 电话: ${item.contactPhone || ''}`
    if (item.contactEmail) {
      desc += ` | 邮箱: ${item.contactEmail}`
    }
    return desc
  }
  return ''
}

const handleReview = async (item, result) => {
  const title = result === 1 ? '通过' : '拒绝'
  uni.showModal({
    title: '确认审核',
    content: `确定${title}此项申请吗？${result === 2 ? '请输入拒绝原因：' : ''}`,
    editable: result === 2,
    placeholderText: '请输入拒绝原因',
    success: async (res) => {
      if (res.confirm) {
        const comment = result === 2 ? res.content : ''
        uni.showLoading({ title: '提交中...' })
        try {
          let reviewRes
          // 根据业务类型调用不同的审核方法
          const reviewData = { result, comment }
          switch (item.businessType) {
            case 1:
              reviewRes = await reviewInternship(item.id, reviewData)
              break
            case 2:
              reviewRes = await reviewMaterial(item.id, reviewData)
              break
            case 3:
              reviewRes = await reviewJob(item.id, reviewData)
              break
            case 4:
              reviewRes = await reviewEnterprise(item.id, reviewData)
              break
            default:
              throw new Error('未知的业务类型')
          }
          if (reviewRes.code === 200) {
            uni.showToast({ title: `${title}成功`, icon: 'success' })
            fetchList() // 刷新列表
          } else {
            uni.showToast({ title: reviewRes.message || '操作失败', icon: 'none' })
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

const viewDetail = (item) => {
  // 跳转到详情页
  uni.navigateTo({ url: `/pages/teacher/review/detail?id=${item.id}&type=${item.businessType}` })
}
</script>

<style scoped>
.review-container {
  background: #f5f5f5;
  min-height: 100vh;
  padding: 20rpx;
  padding-bottom: 120rpx; /* 为TabBar留出空间 */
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
.item {
  padding: 30rpx;
  border-bottom: 1px solid #f0f0f0;
}
.item-header {
  display: flex;
  justify-content: space-between;
  margin-bottom: 20rpx;
}
.title {
  font-size: 32rpx;
  font-weight: bold;
  color: #333;
}
.time {
  font-size: 24rpx;
  color: #999;
}
.item-content {
  font-size: 28rpx;
  color: #666;
  margin-bottom: 20rpx;
}
.item-footer {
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

.comment {
  display: block;
  margin-top: 10rpx;
  font-size: 26rpx;
  color: #666;
}

.result {
  display: block;
  margin-top: 10rpx;
  font-size: 26rpx;
  font-weight: bold;
}

.result.pass {
  color: #52c41a;
}

.result.reject {
  color: #ff4d4f;
}
</style>