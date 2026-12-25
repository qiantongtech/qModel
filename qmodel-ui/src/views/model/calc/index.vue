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
  <div class="app-container" ref="app-container">
    <!-- 搜索表单 -->
    <div class="pagecont-top" v-show="showSearch">
      <el-form
        class="btn-style"
        :model="queryParams"
        ref="queryRef"
        :inline="true"
        label-width="75px"
        @submit.prevent
      >
        <el-form-item label="任务名称" prop="name">
          <el-input
            class="el-form-input-width"
            v-model="queryParams.name"
            placeholder="请输入任务名称"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="模型名称" prop="modelName">
          <el-input
            class="el-form-input-width"
            v-model="queryParams.modelName"
            placeholder="请输入模型名称"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="任务状态" prop="status">
          <el-select
            class="el-form-input-width"
            v-model="queryParams.status"
            placeholder="请选择任务状态"
            clearable
          >
            <el-option
              v-for="dict in model_calc_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button
            plain
            type="primary"
            @click="handleQuery"
            @mousedown="(e) => e.preventDefault()"
          >
            <i class="iconfont-mini icon-a-zu22377 mr5"></i>查询
          </el-button>
          <el-button @click="resetQuery" @mousedown="(e) => e.preventDefault()">
            <i class="iconfont-mini icon-a-zu22378 mr5"></i>重置
          </el-button>
        </el-form-item>
      </el-form>
    </div>

    <!-- 列表区域 -->
    <div class="pagecont-bottom">
      <div class="justify-between mb15">
        <el-row :gutter="15" class="btn-style">
          <el-col :span="1.5">
            <el-button
              type="primary"
              plain
              @click="handleAdd"
              v-hasPermi="['model:calc:calc:add']"
              @mousedown="(e) => e.preventDefault()"
            >
              <i class="iconfont-mini icon-xinzeng mr5"></i>新增
            </el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button
              type="danger"
              plain
              icon="Delete"
              :disabled="multiple"
              @click="handleDelete"
              v-hasPermi="['model:calc:calc:remove']"
              @mousedown="(e) => e.preventDefault()"
            >删除</el-button>
          </el-col>
        </el-row>
        <div class="justify-end top-right-btn">
          <right-toolbar
            v-model:showSearch="showSearch"
            @queryTable="getList"
            :columns="columns"
          ></right-toolbar>
        </div>
      </div>

      <el-table
        stripe
        v-loading="loading"
        :data="calcList"
        @selection-change="handleSelectionChange"
        :default-sort="defaultSort"
        @sort-change="handleSortChange"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column
          v-if="getColumnVisibility(0)"
          label="编号"
          align="center"
          prop="id"
          width="80"
          :show-overflow-tooltip="{ effect: 'light' }"
          sortable="custom"
          :sort-orders="['descending', 'ascending']"
        />
        <el-table-column
          v-if="getColumnVisibility(1)"
          label="任务名称"
          align="left"
          prop="name"
          min-width="200"
          :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            {{ scope.row.name || '-' }}
          </template>
        </el-table-column>
        <el-table-column
          v-if="getColumnVisibility(2)"
          label="模型名称"
          align="left"
          prop="modelName"
          min-width="220"
          :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            <div class="model-name-cell" style="display: inline-flex; align-items: center; white-space: nowrap; gap: 6px; vertical-align: middle;">
              <span>{{ scope.row.modelName || '-' }}</span>
              <dict-tag
                :options="model_access_type"
                :value="getAccessTypeByCalcType(scope.row.calcType)"
              />
            </div>
          </template>
        </el-table-column>
        <el-table-column
          v-if="getColumnVisibility(3)"
          label="任务状态"
          align="center"
          prop="status"
          width="120"
          :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            <dict-tag :options="model_calc_status" :value="scope.row.status" />
          </template>
        </el-table-column>
        <el-table-column
          v-if="getColumnVisibility(4)"
          label="优先级"
          align="center"
          prop="priority"
          width="100"
          :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            <dict-tag :options="model_calc_priority" :value="scope.row.priority" />
          </template>
        </el-table-column>
        <el-table-column
            v-if="getColumnVisibility(7)"
            label="耗时"
            align="center"
            prop="duration"
            width="100"
            :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            {{ formatDuration(scope.row.duration) }}
          </template>
        </el-table-column>
        <el-table-column
            v-if="getColumnVisibility(8)"
            label="备注"
            align="left"
            prop="remark"
            min-width="220"
            :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            {{ scope.row.remark || scope.row.description || '-' }}
          </template>
        </el-table-column>
        <el-table-column
          v-if="getColumnVisibility(5)"
          label="创建人"
          align="center"
          prop="createBy"
          width="100"
          :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            {{ scope.row.createBy || '-' }}
          </template>
        </el-table-column>
        <el-table-column
          v-if="getColumnVisibility(6)"
          label="创建时间"
          align="center"
          prop="createTime"
          width="160"
          sortable="custom"
          :sort-orders="['descending', 'ascending']"
          :show-overflow-tooltip="{ effect: 'light' }"
        >
          <template #default="scope">
            {{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}') }}
          </template>
        </el-table-column>

        <el-table-column
          label="操作"
          align="center"
          class-name="small-padding fixed-width"
          fixed="right"
          width="240"
        >
          <template #default="scope">
            <el-button
              link
              type="primary"
              icon="View"
              @click="handleDetail(scope.row)"
              v-hasPermi="['model:calc:calc:query']"
            >详情</el-button>
            <el-button
              link
              type="primary"
              icon="RefreshRight"
              @click="handleRecalc(scope.row)"
            >重新运行</el-button>

            <el-popover placement="bottom" :width="120" trigger="click">
              <template #reference>
                <el-button link type="primary" icon="ArrowDown">更多</el-button>
              </template>
              <div class="task-action-list">
                <el-button
                  v-if="scope.row.status === 1"
                  link
                  type="primary"
                  icon="CircleClose"
                  @click="handleStop(scope.row)"
                  style="margin-left: 0;"
                >终止</el-button>
                <el-button
                  link
                  type="primary"
                  icon="Edit"
                  @click="handleUpdate(scope.row)"
                  v-hasPermi="['model:calc:calc:edit']"
                  style="margin-left: 0;"
                >修改</el-button>
                <el-button
                  link
                  type="danger"
                  icon="Delete"
                  @click="handleDelete(scope.row)"
                  v-hasPermi="['model:calc:calc:remove']"
                  style="margin-left: 0;"
                >删除</el-button>
              </div>
            </el-popover>
          </template>
        </el-table-column>

        <template #empty>
          <div class="emptyBg">
            <img src="@/assets/system/images/no_data/noData.png" alt="" />
            <p>暂无记录</p>
          </div>
        </template>
      </el-table>

      <pagination
        v-show="total > 0"
        :total="total"
        v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize"
        @pagination="getList"
      />
    </div>

    <!-- 新增/编辑 对话框 -->
    <el-dialog
      v-model="open"
      draggable
      destroy-on-close
      width="900px"
      class="dialog calc-dialog"
      :append-to="$refs['app-container']"
      @open="handleDialogOpen"
    >
      <template #header="{ close, titleId, titleClass }">
        <span role="heading" aria-level="2" class="el-dialog__title">
          {{ title }}
        </span>
      </template>
      <div v-loading="apiExecuting">
      <el-form ref="calcRef" :model="form" :rules="rules" label-width="146px" @submit.prevent>
        <!-- 模型选择 -->
        <div class="h2-title">模型选择</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="模型分类" prop="classifyId">
              <el-tree-select
                v-model="form.classifyId"
                :data="classifyTreeOptions"
                :props="{ value: 'id', label: 'name', children: 'children' }"
                :render-after-expand="false"
                placeholder="请选择模型分类"
                filterable
                check-strictly
                style="width: 100%"
                @change="handleClassifyChange"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="模型" prop="modelId">
              <el-select
                v-model="form.modelId"
                placeholder="请选择模型"
                style="width: 100%"
                filterable
                :disabled="form.classifyId == null"
                @change="handleModelChange"
              >
                <el-option
                  v-for="item in filteredModelOptions"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
                  :disabled="item.status != 5"
                >
                  <span>{{ item.name }}</span>
                  <span v-if="item.status != 5" style="color: #999; font-size: 12px; margin-left: 5px;">(未启用)</span>
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="版本" prop="modelVersion">
              <el-select
                v-model="form.modelVersion"
                placeholder="请选择版本"
                style="width: 100%"
                :disabled="true"
              >
                <el-option
                  v-for="item in versionOptions"
                  :key="item.value"
                  :label="item.label"
                  :value="item.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 任务信息 -->
        <div class="h2-title">任务信息</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="任务名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入任务名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="任务描述" prop="description">
              <el-input
                v-model="form.description"
                type="textarea"
                :rows="2"
                placeholder="请输入任务描述"
                maxlength="512个字符"
                show-word-limit
              />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 输入数据绑定 -->

<!--        <el-empty v-if="form.inputParams.length === 0" description="请先选择模型，自动填充输入参数" :image-size="60" />-->

        <!-- 运行策略 -->
        <div class="h2-title">运行策略</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="超时时间" prop="timeoutSeconds">
              <el-input v-model="form.timeoutSeconds" placeholder="请输入超时时间">
                <template #append>秒</template>
              </el-input>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重试次数" prop="maxRetryCount">
              <el-input v-model="form.maxRetryCount" placeholder="请输入重试次数" >
                <template #append>次</template>
              </el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="优先级" prop="priority">
              <el-radio-group v-model="form.priority">
                <el-radio
                  v-for="dict in model_calc_priority"
                  :key="dict.value"
                  :label="Number(dict.value)"
                >{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div class="calc-input-header">
        <div class="h2-title">数据绑定</div>
        <el-button type="primary" class="header-action-btn" @click="openApiSelector">
          <svg-icon icon-class="apigl" class="mr5" style="width: 14px; height: 14px;" />
          选择API
        </el-button>
      </div>
      <el-table :data="form.inputParams" border size="small" style="margin-bottom: 12px">
        <el-table-column label="参数名" width="140">
          <template #default="scope">
            <el-input :model-value="scope.row.name" disabled placeholder="自动填充" />
          </template>
        </el-table-column>
        <el-table-column label="是否必填" width="90" align="center">
          <template #default="scope">
            <span>{{ scope.row.required ? '是' : '否' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="参数值" min-width="220">
          <template #default="scope">
            <!-- 文件类型：使用 FileUpload2 组件 -->
            <FileUpload
                v-if="scope.row.type === 'file'"
                :model-value="scope.row.value || ''"
                :limit="1"
                :file-size="200"
                :drag-flag="false"
                @update:model-value="(val) => scope.row.value = val"
            />
            <!-- 数字类型：使用 el-input-number -->
            <el-input-number
                v-else-if="scope.row.type === 'integer' || scope.row.type === 'number'"
                v-model="scope.row.value"
                :placeholder="'请输入' + (scope.row.title || scope.row.name)"
                :precision="scope.row.type === 'integer' ? 0 : 2"
                controls-position="right"
                style="width: 100%"
            />
            <!-- 字符串类型：使用 el-input -->
            <el-input
                v-else
                v-model="scope.row.value"
                :placeholder="'请输入' + (scope.row.title || scope.row.name)"
                clearable
            />
          </template>
        </el-table-column>
        <el-table-column label="类型" width="130">
          <template #default="scope">
            <el-select :model-value="scope.row.type" disabled>
              <el-option label="String" value="string" />
              <el-option label="Integer" value="integer" />
              <el-option label="Number" value="number" />
              <el-option label="File" value="file" />
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="说明" min-width="180">
          <template #default="scope">
            <el-input :model-value="scope.row.description || scope.row.title" disabled />
          </template>
        </el-table-column>
      </el-table>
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
      <div v-if="validateError" class="error-msg" style="margin-bottom: 20px;">
        <el-icon><Warning /></el-icon> {{ validateError }}
      </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button size="mini" @click="cancel">取 消</el-button>
          <el-button type="primary" size="mini" @click="submitForm">提交计算</el-button>
        </div>
      </template>
    </el-dialog>


    <!-- 详情对话框 -->
    <el-dialog
      v-model="openDetail"
      draggable
      destroy-on-close
      width="800px"
      class="dialog"
      :append-to="$refs['app-container']"
    >
      <template #header="{ close, titleId, titleClass }">
        <span role="heading" aria-level="2" class="el-dialog__title">
          {{ detailTitle }}
        </span>
      </template>
      <el-form :model="form" label-width="146px">
        <div class="h2-title">基础信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="任务名称">
              <div>{{ form.name || '-' }}</div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="模型分类">
              <div>{{ form.classifyName || '-' }}</div>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="模型名称">
              <div>{{ form.modelName || '-' }}</div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="版本号">
              <div>{{ form.modelVersion || '-' }}</div>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="任务描述">
              <div>{{ form.description || '-' }}</div>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="创建时间">
              <div>{{ parseTime(form.createTime) || '-' }}</div>
            </el-form-item>
          </el-col>
        </el-row>

        <div class="h2-title">输入参数</div>
        <el-table v-if="form.inputParams && form.inputParams.length > 0" :data="form.inputParams" border size="small">
          <el-table-column label="参数名" prop="name" width="140" />
          <el-table-column label="参数值" prop="value" />
          <el-table-column label="类型" prop="type" width="120" />
          <el-table-column label="说明" prop="description" />
        </el-table>
        <el-empty v-else description="暂无数据" :image-size="60" />

        <div class="h2-title">执行结果</div>
        <el-tabs v-model="activeTab">
          <el-tab-pane label="输出参数" name="output">
            <el-table v-if="parseOutputResult(form.outputResult).length > 0" :data="parseOutputResult(form.outputResult)" border size="small">
              <el-table-column label="字段" width="150" />
              <el-table-column label="值" />
            </el-table>
            <el-empty v-else description="暂无数据" :image-size="60" />
          </el-tab-pane>
          <el-tab-pane v-if="form.errorMessage" label="错误日志" name="error">
            <pre style="background: #f5f7fa; padding: 12px; border-radius: 4px; white-space: pre-wrap; font-size: 13px;">{{ form.errorMessage }}</pre>
          </el-tab-pane>
        </el-tabs>

        <div class="h2-title">运行策略</div>
        <el-row :gutter="20">
          <el-col :span="8">
            <el-form-item label="超时时间">
              <div>{{ form.timeoutSeconds || '-' }} 秒</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="重试次数">
              <div>{{ form.retryCount ?? 0 }} / {{ form.maxRetryCount || 0 }}</div>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="优先级">
              <div>
                <dict-tag :options="model_calc_priority" :value="form.priority" />
              </div>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button size="mini" @click="openDetail = false">关 闭</el-button>
        </div>
      </template>
    </el-dialog>
    <!-- 数据 API 字段映射 -->
    <DataApiMappingDialog
      v-model="mappingDialogOpen"
      :params="mappingParams"
      :initial-api-id="form.resourceId"
      :existing-items="taskMappingItems"
      :saving="mappingSaving"
      @confirm="handleMappingConfirm"
    />
  </div>
</template>

<script setup name="Calc">
import { useRouter } from 'vue-router';
import { Warning } from '@element-plus/icons-vue'
import { listCalc, getCalc, delCalc, addCalc, updateCalc, executeCalc, cancelCalc } from '@/api/model/calc/calc'
import { listModel } from '@/api/model/model'
import { listClassify } from '@/api/model/classify'
import { getModelConfigByModelId, testModelConfig } from '@/api/model/config'
import { listModelFileResource } from '@/api/model/modelFileResource'
import { listModelDataApi, getModelDataApi } from '@/api/model/modelData/modelDataApi'
import { getModelBinding, getCalcTemplate, saveTemplate, unbindBinding } from '@/api/model/modelData/modelApiMap'
import DataApiMappingDialog from '@/components/DataApiMappingDialog/index.vue'
import FileUpload from '@/components/FileUpload2'
import { getSchemaDefaultValue } from '@/utils/modelSchema'

const { proxy } = getCurrentInstance()
const router = useRouter()

const {
  model_calc_status,
  model_calc_priority,
  model_access_type,
  model_access_mode,
  model_data_api_type
} = proxy.useDict(
  'model_calc_status',
  'model_calc_priority',
  'model_access_type',
  'model_access_mode',
  'model_data_api_type'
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

// ========== 数据 ==========
const calcList = ref([])
const modelOptions = ref([])          // 所有模型列表
const classifyTreeOptions = ref([])   // 树形分类选项
const versionOptions = ref([])        // 所选模型的版本下拉选项
const inputDefaultValues = ref({})    // 当前模型入参的默认值映射，用于取消 API 绑定时恢复

// 根据分类筛选的模型列表（计算属性）：顶级分类(id=0) = 全部
const filteredModelOptions = computed(() => {
  if (!form.value.classifyId) {
    return modelOptions.value
  }
  if (form.value.classifyId === 0) {
    return modelOptions.value
  }
  return modelOptions.value.filter(m => m.classifyId === form.value.classifyId)
})

const columns = ref([
  { key: 0, label: '编号', visible: true },
  { key: 1, label: '任务名称', visible: true },
  { key: 2, label: '模型名称', visible: true },
  { key: 3, label: '状态', visible: true },
  { key: 4, label: '优先级', visible: true },
  { key: 5, label: '创建人', visible: true },
  { key: 6, label: '创建时间', visible: true },
  { key: 7, label: '耗时', visible: true },
  { key: 8, label: '备注', visible: true }
])

const getColumnVisibility = (key) => {
  const col = columns.value.find((c) => c.key === key)
  return col ? col.visible : true
}

const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const loading = ref(true)
const defaultSort = ref({ prop: 'createTime', order: 'descending' })

const open = ref(false)
const openDetail = ref(false)
const title = ref('')
const detailTitle = ref('计算任务详情')
const activeTab = ref('output')
const validateError = ref('')
const apiSelectorOpen = ref(false)
const apiLoading = ref(false)
const apiOptions = ref([])
const apiSelectedRow = ref(null)
const apiTotal = ref(0)
const apiQuery = ref({
  name: '',
  pageNum: 1,
  pageSize: 10
})
const apiTableRef = ref(null)
const apiExecuting = ref(false)
const mappingDialogOpen = ref(false)
const mappingSaving = ref(false)
const taskMappingItems = ref([])

const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: null,
    modelName: null,
    status: null,
    orderByColumn: 'createTime',
    isAsc: 'desc'
  },
  form: {
    id: null,
    code: '',
    name: '',
    classifyId: null,
    classifyName: '',
    modelId: null,
    modelName: '',
    modelVersion: '',
    accessType: '',
    description: '',
    remark: '',
    inputParams: [],
    outputResult: null,
    timeoutSeconds: 60,
    retryCount: 0,
    maxRetryCount: 3,
    priority: 2,
    errorMessage: '',
    resourceId: null,
    dataApiId: null,
    apiMapId: null,
    resourceCode: '',
    resourceName: '',
    resourceUrl: '',
    resourceMethod: '',
    resourceType: ''
  },
  rules: {
    name: [{ required: true, message: '任务名称不能为空', trigger: 'blur' }],
    classifyId: [{ required: true, message: '请选择模型分类', trigger: 'change' }],
    modelId: [{ required: true, message: '请选择模型', trigger: 'change' }],
    modelVersion: [{ required: true, message: '请选择版本', trigger: 'change' }],
    description: [{ required: false, message: '描述不能为空', trigger: 'blur' }]
  }
})

const { queryParams, form, rules } = toRefs(data)

const selectedApi = computed(() => {
  if (!form.value.resourceId) return null
  return apiOptions.value.find((item) => item.id === form.value.resourceId) || {
    id: form.value.resourceId,
    code: form.value.resourceCode || '',
    name: form.value.resourceName || '已绑定数据 API',
    apiUrl: form.value.resourceUrl || '',
    requestMethod: form.value.resourceMethod || '',
    apiType: form.value.resourceType || ''
  }
})

const mappingParams = computed(() =>
  (form.value.inputParams || []).map(p => ({
    key: p.name || p.key,
    title: p.title || p.name || p.key,
    type: p.type === 'file' ? 'File' : (p.type || 'string').charAt(0).toUpperCase() + (p.type || 'string').slice(1),
    required: !!p.required
  }))
)

// ========== 方法 ==========

function getAccessTypeByCalcType(calcType) {
  if (calcType === 0 || calcType === '0') return 'API'
  if (calcType === 1 || calcType === '1') return 'PYTHON'
  return calcType
}

/** 格式化耗时 */
function formatDuration(duration) {
  if (!duration && duration !== 0) return "-";
  const ms = Number(duration);
  if (ms < 1000) return ms + "ms";
  const s = Math.floor(ms / 1000);
  const remainMs = ms % 1000;
  if (s < 60) return remainMs > 0 ? s + "s " + remainMs + "ms" : s + "s";
  const m = Math.floor(s / 60);
  const remainS = s % 60;
  return remainS > 0 ? m + "min " + remainS + "s" : m + "min";
}

/** 解析输出结果 */
function parseOutputResult(output) {
  if (!output) return []
  try {
    const obj = typeof output === 'string' ? JSON.parse(output) : output
    const result = []
    for (const [k, v] of Object.entries(obj)) {
      if (k !== 'details' && k !== 'error') {
        result.push({ field: k, value: typeof v === 'object' ? JSON.stringify(v) : v })
      }
    }
    return result
  } catch {
    return []
  }
}

/** 查询列表 */
function getList() {
  loading.value = true
  listCalc(queryParams.value).then((response) => {
    calcList.value = response.data.rows
    total.value = response.data.total
    loading.value = false
  }).catch(() => {
    loading.value = false
  })
}

/** 重置搜索 */
function resetQuery() {
  proxy.resetForm('queryRef')
  queryParams.value.pageNum = 1
  getList()
}

/** 搜索 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 选择变化 */
function handleSelectionChange(selection) {
  ids.value = selection.map((item) => item.id)
  single.value = selection.length !== 1
  multiple.value = !selection.length
}

/** 排序 */
function handleSortChange({ prop, order }) {
  queryParams.value.orderByColumn = prop
  queryParams.value.isAsc = order === 'ascending' ? 'asc' : 'desc'
  getList()
}

/** 取消 */
function cancel() {
  open.value = false
  reset()
}

/** 表单重置 */
function reset() {
  validateError.value = ''
  versionOptions.value = []
  inputDefaultValues.value = {}
  taskMappingItems.value = []
  form.value = {
    id: null,
    code: '',
    name: '',
    classifyId: null,
    classifyName: '',
    modelId: null,
    modelName: '',
    modelVersion: '',
    accessType: '',
    calcType: null,
    description: '',
    remark: '',
    inputParams: [],
    outputResult: null,
    timeoutSeconds: 60,
    retryCount: 0,
    maxRetryCount: 3,
    priority: 2,
    errorMessage: '',
    resourceId: null,
    dataApiId: null,
    apiMapId: null,
    resourceCode: '',
    resourceName: '',
    resourceUrl: '',
    resourceMethod: '',
    resourceType: ''
  }
  proxy.resetForm('calcRef')
}

/** 弹窗打开时 */
function handleDialogOpen() {
  loadModelOptions()
  loadClassifyOptions()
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

function applyApiInfo(api) {
  if (!api) return
  form.value.resourceId = api.id
  form.value.dataApiId = api.id
  form.value.resourceCode = api.code || ''
  form.value.resourceName = api.name || ''
  form.value.resourceUrl = api.apiUrl || ''
  form.value.resourceMethod = api.requestMethod || ''
  form.value.resourceType = api.apiType || ''
}

async function applyMappingValues(apiId, items) {
  if (!apiId || !items || !items.length || !form.value.inputParams) return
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
      const param = form.value.inputParams.find(p => (p.name || p.key) === it.paramKey)
      if (!param) return
      if (val !== null && typeof val === 'object') {
        param.value = JSON.stringify(val)
      } else {
        param.value = val === null ? '' : (typeof val === 'number' ? val : String(val))
      }
    })
  } catch (e) {
    console.warn('按映射填充参数失败', e)
  }
}

