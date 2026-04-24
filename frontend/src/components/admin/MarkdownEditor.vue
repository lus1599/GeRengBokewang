<template>
  <div class="markdown-editor">
    <div class="editor-toolbar">
      <el-button size="small" :type="mode === 'edit' ? 'primary' : ''" @click="mode = 'edit'">编辑</el-button>
      <el-button size="small" :type="mode === 'preview' ? 'primary' : ''" @click="mode = 'preview'">预览</el-button>
    </div>
    <div class="editor-body">
      <textarea
        v-if="mode === 'edit'"
        :value="modelValue"
        @input="$emit('update:modelValue', $event.target.value)"
        class="editor-textarea"
        placeholder="请使用 Markdown 语法编写内容..."
      />
      <div v-else class="editor-preview markdown-body" v-html="rendered"></div>
    </div>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { marked } from 'marked'

const props = defineProps({
  modelValue: { type: String, default: '' }
})
defineEmits(['update:modelValue'])

const mode = ref('edit')
const rendered = computed(() => marked(props.modelValue || ''))
</script>

<style scoped>
.markdown-editor {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
}
.editor-toolbar {
  padding: 8px;
  border-bottom: 1px solid #dcdfe6;
  background: #f5f7fa;
}
.editor-textarea {
  width: 100%;
  min-height: 400px;
  padding: 16px;
  border: none;
  outline: none;
  font-size: 14px;
  font-family: 'Courier New', monospace;
  line-height: 1.6;
  resize: vertical;
}
.editor-preview {
  min-height: 400px;
  padding: 16px;
}
.editor-preview :deep(h1),
.editor-preview :deep(h2),
.editor-preview :deep(h3) {
  margin-top: 20px;
  margin-bottom: 10px;
}
.editor-preview :deep(p) {
  margin-bottom: 14px;
  line-height: 1.8;
}
.editor-preview :deep(code) {
  background: #f0f0f0;
  padding: 2px 6px;
  border-radius: 3px;
}
.editor-preview :deep(pre) {
  background: #f5f5f5;
  padding: 14px;
  border-radius: 4px;
  overflow-x: auto;
}
.editor-preview :deep(pre code) {
  background: none;
  padding: 0;
}
.editor-preview :deep(blockquote) {
  border-left: 4px solid #409eff;
  padding-left: 14px;
  color: #666;
  margin: 14px 0;
}
</style>
