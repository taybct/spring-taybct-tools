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

import io.github.taybct.tool.core.constant.OperateType;

import java.lang.annotation.*;

/**
 * 加上这个注解，就会把需要写入日志记录的请求操作信息记录入数据库
 * ，一般是用在 Controller 的方法上
 *
 * @author xijieyin <br> 2022/8/5 13:34
 * @since 1.0.0
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Inherited                          //允许子类继承
public @interface ApiLog {

    /**
     * 模块名
     */
    String title() default "";

    /**
     * 模块描述
     */
    String description() default "";

    /**
     * 操作类型
     */
    String type() default OperateType.OTHER;

    /**
     * 是否保存请求的参数
     */
    boolean isSaveRequestData() default true;

    /**
     * 是否保存返回结果
     */
    boolean isSaveResultData() default true;

    /**
     * 忽略保存的参数类型
     */
    Class<?>[] ignoreSavePropertiesType() default {};
}
