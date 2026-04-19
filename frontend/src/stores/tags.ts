import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { TagDto, TagCreateRequest } from '@/types/tag'
import * as api from '@/api/tags'
import { useUiStore } from './ui'

export const useTagsStore = defineStore('tags', () => {
  const uiStore = useUiStore()
  const items = ref<TagDto[]>([])
  const loading = ref(false)

  async function fetchAll() {
    loading.value = true
    try {
      items.value = await api.listTags()
    } catch (e) {
      // handled by interceptor
    } finally {
      loading.value = false
    }
  }

  async function create(req: TagCreateRequest) {
    const t = await api.createTag(req)
    items.value.push(t)
    uiStore.notify('标签已创建')
    return t
  }

  async function update(id: number, req: TagCreateRequest) {
    const t = await api.updateTag(id, req)
    const i = items.value.findIndex(x => x.id === id)
    if (i >= 0) items.value[i] = t
    uiStore.notify('标签已更新')
    return t
  }

  async function remove(id: number) {
    await api.deleteTag(id)
    items.value = items.value.filter(x => x.id !== id)
    uiStore.notify('标签已删除')
  }

  return { items, loading, fetchAll, create, update, remove }
})
