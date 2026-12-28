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

package tech.qiantong.qmodel.module.model.convert.calcExecution;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.calcExecution.vo.ModelCalcExecutionPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.calcExecution.vo.ModelCalcExecutionRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.calcExecution.vo.ModelCalcExecutionSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.calcExecution.ModelCalcExecutionDO;

/**
 * 模型计算执行记录 Convert
 *
 * @author qModel
 * @date 2026-07-28
 */
@Mapper
public interface ModelCalcExecutionConvert {
    ModelCalcExecutionConvert INSTANCE = Mappers.getMapper(ModelCalcExecutionConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelCalcExecutionPageReqVO 请求参数
     * @return ModelCalcExecutionDO
     */
     ModelCalcExecutionDO convertToDO(ModelCalcExecutionPageReqVO modelCalcExecutionPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelCalcExecutionSaveReqVO 保存请求参数
     * @return ModelCalcExecutionDO
     */
     ModelCalcExecutionDO convertToDO(ModelCalcExecutionSaveReqVO modelCalcExecutionSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelCalcExecutionDO 实体对象
     * @return ModelCalcExecutionRespVO
     */
     ModelCalcExecutionRespVO convertToRespVO(ModelCalcExecutionDO modelCalcExecutionDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelCalcExecutionDOList 实体对象列表
     * @return List<ModelCalcExecutionRespVO>
     */
     List<ModelCalcExecutionRespVO> convertToRespVOList(List<ModelCalcExecutionDO> modelCalcExecutionDOList);
}
