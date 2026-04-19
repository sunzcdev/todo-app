<template>
  <v-navigation-drawer v-model="model" :width="260">
    <v-list nav density="compact">
      <v-list-subheader>导航</v-list-subheader>

      <v-list-item
        prepend-icon="mdi-check-circle-outline"
        title="全部待办"
        :to="{ name: 'todos' }"
        rounded="lg"
        active-color="primary"
      />
      <v-list-item
        prepend-icon="mdi-tag-multiple-outline"
        title="分类管理"
        :to="{ name: 'categories' }"
        rounded="lg"
        active-color="primary"
      />
      <v-list-item
        prepend-icon="mdi-label-outline"
        title="标签管理"
        :to="{ name: 'tags' }"
        rounded="lg"
        active-color="primary"
      />
    </v-list>

    <v-divider class="my-2" />

    <v-list nav density="compact">
      <v-list-subheader>按分类筛选</v-list-subheader>

      <v-list-item
        prepend-icon="mdi-all-inclusive"
        title="全部"
        rounded="lg"
        :active="!todosStore.filter.categoryId"
        active-color="primary"
        @click="selectCategory(null)"
      />

      <v-list-item
        v-for="cat in categoriesStore.items"
        :key="cat.id"
        :title="cat.name"
        rounded="lg"
        :active="todosStore.filter.categoryId === cat.id"
        active-color="primary"
        @click="selectCategory(cat.id)"
      >
        <template #prepend>
          <v-avatar :color="cat.color" size="20" class="mr-3" />
        </template>
      </v-list-item>
    </v-list>
  </v-navigation-drawer>
</template>

<script setup lang="ts">
import { useTodosStore } from '@/stores/todos'
import { useCategoriesStore } from '@/stores/categories'
import { useRoute } from 'vue-router'

const model = defineModel<boolean>()

const todosStore = useTodosStore()
const categoriesStore = useCategoriesStore()
const route = useRoute()

function selectCategory(id: number | null) {
  todosStore.filter.categoryId = id
  todosStore.filter.page = 0
  if (route.name === 'todos') {
    todosStore.fetchList()
  }
}
</script>
