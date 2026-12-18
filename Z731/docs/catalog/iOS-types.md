# iOS · 类型和成员对照

[分卷索引](index.md) · [文件依赖](iOS-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 4686 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/AppDelegate.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/AppDelegate.swift)

iOS 接入 / Swift 日志。上游：—。下游：—。

### [`AppDelegate`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/AppDelegate.swift#L23) · class_declaration

iOS 接入 / Swift 日志 · `AppDelegate`；基类 / 接口：`UIResponder UIApplicationDelegate`；代表操作：`application`、`applicationWillResignActive`、`applicationDidEnterBackground`、`applicationWillEnterForeground`、`applicationDidBecomeActive`、`applicationWillTerminate`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`window`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/AppDelegate.swift#L26)|`var window: UIWindow?`|`AppDelegate` 的成员，承载 `var window: UIWindow?`|4686|

## 4687 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.h) †

iOS 接入 / Swift 日志 / Appender2SwiftBridge。上游：`4688`。下游：`Foundation/Foundation.h`、`LogUtil.h`、`stdio.h`。

### [`JinkeyMarsBridge`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.h#L34) · class_interface

iOS 接入 / Swift 日志 / Appender2SwiftBridge · `JinkeyMarsBridge`；代表操作：`initXlogger`、`deinitXlogger`、`log`。

## 4688 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.mm`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.mm)

iOS 接入 / Swift 日志 / Appender2SwiftBridge。上游：—。下游：`3518`、`3578`、`4687`、`sys/xattr.h`。

### [`JinkeyMarsBridge`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.mm#L23) · class_implementation

iOS 接入 / Swift 日志 / Appender2SwiftBridge · `JinkeyMarsBridge`；代表操作：`initXlogger`、`deinitXlogger`、`log`。

## 4694 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.h)

iOS 接入 / Swift 日志 / 辅助组件。上游：`4695`、`4696`。下游：`Foundation/Foundation.h`、`mars/xlog/xloggerbase.h`。

### [`LogHelper`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.h#L25) · class_interface

iOS 接入 / Swift 日志 / 辅助组件 · `LogHelper`；代表操作：`logWithLevel`、`shouldLog`。

## 4695 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.mm`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.mm)

iOS 接入 / Swift 日志 / 辅助组件。上游：—。下游：`3578`、`4694`。

### [`LogHelper`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.mm#L27) · class_implementation

iOS 接入 / Swift 日志 / 辅助组件 · `LogHelper`；代表操作：`logWithLevel`、`shouldLog`。

## 4696 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.h)

iOS 接入 / Swift 日志 / 辅助组件。上游：`4697`。下游：`Foundation/Foundation.h`、`4694`。

### [`LogUtil`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.h#L25) · class_interface

iOS 接入 / Swift 日志 / 辅助组件 · `LogUtil`；代表操作：—。

## 4697 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.m`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.m)

iOS 接入 / Swift 日志 / 辅助组件。上游：—。下游：`4696`。

### [`LogUtil`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.m#L23) · class_implementation

iOS 接入 / Swift 日志 / 辅助组件 · `LogUtil`；代表操作：—。

## 4699 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.h)

iOS 接入 / Swift 日志 / 辅助组件。上游：`4698`。下游：`2732`、`stdint.h`、`string`。

### [`LogCrypt`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.h#L30) · class_specifier

iOS 接入 / Swift 日志 / 辅助组件 · `LogCrypt`；代表操作：`LogCrypt`、`~LogCrypt`、`GetHeaderLen`、`GetTailerLen`、`SetHeaderInfo`、`SetTailerInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seq_`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.h#L60)|`uint16_t`|`LogCrypt` 的成员，承载 `uint16_t`|4699|

## 4701 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/ViewController.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/ViewController.swift)

iOS 接入 / Swift 日志。上游：—。下游：—。

### [`ViewController`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/ViewController.swift#L20) · class_declaration

iOS 接入 / Swift 日志 · `ViewController`；基类 / 接口：`UIViewController`；代表操作：`viewDidLoad`、`didReceiveMemoryWarning`。

## 4704 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests/XloggerSwiftDemoTests.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests/XloggerSwiftDemoTests.swift)

iOS 接入 / Swift 日志 / XloggerSwiftDemoTests。上游：—。下游：—。

### [`XloggerSwiftDemoTests`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests/XloggerSwiftDemoTests.swift#L20) · class_declaration

iOS 接入 / Swift 日志 / XloggerSwiftDemoTests · `XloggerSwiftDemoTests`；基类 / 接口：`XCTestCase`；代表操作：`setUp`、`tearDown`、`testExample`、`testPerformanceExample`。

## 4706 · [`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests/XloggerSwiftDemoUITests.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests/XloggerSwiftDemoUITests.swift)

iOS 接入 / Swift 日志 / XloggerSwiftDemoUITests。上游：—。下游：—。

### [`XloggerSwiftDemoUITests`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests/XloggerSwiftDemoUITests.swift#L19) · class_declaration

iOS 接入 / Swift 日志 / XloggerSwiftDemoUITests · `XloggerSwiftDemoUITests`；基类 / 接口：`XCTestCase`；代表操作：`setUp`、`tearDown`、`testExample`。

## 4707 · [`samples/iOS/iOSDemo/Bussiness/CGITask.h`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h)

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：`4708`、`4711`。下游：`Foundation/Foundation.h`。

### [`CGITask`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h#L29) · class_interface

iOS 接入 / iOS 聊天 / 业务代理与任务 · `CGITask`；代表操作：`init`、`initAll`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`taskid`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h#L35)|`@property(nonatomic) uint32_t taskid;`|任务编号|4707|
|[`channel_select`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h#L36)|`@property(nonatomic) ChannelType channel_select;`|通道选择|4707|
|[`cmdid`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h#L37)|`@property(nonatomic) uint32_t cmdid;`|命令号|4707|
|[`cgi`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h#L38)|`@property(nonatomic, copy) NSString *cgi;`|请求路径|4707|
|[`host`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h#L39)|`@property(nonatomic, copy) NSString *host;`|目标主机|4707|

## 4708 · [`samples/iOS/iOSDemo/Bussiness/CGITask.mm`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.mm)

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：—。下游：`4707`。

### [`CGITask`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.mm#L23) · class_implementation

iOS 接入 / iOS 聊天 / 业务代理与任务 · `CGITask`；代表操作：`init`、`initAll`、`dealloc`。

## 4709 · [`samples/iOS/iOSDemo/Bussiness/NetworkDelegate.h`](../../../samples/iOS/iOSDemo/Bussiness/NetworkDelegate.h)

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：`4710`、`4711`。下游：`PushNotifyDelegate.h`、`4714`。

### [`匿名@25`](../../../samples/iOS/iOSDemo/Bussiness/NetworkDelegate.h#L25) · class_declaration

iOS 接入 / iOS 聊天 / 业务代理与任务 · `匿名@25`；代表操作：—。

### [`NetworkDelegate`](../../../samples/iOS/iOSDemo/Bussiness/NetworkDelegate.h#L27) · protocol_declaration

iOS 接入 / iOS 聊天 / 业务代理与任务 · `NetworkDelegate`；代表操作：`addPushObserver`、`addObserver`、`addCGITasks`、`isAuthed`、`OnNewDns`、`OnPushWithCmd`。

## 4710 · [`samples/iOS/iOSDemo/Bussiness/NetworkService.h`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.h)

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：`4711`。下游：`Foundation/Foundation.h`、`PushNotifyDelegate.h`、`4709`、`4712`。

### [`匿名@30`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.h#L30) · class_declaration

iOS 接入 / iOS 聊天 / 业务代理与任务 · `匿名@30`；代表操作：—。

### [`匿名@31`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.h#L31) · class_declaration

iOS 接入 / iOS 聊天 / 业务代理与任务 · `匿名@31`；代表操作：—。

### [`NetworkService`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.h#L33) · class_interface

iOS 接入 / iOS 聊天 / 业务代理与任务 · `NetworkService`；代表操作：`sharedInstance`、`setCallBack`、`createMars`、`setClientVersion`、`setShortLinkDebugIP`、`setShortLinkPort`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`delegate`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.h#L35)|`@property(nonatomic, strong) id<NetworkDelegate> delegate;`|`NetworkService` 的成员，承载 `@property(nonatomic, strong) id<NetworkDelegate> delegate;`|4710|

## 4711 · [`samples/iOS/iOSDemo/Bussiness/NetworkService.mm`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.mm) †

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：—。下游：`SystemConfiguration/SCNetworkReachability.h`、`app_callback.h`、`0017`、`0030`、`3518`、`3578`、`mars/xlog/xloggerbase.h`、`4707`、`4709`、`4710`、`stn_callback.h`、`stnproto_logic.h`。

### [`NetworkService`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.mm#L41) · class_interface

iOS 接入 / iOS 聊天 / 业务代理与任务 · `NetworkService`；代表操作：—。

### [`NetworkService`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.mm#L45) · class_implementation

iOS 接入 / iOS 聊天 / 业务代理与任务 · `NetworkService`；代表操作：`sharedInstance`、`dealloc`、`setCallBack`、`createMars`、`setClientVersion`、`setShortLinkDebugIP`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sharedSingleton`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.mm#L47)|`NetworkService`|`NetworkService` 的成员，承载 `NetworkService`|4711|

## 4712 · [`samples/iOS/iOSDemo/Bussiness/NetworkStatus.h`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.h)

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：`4710`、`4713`。下游：`Foundation/Foundation.h`。

### [`NetworkStatusDelegate`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.h#L23) · protocol_declaration

iOS 接入 / iOS 聊天 / 业务代理与任务 · `NetworkStatusDelegate`；代表操作：`ReachabilityChange`。

### [`NetworkStatus`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.h#L29) · class_interface

iOS 接入 / iOS 聊天 / 业务代理与任务 · `NetworkStatus`；代表操作：`sharedInstance`、`Start`、`Stop`、`ChangeReach`。

## 4713 · [`samples/iOS/iOSDemo/Bussiness/NetworkStatus.m`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.m)

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：—。下游：`Foundation/Foundation.h`、`SystemConfiguration/CaptiveNetwork.h`、`SystemConfiguration/SCNetworkReachability.h`、`netinet/in.h`、`4712`。

### [`NetworkStatus`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.m#L39) · class_implementation

iOS 接入 / iOS 聊天 / 业务代理与任务 · `NetworkStatus`；代表操作：`sharedInstance`、`Start`、`Stop`、`ChangeReach`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sharedSingleton`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.m#L41)|`NetworkStatus`|`NetworkStatus` 的成员，承载 `NetworkStatus`|4713|

## 4714 · [`samples/iOS/iOSDemo/Bussiness/UINotifyDelegate.h`](../../../samples/iOS/iOSDemo/Bussiness/UINotifyDelegate.h)

iOS 接入 / iOS 聊天 / 业务代理与任务。上游：`4709`。下游：—。

### [`UINotifyDelegate`](../../../samples/iOS/iOSDemo/Bussiness/UINotifyDelegate.h#L24) · protocol_declaration

iOS 接入 / iOS 聊天 / 业务代理与任务 · `UINotifyDelegate`；代表操作：`requestSendData`、`onPostDecode`、`onTaskEnd`。

## 4716 · [`samples/iOS/iOSDemo/Component/LogHelper.h`](../../../samples/iOS/iOSDemo/Component/LogHelper.h)

iOS 接入 / iOS 聊天 / 辅助组件。上游：`4717`、`4718`。下游：`Foundation/Foundation.h`、`mars/xlog/xloggerbase.h`。

### [`LogHelper`](../../../samples/iOS/iOSDemo/Component/LogHelper.h#L25) · class_interface

iOS 接入 / iOS 聊天 / 辅助组件 · `LogHelper`；代表操作：`logWithLevel`、`shouldLog`。

## 4717 · [`samples/iOS/iOSDemo/Component/LogHelper.mm`](../../../samples/iOS/iOSDemo/Component/LogHelper.mm)

iOS 接入 / iOS 聊天 / 辅助组件。上游：—。下游：`3578`、`4716`。

### [`LogHelper`](../../../samples/iOS/iOSDemo/Component/LogHelper.mm#L27) · class_implementation

iOS 接入 / iOS 聊天 / 辅助组件 · `LogHelper`；代表操作：`logWithLevel`、`shouldLog`。

## 4718 · [`samples/iOS/iOSDemo/Component/LogUtil.h`](../../../samples/iOS/iOSDemo/Component/LogUtil.h)

iOS 接入 / iOS 聊天 / 辅助组件。上游：`4719`。下游：`Foundation/Foundation.h`、`4716`。

### [`LogUtil`](../../../samples/iOS/iOSDemo/Component/LogUtil.h#L25) · class_interface

iOS 接入 / iOS 聊天 / 辅助组件 · `LogUtil`；代表操作：—。

## 4719 · [`samples/iOS/iOSDemo/Component/LogUtil.m`](../../../samples/iOS/iOSDemo/Component/LogUtil.m)

iOS 接入 / iOS 聊天 / 辅助组件。上游：—。下游：`4718`。

### [`LogUtil`](../../../samples/iOS/iOSDemo/Component/LogUtil.m#L23) · class_implementation

iOS 接入 / iOS 聊天 / 辅助组件 · `LogUtil`；代表操作：—。

## 4721 · [`samples/iOS/iOSDemo/Proto/Chat.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型。上游：`4722`。下游：`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`。

### [`ChatRoot`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L59) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `ChatRoot`；代表操作：—。

### [`SendMessageRequest`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L72) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`accessToken`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L74)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *accessToken;`|`SendMessageRequest` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *accessToken;`|4721|
|[`hasAccessToken`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L76)|`@property(nonatomic, readwrite) BOOL hasAccessToken;`|`SendMessageRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasAccessToken;`|4721|
|[`from`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L78)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *from;`|来源|4721|
|[`hasFrom`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L80)|`@property(nonatomic, readwrite) BOOL hasFrom;`|`SendMessageRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasFrom;`|4721|
|[`to`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L82)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *to;`|目标|4721|
|[`hasTo`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L84)|`@property(nonatomic, readwrite) BOOL hasTo;`|`SendMessageRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasTo;`|4721|
|[`text`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L86)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *text;`|消息文本|4721|
|[`hasText`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L88)|`@property(nonatomic, readwrite) BOOL hasText;`|`SendMessageRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasText;`|4721|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L90)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *topic;`|话题标识|4721|
|[`hasTopic`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L92)|`@property(nonatomic, readwrite) BOOL hasTopic;`|`SendMessageRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasTopic;`|4721|

### [`SendMessageResponse`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L106) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`errCode`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L108)|`@property(nonatomic, readwrite) int32_t errCode;`|`SendMessageResponse` 的成员，承载 `@property(nonatomic, readwrite) int32_t errCode;`|4721|
|[`hasErrCode`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L110)|`@property(nonatomic, readwrite) BOOL hasErrCode;`|`SendMessageResponse` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasErrCode;`|4721|
|[`errMsg`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L111)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *errMsg;`|`SendMessageResponse` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *errMsg;`|4721|
|[`hasErrMsg`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L113)|`@property(nonatomic, readwrite) BOOL hasErrMsg;`|`SendMessageResponse` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasErrMsg;`|4721|
|[`from`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L115)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *from;`|来源|4721|
|[`hasFrom`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L117)|`@property(nonatomic, readwrite) BOOL hasFrom;`|`SendMessageResponse` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasFrom;`|4721|
|[`text`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L119)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *text;`|消息文本|4721|
|[`hasText`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L121)|`@property(nonatomic, readwrite) BOOL hasText;`|`SendMessageResponse` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasText;`|4721|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L123)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *topic;`|话题标识|4721|
|[`hasTopic`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h#L125)|`@property(nonatomic, readwrite) BOOL hasTopic;`|`SendMessageResponse` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasTopic;`|4721|

## 4722 · [`samples/iOS/iOSDemo/Proto/Chat.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4721`。

### [`ChatRoot`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L24) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `ChatRoot`；代表操作：—。

### [`SendMessageRequest`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L47) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageRequest`；代表操作：`descriptor`。

### [`SendMessageRequest.SendMessageRequest__storage_`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L55) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageRequest.SendMessageRequest__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L56)|`uint32_t`|`SendMessageRequest.SendMessageRequest__storage_` 的成员，承载 `uint32_t`|4722|
|[`accessToken`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L57)|`NSString*`|`SendMessageRequest.SendMessageRequest__storage_` 的成员，承载 `NSString*`|4722|
|[`from`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L58)|`NSString*`|来源|4722|
|[`to`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L59)|`NSString*`|目标|4722|
|[`text`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L60)|`NSString*`|消息文本|4722|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L61)|`NSString*`|话题标识|4722|

### [`SendMessageResponse`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L134) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageResponse`；代表操作：`descriptor`。

### [`SendMessageResponse.SendMessageResponse__storage_`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L142) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageResponse.SendMessageResponse__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L143)|`uint32_t`|`SendMessageResponse.SendMessageResponse__storage_` 的成员，承载 `uint32_t`|4722|
|[`errCode`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L144)|`int32_t`|`SendMessageResponse.SendMessageResponse__storage_` 的成员，承载 `int32_t`|4722|
|[`errMsg`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L145)|`NSString*`|`SendMessageResponse.SendMessageResponse__storage_` 的成员，承载 `NSString*`|4722|
|[`from`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L146)|`NSString*`|来源|4722|
|[`text`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L147)|`NSString*`|消息文本|4722|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m#L148)|`NSString*`|话题标识|4722|

## 4723 · [`samples/iOS/iOSDemo/Proto/Main.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型。上游：`4724`。下游：`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`。

### [`MainRoot`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L85) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `MainRoot`；代表操作：—。

### [`HelloRequest`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L95) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `HelloRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L97)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *user;`|`HelloRequest` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *user;`|4723|
|[`hasUser`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L99)|`@property(nonatomic, readwrite) BOOL hasUser;`|`HelloRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasUser;`|4723|
|[`text`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L101)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *text;`|消息文本|4723|
|[`hasText`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L103)|`@property(nonatomic, readwrite) BOOL hasText;`|`HelloRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasText;`|4723|

### [`HelloResponse`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L114) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `HelloResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L116)|`@property(nonatomic, readwrite) int32_t retcode;`|返回码|4723|
|[`hasRetcode`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L118)|`@property(nonatomic, readwrite) BOOL hasRetcode;`|`HelloResponse` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasRetcode;`|4723|
|[`errmsg`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L119)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *errmsg;`|错误描述|4723|
|[`hasErrmsg`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L121)|`@property(nonatomic, readwrite) BOOL hasErrmsg;`|`HelloResponse` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasErrmsg;`|4723|

### [`Conversation`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L133) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `Conversation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L135)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *topic;`|话题标识|4723|
|[`hasTopic`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L137)|`@property(nonatomic, readwrite) BOOL hasTopic;`|`Conversation` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasTopic;`|4723|
|[`notice`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L139)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *notice;`|公告|4723|
|[`hasNotice`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L141)|`@property(nonatomic, readwrite) BOOL hasNotice;`|`Conversation` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasNotice;`|4723|
|[`name`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L143)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4723|
|[`hasName`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L145)|`@property(nonatomic, readwrite) BOOL hasName;`|`Conversation` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasName;`|4723|

### [`ConversationListRequest`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L156) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`accessToken`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L158)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *accessToken;`|`ConversationListRequest` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *accessToken;`|4723|
|[`hasAccessToken`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L160)|`@property(nonatomic, readwrite) BOOL hasAccessToken;`|`ConversationListRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasAccessToken;`|4723|
|[`type`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L162)|`@property(nonatomic, readwrite) int32_t type;`|类型|4723|
|[`hasType`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L164)|`@property(nonatomic, readwrite) BOOL hasType;`|`ConversationListRequest` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasType;`|4723|

