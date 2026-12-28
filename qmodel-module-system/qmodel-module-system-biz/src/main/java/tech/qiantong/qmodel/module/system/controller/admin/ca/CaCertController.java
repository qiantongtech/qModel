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
//
//package tech.qiantong.qmodel.module.system.controller.admin.ca;
//
//import cn.hutool.core.convert.Convert;
//import tech.qiantong.qmodel.config.ServerConfig;
//import tech.qiantong.qmodel.module.system.ca.domain.CaCert;
//import tech.qiantong.qmodel.module.system.ca.domain.CaSubject;
//import tech.qiantong.qmodel.module.system.ca.service.ICaCertService;
//import tech.qiantong.qmodel.module.system.ca.service.ICaSubjectService;
//import tech.qiantong.qmodel.common.annotation.Log;
//import tech.qiantong.qmodel.common.constant.Constants;
//import tech.qiantong.qmodel.common.core.controller.BaseController;
//import tech.qiantong.qmodel.common.core.domain.AjaxResult;
//import tech.qiantong.qmodel.common.core.page.TableDataInfo;
//import tech.qiantong.qmodel.common.enums.BusinessType;
//import tech.qiantong.qmodel.common.utils.StringUtils;
//import tech.qiantong.qmodel.common.utils.ca.CaCertificateIssuer;
//import tech.qiantong.qmodel.common.utils.poi.ExcelUtil;
//import tech.qiantong.qmodel.file.util.FileUploadUtil;
//import org.dromara.x.file.storage.core.FileInfo;
//import org.dromara.x.file.storage.core.FileStorageService;
//import javax.annotation.Resource;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.access.prepost.PreAuthorize;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import javax.annotation.PostConstruct;
//import javax.servlet.http.HttpServletResponse;
//import java.util.List;
//
///**
// * 证书管理Controller
// *
// * @author anivia
// * @date 2024-08-18
// */
//@RestController
//@RequestMapping("/ca/cert")
//public class CaCertController extends BaseController
//{
//    @Resource
//    private ICaCertService caCertService;
//
//    @Resource
//    private ICaSubjectService caSubjectService;
//
//    @Resource
//    private FileStorageService fileStorageService;
//
//    @Resource
//    private ServerConfig serverConfig;
//
//    @Value("${dromara.x-file-storage.local-plus[0].storage-path}")
//    private String storagePath;
//
//    @PostConstruct
//    public void init() {
//        FileUploadUtil.init(fileStorageService, serverConfig, storagePath);
//    }
//
//    /**
//     * 查询证书管理列表
//     */
//    @PreAuthorize("@ss.hasPermi('ca:cert:list')")
//    @GetMapping("/list")
//    public TableDataInfo list(CaCert caCert)
//    {
//        startPage();
//        List<CaCert> list = caCertService.selectCaCertList(caCert);
//        return getDataTable(list);
//    }
//
//    /**
//     * 导出证书管理列表
//     */
//    @PreAuthorize("@ss.hasPermi('ca:cert:export')")
//    @Log(title = "证书管理", businessType = BusinessType.EXPORT)
//    @PostMapping("/export")
//    public void export(HttpServletResponse response, CaCert caCert)
//    {
//        List<CaCert> list = caCertService.selectCaCertList(caCert);
//        ExcelUtil<CaCert> util = new ExcelUtil<CaCert>(CaCert.class);
//        util.exportExcel(response, list, "证书管理数据");
//    }
//
//    /**
//     * 获取证书管理详细信息
//     */
//    @PreAuthorize("@ss.hasPermi('ca:cert:query')")
//    @GetMapping(value = "/{id}")
//    public AjaxResult getInfo(@PathVariable("id") Long id)
//    {
//        return success(caCertService.selectCaCertById(id));
//    }
//
//    /**
//     * 新增证书管理
//     */
//    @PreAuthorize("@ss.hasPermi('ca:cert:add')")
//    @Log(title = "证书管理", businessType = BusinessType.INSERT)
//    @PostMapping
//    public AjaxResult add(@RequestBody CaCert caCert) throws Exception {
//        CaSubject subject = caSubjectService.selectCaSubjectById(caCert.getSubjectId());
//        // 构建证书的 DN 名称
//        String dnNameStr = StringUtils.format("CN={}, OU={}, O={}, L={}, ST={}, C={}",
//                caCert.getPossessor(), subject.getOu(),
//                subject.getO(), subject.getL(),
//                subject.getSt(), subject.getC());
//
//        // 创建证书
//        List<MultipartFile> fileList = CaCertificateIssuer.issueCertificate(
//                dnNameStr,
//                subject.getCertificate(),
//                subject.getPrivateKey(),
//                Convert.toLong(caCert.getValidTime()));
//
//        // 上传并获取证书和私钥的文件信息
//        FileInfo cert = FileUploadUtil.upload(fileList.get(0), "ca/");
//        FileInfo privateKey = FileUploadUtil.upload(fileList.get(1), "ca/");
//
//        // 更新数据信息
//        caCert.setCertificate(Constants.RESOURCE_PREFIX + "/" + cert.getPath() + cert.getFilename());
//        caCert.setPrivateKey(Constants.RESOURCE_PREFIX + "/" + privateKey.getPath() + privateKey.getFilename());
//        caCert.setCreatorId(getUserId());
//        caCert.setCreateBy(getNickName());
//        return toAjax(caCertService.insertCaCert(caCert));
//    }
//
//    /**
//     * 修改证书管理
//     */
//    @PreAuthorize("@ss.hasPermi('ca:cert:edit')")
//    @Log(title = "证书管理", businessType = BusinessType.UPDATE)
//    @PutMapping
//    public AjaxResult edit(@RequestBody CaCert caCert)
//    {
//        return toAjax(caCertService.updateCaCert(caCert));
//    }
//
//    /**
//     * 删除证书管理
//     */
//    @PreAuthorize("@ss.hasPermi('ca:cert:remove')")
//    @Log(title = "证书管理", businessType = BusinessType.DELETE)
//	@DeleteMapping("/{ids}")
//    public AjaxResult remove(@PathVariable Long[] ids)
//    {
//        return toAjax(caCertService.deleteCaCertByIds(ids));
//    }
//}
