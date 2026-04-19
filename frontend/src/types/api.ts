export interface PageResponse<T> {
  content: T[]
  totalElements: number
  totalPages: number
  page: number
  size: number
}

export interface ApiErrorDetail {
  field: string
  constraint: string
  message: string
}

export interface ApiError {
  code: string
  message: string
  path: string
  timestamp: string
  details: ApiErrorDetail[]
}
