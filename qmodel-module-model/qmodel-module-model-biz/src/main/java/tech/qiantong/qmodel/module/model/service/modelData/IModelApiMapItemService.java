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

package tech.qiantong.qmodel.module.model.service.modelData;

import java.util.List;
import java.util.Map;
import java.util.Collection;
import com.baomidou.mybatisplus.extension.service.IService;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapItemSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapItemPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapItemRespVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapItemDO;
/**
 * 模型数据API字段映射明细Service接口
 *
 * @author anivia
 * @date 2026-12-22
 */
public interface IModelApiMapItemService extends IService<ModelApiMapItemDO> {

    /**
     * 获得模型数据API字段映射明细分页列表
     *
     * @param pageReqVO 分页请求
     * @return 模型数据API字段映射明细分页列表
     */
    PageResult<ModelApiMapItemDO> getModelApiMapItemPage(ModelApiMapItemPageReqVO pageReqVO);

    /**
     * 创建模型数据API字段映射明细
     *
     * @param createReqVO 模型数据API字段映射明细信息
     * @return 模型数据API字段映射明细编号
     */
    Long createModelApiMapItem(ModelApiMapItemSaveReqVO createReqVO);

    /**
     * 更新模型数据API字段映射明细
     *
     * @param updateReqVO 模型数据API字段映射明细信息
     */
    int updateModelApiMapItem(ModelApiMapItemSaveReqVO updateReqVO);

    /**
     * 删除模型数据API字段映射明细
     *
     * @param idList 模型数据API字段映射明细编号
     */
    int removeModelApiMapItem(Collection<Long> idList);

    /**
     * 获得模型数据API字段映射明细详情
     *
     * @param id 模型数据API字段映射明细编号
     * @return 模型数据API字段映射明细
     */
    ModelApiMapItemDO getModelApiMapItemById(Long id);

    /**
     * 获得全部模型数据API字段映射明细列表
     *
     * @return 模型数据API字段映射明细列表
     */
    List<ModelApiMapItemDO> getModelApiMapItemList();

    /**
     * 获得全部模型数据API字段映射明细 Map
     *
     * @return 模型数据API字段映射明细 Map
     */
    Map<Long, ModelApiMapItemDO> getModelApiMapItemMap();


    /**
     * 导入模型数据API字段映射明细数据
     *
     * @param importExcelList 模型数据API字段映射明细数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importModelApiMapItem(List<ModelApiMapItemRespVO> importExcelList, boolean isUpdateSupport, String operName);

}
