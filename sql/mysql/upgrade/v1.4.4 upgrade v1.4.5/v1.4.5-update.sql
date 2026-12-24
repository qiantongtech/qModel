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

SET NAMES utf8mb4;

-- =====================================================================
-- V1.4.5 DDL（一）：新增数据API字段映射表
-- =====================================================================

CREATE TABLE IF NOT EXISTS `model_api_map`
(
    `id`          bigint      NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `api_id`      bigint      NOT NULL COMMENT '关联数据API ID（model_data_api.id）',
    `calc_id`     bigint      NULL DEFAULT NULL COMMENT '归属计算任务ID（model_calc.id）；为空表示模型侧共享模板，非空表示任务私有副本',
    `name`        varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '映射模板名称',
    `valid_flag`  tinyint(1)  NOT NULL DEFAULT 1 COMMENT '是否有效;0：无效，1：有效',
    `del_flag`    tinyint(1)  NOT NULL DEFAULT 0 COMMENT '删除标志;1：已删除，0：未删除',
    `create_by`   varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
    `creator_id`  bigint      NULL DEFAULT NULL COMMENT '创建人ID',
    `create_time` datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`   varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
    `updator_id`  bigint      NULL DEFAULT NULL COMMENT '更新人ID',
    `update_time` datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `remark`      varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE,
    INDEX `idx_mam_api_id` (`api_id`) USING BTREE,
    INDEX `idx_mam_calc_id` (`calc_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '模型数据API字段映射表（模型侧为共享模板，任务侧为私有副本）' ROW_FORMAT = Dynamic;

CREATE TABLE IF NOT EXISTS `model_api_map_item`
(
    `id`           bigint      NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `map_id`       bigint      NOT NULL COMMENT '关联数据API映射ID（model_api_map.id）',
    `param_key`    varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '模型入参名称',
    `field_path`   varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT 'API返回字段路径（如 data.stationId、data.recentLevels、data.forecast[0].tempMax）',
    `match_source` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'MANUAL' COMMENT '匹配方式;AUTO-自动匹配, MANUAL-手动关联',
    `valid_flag`   tinyint(1)  NOT NULL DEFAULT 1 COMMENT '是否有效;0：无效，1：有效',
    `del_flag`     tinyint(1)  NOT NULL DEFAULT 0 COMMENT '删除标志;1：已删除，0：未删除',
    `create_by`    varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
    `creator_id`   bigint      NULL DEFAULT NULL COMMENT '创建人ID',
    `create_time`  datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_by`    varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
    `updator_id`   bigint      NULL DEFAULT NULL COMMENT '更新人ID',
    `update_time`  datetime    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `remark`       varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `uk_mam_map_param` (`map_id`, `param_key`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '模型数据API字段映射模板明细表' ROW_FORMAT = Dynamic;

-- =====================================================================
-- V1.4.5 DDL（二）：模型与计算任务增加绑定的数据API与映射字段
-- =====================================================================

ALTER TABLE `model`
    ADD COLUMN `data_api_id` bigint NULL DEFAULT NULL COMMENT '绑定的数据API ID（model_data_api.id）' AFTER `version`,
    ADD COLUMN `api_map_id` bigint NULL DEFAULT NULL COMMENT '引用的数据API映射ID（model_api_map.id）' AFTER `data_api_id`,
    ADD INDEX `idx_model_data_api_id` (`data_api_id`) USING BTREE,
    ADD INDEX `idx_model_api_map_id` (`api_map_id`) USING BTREE;

ALTER TABLE `model_calc`
    ADD COLUMN `data_api_id` bigint NULL DEFAULT NULL COMMENT '绑定的数据API ID（model_data_api.id）' AFTER `resource_id`,
    ADD COLUMN `api_map_id` bigint NULL DEFAULT NULL COMMENT '引用的数据API映射ID（model_api_map.id，指向任务私有副本）' AFTER `data_api_id`,
    ADD INDEX `idx_mcalc_data_api_id` (`data_api_id`) USING BTREE,
    ADD INDEX `idx_mcalc_api_map_id` (`api_map_id`) USING BTREE;
