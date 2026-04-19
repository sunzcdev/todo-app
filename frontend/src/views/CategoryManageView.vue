<template>
  <v-container>
    <div class="d-flex align-center mb-4">
      <h1 class="text-h5 font-weight-bold">分类管理</h1>
      <v-spacer />
      <v-btn
        color="primary"
        prepend-icon="mdi-plus"
        @click="openCreate"
      >
        新建分类
      </v-btn>
    </div>

    <v-card>
      <CategoryList @edit="openEdit" @delete="confirmDelete" />
    </v-card>

    <CategoryFormDialog
      v-model="formOpen"
      :category="editingCategory"
    />

    <ConfirmDialog
      v-model="deleteOpen"
      title="删除分类"
      message="确定要删除此分类吗？关联的待办事项将变为未分类状态。"
      confirm-text="删除"
      @confirm="doDelete"
    />
  </v-container>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import type { CategoryDto } from '@/types/category'
import { useCategoriesStore } from '@/stores/categories'
import CategoryList from '@/components/category/CategoryList.vue'
import CategoryFormDialog from '@/components/category/CategoryFormDialog.vue'
import ConfirmDialog from '@/components/common/ConfirmDialog.vue'

const categoriesStore = useCategoriesStore()

const formOpen = ref(false)
const editingCategory = ref<CategoryDto | null>(null)
const deleteOpen = ref(false)
const deletingId = ref<number | null>(null)

onMounted(() => categoriesStore.fetchAll())

function openCreate() {
  editingCategory.value = null
  formOpen.value = true
}

function openEdit(cat: CategoryDto) {
  editingCategory.value = cat
  formOpen.value = true
}

function confirmDelete(id: number) {
  deletingId.value = id
  deleteOpen.value = true
}

async function doDelete() {
  if (deletingId.value !== null) {
    await categoriesStore.remove(deletingId.value)
    deletingId.value = null
  }
}
</script>
