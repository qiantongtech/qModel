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

export function listCompute(query) {
  return request({
    url: '/model/compute/list',
    method: 'get',
    params: query
  })
}

export function getInboundFlow(data) {
  return request({
    url: 'model/compute/getInboundFlow',
    method: 'post',
    data: data
  })
}

// 查询模型计算管理 详细
export function getCompute(id) {
  return request({
    url: '/model/compute/' + id,
    method: 'get'
  })
}

// 新增模型计算管理
export function addCompute(data) {
  return request({
    url: '/model/compute',
    method: 'post',
    data: data
  })
}

// 修改模型计算管理
export function updateCompute(data) {
  return request({
    url: '/model/compute',
    method: 'put',
    data: data
  })
}

// 删除模型计算管理
export function delCompute(id) {
  return request({
    url: '/model/compute/' + id,
    method: 'delete'
  })
}
