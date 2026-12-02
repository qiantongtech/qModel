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
import {computed} from "vue";
import {useFlowStore} from "../../../stores/flow";

let props = defineProps({


	formPerm: {
		type: Object, default: () => {

		}
	},
	hideKey: {
		type: Array, default: () => []
	}

});
let flowStore = useFlowStore();

const step2FormList = computed(() => {
	let step2 = flowStore.step2;

	return step2;
})
</script>

<template>
	<div>

		<div style="display: flex;flex-direction: row;background-color: var(--el-fill-color-light)" effect="dark">

			<div class="f1">表单字段</div>
			<div class="f2">只读</div>
			<div class="f3" >编辑</div>
			<div class="f4">隐藏</div>
		</div>

		<div v-if="step2FormList.length==0">
			<el-empty description="暂无表单"/>
		</div>
		<template v-for="item in step2FormList">

			<div style="display: flex;flex-direction: row;">

				<div class="f1">
					<span>{{ item.name }}</span>
			<span v-if="item.required" style="color: #c75450"> * </span>
		</div>

				<el-radio-group v-model="formPerm[item.id]" size="large">
					<div class="f2">
						<el-radio    size="large" label="R"><span></span></el-radio>
					</div>
					<div class="f3"  >
						<el-radio :disabled="!(hideKey.length==0||hideKey.indexOf('E')<0)" size="large" label="E"><span></span></el-radio>
					</div>
					<div class="f4">
						<el-radio size="large" label="H"><span></span></el-radio>
					</div>
				</el-radio-group>


			</div>

		</template>

	</div>
</template>

<style scoped lang="less">

@width2: 80px;
@width3: 80px;
@width4: 80px;

.f1 {
	width: calc(100% - @width2 - @width3 - @width4);
	padding: 10px;
}

.f2 {
	width: @width2;
	padding: 10px;

}

.f3 {
	width: @width3;
	padding: 10px;

}

.f4 {
	width: @width4;
	padding: 10px;

}
</style>
