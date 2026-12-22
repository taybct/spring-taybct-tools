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

package io.github.taybct.tool.core.sms.config;

import com.aliyun.dysmsapi20170525.models.QuerySendDetailsRequest;
import com.aliyun.dysmsapi20170525.models.SendSmsRequest;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 短信配置信息
 *
 * @author xijieyin <br> 2022/8/5 22:46
 * @since 1.0.0
 */
@Data
@Accessors(chain = true)
public class SMSConfig {
    /**
     * 访问密钥
     */
    private String accessKeyId;
    /**
     * 加密
     */
    private String accessKeySecret;
    /**
     * 缓存key前缀
     */
    private String cachePrefix;
    /**
     * 缓存超时 毫秒
     */
    private Long timeOut;
    /**
     * 页面大小
     */
    private Long pageSize = 20L;
    /**
     * 当前页
     */
    private Long currentPage = 1L;

    /**
     * 发送消息请求体
     */
    private SendSmsRequest sendSmsRequest;
    /**
     * 查询记录请求体
     */
    private QuerySendDetailsRequest querySendDetailsRequest;
}
