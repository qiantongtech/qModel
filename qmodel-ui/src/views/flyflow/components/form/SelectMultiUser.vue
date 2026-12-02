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

      <el-button
			  v-if="mode==='D'"
			  :disabled="true"
								 circle
		:icon="$icon['Plus']"

	  ></el-button>

		<select-show v-else
				 :disabled="form.perm === 'R'" v-model:orgList="form.props.value" type="user" :multiple="form.props.multi" :disable-user="disableUserIdList"></select-show>

  </div>
</template>
<script lang="ts" setup>
import selectShow from "../orgselect/selectAndShow.vue";
import {computed, defineExpose} from "vue";
import {useUserStore} from "../../stores/user";



const userStore = useUserStore();

const currentUserId = computed(() => {
	return userStore.userId;
})


//禁止选择的用户id
const disableUserIdList=computed(()=>{
	let self = props.form.props.self;
	//不能选择自己
	if(!self){
		return [currentUserId.value];
	}else{
		return [];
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

onMounted(()=>{
})



</script>
<style scoped lang="less"></style>
