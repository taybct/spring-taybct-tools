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

package io.github.taybct.tool.core.ds;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * PreparedStatement 参数设置
 *
 * @author XiJieYin <br> 2024/4/18 14:11
 */
@FunctionalInterface
public interface PreparedStatementSetter {

    /**
     * Set parameter values on the given PreparedStatement.
     *
     * @param ps the PreparedStatement to invoke setter methods on
     * @throws SQLException if an SQLException is encountered
     *                      (i.e. there is no need to catch SQLException)
     */
    void setValues(PreparedStatement ps) throws SQLException;
}
