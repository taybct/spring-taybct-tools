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

package io.github.taybct.tool.core.bean.validated;

/**
 * 校验分组，新增的时候的校验<br>
 * {@link org.springframework.validation.annotation.Validated} 里面的有做详细的说明
 * 意思是他做校验的时候会根据分组的不同对不同的字段做校验
 * 包下面的这些注释里面都有一个 {@code Class<?>[] groups() default { };}，可以用来指定类型
 *
 * @author xijieyin <br> 2022/8/5 14:45
 * @see org.springframework.validation.annotation.Validated
 * @since 1.0.0
 */
public interface InsertGroup {
}
