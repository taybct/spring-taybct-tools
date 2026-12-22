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

package io.github.taybct.tool.scheduledlogcentralized.context;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.IThrowableProxy;
import ch.qos.logback.classic.spi.StackTraceElementProxy;
import ch.qos.logback.core.AppenderBase;
import io.github.taybct.tool.scheduledlogcentralized.config.ScheduledLogContant;
import io.github.taybct.tool.scheduledlogcentralized.util.ScheduledThreadLogBuffer;
import io.github.taybct.tool.core.constant.DateConstants;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScheduledLogCaptureAppender extends AppenderBase<ILoggingEvent> {


    @Override
    protected void append(ILoggingEvent event) {

        String runId = event.getMDCPropertyMap().get(ScheduledLogContant.MDC_RUN_ID);
        if (runId == null) {
            return;
        }
        String nowStr = DateTimeFormatter.ofPattern(DateConstants.format.YYYY_MM_DD_HH_mm_ss).format(LocalDateTime.now());
        StringBuilder sb = new StringBuilder();
        sb.append(nowStr).append("：").append("[").append(event.getLevel()).append("] ")
                .append(event.getFormattedMessage()).append("\n");

        IThrowableProxy tp = event.getThrowableProxy();
        if (tp != null) {
            appendThrowable(sb, tp);
        }

        ScheduledThreadLogBuffer.append(sb.toString());
    }

    private void appendThrowable(StringBuilder sb, IThrowableProxy tp) {
        sb.append(tp.getClassName()).append(": ")
                .append(tp.getMessage()).append("\n");

        for (StackTraceElementProxy p : tp.getStackTraceElementProxyArray()) {
            sb.append("\tat ").append(p.getSTEAsString()).append("\n");
        }

        if (tp.getCause() != null) {
            sb.append("Caused by:\n");
            appendThrowable(sb, tp.getCause());
        }
    }
}