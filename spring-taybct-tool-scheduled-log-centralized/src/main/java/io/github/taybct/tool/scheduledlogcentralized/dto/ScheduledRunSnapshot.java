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

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.ZoneId;


public class ScheduledRunSnapshot implements Serializable {

    @Serial
    private static final long serialVersionUID = -482039441844078296L;

    private final String runId;
    private final String module;
    private final String method;
    private final String parentRunId;
    private final LocalDateTime startTime;

    public ScheduledRunSnapshot(String runId, String module, String method) {
        this.runId = runId;
        this.module = module;
        this.method = method;
        this.parentRunId = null;
        this.startTime =  LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
    }
    public ScheduledRunSnapshot(String runId, String module, String method,String parentRunId) {
        this.runId = runId;
        this.module = module;
        this.method = method;
        this.parentRunId = parentRunId;
        this.startTime =  LocalDateTime.now(ZoneId.of("Asia/Shanghai"));
    }

    public String getRunId() { return runId; }
    public String getModule() { return module; }
    public String getMethod() { return method; }
    public String getParentRunId() { return parentRunId; }
    public LocalDateTime getStartTime() { return startTime; }
}