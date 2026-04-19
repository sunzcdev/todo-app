<template>
  <v-container fluid class="pa-0">
    <TodoFilterBar />

    <v-container>
      <TodoList
        @edit="openEdit"
        @delete="confirmDelete"
        @view="openDetail"
      />
    </v-container>

    <!-- FAB -->
    <v-btn
      class="fab-btn"
      color="primary"
      icon="mdi-plus"
      size="large"
      elevation="4"
      @click="openCreate"
    />

    <!-- Form dialog -->
    <TodoFormDialog
      v-model="formDialogOpen"
      :todo="editingTodo"
    />

    <!-- Detail dialog -->
    <TodoDetailSheet
      v-model="detailOpen"
      :todo="viewingTodo"
      @edit="(t) => { detailOpen = false; openEdit(t) }"
    />

    <!-- Confirm delete dialog -->
    <ConfirmDialog
      v-model="deleteDialogOpen"
      title="删除待办"
      message="确定要删除这条待办事项吗？此操作不可撤销。"
      confirm-text="删除"
      @confirm="doDelete"
    />
  </v-container>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import type { TodoDto } from '@/types/todo'
import { useTodosStore } from '@/stores/todos'
import { useCategoriesStore } from '@/stores/categories'
import { useTagsStore } from '@/stores/tags'
import TodoFilterBar from '@/components/todo/TodoFilterBar.vue'
import TodoList from '@/components/todo/TodoList.vue'
import TodoFormDialog from '@/components/todo/TodoFormDialog.vue'
import TodoDetailSheet from '@/components/todo/TodoDetailSheet.vue'
import ConfirmDialog from '@/components/common/ConfirmDialog.vue'

const todosStore = useTodosStore()
const categoriesStore = useCategoriesStore()
const tagsStore = useTagsStore()

const formDialogOpen = ref(false)
const editingTodo = ref<TodoDto | null>(null)

const detailOpen = ref(false)
const viewingTodo = ref<TodoDto | null>(null)

const deleteDialogOpen = ref(false)
const deletingId = ref<number | null>(null)

onMounted(() => {
  todosStore.fetchList()
  categoriesStore.fetchAll()
  tagsStore.fetchAll()
})

function openCreate() {
  editingTodo.value = null
  formDialogOpen.value = true
}

function openEdit(todo: TodoDto) {
  editingTodo.value = todo
  formDialogOpen.value = true
}

function openDetail(todo: TodoDto) {
  viewingTodo.value = todo
  detailOpen.value = true
}

function confirmDelete(id: number) {
  deletingId.value = id
  deleteDialogOpen.value = true
}

async function doDelete() {
  if (deletingId.value !== null) {
    await todosStore.deleteTodo(deletingId.value)
    deletingId.value = null
  }
}
</script>
