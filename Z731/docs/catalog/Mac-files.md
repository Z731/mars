# Mac · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](Mac-types.md)

## samples/Mac/Bussiness · macOS 样例 / 业务代理与任务

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4037|[`samples/Mac/Bussiness/CGITask.h`](../../../samples/Mac/Bussiness/CGITask.h)|头文件：CGITask|`Foundation/Foundation.h`|`4038`、`4042`|
|4038|[`samples/Mac/Bussiness/CGITask.mm`](../../../samples/Mac/Bussiness/CGITask.mm)|ObjC++ 实现：CGITask|`4037`|—|
|4039|[`samples/Mac/Bussiness/CommandID.h`](../../../samples/Mac/Bussiness/CommandID.h)|头文件：CommandID|—|—|
|4040|[`samples/Mac/Bussiness/NetworkDelegate.h`](../../../samples/Mac/Bussiness/NetworkDelegate.h)|头文件：匿名@25|`4045`、`4046`|`4041`、`4042`|
|4041|[`samples/Mac/Bussiness/NetworkService.h`](../../../samples/Mac/Bussiness/NetworkService.h)|头文件：匿名@29|`Foundation/Foundation.h`、`4040`、`4043`|`4042`|
|4042|[`samples/Mac/Bussiness/NetworkService.mm`](../../../samples/Mac/Bussiness/NetworkService.mm)|ObjC++ 实现：NetworkService|`SystemConfiguration/SCNetworkReachability.h`、`app_callback.h`、`0017`、`0030`、`3518`、`3578`、`mars/xlog/xloggerbase.h`、`4037`、`4040`、`4041`、`stn_callback.h`、`stnproto_logic.h`|—|
|4043|[`samples/Mac/Bussiness/NetworkStatus.h`](../../../samples/Mac/Bussiness/NetworkStatus.h)|头文件：NetworkStatusDelegate|`Foundation/Foundation.h`|`4041`、`4044`|
|4044|[`samples/Mac/Bussiness/NetworkStatus.m`](../../../samples/Mac/Bussiness/NetworkStatus.m)|ObjC 实现：NetworkStatus|`Foundation/Foundation.h`、`SystemConfiguration/CaptiveNetwork.h`、`SystemConfiguration/SCNetworkReachability.h`、`netinet/in.h`、`4043`|—|
|4045|[`samples/Mac/Bussiness/PushNotifyDelegate.h`](../../../samples/Mac/Bussiness/PushNotifyDelegate.h)|头文件：PushNotifyDelegate|—|`4040`、`4065`、`4069`|
|4046|[`samples/Mac/Bussiness/UINotifyDelegate.h`](../../../samples/Mac/Bussiness/UINotifyDelegate.h)|头文件：UINotifyDelegate|—|`4040`|

## samples/Mac/Component · macOS 样例 / 辅助组件

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4047|[`samples/Mac/Component/LogHelper.h`](../../../samples/Mac/Component/LogHelper.h)|头文件：LogHelper|`Foundation/Foundation.h`、`mars/xlog/xloggerbase.h`|`4048`、`4049`|
|4048|[`samples/Mac/Component/LogHelper.mm`](../../../samples/Mac/Component/LogHelper.mm)|ObjC++ 实现：LogHelper|`3578`、`4047`|—|
|4049|[`samples/Mac/Component/LogUtil.h`](../../../samples/Mac/Component/LogUtil.h)|头文件：LogUtil|`Foundation/Foundation.h`、`4047`|`4050`|
|4050|[`samples/Mac/Component/LogUtil.m`](../../../samples/Mac/Component/LogUtil.m)|ObjC 实现：LogUtil|`4049`|—|

## samples/Mac/CoreUI · macOS 样例 / 窗口和控制器

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4051|[`samples/Mac/CoreUI/AppDelegate.h`](../../../samples/Mac/CoreUI/AppDelegate.h)|头文件：AppDelegate|`Cocoa/Cocoa.h`|`4052`、`4071`|
|4052|[`samples/Mac/CoreUI/AppDelegate.mm`](../../../samples/Mac/CoreUI/AppDelegate.mm)|ObjC++ 实现：AppDelegate|`NetworkService.h`、`3518`、`4051`、`4065`|—|

