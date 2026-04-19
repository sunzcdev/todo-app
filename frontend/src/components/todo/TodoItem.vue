<template>
  <v-card
    :class="['mb-2', { 'todo-completed': todo.status === 'COMPLETED' }]"
    variant="outlined"
    hover
    @click="emit('view', todo)"
  >
    <v-card-text class="pa-3">
      <div class="d-flex align-start gap-2">
        <!-- Checkbox -->
        <v-checkbox
          :model-value="todo.status === 'COMPLETED'"
          hide-details
          density="compact"
          class="mt-0 flex-shrink-0"
          @click.stop
          @update:model-value="emit('toggle', todo.id)"
        />

        <!-- Content -->
        <div class="flex-grow-1 min-width-0">
          <div class="d-flex align-center gap-2 mb-1">
            <!-- Priority icon -->
            <v-icon
              :icon="priorityIcon"
              :color="priorityColor"
              size="16"
              :title="priorityLabel"
            />
            <!-- Title -->
            <span
              class="text-body-1 font-weight-medium text-truncate"
              :class="{ 'text-decoration-line-through text-disabled': todo.status === 'COMPLETED' }"
            >
              {{ todo.title }}
            </span>
          </div>

          <!-- Description -->
          <div
            v-if="todo.description"
            class="text-body-2 text-medium-emphasis text-truncate mb-2"
          >
            {{ todo.description }}
          </div>

          <!-- Chips row -->
          <div class="d-flex flex-wrap align-center gap-1">
            <CategoryChip v-if="todo.category" :category="todo.category" size="x-small" />
            <TagChip v-for="tag in todo.tags" :key="tag.id" :tag="tag" size="x-small" />

            <!-- Due date -->
            <v-chip
              v-if="todo.dueDate"
              size="x-small"
              :color="isOverdue(todo.dueDate) && todo.status === 'PENDING' ? 'error' : 'default'"
              prepend-icon="mdi-calendar"
              variant="outlined"
            >
              {{ formatDateShort(todo.dueDate) }}
            </v-chip>
          </div>
        </div>

        <!-- Actions -->
        <div class="d-flex flex-column align-center gap-1 flex-shrink-0" @click.stop>
          <v-btn
            icon="mdi-pencil-outline"
            size="x-small"
            variant="text"
            title="编辑"
            @click="emit('edit', todo)"
          />
          <v-btn
            icon="mdi-delete-outline"
            size="x-small"
            variant="text"
            color="error"
            title="删除"
            @click="emit('delete', todo.id)"
          />
        </div>
      </div>
    </v-card-text>
  </v-card>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import type { TodoDto } from '@/types/todo'
import { formatDateShort, isOverdue } from '@/utils/date'
import CategoryChip from '@/components/category/CategoryChip.vue'
import TagChip from '@/components/tag/TagChip.vue'

const props = defineProps<{ todo: TodoDto }>()
const emit = defineEmits<{
  edit: [todo: TodoDto]
  delete: [id: number]
  toggle: [id: number]
  view: [todo: TodoDto]
}>()

const priorityIcon = computed(() => {
  switch (props.todo.priority) {
    case 'HIGH': return 'mdi-chevron-double-up'
    case 'MEDIUM': return 'mdi-chevron-up'
    case 'LOW': return 'mdi-chevron-down'
    default: return 'mdi-minus'
  }
})

const priorityColor = computed(() => {
  switch (props.todo.priority) {
    case 'HIGH': return 'error'
    case 'MEDIUM': return 'warning'
    case 'LOW': return 'info'
    default: return 'grey'
  }
})

const priorityLabel = computed(() => {
  switch (props.todo.priority) {
    case 'HIGH': return '高优先级'
    case 'MEDIUM': return '中优先级'
    case 'LOW': return '低优先级'
    default: return ''
  }
})
</script>
