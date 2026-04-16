# 🐶 小楼 API 开放平台

> 一个完整的 API 开放平台，支持接口发布、调用、计费与管理。
>
> 作者：[小楼](https://github.com/TheChosenOne666)

## 📖 项目简介

小楼 API 开放平台是一个基于 Spring Boot + React 的全栈项目，提供 API 接口的注册、发布、在线调试、调用统计、计费管理等功能。用户可以通过平台浏览和调用已发布的 API 接口，管理员可以管理接口信息和监控调用数据。

平台采用 **网关鉴权 + AK/SK 签名** 的安全机制，确保每次接口调用都经过身份验证和权限校验。

## 🏗️ 系统架构

```
┌─────────────┐     ┌──────────────────┐     ┌──────────────────┐
│   前端 (React) │────▶│   API 网关 (Gateway)  │────▶│  模拟接口服务 (Interface) │
└─────────────┘     └──────────────────┘     └──────────────────┘
                           │
                    AK/SK 签名鉴权
                    调用次数校验
                    Dubbo RPC 调用
                           │
                    ┌──────▼──────┐
                    │  后端主服务  │
                    └──────┬──────┘
                           │
              ┌────────────┼────────────┐
              ▼            ▼            ▼
          MySQL         Redis      Elasticsearch
```

## 📁 项目结构

```
xiaolou-api/
├── dogapi-backend/            # 后端主服务
│   ├── src/                   # 核心业务代码
│   │   ├── controller/        # 控制层（用户、接口、帖子等）
│   │   ├── service/           # 服务层
│   │   ├── mapper/            # 数据访问层
│   │   ├── model/             # 实体、DTO、VO
│   │   ├── config/            # 配置类（CORS、COS、Redis 等）
│   │   ├── aop/               # 切面（鉴权、日志）
│   │   └── gateway/           # Dubbo 服务提供者
│   ├── dogapi-client-sdk/     # 客户端 SDK（自动注册 Starter）
│   ├── dogapi-common/         # 公共模块（实体、内部接口）
│   ├── dogapi-gateway/        # API 网关（Spring Cloud Gateway）
│   ├── dogapi-interface/      # 模拟接口服务
│   └── sql/                   # 数据库初始化脚本
│
└── dogapi-frontend/           # 前端（Ant Design Pro）
    ├── config/                # 路由、代理、主题配置
    ├── src/
    │   ├── pages/             # 页面
    │   │   ├── Index/         # 首页（接口浏览）
    │   │   ├── InterfaceInfo/ # 接口详情
    │   │   ├── Admin/         # 管理后台
    │   │   │   ├── InterfaceInfo/    # 接口管理
    │   │   │   └── InterfaceAnalysis/# 接口分析
    │   │   └── User/Login/    # 登录页
    │   ├── services/          # API 请求
    │   └── components/        # 通用组件
    └── mock/                  # Mock 数据
```

## ✨ 核心功能

| 功能 | 说明 |
|------|------|
| 🔑 用户注册登录 | 基于 Spring Session + Redis 的分布式登录 |
| 📋 接口管理 | 接口的增删改查、上线/下线 |
| 🔍 接口浏览 | 首页展示可用接口列表 |
| 🚀 在线调用 | 通过 SDK 或在线调试调用接口 |
| 🛡️ 网关鉴权 | AK/SK 签名验证 + 调用次数校验 |
| 📊 接口分析 | 调用次数统计与可视化 |
| 💰 调用计费 | 按次计费，支持分配和限制调用次数 |
| 📝 帖子系统 | 社区帖子发布、点赞、收藏 |
| 🔍 ES 搜索 | Elasticsearch 全文检索帖子 |
| ☁️ 文件上传 | 腾讯云 COS 对象存储 |

## 🛠️ 技术栈

### 后端

| 技术 | 说明 |
|------|------|
| Spring Boot 2.7 | 基础框架 |
| Spring Cloud Gateway | API 网关 |
| Dubbo | RPC 框架（内部服务调用） |
| MyBatis Plus | ORM 框架 |
| MySQL | 关系型数据库 |
| Redis | 缓存 + 分布式 Session |
| Elasticsearch | 搜索引擎 |
| RabbitMQ | 消息队列 |
| 腾讯云 COS | 对象存储 |
| Swagger + Knife4j | 接口文档 |
| Docker | 容器化部署 |

### 前端

| 技术 | 说明 |
|------|------|
| React | UI 框架 |
| Ant Design Pro | 企业级前端方案 |
| UmiJS | 路由与构建 |
| TypeScript | 类型安全 |

## 🚀 快速开始

### 环境要求

- Java 17+
- MySQL 8.0+
- Redis 6.0+
- Node.js 16+
- Maven 3.6+

### 1. 克隆项目

```bash
git clone https://github.com/TheChosenOne666/xiaolou-api.git
cd xiaolou-api
```

### 2. 初始化数据库

执行 `dogapi-backend/sql/create_table.sql` 创建数据库和表。

### 3. 配置后端

修改 `dogapi-backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/dogapi
    username: root
    password: your_password
  redis:
    host: localhost
    port: 6379
    password: your_redis_password
```

### 4. 启动后端

```bash
cd dogapi-backend
mvn spring-boot:run
```

访问接口文档：`http://localhost:7529/api/doc.html`

### 5. 启动前端

```bash
cd dogapi-frontend
npm install
npm run start:dev
```

访问前端页面：`http://localhost:8000`

## 📦 客户端 SDK

项目内置了 `dogapi-client-sdk`，可作为 Spring Boot Starter 自动注入：

```java
@Autowired
private DogApiClient dogApiClient;

// 调用接口
String result = dogApiClient.getNameByGet("xiaolou");
```

只需在 `application.yml` 中配置 AK/SK：

```yaml
dogapi:
  client:
    access-key: your_access_key
    secret-key: your_secret_key
```

## 🔐 安全机制

1. **AK/SK 认证**：每个用户分配独立的 AccessKey / SecretKey
2. **签名校验**：请求通过 HMAC 签名防篡改
3. **时间戳防重放**：5 分钟内有效，防止重放攻击
4. **随机数防重放**：Nonce 机制防止重复请求
5. **网关统一鉴权**：所有请求经过 Gateway 统一拦截校验
6. **IP 白名单**：限制访问来源

## 📄 License

MIT License

---

⭐ 如果这个项目对你有帮助，欢迎 Star 支持！
