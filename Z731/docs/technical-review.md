# Mars 技术评审稿｜从聊天任务到跨端网络内核

[单页结论](conversation-summary.md) · [逐目录、包、文件和字段](catalog/index.md) · [依赖库](third-party-libraries.md) · [汇报稿](briefing.md) · [口述稿](interview.md)

## 1. 评审范围与结论

基线为 `Z731/mars` 的 `0f50470e` 跟踪路径。一个 Git 仓库里有多套工程，不是多个独立服务仓库。上游 [Tencent/mars](https://github.com/Tencent/mars) 提供跨平台网络和日志组件；本仓库的重点是本地 SDK 接入、旧业务回调兼容及样例联调。示例服务端不是 SDK 运行时必需的后端。

**建议接受为集成参考，暂不作为生产容量或可靠性依据。** 已有证据能串起双机发信、收信和回调；尚不能证明高负载下任务都能结束、进程重启后消息可恢复，或各平台表现一致。以下源码关系为静态核对，设备数字来自[历史实测](../../samples/android/marsSampleChat/真机调试与基准测试总结.md)，本次未重新运行应用。

## 2. 根目录、模块与层次

根级只有治理、说明和脚本，没有业务类。图中实线标注使用方向，虚线为文档、配置或产物关系，不表示同步调用。

```mermaid
flowchart TD
  R["README.md / CONTRIBUTING.md"] -.接入与贡献.-> M["mars/"]
  L["LICENSE / Copyright Notice of Boost"] -.许可.-> M
  C[".code.yaml / clang_format_ignore.txt / .gitignore"] -.统计、格式、跟踪范围.-> W["工作树"]
  B["codecc.sh"] --> P["mars/build_android.py"]
  P --> M
  Z["Z731_Chat_mars.txt"] -.历史问题.-> D["Z731/docs/"]
  D -.记录.-> S["samples/"]
  D -.说明.-> M
  S -->|客户端接入| M
```

```mermaid
flowchart TD
  A["Android 聊天 app"] --> W["wrapper / Binder"]
  W --> J["mars_android_sdk / JNI"]
  I["Mac、iOS、Windows 客户端"] --> N["原生接口、平台回调与封包"]
  J --> E["boot / app / baseevent"]
  J --> T["stn"]
  N --> T
  T -->|读取配置与事件| E
  T --> U["comm：队列、DNS、socket"]
  H["sdt：网络检查"] --> U
  X["xlogSample / Apple 日志样例"] --> X1["xlog"]
  X1 --> U
  X1 --> Z["zlib / zstd"]
  T -->|短链 HTTP| G["Server HTTP 8080"]
  T -->|长链 TCP| F["Server Netty 8081"]
  F -->|业务转发| G
  F --> Q["TopicChats / ProxySession"]
  K["benchmark"] -.借用宿主.-> A
```

构建视角另看 [CMakeLists.txt](../../mars/CMakeLists.txt) 和 [settings.gradle](../../mars/settings.gradle)：CMake 收集原生子目标，Gradle 区分完整 SDK 与日志 SDK。`add_subdirectory` 不表示每个产物都链接全部目标。Android 聊天的 app 与 wrapper 都使用本地 AAR；日志样例走 Java 源码和独立 `.so`，不能靠更新聊天 AAR 同步它。

## 3. 目录 → 作用 → 依赖 → 上下游（两页模块表）

按根目录内路径排序。上游是使用者或事件源，下游是被使用者或输出；完整子目录、包名和直接文件 ID 见[详细表](catalog/index.md)。

### 第 1 页：原生库、构建与 SDK

|目录 / 文件入口|作用|依赖|上游 → 下游|
|---|---|---|---|
|[docs](.)|记录构建、联调与限制|源码、实测记录|开发与测试 → 评审和交接|
|[mars](../../mars)|平台构建；`build_android.py`、`build_ios.py`、`build_osx.py`、`build_watch.py`、`build_windows.py` 分平台入口|工具链、CMake、`mars_utils.py`|构建者 → 原生库或框架|
|[app](../../mars/app)|`app_manager.cc` 提供应用身份与客户端配置接口|Context、平台回调|宿主配置 → 网络组件|
|[baseevent](../../mars/baseevent)|`base_logic.h` 定义生命周期和网络变化入口|事件信号、comm|系统事件 → 订阅方|
|[boost](../../mars/boost)|模板、信号、线程与上下文支持|平台编译条件|原生使用方 → 基础算法与类型|
|[boot](../../mars/boot)|`context.cc` 管理按上下文注册的 manager|`base_manager.h`|启动逻辑 → manager 查询|
|[comm](../../mars/comm)|队列、线程、定时器、DNS、socket 和系统适配|平台 API、部分 Boost 组件|STN、SDT、日志 → OS|
|[googlemock](../../mars/googlemock) / [googletest](../../mars/googletest)|替身和断言|测试编译环境|测试用例 → 测试结果|
|[gradle](../../mars/gradle)|依赖、发布脚本与 wrapper|Gradle、Android 插件|工程配置 → 打包任务|
|[libraries](../../mars/libraries)|完整 SDK 提供 JNI、封包和管理器；日志 SDK 提供精简接口|Java 接口、原生库|应用 → 本地 AAR / JNI|
|[lint](../../mars/lint)|风格与静态检查工具|配置和规则文件|扫描脚本 → 诊断|
|[mars-log-mac.xcodeproj](../../mars/mars-log-mac.xcodeproj)|macOS 日志工程配置|Xcode|构建流程 → 日志目标|
|[openssl](../../mars/openssl) / [rapidjson](../../mars/rapidjson)|平台加密库与 JSON 头文件|目标 ABI、编译头路径|引用方 → 密码学或 JSON 接口|
|[sdt](../../mars/sdt)|`sdt_core.cc` 编排探测；`activecheck` 定义检查器，`checkimpl` 执行查询|comm、平台网络|诊断请求 → 检测结果|
|[stn](../../mars/stn)|`stn_logic.cc` 路由，`stn_manager.cc` 接管任务，`src` 调度通道|boot、app、事件、comm|SDK → TCP / HTTP → 回调|
|[xlog](../../mars/xlog)|`appender.cc` 组织日志写入，缓冲实现区分压缩方式|comm、压缩与可选加密|日志调用 → 控制台或文件|
|[zstd](../../mars/zstd)|压缩库以及独立工具、测试|C 工具链、xxHash|日志缓冲等 → 压缩字节|

### 第 2 页：工程、业务包与调用方

|目录 / 工程|作用|依赖|上游 → 下游|
|---|---|---|---|
|[Mac](../../samples/Mac)|`CoreUI` 展示，`Bussiness` 组织 CGI，`PublicComponentV2` 适配回调|Xcode、Proto、Mars|窗口 → NetworkService → 原生网络|
|[Server](../../samples/Server)|启动脚本和 Gradle 聚合；[settings](../../samples/Server/settings.gradle) 仅纳入 `:server`，`app` 是另存的 Android 工程内容|Java 8、旧 Gradle|启动者 → Jetty、Netty|
|[server / datacenter](../../samples/Server/server/src/main/java/com/tencent/mars/datacenter)|`CacheData` 建立内存 SQLite|SQLite JDBC|ProxyServer、ProxySession → 临时会话数据|
|[logicserver](../../samples/Server/server/src/main/java/com/tencent/mars/logicserver)|按连接管理会话，按话题维护通道集合|CacheData、Netty|代理处理器 → 会话查找、推送|
|[proxy](../../samples/Server/server/src/main/java/com/tencent/mars/proxy)|拆包、命令路由、连接活动检查、回写|Netty、HTTP 客户端|TCP 8081 → CGI 或心跳处理|
|[webserver](../../samples/Server/server/src/main/java/com/tencent/mars/webserver)|Hello、Echo、列表和发信接口|Jersey、Protobuf|HTTP 8080 → 二进制响应|
|[Windows](../../samples/Windows)|对话框和 `Business/MarsWrapper` 封装 CGI|WTL、Protobuf、CMake|窗口 → 任务 → 原生回调|
|[android / marsSampleChat / app](../../samples/android/marsSampleChat/app)|`sample` 初始化与列表；`chat` 发信与内存模型；`core` 事件分发；`statistic` 显示报告|wrapper、AAR、Protobuf Lite|界面 → 任务；推送 → 界面|
|[wrapper](../../samples/android/marsSampleChat/wrapper)|`remote` 管理绑定和任务，`service` 管理进程内 SDK 与回调|AIDL、AAR|业务 → Binder → STN|
|[xlogSample](../../samples/android/xlogSample)|展示 Java 与原生日志入口|本地 Xlog 源码、CMake、`libmarsxlog.so`|MainActivity / JNI → 日志输出|
|[benchmark](../../samples/benchmark)|`BenchMarkTest.java` 与 `benchmark_afnetworking_mars.mm` 是宿主片段|旧 OkHttp、AFNetworking|手工实验 → 成功率和耗时|
|[iOS / XloggerSwiftDemo](../../samples/iOS/XloggerSwiftDemo)|Swift 日志接入|平台桥接与日志库|Swift 界面 → Xlog|
|[iOSDemo](../../samples/iOS/iOSDemo)|聊天、协议、任务与回调|ObjC++、Protobuf|控制器 → Bussiness → Mars|
|[iOSDemoXlog](../../samples/iOS/iOSDemoXlog)|Objective-C 日志接口演示|Xcode、Xlog|示例入口 → 日志文件|

## 4. 文件级依赖图与阅读清单

图只展开关键链，边包含跨进程、JNI 和协议关联，并非都能由 import 得出。逐文件直接引用及反向引用见 [core](catalog/core-files.md)、[Android](catalog/android-files.md)、[Server](catalog/Server-files.md) 和[其他分卷](catalog/index.md)。

```mermaid
flowchart TD
  A["SampleApplicaton.java"] --> B["MarsServiceProxy.java"]
  C["ChatActivity.java"] --> T["TextMessageTask.java"]
  C --> B
  D["ConversationActivity.java"] --> B
  B -->|Binder| I["MarsService.aidl"]
  I --> N["MarsServiceNative.java"]
  N --> M["Mars.java"]
  M --> H["Mars2ManagerBootstrap.java"]
  H -->|JNI| J["context_wrapper.cc / stn_manager_wrapper.cc"]
  N --> S["MarsServiceStub.java"]
  S --> L["StnLogic.java"]
  L -->|JNI| F["com_tencent_mars_stn_StnLogic_Java2C.cc"]
  F --> G["stn_logic.cc"]
  G --> K["stn_manager.cc"]
  K --> O["net_core.cc"]
  O --> U["shortlink_task_manager.cc"]
  O --> V["longlink_task_manager.cc"]
  U -->|HTTP 列表| X["GetConversationListCgi.java"]
  V -->|TCP 发信| Y["NetMsgHeaderHandler.java"]
  Y -->|HTTP| Z["SendMessageCgi.java"]
  Y -->|成功后| Q["TopicChats.java"]
  T -.消息契约.-> P["chat.proto"]
  Z -.消息契约.-> P
```

1. 从 [服务初始化](../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java#L99) 核对 `stub`、回调、`Mars.init`、客户端版本、`Mars.onCreate`、Debug IP、长短链地址、确保长连的先后顺序。地址设置在创建之后。
2. 对照 [发信任务](../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java) 与 [列表提交](../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L250)。发信注解只开长链；列表调用 `setHttpRequest`。通用调度器支持双通道不等于发信自动回落到 HTTP。
3. 在 [Stub](../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L71) 对照 Bundle 和 Task。先登记再启动；两个通道都关闭会抛出异常。返回 ID 也不能代替结束回调。
4. 从 [JNI 读字段](../../mars/stn/jni/com_tencent_mars_stn_StnLogic_Java2C.cc#L182) 进入 [默认 Context 查询](../../mars/stn/stn_logic.cc#L241)，再读 [管理器](../../mars/stn/stn_manager.cc)、[NetCore](../../mars/stn/src/net_core.cc)、[短链队列](../../mars/stn/src/shortlink_task_manager.cc) 与[短链工作逻辑](../../mars/stn/src/shortlink.cc)。区分任务入队、线程执行和网络回包。
5. 对照 [代理路由](../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java#L100)、[发信 CGI](../../samples/Server/server/src/main/java/com/tencent/mars/webserver/SendMessageCgi.java#L42) 与[推送循环](../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L110)。CGI 回送业务结果，代理检查成功后发起广播，推送循环跳过原连接。仅直接请求 CGI 不会覆盖代理推送路径。

## 5. 类级依赖与回调方向

```mermaid
classDiagram
  TextMessageTask --|> NanoMarsTaskWrapper
  ChatActivity ..> TextMessageTask : 构造
  ChatActivity ..> MarsServiceProxy : 提交
  MarsServiceProxy ..> MarsServiceNative : Binder
  MarsServiceNative --> MarsServiceStub : 创建
  MarsServiceStub --> StnLogic : startTask
  MarsServiceStub --> MarsTaskWrapper : taskID 索引
  StnLogic ..> StnManager : 经 JNI 和 Context
  StnManager --> NetCore : StartTask
  NetCore --> ShortLinkTaskManager
  NetCore --> LongLinkTaskManager
  Mars2StnManagerCallBack ..> MarsServiceStub : 旧接口回调
  NetMsgHeaderHandler ..> NetMsgHeader : 解包和编码
  NetMsgHeaderHandler ..> SendMessageCgi : HTTP
  NetMsgHeaderHandler ..> TopicChats : pushMessage
  ProxySession ..> CacheData : 会话查询
```

关键区别：`onTaskEnd` 用于结束本次任务，`onPush` 是独立入站事件。发送端由 `TextMessageTask.onPostDecode` 选择业务回调，结束时投递到主线程；接收端经过过滤器和 `MainService` 分发，再由业务消息处理与广播更新 `ChatDataCore`。旧 API 调用成功不代表 Mars 2 回调必然绑定；需同时核对 [Bootstrap](../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java)、[native bridge](../../mars/stn/jni/stn_manager_wrapper.cc) 和 [Java 适配器](../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/Mars2StnManagerCallBack.java)。

## 6. 逐字段对照表

### 任务、通道与回调

以 [StnLogic.Task](../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L78)、[原生 Task](../../mars/stn/stn.h#L99) 和 [JNI 赋值](../../mars/stn/jni/com_tencent_mars_stn_StnLogic_Java2C.cc#L215) 为准。此表是人工核对的跨层字段；其他成员见[逐类分卷](catalog/index.md)。

|字段名|含义|作用|上游 → 下游|
|---|---|---|---|
|`taskID → taskid`|本地任务号|关联提交、取消、编解码和完成|Task 构造 → Stub / STN|
|`TASK_ID_TO_WRAPPER`|任务到包装器的映射|按 ID 找到业务回调|Stub.send → req2Buf / buf2Resp / 取消与结束|
|`channelSelect → channel_select`|可选通道|短、长、两者之一；不是实际使用通道的证明|任务属性 → Stub → NetCore|
|`cmdID → cmdid`|业务命令|发送文本为 3，决定长链路由|TaskProperty → 编包 → 代理|
|`cgi → cgi`|请求路径|标识 HTTP 资源，区别于命令号|任务包装 → STN|
|`shortLinkHostList → shortlink_host_list`|短链地址候选|提供域名或 IP|host 选项 → JNI → 网络源|
|`retryCount → retry_count`|重试配置|Java 初值 -1，不直接解释成无限重试|Task → 通道任务管理器|
|`totalTimeout → total_timeout`|总超时，毫秒|提供任务时限参数，不是实测耗时|Task → STN 超时处理|
|`client_sequence_id`|客户端序列标记|带序号的请求编码回调可见|STN → ISequenceCallBack|
|`server_sequence_id`|服务端序列标记|带序号的响应解码回传|ISequenceCallBack → STN|
|`callback`|发信结束时执行的动作|解码后选择成功或失败，未选择时走错误分支|onPostDecode → onTaskEnd|
|`uiHandler`|主线程投递器|将选定动作交给 UI|onTaskEnd → 主线程|

### TCP 帧和业务协议

[NetMsgHeader](../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L65) 固定区按五个 32 位整数读取，共 20 字节；`bodyLen` 是解码局部变量，不是成员。对照 [Android 协议](../../samples/android/marsSampleChat/app/src/main/proto) 和 [服务端协议](../../samples/Server/server/src/main/proto)，标签号只在所属消息内有意义。

|字段名|含义|作用|上游 → 下游|
|---|---|---|---|
|`headLength`|头部字节数|确定固定头以外的长度|客户端封包 → 代理解码|
|`clientVersion`|来帧版本|记录客户端版本；编码使用 `CLIENTVERSION` 常量|封包端 → NetMsgHeader|
|`cmdId`|帧命令号|区分业务和心跳|长链 → CMD_PATH_MAP / 心跳逻辑|
|`seq`|帧序号|请求与回包关联；不预设与本地任务号相等|封包端 ↔ 代理|
|`bodyLen`|正文长度|界定本次读取|报文 → 解码器|
|`options`|可选头部字节|编码时追加扩展内容|组帧方 → 输出流|
|`body`|消息字节|承载协议内容|代理 ↔ CGI|
|`linkTimeout`|连接最近活动时间|按连接检查超时|channelRead → ContextTimeoutChecker|
|`topicJoiners`|话题到连接队列|选择广播对象，排除原连接|joinTopic / leftTopic → Pusher|
|`SendMessageRequest.access_token #1`|示例凭据|请求携带，不能据此认定生产鉴权|TextMessageTask → CGI|
|`from #2`|发送者|回填响应及推送身份|账号信息 → CGI → 接收端|
|`to #3`|目标标记|示例填全体，实际广播按话题取连接|发信任务 → 请求|
|`text #4`|正文|响应回显并用于推送|输入框 → CGI → Pusher|
|`topic #5`|话题键|限定接收集合|聊天页 → 代理 → TopicChats|
|`SendMessageResponse.err_code #1`|业务码|决定是否推送与客户端业务分支|CGI → Handler / TextMessageTask|
|`err_msg #2`|业务说明|随响应返回|CGI → 响应解码|
|`from #3`、`text #4`、`topic #5`|发送者、正文、话题|分别回填请求对应内容|CGI → 代理推送|
|`MessagePush.topic #1`|归属话题|选择消息会话|Pusher → 接收端|
|`content #2`|推送正文|承接发信 `text`|Pusher → 消息模型|
|`from #3`|发送者|标记消息来源|Pusher → 会话界面|

## 7. 分析路线与评审门槛

|阶段|操作与要回答的问题|可验收证据|
|---|---|---|
|1. 构建边界|对照 CMake、Gradle settings 和 AAR 输入；检查两种 ABI 是否来自同一次重建|产物清单与包内库一致|
|2. 初始化|沿服务启动核查 Context、manager 注册、桥接和地址设置|旧回调与带序号回调的设备测试分别通过|
|3. 两条请求|先拉列表，再双机发送唯一测试文本；分别留存任务结束与接收记录|列表成功、发送业务码成功、另一台收到同一内容|
|4. 故障分层|连接异常先查逐设备转发；停滞时同时记录任务号、队列、工作线程栈和服务端到达时间|区分未执行、网络等待和回调未返回，不能仅凭缺日志定因|
|5. 性能复验|同设备、负载、请求体和端点，记录完成数、失败数、停滞数、耗时分位和干预|两组无人工干预完成后才比较；不把已完成子集当全部|
|6. 交付范围|分别记录 Server 测试编译、macOS 运行和其他平台验证|区分构建通过、运行通过、未验证|

**评审仍待回答**：短链停滞时工作线程处于哪一阶段；服务端测试源码的缺失引用如何处理；若产品化，如何替换内存会话、示例账号与消息存储。以上均是后续工作，不是本次已完成的修复。
