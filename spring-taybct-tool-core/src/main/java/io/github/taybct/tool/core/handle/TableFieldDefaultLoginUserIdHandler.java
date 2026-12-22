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

import io.github.taybct.tool.core.bean.ISecurityUtil;
import io.github.taybct.tool.core.config.TableFieldDefaultHandler;
import io.github.taybct.tool.core.util.SpringUtil;

import java.io.Serializable;

/**
 * 登录用户 id 处理器
 *
 * @author XiJieYin <br> 2023/7/3 19:35
 */
public interface TableFieldDefaultLoginUserIdHandler extends TableFieldDefaultHandler<Serializable> {

    @Override
    default Serializable get(Object entity) {
        try {
            ISecurityUtil securityUtil = SpringUtil.getBean(ISecurityUtil.class);
            return (Long) securityUtil.getLoginUser().getUserId();
        } catch (Exception e) {
            return null;
        }
    }

}
