<template>
  <button 
    :class="['custom-button', type, size, { disabled, loading }]" 
    :disabled="disabled || loading"
    :style="customStyle"
    @click="handleClick"
  >
    <view v-if="loading" class="loading-icon"></view>
    <slot></slot>
  </button>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  // 按钮类型：primary, success, warning, danger, default
  type: {
    type: String,
    default: 'default'
  },
  // 尺寸：small, medium, large
  size: {
    type: String,
    default: 'medium'
  },
  // 是否禁用
  disabled: {
    type: Boolean,
    default: false
  },
  // 是否加载中
  loading: {
    type: Boolean,
    default: false
  },
  // 自定义样式
  customStyle: {
    type: Object,
    default: () => ({})
  }
})

const emit = defineEmits(['click'])

const handleClick = () => {
  if (!props.disabled && !props.loading) {
    emit('click')
  }
}
</script>

<style scoped>
.custom-button {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  border-radius: 8rpx;
  border: none;
  font-size: 28rpx;
  transition: all 0.3s;
  cursor: pointer;
}
.custom-button.disabled {
  opacity: 0.6;
  cursor: not-allowed;
}
.custom-button.loading {
  opacity: 0.8;
  cursor: wait;
}
/* 类型样式 */
.custom-button.default {
  background: #f0f0f0;
  color: #333;
}
.custom-button.primary {
  background: #2c3e50;
  color: #fff;
}
.custom-button.success {
  background: #52c41a;
  color: #fff;
}
.custom-button.warning {
  background: #ff9800;
  color: #fff;
}
.custom-button.danger {
  background: #ff4d4f;
  color: #fff;
}
/* 尺寸样式 */
.custom-button.small {
  padding: 10rpx 20rpx;
  font-size: 24rpx;
  height: 60rpx;
}
.custom-button.medium {
  padding: 12rpx 30rpx;
  font-size: 28rpx;
  height: 80rpx;
}
.custom-button.large {
  padding: 16rpx 40rpx;
  font-size: 32rpx;
  height: 100rpx;
}
/* 加载动画 */
.loading-icon {
  width: 28rpx;
  height: 28rpx;
  border: 2px solid #fff;
  border-top-color: transparent;
  border-radius: 50%;
  animation: spin 0.8s linear infinite;
  margin-right: 10rpx;
}
@keyframes spin {
  to { transform: rotate(360deg); }
}
</style>