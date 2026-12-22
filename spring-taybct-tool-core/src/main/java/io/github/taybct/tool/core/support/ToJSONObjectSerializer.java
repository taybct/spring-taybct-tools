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
import com.alibaba.fastjson2.JSONObject;
import org.postgresql.util.PGobject;

import java.io.Serial;

/**
 * <pre>
 * 转换成 JSONObject
 * </pre>
 *
 * @author XiJieYin
 * @since 2025/5/28 15:47
 */
public class ToJSONObjectSerializer extends ObjectSerializer<JSONObject> {

    public static final ToJSONObjectSerializer instance = new ToJSONObjectSerializer();
    @Serial
    private static final long serialVersionUID = 2336542629402174543L;

    public ToJSONObjectSerializer() {
        super(Object.class);
    }

    public ToJSONObjectSerializer(Class<?> handledType) {
        super(handledType);
    }

    @Override
    public JSONObject valueConvert(Object o) {
        if (ObjectUtil.isEmpty(o)) {
            return null;
        }
        if (o instanceof PGobject pGobject) {
            if (pGobject.getType().equalsIgnoreCase("json")) {
                return JSONObject.parseObject(pGobject.getValue());
            }
        }
        return JSONObject.parse(Convert.toStr(o));
    }
}
