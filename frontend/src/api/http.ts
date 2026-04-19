import axios from 'axios'

const http = axios.create({
  baseURL: import.meta.env.VITE_API_BASE || '/api/v1',
  timeout: 10000,
  headers: { 'Content-Type': 'application/json' }
})

http.interceptors.response.use(
  res => res,
  err => {
    const message = err.response?.data?.error?.message || err.response?.data?.message || err.message || '请求失败'
    window.dispatchEvent(new CustomEvent('api-error', { detail: { message } }))
    return Promise.reject(err)
  }
)

export default http
