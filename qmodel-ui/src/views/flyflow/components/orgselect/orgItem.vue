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
	<div  >
		<div class="org-item" v-for="(item, index) in data" :key="item.id">
			<div class="img">
			<img src="../../assets/images/org.png" alt="">
		</div>
	  <el-tag
			 style=" margin-right: 5px;margin-top: 5px;"

			:hit="item.containChildrenDept"
	  :closable="!disabled" @close="removeItem(index,item.id,item.type)"
	  :type="item.type==='dept'?'primary':(item.type==='user'?'danger':'success')" size="large"
	  >
		  {{ item.name }}
	  </el-tag>
		</div>
	</div>
</template>

<script setup>

let emits = defineEmits(['update:data'])

let props = defineProps({

	data: {
		type: Array,
		default: () => []
	},
	disabled: {
		type: Boolean,
		default: false
	}

});

const  removeItem = (index,id,type) =>{

	emits("update:data",props.data.filter(res=>!(res.id===id&&res.type===type)))
}

</script>
<style lang="less" scoped>
.org-item{
	display: flex;
	flex-direction: column;
	align-items: center;

	::v-deep(.el-tag){
		background: none !important;
		margin-top: 0px !important;

		.el-tag__close,
		.el-tag__content {
			color: #000 !important;
		}

		.el-tag__close{
			margin-left: 4px !important;
		}

		.el-tag__close:hover{
			background-color: transparent !important;
		}
	}




}


.img{
	width: 46px;
	height: 46px;
	background-color: #2666FB;
	display: flex;
	justify-content: center;
	align-items: center;
	border-radius: 50%;
	img{
		display: block;
		width: 22px;
	}
}
</style>
