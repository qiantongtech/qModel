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
  },
	showStyle:{
		type:Number,
		default:1
	}
});
import selectShow from "../../../../orgselect/selectAndShow.vue";
import {useUserStore} from "../../../../../stores/user";

var defaultValue = computed({
  get: () => {
		let value = props.valueConfig.value;
		return value?value:[];
  },
  set: (s: any[]) => {
    props.valueConfig.value = s
  },
});

</script>

<template>
	<div>

  <select-show
			:showStyle="showStyle" placeholder="请选择用户"
      :disabled="false" v-model:orgList="defaultValue" type="user" :multiple="true"
      ></select-show>
	</div>
</template>

<style scoped lang="less">

</style>
