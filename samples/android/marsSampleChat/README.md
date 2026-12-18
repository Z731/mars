说明：
该 demo 的界面借鉴于 weidi1989 的博客中 [Android 之高仿微信聊天的界面](http://blog.csdn.net/way_ping_li/article/details/8008435)。
对博主开放分享的精神表示感谢。

如若博主介意我们用于 demo 中，请联系我们，我们会删除。谢谢。

# marsSampleChat

`marsSampleChat` 是一个基于 Tencent Mars 的 Android 聊天示例工程，用于演示消息列表展示、基于 STN 的消息收发、应用内推送分发和连接统计功能。

## 功能概览

- 使用 Mars 进行长连接、短连接和任务消息传输。
- 展示服务器提供的聊天话题列表，并支持下拉刷新。
- 在聊天页面发送文本消息。
- 接收服务器主动推送，并按话题刷新聊天记录。
- 使用 Xlog 写入文件日志并输出控制台日志。
- 展示流量、任务、连接状态和 SDT 统计页面。

示例界面借鉴于 weidi1989 的 [Android 之高仿微信聊天的界面](http://blog.csdn.net/way_ping_li/article/details/8008435)，对博主的分享表示感谢。

## 工程模块

### 本地 Mars 依赖

应用和本地 wrapper 使用 `mars/libraries/mars_android_sdk/build/outputs/aar/mars_android_sdk-release.aar`，不再下载 `mars-core`。构建样例前需要先构建该 AAR；重新编译 Mars 后也要重新打包 AAR。AAR 应包含 `arm64-v8a`（API 21）和 `armeabi-v7a`（API 19）原生库，以保持本样例的最低 Android 版本。

SDK 的 `ICallBack` 保持原有接口；需要处理协议序列号的调用方可实现 `ISequenceCallBack`。未实现该扩展时，原有回调不接收客户端序列号，服务端序列号保持为 0。

本地 Mars SDK 在 `Mars.init()` 中初始化 Mars 2 的 App、STN 和 SDT managers，并将旧版 STN 回调桥接到 Mars 2 callback bridge。Native manager JNI 包装器和 SDK 中的 Java manager 声明需要一起构建；仅替换 native 库不能完成初始化。

本仓库的 ARMv7 OpenSSL 静态库不能直接用于 API 19 链接：需要用与头文件相同的 OpenSSL 1.1.1l 源码重新构建 API 19 版本，再通过 CMake 的 `SSL_LIB` 和 `CRYPT_LIB` 参数指定其静态库。构建本地 Mars 和另一个样例的具体命令见 [xlogSample 的本地构建说明](../xlogSample/README.md#本地-mars-构建)。

### app

`app` 是示例应用，包含 Activity、聊天业务、数据模型、Proto 协议和 UI 资源。

主要入口：

- [ConversationActivity.java](app/src/main/java/com/tencent/mars/sample/ConversationActivity.java)：话题列表页面。
- [ChatActivity.java](app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java)：聊天页面。
- [SampleApplicaton.java](app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java)：Application 初始化入口。
- [MarsServiceNative.java](wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java)：实际运行 Mars 的 Android Service。

### wrapper

`wrapper` 是应用和 Mars Native 服务之间的封装模块。

主要职责：

- 通过 AIDL 提供任务发送、取消、账号设置和前后台切换接口。
- 管理长短连接任务。
- 解码和分发服务端推送。
- 向客户端暴露统一的 `MarsServiceProxy` API。

## 启动和初始化

应用启动时，[SampleApplicaton.java](app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java) 完成以下初始化：

1. 加载 `c++_shared` 和 `marsxlog` Native 库。
2. 打开异步 Xlog，日志目录位于外部存储的 `/marssample/log`。
3. 设置 Mars 服务 Profile。
4. 将长连接服务器配置为 `marsopen.cn`。
5. 初始化随机匿名账号：
   - 随机 `uin`
   - 固定用户名 `anonymous`
6. 初始化 `MarsServiceProxy`。
7. 注册 Activity 事件连接。

进入聊天页面不再询问昵称：登录成功后，登录账号会自动写入当前运行时的账号信息，作为聊天发送者名称。

## Mars 服务配置

[MarsServiceNative.java](wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java) 在 Service 创建时：

1. 创建 `MarsServiceStub`。
2. 设置 App、STN 和 SDT 回调。
3. 调用 `Mars.init()` 初始化 Mars PlatformComm 和 Mars 2 managers。
4. 设置客户端产品 ID。
5. 调用 `Mars.onCreate(true)` 创建 STN network core。
6. 在 network core 创建后配置 Debug IP、长连接和短连接地址。
7. 确保长连接建立。

Debug 构建将 `marsopen.cn` 映射到设备的 `127.0.0.1`。真机调试前，对每台连接设备分别设置 `adb reverse tcp:8080 tcp:8080` 和 `adb reverse tcp:8081 tcp:8081`，使短连接和长连接到达本机服务。

Debug 配置位于 [DebugMarsServiceProfile.java](wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java)，主要参数包括：

| 参数 | 说明 |
| --- | --- |
| 长连接地址 | `marsopen.cn` |
| 长连接端口 | 工程配置的默认端口 |
| 短连接端口 | 工程配置的默认端口 |
| Product ID | Mars 示例客户端产品标识 |

## 接口与功能对应

服务端每个接口在 App 中都有对应功能：

| 接口 | CmdID | App 功能 | 入口 |
| --- | --- | --- | --- |
| `/mars/getconvlist` | 4 | 话题列表，支持 DEFAULT / ALL / NEAR_BY / FRIENDS / HOT 筛选，顶部显示筛选、话题数和耗时 | 话题页右上角菜单“话题筛选” |
| `/mars/sendmessage` | 3 | 聊天发送，消息下方显示“发送中 / 已送达 · 耗时 / 发送失败” | 聊天页 |
| `/mars/hello` | 1 | 问候：可选短连接或长连接，显示 retcode、errmsg 和耗时，保留最近 10 条记录 | 菜单“问候 Hello” |
| `/mars/hello2` | 8 | 大包传输：普通 / 64KB / 128KB 响应，可选短连接或长连接，次数 1 / 10 / 50 / 100，显示成功率、平均和最小/最大耗时 | 菜单“大包传输 Hello2” |
| 长连接状态与推送 | 10001 / 10003 | “连接与推送”页：网络与长连接状态、推送计数和最近一条推送、长连接往返测试（5 次） | 菜单“连接与推送” |
| `/mars/auth` | 2 | 登录页：未知用户首次登录即注册，之后必须同密码；可选短连接或长连接，显示令牌和耗时 | 菜单“登录 Auth” |
| `/mars/jointopic`、`/mars/lefttopic` | 5、7 | 话题订阅页：对当前长连接订阅或退订话题，需先登录；退订状态保存在本机，重连后自动恢复 | 菜单“话题订阅” |
| `/mars/history` | 无（仅短连接） | 聊天记录同步页：显示本机消息数、同步游标、存储权限和备份文件状态；可手动同步新消息、从头重新拉取（补缺口，不产生重复，但会找回已清空的记录）、立即备份、从备份恢复，并显示拉取条数、新增条数、页数和耗时 | 菜单“聊天记录同步” |

说明：

- 话题由服务端 `TopicCatalog` 统一维护，共 5 个：DEFAULT 返回前 3 个，ALL 返回全部 5 个，NEAR_BY 返回 2 个，FRIENDS 返回 3 个，HOT 返回 3 个；未知筛选值返回空列表。列表接口与长连接推送订阅共用这份目录，所以每个列出的话题都能收到推送。
- 服务端对没有话题的筛选返回空响应体，App 将其显示为“该筛选下暂无话题”，而不是失败。
- 大包页发送文本 `64KB` 或 `128KB` 时，服务端返回对应大小的随机数据（65536 / 131072 字节）。
- 新增代码位于 `app/src/main/java/com/tencent/mars/sample/api/`。
- 推送由服务端下发给“其他”长连接客户端，发送者自己收不到，验证需要两台设备。
- 登录令牌只保存在内存，服务端用户和令牌也只在内存里，服务端重启后都会丢失；令牌失效时订阅页会提示重新登录。**必须先登录才能使用**：App 启动后没有令牌会先进入登录页，登录成功才进入话题列表和其他功能，在登录页按返回会退出 App；服务端也校验令牌——`/mars/getconvlist` 和 `/mars/sendmessage` 没有有效令牌时返回 ERR_AUTH(-2)（话题列表为空，消息不会转发），App 收到后清除令牌并要求重新登录（例如服务端重启后）。问候、大包、连接页和 `/mars/hello*` 服务端接口不校验令牌，只受 App 登录门禁约束。
- 加入/离开话题属于“当前长连接”：服务端让每个新连接默认订阅全部话题，所以 App 在长连接重连后会重新对已退订的话题发送离开请求。
- 密码在服务端以 SHA-256 摘要保存（无盐），仅用于示例；不要把这套机制用于真实账号。
- 聊天记录保存在本机 SQLite（`chat.db`，`chat/ChatStore`）：发出和收到的消息都会保存，进入话题时加载该话题最近 500 条；送达状态和耗时也会保存。上次退出时仍是“发送中”的消息会显示为“发送失败”。话题页菜单“清空聊天记录”只删除当前话题。聊天记录是明文存储。

卸载 App 后记录不会丢，有两条恢复途径，登录后自动合并、按服务端消息 id 或“话题+发送者+时间+内容”去重：
- 手机本地备份：每次记录变化后约 1 秒，全部记录写入公共目录 `Documents/MarsChat/chat-backup.json`（JSON 明文，先写临时文件再改名）；重装后首次进入话题页时合并回本地库。需要存储权限（启动时申请）；没有权限就不备份、不恢复。Android 10 以上若系统不让重装后的 App 读取旧文件，这一路会失效，此时靠服务端同步。
- 服务端同步：服务端把每条消息保存到 `~/.mars-sample/history.log`（可用 `-Dmars.data.dir` 修改），并给每条消息一个递增 id；新接口 `/mars/history` 按 id 增量拉取，登录成功后自动同步全部话题，换手机或重装都能找回。服务端不区分谁能看哪个话题，登录用户能拉到所有话题的全部消息。

注意：服务端现在会保存聊天内容（之前是不保存），历史文件是明文；话题页的提示框已同步改写。

- UI 自动化测试：`ApiFeaturesUiTest`（UI Automator）、`ChatStoreTest`（本地存储）和 `ChatBackupTest`（备份文件）。运行全部测试：`adb shell am instrument -w -e package com.tencent.mars.sample -e notClass com.tencent.mars.sample.BenchMarkInstrumentedTest com.tencent.mars.sample.test/android.support.test.runner.AndroidJUnitRunner`。需先设置 `adb reverse` 8080/8081，且服务端可能因机器繁忙响应很慢，测试已按此放宽超时。
- 同时只有一个 App 在前台时测试才稳定；真机上其他应用抢占前台会打断自动化操作。

## 会话列表流程

[ConversationActivity.java](app/src/main/java/com/tencent/mars/sample/ConversationActivity.java) 是应用入口。

启动后会：

1. 检查外部存储写入权限。
2. 创建连接状态和推送监听。
3. 通过 `/mars/getconvlist` 拉取话题列表。
4. 将话题名称、标题和公告展示在 RecyclerView 中。
5. 支持下拉刷新和重新请求话题列表。

请求使用 [main.proto](app/src/main/proto/main.proto) 中的 `ConversationListRequest`，响应使用其中的 `ConversationListResponse`。

点击话题后，会把以下参数传给聊天页面：

- `conversation_id`：话题标识。
- `notice`：话题公告或标题。

## 消息发送流程

[ChatActivity.java](app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java) 管理输入框、消息列表和发送按钮。

点击发送时：

1. 校验消息不能为空。
2. 立即把消息加入本地聊天数据。
3. 创建 [TextMessageTask.java](app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java)。
4. 将访问令牌、发送者、接收者、文本和话题编码为 [chat.proto](app/src/main/proto/chat.proto) 的 `SendMessageRequest`。
5. 使用 `MarsServiceProxy.send()` 提交任务。

`TextMessageTask` 的 `@TaskProperty` 配置：

```java
host = "marsopen.cn"
path = "/mars/sendmessage"
cmdID = CMD_ID_SEND_MESSAGE
longChannelSupport = true
shortChannelSupport = false
```

该任务只支持通过长连接发送。

## 消息接收流程

服务端推送链路如下：

```text
Mars 长连接
  -> MarsServiceNative
  -> MarsServiceProxy 推送过滤器
  -> MainService.pushMessages 阻塞队列
  -> MessageHandler 或 StatisticHandler
  -> 发送 Android 广播
  -> ChatDataCore BroadcastReceiver
  -> 按 topic 保存消息
  -> ChatActivity Observer 刷新列表
```

[MainService.java](app/src/main/java/com/tencent/mars/sample/core/MainService.java) 中维护一个接收线程和消息队列：

1. `process()` 接收推送并放入队列。
2. 接收线程依次尝试各业务处理器。
3. 首个能够处理该 CMD ID 的处理器返回成功后停止分发。

[MessageHandler.java](app/src/main/java/com/tencent/mars/sample/core/MessageHandler.java) 处理 CMD ID `PUSHCMD`，使用 [messagepush.proto](app/src/main/proto/messagepush.proto) 中的 `MessagePush` 解码推送内容。

解码后会发送 `com.tencent.mars.RecvMessagePush` 广播，携带：

- `msgfrom`：发送者。
- `msgcontent`：消息内容。
- `msgtopic`：目标话题。

[ChatDataCore.java](app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java) 使用 `ConcurrentHashMap<String, List<ChatMsgEntity>>` 按话题保存消息，并通过 `Observable` 通知聊天界面刷新。

## Proxy 和任务封装

[MarsServiceProxy.java](wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java) 是应用侧代理。

主要机制：

- 单例启动后台 Worker 线程。
- 使用阻塞队列暂存待发送任务。
- 没有绑定 Mars Service 时先启动并绑定服务。
- 绑定完成后将任务及属性传给远程 Service。
- 保存任务 ID，以支持取消任务。
- 注册推送过滤器，按 CMD ID 分发推送。

[NanoMarsTaskWrapper.java](wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java) 提供 Protocol Buffer Lite 的编码和解码：

- `req2buf()`：调用 `onPreEncode()` 后将请求编码为字节数组。
- `buf2resp()`：将响应字节数组合并到生成的 Builder。
- `onPreEncode()`：在发送前修改或补充请求。
- `onPostDecode()`：在解析响应后处理业务结果。
- `onTaskEnd()`：处理网络错误、超时、取消和最终状态。

## 会话和消息的数据模型

[Conversation.java](app/src/main/java/com/tencent/mars/sample/Conversation.java) 表示话题条目：

- `topic`：话题标识。
- `name`：话题名称。
- `notice`：话题公告或说明。

[ChatMsgEntity.java](app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java) 表示单条聊天记录：

- `name`：发送者名称（登录账号）。
- `date`：本地格式化时间。
- `message`：消息文本。
- `msgType`：区分自己发送的消息和接收到的消息。

聊天记录只保存在内存中，不会持久化到数据库或文件。

## 协议定义

工程使用 Protocol Buffer Lite：

| Proto 文件 | 主要内容 |
| --- | --- |
| [main.proto](app/src/main/proto/main.proto) | CMD ID、话题列表请求和响应 |
| [chat.proto](app/src/main/proto/chat.proto) | 聊天消息发送请求和响应 |
| [messagepush.proto](app/src/main/proto/messagepush.proto) | 长连接主动推送 |

主要 CMD ID：

- `CMD_ID_SEND_MESSAGE = 3`
- `CMD_ID_CONVERSATION_LIST = 4`
- `CMD_ID_JOINTOPIC = 5`
- `CMD_ID_LEFTTOPIC = 7`

## 日志与统计

示例使用 Mars Xlog：

- Debug 构建开启控制台日志和 `VERBOSE` 文件日志。
- Release 构建关闭控制台日志并使用 `INFO` 文件日志。
- 异步写入外部存储的 `/marssample/log`。

应用还注册了 CGI 历史、连接状态、流量、推送消息和 SDT 结果监听，用于统计页面展示。

## 限制和注意事项

- 消息只保存在进程内存中，重启后丢失。
- 示例服务器只向当前保持长连接的客户端推送消息。
- Mars Sample 未运行时无法接收推送。
- 推送采用服务器处理顺序，不以消息自身时间排序。
- 示例中使用固定访问令牌 `test_token`，不包含完整认证体系。
- `MarsServiceProxy.accountInfo` 通过匿名随机账号初始化，登录成功后只更新运行时账号对象的用户名。

