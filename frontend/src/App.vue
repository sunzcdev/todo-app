<template>
  <v-app :theme="uiStore.theme">
    <NavigationDrawer v-model="drawer" />
    <AppBar @toggle-drawer="drawer = !drawer" />
    <v-main>
      <router-view />
    </v-main>
    <v-snackbar
      v-model="uiStore.snackbar.show"
      :color="uiStore.snackbar.color"
      :timeout="3000"
      location="bottom right"
    >
      {{ uiStore.snackbar.message }}
      <template #actions>
        <v-btn variant="text" @click="uiStore.snackbar.show = false">关闭</v-btn>
      </template>
    </v-snackbar>
  </v-app>
</template>

<script setup lang="ts">
import { ref, onMounted, onBeforeUnmount } from 'vue'
import { useTheme } from 'vuetify'
import { useUiStore } from '@/stores/ui'
import AppBar from '@/components/layout/AppBar.vue'
import NavigationDrawer from '@/components/layout/NavigationDrawer.vue'

const uiStore = useUiStore()
const drawer = ref(true)
const vuetifyTheme = useTheme()

const apiErrorHandler = (e: Event) => {
  const detail = (e as CustomEvent).detail
  uiStore.notify(detail.message, 'error')
}

onMounted(() => {
  vuetifyTheme.global.name.value = uiStore.theme
  window.addEventListener('api-error', apiErrorHandler)
})

onBeforeUnmount(() => {
  window.removeEventListener('api-error', apiErrorHandler)
})
</script>
