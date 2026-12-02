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

package tech.qiantong.qmodel.module.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 预测方案
 * @author jinwang
 * @date 2024/10/21 10:53
 **/
@Data
@TableName("FORECAST_SCHEME")
public class ForecastScheme {

    /** ID */
    @TableId(value = "ID", type = IdType.AUTO)
    private Integer id;

    /** 方案名称 */
    @TableField(value = "NAME")
    private String name;

    /** 方案类型 */
    @TableField(value = "SCHEME_TYPE")
    private String schemeType;

    /** 编码 */
    @TableField(value = "OBJ_CODE")
    private String objCode;

    /** 开始时间 */
    @TableField(value = "START_TIME")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    /** 结束时间 */
    @TableField(value = "END_TIME")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date endTime;

    /** 预测时间 */
    @TableField(value = "FORECAST_TIME")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date forecastTime;

    /** 预测天数 */
    @TableField(value = "FORECAST_DAY")
    private Integer forecastDay;

    /** 预测状态 */
    @TableField(value = "STATUS")
    private String status;

    /** 模型类型 */
    @TableField(value = "MODEL_TYPE")
    private String modelType;

    /** 设置隐藏层 */
    @TableField(value = "MODEL_HIDDEN_LAYERS")
    private String modelHiddenLayers;

    /** 设置学习率 */
    @TableField(value = "MODEL_LEARNING_RATE")
    private Double modelLearningRate;

    /** 设置动量项 */
    @TableField(value = "MODEL_MOMENTUM")
    private Double modelMomentum;

    /** 设置训练迭代次数 */
    @TableField(value = "MODEL_TRAINIMG_TIME")
    private Integer modelTrainimgTime;

    /** 预测结果 */
    @TableField(value = "OUTPUT_CONTENT")
    private String outputContent;

    /** 删除标志（0 代表存在 2 代表删除） */
    @TableField(value = "DEL_FLAG")
    private String delFlag;

    /** 创建人 */
    @TableField(value = "CREATE_BY")
    private String createBy;

    /** 创建时间 */
    @TableField(value = "CREATE_TIME")
    private Date createTime;

    /** 更新人 */
    @TableField(value = "UPDATE_BY")
    private String updateBy;

    /** 更新时间 */
    @TableField(value = "UPDATE_TIME")
    private Date updateTime;
}
