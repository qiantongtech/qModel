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
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapTemplateRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapTemplateSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelBindingRespVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapDO;
/**
 * 模型数据API字段映射Service接口
 *
 * @author anivia
 * @date 2026-12-22
 */
public interface IModelApiMapService extends IService<ModelApiMapDO> {

    /**
     * 获得模型数据API字段映射分页列表
     *
     * @param pageReqVO 分页请求
     * @return 模型数据API字段映射分页列表
     */
    PageResult<ModelApiMapDO> getModelApiMapPage(ModelApiMapPageReqVO pageReqVO);

    /**
     * 创建模型数据API字段映射
     *
     * @param createReqVO 模型数据API字段映射信息
     * @return 模型数据API字段映射编号
     */
    Long createModelApiMap(ModelApiMapSaveReqVO createReqVO);

    /**
     * 更新模型数据API字段映射
     *
     * @param updateReqVO 模型数据API字段映射信息
     */
    int updateModelApiMap(ModelApiMapSaveReqVO updateReqVO);

    /**
     * 删除模型数据API字段映射
     *
     * @param idList 模型数据API字段映射编号
     */
    int removeModelApiMap(Collection<Long> idList);

    /**
     * 获得模型数据API字段映射详情
     *
     * @param id 模型数据API字段映射编号
     * @return 模型数据API字段映射
     */
    ModelApiMapDO getModelApiMapById(Long id);

    /**
     * 获得全部模型数据API字段映射列表
     *
     * @return 模型数据API字段映射列表
     */
    List<ModelApiMapDO> getModelApiMapList();

    /**
     * 获得全部模型数据API字段映射 Map
     *
     * @return 模型数据API字段映射 Map
     */
    Map<Long, ModelApiMapDO> getModelApiMapMap();


    /**
     * 导入模型数据API字段映射数据
     *
     * @param importExcelList 模型数据API字段映射数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    String importModelApiMap(List<ModelApiMapRespVO> importExcelList, boolean isUpdateSupport, String operName);

    /**
     * 查询模型侧共享映射模板（按 API 维度）
     */
    ModelApiMapTemplateRespVO getModelTemplate(Long apiId);

    /**
     * 保存映射模板（calcId 为空为模型共享模板；非空为任务私有副本）
     */
    ModelApiMapTemplateRespVO saveTemplate(ModelApiMapTemplateSaveReqVO reqVO);

    /**
     * 查询任务私有映射模板
     */
    ModelApiMapTemplateRespVO getCalcTemplate(Long calcId);

    /**
     * 查询模型绑定信息（含模板明细）
     */
    ModelBindingRespVO getModelBinding(Long modelId);

    /**
     * 解除绑定（modelId 或 calcId 二选一）
     */
    void unbind(Long modelId, Long calcId);

}
