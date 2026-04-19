import http from './http'
import type { TodoDto, TodoCreateRequest, TodoUpdateRequest, TodoQueryParams } from '@/types/todo'
import type { PageResponse } from '@/types/api'

export const listTodos = (params: TodoQueryParams) => {
  const p: Record<string, unknown> = { ...params }
  if (params.tagIds?.length) {
    p.tagIds = params.tagIds.join(',')
  } else {
    delete p.tagIds
  }
  // Remove null/undefined params
  Object.keys(p).forEach(k => {
    if (p[k] === null || p[k] === undefined || p[k] === '') delete p[k]
  })
  return http.get<PageResponse<TodoDto>>('/todos', { params: p }).then(r => r.data)
}

export const getTodo = (id: number) =>
  http.get<TodoDto>(`/todos/${id}`).then(r => r.data)

export const createTodo = (req: TodoCreateRequest) =>
  http.post<TodoDto>('/todos', req).then(r => r.data)

export const updateTodo = (id: number, req: TodoUpdateRequest) =>
  http.patch<TodoDto>(`/todos/${id}`, req).then(r => r.data)

export const deleteTodo = (id: number) =>
  http.delete(`/todos/${id}`)

export const toggleTodo = (id: number) =>
  http.patch<TodoDto>(`/todos/${id}/toggle`).then(r => r.data)
