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

package io.github.taybct.tool.core.poi.easypoi.support;

import java.util.List;

/**
 * Excel导入处理类
 */
public interface ExcelImpDel {

    /**
     * Excel读取到结果
     *
     * @param list   转换后的实体类List
     * @param params 其它参数
     * @return 是否导入成功
     */
    <T> boolean del(List<T> list, ExcelParamsDTO params);

}
