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
  <div class="online-test">
    <div class="test-card">
      <div class="version-section">
        <div class="test-card-header">
          <div class="h2-titles">调用版本</div>
          <el-button
            type="primary"
            size="default"
            :loading="testing"
            :icon="VideoPlay"
            class="header-action-btn"
            @click="handleTest"
          >
            调用测试
          </el-button>
        </div>
        <div class="version-select-row">
          <span class="version-label">版本号</span>
          <el-select
            v-model="selectedVersion"
            placeholder="请选择版本"
            size="default"
            style="width: 300px"
          >
            <el-option
              v-for="version in versionList"
              :key="version.dictValue"
              :label="version.dictLabel"
              :value="version.dictValue"
            />
          </el-select>
        </div>
      </div>

      <div class="calc-input-header">
        <div class="h2-titles">请求参数</div>
        <el-button type="primary" class="header-action-btn" @click="openApiSelector">
          <svg-icon icon-class="apigl" class="mr5" style="width: 14px; height: 14px;" />
          选择API
        </el-button>
      </div>

      <div class="form-body" v-loading="configLoading">
        <el-table
          v-if="fieldList.length > 0"
          :data="fieldList"
          class="param-table"
          style="width: 100%"
          max-height="280"
        >
          <el-table-column label="参数名" prop="key" min-width="160" />
          <el-table-column label="是否必填" min-width="90" align="center">
            <template #default="{ row }">
              <span>{{ row.required ? "是" : "否" }}</span>
            </template>
          </el-table-column>
          <el-table-column label="参数值" min-width="220">
            <template #default="{ row }">
              <el-input
                v-if="row.displayType === 'string'"
                v-model="formValues[row.key]"
                placeholder="请输入参数值"
                clearable
              />
              <el-input-number
                v-else-if="
                  row.displayType === 'integer' || row.displayType === 'number'
                "
                v-model="formValues[row.key]"
                placeholder="请输入参数值"
                :precision="row.displayType === 'integer' ? 0 : 2"
                controls-position="right"
                style="width: 100%"
              />
              <div
                v-else-if="row.displayType === 'file'"
                class="file-upload-wrapper"
              >
                <FileUpload
                  :model-value="formValues[row.key] || ''"
                  :limit="1"
                  :file-size="200"
                  :drag-flag="false"
                  @update:model-value="(val) => handleFileUpload(val, row.key)"
                />
              </div>
              <el-input
                v-else
                v-model="formValues[row.key]"
                :placeholder="`请输入${row.title}`"
                clearable
              />
            </template>
          </el-table-column>
          <el-table-column label="类型" min-width="130">
            <template #default="{ row }">
              <el-select
                :model-value="row.displayType"
                @change="(val) => handleTypeChange(row.key, val)"
                disabled
              >
                <el-option
                  v-for="opt in typeOptions"
                  :key="opt.value"
                  :label="opt.label"
                  :value="opt.value"
                  disabled
                />
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="说明" min-width="260">
            <template #default="{ row }">
              <el-input :model-value="row.description || row.title" disabled />
            </template>
          </el-table-column>
        </el-table>
        <el-empty v-else description="暂无测试参数" />

        <div v-if="selectedApi" class="selected-api-card">
          <div class="selected-api-icon">API</div>
          <div class="selected-api-info">
            <div class="selected-api-name">
              {{ selectedApi.name }}
              <span v-if="selectedApi.code" style="color: #999; font-weight: normal; margin-left: 8px;">({{ selectedApi.code }})</span>
            </div>
            <div class="selected-api-meta">
              <dict-tag :options="requestMethodOptions" :value="selectedApi.requestMethod" style="display: inline-block; vertical-align: middle; margin-right: 5px;" />
              {{ selectedApi.apiUrl || '-' }}
              <span v-if="selectedApi.apiType"> · <dict-tag :options="model_data_api_type" :value="selectedApi.apiType" style="display: inline-block; vertical-align: middle;" /></span>
            </div>
          </div>
          <el-button link type="danger" icon="Close" @click="clearApiSelection" />
        </div>
      </div>

      <div v-if="validateError" class="error-msg">
        <el-icon><Warning /></el-icon> {{ validateError }}
      </div>
    </div>

    <!-- 执行结果及日志 (Python 类型) -->
    <div class="result-card" v-if="props.accessType === 'PYTHON'">
      <div class="h2-titles h3-titles">执行结果及日志</div>
      <div ref="logRef" class="log-body">
        <div
          v-for="(line, index) in logs"
          :key="index"
          :class="['log-line', line.type]"
        >
          <span class="log-time">{{ line.time }}</span>
          <span class="log-content">{{ line.content }}</span>
        </div>
        <div v-if="logs.length === 0" class="log-empty">
          > 等待发起测试<br />
          > 返回结果将展示在此处
        </div>
      </div>
    </div>

    <!-- 执行结果与结果定义 (仅 API 类型) -->
    <div class="compare-info" v-else-if="props.accessType === 'API'">
      <!-- 左侧：执行日志 -->
      <div class="border-item log-card">
        <div class="border-item-head">
          <span class="h2-titles">执行结果及日志</span>
        </div>
        <div class="border-item-body">
          <div ref="logRef" class="log-body">
            <div v-for="(line, index) in logs" :key="index" :class="['log-line', line.type]">
              <span class="log-time">{{ line.time }}</span>
              <span class="log-content">{{ line.content }}</span>
            </div>
            <div v-if="logs.length === 0" class="log-empty">
              > 等待发起测试<br/>
              > 返回结果将展示在此处
            </div>
          </div>
        </div>
      </div>

      <!-- 右侧：结果定义 (只读) -->
      <div class="border-item definition-card">
        <div class="border-item-head">
          <span class="h2-titles">结果定义</span>
        </div>
        <div class="border-item-body">
          <el-table :data="outputFields" stripe style="width: 100%" height="300">
            <el-table-column prop="field" label="字段" min-width="150" :show-overflow-tooltip="{ effect: 'light' }" />
            <el-table-column prop="name" label="名称" min-width="120" :show-overflow-tooltip="{ effect: 'light' }" />
            <el-table-column prop="example" label="示例" min-width="120" :show-overflow-tooltip="{ effect: 'light' }" />
            <el-table-column prop="description" label="说明" min-width="150" :show-overflow-tooltip="{ effect: 'light' }" />
            <template #empty>
              <el-empty :image-size="60" description="暂无结果定义" />
            </template>
          </el-table>
        </div>
      </div>
    </div>

    <!-- 数据 API 字段映射 -->
    <DataApiMappingDialog
      v-model="mappingDialogOpen"
      :params="mappingParams"
      :initial-api-id="resourceId"
      :existing-items="mappingItems"
      :saving="mappingSaving"
      @confirm="handleMappingConfirm"
    />
  </div>
