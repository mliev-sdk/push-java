# 快速入门指南

## 项目概述

这是一个完整的 Java 消息推送 SDK，支持短信、邮件、企业微信、钉钉等多种推送渠道。

## 项目结构

```
message-push4j/
├── src/
│   ├── main/
│   │   ├── java/com/cnb/push/
│   │   │   ├── MessagePushClient.java              # 同步客户端
│   │   │   ├── MessagePushAsyncClient.java         # 异步客户端
│   │   │   ├── config/
│   │   │   │   └── ClientConfig.java               # 配置类
│   │   │   ├── auth/
│   │   │   │   └── SignatureGenerator.java         # 签名生成器
│   │   │   ├── request/
│   │   │   │   ├── SendMessageRequest.java         # 发送请求
│   │   │   │   └── BatchSendRequest.java           # 批量请求
│   │   │   ├── response/
│   │   │   │   ├── ApiResponse.java                # 响应包装
│   │   │   │   ├── SendMessageResponse.java        # 发送响应
│   │   │   │   ├── BatchSendResponse.java          # 批量响应
│   │   │   │   └── TaskStatusResponse.java         # 状态响应
│   │   │   ├── http/
│   │   │   │   ├── HttpClient.java                 # HTTP 客户端接口
│   │   │   │   └── DefaultHttpClient.java          # 默认实现
│   │   │   ├── exception/
│   │   │   │   ├── PushException.java              # 基础异常
│   │   │   │   ├── AuthException.java              # 认证异常
│   │   │   │   └── ApiException.java               # API 异常
│   │   │   ├── util/
│   │   │   │   ├── JsonUtil.java                   # JSON 工具
│   │   │   │   └── StringUtil.java                 # 字符串工具
│   │   │   └── example/
│   │   │       ├── QuickStartExample.java          # 快速开始示例
│   │   │       ├── BatchSendExample.java           # 批量发送示例
│   │   │       └── AsyncExample.java               # 异步调用示例
│   │   └── resources/
│   │       └── version.properties                  # 版本信息
│   └── test/
│       └── java/com/cnb/push/
│           ├── SignatureGeneratorTest.java         # 签名测试
│           ├── MessagePushClientTest.java          # 客户端测试
│           └── IntegrationTest.java                # 集成测试
├── pom.xml                                          # Maven 配置
├── build.gradle                                     # Gradle 配置
├── gradlew                                          # Gradle 包装脚本
├── gradlew.bat                                      # Windows Gradle 脚本
├── README.md                                        # 详细文档
├── CHANGELOG.md                                     # 变更日志
├── LICENSE                                          # MIT 许可证
└── .gitignore                                       # Git 忽略文件
```

## 核心功能

### ✅ 已实现功能

1. **同步客户端 (MessagePushClient)**
   - 发送单条消息
   - 批量发送消息
   - 查询任务状态
   - 自动签名认证

2. **异步客户端 (MessagePushAsyncClient)**
   - 基于 CompletableFuture 的异步调用
   - 回调接口支持
   - 线程池管理

3. **认证与安全**
   - HMAC-SHA256 签名算法
   - 自动生成时间戳和 Nonce
   - 防重放攻击

4. **错误处理**
   - 完整的异常体系
   - 自动重试机制
   - 详细的错误码

5. **配置管理**
   - 灵活的配置选项
   - Builder 模式
   - 连接池管理

## 构建项目

### 使用 Maven

```bash
# 编译项目
mvn clean compile

# 运行测试
mvn test

# 打包（生成 JAR 文件）
mvn clean package

# 安装到本地 Maven 仓库
mvn clean install

# 跳过测试打包
mvn clean package -DskipTests
```

生成的 JAR 文件位于 `target/message-push4j-1.0.0.jar`

### 使用 Gradle

```bash
# 编译项目
./gradlew build

# 运行测试
./gradlew test

# 打包
./gradlew jar

# 安装到本地 Maven 仓库
./gradlew publishToMavenLocal

# 跳过测试打包
./gradlew build -x test
```

生成的 JAR 文件位于 `build/libs/message-push4j-1.0.0.jar`

## 快速使用

### 1. 添加依赖

