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

package io.github.taybct.tool.core.annotation;

import java.lang.annotation.*;

/**
 * 表字段逻辑处理注解（逻辑删除且，且有唯一索引限制）
 *
 * @author XiJieYin
 */
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited                          //允许子类继承
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
public @interface TableLogicUnique {

    /**
     * 数据库表字段名
     */
    String columnName() default "unique_key";

    /**
     * 用于标识唯一逻辑删除的字段
     */
    String value() default "uniqueKey";


}
