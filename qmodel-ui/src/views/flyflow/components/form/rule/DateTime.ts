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

import * as util from "../../../utils/objutil.js";


export function getValidateRule(item){
	if(!item){
		return [];
	}

	var itemProps = item.props


	var checkConfig = (rule: any, value: any, callback: any) => {
		if (item.required) {
			if (util.isBlank(value)) {
				return callback(new Error("请填写" + item.name))
			}
		}
		if (util.isBlank(value)) {
			return callback()
		}


		if (itemProps.min) {
			let minDate = util.momentFunc(itemProps.min,"YYYY-MM-DD HH:mm:ss");
			let valueDate = util.momentFunc(value,"YYYY-MM-DD HH:mm:ss");
			if (valueDate.isBefore(minDate)) {
				return callback(new Error("不能小于" + itemProps.min))

			}
		}

		if (itemProps.max) {
			let maxDate = util.momentFunc(itemProps.max,"YYYY-MM-DD  HH:mm:ss");
			let valueDate = util.momentFunc(value,"YYYY-MM-DD  HH:mm:ss");
			if (maxDate.isBefore(valueDate)) {

				return callback(new Error("不能大于" + itemProps.max))

			}
		}

		return callback()

	}
	let ruleArray = [{
		validator: checkConfig, trigger: 'blur'
	}];
	if (item.required) {
		ruleArray.push(
			{required: true, message: '请填写' + item.name, trigger: 'blur'}
		)
	}
	return ruleArray

}