### [`ConversationListResponse`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L173) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`listArray`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L175)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<Conversation*> *listArr`|`ConversationListResponse` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<Conversation*> *listArr`|4723|
|[`listArray_Count`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h#L177)|`@property(nonatomic, readonly) NSUInteger listArray_Count;`|`ConversationListResponse` 的成员，承载 `@property(nonatomic, readonly) NSUInteger listArray_Count;`|4723|

## 4724 · [`samples/iOS/iOSDemo/Proto/Main.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4723`。

### [`MainRoot`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L24) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `MainRoot`；代表操作：—。

### [`HelloRequest`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L95) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `HelloRequest`；代表操作：`descriptor`。

### [`HelloRequest.HelloRequest__storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L100) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `HelloRequest.HelloRequest__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L101)|`uint32_t`|`HelloRequest.HelloRequest__storage_` 的成员，承载 `uint32_t`|4724|
|[`user`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L102)|`NSString*`|`HelloRequest.HelloRequest__storage_` 的成员，承载 `NSString*`|4724|
|[`text`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L103)|`NSString*`|消息文本|4724|

### [`HelloResponse`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L149) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `HelloResponse`；代表操作：`descriptor`。

### [`HelloResponse.HelloResponse__storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L154) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `HelloResponse.HelloResponse__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L155)|`uint32_t`|`HelloResponse.HelloResponse__storage_` 的成员，承载 `uint32_t`|4724|
|[`retcode`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L156)|`int32_t`|返回码|4724|
|[`errmsg`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L157)|`NSString*`|错误描述|4724|

### [`Conversation`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L203) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `Conversation`；代表操作：`descriptor`。

### [`Conversation.Conversation__storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L209) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `Conversation.Conversation__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L210)|`uint32_t`|`Conversation.Conversation__storage_` 的成员，承载 `uint32_t`|4724|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L211)|`NSString*`|话题标识|4724|
|[`notice`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L212)|`NSString*`|公告|4724|
|[`name`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L213)|`NSString*`|名称|4724|

### [`ConversationListRequest`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L268) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListRequest`；代表操作：`descriptor`。

### [`ConversationListRequest.ConversationListRequest__storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L273) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListRequest.ConversationListRequest__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L274)|`uint32_t`|`ConversationListRequest.ConversationListRequest__storage_` 的成员，承载 `uint32_t`|4724|
|[`type`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L275)|`int32_t`|类型|4724|
|[`accessToken`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L276)|`NSString*`|`ConversationListRequest.ConversationListRequest__storage_` 的成员，承载 `NSString*`|4724|

### [`ConversationListResponse`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L362) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListResponse`；代表操作：`descriptor`。

### [`ConversationListResponse.ConversationListResponse__storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L366) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListResponse.ConversationListResponse__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L367)|`uint32_t`|`ConversationListResponse.ConversationListResponse__storage_` 的成员，承载 `uint32_t`|4724|
|[`listArray`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m#L368)|`NSMutableArray*`|`ConversationListResponse.ConversationListResponse__storage_` 的成员，承载 `NSMutableArray*`|4724|

## 4725 · [`samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型。上游：`4726`。下游：`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`。

### [`MessagepushRoot`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `MessagepushRoot`；代表操作：—。

### [`MessagePush`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L55) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `MessagePush`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L57)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *topic;`|话题标识|4725|
|[`hasTopic`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L59)|`@property(nonatomic, readwrite) BOOL hasTopic;`|`MessagePush` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasTopic;`|4725|
|[`content`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L61)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *content;`|内容|4725|
|[`hasContent`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L63)|`@property(nonatomic, readwrite) BOOL hasContent;`|`MessagePush` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasContent;`|4725|
|[`from`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L65)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *from;`|来源|4725|
|[`hasFrom`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h#L67)|`@property(nonatomic, readwrite) BOOL hasFrom;`|`MessagePush` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasFrom;`|4725|

## 4726 · [`samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4725`。

### [`MessagepushRoot`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m#L24) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `MessagepushRoot`；代表操作：—。

### [`MessagePush`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m#L47) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `MessagePush`；代表操作：`descriptor`。

### [`MessagePush.MessagePush__storage_`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m#L53) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `MessagePush.MessagePush__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m#L54)|`uint32_t`|`MessagePush.MessagePush__storage_` 的成员，承载 `uint32_t`|4726|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m#L55)|`NSString*`|话题标识|4726|
|[`content`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m#L56)|`NSString*`|内容|4726|
|[`from`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m#L57)|`NSString*`|来源|4726|

## 4727 · [`samples/iOS/iOSDemo/Proto/Person.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型。上游：`4728`。下游：`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`。

### [`PersonRoot`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L68) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `PersonRoot`；代表操作：—。

### [`Person`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L80) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `Person`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L82)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4727|
|[`userId`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L84)|`@property(nonatomic, readwrite) int32_t userId;`|`Person` 的成员，承载 `@property(nonatomic, readwrite) int32_t userId;`|4727|
|[`email`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L86)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *email;`|`Person` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *email;`|4727|
|[`phoneArray`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L88)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<Person_PhoneNumber*> *p`|`Person` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<Person_PhoneNumber*> *p`|4727|
|[`phoneArray_Count`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L90)|`@property(nonatomic, readonly) NSUInteger phoneArray_Count;`|`Person` 的成员，承载 `@property(nonatomic, readonly) NSUInteger phoneArray_Count;`|4727|

### [`Person_PhoneNumber`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L101) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 · `Person_PhoneNumber`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`number`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L103)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *number;`|`Person_PhoneNumber` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *number;`|4727|
|[`type`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h#L105)|`@property(nonatomic, readwrite) Person_PhoneType type;`|类型|4727|

## 4728 · [`samples/iOS/iOSDemo/Proto/Person.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4727`。

### [`PersonRoot`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L24) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `PersonRoot`；代表操作：—。

### [`Person`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L47) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `Person`；代表操作：`descriptor`。

### [`Person.Person__storage_`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L54) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `Person.Person__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L55)|`uint32_t`|`Person.Person__storage_` 的成员，承载 `uint32_t`|4728|
|[`userId`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L56)|`int32_t`|`Person.Person__storage_` 的成员，承载 `int32_t`|4728|
|[`name`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L57)|`NSString*`|名称|4728|
|[`email`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L58)|`NSString*`|`Person.Person__storage_` 的成员，承载 `NSString*`|4728|
|[`phoneArray`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L59)|`NSMutableArray*`|`Person.Person__storage_` 的成员，承载 `NSMutableArray*`|4728|

### [`Person_PhoneNumber`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L164) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 · `Person_PhoneNumber`；代表操作：`descriptor`。

### [`Person_PhoneNumber.Person_PhoneNumber__storage_`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L169) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 · `Person_PhoneNumber.Person_PhoneNumber__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L170)|`uint32_t`|`Person_PhoneNumber.Person_PhoneNumber__storage_` 的成员，承载 `uint32_t`|4728|
|[`type`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L171)|`Person_PhoneType`|类型|4728|
|[`number`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m#L172)|`NSString*`|`Person_PhoneNumber.Person_PhoneNumber__storage_` 的成员，承载 `NSString*`|4728|

## 4729 · [`samples/iOS/iOSDemo/Proto/Person.proto`](../../../samples/iOS/iOSDemo/Proto/Person.proto)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：—。

### [`Person`](../../../samples/iOS/iOSDemo/Proto/Person.proto#L3) · message

iOS 接入 / iOS 聊天 / 消息模型 · `Person`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/Person.proto#L4)|`string#1`|名称|4729|
|[`userID`](../../../samples/iOS/iOSDemo/Proto/Person.proto#L5)|`int32#2`|`Person` 的消息项，承载 `int32`|4729|
|[`email`](../../../samples/iOS/iOSDemo/Proto/Person.proto#L6)|`string#3`|`Person` 的消息项，承载 `string`|4729|

### [`PhoneNumber`](../../../samples/iOS/iOSDemo/Proto/Person.proto#L14) · message

iOS 接入 / iOS 聊天 / 消息模型 · `PhoneNumber`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`number`](../../../samples/iOS/iOSDemo/Proto/Person.proto#L15)|`string#1`|`PhoneNumber` 的消息项，承载 `string`|4729|
|[`type`](../../../samples/iOS/iOSDemo/Proto/Person.proto#L16)|`PhoneType#2`|类型|4729|

## 4730 · [`samples/iOS/iOSDemo/Proto/chat.proto`](../../../samples/iOS/iOSDemo/Proto/chat.proto)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：—。

### [`SendMessageRequest`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L4) · message

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L5)|`required string#1`|访问凭据字段|4730|
|[`from`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L6)|`required string#2`|来源|4730|
|[`to`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L7)|`required string#3`|目标|4730|
|[`text`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L8)|`required string#4`|消息文本|4730|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L9)|`required string#5`|话题标识|4730|

### [`SendMessageResponse`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L13) · message

iOS 接入 / iOS 聊天 / 消息模型 · `SendMessageResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_code`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L20)|`required int32#1`|业务结果码|4730|
|[`err_msg`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L21)|`required string#2`|业务提示|4730|
|[`from`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L22)|`required string#3`|来源|4730|
|[`text`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L23)|`required string#4`|消息文本|4730|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/chat.proto#L24)|`required string#5`|话题标识|4730|

## 4731 · [`samples/iOS/iOSDemo/Proto/main.proto`](../../../samples/iOS/iOSDemo/Proto/main.proto)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：—。

### [`HelloRequest`](../../../samples/iOS/iOSDemo/Proto/main.proto#L15) · message

iOS 接入 / iOS 聊天 / 消息模型 · `HelloRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/iOS/iOSDemo/Proto/main.proto#L16)|`required string#1`|`HelloRequest` 的消息项，承载 `required string`|4731|
|[`text`](../../../samples/iOS/iOSDemo/Proto/main.proto#L17)|`required string#2`|消息文本|4731|
|[`dump_content`](../../../samples/iOS/iOSDemo/Proto/main.proto#L18)|`optional bytes#3`|附加字节载荷|4731|

### [`HelloResponse`](../../../samples/iOS/iOSDemo/Proto/main.proto#L22) · message

iOS 接入 / iOS 聊天 / 消息模型 · `HelloResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/iOS/iOSDemo/Proto/main.proto#L23)|`required int32#1`|返回码|4731|
|[`errmsg`](../../../samples/iOS/iOSDemo/Proto/main.proto#L24)|`optional string#2`|错误描述|4731|
|[`dump_content`](../../../samples/iOS/iOSDemo/Proto/main.proto#L25)|`optional bytes#3`|附加字节载荷|4731|

### [`Conversation`](../../../samples/iOS/iOSDemo/Proto/main.proto#L28) · message

iOS 接入 / iOS 聊天 / 消息模型 · `Conversation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/main.proto#L29)|`required string#1`|话题标识|4731|
|[`notice`](../../../samples/iOS/iOSDemo/Proto/main.proto#L30)|`required string#2`|公告|4731|
|[`name`](../../../samples/iOS/iOSDemo/Proto/main.proto#L31)|`required string#3`|名称|4731|

### [`ConversationListRequest`](../../../samples/iOS/iOSDemo/Proto/main.proto#L34) · message

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/iOS/iOSDemo/Proto/main.proto#L43)|`required string#1`|访问凭据字段|4731|
|[`type`](../../../samples/iOS/iOSDemo/Proto/main.proto#L44)|`required int32#2`|类型|4731|

### [`ConversationListResponse`](../../../samples/iOS/iOSDemo/Proto/main.proto#L47) · message

iOS 接入 / iOS 聊天 / 消息模型 · `ConversationListResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list`](../../../samples/iOS/iOSDemo/Proto/main.proto#L48)|`repeated Conversation#1`|集合|4731|

## 4732 · [`samples/iOS/iOSDemo/Proto/messagepush.proto`](../../../samples/iOS/iOSDemo/Proto/messagepush.proto)

iOS 接入 / iOS 聊天 / 消息模型。上游：—。下游：—。

### [`MessagePush`](../../../samples/iOS/iOSDemo/Proto/messagepush.proto#L4) · message

iOS 接入 / iOS 聊天 / 消息模型 · `MessagePush`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/iOS/iOSDemo/Proto/messagepush.proto#L5)|`required string#1`|话题标识|4732|
|[`content`](../../../samples/iOS/iOSDemo/Proto/messagepush.proto#L6)|`required string#2`|内容|4732|
|[`from`](../../../samples/iOS/iOSDemo/Proto/messagepush.proto#L7)|`required string#3`|来源|4732|

## 4733 · [`samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4734`、`4766`、`4781`、`4792`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`GPBAnyRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAnyRoot`；代表操作：—。

### [`GPBAny`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h#L125) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAny`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`typeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h#L150)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *typeURL;`|`GPBAny` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *typeURL;`|4733|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h#L153)|`@property(nonatomic, readwrite, copy, null_resettable) NSData *value;`|`GPBAny` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSData *value;`|4733|

## 4734 · [`samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/Any.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4733`、`4767`。

### [`GPBAnyRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAnyRoot`；代表操作：—。

### [`GPBAny`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m#L52) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAny`；代表操作：`descriptor`。

### [`GPBAny.GPBAny__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m#L57) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAny.GPBAny__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m#L58)|`uint32_t`|`GPBAny.GPBAny__storage_` 的成员，承载 `uint32_t`|4734|
|[`typeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m#L59)|`NSString*`|`GPBAny.GPBAny__storage_` 的成员，承载 `NSString*`|4734|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m#L60)|`NSData*`|`GPBAny.GPBAny__storage_` 的成员，承载 `NSData*`|4734|

## 4735 · [`samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4736`、`4766`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`匿名@31`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L31) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@31`；代表操作：—。

### [`匿名@32`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L32) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@32`；代表操作：—。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

### [`GPBApiRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L50) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBApiRoot`；代表操作：—。

### [`GPBApi`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L68) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBApi`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L74)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4735|
|[`methodsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L77)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBMethod*> *methodsArr`|`GPBApi` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBMethod*> *methodsArr`|4735|
|[`methodsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L79)|`@property(nonatomic, readonly) NSUInteger methodsArray_Count;`|`GPBApi` 的成员，承载 `@property(nonatomic, readonly) NSUInteger methodsArray_Count;`|4735|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L82)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|`GPBApi` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|4735|
|[`optionsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L84)|`@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|`GPBApi` 的成员，承载 `@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|4735|
|[`version`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L108)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *version;`|`GPBApi` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *version;`|4735|
|[`sourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L114)|`@property(nonatomic, readwrite, strong, null_resettable) GPBSourceContext *sourceContext;`|`GPBApi` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) GPBSourceContext *sourceContext;`|4735|
|[`hasSourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L116)|`@property(nonatomic, readwrite) BOOL hasSourceContext;`|`GPBApi` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasSourceContext;`|4735|
|[`mixinsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L119)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBMixin*> *mixinsArray`|`GPBApi` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBMixin*> *mixinsArray`|4735|
|[`mixinsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L121)|`@property(nonatomic, readonly) NSUInteger mixinsArray_Count;`|`GPBApi` 的成员，承载 `@property(nonatomic, readonly) NSUInteger mixinsArray_Count;`|4735|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L124)|`@property(nonatomic, readwrite) enum GPBSyntax syntax;`|`GPBApi` 的成员，承载 `@property(nonatomic, readwrite) enum GPBSyntax syntax;`|4735|

### [`GPBMethod`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L155) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMethod`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L158)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4735|
|[`requestTypeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L161)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *requestTypeURL;`|`GPBMethod` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *requestTypeURL;`|4735|
|[`requestStreaming`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L164)|`@property(nonatomic, readwrite) BOOL requestStreaming;`|`GPBMethod` 的成员，承载 `@property(nonatomic, readwrite) BOOL requestStreaming;`|4735|
|[`responseTypeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L167)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *responseTypeURL;`|`GPBMethod` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *responseTypeURL;`|4735|
|[`responseStreaming`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L170)|`@property(nonatomic, readwrite) BOOL responseStreaming;`|`GPBMethod` 的成员，承载 `@property(nonatomic, readwrite) BOOL responseStreaming;`|4735|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L173)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|`GPBMethod` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|4735|
|[`optionsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L175)|`@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|`GPBMethod` 的成员，承载 `@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|4735|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L178)|`@property(nonatomic, readwrite) enum GPBSyntax syntax;`|`GPBMethod` 的成员，承载 `@property(nonatomic, readwrite) enum GPBSyntax syntax;`|4735|

### [`GPBMixin`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L280) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMixin`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L283)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4735|
|[`root`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h#L289)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *root;`|`GPBMixin` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *root;`|4735|

## 4736 · [`samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/Api.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/SourceContext.pbobjc.h`、`Protobuf/Type.pbobjc.h`、`4735`、`4767`、`4785`、`4791`。

### [`GPBApiRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L32) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBApiRoot`；代表操作：—。

### [`GPBApi`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L56) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBApi`；代表操作：`descriptor`。

### [`GPBApi.GPBApi__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L66) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBApi.GPBApi__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L67)|`uint32_t`|`GPBApi.GPBApi__storage_` 的成员，承载 `uint32_t`|4736|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L68)|`GPBSyntax`|`GPBApi.GPBApi__storage_` 的成员，承载 `GPBSyntax`|4736|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L69)|`NSString*`|名称|4736|
|[`methodsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L70)|`NSMutableArray*`|`GPBApi.GPBApi__storage_` 的成员，承载 `NSMutableArray*`|4736|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L71)|`NSMutableArray*`|`GPBApi.GPBApi__storage_` 的成员，承载 `NSMutableArray*`|4736|
|[`version`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L72)|`NSString*`|`GPBApi.GPBApi__storage_` 的成员，承载 `NSString*`|4736|
|[`sourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L73)|`GPBSourceContext*`|`GPBApi.GPBApi__storage_` 的成员，承载 `GPBSourceContext*`|4736|
|[`mixinsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L74)|`NSMutableArray*`|`GPBApi.GPBApi__storage_` 的成员，承载 `NSMutableArray*`|4736|

### [`GPBMethod`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L177) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMethod`；代表操作：`descriptor`。

### [`GPBMethod.GPBMethod__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L187) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMethod.GPBMethod__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L188)|`uint32_t`|`GPBMethod.GPBMethod__storage_` 的成员，承载 `uint32_t`|4736|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L189)|`GPBSyntax`|`GPBMethod.GPBMethod__storage_` 的成员，承载 `GPBSyntax`|4736|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L190)|`NSString*`|名称|4736|
|[`requestTypeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L191)|`NSString*`|`GPBMethod.GPBMethod__storage_` 的成员，承载 `NSString*`|4736|
|[`responseTypeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L192)|`NSString*`|`GPBMethod.GPBMethod__storage_` 的成员，承载 `NSString*`|4736|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L193)|`NSMutableArray*`|`GPBMethod.GPBMethod__storage_` 的成员，承载 `NSMutableArray*`|4736|

### [`GPBMixin`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L301) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMixin`；代表操作：`descriptor`。

### [`GPBMixin.GPBMixin__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L306) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMixin.GPBMixin__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L307)|`uint32_t`|`GPBMixin.GPBMixin__storage_` 的成员，承载 `uint32_t`|4736|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L308)|`NSString*`|名称|4736|
|[`root`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m#L309)|`NSString*`|`GPBMixin.GPBMixin__storage_` 的成员，承载 `NSString*`|4736|

## 4737 · [`samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4738`、`4766`、`4781`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`GPBDurationRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDurationRoot`；代表操作：—。

### [`GPBDuration`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h#L102) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDuration`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seconds`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h#L108)|`@property(nonatomic, readwrite) int64_t seconds;`|`GPBDuration` 的成员，承载 `@property(nonatomic, readwrite) int64_t seconds;`|4737|
|[`nanos`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h#L118)|`@property(nonatomic, readwrite) int32_t nanos;`|`GPBDuration` 的成员，承载 `@property(nonatomic, readwrite) int32_t nanos;`|4737|

## 4738 · [`samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/Duration.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4737`、`4767`。

### [`GPBDurationRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDurationRoot`；代表操作：—。

### [`GPBDuration`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m#L52) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDuration`；代表操作：`descriptor`。

### [`GPBDuration.GPBDuration__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m#L57) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDuration.GPBDuration__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m#L58)|`uint32_t`|`GPBDuration.GPBDuration__storage_` 的成员，承载 `uint32_t`|4738|
|[`nanos`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m#L59)|`int32_t`|`GPBDuration.GPBDuration__storage_` 的成员，承载 `int32_t`|4738|
|[`seconds`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m#L60)|`int64_t`|`GPBDuration.GPBDuration__storage_` 的成员，承载 `int64_t`|4738|

## 4739 · [`samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4740`、`4766`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`GPBEmptyRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEmptyRoot`；代表操作：—。

### [`GPBEmpty`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.h#L60) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEmpty`；代表操作：—。

## 4740 · [`samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/Empty.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4739`、`4767`。

### [`GPBEmptyRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEmptyRoot`；代表操作：—。

### [`GPBEmpty`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m#L52) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEmpty`；代表操作：`descriptor`。

### [`GPBEmpty.GPBEmpty__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m#L55) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEmpty.GPBEmpty__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m#L56)|`uint32_t`|`GPBEmpty.GPBEmpty__storage_` 的成员，承载 `uint32_t`|4740|

## 4741 · [`samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4742`、`4766`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`GPBFieldMaskRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldMaskRoot`；代表操作：—。

### [`GPBFieldMask`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h#L256) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldMask`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pathsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h#L259)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<NSString*> *pathsArray;`|`GPBFieldMask` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<NSString*> *pathsArray;`|4741|
|[`pathsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h#L261)|`@property(nonatomic, readonly) NSUInteger pathsArray_Count;`|`GPBFieldMask` 的成员，承载 `@property(nonatomic, readonly) NSUInteger pathsArray_Count;`|4741|

## 4742 · [`samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/FieldMask.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4741`、`4767`。

### [`GPBFieldMaskRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldMaskRoot`；代表操作：—。

### [`GPBFieldMask`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m#L52) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldMask`；代表操作：`descriptor`。

### [`GPBFieldMask.GPBFieldMask__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m#L56) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldMask.GPBFieldMask__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m#L57)|`uint32_t`|`GPBFieldMask.GPBFieldMask__storage_` 的成员，承载 `uint32_t`|4742|
|[`pathsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m#L58)|`NSMutableArray*`|`GPBFieldMask.GPBFieldMask__storage_` 的成员，承载 `NSMutableArray*`|4742|

## 4743 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4745`、`4751`、`4766`、`4773`、`4778`。下游：`Foundation/Foundation.h`、`4771`。

### [`GPBInt32Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L48) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValues`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L51)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|

### [`GPBUInt32Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L220) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValues`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L223)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|

### [`GPBInt64Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L392) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValues`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L395)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|

### [`GPBUInt64Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L564) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValues`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L567)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|

### [`GPBFloatArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L736) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFloatArray`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValues`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L739)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|

### [`GPBDoubleArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L908) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDoubleArray`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValues`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L911)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|

### [`GPBBoolArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L1080) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolArray`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValues`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L1083)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|

### [`GPBEnumArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L1252) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumArray`；代表操作：`array`、`arrayWithValidationFunction`、`arrayWithValueArray`、`initWithValidationFunction`、`initWithValueArray`、`valueAtIndex`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L1255)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4743|
|[`validationFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h#L1257)|`@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|`GPBEnumArray` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|4743|

## 4744 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`4745`、`4765`。

### [`GPBInt32Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L301) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValueArray`。

### [`GPBUInt32Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L549) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValueArray`。

### [`GPBInt64Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L797) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValueArray`。

### [`GPBUInt64Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L1045) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Array`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValueArray`。

### [`GPBFloatArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L1293) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFloatArray`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValueArray`。

### [`GPBDoubleArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L1541) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDoubleArray`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValueArray`。

### [`GPBBoolArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L1789) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolArray`；代表操作：`array`、`arrayWithValue`、`arrayWithValueArray`、`arrayWithCapacity`、`init`、`initWithValueArray`。

### [`GPBEnumArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L2036) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumArray`；代表操作：`array`、`arrayWithValidationFunction`、`arrayWithValueArray`、`init`、`initWithValueArray`、`initWithValidationFunction`。

### [`GPBAutocreatedArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m#L2453) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAutocreatedArray`；代表操作：`dealloc`、`count`、`objectAtIndex`、`insertObject`、`removeObject`、`removeObjectAtIndex`。

## 4745 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4744`、`4764`、`4779`。下游：`4743`。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

### [`GPBInt32Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L60) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Array`；代表操作：—。

### [`GPBUInt32Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L68) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Array`；代表操作：—。

### [`GPBInt64Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L76) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Array`；代表操作：—。

### [`GPBUInt64Array`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L84) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Array`；代表操作：—。

### [`GPBFloatArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L92) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFloatArray`；代表操作：—。

### [`GPBDoubleArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L100) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDoubleArray`；代表操作：—。

### [`GPBBoolArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L108) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolArray`；代表操作：—。

### [`GPBEnumArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L116) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumArray`；代表操作：—。

### [`GPBAutocreatedArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h#L126) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAutocreatedArray`；代表操作：—。

## 4747 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4749`、`4766`。下游：`Foundation/Foundation.h`。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

### [`匿名@34`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.h#L34) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@34`；代表操作：—。

## 4748 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`4749`、`4758`、`4765`、`4776`、`4780`、`4783`。

### [`GPBCodedInputStream`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.m#L321) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBCodedInputStream`；代表操作：`streamWithData`、`initWithData`、`dealloc`、`readTag`、`checkLastTagWas`、`skipField`。

## 4749 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4748`、`4757`、`4760`、`4764`、`4775`。下游：`libkern/OSAtomic.h`、`4747`。

### [`匿名@39`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L39) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@39`；代表操作：—。

### [`匿名@40`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L40) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@40`；代表操作：—。

### [`GPBCodedInputStreamState`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L42) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBCodedInputStreamState`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bytes`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L43)|`uint8_t*`|`GPBCodedInputStreamState` 的成员，承载 `uint8_t*`|4749|
|[`bufferSize`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L44)|`size_t`|`GPBCodedInputStreamState` 的成员，承载 `size_t`|4749|
|[`bufferPos`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L45)|`size_t`|`GPBCodedInputStreamState` 的成员，承载 `size_t`|4749|
|[`currentLimit`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L51)|`size_t`|`GPBCodedInputStreamState` 的成员，承载 `size_t`|4749|
|[`lastTag`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L52)|`int32_t`|`GPBCodedInputStreamState` 的成员，承载 `int32_t`|4749|
|[`recursionDepth`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L53)|`NSUInteger`|`GPBCodedInputStreamState` 的成员，承载 `NSUInteger`|4749|

### [`GPBCodedInputStream`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h#L56) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBCodedInputStream`；代表操作：`readGroup`、`readUnknownGroup`、`readMapEntry`。

## 4750 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4752`、`4766`、`4775`。下游：`Foundation/Foundation.h`、`4771`、`4783`。

### [`匿名@36`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L36) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@36`；代表操作：—。

### [`匿名@37`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L37) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@37`；代表操作：—。

### [`匿名@38`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L38) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@38`；代表操作：—。

### [`匿名@39`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L39) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@39`；代表操作：—。

### [`匿名@40`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L40) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@40`；代表操作：—。

### [`匿名@41`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L41) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@41`；代表操作：—。

### [`匿名@42`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L42) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@42`；代表操作：—。

### [`匿名@43`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L43) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@43`；代表操作：—。

### [`匿名@44`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L44) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@44`；代表操作：—。

### [`匿名@45`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h#L45) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@45`；代表操作：—。

## 4751 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`mach/vm_param.h`、`4743`、`4752`、`4776`、`4780`。

### [`GPBOutputBufferState`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L42) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBOutputBufferState`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bytes`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L43)|`uint8_t*`|`GPBOutputBufferState` 的成员，承载 `uint8_t*`|4751|
|[`size`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L44)|`size_t`|大小|4751|
|[`position`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L45)|`size_t`|`GPBOutputBufferState` 的成员，承载 `size_t`|4751|
|[`output`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L46)|`NSOutputStream*`|`GPBOutputBufferState` 的成员，承载 `NSOutputStream*`|4751|

### [`GPBCodedOutputStream`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L49) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBCodedOutputStream`；代表操作：`GPBRefreshBuffer`、`GPBWriteRawByte`、`GPBWriteRawVarint32`、`GPBWriteRawVarint64`、`GPBWriteInt32NoTag`、`GPBWriteUInt32`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LITTLE_ENDIAN_32_SIZE`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L54)|`int32_t`|`GPBCodedOutputStream` 的成员，承载 `int32_t`|4751|
|[`LITTLE_ENDIAN_64_SIZE`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m#L55)|`int32_t`|`GPBCodedOutputStream` 的成员，承载 `int32_t`|4751|

## 4753 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4755`、`4759`、`4762`、`4766`、`4769`。下游：`Foundation/Foundation.h`、`4771`。

### [`匿名@35`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L35) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L36) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@36`；代表操作：—。

### [`匿名@37`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L37) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@37`；代表操作：—。

### [`匿名@38`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L38) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@38`；代表操作：—。

### [`GPBDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L65) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDescriptor`；代表操作：`fieldWithNumber`、`fieldWithName`、`oneofWithName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L68)|`@property(nonatomic, readonly, copy) NSString *name;`|名称|4753|
|[`fields`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L70)|`@property(nonatomic, readonly, strong, nullable) NSArray<GPBFieldDescriptor*> *fields;`|`GPBDescriptor` 的成员，承载 `@property(nonatomic, readonly, strong, nullable) NSArray<GPBFieldDescriptor*> *fields;`|4753|
|[`oneofs`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L72)|`@property(nonatomic, readonly, strong, nullable) NSArray<GPBOneofDescriptor*> *oneofs;`|`GPBDescriptor` 的成员，承载 `@property(nonatomic, readonly, strong, nullable) NSArray<GPBOneofDescriptor*> *oneofs;`|4753|
|[`extensionRanges`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L74)|`@property(nonatomic, readonly, nullable) const GPBExtensionRange *extensionRanges;`|`GPBDescriptor` 的成员，承载 `@property(nonatomic, readonly, nullable) const GPBExtensionRange *extensionRanges;`|4753|
|[`extensionRangesCount`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L76)|`@property(nonatomic, readonly) uint32_t extensionRangesCount;`|`GPBDescriptor` 的成员，承载 `@property(nonatomic, readonly) uint32_t extensionRangesCount;`|4753|
|[`file`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L78)|`@property(nonatomic, readonly, assign) GPBFileDescriptor *file;`|`GPBDescriptor` 的成员，承载 `@property(nonatomic, readonly, assign) GPBFileDescriptor *file;`|4753|
|[`wireFormat`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L81)|`@property(nonatomic, readonly, getter`|`GPBDescriptor` 的成员，承载 `@property(nonatomic, readonly, getter`|4753|
|[`messageClass`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L83)|`@property(nonatomic, readonly) Class messageClass;`|`GPBDescriptor` 的成员，承载 `@property(nonatomic, readonly) Class messageClass;`|4753|
|[`containingType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L85)|`@property(readonly, nullable) GPBDescriptor *containingType;`|`GPBDescriptor` 的成员，承载 `@property(readonly, nullable) GPBDescriptor *containingType;`|4753|
|[`fullName`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L90)|`@property(readonly, nullable) NSString *fullName;`|`GPBDescriptor` 的成员，承载 `@property(readonly, nullable) NSString *fullName;`|4753|

### [`GPBFileDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L124) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFileDescriptor`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`package`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L127)|`@property(nonatomic, readonly, copy) NSString *package;`|`GPBFileDescriptor` 的成员，承载 `@property(nonatomic, readonly, copy) NSString *package;`|4753|
|[`objcPrefix`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L129)|`@property(nonatomic, readonly, copy, nullable) NSString *objcPrefix;`|`GPBFileDescriptor` 的成员，承载 `@property(nonatomic, readonly, copy, nullable) NSString *objcPrefix;`|4753|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L131)|`@property(nonatomic, readonly) GPBFileSyntax syntax;`|`GPBFileDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBFileSyntax syntax;`|4753|

### [`GPBOneofDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L138) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBOneofDescriptor`；代表操作：`fieldWithNumber`、`fieldWithName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L140)|`@property(nonatomic, readonly) NSString *name;`|名称|4753|
|[`fields`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L142)|`@property(nonatomic, readonly) NSArray<GPBFieldDescriptor*> *fields;`|`GPBOneofDescriptor` 的成员，承载 `@property(nonatomic, readonly) NSArray<GPBFieldDescriptor*> *fields;`|4753|

### [`GPBFieldDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L167) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldDescriptor`；代表操作：`isValidEnumValue`、`textFormatName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L170)|`@property(nonatomic, readonly, copy) NSString *name;`|名称|4753|
|[`number`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L172)|`@property(nonatomic, readonly) uint32_t number;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly) uint32_t number;`|4753|
|[`dataType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L174)|`@property(nonatomic, readonly) GPBDataType dataType;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBDataType dataType;`|4753|
|[`hasDefaultValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L176)|`@property(nonatomic, readonly) BOOL hasDefaultValue;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly) BOOL hasDefaultValue;`|4753|
|[`defaultValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L178)|`@property(nonatomic, readonly) GPBGenericValue defaultValue;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBGenericValue defaultValue;`|4753|
|[`required`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L180)|`@property(nonatomic, readonly, getter`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly, getter`|4753|
|[`optional`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L182)|`@property(nonatomic, readonly, getter`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly, getter`|4753|
|[`fieldType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L184)|`@property(nonatomic, readonly) GPBFieldType fieldType;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBFieldType fieldType;`|4753|
|[`mapKeyDataType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L186)|`@property(nonatomic, readonly) GPBDataType mapKeyDataType;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBDataType mapKeyDataType;`|4753|
|[`packable`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L188)|`@property(nonatomic, readonly, getter`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly, getter`|4753|
|[`containingOneof`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L191)|`@property(nonatomic, readonly, assign, nullable) GPBOneofDescriptor *containingOneof;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly, assign, nullable) GPBOneofDescriptor *containingOneof;`|4753|
|[`msgClass`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L194)|`@property(nonatomic, readonly, assign, nullable) Class msgClass;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly, assign, nullable) Class msgClass;`|4753|
|[`enumDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L197)|`@property(nonatomic, readonly, strong, nullable) GPBEnumDescriptor *enumDescriptor;`|`GPBFieldDescriptor` 的成员，承载 `@property(nonatomic, readonly, strong, nullable) GPBEnumDescriptor *enumDescriptor;`|4753|

### [`GPBEnumDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L216) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumDescriptor`；代表操作：`enumNameForValue`、`getValue`、`textFormatNameForValue`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L219)|`@property(nonatomic, readonly, copy) NSString *name;`|名称|4753|
|[`enumVerifier`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L221)|`@property(nonatomic, readonly) GPBEnumValidationFunc enumVerifier;`|`GPBEnumDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc enumVerifier;`|4753|

### [`GPBExtensionDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L266) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBExtensionDescriptor`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fieldNumber`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L268)|`@property(nonatomic, readonly) uint32_t fieldNumber;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly) uint32_t fieldNumber;`|4753|
|[`containingMessageClass`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L270)|`@property(nonatomic, readonly) Class containingMessageClass;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly) Class containingMessageClass;`|4753|
|[`dataType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L272)|`@property(nonatomic, readonly) GPBDataType dataType;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBDataType dataType;`|4753|
|[`repeated`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L274)|`@property(nonatomic, readonly, getter`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly, getter`|4753|
|[`packable`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L276)|`@property(nonatomic, readonly, getter`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly, getter`|4753|
|[`msgClass`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L278)|`@property(nonatomic, readonly, assign) Class msgClass;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly, assign) Class msgClass;`|4753|
|[`singletonName`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L280)|`@property(nonatomic, readonly) NSString *singletonName;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly) NSString *singletonName;`|4753|
|[`enumDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L282)|`@property(nonatomic, readonly, strong, nullable) GPBEnumDescriptor *enumDescriptor;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly, strong, nullable) GPBEnumDescriptor *enumDescriptor;`|4753|
|[`defaultValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h#L284)|`@property(nonatomic, readonly, nullable) id defaultValue;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly, nullable) id defaultValue;`|4753|

## 4754 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`objc/runtime.h`、`4755`、`4765`、`4780`、`4783`。

### [`GPBDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L100) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDescriptor`；代表操作：`allocDescriptorForClass`、`initWithClass`、`dealloc`、`setupOneofs`、`setupExtraTextInfo`、`setupExtensionRanges`。

### [`GPBFileDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L350) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFileDescriptor`；代表操作：`initWithPackage`、`dealloc`。

### [`GPBOneofDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L390) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBOneofDescriptor`；代表操作：`initWithName`、`dealloc`、`name`、`fieldWithNumber`、`fieldWithName`。

### [`GPBFieldDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L460) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldDescriptor`；代表操作：`init`、`initWithFieldDescription`、`dealloc`、`dataType`、`hasDefaultValue`、`number`。

### [`GPBFieldDescriptor.匿名@469`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L469) · union_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldDescriptor.匿名@469`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`enumDescriptor_`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L470)|`GPBEnumDescriptor*`|`GPBFieldDescriptor.匿名@469` 的成员，承载 `GPBEnumDescriptor*`|4754|
|[`enumVerifier_`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L471)|`GPBEnumValidationFunc`|`GPBFieldDescriptor.匿名@469` 的成员，承载 `GPBEnumValidationFunc`|4754|

### [`GPBEnumDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L745) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumDescriptor`；代表操作：`allocDescriptorForName`、`initWithName`、`dealloc`、`calcValueNameOffsets`、`enumNameForValue`、`getValue`。

### [`GPBExtensionDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m#L934) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBExtensionDescriptor`；代表操作：`initWithExtensionDescription`、`dealloc`、`copyWithZone`、`singletonName`、`singletonNameC`、`fieldNumber`。

## 4755 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4754`、`4757`、`4760`、`4764`、`4767`、`4779`、`4780`。下游：`4753`、`4783`。

### [`GPBMessageFieldDescription`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L79) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessageFieldDescription`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L81)|`char*`|名称|4755|
|[`dataTypeSpecific`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L88)|`union { const char *className; // Name for message class. // For enums only: If EnumDescriptors`|`GPBMessageFieldDescription` 的成员，承载 `union { const char *className; // Name for message class. // For enums only: If EnumDescriptors`|4755|
|[`number`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L90)|`uint32_t`|`GPBMessageFieldDescription` 的成员，承载 `uint32_t`|4755|
|[`hasIndex`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L95)|`int32_t`|`GPBMessageFieldDescription` 的成员，承载 `int32_t`|4755|
|[`offset`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L97)|`uint32_t`|`GPBMessageFieldDescription` 的成员，承载 `uint32_t`|4755|
|[`flags`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L99)|`GPBFieldFlags`|`GPBMessageFieldDescription` 的成员，承载 `GPBFieldFlags`|4755|
|[`dataType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L101)|`GPBDataType`|`GPBMessageFieldDescription` 的成员，承载 `GPBDataType`|4755|

### [`GPBMessageFieldDescription.匿名@82`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L82) · union_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessageFieldDescription.匿名@82`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`className`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L83)|`char*`|`GPBMessageFieldDescription.匿名@82` 的成员，承载 `char*`|4755|
|[`enumDescFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L86)|`GPBEnumDescriptorFunc`|`GPBMessageFieldDescription.匿名@82` 的成员，承载 `GPBEnumDescriptorFunc`|4755|
|[`enumVerifier`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L87)|`GPBEnumValidationFunc`|`GPBMessageFieldDescription.匿名@82` 的成员，承载 `GPBEnumValidationFunc`|4755|

### [`GPBMessageFieldDescriptionWithDefault`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L106) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessageFieldDescriptionWithDefault`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L108)|`GPBGenericValue`|`GPBMessageFieldDescriptionWithDefault` 的成员，承载 `GPBGenericValue`|4755|
|[`core`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L110)|`GPBMessageFieldDescription`|`GPBMessageFieldDescriptionWithDefault` 的成员，承载 `GPBMessageFieldDescription`|4755|

### [`GPBExtensionDescription`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L123) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBExtensionDescription`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L124)|`GPBGenericValue`|`GPBExtensionDescription` 的成员，承载 `GPBGenericValue`|4755|
|[`singletonName`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L125)|`char*`|`GPBExtensionDescription` 的成员，承载 `char*`|4755|
|[`extendedClass`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L126)|`char*`|`GPBExtensionDescription` 的成员，承载 `char*`|4755|
|[`messageOrGroupClassName`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L127)|`char*`|`GPBExtensionDescription` 的成员，承载 `char*`|4755|
|[`enumDescriptorFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L128)|`GPBEnumDescriptorFunc`|`GPBExtensionDescription` 的成员，承载 `GPBEnumDescriptorFunc`|4755|
|[`fieldNumber`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L129)|`int32_t`|`GPBExtensionDescription` 的成员，承载 `int32_t`|4755|
|[`dataType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L130)|`GPBDataType`|`GPBExtensionDescription` 的成员，承载 `GPBDataType`|4755|
|[`options`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L131)|`GPBExtensionOptions`|可选配置|4755|

### [`GPBDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L140) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDescriptor`；代表操作：`allocDescriptorForClass`、`initWithClass`、`setupOneofs`、`setupExtraTextInfo`、`setupExtensionRanges`、`setupContainingMessageClassName`。

### [`GPBFileDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L176) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFileDescriptor`；代表操作：`initWithPackage`。

### [`GPBOneofDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L184) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBOneofDescriptor`；代表操作：`initWithName`。

### [`GPBFieldDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L194) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFieldDescriptor`；代表操作：`initWithFieldDescription`。

### [`GPBEnumDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L212) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumDescriptor`；代表操作：`allocDescriptorForName`、`initWithName`。

### [`GPBExtensionDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L236) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBExtensionDescriptor`；代表操作：`initWithExtensionDescription`、`compareByFieldNumber`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wireType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L240)|`@property(nonatomic, readonly) GPBWireFormat wireType;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBWireFormat wireType;`|4755|
|[`alternateWireType`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h#L246)|`@property(nonatomic, readonly) GPBWireFormat alternateWireType;`|`GPBExtensionDescriptor` 的成员，承载 `@property(nonatomic, readonly) GPBWireFormat alternateWireType;`|4755|

## 4756 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4758`、`4766`。下游：`Foundation/Foundation.h`、`4771`。

### [`GPBUInt32UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L57) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L60)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt32Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L201) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L204)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt32UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L345) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L348)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt32Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L489) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L492)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt32BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L633) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithBools`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L636)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt32FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L777) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithFloats`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L780)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt32DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L921) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithDoubles`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L924)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt32EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1065) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`initWithValidationFunction`、`initWithDictionary`、`getEnum`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1068)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|
|[`validationFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1070)|`@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|`GPBUInt32EnumDictionary` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|4756|

### [`GPBUInt32ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1291) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithObjects`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1294)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1434) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1437)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1578) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1581)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1722) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1725)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1866) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L1869)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2010) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithBools`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2013)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2154) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithFloats`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2157)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2298) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithDoubles`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2301)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt32EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2442) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`initWithValidationFunction`、`initWithDictionary`、`getEnum`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2445)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|
|[`validationFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2447)|`@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|`GPBInt32EnumDictionary` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|4756|

### [`GPBInt32ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2668) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithObjects`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2671)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2811) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2814)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2955) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L2958)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3099) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3102)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3243) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3246)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3387) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithBools`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3390)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3531) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithFloats`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3534)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3675) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithDoubles`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3678)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBUInt64EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3819) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`initWithValidationFunction`、`initWithDictionary`、`getEnum`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3822)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|
|[`validationFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L3824)|`@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|`GPBUInt64EnumDictionary` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|4756|

### [`GPBUInt64ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4045) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithObjects`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4048)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4188) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4191)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4332) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4335)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4476) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4479)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4620) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4623)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4764) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithBools`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4767)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4908) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithFloats`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L4911)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5052) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithDoubles`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5055)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBInt64EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5196) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`initWithValidationFunction`、`initWithDictionary`、`getEnum`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5199)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|
|[`validationFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5201)|`@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|`GPBInt64EnumDictionary` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|4756|

### [`GPBInt64ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5422) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithObjects`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5425)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolUInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5565) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolUInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5568)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5709) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5712)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolUInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5853) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolUInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5856)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L5997) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6000)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolBoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6141) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolBoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithBools`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6144)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolFloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6285) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolFloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithFloats`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6288)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolDoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6429) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolDoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithDoubles`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6432)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBBoolEnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6573) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolEnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`initWithValidationFunction`、`initWithDictionary`、`getEnum`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6576)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|
|[`validationFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6578)|`@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|`GPBBoolEnumDictionary` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|4756|

### [`GPBBoolObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6799) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithObjects`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6802)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringUInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6942) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringUInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L6945)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7086) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt32s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7089)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringUInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7230) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringUInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithUInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7233)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7374) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithInt64s`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7377)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringBoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7518) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringBoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithBools`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7521)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringFloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7662) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringFloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithFloats`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7665)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringDoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7806) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringDoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`initWithDoubles`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7809)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|

### [`GPBStringEnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7950) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringEnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`initWithValidationFunction`、`initWithDictionary`、`getEnum`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7953)|`@property(nonatomic, readonly) NSUInteger count;`|计数|4756|
|[`validationFunc`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h#L7955)|`@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|`GPBStringEnumDictionary` 的成员，承载 `@property(nonatomic, readonly) GPBEnumValidationFunc validationFunc;`|4756|

## 4757 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`4749`、`4752`、`4755`、`4758`、`4765`、`4780`。

### [`GPBUInt32UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L1526) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt32Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L1733) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt32UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L1940) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt32Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L2147) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt32BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L2354) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt32FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L2561) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt32DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L2768) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt32EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L2975) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`init`、`initWithValidationFunction`、`initWithDictionary`。

### [`GPBUInt32ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L3261) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L3499) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L3706) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L3913) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L4120) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L4327) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L4534) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L4741) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt32EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L4948) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`init`、`initWithValidationFunction`、`initWithDictionary`。

### [`GPBInt32ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L5234) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L5472) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L5679) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L5886) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L6093) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L6300) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L6507) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L6714) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBUInt64EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L6921) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`init`、`initWithValidationFunction`、`initWithDictionary`。

### [`GPBUInt64ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L7207) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L7445) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64UInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L7652) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Int32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L7859) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64UInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L8066) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Int64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L8273) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64BoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L8480) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64FloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L8687) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64DoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBInt64EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L8894) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64EnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`init`、`initWithValidationFunction`、`initWithDictionary`。

### [`GPBInt64ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L9180) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64ObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringUInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L9418) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringUInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L9633) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringUInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L9848) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringUInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L10063) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringBoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L10278) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringBoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringFloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L10493) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringFloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringDoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L10708) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringDoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBStringEnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L10923) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringEnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`init`、`initWithValidationFunction`、`initWithDictionary`。

### [`GPBBoolUInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L11227) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolUInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt32`、`dictionaryWithUInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L11469) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolInt32Dictionary`；代表操作：`dictionary`、`dictionaryWithInt32`、`dictionaryWithInt32s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolUInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L11711) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolUInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithUInt64`、`dictionaryWithUInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L11953) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolInt64Dictionary`；代表操作：`dictionary`、`dictionaryWithInt64`、`dictionaryWithInt64s`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolBoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L12195) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolBoolDictionary`；代表操作：`dictionary`、`dictionaryWithBool`、`dictionaryWithBools`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolFloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L12437) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolFloatDictionary`；代表操作：`dictionary`、`dictionaryWithFloat`、`dictionaryWithFloats`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolDoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L12679) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolDoubleDictionary`；代表操作：`dictionary`、`dictionaryWithDouble`、`dictionaryWithDoubles`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L12921) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolObjectDictionary`；代表操作：`dictionary`、`dictionaryWithObject`、`dictionaryWithObjects`、`dictionaryWithDictionary`、`dictionaryWithCapacity`、`init`。

### [`GPBBoolEnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L13183) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolEnumDictionary`；代表操作：`dictionary`、`dictionaryWithValidationFunction`、`dictionaryWithDictionary`、`init`、`initWithValidationFunction`、`initWithDictionary`。

### [`GPBAutocreatedDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m#L13518) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAutocreatedDictionary`；代表操作：`dealloc`、`initWithObjects`、`count`、`objectForKey`、`keyEnumerator`、`setObject`。

## 4758 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4748`、`4757`、`4764`、`4779`。下游：`Foundation/Foundation.h`、`4756`。

### [`匿名@35`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L35) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L36) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@36`；代表操作：—。

### [`匿名@37`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L37) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@37`；代表操作：—。

### [`匿名@38`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L38) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@38`；代表操作：—。

### [`GPBDictionaryInternalsProtocol`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L40) · protocol_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDictionaryInternalsProtocol`；代表操作：`computeSerializedSizeAsField`、`writeToCodedOutputStream`、`setGPBGenericValue`、`enumerateForTextFormat`。

### [`GPBUInt32UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L86) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32UInt32Dictionary`；代表操作：—。

### [`GPBUInt32Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L92) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Int32Dictionary`；代表操作：—。

### [`GPBUInt32UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L98) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32UInt64Dictionary`；代表操作：—。

### [`GPBUInt32Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L104) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Int64Dictionary`；代表操作：—。

### [`GPBUInt32BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L110) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32BoolDictionary`；代表操作：—。

### [`GPBUInt32FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L116) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32FloatDictionary`；代表操作：—。

### [`GPBUInt32DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L122) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32DoubleDictionary`；代表操作：—。

### [`GPBUInt32EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L128) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32EnumDictionary`；代表操作：`serializedDataForUnknownValue`。

### [`GPBUInt32ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L137) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32ObjectDictionary`；代表操作：`isInitialized`、`deepCopyWithZone`。

### [`GPBInt32UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L149) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32UInt32Dictionary`；代表操作：—。

### [`GPBInt32Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L155) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Int32Dictionary`；代表操作：—。

### [`GPBInt32UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L161) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32UInt64Dictionary`；代表操作：—。

### [`GPBInt32Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L167) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Int64Dictionary`；代表操作：—。

### [`GPBInt32BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L173) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32BoolDictionary`；代表操作：—。

### [`GPBInt32FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L179) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32FloatDictionary`；代表操作：—。

### [`GPBInt32DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L185) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32DoubleDictionary`；代表操作：—。

### [`GPBInt32EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L191) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32EnumDictionary`；代表操作：`serializedDataForUnknownValue`。

### [`GPBInt32ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L200) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32ObjectDictionary`；代表操作：`isInitialized`、`deepCopyWithZone`。

### [`GPBUInt64UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L212) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64UInt32Dictionary`；代表操作：—。

### [`GPBUInt64Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L218) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Int32Dictionary`；代表操作：—。

### [`GPBUInt64UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L224) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64UInt64Dictionary`；代表操作：—。

### [`GPBUInt64Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L230) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Int64Dictionary`；代表操作：—。

### [`GPBUInt64BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L236) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64BoolDictionary`；代表操作：—。

### [`GPBUInt64FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L242) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64FloatDictionary`；代表操作：—。

### [`GPBUInt64DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L248) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64DoubleDictionary`；代表操作：—。

### [`GPBUInt64EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L254) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64EnumDictionary`；代表操作：`serializedDataForUnknownValue`。

### [`GPBUInt64ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L263) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64ObjectDictionary`；代表操作：`isInitialized`、`deepCopyWithZone`。

### [`GPBInt64UInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L275) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64UInt32Dictionary`；代表操作：—。

### [`GPBInt64Int32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L281) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Int32Dictionary`；代表操作：—。

### [`GPBInt64UInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L287) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64UInt64Dictionary`；代表操作：—。

### [`GPBInt64Int64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L293) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Int64Dictionary`；代表操作：—。

### [`GPBInt64BoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L299) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64BoolDictionary`；代表操作：—。

### [`GPBInt64FloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L305) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64FloatDictionary`；代表操作：—。

### [`GPBInt64DoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L311) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64DoubleDictionary`；代表操作：—。

### [`GPBInt64EnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L317) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64EnumDictionary`；代表操作：`serializedDataForUnknownValue`。

### [`GPBInt64ObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L326) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64ObjectDictionary`；代表操作：`isInitialized`、`deepCopyWithZone`。

### [`GPBBoolUInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L338) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolUInt32Dictionary`；代表操作：—。

### [`GPBBoolInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L344) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolInt32Dictionary`；代表操作：—。

### [`GPBBoolUInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L350) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolUInt64Dictionary`；代表操作：—。

### [`GPBBoolInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L356) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolInt64Dictionary`；代表操作：—。

### [`GPBBoolBoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L362) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolBoolDictionary`；代表操作：—。

### [`GPBBoolFloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L368) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolFloatDictionary`；代表操作：—。

### [`GPBBoolDoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L374) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolDoubleDictionary`；代表操作：—。

### [`GPBBoolEnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L380) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolEnumDictionary`；代表操作：`serializedDataForUnknownValue`。

### [`GPBBoolObjectDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L389) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolObjectDictionary`；代表操作：`isInitialized`、`deepCopyWithZone`。

### [`GPBStringUInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L401) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringUInt32Dictionary`；代表操作：—。

### [`GPBStringInt32Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L407) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringInt32Dictionary`；代表操作：—。

### [`GPBStringUInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L413) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringUInt64Dictionary`；代表操作：—。

### [`GPBStringInt64Dictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L419) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringInt64Dictionary`；代表操作：—。

### [`GPBStringBoolDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L425) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringBoolDictionary`；代表操作：—。

### [`GPBStringFloatDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L431) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringFloatDictionary`；代表操作：—。

### [`GPBStringDoubleDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L437) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringDoubleDictionary`；代表操作：—。

### [`GPBStringEnumDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L443) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringEnumDictionary`；代表操作：`serializedDataForUnknownValue`。

### [`GPBAutocreatedDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h#L456) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAutocreatedDictionary`；代表操作：—。

## 4761 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4762`、`4764`、`4766`、`4769`。下游：`Foundation/Foundation.h`。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

### [`匿名@34`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.h#L34) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@34`；代表操作：—。

## 4762 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`4746`、`4753`、`4761`。

### [`GPBExtensionRegistry`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.m#L36) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBExtensionRegistry`；代表操作：`init`、`dealloc`、`copyWithZone`、`extensionMapForContainingMessageClass`、`addExtension`、`extensionForDescriptor`。

## 4763 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4765`、`4766`、`4778`。下游：`Foundation/Foundation.h`、`4746`。

### [`匿名@35`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h#L35) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h#L36) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@36`；代表操作：—。

### [`匿名@37`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h#L37) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@37`；代表操作：—。

### [`匿名@38`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h#L38) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@38`；代表操作：—。

### [`匿名@39`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h#L39) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@39`；代表操作：—。

### [`匿名@40`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h#L40) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@40`；代表操作：—。

### [`匿名@41`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h#L41) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@41`；代表操作：—。

## 4764 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`objc/message.h`、`objc/runtime.h`、`4745`、`4749`、`4752`、`4755`、`4758`、`4759`、`4761`、`4765`、`4770`、`4776`、`4780`。

### [`GPBMessage`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m#L69) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessage`；代表操作：—。

### [`ResolveIvarAccessorMethodResult`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m#L2978) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `ResolveIvarAccessorMethodResult`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impToAdd`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m#L2979)|`IMP`|`ResolveIvarAccessorMethodResult` 的成员，承载 `IMP`|4764|
|[`encodingSelector`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m#L2980)|`SEL`|`ResolveIvarAccessorMethodResult` 的成员，承载 `SEL`|4764|

## 4765 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBMessage_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage_PackagePrivate.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4744`、`4748`、`4754`、`4757`、`4760`、`4764`、`4767`、`4779`。下游：`libkern/OSAtomic.h`、`4746`、`4763`。

### [`GPBMessage_Storage`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage_PackagePrivate.h#L41) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessage_Storage`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage_PackagePrivate.h#L42)|`uint32_t`|`GPBMessage_Storage` 的成员，承载 `uint32_t`|4765|

### [`GPBMessage`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage_PackagePrivate.h#L47) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessage`；代表操作：`getExistingExtension`、`mergeFromCodedInputStream`、`mergeDelimitedFromCodedInputStream`、`addUnknownMapEntry`。

## 4768 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4766`、`4770`。下游：`Foundation/Foundation.h`。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

## 4769 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`CoreFoundation/CoreFoundation.h`、`objc/runtime.h`、`4753`、`4761`、`4770`、`4780`。

### [`GPBExtensionDescriptor`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m#L41) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBExtensionDescriptor`；代表操作：`singletonNameC`。

### [`GPBRootObject`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m#L46) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBRootObject`；代表操作：`jenkins_one_at_a_time_hash`、`GPBRootExtensionKeyRetain(CFAllocatorRef allocator, const void *value)`、`GPBRootExtensionKeyRelease`、`GPBRootExtensionCopyKeyDescription`、`GPBRootExtensionKeyEqual`、`GPBRootExtensionKeyHash`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`gExtensionSingletonDictionarySemaphore`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m#L103)|`dispatch_semaphore_t`|`GPBRootObject` 的成员，承载 `dispatch_semaphore_t`|4769|
|[`gExtensionSingletonDictionary`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m#L104)|`CFMutableDictionaryRef`|`GPBRootObject` 的成员，承载 `CFMutableDictionaryRef`|4769|
|[`gDefaultExtensionRegistry`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m#L105)|`GPBExtensionRegistry`|`GPBRootObject` 的成员，承载 `GPBExtensionRegistry`|4769|

## 4770 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject_PackagePrivate.h)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4764`、`4767`、`4769`。下游：`Foundation/Foundation.h`、`4768`。

### [`匿名@35`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject_PackagePrivate.h#L35) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@35`；代表操作：—。

### [`GPBRootObject`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject_PackagePrivate.h#L37) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBRootObject`；代表操作：`globallyRegisterExtension`。

## 4771 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4743`、`4750`、`4753`、`4756`、`4778`、`4783`。下游：`Foundation/Foundation.h`、`4746`。

### [`GPBGenericValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L61) · union_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBGenericValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`valueBool`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L62)|`BOOL`|`GPBGenericValue` 的成员，承载 `BOOL`|4771|
|[`valueInt32`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L63)|`int32_t`|`GPBGenericValue` 的成员，承载 `int32_t`|4771|
|[`valueInt64`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L64)|`int64_t`|`GPBGenericValue` 的成员，承载 `int64_t`|4771|
|[`valueUInt32`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L65)|`uint32_t`|`GPBGenericValue` 的成员，承载 `uint32_t`|4771|
|[`valueUInt64`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L66)|`uint64_t`|`GPBGenericValue` 的成员，承载 `uint64_t`|4771|
|[`valueFloat`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L67)|`float`|`GPBGenericValue` 的成员，承载 `float`|4771|
|[`valueDouble`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L68)|`double`|`GPBGenericValue` 的成员，承载 `double`|4771|
|[`valueData`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L69)|`GPB_UNSAFE_UNRETAINED*`|`GPBGenericValue` 的成员，承载 `GPB_UNSAFE_UNRETAINED*`|4771|
|[`valueString`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L70)|`GPB_UNSAFE_UNRETAINED*`|`GPBGenericValue` 的成员，承载 `GPB_UNSAFE_UNRETAINED*`|4771|
|[`valueMessage`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L71)|`GPB_UNSAFE_UNRETAINED*`|`GPBGenericValue` 的成员，承载 `GPB_UNSAFE_UNRETAINED*`|4771|
|[`valueEnum`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L72)|`int32_t`|`GPBGenericValue` 的成员，承载 `int32_t`|4771|

### [`GPBExtensionRange`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L139) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBExtensionRange`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L141)|`uint32_t`|`GPBExtensionRange` 的成员，承载 `uint32_t`|4771|
|[`end`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h#L143)|`uint32_t`|`GPBExtensionRange` 的成员，承载 `uint32_t`|4771|

## 4772 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4766`、`4777`、`4779`。下游：`Foundation/Foundation.h`。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

### [`匿名@34`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h#L34) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@34`；代表操作：—。

### [`匿名@35`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h#L35) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h#L36) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@36`；代表操作：—。

## 4773 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`4743`、`4752`、`4777`。

### [`GPBUnknownField`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.m#L36) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUnknownField`；代表操作：`initWithNumber`、`dealloc`、`copyWithZone`、`isEqual`、`hash`、`writeToOutput`。

## 4774 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4766`、`4776`、`4779`。下游：`Foundation/Foundation.h`。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

## 4775 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`4749`、`4750`、`4776`、`4777`、`4778`、`4783`。

### [`GPBUnknownFieldSet`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.m#L48) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUnknownFieldSet`；代表操作：`CopyWorker`、`copyWithZone`、`dealloc`、`isEqual`、`hash`、`hasField`。

## 4776 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet_PackagePrivate.h)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4748`、`4751`、`4764`、`4775`。下游：`Foundation/Foundation.h`、`4774`。

### [`匿名@35`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet_PackagePrivate.h#L35) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet_PackagePrivate.h#L36) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@36`；代表操作：—。

### [`GPBUnknownFieldSet`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet_PackagePrivate.h#L38) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUnknownFieldSet`；代表操作：`isFieldTag`、`data`、`serializedSize`、`serializedSizeAsMessageSet`、`writeToCodedOutputStream`、`writeAsMessageSetTo`。

## 4777 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField_PackagePrivate.h)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4773`、`4775`。下游：`Foundation/Foundation.h`、`4772`。

### [`匿名@35`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField_PackagePrivate.h#L35) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@35`；代表操作：—。

### [`GPBUnknownField`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField_PackagePrivate.h#L37) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUnknownField`；代表操作：`initWithNumber`、`writeToOutput`、`serializedSize`、`writeAsMessageSetExtensionToOutput`、`serializedSizeAsMessageSetExtension`、`mergeFromField`。

## 4779 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.m) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`objc/runtime.h`、`4745`、`4755`、`4758`、`4765`、`4772`、`4774`、`4780`。

### [`GPBMessageSignatureProtocol`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.m#L1778) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessageSignatureProtocol`；代表操作：—。

### [`GPBMessageSignatureProtocol`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.m#L1780) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessageSignatureProtocol`；代表操作：—。

## 4780 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities_PackagePrivate.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4748`、`4751`、`4754`、`4757`、`4760`、`4764`、`4767`、`4769`、`4779`、`4782`、`4784`。下游：`Foundation/Foundation.h`、`4755`、`4778`。

### [`GPBMessageSignatureProtocol`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities_PackagePrivate.h#L313) · protocol_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBMessageSignatureProtocol`；代表操作：`GPB_MESSAGE_SIGNATURE_ENTRY`、`getArray`、`getArrayCount`、`setArray`、`getClassValue`。

## 4781 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4766`、`4782`。下游：`Foundation/Foundation.h`、`Protobuf/Any.pbobjc.h`、`Protobuf/Duration.pbobjc.h`、`Protobuf/Timestamp.pbobjc.h`、`4733`、`4737`、`4789`。

### [`GPBTimestamp`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h#L69) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTimestamp`；代表操作：`initWithDate`、`initWithTimeIntervalSince1970`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`date`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h#L72)|`@property(nonatomic, readwrite, strong) NSDate *date;`|`GPBTimestamp` 的成员，承载 `@property(nonatomic, readwrite, strong) NSDate *date;`|4781|
|[`timeIntervalSince1970`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h#L80)|`@property(nonatomic, readwrite) NSTimeInterval timeIntervalSince1970;`|`GPBTimestamp` 的成员，承载 `@property(nonatomic, readwrite) NSTimeInterval timeIntervalSince1970;`|4781|

### [`GPBDuration`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h#L107) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDuration`；代表操作：`initWithTimeIntervalSince1970`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`timeIntervalSince1970`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h#L115)|`@property(nonatomic, readwrite) NSTimeInterval timeIntervalSince1970;`|`GPBDuration` 的成员，承载 `@property(nonatomic, readwrite) NSTimeInterval timeIntervalSince1970;`|4781|

### [`GPBAny`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h#L133) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAny`；代表操作：`anyWithMessage`、`initWithMessage`、`packWithMessage`、`unpackMessageClass`。

## 4782 · [`samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`4780`、`4781`。

### [`GPBTimestamp`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.m#L82) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTimestamp`；代表操作：`initWithDate`、`initWithTimeIntervalSince1970`、`date`、`setDate`、`timeIntervalSince1970`、`setTimeIntervalSince1970`。

### [`GPBDuration`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.m#L123) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDuration`；代表操作：`initWithTimeIntervalSince1970`、`timeIntervalSince1970`、`setTimeIntervalSince1970`。

### [`GPBAny`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.m#L152) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBAny`；代表操作：`anyWithMessage`、`initWithMessage`、`packWithMessage`、`unpackMessageClass`。

## 4785 · [`samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4736`、`4766`、`4786`、`4792`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`GPBSourceContextRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBSourceContextRoot`；代表操作：—。

### [`GPBSourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.h#L57) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBSourceContext`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fileName`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.h#L63)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *fileName;`|`GPBSourceContext` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *fileName;`|4785|

## 4786 · [`samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/SourceContext.pbobjc.h`、`4767`、`4785`。

### [`GPBSourceContextRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBSourceContextRoot`；代表操作：—。

### [`GPBSourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m#L52) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBSourceContext`；代表操作：`descriptor`。

### [`GPBSourceContext.GPBSourceContext__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m#L56) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBSourceContext.GPBSourceContext__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m#L57)|`uint32_t`|`GPBSourceContext.GPBSourceContext__storage_` 的成员，承载 `uint32_t`|4786|
|[`fileName`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m#L58)|`NSString*`|`GPBSourceContext.GPBSourceContext__storage_` 的成员，承载 `NSString*`|4786|

## 4787 · [`samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4766`、`4788`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`匿名@31`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L31) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@31`；代表操作：—。

### [`匿名@32`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L32) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@32`；代表操作：—。

### [`GPBStructRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L75) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStructRoot`；代表操作：—。

### [`GPBStruct`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L94) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStruct`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fields`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L97)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableDictionary<NSString*, GPBValu`|`GPBStruct` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableDictionary<NSString*, GPBValu`|4787|
|[`fields_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L99)|`@property(nonatomic, readonly) NSUInteger fields_Count;`|`GPBStruct` 的成员，承载 `@property(nonatomic, readonly) NSUInteger fields_Count;`|4787|

### [`GPBValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L132) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kindOneOfCase`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L135)|`@property(nonatomic, readonly) GPBValue_Kind_OneOfCase kindOneOfCase;`|`GPBValue` 的成员，承载 `@property(nonatomic, readonly) GPBValue_Kind_OneOfCase kindOneOfCase;`|4787|
|[`nullValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L138)|`@property(nonatomic, readwrite) GPBNullValue nullValue;`|`GPBValue` 的成员，承载 `@property(nonatomic, readwrite) GPBNullValue nullValue;`|4787|
|[`numberValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L141)|`@property(nonatomic, readwrite) double numberValue;`|`GPBValue` 的成员，承载 `@property(nonatomic, readwrite) double numberValue;`|4787|
|[`stringValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L144)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *stringValue;`|`GPBValue` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *stringValue;`|4787|
|[`boolValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L147)|`@property(nonatomic, readwrite) BOOL boolValue;`|`GPBValue` 的成员，承载 `@property(nonatomic, readwrite) BOOL boolValue;`|4787|
|[`structValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L150)|`@property(nonatomic, readwrite, strong, null_resettable) GPBStruct *structValue;`|`GPBValue` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) GPBStruct *structValue;`|4787|
|[`listValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L153)|`@property(nonatomic, readwrite, strong, null_resettable) GPBListValue *listValue;`|`GPBValue` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) GPBListValue *listValue;`|4787|

### [`GPBListValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L185) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBListValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`valuesArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L188)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBValue*> *valuesArray`|`GPBListValue` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBValue*> *valuesArray`|4787|
|[`valuesArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h#L190)|`@property(nonatomic, readonly) NSUInteger valuesArray_Count;`|`GPBListValue` 的成员，承载 `@property(nonatomic, readonly) NSUInteger valuesArray_Count;`|4787|

## 4788 · [`samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/Struct.pbobjc.h`、`4767`、`4787`。

### [`GPBStructRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L29) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStructRoot`；代表操作：—。

### [`GPBStruct`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L85) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStruct`；代表操作：`descriptor`。

### [`GPBStruct.GPBStruct__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L89) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStruct.GPBStruct__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L90)|`uint32_t`|`GPBStruct.GPBStruct__storage_` 的成员，承载 `uint32_t`|4788|
|[`fields`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L91)|`NSMutableDictionary*`|`GPBStruct.GPBStruct__storage_` 的成员，承载 `NSMutableDictionary*`|4788|

### [`GPBValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L128) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBValue`；代表操作：`descriptor`。

### [`GPBValue.GPBValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L138) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBValue.GPBValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L139)|`uint32_t`|`GPBValue.GPBValue__storage_` 的成员，承载 `uint32_t`|4788|
|[`nullValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L140)|`GPBNullValue`|`GPBValue.GPBValue__storage_` 的成员，承载 `GPBNullValue`|4788|
|[`stringValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L141)|`NSString*`|`GPBValue.GPBValue__storage_` 的成员，承载 `NSString*`|4788|
|[`structValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L142)|`GPBStruct*`|`GPBValue.GPBValue__storage_` 的成员，承载 `GPBStruct*`|4788|
|[`listValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L143)|`GPBListValue*`|`GPBValue.GPBValue__storage_` 的成员，承载 `GPBListValue*`|4788|
|[`numberValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L144)|`double`|`GPBValue.GPBValue__storage_` 的成员，承载 `double`|4788|

### [`GPBListValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L249) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBListValue`；代表操作：`descriptor`。

### [`GPBListValue.GPBListValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L253) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBListValue.GPBListValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L254)|`uint32_t`|`GPBListValue.GPBListValue__storage_` 的成员，承载 `uint32_t`|4788|
|[`valuesArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m#L255)|`NSMutableArray*`|`GPBListValue.GPBListValue__storage_` 的成员，承载 `NSMutableArray*`|4788|

## 4789 · [`samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4766`、`4781`、`4790`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`GPBTimestampRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTimestampRoot`；代表操作：—。

### [`GPBTimestamp`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h#L107) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTimestamp`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seconds`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h#L114)|`@property(nonatomic, readwrite) int64_t seconds;`|`GPBTimestamp` 的成员，承载 `@property(nonatomic, readwrite) int64_t seconds;`|4789|
|[`nanos`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h#L122)|`@property(nonatomic, readwrite) int32_t nanos;`|`GPBTimestamp` 的成员，承载 `@property(nonatomic, readwrite) int32_t nanos;`|4789|

## 4790 · [`samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/Timestamp.pbobjc.h`、`4767`、`4789`。

### [`GPBTimestampRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTimestampRoot`；代表操作：—。

### [`GPBTimestamp`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m#L52) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTimestamp`；代表操作：`descriptor`。

### [`GPBTimestamp.GPBTimestamp__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m#L57) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTimestamp.GPBTimestamp__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m#L58)|`uint32_t`|`GPBTimestamp.GPBTimestamp__storage_` 的成员，承载 `uint32_t`|4790|
|[`nanos`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m#L59)|`int32_t`|`GPBTimestamp.GPBTimestamp__storage_` 的成员，承载 `int32_t`|4790|
|[`seconds`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m#L60)|`int64_t`|`GPBTimestamp.GPBTimestamp__storage_` 的成员，承载 `int64_t`|4790|

## 4791 · [`samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4736`、`4766`、`4792`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`匿名@31`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L31) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@31`；代表操作：—。

### [`匿名@32`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L32) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@32`；代表操作：—。

### [`匿名@33`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L33) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@33`；代表操作：—。

### [`匿名@34`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L34) · class_declaration

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `匿名@34`；代表操作：—。

### [`GPBTypeRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L182) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTypeRoot`；代表操作：—。

### [`GPBType`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L199) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBType`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L202)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4791|
|[`fieldsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L205)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBField*> *fieldsArray`|`GPBType` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBField*> *fieldsArray`|4791|
|[`fieldsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L207)|`@property(nonatomic, readonly) NSUInteger fieldsArray_Count;`|`GPBType` 的成员，承载 `@property(nonatomic, readonly) NSUInteger fieldsArray_Count;`|4791|
|[`oneofsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L210)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<NSString*> *oneofsArray`|`GPBType` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<NSString*> *oneofsArray`|4791|
|[`oneofsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L212)|`@property(nonatomic, readonly) NSUInteger oneofsArray_Count;`|`GPBType` 的成员，承载 `@property(nonatomic, readonly) NSUInteger oneofsArray_Count;`|4791|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L215)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|`GPBType` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|4791|
|[`optionsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L217)|`@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|`GPBType` 的成员，承载 `@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|4791|
|[`sourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L220)|`@property(nonatomic, readwrite, strong, null_resettable) GPBSourceContext *sourceContext;`|`GPBType` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) GPBSourceContext *sourceContext;`|4791|
|[`hasSourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L222)|`@property(nonatomic, readwrite) BOOL hasSourceContext;`|`GPBType` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasSourceContext;`|4791|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L225)|`@property(nonatomic, readwrite) GPBSyntax syntax;`|`GPBType` 的成员，承载 `@property(nonatomic, readwrite) GPBSyntax syntax;`|4791|

### [`GPBField`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L259) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBField`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kind`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L262)|`@property(nonatomic, readwrite) GPBField_Kind kind;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite) GPBField_Kind kind;`|4791|
|[`cardinality`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L265)|`@property(nonatomic, readwrite) GPBField_Cardinality cardinality;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite) GPBField_Cardinality cardinality;`|4791|
|[`number`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L268)|`@property(nonatomic, readwrite) int32_t number;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite) int32_t number;`|4791|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L271)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4791|
|[`typeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L277)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *typeURL;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *typeURL;`|4791|
|[`oneofIndex`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L283)|`@property(nonatomic, readwrite) int32_t oneofIndex;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite) int32_t oneofIndex;`|4791|
|[`packed`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L286)|`@property(nonatomic, readwrite) BOOL packed;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite) BOOL packed;`|4791|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L289)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|4791|
|[`optionsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L291)|`@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|`GPBField` 的成员，承载 `@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|4791|
|[`jsonName`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L294)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *jsonName;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *jsonName;`|4791|
|[`defaultValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L297)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *defaultValue;`|`GPBField` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *defaultValue;`|4791|

### [`GPBEnum`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L338) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnum`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L341)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4791|
|[`enumvalueArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L344)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBEnumValue*> *enumval`|`GPBEnum` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBEnumValue*> *enumval`|4791|
|[`enumvalueArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L346)|`@property(nonatomic, readonly) NSUInteger enumvalueArray_Count;`|`GPBEnum` 的成员，承载 `@property(nonatomic, readonly) NSUInteger enumvalueArray_Count;`|4791|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L349)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|`GPBEnum` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|4791|
|[`optionsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L351)|`@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|`GPBEnum` 的成员，承载 `@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|4791|
|[`sourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L354)|`@property(nonatomic, readwrite, strong, null_resettable) GPBSourceContext *sourceContext;`|`GPBEnum` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) GPBSourceContext *sourceContext;`|4791|
|[`hasSourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L356)|`@property(nonatomic, readwrite) BOOL hasSourceContext;`|`GPBEnum` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasSourceContext;`|4791|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L359)|`@property(nonatomic, readwrite) GPBSyntax syntax;`|`GPBEnum` 的成员，承载 `@property(nonatomic, readwrite) GPBSyntax syntax;`|4791|

### [`GPBEnumValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L386) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L389)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4791|
|[`number`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L392)|`@property(nonatomic, readwrite) int32_t number;`|`GPBEnumValue` 的成员，承载 `@property(nonatomic, readwrite) int32_t number;`|4791|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L395)|`@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|`GPBEnumValue` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) NSMutableArray<GPBOption*> *optionsArr`|4791|
|[`optionsArray_Count`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L397)|`@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|`GPBEnumValue` 的成员，承载 `@property(nonatomic, readonly) NSUInteger optionsArray_Count;`|4791|

### [`GPBOption`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L412) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBOption`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L415)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *name;`|名称|4791|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L418)|`@property(nonatomic, readwrite, strong, null_resettable) GPBAny *value;`|`GPBOption` 的成员，承载 `@property(nonatomic, readwrite, strong, null_resettable) GPBAny *value;`|4791|
|[`hasValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h#L420)|`@property(nonatomic, readwrite) BOOL hasValue;`|`GPBOption` 的成员，承载 `@property(nonatomic, readwrite) BOOL hasValue;`|4791|

## 4792 · [`samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/Any.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/SourceContext.pbobjc.h`、`Protobuf/Type.pbobjc.h`、`4733`、`4767`、`4785`、`4791`。

### [`GPBTypeRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L32) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBTypeRoot`；代表操作：—。

### [`GPBType`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L90) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBType`；代表操作：`descriptor`。

### [`GPBType.GPBType__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L99) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBType.GPBType__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L100)|`uint32_t`|`GPBType.GPBType__storage_` 的成员，承载 `uint32_t`|4792|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L101)|`GPBSyntax`|`GPBType.GPBType__storage_` 的成员，承载 `GPBSyntax`|4792|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L102)|`NSString*`|名称|4792|
|[`fieldsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L103)|`NSMutableArray*`|`GPBType.GPBType__storage_` 的成员，承载 `NSMutableArray*`|4792|
|[`oneofsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L104)|`NSMutableArray*`|`GPBType.GPBType__storage_` 的成员，承载 `NSMutableArray*`|4792|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L105)|`NSMutableArray*`|`GPBType.GPBType__storage_` 的成员，承载 `NSMutableArray*`|4792|
|[`sourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L106)|`GPBSourceContext*`|`GPBType.GPBType__storage_` 的成员，承载 `GPBSourceContext*`|4792|

### [`GPBField`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L200) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBField`；代表操作：`descriptor`。

### [`GPBField.GPBField__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L213) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBField.GPBField__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L214)|`uint32_t`|`GPBField.GPBField__storage_` 的成员，承载 `uint32_t`|4792|
|[`kind`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L215)|`GPBField_Kind`|`GPBField.GPBField__storage_` 的成员，承载 `GPBField_Kind`|4792|
|[`cardinality`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L216)|`GPBField_Cardinality`|`GPBField.GPBField__storage_` 的成员，承载 `GPBField_Cardinality`|4792|
|[`number`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L217)|`int32_t`|`GPBField.GPBField__storage_` 的成员，承载 `int32_t`|4792|
|[`oneofIndex`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L218)|`int32_t`|`GPBField.GPBField__storage_` 的成员，承载 `int32_t`|4792|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L219)|`NSString*`|名称|4792|
|[`typeURL`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L220)|`NSString*`|`GPBField.GPBField__storage_` 的成员，承载 `NSString*`|4792|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L221)|`NSMutableArray*`|`GPBField.GPBField__storage_` 的成员，承载 `NSMutableArray*`|4792|
|[`jsonName`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L222)|`NSString*`|`GPBField.GPBField__storage_` 的成员，承载 `NSString*`|4792|
|[`defaultValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L223)|`NSString*`|`GPBField.GPBField__storage_` 的成员，承载 `NSString*`|4792|

### [`GPBEnum`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L482) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnum`；代表操作：`descriptor`。

### [`GPBEnum.GPBEnum__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L490) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnum.GPBEnum__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L491)|`uint32_t`|`GPBEnum.GPBEnum__storage_` 的成员，承载 `uint32_t`|4792|
|[`syntax`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L492)|`GPBSyntax`|`GPBEnum.GPBEnum__storage_` 的成员，承载 `GPBSyntax`|4792|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L493)|`NSString*`|名称|4792|
|[`enumvalueArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L494)|`NSMutableArray*`|`GPBEnum.GPBEnum__storage_` 的成员，承载 `NSMutableArray*`|4792|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L495)|`NSMutableArray*`|`GPBEnum.GPBEnum__storage_` 的成员，承载 `NSMutableArray*`|4792|
|[`sourceContext`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L496)|`GPBSourceContext*`|`GPBEnum.GPBEnum__storage_` 的成员，承载 `GPBSourceContext*`|4792|

### [`GPBEnumValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L581) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumValue`；代表操作：`descriptor`。

### [`GPBEnumValue.GPBEnumValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L587) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBEnumValue.GPBEnumValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L588)|`uint32_t`|`GPBEnumValue.GPBEnumValue__storage_` 的成员，承载 `uint32_t`|4792|
|[`number`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L589)|`int32_t`|`GPBEnumValue.GPBEnumValue__storage_` 的成员，承载 `int32_t`|4792|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L590)|`NSString*`|名称|4792|
|[`optionsArray`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L591)|`NSMutableArray*`|`GPBEnumValue.GPBEnumValue__storage_` 的成员，承载 `NSMutableArray*`|4792|

