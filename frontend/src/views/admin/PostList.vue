<template>
  <div class="post-list">
    <div class="page-header">
      <h2>文章管理</h2>
      <el-button type="primary" @click="$router.push('/admin/posts/create')">写文章</el-button>
    </div>
    <el-table :data="posts" style="width: 100%" v-loading="loading">
      <el-table-column prop="title" label="标题" min-width="250">
        <template #default="{ row }">
          <span class="post-title">{{ row.title }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="category.name" label="分类" width="100" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 'PUBLISHED' ? 'success' : 'info'">
            {{ row.status === 'PUBLISHED' ? '已发布' : '草稿' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="创建时间" width="180">
        <template #default="{ row }">
          {{ formatDate(row.createdAt) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180">
        <template #default="{ row }">
          <el-button size="small" @click="$router.push(`/admin/posts/${row.id}/edit`)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <div class="pagination" v-if="totalPages > 1">
      <el-pagination
        background
        layout="prev, pager, next"
        :total="totalElements"
        :page-size="size"
        :current-page="page + 1"
        @current-change="handlePageChange"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAdminPosts, deletePost } from '../../api/post'
import { ElMessage, ElMessageBox } from 'element-plus'

const posts = ref([])
const loading = ref(true)
const page = ref(0)
const size = 10
const totalPages = ref(0)
const totalElements = ref(0)

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`
}

async function fetchPosts() {
  loading.value = true
  try {
    const res = await getAdminPosts({ page: page.value, size })
    posts.value = res.data.content
    totalPages.value = res.data.totalPages
    totalElements.value = res.data.totalElements
  } finally {
    loading.value = false
  }
}

async function handleDelete(id) {
  try {
    await ElMessageBox.confirm('确定删除此文章？', '提示')
  } catch {
    return
  }
  await deletePost(id)
  ElMessage.success('删除成功')
  fetchPosts()
}

function handlePageChange(p) {
  page.value = p - 1
  fetchPosts()
}

onMounted(fetchPosts)
</script>

<style scoped>
.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
.page-header h2 {
  font-size: 20px;
  color: #1a1a1a;
}
.post-title {
  font-weight: 500;
}
.pagination {
  margin-top: 20px;
  text-align: center;
}
</style>
