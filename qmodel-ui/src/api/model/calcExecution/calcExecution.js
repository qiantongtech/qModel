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

// 查询模型计算执行记录列表
export function listCalcExecution(query) {
  return request({
    url: '/model/calcExecution/list',
    method: 'get',
    params: query
  })
}

// 查询模型计算执行记录详细
export function getCalcExecution(id) {
  return request({
    url: '/model/calcExecution/' + id,
    method: 'get'
  })
}

// 新增模型计算执行记录
export function addCalcExecution(data) {
  return request({
    url: '/model/calcExecution',
    method: 'post',
    data: data
  })
}

// 修改模型计算执行记录
export function updateCalcExecution(data) {
  return request({
    url: '/model/calcExecution',
    method: 'put',
    data: data
  })
}

// 删除模型计算执行记录
export function delCalcExecution(id) {
  return request({
    url: '/model/calcExecution/' + id,
    method: 'delete'
  })
}
