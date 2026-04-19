<template>
  <v-dialog
    :model-value="modelValue"
    max-width="560"
    scrollable
    @update:model-value="emit('update:modelValue', $event)"
  >
    <v-card v-if="todo">
      <v-card-title class="pa-4 pb-2 d-flex align-center">
        <v-icon
          :icon="todo.status === 'COMPLETED' ? 'mdi-check-circle' : 'mdi-circle-outline'"
          :color="todo.status === 'COMPLETED' ? 'success' : 'grey'"
          class="mr-2"
        />
        <span class="flex-grow-1 text-truncate">{{ todo.title }}</span>
        <v-btn icon="mdi-pencil" variant="text" size="small" @click="emit('edit', todo)" />
        <v-btn icon="mdi-close" variant="text" size="small" @click="emit('update:modelValue', false)" />
      </v-card-title>

      <v-divider />

      <v-card-text class="pa-4">
        <!-- Description -->
        <div v-if="todo.description" class="mb-4">
          <div class="text-caption text-medium-emphasis mb-1">描述</div>
          <div class="text-body-2" style="white-space: pre-wrap">{{ todo.description }}</div>
        </div>

        <v-list density="compact" class="pa-0">
          <v-list-item>
            <template #prepend><v-icon icon="mdi-flag-outline" class="mr-3" /></template>
            <v-list-item-title class="text-caption text-medium-emphasis">状态</v-list-item-title>
            <v-chip
              :color="todo.status === 'COMPLETED' ? 'success' : 'warning'"
              size="small"
              label
            >
              {{ todo.status === 'COMPLETED' ? '已完成' : '待办' }}
            </v-chip>
          </v-list-item>

          <v-list-item>
            <template #prepend><v-icon icon="mdi-chevron-up" class="mr-3" /></template>
            <v-list-item-title class="text-caption text-medium-emphasis">优先级</v-list-item-title>
            <v-chip
              :color="priorityColor"
              size="small"
              label
            >
              {{ priorityLabel }}
            </v-chip>
          </v-list-item>

          <v-list-item v-if="todo.dueDate">
            <template #prepend><v-icon icon="mdi-calendar" class="mr-3" /></template>
            <v-list-item-title class="text-caption text-medium-emphasis">截止日期</v-list-item-title>
            <span
              class="text-body-2"
              :class="{ 'overdue-text': isOverdue(todo.dueDate) && todo.status === 'PENDING' }"
            >
              {{ formatDate(todo.dueDate) }}
            </span>
          </v-list-item>

          <v-list-item v-if="todo.category">
            <template #prepend><v-icon icon="mdi-tag-outline" class="mr-3" /></template>
            <v-list-item-title class="text-caption text-medium-emphasis">分类</v-list-item-title>
            <CategoryChip :category="todo.category" />
          </v-list-item>

          <v-list-item v-if="todo.tags.length">
            <template #prepend><v-icon icon="mdi-label-outline" class="mr-3" /></template>
            <v-list-item-title class="text-caption text-medium-emphasis">标签</v-list-item-title>
            <div class="d-flex flex-wrap gap-1 mt-1">
              <TagChip v-for="tag in todo.tags" :key="tag.id" :tag="tag" size="small" />
            </div>
          </v-list-item>

          <v-list-item>
            <template #prepend><v-icon icon="mdi-clock-outline" class="mr-3" /></template>
            <v-list-item-title class="text-caption text-medium-emphasis">创建时间</v-list-item-title>
            <span class="text-body-2">{{ formatDate(todo.createdAt) }}</span>
          </v-list-item>

          <v-list-item v-if="todo.completedAt">
            <template #prepend><v-icon icon="mdi-check-circle-outline" class="mr-3" /></template>
            <v-list-item-title class="text-caption text-medium-emphasis">完成时间</v-list-item-title>
            <span class="text-body-2">{{ formatDate(todo.completedAt) }}</span>
          </v-list-item>
        </v-list>
      </v-card-text>
    </v-card>
  </v-dialog>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import type { TodoDto } from '@/types/todo'
import { formatDate, isOverdue } from '@/utils/date'
import CategoryChip from '@/components/category/CategoryChip.vue'
import TagChip from '@/components/tag/TagChip.vue'

const props = defineProps<{
  modelValue: boolean
  todo: TodoDto | null
}>()

const emit = defineEmits<{
  'update:modelValue': [value: boolean]
  edit: [todo: TodoDto]
}>()

const priorityColor = computed(() => {
  switch (props.todo?.priority) {
    case 'HIGH': return 'error'
    case 'MEDIUM': return 'warning'
    case 'LOW': return 'info'
    default: return 'grey'
  }
})

const priorityLabel = computed(() => {
  switch (props.todo?.priority) {
    case 'HIGH': return '高'
    case 'MEDIUM': return '中'
    case 'LOW': return '低'
    default: return '—'
  }
})
</script>