### [`GPBOption`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L646) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBOption`；代表操作：`descriptor`。

### [`GPBOption.GPBOption__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L651) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBOption.GPBOption__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L652)|`uint32_t`|`GPBOption.GPBOption__storage_` 的成员，承载 `uint32_t`|4792|
|[`name`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L653)|`NSString*`|名称|4792|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m#L654)|`GPBAny*`|`GPBOption.GPBOption__storage_` 的成员，承载 `GPBAny*`|4792|

## 4793 · [`samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h) †

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：`4766`、`4794`。下游：`Protobuf/GPBProtocolBuffers.h`、`4766`。

### [`GPBWrappersRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L44) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBWrappersRoot`；代表操作：—。

### [`GPBDoubleValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L58) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDoubleValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L61)|`@property(nonatomic, readwrite) double value;`|`GPBDoubleValue` 的成员，承载 `@property(nonatomic, readwrite) double value;`|4793|

### [`GPBFloatValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L76) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFloatValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L79)|`@property(nonatomic, readwrite) float value;`|`GPBFloatValue` 的成员，承载 `@property(nonatomic, readwrite) float value;`|4793|

### [`GPBInt64Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L94) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L97)|`@property(nonatomic, readwrite) int64_t value;`|`GPBInt64Value` 的成员，承载 `@property(nonatomic, readwrite) int64_t value;`|4793|

