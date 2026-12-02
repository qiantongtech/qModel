<!--
  This file is part of qModel.

  Copyright (c) 2025-present Jiangsu Qiantong Technology Co., Ltd.

  Use, reproduction, modification, and distribution of this file are
  subject to the terms of the LICENSE file in the project root directory.

  For both commercial and non-commercial use, you must comply with the
  requirements in LICENSE to retain the qModel logo, copyright notices,
  license notices, and attribution information. Any removal, concealment,
  obscuring, replacement, or modification of such marks or notices requires
  a separate commercial license obtained in advance from
  Jiangsu Qiantong Technology Co., Ltd.

  When reproducing, modifying, or distributing this file or derivative
  source code, you must retain this file header notice in its entirety.

  This notice is a summary of the license terms. The LICENSE file governs
  the specific rights and obligations.

  Commercial licensing inquiries: `https://docs.qmodel.tech/business/policy.html`
-->

<template>
  <div class="base64-widget">
    <template v-if="imageList.length > 0">
      <div
        v-for="(src, index) in imageList"
        :key="index"
        class="image-preview"
        :class="{ 'image-error': loadErrors[index] }"
        @click="openPreview(index)"
      >
        <el-empty
          v-if="loadErrors[index]"
          description="图片无法解析，请检查 Base64 数据"
          :image-size="60"
        />
        <img v-else :src="src" alt="Base64 图片" @error="handleImageError(index)" />
      </div>
    </template>
    <el-empty v-else :description="emptyDesc" :image-size="60" />
    <el-image-viewer
      v-if="previewVisible"
      @close="previewVisible = false"
      :url-list="imageList"
      :initial-index="previewIndex"
    />
  </div>
</template>

<script setup name="Base64Widget">
import { computed, ref, watch } from 'vue';
import { ElMessage } from 'element-plus';

const props = defineProps({
  data: {
    type: Object,
    default: () => ({})
  },
  value: {
    type: [String, Array],
    default: ''
  }
});

function normalizeSrc(val) {
  if (!val || typeof val !== 'string') return '';
  const v = val.trim();
  if (v.startsWith('data:image')) {
    return v;
  }
  return `data:image/png;base64,${v}`;
}

const imageList = computed(() => {
  if (!props.value) return [];
  if (typeof props.value === 'string') {
    const src = normalizeSrc(props.value);
    return src ? [src] : [];
  }
  if (Array.isArray(props.value)) {
    return props.value
      .map((item) => normalizeSrc(item))
      .filter((src) => src);
  }
  return [];
});

const previewVisible = ref(false);
const previewIndex = ref(0);
const loadErrors = ref([]);

watch(
  () => imageList.value,
  () => {
    loadErrors.value = [];
  }
);

function handleImageError(index) {
  loadErrors.value[index] = true;
}

function openPreview(index) {
  if (loadErrors.value[index]) return;
  previewIndex.value = index;
  previewVisible.value = true;
}

const emptyDesc = computed(() => {
  if (!props.value || (Array.isArray(props.value) && props.value.length === 0)) {
    return '未获取到图片数据，请检查输出结果';
  }
  return '图片数据格式错误，无法解析';
});

function exportImage() {
  if (imageList.value.length === 0) {
    ElMessage.warning('暂无图片可导出');
    return;
  }
  const title = props.data.title || 'base64-image';
  imageList.value.forEach((src, index) => {
    const link = document.createElement('a');
    link.href = src;
    link.download = imageList.value.length > 1 ? `${title}-${index + 1}.png` : `${title}.png`;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
  });
  ElMessage.success('图片导出成功');
}

defineExpose({
  exportImage,
  id: props.data?.id
});
</script>

<style lang="scss" scoped>
.base64-widget {
  width: 100%;
  min-height: 160px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-wrap: wrap;
  gap: 12px;
}

.image-preview {
  width: 100%;
  max-width: 480px;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  overflow: hidden;
  background: #f5f7fa;
  cursor: pointer;

  &.image-error {
    cursor: default;
    border: none;
    background: transparent;
  }

  img {
    display: block;
    width: 100%;
    height: auto;
    object-fit: contain;
  }
}
</style>