## samples/Mac/CoreUI/Assets.xcassets/AppIcon.appiconset · macOS 样例 / 窗口和控制器 / Assets.xcassets / AppIcon.appiconset

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4053|[`samples/Mac/CoreUI/Assets.xcassets/AppIcon.appiconset/Contents.json`](../../../samples/Mac/CoreUI/Assets.xcassets/AppIcon.appiconset/Contents.json)|结构化配置：Contents|—|—|

## samples/Mac/CoreUI/Base.lproj · macOS 样例 / 窗口和控制器 / Base.lproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4054|[`samples/Mac/CoreUI/Base.lproj/Main.storyboard`](../../../samples/Mac/CoreUI/Base.lproj/Main.storyboard)|界面布局：Main|—|—|

## samples/Mac/CoreUI · macOS 样例 / 窗口和控制器

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4055|[`samples/Mac/CoreUI/ContainerController.h`](../../../samples/Mac/CoreUI/ContainerController.h)|头文件：ContainerController|`Cocoa/Cocoa.h`|`4056`|
|4056|[`samples/Mac/CoreUI/ContainerController.m`](../../../samples/Mac/CoreUI/ContainerController.m)|ObjC 实现：ContainerController|`4055`|—|
|4057|[`samples/Mac/CoreUI/DemoEntryController.h`](../../../samples/Mac/CoreUI/DemoEntryController.h)|头文件：DemoEntryController|`Cocoa/Cocoa.h`、`Main.pb.h`|`4058`、`4061`、`4064`、`4070`|
|4058|[`samples/Mac/CoreUI/DemoEntryController.m`](../../../samples/Mac/CoreUI/DemoEntryController.m)|ObjC 实现：DemoEntryController|`4057`、`4060`、`4069`|—|
|4059|[`samples/Mac/CoreUI/Info.plist`](../../../samples/Mac/CoreUI/Info.plist)|平台配置：Info|—|—|
|4060|[`samples/Mac/CoreUI/MessagesController.h`](../../../samples/Mac/CoreUI/MessagesController.h)|头文件：MessagesController|`Cocoa/Cocoa.h`、`Main.pb.h`、`NetworkDelegate.h`、`UINotifyDelegate.h`、`4062`|`4058`、`4061`|
|4061|[`samples/Mac/CoreUI/MessagesController.m`](../../../samples/Mac/CoreUI/MessagesController.m)|ObjC 实现：MessagesController|`4057`、`4060`、`4063`|—|
|4062|[`samples/Mac/CoreUI/MessagesDelegate.h`](../../../samples/Mac/CoreUI/MessagesDelegate.h)|头文件：MessagesDelegate|`Cocoa/Cocoa.h`、`Main.pb.h`|`4060`、`4063`|
|4063|[`samples/Mac/CoreUI/MessagesTableView.h`](../../../samples/Mac/CoreUI/MessagesTableView.h)|头文件：MessagesTableView|`Cocoa/Cocoa.h`、`Main.pb.h`、`NetworkDelegate.h`、`UINotifyDelegate.h`、`4062`|`4061`、`4064`|
|4064|[`samples/Mac/CoreUI/MessagesTableView.m`](../../../samples/Mac/CoreUI/MessagesTableView.m)|ObjC 实现：MessagesTableView|`CGITask.h`、`CommandID.h`、`LogUtil.h`、`NetworkService.h`、`4057`、`4063`|—|
|4065|[`samples/Mac/CoreUI/NetworkEvent.h`](../../../samples/Mac/CoreUI/NetworkEvent.h)|头文件：NetworkEvent|`Foundation/Foundation.h`、`NetworkDelegate.h`、`4045`|`4052`、`4066`|
|4066|[`samples/Mac/CoreUI/NetworkEvent.m`](../../../samples/Mac/CoreUI/NetworkEvent.m)|ObjC 实现：NetworkEvent|`CGITask.h`、`4065`|—|
|4067|[`samples/Mac/CoreUI/PingServerController.h`](../../../samples/Mac/CoreUI/PingServerController.h)|头文件：PingServerController|`Cocoa/Cocoa.h`、`UINotifyDelegate.h`|`4068`|
|4068|[`samples/Mac/CoreUI/PingServerController.m`](../../../samples/Mac/CoreUI/PingServerController.m)|ObjC 实现：PingServerController|`CGITask.h`、`CommandID.h`、`LogUtil.h`、`Main.pb.h`、`NetworkService.h`、`4067`|—|
|4069|[`samples/Mac/CoreUI/TopicViewController.h`](../../../samples/Mac/CoreUI/TopicViewController.h)|头文件：TopicViewController|`Cocoa/Cocoa.h`、`Main.pb.h`、`UINotifyDelegate.h`、`4045`|`4058`、`4070`|
|4070|[`samples/Mac/CoreUI/TopicViewController.m`](../../../samples/Mac/CoreUI/TopicViewController.m)|ObjC 实现：TopicViewController|`CGITask.h`、`Chat.pb.h`、`CommandID.h`、`Messagepush.pb.h`、`NetworkService.h`、`4057`、`4069`|—|
|4071|[`samples/Mac/CoreUI/main.mm`](../../../samples/Mac/CoreUI/main.mm)|ObjC++ 实现：main|`Cocoa/Cocoa.h`、`Foundation/Foundation.h`、`3518`、`3578`、`mars/xlog/xloggerbase.h`、`4051`|—|