async function handleMappingConfirm(payload) {
  mappingSaving.value = true
  try {
    applyApiInfo(payload.api)
    taskMappingItems.value = payload.items || []
    mappingDialogOpen.value = false
    await applyMappingValues(payload.apiId, payload.items)
    proxy.$modal.msgSuccess('已应用字段映射')
  } finally {
    mappingSaving.value = false
  }
}

async function loadModelBinding(modelId) {
  if (!modelId) return
  try {
    const res = await getModelBinding(modelId)
    const data = res.data || {}
    if (!data.dataApiId) return
    const apiRes = await getModelDataApi(data.dataApiId)
    const api = apiRes.data || { id: data.dataApiId }
    applyApiInfo(api)
    taskMappingItems.value = data.template?.items || []
    await applyMappingValues(data.dataApiId, taskMappingItems.value)
  } catch (e) {
    console.warn('加载模型映射失败', e)
  }
}

/** 取消绑定 API */
function clearApiSelection() {
  taskMappingItems.value = []
  form.value.resourceId = null
  form.value.dataApiId = null
  form.value.apiMapId = null
  form.value.resourceCode = ''
  form.value.resourceName = ''
  form.value.resourceUrl = ''
  form.value.resourceMethod = ''
  form.value.resourceType = ''

  // 清空已匹配的参数值，恢复为 Schema 中定义的默认值
  if (form.value.inputParams && form.value.inputParams.length > 0) {
    form.value.inputParams.forEach(param => {
      const defaultValue = inputDefaultValues.value[param.name]
      param.value = defaultValue !== undefined ? defaultValue : ''
    })
  }

  proxy.$modal.msgSuccess('已取消 API 绑定，并重置参数值')
}

