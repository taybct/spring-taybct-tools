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

package io.github.taybct.tool.core.websocket.support;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.github.taybct.tool.core.websocket.enums.MessageUserType;

import java.io.Serializable;

/**
 * <pre>
 * 消息用户
 * </pre>
 *
 * @param messageUserType 用户类型
 * @param userId          用户 id
 * @param sessionId       session id
 * @author XiJieYin
 * @since 2025/6/13 15:36
 */
public record MessageUser(MessageUserType messageUserType, @JsonSerialize(using = ToStringSerializer.class) Long userId,
                          String sessionId) implements Serializable {

}
