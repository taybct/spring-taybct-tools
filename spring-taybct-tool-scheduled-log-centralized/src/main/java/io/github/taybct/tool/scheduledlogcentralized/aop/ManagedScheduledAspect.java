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

package io.github.taybct.tool.scheduledlogcentralized.aop;


import io.github.taybct.tool.scheduledlogcentralized.annotation.ManagedScheduled;
import io.github.taybct.tool.scheduledlogcentralized.collector.ScheduledLogCollector;
import io.github.taybct.tool.scheduledlogcentralized.context.ScheduledRunContext;
import io.github.taybct.tool.scheduledlogcentralized.util.ScheduledErrorHolder;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.UUID;

@Aspect
@Component
public class ManagedScheduledAspect {

    @Autowired
    private ScheduledLogCollector collector;
    @Autowired
    private Environment environment;

    @Around("@annotation(managedScheduled)")
    public Object around(ProceedingJoinPoint pjp, ManagedScheduled managedScheduled)
            throws Throwable {

        Method method = ((MethodSignature) pjp.getSignature()).getMethod();

        String runId = UUID.randomUUID().toString();
        String module = environment.getProperty("spring.application.name");
        String name = managedScheduled.name().isEmpty()
                ? method.getName()
                : managedScheduled.name();

        try {
            ScheduledRunContext.start(runId, module, name);
            return pjp.proceed();
        } catch (Throwable t) {
            ScheduledErrorHolder.record(t);
            throw t;
        } finally {
            collector.collect(runId);
            ScheduledRunContext.clear();
        }
    }

}