### [`GPBUInt64Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L112) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L115)|`@property(nonatomic, readwrite) uint64_t value;`|`GPBUInt64Value` 的成员，承载 `@property(nonatomic, readwrite) uint64_t value;`|4793|

### [`GPBInt32Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L130) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L133)|`@property(nonatomic, readwrite) int32_t value;`|`GPBInt32Value` 的成员，承载 `@property(nonatomic, readwrite) int32_t value;`|4793|

### [`GPBUInt32Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L148) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L151)|`@property(nonatomic, readwrite) uint32_t value;`|`GPBUInt32Value` 的成员，承载 `@property(nonatomic, readwrite) uint32_t value;`|4793|

### [`GPBBoolValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L166) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L169)|`@property(nonatomic, readwrite) BOOL value;`|`GPBBoolValue` 的成员，承载 `@property(nonatomic, readwrite) BOOL value;`|4793|

### [`GPBStringValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L184) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L187)|`@property(nonatomic, readwrite, copy, null_resettable) NSString *value;`|`GPBStringValue` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSString *value;`|4793|

### [`GPBBytesValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L202) · class_interface

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBytesValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h#L205)|`@property(nonatomic, readwrite, copy, null_resettable) NSData *value;`|`GPBBytesValue` 的成员，承载 `@property(nonatomic, readwrite, copy, null_resettable) NSData *value;`|4793|

