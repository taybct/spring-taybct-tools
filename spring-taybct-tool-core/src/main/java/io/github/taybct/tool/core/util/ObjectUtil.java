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

package io.github.taybct.tool.core.util;


import org.apache.commons.lang3.ObjectUtils;

/**
 * 对象工具类
 *
 * @author xijieyin <br> 2022/8/5 19:48
 * @since 1.0.0
 */
public class ObjectUtil extends ObjectUtils {

    /**
     * 获取值，如果值为空就返回默认值
     *
     * @param value        值
     * @param defaultValue 默认值
     * @return T
     * @author xijieyin <br> 2022/8/5 19:48
     * @since 1.0.0
     */
    public static <T> T getValue(T value, T defaultValue) {
        if (isEmpty(value)) {
            return defaultValue;
        }
        return value;
    }

}
