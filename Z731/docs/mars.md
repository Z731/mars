# Mars 仓库总结

Mars 是腾讯微信团队开发的跨平台移动网络基础组件。本仓库是基于 Mars 的开发和验证工程，包含核心 C/C++ 网络库、Android/iOS/macOS/Windows 接入代码，以及聊天、日志和网络性能基准示例。

## 核心定位

Mars 面向移动应用的小数据量网络传输场景，提供跨平台网络能力，并关注以下目标：

- 移动网络下的低功耗和低流量消耗。
- 多平台统一接入和部署。
- 长连接、短连接和任务型网络请求的复用。
- 弱网、切网、网络恢复和超时等移动场景处理。
- 高性能日志、网络诊断和智能心跳等基础能力。

## 仓库结构

| 路径 | 用途 |
| --- | --- |
| [`mars/`](../../mars) | Mars 核心源代码、构建脚本、平台 SDK 和第三方依赖 |
| [`samples/android/marsSampleChat/`](../../samples/android/marsSampleChat) | Android 聊天完整示例 |
| [`samples/android/xlogSample/`](../../samples/android/xlogSample) | Android Xlog 最小集成示例 |
| [`samples/Server/`](../../samples/Server) | 聊天示例配套的 Java Netty/TCP 和 Jetty/HTTP 服务端 |
| [`samples/benchmark/`](../../samples/benchmark) | Android 和 iOS 的 Mars 短连接性能与弱网恢复基准测试 |
| [`README.md`](../../README.md) | Mars 官方集成说明 |
| [`Z731_Chat_mars.txt`](../../Z731_Chat_mars.txt) | 当前仓库的开发、构建、调试与验证记录 |

## 核心模块

### comm

[`mars/comm/`](../../mars/comm) 是公共基础库，提供线程、消息队列、协程、socket、DNS、网络平台抽象、字符串、时间、加密、缓存和跨平台容器等能力。

主要用途包括：

- 为 STN、SDT 和 Xlog 提供平台无关的基础设施。
- 封装 Android、iOS、macOS、Windows 和鸿蒙平台差异。
- 提供可靠的异步通信和定时任务机制。

### xlog

[`mars/xlog/`](../../mars/xlog) 是高性能日志组件。

主要能力：

- 文件日志和控制台日志。
- 异步日志写入，降低主线程开销。
- 日志清理、压缩和加密等处理能力。
- C/C++、Java 和 Objective-C 接口。
- 支持 Android、Apple 平台、Windows 等系统集成。

典型集成方式是加载 `c++_shared` 和 `marsxlog`，设置日志实现，打开异步 Appender，并指定日志目录和文件名前缀。

### sdt

[`mars/sdt/`](../../mars/sdt) 是网络诊断组件，用于分析和探测网络状态。

其职责包括：

- 记录或汇报网络诊断信息。
- 与平台网络事件配合检测异常。
- 为应用提供网络质量和连接状态相关统计。

### stn

[`mars/stn/`](../../mars/stn) 是 Mars 的核心信令网络模块，负责实际的数据传输和任务调度。

主要能力包括：

- 长连接和短连接通道。
- CGI 任务发送、取消和完成回调。
- DNS、IP 排序和网络源选择。
- 智能心跳、连接保活和长连接重连。
- 弱网、流量控制、频率限制和防雪崩。
- 动态超时、代理和任务优先级控制。
- 长连接推送消息的接收和分发。

Mars 通过任务描述指定主机、路径、命令 ID、超时及是否使用长连接或短连接；STN 根据配置选择连接通道并调度任务。

### app、baseevent 和 boot

- [`mars/app/`](../../mars/app) 管理应用级配置、回调和客户端信息。
- [`mars/baseevent/`](../../mars/baseevent) 处理前后台切换、网络变化等基础事件。
- [`mars/boot/`](../../mars/boot) 提供 Context 和 Manager 启动机制。

这些模块共同支持 Mars 的初始化、生命周期管理和平台事件通知。

## Mars 运行链路

典型 Android 初始化顺序如下：

```text
设置 App / STN / SDT 回调
  -> Mars.init()
  -> 初始化 Mars 2 managers 和 PlatformComm
  -> 设置客户端版本
  -> Mars.onCreate()
  -> 创建 STN network core
  -> 设置 Debug IP 和长短链服务器地址
  -> 确保长连接建立
  -> 通过 BaseEvent 通知前后台和网络变化
```

典型任务链路如下：

```text
业务代码构造任务
  -> MarsServiceProxy
  -> Android Service
  -> STN / network core
  -> 长连接或短连接
  -> 编码和解码响应
  -> onTaskEnd 回调
  -> 业务代码处理结果
```

长连接适合频繁通信和服务端主动推送；短连接适合独立 CGI 请求。业务任务可以同时声明两种通道，Mars 会根据配置和网络状态选择合适的方式。

## 构建方式

仓库根目录的 Mars 模块提供多平台构建脚本：

| 平台 | 入口 |
| --- | --- |
| Android | [`mars/build_android.py`](../../mars/build_android.py) |
| iOS | [`mars/build_ios.py`](../../mars/build_ios.py) |
| macOS | [`mars/build_osx.py`](../../mars/build_osx.py) |
| Windows | [`mars/build_windows.py`](../../mars/build_windows.py) |

