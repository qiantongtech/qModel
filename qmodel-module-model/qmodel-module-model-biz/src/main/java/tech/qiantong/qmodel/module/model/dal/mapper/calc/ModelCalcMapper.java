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

package tech.qiantong.qmodel.module.model.dal.mapper.calc;

import tech.qiantong.qmodel.module.model.dal.dataobject.calc.ModelCalcDO;
import java.util.Arrays;
import com.github.yulichang.base.MPJBaseMapper;
import tech.qiantong.qmodel.common.core.page.PageResult;
import java.util.HashSet;
import java.util.Set;
import tech.qiantong.qmodel.module.model.controller.admin.calc.vo.ModelCalcPageReqVO;
import tech.qiantong.qmodel.mybatis.core.mapper.BaseMapperX;
import tech.qiantong.qmodel.mybatis.core.query.LambdaQueryWrapperX;

/**
 * 模型计算任务Mapper接口
 *
 * @author qModel
 * @date 2026-07-27
 */
public interface ModelCalcMapper extends BaseMapperX<ModelCalcDO> {

    default PageResult<ModelCalcDO> selectPage(ModelCalcPageReqVO reqVO) {
        // 定义排序的字段（防止 SQL 注入，与数据库字段名称一致）
        Set<String> allowedColumns = new HashSet<>(Arrays.asList("id", "create_time", "update_time"));

        // 构造动态查询条件
        return selectPage(reqVO, new LambdaQueryWrapperX<ModelCalcDO>()
                .eqIfPresent(ModelCalcDO::getCompanyId, reqVO.getCompanyId())
                .eqIfPresent(ModelCalcDO::getCode, reqVO.getCode())
                .likeIfPresent(ModelCalcDO::getName, reqVO.getName())
                .eqIfPresent(ModelCalcDO::getClassifyId, reqVO.getClassifyId())
                .likeIfPresent(ModelCalcDO::getClassifyName, reqVO.getClassifyName())
                .eqIfPresent(ModelCalcDO::getModelId, reqVO.getModelId())
                .likeIfPresent(ModelCalcDO::getModelName, reqVO.getModelName())
                .eqIfPresent(ModelCalcDO::getModelVersion, reqVO.getModelVersion())
                .eqIfPresent(ModelCalcDO::getModelVersionId, reqVO.getModelVersionId())
                .eqIfPresent(ModelCalcDO::getDescription, reqVO.getDescription())
                .eqIfPresent(ModelCalcDO::getInputParams, reqVO.getInputParams())
                .eqIfPresent(ModelCalcDO::getOutputResult, reqVO.getOutputResult())
                .eqIfPresent(ModelCalcDO::getStartTime, reqVO.getStartTime())
                .eqIfPresent(ModelCalcDO::getEndTime, reqVO.getEndTime())
                .eqIfPresent(ModelCalcDO::getDuration, reqVO.getDuration())
                .eqIfPresent(ModelCalcDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ModelCalcDO::getTimeoutSeconds, reqVO.getTimeoutSeconds())
                .eqIfPresent(ModelCalcDO::getRetryCount, reqVO.getRetryCount())
                .eqIfPresent(ModelCalcDO::getMaxRetryCount, reqVO.getMaxRetryCount())
                .eqIfPresent(ModelCalcDO::getPriority, reqVO.getPriority())
                .eqIfPresent(ModelCalcDO::getErrorMessage, reqVO.getErrorMessage())
                .eqIfPresent(ModelCalcDO::getResourceId, reqVO.getResourceId())
                .eqIfPresent(ModelCalcDO::getCalcType, reqVO.getCalcType())
                .eqIfPresent(ModelCalcDO::getCreateTime, reqVO.getCreateTime())
                // 如果 reqVO.getName() 不为空，则添加 name 的精确匹配条件（name = '<name>'）
                // .likeIfPresent(ModelCalcDO::getName, reqVO.getName())
                // 按照 createTime 字段降序排序
                .orderBy(reqVO.getOrderByColumn(), reqVO.getIsAsc(), allowedColumns));
    }
}
