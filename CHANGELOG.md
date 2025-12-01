# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - 2025-11-28

### Added
- Initial release of Message Push SDK for Java
- Support for synchronous message sending
- Support for asynchronous message sending with CompletableFuture
- HMAC-SHA256 signature authentication
- Single message sending
- Batch message sending
- Task status query
- Configurable HTTP client with timeout and retry support
- Comprehensive error handling with custom exceptions
- Java 8+ compatibility
- Maven and Gradle build support
- Complete documentation and examples

### Features
- Send single messages through various channels (SMS, Email, WeChat, DingTalk, etc.)
- Send batch messages to multiple receivers
- Query message task status
- Template parameter support
- Signature name configuration for SMS messages
- Scheduled message sending support
- Thread-safe client implementation
- Async operations with CompletableFuture
- Builder pattern for request objects
- Comprehensive unit tests

[1.0.0]: https://github.com/cnb/message-push4j/releases/tag/v1.0.0

