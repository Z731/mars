# Windows · 类型和成员对照

[分卷索引](index.md) · [文件依赖](Windows-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 4200 · [`samples/Windows/AboutDlg.h`](../../../samples/Windows/AboutDlg.h) †

Windows 样例。上游：`4212`。下游：`4481`。

### [`CAboutDlg`](../../../samples/Windows/AboutDlg.h#L8) · class_specifier

Windows 样例 · `CAboutDlg`；基类 / 接口：`: public CDialogImpl<CAboutDlg>`；代表操作：`MESSAGE_HANDLER`、`COMMAND_ID_HANDLER`、`END_MSG_MAP`、`OnInitDialog`、`OnCloseCmd`。

## 4202 · [`samples/Windows/Business/ChatCGITask.h`](../../../samples/Windows/Business/ChatCGITask.h)

Windows 样例 / 业务任务。上游：`4201`、`4207`。下游：`Wrapper/CGITask.h`。

### [`ChatCGITask`](../../../samples/Windows/Business/ChatCGITask.h#L25) · class_specifier

Windows 样例 / 业务任务 · `ChatCGITask`；基类 / 接口：`: public CGITask`；代表操作：`Req2Buf`、`Buf2Resp`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user_`](../../../samples/Windows/Business/ChatCGITask.h#L31)|`std::string`|`ChatCGITask` 的成员，承载 `std::string`|4202|
|[`to_`](../../../samples/Windows/Business/ChatCGITask.h#L32)|`std::string`|`ChatCGITask` 的成员，承载 `std::string`|4202|
|[`text_`](../../../samples/Windows/Business/ChatCGITask.h#L33)|`std::string`|`ChatCGITask` 的成员，承载 `std::string`|4202|
|[`access_token_`](../../../samples/Windows/Business/ChatCGITask.h#L34)|`std::string`|`ChatCGITask` 的成员，承载 `std::string`|4202|
|[`topic_`](../../../samples/Windows/Business/ChatCGITask.h#L35)|`std::string`|`ChatCGITask` 的成员，承载 `std::string`|4202|

## 4204 · [`samples/Windows/Business/GetConvListCGITask.h`](../../../samples/Windows/Business/GetConvListCGITask.h)

Windows 样例 / 业务任务。上游：`4203`、`4207`、`4208`、`4215`。下游：`Wrapper/CGITask.h`、`memory`、`proto/generate/main.pb.h`。

### [`ConversationInfo`](../../../samples/Windows/Business/GetConvListCGITask.h#L28) · struct_specifier

Windows 样例 / 业务任务 · `ConversationInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic_`](../../../samples/Windows/Business/GetConvListCGITask.h#L30)|`std::string`|`ConversationInfo` 的成员，承载 `std::string`|4204|
|[`notice_`](../../../samples/Windows/Business/GetConvListCGITask.h#L31)|`std::string`|`ConversationInfo` 的成员，承载 `std::string`|4204|
|[`name_`](../../../samples/Windows/Business/GetConvListCGITask.h#L32)|`std::string`|`ConversationInfo` 的成员，承载 `std::string`|4204|

### [`GetConvListCGICallback`](../../../samples/Windows/Business/GetConvListCGITask.h#L34) · class_specifier

Windows 样例 / 业务任务 · `GetConvListCGICallback`；代表操作：`OnResponse`。

### [`GetConvListCGITask`](../../../samples/Windows/Business/GetConvListCGITask.h#L39) · class_specifier

Windows 样例 / 业务任务 · `GetConvListCGITask`；基类 / 接口：`: public CGITask`；代表操作：`Req2Buf`、`Buf2Resp`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token_`](../../../samples/Windows/Business/GetConvListCGITask.h#L45)|`std::string`|`GetConvListCGITask` 的成员，承载 `std::string`|4204|
|[`callback_`](../../../samples/Windows/Business/GetConvListCGITask.h#L46)|`std::weak_ptr<GetConvListCGICallback>`|`GetConvListCGITask` 的成员，承载 `std::weak_ptr<GetConvListCGICallback>`|4204|

## 4206 · [`samples/Windows/Business/HelloCGITask.h`](../../../samples/Windows/Business/HelloCGITask.h)

Windows 样例 / 业务任务。上游：`4205`、`4207`、`4208`、`4215`。下游：`Wrapper/CGITask.h`、`memory`、`proto/generate/main.pb.h`。

### [`HelloCGICallback`](../../../samples/Windows/Business/HelloCGITask.h#L28) · class_specifier

Windows 样例 / 业务任务 · `HelloCGICallback`；代表操作：`OnResponse`。

### [`HelloCGITask`](../../../samples/Windows/Business/HelloCGITask.h#L33) · class_specifier

Windows 样例 / 业务任务 · `HelloCGITask`；基类 / 接口：`: public CGITask`；代表操作：`Req2Buf`、`Buf2Resp`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user_`](../../../samples/Windows/Business/HelloCGITask.h#L39)|`std::string`|`HelloCGITask` 的成员，承载 `std::string`|4206|
|[`text_`](../../../samples/Windows/Business/HelloCGITask.h#L40)|`std::string`|`HelloCGITask` 的成员，承载 `std::string`|4206|
|[`callback_`](../../../samples/Windows/Business/HelloCGITask.h#L41)|`std::weak_ptr<HelloCGICallback>`|`HelloCGITask` 的成员，承载 `std::weak_ptr<HelloCGICallback>`|4206|

## 4208 · [`samples/Windows/Business/MarsWrapper.h`](../../../samples/Windows/Business/MarsWrapper.h)

Windows 样例 / 业务任务。上游：`4207`、`4210`、`4211`、`4212`、`4214`。下游：`Wrapper/NetworkObserver.h`、`4204`、`4206`。

### [`ChatMsg`](../../../samples/Windows/Business/MarsWrapper.h#L26) · struct_specifier

Windows 样例 / 业务任务 · `ChatMsg`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic_`](../../../samples/Windows/Business/MarsWrapper.h#L28)|`std::string`|`ChatMsg` 的成员，承载 `std::string`|4208|
|[`from_`](../../../samples/Windows/Business/MarsWrapper.h#L29)|`std::string`|`ChatMsg` 的成员，承载 `std::string`|4208|
|[`content_`](../../../samples/Windows/Business/MarsWrapper.h#L30)|`std::string`|`ChatMsg` 的成员，承载 `std::string`|4208|

### [`ChatMsgObserver`](../../../samples/Windows/Business/MarsWrapper.h#L33) · class_specifier

Windows 样例 / 业务任务 · `ChatMsgObserver`；代表操作：`OnRecvChatMsg`。

### [`MarsWrapper`](../../../samples/Windows/Business/MarsWrapper.h#L38) · class_specifier

Windows 样例 / 业务任务 · `MarsWrapper`；基类 / 接口：`: public PushObserver`；代表操作：`OnPush`、`setChatMsgObserver`、`sendChatMsg`、`start`、`pingServer`、`getConversationList`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`chat_msg_observer_`](../../../samples/Windows/Business/MarsWrapper.h#L53)|`ChatMsgObserver*`|`MarsWrapper` 的成员，承载 `ChatMsgObserver*`|4208|

## 4211 · [`samples/Windows/ChatDlg.h`](../../../samples/Windows/ChatDlg.h) †

Windows 样例。上游：`4210`、`4213`。下游：`atlctrls.h`、`atlctrlx.h`、`atlframe.h`、`4208`、`4481`。

### [`CChatDlg`](../../../samples/Windows/ChatDlg.h#L8) · class_specifier

Windows 样例 · `CChatDlg`；基类 / 接口：`: public CDialogImpl<CChatDlg>, public CUpdateUI<CChatDlg>, public CMessageFilter, public CIdleHandler`；代表操作：`PreTranslateMessage`、`OnIdle`、`END_UPDATE_UI_MAP`、`MESSAGE_HANDLER`、`COMMAND_HANDLER`、`END_MSG_MAP`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_conversationList`](../../../samples/Windows/ChatDlg.h#L36)|`CListViewCtrl`|`CChatDlg` 的成员，承载 `CListViewCtrl`|4211|
|[`m_edit`](../../../samples/Windows/ChatDlg.h#L37)|`CEdit`|`CChatDlg` 的成员，承载 `CEdit`|4211|
|[`m_editMsgFlow`](../../../samples/Windows/ChatDlg.h#L38)|`CRichEditCtrl`|`CChatDlg` 的成员，承载 `CRichEditCtrl`|4211|
|[`m_cfSelfAccount`](../../../samples/Windows/ChatDlg.h#L39)|`CHARFORMAT`|`CChatDlg` 的成员，承载 `CHARFORMAT`|4211|
|[`m_cfRecvAccount`](../../../samples/Windows/ChatDlg.h#L40)|`CHARFORMAT`|`CChatDlg` 的成员，承载 `CHARFORMAT`|4211|
|[`m_cfDefaultAccount`](../../../samples/Windows/ChatDlg.h#L41)|`CHARFORMAT`|`CChatDlg` 的成员，承载 `CHARFORMAT`|4211|
|[`m_pfAccountIndent`](../../../samples/Windows/ChatDlg.h#L42)|`PARAFORMAT2`|`CChatDlg` 的成员，承载 `PARAFORMAT2`|4211|
|[`m_pfContentIndent`](../../../samples/Windows/ChatDlg.h#L43)|`PARAFORMAT2`|`CChatDlg` 的成员，承载 `PARAFORMAT2`|4211|
|[`m_topic`](../../../samples/Windows/ChatDlg.h#L45)|`std::string`|`CChatDlg` 的成员，承载 `std::string`|4211|
|[`m_name`](../../../samples/Windows/ChatDlg.h#L46)|`std::string`|`CChatDlg` 的成员，承载 `std::string`|4211|

## 4213 · [`samples/Windows/MainDlg.h`](../../../samples/Windows/MainDlg.h) †

Windows 样例。上游：`4212`、`4214`、`4225`。下游：`atlctrls.h`、`atlctrlx.h`、`atlframe.h`、`map`、`4211`、`4215`、`4258`、`4481`、`vector`。

### [`CMainDlg`](../../../samples/Windows/MainDlg.h#L19) · class_specifier

Windows 样例 · `CMainDlg`；基类 / 接口：`: public CDialogImpl<CMainDlg>, public CUpdateUI<CMainDlg>, public CMessageFilter, public CIdleHandler, public ChatMsgObserver`；代表操作：`PreTranslateMessage`、`OnIdle`、`END_UPDATE_UI_MAP`、`MESSAGE_HANDLER`、`COMMAND_ID_HANDLER`、`END_MSG_MAP`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_tabView`](../../../samples/Windows/MainDlg.h#L64)|`CTabView`|`CMainDlg` 的成员，承载 `CTabView`|4213|
|[`m_pingServerDlg`](../../../samples/Windows/MainDlg.h#L65)|`std::shared_ptr<CPingServerDlg>`|`CMainDlg` 的成员，承载 `std::shared_ptr<CPingServerDlg>`|4213|
|[`m_chatDlgList`](../../../samples/Windows/MainDlg.h#L66)|`std::map<std::string, CChatDlg*>`|`CMainDlg` 的成员，承载 `std::map<std::string, CChatDlg*>`|4213|

## 4215 · [`samples/Windows/PingServerDlg.h`](../../../samples/Windows/PingServerDlg.h) †

Windows 样例。上游：`4213`、`4214`。下游：`atlctrls.h`、`atlctrlx.h`、`atlframe.h`、`0477`、`4204`、`4206`、`4250`、`4251`、`4481`、`string`。

### [`CPingServerDlg`](../../../samples/Windows/PingServerDlg.h#L15) · class_specifier

Windows 样例 · `CPingServerDlg`；基类 / 接口：`: public CDialogImpl<CPingServerDlg>, public CUpdateUI<CPingServerDlg>, public CMessageFilter, public CIdleHandler, public boost::enable_shared_from_this<CPingServerDlg`；代表操作：`CPingServerDlg`、`PreTranslateMessage`、`OnIdle`、`END_UPDATE_UI_MAP`、`MESSAGE_HANDLER`、`COMMAND_HANDLER`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_editInfo`](../../../samples/Windows/PingServerDlg.h#L48)|`CEdit`|`CPingServerDlg` 的成员，承载 `CEdit`|4215|
|[`m_host`](../../../samples/Windows/PingServerDlg.h#L49)|`CMainDlg*`|`CPingServerDlg` 的成员，承载 `CMainDlg*`|4215|

## 4217 · [`samples/Windows/PublicComponentV2/app_callback.h`](../../../samples/Windows/PublicComponentV2/app_callback.h)

Windows 样例 / 回调与封包。上游：`4216`。下游：`0015`、`0017`、`2933`。

### [`AppCallBack`](../../../samples/Windows/PublicComponentV2/app_callback.h#L30) · class_specifier

Windows 样例 / 回调与封包 · `AppCallBack`；基类 / 接口：`: public Callback`；代表操作：`AppCallBack`、`~AppCallBack`、`Release`、`GetAppFilePath`、`GetAccountInfo`、`GetClientVersion`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Instance`](../../../samples/Windows/PublicComponentV2/app_callback.h#L40)|`AppCallBack*`|`AppCallBack` 的成员，承载 `AppCallBack*`|4217|
|[`instance_`](../../../samples/Windows/PublicComponentV2/app_callback.h#L52)|`AppCallBack*`|`AppCallBack` 的成员，承载 `AppCallBack*`|4217|

## 4218 · [`samples/Windows/PublicComponentV2/longlink_packer.cc`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc)

Windows 样例 / 回调与封包。上游：—。下游：`arpa/inet.h`、`2732`、`2990`、`3488`、`3578`、`4219`。

### [`__STNetMsgXpHeader`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc#L37) · struct_specifier

Windows 样例 / 回调与封包 · `__STNetMsgXpHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`head_length`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc#L38)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4218|
|[`client_version`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc#L39)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4218|
|[`cmdid`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc#L40)|`uint32_t`|命令号|4218|
|[`seq`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc#L41)|`uint32_t`|帧序号|4218|
|[`body_length`](../../../samples/Windows/PublicComponentV2/longlink_packer.cc#L42)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|4218|

## 4219 · [`samples/Windows/PublicComponentV2/longlink_packer.h`](../../../samples/Windows/PublicComponentV2/longlink_packer.h) †

Windows 样例 / 回调与封包。上游：`4218`。下游：`stdint.h`、`stdlib.h`。

### [`longlink_tracker`](../../../samples/Windows/PublicComponentV2/longlink_packer.h#L43) · class_specifier

Windows 样例 / 回调与封包 · `longlink_tracker`；代表操作：`~longlink_tracker`。

## 4221 · [`samples/Windows/PublicComponentV2/shortlink_packer.h`](../../../samples/Windows/PublicComponentV2/shortlink_packer.h) †

Windows 样例 / 回调与封包。上游：`4220`。下游：`map`、`string`。

### [`shortlink_tracker`](../../../samples/Windows/PublicComponentV2/shortlink_packer.h#L30) · class_specifier

Windows 样例 / 回调与封包 · `shortlink_tracker`；代表操作：`~shortlink_tracker`。

## 4223 · [`samples/Windows/PublicComponentV2/stn_callback.h`](../../../samples/Windows/PublicComponentV2/stn_callback.h)

Windows 样例 / 回调与封包。上游：`4222`。下游：`2933`、`3492`。

### [`StnCallBack`](../../../samples/Windows/PublicComponentV2/stn_callback.h#L30) · class_specifier

Windows 样例 / 回调与封包 · `StnCallBack`；基类 / 接口：`: public Callback`；代表操作：`StnCallBack`、`~StnCallBack`、`Release`、`MakesureAuthed`、`TrafficData`、`OnNewDns`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Instance`](../../../samples/Windows/PublicComponentV2/stn_callback.h#L39)|`StnCallBack*`|`StnCallBack` 的成员，承载 `StnCallBack*`|4223|
|[`instance_`](../../../samples/Windows/PublicComponentV2/stn_callback.h#L69)|`StnCallBack*`|`StnCallBack` 的成员，承载 `StnCallBack*`|4223|

## 4228 · [`samples/Windows/WTL/atlapp.h`](../../../samples/Windows/WTL/atlapp.h) †

Windows 样例 / 窗口模板库。上游：—。下游：`commctrl.h`、`limits.h`、`process.h`、`4238`、`4241`、`4242`、`4247`、`4249`、`stdio.h`。

### [`CMessageFilter`](../../../samples/Windows/WTL/atlapp.h#L1069) · class_specifier

Windows 样例 / 窗口模板库 · `CMessageFilter`；代表操作：`PreTranslateMessage`。

### [`CIdleHandler`](../../../samples/Windows/WTL/atlapp.h#L1079) · class_specifier

Windows 样例 / 窗口模板库 · `CIdleHandler`；代表操作：`OnIdle`。

### [`CMessageLoop`](../../../samples/Windows/WTL/atlapp.h#L1095) · class_specifier

Windows 样例 / 窗口模板库 · `CMessageLoop`；代表操作：`AddMessageFilter`、`RemoveMessageFilter`、`AddIdleHandler`、`RemoveIdleHandler`、`AddUpdateUI`、`RemoveUpdateUI`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_aMsgFilter`](../../../samples/Windows/WTL/atlapp.h#L1098)|`ATL::CSimpleArray<CMessageFilter*>`|`CMessageLoop` 的成员，承载 `ATL::CSimpleArray<CMessageFilter*>`|4228|
|[`m_aIdleHandler`](../../../samples/Windows/WTL/atlapp.h#L1099)|`ATL::CSimpleArray<CIdleHandler*>`|`CMessageLoop` 的成员，承载 `ATL::CSimpleArray<CIdleHandler*>`|4228|
|[`m_msg`](../../../samples/Windows/WTL/atlapp.h#L1100)|`MSG`|`CMessageLoop` 的成员，承载 `MSG`|4228|

### [`CStaticDataInitCriticalSectionLock`](../../../samples/Windows/WTL/atlapp.h#L1232) · class_specifier

Windows 样例 / 窗口模板库 · `CStaticDataInitCriticalSectionLock`；代表操作：`CStaticDataInitCriticalSectionLock`、`Lock`、`Unlock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_cslock`](../../../samples/Windows/WTL/atlapp.h#L1236)|`ATL::CComCritSecLock<ATL::CComCriticalSection>`|`CStaticDataInitCriticalSectionLock` 的成员，承载 `ATL::CComCritSecLock<ATL::CComCriticalSection>`|4228|

### [`CWindowCreateCriticalSectionLock`](../../../samples/Windows/WTL/atlapp.h#L1263) · class_specifier

Windows 样例 / 窗口模板库 · `CWindowCreateCriticalSectionLock`；代表操作：`CWindowCreateCriticalSectionLock`、`Lock`、`Unlock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_cslock`](../../../samples/Windows/WTL/atlapp.h#L1267)|`ATL::CComCritSecLock<ATL::CComCriticalSection>`|`CWindowCreateCriticalSectionLock` 的成员，承载 `ATL::CComCritSecLock<ATL::CComCriticalSection>`|4228|

### [`CTempBuffer`](../../../samples/Windows/WTL/atlapp.h#L1318) · class_specifier

Windows 样例 / 窗口模板库 · `CTempBuffer`；代表操作：`CTempBuffer`、`~CTempBuffer`、`*() const`、`operator ->() const`、`Allocate(size_t nElements)`、`AllocateBytes(size_t nBytes)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_p`](../../../samples/Windows/WTL/atlapp.h#L1365)|`T*`|`CTempBuffer` 的成员，承载 `T*`|4228|
|[`m_abFixedBuffer`](../../../samples/Windows/WTL/atlapp.h#L1366)|`BYTE`|`CTempBuffer` 的成员，承载 `BYTE`|4228|

### [`CAppModule`](../../../samples/Windows/WTL/atlapp.h#L1377) · class_specifier

Windows 样例 / 窗口模板库 · `CAppModule`；基类 / 接口：`: public ATL::CComModule`；代表操作：`Init`、`Term`、`AddMessageLoop`、`RemoveMessageLoop`、`GetMessageLoop(DWORD dwThreadID = ::GetCurrentThreadId()) const`、`InitSettingChangeNotify`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_dwMainThreadID`](../../../samples/Windows/WTL/atlapp.h#L1380)|`DWORD`|`CAppModule` 的成员，承载 `DWORD`|4228|
|[`m_pMsgLoopMap`](../../../samples/Windows/WTL/atlapp.h#L1381)|`ATL::CSimpleMap<DWORD, CMessageLoop*>*`|`CAppModule` 的成员，承载 `ATL::CSimpleMap<DWORD, CMessageLoop*>*`|4228|
|[`m_pSettingChangeNotify`](../../../samples/Windows/WTL/atlapp.h#L1382)|`ATL::CSimpleArray<HWND>*`|`CAppModule` 的成员，承载 `ATL::CSimpleArray<HWND>*`|4228|
|[`CALLBACK`](../../../samples/Windows/WTL/atlapp.h#L1580)|`INT_PTR`|`CAppModule` 的成员，承载 `INT_PTR`|4228|
|[`CALLBACK`](../../../samples/Windows/WTL/atlapp.h#L1582)|`BOOL`|`CAppModule` 的成员，承载 `BOOL`|4228|

### [`CAppModule._ATL_EMPTY_DLGTEMPLATE`](../../../samples/Windows/WTL/atlapp.h#L1569) · struct_specifier

Windows 样例 / 窗口模板库 · `CAppModule._ATL_EMPTY_DLGTEMPLATE`；基类 / 接口：`: DLGTEMPLATE`；代表操作：`_ATL_EMPTY_DLGTEMPLATE`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wMenu`](../../../samples/Windows/WTL/atlapp.h#L1576)|`WORD`|`CAppModule._ATL_EMPTY_DLGTEMPLATE` 的成员，承载 `WORD`|4228|
|[`wClass`](../../../samples/Windows/WTL/atlapp.h#L1576)|`WORD`|`CAppModule._ATL_EMPTY_DLGTEMPLATE` 的成员，承载 `WORD`|4228|
|[`wTitle`](../../../samples/Windows/WTL/atlapp.h#L1576)|`WORD`|`CAppModule._ATL_EMPTY_DLGTEMPLATE` 的成员，承载 `WORD`|4228|

### [`CServerAppModule`](../../../samples/Windows/WTL/atlapp.h#L1617) · class_specifier

Windows 样例 / 窗口模板库 · `CServerAppModule`；基类 / 接口：`: public CAppModule`；代表操作：`Init`、`Term`、`Unlock`、`MonitorShutdown`、`StartMonitor`、`MonitorProc`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hEventShutdown`](../../../samples/Windows/WTL/atlapp.h#L1620)|`HANDLE`|`CServerAppModule` 的成员，承载 `HANDLE`|4228|
|[`m_bActivity`](../../../samples/Windows/WTL/atlapp.h#L1621)|`bool`|`CServerAppModule` 的成员，承载 `bool`|4228|
|[`m_dwTimeOut`](../../../samples/Windows/WTL/atlapp.h#L1622)|`DWORD`|`CServerAppModule` 的成员，承载 `DWORD`|4228|
|[`m_dwPause`](../../../samples/Windows/WTL/atlapp.h#L1623)|`DWORD`|`CServerAppModule` 的成员，承载 `DWORD`|4228|
|[`WINAPI`](../../../samples/Windows/WTL/atlapp.h#L1698)|`DWORD`|`CServerAppModule` 的成员，承载 `DWORD`|4228|

### [`CRegKeyEx`](../../../samples/Windows/WTL/atlapp.h#L1731) · class_specifier

Windows 样例 / 窗口模板库 · `CRegKeyEx`；基类 / 接口：`: public ATL::CRegKey`；代表操作：`CRegKeyEx`、`SetValue`、`SetGUIDValue`、`SetBinaryValue`、`SetDWORDValue`、`SetQWORDValue`。

## 4230 · [`samples/Windows/WTL/atlctrls.h`](../../../samples/Windows/WTL/atlctrls.h) †

Windows 样例 / 窗口模板库。上游：`4243`。下游：`richedit.h`、`richole.h`、`winuserm.h`。

### [`CStaticT`](../../../samples/Windows/WTL/atlctrls.h#L109) · class_specifier

Windows 样例 / 窗口模板库 · `CStaticT`；基类 / 接口：`: public TBase`；代表操作：`CStaticT`、`Create`、`GetWndClassName`、`GetIcon`、`SetIcon`、`GetEnhMetaFile`。

### [`CButtonT`](../../../samples/Windows/WTL/atlctrls.h#L205) · class_specifier

Windows 样例 / 窗口模板库 · `CButtonT`；基类 / 接口：`: public TBase`；代表操作：`CButtonT`、`Create`、`GetWndClassName`、`GetState`、`SetState`、`GetCheck`。

### [`CListBoxT`](../../../samples/Windows/WTL/atlctrls.h#L398) · class_specifier

Windows 样例 / 窗口模板库 · `CListBoxT`；基类 / 接口：`: public TBase`；代表操作：`CListBoxT`、`Create`、`GetWndClassName`、`GetCount`、`SetCount`、`GetHorizontalExtent`。

### [`CComboBoxT`](../../../samples/Windows/WTL/atlctrls.h#L787) · class_specifier

Windows 样例 / 窗口模板库 · `CComboBoxT`；基类 / 接口：`: public TBase`；代表操作：`CComboBoxT`、`Create`、`GetWndClassName`、`GetCount`、`GetCurSel`、`SetCurSel`。

### [`CEditT`](../../../samples/Windows/WTL/atlctrls.h#L1161) · class_specifier

Windows 样例 / 窗口模板库 · `CEditT`；基类 / 接口：`: public TBase`；代表操作：`CEditT`、`Create`、`GetWndClassName`、`CanUndo`、`GetLineCount`、`GetModify`。

### [`CEditCommands`](../../../samples/Windows/WTL/atlctrls.h#L1627) · class_specifier

Windows 样例 / 窗口模板库 · `CEditCommands`；代表操作：`OnEditClearAll`、`OnEditCopy`、`OnEditCut`、`OnEditPaste`、`OnEditSelectAll`、`OnEditUndo`。

### [`CScrollBarT`](../../../samples/Windows/WTL/atlctrls.h#L1737) · class_specifier

Windows 样例 / 窗口模板库 · `CScrollBarT`；基类 / 接口：`: public TBase`；代表操作：`CScrollBarT`、`Create`、`GetWndClassName`、`GetScrollPos`、`SetScrollPos`、`GetScrollRange`。

### [`CImageList`](../../../samples/Windows/WTL/atlctrls.h#L1852) · class_specifier

Windows 样例 / 窗口模板库 · `CImageList`；代表操作：`CImageList`、`() const`、`Attach`、`Detach`、`IsNull`、`GetImageCount`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hImageList`](../../../samples/Windows/WTL/atlctrls.h#L1855)|`HIMAGELIST`|`CImageList` 的成员，承载 `HIMAGELIST`|4230|

### [`CToolInfo`](../../../samples/Windows/WTL/atlctrls.h#L2204) · class_specifier

Windows 样例 / 窗口模板库 · `CToolInfo`；基类 / 接口：`: public TOOLINFO`；代表操作：`CToolInfo`、`()`、`Init`。

### [`CToolTipCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L2242) · class_specifier

Windows 样例 / 窗口模板库 · `CToolTipCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CToolTipCtrlT`、`Create`、`GetWndClassName`、`GetText`、`GetToolInfo`、`SetToolInfo`。

### [`CHeaderCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L2571) · class_specifier

Windows 样例 / 窗口模板库 · `CHeaderCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CHeaderCtrlT`、`Create`、`GetWndClassName`、`GetItemCount`、`GetItem`、`SetItem`。

### [`CListViewCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L2781) · class_specifier

Windows 样例 / 窗口模板库 · `CListViewCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CListViewCtrlT`、`Create`、`GetWndClassName`、`GetBkColor`、`SetBkColor`、`GetImageList`。

### [`CTreeViewCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L3941) · class_specifier

Windows 样例 / 窗口模板库 · `CTreeViewCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CTreeViewCtrlT`、`Create`、`GetWndClassName`、`GetCount`、`GetIndent`、`SetIndent`。

### [`CTreeItemT`](../../../samples/Windows/WTL/atlctrls.h#L4644) · class_specifier

Windows 样例 / 窗口模板库 · `CTreeItemT`；代表操作：`CTreeItemT`、`()`、`GetTreeView() const`、`operator !`、`IsNull`、`GetRect`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hTreeItem`](../../../samples/Windows/WTL/atlctrls.h#L4647)|`HTREEITEM`|`CTreeItemT` 的成员，承载 `HTREEITEM`|4230|
|[`m_pTreeView`](../../../samples/Windows/WTL/atlctrls.h#L4648)|`CTreeViewCtrlExT<TBase>*`|`CTreeItemT` 的成员，承载 `CTreeViewCtrlExT<TBase>*`|4230|

### [`CTreeViewCtrlExT`](../../../samples/Windows/WTL/atlctrls.h#L4754) · class_specifier

Windows 样例 / 窗口模板库 · `CTreeViewCtrlExT`；基类 / 接口：`: public CTreeViewCtrlT< TBase >`；代表操作：`CTreeViewCtrlExT`、`InsertItem`、`GetNextItem`、`GetChildItem`、`GetNextSiblingItem`、`GetPrevSiblingItem`。

### [`CToolBarCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L5265) · class_specifier

Windows 样例 / 窗口模板库 · `CToolBarCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CToolBarCtrlT`、`Create`、`GetWndClassName`、`IsButtonEnabled`、`IsButtonChecked`、`IsButtonPressed`。

### [`CStatusBarCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L6015) · class_specifier

Windows 样例 / 窗口模板库 · `CStatusBarCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CStatusBarCtrlT`、`Create`、`GetWndClassName`、`GetParts`、`SetParts`、`GetTextLength`。

### [`CTabCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L6223) · class_specifier

Windows 样例 / 窗口模板库 · `CTabCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CTabCtrlT`、`Create`、`GetWndClassName`、`GetImageList`、`SetImageList`、`GetItemCount`。

### [`CTrackBarCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L6497) · class_specifier

Windows 样例 / 窗口模板库 · `CTrackBarCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CTrackBarCtrlT`、`Create`、`GetWndClassName`、`GetLineSize`、`SetLineSize`、`GetPageSize`。

### [`CUpDownCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L6771) · class_specifier

Windows 样例 / 窗口模板库 · `CUpDownCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CUpDownCtrlT`、`Create`、`GetWndClassName`、`GetAccel`、`SetAccel`、`GetBase`。

### [`CProgressBarCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L6922) · class_specifier

Windows 样例 / 窗口模板库 · `CProgressBarCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CProgressBarCtrlT`、`Create`、`GetWndClassName`、`SetRange`、`SetPos`、`OffsetPos`。

### [`CHotKeyCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L7077) · class_specifier

Windows 样例 / 窗口模板库 · `CHotKeyCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CHotKeyCtrlT`、`Create`、`GetWndClassName`、`GetHotKey`、`SetHotKey`、`SetRules`。

### [`CAnimateCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L7141) · class_specifier

Windows 样例 / 窗口模板库 · `CAnimateCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CAnimateCtrlT`、`Create`、`GetWndClassName`、`Open`、`Play`、`Stop`。

### [`CRichEditCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L7227) · class_specifier

Windows 样例 / 窗口模板库 · `CRichEditCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CRichEditCtrlT`、`Create`、`GetWndClassName`、`GetLibraryName`、`GetLineCount`、`GetModify`。

### [`CRichEditCommands`](../../../samples/Windows/WTL/atlctrls.h#L8090) · class_specifier

Windows 样例 / 窗口模板库 · `CRichEditCommands`；基类 / 接口：`: public CEditCommands< T >`；代表操作：`CanCut`、`CanCopy`、`CanClear`、`HasSelection`。

### [`CDragListBoxT`](../../../samples/Windows/WTL/atlctrls.h#L8143) · class_specifier

Windows 样例 / 窗口模板库 · `CDragListBoxT`；基类 / 接口：`: public CListBoxT< TBase >`；代表操作：`CDragListBoxT`、`Create`、`MakeDragList`、`LBItemFromPt`、`DrawInsert`、`GetDragListMessage`。

### [`CDragListNotifyImpl`](../../../samples/Windows/WTL/atlctrls.h#L8212) · class_specifier

Windows 样例 / 窗口模板库 · `CDragListNotifyImpl`；代表操作：`MESSAGE_HANDLER`、`END_MSG_MAP`、`OnDragListNotify`、`OnBeginDrag`、`OnCancelDrag`、`OnDragging`。

### [`CReBarCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L8277) · class_specifier

Windows 样例 / 窗口模板库 · `CReBarCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CReBarCtrlT`、`Create`、`GetWndClassName`、`GetBandCount`、`GetBandInfo`、`SetBandInfo`。

### [`CComboBoxExT`](../../../samples/Windows/WTL/atlctrls.h#L8662) · class_specifier

Windows 样例 / 窗口模板库 · `CComboBoxExT`；基类 / 接口：`: public CComboBoxT< TBase >`；代表操作：`CComboBoxExT`、`Create`、`GetWndClassName`、`GetImageList`、`SetImageList`、`GetExtendedStyle`。

### [`CMonthCalendarCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L8956) · class_specifier

Windows 样例 / 窗口模板库 · `CMonthCalendarCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CMonthCalendarCtrlT`、`Create`、`GetWndClassName`、`GetColor`、`SetColor`、`GetCurSel`。

### [`CDateTimePickerCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L9195) · class_specifier

Windows 样例 / 窗口模板库 · `CDateTimePickerCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CDateTimePickerCtrlT`、`Create`、`GetWndClassName`、`SetFormat`、`GetMonthCalColor`、`SetMonthCalColor`。

### [`CFlatScrollBarImpl`](../../../samples/Windows/WTL/atlctrls.h#L9325) · class_specifier

Windows 样例 / 窗口模板库 · `CFlatScrollBarImpl`；代表操作：`FlatSB_Initialize`、`FlatSB_Uninitialize`、`FlatSB_GetScrollProp`、`FlatSB_SetScrollProp`、`FlatSB_GetScrollPos`、`FlatSB_SetScrollPos`。

### [`CFlatScrollBarT`](../../../samples/Windows/WTL/atlctrls.h#L9418) · class_specifier

Windows 样例 / 窗口模板库 · `CFlatScrollBarT`；基类 / 接口：`: public TBase, public CFlatScrollBarImpl<CFlatScrollBarT< TBase > >`；代表操作：`CFlatScrollBarT`。

### [`CIPAddressCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L9442) · class_specifier

Windows 样例 / 窗口模板库 · `CIPAddressCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CIPAddressCtrlT`、`Create`、`GetWndClassName`、`IsBlank`、`GetAddress`、`SetAddress`。

### [`CPagerCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L9522) · class_specifier

Windows 样例 / 窗口模板库 · `CPagerCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CPagerCtrlT`、`Create`、`GetWndClassName`、`GetButtonSize`、`SetButtonSize`、`GetButtonState`。

### [`CLinkCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L9641) · class_specifier

Windows 样例 / 窗口模板库 · `CLinkCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CLinkCtrlT`、`Create`、`GetWndClassName`、`GetIdealHeight`、`GetItem`、`SetItem`。

### [`CCustomDraw`](../../../samples/Windows/WTL/atlctrls.h#L9716) · class_specifier

Windows 样例 / 窗口模板库 · `CCustomDraw`；代表操作：`IsMsgHandled`、`SetMsgHandled`、`NOTIFY_CODE_HANDLER`、`OnPrePaint`、`OnPostPaint`、`OnPreErase`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_bHandledCD`](../../../samples/Windows/WTL/atlctrls.h#L9720)|`BOOL`|`CCustomDraw` 的成员，承载 `BOOL`|4230|

### [`CCECommandBarCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L9844) · class_specifier

Windows 样例 / 窗口模板库 · `CCECommandBarCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CCECommandBarCtrlT`、`IsVisible`、`GetHeight`、`GetMenu`、`Create`、`Destroy`。

### [`CCECommandBandsCtrlT`](../../../samples/Windows/WTL/atlctrls.h#L9964) · class_specifier

Windows 样例 / 窗口模板库 · `CCECommandBandsCtrlT`；基类 / 接口：`: public TBase`；代表操作：`CCECommandBandsCtrlT`、`IsVisible`、`GetHeight`、`GetCommandBar`、`GetRestoreInformation`、`Create`。

## 4231 · [`samples/Windows/WTL/atlctrlw.h`](../../../samples/Windows/WTL/atlctrlw.h) †

Windows 样例 / 窗口模板库。上游：`4243`。下游：—。

### [`tagCBRPOPUPMENU`](../../../samples/Windows/WTL/atlctrlw.h#L83) · struct_specifier

Windows 样例 / 窗口模板库 · `tagCBRPOPUPMENU`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cbSize`](../../../samples/Windows/WTL/atlctrlw.h#L85)|`int`|`tagCBRPOPUPMENU` 的成员，承载 `int`|4231|
|[`hMenu`](../../../samples/Windows/WTL/atlctrlw.h#L86)|`HMENU`|`tagCBRPOPUPMENU` 的成员，承载 `HMENU`|4231|
|[`uFlags`](../../../samples/Windows/WTL/atlctrlw.h#L87)|`UINT`|`tagCBRPOPUPMENU` 的成员，承载 `UINT`|4231|
|[`x`](../../../samples/Windows/WTL/atlctrlw.h#L88)|`int`|`tagCBRPOPUPMENU` 的成员，承载 `int`|4231|
|[`y`](../../../samples/Windows/WTL/atlctrlw.h#L89)|`int`|`tagCBRPOPUPMENU` 的成员，承载 `int`|4231|
|[`lptpm`](../../../samples/Windows/WTL/atlctrlw.h#L90)|`LPTPMPARAMS`|`tagCBRPOPUPMENU` 的成员，承载 `LPTPMPARAMS`|4231|

### [`CSimpleStack`](../../../samples/Windows/WTL/atlctrlw.h#L95) · class_specifier

Windows 样例 / 窗口模板库 · `CSimpleStack`；基类 / 接口：`: public ATL::CSimpleArray< T >`；代表操作：`Push`、`Pop`、`GetCurrent`。

### [`CCommandBarCtrlBase`](../../../samples/Windows/WTL/atlctrlw.h#L133) · class_specifier

Windows 样例 / 窗口模板库 · `CCommandBarCtrlBase`；基类 / 接口：`: public CToolBarCtrl`；代表操作：`CCommandBarCtrlBase`、`IsCommandBarBase`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`s_pmapMsgHook`](../../../samples/Windows/WTL/atlctrlw.h#L146)|`CMsgHookMap*`|`CCommandBarCtrlBase` 的成员，承载 `CMsgHookMap*`|4231|
|[`s_hCreateHook`](../../../samples/Windows/WTL/atlctrlw.h#L148)|`HHOOK`|`CCommandBarCtrlBase` 的成员，承载 `HHOOK`|4231|
|[`s_bW2K`](../../../samples/Windows/WTL/atlctrlw.h#L149)|`bool`|`CCommandBarCtrlBase` 的成员，承载 `bool`|4231|
|[`s_pCurrentBar`](../../../samples/Windows/WTL/atlctrlw.h#L150)|`CCommandBarCtrlBase*`|`CCommandBarCtrlBase` 的成员，承载 `CCommandBarCtrlBase*`|4231|
|[`s_bStaticInit`](../../../samples/Windows/WTL/atlctrlw.h#L151)|`bool`|`CCommandBarCtrlBase` 的成员，承载 `bool`|4231|
|[`m_stackMenuWnd`](../../../samples/Windows/WTL/atlctrlw.h#L153)|`CSimpleStack<HWND>`|`CCommandBarCtrlBase` 的成员，承载 `CSimpleStack<HWND>`|4231|
|[`m_stackMenuHandle`](../../../samples/Windows/WTL/atlctrlw.h#L154)|`CSimpleStack<HMENU>`|`CCommandBarCtrlBase` 的成员，承载 `CSimpleStack<HMENU>`|4231|
|[`m_hWndHook`](../../../samples/Windows/WTL/atlctrlw.h#L156)|`HWND`|`CCommandBarCtrlBase` 的成员，承载 `HWND`|4231|
|[`m_dwMagic`](../../../samples/Windows/WTL/atlctrlw.h#L157)|`DWORD`|`CCommandBarCtrlBase` 的成员，承载 `DWORD`|4231|

### [`CCommandBarCtrlBase._MsgHookData`](../../../samples/Windows/WTL/atlctrlw.h#L136) · struct_specifier

Windows 样例 / 窗口模板库 · `CCommandBarCtrlBase._MsgHookData`；代表操作：`_MsgHookData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hMsgHook`](../../../samples/Windows/WTL/atlctrlw.h#L138)|`HHOOK`|`CCommandBarCtrlBase._MsgHookData` 的成员，承载 `HHOOK`|4231|
|[`dwUsage`](../../../samples/Windows/WTL/atlctrlw.h#L139)|`DWORD`|`CCommandBarCtrlBase._MsgHookData` 的成员，承载 `DWORD`|4231|

### [`CCommandBarCtrl`](../../../samples/Windows/WTL/atlctrlw.h#L3257) · class_specifier

Windows 样例 / 窗口模板库 · `CCommandBarCtrl`；基类 / 接口：`: public CCommandBarCtrlImpl<CCommandBarCtrl>`；代表操作：—。

### [`CMDICommandBarCtrl`](../../../samples/Windows/WTL/atlctrlw.h#L4149) · class_specifier

Windows 样例 / 窗口模板库 · `CMDICommandBarCtrl`；基类 / 接口：`: public CMDICommandBarCtrlImpl<CMDICommandBarCtrl>`；代表操作：—。

## 4232 · [`samples/Windows/WTL/atlctrlx.h`](../../../samples/Windows/WTL/atlctrlx.h) †

Windows 样例 / 窗口模板库。上游：—。下游：—。

### [`CBitmapButton`](../../../samples/Windows/WTL/atlctrlx.h#L569) · class_specifier

Windows 样例 / 窗口模板库 · `CBitmapButton`；基类 / 接口：`: public CBitmapButtonImpl<CBitmapButton>`；代表操作：—。

### [`CCheckListViewCtrlImplTraits`](../../../samples/Windows/WTL/atlctrlx.h#L586) · class_specifier

Windows 样例 / 窗口模板库 · `CCheckListViewCtrlImplTraits`；代表操作：`GetWndStyle`、`GetWndExStyle`、`GetExtendedLVStyle`。

### [`CCheckListViewCtrl`](../../../samples/Windows/WTL/atlctrlx.h#L711) · class_specifier

Windows 样例 / 窗口模板库 · `CCheckListViewCtrl`；基类 / 接口：`: public CCheckListViewCtrlImpl<CCheckListViewCtrl>`；代表操作：—。

### [`匿名@722`](../../../samples/Windows/WTL/atlctrlx.h#L722) · struct_specifier

Windows 样例 / 窗口模板库 · `匿名@722`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`xHotSpot`](../../../samples/Windows/WTL/atlctrlx.h#L725)|`int`|`匿名@722` 的成员，承载 `int`|4232|
|[`yHotSpot`](../../../samples/Windows/WTL/atlctrlx.h#L726)|`int`|`匿名@722` 的成员，承载 `int`|4232|
|[`arrANDPlane`](../../../samples/Windows/WTL/atlctrlx.h#L727)|`unsigned char`|`匿名@722` 的成员，承载 `unsigned char`|4232|
|[`arrXORPlane`](../../../samples/Windows/WTL/atlctrlx.h#L728)|`unsigned char`|`匿名@722` 的成员，承载 `unsigned char`|4232|

### [`CHyperLink`](../../../samples/Windows/WTL/atlctrlx.h#L1819) · class_specifier

Windows 样例 / 窗口模板库 · `CHyperLink`；基类 / 接口：`: public CHyperLinkImpl<CHyperLink>`；代表操作：—。

### [`CWaitCursor`](../../../samples/Windows/WTL/atlctrlx.h#L1829) · class_specifier

Windows 样例 / 窗口模板库 · `CWaitCursor`；代表操作：`CWaitCursor`、`~CWaitCursor`、`Set`、`Restore`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hWaitCursor`](../../../samples/Windows/WTL/atlctrlx.h#L1833)|`HCURSOR`|`CWaitCursor` 的成员，承载 `HCURSOR`|4232|
|[`m_hOldCursor`](../../../samples/Windows/WTL/atlctrlx.h#L1834)|`HCURSOR`|`CWaitCursor` 的成员，承载 `HCURSOR`|4232|
|[`m_bInUse`](../../../samples/Windows/WTL/atlctrlx.h#L1835)|`bool`|`CWaitCursor` 的成员，承载 `bool`|4232|

### [`CCustomWaitCursor`](../../../samples/Windows/WTL/atlctrlx.h#L1877) · class_specifier

Windows 样例 / 窗口模板库 · `CCustomWaitCursor`；基类 / 接口：`: public CWaitCursor`；代表操作：`CCustomWaitCursor`、`~CCustomWaitCursor`。

### [`CMultiPaneStatusBarCtrl`](../../../samples/Windows/WTL/atlctrlx.h#L2223) · class_specifier

Windows 样例 / 窗口模板库 · `CMultiPaneStatusBarCtrl`；基类 / 接口：`: public CMultiPaneStatusBarCtrlImpl<CMultiPaneStatusBarCtrl>`；代表操作：—。

### [`CPaneContainer`](../../../samples/Windows/WTL/atlctrlx.h#L2851) · class_specifier

Windows 样例 / 窗口模板库 · `CPaneContainer`；基类 / 接口：`: public CPaneContainerImpl<CPaneContainer>`；代表操作：—。

### [`tagNMSORTLISTVIEW`](../../../samples/Windows/WTL/atlctrlx.h#L2868) · struct_specifier

Windows 样例 / 窗口模板库 · `tagNMSORTLISTVIEW`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hdr`](../../../samples/Windows/WTL/atlctrlx.h#L2870)|`NMHDR`|`tagNMSORTLISTVIEW` 的成员，承载 `NMHDR`|4232|
|[`iNewSortColumn`](../../../samples/Windows/WTL/atlctrlx.h#L2871)|`int`|`tagNMSORTLISTVIEW` 的成员，承载 `int`|4232|
|[`iOldSortColumn`](../../../samples/Windows/WTL/atlctrlx.h#L2872)|`int`|`tagNMSORTLISTVIEW` 的成员，承载 `int`|4232|

### [`CSortListViewImpl`](../../../samples/Windows/WTL/atlctrlx.h#L2893) · class_specifier

Windows 样例 / 窗口模板库 · `CSortListViewImpl`；代表操作：`CSortListViewImpl`、`SetSortColumn`、`GetSortColumn`、`SetColumnSortType`、`GetColumnSortType`、`GetColumnCount`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_bSortDescending`](../../../samples/Windows/WTL/atlctrlx.h#L2930)|`bool`|`CSortListViewImpl` 的成员，承载 `bool`|4232|
|[`m_bCommCtrl6`](../../../samples/Windows/WTL/atlctrlx.h#L2931)|`bool`|`CSortListViewImpl` 的成员，承载 `bool`|4232|
|[`m_iSortColumn`](../../../samples/Windows/WTL/atlctrlx.h#L2932)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`m_bmSort`](../../../samples/Windows/WTL/atlctrlx.h#L2933)|`CBitmap`|`CSortListViewImpl` 的成员，承载 `CBitmap`|4232|
|[`m_fmtOldSortCol`](../../../samples/Windows/WTL/atlctrlx.h#L2934)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`m_hbmOldSortCol`](../../../samples/Windows/WTL/atlctrlx.h#L2935)|`HBITMAP`|`CSortListViewImpl` 的成员，承载 `HBITMAP`|4232|
|[`m_dwSortLVExtendedStyle`](../../../samples/Windows/WTL/atlctrlx.h#L2936)|`DWORD`|`CSortListViewImpl` 的成员，承载 `DWORD`|4232|
|[`m_arrColSortType`](../../../samples/Windows/WTL/atlctrlx.h#L2937)|`ATL::CSimpleArray<WORD>`|`CSortListViewImpl` 的成员，承载 `ATL::CSimpleArray<WORD>`|4232|
|[`m_bUseWaitCursor`](../../../samples/Windows/WTL/atlctrlx.h#L2938)|`bool`|`CSortListViewImpl` 的成员，承载 `bool`|4232|
|[`CALLBACK`](../../../samples/Windows/WTL/atlctrlx.h#L3386)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`CALLBACK`](../../../samples/Windows/WTL/atlctrlx.h#L3398)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`CALLBACK`](../../../samples/Windows/WTL/atlctrlx.h#L3410)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`CALLBACK`](../../../samples/Windows/WTL/atlctrlx.h#L3426)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`CALLBACK`](../../../samples/Windows/WTL/atlctrlx.h#L3442)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`CALLBACK`](../../../samples/Windows/WTL/atlctrlx.h#L3455)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|
|[`CALLBACK`](../../../samples/Windows/WTL/atlctrlx.h#L3595)|`int`|`CSortListViewImpl` 的成员，承载 `int`|4232|

### [`CSortListViewImpl.LVCompareParam`](../../../samples/Windows/WTL/atlctrlx.h#L2909) · struct_specifier

Windows 样例 / 窗口模板库 · `CSortListViewImpl.LVCompareParam`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`iItem`](../../../samples/Windows/WTL/atlctrlx.h#L2911)|`int`|`CSortListViewImpl.LVCompareParam` 的成员，承载 `int`|4232|
|[`dwItemData`](../../../samples/Windows/WTL/atlctrlx.h#L2912)|`DWORD_PTR`|`CSortListViewImpl.LVCompareParam` 的成员，承载 `DWORD_PTR`|4232|

### [`CSortListViewImpl.LVCompareParam.匿名@2913`](../../../samples/Windows/WTL/atlctrlx.h#L2913) · union_specifier

Windows 样例 / 窗口模板库 · `CSortListViewImpl.LVCompareParam.匿名@2913`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`lValue`](../../../samples/Windows/WTL/atlctrlx.h#L2915)|`long`|`CSortListViewImpl.LVCompareParam.匿名@2913` 的成员，承载 `long`|4232|
|[`dblValue`](../../../samples/Windows/WTL/atlctrlx.h#L2916)|`double`|`CSortListViewImpl.LVCompareParam.匿名@2913` 的成员，承载 `double`|4232|
|[`decValue`](../../../samples/Windows/WTL/atlctrlx.h#L2917)|`DECIMAL`|`CSortListViewImpl.LVCompareParam.匿名@2913` 的成员，承载 `DECIMAL`|4232|
|[`pszValue`](../../../samples/Windows/WTL/atlctrlx.h#L2918)|`LPCTSTR`|`CSortListViewImpl.LVCompareParam.匿名@2913` 的成员，承载 `LPCTSTR`|4232|

### [`CSortListViewImpl.LVSortInfo`](../../../samples/Windows/WTL/atlctrlx.h#L2923) · struct_specifier

Windows 样例 / 窗口模板库 · `CSortListViewImpl.LVSortInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pT`](../../../samples/Windows/WTL/atlctrlx.h#L2925)|`T*`|`CSortListViewImpl.LVSortInfo` 的成员，承载 `T*`|4232|
|[`iSortCol`](../../../samples/Windows/WTL/atlctrlx.h#L2926)|`int`|`CSortListViewImpl.LVSortInfo` 的成员，承载 `int`|4232|
|[`bDescending`](../../../samples/Windows/WTL/atlctrlx.h#L2927)|`bool`|`CSortListViewImpl.LVSortInfo` 的成员，承载 `bool`|4232|

### [`CSortListViewCtrl`](../../../samples/Windows/WTL/atlctrlx.h#L3719) · class_specifier

Windows 样例 / 窗口模板库 · `CSortListViewCtrl`；基类 / 接口：`: public CSortListViewCtrlImpl<CSortListViewCtrl>`；代表操作：—。

### [`TBVCONTEXTMENUINFO`](../../../samples/Windows/WTL/atlctrlx.h#L3734) · struct_specifier

Windows 样例 / 窗口模板库 · `TBVCONTEXTMENUINFO`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hdr`](../../../samples/Windows/WTL/atlctrlx.h#L3736)|`NMHDR`|`TBVCONTEXTMENUINFO` 的成员，承载 `NMHDR`|4232|
|[`pt`](../../../samples/Windows/WTL/atlctrlx.h#L3737)|`POINT`|`TBVCONTEXTMENUINFO` 的成员，承载 `POINT`|4232|

### [`CTabView`](../../../samples/Windows/WTL/atlctrlx.h#L4971) · class_specifier

Windows 样例 / 窗口模板库 · `CTabView`；基类 / 接口：`: public CTabViewImpl<CTabView>`；代表操作：—。

## 4233 · [`samples/Windows/WTL/atlddx.h`](../../../samples/Windows/WTL/atlddx.h)

Windows 样例 / 窗口模板库。上游：—。下游：`float.h`。

### [`CWinDataExchange`](../../../samples/Windows/WTL/atlddx.h#L163) · class_specifier

Windows 样例 / 窗口模板库 · `CWinDataExchange`；代表操作：`DoDataExchange`、`DDX_Text`、`DDX_Int`、`_AtlSimpleFloatParse`、`DDX_Float`、`DDX_Control`。

### [`CWinDataExchange._XTextData`](../../../samples/Windows/WTL/atlddx.h#L185) · struct_specifier

Windows 样例 / 窗口模板库 · `CWinDataExchange._XTextData`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nLength`](../../../samples/Windows/WTL/atlddx.h#L187)|`int`|`CWinDataExchange._XTextData` 的成员，承载 `int`|4233|
|[`nMaxLength`](../../../samples/Windows/WTL/atlddx.h#L188)|`int`|`CWinDataExchange._XTextData` 的成员，承载 `int`|4233|

### [`CWinDataExchange._XIntData`](../../../samples/Windows/WTL/atlddx.h#L191) · struct_specifier

Windows 样例 / 窗口模板库 · `CWinDataExchange._XIntData`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nVal`](../../../samples/Windows/WTL/atlddx.h#L193)|`long`|`CWinDataExchange._XIntData` 的成员，承载 `long`|4233|
|[`nMin`](../../../samples/Windows/WTL/atlddx.h#L194)|`long`|`CWinDataExchange._XIntData` 的成员，承载 `long`|4233|
|[`nMax`](../../../samples/Windows/WTL/atlddx.h#L195)|`long`|`CWinDataExchange._XIntData` 的成员，承载 `long`|4233|

### [`CWinDataExchange._XFloatData`](../../../samples/Windows/WTL/atlddx.h#L198) · struct_specifier

Windows 样例 / 窗口模板库 · `CWinDataExchange._XFloatData`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nVal`](../../../samples/Windows/WTL/atlddx.h#L200)|`double`|`CWinDataExchange._XFloatData` 的成员，承载 `double`|4233|
|[`nMin`](../../../samples/Windows/WTL/atlddx.h#L201)|`double`|`CWinDataExchange._XFloatData` 的成员，承载 `double`|4233|
|[`nMax`](../../../samples/Windows/WTL/atlddx.h#L202)|`double`|`CWinDataExchange._XFloatData` 的成员，承载 `double`|4233|

### [`CWinDataExchange._XData`](../../../samples/Windows/WTL/atlddx.h#L205) · struct_specifier

Windows 样例 / 窗口模板库 · `CWinDataExchange._XData`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nDataType`](../../../samples/Windows/WTL/atlddx.h#L207)|`_XDataType`|`CWinDataExchange._XData` 的成员，承载 `_XDataType`|4233|

### [`CWinDataExchange._XData.匿名@208`](../../../samples/Windows/WTL/atlddx.h#L208) · union_specifier

Windows 样例 / 窗口模板库 · `CWinDataExchange._XData.匿名@208`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`textData`](../../../samples/Windows/WTL/atlddx.h#L210)|`_XTextData`|`CWinDataExchange._XData.匿名@208` 的成员，承载 `_XTextData`|4233|
|[`intData`](../../../samples/Windows/WTL/atlddx.h#L211)|`_XIntData`|`CWinDataExchange._XData.匿名@208` 的成员，承载 `_XIntData`|4233|
|[`floatData`](../../../samples/Windows/WTL/atlddx.h#L212)|`_XFloatData`|`CWinDataExchange._XData.匿名@208` 的成员，承载 `_XFloatData`|4233|

## 4234 · [`samples/Windows/WTL/atldlgs.h`](../../../samples/Windows/WTL/atldlgs.h) †

Windows 样例 / 窗口模板库。上游：—。下游：`atlcom.h`、`commdlg.h`、`shlobj.h`、`shobjidl.h`。

### [`CMultiFileDialog`](../../../samples/Windows/WTL/atldlgs.h#L853) · class_specifier

Windows 样例 / 窗口模板库 · `CMultiFileDialog`；基类 / 接口：`: public CMultiFileDialogImpl<CMultiFileDialog>`；代表操作：`CMultiFileDialog`、`END_MSG_MAP`、`CShellFileDialogImpl`、`CFolderDialogImpl`、`Create`、`StartWindowProc`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CCommonDialogImplBase`](../../../samples/Windows/WTL/atldlgs.h#L1564)|`class ATL_NO_VTABLE`|`CMultiFileDialog` 的成员，承载 `class ATL_NO_VTABLE`|4234|
|[`CALLBACK`](../../../samples/Windows/WTL/atldlgs.h#L1603)|`LRESULT`|`CMultiFileDialog` 的成员，承载 `LRESULT`|4234|

### [`CMultiFileDialog.CShellFileOpenDialog`](../../../samples/Windows/WTL/atldlgs.h#L1226) · class_specifier

Windows 样例 / 窗口模板库 · `CMultiFileDialog.CShellFileOpenDialog`；基类 / 接口：`: public CShellFileOpenDialogImpl<CShellFileOpenDialog>`；代表操作：`CShellFileOpenDialog`、`_Advise`、`_Unadvise`。

### [`CMultiFileDialog.CShellFileSaveDialog`](../../../samples/Windows/WTL/atldlgs.h#L1276) · class_specifier

Windows 样例 / 窗口模板库 · `CMultiFileDialog.CShellFileSaveDialog`；基类 / 接口：`: public CShellFileSaveDialogImpl<CShellFileSaveDialog>`；代表操作：`CShellFileSaveDialog`、`_Advise`、`_Unadvise`。

### [`CMultiFileDialog.CFolderDialog`](../../../samples/Windows/WTL/atldlgs.h#L1550) · class_specifier

Windows 样例 / 窗口模板库 · `CMultiFileDialog.CFolderDialog`；基类 / 接口：`: public CFolderDialogImpl<CFolderDialog>`；代表操作：`CFolderDialog`。

### [`CRichEditFontDialog`](../../../samples/Windows/WTL/atldlgs.h#L1927) · class_specifier

Windows 样例 / 窗口模板库 · `CRichEditFontDialog`；基类 / 接口：`: public CRichEditFontDialogImpl<CRichEditFontDialog>`；代表操作：`CRichEditFontDialog`、`DECLARE_EMPTY_MSG_MAP`、`CCommonDialogImplBase`、`DoModal`、`EndDialog`、`GetDefaults`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`IID_IPrintDialogCallback`](../../../samples/Windows/WTL/atldlgs.h#L2392)|`C`|`CRichEditFontDialog` 的成员，承载 `C`|4234|
|[`IID_IPrintDialogServices`](../../../samples/Windows/WTL/atldlgs.h#L2393)|`C`|`CRichEditFontDialog` 的成员，承载 `C`|4234|
|[`STDMETHODCALLTYPE`](../../../samples/Windows/WTL/atldlgs.h#L2582)|`ULONG`|`CRichEditFontDialog` 的成员，承载 `ULONG`|4234|
|[`STDMETHODCALLTYPE`](../../../samples/Windows/WTL/atldlgs.h#L2587)|`ULONG`|`CRichEditFontDialog` 的成员，承载 `ULONG`|4234|

### [`CRichEditFontDialog.CColorDialog`](../../../samples/Windows/WTL/atldlgs.h#L2133) · class_specifier

Windows 样例 / 窗口模板库 · `CRichEditFontDialog.CColorDialog`；基类 / 接口：`: public CColorDialogImpl<CColorDialog>`；代表操作：`CColorDialog`、`DECLARE_EMPTY_MSG_MAP`、`_AtlCreateDC`、`CCommonDialogImplBase`。

### [`CRichEditFontDialog.CColorDialog.CPrintDialog`](../../../samples/Windows/WTL/atldlgs.h#L2367) · class_specifier

Windows 样例 / 窗口模板库 · `CRichEditFontDialog.CColorDialog.CPrintDialog`；基类 / 接口：`: public CPrintDialogImpl<CPrintDialog>`；代表操作：`CPrintDialog`。

### [`CPrintDialogEx`](../../../samples/Windows/WTL/atldlgs.h#L2621) · class_specifier

Windows 样例 / 窗口模板库 · `CPrintDialogEx`；基类 / 接口：`: public CPrintDialogExImpl<CPrintDialogEx>`；代表操作：`CPrintDialogEx`、`DECLARE_EMPTY_MSG_MAP`、`CCommonDialogImplBase`、`CFindReplaceDialogImpl`、`OnSheetInitialized`、`Create`。

### [`CPrintDialogEx.CPageSetupDialog`](../../../samples/Windows/WTL/atldlgs.h#L2783) · class_specifier

Windows 样例 / 窗口模板库 · `CPrintDialogEx.CPageSetupDialog`；基类 / 接口：`: public CPageSetupDialogImpl<CPageSetupDialog>`；代表操作：`CPageSetupDialog`、`PaintHookProc`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CALLBACK`](../../../samples/Windows/WTL/atldlgs.h#L2791)|`UINT_PTR`|`CPrintDialogEx.CPageSetupDialog` 的成员，承载 `UINT_PTR`|4234|

### [`CPropertySheet`](../../../samples/Windows/WTL/atldlgs.h#L4259) · class_specifier

Windows 样例 / 窗口模板库 · `CPropertySheet`；基类 / 接口：`: public CPropertySheetImpl<CPropertySheet>`；代表操作：`CPropertySheet`。

### [`CPropertyPageWindow`](../../../samples/Windows/WTL/atldlgs.h#L4271) · class_specifier

Windows 样例 / 窗口模板库 · `CPropertyPageWindow`；基类 / 接口：`: public ATL::CWindow`；代表操作：`CPropertyPageWindow`、`GetPropertySheet`、`Apply`、`CancelToClose`、`SetModified`、`QuerySiblings`。

### [`CAxPropertyPage`](../../../samples/Windows/WTL/atldlgs.h#L5118) · class_specifier

Windows 样例 / 窗口模板库 · `CAxPropertyPage`；基类 / 接口：`: public CAxPropertyPageImpl<CAxPropertyPage<t_wDlgTemplateID> >`；代表操作：`CAxPropertyPage`、`END_MSG_MAP`、`DECLARE_EMPTY_MSG_MAP`。

### [`CWizard97SheetWindow`](../../../samples/Windows/WTL/atldlgs.h#L5206) · class_specifier

Windows 样例 / 窗口模板库 · `CWizard97SheetWindow`；基类 / 接口：`: public CPropertySheetWindow`；代表操作：`CWizard97SheetWindow`、`GetExteriorPageTitleFont`、`GetBulletFont`、`GetMessage_GetExteriorPageTitleFont`、`GetMessage_GetBulletFont`、`Create`。

### [`CWizard97PageWindow`](../../../samples/Windows/WTL/atldlgs.h#L5420) · class_specifier

Windows 样例 / 窗口模板库 · `CWizard97PageWindow`；基类 / 接口：`: public CPropertyPageWindow`；代表操作：`CWizard97PageWindow`、`GetPropertySheet`、`GetExteriorPageTitleFont`、`GetBulletFont`、`Create`。

### [`CAeroWizardFrameWindow`](../../../samples/Windows/WTL/atldlgs.h#L5553) · class_specifier

Windows 样例 / 窗口模板库 · `CAeroWizardFrameWindow`；基类 / 接口：`: public CPropertySheetWindow`；代表操作：`CAeroWizardFrameWindow`、`SetNextText`、`ShowWizardButtons`、`EnableWizardButtons`、`SetButtonText`。

### [`CAeroWizardPageWindow`](../../../samples/Windows/WTL/atldlgs.h#L5654) · class_specifier

Windows 样例 / 窗口模板库 · `CAeroWizardPageWindow`；基类 / 接口：`: public CPropertyPageWindow`；代表操作：`CAeroWizardPageWindow`、`GetAeroWizardFrame`、`SetNextText`、`ShowWizardButtons`、`EnableWizardButtons`、`SetButtonText`。

### [`CAeroWizardPage`](../../../samples/Windows/WTL/atldlgs.h#L5722) · class_specifier

Windows 样例 / 窗口模板库 · `CAeroWizardPage`；基类 / 接口：`: public CAeroWizardPageImpl<CAeroWizardPage<t_wDlgTemplateID> >`；代表操作：`CAeroWizardPage`、`DECLARE_EMPTY_MSG_MAP`、`AtlTaskDialog`、`CTaskDialogImpl`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CAxPropertyPageImpl`](../../../samples/Windows/WTL/atldlgs.h#L5742)|`class ATL_NO_VTABLE`|`CAeroWizardPage` 的成员，承载 `class ATL_NO_VTABLE`|4234|

### [`CAeroWizardPage.CAeroWizardAxPage`](../../../samples/Windows/WTL/atldlgs.h#L5754) · class_specifier

Windows 样例 / 窗口模板库 · `CAeroWizardPage.CAeroWizardAxPage`；基类 / 接口：`: public CAeroWizardAxPageImpl<CAeroWizardAxPage<t_wDlgTemplateID> >`；代表操作：`CAeroWizardAxPage`、`END_MSG_MAP`、`DECLARE_EMPTY_MSG_MAP`。

### [`CAeroWizardPage.CTaskDialogConfig`](../../../samples/Windows/WTL/atldlgs.h#L5833) · class_specifier

Windows 样例 / 窗口模板库 · `CAeroWizardPage.CTaskDialogConfig`；基类 / 接口：`: public TASKDIALOGCONFIG`；代表操作：`CTaskDialogConfig`、`Init`、`SetCommonButtons`、`SetWindowTitle`、`SetMainIcon`、`SetMainInstructionText`。

### [`CAeroWizardPage.CTaskDialog`](../../../samples/Windows/WTL/atldlgs.h#L6373) · class_specifier

Windows 样例 / 窗口模板库 · `CAeroWizardPage.CTaskDialog`；基类 / 接口：`: public CTaskDialogImpl<CTaskDialog>`；代表操作：`CTaskDialog`。

## 4235 · [`samples/Windows/WTL/atldwm.h`](../../../samples/Windows/WTL/atldwm.h) †

Windows 样例 / 窗口模板库。上游：—。下游：`dwmapi.h`。

### [`CDwm`](../../../samples/Windows/WTL/atldwm.h#L66) · class_specifier

Windows 样例 / 窗口模板库 · `CDwm`；代表操作：`CDwm`、`IsDwmSupported`、`DwmIsCompositionEnabled`、`DwmEnableComposition`、`DwmEnableMMCSS`、`DwmGetColorizationColor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_nIsDwmSupported`](../../../samples/Windows/WTL/atldwm.h#L70)|`int`|`CDwm` 的成员，承载 `int`|4235|

### [`CDwmImpl`](../../../samples/Windows/WTL/atldwm.h#L146) · class_specifier

Windows 样例 / 窗口模板库 · `CDwmImpl`；基类 / 接口：`: public TBase`；代表操作：`DwmEnableBlurBehindWindow`、`DwmExtendFrameIntoClientArea`、`DwmExtendFrameIntoEntireClientArea`、`DwmGetCompositionTimingInfo`、`DwmGetWindowAttribute`、`DwmModifyPreviousDxFrameDuration`。

### [`CDwmWindowT`](../../../samples/Windows/WTL/atldwm.h#L237) · class_specifier

Windows 样例 / 窗口模板库 · `CDwmWindowT`；基类 / 接口：`: public TBase, public CDwmImpl<CDwmWindowT< TBase > >`；代表操作：`CDwmWindowT`。

### [`CDwmThumbnailT`](../../../samples/Windows/WTL/atldwm.h#L257) · class_specifier

Windows 样例 / 窗口模板库 · `CDwmThumbnailT`；基类 / 接口：`: public TBase`；代表操作：`CDwmThumbnailT`、`~CDwmThumbnailT`、`Attach`、`Detach`、`Register`、`Unregister`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hThumbnail`](../../../samples/Windows/WTL/atldwm.h#L261)|`HTHUMBNAIL`|`CDwmThumbnailT` 的成员，承载 `HTHUMBNAIL`|4235|

### [`CAeroControlImpl`](../../../samples/Windows/WTL/atldwm.h#L343) · class_specifier

Windows 样例 / 窗口模板库 · `CAeroControlImpl`；基类 / 接口：`: public CThemeImpl<T>, public CBufferedPaintImpl<T>, public ATL::CWindowImpl<T, TBase, TWinTraits>`；代表操作：`CAeroControlImpl`、`GetThemeName`、`MESSAGE_HANDLER`、`END_MSG_MAP`、`OnCreate`、`OnActivate`。

## 4236 · [`samples/Windows/WTL/atlfind.h`](../../../samples/Windows/WTL/atlfind.h) †

Windows 样例 / 窗口模板库。上游：—。下游：—。

### [`CEditFindReplaceImplBase`](../../../samples/Windows/WTL/atlfind.h#L50) · class_specifier

Windows 样例 / 窗口模板库 · `CEditFindReplaceImplBase`；代表操作：`CEditFindReplaceImplBase`、`OnFindReplaceCmd`、`OnEditFind`、`OnEditRepeat`、`OnEditReplace`、`CreateFindReplaceDialog(BOOL bFindOnly, // TRUE for Find, FALSE for FindReplace LPCTSTR lpszFindWhat, LPCTSTR lpszReplaceWith = NULL, DWORD dwFlags = FR_DOWN, HWND hWndParent = NULL)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_pFindReplaceDialog`](../../../samples/Windows/WTL/atlfind.h#L57)|`TFindReplaceDialog*`|`CEditFindReplaceImplBase` 的成员，承载 `TFindReplaceDialog*`|4236|
|[`m_sFindNext`](../../../samples/Windows/WTL/atlfind.h#L58)|`_CSTRING_NS::CAtlString`|`CEditFindReplaceImplBase` 的成员，承载 `_CSTRING_NS::CAtlString`|4236|
|[`m_sReplaceWith`](../../../samples/Windows/WTL/atlfind.h#L58)|`_CSTRING_NS::CAtlString`|`CEditFindReplaceImplBase` 的成员，承载 `_CSTRING_NS::CAtlString`|4236|
|[`m_bFindOnly`](../../../samples/Windows/WTL/atlfind.h#L59)|`BOOL`|`CEditFindReplaceImplBase` 的成员，承载 `BOOL`|4236|
|[`m_bFirstSearch`](../../../samples/Windows/WTL/atlfind.h#L59)|`BOOL`|`CEditFindReplaceImplBase` 的成员，承载 `BOOL`|4236|
|[`m_bMatchCase`](../../../samples/Windows/WTL/atlfind.h#L59)|`BOOL`|`CEditFindReplaceImplBase` 的成员，承载 `BOOL`|4236|
|[`m_bWholeWord`](../../../samples/Windows/WTL/atlfind.h#L59)|`BOOL`|`CEditFindReplaceImplBase` 的成员，承载 `BOOL`|4236|
|[`m_bFindDown`](../../../samples/Windows/WTL/atlfind.h#L59)|`BOOL`|`CEditFindReplaceImplBase` 的成员，承载 `BOOL`|4236|
|[`m_nInitialSearchPos`](../../../samples/Windows/WTL/atlfind.h#L60)|`LONG`|`CEditFindReplaceImplBase` 的成员，承载 `LONG`|4236|
|[`m_hOldCursor`](../../../samples/Windows/WTL/atlfind.h#L61)|`HCURSOR`|`CEditFindReplaceImplBase` 的成员，承载 `HCURSOR`|4236|

## 4237 · [`samples/Windows/WTL/atlframe.h`](../../../samples/Windows/WTL/atlframe.h) †

Windows 样例 / 窗口模板库。上游：`4243`。下游：—。

### [`CFrameWndClassInfo`](../../../samples/Windows/WTL/atlframe.h#L52) · class_specifier

Windows 样例 / 窗口模板库 · `CFrameWndClassInfo`；代表操作：`Register`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_wc`](../../../samples/Windows/WTL/atlframe.h#L57)|`WNDCLASSEX`|`CFrameWndClassInfo` 的成员，承载 `WNDCLASSEX`|4237|
|[`m_wc`](../../../samples/Windows/WTL/atlframe.h#L60)|`WNDCLASS`|`CFrameWndClassInfo` 的成员，承载 `WNDCLASS`|4237|
|[`m_lpszOrigName`](../../../samples/Windows/WTL/atlframe.h#L62)|`LPCTSTR`|`CFrameWndClassInfo` 的成员，承载 `LPCTSTR`|4237|
|[`pWndProc`](../../../samples/Windows/WTL/atlframe.h#L63)|`WNDPROC`|`CFrameWndClassInfo` 的成员，承载 `WNDPROC`|4237|
|[`m_lpszCursorID`](../../../samples/Windows/WTL/atlframe.h#L64)|`LPCTSTR`|`CFrameWndClassInfo` 的成员，承载 `LPCTSTR`|4237|
|[`m_bSystemCursor`](../../../samples/Windows/WTL/atlframe.h#L65)|`BOOL`|`CFrameWndClassInfo` 的成员，承载 `BOOL`|4237|
|[`m_atom`](../../../samples/Windows/WTL/atlframe.h#L66)|`ATOM`|`CFrameWndClassInfo` 的成员，承载 `ATOM`|4237|
|[`m_szAutoName`](../../../samples/Windows/WTL/atlframe.h#L67)|`TCHAR`|`CFrameWndClassInfo` 的成员，承载 `TCHAR`|4237|
|[`m_uCommonResourceID`](../../../samples/Windows/WTL/atlframe.h#L68)|`UINT`|`CFrameWndClassInfo` 的成员，承载 `UINT`|4237|

### [`_AtlFrameWnd_CmdBarPopupMenu`](../../../samples/Windows/WTL/atlframe.h#L354) · struct_specifier

Windows 样例 / 窗口模板库 · `_AtlFrameWnd_CmdBarPopupMenu`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cbSize`](../../../samples/Windows/WTL/atlframe.h#L356)|`int`|`_AtlFrameWnd_CmdBarPopupMenu` 的成员，承载 `int`|4237|
|[`hMenu`](../../../samples/Windows/WTL/atlframe.h#L357)|`HMENU`|`_AtlFrameWnd_CmdBarPopupMenu` 的成员，承载 `HMENU`|4237|
|[`uFlags`](../../../samples/Windows/WTL/atlframe.h#L358)|`UINT`|`_AtlFrameWnd_CmdBarPopupMenu` 的成员，承载 `UINT`|4237|
|[`x`](../../../samples/Windows/WTL/atlframe.h#L359)|`int`|`_AtlFrameWnd_CmdBarPopupMenu` 的成员，承载 `int`|4237|
|[`y`](../../../samples/Windows/WTL/atlframe.h#L360)|`int`|`_AtlFrameWnd_CmdBarPopupMenu` 的成员，承载 `int`|4237|
|[`lptpm`](../../../samples/Windows/WTL/atlframe.h#L361)|`LPTPMPARAMS`|`_AtlFrameWnd_CmdBarPopupMenu` 的成员，承载 `LPTPMPARAMS`|4237|

### [`CMDIWindow`](../../../samples/Windows/WTL/atlframe.h#L1294) · class_specifier

Windows 样例 / 窗口模板库 · `CMDIWindow`；基类 / 接口：`: public ATL::CWindow`；代表操作：`CMDIWindow`、`MDIGetActive`、`MDIActivate`、`MDINext`、`MDIMaximize`、`MDIRestore`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hWndMDIClient`](../../../samples/Windows/WTL/atlframe.h#L1298)|`HWND`|`CMDIWindow` 的成员，承载 `HWND`|4237|
|[`m_hMenu`](../../../samples/Windows/WTL/atlframe.h#L1299)|`HMENU`|`CMDIWindow` 的成员，承载 `HMENU`|4237|

### [`COwnerDraw`](../../../samples/Windows/WTL/atlframe.h#L1928) · class_specifier

Windows 样例 / 窗口模板库 · `COwnerDraw`；代表操作：`IsMsgHandled`、`SetMsgHandled`、`MESSAGE_HANDLER`、`OnMeasureItem`、`OnCompareItem`、`OnDeleteItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_bHandledOD`](../../../samples/Windows/WTL/atlframe.h#L1932)|`BOOL`|`COwnerDraw` 的成员，承载 `BOOL`|4237|

### [`CUpdateUIBase`](../../../samples/Windows/WTL/atlframe.h#L2051) · class_specifier

Windows 样例 / 窗口模板库 · `CUpdateUIBase`；代表操作：`CUpdateUIBase`、`~CUpdateUIBase`、`UIGetBlockAccelerators`、`UISetBlockAccelerators`、`UIAddMenuBar`、`UIAddToolBar`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_UIElements`](../../../samples/Windows/WTL/atlframe.h#L2114)|`ATL::CSimpleArray<_AtlUpdateUIElement>`|`CUpdateUIBase` 的成员，承载 `ATL::CSimpleArray<_AtlUpdateUIElement>`|4237|
|[`m_pUIMap`](../../../samples/Windows/WTL/atlframe.h#L2115)|`_AtlUpdateUIMap*`|`CUpdateUIBase` 的成员，承载 `_AtlUpdateUIMap*`|4237|
|[`m_pUIData`](../../../samples/Windows/WTL/atlframe.h#L2116)|`_AtlUpdateUIData*`|`CUpdateUIBase` 的成员，承载 `_AtlUpdateUIData*`|4237|
|[`m_wDirtyType`](../../../samples/Windows/WTL/atlframe.h#L2117)|`WORD`|`CUpdateUIBase` 的成员，承载 `WORD`|4237|
|[`m_bBlockAccelerators`](../../../samples/Windows/WTL/atlframe.h#L2119)|`bool`|`CUpdateUIBase` 的成员，承载 `bool`|4237|

### [`CUpdateUIBase._AtlUpdateUIElement`](../../../samples/Windows/WTL/atlframe.h#L2076) · struct_specifier

Windows 样例 / 窗口模板库 · `CUpdateUIBase._AtlUpdateUIElement`；代表操作：`operator ==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hWnd`](../../../samples/Windows/WTL/atlframe.h#L2078)|`HWND`|`CUpdateUIBase._AtlUpdateUIElement` 的成员，承载 `HWND`|4237|
|[`m_wType`](../../../samples/Windows/WTL/atlframe.h#L2079)|`WORD`|`CUpdateUIBase._AtlUpdateUIElement` 的成员，承载 `WORD`|4237|

### [`CUpdateUIBase._AtlUpdateUIMap`](../../../samples/Windows/WTL/atlframe.h#L2086) · struct_specifier

Windows 样例 / 窗口模板库 · `CUpdateUIBase._AtlUpdateUIMap`；代表操作：`operator ==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_nID`](../../../samples/Windows/WTL/atlframe.h#L2088)|`WORD`|`CUpdateUIBase._AtlUpdateUIMap` 的成员，承载 `WORD`|4237|
|[`m_wType`](../../../samples/Windows/WTL/atlframe.h#L2089)|`WORD`|`CUpdateUIBase._AtlUpdateUIMap` 的成员，承载 `WORD`|4237|

### [`CUpdateUIBase._AtlUpdateUIData`](../../../samples/Windows/WTL/atlframe.h#L2096) · struct_specifier

Windows 样例 / 窗口模板库 · `CUpdateUIBase._AtlUpdateUIData`；代表操作：`operator ==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_wState`](../../../samples/Windows/WTL/atlframe.h#L2098)|`WORD`|`CUpdateUIBase._AtlUpdateUIData` 的成员，承载 `WORD`|4237|

### [`CUpdateUIBase._AtlUpdateUIData.匿名@2099`](../../../samples/Windows/WTL/atlframe.h#L2099) · union_specifier

Windows 样例 / 窗口模板库 · `CUpdateUIBase._AtlUpdateUIData.匿名@2099`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_lpData`](../../../samples/Windows/WTL/atlframe.h#L2101)|`void*`|`CUpdateUIBase._AtlUpdateUIData.匿名@2099` 的成员，承载 `void*`|4237|
|[`m_lpstrText`](../../../samples/Windows/WTL/atlframe.h#L2102)|`LPTSTR`|`CUpdateUIBase._AtlUpdateUIData.匿名@2099` 的成员，承载 `LPTSTR`|4237|

### [`CUpdateUIBase._AtlUpdateUIData.匿名@2099.匿名@2103`](../../../samples/Windows/WTL/atlframe.h#L2103) · struct_specifier

Windows 样例 / 窗口模板库 · `CUpdateUIBase._AtlUpdateUIData.匿名@2099.匿名@2103`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_nIDFirst`](../../../samples/Windows/WTL/atlframe.h#L2105)|`WORD`|`CUpdateUIBase._AtlUpdateUIData.匿名@2099.匿名@2103` 的成员，承载 `WORD`|4237|
|[`m_nIDLast`](../../../samples/Windows/WTL/atlframe.h#L2106)|`WORD`|`CUpdateUIBase._AtlUpdateUIData.匿名@2099.匿名@2103` 的成员，承载 `WORD`|4237|

### [`CUpdateUI`](../../../samples/Windows/WTL/atlframe.h#L2786) · class_specifier

Windows 样例 / 窗口模板库 · `CUpdateUI`；基类 / 接口：`: public CUpdateUIBase`；代表操作：`CUpdateUI`。

### [`CDynamicUpdateUI`](../../../samples/Windows/WTL/atlframe.h#L2827) · class_specifier

Windows 样例 / 窗口模板库 · `CDynamicUpdateUI`；基类 / 接口：`: public CUpdateUIBase`；代表操作：`CDynamicUpdateUI`、`~CDynamicUpdateUI`、`UIAddUpdateElement`、`UIRemoveUpdateElement`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_arrUIMap`](../../../samples/Windows/WTL/atlframe.h#L2831)|`ATL::CSimpleArray<_AtlUpdateUIMap>`|`CDynamicUpdateUI` 的成员，承载 `ATL::CSimpleArray<_AtlUpdateUIMap>`|4237|
|[`m_arrUIData`](../../../samples/Windows/WTL/atlframe.h#L2832)|`ATL::CSimpleArray<_AtlUpdateUIData>`|`CDynamicUpdateUI` 的成员，承载 `ATL::CSimpleArray<_AtlUpdateUIData>`|4237|

### [`CAutoUpdateUI`](../../../samples/Windows/WTL/atlframe.h#L2964) · class_specifier

Windows 样例 / 窗口模板库 · `CAutoUpdateUI`；基类 / 接口：`: public CDynamicUpdateUI<T>`；代表操作：`UIGetText`、`UIAddElement`、`UIRemoveElement`、`UIAddMenu`、`UIAddToolBar`、`UIAddChildWindowContainer`。

### [`CAutoUpdateUI.CDialogResize`](../../../samples/Windows/WTL/atlframe.h#L3188) · class_specifier

Windows 样例 / 窗口模板库 · `CAutoUpdateUI.CDialogResize`；代表操作：`CDialogResize`、`DlgResize_Init`、`DlgResize_UpdateLayout`、`MESSAGE_HANDLER`、`END_MSG_MAP`、`OnSize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_arrData`](../../../samples/Windows/WTL/atlframe.h#L3237)|`ATL::CSimpleArray<_AtlDlgResizeData>`|`CAutoUpdateUI.CDialogResize` 的成员，承载 `ATL::CSimpleArray<_AtlDlgResizeData>`|4237|
|[`m_sizeDialog`](../../../samples/Windows/WTL/atlframe.h#L3238)|`SIZE`|`CAutoUpdateUI.CDialogResize` 的成员，承载 `SIZE`|4237|
|[`m_ptMinTrackSize`](../../../samples/Windows/WTL/atlframe.h#L3239)|`POINT`|`CAutoUpdateUI.CDialogResize` 的成员，承载 `POINT`|4237|
|[`m_bGripper`](../../../samples/Windows/WTL/atlframe.h#L3240)|`bool`|`CAutoUpdateUI.CDialogResize` 的成员，承载 `bool`|4237|

### [`CAutoUpdateUI.CDialogResize._AtlDlgResizeMap`](../../../samples/Windows/WTL/atlframe.h#L3208) · struct_specifier

Windows 样例 / 窗口模板库 · `CAutoUpdateUI.CDialogResize._AtlDlgResizeMap`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_nCtlID`](../../../samples/Windows/WTL/atlframe.h#L3210)|`int`|`CAutoUpdateUI.CDialogResize._AtlDlgResizeMap` 的成员，承载 `int`|4237|
|[`m_dwResizeFlags`](../../../samples/Windows/WTL/atlframe.h#L3211)|`DWORD`|`CAutoUpdateUI.CDialogResize._AtlDlgResizeMap` 的成员，承载 `DWORD`|4237|

### [`CAutoUpdateUI.CDialogResize._AtlDlgResizeData`](../../../samples/Windows/WTL/atlframe.h#L3214) · struct_specifier

Windows 样例 / 窗口模板库 · `CAutoUpdateUI.CDialogResize._AtlDlgResizeData`；代表操作：`GetGroupCount`、`SetGroupCount`、`operator ==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_nCtlID`](../../../samples/Windows/WTL/atlframe.h#L3216)|`int`|`CAutoUpdateUI.CDialogResize._AtlDlgResizeData` 的成员，承载 `int`|4237|
|[`m_dwResizeFlags`](../../../samples/Windows/WTL/atlframe.h#L3217)|`DWORD`|`CAutoUpdateUI.CDialogResize._AtlDlgResizeData` 的成员，承载 `DWORD`|4237|
|[`m_rect`](../../../samples/Windows/WTL/atlframe.h#L3218)|`RECT`|`CAutoUpdateUI.CDialogResize._AtlDlgResizeData` 的成员，承载 `RECT`|4237|

### [`CAutoUpdateUI.CDoubleBufferImpl`](../../../samples/Windows/WTL/atlframe.h#L3617) · class_specifier

Windows 样例 / 窗口模板库 · `CAutoUpdateUI.CDoubleBufferImpl`；代表操作：`DoPaint`、`MESSAGE_HANDLER`、`END_MSG_MAP`、`OnEraseBackground`、`OnPaint`。

## 4238 · [`samples/Windows/WTL/atlgdi.h`](../../../samples/Windows/WTL/atlgdi.h) †

Windows 样例 / 窗口模板库。上游：`4228`。下游：—。

### [`CPenT`](../../../samples/Windows/WTL/atlgdi.h#L121) · class_specifier

Windows 样例 / 窗口模板库 · `CPenT`；代表操作：`CPenT`、`~CPenT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hPen`](../../../samples/Windows/WTL/atlgdi.h#L125)|`HPEN`|`CPenT` 的成员，承载 `HPEN`|4238|

### [`CBrushT`](../../../samples/Windows/WTL/atlgdi.h#L230) · class_specifier

Windows 样例 / 窗口模板库 · `CBrushT`；代表操作：`CBrushT`、`~CBrushT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hBrush`](../../../samples/Windows/WTL/atlgdi.h#L234)|`HBRUSH`|`CBrushT` 的成员，承载 `HBRUSH`|4238|

### [`CLogFont`](../../../samples/Windows/WTL/atlgdi.h#L361) · class_specifier

Windows 样例 / 窗口模板库 · `CLogFont`；基类 / 接口：`: public LOGFONT`；代表操作：`CLogFont`、`CreateFontIndirect`、`SetBold`、`IsBold`、`MakeBolder`、`MakeLarger`。

### [`CFontT`](../../../samples/Windows/WTL/atlgdi.h#L542) · class_specifier

Windows 样例 / 窗口模板库 · `CFontT`；代表操作：`CFontT`、`~CFontT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hFont`](../../../samples/Windows/WTL/atlgdi.h#L546)|`HFONT`|`CFontT` 的成员，承载 `HFONT`|4238|

### [`CBitmapT`](../../../samples/Windows/WTL/atlgdi.h#L692) · class_specifier

Windows 样例 / 窗口模板库 · `CBitmapT`；代表操作：`CBitmapT`、`~CBitmapT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hBitmap`](../../../samples/Windows/WTL/atlgdi.h#L696)|`HBITMAP`|`CBitmapT` 的成员，承载 `HBITMAP`|4238|

### [`CPaletteT`](../../../samples/Windows/WTL/atlgdi.h#L889) · class_specifier

Windows 样例 / 窗口模板库 · `CPaletteT`；代表操作：`CPaletteT`、`~CPaletteT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hPalette`](../../../samples/Windows/WTL/atlgdi.h#L893)|`HPALETTE`|`CPaletteT` 的成员，承载 `HPALETTE`|4238|

### [`CRgnT`](../../../samples/Windows/WTL/atlgdi.h#L1007) · class_specifier

Windows 样例 / 窗口模板库 · `CRgnT`；代表操作：`CRgnT`、`~CRgnT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hRgn`](../../../samples/Windows/WTL/atlgdi.h#L1011)|`HRGN`|`CRgnT` 的成员，承载 `HRGN`|4238|

### [`CDCT`](../../../samples/Windows/WTL/atlgdi.h#L1211) · class_specifier

Windows 样例 / 窗口模板库 · `CDCT`；代表操作：`CDCT`、`~CDCT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hDC`](../../../samples/Windows/WTL/atlgdi.h#L1215)|`HDC`|`CDCT` 的成员，承载 `HDC`|4238|
|[`CALLBACK`](../../../samples/Windows/WTL/atlgdi.h#L2876)|`int`|`CDCT` 的成员，承载 `int`|4238|
|[`PASCAL`](../../../samples/Windows/WTL/atlgdi.h#L3046)|`CBrushHandle`|`CDCT` 的成员，承载 `CBrushHandle`|4238|

### [`CPaintDC`](../../../samples/Windows/WTL/atlgdi.h#L3364) · class_specifier

Windows 样例 / 窗口模板库 · `CPaintDC`；基类 / 接口：`: public CDC`；代表操作：`CPaintDC`、`~CPaintDC`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hWnd`](../../../samples/Windows/WTL/atlgdi.h#L3368)|`HWND`|`CPaintDC` 的成员，承载 `HWND`|4238|
|[`m_ps`](../../../samples/Windows/WTL/atlgdi.h#L3369)|`PAINTSTRUCT`|`CPaintDC` 的成员，承载 `PAINTSTRUCT`|4238|

### [`CClientDC`](../../../samples/Windows/WTL/atlgdi.h#L3388) · class_specifier

Windows 样例 / 窗口模板库 · `CClientDC`；基类 / 接口：`: public CDC`；代表操作：`CClientDC`、`~CClientDC`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hWnd`](../../../samples/Windows/WTL/atlgdi.h#L3392)|`HWND`|`CClientDC` 的成员，承载 `HWND`|4238|

### [`CWindowDC`](../../../samples/Windows/WTL/atlgdi.h#L3409) · class_specifier

Windows 样例 / 窗口模板库 · `CWindowDC`；基类 / 接口：`: public CDC`；代表操作：`CWindowDC`、`~CWindowDC`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hWnd`](../../../samples/Windows/WTL/atlgdi.h#L3413)|`HWND`|`CWindowDC` 的成员，承载 `HWND`|4238|

### [`CMemoryDC`](../../../samples/Windows/WTL/atlgdi.h#L3430) · class_specifier

Windows 样例 / 窗口模板库 · `CMemoryDC`；基类 / 接口：`: public CDC`；代表操作：`CMemoryDC`、`~CMemoryDC`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hDCOriginal`](../../../samples/Windows/WTL/atlgdi.h#L3434)|`HDC`|`CMemoryDC` 的成员，承载 `HDC`|4238|
|[`m_rcPaint`](../../../samples/Windows/WTL/atlgdi.h#L3435)|`RECT`|`CMemoryDC` 的成员，承载 `RECT`|4238|
|[`m_bmp`](../../../samples/Windows/WTL/atlgdi.h#L3436)|`CBitmap`|`CMemoryDC` 的成员，承载 `CBitmap`|4238|
|[`m_hBmpOld`](../../../samples/Windows/WTL/atlgdi.h#L3437)|`HBITMAP`|`CMemoryDC` 的成员，承载 `HBITMAP`|4238|

### [`CEnhMetaFileInfo`](../../../samples/Windows/WTL/atlgdi.h#L3464) · class_specifier

Windows 样例 / 窗口模板库 · `CEnhMetaFileInfo`；代表操作：`CEnhMetaFileInfo`、`~CEnhMetaFileInfo`、`GetEnhMetaFileBits()`、`GetEnhMetaFileDescription`、`GetEnhMetaFileHeader()`、`GetEnhMetaFilePixelFormat()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hEMF`](../../../samples/Windows/WTL/atlgdi.h#L3468)|`HENHMETAFILE`|`CEnhMetaFileInfo` 的成员，承载 `HENHMETAFILE`|4238|
|[`m_pBits`](../../../samples/Windows/WTL/atlgdi.h#L3469)|`BYTE*`|`CEnhMetaFileInfo` 的成员，承载 `BYTE*`|4238|
|[`m_pDesc`](../../../samples/Windows/WTL/atlgdi.h#L3470)|`TCHAR*`|`CEnhMetaFileInfo` 的成员，承载 `TCHAR*`|4238|
|[`m_header`](../../../samples/Windows/WTL/atlgdi.h#L3471)|`ENHMETAHEADER`|`CEnhMetaFileInfo` 的成员，承载 `ENHMETAHEADER`|4238|
|[`m_pfd`](../../../samples/Windows/WTL/atlgdi.h#L3472)|`PIXELFORMATDESCRIPTOR`|`CEnhMetaFileInfo` 的成员，承载 `PIXELFORMATDESCRIPTOR`|4238|

### [`CEnhMetaFileT`](../../../samples/Windows/WTL/atlgdi.h#L3530) · class_specifier

Windows 样例 / 窗口模板库 · `CEnhMetaFileT`；代表操作：`CEnhMetaFileT`、`~CEnhMetaFileT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hEMF`](../../../samples/Windows/WTL/atlgdi.h#L3534)|`HENHMETAFILE`|`CEnhMetaFileT` 的成员，承载 `HENHMETAFILE`|4238|

### [`CEnhMetaFileDC`](../../../samples/Windows/WTL/atlgdi.h#L3617) · class_specifier

Windows 样例 / 窗口模板库 · `CEnhMetaFileDC`；基类 / 接口：`: public CDC`；代表操作：`CEnhMetaFileDC`、`~CEnhMetaFileDC`、`Create`、`Close`。

### [`DIBINFO16`](../../../samples/Windows/WTL/atlgdi.h#L3674) · struct_specifier

Windows 样例 / 窗口模板库 · `DIBINFO16`；代表操作：`DIBINFO16`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bmiHeader`](../../../samples/Windows/WTL/atlgdi.h#L3676)|`BITMAPINFOHEADER`|`DIBINFO16` 的成员，承载 `BITMAPINFOHEADER`|4238|
|[`bmiColors`](../../../samples/Windows/WTL/atlgdi.h#L3677)|`RGBQUAD`|`DIBINFO16` 的成员，承载 `RGBQUAD`|4238|

## 4239 · [`samples/Windows/WTL/atlmisc.h`](../../../samples/Windows/WTL/atlmisc.h) †

Windows 样例 / 窗口模板库。上游：`4243`。下游：—。

### [`CSize`](../../../samples/Windows/WTL/atlmisc.h#L75) · class_specifier

Windows 样例 / 窗口模板库 · `CSize`；基类 / 接口：`: public SIZE`；代表操作：`CSize`、`operator ==`、`operator !=`、`operator +=`、`operator -=`、`SetSize`。

### [`CPoint`](../../../samples/Windows/WTL/atlmisc.h#L165) · class_specifier

Windows 样例 / 窗口模板库 · `CPoint`；基类 / 接口：`: public POINT`；代表操作：`CPoint`、`Offset`、`operator ==`、`operator !=`、`operator +=`、`operator -=`。

### [`CRect`](../../../samples/Windows/WTL/atlmisc.h#L292) · class_specifier

Windows 样例 / 窗口模板库 · `CRect`；基类 / 接口：`: public RECT`；代表操作：`CRect`、`Width`、`Height`、`Size`、`CenterPoint`、`()`。

### [`CStringData`](../../../samples/Windows/WTL/atlmisc.h#L739) · struct_specifier

Windows 样例 / 窗口模板库 · `CStringData`；代表操作：`data()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nRefs`](../../../samples/Windows/WTL/atlmisc.h#L741)|`long`|`CStringData` 的成员，承载 `long`|4239|
|[`nDataLength`](../../../samples/Windows/WTL/atlmisc.h#L742)|`int`|`CStringData` 的成员，承载 `int`|4239|
|[`nAllocLength`](../../../samples/Windows/WTL/atlmisc.h#L743)|`int`|`CStringData` 的成员，承载 `int`|4239|

### [`CRecentDocumentListBase`](../../../samples/Windows/WTL/atlmisc.h#L2810) · class_specifier

Windows 样例 / 窗口模板库 · `CRecentDocumentListBase`；代表操作：`CRecentDocumentListBase`、`GetMenuHandle`、`SetMenuHandle`、`GetMaxEntries`、`SetMaxEntries`、`GetMaxItemLength`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_arrDocs`](../../../samples/Windows/WTL/atlmisc.h#L2831)|`ATL::CSimpleArray<_DocEntry>`|`CRecentDocumentListBase` 的成员，承载 `ATL::CSimpleArray<_DocEntry>`|4239|
|[`m_nMaxEntries`](../../../samples/Windows/WTL/atlmisc.h#L2832)|`int`|`CRecentDocumentListBase` 的成员，承载 `int`|4239|
|[`m_hMenu`](../../../samples/Windows/WTL/atlmisc.h#L2833)|`HMENU`|`CRecentDocumentListBase` 的成员，承载 `HMENU`|4239|
|[`m_szNoEntries`](../../../samples/Windows/WTL/atlmisc.h#L2835)|`TCHAR`|`CRecentDocumentListBase` 的成员，承载 `TCHAR`|4239|
|[`m_cchMaxItemLen`](../../../samples/Windows/WTL/atlmisc.h#L2837)|`int`|`CRecentDocumentListBase` 的成员，承载 `int`|4239|

### [`CRecentDocumentListBase._DocEntry`](../../../samples/Windows/WTL/atlmisc.h#L2814) · struct_specifier

Windows 样例 / 窗口模板库 · `CRecentDocumentListBase._DocEntry`；代表操作：`operator ==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`szDocName`](../../../samples/Windows/WTL/atlmisc.h#L2816)|`TCHAR`|`CRecentDocumentListBase._DocEntry` 的成员，承载 `TCHAR`|4239|

### [`CRecentDocumentList`](../../../samples/Windows/WTL/atlmisc.h#L3171) · class_specifier

Windows 样例 / 窗口模板库 · `CRecentDocumentList`；基类 / 接口：`: public CRecentDocumentListBase<CRecentDocumentList>`；代表操作：—。

### [`CFindFile`](../../../samples/Windows/WTL/atlmisc.h#L3183) · class_specifier

Windows 样例 / 窗口模板库 · `CFindFile`；代表操作：`CFindFile`、`~CFindFile`、`GetFileSize`、`GetFileName`、`GetFilePath`、`GetFileTitle`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_fd`](../../../samples/Windows/WTL/atlmisc.h#L3187)|`WIN32_FIND_DATA`|`CFindFile` 的成员，承载 `WIN32_FIND_DATA`|4239|
|[`m_lpszRoot`](../../../samples/Windows/WTL/atlmisc.h#L3188)|`TCHAR`|`CFindFile` 的成员，承载 `TCHAR`|4239|
|[`m_chDirSeparator`](../../../samples/Windows/WTL/atlmisc.h#L3189)|`TCHAR`|`CFindFile` 的成员，承载 `TCHAR`|4239|
|[`m_hFind`](../../../samples/Windows/WTL/atlmisc.h#L3190)|`HANDLE`|`CFindFile` 的成员，承载 `HANDLE`|4239|
|[`m_bFound`](../../../samples/Windows/WTL/atlmisc.h#L3191)|`BOOL`|`CFindFile` 的成员，承载 `BOOL`|4239|

## 4240 · [`samples/Windows/WTL/atlprint.h`](../../../samples/Windows/WTL/atlprint.h) †

Windows 样例 / 窗口模板库。上游：—。下游：—。

### [`_printer_info`](../../../samples/Windows/WTL/atlprint.h#L53) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info`；代表操作：—。

### [`_printer_info<1>`](../../../samples/Windows/WTL/atlprint.h#L59) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<1>`；代表操作：—。

### [`_printer_info<2>`](../../../samples/Windows/WTL/atlprint.h#L60) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<2>`；代表操作：—。

### [`_printer_info<3>`](../../../samples/Windows/WTL/atlprint.h#L61) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<3>`；代表操作：—。

### [`_printer_info<4>`](../../../samples/Windows/WTL/atlprint.h#L62) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<4>`；代表操作：—。

### [`_printer_info<5>`](../../../samples/Windows/WTL/atlprint.h#L63) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<5>`；代表操作：—。

### [`_printer_info<6>`](../../../samples/Windows/WTL/atlprint.h#L64) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<6>`；代表操作：—。

### [`_printer_info<7>`](../../../samples/Windows/WTL/atlprint.h#L65) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<7>`；代表操作：—。

### [`_printer_info<8>`](../../../samples/Windows/WTL/atlprint.h#L68) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<8>`；代表操作：—。

### [`_printer_info<9>`](../../../samples/Windows/WTL/atlprint.h#L69) · class_specifier

Windows 样例 / 窗口模板库 · `_printer_info<9>`；代表操作：—。

### [`CPrinterInfo`](../../../samples/Windows/WTL/atlprint.h#L74) · class_specifier

Windows 样例 / 窗口模板库 · `CPrinterInfo`；代表操作：`CPrinterInfo`、`~CPrinterInfo`、`GetPrinterInfo`、`Cleanup`、`GetPrinterInfoHelper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_pi`](../../../samples/Windows/WTL/atlprint.h#L78)|`typename _printer_info<t_nInfo>::infotype*`|`CPrinterInfo` 的成员，承载 `typename _printer_info<t_nInfo>::infotype*`|4240|

### [`CPrinterT`](../../../samples/Windows/WTL/atlprint.h#L138) · class_specifier

Windows 样例 / 窗口模板库 · `CPrinterT`；代表操作：`CPrinterT`、`~CPrinterT`、`IsNull`、`OpenPrinter`、`OpenDefaultPrinter`、`ClosePrinter`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hPrinter`](../../../samples/Windows/WTL/atlprint.h#L142)|`HANDLE`|`CPrinterT` 的成员，承载 `HANDLE`|4240|

### [`CDevModeT`](../../../samples/Windows/WTL/atlprint.h#L323) · class_specifier

Windows 样例 / 窗口模板库 · `CDevModeT`；代表操作：`CDevModeT`、`~CDevModeT`、`Attach`、`Detach`、`IsNull`、`CopyFromPrinter`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hDevMode`](../../../samples/Windows/WTL/atlprint.h#L327)|`HANDLE`|`CDevModeT` 的成员，承载 `HANDLE`|4240|
|[`m_pDevMode`](../../../samples/Windows/WTL/atlprint.h#L328)|`DEVMODE*`|`CDevModeT` 的成员，承载 `DEVMODE*`|4240|

### [`CPrinterDC`](../../../samples/Windows/WTL/atlprint.h#L483) · class_specifier

Windows 样例 / 窗口模板库 · `CPrinterDC`；基类 / 接口：`: public CDC`；代表操作：`CPrinterDC`、`~CPrinterDC`。

### [`CPrintJob`](../../../samples/Windows/WTL/atlprint.h#L573) · class_specifier

Windows 样例 / 窗口模板库 · `CPrintJob`；代表操作：`CPrintJob`、`~CPrintJob`、`IsJobComplete`、`StartPrintJob`、`StartProc`、`StartHelper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_printer`](../../../samples/Windows/WTL/atlprint.h#L577)|`CPrinterHandle`|`CPrintJob` 的成员，承载 `CPrinterHandle`|4240|
|[`m_pInfo`](../../../samples/Windows/WTL/atlprint.h#L578)|`IPrintJobInfo*`|`CPrintJob` 的成员，承载 `IPrintJobInfo*`|4240|
|[`m_pDefDevMode`](../../../samples/Windows/WTL/atlprint.h#L579)|`DEVMODE*`|`CPrintJob` 的成员，承载 `DEVMODE*`|4240|
|[`m_docinfo`](../../../samples/Windows/WTL/atlprint.h#L580)|`DOCINFO`|`CPrintJob` 的成员，承载 `DOCINFO`|4240|
|[`m_nJobID`](../../../samples/Windows/WTL/atlprint.h#L581)|`int`|`CPrintJob` 的成员，承载 `int`|4240|
|[`m_bCancel`](../../../samples/Windows/WTL/atlprint.h#L582)|`bool`|`CPrintJob` 的成员，承载 `bool`|4240|
|[`m_bComplete`](../../../samples/Windows/WTL/atlprint.h#L583)|`bool`|`CPrintJob` 的成员，承载 `bool`|4240|
|[`m_nStartPage`](../../../samples/Windows/WTL/atlprint.h#L584)|`unsigned long`|`CPrintJob` 的成员，承载 `unsigned long`|4240|
|[`m_nEndPage`](../../../samples/Windows/WTL/atlprint.h#L585)|`unsigned long`|`CPrintJob` 的成员，承载 `unsigned long`|4240|
|[`WINAPI`](../../../samples/Windows/WTL/atlprint.h#L646)|`DWORD`|`CPrintJob` 的成员，承载 `DWORD`|4240|

### [`CPrintPreview`](../../../samples/Windows/WTL/atlprint.h#L707) · class_specifier

Windows 样例 / 窗口模板库 · `CPrintPreview`；代表操作：`CPrintPreview`、`SetPrintPreviewInfo`、`SetEnhMetaFile`、`SetPage`、`GetPageRect`、`DoPaint`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_pInfo`](../../../samples/Windows/WTL/atlprint.h#L711)|`IPrintJobInfo*`|`CPrintPreview` 的成员，承载 `IPrintJobInfo*`|4240|
|[`m_printer`](../../../samples/Windows/WTL/atlprint.h#L712)|`CPrinterHandle`|`CPrintPreview` 的成员，承载 `CPrinterHandle`|4240|
|[`m_meta`](../../../samples/Windows/WTL/atlprint.h#L713)|`CEnhMetaFile`|`CPrintPreview` 的成员，承载 `CEnhMetaFile`|4240|
|[`m_pDefDevMode`](../../../samples/Windows/WTL/atlprint.h#L714)|`DEVMODE*`|`CPrintPreview` 的成员，承载 `DEVMODE*`|4240|
|[`m_pCurDevMode`](../../../samples/Windows/WTL/atlprint.h#L715)|`DEVMODE*`|`CPrintPreview` 的成员，承载 `DEVMODE*`|4240|
|[`m_sizeCurPhysOffset`](../../../samples/Windows/WTL/atlprint.h#L716)|`SIZE`|`CPrintPreview` 的成员，承载 `SIZE`|4240|
|[`m_nCurPage`](../../../samples/Windows/WTL/atlprint.h#L817)|`int`|`CPrintPreview` 的成员，承载 `int`|4240|

### [`CPrintPreviewWindow`](../../../samples/Windows/WTL/atlprint.h#L927) · class_specifier

Windows 样例 / 窗口模板库 · `CPrintPreviewWindow`；基类 / 接口：`: public CPrintPreviewWindowImpl<CPrintPreviewWindow>`；代表操作：—。

### [`CZoomPrintPreviewWindow`](../../../samples/Windows/WTL/atlprint.h#L1099) · class_specifier

Windows 样例 / 窗口模板库 · `CZoomPrintPreviewWindow`；基类 / 接口：`: public CZoomPrintPreviewWindowImpl<CZoomPrintPreviewWindow>`；代表操作：—。

## 4243 · [`samples/Windows/WTL/atlribbon.h`](../../../samples/Windows/WTL/atlribbon.h) †

Windows 样例 / 窗口模板库。上游：—。下游：`Richedit.h`、`UIRibbon.h`、`UIRibbonPropertyHelpers.h`、`dwmapi.h`、`4230`、`4231`、`4237`、`4239`、`shlwapi.h`、`string`。

### [`CRibbonUpdateUI`](../../../samples/Windows/WTL/atlribbon.h#L130) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonUpdateUI`；基类 / 接口：`: public CAutoUpdateUI<T>`；代表操作：`IsRibbonElement`、`IsRibbonID`、`UIAddRibbonElement`、`UIRemoveRibbonElement`、`UIPersistElement`、`UISetText`。

### [`Text`](../../../samples/Windows/WTL/atlribbon.h#L249) · class_specifier

Windows 样例 / 窗口模板库 · `Text`；基类 / 接口：`: public std::wstring`；代表操作：`Text`、`IsEmpty`、`()`。

### [`CharFormat`](../../../samples/Windows/WTL/atlribbon.h#L372) · struct_specifier

Windows 样例 / 窗口模板库 · `CharFormat`；基类 / 接口：`: CHARFORMAT2`；代表操作：`CharFormat`、`Reset`、`operator <<`、`operator >>`、`Getk_Family`、`Getk_FontProperties_Size`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`propvar`](../../../samples/Windows/WTL/atlribbon.h#L458)|`PROPVARIANT`|`CharFormat` 的成员，承载 `PROPVARIANT`|4243|
|[`uValue`](../../../samples/Windows/WTL/atlribbon.h#L459)|`UINT`|`CharFormat` 的成员，承载 `UINT`|4243|

### [`ICtrl`](../../../samples/Windows/WTL/atlribbon.h#L662) · struct_specifier

Windows 样例 / 窗口模板库 · `ICtrl`；代表操作：`DoExecute`、`DoUpdateProperty`。

### [`CommandCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L766) · class_specifier

Windows 样例 / 窗口模板库 · `CommandCtrlImpl`；基类 / 接口：`: public CtrlImpl<T, t_ID>`；代表操作：`SetImage`、`OnGetImage`、`DoUpdateProperty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hbm`](../../../samples/Windows/WTL/atlribbon.h#L769)|`CBitmap`|`CommandCtrlImpl` 的成员，承载 `CBitmap`|4243|

### [`ItemProperty`](../../../samples/Windows/WTL/atlribbon.h#L814) · class_specifier

Windows 样例 / 窗口模板库 · `ItemProperty`；基类 / 接口：`: public IUISimplePropertySet`；代表操作：`ItemProperty`、`GetValue`、`AddRef`、`Release`、`QueryInterface`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_Index`](../../../samples/Windows/WTL/atlribbon.h#L820)|`UINT`|`ItemProperty` 的成员，承载 `UINT`|4243|
|[`m_pCollection`](../../../samples/Windows/WTL/atlribbon.h#L821)|`TCollection*`|`ItemProperty` 的成员，承载 `TCollection*`|4243|

### [`CollectionImplBase`](../../../samples/Windows/WTL/atlribbon.h#L858) · class_specifier

Windows 样例 / 窗口模板库 · `CollectionImplBase`；代表操作：`CollectionImplBase`、`~CollectionImplBase`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_apItems`](../../../samples/Windows/WTL/atlribbon.h#L876)|`ItemProperty<TCollection>*`|`CollectionImplBase` 的成员，承载 `ItemProperty<TCollection>*`|4243|

### [`CollectionImpl`](../../../samples/Windows/WTL/atlribbon.h#L882) · class_specifier

Windows 样例 / 窗口模板库 · `CollectionImpl`；基类 / 接口：`: public CollectionImplBase<CollectionImpl<TCtrl, t_items, t_categories>, t_items + t_categories>`；代表操作：`CollectionImpl`、`SetItemCategory`、`SetCategoryText`、`Resize`、`OnGetItem`、`DoGetItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_auItemCat`](../../../samples/Windows/WTL/atlribbon.h#L893)|`UINT32`|`CollectionImpl` 的成员，承载 `UINT32`|4243|
|[`m_asCatName`](../../../samples/Windows/WTL/atlribbon.h#L894)|`Text`|`CollectionImpl` 的成员，承载 `Text`|4243|
|[`m_size`](../../../samples/Windows/WTL/atlribbon.h#L895)|`size_t`|`CollectionImpl` 的成员，承载 `size_t`|4243|

### [`TextCollectionImpl`](../../../samples/Windows/WTL/atlribbon.h#L1034) · class_specifier

Windows 样例 / 窗口模板库 · `TextCollectionImpl`；基类 / 接口：`: public CollectionImpl<TCtrl, t_items, t_categories>`；代表操作：`TextCollectionImpl`、`SetItemText`、`GetSelected`、`Select`、`DoGetItem`、`DoUpdateProperty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_asText`](../../../samples/Windows/WTL/atlribbon.h#L1043)|`Text`|`TextCollectionImpl` 的成员，承载 `Text`|4243|
|[`m_uSelected`](../../../samples/Windows/WTL/atlribbon.h#L1044)|`UINT`|`TextCollectionImpl` 的成员，承载 `UINT`|4243|

### [`ItemCollectionImpl`](../../../samples/Windows/WTL/atlribbon.h#L1118) · class_specifier

Windows 样例 / 窗口模板库 · `ItemCollectionImpl`；基类 / 接口：`: public TextCollectionImpl<TCtrl, t_items, t_categories>`；代表操作：`ItemCollectionImpl`、`SetItemImage`、`DoGetItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_aBitmap`](../../../samples/Windows/WTL/atlribbon.h#L1129)|`CBitmap`|`ItemCollectionImpl` 的成员，承载 `CBitmap`|4243|

### [`ComboCollectionImpl`](../../../samples/Windows/WTL/atlribbon.h#L1167) · class_specifier

Windows 样例 / 窗口模板库 · `ComboCollectionImpl`；基类 / 接口：`: public ItemCollectionImpl<TCtrl, t_items, t_categories>`；代表操作：`SetComboText`、`GetComboText`。

### [`CommandCollectionImpl`](../../../samples/Windows/WTL/atlribbon.h#L1200) · class_specifier

Windows 样例 / 窗口模板库 · `CommandCollectionImpl`；基类 / 接口：`: public CollectionImpl<TCtrl, t_items, t_categories>`；代表操作：`CommandCollectionImpl`、`SetItemCommand`、`SetItemCommandType`、`DoGetItem`、`Select`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_auCmd`](../../../samples/Windows/WTL/atlribbon.h#L1212)|`UINT32`|`CommandCollectionImpl` 的成员，承载 `UINT32`|4243|
|[`m_aCmdType`](../../../samples/Windows/WTL/atlribbon.h#L1213)|`BYTE`|`CommandCollectionImpl` 的成员，承载 `BYTE`|4243|

### [`SimpleCollectionImpl`](../../../samples/Windows/WTL/atlribbon.h#L1279) · class_specifier

Windows 样例 / 窗口模板库 · `SimpleCollectionImpl`；基类 / 接口：`: public CollectionImplBase<SimpleCollectionImpl<TCtrl, t_size>, t_size>`；代表操作：`OnGetItem`。

### [`CollectionCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L1328) · class_specifier

Windows 样例 / 窗口模板库 · `CollectionCtrlImpl`；基类 / 接口：`: public CommandCtrlImpl<T, t_ID>, public TCollection`；代表操作：`DoUpdateProperty`、`DoExecute`。

### [`ToolbarGalleryCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L1382) · class_specifier

Windows 样例 / 窗口模板库 · `ToolbarGalleryCtrlImpl`；基类 / 接口：`: public CollectionCtrlImpl<T, t_ID, CommandCollectionImpl<ToolbarGalleryCtrlImpl<T, t_ID, t_idTB, t_size>, t_size>>`；代表操作：`ToolbarGalleryCtrlImpl`、`DoGetItem`。

### [`SimpleCollectionCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L1438) · class_specifier

Windows 样例 / 窗口模板库 · `SimpleCollectionCtrlImpl`；基类 / 接口：`: public CommandCtrlImpl<T, t_ID>, public SimpleCollectionImpl<SimpleCollectionCtrlImpl<T, t_ID, t_size, t_CommandType>, t_size, t_CommandType>`；代表操作：`SimpleCollectionCtrlImpl`、`Select`、`DoUpdateProperty`、`DoExecute`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_uSelected`](../../../samples/Windows/WTL/atlribbon.h#L1449)|`UINT`|`SimpleCollectionCtrlImpl` 的成员，承载 `UINT`|4243|

### [`RecentItemsCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L1522) · class_specifier

Windows 样例 / 窗口模板库 · `RecentItemsCtrlImpl`；基类 / 接口：`: public CtrlImpl<T, t_ID>, public CollectionImplBase<RecentItemsCtrlImpl<T, t_ID, TDocList>, TDocList::m_nMaxEntries_Max>, public TDocList`；代表操作：`OnGetItem`、`DoUpdateProperty`、`DoExecute`。

### [`FontCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L1612) · class_specifier

Windows 样例 / 窗口模板库 · `FontCtrlImpl`；基类 / 接口：`: public CtrlImpl<T, t_ID>`；代表操作：`DoExecute`、`DoUpdateProperty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_cf`](../../../samples/Windows/WTL/atlribbon.h#L1616)|`CharFormat`|`FontCtrlImpl` 的成员，承载 `CharFormat`|4243|

### [`ColorCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L1676) · class_specifier

Windows 样例 / 窗口模板库 · `ColorCtrlImpl`；基类 / 接口：`: public CommandCtrlImpl<T, t_ID>`；代表操作：`ColorCtrlImpl`、`SetColor`、`SetColorType`、`SetColorLabel`、`SetColorArray`、`SetColorTooltips`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_color`](../../../samples/Windows/WTL/atlribbon.h#L1682)|`COLORREF`|`ColorCtrlImpl` 的成员，承载 `COLORREF`|4243|
|[`m_colorType`](../../../samples/Windows/WTL/atlribbon.h#L1683)|`UINT32`|`ColorCtrlImpl` 的成员，承载 `UINT32`|4243|
|[`m_sLabels`](../../../samples/Windows/WTL/atlribbon.h#L1684)|`Text`|`ColorCtrlImpl` 的成员，承载 `Text`|4243|
|[`m_aColors`](../../../samples/Windows/WTL/atlribbon.h#L1685)|`ATL::CSimpleArray<COLORREF>`|`ColorCtrlImpl` 的成员，承载 `ATL::CSimpleArray<COLORREF>`|4243|
|[`m_aTooltips`](../../../samples/Windows/WTL/atlribbon.h#L1686)|`ATL::CSimpleArray<LPCWSTR>`|`ColorCtrlImpl` 的成员，承载 `ATL::CSimpleArray<LPCWSTR>`|4243|

### [`SpinnerCtrlImpl`](../../../samples/Windows/WTL/atlribbon.h#L1854) · class_specifier

Windows 样例 / 窗口模板库 · `SpinnerCtrlImpl`；基类 / 接口：`: public CtrlImpl<T, t_ID>`；代表操作：`SpinnerCtrlImpl`、`SetDecimalPlaces`、`SetMin`、`SetMax`、`SetVal`、`SetIncrement`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_Values`](../../../samples/Windows/WTL/atlribbon.h#L1864)|`V`|`SpinnerCtrlImpl` 的成员，承载 `V`|4243|
|[`m_FormatString`](../../../samples/Windows/WTL/atlribbon.h#L1867)|`Text`|`SpinnerCtrlImpl` 的成员，承载 `Text`|4243|
|[`m_RepresentativeString`](../../../samples/Windows/WTL/atlribbon.h#L1868)|`Text`|`SpinnerCtrlImpl` 的成员，承载 `Text`|4243|

### [`CRibbonImpl`](../../../samples/Windows/WTL/atlribbon.h#L2066) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl`；基类 / 接口：`: public CRibbonUpdateUI<T>, public ICtrl, public IUIApplication, public IUICommandHandler`；代表操作：`CRibbonImpl`、`~CRibbonImpl`、`IsRibbonUI`、`GetIUIFrameworkPtr()`、`GetRibbonViewPtr(UINT32 uID)`、`GetRibbonPtr()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_pIUIFramework`](../../../samples/Windows/WTL/atlribbon.h#L2108)|`ATL::CComPtr<IUIFramework>`|`CRibbonImpl` 的成员，承载 `ATL::CComPtr<IUIFramework>`|4243|
|[`m_hgRibbonSettings`](../../../samples/Windows/WTL/atlribbon.h#L2109)|`HGLOBAL`|`CRibbonImpl` 的成员，承载 `HGLOBAL`|4243|
|[`m_bRibbonUI`](../../../samples/Windows/WTL/atlribbon.h#L2110)|`bool`|`CRibbonImpl` 的成员，承载 `bool`|4243|
|[`m_cRef`](../../../samples/Windows/WTL/atlribbon.h#L2826)|`LONG`|`CRibbonImpl` 的成员，承载 `LONG`|4243|
|[`STDMETHODCALLTYPE`](../../../samples/Windows/WTL/atlribbon.h#L2840)|`ULONG`|`CRibbonImpl` 的成员，承载 `ULONG`|4243|
|[`STDMETHODCALLTYPE`](../../../samples/Windows/WTL/atlribbon.h#L2844)|`ULONG`|`CRibbonImpl` 的成员，承载 `ULONG`|4243|
|[`pWndRibbon`](../../../samples/Windows/WTL/atlribbon.h#L3009)|`T*`|`CRibbonImpl` 的成员，承载 `T*`|4243|

### [`CRibbonImpl.CRibbonComboCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2912) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonComboCtrl`；基类 / 接口：`: public CollectionCtrlImpl<T, t_ID, ComboCollectionImpl<CRibbonComboCtrl<t_ID, t_items, t_categories>, t_items, t_categories>>`；代表操作：`CRibbonComboCtrl`。

### [`CRibbonImpl.CRibbonItemGalleryCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2921) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonItemGalleryCtrl`；基类 / 接口：`: public CollectionCtrlImpl<T, t_ID, ItemCollectionImpl<CRibbonItemGalleryCtrl<t_ID, t_items, t_categories>, t_items, t_categories>>`；代表操作：`CRibbonItemGalleryCtrl`。

### [`CRibbonImpl.CRibbonCommandGalleryCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2930) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonCommandGalleryCtrl`；基类 / 接口：`: public CollectionCtrlImpl<T, t_ID, CommandCollectionImpl<CRibbonCommandGalleryCtrl<t_ID, t_items, t_categories>, t_items, t_categories>>`；代表操作：`CRibbonCommandGalleryCtrl`。

### [`CRibbonImpl.CRibbonToolbarGalleryCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2939) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonToolbarGalleryCtrl`；基类 / 接口：`: public ToolbarGalleryCtrlImpl<T, t_ID, t_idTB, t_size>`；代表操作：—。

### [`CRibbonImpl.CRibbonSimpleComboCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2944) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonSimpleComboCtrl`；基类 / 接口：`: public SimpleCollectionCtrlImpl<T, t_ID, t_size>`；代表操作：—。

### [`CRibbonImpl.CRibbonSimpleGalleryCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2949) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonSimpleGalleryCtrl`；基类 / 接口：`: public SimpleCollectionCtrlImpl<T, t_ID, t_size, t_CommandType>`；代表操作：—。

### [`CRibbonImpl.CRibbonRecentItemsCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2954) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonRecentItemsCtrl`；基类 / 接口：`: public RecentItemsCtrlImpl<T, t_ID, TDocList>`；代表操作：`CRibbonRecentItemsCtrl`。

### [`CRibbonImpl.CRibbonColorCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2963) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonColorCtrl`；基类 / 接口：`: public ColorCtrlImpl<T, t_ID>`；代表操作：`CRibbonColorCtrl`。

### [`CRibbonImpl.CRibbonFontCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2972) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonFontCtrl`；基类 / 接口：`: public FontCtrlImpl<T, t_ID>`；代表操作：`CRibbonFontCtrl`。

### [`CRibbonImpl.CRibbonSpinnerCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2981) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonSpinnerCtrl`；基类 / 接口：`: public SpinnerCtrlImpl<T, t_ID, LONG>`；代表操作：`CRibbonSpinnerCtrl`。

### [`CRibbonImpl.CRibbonFloatSpinnerCtrl`](../../../samples/Windows/WTL/atlribbon.h#L2990) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonFloatSpinnerCtrl`；基类 / 接口：`: public SpinnerCtrlImpl<T, t_ID, DOUBLE>`；代表操作：`CRibbonFloatSpinnerCtrl`。

### [`CRibbonImpl.CRibbonCommandCtrl`](../../../samples/Windows/WTL/atlribbon.h#L3001) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonImpl.CRibbonCommandCtrl`；基类 / 接口：`: public CommandCtrlImpl<T, t_ID>`；代表操作：`CRibbonCommandCtrl`。

### [`_ribbonCtrl`](../../../samples/Windows/WTL/atlribbon.h#L3017) · struct_specifier

Windows 样例 / 窗口模板库 · `_ribbonCtrl`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uID`](../../../samples/Windows/WTL/atlribbon.h#L3019)|`UINT`|`_ribbonCtrl` 的成员，承载 `UINT`|4243|

### [`CRibbonPersist`](../../../samples/Windows/WTL/atlribbon.h#L3350) · class_specifier

Windows 样例 / 窗口模板库 · `CRibbonPersist`；代表操作：`CRibbonPersist`、`Save`、`Restore`、`Delete`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_Key`](../../../samples/Windows/WTL/atlribbon.h#L3360)|`CRegKeyEx`|`CRibbonPersist` 的成员，承载 `CRegKeyEx`|4243|

## 4244 · [`samples/Windows/WTL/atlscrl.h`](../../../samples/Windows/WTL/atlscrl.h) †

Windows 样例 / 窗口模板库。上游：—。下游：`zmouse.h`。

### [`CScrollImpl`](../../../samples/Windows/WTL/atlscrl.h#L66) · class_specifier

Windows 样例 / 窗口模板库 · `CScrollImpl`；代表操作：`CScrollImpl`、`GetScrollExtendedStyle`、`SetScrollExtendedStyle`、`SetScrollOffset`、`GetScrollOffset`、`SetScrollSize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_ptOffset`](../../../samples/Windows/WTL/atlscrl.h#L71)|`POINT`|`CScrollImpl` 的成员，承载 `POINT`|4244|
|[`m_sizeAll`](../../../samples/Windows/WTL/atlscrl.h#L72)|`SIZE`|`CScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_sizeLine`](../../../samples/Windows/WTL/atlscrl.h#L73)|`SIZE`|`CScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_sizePage`](../../../samples/Windows/WTL/atlscrl.h#L74)|`SIZE`|`CScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_sizeClient`](../../../samples/Windows/WTL/atlscrl.h#L75)|`SIZE`|`CScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_zDelta`](../../../samples/Windows/WTL/atlscrl.h#L76)|`int`|`CScrollImpl` 的成员，承载 `int`|4244|
|[`m_nWheelLines`](../../../samples/Windows/WTL/atlscrl.h#L77)|`int`|`CScrollImpl` 的成员，承载 `int`|4244|
|[`m_uMsgMouseWheel`](../../../samples/Windows/WTL/atlscrl.h#L80)|`UINT`|`CScrollImpl` 的成员，承载 `UINT`|4244|
|[`m_zHDelta`](../../../samples/Windows/WTL/atlscrl.h#L82)|`int`|`CScrollImpl` 的成员，承载 `int`|4244|
|[`m_nHWheelChars`](../../../samples/Windows/WTL/atlscrl.h#L83)|`int`|`CScrollImpl` 的成员，承载 `int`|4244|
|[`m_uScrollFlags`](../../../samples/Windows/WTL/atlscrl.h#L84)|`UINT`|`CScrollImpl` 的成员，承载 `UINT`|4244|
|[`m_dwExtendedStyle`](../../../samples/Windows/WTL/atlscrl.h#L85)|`DWORD`|`CScrollImpl` 的成员，承载 `DWORD`|4244|

### [`CMapScrollImpl`](../../../samples/Windows/WTL/atlscrl.h#L937) · class_specifier

Windows 样例 / 窗口模板库 · `CMapScrollImpl`；基类 / 接口：`: public CScrollImpl< T >`；代表操作：`CMapScrollImpl`、`SetScrollMapMode`、`GetScrollMapMode`、`SetScrollOffset`、`GetScrollOffset`、`SetScrollSize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_nMapMode`](../../../samples/Windows/WTL/atlscrl.h#L940)|`int`|`CMapScrollImpl` 的成员，承载 `int`|4244|
|[`m_rectLogAll`](../../../samples/Windows/WTL/atlscrl.h#L941)|`RECT`|`CMapScrollImpl` 的成员，承载 `RECT`|4244|
|[`m_sizeLogLine`](../../../samples/Windows/WTL/atlscrl.h#L942)|`SIZE`|`CMapScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_sizeLogPage`](../../../samples/Windows/WTL/atlscrl.h#L943)|`SIZE`|`CMapScrollImpl` 的成员，承载 `SIZE`|4244|

### [`CFSBWindowT`](../../../samples/Windows/WTL/atlscrl.h#L1215) · class_specifier

Windows 样例 / 窗口模板库 · `CFSBWindowT`；基类 / 接口：`: public TBase, public CFlatScrollBarImpl<CFSBWindowT< TBase > >`；代表操作：`CFSBWindowT`、`SetScrollPos`、`GetScrollInfo`、`SetScrollInfo`。

### [`CZoomScrollImpl`](../../../samples/Windows/WTL/atlscrl.h#L1271) · class_specifier

Windows 样例 / 窗口模板库 · `CZoomScrollImpl`；基类 / 接口：`: public CScrollImpl< T >`；代表操作：`CZoomScrollImpl`、`SetScrollSize`、`GetScrollSize`、`SetScrollLine`、`GetScrollLine`、`SetScrollPage`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_sizeLogAll`](../../../samples/Windows/WTL/atlscrl.h#L1277)|`SIZE`|`CZoomScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_sizeLogLine`](../../../samples/Windows/WTL/atlscrl.h#L1278)|`SIZE`|`CZoomScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_sizeLogPage`](../../../samples/Windows/WTL/atlscrl.h#L1279)|`SIZE`|`CZoomScrollImpl` 的成员，承载 `SIZE`|4244|
|[`m_fZoomScale`](../../../samples/Windows/WTL/atlscrl.h#L1280)|`float`|`CZoomScrollImpl` 的成员，承载 `float`|4244|
|[`m_fZoomScaleMin`](../../../samples/Windows/WTL/atlscrl.h#L1281)|`float`|`CZoomScrollImpl` 的成员，承载 `float`|4244|
|[`m_fZoomDelta`](../../../samples/Windows/WTL/atlscrl.h#L1282)|`float`|`CZoomScrollImpl` 的成员，承载 `float`|4244|
|[`m_nZoomMode`](../../../samples/Windows/WTL/atlscrl.h#L1283)|`int`|`CZoomScrollImpl` 的成员，承载 `int`|4244|
|[`m_rcTrack`](../../../samples/Windows/WTL/atlscrl.h#L1284)|`RECT`|`CZoomScrollImpl` 的成员，承载 `RECT`|4244|
|[`m_bTracking`](../../../samples/Windows/WTL/atlscrl.h#L1285)|`bool`|`CZoomScrollImpl` 的成员，承载 `bool`|4244|

### [`CScrollContainer`](../../../samples/Windows/WTL/atlscrl.h#L1999) · class_specifier

Windows 样例 / 窗口模板库 · `CScrollContainer`；基类 / 接口：`: public CScrollContainerImpl<CScrollContainer>`；代表操作：—。

## 4245 · [`samples/Windows/WTL/atlsplit.h`](../../../samples/Windows/WTL/atlsplit.h) †

Windows 样例 / 窗口模板库。上游：—。下游：—。

### [`CSplitterImpl`](../../../samples/Windows/WTL/atlsplit.h#L60) · class_specifier

Windows 样例 / 窗口模板库 · `CSplitterImpl`；代表操作：`CSplitterImpl`、`SetSplitterRect`、`GetSplitterRect`、`SetSplitterPos`、`SetSplitterPosPct`、`GetSplitterPos`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hWndPane`](../../../samples/Windows/WTL/atlsplit.h#L65)|`HWND`|`CSplitterImpl` 的成员，承载 `HWND`|4245|
|[`m_rcSplitter`](../../../samples/Windows/WTL/atlsplit.h#L66)|`RECT`|`CSplitterImpl` 的成员，承载 `RECT`|4245|
|[`m_xySplitterPos`](../../../samples/Windows/WTL/atlsplit.h#L67)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|
|[`m_nDefActivePane`](../../../samples/Windows/WTL/atlsplit.h#L68)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|
|[`m_cxySplitBar`](../../../samples/Windows/WTL/atlsplit.h#L69)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|
|[`m_hCursor`](../../../samples/Windows/WTL/atlsplit.h#L70)|`HCURSOR`|`CSplitterImpl` 的成员，承载 `HCURSOR`|4245|
|[`m_cxyMin`](../../../samples/Windows/WTL/atlsplit.h#L71)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|
|[`m_cxyBarEdge`](../../../samples/Windows/WTL/atlsplit.h#L72)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|
|[`m_bFullDrag`](../../../samples/Windows/WTL/atlsplit.h#L73)|`bool`|`CSplitterImpl` 的成员，承载 `bool`|4245|
|[`m_cxyDragOffset`](../../../samples/Windows/WTL/atlsplit.h#L74)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|
|[`m_nProportionalPos`](../../../samples/Windows/WTL/atlsplit.h#L75)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|
|[`m_bUpdateProportionalPos`](../../../samples/Windows/WTL/atlsplit.h#L76)|`bool`|`CSplitterImpl` 的成员，承载 `bool`|4245|
|[`m_dwExtendedStyle`](../../../samples/Windows/WTL/atlsplit.h#L77)|`DWORD`|`CSplitterImpl` 的成员，承载 `DWORD`|4245|
|[`m_nSinglePane`](../../../samples/Windows/WTL/atlsplit.h#L78)|`int`|`CSplitterImpl` 的成员，承载 `int`|4245|

### [`CSplitterWindowT`](../../../samples/Windows/WTL/atlsplit.h#L906) · class_specifier

Windows 样例 / 窗口模板库 · `CSplitterWindowT`；基类 / 接口：`: public CSplitterWindowImpl<CSplitterWindowT<t_bVertical>, t_bVertical>`；代表操作：—。

## 4246 · [`samples/Windows/WTL/atltheme.h`](../../../samples/Windows/WTL/atltheme.h) †

Windows 样例 / 窗口模板库。上游：—。下游：`tmschema.h`、`uxtheme.h`、`vssym32.h`。

### [`CTheme`](../../../samples/Windows/WTL/atltheme.h#L101) · class_specifier

Windows 样例 / 窗口模板库 · `CTheme`；代表操作：`CTheme`、`IsThemeNull`、`() const`、`Attach`、`Detach`、`IsThemingSupported`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hTheme`](../../../samples/Windows/WTL/atltheme.h#L105)|`HTHEME`|`CTheme` 的成员，承载 `HTHEME`|4246|
|[`m_nIsThemingSupported`](../../../samples/Windows/WTL/atltheme.h#L106)|`int`|`CTheme` 的成员，承载 `int`|4246|

### [`CThemeImpl`](../../../samples/Windows/WTL/atltheme.h#L550) · class_specifier

Windows 样例 / 窗口模板库 · `CThemeImpl`；基类 / 接口：`: public TBase`；代表操作：`CThemeImpl`、`~CThemeImpl`、`SetThemeClassList`、`GetThemeClassList`、`SetThemeExtendedStyle`、`GetThemeExtendedStyle`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_lpstrThemeClassList`](../../../samples/Windows/WTL/atltheme.h#L554)|`LPWSTR`|`CThemeImpl` 的成员，承载 `LPWSTR`|4246|
|[`m_dwExtendedStyle`](../../../samples/Windows/WTL/atltheme.h#L555)|`DWORD`|`CThemeImpl` 的成员，承载 `DWORD`|4246|

### [`CBufferedPaintBase`](../../../samples/Windows/WTL/atltheme.h#L798) · class_specifier

Windows 样例 / 窗口模板库 · `CBufferedPaintBase`；代表操作：`CBufferedPaintBase`、`~CBufferedPaintBase`、`IsBufferedPaintSupported`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_nIsBufferedPaintSupported`](../../../samples/Windows/WTL/atltheme.h#L801)|`int`|`CBufferedPaintBase` 的成员，承载 `int`|4246|

### [`CBufferedPaint`](../../../samples/Windows/WTL/atltheme.h#L844) · class_specifier

Windows 样例 / 窗口模板库 · `CBufferedPaint`；代表操作：`CBufferedPaint`、`~CBufferedPaint`、`IsNull`、`Begin`、`End`、`GetTargetRect`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hPaintBuffer`](../../../samples/Windows/WTL/atltheme.h#L847)|`HPAINTBUFFER`|`CBufferedPaint` 的成员，承载 `HPAINTBUFFER`|4246|

### [`CBufferedAnimation`](../../../samples/Windows/WTL/atltheme.h#L1014) · class_specifier

Windows 样例 / 窗口模板库 · `CBufferedAnimation`；代表操作：`CBufferedAnimation`、`~CBufferedAnimation`、`IsNull`、`Begin`、`End`、`IsRendering`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hAnimationBuffer`](../../../samples/Windows/WTL/atltheme.h#L1017)|`HANIMATIONBUFFER`|`CBufferedAnimation` 的成员，承载 `HANIMATIONBUFFER`|4246|

## 4247 · [`samples/Windows/WTL/atluser.h`](../../../samples/Windows/WTL/atluser.h) †

Windows 样例 / 窗口模板库。上游：`4228`。下游：—。

### [`CMenuItemInfo`](../../../samples/Windows/WTL/atluser.h#L129) · class_specifier

Windows 样例 / 窗口模板库 · `CMenuItemInfo`；基类 / 接口：`: public MENUITEMINFO`；代表操作：`CMenuItemInfo`。

### [`CMenuT`](../../../samples/Windows/WTL/atluser.h#L155) · class_specifier

Windows 样例 / 窗口模板库 · `CMenuT`；代表操作：`CMenuT`、`~CMenuT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hMenu`](../../../samples/Windows/WTL/atluser.h#L159)|`HMENU`|`CMenuT` 的成员，承载 `HMENU`|4247|

### [`CAcceleratorT`](../../../samples/Windows/WTL/atluser.h#L611) · class_specifier

Windows 样例 / 窗口模板库 · `CAcceleratorT`；代表操作：`CAcceleratorT`、`~CAcceleratorT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hAccel`](../../../samples/Windows/WTL/atluser.h#L614)|`HACCEL`|`CAcceleratorT` 的成员，承载 `HACCEL`|4247|

### [`CIconT`](../../../samples/Windows/WTL/atluser.h#L708) · class_specifier

Windows 样例 / 窗口模板库 · `CIconT`；代表操作：`CIconT`、`~CIconT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hIcon`](../../../samples/Windows/WTL/atluser.h#L711)|`HICON`|`CIconT` 的成员，承载 `HICON`|4247|

### [`CCursorT`](../../../samples/Windows/WTL/atluser.h#L959) · class_specifier

Windows 样例 / 窗口模板库 · `CCursorT`；代表操作：`CCursorT`、`~CCursorT`、`Attach`、`Detach`、`() const`、`IsNull`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hCursor`](../../../samples/Windows/WTL/atluser.h#L962)|`HCURSOR`|`CCursorT` 的成员，承载 `HCURSOR`|4247|

### [`CResource`](../../../samples/Windows/WTL/atluser.h#L1120) · class_specifier

Windows 样例 / 窗口模板库 · `CResource`；代表操作：`CResource`、`~CResource`、`Load`、`LoadEx`、`GetSize`、`Lock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hGlobal`](../../../samples/Windows/WTL/atluser.h#L1123)|`HGLOBAL`|`CResource` 的成员，承载 `HGLOBAL`|4247|
|[`m_hResource`](../../../samples/Windows/WTL/atluser.h#L1124)|`HRSRC`|`CResource` 的成员，承载 `HRSRC`|4247|

### [`_AtlToolBarData`](../../../samples/Windows/WTL/atluser.h#L1207) · struct_specifier

Windows 样例 / 窗口模板库 · `_AtlToolBarData`；代表操作：`items()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wVersion`](../../../samples/Windows/WTL/atluser.h#L1209)|`WORD`|`_AtlToolBarData` 的成员，承载 `WORD`|4247|
|[`wWidth`](../../../samples/Windows/WTL/atluser.h#L1210)|`WORD`|`_AtlToolBarData` 的成员，承载 `WORD`|4247|
|[`wHeight`](../../../samples/Windows/WTL/atluser.h#L1211)|`WORD`|`_AtlToolBarData` 的成员，承载 `WORD`|4247|
|[`wItemCount`](../../../samples/Windows/WTL/atluser.h#L1212)|`WORD`|`_AtlToolBarData` 的成员，承载 `WORD`|4247|

## 4248 · [`samples/Windows/WTL/atlwince.h`](../../../samples/Windows/WTL/atlwince.h) †

Windows 样例 / 窗口模板库。上游：—。下游：`DeviceResolutionAware.h`、`doclist.h`、`htmlctrl.h`、`inkx.h`、`richink.h`、`voicectl.h`。

### [`CStdDialogBase`](../../../samples/Windows/WTL/atlwince.h#L234) · class_specifier

Windows 样例 / 窗口模板库 · `CStdDialogBase`；代表操作：`CStdDialogBase`、`GetClientRect`、`SetWindowText`、`GetTitleHeight`、`DoPaintTitle`、`DialogTitleInit`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nTitleHeight`](../../../samples/Windows/WTL/atlwince.h#L239)|`int`|`CStdDialogBase` 的成员，承载 `int`|4248|

### [`CStdOrientedDialogBase`](../../../samples/Windows/WTL/atlwince.h#L757) · class_specifier

Windows 样例 / 窗口模板库 · `CStdOrientedDialogBase`；代表操作：`SetOrientation`、`OnOrientation`、`OnSettingChange`。

### [`CStdSimpleOrientedDialog`](../../../samples/Windows/WTL/atlwince.h#L852) · class_specifier

Windows 样例 / 窗口模板库 · `CStdSimpleOrientedDialog`；基类 / 接口：`: public CStdSimpleDialog<t_wDlgTemplateID, t_shidiFlags>, public CStdOrientedDialogBase<CStdSimpleOrientedDialog<t_wDlgTemplateID, t_wDlgLandscapeID, t_shidiFlags>`；代表操作：`MESSAGE_HANDLER`、`COMMAND_RANGE_HANDLER`、`END_MSG_MAP`、`OnInitDialog`。

### [`CAppInfoBase`](../../../samples/Windows/WTL/atlwince.h#L894) · class_specifier

Windows 样例 / 窗口模板库 · `CAppInfoBase`；代表操作：`CAppInfoBase`、`Save`、`Restore`、`Delete`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_Key`](../../../samples/Windows/WTL/atlwince.h#L897)|`CRegKeyEx`|`CAppInfoBase` 的成员，承载 `CRegKeyEx`|4248|

### [`CAppInfoT`](../../../samples/Windows/WTL/atlwince.h#L977) · class_specifier

Windows 样例 / 窗口模板库 · `CAppInfoT`；基类 / 接口：`: public CAppInfoBase`；代表操作：`CAppInfoT`。

### [`CAppWindowBase`](../../../samples/Windows/WTL/atlwince.h#L997) · class_specifier

Windows 样例 / 窗口模板库 · `CAppWindowBase`；代表操作：`CAppWindowBase< T >`、`ActivatePreviousInstance`、`AppHibernate`、`AppNewInstance`、`AppSave`、`AppBackKey`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_sai`](../../../samples/Windows/WTL/atlwince.h#L1003)|`SHACTIVATEINFO`|`CAppWindowBase` 的成员，承载 `SHACTIVATEINFO`|4248|
|[`m_bHibernate`](../../../samples/Windows/WTL/atlwince.h#L1006)|`bool`|`CAppWindowBase` 的成员，承载 `bool`|4248|

### [`CAppWindow`](../../../samples/Windows/WTL/atlwince.h#L1198) · class_specifier

Windows 样例 / 窗口模板库 · `CAppWindow`；基类 / 接口：`: public CAppWindowBase< T >`；代表操作：`AppRun`、`ActivatePreviousInstance`。

### [`CAppDialog`](../../../samples/Windows/WTL/atlwince.h#L1250) · class_specifier

Windows 样例 / 窗口模板库 · `CAppDialog`；基类 / 接口：`: public CAppWindowBase< T >`；代表操作：`AppRun`、`ActivatePreviousInstance`。

### [`CFullScreenFrame`](../../../samples/Windows/WTL/atlwince.h#L1395) · class_specifier

Windows 样例 / 窗口模板库 · `CFullScreenFrame`；代表操作：`CFullScreenFrame`、`SetFullScreen`、`FSDoModal`、`ShowMenuBar`、`ShowTaskBar`、`MESSAGE_HANDLER`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_bFullScreen`](../../../samples/Windows/WTL/atlwince.h#L1398)|`bool`|`CFullScreenFrame` 的成员，承载 `bool`|4248|

## 4249 · [`samples/Windows/WTL/atlwinx.h`](../../../samples/Windows/WTL/atlwinx.h)

Windows 样例 / 窗口模板库。上游：`4228`。下游：`atlwin.h`。

### [`_U_RECT`](../../../samples/Windows/WTL/atlwinx.h#L435) · class_specifier

Windows 样例 / 窗口模板库 · `_U_RECT`；代表操作：`_U_RECT`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_lpRect`](../../../samples/Windows/WTL/atlwinx.h#L442)|`LPRECT`|`_U_RECT` 的成员，承载 `LPRECT`|4249|

### [`_U_MENUorID`](../../../samples/Windows/WTL/atlwinx.h#L445) · class_specifier

Windows 样例 / 窗口模板库 · `_U_MENUorID`；代表操作：`_U_MENUorID`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_hMenu`](../../../samples/Windows/WTL/atlwinx.h#L452)|`HMENU`|`_U_MENUorID` 的成员，承载 `HMENU`|4249|

### [`_U_STRINGorID`](../../../samples/Windows/WTL/atlwinx.h#L455) · class_specifier

Windows 样例 / 窗口模板库 · `_U_STRINGorID`；代表操作：`_U_STRINGorID`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_lpstr`](../../../samples/Windows/WTL/atlwinx.h#L462)|`LPCTSTR`|`_U_STRINGorID` 的成员，承载 `LPCTSTR`|4249|

## 4250 · [`samples/Windows/Wrapper/CGITask.h`](../../../samples/Windows/Wrapper/CGITask.h) †

Windows 样例 / Wrapper。上游：`4215`。下游：`map`、`2732`、`string`。

### [`CGITask`](../../../samples/Windows/Wrapper/CGITask.h#L33) · class_specifier

Windows 样例 / Wrapper · `CGITask`；代表操作：`~CGITask`、`Req2Buf`、`Buf2Resp`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`taskid_`](../../../samples/Windows/Wrapper/CGITask.h#L41)|`uint32_t`|`CGITask` 的成员，承载 `uint32_t`|4250|
|[`channel_select_`](../../../samples/Windows/Wrapper/CGITask.h#L42)|`ChannelType`|`CGITask` 的成员，承载 `ChannelType`|4250|
|[`cmdid_`](../../../samples/Windows/Wrapper/CGITask.h#L43)|`uint32_t`|`CGITask` 的成员，承载 `uint32_t`|4250|
|[`cgi_`](../../../samples/Windows/Wrapper/CGITask.h#L44)|`std::string`|`CGITask` 的成员，承载 `std::string`|4250|
|[`host_`](../../../samples/Windows/Wrapper/CGITask.h#L45)|`std::string`|`CGITask` 的成员，承载 `std::string`|4250|

## 4251 · [`samples/Windows/Wrapper/NetworkObserver.h`](../../../samples/Windows/Wrapper/NetworkObserver.h)

Windows 样例 / Wrapper。上游：`4215`、`4253`。下游：`Wrapper/CGITask.h`、`map`、`2732`、`string`。

### [`PushObserver`](../../../samples/Windows/Wrapper/NetworkObserver.h#L28) · class_specifier

Windows 样例 / Wrapper · `PushObserver`；代表操作：`OnPush`。

## 4253 · [`samples/Windows/Wrapper/NetworkService.h`](../../../samples/Windows/Wrapper/NetworkService.h)

Windows 样例 / Wrapper。上游：`4252`。下游：`Wrapper/CGITask.h`、`map`、`2732`、`2898`、`queue`、`4251`、`string`。

### [`NetworkService`](../../../samples/Windows/Wrapper/NetworkService.h#L31) · class_specifier

Windows 样例 / Wrapper · `NetworkService`；代表操作：`Req2Buf`、`Buf2Resp`、`OnTaskEnd`、`OnPush`、`setClientVersion`、`setShortLinkDebugIP`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`map_task_`](../../../samples/Windows/Wrapper/NetworkService.h#L55)|`std::map<uint32_t, CGITask*>`|`NetworkService` 的成员，承载 `std::map<uint32_t, CGITask*>`|4253|
|[`map_push_observer_`](../../../samples/Windows/Wrapper/NetworkService.h#L56)|`std::map<uint32_t, PushObserver*>`|`NetworkService` 的成员，承载 `std::map<uint32_t, PushObserver*>`|4253|

## 4254 · [`samples/Windows/proto/chat.proto`](../../../samples/Windows/proto/chat.proto)

Windows 样例 / 协议定义与编解码。上游：—。下游：—。

### [`SendMessageRequest`](../../../samples/Windows/proto/chat.proto#L4) · message

Windows 样例 / 协议定义与编解码 · `SendMessageRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/Windows/proto/chat.proto#L5)|`required string#1`|访问凭据字段|4254|
|[`from`](../../../samples/Windows/proto/chat.proto#L6)|`required string#2`|来源|4254|
|[`to`](../../../samples/Windows/proto/chat.proto#L7)|`required string#3`|目标|4254|
|[`text`](../../../samples/Windows/proto/chat.proto#L8)|`required string#4`|消息文本|4254|
|[`topic`](../../../samples/Windows/proto/chat.proto#L9)|`required string#5`|话题标识|4254|

### [`SendMessageResponse`](../../../samples/Windows/proto/chat.proto#L13) · message

Windows 样例 / 协议定义与编解码 · `SendMessageResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_code`](../../../samples/Windows/proto/chat.proto#L20)|`required int32#1`|业务结果码|4254|
|[`err_msg`](../../../samples/Windows/proto/chat.proto#L21)|`required string#2`|业务提示|4254|
|[`from`](../../../samples/Windows/proto/chat.proto#L22)|`required string#3`|来源|4254|
|[`text`](../../../samples/Windows/proto/chat.proto#L23)|`required string#4`|消息文本|4254|
|[`topic`](../../../samples/Windows/proto/chat.proto#L24)|`required string#5`|话题标识|4254|

## 4255 · [`samples/Windows/proto/generate/chat.pb.cc`](../../../samples/Windows/proto/generate/chat.pb.cc) †

Windows 样例 / 协议定义与编解码 / generate。上游：—。下游：`algorithm`、`4256`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`SendMessageRequestDefaultTypeInternal`](../../../samples/Windows/proto/generate/chat.pb.cc#L26) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `SendMessageRequestDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<SendMessageRequest>`；代表操作：—。

### [`SendMessageResponseDefaultTypeInternal`](../../../samples/Windows/proto/generate/chat.pb.cc#L28) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `SendMessageResponseDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<SendMessageResponse>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/generate/chat.pb.cc#L165) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4256 · [`samples/Windows/proto/generate/chat.pb.h`](../../../samples/Windows/proto/generate/chat.pb.h) †

Windows 样例 / 协议定义与编解码 / generate。上游：`4255`。下游：`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`。

### [`TableStruct`](../../../samples/Windows/proto/generate/chat.pb.h#L62) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `TableStruct`；代表操作：`InitDefaultsImpl`、`Shutdown`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`entries`](../../../samples/Windows/proto/generate/chat.pb.h#L63)|`::google::protobuf::internal::ParseTableField`|`TableStruct` 的成员，承载 `::google::protobuf::internal::ParseTableField`|4256|
|[`aux`](../../../samples/Windows/proto/generate/chat.pb.h#L64)|`::google::protobuf::internal::AuxillaryParseTableField`|`TableStruct` 的成员，承载 `::google::protobuf::internal::AuxillaryParseTableField`|4256|
|[`schema`](../../../samples/Windows/proto/generate/chat.pb.h#L65)|`::google::protobuf::internal::ParseTable`|`TableStruct` 的成员，承载 `::google::protobuf::internal::ParseTable`|4256|
|[`offsets`](../../../samples/Windows/proto/generate/chat.pb.h#L66)|`::google::protobuf::uint32`|`TableStruct` 的成员，承载 `::google::protobuf::uint32`|4256|

### [`SendMessageRequest`](../../../samples/Windows/proto/generate/chat.pb.h#L95) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `SendMessageRequest`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`SendMessageRequest`、`~SendMessageRequest`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/chat.pb.h#L115)|`::google::protobuf::Descriptor*`|`SendMessageRequest` 的成员，承载 `::google::protobuf::Descriptor*`|4256|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/chat.pb.h#L122)|`PROTOBUF_CONSTEXPR`|`SendMessageRequest` 的成员，承载 `PROTOBUF_CONSTEXPR`|4256|
|[`New`](../../../samples/Windows/proto/generate/chat.pb.h#L131)|`SendMessageRequest*`|`SendMessageRequest` 的成员，承载 `SendMessageRequest*`|4256|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/chat.pb.h#L144)|`::google::protobuf::uint8*`|`SendMessageRequest` 的成员，承载 `::google::protobuf::uint8*`|4256|
|[`kAccessTokenFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L170)|`int`|`SendMessageRequest` 的成员，承载 `int`|4256|
|[`mutable_access_token`](../../../samples/Windows/proto/generate/chat.pb.h#L178)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`release_access_token`](../../../samples/Windows/proto/generate/chat.pb.h#L179)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`kFromFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L185)|`int`|`SendMessageRequest` 的成员，承载 `int`|4256|
|[`mutable_from`](../../../samples/Windows/proto/generate/chat.pb.h#L193)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`release_from`](../../../samples/Windows/proto/generate/chat.pb.h#L194)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`kToFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L200)|`int`|`SendMessageRequest` 的成员，承载 `int`|4256|
|[`mutable_to`](../../../samples/Windows/proto/generate/chat.pb.h#L208)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`release_to`](../../../samples/Windows/proto/generate/chat.pb.h#L209)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`kTextFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L215)|`int`|`SendMessageRequest` 的成员，承载 `int`|4256|
|[`mutable_text`](../../../samples/Windows/proto/generate/chat.pb.h#L223)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`release_text`](../../../samples/Windows/proto/generate/chat.pb.h#L224)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`kTopicFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L230)|`int`|`SendMessageRequest` 的成员，承载 `int`|4256|
|[`mutable_topic`](../../../samples/Windows/proto/generate/chat.pb.h#L238)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`release_topic`](../../../samples/Windows/proto/generate/chat.pb.h#L239)|`::std::string*`|`SendMessageRequest` 的成员，承载 `::std::string*`|4256|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/chat.pb.h#L258)|`::google::protobuf::internal::InternalMetadataWithArena`|`SendMessageRequest` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4256|
|[`_has_bits_`](../../../samples/Windows/proto/generate/chat.pb.h#L259)|`::google::protobuf::internal::HasBits<1>`|`SendMessageRequest` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4256|
|[`_cached_size_`](../../../samples/Windows/proto/generate/chat.pb.h#L260)|`int`|`SendMessageRequest` 的成员，承载 `int`|4256|
|[`access_token_`](../../../samples/Windows/proto/generate/chat.pb.h#L261)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`from_`](../../../samples/Windows/proto/generate/chat.pb.h#L262)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`to_`](../../../samples/Windows/proto/generate/chat.pb.h#L263)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`text_`](../../../samples/Windows/proto/generate/chat.pb.h#L264)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`topic_`](../../../samples/Windows/proto/generate/chat.pb.h#L265)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|

### [`SendMessageResponse`](../../../samples/Windows/proto/generate/chat.pb.h#L270) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `SendMessageResponse`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`SendMessageResponse`、`~SendMessageResponse`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/chat.pb.h#L290)|`::google::protobuf::Descriptor*`|`SendMessageResponse` 的成员，承载 `::google::protobuf::Descriptor*`|4256|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/chat.pb.h#L297)|`PROTOBUF_CONSTEXPR`|`SendMessageResponse` 的成员，承载 `PROTOBUF_CONSTEXPR`|4256|
|[`New`](../../../samples/Windows/proto/generate/chat.pb.h#L306)|`SendMessageResponse*`|`SendMessageResponse` 的成员，承载 `SendMessageResponse*`|4256|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/chat.pb.h#L319)|`::google::protobuf::uint8*`|`SendMessageResponse` 的成员，承载 `::google::protobuf::uint8*`|4256|
|[`ERR_OK`](../../../samples/Windows/proto/generate/chat.pb.h#L341)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`SendMessageResponse_Error_ERR_OK`](../../../samples/Windows/proto/generate/chat.pb.h#L342)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`ERR_SYS`](../../../samples/Windows/proto/generate/chat.pb.h#L343)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`SendMessageResponse_Error_ERR_SYS`](../../../samples/Windows/proto/generate/chat.pb.h#L344)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`Error_MIN`](../../../samples/Windows/proto/generate/chat.pb.h#L348)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`SendMessageResponse_Error_Error_MIN`](../../../samples/Windows/proto/generate/chat.pb.h#L349)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`Error_MAX`](../../../samples/Windows/proto/generate/chat.pb.h#L350)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`SendMessageResponse_Error_Error_MAX`](../../../samples/Windows/proto/generate/chat.pb.h#L351)|`Error`|`SendMessageResponse` 的成员，承载 `Error`|4256|
|[`Error_ARRAYSIZE`](../../../samples/Windows/proto/generate/chat.pb.h#L352)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`SendMessageResponse_Error_Error_ARRAYSIZE`](../../../samples/Windows/proto/generate/chat.pb.h#L353)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`kErrMsgFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L371)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`mutable_err_msg`](../../../samples/Windows/proto/generate/chat.pb.h#L379)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`release_err_msg`](../../../samples/Windows/proto/generate/chat.pb.h#L380)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`kFromFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L386)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`mutable_from`](../../../samples/Windows/proto/generate/chat.pb.h#L394)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`release_from`](../../../samples/Windows/proto/generate/chat.pb.h#L395)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`kTextFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L401)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`mutable_text`](../../../samples/Windows/proto/generate/chat.pb.h#L409)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`release_text`](../../../samples/Windows/proto/generate/chat.pb.h#L410)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`kTopicFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L416)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`mutable_topic`](../../../samples/Windows/proto/generate/chat.pb.h#L424)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`release_topic`](../../../samples/Windows/proto/generate/chat.pb.h#L425)|`::std::string*`|`SendMessageResponse` 的成员，承载 `::std::string*`|4256|
|[`kErrCodeFieldNumber`](../../../samples/Windows/proto/generate/chat.pb.h#L431)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/chat.pb.h#L451)|`::google::protobuf::internal::InternalMetadataWithArena`|`SendMessageResponse` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4256|
|[`_has_bits_`](../../../samples/Windows/proto/generate/chat.pb.h#L452)|`::google::protobuf::internal::HasBits<1>`|`SendMessageResponse` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4256|
|[`_cached_size_`](../../../samples/Windows/proto/generate/chat.pb.h#L453)|`int`|`SendMessageResponse` 的成员，承载 `int`|4256|
|[`err_msg_`](../../../samples/Windows/proto/generate/chat.pb.h#L454)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageResponse` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`from_`](../../../samples/Windows/proto/generate/chat.pb.h#L455)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageResponse` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`text_`](../../../samples/Windows/proto/generate/chat.pb.h#L456)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageResponse` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`topic_`](../../../samples/Windows/proto/generate/chat.pb.h#L457)|`::google::protobuf::internal::ArenaStringPtr`|`SendMessageResponse` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4256|
|[`err_code_`](../../../samples/Windows/proto/generate/chat.pb.h#L458)|`::google::protobuf::int32`|`SendMessageResponse` 的成员，承载 `::google::protobuf::int32`|4256|

### [`is_proto_enum< ::com::tencent::mars::sample::chat::proto::SendMessageResponse_Error>`](../../../samples/Windows/proto/generate/chat.pb.h#L1082) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `is_proto_enum< ::com::tencent::mars::sample::chat::proto::SendMessageResponse_Error>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

## 4257 · [`samples/Windows/proto/generate/main.pb.cc`](../../../samples/Windows/proto/generate/main.pb.cc) †

Windows 样例 / 协议定义与编解码 / generate。上游：—。下游：`algorithm`、`4258`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`HelloRequestDefaultTypeInternal`](../../../samples/Windows/proto/generate/main.pb.cc#L25) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `HelloRequestDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<HelloRequest>`；代表操作：—。

### [`HelloResponseDefaultTypeInternal`](../../../samples/Windows/proto/generate/main.pb.cc#L27) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `HelloResponseDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<HelloResponse>`；代表操作：—。

### [`ConversationDefaultTypeInternal`](../../../samples/Windows/proto/generate/main.pb.cc#L29) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `ConversationDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Conversation>`；代表操作：—。

### [`ConversationListRequestDefaultTypeInternal`](../../../samples/Windows/proto/generate/main.pb.cc#L31) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `ConversationListRequestDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<ConversationListRequest>`；代表操作：—。

### [`ConversationListResponseDefaultTypeInternal`](../../../samples/Windows/proto/generate/main.pb.cc#L33) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `ConversationListResponseDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<ConversationListResponse>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/generate/main.pb.cc#L211) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4258 · [`samples/Windows/proto/generate/main.pb.h`](../../../samples/Windows/proto/generate/main.pb.h) †

Windows 样例 / 协议定义与编解码 / generate。上游：`4213`、`4257`。下游：`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`。

### [`TableStruct`](../../../samples/Windows/proto/generate/main.pb.h#L68) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `TableStruct`；代表操作：`InitDefaultsImpl`、`Shutdown`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`entries`](../../../samples/Windows/proto/generate/main.pb.h#L69)|`::google::protobuf::internal::ParseTableField`|`TableStruct` 的成员，承载 `::google::protobuf::internal::ParseTableField`|4258|
|[`aux`](../../../samples/Windows/proto/generate/main.pb.h#L70)|`::google::protobuf::internal::AuxillaryParseTableField`|`TableStruct` 的成员，承载 `::google::protobuf::internal::AuxillaryParseTableField`|4258|
|[`schema`](../../../samples/Windows/proto/generate/main.pb.h#L71)|`::google::protobuf::internal::ParseTable`|`TableStruct` 的成员，承载 `::google::protobuf::internal::ParseTable`|4258|
|[`offsets`](../../../samples/Windows/proto/generate/main.pb.h#L72)|`::google::protobuf::uint32`|`TableStruct` 的成员，承载 `::google::protobuf::uint32`|4258|

### [`HelloRequest`](../../../samples/Windows/proto/generate/main.pb.h#L130) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `HelloRequest`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`HelloRequest`、`~HelloRequest`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/main.pb.h#L150)|`::google::protobuf::Descriptor*`|`HelloRequest` 的成员，承载 `::google::protobuf::Descriptor*`|4258|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/main.pb.h#L157)|`PROTOBUF_CONSTEXPR`|`HelloRequest` 的成员，承载 `PROTOBUF_CONSTEXPR`|4258|
|[`New`](../../../samples/Windows/proto/generate/main.pb.h#L166)|`HelloRequest*`|`HelloRequest` 的成员，承载 `HelloRequest*`|4258|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/main.pb.h#L179)|`::google::protobuf::uint8*`|`HelloRequest` 的成员，承载 `::google::protobuf::uint8*`|4258|
|[`kUserFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L205)|`int`|`HelloRequest` 的成员，承载 `int`|4258|
|[`mutable_user`](../../../samples/Windows/proto/generate/main.pb.h#L213)|`::std::string*`|`HelloRequest` 的成员，承载 `::std::string*`|4258|
|[`release_user`](../../../samples/Windows/proto/generate/main.pb.h#L214)|`::std::string*`|`HelloRequest` 的成员，承载 `::std::string*`|4258|
|[`kTextFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L220)|`int`|`HelloRequest` 的成员，承载 `int`|4258|
|[`mutable_text`](../../../samples/Windows/proto/generate/main.pb.h#L228)|`::std::string*`|`HelloRequest` 的成员，承载 `::std::string*`|4258|
|[`release_text`](../../../samples/Windows/proto/generate/main.pb.h#L229)|`::std::string*`|`HelloRequest` 的成员，承载 `::std::string*`|4258|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/main.pb.h#L242)|`::google::protobuf::internal::InternalMetadataWithArena`|`HelloRequest` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4258|
|[`_has_bits_`](../../../samples/Windows/proto/generate/main.pb.h#L243)|`::google::protobuf::internal::HasBits<1>`|`HelloRequest` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4258|
|[`_cached_size_`](../../../samples/Windows/proto/generate/main.pb.h#L244)|`int`|`HelloRequest` 的成员，承载 `int`|4258|
|[`user_`](../../../samples/Windows/proto/generate/main.pb.h#L245)|`::google::protobuf::internal::ArenaStringPtr`|`HelloRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4258|
|[`text_`](../../../samples/Windows/proto/generate/main.pb.h#L246)|`::google::protobuf::internal::ArenaStringPtr`|`HelloRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4258|

### [`HelloResponse`](../../../samples/Windows/proto/generate/main.pb.h#L251) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `HelloResponse`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`HelloResponse`、`~HelloResponse`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/main.pb.h#L271)|`::google::protobuf::Descriptor*`|`HelloResponse` 的成员，承载 `::google::protobuf::Descriptor*`|4258|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/main.pb.h#L278)|`PROTOBUF_CONSTEXPR`|`HelloResponse` 的成员，承载 `PROTOBUF_CONSTEXPR`|4258|
|[`New`](../../../samples/Windows/proto/generate/main.pb.h#L287)|`HelloResponse*`|`HelloResponse` 的成员，承载 `HelloResponse*`|4258|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/main.pb.h#L300)|`::google::protobuf::uint8*`|`HelloResponse` 的成员，承载 `::google::protobuf::uint8*`|4258|
|[`kErrmsgFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L326)|`int`|`HelloResponse` 的成员，承载 `int`|4258|
|[`mutable_errmsg`](../../../samples/Windows/proto/generate/main.pb.h#L334)|`::std::string*`|`HelloResponse` 的成员，承载 `::std::string*`|4258|
|[`release_errmsg`](../../../samples/Windows/proto/generate/main.pb.h#L335)|`::std::string*`|`HelloResponse` 的成员，承载 `::std::string*`|4258|
|[`kRetcodeFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L341)|`int`|`HelloResponse` 的成员，承载 `int`|4258|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/main.pb.h#L352)|`::google::protobuf::internal::InternalMetadataWithArena`|`HelloResponse` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4258|
|[`_has_bits_`](../../../samples/Windows/proto/generate/main.pb.h#L353)|`::google::protobuf::internal::HasBits<1>`|`HelloResponse` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4258|
|[`_cached_size_`](../../../samples/Windows/proto/generate/main.pb.h#L354)|`int`|`HelloResponse` 的成员，承载 `int`|4258|
|[`errmsg_`](../../../samples/Windows/proto/generate/main.pb.h#L355)|`::google::protobuf::internal::ArenaStringPtr`|`HelloResponse` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4258|
|[`retcode_`](../../../samples/Windows/proto/generate/main.pb.h#L356)|`::google::protobuf::int32`|`HelloResponse` 的成员，承载 `::google::protobuf::int32`|4258|

### [`Conversation`](../../../samples/Windows/proto/generate/main.pb.h#L361) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `Conversation`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`Conversation`、`~Conversation`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/main.pb.h#L381)|`::google::protobuf::Descriptor*`|`Conversation` 的成员，承载 `::google::protobuf::Descriptor*`|4258|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/main.pb.h#L388)|`PROTOBUF_CONSTEXPR`|`Conversation` 的成员，承载 `PROTOBUF_CONSTEXPR`|4258|
|[`New`](../../../samples/Windows/proto/generate/main.pb.h#L397)|`Conversation*`|`Conversation` 的成员，承载 `Conversation*`|4258|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/main.pb.h#L410)|`::google::protobuf::uint8*`|`Conversation` 的成员，承载 `::google::protobuf::uint8*`|4258|
|[`kTopicFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L436)|`int`|`Conversation` 的成员，承载 `int`|4258|
|[`mutable_topic`](../../../samples/Windows/proto/generate/main.pb.h#L444)|`::std::string*`|`Conversation` 的成员，承载 `::std::string*`|4258|
|[`release_topic`](../../../samples/Windows/proto/generate/main.pb.h#L445)|`::std::string*`|`Conversation` 的成员，承载 `::std::string*`|4258|
|[`kNoticeFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L451)|`int`|`Conversation` 的成员，承载 `int`|4258|
|[`mutable_notice`](../../../samples/Windows/proto/generate/main.pb.h#L459)|`::std::string*`|`Conversation` 的成员，承载 `::std::string*`|4258|
|[`release_notice`](../../../samples/Windows/proto/generate/main.pb.h#L460)|`::std::string*`|`Conversation` 的成员，承载 `::std::string*`|4258|
|[`kNameFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L466)|`int`|`Conversation` 的成员，承载 `int`|4258|
|[`mutable_name`](../../../samples/Windows/proto/generate/main.pb.h#L474)|`::std::string*`|`Conversation` 的成员，承载 `::std::string*`|4258|
|[`release_name`](../../../samples/Windows/proto/generate/main.pb.h#L475)|`::std::string*`|`Conversation` 的成员，承载 `::std::string*`|4258|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/main.pb.h#L490)|`::google::protobuf::internal::InternalMetadataWithArena`|`Conversation` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4258|
|[`_has_bits_`](../../../samples/Windows/proto/generate/main.pb.h#L491)|`::google::protobuf::internal::HasBits<1>`|`Conversation` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4258|
|[`_cached_size_`](../../../samples/Windows/proto/generate/main.pb.h#L492)|`int`|`Conversation` 的成员，承载 `int`|4258|
|[`topic_`](../../../samples/Windows/proto/generate/main.pb.h#L493)|`::google::protobuf::internal::ArenaStringPtr`|`Conversation` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4258|
|[`notice_`](../../../samples/Windows/proto/generate/main.pb.h#L494)|`::google::protobuf::internal::ArenaStringPtr`|`Conversation` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4258|
|[`name_`](../../../samples/Windows/proto/generate/main.pb.h#L495)|`::google::protobuf::internal::ArenaStringPtr`|`Conversation` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4258|

### [`ConversationListRequest`](../../../samples/Windows/proto/generate/main.pb.h#L500) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `ConversationListRequest`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`ConversationListRequest`、`~ConversationListRequest`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/main.pb.h#L520)|`::google::protobuf::Descriptor*`|`ConversationListRequest` 的成员，承载 `::google::protobuf::Descriptor*`|4258|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/main.pb.h#L527)|`PROTOBUF_CONSTEXPR`|`ConversationListRequest` 的成员，承载 `PROTOBUF_CONSTEXPR`|4258|
|[`New`](../../../samples/Windows/proto/generate/main.pb.h#L536)|`ConversationListRequest*`|`ConversationListRequest` 的成员，承载 `ConversationListRequest*`|4258|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/main.pb.h#L549)|`::google::protobuf::uint8*`|`ConversationListRequest` 的成员，承载 `::google::protobuf::uint8*`|4258|
|[`DEFAULT`](../../../samples/Windows/proto/generate/main.pb.h#L571)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ConversationListRequest_FilterType_DEFAULT`](../../../samples/Windows/proto/generate/main.pb.h#L572)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ALL`](../../../samples/Windows/proto/generate/main.pb.h#L573)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ConversationListRequest_FilterType_ALL`](../../../samples/Windows/proto/generate/main.pb.h#L574)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`NEAR_BY`](../../../samples/Windows/proto/generate/main.pb.h#L575)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ConversationListRequest_FilterType_NEAR_BY`](../../../samples/Windows/proto/generate/main.pb.h#L576)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`FRIENDS`](../../../samples/Windows/proto/generate/main.pb.h#L577)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ConversationListRequest_FilterType_FRIENDS`](../../../samples/Windows/proto/generate/main.pb.h#L578)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`HOT`](../../../samples/Windows/proto/generate/main.pb.h#L579)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ConversationListRequest_FilterType_HOT`](../../../samples/Windows/proto/generate/main.pb.h#L580)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`FilterType_MIN`](../../../samples/Windows/proto/generate/main.pb.h#L584)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ConversationListRequest_FilterType_FilterType_MIN`](../../../samples/Windows/proto/generate/main.pb.h#L585)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`FilterType_MAX`](../../../samples/Windows/proto/generate/main.pb.h#L586)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`ConversationListRequest_FilterType_FilterType_MAX`](../../../samples/Windows/proto/generate/main.pb.h#L587)|`FilterType`|`ConversationListRequest` 的成员，承载 `FilterType`|4258|
|[`FilterType_ARRAYSIZE`](../../../samples/Windows/proto/generate/main.pb.h#L588)|`int`|`ConversationListRequest` 的成员，承载 `int`|4258|
|[`ConversationListRequest_FilterType_FilterType_ARRAYSIZE`](../../../samples/Windows/proto/generate/main.pb.h#L589)|`int`|`ConversationListRequest` 的成员，承载 `int`|4258|
|[`kAccessTokenFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L607)|`int`|`ConversationListRequest` 的成员，承载 `int`|4258|
|[`mutable_access_token`](../../../samples/Windows/proto/generate/main.pb.h#L615)|`::std::string*`|`ConversationListRequest` 的成员，承载 `::std::string*`|4258|
|[`release_access_token`](../../../samples/Windows/proto/generate/main.pb.h#L616)|`::std::string*`|`ConversationListRequest` 的成员，承载 `::std::string*`|4258|
|[`kTypeFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L622)|`int`|`ConversationListRequest` 的成员，承载 `int`|4258|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/main.pb.h#L636)|`::google::protobuf::internal::InternalMetadataWithArena`|`ConversationListRequest` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4258|
|[`_has_bits_`](../../../samples/Windows/proto/generate/main.pb.h#L637)|`::google::protobuf::internal::HasBits<1>`|`ConversationListRequest` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4258|
|[`_cached_size_`](../../../samples/Windows/proto/generate/main.pb.h#L638)|`int`|`ConversationListRequest` 的成员，承载 `int`|4258|
|[`access_token_`](../../../samples/Windows/proto/generate/main.pb.h#L639)|`::google::protobuf::internal::ArenaStringPtr`|`ConversationListRequest` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4258|
|[`type_`](../../../samples/Windows/proto/generate/main.pb.h#L640)|`::google::protobuf::int32`|`ConversationListRequest` 的成员，承载 `::google::protobuf::int32`|4258|

### [`ConversationListResponse`](../../../samples/Windows/proto/generate/main.pb.h#L645) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `ConversationListResponse`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`ConversationListResponse`、`~ConversationListResponse`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/main.pb.h#L665)|`::google::protobuf::Descriptor*`|`ConversationListResponse` 的成员，承载 `::google::protobuf::Descriptor*`|4258|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/main.pb.h#L672)|`PROTOBUF_CONSTEXPR`|`ConversationListResponse` 的成员，承载 `PROTOBUF_CONSTEXPR`|4258|
|[`New`](../../../samples/Windows/proto/generate/main.pb.h#L681)|`ConversationListResponse*`|`ConversationListResponse` 的成员，承载 `ConversationListResponse*`|4258|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/main.pb.h#L694)|`::google::protobuf::uint8*`|`ConversationListResponse` 的成员，承载 `::google::protobuf::uint8*`|4258|
|[`kListFieldNumber`](../../../samples/Windows/proto/generate/main.pb.h#L720)|`int`|`ConversationListResponse` 的成员，承载 `int`|4258|
|[`mutable_list`](../../../samples/Windows/proto/generate/main.pb.h#L722)|`::com::tencent::mars::sample::proto::Conversation*`|`ConversationListResponse` 的成员，承载 `::com::tencent::mars::sample::proto::Conversation*`|4258|
|[`add_list`](../../../samples/Windows/proto/generate/main.pb.h#L723)|`::com::tencent::mars::sample::proto::Conversation*`|`ConversationListResponse` 的成员，承载 `::com::tencent::mars::sample::proto::Conversation*`|4258|
|[`mutable_list`](../../../samples/Windows/proto/generate/main.pb.h#L724)|`::google::protobuf::RepeatedPtrField< ::com::tencent::mars::sample::proto::Conversation >*`|`ConversationListResponse` 的成员，承载 `::google::protobuf::RepeatedPtrField< ::com::tencent::mars::sample::proto::Conversation >*`|4258|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/main.pb.h#L732)|`::google::protobuf::internal::InternalMetadataWithArena`|`ConversationListResponse` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4258|
|[`_has_bits_`](../../../samples/Windows/proto/generate/main.pb.h#L733)|`::google::protobuf::internal::HasBits<1>`|`ConversationListResponse` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4258|
|[`_cached_size_`](../../../samples/Windows/proto/generate/main.pb.h#L734)|`int`|`ConversationListResponse` 的成员，承载 `int`|4258|
|[`list_`](../../../samples/Windows/proto/generate/main.pb.h#L735)|`::google::protobuf::RepeatedPtrField< ::com::tencent::mars::sample::proto::Conversation >`|`ConversationListResponse` 的成员，承载 `::google::protobuf::RepeatedPtrField< ::com::tencent::mars::sample::proto::Conversation >`|4258|

### [`is_proto_enum< ::com::tencent::mars::sample::proto::ConversationListRequest_FilterType>`](../../../samples/Windows/proto/generate/main.pb.h#L1304) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `is_proto_enum< ::com::tencent::mars::sample::proto::ConversationListRequest_FilterType>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::com::tencent::mars::sample::proto::CmdID>`](../../../samples/Windows/proto/generate/main.pb.h#L1309) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `is_proto_enum< ::com::tencent::mars::sample::proto::CmdID>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

## 4259 · [`samples/Windows/proto/generate/messagepush.pb.cc`](../../../samples/Windows/proto/generate/messagepush.pb.cc) †

Windows 样例 / 协议定义与编解码 / generate。上游：—。下游：`algorithm`、`4260`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`MessagePushDefaultTypeInternal`](../../../samples/Windows/proto/generate/messagepush.pb.cc#L26) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `MessagePushDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<MessagePush>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/generate/messagepush.pb.cc#L132) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4260 · [`samples/Windows/proto/generate/messagepush.pb.h`](../../../samples/Windows/proto/generate/messagepush.pb.h) †

Windows 样例 / 协议定义与编解码 / generate。上游：`4259`。下游：`4272`、`4274`、`4291`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`。

### [`TableStruct`](../../../samples/Windows/proto/generate/messagepush.pb.h#L58) · struct_specifier

Windows 样例 / 协议定义与编解码 / generate · `TableStruct`；代表操作：`InitDefaultsImpl`、`Shutdown`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`entries`](../../../samples/Windows/proto/generate/messagepush.pb.h#L59)|`::google::protobuf::internal::ParseTableField`|`TableStruct` 的成员，承载 `::google::protobuf::internal::ParseTableField`|4260|
|[`aux`](../../../samples/Windows/proto/generate/messagepush.pb.h#L60)|`::google::protobuf::internal::AuxillaryParseTableField`|`TableStruct` 的成员，承载 `::google::protobuf::internal::AuxillaryParseTableField`|4260|
|[`schema`](../../../samples/Windows/proto/generate/messagepush.pb.h#L61)|`::google::protobuf::internal::ParseTable`|`TableStruct` 的成员，承载 `::google::protobuf::internal::ParseTable`|4260|
|[`offsets`](../../../samples/Windows/proto/generate/messagepush.pb.h#L62)|`::google::protobuf::uint32`|`TableStruct` 的成员，承载 `::google::protobuf::uint32`|4260|

### [`MessagePush`](../../../samples/Windows/proto/generate/messagepush.pb.h#L72) · class_specifier

Windows 样例 / 协议定义与编解码 / generate · `MessagePush`；基类 / 接口：`: public ::google::protobuf::Message`；代表操作：`MessagePush`、`~MessagePush`、`mutable_unknown_fields()`、`internal_default_instance()`、`Swap`、`PROTOBUF_FINAL`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/generate/messagepush.pb.h#L92)|`::google::protobuf::Descriptor*`|`MessagePush` 的成员，承载 `::google::protobuf::Descriptor*`|4260|
|[`kIndexInFileMessages`](../../../samples/Windows/proto/generate/messagepush.pb.h#L99)|`PROTOBUF_CONSTEXPR`|`MessagePush` 的成员，承载 `PROTOBUF_CONSTEXPR`|4260|
|[`New`](../../../samples/Windows/proto/generate/messagepush.pb.h#L108)|`MessagePush*`|`MessagePush` 的成员，承载 `MessagePush*`|4260|
|[`InternalSerializeWithCachedSizesToArray`](../../../samples/Windows/proto/generate/messagepush.pb.h#L121)|`::google::protobuf::uint8*`|`MessagePush` 的成员，承载 `::google::protobuf::uint8*`|4260|
|[`kTopicFieldNumber`](../../../samples/Windows/proto/generate/messagepush.pb.h#L147)|`int`|`MessagePush` 的成员，承载 `int`|4260|
|[`mutable_topic`](../../../samples/Windows/proto/generate/messagepush.pb.h#L155)|`::std::string*`|`MessagePush` 的成员，承载 `::std::string*`|4260|
|[`release_topic`](../../../samples/Windows/proto/generate/messagepush.pb.h#L156)|`::std::string*`|`MessagePush` 的成员，承载 `::std::string*`|4260|
|[`kContentFieldNumber`](../../../samples/Windows/proto/generate/messagepush.pb.h#L162)|`int`|`MessagePush` 的成员，承载 `int`|4260|
|[`mutable_content`](../../../samples/Windows/proto/generate/messagepush.pb.h#L170)|`::std::string*`|`MessagePush` 的成员，承载 `::std::string*`|4260|
|[`release_content`](../../../samples/Windows/proto/generate/messagepush.pb.h#L171)|`::std::string*`|`MessagePush` 的成员，承载 `::std::string*`|4260|
|[`kFromFieldNumber`](../../../samples/Windows/proto/generate/messagepush.pb.h#L177)|`int`|`MessagePush` 的成员，承载 `int`|4260|
|[`mutable_from`](../../../samples/Windows/proto/generate/messagepush.pb.h#L185)|`::std::string*`|`MessagePush` 的成员，承载 `::std::string*`|4260|
|[`release_from`](../../../samples/Windows/proto/generate/messagepush.pb.h#L186)|`::std::string*`|`MessagePush` 的成员，承载 `::std::string*`|4260|
|[`_internal_metadata_`](../../../samples/Windows/proto/generate/messagepush.pb.h#L201)|`::google::protobuf::internal::InternalMetadataWithArena`|`MessagePush` 的成员，承载 `::google::protobuf::internal::InternalMetadataWithArena`|4260|
|[`_has_bits_`](../../../samples/Windows/proto/generate/messagepush.pb.h#L202)|`::google::protobuf::internal::HasBits<1>`|`MessagePush` 的成员，承载 `::google::protobuf::internal::HasBits<1>`|4260|
|[`_cached_size_`](../../../samples/Windows/proto/generate/messagepush.pb.h#L203)|`int`|`MessagePush` 的成员，承载 `int`|4260|
|[`topic_`](../../../samples/Windows/proto/generate/messagepush.pb.h#L204)|`::google::protobuf::internal::ArenaStringPtr`|`MessagePush` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4260|
|[`content_`](../../../samples/Windows/proto/generate/messagepush.pb.h#L205)|`::google::protobuf::internal::ArenaStringPtr`|`MessagePush` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4260|
|[`from_`](../../../samples/Windows/proto/generate/messagepush.pb.h#L206)|`::google::protobuf::internal::ArenaStringPtr`|`MessagePush` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4260|

## 4261 · [`samples/Windows/proto/main.proto`](../../../samples/Windows/proto/main.proto)

Windows 样例 / 协议定义与编解码。上游：—。下游：—。

### [`HelloRequest`](../../../samples/Windows/proto/main.proto#L16) · message

Windows 样例 / 协议定义与编解码 · `HelloRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/Windows/proto/main.proto#L17)|`required string#1`|`HelloRequest` 的消息项，承载 `required string`|4261|
|[`text`](../../../samples/Windows/proto/main.proto#L18)|`required string#2`|消息文本|4261|

### [`HelloResponse`](../../../samples/Windows/proto/main.proto#L22) · message

Windows 样例 / 协议定义与编解码 · `HelloResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/Windows/proto/main.proto#L23)|`required int32#1`|返回码|4261|
|[`errmsg`](../../../samples/Windows/proto/main.proto#L24)|`optional string#2`|错误描述|4261|

### [`Conversation`](../../../samples/Windows/proto/main.proto#L27) · message

Windows 样例 / 协议定义与编解码 · `Conversation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Windows/proto/main.proto#L28)|`required string#1`|话题标识|4261|
|[`notice`](../../../samples/Windows/proto/main.proto#L29)|`required string#2`|公告|4261|
|[`name`](../../../samples/Windows/proto/main.proto#L30)|`required string#3`|名称|4261|

### [`ConversationListRequest`](../../../samples/Windows/proto/main.proto#L33) · message

Windows 样例 / 协议定义与编解码 · `ConversationListRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/Windows/proto/main.proto#L42)|`required string#1`|访问凭据字段|4261|
|[`type`](../../../samples/Windows/proto/main.proto#L43)|`required int32#2`|类型|4261|

### [`ConversationListResponse`](../../../samples/Windows/proto/main.proto#L46) · message

Windows 样例 / 协议定义与编解码 · `ConversationListResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list`](../../../samples/Windows/proto/main.proto#L47)|`repeated Conversation#1`|集合|4261|

## 4262 · [`samples/Windows/proto/messagepush.proto`](../../../samples/Windows/proto/messagepush.proto)

Windows 样例 / 协议定义与编解码。上游：—。下游：—。

### [`MessagePush`](../../../samples/Windows/proto/messagepush.proto#L4) · message

Windows 样例 / 协议定义与编解码 · `MessagePush`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Windows/proto/messagepush.proto#L5)|`required string#1`|话题标识|4262|
|[`content`](../../../samples/Windows/proto/messagepush.proto#L6)|`required string#2`|内容|4262|
|[`from`](../../../samples/Windows/proto/messagepush.proto#L7)|`required string#3`|来源|4262|

## 4265 · [`samples/Windows/proto/protobuf/google/protobuf/any.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/any.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4266`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`AnyDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/any.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AnyDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Any>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/any.pb.cc#L127) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4267 · [`samples/Windows/proto/protobuf/google/protobuf/any.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/any.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`Any`](../../../samples/Windows/proto/protobuf/google/protobuf/any.proto#L112) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Any`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type_url`](../../../samples/Windows/proto/protobuf/google/protobuf/any.proto#L135)|`string#1`|`Any` 的消息项，承载 `string`|4267|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/any.proto#L138)|`bytes#2`|`Any` 的消息项，承载 `bytes`|4267|

## 4268 · [`samples/Windows/proto/protobuf/google/protobuf/api.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/api.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4269`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`ApiDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/api.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ApiDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Api>`；代表操作：—。

### [`MethodDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/api.pb.cc#L24) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MethodDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Method>`；代表操作：—。

### [`MixinDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/api.pb.cc#L26) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MixinDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Mixin>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/api.pb.cc#L186) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4270 · [`samples/Windows/proto/protobuf/google/protobuf/api.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`google/protobuf/source_context.proto`、`google/protobuf/type.proto`。

### [`Api`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L46) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Api`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L50)|`string#1`|名称|4270|
|[`methods`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L53)|`repeated Method#2`|`Api` 的消息项，承载 `repeated Method`|4270|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L56)|`repeated Option#3`|可选配置|4270|
|[`version`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L80)|`string#4`|`Api` 的消息项，承载 `string`|4270|
|[`source_context`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L84)|`SourceContext#5`|`Api` 的消息项，承载 `SourceContext`|4270|
|[`mixins`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L87)|`repeated Mixin#6`|`Api` 的消息项，承载 `repeated Mixin`|4270|
|[`syntax`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L90)|`Syntax#7`|`Api` 的消息项，承载 `Syntax`|4270|

### [`Method`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L94) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Method`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L97)|`string#1`|名称|4270|
|[`request_type_url`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L100)|`string#2`|`Method` 的消息项，承载 `string`|4270|
|[`request_streaming`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L103)|`bool#3`|`Method` 的消息项，承载 `bool`|4270|
|[`response_type_url`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L106)|`string#4`|`Method` 的消息项，承载 `string`|4270|
|[`response_streaming`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L109)|`bool#5`|`Method` 的消息项，承载 `bool`|4270|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L112)|`repeated Option#6`|可选配置|4270|
|[`syntax`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L115)|`Syntax#7`|`Method` 的消息项，承载 `Syntax`|4270|

### [`Mixin`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L195) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Mixin`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L197)|`string#1`|名称|4270|
|[`root`](../../../samples/Windows/proto/protobuf/google/protobuf/api.proto#L201)|`string#2`|`Mixin` 的消息项，承载 `string`|4270|

## 4272 · [`samples/Windows/proto/protobuf/google/protobuf/arena.h`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4256`、`4258`、`4260`、`4266`、`4269`、`4271`、`4274`、`4278`、`4283`、`4288`、`4294`、`4305`、`4323`、`4325`、`4327`、`4330`、`4332`、`4333`、`4336`、`4343`、`4347`、`4350`、`4415`、`4418`、`4478`。下游：`exception`、`limits`、`4352`、`4353`、`4374`、`4379`、`4385`、`4411`、`typeinfo`。

### [`ArenaOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L95) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ArenaOptions`；代表操作：`(*block_dealloc)`、`(*on_arena_reset)`、`(*on_arena_destruction)`、`(*on_arena_allocation)`、`ArenaOptions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start_block_size`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L98)|`size_t`|`ArenaOptions` 的成员，承载 `size_t`|4272|
|[`max_block_size`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L104)|`size_t`|`ArenaOptions` 的成员，承载 `size_t`|4272|
|[`initial_block`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L110)|`char*`|`ArenaOptions` 的成员，承载 `char*`|4272|
|[`initial_block_size`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L113)|`size_t`|`ArenaOptions` 的成员，承载 `size_t`|4272|
|[`kDefaultStartBlockSize`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L162)|`size_t`|`ArenaOptions` 的成员，承载 `size_t`|4272|
|[`kDefaultMaxBlockSize`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L163)|`size_t`|`ArenaOptions` 的成员，承载 `size_t`|4272|

### [`ThreadCache`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L566) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ThreadCache`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`last_lifecycle_id_seen`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L569)|`int64`|`ThreadCache` 的成员，承载 `int64`|4272|
|[`last_block_used_`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L570)|`Block*`|`ThreadCache` 的成员，承载 `Block*`|4272|

### [`Node`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L916) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Node`；代表操作：`(*cleanup)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`elem`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L917)|`void*`|`Node` 的成员，承载 `void*`|4272|
|[`next`](../../../samples/Windows/proto/protobuf/google/protobuf/arena.h#L919)|`Node*`|`Node` 的成员，承载 `Node*`|4272|

## 4275 · [`samples/Windows/proto/protobuf/google/protobuf/descriptor.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`limits`、`map`、`memory`、`4276`、`4278`、`4281`、`4286`、`4303`、`4306`、`4314`、`4316`、`4320`、`4374`、`4376`、`4379`、`4381`、`4385`、`4387`、`4391`、`4398`、`4402`、`4405`、`4407`、`4413`、`4421`、`4473`、`set`、`string`、`vector`。

### [`Symbol`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L75) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Symbol`；代表操作：`Symbol`、`IsNull`、`IsType`、`IsAggregate`、`CONSTRUCTOR`、`GetFile() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L87)|`Type`|类型|4275|

### [`Symbol.匿名@88`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L88) · union_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Symbol.匿名@88`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L89)|`Descriptor*`|`Symbol.匿名@88` 的成员，承载 `Descriptor*`|4275|
|[`field_descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L90)|`FieldDescriptor*`|`Symbol.匿名@88` 的成员，承载 `FieldDescriptor*`|4275|
|[`oneof_descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L91)|`OneofDescriptor*`|`Symbol.匿名@88` 的成员，承载 `OneofDescriptor*`|4275|
|[`enum_descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L92)|`EnumDescriptor*`|`Symbol.匿名@88` 的成员，承载 `EnumDescriptor*`|4275|
|[`enum_value_descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L93)|`EnumValueDescriptor*`|`Symbol.匿名@88` 的成员，承载 `EnumValueDescriptor*`|4275|
|[`service_descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L94)|`ServiceDescriptor*`|`Symbol.匿名@88` 的成员，承载 `ServiceDescriptor*`|4275|
|[`method_descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L95)|`MethodDescriptor*`|`Symbol.匿名@88` 的成员，承载 `MethodDescriptor*`|4275|
|[`package_file_descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L96)|`FileDescriptor*`|`Symbol.匿名@88` 的成员，承载 `FileDescriptor*`|4275|

### [`PrefixRemover`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L315) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `PrefixRemover`；代表操作：`PrefixRemover`、`MaybeRemove`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`prefix_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L374)|`string`|`PrefixRemover` 的成员，承载 `string`|4275|

### [`PointerStringPairEqual`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L393) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `PointerStringPairEqual`；代表操作：`operator()`。

### [`PointerIntegerPairHash`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L401) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `PointerIntegerPairHash`；代表操作：`operator()`、`DescriptorPool`、`Descriptor`、`EnumDescriptor`、`ServiceDescriptor`、`FileDescriptor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bucket_size`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L410)|`size_t`|`PointerIntegerPairHash` 的成员，承载 `size_t`|4275|
|[`min_buckets`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L411)|`size_t`|`PointerIntegerPairHash` 的成员，承载 `size_t`|4275|
|[`DescriptorPool`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L1725)|`bool`|`PointerIntegerPairHash` 的成员，承载 `bool`|4275|
|[`false`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L1734)|`return`|`PointerIntegerPairHash` 的成员，承载 `return`|4275|

### [`SourceLocationCommentPrinter`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2216) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SourceLocationCommentPrinter`；代表操作：`SourceLocationCommentPrinter`、`AddPreComment`、`AddPostComment`、`FormatComment`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`have_source_loc_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2273)|`bool`|`SourceLocationCommentPrinter` 的成员，承载 `bool`|4275|
|[`source_loc_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2274)|`SourceLocation`|`SourceLocationCommentPrinter` 的成员，承载 `SourceLocation`|4275|
|[`options_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2275)|`DebugStringOptions`|`SourceLocationCommentPrinter` 的成员，承载 `DebugStringOptions`|4275|
|[`prefix_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2276)|`string`|`SourceLocationCommentPrinter` 的成员，承载 `string`|4275|

### [`OptionsToInterpret`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2961) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `OptionsToInterpret`；代表操作：`OptionsToInterpret`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name_scope`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2971)|`string`|`OptionsToInterpret` 的成员，承载 `string`|4275|
|[`element_name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2972)|`string`|`OptionsToInterpret` 的成员，承载 `string`|4275|
|[`original_options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2973)|`Message*`|`OptionsToInterpret` 的成员，承载 `Message*`|4275|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2974)|`Message*`|可选配置|4275|

### [`DescriptorBuilder`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2979) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorBuilder`；代表操作：`DescriptorBuilder`、`~DescriptorBuilder`、`AddError`、`AddRecursiveImportError`、`AddTwiceListedError`、`AddImportError`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`BuildFile`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2986)|`FileDescriptor*`|`DescriptorBuilder` 的成员，承载 `FileDescriptor*`|4275|
|[`BuildFileImpl`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2992)|`FileDescriptor*`|`DescriptorBuilder` 的成员，承载 `FileDescriptor*`|4275|
|[`pool_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2994)|`DescriptorPool*`|`DescriptorBuilder` 的成员，承载 `DescriptorPool*`|4275|
|[`tables_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2995)|`DescriptorPool::Tables*`|`DescriptorBuilder` 的成员，承载 `DescriptorPool::Tables*`|4275|
|[`error_collector_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L2996)|`DescriptorPool::ErrorCollector*`|`DescriptorBuilder` 的成员，承载 `DescriptorPool::ErrorCollector*`|4275|
|[`options_to_interpret_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3001)|`std::vector<OptionsToInterpret>`|`DescriptorBuilder` 的成员，承载 `std::vector<OptionsToInterpret>`|4275|
|[`had_errors_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3003)|`bool`|`DescriptorBuilder` 的成员，承载 `bool`|4275|
|[`filename_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3004)|`string`|`DescriptorBuilder` 的成员，承载 `string`|4275|
|[`file_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3005)|`FileDescriptor*`|`DescriptorBuilder` 的成员，承载 `FileDescriptor*`|4275|
|[`file_tables_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3006)|`FileDescriptorTables*`|`DescriptorBuilder` 的成员，承载 `FileDescriptorTables*`|4275|
|[`dependencies_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3007)|`std::set<const FileDescriptor*>`|`DescriptorBuilder` 的成员，承载 `std::set<const FileDescriptor*>`|4275|
|[`unused_dependency_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3011)|`std::set<const FileDescriptor*>`|`DescriptorBuilder` 的成员，承载 `std::set<const FileDescriptor*>`|4275|
|[`possible_undeclared_dependency_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3020)|`FileDescriptor*`|`DescriptorBuilder` 的成员，承载 `FileDescriptor*`|4275|
|[`possible_undeclared_dependency_name_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3021)|`string`|`DescriptorBuilder` 的成员，承载 `string`|4275|
|[`undefine_resolved_name_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3026)|`string`|`DescriptorBuilder` 的成员，承载 `string`|4275|

### [`DescriptorBuilder.OptionInterpreter`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3219) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorBuilder.OptionInterpreter`；代表操作：`OptionInterpreter`、`~OptionInterpreter`、`InterpretOptions`、`InterpretSingleOption`、`AddWithoutInterpreting`、`ExamineIfOptionIsSet`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`builder_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3302)|`DescriptorBuilder*`|`DescriptorBuilder.OptionInterpreter` 的成员，承载 `DescriptorBuilder*`|4275|
|[`options_to_interpret_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3306)|`OptionsToInterpret*`|`DescriptorBuilder.OptionInterpreter` 的成员，承载 `OptionsToInterpret*`|4275|
|[`uninterpreted_option_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3312)|`UninterpretedOption*`|`DescriptorBuilder.OptionInterpreter` 的成员，承载 `UninterpretedOption*`|4275|
|[`dynamic_factory_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L3316)|`DynamicMessageFactory`|`DescriptorBuilder.OptionInterpreter` 的成员，承载 `DynamicMessageFactory`|4275|

### [`DescriptorBuilder::OptionInterpreter::AggregateOptionFinder`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L6473) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorBuilder::OptionInterpreter::AggregateOptionFinder`；基类 / 接口：`: public TextFormat::Finder`；代表操作：`FindExtension( Message* message, const string& name) const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`builder_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L6476)|`DescriptorBuilder*`|`DescriptorBuilder::OptionInterpreter::AggregateOptionFinder` 的成员，承载 `DescriptorBuilder*`|4275|

### [`AggregateErrorCollector`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L6512) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AggregateErrorCollector`；基类 / 接口：`: public io::ErrorCollector`；代表操作：`AddError`、`AddWarning`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`error_`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.cc#L6514)|`string`|`AggregateErrorCollector` 的成员，承载 `string`|4275|

## 4276 · [`samples/Windows/proto/protobuf/google/protobuf/descriptor.h`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4255`、`4257`、`4259`、`4264`、`4265`、`4268`、`4275`、`4277`、`4281`、`4282`、`4285`、`4287`、`4292`、`4293`、`4298`、`4327`、`4331`、`4332`、`4340`、`4346`、`4349`、`4412`、`4413`、`4414`、`4417`、`4424`、`4427`、`4429`、`4451`、`4452`、`4455`、`4459`、`4465`、`4470`、`4472`、`4473`、`4477`。下游：`memory`、`4374`、`4385`、`4387`、`4391`、`set`、`string`、`vector`。

### [`SourceLocation`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L139) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SourceLocation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start_line`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L140)|`int`|`SourceLocation` 的成员，承载 `int`|4276|
|[`end_line`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L141)|`int`|`SourceLocation` 的成员，承载 `int`|4276|
|[`start_column`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L142)|`int`|`SourceLocation` 的成员，承载 `int`|4276|
|[`end_column`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L143)|`int`|`SourceLocation` 的成员，承载 `int`|4276|
|[`leading_comments`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L147)|`string`|`SourceLocation` 的成员，承载 `string`|4276|
|[`trailing_comments`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L148)|`string`|`SourceLocation` 的成员，承载 `string`|4276|
|[`leading_detached_comments`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L149)|`std::vector<string>`|`SourceLocation` 的成员，承载 `std::vector<string>`|4276|

### [`DebugStringOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L154) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DebugStringOptions`；代表操作：`DebugStringOptions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`include_comments`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L159)|`bool`|`DebugStringOptions` 的成员，承载 `bool`|4276|
|[`elide_group_body`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L161)|`bool`|`DebugStringOptions` 的成员，承载 `bool`|4276|
|[`elide_oneof_body`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.h#L162)|`bool`|`DebugStringOptions` 的成员，承载 `bool`|4276|

## 4277 · [`samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4278`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`FileDescriptorSetDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FileDescriptorSetDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<FileDescriptorSet>`；代表操作：—。

### [`FileDescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L24) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FileDescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<FileDescriptorProto>`；代表操作：—。

### [`DescriptorProto_ExtensionRangeDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L26) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorProto_ExtensionRangeDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<DescriptorProto_ExtensionRange>`；代表操作：—。

### [`DescriptorProto_ReservedRangeDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L28) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorProto_ReservedRangeDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<DescriptorProto_ReservedRange>`；代表操作：—。

### [`DescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L30) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<DescriptorProto>`；代表操作：—。

### [`FieldDescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L32) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldDescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<FieldDescriptorProto>`；代表操作：—。

### [`OneofDescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L34) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `OneofDescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<OneofDescriptorProto>`；代表操作：—。

### [`EnumDescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L36) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumDescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<EnumDescriptorProto>`；代表操作：—。

### [`EnumValueDescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L38) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumValueDescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<EnumValueDescriptorProto>`；代表操作：—。

### [`ServiceDescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L40) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ServiceDescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<ServiceDescriptorProto>`；代表操作：—。

### [`MethodDescriptorProtoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L42) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MethodDescriptorProtoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<MethodDescriptorProto>`；代表操作：—。

### [`FileOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L44) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FileOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<FileOptions>`；代表操作：—。

### [`MessageOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L46) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MessageOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<MessageOptions>`；代表操作：—。

### [`FieldOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L48) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<FieldOptions>`；代表操作：—。

### [`OneofOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L50) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `OneofOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<OneofOptions>`；代表操作：—。

### [`EnumOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L52) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<EnumOptions>`；代表操作：—。

### [`EnumValueOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L54) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumValueOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<EnumValueOptions>`；代表操作：—。

### [`ServiceOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L56) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ServiceOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<ServiceOptions>`；代表操作：—。

### [`MethodOptionsDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L58) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MethodOptionsDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<MethodOptions>`；代表操作：—。

### [`UninterpretedOption_NamePartDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L60) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UninterpretedOption_NamePartDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<UninterpretedOption_NamePart>`；代表操作：—。

### [`UninterpretedOptionDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L62) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UninterpretedOptionDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<UninterpretedOption>`；代表操作：—。

### [`SourceCodeInfo_LocationDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L64) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SourceCodeInfo_LocationDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<SourceCodeInfo_Location>`；代表操作：—。

### [`SourceCodeInfoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L66) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SourceCodeInfoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<SourceCodeInfo>`；代表操作：—。

### [`GeneratedCodeInfo_AnnotationDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L68) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `GeneratedCodeInfo_AnnotationDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<GeneratedCodeInfo_Annotation>`；代表操作：—。

### [`GeneratedCodeInfoDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L70) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `GeneratedCodeInfoDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<GeneratedCodeInfo>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.cc#L818) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4278 · [`samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4275`、`4277`、`4280`、`4285`、`4298`、`4331`、`4340`、`4412`、`4459`、`4470`、`4472`、`4473`。下游：`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`。

### [`is_proto_enum< ::google::protobuf::FieldDescriptorProto_Type>`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h#L8660) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::FieldDescriptorProto_Type>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::google::protobuf::FieldDescriptorProto_Label>`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h#L8665) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::FieldDescriptorProto_Label>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::google::protobuf::FileOptions_OptimizeMode>`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h#L8670) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::FileOptions_OptimizeMode>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::google::protobuf::FieldOptions_CType>`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h#L8675) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::FieldOptions_CType>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::google::protobuf::FieldOptions_JSType>`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h#L8680) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::FieldOptions_JSType>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::google::protobuf::MethodOptions_IdempotencyLevel>`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.pb.h#L8685) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::MethodOptions_IdempotencyLevel>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

## 4279 · [`samples/Windows/proto/protobuf/google/protobuf/descriptor.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`FileDescriptorSet`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L55) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FileDescriptorSet`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L56)|`repeated FileDescriptorProto#1`|`FileDescriptorSet` 的消息项，承载 `repeated FileDescriptorProto`|4279|

### [`FileDescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L60) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FileDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L61)|`optional string#1`|名称|4279|
|[`package`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L62)|`optional string#2`|`FileDescriptorProto` 的消息项，承载 `optional string`|4279|
|[`dependency`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L65)|`repeated string#3`|`FileDescriptorProto` 的消息项，承载 `repeated string`|4279|
|[`public_dependency`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L67)|`repeated int32#10`|`FileDescriptorProto` 的消息项，承载 `repeated int32`|4279|
|[`weak_dependency`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L70)|`repeated int32#11`|`FileDescriptorProto` 的消息项，承载 `repeated int32`|4279|
|[`message_type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L73)|`repeated DescriptorProto#4`|`FileDescriptorProto` 的消息项，承载 `repeated DescriptorProto`|4279|
|[`enum_type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L74)|`repeated EnumDescriptorProto#5`|`FileDescriptorProto` 的消息项，承载 `repeated EnumDescriptorProto`|4279|
|[`service`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L75)|`repeated ServiceDescriptorProto#6`|`FileDescriptorProto` 的消息项，承载 `repeated ServiceDescriptorProto`|4279|
|[`extension`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L76)|`repeated FieldDescriptorProto#7`|`FileDescriptorProto` 的消息项，承载 `repeated FieldDescriptorProto`|4279|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L78)|`optional FileOptions#8`|可选配置|4279|
|[`source_code_info`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L84)|`optional SourceCodeInfo#9`|`FileDescriptorProto` 的消息项，承载 `optional SourceCodeInfo`|4279|
|[`syntax`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L88)|`optional string#12`|`FileDescriptorProto` 的消息项，承载 `optional string`|4279|

### [`DescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L92) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L93)|`optional string#1`|名称|4279|
|[`field`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L95)|`repeated FieldDescriptorProto#2`|`DescriptorProto` 的消息项，承载 `repeated FieldDescriptorProto`|4279|
|[`extension`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L96)|`repeated FieldDescriptorProto#6`|`DescriptorProto` 的消息项，承载 `repeated FieldDescriptorProto`|4279|
|[`nested_type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L98)|`repeated DescriptorProto#3`|`DescriptorProto` 的消息项，承载 `repeated DescriptorProto`|4279|
|[`enum_type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L99)|`repeated EnumDescriptorProto#4`|`DescriptorProto` 的消息项，承载 `repeated EnumDescriptorProto`|4279|

### [`ExtensionRange`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L101) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ExtensionRange`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L102)|`optional int32#1`|`ExtensionRange` 的消息项，承载 `optional int32`|4279|
|[`end`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L103)|`optional int32#2`|`ExtensionRange` 的消息项，承载 `optional int32`|4279|

### [`ReservedRange`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L114) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ReservedRange`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L115)|`optional int32#1`|`ReservedRange` 的消息项，承载 `optional int32`|4279|
|[`end`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L116)|`optional int32#2`|`ReservedRange` 的消息项，承载 `optional int32`|4279|

### [`FieldDescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L125) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L166)|`optional string#1`|名称|4279|
|[`number`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L167)|`optional int32#3`|`FieldDescriptorProto` 的消息项，承载 `optional int32`|4279|
|[`label`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L168)|`optional Label#4`|`FieldDescriptorProto` 的消息项，承载 `optional Label`|4279|
|[`type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L172)|`optional Type#5`|类型|4279|
|[`type_name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L179)|`optional string#6`|`FieldDescriptorProto` 的消息项，承载 `optional string`|4279|
|[`extendee`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L183)|`optional string#2`|`FieldDescriptorProto` 的消息项，承载 `optional string`|4279|
|[`default_value`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L190)|`optional string#7`|`FieldDescriptorProto` 的消息项，承载 `optional string`|4279|
|[`oneof_index`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L194)|`optional int32#9`|`FieldDescriptorProto` 的消息项，承载 `optional int32`|4279|
|[`json_name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L200)|`optional string#10`|`FieldDescriptorProto` 的消息项，承载 `optional string`|4279|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L202)|`optional FieldOptions#8`|可选配置|4279|

### [`OneofDescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L206) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `OneofDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L207)|`optional string#1`|名称|4279|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L208)|`optional OneofOptions#2`|可选配置|4279|

### [`EnumDescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L212) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L213)|`optional string#1`|名称|4279|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L215)|`repeated EnumValueDescriptorProto#2`|`EnumDescriptorProto` 的消息项，承载 `repeated EnumValueDescriptorProto`|4279|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L217)|`optional EnumOptions#3`|可选配置|4279|

### [`EnumValueDescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L221) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumValueDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L222)|`optional string#1`|名称|4279|
|[`number`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L223)|`optional int32#2`|`EnumValueDescriptorProto` 的消息项，承载 `optional int32`|4279|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L225)|`optional EnumValueOptions#3`|可选配置|4279|

### [`ServiceDescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L229) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ServiceDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L230)|`optional string#1`|名称|4279|
|[`method`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L231)|`repeated MethodDescriptorProto#2`|`ServiceDescriptorProto` 的消息项，承载 `repeated MethodDescriptorProto`|4279|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L233)|`optional ServiceOptions#3`|可选配置|4279|

### [`MethodDescriptorProto`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L237) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MethodDescriptorProto`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L238)|`optional string#1`|名称|4279|
|[`input_type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L242)|`optional string#2`|`MethodDescriptorProto` 的消息项，承载 `optional string`|4279|
|[`output_type`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L243)|`optional string#3`|`MethodDescriptorProto` 的消息项，承载 `optional string`|4279|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L245)|`optional MethodOptions#4`|可选配置|4279|
|[`client_streaming`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L248)|`optional bool#5`|`MethodDescriptorProto` 的消息项，承载 `optional bool`|4279|
|[`server_streaming`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L250)|`optional bool#6`|`MethodDescriptorProto` 的消息项，承载 `optional bool`|4279|

### [`FileOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L287) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FileOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`java_package`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L293)|`optional string#1`|`FileOptions` 的消息项，承载 `optional string`|4279|
|[`java_outer_classname`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L301)|`optional string#8`|`FileOptions` 的消息项，承载 `optional string`|4279|
|[`java_multiple_files`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L309)|`optional bool#10`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`java_generate_equals_and_hash`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L312)|`optional bool#20`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`java_string_check_utf8`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L320)|`optional bool#27`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`optimize_for`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L330)|`optional OptimizeMode#9`|`FileOptions` 的消息项，承载 `optional OptimizeMode`|4279|
|[`go_package`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L337)|`optional string#11`|`FileOptions` 的消息项，承载 `optional string`|4279|
|[`cc_generic_services`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L351)|`optional bool#16`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`java_generic_services`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L352)|`optional bool#17`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`py_generic_services`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L353)|`optional bool#18`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`deprecated`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L359)|`optional bool#23`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`cc_enable_arenas`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L363)|`optional bool#31`|`FileOptions` 的消息项，承载 `optional bool`|4279|
|[`objc_class_prefix`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L368)|`optional string#36`|`FileOptions` 的消息项，承载 `optional string`|4279|
|[`csharp_namespace`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L371)|`optional string#37`|`FileOptions` 的消息项，承载 `optional string`|4279|
|[`swift_prefix`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L377)|`optional string#39`|`FileOptions` 的消息项，承载 `optional string`|4279|
|[`php_class_prefix`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L381)|`optional string#40`|`FileOptions` 的消息项，承载 `optional string`|4279|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L384)|`repeated UninterpretedOption#999`|`FileOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`MessageOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L392) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MessageOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`message_set_wire_format`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L411)|`optional bool#1`|`MessageOptions` 的消息项，承载 `optional bool`|4279|
|[`no_standard_descriptor_accessor`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L416)|`optional bool#2`|`MessageOptions` 的消息项，承载 `optional bool`|4279|
|[`deprecated`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L422)|`optional bool#3`|`MessageOptions` 的消息项，承载 `optional bool`|4279|
|[`map_entry`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L445)|`optional bool#7`|`MessageOptions` 的消息项，承载 `optional bool`|4279|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L451)|`repeated UninterpretedOption#999`|`MessageOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`FieldOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L457) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ctype`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L462)|`optional CType#1`|`FieldOptions` 的消息项，承载 `optional CType`|4279|
|[`packed`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L476)|`optional bool#2`|`FieldOptions` 的消息项，承载 `optional bool`|4279|
|[`jstype`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L487)|`optional JSType#6`|`FieldOptions` 的消息项，承载 `optional JSType`|4279|
|[`lazy`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L527)|`optional bool#5`|`FieldOptions` 的消息项，承载 `optional bool`|4279|
|[`deprecated`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L533)|`optional bool#3`|`FieldOptions` 的消息项，承载 `optional bool`|4279|
|[`weak`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L536)|`optional bool#10`|`FieldOptions` 的消息项，承载 `optional bool`|4279|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L540)|`repeated UninterpretedOption#999`|`FieldOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`OneofOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L548) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `OneofOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L550)|`repeated UninterpretedOption#999`|`OneofOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`EnumOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L556) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`allow_alias`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L560)|`optional bool#2`|`EnumOptions` 的消息项，承载 `optional bool`|4279|
|[`deprecated`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L566)|`optional bool#3`|`EnumOptions` 的消息项，承载 `optional bool`|4279|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L571)|`repeated UninterpretedOption#999`|`EnumOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`EnumValueOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L577) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumValueOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deprecated`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L582)|`optional bool#1`|`EnumValueOptions` 的消息项，承载 `optional bool`|4279|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L585)|`repeated UninterpretedOption#999`|`EnumValueOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`ServiceOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L591) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ServiceOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deprecated`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L602)|`optional bool#33`|`ServiceOptions` 的消息项，承载 `optional bool`|4279|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L605)|`repeated UninterpretedOption#999`|`ServiceOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`MethodOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L611) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MethodOptions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deprecated`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L622)|`optional bool#33`|`MethodOptions` 的消息项，承载 `optional bool`|4279|
|[`uninterpreted_option`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L636)|`repeated UninterpretedOption#999`|`MethodOptions` 的消息项，承载 `repeated UninterpretedOption`|4279|

### [`UninterpretedOption`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L649) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UninterpretedOption`；代表操作：—。

### [`NamePart`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L655) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `NamePart`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name_part`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L656)|`required string#1`|`NamePart` 的消息项，承载 `required string`|4279|
|[`is_extension`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L657)|`required bool#2`|`NamePart` 的消息项，承载 `required bool`|4279|

### [`SourceCodeInfo`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L676) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SourceCodeInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`location`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L720)|`repeated Location#1`|`SourceCodeInfo` 的消息项，承载 `repeated Location`|4279|

### [`Location`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L721) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Location`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`path`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L745)|`repeated int32#1`|`Location` 的消息项，承载 `repeated int32`|4279|
|[`span`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L752)|`repeated int32#2`|`Location` 的消息项，承载 `repeated int32`|4279|
|[`leading_comments`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L801)|`optional string#3`|`Location` 的消息项，承载 `optional string`|4279|
|[`trailing_comments`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L802)|`optional string#4`|`Location` 的消息项，承载 `optional string`|4279|
|[`leading_detached_comments`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L803)|`repeated string#6`|`Location` 的消息项，承载 `repeated string`|4279|

### [`GeneratedCodeInfo`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L810) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `GeneratedCodeInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`annotation`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L813)|`repeated Annotation#1`|`GeneratedCodeInfo` 的消息项，承载 `repeated Annotation`|4279|

### [`Annotation`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L814) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Annotation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`path`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L817)|`repeated int32#1`|`Annotation` 的消息项，承载 `repeated int32`|4279|
|[`source_file`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L820)|`optional string#2`|`Annotation` 的消息项，承载 `optional string`|4279|
|[`begin`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L824)|`optional int32#3`|`Annotation` 的消息项，承载 `optional int32`|4279|
|[`end`](../../../samples/Windows/proto/protobuf/google/protobuf/descriptor.proto#L829)|`optional int32#4`|`Annotation` 的消息项，承载 `optional int32`|4279|

## 4282 · [`samples/Windows/proto/protobuf/google/protobuf/duration.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4283`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`DurationDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DurationDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Duration>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.pb.cc#L127) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4284 · [`samples/Windows/proto/protobuf/google/protobuf/duration.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`Duration`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.proto#L103) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Duration`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seconds`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.proto#L108)|`int64#1`|`Duration` 的消息项，承载 `int64`|4284|
|[`nanos`](../../../samples/Windows/proto/protobuf/google/protobuf/duration.proto#L116)|`int32#2`|`Duration` 的消息项，承载 `int32`|4284|

## 4285 · [`samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`memory`、`4274`、`4276`、`4278`、`4286`、`4291`、`4299`、`4303`、`4327`、`4328`、`4330`、`4341`、`4343`、`4374`、`4376`、`4391`、`4473`。

### [`DynamicMessage`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L219) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DynamicMessage`；基类 / 接口：`: public Message`；代表操作：`DynamicMessage`、`~DynamicMessage`、`CrossLinkPrototypes`、`GetArena() const`、`GetCachedSize`、`SetCachedSize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`New`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L260)|`Message*`|`DynamicMessage` 的成员，承载 `Message*`|4285|
|[`New`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L261)|`Message*`|`DynamicMessage` 的成员，承载 `Message*`|4285|
|[`type_info_`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L299)|`TypeInfo*`|`DynamicMessage` 的成员，承载 `TypeInfo*`|4285|
|[`cached_byte_size_`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L301)|`int`|`DynamicMessage` 的成员，承载 `int`|4285|

### [`DynamicMessage.TypeInfo`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L221) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DynamicMessage.TypeInfo`；代表操作：`TypeInfo`、`~TypeInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L222)|`int`|大小|4285|
|[`has_bits_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L223)|`int`|`DynamicMessage.TypeInfo` 的成员，承载 `int`|4285|
|[`oneof_case_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L224)|`int`|`DynamicMessage.TypeInfo` 的成员，承载 `int`|4285|
|[`internal_metadata_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L225)|`int`|`DynamicMessage.TypeInfo` 的成员，承载 `int`|4285|
|[`extensions_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L226)|`int`|`DynamicMessage.TypeInfo` 的成员，承载 `int`|4285|
|[`factory`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L229)|`DynamicMessageFactory*`|`DynamicMessage.TypeInfo` 的成员，承载 `DynamicMessageFactory*`|4285|
|[`pool`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L230)|`DescriptorPool*`|`DynamicMessage.TypeInfo` 的成员，承载 `DescriptorPool*`|4285|
|[`type`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L231)|`Descriptor*`|类型|4285|
|[`offsets`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L235)|`google::protobuf::scoped_array<uint32>`|`DynamicMessage.TypeInfo` 的成员，承载 `google::protobuf::scoped_array<uint32>`|4285|
|[`has_bits_indices`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L236)|`google::protobuf::scoped_array<uint32>`|`DynamicMessage.TypeInfo` 的成员，承载 `google::protobuf::scoped_array<uint32>`|4285|
|[`reflection`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L237)|`google::protobuf::scoped_ptr<const GeneratedMessageReflection>`|`DynamicMessage.TypeInfo` 的成员，承载 `google::protobuf::scoped_ptr<const GeneratedMessageReflection>`|4285|
|[`prototype`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L242)|`DynamicMessage*`|`DynamicMessage.TypeInfo` 的成员，承载 `DynamicMessage*`|4285|
|[`weak_field_map_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L243)|`int`|`DynamicMessage.TypeInfo` 的成员，承载 `int`|4285|

### [`DynamicMessageFactory::PrototypeMap`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L590) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DynamicMessageFactory::PrototypeMap`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`map_`](../../../samples/Windows/proto/protobuf/google/protobuf/dynamic_message.cc#L592)|`Map`|`DynamicMessageFactory::PrototypeMap` 的成员，承载 `Map`|4285|

## 4287 · [`samples/Windows/proto/protobuf/google/protobuf/empty.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4288`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`EmptyDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EmptyDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Empty>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.pb.cc#L124) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4289 · [`samples/Windows/proto/protobuf/google/protobuf/empty.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`Empty`](../../../samples/Windows/proto/protobuf/google/protobuf/empty.proto#L52) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Empty`；代表操作：—。

## 4291 · [`samples/Windows/proto/protobuf/google/protobuf/extension_set.h`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4285`、`4288`、`4290`、`4292`、`4294`、`4298`、`4347`、`4350`、`4415`、`4418`、`4478`。下游：`map`、`4343`、`4374`、`4379`、`4387`、`string`、`utility`、`vector`。

### [`ExtensionInfo`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L92) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ExtensionInfo`；代表操作：`ExtensionInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L98)|`FieldType`|类型|4291|
|[`is_repeated`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L99)|`bool`|`ExtensionInfo` 的成员，承载 `bool`|4291|
|[`is_packed`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L100)|`bool`|`ExtensionInfo` 的成员，承载 `bool`|4291|
|[`descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L115)|`FieldDescriptor*`|`ExtensionInfo` 的成员，承载 `FieldDescriptor*`|4291|

### [`ExtensionInfo.EnumValidityCheck`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L102) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ExtensionInfo.EnumValidityCheck`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`func`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L103)|`EnumValidityFuncWithArg*`|`ExtensionInfo.EnumValidityCheck` 的成员，承载 `EnumValidityFuncWithArg*`|4291|
|[`arg`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L104)|`void*`|`ExtensionInfo.EnumValidityCheck` 的成员，承载 `void*`|4291|

### [`ExtensionInfo.匿名@107`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L107) · union_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ExtensionInfo.匿名@107`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`enum_validity_check`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L108)|`EnumValidityCheck`|`ExtensionInfo.匿名@107` 的成员，承载 `EnumValidityCheck`|4291|
|[`message_prototype`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L109)|`MessageLite*`|`ExtensionInfo.匿名@107` 的成员，承载 `MessageLite*`|4291|

### [`Extension`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L483) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Extension`；代表操作：`SerializeFieldWithCachedSizes`、`SerializeMessageSetItemWithCachedSizes`、`ByteSize`、`MessageSetItemByteSize`、`Clear`、`GetSize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L511)|`FieldType`|类型|4291|
|[`is_repeated`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L512)|`bool`|`Extension` 的成员，承载 `bool`|4291|
|[`is_cleared`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L520)|`bool`|`Extension` 的成员，承载 `bool`|4291|
|[`is_lazy`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L527)|`bool`|`Extension` 的成员，承载 `bool`|4291|
|[`is_packed`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L530)|`bool`|`Extension` 的成员，承载 `bool`|4291|
|[`cached_size`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L535)|`int`|`Extension` 的成员，承载 `int`|4291|
|[`descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L540)|`FieldDescriptor*`|`Extension` 的成员，承载 `FieldDescriptor*`|4291|
|[`InternalSerializeFieldWithCachedSizesToArray`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L546)|`uint8*`|`Extension` 的成员，承载 `uint8*`|4291|
|[`InternalSerializeMessageSetItemWithCachedSizesToArray`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L553)|`uint8*`|`Extension` 的成员，承载 `uint8*`|4291|

### [`Extension.匿名@486`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L486) · union_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Extension.匿名@486`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`int32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L487)|`int32`|`Extension.匿名@486` 的成员，承载 `int32`|4291|
|[`int64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L488)|`int64`|`Extension.匿名@486` 的成员，承载 `int64`|4291|
|[`uint32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L489)|`uint32`|`Extension.匿名@486` 的成员，承载 `uint32`|4291|
|[`uint64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L490)|`uint64`|`Extension.匿名@486` 的成员，承载 `uint64`|4291|
|[`float_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L491)|`float`|`Extension.匿名@486` 的成员，承载 `float`|4291|
|[`double_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L492)|`double`|`Extension.匿名@486` 的成员，承载 `double`|4291|
|[`bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L493)|`bool`|`Extension.匿名@486` 的成员，承载 `bool`|4291|
|[`enum_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L494)|`int`|`Extension.匿名@486` 的成员，承载 `int`|4291|
|[`string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L495)|`string*`|`Extension.匿名@486` 的成员，承载 `string*`|4291|
|[`message_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L496)|`MessageLite*`|`Extension.匿名@486` 的成员，承载 `MessageLite*`|4291|
|[`lazymessage_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L497)|`LazyMessageExtension*`|`Extension.匿名@486` 的成员，承载 `LazyMessageExtension*`|4291|
|[`repeated_int32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L499)|`RepeatedField <int32 >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <int32 >*`|4291|
|[`repeated_int64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L500)|`RepeatedField <int64 >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <int64 >*`|4291|
|[`repeated_uint32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L501)|`RepeatedField <uint32 >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <uint32 >*`|4291|
|[`repeated_uint64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L502)|`RepeatedField <uint64 >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <uint64 >*`|4291|
|[`repeated_float_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L503)|`RepeatedField <float >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <float >*`|4291|
|[`repeated_double_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L504)|`RepeatedField <double >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <double >*`|4291|
|[`repeated_bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L505)|`RepeatedField <bool >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <bool >*`|4291|
|[`repeated_enum_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L506)|`RepeatedField <int >*`|`Extension.匿名@486` 的成员，承载 `RepeatedField <int >*`|4291|
|[`repeated_string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L507)|`RepeatedPtrField<string >*`|`Extension.匿名@486` 的成员，承载 `RepeatedPtrField<string >*`|4291|
|[`repeated_message_value`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L508)|`RepeatedPtrField<MessageLite>*`|`Extension.匿名@486` 的成员，承载 `RepeatedPtrField<MessageLite>*`|4291|

### [`PrimitiveTypeTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L716) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `PrimitiveTypeTraits`；代表操作：`Get`、`Set`。

### [`RepeatedPrimitiveTypeTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L729) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPrimitiveTypeTraits`；代表操作：`Get`、`Set`、`Add`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`MutableRepeated`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L744)|`RepeatedField<Type>*`|`RepeatedPrimitiveTypeTraits` 的成员，承载 `RepeatedField<Type>*`|4291|
|[`GetDefaultRepeatedField`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L748)|`RepeatedFieldType*`|`RepeatedPrimitiveTypeTraits` 的成员，承载 `RepeatedFieldType*`|4291|

### [`EnumTypeTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L910) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumTypeTraits`；代表操作：`Get`、`Set`。

### [`RepeatedEnumTypeTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L928) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedEnumTypeTraits`；代表操作：`Get`、`Set`、`Add`、`MutableRepeated(int number, FieldType field_type, bool is_packed, ExtensionSet* set)`、`GetDefaultRepeatedField()`。

### [`MessageTypeTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L987) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MessageTypeTraits`；代表操作：`Get`、`Mutable`、`SetAllocated`、`UnsafeArenaSetAllocated`、`Release`、`UnsafeArenaRelease`。

### [`RepeatedMessageTypeTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L1029) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedMessageTypeTraits`；代表操作：`Get`、`Mutable`、`Add`、`MutableRepeated(int number, FieldType field_type, bool is_packed, ExtensionSet* set)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`GetDefaultRepeatedField`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L1067)|`RepeatedFieldType*`|`RepeatedMessageTypeTraits` 的成员，承载 `RepeatedFieldType*`|4291|

### [`ExtensionIdentifier`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L1113) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ExtensionIdentifier`；代表操作：`ExtensionIdentifier`、`number`、`default_value`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`number_`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L1126)|`int`|`ExtensionIdentifier` 的成员，承载 `int`|4291|
|[`default_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set.h#L1127)|`typename TypeTraits::ConstType`|`ExtensionIdentifier` 的成员，承载 `typename TypeTraits::ConstType`|4291|

## 4292 · [`samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`4276`、`4291`、`4306`、`4322`、`4332`、`4343`、`4473`、`4476`。

### [`MessageSetFieldSkipper`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc#L53) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MessageSetFieldSkipper`；基类 / 接口：`: public UnknownFieldSetFieldSkipper`；代表操作：`MessageSetFieldSkipper`、`~MessageSetFieldSkipper`、`SkipMessageSetField`。

### [`DescriptorPoolExtensionFinder`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc#L79) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DescriptorPoolExtensionFinder`；基类 / 接口：`: public ExtensionFinder`；代表操作：`DescriptorPoolExtensionFinder`、`~DescriptorPoolExtensionFinder`、`Find`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pool_`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc#L90)|`DescriptorPool*`|`DescriptorPoolExtensionFinder` 的成员，承载 `DescriptorPool*`|4292|
|[`factory_`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc#L91)|`MessageFactory*`|`DescriptorPoolExtensionFinder` 的成员，承载 `MessageFactory*`|4292|
|[`containing_type_`](../../../samples/Windows/proto/protobuf/google/protobuf/extension_set_heavy.cc#L92)|`Descriptor*`|`DescriptorPoolExtensionFinder` 的成员，承载 `Descriptor*`|4292|

## 4293 · [`samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4294`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`FieldMaskDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldMaskDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<FieldMask>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.pb.cc#L126) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4295 · [`samples/Windows/proto/protobuf/google/protobuf/field_mask.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`FieldMask`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.proto#L243) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldMask`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`paths`](../../../samples/Windows/proto/protobuf/google/protobuf/field_mask.proto#L245)|`repeated string#1`|`FieldMask` 的消息项，承载 `repeated string`|4295|

## 4297 · [`samples/Windows/proto/protobuf/google/protobuf/generated_enum_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_enum_util.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4296`、`4323`、`4338`。下游：`4408`。

### [`is_proto_enum`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_enum_util.h#L41) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum`；基类 / 接口：`: ::google::protobuf::internal::false_type`；代表操作：—。

## 4298 · [`samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4278`、`4291`、`4299`、`4303`、`4327`、`4343`、`4374`、`4379`、`set`。

### [`FieldNumberSorter`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L991) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldNumberSorter`；代表操作：`operator()`。

### [`AssignDescriptorsHelper`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L2249) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AssignDescriptorsHelper`；代表操作：`AssignDescriptorsHelper`、`AssignMessageDescriptor`、`AssignEnumDescriptor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`factory_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L2292)|`MessageFactory*`|`AssignDescriptorsHelper` 的成员，承载 `MessageFactory*`|4298|
|[`file_level_metadata_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L2293)|`Metadata*`|`AssignDescriptorsHelper` 的成员，承载 `Metadata*`|4298|
|[`file_level_enum_descriptors_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L2294)|`EnumDescriptor*`|`AssignDescriptorsHelper` 的成员，承载 `EnumDescriptor*`|4298|
|[`schemas_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L2295)|`Schema*`|`AssignDescriptorsHelper` 的成员，承载 `Schema*`|4298|
|[`default_instance_data_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L2296)|`Message*`|`AssignDescriptorsHelper` 的成员，承载 `Message*`|4298|
|[`offsets_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.cc#L2297)|`uint32*`|`AssignDescriptorsHelper` 的成员，承载 `uint32*`|4298|

## 4299 · [`samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4255`、`4257`、`4259`、`4265`、`4268`、`4277`、`4282`、`4285`、`4287`、`4293`、`4298`、`4324`、`4327`、`4346`、`4349`、`4414`、`4417`、`4477`。下游：`4296`、`4303`、`4332`、`4335`、`4372`、`4374`、`4421`、`string`、`vector`。

### [`ReflectionSchema`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L129) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ReflectionSchema`；代表操作：`GetObjectSize`、`GetFieldOffsetNonOneof`、`GetFieldOffset`、`GetOneofCaseOffset`、`HasHasbits`、`HasBitIndex`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`default_instance_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L211)|`Message*`|`ReflectionSchema` 的成员，承载 `Message*`|4299|
|[`offsets_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L212)|`uint32*`|`ReflectionSchema` 的成员，承载 `uint32*`|4299|
|[`has_bit_indices_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L213)|`uint32*`|`ReflectionSchema` 的成员，承载 `uint32*`|4299|
|[`has_bits_offset_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L214)|`int`|`ReflectionSchema` 的成员，承载 `int`|4299|
|[`metadata_offset_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L215)|`int`|`ReflectionSchema` 的成员，承载 `int`|4299|
|[`extensions_offset_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L216)|`int`|`ReflectionSchema` 的成员，承载 `int`|4299|
|[`oneof_case_offset_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L217)|`int`|`ReflectionSchema` 的成员，承载 `int`|4299|
|[`object_size_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L218)|`int`|`ReflectionSchema` 的成员，承载 `int`|4299|
|[`weak_field_map_offset_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L219)|`int`|`ReflectionSchema` 的成员，承载 `int`|4299|

### [`MigrationSchema`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L228) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MigrationSchema`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offsets_index`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L229)|`int32`|`MigrationSchema` 的成员，承载 `int32`|4299|
|[`has_bit_indices_index`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L230)|`int32`|`MigrationSchema` 的成员，承载 `int32`|4299|
|[`object_size`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_reflection.h#L231)|`int`|`MigrationSchema` 的成员，承载 `int`|4299|

## 4300 · [`samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`4301`、`4322`、`4336`、`4343`、`4411`、`4475`、`4476`。

### [`RepeatedMessageTypeHandler`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.cc#L182) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedMessageTypeHandler`；代表操作：`GetArena(Type* t)`、`GetMaybeArenaPointer(Type* t)`、`NewFromPrototype(const Type* prototype, Arena* arena = NULL)`、`Delete`。

### [`MergePartialFromCodedStreamHelper`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.cc#L241) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MergePartialFromCodedStreamHelper`；代表操作：`Add(RepeatedPtrFieldBase* field, const MessageLite* prototype)`。

## 4301 · [`samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4288`、`4294`、`4300`、`4347`、`4350`、`4415`、`4418`、`4478`。下游：`4334`。

### [`ParseTableField`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L82) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ParseTableField`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offset`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L83)|`uint32`|`ParseTableField` 的成员，承载 `uint32`|4301|
|[`has_bit_index`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L84)|`uint32`|`ParseTableField` 的成员，承载 `uint32`|4301|
|[`normal_wiretype`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L85)|`unsigned char`|`ParseTableField` 的成员，承载 `unsigned char`|4301|
|[`packed_wiretype`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L86)|`unsigned char`|`ParseTableField` 的成员，承载 `unsigned char`|4301|
|[`processing_type`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L90)|`unsigned char`|`ParseTableField` 的成员，承载 `unsigned char`|4301|
|[`tag_size`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L92)|`unsigned char`|`ParseTableField` 的成员，承载 `unsigned char`|4301|

### [`AuxillaryParseTableField`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L97) · union_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AuxillaryParseTableField`；代表操作：`AuxillaryParseTableField`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`enums`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L105)|`enum_aux`|`AuxillaryParseTableField` 的成员，承载 `enum_aux`|4301|
|[`messages`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L117)|`message_aux`|`AuxillaryParseTableField` 的成员，承载 `message_aux`|4301|
|[`strings`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L125)|`string_aux`|`AuxillaryParseTableField` 的成员，承载 `string_aux`|4301|

### [`AuxillaryParseTableField.enum_aux`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L101) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AuxillaryParseTableField.enum_aux`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`validator`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L102)|`EnumValidator`|`AuxillaryParseTableField.enum_aux` 的成员，承载 `EnumValidator`|4301|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L103)|`char*`|名称|4301|

### [`AuxillaryParseTableField.message_aux`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L107) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AuxillaryParseTableField.message_aux`；代表操作：`default_message() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`default_message_void`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L111)|`void*`|`AuxillaryParseTableField.message_aux` 的成员，承载 `void*`|4301|
|[`parse_table`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L115)|`ParseTable*`|`AuxillaryParseTableField.message_aux` 的成员，承载 `ParseTable*`|4301|

### [`AuxillaryParseTableField.string_aux`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L119) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AuxillaryParseTableField.string_aux`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`default_ptr`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L120)|`void*`|`AuxillaryParseTableField.string_aux` 的成员，承载 `void*`|4301|
|[`field_name`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L121)|`char*`|`AuxillaryParseTableField.string_aux` 的成员，承载 `char*`|4301|
|[`strict_utf8`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L122)|`bool`|`AuxillaryParseTableField.string_aux` 的成员，承载 `bool`|4301|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L123)|`char*`|名称|4301|

### [`ParseTable`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L140) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ParseTable`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fields`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L141)|`ParseTableField*`|`ParseTable` 的成员，承载 `ParseTableField*`|4301|
|[`aux`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L142)|`AuxillaryParseTableField*`|`ParseTable` 的成员，承载 `AuxillaryParseTableField*`|4301|
|[`max_field_number`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L143)|`int`|`ParseTable` 的成员，承载 `int`|4301|
|[`has_bits_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L147)|`int64`|`ParseTable` 的成员，承载 `int64`|4301|
|[`arena_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L148)|`int64`|`ParseTable` 的成员，承载 `int64`|4301|
|[`unknown_field_set`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_table_driven.h#L149)|`int`|`ParseTable` 的成员，承载 `int`|4301|

## 4303 · [`samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4256`、`4258`、`4260`、`4263`、`4266`、`4269`、`4275`、`4278`、`4283`、`4285`、`4288`、`4294`、`4298`、`4299`、`4302`、`4330`、`4331`、`4333`、`4334`、`4336`、`4343`、`4347`、`4350`、`4415`、`4418`、`4421`、`4478`。下游：`assert.h`、`climits`、`4304`、`4374`、`4379`、`4387`、`string`。

### [`ExplicitlyConstructed`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h#L126) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ExplicitlyConstructed`；代表操作：`DefaultConstruct`、`IsInitialized`、`Shutdown`、`get_mutable()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`union_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h#L156)|`union AlignedUnion { char space[sizeof(T)]; int64 align_to_int64; void* align_to_ptr; }`|`ExplicitlyConstructed` 的成员，承载 `union AlignedUnion { char space[sizeof(T)]; int64 align_to_int64; void* align_to_ptr; }`|4303|
|[`init_`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h#L157)|`bool`|`ExplicitlyConstructed` 的成员，承载 `bool`|4303|

### [`ExplicitlyConstructed.AlignedUnion`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h#L152) · union_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ExplicitlyConstructed.AlignedUnion`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`space`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h#L153)|`char`|`ExplicitlyConstructed.AlignedUnion` 的成员，承载 `char`|4303|
|[`align_to_int64`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h#L154)|`int64`|`ExplicitlyConstructed.AlignedUnion` 的成员，承载 `int64`|4303|
|[`align_to_ptr`](../../../samples/Windows/proto/protobuf/google/protobuf/generated_message_util.h#L155)|`void*`|`ExplicitlyConstructed.AlignedUnion` 的成员，承载 `void*`|4303|

## 4304 · [`samples/Windows/proto/protobuf/google/protobuf/has_bits.h`](../../../samples/Windows/proto/protobuf/google/protobuf/has_bits.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4303`。下游：`4374`。

### [`HasBits`](../../../samples/Windows/proto/protobuf/google/protobuf/has_bits.h#L41) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `HasBits`；代表操作：`HasBits`、`operator==`、`operator!=`、`empty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`has_bits_`](../../../samples/Windows/proto/protobuf/google/protobuf/has_bits.h#L68)|`::google::protobuf::uint32`|`HasBits` 的成员，承载 `::google::protobuf::uint32`|4304|

## 4312 · [`samples/Windows/proto/protobuf/google/protobuf/io/printer.h`](../../../samples/Windows/proto/protobuf/google/protobuf/io/printer.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / io。上游：`4311`、`4464`。下游：`map`、`4374`、`string`、`vector`。

### [`AnnotationProtoCollector`](../../../samples/Windows/proto/protobuf/google/protobuf/io/printer.h#L67) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / io · `AnnotationProtoCollector`；基类 / 接口：`: public AnnotationCollector`；代表操作：`AnnotationProtoCollector`、`AddAnnotation`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`annotation_proto_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/printer.h#L90)|`AnnotationProto*`|`AnnotationProtoCollector` 的成员，承载 `AnnotationProto*`|4312|

## 4315 · [`samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / io。上游：—。下游：`4314`、`4316`、`4318`、`4374`、`4379`、`4398`、`4402`、`4405`。

### [`CommentCollector`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L665) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / io · `CommentCollector`；代表操作：`CommentCollector`、`~CommentCollector`、`GetBufferForLineComment()`、`GetBufferForBlockComment()`、`ClearBuffer`、`Flush`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`prev_trailing_comments_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L739)|`string*`|`CommentCollector` 的成员，承载 `string*`|4315|
|[`detached_comments_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L740)|`std::vector<string>*`|`CommentCollector` 的成员，承载 `std::vector<string>*`|4315|
|[`next_leading_comments_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L741)|`string*`|`CommentCollector` 的成员，承载 `string*`|4315|
|[`comment_buffer_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L743)|`string`|`CommentCollector` 的成员，承载 `string`|4315|
|[`has_comment_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L747)|`bool`|`CommentCollector` 的成员，承载 `bool`|4315|
|[`is_line_comment_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L750)|`bool`|`CommentCollector` 的成员，承载 `bool`|4315|
|[`can_attach_to_prev_`](../../../samples/Windows/proto/protobuf/google/protobuf/io/tokenizer.cc#L754)|`bool`|`CommentCollector` 的成员，承载 `bool`|4315|

## 4323 · [`samples/Windows/proto/protobuf/google/protobuf/map.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4328`、`4329`、`4350`。下游：`iterator`、`limits`、`random`、`4272`、`4297`、`4330`、`4374`、`4376`、`set`、`utility`。

### [`MapPair`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L87) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapPair`；代表操作：`MapPair`、`~MapPair`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`first`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L106)|`Key`|`MapPair` 的成员，承载 `Key`|4323|
|[`second`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L107)|`T`|`MapPair` 的成员，承载 `T`|4323|

### [`Map`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L125) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map`；代表操作：`Map`、`~Map`、`Init`、`begin`、`end`、`cbegin`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`arena_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L1191)|`Arena*`|`Map` 的成员，承载 `Arena*`|4323|
|[`default_enum_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L1192)|`int`|`Map` 的成员，承载 `int`|4323|
|[`elements_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L1193)|`InnerMap*`|`Map` 的成员，承载 `InnerMap*`|4323|

### [`Map.MapAllocator`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L171) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.MapAllocator`；代表操作：`MapAllocator`、`allocate`、`deallocate`、`construct`、`destroy`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`arena_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L260)|`Arena*`|`Map.MapAllocator` 的成员，承载 `Arena*`|4323|

### [`Map.MapAllocator.rebind`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L232) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.MapAllocator.rebind`；代表操作：—。

### [`Map.KeyValuePair`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L267) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.KeyValuePair`；代表操作：`KeyValuePair`、`value() const`、`& value()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`k_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L277)|`Key`|`Map.KeyValuePair` 的成员，承载 `Key`|4323|
|[`v_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L278)|`value_type*`|`Map.KeyValuePair` 的成员，承载 `value_type*`|4323|

### [`Map.InnerMap`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L312) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.InnerMap`；基类 / 接口：`: private hasher`；代表操作：`InnerMap`、`~InnerMap`、`NodePtrFromKeyPtr(Key* k)`、`KeyPtrFromNodePtr(Node* node)`、`begin`、`end`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`num_elements_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L944)|`size_type`|`Map.InnerMap` 的成员，承载 `size_type`|4323|
|[`num_buckets_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L945)|`size_type`|`Map.InnerMap` 的成员，承载 `size_type`|4323|
|[`seed_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L946)|`size_type`|`Map.InnerMap` 的成员，承载 `size_type`|4323|
|[`index_of_first_non_null_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L947)|`size_type`|`Map.InnerMap` 的成员，承载 `size_type`|4323|
|[`table_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L948)|`void*`|`Map.InnerMap` 的成员，承载 `void*`|4323|
|[`alloc_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L949)|`Allocator`|`Map.InnerMap` 的成员，承载 `Allocator`|4323|

### [`Map.InnerMap.Node`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L338) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.InnerMap.Node`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kv`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L339)|`KeyValuePair`|`Map.InnerMap.Node` 的成员，承载 `KeyValuePair`|4323|
|[`next`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L340)|`Node*`|`Map.InnerMap.Node` 的成员，承载 `Node*`|4323|

### [`Map.InnerMap.KeyCompare`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L354) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.InnerMap.KeyCompare`；代表操作：`operator()`。

### [`Map.InnerMap.iterator_base`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L363) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.InnerMap.iterator_base`；代表操作：`iterator_base`、`SearchFrom`、`operator*`、`operator->`、`operator==`、`operator!=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`node_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L484)|`Node*`|`Map.InnerMap.iterator_base` 的成员，承载 `Node*`|4323|
|[`m_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L485)|`InnerMap*`|`Map.InnerMap.iterator_base` 的成员，承载 `InnerMap*`|4323|
|[`bucket_index_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L486)|`size_type`|`Map.InnerMap.iterator_base` 的成员，承载 `size_type`|4323|

### [`Map.const_iterator`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L955) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.const_iterator`；基类 / 接口：`: public std::iterator<std::forward_iterator_tag, value_type, ptrdiff_t, const value_type*, const value_type&>`；代表操作：`const_iterator`、`operator*`、`operator->`、`operator++`、`operator==`、`operator!=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`it_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L983)|`InnerIt`|`Map.const_iterator` 的成员，承载 `InnerIt`|4323|

### [`Map.iterator`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L986) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Map.iterator`；基类 / 接口：`: public std::iterator<std::forward_iterator_tag, value_type>`；代表操作：`iterator`、`operator*`、`operator->`、`operator++`、`() const`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`it_`](../../../samples/Windows/proto/protobuf/google/protobuf/map.h#L1017)|`InnerIt`|`Map.iterator` 的成员，承载 `InnerIt`|4323|

## 4324 · [`samples/Windows/proto/protobuf/google/protobuf/map_entry.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4327`。下游：`4299`、`4325`、`4330`、`4335`、`4341`、`4421`、`4476`。

### [`MapEntry`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry.h#L86) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapEntry`；基类 / 接口：`: public MapEntryImpl<Derived, Message, Key, Value, kKeyFieldType, kValueFieldType, default_enum_value>`；代表操作：`CreateReflection(const Descriptor* descriptor, const Derived* entry)`、`MapEntry`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offsets_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry.h#L121)|`uint32`|`MapEntry` 的成员，承载 `uint32`|4324|
|[`has_bits_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry.h#L122)|`uint32`|`MapEntry` 的成员，承载 `uint32`|4324|
|[`_internal_metadata_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry.h#L123)|`InternalMetadataWithArena`|`MapEntry` 的成员，承载 `InternalMetadataWithArena`|4324|

## 4325 · [`samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4324`、`4329`。下游：`assert.h`、`4272`、`4330`、`4476`。

### [`MoveHelper`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L61) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MoveHelper`；代表操作：`Move`。

### [`MoveHelper<true, is_message, is_stringlike, T>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L66) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MoveHelper<true, is_message, is_stringlike, T>`；代表操作：`Move`。

### [`MoveHelper<false, true, is_stringlike, T>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L74) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MoveHelper<false, true, is_stringlike, T>`；代表操作：`Move`。

### [`MoveHelper<false, false, true, T>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L79) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MoveHelper<false, false, true, T>`；代表操作：`Move`。

### [`MapEntryImpl`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L95) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapEntryImpl`；基类 / 接口：`: public Base`；代表操作：`MapEntryImpl`、`~MapEntryImpl`、`mutable_key()`、`mutable_value()`、`GetTypeName`、`CheckTypeAndMergeFrom`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kKeyFieldNumber`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L114)|`int`|`MapEntryImpl` 的成员，承载 `int`|4325|
|[`kValueFieldNumber`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L115)|`int`|`MapEntryImpl` 的成员，承载 `int`|4325|
|[`kKeyTag`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L118)|`uint8`|`MapEntryImpl` 的成员，承载 `uint8`|4325|
|[`kValueTag`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L120)|`uint8`|`MapEntryImpl` 的成员，承载 `uint8`|4325|
|[`kTagSize`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L122)|`size_t`|`MapEntryImpl` 的成员，承载 `size_t`|4325|
|[`kEntryKeyFieldType`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L130)|`WireFormatLite::FieldType`|`MapEntryImpl` 的成员，承载 `WireFormatLite::FieldType`|4325|
|[`kKeyFieldType`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L130)|`WireFormatLite::FieldType`|`MapEntryImpl` 的成员，承载 `WireFormatLite::FieldType`|4325|
|[`kEntryValueFieldType`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L131)|`WireFormatLite::FieldType`|`MapEntryImpl` 的成员，承载 `WireFormatLite::FieldType`|4325|
|[`kValueFieldType`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L131)|`WireFormatLite::FieldType`|`MapEntryImpl` 的成员，承载 `WireFormatLite::FieldType`|4325|
|[`kEntryDefaultEnumValue`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L132)|`int`|`MapEntryImpl` 的成员，承载 `int`|4325|
|[`default_enum_value`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L132)|`int`|`MapEntryImpl` 的成员，承载 `int`|4325|
|[`default_instance_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L518)|`MapEntryImpl*`|`MapEntryImpl` 的成员，承载 `MapEntryImpl*`|4325|
|[`key_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L520)|`KeyOnMemory`|`MapEntryImpl` 的成员，承载 `KeyOnMemory`|4325|
|[`value_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L521)|`ValueOnMemory`|`MapEntryImpl` 的成员，承载 `ValueOnMemory`|4325|
|[`arena_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L522)|`Arena*`|`MapEntryImpl` 的成员，承载 `Arena*`|4325|
|[`_has_bits_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L523)|`uint32`|`MapEntryImpl` 的成员，承载 `uint32`|4325|

### [`MapEntryImpl.Parser`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L340) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapEntryImpl.Parser`；代表操作：`Parser`、`MergePartialFromCodedStream`、`UseKeyAndValueFromEntry`、`ReadBeyondKeyValuePair`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mf_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L433)|`MapField*`|`MapEntryImpl.Parser` 的成员，承载 `MapField*`|4325|
|[`map_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L434)|`Map*`|`MapEntryImpl.Parser` 的成员，承载 `Map*`|4325|
|[`key_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L435)|`Key`|`MapEntryImpl.Parser` 的成员，承载 `Key`|4325|
|[`value_ptr_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L436)|`Value*`|`MapEntryImpl.Parser` 的成员，承载 `Value*`|4325|
|[`entry_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L439)|`google::protobuf::scoped_ptr<MapEntryImpl>`|`MapEntryImpl.Parser` 的成员，承载 `google::protobuf::scoped_ptr<MapEntryImpl>`|4325|

### [`MapEntryImpl.MapEntryWrapper`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L461) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapEntryImpl.MapEntryWrapper`；基类 / 接口：`: public Derived`；代表操作：`MapEntryWrapper`。

### [`MapEntryImpl.MapEnumEntryWrapper`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L491) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapEntryImpl.MapEnumEntryWrapper`；基类 / 接口：`: public Derived`；代表操作：`MapEnumEntryWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L508)|`ValueMapEntryAccessorType`|`MapEntryImpl.MapEnumEntryWrapper` 的成员，承载 `ValueMapEntryAccessorType`|4325|

### [`MapEntryLite`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L540) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapEntryLite`；基类 / 接口：`: public MapEntryImpl<MapEntryLite<Key, Value, kKeyFieldType, kValueFieldType, default_enum_value>, Messa`；代表操作：`MapEntryLite`、`MergeFrom`。

### [`SortItem`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L563) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SortItem`；代表操作：`SortItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`first`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L567)|`Key`|`SortItem` 的成员，承载 `Key`|4325|
|[`second`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L568)|`PtrToKeyValuePair`|`SortItem` 的成员，承载 `PtrToKeyValuePair`|4325|

### [`CompareByFirstField`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L571) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `CompareByFirstField`；代表操作：`operator()`。

### [`CompareByDerefFirst`](../../../samples/Windows/proto/protobuf/google/protobuf/map_entry_lite.h#L577) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `CompareByDerefFirst`；代表操作：`operator()`。

## 4327 · [`samples/Windows/proto/protobuf/google/protobuf/map_field.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4285`、`4298`、`4326`、`4328`、`4331`、`4339`、`4340`、`4472`。下游：`4272`、`4276`、`4299`、`4324`、`4329`、`4330`、`4332`、`4343`、`4353`、`4374`、`4385`、`4421`。

### [`TypeDefinedMapFieldBase`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.h#L178) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TypeDefinedMapFieldBase`；基类 / 接口：`: public MapFieldBase`；代表操作：`TypeDefinedMapFieldBase`、`~TypeDefinedMapFieldBase`、`MapBegin`、`MapEnd`、`EqualIterator`、`InitializeIterator`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`MutableMap`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.h#L188)|`Map<Key, T>*`|`TypeDefinedMapFieldBase` 的成员，承载 `Map<Key, T>*`|4327|

### [`MapField`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.h#L210) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapField`；基类 / 接口：`: public TypeDefinedMapFieldBase<Key, T>`；代表操作：`MapField`、`ContainsMapKey`、`InsertOrLookupMapValue`、`DeleteMapValue`、`MutableMap()`、`size`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kIsValueEnum`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.h#L230)|`bool`|`MapField` 的成员，承载 `bool`|4327|
|[`impl_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field.h#L276)|`MapFieldLiteType`|`MapField` 的成员，承载 `MapFieldLiteType`|4327|

## 4329 · [`samples/Windows/proto/protobuf/google/protobuf/map_field_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field_lite.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4327`。下游：`4323`、`4325`。

### [`MapFieldLite`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field_lite.h#L47) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapFieldLite`；代表操作：`MapFieldLite`、`MutableMap()`、`size`、`Clear`、`MergeFrom`、`Swap`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`arena_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field_lite.h#L101)|`Arena*`|`MapFieldLite` 的成员，承载 `Arena*`|4329|
|[`map_`](../../../samples/Windows/proto/protobuf/google/protobuf/map_field_lite.h#L102)|`Map<Key, T>`|`MapFieldLite` 的成员，承载 `Map<Key, T>`|4329|

## 4330 · [`samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4285`、`4323`、`4324`、`4325`、`4327`、`4328`。下游：`4272`、`4303`、`4476`。

### [`MapIf<true, TrueType, FalseType>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L48) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapIf<true, TrueType, FalseType>`；代表操作：—。

### [`MapIf<false, TrueType, FalseType>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L53) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapIf<false, TrueType, FalseType>`；代表操作：—。

### [`MapValueInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L60) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapValueInitializer`；代表操作：`Initialize`。

### [`MapValueInitializer<true, Type>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L66) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapValueInitializer<true, Type>`；代表操作：`Initialize`。

### [`MapValueInitializer<false, Type>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L74) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapValueInitializer<false, Type>`；代表操作：`Initialize`。

### [`MapArenaMessageCreator`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L80) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapArenaMessageCreator`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CreateMessage`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L84)|`Type*`|`MapArenaMessageCreator` 的成员，承载 `Type*`|4330|

### [`MapArenaMessageCreator<Type, true>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L87) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapArenaMessageCreator<Type, true>`；代表操作：`CreateMessage(Arena* arena)`。

### [`MapArenaMessageCreator<Type, false>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L94) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapArenaMessageCreator<Type, false>`；代表操作：`CreateMessage(Arena* arena)`。

### [`MapWireFieldTypeTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L103) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapWireFieldTypeTraits`；代表操作：—。

### [`MapTypeHandler`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L138) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapTypeHandler`；代表操作：—。

### [`MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L141) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>`；代表操作：`ByteSize`、`GetCachedSize`、`Read`、`Write`、`DeleteNoArena`、`Merge`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kWireType`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L151)|`WireFormatLite::WireType`|`MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>` 的成员，承载 `WireFormatLite::WireType`|4330|
|[`kIsMessage`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L154)|`bool`|`MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>` 的成员，承载 `bool`|4330|
|[`kIsEnum`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L157)|`bool`|`MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>` 的成员，承载 `bool`|4330|
|[`InternalWriteToArray`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L167)|`uint8*`|`MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>` 的成员，承载 `uint8*`|4330|
|[`WriteToArray`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L170)|`uint8*`|`MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>` 的成员，承载 `uint8*`|4330|
|[`EnsureMutable`](../../../samples/Windows/proto/protobuf/google/protobuf/map_type_handler.h#L186)|`Type*`|`MapTypeHandler<WireFormatLite::TYPE_MESSAGE, Type>` 的成员，承载 `Type*`|4330|

## 4331 · [`samples/Windows/proto/protobuf/google/protobuf/message.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`iostream`、`4276`、`4278`、`4303`、`4306`、`4320`、`4327`、`4332`、`4339`、`4341`、`4374`、`4376`、`4379`、`4381`、`4385`、`4387`、`4392`、`4398`、`4405`、`4473`、`stack`。

### [`GeneratedMessageFactory`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc#L251) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `GeneratedMessageFactory`；基类 / 接口：`: public MessageFactory`；代表操作：`GeneratedMessageFactory`、`~GeneratedMessageFactory`、`RegisterFile`、`RegisterType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`singleton`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc#L256)|`GeneratedMessageFactory*`|`GeneratedMessageFactory` 的成员，承载 `GeneratedMessageFactory*`|4331|
|[`GetPrototype`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc#L263)|`Message*`|`GeneratedMessageFactory` 的成员，承载 `Message*`|4331|
|[`file_map_`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc#L268)|`hash_map<const char*, RegistrationFunc*, hash<const char*>, streq>`|`GeneratedMessageFactory` 的成员，承载 `hash_map<const char*, RegistrationFunc*, hash<const char*>, streq>`|4331|
|[`mutex_`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc#L270)|`Mutex`|`GeneratedMessageFactory` 的成员，承载 `Mutex`|4331|
|[`type_map_`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc#L272)|`hash_map<const Descriptor*, const Message*>`|`GeneratedMessageFactory` 的成员，承载 `hash_map<const Descriptor*, const Message*>`|4331|

### [`ShutdownRepeatedFieldRegister`](../../../samples/Windows/proto/protobuf/google/protobuf/message.cc#L443) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ShutdownRepeatedFieldRegister`；代表操作：`ShutdownRepeatedFieldRegister`。

## 4332 · [`samples/Windows/proto/protobuf/google/protobuf/message.h`](../../../samples/Windows/proto/protobuf/google/protobuf/message.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4256`、`4258`、`4260`、`4264`、`4266`、`4269`、`4278`、`4283`、`4286`、`4288`、`4292`、`4294`、`4299`、`4327`、`4331`、`4338`、`4341`、`4347`、`4350`、`4413`、`4415`、`4418`、`4424`、`4463`、`4465`、`4473`、`4478`。下游：`iosfwd`、`4272`、`4276`、`4334`、`4374`、`4411`、`string`、`vector`。

### [`Metadata`](../../../samples/Windows/proto/protobuf/google/protobuf/message.h#L171) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Metadata`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`descriptor`](../../../samples/Windows/proto/protobuf/google/protobuf/message.h#L172)|`Descriptor*`|`Metadata` 的成员，承载 `Descriptor*`|4332|
|[`reflection`](../../../samples/Windows/proto/protobuf/google/protobuf/message.h#L173)|`Reflection*`|`Metadata` 的成员，承载 `Reflection*`|4332|

## 4335 · [`samples/Windows/proto/protobuf/google/protobuf/metadata.h`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4288`、`4294`、`4299`、`4324`、`4347`、`4350`、`4415`、`4418`、`4420`、`4478`。下游：`4336`、`4421`。

### [`InternalMetadataWithArena`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata.h#L48) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `InternalMetadataWithArena`；基类 / 接口：`: public InternalMetadataWithArenaBase<UnknownFieldSet, InternalMetadataWithArena>`；代表操作：`InternalMetadataWithArena`、`DoSwap`、`DoMergeFrom`、`DoClear`。

## 4336 · [`samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4300`、`4335`。下游：`4272`、`4303`、`4374`。

### [`InternalMetadataWithArenaBase`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L53) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `InternalMetadataWithArenaBase`；代表操作：`InternalMetadataWithArenaBase`、`~InternalMetadataWithArenaBase`、`mutable_unknown_fields()`、`arena() const`、`have_unknown_fields`、`Swap`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr_`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L122)|`void*`|`InternalMetadataWithArenaBase` 的成员，承载 `void*`|4336|
|[`kPtrTagMask`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L131)|`intptr_t`|`InternalMetadataWithArenaBase` 的成员，承载 `intptr_t`|4336|
|[`kPtrValueMask`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L132)|`intptr_t`|`InternalMetadataWithArenaBase` 的成员，承载 `intptr_t`|4336|

### [`InternalMetadataWithArenaBase.Container`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L145) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `InternalMetadataWithArenaBase.Container`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`unknown_fields`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L146)|`T`|`InternalMetadataWithArenaBase.Container` 的成员，承载 `T`|4336|
|[`arena`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L147)|`Arena*`|`InternalMetadataWithArenaBase.Container` 的成员，承载 `Arena*`|4336|

### [`InternalMetadataWithArenaLite`](../../../samples/Windows/proto/protobuf/google/protobuf/metadata_lite.h#L163) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `InternalMetadataWithArenaLite`；基类 / 接口：`: public InternalMetadataWithArenaBase<string, InternalMetadataWithArenaLite>`；代表操作：`InternalMetadataWithArenaLite`、`DoSwap`、`DoMergeFrom`、`DoClear`。

## 4338 · [`samples/Windows/proto/protobuf/google/protobuf/reflection.h`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4339`。下游：`memory`、`4297`、`4332`、`4391`。

### [`RepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L65) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>`；代表操作：`empty`、`size`、`Get`、`begin`、`end`、`RepeatedFieldRef`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L108)|`void*`|`RepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `void*`|4338|
|[`accessor_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L109)|`AccessorType*`|`RepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `AccessorType*`|4338|

### [`MutableRepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L114) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MutableRepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>`；代表操作：`empty`、`size`、`Get`、`Set`、`Add`、`RemoveLast`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L173)|`void*`|`MutableRepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `void*`|4338|
|[`accessor_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L174)|`AccessorType*`|`MutableRepeatedFieldRef< T, typename internal::enable_if<!internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `AccessorType*`|4338|

### [`RepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L179) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>`；代表操作：`empty`、`size`、`NewMessage() const`、`begin`、`end`、`RepeatedFieldRef`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L240)|`void*`|`RepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `void*`|4338|
|[`accessor_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L241)|`AccessorType*`|`RepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `AccessorType*`|4338|
|[`default_instance_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L242)|`Message*`|`RepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `Message*`|4338|

### [`MutableRepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L247) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MutableRepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>`；代表操作：`empty`、`size`、`NewMessage() const`、`Set`、`Add`、`RemoveLast`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L315)|`void*`|`MutableRepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `void*`|4338|
|[`accessor_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L316)|`AccessorType*`|`MutableRepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `AccessorType*`|4338|
|[`default_instance_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L317)|`Message*`|`MutableRepeatedFieldRef< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `Message*`|4338|

### [`RepeatedFieldRefIterator`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L435) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedFieldRefIterator`；基类 / 接口：`: public std::iterator<std::forward_iterator_tag, T>`；代表操作：`RepeatedFieldRefIterator`、`~RepeatedFieldRefIterator`、`operator++`、`operator*`、`operator->`、`operator!=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L508)|`void*`|`RepeatedFieldRefIterator` 的成员，承载 `void*`|4338|
|[`accessor_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L509)|`RepeatedFieldAccessor*`|`RepeatedFieldRefIterator` 的成员，承载 `RepeatedFieldAccessor*`|4338|
|[`iterator_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L510)|`void*`|`RepeatedFieldRefIterator` 的成员，承载 `void*`|4338|
|[`scratch_space_`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L511)|`google::protobuf::scoped_ptr<AccessorValueType>`|`RepeatedFieldRefIterator` 的成员，承载 `google::protobuf::scoped_ptr<AccessorValueType>`|4338|

### [`PrimitiveTraits`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L518) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `PrimitiveTraits`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`is_primitive`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L519)|`bool`|`PrimitiveTraits` 的成员，承载 `bool`|4338|

### [`RefTypeTraits< T, typename internal::enable_if<PrimitiveTraits<T>::is_primitive>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L537) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RefTypeTraits< T, typename internal::enable_if<PrimitiveTraits<T>::is_primitive>::type>`；代表操作：`GetMessageFieldDescriptor()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cpp_type`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L544)|`FieldDescriptor::CppType`|`RefTypeTraits< T, typename internal::enable_if<PrimitiveTraits<T>::is_primitive>::type>` 的成员，承载 `FieldDescriptor::CppType`|4338|

### [`RefTypeTraits< T, typename internal::enable_if<is_proto_enum<T>::value>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L552) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RefTypeTraits< T, typename internal::enable_if<is_proto_enum<T>::value>::type>`；代表操作：`GetMessageFieldDescriptor()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cpp_type`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L560)|`FieldDescriptor::CppType`|`RefTypeTraits< T, typename internal::enable_if<is_proto_enum<T>::value>::type>` 的成员，承载 `FieldDescriptor::CppType`|4338|

### [`RefTypeTraits< T, typename internal::enable_if< ::google::protobuf::internal::is_same<string, T>::value>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L568) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RefTypeTraits< T, typename internal::enable_if< ::google::protobuf::internal::is_same<string, T>::value>::type>`；代表操作：`GetMessageFieldDescriptor()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cpp_type`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L575)|`FieldDescriptor::CppType`|`RefTypeTraits< T, typename internal::enable_if< ::google::protobuf::internal::is_same<string, T>::value>::type>` 的成员，承载 `FieldDescriptor::CppType`|4338|

### [`MessageDescriptorGetter`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L583) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MessageDescriptorGetter`；代表操作：`get()`。

### [`MessageDescriptorGetter<Message>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L589) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MessageDescriptorGetter<Message>`；代表操作：`get()`。

### [`RefTypeTraits< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L596) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RefTypeTraits< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>`；代表操作：`GetMessageFieldDescriptor()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cpp_type`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection.h#L603)|`FieldDescriptor::CppType`|`RefTypeTraits< T, typename internal::enable_if<internal::is_base_of<Message, T>::value>::type>` 的成员，承载 `FieldDescriptor::CppType`|4338|

## 4339 · [`samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4331`。下游：`4327`、`4338`、`4343`。

### [`RandomAccessRepeatedFieldAccessor`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L44) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RandomAccessRepeatedFieldAccessor`；基类 / 接口：`: public RepeatedFieldAccessor`；代表操作：`~RandomAccessRepeatedFieldAccessor`、`BeginIterator(const Field* data) const`、`EndIterator(const Field* data) const`、`CopyIterator(const Field* data, const Iterator* iterator) const`、`AdvanceIterator(const Field* data, Iterator* iterator) const`、`EqualsIterator`。

### [`RepeatedFieldWrapper`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L88) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedFieldWrapper`；基类 / 接口：`: public RandomAccessRepeatedFieldAccessor`；代表操作：`RepeatedFieldWrapper`、`~RepeatedFieldWrapper`、`IsEmpty`、`Size`、`Get(const Field* data, int index, Value* scratch_space) const`、`Clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ConvertFromT`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L136)|`Value*`|`RepeatedFieldWrapper` 的成员，承载 `Value*`|4339|

### [`RepeatedPtrFieldWrapper`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L143) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrFieldWrapper`；基类 / 接口：`: public RandomAccessRepeatedFieldAccessor`；代表操作：`RepeatedPtrFieldWrapper`、`~RepeatedPtrFieldWrapper`、`IsEmpty`、`Size`、`Get(const Field* data, int index, Value* scratch_space) const`、`Clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`New`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L188)|`T*`|`RepeatedPtrFieldWrapper` 的成员，承载 `T*`|4339|
|[`ConvertFromT`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L199)|`Value*`|`RepeatedPtrFieldWrapper` 的成员，承载 `Value*`|4339|

### [`MapFieldAccessor`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L205) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapFieldAccessor`；基类 / 接口：`: public RandomAccessRepeatedFieldAccessor`；代表操作：`MapFieldAccessor`、`~MapFieldAccessor`、`IsEmpty`、`Size`、`Get(const Field* data, int index, Value* scratch_space) const`、`Clear`。

### [`RepeatedFieldPrimitiveAccessor`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L272) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedFieldPrimitiveAccessor`；基类 / 接口：`: public RepeatedFieldWrapper<T>`；代表操作：`RepeatedFieldPrimitiveAccessor`、`~RepeatedFieldPrimitiveAccessor`、`Swap`、`ConvertToT`、`ConvertFromT(const T& value, Value* scratch_space) const`。

### [`RepeatedPtrFieldStringAccessor`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L303) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrFieldStringAccessor`；基类 / 接口：`: public RepeatedPtrFieldWrapper<string>`；代表操作：`RepeatedPtrFieldStringAccessor`、`~RepeatedPtrFieldStringAccessor`、`Swap`、`New(const Value*) const`、`ConvertToT`、`ConvertFromT(const string& value, Value* scratch_space) const`。

### [`RepeatedPtrFieldMessageAccessor`](../../../samples/Windows/proto/protobuf/google/protobuf/reflection_internal.h#L346) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrFieldMessageAccessor`；基类 / 接口：`: public RepeatedPtrFieldWrapper<Message>`；代表操作：`RepeatedPtrFieldMessageAccessor`、`~RepeatedPtrFieldMessageAccessor`、`Swap`、`New(const Value* value) const`、`ConvertToT`、`ConvertFromT(const Message& value, Value* scratch_space) const`。

## 4343 · [`samples/Windows/proto/protobuf/google/protobuf/repeated_field.h`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4256`、`4258`、`4260`、`4266`、`4269`、`4278`、`4283`、`4285`、`4286`、`4288`、`4290`、`4291`、`4292`、`4294`、`4298`、`4300`、`4327`、`4333`、`4339`、`4342`、`4347`、`4350`、`4412`、`4415`、`4418`、`4460`、`4475`、`4476`、`4478`。下游：`algorithm`、`iterator`、`limits`、`4272`、`4303`、`4334`、`4372`、`4374`、`4379`、`4411`、`string`。

### [`ElementCopier`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L340) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ElementCopier`；代表操作：`operator()`。

### [`TypeImplementsMergeBehaviorProbeForMergeFrom`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L354) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TypeImplementsMergeBehaviorProbeForMergeFrom`；代表操作：`Check`。

### [`TypeImplementsMergeBehavior`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L379) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TypeImplementsMergeBehavior`；基类 / 接口：`: TypeImplementsMergeBehaviorProbeForMergeFrom<T>`；代表操作：—。

### [`TypeImplementsMergeBehavior< ::std::string>`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L384) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TypeImplementsMergeBehavior< ::std::string>`；代表操作：—。

### [`GenericTypeHandler`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L604) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `GenericTypeHandler`；代表操作：`New(Arena* arena)`、`Delete`、`GetArena(GenericType* value)`、`GetMaybeArenaPointer(GenericType* value)`、`Clear`、`Merge`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Moveable`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L608)|`bool`|`GenericTypeHandler` 的成员，承载 `bool`|4343|
|[`NewFromPrototype`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L615)|`GenericType*`|`GenericTypeHandler` 的成员，承载 `GenericType*`|4343|

### [`StringTypeHandler`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L718) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StringTypeHandler`；代表操作：`New(Arena* arena)`、`New(Arena* arena, string&& value)`、`NewFromPrototype(const string*, ::google::protobuf::Arena* arena)`、`GetArena(string*)`、`GetMaybeArenaPointer(string* /* value */)`、`Delete`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Moveable`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L722)|`bool`|`StringTypeHandler` 的成员，承载 `bool`|4343|

### [`ElementCopier<Element, true>`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L1400) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ElementCopier<Element, true>`；代表操作：`operator()`。

### [`RepeatedPtrField<Element>::TypeHandler`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L1857) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrField<Element>::TypeHandler`；基类 / 接口：`: public internal::GenericTypeHandler<Element>`；代表操作：—。

### [`RepeatedPtrField<string>::TypeHandler`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L1862) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrField<string>::TypeHandler`；基类 / 接口：`: public internal::StringTypeHandler`；代表操作：—。

### [`RepeatedPtrIterator`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2163) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrIterator`；基类 / 接口：`: public std::iterator< std::random_access_iterator_tag, Element>`；代表操作：`RepeatedPtrIterator`、`operator*`、`operator->`、`operator++`、`operator--`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`it_`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2248)|`void*`|`RepeatedPtrIterator` 的成员，承载 `void*`|4343|

### [`RepeatedPtrOverPtrsIterator`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2259) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrOverPtrsIterator`；基类 / 接口：`: public std::iterator<std::random_access_iterator_tag, Element>`；代表操作：`RepeatedPtrOverPtrsIterator`、`operator*`、`operator->`、`operator++`、`operator--`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`it_`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2331)|`VoidPtr*`|`RepeatedPtrOverPtrsIterator` 的成员，承载 `VoidPtr*`|4343|

### [`RepeatedFieldBackInsertIterator`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2410) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedFieldBackInsertIterator`；基类 / 接口：`: public std::iterator<std::output_iterator_tag, T>`；代表操作：`RepeatedFieldBackInsertIterator`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`field_`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2432)|`RepeatedField<T>*`|`RepeatedFieldBackInsertIterator` 的成员，承载 `RepeatedField<T>*`|4343|

### [`RepeatedPtrFieldBackInsertIterator`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2436) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `RepeatedPtrFieldBackInsertIterator`；基类 / 接口：`: public std::iterator<std::output_iterator_tag, T>`；代表操作：`RepeatedPtrFieldBackInsertIterator`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`field_`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2463)|`RepeatedPtrField<T>*`|`RepeatedPtrFieldBackInsertIterator` 的成员，承载 `RepeatedPtrField<T>*`|4343|

### [`AllocatedRepeatedPtrFieldBackInsertIterator`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2468) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `AllocatedRepeatedPtrFieldBackInsertIterator`；基类 / 接口：`: public std::iterator<std::output_iterator_tag, T>`；代表操作：`AllocatedRepeatedPtrFieldBackInsertIterator`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`field_`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2492)|`RepeatedPtrField<T>*`|`AllocatedRepeatedPtrFieldBackInsertIterator` 的成员，承载 `RepeatedPtrField<T>*`|4343|

### [`UnsafeArenaAllocatedRepeatedPtrFieldBackInsertIterator`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2498) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UnsafeArenaAllocatedRepeatedPtrFieldBackInsertIterator`；基类 / 接口：`: public std::iterator<std::output_iterator_tag, T>`；代表操作：`UnsafeArenaAllocatedRepeatedPtrFieldBackInsertIterator`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`field_`](../../../samples/Windows/proto/protobuf/google/protobuf/repeated_field.h#L2522)|`::google::protobuf::RepeatedPtrField<T>*`|`UnsafeArenaAllocatedRepeatedPtrFieldBackInsertIterator` 的成员，承载 `::google::protobuf::RepeatedPtrField<T>*`|4343|

## 4346 · [`samples/Windows/proto/protobuf/google/protobuf/source_context.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4299`、`4306`、`4341`、`4347`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`SourceContextDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SourceContextDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<SourceContext>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.pb.cc#L127) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4348 · [`samples/Windows/proto/protobuf/google/protobuf/source_context.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`SourceContext`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.proto#L44) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `SourceContext`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file_name`](../../../samples/Windows/proto/protobuf/google/protobuf/source_context.proto#L47)|`string#1`|`SourceContext` 的消息项，承载 `string`|4348|

## 4349 · [`samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4299`、`4306`、`4341`、`4350`、`4374`、`4387`、`4389`、`4473`、`4476`。

### [`Struct_FieldsEntryDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Struct_FieldsEntryDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Struct::Struct_FieldsEntry>`；代表操作：—。

### [`StructDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L24) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StructDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Struct>`；代表操作：—。

### [`ValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L26) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Value>`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`null_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L28)|`int`|`ValueDefaultTypeInternal` 的成员，承载 `int`|4349|
|[`number_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L29)|`double`|`ValueDefaultTypeInternal` 的成员，承载 `double`|4349|
|[`string_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L30)|`::google::protobuf::internal::ArenaStringPtr`|`ValueDefaultTypeInternal` 的成员，承载 `::google::protobuf::internal::ArenaStringPtr`|4349|
|[`bool_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L31)|`bool`|`ValueDefaultTypeInternal` 的成员，承载 `bool`|4349|
|[`struct_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L32)|`::google::protobuf::Struct*`|`ValueDefaultTypeInternal` 的成员，承载 `::google::protobuf::Struct*`|4349|
|[`list_value_`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L33)|`::google::protobuf::ListValue*`|`ValueDefaultTypeInternal` 的成员，承载 `::google::protobuf::ListValue*`|4349|

### [`ListValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L35) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ListValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<ListValue>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.cc#L197) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4350 · [`samples/Windows/proto/protobuf/google/protobuf/struct.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4349`、`4429`。下游：`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4323`、`4328`、`4332`、`4335`、`4343`、`4374`、`4421`、`string`。

### [`is_proto_enum< ::google::protobuf::NullValue>`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.pb.h#L984) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::NullValue>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

## 4351 · [`samples/Windows/proto/protobuf/google/protobuf/struct.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`Struct`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L52) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Struct`；代表操作：—。

### [`Value`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L63) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`null_value`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L67)|`NullValue#1`|`Value` 的消息项，承载 `NullValue`|4351|
|[`number_value`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L69)|`double#2`|`Value` 的消息项，承载 `double`|4351|
|[`string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L71)|`string#3`|`Value` 的消息项，承载 `string`|4351|
|[`bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L73)|`bool#4`|`Value` 的消息项，承载 `bool`|4351|
|[`struct_value`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L75)|`Struct#5`|`Value` 的消息项，承载 `Struct`|4351|
|[`list_value`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L77)|`ListValue#6`|`Value` 的消息项，承载 `ListValue`|4351|

### [`ListValue`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L93) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `ListValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`values`](../../../samples/Windows/proto/protobuf/google/protobuf/struct.proto#L95)|`repeated Value#1`|`ListValue` 的消息项，承载 `repeated Value`|4351|

## 4352 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/atomic_sequence_num.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomic_sequence_num.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4272`。下游：`4353`。

### [`SequenceNumber`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomic_sequence_num.h#L39) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `SequenceNumber`；代表操作：`SequenceNumber`、`GetNext`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`word_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomic_sequence_num.h#L47)|`AtomicWord`|`SequenceNumber` 的成员，承载 `AtomicWord`|4352|

## 4365 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.cc)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：—。下游：`cstring`、`4353`。

### [`AtomicOpsx86Initializer`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.cc#L119) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `AtomicOpsx86Initializer`；代表操作：`AtomicOpsx86Initializer`。

## 4366 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4353`。下游：—。

### [`AtomicOps_x86CPUFeatureStruct`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.h#L44) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `AtomicOps_x86CPUFeatureStruct`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`has_amd_lock_mb_bug`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.h#L45)|`bool`|`AtomicOps_x86CPUFeatureStruct` 的成员，承载 `bool`|4366|
|[`has_sse2`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/atomicops_internals_x86_gcc.h#L47)|`bool`|`AtomicOps_x86CPUFeatureStruct` 的成员，承载 `bool`|4366|

## 4371 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4322`、`4345`、`4374`、`4387`、`4432`、`4434`、`4459`、`4464`。下游：`4380`、`4411`。

### [`ResultCallback`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L82) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `ResultCallback`；代表操作：`ResultCallback`、`~ResultCallback`、`Run`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

### [`MethodClosure0`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L139) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `MethodClosure0`；基类 / 接口：`: public Closure`；代表操作：`MethodClosure0`、`~MethodClosure0`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`object_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L154)|`Class*`|`MethodClosure0` 的成员，承载 `Class*`|4371|
|[`method_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L155)|`MethodType`|`MethodClosure0` 的成员，承载 `MethodType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L156)|`bool`|`MethodClosure0` 的成员，承载 `bool`|4371|

### [`FunctionClosure1`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L160) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `FunctionClosure1`；基类 / 接口：`: public Closure`；代表操作：`FunctionClosure1`、`~FunctionClosure1`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L177)|`FunctionType`|`FunctionClosure1` 的成员，承载 `FunctionType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L178)|`bool`|`FunctionClosure1` 的成员，承载 `bool`|4371|
|[`arg1_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L179)|`Arg1`|`FunctionClosure1` 的成员，承载 `Arg1`|4371|

### [`MethodClosure1`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L183) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `MethodClosure1`；基类 / 接口：`: public Closure`；代表操作：`MethodClosure1`、`~MethodClosure1`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`object_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L200)|`Class*`|`MethodClosure1` 的成员，承载 `Class*`|4371|
|[`method_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L201)|`MethodType`|`MethodClosure1` 的成员，承载 `MethodType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L202)|`bool`|`MethodClosure1` 的成员，承载 `bool`|4371|
|[`arg1_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L203)|`Arg1`|`MethodClosure1` 的成员，承载 `Arg1`|4371|

### [`FunctionClosure2`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L207) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `FunctionClosure2`；基类 / 接口：`: public Closure`；代表操作：`FunctionClosure2`、`~FunctionClosure2`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L224)|`FunctionType`|`FunctionClosure2` 的成员，承载 `FunctionType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L225)|`bool`|`FunctionClosure2` 的成员，承载 `bool`|4371|
|[`arg1_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L226)|`Arg1`|`FunctionClosure2` 的成员，承载 `Arg1`|4371|
|[`arg2_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L227)|`Arg2`|`FunctionClosure2` 的成员，承载 `Arg2`|4371|

### [`MethodClosure2`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L231) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `MethodClosure2`；基类 / 接口：`: public Closure`；代表操作：`MethodClosure2`、`~MethodClosure2`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`object_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L248)|`Class*`|`MethodClosure2` 的成员，承载 `Class*`|4371|
|[`method_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L249)|`MethodType`|`MethodClosure2` 的成员，承载 `MethodType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L250)|`bool`|`MethodClosure2` 的成员，承载 `bool`|4371|
|[`arg1_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L251)|`Arg1`|`MethodClosure2` 的成员，承载 `Arg1`|4371|
|[`arg2_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L252)|`Arg2`|`MethodClosure2` 的成员，承载 `Arg2`|4371|

### [`FunctionResultCallback_0_0`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L256) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `FunctionResultCallback_0_0`；基类 / 接口：`: public ResultCallback<R>`；代表操作：`FunctionResultCallback_0_0`、`~FunctionResultCallback_0_0`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L272)|`FunctionType`|`FunctionResultCallback_0_0` 的成员，承载 `FunctionType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L273)|`bool`|`FunctionResultCallback_0_0` 的成员，承载 `bool`|4371|

### [`FunctionResultCallback_1_0`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L277) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `FunctionResultCallback_1_0`；基类 / 接口：`: public ResultCallback<R>`；代表操作：`FunctionResultCallback_1_0`、`~FunctionResultCallback_1_0`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L294)|`FunctionType`|`FunctionResultCallback_1_0` 的成员，承载 `FunctionType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L295)|`bool`|`FunctionResultCallback_1_0` 的成员，承载 `bool`|4371|
|[`p1_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L296)|`P1`|`FunctionResultCallback_1_0` 的成员，承载 `P1`|4371|

### [`FunctionResultCallback_0_1`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L300) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `FunctionResultCallback_0_1`；基类 / 接口：`: public ResultCallback1<R, Arg1>`；代表操作：`FunctionResultCallback_0_1`、`~FunctionResultCallback_0_1`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L316)|`FunctionType`|`FunctionResultCallback_0_1` 的成员，承载 `FunctionType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L317)|`bool`|`FunctionResultCallback_0_1` 的成员，承载 `bool`|4371|

### [`FunctionResultCallback_1_1`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L321) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `FunctionResultCallback_1_1`；基类 / 接口：`: public ResultCallback1<R, A1>`；代表操作：`FunctionResultCallback_1_1`、`~FunctionResultCallback_1_1`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L338)|`FunctionType`|`FunctionResultCallback_1_1` 的成员，承载 `FunctionType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L339)|`bool`|`FunctionResultCallback_1_1` 的成员，承载 `bool`|4371|
|[`p1_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L340)|`P1`|`FunctionResultCallback_1_1` 的成员，承载 `P1`|4371|

### [`InternalConstRef`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L344) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `InternalConstRef`；代表操作：—。

### [`MethodResultCallback_0_0`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L350) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `MethodResultCallback_0_0`；基类 / 接口：`: public ResultCallback<R>`；代表操作：`MethodResultCallback_0_0`、`~MethodResultCallback_0_0`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`object_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L367)|`T*`|`MethodResultCallback_0_0` 的成员，承载 `T*`|4371|
|[`method_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L368)|`MethodType`|`MethodResultCallback_0_0` 的成员，承载 `MethodType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L369)|`bool`|`MethodResultCallback_0_0` 的成员，承载 `bool`|4371|

### [`MethodResultCallback_5_2`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L374) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `MethodResultCallback_5_2`；基类 / 接口：`: public ResultCallback2<R, A1, A2>`；代表操作：`MethodResultCallback_5_2`、`~MethodResultCallback_5_2`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`object_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L397)|`T*`|`MethodResultCallback_5_2` 的成员，承载 `T*`|4371|
|[`method_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L398)|`MethodType`|`MethodResultCallback_5_2` 的成员，承载 `MethodType`|4371|
|[`self_deleting_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L399)|`bool`|`MethodResultCallback_5_2` 的成员，承载 `bool`|4371|
|[`p1_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L400)|`typename remove_reference<P1>::type`|`MethodResultCallback_5_2` 的成员，承载 `typename remove_reference<P1>::type`|4371|
|[`p2_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L401)|`typename remove_reference<P2>::type`|`MethodResultCallback_5_2` 的成员，承载 `typename remove_reference<P2>::type`|4371|
|[`p3_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L402)|`typename remove_reference<P3>::type`|`MethodResultCallback_5_2` 的成员，承载 `typename remove_reference<P3>::type`|4371|
|[`p4_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L403)|`typename remove_reference<P4>::type`|`MethodResultCallback_5_2` 的成员，承载 `typename remove_reference<P4>::type`|4371|
|[`p5_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/callback.h#L404)|`typename remove_reference<P5>::type`|`MethodResultCallback_5_2` 的成员，承载 `typename remove_reference<P5>::type`|4371|

## 4373 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：—。下游：`android/log.h`、`errno.h`、`pthread.h`、`4374`、`4378`、`4387`、`4394`、`4400`、`4405`、`sstream`、`stdio.h`、`vector`、`windows.h`。

### [`Mutex::Internal`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc#L320) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `Mutex::Internal`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc#L321)|`CRITICAL_SECTION`|`Mutex::Internal` 的成员，承载 `CRITICAL_SECTION`|4373|
|[`thread_id`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc#L324)|`DWORD`|`Mutex::Internal` 的成员，承载 `DWORD`|4373|

### [`Mutex::Internal`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc#L360) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `Mutex::Internal`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.cc#L361)|`pthread_mutex_t`|`Mutex::Internal` 的成员，承载 `pthread_mutex_t`|4373|

## 4374 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/common.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4255`、`4256`、`4257`、`4258`、`4259`、`4260`、`4264`、`4265`、`4266`、`4268`、`4269`、`4272`、`4274`、`4275`、`4276`、`4277`、`4278`、`4281`、`4282`、`4283`、`4285`、`4286`、`4287`、`4288`、`4290`、`4291`、`4293`、`4294`、`4298`、`4299`、`4303`、`4304`、`4305`、`4306`、`4307`、`4308`、`4309`、`4311`、`4312`、`4313`、`4315`、`4316`、`4317`、`4318`、`4319`、`4320`、`4321`、`4322`、`4323`、`4327`、`4331`、`4332`、`4333`、`4334`、`4336`、`4341`、`4342`、`4343`、`4345`、`4346`、`4347`、`4349`、`4350`、`4353`、`4370`、`4372`、`4373`、`4375`、`4376`、`4378`、`4381`、`4382`、`4383`、`4384`、`4387`、`4392`、`4394`、`4395`、`4398`、`4400`、`4401`、`4402`、`4403`、`4405`、`4407`、`4410`、`4413`、`4414`、`4415`、`4417`、`4418`、`4420`、`4421`、`4425`、`4428`、`4430`、`4432`、`4434`、`4435`、`4437`、`4438`、`4439`、`4440`、`4442`、`4443`、`4444`、`4446`、`4447`、`4449`、`4451`、`4452`、`4453`、`4455`、`4456`、`4457`、`4458`、`4459`、`4460`、`4462`、`4464`、`4469`、`4471`、`4472`、`4473`、`4474`、`4475`、`4476`、`4477`、`4478`。下游：`TargetConditionals.h`、`algorithm`、`exception`、`iostream`、`map`、`pthread.h`、`4371`、`4379`、`4380`、`4385`、`4388`、`4389`、`4390`、`set`、`string`、`vector`。

### [`FatalException`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.h#L207) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `FatalException`；基类 / 接口：`: public std::exception`；代表操作：`FatalException`、`~FatalException`、`filename() const`、`line`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`what`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.h#L213)|`char*`|`FatalException` 的成员，承载 `char*`|4374|
|[`filename_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.h#L220)|`char*`|`FatalException` 的成员，承载 `char*`|4374|
|[`line_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.h#L221)|`int`|`FatalException` 的成员，承载 `int`|4374|
|[`message_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/common.h#L222)|`std::string`|`FatalException` 的成员，承载 `std::string`|4374|

## 4376 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4275`、`4285`、`4290`、`4323`、`4331`、`4400`、`4431`、`4451`、`4453`、`4455`。下游：`backward/hash_map`、`backward/hash_set`、`ext/hash_map`、`ext/hash_set`、`hash_map`、`hash_set`、`map`、`4374`、`set`、`string.h`、`tr1/unordered_map`、`tr1/unordered_set`、`unordered_map`、`unordered_set`。

### [`hash`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L185) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash`；代表操作：`operator()`。

### [`hash<const char*>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L199) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash<const char*>`；代表操作：`operator()`。

### [`hash_map`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L215) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_map`；基类 / 接口：`: public std::map<Key, Data, HashFcn, Alloc>`；代表操作：`hash_map`、`hash_function`。

### [`hash_set`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L229) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_set`；基类 / 接口：`: public std::set<Key, HashFcn>`；代表操作：`hash_set`、`hash_function`。

### [`hash`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L239) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_COMPARE<Key>`；代表操作：—。

### [`CstringLess`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L244) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `CstringLess`；代表操作：`operator()`。

### [`hash<const char*>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L252) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash<const char*>`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_COMPARE<const char*, CstringLess>`；代表操作：—。

### [`InternalHashCompare`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L258) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `InternalHashCompare`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_COMPARE<Key>`；代表操作：`InternalHashCompare`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hashfcn_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L266)|`HashFcn`|`InternalHashCompare` 的成员，承载 `HashFcn`|4376|
|[`equalkey_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L267)|`EqualKey`|`InternalHashCompare` 的成员，承载 `EqualKey`|4376|

### [`hash_map`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L274) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_map`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_NAMESPACE::GOOGLE_PROTOBUF_HASH_MAP_CLASS< Key, Data, InternalHashCompare<Key, HashFcn, EqualKey>, Alloc>`；代表操作：`hash_map`、`hash_function`。

### [`hash_set`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L290) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_set`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_NAMESPACE::GOOGLE_PROTOBUF_HASH_SET_CLASS< Key, InternalHashCompare<Key, HashFcn, EqualKey> >`；代表操作：`hash_set`、`hash_function`。

### [`hash_map`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L305) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_map`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_NAMESPACE::GOOGLE_PROTOBUF_HASH_MAP_CLASS< Key, Data, HashFcn, EqualKey, Alloc>`；代表操作：`hash_map`、`hash_function`。

### [`hash_set`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L321) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_set`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_NAMESPACE::GOOGLE_PROTOBUF_HASH_SET_CLASS< Key, HashFcn, EqualKey>`；代表操作：`hash_set`、`hash_function`。

### [`hash`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L334) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_NAMESPACE::hash<Key>`；代表操作：—。

### [`hash<const Key*>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L338) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash<const Key*>`；代表操作：`operator()`。

### [`hash<const char*>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L347) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash<const char*>`；代表操作：`operator()`。

### [`hash<bool>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L358) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash<bool>`；代表操作：`operator()`。

### [`hash_map`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L368) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_map`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_NAMESPACE::GOOGLE_PROTOBUF_HASH_MAP_CLASS< Key, Data, HashFcn, EqualKey, Alloc>`；代表操作：`hash_map`、`hash_function`。

### [`hash_set`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L384) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash_set`；基类 / 接口：`: public GOOGLE_PROTOBUF_HASH_NAMESPACE::GOOGLE_PROTOBUF_HASH_SET_CLASS< Key, HashFcn, EqualKey>`；代表操作：`hash_set`、`hash_function`。

### [`hash<string>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L396) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash<string>`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bucket_size`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L401)|`size_t`|`hash<string>` 的成员，承载 `size_t`|4376|
|[`min_buckets`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L402)|`size_t`|`hash<string>` 的成员，承载 `size_t`|4376|

### [`hash<pair<First, Second> >`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L409) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `hash<pair<First, Second> >`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bucket_size`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L419)|`size_t`|`hash<pair<First, Second> >` 的成员，承载 `size_t`|4376|
|[`min_buckets`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L420)|`size_t`|`hash<pair<First, Second> >` 的成员，承载 `size_t`|4376|

### [`streq`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/hash.h#L429) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `streq`；代表操作：`operator()`。

## 4378 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/int128.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/int128.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4373`、`4377`、`4467`。下游：`iosfwd`、`4374`。

### [`uint128_pod`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/int128.h#L109) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `uint128_pod`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hi`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/int128.h#L115)|`uint64`|`uint128_pod` 的成员，承载 `uint64`|4378|
|[`lo`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/int128.h#L116)|`uint64`|`uint128_pod` 的成员，承载 `uint64`|4378|

## 4380 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/macros.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/macros.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4371`、`4374`、`4379`、`4385`。下游：`4389`。

### [`CompileAssert`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/macros.h#L110) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `CompileAssert`；代表操作：—。

## 4381 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/map_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/map_util.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4275`、`4280`、`4290`、`4331`、`4412`、`4424`、`4426`、`4431`、`4450`、`4452`、`4454`、`4457`、`4459`。下游：`iterator`、`4374`、`stddef.h`、`string`、`utility`、`vector`。

### [`RemoveConst`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/map_util.h#L49) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `RemoveConst`；代表操作：—。

### [`RemoveConst<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/map_util.h#L50) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `RemoveConst<const T>`；基类 / 接口：`: RemoveConst<T>`；代表操作：—。

## 4383 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4382`、`4384`、`4404`、`4424`、`4429`、`4440`、`4442`、`4459`。下游：`cfloat`、`cmath`、`math.h`、`4374`、`string.h`。

### [`MathLimits`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L71) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `MathLimits`；代表操作：`IsFinite`、`IsNaN`、`IsInf`、`IsPosInf`、`IsNegInf`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kIsSigned`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L78)|`bool`|`MathLimits` 的成员，承载 `bool`|4383|
|[`kIsInteger`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L80)|`bool`|`MathLimits` 的成员，承载 `bool`|4383|
|[`kPosMin`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L82)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kPosMax`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L84)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kMin`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L86)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kMax`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L88)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kNegMin`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L91)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kNegMax`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L94)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kMin10Exp`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L96)|`int`|`MathLimits` 的成员，承载 `int`|4383|
|[`kMax10Exp`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L98)|`int`|`MathLimits` 的成员，承载 `int`|4383|
|[`kEpsilon`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L100)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kStdError`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L105)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kPrecisionDigits`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L108)|`int`|`MathLimits` 的成员，承载 `int`|4383|
|[`kNaN`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L111)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kPosInf`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L114)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|
|[`kNegInf`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathlimits.h#L117)|`Type`|`MathLimits` 的成员，承载 `Type`|4383|

## 4384 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/mathutil.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathutil.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4424`、`4429`。下游：`float.h`、`math.h`、`4374`、`4379`、`4383`。

### [`MathUtil`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mathutil.h#L58) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `MathUtil`；代表操作：`Sign`、`AlmostEquals`、`Max`、`Abs`、`AbsDiff`、`WithinFractionOrMargin`。

## 4385 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/mutex.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mutex.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4272`、`4275`、`4276`、`4286`、`4327`、`4331`、`4374`。下游：`pthread.h`、`4380`。

### [`ThreadLocalStorage`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mutex.h#L108) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `ThreadLocalStorage`；代表操作：`ThreadLocalStorage`、`~ThreadLocalStorage`、`Get()`、`Delete`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`key_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/mutex.h#L128)|`pthread_key_t`|`ThreadLocalStorage` 的成员，承载 `pthread_key_t`|4385|

## 4387 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/once.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/once.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4255`、`4257`、`4259`、`4265`、`4268`、`4275`、`4276`、`4277`、`4282`、`4287`、`4290`、`4291`、`4293`、`4303`、`4331`、`4346`、`4349`、`4373`、`4386`、`4392`、`4414`、`4417`、`4450`、`4454`、`4477`。下游：`4353`、`4371`、`4374`。

### [`GoogleOnceDynamic`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/once.h#L143) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `GoogleOnceDynamic`；代表操作：`GoogleOnceDynamic`、`Init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/once.h#L158)|`ProtobufOnceType`|`GoogleOnceDynamic` 的成员，承载 `ProtobufOnceType`|4387|

## 4389 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/port.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/port.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4255`、`4257`、`4259`、`4265`、`4268`、`4277`、`4282`、`4287`、`4293`、`4306`、`4346`、`4349`、`4374`、`4379`、`4380`、`4390`、`4414`、`4417`、`4477`。下游：`assert.h`、`byteswap.h`、`cstddef`、`endian.h`、`inttypes.h`、`libkern/OSByteOrder.h`、`4388`、`stdint.h`、`stdlib.h`、`string`、`string.h`、`sys/param.h`。

### [`Bits`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/port.h#L347) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `Bits`；代表操作：`Log2FloorNonZero`、`Log2FloorNonZero64`、`Log2FloorNonZero_Portable`、`Log2FloorNonZero64_Portable`。

### [`BigEndian`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/port.h#L408) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `BigEndian`；代表操作：`FromHost16`、`ToHost16`、`FromHost32`、`ToHost32`、`FromHost64`、`ToHost64`。

## 4390 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4374`。下游：`4389`。

### [`scoped_ptr`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h#L59) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `scoped_ptr`；代表操作：`scoped_ptr`、`~scoped_ptr`、`reset`、`operator->() const`、`get() const`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h#L125)|`C*`|`scoped_ptr` 的成员，承载 `C*`|4390|

### [`scoped_array`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h#L146) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `scoped_array`；代表操作：`scoped_array`、`~scoped_array`、`reset`、`get() const`、`operator==`、`operator!=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`array_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/scoped_ptr.h#L214)|`C*`|`scoped_array` 的成员，承载 `C*`|4390|

## 4391 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4275`、`4276`、`4285`、`4286`、`4322`、`4328`、`4338`、`4413`、`4432`、`4434`、`4441`、`4442`、`4456`、`4460`、`4464`。下游：`algorithm`、`memory`、`4353`、`stddef.h`。

### [`SharedPtrControlBlock`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L93) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `SharedPtrControlBlock`；代表操作：`SharedPtrControlBlock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`refcount_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L98)|`Atomic32`|`SharedPtrControlBlock` 的成员，承载 `Atomic32`|4391|
|[`weak_count_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L99)|`Atomic32`|`SharedPtrControlBlock` 的成员，承载 `Atomic32`|4391|

### [`shared_ptr`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L106) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `shared_ptr`；代表操作：`shared_ptr`、`~shared_ptr`、`reset`、`swap`、`get() const`、`operator->() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L265)|`T*`|`shared_ptr` 的成员，承载 `T*`|4391|
|[`control_block_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L266)|`SharedPtrControlBlock*`|`shared_ptr` 的成员，承载 `SharedPtrControlBlock*`|4391|

### [`weak_ptr`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L293) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `weak_ptr`；代表操作：`weak_ptr`、`~weak_ptr`、`swap`、`reset`、`use_count`、`expired`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L409)|`element_type*`|`weak_ptr` 的成员，承载 `element_type*`|4391|
|[`control_block_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L410)|`SharedPtrControlBlock*`|`weak_ptr` 的成员，承载 `SharedPtrControlBlock*`|4391|

### [`enable_shared_from_this`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L421) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `enable_shared_from_this`；代表操作：`shared_from_this`、`enable_shared_from_this`、`~enable_shared_from_this`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`weak_this_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/shared_ptr.h#L448)|`weak_ptr<T>`|`enable_shared_from_this` 的成员，承载 `weak_ptr<T>`|4391|

## 4392 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/singleton.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/singleton.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4331`。下游：`4353`、`4374`、`4387`。

### [`Singleton`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/singleton.h#L41) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `Singleton`；代表操作：`get()`、`ShutDown`、`Init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`once_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/singleton.h#L55)|`ProtobufOnceType`|`Singleton` 的成员，承载 `ProtobufOnceType`|4392|
|[`instance_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/singleton.h#L56)|`T*`|`Singleton` 的成员，承载 `T*`|4392|

## 4397 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4395`、`4396`、`4430`、`4450`、`4453`、`4454`、`4457`、`4458`、`4460`。下游：`new`、`4394`、`string`、`utility`。

### [`StatusOr`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h#L97) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `StatusOr`；代表操作：`StatusOr`、`ok`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`status_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h#L156)|`Status`|`StatusOr` 的成员，承载 `Status`|4397|
|[`value_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h#L157)|`T`|`StatusOr` 的成员，承载 `T`|4397|

### [`StatusOrHelper::Specialize`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h#L176) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `StatusOrHelper::Specialize`；代表操作：`IsValueNull`。

### [`StatusOrHelper::Specialize<T*>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/statusor.h#L182) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `StatusOrHelper::Specialize<T*>`；代表操作：`IsValueNull`。

## 4400 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4370`、`4373`、`4394`、`4399`、`4403`、`4405`、`4427`、`4430`、`4432`、`4434`、`4437`、`4443`、`4445`、`4447`、`4449`、`4453`、`4457`、`4458`、`4460`。下游：`assert.h`、`iosfwd`、`limits`、`4374`、`4376`、`stddef.h`、`string`、`string.h`。

### [`StringPiecePod`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.h#L433) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `StringPiecePod`；代表操作：`CreateFromStringPiece`、`() const`、`operator==`、`operator[]`、`data() const`、`size`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.h#L463)|`char*`|`StringPiecePod` 的成员，承载 `char*`|4400|
|[`size_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/stringpiece.h#L464)|`stringpiece_ssize_type`|`StringPiecePod` 的成员，承载 `stringpiece_ssize_type`|4400|

## 4403 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：—。下游：`4374`、`4400`。

### [`RemapEntry`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L15) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `RemapEntry`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`delete_bytes`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L16)|`uint8`|`RemapEntry` 的成员，承载 `uint8`|4403|
|[`add_bytes`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L17)|`uint8`|`RemapEntry` 的成员，承载 `uint8`|4403|
|[`bytes_offset`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L18)|`uint16`|`RemapEntry` 的成员，承载 `uint16`|4403|

### [`UTF8StateMachineObj`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L54) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `UTF8StateMachineObj`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state0`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L55)|`uint32`|`UTF8StateMachineObj` 的成员，承载 `uint32`|4403|
|[`state0_size`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L56)|`uint32`|`UTF8StateMachineObj` 的成员，承载 `uint32`|4403|
|[`total_size`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L57)|`uint32`|`UTF8StateMachineObj` 的成员，承载 `uint32`|4403|
|[`max_expand`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L58)|`int`|`UTF8StateMachineObj` 的成员，承载 `int`|4403|
|[`entry_shift`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L59)|`int`|`UTF8StateMachineObj` 的成员，承载 `int`|4403|
|[`bytes_per_entry`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L60)|`int`|`UTF8StateMachineObj` 的成员，承载 `int`|4403|
|[`losub`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L61)|`uint32`|`UTF8StateMachineObj` 的成员，承载 `uint32`|4403|
|[`hiadd`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L62)|`uint32`|`UTF8StateMachineObj` 的成员，承载 `uint32`|4403|
|[`state_table`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L63)|`uint8*`|`UTF8StateMachineObj` 的成员，承载 `uint8*`|4403|
|[`remap_base`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L64)|`RemapEntry*`|`UTF8StateMachineObj` 的成员，承载 `RemapEntry*`|4403|
|[`remap_string`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L65)|`uint8*`|`UTF8StateMachineObj` 的成员，承载 `uint8*`|4403|
|[`fast_state`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L66)|`uint8*`|`UTF8StateMachineObj` 的成员，承载 `uint8*`|4403|

### [`InitDetector`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/structurally_valid.cc#L518) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `InitDetector`；代表操作：`InitDetector`。

## 4405 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4275`、`4280`、`4315`、`4331`、`4340`、`4373`、`4404`、`4406`、`4407`、`4409`、`4412`、`4426`、`4429`、`4436`、`4440`、`4442`、`4450`、`4452`、`4454`、`4459`、`4460`、`4464`、`4467`、`4470`。下游：`4374`、`4400`、`stdlib.h`、`vector`。

### [`Hex`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.h#L593) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `Hex`；代表操作：`Hex`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.h#L594)|`uint64`|`Hex` 的成员，承载 `uint64`|4405|
|[`spec`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/strutil.h#L595)|`enum PadSpec`|`Hex` 的成员，承载 `enum PadSpec`|4405|

## 4407 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4275`、`4406`。下游：`4374`、`4405`、`string`。

### [`SubstituteArg`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h#L87) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `SubstituteArg`；代表操作：`SubstituteArg`、`data() const`、`size`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`text_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h#L133)|`char*`|`SubstituteArg` 的成员，承载 `char*`|4407|
|[`size_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h#L134)|`int`|`SubstituteArg` 的成员，承载 `int`|4407|
|[`scratch_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/substitute.h#L135)|`char`|`SubstituteArg` 的成员，承载 `char`|4407|

## 4408 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4296`、`4297`、`4411`。下游：—。

### [`big_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L61) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `big_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L62)|`char`|`big_` 的成员，承载 `char`|4408|

### [`identity_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L67) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `identity_`；代表操作：—。

### [`integral_constant`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L77) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `integral_constant`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L78)|`T`|`integral_constant` 的成员，承载 `T`|4408|
|[`v`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L78)|`T`|`integral_constant` 的成员，承载 `T`|4408|

### [`if_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L98) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `if_`；代表操作：—。

### [`if_<false, A, B>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L103) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `if_<false, A, B>`；代表操作：—。

### [`type_equals_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L114) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `type_equals_`；基类 / 接口：`: public false_`；代表操作：—。

### [`type_equals_<A, A>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L118) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `type_equals_<A, A>`；基类 / 接口：`: public true_`；代表操作：—。

### [`and_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L124) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `and_`；基类 / 接口：`: public integral_constant<bool, (A::value && B::value)>`；代表操作：—。

### [`or_`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/template_util.h#L130) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `or_`；基类 / 接口：`: public integral_constant<bool, (A::value &#124;&#124; B::value)>`；代表操作：—。

## 4410 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/time.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4409`、`4450`、`4452`、`4454`、`4467`。下游：`4374`。

### [`DateTime`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h#L39) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `DateTime`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`year`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h#L40)|`int`|`DateTime` 的成员，承载 `int`|4410|
|[`month`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h#L41)|`int`|`DateTime` 的成员，承载 `int`|4410|
|[`day`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h#L42)|`int`|`DateTime` 的成员，承载 `int`|4410|
|[`hour`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h#L43)|`int`|`DateTime` 的成员，承载 `int`|4410|
|[`minute`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h#L44)|`int`|`DateTime` 的成员，承载 `int`|4410|
|[`second`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/time.h#L45)|`int`|`DateTime` 的成员，承载 `int`|4410|

## 4411 · [`samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs。上游：`4272`、`4300`、`4332`、`4343`、`4371`、`4372`。下游：`cstddef`、`4408`、`utility`。

### [`is_base_of`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L72) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_base_of`；代表操作：`check`。

### [`enable_if`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L119) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `enable_if`；代表操作：—。

### [`enable_if<false, T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L120) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `enable_if<false, T>`；代表操作：—。

### [`is_integral`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L123) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral`；基类 / 接口：`: false_type`；代表操作：—。

### [`is_integral<bool>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L124) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<bool>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<char>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L125) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<char>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<unsigned char>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L126) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<unsigned char>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<signed char>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L127) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<signed char>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<__wchar_t>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L132) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<__wchar_t>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<wchar_t>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L134) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<wchar_t>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<short>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L136) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<short>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<unsigned short>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L137) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<unsigned short>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<int>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L138) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<int>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<unsigned int>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L139) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<unsigned int>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<long>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L140) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<long>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<unsigned long>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L141) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<unsigned long>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<long long>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L143) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<long long>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<unsigned long long>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L144) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<unsigned long long>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_integral<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L146) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<const T>`；基类 / 接口：`: is_integral<T>`；代表操作：—。

### [`is_integral<volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L147) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<volatile T>`；基类 / 接口：`: is_integral<T>`；代表操作：—。

### [`is_integral<const volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L148) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_integral<const volatile T>`；基类 / 接口：`: is_integral<T>`；代表操作：—。

### [`is_floating_point`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L152) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_floating_point`；基类 / 接口：`: false_type`；代表操作：—。

### [`is_floating_point<float>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L153) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_floating_point<float>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_floating_point<double>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L154) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_floating_point<double>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_floating_point<long double>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L155) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_floating_point<long double>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_floating_point<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L156) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_floating_point<const T>`；基类 / 接口：`: is_floating_point<T>`；代表操作：—。

### [`is_floating_point<volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L158) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_floating_point<volatile T>`；基类 / 接口：`: is_floating_point<T>`；代表操作：—。

### [`is_floating_point<const volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L160) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_floating_point<const volatile T>`；基类 / 接口：`: is_floating_point<T>`；代表操作：—。

### [`is_pointer`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L166) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pointer`；基类 / 接口：`: false_type`；代表操作：—。

### [`is_pointer<T*>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L167) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pointer<T*>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_pointer<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L168) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pointer<const T>`；基类 / 接口：`: is_pointer<T>`；代表操作：—。

### [`is_pointer<volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L169) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pointer<volatile T>`；基类 / 接口：`: is_pointer<T>`；代表操作：—。

### [`is_pointer<const volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L170) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pointer<const volatile T>`；基类 / 接口：`: is_pointer<T>`；代表操作：—。

### [`is_class_or_union`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L176) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_class_or_union`；代表操作：`tester`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tester`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L177)|`small_`|`is_class_or_union` 的成员，承载 `small_`|4411|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L179)|`bool`|`is_class_or_union` 的成员，承载 `bool`|4411|

### [`is_enum_impl`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L184) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_enum_impl`；基类 / 接口：`: is_convertible<typename add_reference<T>::type, int>`；代表操作：—。

### [`is_enum_impl<true, T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L187) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_enum_impl<true, T>`；基类 / 接口：`: false_type`；代表操作：—。

### [`is_enum`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L206) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_enum`；基类 / 接口：`: type_traits_internal::is_enum_impl< is_same<T, void>::value &#124;&#124; is_integral<T>::value &#124;&#124; is_floating_point<T>::value &#124;&#124;`；代表操作：—。

### [`is_enum<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L215) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_enum<const T>`；基类 / 接口：`: is_enum<T>`；代表操作：—。

### [`is_enum<volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L216) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_enum<volatile T>`；基类 / 接口：`: is_enum<T>`；代表操作：—。

### [`is_enum<const volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L217) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_enum<const volatile T>`；基类 / 接口：`: is_enum<T>`；代表操作：—。

### [`is_reference`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L222) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_reference`；基类 / 接口：`: false_type`；代表操作：—。

### [`is_reference<T&>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L223) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_reference<T&>`；基类 / 接口：`: true_type`；代表操作：—。

### [`is_pod`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L230) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pod`；基类 / 接口：`: integral_constant<bool, (is_integral<T>::value &#124;&#124; is_floating_point<T>::value &#124;&#124; #if !defined(_MSC_VER) && !(defined(__GNUC__) && __GNUC__ <`；代表操作：—。

### [`is_pod<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L238) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pod<const T>`；基类 / 接口：`: is_pod<T>`；代表操作：—。

### [`is_pod<volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L239) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pod<volatile T>`；基类 / 接口：`: is_pod<T>`；代表操作：—。

### [`is_pod<const volatile T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L240) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_pod<const volatile T>`；基类 / 接口：`: is_pod<T>`；代表操作：—。

### [`has_trivial_constructor`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L248) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_constructor`；基类 / 接口：`: is_pod<T>`；代表操作：—。

### [`has_trivial_constructor<std::pair<T, U> >`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L249) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_constructor<std::pair<T, U> >`；基类 / 接口：`: integral_constant<bool, (has_trivial_constructor<T>::value && has_trivial_constructor<U>::value)>`；代表操作：—。

### [`has_trivial_constructor<A[N]>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L253) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_constructor<A[N]>`；基类 / 接口：`: has_trivial_constructor<A>`；代表操作：—。

### [`has_trivial_constructor<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L255) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_constructor<const T>`；基类 / 接口：`: has_trivial_constructor<T>`；代表操作：—。

### [`has_trivial_copy`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L263) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_copy`；基类 / 接口：`: is_pod<T>`；代表操作：—。

### [`has_trivial_copy<std::pair<T, U> >`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L264) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_copy<std::pair<T, U> >`；基类 / 接口：`: integral_constant<bool, (has_trivial_copy<T>::value && has_trivial_copy<U>::value)>`；代表操作：—。

### [`has_trivial_copy<A[N]>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L268) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_copy<A[N]>`；基类 / 接口：`: has_trivial_copy<A>`；代表操作：—。

### [`has_trivial_copy<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L270) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_copy<const T>`；基类 / 接口：`: has_trivial_copy<T>`；代表操作：—。

### [`has_trivial_assign`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L276) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_assign`；基类 / 接口：`: is_pod<T>`；代表操作：—。

### [`has_trivial_assign<std::pair<T, U> >`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L277) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_assign<std::pair<T, U> >`；基类 / 接口：`: integral_constant<bool, (has_trivial_assign<T>::value && has_trivial_assign<U>::value)>`；代表操作：—。

### [`has_trivial_assign<A[N]>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L281) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_assign<A[N]>`；基类 / 接口：`: has_trivial_assign<A>`；代表操作：—。

### [`has_trivial_destructor`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L289) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_destructor`；基类 / 接口：`: is_pod<T>`；代表操作：—。

### [`has_trivial_destructor<std::pair<T, U> >`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L290) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_destructor<std::pair<T, U> >`；基类 / 接口：`: integral_constant<bool, (has_trivial_destructor<T>::value && has_trivial_destructor<U>::value)>`；代表操作：—。

### [`has_trivial_destructor<A[N]>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L294) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_destructor<A[N]>`；基类 / 接口：`: has_trivial_destructor<A>`；代表操作：—。

### [`has_trivial_destructor<const T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L296) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `has_trivial_destructor<const T>`；基类 / 接口：`: has_trivial_destructor<T>`；代表操作：—。

### [`remove_const`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L300) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_const`；代表操作：—。

### [`remove_const<T const>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L301) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_const<T const>`；代表操作：—。

### [`remove_volatile`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L302) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_volatile`；代表操作：—。

### [`remove_volatile<T volatile>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L303) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_volatile<T volatile>`；代表操作：—。

### [`remove_cv`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L304) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_cv`；代表操作：—。

### [`remove_reference`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L310) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_reference`；代表操作：—。

### [`remove_reference<T&>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L311) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_reference<T&>`；代表操作：—。

### [`add_reference`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L313) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `add_reference`；代表操作：—。

### [`add_reference<T&>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L314) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `add_reference<T&>`；代表操作：—。

### [`remove_pointer`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L317) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_pointer`；代表操作：—。

### [`remove_pointer<T*>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L318) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_pointer<T*>`；代表操作：—。

### [`remove_pointer<T* const>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L319) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_pointer<T* const>`；代表操作：—。

### [`remove_pointer<T* volatile>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L320) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_pointer<T* volatile>`；代表操作：—。

### [`remove_pointer<T* const volatile>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L321) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `remove_pointer<T* const volatile>`；代表操作：—。

### [`is_same`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L325) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_same`；基类 / 接口：`: public false_type`；代表操作：—。

### [`is_same<T, T>`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L326) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_same<T, T>`；基类 / 接口：`: public true_type`；代表操作：—。

### [`ConvertHelper`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L342) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `ConvertHelper`；代表操作：`Test`、`Create`。

### [`is_convertible`](../../../samples/Windows/proto/protobuf/google/protobuf/stubs/type_traits.h#L354) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / stubs · `is_convertible`；基类 / 接口：`: integral_constant<bool, type_traits_internal::ConvertHelper<From, To>::value>`；代表操作：—。

## 4412 · [`samples/Windows/proto/protobuf/google/protobuf/text_format.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`float.h`、`limits`、`math.h`、`4264`、`4276`、`4278`、`4286`、`4306`、`4314`、`4316`、`4318`、`4320`、`4343`、`4381`、`4398`、`4402`、`4405`、`4413`、`4421`、`4475`、`stack`、`stdio.h`、`vector`。

### [`TextFormat::Parser::ParserImpl`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L204) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TextFormat::Parser::ParserImpl`；代表操作：`ParserImpl`、`~ParserImpl`、`Parse`、`ParseField`、`ReportError`、`ReportWarning`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`error_collector_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1130)|`io::ErrorCollector*`|`TextFormat::Parser::ParserImpl` 的成员，承载 `io::ErrorCollector*`|4412|
|[`finder_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1131)|`TextFormat::Finder*`|`TextFormat::Parser::ParserImpl` 的成员，承载 `TextFormat::Finder*`|4412|
|[`parse_info_tree_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1132)|`ParseInfoTree*`|`TextFormat::Parser::ParserImpl` 的成员，承载 `ParseInfoTree*`|4412|
|[`tokenizer_error_collector_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1133)|`ParserErrorCollector`|`TextFormat::Parser::ParserImpl` 的成员，承载 `ParserErrorCollector`|4412|
|[`tokenizer_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1134)|`io::Tokenizer`|`TextFormat::Parser::ParserImpl` 的成员，承载 `io::Tokenizer`|4412|
|[`root_message_type_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1135)|`Descriptor*`|`TextFormat::Parser::ParserImpl` 的成员，承载 `Descriptor*`|4412|
|[`singular_overwrite_policy_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1136)|`SingularOverwritePolicy`|`TextFormat::Parser::ParserImpl` 的成员，承载 `SingularOverwritePolicy`|4412|
|[`allow_case_insensitive_field_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1137)|`bool`|`TextFormat::Parser::ParserImpl` 的成员，承载 `bool`|4412|
|[`allow_unknown_field_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1138)|`bool`|`TextFormat::Parser::ParserImpl` 的成员，承载 `bool`|4412|
|[`allow_unknown_enum_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1139)|`bool`|`TextFormat::Parser::ParserImpl` 的成员，承载 `bool`|4412|
|[`allow_field_number_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1140)|`bool`|`TextFormat::Parser::ParserImpl` 的成员，承载 `bool`|4412|
|[`allow_partial_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1141)|`bool`|`TextFormat::Parser::ParserImpl` 的成员，承载 `bool`|4412|
|[`had_errors_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1142)|`bool`|`TextFormat::Parser::ParserImpl` 的成员，承载 `bool`|4412|

### [`TextFormat::Parser::ParserImpl.ParserErrorCollector`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1110) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TextFormat::Parser::ParserImpl.ParserErrorCollector`；基类 / 接口：`: public io::ErrorCollector`；代表操作：`ParserErrorCollector`、`~ParserErrorCollector`、`AddError`、`AddWarning`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`parser_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1127)|`TextFormat::Parser::ParserImpl*`|`TextFormat::Parser::ParserImpl.ParserErrorCollector` 的成员，承载 `TextFormat::Parser::ParserImpl*`|4412|

### [`TextFormat::Printer::TextGenerator`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1150) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TextFormat::Printer::TextGenerator`；代表操作：`TextGenerator`、`~TextGenerator`、`Indent`、`Outdent`、`Print`、`failed`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`output_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1259)|`io::ZeroCopyOutputStream*`|`TextFormat::Printer::TextGenerator` 的成员，承载 `io::ZeroCopyOutputStream*`|4412|
|[`buffer_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1260)|`char*`|`TextFormat::Printer::TextGenerator` 的成员，承载 `char*`|4412|
|[`buffer_size_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1261)|`int`|`TextFormat::Printer::TextGenerator` 的成员，承载 `int`|4412|
|[`at_start_of_line_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1262)|`bool`|`TextFormat::Printer::TextGenerator` 的成员，承载 `bool`|4412|
|[`failed_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1263)|`bool`|`TextFormat::Printer::TextGenerator` 的成员，承载 `bool`|4412|
|[`indent_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1265)|`string`|`TextFormat::Printer::TextGenerator` 的成员，承载 `string`|4412|
|[`initial_indent_level_`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1266)|`int`|`TextFormat::Printer::TextGenerator` 的成员，承载 `int`|4412|

### [`FieldValuePrinterUtf8Escaping`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1460) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldValuePrinterUtf8Escaping`；基类 / 接口：`: public TextFormat::FieldValuePrinter`；代表操作：`PrintString`、`PrintBytes`。

### [`FieldIndexSorter`](../../../samples/Windows/proto/protobuf/google/protobuf/text_format.cc#L1549) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldIndexSorter`；代表操作：`operator()`。

## 4414 · [`samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4415`、`4473`、`4476`。

### [`TimestampDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TimestampDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Timestamp>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.pb.cc#L127) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4416 · [`samples/Windows/proto/protobuf/google/protobuf/timestamp.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`Timestamp`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.proto#L121) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Timestamp`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seconds`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.proto#L126)|`int64#1`|`Timestamp` 的消息项，承载 `int64`|4416|
|[`nanos`](../../../samples/Windows/proto/protobuf/google/protobuf/timestamp.proto#L132)|`int32#2`|`Timestamp` 的消息项，承载 `int32`|4416|

## 4417 · [`samples/Windows/proto/protobuf/google/protobuf/type.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4418`、`4473`、`4476`。

### [`TypeDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `TypeDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Type>`；代表操作：—。

### [`FieldDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc#L24) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FieldDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Field>`；代表操作：—。

### [`EnumDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc#L26) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Enum>`；代表操作：—。

### [`EnumValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc#L28) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<EnumValue>`；代表操作：—。

### [`OptionDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc#L30) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `OptionDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Option>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.cc#L248) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4418 · [`samples/Windows/proto/protobuf/google/protobuf/type.pb.h`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：`4269`、`4417`、`4429`、`4453`、`4457`、`4458`、`4460`、`4470`。下游：`4266`、`4272`、`4274`、`4291`、`4296`、`4301`、`4303`、`4306`、`4332`、`4335`、`4343`、`4347`、`4374`、`4421`、`string`。

### [`is_proto_enum< ::google::protobuf::Field_Kind>`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.h#L2113) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::Field_Kind>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::google::protobuf::Field_Cardinality>`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.h#L2118) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::Field_Cardinality>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

### [`is_proto_enum< ::google::protobuf::Syntax>`](../../../samples/Windows/proto/protobuf/google/protobuf/type.pb.h#L2123) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `is_proto_enum< ::google::protobuf::Syntax>`；基类 / 接口：`: ::google::protobuf::internal::true_type`；代表操作：—。

## 4419 · [`samples/Windows/proto/protobuf/google/protobuf/type.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`google/protobuf/any.proto`、`google/protobuf/source_context.proto`。

### [`Type`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L47) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Type`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L49)|`string#1`|名称|4419|
|[`fields`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L51)|`repeated Field#2`|`Type` 的消息项，承载 `repeated Field`|4419|
|[`oneofs`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L53)|`repeated string#3`|`Type` 的消息项，承载 `repeated string`|4419|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L55)|`repeated Option#4`|可选配置|4419|
|[`source_context`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L57)|`SourceContext#5`|`Type` 的消息项，承载 `SourceContext`|4419|
|[`syntax`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L59)|`Syntax#6`|`Type` 的消息项，承载 `Syntax`|4419|

### [`Field`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L63) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Field`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kind`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L119)|`Kind#1`|`Field` 的消息项，承载 `Kind`|4419|
|[`cardinality`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L121)|`Cardinality#2`|`Field` 的消息项，承载 `Cardinality`|4419|
|[`number`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L123)|`int32#3`|`Field` 的消息项，承载 `int32`|4419|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L125)|`string#4`|名称|4419|
|[`type_url`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L128)|`string#6`|`Field` 的消息项，承载 `string`|4419|
|[`oneof_index`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L131)|`int32#7`|`Field` 的消息项，承载 `int32`|4419|
|[`packed`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L133)|`bool#8`|`Field` 的消息项，承载 `bool`|4419|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L135)|`repeated Option#9`|可选配置|4419|
|[`json_name`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L137)|`string#10`|`Field` 的消息项，承载 `string`|4419|
|[`default_value`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L139)|`string#11`|`Field` 的消息项，承载 `string`|4419|

### [`Enum`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L143) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Enum`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L145)|`string#1`|名称|4419|
|[`enumvalue`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L147)|`repeated EnumValue#2`|`Enum` 的消息项，承载 `repeated EnumValue`|4419|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L149)|`repeated Option#3`|可选配置|4419|
|[`source_context`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L151)|`SourceContext#4`|`Enum` 的消息项，承载 `SourceContext`|4419|
|[`syntax`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L153)|`Syntax#5`|`Enum` 的消息项，承载 `Syntax`|4419|

### [`EnumValue`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L157) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `EnumValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L159)|`string#1`|名称|4419|
|[`number`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L161)|`int32#2`|`EnumValue` 的消息项，承载 `int32`|4419|
|[`options`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L163)|`repeated Option#3`|可选配置|4419|

### [`Option`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L168) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Option`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L173)|`string#1`|名称|4419|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/type.proto#L178)|`Any#2`|`Option` 的消息项，承载 `Any`|4419|

## 4426 · [`samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util。上游：—。下游：`4381`、`4405`、`4427`。

### [`FieldMaskTree`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc#L178) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `FieldMaskTree`；代表操作：`FieldMaskTree`、`~FieldMaskTree`、`MergeFromFieldMask`、`MergeToFieldMask`、`AddPath`、`IntersectPath`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`root_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc#L255)|`Node`|`FieldMaskTree` 的成员，承载 `Node`|4426|

### [`FieldMaskTree.Node`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc#L220) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `FieldMaskTree.Node`；代表操作：`Node`、`~Node`、`ClearChildren`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`children`](../../../samples/Windows/proto/protobuf/google/protobuf/util/field_mask_util.cc#L233)|`std::map<string, Node*>`|`FieldMaskTree.Node` 的成员，承载 `std::map<string, Node*>`|4426|

## 4435 · [`samples/Windows/proto/protobuf/google/protobuf/util/internal/expecting_objectwriter.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/expecting_objectwriter.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal。上游：—。下游：`3006`、`4374`、`4449`。

### [`MockObjectWriter`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/expecting_objectwriter.h#L69) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal · `MockObjectWriter`；基类 / 接口：`: public ObjectWriter`；代表操作：`MockObjectWriter`、`MOCK_METHOD1`、`MOCK_METHOD0`、`MOCK_METHOD2`。

### [`ExpectingObjectWriter`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/expecting_objectwriter.h#L89) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal · `ExpectingObjectWriter`；基类 / 接口：`: public ObjectWriter`；代表操作：`ExpectingObjectWriter`、`StartObject(StringPiece name)`、`EndObject()`、`StartList(StringPiece name)`、`EndList()`、`RenderBool(StringPiece name, bool value)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mock_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/expecting_objectwriter.h#L228)|`MockObjectWriter*`|`ExpectingObjectWriter` 的成员，承载 `MockObjectWriter*`|4435|

## 4439 · [`samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal。上游：`4438`、`4440`、`4442`。下游：`4370`、`4374`。

### [`JsonEscaping`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L42) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal · `JsonEscaping`；代表操作：`JsonEscaping`、`~JsonEscaping`、`Escape`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kMinHighSurrogate`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L47)|`uint16`|`JsonEscaping` 的成员，承载 `uint16`|4439|
|[`kMaxHighSurrogate`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L52)|`uint16`|`JsonEscaping` 的成员，承载 `uint16`|4439|
|[`kMinLowSurrogate`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L57)|`uint16`|`JsonEscaping` 的成员，承载 `uint16`|4439|
|[`kMaxLowSurrogate`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L62)|`uint16`|`JsonEscaping` 的成员，承载 `uint16`|4439|
|[`kMinSupplementaryCodePoint`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L66)|`uint32`|`JsonEscaping` 的成员，承载 `uint32`|4439|
|[`kMinCodePoint`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L70)|`uint32`|`JsonEscaping` 的成员，承载 `uint32`|4439|
|[`kMaxCodePoint`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/json_escaping.h#L74)|`uint32`|`JsonEscaping` 的成员，承载 `uint32`|4439|

## 4445 · [`samples/Windows/proto/protobuf/google/protobuf/util/internal/mock_error_listener.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/mock_error_listener.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal。上游：—。下游：`3006`、`4400`、`4434`、`4444`。

### [`MockErrorListener`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/mock_error_listener.h#L44) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal · `MockErrorListener`；基类 / 接口：`: public ErrorListener`；代表操作：`MockErrorListener`、`~MockErrorListener`、`MOCK_METHOD3`、`MOCK_METHOD2`。

## 4446 · [`samples/Windows/proto/protobuf/google/protobuf/util/internal/object_location_tracker.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/object_location_tracker.h)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal。上游：`4450`、`4454`。下游：`4374`、`4444`、`string`。

### [`ObjectLocationTracker`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/object_location_tracker.h#L45) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal · `ObjectLocationTracker`；基类 / 接口：`: public LocationTrackerInterface`；代表操作：`ObjectLocationTracker`、`~ObjectLocationTracker`、`ToString`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

## 4451 · [`samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal。上游：`4450`、`4455`。下游：`deque`、`4276`、`4306`、`4320`、`4370`、`4374`、`4376`、`4430`、`4434`、`4456`、`4458`、`4469`、`string`、`vector`。

### [`SizeInfo`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.h#L237) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal · `SizeInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pos`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.h#L238)|`int`|`SizeInfo` 的成员，承载 `int`|4451|
|[`size`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/proto_writer.h#L239)|`int`|大小|4451|

## 4457 · [`samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal。上游：—。下游：`map`、`4374`、`4381`、`4394`、`4397`、`4400`、`4418`、`4458`、`4460`、`set`。

### [`TypeInfoForTypeResolver`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc#L51) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util / internal · `TypeInfoForTypeResolver`；基类 / 接口：`: public TypeInfo`；代表操作：`TypeInfoForTypeResolver`、`~TypeInfoForTypeResolver`、`ResolveTypeUrl`、`GetTypeByTypeUrl( StringPiece type_url) const`、`GetEnumByTypeUrl( StringPiece type_url) const`、`FindField( const google::protobuf::Type* type, StringPiece camel_case_name) const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type_resolver_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc#L158)|`TypeResolver*`|`TypeInfoForTypeResolver` 的成员，承载 `TypeResolver*`|4457|
|[`string_storage_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc#L162)|`std::set<string>`|`TypeInfoForTypeResolver` 的成员，承载 `std::set<string>`|4457|
|[`cached_types_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc#L164)|`std::map<StringPiece, StatusOrType>`|`TypeInfoForTypeResolver` 的成员，承载 `std::map<StringPiece, StatusOrType>`|4457|
|[`cached_enums_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc#L165)|`std::map<StringPiece, StatusOrEnum>`|`TypeInfoForTypeResolver` 的成员，承载 `std::map<StringPiece, StatusOrEnum>`|4457|
|[`indexed_types_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/internal/type_info.cc#L168)|`std::map<const google::protobuf::Type*, CamelCaseNameTable>`|`TypeInfoForTypeResolver` 的成员，承载 `std::map<const google::protobuf::Type*, CamelCaseNameTable>`|4457|

## 4461 · [`samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util。上游：—。下游：`google/protobuf/any.proto`、`google/protobuf/duration.proto`、`google/protobuf/field_mask.proto`、`google/protobuf/struct.proto`、`google/protobuf/timestamp.proto`、`google/protobuf/unittest.proto`、`google/protobuf/wrappers.proto`。

### [`MessageType`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L51) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `MessageType`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L52)|`int32#1`|`MessageType` 的消息项，承载 `int32`|4461|

### [`TestMessage`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L55) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestMessage`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L56)|`bool#1`|`TestMessage` 的消息项，承载 `bool`|4461|
|[`int32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L57)|`int32#2`|`TestMessage` 的消息项，承载 `int32`|4461|
|[`int64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L58)|`int64#3`|`TestMessage` 的消息项，承载 `int64`|4461|
|[`uint32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L59)|`uint32#4`|`TestMessage` 的消息项，承载 `uint32`|4461|
|[`uint64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L60)|`uint64#5`|`TestMessage` 的消息项，承载 `uint64`|4461|
|[`float_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L61)|`float#6`|`TestMessage` 的消息项，承载 `float`|4461|
|[`double_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L62)|`double#7`|`TestMessage` 的消息项，承载 `double`|4461|
|[`string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L63)|`string#8`|`TestMessage` 的消息项，承载 `string`|4461|
|[`bytes_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L64)|`bytes#9`|`TestMessage` 的消息项，承载 `bytes`|4461|
|[`enum_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L65)|`EnumType#10`|`TestMessage` 的消息项，承载 `EnumType`|4461|
|[`message_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L66)|`MessageType#11`|`TestMessage` 的消息项，承载 `MessageType`|4461|
|[`repeated_bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L68)|`repeated bool#21`|`TestMessage` 的消息项，承载 `repeated bool`|4461|
|[`repeated_int32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L69)|`repeated int32#22`|`TestMessage` 的消息项，承载 `repeated int32`|4461|
|[`repeated_int64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L70)|`repeated int64#23`|`TestMessage` 的消息项，承载 `repeated int64`|4461|
|[`repeated_uint32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L71)|`repeated uint32#24`|`TestMessage` 的消息项，承载 `repeated uint32`|4461|
|[`repeated_uint64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L72)|`repeated uint64#25`|`TestMessage` 的消息项，承载 `repeated uint64`|4461|
|[`repeated_float_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L73)|`repeated float#26`|`TestMessage` 的消息项，承载 `repeated float`|4461|
|[`repeated_double_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L74)|`repeated double#27`|`TestMessage` 的消息项，承载 `repeated double`|4461|
|[`repeated_string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L75)|`repeated string#28`|`TestMessage` 的消息项，承载 `repeated string`|4461|
|[`repeated_bytes_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L76)|`repeated bytes#29`|`TestMessage` 的消息项，承载 `repeated bytes`|4461|
|[`repeated_enum_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L77)|`repeated EnumType#30`|`TestMessage` 的消息项，承载 `repeated EnumType`|4461|
|[`repeated_message_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L78)|`repeated MessageType#31`|`TestMessage` 的消息项，承载 `repeated MessageType`|4461|

### [`TestOneof`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L81) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestOneof`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`oneof_int32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L89)|`int32#1`|`TestOneof` 的消息项，承载 `int32`|4461|
|[`oneof_string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L90)|`string#2`|`TestOneof` 的消息项，承载 `string`|4461|
|[`oneof_bytes_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L91)|`bytes#3`|`TestOneof` 的消息项，承载 `bytes`|4461|
|[`oneof_enum_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L92)|`EnumType#4`|`TestOneof` 的消息项，承载 `EnumType`|4461|
|[`oneof_message_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L93)|`MessageType#5`|`TestOneof` 的消息项，承载 `MessageType`|4461|

### [`TestMap`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L97) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestMap`；代表操作：—。

### [`TestNestedMap`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L106) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestNestedMap`；代表操作：—。

### [`TestWrapper`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L116) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestWrapper`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L117)|`google.protobuf.BoolValue#1`|`TestWrapper` 的消息项，承载 `google.protobuf.BoolValue`|4461|
|[`int32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L118)|`google.protobuf.Int32Value#2`|`TestWrapper` 的消息项，承载 `google.protobuf.Int32Value`|4461|
|[`int64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L119)|`google.protobuf.Int64Value#3`|`TestWrapper` 的消息项，承载 `google.protobuf.Int64Value`|4461|
|[`uint32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L120)|`google.protobuf.UInt32Value#4`|`TestWrapper` 的消息项，承载 `google.protobuf.UInt32Value`|4461|
|[`uint64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L121)|`google.protobuf.UInt64Value#5`|`TestWrapper` 的消息项，承载 `google.protobuf.UInt64Value`|4461|
|[`float_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L122)|`google.protobuf.FloatValue#6`|`TestWrapper` 的消息项，承载 `google.protobuf.FloatValue`|4461|
|[`double_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L123)|`google.protobuf.DoubleValue#7`|`TestWrapper` 的消息项，承载 `google.protobuf.DoubleValue`|4461|
|[`string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L124)|`google.protobuf.StringValue#8`|`TestWrapper` 的消息项，承载 `google.protobuf.StringValue`|4461|
|[`bytes_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L125)|`google.protobuf.BytesValue#9`|`TestWrapper` 的消息项，承载 `google.protobuf.BytesValue`|4461|
|[`repeated_bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L127)|`repeated google.protobuf.BoolValue#11`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.BoolValue`|4461|
|[`repeated_int32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L128)|`repeated google.protobuf.Int32Value#12`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.Int32Value`|4461|
|[`repeated_int64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L129)|`repeated google.protobuf.Int64Value#13`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.Int64Value`|4461|
|[`repeated_uint32_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L130)|`repeated google.protobuf.UInt32Value#14`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.UInt32Value`|4461|
|[`repeated_uint64_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L131)|`repeated google.protobuf.UInt64Value#15`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.UInt64Value`|4461|
|[`repeated_float_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L132)|`repeated google.protobuf.FloatValue#16`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.FloatValue`|4461|
|[`repeated_double_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L133)|`repeated google.protobuf.DoubleValue#17`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.DoubleValue`|4461|
|[`repeated_string_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L134)|`repeated google.protobuf.StringValue#18`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.StringValue`|4461|
|[`repeated_bytes_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L135)|`repeated google.protobuf.BytesValue#19`|`TestWrapper` 的消息项，承载 `repeated google.protobuf.BytesValue`|4461|

### [`TestTimestamp`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L138) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestTimestamp`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L139)|`google.protobuf.Timestamp#1`|`TestTimestamp` 的消息项，承载 `google.protobuf.Timestamp`|4461|
|[`repeated_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L140)|`repeated google.protobuf.Timestamp#2`|`TestTimestamp` 的消息项，承载 `repeated google.protobuf.Timestamp`|4461|

### [`TestDuration`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L143) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestDuration`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L144)|`google.protobuf.Duration#1`|`TestDuration` 的消息项，承载 `google.protobuf.Duration`|4461|
|[`repeated_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L145)|`repeated google.protobuf.Duration#2`|`TestDuration` 的消息项，承载 `repeated google.protobuf.Duration`|4461|

### [`TestFieldMask`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L148) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestFieldMask`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L149)|`google.protobuf.FieldMask#1`|`TestFieldMask` 的消息项，承载 `google.protobuf.FieldMask`|4461|

### [`TestStruct`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L152) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestStruct`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L153)|`google.protobuf.Struct#1`|`TestStruct` 的消息项，承载 `google.protobuf.Struct`|4461|
|[`repeated_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L154)|`repeated google.protobuf.Struct#2`|`TestStruct` 的消息项，承载 `repeated google.protobuf.Struct`|4461|

### [`TestAny`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L157) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestAny`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L158)|`google.protobuf.Any#1`|`TestAny` 的消息项，承载 `google.protobuf.Any`|4461|
|[`repeated_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L159)|`repeated google.protobuf.Any#2`|`TestAny` 的消息项，承载 `repeated google.protobuf.Any`|4461|

### [`TestValue`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L162) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L163)|`google.protobuf.Value#1`|`TestValue` 的消息项，承载 `google.protobuf.Value`|4461|
|[`repeated_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L164)|`repeated google.protobuf.Value#2`|`TestValue` 的消息项，承载 `repeated google.protobuf.Value`|4461|

### [`TestListValue`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L167) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestListValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L168)|`google.protobuf.ListValue#1`|`TestListValue` 的消息项，承载 `google.protobuf.ListValue`|4461|
|[`repeated_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L169)|`repeated google.protobuf.ListValue#2`|`TestListValue` 的消息项，承载 `repeated google.protobuf.ListValue`|4461|

### [`TestBoolValue`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L172) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestBoolValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bool_value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L173)|`bool#1`|`TestBoolValue` 的消息项，承载 `bool`|4461|

### [`TestCustomJsonName`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L177) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestCustomJsonName`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L178)|`int32#1`|`TestCustomJsonName` 的消息项，承载 `int32`|4461|

### [`TestExtensions`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L181) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `TestExtensions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`extensions`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_format_proto3.proto#L182)|`.protobuf_unittest.TestAllExtensions#1`|`TestExtensions` 的消息项，承载 `.protobuf_unittest.TestAllExtensions`|4461|

## 4462 · [`samples/Windows/proto/protobuf/google/protobuf/util/json_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.cc)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util。上游：—。下游：`4306`、`4318`、`4370`、`4374`、`4395`、`4432`、`4434`、`4441`、`4443`、`4453`、`4455`、`4463`、`4469`、`4471`。

### [`StatusErrorListener`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.cc#L114) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `StatusErrorListener`；基类 / 接口：`: public converter::ErrorListener`；代表操作：`StatusErrorListener`、`~StatusErrorListener`、`GetStatus`、`InvalidName`、`InvalidValue`、`MissingField`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`status_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.cc#L143)|`util::Status`|`StatusErrorListener` 的成员，承载 `util::Status`|4462|

## 4463 · [`samples/Windows/proto/protobuf/google/protobuf/util/json_util.h`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util。上游：`4462`。下游：`4332`、`4370`、`4469`。

### [`JsonParseOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h#L48) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `JsonParseOptions`；代表操作：`JsonParseOptions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ignore_unknown_fields`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h#L50)|`bool`|`JsonParseOptions` 的成员，承载 `bool`|4463|

### [`JsonPrintOptions`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h#L55) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `JsonPrintOptions`；代表操作：`JsonPrintOptions`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`add_whitespace`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h#L58)|`bool`|`JsonPrintOptions` 的成员，承载 `bool`|4463|
|[`always_print_primitive_fields`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h#L63)|`bool`|`JsonPrintOptions` 的成员，承载 `bool`|4463|
|[`always_print_enums_as_ints`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h#L66)|`bool`|`JsonPrintOptions` 的成员，承载 `bool`|4463|
|[`preserve_proto_field_names`](../../../samples/Windows/proto/protobuf/google/protobuf/util/json_util.h#L68)|`bool`|`JsonPrintOptions` 的成员，承载 `bool`|4463|

## 4464 · [`samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util。上游：—。下游：`algorithm`、`memory`、`4264`、`4286`、`4312`、`4318`、`4320`、`4371`、`4374`、`4379`、`4391`、`4402`、`4405`、`4413`、`4425`、`4465`、`utility`。

### [`MessageDifferencer::MultipleFieldsMapKeyComparator`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L71) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `MessageDifferencer::MultipleFieldsMapKeyComparator`；基类 / 接口：`: public MessageDifferencer::MapKeyComparator`；代表操作：`MultipleFieldsMapKeyComparator`、`IsMatch`、`IsMatchInternal`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`message_differencer_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L148)|`MessageDifferencer*`|`MessageDifferencer::MultipleFieldsMapKeyComparator` 的成员，承载 `MessageDifferencer*`|4464|
|[`key_field_paths_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L149)|`std::vector<std::vector<const FieldDescriptor*> >`|`MessageDifferencer::MultipleFieldsMapKeyComparator` 的成员，承载 `std::vector<std::vector<const FieldDescriptor*> >`|4464|

### [`UnknownFieldOrdering`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1010) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `UnknownFieldOrdering`；代表操作：`operator()`。

### [`MaximumMatcher`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1265) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `MaximumMatcher`；代表操作：`MaximumMatcher`、`FindMaximumMatch`、`Match`、`FindArgumentPathDFS`、`GOOGLE_DISALLOW_EVIL_CONSTRUCTORS`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count1_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1293)|`int`|`MaximumMatcher` 的成员，承载 `int`|4464|
|[`count2_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1294)|`int`|`MaximumMatcher` 的成员，承载 `int`|4464|
|[`match_callback_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1295)|`google::protobuf::scoped_ptr<NodeMatchCallback>`|`MaximumMatcher` 的成员，承载 `google::protobuf::scoped_ptr<NodeMatchCallback>`|4464|
|[`cached_match_results_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1296)|`std::map<std::pair<int, int>, bool>`|`MaximumMatcher` 的成员，承载 `std::map<std::pair<int, int>, bool>`|4464|
|[`match_list1_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1297)|`std::vector<int>*`|`MaximumMatcher` 的成员，承载 `std::vector<int>*`|4464|
|[`match_list2_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/message_differencer.cc#L1298)|`std::vector<int>*`|`MaximumMatcher` 的成员，承载 `std::vector<int>*`|4464|

## 4470 · [`samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.cc)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util。上游：—。下游：`4276`、`4278`、`4394`、`4405`、`4418`、`4460`、`4469`、`4471`、`4478`。

### [`DescriptorPoolTypeResolver`](../../../samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.cc#L57) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google / util · `DescriptorPoolTypeResolver`；基类 / 接口：`: public TypeResolver`；代表操作：`DescriptorPoolTypeResolver`、`ResolveMessageType`、`ResolveEnumType`、`ConvertDescriptor`、`ConvertMessageOptions`、`ConvertFieldDescriptor`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`url_prefix_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.cc#L234)|`string`|`DescriptorPoolTypeResolver` 的成员，承载 `string`|4470|
|[`pool_`](../../../samples/Windows/proto/protobuf/google/protobuf/util/type_resolver_util.cc#L235)|`DescriptorPool*`|`DescriptorPoolTypeResolver` 的成员，承载 `DescriptorPool*`|4470|

## 4472 · [`samples/Windows/proto/protobuf/google/protobuf/wire_format.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`4276`、`4278`、`4286`、`4306`、`4318`、`4320`、`4327`、`4374`、`4379`、`4402`、`4421`、`4473`、`4476`、`stack`、`string`、`vector`。

### [`MapKeySorter`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format.cc#L900) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapKeySorter`；代表操作：`SortKey`。

### [`MapKeySorter.MapKeyComparator`](../../../samples/Windows/proto/protobuf/google/protobuf/wire_format.cc#L918) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `MapKeySorter.MapKeyComparator`；代表操作：`operator()`。

## 4477 · [`samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc) †

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：`algorithm`、`4276`、`4299`、`4306`、`4341`、`4374`、`4387`、`4389`、`4473`、`4476`、`4478`。

### [`DoubleValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L22) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DoubleValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<DoubleValue>`；代表操作：—。

### [`FloatValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L24) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FloatValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<FloatValue>`；代表操作：—。

### [`Int64ValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L26) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Int64ValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Int64Value>`；代表操作：—。

### [`UInt64ValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L28) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UInt64ValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<UInt64Value>`；代表操作：—。

### [`Int32ValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L30) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Int32ValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<Int32Value>`；代表操作：—。

### [`UInt32ValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L32) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UInt32ValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<UInt32Value>`；代表操作：—。

### [`BoolValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L34) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `BoolValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<BoolValue>`；代表操作：—。

### [`StringValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L36) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StringValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<StringValue>`；代表操作：—。

### [`BytesValueDefaultTypeInternal`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L38) · class_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `BytesValueDefaultTypeInternal`；基类 / 接口：`: public ::google::protobuf::internal::ExplicitlyConstructed<BytesValue>`；代表操作：—。

### [`StaticDescriptorInitializer`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.pb.cc#L244) · struct_specifier

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StaticDescriptorInitializer`；代表操作：`StaticDescriptorInitializer`。

## 4479 · [`samples/Windows/proto/protobuf/google/protobuf/wrappers.proto`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto)

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google。上游：—。下游：—。

### [`DoubleValue`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L51) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `DoubleValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L53)|`double#1`|`DoubleValue` 的消息项，承载 `double`|4479|

### [`FloatValue`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L59) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `FloatValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L61)|`float#1`|`FloatValue` 的消息项，承载 `float`|4479|

### [`Int64Value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L67) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Int64Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L69)|`int64#1`|`Int64Value` 的消息项，承载 `int64`|4479|

### [`UInt64Value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L75) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UInt64Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L77)|`uint64#1`|`UInt64Value` 的消息项，承载 `uint64`|4479|

### [`Int32Value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L83) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `Int32Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L85)|`int32#1`|`Int32Value` 的消息项，承载 `int32`|4479|

### [`UInt32Value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L91) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `UInt32Value`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L93)|`uint32#1`|`UInt32Value` 的消息项，承载 `uint32`|4479|

### [`BoolValue`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L99) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `BoolValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L101)|`bool#1`|`BoolValue` 的消息项，承载 `bool`|4479|

### [`StringValue`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L107) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `StringValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L109)|`string#1`|`StringValue` 的消息项，承载 `string`|4479|

### [`BytesValue`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L115) · message

Windows 样例 / 协议定义与编解码 / Protobuf 运行时 / google · `BytesValue`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/Windows/proto/protobuf/google/protobuf/wrappers.proto#L117)|`bytes#1`|`BytesValue` 的消息项，承载 `bytes`|4479|
