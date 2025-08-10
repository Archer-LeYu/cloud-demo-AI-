# ClaudeProject - Java 8版Spring Cloud教学脚手架

> 基于Java 8的Spring Cloud微服务教学项目，包含商品、订单、用户服务和网关

## 📋 项目简介
这是一个专为教学设计的Spring Cloud微服务脚手架，包含：
- 完整的微服务架构（网关 + 服务注册中心 + 业务服务）
- Java 8 + Spring Boot 2.7.18 + Spring Cloud 2021.0.8
- MySQL 8.0 + MyBatis-Plus + Druid连接池
- Swagger 2.9.2 API文档

## 🏗️ 项目结构
```
claude-project/
├── claude-common/          # 公共模块（工具类、配置、异常处理）
├── claude-gateway/         # 网关服务（端口9000）
├── claude-product/         # 商品服务（端口8001）
├── claude-order/          # 订单服务（端口8002）
├── claude-user/           # 用户服务（端口8003，预留）
├── docker-compose.yml      # 一键启动脚本
└── README.md              # 本文档
```

## 🚀 快速开始

### 1. 环境要求
- Java 8+
- Maven 3.6+
- Docker (可选，用于一键启动MySQL和Nacos)

### 2. 一键启动（推荐）
```bash
# 启动MySQL和Nacos
docker-compose up -d

# 等待30秒后启动应用
mvn clean install
# 然后分别启动各服务
```

### 3. 手动启动
#### 3.1 启动基础设施
```bash
# 启动MySQL
docker run -d --name mysql8 \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=claude_product \
  -e MYSQL_DATABASE=claude_order \
  -p 3306:3306 \
  mysql:8.0

# 启动Nacos
docker run -d --name nacos \
  -e MODE=standalone \
  -p 8848:8848 \
  nacos/nacos-server:v2.3.0
```

#### 3.2 启动服务
```bash
# 安装依赖
mvn clean install

# 启动服务（按顺序）
cd claude-gateway && mvn spring-boot:run  # 端口9000
cd claude-product && mvn spring-boot:run  # 端口8001
cd claude-order && mvn spring-boot:run   # 端口8002
cd claude-user && mvn spring-boot:run    # 端口8003
```

## 🔗 服务地址
- 网关: http://localhost:9000
- 商品服务: http://localhost:8001
- 订单服务: http://localhost:8002
- 用户服务: http://localhost:8003

## 📚 API文档
- 网关Swagger: http://localhost:9000/swagger-ui.html
- 商品服务: http://localhost:8001/swagger-ui.html
- 订单服务: http://localhost:8002/swagger-ui.html

## 🧪 测试接口

### 商品服务测试
```bash
# 获取商品列表
curl http://localhost:8001/product/list

# 创建商品
curl -X POST http://localhost:8001/product \
  -H "Content-Type: application/json" \
  -d '{"name":"iPhone 15","price":6999.00,"stock":100}'
```

### 订单服务测试
```bash
# 创建订单
curl -X POST http://localhost:8002/order \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"items":[{"productId":1,"quantity":1,"price":6999.00}]}'

# 支付订单
curl -X POST http://localhost:8002/order/1/pay
```

### 网关测试
```bash
# 通过网关访问商品服务
curl http://localhost:9000/product/list

# 通过网关访问订单服务
curl http://localhost:9000/order/list
```

## 🛠️ 技术栈
- **后端框架**: Spring Boot 2.7.18 + Spring Cloud 2021.0.8
- **注册中心**: Nacos 2.3.0
- **数据库**: MySQL 8.0
- **ORM框架**: MyBatis-Plus 3.5.5
- **连接池**: Druid 1.2.20
- **API文档**: Swagger 2.9.2
- **工具库**: Lombok, Hutool

## 📖 学习路线
项目后续将按以下版本演进：
- v0.2: 日志链路追踪（Sleuth + Zipkin）
- v0.3: 消息总线（RabbitMQ）
- v0.4: 分布式事务（Seata）
- v0.5: 缓存（Redis + Caffeine）
- v0.6: 分库分表（ShardingSphere）
- v0.7: 网关灰度发布
- v0.8: 监控（Prometheus + Grafana）

## 🤝 参与贡献
欢迎提交Issue和PR，一起完善这个教学项目！