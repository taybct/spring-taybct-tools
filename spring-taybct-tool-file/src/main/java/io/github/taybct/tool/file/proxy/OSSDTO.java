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

package io.github.taybct.tool.file.proxy;

import io.github.taybct.tool.file.config.OSSConfig;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * OSS 数据传输对象
 *
 * @author xijieyin <br> 2022/8/4 16:29
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class OSSDTO extends OSSConfig {
    @Serial
    private static final long serialVersionUID = 3256280032061302809L;
    /**
     * 文件路径
     */
    private String filePath;
    /**
     * 流(Base64格式)
     */
    private String streamBase64;
    /**
     * 对象名
     */
    private String objectName;
}
