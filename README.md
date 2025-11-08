# 员工事务管理系统

基于Spring Cloud Alibaba的微服务架构员工事务管理系统

## 技术栈

### 后端
- Spring Boot 2.7.18
- Spring Cloud 2021.0.8
- Spring Cloud Alibaba 2021.0.5.8
- Nacos（服务注册与配置中心）
- Spring Cloud Gateway（网关）
- RocketMQ（消息队列）
- MyBatis Plus
- MySQL 8.0
- JWT（认证）

### 前端
- Vue 3
- Element Plus
- Vue Router
- Axios
- Vite

## 项目结构

```
ygswglxt/
├── gateway-service/          # 网关服务
├── auth-service/             # 认证服务
├── user-service/             # 用户服务
├── attendance-service/       # 考勤服务（MQ生产者）
├── leave-service/            # 请假服务
├── salary-service/           # 薪资服务
├── notification-service/     # 通知服务（MQ消费者）
├── common/                   # 公共模块
└── frontend/                 # Vue3前端项目
```

## 角色权限

- **EMPLOYEE（员工）**：考勤打卡、请假申请、查看薪资
- **MANAGER（经理）**：考勤管理、请假审批、员工管理
- **HR（人事）**：考勤统计、请假管理、薪资管理、员工管理
- **OTHER（其他）**：系统设置

## 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Node.js 16+
- Nacos 2.x
- RocketMQ 4.x

## 数据库初始化

创建数据库：
```sql
CREATE DATABASE ygswglxt DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

创建用户表：
```sql
CREATE TABLE sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(50),
    role VARCHAR(20) NOT NULL,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- 插入测试数据
INSERT INTO sys_user (username, password, name, role) VALUES
('employee', '123456', '张三', 'EMPLOYEE'),
('manager', '123456', '李经理', 'MANAGER'),
('hr', '123456', '王HR', 'HR');
```

创建考勤表：
```sql
CREATE TABLE attendance_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    check_in_time DATETIME,
    check_out_time DATETIME,
    type VARCHAR(20),
    status VARCHAR(20),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

创建请假表：
```sql
CREATE TABLE leave_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    type VARCHAR(20),
    start_date DATE,
    end_date DATE,
    days INT,
    reason TEXT,
    status VARCHAR(20),
    approver_id BIGINT,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

创建薪资表：
```sql
CREATE TABLE salary_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    month VARCHAR(20),
    base_salary DECIMAL(10,2),
    bonus DECIMAL(10,2),
    deduction DECIMAL(10,2),
    total DECIMAL(10,2),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);
```

## 启动步骤

### 1. 启动基础设施
- 启动 Nacos（默认端口：8848）
- 启动 RocketMQ（NameServer默认端口：9876）

### 2. 启动后端服务
按顺序启动：
```bash
# 1. 网关服务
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

### 3. 启动前端
```bash
cd frontend
npm install
npm run dev
```

访问：http://localhost:3000

## 测试账号

- 员工：employee / 123456
- 经理：manager / 123456
- HR：hr / 123456

## 功能说明

### 员工功能
- 上班/下班打卡
- 加班申请
- 请假申请（年假、病假、事假、调休）
- 查看个人薪资记录

### 经理功能
- 查看所有考勤记录
- 审批请假申请
- 员工管理

### HR功能
- 考勤统计
- 请假管理
- 薪资管理（创建薪资记录）
- 员工管理

## 注意事项

1. 确保MySQL、Nacos、RocketMQ已正确启动
2. 修改各服务的数据库连接配置（application.yml）
3. 确保各服务端口未被占用
4. 网关端口：8080，前端代理到8080端口

## 项目特点

- ✅ 微服务架构，服务解耦
- ✅ 统一网关路由和认证
- ✅ 消息队列异步处理
- ✅ 基于角色的权限控制
- ✅ 前后端分离
- ✅ RESTful API设计



先实现消息通知中心（推荐）
先实现考勤异常管理
先实现报表导出
按你的优先级顺序实现


数据报表导出
假期余额管理
数据可视化