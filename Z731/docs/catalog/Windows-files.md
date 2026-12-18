# Windows · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](Windows-types.md)

## samples/Windows · Windows 样例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4200|[`samples/Windows/AboutDlg.h`](../../../samples/Windows/AboutDlg.h)|头文件：CAboutDlg|`4481`|`4212`|

## samples/Windows/Business · Windows 样例 / 业务任务

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4201|[`samples/Windows/Business/ChatCGITask.cpp`](../../../samples/Windows/Business/ChatCGITask.cpp)|C++ 实现：ChatCGITask::Req2Buf|`2933`、`3492`、`proto/generate/chat.pb.h`、`4202`|—|
|4202|[`samples/Windows/Business/ChatCGITask.h`](../../../samples/Windows/Business/ChatCGITask.h)|头文件：ChatCGITask|`Wrapper/CGITask.h`|`4201`、`4207`|
|4203|[`samples/Windows/Business/GetConvListCGITask.cpp`](../../../samples/Windows/Business/GetConvListCGITask.cpp)|C++ 实现：GetConvListCGITask::Req2Buf|`2933`、`3492`、`4204`|—|
|4204|[`samples/Windows/Business/GetConvListCGITask.h`](../../../samples/Windows/Business/GetConvListCGITask.h)|头文件：ConversationInfo|`Wrapper/CGITask.h`、`memory`、`proto/generate/main.pb.h`|`4203`、`4207`、`4208`、`4215`|
|4205|[`samples/Windows/Business/HelloCGITask.cpp`](../../../samples/Windows/Business/HelloCGITask.cpp)|C++ 实现：HelloCGITask::Req2Buf|`2933`、`3492`、`4206`|—|
|4206|[`samples/Windows/Business/HelloCGITask.h`](../../../samples/Windows/Business/HelloCGITask.h)|头文件：HelloCGICallback|`Wrapper/CGITask.h`、`memory`、`proto/generate/main.pb.h`|`4205`、`4207`、`4208`、`4215`|
|4207|[`samples/Windows/Business/MarsWrapper.cpp`](../../../samples/Windows/Business/MarsWrapper.cpp)|C++ 实现：MarsWrapper::MarsWrapper|`Wrapper/NetworkService.h`、`2994`、`3518`、`proto/generate/main.pb.h`、`proto/generate/messagepush.pb.h`、`4202`、`4204`、`4206`、`4208`|—|
|4208|[`samples/Windows/Business/MarsWrapper.h`](../../../samples/Windows/Business/MarsWrapper.h)|头文件：ChatMsg|`Wrapper/NetworkObserver.h`、`4204`、`4206`|`4207`、`4210`、`4211`、`4212`、`4214`|

## samples/Windows · Windows 样例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4209|[`samples/Windows/CMakeLists.txt`](../../../samples/Windows/CMakeLists.txt)|CMake 目标与源文件装配|`0014`、`0028`、`0038`、`2708`、`3371`、`3414`、`3517`|—|
|4210|[`samples/Windows/ChatDlg.cpp`](../../../samples/Windows/ChatDlg.cpp)|C++ 实现：CChatDlg::CChatDlg|`comutil.h`、`4208`、`4211`、`4483`|—|
|4211|[`samples/Windows/ChatDlg.h`](../../../samples/Windows/ChatDlg.h)|头文件：CChatDlg|`atlctrls.h`、`atlctrlx.h`、`atlframe.h`、`4208`、`4481`|`4210`、`4213`|
|4212|[`samples/Windows/MainDlg.cpp`](../../../samples/Windows/MainDlg.cpp)|C++ 实现：CMainDlg::PreTranslateMessage|`comutil.h`、`4200`、`4208`、`4213`、`4483`|—|
|4213|[`samples/Windows/MainDlg.h`](../../../samples/Windows/MainDlg.h)|头文件：CMainDlg|`atlctrls.h`、`atlctrlx.h`、`atlframe.h`、`map`、`4211`、`4215`、`4258`、`4481`、`vector`|`4212`、`4214`、`4225`|
|4214|[`samples/Windows/PingServerDlg.cpp`](../../../samples/Windows/PingServerDlg.cpp)|C++ 实现：CPingServerDlg::CPingServerDlg|`comutil.h`、`4208`、`4213`、`4215`、`4483`|—|
|4215|[`samples/Windows/PingServerDlg.h`](../../../samples/Windows/PingServerDlg.h)|头文件：CPingServerDlg|`atlctrls.h`、`atlctrlx.h`、`atlframe.h`、`0477`、`4204`、`4206`、`4250`、`4251`、`4481`、`string`|`4213`、`4214`|

## samples/Windows/PublicComponentV2 · Windows 样例 / 回调与封包

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4216|[`samples/Windows/PublicComponentV2/app_callback.cpp`](../../../samples/Windows/PublicComponentV2/app_callback.cpp)|C++ 实现：AppCallBack::Instance()|`2732`、`4217`|—|
|4217|[`samples/Windows/PublicComponentV2/app_callback.h`](../../../samples/Windows/PublicComponentV2/app_callback.h)|头文件：AppCallBack|`0015`、`0017`、`2933`|`4216`|
|4218|[`samples/Windows/PublicComponentV2/longlink_packer.cc`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc)|C++ 实现：__STNetMsgXpHeader|`arpa/inet.h`、`2732`、`2990`、`3488`、`3578`、`4219`|—|
|4219|[`samples/Windows/PublicComponentV2/longlink_packer.h`](../../../samples/Windows/PublicComponentV2/longlink_packer.h)|头文件：longlink_tracker|`stdint.h`、`stdlib.h`|`4218`|
|4220|[`samples/Windows/PublicComponentV2/shortlink_packer.cc`](../../../samples/Windows/PublicComponentV2/shortlink_packer.cc)|C++ 实现：shortlink_packer|`2785`、`4221`|—|
|4221|[`samples/Windows/PublicComponentV2/shortlink_packer.h`](../../../samples/Windows/PublicComponentV2/shortlink_packer.h)|头文件：shortlink_tracker|`map`、`string`|`4220`|
|4222|[`samples/Windows/PublicComponentV2/stn_callback.cpp`](../../../samples/Windows/PublicComponentV2/stn_callback.cpp)|C++ 实现：StnCallBack::Instance()|`Wrapper/NetworkService.h`、`2732`、`2990`、`3488`、`4223`|—|
|4223|[`samples/Windows/PublicComponentV2/stn_callback.h`](../../../samples/Windows/PublicComponentV2/stn_callback.h)|头文件：StnCallBack|`2933`、`3492`|`4222`|
|4224|[`samples/Windows/PublicComponentV2/stnproto_logic.h`](../../../samples/Windows/PublicComponentV2/stnproto_logic.h)|头文件：stnproto_logic|`stdint.h`|—|

## samples/Windows · Windows 样例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4225|[`samples/Windows/Sample.cpp`](../../../samples/Windows/Sample.cpp)|C++ 实现：Run|`aboutdlg.h`、`atlctrls.h`、`atldlgs.h`、`atlframe.h`、`4213`、`4481`、`4483`|—|
|4226|[`samples/Windows/Sample.h`](../../../samples/Windows/Sample.h)|头文件：Sample|—|—|
|4227|[`samples/Windows/Sample.rc`](../../../samples/Windows/Sample.rc)|工程文件：Sample|—|—|

