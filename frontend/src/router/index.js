import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  // Frontend routes
  {
    path: '/',
    component: () => import('../views/front/Home.vue')
  },
  {
    path: '/post/:slug',
    component: () => import('../views/front/PostDetail.vue')
  },
  {
    path: '/category/:slug',
    component: () => import('../views/front/CategoryPosts.vue')
  },
  {
    path: '/about',
    component: () => import('../views/front/About.vue')
  },
  // Admin routes
  {
    path: '/admin/login',
    component: () => import('../views/admin/Login.vue')
  },
  {
    path: '/admin',
    component: () => import('../components/admin/AdminLayout.vue'),
    meta: { requiresAuth: true },
    redirect: '/admin/dashboard',
    children: [
      {
        path: 'dashboard',
        component: () => import('../views/admin/Dashboard.vue')
      },
      {
        path: 'posts',
        component: () => import('../views/admin/PostList.vue')
      },
      {
        path: 'posts/create',
        component: () => import('../views/admin/PostEdit.vue')
      },
      {
        path: 'posts/:id/edit',
        component: () => import('../views/admin/PostEdit.vue')
      },
      {
        path: 'categories',
        component: () => import('../views/admin/CategoryList.vue')
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.meta.requiresAuth && !token) {
    next('/admin/login')
  } else {
    next()
  }
})

export default router
