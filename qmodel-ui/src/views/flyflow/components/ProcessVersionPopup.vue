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

import {ref,defineExpose,defineEmits} from 'vue'
import {getListByUniqueId,setMainProcess} from "../api/flow";
import {Position} from "@element-plus/icons-vue";
const dialogTableVisible=ref(false);
const uniqueId=ref()
const show=(uid)=>{
	uniqueId.value=uid;

	handleQuery(function (){
	  dialogTableVisible.value=true

	})

}
//查询数据
function handleQuery(f){
	getListByUniqueId(uniqueId.value).then(res=>{

		gridData.value=res.data;

		if(f){
			f();
		}

	})
}

//设置主流程
function setMainProcessFunc(item){

		setMainProcess(item.flowId).then(res=>{
			handleQuery(undefined);
		})
}

const gridData=ref([])


defineExpose({show})


const emit=defineEmits(['closeDialogEvent'])

function closedEvent(){
	emit('closeDialogEvent')
}

</script>

<template>

	<el-dialog v-model="dialogTableVisible" @closed="closedEvent" title="版本管理">
			<div>
		  <el-table :data="gridData">
			  <el-table-column property="name" label="流程名称" width="200" />
		  <el-table-column label="流程版本" prop="taskCreateTime" width="100">
			  <template #default="scope">

						V:{{scope.row.version}}
			  </template>
		  </el-table-column>
		  <el-table-column label="主版本" prop="taskCreateTime" width="100">
			  <template #default="scope">
				  <el-tag v-if="!scope.row.stop" type="primary">是</el-tag>
				  <el-tag v-else type="danger">否</el-tag>


			  </template>
		  </el-table-column>
		  <el-table-column property="createTime" label="创建时间" width="200" />
		  <el-table-column width="200" fixed="right" label="操作">
			  <template #default="scope">

				  <el-button :disabled="!scope.row.stop"
						  type="primary"
						  size="small"
						  link
						  @click="setMainProcessFunc(scope.row)"
				  >
					  <el-icon ><Position/></el-icon>

					  设为主版本
				  </el-button>
				</template>
			</el-table-column>
		  </el-table>
			</div>
	  <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogTableVisible = false">关闭</el-button>
      </span>
	  </template>
	</el-dialog>

</template>

<style scoped lang="less">

</style>
