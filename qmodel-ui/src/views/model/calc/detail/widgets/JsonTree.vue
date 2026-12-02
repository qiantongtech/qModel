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
  <div class="json-tree">
    <JsonNode :data="data" node-key="" :depth="0" />
  </div>
</template>

<script setup name="JsonTree">
import { ref, watch, provide } from 'vue';
import JsonNode from './JsonNode.vue';

const props = defineProps({
  data: {
    type: [Object, Array, String, Number, Boolean],
    default: null
  },
  defaultExpanded: {
    type: Boolean,
    default: true
  }
});

const expandedKeys = ref(new Set());

function isExpandable(value) {
  return value !== null && (Array.isArray(value) || typeof value === 'object');
}

function collectKeys(value, prefix) {
  const keys = new Set();
  if (!isExpandable(value)) return keys;
  keys.add(prefix);
  if (Array.isArray(value)) {
    value.forEach((item, index) => {
      const childKey = `${prefix}[${index}]`;
      const childKeys = collectKeys(item, childKey);
      childKeys.forEach((k) => keys.add(k));
    });
  } else {
    Object.keys(value).forEach((k) => {
      const childKey = prefix ? `${prefix}.${k}` : k;
      const childKeys = collectKeys(value[k], childKey);
      childKeys.forEach((key) => keys.add(key));
    });
  }
  return keys;
}

function expandAll() {
  expandedKeys.value = collectKeys(props.data, '');
}

function collapseAll() {
  expandedKeys.value = new Set();
}

provide('jsonTreeExpandedKeys', expandedKeys);
provide('jsonTreeToggle', (key) => {
  if (expandedKeys.value.has(key)) {
    expandedKeys.value.delete(key);
  } else {
    expandedKeys.value.add(key);
  }
});

watch(
  () => props.data,
  (newData) => {
    if (props.defaultExpanded) {
      expandedKeys.value = collectKeys(newData, '');
    } else {
      expandedKeys.value = new Set();
    }
  },
  { immediate: true, deep: true }
);

defineExpose({
  expandAll,
  collapseAll
});
</script>

<style lang="scss" scoped>
.json-tree {
  font-family: "Consolas", "Monaco", "Courier New", monospace;
  font-size: 14px;
  line-height: 1.8;
  color: #1f2328;
  overflow: auto;
}
</style>
