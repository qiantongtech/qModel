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

/*
 Navicat Premium Data Transfer

 Source Server         : 本地
 Source Server Type    : MySQL
 Source Server Version : 80017
 Source Host           : localhost:3306
 Source Schema         : qmodel_dev

 Target Server Type    : MySQL
 Target Server Version : 80017
 File Encoding         : 65001

 Date: 08/07/2026 10:57:34
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;


CREATE DATABASE IF NOT EXISTS qmodel_demo DEFAULT CHARACTER SET utf8mb4 DEFAULT COLLATE utf8mb4_unicode_ci;

USE qmodel_demo;

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table` (
  `table_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '代码生成业务表' ROW_FORMAT = Dynamic;


-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column` (
  `column_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint(20) NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '字典类型',
  `sort` int(11) NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = Dynamic;


-- ----------------------------
-- Table structure for system_config
-- ----------------------------
DROP TABLE IF EXISTS `system_config`;
CREATE TABLE `system_config` (
  `config_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '参数键值',
  `config_type` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统配置信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_config
-- ----------------------------
INSERT INTO `system_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-05-06 06:12:18', NULL, NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `system_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-05-06 06:12:18', NULL, NULL, '初始化密码 123456');
INSERT INTO `system_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2024-05-06 06:12:18', NULL, NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `system_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'true', 'Y', 'admin', '2024-05-06 06:12:18', NULL, NULL, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `system_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2024-05-06 06:12:18', NULL, NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `system_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '-', 'Y', 'admin', '2024-05-06 06:12:18', 'admin', '2024-11-26 15:51:27', '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

-- ----------------------------
-- Table structure for system_content
-- ----------------------------
DROP TABLE IF EXISTS `system_content`;
CREATE TABLE `system_content` (
  `id` int(11) NOT NULL COMMENT 'id',
  `sys_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '系统名称',
  `logo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '系统logo',
  `login_logo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录页面logo',
  `carousel_image` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '轮播图',
  `contact_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电子邮箱',
  `copyright` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '版权方',
  `record_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备案号',
  `del_flag` int(11) NULL DEFAULT NULL COMMENT '删除标记',
  `status` int(11) NULL DEFAULT NULL COMMENT '状态',
  `create_by` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `creator_id` int(11) NULL DEFAULT NULL COMMENT '创建人id',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '修改人',
  `updator_id` int(11) NULL DEFAULT NULL COMMENT '修改人id',
  `update_time` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统配置信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_content
-- ----------------------------
INSERT INTO `system_content` VALUES (1, NULL, NULL, NULL, NULL, '400-660-8208', 'support@qiantong.tech', 'Copyright© 2026 江苏干桐科技有限公司 版权所有', '苏ICP备2022008519号-3', 0, NULL, NULL, NULL, NULL, '小桐', 1, '2025-12-31 11:56:30', NULL);

-- ----------------------------
-- Table structure for system_dept
-- ----------------------------
DROP TABLE IF EXISTS `system_dept`;
CREATE TABLE `system_dept` (
  `dept_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint(20) NULL DEFAULT NULL COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '部门名称',
  `order_num` int(11) NULL DEFAULT NULL COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '部门状态（0正常 1停用）',
  `del_flag` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 117 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '部门表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_dept
-- ----------------------------
-- 一级部门
INSERT INTO `system_dept` VALUES (100, 0, '0', '江苏千桐科技有限公司', 0, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);

-- 二级部门
INSERT INTO `system_dept` VALUES (101, 100, '0,100', '南京总公司', 1, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (102, 100, '0,100', '郑州分公司', 2, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (103, 100, '0,100', '合作伙伴', 3, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);

-- 三级部门 - 南京总公司
INSERT INTO `system_dept` VALUES (104, 101, '0,100,101', '研发部门', 1, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (105, 101, '0,100,101', '市场部门', 2, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (106, 101, '0,100,101', '测试部门', 3, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (107, 101, '0,100,101', '财务部门', 4, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (108, 101, '0,100,101', '运维部门', 5, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);

-- 三级部门 - 郑州分公司
INSERT INTO `system_dept` VALUES (109, 102, '0,100,102', '研发部门', 1, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (110, 102, '0,100,102', '市场部门', 2, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (111, 102, '0,100,102', '测试部门', 3, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (112, 102, '0,100,102', '财务部门', 4, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (113, 102, '0,100,102', '运维部门', 5, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);

-- 三级部门 - 合作伙伴
INSERT INTO `system_dept` VALUES (114, 103, '0,100,103', '研发部门', 1, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (115, 103, '0,100,103', '市场部门', 2, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
INSERT INTO `system_dept` VALUES (116, 103, '0,100,103', '测试部门', 3, NULL, NULL, NULL, '0', '0', '吴同', '2026-11-18 14:07:27', '', NULL);
-- ----------------------------
-- Table structure for system_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `system_dict_data`;
CREATE TABLE `system_dict_data` (
  `dict_code` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int(11) NULL DEFAULT NULL COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否默认（Y是 N否）',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 148 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '字典数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_dict_data
-- ----------------------------
INSERT INTO `system_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', NULL, NULL, 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '性别男');
INSERT INTO `system_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', NULL, NULL, 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '性别女');
INSERT INTO `system_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', NULL, NULL, 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '性别未知');
INSERT INTO `system_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', NULL, 'primary', 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '显示菜单');
INSERT INTO `system_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '隐藏菜单');
INSERT INTO `system_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', NULL, 'primary', 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '正常状态');
INSERT INTO `system_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '停用状态');
INSERT INTO `system_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', NULL, 'primary', 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '正常状态');
INSERT INTO `system_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '停用状态');
INSERT INTO `system_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', NULL, NULL, 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '默认分组');
INSERT INTO `system_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', NULL, NULL, 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '系统分组');
INSERT INTO `system_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', NULL, 'primary', 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '系统默认是');
INSERT INTO `system_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '系统默认否');
INSERT INTO `system_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', NULL, 'warning', 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '通知');
INSERT INTO `system_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', NULL, 'success', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '公告');
INSERT INTO `system_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', NULL, 'primary', 'Y', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '正常状态');
INSERT INTO `system_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '关闭状态');
INSERT INTO `system_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', NULL, 'info', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '其他操作');
INSERT INTO `system_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', NULL, 'info', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '新增操作');
INSERT INTO `system_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', NULL, 'info', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '修改操作');
INSERT INTO `system_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '删除操作');
INSERT INTO `system_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', NULL, 'primary', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '授权操作');
INSERT INTO `system_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', NULL, 'warning', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '导出操作');
INSERT INTO `system_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', NULL, 'warning', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '导入操作');
INSERT INTO `system_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '强退操作');
INSERT INTO `system_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', NULL, 'warning', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '生成操作');
INSERT INTO `system_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '清空操作');
INSERT INTO `system_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', NULL, 'primary', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '正常状态');
INSERT INTO `system_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', NULL, 'danger', 'N', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '停用状态');
INSERT INTO `system_dict_data` VALUES (30, 0, 'Web', '0', 'auth_app_type', NULL, 'primary', 'N', '0', 'admin', '2024-08-31 14:27:22', 'admin', '2024-08-31 14:27:31', NULL);
INSERT INTO `system_dict_data` VALUES (31, 1, 'App', '1', 'auth_app_type', NULL, 'info', 'N', '0', 'admin', '2024-08-31 14:27:47', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (32, 2, '小程序', '2', 'auth_app_type', NULL, 'warning', 'N', '0', 'admin', '2024-08-31 14:28:06', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (33, 1, '有效', '1', 'sys_valid', NULL, 'success', 'N', '0', 'admin', '2024-08-31 15:33:49', 'admin', '2024-08-31 15:34:08', NULL);
INSERT INTO `system_dict_data` VALUES (34, 0, '无效', '0', 'sys_valid', NULL, 'danger', 'N', '0', 'admin', '2024-08-31 15:34:21', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (35, 0, '非公开', '0', 'auth_public', NULL, 'warning', 'N', '0', 'admin', '2024-08-31 15:36:48', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (36, 1, '公开', '1', 'auth_public', NULL, 'success', 'N', '0', 'admin', '2024-08-31 15:36:59', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (37, 0, '通知', '0', 'message_category', NULL, 'success', 'N', '0', 'admin', '2024-11-07 14:28:29', 'admin', '2024-12-19 14:19:58', NULL);
INSERT INTO `system_dict_data` VALUES (38, 0, '重要', '0', 'message_level', NULL, 'default', 'N', '0', 'admin', '2024-11-07 14:28:42', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (39, 2, '审批', '2', 'message_category', NULL, 'warning', 'N', '0', 'admin', '2024-11-19 14:20:42', 'admin', '2024-11-19 16:55:16', NULL);
INSERT INTO `system_dict_data` VALUES (41, 3, '其他', '3', 'message_category', NULL, 'info', 'N', '0', 'admin', '2024-11-19 14:21:12', 'admin', '2024-12-19 14:19:31', NULL);
INSERT INTO `system_dict_data` VALUES (42, 1, '公告', '1', 'message_category', NULL, 'primary', 'N', '0', 'admin', '2024-11-19 16:54:18', 'admin', '2024-11-19 16:55:05', NULL);
INSERT INTO `system_dict_data` VALUES (43, 0, '是', 'true', 'sys_boolean', NULL, 'success', 'N', '0', 'admin', '2024-12-03 15:46:40', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (44, 0, '否', 'false', 'sys_boolean', NULL, 'danger', 'N', '0', 'admin', '2024-12-03 15:46:57', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (45, 1, '一般', '1', 'message_level', NULL, 'info', 'N', '0', 'admin', '2024-12-25 16:21:09', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (46, 2, '警告', '2', 'message_level', NULL, 'warning', 'N', '0', 'admin', '2024-12-25 16:21:30', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (54, 1, '无关紧要(0-60)', '1', 'project_priority', NULL, 'info', 'N', '0', 'admin', '2025-01-03 13:20:35', 'admin', '2025-01-16 11:38:15', NULL);
INSERT INTO `system_dict_data` VALUES (55, 2, '低(60-80)', '2', 'project_priority', NULL, 'info', 'N', '0', 'admin', '2025-01-03 13:20:56', 'bf2', '2025-01-21 10:50:59', NULL);
INSERT INTO `system_dict_data` VALUES (56, 3, '中(80-90)', '3', 'project_priority', NULL, 'primary', 'N', '0', 'admin', '2025-01-03 13:21:11', 'bf2', '2025-01-21 10:51:35', NULL);
INSERT INTO `system_dict_data` VALUES (57, 4, '高(90-100)', '4', 'project_priority', NULL, 'success', 'N', '0', 'admin', '2025-01-03 13:21:25', 'bf2', '2025-01-21 10:51:38', NULL);
INSERT INTO `system_dict_data` VALUES (90, 0, '水量调度', '1', 'model_type', NULL, 'default', 'N', '0', 'admin', '2025-11-14 17:04:57', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (91, 1, '水动力', '2', 'model_type', NULL, 'default', 'N', '0', 'admin', '2025-11-14 17:05:06', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (92, 2, '设备安全', '3', 'model_type', NULL, 'default', 'N', '0', 'admin', '2025-11-14 17:05:13', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (93, 0, '单值', '0', 'model_input_param_type', NULL, 'default', 'N', '0', 'admin', '2025-11-17 04:24:22', 'admin', '2025-11-17 04:27:48', NULL);
INSERT INTO `system_dict_data` VALUES (94, 1, '多列数值', '1', 'model_input_param_type', NULL, 'default', 'N', '0', 'admin', '2025-11-17 04:24:29', 'admin', '2025-11-17 04:27:53', NULL);
INSERT INTO `system_dict_data` VALUES (95, 2, '文件', '2', 'model_input_param_type', NULL, 'default', 'N', '0', 'admin', '2025-11-17 04:24:35', 'admin', '2025-11-17 04:27:59', NULL);
INSERT INTO `system_dict_data` VALUES (96, 0, '成功', '1', 'calculation_status', NULL, 'success', 'N', '0', '小桐', '2025-12-31 15:24:38', '小桐2', '2026-01-26 09:35:30', NULL);
INSERT INTO `system_dict_data` VALUES (97, 0, '失败', '0', 'calculation_status', NULL, 'danger', 'N', '0', '小桐', '2025-12-31 15:24:46', '小桐2', '2026-01-26 09:35:37', NULL);
INSERT INTO `system_dict_data` VALUES (98, 0, 'GET', '0', 'model_access_mode', NULL, 'primary', 'N', '0', '小桐', '2026-01-20 15:35:38', '小桐', '2026-01-21 14:23:31', NULL);
INSERT INTO `system_dict_data` VALUES (99, 1, 'POST', '1', 'model_access_mode', NULL, 'warning', 'N', '0', '小桐', '2026-01-20 15:35:56', '小桐', '2026-01-21 14:23:42', NULL);
INSERT INTO `system_dict_data` VALUES (100, 2, 'PUT', '2', 'model_access_mode', NULL, 'warning', 'N', '0', '小桐', '2026-01-20 15:36:08', '小桐', '2026-01-21 14:24:40', NULL);
INSERT INTO `system_dict_data` VALUES (101, 3, 'DELETE', '3', 'model_access_mode', NULL, 'danger', 'N', '0', '小桐', '2026-01-20 15:36:20', '小桐', '2026-01-21 14:23:52', NULL);
INSERT INTO `system_dict_data` VALUES (102, 0, 'API', 'API', 'model_access_type', NULL, 'warning', 'Y', '0', 'admin', '2026-07-07 14:14:33', 'qModel', '2026-07-16 09:42:13', 'API接口接入');
INSERT INTO `system_dict_data` VALUES (103, 1, 'Python', 'PYTHON', 'model_access_type', NULL, 'info', 'N', '0', 'admin', '2026-07-07 14:14:33', '小桐', '2026-07-09 19:03:47', 'Python本地接入');
INSERT INTO `system_dict_data` VALUES (104, 0, 'application/json', 'application/json', 'content_type', NULL, 'primary', 'Y', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, 'application/json');
INSERT INTO `system_dict_data` VALUES (105, 1, 'application/x-www-form-urlencoded', 'application/x-www-form-urlencoded', 'content_type', NULL, 'warning', 'N', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, 'application/x-www-form-urlencoded');
INSERT INTO `system_dict_data` VALUES (106, 2, 'multipart/form-data', 'multipart/form-data', 'content_type', NULL, 'info', 'N', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, 'multipart/form-data');
INSERT INTO `system_dict_data` VALUES (107, 3, 'text/plain', 'text/plain', 'content_type', NULL, 'info', 'N', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, 'text/plain');
INSERT INTO `system_dict_data` VALUES (108, 0, '无', 'NONE', 'auth_type', NULL, 'info', 'Y', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, '无鉴权');
INSERT INTO `system_dict_data` VALUES (109, 1, '固定Token', 'FIXED', 'auth_type', NULL, 'primary', 'N', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, '固定Token/APIKey');
INSERT INTO `system_dict_data` VALUES (110, 2, '动态Token', 'DYNAMIC', 'auth_type', NULL, 'warning', 'N', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, '动态Token API');
INSERT INTO `system_dict_data` VALUES (111, 0, 'Header', 'Header', 'auth_inject_position', NULL, 'primary', 'Y', '0', 'admin', '2026-07-07 14:14:33', '小桐', '2026-07-10 11:08:03', '注入请求头');
INSERT INTO `system_dict_data` VALUES (112, 1, 'Query', 'Query', 'auth_inject_position', NULL, 'warning', 'N', '0', 'admin', '2026-07-07 14:14:33', NULL, NULL, '注入URL参数');
INSERT INTO `system_dict_data` VALUES (113, 0, '执行中', '0', 'invoke_history_status', NULL, 'primary', NULL, '0', 'qModel', '2026-07-15 13:52:58', 'qModel', '2026-07-15 13:54:15', NULL);
INSERT INTO `system_dict_data` VALUES (114, 0, '成功', '1', 'invoke_history_status', NULL, 'success', NULL, '0', 'qModel', '2026-07-15 13:53:05', 'qModel', '2026-07-15 13:53:11', NULL);
INSERT INTO `system_dict_data` VALUES (115, 0, '失败', '2', 'invoke_history_status', NULL, 'danger', NULL, '0', 'qModel', '2026-07-15 13:53:26', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (116, 3, '超时', '3', 'invoke_history_status', NULL, 'warning', NULL, '0', 'qModel', '2026-07-15 13:53:37', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (117, 4, '参数校验阻塞', '4', 'invoke_history_status', NULL, 'info', NULL, '0', 'qModel', '2026-07-15 13:53:59', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (118, 0, '在线测试', '1', 'invoke_type', NULL, 'primary', NULL, '0', 'qModel', '2026-07-15 13:56:42', 'qModel', '2026-07-15 13:56:48', NULL);
INSERT INTO `system_dict_data` VALUES (119, 0, '网关服务', '2', 'invoke_type', NULL, 'info', NULL, '0', 'qModel', '2026-07-15 13:57:00', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (120, 0, '待执行', '0', 'build_status', NULL, 'primary', NULL, '0', 'qModel', '2026-07-15 14:32:14', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (121, 1, '执行中', '1', 'build_status', NULL, 'info', NULL, '0', 'qModel', '2026-07-15 14:32:30', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (122, 2, '成功', '2', 'build_status', NULL, 'success', NULL, '0', 'qModel', '2026-07-15 14:32:47', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (123, 3, '失败', '3', 'build_status', NULL, 'danger', NULL, '0', 'qModel', '2026-07-15 14:32:57', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (124, 0, '待执行', '0', 'model_calc_status', NULL, 'primary', NULL, '0', '超级管理员', '2026-07-23 15:18:55', '超级管理员', '2026-07-23 15:19:08', NULL);
INSERT INTO `system_dict_data` VALUES (125, 1, '运行中', '1', 'model_calc_status', NULL, 'info', NULL, '0', '超级管理员', '2026-07-23 15:19:20', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (126, 2, '运行成功', '2', 'model_calc_status', NULL, 'success', NULL, '0', '超级管理员', '2026-07-23 15:19:30', '超级管理员', '2026-07-23 15:19:57', NULL);
INSERT INTO `system_dict_data` VALUES (127, 3, '运行失败', '3', 'model_calc_status', NULL, 'danger', NULL, '0', '超级管理员', '2026-07-23 15:20:10', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (128, 4, '已终止', '4', 'model_calc_status', NULL, 'warning', NULL, '0', '超级管理员', '2026-07-23 15:20:24', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (129, 5, '排队中', '5', 'model_calc_status', NULL, 'primary', NULL, '0', '超级管理员', '2026-07-23 15:20:38', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (130, 0, '高', '1', 'model_calc_priority', NULL, 'primary', NULL, '0', '超级管理员', '2026-07-23 15:21:41', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (131, 2, '中', '2', 'model_calc_priority', NULL, 'info', NULL, '0', '超级管理员', '2026-07-23 15:21:53', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (132, 3, '低', '3', 'model_calc_priority', NULL, 'danger', NULL, '0', '超级管理员', '2026-07-23 15:22:06', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (133, 1, '待审批', '0', 'model_audit_status', NULL, 'primary', NULL, '0', '吴同', '2026-07-23 14:20:34', '吴同', '2026-07-23 14:21:07', NULL);
INSERT INTO `system_dict_data` VALUES (134, 2, '审批通过', '1', 'model_audit_status', NULL, 'success', NULL, '0', '吴同', '2026-07-23 14:21:02', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (135, 3, '审批拒绝', '2', 'model_audit_status', NULL, 'danger', NULL, '0', '吴同', '2026-07-23 14:21:28', NULL, NULL, NULL);
INSERT INTO `system_dict_data` VALUES (136, 1, '构建中', '0', 'model_status', NULL, 'primary', NULL, '0', '吴同', '2026-07-23 14:30:35', '吴同', '2026-07-24 17:40:09', NULL);
INSERT INTO `system_dict_data` VALUES (137, 2, '构建成功', '1', 'model_status', NULL, 'default', NULL, '1', '吴同', '2026-07-23 14:30:51', '吴同', '2026-07-24 17:39:25', NULL);
INSERT INTO `system_dict_data` VALUES (138, 3, '构建失败', '2', 'model_status', NULL, 'danger', NULL, '0', '吴同', '2026-07-23 14:31:05', '吴同', '2026-07-23 14:35:14', NULL);
INSERT INTO `system_dict_data` VALUES (139, 4, '已接入', '3', 'model_status', NULL, 'primary', NULL, '0', '吴同', '2026-07-23 14:31:17', '吴同', '2026-07-23 14:37:06', NULL);
INSERT INTO `system_dict_data` VALUES (140, 5, '审批中', '4', 'model_status', NULL, 'warning', NULL, '0', '吴同', '2026-07-23 14:31:27', '吴同', '2026-07-24 17:39:46', NULL);
INSERT INTO `system_dict_data` VALUES (141, 6, '已发布', '5', 'model_status', NULL, 'success', NULL, '0', '吴同', '2026-07-23 14:31:39', '吴同', '2026-07-23 14:36:02', NULL);
INSERT INTO `system_dict_data` VALUES (142, 7, '审批拒绝', '6', 'model_status', NULL, 'danger', NULL, '0', '吴同', '2026-07-23 14:31:52', '吴同', '2026-07-24 17:39:55', NULL);
INSERT INTO `system_dict_data` VALUES (143, 8, '已下线', '7', 'model_status', NULL, 'info', NULL, '0', '吴同', '2026-07-23 14:32:12', '吴同', '2026-07-23 14:38:45', NULL);
INSERT INTO `system_dict_data` VALUES (144, 1, '文件修改', '1', 'model_version_digest', NULL, 'info', NULL, '0', '超级管理员', '2026-08-14 14:23:28', '超级管理员', '2026-08-14 14:25:59', NULL);
INSERT INTO `system_dict_data` VALUES (145, 2, '参数修改', '2', 'model_version_digest', NULL, 'success', NULL, '0', '超级管理员', '2026-08-14 14:24:00', '超级管理员', '2026-08-14 14:26:07', NULL);
INSERT INTO `system_dict_data` VALUES (146, 3, '鉴权修改', '3', 'model_version_digest', NULL, 'warning', NULL, '0', '超级管理员', '2026-08-14 14:24:25', '超级管理员', '2026-08-14 14:26:16', NULL);
INSERT INTO `system_dict_data` VALUES (147, 4, '地址修改', '4', 'model_version_digest', NULL, 'danger', NULL, '0', '超级管理员', '2026-08-14 14:25:40', '超级管理员', '2026-08-14 14:26:20', NULL);

-- ----------------------------
-- Table structure for system_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `system_dict_type`;
CREATE TABLE `system_dict_type` (
  `dict_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '字典类型',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 43 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '字典类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_dict_type
-- ----------------------------
INSERT INTO `system_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2024-05-06 06:12:18', 'admin', '2024-11-26 15:51:04', '用户性别列表');
INSERT INTO `system_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '菜单状态列表');
INSERT INTO `system_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '系统开关列表');
INSERT INTO `system_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '任务状态列表');
INSERT INTO `system_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '任务分组列表');
INSERT INTO `system_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '系统是否列表');
INSERT INTO `system_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '通知类型列表');
INSERT INTO `system_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '通知状态列表');
INSERT INTO `system_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '操作类型列表');
INSERT INTO `system_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2024-05-06 06:12:18', NULL, NULL, '登录状态列表');
INSERT INTO `system_dict_type` VALUES (11, '应用类型', 'auth_app_type', '0', 'admin', '2024-08-31 14:27:03', NULL, NULL, '应用类型列表');
INSERT INTO `system_dict_type` VALUES (12, '是否有效', 'sys_valid', '0', 'admin', '2024-08-31 15:33:08', 'admin', '2024-08-31 15:36:13', '系统有效列表');
INSERT INTO `system_dict_type` VALUES (13, '是否公开', 'auth_public', '0', 'admin', '2024-08-31 15:35:49', 'admin', '2024-08-31 15:36:00', '应用是否公开');
INSERT INTO `system_dict_type` VALUES (14, '消息类型', 'message_category', '0', 'admin', '2024-11-07 14:27:58', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (15, '消息等级', 'message_level', '0', 'admin', '2024-11-07 14:28:09', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (16, '布尔值字典', 'sys_boolean', '0', 'admin', '2024-12-03 15:46:14', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (19, '优先级', 'project_priority', '0', 'admin', '2025-01-03 13:20:13', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (27, '模型类型', 'model_type', '0', 'admin', '2025-11-14 17:04:22', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (28, '模型输入类型', 'model_input_param_type', '0', 'admin', '2025-11-17 04:24:11', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (29, '模型计算状态', 'calculation_status', '0', '小桐', '2025-12-31 15:24:22', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (30, '请求方式', 'model_access_mode', '0', '小桐', '2026-01-20 15:35:11', NULL, NULL, '模型API接口请求方式');
INSERT INTO `system_dict_type` VALUES (31, '模型接入方式', 'model_access_type', '0', 'admin', '2026-07-07 14:14:22', NULL, NULL, '模型接入方式');
INSERT INTO `system_dict_type` VALUES (32, '请求内容类型', 'content_type', '0', 'admin', '2026-07-07 14:14:22', NULL, NULL, '模型API请求内容类型');
INSERT INTO `system_dict_type` VALUES (33, '鉴权类型', 'auth_type', '0', 'admin', '2026-07-07 14:14:22', NULL, NULL, '模型API鉴权类型');
INSERT INTO `system_dict_type` VALUES (34, '鉴权注入位置', 'auth_inject_position', '0', 'admin', '2026-07-07 14:14:22', NULL, NULL, '鉴权Token注入位置');
INSERT INTO `system_dict_type` VALUES (35, '模型调用历史状态', 'invoke_history_status', '0', 'qModel', '2026-07-15 13:52:32', NULL, NULL, '0=执行中，1=成功，2=失败，3=超时，4=参数校验阻塞');
INSERT INTO `system_dict_type` VALUES (36, '模型调用方式', 'invoke_type', '0', 'qModel', '2026-07-15 13:56:22', NULL, NULL, '调用类型;1=在线测试，2=网关服务');
INSERT INTO `system_dict_type` VALUES (37, '依赖、容器构建状态', 'build_status', '0', 'qModel', '2026-07-15 14:31:50', NULL, NULL, '构建状态;构建状态：0=待执行，1=执行中，2=成功，3=失败');
INSERT INTO `system_dict_type` VALUES (38, '模型计算状态', 'model_calc_status', '0', '超级管理员', '2026-07-23 15:18:37', NULL, NULL, '计算状态:0-待执行,1-运行中,2-计算成功,3-计算失败,4-已终止,5-排队中');
INSERT INTO `system_dict_type` VALUES (39, '模型计算优先级', 'model_calc_priority', '0', '超级管理员', '2026-07-23 15:21:17', NULL, NULL, '优先级:1-高,2-中,3-低');
INSERT INTO `system_dict_type` VALUES (40, '模型审批状态', 'model_audit_status', '0', '吴同', '2026-07-23 14:13:44', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (41, '模型状态', 'model_status', '0', '吴同', '2026-07-23 14:29:10', NULL, NULL, NULL);
INSERT INTO `system_dict_type` VALUES (42, '模型版本摘要', 'model_version_digest', '0', '超级管理员', '2026-08-14 14:22:46', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for system_job
-- ----------------------------
DROP TABLE IF EXISTS `system_job`;
CREATE TABLE `system_job` (
  `job_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '是否并发执行（0允许 1禁止）',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注信息',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '定时任务调度表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_job
-- ----------------------------
INSERT INTO `system_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'qModelTask.qModelNoParams', '0/10 * * * * ?', '3', '1', '1', '小桐', '2024-12-03 09:27:24', NULL, '2025-08-29 15:06:47', NULL);
INSERT INTO `system_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'qModelTask.qModelParams(\'qModel\')', '0/15 * * * * ?', '3', '1', '1', '小桐', '2024-12-03 09:27:24', NULL, NULL, NULL);
INSERT INTO `system_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'qModelTask.qModelMultipleParams(\'qModel\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', '小桐', '2024-12-03 09:27:24', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for system_job_log
-- ----------------------------
DROP TABLE IF EXISTS `system_job_log`;
CREATE TABLE `system_job_log` (
  `job_log_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '日志信息',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '异常信息',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of system_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for system_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `system_logininfor`;
CREATE TABLE `system_logininfor` (
  `info_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户账号',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作系统',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '提示消息',
  `login_time` datetime NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of system_logininfor
-- ----------------------------
INSERT INTO `system_logininfor` VALUES (1, 'admin', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '1', '验证码错误', '2026-11-18 14:07:44');
INSERT INTO `system_logininfor` VALUES (2, 'admin', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '0', '登录成功', '2026-11-18 14:07:47');
INSERT INTO `system_logininfor` VALUES (3, 'admin', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '0', '退出成功', '2026-11-18 14:56:11');
INSERT INTO `system_logininfor` VALUES (4, 'wutong', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '1', '用户不存在/密码错误', '2026-11-18 17:21:55');
INSERT INTO `system_logininfor` VALUES (5, 'wutong', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '1', '用户不存在/密码错误', '2026-11-18 17:21:58');
INSERT INTO `system_logininfor` VALUES (6, 'qModel', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '0', '登录成功', '2026-11-18 17:22:05');
INSERT INTO `system_logininfor` VALUES (7, 'admin', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '0', '登录成功', '2026-11-18 18:17:12');
INSERT INTO `system_logininfor` VALUES (8, 'qModel', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '0', '退出成功', '2026-11-18 18:17:51');
INSERT INTO `system_logininfor` VALUES (9, 'qModel', '127.0.0.1', '内网IP', 'Chrome 15', 'Windows 10', '0', '登录成功', '2026-11-18 18:17:56');


-- ----------------------------
-- Table structure for system_menu
-- ----------------------------
DROP TABLE IF EXISTS `system_menu`;
CREATE TABLE `system_menu`  (
                                `menu_id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
                                `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '菜单名称',
                                `parent_id` bigint NULL DEFAULT NULL COMMENT '父菜单ID',
                                `order_num` int NULL DEFAULT NULL COMMENT '显示顺序',
                                `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '路由地址',
                                `component` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '组件路径',
                                `query` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '路由参数',
                                `is_frame` int NULL DEFAULT NULL COMMENT '是否为外链（0是 1否）',
                                `is_cache` int NULL DEFAULT NULL COMMENT '是否缓存（0缓存 1不缓存）',
                                `route_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '路由名称',
                                `menu_type` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '菜单类型（M目录 C菜单 F按钮）',
                                `visible` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '菜单状态（0显示 1隐藏）',
                                `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '菜单状态（0正常 1停用）',
                                `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '权限标识',
                                `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '菜单图标',
                                `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
                                `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
                                `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
                                `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
                                PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2450 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of system_menu
-- ----------------------------
INSERT INTO `system_menu` VALUES (1, '系统管理', 0, 400, 'system', NULL, NULL, 1, 0, NULL, 'M', '0', '0', NULL, 'system-m', '吴同', '2024-05-06 06:12:17', '吴同', '2025-12-31 10:03:45', '系统管理目录');
INSERT INTO `system_menu` VALUES (2, '系统监控', 0, 700, 'monitor', NULL, NULL, 1, 0, NULL, 'M', '0', '0', NULL, 'system-watch', '吴同', '2024-05-06 06:12:17', '吴同', '2025-12-31 10:04:15', '系统监控目录');
INSERT INTO `system_menu` VALUES (3, '系统工具', 0, 600, 'tool', NULL, NULL, 1, 0, NULL, 'M', '0', '0', '', 'system-tool', '吴同', '2024-05-06 06:12:17', '吴同', '2026-07-17 11:58:09', '系统工具目录');
INSERT INTO `system_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/system/user/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2024-05-06 06:12:17', 'admin', '2025-02-27 11:18:13', '用户管理菜单');
INSERT INTO `system_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/system/role/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2024-05-06 06:12:17', 'admin', '2025-02-27 11:18:36', '角色管理菜单');
INSERT INTO `system_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/system/menu/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2024-05-06 06:12:17', 'qModel', '2026-03-16 15:44:30', '菜单管理菜单');
INSERT INTO `system_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/system/dept/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2024-05-06 06:12:17', 'admin', '2025-02-27 11:18:49', '部门管理菜单');
INSERT INTO `system_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/system/post/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2024-05-06 06:12:17', NULL, NULL, '岗位管理菜单');
INSERT INTO `system_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/system/dict/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2024-05-06 06:12:17', 'qModel', '2026-07-15 13:51:02', '字典管理菜单');
INSERT INTO `system_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/system/config/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2024-05-06 06:12:17', '超级管理员', '2026-07-21 10:22:19', '参数设置菜单');
INSERT INTO `system_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/system/notice/index', NULL, 1, 0, NULL, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2024-05-06 06:12:17', NULL, NULL, '通知公告菜单');
INSERT INTO `system_menu` VALUES (108, '日志管理', 1, 9, 'log', NULL, NULL, 1, 0, NULL, 'M', '0', '0', NULL, 'log', 'admin', '2024-05-06 06:12:17', NULL, NULL, '日志管理菜单');
INSERT INTO `system_menu` VALUES (109, '在线用户', 2, 1, 'online', 'system/monitor/online/index', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2024-05-06 06:12:17', NULL, NULL, '在线用户菜单');
INSERT INTO `system_menu` VALUES (110, '定时任务', 2, 2, 'job', 'system/monitor/job/index', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2024-05-06 06:12:17', 'qModel', '2026-07-07 17:23:25', '定时任务菜单');
INSERT INTO `system_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'system/monitor/druid/index', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2024-05-06 06:12:17', 'qModel', '2026-07-20 15:12:49', '数据监控菜单');
INSERT INTO `system_menu` VALUES (112, '服务监控', 2, 4, 'server', 'system/monitor/server/index', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2024-05-06 06:12:17', NULL, NULL, '服务监控菜单');
INSERT INTO `system_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'system/monitor/cache/index', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2024-05-06 06:12:17', NULL, NULL, '缓存监控菜单');
INSERT INTO `system_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'system/monitor/cache/list', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2024-05-06 06:12:17', NULL, NULL, '缓存列表菜单');
INSERT INTO `system_menu` VALUES (115, '表单构建', 3, 1, 'build', 'system/tool/build/index', NULL, 1, 0, NULL, 'C', '1', '1', 'tool:build:list', 'build', 'admin', '2024-05-06 06:12:17', 'qModel', '2026-03-16 13:34:05', '表单构建菜单');
INSERT INTO `system_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'system/tool/gen/index', NULL, 1, 0, NULL, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2024-05-06 06:12:17', 'qModel', '2026-07-17 11:58:30', '代码生成菜单');
INSERT INTO `system_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'system/tool/swagger/index', NULL, 1, 0, NULL, 'C', '1', '0', 'tool:swagger:list', 'swagger', 'admin', '2024-05-06 06:12:17', 'qModel', '2026-03-16 13:34:54', '系统接口菜单');
INSERT INTO `system_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'system/monitor/operlog/index', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2024-05-06 06:12:17', NULL, NULL, '操作日志菜单');
INSERT INTO `system_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'system/monitor/logininfor/index', NULL, 1, 0, NULL, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2024-05-06 06:12:17', NULL, NULL, '登录日志菜单');
INSERT INTO `system_menu` VALUES (1000, '用户查询', 100, 1, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:user:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1001, '用户新增', 100, 2, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:user:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1002, '用户修改', 100, 3, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1003, '用户删除', 100, 4, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1004, '用户导出', 100, 5, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:user:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1005, '用户导入', 100, 6, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:user:import', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1006, '重置密码', 100, 7, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1007, '角色查询', 101, 1, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:role:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1008, '角色新增', 101, 2, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:role:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1009, '角色修改', 101, 3, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1010, '角色删除', 101, 4, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1011, '角色导出', 101, 5, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:role:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1012, '菜单查询', 102, 1, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1013, '菜单新增', 102, 2, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1014, '菜单修改', 102, 3, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1015, '菜单删除', 102, 4, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1016, '部门查询', 103, 1, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1017, '部门新增', 103, 2, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1018, '部门修改', 103, 3, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1019, '部门删除', 103, 4, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1020, '岗位查询', 104, 1, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:post:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1021, '岗位新增', 104, 2, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:post:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1022, '岗位修改', 104, 3, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1023, '岗位删除', 104, 4, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1024, '岗位导出', 104, 5, NULL, NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:post:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1025, '字典查询', 105, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1026, '字典新增', 105, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1027, '字典修改', 105, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1028, '字典删除', 105, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1029, '字典导出', 105, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1030, '参数查询', 106, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:config:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1031, '参数新增', 106, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:config:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1032, '参数修改', 106, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1033, '参数删除', 106, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1034, '参数导出', 106, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:config:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1035, '公告查询', 107, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1036, '公告新增', 107, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1037, '公告修改', 107, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1038, '公告删除', 107, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1039, '操作查询', 500, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1040, '操作删除', 500, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1041, '日志导出', 500, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1042, '登录查询', 501, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1043, '登录删除', 501, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1044, '日志导出', 501, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1045, '账户解锁', 501, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1046, '在线查询', 109, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1047, '批量强退', 109, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1048, '单条强退', 109, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1049, '任务查询', 110, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1050, '任务新增', 110, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1051, '任务修改', 110, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1052, '任务删除', 110, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1053, '状态修改', 110, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1054, '任务导出', 110, 6, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1055, '生成查询', 116, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1056, '生成修改', 116, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1057, '生成删除', 116, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1058, '导入代码', 116, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1059, '预览代码', 116, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (1060, '生成代码', 116, 6, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2024-05-06 06:12:17', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2000, '流程管理', 0, 50, 'flyflow', NULL, NULL, 1, 0, NULL, 'M', '1', '1', NULL, 'example_new_icon', 'admin', '2024-05-06 06:17:26', '小桐', '2026-01-12 17:47:30', NULL);
INSERT INTO `system_menu` VALUES (2001, '流程组', 2002, 1, 'group', 'flyflow/flow/group', NULL, 1, 1, NULL, 'C', '0', '0', 'flyflow:flow:group', 'button', 'admin', '2024-05-06 08:28:25', 'admin', '2024-05-06 12:03:39', NULL);
INSERT INTO `system_menu` VALUES (2002, '流程', 2000, 1, 'flow', NULL, NULL, 1, 0, NULL, 'M', '0', '0', NULL, 'component', 'admin', '2024-05-06 08:29:31', 'admin', '2024-05-06 11:59:48', NULL);
INSERT INTO `system_menu` VALUES (2003, '流程列表', 2002, 2, 'list', 'flyflow/flow/list', NULL, 1, 1, NULL, 'C', '0', '0', 'flyflow:flow:list', 'date_new_icon', 'admin', '2024-05-06 08:34:14', 'admin', '2025-02-27 10:59:43', NULL);
INSERT INTO `system_menu` VALUES (2004, '创建流程', 2002, 1, 'create', 'flyflow/flow/create', NULL, 1, 1, NULL, 'C', '1', '0', 'flyflow:flow:create', 'component', 'admin', '2024-05-06 12:56:35', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2005, '任务管理', 2000, 3, 'task', NULL, NULL, 1, 0, NULL, 'M', '0', '0', NULL, 'date', 'admin', '2024-05-06 13:29:59', 'admin', '2025-02-27 11:19:29', NULL);
INSERT INTO `system_menu` VALUES (2006, '待办任务', 2005, 1, 'todo', 'flyflow/task/pending', NULL, 1, 1, NULL, 'C', '0', '0', 'flyflow:task:pending', 'date_new_icon', 'admin', '2024-05-06 13:30:36', 'admin', '2025-02-27 10:57:08', NULL);
INSERT INTO `system_menu` VALUES (2007, '我的发起', 2005, 2, 'started', 'flyflow/task/started', NULL, 1, 1, NULL, 'C', '0', '0', 'flyflow:task:started', 'button', 'admin', '2024-05-06 13:32:07', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2008, '我的已办', 2005, 3, 'completed', 'flyflow/task/completed', NULL, 1, 1, NULL, 'C', '0', '0', 'flyflow:task:completed', 'download', 'admin', '2024-05-06 13:33:44', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2009, '抄送我的', 2005, 4, 'cc', 'flyflow/task/cc', NULL, 1, 1, NULL, 'C', '0', '0', 'flyflow:task:cc', 'example', 'admin', '2024-05-06 13:35:08', 'admin', '2024-05-06 13:35:51', NULL);
INSERT INTO `system_menu` VALUES (2010, '数字证书', 1, 10, 'ca', NULL, NULL, 1, 0, NULL, 'M', '1', '1', NULL, 'password', 'admin', NULL, '小桐', '2025-12-30 13:12:47', NULL);
INSERT INTO `system_menu` VALUES (2011, '证书管理', 2010, 1, 'cert', 'system/ca/cert/index', NULL, 1, 0, NULL, 'C', '0', '0', 'ca:cert:list', '#', 'admin', '2024-08-18 01:49:14', NULL, NULL, '证书管理菜单');
INSERT INTO `system_menu` VALUES (2012, '证书管理查询', 2010, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:cert:query', '#', 'admin', '2024-08-18 01:49:14', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2013, '证书管理新增', 2010, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:cert:add', '#', 'admin', '2024-08-18 01:49:14', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2014, '证书管理修改', 2010, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:cert:edit', '#', 'admin', '2024-08-18 01:49:15', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2015, '证书管理删除', 2010, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:cert:remove', '#', 'admin', '2024-08-18 01:49:15', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2016, '证书管理导出', 2010, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:cert:export', '#', 'admin', '2024-08-18 01:49:15', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2017, '主体管理', 2010, 0, 'subject', 'system/ca/subject/index', NULL, 1, 0, NULL, 'C', '0', '0', 'ca:subject:list', '#', 'admin', '2024-08-18 01:49:32', 'admin', '2024-08-18 01:49:49', '主体管理菜单');
INSERT INTO `system_menu` VALUES (2018, '主体管理查询', 2017, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:subject:query', '#', 'admin', '2024-08-18 01:49:32', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2019, '主体管理新增', 2017, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:subject:add', '#', 'admin', '2024-08-18 01:49:32', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2020, '主体管理修改', 2017, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:subject:edit', '#', 'admin', '2024-08-18 01:49:32', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2021, '主体管理删除', 2017, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:subject:remove', '#', 'admin', '2024-08-18 01:49:32', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2022, '主体管理导出', 2017, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'ca:subject:export', '#', 'admin', '2024-08-18 01:49:32', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2026, '应用管理', 1, 1, 'client', 'system/auth/client/index', NULL, 1, 0, NULL, 'C', '1', '1', 'auth:client:list', 'github', 'admin', '2024-08-31 14:33:05', '小桐', '2025-12-31 15:38:56', '应用管理菜单');
INSERT INTO `system_menu` VALUES (2027, '应用管理查询', 2026, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'auth:client:query', '#', 'admin', '2024-08-31 14:33:05', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2028, '应用管理新增', 2026, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'auth:client:add', '#', 'admin', '2024-08-31 14:33:05', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2029, '应用管理修改', 2026, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'auth:client:edit', '#', 'admin', '2024-08-31 14:33:05', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2030, '应用管理删除', 2026, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'auth:client:remove', '#', 'admin', '2024-08-31 14:33:05', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2031, '应用管理导出', 2026, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'auth:client:export', '#', 'admin', '2024-08-31 14:33:05', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2068, '消息模板', 1, 0, 'messageTemplate', 'system/system/messageTemplate/index', NULL, 1, 0, NULL, 'C', '1', '1', 'system:message:messageTemplate:list', 'email', 'admin', '2024-11-01 09:52:03', '小桐', '2025-12-31 15:38:50', '消息模板菜单');
INSERT INTO `system_menu` VALUES (2069, '消息模板查询', 2068, 1, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:message:messageTemplate:query', '#', 'admin', '2024-11-01 09:52:03', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2070, '消息模板新增', 2068, 2, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:message:messageTemplate:add', '#', 'admin', '2024-11-01 09:52:03', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2071, '消息模板修改', 2068, 3, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:message:messageTemplate:edit', '#', 'admin', '2024-11-01 09:52:03', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2072, '消息模板删除', 2068, 4, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:message:messageTemplate:remove', '#', 'admin', '2024-11-01 09:52:03', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2073, '消息模板导出', 2068, 5, '#', NULL, NULL, 1, 0, NULL, 'F', '0', '0', 'system:message:messageTemplate:export', '#', 'admin', '2024-11-01 09:52:03', NULL, NULL, NULL);
INSERT INTO `system_menu` VALUES (2190, '系统配置', 1, 11, 'sysContent', 'system/system/content/index', NULL, 1, 0, NULL, 'C', '1', '1', 'system:system:content:query', 'build', 'admin', '2024-12-31 11:16:14', '小桐', '2025-12-31 15:39:08', NULL);
INSERT INTO `system_menu` VALUES (2245, '模型中心', 0, 10, 'model/manage', 'model/modelManage/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:model:list', 'model-administration', '吴同', '2025-11-14 15:32:43', '吴同', '2026-07-20 14:19:25', NULL);
INSERT INTO `system_menu` VALUES (2253, '模型审批', 0, 50, 'model/audit', 'model/modelAudit/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:modelAudit:audit:list', 'model-approve', '吴同', '2026-07-14 15:49:56', '吴同', '2026-07-20 14:14:23', NULL);
INSERT INTO `system_menu` VALUES (2254, '模型文件部署', 2245, 10, 'model/fileResource', 'model/fileResource/index', NULL, 1, 0, NULL, 'C', '1', '0', 'model:fileResource:fileresource:list', '#', 'admin', '2026-07-17 13:38:23', 'qModel', '2026-07-20 11:50:27', '模型文件部署菜单');
INSERT INTO `system_menu` VALUES (2255, '模型文件部署查询', 2254, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:fileResource:fileresource:query', '#', 'admin', '2026-07-17 13:38:23', '', NULL, '');
INSERT INTO `system_menu` VALUES (2256, '模型文件部署新增', 2254, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:fileResource:fileresource:add', '#', 'admin', '2026-07-17 13:38:23', '', NULL, '');
INSERT INTO `system_menu` VALUES (2257, '模型文件部署修改', 2254, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:fileResource:fileresource:edit', '#', 'admin', '2026-07-17 13:38:23', '', NULL, '');
INSERT INTO `system_menu` VALUES (2258, '模型文件部署删除', 2254, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:fileResource:fileresource:remove', '#', 'admin', '2026-07-17 13:38:23', '', NULL, '');
INSERT INTO `system_menu` VALUES (2259, '模型文件部署导出', 2254, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:fileResource:fileresource:export', '#', 'admin', '2026-07-17 13:38:23', '', NULL, '');
INSERT INTO `system_menu` VALUES (2260, '模型文件部署导入', 2254, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:fileResource:fileresource:import', '#', 'admin', '2026-07-17 13:38:23', '', NULL, '');
INSERT INTO `system_menu` VALUES (2261, '构建日志', 0, 40, 'model/buildLog', 'model/buildLog/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:buildLog:buildlog:list', 'build-log', '吴同', '2026-07-17 13:39:16', '吴同', '2026-07-20 14:14:10', '构建日志菜单');
INSERT INTO `system_menu` VALUES (2262, '构建日志查询', 2261, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:buildLog:buildlog:query', '#', 'admin', '2026-07-17 13:39:16', '', NULL, '');
INSERT INTO `system_menu` VALUES (2263, '构建日志新增', 2261, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:buildLog:buildlog:add', '#', 'admin', '2026-07-17 13:39:16', '', NULL, '');
INSERT INTO `system_menu` VALUES (2264, '构建日志修改', 2261, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:buildLog:buildlog:edit', '#', 'admin', '2026-07-17 13:39:16', '', NULL, '');
INSERT INTO `system_menu` VALUES (2265, '构建日志删除', 2261, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:buildLog:buildlog:remove', '#', 'admin', '2026-07-17 13:39:16', '', NULL, '');
INSERT INTO `system_menu` VALUES (2266, '构建日志导出', 2261, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:buildLog:buildlog:export', '#', 'admin', '2026-07-17 13:39:16', '', NULL, '');
INSERT INTO `system_menu` VALUES (2267, '构建日志导入', 2261, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:buildLog:buildlog:import', '#', 'admin', '2026-07-17 13:39:16', '', NULL, '');
INSERT INTO `system_menu` VALUES (2268, '调用记录', 0, 30, 'model/invokeHistory', 'model/invokeHistory/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:invokeHistory:invokehistory:list', 'call-record', '吴同', '2026-07-17 13:39:50', '吴同', '2026-07-20 14:13:58', '模型调用历史记录菜单');
INSERT INTO `system_menu` VALUES (2269, '模型调用历史记录查询', 2268, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:invokeHistory:invokehistory:query', '#', 'admin', '2026-07-17 13:39:50', '', NULL, '');
INSERT INTO `system_menu` VALUES (2270, '模型调用历史记录新增', 2268, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:invokeHistory:invokehistory:add', '#', 'admin', '2026-07-17 13:39:50', '', NULL, '');
INSERT INTO `system_menu` VALUES (2271, '模型调用历史记录修改', 2268, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:invokeHistory:invokehistory:edit', '#', 'admin', '2026-07-17 13:39:50', '', NULL, '');
INSERT INTO `system_menu` VALUES (2272, '模型调用历史记录删除', 2268, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:invokeHistory:invokehistory:remove', '#', 'admin', '2026-07-17 13:39:50', '', NULL, '');
INSERT INTO `system_menu` VALUES (2273, '模型调用历史记录导出', 2268, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:invokeHistory:invokehistory:export', '#', 'admin', '2026-07-17 13:39:50', '', NULL, '');
INSERT INTO `system_menu` VALUES (2274, '模型调用历史记录导入', 2268, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:invokeHistory:invokehistory:import', '#', 'admin', '2026-07-17 13:39:50', '', NULL, '');
INSERT INTO `system_menu` VALUES (2276, '模型管理查询', 2245, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:model:query', '#', 'admin', '2026-07-20 10:53:27', 'qModel', '2026-07-20 11:31:48', '');
INSERT INTO `system_menu` VALUES (2277, '模型管理新增', 2245, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:model:add', '#', 'admin', '2026-07-20 10:53:27', 'qModel', '2026-07-20 11:31:52', '');
INSERT INTO `system_menu` VALUES (2278, '模型管理修改', 2245, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:model:edit', '#', 'admin', '2026-07-20 10:53:27', 'qModel', '2026-07-20 11:32:03', '');
INSERT INTO `system_menu` VALUES (2279, '模型管理删除', 2245, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:model:remove', '#', 'admin', '2026-07-20 10:53:27', 'qModel', '2026-07-20 11:32:08', '');
INSERT INTO `system_menu` VALUES (2280, '模型管理导出', 2245, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:model:export', '#', 'admin', '2026-07-20 10:53:27', 'qModel', '2026-07-20 11:32:13', '');
INSERT INTO `system_menu` VALUES (2281, '模型管理导入', 2245, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:model:import', '#', 'admin', '2026-07-20 10:53:27', 'qModel', '2026-07-20 11:32:18', '');
INSERT INTO `system_menu` VALUES (2282, '模型配置详情', 2245, 20, 'config', 'model/model/index', NULL, 1, 0, NULL, 'C', '1', '0', 'model:config:config:list', '#', 'admin', '2026-07-20 10:53:47', 'qModel', '2026-07-20 11:59:11', '模型配置详情菜单');
INSERT INTO `system_menu` VALUES (2283, '模型配置详情查询', 2282, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:config:config:query', '#', 'admin', '2026-07-20 10:53:47', '', NULL, '');
INSERT INTO `system_menu` VALUES (2284, '模型配置详情新增', 2282, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:config:config:add', '#', 'admin', '2026-07-20 10:53:47', '', NULL, '');
INSERT INTO `system_menu` VALUES (2285, '模型配置详情修改', 2282, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:config:config:edit', '#', 'admin', '2026-07-20 10:53:47', '', NULL, '');
INSERT INTO `system_menu` VALUES (2286, '模型配置详情删除', 2282, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:config:config:remove', '#', 'admin', '2026-07-20 10:53:47', '', NULL, '');
INSERT INTO `system_menu` VALUES (2287, '模型配置详情导出', 2282, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:config:config:export', '#', 'admin', '2026-07-20 10:53:47', '', NULL, '');
INSERT INTO `system_menu` VALUES (2288, '模型配置详情导入', 2282, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:config:config:import', '#', 'admin', '2026-07-20 10:53:47', '', NULL, '');
INSERT INTO `system_menu` VALUES (2296, '模型分类', 0, 20, 'model/classify', 'model/modelClassify/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:classify:classify:list', 'category-management', '吴同', '2026-07-20 11:21:25', '吴同', '2026-07-20 13:42:46', '模型分类菜单');
INSERT INTO `system_menu` VALUES (2297, '模型分类查询', 2296, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:classify:classify:query', '#', 'admin', '2026-07-20 11:21:25', '', NULL, '');
INSERT INTO `system_menu` VALUES (2298, '模型分类新增', 2296, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:classify:classify:add', '#', 'admin', '2026-07-20 11:21:25', '', NULL, '');
INSERT INTO `system_menu` VALUES (2299, '模型分类修改', 2296, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:classify:classify:edit', '#', 'admin', '2026-07-20 11:21:25', '', NULL, '');
INSERT INTO `system_menu` VALUES (2300, '模型分类删除', 2296, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:classify:classify:remove', '#', 'admin', '2026-07-20 11:21:25', '', NULL, '');
INSERT INTO `system_menu` VALUES (2301, '模型分类导出', 2296, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:classify:classify:export', '#', 'admin', '2026-07-20 11:21:25', '', NULL, '');
INSERT INTO `system_menu` VALUES (2302, '模型分类导入', 2296, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:classify:classify:import', '#', 'admin', '2026-07-20 11:21:25', '', NULL, '');
INSERT INTO `system_menu` VALUES (2303, '计算历史', 2337, 2, 'model/operate', 'model/operateList/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:operate:operate:list', 'calculate-history', '吴同', '2026-07-20 14:23:04', '吴同', '2026-07-20 15:16:31', '模型历史管理菜单');
INSERT INTO `system_menu` VALUES (2304, '模型历史管理查询', 2303, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:operate:operate:query', '#', 'admin', '2026-07-20 14:23:04', '', NULL, '');
INSERT INTO `system_menu` VALUES (2305, '模型历史管理新增', 2303, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:operate:operate:add', '#', 'admin', '2026-07-20 14:23:04', '', NULL, '');
INSERT INTO `system_menu` VALUES (2306, '模型历史管理修改', 2303, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:operate:operate:edit', '#', 'admin', '2026-07-20 14:23:04', '', NULL, '');
INSERT INTO `system_menu` VALUES (2307, '模型历史管理删除', 2303, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:operate:operate:remove', '#', 'admin', '2026-07-20 14:23:04', '', NULL, '');
INSERT INTO `system_menu` VALUES (2308, '模型历史管理导出', 2303, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:operate:operate:export', '#', 'admin', '2026-07-20 14:23:04', '', NULL, '');
INSERT INTO `system_menu` VALUES (2309, '模型历史管理导入', 2303, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:operate:operate:import', '#', 'admin', '2026-07-20 14:23:04', '', NULL, '');
INSERT INTO `system_menu` VALUES (2317, '模型审批修改', 2253, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelAudit:audit:edit', '#', '	\r\n吴同', '2026-07-23 13:51:31', '', NULL, '');
INSERT INTO `system_menu` VALUES (2318, '模型审批查询', 2253, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelAudit:audit:query', '#', '吴同', '2026-07-23 13:51:31', '', NULL, '');
INSERT INTO `system_menu` VALUES (2319, '计算任务', 2337, 1, 'model/calc', 'model/calc/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:calc:calc:list', 'model-calculation', '吴同', '2026-07-27 14:31:18', '吴同', NULL, '模型计算任务菜单');
INSERT INTO `system_menu` VALUES (2320, '模型计算任务查询', 2319, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calc:calc:query', '#', 'admin', '2026-07-27 14:31:18', '', NULL, '');
INSERT INTO `system_menu` VALUES (2321, '模型计算任务新增', 2319, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calc:calc:add', '#', 'admin', '2026-07-27 14:31:18', '', NULL, '');
INSERT INTO `system_menu` VALUES (2322, '模型计算任务修改', 2319, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calc:calc:edit', '#', 'admin', '2026-07-27 14:31:18', '', NULL, '');
INSERT INTO `system_menu` VALUES (2323, '模型计算任务删除', 2319, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calc:calc:remove', '#', 'admin', '2026-07-27 14:31:18', '', NULL, '');
INSERT INTO `system_menu` VALUES (2324, '模型计算任务导出', 2319, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calc:calc:export', '#', 'admin', '2026-07-27 14:31:18', '', NULL, '');
INSERT INTO `system_menu` VALUES (2325, '模型计算任务导入', 2319, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calc:calc:import', '#', 'admin', '2026-07-27 14:31:18', '', NULL, '');
INSERT INTO `system_menu` VALUES (2326, '模型计算执行记录', 2319, 1, 'calcExecution', 'model/calcExecution/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:calcExecution:calcexecution:list', '#', 'admin', '2026-08-05 14:38:43', '', NULL, '模型计算执行记录菜单');
INSERT INTO `system_menu` VALUES (2327, '模型计算执行记录查询', 2326, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calcExecution:calcexecution:query', '#', 'admin', '2026-08-05 14:38:43', '', NULL, '');
INSERT INTO `system_menu` VALUES (2328, '模型计算执行记录新增', 2326, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calcExecution:calcexecution:add', '#', 'admin', '2026-08-05 14:38:43', '', NULL, '');
INSERT INTO `system_menu` VALUES (2329, '模型计算执行记录修改', 2326, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calcExecution:calcexecution:edit', '#', 'admin', '2026-08-05 14:38:43', '', NULL, '');
INSERT INTO `system_menu` VALUES (2330, '模型计算执行记录删除', 2326, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calcExecution:calcexecution:remove', '#', 'admin', '2026-08-05 14:38:43', '', NULL, '');
INSERT INTO `system_menu` VALUES (2331, '模型计算执行记录导出', 2326, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calcExecution:calcexecution:export', '#', 'admin', '2026-08-05 14:38:43', '', NULL, '');
INSERT INTO `system_menu` VALUES (2332, '模型计算执行记录导入', 2326, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:calcExecution:calcexecution:import', '#', 'admin', '2026-08-05 14:38:43', '', NULL, '');
INSERT INTO `system_menu` VALUES (2333, '密钥管理', 0, 70, 'model/key', 'model/modelKey/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:modelKey:key:list', 'password', '吴同', '2026-07-31 17:09:48', '吴同', '2026-07-31 17:14:15', '模型访问 key菜单');
INSERT INTO `system_menu` VALUES (2334, '密钥管理复制', 2333, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelKey:key:copy', '#', 'admin', '2026-07-31 17:09:48', '', NULL, '');
INSERT INTO `system_menu` VALUES (2335, '密钥管理新增', 2333, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelKey:key:add', '#', 'admin', '2026-07-31 17:09:49', '', NULL, '');
INSERT INTO `system_menu` VALUES (2336, '密钥管理删除', 2333, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelKey:key:remove', '#', 'admin', '2026-07-31 17:09:49', '', NULL, '');
INSERT INTO `system_menu` VALUES (2337, '模型计算', 0, 60, 'calc', NULL, NULL, 1, 0, NULL, 'M', '0', '0', NULL, 'model-calculation', '吴同', '2024-05-06 06:12:17', '吴同', '2025-12-31 10:03:45', '系统管理目录');
INSERT INTO `system_menu` VALUES (2444, 'API管理', 0, 80, 'data/api', 'model/modelData/api/index', NULL, 1, 0, NULL, 'C', '0', '0', 'model:modelData:dataapi:list', 'apigl', 'admin', '2026-08-19 15:09:29', '超级管理员', '2026-08-21 09:09:14', 'API管理菜单');
INSERT INTO `system_menu` VALUES (2445, 'API管理查询', 2444, 1, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelData:dataapi:query', '#', 'admin', '2026-08-19 15:09:29', '', NULL, '');
INSERT INTO `system_menu` VALUES (2446, 'API管理新增', 2444, 2, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelData:dataapi:add', '#', 'admin', '2026-08-19 15:09:30', '', NULL, '');
INSERT INTO `system_menu` VALUES (2447, 'API管理修改', 2444, 3, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelData:dataapi:edit', '#', 'admin', '2026-08-19 15:09:30', '', NULL, '');
INSERT INTO `system_menu` VALUES (2448, 'API管理删除', 2444, 4, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelData:dataapi:remove', '#', 'admin', '2026-08-19 15:09:30', '', NULL, '');
INSERT INTO `system_menu` VALUES (2449, 'API管理导出', 2444, 5, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelData:dataapi:export', '#', 'admin', '2026-08-19 15:09:30', '', NULL, '');
INSERT INTO `system_menu` VALUES (2350, 'API管理导入', 2444, 6, '#', '', NULL, 1, 0, NULL, 'F', '0', '0', 'model:modelData:dataapi:import', '#', 'admin', '2026-08-19 15:09:30', '', NULL, '');

-- ----------------------------
-- Table structure for system_notice
-- ----------------------------
DROP TABLE IF EXISTS `system_notice`;
CREATE TABLE `system_notice` (
  `notice_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '公告标题',
  `notice_type` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` blob NULL COMMENT '公告内容',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '通知公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_notice
-- ----------------------------
INSERT INTO `system_notice` VALUES (14, 'qModel v1.0.0 正式发布', '2', 0x3C68313EF09F9A8020714D6F64656C20312E302E3020E6ADA3E5BC8FE58F91E5B8833C2F68313E3C703E714D6F64656C20312E302E3020E698AFE68891E4BBACE68EA8E587BAE79A84E9A696E4B8AAE6ADA3E5BC8FE78988E69CACEFBC8CE6A087E5BF97E79D80E7AE97E6B395E6A8A1E59E8BE585A8E7949FE591BDE591A8E69C9FE7AEA1E79086E883BDE58A9BE79A84E585A8E99DA2E890BDE59CB0E38082E69CACE78988E69CACE8819AE784A6E4BA8EE4BC81E4B89AE7BAA7E6A8A1E59E8BE8B584E4BAA7E79A84E7BB9FE4B880E7BAB3E7AEA1E4B88EE9AB98E69588E8B083E794A8EFBC8CE68F90E4BE9BE4BB8EE6A8A1E59E8BE58886E7B1BBE38081E9858DE7BDAEE588B0E59CA8E7BABFE8AEA1E7AE97E4B88EE58E86E58FB2E8BFBDE6BAAFE79A84E4B880E7AB99E5BC8FE883BDE58A9BEFBC8CE887B4E58A9BE4BA8EE68993E980A0E6A087E58786E58C96E38081E58FAFE8A786E58C96E38081E58FAFE5A48DE794A8E79A84E699BAE883BDE6A8A1E59E8BE4B8ADE69EA2E5B9B3E58FB0E380823C2F703E3C68323EE29CA820E6A0B8E5BF83E58A9FE883BDE4BAAEE782B93C2F68323E3C756C3E3C6C693EF09F9782EFB88F20E7B1BBE79BAEE7AEA1E790863C2F6C693E3C6C693EE694AFE68C81E5AFB9E7AE97E6B395E6A8A1E59E8BE8BF9BE8A18CE5A49AE7BAA7E58886E7B1BBE4B88EE6A087E7ADBEE58C96E7AEA1E79086EFBC8CE69E84E5BBBAE6B885E699B0E79A84E6A8A1E59E8BE8B584E4BAA7E79BAEE5BD95E4BD93E7B3BBEFBC8CE4BEBFE4BA8EE5BFABE9809FE6A380E7B4A2E4B88EE7BB84E7BB87E6A8A1E59E8BE8B584E6BA90E380823C2F6C693E3C6C693EF09FA49620E6A8A1E59E8BE7AEA1E790863C2F6C693E3C6C693EE68F90E4BE9BE5AFB9203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E6578653C2F636F64653E20E58FAFE689A7E8A18CE7A88BE5BA8FE4B88E203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E41504920E68EA5E58FA33C2F636F64653E20E7B1BBE59E8BE7AE97E6B395E6A8A1E59E8BE79A84E7BB9FE4B880E6B3A8E5868CE4B88EE9858DE7BDAEE883BDE58A9BEFBC8CE694AFE68C81E7B2BEE7BB86E58C96E5AE9AE4B989E6A8A1E59E8BE79A84E8BE93E585A5E58F82E695B0E7BB93E69E84E38081E8BE93E587BAE7BB93E69E9CE6A0BCE5BC8FE58F8AE695B0E68DAEE7B1BBE59E8BEFBC8CE7A1AEE4BF9DE6A8A1E59E8BE8B083E794A8E8A784E88C83E4B88EE8AFADE4B989E4B880E887B4E680A7E380823C2F6C693E3C6C693EF09FA7AE20E6A8A1E59E8BE8AEA1E7AE973C2F6C693E3C6C693EE694AFE68C81E59CA8E5B9B3E58FB0E4B88AE79BB4E68EA5E9858DE7BDAEE6A8A1E59E8BE68980E99C80E79A84E585B7E4BD93E8BE93E585A5E58F82E695B0EFBC8CE4B880E994AEE8A7A6E58F91E59CA8E7BABFE8AEA1E7AE97EFBC8CE5B9B6E5AE9EE697B6E69FA5E79C8BE7BB93E69E84E58C96E8BE93E587BAE7BB93E69E9CEFBC8CE5AE9EE78EB0E2809CE68980E9858DE58DB3E68980E5BE97E2809DE79A84E4BAA4E4BA92E5BC8FE6A8A1E59E8BE9AA8CE8AF81E4BD93E9AA8CE380823C2F6C693E3C6C693EF09F939C20E8AEA1E7AE97E58E86E58FB23C2F6C693E3C6C693EE887AAE58AA8E8AEB0E5BD95E6AF8FE4B880E6ACA1E6A8A1E59E8BE8B083E794A8E79A84E5AE8CE695B4E4B88AE4B88BE69687EFBC8CE58C85E68BACE8BE93E585A5E58F82E695B0E38081E8BE93E587BAE7BB93E69E9CE38081E689A7E8A18CE697B6E997B4E4B88EE8B083E794A8E4BABAE4BFA1E681AFEFBC8CE694AFE68C81E68C89E6A8A1E59E8BE38081E697B6E997B4E68896E794A8E688B7E7BBB4E5BAA6E8BFBDE6BAAFE58E86E58FB2E8AEA1E7AE97E8AEB0E5BD95EFBC8CE4BF9DE99A9CE8BF87E7A88BE58FAFE5AEA1E8AEA1E38081E7BB93E69E9CE58FAFE5A48DE78EB0E380823C2F6C693E3C2F756C3E3C703EF09F8E8920E789B9E588ABE8AFB4E6988EEFBC9A3C2F703E3C703E714D6F64656C20312E302E3020E4BD9CE4B8BAE5B9B3E58FB0E79A84E5A5A0E59FBAE78988E69CACEFBC8CE5BBBAE7AB8BE4BA86E6A8A1E59E8BE8B584E4BAA7E58C96E7AEA1E79086E79A84E6A0B8E5BF83E6A186E69EB6E38082E69CAAE69DA5E68891E4BBACE5B086E68C81E7BBADE5A29EE5BCBAE6A8A1E59E8BE68EA5E585A5E4B88EE8BF90E8A18CE38081E6A8A1E59E8BE7AEA1E79086E38081E6A8A1E59E8BE8AEA1E7AE97E38081E69C8DE58AA1E6B2BBE79086E4B88EE8B083E5BAA6E7AD89E883BDE58A9BE38082E8AF9AE98280E682A8E4BD93E9AA8C20714D6F64656CEFBC8CE5BC80E590AFE7AE97E6B395E6A8A1E59E8BE79A84E6A087E58786E58C96E6B2BBE79086E4B88EE9AB98E69588E5BA94E794A8E696B0E7AF87E7ABA0EFBC813C2F703E, '0', '超级管理员', '2026-05-21 15:04:55', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (15, 'qModel v1.1.0 正式发布', '2', 0x3C68313EF09F9A8020714D6F64656C20E6A8A1E59E8BE5B9B3E58FB0E5BC80E6BA90E789882076312E312E3020E69BB4E696B0E697A5E5BF973C2F68313E3C68323EF09FA7AD20E78988E69CACE6A682E8BFB03C2F68323E3C703EE69CACE6ACA1E78988E69CACE4B8BAE6A8A1E59E8BE68EA5E585A5E9878DE69E84E38081E9A1B5E99DA2E694B9E78988E4B88EE7B3BBE7BB9FE6A087E58786E58C96E4BC98E58C96E78988E69CACEFBC8CE6A0B8E5BF83E9878DE69E84415049E68EA5E58FA3E6A8A1E59E8BE585A8E993BEE8B7AFE68EA5E585A5E883BDE58A9BEFBC8CE7BB86E58886E5A49AE7B1BBE989B4E69D83E6A8A1E5BC8FEFBC8CE5908CE6ADA5E585A8E696B0E694B9E78988E6A8A1E59E8BE7AEA1E79086E9A1B5E99DA2EFBC8CE5B9B6E7BB9FE4B880E585A8E7AB99E9A1B5E99DA2E8A786E8A789E4B88EE4BAA4E4BA92E8A784E88C83EFBC8CE68F90E58D87E5A496E983A8E6A8A1E59E8BE68EA5E585A5E4BEBFE68DB7E5BAA6E38081E9A1B5E99DA2E6938DE4BD9CE4BD93E9AA8CE4B88EE5B9B3E58FB0E695B4E4BD93E6A087E58786E58C96E7A88BE5BAA6E380823C2F703E3C68323EF09F9BA020E4B8BBE8A681E69BB4E696B0E58685E5AEB93C2F68323E3C703E31EFB88FE283A320E9878DE69E842041504920E68EA5E58FA3E6A8A1E59E8BE68EA5E585A5E883BDE58A9B3C2F703E3C756C3E3C6C693EE9878DE69E84E5BA95E5B182E6A8A1E59E8BE68EA5E585A5E980BBE8BE91EFBC8CE5AE8CE695B4E8A686E79B96E6A8A1E59E8BE59FBAE69CACE4BFA1E681AFE6B3A8E5868CE38081415049E58F82E695B0E9858DE7BDAEE38081E58AA8E68081546F6B656EE8AEA4E8AF81E38081E8BE93E585A5E8BE93E587BAE887AAE5AE9AE4B989E5AE9AE4B989E38081E59CA8E7BABFE8B083E8AF95E585A8E6B581E7A88BE883BDE58A9BEFBC9B3C2F6C693E3C6C693EE7BB9FE4B880E5A496E983A8E6A8A1E59E8BE68EA5E585A5E6A087E58786EFBC8CE8AEA9E7ACACE4B889E696B9E6A8A1E59E8BE69C8DE58AA1E68EA5E585A5E69BB4E58AA0E6A087E58786E38081E781B5E6B4BBE38081E9AB98E69588E380823C2F6C693E3C2F756C3E3C703E32EFB88FE283A320E6A8A1E59E8BE7AEA1E79086E9A1B5E99DA2E9878DE69E84E8AEBEE8AEA13C2F703E3C756C3E3C6C693EE5AFB9E6A8A1E59E8BE7AEA1E79086E9A1B5E99DA2E8BF9BE8A18CE695B4E4BD93E694B9E78988E9878DE69E84EFBC8CE4BC98E58C96E5B883E5B180E7BB93E69E84E4B88EE6938DE4BD9CE58AA8E7BABFEFBC8CE6A8A1E59E8BE69FA5E79C8BE38081E9858DE7BDAEE38081E8B083E8AF95E6938DE4BD9CE69BB4E79BB4E8A782E380823C2F6C693E3C2F756C3E3C703E33EFB88FE283A320E7BB86E58886E4B889E7B1BB415049E989B4E69D83E9858DE7BDAEE696B9E6A1883C2F703E3C756C3E3C6C693EE697A0E989B4E69D83E6A8A1E5BC8FEFBC9AE697A0E99C80E587ADE8AF81EFBC8CE79BB4E68EA5E8AEBFE997AEE6A8A1E59E8BE68EA5E58FA3EFBC9B3C2F6C693E3C6C693EE59BBAE5AE9AE587ADE8AF81E6A8A1E5BC8FEFBC9AE694AFE68C81E59BBAE5AE9A546F6B656EE38081415049204B6579E99D99E68081E989B4E69D83E9858DE7BDAEEFBC9B3C2F6C693E3C6C693EE58AA8E68081E587ADE8AF81E6A8A1E5BC8FEFBC9AE694AFE68C81E58AA8E68081546F6B656EE68EA5E58FA3E989B4E69D83E9858DE7BDAEEFBC8CE98082E9858DE99C80E5AE9EE697B6E88EB7E58F96E4BBA4E7898CE79A84E6A8A1E59E8BE69C8DE58AA1E380823C2F6C693E3C2F756C3E3C703E34EFB88FE283A320E7B3BBE7BB9FE9A1B5E99DA2E6A087E58786E58C96E8B083E695B43C2F703E3C756C3E3C6C693EE7BB9FE4B880E585A8E7AB99E9A1B5E99DA2E5B883E5B180E38081E7BB84E4BBB6E6A0B7E5BC8FE38081E4BAA4E4BA92E980BBE8BE91EFBC8CE5AE8CE68890E585A8E5B9B3E58FB0E9A1B5E99DA2E6A087E58786E58C96E695B4E694B9EFBC8CE8A786E8A789E4B88EE6938DE4BD9CE4BD93E9AA8CE4BF9DE68C81E4B880E887B4E380823C2F6C693E3C2F756C3E3C68323EF09F938C20E78988E69CACE680BBE7BB933C2F68323E3C703E714D6F64656C20E6A8A1E59E8BE5B9B3E58FB0E5BC80E6BA90E789882076312E312E3020E9878DE782B9E5AE8CE68890415049E6A8A1E59E8BE68EA5E585A5E5BA95E5B182E9878DE69E84E4B88EE9A1B5E99DA2E4BD93E7B3BBE58D87E7BAA7E38082E4B880E696B9E99DA2E690ADE5BBBAE6A087E58786E58C96E5A496E983A8E6A8A1E59E8BE68EA5E585A5E6B581E7A88BEFBC8CE58892E58886E4B889E7B1BBE5B7AEE5BC82E58C96E989B4E69D83E696B9E6A188EFBC8CE585BCE5AEB9E59084E7B1BBE7ACACE4B889E696B9E6A8A1E59E8BE68EA5E58FA3EFBC9BE58FA6E4B880E696B9E99DA2E9878DE69E84E6A8A1E59E8BE7AEA1E79086E9A1B5E99DA2EFBC8CE7BB9FE4B880E585A8E7AB99E9A1B5E99DA2E8AEBEE8AEA1E8A784E88C83EFBC8CE5A4A7E5B985E9998DE4BD8EE5A496E983A8E6A8A1E59E8BE5AFB9E68EA5E68890E69CACEFBC8CE5908CE697B6E68F90E58D87E5B9B3E58FB0E7958CE99DA2E695B4E6B481E5BAA6E4B88EE6938DE4BD9CE6B581E79585E5BAA6E380823C2F703E, '0', '超级管理员', '2026-06-21 15:07:38', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (16, 'qModel v1.2.0 正式发布', '2', 0x3C68313EF09F9A8020714D6F64656C20E6A8A1E59E8BE5B9B3E58FB0E5BC80E6BA90E789882076312E322E3020E69BB4E696B0E697A5E5BF973C2F68313E3C68323EF09FA7AD20E78988E69CACE6A682E8BFB03C2F68323E3C703EE69CACE6ACA1E78988E69CACE8819AE784A6E6A8A1E59E8BE68EA5E585A5E9878DE69E84E38081E9A1B5E99DA2E694B9E78988E4B88EE7B3BBE7BB9FE6A087E58786E58C96E4BC98E58C96EFBC8CE6A0B8E5BF83E58D87E7BAA7507974686F6EE8849AE69CACE6A8A1E59E8BE68EA5E585A5E883BDE58A9BEFBC8CE690ADE5BBBAE5AE8CE695B4E69CACE59CB0507974686F6EE8849AE69CACE6A8A1E59E8BE68EA5E585A5E993BEE8B7AFEFBC8CE694AFE68C815A4950E58E8BE7BCA9E58C85E4B88AE4BCA0E38081E4BE9DE8B596E887AAE58AA8E6A380E6B58BE38081E8849AE69CACE689A7E8A18CE8B083E5BAA6E7AD89E58A9FE883BDEFBC8CE696B9E4BEBFE794A8E688B7E5BFABE9809FE5B086E69CACE59CB0507974686F6EE7AE97E6B395E6A8A1E59E8BE68EA5E585A5E5B9B3E58FB0E7BB9FE4B880E7AEA1E79086E4B88EE8B083E794A8E380823C2F703E3C68323EF09F9BA020E4B8BBE8A681E69BB4E696B0E58685E5AEB93C2F68323E3C68333E31EFB88FE283A320E696B0E5A29E20507974686F6E20E8849AE69CACE6A8A1E59E8BE68EA5E585A5E883BDE58A9B3C2F68333E3C756C3E3C6C693EE694AFE68C81E4B88AE4BCA0E58C85E590AB203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E6D61696E2E70793C2F636F64653E20E5928C203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E726571756972656D656E74732E7478743C2F636F64653E20E79A84205A495020E58E8BE7BCA9E58C85EFBC9BE7BB9FE4B880E5A496E983A8E6A8A1E59E8BE68EA5E585A5E6A087E58786EFBC8CE7ACACE4B889E696B9E6A8A1E59E8BE69C8DE58AA1E68EA5E585A5E69BB4E6A087E58786E38081E781B5E6B4BBE38081E9AB98E69588E380823C2F6C693E3C6C693EE887AAE58AA8E6A0A1E9AA8CE58E8BE7BCA9E58C85E79BAEE5BD95E7BB93E69E84EFBC8CE6A380E6B58B203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E6D61696E2E70793C2F636F64653E20E698AFE590A6E5AD98E59CA8203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E707265646963743C2F636F64653E20E9A284E6B58BE587BDE695B0EFBC9B3C2F6C693E3C6C693EE5BC82E6ADA5E689ABE68F8F203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E726571756972656D656E74732E7478743C2F636F64653EEFBC8CE6A0A1E9AA8CE68980E99C80E4BE9DE8B596E58C85E5AE89E8A385E78AB6E68081EFBC9B3C2F6C693E3C6C693EE8B7A8E5B9B3E58FB0E887AAE58AA8E98082E9858D2057696E646F7773202F204C696E757820E78EAFE5A28320507974686F6E20E689A7E8A18CE591BDE4BBA4E380823C2F6C693E3C2F756C3E3C68333E32EFB88FE283A320E585A8E696B0E6A8A1E59E8BE8849AE69CACE689A7E8A18CE5BC95E6938E3C2F68333E3C756C3E3C6C693EE690ADE5BBBA204A61766120E8B083E794A820507974686F6E20E8849AE69CACE79A84E8BF9BE7A88BE9809AE4BFA1E69CBAE588B6EFBC9B3C2F6C693E3C6C693EE9809AE8BF87E6A087E58786E8BE93E585A5EFBC88737464696EEFBC89E4BCA0E98092204A534F4E20E6A0BCE5BC8FE8AFB7E6B182E58F82E695B0EFBC9B3C2F6C693E3C6C693EE7BB9FE4B880E8849AE69CACE8BE93E587BAE8A784E88C83EFBC8CE4BF9DE99A9CE8BF94E59B9E204A534F4E20E7BB93E69E9CE58FAFE6ADA3E5B8B8E8A7A3E69E90E380823C2F6C693E3C2F756C3E3C68333E33EFB88FE283A320E699BAE883BDE4BE9DE8B596E78EAFE5A283E6A380E6B58BE69CBAE588B63C2F68333E3C756C3E3C6C693EE887AAE58AA8E8A7A3E69E90203C636F6465207374796C653D22636F6C6F723A207267626128302C20302C20302C20302E38293B206261636B67726F756E642D636F6C6F723A20726762283234372C203234372C20323439293B223E726571756972656D656E74732E7478743C2F636F64653E20E58685E585A8E983A8E4BE9DE8B596E6B885E58D95EFBC9B3C2F6C693E3C6C693EE8B083E794A8E7B3BBE7BB9F2070697020E5B7A5E585B7E5AFB9E6AF94E5B7B2E5AE89E8A3852FE7BCBAE5A4B1E4BE9DE8B596E58C85EFBC9B3C2F6C693E3C6C693EE4BE9DE8B596E6A380E6B58BE5BC82E6ADA5E689A7E8A18CEFBC8CE4B88DE998BBE5A19EE4B8BBE4B89AE58AA1E6B581E7A88BEFBC9B3C2F6C693E3C6C693EE68C81E4B985E58C96E4BE9DE8B596E5AE89E8A385E697A5E5BF97EFBC8CE694AFE68C81E99A8FE697B6E69FA5E8AFA2E6A380E6B58BE7BB93E69E9CE380823C2F6C693E3C2F756C3E3C68323EF09F938C20E78988E69CACE680BBE7BB933C2F68323E3C703E714D6F64656C20E6A8A1E59E8BE5B9B3E58FB0E5BC80E6BA90E789882076312E322E3020E6A0B8E5BF83E5AE8CE6889020507974686F6E20E8849AE69CACE6A8A1E59E8BE585A8E993BEE8B7AFE68EA5E585A5E4BD93E7B3BBE690ADE5BBBAE380823C2F703E3C703EE4B880E696B9E99DA2E68993E9809AE8849AE69CACE4B88AE4BCA0E38081E59088E6B395E680A7E6A0A1E9AA8CE38081E4BBBBE58AA1E689A7E8A18CE5AE8CE695B4E6B581E7A88BEFBC8CE585BCE5AEB9204F4E4E58E380815079546F72636820E7AD89E4B8BBE6B581E69CBAE599A8E5ADA6E4B9A0E6A186E69EB6E6A8A1E59E8BE68EA5E585A5EFBC9B3C2F703E3C703EE58FA6E4B880E696B9E99DA2E68993E980A0E8B7A8E5B9B3E58FB0E8849AE69CACE689A7E8A18CE5BC95E6938EEFBC8CE4BF9DE99A9CE5A49AE6938DE4BD9CE7B3BBE7BB9FE78EAFE5A283E7A8B3E5AE9AE8BF90E8A18CE380823C2F703E3C703EE69CACE6ACA1E69BB4E696B0E5A4A7E5B985E9998DE4BD8EE69CACE59CB0E7AE97E6B395E6A8A1E59E8BE68EA5E585A5E997A8E6A79BEFBC8CE5BC80E58F91E88085E58FAFE5BFABE9809FE5AE8CE6889020507974686F6E20E6A8A1E59E8BE983A8E7BDB2E38081E59CA8E7BABFE6B58BE8AF95E4B88EE68EA5E58FA3E8B083E794A8E380823C2F703E, '0', '超级管理员', '2026-07-21 15:05:58', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (17, 'qModel v1.3.0 正式发布', '2', 0x3C68313E3C7374726F6E673EF09F9A8020714D6F64656C20E5BC80E6BA90E789882076312E332E3020E69BB4E696B0E697A5E5BF973C2F7374726F6E673E3C2F68313E3C68323E3C7374726F6E673EF09FA7AD20E78988E69CACE6A682E8BFB03C2F7374726F6E673E3C2F68323E3C703EE69CACE6ACA1E78988E69CACE6A0B8E5BF83E696B0E5A29EE6A8A1E59E8BE5AEA1E689B9E7AEA1E68EA7E883BDE58A9BEFBC8CE8A1A5E9BD90E6A8A1E59E8BE4B88AE7BABFE5AEA1E6A0B8E6B581E7A88BEFBC8CE5908CE697B6E5AE8CE68890E5BA95E5B182E9858DE7BDAEE38081E9A1B5E99DA2E5B195E7A4BAE38081E78988E69D83E4BFA1E681AFE7AD89E5A49AE9A1B9E7BB86E88A82E4BC98E58C96EFBC8CE68F90E58D87E5B9B3E58FB0E8A784E88C83E680A7E4B88EE4BDBFE794A8E4BD93E9AA8CE380823C2F703E3C68323E3C7374726F6E673EF09F9BA020E4B8BBE8A681E69BB4E696B0E58685E5AEB93C2F7374726F6E673E3C2F68323E3C68333E3C7374726F6E673E31EFB88FE283A320E696B0E5A29EE6A8A1E59E8BE5AEA1E689B9E585A8E6B581E7A88BE58A9FE883BD3C2F7374726F6E673E3C2F68333E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE696B0E5A29EE6A8A1E59E8BE5AEA1E6A0B8E6A8A1E59D97EFBC8CE5AEA1E6A0B8E58897E8A1A8E5B195E7A4BAE6A8A1E59E8BE5908DE7A7B0E38081E7BC96E7A081E38081E794B3E8AFB7E4BABAE38081E794B3E8AFB7E697B6E997B4E38081E5AEA1E6A0B8E78AB6E68081E38081E794B3E8AFB7E58F8AE68B92E7BB9DE79086E794B1EFBC8CE694AFE68C81E9809AE8BF87E38081E9A9B3E59B9EE5AEA1E6A0B8E6938DE4BD9C3C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE6A8A1E59E8BE4B8ADE5BF83E696B0E5A29E415049E38081507974686F6EE6A8A1E59E8BE5B9B6E58F91E5B883E5908EEFBC8CE887AAE58AA8E68F90E4BAA4E887B3E5AEA1E6A0B8E58897E8A1A8E5BE85E5AEA13C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE694AFE68C81E7B2BEE7BB86E58C96E5AEA1E6A0B8EFBC8CE9A9B3E59B9EE58FAFE5A1ABE58699E58E9FE59BA0E68BA6E688AAE4B88AE7BABFEFBC8CE9809AE8BF87E4BA8CE6ACA1E7A1AEE8AEA4E58DB3E58FAFE5AE8CE68890E6A8A1E59E8BE4B88AE7BABF3C2F703E3C68333E3C7374726F6E673E32EFB88FE283A320E5BA95E5B182E9858DE7BDAEE8B083E695B43C2F7374726F6E673E3C2F68333E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE8B083E695B4E7B3BBE7BB9FE695B0E68DAEE5889DE5A78BE58C96E8849AE69CACEFBC8CE98082E9858DE78988E69CACE8BFADE4BBA33C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE4BC98E58C96E9A1B9E79BAE446F636B657266696C65E9858DE7BDAEE69687E4BBB6EFBC8CE98082E9858DE696B0E78988E983A8E7BDB2E8A784E88C833C2F703E3C68333E3C7374726F6E673E33EFB88FE283A320E9A1B5E99DA2E4B88EE78988E69D83E4BC98E58C963C2F7374726F6E673E3C2F68333E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE4BC98E58C96E69E84E5BBBAE697A5E5BF97E38081E8B083E794A8E8AEB0E5BD95E9A1B5E99DA2E5B195E7A4BAE980BBE8BE91EFBC8CE68F90E58D87E69FA5E99885E4BD93E9AA8C3C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE8B083E695B4E9A696E9A1B542616E6E6572E59BBEE38081E5A4A9E6B094E5B195E7A4BAE6A0B7E5BC8FEFBC8CE7BB9FE4B880E9A696E9A1B5E8A786E8A789E9A38EE6A0BC3C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE69BB4E696B0E5B9B3E58FB0E585A8E7AB99E78988E69D83E4BFA1E681AFEFBC8CE5AE8CE59684E59088E8A784E5B195E7A4BA3C2F703E3C68323E3C7374726F6E673EF09F938C20E78988E69CACE680BBE7BB933C2F7374726F6E673E3C2F68323E3C703E714D6F64656C20E5BC80E6BA90E789882076312E332E3020E6A0B8E5BF83E696B0E5A29EE6A8A1E59E8BE4B88AE7BABFE5AEA1E689B9E997ADE78EAFE6B581E7A88BEFBC8CE8A784E88C83E6A8A1E59E8BE4B88AE7BABFE5AEA1E6A0B8E69D83E99990E4B88EE6B581E7A88BE38082E5908CE6ADA5E4BC98E58C96E5BA95E5B182E8849AE69CACE38081E983A8E7BDB2E9858DE7BDAEE38081E9A1B5E99DA2E5B195E7A4BAE58F8AE78988E69D83E4BFA1E681AFEFBC8CE59CA8E5A29EE5BCBAE5B9B3E58FB0E7AEA1E68EA7E883BDE58A9BE79A84E5908CE697B6EFBC8CE68F90E58D87E7B3BBE7BB9FE7A8B3E5AE9AE680A7E4B88EE7958CE99DA2E4BD93E9AA8CE380823C2F703E, '0', '超级管理员', '2026-07-28 16:22:05', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (18, 'qModel v1.4.0 正式发布', '2', 0x3C68313E3C7374726F6E673EF09F9A8020714D6F64656C20E5BC80E6BA90E789882076312E342E3020E69BB4E696B0E697A5E5BF973C2F7374726F6E673E3C2F68313E3C68323E3C7374726F6E673EF09FA7AD20E78988E69CACE6A682E8BFB03C2F7374726F6E673E3C2F68323E3C703EE69CACE6ACA1E78988E69CACE6A0B8E5BF83E696B0E5A29EE4B880E994AEE58F91E5B883415049E69C8DE58AA1E38081E585A8E993BEE8B7AFE8AEA1E7AE97E4BBBBE58AA1E38081E7A1ACE4BBB6E8B584E6BA90E79B91E68EA7E38081E7BB93E69E9CE58FAFE8A786E58C96E59B9BE5A4A7E6A0B8E5BF83E883BDE58A9BEFBC8CE68993E9809AE6A8A1E59E8BE5A496E983A8E8B083E794A8E5A381E59E92EFBC8CE5AE8CE59684E7AE97E6B395E4BBBBE58AA1E585A8E6B581E7A88BE58FAFE8BFBDE6BAAFE38081E58FAFE8A782E6B58BE883BDE58A9BE38082E5908CE697B6E5AE8CE68890E585A8E7AB995549E4BAA4E4BA92E6A087E58786E58C96E38081E59084E58A9FE883BDE6A8A1E59D97E4BC98E58C96E38081E7B3BBE7BB9F627567E4BFAEE5A48DE4B88EE8A784E88C83E7BB9FE4B880EFBC8CE5AFB9E9BD907144617461E38081714B6E6F77E4BAA7E59381E4BD93E7B3BBEFBC8CE5A4A7E5B985E68F90E58D87E5B9B3E58FB0E695B4E4BD93E680A7E4B88EE4BDBFE794A8E4BD93E9AA8CE380823C2F703E3C68323E3C7374726F6E673EF09F9BA020E4B8BBE8A681E69BB4E696B0E58685E5AEB93C2F7374726F6E673E3C2F68323E3C68333E3C7374726F6E673E31EFB88FE283A320E696B0E5A29EE6A8A1E59E8BE4B880E994AEE5AFB9E5A496415049E58F91E5B883E883BDE58A9B3C2F7374726F6E673E3C2F68333E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE694AFE68C81E5B7B2E58F91E5B883E6A8A1E59E8BE5AFB9E5A496E5BC80E694BEE8BF9CE7A88B415049E8B083E794A8EFBC8CE9858DE5A597E5B195E7A4BAE5AE8CE695B4E68EA5E58FA3E59CB0E59D80E38081E989B4E69D83E696B9E5BC8FE38081E8B083E794A8E58F82E695B0E4BFA1E681AFE380823C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE696B0E5A29EE5AF86E992A5E7AEA1E79086E58A9FE883BDEFBC8CE7BB9FE4B880E7AEA1E68EA7415049E8B083E794A8E69D83E99990EFBC8CE5AE9EE78EB0E6A8A1E59E8BE4B88EE7ACACE4B889E696B9E5B9B3E58FB0E4BA92E88194E4BA92E9809AEFBC8CE8A7A3E586B3E6A8A1E59E8BE4BB85E694AFE68C81E5B9B3E58FB0E58685E8B083E8AF95E79A84E7979BE782B9E380823C2F703E3C68333E3C7374726F6E673E32EFB88FE283A320E4B88AE7BABFE585A8E993BEE8B7AFE6A8A1E59E8BE8AEA1E7AE97E4BBBBE58AA1E4BD93E7B3BB3C2F7374726F6E673E3C2F68333E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE694AFE68C81E58FAFE8A786E58C96E5889BE5BBBAE6A8A1E59E8BE8AEA1E7AE97E4BBBBE58AA1EFBC8CE58FAFE887AAE4B8BBE585B3E88194E6A8A1E59E8BE38081E887AAE5AE9AE4B989E689A7E8A18CE7AD96E795A5E38081E7BB91E5AE9AE5AFB9E5BA94E695B0E68DAEE6BA90E58F82E695B0EFBC8CE98082E9858DE5A49AE7B1BBE4B89AE58AA1E59CBAE699AFE380823C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE690ADE5BBBAE5AE8CE695B4E4BBBBE58AA1E7AEA1E79086E4BD93E7B3BBEFBC8CE99B86E4B8ADE5B195E7A4BAE4BBBBE58AA1E8BF90E8A18CE78AB6E68081E38081E88097E697B6E7AD89E4BFA1E681AFEFBC8CE694AFE68C81E6A380E7B4A2E7AEA1E79086EFBC8CE585A8E7A88BE79599E5AD98E689A7E8A18CE8AEB0E5BD95EFBC8CE5AE9EE78EB0E4BBBBE58AA1E58FAFE8BFBDE6BAAFE380823C2F703E3C68333E3C7374726F6E673E33EFB88FE283A320E696B0E5A29EE8B584E6BA90E79B91E68EA7E4B88EE7BB93E69E9CE58FAFE8A786E58C96E883BDE58A9B3C2F7374726F6E673E3C2F68333E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE58685E7BDAEE8B7A8E5B9B3E58FB0E7A1ACE4BBB6E8B584E6BA90E79B91E68EA7E68EA2E99288EFBC8CE694AFE68C81E79B91E6B58B435055E38081E5B3B0E580BCE58685E5AD98E38081E689A7E8A18CE697B6E995BFE7AD89E6A0B8E5BF83E68C87E6A087EFBC8CE7B2BEE58786E8AF84E4BCB0E6A8A1E59E8BE8BF90E8A18CE680A7E883BDE380823C2F703E3C703E3C7370616E207374796C653D22636F6C6F723A207267622835312C2035312C203531293B223EE2978F203C2F7370616E3EE58D87E7BAA7E6A8A1E59E8BE8AEA1E7AE97E7BB93E69E9CE5B195E7A4BAE5BDA2E5BC8FEFBC8CE98787E794A8E58E9FE5A78BE695B0E68DAE2BE58FAFE8A786E58C96E58F8CE6A08FE59188E78EB0EFBC8CE694AFE68C81E59BBEE78987E38081E68A98E7BABFE59BBEE7AD89E58FAFE8A786E58C96E7BB84E4BBB6E887AAE5AE9AE4B989E9858DE7BDAEE38081E7BC96E8BE91E4B88EE7AEA1E79086EFBC8CE4BC98E58C96E695B0E68DAEE69FA5E79C8BE4BD93E9AA8CE380823C2F703E3C68333E3C7374726F6E673E34EFB88FE283A320E585A8E7AB99E6A087E58786E58C96E4BC98E58C96E4B88EE58A9FE883BDE8BFADE4BBA33C2F7374726F6E673E3C2F68333E3C703EE585A8E99DA2E5AFB9E9BD907144617461E38081714B6E6F77E4BAA7E59381E4BD93E7B3BBE8A784E88C83EFBC8CE5AE8CE68890E585A8E7AB995549E4BAA4E4BA92E6A087E58786E58C96E4BC98E58C96E38082E7BB9FE4B880E585A8E5B180E68C89E992AEE59BBEE6A087E38081E5BCB9E7AA97E6A0B7E5BC8FE38081E69687E5AD97E591BDE5908DE38081E9A1B5E99DA2E8BEB9E8B79DE7AD89E7BB86E88A82EFBC8CE8BFADE4BBA3E4BC98E58C96E9A696E9A1B5E38081E6A8A1E59E8BE79BB8E585B3E6A8A1E59D97E38081E585A8E983A8E7B3BBE7BB9FE7AEA1E79086E6A8A1E59D97EFBC8CE8A1A5E9BD90E9A1B5E99DA2E8AFA6E68385E38081E68E92E5BA8FE38081E69BB4E5A49AE6938DE4BD9CE7AD89E9809AE794A8E58A9FE883BDEFBC8CE5B9B3E58FB0E695B4E4BD93E7BB9FE4B880E680A7E5A4A7E5B985E68F90E58D87E380823C2F703E3C68333E3C7374726F6E673E35EFB88FE283A320E7B3BBE7BB9FE997AEE9A298E99B86E4B8ADE4BFAEE5A48DE4B88EE5BA95E5B182E4BC98E58C963C2F7374726F6E673E3C2F68333E3C703EE99B86E4B8ADE4BFAEE5A48DE5B9B3E58FB0E59084E7B1BBE5898DE7ABAFE6A0B7E5BC8FE38081E4BAA4E4BA92E68AA5E99499E997AEE9A298EFBC8CE4BC98E58C96E585ACE5918AE38081E682ACE6B5AEE7AA97E38081E4B8AAE4BABAE4B8ADE5BF83E7AD89E7BB86E88A82E4BD93E9AA8CE38082E6B885E79086E7B3BBE7BB9FE8848FE695B0E68DAEEFBC8CE8A784E695B4E8B7AFE794B1E38081E68EA5E58FA3E38081E99D99E68081E8B584E6BA90E7AD89E5BA95E5B182E9858DE7BDAEEFBC8CE4BFAEE5A48DE4B88AE4BCA0E695B0E68DAEE7BC96E7A081E38081E9A1B5E99DA2E6BB9AE58AA8E38081E5BCB9E7AA97E99499E4B9B1E7AD89E997AEE9A298EFBC8CE585A8E696B9E4BD8DE68F90E58D87E7B3BBE7BB9FE8BF90E8A18CE7A8B3E5AE9AE680A7E380823C2F703E3C68323E3C7374726F6E673EF09F938C20E78988E69CACE680BBE7BB933C2F7374726F6E673E3C2F68323E3C703E714D6F64656C20E5BC80E6BA90E789882076312E342E3020E8A1A5E9BD90E4BA86E6A8A1E59E8BE5AFB9E5A496E69C8DE58AA1E38081E585A8E993BEE8B7AFE8AEA1E7AE97E38081E680A7E883BDE79B91E68EA7E38081E695B0E68DAEE58FAFE8A786E58C96E6A0B8E5BF83E883BDE58A9BEFBC8CE69E84E5BBBAE8B5B7E58FAFE8B083E5BAA6E38081E58FAFE689A7E8A18CE38081E58FAFE8BFBDE6BAAFE38081E58FAFE8A782E6B58BE79A84E7AE97E6B395E8BF90E8A18CE997ADE78EAFEFBC8CE8AEA9E7AE97E6B395E6A8A1E59E8BE79C9FE6ADA3E890BDE59CB0E58FAFE794A8E38082E5908CE697B6E5AE8CE68890E585A8E7AB99E6A087E58786E58C96E7BB9FE4B880E4B88EE997AEE9A298E695B4E694B9EFBC8CE5AE9EE78EB0E4BAA7E59381E4BD93E9AA8CE38081E58A9FE883BDE5AE8CE695B4E680A7E38081E7B3BBE7BB9FE7A8B3E5AE9AE680A7E585A8E696B9E4BD8DE58D87E7BAA7E380823C2F703E, '0', '超级管理员', '2026-08-07 18:32:35', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (20, 'qModel v1.4.1 正式发布', '2', NULL, '0', '超级管理员', '2026-11-20 16:28:02', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (21, 'qModel v1.4.2 正式发布', '2', NULL, '0', '超级管理员', '2026-11-20 16:28:08', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (22, 'qModel v1.4.3 正式发布', '2', NULL, '0', '超级管理员', '2026-11-20 16:28:13', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (23, 'qModel v1.4.4 正式发布', '2', 0x3C703E23266E6273703BF09F9A80714D6F64656C266E6273703BE7AE97E6B395E6A8A1E59E8BE5B9B3E58FB0266E6273703BE5BC80E6BA90E78988266E6273703B76312E342E34266E6273703BE69BB4E696B0E697A5E5BF973C2F703E3C703E3C62723E3C2F703E3C703E2323266E6273703BE78988E69CACE6A682E8BFB03C2F703E3C703E3C62723E3C2F703E3C703EE69CACE6ACA1E78988E69CACE9878DE782B9E58D87E7BAA7E3808CE58F82E695B0E9BB98E8AEA4E580BCE3808DE4B88EE3808CE7BB93E69E9CE58FAFE8A786E58C96E3808DE883BDE58A9BEFBC8CE59BB4E7BB95E6A8A1E59E8BE58F82E695B0E5AE9AE4B989E38081E6A8A1E59E8BE6B58BE8AF95E38081E59CA8E7BABFE8B083E8AF95E58F8AE6A8A1E59E8BE8AEA1E7AE97E4BBBBE58AA1E7AD89E59CBAE699AFE8BF9BE8A18CE58A9FE883BDE8A1A5E58585E380823C2F703E3C703E3C62723E3C2F703E3C703EE58F82E695B0E5AE9AE4B989E78EAFE88A82E694AFE68C81E79BB4E68EA5E8AEBEE7BDAEE9BB98E8AEA4E580BCEFBC8CE5B9B6E59CA8E6A8A1E59E8BE6B58BE8AF95E38081E59CA8E7BABFE8B083E8AF95E38081E5889BE5BBBAE8AEA1E7AE97E4BBBBE58AA1E4B889E5A484E887AAE58AA8E5B8A6E587BAEFBC8CE5878FE5B091E58F82E695B0E9878DE5A48DE5BD95E585A5E4B88EE4BABAE5B7A5E6A0B8E5AFB9EFBC9BE7BB93E69E9CE58FAFE8A786E58C96E696B0E5A29EE5AFB9E8B1A1E695B0E7BB84E38081E994AEE580BCE695B0E7BB84E4B8A4E7B1BBE695B0E68DAEE7BB93E69E84EFBC8CE5B9B6E8A1A5E58585E69FB1E5BDA2E59BBEE4B88EE9A5BCE59BBEEFBC8CE8AEA9E8AEA1E7AE97E7BB93E69E9CE4BBA5E69BB4E8B4B4E59088E4B89AE58AA1E8AFADE4B989E79A84E696B9E5BC8FE59188E78EB0E380823C2F703E3C703E3C62723E3C2F703E3C703EE5908CE697B6E4BFAEE5A48DE8AEA1E7AE97E4BBBBE58AA1E585A5E58F82E993BEE8B7AFE997AEE9A298EFBC8CE4BDBFE585B6E4BCA0E58F82E8A18CE4B8BAE4B88EE59CA8E7BABFE8B083E8AF95E4BF9DE68C81E4B880E887B4EFBC8CE8BF9BE4B880E6ADA5E68F90E58D87E6A8A1E59E8BE4BB8EE58F82E695B0E9858DE7BDAEE38081E8B083E8AF95E9AA8CE8AF81E588B0E4BBBBE58AA1E689A7E8A18CE79A84E695B4E4BD93E4BDBFE794A8E69588E78E87E380823C2F703E3C703E3C62723E3C2F703E3C703E2323266E6273703BE4B8BBE8A681E69BB4E696B0E58685E5AEB93C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B312E266E6273703BE58F82E695B0E5AE9AE4B989E694AFE68C81E8AEBEE7BDAEE9BB98E8AEA4E580BC3C2F703E3C703E3C62723E3C2F703E3C703EE59CA8E6A8A1E59E8BE58F82E695B0E5AE9AE4B989E78EAFE88A82E79BB4E68EA5E4B8BAE58F82E695B0E8AEBEE7BDAEE9BB98E8AEA4E580BCEFBC8CE4BF9DE5AD98E5908EE58699E585A5E58F82E695B0E5AE9AE4B989E69CACE8BAABEFBC8CE99A8FE6A8A1E59E8BE9858DE7BDAEE4B88EE78988E69CACE4B880E5908CE79599E5AD98EFBC8CE4B88DE4BE9DE8B596E4B8B4E697B6E695B0E68DAEE380823C2F703E3C703E3C62723E3C2F703E3C703E2D266E6273703BE694AFE68C81266E6273703B415049266E6273703BE4B88E266E6273703B507974686F6E266E6273703BE4B8A4E7A78DE68EA5E585A5E7B1BBE59E8BE79A84E6A8A1E59E8BE4BDBFE794A8E8AFA5E883BDE58A9BEFBC9B3C2F703E3C703E2D266E6273703BE9BB98E8AEA4E580BCE59CA8E58F82E695B0E7BB93E69E84E9A284E8A788E4B8ADE5B0B1E59CB0E7BC96E8BE91EFBC8CE4BFAEE694B9E5908EE58DB3E697B6E59B9EE58699E58F82E695B0E5AE9AE4B989EFBC8CE697A0E99C80E6898BE5B7A5E7BC96E58699266E6273703B4A534F4E266E6273703B536368656D61EFBC9B3C2F703E3C703E2D266E6273703BE68C89E58F82E695B0E7B1BBE59E8BE68F90E4BE9BE5AFB9E5BA94E79A84E5BD95E585A5E696B9E5BC8FEFBC8CE981BFE5858DE79BB4E68EA5E99DA2E5AFB9266E6273703B4A534F4E266E6273703BE69687E69CACE380823C2F703E3C703E3C62723E3C2F703E3C703E7C266E6273703BE58F82E695B0E7B1BBE59E8B266E6273703B7C266E6273703BE9BB98E8AEA4E580BCE5BD95E585A5E696B9E5BC8F266E6273703B7C3C2F703E3C703E7C266E6273703B2D2D2D266E6273703B7C266E6273703B2D2D2D266E6273703B7C3C2F703E3C703E7C266E6273703BE695B0E5AD97266E6273703B7C266E6273703BE695B0E580BCE8BE93E585A5EFBC8CE695B4E695B0E4B88DE4BF9DE79599E5B08FE695B0E4BD8D266E6273703B7C3C2F703E3C703E7C266E6273703BE5B883E5B094266E6273703B7C266E6273703BE79C9F266E6273703B2F266E6273703BE58187266E6273703BE4B88BE68B89E98089E68BA9266E6273703B7C3C2F703E3C703E7C266E6273703BE69687E69CAC266E6273703B7C266E6273703BE699AEE9809AE69687E69CACE8BE93E585A5266E6273703B7C3C2F703E3C703E7C266E6273703BE695B0E7BB84266E6273703B7C266E6273703B4A534F4E266E6273703BE695B0E7BB84E7BC96E8BE91EFBC8CE5A4B1E9858DE697B6E68F90E7A4BAE5B9B6E8A681E6B182E9878DE5A1AB266E6273703B7C3C2F703E3C703E7C266E6273703BE5AFB9E8B1A1266E6273703B7C266E6273703B4A534F4E266E6273703BE5AFB9E8B1A1E7BC96E8BE91EFBC8CE5A4B1E9858DE697B6E68F90E7A4BAE5B9B6E8A681E6B182E9878DE5A1AB266E6273703B7C3C2F703E3C703E3C62723E3C2F703E3C703EE6ADA4E5898DE58F82E695B0E5AE9AE4B989E58FAAE69C89E5908DE7A7B0E38081E7B1BBE59E8BE4B88EE8AFB4E6988EEFBC8CE6AF8FE6ACA1E6B58BE8AF95E38081E8B083E8AF95E68896E5889BE5BBBAE4BBBBE58AA1E983BDE99C80E8A681E68C89E8AFB4E6988EE9878DE696B0E5A1ABE58699E380823C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B322E266E6273703BE58F82E695B0E9BB98E8AEA4E580BCE59CA8E6A8A1E59E8BE6B58BE8AF95E38081E59CA8E7BABFE8B083E8AF95E38081E8AEA1E7AE97E4BBBBE58AA1E4B8ADE887AAE58AA8E5B8A6E587BA3C2F703E3C703E3C62723E3C2F703E3C703EE6A8A1E59E8BE6B58BE8AF95E38081E59CA8E7BABFE8B083E8AF95E38081E5889BE5BBBAE8AEA1E7AE97E4BBBBE58AA1E4B889E4B8AAE585A5E58FA3E59CA8E58AA0E8BDBDE58F82E695B0E697B6E887AAE58AA8E5A1ABE585A5E9BB98E8AEA4E580BCEFBC8CE5878FE5B091E9878DE5A48DE5A1ABE58699E4B88EE5A48DE588B6E7B298E8B4B4E380823C2F703E3C703E3C62723E3C2F703E3C703E2D266E6273703BE9BB98E8AEA4E580BCE4B88DE7AD89E4BA8EE59BBAE5AE9AE580BCEFBC8CE887AAE58AA8E5B8A6E587BAE5908EE4BB8DE58FAFE4BFAEE694B9EFBC9B3C2F703E3C703E2D266E6273703BE69CAAE8AEBEE7BDAEE9BB98E8AEA4E580BCE79A84E58F82E695B0E4BF9DE68C81E4B8BAE7A9BAEFBC8CE4B88DE4BC9AE4BAA7E7949FE7A9BAE4B8B2E68896E58DA0E4BD8DE695B0E68DAEEFBC9B3C2F703E3C703E2D266E6273703BE58F96E6B688E695B0E68DAE266E6273703B415049266E6273703BE7BB91E5AE9AE5908EE58F82E695B0E59B9EE588B0E9BB98E8AEA4E580BCEFBC8CE4B88DE5868DE8A2ABE6B885E7A9BAEFBC8CE981BFE5858DE8AFAFE6938DE4BD9CE4B8A2E5A4B1E5B7B2E5A1ABE58685E5AEB9E380823C2F703E3C703E3C62723E3C2F703E3C703EE59CA8E7BABFE8B083E8AF95E4B8ADE8B083E695B4E5A5BDE79A84E58F82E695B0E58FAFE79BB4E68EA5E5B8A6E585A5E8AEA1E7AE97E4BBBBE58AA1EFBC8CE8B791E9809AE4B880E6ACA1E58DB3E58FAFE5A48DE794A8E380823C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B332E266E6273703BE7BB93E69E9CE58FAFE8A786E58C96E689A9E5B195E695B0E68DAEE7BB93E69E84E4B88EE59BBEE8A1A8E7B1BBE59E8B3C2F703E3C703E3C62723E3C2F703E3C703EE8AEA1E7AE97E8AFA6E68385E58FAFE8A786E58C96E696B0E5A29EE4B8A4E7B1BBE695B0E68DAEE7BB93E69E84E4B88EE4B8A4E7A78DE59BBEE8A1A8E7B1BBE59E8BEFBC8CE8A686E79B96E69BB4E5A49AE7BB93E69E9CE7BB84E7BB87E696B9E5BC8FE380823C2F703E3C703E3C62723E3C2F703E3C703E7C266E6273703BE695B0E68DAEE7BB93E69E84266E6273703B7C266E6273703BE8AFB4E6988E266E6273703B7C3C2F703E3C703E7C266E6273703B2D2D2D266E6273703B7C266E6273703B2D2D2D266E6273703B7C3C2F703E3C703E7C266E6273703BE5B9B6E8A18CE695B0E7BB84266E6273703B7C266E6273703BE5A49AE4B8AAE695B0E7BB84E68C89E7B4A2E5BC95E4B880E4B880E5AFB9E5BA94EFBC8CE58E86E58FB2E9858DE7BDAEE6B2BFE794A8E6ADA4E7BB93E69E84266E6273703B7C3C2F703E3C703E7C266E6273703BE5AFB9E8B1A1E695B0E7BB84266E6273703B7C266E6273703BE4B880E8A18CE4B880E69DA1E8AEB0E5BD95EFBC8CE5AD97E6AEB5E5908DE58DB3E58897E5908D266E6273703B7C3C2F703E3C703E7C266E6273703BE994AEE580BCE695B0E7BB84266E6273703B7C266E6273703BE4B880E4B8AAE5AFB9E8B1A1E58685E689BFE8BDBDE5A49AE7BB84E5BA8FE58897EFBC8CE98082E59088E4B880E6ACA1E8BF94E59B9EE5A49AE69DA1E69BB2E7BABF266E6273703B7C3C2F703E3C703E3C62723E3C2F703E3C703E7C266E6273703BE59BBEE8A1A8E7B1BBE59E8B266E6273703B7C266E6273703BE98082E794A8E59CBAE699AF266E6273703B7C3C2F703E3C703E7C266E6273703B2D2D2D266E6273703B7C266E6273703B2D2D2D266E6273703B7C3C2F703E3C703E7C266E6273703BE68A98E7BABFE59BBE266E6273703B7C266E6273703BE8B68BE58ABFE5B195E7A4BA266E6273703B7C3C2F703E3C703E7C266E6273703BE69FB1E5BDA2E59BBE266E6273703B7C266E6273703BE695B0E580BCE5AFB9E6AF94266E6273703B7C3C2F703E3C703E7C266E6273703BE9A5BCE59BBE266E6273703B7C266E6273703BE58DA0E6AF94E69E84E68890266E6273703B7C3C2F703E3C703E3C62723E3C2F703E3C703E2D266E6273703BE9858DE7BDAEE696B9E5BC8FE4BB8DE4B8BAE4B889E6ADA5EFBC9AE98089E68BA9E7BB84E4BBB6E7B1BBE59E8BE38081E98089E68BA9E695B0E68DAEE5BDA2E78AB6E38081E7BB91E5AE9A266E6273703B58266E6273703B2F266E6273703B59266E6273703BE5AD97E6AEB5EFBC8CE59BBEE4BE8BE5908DE7A7B0E694AFE68C81E887AAE5AE9AE4B989EFBC9B3C2F703E3C703E2D266E6273703BE7A9BAE580BCE68C89E696ADE782B9E7BB98E588B6E38081E4B88DE5868DE8A1A5266E6273703B30EFBC8CE7BCBAE6B58BE695B0E68DAEE4B88EE79C9FE5AE9EE580BC266E6273703B30266E6273703BE58FAFE4BBA5E58CBAE58886EFBC9B3C2F703E3C703E2D266E6273703BE58E86E58FB2E9858DE7BDAEE68C89E5B9B6E8A18CE695B0E7BB84E8A7A3E69E90EFBC8CE697A0E99C80E8BF81E7A7BBEFBC8CE5AD98E9878FE59BBEE8A1A8E4B88DE58F97E5BDB1E5938DE380823C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B342E266E6273703BE8AEA1E7AE97E4BBBBE58AA1E585A5E58F82E4B88EE59CA8E7BABFE8B083E8AF95E8A18CE4B8BAE5AFB9E9BD903C2F703E3C703E3C62723E3C2F703E3C703EE4BFAEE5A48DE8AEA1E7AE97E4BBBBE58AA1E585A5E58F82E59CA8E4BF9DE5AD98E4B88EE689A7E8A18CE78EAFE88A82E79A84E997AEE9A298EFBC8CE5B9B6E4BDBFE4BCA0E58F82E8A18CE4B8BAE4B88EE59CA8E7BABFE8B083E8AF95E4BF9DE68C81E4B880E887B4E380823C2F703E3C703E3C62723E3C2F703E3C703E2D266E6273703BE585A5E58F82E4BF9DE5AD98E697B6E7BB9FE4B880E8A1A5E9BD90E58F82E695B0E7BC96E7A081EFBC8CE981BFE5858DE59BA0E7BC96E7A081E7BCBAE5A4B1E5AFBCE887B4E695B4E689B9E58F82E695B0E8A2ABE4B8A2E5BC83EFBC9B3C2F703E3C703E2D266E6273703BE689A7E8A18CE4BEA7E585BCE5AEB9E5A49AE7A78DE5AD97E6AEB5E5908DE58699E6B395EFBC8CE5B9B6E5AFB9E58F82E695B0E580BCE5819AE7A9BAE6A0BCE6B885E79086EFBC9B3C2F703E3C703E2D266E6273703BE69CAAE5A1ABE58699E79A84E58F82E695B0E4B88DE5868DE8BF9BE585A5E8AFB7E6B182E4BD93EFBC8CE981BFE5858DE7A9BAE580BCE5B9B2E689B0E6A8A1E59E8BE8AEA1E7AE97EFBC9B3C2F703E3C703E2D266E6273703BE695B0E68DAE266E6273703B415049266E6273703BE8B5B0E697A0E58F82E8B083E794A8EFBC8CE4B88DE5868DE5B086E4BBBBE58AA1E585A5E58F82E9808FE4BCA0E7BB99E695B0E68DAEE68EA5E58FA3EFBC9B3C2F703E3C703E2D266E6273703BE695B0E68DAE266E6273703B415049266E6273703BE5938DE5BA94E98092E5BD92E68981E5B9B3E58C96EFBC8CE5B8A6E58C85E8A385E5B182E79A84E8BF94E59B9EE7BB93E69E9CE5908CE6A0B7E58FAFE4BBA5E58CB9E9858DE588B0E585A5E58F82EFBC9B3C2F703E3C703E2D266E6273703BE5908CE4B880E6A8A1E59E8BE5AD98E59CA8E5A49AE69DA1E9858DE7BDAEE697B6E58F96E7ACACE4B880E69DA1EFBC8CE981BFE5858DE9858DE7BDAEE9878DE5A48DE5AFBCE887B4E8A18CE4B8BAE4B88DE7A1AEE5AE9AE380823C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B352E266E6273703BE7A8B3E5AE9AE680A7E4B88EE4BDBFE794A8E4BD93E9AA8CE4BC98E58C963C2F703E3C703E3C62723E3C2F703E3C703EE99288E5AFB9E689A7E8A18CE7A8B3E5AE9AE680A7E4B88EE7958CE99DA2E7BB86E88A82E5AE8CE68890E4B880E689B9E4BC98E58C96EFBC8CE5878FE5B091E697A5E5B8B8E4BDBFE794A8E4B8ADE79A84E5B9B2E689B0E380823C2F703E3C703E3C62723E3C2F703E3C703E2D266E6273703BE8AEA1E7AE97E4BBBBE58AA1E6B688E8B4B9E7BABFE7A88BE694AFE68C81E4BC98E99B85E585B3E997ADEFBC8CE981BFE5858DE585B3E997ADE8BF87E7A88BE4B8ADE4BBBBE58AA1E8A2ABE4B8ADE696ADEFBC9B3C2F703E3C703E2D266E6273703BE8BF9EE68EA5E5B7A5E58E82E99480E6AF81E68F90E7A4BAE58FAAE8BE93E587BAE4B880E6ACA1EFBC8CE981BFE5858DE697A5E5BF97E9878DE5A48DE588B7E5B18FEFBC9B3C2F703E3C703E2D266E6273703BE58897E8A1A8E7BC96E58FB7E58897E694B9E4B8BAE5898DE7ABAFE5BA8FE58FB7EFBC8CE7BFBBE9A1B5E5908EE4BF9DE68C81E8BF9EE7BBADEFBC9B3C2F703E3C703E2D266E6273703BE58F82E695B0E580BCE8BE93E585A5E6A186E4B88EE5B883E5B094E4B88BE68B89E79A84E5AFB9E9BD90E696B9E5BC8FE7BB9FE4B880EFBC9B3C2F703E3C703E2D266E6273703BE6A8A1E59E8BE4B8ADE5BF83E58886E7B1BBE6A091E58EBBE68E89E69687E5AD97E4B88AE79A84E682ACE6B5AEE6B5AEE5B182EFBC9B3C2F703E3C703E2D266E6273703BE58F82E695B0E5AE9AE4B989E9A1B5E4BFAEE6ADA3E6A0A1E9AA8CE5A4B1E8B4A5E79A84E68F90E7A4BAE69687E6A188EFBC8CE4B88DE5868DE5B086E585B6E4BB96E6ADA5E9AAA4E79A84E6A0A1E9AA8CE5A4B1E8B4A5E8AFAFE68AA5E4B8BAE6A8A1E59E8BE58C85E997AEE9A298EFBC9B3C2F703E3C703E2D266E6273703BE6A8A1E59E8BE6B58BE8AF95E4B88EE59CA8E7BABFE8B083E8AF95E5AFB9E585A5E58F82266E6273703B536368656D61266E6273703BE4B8ADE79A84E58E86E58FB2E99D9EE6A087E58786E7B1BBE59E8BE58699E6B395E5819AE585BCE5AEB9E5A484E79086EFBC8CE4B88DE5868DE59BA0E7B1BBE59E8BE5A3B0E6988EE4B88DE8A784E88C83E79BB4E68EA5E4B8ADE696ADE8B083E8AF95E380823C2F703E3C703E3C62723E3C2F703E3C703E2323266E6273703BE78988E69CACE680BBE7BB933C2F703E3C703E3C62723E3C2F703E3C703E714D6F64656C266E6273703BE5BC80E6BA90E78988266E6273703B76312E342E34266E6273703BE9878DE782B9E5AE8CE59684E6A8A1E59E8BE58F82E695B0E5AE9AE4B989E4B88EE7BB93E69E9CE5B195E7A4BAE883BDE58A9BE380823C2F703E3C703E3C62723E3C2F703E3C703E3C62723E3C2F703E3C703EE69CACE6ACA1E4B8BAE5B08FE6ADA5E8BFADE4BBA3EFBC8CE697A0E69EB6E69E84E8B083E695B4EFBC8CE4BC98E58C96E59D87E69DA5E887AAE697A5E5B8B8E4BDBFE794A8E4B8ADE79A84E585B7E4BD93E997AEE9A298E38082E5908EE7BBADE5BBB6E7BBADE3808CE5BC80E58F91266E6273703BE28692266E6273703BE983A8E7BDB2266E6273703BE28692266E6273703BE8B083E794A8266E6273703BE28692266E6273703BE79086E8A7A3E3808DE79A84E696B9E59091E68C81E7BBADE68993E7A3A8E380823C2F703E3C703E3C62723E3C2F703E, '0', '超级管理员', '2026-11-20 16:28:54', NULL, NULL, NULL);
INSERT INTO `system_notice` VALUES (24, 'qModel v1.4.5 正式发布', '2', 0x3C703E23266E6273703BF09F9A80714D6F64656C266E6273703BE7AE97E6B395E6A8A1E59E8BE5B9B3E58FB0266E6273703BE5BC80E6BA90E78988266E6273703B76312E342E35266E6273703BE69BB4E696B0E697A5E5BF973C2F703E3C703E3C62723E3C2F703E3C703E2323266E6273703BE78988E69CACE6A682E8BFB03C2F703E3C703E3C62723E3C2F703E3C703EE69CACE6ACA1E78988E69CACE4B8BAE695B0E68DAE266E6273703B415049266E6273703BE5AD97E6AEB5E698A0E5B084E883BDE58A9BE69BB4E696B0E78988E69CACEFBC8CE59BB4E7BB9522E6A8A1E59E8BE585A5E58F82E79BB4E68EA5E58F96E887AAE68EA5E58FA3E8BF94E59B9EE7BB93E69E9C22E79A84E4B89AE58AA1E59CBAE699AFEFBC8CE696B0E5A29EE5AD97E6AEB5E698A0E5B084E4B88EE698A0E5B084E6A8A1E69DBFE5A48DE794A8E883BDE58A9BEFBC8CE68993E9809AE59CA8E7BABFE8B083E8AF95E4B88EE8AEA1E7AE97E4BBBBE58AA1E79A84E7BB91E5AE9AE7BBA7E689BFE993BEE8B7AFEFBC8CE5B9B6E7BB9FE4B880E8AFB7E6B182E696B9E5BC8FE5AD97E585B8E5B195E7A4BAE38081E4BFAEE5A48DE689A7E8A18CE4BEA7E8AFB7E6B182E696B9E6B395E8BDACE68DA2E997AEE9A298EFBC8CE8AEA9E794A8E688B7E883BDE5A49FE4BEBFE68DB7E59CB0E5B086E695B0E68DAE266E6273703B415049266E6273703BE79A84E8BF94E59B9EE7BB93E69E9CE68EA5E585A5E6A8A1E59E8BE585A5E58F82E8BF9BE8A18CE8B083E8AF95E5928CE8AEA1E7AE97E380823C2F703E3C703E3C62723E3C2F703E3C703E2323266E6273703BE4B8BBE8A681E69BB4E696B0E58685E5AEB93C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B312E266E6273703BE696B0E5A29EE695B0E68DAE266E6273703B415049266E6273703BE5AD97E6AEB5E698A0E5B084E883BDE58A9B3C2F703E3C703E3C62723E3C2F703E3C703EE4B8A4E6ADA5E5BC8FE68EA5E585A5E5BCB9E7AA97EFBC9AE58588E6909CE7B4A2E5B9B6E98089E68BA9E8A681E68EA5E585A5E79A84E695B0E68DAE266E6273703B415049EFBC8CE5868DE5AE8CE68890E6A8A1E59E8BE585A5E58F82E4B88E266E6273703B415049266E6273703BE8BF94E59B9EE5AD97E6AEB5E79A84E585B3E88194EFBC9BE5908DE7A7B0E4B880E887B4E887AAE58AA8E58CB9E9858DEFBC8CE5908DE7A7B0E4B88DE5908CE694AFE68C81E6898BE58AA8E585B3E88194EFBC8CE695B0E7BB84E5AD97E6AEB5E695B4E4BD93E58F96E580BCEFBC8CE694AFE68C81E983A8E58886E698A0E5B084E79BB4E68EA5E7A1AEE5AE9AEFBC8CE69CAAE698A0E5B084E585A5E58F82E4BB8DE794B1E4BABAE5B7A5E5A1ABE58699EFBC9BE7A1AEE5AE9AE5908EE68C89E5AD97E6AEB5E8B7AFE5BE84E4BB8EE5938DE5BA94E98092E5BD92E58F96E580BCE5B9B6E887AAE58AA8E59B9EE5A1ABEFBC8CE59CA8E7BABFE8B083E8AF95E58FAFE79BB4E68EA5E69FA5E79C8BE5B8A6E587BAE7BB93E69E9CE380823C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B322E266E6273703BE698A0E5B084E6A8A1E69DBFE68C89266E6273703B415049266E6273703BE7BBB4E5BAA6E5A48DE794A83C2F703E3C703E3C62723E3C2F703E3C703EE698A0E5B084E68C89E695B0E68DAE266E6273703B415049266E6273703BE7BBB4E5BAA6E6B289E6B780E68890E6A8A1E69DBFE5BA93EFBC8CE5908CE4B880E68EA5E58FA3E9858DE5A5BDE4B880E6ACA1EFBC8CE5A49AE4B8AAE6A8A1E59E8BE585B1E794A8EFBC9BE5868DE6ACA1E98089E68BA9E5908CE4B880266E6273703B415049266E6273703BE887AAE58AA8E59B9EE5A1ABE5B7B2E4BF9DE5AD98E6A8A1E69DBFEFBC8CE4B99FE694AFE68C81E7BBA7E7BBADE4BFAEE694B9EFBC9BE6988EE7BB86E8AEB0E5BD95E5AD97E6AEB5E8B7AFE5BE84E4B88EE58CB9E9858DE696B9E5BC8FEFBC88E887AAE58AA8266E6273703B2F266E6273703BE6898BE58AA8EFBC89E380823C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B332E266E6273703BE8AEA1E7AE97E4BBBBE58AA1E7BBA7E689BFE6A8A1E59E8BE7BB91E5AE9A3C2F703E3C703E3C62723E3C2F703E3C703EE6A8A1E59E8BE7BB91E5AE9AE695B0E68DAE266E6273703B415049266E6273703BE5908EEFBC8CE5889BE5BBBAE8AEA1E7AE97E4BBBBE58AA1E88BA5E69CAAE58FA6E98089266E6273703B415049EFBC8CE887AAE58AA8E794A8E6A8A1E59E8BE79A84E698A0E5B084E6A8A1E69DBFE5A1ABE58585E5B9B6E4BF9DE5AD98E588B0E4BBBBE58AA1EFBC9BE4BBBBE58AA1E68C81E69C89E7A781E69C89E698A0E5B084E589AFE69CACEFBC8CE4BBBBE58AA1E58685E4BFAEE694B9E58FAAE5BDB1E5938DE8AFA5E4BBBBE58AA1EFBC8CE4B88DE694B9E58AA8E6A8A1E59E8BE6A8A1E69DBFEFBC9BE59CA8E7BABFE8B083E8AF95E4B88EE8AEA1E7AE97E4BBBBE58AA1E4B8A4E4B8AAE585A5E58FA3E4BAA4E4BA92E4B880E887B4E380823C2F703E3C703E3C62723E3C2F703E3C703E232323266E6273703B342E266E6273703BE4BFAEE5A48DE4B88EE4BC98E58C963C2F703E3C703E3C62723E3C2F703E3C703EE8AFB7E6B182E696B9E5BC8FE5AD97E585B8266E6273703B6D6F64656C5F6163636573735F6D6F6465266E6273703BE6A087E7ADBEE7BB9FE4B880E4B8BAE5A4A7E58699266E6273703B48545450266E6273703BE696B9E6B395E5908DEFBC88474554266E6273703B2F266E6273703B504F5354266E6273703B2F266E6273703B505554266E6273703B2F266E6273703B44454C455445EFBC89EFBC9BE8AEA1E7AE97E4BBBBE58AA1E689A7E8A18CE4BEA7E68C89E5AD97E585B8E68A8AE8AFB7E6B182E696B9E5BC8FE7BC96E7A081E8BDACE68890E5A4A7E58699E696B9E6B395EFBC8CE4BFAEE5A48DE8BF90E8A18CE697B6E68AA5266E6273703B4E6F266E6273703B656E756D266E6273703B636F6E7374616E74266E6273703B487474704D6574686F642E30266E6273703BE79A84E997AEE9A298EFBC9B415049266E6273703BE5938DE5BA94E68C89E5AD97E6AEB5E8B7AFE5BE84E98092E5BD92E58F96E580BCEFBC8CE5B8A6E58C85E8A385E5B182E4B99FE883BDE58CB9E9858DE588B0E585A5E58F82EFBC8CE689BEE4B88DE588B0E698A0E5B084E697B6E59B9EE98080E697A7E79A84E5908CE5908DE58CB9E9858DE380823C2F703E3C703E3C62723E3C2F703E3C703E2323266E6273703BE78988E69CACE680BBE7BB933C2F703E3C703E3C62723E3C2F703E3C703E714D6F64656C266E6273703BE5BC80E6BA90E78988266E6273703B76312E342E35266E6273703BE9878DE782B9E5AE8CE68890E695B0E68DAE266E6273703B415049266E6273703BE5AD97E6AEB5E698A0E5B084E883BDE58A9BE5BBBAE8AEBEEFBC8CE8A1A5E4B88A22E695B0E68DAEE68EA5E585A5266E6273703BE28692266E6273703BE58F82E695B0E58F96E580BC22E79A84E4B880E78EAFEFBC8CE6B2A1E69C89E69EB6E69E84E8B083E695B4EFBC8CE694B9E79A84E983BDE698AFE5AE9EE99985E4BDBFE794A8E4B8ADE7A2B0E588B0E79A84E585B7E4BD93E997AEE9A298E38082E5908EE7BBADE7BBA7E7BBADE6B2BF22E5BC80E58F91266E6273703BE28692266E6273703BE983A8E7BDB2266E6273703BE28692266E6273703BE8B083E794A8266E6273703BE28692266E6273703BE79086E8A7A322E68993E7A3A8E380823C2F703E3C703E3C62723E3C2F703E, '0', '超级管理员', '2026-12-24 17:10:00', NULL, NULL, NULL);


-- ----------------------------
-- Table structure for system_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `system_oper_log`;
CREATE TABLE `system_oper_log` (
  `oper_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '模块标题',
  `business_type` int(11) NULL DEFAULT NULL COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请求方式',
  `operator_type` int(11) NULL DEFAULT NULL COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '返回参数',
  `status` int(11) NULL DEFAULT NULL COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '错误消息',
  `oper_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint(20) NULL DEFAULT NULL COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '操作日志记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for system_post
-- ----------------------------
DROP TABLE IF EXISTS `system_post`;
CREATE TABLE `system_post` (
  `post_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int(11) NOT NULL COMMENT '显示顺序',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '岗位信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_post
-- ----------------------------
INSERT INTO `system_post` VALUES (1, 'CEO', '董事长', 1, '0', '吴同', '2026-05-12 09:33:22', '', NULL, NULL);
INSERT INTO `system_post` VALUES (2, 'DM', '部门经理', 2, '0', '吴同', '2026-05-12 09:33:23', '', NULL, NULL);
INSERT INTO `system_post` VALUES (3, 'AR', '架构师', 3, '0', '吴同', '2026-05-12 09:33:23', '', NULL, NULL);
INSERT INTO `system_post` VALUES (4, 'SE', '软件工程师', 4, '0', '吴同', '2026-05-12 09:33:24', '', NULL, NULL);
INSERT INTO `system_post` VALUES (5, 'PM', '产品经理', 5, '0', '吴同', '2026-05-12 09:33:24', '', NULL, NULL);
INSERT INTO `system_post` VALUES (6, 'QA', '测试工程师', 6, '0', '吴同', '2026-05-12 09:33:24', '', NULL, NULL);
INSERT INTO `system_post` VALUES (7, 'OP', '运维工程师', 7, '0', '吴同', '2026-05-12 09:33:25', '', NULL, NULL);
INSERT INTO `system_post` VALUES (8, 'CM', '客户经理', 8, '0', '吴同', '2026-05-12 09:33:25', '', NULL, NULL);

-- ----------------------------
-- Table structure for system_role
-- ----------------------------
DROP TABLE IF EXISTS `system_role`;
CREATE TABLE `system_role` (
  `role_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int(11) NOT NULL COMMENT '显示顺序',
  `data_scope` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(4) NULL DEFAULT NULL COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(4) NULL DEFAULT NULL COMMENT '部门树选择项是否关联显示',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '角色信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_role
-- ----------------------------
INSERT INTO `system_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', '吴同', '2024-05-06 06:12:17', NULL, NULL, '超级管理员');
INSERT INTO `system_role` VALUES (2, '普通角色', 'common', 3, '1', 1, 1, '0', '0', '吴同', '2024-05-06 06:12:17', '吴同', '2026-07-17 15:46:03', '普通角色');
INSERT INTO `system_role` VALUES (4, '系统管理员', 'system', 2, '1', 1, 1, '0', '0', '吴同', '2026-07-17 11:21:31', '吴同', '2026-07-17 15:50:01', '系统管理员');

-- ----------------------------
-- Table structure for system_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `system_role_dept`;
CREATE TABLE `system_role_dept` (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `dept_id` bigint(20) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '角色和部门关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_role_dept
-- ----------------------------

-- ----------------------------
-- Table structure for system_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `system_role_menu`;
CREATE TABLE `system_role_menu` (
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_role_menu
-- ----------------------------
INSERT INTO `system_role_menu` VALUES (2, 2);
INSERT INTO `system_role_menu` VALUES (2, 110);
INSERT INTO `system_role_menu` VALUES (2, 1049);
INSERT INTO `system_role_menu` VALUES (2, 1050);
INSERT INTO `system_role_menu` VALUES (2, 1051);
INSERT INTO `system_role_menu` VALUES (2, 1052);
INSERT INTO `system_role_menu` VALUES (2, 1053);
INSERT INTO `system_role_menu` VALUES (2, 1054);
INSERT INTO `system_role_menu` VALUES (2, 2000);
INSERT INTO `system_role_menu` VALUES (2, 2001);
INSERT INTO `system_role_menu` VALUES (2, 2002);
INSERT INTO `system_role_menu` VALUES (2, 2003);
INSERT INTO `system_role_menu` VALUES (2, 2004);
INSERT INTO `system_role_menu` VALUES (2, 2005);
INSERT INTO `system_role_menu` VALUES (2, 2006);
INSERT INTO `system_role_menu` VALUES (2, 2007);
INSERT INTO `system_role_menu` VALUES (2, 2008);
INSERT INTO `system_role_menu` VALUES (2, 2009);
INSERT INTO `system_role_menu` VALUES (2, 2245);
INSERT INTO `system_role_menu` VALUES (2, 2253);
INSERT INTO `system_role_menu` VALUES (2, 2254);
INSERT INTO `system_role_menu` VALUES (2, 2255);
INSERT INTO `system_role_menu` VALUES (2, 2256);
INSERT INTO `system_role_menu` VALUES (2, 2257);
INSERT INTO `system_role_menu` VALUES (2, 2258);
INSERT INTO `system_role_menu` VALUES (2, 2259);
INSERT INTO `system_role_menu` VALUES (2, 2260);
INSERT INTO `system_role_menu` VALUES (2, 2261);
INSERT INTO `system_role_menu` VALUES (2, 2262);
INSERT INTO `system_role_menu` VALUES (2, 2263);
INSERT INTO `system_role_menu` VALUES (2, 2264);
INSERT INTO `system_role_menu` VALUES (2, 2265);
INSERT INTO `system_role_menu` VALUES (2, 2266);
INSERT INTO `system_role_menu` VALUES (2, 2267);
INSERT INTO `system_role_menu` VALUES (2, 2268);
INSERT INTO `system_role_menu` VALUES (2, 2269);
INSERT INTO `system_role_menu` VALUES (2, 2270);
INSERT INTO `system_role_menu` VALUES (2, 2271);
INSERT INTO `system_role_menu` VALUES (2, 2272);
INSERT INTO `system_role_menu` VALUES (2, 2273);
INSERT INTO `system_role_menu` VALUES (2, 2274);
INSERT INTO `system_role_menu` VALUES (2, 2276);
INSERT INTO `system_role_menu` VALUES (2, 2277);
INSERT INTO `system_role_menu` VALUES (2, 2278);
INSERT INTO `system_role_menu` VALUES (2, 2279);
INSERT INTO `system_role_menu` VALUES (2, 2280);
INSERT INTO `system_role_menu` VALUES (2, 2281);
INSERT INTO `system_role_menu` VALUES (2, 2282);
INSERT INTO `system_role_menu` VALUES (2, 2283);
INSERT INTO `system_role_menu` VALUES (2, 2284);
INSERT INTO `system_role_menu` VALUES (2, 2285);
INSERT INTO `system_role_menu` VALUES (2, 2286);
INSERT INTO `system_role_menu` VALUES (2, 2287);
INSERT INTO `system_role_menu` VALUES (2, 2288);
INSERT INTO `system_role_menu` VALUES (2, 2296);
INSERT INTO `system_role_menu` VALUES (2, 2297);
INSERT INTO `system_role_menu` VALUES (2, 2298);
INSERT INTO `system_role_menu` VALUES (2, 2299);
INSERT INTO `system_role_menu` VALUES (2, 2300);
INSERT INTO `system_role_menu` VALUES (2, 2301);
INSERT INTO `system_role_menu` VALUES (2, 2302);
INSERT INTO `system_role_menu` VALUES (2, 2303);
INSERT INTO `system_role_menu` VALUES (2, 2304);
INSERT INTO `system_role_menu` VALUES (2, 2305);
INSERT INTO `system_role_menu` VALUES (2, 2306);
INSERT INTO `system_role_menu` VALUES (2, 2307);
INSERT INTO `system_role_menu` VALUES (2, 2308);
INSERT INTO `system_role_menu` VALUES (2, 2309);
INSERT INTO `system_role_menu` VALUES (2, 2310);
INSERT INTO `system_role_menu` VALUES (2, 2311);
INSERT INTO `system_role_menu` VALUES (2, 2312);
INSERT INTO `system_role_menu` VALUES (2, 2313);
INSERT INTO `system_role_menu` VALUES (2, 2314);
INSERT INTO `system_role_menu` VALUES (2, 2315);
INSERT INTO `system_role_menu` VALUES (2, 2316);
INSERT INTO `system_role_menu` VALUES (2, 2317);
INSERT INTO `system_role_menu` VALUES (2, 2318);
INSERT INTO `system_role_menu` VALUES (2, 2333);
INSERT INTO `system_role_menu` VALUES (2, 2334);
INSERT INTO `system_role_menu` VALUES (2, 2335);
INSERT INTO `system_role_menu` VALUES (2, 2336);
INSERT INTO `system_role_menu` VALUES (2, 2337);
INSERT INTO `system_role_menu` VALUES (4, 1);
INSERT INTO `system_role_menu` VALUES (4, 2);
INSERT INTO `system_role_menu` VALUES (4, 101);
INSERT INTO `system_role_menu` VALUES (4, 102);
INSERT INTO `system_role_menu` VALUES (4, 103);
INSERT INTO `system_role_menu` VALUES (4, 104);
INSERT INTO `system_role_menu` VALUES (4, 105);
INSERT INTO `system_role_menu` VALUES (4, 106);
INSERT INTO `system_role_menu` VALUES (4, 107);
INSERT INTO `system_role_menu` VALUES (4, 108);
INSERT INTO `system_role_menu` VALUES (4, 110);
INSERT INTO `system_role_menu` VALUES (4, 500);
INSERT INTO `system_role_menu` VALUES (4, 501);
INSERT INTO `system_role_menu` VALUES (4, 1007);
INSERT INTO `system_role_menu` VALUES (4, 1012);
INSERT INTO `system_role_menu` VALUES (4, 1016);
INSERT INTO `system_role_menu` VALUES (4, 1020);
INSERT INTO `system_role_menu` VALUES (4, 1025);
INSERT INTO `system_role_menu` VALUES (4, 1030);
INSERT INTO `system_role_menu` VALUES (4, 1035);
INSERT INTO `system_role_menu` VALUES (4, 1039);
INSERT INTO `system_role_menu` VALUES (4, 1042);
INSERT INTO `system_role_menu` VALUES (4, 1049);
INSERT INTO `system_role_menu` VALUES (4, 1050);
INSERT INTO `system_role_menu` VALUES (4, 1051);
INSERT INTO `system_role_menu` VALUES (4, 1052);
INSERT INTO `system_role_menu` VALUES (4, 1053);
INSERT INTO `system_role_menu` VALUES (4, 1054);
INSERT INTO `system_role_menu` VALUES (4, 2000);
INSERT INTO `system_role_menu` VALUES (4, 2001);
INSERT INTO `system_role_menu` VALUES (4, 2002);
INSERT INTO `system_role_menu` VALUES (4, 2003);
INSERT INTO `system_role_menu` VALUES (4, 2004);
INSERT INTO `system_role_menu` VALUES (4, 2005);
INSERT INTO `system_role_menu` VALUES (4, 2006);
INSERT INTO `system_role_menu` VALUES (4, 2007);
INSERT INTO `system_role_menu` VALUES (4, 2008);
INSERT INTO `system_role_menu` VALUES (4, 2009);
INSERT INTO `system_role_menu` VALUES (4, 2026);
INSERT INTO `system_role_menu` VALUES (4, 2027);
INSERT INTO `system_role_menu` VALUES (4, 2028);
INSERT INTO `system_role_menu` VALUES (4, 2029);
INSERT INTO `system_role_menu` VALUES (4, 2030);
INSERT INTO `system_role_menu` VALUES (4, 2031);
INSERT INTO `system_role_menu` VALUES (4, 2068);
INSERT INTO `system_role_menu` VALUES (4, 2069);
INSERT INTO `system_role_menu` VALUES (4, 2245);
INSERT INTO `system_role_menu` VALUES (4, 2253);
INSERT INTO `system_role_menu` VALUES (4, 2254);
INSERT INTO `system_role_menu` VALUES (4, 2255);
INSERT INTO `system_role_menu` VALUES (4, 2256);
INSERT INTO `system_role_menu` VALUES (4, 2257);
INSERT INTO `system_role_menu` VALUES (4, 2258);
INSERT INTO `system_role_menu` VALUES (4, 2259);
INSERT INTO `system_role_menu` VALUES (4, 2260);
INSERT INTO `system_role_menu` VALUES (4, 2261);
INSERT INTO `system_role_menu` VALUES (4, 2262);
INSERT INTO `system_role_menu` VALUES (4, 2263);
INSERT INTO `system_role_menu` VALUES (4, 2264);
INSERT INTO `system_role_menu` VALUES (4, 2265);
INSERT INTO `system_role_menu` VALUES (4, 2266);
INSERT INTO `system_role_menu` VALUES (4, 2267);
INSERT INTO `system_role_menu` VALUES (4, 2268);
INSERT INTO `system_role_menu` VALUES (4, 2269);
INSERT INTO `system_role_menu` VALUES (4, 2270);
INSERT INTO `system_role_menu` VALUES (4, 2271);
INSERT INTO `system_role_menu` VALUES (4, 2272);
INSERT INTO `system_role_menu` VALUES (4, 2273);
INSERT INTO `system_role_menu` VALUES (4, 2274);
INSERT INTO `system_role_menu` VALUES (4, 2276);
INSERT INTO `system_role_menu` VALUES (4, 2277);
INSERT INTO `system_role_menu` VALUES (4, 2278);
INSERT INTO `system_role_menu` VALUES (4, 2279);
INSERT INTO `system_role_menu` VALUES (4, 2280);
INSERT INTO `system_role_menu` VALUES (4, 2281);
INSERT INTO `system_role_menu` VALUES (4, 2282);
INSERT INTO `system_role_menu` VALUES (4, 2283);
INSERT INTO `system_role_menu` VALUES (4, 2284);
INSERT INTO `system_role_menu` VALUES (4, 2285);
INSERT INTO `system_role_menu` VALUES (4, 2286);
INSERT INTO `system_role_menu` VALUES (4, 2287);
INSERT INTO `system_role_menu` VALUES (4, 2288);
INSERT INTO `system_role_menu` VALUES (4, 2296);
INSERT INTO `system_role_menu` VALUES (4, 2297);
INSERT INTO `system_role_menu` VALUES (4, 2298);
INSERT INTO `system_role_menu` VALUES (4, 2299);
INSERT INTO `system_role_menu` VALUES (4, 2300);
INSERT INTO `system_role_menu` VALUES (4, 2301);
INSERT INTO `system_role_menu` VALUES (4, 2302);
INSERT INTO `system_role_menu` VALUES (4, 2303);
INSERT INTO `system_role_menu` VALUES (4, 2304);
INSERT INTO `system_role_menu` VALUES (4, 2305);
INSERT INTO `system_role_menu` VALUES (4, 2306);
INSERT INTO `system_role_menu` VALUES (4, 2307);
INSERT INTO `system_role_menu` VALUES (4, 2308);
INSERT INTO `system_role_menu` VALUES (4, 2309);
INSERT INTO `system_role_menu` VALUES (4, 2350);
INSERT INTO `system_role_menu` VALUES (4, 2444);
INSERT INTO `system_role_menu` VALUES (4, 2445);
INSERT INTO `system_role_menu` VALUES (4, 2446);
INSERT INTO `system_role_menu` VALUES (4, 2447);
INSERT INTO `system_role_menu` VALUES (4, 2448);
INSERT INTO `system_role_menu` VALUES (4, 2449);
INSERT INTO `system_role_menu` VALUES (4, 2317);
INSERT INTO `system_role_menu` VALUES (4, 2318);
INSERT INTO `system_role_menu`  VALUES (4, 2319);
INSERT INTO `system_role_menu`  VALUES (4, 2320);
INSERT INTO `system_role_menu`  VALUES (4, 2321);
INSERT INTO `system_role_menu`  VALUES (4, 2322);
INSERT INTO `system_role_menu`  VALUES (4, 2323);
INSERT INTO `system_role_menu`  VALUES (4, 2324);
INSERT INTO `system_role_menu`  VALUES (4, 2325);
INSERT INTO `system_role_menu`  VALUES (4, 2326);
INSERT INTO `system_role_menu`  VALUES (4, 2327);
INSERT INTO `system_role_menu`  VALUES (4, 2328);
INSERT INTO `system_role_menu`  VALUES (4, 2329);
INSERT INTO `system_role_menu`  VALUES (4, 2330);
INSERT INTO `system_role_menu`  VALUES (4, 2331);
INSERT INTO `system_role_menu`  VALUES (4, 2332);
INSERT INTO `system_role_menu` VALUES (4, 2333);
INSERT INTO `system_role_menu` VALUES (4, 2334);
INSERT INTO `system_role_menu` VALUES (4, 2335);
INSERT INTO `system_role_menu` VALUES (4, 2336);
INSERT INTO `system_role_menu` VALUES (4, 2337);

-- ----------------------------
-- Table structure for system_user
-- ----------------------------
DROP TABLE IF EXISTS `system_user`;
CREATE TABLE `system_user` (
  `user_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint(20) NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户类型（00系统用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号码',
  `sex` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `status` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '帐号状态（0正常 1停用）',
  `del_flag` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '最后登录IP',
  `login_date` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `auth_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '认证平台id',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_user
-- ----------------------------
INSERT INTO `system_user` VALUES (1, 103, 'admin', '超级管理员', '00', NULL, '13812345678', '0', '/profile/avatar/2026/07/21/profilePhoto.png', '$2a$10$rCwuIzApQ0YwaQPD8ivtSeOGvpXpjo2ZVRx8/iSFV0TiyUZmmjTL2', '0', '0', '127.0.0.1', '2026-07-17 16:43:02', '吴同', '2026-07-17 10:47:27', '吴同', '2026-07-17 16:43:02', '超级管理员', NULL);
INSERT INTO `system_user` VALUES (2, 103, 'qModel', '吴同', '00', 'support@qiantong.tech', '19951942682', '1', '/profile/avatar/2026/07/21/profilePhoto.png', '$2a$10$butlDwq0TSIeP/rT9PGx6u571M.2VE.VsTAPoSSMOyQ0jmTc9TEyy', '0', '0', '127.0.0.1', '2026-07-17 16:02:40', '吴同', '2024-05-06 06:12:17', '吴同', '2026-07-17 16:02:40', '管理员', NULL);

-- ----------------------------
-- Table structure for system_user_post
-- ----------------------------
DROP TABLE IF EXISTS `system_user_post`;
CREATE TABLE `system_user_post` (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `post_id` bigint(20) NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_user_post
-- ----------------------------
INSERT INTO `system_user_post` VALUES (1, 1);
INSERT INTO `system_user_post` VALUES (2, 2);

-- ----------------------------
-- Table structure for system_user_role
-- ----------------------------
DROP TABLE IF EXISTS `system_user_role`;
CREATE TABLE `system_user_role` (
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户和角色关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of system_user_role
-- ----------------------------
INSERT INTO `system_user_role` VALUES (1, 1);
INSERT INTO `system_user_role` VALUES (2, 4);

SET FOREIGN_KEY_CHECKS = 1;
