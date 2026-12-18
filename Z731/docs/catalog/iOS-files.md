# iOS · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](iOS-types.md)

## samples/iOS · iOS 接入

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4682|[`samples/iOS/.gitignore`](../../../samples/iOS/.gitignore)|工程文件：忽略本地构建输出|—|—|

## samples/iOS/XloggerSwiftDemo/Kernel · iOS 接入 / Swift 日志 / 构建集成

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4683|[`samples/iOS/XloggerSwiftDemo/Kernel/build_libs_for_sample.py`](../../../samples/iOS/XloggerSwiftDemo/Kernel/build_libs_for_sample.py)|Python 脚本：main|`build_apple`、`glob`、`mars_utils`、`os`、`shutil`、`sys`|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo.xcodeproj · iOS 接入 / Swift 日志 / XloggerSwiftDemo.xcodeproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4684|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo.xcodeproj/project.pbxproj`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo.xcodeproj/project.pbxproj)|Xcode 工程：project|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo.xcodeproj/project.xcworkspace · iOS 接入 / Swift 日志 / XloggerSwiftDemo.xcodeproj / project.xcworkspace

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4685|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo.xcodeproj/project.xcworkspace/contents.xcworkspacedata`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo.xcodeproj/project.xcworkspace/contents.xcworkspacedata)|工程文件：contents|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo · iOS 接入 / Swift 日志

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4686|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/AppDelegate.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/AppDelegate.swift)|Swift 实现：AppDelegate|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge · iOS 接入 / Swift 日志 / Appender2SwiftBridge

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4687|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.h)|头文件：JinkeyMarsBridge|`Foundation/Foundation.h`、`LogUtil.h`、`stdio.h`|`4688`|
|4688|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.mm`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Appender2SwiftBridge/appender-swift-bridge.mm)|ObjC++ 实现：JinkeyMarsBridge|`3518`、`3578`、`4687`、`sys/xattr.h`|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/AppIcon.appiconset · iOS 接入 / Swift 日志 / Assets.xcassets / AppIcon.appiconset

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4689|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/AppIcon.appiconset/Contents.json`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/AppIcon.appiconset/Contents.json)|结构化配置：Contents|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets · iOS 接入 / Swift 日志 / Assets.xcassets

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4690|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/Contents.json`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/Contents.json)|结构化配置：Contents|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/qr.imageset · iOS 接入 / Swift 日志 / Assets.xcassets / qr.imageset

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4691|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/qr.imageset/Contents.json`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Assets.xcassets/qr.imageset/Contents.json)|结构化配置：Contents|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Base.lproj · iOS 接入 / Swift 日志 / Base.lproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4692|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Base.lproj/LaunchScreen.storyboard`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Base.lproj/LaunchScreen.storyboard)|界面布局：LaunchScreen|—|—|
|4693|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Base.lproj/Main.storyboard`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Base.lproj/Main.storyboard)|界面布局：Main|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component · iOS 接入 / Swift 日志 / 辅助组件

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4694|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.h)|头文件：LogHelper|`Foundation/Foundation.h`、`mars/xlog/xloggerbase.h`|`4695`、`4696`|
|4695|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.mm`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogHelper.mm)|ObjC++ 实现：LogHelper|`3578`、`4694`|—|
|4696|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.h)|头文件：LogUtil|`Foundation/Foundation.h`、`4694`|`4697`|
|4697|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.m`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/LogUtil.m)|ObjC 实现：LogUtil|`4696`|—|
|4698|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.cc`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.cc)|C++ 实现：__GetSeq|`errno.h`、`4699`、`stdio.h`、`string.h`、`sys/time.h`、`time.h`|—|
|4699|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Component/log_crypt.h)|头文件：LogCrypt|`2732`、`stdint.h`、`string`|`4698`|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo · iOS 接入 / Swift 日志

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4700|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Info.plist`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/Info.plist)|平台配置：Info|—|—|
|4701|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/ViewController.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/ViewController.swift)|Swift 实现：ViewController|—|—|
|4702|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/XloggerSwiftDemo-Bridging-Header.h`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemo/XloggerSwiftDemo-Bridging-Header.h)|头文件：XloggerSwiftDemo-Bridging-Header|`appender-swift-bridge.h`|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests · iOS 接入 / Swift 日志 / XloggerSwiftDemoTests

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4703|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests/Info.plist`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests/Info.plist)|平台配置：Info|—|—|
|4704|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests/XloggerSwiftDemoTests.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoTests/XloggerSwiftDemoTests.swift)|Swift 实现：XloggerSwiftDemoTests|—|—|

## samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests · iOS 接入 / Swift 日志 / XloggerSwiftDemoUITests

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4705|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests/Info.plist`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests/Info.plist)|平台配置：Info|—|—|
|4706|[`samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests/XloggerSwiftDemoUITests.swift`](../../../samples/iOS/XloggerSwiftDemo/XloggerSwiftDemoUITests/XloggerSwiftDemoUITests.swift)|Swift 实现：XloggerSwiftDemoUITests|—|—|

## samples/iOS/iOSDemo/Bussiness · iOS 接入 / iOS 聊天 / 业务代理与任务

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4707|[`samples/iOS/iOSDemo/Bussiness/CGITask.h`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.h)|头文件：CGITask|`Foundation/Foundation.h`|`4708`、`4711`|
|4708|[`samples/iOS/iOSDemo/Bussiness/CGITask.mm`](../../../samples/iOS/iOSDemo/Bussiness/CGITask.mm)|ObjC++ 实现：CGITask|`4707`|—|
|4709|[`samples/iOS/iOSDemo/Bussiness/NetworkDelegate.h`](../../../samples/iOS/iOSDemo/Bussiness/NetworkDelegate.h)|头文件：匿名@25|`PushNotifyDelegate.h`、`4714`|`4710`、`4711`|
|4710|[`samples/iOS/iOSDemo/Bussiness/NetworkService.h`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.h)|头文件：匿名@30|`Foundation/Foundation.h`、`PushNotifyDelegate.h`、`4709`、`4712`|`4711`|
|4711|[`samples/iOS/iOSDemo/Bussiness/NetworkService.mm`](../../../samples/iOS/iOSDemo/Bussiness/NetworkService.mm)|ObjC++ 实现：NetworkService|`SystemConfiguration/SCNetworkReachability.h`、`app_callback.h`、`0017`、`0030`、`3518`、`3578`、`mars/xlog/xloggerbase.h`、`4707`、`4709`、`4710`、`stn_callback.h`、`stnproto_logic.h`|—|
|4712|[`samples/iOS/iOSDemo/Bussiness/NetworkStatus.h`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.h)|头文件：NetworkStatusDelegate|`Foundation/Foundation.h`|`4710`、`4713`|
|4713|[`samples/iOS/iOSDemo/Bussiness/NetworkStatus.m`](../../../samples/iOS/iOSDemo/Bussiness/NetworkStatus.m)|ObjC 实现：NetworkStatus|`Foundation/Foundation.h`、`SystemConfiguration/CaptiveNetwork.h`、`SystemConfiguration/SCNetworkReachability.h`、`netinet/in.h`、`4712`|—|
|4714|[`samples/iOS/iOSDemo/Bussiness/UINotifyDelegate.h`](../../../samples/iOS/iOSDemo/Bussiness/UINotifyDelegate.h)|头文件：UINotifyDelegate|—|`4709`|

## samples/iOS/iOSDemo · iOS 接入 / iOS 聊天

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4715|[`samples/iOS/iOSDemo/CommandID.h`](../../../samples/iOS/iOSDemo/CommandID.h)|头文件：CommandID|—|—|

## samples/iOS/iOSDemo/Component · iOS 接入 / iOS 聊天 / 辅助组件

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4716|[`samples/iOS/iOSDemo/Component/LogHelper.h`](../../../samples/iOS/iOSDemo/Component/LogHelper.h)|头文件：LogHelper|`Foundation/Foundation.h`、`mars/xlog/xloggerbase.h`|`4717`、`4718`|
|4717|[`samples/iOS/iOSDemo/Component/LogHelper.mm`](../../../samples/iOS/iOSDemo/Component/LogHelper.mm)|ObjC++ 实现：LogHelper|`3578`、`4716`|—|
|4718|[`samples/iOS/iOSDemo/Component/LogUtil.h`](../../../samples/iOS/iOSDemo/Component/LogUtil.h)|头文件：LogUtil|`Foundation/Foundation.h`、`4716`|`4719`|
|4719|[`samples/iOS/iOSDemo/Component/LogUtil.m`](../../../samples/iOS/iOSDemo/Component/LogUtil.m)|ObjC 实现：LogUtil|`4718`|—|

## samples/iOS/iOSDemo/Kernel · iOS 接入 / iOS 聊天 / 构建集成

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4720|[`samples/iOS/iOSDemo/Kernel/build_libs_for_sample.py`](../../../samples/iOS/iOSDemo/Kernel/build_libs_for_sample.py)|Python 脚本：main|`build_apple`、`glob`、`mars_utils`、`os`、`shutil`、`sys`|—|

## samples/iOS/iOSDemo/Proto · iOS 接入 / iOS 聊天 / 消息模型

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4721|[`samples/iOS/iOSDemo/Proto/Chat.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.h)|头文件：ChatRoot|`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`|`4722`|
|4722|[`samples/iOS/iOSDemo/Proto/Chat.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Chat.pbobjc.m)|ObjC 实现：ChatRoot|`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4721`|—|
|4723|[`samples/iOS/iOSDemo/Proto/Main.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.h)|头文件：MainRoot|`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`|`4724`|
|4724|[`samples/iOS/iOSDemo/Proto/Main.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Main.pbobjc.m)|ObjC 实现：MainRoot|`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4723`|—|
|4725|[`samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.h)|头文件：MessagepushRoot|`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`|`4726`|
|4726|[`samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Messagepush.pbobjc.m)|ObjC 实现：MessagepushRoot|`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4725`|—|
|4727|[`samples/iOS/iOSDemo/Proto/Person.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.h)|头文件：PersonRoot|`GPBProtocolBuffers.h`、`Protobuf/GPBProtocolBuffers.h`|`4728`|
|4728|[`samples/iOS/iOSDemo/Proto/Person.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/Person.pbobjc.m)|ObjC 实现：PersonRoot|`GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4727`|—|
|4729|[`samples/iOS/iOSDemo/Proto/Person.proto`](../../../samples/iOS/iOSDemo/Proto/Person.proto)|消息契约：Person|—|—|
|4730|[`samples/iOS/iOSDemo/Proto/chat.proto`](../../../samples/iOS/iOSDemo/Proto/chat.proto)|消息契约：发信请求与响应|—|—|
|4731|[`samples/iOS/iOSDemo/Proto/main.proto`](../../../samples/iOS/iOSDemo/Proto/main.proto)|消息契约：HelloRequest|—|—|
|4732|[`samples/iOS/iOSDemo/Proto/messagepush.proto`](../../../samples/iOS/iOSDemo/Proto/messagepush.proto)|消息契约：话题推送载荷|—|—|

## samples/iOS/iOSDemo/Proto/protobuf · iOS 接入 / iOS 聊天 / 消息模型 / Protobuf 运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4733|[`samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.h)|头文件：GPBAnyRoot|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4734`、`4766`、`4781`、`4792`|
|4734|[`samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Any.pbobjc.m)|ObjC 实现：GPBAnyRoot|`Protobuf/Any.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4733`、`4767`|—|
|4735|[`samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.h)|头文件：匿名@31|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4736`、`4766`|
|4736|[`samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Api.pbobjc.m)|ObjC 实现：GPBApiRoot|`Protobuf/Api.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/SourceContext.pbobjc.h`、`Protobuf/Type.pbobjc.h`、`4735`、`4767`、`4785`、`4791`|—|
|4737|[`samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.h)|头文件：GPBDurationRoot|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4738`、`4766`、`4781`|
|4738|[`samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Duration.pbobjc.m)|ObjC 实现：GPBDurationRoot|`Protobuf/Duration.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4737`、`4767`|—|
|4739|[`samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.h)|头文件：GPBEmptyRoot|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4740`、`4766`|
|4740|[`samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Empty.pbobjc.m)|ObjC 实现：GPBEmptyRoot|`Protobuf/Empty.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4739`、`4767`|—|
|4741|[`samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.h)|头文件：GPBFieldMaskRoot|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4742`、`4766`|
|4742|[`samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/FieldMask.pbobjc.m)|ObjC 实现：GPBFieldMaskRoot|`Protobuf/FieldMask.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`4741`、`4767`|—|
|4743|[`samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.h)|头文件：GPBInt32Array|`Foundation/Foundation.h`、`4771`|`4745`、`4751`、`4766`、`4773`、`4778`|
|4744|[`samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray.m)|ObjC 实现：GPBInt32Array|`4745`、`4765`|—|
|4745|[`samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBArray_PackagePrivate.h)|头文件：匿名@33|`4743`|`4744`、`4764`、`4779`|
|4746|[`samples/iOS/iOSDemo/Proto/protobuf/GPBBootstrap.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBBootstrap.h)|头文件：GPBBootstrap|—|`4762`、`4763`、`4765`、`4766`、`4771`|
|4747|[`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.h)|头文件：匿名@33|`Foundation/Foundation.h`|`4749`、`4766`|
|4748|[`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream.m)|ObjC 实现：GPBCodedInputStream|`4749`、`4758`、`4765`、`4776`、`4780`、`4783`|—|
|4749|[`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedInputStream_PackagePrivate.h)|头文件：匿名@39|`libkern/OSAtomic.h`、`4747`|`4748`、`4757`、`4760`、`4764`、`4775`|
|4750|[`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.h)|头文件：匿名@36|`Foundation/Foundation.h`、`4771`、`4783`|`4752`、`4766`、`4775`|
|4751|[`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream.m)|ObjC 实现：GPBOutputBufferState|`mach/vm_param.h`、`4743`、`4752`、`4776`、`4780`|—|
|4752|[`samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBCodedOutputStream_PackagePrivate.h)|头文件：GPBCodedOutputStream_PackagePrivate|`4750`|`4751`、`4757`、`4760`、`4764`、`4773`|
|4753|[`samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.h)|头文件：匿名@35|`Foundation/Foundation.h`、`4771`|`4755`、`4759`、`4762`、`4766`、`4769`|
|4754|[`samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor.m)|ObjC 实现：GPBDescriptor|`objc/runtime.h`、`4755`、`4765`、`4780`、`4783`|—|
|4755|[`samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDescriptor_PackagePrivate.h)|头文件：GPBMessageFieldDescription|`4753`、`4783`|`4754`、`4757`、`4760`、`4764`、`4767`、`4779`、`4780`|
|4756|[`samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.h)|头文件：GPBUInt32UInt32Dictionary|`Foundation/Foundation.h`、`4771`|`4758`、`4766`|
|4757|[`samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary.m)|ObjC 实现：GPBUInt32UInt32Dictionary|`4749`、`4752`、`4755`、`4758`、`4765`、`4780`|—|
|4758|[`samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBDictionary_PackagePrivate.h)|头文件：匿名@35|`Foundation/Foundation.h`、`4756`|`4748`、`4757`、`4764`、`4779`|
|4759|[`samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionInternals.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionInternals.h)|头文件：GPBExtensionInternals|`Foundation/Foundation.h`、`4753`|`4760`、`4764`、`4767`|
|4760|[`samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionInternals.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionInternals.m)|ObjC 实现：DataTypeSize|`objc/runtime.h`、`4749`、`4752`、`4755`、`4759`、`4765`、`4780`|—|
|4761|[`samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.h)|头文件：匿名@33|`Foundation/Foundation.h`|`4762`、`4764`、`4766`、`4769`|
|4762|[`samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBExtensionRegistry.m)|ObjC 实现：GPBExtensionRegistry|`4746`、`4753`、`4761`|—|
|4763|[`samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.h)|头文件：匿名@35|`Foundation/Foundation.h`、`4746`|`4765`、`4766`、`4778`|
|4764|[`samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage.m)|ObjC 实现：GPBMessage|`objc/message.h`、`objc/runtime.h`、`4745`、`4749`、`4752`、`4755`、`4758`、`4759`、`4761`、`4765`、`4770`、`4776`、`4780`|—|
|4765|[`samples/iOS/iOSDemo/Proto/protobuf/GPBMessage_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBMessage_PackagePrivate.h)|头文件：GPBMessage_Storage|`libkern/OSAtomic.h`、`4746`、`4763`|`4744`、`4748`、`4754`、`4757`、`4760`、`4764`、`4767`、`4779`|
|4766|[`samples/iOS/iOSDemo/Proto/protobuf/GPBProtocolBuffers.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBProtocolBuffers.h)|头文件：GPBProtocolBuffers|`Protobuf/Any.pbobjc.h`、`Protobuf/Api.pbobjc.h`、`Protobuf/Duration.pbobjc.h`、`Protobuf/Empty.pbobjc.h`、`Protobuf/FieldMask.pbobjc.h`、`Protobuf/SourceContext.pbobjc.h`、`Protobuf/Struct.pbobjc.h`、`Protobuf/Timestamp.pbobjc.h`、`Protobuf/Type.pbobjc.h`、`Protobuf/Wrappers.pbobjc.h`、`4733`、`4735`、`4737`、`4739`、`4741`、`4743`、`4746`、`4747`、`4750`、`4753`、`4756`、`4761`、`4763`、`4768`、`4772`、`4774`、`4778`、`4781`、`4783`、`4785`、`4787`、`4789`、`4791`、`4793`|`4733`、`4735`、`4737`、`4739`、`4741`、`4767`、`4785`、`4787`、`4789`、`4791`、`4793`|
|4767|[`samples/iOS/iOSDemo/Proto/protobuf/GPBProtocolBuffers_RuntimeSupport.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBProtocolBuffers_RuntimeSupport.h)|头文件：GPBProtocolBuffers_RuntimeSupport|`4755`、`4759`、`4765`、`4766`、`4770`、`4780`|`4734`、`4736`、`4738`、`4740`、`4742`、`4786`、`4788`、`4790`、`4792`、`4794`|
|4768|[`samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.h)|头文件：匿名@33|`Foundation/Foundation.h`|`4766`、`4770`|
|4769|[`samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject.m)|ObjC 实现：GPBExtensionDescriptor|`CoreFoundation/CoreFoundation.h`、`objc/runtime.h`、`4753`、`4761`、`4770`、`4780`|—|
|4770|[`samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRootObject_PackagePrivate.h)|头文件：匿名@35|`Foundation/Foundation.h`、`4768`|`4764`、`4767`、`4769`|
|4771|[`samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBRuntimeTypes.h)|头文件：GPBGenericValue|`Foundation/Foundation.h`、`4746`|`4743`、`4750`、`4753`、`4756`、`4778`、`4783`|
|4772|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.h)|头文件：匿名@33|`Foundation/Foundation.h`|`4766`、`4777`、`4779`|
|4773|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField.m)|ObjC 实现：GPBUnknownField|`4743`、`4752`、`4777`|—|
|4774|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.h)|头文件：匿名@33|`Foundation/Foundation.h`|`4766`、`4776`、`4779`|
|4775|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet.m)|ObjC 实现：GPBUnknownFieldSet|`4749`、`4750`、`4776`、`4777`、`4778`、`4783`|—|
|4776|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownFieldSet_PackagePrivate.h)|头文件：匿名@35|`Foundation/Foundation.h`、`4774`|`4748`、`4751`、`4764`、`4775`|
|4777|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUnknownField_PackagePrivate.h)|头文件：匿名@35|`Foundation/Foundation.h`、`4772`|`4773`、`4775`|
|4778|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.h)|头文件：GPBUtilities|`Foundation/Foundation.h`、`4743`、`4763`、`4771`|`4766`、`4775`、`4780`|
|4779|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities.m)|ObjC 实现：GPBMessageSignatureProtocol|`objc/runtime.h`、`4745`、`4755`、`4758`、`4765`、`4772`、`4774`、`4780`|—|
|4780|[`samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities_PackagePrivate.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBUtilities_PackagePrivate.h)|头文件：GPBMessageSignatureProtocol|`Foundation/Foundation.h`、`4755`、`4778`|`4748`、`4751`、`4754`、`4757`、`4760`、`4764`、`4767`、`4769`、`4779`、`4782`、`4784`|
|4781|[`samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.h)|头文件：GPBTimestamp|`Foundation/Foundation.h`、`Protobuf/Any.pbobjc.h`、`Protobuf/Duration.pbobjc.h`、`Protobuf/Timestamp.pbobjc.h`、`4733`、`4737`、`4789`|`4766`、`4782`|
|4782|[`samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWellKnownTypes.m)|ObjC 实现：GPBTimestamp|`4780`、`4781`|—|
|4783|[`samples/iOS/iOSDemo/Proto/protobuf/GPBWireFormat.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWireFormat.h)|头文件：GPBWireFormat|`4771`|`4748`、`4750`、`4754`、`4755`、`4766`、`4775`、`4784`|
|4784|[`samples/iOS/iOSDemo/Proto/protobuf/GPBWireFormat.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/GPBWireFormat.m)|ObjC 实现：GPBWireFormatMakeTag|`4780`、`4783`|—|
|4785|[`samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.h)|头文件：GPBSourceContextRoot|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4736`、`4766`、`4786`、`4792`|
|4786|[`samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/SourceContext.pbobjc.m)|ObjC 实现：GPBSourceContextRoot|`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/SourceContext.pbobjc.h`、`4767`、`4785`|—|
|4787|[`samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.h)|头文件：匿名@31|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4766`、`4788`|
|4788|[`samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Struct.pbobjc.m)|ObjC 实现：GPBStructRoot|`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/Struct.pbobjc.h`、`4767`、`4787`|—|
|4789|[`samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.h)|头文件：GPBTimestampRoot|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4766`、`4781`、`4790`|
|4790|[`samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Timestamp.pbobjc.m)|ObjC 实现：GPBTimestampRoot|`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/Timestamp.pbobjc.h`、`4767`、`4789`|—|
|4791|[`samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.h)|头文件：匿名@31|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4736`、`4766`、`4792`|
|4792|[`samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Type.pbobjc.m)|ObjC 实现：GPBTypeRoot|`Protobuf/Any.pbobjc.h`、`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/SourceContext.pbobjc.h`、`Protobuf/Type.pbobjc.h`、`4733`、`4767`、`4785`、`4791`|—|
|4793|[`samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.h)|头文件：GPBWrappersRoot|`Protobuf/GPBProtocolBuffers.h`、`4766`|`4766`、`4794`|
|4794|[`samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m`](../../../samples/iOS/iOSDemo/Proto/protobuf/Wrappers.pbobjc.m)|ObjC 实现：GPBWrappersRoot|`Protobuf/GPBProtocolBuffers_RuntimeSupport.h`、`Protobuf/Wrappers.pbobjc.h`、`4767`、`4793`|—|

## samples/iOS/iOSDemo/PublicComponentV2 · iOS 接入 / iOS 聊天 / 回调与封包

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4795|[`samples/iOS/iOSDemo/PublicComponentV2/app_callback.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/app_callback.h)|头文件：AppCallBack|`0015`、`0017`|`4796`|
|4796|[`samples/iOS/iOSDemo/PublicComponentV2/app_callback.mm`](../../../samples/iOS/iOSDemo/PublicComponentV2/app_callback.mm)|ObjC++ 实现：mars|`2732`、`4795`|—|
|4797|[`samples/iOS/iOSDemo/PublicComponentV2/log_crypt.cc`](../../../samples/iOS/iOSDemo/PublicComponentV2/log_crypt.cc)|C++ 实现：__GetSeq|`errno.h`、`4798`、`stdio.h`、`string.h`、`sys/time.h`、`time.h`|—|
|4798|[`samples/iOS/iOSDemo/PublicComponentV2/log_crypt.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/log_crypt.h)|头文件：LogCrypt|`2732`、`stdint.h`、`string`|`4797`|
|4799|[`samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.cc)|C++ 实现：__STNetMsgXpHeader|`arpa/inet.h`、`2732`、`2990`、`3488`、`3578`、`4800`|—|
|4800|[`samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/longlink_packer.h)|头文件：longlink_tracker|`functional`、`stdint.h`、`stdlib.h`|`4799`|
|4801|[`samples/iOS/iOSDemo/PublicComponentV2/shortlink_packer.cc`](../../../samples/iOS/iOSDemo/PublicComponentV2/shortlink_packer.cc)|C++ 实现：shortlink_packer|`2785`、`4802`|—|
|4802|[`samples/iOS/iOSDemo/PublicComponentV2/shortlink_packer.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/shortlink_packer.h)|头文件：shortlink_tracker|`map`、`string`|`4801`|
|4803|[`samples/iOS/iOSDemo/PublicComponentV2/stn_callback.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/stn_callback.h)|头文件：StnCallBack|`NetworkService.h`、`3492`|`4804`|
|4804|[`samples/iOS/iOSDemo/PublicComponentV2/stn_callback.mm`](../../../samples/iOS/iOSDemo/PublicComponentV2/stn_callback.mm)|ObjC++ 实现：mars|`NetworkService.h`、`2732`、`3488`、`3578`、`4803`|—|
|4805|[`samples/iOS/iOSDemo/PublicComponentV2/stnproto_logic.h`](../../../samples/iOS/iOSDemo/PublicComponentV2/stnproto_logic.h)|头文件：stnproto_logic|`stdint.h`|—|

## samples/iOS/iOSDemo · iOS 接入 / iOS 聊天

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4806|[`samples/iOS/iOSDemo/PushNotifyDelegate.h`](../../../samples/iOS/iOSDemo/PushNotifyDelegate.h)|头文件：PushNotifyDelegate|—|—|

## samples/iOS/iOSDemo/iOSDemo.xcodeproj · iOS 接入 / iOS 聊天 / iOSDemo.xcodeproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4807|[`samples/iOS/iOSDemo/iOSDemo.xcodeproj/project.pbxproj`](../../../samples/iOS/iOSDemo/iOSDemo.xcodeproj/project.pbxproj)|Xcode 工程：project|—|—|

## samples/iOS/iOSDemo/iOSDemo.xcodeproj/project.xcworkspace · iOS 接入 / iOS 聊天 / iOSDemo.xcodeproj / project.xcworkspace

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4808|[`samples/iOS/iOSDemo/iOSDemo.xcodeproj/project.xcworkspace/contents.xcworkspacedata`](../../../samples/iOS/iOSDemo/iOSDemo.xcodeproj/project.xcworkspace/contents.xcworkspacedata)|工程文件：contents|—|—|

## samples/iOS/iOSDemo/iOSDemo · iOS 接入 / iOS 聊天 / 应用界面

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4809|[`samples/iOS/iOSDemo/iOSDemo/AppDelegate.h`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.h)|头文件：AppDelegate|`UIKit/UIKit.h`|`4810`、`4820`、`4828`、`4830`、`4831`|
|4810|[`samples/iOS/iOSDemo/iOSDemo/AppDelegate.mm`](../../../samples/iOS/iOSDemo/iOSDemo/AppDelegate.mm)|ObjC++ 实现：AppDelegate|`NetworkService.h`、`NetworkStatus.h`、`3518`、`4809`、`4825`|—|

## samples/iOS/iOSDemo/iOSDemo/Assets.xcassets/AppIcon.appiconset · iOS 接入 / iOS 聊天 / 应用界面 / Assets.xcassets / AppIcon.appiconset

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4811|[`samples/iOS/iOSDemo/iOSDemo/Assets.xcassets/AppIcon.appiconset/Contents.json`](../../../samples/iOS/iOSDemo/iOSDemo/Assets.xcassets/AppIcon.appiconset/Contents.json)|结构化配置：Contents|—|—|

## samples/iOS/iOSDemo/iOSDemo/Assets.xcassets · iOS 接入 / iOS 聊天 / 应用界面 / Assets.xcassets

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4812|[`samples/iOS/iOSDemo/iOSDemo/Assets.xcassets/Contents.json`](../../../samples/iOS/iOSDemo/iOSDemo/Assets.xcassets/Contents.json)|结构化配置：Contents|—|—|

## samples/iOS/iOSDemo/iOSDemo/Base.lproj · iOS 接入 / iOS 聊天 / 应用界面 / Base.lproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4813|[`samples/iOS/iOSDemo/iOSDemo/Base.lproj/LaunchScreen.storyboard`](../../../samples/iOS/iOSDemo/iOSDemo/Base.lproj/LaunchScreen.storyboard)|界面布局：LaunchScreen|—|—|
|4814|[`samples/iOS/iOSDemo/iOSDemo/Base.lproj/Main.storyboard`](../../../samples/iOS/iOSDemo/iOSDemo/Base.lproj/Main.storyboard)|界面布局：Main|—|—|

## samples/iOS/iOSDemo/iOSDemo · iOS 接入 / iOS 聊天 / 应用界面

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4815|[`samples/iOS/iOSDemo/iOSDemo/Constants.h`](../../../samples/iOS/iOSDemo/iOSDemo/Constants.h)|头文件：Constants|—|`4830`|
|4816|[`samples/iOS/iOSDemo/iOSDemo/DemoEntryController.h`](../../../samples/iOS/iOSDemo/iOSDemo/DemoEntryController.h)|头文件：DemoEntryController|`UIKit/UIKit.h`|`4817`|
|4817|[`samples/iOS/iOSDemo/iOSDemo/DemoEntryController.m`](../../../samples/iOS/iOSDemo/iOSDemo/DemoEntryController.m)|ObjC 实现：DemoEntryController|`4816`|—|
|4818|[`samples/iOS/iOSDemo/iOSDemo/Info.plist`](../../../samples/iOS/iOSDemo/iOSDemo/Info.plist)|平台配置：Info|—|—|
|4819|[`samples/iOS/iOSDemo/iOSDemo/LoginViewController.h`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.h)|头文件：LoginViewController|`UIKit/UIKit.h`|`4820`、`4828`|
|4820|[`samples/iOS/iOSDemo/iOSDemo/LoginViewController.m`](../../../samples/iOS/iOSDemo/iOSDemo/LoginViewController.m)|ObjC 实现：LoginViewController|`4809`、`4819`|—|
|4821|[`samples/iOS/iOSDemo/iOSDemo/MessageItemsController.h`](../../../samples/iOS/iOSDemo/iOSDemo/MessageItemsController.h)|头文件：MessageItemsController|`Main.pbobjc.h`、`UIKit/UIKit.h`、`UINotifyDelegate.h`|`4822`|
|4822|[`samples/iOS/iOSDemo/iOSDemo/MessageItemsController.m`](../../../samples/iOS/iOSDemo/iOSDemo/MessageItemsController.m)|ObjC 实现：MessageItemsController|`CGITask.h`、`CommandID.h`、`LogUtil.h`、`NetworkService.h`、`4821`、`4829`|—|
|4823|[`samples/iOS/iOSDemo/iOSDemo/MessagesController.h`](../../../samples/iOS/iOSDemo/iOSDemo/MessagesController.h)|头文件：MessagesController|`UIKit/UIKit.h`|`4824`|
|4824|[`samples/iOS/iOSDemo/iOSDemo/MessagesController.m`](../../../samples/iOS/iOSDemo/iOSDemo/MessagesController.m)|ObjC 实现：MessagesController|`4823`|—|
|4825|[`samples/iOS/iOSDemo/iOSDemo/NetworkEvent.h`](../../../samples/iOS/iOSDemo/iOSDemo/NetworkEvent.h)|头文件：NetworkEvent|`Foundation/Foundation.h`、`NetworkDelegate.h`|`4810`、`4826`|
|4826|[`samples/iOS/iOSDemo/iOSDemo/NetworkEvent.m`](../../../samples/iOS/iOSDemo/iOSDemo/NetworkEvent.m)|ObjC 实现：NetworkEvent|`CGITask.h`、`LogUtil.h`、`4825`|—|
|4827|[`samples/iOS/iOSDemo/iOSDemo/PingServerController.h`](../../../samples/iOS/iOSDemo/iOSDemo/PingServerController.h)|头文件：PingServerController|`Main.pbobjc.h`、`UIKit/UIKit.h`、`UINotifyDelegate.h`|`4828`|
|4828|[`samples/iOS/iOSDemo/iOSDemo/PingServerController.m`](../../../samples/iOS/iOSDemo/iOSDemo/PingServerController.m)|ObjC 实现：PingServerController|`CGITask.h`、`CommandID.h`、`LogUtil.h`、`NetworkService.h`、`4809`、`4819`、`4827`|—|
|4829|[`samples/iOS/iOSDemo/iOSDemo/TopicViewController.h`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.h)|头文件：TopicViewController|`Main.pbobjc.h`、`PushNotifyDelegate.h`、`UIKit/UIKit.h`、`UINotifyDelegate.h`|`4822`、`4830`|
|4830|[`samples/iOS/iOSDemo/iOSDemo/TopicViewController.m`](../../../samples/iOS/iOSDemo/iOSDemo/TopicViewController.m)|ObjC 实现：TopicViewController|`CGITask.h`、`Chat.pbobjc.h`、`CommandID.h`、`LogUtil.h`、`Messagepush.pbobjc.h`、`NetworkService.h`、`4809`、`4815`、`4829`|—|
|4831|[`samples/iOS/iOSDemo/iOSDemo/main.mm`](../../../samples/iOS/iOSDemo/iOSDemo/main.mm)|ObjC++ 实现：main|`Foundation/Foundation.h`、`UIKit/UIKit.h`、`3518`、`3578`、`mars/xlog/xloggerbase.h`、`4809`、`sys/xattr.h`|—|

## samples/iOS/iOSDemo/iOSDemoTests · iOS 接入 / iOS 聊天 / iOSDemoTests

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4832|[`samples/iOS/iOSDemo/iOSDemoTests/Info.plist`](../../../samples/iOS/iOSDemo/iOSDemoTests/Info.plist)|平台配置：Info|—|—|
|4833|[`samples/iOS/iOSDemo/iOSDemoTests/iOSDemoTests.m`](../../../samples/iOS/iOSDemo/iOSDemoTests/iOSDemoTests.m)|ObjC 实现：iOSDemoTests|`XCTest/XCTest.h`|—|

## samples/iOS/iOSDemo/iOSDemoUITests · iOS 接入 / iOS 聊天 / iOSDemoUITests

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4834|[`samples/iOS/iOSDemo/iOSDemoUITests/Info.plist`](../../../samples/iOS/iOSDemo/iOSDemoUITests/Info.plist)|平台配置：Info|—|—|
|4835|[`samples/iOS/iOSDemo/iOSDemoUITests/iOSDemoUITests.m`](../../../samples/iOS/iOSDemo/iOSDemoUITests/iOSDemoUITests.m)|ObjC 实现：iOSDemoUITests|`XCTest/XCTest.h`|—|

## samples/iOS/iOSDemoXlog/Kernel · iOS 接入 / Objective-C 日志 / 构建集成

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4836|[`samples/iOS/iOSDemoXlog/Kernel/build_libs_for_sample.py`](../../../samples/iOS/iOSDemoXlog/Kernel/build_libs_for_sample.py)|Python 脚本：main|`build_apple`、`glob`、`mars_utils`、`os`、`shutil`、`sys`|—|

## samples/iOS/iOSDemoXlog/PublicComponentV2 · iOS 接入 / Objective-C 日志 / 回调与封包

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4837|[`samples/iOS/iOSDemoXlog/PublicComponentV2/decode_mars_log_file.py`](../../../samples/iOS/iOSDemoXlog/PublicComponentV2/decode_mars_log_file.py)|Python 脚本：IsGoodLogBuffer|`glob`、`os`、`struct`、`sys`、`zlib`|—|
|4838|[`samples/iOS/iOSDemoXlog/PublicComponentV2/log_crypt.h`](../../../samples/iOS/iOSDemoXlog/PublicComponentV2/log_crypt.h)|头文件：LogCrypt|`2732`、`stdint.h`、`string`|—|

## samples/iOS/iOSDemoXlog/iOSDemo · iOS 接入 / Objective-C 日志 / 应用界面

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4839|[`samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.h`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.h)|头文件：AppDelegate|`UIKit/UIKit.h`|`4840`、`4849`|
|4840|[`samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.mm`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppDelegate.mm)|ObjC++ 实现：AppDelegate|`3518`、`3578`、`4839`、`4841`|—|
|4841|[`samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.h`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.h)|头文件：AppSetupManager|`Foundation/Foundation.h`|`4840`、`4842`|
|4842|[`samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.mm`](../../../samples/iOS/iOSDemoXlog/iOSDemo/AppSetupManager.mm)|ObjC++ 实现：AppSetupManager|`3518`、`3578`、`4841`|—|

## samples/iOS/iOSDemoXlog/iOSDemo/Assets.xcassets/AppIcon.appiconset · iOS 接入 / Objective-C 日志 / 应用界面 / Assets.xcassets / AppIcon.appiconset

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4843|[`samples/iOS/iOSDemoXlog/iOSDemo/Assets.xcassets/AppIcon.appiconset/Contents.json`](../../../samples/iOS/iOSDemoXlog/iOSDemo/Assets.xcassets/AppIcon.appiconset/Contents.json)|结构化配置：Contents|—|—|

## samples/iOS/iOSDemoXlog/iOSDemo/Base.lproj · iOS 接入 / Objective-C 日志 / 应用界面 / Base.lproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4844|[`samples/iOS/iOSDemoXlog/iOSDemo/Base.lproj/LaunchScreen.storyboard`](../../../samples/iOS/iOSDemoXlog/iOSDemo/Base.lproj/LaunchScreen.storyboard)|界面布局：LaunchScreen|—|—|
|4845|[`samples/iOS/iOSDemoXlog/iOSDemo/Base.lproj/Main.storyboard`](../../../samples/iOS/iOSDemoXlog/iOSDemo/Base.lproj/Main.storyboard)|界面布局：Main|—|—|

## samples/iOS/iOSDemoXlog/iOSDemo · iOS 接入 / Objective-C 日志 / 应用界面

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4846|[`samples/iOS/iOSDemoXlog/iOSDemo/Info.plist`](../../../samples/iOS/iOSDemoXlog/iOSDemo/Info.plist)|平台配置：Info|—|—|
|4847|[`samples/iOS/iOSDemoXlog/iOSDemo/ViewController.h`](../../../samples/iOS/iOSDemoXlog/iOSDemo/ViewController.h)|头文件：ViewController|`UIKit/UIKit.h`|`4848`|
|4848|[`samples/iOS/iOSDemoXlog/iOSDemo/ViewController.m`](../../../samples/iOS/iOSDemoXlog/iOSDemo/ViewController.m)|ObjC 实现：ViewController|`4847`|—|
|4849|[`samples/iOS/iOSDemoXlog/iOSDemo/main.mm`](../../../samples/iOS/iOSDemoXlog/iOSDemo/main.mm)|ObjC++ 实现：main|`Foundation/Foundation.h`、`UIKit/UIKit.h`、`3518`、`3578`、`mars/xlog/xloggerbase.h`、`4839`、`sys/xattr.h`|—|

## samples/iOS/iOSDemoXlog/iOSDemoTests · iOS 接入 / Objective-C 日志 / iOSDemoTests

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4850|[`samples/iOS/iOSDemoXlog/iOSDemoTests/Info.plist`](../../../samples/iOS/iOSDemoXlog/iOSDemoTests/Info.plist)|平台配置：Info|—|—|
|4851|[`samples/iOS/iOSDemoXlog/iOSDemoTests/iOSDemoTests.m`](../../../samples/iOS/iOSDemoXlog/iOSDemoTests/iOSDemoTests.m)|ObjC 实现：iOSDemoTests|`XCTest/XCTest.h`|—|

## samples/iOS/iOSDemoXlog/iOSDemoUITests · iOS 接入 / Objective-C 日志 / iOSDemoUITests

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4852|[`samples/iOS/iOSDemoXlog/iOSDemoUITests/Info.plist`](../../../samples/iOS/iOSDemoXlog/iOSDemoUITests/Info.plist)|平台配置：Info|—|—|
|4853|[`samples/iOS/iOSDemoXlog/iOSDemoUITests/iOSDemoUITests.m`](../../../samples/iOS/iOSDemoXlog/iOSDemoUITests/iOSDemoUITests.m)|ObjC 实现：iOSDemoUITests|`XCTest/XCTest.h`|—|

## samples/iOS/iOSDemoXlog/iOSDemoXlog.xcodeproj · iOS 接入 / Objective-C 日志 / iOSDemoXlog.xcodeproj

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4854|[`samples/iOS/iOSDemoXlog/iOSDemoXlog.xcodeproj/project.pbxproj`](../../../samples/iOS/iOSDemoXlog/iOSDemoXlog.xcodeproj/project.pbxproj)|Xcode 工程：project|—|—|
