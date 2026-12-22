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

import com.baomidou.mybatisplus.extension.service.IService;
import io.github.taybct.tool.core.bean.OriginalModel;
import io.github.taybct.tool.core.util.BeanUtil;
import io.github.taybct.tool.core.util.SpringUtil;

/**
 * Long 类型主键的控制器
 *
 * @param <T> 实体类类型
 * @param <S> Service 类型
 */
public interface LongKeyOriginalController<T, S extends IService<T>>
        extends ModelConvertibleController<T
        , S
        , Long
        , OriginalModel<T>
        , OriginalModel<T>
        , OriginalModel<T>> {

    default S getBaseService() {
        Class<Object> interfaceT = BeanUtil.getInterfaceT(this, LongKeyOriginalController.class, 1);
        return (S) SpringUtil.getBean(interfaceT);
    }

    default Class<T> getEntityClass() {
        return BeanUtil.getInterfaceT(this, LongKeyOriginalController.class, 0);
    }
}
