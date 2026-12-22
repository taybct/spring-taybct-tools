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

package io.github.taybct.tool.core.enums;

/**
 * 如果获取不到权限，或者查询不到权限的处理方式，这个一般用于使用 MyBatisPlus 的方法去查询的时候，如果是使用自定义的 SQL，这个就全靠开发人员自己决定怎么使用这个
 * 查询
 *
 * @author XiJieYin <br> 2023/7/6 11:34
 */
public enum DataScopeGetNotDealType {
    /**
     * 允许为空，也就是乐观处理方式，如果没有分配，说明
     */
    ALLOW,
    /**
     * 不允许
     */
    FORBID
}
