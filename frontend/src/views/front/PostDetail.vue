<template>
  <div class="layout">
    <NavHeader />
    <main class="main container">
      <div class="post-detail" v-if="post">
        <h1 class="title">{{ post.title }}</h1>
        <div class="meta">
          <span v-if="post.category" class="category">{{ post.category.name }}</span>
          <span class="date">{{ formatDate(post.createdAt) }}</span>
        </div>
        <div class="content markdown-body" v-html="renderedContent"></div>
      </div>
      <div v-else-if="!loading" class="empty">文章不存在</div>
    </main>
    <FooterBar />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { marked } from 'marked'
import NavHeader from '../../components/front/NavHeader.vue'
import FooterBar from '../../components/front/FooterBar.vue'
import { getPostBySlug } from '../../api/post'

const route = useRoute()
const post = ref(null)
const loading = ref(true)

const renderedContent = computed(() => {
  if (!post.value?.content) return ''
  return marked(post.value.content)
})

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`
}

onMounted(async () => {
  try {
    const res = await getPostBySlug(route.params.slug)
    post.value = res.data
  } finally {
    loading.value = false
  }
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
.post-detail {
  background: #fff;
  border-radius: 8px;
  padding: 40px;
}
.title {
  font-size: 28px;
  color: #1a1a1a;
  margin-bottom: 16px;
}
.meta {
  font-size: 13px;
  color: #999;
  margin-bottom: 30px;
  display: flex;
  gap: 12px;
}
.category {
  color: #409eff;
}
.empty {
  text-align: center;
  color: #999;
  padding: 60px 0;
  font-size: 16px;
}
.content :deep(h1),
.content :deep(h2),
.content :deep(h3) {
  margin-top: 24px;
  margin-bottom: 12px;
  color: #1a1a1a;
}
.content :deep(p) {
  margin-bottom: 16px;
  line-height: 1.8;
  color: #333;
}
.content :deep(code) {
  background: #f5f5f5;
  padding: 2px 6px;
  border-radius: 4px;
  font-size: 14px;
}
.content :deep(pre) {
  background: #f5f5f5;
  padding: 16px;
  border-radius: 6px;
  overflow-x: auto;
  margin-bottom: 16px;
}
.content :deep(pre code) {
  background: none;
  padding: 0;
}
.content :deep(blockquote) {
  border-left: 4px solid #409eff;
  padding-left: 16px;
  color: #666;
  margin: 16px 0;
}
.content :deep(img) {
  max-width: 100%;
  border-radius: 4px;
}
@media (max-width: 768px) {
  .post-detail { padding: 20px; }
  .title { font-size: 22px; }
}
</style>
