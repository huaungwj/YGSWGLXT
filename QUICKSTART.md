# 快速启动指南

## 前置准备

1. **安装并启动 Nacos**
   ```bash
   # 下载 Nacos: https://nacos.io/zh-cn/docs/quick-start.html
   # Windows: startup.cmd -m standalone
   # Linux/Mac: sh startup.sh -m standalone
   # 访问: http://localhost:8848/nacos (默认账号密码: nacos/nacos)
   ```

2. **安装并启动 RocketMQ**
   ```bash
   # 下载 RocketMQ: https://rocketmq.apache.org/docs/quick-start/
   # 启动 NameServer: sh mqnamesrv
   # 启动 Broker: sh mqbroker -n localhost:9876
   ```

3. **创建数据库**
   ```bash
   # 执行 sql/init.sql 脚本创建数据库和表
   mysql -u root -p < sql/init.sql
   ```

## 启动后端服务

在项目根目录执行：

```bash
# 方式1: 使用Maven逐个启动
cd gateway-service && mvn spring-boot:run
cd auth-service && mvn spring-boot:run
cd user-service && mvn spring-boot:run
cd attendance-service && mvn spring-boot:run
cd leave-service && mvn spring-boot:run
cd salary-service && mvn spring-boot:run
cd notification-service && mvn spring-boot:run

# 方式2: 使用IDE分别启动各个服务的Application类
```

**服务端口：**
- Gateway: 8080
- Auth: 8081
- User: 8082
- Attendance: 8083
- Leave: 8084
- Salary: 8085
- Notification: 8086

## 启动前端

```bash
cd frontend
npm install
npm run dev
```

访问: http://localhost:3000

## 测试账号

- 员工: employee / 123456
- 经理: manager / 123456  
- HR: hr / 123456
- 其他: other / 123456

## 注意事项

1. 确保MySQL、Nacos、RocketMQ都已启动
2. 修改各服务的application.yml中的数据库连接信息
3. 确保端口未被占用
4. 首次启动建议先启动Gateway和Auth服务，再启动其他服务

