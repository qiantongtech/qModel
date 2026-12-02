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
});

import {useFlowStore} from "../../../stores/flow";

let flowStore = useFlowStore();


import {getCurrentConfig} from "../../../utils/objutil";

var config = computed(() => {

	return getCurrentConfig(props.id);
});
var isInLayout=computed(()=>{
	let step2 = flowStore.step2;
	var idObjList = step2.filter(res => res.id === props.id);
	if (idObjList.length > 0) {
		return false
	}

	return true;
})

import ValueCom from './components/value/Money.vue'

</script>

<template>
	<div v-if="config">

	  <el-form-item label="格式">
		  <el-checkbox v-model="config.props.showChinese" label="显示大写数字" />
<!--		  <el-checkbox v-model="config.props.showThousandSymbol" label="显示千位分隔符" />-->
	  </el-form-item>
		<el-form-item label="统计总数" v-if="isInLayout">
			<el-switch
					v-model="config.props.sum"
					size="large"
					active-text="开启"
					inactive-text="关闭"
			/>

		</el-form-item>
		<el-form-item label="最小值">
			<el-input-number v-model="config.props.min" style="width: 100%" controls-position="right" :min="1"
							 :max="100000000000000"/>
		</el-form-item>
		<el-form-item label="最大值">
			<el-input-number v-model="config.props.max" style="width: 100%" controls-position="right" :min="1"
							 :max="100000000000000"/>

		</el-form-item>
		<el-form-item label="小数位数">
			<el-input-number :step="1" step-strictly v-model="config.props.radixNum" style="width: 100%"
							 controls-position="right" :min="0"
					   value-on-clear="min"

					   :max="10"/>

		</el-form-item>

		<el-form-item label="默认值">
      <value-com :id="id" :value-config="config.props"></value-com>

    </el-form-item>
	</div>
</template>

<style scoped lang="less">

</style>
