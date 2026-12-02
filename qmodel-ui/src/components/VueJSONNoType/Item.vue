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
    <div>
        <el-row
            :style="'padding-left: ' + (newdeep - 1) * 15 + 'px; margin-top: 5px'"
            v-if="isItDisplayed"
        >
            <div class="item" v-if="rootFlag">
                <div
                    :class="
                        size == 'mini'
                            ? 'item-control-mini'
                            : size == 'small'
                            ? 'item-control-small'
                            : 'item-control-medium'
                    "
                    v-if="isItDisplayed"
                    @click="hidden = !hidden"
                >
                    <el-link :underline="false" v-if="item.childs != null">
                        <i
                            :class="
                                hidden ? 'el-icon-caret-right' : 'el-icon-caret-bottom el-icon-blue'
                            "
                        ></i>
                    </el-link>
                    <i v-else style="margin-left: 14px"></i>
                </div>
                <div class="item-value item-cell input-cell" v-if="item.remark != ''">
                    <el-input
                        :size="size"
                        v-model="item.remark"
                        placeholder="备注说明"
                        :disabled="true"
                        @change="addIllustrate(item)"
                        :class="
                            size == 'mini'
                                ? 'el-width-mini'
                                : size == 'small'
                                ? 'el-width-small'
                                : 'el-width-medium'
                        "
                    >
                    </el-input>
                </div>
                <div class="item-value item-cell">
                    <el-input
                        :size="size"
                        v-model="item.value"
                        v-if="item.type != 'Array' && item.type != 'Object'"
                        :class="
                            size == 'mini'
                                ? 'el-width-mini'
                                : size == 'small'
                                ? 'el-width-small'
                                : 'el-width-medium'
                        "
                    ></el-input>
                    <el-input-number
                        v-model="item.value"
                        v-else-if="item.type == 'Number'"
                        :size="size"
                        :class="
                            size == 'mini'
                                ? 'el-width-mini'
                                : size == 'small'
                                ? 'el-width-small'
                                : 'el-width-medium'
                        "
                    ></el-input-number>
                    <el-radio-group
                        v-model="item.value"
                        v-else-if="item.type == 'Boolean'"
                        :class="
                            size == 'mini'
                                ? 'el-width-mini'
                                : size == 'small'
                                ? 'el-width-small'
                                : 'el-width-medium'
                        "
                    >
                        <el-radio class="el-radio" :label="true">是</el-radio>
                        <el-radio class="el-radio" :label="false">否</el-radio>
                    </el-radio-group>
                </div>
                <div
                    :class="
                        size == 'mini'
                            ? 'item-control-mini'
                            : size == 'small'
                            ? 'item-control-small'
                            : 'item-control-medium'
                    "
                    v-if="deleteFlag"
                >
                    <el-tooltip
                        class="item-control-cell"
                        content="添加子元素"
                        placement="top"
                        v-if="item.type == 'Array'"
                    >
                        <el-link :underline="false" @click="addItem()"
                            ><i class="el-icon-plus el-icon-blue"></i
                        ></el-link>
                    </el-tooltip>
                    <el-popconfirm
                        title="确定删除当前节点吗？"
                        @confirm="delItem"
                        v-if="!item.isRoot && item.type != 'Array'"
                    >
                        <el-link :underline="false" class="item-control-cell"
                            ><i class="el-icon-close el-icon-dim"></i
                        ></el-link>
                    </el-popconfirm>
                </div>
            </div>
        </el-row>
        <div :style="styleHidden">
            <template v-if="item.childs && item.type == 'Object'">
                <span v-for="(child, index) in item.childs" :key="index">
                    <VueJsonItem
                        :size="size"
                        :item="child"
                        :parent="item"
                        :delete-flag="deleteFlag"
                        :names="names"
                        :deep="newdeep"
                        :openFlag="openFlag"
                        @addIllustrate="addIllustrate"
                    />
                </span>
            </template>
            <template v-if="item.childs && item.type == 'Array'">
                <span v-for="(child, index) in item.childs" :key="index">
                    <VueJsonItem
                        :size="size"
                        :item="child"
                        :parent="item"
                        :delete-flag="deleteFlag"
                        :index="index"
                        :names="names"
                        :deep="newdeep"
                        :openFlag="openFlag"
                        @addIllustrate="addIllustrate"
                    />
                </span>
            </template>
        </div>
    </div>
</template>

