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

package io.github.taybct.tool.core.constant;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;

/**
 * 从 spring property 里面获取参数
 *
 * @author xijieyin <br> 2022/12/7 9:28
 * @since 2.0.2
 */
@Data
@ConfigurationProperties(prefix = PropertiesPrefixConstants.PARAMS)
@RefreshScope
public class PropertyParams implements Serializable {

    @Serial
    private static final long serialVersionUID = 563981330083199388L;

    private Map<String, Object> map;

}
