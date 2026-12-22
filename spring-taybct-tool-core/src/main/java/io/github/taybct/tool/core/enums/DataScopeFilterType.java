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

package io.github.taybct.tool.core.enums;

import lombok.Getter;

/**
 * 数据权限过滤类型
 *
 * @author XiJieYin <br> 2023/6/20 18:07
 */
@Getter
public enum DataScopeFilterType {
    /**
     * 按用户
     */
    USER,
    /**
     * 按角色
     */
    ROLE,
    /**
     * 一起过滤取合集
     */
    BOTH
}