## 4794 · [`samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m)

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时。上游：—。下游：`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/Wrappers.pbobjc.h`、`4767`、`4793`。

### [`GPBWrappersRoot`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBWrappersRoot`；代表操作：—。

### [`GPBDoubleValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L52) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDoubleValue`；代表操作：`descriptor`。

### [`GPBDoubleValue.GPBDoubleValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L56) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBDoubleValue.GPBDoubleValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L57)|`uint32_t`|`GPBDoubleValue.GPBDoubleValue__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L58)|`double`|`GPBDoubleValue.GPBDoubleValue__storage_` 的成员，承载 `double`|4794|

### [`GPBFloatValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L95) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFloatValue`；代表操作：`descriptor`。

### [`GPBFloatValue.GPBFloatValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L99) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBFloatValue.GPBFloatValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L100)|`uint32_t`|`GPBFloatValue.GPBFloatValue__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L101)|`float`|`GPBFloatValue.GPBFloatValue__storage_` 的成员，承载 `float`|4794|

### [`GPBInt64Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L138) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Value`；代表操作：`descriptor`。

### [`GPBInt64Value.GPBInt64Value__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L142) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt64Value.GPBInt64Value__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L143)|`uint32_t`|`GPBInt64Value.GPBInt64Value__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L144)|`int64_t`|`GPBInt64Value.GPBInt64Value__storage_` 的成员，承载 `int64_t`|4794|

