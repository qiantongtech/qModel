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

export interface FormGroupVO{
	name:string;
	formList:FormVO[];
}
export interface FormVO {
  name: string | "";
  id: String | "";
  type: string | "";
  typeName: string | "";
  placeholder: string;
  required: boolean;
  icon: String;
  props: FormConfigVO;
}
export interface FormConfigVO {
  minLength: Number;
  maxLength: Number;
	privateVal:Boolean;
	remoteConfig:Object;
	dataFrom:Number;
  value: any | "";
  regex: string | "";
  regexDesc: string | "";
  min: Number;
  max: Number;
  radixNum: Number;
  showChinese: boolean;
  self: boolean;
  multi: boolean;
  showThousandSymbol: boolean;
  fileList: any[];
  unit: string;
  options: FormConfigOptionVO[];
  maxSize: Number;
  suffixArray: String[];
}

export interface FormConfigOptionVO {
  key: String;
  value: String;
}


export interface FormConfigUserVO {
  id:string;
  name:string;
  type:string;
  avatar:string;
}
