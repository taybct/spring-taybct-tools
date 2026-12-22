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

package io.github.taybct.tool.core.ds.sync;

/**
 * 目标数据库类型
 */
public interface DriverType {
    /**
     * mysql 5.x 版本（旧版驱动）
     */
    String mysql = "com.mysql.jdbc.Driver";
    /**
     * mysql 8.x 版本（新版驱动）
     */
    String mysqlCJ = "com.mysql.cj.jdbc.Driver";
    /**
     * oracle 6.x 版本（旧版驱动）
     */
    String oracle6andBefore = "oracle.jdbc.driver.OracleDriver";
    /**
     * oracle 7.x 版本（新版驱动）
     */
    String oracle7AndThen = "oracle.jdbc.OracleDriver";
    /**
     * postgresql
     */
    String postgresSQL = "org.postgresql.Driver";

}
