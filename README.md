# 银行转账系统

## 项目说明
这是一个基于MyBatis和Servlet的银行转账Web应用。

## 技术栈
- Java 8+
- MyBatis 3.5.19
- MySQL 8.0.30
- Servlet 4.0.1
- Tomcat 9+

## 部署步骤

### 1. 环境要求
- JDK 8 或更高版本
- Tomcat 9 或更高版本（但低于Tomcat 10）
- MySQL 数据库

### 2. 编译项目
如果您使用IDE（如IntelliJ IDEA或Eclipse）：
1. 导入项目为Maven项目
2. 执行 `mvn clean compile` 或使用IDE的编译功能

### 3. 部署到Tomcat
1. 将编译后的 `target/web.war` 文件复制到Tomcat的 `webapps` 目录
2. 启动Tomcat服务器
3. 访问 `http://localhost:8080/web/`

### 4. 项目结构
```
web/
├── src/main/java/com/bank/
│   ├── dao/          # 数据访问层
│   ├── service/      # 业务逻辑层
│   ├── web/          # Servlet控制器
│   ├── pojo/         # 实体类
│   ├── exception/    # 异常类
│   └── utils/        # 工具类
├── src/main/resources/
│   ├── mybatis-config.xml  # MyBatis配置
│   ├── bank_Mapper.xml     # MyBatis映射文件
│   └── mysql.properties    # 数据库配置
└── src/main/webapp/
    ├── index.html    # 首页
    ├── login.html    # 登录页面
    ├── enroll.html   # 注册页面
    └── WEB-INF/
        └── web.xml   # Web应用配置
```

### 5. 功能说明
- **首页** (`index.html`): 提供登录和注册入口
- **登录** (`login.html`): 用户登录功能
- **注册** (`enroll.html`): 用户注册功能
- **转账** (`transfer.html`): 账户转账功能

### 6. 注意事项
- 确保MySQL数据库已启动并配置正确
- 检查 `mysql.properties` 中的数据库连接信息
- 确保Tomcat版本兼容（推荐Tomcat 9）

## 常见问题

### 404错误
- 检查web.xml配置是否正确
- 确认Servlet映射路径是否正确
- 验证项目是否正确部署

### 500错误
- 检查数据库连接配置
- 确认MyBatis配置文件是否正确
- 查看Tomcat日志获取详细错误信息

### ClassNotFoundException
- 确保使用正确的Servlet API版本
- 检查Tomcat版本兼容性
- 重新编译项目 