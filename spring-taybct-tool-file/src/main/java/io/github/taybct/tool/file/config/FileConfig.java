/*
 * Copyright (c) 2025-2026, taybct (https://github.com/taybct).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.taybct.tool.file.config;

import io.github.taybct.tool.core.constant.PropertiesPrefixConstants;
import io.github.taybct.tool.file.enums.FileCompressionOption;
import io.github.taybct.tool.file.service.IFileService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.util.HashMap;
import java.util.Map;

/**
 * 对象存储配置
 *
 * @author xijieyin <br> 2022/8/4 16:12
 * @since 1.0.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@RefreshScope
@ConfigurationProperties(prefix = PropertiesPrefixConstants.FILE)
public class FileConfig {

    /**
     * 是否启用
     */
    private Boolean enable = true;
    /**
     * 文件服务器类型
     */
    private String type;
    /**
     * 文件服务处理实现类型
     */
    private Class<? extends IFileService> clazz;
    /**
     * 文件类型配置
     */
    private Map<String, String> fileContentType = new HashMap<>();
    /**
     * 文件压缩选项
     */
    private FileCompressionOption zipOption = FileCompressionOption.NONE;
    /**
     * 如果文件大小超过此值则进行压缩
     */
    private Long zipMinSize = 1024 * 1024L;
    /**
     * 文件压缩临时路径
     */
    private String zipTempPath = "temp/uploadPath/zip";

}
