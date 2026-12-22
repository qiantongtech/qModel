<template>
  <el-dialog
    :model-value="modelValue"
    width="1100px"
    top="6vh"
    class="dialog"
    draggable
    :close-on-click-modal="false"
    destroy-on-close
    @update:model-value="val => emit('update:modelValue', val)"
    @open="handleOpen"
  >
    <template #header="{ close, titleId, titleClass }">
      <span role="heading" aria-level="2" class="el-dialog__title">接入数据 API</span>
    </template>

    <div class="dam-body">
      <!-- 步骤条：复用模型新增页样式 -->
      <div class="steps-inner">
        <ul class="zl-step">
          <li
            v-for="(item, index) in stepsList"
            :key="index"
            :class="[
              {
                statusEnd: activeStep === index,
                prevStep: index < activeStep,
                cur: index > activeStep
              },
              `step-${index + 1}`
            ]"
          >
            <div
              class="step-circle"
              :class="{ active: activeStep === index, prev: index < activeStep }"
            >
              <span>{{ index + 1 }}</span>
            </div>
            <span class="step-name">{{ item.name }}</span>
          </li>
        </ul>
      </div>

      <!-- 提示条：参考 eventFormDialog 的 guide-tip hint 样式 -->
      <div class="guide-tip hint allow-wrap mb15">
        <div class="tip-header">
          <span class="tip-title">
            <el-icon class="tip-icon"><InfoFilled /></el-icon>
            <span>{{ hintText }}</span>
          </span>
        </div>
      </div>

      <!-- 第一步：选择 API（保持原有选择数据 API 的样式） -->
      <div v-show="step === 1" class="dam-pane">
        <el-form :inline="true" :model="apiQuery" class="api-selector-form btn-style" @submit.prevent>
          <el-form-item label="API 名称">
            <el-input
              v-model="apiQuery.name"
              clearable
              placeholder="请输入 API 名称"
              class="el-form-input-width"
              @keyup.enter="handleSearch"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" plain @click="handleSearch">
              <i class="iconfont-mini icon-a-zu22377 mr5"></i>查询
            </el-button>
          </el-form-item>
        </el-form>
        <el-table
          v-loading="apiLoading"
          :data="apiList"
          highlight-current-row
          row-key="id"
          stripe
          height="400"
          @row-click="selectRow"
          @row-dblclick="row => { selectRow(row); handleNext(); }"
        >
          <el-table-column prop="id" label="编号" align="center" width="80" />
          <el-table-column prop="name" label="API 名称" min-width="170" :show-overflow-tooltip="{ effect: 'light' }" />
          <el-table-column label="用途" min-width="220" :show-overflow-tooltip="{ effect: 'light' }">
            <template #default="scope">{{ scope.row.description || scope.row.remark || '-' }}</template>
          </el-table-column>
          <el-table-column prop="apiUrl" label="请求地址" min-width="230" :show-overflow-tooltip="{ effect: 'light' }" />
          <el-table-column prop="requestMethod" label="请求方式" width="110" align="center">
            <template #default="scope">
              <dict-tag :options="requestMethodOptions" :value="scope.row.requestMethod" />
            </template>
          </el-table-column>
          <template #empty>
            <div class="emptyBg">
              <img src="@/assets/system/images/no_data/noData.png" alt="" />
              <p>暂无可用 API</p>
            </div>
          </template>
        </el-table>
        <pagination
          v-show="apiTotal > 0"
          :total="apiTotal"
          v-model:page="apiQuery.pageNum"
          v-model:limit="apiQuery.pageSize"
          @pagination="loadApis"
        />
      </div>

      <!-- 第二步：字段映射 -->
      <div v-show="step === 2" v-loading="loadingFields" class="dam-pane dam-map">
        <div class="dam-col dam-left">
          <div class="dam-col-head">
            <span>模型入参</span>
            <el-button link type="primary" size="small" @click="autoMatch">自动匹配</el-button>
          </div>
          <div class="dam-list">
            <div
              v-for="p in normalizedParams"
              :key="p.key"
              class="dam-param"
              :class="{ selected: selectedParam === p.key, mapped: !!mapping[p.key] }"
              @click="selectParam(p.key)"
            >
              <div class="dam-param-top">
                <span class="dam-param-key">{{ p.key }}</span>
                <span v-if="p.type" class="dam-type">{{ p.type }}</span>
                <span v-if="p.required" class="dam-req">*</span>
                <span v-if="mapping[p.key]" class="dam-tools">
                  <el-button link type="danger" size="small" title="取消关联" @click.stop="clearMapping(p.key)">✕</el-button>
                </span>
              </div>
              <div v-if="mapping[p.key]" class="dam-mapped-path">
                <code :title="mapping[p.key].fieldPath">{{ mapping[p.key].fieldPath }}</code>
              </div>
              <div v-else class="dam-unmapped">未关联，点击后在右侧选择返回字段</div>
            </div>
          </div>
        </div>
        <div class="dam-col dam-right">
          <div class="dam-col-head">
            <span>API 返回字段</span>
            <el-input v-model="fieldSearch" placeholder="搜索字段" clearable size="small" style="width: 180px" />
          </div>
          <div class="dam-list">
            <div
              v-for="f in visibleFields"
              :key="f.path"
              class="dam-field"
              :class="{ disabled: !f.selectable, picked: isPicked(f.path) }"
              :style="{ paddingLeft: (12 + f.depth * 16) + 'px' }"
              @click="pickField(f)"
            >
              <span class="dam-field-name" :title="f.path">{{ f.name }}</span>
              <el-tag v-if="f.type === 'Array'" size="small" effect="plain" class="dam-arr">取全部</el-tag>
              <span class="dam-sample">{{ f.sample }}</span>
            </div>
            <el-empty v-if="!visibleFields.length" :image-size="50" description="暂无字段" />
          </div>
        </div>
      </div>
    </div>

    <template #footer>
      <div class="dialog-footer dam-foot">
        <div>
          <el-button @click="emit('update:modelValue', false)">取 消</el-button>
          <el-button v-if="step === 2" @click="step = 1">上一步</el-button>
          <el-button type="primary" :loading="loadingFields || saving" @click="handleNext">
            {{ step === 1 ? '下一步' : '确 定' }}
          </el-button>
        </div>
      </div>
    </template>
  </el-dialog>
