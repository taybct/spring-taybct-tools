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
 * 默认指定了 Long 类型的主键的 BaseController 但是查询类型需要自己指定
 *
 * @author xijieyin <br> 2023/3/15 下午3:19
 */
public interface QueryBaseController<T extends BaseEntity
        , S extends IBaseService<T>
        , Q extends T>
        extends FullBaseController<T, S, Long, Q, T, T> {
    @Override
    default S getBaseService() {
        Class<Object> interfaceT = BeanUtil.getInterfaceT(this, QueryBaseController.class, 1);
        return (S) SpringUtil.getBean(interfaceT);
    }
}
