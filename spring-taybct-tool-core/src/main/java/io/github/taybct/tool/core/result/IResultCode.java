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

package io.github.taybct.tool.core.result;

import org.springframework.http.HttpStatus;

/**
 * 返回结果代码接口，具体有哪些代码，请查看：{@link ResultCode}
 *
 * @author xijieyin <br> 2022/8/5 18:45
 * @since 1.0.0
 */
public interface IResultCode {

    String getCode();

    String getMessage();

    HttpStatus getHttpStatus();

}
