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
import FlowNodeFormat from "./FlowNodeFormat.vue";
import {formatStartNodeShow} from "../../api/base";
import {defineExpose, onMounted, ref, watch} from "vue";
import {deepCopy} from "../../utils/objutil";

const row = ref([]);
const selectUserNodeIdList = ref([]);
const disableSelect = ref(true);

const paramMapData = ref({})

const queryData = (p, fid, pid, tid, f) => {
	var data = {
		flowId: fid,
		processInstanceId: pid,
		paramMap: p,
		taskId: tid,
		from: f
	}
	paramMapData.value = data;
	refresh();

}

const refresh = () => {
	formatStartNodeShow(paramMapData.value).then(res => {
		row.value = res.data.processNodeShowDtoList;
		disableSelect.value = res.data.disableSelectUser
		selectUserNodeIdList.value = res.data.selectUserNodeIdList;
		handleExistNodeUser(row.value)
	})
}

//处理已经存在的需要选择人员处理节点
function handleExistNodeUser(list) {
	// nodeUser.value={};
	let filter = list
			.filter(res => res.status == 0)
			.filter(res => res.selectUser == true)
			.filter(res => res.type == 1);

	for (var item of filter) {
		let userVoList =deepCopy( item.userVoList);
		if (userVoList && userVoList.length > 0) {
			for (var u of userVoList) {
				u.type = 'user'
			}
			nodeUser.value[item.id] = userVoList;
		}
		item.userVoList=[];
	}
}

onMounted(() => {
})

const validate = (op) => {
	if(op!=='pass'){
		//只有通过 才校验
			return true;
	}




	return true;

}

const nodeUser = ref({})

const formatSelectNodeUser = () => {

	var obj = {}



	return obj;
}

defineExpose({validate, refresh, formatSelectNodeUser, queryData});


</script>

<template>

	<flow-node-format :row="row" :node-user="nodeUser" :disableSelect="disableSelect"
										ref="flowNodeFormatRef"></flow-node-format>
</template>

<style scoped lang="less">

</style>
