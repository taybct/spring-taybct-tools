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

import org.springframework.core.MethodParameter;
import org.springframework.core.ParameterNameDiscoverer;
import org.springframework.core.StandardReflectionParameterNameDiscoverer;
import org.springframework.core.annotation.SynthesizingMethodParameter;

import java.lang.reflect.Method;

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
     * 从反射参数元数据读取参数名，需要编译期开启 {@code -parameters}
     */
    private static final ParameterNameDiscoverer PARAMETER_NAME_DISCOVERER = new StandardReflectionParameterNameDiscoverer();

    /**
     * 获取方法参数信息
     *
     * @param method         方法
     * @param parameterIndex 参数序号
     * @return {MethodParameter}
     */
    public static MethodParameter getMethodParameter(Method method, int parameterIndex) {
        return new ParameterInfo(method, parameterIndex);
    }

    /**
     * 支持合成注解并自动完成参数名发现的参数描述
     */
    private static final class ParameterInfo extends SynthesizingMethodParameter {

        private ParameterInfo(Method method, int parameterIndex) {
            super(method, parameterIndex);
            initParameterNameDiscovery(PARAMETER_NAME_DISCOVERER);
        }
    }

}
