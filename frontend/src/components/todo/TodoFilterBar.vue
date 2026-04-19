<template>
  <div class="pa-3 pb-0">
    <!-- Status filter -->
    <div class="d-flex align-center flex-wrap gap-2 mb-2">
      <span class="text-caption text-medium-emphasis mr-1">状态:</span>
      <v-chip-group v-model="statusFilter" @update:model-value="onStatusChange">
        <v-chip value="" size="small" filter>全部</v-chip>
        <v-chip value="PENDING" size="small" filter color="warning">待办</v-chip>
        <v-chip value="COMPLETED" size="small" filter color="success">已完成</v-chip>
      </v-chip-group>
    </div>

    <!-- Priority filter -->
    <div class="d-flex align-center flex-wrap gap-2 mb-2">
      <span class="text-caption text-medium-emphasis mr-1">优先级:</span>
      <v-chip-group v-model="priorityFilter" @update:model-value="onPriorityChange">
        <v-chip value="" size="small" filter>全部</v-chip>
        <v-chip value="HIGH" size="small" filter color="error">高</v-chip>
        <v-chip value="MEDIUM" size="small" filter color="warning">中</v-chip>
        <v-chip value="LOW" size="small" filter color="info">低</v-chip>
      </v-chip-group>
    </div>

    <!-- Sort -->
    <div class="d-flex align-center gap-2 mb-2">
      <v-select
        v-model="sortField"
        :items="sortOptions"
        item-title="label"
        item-value="value"
        label="排序"
        density="compact"
        hide-details
        style="max-width: 160px"
        @update:model-value="onSortChange"
      />
      <v-btn
        :icon="todosStore.filter.order === 'desc' ? 'mdi-sort-descending' : 'mdi-sort-ascending'"
        variant="text"
        size="small"
        :title="todosStore.filter.order === 'desc' ? '降序' : '升序'"
        @click="toggleOrder"
      />

      <v-btn
        v-if="hasActiveFilter"
        size="small"
        variant="text"
        color="error"
        prepend-icon="mdi-filter-off"
        @click="clearFilters"
      >
        清除过滤
      </v-btn>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed } from 'vue'
import { useTodosStore } from '@/stores/todos'
import type { TodoStatus, Priority } from '@/types/todo'

const todosStore = useTodosStore()

const statusFilter = ref<string>(todosStore.filter.status ?? '')
const priorityFilter = ref<string>(todosStore.filter.priority ?? '')
const sortField = ref(todosStore.filter.sort ?? 'createdAt')

const sortOptions = [
  { label: '创建时间', value: 'createdAt' },
  { label: '更新时间', value: 'updatedAt' },
  { label: '截止日期', value: 'dueDate' },
  { label: '优先级', value: 'priority' }
]

const hasActiveFilter = computed(() =>
  !!todosStore.filter.status || !!todosStore.filter.priority
)

function onStatusChange(val: string | undefined) {
  todosStore.filter.status = (val || null) as TodoStatus | null
  todosStore.filter.page = 0
  todosStore.fetchList()
}

function onPriorityChange(val: string | undefined) {
  todosStore.filter.priority = (val || null) as Priority | null
  todosStore.filter.page = 0
  todosStore.fetchList()
}

function onSortChange() {
  todosStore.filter.sort = sortField.value as 'createdAt' | 'updatedAt' | 'dueDate' | 'priority'
  todosStore.filter.page = 0
  todosStore.fetchList()
}

function toggleOrder() {
  todosStore.filter.order = todosStore.filter.order === 'desc' ? 'asc' : 'desc'
  todosStore.filter.page = 0
  todosStore.fetchList()
}

function clearFilters() {
  statusFilter.value = ''
  priorityFilter.value = ''
  todosStore.filter.status = null
  todosStore.filter.priority = null
  todosStore.filter.page = 0
  todosStore.fetchList()
}
</script>
