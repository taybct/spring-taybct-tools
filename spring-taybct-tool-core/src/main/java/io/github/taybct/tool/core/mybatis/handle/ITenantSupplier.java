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

package io.github.taybct.tool.core.mybatis.handle;

import io.github.taybct.tool.core.exception.def.BaseException;

import java.util.Collections;
import java.util.Set;

/**
 * 租户 id 提供者
 *
 * @author xijieyin <br> 2022/8/4 17:59
 * @since 1.0.0
 */
public interface ITenantSupplier {
    /**
     * 是否开启多租户
     *
     * @return boolean
     * @author xijieyin <br> 2022/8/26 9:18
     * @since 1.0.2
     */
    default Boolean getEnable() {
        return false;
    }

    /**
     * 提供获取租户 id 的方式
     *
     * @return String
     * @author xijieyin <br> 2022/8/4 18:00
     * @since 1.0.0
     */
    default String getTenantId() {
        throw new BaseException("can not find a default tenant id.");
    }

    /**
     * 获取租户表
     *
     * @return {@code Set<String>}
     * @author xijieyin <br> 2022/8/4 18:00
     * @since 1.0.0
     */
    default Set<String> getTenantTables() {
        return Collections.emptySet();
    }

    /**
     * 获取用于区分租户的字段
     *
     * @return String
     * @author xijieyin <br> 2022/8/4 18:00
     * @since 1.0.0
     */
    default String getTenantIdColumn() {
        return "tenant_id";
    }
}
