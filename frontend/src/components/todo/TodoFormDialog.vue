<template>
  <v-dialog
    :model-value="modelValue"
    max-width="600"
    scrollable
    @update:model-value="emit('update:modelValue', $event)"
  >
    <v-card>
      <v-card-title class="pa-4 pb-2">
        {{ todo ? '编辑待办' : '新建待办' }}
      </v-card-title>

      <v-divider />

      <v-card-text class="pa-4">
        <v-form ref="formRef" @submit.prevent="handleSubmit">
          <!-- Title -->
          <v-text-field
            v-model="form.title"
            label="标题 *"
            :rules="[v => !!v?.trim() || '标题不能为空', v => v.length <= 200 || '标题最多200字符']"
            :error-messages="fieldErrors.title"
            counter="200"
            class="mb-3"
            autofocus
          />

          <!-- Description -->
          <v-textarea
            v-model="form.description"
            label="描述"
            rows="3"
            auto-grow
            :rules="[v => !v || v.length <= 5000 || '描述最多5000字符']"
            class="mb-3"
          />

          <v-row>
            <!-- Priority -->
            <v-col cols="6">
              <v-select
                v-model="form.priority"
                label="优先级"
                :items="priorityOptions"
                item-title="label"
                item-value="value"
              />
            </v-col>

            <!-- Status -->
            <v-col cols="6">
              <v-select
                v-model="form.status"
                label="状态"
                :items="statusOptions"
                item-title="label"
                item-value="value"
              />
            </v-col>
          </v-row>

          <!-- Due date -->
          <v-text-field
            v-model="form.dueDate"
            label="截止日期"
            type="date"
            clearable
            class="mb-3"
          />

          <!-- Category -->
          <v-select
            v-model="form.categoryId"
            label="分类"
            :items="categoryItems"
            item-title="name"
            item-value="id"
            clearable
            class="mb-3"
          >
            <template #item="{ item, props: itemProps }">
              <v-list-item v-bind="itemProps">
                <template #prepend>
                  <v-avatar :color="item.raw.color" size="16" class="mr-2" />
                </template>
              </v-list-item>
            </template>
          </v-select>

          <!-- Tags -->
          <v-autocomplete
            v-model="form.tagIds"
            label="标签 (最多10个)"
            :items="tagsStore.items"
            item-title="name"
            item-value="id"
            multiple
            chips
            closable-chips
            :rules="[v => !v || v.length <= 10 || '最多选择10个标签']"
          >
            <template #chip="{ item, props: chipProps }">
              <v-chip
                v-bind="chipProps"
                :color="item.raw.color"
                :style="{ color: contrastColor(item.raw.color) }"
                size="small"
              />
            </template>
          </v-autocomplete>
        </v-form>
      </v-card-text>

      <v-divider />

      <v-card-actions class="pa-4">
        <v-spacer />
        <v-btn variant="text" @click="emit('update:modelValue', false)">取消</v-btn>
        <v-btn
          color="primary"
          :loading="submitting"
          @click="handleSubmit"
        >
          {{ todo ? '保存' : '创建' }}
        </v-btn>
      </v-card-actions>
    </v-card>
  </v-dialog>
</template>

<script setup lang="ts">
import { ref, reactive, watch, computed } from 'vue'
import type { TodoDto, TodoCreateRequest, TodoUpdateRequest } from '@/types/todo'
import { useTodosStore } from '@/stores/todos'
import { useCategoriesStore } from '@/stores/categories'
import { useTagsStore } from '@/stores/tags'
import { contrastColor } from '@/utils/color'

const props = defineProps<{
  modelValue: boolean
  todo?: TodoDto | null
}>()

const emit = defineEmits<{
  'update:modelValue': [value: boolean]
}>()

const todosStore = useTodosStore()
const categoriesStore = useCategoriesStore()
const tagsStore = useTagsStore()

const formRef = ref()
const submitting = ref(false)
const fieldErrors = reactive<Record<string, string[]>>({})

const form = reactive({
  title: '',
  description: '',
  status: 'PENDING' as 'PENDING' | 'COMPLETED',
  priority: 'MEDIUM' as 'LOW' | 'MEDIUM' | 'HIGH',
  dueDate: '',
  categoryId: null as number | null,
  tagIds: [] as number[]
})

const priorityOptions = [
  { label: '低', value: 'LOW' },
  { label: '中', value: 'MEDIUM' },
  { label: '高', value: 'HIGH' }
]

const statusOptions = [
  { label: '待办', value: 'PENDING' },
  { label: '已完成', value: 'COMPLETED' }
]

const categoryItems = computed(() => categoriesStore.items)

watch(() => props.modelValue, (open) => {
  if (open) {
    Object.assign(fieldErrors, {})
    if (props.todo) {
      form.title = props.todo.title
      form.description = props.todo.description ?? ''
      form.status = props.todo.status
      form.priority = props.todo.priority
      form.dueDate = props.todo.dueDate ?? ''
      form.categoryId = props.todo.category?.id ?? null
      form.tagIds = props.todo.tags.map(t => t.id)
    } else {
      form.title = ''
      form.description = ''
      form.status = 'PENDING'
      form.priority = 'MEDIUM'
      form.dueDate = ''
      form.categoryId = null
      form.tagIds = []
    }
  }
})

async function handleSubmit() {
  const { valid } = await formRef.value?.validate()
  if (!valid) return

  submitting.value = true
  Object.assign(fieldErrors, {})

  try {
    if (props.todo) {
      const req: TodoUpdateRequest = {
        title: form.title,
        description: form.description || null,
        status: form.status,
        priority: form.priority,
        dueDate: form.dueDate ? `${form.dueDate}T00:00:00` : null,
        categoryId: form.categoryId,
        tagIds: form.tagIds
      }
      await todosStore.updateTodo(props.todo.id, req)
    } else {
      const req: TodoCreateRequest = {
        title: form.title,
        description: form.description || undefined,
        status: form.status,
        priority: form.priority,
        dueDate: form.dueDate ? `${form.dueDate}T00:00:00` : undefined,
        categoryId: form.categoryId ?? undefined,
        tagIds: form.tagIds.length ? form.tagIds : undefined
      }
      await todosStore.createTodo(req)
    }
    emit('update:modelValue', false)
  } catch (err: unknown) {
    const axiosErr = err as { response?: { data?: { details?: Array<{ field: string; message: string }> | string[]; message?: string } } }
    const details = axiosErr.response?.data?.details
    if (Array.isArray(details) && details.length) {
      (details as Array<{ field: string; message: string }>).forEach(d => {
        if (d.field) fieldErrors[d.field] = [d.message]
      })
    }
    // interceptor already showed snackbar via api-error event
  } finally {
    submitting.value = false
  }
}
</script>
