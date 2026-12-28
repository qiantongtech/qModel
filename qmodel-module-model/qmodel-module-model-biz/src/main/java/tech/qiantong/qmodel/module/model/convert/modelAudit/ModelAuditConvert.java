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

package tech.qiantong.qmodel.module.model.convert.modelAudit;

import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelAudit.ModelAuditDO;

/**
 * 模型审批 Convert
 *
 * @author anivia
 * @date 2026-07-23
 */
@Mapper
public interface ModelAuditConvert {
    ModelAuditConvert INSTANCE = Mappers.getMapper(ModelAuditConvert.class);

    /**
     * PageReqVO 转换为 DO
     * @param modelAuditPageReqVO 请求参数
     * @return ModelAuditDO
     */
     ModelAuditDO convertToDO(ModelAuditPageReqVO modelAuditPageReqVO);

    /**
     * SaveReqVO 转换为 DO
     * @param modelAuditSaveReqVO 保存请求参数
     * @return ModelAuditDO
     */
     ModelAuditDO convertToDO(ModelAuditSaveReqVO modelAuditSaveReqVO);

    /**
     * DO 转换为 RespVO
     * @param modelAuditDO 实体对象
     * @return ModelAuditRespVO
     */
     ModelAuditRespVO convertToRespVO(ModelAuditDO modelAuditDO);

    /**
     * DOList 转换为 RespVOList
     * @param modelAuditDOList 实体对象列表
     * @return List<ModelAuditRespVO>
     */
     List<ModelAuditRespVO> convertToRespVOList(List<ModelAuditDO> modelAuditDOList);
}
