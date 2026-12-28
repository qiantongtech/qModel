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

<script setup >

import {onMounted} from 'vue'
import {ref, defineExpose} from "vue";

defineExpose({loadData})

const emits = defineEmits(['getFlowValue']);


function loadData(d) {
    emits('getFlowValue',d);
    currentData.value=d;
}

const currentData = ref({})

onMounted(() => {

});



</script>

<template>
  <div style="position: relative">


    <div style="display: flex;flex-direction: row">
      <div class="f11">
        <img src="../../../assets/images/task-icon.png" alt="" srcset="">
      </div>
      <div class="f22">
        <div class="tit">
          <div class="f01"> {{ currentData?.processName }}</div>
        </div>
        <div class="code">
          {{ currentData?.processInstanceBizCode }}
        </div>
      </div>
    </div>
    <img v-if="currentData.processInstanceResult==1" class="iconclass" src="../../../assets/images/pass.png"/>
    <img v-if="currentData.processInstanceResult==2" class="iconclass" src="../../../assets/images/refuse.png"/>
    <img v-if="currentData.processInstanceResult==3" class="iconclass" src="../../../assets/images/canceled.png"/>

  </div>

</template>

<style scoped lang="less">
.f11 {
  padding: 10px;
  text-align: center;
  img{
    height: 45px;
  }
}

.f22 {
  display: flex;
  flex-direction: column;
  justify-content: center;
  .tit{
    font-family: PingFang SC, PingFang SC;
    font-weight: 600;
    font-size: 14px;
    color: #333333;
  }

  .code{
    font-family: Microsoft YaHei, Microsoft YaHei;
    font-weight: 400;
    font-size: 14px;
    color: #949494;
  }
}

.iconclass {
  height: 64px;
  position: absolute;
  top: 0px;
  right: 30px;
}
@f02_width:20px;

.f01{
  width: calc(100% - @f02_width);
}
.f02{
  width: @f02_width;
  cursor: pointer;
}
</style>
