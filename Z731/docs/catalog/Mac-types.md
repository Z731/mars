# Mac · 类型和成员对照

[分卷索引](index.md) · [文件依赖](Mac-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 4037 · [`samples/Mac/Bussiness/CGITask.h`](../../../samples/Mac/Bussiness/CGITask.h)

macOS 样例 / 业务代理与任务。上游：`4038`、`4042`。下游：`Foundation/Foundation.h`。

### [`CGITask`](../../../samples/Mac/Bussiness/CGITask.h#L29) · class_interface

macOS 样例 / 业务代理与任务 · `CGITask`；代表操作：`init`、`initAll`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`taskid`](../../../samples/Mac/Bussiness/CGITask.h#L35)|`@property(nonatomic) uint32_t taskid;`|任务编号|4037|
|[`channel_select`](../../../samples/Mac/Bussiness/CGITask.h#L36)|`@property(nonatomic) ChannelType channel_select;`|通道选择|4037|
|[`cmdid`](../../../samples/Mac/Bussiness/CGITask.h#L37)|`@property(nonatomic) uint32_t cmdid;`|命令号|4037|
|[`cgi`](../../../samples/Mac/Bussiness/CGITask.h#L38)|`@property(nonatomic, copy) NSString *cgi;`|请求路径|4037|
|[`host`](../../../samples/Mac/Bussiness/CGITask.h#L39)|`@property(nonatomic, copy) NSString *host;`|目标主机|4037|

## 4038 · [`samples/Mac/Bussiness/CGITask.mm`](../../../samples/Mac/Bussiness/CGITask.mm)

macOS 样例 / 业务代理与任务。上游：—。下游：`4037`。

### [`CGITask`](../../../samples/Mac/Bussiness/CGITask.mm#L23) · class_implementation

macOS 样例 / 业务代理与任务 · `CGITask`；代表操作：`init`、`initAll`、`dealloc`。

## 4040 · [`samples/Mac/Bussiness/NetworkDelegate.h`](../../../samples/Mac/Bussiness/NetworkDelegate.h)

macOS 样例 / 业务代理与任务。上游：`4041`、`4042`。下游：`4045`、`4046`。

### [`匿名@25`](../../../samples/Mac/Bussiness/NetworkDelegate.h#L25) · class_declaration

macOS 样例 / 业务代理与任务 · `匿名@25`；代表操作：—。

### [`NetworkDelegate`](../../../samples/Mac/Bussiness/NetworkDelegate.h#L27) · protocol_declaration

macOS 样例 / 业务代理与任务 · `NetworkDelegate`；代表操作：`addPushObserver`、`addObserver`、`addCGITasks`、`isAuthed`、`OnNewDns`、`OnPushWithCmd`。

## 4041 · [`samples/Mac/Bussiness/NetworkService.h`](../../../samples/Mac/Bussiness/NetworkService.h)

macOS 样例 / 业务代理与任务。上游：`4042`。下游：`Foundation/Foundation.h`、`4040`、`4043`。

### [`匿名@29`](../../../samples/Mac/Bussiness/NetworkService.h#L29) · class_declaration

macOS 样例 / 业务代理与任务 · `匿名@29`；代表操作：—。

### [`匿名@30`](../../../samples/Mac/Bussiness/NetworkService.h#L30) · class_declaration

macOS 样例 / 业务代理与任务 · `匿名@30`；代表操作：—。

### [`NetworkService`](../../../samples/Mac/Bussiness/NetworkService.h#L32) · class_interface

macOS 样例 / 业务代理与任务 · `NetworkService`；代表操作：`sharedInstance`、`setCallBack`、`createMars`、`setClientVersion`、`setShortLinkDebugIP`、`setShortLinkPort`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`delegate`](../../../samples/Mac/Bussiness/NetworkService.h#L34)|`@property(nonatomic, strong) id<NetworkDelegate> delegate;`|`NetworkService` 的成员，承载 `@property(nonatomic, strong) id<NetworkDelegate> delegate;`|4041|

## 4042 · [`samples/Mac/Bussiness/NetworkService.mm`](../../../samples/Mac/Bussiness/NetworkService.mm) †

macOS 样例 / 业务代理与任务。上游：—。下游：`SystemConfiguration/SCNetworkReachability.h`、`app_callback.h`、`0017`、`0030`、`3518`、`3578`、`mars/xlog/xloggerbase.h`、`4037`、`4040`、`4041`、`stn_callback.h`、`stnproto_logic.h`。

### [`NetworkService`](../../../samples/Mac/Bussiness/NetworkService.mm#L41) · class_interface

macOS 样例 / 业务代理与任务 · `NetworkService`；代表操作：—。

### [`NetworkService`](../../../samples/Mac/Bussiness/NetworkService.mm#L45) · class_implementation

macOS 样例 / 业务代理与任务 · `NetworkService`；代表操作：`sharedInstance`、`dealloc`、`setCallBack`、`createMars`、`setClientVersion`、`setShortLinkDebugIP`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sharedSingleton`](../../../samples/Mac/Bussiness/NetworkService.mm#L47)|`NetworkService`|`NetworkService` 的成员，承载 `NetworkService`|4042|

## 4043 · [`samples/Mac/Bussiness/NetworkStatus.h`](../../../samples/Mac/Bussiness/NetworkStatus.h)

macOS 样例 / 业务代理与任务。上游：`4041`、`4044`。下游：`Foundation/Foundation.h`。

### [`NetworkStatusDelegate`](../../../samples/Mac/Bussiness/NetworkStatus.h#L23) · protocol_declaration

macOS 样例 / 业务代理与任务 · `NetworkStatusDelegate`；代表操作：`ReachabilityChange`。

### [`NetworkStatus`](../../../samples/Mac/Bussiness/NetworkStatus.h#L29) · class_interface

macOS 样例 / 业务代理与任务 · `NetworkStatus`；代表操作：`sharedInstance`、`Start`、`Stop`、`ChangeReach`。

## 4044 · [`samples/Mac/Bussiness/NetworkStatus.m`](../../../samples/Mac/Bussiness/NetworkStatus.m)

macOS 样例 / 业务代理与任务。上游：—。下游：`Foundation/Foundation.h`、`SystemConfiguration/CaptiveNetwork.h`、`SystemConfiguration/SCNetworkReachability.h`、`netinet/in.h`、`4043`。

### [`NetworkStatus`](../../../samples/Mac/Bussiness/NetworkStatus.m#L39) · class_implementation

macOS 样例 / 业务代理与任务 · `NetworkStatus`；代表操作：`sharedInstance`、`Start`、`Stop`、`ChangeReach`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sharedSingleton`](../../../samples/Mac/Bussiness/NetworkStatus.m#L41)|`NetworkStatus`|`NetworkStatus` 的成员，承载 `NetworkStatus`|4044|

## 4045 · [`samples/Mac/Bussiness/PushNotifyDelegate.h`](../../../samples/Mac/Bussiness/PushNotifyDelegate.h)

macOS 样例 / 业务代理与任务。上游：`4040`、`4065`、`4069`。下游：—。

### [`PushNotifyDelegate`](../../../samples/Mac/Bussiness/PushNotifyDelegate.h#L12) · protocol_declaration

macOS 样例 / 业务代理与任务 · `PushNotifyDelegate`；代表操作：`notifyPushMessage`。

## 4046 · [`samples/Mac/Bussiness/UINotifyDelegate.h`](../../../samples/Mac/Bussiness/UINotifyDelegate.h)

macOS 样例 / 业务代理与任务。上游：`4040`。下游：—。

### [`UINotifyDelegate`](../../../samples/Mac/Bussiness/UINotifyDelegate.h#L24) · protocol_declaration

macOS 样例 / 业务代理与任务 · `UINotifyDelegate`；代表操作：`requestSendData`、`onPostDecode`、`onTaskEnd`。

## 4047 · [`samples/Mac/Component/LogHelper.h`](../../../samples/Mac/Component/LogHelper.h)

macOS 样例 / 辅助组件。上游：`4048`、`4049`。下游：`Foundation/Foundation.h`、`mars/xlog/xloggerbase.h`。

### [`LogHelper`](../../../samples/Mac/Component/LogHelper.h#L25) · class_interface

macOS 样例 / 辅助组件 · `LogHelper`；代表操作：`logWithLevel`、`shouldLog`。

## 4048 · [`samples/Mac/Component/LogHelper.mm`](../../../samples/Mac/Component/LogHelper.mm)

macOS 样例 / 辅助组件。上游：—。下游：`3578`、`4047`。

### [`LogHelper`](../../../samples/Mac/Component/LogHelper.mm#L27) · class_implementation

macOS 样例 / 辅助组件 · `LogHelper`；代表操作：`logWithLevel`、`shouldLog`。

## 4049 · [`samples/Mac/Component/LogUtil.h`](../../../samples/Mac/Component/LogUtil.h)

macOS 样例 / 辅助组件。上游：`4050`。下游：`Foundation/Foundation.h`、`4047`。

### [`LogUtil`](../../../samples/Mac/Component/LogUtil.h#L25) · class_interface

macOS 样例 / 辅助组件 · `LogUtil`；代表操作：—。

## 4050 · [`samples/Mac/Component/LogUtil.m`](../../../samples/Mac/Component/LogUtil.m)

macOS 样例 / 辅助组件。上游：—。下游：`4049`。

### [`LogUtil`](../../../samples/Mac/Component/LogUtil.m#L23) · class_implementation

macOS 样例 / 辅助组件 · `LogUtil`；代表操作：—。

## 4051 · [`samples/Mac/CoreUI/AppDelegate.h`](../../../samples/Mac/CoreUI/AppDelegate.h)

macOS 样例 / 窗口和控制器。上游：`4052`、`4071`。下游：`Cocoa/Cocoa.h`。

### [`AppDelegate`](../../../samples/Mac/CoreUI/AppDelegate.h#L23) · class_interface

macOS 样例 / 窗口和控制器 · `AppDelegate`；代表操作：—。

## 4052 · [`samples/Mac/CoreUI/AppDelegate.mm`](../../../samples/Mac/CoreUI/AppDelegate.mm)

macOS 样例 / 窗口和控制器。上游：—。下游：`NetworkService.h`、`3518`、`4051`、`4065`。

### [`AppDelegate`](../../../samples/Mac/CoreUI/AppDelegate.mm#L28) · class_interface

macOS 样例 / 窗口和控制器 · `AppDelegate`；代表操作：—。

### [`AppDelegate`](../../../samples/Mac/CoreUI/AppDelegate.mm#L32) · class_implementation

macOS 样例 / 窗口和控制器 · `AppDelegate`；代表操作：`applicationDidFinishLaunching`、`applicationWillTerminate`。

## 4055 · [`samples/Mac/CoreUI/ContainerController.h`](../../../samples/Mac/CoreUI/ContainerController.h)

macOS 样例 / 窗口和控制器。上游：`4056`。下游：`Cocoa/Cocoa.h`。

### [`ContainerController`](../../../samples/Mac/CoreUI/ContainerController.h#L23) · class_interface

macOS 样例 / 窗口和控制器 · `ContainerController`；代表操作：—。

## 4056 · [`samples/Mac/CoreUI/ContainerController.m`](../../../samples/Mac/CoreUI/ContainerController.m)

macOS 样例 / 窗口和控制器。上游：—。下游：`4055`。

### [`ContainerController`](../../../samples/Mac/CoreUI/ContainerController.m#L23) · class_interface

macOS 样例 / 窗口和控制器 · `ContainerController`；代表操作：—。

### [`ContainerController`](../../../samples/Mac/CoreUI/ContainerController.m#L27) · class_implementation

macOS 样例 / 窗口和控制器 · `ContainerController`；代表操作：`viewDidLoad`。

## 4057 · [`samples/Mac/CoreUI/DemoEntryController.h`](../../../samples/Mac/CoreUI/DemoEntryController.h)

macOS 样例 / 窗口和控制器。上游：`4058`、`4061`、`4064`、`4070`。下游：`Cocoa/Cocoa.h`、`Main.pb.h`。

### [`DemoEntryController`](../../../samples/Mac/CoreUI/DemoEntryController.h#L24) · class_interface

macOS 样例 / 窗口和控制器 · `DemoEntryController`；代表操作：`setConversation`。

## 4058 · [`samples/Mac/CoreUI/DemoEntryController.m`](../../../samples/Mac/CoreUI/DemoEntryController.m)

macOS 样例 / 窗口和控制器。上游：—。下游：`4057`、`4060`、`4069`。

### [`DemoEntryController`](../../../samples/Mac/CoreUI/DemoEntryController.m#L25) · class_interface

macOS 样例 / 窗口和控制器 · `DemoEntryController`；代表操作：—。

### [`DemoEntryController`](../../../samples/Mac/CoreUI/DemoEntryController.m#L33) · class_implementation

macOS 样例 / 窗口和控制器 · `DemoEntryController`；代表操作：`viewDidLoad`、`prepareForSegue`、`setConversation`。

## 4060 · [`samples/Mac/CoreUI/MessagesController.h`](../../../samples/Mac/CoreUI/MessagesController.h)

macOS 样例 / 窗口和控制器。上游：`4058`、`4061`。下游：`Cocoa/Cocoa.h`、`Main.pb.h`、`NetworkDelegate.h`、`UINotifyDelegate.h`、`4062`。

### [`MessagesController`](../../../samples/Mac/CoreUI/MessagesController.h#L29) · class_interface

macOS 样例 / 窗口和控制器 · `MessagesController`；代表操作：`setHostController`、`setConversation`。

## 4061 · [`samples/Mac/CoreUI/MessagesController.m`](../../../samples/Mac/CoreUI/MessagesController.m)

macOS 样例 / 窗口和控制器。上游：—。下游：`4057`、`4060`、`4063`。

### [`MessagesController`](../../../samples/Mac/CoreUI/MessagesController.m#L24) · class_interface

macOS 样例 / 窗口和控制器 · `MessagesController`；代表操作：—。

### [`MessagesController`](../../../samples/Mac/CoreUI/MessagesController.m#L29) · class_implementation

macOS 样例 / 窗口和控制器 · `MessagesController`；代表操作：`viewDidLoad`、`findSubView`、`setHostController`、`setConversation`。

## 4062 · [`samples/Mac/CoreUI/MessagesDelegate.h`](../../../samples/Mac/CoreUI/MessagesDelegate.h)

macOS 样例 / 窗口和控制器。上游：`4060`、`4063`。下游：`Cocoa/Cocoa.h`、`Main.pb.h`。

### [`MessagesDelegate`](../../../samples/Mac/CoreUI/MessagesDelegate.h#L26) · protocol_declaration

macOS 样例 / 窗口和控制器 · `MessagesDelegate`；代表操作：`setConversation`。

## 4063 · [`samples/Mac/CoreUI/MessagesTableView.h`](../../../samples/Mac/CoreUI/MessagesTableView.h)

macOS 样例 / 窗口和控制器。上游：`4061`、`4064`。下游：`Cocoa/Cocoa.h`、`Main.pb.h`、`NetworkDelegate.h`、`UINotifyDelegate.h`、`4062`。

### [`MessagesTableView`](../../../samples/Mac/CoreUI/MessagesTableView.h#L29) · class_interface

macOS 样例 / 窗口和控制器 · `MessagesTableView`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`messagesDelegate`](../../../samples/Mac/CoreUI/MessagesTableView.h#L33)|`@property (nullable, weak) id <MessagesDelegate> messagesDelegate;`|`MessagesTableView` 的成员，承载 `@property (nullable, weak) id <MessagesDelegate> messagesDelegate;`|4063|

## 4064 · [`samples/Mac/CoreUI/MessagesTableView.m`](../../../samples/Mac/CoreUI/MessagesTableView.m)

macOS 样例 / 窗口和控制器。上游：—。下游：`CGITask.h`、`CommandID.h`、`LogUtil.h`、`NetworkService.h`、`4057`、`4063`。

### [`MessagesTableView`](../../../samples/Mac/CoreUI/MessagesTableView.m#L28) · class_interface

macOS 样例 / 窗口和控制器 · `MessagesTableView`；代表操作：—。

### [`MessagesTableView`](../../../samples/Mac/CoreUI/MessagesTableView.m#L31) · class_implementation

macOS 样例 / 窗口和控制器 · `MessagesTableView`；代表操作：`initWithCoder`、`drawRect`、`numberOfRows`、`tableView`、`tableViewSelectionDidChange`、`numberOfRowsInTableView`。

## 4065 · [`samples/Mac/CoreUI/NetworkEvent.h`](../../../samples/Mac/CoreUI/NetworkEvent.h)

macOS 样例 / 窗口和控制器。上游：`4052`、`4066`。下游：`Foundation/Foundation.h`、`NetworkDelegate.h`、`4045`。

### [`NetworkEvent`](../../../samples/Mac/CoreUI/NetworkEvent.h#L30) · class_interface

macOS 样例 / 窗口和控制器 · `NetworkEvent`；代表操作：`addPushObserver`。

## 4066 · [`samples/Mac/CoreUI/NetworkEvent.m`](../../../samples/Mac/CoreUI/NetworkEvent.m)

macOS 样例 / 窗口和控制器。上游：—。下游：`CGITask.h`、`4065`。

### [`NetworkEvent`](../../../samples/Mac/CoreUI/NetworkEvent.m#L25) · class_implementation

macOS 样例 / 窗口和控制器 · `NetworkEvent`；代表操作：`addPushObserver`、`addObserver`、`addCGITasks`、`init`、`isAuthed`、`OnNewDns`。

## 4067 · [`samples/Mac/CoreUI/PingServerController.h`](../../../samples/Mac/CoreUI/PingServerController.h)

macOS 样例 / 窗口和控制器。上游：`4068`。下游：`Cocoa/Cocoa.h`、`UINotifyDelegate.h`。

### [`PingServerController`](../../../samples/Mac/CoreUI/PingServerController.h#L25) · class_interface

macOS 样例 / 窗口和控制器 · `PingServerController`；代表操作：—。

## 4068 · [`samples/Mac/CoreUI/PingServerController.m`](../../../samples/Mac/CoreUI/PingServerController.m)

macOS 样例 / 窗口和控制器。上游：—。下游：`CGITask.h`、`CommandID.h`、`LogUtil.h`、`Main.pb.h`、`NetworkService.h`、`4067`。

### [`PingServerController`](../../../samples/Mac/CoreUI/PingServerController.m#L31) · class_interface

macOS 样例 / 窗口和控制器 · `PingServerController`；代表操作：—。

### [`PingServerController`](../../../samples/Mac/CoreUI/PingServerController.m#L35) · class_implementation

macOS 样例 / 窗口和控制器 · `PingServerController`；代表操作：`viewDidLoad`、`onButtonClick`、`requestSendData`、`onPostDecode`、`onTaskEnd`。

## 4069 · [`samples/Mac/CoreUI/TopicViewController.h`](../../../samples/Mac/CoreUI/TopicViewController.h)

macOS 样例 / 窗口和控制器。上游：`4058`、`4070`。下游：`Cocoa/Cocoa.h`、`Main.pb.h`、`UINotifyDelegate.h`、`4045`。

### [`TopicViewController`](../../../samples/Mac/CoreUI/TopicViewController.h#L27) · class_interface

macOS 样例 / 窗口和控制器 · `TopicViewController`；代表操作：`setHostController`、`setConversation`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`textField`](../../../samples/Mac/CoreUI/TopicViewController.h#L31)|`@property (weak) IBOutlet NSTextField *textField;`|`TopicViewController` 的成员，承载 `@property (weak) IBOutlet NSTextField *textField;`|4069|
|[`recvTextView`](../../../samples/Mac/CoreUI/TopicViewController.h#L32)|`@property NSTextView *recvTextView;`|`TopicViewController` 的成员，承载 `@property NSTextView *recvTextView;`|4069|

## 4070 · [`samples/Mac/CoreUI/TopicViewController.m`](../../../samples/Mac/CoreUI/TopicViewController.m)

macOS 样例 / 窗口和控制器。上游：—。下游：`CGITask.h`、`Chat.pb.h`、`CommandID.h`、`Messagepush.pb.h`、`NetworkService.h`、`4057`、`4069`。

### [`TopicViewController`](../../../samples/Mac/CoreUI/TopicViewController.m#L32) · class_interface

macOS 样例 / 窗口和控制器 · `TopicViewController`；代表操作：—。

### [`TopicViewController`](../../../samples/Mac/CoreUI/TopicViewController.m#L39) · class_implementation

macOS 样例 / 窗口和控制器 · `TopicViewController`；代表操作：`dealloc`、`viewDidLoad`、`findSubView`、`requestSendData`、`onPostDecode`、`sendMessage`。

## 4074 · [`samples/Mac/Proto/Chat.pb.h`](../../../samples/Mac/Proto/Chat.pb.h) †

macOS 样例 / 消息模型。上游：`4075`。下游：`4117`。

### [`匿名@7`](../../../samples/Mac/Proto/Chat.pb.h#L7) · class_declaration

macOS 样例 / 消息模型 · `匿名@7`；代表操作：—。

### [`匿名@8`](../../../samples/Mac/Proto/Chat.pb.h#L8) · class_declaration

macOS 样例 / 消息模型 · `匿名@8`；代表操作：—。

### [`匿名@9`](../../../samples/Mac/Proto/Chat.pb.h#L9) · class_declaration

macOS 样例 / 消息模型 · `匿名@9`；代表操作：—。

### [`匿名@10`](../../../samples/Mac/Proto/Chat.pb.h#L10) · class_declaration

macOS 样例 / 消息模型 · `匿名@10`；代表操作：—。

### [`ChatRoot`](../../../samples/Mac/Proto/Chat.pb.h#L22) · class_interface

macOS 样例 / 消息模型 · `ChatRoot`；代表操作：`extensionRegistry`、`registerAllExtensions`。

### [`SendMessageRequest`](../../../samples/Mac/Proto/Chat.pb.h#L33) · class_interface

macOS 样例 / 消息模型 · `SendMessageRequest`；代表操作：`hasAccessToken`、`hasFrom`、`hasTo`、`hasText`、`hasTopic`、`defaultInstance`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`accessToken`](../../../samples/Mac/Proto/Chat.pb.h#L51)|`@property (readonly, strong) NSString* accessToken;`|`SendMessageRequest` 的成员，承载 `@property (readonly, strong) NSString* accessToken;`|4074|
|[`pb_from`](../../../samples/Mac/Proto/Chat.pb.h#L52)|`@property (readonly, strong) NSString* pb_from;`|`SendMessageRequest` 的成员，承载 `@property (readonly, strong) NSString* pb_from;`|4074|
|[`to`](../../../samples/Mac/Proto/Chat.pb.h#L53)|`@property (readonly, strong) NSString* to;`|目标|4074|
|[`text`](../../../samples/Mac/Proto/Chat.pb.h#L54)|`@property (readonly, strong) NSString* text;`|消息文本|4074|
|[`topic`](../../../samples/Mac/Proto/Chat.pb.h#L55)|`@property (readonly, strong) NSString* topic;`|话题标识|4074|

### [`SendMessageRequestBuilder`](../../../samples/Mac/Proto/Chat.pb.h#L75) · class_interface

macOS 样例 / 消息模型 · `SendMessageRequestBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`SendMessageResponse`](../../../samples/Mac/Proto/Chat.pb.h#L123) · class_interface

macOS 样例 / 消息模型 · `SendMessageResponse`；代表操作：`hasErrCode`、`hasErrMsg`、`hasFrom`、`hasText`、`hasTopic`、`defaultInstance`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`errCode`](../../../samples/Mac/Proto/Chat.pb.h#L141)|`@property (readonly) SInt32 errCode;`|`SendMessageResponse` 的成员，承载 `@property (readonly) SInt32 errCode;`|4074|
|[`errMsg`](../../../samples/Mac/Proto/Chat.pb.h#L142)|`@property (readonly, strong) NSString* errMsg;`|`SendMessageResponse` 的成员，承载 `@property (readonly, strong) NSString* errMsg;`|4074|
|[`pb_from`](../../../samples/Mac/Proto/Chat.pb.h#L143)|`@property (readonly, strong) NSString* pb_from;`|`SendMessageResponse` 的成员，承载 `@property (readonly, strong) NSString* pb_from;`|4074|
|[`text`](../../../samples/Mac/Proto/Chat.pb.h#L144)|`@property (readonly, strong) NSString* text;`|消息文本|4074|
|[`topic`](../../../samples/Mac/Proto/Chat.pb.h#L145)|`@property (readonly, strong) NSString* topic;`|话题标识|4074|

### [`SendMessageResponseBuilder`](../../../samples/Mac/Proto/Chat.pb.h#L165) · class_interface

macOS 样例 / 消息模型 · `SendMessageResponseBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

## 4075 · [`samples/Mac/Proto/Chat.pb.m`](../../../samples/Mac/Proto/Chat.pb.m)

macOS 样例 / 消息模型。上游：—。下游：`4074`。

### [`ChatRoot`](../../../samples/Mac/Proto/Chat.pb.m#L6) · class_implementation

macOS 样例 / 消息模型 · `ChatRoot`；代表操作：`extensionRegistry`、`initialize`、`registerAllExtensions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`extensionRegistry`](../../../samples/Mac/Proto/Chat.pb.m#L7)|`PBExtensionRegistry`|`ChatRoot` 的成员，承载 `PBExtensionRegistry`|4075|

### [`SendMessageRequest`](../../../samples/Mac/Proto/Chat.pb.m#L23) · class_interface

macOS 样例 / 消息模型 · `SendMessageRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`accessToken`](../../../samples/Mac/Proto/Chat.pb.m#L24)|`@property (strong) NSString* accessToken;`|`SendMessageRequest` 的成员，承载 `@property (strong) NSString* accessToken;`|4075|
|[`pb_from`](../../../samples/Mac/Proto/Chat.pb.m#L25)|`@property (strong) NSString* pb_from;`|`SendMessageRequest` 的成员，承载 `@property (strong) NSString* pb_from;`|4075|
|[`to`](../../../samples/Mac/Proto/Chat.pb.m#L26)|`@property (strong) NSString* to;`|目标|4075|
|[`text`](../../../samples/Mac/Proto/Chat.pb.m#L27)|`@property (strong) NSString* text;`|消息文本|4075|
|[`topic`](../../../samples/Mac/Proto/Chat.pb.m#L28)|`@property (strong) NSString* topic;`|话题标识|4075|

### [`SendMessageRequest`](../../../samples/Mac/Proto/Chat.pb.m#L31) · class_implementation

macOS 样例 / 消息模型 · `SendMessageRequest`；代表操作：`hasAccessToken`、`setHasAccessToken`、`hasFrom`、`setHasFrom`、`hasTo`、`setHasTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultSendMessageRequestInstance`](../../../samples/Mac/Proto/Chat.pb.m#L78)|`SendMessageRequest`|`SendMessageRequest` 的成员，承载 `SendMessageRequest`|4075|

### [`SendMessageRequestBuilder`](../../../samples/Mac/Proto/Chat.pb.m#L261) · class_interface

macOS 样例 / 消息模型 · `SendMessageRequestBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultSendMessageRequest`](../../../samples/Mac/Proto/Chat.pb.m#L262)|`@property (strong) SendMessageRequest* resultSendMessageRequest;`|`SendMessageRequestBuilder` 的成员，承载 `@property (strong) SendMessageRequest* resultSendMessageRequest;`|4075|

### [`SendMessageRequestBuilder`](../../../samples/Mac/Proto/Chat.pb.m#L265) · class_implementation

macOS 样例 / 消息模型 · `SendMessageRequestBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`SendMessageResponse`](../../../samples/Mac/Proto/Chat.pb.m#L440) · class_interface

macOS 样例 / 消息模型 · `SendMessageResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`errCode`](../../../samples/Mac/Proto/Chat.pb.m#L441)|`@property SInt32 errCode;`|`SendMessageResponse` 的成员，承载 `@property SInt32 errCode;`|4075|
|[`errMsg`](../../../samples/Mac/Proto/Chat.pb.m#L442)|`@property (strong) NSString* errMsg;`|`SendMessageResponse` 的成员，承载 `@property (strong) NSString* errMsg;`|4075|
|[`pb_from`](../../../samples/Mac/Proto/Chat.pb.m#L443)|`@property (strong) NSString* pb_from;`|`SendMessageResponse` 的成员，承载 `@property (strong) NSString* pb_from;`|4075|
|[`text`](../../../samples/Mac/Proto/Chat.pb.m#L444)|`@property (strong) NSString* text;`|消息文本|4075|
|[`topic`](../../../samples/Mac/Proto/Chat.pb.m#L445)|`@property (strong) NSString* topic;`|话题标识|4075|

### [`SendMessageResponse`](../../../samples/Mac/Proto/Chat.pb.m#L448) · class_implementation

macOS 样例 / 消息模型 · `SendMessageResponse`；代表操作：`hasErrCode`、`setHasErrCode`、`hasErrMsg`、`setHasErrMsg`、`hasFrom`、`setHasFrom`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultSendMessageResponseInstance`](../../../samples/Mac/Proto/Chat.pb.m#L495)|`SendMessageResponse`|`SendMessageResponse` 的成员，承载 `SendMessageResponse`|4075|

### [`SendMessageResponseBuilder`](../../../samples/Mac/Proto/Chat.pb.m#L698) · class_interface

macOS 样例 / 消息模型 · `SendMessageResponseBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultSendMessageResponse`](../../../samples/Mac/Proto/Chat.pb.m#L699)|`@property (strong) SendMessageResponse* resultSendMessageResponse;`|`SendMessageResponseBuilder` 的成员，承载 `@property (strong) SendMessageResponse* resultSendMessageResponse;`|4075|

### [`SendMessageResponseBuilder`](../../../samples/Mac/Proto/Chat.pb.m#L702) · class_implementation

macOS 样例 / 消息模型 · `SendMessageResponseBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

## 4076 · [`samples/Mac/Proto/Main.pb.h`](../../../samples/Mac/Proto/Main.pb.h) †

macOS 样例 / 消息模型。上游：`4077`。下游：`4117`。

### [`匿名@7`](../../../samples/Mac/Proto/Main.pb.h#L7) · class_declaration

macOS 样例 / 消息模型 · `匿名@7`；代表操作：—。

### [`匿名@8`](../../../samples/Mac/Proto/Main.pb.h#L8) · class_declaration

macOS 样例 / 消息模型 · `匿名@8`；代表操作：—。

### [`匿名@9`](../../../samples/Mac/Proto/Main.pb.h#L9) · class_declaration

macOS 样例 / 消息模型 · `匿名@9`；代表操作：—。

### [`匿名@10`](../../../samples/Mac/Proto/Main.pb.h#L10) · class_declaration

macOS 样例 / 消息模型 · `匿名@10`；代表操作：—。

### [`匿名@11`](../../../samples/Mac/Proto/Main.pb.h#L11) · class_declaration

macOS 样例 / 消息模型 · `匿名@11`；代表操作：—。

### [`匿名@12`](../../../samples/Mac/Proto/Main.pb.h#L12) · class_declaration

macOS 样例 / 消息模型 · `匿名@12`；代表操作：—。

### [`匿名@13`](../../../samples/Mac/Proto/Main.pb.h#L13) · class_declaration

macOS 样例 / 消息模型 · `匿名@13`；代表操作：—。

### [`匿名@14`](../../../samples/Mac/Proto/Main.pb.h#L14) · class_declaration

macOS 样例 / 消息模型 · `匿名@14`；代表操作：—。

### [`匿名@15`](../../../samples/Mac/Proto/Main.pb.h#L15) · class_declaration

macOS 样例 / 消息模型 · `匿名@15`；代表操作：—。

### [`匿名@16`](../../../samples/Mac/Proto/Main.pb.h#L16) · class_declaration

macOS 样例 / 消息模型 · `匿名@16`；代表操作：—。

### [`MainRoot`](../../../samples/Mac/Proto/Main.pb.h#L45) · class_interface

macOS 样例 / 消息模型 · `MainRoot`；代表操作：`extensionRegistry`、`registerAllExtensions`。

### [`HelloRequest`](../../../samples/Mac/Proto/Main.pb.h#L53) · class_interface

macOS 样例 / 消息模型 · `HelloRequest`；代表操作：`hasUser`、`hasText`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/Mac/Proto/Main.pb.h#L62)|`@property (readonly, strong) NSString* user;`|`HelloRequest` 的成员，承载 `@property (readonly, strong) NSString* user;`|4076|
|[`text`](../../../samples/Mac/Proto/Main.pb.h#L63)|`@property (readonly, strong) NSString* text;`|消息文本|4076|

### [`HelloRequestBuilder`](../../../samples/Mac/Proto/Main.pb.h#L83) · class_interface

macOS 样例 / 消息模型 · `HelloRequestBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`HelloResponse`](../../../samples/Mac/Proto/Main.pb.h#L113) · class_interface

macOS 样例 / 消息模型 · `HelloResponse`；代表操作：`hasRetcode`、`hasErrmsg`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/Mac/Proto/Main.pb.h#L122)|`@property (readonly) SInt32 retcode;`|返回码|4076|
|[`errmsg`](../../../samples/Mac/Proto/Main.pb.h#L123)|`@property (readonly, strong) NSString* errmsg;`|错误描述|4076|

### [`HelloResponseBuilder`](../../../samples/Mac/Proto/Main.pb.h#L143) · class_interface

macOS 样例 / 消息模型 · `HelloResponseBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`Conversation`](../../../samples/Mac/Proto/Main.pb.h#L174) · class_interface

macOS 样例 / 消息模型 · `Conversation`；代表操作：`hasTopic`、`hasNotice`、`hasName`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Mac/Proto/Main.pb.h#L186)|`@property (readonly, strong) NSString* topic;`|话题标识|4076|
|[`notice`](../../../samples/Mac/Proto/Main.pb.h#L187)|`@property (readonly, strong) NSString* notice;`|公告|4076|
|[`name`](../../../samples/Mac/Proto/Main.pb.h#L188)|`@property (readonly, strong) NSString* name;`|名称|4076|

### [`ConversationBuilder`](../../../samples/Mac/Proto/Main.pb.h#L208) · class_interface

macOS 样例 / 消息模型 · `ConversationBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`ConversationListRequest`](../../../samples/Mac/Proto/Main.pb.h#L243) · class_interface

macOS 样例 / 消息模型 · `ConversationListRequest`；代表操作：`hasAccessToken`、`hasType`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`accessToken`](../../../samples/Mac/Proto/Main.pb.h#L252)|`@property (readonly, strong) NSString* accessToken;`|`ConversationListRequest` 的成员，承载 `@property (readonly, strong) NSString* accessToken;`|4076|
|[`type`](../../../samples/Mac/Proto/Main.pb.h#L253)|`@property (readonly) SInt32 type;`|类型|4076|

### [`ConversationListRequestBuilder`](../../../samples/Mac/Proto/Main.pb.h#L273) · class_interface

macOS 样例 / 消息模型 · `ConversationListRequestBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`ConversationListResponse`](../../../samples/Mac/Proto/Main.pb.h#L302) · class_interface

macOS 样例 / 消息模型 · `ConversationListResponse`；代表操作：`listAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`、`builderWithPrototype`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list`](../../../samples/Mac/Proto/Main.pb.h#L306)|`@property (readonly, strong) NSArray<Conversation*> * list;`|集合|4076|

### [`ConversationListResponseBuilder`](../../../samples/Mac/Proto/Main.pb.h#L327) · class_interface

macOS 样例 / 消息模型 · `ConversationListResponseBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

## 4077 · [`samples/Mac/Proto/Main.pb.m`](../../../samples/Mac/Proto/Main.pb.m)

macOS 样例 / 消息模型。上游：—。下游：`4076`。

### [`MainRoot`](../../../samples/Mac/Proto/Main.pb.m#L6) · class_implementation

macOS 样例 / 消息模型 · `MainRoot`；代表操作：`extensionRegistry`、`initialize`、`registerAllExtensions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`extensionRegistry`](../../../samples/Mac/Proto/Main.pb.m#L7)|`PBExtensionRegistry`|`MainRoot` 的成员，承载 `PBExtensionRegistry`|4077|

### [`HelloRequest`](../../../samples/Mac/Proto/Main.pb.m#L61) · class_interface

macOS 样例 / 消息模型 · `HelloRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/Mac/Proto/Main.pb.m#L62)|`@property (strong) NSString* user;`|`HelloRequest` 的成员，承载 `@property (strong) NSString* user;`|4077|
|[`text`](../../../samples/Mac/Proto/Main.pb.m#L63)|`@property (strong) NSString* text;`|消息文本|4077|

### [`HelloRequest`](../../../samples/Mac/Proto/Main.pb.m#L66) · class_implementation

macOS 样例 / 消息模型 · `HelloRequest`；代表操作：`hasUser`、`setHasUser`、`hasText`、`setHasText`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultHelloRequestInstance`](../../../samples/Mac/Proto/Main.pb.m#L89)|`HelloRequest`|`HelloRequest` 的成员，承载 `HelloRequest`|4077|

### [`HelloRequestBuilder`](../../../samples/Mac/Proto/Main.pb.m#L212) · class_interface

macOS 样例 / 消息模型 · `HelloRequestBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultHelloRequest`](../../../samples/Mac/Proto/Main.pb.m#L213)|`@property (strong) HelloRequest* resultHelloRequest;`|`HelloRequestBuilder` 的成员，承载 `@property (strong) HelloRequest* resultHelloRequest;`|4077|

### [`HelloRequestBuilder`](../../../samples/Mac/Proto/Main.pb.m#L216) · class_implementation

macOS 样例 / 消息模型 · `HelloRequestBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`HelloResponse`](../../../samples/Mac/Proto/Main.pb.m#L322) · class_interface

macOS 样例 / 消息模型 · `HelloResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/Mac/Proto/Main.pb.m#L323)|`@property SInt32 retcode;`|返回码|4077|
|[`errmsg`](../../../samples/Mac/Proto/Main.pb.m#L324)|`@property (strong) NSString* errmsg;`|错误描述|4077|

### [`HelloResponse`](../../../samples/Mac/Proto/Main.pb.m#L327) · class_implementation

macOS 样例 / 消息模型 · `HelloResponse`；代表操作：`hasRetcode`、`setHasRetcode`、`hasErrmsg`、`setHasErrmsg`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultHelloResponseInstance`](../../../samples/Mac/Proto/Main.pb.m#L350)|`HelloResponse`|`HelloResponse` 的成员，承载 `HelloResponse`|4077|

### [`HelloResponseBuilder`](../../../samples/Mac/Proto/Main.pb.m#L470) · class_interface

macOS 样例 / 消息模型 · `HelloResponseBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultHelloResponse`](../../../samples/Mac/Proto/Main.pb.m#L471)|`@property (strong) HelloResponse* resultHelloResponse;`|`HelloResponseBuilder` 的成员，承载 `@property (strong) HelloResponse* resultHelloResponse;`|4077|

### [`HelloResponseBuilder`](../../../samples/Mac/Proto/Main.pb.m#L474) · class_implementation

macOS 样例 / 消息模型 · `HelloResponseBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`Conversation`](../../../samples/Mac/Proto/Main.pb.m#L580) · class_interface

macOS 样例 / 消息模型 · `Conversation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Mac/Proto/Main.pb.m#L581)|`@property (strong) NSString* topic;`|话题标识|4077|
|[`notice`](../../../samples/Mac/Proto/Main.pb.m#L582)|`@property (strong) NSString* notice;`|公告|4077|
|[`name`](../../../samples/Mac/Proto/Main.pb.m#L583)|`@property (strong) NSString* name;`|名称|4077|

### [`Conversation`](../../../samples/Mac/Proto/Main.pb.m#L586) · class_implementation

macOS 样例 / 消息模型 · `Conversation`；代表操作：`hasTopic`、`setHasTopic`、`hasNotice`、`setHasNotice`、`hasName`、`setHasName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultConversationInstance`](../../../samples/Mac/Proto/Main.pb.m#L617)|`Conversation`|`Conversation` 的成员，承载 `Conversation`|4077|

### [`ConversationBuilder`](../../../samples/Mac/Proto/Main.pb.m#L760) · class_interface

macOS 样例 / 消息模型 · `ConversationBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultConversation`](../../../samples/Mac/Proto/Main.pb.m#L761)|`@property (strong) Conversation* resultConversation;`|`ConversationBuilder` 的成员，承载 `@property (strong) Conversation* resultConversation;`|4077|

### [`ConversationBuilder`](../../../samples/Mac/Proto/Main.pb.m#L764) · class_implementation

macOS 样例 / 消息模型 · `ConversationBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`ConversationListRequest`](../../../samples/Mac/Proto/Main.pb.m#L893) · class_interface

macOS 样例 / 消息模型 · `ConversationListRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`accessToken`](../../../samples/Mac/Proto/Main.pb.m#L894)|`@property (strong) NSString* accessToken;`|`ConversationListRequest` 的成员，承载 `@property (strong) NSString* accessToken;`|4077|
|[`type`](../../../samples/Mac/Proto/Main.pb.m#L895)|`@property SInt32 type;`|类型|4077|

### [`ConversationListRequest`](../../../samples/Mac/Proto/Main.pb.m#L898) · class_implementation

macOS 样例 / 消息模型 · `ConversationListRequest`；代表操作：`hasAccessToken`、`setHasAccessToken`、`hasType`、`setHasType`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultConversationListRequestInstance`](../../../samples/Mac/Proto/Main.pb.m#L921)|`ConversationListRequest`|`ConversationListRequest` 的成员，承载 `ConversationListRequest`|4077|

### [`ConversationListRequestBuilder`](../../../samples/Mac/Proto/Main.pb.m#L1073) · class_interface

macOS 样例 / 消息模型 · `ConversationListRequestBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultConversationListRequest`](../../../samples/Mac/Proto/Main.pb.m#L1074)|`@property (strong) ConversationListRequest* resultConversationListRequest;`|`ConversationListRequestBuilder` 的成员，承载 `@property (strong) ConversationListRequest* resultConversationListRequest;`|4077|

### [`ConversationListRequestBuilder`](../../../samples/Mac/Proto/Main.pb.m#L1077) · class_implementation

macOS 样例 / 消息模型 · `ConversationListRequestBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`ConversationListResponse`](../../../samples/Mac/Proto/Main.pb.m#L1183) · class_interface

macOS 样例 / 消息模型 · `ConversationListResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`listArray`](../../../samples/Mac/Proto/Main.pb.m#L1184)|`@property (strong) NSMutableArray<Conversation*> * listArray;`|`ConversationListResponse` 的成员，承载 `@property (strong) NSMutableArray<Conversation*> * listArray;`|4077|

### [`ConversationListResponse`](../../../samples/Mac/Proto/Main.pb.m#L1187) · class_implementation

macOS 样例 / 消息模型 · `ConversationListResponse`；代表操作：`init`、`initialize`、`defaultInstance`、`list`、`listAtIndex`、`isInitialized`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultConversationListResponseInstance`](../../../samples/Mac/Proto/Main.pb.m#L1196)|`ConversationListResponse`|`ConversationListResponse` 的成员，承载 `ConversationListResponse`|4077|

### [`ConversationListResponseBuilder`](../../../samples/Mac/Proto/Main.pb.m#L1314) · class_interface

macOS 样例 / 消息模型 · `ConversationListResponseBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultConversationListResponse`](../../../samples/Mac/Proto/Main.pb.m#L1315)|`@property (strong) ConversationListResponse* resultConversationListResponse;`|`ConversationListResponseBuilder` 的成员，承载 `@property (strong) ConversationListResponse* resultConversationListResponse;`|4077|

### [`ConversationListResponseBuilder`](../../../samples/Mac/Proto/Main.pb.m#L1318) · class_implementation

macOS 样例 / 消息模型 · `ConversationListResponseBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

## 4078 · [`samples/Mac/Proto/Messagepush.pb.h`](../../../samples/Mac/Proto/Messagepush.pb.h)

macOS 样例 / 消息模型。上游：`4079`。下游：`4117`。

### [`匿名@7`](../../../samples/Mac/Proto/Messagepush.pb.h#L7) · class_declaration

macOS 样例 / 消息模型 · `匿名@7`；代表操作：—。

### [`匿名@8`](../../../samples/Mac/Proto/Messagepush.pb.h#L8) · class_declaration

macOS 样例 / 消息模型 · `匿名@8`；代表操作：—。

### [`MessagepushRoot`](../../../samples/Mac/Proto/Messagepush.pb.h#L12) · class_interface

macOS 样例 / 消息模型 · `MessagepushRoot`；代表操作：`extensionRegistry`、`registerAllExtensions`。

### [`MessagePush`](../../../samples/Mac/Proto/Messagepush.pb.h#L21) · class_interface

macOS 样例 / 消息模型 · `MessagePush`；代表操作：`hasTopic`、`hasContent`、`hasFrom`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Mac/Proto/Messagepush.pb.h#L33)|`@property (readonly, strong) NSString* topic;`|话题标识|4078|
|[`content`](../../../samples/Mac/Proto/Messagepush.pb.h#L34)|`@property (readonly, strong) NSString* content;`|内容|4078|
|[`pb_from`](../../../samples/Mac/Proto/Messagepush.pb.h#L35)|`@property (readonly, strong) NSString* pb_from;`|`MessagePush` 的成员，承载 `@property (readonly, strong) NSString* pb_from;`|4078|

### [`MessagePushBuilder`](../../../samples/Mac/Proto/Messagepush.pb.h#L55) · class_interface

macOS 样例 / 消息模型 · `MessagePushBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

## 4079 · [`samples/Mac/Proto/Messagepush.pb.m`](../../../samples/Mac/Proto/Messagepush.pb.m)

macOS 样例 / 消息模型。上游：—。下游：`4078`。

### [`MessagepushRoot`](../../../samples/Mac/Proto/Messagepush.pb.m#L6) · class_implementation

macOS 样例 / 消息模型 · `MessagepushRoot`；代表操作：`extensionRegistry`、`initialize`、`registerAllExtensions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`extensionRegistry`](../../../samples/Mac/Proto/Messagepush.pb.m#L7)|`PBExtensionRegistry`|`MessagepushRoot` 的成员，承载 `PBExtensionRegistry`|4079|

### [`MessagePush`](../../../samples/Mac/Proto/Messagepush.pb.m#L23) · class_interface

macOS 样例 / 消息模型 · `MessagePush`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Mac/Proto/Messagepush.pb.m#L24)|`@property (strong) NSString* topic;`|话题标识|4079|
|[`content`](../../../samples/Mac/Proto/Messagepush.pb.m#L25)|`@property (strong) NSString* content;`|内容|4079|
|[`pb_from`](../../../samples/Mac/Proto/Messagepush.pb.m#L26)|`@property (strong) NSString* pb_from;`|`MessagePush` 的成员，承载 `@property (strong) NSString* pb_from;`|4079|

### [`MessagePush`](../../../samples/Mac/Proto/Messagepush.pb.m#L29) · class_implementation

macOS 样例 / 消息模型 · `MessagePush`；代表操作：`hasTopic`、`setHasTopic`、`hasContent`、`setHasContent`、`hasFrom`、`setHasFrom`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultMessagePushInstance`](../../../samples/Mac/Proto/Messagepush.pb.m#L60)|`MessagePush`|`MessagePush` 的成员，承载 `MessagePush`|4079|

### [`MessagePushBuilder`](../../../samples/Mac/Proto/Messagepush.pb.m#L203) · class_interface

macOS 样例 / 消息模型 · `MessagePushBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultMessagePush`](../../../samples/Mac/Proto/Messagepush.pb.m#L204)|`@property (strong) MessagePush* resultMessagePush;`|`MessagePushBuilder` 的成员，承载 `@property (strong) MessagePush* resultMessagePush;`|4079|

### [`MessagePushBuilder`](../../../samples/Mac/Proto/Messagepush.pb.m#L207) · class_implementation

macOS 样例 / 消息模型 · `MessagePushBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

## 4080 · [`samples/Mac/Proto/ProtocolBuffers/AbstractMessage.h`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessage.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4081`、`4090`、`4103`、`4117`。下游：`4107`。

### [`PBAbstractMessage`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessage.h#L26) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBAbstractMessage`；代表操作：`writeDescriptionTo`、`storeInDictionary`。

## 4081 · [`samples/Mac/Proto/ProtocolBuffers/AbstractMessage.m`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessage.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4080`、`4087`。

### [`PBAbstractMessage`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessage.m#L22) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBAbstractMessage`；代表操作：`init`、`data`、`isInitialized`、`serializedSize`、`writeToCodedOutputStream`、`writeToOutputStream`。

## 4082 · [`samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4083`、`4105`、`4117`。下游：`4108`。

### [`PBAbstractMessageBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.h#L25) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBAbstractMessageBuilder`；代表操作：—。

## 4083 · [`samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4082`、`4085`、`4098`、`4108`、`4122`、`4124`。

### [`PBAbstractMessageBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.m#L27) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBAbstractMessageBuilder`；代表操作：`clone`、`clear`、`mergeFromCodedInputStream`、`mergeUnknownFields`、`mergeFromData`、`mergeFromInputStream`。

## 4085 · [`samples/Mac/Proto/ProtocolBuffers/CodedInputStream.h`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4083`、`4084`、`4086`、`4090`、`4117`、`4123`、`4125`。下游：`Foundation/Foundation.h`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`PBCodedInputStream`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.h#L36) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBCodedInputStream`；代表操作：`streamWithData`、`streamWithInputStream`、`readTag`、`refillBuffer`、`readDouble`、`readFloat`。

## 4086 · [`samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4085`、`4108`、`4122`、`4124`、`4126`、`4128`。

### [`PBCodedInputStream`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m#L27) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBCodedInputStream`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m#L28)|`@property (strong) NSMutableData* buffer;`|缓冲区|4086|
|[`input`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m#L29)|`@property (strong) NSInputStream* input;`|`PBCodedInputStream` 的成员，承载 `@property (strong) NSInputStream* input;`|4086|

### [`PBCodedInputStream`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m#L33) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBCodedInputStream`；代表操作：`commonInit`、`initWithData`、`initWithInputStream`、`streamWithData`、`streamWithInputStream`、`readTag`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DEFAULT_RECURSION_LIMIT`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m#L35)|`SInt32`|`PBCodedInputStream` 的成员，承载 `SInt32`|4086|
|[`DEFAULT_SIZE_LIMIT`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m#L36)|`SInt32`|`PBCodedInputStream` 的成员，承载 `SInt32`|4086|
|[`BUFFER_SIZE`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m#L37)|`SInt32`|`PBCodedInputStream` 的成员，承载 `SInt32`|4086|

## 4087 · [`samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.h`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4081`、`4084`、`4088`、`4090`、`4101`、`4117`、`4123`。下游：`Foundation/Foundation.h`。

### [`匿名@35`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.h#L35) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.h#L36) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@36`；代表操作：—。

### [`PBCodedOutputStream`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.h#L39) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBCodedOutputStream`；代表操作：`streamWithData`、`streamWithOutputStream`、`flush`、`writeRawByte`、`writeTag`、`writeRawLittleEndian32`。

## 4088 · [`samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.m`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4087`、`4107`、`4118`、`4122`、`4124`、`4126`、`4128`。

### [`PBCodedOutputStream`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.m#L27) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBCodedOutputStream`；代表操作：`initWithOutputStream`、`streamWithOutputStream`、`streamWithData`、`flush`、`writeRawByte`、`writeRawData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DEFAULT_BUFFER_SIZE`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.m#L29)|`SInt32`|`PBCodedOutputStream` 的成员，承载 `SInt32`|4088|

## 4089 · [`samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.h`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4090`、`4117`。下游：`4097`。

### [`PBConcreteExtensionField`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.h#L41) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBConcreteExtensionField`；代表操作：`extensionWithType`。

## 4090 · [`samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4080`、`4085`、`4087`、`4089`、`4095`、`4108`、`4126`、`4128`。

### [`PBConcreteExtensionField`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L28) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBConcreteExtensionField`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L29)|`@property PBExtensionType type;`|类型|4090|
|[`extendedClass`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L30)|`@property (assign) Class extendedClass;`|`PBConcreteExtensionField` 的成员，承载 `@property (assign) Class extendedClass;`|4090|
|[`fieldNumber`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L31)|`@property SInt32 fieldNumber;`|`PBConcreteExtensionField` 的成员，承载 `@property SInt32 fieldNumber;`|4090|
|[`defaultValue`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L32)|`@property (strong) id defaultValue;`|`PBConcreteExtensionField` 的成员，承载 `@property (strong) id defaultValue;`|4090|
|[`messageOrGroupClass`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L33)|`@property (assign) Class messageOrGroupClass;`|`PBConcreteExtensionField` 的成员，承载 `@property (assign) Class messageOrGroupClass;`|4090|
|[`isRepeated`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L34)|`@property BOOL isRepeated;`|`PBConcreteExtensionField` 的成员，承载 `@property BOOL isRepeated;`|4090|
|[`isPacked`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L35)|`@property BOOL isPacked;`|`PBConcreteExtensionField` 的成员，承载 `@property BOOL isPacked;`|4090|
|[`isMessageSetWireFormat`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L36)|`@property BOOL isMessageSetWireFormat;`|`PBConcreteExtensionField` 的成员，承载 `@property BOOL isMessageSetWireFormat;`|4090|

### [`PBConcreteExtensionField`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m#L39) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBConcreteExtensionField`；代表操作：`initWithType`、`extensionWithType`、`wireType`、`typeIsFixedSize`、`typeSize`、`writeSingleValue`。

## 4091 · [`samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h) †

macOS 样例 / 消息模型 / 消息运行时。上游：`4092`、`4113`、`4117`。下游：`4117`。

### [`匿名@7`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L7) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@7`；代表操作：—。

### [`匿名@8`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L8) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@8`；代表操作：—。

### [`匿名@9`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L9) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@9`；代表操作：—。

### [`匿名@10`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L10) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@10`；代表操作：—。

### [`匿名@11`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L11) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@11`；代表操作：—。

### [`匿名@12`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L12) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@12`；代表操作：—。

### [`匿名@13`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L13) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@13`；代表操作：—。

### [`匿名@14`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L14) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@14`；代表操作：—。

### [`匿名@15`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L15) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@15`；代表操作：—。

### [`匿名@16`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L16) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@16`；代表操作：—。

### [`匿名@17`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L17) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@17`；代表操作：—。

### [`匿名@18`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L18) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@18`；代表操作：—。

### [`匿名@19`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L19) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@19`；代表操作：—。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`匿名@22`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L22) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@22`；代表操作：—。

### [`匿名@23`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L23) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@23`；代表操作：—。

### [`匿名@24`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L24) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@24`；代表操作：—。

### [`匿名@25`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L25) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@25`；代表操作：—。

### [`匿名@26`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L26) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@26`；代表操作：—。

### [`匿名@27`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L27) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@27`；代表操作：—。

### [`匿名@28`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L28) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@28`；代表操作：—。

### [`匿名@29`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L29) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@29`；代表操作：—。

### [`匿名@30`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L30) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@30`；代表操作：—。

### [`匿名@31`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L31) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@31`；代表操作：—。

### [`匿名@32`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L32) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@32`；代表操作：—。

### [`匿名@33`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L33) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@33`；代表操作：—。

### [`匿名@34`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L34) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@34`；代表操作：—。

### [`匿名@35`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L35) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L36) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@36`；代表操作：—。

### [`匿名@37`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L37) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@37`；代表操作：—。

### [`匿名@38`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L38) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@38`；代表操作：—。

### [`匿名@39`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L39) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@39`；代表操作：—。

### [`匿名@40`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L40) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@40`；代表操作：—。

### [`匿名@41`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L41) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@41`；代表操作：—。

### [`匿名@42`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L42) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@42`；代表操作：—。

### [`匿名@43`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L43) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@43`；代表操作：—。

### [`匿名@44`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L44) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@44`；代表操作：—。

### [`匿名@45`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L45) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@45`；代表操作：—。

### [`匿名@46`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L46) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@46`；代表操作：—。

### [`匿名@47`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L47) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@47`；代表操作：—。

### [`匿名@48`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L48) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@48`；代表操作：—。

### [`PBDescriptorRoot`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L103) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorRoot`；代表操作：`extensionRegistry`、`registerAllExtensions`。

### [`PBFileDescriptorSet`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L110) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorSet`；代表操作：`fileAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`、`builderWithPrototype`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L114)|`@property (readonly, strong) NSArray<PBFileDescriptorProto*> * file;`|`PBFileDescriptorSet` 的成员，承载 `@property (readonly, strong) NSArray<PBFileDescriptorProto*> * file;`|4091|

### [`PBFileDescriptorSetBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L135) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorSetBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBFileDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L170) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorProto`；代表操作：`hasName`、`hasPackage`、`hasOptions`、`hasSourceCodeInfo`、`dependencyAtIndex`、`publicDependencyAtIndex`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L192)|`@property (readonly, strong) NSString* name;`|名称|4091|
|[`package`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L193)|`@property (readonly, strong) NSString* package;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) NSString* package;`|4091|
|[`dependency`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L194)|`@property (readonly, strong) NSArray * dependency;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray * dependency;`|4091|
|[`publicDependency`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L195)|`@property (readonly, strong) PBArray * publicDependency;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) PBArray * publicDependency;`|4091|
|[`weakDependency`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L196)|`@property (readonly, strong) PBArray * weakDependency;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) PBArray * weakDependency;`|4091|
|[`messageType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L197)|`@property (readonly, strong) NSArray<PBDescriptorProto*> * messageType;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBDescriptorProto*> * messageType;`|4091|
|[`enumType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L198)|`@property (readonly, strong) NSArray<PBEnumDescriptorProto*> * enumType;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBEnumDescriptorProto*> * enumType;`|4091|
|[`service`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L199)|`@property (readonly, strong) NSArray<PBServiceDescriptorProto*> * service;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBServiceDescriptorProto*> * service;`|4091|
|[`extension`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L200)|`@property (readonly, strong) NSArray<PBFieldDescriptorProto*> * extension;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBFieldDescriptorProto*> * extension;`|4091|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L201)|`@property (readonly, strong) PBFileOptions* options;`|可选配置|4091|
|[`sourceCodeInfo`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L202)|`@property (readonly, strong) PBSourceCodeInfo* sourceCodeInfo;`|`PBFileDescriptorProto` 的成员，承载 `@property (readonly, strong) PBSourceCodeInfo* sourceCodeInfo;`|4091|

### [`PBFileDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L229) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L323) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProto`；代表操作：`hasName`、`hasOptions`、`fieldAtIndex`、`extensionAtIndex`、`nestedTypeAtIndex`、`enumTypeAtIndex`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L338)|`@property (readonly, strong) NSString* name;`|名称|4091|
|[`field`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L339)|`@property (readonly, strong) NSArray<PBFieldDescriptorProto*> * field;`|`PBDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBFieldDescriptorProto*> * field;`|4091|
|[`extension`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L340)|`@property (readonly, strong) NSArray<PBFieldDescriptorProto*> * extension;`|`PBDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBFieldDescriptorProto*> * extension;`|4091|
|[`nestedType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L341)|`@property (readonly, strong) NSArray<PBDescriptorProto*> * nestedType;`|`PBDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBDescriptorProto*> * nestedType;`|4091|
|[`enumType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L342)|`@property (readonly, strong) NSArray<PBEnumDescriptorProto*> * enumType;`|`PBDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBEnumDescriptorProto*> * enumType;`|4091|
|[`extensionRange`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L343)|`@property (readonly, strong) NSArray<PBDescriptorProtoExtensionRange*> * extensionRange;`|`PBDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBDescriptorProtoExtensionRange*> * extensionRange;`|4091|
|[`oneofDecl`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L344)|`@property (readonly, strong) NSArray<PBOneofDescriptorProto*> * oneofDecl;`|`PBDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBOneofDescriptorProto*> * oneofDecl;`|4091|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L345)|`@property (readonly, strong) PBMessageOptions* options;`|可选配置|4091|

### [`PBDescriptorProtoExtensionRange`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L373) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoExtensionRange`；代表操作：`hasStart`、`hasEnd`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L382)|`@property (readonly) SInt32 start;`|`PBDescriptorProtoExtensionRange` 的成员，承载 `@property (readonly) SInt32 start;`|4091|
|[`end`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L383)|`@property (readonly) SInt32 end;`|`PBDescriptorProtoExtensionRange` 的成员，承载 `@property (readonly) SInt32 end;`|4091|

### [`PBDescriptorProtoExtensionRangeBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L403) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoExtensionRangeBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L431) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBFieldDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L506) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldDescriptorProto`；代表操作：`hasName`、`hasNumber`、`hasLabel`、`hasType`、`hasTypeName`、`hasExtendee`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L536)|`@property (readonly, strong) NSString* name;`|名称|4091|
|[`number`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L537)|`@property (readonly) SInt32 number;`|`PBFieldDescriptorProto` 的成员，承载 `@property (readonly) SInt32 number;`|4091|
|[`label`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L538)|`@property (readonly) PBFieldDescriptorProtoLabel label;`|`PBFieldDescriptorProto` 的成员，承载 `@property (readonly) PBFieldDescriptorProtoLabel label;`|4091|
|[`type`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L539)|`@property (readonly) PBFieldDescriptorProtoType type;`|类型|4091|
|[`typeName`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L540)|`@property (readonly, strong) NSString* typeName;`|`PBFieldDescriptorProto` 的成员，承载 `@property (readonly, strong) NSString* typeName;`|4091|
|[`extendee`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L541)|`@property (readonly, strong) NSString* extendee;`|`PBFieldDescriptorProto` 的成员，承载 `@property (readonly, strong) NSString* extendee;`|4091|
|[`defaultValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L542)|`@property (readonly, strong) NSString* defaultValue;`|`PBFieldDescriptorProto` 的成员，承载 `@property (readonly, strong) NSString* defaultValue;`|4091|
|[`oneofIndex`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L543)|`@property (readonly) SInt32 oneofIndex;`|`PBFieldDescriptorProto` 的成员，承载 `@property (readonly) SInt32 oneofIndex;`|4091|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L544)|`@property (readonly, strong) PBFieldOptions* options;`|可选配置|4091|

### [`PBFieldDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L564) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBOneofDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L630) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBOneofDescriptorProto`；代表操作：`hasName`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`、`builderWithPrototype`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L636)|`@property (readonly, strong) NSString* name;`|名称|4091|

### [`PBOneofDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L656) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBOneofDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBEnumDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L682) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumDescriptorProto`；代表操作：`hasName`、`hasOptions`、`valueAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L692)|`@property (readonly, strong) NSString* name;`|名称|4091|
|[`value`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L693)|`@property (readonly, strong) NSArray<PBEnumValueDescriptorProto*> * value;`|`PBEnumDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBEnumValueDescriptorProto*> * value;`|4091|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L694)|`@property (readonly, strong) PBEnumOptions* options;`|可选配置|4091|

### [`PBEnumDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L715) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBEnumValueDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L754) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueDescriptorProto`；代表操作：`hasName`、`hasNumber`、`hasOptions`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L766)|`@property (readonly, strong) NSString* name;`|名称|4091|
|[`number`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L767)|`@property (readonly) SInt32 number;`|`PBEnumValueDescriptorProto` 的成员，承载 `@property (readonly) SInt32 number;`|4091|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L768)|`@property (readonly, strong) PBEnumValueOptions* options;`|可选配置|4091|

### [`PBEnumValueDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L788) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBServiceDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L826) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceDescriptorProto`；代表操作：`hasName`、`hasOptions`、`methodAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L836)|`@property (readonly, strong) NSString* name;`|名称|4091|
|[`method`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L837)|`@property (readonly, strong) NSArray<PBMethodDescriptorProto*> * method;`|`PBServiceDescriptorProto` 的成员，承载 `@property (readonly, strong) NSArray<PBMethodDescriptorProto*> * method;`|4091|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L838)|`@property (readonly, strong) PBServiceOptions* options;`|可选配置|4091|

### [`PBServiceDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L859) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBMethodDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L899) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodDescriptorProto`；代表操作：`hasName`、`hasInputType`、`hasOutputType`、`hasOptions`、`defaultInstance`、`isInitialized`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L914)|`@property (readonly, strong) NSString* name;`|名称|4091|
|[`inputType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L915)|`@property (readonly, strong) NSString* inputType;`|`PBMethodDescriptorProto` 的成员，承载 `@property (readonly, strong) NSString* inputType;`|4091|
|[`outputType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L916)|`@property (readonly, strong) NSString* outputType;`|`PBMethodDescriptorProto` 的成员，承载 `@property (readonly, strong) NSString* outputType;`|4091|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L917)|`@property (readonly, strong) PBMethodOptions* options;`|可选配置|4091|

### [`PBMethodDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L937) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodDescriptorProtoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L989) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileOptions`；代表操作：`hasJavaPackage`、`hasJavaOuterClassname`、`hasJavaMultipleFiles`、`hasJavaGenerateEqualsAndHash`、`hasJavaStringCheckUtf8`、`hasOptimizeFor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`javaPackage`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1026)|`@property (readonly, strong) NSString* javaPackage;`|`PBFileOptions` 的成员，承载 `@property (readonly, strong) NSString* javaPackage;`|4091|
|[`javaOuterClassname`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1027)|`@property (readonly, strong) NSString* javaOuterClassname;`|`PBFileOptions` 的成员，承载 `@property (readonly, strong) NSString* javaOuterClassname;`|4091|
|[`optimizeFor`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1031)|`@property (readonly) PBFileOptionsOptimizeMode optimizeFor;`|`PBFileOptions` 的成员，承载 `@property (readonly) PBFileOptionsOptimizeMode optimizeFor;`|4091|
|[`goPackage`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1032)|`@property (readonly, strong) NSString* goPackage;`|`PBFileOptions` 的成员，承载 `@property (readonly, strong) NSString* goPackage;`|4091|
|[`uninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1037)|`@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|`PBFileOptions` 的成员，承载 `@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|4091|

### [`PBFileOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1058) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBMessageOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1141) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMessageOptions`；代表操作：`hasMessageSetWireFormat`、`hasNoStandardDescriptorAccessor`、`hasDeprecated`、`messageSetWireFormat`、`noStandardDescriptorAccessor`、`deprecated`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1157)|`@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|`PBMessageOptions` 的成员，承载 `@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|4091|

### [`PBMessageOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1178) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMessageOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBFieldOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1224) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldOptions`；代表操作：`hasCtype`、`hasPacked`、`hasLazy`、`hasDeprecated`、`hasExperimentalMapKey`、`hasWeak`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ctype`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1246)|`@property (readonly) PBFieldOptionsCType ctype;`|`PBFieldOptions` 的成员，承载 `@property (readonly) PBFieldOptionsCType ctype;`|4091|
|[`experimentalMapKey`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1250)|`@property (readonly, strong) NSString* experimentalMapKey;`|`PBFieldOptions` 的成员，承载 `@property (readonly, strong) NSString* experimentalMapKey;`|4091|
|[`uninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1252)|`@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|`PBFieldOptions` 的成员，承载 `@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|4091|

### [`PBFieldOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1273) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBEnumOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1330) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumOptions`；代表操作：`hasAllowAlias`、`hasDeprecated`、`allowAlias`、`deprecated`、`uninterpretedOptionAtIndex`、`defaultInstance`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1342)|`@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|`PBEnumOptions` 的成员，承载 `@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|4091|

### [`PBEnumOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1363) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBEnumValueOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1399) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueOptions`；代表操作：`hasDeprecated`、`deprecated`、`uninterpretedOptionAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1407)|`@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|`PBEnumValueOptions` 的成员，承载 `@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|4091|

### [`PBEnumValueOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1428) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBServiceOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1459) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceOptions`；代表操作：`hasDeprecated`、`deprecated`、`uninterpretedOptionAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1467)|`@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|`PBServiceOptions` 的成员，承载 `@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|4091|

### [`PBServiceOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1488) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBMethodOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1519) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodOptions`；代表操作：`hasDeprecated`、`deprecated`、`uninterpretedOptionAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1527)|`@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|`PBMethodOptions` 的成员，承载 `@property (readonly, strong) NSArray<PBUninterpretedOption*> * uninterpretedOption;`|4091|

### [`PBMethodOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1548) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBUninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1584) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOption`；代表操作：`hasIdentifierValue`、`hasPositiveIntValue`、`hasNegativeIntValue`、`hasDoubleValue`、`hasStringValue`、`hasAggregateValue`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1606)|`@property (readonly, strong) NSArray<PBUninterpretedOptionNamePart*> * name;`|名称|4091|
|[`identifierValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1607)|`@property (readonly, strong) NSString* identifierValue;`|`PBUninterpretedOption` 的成员，承载 `@property (readonly, strong) NSString* identifierValue;`|4091|
|[`positiveIntValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1608)|`@property (readonly) UInt64 positiveIntValue;`|`PBUninterpretedOption` 的成员，承载 `@property (readonly) UInt64 positiveIntValue;`|4091|
|[`negativeIntValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1609)|`@property (readonly) SInt64 negativeIntValue;`|`PBUninterpretedOption` 的成员，承载 `@property (readonly) SInt64 negativeIntValue;`|4091|
|[`doubleValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1610)|`@property (readonly) Float64 doubleValue;`|`PBUninterpretedOption` 的成员，承载 `@property (readonly) Float64 doubleValue;`|4091|
|[`stringValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1611)|`@property (readonly, strong) NSData* stringValue;`|`PBUninterpretedOption` 的成员，承载 `@property (readonly, strong) NSData* stringValue;`|4091|
|[`aggregateValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1612)|`@property (readonly, strong) NSString* aggregateValue;`|`PBUninterpretedOption` 的成员，承载 `@property (readonly, strong) NSString* aggregateValue;`|4091|

### [`PBUninterpretedOptionNamePart`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1635) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionNamePart`；代表操作：`hasNamePart`、`hasIsExtension`、`isExtension`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`namePart`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1644)|`@property (readonly, strong) NSString* namePart;`|`PBUninterpretedOptionNamePart` 的成员，承载 `@property (readonly, strong) NSString* namePart;`|4091|

### [`PBUninterpretedOptionNamePartBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1665) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionNamePartBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBUninterpretedOptionBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1693) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBSourceCodeInfo`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1748) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfo`；代表操作：`locationAtIndex`、`defaultInstance`、`isInitialized`、`writeToCodedOutputStream`、`builder`、`builderWithPrototype`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`location`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1752)|`@property (readonly, strong) NSArray<PBSourceCodeInfoLocation*> * location;`|`PBSourceCodeInfo` 的成员，承载 `@property (readonly, strong) NSArray<PBSourceCodeInfoLocation*> * location;`|4091|

### [`PBSourceCodeInfoLocation`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1777) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoLocation`；代表操作：`hasLeadingComments`、`hasTrailingComments`、`pathAtIndex`、`spanAtIndex`、`defaultInstance`、`isInitialized`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`path`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1790)|`@property (readonly, strong) PBArray * path;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (readonly, strong) PBArray * path;`|4091|
|[`span`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1791)|`@property (readonly, strong) PBArray * span;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (readonly, strong) PBArray * span;`|4091|
|[`leadingComments`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1792)|`@property (readonly, strong) NSString* leadingComments;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (readonly, strong) NSString* leadingComments;`|4091|
|[`trailingComments`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1793)|`@property (readonly, strong) NSString* trailingComments;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (readonly, strong) NSString* trailingComments;`|4091|

### [`PBSourceCodeInfoLocationBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1815) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoLocationBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

### [`PBSourceCodeInfoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h#L1857) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

## 4092 · [`samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4091`。

### [`PBDescriptorRoot`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorRoot`；代表操作：`extensionRegistry`、`initialize`、`registerAllExtensions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`extensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7)|`PBExtensionRegistry`|`PBDescriptorRoot` 的成员，承载 `PBExtensionRegistry`|4092|

### [`PBFileDescriptorSet`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L23) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorSet`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fileArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L24)|`@property (strong) NSMutableArray<PBFileDescriptorProto*> * fileArray;`|`PBFileDescriptorSet` 的成员，承载 `@property (strong) NSMutableArray<PBFileDescriptorProto*> * fileArray;`|4092|

### [`PBFileDescriptorSet`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L27) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorSet`；代表操作：`init`、`initialize`、`defaultInstance`、`file`、`fileAtIndex`、`isInitialized`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBFileDescriptorSetInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L36)|`PBFileDescriptorSet`|`PBFileDescriptorSet` 的成员，承载 `PBFileDescriptorSet`|4092|

### [`PBFileDescriptorSetBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L154) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorSetBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultFileDescriptorSet`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L155)|`@property (strong) PBFileDescriptorSet* resultFileDescriptorSet;`|`PBFileDescriptorSetBuilder` 的成员，承载 `@property (strong) PBFileDescriptorSet* resultFileDescriptorSet;`|4092|

### [`PBFileDescriptorSetBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L158) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorSetBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBFileDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L252) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L253)|`@property (strong) NSString* name;`|名称|4092|
|[`package`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L254)|`@property (strong) NSString* package;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) NSString* package;`|4092|
|[`dependencyArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L255)|`@property (strong) NSMutableArray * dependencyArray;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray * dependencyArray;`|4092|
|[`publicDependencyArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L256)|`@property (strong) PBAppendableArray * publicDependencyArray;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) PBAppendableArray * publicDependencyArray;`|4092|
|[`weakDependencyArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L257)|`@property (strong) PBAppendableArray * weakDependencyArray;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) PBAppendableArray * weakDependencyArray;`|4092|
|[`messageTypeArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L258)|`@property (strong) NSMutableArray<PBDescriptorProto*> * messageTypeArray;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBDescriptorProto*> * messageTypeArray;`|4092|
|[`enumTypeArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L259)|`@property (strong) NSMutableArray<PBEnumDescriptorProto*> * enumTypeArray;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBEnumDescriptorProto*> * enumTypeArray;`|4092|
|[`serviceArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L260)|`@property (strong) NSMutableArray<PBServiceDescriptorProto*> * serviceArray;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBServiceDescriptorProto*> * serviceArray;`|4092|
|[`extensionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L261)|`@property (strong) NSMutableArray<PBFieldDescriptorProto*> * extensionArray;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBFieldDescriptorProto*> * extensionArray;`|4092|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L262)|`@property (strong) PBFileOptions* options;`|可选配置|4092|
|[`sourceCodeInfo`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L263)|`@property (strong) PBSourceCodeInfo* sourceCodeInfo;`|`PBFileDescriptorProto` 的成员，承载 `@property (strong) PBSourceCodeInfo* sourceCodeInfo;`|4092|

### [`PBFileDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L266) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorProto`；代表操作：`hasName`、`setHasName`、`hasPackage`、`setHasPackage`、`hasOptions`、`setHasOptions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBFileDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L319)|`PBFileDescriptorProto`|`PBFileDescriptorProto` 的成员，承载 `PBFileDescriptorProto`|4092|

### [`PBFileDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L723) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultFileDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L724)|`@property (strong) PBFileDescriptorProto* resultFileDescriptorProto;`|`PBFileDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBFileDescriptorProto* resultFileDescriptorProto;`|4092|

### [`PBFileDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L727) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFileDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1157) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1158)|`@property (strong) NSString* name;`|名称|4092|
|[`fieldArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1159)|`@property (strong) NSMutableArray<PBFieldDescriptorProto*> * fieldArray;`|`PBDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBFieldDescriptorProto*> * fieldArray;`|4092|
|[`extensionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1160)|`@property (strong) NSMutableArray<PBFieldDescriptorProto*> * extensionArray;`|`PBDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBFieldDescriptorProto*> * extensionArray;`|4092|
|[`nestedTypeArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1161)|`@property (strong) NSMutableArray<PBDescriptorProto*> * nestedTypeArray;`|`PBDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBDescriptorProto*> * nestedTypeArray;`|4092|
|[`enumTypeArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1162)|`@property (strong) NSMutableArray<PBEnumDescriptorProto*> * enumTypeArray;`|`PBDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBEnumDescriptorProto*> * enumTypeArray;`|4092|
|[`extensionRangeArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1163)|`@property (strong) NSMutableArray<PBDescriptorProtoExtensionRange*> * extensionRangeArray;`|`PBDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBDescriptorProtoExtensionRange*> * extensionRangeArray;`|4092|
|[`oneofDeclArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1164)|`@property (strong) NSMutableArray<PBOneofDescriptorProto*> * oneofDeclArray;`|`PBDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBOneofDescriptorProto*> * oneofDeclArray;`|4092|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1165)|`@property (strong) PBMessageOptions* options;`|可选配置|4092|

### [`PBDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1168) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProto`；代表操作：`hasName`、`setHasName`、`hasOptions`、`setHasOptions`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1203)|`PBDescriptorProto`|`PBDescriptorProto` 的成员，承载 `PBDescriptorProto`|4092|

### [`PBDescriptorProtoExtensionRange`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1524) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoExtensionRange`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1525)|`@property SInt32 start;`|`PBDescriptorProtoExtensionRange` 的成员，承载 `@property SInt32 start;`|4092|
|[`end`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1526)|`@property SInt32 end;`|`PBDescriptorProtoExtensionRange` 的成员，承载 `@property SInt32 end;`|4092|

### [`PBDescriptorProtoExtensionRange`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1529) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoExtensionRange`；代表操作：`hasStart`、`setHasStart`、`hasEnd`、`setHasEnd`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBDescriptorProtoExtensionRangeInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1552)|`PBDescriptorProtoExtensionRange`|`PBDescriptorProtoExtensionRange` 的成员，承载 `PBDescriptorProtoExtensionRange`|4092|

### [`PBDescriptorProtoExtensionRangeBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1669) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoExtensionRangeBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultExtensionRange`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1670)|`@property (strong) PBDescriptorProtoExtensionRange* resultExtensionRange;`|`PBDescriptorProtoExtensionRangeBuilder` 的成员，承载 `@property (strong) PBDescriptorProtoExtensionRange* resultExtensionRange;`|4092|

### [`PBDescriptorProtoExtensionRangeBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1673) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoExtensionRangeBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1779) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1780)|`@property (strong) PBDescriptorProto* resultDescriptorProto;`|`PBDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBDescriptorProto* resultDescriptorProto;`|4092|

### [`PBDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L1783) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBFieldDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2112) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2113)|`@property (strong) NSString* name;`|名称|4092|
|[`number`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2114)|`@property SInt32 number;`|`PBFieldDescriptorProto` 的成员，承载 `@property SInt32 number;`|4092|
|[`label`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2115)|`@property PBFieldDescriptorProtoLabel label;`|`PBFieldDescriptorProto` 的成员，承载 `@property PBFieldDescriptorProtoLabel label;`|4092|
|[`type`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2116)|`@property PBFieldDescriptorProtoType type;`|类型|4092|
|[`typeName`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2117)|`@property (strong) NSString* typeName;`|`PBFieldDescriptorProto` 的成员，承载 `@property (strong) NSString* typeName;`|4092|
|[`extendee`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2118)|`@property (strong) NSString* extendee;`|`PBFieldDescriptorProto` 的成员，承载 `@property (strong) NSString* extendee;`|4092|
|[`defaultValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2119)|`@property (strong) NSString* defaultValue;`|`PBFieldDescriptorProto` 的成员，承载 `@property (strong) NSString* defaultValue;`|4092|
|[`oneofIndex`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2120)|`@property SInt32 oneofIndex;`|`PBFieldDescriptorProto` 的成员，承载 `@property SInt32 oneofIndex;`|4092|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2121)|`@property (strong) PBFieldOptions* options;`|可选配置|4092|

### [`PBFieldDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2124) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldDescriptorProto`；代表操作：`hasName`、`setHasName`、`hasNumber`、`setHasNumber`、`hasLabel`、`setHasLabel`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBFieldDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2203)|`PBFieldDescriptorProto`|`PBFieldDescriptorProto` 的成员，承载 `PBFieldDescriptorProto`|4092|

### [`PBFieldDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2540) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultFieldDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2541)|`@property (strong) PBFieldDescriptorProto* resultFieldDescriptorProto;`|`PBFieldDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBFieldDescriptorProto* resultFieldDescriptorProto;`|4092|

### [`PBFieldDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2544) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBOneofDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2840) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBOneofDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2841)|`@property (strong) NSString* name;`|名称|4092|

### [`PBOneofDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2844) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBOneofDescriptorProto`；代表操作：`hasName`、`setHasName`、`init`、`initialize`、`defaultInstance`、`isInitialized`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBOneofDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2859)|`PBOneofDescriptorProto`|`PBOneofDescriptorProto` 的成员，承载 `PBOneofDescriptorProto`|4092|

### [`PBOneofDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2959) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBOneofDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultOneofDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2960)|`@property (strong) PBOneofDescriptorProto* resultOneofDescriptorProto;`|`PBOneofDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBOneofDescriptorProto* resultOneofDescriptorProto;`|4092|

### [`PBOneofDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L2963) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBOneofDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBEnumDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3046) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3047)|`@property (strong) NSString* name;`|名称|4092|
|[`valueArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3048)|`@property (strong) NSMutableArray<PBEnumValueDescriptorProto*> * valueArray;`|`PBEnumDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBEnumValueDescriptorProto*> * valueArray;`|4092|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3049)|`@property (strong) PBEnumOptions* options;`|可选配置|4092|

### [`PBEnumDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3052) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumDescriptorProto`；代表操作：`hasName`、`setHasName`、`hasOptions`、`setHasOptions`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBEnumDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3077)|`PBEnumDescriptorProto`|`PBEnumDescriptorProto` 的成员，承载 `PBEnumDescriptorProto`|4092|

### [`PBEnumDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3239) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultEnumDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3240)|`@property (strong) PBEnumDescriptorProto* resultEnumDescriptorProto;`|`PBEnumDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBEnumDescriptorProto* resultEnumDescriptorProto;`|4092|

### [`PBEnumDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3243) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBEnumValueDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3402) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3403)|`@property (strong) NSString* name;`|名称|4092|
|[`number`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3404)|`@property SInt32 number;`|`PBEnumValueDescriptorProto` 的成员，承载 `@property SInt32 number;`|4092|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3405)|`@property (strong) PBEnumValueOptions* options;`|可选配置|4092|

### [`PBEnumValueDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3408) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueDescriptorProto`；代表操作：`hasName`、`setHasName`、`hasNumber`、`setHasNumber`、`hasOptions`、`setHasOptions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBEnumValueDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3439)|`PBEnumValueDescriptorProto`|`PBEnumValueDescriptorProto` 的成员，承载 `PBEnumValueDescriptorProto`|4092|

### [`PBEnumValueDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3583) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultEnumValueDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3584)|`@property (strong) PBEnumValueDescriptorProto* resultEnumValueDescriptorProto;`|`PBEnumValueDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBEnumValueDescriptorProto* resultEnumValueDescriptorProto;`|4092|

### [`PBEnumValueDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3587) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBServiceDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3735) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3736)|`@property (strong) NSString* name;`|名称|4092|
|[`methodArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3737)|`@property (strong) NSMutableArray<PBMethodDescriptorProto*> * methodArray;`|`PBServiceDescriptorProto` 的成员，承载 `@property (strong) NSMutableArray<PBMethodDescriptorProto*> * methodArray;`|4092|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3738)|`@property (strong) PBServiceOptions* options;`|可选配置|4092|

### [`PBServiceDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3741) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceDescriptorProto`；代表操作：`hasName`、`setHasName`、`hasOptions`、`setHasOptions`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBServiceDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3766)|`PBServiceDescriptorProto`|`PBServiceDescriptorProto` 的成员，承载 `PBServiceDescriptorProto`|4092|

### [`PBServiceDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3928) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultServiceDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3929)|`@property (strong) PBServiceDescriptorProto* resultServiceDescriptorProto;`|`PBServiceDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBServiceDescriptorProto* resultServiceDescriptorProto;`|4092|

### [`PBServiceDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L3932) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBMethodDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4091) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4092)|`@property (strong) NSString* name;`|名称|4092|
|[`inputType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4093)|`@property (strong) NSString* inputType;`|`PBMethodDescriptorProto` 的成员，承载 `@property (strong) NSString* inputType;`|4092|
|[`outputType`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4094)|`@property (strong) NSString* outputType;`|`PBMethodDescriptorProto` 的成员，承载 `@property (strong) NSString* outputType;`|4092|
|[`options`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4095)|`@property (strong) PBMethodOptions* options;`|可选配置|4092|

### [`PBMethodDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4098) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodDescriptorProto`；代表操作：`hasName`、`setHasName`、`hasInputType`、`setHasInputType`、`hasOutputType`、`setHasOutputType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBMethodDescriptorProtoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4137)|`PBMethodDescriptorProto`|`PBMethodDescriptorProto` 的成员，承载 `PBMethodDescriptorProto`|4092|

### [`PBMethodDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4298) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodDescriptorProtoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultMethodDescriptorProto`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4299)|`@property (strong) PBMethodDescriptorProto* resultMethodDescriptorProto;`|`PBMethodDescriptorProtoBuilder` 的成员，承载 `@property (strong) PBMethodDescriptorProto* resultMethodDescriptorProto;`|4092|

### [`PBMethodDescriptorProtoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4302) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodDescriptorProtoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4473) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`javaPackage`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4474)|`@property (strong) NSString* javaPackage;`|`PBFileOptions` 的成员，承载 `@property (strong) NSString* javaPackage;`|4092|
|[`javaOuterClassname`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4475)|`@property (strong) NSString* javaOuterClassname;`|`PBFileOptions` 的成员，承载 `@property (strong) NSString* javaOuterClassname;`|4092|
|[`javaMultipleFiles`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4476)|`@property BOOL javaMultipleFiles;`|`PBFileOptions` 的成员，承载 `@property BOOL javaMultipleFiles;`|4092|
|[`javaGenerateEqualsAndHash`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4477)|`@property BOOL javaGenerateEqualsAndHash;`|`PBFileOptions` 的成员，承载 `@property BOOL javaGenerateEqualsAndHash;`|4092|
|[`javaStringCheckUtf8`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4478)|`@property BOOL javaStringCheckUtf8;`|`PBFileOptions` 的成员，承载 `@property BOOL javaStringCheckUtf8;`|4092|
|[`optimizeFor`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4479)|`@property PBFileOptionsOptimizeMode optimizeFor;`|`PBFileOptions` 的成员，承载 `@property PBFileOptionsOptimizeMode optimizeFor;`|4092|
|[`goPackage`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4480)|`@property (strong) NSString* goPackage;`|`PBFileOptions` 的成员，承载 `@property (strong) NSString* goPackage;`|4092|
|[`ccGenericServices`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4481)|`@property BOOL ccGenericServices;`|`PBFileOptions` 的成员，承载 `@property BOOL ccGenericServices;`|4092|
|[`javaGenericServices`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4482)|`@property BOOL javaGenericServices;`|`PBFileOptions` 的成员，承载 `@property BOOL javaGenericServices;`|4092|
|[`pyGenericServices`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4483)|`@property BOOL pyGenericServices;`|`PBFileOptions` 的成员，承载 `@property BOOL pyGenericServices;`|4092|
|[`deprecated`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4484)|`@property BOOL deprecated;`|`PBFileOptions` 的成员，承载 `@property BOOL deprecated;`|4092|
|[`uninterpretedOptionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4485)|`@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|`PBFileOptions` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|4092|

### [`PBFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4488) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFileOptions`；代表操作：`hasJavaPackage`、`setHasJavaPackage`、`hasJavaOuterClassname`、`setHasJavaOuterClassname`、`hasJavaMultipleFiles`、`setHasJavaMultipleFiles`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBFileOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4620)|`PBFileOptions`|`PBFileOptions` 的成员，承载 `PBFileOptions`|4092|

### [`PBFileOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4962) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFileOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4963)|`@property (strong) PBFileOptions* resultFileOptions;`|`PBFileOptionsBuilder` 的成员，承载 `@property (strong) PBFileOptions* resultFileOptions;`|4092|

### [`PBFileOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L4966) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFileOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBMessageOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5319) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMessageOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`messageSetWireFormat`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5320)|`@property BOOL messageSetWireFormat;`|`PBMessageOptions` 的成员，承载 `@property BOOL messageSetWireFormat;`|4092|
|[`noStandardDescriptorAccessor`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5321)|`@property BOOL noStandardDescriptorAccessor;`|`PBMessageOptions` 的成员，承载 `@property BOOL noStandardDescriptorAccessor;`|4092|
|[`deprecated`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5322)|`@property BOOL deprecated;`|`PBMessageOptions` 的成员，承载 `@property BOOL deprecated;`|4092|
|[`uninterpretedOptionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5323)|`@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|`PBMessageOptions` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|4092|

### [`PBMessageOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5326) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMessageOptions`；代表操作：`hasMessageSetWireFormat`、`setHasMessageSetWireFormat`、`messageSetWireFormat`、`setMessageSetWireFormat`、`hasNoStandardDescriptorAccessor`、`setHasNoStandardDescriptorAccessor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBMessageOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5374)|`PBMessageOptions`|`PBMessageOptions` 的成员，承载 `PBMessageOptions`|4092|

### [`PBMessageOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5557) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMessageOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultMessageOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5558)|`@property (strong) PBMessageOptions* resultMessageOptions;`|`PBMessageOptionsBuilder` 的成员，承载 `@property (strong) PBMessageOptions* resultMessageOptions;`|4092|

### [`PBMessageOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5561) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMessageOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBFieldOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5725) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ctype`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5726)|`@property PBFieldOptionsCType ctype;`|`PBFieldOptions` 的成员，承载 `@property PBFieldOptionsCType ctype;`|4092|
|[`packed`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5727)|`@property BOOL packed;`|`PBFieldOptions` 的成员，承载 `@property BOOL packed;`|4092|
|[`lazy`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5728)|`@property BOOL lazy;`|`PBFieldOptions` 的成员，承载 `@property BOOL lazy;`|4092|
|[`deprecated`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5729)|`@property BOOL deprecated;`|`PBFieldOptions` 的成员，承载 `@property BOOL deprecated;`|4092|
|[`experimentalMapKey`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5730)|`@property (strong) NSString* experimentalMapKey;`|`PBFieldOptions` 的成员，承载 `@property (strong) NSString* experimentalMapKey;`|4092|
|[`weak`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5731)|`@property BOOL weak;`|`PBFieldOptions` 的成员，承载 `@property BOOL weak;`|4092|
|[`uninterpretedOptionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5732)|`@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|`PBFieldOptions` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|4092|

### [`PBFieldOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5735) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldOptions`；代表操作：`hasCtype`、`setHasCtype`、`hasPacked`、`setHasPacked`、`packed`、`setPacked`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBFieldOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L5812)|`PBFieldOptions`|`PBFieldOptions` 的成员，承载 `PBFieldOptions`|4092|

### [`PBFieldOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6069) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultFieldOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6070)|`@property (strong) PBFieldOptions* resultFieldOptions;`|`PBFieldOptionsBuilder` 的成员，承载 `@property (strong) PBFieldOptions* resultFieldOptions;`|4092|

### [`PBFieldOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6073) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBFieldOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBEnumOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6311) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`allowAlias`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6312)|`@property BOOL allowAlias;`|`PBEnumOptions` 的成员，承载 `@property BOOL allowAlias;`|4092|
|[`deprecated`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6313)|`@property BOOL deprecated;`|`PBEnumOptions` 的成员，承载 `@property BOOL deprecated;`|4092|
|[`uninterpretedOptionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6314)|`@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|`PBEnumOptions` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|4092|

### [`PBEnumOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6317) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumOptions`；代表操作：`hasAllowAlias`、`setHasAllowAlias`、`allowAlias`、`setAllowAlias`、`hasDeprecated`、`setHasDeprecated`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBEnumOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6352)|`PBEnumOptions`|`PBEnumOptions` 的成员，承载 `PBEnumOptions`|4092|

### [`PBEnumOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6518) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultEnumOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6519)|`@property (strong) PBEnumOptions* resultEnumOptions;`|`PBEnumOptionsBuilder` 的成员，承载 `@property (strong) PBEnumOptions* resultEnumOptions;`|4092|

### [`PBEnumOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6522) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBEnumValueOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6663) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deprecated`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6664)|`@property BOOL deprecated;`|`PBEnumValueOptions` 的成员，承载 `@property BOOL deprecated;`|4092|
|[`uninterpretedOptionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6665)|`@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|`PBEnumValueOptions` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|4092|

### [`PBEnumValueOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6668) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueOptions`；代表操作：`hasDeprecated`、`setHasDeprecated`、`deprecated`、`setDeprecated`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBEnumValueOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6690)|`PBEnumValueOptions`|`PBEnumValueOptions` 的成员，承载 `PBEnumValueOptions`|4092|

### [`PBEnumValueOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6839) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultEnumValueOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6840)|`@property (strong) PBEnumValueOptions* resultEnumValueOptions;`|`PBEnumValueOptionsBuilder` 的成员，承载 `@property (strong) PBEnumValueOptions* resultEnumValueOptions;`|4092|

### [`PBEnumValueOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6843) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBEnumValueOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBServiceOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6961) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deprecated`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6962)|`@property BOOL deprecated;`|`PBServiceOptions` 的成员，承载 `@property BOOL deprecated;`|4092|
|[`uninterpretedOptionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6963)|`@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|`PBServiceOptions` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|4092|

### [`PBServiceOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6966) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceOptions`；代表操作：`hasDeprecated`、`setHasDeprecated`、`deprecated`、`setDeprecated`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBServiceOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L6988)|`PBServiceOptions`|`PBServiceOptions` 的成员，承载 `PBServiceOptions`|4092|

### [`PBServiceOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7137) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultServiceOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7138)|`@property (strong) PBServiceOptions* resultServiceOptions;`|`PBServiceOptionsBuilder` 的成员，承载 `@property (strong) PBServiceOptions* resultServiceOptions;`|4092|

### [`PBServiceOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7141) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBServiceOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBMethodOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7259) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deprecated`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7260)|`@property BOOL deprecated;`|`PBMethodOptions` 的成员，承载 `@property BOOL deprecated;`|4092|
|[`uninterpretedOptionArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7261)|`@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|`PBMethodOptions` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOption*> * uninterpretedOptionArray;`|4092|

### [`PBMethodOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7264) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodOptions`；代表操作：`hasDeprecated`、`setHasDeprecated`、`deprecated`、`setDeprecated`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBMethodOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7286)|`PBMethodOptions`|`PBMethodOptions` 的成员，承载 `PBMethodOptions`|4092|

### [`PBMethodOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7435) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultMethodOptions`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7436)|`@property (strong) PBMethodOptions* resultMethodOptions;`|`PBMethodOptionsBuilder` 的成员，承载 `@property (strong) PBMethodOptions* resultMethodOptions;`|4092|

### [`PBMethodOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7439) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMethodOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBUninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7557) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOption`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nameArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7558)|`@property (strong) NSMutableArray<PBUninterpretedOptionNamePart*> * nameArray;`|`PBUninterpretedOption` 的成员，承载 `@property (strong) NSMutableArray<PBUninterpretedOptionNamePart*> * nameArray;`|4092|
|[`identifierValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7559)|`@property (strong) NSString* identifierValue;`|`PBUninterpretedOption` 的成员，承载 `@property (strong) NSString* identifierValue;`|4092|
|[`positiveIntValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7560)|`@property UInt64 positiveIntValue;`|`PBUninterpretedOption` 的成员，承载 `@property UInt64 positiveIntValue;`|4092|
|[`negativeIntValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7561)|`@property SInt64 negativeIntValue;`|`PBUninterpretedOption` 的成员，承载 `@property SInt64 negativeIntValue;`|4092|
|[`doubleValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7562)|`@property Float64 doubleValue;`|`PBUninterpretedOption` 的成员，承载 `@property Float64 doubleValue;`|4092|
|[`stringValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7563)|`@property (strong) NSData* stringValue;`|`PBUninterpretedOption` 的成员，承载 `@property (strong) NSData* stringValue;`|4092|
|[`aggregateValue`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7564)|`@property (strong) NSString* aggregateValue;`|`PBUninterpretedOption` 的成员，承载 `@property (strong) NSString* aggregateValue;`|4092|

### [`PBUninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7567) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOption`；代表操作：`hasIdentifierValue`、`setHasIdentifierValue`、`hasPositiveIntValue`、`setHasPositiveIntValue`、`hasNegativeIntValue`、`setHasNegativeIntValue`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBUninterpretedOptionInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7624)|`PBUninterpretedOption`|`PBUninterpretedOption` 的成员，承载 `PBUninterpretedOption`|4092|

### [`PBUninterpretedOptionNamePart`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7844) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionNamePart`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`namePart`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7845)|`@property (strong) NSString* namePart;`|`PBUninterpretedOptionNamePart` 的成员，承载 `@property (strong) NSString* namePart;`|4092|
|[`isExtension`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7846)|`@property BOOL isExtension;`|`PBUninterpretedOptionNamePart` 的成员，承载 `@property BOOL isExtension;`|4092|

### [`PBUninterpretedOptionNamePart`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7849) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionNamePart`；代表操作：`hasNamePart`、`setHasNamePart`、`hasIsExtension`、`setHasIsExtension`、`isExtension`、`setIsExtension`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBUninterpretedOptionNamePartInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L7877)|`PBUninterpretedOptionNamePart`|`PBUninterpretedOptionNamePart` 的成员，承载 `PBUninterpretedOptionNamePart`|4092|

### [`PBUninterpretedOptionNamePartBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8000) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionNamePartBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultNamePart`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8001)|`@property (strong) PBUninterpretedOptionNamePart* resultNamePart;`|`PBUninterpretedOptionNamePartBuilder` 的成员，承载 `@property (strong) PBUninterpretedOptionNamePart* resultNamePart;`|4092|

### [`PBUninterpretedOptionNamePartBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8004) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionNamePartBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBUninterpretedOptionBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8110) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultUninterpretedOption`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8111)|`@property (strong) PBUninterpretedOption* resultUninterpretedOption;`|`PBUninterpretedOptionBuilder` 的成员，承载 `@property (strong) PBUninterpretedOption* resultUninterpretedOption;`|4092|

### [`PBUninterpretedOptionBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8114) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBUninterpretedOptionBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBSourceCodeInfo`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8346) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`locationArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8347)|`@property (strong) NSMutableArray<PBSourceCodeInfoLocation*> * locationArray;`|`PBSourceCodeInfo` 的成员，承载 `@property (strong) NSMutableArray<PBSourceCodeInfoLocation*> * locationArray;`|4092|

### [`PBSourceCodeInfo`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8350) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfo`；代表操作：`init`、`initialize`、`defaultInstance`、`location`、`locationAtIndex`、`isInitialized`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBSourceCodeInfoInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8359)|`PBSourceCodeInfo`|`PBSourceCodeInfo` 的成员，承载 `PBSourceCodeInfo`|4092|

### [`PBSourceCodeInfoLocation`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8469) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoLocation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pathArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8470)|`@property (strong) PBAppendableArray * pathArray;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (strong) PBAppendableArray * pathArray;`|4092|
|[`spanArray`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8471)|`@property (strong) PBAppendableArray * spanArray;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (strong) PBAppendableArray * spanArray;`|4092|
|[`leadingComments`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8472)|`@property (strong) NSString* leadingComments;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (strong) NSString* leadingComments;`|4092|
|[`trailingComments`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8473)|`@property (strong) NSString* trailingComments;`|`PBSourceCodeInfoLocation` 的成员，承载 `@property (strong) NSString* trailingComments;`|4092|

### [`PBSourceCodeInfoLocation`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8476) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoLocation`；代表操作：`hasLeadingComments`、`setHasLeadingComments`、`hasTrailingComments`、`setHasTrailingComments`、`init`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultPBSourceCodeInfoLocationInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8503)|`PBSourceCodeInfoLocation`|`PBSourceCodeInfoLocation` 的成员，承载 `PBSourceCodeInfoLocation`|4092|

### [`PBSourceCodeInfoLocationBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8704) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoLocationBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultLocation`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8705)|`@property (strong) PBSourceCodeInfoLocation* resultLocation;`|`PBSourceCodeInfoLocationBuilder` 的成员，承载 `@property (strong) PBSourceCodeInfoLocation* resultLocation;`|4092|

### [`PBSourceCodeInfoLocationBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8708) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoLocationBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

### [`PBSourceCodeInfoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8902) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultSourceCodeInfo`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8903)|`@property (strong) PBSourceCodeInfo* resultSourceCodeInfo;`|`PBSourceCodeInfoBuilder` 的成员，承载 `@property (strong) PBSourceCodeInfo* resultSourceCodeInfo;`|4092|

### [`PBSourceCodeInfoBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m#L8906) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBSourceCodeInfoBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

## 4093 · [`samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4084`、`4094`、`4096`、`4117`。下游：`4097`、`4103`。

### [`PBExtendableMessage`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.h#L57) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBExtendableMessage`；代表操作：`hasExtension`、`getExtension`、`extensionsAreInitialized`、`extensionsSerializedSize`、`writeExtensionsToCodedOutputStream`、`writeExtensionDescriptionToMutableString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`extensionMap`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.h#L63)|`@property (strong) NSMutableDictionary* extensionMap;`|`PBExtendableMessage` 的成员，承载 `@property (strong) NSMutableDictionary* extensionMap;`|4093|
|[`extensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.h#L64)|`@property (strong) NSMutableDictionary* extensionRegistry;`|`PBExtendableMessage` 的成员，承载 `@property (strong) NSMutableDictionary* extensionRegistry;`|4093|

## 4094 · [`samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.m`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4093`、`4097`。

### [`PBExtendableMessage`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.m#L22) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBExtendableMessage`；代表操作：`isInitialized`、`extensionsAreInitialized`、`getExtension`、`ensureExtensionIsRegistered`、`hasExtension`、`writeExtensionsToCodedOutputStream`。

## 4095 · [`samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4084`、`4090`、`4096`、`4117`。下游：`4097`、`4105`。

### [`匿名@22`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.h#L22) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@22`；代表操作：—。

### [`PBExtendableMessageBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.h#L61) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBExtendableMessageBuilder`；代表操作：`getExtension`、`hasExtension`、`setExtension`、`addExtension`、`clearExtension`、`mergeExtensionFields`。

## 4096 · [`samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4093`、`4095`、`4098`、`4128`。

### [`PBExtendableMessageBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.m#L24) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBExtendableMessageBuilder`；代表操作：`internalGetResult`、`parseUnknownField`、`getExtension`、`hasExtension`、`setExtension`、`addExtension`。

## 4097 · [`samples/Mac/Proto/ProtocolBuffers/ExtensionField.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4089`、`4093`、`4094`、`4095`、`4098`、`4110`、`4117`。下游：`4128`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`匿名@22`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h#L22) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@22`；代表操作：—。

### [`匿名@23`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h#L23) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@23`；代表操作：—。

### [`匿名@24`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h#L24) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@24`；代表操作：—。

### [`PBExtensionField`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h#L26) · protocol_declaration

macOS 样例 / 消息模型 / 消息运行时 · `PBExtensionField`；代表操作：`fieldNumber`、`wireType`、`isRepeated`、`extendedClass`、`defaultValue`、`mergeFromCodedInputStream`。

## 4098 · [`samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4083`、`4084`、`4096`、`4099`、`4109`、`4117`。下游：`4097`。

### [`PBExtensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.h#L74) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBExtensionRegistry`；代表操作：`emptyRegistry`、`getExtension`、`initWithClassMap`、`keyForClass`。

## 4099 · [`samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4098`。

### [`PBExtensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m#L20) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBExtensionRegistry`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`classMap`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m#L21)|`@property (strong) NSDictionary* classMap;`|`PBExtensionRegistry` 的成员，承载 `@property (strong) NSDictionary* classMap;`|4099|

### [`PBExtensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m#L24) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBExtensionRegistry`；代表操作：`initialize`、`initWithClassMap`、`keyForClass`、`emptyRegistry`、`getExtension`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`emptyRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m#L29)|`PBExtensionRegistry`|`PBExtensionRegistry` 的成员，承载 `PBExtensionRegistry`|4099|

## 4100 · [`samples/Mac/Proto/ProtocolBuffers/Field.h`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4101`、`4111`、`4112`、`4117`、`4123`、`4125`。下游：`Foundation/Foundation.h`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`匿名@22`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L22) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@22`；代表操作：—。

### [`PBField`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L24) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBField`；代表操作：`defaultInstance`、`getSerializedSize`、`getSerializedSizeAsMessageSetExtension`、`writeTo`、`writeAsMessageSetExtensionTo`、`writeDescriptionFor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`varintArray`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L34)|`@property (nonatomic,strong,readonly) PBArray * varintArray;`|`PBField` 的成员，承载 `@property (nonatomic,strong,readonly) PBArray * varintArray;`|4100|
|[`fixed32Array`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L35)|`@property (nonatomic,strong,readonly) PBArray * fixed32Array;`|`PBField` 的成员，承载 `@property (nonatomic,strong,readonly) PBArray * fixed32Array;`|4100|
|[`fixed64Array`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L36)|`@property (nonatomic,strong,readonly) PBArray * fixed64Array;`|`PBField` 的成员，承载 `@property (nonatomic,strong,readonly) PBArray * fixed64Array;`|4100|
|[`lengthDelimitedArray`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L37)|`@property (nonatomic,strong,readonly) NSArray * lengthDelimitedArray;`|`PBField` 的成员，承载 `@property (nonatomic,strong,readonly) NSArray * lengthDelimitedArray;`|4100|
|[`groupArray`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h#L38)|`@property (nonatomic,strong,readonly) NSArray * groupArray;`|`PBField` 的成员，承载 `@property (nonatomic,strong,readonly) NSArray * groupArray;`|4100|

## 4101 · [`samples/Mac/Proto/ProtocolBuffers/Field.m`](../../../samples/Mac/Proto/ProtocolBuffers/Field.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4087`、`4100`、`4115`、`4122`、`4126`。

### [`PBField`](../../../samples/Mac/Proto/ProtocolBuffers/Field.m#L25) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBField`；代表操作：`initialize`、`defaultInstance`、`getSerializedSize`、`getSerializedSizeAsMessageSetExtension`、`writeTo`、`writeDescriptionFor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sDefaultInstance`](../../../samples/Mac/Proto/ProtocolBuffers/Field.m#L33)|`PBField`|`PBField` 的成员，承载 `PBField`|4101|

## 4102 · [`samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4084`。下游：—。

### [`匿名@22`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L22) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@22`；代表操作：—。

### [`匿名@23`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L23) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@23`；代表操作：—。

### [`匿名@24`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L24) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@24`；代表操作：—。

### [`匿名@25`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L25) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@25`；代表操作：—。

### [`匿名@26`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L26) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@26`；代表操作：—。

### [`匿名@27`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L27) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@27`；代表操作：—。

### [`匿名@28`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L28) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@28`；代表操作：—。

### [`匿名@29`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L29) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@29`；代表操作：—。

### [`匿名@30`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L30) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@30`；代表操作：—。

### [`匿名@31`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L31) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@31`；代表操作：—。

### [`匿名@32`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L32) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@32`；代表操作：—。

### [`匿名@33`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L33) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@33`；代表操作：—。

### [`匿名@34`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L34) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@34`；代表操作：—。

### [`匿名@35`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h#L35) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@35`；代表操作：—。

## 4103 · [`samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4084`、`4093`、`4104`、`4106`、`4117`。下游：`4080`。

### [`匿名@28`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h#L28) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@28`；代表操作：—。

### [`匿名@29`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h#L29) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@29`；代表操作：—。

### [`GeneratedMessageProtocol`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h#L30) · protocol_declaration

macOS 样例 / 消息模型 / 消息运行时 · `GeneratedMessageProtocol`；代表操作：`parseFromData`、`parseFromInputStream`、`parseFromCodedInputStream`。

### [`PBGeneratedMessage`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h#L39) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBGeneratedMessage`；代表操作：—。

## 4104 · [`samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.m`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4103`、`4122`。

### [`PBGeneratedMessage`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.m#L22) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBGeneratedMessage`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`unknownFields`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.m#L23)|`@property (strong) PBUnknownFieldSet* unknownFields;`|`PBGeneratedMessage` 的成员，承载 `@property (strong) PBUnknownFieldSet* unknownFields;`|4104|

### [`PBGeneratedMessage`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.m#L27) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBGeneratedMessage`；代表操作：`init`。

## 4105 · [`samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4084`、`4095`、`4106`、`4117`。下游：`4082`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`PBGeneratedMessageBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.h#L22) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBGeneratedMessageBuilder`；代表操作：`parseUnknownField`、`checkInitialized`。

## 4106 · [`samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4103`、`4105`、`4107`、`4108`、`4122`、`4124`。

### [`PBGeneratedMessage`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.m#L27) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBGeneratedMessage`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`unknownFields`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.m#L28)|`@property (strong) PBUnknownFieldSet* unknownFields;`|`PBGeneratedMessage` 的成员，承载 `@property (strong) PBUnknownFieldSet* unknownFields;`|4106|

### [`PBGeneratedMessageBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.m#L32) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBGeneratedMessageBuilder`；代表操作：`internalGetResult`、`checkInitialized`、`unknownFields`、`setUnknownFields`、`mergeUnknownFields`、`isInitialized`。

## 4107 · [`samples/Mac/Proto/ProtocolBuffers/Message.h`](../../../samples/Mac/Proto/ProtocolBuffers/Message.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4080`、`4088`、`4106`、`4108`、`4117`、`4126`。下游：`Foundation/Foundation.h`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/Message.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/Message.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`PBMessage`](../../../samples/Mac/Proto/ProtocolBuffers/Message.h#L29) · protocol_declaration

macOS 样例 / 消息模型 / 消息运行时 · `PBMessage`；代表操作：`defaultInstance`、`unknownFields`、`serializedSize`、`isInitialized`、`writeToCodedOutputStream`、`writeToOutputStream`。

## 4108 · [`samples/Mac/Proto/ProtocolBuffers/MessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/MessageBuilder.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4082`、`4083`、`4084`、`4086`、`4090`、`4106`、`4117`、`4124`。下游：`4107`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/MessageBuilder.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/MessageBuilder.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`PBMessageBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/MessageBuilder.h#L26) · protocol_declaration

macOS 样例 / 消息模型 / 消息运行时 · `PBMessageBuilder`；代表操作：`clear`、`build`、`buildPartial`、`clone`、`isInitialized`、`defaultInstance`。

## 4109 · [`samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.h`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4110`、`4117`。下游：`4098`。

### [`PBMutableExtensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.h#L20) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMutableExtensionRegistry`；代表操作：`registry`、`addExtension`。

## 4110 · [`samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.m`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4097`、`4109`。

### [`PBMutableExtensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.m#L22) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMutableExtensionRegistry`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutableClassMap`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.m#L23)|`@property (strong) NSMutableDictionary* mutableClassMap;`|`PBMutableExtensionRegistry` 的成员，承载 `@property (strong) NSMutableDictionary* mutableClassMap;`|4110|

### [`PBMutableExtensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.m#L26) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMutableExtensionRegistry`；代表操作：`initWithClassMap`、`registry`、`addExtension`。

## 4111 · [`samples/Mac/Proto/ProtocolBuffers/MutableField.h`](../../../samples/Mac/Proto/ProtocolBuffers/MutableField.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4112`、`4117`、`4125`。下游：`4100`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/MutableField.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`PBMutableField`](../../../samples/Mac/Proto/ProtocolBuffers/MutableField.h#L22) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBMutableField`；代表操作：`field`、`mergeFromField`、`clear`、`addVarint`、`addFixed32`、`addFixed64`。

## 4112 · [`samples/Mac/Proto/ProtocolBuffers/MutableField.m`](../../../samples/Mac/Proto/ProtocolBuffers/MutableField.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4100`、`4111`、`4115`。

### [`PBMutableField`](../../../samples/Mac/Proto/ProtocolBuffers/MutableField.m#L23) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBMutableField`；代表操作：`field`、`clear`、`mergeFromField`、`addVarint`、`addFixed32`、`addFixed64`。

## 4113 · [`samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4114`、`4117`。下游：`4091`、`4117`。

### [`匿名@8`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L8) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@8`；代表操作：—。

### [`匿名@9`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L9) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@9`；代表操作：—。

### [`匿名@10`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L10) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@10`；代表操作：—。

### [`匿名@11`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L11) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@11`；代表操作：—。

### [`匿名@12`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L12) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@12`；代表操作：—。

### [`匿名@13`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L13) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@13`；代表操作：—。

### [`匿名@14`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L14) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@14`；代表操作：—。

### [`匿名@15`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L15) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@15`；代表操作：—。

### [`匿名@16`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L16) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@16`；代表操作：—。

### [`匿名@17`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L17) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@17`；代表操作：—。

### [`匿名@18`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L18) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@18`；代表操作：—。

### [`匿名@19`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L19) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@19`；代表操作：—。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`匿名@22`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L22) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@22`；代表操作：—。

### [`匿名@23`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L23) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@23`；代表操作：—。

### [`匿名@24`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L24) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@24`；代表操作：—。

### [`匿名@25`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L25) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@25`；代表操作：—。

### [`匿名@26`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L26) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@26`；代表操作：—。

### [`匿名@27`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L27) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@27`；代表操作：—。

### [`匿名@28`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L28) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@28`；代表操作：—。

### [`匿名@29`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L29) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@29`；代表操作：—。

### [`匿名@30`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L30) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@30`；代表操作：—。

### [`匿名@31`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L31) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@31`；代表操作：—。

### [`匿名@32`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L32) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@32`；代表操作：—。

### [`匿名@33`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L33) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@33`；代表操作：—。

### [`匿名@34`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L34) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@34`；代表操作：—。

### [`匿名@35`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L35) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@35`；代表操作：—。

### [`匿名@36`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L36) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@36`；代表操作：—。

### [`匿名@37`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L37) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@37`；代表操作：—。

### [`匿名@38`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L38) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@38`；代表操作：—。

### [`匿名@39`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L39) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@39`；代表操作：—。

### [`匿名@40`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L40) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@40`；代表操作：—。

### [`匿名@41`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L41) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@41`；代表操作：—。

### [`匿名@42`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L42) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@42`；代表操作：—。

### [`匿名@43`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L43) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@43`；代表操作：—。

### [`匿名@44`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L44) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@44`；代表操作：—。

### [`匿名@45`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L45) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@45`；代表操作：—。

### [`匿名@46`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L46) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@46`；代表操作：—。

### [`匿名@47`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L47) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@47`；代表操作：—。

### [`匿名@48`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L48) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@48`；代表操作：—。

### [`匿名@49`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L49) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@49`；代表操作：—。

### [`匿名@50`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L50) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@50`；代表操作：—。

### [`匿名@51`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L51) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@51`；代表操作：—。

### [`ObjectivecDescriptorRoot`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L55) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `ObjectivecDescriptorRoot`；代表操作：`extensionRegistry`、`registerAllExtensions`、`objectivecFileOptions`。

### [`ObjectiveCFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L65) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `ObjectiveCFileOptions`；代表操作：`hasPackage`、`hasClassPrefix`、`hasRelaxCamelCase`、`relaxCamelCase`、`defaultInstance`、`isInitialized`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`package`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L77)|`@property (readonly, strong) NSString* package;`|`ObjectiveCFileOptions` 的成员，承载 `@property (readonly, strong) NSString* package;`|4113|
|[`classPrefix`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L78)|`@property (readonly, strong) NSString* classPrefix;`|`ObjectiveCFileOptions` 的成员，承载 `@property (readonly, strong) NSString* classPrefix;`|4113|

### [`ObjectiveCFileOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h#L99) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `ObjectiveCFileOptionsBuilder`；代表操作：`defaultInstance`、`clear`、`clone`、`build`、`buildPartial`、`mergeFrom`。

## 4114 · [`samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4113`。

### [`ObjectivecDescriptorRoot`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L6) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `ObjectivecDescriptorRoot`；代表操作：`extensionRegistry`、`initialize`、`registerAllExtensions`、`objectivecFileOptions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ObjectivecDescriptorRoot_objectivecFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L7)|`id<PBExtensionField>`|`ObjectivecDescriptorRoot` 的成员，承载 `id<PBExtensionField>`|4114|
|[`extensionRegistry`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L8)|`PBExtensionRegistry`|`ObjectivecDescriptorRoot` 的成员，承载 `PBExtensionRegistry`|4114|

### [`ObjectiveCFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L38) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `ObjectiveCFileOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`package`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L39)|`@property (strong) NSString* package;`|`ObjectiveCFileOptions` 的成员，承载 `@property (strong) NSString* package;`|4114|
|[`classPrefix`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L40)|`@property (strong) NSString* classPrefix;`|`ObjectiveCFileOptions` 的成员，承载 `@property (strong) NSString* classPrefix;`|4114|
|[`relaxCamelCase`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L41)|`@property BOOL relaxCamelCase;`|`ObjectiveCFileOptions` 的成员，承载 `@property BOOL relaxCamelCase;`|4114|

### [`ObjectiveCFileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L44) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `ObjectiveCFileOptions`；代表操作：`hasPackage`、`setHasPackage`、`hasClassPrefix`、`setHasClassPrefix`、`hasRelaxCamelCase`、`setHasRelaxCamelCase`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultObjectiveCFileOptionsInstance`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L80)|`ObjectiveCFileOptions`|`ObjectiveCFileOptions` 的成员，承载 `ObjectiveCFileOptions`|4114|

### [`ObjectiveCFileOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L214) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `ObjectiveCFileOptionsBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`resultObjectiveCfileOptions`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L215)|`@property (strong) ObjectiveCFileOptions* resultObjectiveCfileOptions;`|`ObjectiveCFileOptionsBuilder` 的成员，承载 `@property (strong) ObjectiveCFileOptions* resultObjectiveCfileOptions;`|4114|

### [`ObjectiveCFileOptionsBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m#L218) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `ObjectiveCFileOptionsBuilder`；代表操作：`init`、`internalGetResult`、`clear`、`clone`、`defaultInstance`、`build`。

## 4115 · [`samples/Mac/Proto/ProtocolBuffers/PBArray.h`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4101`、`4112`、`4116`、`4117`。下游：`Foundation/Foundation.h`。

### [`PBArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h#L39) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBArray`；代表操作：`count`、`boolAtIndex`、`int32AtIndex`、`enumAtIndex`、`uint32AtIndex`、`int64AtIndex`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`valueType`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h#L67)|`@property (nonatomic,assign,readonly) PBArrayValueType valueType;`|`PBArray` 的成员，承载 `@property (nonatomic,assign,readonly) PBArrayValueType valueType;`|4115|
|[`data`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h#L68)|`@property (nonatomic,assign,readonly) const void * data;`|数据|4115|
|[`count`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h#L69)|`@property (nonatomic,assign,readonly,getter`|计数|4115|

### [`PBArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h#L73) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBArray`；代表操作：`arrayByAppendingArray`、`filteredArrayUsingPredicate`。

### [`PBArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h#L79) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBArray`；代表操作：`arrayWithValueType`、`arrayWithValues`、`arrayWithArray`、`initWithValueType`、`initWithValues`、`initWithArray`。

### [`PBAppendableArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h#L92) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBAppendableArray`；代表操作：`addBool`、`addInt32`、`addUint32`、`addInt64`、`addUint64`、`addFloat`。

## 4116 · [`samples/Mac/Proto/ProtocolBuffers/PBArray.m`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4115`。

### [`_PBArrayValueTypeInfo`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m#L66) · struct_specifier

macOS 样例 / 消息模型 / 消息运行时 · `_PBArrayValueTypeInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m#L68)|`size_t`|大小|4116|
|[`setter`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m#L69)|`PBArrayValueSetter`|`_PBArrayValueTypeInfo` 的成员，承载 `PBArrayValueSetter`|4116|

### [`PBArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m#L115) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBArray`；代表操作：`initWithCount`、`copyWithZone`、`dealloc`、`description`、`count`、`data`。

### [`PBArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m#L346) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBArray`；代表操作：`filteredArrayUsingPredicate`、`arrayByAppendingArray`。

### [`PBArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m#L410) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBArray`；代表操作：`arrayWithValueType`、`arrayWithValues`、`arrayWithArray`、`initWithValueType`、`initWithValues`、`initWithArray`。

### [`PBAppendableArray`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m#L467) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBAppendableArray`；代表操作：`ensureAdditionalCapacity`、`addBool`、`addInt32`、`addUint32`、`addEnum`、`addInt64`。

## 4118 · [`samples/Mac/Proto/ProtocolBuffers/RingBuffer.h`](../../../samples/Mac/Proto/ProtocolBuffers/RingBuffer.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4088`、`4119`。下游：`Foundation/Foundation.h`。

### [`RingBuffer`](../../../samples/Mac/Proto/ProtocolBuffers/RingBuffer.h#L3) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `RingBuffer`；代表操作：`initWithData`、`appendByte`、`appendData`、`flushToOutputStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`freeSpace`](../../../samples/Mac/Proto/ProtocolBuffers/RingBuffer.h#L8)|`@property (nonatomic, readonly) UInt32 freeSpace;`|`RingBuffer` 的成员，承载 `@property (nonatomic, readonly) UInt32 freeSpace;`|4118|

## 4119 · [`samples/Mac/Proto/ProtocolBuffers/RingBuffer.m`](../../../samples/Mac/Proto/ProtocolBuffers/RingBuffer.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4118`。

### [`RingBuffer`](../../../samples/Mac/Proto/ProtocolBuffers/RingBuffer.m#L3) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `RingBuffer`；代表操作：`initWithData`、`freeSpace`、`appendByte`、`appendData`、`flushToOutputStream`。

## 4120 · [`samples/Mac/Proto/ProtocolBuffers/TextFormat.h`](../../../samples/Mac/Proto/ProtocolBuffers/TextFormat.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4121`。下游：`Foundation/Foundation.h`。

### [`PBTextFormat`](../../../samples/Mac/Proto/ProtocolBuffers/TextFormat.h#L20) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBTextFormat`；代表操作：`parseInt32`、`parseUInt32`、`parseInt64`、`parseUInt64`、`unescapeBytes`。

## 4121 · [`samples/Mac/Proto/ProtocolBuffers/TextFormat.m`](../../../samples/Mac/Proto/ProtocolBuffers/TextFormat.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4120`、`4126`。

### [`PBTextFormat`](../../../samples/Mac/Proto/ProtocolBuffers/TextFormat.m#L22) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBTextFormat`；代表操作：`allZeroes`、`isOctal`、`isDecimal`、`isHex`、`parseInteger`、`parseInt32`。

## 4122 · [`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4083`、`4084`、`4086`、`4088`、`4101`、`4104`、`4106`、`4117`、`4123`、`4125`、`4127`。下游：`Foundation/Foundation.h`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`匿名@22`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h#L22) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@22`；代表操作：—。

### [`PBUnknownFieldSet`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h#L24) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUnknownFieldSet`；代表操作：`defaultInstance`、`setWithFields`、`parseFromData`、`builder`、`builderWithUnknownFields`、`writeAsMessageSetTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fields`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h#L29)|`@property (readonly, strong) NSDictionary* fields;`|`PBUnknownFieldSet` 的成员，承载 `@property (readonly, strong) NSDictionary* fields;`|4122|

## 4123 · [`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4085`、`4087`、`4100`、`4122`、`4124`。

### [`PBUnknownFieldSet`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m#L25) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUnknownFieldSet`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fields`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m#L26)|`@property (strong) NSDictionary* fields;`|`PBUnknownFieldSet` 的成员，承载 `@property (strong) NSDictionary* fields;`|4123|

### [`PBUnknownFieldSet`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m#L30) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBUnknownFieldSet`；代表操作：`initialize`、`defaultInstance`、`initWithFields`、`setWithFields`、`hasField`、`getField`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m#L32)|`PBUnknownFieldSet`|`PBUnknownFieldSet` 的成员，承载 `PBUnknownFieldSet`|4123|

## 4124 · [`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.h)

macOS 样例 / 消息模型 / 消息运行时。上游：`4083`、`4084`、`4086`、`4088`、`4106`、`4117`、`4123`、`4125`。下游：`4108`。

### [`匿名@20`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.h#L20) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@20`；代表操作：—。

### [`匿名@21`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.h#L21) · class_declaration

macOS 样例 / 消息模型 / 消息运行时 · `匿名@21`；代表操作：—。

### [`PBUnknownFieldSetBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.h#L23) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUnknownFieldSetBuilder`；代表操作：`createBuilder`、`build`、`mergeUnknownFields`、`mergeFromCodedInputStream`、`mergeFromData`、`mergeFromInputStream`。

## 4125 · [`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m)

macOS 样例 / 消息模型 / 消息运行时。上游：—。下游：`4085`、`4100`、`4111`、`4122`、`4124`、`4128`。

### [`PBUnknownFieldSetBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m#L26) · class_interface

macOS 样例 / 消息模型 / 消息运行时 · `PBUnknownFieldSetBuilder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fields`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m#L27)|`@property (strong) NSMutableDictionary* fields;`|`PBUnknownFieldSetBuilder` 的成员，承载 `@property (strong) NSMutableDictionary* fields;`|4125|
|[`lastFieldNumber`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m#L28)|`@property SInt32 lastFieldNumber;`|`PBUnknownFieldSetBuilder` 的成员，承载 `@property SInt32 lastFieldNumber;`|4125|
|[`lastField`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m#L29)|`@property (strong) PBMutableField* lastField;`|`PBUnknownFieldSetBuilder` 的成员，承载 `@property (strong) PBMutableField* lastField;`|4125|

### [`PBUnknownFieldSetBuilder`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m#L33) · class_implementation

macOS 样例 / 消息模型 / 消息运行时 · `PBUnknownFieldSetBuilder`；代表操作：`init`、`createBuilder`、`addField`、`getFieldBuilder`、`build`、`buildPartial`。

## 4130 · [`samples/Mac/Proto/chat.proto`](../../../samples/Mac/Proto/chat.proto)

macOS 样例 / 消息模型。上游：—。下游：—。

### [`SendMessageRequest`](../../../samples/Mac/Proto/chat.proto#L4) · message

macOS 样例 / 消息模型 · `SendMessageRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/Mac/Proto/chat.proto#L5)|`required string#1`|访问凭据字段|4130|
|[`from`](../../../samples/Mac/Proto/chat.proto#L6)|`required string#2`|来源|4130|
|[`to`](../../../samples/Mac/Proto/chat.proto#L7)|`required string#3`|目标|4130|
|[`text`](../../../samples/Mac/Proto/chat.proto#L8)|`required string#4`|消息文本|4130|
|[`topic`](../../../samples/Mac/Proto/chat.proto#L9)|`required string#5`|话题标识|4130|

### [`SendMessageResponse`](../../../samples/Mac/Proto/chat.proto#L13) · message

macOS 样例 / 消息模型 · `SendMessageResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_code`](../../../samples/Mac/Proto/chat.proto#L20)|`required int32#1`|业务结果码|4130|
|[`err_msg`](../../../samples/Mac/Proto/chat.proto#L21)|`required string#2`|业务提示|4130|
|[`from`](../../../samples/Mac/Proto/chat.proto#L22)|`required string#3`|来源|4130|
|[`text`](../../../samples/Mac/Proto/chat.proto#L23)|`required string#4`|消息文本|4130|
|[`topic`](../../../samples/Mac/Proto/chat.proto#L24)|`required string#5`|话题标识|4130|

## 4131 · [`samples/Mac/Proto/main.proto`](../../../samples/Mac/Proto/main.proto)

macOS 样例 / 消息模型。上游：—。下游：—。

### [`HelloRequest`](../../../samples/Mac/Proto/main.proto#L15) · message

macOS 样例 / 消息模型 · `HelloRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/Mac/Proto/main.proto#L16)|`required string#1`|`HelloRequest` 的消息项，承载 `required string`|4131|
|[`text`](../../../samples/Mac/Proto/main.proto#L17)|`required string#2`|消息文本|4131|

### [`HelloResponse`](../../../samples/Mac/Proto/main.proto#L21) · message

macOS 样例 / 消息模型 · `HelloResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/Mac/Proto/main.proto#L22)|`required int32#1`|返回码|4131|
|[`errmsg`](../../../samples/Mac/Proto/main.proto#L23)|`optional string#2`|错误描述|4131|

### [`Conversation`](../../../samples/Mac/Proto/main.proto#L26) · message

macOS 样例 / 消息模型 · `Conversation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Mac/Proto/main.proto#L27)|`required string#1`|话题标识|4131|
|[`notice`](../../../samples/Mac/Proto/main.proto#L28)|`required string#2`|公告|4131|
|[`name`](../../../samples/Mac/Proto/main.proto#L29)|`required string#3`|名称|4131|

### [`ConversationListRequest`](../../../samples/Mac/Proto/main.proto#L32) · message

macOS 样例 / 消息模型 · `ConversationListRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/Mac/Proto/main.proto#L41)|`required string#1`|访问凭据字段|4131|
|[`type`](../../../samples/Mac/Proto/main.proto#L42)|`required int32#2`|类型|4131|

### [`ConversationListResponse`](../../../samples/Mac/Proto/main.proto#L45) · message

macOS 样例 / 消息模型 · `ConversationListResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list`](../../../samples/Mac/Proto/main.proto#L46)|`repeated Conversation#1`|集合|4131|

## 4132 · [`samples/Mac/Proto/messagepush.proto`](../../../samples/Mac/Proto/messagepush.proto)

macOS 样例 / 消息模型。上游：—。下游：—。

### [`MessagePush`](../../../samples/Mac/Proto/messagepush.proto#L4) · message

macOS 样例 / 消息模型 · `MessagePush`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Mac/Proto/messagepush.proto#L5)|`required string#1`|话题标识|4132|
|[`content`](../../../samples/Mac/Proto/messagepush.proto#L6)|`required string#2`|内容|4132|
|[`from`](../../../samples/Mac/Proto/messagepush.proto#L7)|`required string#3`|来源|4132|

## 4133 · [`samples/Mac/PublicComponentV2/app_callback.h`](../../../samples/Mac/PublicComponentV2/app_callback.h)

macOS 样例 / 回调与封包。上游：`4134`。下游：`0015`、`0017`。

### [`AppCallBack`](../../../samples/Mac/PublicComponentV2/app_callback.h#L31) · class_specifier

macOS 样例 / 回调与封包 · `AppCallBack`；基类 / 接口：`: public Callback`；代表操作：`AppCallBack`、`~AppCallBack`、`Release`、`GetAppFilePath`、`GetAccountInfo`、`GetClientVersion`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Instance`](../../../samples/Mac/PublicComponentV2/app_callback.h#L41)|`AppCallBack*`|`AppCallBack` 的成员，承载 `AppCallBack*`|4133|
|[`instance_`](../../../samples/Mac/PublicComponentV2/app_callback.h#L53)|`AppCallBack*`|`AppCallBack` 的成员，承载 `AppCallBack*`|4133|

## 4136 · [`samples/Mac/PublicComponentV2/log_crypt.h`](../../../samples/Mac/PublicComponentV2/log_crypt.h)

macOS 样例 / 回调与封包。上游：`4135`。下游：`2732`、`stdint.h`、`string`。

### [`LogCrypt`](../../../samples/Mac/PublicComponentV2/log_crypt.h#L30) · class_specifier

macOS 样例 / 回调与封包 · `LogCrypt`；代表操作：`LogCrypt`、`~LogCrypt`、`GetHeaderLen`、`GetTailerLen`、`SetHeaderInfo`、`SetTailerInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seq_`](../../../samples/Mac/PublicComponentV2/log_crypt.h#L60)|`uint16_t`|`LogCrypt` 的成员，承载 `uint16_t`|4136|

## 4137 · [`samples/Mac/PublicComponentV2/longlink_packer.cc`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc)

macOS 样例 / 回调与封包。上游：—。下游：`arpa/inet.h`、`2732`、`2990`、`3488`、`3578`、`4138`。

### [`__STNetMsgXpHeader`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc#L36) · struct_specifier

macOS 样例 / 回调与封包 · `__STNetMsgXpHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`head_length`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc#L37)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4137|
|[`client_version`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc#L38)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4137|
|[`cmdid`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc#L39)|`uint32_t`|命令号|4137|
|[`seq`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc#L40)|`uint32_t`|帧序号|4137|
|[`body_length`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc#L41)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4137|

## 4138 · [`samples/Mac/PublicComponentV2/longlink_packer.h`](../../../samples/Mac/PublicComponentV2/longlink_packer.h) †

macOS 样例 / 回调与封包。上游：`4137`。下游：`stdint.h`、`stdlib.h`。

### [`longlink_tracker`](../../../samples/Mac/PublicComponentV2/longlink_packer.h#L44) · class_specifier

macOS 样例 / 回调与封包 · `longlink_tracker`；代表操作：`~longlink_tracker`。

## 4140 · [`samples/Mac/PublicComponentV2/shortlink_packer.h`](../../../samples/Mac/PublicComponentV2/shortlink_packer.h) †

macOS 样例 / 回调与封包。上游：`4139`。下游：`map`、`string`。

### [`shortlink_tracker`](../../../samples/Mac/PublicComponentV2/shortlink_packer.h#L30) · class_specifier

macOS 样例 / 回调与封包 · `shortlink_tracker`；代表操作：`~shortlink_tracker`。

## 4141 · [`samples/Mac/PublicComponentV2/stn_callback.h`](../../../samples/Mac/PublicComponentV2/stn_callback.h)

macOS 样例 / 回调与封包。上游：`4142`。下游：`NetworkService.h`、`3492`。

### [`StnCallBack`](../../../samples/Mac/PublicComponentV2/stn_callback.h#L31) · class_specifier

macOS 样例 / 回调与封包 · `StnCallBack`；基类 / 接口：`: public Callback`；代表操作：`StnCallBack`、`~StnCallBack`、`Release`、`MakesureAuthed`、`TrafficData`、`OnNewDns`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Instance`](../../../samples/Mac/PublicComponentV2/stn_callback.h#L40)|`StnCallBack*`|`StnCallBack` 的成员，承载 `StnCallBack*`|4141|
|[`instance_`](../../../samples/Mac/PublicComponentV2/stn_callback.h#L71)|`StnCallBack*`|`StnCallBack` 的成员，承载 `StnCallBack*`|4141|
