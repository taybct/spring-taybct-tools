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

package io.github.taybct.tool.core.enhance;

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * 默认的方法增强处理器
 *
 * @author XiJieYin <br> 2024/4/19 15:17
 */
@Getter
public class DefaultMethodEnhanceHandler implements Serializable {

    @Serial
    private static final long serialVersionUID = -1136397121651304340L;

    List<IMethodEnhanceHandler> handlerList = new ArrayList<>();

    public List<IMethodEnhanceHandler> add(IMethodEnhanceHandler methodEnhanceHandler) {
        this.handlerList.add(methodEnhanceHandler);
        return this.handlerList;
    }

    public List<IMethodEnhanceHandler> add(int index, IMethodEnhanceHandler methodEnhanceHandler) {
        this.handlerList.add(index, methodEnhanceHandler);
        return this.handlerList;
    }

    public List<IMethodEnhanceHandler> addAll(Collection<IMethodEnhanceHandler> methodEnhanceHandler) {
        this.handlerList.addAll(methodEnhanceHandler);
        return this.handlerList;
    }

    public List<IMethodEnhanceHandler> addAll(int index, Collection<IMethodEnhanceHandler> methodEnhanceHandler) {
        this.handlerList.addAll(index, methodEnhanceHandler);
        return this.handlerList;
    }


}
