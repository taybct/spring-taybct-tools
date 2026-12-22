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

package io.github.taybct.tool.core.message;

import java.io.Serializable;

/**
 * <pre>
 * 消息
 * </pre>
 *
 * @author XiJieYin
 * @since 2024/8/31 23:49
 */
public interface Message extends Serializable {

    /**
     * 是否是实时消息，消息不会缓存本地文件，会立刻发送
     *
     * @return true:是实时消息
     */
    default boolean getRealTime() {
        return false;
    }

    /**
     * 获取原始数据
     *
     * @return 原始数据
     */
    default Serializable getOriginalData() {
        return null;
    }

    /**
     * 获取数据（序列化为字符串）
     *
     * @return 消息数据
     */
    default String getPayload() {
        return null;
    }

}
