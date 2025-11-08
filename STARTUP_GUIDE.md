# 项目启动步骤指南

## 第一步：导入数据库 ✅

**请先完成数据库导入**，有以下几种方式：

### 方式1：命令行导入（最简单）
```bash
cd /Volumes/files/兼职/ygswglxt
mysql -u root -p < sql/init.sql
```
（会提示输入MySQL密码）

### 方式2：使用MySQL客户端工具
- 打开Navicat、MySQL Workbench、DBeaver等工具
- 连接到MySQL
- 打开并执行 `sql/init.sql` 文件

### 方式3：查看详细说明
查看 `DATABASE_SETUP.md` 文件获取更多导入方式

**验证导入成功：**
```bash
mysql -u root -p -e "USE ygswglxt; SHOW TABLES;"
```
应该看到4个表：sys_user, attendance_record, leave_record, salary_record

---

## 第二步：启动基础设施

### 1. 启动 Nacos（必需）
```bash
# 下载地址: https://nacos.io/zh-cn/docs/quick-start.html
# Windows: startup.cmd -m standalone
# macOS/Linux: sh startup.sh -m standalone

# 访问: http://localhost:8848/nacos
# 默认账号密码: nacos/nacos
```

### 2. 启动 RocketMQ（必需）
```bash
# 下载地址: https://rocketmq.apache.org/docs/quick-start/

# 启动NameServer
sh mqnamesrv

# 启动Broker（新终端窗口）
sh mqbroker -n localhost:9876
```

---

## 第三步：配置数据库连接

**重要：** 如果您的MySQL密码不是 `root`，请修改以下文件中的数据库密码：

- `auth-service/src/main/resources/application.yml`
- `user-service/src/main/resources/application.yml`
- `attendance-service/src/main/resources/application.yml`
- `leave-service/src/main/resources/application.yml`
- `salary-service/src/main/resources/application.yml`

修改位置：
```yaml
spring:
  datasource:
    username: root      # 改为您的MySQL用户名
    password: root      # 改为您的MySQL密码
```

---

## 第四步：启动后端服务

### 方式1：使用Maven命令启动（推荐）

按顺序启动各个服务（每个服务需要新开一个终端窗口）：

```bash
# 1. 网关服务（必须先启动）
cd gateway-service
mvn spring-boot:run

# 2. 认证服务
cd auth-service
mvn spring-boot:run

# 3. 用户服务
cd user-service
mvn spring-boot:run

# 4. 考勤服务
cd attendance-service
mvn spring-boot:run

# 5. 请假服务
cd leave-service
mvn spring-boot:run

# 6. 薪资服务
cd salary-service
mvn spring-boot:run

# 7. 通知服务
cd notification-service
mvn spring-boot:run
```

### 方式2：使用IDE启动

在IDE（如IntelliJ IDEA）中：
1. 分别打开各个服务的 `Application.java` 文件
2. 右键 -> Run 'Application'
3. 按顺序启动：Gateway -> Auth -> User -> Attendance -> Leave -> Salary -> Notification

**服务端口：**
- Gateway: 8080
- Auth: 8081
- User: 8082
- Attendance: 8083
- Leave: 8084
- Salary: 8085
- Notification: 8086

---

## 第五步：启动前端

```bash
cd frontend
npm install        # 首次运行需要安装依赖
npm run dev        # 启动开发服务器
```

访问: http://localhost:3000

---

## 测试账号

- **员工**: employee / 123456
- **经理**: manager / 123456
- **HR**: hr / 123456
- **其他**: other / 123456

---

## 常见问题

1. **端口被占用**
   - 检查端口是否被占用：`lsof -i :8080`
   - 修改 `application.yml` 中的端口号

2. **Nacos连接失败**
   - 确保Nacos已启动
   - 检查 `application.yml` 中的Nacos地址

3. **数据库连接失败**
   - 检查MySQL是否运行
   - 检查用户名密码是否正确
   - 检查数据库是否已创建

4. **RocketMQ连接失败**
   - 确保RocketMQ NameServer和Broker都已启动
   - 检查端口9876是否被占用

---

## 下一步

完成数据库导入后，告诉我，我会帮您继续下一步！

