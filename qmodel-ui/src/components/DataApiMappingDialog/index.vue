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
          ref="apiTableRef"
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

      <!-- 第二步：字段映射（表格 + 下拉，沿用系统 el-table / el-select 风格） -->
      <div v-show="step === 2" v-loading="loadingFields" class="dam-pane">
        <el-table :data="normalizedParams" stripe style="width: 100%">
          <el-table-column label="入参" min-width="240">
            <template #default="{ row }">
              <div>{{ row.key }}<span v-if="row.required" class="dam-req">*</span></div>
              <div v-if="row.description && row.description !== row.title" class="dam-param-desc">{{ row.description }}</div>
            </template>
          </el-table-column>
          <el-table-column label="类型" width="110" align="center">
            <template #default="{ row }">
              <dict-tag :options="paramTypeOptions" :value="row.type" />
            </template>
          </el-table-column>
          <el-table-column label="状态" width="110" align="center">
            <template #default="{ row }">
              <dict-tag :options="bindStatusOptions" :value="mapping[row.key] ? '1' : '0'" />
            </template>
          </el-table-column>
          <el-table-column label="映射参数" min-width="340">
            <template #default="{ row }">
              <el-select
                :model-value="mapping[row.key]?.fieldPath || ''"
                clearable
                filterable
                :filter-method="handleFieldFilter"
                placeholder="请选择映射参数"
                style="width: 100%"
                @update:model-value="val => setMapping(row.key, val)"
                @visible-change="handleFieldVisibleChange"
              >
                <el-option
                  v-for="f in visibleFields"
                  :key="f.path"
                  :label="f.path"
                  :value="f.path"
                >
                  <div class="dam-opt" :style="{ paddingLeft: (f.depth * 18) + 'px' }">
                    <span
                      v-if="f.children && f.children.length"
                      class="dam-opt-toggle"
                      :class="{ expanded: !collapsedPaths[f.path] }"
                      @click.stop="toggleCollapse(f.path)"
                    >
                      <el-icon><ArrowRight /></el-icon>
                    </span>
                    <span v-else class="dam-opt-toggle placeholder"></span>
                    <span class="dam-opt-path" :title="f.path">{{ f.path }}</span>
                    <span v-if="f.type === 'object' || f.type === 'array'" class="dam-opt-kind">
                      {{ f.type === 'array' ? '数组' : '对象' }}
                    </span>
                    <span v-else-if="f.sample !== ''" class="dam-opt-sample" :title="f.sample">{{ f.sample }}</span>
                  </div>
                </el-option>
              </el-select>
            </template>
          </el-table-column>
        </el-table>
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
import { ref, reactive, computed, getCurrentInstance, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import { InfoFilled, ArrowRight } from '@element-plus/icons-vue'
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
// 状态、类型字典：暂前端写死，后续补入系统字典表后改为 proxy.useDict
const bindStatusOptions = [
  { label: '已绑定', value: '1', elTagType: 'success' },
  { label: '未绑定', value: '0', elTagType: 'info' }
]
const paramTypeOptions = [
  { label: 'String', value: 'String', elTagType: 'info' },
  { label: 'Number', value: 'Number', elTagType: 'primary' },
  { label: 'Integer', value: 'Integer', elTagType: 'primary' },
  { label: 'Boolean', value: 'Boolean', elTagType: 'warning' },
  { label: 'Object', value: 'Object', elTagType: 'success' },
  { label: 'Array', value: 'Array', elTagType: 'success' },
  { label: 'File', value: 'File', elTagType: 'warning' }
]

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
const apiTableRef = ref(null)
const apiList = ref([])
const apiTotal = ref(0)
const apiLoading = ref(false)
const selectedRow = ref(null)
const loadingFields = ref(false)
const fields = ref([])
const mapping = reactive({})
const collapsedPaths = reactive({})
const fieldQuery = ref('')

const normalizedParams = computed(() =>
  (props.params || []).map(p => ({
    key: p.key || p.name,
    title: p.title || p.key || p.name,
    description: p.description || '',
    type: p.type || '',
    required: !!p.required
  }))
)

const hintText = computed(() => {
  if (step.value === 1) {
    return '选择为模型入参提供数据的数据 API：调试和运行时将调用该接口，并把返回结果按字段映射填充到模型入参。'
  }
  return '系统已把同名返回字段自动绑定到对应入参；其余入参在「映射参数」下拉中选择接口返回的字段即可，未绑定的入参仍可手动填写。'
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

// 下拉展示：搜索时展示全部命中项，否则按树形层级展示（默认展开，支持点击箭头折叠）
const visibleFields = computed(() => {
  const kw = (fieldQuery.value || '').trim().toLowerCase()
  if (kw) {
    return flatFields.value.filter(f => f.path.toLowerCase().includes(kw))
  }
  const list = []
  const walk = nodes => {
    nodes.forEach(n => {
      list.push(n)
      if (n.children && n.children.length && !collapsedPaths[n.path]) walk(n.children)
    })
  }
  walk(fields.value)
  return list
})

function handleFieldFilter(val) {
  fieldQuery.value = val || ''
}

function handleFieldVisibleChange(visible) {
  if (!visible) fieldQuery.value = ''
}

function toggleCollapse(path) {
  collapsedPaths[path] = !collapsedPaths[path]
}

function resetFieldTreeState() {
  Object.keys(collapsedPaths).forEach(k => delete collapsedPaths[k])
  fieldQuery.value = ''
}

function handleOpen() {
  step.value = 1
  fields.value = []
  resetFieldTreeState()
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
    nextTick(() => apiTableRef.value?.setCurrentRow(selectedRow.value))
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
  if (v === null) return 'null'
  if (typeof v === 'string') return `"${v.length > 24 ? v.slice(0, 24) + '…' : v}"`
  if (typeof v === 'object') return ''
  return String(v)
}

function buildFields(obj, prefix = '') {
  if (!obj || typeof obj !== 'object' || Array.isArray(obj)) return []
  return Object.keys(obj).map(key => {
    const value = obj[key]
    const path = prefix ? `${prefix}.${key}` : key
    const node = {
      path,
      name: key,
      type: 'string',
      sample: '',
      depth: path.split('.').length - 1,
      children: []
    }
    if (Array.isArray(value)) {
      node.type = 'array'
      if (value.length && value[0] && typeof value[0] === 'object' && !Array.isArray(value[0])) {
        node.children = buildFields(value[0], `${path}[0]`)
      }
      return node
    }
    if (value && typeof value === 'object') {
      node.type = 'object'
      node.children = buildFields(value, path)
      return node
    }
    node.type = typeof value
    node.sample = formatSample(value)
    return node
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

function normalizeType(t) {
  const s = String(t || '').toLowerCase()
  return s === 'integer' ? 'number' : s
}

function autoMatch() {
  Object.keys(mapping).forEach(k => delete mapping[k])
  normalizedParams.value.forEach(p => {
    const hit = flatFields.value.find(f =>
      (f.name === p.key || normalizeKey(f.name) === normalizeKey(p.key)) &&
      (!p.type || !f.type || normalizeType(f.type) === normalizeType(p.type))
    )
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
      resetFieldTreeState()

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

function setMapping(key, val) {
  if (!val) {
    delete mapping[key]
  } else {
    mapping[key] = { fieldPath: val, matchSource: 'MANUAL' }
  }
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

.dam-req {
  color: var(--el-color-danger);
  margin-left: 2px;
}

.dam-param-desc {
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.dam-opt {
  display: flex;
  align-items: center;
  gap: 6px;
  width: 100%;
  min-width: 0;
}

/* 层级展开箭头：与模型分类树表 el-table__expand-icon 一致的图标、颜色与旋转方向 */
.dam-opt-toggle {
  width: 16px;
  height: 16px;
  flex-shrink: 0;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  color: var(--el-text-color-regular);
  cursor: pointer;
  transition: transform var(--el-transition-duration-fast) ease-in-out;

  &.expanded {
    transform: rotate(90deg);
  }

  &.placeholder {
    visibility: hidden;
    cursor: default;
  }
}

.dam-opt-path {
  flex: 1;
  min-width: 0;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.dam-opt-sample {
  flex-shrink: 0;
  max-width: 45%;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.dam-opt-kind {
  flex-shrink: 0;
  font-size: 12px;
  color: var(--el-text-color-placeholder);
}

.dam-foot {
  display: flex;
  align-items: center;
  justify-content: flex-end;
}
</style>
