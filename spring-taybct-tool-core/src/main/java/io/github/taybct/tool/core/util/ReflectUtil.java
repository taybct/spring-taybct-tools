/*
 * Copyright (c) 2025-2026, taybct (https://gitee.com/taybct).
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

import org.springframework.core.MethodParameter;
import org.springframework.core.ParameterNameDiscoverer;

import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/**
 *
 * <pre>
 * 反射工具类
 * </pre>
 *
 * @author XiJieYin
 * @since 2026/12/22 15:20
 */
public class ReflectUtil extends cn.hutool.core.util.ReflectUtil {

    /**
     * 直接读取 {@link Parameter#getName()} 作为参数名。
     * <p>
     * 依赖编译期开启 {@code -parameters}；未开启时 JDK 会返回 {@code arg0}、{@code arg1} 等合成名。
     */
    private static final ParameterNameDiscoverer PARAMETER_NAME_DISCOVERER = new ParameterNameDiscoverer() {
        @Override
        public String[] getParameterNames(Method method) {
            return resolveParameterNames(method);
        }

        @Override
        public String[] getParameterNames(Constructor<?> constructor) {
            return resolveParameterNames(constructor);
        }
    };

    /**
     * 获取方法参数信息
     *
     * @param method         方法
     * @param parameterIndex 参数序号
     * @return {MethodParameter}
     */
    public static MethodParameter getMethodParameter(Method method, int parameterIndex) {
        MethodParameter methodParameter = new MethodParameter(method, parameterIndex);
        methodParameter.initParameterNameDiscovery(PARAMETER_NAME_DISCOVERER);
        return methodParameter;
    }

    /**
     * 解析可执行对象的参数名
     *
     * @param executable 方法或构造器
     * @return 参数名数组，顺序与参数位置一致
     */
    private static String[] resolveParameterNames(Executable executable) {
        Parameter[] parameters = executable.getParameters();
        String[] names = new String[parameters.length];
        for (int index = 0; index < parameters.length; index++) {
            names[index] = parameters[index].getName();
        }
        return names;
    }

}
