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

package io.github.taybct.tool.core.handle;

import io.github.taybct.tool.core.mybatis.util.MybatisOptional;

/**
 * <pre>
 * 查询条件处理器
 * </pre>
 *
 * @author XiJieYin
 * @since 2025/1/14 14:43
 */
public interface QueryConditionHandler<T> {
    /**
     * 查询条件
     *
     * @param condition       任何想传入的
     * @param mybatisOptional 操作选项
     * @return 任何想返回的
     */
    default Object where(Object condition, MybatisOptional<T> mybatisOptional) {
        return condition;
    }

    /**
     * 分页条件
     *
     * @param condition       任何想传入的
     * @param mybatisOptional 操作选项
     * @return 任何想返回的
     */
    default Object page(Object condition, MybatisOptional<T> mybatisOptional) {
        return condition;
    }

    /**
     * 排序条件
     *
     * @param condition       任何想传入的
     * @param mybatisOptional 操作选项
     * @return 任何想返回的
     */
    default Object sort(Object condition, MybatisOptional<T> mybatisOptional) {
        return condition;
    }

}
