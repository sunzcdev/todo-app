import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { CategoryDto, CategoryCreateRequest } from '@/types/category'
import * as api from '@/api/categories'
import { useUiStore } from './ui'

export const useCategoriesStore = defineStore('categories', () => {
  const uiStore = useUiStore()
  const items = ref<CategoryDto[]>([])
  const loading = ref(false)

  async function fetchAll() {
    loading.value = true
    try {
      items.value = await api.listCategories()
    } catch (e) {
      // handled by interceptor
    } finally {
      loading.value = false
    }
  }

  async function create(req: CategoryCreateRequest) {
    const c = await api.createCategory(req)
    items.value.push(c)
    uiStore.notify('分类已创建')
    return c
  }

  async function update(id: number, req: CategoryCreateRequest) {
    const c = await api.updateCategory(id, req)
    const i = items.value.findIndex(x => x.id === id)
    if (i >= 0) items.value[i] = c
    uiStore.notify('分类已更新')
    return c
  }

  async function remove(id: number) {
    await api.deleteCategory(id)
    items.value = items.value.filter(x => x.id !== id)
    uiStore.notify('分类已删除')
  }

  return { items, loading, fetchAll, create, update, remove }
})
