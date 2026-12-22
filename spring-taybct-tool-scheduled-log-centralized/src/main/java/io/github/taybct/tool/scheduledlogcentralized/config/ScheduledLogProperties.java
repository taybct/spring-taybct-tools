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

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@ConfigurationProperties("scheduled-log-centralized")
@Component
@Getter
@Setter
@RefreshScope
@Configuration
public class ScheduledLogProperties {
    //是否开启
    private boolean enabled;

    //按什么模式执行，默认是WHITE_LIST(其他目前有NONE,BLACK_LIST,ALL)
    private ScheduledLogModule module = ScheduledLogModule.WHITE_LIST;

    //使用统一定时任务入口时，哪些任务需要进行日志管理
    private List<String> logCollectionWhiteList = new ArrayList<String>();

    //使用统一定时任务入口时，哪些任务不需要进行日志管理
    private List<String> logCollectionBlackList = new ArrayList<String>();
}
