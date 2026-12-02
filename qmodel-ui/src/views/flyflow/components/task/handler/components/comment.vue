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

import {ref} from 'vue'

let props = defineProps({

	content: {
		type: Object,
		dafault: () => {
		}
	},


});


import MultiUpload from "../../../Upload/MultiUpload.vue";
import MultiUploadFile from "../../../Upload/MultiUploadFile.vue";


</script>

<template>

	<div>
		<el-input

				v-model="content.approveDesc"
				type="textarea"
				maxlength="100"
				:rows="5"
				placeholder="审核意见"
				show-word-limit/>

		<div style="margin-top: 10px;text-align: left">
			<div style="font-size: 12px;margin-bottom: 10px;">添加图片</div>
			<multi-upload
					v-model="content.approveImageList"
					:limit="10"
					:maxSize="10"

			/>
		</div>

		<div style="margin-top: 10px;text-align: left">
			<div style="font-size: 12px;margin-bottom: 10px;">添加文件</div>
		<multi-upload-file
						   v-model="content.approveFileList"
		/>
		</div>


	</div>
</template>

<style scoped lang="less">

</style>
