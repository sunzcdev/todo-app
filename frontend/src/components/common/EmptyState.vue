<template>
  <div class="d-flex flex-column align-center justify-center py-12 px-4 text-center">
    <v-icon :icon="icon" size="80" color="grey-lighten-1" class="mb-4" />
    <div class="text-h6 text-medium-emphasis mb-2">{{ title }}</div>
    <div v-if="description" class="text-body-2 text-disabled mb-6">{{ description }}</div>
    <v-btn
      v-if="actionText"
      color="primary"
      variant="tonal"
      prepend-icon="mdi-plus"
      @click="actionClick"
    >
      {{ actionText }}
    </v-btn>
  </div>
</template>

<script setup lang="ts">
withDefaults(defineProps<{
  icon?: string
  title: string
  description?: string
  actionText?: string
  actionClick?: () => void
}>(), {
  icon: 'mdi-clipboard-text-outline'
})
</script>
