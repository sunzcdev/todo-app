<template>
  <v-btn
    :icon="uiStore.theme === 'light' ? 'mdi-weather-night' : 'mdi-weather-sunny'"
    variant="text"
    :title="uiStore.theme === 'light' ? '切换暗色模式' : '切换亮色模式'"
    @click="handleToggle"
  />
</template>

<script setup lang="ts">
import { useTheme } from 'vuetify'
import { useUiStore } from '@/stores/ui'

const uiStore = useUiStore()
const vuetifyTheme = useTheme()

function handleToggle() {
  uiStore.toggleTheme()
  vuetifyTheme.global.name.value = uiStore.theme
}
</script>
