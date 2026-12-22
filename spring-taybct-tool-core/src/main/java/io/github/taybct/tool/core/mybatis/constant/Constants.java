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

package io.github.taybct.tool.core.mybatis.constant;

import com.baomidou.mybatisplus.core.toolkit.StringPool;

import java.io.Serializable;

/**
 * <pre>
 * 常量
 * </pre>
 *
 * @author XiJieYin
 * @since 2024/10/20 14:58
 */
public interface Constants extends StringPool, Serializable {
    /**
     * asc
     */
    String ASC = "asc";
    /**
     * desc
     */
    String DESC = "desc";
    /**
     * mybatis 可选项
     */
    String MYBATIS_OPTIONAL = "mo";
    /**
     * 条件设置的位置 —— 基础（主表查询条件）
     */
    String CONDITION_PLACE_BASIC = "basic";

}
