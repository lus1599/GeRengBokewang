<template>
  <div class="layout">
    <NavHeader />
    <main class="main container">
      <div class="about-card">
        <h1>关于我</h1>
        <div class="content">
          <p>你好，我是李陆生。一名热爱技术的开发者。</p>
          <p>这个博客是我分享技术知识、生活感悟和个人思考的地方。</p>
          <p>希望通过文字能够记录成长，分享价值。</p>
        </div>
      </div>
    </main>
    <FooterBar />
  </div>
</template>

<script setup>
import NavHeader from '../../components/front/NavHeader.vue'
import FooterBar from '../../components/front/FooterBar.vue'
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
.about-card {
  background: #fff;
  border-radius: 8px;
  padding: 40px;
}
.about-card h1 {
  font-size: 24px;
  margin-bottom: 20px;
  color: #1a1a1a;
}
.content p {
  font-size: 15px;
  line-height: 1.8;
  color: #555;
  margin-bottom: 12px;
}
</style>