</template>

<script setup name="OnlineTest">
import { ref, reactive, computed, watch, nextTick, onMounted } from "vue";
import { VideoPlay, Warning } from "@element-plus/icons-vue";
import Ajv from "ajv";
import FileUpload from "@/components/FileUpload2";
import { testModelConfig, getModelConfigByModelId } from "@/api/model/config";
import {
  runModelScript,
  listModelFileResource,
} from "@/api/model/modelFileResource";
import { listModelDataApi, getModelDataApi } from '@/api/model/modelData/modelDataApi';
import { getModelBinding, saveTemplate, unbindBinding } from '@/api/model/modelData/modelApiMap';
import DataApiMappingDialog from '@/components/DataApiMappingDialog/index.vue';
import { getModelVersionDict } from '@/api/model/version.js';
import { getSchemaDefaultValue, normalizeSchemaTypes, stripBinaryFormat } from '@/utils/modelSchema';

const props = defineProps({
  modelId: {
    type: [Number, String],
    default: null,
  },
  modelName: {
    type: String,
    default: "",
  },
  accessMode: {
    type: Number,
    default: 0,
  },
  modelVersion: {
    type: String,
    default: "",
  },
  accessType: {
    type: String,
    default: "PYTHON",
  },
});

const { proxy } = getCurrentInstance();

const {
  model_data_api_type,
  model_access_mode
} = proxy.useDict(
    'model_data_api_type',
    'model_access_mode'
)

