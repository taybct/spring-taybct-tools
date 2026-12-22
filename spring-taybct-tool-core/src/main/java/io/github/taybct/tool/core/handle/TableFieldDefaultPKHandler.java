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

package io.github.taybct.tool.core.handle;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import io.github.taybct.tool.core.config.TableFieldDefaultHandler;

import java.io.Serializable;

/**
 * 默认主键值设置
 *
 * @author XiJieYin <br> 2024/4/18 14:49
 */
public interface TableFieldDefaultPKHandler extends TableFieldDefaultHandler<Serializable> {

    @Override
    default Serializable get(Object entity) {
        return IdWorker.getId();
    }
}
