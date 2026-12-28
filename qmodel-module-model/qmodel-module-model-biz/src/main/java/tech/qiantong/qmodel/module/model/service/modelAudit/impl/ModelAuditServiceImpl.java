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

package tech.qiantong.qmodel.module.model.service.modelAudit.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.model.ModelDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelAudit.ModelAuditDO;
import tech.qiantong.qmodel.module.model.dal.mapper.model.ModelMapper;
import tech.qiantong.qmodel.module.model.dal.mapper.modelAudit.ModelAuditMapper;
import tech.qiantong.qmodel.module.model.enums.ModelAuditStatusEnum;
import tech.qiantong.qmodel.module.model.enums.ModelStatusEnum;
import tech.qiantong.qmodel.module.model.service.modelAudit.IModelAuditService;

import javax.annotation.Resource;
import java.util.Date;
import java.util.Objects;

/**
 * 模型审批Service业务层处理
 *
 * @author anivia
 * @date 2026-07-23
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class ModelAuditServiceImpl extends ServiceImpl<ModelAuditMapper, ModelAuditDO> implements IModelAuditService {

    @Resource
    private ModelMapper modelMapper;

    /**
     * 模型审批分页列表
     *
     * @param pageReqVO 查询参数
     * @return 模型审批分页列表
     */
    @Override
    public PageResult<ModelAuditPageReqVO> getModelAuditPage(ModelAuditPageReqVO pageReqVO) {
        if (StrUtil.isNotBlank(pageReqVO.getModelName())) {
            pageReqVO.setModelName("%" + pageReqVO.getModelName() + "%");
        }
        if (StrUtil.isNotBlank(pageReqVO.getModelCode())) {
            pageReqVO.setModelCode("%" + pageReqVO.getModelCode() + "%");
        }
        IPage<ModelAuditPageReqVO> page = new Page<>(pageReqVO.getPageNum(), pageReqVO.getPageSize());
        page = baseMapper.selectPage(page, pageReqVO);

        return new PageResult<>(page.getRecords(), page.getTotal());
    }

    /**
     * 模型审批
     *
     * @param updateReqVO 模型审批信息
     * @return 模型审批结果
     */
    @Override
    public int audit(ModelAuditSaveReqVO updateReqVO) {
        updateReqVO.setAuditTime(new Date());
        ModelAuditStatusEnum auditStatus = ModelAuditStatusEnum.getByStatus(updateReqVO.getAuditStatus());
        ModelDO modelDO = new ModelDO();
        modelDO.setId(updateReqVO.getModelId());
        if (Objects.equals(auditStatus, ModelAuditStatusEnum.SUCCESS)) {
            modelDO.setStatus(ModelStatusEnum.PUBLISHED.getStatus());
        } else if (Objects.equals(auditStatus, ModelAuditStatusEnum.FAILED)) {
            modelDO.setStatus(ModelStatusEnum.AUDIT_FAILED.getStatus());
        }
        ModelAuditDO updateObj = BeanUtils.toBean(updateReqVO, ModelAuditDO.class);
        modelMapper.updateById(modelDO);// 更新模型状态
        return baseMapper.updateById(updateObj);
    }

    @Override
    public ModelAuditDO getModelAuditById(Long id) {
        return baseMapper.selectById(id);
    }

}
