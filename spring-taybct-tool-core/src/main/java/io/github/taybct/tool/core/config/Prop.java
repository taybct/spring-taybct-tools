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

package io.github.taybct.tool.core.config;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 配置属性，以及一些数据类型的转换方法<br>
 * 这个类是要搭配 {@link PropConfig} 来使用，{@link PropConfig#getConfig()} 会去遍历所有配置
 * ，然后去根据 key 去获取对应的值
 *
 * @author xijieyin <br> 2022/8/5 17:46
 * @since 1.0.0
 */
@Data
public class Prop implements Serializable {

    @Serial
    private static final long serialVersionUID = 6996312726474138376L;

    /**
     * 键值配置
     */
    Map<String, Object> config = new ConcurrentHashMap<>();


    /**
     * 获取到配置
     *
     * @param key 根据 key 获取值
     * @return Object
     * @author xijieyin <br> 2022/8/5 18:13
     * @since 1.0.0
     */
    public Object getConfig(String key) {
        // getConfig() 会被重写
        return getConfig().get(key);
    }

}
