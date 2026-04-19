<template>
  <div>
    <v-list v-if="categoriesStore.items.length">
      <v-list-item
        v-for="cat in categoriesStore.items"
        :key="cat.id"
        rounded="lg"
      >
        <template #prepend>
          <v-avatar :color="cat.color" size="28" class="mr-3">
            <span class="text-caption" :style="{ color: contrastColor(cat.color) }">
              {{ cat.name[0]?.toUpperCase() }}
            </span>
          </v-avatar>
        </template>

        <v-list-item-title>{{ cat.name }}</v-list-item-title>
        <v-list-item-subtitle class="text-caption">{{ cat.color }}</v-list-item-subtitle>

        <template #append>
          <v-btn
            icon="mdi-pencil-outline"
            variant="text"
            size="small"
            @click="emit('edit', cat)"
          />
          <v-btn
            icon="mdi-delete-outline"
            variant="text"
            size="small"
            color="error"
            @click="emit('delete', cat.id)"
          />
        </template>
      </v-list-item>
    </v-list>

    <EmptyState
      v-else
      icon="mdi-tag-multiple-outline"
      title="暂无分类"
      description="创建分类来组织你的待办事项"
    />
  </div>
</template>

<script setup lang="ts">
import type { CategoryDto } from '@/types/category'
import { useCategoriesStore } from '@/stores/categories'
import { contrastColor } from '@/utils/color'
import EmptyState from '@/components/common/EmptyState.vue'

const categoriesStore = useCategoriesStore()

const emit = defineEmits<{
  edit: [cat: CategoryDto]
  delete: [id: number]
}>()
</script>
