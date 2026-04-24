<template>
  <div class="layout">
    <NavHeader />
    <main class="main container">
      <div class="content">
        <h1 class="page-title">最新文章</h1>
        <PostCard v-for="post in posts" :key="post.id" :post="post" />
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
        <div v-if="!loading && posts.length === 0" class="empty">
          暂无文章
        </div>
      </div>
      <aside class="sidebar">
        <div class="sidebar-card">
          <h3>分类</h3>
          <ul class="category-list">
            <li v-for="cat in categories" :key="cat.id">
              <router-link :to="`/category/${cat.slug}`">{{ cat.name }}</router-link>
            </li>
          </ul>
        </div>
      </aside>
    </main>
    <FooterBar />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import NavHeader from '../../components/front/NavHeader.vue'
import FooterBar from '../../components/front/FooterBar.vue'
import PostCard from '../../components/front/PostCard.vue'
import { getPosts } from '../../api/post'
import { getCategories } from '../../api/category'

const posts = ref([])
const categories = ref([])
const loading = ref(true)
const page = ref(0)
const size = 10
const totalPages = ref(0)
const totalElements = ref(0)

async function fetchPosts() {
  loading.value = true
  try {
    const res = await getPosts({ page: page.value, size })
    posts.value = res.data.content
    totalPages.value = res.data.totalPages
    totalElements.value = res.data.totalElements
  } finally {
    loading.value = false
  }
}

async function fetchCategories() {
  const res = await getCategories()
  categories.value = res.data
}

function handlePageChange(p) {
  page.value = p - 1
  window.scrollTo(0, 0)
  fetchPosts()
}

onMounted(() => {
  fetchPosts()
  fetchCategories()
})
</script>

<style scoped>
.layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.main {
  flex: 1;
  display: flex;
  gap: 30px;
  padding-top: 30px;
  padding-bottom: 30px;
}
.container {
  max-width: 1100px;
  margin: 0 auto;
  padding: 0 20px;
  width: 100%;
}
.content {
  flex: 1;
  min-width: 0;
}
.sidebar {
  width: 260px;
  flex-shrink: 0;
}
.page-title {
  font-size: 22px;
  margin-bottom: 20px;
  color: #1a1a1a;
}
.sidebar-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px;
}
.sidebar-card h3 {
  font-size: 16px;
  margin-bottom: 12px;
  color: #333;
}
.category-list {
  list-style: none;
}
.category-list li {
  padding: 8px 0;
  border-bottom: 1px solid #f0f0f0;
}
.category-list li:last-child {
  border-bottom: none;
}
.category-list a {
  color: #666;
  font-size: 14px;
}
.category-list a:hover {
  color: #409eff;
}
.pagination {
  margin-top: 20px;
  text-align: center;
}
.empty {
  text-align: center;
  color: #999;
  padding: 60px 0;
  font-size: 16px;
}
@media (max-width: 768px) {
  .main {
    flex-direction: column;
  }
  .sidebar {
    width: 100%;
  }
}
</style>
