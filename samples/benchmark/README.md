# Mars Benchmark

`samples/benchmark` 提供 Android 和 iOS 的网络性能对比示例，用于比较 Mars 短连接与传统 HTTP 网络库在请求耗时、成功率和弱网恢复方面的表现。

该目录包含两套手动基准测试代码：

- Android：Mars 短连接与 OkHttp 对比。
- iOS：Mars 短连接与 AFNetworking 对比。

代码仍依赖示例服务器 `118.89.24.72`，主要用于开发和手工验证，不是独立可复现的自动化测试套件。

## 测试内容

### 普通请求测试

两个平台都会连续发送到 CGI `/mars/hello2` 的请求，并统计以下指标：

- 请求总数。
- 成功请求数。
- 总耗时。
- 平均每次成功请求耗时。
- 成功率。
- 单次请求耗时。

Mars 测试和 HTTP 库测试分别以最多 500 次成功请求为结束条件。每 50 次成功请求会输出一次阶段统计，结束时输出最终统计。

### 大请求测试

示例代码中保留了发送 64 KB 或 128 KB 请求数据的注释配置：

- Android：设置 Nano Protobuf `HelloRequest.dumpContent`。
- iOS：构造包含指定大小数据的 `HelloRequest`。

取消对应注释并重新编译后，可以用于比较小包和大包请求在两种网络实现上的表现。

### 网络敏感性测试

测试步骤如下：

1. 将网络设置为 100% 丢包。
2. 在网络丢包后分别等待约 5、10、15 秒至 40 秒恢复网络。
3. 观察 Mars 和传统 HTTP 请求恢复后的成功或失败耗时。

该场景用于比较网络恢复后，Mars 短连接和 HTTP 请求重新可用所需的时间。

## Android 实现

[BenchMarkTest.java](BenchMarkTest.java) 是 Android 测试入口。

主要组件：

- `BenchMarkTest`：测试控制器和统计状态。
- `BenchMarkScene`：普通测试和网络敏感性测试场景。
- `HelloTaskWrapper`：Mars 的 Nano Protobuf 请求任务封装。
- `doOkHttpRequest()`：使用 OkHttp 发起单次 HTTP 请求。

### Mars 测试

Mars 测试使用：

- 短连接：`ChannelType` 对应的短连接能力。
- CGi 命令：`cmdID = 8`。
- 请求地址：`118.89.24.72`。
- 请求路径：`/mars/hello2`。
- 协议：Nano Protocol Buffer。

请求任务通过 `MarsServiceProxy.send()` 提交。任务完成后：

1. 根据错误类型、错误码和响应 `retcode` 判断成功。
2. 累加任务数、成功数和成功请求耗时。
3. 每 50 次成功输出统计日志。
4. 未达到 500 次成功时继续发送下一次请求。

Mars 请求默认只启用短连接：

```java
setLongChannelSupport(false);
setShortChannelSupport(true);
```

### OkHttp 测试

OkHttp 测试使用独立线程循环执行请求：

1. 创建 `OkHttpClient`。
2. 构造 Nano `HelloRequest`。
3. 序列化为 `application/octet-stream` 请求体。
4. 访问 `http://118.89.24.72:8080/mars/hello2`。
5. 将响应字节解析为 `HelloResponse`。

请求头包含：

- `Cache-Control: no-cache`
- `Content-Type: application/octet-stream`
- `Connection: close`
- `Accept: */*`

每次请求成功后继续下一次，直到成功数达到 500。

### Android 敏感性测试

`StartSensitivityTest()` 会同时发起一次 OkHttp 请求和一次 Mars 短连接请求。测试线程和任务完成回调只记录耗时及错误信息，不进行连续请求。

## iOS 实现

[benchmark_afnetworking_mars.mm](benchmark_afnetworking_mars.mm) 是 iOS 测试实现，[benchmark_afnetworking_mars.h](benchmark_afnetworking_mars.h) 定义了测试入口。

主要组件：

- `BenchMark`：测试控制器。
- `AFProtobufRequestSerializer`：把 Protobuf 二进制数据直接写入 HTTP 请求体。
- `SceneMars`：Mars 测试场景。
- `SceneAF`：AFNetworking 测试场景。
- `SceneSensitivity`：网络恢复敏感性测试场景。

### Mars 测试

iOS Mars 测试使用：

- 短连接：`ChannelType_ShortConn`。
- 命令：`kSayHello2`。
- 主机：`118.89.24.72`。
- CGI：`/mars/hello2`。

测试通过 `NetworkService` 提交 `CGITask`。`onTaskEnd` 回调会统计成功数、平均耗时和成功率；达到 500 次成功后停止测试。

请求和响应使用生成的 Objective-C Protobuf 类型：

- `HelloRequest`
- `HelloResponse`

### AFNetworking 测试

iOS AFNetworking 测试使用：

1. 创建 `AFHTTPSessionManager`。
2. 使用 `AFProtobufRequestSerializer` 序列化请求。
3. 使用二进制 HTTP 响应解析器。
4. 发送到 `http://118.89.24.72:8080/mars/hello2`。
5. 在成功或失败回调中统计结果并发起下一次请求。

响应解析部分已保留，可根据实际响应类型启用 `HelloResponse` 解析。

### iOS 敏感性测试

`StartSensitivityTest()` 会同时发起一次 AFNetworking 请求和一次 Mars 短连接请求，并通过回调记录二者恢复网络后的耗时。

## 日志指标

测试会输出类似以下数据：

```text
total       已运行的总毫秒数
avg         成功请求的平均耗时
suc_rate    成功请求占任务请求的比例
suc_cnt     成功请求数
count       请求总数
cost        单次请求耗时
```

Android 使用 `Log.e()` 输出阶段和最终统计，iOS 使用 `NSLog()` 输出统计日志。

## 使用方式

运行前需要确保示例服务器可访问，并且移动设备或模拟器能够连接到：

```text
主机：118.89.24.72
短连接端口：由 Mars 配置决定
HTTP 端口：8080
CGI 路径：/mars/hello2
```

在对应示例工程中调用：

- Android：
  - `StartMarsTest()`：Mars 与 OkHttp 普通请求对比入口。
  - `StartOkHttpTest()`：OkHttp 普通请求测试入口。
  - `StartSensitivityTest()`：弱网恢复测试入口。
- iOS：
  - `StartMarsTest()`：Mars 普通请求测试入口。
  - `StartAfnetworkingTest()`：AFNetworking 普通请求测试入口。
  - `StartSensitivityTest()`：弱网恢复测试入口。

如需启用大包测试，请取消 Android 和 iOS 代码中 64 KB 或 128 KB 请求注释，并重新编译对应工程。

## 工程用途

该目录适合作为：

- Mars 短连接与第三方 HTTP 客户端的性能对比参考。
- Android 和 iOS 平台网络请求耗时统计示例。
- 弱网恢复和网络敏感性测试入口。
- 小包及大包请求性能测试的实验基础。
- Mars Task、`CGITask`、OkHttp 和 AFNetworking 集成方式的参考。
