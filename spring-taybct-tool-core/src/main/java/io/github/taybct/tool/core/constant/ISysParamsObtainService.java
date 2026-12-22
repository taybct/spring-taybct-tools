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

import cn.hutool.core.convert.Convert;

import java.util.Optional;

/**
 * 系统参数获取接口
 *
 * @author xijieyin <br> 2022/12/6 16:52
 * @since 2.0.2
 */
public interface ISysParamsObtainService {


    /**
     * 获取参数对象
     *
     * @param key 键
     * @return 值
     */
    Object getObject(String key);

    /**
     * 获取参数对象
     *
     * @param key    键
     * @param tClass 目标类型
     * @return 值
     */
    default <T> T getObject(String key, Class<T> tClass) {
        return getObject(key, tClass, null);
    }

    /**
     * 获取参数对象
     *
     * @param key          键
     * @param tClass       目标类型
     * @param defaultValue 默认值
     * @return 值
     */
    default <T> T getObject(String key, Class<T> tClass, T defaultValue) {
        return Optional.ofNullable(getObject(key))
                .map(o -> Convert.convert(tClass, o, defaultValue))
                .orElse(defaultValue);
    }

    /**
     * 获取系统参数
     *
     * @param key 键
     * @return String 值
     */
    default String get(String key) {
        return get(key, null);
    }

    /**
     * 获取系统参数
     *
     * @param key          键
     * @param defaultValue 默认值
     * @return String 值
     */
    default String get(String key, String defaultValue) {
        return getObject(key, String.class, defaultValue);
    }

}
