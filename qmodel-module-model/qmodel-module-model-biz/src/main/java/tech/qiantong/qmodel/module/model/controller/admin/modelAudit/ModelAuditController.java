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

package tech.qiantong.qmodel.module.model.controller.admin.modelAudit;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tech.qiantong.qmodel.common.annotation.Log;
import tech.qiantong.qmodel.common.core.controller.BaseController;
import tech.qiantong.qmodel.common.core.domain.CommonResult;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.enums.BusinessType;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelAudit.vo.ModelAuditSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelAudit.ModelAuditDO;
import tech.qiantong.qmodel.module.model.service.modelAudit.IModelAuditService;

import javax.annotation.Resource;
import javax.validation.Valid;

/**
 * 模型审批Controller
 *
 * @author anivia
 * @date 2026-07-23
 */
@Tag(name = "模型审批")
@RestController
@RequestMapping("/model/audit")
@Validated
public class ModelAuditController extends BaseController {
    @Resource
    private IModelAuditService modelAuditService;

    @Operation(summary = "查询模型审批列表")
    @PreAuthorize("@ss.hasPermi('model:modelAudit:audit:list')")
    @GetMapping("/list")
    public CommonResult<PageResult<ModelAuditPageReqVO>> list(ModelAuditPageReqVO modelAudit) {
        return CommonResult.success(modelAuditService.getModelAuditPage(modelAudit));
    }

    @Operation(summary = "获取模型审批详细信息")
    @PreAuthorize("@ss.hasPermi('model:modelAudit:audit:query')")
    @GetMapping(value = "/{id}")
    public CommonResult<ModelAuditRespVO> getInfo(@PathVariable("id") Long id) {
        ModelAuditDO modelAuditDO = modelAuditService.getModelAuditById(id);
        return CommonResult.success(BeanUtils.toBean(modelAuditDO, ModelAuditRespVO.class));
    }

    @Operation(summary = "模型审批")
    @PreAuthorize("@ss.hasPermi('model:modelAudit:audit:edit')")
    @Log(title = "模型审批", businessType = BusinessType.UPDATE)
    @PutMapping
    public CommonResult<Integer> audit(@Valid @RequestBody ModelAuditSaveReqVO modelAudit) {
        modelAudit.setAuditorId(super.getUserId());
        return CommonResult.toAjax(modelAuditService.audit(modelAudit));
    }

}
