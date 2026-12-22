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

package io.github.taybct.tool.core.message;

import java.io.Serializable;
import java.util.function.Supplier;

/**
 * <pre>
 * 消息类型
 * </pre>
 *
 * @param messageClass 消息类型
 * @param prefix       生成临时文件的前缀
 * @param fileName     生成文件名
 * @param suffix       生成临时文件的后缀
 * @author XiJieYin
 * @since 2024/9/1 00:48
 */
public record MessageType(Class<? extends Message> messageClass, String prefix, String fileName,
                          String suffix) implements Serializable {

    /**
     * 比较是否是这个类型的
     *
     * @param messageClass 消息类型
     * @return 是否
     */
    public boolean supports(Class<? extends Message> messageClass) {
        return this.messageClass().equals(messageClass);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        MessageType that = (MessageType) obj;
        return this.messageClass().equals(that.messageClass())
                && this.prefix().equals(that.prefix())
                && this.suffix().equals(that.suffix());
    }

    @Override
    public int hashCode() {
        return this.messageClass().hashCode();
    }
}
