# hmay-ai-platform 启动指南


  执行方式:

  # docker-compose 自动导入(推荐)
  docker compose -f infra/docker-compose.yml up -d

  # 或手动导入
  mysql -u root -proot123 < infra/sql/hmay_init.sql

  密码 123456 的 BCrypt 哈希已用 Spring Security 实际生成并写入脚本,验证可用。

  ———

  ## 启动顺序

  Step 1 → docker compose 拉中间件 (MySQL/Redis/Nacos/Seata/Zipkin)  约 30s
    ↓
  Step 2 → mvn clean install -DskipTests (有网环境下载依赖/编译)    约 3-5min
    ↓
  Step 3 → hmay-auth-service (端口 8001)  先启动,让 Nacos 注册
    ↓
  Step 4 → hmay-business-service (端口 8002)
    ↓
  curl -X POST http://localhost:8000/auth/login -H "Content-Type: application/json" \
    -d '{"username":"admin","password":"123456"}'

  # RBAC
  curl "http://localhost:8000/api/user/page?page=1&size=10" \
    -H "Authorization: Bearer <token>"

  # AI 对话(需配 api-key)
  curl "http://localhost:8003/ai/chat?prompt=你好"
  curl -N "http://localhost:8003/ai/chat/stream?prompt=讲个笑话"

  详细启动说明及接口示例见 /D/desktop-data/project_a/hmay-ai-platform/STARTUP.md。

─ Worked for 1m 54s ────────────────────────────────────────────────────────────────────────────────────────────────────


› mysql 换成支持5.7的


• Ran # 更新 docker-compose.yml: mysql:8.0 -> mysql:5.7
  │ $content = Get-Content D:\desktop-data\project_a\hmay-ai-platform\infra\docker-compose.yml -Raw
  │ $content = $content -replace 'image: mysql:8.0', 'image: mysql:5.7'
  │ … +16 lines
  └ docker-compose.yml updated
    pom.xml connector version updated

────────────────────────────────────────────────────────────────────────────────────────────────────────────────────────

• 已完成改动:

  - docker-compose.yml: mysql:8.0 → mysql:5.7,去掉了 5.7 不认的 --default-authentication-plugin 参数
  - pom.xml: mysql-connector-j 从 8.4.0 → 8.0.33(与 MySQL 5.7 兼容性最好的 8.x 小版本,驱动类仍是
    com.mysql.cj.jdbc.Driver)

  SQL 文件 hmay_init.sql 本身不需要改——全部用 DATETIME 类型(非 TIMESTAMP),MySQL 5.7 对多个 DEFAULT CURRENT_TIMESTAMP /
  ON UPDATE CURRENT_TIMESTAMP 无限制,utf8mb4 也原生支持。

## 环境要求

| 组件 | 版本 | 备注 |
|------|------|------|
| JDK | 17+ | 本机有 JDK 21: `D:\Program Files\java21-open` |
| Maven | 3.8+ | 本机有 Maven 3.8.8: `D:\dev_tools\apache-maven-3.8.8` |
| Docker | 20+ | 需自行启动 Docker Desktop |
| MySQL | 8.0 | docker-compose 自动拉起 |
| Redis | 7 | docker-compose 自动拉起 |

## 启动顺序

### Step 1: 初始化数据库

```bash
# 方式一: docker-compose 自动初始化(推荐)
docker compose -f infra/docker-compose.yml up -d

# 方式二: 手动导入 SQL
mysql -u root -proot123 < infra/sql/hmay_init.sql
```

等待约 30 秒让各中间件完全就绪:
- Nacos: http://localhost:8848/nacos (默认账号: nacos/nacos)
- Zipkin: http://localhost:9411

### Step 2: 启动微服务(按顺序)

```bash
# 先编译全部模块
mvn clean install -DskipTests

# 终端1 - 认证服务(必须先启动)
mvn spring-boot:run -pl hmay-auth-service

# 终端2 - 业务服务
mvn spring-boot:run -pl hmay-business-service

# 终端3 - AI 服务
mvn spring-boot:run -pl hmay-ai-service

# 终端4 - 网关(最后启动)
mvn spring-boot:run -pl hmay-gateway
```

> **注意**: 调 Maven 取依赖需网络。本机无网络,请在有网络环境的机器上先执行 `mvn dependency:resolve` 下载依赖。

### Step 3: 验证

```bash
# 1. 登录获取 token
curl -X POST http://localhost:8000/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"123456"}'
# 返回: {"code":200,"msg":"success","data":"eyJhbGciOiJIUzI1NiJ9..."}

# 2. 将 token 保存到变量
set TOKEN=eyJhbGciOiJIUzI1NiJ9...   # Windows
# export TOKEN=eyJhbGciOiJIUzI1NiJ9...  # Linux/Mac

# 3. 用户管理分页查询
curl "http://localhost:8000/api/user/page?page=1&size=10" ^
  -H "Authorization: Bearer %TOKEN%"

# 4. 部门树
curl "http://localhost:8000/api/dept/tree" ^
  -H "Authorization: Bearer %TOKEN%"

# 5. 菜单树
curl "http://localhost:8000/api/menu/tree" ^
  -H "Authorization: Bearer %TOKEN%"

# 6. AI 对话(需配置 OpenAI API Key,见 ai-service application.yml)
curl "http://localhost:8003/ai/chat?prompt=你好"

# 7. AI 流式对话(SSE)
curl -N "http://localhost:8003/ai/chat/stream?prompt=讲个笑话"

# 8. 查看链路追踪
open http://localhost:9411  # Zipkin UI

# 9. 查看服务注册
open http://localhost:8848/nacos  # Nacos 控制台
```

## 端口汇总

| 服务 | 端口 |
|------|------|
| MySQL | 3306 |
| Redis | 6379 |
| Nacos | 8848 / 9848(gRPC) |
| Seata TC | 8091 / 58080 |
| Zipkin | 9411 |
| hmay-gateway | 8000 |
| hmay-auth-service | 8001 |
| hmay-business-service | 8002 |
| hmay-ai-service | 8003 |

## 常见问题

**Q: Maven 下载依赖慢/失败**
A: 本机无外部网络。请在有网络的机器上执行 `mvn dependency:resolve` 先下载依赖,或配置阿里云镜像到 Maven settings.xml:
```xml
<mirror>
  <id>aliyun</id>
  <mirrorOf>central</mirrorOf>
  <url>https://maven.aliyun.com/repository/public</url>
</mirror>
```

**Q: Nacos 连接失败**
A: 确保 docker-compose 已启动,且 Nacos 8848 端口可达。首次启动 Nacos 可能需要 10-20 秒初始化。

**Q: AI 接口返回 500**
A: 需要在 `hmay-ai-service/src/main/resources/application.yml` 中配置 `spring.ai.openai.api-key`。也可以用 Ollama 等本地模型替代。

**Q: Seata 事务回滚不生效**
A: 确保 seata-server 容器已启动(8091 端口),且业务库中有 `undo_log` 表。
