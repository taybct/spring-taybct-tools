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

package io.github.taybct.tool.core.es.dto;

import io.github.taybct.tool.core.es.dto.element.Bool;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedHashSet;

/**
 * ES 查询数据传输对象
 *
 * @author xijieyin <br> 2022/8/5 22:22
 * @since 1.0.0
 */
@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "ES 查询数据传输对象")
public class ESQueryDTO<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = -4309672008590713770L;
    /**
     * 查询对象
     */
    @Schema(description = "需要查询的对象")
    private T object;
    /**
     * 第几页
     */
    @Schema(description = "第几页，从 0 开始", example = "0")
    private Integer number = 0;
    /**
     * 页面大小
     */
    @Schema(description = "页面大小", example = "10")
    private Integer size = 10;
    /**
     * 排序字段
     */
    @Schema(description = "排序字段")
    private LinkedHashSet<ESQuerySort> fieldSort;
    /**
     * 这里可以自定义条件查询，可以自己去 kibana 去试，想要达到的最终效果
     */
    private Bool bool;

}
