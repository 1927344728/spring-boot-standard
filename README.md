# spring-boot-standard

一个 Spring Boot 标准化项目模板，内置 Web / Validation / JPA / Security / MySQL，并集成 Springdoc OpenAPI（Swagger UI）。

## 技术栈

- Java 17
- Spring Boot `4.0.5`
- Maven（包含 Maven Wrapper：`mvnw` / `mvnw.cmd`）
- Spring Web / Validation / Data JPA / Security
- MySQL Driver
- Springdoc OpenAPI UI

## 环境要求

- JDK 17
- MySQL 8.x（或兼容版本）

## 配置说明

默认配置在 `src/main/resources/application.properties`：

- **HTTPS 端口**：`8443`（启用 SSL）
- **HTTP 端口**：`8080`（通过自定义 connector 开启，具体逻辑见代码）
- **Swagger UI**：`/docs/swagger-ui.html`
- **OpenAPI JSON**：`/docs/v3/api-docs`

### 重要：请先修改本地敏感配置

当前 `application.properties` 中包含本地开发用的示例值（例如数据库用户名/密码、证书口令等）。在团队/生产环境使用前，请务必替换为你自己的配置，并避免将真实密码提交到仓库。

## 快速开始（开发运行）

在项目根目录执行（Windows PowerShell）：

```powershell
.\mvnw.cmd spring-boot:run
```

启动后可访问：

- **HTTPS**：`https://localhost:8443`
- **HTTP**：`http://localhost:8080`
- **Swagger UI**：`https://localhost:8443/docs/swagger-ui.html`

> 说明：项目使用自带证书（`classpath:springboot-keystore.p12`）开启 HTTPS；浏览器可能提示不受信任证书，这是本地开发常见现象。

## 打包与运行（Jar）

打包：

```powershell
.\mvnw.cmd -DskipTests package
```

运行：

```powershell
java -jar .\target\*.jar
```

## Profiles

默认 profile 使用 `application.properties`。仓库中也提供了 `application-prod.properties`（示例端口为 `9443/9090`）。

启用 prod：

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=prod"
```

或运行 Jar：

```powershell
java -jar .\target\*.jar --spring.profiles.active=prod
```

## 数据库

项目默认使用 MySQL（连接信息见 `application.properties`），并启用了 JPA：

- `spring.jpa.hibernate.ddl-auto=none`

如需初始化表结构/数据，请在你的环境中自行执行 SQL（项目当前未内置 schema/data 脚本）。

## 接口示例

### Hello

- `GET /api/hello/helloWord`
- `GET /api/hello/{name}`
- `GET /api/hello/welcome`

### 登录与鉴权（Cookie Token）

- `GET /api/login?phone=...&password=...`
  - 登录成功后会通过 `Set-Cookie` 返回 token（cookie 名称由 `app.security.token-cookie-name` 控制）
- `GET /api/logout`
- `GET /api/user/password?oldPassword=...&newPassword=...`

白名单路径可在配置中调整：

- `app.security.whitelist=/api/hello/**,/api/login,/docs/**`

## 日志

默认会写入文件：

- `logs/spring-boot.log`

滚动策略和级别配置见 `application.properties`。