</template>

<script setup name="DataApiMappingDialog">
import { ref, reactive, computed, getCurrentInstance } from 'vue'
import { ElMessage } from 'element-plus'
import { InfoFilled } from '@element-plus/icons-vue'
import { listModelDataApi, getModelDataApi } from '@/api/model/modelData/modelDataApi'
import { testModelConfig } from '@/api/model/config'
import { getModelTemplate } from '@/api/model/modelData/modelApiMap'

const props = defineProps({
  modelValue: { type: Boolean, default: false },
  params: { type: Array, default: () => [] },
  initialApiId: { type: [Number, String], default: null },
  existingItems: { type: Array, default: () => [] },
  saving: { type: Boolean, default: false }
})
const emit = defineEmits(['update:modelValue', 'confirm'])

const stepsList = [{ name: '选择数据 API' }, { name: '字段映射' }]

const { proxy } = getCurrentInstance()
const { model_access_mode } = proxy.useDict('model_access_mode')

const requestMethodOptions = computed(() => {
  if (model_access_mode.value?.length) return model_access_mode.value
  return [
    { label: 'GET', value: 'GET' },
    { label: 'POST', value: 'POST' },
    { label: 'PUT', value: 'PUT' },
    { label: 'DELETE', value: 'DELETE' }
  ]
})

function getRequestMethodLabel(value) {
  if (value === null || value === undefined || value === '') return ''
  const option = requestMethodOptions.value.find(opt => String(opt.value) === String(value))
  return option ? String(option.label).toUpperCase() : String(value).toUpperCase()
}
const step = ref(1)
const activeStep = computed(() => step.value - 1)

const apiQuery = reactive({ name: '', pageNum: 1, pageSize: 10 })
const apiList = ref([])
const apiTotal = ref(0)
const apiLoading = ref(false)
const selectedRow = ref(null)
const loadingFields = ref(false)
const fields = ref([])
const fieldSearch = ref('')
const mapping = reactive({})
const selectedParam = ref('')

const normalizedParams = computed(() =>
  (props.params || []).map(p => ({
    key: p.key || p.name,
    title: p.title || p.key || p.name,
    type: p.type || '',
    required: !!p.required
  }))
)

