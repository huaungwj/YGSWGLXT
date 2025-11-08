# 服务启动检查清单

## 当前状态
- ✅ Nacos: 运行中（端口8848）
- ✅ Gateway: 运行中（端口8080）
- ⚠️ Auth Service: 需要确认是否注册到Nacos

## 503错误解决方案

### 1. 确认Auth服务已启动并注册到Nacos

访问Nacos控制台：http://localhost:8848/nacos
- 登录：nacos/nacos
- 查看"服务管理" -> "服务列表"
- 确认 `auth-service` 是否在列表中

### 2. 检查Gateway日志

查看Gateway服务的启动日志，确认：
- 是否成功连接到Nacos
- 是否发现了auth-service

### 3. 如果服务未注册，检查Auth服务日志

查看Auth服务的启动日志，确认：
- 是否成功连接到Nacos
- 是否有注册错误

### 4. 手动测试Auth服务

直接访问Auth服务（绕过Gateway）：
```bash
curl http://localhost:8081/auth/login
```

### 5. 重启服务（如果必要）

按顺序重启：
1. 停止所有服务
2. 启动Nacos（如果未运行）
3. 启动Auth服务
4. 启动Gateway服务

## 常见问题

1. **服务未注册到Nacos**
   - 检查Nacos地址配置（localhost:8848）
   - 检查网络连接
   - 查看服务启动日志

2. **Gateway无法发现服务**
   - 确认Gateway已启用服务发现
   - 检查路由配置中的 `lb://` 前缀
   - 确认服务名称匹配

3. **端口冲突**
   - 检查端口是否被占用
   - 使用 `lsof -i :端口号` 检查

