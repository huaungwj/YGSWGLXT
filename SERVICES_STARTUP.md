# 微服务启动指南

## ✅ 当前状态
- ✅ 数据库已配置（密码：123456）
- ✅ Nacos已启动（http://localhost:8848/nacos）
- ✅ RocketMQ已启动（NameServer: 9876, Broker: 10909）

## 启动微服务

### 方式1：使用IDE启动（推荐）

在IntelliJ IDEA中，按顺序启动以下Application类：

1. **GatewayApplication** (gateway-service)
   - 端口：8080
   - 必须先启动

2. **AuthApplication** (auth-service)
   - 端口：8081

3. **UserApplication** (user-service)
   - 端口：8082

4. **AttendanceApplication** (attendance-service)
   - 端口：8083

5. **LeaveApplication** (leave-service)
   - 端口：8084

6. **SalaryApplication** (salary-service)
   - 端口：8085

7. **NotificationApplication** (notification-service)
   - 端口：8086

### 方式2：使用Maven命令启动

每个服务需要新开一个终端窗口：

```bash
cd /Volumes/files/兼职/ygswglxt

# 1. 网关服务（必须先启动）
cd gateway-service && mvn spring-boot:run

# 2. 认证服务（新终端）
cd auth-service && mvn spring-boot:run

# 3. 用户服务（新终端）
cd user-service && mvn spring-boot:run

# 4. 考勤服务（新终端）
cd attendance-service && mvn spring-boot:run

# 5. 请假服务（新终端）
cd leave-service && mvn spring-boot:run

# 6. 薪资服务（新终端）
cd salary-service && mvn spring-boot:run

# 7. 通知服务（新终端）
cd notification-service && mvn spring-boot:run
```

## 验证服务启动

启动后，检查Nacos控制台：
- 访问：http://localhost:8848/nacos
- 登录：nacos/nacos
- 查看"服务管理" -> "服务列表"，应该看到7个服务注册成功

## 启动前端

```bash
cd /Volumes/files/兼职/ygswglxt/frontend
npm install    # 首次运行需要
npm run dev    # 启动开发服务器
```

访问：http://localhost:3000

## 测试账号

- 员工：employee / 123456
- 经理：manager / 123456
- HR：hr / 123456
- 其他：other / 123456

## 常见问题

1. **服务启动失败**
   - 检查Nacos是否运行
   - 检查数据库连接（密码：123456）
   - 检查端口是否被占用

2. **服务未注册到Nacos**
   - 检查Nacos地址配置（localhost:8848）
   - 查看服务启动日志

3. **前端无法连接后端**
   - 确保网关服务（8080）已启动
   - 检查前端代理配置（vite.config.js）

