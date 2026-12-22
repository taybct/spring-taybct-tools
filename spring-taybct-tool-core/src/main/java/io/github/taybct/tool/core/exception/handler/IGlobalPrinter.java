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

import io.github.taybct.tool.core.result.R;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * 全局捕获输出器，需要怎么输出给请求端
 *
 * @author xijieyin <br> 2023/1/5 10:15
 */
public interface IGlobalPrinter {

    /**
     * 打印输出
     *
     * @param e               异常
     * @param servletResponse 响应
     */
    void print(Throwable e, ServletResponse servletResponse);

    /**
     * 直接输出 R 对象
     *
     * @param response 响应
     * @param r        转换后的 R 对象，成功或者失败都行
     * @throws IOException IO 异常
     */
    void outputResponse(HttpServletResponse response, R<?> r) throws IOException;

}
