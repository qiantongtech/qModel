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

// 查询模型配置详情列表
export function listModelConfig(query) {
  return request({
    url: '/model/config/list',
    method: 'get',
    params: query
  })
}

// 查询模型配置详情
export function getModelConfig(id) {
  return request({
    url: '/model/config/' + id,
    method: 'get'
  })
}

// 根据模型ID查询模型配置详情
export function getModelConfigByModelId(modelId) {
  return request({
    url: '/model/config/list',
    method: 'get',
    params: { modelId }
  })
}

// 新增模型配置详情
export function addModelConfig(data) {
  return request({
    url: '/model/config',
    method: 'post',
    data: data
  })
}

// 测试模型配置接口调用
export function testModelConfig(data) {
  return request({
    url: '/model/config/test',
    method: 'post',
    data: data
  })
}

// 修改模型配置详情
export function updateModelConfig(data) {
  return request({
    url: '/model/config',
    method: 'put',
    data: data
  })
}

// 删除模型配置详情
export function delModelConfig(id) {
  return request({
    url: '/model/config/' + id,
    method: 'delete'
  })
}