### [`GPBUInt64Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L181) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Value`；代表操作：`descriptor`。

### [`GPBUInt64Value.GPBUInt64Value__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L185) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt64Value.GPBUInt64Value__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L186)|`uint32_t`|`GPBUInt64Value.GPBUInt64Value__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L187)|`uint64_t`|`GPBUInt64Value.GPBUInt64Value__storage_` 的成员，承载 `uint64_t`|4794|

### [`GPBInt32Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L224) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Value`；代表操作：`descriptor`。

### [`GPBInt32Value.GPBInt32Value__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L228) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBInt32Value.GPBInt32Value__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L229)|`uint32_t`|`GPBInt32Value.GPBInt32Value__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L230)|`int32_t`|`GPBInt32Value.GPBInt32Value__storage_` 的成员，承载 `int32_t`|4794|

### [`GPBUInt32Value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L267) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Value`；代表操作：`descriptor`。

### [`GPBUInt32Value.GPBUInt32Value__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L271) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBUInt32Value.GPBUInt32Value__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L272)|`uint32_t`|`GPBUInt32Value.GPBUInt32Value__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L273)|`uint32_t`|`GPBUInt32Value.GPBUInt32Value__storage_` 的成员，承载 `uint32_t`|4794|

### [`GPBBoolValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L310) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolValue`；代表操作：`descriptor`。

