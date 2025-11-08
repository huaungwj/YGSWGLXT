# 基础设施启动指南

## Nacos 安装和启动

### 1. 下载Nacos
```bash
# 访问: https://nacos.io/zh-cn/docs/quick-start.html
# 下载最新版本（推荐2.x版本）
# 解压到目录，例如: /Users/yourname/nacos
```

### 2. 启动Nacos（单机模式）
```bash
cd /path/to/nacos/bin

# macOS/Linux
sh startup.sh -m standalone

# Windows
startup.cmd -m standalone
```

### 3. 访问Nacos控制台
- 地址: http://localhost:8848/nacos
- 默认账号: nacos
- 默认密码: nacos

### 4. 验证Nacos运行
```bash
lsof -i :8848
# 或访问 http://localhost:8848/nacos
```

---

## RocketMQ 安装和启动

### 1. 下载RocketMQ
```bash
# 访问: https://rocketmq.apache.org/docs/quick-start/
# 下载最新版本（推荐4.x版本）
# 解压到目录，例如: /Users/yourname/rocketmq
```

### 2. 设置环境变量（可选）
```bash
export ROCKETMQ_HOME=/path/to/rocketmq
export PATH=$PATH:$ROCKETMQ_HOME/bin
```

### 3. 启动NameServer（第一个终端）
```bash
cd /path/to/rocketmq/bin
sh mqnamesrv
```

### 4. 启动Broker（第二个终端）
```bash
cd /path/to/rocketmq/bin
sh mqbroker -n localhost:9876
```

### 5. 验证RocketMQ运行
```bash
# 检查NameServer端口
lsof -i :9876

# 检查Broker端口
lsof -i :10909
```

---

## 快速启动（如果已安装）

### macOS/Linux:
```bash
# 启动Nacos
cd /path/to/nacos/bin
sh startup.sh -m standalone

# 启动RocketMQ NameServer（新终端）
cd /path/to/rocketmq/bin
sh mqnamesrv

# 启动RocketMQ Broker（新终端）
cd /path/to/rocketmq/bin
sh mqbroker -n localhost:9876
```

### Windows:
```cmd
# 启动Nacos
cd C:\path\to\nacos\bin
startup.cmd -m standalone

# 启动RocketMQ NameServer（新CMD窗口）
cd C:\path\to\rocketmq\bin
start mqnamesrv.cmd

# 启动RocketMQ Broker（新CMD窗口）
cd C:\path\to\rocketmq\bin
start mqbroker.cmd -n localhost:9876
```

---

## 注意事项

1. **Nacos必须先启动**，因为所有微服务都需要注册到Nacos
2. **RocketMQ NameServer必须先启动**，然后启动Broker
3. 如果端口被占用，可以修改配置文件中的端口
4. 建议使用单机模式（standalone）进行开发测试

---

## 验证基础设施运行

执行以下命令检查：
```bash
# 检查Nacos
curl http://localhost:8848/nacos/v1/console/health

# 检查RocketMQ NameServer
lsof -i :9876
```

如果都正常运行，就可以启动微服务了！

