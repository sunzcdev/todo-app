import { defineStore } from 'pinia'
import { ref, reactive, computed } from 'vue'
import type { TodoDto, TodoCreateRequest, TodoUpdateRequest, TodoQueryParams } from '@/types/todo'
import * as api from '@/api/todos'
import { useUiStore } from './ui'

export const useTodosStore = defineStore('todos', () => {
  const uiStore = useUiStore()
  const items = ref<TodoDto[]>([])
  const total = ref(0)
  const totalPages = ref(0)
  const loading = ref(false)
  const filter = reactive<TodoQueryParams>({
    q: '',
    status: null,
    priority: null,
    categoryId: null,
    tagIds: [],
    sort: 'createdAt',
    order: 'desc',
    page: 0,
    size: 20
  })

  const pendingCount = computed(() => items.value.filter(t => t.status === 'PENDING').length)

  async function fetchList() {
    loading.value = true
    try {
      const res = await api.listTodos(filter)
      items.value = res.content
      total.value = res.totalElements
      totalPages.value = res.totalPages
    } catch (e) {
      // handled by interceptor
    } finally {
      loading.value = false
    }
  }

  async function createTodo(req: TodoCreateRequest) {
    const todo = await api.createTodo(req)
    uiStore.notify('创建成功')
    await fetchList()
    return todo
  }

  async function updateTodo(id: number, req: TodoUpdateRequest) {
    const todo = await api.updateTodo(id, req)
    const idx = items.value.findIndex(t => t.id === id)
    if (idx >= 0) items.value[idx] = todo
    uiStore.notify('更新成功')
    return todo
  }

  async function deleteTodo(id: number) {
    try {
      await api.deleteTodo(id)
      items.value = items.value.filter(t => t.id !== id)
      if (items.value.length === 0 && (filter.page ?? 0) > 0) {
        filter.page = (filter.page ?? 1) - 1
        await fetchList()
      }
      uiStore.notify('已删除')
    } catch {
      // handled by interceptor
    }
  }

  async function toggleTodo(id: number) {
    const originalIdx = items.value.findIndex(t => t.id === id)
    if (originalIdx < 0) return
    const original = items.value[originalIdx]
    items.value[originalIdx] = {
      ...original,
      status: original.status === 'PENDING' ? 'COMPLETED' : 'PENDING'
    } as TodoDto
    try {
      const todo = await api.toggleTodo(id)
      const curIdx = items.value.findIndex(t => t.id === id)
      if (curIdx >= 0) items.value[curIdx] = todo
    } catch {
      const curIdx = items.value.findIndex(t => t.id === id)
      if (curIdx >= 0) items.value[curIdx] = original
    }
  }

  return {
    items, total, totalPages, loading, filter,
    pendingCount, fetchList, createTodo, updateTodo, deleteTodo, toggleTodo
  }
})
