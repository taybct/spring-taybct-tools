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

import io.github.taybct.tool.scheduledlogcentralized.async.ScheduledTaskDecorator;
import io.github.taybct.tool.scheduledlogcentralized.collector.ScheduledLogCollector;
import io.github.taybct.tool.scheduledlogcentralized.util.ScheduledVirtualThreadExecutor;
import lombok.RequiredArgsConstructor;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Configuration
@EnableAsync
@RequiredArgsConstructor
public class ScheduledAsyncAutoConfiguration implements AsyncConfigurer {

    private final ScheduledLogCollector scheduledLogCollector;

    @Override
    public Executor getAsyncExecutor() {
        Executor executor = Executors.newVirtualThreadPerTaskExecutor();
        // ⚠️ 虚拟线程 Executor 不支持 setTaskDecorator
        // 所以需要包装一层
        return new ScheduledVirtualThreadExecutor(
                executor,
                new ScheduledTaskDecorator(scheduledLogCollector)
        );
    }

    @Override
    public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
        return (ex, method, params) -> {
            // 这里可以打底日志（也会进 Scheduled 日志）
        };
    }
}