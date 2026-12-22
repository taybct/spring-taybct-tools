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

package io.github.taybct.tool.core.mybatis.config;

import com.baomidou.mybatisplus.annotation.DbType;

import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;

/**
 * <pre>
 * JDBC 字段匹配
 * </pre>
 *
 * @author XiJieYin
 * @since 2024/9/7 02:27
 */
public interface IJDBCFieldMapper {
    /**
     * Java 字段转 数据库字段
     *
     * @return 转换之后的类型转换方法匹配
     */
    default ConcurrentHashMap<Class<?>, BiFunction<DbType, Object, String>> j2d() {
        return new ConcurrentHashMap<>();
    }

    /**
     * 数据库字段 转 Java 字段
     *
     * @return 转换之后的类型转换方法匹配
     */
    default ConcurrentHashMap<String, BiFunction<DbType, Object, Class<?>>> d2j() {
        return new ConcurrentHashMap<>();
    }

}
