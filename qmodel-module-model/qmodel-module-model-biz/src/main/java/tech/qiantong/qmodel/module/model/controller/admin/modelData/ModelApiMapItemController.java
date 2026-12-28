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

package tech.qiantong.qmodel.module.model.controller.admin.modelData;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tech.qiantong.qmodel.common.core.page.PageParam;
import tech.qiantong.qmodel.common.core.domain.AjaxResult;
import tech.qiantong.qmodel.common.annotation.Log;
import tech.qiantong.qmodel.common.core.controller.BaseController;
import tech.qiantong.qmodel.common.core.domain.CommonResult;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.enums.BusinessType;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.common.utils.poi.ExcelUtil;
import tech.qiantong.qmodel.common.exception.enums.GlobalErrorCodeConstants;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapItemPageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapItemRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.modelData.vo.ModelApiMapItemSaveReqVO;
import tech.qiantong.qmodel.module.model.convert.modelData.ModelApiMapItemConvert;
import tech.qiantong.qmodel.module.model.dal.dataobject.modelData.ModelApiMapItemDO;
import tech.qiantong.qmodel.module.model.service.modelData.IModelApiMapItemService;

/**
 * 模型数据API字段映射明细Controller
 *
 * @author anivia
 * @date 2026-12-22
 */
@Tag(name = "模型数据API字段映射明细")
@RestController
@RequestMapping("/model/apiMapItem")
@Validated
public class ModelApiMapItemController extends BaseController {
    @Resource
    private IModelApiMapItemService modelApiMapItemService;

    @Operation(summary = "查询模型数据API字段映射明细列表")
    @GetMapping("/list")
    public CommonResult<PageResult<ModelApiMapItemRespVO>> list(ModelApiMapItemPageReqVO modelApiMapItem) {
        PageResult<ModelApiMapItemDO> page = modelApiMapItemService.getModelApiMapItemPage(modelApiMapItem);
        return CommonResult.success(BeanUtils.toBean(page, ModelApiMapItemRespVO.class));
    }

    @Operation(summary = "导出模型数据API字段映射明细列表")
    @Log(title = "模型数据API字段映射明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ModelApiMapItemPageReqVO exportReqVO) {
        exportReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ModelApiMapItemDO> list = (List<ModelApiMapItemDO>) modelApiMapItemService.getModelApiMapItemPage(exportReqVO).getRows();
        ExcelUtil<ModelApiMapItemRespVO> util = new ExcelUtil<>(ModelApiMapItemRespVO.class);
        util.exportExcel(response, ModelApiMapItemConvert.INSTANCE.convertToRespVOList(list), "应用管理数据");
    }

    @Operation(summary = "导入模型数据API字段映射明细列表")
    @Log(title = "模型数据API字段映射明细", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<ModelApiMapItemRespVO> util = new ExcelUtil<>(ModelApiMapItemRespVO.class);
        List<ModelApiMapItemRespVO> importExcelList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = modelApiMapItemService.importModelApiMapItem(importExcelList, updateSupport, operName);
        return success(message);
    }

    @Operation(summary = "获取模型数据API字段映射明细详细信息")
    @GetMapping(value = "/{id}")
    public CommonResult<ModelApiMapItemRespVO> getInfo(@PathVariable("id") Long id) {
        ModelApiMapItemDO modelApiMapItemDO = modelApiMapItemService.getModelApiMapItemById(id);
        return CommonResult.success(BeanUtils.toBean(modelApiMapItemDO, ModelApiMapItemRespVO.class));
    }

    @Operation(summary = "新增模型数据API字段映射明细")
    @Log(title = "模型数据API字段映射明细", businessType = BusinessType.INSERT)
    @PostMapping
    public CommonResult<Long> add(@Valid @RequestBody ModelApiMapItemSaveReqVO modelApiMapItem) {
        return CommonResult.toAjax(modelApiMapItemService.createModelApiMapItem(modelApiMapItem));
    }

    @Operation(summary = "修改模型数据API字段映射明细")
    @Log(title = "模型数据API字段映射明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public CommonResult<Integer> edit(@Valid @RequestBody ModelApiMapItemSaveReqVO modelApiMapItem) {
        return CommonResult.toAjax(modelApiMapItemService.updateModelApiMapItem(modelApiMapItem));
    }

    @Operation(summary = "删除模型数据API字段映射明细")
    @Log(title = "模型数据API字段映射明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public CommonResult<Integer> remove(@PathVariable Long[] ids) {
        return CommonResult.toAjax(modelApiMapItemService.removeModelApiMapItem(Arrays.asList(ids)));
    }

}