### [`GPBBoolValue.GPBBoolValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L314) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBoolValue.GPBBoolValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L315)|`uint32_t`|`GPBBoolValue.GPBBoolValue__storage_` 的成员，承载 `uint32_t`|4794|

### [`GPBStringValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L352) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringValue`；代表操作：`descriptor`。

### [`GPBStringValue.GPBStringValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L356) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBStringValue.GPBStringValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L357)|`uint32_t`|`GPBStringValue.GPBStringValue__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L358)|`NSString*`|`GPBStringValue.GPBStringValue__storage_` 的成员，承载 `NSString*`|4794|

### [`GPBBytesValue`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L395) · class_implementation

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBytesValue`；代表操作：`descriptor`。

### [`GPBBytesValue.GPBBytesValue__storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L399) · struct_specifier

iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时 · `GPBBytesValue.GPBBytesValue__storage_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_has_storage_`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L400)|`uint32_t`|`GPBBytesValue.GPBBytesValue__storage_` 的成员，承载 `uint32_t`|4794|
|[`value`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m#L401)|`NSData*`|`GPBBytesValue.GPBBytesValue__storage_` 的成员，承载 `NSData*`|4794|

## 4795 · [`samples/iOS/iOSDemo/PublicComponentV2/app_callback.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/app_callback.h)

iOS 接入 / iOS 聊天 / 回调与封包。上游：`4796`。下游：`0015`、`0017`。

### [`AppCallBack`](../../../samples/iOS/iOSDemo/PublicComponentV2/app_callback.h#L31) · class_specifier

iOS 接入 / iOS 聊天 / 回调与封包 · `AppCallBack`；基类 / 接口：`: public Callback`；代表操作：`AppCallBack`、`~AppCallBack`、`Release`、`GetAppFilePath`、`GetAccountInfo`、`GetClientVersion`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Instance`](../../../samples/iOS/iOSDemo/PublicComponentV2/app_callback.h#L41)|`AppCallBack*`|`AppCallBack` 的成员，承载 `AppCallBack*`|4795|
|[`instance_`](../../../samples/iOS/iOSDemo/PublicComponentV2/app_callback.h#L53)|`AppCallBack*`|`AppCallBack` 的成员，承载 `AppCallBack*`|4795|

## 4798 · [`samples/iOS/iOSDemo/PublicComponentV2/log_crypt.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/log_crypt.h)

iOS 接入 / iOS 聊天 / 回调与封包。上游：`4797`。下游：`2732`、`stdint.h`、`string`。

### [`LogCrypt`](../../../samples/iOS/iOSDemo/PublicComponentV2/log_crypt.h#L30) · class_specifier

iOS 接入 / iOS 聊天 / 回调与封包 · `LogCrypt`；代表操作：`LogCrypt`、`~LogCrypt`、`GetHeaderLen`、`GetTailerLen`、`SetHeaderInfo`、`SetTailerInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seq_`](../../../samples/iOS/iOSDemo/PublicComponentV2/log_crypt.h#L60)|`uint16_t`|`LogCrypt` 的成员，承载 `uint16_t`|4798|

## 4799 · [`samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc)

iOS 接入 / iOS 聊天 / 回调与封包。上游：—。下游：`arpa/inet.h`、`2732`、`2990`、`3488`、`3578`、`4800`。

### [`__STNetMsgXpHeader`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc#L38) · struct_specifier

iOS 接入 / iOS 聊天 / 回调与封包 · `__STNetMsgXpHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`head_length`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc#L39)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4799|
|[`client_version`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc#L40)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4799|
|[`cmdid`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc#L41)|`uint32_t`|命令号|4799|
|[`seq`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc#L42)|`uint32_t`|帧序号|4799|
|[`body_length`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc#L43)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4799|

## 4800 · [`samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h) †

iOS 接入 / iOS 聊天 / 回调与封包。上游：`4799`。下游：`functional`、`stdint.h`、`stdlib.h`。

### [`longlink_tracker`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L45) · class_specifier

iOS 接入 / iOS 聊天 / 回调与封包 · `longlink_tracker`；代表操作：`~longlink_tracker`。

### [`LongLinkEncoder`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L53) · class_specifier

