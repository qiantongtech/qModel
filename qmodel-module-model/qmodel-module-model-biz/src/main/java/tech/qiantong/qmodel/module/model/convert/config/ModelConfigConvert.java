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

package tech.qiantong.qmodel.module.model.convert.config;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.config.vo.ModelConfigSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.config.ModelConfigDO;

/**
 * 模型配置详情 Convert
 *
 * @author anivia
 * @date 2026-07-07
 */
@Mapper
public interface ModelConfigConvert {
    ModelConfigConvert INSTANCE = Mappers.getMapper(ModelConfigConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelConfigPageReqVO 请求参数
     * @return ModelConfigDO
     */
    ModelConfigDO convertToDO(ModelConfigPageReqVO modelConfigPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelConfigSaveReqVO 保存请求参数
     * @return ModelConfigDO
     */
    ModelConfigDO convertToDO(ModelConfigSaveReqVO modelConfigSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelConfigDO 实体对象
     * @return ModelConfigRespVO
     */
    ModelConfigRespVO convertToRespVO(ModelConfigDO modelConfigDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelConfigDOList 实体对象列表
     * @return List<ModelConfigRespVO>
     */
    List<ModelConfigRespVO> convertToRespVOList(List<ModelConfigDO> modelConfigDOList);
}