const hintText = computed(() => {
  if (step.value === 1) {
    return '请选择要接入的数据 API，可通过搜索框输入接口名称或用途关键词快速查找，点击列表中的一行即可选中。'
  }
  return '先点击左侧模型入参，再点击右侧对应的 API 返回字段即可完成映射；系统已按字段名称自动匹配，其余请手动选择，已关联的字段可点 ✕ 取消。'
})

const flatFields = computed(() => {
  const list = []
  const walk = nodes => {
    nodes.forEach(n => {
      list.push(n)
      if (n.children && n.children.length) walk(n.children)
    })
  }
  walk(fields.value)
  return list
})

const visibleFields = computed(() => {
  const kw = (fieldSearch.value || '').trim().toLowerCase()
  if (!kw) return flatFields.value
  return flatFields.value.filter(f => f.path.toLowerCase().includes(kw) || f.name.toLowerCase().includes(kw))
})

const mappedCount = computed(() => normalizedParams.value.filter(p => !!mapping[p.key]).length)

function handleOpen() {
  step.value = 1
  selectedParam.value = ''
  fieldSearch.value = ''
  fields.value = []
  Object.keys(mapping).forEach(k => delete mapping[k])
  apiQuery.pageNum = 1
  apiQuery.name = ''
  loadApis()
}

function loadApis() {
  apiLoading.value = true
  listModelDataApi({
    pageNum: apiQuery.pageNum,
    pageSize: apiQuery.pageSize,
    name: apiQuery.name || undefined
  }).then(res => {
    const rows = (res.data?.rows || []).filter(i => i.validFlag !== false && i.delFlag !== true)
    apiList.value = rows
    apiTotal.value = res.data?.total || 0
    selectedRow.value = props.initialApiId ? (rows.find(r => String(r.id) === String(props.initialApiId)) || null) : null
  }).finally(() => {
    apiLoading.value = false
  })
}

function handleSearch() {
  apiQuery.pageNum = 1
  loadApis()
}

function selectRow(row) {
  if (!row) return
  selectedRow.value = row
}

function formatSample(v) {
  if (Array.isArray(v)) return `[${v.length} 项]`
  if (typeof v === 'string') return `"${v.length > 24 ? v.slice(0, 24) + '…' : v}"`
  if (v === null) return 'null'
  return String(v)
}

function buildFields(obj, prefix = '') {
  if (!obj || typeof obj !== 'object' || Array.isArray(obj)) return []
  return Object.keys(obj).map(key => {
    const value = obj[key]
    const path = prefix ? `${prefix}.${key}` : key
    if (Array.isArray(value)) {
      const node = {
        path,
        name: key,
        type: 'Array',
        sample: `[${value.length} 项]`,
        selectable: true,
        depth: path.split('.').length - 1,
        children: []
      }
      if (value.length && value[0] && typeof value[0] === 'object' && !Array.isArray(value[0])) {
        node.children = buildFields(value[0], `${path}[0]`)
      }
      return node
    }
    if (value && typeof value === 'object') {
      return {
        path,
        name: key,
        type: 'Object',
        sample: '{…}',
        selectable: false,
        depth: path.split('.').length - 1,
        children: buildFields(value, path)
      }
    }
    return {
      path,
      name: key,
      type: typeof value,
      sample: formatSample(value),
      selectable: true,
      depth: path.split('.').length - 1,
      children: []
    }
  })
}

async function fetchApiFields(apiId) {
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
  if (!(testRes.code === 200 && testRes.data && testRes.data.success)) {
    throw new Error(testRes.data?.errorMsg || 'API 调用失败')
  }
  let responseObj
  try {
    responseObj = JSON.parse(testRes.data.responseBody)
  } catch (e) {
    responseObj = { result: testRes.data.responseBody }
  }
  return { apiData, fields: buildFields(responseObj) }
}

function normalizeKey(s) {
  return String(s || '').replace(/[_\-\s]/g, '').toLowerCase()
}

function autoMatch() {
  Object.keys(mapping).forEach(k => delete mapping[k])
  const selectable = flatFields.value.filter(f => f.selectable)
  normalizedParams.value.forEach(p => {
    const hit = selectable.find(f => f.name === p.key) || selectable.find(f => normalizeKey(f.name) === normalizeKey(p.key))
    if (hit) {
      mapping[p.key] = { fieldPath: hit.path, matchSource: 'AUTO' }
    }
  })
}