/** 加载模型选项 */
function loadModelOptions() {
  listModel({ pageNum: 1, pageSize: 999 }).then((res) => {
    let rows = res.data.rows || []
    rows.sort((a, b) => {
      if (a.status == 5 && b.status != 5) return -1
      if (a.status != 5 && b.status == 5) return 1
      return 0
    })
    modelOptions.value = rows
  })
}

/** 加载分类选项 - 参考 modelClassify 构建树形结构 */
function loadClassifyOptions() {
  listClassify({ pageNum: 1, pageSize: 999 }).then((res) => {
    // 构建树形结构（与 modelClassify 一致）
    const top = { id: 0, name: '顶级分类', children: [] }
    top.children = proxy.handleTree(res.data, 'id', 'parentId')
    classifyTreeOptions.value = [top]
  })
}

/** 处理分类选择 - 分类变化时清空模型与版本，强制级联 */
function handleClassifyChange(classifyId) {
  // 获取分类名称（遍历树形结构）
  const findClassifyName = (nodes, id) => {
    for (const node of nodes) {
      if (node.id === id) return node.name
      if (node.children) {
        const found = findClassifyName(node.children, id)
        if (found) return found
      }
    }
    return ''
  }
  form.value.classifyName = findClassifyName(classifyTreeOptions.value, classifyId) || ''

  // 清空模型和版本（强制级联：先选分类，再选模型，再选版本）
  form.value.modelId = null
  form.value.modelName = ''
  form.value.modelVersion = ''
  versionOptions.value = []
  form.value.accessType = ''
  form.value.calcType = null
  form.value.inputParams = []
  form.value.resourceId = null
  form.value.dataApiId = null
  form.value.apiMapId = null
  form.value.resourceName = ''
  taskMappingItems.value = []
  apiOptions.value = []
}

