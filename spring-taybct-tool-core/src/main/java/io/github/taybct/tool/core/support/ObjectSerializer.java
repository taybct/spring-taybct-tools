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

package io.github.taybct.tool.core.support;

import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;
import java.io.Serial;

/**
 * <pre>
 * 对象序列化
 * </pre>
 *
 * @author XiJieYin
 * @since 2025/5/28 15:31
 */
public abstract class ObjectSerializer<T>
        extends StdSerializer<Object> {

    @Serial
    private static final long serialVersionUID = 1348042087372944298L;

    protected ObjectSerializer(Class<?> t) {
        super(t, false);
    }

    @Override
    public boolean isEmpty(SerializerProvider prov, Object value) {
        return ObjectUtil.isEmpty(valueConvert(value));
    }

    @Override
    public void serialize(Object value, JsonGenerator gen, SerializerProvider provider) throws IOException {
        gen.writeObject(valueConvert(value));
    }

    public abstract T valueConvert(Object value);

}
