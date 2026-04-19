<template>
  <v-chip
    :size="size"
    label
    :style="{
      backgroundColor: tag.color,
      color: contrastColor(tag.color)
    }"
  >
    {{ tag.name }}
  </v-chip>
</template>

<script setup lang="ts">
import type { TagDto } from '@/types/tag'
import { contrastColor } from '@/utils/color'

withDefaults(defineProps<{
  tag: TagDto
  size?: string
}>(), {
  size: 'x-small'
})
</script>
