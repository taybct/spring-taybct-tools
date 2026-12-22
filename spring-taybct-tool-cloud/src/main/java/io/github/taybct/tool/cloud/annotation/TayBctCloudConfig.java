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

package io.github.taybct.tool.cloud.annotation;


import io.github.taybct.tool.cloud.config.FeignAutoConfiguration;
import io.github.taybct.tool.core.config.ApplicationConfig;
import io.github.taybct.tool.core.constant.AppConstants;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Import;
import org.springframework.core.annotation.AliasFor;
import org.springframework.scheduling.annotation.EnableAsync;

import java.lang.annotation.*;

/**
 * spring boot 项目 启动需要的一些配置
 *
 * @author xijieyin <br> 2022/8/5 20:06
 * @since 1.0.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
// 可以让指定的注解在某个类上使用后，这个类的子类也将自动被该注解标记
@Inherited
// 表示通过 aop 框架暴露该代理对象, AopContext 能够访问
@EnableAspectJAutoProxy(exposeProxy = true)
// 开启线程异步执行
@EnableAsync
// nacos 热加载
@RefreshScope
// 自动加载应用配置和 Feign 配置
@Import({ApplicationConfig.class, FeignAutoConfiguration.class})
@EnableDiscoveryClient
// 组合注解，减少 Feign 的 basePackages 配置，大家默认都用 AppConstants.BASE_PACKAGES 就行了
@EnableFeignClients
public @interface TayBctCloudConfig {

    String[] value() default {};

    @AliasFor(annotation = EnableFeignClients.class)
    String[] basePackages() default {AppConstants.BASE_PACKAGES};

    @AliasFor(annotation = EnableFeignClients.class)
    Class<?>[] basePackageClasses() default {};

    @AliasFor(annotation = EnableFeignClients.class)
    Class<?>[] defaultConfiguration() default {};

    @AliasFor(annotation = EnableFeignClients.class)
    Class<?>[] clients() default {};

}