## samples/Windows/WTL · Windows 样例 / 窗口模板库

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4228|[`samples/Windows/WTL/atlapp.h`](../../../samples/Windows/WTL/atlapp.h)|头文件：CMessageFilter|`commctrl.h`、`limits.h`、`process.h`、`4238`、`4241`、`4242`、`4247`、`4249`、`stdio.h`|—|
|4229|[`samples/Windows/WTL/atlcrack.h`](../../../samples/Windows/WTL/atlcrack.h)|头文件：IsMsgHandled|—|—|
|4230|[`samples/Windows/WTL/atlctrls.h`](../../../samples/Windows/WTL/atlctrls.h)|头文件：CStaticT|`richedit.h`、`richole.h`、`winuserm.h`|`4243`|
|4231|[`samples/Windows/WTL/atlctrlw.h`](../../../samples/Windows/WTL/atlctrlw.h)|头文件：tagCBRPOPUPMENU|—|`4243`|
|4232|[`samples/Windows/WTL/atlctrlx.h`](../../../samples/Windows/WTL/atlctrlx.h)|头文件：CBitmapButton|—|—|
|4233|[`samples/Windows/WTL/atlddx.h`](../../../samples/Windows/WTL/atlddx.h)|头文件：CWinDataExchange|`float.h`|—|
|4234|[`samples/Windows/WTL/atldlgs.h`](../../../samples/Windows/WTL/atldlgs.h)|头文件：CMultiFileDialog|`atlcom.h`、`commdlg.h`、`shlobj.h`、`shobjidl.h`|—|
|4235|[`samples/Windows/WTL/atldwm.h`](../../../samples/Windows/WTL/atldwm.h)|头文件：CDwm|`dwmapi.h`|—|
|4236|[`samples/Windows/WTL/atlfind.h`](../../../samples/Windows/WTL/atlfind.h)|头文件：CEditFindReplaceImplBase|—|—|
|4237|[`samples/Windows/WTL/atlframe.h`](../../../samples/Windows/WTL/atlframe.h)|头文件：CFrameWndClassInfo|—|`4243`|
|4238|[`samples/Windows/WTL/atlgdi.h`](../../../samples/Windows/WTL/atlgdi.h)|头文件：CPenT|—|`4228`|
|4239|[`samples/Windows/WTL/atlmisc.h`](../../../samples/Windows/WTL/atlmisc.h)|头文件：CSize|—|`4243`|
|4240|[`samples/Windows/WTL/atlprint.h`](../../../samples/Windows/WTL/atlprint.h)|头文件：_printer_info|—|—|
|4241|[`samples/Windows/WTL/atlres.h`](../../../samples/Windows/WTL/atlres.h)|头文件：atlres|`winresrc.h`|`4228`、`4242`|
|4242|[`samples/Windows/WTL/atlresce.h`](../../../samples/Windows/WTL/atlresce.h)|头文件：atlresce|`aygshell.h`、`commctrl.h`、`4241`、`windows.h`|`4228`|
|4243|[`samples/Windows/WTL/atlribbon.h`](../../../samples/Windows/WTL/atlribbon.h)|头文件：CRibbonUpdateUI|`Richedit.h`、`UIRibbon.h`、`UIRibbonPropertyHelpers.h`、`dwmapi.h`、`4230`、`4231`、`4237`、`4239`、`shlwapi.h`、`string`|—|
|4244|[`samples/Windows/WTL/atlscrl.h`](../../../samples/Windows/WTL/atlscrl.h)|头文件：CScrollImpl|`zmouse.h`|—|
|4245|[`samples/Windows/WTL/atlsplit.h`](../../../samples/Windows/WTL/atlsplit.h)|头文件：CSplitterImpl|—|—|
|4246|[`samples/Windows/WTL/atltheme.h`](../../../samples/Windows/WTL/atltheme.h)|头文件：CTheme|`tmschema.h`、`uxtheme.h`、`vssym32.h`|—|
|4247|[`samples/Windows/WTL/atluser.h`](../../../samples/Windows/WTL/atluser.h)|头文件：CMenuItemInfo|—|`4228`|
|4248|[`samples/Windows/WTL/atlwince.h`](../../../samples/Windows/WTL/atlwince.h)|头文件：CStdDialogBase|`DeviceResolutionAware.h`、`doclist.h`、`htmlctrl.h`、`inkx.h`、`richink.h`、`voicectl.h`|—|
|4249|[`samples/Windows/WTL/atlwinx.h`](../../../samples/Windows/WTL/atlwinx.h)|头文件：_U_RECT|`atlwin.h`|`4228`|

## samples/Windows/Wrapper · Windows 样例 / Wrapper

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4250|[`samples/Windows/Wrapper/CGITask.h`](../../../samples/Windows/Wrapper/CGITask.h)|头文件：CGITask|`map`、`2732`、`string`|`4215`|
|4251|[`samples/Windows/Wrapper/NetworkObserver.h`](../../../samples/Windows/Wrapper/NetworkObserver.h)|头文件：PushObserver|`Wrapper/CGITask.h`、`map`、`2732`、`string`|`4215`、`4253`|
|4252|[`samples/Windows/Wrapper/NetworkService.cpp`](../../../samples/Windows/Wrapper/NetworkService.cpp)|C++ 实现：NetworkService::NetworkService|`PublicComponentV2/app_callback.h`、`PublicComponentV2/stn_callback.h`、`PublicComponentV2/stnproto_logic.h`、`0030`、`0133`、`2933`、`3492`、`proto/generate/main.pb.h`、`4253`、`windows.h`|—|
|4253|[`samples/Windows/Wrapper/NetworkService.h`](../../../samples/Windows/Wrapper/NetworkService.h)|头文件：NetworkService|`Wrapper/CGITask.h`、`map`、`2732`、`2898`、`queue`、`4251`、`string`|`4252`|

## samples/Windows/proto · Windows 样例 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4254|[`samples/Windows/proto/chat.proto`](../../../samples/Windows/proto/chat.proto)|消息契约：发信请求与响应|—|—|

