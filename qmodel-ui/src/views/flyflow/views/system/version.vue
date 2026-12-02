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
import {ref, getCurrentInstance, onMounted, watch} from 'vue'

import {setWebVersion,getWebVersion} from '../../api/base/index'

const version = ref('')
const onSubmit=()=>{
		setWebVersion(version.value).then(res=>{
		ElMessage.success("提交成功！");

		})
}

onMounted(()=>{
	getWebVersion().then(res=>{
			version.value=res.data;
	})
})

</script>

<template>
<div style="width: 300px;">
	<el-form  label-width="120px" >
		<el-form-item label="前端版本号">
			<el-input v-model="version" placeholder="2.0.8" />
		</el-form-item>
	  <el-form-item>
		  <el-button type="primary" @click="onSubmit">提交</el-button>

	  </el-form-item>
	</el-form>
</div>
</template>

<style scoped lang="less">

</style>
