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

package io.github.taybct.tool.scheduledlogcentralized.dto;

import io.github.taybct.tool.scheduledlogcentralized.entity.ScheduledLogCentralized;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.time.LocalDateTime;

/**
 * 定时任务日志管理查询参数<br>
 * api_log
 *
 * @author xijieyin <br> 2022/8/5 9:47
 * @since 1.0.0
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "定时任务日志管理查询参数")
public class ScheduledLogCentralizedQueryDTO extends ScheduledLogCentralized {
    @Serial
    private static final long serialVersionUID = -507794178290101364L;

    /**
     * 生成日志时间-开始时间
     */
    @Schema(description = "生成日志时间-开始时间")
    private LocalDateTime successTimeStartTime;
    /**
     * 生成日志时间-结束时间
     */
    @Schema(description = "生成日志时间-结束时间")
    private LocalDateTime successTimeEndTime;

}
