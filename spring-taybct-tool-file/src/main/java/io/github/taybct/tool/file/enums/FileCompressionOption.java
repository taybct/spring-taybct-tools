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

package io.github.taybct.tool.file.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 *
 * <pre>
 * 文件压缩选项
 * </pre>
 *
 * @author XiJieYin
 * @since 2026/8/11 09:56
 */
@AllArgsConstructor
@Getter
public enum FileCompressionOption {
    /**
     * 无压缩
     */
    NONE(1.0f),
    /**
     * 低压缩
     */
    LOW(0.75f),
    /**
     * 中压缩
     */
    MEDIUM(0.5f),
    /**
     * 高压缩
     */
    HIGH(0.25f);

    private final Float ratio;

}
