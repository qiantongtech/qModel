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

package tech.qiantong.qmodel.module.model.dal.mapper.modelReconstitution;

import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.modelReconstitution.vo.ModelReconstitutionPageReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelReconstitution.ModelReconstitutionDO;
import tech.qiantong.qmodel.mybatis.core.mapper.BaseMapperX;
import tech.qiantong.qmodel.mybatis.core.query.LambdaQueryWrapperX;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 模型库重构Mapper接口
 *
 * @author qModel
 * @date 2026-01-12
 */
public interface ModelReconstitutionMapper extends BaseMapperX<ModelReconstitutionDO> {

    default PageResult<ModelReconstitutionDO> selectPage(ModelReconstitutionPageReqVO reqVO) {
        // 定义排序的字段（防止 SQL 注入，与数据库字段名称一致）
        Set<String> allowedColumns = new HashSet<>(Arrays.asList("id", "create_time", "update_time"));
        // 构造动态查询条件
        return selectPage(reqVO, new LambdaQueryWrapperX<ModelReconstitutionDO>()
                .eqIfPresent(ModelReconstitutionDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(ModelReconstitutionDO::getName, reqVO.getName())
                .inIfPresent(ModelReconstitutionDO::getClassifyId, reqVO.getClassifyIds())
                .eqIfPresent(ModelReconstitutionDO::getBuiltin, reqVO.getBuiltin())
                .eqIfPresent(ModelReconstitutionDO::getAccessMode, reqVO.getAccessMode())
                .eqIfPresent(ModelReconstitutionDO::getRequestMethod, reqVO.getRequestMethod())
                .eqIfPresent(ModelReconstitutionDO::getInterfaceorfileAddress, reqVO.getInterfaceorfileAddress())
                .eqIfPresent(ModelReconstitutionDO::getVersionId, reqVO.getVersionId())
                .eqIfPresent(ModelReconstitutionDO::getWhetherPublish, reqVO.getWhetherPublish())
                .eqIfPresent(ModelReconstitutionDO::getPublishTime, reqVO.getPublishTime())
                .eqIfPresent(ModelReconstitutionDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ModelReconstitutionDO::getPort, reqVO.getPort())
                .likeIfPresent(ModelReconstitutionDO::getFileName, reqVO.getFileName())
                .eqIfPresent(ModelReconstitutionDO::getRunnableFileAddress, reqVO.getRunnableFileAddress())
                .orderBy(reqVO.getOrderByColumn(), reqVO.getIsAsc(), allowedColumns));
    }

    public int updateModelReconstitution(ModelReconstitutionDO modelReconstitution);
}
