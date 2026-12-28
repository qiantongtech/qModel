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

package tech.qiantong.qmodel.module.model.convert.classify;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifyPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifyRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.classify.vo.ModelClassifySaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.classify.ModelClassifyDO;

import java.util.List;

/**
 * 模型分类 Convert
 *
 * @author qModel
 * @date 2026-01-07
 */
@Mapper
public interface ModelClassifyConvert {
    ModelClassifyConvert INSTANCE = Mappers.getMapper(ModelClassifyConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelClassifyPageReqVO 请求参数
     * @return ModelClassifyDO
     */
     ModelClassifyDO convertToDO(ModelClassifyPageReqVO modelClassifyPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelClassifySaveReqVO 保存请求参数
     * @return ModelClassifyDO
     */
     ModelClassifyDO convertToDO(ModelClassifySaveReqVO modelClassifySaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelClassifyDO 实体对象
     * @return ModelClassifyRespVO
     */
     ModelClassifyRespVO convertToRespVO(ModelClassifyDO modelClassifyDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelClassifyDOList 实体对象列表
     * @return List<ModelClassifyRespVO>
     */
     List<ModelClassifyRespVO> convertToRespVOList(List<ModelClassifyDO> modelClassifyDOList);
}
