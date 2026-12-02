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

package tech.qiantong.qmodel.module.model.dal.dataobject.fileResource;

import lombok.*;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import tech.qiantong.qmodel.common.core.domain.BaseEntity;

/**
 * 模型文件部署 DO 对象 model_file_resource
 *
 * @author anivia
 * @date 2026-07-07
 */
@Data
@TableName(value = "model_file_resource")
// 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
// @KeySequence("model_file_resource_seq")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ModelFileResourceDO extends BaseEntity {
    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /** ID */
    @TableId(type = IdType.AUTO)
    private Long id;

    /** 模型id */
    private Long modelId;

    /** 原始上传文件名 */
    private String fileName;

    /** 脚本名称(入口文件) */
    private String scriptName;

    /** 文件存储地址 */
    private String filePath;

    /** 依赖文件路径 */
    private String depsFilePath;

    /** 模型版本号 */
    private String modelVersion;

    /** 资源类型：1=模型文件(onnx/pth/safetensors)，2=Python算法脚本(.py) */
    private String resourceType;

    /** 文件大小MB */
    private Long fileSize;

    /** 运行日志文件路径 */
    private String logFilePath;

    /** 请求超时秒数 */
    private Long execTimeout;

    /** 自动生成dockerFile文件地址 */
    private String dockerFilePath;

    /** 构建镜像标签 */
    private String imageTag;

    /** 镜像版本 */
    private String imageVersion;

    /** 镜像构建状态（0 = 未构建、1 = 构建中、2 = 构建成功、3 = 构建失败） */
    private String imageBuildStatus;

    /** 镜像构建时间 */
    private Long imageBuildTime;

    /** 镜像构建日志文件地址 */
    private String imageBuildLog;

    /** 容器硬件资源配额JSON，gpu_num/gpu_mem_gb/cpu_core/mem_gb */
    private String resourceLimit;

    /** 容器自定义环境变量，JSON数组格式 */
    private String containerEnv;

    /** 容器额外挂载目录配置，JSON数组格式 */
    private String containerMounts;

    /** 容器暴露端口 */
    private Long containerPorts;

    /** 宿主机端口 */
    private Long mappedHostPort;

    /** 容器运行状态(容器运行状态：0=待启动，1=运行中，2=运行成功，3=运行失败，4=手动停止，5=已销毁) */
    private String containerStatus;

    /** 容器id */
    private String containerId;

    /** 入参JSONSchema定义 */
    private String inputSchema;

    /** 出参JSONSchema定义 */
    private String outputSchema;

    /** 是否有效 */
    private Boolean validFlag;

    /** 删除标志 */
    @TableLogic
    private Boolean delFlag;


}
