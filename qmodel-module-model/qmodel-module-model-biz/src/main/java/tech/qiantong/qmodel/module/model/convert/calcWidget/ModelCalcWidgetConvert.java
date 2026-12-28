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

package tech.qiantong.qmodel.module.model.convert.calcWidget;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.calcWidget.vo.ModelCalcWidgetPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.calcWidget.vo.ModelCalcWidgetRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.calcWidget.vo.ModelCalcWidgetSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.calcWidget.ModelCalcWidgetDO;

/**
 * 模型计算任务可视化组件配置 Convert
 *
 * @author anivia
 * @date 2026-08-04
 */
@Mapper
public interface ModelCalcWidgetConvert {
    ModelCalcWidgetConvert INSTANCE = Mappers.getMapper(ModelCalcWidgetConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelCalcWidgetPageReqVO 请求参数
     * @return ModelCalcWidgetDO
     */
     ModelCalcWidgetDO convertToDO(ModelCalcWidgetPageReqVO modelCalcWidgetPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelCalcWidgetSaveReqVO 保存请求参数
     * @return ModelCalcWidgetDO
     */
     ModelCalcWidgetDO convertToDO(ModelCalcWidgetSaveReqVO modelCalcWidgetSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelCalcWidgetDO 实体对象
     * @return ModelCalcWidgetRespVO
     */
     ModelCalcWidgetRespVO convertToRespVO(ModelCalcWidgetDO modelCalcWidgetDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelCalcWidgetDOList 实体对象列表
     * @return List<ModelCalcWidgetRespVO>
     */
     List<ModelCalcWidgetRespVO> convertToRespVOList(List<ModelCalcWidgetDO> modelCalcWidgetDOList);
}
