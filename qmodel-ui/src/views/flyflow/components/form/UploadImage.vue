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
  <div>

      <multi-upload 	 v-if="mode==='D'"
					  :disabled="true"/>
<!--		<template v-else-if="form.perm === 'R'">-->
<!--			<template v-for="item in form.props.value">-->
<!--				<el-image-->
<!--						style="width: 100px; height: 100px"-->
<!--						:src="item.url"-->
<!--						:zoom-rate="1.2"-->
<!--						:max-scale="7"-->
<!--						:min-scale="0.2"-->
<!--						:preview-src-list="form.props.value.map(res=>res.url)"-->
<!--						:initial-index="4"-->
<!--						fit="cover"-->
<!--				/>-->
<!--			</template>-->

<!--		</template>-->
      <multi-upload v-else
					v-model="form.props.value"
										:limit="form.props.max"
										:maxSize="form.props.maxSize"
					:disabled="form.perm === 'R'"
			/>
  </div>
</template>
<script lang="ts" setup>
import MultiUpload from "../Upload/MultiUpload.vue";

import {defineExpose} from "vue";

let props = defineProps({

	mode:{
		type:String,
		default:'D'
	},


	form: {
		type: Object, default: () => {

		}
	}

});





</script>
<style scoped lang="less">

</style>
