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

// 查询模型文件部署列表
export function listModelFileResource(query) {
  return request({
    url: '/model/modelFileResource/list',
    method: 'get',
    params: query
  })
}

// 查询模型文件部署详细
export function getModelFileResource(id) {
  return request({
    url: '/model/modelFileResource/' + id,
    method: 'get'
  })
}

// 新增模型文件部署
export function addModelFileResource(data) {
  return request({
    url: '/model/modelFileResource',
    method: 'post',
    data: data
  })
}

// 修改模型文件部署
export function updateModelFileResource(data) {
  return request({
    url: '/model/modelFileResource',
    method: 'put',
    data: data
  })
}

// 删除模型文件部署
export function delModelFileResource(id) {
  return request({
    url: '/model/modelFileResource/' + id,
    method: 'delete'
  })
}

// 执行模型脚本
export function runModelScript(modelId,modelVersion, inputParam) {
  return request({
    url: '/model/modelFileResource/runScript/' + modelId+"/"+modelVersion,
    method: 'post',
    data: inputParam
  })
}
