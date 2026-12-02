/*
 * This file is part of qModel.
 *
 * Copyright (c) 2025-present Jiangsu Qiantong Technology Co., Ltd.
 *
 * Use, reproduction, modification, and distribution of this file are
 * subject to the terms of the LICENSE file in the project root directory.
 *
 * For both commercial and non-commercial use, you must comply with the
 * requirements in LICENSE to retain the qModel logo, copyright notices,
 * license notices, and attribution information. Any removal, concealment,
 * obscuring, replacement, or modification of such marks or notices requires
 * a separate commercial license obtained in advance from
 * Jiangsu Qiantong Technology Co., Ltd.
 *
 * When reproducing, modifying, or distributing this file or derivative
 * source code, you must retain this file header notice in its entirety.
 *
 * This notice is a summary of the license terms. The LICENSE file governs
 * the specific rights and obligations.
 *
 * Commercial licensing inquiries: `https://docs.qmodel.tech/business/policy.html`
 */

import request from '@/utils/request'

// 查询模型计算任务可视化组件配置列表
export function listCalcWidget(query) {
    return request({
        url: '/model/calcWidget/list',
        method: 'get',
        params: query
    })
}

// 根据计算任务ID查询可视化组件配置列表
export function listCalcWidgetByCalcId(calcId) {
    return request({
        url: '/model/calcWidget/listByCalcId/' + calcId,
        method: 'get'
    })
}

// 查询模型计算任务可视化组件配置详细
export function getCalcWidget(id) {
    return request({
        url: '/model/calcWidget/' + id,
        method: 'get'
    })
}

// 新增模型计算任务可视化组件配置
export function addCalcWidget(data) {
    return request({
        url: '/model/calcWidget',
        method: 'post',
        data: data
    })
}

// 修改模型计算任务可视化组件配置
export function updateCalcWidget(data) {
    return request({
        url: '/model/calcWidget',
        method: 'put',
        data: data
    })
}

// 删除模型计算任务可视化组件配置
export function delCalcWidget(id) {
    return request({
        url: '/model/calcWidget/' + id,
        method: 'delete'
    })
}
