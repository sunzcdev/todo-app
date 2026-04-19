export type TodoStatus = 'PENDING' | 'COMPLETED'
export type Priority = 'LOW' | 'MEDIUM' | 'HIGH'

export interface CategoryDto { id: number; name: string; color: string; createdAt: string }
export interface TagDto { id: number; name: string; color: string }

export interface TodoDto {
  id: number
  title: string
  description: string | null
  status: TodoStatus
  priority: Priority
  dueDate: string | null
  completedAt: string | null
  category: CategoryDto | null
  tags: TagDto[]
  createdAt: string
  updatedAt: string
}

export interface TodoCreateRequest {
  title: string
  description?: string | null
  status?: TodoStatus
  priority?: Priority
  dueDate?: string | null
  categoryId?: number | null
  tagIds?: number[]
}

export interface TodoUpdateRequest {
  title?: string
  description?: string | null
  status?: TodoStatus
  priority?: Priority
  dueDate?: string | null
  categoryId?: number | null
  tagIds?: number[]
}

export interface TodoQueryParams {
  q?: string | null
  status?: TodoStatus | null
  priority?: Priority | null
  categoryId?: number | null
  tagIds?: number[]
  dueDateFrom?: string | null
  dueDateTo?: string | null
  sort?: 'createdAt' | 'updatedAt' | 'dueDate' | 'priority'
  order?: 'asc' | 'desc'
  page?: number
  size?: number
}
