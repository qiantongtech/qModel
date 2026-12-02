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

UPDATE `model_config` SET `model_version` = 'V1.0' WHERE `id` = 1;
UPDATE `model_config` SET `model_version` = 'V2.0' WHERE `id` = 2;
UPDATE `model_config` SET `model_version` = 'V1.5' WHERE `id` = 3;
UPDATE `model_config` SET `model_version` = 'V1.0' WHERE `id` = 4;
UPDATE `model_config` SET `model_version` = 'V2.3' WHERE `id` = 5;
UPDATE `model_config` SET `model_version` = 'V1.2' WHERE `id` = 6;
UPDATE `model_config` SET `model_version` = 'V3.0' WHERE `id` = 7;
UPDATE `model_config` SET `model_version` = 'v1.0' WHERE `id` = 8;
UPDATE `model_config` SET `model_version` = 'v1.0' WHERE `id` = 9;
UPDATE `model_config` SET `model_version` = 'v1.0' WHERE `id` = 10;

UPDATE `model_file_resource` SET `model_version` = 'V1.0' WHERE `id` = 5;

INSERT INTO `model_version` VALUES (1, 1, 'V1.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (2, 2, 'V2.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (3, 3, 'V1.5', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (4, 4, 'V1.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (5, 5, 'V2.3', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (6, 6, 'V1.2', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (7, 7, 'V3.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (8, 8, 'v1.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (9, 9, 'V1.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (10, 10, 'V1.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);
INSERT INTO `model_version` VALUES (11, 11, 'V1.0', NULL, NULL, NULL, 1, 0, NULL, NULL, '2026-09-01 11:38:10', NULL, NULL, '2026-09-01 11:38:10', NULL);

INSERT INTO system_dict_type VALUES (42, '模型版本摘要', 'model_version_digest', '0', '超级管理员', '2026-08-14 14:22:46', NULL, NULL, NULL);

INSERT INTO system_dict_data VALUES (144, 1, '文件修改', '1', 'model_version_digest', NULL, 'info', NULL, '0', '超级管理员', '2026-08-14 14:23:28', '超级管理员', '2026-08-14 14:25:59', NULL);
INSERT INTO system_dict_data VALUES (145, 2, '参数修改', '2', 'model_version_digest', NULL, 'success', NULL, '0', '超级管理员', '2026-08-14 14:24:00', '超级管理员', '2026-08-14 14:26:07', NULL);
INSERT INTO system_dict_data VALUES (146, 3, '鉴权修改', '3', 'model_version_digest', NULL, 'warning', NULL, '0', '超级管理员', '2026-08-14 14:24:25', '超级管理员', '2026-08-14 14:26:16', NULL);
INSERT INTO system_dict_data VALUES (147, 4, '地址修改', '4', 'model_version_digest', NULL, 'danger', NULL, '0', '超级管理员', '2026-08-14 14:25:40', '超级管理员', '2026-08-14 14:26:20', NULL);
