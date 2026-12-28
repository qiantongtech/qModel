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



/**
 * 获取首页数据
 */
export function getIndexData() {
	return request({
		url: '/base/index',
		method: 'get'
	});
}

/**
 * 同步数据
 */
export function loadRemoteData() {
	return request({
		url: '/base/loadRemoteData',
		method: 'post'
	});
}


/**
 * 获取用户签署合同默认的签章url
 */
export function getUserSignContractUrl(taskId) {
	return request({
		url: '/base/getUserSignContractUrl',
		method: 'get',
		params:{taskId:taskId}
	});
}


/**
 * 节点格式化数据显示
 */
export function formatStartNodeShow(d) {
	return request({
		url: '/base/formatStartNodeShow',
		method: 'post',
		data:d
	});
}


/**
 * 查询头部显示数据
 */
export function queryHeaderShow(d) {
	return request({
		url: '/base/queryHeaderShow',
		method: 'post',
		data:d
	});
}



/**
 * 查询操作数据
 */
export function queryTaskOperData(d) {
	return request({
		url: '/base/queryTaskOperData',
		method: 'get',
		params:{taskId:d}
	});
}


/**
 * 查询流程打印数据
 */
export function queryPrintData(d) {
	return request({
		url: '/base/queryPrintData',
		method: 'get',
		params:{processInstanceId:d}
	});
}




/**
 * 修改前端版本号
 */
export function setWebVersion(d) {
	return request({
		url: '/base/setWebVersion',
		method: 'post',
		data:{versionNo:d}
	});
}



/**
 * 获取前端版本号
 */
export function getWebVersion() {
	return request({
		url: '/base/getWebVersion',
		method: 'get'
	});
}


