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

import StartFlowUi from './startFlowUI.vue'
import {ref} from "vue";
import {FormVO} from "../../api/form/types";
import { startFlow} from "../../api/flow";


const currentOpenFlow = ref<FormVO[]>([]);

const handle = (row) => {


	currentOpenFlow.value = row;

	startProcess(row);
}

defineExpose({handle});

const startFlowUiRef = ref();


const startProcess = (f) => {
	startFlowUiRef.value.handle(f.flowId,undefined,f.processInstanceId,f.uniqueId)
}


const submitProcess = (data) => {

	startFlow(data).then(res => {
		startFlowUiRef.value.complete(res);
	})


}

</script>

<template>
	<div>

		<start-flow-ui @complete="submitProcess" ref="startFlowUiRef"></start-flow-ui>


	</div>
</template>

<style scoped lang="less">

</style>
