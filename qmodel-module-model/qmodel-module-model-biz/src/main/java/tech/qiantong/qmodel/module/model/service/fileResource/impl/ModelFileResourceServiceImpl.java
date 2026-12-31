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

package tech.qiantong.qmodel.module.model.service.fileResource.impl;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipEntry;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.TypeReference;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.transaction.support.TransactionSynchronization;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import javax.annotation.Resource;
import org.springframework.web.multipart.MultipartFile;
import tech.qiantong.qmodel.common.constant.Constants;
import tech.qiantong.qmodel.common.core.page.PageResult;
import tech.qiantong.qmodel.common.utils.ip.IpUtils;
import tech.qiantong.qmodel.common.utils.object.BeanUtils;
import tech.qiantong.qmodel.common.utils.StringUtils;
import tech.qiantong.qmodel.common.utils.SecurityUtils;
import tech.qiantong.qmodel.common.exception.ServiceException;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.qiantong.qmodel.config.PythonConfig;
import tech.qiantong.qmodel.module.model.controller.admin.fileResource.vo.ModelFileResourcePageReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.fileResource.vo.ModelFileResourceRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.fileResource.vo.ModelFileResourceSaveReqVO;
import tech.qiantong.qmodel.module.model.controller.admin.model.vo.ModelRespVO;
import tech.qiantong.qmodel.module.model.controller.admin.model.vo.ModelSaveReqVO;
import tech.qiantong.qmodel.module.model.dal.dataobject.fileResource.ModelFileResourceDO;
import tech.qiantong.qmodel.module.model.dal.dataobject.model.ModelDO;
import tech.qiantong.qmodel.module.model.dal.mapper.fileResource.ModelFileResourceMapper;
import tech.qiantong.qmodel.module.model.enums.*;
import tech.qiantong.qmodel.module.model.service.fileResource.IModelFileResourceService;
import tech.qiantong.qmodel.file.util.FileUploadUtil;
import org.dromara.x.file.storage.core.FileInfo;
import tech.qiantong.qmodel.module.model.service.fileResource.handler.ModelFileResourceDepsCheckHandler;
import tech.qiantong.qmodel.module.model.service.invokeHistory.IModelInvokeHistoryService;
import tech.qiantong.qmodel.module.model.service.model.IModelService;
import tech.qiantong.qmodel.module.model.service.calc.monitor.ProcessResourceMonitor;
import tech.qiantong.qmodel.module.model.service.calc.monitor.ProcessResourceStatsContext;


