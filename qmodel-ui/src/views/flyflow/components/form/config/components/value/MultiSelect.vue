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

<script setup lang="ts">
import {computed, defineExpose} from "vue";

let props = defineProps({
	id: {
		type: String,
		default: "",
	}
  ,
  valueConfig:{
    type:Object,
    dafault:()=>{}
  }
});
var options = computed(() => {
  return props.valueConfig.options;
});


var formValue = computed({
  get() {
    let value = props.valueConfig.value;
    return (value&&value.length>0)?(value.map(res=>res.key)):undefined;
  },
  set(t) {
    let filterElement = options.value.filter(res=>t.indexOf(res.key)>=0);
    props.valueConfig.value = filterElement
  }
})


</script>

<template>
  <el-select
      v-model="formValue"
      multiple
      collapse-tags
      collapse-tags-tooltip
      placeholder=""
      style="width: 100%"
  >
    <el-option
        v-for="item in options"
        :key="item.key"
        :label="item.value"
        :value="item.key"
    />
  </el-select>

</template>

<style scoped lang="less">

</style>
