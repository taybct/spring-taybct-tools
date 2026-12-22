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
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

/**
 * 查询逻辑条件 and | ro | not
 *
 * @author XiJieYin <br> 2023/1/31 15:28
 */
@Data
@Accessors(chain = true)
@Schema(description = "相关于 sql 里面的 and | ro | not 查询")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AndOrNot implements Serializable {

    @Serial
    private static final long serialVersionUID = 7847373101999885810L;

    /**
     * 布尔查询
     */
    @Schema(description = "or 查询")
    @Singular("addBool")
    private Set<Bool> bool;
    /**
     * = 查询
     */
    @Schema(description = "= 查询")
    @Singular("addTerm")
    private Set<Term> term;
    /**
     * in 查询
     */
    @Schema(description = "in 查询")
    @Singular("addTerms")
    private Set<Terms> terms;
    /**
     * 区间查询
     */
    @Schema(description = "区间查询")
    @Singular("addRange")
    private Set<Range> range;
    /**
     * like 模糊查询
     */
    @Schema(description = "like 模糊查询")
    @Singular("addWildcard")
    private Set<Wildcard> wildcard;
    /**
     * is not null 查询
     */
    @Schema(description = "is not null 查询")
    @Singular("addExists")
    private Set<Exists> exists;
}
