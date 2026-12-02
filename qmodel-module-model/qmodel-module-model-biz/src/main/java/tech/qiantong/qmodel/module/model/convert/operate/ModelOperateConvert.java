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

package tech.qiantong.qmodel.module.model.convert.operate;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.operate.vo.ModelOperatePageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.operate.vo.ModelOperateRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.operate.vo.ModelOperateSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.operate.ModelOperateDO;

import java.util.List;

/**
 * 模型历史管理 Convert
 *
 * @author qModel
 * @date 2026-01-09
 */
@Mapper
public interface ModelOperateConvert {
    ModelOperateConvert INSTANCE = Mappers.getMapper(ModelOperateConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelOperatePageReqVO 请求参数
     * @return ModelOperateDO
     */
     ModelOperateDO convertToDO(ModelOperatePageReqVO modelOperatePageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelOperateSaveReqVO 保存请求参数
     * @return ModelOperateDO
     */
     ModelOperateDO convertToDO(ModelOperateSaveReqVO modelOperateSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelOperateDO 实体对象
     * @return ModelOperateRespVO
     */
     ModelOperateRespVO convertToRespVO(ModelOperateDO modelOperateDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelOperateDOList 实体对象列表
     * @return List<ModelOperateRespVO>
     */
     List<ModelOperateRespVO> convertToRespVOList(List<ModelOperateDO> modelOperateDOList);
}
