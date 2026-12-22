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

package io.github.taybct.tool.file.exception;

import java.io.Serial;

/**
 * 文件上传异常
 *
 * @author xijieyin <br> 2022/8/4 16:21
 * @since 1.0.0
 */
public class FileUploadException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 7053581713574100569L;

    private Integer code;

    private final String message;

    public FileUploadException(String message) {
        this.message = message;
    }

    public FileUploadException(String message, Integer code) {
        this.message = message;
        this.code = code;
    }

    public FileUploadException(String message, Throwable e) {
        super(message, e);
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public Integer getCode() {
        return code;
    }

}