// 请求方式转换
const requestMethodOptions = computed(() => {
  if (model_access_mode.value?.length) return model_access_mode.value;
  return [
    { label: 'GET', value: 'GET' },
    { label: 'POST', value: 'POST' },
    { label: 'PUT', value: 'PUT' },
    { label: 'DELETE', value: 'DELETE' }
  ];
});

/** 获取请求方式的展示文本（大写） */
const getRequestMethodLabel = (value) => {
  if (!value) return '';
  // 如果已经是 GET/POST 等，直接返回
  if (['GET', 'POST', 'PUT', 'DELETE'].includes(String(value).toUpperCase())) {
    return String(value).toUpperCase();
  }
  const option = requestMethodOptions.value.find(opt => String(opt.value) === String(value));
  return option ? option.label.toUpperCase() : String(value).toUpperCase();
};

const ajv = new Ajv({
  allErrors: true,
  strict: false,
  strictTypes: false,
  strictFormat: false,
});

const validateError = ref("");
const testing = ref(false);
const configLoading = ref(false);
const logs = ref([]);
const logRef = ref(null);
const formValues = reactive({});
const fieldTypeMap = reactive({});
const selectedVersion = ref("");
const versionList = ref([]);

const apiSelectorOpen = ref(false);
const apiLoading = ref(false);
const apiOptions = ref([]);
const apiSelectedRow = ref(null);
const apiTotal = ref(0);
const apiQuery = ref({
  name: '',
  pageNum: 1,
  pageSize: 10
});
const apiTableRef = ref(null);
const apiExecuting = ref(false);
const mappingDialogOpen = ref(false);
const mappingSaving = ref(false);
const mappingItems = ref([]);
const resourceId = ref(null);
const resourceCode = ref('');
const resourceName = ref('');
const resourceUrl = ref('');
const resourceMethod = ref('');
const resourceType = ref('');

const selectedApi = computed(() => {
  if (!resourceId.value) return null
  return apiOptions.value.find((item) => item.id === resourceId.value) || {
    id: resourceId.value,
    code: resourceCode.value || '',
    name: resourceName.value || '已绑定数据 API',
    apiUrl: resourceUrl.value || '',
    requestMethod: resourceMethod.value || '',
    apiType: resourceType.value || ''
  }
})

const configData = reactive({
  inputSchema: "",
  outputSchema: "",
  apiUrl: "",
  requestMethod: "POST",
  contentType: "application/json",
  timeoutSeconds: 30,
  authType: "NONE",
  authMethod: "",
  authInjectPosition: "",
  authKeyName: "",
  authTokenPrefix: "",
  authTokenValue: "",
  authDynamicMethod: "",
  authDynamicUrl: "",
  authDynamicHeaders: "",
  authDynamicParams: "",
  authDynamicBody: "",
  authExtractPath: "",
});

const typeOptions = [
  { label: "String", value: "string" },
  { label: "Integer", value: "integer" },
  { label: "Number", value: "number" },
  { label: "File", value: "file" },
];

const inputSchemaObj = computed(() => {
  const text = (configData.inputSchema || "").trim();
  if (!text) return null;
  try {
    return JSON.parse(text);
  } catch {
    return null;
  }
});

const outputFields = computed(() => {
  try {
    if (configData.outputSchema) {
      const parsed = JSON.parse(configData.outputSchema)
      return Array.isArray(parsed) ? parsed : []
    }
  } catch (e) {}
  return []
})

const fieldList = computed(() => {
  const schema = inputSchemaObj.value;
  if (!schema || schema.type !== "object") return [];
  const props = schema.properties || {};
  const required = schema.required || [];
  return Object.keys(props).map((key) => {
    const p = props[key] || {};
    const rawType = p.type || "string";
    const currentType = fieldTypeMap[key] || rawType;
    const isFile = p.format === "binary" && !fieldTypeMap[key];
    return {
      key,
      title: p.title || key,
      description: p.description || "",
      type: currentType,
      format: p.format || "",
      displayType: isFile ? "file" : currentType,
      required: required.includes(key),
    };
  });
});

