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

/**
 * 类工具类
 *
 * @author xijieyin <br> 2022/8/5 19:17
 * @since 1.0.0
 */
public class ClassUtil extends org.springframework.util.ClassUtils {

    /**
     * 创建实例
     *
     * @param clazz 类
     * @param <E>   泛型标记
     * @return 实例
     */
    public static <E> E createInstance(Class<E> clazz){
        try {
            var cons = clazz.getDeclaredConstructor();
            cons.trySetAccessible();
            return cons.newInstance();
        } catch (ReflectiveOperationException e) {
            // JDK 21 可以统一捕获反射异常
            throw new RuntimeException(e);
        }
    }

    /**
     * 创建实例
     *
     * @param clazz 类
     * @param <E>   泛型标记
     * @return 创建的实例
     */
    public static <E> E createInstanceWithSpring(Class<E> clazz){
        if (SpringUtil.getContext() != null) {
            return SpringUtil.getContext().getAutowireCapableBeanFactory()
                    .createBean(clazz);
        }
        return createInstance(clazz);
    }

}
