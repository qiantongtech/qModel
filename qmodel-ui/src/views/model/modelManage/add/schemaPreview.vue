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
  <div class="schema-preview">
    <SchemaNode
      :schema="schema"
      name="root"
      :required="true"
      :editable="editable"
      @update-default="(payload) => emit('updateDefault', payload)"
    />
  </div>
</template>

<script setup name="SchemaPreview">
import SchemaNode from './schemaNode.vue'

defineProps({
  schema: {
    type: Object,
    required: true
  },
  // 是否允许在预览树中编辑参数默认值
  editable: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['updateDefault'])
</script>

<style lang="scss" scoped>
.schema-preview {
  font-family: 'Consolas', 'Monaco', 'PingFang SC', sans-serif;
  font-size: 14px;
}
</style>
