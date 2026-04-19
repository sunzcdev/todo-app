import http from './http'
import type { CategoryDto, CategoryCreateRequest } from '@/types/category'

export const listCategories = () =>
  http.get<CategoryDto[]>('/categories').then(r => r.data)

export const createCategory = (req: CategoryCreateRequest) =>
  http.post<CategoryDto>('/categories', req).then(r => r.data)

export const updateCategory = (id: number, req: CategoryCreateRequest) =>
  http.put<CategoryDto>(`/categories/${id}`, req).then(r => r.data)

export const deleteCategory = (id: number) =>
  http.delete(`/categories/${id}`)
