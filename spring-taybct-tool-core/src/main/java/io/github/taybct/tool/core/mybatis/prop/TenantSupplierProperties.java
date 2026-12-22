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

package io.github.taybct.tool.core.mybatis.prop;

import io.github.taybct.tool.core.constant.PropertiesPrefixConstants;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Collections;
import java.util.Set;

/**
 * 租户配置
 *
 * @author XiJieYin <br> 2024/5/16 9:24
 */
@ConfigurationProperties(PropertiesPrefixConstants.TENANT)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TenantSupplierProperties {

    /**
     * 租户表
     */
    private Set<String> tenantTables = Collections.emptySet();
    /**
     * 租户 id 字段
     */
    private String tenantIdColumn = "tenant_id";
    /**
     * 是否开启租户模式
     *
     * @since 1.0.2
     */
    private Boolean enable = false;

}
