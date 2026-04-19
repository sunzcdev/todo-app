<template>
  <v-container>
    <div class="d-flex align-center mb-4">
      <h1 class="text-h5 font-weight-bold">标签管理</h1>
      <v-spacer />
      <v-btn
        color="primary"
        prepend-icon="mdi-plus"
        @click="openCreate"
      >
        新建标签
      </v-btn>
    </div>

    <v-card>
      <TagList @edit="openEdit" @delete="confirmDelete" />
    </v-card>

    <TagFormDialog
      v-model="formOpen"
      :tag="editingTag"
    />

    <ConfirmDialog
      v-model="deleteOpen"
      title="删除标签"
      message="确定要删除此标签吗？关联的待办事项将自动移除该标签。"
      confirm-text="删除"
      @confirm="doDelete"
    />
  </v-container>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import type { TagDto } from '@/types/tag'
import { useTagsStore } from '@/stores/tags'
import TagList from '@/components/tag/TagList.vue'
import TagFormDialog from '@/components/tag/TagFormDialog.vue'
import ConfirmDialog from '@/components/common/ConfirmDialog.vue'

const tagsStore = useTagsStore()

const formOpen = ref(false)
const editingTag = ref<TagDto | null>(null)
const deleteOpen = ref(false)
const deletingId = ref<number | null>(null)

onMounted(() => tagsStore.fetchAll())

function openCreate() {
  editingTag.value = null
  formOpen.value = true
}

function openEdit(tag: TagDto) {
  editingTag.value = tag
  formOpen.value = true
}

function confirmDelete(id: number) {
  deletingId.value = id
  deleteOpen.value = true
}

async function doDelete() {
  if (deletingId.value !== null) {
    await tagsStore.remove(deletingId.value)
    deletingId.value = null
  }
}
</script>
