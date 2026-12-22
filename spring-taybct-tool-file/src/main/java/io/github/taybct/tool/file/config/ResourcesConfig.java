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

import jakarta.annotation.Resource;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

/**
 * 通用映射配置，主要用于，本地存储文件来管理文件时，需要把文件映射出去请求，出于安全考虑，虽然提供了这样的功能，但是不建议使用这样的方式
 *
 * @author xijieyin <br> 2022/8/4 16:17
 * @since 1.0.0
 */
@AutoConfiguration
public class ResourcesConfig implements WebMvcConfigurer {

    @Resource
    LocalConfig localConfig;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        /* 本地文件上传路径 */
        registry.addResourceHandler(localConfig.getLocalFilePrefix() + "/**")
                .addResourceLocations("file:" + localConfig.getLocalFilePath() + File.separator);
    }

}
