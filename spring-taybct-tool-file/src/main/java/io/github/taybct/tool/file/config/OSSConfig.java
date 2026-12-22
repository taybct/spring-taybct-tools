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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.io.Serial;
import java.io.Serializable;

/**
 * OSS 配置信息
 *
 * @author LiXiaoMing <br> 2021/3/24 15:47
 * @since 1.0.0
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@RefreshScope
@ToString
@ConfigurationProperties(prefix = PropertiesPrefixConstants.FILE + ".oss")
public class OSSConfig implements Serializable {
    @Serial
    private static final long serialVersionUID = -3957844714727833322L;

    /**
     * 代理地址
     */
    private String proxyUrl;
    /**
     * oss 服务端
     */
    private String endpoint;
    /**
     * oss key
     */
    private String accessKeyId;
    /**
     * oss 密钥
     */
    private String accessKeySecret;
    /**
     * 桶
     */
    private String bucketName;

}
