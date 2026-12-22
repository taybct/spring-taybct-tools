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

package io.github.taybct.tool.core.sms.constants;

/**
 * 缓存常量
 *
 * @author xijieyin
 */
public class CacheConstants {

    /**
     * 系统前缀
     */
    public static final String SYSTEM_PREFIX = "taybct:";

    /**
     * 存储短信验证码
     */
    public interface SMS {
        String PREFIX = SYSTEM_PREFIX + "sms:";
        String VERIFY = PREFIX + "verify:";
    }

}