## samples/Mac/Kernel · macOS 样例 / 构建集成

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4072|[`samples/Mac/Kernel/build_libs_for_sample.py`](../../../samples/Mac/Kernel/build_libs_for_sample.py)|Python 脚本：main|`build_apple`、`glob`、`mars_utils`、`os`、`shutil`、`sys`|—|

## samples/Mac/MacDemo.xcodeproj · macOS 样例 / MacDemo.xcodeproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4073|[`samples/Mac/MacDemo.xcodeproj/project.pbxproj`](../../../samples/Mac/MacDemo.xcodeproj/project.pbxproj)|Xcode 工程：project|—|—|

## samples/Mac/Proto · macOS 样例 / 消息模型

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4074|[`samples/Mac/Proto/Chat.pb.h`](../../../samples/Mac/Proto/Chat.pb.h)|头文件：匿名@7|`4117`|`4075`|
|4075|[`samples/Mac/Proto/Chat.pb.m`](../../../samples/Mac/Proto/Chat.pb.m)|ObjC 实现：ChatRoot|`4074`|—|
|4076|[`samples/Mac/Proto/Main.pb.h`](../../../samples/Mac/Proto/Main.pb.h)|头文件：匿名@7|`4117`|`4077`|
|4077|[`samples/Mac/Proto/Main.pb.m`](../../../samples/Mac/Proto/Main.pb.m)|ObjC 实现：MainRoot|`4076`|—|
|4078|[`samples/Mac/Proto/Messagepush.pb.h`](../../../samples/Mac/Proto/Messagepush.pb.h)|头文件：匿名@7|`4117`|`4079`|
|4079|[`samples/Mac/Proto/Messagepush.pb.m`](../../../samples/Mac/Proto/Messagepush.pb.m)|ObjC 实现：MessagepushRoot|`4078`|—|

