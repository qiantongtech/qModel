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

// 查询模型访问 key列表
export function listModelKey(query) {
  return request({
    url: '/model/modelKey/list',
    method: 'get',
    params: query
  })
}

// 新增模型访问 key
export function addModelKey(data) {
  return request({
    url: '/model/modelKey',
    method: 'post',
    data: data
  })
}

// 删除模型访问 key
export function delModelKey(id) {
  return request({
    url: '/model/modelKey/' + id,
    method: 'delete'
  })
}

// 删除模型访问 key
export function getKey(id) {
  return request({
    url: '/model/modelKey/getKey?modelId=' + id,
    method: 'get'
  })
}