const mappingParams = computed(() =>
  fieldList.value.map(f => ({
    key: f.key,
    title: f.title,
    type: f.displayType === 'file' ? 'File' : (f.type || 'string').charAt(0).toUpperCase() + (f.type || 'string').slice(1),
    required: f.required
  }))
);

const initFormValues = () => {
  const schema = inputSchemaObj.value;
  const defaultValues = {};

  if (schema && schema.type === "object" && schema.properties) {
    Object.keys(schema.properties).forEach((key) => {
      const p = schema.properties[key] || {};
      const schemaDefault = getSchemaDefaultValue(p);
      if (schemaDefault !== undefined) {
        // 回填参数定义中设置的默认值
        defaultValues[key] = schemaDefault;
      } else if (p.type === "integer" || p.type === "number") {
        defaultValues[key] = undefined;
      } else {
        defaultValues[key] = "";
      }
    });
  }

  Object.keys(formValues).forEach((key) => delete formValues[key]);
  Object.assign(formValues, defaultValues);
};

watch(inputSchemaObj, initFormValues, { immediate: true });

const fetchConfig = async () => {
  if (!props.modelId) return;

  configLoading.value = true;
  getModelVersionDict(props.modelId).then((res) => {
    versionList.value = res.data;
  });
  try {
    if (props.accessMode === 0) {
      const res = await listModelFileResource({ modelId: props.modelId, modelVersion: selectedVersion.value });
      const rows = res.data?.rows || [];
      if (rows.length > 0) {
        const fileResource = rows[0];
        configData.inputSchema = fileResource.inputSchema || "";
        configData.outputSchema = fileResource.outputSchema || "";
      }
    } else {
      const res = await getModelConfigByModelId(props.modelId,selectedVersion.value);
      const rows = res.data?.rows || [];
      if (rows.length > 0) {
        const config = rows[0];
        configData.inputSchema = config.inputSchema || "";
        configData.outputSchema = config.outputSchema || "";
        configData.apiUrl = config.apiUrl || "";
        configData.requestMethod = config.requestMethod || "POST";
        configData.contentType = config.contentType || "application/json";
        configData.timeoutSeconds = config.timeoutSeconds || 30;
        configData.authType = config.authType || "NONE";
        configData.authMethod = config.authMethod || "";
        configData.authInjectPosition = config.authInjectPosition || "";
        configData.authKeyName = config.authKeyName || "";
        configData.authTokenPrefix = config.authTokenPrefix || "";
        configData.authTokenValue = config.authTokenValue || "";
        configData.authDynamicMethod = config.authDynamicMethod || "";
        configData.authDynamicUrl = config.authDynamicUrl || "";
        configData.authDynamicHeaders = config.authDynamicHeaders || "";
        configData.authDynamicParams = config.authDynamicParams || "";
        configData.authDynamicBody = config.authDynamicBody || "";
        configData.authExtractPath = config.authExtractPath || "";
      }
    }
  } catch (error) {
    console.error("获取配置失败:", error);
  } finally {
    configLoading.value = false;
  }
};

watch([() => props.modelId, () => props.accessMode, () => selectedVersion.value],
    (newVal, oldVal) => {
  if (newVal[0] !== oldVal[0]) {
    resourceId.value = null
    resourceCode.value = ''
    resourceName.value = ''
    resourceUrl.value = ''
    resourceMethod.value = ''
    resourceType.value = ''
    mappingItems.value = []
  }
  fetchConfig().then(() => loadModelBinding());
});

watch(
    () => props.modelVersion,
    (newVal) => {
      if (!newVal) return;
      selectedVersion.value = newVal;
    }
);

onMounted(() => {
  fetchConfig().then(() => loadModelBinding());
});

const handleFileUpload = (val, key) => {
  formValues[key] = val || "";
};

const handleTypeChange = (key, val) => {
  fieldTypeMap[key] = val;
  if (val === "integer" || val === "number") {
    formValues[key] = undefined;
  } else {
    formValues[key] = "";
  }
};

