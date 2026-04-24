import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '../router'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

request.interceptors.request.use(config => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

request.interceptors.response.use(
  response => response,
  error => {
    const msg = error.response?.data?.error || '请求失败'
    if (error.response?.status === 401) {
      localStorage.removeItem('token')
      router.push('/admin/login')
    }
    ElMessage.error(msg)
    return Promise.reject(error)
  }
)

export default request
