<template>
  <div class="admin-layout">
    <el-container style="min-height: 100vh">
      <el-aside width="220px" class="sidebar">
        <div class="sidebar-header">李陆生博客</div>
        <el-menu
          :default-active="activeMenu"
          router
          background-color="#1e1e2d"
          text-color="#a2a3b7"
          active-text-color="#fff"
        >
          <el-menu-item index="/admin/dashboard">
            <el-icon><DataBoard /></el-icon>
            <span>仪表盘</span>
          </el-menu-item>
          <el-menu-item index="/admin/posts">
            <el-icon><Document /></el-icon>
            <span>文章管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/categories">
            <el-icon><Folder /></el-icon>
            <span>分类管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-container>
        <el-header class="admin-header">
          <div class="header-right">
            <span class="user-info">{{ nickname }}</span>
            <el-button type="danger" size="small" @click="handleLogout">退出</el-button>
          </div>
        </el-header>
        <el-main class="admin-main">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '../../stores/auth'
import { DataBoard, Document, Folder } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const auth = useAuthStore()

const nickname = computed(() => auth.nickname || auth.username)
const activeMenu = computed(() => route.path)

function handleLogout() {
  auth.logout()
  router.push('/admin/login')
}
</script>

<style scoped>
.sidebar {
  background: #1e1e2d;
  overflow-y: auto;
}
.sidebar-header {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 18px;
  font-weight: 600;
  border-bottom: 1px solid rgba(255,255,255,0.1);
}
.admin-header {
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: flex-end;
  border-bottom: 1px solid #eee;
  height: 60px;
  padding: 0 20px;
}
.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}
.user-info {
  color: #333;
  font-size: 14px;
}
.admin-main {
  background: #f0f2f5;
  min-height: calc(100vh - 60px);
}
</style>
