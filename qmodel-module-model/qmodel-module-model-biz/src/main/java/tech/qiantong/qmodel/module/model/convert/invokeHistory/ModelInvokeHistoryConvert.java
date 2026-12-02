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

package tech.qiantong.qmodel.module.model.convert.invokeHistory;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.invokeHistory.vo.ModelInvokeHistoryPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.invokeHistory.vo.ModelInvokeHistoryRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.invokeHistory.vo.ModelInvokeHistorySaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.invokeHistory.ModelInvokeHistoryDO;

/**
 * 模型调用历史记录 Convert
 *
 * @author qmodel
 * @date 2026-07-14
 */
@Mapper
public interface ModelInvokeHistoryConvert {
    ModelInvokeHistoryConvert INSTANCE = Mappers.getMapper(ModelInvokeHistoryConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelInvokeHistoryPageReqVO 请求参数
     * @return ModelInvokeHistoryDO
     */
     ModelInvokeHistoryDO convertToDO(ModelInvokeHistoryPageReqVO modelInvokeHistoryPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelInvokeHistorySaveReqVO 保存请求参数
     * @return ModelInvokeHistoryDO
     */
     ModelInvokeHistoryDO convertToDO(ModelInvokeHistorySaveReqVO modelInvokeHistorySaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelInvokeHistoryDO 实体对象
     * @return ModelInvokeHistoryRespVO
     */
     ModelInvokeHistoryRespVO convertToRespVO(ModelInvokeHistoryDO modelInvokeHistoryDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelInvokeHistoryDOList 实体对象列表
     * @return List<ModelInvokeHistoryRespVO>
     */
     List<ModelInvokeHistoryRespVO> convertToRespVOList(List<ModelInvokeHistoryDO> modelInvokeHistoryDOList);
}
