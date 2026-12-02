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

// 查询模型计算任务列表
export function listCalc(query) {
  return request({
    url: '/model/calc/list',
    method: 'get',
    params: query
  })
}

// 查询模型计算任务详细
export function getCalc(id) {
  return request({
    url: '/model/calc/' + id,
    method: 'get'
  })
}

// 新增模型计算任务
export function addCalc(data) {
  return request({
    url: '/model/calc',
    method: 'post',
    data: data
  })
}

// 修改模型计算任务
export function updateCalc(data) {
  return request({
    url: '/model/calc',
    method: 'put',
    data: data
  })
}

// 删除模型计算任务
export function delCalc(id) {
  return request({
    url: '/model/calc/' + id,
    method: 'delete'
  })
}

// 提交计算任务（加入优先级队列，异步执行）
export function executeCalc(id) {
  return request({
    url: '/model/calc/execute',
    method: 'post',
    params: { id: id }
  })
}

// 终止计算任务（取消当前排队中或运行中的任务）
export function cancelCalc(id) {
  return request({
    url: '/model/calc/cancel',
    method: 'post',
    params: { id: id }
  })
}
