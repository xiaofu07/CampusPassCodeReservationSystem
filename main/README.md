# 校园通行码预约系统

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