## samples/Mac/Proto/ProtocolBuffers · macOS 样例 / 消息模型 / 消息运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4080|[`samples/Mac/Proto/ProtocolBuffers/AbstractMessage.h`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessage.h)|头文件：PBAbstractMessage|`4107`|`4081`、`4090`、`4103`、`4117`|
|4081|[`samples/Mac/Proto/ProtocolBuffers/AbstractMessage.m`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessage.m)|ObjC 实现：PBAbstractMessage|`4080`、`4087`|—|
|4082|[`samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.h)|头文件：PBAbstractMessageBuilder|`4108`|`4083`、`4105`、`4117`|
|4083|[`samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/AbstractMessageBuilder.m)|ObjC 实现：PBAbstractMessageBuilder|`4082`、`4085`、`4098`、`4108`、`4122`、`4124`|—|
|4084|[`samples/Mac/Proto/ProtocolBuffers/Bootstrap.h`](../../../samples/Mac/Proto/ProtocolBuffers/Bootstrap.h)|头文件：Bootstrap|`4085`、`4087`、`4093`、`4095`、`4098`、`4102`、`4103`、`4105`、`4108`、`4122`、`4124`、`4126`|`4117`|
|4085|[`samples/Mac/Proto/ProtocolBuffers/CodedInputStream.h`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.h)|头文件：匿名@20|`Foundation/Foundation.h`|`4083`、`4084`、`4086`、`4090`、`4117`、`4123`、`4125`|
|4086|[`samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m`](../../../samples/Mac/Proto/ProtocolBuffers/CodedInputStream.m)|ObjC 实现：PBCodedInputStream|`4085`、`4108`、`4122`、`4124`、`4126`、`4128`|—|
|4087|[`samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.h`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.h)|头文件：匿名@35|`Foundation/Foundation.h`|`4081`、`4084`、`4088`、`4090`、`4101`、`4117`、`4123`|
|4088|[`samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.m`](../../../samples/Mac/Proto/ProtocolBuffers/CodedOutputStream.m)|ObjC 实现：PBCodedOutputStream|`4087`、`4107`、`4118`、`4122`、`4124`、`4126`、`4128`|—|
|4089|[`samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.h`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.h)|头文件：PBConcreteExtensionField|`4097`|`4090`、`4117`|
|4090|[`samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m`](../../../samples/Mac/Proto/ProtocolBuffers/ConcreteExtensionField.m)|ObjC 实现：PBConcreteExtensionField|`4080`、`4085`、`4087`、`4089`、`4095`、`4108`、`4126`、`4128`|—|
|4091|[`samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.h)|头文件：匿名@7|`4117`|`4092`、`4113`、`4117`|
|4092|[`samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m`](../../../samples/Mac/Proto/ProtocolBuffers/Descriptor.pb.m)|ObjC 实现：PBDescriptorRoot|`4091`|—|
|4093|[`samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.h)|头文件：PBExtendableMessage|`4097`、`4103`|`4084`、`4094`、`4096`、`4117`|
|4094|[`samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.m`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessage.m)|ObjC 实现：PBExtendableMessage|`4093`、`4097`|—|
|4095|[`samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.h)|头文件：匿名@22|`4097`、`4105`|`4084`、`4090`、`4096`、`4117`|
|4096|[`samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/ExtendableMessageBuilder.m)|ObjC 实现：PBExtendableMessageBuilder|`4093`、`4095`、`4098`、`4128`|—|
|4097|[`samples/Mac/Proto/ProtocolBuffers/ExtensionField.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionField.h)|头文件：匿名@20|`4128`|`4089`、`4093`、`4094`、`4095`、`4098`、`4110`、`4117`|
|4098|[`samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.h`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.h)|头文件：PBExtensionRegistry|`4097`|`4083`、`4084`、`4096`、`4099`、`4109`、`4117`|
|4099|[`samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m`](../../../samples/Mac/Proto/ProtocolBuffers/ExtensionRegistry.m)|ObjC 实现：PBExtensionRegistry|`4098`|—|
|4100|[`samples/Mac/Proto/ProtocolBuffers/Field.h`](../../../samples/Mac/Proto/ProtocolBuffers/Field.h)|头文件：匿名@20|`Foundation/Foundation.h`|`4101`、`4111`、`4112`、`4117`、`4123`、`4125`|
|4101|[`samples/Mac/Proto/ProtocolBuffers/Field.m`](../../../samples/Mac/Proto/ProtocolBuffers/Field.m)|ObjC 实现：PBField|`4087`、`4100`、`4115`、`4122`、`4126`|—|
|4102|[`samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h`](../../../samples/Mac/Proto/ProtocolBuffers/ForwardDeclarations.h)|头文件：匿名@22|—|`4084`|
|4103|[`samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.h)|头文件：匿名@28|`4080`|`4084`、`4093`、`4104`、`4106`、`4117`|
|4104|[`samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.m`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessage.m)|ObjC 实现：PBGeneratedMessage|`4103`、`4122`|—|
|4105|[`samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.h)|头文件：匿名@20|`4082`|`4084`、`4095`、`4106`、`4117`|
|4106|[`samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/GeneratedMessageBuilder.m)|ObjC 实现：PBGeneratedMessage|`4103`、`4105`、`4107`、`4108`、`4122`、`4124`|—|
|4107|[`samples/Mac/Proto/ProtocolBuffers/Message.h`](../../../samples/Mac/Proto/ProtocolBuffers/Message.h)|头文件：匿名@20|`Foundation/Foundation.h`|`4080`、`4088`、`4106`、`4108`、`4117`、`4126`|
|4108|[`samples/Mac/Proto/ProtocolBuffers/MessageBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/MessageBuilder.h)|头文件：匿名@20|`4107`|`4082`、`4083`、`4084`、`4086`、`4090`、`4106`、`4117`、`4124`|
|4109|[`samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.h`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.h)|头文件：PBMutableExtensionRegistry|`4098`|`4110`、`4117`|
|4110|[`samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.m`](../../../samples/Mac/Proto/ProtocolBuffers/MutableExtensionRegistry.m)|ObjC 实现：PBMutableExtensionRegistry|`4097`、`4109`|—|
|4111|[`samples/Mac/Proto/ProtocolBuffers/MutableField.h`](../../../samples/Mac/Proto/ProtocolBuffers/MutableField.h)|头文件：匿名@20|`4100`|`4112`、`4117`、`4125`|
|4112|[`samples/Mac/Proto/ProtocolBuffers/MutableField.m`](../../../samples/Mac/Proto/ProtocolBuffers/MutableField.m)|ObjC 实现：PBMutableField|`4100`、`4111`、`4115`|—|
|4113|[`samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.h)|头文件：匿名@8|`4091`、`4117`|`4114`、`4117`|
|4114|[`samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m`](../../../samples/Mac/Proto/ProtocolBuffers/ObjectivecDescriptor.pb.m)|ObjC 实现：ObjectivecDescriptorRoot|`4113`|—|
|4115|[`samples/Mac/Proto/ProtocolBuffers/PBArray.h`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.h)|头文件：PBArray|`Foundation/Foundation.h`|`4101`、`4112`、`4116`、`4117`|
|4116|[`samples/Mac/Proto/ProtocolBuffers/PBArray.m`](../../../samples/Mac/Proto/ProtocolBuffers/PBArray.m)|ObjC 实现：_PBArrayValueTypeInfo|`4115`|—|
|4117|[`samples/Mac/Proto/ProtocolBuffers/ProtocolBuffers.h`](../../../samples/Mac/Proto/ProtocolBuffers/ProtocolBuffers.h)|头文件：ProtocolBuffers|`Foundation/Foundation.h`、`4080`、`4082`、`4084`、`4085`、`4087`、`4089`、`4091`、`4093`、`4095`、`4097`、`4098`、`4100`、`4103`、`4105`、`4107`、`4108`、`4109`、`4111`、`4113`、`4115`、`4122`、`4124`、`4126`、`4128`|`4074`、`4076`、`4078`、`4091`、`4113`|
|4118|[`samples/Mac/Proto/ProtocolBuffers/RingBuffer.h`](../../../samples/Mac/Proto/ProtocolBuffers/RingBuffer.h)|头文件：RingBuffer|`Foundation/Foundation.h`|`4088`、`4119`|
|4119|[`samples/Mac/Proto/ProtocolBuffers/RingBuffer.m`](../../../samples/Mac/Proto/ProtocolBuffers/RingBuffer.m)|ObjC 实现：RingBuffer|`4118`|—|
|4120|[`samples/Mac/Proto/ProtocolBuffers/TextFormat.h`](../../../samples/Mac/Proto/ProtocolBuffers/TextFormat.h)|头文件：PBTextFormat|`Foundation/Foundation.h`|`4121`|
|4121|[`samples/Mac/Proto/ProtocolBuffers/TextFormat.m`](../../../samples/Mac/Proto/ProtocolBuffers/TextFormat.m)|ObjC 实现：PBTextFormat|`4120`、`4126`|—|
|4122|[`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.h)|头文件：匿名@20|`Foundation/Foundation.h`|`4083`、`4084`、`4086`、`4088`、`4101`、`4104`、`4106`、`4117`、`4123`、`4125`、`4127`|
|4123|[`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSet.m)|ObjC 实现：PBUnknownFieldSet|`4085`、`4087`、`4100`、`4122`、`4124`|—|
|4124|[`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.h`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.h)|头文件：匿名@20|`4108`|`4083`、`4084`、`4086`、`4088`、`4106`、`4117`、`4123`、`4125`|
|4125|[`samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m`](../../../samples/Mac/Proto/ProtocolBuffers/UnknownFieldSetBuilder.m)|ObjC 实现：PBUnknownFieldSetBuilder|`4085`、`4100`、`4111`、`4122`、`4124`、`4128`|—|
|4126|[`samples/Mac/Proto/ProtocolBuffers/Utilities.h`](../../../samples/Mac/Proto/ProtocolBuffers/Utilities.h)|头文件：Utilities|`4107`|`4084`、`4086`、`4088`、`4090`、`4101`、`4117`、`4121`、`4127`、`4129`|
|4127|[`samples/Mac/Proto/ProtocolBuffers/Utilities.m`](../../../samples/Mac/Proto/ProtocolBuffers/Utilities.m)|ObjC 实现：convertFloat64ToInt64|`4122`、`4126`、`4128`|—|
|4128|[`samples/Mac/Proto/ProtocolBuffers/WireFormat.h`](../../../samples/Mac/Proto/ProtocolBuffers/WireFormat.h)|头文件：WireFormat|`Foundation/Foundation.h`|`4086`、`4088`、`4090`、`4096`、`4097`、`4117`、`4125`、`4127`、`4129`|
|4129|[`samples/Mac/Proto/ProtocolBuffers/WireFormat.m`](../../../samples/Mac/Proto/ProtocolBuffers/WireFormat.m)|ObjC 实现：PBWireFormatMakeTag|`4126`、`4128`|—|

