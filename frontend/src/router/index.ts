import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name: 'todos', component: () => import('@/views/TodoListView.vue') },
    { path: '/categories', name: 'categories', component: () => import('@/views/CategoryManageView.vue') },
    { path: '/tags', name: 'tags', component: () => import('@/views/TagManageView.vue') },
    { path: '/:pathMatch(.*)*', redirect: '/' }
  ]
})

export default router
