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

package tech.qiantong.qmodel.module.model.convert.buildLog;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.buildLog.vo.ModelBuildLogPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.buildLog.vo.ModelBuildLogRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.buildLog.vo.ModelBuildLogSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.buildLog.ModelBuildLogDO;

/**
 * 构建日志 Convert
 *
 * @author qModel
 * @date 2026-07-14
 */
@Mapper
public interface ModelBuildLogConvert {
    ModelBuildLogConvert INSTANCE = Mappers.getMapper(ModelBuildLogConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelBuildLogPageReqVO 请求参数
     * @return ModelBuildLogDO
     */
     ModelBuildLogDO convertToDO(ModelBuildLogPageReqVO modelBuildLogPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelBuildLogSaveReqVO 保存请求参数
     * @return ModelBuildLogDO
     */
     ModelBuildLogDO convertToDO(ModelBuildLogSaveReqVO modelBuildLogSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelBuildLogDO 实体对象
     * @return ModelBuildLogRespVO
     */
     ModelBuildLogRespVO convertToRespVO(ModelBuildLogDO modelBuildLogDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelBuildLogDOList 实体对象列表
     * @return List<ModelBuildLogRespVO>
     */
     List<ModelBuildLogRespVO> convertToRespVOList(List<ModelBuildLogDO> modelBuildLogDOList);
}