/** 处理模型选择 - 选择模型后自动回填版本号 */
function handleModelChange(modelId) {
  if (!modelId) {
    form.value.modelName = ''
    form.value.modelVersion = ''
    versionOptions.value = []
    form.value.accessType = ''
    form.value.calcType = null
    form.value.inputParams = []
    form.value.resourceId = null
    form.value.dataApiId = null
    form.value.apiMapId = null
    form.value.resourceName = ''
    taskMappingItems.value = []
    return
  }

  // 切换模型时先清空旧的 API 绑定，随后按模型绑定重新填充
  taskMappingItems.value = []
  form.value.resourceId = null
  form.value.dataApiId = null
  form.value.apiMapId = null
  form.value.resourceCode = ''
  form.value.resourceName = ''
  form.value.resourceUrl = ''
  form.value.resourceMethod = ''
  form.value.resourceType = ''

  // 1. 填充模型基本信息
  const model = modelOptions.value.find((m) => m.id === modelId)
  if (model) {
    form.value.modelName = model.name
    form.value.accessType = model.accessType
    // 接入类型映射：API 字符串 -> 0，PYTHON 字符串 -> 1
    form.value.calcType = accessTypeToCalcType(model.accessType)

    // 2. 根据所选模型生成版本下拉选项
    const version = model.version || ''
    if (version) {
      const list = version.includes(',')
        ? version.split(',').map(v => v.trim()).filter(Boolean)
        : [version]
      versionOptions.value = list.map(v => ({ value: v, label: v }))
      form.value.modelVersion = list[0]
    } else {
      versionOptions.value = []
      form.value.modelVersion = ''
    }

    // 3. 自动回填分类信息（如果分类为空或与模型分类不同）
    if (model.classifyId && model.classifyId !== form.value.classifyId) {
      form.value.classifyId = model.classifyId
      // 获取分类名称
      const findClassifyName = (nodes, id) => {
        for (const node of nodes) {
          if (node.id === id) return node.name
          if (node.children) {
            const found = findClassifyName(node.children, id)
            if (found) return found
          }
        }
        return ''
      }
      form.value.classifyName = findClassifyName(classifyTreeOptions.value, model.classifyId) || model.classifyName || ''
    }
  }

  // 4. 根据 accessType 选择不同的 API 获取 inputSchema
  // accessType: 'PYTHON' 或 'API'（大写）
  const isPythonModel = form.value.accessType === 'PYTHON'

  if (isPythonModel) {
    // Python 模型：使用 listModelFileResource 获取 inputSchema
    listModelFileResource({ modelId }).then((res) => {
      const rows = res.data?.rows || []
      if (rows.length > 0) {
        const fileResource = rows[0]
        parseInputSchema(fileResource.inputSchema)
      } else {
        form.value.inputParams = []
      }
      loadModelBinding(modelId)
    }).catch(() => {
      form.value.inputParams = []
    })
  } else {
    // API 模型：使用 getModelConfigByModelId 获取 inputSchema
    getModelConfigByModelId(modelId).then((res) => {
      const config = res.data && res.data.rows ? res.data.rows[0] : (res.data || {})
      parseInputSchema(config.inputSchema)
      loadModelBinding(modelId)
    }).catch(() => {
      form.value.inputParams = []
    })
  }
}

