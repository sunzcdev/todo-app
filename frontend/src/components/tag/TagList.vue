<template>
  <div>
    <v-list v-if="tagsStore.items.length">
      <v-list-item
        v-for="tag in tagsStore.items"
        :key="tag.id"
        rounded="lg"
      >
        <template #prepend>
          <v-avatar :color="tag.color" size="28" class="mr-3">
            <span class="text-caption" :style="{ color: contrastColor(tag.color) }">
              {{ tag.name[0]?.toUpperCase() }}
            </span>
          </v-avatar>
        </template>

        <v-list-item-title>{{ tag.name }}</v-list-item-title>
        <v-list-item-subtitle class="text-caption">{{ tag.color }}</v-list-item-subtitle>

        <template #append>
          <v-btn
            icon="mdi-pencil-outline"
            variant="text"
            size="small"
            @click="emit('edit', tag)"
          />
          <v-btn
            icon="mdi-delete-outline"
            variant="text"
            size="small"
            color="error"
            @click="emit('delete', tag.id)"
          />
        </template>
      </v-list-item>
    </v-list>

    <EmptyState
      v-else
      icon="mdi-label-outline"
      title="暂无标签"
      description="创建标签来为待办事项打上标记"
    />
  </div>
</template>

<script setup lang="ts">
import type { TagDto } from '@/types/tag'
import { useTagsStore } from '@/stores/tags'
import { contrastColor } from '@/utils/color'
import EmptyState from '@/components/common/EmptyState.vue'

const tagsStore = useTagsStore()

const emit = defineEmits<{
  edit: [tag: TagDto]
  delete: [id: number]
}>()
</script>
