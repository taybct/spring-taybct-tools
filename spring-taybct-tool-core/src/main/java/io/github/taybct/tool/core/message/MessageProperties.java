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

package io.github.taybct.tool.core.message;

import io.github.taybct.tool.core.constant.PropertiesPrefixConstants;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

import java.io.Serial;
import java.io.Serializable;


/**
 * Api 日志配置
 *
 * @author xijieyin <br> 2023/2/23 下午5:36
 */
@Data
@RefreshScope
@ConfigurationProperties(prefix = PropertiesPrefixConstants.MESSAGE)
public class MessageProperties implements Serializable {

    @Serial
    private static final long serialVersionUID = -3057115416752574923L;

    /**
     * 是否开启日志
     */
    private Boolean enable = true;
    /**
     * 临时日志文件夹
     */
    private String folder = "temp/message";
    /**
     * 最多存储多少天的数据，默认 15 天
     */
    private Long maxHistory = 15L;
    /**
     * 本地日志文件检查频率
     */
    private Long checkDelay = 1000L * 10;
    /**
     * 缓存，即池子满了这个数量就会直接发送消息，而不用等待
     */
    private Long buffer = 1000L;
    /**
     * 日志发送频率
     */
    private Long delay = 1000L * 60;

}
