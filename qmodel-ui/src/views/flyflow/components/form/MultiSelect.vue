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
			<design-default-form :form="form"></design-default-form>
		</template>
<!--		<template v-else-if="form.perm === 'R'">-->
<!--			{{form.props.value?.length>=1?form.props.value.map(res=>res.value).join('；'):''}}-->
<!--		</template>-->
			<el-select v-else style="width: 100%"
				 multiple
								 filterable
				 collapse-tags
				 collapse-tags-tooltip
					   v-model="formValue"
					   :disabled="form.perm === 'R'"
					   :placeholder="form.placeholder"
					   size="large"
			>
				<el-option
						v-for="item in form.props.options"
						:key="item.key"
						:label="item.value"
						:value="item.key"
				/>
			</el-select>

	</div>
</template>
<script lang="ts" setup>
import {defineExpose,computed} from "vue";
import DesignDefaultForm from "./config/designDefaultForm.vue";

var formValue = computed({
	get() {
		let value = props.form.props.value;
	  return (value&&value.length>0)?(value.map(res=>res.key)):undefined;

  },
	set(t) {
		let filterElement = props.form.props.options.filter(res=>t.indexOf(res.key)>=0);
		props.form.props.value = filterElement
	}
})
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
<style scoped lang="less"></style>