/** 扁平化 JSON 对象，方便匹配参数名 */
function flattenJson(obj, result = {}) {
  if (!obj || typeof obj !== 'object') return result
  for (const key in obj) {
    if (Object.prototype.hasOwnProperty.call(obj, key)) {
      const value = obj[key]
      // 始终保留当前层级的 key，方便短名称匹配
      if (result[key] === undefined) {
        result[key] = value
      }
      // 如果是对象且不是数组，递归处理
      if (value !== null && typeof value === 'object' && !Array.isArray(value)) {
        flattenJson(value, result)
      }
    }
  }
  return result
}

/** 打开字段映射弹窗 */
function openApiSelector() {
  mappingDialogOpen.value = true
}

function extractByPath(obj, path) {
  if (!obj || !path) return undefined
  let cur = obj
  for (const seg of String(path).split('.')) {
    if (cur === null || cur === undefined) return undefined
    let key = seg
    let idx = null
    const lb = seg.indexOf('[')
    if (lb >= 0 && seg.endsWith(']')) {
      key = seg.slice(0, lb)
      const n = parseInt(seg.slice(lb + 1, -1), 10)
      idx = isNaN(n) ? null : n
    }
    if (key) {
      if (typeof cur !== 'object' || Array.isArray(cur)) return undefined
      cur = cur[key]
    }
    if (idx !== null) {
      if (!Array.isArray(cur)) return undefined
      cur = cur[idx]
    }
  }
  return cur
}

/** 按映射从 API 返回结果填充表单 */
async function applyMappingValues(apiId, items) {
  if (!apiId || !items || !items.length) return
  try {
    const apiDetailRes = await getModelDataApi(apiId)
    const apiData = apiDetailRes.data || {}
    const testPayload = {
      apiUrl: apiData.apiUrl,
      requestMethod: getRequestMethodLabel(apiData.requestMethod),
      contentType: apiData.contentType,
      timeoutSeconds: apiData.timeoutSeconds,
      authType: apiData.authType,
      authMethod: apiData.authMethod,
      authInjectPosition: apiData.authInjectPos,
      authKeyName: apiData.authKeyName,
      authTokenPrefix: apiData.authTokenPrefix,
      authTokenValue: apiData.authTokenValue,
      authDynamicMethod: apiData.authDynMethod,
      authDynamicUrl: apiData.authDynUrl,
      authDynamicHeaders: apiData.authDynHeaders,
      authDynamicParams: apiData.authDynParams,
      authDynamicBody: apiData.authDynBody,
      authExtractPath: apiData.authExtractPath,
      testBody: '{}'
    }
    const testRes = await testModelConfig(testPayload)
    if (!(testRes.code === 200 && testRes.data && testRes.data.success)) return
    let responseObj
    try {
      responseObj = JSON.parse(testRes.data.responseBody)
    } catch (e) {
      responseObj = { result: testRes.data.responseBody }
    }
    items.forEach(it => {
      const val = extractByPath(responseObj, it.fieldPath)
      if (val === undefined) return
      const field = fieldList.value.find(f => f.key === it.paramKey)
      const schemaType = fieldTypeMap[it.paramKey] || field?.type
      if (val !== null && typeof val === 'object') {
        formValues[it.paramKey] = JSON.stringify(val)
      } else if (val === null) {
        formValues[it.paramKey] = ''
      } else if (schemaType === 'number' || schemaType === 'integer') {
        // 入参要求数字：API 即使返回字符串数字也要转成 number，否则 AJV 报 must be number
        const num = Number(val)
        formValues[it.paramKey] = Number.isNaN(num) ? String(val) : num
      } else {
        formValues[it.paramKey] = String(val)
      }
    })
  } catch (e) {
    console.warn('按映射填充参数失败', e)
  }
}

function applyApiInfo(api) {
  if (!api) return
  resourceId.value = api.id
  resourceCode.value = api.code || ''
  resourceName.value = api.name || ''
  resourceUrl.value = api.apiUrl || ''
  resourceMethod.value = api.requestMethod || ''
  resourceType.value = api.apiType || ''
}

