# 校园通行码预约系统

## 系统功能

### 普通用户

- 注册账号并登录系统，支持个人姓名、身份证号和手机号信息。
- 提交校园通行预约，填写校区、预约时间和申请理由。
- 查看个人预约记录及预约审核状态（待审核、已通过或已驳回）。
- 查看本人已获得的通行码及有效期信息。
- 登出系统并结束当前登录会话。

### 管理员

- 查看全部用户的通行预约申请。
- 审核预约申请，可将申请批准或驳回。
- 管理部门信息，支持新增、修改和删除部门及部门类型。
- 按用户查询和查看系统操作日志。
- 登出系统并结束当前登录会话。

系统采用角色区分普通用户和管理员，并通过 MySQL 持久化保存用户、预约、通行码、部门和日志数据。

## 环境要求

- JDK 17
- Maven 3.8+
- MySQL 8.x
- Tomcat 10.1（Jakarta Servlet 6）

## 配置和运行

1. 在 MySQL 中执行 `database/schema.sql` 创建数据库和表。
2. 按本机 MySQL 配置修改 `webapp/META-INF/context.xml` 中的连接地址、用户名和密码。该文件由 Tomcat 用来创建应用所需的 `jdbc/myDB` 数据源。
3. 在 `main` 目录执行 `mvn clean package`，生成 `target/campus-pass-reservation.war`。
4. 将 WAR 部署到 Tomcat 10.1 的 `webapps` 目录并启动 Tomcat。
5. 打开 `http://localhost:8080/campus-pass-reservation/`，从登录页注册普通用户后使用。

Tomcat 10.1 不兼容旧版 `javax.servlet` 应用；本项目使用 Jakarta Servlet API。

如需管理员页面，可先注册用户，再在数据库中将该用户的 `role` 更新为 `admin`。
