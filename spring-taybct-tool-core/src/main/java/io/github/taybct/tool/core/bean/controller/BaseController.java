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

package io.github.taybct.tool.core.bean.controller;

import io.github.taybct.tool.core.bean.BaseEntity;
import io.github.taybct.tool.core.bean.service.IBaseService;
import io.github.taybct.tool.core.util.BeanUtil;
import io.github.taybct.tool.core.util.SpringUtil;

/**
 * 默认指定了 Long 类型主键的 BaseController,查询类型是实体类自己
 *
 * @author xijieyin <br> 2023/3/15 下午3:16
 */
public interface BaseController<T extends BaseEntity
        , S extends IBaseService<T>>
        extends FullBaseController<T, S, Long, T, T, T> {
    @Override
    default S getBaseService() {
        Class<Object> interfaceT = BeanUtil.getInterfaceT(this, BaseController.class, 1);
        return (S) SpringUtil.getBean(interfaceT);
    }
}
