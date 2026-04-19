<template>
  <v-app-bar elevation="0" border="b">
    <v-app-bar-nav-icon @click="emit('toggle-drawer')" />

    <v-app-bar-title>
      <span class="text-primary font-weight-bold">Material Todo</span>
      <v-chip v-if="todosStore.pendingCount > 0" class="ml-2" color="primary" size="small" label>
        {{ todosStore.pendingCount }}
      </v-chip>
    </v-app-bar-title>

    <template #append>
      <v-text-field
        v-model="searchQuery"
        prepend-inner-icon="mdi-magnify"
        placeholder="搜索待办..."
        variant="outlined"
        density="compact"
        hide-details
        clearable
        style="max-width: 260px"
        class="mr-2"
        @input="onSearch"
        @click:clear="onClear"
      />
      <ThemeToggle />
    </template>
  </v-app-bar>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { useTodosStore } from '@/stores/todos'
import { useDebounce } from '@/composables/useDebounce'
import ThemeToggle from './ThemeToggle.vue'

const emit = defineEmits<{ 'toggle-drawer': [] }>()

const todosStore = useTodosStore()
const searchQuery = ref(todosStore.filter.q ?? '')

const debouncedFetch = useDebounce(() => {
  todosStore.filter.page = 0
  todosStore.fetchList()
}, 300)

function onSearch() {
  todosStore.filter.q = searchQuery.value
  debouncedFetch()
}

function onClear() {
  searchQuery.value = ''
  todosStore.filter.q = ''
  todosStore.filter.page = 0
  todosStore.fetchList()
}

// Keep in sync if filter changes externally
watch(() => todosStore.filter.q, (val) => {
  if (val !== searchQuery.value) searchQuery.value = val ?? ''
})
</script>
