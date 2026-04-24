<template>
  <div class="layout">
    <NavHeader />
    <main class="main container">
      <div class="content">
        <h1 class="page-title">分类：{{ categoryName }}</h1>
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
          该分类暂无文章
        </div>
      </div>
    </main>
    <FooterBar />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import NavHeader from '../../components/front/NavHeader.vue'
import FooterBar from '../../components/front/FooterBar.vue'
import PostCard from '../../components/front/PostCard.vue'
import { getPostsByCategory } from '../../api/post'
import { getCategories } from '../../api/category'

const route = useRoute()
const posts = ref([])
const loading = ref(true)
const page = ref(0)
const size = 10
const totalPages = ref(0)
const totalElements = ref(0)
const categoryName = ref('')

async function fetchPosts() {
  loading.value = true
  try {
    const res = await getPostsByCategory(route.params.slug, { page: page.value, size })
    posts.value = res.data.content
    totalPages.value = res.data.totalPages
    totalElements.value = res.data.totalElements
  } finally {
    loading.value = false
  }
}

async function fetchCategoryName() {
  const res = await getCategories()
  const cat = res.data.find(c => c.slug === route.params.slug)
  if (cat) categoryName.value = cat.name
}

function handlePageChange(p) {
  page.value = p - 1
  window.scrollTo(0, 0)
  fetchPosts()
}

onMounted(() => {
  fetchPosts()
  fetchCategoryName()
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
  padding-top: 30px;
  padding-bottom: 30px;
}
.container {
  max-width: 800px;
  margin: 0 auto;
  padding: 0 20px;
  width: 100%;
}
.page-title {
  font-size: 22px;
  margin-bottom: 20px;
  color: #1a1a1a;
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
</style>
