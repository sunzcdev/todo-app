<template>
  <v-chip
    :size="size"
    label
    :style="{
      backgroundColor: category.color,
      color: contrastColor(category.color)
    }"
  >
    {{ category.name }}
  </v-chip>
</template>

<script setup lang="ts">
import type { CategoryDto } from '@/types/category'
import { contrastColor } from '@/utils/color'

withDefaults(defineProps<{
  category: CategoryDto
  size?: string
}>(), {
  size: 'small'
})
</script>
