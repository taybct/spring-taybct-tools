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
import io.github.taybct.tool.core.bean.ModelConvertible;
import io.github.taybct.tool.core.util.BeanUtil;
import io.github.taybct.tool.core.util.SpringUtil;

/**
 * Long 类型 key 请求模型转换 Controller
 *
 * @param <T>  实体类
 * @param <S>  Service
 * @param <QM> 查询模型
 * @param <AM> 新增模型
 * @param <UM> 删除模型
 */
public interface LongKeyConvertibleController<T
        , S extends IService<T>
        , QM extends ModelConvertible<? extends T>
        , AM extends ModelConvertible<? extends T>
        , UM extends ModelConvertible<? extends T>>
        extends ModelConvertibleController<T
        , S
        , Long
        , QM
        , AM
        , UM> {

    default S getBaseService() {
        Class<Object> interfaceT = BeanUtil.getInterfaceT(this, LongKeyConvertibleController.class, 1);
        return (S) SpringUtil.getBean(interfaceT);
    }

    default Class<T> getEntityClass() {
        return BeanUtil.getInterfaceT(this, LongKeyConvertibleController.class, 0);
    }
}
