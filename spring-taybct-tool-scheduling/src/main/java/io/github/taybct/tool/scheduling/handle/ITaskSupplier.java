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

import io.github.taybct.tool.scheduling.job.IScheduledTaskJob;
import io.github.taybct.tool.scheduling.prop.ScheduledTaskBean;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 任务提供者
 *
 * @author xijieyin <br> 2022/10/31 17:00
 * @since 1.1.0
 */
public interface ITaskSupplier {

    /**
     * 初始化定时任务Map
     * key :任务key
     * value : 执行接口实现
     */
    default Map<String, Class<? extends IScheduledTaskJob>> configTaskJob() {
        return Collections.emptyMap();
    }

    /**
     * 根据 任务唯一标识 获取 任务信息
     */
    default ScheduledTaskBean getByUniKey(String uniKey) {
        return null;
    }

    /**
     * 获取程序初始化需要自启的任务信息
     */
    default List<ScheduledTaskBean> getAllNeedStartTask() {
        return Collections.emptyList();
    }

    /**
     * 获取所有任务
     */
    default List<ScheduledTaskBean> getAllTask() {
        return Collections.emptyList();
    }

}
