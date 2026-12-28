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

import request from '../../utils/request';
import {AxiosPromise} from 'axios';


/**
 * 获取表单详细数据
 */

export function getFormDetail(d): AxiosPromise {


    return request({
        url: '/form/getFormDetail' ,
        method: 'post',
        data: d
    });
}

/**
 * 获取动态表单
 */

export function dynamicFormList(d): AxiosPromise {


    return request({
        url: '/form/dynamicFormList',
        method: 'post',
        data: d
    });
}


/**
 * 获取表单选项
 */

export function selectOptions(d): AxiosPromise {


    return request({
        url: '/form/selectOptions',
        method: 'post',
        data: d
    });
}
