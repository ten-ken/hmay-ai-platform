# ⭐ hmay-ai-platform

> **企业级微服务 AI 平台脚手架**  
> 基于 Spring Cloud Alibaba & Spring AI 构建，为业务提供开箱即用的 AI 工作流与分布式架构底座。

[![JDK](https://img.shields.io/badge/JDK-21-orange.svg)]()
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.0-green.svg)]()
[![License](https://img.shields.io/badge/License-GPL%203.0-blue.svg)]()

---

## 核心特性

| 特性维度 | 说明 |
| :--- | :--- |
| 微服务架构 | 基于 Spring Cloud Alibaba 2025，集成 Nacos、Sentinel、Seata 等核心组件 |
| AI 深度融合 | 原生集成 Spring AI & LangChain4j，支持 LLM 接入与 Agent 工作流编排 |
| 安全与鉴权 | 完善的 RBAC 权限模型，JWT 认证，网关统一拦截 |
| 全链路追踪 | 集成 Micrometer Tracing + Zipkin，实现分布式调用可视化 |
| 开箱即用 | 提供 Docker Compose 一键编排，数据库脚本，标准化目录结构 |

---

## 项目结构

采用**模块化单体**+**微服务**演进式的架构，职责清晰，易于拆分和维护。

```text
hmay-ai-platform/
├── infra/                        # 基础设施
│   ├── docker-compose.yml        # 一键启动环境(MySQL/Redis/Nacos/Seata)
│   └── sql/hmay_init.sql          # 数据库初始化脚本
├── hmay-common/                  # 公共基础
│   └── ...                       # Entity / Exception / Utils / Constants
├── hmay-gateway/                 # 网关层(Port: 8000)
│   └── ...                       # 路由转发、鉴权校验、跨域处理
├── hmay-auth-service/            # 认证服务 (Port: 8001)
│   └── ...                       # JWT 签发、OAuth2、用户认证
├── hmay-business-service/        # 业务服务 (Port: 8002)
│   └── ...                       # RBAC 模型、部门、角色、菜单、字典
├── hmay-ai-service/              # AI 服务 (Port: 8003)
│   └── ...                       # LLM 调用、流式输出(SSE)、Agent 编排
├── hmay-ui/                      # 前端工程
└── pom.xml                       # Maven 根配置(Dependency Management)
```

---

## 技术栈矩阵

| 技术领域 | 核心技术 | 版本号           | 说明 |
| :--- | :--- |:--------------| :--- |
| **Core** | **Java** | `17+` (推荐21)  | 运行时环境 |
| | **Spring Boot** | `3.5.0`       | 基础框架 |
| | **Spring Cloud** | `2025.0.0`    | 微服务全家桶 |
| | **Spring Cloud Alibaba** | `2025.0.0.0`  | 注册/配置中心 |
| **AI** | **Spring AI** | `1.0.0-M6`    | 统一 AI 抽象 |
| | **LangChain4j** | `1.0.0-beta1` | AI 工作流/Agent |
| **Data** | **MyBatis-Plus** | `3.5.10.1`    | 持久层框架 |
| | **MySQL** | `8.0+`        | 关系型数据库 |
| | **Redis** | `7.0+`        | 缓存与会话 |
| **Distributed** | **Seata** | `2.0.0`       | 分布式事务(AT) |
| | **Sentinel** | `1.8.6`       | 流量卫兵 |
| **Observability** | **Micrometer Tracing** | `1.5.0`       | 链路追踪 |
| | **Zipkin** | `3.5.0`       | 链路可视化 |
| **Tools** | **Hutool** | `5.8.34`      | 工具类库 |
| | **Knife4j** | `4.5.0`       | API 文档 |

---

## 端口映射表

| 组件分类 | 服务/中间件 | 端口号 | 说明 |
| :--- | :--- | :--- | :--- |
| **基础设施** | **MySQL** | `3306` | 关系型数据库 |
| **基础设施** | **Redis** | `6379` | 缓存与 Session 存储 |
| **基础设施** | **Nacos** | `8848` / `9848` | 注册与配置中心(gRPC) |
| **基础设施** | **Seata TC** | `8091` / `58080` | 分布式事务协调器 |
| **基础设施** | **Zipkin** | `9411` | 链路追踪 UI |
| **微服务** | **Gateway** | `8000` | API 网关 (统一入口) |
| **微服务** | **Auth Service** | `8001` | 认证与授权服务 |
| **微服务** | **Business Service** | `8002` | 核心业务逻辑服务 |
| **微服务** | **AI Service** | `8003` | AI 对话与工作流服务 |

---

## 快速启动

### 1. 启动基础设施

确保已安装 Docker，一键拉起所有中间件：

```bash
cd infra
docker compose up -d
```

> 启动后访问：
> * **Nacos**: http://localhost:8848/nacos (nacos/nacos)
> * **Zipkin**: http://localhost:9411

### 2. 初始化数据库

执行 SQL 脚本初始化业务库与配置表：

```bash
mysql -u root -proot123 < infra/sql/hmay_init.sql
```

### 3. 编译与运行

```bash
# 全量编译
mvn clean install -DskipTests

# 按需启动服务（示例：启动 AI 服务）
mvn spring-boot:run -pl hmay-ai-service
```

---

## 开发者指南

* **API 文档**: 启动后访问 `http://localhost:{port}/doc.html`
* **配置中心**: 所有敏感配置与环境参数请统一在 **Nacos** 管理
* **分布式事务**: 在跨服务调用方法上添加 `@GlobalTransactional` 即可

---

## 常见问题

### Q: Maven 依赖下载慢？
配置阿里云 Maven 镜像（~/.m2/settings.xml）：
```xml
<mirror>
  <id>aliyun</id>
  <mirrorOf>central</mirrorOf>
  <url>https://maven.aliyun.com/repository/public</url>
</mirror>
```
### Q: Nacos 启动失败？
确保 Docker Compose 已正确运行，等待 Nacos 启动完成后（通常 10-20 秒），再访问控制台。

### Q: AI 请求返回 500？
检查 hmay-ai-service 的 application.yml 中 spring.ai.openai.api-key 是否正确配置。如使用 Ollama，请确保 Ollama 服务已启动并可访问。

### Q: Seata 未记录 undo_log？
确保 Seata Server（8091 端口）已正常运行，并检查业务库中 undo_log 表是否已创建。

---

## License

本项目基于 [GPL-3.0](LICENSE) 协议开源。

---

## 最近修复 (Changelog)

### 2026-06-27 - hmay-ui 权限与页面刷新修复

#### 1. 权限系统修复 - 管理员登录可见所有菜单和按钮

**问题根因**: `stores/auth.ts` 登录后仅保存 `token`，从未调用 `/auth/user-info` 加载用户信息和权限。`hasPermission()` 依赖不存在的 `store.permissions` (undefined) 才侥幸通过。

**修复方案**:
- 新增 `permissions` 属性和 `loadUserInfo()` 方法
- 登录成功后自动调用 `loadUserInfo()` 加载用户信息
- 页面刷新时通过路由守卫自动恢复用户状态
- `hasPermission()` 正确处理 `[*]` 通配符和空权限（管理员 → 全放行，普通用户 → 按权限过滤）

**管理员流程**:
1. 登录 → `auth/login` 返回 token → 自动调用 `auth/user-info` 加载 `user` + `permissions`
2. 管理员无显式角色-菜单映射 → 后端返回 `permissions: []`(user-info) 或 `permissions: ["*"]`(JWT)
3. `hasPermission('system:user:create')` → `permissions.length === 0` 或 `permissions.includes('*')` → `true` → 所有按钮可见

**普通用户流程**:
1. 登录 → 加载用户特定权限如 `['system:user:list', 'system:user:create']`
2. `hasPermission('system:user:delete')` → 不在权限列表 → `false` → 删除按钮隐藏

---

#### 2. 订单保存 404

**问题根因**: `vite.config.js` 代理配置缺少 `/biz` 路由，`POST /biz/order` 被 Vite dev server 拦截后找不到处理返回 404。

**修复**: 在 `server.proxy` 中添加 `'/biz': { target: 'http://127.0.0.1:8000', changeOrigin: true }`

---

#### 3. 页面刷新时 401 错误

**问题根因**: Vite proxy 将 SPA 页面路由（`GET /biz/order`）也转发给后端，但后端没有对应 Controller 映射，Spring Security 返回 401。

**解决方案**: 通过 Vite 插件注入自定义中间件，在代理层之前拦截 SPA 页面路由，重写 `req.url` 为 `/index.html`。

```js
// vite.config.js —— SPA 页面刷新 401 修复模式
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

export default defineConfig({
  plugins: [
    vue(),
    {
      name: 'spa-fallback',
      configureServer(server) {
        // 该中间件在代理之前执行
        server.middlewares.use((req, _res, next) => {
          const urlPath = req.url.split('?')[0]
          // GET /biz/<page> 无子路径 = SPA 页面路由，返回 index.html
          if (req.method === 'GET' && /^\/biz\/[^/]+$/.test(urlPath)) {
            req.url = '/index.html'
          }
          next()
        })
      }
    }
  ],
  server: {
    port: 15173,
    proxy: {
      '/auth': { target: 'http://127.0.0.1:8000', changeOrigin: true },
      '/api':  { target: 'http://127.0.0.1:8000', changeOrigin: true },
      '/biz':  { target: 'http://127.0.0.1:8000', changeOrigin: true }
    }
  }
})
```

> **原理**: 插件中间件运行在 Vite 内部中间件（变换、静态文件、SPA fallback）**之前**，更在**代理之前**。重写 `req.url` 为 `/index.html` 后，代理层见 URL 不再匹配 `/biz` 前缀便回避，Vite 静态文件中间件正常提供 `index.html`。API 请求不受影响：`GET /biz/order/page` 含 `/page` 子路径，不被正则匹配；`POST`/`PUT`/`DELETE` 不是 GET 方法，不被重写。

---

### 文件改动清单

| 文件 | 改动 |
|------|------|
| `src/stores/auth.ts` | 新增 `permissions` 属性和 `loadUserInfo()` 方法 |
| `src/utils/permission.ts` | 重构 `hasPermission()` 逻辑，支持 `*` 通配和空权限 |
| `src/router/index.ts` | 路由守卫中自动 `loadUserInfo()`（页面刷新时） |
| `src/views/biz/OrderManagement.vue` | `openEdit` 补充 `id` 字段 |
| `vite.config.js` | 新增 `/biz` 代理 + `spa-fallback` 插件中间件 |