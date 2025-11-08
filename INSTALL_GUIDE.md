# Nacos和RocketMQ安装指南（macOS）

由于网络下载可能不稳定，建议手动下载安装。

## 方式1：手动下载安装（推荐）

### 1. 安装Nacos

```bash
# 1. 创建工具目录
mkdir -p ~/tools
cd ~/tools

# 2. 下载Nacos（如果curl失败，请浏览器访问下载）
# 访问: https://github.com/alibaba/nacos/releases
# 下载: nacos-server-2.3.0.tar.gz
# 或使用命令:
curl -L -o nacos-server.tar.gz "https://github.com/alibaba/nacos/releases/download/2.3.0/nacos-server-2.3.0.tar.gz"

# 3. 解压
tar -xzf nacos-server.tar.gz
mv nacos-server-2.3.0 nacos
rm nacos-server.tar.gz

# 4. 创建启动脚本
cat > ~/tools/start-nacos.sh << 'EOF'
#!/bin/bash
cd ~/tools/nacos/bin
sh startup.sh -m standalone
echo "Nacos启动中，访问: http://localhost:8848/nacos"
echo "默认账号密码: nacos/nacos"
EOF
chmod +x ~/tools/start-nacos.sh
```

### 2. 安装RocketMQ

```bash
cd ~/tools

# 下载RocketMQ（如果curl失败，请浏览器访问下载）
# 访问: https://rocketmq.apache.org/download/
# 下载: rocketmq-all-5.1.4-bin-release.zip
# 或使用命令:
curl -L -o rocketmq.zip "https://archive.apache.org/dist/rocketmq/5.1.4/rocketmq-all-5.1.4-bin-release.zip"

# 解压
unzip rocketmq.zip
mv rocketmq-all-5.1.4-bin-release rocketmq
rm rocketmq.zip

# 创建启动脚本
cat > ~/tools/start-rocketmq-namesrv.sh << 'EOF'
#!/bin/bash
cd ~/tools/rocketmq/bin
export ROCKETMQ_HOME=~/tools/rocketmq
sh mqnamesrv
EOF

cat > ~/tools/start-rocketmq-broker.sh << 'EOF'
#!/bin/bash
cd ~/tools/rocketmq/bin
export ROCKETMQ_HOME=~/tools/rocketmq
sh mqbroker -n localhost:9876
EOF

chmod +x ~/tools/start-rocketmq-*.sh
```

---

## 方式2：使用Docker（最简单，推荐）

如果您安装了Docker，可以使用Docker快速启动：

### 启动Nacos
```bash
docker run -d \
  --name nacos \
  -p 8848:8848 \
  -e MODE=standalone \
  nacos/nacos-server:v2.3.0
```

### 启动RocketMQ
```bash
# NameServer
docker run -d \
  --name rocketmq-namesrv \
  -p 9876:9876 \
  apache/rocketmq:5.1.4 \
  sh mqnamesrv

# Broker
docker run -d \
  --name rocketmq-broker \
  -p 10909:10909 \
  -p 10911:10911 \
  --link rocketmq-namesrv:namesrv \
  -e "NAMESRV_ADDR=namesrv:9876" \
  apache/rocketmq:5.1.4 \
  sh mqbroker -n namesrv:9876
```

---

## 验证安装

```bash
# 检查Nacos（端口8848）
lsof -i :8848
# 访问: http://localhost:8848/nacos

# 检查RocketMQ NameServer（端口9876）
lsof -i :9876

# 检查RocketMQ Broker（端口10909）
lsof -i :10909
```

---

## 启动服务

安装完成后，使用以下命令启动：

```bash
# 启动Nacos（新终端）
~/tools/start-nacos.sh

# 启动RocketMQ NameServer（新终端）
~/tools/start-rocketmq-namesrv.sh

# 启动RocketMQ Broker（新终端）
~/tools/start-rocketmq-broker.sh
```

或者使用项目中的启动脚本：
```bash
cd /Volumes/files/兼职/ygswglxt
./start-infrastructure.sh
```

