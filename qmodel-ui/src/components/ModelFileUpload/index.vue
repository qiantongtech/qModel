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
  <div class="upload-file">
    <el-upload
      multiple
      :action="uploadFileUrl"
      :before-upload="handleBeforeUpload"
      :file-list="fileList"
      :limit="limit"
      :on-error="handleUploadError"
      :on-exceed="handleExceed"
      :on-success="handleUploadSuccess"
      :show-file-list="false"
      :headers="headers"
      class="upload-file-uploader"
      ref="fileUpload"
      :data="uploadData"
      :drag="dragFlag"
    >
      <template v-if="dragFlag">
        <el-icon class="el-icon--upload"><upload-filled /></el-icon>
        <div class="el-upload__text" style="width: 100%;">将文件拖到此处，或<em>点击上传</em></div>
      </template>
      <el-button v-else type="primary" size="small">
        <el-icon style="margin-right: 4px;"><Upload /></el-icon>上传
      </el-button>
    </el-upload>
    <!-- 上传提示 -->
    <div class="el-upload__tip" v-if="showTip">
      请上传
      <template v-if="fileSize"> 大小不超过 <b style="color: #f56c6c">{{ fileSize }}MB</b> </template>
      <template v-if="fileType"> 格式为 <b style="color: #f56c6c">{{ fileType.join("/") }}</b> </template>
      的文件
    </div>
    <!-- 文件列表 -->
    <transition-group class="upload-file-list el-upload-list el-upload-list--text" name="el-fade-in-linear" tag="ul">
      <!-- <li :key="file.uid" class="el-upload-list__item ele-upload-list__item-content" v-for="(file, index) in fileList">
        <el-link :href="`${baseUrl}${file.url}`" :underline="false" target="_blank">
          <span class="el-icon-document"> {{ getFileName(file.name) }} </span>
        </el-link>
        <span class="el-icon-document"> {{ getFileName(file.name) }} </span>
        <div class="ele-upload-list__item-content-action">
          <el-link :underline="false" @click="handleDelete(index)" type="danger">删除</el-link>
        </div>
      </li> -->
      <li :key="file.uid" class="filelistcont" v-for="(file, index) in fileList">
        <div class="filelistcont-name">
          <span class="el-icon-document"> {{ getFileName(file.name) }} </span>
        </div>
        <div class="ele-upload-list__item-content-action">
          <el-link :underline="false" @click="handleDelete(index)" type="danger">删除</el-link>
        </div>
      </li>
    </transition-group>
  </div>
</template>

<script setup>
import { computed, ref, watch, getCurrentInstance } from "vue";
import { getToken } from "@/utils/auth";
import { Upload, UploadFilled } from '@element-plus/icons-vue'

const props = defineProps({
  modelValue: [String, Object, Array],
  // 数量限制
  limit: {
    type: Number,
    default: 5,
  },
  // 大小限制(MB)
  fileSize: {
    type: Number,
    default: 5,
  },
  // 文件类型, 例如['png', 'jpg', 'jpeg']
  fileType: {
    type: Array,
    default: () => ["doc", "xls", "ppt", "txt", "pdf", "docx", "csv", "png", "jpg"],
  },
  // 是否显示提示
  isShowTip: {
    type: Boolean,
    default: true
  },
  // platform参数
  platForm: {
    type: String,
    default: ""
  },
  // 是否支持拖拽上传
  dragFlag: {
    type: Boolean,
    default: true
  },
  // 自定义上传接口
  actionUrl: {
    type: String,
    default: ""
  },
  // 上传前回调，返回 false 则阻止上传
  beforeUpload: {
    type: Function,
    default: null
  }
});

const { proxy } = getCurrentInstance();
const emit = defineEmits();
const number = ref(0);
const uploadList = ref([]);
const baseUrl = import.meta.env.VITE_APP_BASE_API;
const uploadFileUrl = computed(() => props.actionUrl ? import.meta.env.VITE_APP_BASE_API + props.actionUrl : import.meta.env.VITE_APP_BASE_API + "/upload");
const headers = ref({ Authorization: "Bearer " + getToken() });
const fileList = ref([]);
const uploadData = ref({
  platForm: props.platForm
});
const showTip = computed(
  () => props.isShowTip && (props.fileType || props.fileSize)
);

watch(() => props.modelValue, val => {
  if (val) {
    let temp = 1;
    // 首先将值转为数组
    const list = Array.isArray(val) ? val : props.modelValue.split(',');
    // 然后将数组转为对象数组
    fileList.value = list.map(item => {
      if (typeof item === "string") {
        item = { name: item, url: item };
      }
      item.uid = item.uid || new Date().getTime() + temp++;
      return item;
    });
  } else {
    fileList.value = [];
    return [];
  }
},{ deep: true, immediate: true });