iOS 接入 / iOS 聊天 / 回调与封包 · `LongLinkEncoder`；代表操作：`LongLinkEncoder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`longlink_pack`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L64)|`std::function<void (uint32_t _cmdid, uint32_t _seq, const AutoBuffer& _body, const AutoBuffer&`|`LongLinkEncoder` 的成员，承载 `std::function<void (uint32_t _cmdid, uint32_t _seq, const AutoBuffer& _body, const AutoBuffer&`|4800|
|[`longlink_unpack`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L75)|`std::function<int (const AutoBuffer& _packed, uint32_t& _cmdid, uint32_t& _seq, size_t& _packag`|`LongLinkEncoder` 的成员，承载 `std::function<int (const AutoBuffer& _packed, uint32_t& _cmdid, uint32_t& _seq, size_t& _packag`|4800|
|[`longlink_noop_cmdid`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L78)|`std::function<uint32_t ()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t ()>`|4800|
|[`longlink_noop_isresp`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L79)|`std::function<bool (uint32_t _taskid, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _b`|`LongLinkEncoder` 的成员，承载 `std::function<bool (uint32_t _taskid, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _b`|4800|
|[`signal_keep_cmdid`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L80)|`std::function<uint32_t ()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t ()>`|4800|
|[`longlink_noop_req_body`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L81)|`std::function<void (AutoBuffer& _body, AutoBuffer& _extend)>`|`LongLinkEncoder` 的成员，承载 `std::function<void (AutoBuffer& _body, AutoBuffer& _extend)>`|4800|
|[`longlink_noop_resp_body`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L82)|`std::function<void (const AutoBuffer& _body, const AutoBuffer& _extend)>`|`LongLinkEncoder` 的成员，承载 `std::function<void (const AutoBuffer& _body, const AutoBuffer& _extend)>`|4800|
|[`longlink_noop_interval`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L83)|`std::function<uint32_t ()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t ()>`|4800|
|[`longlink_complexconnect_need_verify`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L84)|`std::function<bool ()>`|`LongLinkEncoder` 的成员，承载 `std::function<bool ()>`|4800|
|[`longlink_ispush`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L89)|`std::function<bool (uint32_t _cmdid, uint32_t _taskid, const AutoBuffer& _body, const AutoBuffe`|`LongLinkEncoder` 的成员，承载 `std::function<bool (uint32_t _cmdid, uint32_t _taskid, const AutoBuffer& _body, const AutoBuffe`|4800|
|[`longlink_identify_isresp`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h#L90)|`std::function<bool (uint32_t _sent_seq, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer&`|`LongLinkEncoder` 的成员，承载 `std::function<bool (uint32_t _sent_seq, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer&`|4800|

## 4802 · [`samples/iOS/iOSDemo/PublicComponentV2/shortlink_packer.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/shortlink_packer.h) †

iOS 接入 / iOS 聊天 / 回调与封包。上游：`4801`。下游：`map`、`string`。

### [`shortlink_tracker`](../../../samples/iOS/iOSDemo/PublicComponentV2/shortlink_packer.h#L30) · class_specifier

iOS 接入 / iOS 聊天 / 回调与封包 · `shortlink_tracker`；代表操作：`~shortlink_tracker`。

## 4803 · [`samples/iOS/iOSDemo/PublicComponentV2/stn_callback.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/stn_callback.h)

iOS 接入 / iOS 聊天 / 回调与封包。上游：`4804`。下游：`NetworkService.h`、`3492`。

### [`StnCallBack`](../../../samples/iOS/iOSDemo/PublicComponentV2/stn_callback.h#L31) · class_specifier

iOS 接入 / iOS 聊天 / 回调与封包 · `StnCallBack`；基类 / 接口：`: public Callback`；代表操作：`StnCallBack`、`~StnCallBack`、`Release`、`MakesureAuthed`、`TrafficData`、`OnNewDns`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Instance`](../../../samples/iOS/iOSDemo/PublicComponentV2/stn_callback.h#L40)|`StnCallBack*`|`StnCallBack` 的成员，承载 `StnCallBack*`|4803|
|[`instance_`](../../../samples/iOS/iOSDemo/PublicComponentV2/stn_callback.h#L70)|`StnCallBack*`|`StnCallBack` 的成员，承载 `StnCallBack*`|4803|

## 4806 · [`samples/iOS/iOSDemo/PushNotifyDelegate.h`](../../../samples/iOS/iOSDemo/PushNotifyDelegate.h)

iOS 接入 / iOS 聊天。上游：—。下游：—。

### [`PushNotifyDelegate`](../../../samples/iOS/iOSDemo/PushNotifyDelegate.h#L12) · protocol_declaration

iOS 接入 / iOS 聊天 · `PushNotifyDelegate`；代表操作：`notifyPushMessage`。

## 4809 · [`samples/iOS/iOSDemo/iOSDemo/AppDelegate.h`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4810`、`4820`、`4828`、`4830`、`4831`。下游：`UIKit/UIKit.h`。

### [`AppDelegate`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.h#L23) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `AppDelegate`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`username`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.h#L27)|`@property (nonatomic, copy) NSString *username;`|`AppDelegate` 的成员，承载 `@property (nonatomic, copy) NSString *username;`|4809|

## 4810 · [`samples/iOS/iOSDemo/iOSDemo/AppDelegate.mm`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.mm)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`NetworkService.h`、`NetworkStatus.h`、`3518`、`4809`、`4825`。

### [`AppDelegate`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.mm#L29) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `AppDelegate`；代表操作：—。

### [`AppDelegate`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.mm#L33) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `AppDelegate`；代表操作：`application`、`applicationWillResignActive`、`applicationDidEnterBackground`、`applicationWillEnterForeground`、`applicationDidBecomeActive`、`applicationWillTerminate`。

## 4816 · [`samples/iOS/iOSDemo/iOSDemo/DemoEntryController.h`](../../../samples/iOS/iOSDemo/iOSDemo/DemoEntryController.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4817`。下游：`UIKit/UIKit.h`。

### [`DemoEntryController`](../../../samples/iOS/iOSDemo/iOSDemo/DemoEntryController.h#L23) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `DemoEntryController`；代表操作：—。

## 4817 · [`samples/iOS/iOSDemo/iOSDemo/DemoEntryController.m`](../../../samples/iOS/iOSDemo/iOSDemo/DemoEntryController.m)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`4816`。

### [`DemoEntryController`](../../../samples/iOS/iOSDemo/iOSDemo/DemoEntryController.m#L23) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `DemoEntryController`；代表操作：—。

### [`DemoEntryController`](../../../samples/iOS/iOSDemo/iOSDemo/DemoEntryController.m#L27) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `DemoEntryController`；代表操作：`viewDidLoad`、`didReceiveMemoryWarning`。

## 4819 · [`samples/iOS/iOSDemo/iOSDemo/LoginViewController.h`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4820`、`4828`。下游：`UIKit/UIKit.h`。

### [`LoginViewController`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.h#L22) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `LoginViewController`；代表操作：—。

## 4820 · [`samples/iOS/iOSDemo/iOSDemo/LoginViewController.m`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.m)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`4809`、`4819`。

### [`LoginViewController`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.m#L23) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `LoginViewController`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nameTextField`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.m#L24)|`@property (nonatomic, weak) IBOutlet UITextField *nameTextField;`|`LoginViewController` 的成员，承载 `@property (nonatomic, weak) IBOutlet UITextField *nameTextField;`|4820|

### [`LoginViewController`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.m#L28) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `LoginViewController`；代表操作：`viewDidLoad`、`textFieldShouldReturn`。

## 4821 · [`samples/iOS/iOSDemo/iOSDemo/MessageItemsController.h`](../../../samples/iOS/iOSDemo/iOSDemo/MessageItemsController.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4822`。下游：`Main.pbobjc.h`、`UIKit/UIKit.h`、`UINotifyDelegate.h`。

### [`MessageItemsController`](../../../samples/iOS/iOSDemo/iOSDemo/MessageItemsController.h#L27) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `MessageItemsController`；代表操作：—。

## 4822 · [`samples/iOS/iOSDemo/iOSDemo/MessageItemsController.m`](../../../samples/iOS/iOSDemo/iOSDemo/MessageItemsController.m)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`CGITask.h`、`CommandID.h`、`LogUtil.h`、`NetworkService.h`、`4821`、`4829`。

### [`MessageItemsController`](../../../samples/iOS/iOSDemo/iOSDemo/MessageItemsController.m#L30) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `MessageItemsController`；代表操作：—。

### [`MessageItemsController`](../../../samples/iOS/iOSDemo/iOSDemo/MessageItemsController.m#L34) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `MessageItemsController`；代表操作：`loadView`、`viewDidLoad`、`didReceiveMemoryWarning`、`numberOfSectionsInTableView`、`tableView`、`requestSendData`。

## 4823 · [`samples/iOS/iOSDemo/iOSDemo/MessagesController.h`](../../../samples/iOS/iOSDemo/iOSDemo/MessagesController.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4824`。下游：`UIKit/UIKit.h`。

### [`MessagesController`](../../../samples/iOS/iOSDemo/iOSDemo/MessagesController.h#L23) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `MessagesController`；代表操作：—。

## 4824 · [`samples/iOS/iOSDemo/iOSDemo/MessagesController.m`](../../../samples/iOS/iOSDemo/iOSDemo/MessagesController.m)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`4823`。

### [`MessagesController`](../../../samples/iOS/iOSDemo/iOSDemo/MessagesController.m#L23) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `MessagesController`；代表操作：—。

### [`MessagesController`](../../../samples/iOS/iOSDemo/iOSDemo/MessagesController.m#L27) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `MessagesController`；代表操作：`viewDidLoad`、`didReceiveMemoryWarning`。

## 4825 · [`samples/iOS/iOSDemo/iOSDemo/NetworkEvent.h`](../../../samples/iOS/iOSDemo/iOSDemo/NetworkEvent.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4810`、`4826`。下游：`Foundation/Foundation.h`、`NetworkDelegate.h`。

### [`NetworkEvent`](../../../samples/iOS/iOSDemo/iOSDemo/NetworkEvent.h#L29) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `NetworkEvent`；代表操作：—。

## 4826 · [`samples/iOS/iOSDemo/iOSDemo/NetworkEvent.m`](../../../samples/iOS/iOSDemo/iOSDemo/NetworkEvent.m)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`CGITask.h`、`LogUtil.h`、`4825`。

### [`NetworkEvent`](../../../samples/iOS/iOSDemo/iOSDemo/NetworkEvent.m#L26) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `NetworkEvent`；代表操作：`addPushObserver`、`addObserver`、`addCGITasks`、`init`、`isAuthed`、`OnNewDns`。

## 4827 · [`samples/iOS/iOSDemo/iOSDemo/PingServerController.h`](../../../samples/iOS/iOSDemo/iOSDemo/PingServerController.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4828`。下游：`Main.pbobjc.h`、`UIKit/UIKit.h`、`UINotifyDelegate.h`。

### [`PingServerController`](../../../samples/iOS/iOSDemo/iOSDemo/PingServerController.h#L27) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `PingServerController`；代表操作：—。

## 4828 · [`samples/iOS/iOSDemo/iOSDemo/PingServerController.m`](../../../samples/iOS/iOSDemo/iOSDemo/PingServerController.m)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`CGITask.h`、`CommandID.h`、`LogUtil.h`、`NetworkService.h`、`4809`、`4819`、`4827`。

### [`PingServerController`](../../../samples/iOS/iOSDemo/iOSDemo/PingServerController.m#L31) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `PingServerController`；代表操作：—。

### [`PingServerController`](../../../samples/iOS/iOSDemo/iOSDemo/PingServerController.m#L35) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `PingServerController`；代表操作：`viewDidLoad`、`username`、`onButtonClick`、`requestSendData`、`onPostDecode`、`onTaskEnd`。

## 4829 · [`samples/iOS/iOSDemo/iOSDemo/TopicViewController.h`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.h)

iOS 接入 / iOS 聊天 / 应用界面。上游：`4822`、`4830`。下游：`Main.pbobjc.h`、`PushNotifyDelegate.h`、`UIKit/UIKit.h`、`UINotifyDelegate.h`。

### [`TopicViewController`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.h#L26) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `TopicViewController`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`conversation`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.h#L27)|`@property (nonatomic, strong) Conversation *conversation;`|`TopicViewController` 的成员，承载 `@property (nonatomic, strong) Conversation *conversation;`|4829|
|[`textField`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.h#L28)|`@property (weak, nonatomic) IBOutlet UITextField *textField;`|`TopicViewController` 的成员，承载 `@property (weak, nonatomic) IBOutlet UITextField *textField;`|4829|
|[`tableView`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.h#L29)|`@property (weak, nonatomic) IBOutlet UITableView *tableView;`|`TopicViewController` 的成员，承载 `@property (weak, nonatomic) IBOutlet UITableView *tableView;`|4829|

## 4830 · [`samples/iOS/iOSDemo/iOSDemo/TopicViewController.m`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.m)

iOS 接入 / iOS 聊天 / 应用界面。上游：—。下游：`CGITask.h`、`Chat.pbobjc.h`、`CommandID.h`、`LogUtil.h`、`Messagepush.pbobjc.h`、`NetworkService.h`、`4809`、`4815`、`4829`。

### [`TopicViewController`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.m#L36) · class_interface

iOS 接入 / iOS 聊天 / 应用界面 · `TopicViewController`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`messages`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.m#L37)|`@property (nonatomic, strong) NSMutableArray *messages;`|`TopicViewController` 的成员，承载 `@property (nonatomic, strong) NSMutableArray *messages;`|4830|

### [`TopicViewController`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.m#L40) · class_implementation

iOS 接入 / iOS 聊天 / 应用界面 · `TopicViewController`；代表操作：`viewDidLoad`、`username`、`textFieldShouldReturn`、`requestSendData`、`onPostDecode`、`sendMessage`。

## 4833 · [`samples/iOS/iOSDemo/iOSDemoTests/iOSDemoTests.m`](../../../samples/iOS/iOSDemo/iOSDemoTests/iOSDemoTests.m)

iOS 接入 / iOS 聊天 / iOSDemoTests。上游：—。下游：`XCTest/XCTest.h`。

### [`iOSDemoTests`](../../../samples/iOS/iOSDemo/iOSDemoTests/iOSDemoTests.m#L23) · class_interface

iOS 接入 / iOS 聊天 / iOSDemoTests · `iOSDemoTests`；代表操作：—。

### [`iOSDemoTests`](../../../samples/iOS/iOSDemo/iOSDemoTests/iOSDemoTests.m#L27) · class_implementation

iOS 接入 / iOS 聊天 / iOSDemoTests · `iOSDemoTests`；代表操作：`setUp`、`tearDown`、`testExample`、`testPerformanceExample`。

## 4835 · [`samples/iOS/iOSDemo/iOSDemoUITests/iOSDemoUITests.m`](../../../samples/iOS/iOSDemo/iOSDemoUITests/iOSDemoUITests.m)

iOS 接入 / iOS 聊天 / iOSDemoUITests。上游：—。下游：`XCTest/XCTest.h`。

### [`iOSDemoUITests`](../../../samples/iOS/iOSDemo/iOSDemoUITests/iOSDemoUITests.m#L23) · class_interface

iOS 接入 / iOS 聊天 / iOSDemoUITests · `iOSDemoUITests`；代表操作：—。

### [`iOSDemoUITests`](../../../samples/iOS/iOSDemo/iOSDemoUITests/iOSDemoUITests.m#L27) · class_implementation

iOS 接入 / iOS 聊天 / iOSDemoUITests · `iOSDemoUITests`；代表操作：`setUp`、`tearDown`、`testExample`。

## 4838 · [`samples/iOS/iOSDemoXlog/PublicComponentV2/log_crypt.h`](../../../samples/iOS/iOSDemoXlog/PublicComponentV2/log_crypt.h)

iOS 接入 / Objective-C 日志 / 回调与封包。上游：—。下游：`2732`、`stdint.h`、`string`。

### [`LogCrypt`](../../../samples/iOS/iOSDemoXlog/PublicComponentV2/log_crypt.h#L30) · class_specifier

iOS 接入 / Objective-C 日志 / 回调与封包 · `LogCrypt`；代表操作：`LogCrypt`、`~LogCrypt`、`GetHeaderLen`、`GetTailerLen`、`SetHeaderInfo`、`SetTailerInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seq_`](../../../samples/iOS/iOSDemoXlog/PublicComponentV2/log_crypt.h#L60)|`uint16_t`|`LogCrypt` 的成员，承载 `uint16_t`|4838|

## 4839 · [`samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.h`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.h)

iOS 接入 / Objective-C 日志 / 应用界面。上游：`4840`、`4849`。下游：`UIKit/UIKit.h`。

### [`AppDelegate`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.h#L23) · class_interface

iOS 接入 / Objective-C 日志 / 应用界面 · `AppDelegate`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`window`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.h#L25)|`@property (nonatomic, strong) UIWindow *window;`|`AppDelegate` 的成员，承载 `@property (nonatomic, strong) UIWindow *window;`|4839|

## 4840 · [`samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.mm`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.mm) †

iOS 接入 / Objective-C 日志 / 应用界面。上游：—。下游：`3518`、`3578`、`4839`、`4841`。

### [`AppDelegate`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.mm#L27) · class_interface

iOS 接入 / Objective-C 日志 / 应用界面 · `AppDelegate`；代表操作：—。

### [`AppDelegate`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.mm#L31) · class_implementation

iOS 接入 / Objective-C 日志 / 应用界面 · `AppDelegate`；代表操作：`RandStr`、`GetCurrentTime`、`application`、`applicationWillResignActive`、`applicationDidEnterBackground`、`applicationWillEnterForeground`。

## 4841 · [`samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.h`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.h)

iOS 接入 / Objective-C 日志 / 应用界面。上游：`4840`、`4842`。下游：`Foundation/Foundation.h`。

### [`AppSetupManager`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.h#L26) · class_interface

iOS 接入 / Objective-C 日志 / 应用界面 · `AppSetupManager`；代表操作：`shareInstance`、`setupApp`、`setupPublicCompenont`。

## 4842 · [`samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.mm`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.mm)

iOS 接入 / Objective-C 日志 / 应用界面。上游：—。下游：`3518`、`3578`、`4841`。

### [`AppSetupManager`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.mm#L27) · class_interface

iOS 接入 / Objective-C 日志 / 应用界面 · `AppSetupManager`；代表操作：—。

### [`AppSetupManager`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.mm#L31) · class_implementation

iOS 接入 / Objective-C 日志 / 应用界面 · `AppSetupManager`；代表操作：`shareInstance`、`setupApp`、`setupPublicCompenont`、`testDownload`。

## 4847 · [`samples/iOS/iOSDemoXlog/iOSDemo/ViewController.h`](../../../samples/iOS/iOSDemoXlog/iOSDemo/ViewController.h)

iOS 接入 / Objective-C 日志 / 应用界面。上游：`4848`。下游：`UIKit/UIKit.h`。

### [`ViewController`](../../../samples/iOS/iOSDemoXlog/iOSDemo/ViewController.h#L23) · class_interface

iOS 接入 / Objective-C 日志 / 应用界面 · `ViewController`；代表操作：—。

## 4848 · [`samples/iOS/iOSDemoXlog/iOSDemo/ViewController.m`](../../../samples/iOS/iOSDemoXlog/iOSDemo/ViewController.m)

iOS 接入 / Objective-C 日志 / 应用界面。上游：—。下游：`4847`。

### [`ViewController`](../../../samples/iOS/iOSDemoXlog/iOSDemo/ViewController.m#L23) · class_interface

iOS 接入 / Objective-C 日志 / 应用界面 · `ViewController`；代表操作：—。

### [`ViewController`](../../../samples/iOS/iOSDemoXlog/iOSDemo/ViewController.m#L27) · class_implementation

iOS 接入 / Objective-C 日志 / 应用界面 · `ViewController`；代表操作：`viewDidLoad`、`didReceiveMemoryWarning`。

## 4851 · [`samples/iOS/iOSDemoXlog/iOSDemoTests/iOSDemoTests.m`](../../../samples/iOS/iOSDemoXlog/iOSDemoTests/iOSDemoTests.m)

iOS 接入 / Objective-C 日志 / iOSDemoTests。上游：—。下游：`XCTest/XCTest.h`。

### [`iOSDemoTests`](../../../samples/iOS/iOSDemoXlog/iOSDemoTests/iOSDemoTests.m#L23) · class_interface

iOS 接入 / Objective-C 日志 / iOSDemoTests · `iOSDemoTests`；代表操作：—。

### [`iOSDemoTests`](../../../samples/iOS/iOSDemoXlog/iOSDemoTests/iOSDemoTests.m#L27) · class_implementation

iOS 接入 / Objective-C 日志 / iOSDemoTests · `iOSDemoTests`；代表操作：`setUp`、`tearDown`、`testExample`、`testPerformanceExample`。

## 4853 · [`samples/iOS/iOSDemoXlog/iOSDemoUITests/iOSDemoUITests.m`](../../../samples/iOS/iOSDemoXlog/iOSDemoUITests/iOSDemoUITests.m)

iOS 接入 / Objective-C 日志 / iOSDemoUITests。上游：—。下游：`XCTest/XCTest.h`。

### [`iOSDemoUITests`](../../../samples/iOS/iOSDemoXlog/iOSDemoUITests/iOSDemoUITests.m#L23) · class_interface

iOS 接入 / Objective-C 日志 / iOSDemoUITests · `iOSDemoUITests`；代表操作：—。

### [`iOSDemoUITests`](../../../samples/iOS/iOSDemoXlog/iOSDemoUITests/iOSDemoUITests.m#L27) · class_implementation

iOS 接入 / Objective-C 日志 / iOSDemoUITests · `iOSDemoUITests`；代表操作：`setUp`、`tearDown`、`testExample`。
