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

package io.github.taybct.tool.core.util.sm;

import io.github.taybct.tool.core.config.PropConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;


/**
 * SMX Coder 配置
 *
 * @author xijieyin <br> 2022/10/12 15:01
 * @since 1.0.5
 */
@AutoConfiguration
@RequiredArgsConstructor
@EnableConfigurationProperties(SM2Properties.class)
public class SMXCoderIniRunner implements ApplicationRunner {

    final PropConfig propConfig;

    final SM2Properties sm2Properties;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        SM2Coder.ini(sm2Properties);
        SM3Coder.ini(propConfig);
        SM4Coder.ini(propConfig);
    }

}
