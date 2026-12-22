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

package io.github.taybct.tool.scheduling.handle;

import io.github.taybct.tool.core.annotation.Scheduler;
import io.github.taybct.tool.core.util.AnnotationScanner;
import io.github.taybct.tool.core.util.StringUtil;
import io.github.taybct.tool.scheduling.job.IScheduledTaskJob;
import io.github.taybct.tool.scheduling.prop.ScheduledProperties;
import io.github.taybct.tool.scheduling.prop.ScheduledTaskBean;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 默认的任务提供者，这里默认是使用配置文件 properties/yml 来配置，你可以继承，然后通过数据库来动态管理
 *
 * @author xijieyin <br> 2022/10/31 17:17
 * @since 1.1.0
 */
@Slf4j
public abstract class AbstractTaskSupplier implements ITaskSupplier {

    @Autowired
    protected ScheduledProperties scheduledProperties;

    @Override
    public Map<String, Class<? extends IScheduledTaskJob>> configTaskJob() {
        Map<String, Class<? extends IScheduledTaskJob>> concurrentHashMap = new HashMap<>();
        scheduledProperties.getPackagesToScan().forEach(packageName -> {
            List<? extends Class<?>> classes = AnnotationScanner.scanWithSpring(packageName, Scheduler.class);
            classes.forEach(clazz -> {
                if (IScheduledTaskJob.class.isAssignableFrom(clazz)) {
                    Scheduler annotation = clazz.getAnnotation(Scheduler.class);
                    String taskName = StringUtil.underlineToHump(clazz.getName());
                    if (StringUtil.isNotEmpty(annotation.value())) {
                        taskName = annotation.value();
                    }
                    concurrentHashMap.put(taskName, (Class<? extends IScheduledTaskJob>) clazz);
                }
            });
        });
        return concurrentHashMap;
    }

    @Override
    public ScheduledTaskBean getByUniKey(String uniKey) {
        return scheduledProperties.getTasks().get(uniKey);
    }

    @Override
    public List<ScheduledTaskBean> getAllTask() {
        scheduledProperties.getTasks().forEach((k, v) -> v.setUniKey(k));
        return scheduledProperties.getTasks().values().stream().
                sorted(Comparator.comparingInt(ScheduledTaskBean::getSort)).collect(Collectors.toList());
    }

    @Override
    public List<ScheduledTaskBean> getAllNeedStartTask() {
        return getAllTask().stream().filter(s -> s.getAutoStart() == 1).collect(Collectors.toList());
    }

}
