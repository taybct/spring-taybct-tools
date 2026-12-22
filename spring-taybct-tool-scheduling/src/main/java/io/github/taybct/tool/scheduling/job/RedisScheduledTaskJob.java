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

package io.github.taybct.tool.scheduling.job;

import cn.hutool.core.net.NetUtil;
import io.github.taybct.tool.core.constant.CacheConstants;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.env.Environment;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.support.CronExpression;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

/**
 * 基于  Redis 加锁实现分布式定时任务
 *
 * @author xijieyin <br> 2023/3/10 下午4:42
 */
@RequiredArgsConstructor
@Slf4j
public abstract class RedisScheduledTaskJob extends AbstractScheduledTaskJob {

    final RedisTemplate<String, String> redisTemplate;

    final Environment env;

    /**
     * 获取最小的缓存时间,这是个阈值,意思是比这个值还小就没必要再缓存了
     *
     * @return 默认是 5 秒
     */
    protected long getMinCacheTime() {
        return 5L;
    }

    @SneakyThrows
    @Override
    public void run() {
        String ip = NetUtil.getLocalhost().getHostAddress();
        String hostName = NetUtil.getLocalhost().getHostName();
        String port = env.getProperty("server.port", "8080");
        String cacheKey = CacheConstants.Scheduled.PREFIX + getTaskConfig().getUniKey() + ":" + getTaskConfig().getTaskKey();
        String serve = String.format("%s[%s]:%s", ip, hostName, port);
        // 未来的秒数
        long l = Objects.requireNonNull(CronExpression.parse(getTaskConfig().getCron()).next(LocalDateTime.now()))
                .toEpochSecond(ZoneOffset.of("+8"));
        // 当前的
        long i = l - LocalDateTime.now().toEpochSecond(ZoneOffset.of("+8"));
        if (Boolean.TRUE.equals(redisTemplate.opsForValue().setIfAbsent(cacheKey, serve, i, TimeUnit.SECONDS))) {
            try {
                super.run();
            } finally {
                // 未来的秒数
                l = Objects.requireNonNull(CronExpression.parse(getTaskConfig().getCron()).next(LocalDateTime.now()))
                        .toEpochSecond(ZoneOffset.of("+8"));
                // 当前的
                i = l - LocalDateTime.now().toEpochSecond(ZoneOffset.of("+8"));
                // 这里留个阈值,剩余比这个值少也就没有设置的必要了
                if (i <= getMinCacheTime()) {
                    redisTemplate.delete(cacheKey);
                } else {
                    if (i - getMinCacheTime() > 0) {
                        redisTemplate.opsForValue().set(cacheKey
                                , serve
                                , i - getMinCacheTime(), TimeUnit.SECONDS);
                    }
                }
            }
        } else {
            String s = redisTemplate.opsForValue().get(cacheKey);
            log.warn("当前任务[{}]已经在服务[{}]启动!", (getTaskConfig().getUniKey() + ":" + getTaskConfig().getTaskKey()), s);
            if (Optional.of(redisTemplate.getExpire(cacheKey, TimeUnit.SECONDS)).orElse(0L) < 0L) {
                // 可能会生成一些 -1 的异常数据，这里如果发现了，可以及时删除
                redisTemplate.delete(cacheKey);
            }
        }
    }
}