async function handleNext() {
  if (step.value === 1) {
    if (!selectedRow.value) {
      ElMessage.warning('请先选择一个数据 API')
      return
    }
    const apiId = selectedRow.value.id
    loadingFields.value = true
    try {
      const res = await fetchApiFields(apiId)
      fields.value = res.fields

      let items = []
      if (props.existingItems && props.existingItems.length && String(props.initialApiId) === String(apiId)) {
        items = props.existingItems
      } else {
        try {
          const tplRes = await getModelTemplate(apiId)
          items = tplRes.data?.items || []
        } catch (e) {
          items = []
        }
      }
      Object.keys(mapping).forEach(k => delete mapping[k])
      if (items && items.length) {
        items.forEach(it => {
          if (it.paramKey && it.fieldPath) {
            mapping[it.paramKey] = { fieldPath: it.fieldPath, matchSource: it.matchSource || 'MANUAL' }
          }
        })
      } else {
        autoMatch()
      }
      step.value = 2
      selectedParam.value = ''
      fieldSearch.value = ''
    } catch (e) {
      console.error(e)
      ElMessage.error('获取 API 返回字段失败：' + (e.message || '请检查接口配置'))
    } finally {
      loadingFields.value = false
    }
  } else {
    const items = normalizedParams.value
      .filter(p => mapping[p.key])
      .map(p => ({ paramKey: p.key, fieldPath: mapping[p.key].fieldPath, matchSource: mapping[p.key].matchSource || 'MANUAL' }))
    emit('confirm', { api: selectedRow.value, apiId: selectedRow.value.id, items })
  }
}

function selectParam(key) {
  selectedParam.value = selectedParam.value === key ? '' : key
}

function clearMapping(key) {
  delete mapping[key]
}

function pickField(f) {
  if (!f.selectable) return
  if (!selectedParam.value) {
    ElMessage.warning('请先点击左侧模型入参')
    return
  }
  mapping[selectedParam.value] = { fieldPath: f.path, matchSource: 'MANUAL' }
  selectedParam.value = ''
}

function isPicked(path) {
  return Object.values(mapping).some(m => m.fieldPath === path)
}
</script>

<style lang="scss" scoped>
.dam-body {
  padding: 0;
}

/* 步骤条：搬自 modelManage/add/index.vue */
.steps-inner {
  padding: 0;
  display: flex;
  width: 100%;
  box-sizing: border-box;
  color: #303133;
  transition: 0.3s;
  transform: translateZ(0);
  margin-bottom: 15px;

  &::-webkit-scrollbar {
    height: 5px;
  }

  .zl-step {
    list-style: none;
    width: 100%;
    height: 30px;
    padding: 0;
    margin: 0 auto;
    cursor: pointer;
    display: flex;
    align-items: center;

    li {
      position: relative;
      flex: 1;
      height: 40px;
      display: flex;
      align-items: center;
      justify-content: center;
      background: #d7d8da;
      color: #666;
      font-weight: 500;
      transition: background 0.3s;

      &.step-1 {
        z-index: 4;
        clip-path: polygon(0 0, calc(100% - 20px) 0, 100% 50%, calc(100% - 20px) 100%, 0 100%);
      }

      &.step-2 {
        z-index: 3;
        margin-left: -10px;
        clip-path: polygon(0 0, 100% 0, 100% 100%, 0 100%);

        &::before {
          content: "";
          position: absolute;
          left: 0;
          top: 0;
          width: 20px;
          height: 100%;
          background: #fff;
          clip-path: polygon(0 0, 100% 50%, 0 100%);
          z-index: 2;
        }
      }

      &.statusEnd {
        background: linear-gradient(270deg, #e9effe 0%, #5589fa 100%);
        color: #2666fb !important;
      }

      &.prevStep {
        background: #e9effe !important;
        font-weight: normal;
        font-size: 16px !important;
        color: #2666fb !important;
      }

      &.cur {
        background: #f1f1f5;
        color: #404040;
        font-weight: 500;
      }
    }
  }

  .step-circle {
    width: 26px;
    height: 26px;
    border-radius: 50%;
    background: #f1f1f5;
    display: inline-flex;
    align-items: center;
    justify-content: center;
    font-size: 18px;
    font-weight: bold;
    margin-right: 11px;
    border: 1px solid #b2b2b2;
    flex-shrink: 0;
    transition: all 0.3s;

    &.active {
      background: #2666fb;
      color: #fff;
      border: 1px solid #fff;
    }

    &.prev {
      background: #f1f1f5 !important;
      border: 1px solid #2666fb !important;
      color: #2666fb !important;
    }
  }

  .step-name {
    font-family: PingFang SC, PingFang SC;
    font-weight: 500;
    font-size: 16px;
  }
}

/* 提示条：参考 qOntology GuideTipPanel hint 样式 */
.guide-tip {
  width: 100%;
  padding: 8px 19px;
  position: relative;
  border-radius: 2px;
  box-sizing: border-box;

  &.hint {
    background-color: var(--el-color-primary-light-9);
    border: 1px solid var(--el-color-primary-light-5);

    .tip-icon {
      color: var(--el-color-primary);
    }

    .tip-title {
      font-weight: 400;
      color: var(--el-text-color-regular);
    }
  }

  .tip-header {
    display: flex;
    justify-content: space-between;
    align-items: center;

    .tip-title {
      font-family: 'PingFang SC', 'Microsoft YaHei';
      font-size: 14px;
      line-height: 24px;
      display: flex;
      align-items: center;

      .tip-icon {
        font-size: 16px;
        margin-right: 7px;
        flex-shrink: 0;
      }
    }
  }
}

.mb15 {
  margin-bottom: 15px;
}

.dam-pane {
  min-height: 460px;
}

.dam-map {
  display: flex;
  gap: 12px;
  height: 460px;
}

.dam-col {
  flex: 1;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  display: flex;
  flex-direction: column;
  min-width: 0;
  overflow: hidden;
  background: #fff;
}

.dam-col-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 8px 12px;
  background: #f5f7fa;
  border-bottom: 1px solid #ebeef5;
  font-size: 14px;
  font-weight: 500;
  color: #303133;
}

