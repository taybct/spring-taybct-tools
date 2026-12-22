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
import com.alibaba.fastjson2.JSONArray;
import org.postgresql.util.PGobject;

import java.io.Serial;

/**
 * <pre>
 * 转换成 JSONArray
 * </pre>
 *
 * @author XiJieYin
 * @since 2025/5/28 15:47
 */
public class ToJSONArraySerializer extends ObjectSerializer<JSONArray> {

    public static final ToJSONArraySerializer instance = new ToJSONArraySerializer();

    @Serial
    private static final long serialVersionUID = 327046210918926431L;

    public ToJSONArraySerializer() {
        super(Object.class);
    }

    public ToJSONArraySerializer(Class<?> handledType) {
        super(handledType);
    }

    @Override
    public JSONArray valueConvert(Object o) {
        if (ObjectUtil.isEmpty(o)) {
            return null;
        }
        if (o instanceof PGobject pGobject) {
            if (pGobject.getType().equalsIgnoreCase("json")) {
                return JSONArray.parseArray(pGobject.getValue());
            }
        }
        return JSONArray.parse(Convert.toStr(o));
    }
}
