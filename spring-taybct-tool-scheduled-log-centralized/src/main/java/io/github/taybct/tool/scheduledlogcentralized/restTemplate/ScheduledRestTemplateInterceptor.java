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

package io.github.taybct.tool.scheduledlogcentralized.restTemplate;

import io.github.taybct.tool.scheduledlogcentralized.config.ScheduledLogContant;
import io.github.taybct.tool.scheduledlogcentralized.context.ScheduledRunContext;
import io.github.taybct.tool.scheduledlogcentralized.dto.ScheduledRunSnapshot;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

/**
 * 这个拦截类用于resttemplate，所以如果进来时有runid的话，肯定是由定时任务统一入口来的，所以把这个runid作为parentid保证链路畅通
 */
@Component
public class ScheduledRestTemplateInterceptor implements ClientHttpRequestInterceptor {

    @Override
    public ClientHttpResponse intercept(
            HttpRequest request,
            byte[] body,
            ClientHttpRequestExecution execution
    ) throws IOException {
        ScheduledRunSnapshot snapshot = ScheduledRunContext.snapshot();
        if (snapshot != null) {
            HttpHeaders headers = request.getHeaders();
            headers.add(ScheduledLogContant.FEIGN_MDC_RUN_ID, UUID.randomUUID().toString());
            headers.add(ScheduledLogContant.FEIGN_MDC_MODULE, snapshot.getModule());
            headers.add(ScheduledLogContant.FEIGN_MDC_METHOD, snapshot.getMethod());
            headers.add(ScheduledLogContant.FEIGN_PARENT_RUN_ID, snapshot.getRunId());
        }

        return execution.execute(request, body);
    }
}