/** 解析 inputSchema 生成参数表格行 */
function parseInputSchema(inputSchema) {
  if (!inputSchema) {
    form.value.inputParams = []
    inputDefaultValues.value = {}
    return
  }

  let schemaObj
  try {
    schemaObj = typeof inputSchema === 'string' ? JSON.parse(inputSchema) : inputSchema
  } catch {
    form.value.inputParams = []
    inputDefaultValues.value = {}
    return
  }

  // 校验 schema 结构
  if (!schemaObj || schemaObj.type !== 'object' || !schemaObj.properties) {
    form.value.inputParams = []
    inputDefaultValues.value = {}
    return
  }

  // 生成参数表格行（参考 onlineTest.vue 的 fieldList computed）
  const props = schemaObj.properties
  const required = schemaObj.required || []
  const defaultValues = {}

  form.value.inputParams = Object.keys(props).map((key) => {
    const p = props[key] || {}
    const rawType = p.type || 'string'
    // format: 'binary' 对应文件上传类型
    const isFile = p.format === 'binary'
    const displayType = isFile ? 'file' : rawType
    // 回填参数定义中设置的默认值
    const schemaDefault = getSchemaDefaultValue(p)
    const value = schemaDefault !== undefined ? schemaDefault : ''
    defaultValues[key] = value

    return {
      key: key,
      name: key,
      title: p.title || key,                      // 参数显示名称
      value: value,                               // 参数值（默认值回填，用户可修改）
      type: displayType,                          // 展示类型
      rawType: rawType,                           // 原始类型
      format: p.format || '',                     // 格式
      description: p.description || p.title || '', // 说明
      required: required.includes(key)            // 是否必填
    }
  })
  inputDefaultValues.value = defaultValues
}

