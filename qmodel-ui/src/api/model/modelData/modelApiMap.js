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

// 按 API 查询模型侧共享映射模板
export function getModelTemplate(apiId) {
  return request({
    url: '/model/apiMap/template',
    method: 'get',
    params: { apiId }
  })
}

// 保存映射模板（calcId 为空为模型共享模板，非空为任务私有副本；带 modelId 时同步模型绑定）
export function saveTemplate(data) {
  return request({
    url: '/model/apiMap/template',
    method: 'post',
    data: data
  })
}

// 查询任务私有映射模板
export function getCalcTemplate(calcId) {
  return request({
    url: '/model/apiMap/calc/' + calcId,
    method: 'get'
  })
}

// 查询模型绑定信息（含模板明细）
export function getModelBinding(modelId) {
  return request({
    url: '/model/apiMap/model/' + modelId,
    method: 'get'
  })
}

// 解除模型/任务绑定
export function unbindBinding(params) {
  return request({
    url: '/model/apiMap/unbind',
    method: 'post',
    params: params
  })
}