/**
 * 模型文件部署Service业务层处理
 *
 * @author anivia
 * @date 2026-07-07
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class ModelFileResourceServiceImpl extends ServiceImpl<ModelFileResourceMapper, ModelFileResourceDO> implements IModelFileResourceService {
    @Resource
    private ModelFileResourceMapper modelFileResourceMapper;

    @Resource
    private ModelFileResourceDepsCheckHandler depsCheckHandler;

    @Resource
    private IModelService modelService;

    @Resource
    private PythonConfig pythonConfig;

    @Resource
    private IModelInvokeHistoryService modelInvokeHistoryService;

    @Value("${dromara.x-file-storage.local-plus[0].storage-path:${user.dir}/upload/}")
    private String storagePath;

    @Override
    public PageResult<ModelFileResourceDO> getModelFileResourcePage(ModelFileResourcePageReqVO pageReqVO) {
        return modelFileResourceMapper.selectPage(pageReqVO);
    }

    @Override
    public Long createModelFileResource(ModelFileResourceSaveReqVO createReqVO) {
        ModelFileResourceDO dictType = BeanUtils.toBean(createReqVO, ModelFileResourceDO.class);
        dictType.setImageBuildStatus(ImageBuildStatusEnum.UNCHECKED.getStatus());
        modelFileResourceMapper.insert(dictType);
        final Long fileResourceId = dictType.getId();
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                depsCheckHandler.checkDependencies(fileResourceId);
            }
        });
        return dictType.getId();
    }

    @Override
    public int updateModelFileResource(ModelFileResourceSaveReqVO updateReqVO) {
        ModelFileResourceDO updateObj = BeanUtils.toBean(updateReqVO, ModelFileResourceDO.class);
        int result = modelFileResourceMapper.updateById(updateObj);
        if (result > 0 && updateObj.getId() != null) {
            final Long fileResourceId = updateObj.getId();
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    depsCheckHandler.checkDependencies(fileResourceId);
                }
            });
        }
        return result;
    }

    @Override
    public int removeModelFileResource(Collection<Long> idList) {
        // 批量删除模型文件部署
        return modelFileResourceMapper.deleteBatchIds(idList);
    }

    @Override
    public ModelFileResourceDO getModelFileResourceById(Long id) {
        return modelFileResourceMapper.selectById(id);
    }

    @Override
    public List<ModelFileResourceDO> getModelFileResourceList() {
        return modelFileResourceMapper.selectList();
    }

    @Override
    public Map<Long, ModelFileResourceDO> getModelFileResourceMap() {
        List<ModelFileResourceDO> modelFileResourceList = modelFileResourceMapper.selectList();
        return modelFileResourceList.stream()
                .collect(Collectors.toMap(
                        ModelFileResourceDO::getId,
                        modelFileResourceDO -> modelFileResourceDO,
                        // 保留已存在的值
                        (existing, replacement) -> existing
                ));
    }


    /**
     * 导入模型文件部署数据
     *
     * @param importExcelList 模型文件部署数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importModelFileResource(List<ModelFileResourceRespVO> importExcelList, boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(importExcelList) || importExcelList.isEmpty()) {
            throw new ServiceException("导入数据不能为空！");
        }

        int successNum = 0;
        int failureNum = 0;
        List<String> successMessages = new ArrayList<>();
        List<String> failureMessages = new ArrayList<>();

        for (ModelFileResourceRespVO respVO : importExcelList) {
            try {
                ModelFileResourceDO modelFileResourceDO = BeanUtils.toBean(respVO, ModelFileResourceDO.class);
                Long modelFileResourceId = respVO.getId();
                if (isUpdateSupport) {
                    if (modelFileResourceId != null) {
                        ModelFileResourceDO existingModelFileResource = modelFileResourceMapper.selectById(modelFileResourceId);
                        if (existingModelFileResource != null) {
                            modelFileResourceMapper.updateById(modelFileResourceDO);
                            successNum++;
                            successMessages.add("数据更新成功，ID为 " + modelFileResourceId + " 的模型文件部署记录。");
                        } else {
                            failureNum++;
                            failureMessages.add("数据更新失败，ID为 " + modelFileResourceId + " 的模型文件部署记录不存在。");
                        }
                    } else {
                        failureNum++;
                        failureMessages.add("数据更新失败，某条记录的ID不存在。");
                    }
                } else {
                    QueryWrapper<ModelFileResourceDO> queryWrapper = new QueryWrapper<>();
                    queryWrapper.eq("id", modelFileResourceId);
                    ModelFileResourceDO existingModelFileResource = modelFileResourceMapper.selectOne(queryWrapper);
                    if (existingModelFileResource == null) {
                        modelFileResourceMapper.insert(modelFileResourceDO);
                        successNum++;
                        successMessages.add("数据插入成功，ID为 " + modelFileResourceId + " 的模型文件部署记录。");
                    } else {
                        failureNum++;
                        failureMessages.add("数据插入失败，ID为 " + modelFileResourceId + " 的模型文件部署记录已存在。");
                    }
                }
            } catch (Exception e) {
                failureNum++;
                String errorMsg = "数据导入失败，错误信息：" + e.getMessage();
                failureMessages.add(errorMsg);
                log.error(errorMsg, e);
            }
        }
        StringBuilder resultMsg = new StringBuilder();
        if (failureNum > 0) {
            resultMsg.append("很抱歉，导入失败！共 ").append(failureNum).append(" 条数据格式不正确，错误如下：");
            resultMsg.append("<br/>").append(String.join("<br/>", failureMessages));
            throw new ServiceException(resultMsg.toString());
        } else {
            resultMsg.append("恭喜您，数据已全部导入成功！共 ").append(successNum).append(" 条。");
        }
        return resultMsg.toString();
    }

    /**
     * 检测上传的ZIP文件是否符合模型文件部署的要求
     * @param file 上传的ZIP文件
     * @return 检测结果
     */
    @Override
    public Map<String, Object> checkZipFile(MultipartFile file) {


        Map<String, Object> result = new HashMap<>();
        List<String> errors = new ArrayList<>();
        boolean pass = true;

        String fileName = file.getOriginalFilename();
        result.put("fileName", fileName);
        if (fileName == null || !fileName.toLowerCase().endsWith(".zip")) {
            errors.add("文件类型错误，仅支持ZIP格式");
            result.put("pass", false);
            result.put("errors", errors);
            return result;
        }

        boolean hasMainPy = false;
        boolean hasRequirementsTxt = false;
        boolean hasPredictFunction = false;
        ZipInputStream zipInputStream = null;

        try {
            InputStream inputStream = file.getInputStream();
            zipInputStream = new ZipInputStream(inputStream);
            ZipEntry entry;
            Pattern predictPattern = Pattern.compile("\\s*def\\s+predict\\s*\\(");

            while ((entry = zipInputStream.getNextEntry()) != null) {
                String entryName = entry.getName();
                if (!entry.isDirectory()) {
                    if (entryName.endsWith("main.py")) {
                        hasMainPy = true;

                        // 使用 ByteArrayOutputStream 完整读取文件内容
                        ByteArrayOutputStream baos = new ByteArrayOutputStream();
                        byte[] buffer = new byte[8192];
                        int len;
                        while ((len = zipInputStream.read(buffer)) != -1) {
                            baos.write(buffer, 0, len);
                        }
                        byte[] content = baos.toByteArray();
                        String contentStr = new String(content, StandardCharsets.UTF_8);

                        // 正则检查 predict 函数
                        if (predictPattern.matcher(contentStr).find()) {
                            hasPredictFunction = true;
                        }
                    } else if (entryName.endsWith("requirements.txt")) {
                        hasRequirementsTxt = true;
                    }
                }
            }
        } catch (Exception e) {
            log.error("检测ZIP文件失败", e);
            errors.add("ZIP文件解析失败：" + e.getMessage());
            pass = false;
        } finally {
            if (zipInputStream != null) {
                try {
                    zipInputStream.close();
                } catch (Exception e) {
                    log.error("关闭ZipInputStream失败", e);
                }
            }
        }

        if (!hasMainPy) {
            errors.add("压缩包内缺少main.py文件");
            pass = false;
        }
        if (!hasRequirementsTxt) {
            errors.add("压缩包内缺少requirements.txt文件");
            pass = false;
        }
        if (hasMainPy && !hasPredictFunction) {
            errors.add("main.py中缺少predict函数定义");
            pass = false;
        }

        result.put("pass", pass);
        result.put("errors", errors);
        result.put("mainPy", hasMainPy);
        result.put("requirementsTxt", hasRequirementsTxt);
        result.put("predictFunction", hasPredictFunction);

        if (pass) {
            try {
                FileInfo fileInfo = FileUploadUtil.upload(file, "temp/");
                if (fileInfo != null) {
                    String relativePath = fileInfo.getPath() + fileInfo.getFilename();
                    result.put("filePath", relativePath);
                    log.debug("文件校验通过并上传到临时目录: {}", relativePath);
                } else {
                    errors.add("文件上传失败");
                    result.put("pass", false);
                }
            } catch (Exception e) {
                log.error("上传文件到临时目录失败", e);
                errors.add("文件上传失败：" + e.getMessage());
                result.put("pass", false);
            }
        }

        return result;
    }


    @Override
    public void triggerDepsCheck(Long fileResourceId) {
        depsCheckHandler.checkDependencies(fileResourceId);
    }

    /**
     * 获取模型文件部署环境信息
     *
     * @param filePath 模型文件路径
     * @return 环境信息Map，包含pythonVersion(Python版本)、requirements(requirements.txt)
     */
    @Override
    public Map<String, Object> getBuildEnvInfo(String filePath) {
        Map<String, Object> result = new HashMap<>();
        List<String> requirements = new ArrayList<>();

        String storagePath = System.getProperty("user.dir") + "/upload/";
        String fullPath = storagePath + filePath;

        try (InputStream is = Files.newInputStream(Paths.get(fullPath));
             ZipInputStream zis = new ZipInputStream(is, StandardCharsets.UTF_8)) {

            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (!entry.isDirectory() && entry.getName().endsWith("requirements.txt")) {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(zis, StandardCharsets.UTF_8));
                    String line;
                    while ((line = reader.readLine()) != null) {
                        line = line.trim();
                        if (!line.isEmpty() && !line.startsWith("#")) {
                            requirements.add(line);
                        }
                    }
                    reader.close();
                    break;
                }
            }
        } catch (Exception e) {
            log.error("读取requirements.txt失败", e);
        }

        result.put("pythonVersion", pythonConfig.getVersion());
        result.put("requirements", requirements);
        return result;
    }

    @Override
    public void saveFileResourceFromModel(ModelFileResourceSaveReqVO saveReqVO, Long modelId) {
        if (StringUtils.isEmpty(saveReqVO.getFilePath())) {
            log.warn("文件路径为空，跳过文件资源保存，modelId: {}", modelId);
            return;
        }

        ModelFileResourceDO fileResourceDO = new ModelFileResourceDO();
        fileResourceDO.setModelId(modelId);
        fileResourceDO.setFileName(saveReqVO.getFileName());
        fileResourceDO.setFilePath(saveReqVO.getFilePath());
        fileResourceDO.setFileSize(saveReqVO.getFileSize());
        fileResourceDO.setScriptName(StringUtils.isNotEmpty(saveReqVO.getScriptName()) ? saveReqVO.getScriptName() : "main.py");
        fileResourceDO.setResourceType(StringUtils.isNotEmpty(saveReqVO.getResourceType()) ? saveReqVO.getResourceType() : ResourceTypeEnum.PYTHON_SCRIPT.getType());
        fileResourceDO.setModelVersion(saveReqVO.getModelVersion());
        fileResourceDO.setInputSchema(saveReqVO.getInputSchema());
        fileResourceDO.setOutputSchema(saveReqVO.getOutputSchema());
        fileResourceDO.setImageBuildStatus(ImageBuildStatusEnum.CHECKING.getStatus());
        fileResourceDO.setValidFlag(true);

        if (saveReqVO.getId() != null) {
            // 传入了 id：视为更新已有文件资源
            fileResourceDO.setId(saveReqVO.getId());
            modelFileResourceMapper.updateById(fileResourceDO);
            log.info("更新文件资源成功，fileResourceId: {}", saveReqVO.getId());

            final Long fileResourceId = saveReqVO.getId();
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    depsCheckHandler.checkDependencies(fileResourceId);
                }
            });
        } else {
            // 未传 id：新建文件资源
            modelFileResourceMapper.insert(fileResourceDO);
            Long fileResourceId = fileResourceDO.getId();
            log.info("创建文件资源成功，fileResourceId: {}", fileResourceId);

            final Long finalFileResourceId = fileResourceId;
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    depsCheckHandler.checkDependencies(finalFileResourceId);
                }
            });
        }
    }

    /**
     * 文件路径解析方法：把文件访问地址还原为本地存储路径
     *
     * <p>计算任务在异步/调度线程中执行，线程上不存在 HTTP 请求上下文，
     * 不能再用 serverConfig.getUrl() 取当前域名做前缀比对（会直接抛 NullPointerException），
     * 因此改为按 {@link Constants#RESOURCE_PREFIX} 标记定位相对路径，与请求无关。</p>
     *
     * @param filePath 参数值，可能是文件访问地址、本地绝对路径或普通值
     * @return 可直接交给 Python 脚本使用的路径；无法识别时原样返回
     */
    private String resolveFilePath(String filePath) {
        if (StringUtils.isBlank(filePath)) {
            return filePath;
        }
        filePath = filePath.trim();

        // 1. 文件访问地址（如 http://host:port/profile/2026/11/main.py）还原为本地存储路径
        String relativePath = StringUtils.substringAfter(filePath, Constants.RESOURCE_PREFIX + "/");
        if (StringUtils.isNotBlank(relativePath)) {
            File file = new File(buildLocalStoragePath(relativePath));
            if (file.exists()) {
                return file.getAbsolutePath();
            }
        }

        // 2. 直接作为本地路径处理
        File file = new File(filePath);
        if (file.exists()) {
            return filePath;
        }

        // 3. 如果都不存在，保持原路径不变（Python脚本可能会处理）
        return filePath;
    }

    /**
     * 拼接本地存储绝对路径，兼容 storagePath 结尾缺少分隔符的配置
     *
     * @param relativePath 相对存储根目录的路径
     * @return 本地存储绝对路径
     */
    private String buildLocalStoragePath(String relativePath) {
        String base = storagePath;
        if (!base.endsWith("/") && !base.endsWith("\\")) {
            base = base + "/";
        }
        String path = relativePath.startsWith("/") ? relativePath.substring(1) : relativePath;
        return base + path;
    }

    @Override
    public Object runModelScript(Long modelId, String modelVersion, Map<String, Object> inputParam) {
        Date startTime = new Date();
        String clientIp = getSafeClientIp();
        Long userId = 1L;
        String username = "system";
        try {
            userId = SecurityUtils.getUserId();
            username = SecurityUtils.getUsername();
        } catch (Exception e) {
            // ignore, fallback to system
        }
        if (inputParam == null) {
            inputParam = new HashMap<>();
        }
        ModelRespVO modelInfo = modelService.getModelById(modelId);
        if (Objects.isNull(modelVersion)){
            modelVersion =  modelInfo.getVersion();
        }

        // 先清掉线程里上次残留的监控数据（防止线程池复用污染）
        ProcessResourceStatsContext.clear();
        LambdaQueryWrapper<ModelFileResourceDO> queryWrapper = Wrappers.lambdaQuery(ModelFileResourceDO.class)
                .eq(ModelFileResourceDO::getModelId, modelId)
                .eq(ModelFileResourceDO::getModelVersion, modelVersion)
                .eq(ModelFileResourceDO::getDelFlag, 0)
                .last("LIMIT 1");
        ModelFileResourceDO fileResourceDO = modelFileResourceMapper.selectOne(queryWrapper);

        if (modelInfo == null) {
            throw new ServiceException("模型不存在，modelId: " + modelId);
        }

        if (fileResourceDO == null) {
            throw new ServiceException("模型文件资源不存在，modelId: " + modelId);
        }

        String scriptPath = fileResourceDO.getDockerFilePath();
        if (scriptPath == null || scriptPath.isEmpty()) {
            throw new ServiceException("脚本路径为空，modelId: " + modelId);
        }

        String buildStatus = fileResourceDO.getImageBuildStatus();
        if (!ImageBuildStatusEnum.SUCCESS.getStatus().equals(buildStatus)) {
            throw new ServiceException("模型构建状态异常，当前状态: " + buildStatus + "，请等待构建完成后再执行");
        }

        File scriptFile = new File(scriptPath);
        if (!scriptFile.exists()) {
            throw new ServiceException("脚本文件不存在: " + scriptPath);
        }

        File workDir = scriptFile.getParentFile();
        String scriptName = scriptFile.getName();

        Map<String, Object> processedParam = new HashMap<>();
        for (Map.Entry<String, Object> entry : inputParam.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            if (value instanceof Boolean) {
                // 布尔值保持原类型，避免 Python 脚本收到字符串 "true"/"false"
                processedParam.put(key, value);
            } else if (value != null) {
                String strValue = String.valueOf(value);
                String resolvedPath = resolveFilePath(strValue);
                processedParam.put(key, resolvedPath);
            } else {
                processedParam.put(key, value);
            }
        }

        String pythonCmd = getPythonCommand();
        String paramJson = JSON.toJSONString(processedParam);

        log.debug("开始执行模型脚本，modelId: {}, scriptPath: {}, workDir: {}", modelId, scriptPath, workDir.getAbsolutePath());

        // ========== 新增：进程资源监控 ==========
        ProcessResourceMonitor monitor = null;
        // 用于 finally 中判断是否正常完成（在 return/throw 前更新）
        boolean completedNormally = false;

        try {
            ProcessBuilder pb = new ProcessBuilder(pythonCmd, scriptName);
            pb.directory(workDir);
            pb.redirectErrorStream(true);

            Map<String, String> env = pb.environment();
            env.put("PYTHONIOENCODING", "utf-8");
            String osName = System.getProperty("os.name").toLowerCase();
            if (!osName.contains("win")) {
                env.put("LANG", "en_US.UTF-8");
            }

            Process process = pb.start();

            // ========== 新增：启动资源监控 ==========
            monitor = new ProcessResourceMonitor(1000);
            monitor.startMonitoring(process);
            log.debug("已启动进程资源监控，PID={}", monitor.getPid());

            try (OutputStream os = process.getOutputStream()) {
                os.write(paramJson.getBytes(StandardCharsets.UTF_8));
                os.flush();
            }

            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");
                }
            }

            Long timeout = fileResourceDO.getExecTimeout();
            if (timeout == null || timeout <= 0) {
                timeout = 300L;
            }

            boolean waitCompleted = process.waitFor(timeout, TimeUnit.SECONDS);

            if (!waitCompleted) {
                process.destroyForcibly();
                throw new ServiceException("脚本执行超时，超时时间: " + timeout + "秒");
            }

            int exitCode = process.exitValue();
            if (exitCode != 0) {
                throw new ServiceException("Python脚本异常退出，退出码：" + exitCode + "，输出日志：" + output);
            }

            log.debug("模型脚本执行成功，modelId: {}", modelId);
            Object result;
            try {
                result = JSON.parse(output.toString().trim());
            } catch (Exception e) {
                result = output.toString().trim();
            }

            // ========== 新增：获取监控统计结果（成功分支） ==========
            completedNormally = true;
            if (monitor != null) {
                ProcessResourceMonitor.ProcessStats stats = monitor.getStats(true);
                log.info("进程资源统计: PID={}, 耗时={}ms, 平均CPU={}%, 峰值CPU={}%, 平均内存={}KB, 峰值内存={}KB",
                        stats.getPid(),
                        stats.getDurationMs(),
                        String.format("%.2f", stats.getAvgCpuUsagePercent()),
                        String.format("%.2f", stats.getMaxCpuUsagePercent()),
                        stats.getAvgMemoryKb(),
                        stats.getMaxMemoryKb());
                // 通过 ThreadLocal 透传到外层（PythonExecutionEngine）
                ProcessResourceStatsContext.set(stats);
            }

            Date endTime = new Date();
            modelInvokeHistoryService.saveInvokeLogAsync(modelId, modelInfo.getName(),modelVersion, InvokeTypeEnum.PYTHON.getType(),
                    paramJson, JSON.toJSONString(result), InvokeStatusEnum.SUCCESS.getStatus(), null,
                    endTime.getTime() - startTime.getTime(), startTime, endTime, clientIp, userId, username);

            return result;
        } catch (ServiceException e) {
            // ========== 修正：先停止监控，再取数据 ==========
            if (monitor != null) {
                try {
                    monitor.stopMonitoring();
                } catch (Exception ex) {
                    log.warn("停止进程监控失败: {}", ex.getMessage());
                }
                ProcessResourceMonitor.ProcessStats stats = monitor.getStats(false);
                log.warn("进程异常退出（ServiceException），资源统计: 耗时={}ms, 峰值内存={}KB",
                        stats.getDurationMs(), stats.getMaxMemoryKb());
                ProcessResourceStatsContext.set(stats);
            }

            Date endTime = new Date();
            modelInvokeHistoryService.saveInvokeLogAsync(modelId, modelInfo.getName(), modelVersion, InvokeTypeEnum.PYTHON.getType(),
                    paramJson, null, InvokeStatusEnum.FAILED.getStatus(), e.getMessage(),
                    endTime.getTime() - startTime.getTime(), startTime, endTime, clientIp, userId, username);
            throw e;
        } catch (Exception e) {
            // ========== 修正：先停止监控，再取数据 ==========
            if (monitor != null) {
                try {
                    monitor.stopMonitoring();
                } catch (Exception ex) {
                    log.warn("停止进程监控失败: {}", ex.getMessage());
                }
                ProcessResourceMonitor.ProcessStats stats = monitor.getStats(false);
                log.warn("进程执行异常（Exception），资源统计: 耗时={}ms, 峰值内存={}KB",
                        stats.getDurationMs(), stats.getMaxMemoryKb());
                ProcessResourceStatsContext.set(stats);
            }

            Date endTime = new Date();
            modelInvokeHistoryService.saveInvokeLogAsync(modelId, modelInfo.getName(), modelVersion, InvokeTypeEnum.PYTHON.getType(),
                    paramJson, null, InvokeStatusEnum.FAILED.getStatus(), e.getMessage(),
                    endTime.getTime() - startTime.getTime(), startTime, endTime, clientIp, userId, username);
            log.error("执行模型脚本失败，modelId: {}", modelId, e);
            throw new ServiceException("执行模型脚本失败：" + e.getMessage());
        } finally {
            // 确保在所有路径（正常、异常、超时）的最后停止监控
            if (monitor != null) {
                try {
                    monitor.stopMonitoring();
                    // 获取最终统计数据并存入 ThreadLocal
                    ProcessResourceMonitor.ProcessStats stats = monitor.getStats(completedNormally);
                    ProcessResourceStatsContext.set(stats);

                    if (completedNormally) {
                        log.info("进程资源统计: PID={}, 耗时={}ms, 平均CPU={}%, 峰值CPU={}%, 平均内存={}KB, 峰值内存={}KB",
                                stats.getPid(), stats.getDurationMs(),
                                String.format("%.2f", stats.getAvgCpuUsagePercent()),
                                String.format("%.2f", stats.getMaxCpuUsagePercent()),
                                stats.getAvgMemoryKb(), stats.getMaxMemoryKb());
                    } else {
                        log.warn("进程异常退出，资源统计: 耗时={}ms, 峰值内存={}KB",
                                stats.getDurationMs(), stats.getMaxMemoryKb());
                    }
                } catch (Exception ex) {
                    log.warn("停止进程监控或获取最终统计数据失败: {}", ex.getMessage());
                }
            }
        }
    }

    private String getPythonCommand() {
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.contains("win")) {
            return "python";
        } else {
            return "python3";
        }
    }

    /**
     * 安全获取客户端 IP（异步线程兼容：异步消费者线程中 IpUtils 取不到 Request，fallback 到 system）
     */
    private String getSafeClientIp() {
        try {
            return IpUtils.getIpAddr();
        } catch (Exception e) {
            return "system";
        }
    }

    @Override
    public Object runModelScript(Long modelId,String modelVersion, String paramsJson, String fileKeys, List<MultipartFile> files) {
        Map<String, Object> inputParam = new HashMap<>();

        if (StringUtils.isNotBlank(paramsJson)) {
            try {
                inputParam = JSON.parseObject(paramsJson, new TypeReference<Map<String, Object>>() {});
            } catch (Exception e) {
                log.error("参数解析失败: {}", paramsJson, e);
                throw new ServiceException("参数解析失败: " + e.getMessage());
            }
        }

        if (files != null && !files.isEmpty()) {
            List<String> keyList = new ArrayList<>();
            if (StringUtils.isNotBlank(fileKeys)) {
                keyList = Arrays.asList(fileKeys.split(","));
            }

            for (int i = 0; i < files.size(); i++) {
                MultipartFile file = files.get(i);
                String filePath = saveFileToTemp(file);
                String key = (i < keyList.size()) ? keyList.get(i).trim() : file.getOriginalFilename();
                inputParam.put(key, filePath);
            }
        }

        return runModelScript(modelId, modelVersion, inputParam);
    }

    @Override
    public String saveFileToTemp(MultipartFile file) {
        try {
            String tempDir = System.getProperty("user.dir") + "/upload/temp/script/";
            File dir = new File(tempDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File destFile = new File(tempDir + fileName);
            file.transferTo(destFile);
            String filePath = destFile.getAbsolutePath();
            log.info("文件保存到临时目录成功: {}", filePath);
            return filePath;
        } catch (Exception e) {
            log.error("文件保存失败", e);
            throw new ServiceException("文件保存失败: " + e.getMessage());
        }
    }

    @Override
    public Map<String, Object> uploadParamFile(MultipartFile file, Long modelId) {
        String basePath = "temp/extract/" + modelId + "/tempParamFile/";

        FileInfo fileInfo = FileUploadUtil.upload(file, basePath);

        String fullPath = fileInfo.getPath();
        String modelDirPrefix = "temp/extract/" + modelId + "/";

        String relativePathPart = fullPath.replace(modelDirPrefix, "");
        String relativePath = "." + File.separator + relativePathPart + fileInfo.getFilename();

        Map<String, Object> result = new HashMap<>();
        result.put("relativePath", relativePath);
        result.put("filename", fileInfo.getFilename());

        log.info("模型参数文件上传成功，modelId: {}, relativePath: {}", modelId, relativePath);
        return result;
    }

    /**
     * 根据模型ID和版本号获取模型文件资源
     *
     * @param modelId 模型ID
     * @param version 版本号
     * @return 模型文件资源
     */
    @Override
    public ModelFileResourceDO getByModel(Long modelId, String version) {
        LambdaQueryWrapper<ModelFileResourceDO> queryWrapper = Wrappers.lambdaQuery(ModelFileResourceDO.class)
                .eq(ModelFileResourceDO::getModelId, modelId)
                .eq(ModelFileResourceDO::getModelVersion, version);
        return super.getOne(queryWrapper);
    }
}
