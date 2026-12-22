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

import cn.hutool.json.JSONUtil;
import io.github.taybct.tool.core.result.R;
import io.github.taybct.tool.core.util.HttpMessageConverters;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.http.MediaType;
import org.springframework.http.converter.GenericHttpMessageConverter;
import org.springframework.http.server.ServletServerHttpResponse;

import java.io.IOException;
import java.util.function.BiFunction;

/**
 * 默认的异常抛出
 *
 * @author xijieyin <br> 2023/1/5 10:28
 */
@RequiredArgsConstructor
public class DefaultExceptionPrinter implements IGlobalPrinter {

    final BiFunction<Throwable, HttpServletResponse, R<?>> failResultConverter;

    GenericHttpMessageConverter<Object> jsonMessageConverter = HttpMessageConverters.getJsonMessageConverter();

    @SneakyThrows
    @Override
    public void print(Throwable e, ServletResponse servletResponse) {
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        outputResponse(response, failResultConverter.apply(e, response));
    }

    public void outputResponse(HttpServletResponse response, R<?> r) throws IOException {
        if (jsonMessageConverter != null) {
            ServletServerHttpResponse httpResponse = new ServletServerHttpResponse(response);
            jsonMessageConverter.write(r, R.class, MediaType.APPLICATION_JSON, httpResponse);
        } else {
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Cache-Control", "no-cache");
            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/json");
            response.getWriter().println(JSONUtil.parse(r));
            response.getWriter().flush();
        }
    }

}
