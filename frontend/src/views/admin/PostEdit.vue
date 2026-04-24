<template>
  <div class="post-edit">
    <h2 class="page-title">{{ isEdit ? '编辑文章' : '写文章' }}</h2>
    <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
      <el-form-item label="标题" prop="title">
        <el-input v-model="form.title" placeholder="请输入文章标题" size="large" />
      </el-form-item>

      <el-row :gutter="20">
        <el-col :span="8">
          <el-form-item label="分类" prop="categoryId">
            <el-select v-model="form.categoryId" placeholder="选择分类" style="width:100%">
              <el-option v-for="cat in categories" :key="cat.id" :label="cat.name" :value="cat.id" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="标签">
            <el-select v-model="form.tagIds" placeholder="选择标签" multiple style="width:100%">
              <el-option v-for="tag in tags" :key="tag.id" :label="tag.name" :value="tag.id" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="8">
          <el-form-item label="状态">
            <el-switch
              v-model="isPublished"
              active-text="发布"
              inactive-text="草稿"
            />
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="摘要">
        <el-input v-model="form.summary" type="textarea" :rows="2" placeholder="文章摘要（可选）" />
      </el-form-item>

      <el-form-item label="内容" prop="content">
        <MarkdownEditor v-model="form.content" />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" size="large" :loading="saving" @click="handleSave">
          {{ isEdit ? '更新' : '发布' }}
        </el-button>
        <el-button size="large" @click="$router.push('/admin/posts')">取消</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getAdminPost, createPost, updatePost } from '../../api/post'
import { getAdminCategories } from '../../api/category'
import { getAdminTags } from '../../api/tag'
import { ElMessage } from 'element-plus'
import MarkdownEditor from '../../components/admin/MarkdownEditor.vue'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)
const saving = ref(false)
const categories = ref([])
const tags = ref([])

const isEdit = computed(() => !!route.params.id)

const form = reactive({
  title: '',
  content: '',
  summary: '',
  categoryId: null,
  tagIds: [],
  status: 'DRAFT'
})

const isPublished = computed({
  get: () => form.status === 'PUBLISHED',
  set: (val) => { form.status = val ? 'PUBLISHED' : 'DRAFT' }
})

const rules = {
  title: [{ required: true, message: '请输入文章标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入文章内容', trigger: 'blur' }]
}

async function fetchData() {
  const [catRes, tagRes] = await Promise.all([
    getAdminCategories(),
    getAdminTags()
  ])
  categories.value = catRes.data
  tags.value = tagRes.data

  if (isEdit.value) {
    const res = await getAdminPost(route.params.id)
    const post = res.data
    form.title = post.title
    form.content = post.content || ''
    form.summary = post.summary || ''
    form.categoryId = post.category?.id || null
    form.tagIds = post.tags?.map(t => t.id) || []
    form.status = post.status
  }
}

async function handleSave() {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  saving.value = true
  try {
    if (isEdit.value) {
      await updatePost(route.params.id, form)
      ElMessage.success('更新成功')
    } else {
      await createPost(form)
      ElMessage.success('发布成功')
    }
    router.push('/admin/posts')
  } finally {
    saving.value = false
  }
}

onMounted(fetchData)
</script>

<style scoped>
.post-edit {
  max-width: 1000px;
  margin: 0 auto;
}
.page-title {
  font-size: 20px;
  color: #1a1a1a;
  margin-bottom: 20px;
}
</style>
