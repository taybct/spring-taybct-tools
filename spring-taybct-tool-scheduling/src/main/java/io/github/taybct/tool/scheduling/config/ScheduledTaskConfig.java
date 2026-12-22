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

package io.github.taybct.tool.scheduling.config;

import io.github.taybct.tool.scheduling.handle.AbstractTaskSupplier;
import io.github.taybct.tool.scheduling.handle.ITaskSupplier;
import io.github.taybct.tool.scheduling.prop.ScheduledProperties;
import io.github.taybct.tool.scheduling.service.ISchedulingService;
import io.github.taybct.tool.scheduling.service.impl.SchedulingTaskServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

/**
 * 任务调度配置
 *
 * @author xijieyin <br> 2022/10/31 14:48
 * @since 1.1.0
 */
@Slf4j
@RequiredArgsConstructor
@AutoConfiguration
@EnableConfigurationProperties(ScheduledProperties.class)
public class ScheduledTaskConfig {

    @Bean
    @ConditionalOnMissingBean
    public ITaskSupplier taskSupplier() {
        return new AbstractTaskSupplier() {
        };
    }

    @Bean
    @ConditionalOnMissingBean
    public ThreadPoolTaskScheduler threadPoolTaskScheduler(ScheduledProperties scheduledProperties) {
        log.debug("创建定时任务调度线程池 start");
        ThreadPoolTaskScheduler threadPoolTaskScheduler = new ThreadPoolTaskScheduler();
        threadPoolTaskScheduler.setVirtualThreads(scheduledProperties.isVirtualThreads());
        threadPoolTaskScheduler.setPoolSize(scheduledProperties.getPoolSize());
        threadPoolTaskScheduler.setThreadNamePrefix(scheduledProperties.getThreadNamePrefix());
        threadPoolTaskScheduler.setWaitForTasksToCompleteOnShutdown(scheduledProperties.getWaitForTasksToCompleteOnShutdown());
        threadPoolTaskScheduler.setAwaitTerminationSeconds(scheduledProperties.getAwaitTerminationSeconds());
        log.debug("创建定时任务调度线程池 end");
        return threadPoolTaskScheduler;
    }

    @Bean
    @ConditionalOnMissingBean
    public ISchedulingService schedulingService(ITaskSupplier taskSupplier
            , ThreadPoolTaskScheduler threadPoolTaskScheduler) {
        return new SchedulingTaskServiceImpl(taskSupplier
                , threadPoolTaskScheduler
                , taskSupplier.configTaskJob());
    }

}
