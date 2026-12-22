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

package io.github.taybct.tool.core.exception.handler;

import jakarta.servlet.ServletRequest;

/**
 * 异常记录器
 *
 * @author xijieyin <br> 2023/1/5 10:01
 */
public interface IGlobalExceptionReporter {

    /**
     * 开始记录全局捕获的异常
     *
     * @param servletRequest 请求
     * @param e              异常
     */
    void recording(ServletRequest servletRequest, Throwable e);

}
