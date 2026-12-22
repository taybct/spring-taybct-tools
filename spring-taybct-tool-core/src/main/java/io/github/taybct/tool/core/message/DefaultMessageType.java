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

import cn.hutool.core.lang.UUID;
import io.github.taybct.tool.core.message.apilog.ApiLogDTO;
import io.github.taybct.tool.core.message.scheduledLogCentralized.ScheduledLogCentralizedDTO;

/**
 * <pre>
 * 框架默认的消息类型
 * </pre>
 *
 * @author XiJieYin
 * @since 2024/9/1 22:02
 */
public interface DefaultMessageType {

    /**
     * 接口日志消息
     */
    MessageType API_LOG = new MessageType(ApiLogDTO.class, "API_LOG-", UUID.fastUUID().toString(true), ".json");
    /**
     * 定时任务日志管理
     */
    MessageType SCHEDULED_LOG_CENTRALIZED = new MessageType(ScheduledLogCentralizedDTO.class, "SCHEDULED_LOG_CENTRALIZED-", UUID.fastUUID().toString(true), ".json");

}