async function handleMappingConfirm(payload) {
  mappingSaving.value = true
  try {
    await saveTemplate({
      apiId: payload.apiId,
      modelId: props.modelId,
      items: payload.items
    })
    mappingItems.value = payload.items || []
    applyApiInfo(payload.api)
    mappingDialogOpen.value = false
    await applyMappingValues(payload.apiId, payload.items)
    proxy.$modal.msgSuccess('已保存映射模板并应用到模型')
  } catch (e) {
    console.error(e)
    proxy.$modal.msgError('保存映射失败')
  } finally {
    mappingSaving.value = false
  }
}

async function loadModelBinding() {
  if (!props.modelId) return
  try {
    const res = await getModelBinding(props.modelId)
    const data = res.data || {}
    if (!data.dataApiId) return
    const apiRes = await getModelDataApi(data.dataApiId)
    applyApiInfo(apiRes.data || { id: data.dataApiId })
    mappingItems.value = data.template?.items || []
    await applyMappingValues(data.dataApiId, mappingItems.value)
  } catch (e) {
    console.warn('加载模型映射失败', e)
  }
}

/** 取消绑定 API */
async function clearApiSelection() {
  if (props.modelId && resourceId.value) {
    try {
      await unbindBinding({ modelId: props.modelId })
    } catch (e) {
      console.warn('解除模型绑定失败', e)
    }
  }
  mappingItems.value = []
  resourceId.value = null
  resourceCode.value = ''
  resourceName.value = ''
  resourceUrl.value = ''
  resourceMethod.value = ''
  resourceType.value = ''

  // 重置参数值：恢复为 Schema 中定义的默认值
  initFormValues()

  proxy.$modal.msgSuccess('已取消 API 绑定，并重置参数值')
}

const addLog = (content, type = "info") => {
  const now = new Date();
  const time = `${now.getHours().toString().padStart(2, "0")}:${now
    .getMinutes()
    .toString()
    .padStart(2, "0")}:${now.getSeconds().toString().padStart(2, "0")}`;
  logs.value.push({ time, content, type });
  nextTick(() => {
    if (logRef.value) {
      logRef.value.scrollTop = logRef.value.scrollHeight;
    }
  });
};

const buildTestPayload = () => {
  const payload = {};
  const schema = inputSchemaObj.value;
  const properties = (schema && schema.type === 'object' && schema.properties) ? schema.properties : {};

  Object.keys(formValues).forEach((key) => {
    let value = formValues[key];
    if (value !== undefined && value !== "") {
      // 获取该字段在 schema 中的定义类型
      const fieldType = properties[key]?.type;

      // 如果期望是数组，并且输入的是字符串，则尝试解析为 JS 数组
      if (fieldType === 'array' && typeof value === 'string') {
        try {
          value = JSON.parse(value);
        } catch (e) {
          // 解析失败保留原字符串，交由后续 ajv 抛出校验错误
        }
      } else if (fieldType === 'object' && typeof value === 'string') {
        // 同理，如果是 object 类型也可以顺便支持解析
        try {
          value = JSON.parse(value);
        } catch (e) {
        }
      }

      payload[key] = value;
    }
  });
  return payload;
};

const validateTestBody = async () => {
  validateError.value = "";
  if (fieldList.value.length === 0) {
    validateError.value = "没有可测试的入参字段";
    return false;
  }

  const errors = [];
  fieldList.value.forEach((field) => {
    if (field.required) {
      const value = formValues[field.key];
      const isFile = field.type === "file";
      if (isFile) {
        if (!value || !String(value).trim()) {
          errors.push(`请上传${field.title}`);
        }
      } else {
        if (value === undefined || value === "" || value === null) {
          errors.push(`请输入${field.title}`);
        }
      }
    }
  });

  if (errors.length > 0) {
    validateError.value = errors.join("；");
    return false;
  }

  const body = buildTestPayload();
  const schemaText = (configData.inputSchema || "").trim();
  if (schemaText) {
    try {
      const schema = JSON.parse(schemaText);
      const schemaCopy = JSON.parse(JSON.stringify(schema));

      // ajv 会按 JSON Schema 元规范校验，非标准 type 会直接抛错导致无法调试；
      // 这里先归一化 type，再移除 ajv 不认识的 binary 格式
      const typeFixes = normalizeSchemaTypes(schemaCopy);
      stripBinaryFormat(schemaCopy);
      if (typeFixes.length > 0) {
        addLog("入参 Schema 存在不规范的 type，已按以下方式校验：", "warn");
        typeFixes.forEach((item) => addLog("  " + item, "warn"));
      }

      const validate = ajv.compile(schemaCopy);
      const valid = validate(body);
      if (!valid) {
        validateError.value =
          "不符合入参 Schema：" +
          validate.errors.map((e) => e.message).join("；");
        return false;
      }
    } catch (e) {
      validateError.value = "入参 Schema 解析失败：" + e.message;
      return false;
    }
  }
  return body;
};