<script setup>
    import { ref, computed, onMounted } from 'vue';

    // Define component name
    defineOptions({
        name: 'VueJsonItem'
    });

    // Props
    const props = defineProps({
        item: {
            type: Object,
            default: () => ({
                key: '',
                value: '',
                type: '',
                remark: ''
            })
        },
        names: {
            type: Array
        },
        parent: {
            type: Object
        },
        index: {
            type: Number,
            default: 0
        },
        deep: {
            type: Number,
            default: 0
        },
        size: {
            type: String,
            default: 'small'
        },
        rootFlag: {
            type: Boolean,
            default: true
        },
        openFlag: {
            type: Boolean,
            default: true
        },
        deleteFlag: {
            type: Boolean,
            default: true
        }
    });

    // Emits
    const emit = defineEmits(['addIllustrate']);

    // Reactive data
    const hidden = ref(!props.openFlag);
    const newdeep = computed(() => props.deep + 1);
    const options = ref([
        { value: 'String', labal: 'String' },
        { value: 'Object', labal: 'Object' },
        { value: 'Array', labal: 'Array' },
        { value: 'Number', labal: 'Number' },
        { value: 'Boolean', labal: 'Boolean' }
    ]);
    const rootOptions = ref([
        { value: 'Object', labal: 'Object' },
        { value: 'Array', labal: 'Array' }
    ]);

    // Computed properties
    const isItDisplayed = computed(() => {
        return (
            props.item.key.indexOf('success') == -1 &&
            props.item.key.indexOf('Success') == -1 &&
            props.item.key.indexOf('code') == -1 &&
            props.item.key.indexOf('Code') == -1 &&
            props.item.key.indexOf('message') == -1 &&
            props.item.key.indexOf('Message') == -1 &&
            props.item.key.indexOf('token') == -1
        );
    });

    const styleHidden = computed(() => {
        if (hidden.value) {
            return 'display: none';
        } else {
            return 'display: block';
        }
    });

    // Methods
    /**增加元素 */
    const addItem = () => {
        var childs = props.item.childs;
        var type = props.item.type;
        var count = 0;
        if (childs[childs.length - 1] != undefined) {
            count = parseInt(childs[childs.length - 1].key) + 1;
        }
        console.log();
        var additem = undefined;
        if (type != 'Array') {
            additem = { type: 'String', childs: null, value: null };
        } else {
            additem = {
                key: count,
                type: childs[childs.length - 1].type,
                childs: childs[childs.length - 1].childs,
                value: null
            };
        }
        // Using Array.push instead of Vue.set in Vue 3
        childs.push(additem);
    };

    /**删除元素 */
    const delItem = () => {
        var childs = props.parent.childs;
        var item = props.item;
        for (var i in childs) {
            if (childs[i] == item) {
                childs.splice(i, 1);
            }
        }
    };

    /** 判断key值是否重复 */
    const judgement = (key) => {};

    /** 备注说明添加 */
    const addIllustrate = (item) => {
        emit('addIllustrate', item);
    };

    /**更改类型 */
    const changeSelect = (option) => {
        if (option == 'Array' || option == 'Object') {
            props.item.childs = [];
            props.item.value = null;
        } else if (option == 'Number') {
            props.item.childs = null;
            props.item.value = 0;
        } else if (option == 'Boolean') {
            props.item.childs = null;
            props.item.value = true;
        }
    };

    /**判断是否为空 */
    const isNull = (e) => {
        var flag = false;
        if (e == null || e == '' || e == undefined) {
            flag = true;
        }
        if (e == 0) {
            flag = false;
        }
        return flag;
    };

    /**通过key获取中文 */
    const getName = () => {
        var n = undefined;
        var names = props.names;
        for (var i in names) {
            var name = names[i];
            if (Object.keys(name)[0] == props.item.key) {
                n = name[Object.keys(name)[0]];
                break;
            }
        }
        if (n != undefined) {
            props.item.remark = n;
            console.log(props.item);
        } else {
            props.item.remark = '';
        }
    };

    // Lifecycle hooks
    onMounted(() => {
        getName();
    });
</script>

<style scoped lang="scss">
    /*@import "element-ui/lib/theme-chalk/index.css";*/
    .item {
        display: flex;
    }
    .item-control-mini {
        height: 26px;
        line-height: 24px;
    }
    .item-control-small {
        height: 30px;
        line-height: 28px;
    }
    .item-control-medium {
        height: 32px;
        line-height: 30px;
    }
    .item-control-cell {
        margin-left: 10px;
        font-size: 16px;
    }
    .item-cell {
        padding-left: 10px;
    }
    .el-icon-blue {
        color: #409eff;
    }
    .el-icon-green {
        color: #67c23a;
    }
    .el-icon-dim {
        color: #909399;
    }
    .item-key {
        width: 150px;
    }
    .item-type {
        width: 120px;
    }
    .el-tag {
        text-align: center;
        width: 100px;
    }
    .el-width-medium {
        width: 208.67px;
        height: 34px;
        line-height: 34px;
        text-align: center;
    }
    .el-width-small {
        width: 193.33px;
        height: 30px;
        line-height: 30px;
        text-align: center;
    }
    .el-width-mini {
        width: 178px;
        height: 26px;
        line-height: 26px;
        text-align: center;
    }
    .el-radio {
        height: 32px;
        line-height: 32px;
    }
    .item-name-medium {
        height: 35px;
        line-height: 33px;
    }
    .item-name-small {
        height: 32px;
        line-height: 30px;
    }
    .item-name-mini {
        height: 28px;
        line-height: 26px;
    }
    @media screen and (max-width: 700px) {
        .select-body {
            width: 100px;
        }
        .input-body {
            width: 130px;
        }
    }
</style>
