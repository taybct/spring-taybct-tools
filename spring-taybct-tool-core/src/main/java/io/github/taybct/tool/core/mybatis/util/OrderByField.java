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

package io.github.taybct.tool.core.mybatis.util;

import io.github.taybct.tool.core.mybatis.constant.Constants;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

/**
 * <pre>
 * 排序字段
 * </pre>
 *
 * @author XiJieYin
 * @since 2024/10/20 16:14
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderByField implements Serializable {

    @Serial
    private static final long serialVersionUID = 4615853301498882427L;
    /**
     * 字段名
     */
    String field;
    /**
     * 正序或者倒序
     */
    String sc = Constants.ASC;

}
