<template>
  <article class="post-card">
    <router-link :to="`/post/${post.slug}`" class="post-link">
      <h2 class="post-title">{{ post.title }}</h2>
      <div class="post-meta">
        <span v-if="post.category" class="category">{{ post.category.name }}</span>
        <span class="date">{{ formatDate(post.createdAt) }}</span>
      </div>
      <p class="post-summary">{{ post.summary || post.content?.slice(0, 200) }}</p>
    </router-link>
  </article>
</template>

<script setup>
defineProps({
  post: { type: Object, required: true }
})

function formatDate(dateStr) {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}-${String(d.getDate()).padStart(2,'0')}`
}
</script>

<style scoped>
.post-card {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  margin-bottom: 20px;
  transition: box-shadow 0.2s;
}
.post-card:hover {
  box-shadow: 0 4px 16px rgba(0,0,0,0.08);
}
.post-link {
  display: block;
}
.post-title {
  font-size: 20px;
  color: #1a1a1a;
  margin-bottom: 10px;
}
.post-title:hover {
  color: #409eff;
}
.post-meta {
  font-size: 13px;
  color: #999;
  margin-bottom: 12px;
  display: flex;
  gap: 12px;
}
.category {
  color: #409eff;
}
.post-summary {
  font-size: 14px;
  color: #666;
  line-height: 1.7;
}
</style>