#### Maven

```xml
<dependency>
    <groupId>com.cnb</groupId>
    <artifactId>message-push4j</artifactId>
    <version>1.0.0</version>
</dependency>
```

#### Gradle

```gradle
implementation 'com.cnb:message-push4j:1.0.0'
```

### 2. 基础示例

```java
import com.cnb.push.MessagePushClient;
import com.cnb.push.request.SendMessageRequest;
import com.cnb.push.response.SendMessageResponse;

public class Example {
    public static void main(String[] args) {
        // 创建客户端
        MessagePushClient client = new MessagePushClient(
            "https://your-domain.com",
            "your_app_id",
            "your_app_secret"
        );
        
        try {
            // 发送消息
            SendMessageRequest request = SendMessageRequest.builder()
                .channelId(1)
                .receiver("13800138000")
                .templateParam("code", "123456")
                .build();
            
            SendMessageResponse response = client.sendMessage(request);
            System.out.println("Task ID: " + response.getTaskId());
            
        } finally {
            client.close();
        }
    }
}
```

### 3. 运行示例代码

项目包含三个完整的示例：

```bash
# 编译后运行示例
java -cp target/message-push4j-1.0.0.jar com.cnb.push.example.QuickStartExample
java -cp target/message-push4j-1.0.0.jar com.cnb.push.example.BatchSendExample
java -cp target/message-push4j-1.0.0.jar com.cnb.push.example.AsyncExample
```

**注意**：运行示例前需要修改示例代码中的 API 地址和认证信息。

## 测试

### 运行单元测试

```bash
# Maven
mvn test

# Gradle
./gradlew test
```

### 集成测试

集成测试默认被 `@Ignore` 标记，需要真实的 API 端点才能运行。

要运行集成测试：
1. 打开 `src/test/java/com/cnb/push/IntegrationTest.java`
2. 修改 `BASE_URL`、`APP_ID`、`APP_SECRET` 为实际值
3. 移除 `@Ignore` 注解
4. 运行测试

## 配置说明

### 基础配置

```java
MessagePushClient client = new MessagePushClient(
    "https://your-domain.com",  // API 基础 URL
    "your_app_id",              // 应用 ID
    "your_app_secret"           // 应用密钥
);
```

### 高级配置

```java
ClientConfig config = ClientConfig.builder()
    .baseUrl("https://your-domain.com")
    .appId("your_app_id")
    .appSecret("your_app_secret")
    .connectTimeout(10000)      // 连接超时（毫秒）
    .readTimeout(10000)         // 读取超时（毫秒）
    .maxRetries(3)              // 最大重试次数
    .retryDelay(1000)           // 重试延迟（毫秒）
    .corePoolSize(5)            // 线程池核心大小
    .maximumPoolSize(10)        // 线程池最大大小
    .build();

MessagePushClient client = new MessagePushClient(config);
```

## 常见问题

### 1. 签名验证失败？

- 检查 `appSecret` 是否正确
- 确保系统时间正确（服务端会校验时间戳在 ±5 分钟内）
- 检查请求参数是否正确

### 2. 连接超时？

- 增加超时时间：`config.setConnectTimeout(15000)`
- 检查网络连接
- 确认 API 地址正确

### 3. 线程安全？

- `MessagePushClient` 和 `MessagePushAsyncClient` 都是线程安全的
- 建议使用单例模式，避免频繁创建客户端

### 4. 如何启用日志？

SDK 使用 SLF4J，添加日志实现依赖即可：

```xml
<dependency>
    <groupId>ch.qos.logback</groupId>
    <artifactId>logback-classic</artifactId>
    <version>1.2.11</version>
</dependency>
```

## 下一步

- 查看完整文档：[README.md](README.md)
- 查看 API 对接文档：[API_INTEGRATION.md](API_INTEGRATION.md)
- 查看变更日志：[CHANGELOG.md](CHANGELOG.md)
- 运行示例代码：`src/main/java/com/cnb/push/example/`

## 技术支持

- GitHub Issues: https://github.com/cnb/message-push4j/issues
- Email: dev@cnb.cool
- 官网: https://cnb.cool

---

**祝使用愉快！** 🎉