/** 新增 */
function handleAdd() {
  reset()
  open.value = true
  title.value = '新增计算任务'
}

/** 修改 */
function handleUpdate(row) {
  reset()
  const id = row.id
  getCalc(id).then((res) => {
    const data = res.data || {}
    form.value = {
      ...form.value,
      id: data.id,
      code: data.code,
      name: data.name,
      classifyId: data.classifyId,
      classifyName: data.classifyName || '',
      modelId: data.modelId,
      modelName: data.modelName || '',
      modelVersion: data.modelVersion || '',
      // 优先从后端返回的 calcType 映射回 accessType，如果后端没返回则保持空
      accessType: data.accessType || calcTypeToAccessType(data.calcType),
      // 优先用后端已经存的 calcType，没有的话再按 accessType 推断一次（兼容历史数据）
      calcType: (data.calcType != null && data.calcType !== '')
        ? data.calcType
        : accessTypeToCalcType(data.accessType),
      description: data.description || '',
      remark: data.remark || '',
      timeoutSeconds: data.timeoutSeconds ?? 60,
      retryCount: data.retryCount ?? 0,
      maxRetryCount: data.maxRetryCount ?? 3,
      priority: data.priority ?? 2,
      errorMessage: data.errorMessage || '',
      resourceId: data.resourceId || null,
      dataApiId: data.dataApiId || null,
      apiMapId: data.apiMapId || null,
      resourceCode: data.resourceCode || '',
      resourceName: data.resourceName || '',
      resourceUrl: data.resourceUrl || '',
      resourceMethod: data.resourceMethod || '',
      resourceType: data.resourceType || '',
      outputResult: data.outputResult || null,
      // inputParams 解析：字符串的 JSON 格式统一转 params 数组
      inputParams: parseInputParams(data.inputParams)
    }
    title.value = '修改计算任务'
    open.value = true
    if (data.id) {
      getCalcTemplate(data.id).then(tplRes => {
        const tpl = tplRes.data
        if (tpl && tpl.items) {
          taskMappingItems.value = tpl.items
          if (tpl.apiId) {
            applyApiInfo({ id: tpl.apiId, name: form.value.resourceName, code: form.value.resourceCode, apiUrl: form.value.resourceUrl, requestMethod: form.value.resourceMethod, apiType: form.value.resourceType })
          }
        }
      }).catch(() => {})
    }
  })
}

