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

package io.github.taybct.tool.scheduledlogcentralized.feign;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import io.github.taybct.tool.scheduledlogcentralized.config.ScheduledLogContant;
import io.github.taybct.tool.scheduledlogcentralized.context.ScheduledRunContext;
import io.github.taybct.tool.scheduledlogcentralized.dto.ScheduledRunSnapshot;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ConditionalOnClass({FallbackFactory.class})
public class ScheduledFeignInterceptor implements RequestInterceptor {

    @Override
    public void apply(RequestTemplate template) {
        ScheduledRunSnapshot snapshot = ScheduledRunContext.snapshot();
        if (snapshot != null) {
            String runId = snapshot.getRunId();
            if (runId != null) {
                template.header(ScheduledLogContant.FEIGN_MDC_RUN_ID, runId);
                template.header(ScheduledLogContant.FEIGN_MDC_MODULE, ScheduledRunContext.snapshot().getModule());
                template.header(ScheduledLogContant.FEIGN_MDC_METHOD, ScheduledRunContext.snapshot().getMethod());
                template.header(ScheduledLogContant.FEIGN_PARENT_RUN_ID, ScheduledRunContext.snapshot().getParentRunId());
            }
        }
    }
}