## samples/Mac/Proto · macOS 样例 / 消息模型

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4130|[`samples/Mac/Proto/chat.proto`](../../../samples/Mac/Proto/chat.proto)|消息契约：发信请求与响应|—|—|
|4131|[`samples/Mac/Proto/main.proto`](../../../samples/Mac/Proto/main.proto)|消息契约：HelloRequest|—|—|
|4132|[`samples/Mac/Proto/messagepush.proto`](../../../samples/Mac/Proto/messagepush.proto)|消息契约：话题推送载荷|—|—|

## samples/Mac/PublicComponentV2 · macOS 样例 / 回调与封包

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4133|[`samples/Mac/PublicComponentV2/app_callback.h`](../../../samples/Mac/PublicComponentV2/app_callback.h)|头文件：AppCallBack|`0015`、`0017`|`4134`|
|4134|[`samples/Mac/PublicComponentV2/app_callback.mm`](../../../samples/Mac/PublicComponentV2/app_callback.mm)|ObjC++ 实现：mars|`2732`、`4133`、`sstream`|—|
|4135|[`samples/Mac/PublicComponentV2/log_crypt.cc`](../../../samples/Mac/PublicComponentV2/log_crypt.cc)|C++ 实现：__GetSeq|`errno.h`、`4136`、`stdio.h`、`string.h`、`sys/time.h`、`time.h`|—|
|4136|[`samples/Mac/PublicComponentV2/log_crypt.h`](../../../samples/Mac/PublicComponentV2/log_crypt.h)|头文件：LogCrypt|`2732`、`stdint.h`、`string`|`4135`|
|4137|[`samples/Mac/PublicComponentV2/longlink_packer.cc`](../../../samples/Mac/PublicComponentV2/longlink_packer.cc)|C++ 实现：__STNetMsgXpHeader|`arpa/inet.h`、`2732`、`2990`、`3488`、`3578`、`4138`|—|
|4138|[`samples/Mac/PublicComponentV2/longlink_packer.h`](../../../samples/Mac/PublicComponentV2/longlink_packer.h)|头文件：longlink_tracker|`stdint.h`、`stdlib.h`|`4137`|
|4139|[`samples/Mac/PublicComponentV2/shortlink_packer.cc`](../../../samples/Mac/PublicComponentV2/shortlink_packer.cc)|C++ 实现：shortlink_packer|`2785`、`4140`|—|
|4140|[`samples/Mac/PublicComponentV2/shortlink_packer.h`](../../../samples/Mac/PublicComponentV2/shortlink_packer.h)|头文件：shortlink_tracker|`map`、`string`|`4139`|
|4141|[`samples/Mac/PublicComponentV2/stn_callback.h`](../../../samples/Mac/PublicComponentV2/stn_callback.h)|头文件：StnCallBack|`NetworkService.h`、`3492`|`4142`|
|4142|[`samples/Mac/PublicComponentV2/stn_callback.mm`](../../../samples/Mac/PublicComponentV2/stn_callback.mm)|ObjC++ 实现：mars|`NetworkService.h`、`2732`、`3488`、`3578`、`4141`|—|
|4143|[`samples/Mac/PublicComponentV2/stnproto_logic.h`](../../../samples/Mac/PublicComponentV2/stnproto_logic.h)|头文件：stnproto_logic|`stdint.h`|—|
