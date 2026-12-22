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

package io.github.taybct.tool.launch.filter;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;

public class MdcAbsentFilter extends Filter<ILoggingEvent> {

    private String key;

    public void setKey(String key) {
        this.key = key;
    }

    @Override
    public FilterReply decide(ILoggingEvent event) {

        if (key == null) {
            return FilterReply.NEUTRAL;
        }

        String val = event.getMDCPropertyMap().get(key);

        return val == null ? FilterReply.ACCEPT : FilterReply.DENY;
    }
}