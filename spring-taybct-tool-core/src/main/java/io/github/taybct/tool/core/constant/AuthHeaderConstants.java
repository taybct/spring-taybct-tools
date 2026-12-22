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

import java.util.Arrays;
import java.util.List;

/**
 * 鉴权请求头常量
 *
 * @author xijieyin <br> 2022/8/5 18:15
 * @since 1.0.0
 */
public interface AuthHeaderConstants {

    /**
     * RestTemplate 和 Fegin 透传到下层的 Headers 名称表达式 以 taybct-* 开头的是系统传的参数
     */
    String PATTERN = "taybct-*";

    /**
     * 记录请求的源头
     */
    String X_FORWARDED_PATTERN = "x-forwarded-*";

    /**
     * RestTemplate 和 Fegin 透传到下层的 Headers 名称列表
     */
    List<String> ALLOWED = Arrays.asList("X-Real-IP", "forwarded", "authorization", "referer", "Authorization", "payload", "Knife4jApi");

    /**
     * 认证请求头key
     */
    String AUTHORIZATION_KEY = "Authorization";

    /**
     * JWT令牌前缀
     */
    String JWT_PREFIX = "Bearer ";


    /**
     * Basic认证前缀
     */
    String BASIC_PREFIX = "Basic ";

    /**
     * 用户名
     */
    String USER_NAME_KEY = "username";

    /**
     * 密码
     */
    String PASSWORD_KEY = "password";

    /**
     * 客户端 id
     */
    String CLIENT_ID_KEY = "client_id";

    /**
     * 授权类型
     */
    String GRANT_TYPE_KEY = "grant_type";

    /**
     * 刷新 token
     */
    String REFRESH_TOKEN_KEY = "refresh_token";

    /**
     * 域
     */
    String SCOPE_KEY = "scope";

}
