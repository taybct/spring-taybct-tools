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

import java.io.Serializable;

/**
 * 操作状态
 *
 * @param code        代码
 * @param intCode     数字代码
 * @param description 描述
 * @author xijieyin <br> 2022/8/5 18:32
 * @since 1.0.0
 */
public record OperateStatus(String code, int intCode, String description) implements Serializable {
    /**
     * 正常
     */
    public static final OperateStatus SUCCESS = new OperateStatus("SUCCESS", 1, "正常");
    /**
     * 失败
     */
    public static final OperateStatus FAILED = new OperateStatus("FAILED", 0, "失败");

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        OperateStatus that = (OperateStatus) obj;
        return this.intCode() == that.intCode;
    }

    @Override
    public int hashCode() {
        return this.code().hashCode();
    }
}