// 上传前校检格式和大小
function handleBeforeUpload(file) {
  // 自定义上传前回调
  if (props.beforeUpload) {
    const result = props.beforeUpload(file);
    if (result === false) {
      return false;
    }
  }
  // 校检文件类型
  if (props.fileType.length) {
    const fileName = file.name.split('.');
    const fileExt = fileName[fileName.length - 1];
    const isTypeOk = props.fileType.indexOf(fileExt) >= 0;
    if (!isTypeOk) {
      proxy.$modal.msgError(`文件格式不正确, 请上传${props.fileType.join("/")}格式文件!`);
      return false;
    }
  }
  // 校检文件大小
  // if (props.fileSize) {
  //   const isLt = file.size / 1024 / 1024 < props.fileSize;
  //   if (!isLt) {
  //     proxy.$modal.msgError(`上传文件大小不能超过 ${props.fileSize} MB!`);
  //     return false;
  //   }
  // }
  proxy.$modal.loading("正在上传文件，请稍候...");
  number.value++;
  return true;
}

// 文件个数超出
function handleExceed() {
  proxy.$modal.msgError(`上传文件数量不能超过 ${props.limit} 个!`);
}

// 上传失败
function handleUploadError(err, file) {
  if (props.actionUrl) {
    number.value--;
    proxy.$modal.closeLoading();
    // 上传失败时也清理 el-upload 内部列表，避免 limit 限制
    proxy.$refs.fileUpload.clearFiles()
    // 显示文件名，方便用户删除后重新上传
    if (file?.name) {
      fileList.value = [{ name: file.name, url: '', uid: file.uid }]
    }
    emit("uploadError", err);
    return;
  }
  proxy.$modal.msgError("上传文件失败");
}

// 上传成功回调
function handleUploadSuccess(res, file) {
  if (props.actionUrl) {
    number.value--;
    proxy.$modal.closeLoading();
    // 先把文件从 el-upload 内部列表移除，避免 limit 限制导致无法重新上传
    proxy.$refs.fileUpload.clearFiles()
    // actionUrl 模式下，将文件加入自定义 fileList，支持删除后重新上传
    if (res?.data?.filePath || res?.url) {
      const filePath = res.data?.filePath || res.url
      const fileName = res.data?.fileName || file.name
      fileList.value = [{ name: fileName, url: filePath, uid: file.uid }]
      emit("update:modelValue", filePath);
      emit("update:fileName", fileName);
    } else {
      // 业务失败（如校验未通过），也要显示文件名，方便用户删除后重新上传
      fileList.value = [{ name: file.name, url: '', uid: file.uid }]
    }
    emit("uploadSuccess", res, file);
    return;
  }
  if (res.url) {
    uploadList.value.push({ name: '/profile/' + res.path + res.filename, url: res.url });
    if (res.size) {
      emit("update:fileSize", res.size);
    }
    if (res.ext) {
      emit("update:fileExt", res.ext);
    }
    uploadedSuccessfully();
  } else {
    number.value--;
    proxy.$modal.closeLoading();
    proxy.$modal.msgError(res.msg);
    proxy.$refs.fileUpload.handleRemove(file);
    uploadedSuccessfully();
  }
}

// 删除文件
function handleDelete(index) {
  fileList.value.splice(index, 1);
  emit("update:modelValue", listToString(fileList.value));
  emit("update:fileExt", null);  // 更新文件后缀名
  emit("update:fileSize", null);  // 更新文件大小

}

// 上传结束处理
function uploadedSuccessfully() {
  if (number.value > 0 && uploadList.value.length === number.value) {
    fileList.value = fileList.value.filter(f => f.url !== undefined).concat(uploadList.value);
    uploadList.value = [];
    number.value = 0;
    emit("update:modelValue", listToString(fileList.value));
    proxy.$modal.closeLoading();
  }
}

// 获取文件名称
function getFileName(name) {
  // 如果是url那么取最后的名字 如果不是直接返回
  if (name.lastIndexOf("/") > -1) {
    return name.slice(name.lastIndexOf("/") + 1);
  } else {
    return name;
  }
}

// 对象转成指定字符串分隔
function listToString(list, separator) {
  let strs = "";
  separator = separator || ",";
  for (let i in list) {
    if (list[i].url) {
      strs += list[i].url + separator;
    }
  }
  return strs != '' ? strs.substr(0, strs.length - 1) : '';
}
</script>

<style scoped lang="scss">
.upload-file {
  width: 100%;
}
.upload-file-uploader {
  margin-bottom: 5px;
}
// .upload-file-list .el-upload-list__item {
//   border: 1px solid #e4e7ed;
//   line-height: 2;
//   margin-bottom: 10px;
//   position: relative;
// }
// .upload-file-list .ele-upload-list__item-content {
//   display: flex;
//   justify-content: space-between;
//   align-items: center;
//   color: inherit;
// }
// .ele-upload-list__item-content-action .el-link {
//   margin-right: 10px;
// }
.filelistcont{
  display: flex;
  align-items: center;
  .filelistcont-name{
    margin-right: 10px;
  }
}
</style>
