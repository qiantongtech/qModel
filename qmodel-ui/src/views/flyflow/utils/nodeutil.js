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

import {isNotBlank,getRandomId} from "./objutil.js";


function isNode(node) {
	return node && isNotBlank(node.id)
}


/**
 * 判断是否是分支
 * @param type
 * @returns {boolean}
 */
function  isBranch(type){
	if (type === 4 || type === 5 || type === 8) {
		return true;
	}
	return false;
}

/**
 * 重新设置nodeid
 * @param node
 */
export function resetNodeId(node,parentId){
	if(!isNode(node)){
		return
	}
	node.id=getRandomId();
	node.parentId=parentId;
	let childNode = node.childNode;
	if(!isNode(childNode)){
		return;
	}
	let type = node.type;

	if (isBranch(type)) {

		let branchs = node.conditionNodes;

		for (var branch of branchs) {

			  resetNodeId(branch,node.id);

		}

	}
	resetNodeId(childNode,node.id);

}



/**
 * 获取除了分支之后的所有节点
 * @param node
 */
export function getAllNodeExceptBranch(node){

	var arr=[];

	if(!isNode(node)){
		return arr;
	}

	if(isBranch(node.type)){
		let branchs = node.conditionNodes;

		for (var branch of branchs) {
			let list = getAllNodeExceptBranch(branch.childNode);
			arr=arr.concat(list);

		}
	}else if(node.type!=0){
		arr.push(node);
	}

	let list = getAllNodeExceptBranch(node.childNode);
	return  arr.concat(list);
}
