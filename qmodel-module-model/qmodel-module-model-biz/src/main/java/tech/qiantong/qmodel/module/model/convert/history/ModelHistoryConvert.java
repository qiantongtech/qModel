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

package tech.qiantong.qmodel.module.model.convert.history;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.history.vo.ModelHistoryPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.history.vo.ModelHistoryRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.history.vo.ModelHistorySaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.history.ModelHistoryDO;

import java.util.List;

/**
 * 模型历史 Convert
 *
 * @author qModel
 * @date 2026-01-09
 */
@Mapper
public interface ModelHistoryConvert {
    ModelHistoryConvert INSTANCE = Mappers.getMapper(ModelHistoryConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelHistoryPageReqVO 请求参数
     * @return ModelHistoryDO
     */
     ModelHistoryDO convertToDO(ModelHistoryPageReqVO modelHistoryPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelHistorySaveReqVO 保存请求参数
     * @return ModelHistoryDO
     */
     ModelHistoryDO convertToDO(ModelHistorySaveReqVO modelHistorySaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelHistoryDO 实体对象
     * @return ModelHistoryRespVO
     */
     ModelHistoryRespVO convertToRespVO(ModelHistoryDO modelHistoryDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelHistoryDOList 实体对象列表
     * @return List<ModelHistoryRespVO>
     */
     List<ModelHistoryRespVO> convertToRespVOList(List<ModelHistoryDO> modelHistoryDOList);
}