.dam-list {
  flex: 1;
  overflow-y: auto;
  padding: 6px;
}

.dam-param {
  padding: 8px 10px;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  margin-bottom: 6px;
  cursor: pointer;
  background: #fff;

  &:hover {
    border-color: var(--el-color-primary-light-5);
  }

  &.selected {
    border-color: var(--el-color-primary);
    background: var(--el-color-primary-light-9);
  }

  &.mapped {
    border-left: 3px solid #67c23a;
  }
}

.dam-param-top {
  display: flex;
  align-items: center;
  gap: 6px;
}

.dam-param-key {
  font-family: Consolas, Menlo, monospace;
  font-size: 13px;
  color: #303133;
}

.dam-type {
  font-family: Consolas, Menlo, monospace;
  font-size: 11px;
  color: #909399;
  background: #f4f4f5;
  border-radius: 3px;
  padding: 0 5px;
}

.dam-req {
  color: #f56c6c;
  font-weight: 700;
}

.dam-tools {
  margin-left: auto;
}

.dam-mapped-path {
  margin-top: 5px;

  code {
    font-family: Consolas, Menlo, monospace;
    font-size: 12px;
    color: var(--el-color-primary);
    background: var(--el-color-primary-light-9);
    padding: 1px 6px;
    border-radius: 3px;
    display: inline-block;
    max-width: 100%;
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }
}

.dam-unmapped {
  margin-top: 5px;
  font-size: 12px;
  color: #a8abb2;
}

.dam-field {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 10px;
  border-radius: 3px;
  cursor: pointer;
  font-size: 13px;

  &:hover {
    background: #f5f7fa;
  }

  &.disabled {
    cursor: default;
    color: #a8abb2;

    &:hover {
      background: transparent;
    }

    .dam-field-name {
      color: #909399;
    }
  }

  &.picked {
    background: var(--el-color-primary-light-9);
  }
}

.dam-field-name {
  font-family: Consolas, Menlo, monospace;
  color: #303133;
}

.dam-arr {
  flex-shrink: 0;
}

.dam-sample {
  margin-left: auto;
  font-family: Consolas, Menlo, monospace;
  font-size: 12px;
  color: #909399;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  max-width: 180px;
}

.dam-foot {
  display: flex;
  align-items: center;
  justify-content: flex-end;
}
</style>
