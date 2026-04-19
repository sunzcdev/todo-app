import http from './http'
import type { TagDto, TagCreateRequest } from '@/types/tag'

export const listTags = () =>
  http.get<TagDto[]>('/tags').then(r => r.data)

export const createTag = (req: TagCreateRequest) =>
  http.post<TagDto>('/tags', req).then(r => r.data)

export const updateTag = (id: number, req: TagCreateRequest) =>
  http.put<TagDto>(`/tags/${id}`, req).then(r => r.data)

export const deleteTag = (id: number) =>
  http.delete(`/tags/${id}`)
