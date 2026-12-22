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

package io.github.taybct.tool.cloud.dubbo.serializer;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import org.apache.dubbo.common.serialize.support.SerializationOptimizer;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * 注册被序列化类
 *
 * <br>
 *
 * <a href="https://cn.dubbo.apache.org/zh-cn/overview/mannual/java-sdk/advanced-features-and-usage/performance/serialization/">dubbo 官方文档</a>
 * <p>
 * 要让Kryo和FST完全发挥出高性能，最好将那些需要被序列化的类注册到dubbo系统中
 * </p>
 *
 * @author XiJieYin <br> 2024/5/16 16:02
 */
public class KryoSerializationOptimizerImpl implements SerializationOptimizer {

    public Collection<Class<?>> getSerializableClasses() {
        Set<Class<?>> classes = new LinkedHashSet<>();
        classes.add(JSONObject.class);
        classes.add(JSONArray.class);
        // TODO 可以继续添加很多类型
        return classes;
    }
}
