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

package tech.qiantong.qmodel.module.model.dal.mapper.operate;

import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.operate.vo.ModelOperatePageReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.operate.ModelOperateDO;
import tech.qiantong.qmodel.mybatis.core.mapper.BaseMapperX;
import tech.qiantong.qmodel.mybatis.core.query.LambdaQueryWrapperX;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 模型历史管理Mapper接口
 *
 * @author qModel
 * @date 2026-01-09
 */
public interface ModelOperateMapper extends BaseMapperX<ModelOperateDO> {

    default PageResult<ModelOperateDO> selectPage(ModelOperatePageReqVO reqVO) {
        // 定义排序的字段（防止 SQL 注入，与数据库字段名称一致）
        Set<String> allowedColumns = new HashSet<>(Arrays.asList("id", "create_time", "update_time"));

        // 构造动态查询条件
        return selectPage(reqVO, new LambdaQueryWrapperX<ModelOperateDO>()
                .eqIfPresent(ModelOperateDO::getCompanyId, reqVO.getCompanyId())
                .likeIfPresent(ModelOperateDO::getModuleName, reqVO.getModuleName())
                .eqIfPresent(ModelOperateDO::getType, reqVO.getType())
                .eqIfPresent(ModelOperateDO::getContent, reqVO.getContent())
                .eqIfPresent(ModelOperateDO::getMethod, reqVO.getMethod())
                .eqIfPresent(ModelOperateDO::getReqContent, reqVO.getReqContent())
                .eqIfPresent(ModelOperateDO::getRespContent, reqVO.getRespContent())
                .eqIfPresent(ModelOperateDO::getIp, reqVO.getIp())
                .eqIfPresent(ModelOperateDO::getAddress, reqVO.getAddress())
                .eqIfPresent(ModelOperateDO::getStatus, reqVO.getStatus())
                .eqIfPresent(ModelOperateDO::getCreateTime, reqVO.getCreateTime())
                // 如果 reqVO.getName() 不为空，则添加 name 的精确匹配条件（name = '<name>'）
                // .likeIfPresent(ModelOperateDO::getName, reqVO.getName())
                // 按照 createTime 字段降序排序
                .orderBy(reqVO.getOrderByColumn(), reqVO.getIsAsc(), allowedColumns));
    }

    public List<ModelOperateDO> selectModelOperateList(ModelOperateDO query);
}
