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

package tech.qiantong.qmodel.module.model.dal.dataobject.modelReconstitution;

import com.alibaba.fastjson.annotation.JSONField;
import java.util.List;

/**
 * 文件项数据对象
 * 用于表示压缩包内文件列表的结构
 *
 * @author qModel
 * @date 2026-01-21
 */
public class FileItemDO {

    /**
     * 文件或文件夹名称
     */
    @JSONField(name = "fileName")
    private String fileName;

    /**
     * 子文件列表（如果是文件夹的话）
     */
    @JSONField(name = "children")
    private List<FileItemDO> children;

    public FileItemDO() {
    }

    public FileItemDO(String fileName) {
        this.fileName = fileName;
    }

    public FileItemDO(String fileName, List<FileItemDO> children) {
        this.fileName = fileName;
        this.children = children;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public List<FileItemDO> getChildren() {
        return children;
    }

    public void setChildren(List<FileItemDO> children) {
        this.children = children;
    }

    /**
     * 添加子文件项
     * @param child 子文件项
     */
    public void addChild(FileItemDO child) {
        if (this.children == null) {
            this.children = new java.util.ArrayList<>();
        }
        this.children.add(child);
    }
}
