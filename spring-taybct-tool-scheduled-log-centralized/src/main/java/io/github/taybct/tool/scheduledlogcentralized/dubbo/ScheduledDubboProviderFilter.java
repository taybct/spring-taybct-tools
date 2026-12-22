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

package io.github.taybct.tool.scheduledlogcentralized.dubbo;

import io.github.taybct.tool.scheduledlogcentralized.collector.ScheduledLogCollector;
import io.github.taybct.tool.scheduledlogcentralized.config.ScheduledLogContant;
import io.github.taybct.tool.scheduledlogcentralized.context.ScheduledRunContext;
import io.github.taybct.tool.scheduledlogcentralized.util.ScheduledErrorHolder;
import io.github.taybct.tool.core.util.SpringUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.common.constants.CommonConstants;
import org.apache.dubbo.common.extension.Activate;
import org.apache.dubbo.config.ConfigCenterConfig;
import org.apache.dubbo.rpc.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;

@Activate(group = CommonConstants.PROVIDER)
@Slf4j
@ConditionalOnClass(ConfigCenterConfig.class)
public class ScheduledDubboProviderFilter implements Filter {

    @Override
    public Result invoke(Invoker<?> invoker, Invocation invocation) throws RpcException {

        String runId = RpcContext.getServerAttachment()
                .getAttachment(ScheduledLogContant.DUBBO_MDC_RUN_ID);

        if (runId == null) {
            return invoker.invoke(invocation);
        }

        try {
            ScheduledRunContext.start(
                    runId,
                    RpcContext.getServerAttachment()
                            .getAttachment(ScheduledLogContant.DUBBO_MDC_MODULE),
                    RpcContext.getServerAttachment()
                            .getAttachment(ScheduledLogContant.DUBBO_MDC_METHOD)
            );
            return invoker.invoke(invocation);
        } catch (Throwable t) {
            ScheduledErrorHolder.record(t);
            throw t;
        } finally {
            ScheduledLogCollector collector =
                    SpringUtil.getBean(ScheduledLogCollector.class);
            if (collector != null) {
                collector.collect(runId);
                ScheduledRunContext.clear();
            }else {
                ScheduledRunContext.clear();
                log.error("dubbo日志搜集，获取scheduledLogCollector为null！");
            }
        }
    }
}