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

package io.github.taybct.tool.scheduledlogcentralized.service;

import io.github.taybct.tool.scheduledlogcentralized.enums.ScheduledLogCentralizedStatusEnum;
import io.github.taybct.tool.scheduledlogcentralized.entity.ScheduledLogCentralized;

import java.util.Collection;

public interface IScheduledLogCentralizedFinishedActionService {
    /**
     * 插入的消息如果是调用成功需要做什么
     */
    default void afterSuccessed(ScheduledLogCentralized scheduledLogCentralized){
        if (isSuccess(scheduledLogCentralized)) {

        }
    }
    /**
     * 插入的消息如果是调用成功需要做什么
     */
    default void afterSuccessedCollections(Collection<ScheduledLogCentralized> scheduledLogCentralizeds){
        if (isSuccess(scheduledLogCentralizeds)) {

        }
    }

    /**
     * //插入的消息如果是调用失败需要做什么
     * @param scheduledLogCentralized
     */
    default void afterFailed(ScheduledLogCentralized scheduledLogCentralized) {
        if (isFail(scheduledLogCentralized)) {

        }
    }

    /**
     * //插入的消息如果是调用失败需要做什么
     * @param scheduledLogCentralizeds
     */
    default void afterFailedCollections(Collection<ScheduledLogCentralized> scheduledLogCentralizeds) {
        if (isFail(scheduledLogCentralizeds)) {

        }
    }


    default boolean isSuccess(ScheduledLogCentralized log){
        return ScheduledLogCentralizedStatusEnum.SUCCESS.equals(log.getStatus());
    }
    default boolean isSuccess(Collection<ScheduledLogCentralized> logs){
        return logs.stream().anyMatch(item -> {
            return ScheduledLogCentralizedStatusEnum.SUCCESS.equals(item.getStatus());
        });
    }
    default boolean isFail(ScheduledLogCentralized log){
        return ScheduledLogCentralizedStatusEnum.FAILED.equals(log.getStatus());
    }
    default boolean isFail(Collection<ScheduledLogCentralized> logs){
        return logs.stream().anyMatch(item -> {
            return ScheduledLogCentralizedStatusEnum.FAILED.equals(item.getStatus());
        });
    }
}
