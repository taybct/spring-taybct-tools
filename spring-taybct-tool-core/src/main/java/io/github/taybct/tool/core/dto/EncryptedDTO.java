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

package io.github.taybct.tool.core.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 加密数据传输对象
 *
 * @author XiJieYin <br> 2024/1/9 11:45
 */
@Data
public class EncryptedDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 3831589250828550337L;
    /**
     * 加密内容
     */
    private String content;
    /**
     * AES key（RSA 加密后的）
     */
    private String aesKey;
    /**
     * 输出内容加密用的 rsa 公钥（由客户端提供非服务端公钥）
     */
    private String rsaPublicKey;

}
