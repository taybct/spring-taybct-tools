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

package io.github.taybct.tool.scheduledlogcentralized.config;

public interface ScheduledLogContant {
    String MDC_RUN_ID = "scheduledRunId";
    String MDC_MODULE = "scheduledModule";
    String MDC_METHOD = "scheduledMethod";
    String MDC_PARENT_RUN_ID = "scheduledParentRunId";
    String FEIGN_MDC_RUN_ID = "Feign-Run-Id";
    String FEIGN_MDC_MODULE = "Feign-Scheduled-Module";
    String FEIGN_MDC_METHOD = "Feign-Scheduled-Method";
    String FEIGN_PARENT_RUN_ID = "Feign-Scheduled-Parent-Run-Id";
    String DUBBO_MDC_RUN_ID = "Dubbo-Run-Id";
    String DUBBO_MDC_MODULE = "Dubbo-Scheduled-Module";
    String DUBBO_MDC_METHOD = "Dubbo-Scheduled-Method";
    String DUBBO_PARENT_RUN_ID = "Dubbo-Scheduled-Parent-Run-Id";

}
