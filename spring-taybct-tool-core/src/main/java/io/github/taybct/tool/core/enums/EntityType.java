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

import io.github.taybct.tool.core.annotation.SafeConvert;
import lombok.Getter;

/**
 * 类型转换对象类型，用于 {@linkplain  SafeConvert @SafeConvert }
 *
 * @author xijieyin <br> 2022/8/5 18:24
 * @since 1.0.0
 */
@Getter
public enum EntityType {
    /**
     * 未指定
     */
    NONE,
    /**
     * 实体类
     */
    Entity,
    /**
     * 集合
     */
    Collection,
    /**
     * 分页
     */
    Page
}
