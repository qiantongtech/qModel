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


-- 删除示例表格
DROP TABLE IF EXISTS QMODEL_DEV.EXAMPLE_DEPT;

DROP TABLE IF EXISTS QMODEL_DEV.EXAMPLE_STUDENT;

-- 删除弃用表
DROP TABLE IF EXISTS QMODEL_DEV.MODEL_CACL;

-- 修改模型计算表名称
ALTER TABLE QMODEL_DEV.MODEL_CACL_RECONSTITUTION RENAME TO MODEL_CACL;

COMMENT ON TABLE QMODEL_DEV.MODEL_CACL IS '模型计算';


-- 添加表注释
COMMENT ON TABLE QMODEL_DEV.MODEL_HISTORY IS '模型历史';

COMMENT ON TABLE QMODEL_DEV.SYSTEM_CONTENT IS '系统配置信息';
