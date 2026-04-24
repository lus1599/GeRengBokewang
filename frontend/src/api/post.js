import request from './request'

// Public
export function getPosts(params) {
  return request.get('/posts', { params })
}

export function getPostBySlug(slug) {
  return request.get(`/posts/${slug}`)
}

export function searchPosts(params) {
  return request.get('/posts/search', { params })
}

export function getPostsByCategory(slug, params) {
  return request.get(`/posts/category/${slug}`, { params })
}

// Admin
export function getAdminPosts(params) {
  return request.get('/admin/posts', { params })
}

export function getAdminPost(id) {
  return request.get(`/admin/posts/${id}`)
}

export function createPost(data) {
  return request.post('/admin/posts', data)
}

export function updatePost(id, data) {
  return request.put(`/admin/posts/${id}`, data)
}

export function deletePost(id) {
  return request.delete(`/admin/posts/${id}`)
}
