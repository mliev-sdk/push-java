# Message Push SDK for Java

[![Maven Central](https://img.shields.io/maven-central/v/com.cnb/message-push4j.svg)](https://search.maven.org/artifact/com.cnb/message-push4j)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Java Version](https://img.shields.io/badge/Java-8%2B-blue.svg)](https://www.oracle.com/java/)

一个功能完整、易于使用的 Java 消息推送 SDK，支持短信、邮件、企业微信、钉钉等多种推送渠道。

## 特性

- ✅ **支持 Java 8+**：最大化兼容性，支持 Java 8 到 Java 21+
- 🚀 **同步和异步**：支持同步调用和基于 CompletableFuture 的异步调用
- 🔐 **安全认证**：内置 HMAC-SHA256 签名算法，确保 API 调用安全
- 📦 **丰富功能**：单条发送、批量发送、任务状态查询
- 🛠 **灵活配置**：支持超时、重试、线程池等配置
- 📝 **完整文档**：详细的 API 文档和使用示例
- 🧪 **测试覆盖**：完整的单元测试和集成测试
- 🏗 **双构建支持**：同时支持 Maven 和 Gradle

## 快速开始

### Maven 依赖

```xml
<dependency>
    <groupId>com.cnb</groupId>
    <artifactId>message-push4j</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Gradle 依赖

```gradle
implementation 'com.cnb:message-push4j:1.0.0'
```

### 基础使用

```java
import com.cnb.push.MessagePushClient;
import com.cnb.push.request.SendMessageRequest;
import com.cnb.push.response.SendMessageResponse;

// 创建客户端
MessagePushClient client = new MessagePushClient(
    "https://your-domain.com",  // API 基础 URL
    "your_app_id",              // 应用 ID
    "your_app_secret"           // 应用密钥
);

// 发送单条消息
SendMessageRequest request = SendMessageRequest.builder()
    .channelId(1)                          // 通道 ID
    .receiver("13800138000")               // 接收者（手机号/邮箱/用户ID）
    .templateParam("code", "123456")       // 模板参数
    .templateParam("expire_time", "5")     // 模板参数
    .signatureName("您的公司名称")          // 签名名称（可选）
    .build();

try {
    SendMessageResponse response = client.sendMessage(request);
    System.out.println("Task ID: " + response.getTaskId());
    System.out.println("Status: " + response.getStatus());
} finally {
    client.close();
}
```

## 详细文档

### 1. 客户端配置

使用 `ClientConfig` 进行高级配置：

```java
import com.cnb.push.config.ClientConfig;

ClientConfig config = ClientConfig.builder()
    .baseUrl("https://your-domain.com")
    .appId("your_app_id")
    .appSecret("your_app_secret")
    .connectTimeout(10000)      // 连接超时（毫秒）
    .readTimeout(10000)         // 读取超时（毫秒）
    .maxRetries(3)              // 最大重试次数
    .retryDelay(1000)           // 重试延迟（毫秒）
    .corePoolSize(5)            // 核心线程池大小
    .maximumPoolSize(10)        // 最大线程池大小
    .build();

MessagePushClient client = new MessagePushClient(config);
```

### 2. 发送单条消息

```java
SendMessageRequest request = SendMessageRequest.builder()
    .channelId(1)
    .receiver("13800138000")
    .templateParam("code", "123456")
    .signatureName("公司名称")
    .build();

SendMessageResponse response = client.sendMessage(request);
System.out.println("Task ID: " + response.getTaskId());
```

### 3. 批量发送消息

```java
import com.cnb.push.request.BatchSendRequest;
import com.cnb.push.response.BatchSendResponse;

BatchSendRequest request = BatchSendRequest.builder()
    .channelId(1)
    .addReceiver("13800138000")
    .addReceiver("13800138001")
    .addReceiver("13800138002")
    .templateParam("content", "系统将于今晚 22:00 进行维护")
    .templateParam("duration", "2 小时")
    .signatureName("公司名称")
    .build();

BatchSendResponse response = client.sendBatch(request);
System.out.println("Batch ID: " + response.getBatchId());
System.out.println("Success: " + response.getSuccessCount() + "/" + response.getTotalCount());
```

### 4. 查询任务状态

```java
import com.cnb.push.response.TaskStatusResponse;

TaskStatusResponse status = client.queryTask(taskId);
System.out.println("Status: " + status.getStatus());
System.out.println("Message Type: " + status.getMessageType());
System.out.println("Receiver: " + status.getReceiver());
System.out.println("Content: " + status.getContent());
```

### 5. 异步调用

#### 使用 CompletableFuture

```java
import com.cnb.push.MessagePushAsyncClient;
import java.util.concurrent.CompletableFuture;

MessagePushAsyncClient asyncClient = new MessagePushAsyncClient(
    "https://your-domain.com",
    "your_app_id",
    "your_app_secret"
);

SendMessageRequest request = SendMessageRequest.builder()
    .channelId(1)
    .receiver("13800138000")
    .templateParam("code", "123456")
    .build();

CompletableFuture<SendMessageResponse> future = asyncClient.sendMessage(request);

// 方式 1：阻塞等待结果
SendMessageResponse response = future.get();

// 方式 2：异步处理结果
future.thenAccept(resp -> {
    System.out.println("Task ID: " + resp.getTaskId());
}).exceptionally(throwable -> {
    System.err.println("Error: " + throwable.getMessage());
    return null;
});

// 记得关闭客户端
asyncClient.shutdown();
```

#### 使用回调接口

```java
asyncClient.sendMessage(request, new MessagePushAsyncClient.AsyncCallback<SendMessageResponse>() {
    @Override
    public void onSuccess(SendMessageResponse result) {
        System.out.println("Success! Task ID: " + result.getTaskId());
    }
    
    @Override
    public void onFailure(Throwable throwable) {
        System.err.println("Failed: " + throwable.getMessage());
    }
});
```

### 6. 定时发送

```java
SendMessageRequest request = SendMessageRequest.builder()
    .channelId(1)
    .receiver("13800138000")
    .templateParam("code", "123456")
    .scheduledAt("2025-12-01T10:00:00Z")  // ISO 8601 格式
    .build();
```

## 错误处理

SDK 提供了三种主要异常类型：

- `PushException`：基础异常类
- `AuthException`：认证相关异常（签名错误、应用未授权等）
- `ApiException`：API 调用异常（参数错误、业务错误等）

```java
import com.cnb.push.exception.ApiException;
import com.cnb.push.exception.AuthException;

try {
    SendMessageResponse response = client.sendMessage(request);
    // 处理成功响应
} catch (AuthException e) {
    System.err.println("认证失败: " + e.getMessage());
    System.err.println("错误码: " + e.getErrorCode());
} catch (ApiException e) {
    System.err.println("API 调用失败: " + e.getMessage());
    System.err.println("HTTP 状态码: " + e.getHttpStatusCode());
    System.err.println("错误码: " + e.getErrorCode());
} catch (Exception e) {
    System.err.println("未知错误: " + e.getMessage());
}
```

## 常见错误码

| 错误码 | 说明 | 处理建议 |
|--------|------|----------|
| 10001 | 请求参数错误 | 检查请求参数格式 |
| 20001 | 未授权 | 检查认证头是否完整 |
| 20003 | 签名验证失败 | 检查签名算法和密钥 |
| 20004 | 时间戳无效 | 检查系统时间是否正确 |
| 30001 | 超出速率限制 | 降低请求频率 |
| 30003 | 通道不存在 | 检查 channel_id 是否正确 |

完整错误码列表请参考 [API 文档](API_INTEGRATION.md#错误码参考)。

## 线程安全

- `MessagePushClient` 是线程安全的，可以在多线程环境中共享使用
- `MessagePushAsyncClient` 也是线程安全的
- 建议在应用中创建单例客户端，避免频繁创建和销毁

```java
// 推荐：单例模式
public class MessagePushClientFactory {
    private static volatile MessagePushClient instance;
    
    public static MessagePushClient getInstance() {
        if (instance == null) {
            synchronized (MessagePushClientFactory.class) {
                if (instance == null) {
                    instance = new MessagePushClient(
                        "https://your-domain.com",
                        "your_app_id",
                        "your_app_secret"
                    );
                }
            }
        }
        return instance;
    }
}
```

## 构建项目

### Maven

```bash
# 编译
mvn clean compile

# 运行测试
mvn test

# 打包
mvn clean package

# 安装到本地仓库
mvn clean install

# 跳过测试打包
mvn clean package -DskipTests
```

### Gradle

```bash
# 编译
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

## 最佳实践

1. **Nonce 唯一性**：SDK 自动为每次请求生成唯一的 UUID nonce，防止重放攻击
2. **重试策略**：SDK 内置重试机制，默认最多重试 3 次
3. **批量限制**：单次批量发送建议不超过 500 条
4. **超时设置**：默认超时为 10 秒，可根据实际情况调整
5. **日志记录**：SDK 使用 SLF4J，建议配置日志框架（如 Logback）
6. **资源释放**：使用完毕后调用 `close()` 或 `shutdown()` 释放资源

## 日志配置

SDK 使用 SLF4J 作为日志接口，你可以使用任何兼容的日志实现（如 Logback、Log4j2）。

### Logback 配置示例

```xml
<!-- src/main/resources/logback.xml -->
<configuration>
    <appender name="STDOUT" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <pattern>%d{HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>
    
    <logger name="com.cnb.push" level="INFO"/>
    
    <root level="INFO">
        <appender-ref ref="STDOUT" />
    </root>
</configuration>
```

## 示例代码

完整的示例代码请参考 [IntegrationTest.java](src/test/java/com/cnb/push/IntegrationTest.java)。

## 贡献

欢迎贡献代码、报告问题或提出建议！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/amazing-feature`)
3. 提交更改 (`git commit -m 'Add some amazing feature'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 提交 Pull Request

## 许可证

本项目采用 MIT 许可证 - 详见 [LICENSE](LICENSE) 文件。

## 联系方式

- 问题反馈：[GitHub Issues](https://github.com/cnb/message-push4j/issues)
- 邮箱：dev@cnb.cool
- 官网：[https://cnb.cool](https://cnb.cool)

## 更新日志

详见 [CHANGELOG.md](CHANGELOG.md)。

---

**注意**：请妥善保管您的 `app_secret`，不要在代码中硬编码或提交到版本控制系统。建议使用环境变量或配置文件管理敏感信息。

