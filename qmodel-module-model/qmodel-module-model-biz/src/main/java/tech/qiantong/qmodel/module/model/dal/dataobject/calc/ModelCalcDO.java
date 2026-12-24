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

package tech.qiantong.qmodel.module.model.dal.dataobject.calc;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import tech.qiantong.qmodel.common.core.domain.BaseEntity;

/**
 * 模型计算任务 DO 对象 model_calc
 *
 * @author qModel
 * @date 2026-07-27
 */
@Data
@TableName(value = "model_calc")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
// @KeySequence("model_calc_seq")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ModelCalcDO extends BaseEntity {
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /** ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 租户/公司ID */
    private Long companyId;

    /** 计算编码 */
    private String code;

    /** 任务名称 */
    private String name;

    /** 模型分类ID */
    private Long classifyId;

    /** 模型分类名称 */
    private String classifyName;

    /** 关联模型ID */
    private Long modelId;

    /** 模型名称 */
    private String modelName;

    /** 模型版本号 */
    private String modelVersion;

    /** 模型版本ID */
    private Long modelVersionId;

    /** 描述 */
    private String description;

    /** 输入参数(JSON格式) */
    private String inputParams;

    /** 输出结果(JSON格式) */
    private String outputResult;

    /** 开始时间 */
    private Date startTime;

    /** 结束时间 */
    private Date endTime;

    /** 耗时(毫秒) */
    private Long duration;

    /** 计算状态:0-待执行,1-运行中,2-计算成功,3-计算失败,4-已终止,5-排队中 */
    private Integer status;

    /** 超时时间(秒) */
    private Long timeoutSeconds;

    /** 已重试次数 */
    private Long retryCount;

    /** 最大重试次数 */
    private Long maxRetryCount;

    /** 优先级:1-高,2-中,3-低 */
    private Integer priority;

    /** 错误信息 */
    private String errorMessage;

    /** 文件或接口资源ID */
    private Long resourceId;

    /** 绑定的数据API ID */
    private Long dataApiId;

    /** 引用的数据API映射ID（任务私有副本） */
    private Long apiMapId;

    /** 接入方式: 0-API接口, 1-Python本地 */
    private Integer calcType;

    /** 结果定义(JSON格式)（查询展示字段，非数据库列） */
    @TableField(exist = false)
    private String outputSchema;

    /** 绑定的数据 API 名称（查询展示字段，非数据库列） */
    @TableField(exist = false)
    private String resourceName;

    /** 绑定的数据 API 地址（查询展示字段，非数据库列） */
    @TableField(exist = false)
    private String resourceUrl;

    /** 绑定的数据 API 请求方式（查询展示字段，非数据库列） */
    @TableField(exist = false)
    private String resourceMethod;

    /** 绑定的数据 API 类型（查询展示字段，非数据库列） */
    @TableField(exist = false)
    private String resourceType;

    /** 是否有效 */
    private Boolean validFlag;

    /** 删除标志 */
    @TableLogic
    private Boolean delFlag;


    @Schema(description = "创建者id", example = "")
    private Long creatorId;

    /**
     * 创建者
     */
    @Schema(description = "创建者", example = "")
    private String createBy;

    /**
     * 创建时间
     */
    // 创建时间自动填充
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间", example = "")
    private Date createTime;

    @Schema(description = "更新者id", example = "")
    private Long updatorId;

    /**
     * 更新者
     */
    @Schema(description = "更新者", example = "")
    private String updateBy;

    /**
     * 更新时间
     */
    // 更新时间自动填充
    @Schema(description = "更新时间", example = "")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;


}
