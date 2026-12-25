# Spring TayBct Tools

[![License](https://img.shields.io/badge/license-Apache--2.0-blue.svg)](./LICENSE)
[![GitHub stars](https://img.shields.io/github/stars/taybct/spring-taybct-tools?color=fa6470&style=flat)](https://github.com/taybct/spring-taybct-tools/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/taybct/spring-taybct-tools?style=flat)](https://github.com/taybct/spring-taybct-tools/network/members)

#### 介绍

Spring TayBct Tools 是一个Spring 业务组件基础集成的工具类库，对一些常用的中间件做了基础的常用的集成，并且提供一些业务开发过程中常用的功能模块集成，开箱即用。

#### 软件架构

- 基于 spring boot 开发，版本和 spring boot 大版本基本同步，例如 spring-taybct 3.5.x -> spring-boot 3.5.x.
- 适配一些 spring 相关的基础组件的简单基础集成

#### 安装教程

maven 引入依赖

```xml
<dependencyManagement>
   <dependencies>
      <!--工具类依赖版本管理-->
      <dependency>
         <groupId>io.github.taybct</groupId>
         <artifactId>spring-taybct-tools-dependencies</artifactId>
         <version>${project.version}</version>
         <type>pom</type>
         <scope>import</scope>
      </dependency>
   </dependencies>
</dependencyManagement>
```

#### 使用说明

1. 只是工具类不是运行的代码
2. 没有业务的代码，全是工具类
3. 不引入对应的需要的依赖一些功能就是无效的

#### 参与贡献

1. Fork 本仓库
2. 新建 Feat_xxx 分支
3. 提交代码
4. 新建 Pull Request
5. 请不要用「同包同名类」覆盖框架代码（classpath 同名遮蔽）：在业务项目里新建与框架 jar 内类**同 FQCN**的类（如框架实现包 `io.github.taybct.tool.*`、旧版 `io.github.mangocrisp.*` 下的类）会覆盖类优先加载，让框架升级静默失效（官方 BUG 修复与安全补丁被绕过），也会让问题定位和升级 diff 变得困难。注意约束只针对框架实现包：业务代码写在脚手架业务包（`io.github.taybct.module.*`、`io.github.taybct.admin.*` 等）或自己的根包下不受影响。遇到框架 BUG 或需要定制时：
   - 行为替换：优先使用框架扩展点（接口 + 默认实现、`@ConditionalOnMissingBean`、配置项），在自己的业务包下注册 Bean；
   - 框架缺陷或缺少扩展点：提 Issue / PR 修复本仓库（附最小复现），修复随版本发布，所有使用者受益；
   - 临时绕行：在自己的业务包下继承/组合框架类，并记录到 `_ini/patches/`，升级时重新核对，不要复制框架类到 `io.github.taybct.tool.*` 等框架实现包下。

#### 历史发行版本

[Release](https://mangocrisp.github.io/code/taybct/3.5.x/release/)

#### 免责声明

本项目所有依赖包都是互联网能找到的，不能保证没有漏洞，源码也不能百分百保证没有
BUG，谁都不能保证，所以，如果用于生产环境，出现了什么问题，本项目方不负任何责任，但是可以提供友情技术帮助和支持，你可以在项目的
Issues 提出你的问题

## 许可证

本项目基于 [Apache License 2.0](./LICENSE) 开源。
再分发时请保留 `LICENSE` 和 `NOTICE` 文件，第三方代码修改说明见 `docs/modifications.md`。