## samples/Windows/proto/generate · Windows 样例 / 协议定义与编解码 / generate

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4255|[`samples/Windows/proto/generate/chat.pb.cc`](../../../samples/Windows/proto/generate/chat.pb.cc)|C++ 实现：SendMessageRequestDefaultTypeInternal|`algorithm`、`4256`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4256|[`samples/Windows/proto/generate/chat.pb.h`](../../../samples/Windows/proto/generate/chat.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4255`|
|4257|[`samples/Windows/proto/generate/main.pb.cc`](../../../samples/Windows/proto/generate/main.pb.cc)|C++ 实现：HelloRequestDefaultTypeInternal|`algorithm`、`4258`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4258|[`samples/Windows/proto/generate/main.pb.h`](../../../samples/Windows/proto/generate/main.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4213`、`4257`|
|4259|[`samples/Windows/proto/generate/messagepush.pb.cc`](../../../samples/Windows/proto/generate/messagepush.pb.cc)|C++ 实现：MessagePushDefaultTypeInternal|`algorithm`、`4260`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4260|[`samples/Windows/proto/generate/messagepush.pb.h`](../../../samples/Windows/proto/generate/messagepush.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4259`|

## samples/Windows/proto · Windows 样例 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4261|[`samples/Windows/proto/main.proto`](../../../samples/Windows/proto/main.proto)|消息契约：HelloRequest|—|—|
|4262|[`samples/Windows/proto/messagepush.proto`](../../../samples/Windows/proto/messagepush.proto)|消息契约：话题推送载荷|—|—|

## samples/Windows/proto/protobuf/google/protobuf · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4263|[`samples/Windows/proto/protobuf/google/protobuf/any.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/any.cc)|C++ 实现：GetTypeUrl|`4264`、`4303`|—|
|4264|[`samples/Windows/proto/protobuf/google/protobuf/any.h`](../../../samples/Windows/proto/protobuf/google/protobuf/any.h)|头文件：AnyMetadata|`4274`、`4276`、`4332`、`4374`、`string`|`4263`、`4266`、`4412`、`4464`|
|4265|[`samples/Windows/proto/protobuf/google/protobuf/any.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/any.pb.cc)|C++ 实现：AnyDefaultTypeInternal|`algorithm`、`4266`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4266|[`samples/Windows/proto/protobuf/google/protobuf/any.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/any.pb.h)|头文件：TableStruct|`4264`、`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4265`、`4418`|
|4267|[`samples/Windows/proto/protobuf/google/protobuf/any.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/any.proto)|消息契约：Any|—|—|
|4268|[`samples/Windows/proto/protobuf/google/protobuf/api.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/api.pb.cc)|C++ 实现：ApiDefaultTypeInternal|`algorithm`、`4269`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4269|[`samples/Windows/proto/protobuf/google/protobuf/api.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/api.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4347`、`4374`、`4418`、`4421`、`string`|`4268`|
|4270|[`samples/Windows/proto/protobuf/google/protobuf/api.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto)|消息契约：Api|`google/protobuf/source_context.proto`、`google/protobuf/type.proto`|—|
|4271|[`samples/Windows/proto/protobuf/google/protobuf/arena.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.cc)|C++ 实现：Arena::Init|`algorithm`、`limits`、`4272`、`sanitizer/asan_interface.h`|—|
|4272|[`samples/Windows/proto/protobuf/google/protobuf/arena.h`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h)|头文件：ArenaOptions|`exception`、`limits`、`4352`、`4353`、`4374`、`4379`、`4385`、`4411`、`typeinfo`|`4256`、`4258`、`4260`、`4266`、`4269`、`4271`、`4274`、`4278`、`4283`、`4288`、`4294`、`4305`、`4323`、`4325`、`4327`、`4330`、`4332`、`4333`、`4336`、`4343`、`4347`、`4350`、`4415`、`4418`、`4478`|
|4273|[`samples/Windows/proto/protobuf/google/protobuf/arenastring.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/arenastring.cc)|C++ 实现：arenastring|`4274`|—|
|4274|[`samples/Windows/proto/protobuf/google/protobuf/arenastring.h`](../../../samples/Windows/proto/protobuf/google/protobuf/arenastring.h)|头文件：ArenaStringPtr|`4272`、`4374`、`4375`、`4379`、`string`|`4256`、`4258`、`4260`、`4264`、`4266`、`4269`、`4273`、`4278`、`4283`、`4285`、`4288`、`4294`、`4347`、`4350`、`4415`、`4418`、`4476`、`4478`|
|4275|[`samples/Windows/proto/protobuf/google/protobuf/descriptor.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc)|C++ 实现：Symbol|`algorithm`、`limits`、`map`、`memory`、`4276`、`4278`、`4281`、`4286`、`4303`、`4306`、`4314`、`4316`、`4320`、`4374`、`4376`、`4379`、`4381`、`4385`、`4387`、`4391`、`4398`、`4402`、`4405`、`4407`、`4413`、`4421`、`4473`、`set`、`string`、`vector`|—|
|4276|[`samples/Windows/proto/protobuf/google/protobuf/descriptor.h`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h)|头文件：SourceLocation|`memory`、`4374`、`4385`、`4387`、`4391`、`set`、`string`、`vector`|`4255`、`4257`、`4259`、`4264`、`4265`、`4268`、`4275`、`4277`、`4281`、`4282`、`4285`、`4287`、`4292`、`4293`、`4298`、`4327`、`4331`、`4332`、`4340`、`4346`、`4349`、`4412`、`4413`、`4414`、`4417`、`4424`、`4427`、`4429`、`4451`、`4452`、`4455`、`4459`、`4465`、`4470`、`4472`、`4473`、`4477`|
|4277|[`samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc)|C++ 实现：FileDescriptorSetDefaultTypeInternal|`algorithm`、`4276`、`4278`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4278|[`samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h)|头文件：is_proto_enum< ::google::protobuf::FieldDescriptorProto_Type>|`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4275`、`4277`、`4280`、`4285`、`4298`、`4331`、`4340`、`4412`、`4459`、`4470`、`4472`、`4473`|
|4279|[`samples/Windows/proto/protobuf/google/protobuf/descriptor.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto)|消息契约：FileDescriptorSet|—|—|
|4280|[`samples/Windows/proto/protobuf/google/protobuf/descriptor_database.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor_database.cc)|C++ 实现：DescriptorDatabase::~DescriptorDatabase|`4278`、`4281`、`4381`、`4398`、`4405`、`4476`、`set`|—|
|4281|[`samples/Windows/proto/protobuf/google/protobuf/descriptor_database.h`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor_database.h)|头文件：DescriptorDatabase|`map`、`4276`、`4374`、`string`、`utility`、`vector`|`4275`、`4280`|
|4282|[`samples/Windows/proto/protobuf/google/protobuf/duration.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.pb.cc)|C++ 实现：DurationDefaultTypeInternal|`algorithm`、`4276`、`4283`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4283|[`samples/Windows/proto/protobuf/google/protobuf/duration.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4282`、`4467`、`4468`|
|4284|[`samples/Windows/proto/protobuf/google/protobuf/duration.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.proto)|消息契约：Duration|—|—|
|4285|[`samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc)|C++ 实现：DynamicMessage|`algorithm`、`memory`、`4274`、`4276`、`4278`、`4286`、`4291`、`4299`、`4303`、`4327`、`4328`、`4330`、`4341`、`4343`、`4374`、`4376`、`4391`、`4473`|—|
|4286|[`samples/Windows/proto/protobuf/google/protobuf/dynamic_message.h`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.h)|头文件：DynamicMessageFactory|`algorithm`、`memory`、`4332`、`4343`、`4374`、`4385`、`4391`、`vector`|`4275`、`4285`、`4412`、`4464`、`4472`|
|4287|[`samples/Windows/proto/protobuf/google/protobuf/empty.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.pb.cc)|C++ 实现：EmptyDefaultTypeInternal|`algorithm`、`4276`、`4288`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4288|[`samples/Windows/proto/protobuf/google/protobuf/empty.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4287`|
|4289|[`samples/Windows/proto/protobuf/google/protobuf/empty.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.proto)|消息契约：Empty|—|—|
|4290|[`samples/Windows/proto/protobuf/google/protobuf/extension_set.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.cc)|C++ 实现：real_type|`4291`、`4306`、`4334`、`4343`、`4374`、`4376`、`4381`、`4387`、`4476`|—|
|4291|[`samples/Windows/proto/protobuf/google/protobuf/extension_set.h`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h)|头文件：ExtensionInfo|`map`、`4343`、`4374`、`4379`、`4387`、`string`、`utility`、`vector`|`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4285`、`4288`、`4290`、`4292`、`4294`、`4298`、`4347`、`4350`、`4415`、`4418`、`4478`|
|4292|[`samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc)|C++ 实现：MessageSetFieldSkipper|`4276`、`4291`、`4306`、`4322`、`4332`、`4343`、`4473`、`4476`|—|
|4293|[`samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.cc)|C++ 实现：FieldMaskDefaultTypeInternal|`algorithm`、`4276`、`4294`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4294|[`samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4293`、`4427`|
|4295|[`samples/Windows/proto/protobuf/google/protobuf/field_mask.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.proto)|消息契约：FieldMask|—|—|
|4296|[`samples/Windows/proto/protobuf/google/protobuf/generated_enum_reflection.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_enum_reflection.h)|头文件：ParseNamedEnum|`4297`、`4408`、`string`|`4256`、`4258`、`4278`、`4299`、`4350`、`4418`|
|4297|[`samples/Windows/proto/protobuf/google/protobuf/generated_enum_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_enum_util.h)|头文件：is_proto_enum|`4408`|`4296`、`4323`、`4338`|
|4298|[`samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc)|C++ 实现：FieldNumberSorter|`algorithm`、`4276`、`4278`、`4291`、`4299`、`4303`、`4327`、`4343`、`4374`、`4379`、`set`|—|
|4299|[`samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h)|头文件：ReflectionSchema|`4296`、`4303`、`4332`、`4335`、`4372`、`4374`、`4421`、`string`、`vector`|`4255`、`4257`、`4259`、`4265`、`4268`、`4277`、`4282`、`4285`、`4287`、`4293`、`4298`、`4324`、`4327`、`4346`、`4349`、`4414`、`4417`、`4477`|
|4300|[`samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.cc)|C++ 实现：RepeatedMessageTypeHandler|`4301`、`4322`、`4336`、`4343`、`4411`、`4475`、`4476`|—|
|4301|[`samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h)|头文件：ParseTableField|`4334`|`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4288`、`4294`、`4300`、`4347`、`4350`、`4415`、`4418`、`4478`|
|4302|[`samples/Windows/proto/protobuf/google/protobuf/generated_message_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.cc)|C++ 实现：Infinity|`limits`、`4303`|—|
|4303|[`samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h)|头文件：ExplicitlyConstructed|`assert.h`、`climits`、`4304`、`4374`、`4379`、`4387`、`string`|`4256`、`4258`、`4260`、`4263`、`4266`、`4269`、`4275`、`4278`、`4283`、`4285`、`4288`、`4294`、`4298`、`4299`、`4302`、`4330`、`4331`、`4333`、`4334`、`4336`、`4343`、`4347`、`4350`、`4415`、`4418`、`4421`、`4478`|
|4304|[`samples/Windows/proto/protobuf/google/protobuf/has_bits.h`](../../../samples/Windows/proto/protobuf/google/protobuf/has_bits.h)|头文件：HasBits|`4374`|`4303`|

## samples/Windows/proto/protobuf/google/protobuf/io · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / io

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4305|[`samples/Windows/proto/protobuf/google/protobuf/io/coded_stream.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/coded_stream.cc)|C++ 实现：NextNonEmpty|`algorithm`、`limits.h`、`4272`、`4307`、`4318`、`4374`、`4379`、`4398`、`utility`|—|
|4306|[`samples/Windows/proto/protobuf/google/protobuf/io/coded_stream.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/coded_stream.h)|头文件：CodedInputStream|`assert.h`、`climits`、`4353`、`4374`、`4389`、`string`、`sys/param.h`、`utility`|`4255`、`4256`、`4257`、`4258`、`4259`、`4260`、`4265`、`4266`、`4268`、`4269`、`4275`、`4277`、`4278`、`4282`、`4283`、`4287`、`4288`、`4290`、`4292`、`4293`、`4294`、`4307`、`4331`、`4333`、`4346`、`4347`、`4349`、`4350`、`4412`、`4414`、`4415`、`4417`、`4418`、`4420`、`4423`、`4441`、`4451`、`4452`、`4455`、`4462`、`4472`、`4475`、`4476`、`4477`、`4478`|
|4307|[`samples/Windows/proto/protobuf/google/protobuf/io/coded_stream_inl.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/coded_stream_inl.h)|头文件：CodedInputStream::InternalReadStringInline|`4306`、`4322`、`4374`、`4379`、`4398`、`string`|`4305`、`4474`|
|4308|[`samples/Windows/proto/protobuf/google/protobuf/io/gzip_stream.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/gzip_stream.cc)|C++ 实现：GzipInputStream::GzipInputStream|`4309`、`4374`、`4379`|—|
|4309|[`samples/Windows/proto/protobuf/google/protobuf/io/gzip_stream.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/gzip_stream.h)|头文件：ZeroCopyInputStream|`4318`、`4374`、`zlib.h`|`4308`|
|4310|[`samples/Windows/proto/protobuf/google/protobuf/io/package_info.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/package_info.h)|头文件：package_info|—|—|
|4311|[`samples/Windows/proto/protobuf/google/protobuf/io/printer.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/printer.cc)|C++ 实现：Printer::Printer|`4312`、`4318`、`4374`、`4379`|—|
|4312|[`samples/Windows/proto/protobuf/google/protobuf/io/printer.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/printer.h)|头文件：AnnotationProtoCollector|`map`、`4374`、`string`、`vector`|`4311`、`4464`|
|4313|[`samples/Windows/proto/protobuf/google/protobuf/io/strtod.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/strtod.cc)|C++ 实现：LocalizeRadix|`cstdio`、`cstring`、`limits`、`4314`、`4374`、`4379`、`string`|—|
|4314|[`samples/Windows/proto/protobuf/google/protobuf/io/strtod.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/strtod.h)|头文件：strtod|—|`4275`、`4313`、`4315`、`4412`|
|4315|[`samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc)|C++ 实现：CommentCollector|`4314`、`4316`、`4318`、`4374`、`4379`、`4398`、`4402`、`4405`|—|
|4316|[`samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.h)|头文件：ErrorCollector|`4374`、`4379`、`string`、`vector`|`4275`、`4315`、`4412`|
|4317|[`samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream.cc)|C++ 实现：ZeroCopyInputStream::~ZeroCopyInputStream|`4318`、`4374`、`4379`|—|
|4318|[`samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream.h)|头文件：ZeroCopyInputStream|`4374`、`string`|`4305`、`4309`、`4311`、`4315`、`4317`、`4320`、`4322`、`4412`、`4420`、`4462`、`4464`、`4472`、`4474`|
|4319|[`samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl.cc)|C++ 实现：close_no_eintr|`algorithm`、`errno.h`、`fcntl.h`、`io.h`、`iostream`、`4320`、`4374`、`4379`、`4398`、`sys/stat.h`、`sys/types.h`、`unistd.h`|—|
|4320|[`samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl.h)|头文件：ZeroCopyInputStream|`iosfwd`、`4318`、`4322`、`4374`、`string`|`4275`、`4319`、`4331`、`4412`、`4420`、`4423`、`4451`、`4452`、`4455`、`4464`、`4472`|
|4321|[`samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl_lite.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl_lite.cc)|C++ 实现：ArrayInputStream::ArrayInputStream|`algorithm`、`limits`、`4322`、`4372`、`4374`、`4379`、`4398`|—|
|4322|[`samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/zero_copy_stream_impl_lite.h)|头文件：ZeroCopyInputStream|`iosfwd`、`memory`、`4318`、`4371`、`4374`、`4391`、`4398`、`string`|`4292`、`4300`、`4307`、`4320`、`4321`、`4333`、`4474`|

## samples/Windows/proto/protobuf/google/protobuf · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4323|[`samples/Windows/proto/protobuf/google/protobuf/map.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h)|头文件：MapPair|`iterator`、`limits`、`random`、`4272`、`4297`、`4330`、`4374`、`4376`、`set`、`utility`|`4328`、`4329`、`4350`|
|4324|[`samples/Windows/proto/protobuf/google/protobuf/map_entry.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry.h)|头文件：MapEntry|`4299`、`4325`、`4330`、`4335`、`4341`、`4421`、`4476`|`4327`|
|4325|[`samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h)|头文件：MoveHelper|`assert.h`、`4272`、`4330`、`4476`|`4324`、`4329`|
|4326|[`samples/Windows/proto/protobuf/google/protobuf/map_field.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.cc)|C++ 实现：MapFieldBase::~MapFieldBase|`4327`、`4328`、`vector`|—|
|4327|[`samples/Windows/proto/protobuf/google/protobuf/map_field.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.h)|头文件：TypeDefinedMapFieldBase|`4272`、`4276`、`4299`、`4324`、`4329`、`4330`、`4332`、`4343`、`4353`、`4374`、`4385`、`4421`|`4285`、`4298`、`4326`、`4328`、`4331`、`4339`、`4340`、`4472`|
|4328|[`samples/Windows/proto/protobuf/google/protobuf/map_field_inl.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field_inl.h)|头文件：UnwrapMapKey<int32>|`memory`、`4323`、`4327`、`4330`、`4391`|`4285`、`4326`、`4350`|
|4329|[`samples/Windows/proto/protobuf/google/protobuf/map_field_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field_lite.h)|头文件：MapFieldLite|`4323`、`4325`|`4327`|
|4330|[`samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h)|头文件：MapIf<true, TrueType, FalseType>|`4272`、`4303`、`4476`|`4285`、`4323`、`4324`、`4325`、`4327`、`4328`|
|4331|[`samples/Windows/proto/protobuf/google/protobuf/message.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc)|C++ 实现：GeneratedMessageFactory|`iostream`、`4276`、`4278`、`4303`、`4306`、`4320`、`4327`、`4332`、`4339`、`4341`、`4374`、`4376`、`4379`、`4381`、`4385`、`4387`、`4392`、`4398`、`4405`、`4473`、`stack`|—|
|4332|[`samples/Windows/proto/protobuf/google/protobuf/message.h`](../../../samples/Windows/proto/protobuf/google/protobuf/message.h)|头文件：Metadata|`iosfwd`、`4272`、`4276`、`4334`、`4374`、`4411`、`string`、`vector`|`4256`、`4258`、`4260`、`4264`、`4266`、`4269`、`4278`、`4283`、`4286`、`4288`、`4292`、`4294`、`4299`、`4327`、`4331`、`4338`、`4341`、`4347`、`4350`、`4413`、`4415`、`4418`、`4424`、`4463`、`4465`、`4473`、`4478`|
|4333|[`samples/Windows/proto/protobuf/google/protobuf/message_lite.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/message_lite.cc)|C++ 实现：MessageLite::InitializationErrorString|`climits`、`4272`、`4303`、`4306`、`4322`、`4334`、`4343`、`4374`、`4379`、`4398`、`string`|—|
|4334|[`samples/Windows/proto/protobuf/google/protobuf/message_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/message_lite.h)|头文件：MessageLite|`climits`、`4303`、`4374`、`4379`|`4290`、`4301`、`4332`、`4333`、`4343`、`4423`、`4475`、`4476`|
|4335|[`samples/Windows/proto/protobuf/google/protobuf/metadata.h`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata.h)|头文件：InternalMetadataWithArena|`4336`、`4421`|`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4288`、`4294`、`4299`、`4324`、`4347`、`4350`、`4415`、`4418`、`4420`、`4478`|
|4336|[`samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h)|头文件：InternalMetadataWithArenaBase|`4272`、`4303`、`4374`|`4300`、`4335`|
|4337|[`samples/Windows/proto/protobuf/google/protobuf/package_info.h`](../../../samples/Windows/proto/protobuf/google/protobuf/package_info.h)|头文件：package_info|—|—|
|4338|[`samples/Windows/proto/protobuf/google/protobuf/reflection.h`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h)|头文件：RepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>|`memory`、`4297`、`4332`、`4391`|`4339`|
|4339|[`samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h)|头文件：RandomAccessRepeatedFieldAccessor|`4327`、`4338`、`4343`|`4331`|
|4340|[`samples/Windows/proto/protobuf/google/protobuf/reflection_ops.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_ops.cc)|C++ 实现：ReflectionOps::Copy|`4276`、`4278`、`4327`、`4341`、`4405`、`4421`、`string`、`vector`|—|
|4341|[`samples/Windows/proto/protobuf/google/protobuf/reflection_ops.h`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_ops.h)|头文件：ReflectionOps|`4332`、`4374`|`4255`、`4257`、`4259`、`4265`、`4268`、`4277`、`4282`、`4285`、`4287`、`4293`、`4324`、`4331`、`4340`、`4346`、`4349`、`4414`、`4417`、`4477`|
|4342|[`samples/Windows/proto/protobuf/google/protobuf/repeated_field.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.cc)|C++ 实现：* RepeatedPtrFieldBase::InternalExtend(int extend_amount)|`algorithm`、`4343`、`4374`、`4379`|—|
|4343|[`samples/Windows/proto/protobuf/google/protobuf/repeated_field.h`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h)|头文件：ElementCopier|`algorithm`、`iterator`、`limits`、`4272`、`4303`、`4334`、`4372`、`4374`、`4379`、`4411`、`string`|`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4285`、`4286`、`4288`、`4290`、`4291`、`4292`、`4294`、`4298`、`4300`、`4327`、`4333`、`4339`、`4342`、`4347`、`4350`、`4412`、`4415`、`4418`、`4460`、`4475`、`4476`、`4478`|
|4344|[`samples/Windows/proto/protobuf/google/protobuf/service.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/service.cc)|C++ 实现：Service::~Service|`4345`|—|
|4345|[`samples/Windows/proto/protobuf/google/protobuf/service.h`](../../../samples/Windows/proto/protobuf/google/protobuf/service.h)|头文件：Service|`4371`、`4374`、`string`|`4344`|
|4346|[`samples/Windows/proto/protobuf/google/protobuf/source_context.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.pb.cc)|C++ 实现：SourceContextDefaultTypeInternal|`algorithm`、`4276`、`4299`、`4306`、`4341`、`4347`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4347|[`samples/Windows/proto/protobuf/google/protobuf/source_context.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4269`、`4346`、`4418`|
|4348|[`samples/Windows/proto/protobuf/google/protobuf/source_context.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.proto)|消息契约：SourceContext|—|—|
|4349|[`samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc)|C++ 实现：Struct_FieldsEntryDefaultTypeInternal|`algorithm`、`4276`、`4299`、`4306`、`4341`、`4350`、`4374`、`4387`、`4389`、`4473`、`4476`|—|
|4350|[`samples/Windows/proto/protobuf/google/protobuf/struct.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.h)|头文件：is_proto_enum< ::google::protobuf::NullValue>|`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4323`、`4328`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4349`、`4429`|
|4351|[`samples/Windows/proto/protobuf/google/protobuf/struct.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto)|消息契约：Struct|—|—|

## samples/Windows/proto/protobuf/google/protobuf/stubs · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4352|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomic_sequence_num.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomic_sequence_num.h)|头文件：SequenceNumber|`4353`|`4272`|
|4353|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops.h)|头文件：atomicops|`4354`、`4355`、`4356`、`4357`、`4358`、`4359`、`4360`、`4361`、`4362`、`4363`、`4364`、`4366`、`4368`、`4374`、`4388`|`4272`、`4306`、`4327`、`4352`、`4365`、`4367`、`4386`、`4387`、`4391`、`4392`|
|4354|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_arm64_gcc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_arm64_gcc.h)|头文件：MemoryBarrierInternal|—|`4353`|
|4355|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_arm_gcc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_arm_gcc.h)|头文件：NoBarrier_CompareAndSwap|—|`4353`|
|4356|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_arm_qnx.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_arm_qnx.h)|头文件：QNXCmpxchg|`pthread.h`|`4353`|
|4357|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_atomicword_compat.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_atomicword_compat.h)|头文件：NoBarrier_CompareAndSwap|—|`4353`|
|4358|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_generic_c11_atomic.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_generic_c11_atomic.h)|头文件：MemoryBarrierInternal|`atomic`|`4353`|
|4359|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_generic_gcc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_generic_gcc.h)|头文件：NoBarrier_CompareAndSwap|—|`4353`|
|4360|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_mips_gcc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_mips_gcc.h)|头文件：NoBarrier_CompareAndSwap|—|`4353`|
|4361|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_power.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_power.h)|头文件：NoBarrier_CompareAndSwap|—|`4353`|
|4362|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_ppc_gcc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_ppc_gcc.h)|头文件：NoBarrier_CompareAndSwap|—|`4353`|
|4363|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_solaris.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_solaris.h)|头文件：NoBarrier_CompareAndSwap|`atomic.h`|`4353`|
|4364|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_tsan.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_tsan.h)|头文件：NoBarrier_CompareAndSwap|`sanitizer/tsan_interface_atomic.h`|`4353`|
|4365|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.cc)|C++ 实现：AtomicOpsx86Initializer|`cstring`、`4353`|—|
|4366|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.h)|头文件：AtomicOps_x86CPUFeatureStruct|—|`4353`|
|4367|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_msvc.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_msvc.cc)|C++ 实现：MemoryBarrierInternal|`4353`、`windows.h`|—|
|4368|[`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_msvc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_msvc.h)|头文件：NoBarrier_AtomicIncrement|—|`4353`|
|4369|[`samples/Windows/proto/protobuf/google/protobuf/stubs/bytestream.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/bytestream.cc)|C++ 实现：ByteSource::CopyTo|`algorithm`、`4370`、`string.h`|—|
|4370|[`samples/Windows/proto/protobuf/google/protobuf/stubs/bytestream.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/bytestream.h)|头文件：ByteSink|`4374`、`4400`、`stddef.h`、`string`|`4369`、`4439`、`4441`、`4451`、`4455`、`4462`、`4463`|
|4371|[`samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h)|头文件：ResultCallback|`4380`、`4411`|`4322`、`4345`、`4374`、`4387`、`4432`、`4434`、`4459`、`4464`|
|4372|[`samples/Windows/proto/protobuf/google/protobuf/stubs/casts.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/casts.h)|头文件：implicit_cast|`4374`、`4411`|`4299`、`4321`、`4343`、`4440`、`4452`、`4456`|
|4373|[`samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc)|C++ 实现：Mutex::Internal|`android/log.h`、`errno.h`、`pthread.h`、`4374`、`4378`、`4387`、`4394`、`4400`、`4405`、`sstream`、`stdio.h`、`vector`、`windows.h`|—|
|4374|[`samples/Windows/proto/protobuf/google/protobuf/stubs/common.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.h)|头文件：FatalException|`TargetConditionals.h`、`algorithm`、`exception`、`iostream`、`map`、`pthread.h`、`4371`、`4379`、`4380`、`4385`、`4388`、`4389`、`4390`、`set`、`string`、`vector`|`4255`、`4256`、`4257`、`4258`、`4259`、`4260`、`4264`、`4265`、`4266`、`4268`、`4269`、`4272`、`4274`、`4275`、`4276`、`4277`、`4278`、`4281`、`4282`、`4283`、`4285`、`4286`、`4287`、`4288`、`4290`、`4291`、`4293`、`4294`、`4298`、`4299`、`4303`、`4304`、`4305`、`4306`、`4307`、`4308`、`4309`、`4311`、`4312`、`4313`、`4315`、`4316`、`4317`、`4318`、`4319`、`4320`、`4321`、`4322`、`4323`、`4327`、`4331`、`4332`、`4333`、`4334`、`4336`、`4341`、`4342`、`4343`、`4345`、`4346`、`4347`、`4349`、`4350`、`4353`、`4370`、`4372`、`4373`、`4375`、`4376`、`4378`、`4381`、`4382`、`4383`、`4384`、`4387`、`4392`、`4394`、`4395`、`4398`、`4400`、`4401`、`4402`、`4403`、`4405`、`4407`、`4410`、`4413`、`4414`、`4415`、`4417`、`4418`、`4420`、`4421`、`4425`、`4428`、`4430`、`4432`、`4434`、`4435`、`4437`、`4438`、`4439`、`4440`、`4442`、`4443`、`4444`、`4446`、`4447`、`4449`、`4451`、`4452`、`4453`、`4455`、`4456`、`4457`、`4458`、`4459`、`4460`、`4462`、`4464`、`4469`、`4471`、`4472`、`4473`、`4474`、`4475`、`4476`、`4477`、`4478`|
|4375|[`samples/Windows/proto/protobuf/google/protobuf/stubs/fastmem.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/fastmem.h)|头文件：memeq|`4374`、`stddef.h`、`stdio.h`、`string.h`|`4274`|
|4376|[`samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h)|头文件：hash|`backward/hash_map`、`backward/hash_set`、`ext/hash_map`、`ext/hash_set`、`hash_map`、`hash_set`、`map`、`4374`、`set`、`string.h`、`tr1/unordered_map`、`tr1/unordered_set`、`unordered_map`、`unordered_set`|`4275`、`4285`、`4290`、`4323`、`4331`、`4400`、`4431`、`4451`、`4453`、`4455`|
|4377|[`samples/Windows/proto/protobuf/google/protobuf/stubs/int128.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/int128.cc)|C++ 实现：Fls64|`iomanip`、`ostream`、`4378`、`sstream`|—|
|4378|[`samples/Windows/proto/protobuf/google/protobuf/stubs/int128.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/int128.h)|头文件：uint128_pod|`iosfwd`、`4374`|`4373`、`4377`、`4467`|
|4379|[`samples/Windows/proto/protobuf/google/protobuf/stubs/logging.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/logging.h)|头文件：LogMessage|`4380`、`4389`|`4272`、`4274`、`4275`、`4291`、`4298`、`4303`、`4305`、`4307`、`4308`、`4311`、`4313`、`4315`、`4316`、`4317`、`4319`、`4321`、`4331`、`4333`、`4334`、`4342`、`4343`、`4374`、`4384`、`4420`、`4421`、`4434`、`4438`、`4440`、`4442`、`4452`、`4459`、`4460`、`4464`、`4472`、`4474`、`4476`|
|4380|[`samples/Windows/proto/protobuf/google/protobuf/stubs/macros.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/macros.h)|头文件：CompileAssert|`4389`|`4371`、`4374`、`4379`、`4385`|
|4381|[`samples/Windows/proto/protobuf/google/protobuf/stubs/map_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/map_util.h)|头文件：RemoveConst|`iterator`、`4374`、`stddef.h`、`string`、`utility`、`vector`|`4275`、`4280`、`4290`、`4331`、`4412`、`4424`、`4426`、`4431`、`4450`、`4452`、`4454`、`4457`、`4459`|
|4382|[`samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.cc)|C++ 实现：mathlimits|`4374`、`4383`|—|
|4383|[`samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h)|头文件：MathLimits|`cfloat`、`cmath`、`math.h`、`4374`、`string.h`|`4382`、`4384`、`4404`、`4424`、`4429`、`4440`、`4442`、`4459`|
|4384|[`samples/Windows/proto/protobuf/google/protobuf/stubs/mathutil.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathutil.h)|头文件：MathUtil|`float.h`、`math.h`、`4374`、`4379`、`4383`|`4424`、`4429`|
|4385|[`samples/Windows/proto/protobuf/google/protobuf/stubs/mutex.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mutex.h)|头文件：ThreadLocalStorage|`pthread.h`、`4380`|`4272`、`4275`、`4276`、`4286`、`4327`、`4331`、`4374`|
|4386|[`samples/Windows/proto/protobuf/google/protobuf/stubs/once.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/once.cc)|C++ 实现：SchedYield|`4353`、`4387`、`sched.h`、`windows.h`|—|
|4387|[`samples/Windows/proto/protobuf/google/protobuf/stubs/once.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/once.h)|头文件：GoogleOnceDynamic|`4353`、`4371`、`4374`|`4255`、`4257`、`4259`、`4265`、`4268`、`4275`、`4276`、`4277`、`4282`、`4287`、`4290`、`4291`、`4293`、`4303`、`4331`、`4346`、`4349`、`4373`、`4386`、`4392`、`4414`、`4417`、`4450`、`4454`、`4477`|
|4388|[`samples/Windows/proto/protobuf/google/protobuf/stubs/platform_macros.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/platform_macros.h)|头文件：platform_macros|`TargetConditionals.h`|`4353`、`4374`、`4389`|
|4389|[`samples/Windows/proto/protobuf/google/protobuf/stubs/port.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/port.h)|头文件：Bits|`assert.h`、`byteswap.h`、`cstddef`、`endian.h`、`inttypes.h`、`libkern/OSByteOrder.h`、`4388`、`stdint.h`、`stdlib.h`、`string`、`string.h`、`sys/param.h`|`4255`、`4257`、`4259`、`4265`、`4268`、`4277`、`4282`、`4287`、`4293`、`4306`、`4346`、`4349`、`4374`、`4379`、`4380`、`4390`、`4414`、`4417`、`4477`|
|4390|[`samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h)|头文件：scoped_ptr|`4389`|`4374`|
|4391|[`samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h)|头文件：SharedPtrControlBlock|`algorithm`、`memory`、`4353`、`stddef.h`|`4275`、`4276`、`4285`、`4286`、`4322`、`4328`、`4338`、`4413`、`4432`、`4434`、`4441`、`4442`、`4456`、`4460`、`4464`|
|4392|[`samples/Windows/proto/protobuf/google/protobuf/stubs/singleton.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/singleton.h)|头文件：Singleton|`4353`、`4374`、`4387`|`4331`|
|4393|[`samples/Windows/proto/protobuf/google/protobuf/stubs/status.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/status.cc)|C++ 实现：CodeEnumToString|`ostream`、`4394`、`stdio.h`、`string`、`utility`|—|
|4394|[`samples/Windows/proto/protobuf/google/protobuf/stubs/status.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/status.h)|头文件：Status|`iosfwd`、`4374`、`4400`、`string`|`4373`、`4393`、`4395`、`4397`、`4437`、`4443`、`4447`、`4453`、`4457`、`4458`、`4460`、`4469`、`4470`|
|4395|[`samples/Windows/proto/protobuf/google/protobuf/stubs/status_macros.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/status_macros.h)|头文件：DoAssignOrReturn|`4374`、`4394`、`4397`|`4436`、`4452`、`4462`|
|4396|[`samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.cc)|C++ 实现：StatusOrHelper::Crash|`4397`|—|
|4397|[`samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h)|头文件：StatusOr|`new`、`4394`、`string`、`utility`|`4395`、`4396`、`4430`、`4450`、`4453`、`4454`、`4457`、`4458`、`4460`|
|4398|[`samples/Windows/proto/protobuf/google/protobuf/stubs/stl_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stl_util.h)|头文件：STLDeleteContainerPointers|`4374`|`4275`、`4280`、`4305`、`4307`、`4315`、`4319`、`4321`、`4322`、`4331`、`4333`、`4404`、`4406`、`4412`、`4420`|
|4399|[`samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.cc)|C++ 实现：StringPiece::LogFatalSizeTooBig|`algorithm`、`climits`、`ostream`、`4400`、`string`、`string.h`|—|
|4400|[`samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.h)|头文件：StringPiecePod|`assert.h`、`iosfwd`、`limits`、`4374`、`4376`、`stddef.h`、`string`、`string.h`|`4370`、`4373`、`4394`、`4399`、`4403`、`4405`、`4427`、`4430`、`4432`、`4434`、`4437`、`4443`、`4445`、`4447`、`4449`、`4453`、`4457`、`4458`、`4460`|
|4401|[`samples/Windows/proto/protobuf/google/protobuf/stubs/stringprintf.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringprintf.cc)|C++ 实现：StringAppendV|`errno.h`、`4374`、`4402`、`stdarg.h`、`stdio.h`、`vector`|—|
|4402|[`samples/Windows/proto/protobuf/google/protobuf/stubs/stringprintf.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringprintf.h)|头文件：stringprintf|`4374`、`stdarg.h`、`string`、`vector`|`4275`、`4315`、`4401`、`4409`、`4412`、`4452`、`4464`、`4467`、`4472`、`4474`|
|4403|[`samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc)|C++ 实现：RemapEntry|`4374`、`4400`|—|
|4404|[`samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.cc)|C++ 实现：isxdigit|`errno.h`、`float.h`、`iterator`、`limits`、`limits.h`、`4383`、`4398`、`4405`、`stdio.h`|—|
|4405|[`samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.h)|头文件：Hex|`4374`、`4400`、`stdlib.h`、`vector`|`4275`、`4280`、`4315`、`4331`、`4340`、`4373`、`4404`、`4406`、`4407`、`4409`、`4412`、`4426`、`4429`、`4436`、`4440`、`4442`、`4450`、`4452`、`4454`、`4459`、`4460`、`4464`、`4467`、`4470`|
|4406|[`samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.cc)|C++ 实现：CountSubstituteArgs|`4398`、`4405`、`4407`|—|
|4407|[`samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h)|头文件：SubstituteArg|`4374`、`4405`、`string`|`4275`、`4406`|
|4408|[`samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h)|头文件：big_|—|`4296`、`4297`、`4411`|
|4409|[`samples/Windows/proto/protobuf/google/protobuf/stubs/time.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.cc)|C++ 实现：SecondsPer100Years|`ctime`、`4402`、`4405`、`4410`|—|
|4410|[`samples/Windows/proto/protobuf/google/protobuf/stubs/time.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h)|头文件：DateTime|`4374`|`4409`、`4450`、`4452`、`4454`、`4467`|
|4411|[`samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h)|头文件：is_base_of|`cstddef`、`4408`、`utility`|`4272`、`4300`、`4332`、`4343`、`4371`、`4372`|

## samples/Windows/proto/protobuf/google/protobuf · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4412|[`samples/Windows/proto/protobuf/google/protobuf/text_format.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc)|C++ 实现：TextFormat::Parser::ParserImpl|`algorithm`、`float.h`、`limits`、`math.h`、`4264`、`4276`、`4278`、`4286`、`4306`、`4314`、`4316`、`4318`、`4320`、`4343`、`4381`、`4398`、`4402`、`4405`、`4413`、`4421`、`4475`、`stack`、`stdio.h`、`vector`|—|
|4413|[`samples/Windows/proto/protobuf/google/protobuf/text_format.h`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.h)|头文件：TextFormat|`map`、`memory`、`4276`、`4332`、`4374`、`4391`、`string`、`vector`|`4275`、`4412`、`4464`|
|4414|[`samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.cc)|C++ 实现：TimestampDefaultTypeInternal|`algorithm`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4415`、`4473`、`4476`|—|
|4415|[`samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4414`、`4467`、`4468`|
|4416|[`samples/Windows/proto/protobuf/google/protobuf/timestamp.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.proto)|消息契约：Timestamp|—|—|
|4417|[`samples/Windows/proto/protobuf/google/protobuf/type.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc)|C++ 实现：TypeDefaultTypeInternal|`algorithm`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4418`、`4473`、`4476`|—|
|4418|[`samples/Windows/proto/protobuf/google/protobuf/type.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.h)|头文件：is_proto_enum< ::google::protobuf::Field_Kind>|`4266`、`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4347`、`4374`、`4421`、`string`|`4269`、`4417`、`4429`、`4453`、`4457`、`4458`、`4460`、`4470`|
|4419|[`samples/Windows/proto/protobuf/google/protobuf/type.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto)|消息契约：Type|`google/protobuf/any.proto`、`google/protobuf/source_context.proto`|—|
|4420|[`samples/Windows/proto/protobuf/google/protobuf/unknown_field_set.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/unknown_field_set.cc)|C++ 实现：DeleteDefaultUnknownFieldSet|`4306`、`4318`、`4320`、`4335`、`4374`、`4379`、`4398`、`4421`、`4473`|—|
|4421|[`samples/Windows/proto/protobuf/google/protobuf/unknown_field_set.h`](../../../samples/Windows/proto/protobuf/google/protobuf/unknown_field_set.h)|头文件：UnknownFieldSet|`assert.h`、`4303`、`4374`、`4379`、`string`、`vector`|`4256`、`4258`、`4260`、`4266`、`4269`、`4275`、`4278`、`4283`、`4288`、`4294`、`4299`、`4324`、`4327`、`4335`、`4340`、`4347`、`4350`、`4412`、`4415`、`4418`、`4420`、`4465`、`4472`、`4478`|

## samples/Windows/proto/protobuf/google/protobuf/util · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4422|[`samples/Windows/proto/protobuf/google/protobuf/util/delimited_message_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/delimited_message_util.cc)|C++ 实现：SerializeDelimitedToFileDescriptor|`4423`|—|
|4423|[`samples/Windows/proto/protobuf/google/protobuf/util/delimited_message_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/delimited_message_util.h)|头文件：delimited_message_util|`ostream`、`4306`、`4320`、`4334`|`4422`|
|4424|[`samples/Windows/proto/protobuf/google/protobuf/util/field_comparator.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_comparator.cc)|C++ 实现：FieldComparator::FieldComparator|`4276`、`4332`、`4381`、`4383`、`4384`、`4425`、`string`|—|
|4425|[`samples/Windows/proto/protobuf/google/protobuf/util/field_comparator.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_comparator.h)|头文件：FieldComparator|`map`、`4374`、`string`|`4424`、`4464`、`4465`|
|4426|[`samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc)|C++ 实现：FieldMaskTree|`4381`、`4405`、`4427`|—|
|4427|[`samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.h)|头文件：FieldMaskUtil|`4276`、`4294`、`4400`、`string`|`4426`|

## samples/Windows/proto/protobuf/google/protobuf/util/internal · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4428|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/constants.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/constants.h)|头文件：constants|`4374`|`4431`、`4450`、`4452`、`4454`、`4459`|
|4429|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/datapiece.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/datapiece.cc)|C++ 实现：InvalidArgument|`4276`、`4350`、`4383`、`4384`、`4405`、`4418`、`4430`、`4460`|—|
|4430|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/datapiece.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/datapiece.h)|头文件：DataPiece|`4374`、`4397`、`4400`、`string`|`4429`、`4432`、`4448`、`4451`、`4455`|
|4431|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/default_value_objectwriter.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/default_value_objectwriter.cc)|C++ 实现：ConvertTo|`4376`、`4381`、`4428`、`4432`、`4460`|—|
|4432|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/default_value_objectwriter.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/default_value_objectwriter.h)|头文件：DefaultValueObjectWriter|`memory`、`4371`、`4374`、`4391`、`4400`、`4430`、`4449`、`4458`、`4460`、`4469`、`stack`、`vector`|`4431`、`4462`|
|4433|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/error_listener.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/error_listener.cc)|C++ 实现：error_listener|`4434`|—|
|4434|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/error_listener.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/error_listener.h)|头文件：ErrorListener|`algorithm`、`memory`、`4371`、`4374`、`4379`、`4391`、`4400`、`4444`、`string`、`vector`|`4433`、`4445`、`4451`、`4455`、`4462`|
|4435|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/expecting_objectwriter.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/expecting_objectwriter.h)|头文件：MockObjectWriter|`3006`、`4374`、`4449`|—|
|4436|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/field_mask_utility.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/field_mask_utility.cc)|C++ 实现：CallPathSink|`4395`、`4405`、`4437`|—|
|4437|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/field_mask_utility.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/field_mask_utility.h)|头文件：field_mask_utility|`functional`、`4374`、`4394`、`4400`、`stack`|`4436`、`4450`、`4452`、`4454`|
|4438|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.cc)|C++ 实现：IsSurrogate|`4374`、`4379`、`4439`|—|
|4439|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h)|头文件：JsonEscaping|`4370`、`4374`|`4438`、`4440`、`4442`|
|4440|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/json_objectwriter.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_objectwriter.cc)|C++ 实现：JsonObjectWriter::~JsonObjectWriter|`math.h`、`4372`、`4374`、`4379`、`4383`、`4405`、`4439`、`4441`、`4460`|—|
|4441|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/json_objectwriter.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_objectwriter.h)|头文件：set_use_websafe_base64_for_bytes|`memory`、`4306`、`4370`、`4391`、`4456`、`string`|`4440`、`4462`|
|4442|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/json_stream_parser.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_stream_parser.cc)|C++ 实现：IsLetter|`algorithm`、`cctype`、`cerrno`、`cstdlib`、`cstring`、`memory`、`4374`、`4379`、`4383`、`4391`、`4405`、`4439`、`4443`、`4449`|—|
|4443|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/json_stream_parser.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_stream_parser.h)|头文件：JsonStreamParser|`4374`、`4394`、`4400`、`stack`、`string`|`4442`、`4462`|
|4444|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/location_tracker.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/location_tracker.h)|头文件：LocationTrackerInterface|`4374`、`string`|`4434`、`4445`、`4446`|
|4445|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/mock_error_listener.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/mock_error_listener.h)|头文件：MockErrorListener|`3006`、`4400`、`4434`、`4444`|—|
|4446|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/object_location_tracker.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/object_location_tracker.h)|头文件：ObjectLocationTracker|`4374`、`4444`、`string`|`4450`、`4454`|
|4447|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/object_source.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/object_source.h)|头文件：ObjectSource|`4374`、`4394`、`4400`|`4453`|
|4448|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/object_writer.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/object_writer.cc)|C++ 实现：ObjectWriter::RenderDataPieceTo|`4430`、`4449`|—|
|4449|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/object_writer.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/object_writer.h)|头文件：ObjectWriter|`4374`、`4400`|`4432`、`4435`、`4442`、`4448`、`4453`、`4456`|
|4450|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.cc)|C++ 实现：ProtoWriter::ProtoWriter|`functional`、`4381`、`4387`、`4397`、`4405`、`4410`、`4428`、`4437`、`4446`、`4451`、`4460`、`4475`、`stack`|—|
|4451|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.h)|头文件：SizeInfo|`deque`、`4276`、`4306`、`4320`、`4370`、`4374`、`4376`、`4430`、`4434`、`4456`、`4458`、`4469`、`string`、`vector`|`4450`、`4455`|
|4452|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectsource.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectsource.cc)|C++ 实现：MapKeyDefaultValueAsString|`4276`、`4306`、`4320`、`4372`、`4374`、`4379`、`4381`、`4395`、`4402`、`4405`、`4410`、`4428`、`4437`、`4453`、`4460`、`4473`、`4475`、`utility`|—|
|4453|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectsource.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectsource.h)|头文件：ProtoStreamObjectSource|`functional`、`4374`、`4376`、`4394`、`4397`、`4400`、`4418`、`4447`、`4449`、`4458`、`4469`、`string`|`4452`、`4462`|
|4454|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectwriter.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectwriter.cc)|C++ 实现：ProtoStreamObjectWriter::ProtoStreamObjectWriter|`functional`、`4381`、`4387`、`4397`、`4405`、`4410`、`4428`、`4437`、`4446`、`4455`、`4460`、`4475`、`stack`|—|
|4455|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectwriter.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/protostream_objectwriter.h)|头文件：ProtoStreamObjectWriter|`deque`、`4276`、`4306`、`4320`、`4370`、`4374`、`4376`、`4430`、`4434`、`4451`、`4456`、`4458`、`4469`、`string`|`4454`、`4462`|
|4456|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/structured_objectwriter.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/structured_objectwriter.h)|头文件：StructuredObjectWriter|`memory`、`4372`、`4374`、`4391`、`4449`|`4441`、`4451`、`4455`|
|4457|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc)|C++ 实现：TypeInfoForTypeResolver|`map`、`4374`、`4381`、`4394`、`4397`、`4400`、`4418`、`4458`、`4460`、`set`|—|
|4458|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.h)|头文件：TypeInfo|`4374`、`4394`、`4397`、`4400`、`4418`、`4469`|`4432`、`4451`、`4453`、`4455`、`4457`|
|4459|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/utility.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/utility.cc)|C++ 实现：GetBoolOptionOrDefault|`algorithm`、`4276`、`4278`、`4371`、`4374`、`4379`、`4381`、`4383`、`4405`、`4428`、`4460`、`4478`|—|
|4460|[`samples/Windows/proto/protobuf/google/protobuf/util/internal/utility.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/utility.h)|头文件：ValueAsString|`memory`、`4343`、`4374`、`4379`、`4391`、`4394`、`4397`、`4400`、`4405`、`4418`、`string`、`utility`|`4429`、`4431`、`4432`、`4440`、`4450`、`4452`、`4454`、`4457`、`4459`、`4470`|

## samples/Windows/proto/protobuf/google/protobuf/util · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4461|[`samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto)|消息契约：MessageType|`google/protobuf/any.proto`、`google/protobuf/duration.proto`、`google/protobuf/field_mask.proto`、`google/protobuf/struct.proto`、`google/protobuf/timestamp.proto`、`google/protobuf/unittest.proto`、`google/protobuf/wrappers.proto`|—|
|4462|[`samples/Windows/proto/protobuf/google/protobuf/util/json_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.cc)|C++ 实现：StatusErrorListener|`4306`、`4318`、`4370`、`4374`、`4395`、`4432`、`4434`、`4441`、`4443`、`4453`、`4455`、`4463`、`4469`、`4471`|—|
|4463|[`samples/Windows/proto/protobuf/google/protobuf/util/json_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h)|头文件：JsonParseOptions|`4332`、`4370`、`4469`|`4462`|
|4464|[`samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc)|C++ 实现：MessageDifferencer::MultipleFieldsMapKeyComparator|`algorithm`、`memory`、`4264`、`4286`、`4312`、`4318`、`4320`、`4371`、`4374`、`4379`、`4391`、`4402`、`4405`、`4413`、`4425`、`4465`、`utility`|—|
|4465|[`samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.h)|头文件：MessageDifferencer|`map`、`4276`、`4332`、`4421`、`4425`、`set`、`string`、`vector`|`4464`|
|4466|[`samples/Windows/proto/protobuf/google/protobuf/util/package_info.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/package_info.h)|头文件：package_info|—|—|
|4467|[`samples/Windows/proto/protobuf/google/protobuf/util/time_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/time_util.cc)|C++ 实现：CreateNormalized|`4283`、`4378`、`4402`、`4405`、`4410`、`4415`、`4468`|—|
|4468|[`samples/Windows/proto/protobuf/google/protobuf/util/time_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/time_util.h)|头文件：TimeUtil|`ctime`、`ostream`、`4283`、`4415`、`string`、`sys/time.h`、`winsock2.h`|`4467`|
|4469|[`samples/Windows/proto/protobuf/google/protobuf/util/type_resolver.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/type_resolver.h)|头文件：TypeResolver|`4374`、`4394`、`string`|`4432`、`4451`、`4453`、`4455`、`4458`、`4462`、`4463`、`4470`|
|4470|[`samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.cc)|C++ 实现：DescriptorPoolTypeResolver|`4276`、`4278`、`4394`、`4405`、`4418`、`4460`、`4469`、`4471`、`4478`|—|
|4471|[`samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.h)|头文件：type_resolver_util|`4374`、`string`|`4462`、`4470`|

## samples/Windows/proto/protobuf/google/protobuf · Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4472|[`samples/Windows/proto/protobuf/google/protobuf/wire_format.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format.cc)|C++ 实现：MapKeySorter|`4276`、`4278`、`4286`、`4306`、`4318`、`4320`、`4327`、`4374`、`4379`、`4402`、`4421`、`4473`、`4476`、`stack`、`string`、`vector`|—|
|4473|[`samples/Windows/proto/protobuf/google/protobuf/wire_format.h`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format.h)|头文件：WireFormat|`4276`、`4278`、`4332`、`4374`、`4475`、`string`|`4255`、`4257`、`4259`、`4265`、`4268`、`4275`、`4277`、`4282`、`4285`、`4287`、`4292`、`4293`、`4331`、`4346`、`4349`、`4414`、`4417`、`4420`、`4452`、`4472`、`4477`|
|4474|[`samples/Windows/proto/protobuf/google/protobuf/wire_format_lite.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format_lite.cc)|C++ 实现：WireFormatLite::SkipField|`immintrin.h`、`4307`、`4318`、`4322`、`4374`、`4379`、`4402`、`4476`、`stack`、`string`、`vector`|—|
|4475|[`samples/Windows/proto/protobuf/google/protobuf/wire_format_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format_lite.h)|头文件：WireFormatLite|`4306`、`4334`、`4343`、`4374`、`string`|`4300`、`4412`、`4450`、`4452`、`4454`、`4473`、`4476`|
|4476|[`samples/Windows/proto/protobuf/google/protobuf/wire_format_lite_inl.h`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format_lite_inl.h)|头文件：WireFormatLite::ReadPrimitive<int32, WireFormatLite::TYPE_INT32>|`algorithm`、`4274`、`4306`、`4334`、`4343`、`4374`、`4379`、`4475`、`string`|`4255`、`4257`、`4259`、`4265`、`4268`、`4277`、`4280`、`4282`、`4287`、`4290`、`4292`、`4293`、`4300`、`4324`、`4325`、`4330`、`4346`、`4349`、`4414`、`4417`、`4472`、`4474`、`4477`|
|4477|[`samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc)|C++ 实现：DoubleValueDefaultTypeInternal|`algorithm`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`、`4478`|—|
|4478|[`samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.h)|头文件：TableStruct|`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`|`4459`、`4470`、`4477`|
|4479|[`samples/Windows/proto/protobuf/google/protobuf/wrappers.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto)|消息契约：DoubleValue|—|—|

## samples/Windows/res · Windows 样例 / 界面资源

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4480|[`samples/Windows/res/Sample.ico`](../../../samples/Windows/res/Sample.ico)|工程文件：Sample|—|—|

## samples/Windows · Windows 样例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4481|[`samples/Windows/resource.h`](../../../samples/Windows/resource.h)|头文件：resource|—|`4200`、`4211`、`4213`、`4215`、`4225`|
|4482|[`samples/Windows/stdafx.cpp`](../../../samples/Windows/stdafx.cpp)|C++ 实现：stdafx|`atlimpl.cpp`、`4483`|—|
|4483|[`samples/Windows/stdafx.h`](../../../samples/Windows/stdafx.h)|头文件：stdafx|`atlapp.h`、`atlbase.h`、`atlwin.h`|`4210`、`4212`、`4214`、`4225`、`4482`|
