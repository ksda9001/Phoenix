# Phoenix（Project Phoenix / Spirit of Fire）

[English](README.en.md)

一个基于 Spring Boot 的 Web 管理系统，围绕赛事或活动报名、个人与团队成员资料、获奖记录及管理审批展开。仓库当前版本由 Maven POM 标记为 1.25.0。

## 第一次体验：从活动建档到报名

这个系统适合活动/赛事的维护者，而不是通用 CMS。一个本地练习流程是：

1. 使用独立测试数据库与测试账户打开配置的本地服务；首页、登录与注册入口由 CommonController 提供。
2. 管理侧创建一项虚构活动（例如“测试活动 A”）并核对它出现在活动列表。
3. 使用测试成员账号完善个人/团队资料并尝试报名，在管理侧查看报名及审批记录。
4. 查看个人或团队的获奖记录，并在相应模块验证导出是否生成符合预期的文件。不要录入真实个人资料。

数据库连接配置由 application.properties 的 spring.datasource.druid.* 字段指定，服务端口由 server.port 指定；不要复制历史凭据。若启动时报连接失败，应检查测试数据库是否可连通；若页面报表/字段不存在，说明仍需匹配 Mapper 所需的完整表结构。当前仓库没有已验证的一键造库或种子数据脚本。

## 功能模块

| 模块 | 说明 |
| --- | --- |
| 用户与管理员 | 注册、登录、资料编辑、用户管理与状态维护 |
| 活动管理 | 活动创建、列表、编辑与删除 |
| 报名与审批 | 个人及团队报名记录、审批和取消 |
| 获奖记录 | 个人及团队获奖资料管理 |
| 文档导出 | PDF、Excel 相关服务和导出逻辑 |

## 技术栈

- Java 21、Maven、Spring Boot 3.3.5、Thymeleaf
- MyBatis、PageHelper、Druid、MariaDB JDBC
- Apache Shiro 鉴权
- Apache POI、iText、CommonMark 等文档处理库

## 本地开发

1. 安装 JDK 21 和 Maven。
2. 准备独立的测试数据库及符合 Mapper 定义的表结构；当前仓库未提供完整的数据库初始化迁移。
3. 检查 [application.properties](src/main/resources/application.properties) 的数据库和服务配置，使用自有、最小权限的测试账户。不要复用历史源码中的任何账户信息或凭据。
4. 在根目录执行 Maven 构建：

```sh
mvn clean package
```

Spring Boot 启动类为 [PhoenixMainApplication.java](src/main/java/com/phoenix/PhoenixMainApplication.java)。在正确配置测试环境后，可尝试 `mvn spring-boot:run`。本次没有实际构建、启动应用或连接数据库。

## 目录结构

| 路径 | 作用 |
| --- | --- |
| [src/main/java/com/phoenix](src/main/java/com/phoenix) | 控制器、服务、实体、Mapper 与配置 |
| [src/main/resources/mapper](src/main/resources/mapper) | MyBatis SQL 映射 |
| [src/main/resources/templates](src/main/resources/templates) | Thymeleaf 管理与用户页面 |
| [src/main/resources/static](src/main/resources/static) | Web 静态资源及第三方 UI 组件 |
| [pom.xml](pom.xml) | Maven 依赖及构建配置 |

## 数据安全和许可

旧版本配置中可能存在不适合公开部署的账户信息；使用前应进行凭据与权限审计，避免真实个人信息进入开发环境。本仓库未发现顶层许可证文件；内置第三方组件的各自许可证仍以原文件为准。
