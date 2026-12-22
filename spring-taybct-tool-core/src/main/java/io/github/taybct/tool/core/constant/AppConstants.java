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

package io.github.taybct.tool.core.constant;

/**
 * 应用常量
 *
 * @author xijieyin <br> 2022/8/5 18:14
 * @since 1.0.0
 */
public interface AppConstants {
    /**
     * 基础包名
     */
    String BASE_PACKAGES = "io.github.taybct";

    /**
     * 缓存前缀配置项
     */
    String CACHE_PREFIX_CONFIG_KEY = "taybct.cache.prefix";

    /**
     * 缓存前缀配置项
     */
    String CACHE_PREFIX_CONFIG_ENV_KEY = "taybct_cache_prefix";

    /**
     * 开发环境
     */
    String DEV_CODE = "dev";
    /**
     * 生产环境
     */
    String PROD_CODE = "prod";
    /**
     * 测试环境
     */
    String TEST_CODE = "test";
    /**
     * API 默认版本号
     */
    int DEFAULT_API_VERSION = 1;

    /**
     * 匿名用户
     */
    String ANONYMOUS = "anonymous";
}
