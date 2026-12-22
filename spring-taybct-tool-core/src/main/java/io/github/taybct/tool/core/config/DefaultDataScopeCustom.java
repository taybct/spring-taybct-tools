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

import io.github.taybct.tool.core.annotation.DataScope;

/**
 * 默认的自定义规则
 *
 * @author XiJieYin <br> 2023/6/30 11:22
 */
public class DefaultDataScopeCustom implements DataScopeCustom {

    @Override
    public String apply(DataScope dataScope) {
        return null;
    }

}
