<template>
  <div>
    <!-- Loading skeleton -->
    <template v-if="todosStore.loading">
      <v-skeleton-loader v-for="i in 5" :key="i" type="list-item-three-line" class="mb-2" />
    </template>

    <!-- Empty state -->
    <EmptyState
      v-else-if="!todosStore.items.length"
      icon="mdi-clipboard-check-outline"
      title="没有待办事项"
      description="点击右下角的 + 按钮创建第一个待办"
    />

    <!-- Todo list -->
    <transition-group v-else name="list" tag="div">
      <TodoItem
        v-for="todo in todosStore.items"
        :key="todo.id"
        :todo="todo"
        @edit="emit('edit', $event)"
        @delete="emit('delete', $event)"
        @toggle="todosStore.toggleTodo($event)"
        @view="emit('view', $event)"
      />
    </transition-group>

    <!-- Pagination -->
    <div v-if="todosStore.totalPages > 1" class="d-flex justify-center mt-4">
      <v-pagination
        :model-value="(todosStore.filter.page ?? 0) + 1"
        :length="todosStore.totalPages"
        :total-visible="7"
        @update:model-value="onPageChange"
      />
    </div>

    <div class="text-caption text-medium-emphasis text-center mt-2">
      共 {{ todosStore.total }} 条记录
    </div>
  </div>
</template>

<script setup lang="ts">
import type { TodoDto } from '@/types/todo'
import { useTodosStore } from '@/stores/todos'
import TodoItem from './TodoItem.vue'
import EmptyState from '@/components/common/EmptyState.vue'

const todosStore = useTodosStore()

const emit = defineEmits<{
  edit: [todo: TodoDto]
  delete: [id: number]
  view: [todo: TodoDto]
}>()

function onPageChange(page: number) {
  todosStore.filter.page = page - 1
  todosStore.fetchList()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}
</script>