/** 接入方式(字符串) -> 计算类型(Integer)映射 */
function accessTypeToCalcType(accessType) {
  if (accessType == null) return null
  const s = String(accessType).toUpperCase()
  if (s === 'API') return 0
  if (s === 'PYTHON') return 1
  return null
}

/** 计算类型(Integer) -> 接入方式(字符串) 映射 */
function calcTypeToAccessType(calcType) {
  if (calcType === 0 || calcType === '0') return 'API'
  if (calcType === 1 || calcType === '1') return 'PYTHON'
  return ''
}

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

/** 解析 inputParams：兼容字符串 JSON / 对象两种格式 */
function parseInputParams(raw) {
  if (!raw) return []
  if (Array.isArray(raw)) return raw
  try {
    if (typeof raw === 'string') {
      const obj = JSON.parse(raw)
      if (Array.isArray(obj)) return obj
      if (obj && Array.isArray(obj.params)) return obj.params
      return []
    }
    if (raw && typeof raw === 'object' && Array.isArray(raw.params)) {
      return raw.params
    }
  } catch (e) {
    console.warn('parse inputParams failed', raw, e)
  }
  return []
}

/** 详情 - 跳转到详情页 */
function handleDetail(row) {
  router.push({ path: '/model/calc/detail', query: { id: row.id } })
}

