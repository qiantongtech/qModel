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

package tech.qiantong.qmodel.module.model.controller.admin.modelKey;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tech.qiantong.qmodel.common.annotation.Log;
import tech.qiantong.qmodel.common.core.controller.BaseController;
import tech.qiantong.qmodel.common.core.domain.CommonResult;
import tech.qiantong.qmodel.common.core.domain.model.LoginUser;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.enums.BusinessType;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.module.model.controller.admin.modelKey.vo.ModelKeyPageVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelKey.vo.ModelKeySaveVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelKey.ModelKeyDO;
import tech.qiantong.qmodel.module.model.service.modelKey.IModelKeyService;

import javax.annotation.Resource;
import java.util.Arrays;

/**
 * 模型访问 keyController
 *
 * @author anivia
 * @date 2026-07-30
 */
@Tag(name = "模型访问 key")
@RestController
@RequestMapping("/model/modelKey")
@Validated
public class ModelKeyController extends BaseController {
    @Resource
    private IModelKeyService modelKeyService;

    @Operation(summary = "查询模型访问 key列表")
    @PreAuthorize("@ss.hasPermi('model:modelKey:key:list')")
    @GetMapping("/list")
    public CommonResult<PageResult<ModelKeyPageVO>> list(ModelKeyPageVO modelKey) {
        LoginUser currentUser = super.getLoginUser();
        modelKey.setCreatorId(currentUser.getUserId());
        PageResult<ModelKeyDO> page = modelKeyService.listByModel(modelKey);
        return CommonResult.success(BeanUtils.toBean(page, ModelKeyPageVO.class));
    }

    @Operation(summary = "新增模型访问 key")
    @PreAuthorize("@ss.hasPermi('model:modelKey:key:add')")
    @Log(title = "模型访问 key", businessType = BusinessType.INSERT)
    @PostMapping
    public CommonResult<Long> add(@RequestBody ModelKeySaveVO modelKey) {
        LoginUser currentUser = super.getLoginUser();
        return CommonResult.toAjax(modelKeyService.createModelKey(modelKey, currentUser));
    }

    @Operation(summary = "删除模型访问 key")
    @PreAuthorize("@ss.hasPermi('model:modelKey:key:remove')")
    @Log(title = "模型访问 key", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public CommonResult<Integer> remove(@PathVariable Long[] ids) {
        return CommonResult.toAjax(modelKeyService.removeModelKey(Arrays.asList(ids)));
    }

    @Operation(summary = "查询key")
    @PreAuthorize("@ss.hasPermi('model:modelKey:key:copy')")
    @GetMapping("/getKey")
    public CommonResult<String> getKey(Long modelId) {
        return CommonResult.success(modelKeyService.getKey(modelId));
    }

}
