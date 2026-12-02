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


		<template 	v-if="mode==='D'">
			<design-default-form :form="form" :height="68"></design-default-form>
		</template>
<!--		<template v-else-if="form.perm === 'R'">-->
<!--			{{form.props.value}}-->
<!--		</template>-->
			<el-input v-else
				type="textarea"
				:resize="(form.perm === 'R') ? 'none' : 'vertical'"

					  v-model="form.props.value"
					  :disabled="form.perm === 'R'"
					  :placeholder="form.placeholder"
			/>
	</div>
</template>
<script lang="ts" setup>

import DesignDefaultForm from "./config/designDefaultForm.vue";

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
import * as util from '../../utils/objutil'

import {defineExpose} from "vue";



</script>
<style scoped lang="less"></style>
