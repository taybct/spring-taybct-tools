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

package io.github.taybct.tool.core.es.dto.element;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 区间查询 between，但是也不会是，里面有很多条件，或以随意组合
 * 大于，大于等于，小于，小于等于
 *
 * @author xijieyin <br> 2023/1/10 22:25
 */
@Data
@Accessors(chain = true)
@Schema(description = "区间查询 between，但是也不会是，里面有很多条件，或以随意组合 大于，大于等于，小于，小于等于")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Range implements Serializable {
    @Serial
    private static final long serialVersionUID = 2178240557938058951L;

    /**
     * 字段
     */
    @NotNull
    @Schema(description = "字段")
    private String field;
    /**
     * 小于
     */
    @Schema(description = "小于")
    private Object lt;
    /**
     * 小于等于
     */
    @Schema(description = "小于等于")
    private Object lte;
    /**
     * 大于
     */
    @Schema(description = "大于")
    private Object gt;
    /**
     * 大于等于
     */
    @Schema(description = "大于等于")
    private Object gte;
    /**
     * 时区 +08:00，这个主要是用于比较时间的时候用
     */
    @Schema(description = "时区 +08:00，这个主要是用于比较时间的时候用")
    private String timeZone;
}
