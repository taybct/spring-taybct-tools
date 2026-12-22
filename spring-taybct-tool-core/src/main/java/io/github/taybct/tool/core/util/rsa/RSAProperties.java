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

package io.github.taybct.tool.core.util.rsa;

import io.github.taybct.tool.core.constant.PropertiesPrefixConstants;
import lombok.Data;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author xijieyin <br> 2022/10/12 11:19
 * @since 1.0.5
 */
@Data
@Validated
@ConfigurationProperties(PropertiesPrefixConstants.RSA)
public class RSAProperties implements Serializable {

    @Serial
    private static final long serialVersionUID = -7565250751606396689L;

    /**
     * 证书路径
     */
    private String resource = "rsa.jks";
    /**
     * 生成证书的时候配置的 alias
     */
    private String alias = "rsa";
    /**
     * 生成证书的时候配置的 密码
     */
    @NotBlank(message = "rsa password must not be blank")
    private String password;
    /**
     * 过期检查
     */
    private Boolean expireCheck = true;
    /**
     * 解密对类型
     */
    @Valid
    private Map<String, RSAProperties> type = new ConcurrentHashMap<>();

}
