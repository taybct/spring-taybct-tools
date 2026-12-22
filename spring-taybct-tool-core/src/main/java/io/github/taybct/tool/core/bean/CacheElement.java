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

package io.github.taybct.tool.core.bean;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;

/**
 * 缓存需要的元素
 *
 * @param key     缓存键
 * @param value   缓存值
 * @param timeout 超时时间
 * @param unit    时间单位
 * @author XiJieYin <br> 2023/2/8 0:53
 */
public record CacheElement(String key, Object value, long timeout, TimeUnit unit) implements Serializable {
}
