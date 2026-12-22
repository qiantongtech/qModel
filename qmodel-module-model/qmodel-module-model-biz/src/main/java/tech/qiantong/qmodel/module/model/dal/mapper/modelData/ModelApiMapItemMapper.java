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

package tech.qiantong.qmodel.module.model.dal.mapper.modelData;

import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapItemDO;
import java.util.Arrays;
import com.github.yulichang.base.MPJBaseMapper;
import tech.qiantong.qmodel.common.core.page.PageResult;
import java.util.HashSet;
import java.util.Set;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapItemPageReqVO;
import tech.qiantong.qmodel.mybatis.core.mapper.BaseMapperX;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import tech.qiantong.qmodel.mybatis.core.query.LambdaQueryWrapperX;

/**
 * 模型数据API字段映射明细Mapper接口
 *
 * @author anivia
 * @date 2026-12-22
 */
public interface ModelApiMapItemMapper extends BaseMapperX<ModelApiMapItemDO> {

    /**
     * 物理删除映射明细（避免软删除与 (map_id, param_key) 唯一索引冲突）
     */
    @Delete("DELETE FROM model_api_map_item WHERE map_id = #{mapId}")
    int deleteByMapId(@Param("mapId") Long mapId);

    default PageResult<ModelApiMapItemDO> selectPage(ModelApiMapItemPageReqVO reqVO) {
        // 定义排序的字段（防止 SQL 注入，与数据库字段名称一致）
        Set<String> allowedColumns = new HashSet<>(Arrays.asList("id", "create_time", "update_time"));

        // 构造动态查询条件
        return selectPage(reqVO, new LambdaQueryWrapperX<ModelApiMapItemDO>()
                .eqIfPresent(ModelApiMapItemDO::getMapId, reqVO.getMapId())
                .eqIfPresent(ModelApiMapItemDO::getParamKey, reqVO.getParamKey())
                .eqIfPresent(ModelApiMapItemDO::getFieldPath, reqVO.getFieldPath())
                .eqIfPresent(ModelApiMapItemDO::getMatchSource, reqVO.getMatchSource())
                .eqIfPresent(ModelApiMapItemDO::getCreateTime, reqVO.getCreateTime())
                // 如果 reqVO.getName() 不为空，则添加 name 的精确匹配条件（name = '<name>'）
                // .likeIfPresent(ModelApiMapItemDO::getName, reqVO.getName())
                // 按照 createTime 字段降序排序
                .orderBy(reqVO.getOrderByColumn(), reqVO.getIsAsc(), allowedColumns));
    }
}