/** 提交 */
async function submitForm() {
  validateError.value = ''

  // 1. 校验主表单
  try {
    await proxy.$refs['calcRef'].validate()
  } catch (e) {
    validateError.value = '请检查基础信息的必填项'
    return
  }

  // 2. 校验参数表格
  const hasBoundApi = Number(form.value.calcType) === 0 && !!form.value.resourceId
  const errors = []
  if (!hasBoundApi && form.value.inputParams && form.value.inputParams.length > 0) {
    form.value.inputParams.forEach(param => {
      if (param.required) {
        const value = param.value
        if (value === null || value === undefined || value === '') {
          errors.push(`参数“${param.title || param.name}”不能为空`)
        }
      }
    })
  }
  if (errors.length > 0) {
    validateError.value = errors.join('；')
    return
  }

  // 3. 提交数据
  const submitData = { ...form.value }
  submitData.dataApiId = form.value.resourceId || null
  submitData.apiMapId = form.value.apiMapId || null
  if (Array.isArray(submitData.inputParams)) {
    // 统一补齐 paramCode（执行引擎按该字段读取入参名），避免只存 name/key 时参数被丢弃
    const params = submitData.inputParams.map((item) => ({
      ...item,
      paramCode: item.paramCode || item.name || item.key
    }))
    submitData.inputParams = JSON.stringify({ params })
  }
  if (!submitData.code) {
    const now = new Date()
    const ts = now.getFullYear().toString() +
      String(now.getMonth() + 1).padStart(2, '0') +
      String(now.getDate()).padStart(2, '0') +
      String(now.getHours()).padStart(2, '0') +
      String(now.getMinutes()).padStart(2, '0') +
      String(now.getSeconds()).padStart(2, '0')
    submitData.code = 'CALC_' + ts
  }

  try {
    let savedId = form.value.id
    if (form.value.id) {
      await updateCalc(submitData)
      proxy.$modal.msgSuccess('修改成功')
    } else {
      const addRes = await addCalc(submitData)
      const newId = addRes?.data
      savedId = (typeof newId === 'number' || typeof newId === 'string') ? newId : null
      proxy.$modal.msgSuccess('提交成功')
    }
    // 任务保存后复制一份任务私有映射（不影响模型）
    if (savedId && form.value.resourceId) {
      await saveTemplate({
        apiId: form.value.resourceId,
        calcId: savedId,
        items: taskMappingItems.value || []
      })
    } else if (savedId && form.value.id) {
      await unbindBinding({ calcId: savedId })
    }
    open.value = false
    getList()
  } catch (e) {
    console.error('提交失败', e)
  }
}

/** 终止 */
function handleStop(row) {
  proxy.$modal.confirm(`确认终止任务"${row.name}"？`).then(() => {
    cancelCalc(row.id).then((res) => {
      const ok = res === true || res?.data === true || res?.code === 200
      if (ok || ok === undefined) {
        proxy.$modal.msgSuccess('已终止')
      } else {
        proxy.$modal.msgError(res?.msg || '终止失败，请稍后重试')
      }
      getList()
    })
  })
}

/** 重新计算 */
function handleRecalc(row) {
  proxy.$modal.confirm(`确认重新运行"${row.name}"？`).then(() => {
    executeCalc(row.id).then((res) => {
      const data = res?.data || res
      const executionNo = data?.executionNo ? `，执行批次号：${data.executionNo}` : ''
      proxy.$modal.msgSuccess('已提交重新运行' + executionNo)
      getList()
    })
  })
}

/** 删除 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  const name = row.name || '选中的任务'
  proxy.$modal.confirm('是否确认删除计算任务编号为"' + _ids + '"的数据项？').then(() => {
    return delCalc(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess('删除成功')
  }).catch(() => {})
}

/** 导出 */
function handleExport() {
  proxy.download('model/calc/export', {
    ...queryParams.value
  }, `calc_${new Date().getTime()}.xlsx`)
}

// ========== 初始化 ==========
getList()
</script>

<style lang="scss" scoped>
/*
 * Apply styles only within this component to avoid global pollution
 */

/* General title style, similar to qData */
:deep(.dialog .h2-title) {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin: 8px 0;
  line-height: 1;
  display: flex;
  align-items: center;
}

:deep(.dialog .h2-title)::before {
  display: inline-block;
  content: "";
  width: 6px;
  height: 16px;
  border-radius: 3px;
  background: var(--el-color-primary);
  margin-right: 8px;
}

/* Style for read-only fields in the detail dialog */
:deep(.dialog .el-form[label-width="146px"] .el-form-item__content > div:not([class])) {
  line-height: 32px;
  background-color: #f5f7fa;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  padding: 0 15px;
  color: #606266;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.task-action-list {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin: 0 auto;
  gap: 8px;

  :deep(.el-button) {
    margin: 0 !important;
  }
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

.calc-input-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  margin-top: 14px;
  margin-bottom: 10px;
}

.calc-input-header .h2-title {
  margin: 8px 0;
}

.header-action-btn {
  width: 104px;
  padding: 0;
  display: inline-flex;
  justify-content: center;
  align-items: center;
}

.selected-api-card {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 10px 14px;
  margin-bottom: 12px;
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
}

.selected-api-meta {
  margin-top: 4px;
  color: #7d8b9c;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.api-selector-form {
  margin-bottom: 14px;
}

:deep(.calc-dialog.el-dialog) {
  max-height: 90vh;
  margin-top: 5vh !important;
  margin-bottom: 5vh !important;
  display: flex;
  flex-direction: column;
}

:deep(.calc-dialog .el-dialog__header) {
  flex: 0 0 auto;
}

:deep(.calc-dialog .el-dialog__body) {
  flex: 1 1 auto;
  min-height: 0;
  overflow-y: auto;
  overflow-x: hidden;
  padding: 0 20px 20px;
}

:deep(.calc-dialog .el-dialog__footer) {
  flex: 0 0 auto;
  background: #fff;
  border-top: 1px solid #ebeef5;
  padding: 14px 20px;
}
</style>
