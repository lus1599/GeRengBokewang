<template>
  <div class="dashboard">
    <el-row :gutter="20">
      <el-col :span="8">
        <el-card class="stat-card">
          <div class="stat-value">{{ stats.publishedCount }}</div>
          <div class="stat-label">已发布文章</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card">
          <div class="stat-value">{{ stats.draftCount }}</div>
          <div class="stat-label">草稿</div>
        </el-card>
      </el-col>
      <el-col :span="8">
        <el-card class="stat-card">
          <div class="stat-value">{{ stats.categoryCount }}</div>
          <div class="stat-label">分类</div>
        </el-card>
      </el-col>
    </el-row>
    <el-card class="welcome-card">
      <h2>欢迎回来，{{ nickname }}</h2>
      <p>这里是李陆生博客的后台管理系统。</p>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useAuthStore } from '../../stores/auth'
import request from '../../api/request'

const auth = useAuthStore()
const nickname = computed(() => auth.nickname || auth.username)
const stats = ref({
  publishedCount: 0,
  draftCount: 0,
  categoryCount: 0
})

onMounted(async () => {
  const res = await request.get('/admin/dashboard')
  stats.value = res.data
})
</script>

<style scoped>
.dashboard {
  max-width: 1000px;
  margin: 0 auto;
}
.stat-card {
  text-align: center;
  margin-bottom: 20px;
}
.stat-value {
  font-size: 36px;
  font-weight: 700;
  color: #409eff;
}
.stat-label {
  font-size: 14px;
  color: #999;
  margin-top: 8px;
}
.welcome-card {
  margin-top: 20px;
}
.welcome-card h2 {
  font-size: 20px;
  margin-bottom: 8px;
}
.welcome-card p {
  color: #666;
}
</style>
