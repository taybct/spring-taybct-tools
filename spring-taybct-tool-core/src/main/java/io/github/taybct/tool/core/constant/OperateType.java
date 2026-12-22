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

package io.github.taybct.tool.core.constant;

/**
 * 操作类型
 *
 * @author xijieyin <br> 2022/8/5 18:35
 * @since 1.0.0
 */
public interface OperateType {
    /**
     * 查询
     */
    String QUERY = "QUERY";
    /**
     * 其它
     */
    String OTHER = "OTHER";

    /**
     * 新增
     */
    String INSERT = "INSERT";

    /**
     * 修改
     */
    String UPDATE = "UPDATE";

    /**
     * 删除
     */
    String DELETE = "DELETE";

    /**
     * 授权
     */
    String GRANT = "GRANT";

    /**
     * 导出
     */
    String EXPORT = "EXPORT";

    /**
     * 导入
     */
    String IMPORT = "IMPORT";

    /**
     * 强退
     */
    String FORCE = "FORCE";

    /**
     * 清空数据
     */
    String CLEAN = "CLEAN";
}
