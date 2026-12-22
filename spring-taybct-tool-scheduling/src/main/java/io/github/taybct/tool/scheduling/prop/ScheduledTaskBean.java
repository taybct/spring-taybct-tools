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

package io.github.taybct.tool.scheduling.prop;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;

/**
 * 任务调度 bean
 *
 * @author xijieyin <br> 2022/10/31 15:08
 * @since 1.1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScheduledTaskBean implements Serializable {

    @Serial
    private static final long serialVersionUID = 536536468628021961L;

    /**
     * 唯一标识
     */
    private String uniKey;
    /**
     * 任务 key 值用于找到被 @Scheduler 注解的类
     * @see io.github.taybct.tool.core.annotation.Scheduler
     */
    private String taskKey;
    /**
     * 任务描述
     */
    private String description;
    /**
     * 任务表达式
     */
    private String cron;
    /**
     * 当前是否已启动 1 已启动 0 未启动
     */
    private int startFlag = 0;
    /**
     * 是否自动启动 1 是 0否
     */
    private int autoStart = 0;
    /**
     * 启动顺序
     */
    private int sort = 0;
    /**
     * 需要传递到任务的属性配置
     */
    private Map<String, Object> params = Collections.emptyMap();

}
