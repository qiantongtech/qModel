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

package tech.qiantong.qmodel.module.model.convert.calc;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.calc.vo.ModelCalcPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.calc.vo.ModelCalcRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.calc.vo.ModelCalcSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.calc.ModelCalcDO;

/**
 * 模型计算任务 Convert
 *
 * @author qModel
 * @date 2026-07-27
 */
@Mapper
public interface ModelCalcConvert {
    ModelCalcConvert INSTANCE = Mappers.getMapper(ModelCalcConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelCalcPageReqVO 请求参数
     * @return ModelCalcDO
     */
     ModelCalcDO convertToDO(ModelCalcPageReqVO modelCalcPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelCalcSaveReqVO 保存请求参数
     * @return ModelCalcDO
     */
     ModelCalcDO convertToDO(ModelCalcSaveReqVO modelCalcSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelCalcDO 实体对象
     * @return ModelCalcRespVO
     */
     ModelCalcRespVO convertToRespVO(ModelCalcDO modelCalcDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelCalcDOList 实体对象列表
     * @return List<ModelCalcRespVO>
     */
     List<ModelCalcRespVO> convertToRespVOList(List<ModelCalcDO> modelCalcDOList);
}
