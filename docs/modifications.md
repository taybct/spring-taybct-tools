# 第三方代码修改说明（Modifications）

依据 Apache License 2.0 第 4(b) 条，本文件记录本项目对复制或改编的第三方开源代码所做的修改。
被复制的文件均保留了原始版权与许可声明（`AbstractDataBufferDecoder.java` 的声明已在本分支补回）。

## 1. AbstractDataBufferDecoder.java

- 文件：`spring-taybct-tool-core/src/main/java/org/springframework/core/codec/AbstractDataBufferDecoder.java`
- 来源：Spring Framework（`org.springframework.core.codec.AbstractDataBufferDecoder`）
- 版权：Copyright 2002-2024 the original author or authors
- 许可证：Apache License 2.0
- 修改内容：
  - `maxInMemorySize` 由实例字段改为 `static` 字段，并在相关方法中通过类名访问。
  - 复制时遗漏的原始版权与许可声明已补回文件头。

## 2. SentinelFeign.java

- 文件：`spring-taybct-tool-cloud/src/main/java/com/alibaba/cloud/sentinel/feign/SentinelFeign.java`
- 来源：Spring Cloud Alibaba
- 版权：Copyright 2013-2023 the original author or authors
- 许可证：Apache License 2.0
- 修改内容：`field.setAccessible(true)` 改为 `field.trySetAccessible()`，适配高版本 JDK 的强封装限制。

## 3. BaseBuilder.java

- 文件：`spring-taybct-tool-cloud/src/main/java/feign/BaseBuilder.java`
- 来源：OpenFeign
- 版权：Copyright 2012-2023 The Feign Authors
- 许可证：Apache License 2.0
- 修改内容：`field.setAccessible(true)` 改为 `field.trySetAccessible()`，适配高版本 JDK 的强封装限制。

## 4. MybatisMapperProxy.java

- 文件：`spring-taybct-tool-core/src/main/java/com/baomidou/mybatisplus/core/override/MybatisMapperProxy.java`
- 来源：MyBatis-Plus
- 版权：Copyright (c) 2011-2022, baomidou (jobob@qq.com)
- 许可证：Apache License 2.0
- 修改内容：`lookup.setAccessible(true)` 改为 `lookup.trySetAccessible()`，适配高版本 JDK 的强封装限制。

## 5. ReflectLambdaMeta.java

- 文件：`spring-taybct-tool-core/src/main/java/io/github/taybct/tool/core/mybatis/util/ReflectLambdaMeta.java`
- 来源：MyBatis-Plus
- 版权：Copyright (c) 2011-2023, baomidou (jobob@qq.com)
- 许可证：Apache License 2.0
- 修改内容：包名调整为 `io.github.taybct.tool.core.mybatis.util`。

## 6. LGPL-3.0 文件（保留原始许可，未改文件头）

以下文件源自 SpringBlade / mica 开源项目（作者 DreamLu 卢春梦），使用 GNU Lesser General Public License 3.0，非 Apache License 2.0。本仓库保留其原始版权与许可声明，未覆盖为 Apache 2.0 文件头：

- `spring-taybct-tool-core/src/main/java/io/github/taybct/tool/core/redis/RedisKeySerializer.java`
- `spring-taybct-tool-core/src/main/java/io/github/taybct/tool/core/util/ClassUtil.java`
- `spring-taybct-tool-core/src/main/java/io/github/taybct/tool/core/util/StringPool.java`

注意：上述文件与项目整体 Apache 2.0 许可存在差异，再分发时需遵守 LGPL 3.0 的要求；建议后续评估替换或取得授权。
