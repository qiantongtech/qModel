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
import {computed, defineExpose,ref} from "vue";

let props = defineProps({
	id: {
		type: String,
		default: "",
	},
});

import {getCurrentConfig} from "../../../utils/objutil";

var config = computed(() => {

	return getCurrentConfig(props.id);
});

var defaultValue = computed({
	get: () => {
		return (config.value.props.value);
	},
	set: (s: any[]) => {
		config.value.props.value = s
	},
});


//校验
const validate = () => {
	return true;
};
defineExpose({validate});

import ValueCom from './components/value/SelectMultiUser.vue'

</script>

<template>
	<div v-if="config">


		<el-form-item label="选择范围">
			<el-checkbox
					v-model="config.props.self"
					:disabled="defaultValue.length > 0"
					label="可选自己"
			/>

		</el-form-item>
		<el-form-item label="默认值">

					<value-com :id="id" :value-config="config.props"></value-com>


		</el-form-item>
	</div>
</template>

<style scoped lang="less"></style>
