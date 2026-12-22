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

package io.github.taybct.tool.core.dto;

import java.io.Serializable;

/**
 * <pre>
 * 传输数据类型
 * </pre>
 *
 * @author XiJieYin
 * @since 2025/1/13 14:57
 */
public interface SyncToAnywhereDTO<P> extends Serializable {

    /**
     * <pre>
     * 唯一的名，用于做区分数据，可以理解为数据库的表名,
     * 如果这个没指定，默认就是用实体类的类名，如果实体类有相关的注解（例如 {@linkplain org.springframework.data.mongodb.core.mapping.Document Document}、
     * {@linkplain com.baomidou.mybatisplus.annotation.TableName TableName}）就会使用这些注解里面的属性
     * </pre>
     *
     * @return 字符串
     */
    default String uniqueName() {
        return null;
    }

    /**
     * 数据的主键，用于新删改
     *
     * @return 主键
     */
    P getId();

}
