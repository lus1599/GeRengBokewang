<template>
  <header class="header">
    <div class="container">
      <router-link to="/" class="logo">李陆生</router-link>
      <nav class="nav">
        <router-link to="/" class="nav-link">首页</router-link>
        <router-link to="/about" class="nav-link">关于</router-link>
      </nav>
    </div>
  </header>
</template>

<style scoped>
.header {
  background: #fff;
  box-shadow: 0 2px 8px rgba(0,0,0,0.06);
  position: sticky;
  top: 0;
  z-index: 100;
}
.container {
  max-width: 1100px;
  margin: 0 auto;
  padding: 0 20px;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}
.logo {
  font-size: 22px;
  font-weight: 700;
  color: #409eff;
}
.nav {
  display: flex;
  gap: 24px;
}
.nav-link {
  color: #666;
  font-size: 15px;
  transition: color 0.2s;
}
.nav-link:hover,
.nav-link.router-link-active {
  color: #409eff;
}
</style>
