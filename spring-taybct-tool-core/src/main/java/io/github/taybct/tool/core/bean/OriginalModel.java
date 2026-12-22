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

package io.github.taybct.tool.core.bean;

import io.github.taybct.tool.core.util.BeanUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * 源模型
 *
 * @param <T> 实体类
 */
@Data
@Schema(description = "原实体类字段数据传输对象")
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OriginalModel<T> implements Serializable, ModelConvertible<T> {

    @Serial
    private static final long serialVersionUID = -4873265993906544402L;

    /**
     * 实体类源字段对象
     */
    @Schema(description = "实体类源字段对象")
    @NotNull
    private T data;

    @Override
    public T bean(String... ignoreProperties) {
        T bean;
        setConvertedBean(bean = (T) BeanUtil.copyProperties(this.data, data.getClass(), ignoreProperties));
        return bean;
    }

    @Hidden
    private T convertedBean;

}
