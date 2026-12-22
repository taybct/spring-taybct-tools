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

package io.github.taybct.tool.scheduling.auto;

import io.github.taybct.tool.scheduling.handle.ITaskSupplier;
import io.github.taybct.tool.scheduling.prop.ScheduledTaskBean;
import io.github.taybct.tool.scheduling.service.ISchedulingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.AutoConfiguration;

import java.util.List;

/**
 * 自动启动任务
 *
 * @author xijieyin <br> 2022/11/1 10:31
 * @since 1.1.0
 */
@AutoConfiguration
@Slf4j
@RequiredArgsConstructor
public class ScheduledTaskRunner implements ApplicationRunner {

    final ITaskSupplier taskSupplier;

    final ISchedulingService scheduledTaskService;

    @Override
    public void run(ApplicationArguments args) {
        log.debug(" >>>>>> 项目启动完毕, 开启 => 需要自启的任务 开始!");
        List<ScheduledTaskBean> scheduledTaskBeanList = taskSupplier.getAllNeedStartTask();
        scheduledTaskService.initAllTask(scheduledTaskBeanList);
        log.debug(" >>>>>> 项目启动完毕, 开启 => 需要自启的任务 结束！");
    }

}
