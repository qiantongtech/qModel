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

import {defineExpose,ref} from "vue";
import {completeTask, resolveTask} from "../../../api/task";

const dialogVisible = ref(false);


const commentContent = ref({})

const frontJoinTask = ref(false);
const needSignature = ref(false);
const formValue = ref();
const dialogTitle = ref("");
const processInstanceId = ref("");
const taskId = ref("");

const handle = (pid, tid, formData, dt, dialogTitle1, needSignature1) => {
  dialogTitle.value = dialogTitle1;
  frontJoinTask.value = dt;
  needSignature.value = needSignature1;

  formValue.value = formData;

  processInstanceId.value = pid
  taskId.value = tid

  dialogVisible.value = true;
}

defineExpose({handle});
const emit = defineEmits(["taskSubmitEvent"]);

const loading=ref(false)

const submit = () => {
	loading.value=true;

  var param = {
    paramMap: formValue.value,
    approveResult: true,
    processInstanceId: processInstanceId.value,
    taskId: taskId.value

  };
  param = {...param, ...commentContent.value};

  if (frontJoinTask.value) {
    //前加签
    resolveTask(param).then(res => {
      dialogVisible.value = false;


      emit("taskSubmitEvent")
    }).finally(()=>{
			loading.value=false;

		})
  } else {
    completeTask(param).then(res => {
      dialogVisible.value = false;


      emit("taskSubmitEvent")
    }).finally(()=>{
			loading.value=false;

		})
  }

}
const dialogClosed = () => {
  commentContent.value = {}

}

import CommentHandle from './components/comment.vue'
import {isBlank} from "../../../utils/objutil";


</script>

<template>
  <div class="agree-dialog">
    <el-dialog
        v-model="dialogVisible"
        :title="dialogTitle"
        width="400px"
        destroy-on-close
        @closed="dialogClosed"
        :show-close="false"
    >

      <template #header="{ close, titleId, titleClass }">
        <div class="cus-header">
					<div class="title">
						{{ dialogTitle }}
					</div>

					<el-icon class="close" style="cursor: pointer;" @click="close"><Close /></el-icon>
				</div>
      </template>

      <comment-handle :content="commentContent"></comment-handle>




      <template #footer>
      <span class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button :loading="loading" type="primary" @click="submit">
          确定
        </el-button>
      </span>
      </template>
    </el-dialog>

  </div>
</template>

<style  lang="less">
.agree-dialog{
	.el-overlay-dialog{
		.el-dialog{
			.el-dialog__body{
				background-color: #fff !important;
				padding: 20px 40px !important;
			}
		}
	}
}
</style>
