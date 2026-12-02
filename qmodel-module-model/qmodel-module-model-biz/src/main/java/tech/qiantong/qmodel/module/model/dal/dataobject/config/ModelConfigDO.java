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

package tech.qiantong.qmodel.module.model.dal.dataobject.config;

import lombok.*;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import tech.qiantong.qmodel.common.core.domain.BaseEntity;

/**
 * 模型配置详情 DO 对象 model_config
 *
 * @author anivia
 * @date 2026-07-07
 */
@Data
@TableName(value = "model_config")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
// @KeySequence("model_config_seq")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ModelConfigDO extends BaseEntity {
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 企业ID */
    private Long companyId;

    /** 关联模型ID */
    private Long modelId;

    /** 模型版本号 */
    private String modelVersion;

    /** 业务接口地址 */
    private String apiUrl;

    /** 请求方式 */
    private String requestMethod;

    /** 请求内容类型例 */
    private String contentType;

    /** 超时时间单位秒 */
    private Long timeoutSeconds;

    /** 鉴权类型 */
    private String authType;

    /** 鉴权方式（bearer / apiKey） */
    private String authMethod;

    /** 注入位置 */
    private String authInjectPosition;

    /** 鉴权键名例 */
    private String authKeyName;

    /** Token前缀 */
    private String authTokenPrefix;

    /** 固定Token值或APIKey */
    private String authTokenValue;

    /** 获取Token方式 */
    private String authDynamicMethod;

    /** 获取Token的URL地址 */
    private String authDynamicUrl;

    /** 获取Token时的请求头 */
    private String authDynamicHeaders;

    /** 获取Token时的Query参数 */
    private String authDynamicParams;

    /** 获取Token的请求体 */
    private String authDynamicBody;

    /** Token提取路径 */
    private String authExtractPath;

    /** 入参JSONSchema定义 */
    private String inputSchema;

    /** 出参JSONSchema定义 */
    private String outputSchema;

    /** 是否有效 */
    private Boolean validFlag;

    /** 删除标志 */
    @TableLogic
    private Boolean delFlag;


}
