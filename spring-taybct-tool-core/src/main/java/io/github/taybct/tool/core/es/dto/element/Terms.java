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
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

/**
 * 相当于 in 查询
 *
 * @author xijieyin <br> 2023/1/10 21:24
 */
@Data
@Accessors(chain = true)
@Schema(description = "相当于 in 查询")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Terms implements Serializable {
    @Serial
    private static final long serialVersionUID = -7204697394413206892L;
    /**
     * 字段
     */
    @NotNull
    @Schema(description = "字段")
    String field;
    /**
     * 值，集合
     */
    @NotNull
    @Schema(description = "值，集合")
    @Singular("addValues")
    Set<String> values;

}
