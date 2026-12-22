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

import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase;
import org.postgresql.util.PGobject;

import java.io.Serial;

/**
 * <pre>
 * PGobject 转换成字符串
 * </pre>
 *
 * @author XiJieYin
 * @since 2025/5/16 10:26
 */
@JacksonStdImpl
public class JSONToStringSerializer extends ToStringSerializerBase {

    @Serial
    private static final long serialVersionUID = -9071946361931312356L;

    public static final JSONToStringSerializer instance = new JSONToStringSerializer();

    public JSONToStringSerializer() {
        super(Object.class);
    }

    public JSONToStringSerializer(Class<?> handledType) {
        super(handledType);
    }

    @Override
    public String valueToString(Object o) {
        if (ObjectUtil.isEmpty(o)) {
            return null;
        }
        if (o instanceof PGobject pGobject) {
            if (pGobject.getType().equalsIgnoreCase("json")) {
                return pGobject.getValue();
            }
        }
        return Convert.toStr(o, null);
    }
}
