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

package io.github.taybct.tool.core.bean;

import com.baomidou.mybatisplus.annotation.TableLogic;
import io.github.taybct.tool.core.annotation.TableFieldDefault;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

/**
 * 逻辑删除实体类
 *
 * @author xijieyin <br> 2022/8/5 17:37
 * @since 1.0.0
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DeleteLogicEntity<P extends Serializable, U extends Serializable> extends BaseEntity<P, U> {

    @Serial
    private static final long serialVersionUID = -8562886762482129322L;
    /**
     * 状态[0:未删除,1:删除]
     */
    @TableLogic
    @Schema(description = "是否已删除")
    @TableFieldDefault("0")
    private Byte isDeleted;

}