const handleTest = async () => {
  logs.value = [];
  const body = await validateTestBody();
  if (body === false) return;

  testing.value = true;
  addLog("开始组装请求配置...");

  try {
    if (props.accessMode === 0) {
      addLog(`执行 Python 脚本，模型ID：${props.modelId}`);
      addLog("正在执行脚本...");
      const res = await runModelScript(props.modelId,selectedVersion.value, body);
      if (res.code === 200) {
        const result = res.data || {};
        addLog("脚本执行成功", "success");
        if (result) {
          addLog("执行结果：");
          addLog(
            formatJson(
              typeof result === "string" ? result : JSON.stringify(result)
            ),
            "code"
          );
        }
      } else {
        addLog(res.msg || "脚本执行失败", "error");
      }
    } else {
      const data = {
        modelId: props.modelId,
        modelName: props.modelName,
        modelVersion: selectedVersion.value,
        inputSchema: configData.inputSchema,
        apiUrl: configData.apiUrl,
        requestMethod: getRequestMethodLabel(configData.requestMethod),
        contentType: configData.contentType,
        timeoutSeconds: configData.timeoutSeconds,
        authType: configData.authType,
        authMethod: configData.authMethod,
        authInjectPosition: configData.authInjectPosition,
        authKeyName: configData.authKeyName,
        authTokenPrefix: configData.authTokenPrefix,
        authTokenValue: configData.authTokenValue,
        authDynamicMethod: configData.authDynamicMethod,
        authDynamicUrl: configData.authDynamicUrl,
        authDynamicHeaders: configData.authDynamicHeaders,
        authDynamicParams: configData.authDynamicParams,
        authDynamicBody: configData.authDynamicBody,
        authExtractPath: configData.authExtractPath,
        testBody: JSON.stringify(body),
      };

      addLog(`请求方式：${data.requestMethod} ${data.apiUrl}`);
      addLog("正在发送测试请求...");

      const res = await testModelConfig(data);
      if (res.code === 200) {
        const result = res.data || {};
        if (result.logs && result.logs.length) {
          result.logs.forEach((item) => addLog(item));
        }
        if (result.success) {
          addLog(
            `测试请求成功，HTTP 状态：${result.statusCode || "-"}`,
            "success"
          );
        } else {
          addLog(`测试请求失败：${result.errorMsg || "未知错误"}`, "error");
        }
        if (result.responseBody) {
          addLog("响应内容：");
          addLog(formatJson(result.responseBody), "code");
        }
      } else {
        addLog(res.msg || "测试请求失败", "error");
      }
    }
  } catch (error) {
    addLog(
      "测试调用异常：" + (error?.msg || error?.message || "未知错误"),
      "error"
    );
  } finally {
    testing.value = false;
  }
};

const formatJson = (str) => {
  try {
    return JSON.stringify(JSON.parse(str), null, 2);
  } catch {
    return str;
  }
};
</script>

<style lang="scss" scoped>
.online-test {
  padding: 0 0 20px 0;
  box-sizing: border-box;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.h2-titles {
  font-size: 16px;
  color: rgba(0, 0, 0, 0.85);
  display: flex;
  align-items: center;
  font-weight: 500;
  margin: 8px 0;
}

.h2-titles::before {
  display: inline-block;
  content: "";
  width: 6px;
  height: 16px;
  border-radius: 3px;
  background: var(--el-color-primary);
  margin-right: 8px;
}

.h3-titles {
  margin-bottom: 15px;
}

.test-card {
  display: flex;
  flex-direction: column;
  flex: 0 0 auto;
  min-height: 0;
  margin-bottom: 15px;
}

.test-card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 10px;
  flex-shrink: 0;
}

