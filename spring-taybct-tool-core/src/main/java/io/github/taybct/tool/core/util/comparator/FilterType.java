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

package io.github.taybct.tool.core.util.comparator;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 过滤类型
 */
@AllArgsConstructor
@Getter
public enum FilterType {
    /**
     * 值等于
     */
    EQ,
    /**
     * 值不等于
     */
    NE,
    /**
     * 小于
     */
    LT,
    /**
     * 大于
     */
    GT,
    /**
     * 小于等于
     */
    LE,
    /**
     * 大于等于
     */
    GE,
    /**
     * 区间（可以是数字或者是日期）
     */
    RANGE,
    /**
     * 模糊包含
     */
    LIKE,
    /**
     * 不包含
     */
    NOT_LIKE,
    /**
     * 以什么开始
     */
    RIGHT_LIKE,
    /**
     * 以什么结束
     */
    LEFT_LIKE,
    /**
     * 是空
     */
    IS_NULL,
    /**
     * 不是空
     */
    IS_NOT_NULL,
    /**
     * 正则匹配
     */
    REGEX,
    /**
     * 在集合
     */
    IN,
}
