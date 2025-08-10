# ClaudeProject – Java 8 版基础骨架（v0.1-Java8）

> 为后续学习 RabbitMQ、分布式事务、链路追踪等中间件，准备一个 **最小可运行、易插拔、易扩展** 的 Spring Cloud 教学型脚手架。  
> **注意**：本版本全面兼容 **Java 8**。

---

## 1. 项目定位
- **教学型脚手架**：仅包含最通用的业务（order / product CRUD）。
- **可演进的中间件试验田**：任何新组件都以「独立 module」或「独立 starter」形式接入，不污染既有代码。
- **技术栈**：
   - **Java 8**
   - Spring Boot **2.7.18**
   - Spring Cloud **2021.0.8**
   - Spring Cloud Alibaba **2021.0.5.0**
   - MyBatis-Plus **3.5.5**
   - MySQL **8.0.33**
   - Maven 多模块

---

## 2. 总体架构（仅 v0.1 必需部分）
```
claude-project               ← Git 根目录
├── claude-common            ← 工具、常量、异常、公共配置
├── claude-gateway           ← Spring Cloud Gateway（端口 9000）
├── claude-product           ← 商品服务（端口 8001）
├── claude-order             ← 订单服务（端口 8002）
├── claude-user              ← 预留用户服务（端口 8003，v0.1 仅建模块）
└── pom.xml                  ← 聚合父 pom
```
- **注册中心 / 配置中心**：Nacos（单机，端口 8848）。
- **数据源**：每个服务独立库（`claude_product` / `claude_order`）。

---

## 3. 模块详细说明

### 3.1 `claude-common`
| 包 | 作用 |
|---|---|
| `config` | `MyBatisPlusConfig`, `GlobalExceptionHandler` |
| `model` | `BaseEntity`（含 `id`, `create_time`, `update_time`） |
| `dto` | 统一响应 `R<T>`、分页 `PageResp<T>` |
| `exception` | `BizException`, `ErrorCodeEnum` |
| `util` | SnowFlake 分布式 ID 生成器 |

### 3.2 `claude-gateway`
- 路由配置：/product/** → claude-product；/order/** → claude-order
- 跨域、Swagger 聚合（Knife4j 3.x）

### 3.3 `claude-product`

ProductApp
├── controller   ProductController（CRUD + 分页）
├── service
├── mapper
├── domain       ProductDO
├── dto          ProductCreateReq / ProductUpdateReq / ProductDTO
└── resources
├── mapper/*.xml
├── db/schema.sql
└── application.yml


### 3.4 `claude-order`
目录同 product，额外包含：
- `feign.ProductFeignClient`：调用商品服务扣减库存
- `OrderItemDO`：订单-商品 1-N 关系

### 3.5 `claude-user`
v0.1 仅保留空壳，后续做登录、鉴权、JWT。

---

## 4. 数据库设计（v0.1）

### 4.1 `claude_product`
```sql
CREATE TABLE product (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  name        VARCHAR(100) NOT NULL,
  price       DECIMAL(10,2),
  stock       INT,
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```
###  4.2 `claude_order`
```sql
CREATE TABLE `order` (
  id          BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id     BIGINT,
  total_price DECIMAL(10,2),
  status      TINYINT,
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);


CREATE TABLE order_item (
  id        BIGINT AUTO_INCREMENT PRIMARY KEY,
  order_id  BIGINT,
  product_id BIGINT,
  quantity  INT,
  price     DECIMAL(10,2)
);

```

## 5. 依赖版本（父 pom 统一）
```xml
<properties>
    <maven.compiler.source>1.8</maven.compiler.source>
    <maven.compiler.target>1.8</maven.compiler.target>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>

    <spring-boot.version>2.7.18</spring-boot.version>
    <spring-cloud.version>2021.0.8</spring-cloud.version>
    <spring-cloud-alibaba.version>2021.0.5.0</spring-cloud-alibaba.version>

    <mybatis-plus.version>3.5.5</mybatis-plus.version>
    <mysql.version>8.0.33</mysql.version>
    <knife4j.version>3.0.3</knife4j.version>
</properties>

<dependencyManagement>
    <dependencies>
        <!-- Spring Boot -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-dependencies</artifactId>
            <version>${spring-boot.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>

        <!-- Spring Cloud -->
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-dependencies</artifactId>
            <version>${spring-cloud.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>

        <!-- Spring Cloud Alibaba -->
        <dependency>
            <groupId>com.alibaba.cloud</groupId>
            <artifactId>spring-cloud-alibaba-dependencies</artifactId>
            <version>${spring-cloud-alibaba.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

## 6. 一键启动脚本（Dev 环境）
Nacos
docker run -d --name nacos -e MODE=standalone -p 8848:8848 nacos/nacos-server:v2.3.0

MySQL
docker run -d --name mysql8 \
-e MYSQL_ROOT_PASSWORD=root \
-p 3306:3306 \
mysql:8.0

初始化 SQL
各服务的 resources/db/schema.sql 会在首次启动时自动执行

## 7. 端点约定
| 服务                  | 文档地址                             |
| ------------------- | -------------------------------- |
| Gateway Swagger（聚合） | <http://localhost:9000/doc.html> |
| product             | <http://localhost:8001/doc.html> |
| order               | <http://localhost:8002/doc.html> |

## 8.后续演进路线（仅列表，不在v0.1实现）
| 版本   | 目标                                 |
| ---- | ---------------------------------- |
| v0.2 | 日志链路追踪：Sleuth + Zipkin             |
| v0.3 | 消息总线：RabbitMQ                      |
| v0.4 | 分布式事务：Seata AT 模式                  |
| v0.5 | 缓存：Spring Cache + Redis + Caffeine |
| v0.6 | 分库分表：ShardingSphere-JDBC           |
| v0.7 | 网关灰度：LoadBalancer + Nacos 权重       |
| v0.8 | 监控：Prometheus + Grafana            |
| v0.9 | K8s & Helm 一键部署                    |
| v1.0 | 完整 DevOps：GitLab CI、Sonar、蓝绿发布     |

## 9. v0.1 交付 checklist
-    [ ] Maven 多模块根 pom
-    [ ] 5 个可启动子模块（common / gateway / product / order / user）
-    [ ] 所有服务注册到 Nacos，通过网关正常访问
-    [ ] product & order CRUD，order 能远程调用 product 扣库存
-    [ ] 统一返回、全局异常、Swagger 文档、MyBatis-Plus 分页
-    [ ] README：如何一键启动（Nacos、MySQL、各服务）

## 10. 给 Claude 的 Java8 专用提示词
请基于《ClaudeProject – Java 8 版基础骨架（v0.1-Java8）》：
1. 使用 Java 8、Spring Boot 2.7.18、Spring Cloud 2021.0.8、Spring Cloud Alibaba 2021.0.5.0
2. 所有子模块 maven.compiler.source/target=1.8
3. 其余目录结构、业务 CRUD、docker-compose 一键启动要求与之前完全一致
4. 生成可直接运行的 Maven 多模块工程