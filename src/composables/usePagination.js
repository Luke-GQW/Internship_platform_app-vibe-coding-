// src/composables/usePagination.js
import { ref, computed } from 'vue'
import { useNotificationStore } from '@/store'

export function usePagination(fetchFunction, options = {}) {
  const { pageSize = 10, autoLoad = true } = options

  const list = ref([])
  const loading = ref(false)
  const finished = ref(false)
  const currentPage = ref(0) // 当前页码，从0开始
  const total = ref(0)

  const hasMore = computed(() => !finished.value && !loading.value)

  // 加载数据
  const loadData = async (reset = false) => {
    if (loading.value) return
    if (reset) {
      currentPage.value = 0
      list.value = []
      finished.value = false
    }
    if (finished.value) return

    loading.value = true
    try {
      const res = await fetchFunction({
        page: currentPage.value,
        size: pageSize,
        ...options.params
      })
      if (res.code === 200) {
        const { content, totalPages, totalElements } = res.data
        if (reset) {
          list.value = content || []
        } else {
          list.value = [...list.value, ...(content || [])]
        }
        total.value = totalElements || 0
        finished.value = currentPage.value + 1 >= totalPages
        if (!finished.value) currentPage.value++
      } else {
        useNotificationStore().error(res.message || '加载失败')
      }
    } catch (err) {
      useNotificationStore().error('加载失败')
    } finally {
      loading.value = false
    }
  }

  // 刷新（重置并重新加载）
  const refresh = () => {
    loadData(true)
  }

  // 加载更多
  const loadMore = () => {
    if (!finished.value && !loading.value) {
      loadData()
    }
  }

  // 重置（仅重置状态，不加载）
  const reset = () => {
    currentPage.value = 0
    list.value = []
    finished.value = false
    total.value = 0
  }

  if (autoLoad) {
    refresh()
  }

  return {
    list,
    loading,
    finished,
    currentPage,
    total,
    hasMore,
    loadData,
    refresh,
    loadMore,
    reset
  }
}