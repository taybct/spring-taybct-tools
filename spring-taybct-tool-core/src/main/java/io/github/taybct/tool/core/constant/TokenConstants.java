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
 * token 常量
 *
 * @author XiJieYin <br> 2023/5/23 15:47
 */
public interface TokenConstants {

    /**
     * 认证方式
     */
    String AUTHENTICATION_METHOD = "atm";

    /**
     * 用户 id
     */
    String USER_ID_KEY = "uid";

    /**
     * 租户 id
     */
    String TENANT_ID_KEY = "tni";

    /**
     * 用户名
     */
    String USER_NAME_KEY = "user_name";

    /**
     * JWT存储权限属性
     */
    String JWT_AUTHORITIES_KEY = "authorities";

    /**
     * JWT存储权限前缀
     */
    String AUTHORITY_PREFIX = "ROLE_";

    /**
     * 域
     */
    String SCOPE_KEY = "scope";

    /**
     * JWT载体key
     */
    String JWT_PAYLOAD_KEY = "payload";

    /**
     * JWT ID 唯一标识
     */
    String JWT_JTI = "jti";

    /**
     * jwt token 过期时间
     */
    String JWT_EXP = "exp";

    /**
     * 客户端 id
     */
    String CLIENT_ID_KEY = "client_id";

    /**
     * 主体
     */
    String PRINCIPAL = "principal";

    /**
     * 凭据
     */
    String CREDENTIALS = "credentials";

    /**
     * 在此时间之前都无效
     */
    String NBF = "nbf";

    /**
     * 创建时间
     */
    String IAT = "iat";

}
