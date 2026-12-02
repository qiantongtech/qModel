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
    import TaskHandle from '../components/task/handler/task.vue';

    import { ref, reactive, onMounted } from 'vue';

    import { getTask, queryMineTask } from '../api/task';

    import pagination from '../components/pagination.vue';
    import { Picture, DocumentCopy, Position } from '@element-plus/icons-vue';
    import { copyToBoard, isNotBlank } from '../utils/objutil';

    const loading = ref(false);
    const total = ref(0);

    const copy = (value) => {
        copyToBoard(value);
    };

    const queryParams = reactive({
        pageNum: 1,
        pageSize: 10
    });

    const roleList = ref();

    const taskHandler = ref();
    /**
     * 点击开始处理
     * @param row
     */
    const deal = (row) => {
        getTask(row.taskId).then((res) => {
            var d = {
                taskId: row.taskId,
                processInstanceId: row.processInstanceId,
                flowId: row.flowId
            };

            taskHandler.value.deal(d);
        });
    };

    //流程编码的表格宽度
    const processInstanceBizCodeWidth = ref(200);

    /**
     * 查询
     */
    function handleQuery() {
        loading.value = true;
        queryMineTask(queryParams)
            .then(({ data }) => {
                for (var itm of data.records) {
                    let number = itm.processInstanceBizCode?.length * 12;
                    if (number > processInstanceBizCodeWidth.value) {
                        processInstanceBizCodeWidth.value = number;
                    }
                }
                roleList.value = data.records;
                total.value = data.total;
            })
            .finally(() => {
                loading.value = false;
            });
    }
    import { LocationQuery, LocationQueryValue, useRoute, useRouter } from 'vue-router';

    const route = useRoute();

    onMounted(() => {
        handleQuery();

        const query: LocationQuery = route.query;

        if (isNotBlank(query.taskId)) {
            //跳转过来的
            deal({ taskId: query.taskId });
        }
    });
</script>

<template>
    <div class="app-container">
		<div class="pagecont-top" style="margin-bottom: 15px">
            <el-form
                class="btn-style"
                :model="queryParams"
                ref="queryRef"
                :inline="true"
                label-width="75px"
            >
                <el-form-item label="流程编码" prop="id">
                    <el-input
                        class="el-form-input-width"
                        v-model="queryParams.id"
                        placeholder="请输入流程编码"
                        clearable
                    />
                </el-form-item>

                <el-form-item label="发起人" prop="leader">
                    <el-input
                        class="el-form-input-width"
                        v-model="queryParams.leader"
                        placeholder="请输入发起人"
                        clearable
                    />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary">
                        <i class="iconfont-mini icon-a-chaxunxianxing mr5"></i>查询
                    </el-button>
                    <el-button>
                        <i class="iconfont-mini icon-a-shuaxinxianxing mr5"></i>重置
                    </el-button>
                </el-form-item>
            </el-form>
        </div>
        <el-card shadow="never">
            <el-table
                ref="dataTableRef"
                v-loading="loading"
                :data="roleList"
                highlight-current-row

            >
                <el-table-column label="分组" prop="groupName" min-width="100" />
                <el-table-column label="流程" prop="processName" min-width="200" />
                <el-table-column
                    label="编码"
                    prop="processInstanceBizCode"
                    :width="processInstanceBizCodeWidth"
                >
                    <template #default="scope">
                        <el-text>
                            <el-icon @click="copy(scope.row.processInstanceBizCode)">
                                <DocumentCopy />
                            </el-icon>
                            {{ scope.row.processInstanceBizCode }}
                        </el-text>
                    </template>
                </el-table-column>
                <el-table-column label="发起人" prop="rootUserName" width="150" />
                <el-table-column label="发起时间" prop="startTime" width="180" />
                <el-table-column label="当前节点" prop="taskName" width="150" />
                <el-table-column label="任务时间" prop="taskCreateTime" width="180" />

                <el-table-column fixed="right" width="100" label="操作">
                    <template #default="scope">
                        <el-button type="primary" size="small" link @click="deal(scope.row)">
                            <el-icon>
                                <Position />
                            </el-icon>
                            开始处理
                        </el-button>
                    </template>
                </el-table-column>
            </el-table>

            <pagination
                v-if="total > 0"
                v-model:total="total"
                v-model:page="queryParams.pageNum"
                v-model:limit="queryParams.pageSize"
                @pagination="handleQuery"
                class="pagination-container"
            />
        </el-card>
        <task-handle ref="taskHandler" @taskSubmitEvent="handleQuery"></task-handle>
    </div>
</template>
