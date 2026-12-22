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

package io.github.taybct.tool.core.enums;

/**
 * 接口加密类型
 *
 * @author XiJieYin <br> 2023/5/30 11:21
 */
public enum EncryptedType {
    /**
     * 单纯 非对称 加密，数据较少时推荐，如仅加密身份证，手机号，密码等
     */
    RSA,
    /**
     * 对称加密内容，非对称加密 对称加密的 Key，数据较多的时推荐，如需要加密大量的 JSON 数据，字符串等
     */
    AES_RSA
}