构建脚本依赖 Python 3.10 或更高版本。Android 默认使用 CMake 和 NDK；本仓库还提供 Gradle 工程打包 Mars Android SDK AAR。

本地开发时，Mars native 库、Java manager 声明和 JNI 包装器需要保持一致。只替换 native `.so` 或 AAR 时，可能缺少 Mars 2 manager 的初始化代码。

## Android 聊天示例

[`marsSampleChat`](../../samples/android/marsSampleChat/README.md) 展示了基于 Mars 的完整聊天应用：

- 从服务端拉取话题列表。
- 在聊天页面发送文本消息。
- 使用长连接接收主动推送。
- 按话题保存内存中的聊天记录。
- 展示流量、任务、连接状态和网络诊断统计。
- 使用 Mars Xlog 写入文件日志并输出控制台日志。

当前示例中，业务应用通过 `MarsServiceProxy` 提交任务，并通过 Android Service 运行 Mars native 网络层。消息接收流程为：

```text
长连接推送
  -> MarsServiceNative
  -> 推送过滤器
  -> MainService 消息队列
  -> 业务 Handler
  -> Android 广播
  -> ChatDataCore
  -> 聊天界面刷新
```

示例保留 `NanoMarsTaskWrapper` 名称，但[应用构建配置](../../samples/android/marsSampleChat/app/build.gradle)使用 Protobuf Lite 和 Java Lite 生成器。主要协议位于 [app/src/main/proto/](../../samples/android/marsSampleChat/app/src/main/proto)。

## 配套服务端

[`samples/Server`](../../samples/Server/README.md) 提供聊天示例配套的 Java 服务：

- Netty TCP 代理默认监听 `8081`。
- Jetty/Jersey HTTP CGI 默认监听 `8080`。
- TCP 消息头包含长度、客户端版本、命令 ID、序号和 body 长度。
- HTTP CGI 处理 Hello、话题列表和发送消息等请求。
- 成功发送消息后向同一话题中的其他连接广播推送。

主要请求流程：

```text
Android 客户端
  -> 8081 TCP 长连接代理
  -> 8080 HTTP CGI
  -> CGI 返回业务结果，代理按结果触发话题推送
  -> 8081 TCP 响应或主动推送
  -> Android 客户端
```

上述为长链发信路径；列表可直接走 HTTP。代理会话使用内存 SQLite，不代表消息已持久化。真机调试时可使用以下命令，使手机上的本地地址通过 ADB 转发到开发机：

```sh
adb -s <device_serial> reverse tcp:8080 tcp:8080
adb -s <device_serial> reverse tcp:8081 tcp:8081
```

服务端启动、Java 环境、端口和验证方法见 [`运行服务手册.md`](../../samples/Server/运行服务手册.md)。

## Xlog 示例

[`xlogSample`](../../samples/android/xlogSample/README.md) 是最小的 Android 日志集成工程。

示例展示了：

- Java 层初始化 Xlog。
- CMake 和 JNI 构建共享库。
- Native 日志宏和 Android 日志兼容接口。
- `armeabi-v7a` 和 `arm64-v8a` 两种 ABI。
- API 16 与 API 19 的本地 Mars 和 OpenSSL 编译差异。

## Benchmark 示例

[`samples/benchmark`](../../samples/benchmark/README.md) 提供 Android 和 iOS 的手工性能对比：

- Mars 短连接与 OkHttp/AFNetworking 对比。
- 普通请求耗时、成功率和平均耗时统计。
- 网络丢包恢复后的敏感性测试。
- 可选的 64 KB 或 128 KB 大请求测试。

该目录不是独立可复现的自动化测试套件，其测试逻辑和服务器地址需要结合示例工程和手工验证使用。

## 已完成的主要验证

当前仓库中的 Android 本地构建和真机验证包括：

- ARMv7 和 ARM64 native 库构建成功。
- Mars Android SDK AAR 和聊天 APK 构建成功。
- Mars 2 managers 已在 `Mars.init()` 中初始化。
- 旧版 STN callback 已通过 callback bridge 接入。
- 两台真机的 JNI 兼容性测试通过。
- 聊天客户端可通过本机反向端口访问示例服务端。
- `/mars/getconvlist` 和消息发送链路已完成双机通信验证。
- 华为设备上已确认 Android 断点命中；OPPO 的首次调试曾因调试器占用、JDWP 握手和端口映射丢失而失败，清理后客户端已恢复运行。

## 使用建议

- 优先阅读官方 [`README.md`](../../README.md) 和对应平台示例。
- Android 聊天功能以 [`marsSampleChat`](../../samples/android/marsSampleChat/README.md) 为完整参考。
- Xlog 集成以 [`xlogSample`](../../samples/android/xlogSample/README.md) 为最小参考。
- 真机联调先启动 [`samples/Server`](../../samples/Server/README.md)，再逐设备配置 ADB reverse。
- 修改 Mars native 源码后，需要重新构建对应 ABI 和 SDK AAR，不能只替换 Java 壳。
- 聊天示例仍有局限：消息只保存在内存中，使用固定匿名账号和访问令牌，不是生产级认证和存储方案。
