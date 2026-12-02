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

package tech.qiantong.qmodel.module.model.convert.modelData;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelDataApiSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelDataApiDO;

/**
 * 模型数据API接入 Convert
 *
 * @author qModel
 * @date 2026-08-19
 */
@Mapper
public interface ModelDataApiConvert {
    ModelDataApiConvert INSTANCE = Mappers.getMapper(ModelDataApiConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelDataApiPageReqVO 请求参数
     * @return ModelDataApiDO
     */
     ModelDataApiDO convertToDO(ModelDataApiPageReqVO modelDataApiPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelDataApiSaveReqVO 保存请求参数
     * @return ModelDataApiDO
     */
     ModelDataApiDO convertToDO(ModelDataApiSaveReqVO modelDataApiSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelDataApiDO 实体对象
     * @return ModelDataApiRespVO
     */
     ModelDataApiRespVO convertToRespVO(ModelDataApiDO modelDataApiDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelDataApiDOList 实体对象列表
     * @return List<ModelDataApiRespVO>
     */
     List<ModelDataApiRespVO> convertToRespVOList(List<ModelDataApiDO> modelDataApiDOList);
}
