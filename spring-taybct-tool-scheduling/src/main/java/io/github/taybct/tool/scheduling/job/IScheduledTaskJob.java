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

package io.github.taybct.tool.scheduling.job;

import io.github.taybct.tool.scheduling.prop.ScheduledTaskBean;

import java.util.Map;

/**
 * 任务调度接口
 *
 * @author xijieyin <br> 2022/10/31 15:03
 * @since 1.1.0
 */
public interface IScheduledTaskJob extends Runnable {

    /**
     * 配置任务属性
     *
     * @param taskBean 任务属性
     */
    void config(ScheduledTaskBean taskBean);

    /**
     * 这个 run 需要用户自己支写逻辑
     *
     * @param params 参数就是配置的参数
     */
    void run(Map<String, Object> params) throws Exception;

}
