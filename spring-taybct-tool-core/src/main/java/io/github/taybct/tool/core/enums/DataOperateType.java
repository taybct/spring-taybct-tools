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
 * 数据库操作类型
 *
 * @author XiJieYin <br> 2023/1/29 16:12
 */
public final class DataOperateType {
    /**
     * 其它
     */
    public static final int OTHER = -1;
    /**
     * 查询
     */
    public static final int QUERY = 0;
    /**
     * 新增
     */
    public static final int INSERT = 1;

    /**
     * 修改
     */
    public static final int UPDATE = 2;

    /**
     * 删除
     */
    public static final int DELETE = 3;

    /**
     * 清空数据
     */
    public static final int CLEAN = 4;

}
