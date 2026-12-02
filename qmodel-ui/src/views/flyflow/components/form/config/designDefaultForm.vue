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
import {defineProps} from 'vue'
import {Calendar} from "@element-plus/icons-vue";
import {isNotBlank} from "../../../utils/objutil";

let props = defineProps({



	icon: {
		type: Object, default: () => {

		}
	},
	form: {
		type: Object, default: () => {

		}
	},
	height:{
		type:Number,default:34
	}


});
</script>

<template>
<div style="border: 1px solid #D9D9D9;border-radius: 2px;background-color: #fff;color: #ababb2;padding-left: 10px;"
:style="{height:height+'px'}"
>

	<template v-if="isNotBlank(icon)">
	  <el-button size="small" text  :icon="$icon[icon]"
		>
<!--			{{ element.name }}-->
				{{!form?'':form.placeholder}}
                  </el-button>



	</template>
	<template v-else>
		{{!form?'':form.placeholder}}
	</template>
</div>
</template>

<style scoped lang="less">

</style>
