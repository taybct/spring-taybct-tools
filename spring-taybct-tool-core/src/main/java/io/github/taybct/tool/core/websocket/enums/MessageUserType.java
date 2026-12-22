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

package io.github.taybct.tool.core.websocket.enums;

import java.io.Serializable;

/**
 * <pre>
 * 消息用户类型
 * </pre>
 *
 * @param code        类型 code
 * @param intCode     类型 code
 * @param description 描述
 * @author XiJieYin
 * @since 2025/6/13 15:36
 */
public record MessageUserType(String code, int intCode, String description) implements Serializable {

    /**
     * 用户
     */
    public static final MessageUserType USER = new MessageUserType("USER", 1, "用户");
    /**
     * 群组
     */
    public static final MessageUserType GROUP = new MessageUserType("GROUP", 0, "群组");

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        MessageUserType that = (MessageUserType) obj;
        return this.intCode() == that.intCode;
    }

    @Override
    public int hashCode() {
        return this.code().hashCode();
    }
}