.header-action-btn {
  width: 104px;
  padding: 0;
  display: inline-flex;
  justify-content: center;
  align-items: center;
}

.version-section {
  margin-bottom: 5px;
}

.version-select-row {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-top: 8px;
}

.version-label {
  font-size: 14px;
  color: #606266;
  font-weight: 500;
}

.form-body {
  /* 滚动只由内部 el-table 承担，避免外层与表格出现双滚动条 */
  width: 100%;
}

.calc-input-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  margin-bottom: 10px;
}

.selected-api-card {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 10px 14px;
  margin-top: 12px;
  border: 1px solid #dbe8fa;
  background: #f7faff;
}

.selected-api-icon {
  width: 34px;
  height: 34px;
  display: grid;
  place-items: center;
  color: var(--el-color-primary);
  background: #e6f0ff;
  font-size: 12px;
  font-weight: 600;
}

.selected-api-info {
  min-width: 0;
  flex: 1;
}

.selected-api-name {
  color: #26364b;
  font-weight: 600;
  font-size: 14px;
}

.selected-api-meta {
  margin-top: 4px;
  color: #7d8b9c;
  font-size: 12px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.api-selector-form {
  margin-bottom: 14px;
}

.param-table {
  .el-input,
  .el-input-number,
  .el-select {
    width: 100%;
  }
}

.file-upload-wrapper {
  display: flex;
  align-items: center;
  width: 100%;
  min-height: 32px;
}

.error-msg {
  margin-top: 10px;
  padding: 8px 12px;
  color: #f56c6c;
  font-size: 13px;
  background-color: #fef0f0;
  border-radius: 4px;
  display: flex;
  align-items: center;
  gap: 6px;
}

.result-card {
  display: flex;
  flex-direction: column;
  flex: 1;
  min-height: 0;
}

.compare-info {
  display: flex;
  gap: 20px;
  flex: 1;
  min-height: 0;

  .border-item {
    flex: 1;
    display: flex;
    flex-direction: column;
    overflow: hidden;

    .border-item-head {
      padding: 0;
      margin-bottom: 8px;
      display: flex;
      align-items: center;
      justify-content: space-between;
      height: 32px;
      box-sizing: border-box;

      .h2-titles {
        margin: 0;
        font-size: 16px;
      }
    }

    .border-item-body {
      flex: 1;
      overflow: hidden;
      display: flex;
      flex-direction: column;
    }
  }

  .log-card {
    .log-body {
      height: 300px;
      min-height: 300px;
      border: 1px solid #e4e7ed;
      border-radius: 4px;
      background-color: #1e1e1e;
      color: #d4d4d4;
      padding: 15px;
    }
    .log-line .log-time {
      color: #858585;
    }
    .log-line .log-content {
      color: #d4d4d4;
    }
    .log-line.success .log-content {
      color: #7ee787;
    }
    .log-line.error .log-content {
      color: #f85149;
    }
    .log-line.warn .log-content {
      color: #ffa657;
    }
    .log-line.code .log-content {
      color: #79c0ff;
    }
  }

  .definition-card {
    :deep(.el-table) {
      border: 1px solid #e4e7ed;
      border-radius: 4px;
    }
  }
}

.log-body {
  background-color: #1e1e1e;
  color: #d4d4d4;
  padding: 15px;
  font-family: "Consolas", "Monaco", monospace;
  font-size: 13px;
  line-height: 1.6;
  border-radius: 4px;
  overflow-y: auto;
  height: 220px;
}

.log-line {
  white-space: pre-wrap;
  word-break: break-all;
  margin-bottom: 4px;
}

.log-time {
  color: #858585;
  margin-right: 8px;
}

.log-content {
  color: #d4d4d4;
}

.log-line.success .log-content {
  color: #7ee787;
}

.log-line.error .log-content {
  color: #f85149;
}

.log-line.warn .log-content {
  color: #ffa657;
}

.log-line.code .log-content {
  color: #79c0ff;
}

.log-empty {
  color: #7ee787;
}
.el-empty {
  --el-empty-padding: 0px !important;
}
</style>
