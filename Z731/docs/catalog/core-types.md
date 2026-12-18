# core · 类型和成员对照

[分卷索引](index.md) · [文件依赖](core-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 0015 · [`mars/app/app.h`](../../../mars/app/app.h) †

应用信息与回调。上游：`0017`、`0019`、`0022`、`0023`、`0024`、`0025`、`3438`、`3440`、`3454`、`3462`、`3465`、`3469`、`3471`、`3481`、`4133`、`4217`、`4795`。下游：`2741`、`memory`、`stdint.h`、`string`。

### [`AccountInfo`](../../../mars/app/app.h#L33) · struct_specifier

应用信息与回调 · `AccountInfo`；代表操作：`AccountInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uin`](../../../mars/app/app.h#L36)|`int64_t`|`AccountInfo` 的成员，承载 `int64_t`|0015|
|[`username`](../../../mars/app/app.h#L37)|`std::string`|`AccountInfo` 的成员，承载 `std::string`|0015|
|[`is_logoned`](../../../mars/app/app.h#L38)|`bool`|`AccountInfo` 的成员，承载 `bool`|0015|

### [`DeviceInfo`](../../../mars/app/app.h#L41) · struct_specifier

应用信息与回调 · `DeviceInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`devicename`](../../../mars/app/app.h#L42)|`std::string`|`DeviceInfo` 的成员，承载 `std::string`|0015|
|[`devicetype`](../../../mars/app/app.h#L43)|`std::string`|`DeviceInfo` 的成员，承载 `std::string`|0015|

### [`Callback`](../../../mars/app/app.h#L58) · class_specifier

应用信息与回调 · `Callback`；代表操作：`~Callback`、`GetProxyInfo`、`GetAppFilePath`、`GetAccountInfo`、`GetClientVersion`、`GetDeviceInfo`。

## 0019 · [`mars/app/app_manager.h`](../../../mars/app/app_manager.h)

应用信息与回调。上游：`0016`、`0018`、`0023`、`3438`、`3440`、`3448`、`3454`、`3462`、`3465`、`3469`、`3471`、`3481`。下游：`0015`、`2696`、`2698`、`2741`、`2902`、`3578`、`memory`、`thread`、`typeindex`、`unordered_map`。

### [`AppManager`](../../../mars/app/app_manager.h#L24) · class_specifier

应用信息与回调 · `AppManager`；基类 / 接口：`: public mars::boot::BaseManager`；代表操作：`AppManager`、`~AppManager`、`GetName`、`SetCallback`、`GetProxyInfo`、`GetAppFilePath`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/app/app_manager.h#L31)|`mars::boot::Context*`|`AppManager` 的成员，承载 `mars::boot::Context*`|0019|
|[`callback_`](../../../mars/app/app_manager.h#L77)|`Callback*`|`AppManager` 的成员，承载 `Callback*`|0019|
|[`proxy_info_`](../../../mars/app/app_manager.h#L78)|`mars::comm::ProxyInfo`|`AppManager` 的成员，承载 `mars::comm::ProxyInfo`|0019|
|[`got_proxy_`](../../../mars/app/app_manager.h#L79)|`bool`|`AppManager` 的成员，承载 `bool`|0019|
|[`slproxymutex_`](../../../mars/app/app_manager.h#L80)|`std::timed_mutex`|`AppManager` 的成员，承载 `std::timed_mutex`|0019|
|[`slproxythread_`](../../../mars/app/app_manager.h#L81)|`std::thread`|`AppManager` 的成员，承载 `std::thread`|0019|
|[`slproxytimetick_`](../../../mars/app/app_manager.h#L82)|`uint64_t`|`AppManager` 的成员，承载 `uint64_t`|0019|
|[`slproxycount_`](../../../mars/app/app_manager.h#L83)|`int`|`AppManager` 的成员，承载 `int`|0019|
|[`mutex_`](../../../mars/app/app_manager.h#L85)|`std::mutex`|`AppManager` 的成员，承载 `std::mutex`|0019|
|[`config_`](../../../mars/app/app_manager.h#L87)|`std::unordered_map<std::string, void*>`|`AppManager` 的成员，承载 `std::unordered_map<std::string, void*>`|0019|
|[`types_`](../../../mars/app/app_manager.h#L88)|`std::unordered_map<std::string, std::string>`|`AppManager` 的成员，承载 `std::unordered_map<std::string, std::string>`|0019|

## 0022 · [`mars/app/jni/app_manager_callback_wrapper.h`](../../../mars/app/jni/app_manager_callback_wrapper.h)

应用信息与回调 / 托管与原生桥接。上游：`0021`、`0023`。下游：`jni.h`、`0015`。

### [`AppManagerJniCallback`](../../../mars/app/jni/app_manager_callback_wrapper.h#L15) · class_specifier

应用信息与回调 / 托管与原生桥接 · `AppManagerJniCallback`；基类 / 接口：`: public Callback`；代表操作：`AppManagerJniCallback`、`~AppManagerJniCallback`、`GetProxyInfo`、`GetAppFilePath`、`GetAccountInfo`、`GetClientVersion`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`callback_inst_`](../../../mars/app/jni/app_manager_callback_wrapper.h#L21)|`jobject`|`AppManagerJniCallback` 的成员，承载 `jobject`|0022|
|[`callbacks_class_`](../../../mars/app/jni/app_manager_callback_wrapper.h#L22)|`jclass`|`AppManagerJniCallback` 的成员，承载 `jclass`|0022|

## 0023 · [`mars/app/jni/app_manager_wrapper.cc`](../../../mars/app/jni/app_manager_wrapper.cc) †

应用信息与回调 / 托管与原生桥接。上游：—。下游：`jni.h`、`0015`、`0019`、`0022`、`2698`、`2791`、`2793`、`2801`。

### [`JniAppManager`](../../../mars/app/jni/app_manager_wrapper.cc#L20) · class_specifier

应用信息与回调 / 托管与原生桥接 · `JniAppManager`；代表操作：`JniCreateAppManagerFromHandle`、`JniCreateAppManagerFromContext`、`JniOnDestroyAppManager`、`JniSetCallback`、`JniSetConfigBooleanValue`、`JniSetConfigIntValue`。

## 0026 · [`mars/app/src/traffic_statistics.h`](../../../mars/app/src/traffic_statistics.h)

应用信息与回调。上游：`0025`。下游：`0501`、`2220`、`2851`、`2893`。

### [`TrafficStatistics`](../../../mars/app/src/traffic_statistics.h#L21) · class_specifier

应用信息与回调 · `TrafficStatistics`；代表操作：`TrafficStatistics`、`~TrafficStatistics`、`Data`、`Flush`、`SetCallback`、`__ReportData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`report_timeout_`](../../../mars/app/src/traffic_statistics.h#L39)|`unsigned long`|`TrafficStatistics` 的成员，承载 `unsigned long`|0026|
|[`report_size_threshold_`](../../../mars/app/src/traffic_statistics.h#L40)|`unsigned int`|`TrafficStatistics` 的成员，承载 `unsigned int`|0026|
|[`func_report_flow_`](../../../mars/app/src/traffic_statistics.h#L43)|`boost::function<void(int32_t wifi_recv, int32_t wifi_send, int32_t mobile_recv, int32_t mobile_`|`TrafficStatistics` 的成员，承载 `boost::function<void(int32_t wifi_recv, int32_t wifi_send, int32_t mobile_recv, int32_t mobile_`|0026|
|[`wifi_recv_data_size_`](../../../mars/app/src/traffic_statistics.h#L45)|`unsigned int`|`TrafficStatistics` 的成员，承载 `unsigned int`|0026|
|[`wifi_send_data_size_`](../../../mars/app/src/traffic_statistics.h#L46)|`unsigned int`|`TrafficStatistics` 的成员，承载 `unsigned int`|0026|
|[`mobile_recv_data_size_`](../../../mars/app/src/traffic_statistics.h#L47)|`unsigned int`|`TrafficStatistics` 的成员，承载 `unsigned int`|0026|
|[`mobile_send_data_size_`](../../../mars/app/src/traffic_statistics.h#L48)|`unsigned int`|`TrafficStatistics` 的成员，承载 `unsigned int`|0026|
|[`last_report_time_`](../../../mars/app/src/traffic_statistics.h#L49)|`uint64_t`|`TrafficStatistics` 的成员，承载 `uint64_t`|0026|
|[`mutex_`](../../../mars/app/src/traffic_statistics.h#L50)|`comm::Mutex`|`TrafficStatistics` 的成员，承载 `comm::Mutex`|0026|

## 0029 · [`mars/baseevent/active_logic.h`](../../../mars/baseevent/active_logic.h)

网络及前后台事件。上游：`0035`、`3420`、`3430`、`3438`、`3440`、`3454`、`3457`、`3459`、`3471`、`3482`、`3484`、`3491`、`3493`。下游：`2220`、`2712`、`2851`、`2893`、`memory`。

### [`ActiveLogic`](../../../mars/baseevent/active_logic.h#L33) · class_specifier

网络及前后台事件 · `ActiveLogic`；代表操作：`Instance`、`Release`、`ActiveLogic`、`~ActiveLogic`、`OnForeground`、`IsActive`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`SignalForeground`](../../../mars/baseevent/active_logic.h#L36)|`boost::signals2::signal<void(bool _isForeground)>`|`ActiveLogic` 的成员，承载 `boost::signals2::signal<void(bool _isForeground)>`|0029|
|[`SignalActive`](../../../mars/baseevent/active_logic.h#L37)|`boost::signals2::signal<void(bool _isactive)>`|`ActiveLogic` 的成员，承载 `boost::signals2::signal<void(bool _isactive)>`|0029|
|[`isforeground_`](../../../mars/baseevent/active_logic.h#L57)|`bool`|`ActiveLogic` 的成员，承载 `bool`|0029|
|[`isactive_`](../../../mars/baseevent/active_logic.h#L58)|`bool`|`ActiveLogic` 的成员，承载 `bool`|0029|
|[`alarm_`](../../../mars/baseevent/active_logic.h#L59)|`Alarm`|`ActiveLogic` 的成员，承载 `Alarm`|0029|
|[`lastforegroundchangetime_`](../../../mars/baseevent/active_logic.h#L60)|`uint64_t`|`ActiveLogic` 的成员，承载 `uint64_t`|0029|
|[`inst_`](../../../mars/baseevent/active_logic.h#L61)|`std::shared_ptr<ActiveLogic>`|`ActiveLogic` 的成员，承载 `std::shared_ptr<ActiveLogic>`|0029|

## 2696 · [`mars/boot/base_manager.h`](../../../mars/boot/base_manager.h)

管理器注册与查询。上游：`0019`、`2698`、`2699`、`3384`、`3494`。下游：`map`、`mutex`、`string`、`vector`。

### [`BaseManager`](../../../mars/boot/base_manager.h#L16) · class_specifier

管理器注册与查询 · `BaseManager`；代表操作：`~BaseManager`、`GetName`。

## 2698 · [`mars/boot/context.h`](../../../mars/boot/context.h) †

管理器注册与查询。上游：`0016`、`0019`、`0023`、`2697`、`2699`、`2712`、`3381`、`3384`、`3409`、`3420`、`3424`、`3431`、`3439`、`3441`、`3443`、`3445`、`3449`、`3451`、`3453`、`3455`、`3457`、`3459`、`3463`、`3466`、`3470`、`3472`、`3482`、`3494`。下游：`atomic`、`map`、`2696`、`memory`、`mutex`、`string`、`vector`。

### [`Context`](../../../mars/boot/context.h#L22) · class_specifier

管理器注册与查询 · `Context`；代表操作：`Context`、`~Context`、`Init`、`UnInit`、`SetContextId`、`DestroyContext`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CreateContext`](../../../mars/boot/context.h#L34)|`Context*`|`Context` 的成员，承载 `Context*`|2698|
|[`is_init_`](../../../mars/boot/context.h#L89)|`bool`|`Context` 的成员，承载 `bool`|2698|
|[`context_id_`](../../../mars/boot/context.h#L90)|`std::string`|`Context` 的成员，承载 `std::string`|2698|
|[`mutex_`](../../../mars/boot/context.h#L91)|`std::recursive_mutex`|`Context` 的成员，承载 `std::recursive_mutex`|2698|
|[`manager_map_`](../../../mars/boot/context.h#L92)|`std::map<std::string, void*>`|`Context` 的成员，承载 `std::map<std::string, void*>`|2698|
|[`java_clazz_name_c_clazz_name_map_`](../../../mars/boot/context.h#L93)|`std::map<std::string, std::string>`|`Context` 的成员，承载 `std::map<std::string, std::string>`|2698|
|[`s_context_map_`](../../../mars/boot/context.h#L96)|`std::map<std::string, Context*>`|`Context` 的成员，承载 `std::map<std::string, Context*>`|2698|
|[`s_mutex_`](../../../mars/boot/context.h#L97)|`std::recursive_mutex`|`Context` 的成员，承载 `std::recursive_mutex`|2698|
|[`s_context_index`](../../../mars/boot/context.h#L98)|`std::atomic<int>`|`Context` 的成员，承载 `std::atomic<int>`|2698|

## 2699 · [`mars/boot/jni/context_wrapper.cc`](../../../mars/boot/jni/context_wrapper.cc) †

管理器注册与查询 / 托管与原生桥接。上游：—。下游：`jni.h`、`2696`、`2698`、`2791`、`2793`、`2990`。

### [`JniContext`](../../../mars/boot/jni/context_wrapper.cc#L18) · class_specifier

管理器注册与查询 / 托管与原生桥接 · `JniContext`；代表操作：`JniCreateContext`、`JniCreateContextFromHandle`、`JniOnDestroyContext`、`JniInit`、`JniUnInit`、`JniAddManager`。

## 2712 · [`mars/comm/alarm.h`](../../../mars/comm/alarm.h) †

公共运行时。上游：`0018`、`0029`、`2711`、`2715`、`2834`、`2946`、`2954`、`2955`、`3405`、`3439`、`3441`、`3482`、`3491`、`3493`。下游：`0133`、`2698`、`2726`、`2810`、`2990`。

### [`Alarm`](../../../mars/comm/alarm.h#L45) · class_specifier

公共运行时 · `Alarm`；代表操作：`Alarm`、`~Alarm`、`onAlarmImpl`、`SetType`、`__StartWakeLock`、`SetStartAlarmWakeLock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/comm/alarm.h#L138)|`mars::boot::Context*`|`Alarm` 的成员，承载 `mars::boot::Context*`|2712|
|[`target_`](../../../mars/comm/alarm.h#L139)|`Runnable*`|`Alarm` 的成员，承载 `Runnable*`|2712|
|[`reg_async_`](../../../mars/comm/alarm.h#L140)|`MessageQueue::ScopeRegister`|`Alarm` 的成员，承载 `MessageQueue::ScopeRegister`|2712|
|[`broadcast_msg_id_`](../../../mars/comm/alarm.h#L141)|`MessageQueue::MessagePost_t`|`Alarm` 的成员，承载 `MessageQueue::MessagePost_t`|2712|
|[`runthread_`](../../../mars/comm/alarm.h#L142)|`Thread`|`Alarm` 的成员，承载 `Thread`|2712|
|[`inthread_`](../../../mars/comm/alarm.h#L143)|`bool`|`Alarm` 的成员，承载 `bool`|2712|
|[`seq_`](../../../mars/comm/alarm.h#L145)|`int64_t`|`Alarm` 的成员，承载 `int64_t`|2712|
|[`status_`](../../../mars/comm/alarm.h#L146)|`int`|`Alarm` 的成员，承载 `int`|2712|
|[`after_`](../../../mars/comm/alarm.h#L148)|`int`|`Alarm` 的成员，承载 `int`|2712|
|[`starttime_`](../../../mars/comm/alarm.h#L149)|`uint64_t`|`Alarm` 的成员，承载 `uint64_t`|2712|
|[`endtime_`](../../../mars/comm/alarm.h#L150)|`uint64_t`|`Alarm` 的成员，承载 `uint64_t`|2712|
|[`reg_`](../../../mars/comm/alarm.h#L152)|`MessageQueue::ScopeRegister`|`Alarm` 的成员，承载 `MessageQueue::ScopeRegister`|2712|
|[`wakelock_`](../../../mars/comm/alarm.h#L154)|`WakeUpLock*`|`Alarm` 的成员，承载 `WakeUpLock*`|2712|
|[`type_`](../../../mars/comm/alarm.h#L155)|`int`|`Alarm` 的成员，承载 `int`|2712|

## 2715 · [`mars/comm/alarm/alarm_manager.h`](../../../mars/comm/alarm/alarm_manager.h)

公共运行时 / 定时唤醒。上游：`2711`、`2714`。下游：`2712`。

### [`Callback`](../../../mars/comm/alarm/alarm_manager.h#L13) · class_specifier

公共运行时 / 定时唤醒 · `Callback`；代表操作：`startAlarm`、`stopAlarm`。

### [`AlarmManager`](../../../mars/comm/alarm/alarm_manager.h#L23) · class_specifier

公共运行时 / 定时唤醒 · `AlarmManager`；基类 / 接口：`: public mars::boot::BaseManager`；代表操作：`AlarmManager`、`~AlarmManager`、`GetName`、`SetCallback`、`IsAlarmCallbackSet`、`StartAlarm`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/comm/alarm/alarm_manager.h#L36)|`mars::boot::Context*`|`AlarmManager` 的成员，承载 `mars::boot::Context*`|2715|
|[`alarm_callback_`](../../../mars/comm/alarm/alarm_manager.h#L37)|`Callback*`|`AlarmManager` 的成员，承载 `Callback*`|2715|

## 2717 · [`mars/comm/alarm/jni/alarm_manager_callback_wrapper.h`](../../../mars/comm/alarm/jni/alarm_manager_callback_wrapper.h)

公共运行时 / 定时唤醒 / 托管与原生桥接。上游：`2716`。下游：`jni.h`、`mars/alarm/alarm_manager.h`。

### [`AlarmManagerJniCallback`](../../../mars/comm/alarm/jni/alarm_manager_callback_wrapper.h#L14) · class_specifier

公共运行时 / 定时唤醒 / 托管与原生桥接 · `AlarmManagerJniCallback`；基类 / 接口：`: public Callback`；代表操作：`AlarmManagerJniCallback`、`~AlarmManagerJniCallback`、`startAlarm`、`stopAlarm`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`callback_inst_`](../../../mars/comm/alarm/jni/alarm_manager_callback_wrapper.h#L20)|`jobject`|`AlarmManagerJniCallback` 的成员，承载 `jobject`|2717|
|[`callbacks_class_`](../../../mars/comm/alarm/jni/alarm_manager_callback_wrapper.h#L21)|`jclass`|`AlarmManagerJniCallback` 的成员，承载 `jclass`|2717|

## 2720 · [`mars/comm/android/dumpcrash_stack.h`](../../../mars/comm/android/dumpcrash_stack.h)

公共运行时 / Android 平台适配。上游：`2719`。下游：`string`、`vector`。

### [`DumpCrashStack`](../../../mars/comm/android/dumpcrash_stack.h#L26) · class_specifier

公共运行时 / Android 平台适配 · `DumpCrashStack`；代表操作：`DumpCrashStack`、`~DumpCrashStack`、`Dump`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`vecdump_`](../../../mars/comm/android/dumpcrash_stack.h#L37)|`std::vector<std::string>`|`DumpCrashStack` 的成员，承载 `std::vector<std::string>`|2720|

## 2726 · [`mars/comm/android/wakeuplock.h`](../../../mars/comm/android/wakeuplock.h)

公共运行时 / Android 平台适配。上游：`2712`、`2725`、`3448`、`3465`。下游：`stdint.h`。

### [`WakeUpLock`](../../../mars/comm/android/wakeuplock.h#L30) · class_specifier

公共运行时 / Android 平台适配 · `WakeUpLock`；代表操作：`WakeUpLock`、`~WakeUpLock`、`Lock`、`Unlock`、`IsLocking`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`object_`](../../../mars/comm/android/wakeuplock.h#L41)|`void*`|`WakeUpLock` 的成员，承载 `void*`|2726|

## 2727 · [`mars/comm/anr.cc`](../../../mars/comm/anr.cc) †

公共运行时。上游：—。下游：`algorithm`、`inttypes.h`、`2721`、`2728`、`2804`、`2892`、`2898`、`2902`、`2990`、`vector`。

### [`startup`](../../../mars/comm/anr.cc#L204) · class_specifier

公共运行时 · `startup`；代表操作：`startup`、`~startup`。

## 2728 · [`mars/comm/anr.h`](../../../mars/comm/anr.h) †

公共运行时。上游：`0016`、`2727`、`2809`。下游：`2220`、`string`。

### [`check_content`](../../../mars/comm/anr.h#L33) · struct_specifier

公共运行时 · `check_content`；代表操作：`operator<`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/comm/anr.h#L34)|`uintptr_t`|`check_content` 的成员，承载 `uintptr_t`|2728|
|[`file`](../../../mars/comm/anr.h#L35)|`std::string`|`check_content` 的成员，承载 `std::string`|2728|
|[`func`](../../../mars/comm/anr.h#L36)|`std::string`|`check_content` 的成员，承载 `std::string`|2728|
|[`line`](../../../mars/comm/anr.h#L37)|`int`|`check_content` 的成员，承载 `int`|2728|
|[`timeout`](../../../mars/comm/anr.h#L38)|`int`|超时配置|2728|
|[`tid`](../../../mars/comm/anr.h#L39)|`intmax_t`|`check_content` 的成员，承载 `intmax_t`|2728|
|[`start_time`](../../../mars/comm/anr.h#L41)|`uint64_t`|`check_content` 的成员，承载 `uint64_t`|2728|
|[`end_time`](../../../mars/comm/anr.h#L42)|`uint64_t`|`check_content` 的成员，承载 `uint64_t`|2728|
|[`start_tickcount`](../../../mars/comm/anr.h#L44)|`uint64_t`|`check_content` 的成员，承载 `uint64_t`|2728|
|[`used_cpu_time`](../../../mars/comm/anr.h#L45)|`uint64_t`|`check_content` 的成员，承载 `uint64_t`|2728|
|[`call_id`](../../../mars/comm/anr.h#L47)|`int`|`check_content` 的成员，承载 `int`|2728|
|[`extra_info`](../../../mars/comm/anr.h#L49)|`void*`|`check_content` 的成员，承载 `void*`|2728|

### [`scope_anr`](../../../mars/comm/anr.h#L58) · class_specifier

公共运行时 · `scope_anr`；代表操作：`scope_anr`、`~scope_anr`、`anr`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file_`](../../../mars/comm/anr.h#L70)|`char*`|`scope_anr` 的成员，承载 `char*`|2728|
|[`func_`](../../../mars/comm/anr.h#L71)|`char*`|`scope_anr` 的成员，承载 `char*`|2728|
|[`line_`](../../../mars/comm/anr.h#L72)|`int`|`scope_anr` 的成员，承载 `int`|2728|
|[`call_id_`](../../../mars/comm/anr.h#L73)|`int`|`scope_anr` 的成员，承载 `int`|2728|
|[`extra_info_`](../../../mars/comm/anr.h#L74)|`void*`|`scope_anr` 的成员，承载 `void*`|2728|

## 2732 · [`mars/comm/autobuffer.h`](../../../mars/comm/autobuffer.h)

公共运行时。上游：`0024`、`2731`、`2733`、`2761`、`2785`、`2796`、`2852`、`2869`、`2872`、`2876`、`2878`、`2880`、`3072`、`3374`、`3394`、`3402`、`3406`、`3407`、`3410`、`3419`、`3421`、`3425`、`3438`、`3443`、`3446`、`3447`、`3448`、`3463`、`3464`、`3465`、`3473`、`3488`、`3490`、`3492`、`3542`、`3562`、`3566`、`3570`、`3572`、`3574`、`4134`、`4136`、`4137`、`4142`、`4216`、`4218`、`4222`、`4250`、`4251`、`4253`、`4699`、`4796`、`4798`、`4799`、`4804`、`4838`。下游：`string.h`、`sys/types.h`。

### [`AutoBuffer`](../../../mars/comm/autobuffer.h#L19) · class_specifier

公共运行时 · `AutoBuffer`；代表操作：`AutoBuffer`、`~AutoBuffer`、`AllocWrite`、`AddCapacity`、`Write`、`Read`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Ptr`](../../../mars/comm/autobuffer.h#L100)|`void*`|`AutoBuffer` 的成员，承载 `void*`|2732|
|[`PosPtr`](../../../mars/comm/autobuffer.h#L101)|`void*`|`AutoBuffer` 的成员，承载 `void*`|2732|
|[`Ptr`](../../../mars/comm/autobuffer.h#L102)|`void*`|`AutoBuffer` 的成员，承载 `void*`|2732|
|[`PosPtr`](../../../mars/comm/autobuffer.h#L103)|`void*`|`AutoBuffer` 的成员，承载 `void*`|2732|
|[`Detach`](../../../mars/comm/autobuffer.h#L112)|`void*`|`AutoBuffer` 的成员，承载 `void*`|2732|
|[`parray_`](../../../mars/comm/autobuffer.h#L124)|`unsigned char*`|`AutoBuffer` 的成员，承载 `unsigned char*`|2732|
|[`pos_`](../../../mars/comm/autobuffer.h#L125)|`off_t`|`AutoBuffer` 的成员，承载 `off_t`|2732|
|[`length_`](../../../mars/comm/autobuffer.h#L126)|`size_t`|`AutoBuffer` 的成员，承载 `size_t`|2732|
|[`capacity_`](../../../mars/comm/autobuffer.h#L127)|`size_t`|`AutoBuffer` 的成员，承载 `size_t`|2732|
|[`malloc_unitsize_`](../../../mars/comm/autobuffer.h#L128)|`size_t`|`AutoBuffer` 的成员，承载 `size_t`|2732|

### [`copy_wrapper_helper<AutoBuffer>`](../../../mars/comm/autobuffer.h#L137) · class_specifier

公共运行时 · `copy_wrapper_helper<AutoBuffer>`；代表操作：`copy_constructor`、`destructor`。

## 2733 · [`mars/comm/basepacker.cc`](../../../mars/comm/basepacker.cc)

公共运行时。上游：—。下游：`2710`、`2730`、`2732`、`2734`、`2848`、`2882`、`stdlib.h`。

### [`LongLinkPack`](../../../mars/comm/basepacker.cc#L28) · struct_specifier

公共运行时 · `LongLinkPack`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`magic`](../../../mars/comm/basepacker.cc#L29)|`unsigned char`|`LongLinkPack` 的成员，承载 `unsigned char`|2733|
|[`ver`](../../../mars/comm/basepacker.cc#L30)|`unsigned char`|`LongLinkPack` 的成员，承载 `unsigned char`|2733|
|[`head_length`](../../../mars/comm/basepacker.cc#L31)|`unsigned char`|`LongLinkPack` 的成员，承载 `unsigned char`|2733|
|[`url_length`](../../../mars/comm/basepacker.cc#L32)|`unsigned char`|`LongLinkPack` 的成员，承载 `unsigned char`|2733|
|[`total_length`](../../../mars/comm/basepacker.cc#L33)|`unsigned int`|`LongLinkPack` 的成员，承载 `unsigned int`|2733|
|[`sequence`](../../../mars/comm/basepacker.cc#L34)|`unsigned int`|`LongLinkPack` 的成员，承载 `unsigned int`|2733|
|[`hash`](../../../mars/comm/basepacker.cc#L35)|`unsigned int`|`LongLinkPack` 的成员，承载 `unsigned int`|2733|

### [`Endian`](../../../mars/comm/basepacker.cc#L39) · class_specifier

公共运行时 · `Endian`；代表操作：—。

### [`Endian<T, 1>`](../../../mars/comm/basepacker.cc#L42) · class_specifier

公共运行时 · `Endian<T, 1>`；代表操作：`hton`、`ntoh`。

### [`Endian<T, 2>`](../../../mars/comm/basepacker.cc#L53) · class_specifier

公共运行时 · `Endian<T, 2>`；代表操作：`hton`、`ntoh`。

### [`Endian<T, 4>`](../../../mars/comm/basepacker.cc#L64) · class_specifier

公共运行时 · `Endian<T, 4>`；代表操作：`hton`、`ntoh`。

## 2738 · [`mars/comm/cache_with_timeout.h`](../../../mars/comm/cache_with_timeout.h)

公共运行时。上游：—。下游：`cinttypes`、`2883`、`2902`、`2990`、`mutex`。

### [`CacheWithTimeout`](../../../mars/comm/cache_with_timeout.h#L16) · class_specifier

公共运行时 · `CacheWithTimeout`；代表操作：`CacheWithTimeout`、`DeleteTimeOut`、`Update`、`Hit`、`GetIf`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`timeout_ms_`](../../../mars/comm/cache_with_timeout.h#L60)|`uint64_t`|`CacheWithTimeout` 的成员，承载 `uint64_t`|2738|
|[`cache_`](../../../mars/comm/cache_with_timeout.h#L62)|`std::vector<TWithTime>`|`CacheWithTimeout` 的成员，承载 `std::vector<TWithTime>`|2738|
|[`mtx_`](../../../mars/comm/cache_with_timeout.h#L63)|`std::mutex`|`CacheWithTimeout` 的成员，承载 `std::mutex`|2738|

## 2739 · [`mars/comm/channel.h`](../../../mars/comm/channel.h)

公共运行时。上游：`2740`、`3569`。下游：`cinttypes`、`condition_variable`、`list`。

### [`Channel`](../../../mars/comm/channel.h#L17) · class_specifier

公共运行时 · `Channel`；代表操作：`Channel`、`Send`、`RecvWithTimeoutMs`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list_`](../../../mars/comm/channel.h#L45)|`std::list<T>`|`Channel` 的成员，承载 `std::list<T>`|2739|
|[`mtx_`](../../../mars/comm/channel.h#L46)|`std::mutex`|`Channel` 的成员，承载 `std::mutex`|2739|
|[`cv_`](../../../mars/comm/channel.h#L47)|`std::condition_variable`|`Channel` 的成员，承载 `std::condition_variable`|2739|
|[`capacity_`](../../../mars/comm/channel.h#L48)|`uint64_t`|`Channel` 的成员，承载 `uint64_t`|2739|
|[`INT32_MAX`](../../../mars/comm/channel.h#L48)|`uint64_t`|`Channel` 的成员，承载 `uint64_t`|2739|

## 2741 · [`mars/comm/comm_data.h`](../../../mars/comm/comm_data.h) †

公共运行时。上游：`0015`、`0017`、`0019`、`2854`、`2855`、`3438`、`3460`、`3473`、`3495`。下游：`cstdint`、`string`。

### [`ProxyInfo`](../../../mars/comm/comm_data.h#L38) · class_specifier

公共运行时 · `ProxyInfo`；代表操作：`ProxyInfo`、`operator==`、`IsValid`、`IsAddressValid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/comm/comm_data.h#L70)|`ProxyType`|类型|2741|
|[`host`](../../../mars/comm/comm_data.h#L71)|`std::string`|目标主机|2741|
|[`ip`](../../../mars/comm/comm_data.h#L72)|`std::string`|`ProxyInfo` 的成员，承载 `std::string`|2741|
|[`port`](../../../mars/comm/comm_data.h#L73)|`uint16_t`|端口|2741|
|[`username`](../../../mars/comm/comm_data.h#L74)|`std::string`|`ProxyInfo` 的成员，承载 `std::string`|2741|
|[`password`](../../../mars/comm/comm_data.h#L75)|`std::string`|`ProxyInfo` 的成员，承载 `std::string`|2741|

### [`ConnRecord`](../../../mars/comm/comm_data.h#L82) · struct_specifier

公共运行时 · `ConnRecord`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`biz`](../../../mars/comm/comm_data.h#L83)|`BizType`|`ConnRecord` 的成员，承载 `BizType`|2741|
|[`proto`](../../../mars/comm/comm_data.h#L84)|`ProtoType`|`ConnRecord` 的成员，承载 `ProtoType`|2741|
|[`succeed`](../../../mars/comm/comm_data.h#L85)|`bool`|`ConnRecord` 的成员，承载 `bool`|2741|
|[`begin_timestamp_ms`](../../../mars/comm/comm_data.h#L86)|`uint64_t`|`ConnRecord` 的成员，承载 `uint64_t`|2741|
|[`cost_ms`](../../../mars/comm/comm_data.h#L87)|`unsigned`|`ConnRecord` 的成员，承载 `unsigned`|2741|
|[`nettype`](../../../mars/comm/comm_data.h#L88)|`int`|`ConnRecord` 的成员，承载 `int`|2741|

## 2743 · [`mars/comm/comm_frequency_limit.h`](../../../mars/comm/comm_frequency_limit.h)

公共运行时。上游：`2742`、`3452`、`3458`。下游：`cstddef`、`list`、`stdint.h`。

### [`CommFrequencyLimit`](../../../mars/comm/comm_frequency_limit.h#L28) · class_specifier

公共运行时 · `CommFrequencyLimit`；代表操作：`CommFrequencyLimit`、`~CommFrequencyLimit`、`Check`、`__DelOlderTouchTime`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count_`](../../../mars/comm/comm_frequency_limit.h#L42)|`size_t`|`CommFrequencyLimit` 的成员，承载 `size_t`|2743|
|[`time_span_`](../../../mars/comm/comm_frequency_limit.h#L43)|`uint64_t`|`CommFrequencyLimit` 的成员，承载 `uint64_t`|2743|
|[`touch_times_`](../../../mars/comm/comm_frequency_limit.h#L44)|`std::list<uint64_t>`|`CommFrequencyLimit` 的成员，承载 `std::list<uint64_t>`|2743|

## 2747 · [`mars/comm/corepattern/coreservice_base.h`](../../../mars/comm/corepattern/coreservice_base.h)

公共运行时 / 通用设计模式。上游：`2746`、`2750`、`2752`。下游：`2748`、`vector`。

### [`CoreServiceBase`](../../../mars/comm/corepattern/coreservice_base.h#L31) · class_specifier

公共运行时 / 通用设计模式 · `CoreServiceBase`；基类 / 接口：`: public ServiceBase`；代表操作：`CoreServiceBase`、`~CoreServiceBase`、`Service()`、`__StartupCreater`、`__FirstGetCreater`、`__Creater`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_services`](../../../mars/comm/corepattern/coreservice_base.h#L56)|`TServicesMap`|`CoreServiceBase` 的成员，承载 `TServicesMap`|2747|
|[`m_publicservices`](../../../mars/comm/corepattern/coreservice_base.h#L57)|`TServicesMap`|`CoreServiceBase` 的成员，承载 `TServicesMap`|2747|
|[`m_releasevec`](../../../mars/comm/corepattern/coreservice_base.h#L58)|`std::vector<ServiceBase*>`|`CoreServiceBase` 的成员，承载 `std::vector<ServiceBase*>`|2747|

## 2748 · [`mars/comm/corepattern/service_base.h`](../../../mars/comm/corepattern/service_base.h)

公共运行时 / 通用设计模式。上游：`2747`、`2754`、`2756`、`2758`。下游：`map`、`set`、`string`。

### [`ServiceBase`](../../../mars/comm/corepattern/service_base.h#L32) · class_specifier

公共运行时 / 通用设计模式 · `ServiceBase`；代表操作：`~ServiceBase`、`DependServices`、`ServiceName() const`、`ServiceBase`、`_Service()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_servicename`](../../../mars/comm/corepattern/service_base.h#L56)|`std::string`|`ServiceBase` 的成员，承载 `std::string`|2748|
|[`m_dependservices`](../../../mars/comm/corepattern/service_base.h#L57)|`TServicesMap`|`ServiceBase` 的成员，承载 `TServicesMap`|2748|

## 2750 · [`mars/comm/corepattern/test/TestCoreService.h`](../../../mars/comm/corepattern/test/TestCoreService.h)

公共运行时 / 通用设计模式 / 单元测试。上游：`2749`、`2751`、`2753`、`2759`。下游：`2747`。

### [`TestCoreService`](../../../mars/comm/corepattern/test/TestCoreService.h#L27) · class_specifier

公共运行时 / 通用设计模式 / 单元测试 · `TestCoreService`；基类 / 接口：`: public design_patterns::CoreServiceBase`；代表操作：`TestCoreService`、`~TestCoreService`、`DEFINE_SERVICE`。

## 2752 · [`mars/comm/corepattern/test/TestCoreService2.h`](../../../mars/comm/corepattern/test/TestCoreService2.h)

公共运行时 / 通用设计模式 / 单元测试。上游：`2751`、`2755`、`2757`、`2759`。下游：`2747`。

### [`TestCoreService2`](../../../mars/comm/corepattern/test/TestCoreService2.h#L27) · class_specifier

公共运行时 / 通用设计模式 / 单元测试 · `TestCoreService2`；基类 / 接口：`: public design_patterns::CoreServiceBase`；代表操作：`TestCoreService2`、`~TestCoreService2`、`DEFINE_SERVICE`。

## 2754 · [`mars/comm/corepattern/test/TestService.h`](../../../mars/comm/corepattern/test/TestService.h)

公共运行时 / 通用设计模式 / 单元测试。上游：`2753`、`2755`、`2757`、`2759`。下游：`2748`。

### [`TestService`](../../../mars/comm/corepattern/test/TestService.h#L27) · class_specifier

公共运行时 / 通用设计模式 / 单元测试 · `TestService`；基类 / 接口：`: public design_patterns::ServiceBase`；代表操作：`TestService`、`~TestService`、`DEFINE_SERVICE`、`test`。

## 2756 · [`mars/comm/corepattern/test/TestService2.h`](../../../mars/comm/corepattern/test/TestService2.h)

公共运行时 / 通用设计模式 / 单元测试。上游：`2755`、`2757`、`2759`。下游：`2748`。

### [`TestService2`](../../../mars/comm/corepattern/test/TestService2.h#L27) · class_specifier

公共运行时 / 通用设计模式 / 单元测试 · `TestService2`；基类 / 接口：`: public design_patterns::ServiceBase`；代表操作：`TestService2`、`~TestService2`、`DEFINE_SERVICE`、`test2`。

## 2758 · [`mars/comm/corepattern/test/TestService3.h`](../../../mars/comm/corepattern/test/TestService3.h)

公共运行时 / 通用设计模式 / 单元测试。上游：`2757`、`2759`。下游：`2748`。

### [`TestService3`](../../../mars/comm/corepattern/test/TestService3.h#L27) · class_specifier

公共运行时 / 通用设计模式 / 单元测试 · `TestService3`；基类 / 接口：`: public design_patterns::ServiceBase`；代表操作：`TestService3`、`~TestService3`、`DEFINE_SERVICE`、`test2`。

## 2760 · [`mars/comm/coroutine/coro_async.h`](../../../mars/comm/coroutine/coro_async.h)

公共运行时 / 协程切换。上游：`2764`、`2794`。下游：`0555`、`2763`、`2898`。

### [`WaitThread`](../../../mars/comm/coroutine/coro_async.h#L18) · class_specifier

公共运行时 / 协程切换 · `WaitThread`；代表操作：`WaitThread`、`~WaitThread`、`operator()`、`Cancel`、`operator=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`thread_`](../../../mars/comm/coroutine/coro_async.h#L149)|`mars::comm::Thread`|`WaitThread` 的成员，承载 `mars::comm::Thread`|2760|
|[`wrapper_`](../../../mars/comm/coroutine/coro_async.h#L150)|`std::shared_ptr<Wrapper_>`|`WaitThread` 的成员，承载 `std::shared_ptr<Wrapper_>`|2760|

### [`WaitThread.Wrapper_`](../../../mars/comm/coroutine/coro_async.h#L20) · struct_specifier

公共运行时 / 协程切换 · `WaitThread.Wrapper_`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex`](../../../mars/comm/coroutine/coro_async.h#L21)|`mars::comm::Mutex`|`WaitThread.Wrapper_` 的成员，承载 `mars::comm::Mutex`|2760|
|[`message_timeout`](../../../mars/comm/coroutine/coro_async.h#L22)|`mars::comm::mq::MessagePost_t`|`WaitThread.Wrapper_` 的成员，承载 `mars::comm::mq::MessagePost_t`|2760|
|[`message_running`](../../../mars/comm/coroutine/coro_async.h#L23)|`mars::comm::mq::MessagePost_t`|`WaitThread.Wrapper_` 的成员，承载 `mars::comm::mq::MessagePost_t`|2760|
|[`wrapper`](../../../mars/comm/coroutine/coro_async.h#L24)|`boost::intrusive_ptr<Wrapper>`|`WaitThread.Wrapper_` 的成员，承载 `boost::intrusive_ptr<Wrapper>`|2760|
|[`status`](../../../mars/comm/coroutine/coro_async.h#L25)|`int`|状态|2760|

## 2761 · [`mars/comm/coroutine/coro_socket.cc`](../../../mars/comm/coroutine/coro_socket.cc)

公共运行时 / 协程切换。上游：—。下游：`climits`、`list`、`0555`、`2732`、`2762`、`2763`、`2844`、`2852`、`2854`、`2864`、`2872`、`2892`、`2902`、`2990`。

### [`TaskInfo`](../../../mars/comm/coroutine/coro_socket.cc#L35) · struct_specifier

公共运行时 / 协程切换 · `TaskInfo`；代表操作：`TaskInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wrapper_`](../../../mars/comm/coroutine/coro_socket.cc#L41)|`boost::intrusive_ptr<Wrapper>`|`TaskInfo` 的成员，承载 `boost::intrusive_ptr<Wrapper>`|2761|
|[`abs_timeout_`](../../../mars/comm/coroutine/coro_socket.cc#L43)|`tickcount_t`|`TaskInfo` 的成员，承载 `tickcount_t`|2761|

### [`Multiplexing`](../../../mars/comm/coroutine/coro_socket.cc#L46) · class_specifier

公共运行时 / 协程切换 · `Multiplexing`；代表操作：`Multiplexing`、`Add`、`Run`、`operator=`、`__Before`、`__After`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex_`](../../../mars/comm/coroutine/coro_socket.cc#L118)|`Mutex`|`Multiplexing` 的成员，承载 `Mutex`|2761|
|[`breaker_`](../../../mars/comm/coroutine/coro_socket.cc#L119)|`::SocketBreaker`|`Multiplexing` 的成员，承载 `::SocketBreaker`|2761|
|[`poll_`](../../../mars/comm/coroutine/coro_socket.cc#L120)|`::SocketPoll`|`Multiplexing` 的成员，承载 `::SocketPoll`|2761|
|[`tasks_`](../../../mars/comm/coroutine/coro_socket.cc#L121)|`std::list<TaskInfo*>`|`Multiplexing` 的成员，承载 `std::list<TaskInfo*>`|2761|

## 2762 · [`mars/comm/coroutine/coro_socket.h`](../../../mars/comm/coroutine/coro_socket.h)

公共运行时 / 协程切换。上游：`2761`。下游：`2765`、`2810`、`2855`、`2866`、`2867`、`2882`、`2900`。

### [`SocketSelect`](../../../mars/comm/coroutine/coro_socket.h#L48) · class_specifier

公共运行时 / 协程切换 · `SocketSelect`；基类 / 接口：`: public ::SocketSelect`；代表操作：`SocketSelect`、`~SocketSelect`、`Select`。

### [`SocketPoll`](../../../mars/comm/coroutine/coro_socket.h#L65) · class_specifier

公共运行时 / 协程切换 · `SocketPoll`；基类 / 接口：`: public ::SocketPoll`；代表操作：`SocketPoll`、`~SocketPoll`、`Poll`。

### [`RunloopCond`](../../../mars/comm/coroutine/coro_socket.h#L84) · class_specifier

公共运行时 / 协程切换 · `RunloopCond`；基类 / 接口：`: public mq::RunloopCond`；代表操作：`RunloopCond`、`~RunloopCond`、`Add`、`Wait`、`Notify`、`operator=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`multiplexing_`](../../../mars/comm/coroutine/coro_socket.h#L102)|`Multiplexing*`|`RunloopCond` 的成员，承载 `Multiplexing*`|2762|

## 2763 · [`mars/comm/coroutine/coroutine.h`](../../../mars/comm/coroutine/coroutine.h)

公共运行时 / 协程切换。上游：`2760`、`2761`、`2794`。下游：`0342`、`0555`、`2326`、`2730`、`2810`。

### [`Wrapper`](../../../mars/comm/coroutine/coroutine.h#L25) · class_specifier

公共运行时 / 协程切换 · `Wrapper`；基类 / 接口：`: public boost::intrusive_ref_counter<Wrapper>`；代表操作：`Yield`、`Resume`、`Wrapper`、`_Yield`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`handler_`](../../../mars/comm/coroutine/coroutine.h#L55)|`mars::comm::mq::MessageHandler_t`|`Wrapper` 的成员，承载 `mars::comm::mq::MessageHandler_t`|2763|
|[`pull_obj_ptr_`](../../../mars/comm/coroutine/coroutine.h#L56)|`pull_coro_t*`|`Wrapper` 的成员，承载 `pull_coro_t*`|2763|
|[`push_obj_`](../../../mars/comm/coroutine/coroutine.h#L57)|`push_coro_t`|`Wrapper` 的成员，承载 `push_coro_t`|2763|

### [`Coroutine`](../../../mars/comm/coroutine/coroutine.h#L98) · class_specifier

公共运行时 / 协程切换 · `Coroutine`；代表操作：`Coroutine`、`Start`、`Join`、`Notify`、`Wait`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wrapper_`](../../../mars/comm/coroutine/coroutine.h#L143)|`boost::intrusive_ptr<Wrapper>`|`Coroutine` 的成员，承载 `boost::intrusive_ptr<Wrapper>`|2763|

## 2764 · [`mars/comm/coroutine/dns.cc`](../../../mars/comm/coroutine/dns.cc)

公共运行时 / 协程切换。上游：—。下游：`2760`、`2765`、`2817`、`2864`、`2882`、`2892`、`2990`。

### [`dnsinfo`](../../../mars/comm/coroutine/dns.cc#L85) · struct_specifier

公共运行时 / 协程切换 · `dnsinfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`host_name`](../../../mars/comm/coroutine/dns.cc#L86)|`std::string`|`dnsinfo` 的成员，承载 `std::string`|2764|
|[`breaker`](../../../mars/comm/coroutine/dns.cc#L87)|`DNSBreaker*`|`dnsinfo` 的成员，承载 `DNSBreaker*`|2764|
|[`async_func`](../../../mars/comm/coroutine/dns.cc#L88)|`WaitThread*`|`dnsinfo` 的成员，承载 `WaitThread*`|2764|

## 2765 · [`mars/comm/coroutine/dns.h`](../../../mars/comm/coroutine/dns.h)

公共运行时 / 协程切换。上游：`2762`、`2764`。下游：`string`、`vector`。

### [`DNSBreaker`](../../../mars/comm/coroutine/dns.h#L16) · struct_specifier

公共运行时 / 协程切换 · `DNSBreaker`；代表操作：`DNSBreaker`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`isbreak`](../../../mars/comm/coroutine/dns.h#L19)|`bool`|`DNSBreaker` 的成员，承载 `bool`|2765|

### [`DNS`](../../../mars/comm/coroutine/dns.h#L24) · class_specifier

公共运行时 / 协程切换 · `DNS`；代表操作：`DNS`、`~DNS`、`GetHostByName`、`Cancel`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dnsfunc_`](../../../mars/comm/coroutine/dns.h#L41)|`DNSFunc`|`DNS` 的成员，承载 `DNSFunc`|2765|
|[`dnsinfo_vec_`](../../../mars/comm/coroutine/dns.h#L42)|`std::vector<dnsinfo>`|`DNS` 的成员，承载 `std::vector<dnsinfo>`|2765|

## 2773 · [`mars/comm/debugger/spy_base.h`](../../../mars/comm/debugger/spy_base.h)

公共运行时 / debugger。上游：—。下游：`map`、`0084`、`2851`、`string`。

### [`Spy`](../../../mars/comm/debugger/spy_base.h#L29) · class_specifier

公共运行时 / debugger · `Spy`；代表操作：`Spy`、`~Spy`、`Attach`、`Detach`、`Variable(const char* _key) const`、`This() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_this`](../../../mars/comm/debugger/spy_base.h#L61)|`void*`|`Spy` 的成员，承载 `void*`|2773|
|[`m_variablemap`](../../../mars/comm/debugger/spy_base.h#L62)|`std::map<const std::string, boost::any>`|`Spy` 的成员，承载 `std::map<const std::string, boost::any>`|2773|

### [`SpyCore`](../../../mars/comm/debugger/spy_base.h#L65) · class_specifier

公共运行时 / debugger · `SpyCore`；代表操作：`SINGLETON_INTRUSIVE`、`AddSpy`、`RemoveSpy`、`GetSpy(const void* _this) const`、`GetSpy(const char* _name) const`、`SpyCore`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_thismap`](../../../mars/comm/debugger/spy_base.h#L104)|`std::map<const void*, Spy*>`|`SpyCore` 的成员，承载 `std::map<const void*, Spy*>`|2773|
|[`m_strmap`](../../../mars/comm/debugger/spy_base.h#L105)|`std::map<const std::string, Spy*>`|`SpyCore` 的成员，承载 `std::map<const std::string, Spy*>`|2773|

## 2776 · [`mars/comm/debugger/test_spy_sample.h`](../../../mars/comm/debugger/test_spy_sample.h)

公共运行时 / debugger。上游：`2775`、`2777`。下游：—。

### [`Test_Spy_Sample`](../../../mars/comm/debugger/test_spy_sample.h#L23) · class_specifier

公共运行时 / debugger · `Test_Spy_Sample`；代表操作：`Test_Spy_Sample`、`~Test_Spy_Sample`、`TestFun0`、`TestFun2`、`__TestFun1`。

## 2778 · [`mars/comm/debugger/testspy.h`](../../../mars/comm/debugger/testspy.h)

公共运行时 / debugger。上游：`2775`、`2777`。下游：`2772`。

### [`TSpy`](../../../mars/comm/debugger/testspy.h#L25) · class_specifier

公共运行时 / debugger · `TSpy`；基类 / 接口：`: public Spy`；代表操作：`TSpy`、`SpyHookLogFunc`、`TestFun0`、`__TestFun1`、`__OnAttach`、`__OnDetach`。

## 2779 · [`mars/comm/dns/dns.cc`](../../../mars/comm/dns/dns.cc) †

公共运行时 / 域名解析。上游：—。下游：`2780`、`2804`、`2815`、`2817`、`2860`、`2864`、`2882`、`2891`、`2892`、`2898`、`2902`、`2990`。

### [`dnsinfo`](../../../mars/comm/dns/dns.cc#L45) · struct_specifier

公共运行时 / 域名解析 · `dnsinfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`threadid`](../../../mars/comm/dns/dns.cc#L46)|`thread_tid`|`dnsinfo` 的成员，承载 `thread_tid`|2779|
|[`dns`](../../../mars/comm/dns/dns.cc#L47)|`DNS*`|`dnsinfo` 的成员，承载 `DNS*`|2779|
|[`dns_func`](../../../mars/comm/dns/dns.cc#L49)|`std::function<std::vector<std::string>(const std::string& _host, bool _longlink_host, const std`|`dnsinfo` 的成员，承载 `std::function<std::vector<std::string>(const std::string& _host, bool _longlink_host, const std`|2779|
|[`host_name`](../../../mars/comm/dns/dns.cc#L50)|`std::string`|`dnsinfo` 的成员，承载 `std::string`|2779|
|[`result`](../../../mars/comm/dns/dns.cc#L51)|`std::vector<std::string>`|`dnsinfo` 的成员，承载 `std::vector<std::string>`|2779|
|[`status`](../../../mars/comm/dns/dns.cc#L52)|`int`|状态|2779|
|[`longlink_host`](../../../mars/comm/dns/dns.cc#L53)|`bool`|`dnsinfo` 的成员，承载 `bool`|2779|
|[`extra_info`](../../../mars/comm/dns/dns.cc#L54)|`std::map<std::string, std::string>`|`dnsinfo` 的成员，承载 `std::map<std::string, std::string>`|2779|

## 2780 · [`mars/comm/dns/dns.h`](../../../mars/comm/dns/dns.h) †

公共运行时 / 域名解析。上游：`0016`、`0018`、`2779`、`3399`、`3400`、`3457`。下游：`map`、`0501`、`string`、`vector`。

### [`DNSBreaker`](../../../mars/comm/dns/dns.h#L34) · struct_specifier

公共运行时 / 域名解析 · `DNSBreaker`；代表操作：`DNSBreaker`、`Clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`isbreak`](../../../mars/comm/dns/dns.h#L37)|`bool`|`DNSBreaker` 的成员，承载 `bool`|2780|
|[`dnsstatus`](../../../mars/comm/dns/dns.h#L38)|`int*`|`DNSBreaker` 的成员，承载 `int*`|2780|

### [`DNS`](../../../mars/comm/dns/dns.h#L46) · class_specifier

公共运行时 / 域名解析 · `DNS`；代表操作：`DNS`、`~DNS`、`GetHostByName`、`Cancel`、`SetMonitorFunc`、`SetDnsFunc`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dnsfunc_`](../../../mars/comm/dns/dns.h#L78)|`std::function<std::vector<std::string>(const std::string& _host, bool _longlink_host, const std`|`DNS` 的成员，承载 `std::function<std::vector<std::string>(const std::string& _host, bool _longlink_host, const std`|2780|
|[`monitor_func_`](../../../mars/comm/dns/dns.h#L79)|`boost::function<void(int _key)>`|`DNS` 的成员，承载 `boost::function<void(int _key)>`|2780|
|[`kDNSThreadIDError`](../../../mars/comm/dns/dns.h#L80)|`int`|`DNS` 的成员，承载 `int`|2780|

## 2782 · [`mars/comm/fd_info.h`](../../../mars/comm/fd_info.h) †

公共运行时。上游：`2781`、`2905`。下游：`list`、`string`。

### [`FDI`](../../../mars/comm/fd_info.h#L15) · struct_specifier

公共运行时 · `FDI`；代表操作：`IsSocket`、`IsFile`、`IsPipe`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fd`](../../../mars/comm/fd_info.h#L16)|`int`|`FDI` 的成员，承载 `int`|2782|
|[`type`](../../../mars/comm/fd_info.h#L17)|`int`|类型|2782|
|[`error`](../../../mars/comm/fd_info.h#L18)|`int`|`FDI` 的成员，承载 `int`|2782|
|[`path_or_name`](../../../mars/comm/fd_info.h#L19)|`std::string`|`FDI` 的成员，承载 `std::string`|2782|

### [`FDInfo`](../../../mars/comm/fd_info.h#L26) · class_specifier

公共运行时 · `FDInfo`；代表操作：`QueryFD`、`QueryFDInfo`、`PrettyFDInfo`。

## 2783 · [`mars/comm/has_member.h`](../../../mars/comm/has_member.h)

公共运行时。上游：—。下游：—。

### [`bool_type`](../../../mars/comm/has_member.h#L25) · struct_specifier

公共运行时 · `bool_type`；代表操作：—。

## 2784 · [`mars/comm/http.cc`](../../../mars/comm/http.cc)

公共运行时。上游：—。下游：`algorithm`、`cstddef`、`cstdint`、`2785`、`2886`、`2990`、`2994`、`stdio.h`、`stdlib.h`。

### [`TestChunkProvider`](../../../mars/comm/http.cc#L1234) · class_specifier

公共运行时 · `TestChunkProvider`；基类 / 接口：`: public IStreamBodyProvider`；代表操作：`TestChunkProvider`、`HaveData`、`Data`、`Eof`、`End`、`AddData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_buffer`](../../../mars/comm/http.cc#L1270)|`AutoBuffer`|`TestChunkProvider` 的成员，承载 `AutoBuffer`|2784|
|[`m_isEnd`](../../../mars/comm/http.cc#L1271)|`bool`|`TestChunkProvider` 的成员，承载 `bool`|2784|

### [`TestBodyReceiver`](../../../mars/comm/http.cc#L1274) · class_specifier

公共运行时 · `TestBodyReceiver`；基类 / 接口：`: public BodyReceiver`；代表操作：`TestBodyReceiver`、`~TestBodyReceiver`、`AppendData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/comm/http.cc#L1289)|`AutoBuffer`|缓冲区|2784|

## 2785 · [`mars/comm/http.h`](../../../mars/comm/http.h)

公共运行时。上游：`2784`、`2854`、`3075`、`3399`、`3402`、`3427`、`3460`、`3462`、`3463`、`4139`、`4220`、`4801`。下游：`list`、`map`、`2732`、`2886`、`string`。

### [`less`](../../../mars/comm/http.h#L32) · struct_specifier

公共运行时 · `less`；代表操作：`operator()`。

### [`RequestLine`](../../../mars/comm/http.h#L57) · class_specifier

公共运行时 · `RequestLine`；代表操作：`RequestLine`、`Method`、`Version`、`Url`、`ToString`、`FromString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kHttpMethodString`](../../../mars/comm/http.h#L72)|`char*`|`RequestLine` 的成员，承载 `char*`|2785|
|[`http_method_`](../../../mars/comm/http.h#L94)|`THttpMethod`|`RequestLine` 的成员，承载 `THttpMethod`|2785|
|[`req_url_`](../../../mars/comm/http.h#L95)|`std::string`|`RequestLine` 的成员，承载 `std::string`|2785|
|[`http_version_`](../../../mars/comm/http.h#L96)|`THttpVersion`|`RequestLine` 的成员，承载 `THttpVersion`|2785|

### [`StatusLine`](../../../mars/comm/http.h#L99) · class_specifier

公共运行时 · `StatusLine`；代表操作：`StatusLine`、`Version`、`StatusCode`、`ReasonPhrase`、`ToString`、`FromString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`http_version_`](../../../mars/comm/http.h#L120)|`THttpVersion`|`StatusLine` 的成员，承载 `THttpVersion`|2785|
|[`statuscode_`](../../../mars/comm/http.h#L121)|`int`|`StatusLine` 的成员，承载 `int`|2785|
|[`reason_phrase_`](../../../mars/comm/http.h#L122)|`std::string`|`StatusLine` 的成员，承载 `std::string`|2785|

### [`HeaderFields`](../../../mars/comm/http.h#L125) · class_specifier

公共运行时 · `HeaderFields`；代表操作：`MakeContentLength`、`MakeTransferEncodingChunked`、`MakeConnectionClose`、`MakeConnectionKeepalive`、`MakeAcceptAll`、`MakeAcceptEncodingDefalte`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`KStringHost`](../../../mars/comm/http.h#L142)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringAccept`](../../../mars/comm/http.h#L143)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringUserAgent`](../../../mars/comm/http.h#L144)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringCacheControl`](../../../mars/comm/http.h#L145)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringConnection`](../../../mars/comm/http.h#L146)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`kStringProxyConnection`](../../../mars/comm/http.h#L147)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`kStringProxyAuthorization`](../../../mars/comm/http.h#L148)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringContentType`](../../../mars/comm/http.h#L149)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringContentLength`](../../../mars/comm/http.h#L150)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringTransferEncoding`](../../../mars/comm/http.h#L151)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`kStringContentEncoding`](../../../mars/comm/http.h#L152)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringAcceptEncoding`](../../../mars/comm/http.h#L153)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringContentRange`](../../../mars/comm/http.h#L154)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringMicroMessenger`](../../../mars/comm/http.h#L155)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringRange`](../../../mars/comm/http.h#L156)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringLocation`](../../../mars/comm/http.h#L157)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringReferer`](../../../mars/comm/http.h#L158)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`kStringServer`](../../../mars/comm/http.h#L159)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`KStringKeepalive`](../../../mars/comm/http.h#L160)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`HeaderField`](../../../mars/comm/http.h#L166)|`char*`|`HeaderFields` 的成员，承载 `char*`|2785|
|[`headers_`](../../../mars/comm/http.h#L186)|`std::map<const std::string, std::string, less>`|`HeaderFields` 的成员，承载 `std::map<const std::string, std::string, less>`|2785|

### [`IBlockBodyProvider`](../../../mars/comm/http.h#L189) · class_specifier

公共运行时 · `IBlockBodyProvider`；代表操作：`~IBlockBodyProvider`、`Data`、`FillData`、`Length`。

### [`BufferBodyProvider`](../../../mars/comm/http.h#L198) · class_specifier

公共运行时 · `BufferBodyProvider`；基类 / 接口：`: public IBlockBodyProvider`；代表操作：`Data`、`FillData`、`Length`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer_`](../../../mars/comm/http.h#L226)|`AutoBuffer`|`BufferBodyProvider` 的成员，承载 `AutoBuffer`|2785|

### [`IStreamBodyProvider`](../../../mars/comm/http.h#L229) · class_specifier

公共运行时 · `IStreamBodyProvider`；代表操作：`~IStreamBodyProvider`、`HaveData`、`Data`、`Eof`、`AppendHeader`、`AppendTail`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`EofData`](../../../mars/comm/http.h#L237)|`char*`|`IStreamBodyProvider` 的成员，承载 `char*`|2785|

### [`Builder`](../../../mars/comm/http.h#L244) · class_specifier

公共运行时 · `Builder`；代表操作：`Builder`、`~Builder`、`BlockBody`、`StreamBody`、`HeaderToBuffer`、`HttpToBuffer`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`BlockBody`](../../../mars/comm/http.h#L264)|`IBlockBodyProvider*`|`Builder` 的成员，承载 `IBlockBodyProvider*`|2785|
|[`StreamBody`](../../../mars/comm/http.h#L265)|`IStreamBodyProvider*`|`Builder` 的成员，承载 `IStreamBodyProvider*`|2785|
|[`BlockBody`](../../../mars/comm/http.h#L266)|`IBlockBodyProvider*`|`Builder` 的成员，承载 `IBlockBodyProvider*`|2785|
|[`StreamBody`](../../../mars/comm/http.h#L267)|`IStreamBodyProvider*`|`Builder` 的成员，承载 `IStreamBodyProvider*`|2785|
|[`csmode_`](../../../mars/comm/http.h#L273)|`TCsMode`|`Builder` 的成员，承载 `TCsMode`|2785|
|[`statusline_`](../../../mars/comm/http.h#L275)|`StatusLine`|`Builder` 的成员，承载 `StatusLine`|2785|
|[`requestline_`](../../../mars/comm/http.h#L276)|`RequestLine`|`Builder` 的成员，承载 `RequestLine`|2785|
|[`headfields_`](../../../mars/comm/http.h#L278)|`HeaderFields`|`Builder` 的成员，承载 `HeaderFields`|2785|
|[`blockbody_`](../../../mars/comm/http.h#L280)|`IBlockBodyProvider*`|`Builder` 的成员，承载 `IBlockBodyProvider*`|2785|
|[`streambody_`](../../../mars/comm/http.h#L281)|`IStreamBodyProvider*`|`Builder` 的成员，承载 `IStreamBodyProvider*`|2785|
|[`is_manage_body_`](../../../mars/comm/http.h#L282)|`bool`|`Builder` 的成员，承载 `bool`|2785|

### [`BodyReceiver`](../../../mars/comm/http.h#L285) · class_specifier

公共运行时 · `BodyReceiver`；代表操作：`BodyReceiver`、`~BodyReceiver`、`AppendData`、`EndData`、`Length`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`total_length_`](../../../mars/comm/http.h#L300)|`size_t`|`BodyReceiver` 的成员，承载 `size_t`|2785|

### [`MemoryBodyReceiver`](../../../mars/comm/http.h#L303) · class_specifier

公共运行时 · `MemoryBodyReceiver`；基类 / 接口：`: public BodyReceiver`；代表操作：`MemoryBodyReceiver`、`AppendData`、`EndData`。

### [`Parser`](../../../mars/comm/http.h#L318) · class_specifier

公共运行时 · `Parser`；代表操作：`Parser`、`~Parser`、`Recv`、`RecvStatus`、`CsMode`、`FirstLineReady`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`recvstatus_`](../../../mars/comm/http.h#L368)|`TRecvStatus`|`Parser` 的成员，承载 `TRecvStatus`|2785|
|[`recvbuf_`](../../../mars/comm/http.h#L369)|`AutoBuffer`|`Parser` 的成员，承载 `AutoBuffer`|2785|
|[`headerbuf_`](../../../mars/comm/http.h#L370)|`AutoBuffer`|`Parser` 的成员，承载 `AutoBuffer`|2785|
|[`response_header_ready_`](../../../mars/comm/http.h#L371)|`bool`|`Parser` 的成员，承载 `bool`|2785|
|[`csmode_`](../../../mars/comm/http.h#L372)|`TCsMode`|`Parser` 的成员，承载 `TCsMode`|2785|
|[`statusline_`](../../../mars/comm/http.h#L374)|`StatusLine`|`Parser` 的成员，承载 `StatusLine`|2785|
|[`requestline_`](../../../mars/comm/http.h#L375)|`RequestLine`|`Parser` 的成员，承载 `RequestLine`|2785|
|[`headfields_`](../../../mars/comm/http.h#L377)|`HeaderFields`|`Parser` 的成员，承载 `HeaderFields`|2785|
|[`bodyreceiver_`](../../../mars/comm/http.h#L379)|`BodyReceiver*`|`Parser` 的成员，承载 `BodyReceiver*`|2785|
|[`is_manage_body_`](../../../mars/comm/http.h#L380)|`bool`|`Parser` 的成员，承载 `bool`|2785|
|[`firstlinelength_`](../../../mars/comm/http.h#L381)|`size_t`|`Parser` 的成员，承载 `size_t`|2785|
|[`headerlength_`](../../../mars/comm/http.h#L382)|`size_t`|`Parser` 的成员，承载 `size_t`|2785|

### [`URLFactory`](../../../mars/comm/http.h#L389) · class_specifier

公共运行时 · `URLFactory`；代表操作：`URLFactory`、`AddKeyValue`、`GetUrl`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cgi_`](../../../mars/comm/http.h#L410)|`std::string`|`URLFactory` 的成员，承载 `std::string`|2785|
|[`kvs_`](../../../mars/comm/http.h#L411)|`std::map<std::string, std::string>`|`URLFactory` 的成员，承载 `std::map<std::string, std::string>`|2785|

### [`StringBody`](../../../mars/comm/http.h#L414) · class_specifier

公共运行时 · `StringBody`；基类 / 接口：`: public http::BodyReceiver`；代表操作：`StringBody`、`AppendData`。

## 2786 · [`mars/comm/ini.h`](../../../mars/comm/ini.h)

公共运行时。上游：`3475`、`3509`。下游：`ctype.h`、`map`、`2730`、`2884`、`stdint.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`。

### [`INI`](../../../mars/comm/ini.h#L60) · class_specifier

公共运行时 · `INI`；代表操作：`INI`、`~INI`、`Create`、`Select`、`CurrentKeys`、`FileName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`BUFFER_SIZE`](../../../mars/comm/ini.h#L360)|`unsigned int`|`INI` 的成员，承载 `unsigned int`|2786|
|[`currentsection`](../../../mars/comm/ini.h#L362)|`std::string`|`INI` 的成员，承载 `std::string`|2786|
|[`sections`](../../../mars/comm/ini.h#L363)|`sections_t`|`INI` 的成员，承载 `sections_t`|2786|
|[`filename`](../../../mars/comm/ini.h#L365)|`std::string`|`INI` 的成员，承载 `std::string`|2786|

## 2787 · [`mars/comm/jni/comm.h`](../../../mars/comm/jni/comm.h)

公共运行时 / 托管与原生桥接。上游：—。下游：`cstdlib`、`cstring`、`jni.h`。

### [`ByteArrayFromJava`](../../../mars/comm/jni/comm.h#L12) · class_specifier

公共运行时 / 托管与原生桥接 · `ByteArrayFromJava`；代表操作：`~ByteArrayFromJava`、`ByteArrayFromJava`、`GetPtr()`、`GetLen`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/comm/jni/comm.h#L14)|`unsigned char*`|`ByteArrayFromJava` 的成员，承载 `unsigned char*`|2787|
|[`len`](../../../mars/comm/jni/comm.h#L15)|`unsigned int`|`ByteArrayFromJava` 的成员，承载 `unsigned int`|2787|
|[`jData`](../../../mars/comm/jni/comm.h#L16)|`jbyteArray`|`ByteArrayFromJava` 的成员，承载 `jbyteArray`|2787|
|[`cls`](../../../mars/comm/jni/comm.h#L17)|`jclass`|`ByteArrayFromJava` 的成员，承载 `jclass`|2787|
|[`mEnv`](../../../mars/comm/jni/comm.h#L18)|`JNIEnv*`|`ByteArrayFromJava` 的成员，承载 `JNIEnv*`|2787|

### [`IntArrayFromJava`](../../../mars/comm/jni/comm.h#L69) · class_specifier

公共运行时 / 托管与原生桥接 · `IntArrayFromJava`；代表操作：`~IntArrayFromJava`、`IntArrayFromJava`、`GetPtr()`、`GetCount`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/comm/jni/comm.h#L71)|`int*`|`IntArrayFromJava` 的成员，承载 `int*`|2787|
|[`count`](../../../mars/comm/jni/comm.h#L72)|`unsigned int`|计数|2787|
|[`jData`](../../../mars/comm/jni/comm.h#L73)|`jintArray`|`IntArrayFromJava` 的成员，承载 `jintArray`|2787|
|[`cls`](../../../mars/comm/jni/comm.h#L74)|`jclass`|`IntArrayFromJava` 的成员，承载 `jclass`|2787|
|[`mEnv`](../../../mars/comm/jni/comm.h#L75)|`JNIEnv*`|`IntArrayFromJava` 的成员，承载 `JNIEnv*`|2787|

## 2788 · [`mars/comm/jni/ifaddrs.cc`](../../../mars/comm/jni/ifaddrs.cc)

公共运行时 / 托管与原生桥接。上游：—。下游：`android/api-level.h`、`dlfcn.h`、`errno.h`、`linux/netlink.h`、`linux/rtnetlink.h`、`2730`、`2789`、`net/if_arp.h`、`netinet/in.h`、`netpacket/packet.h`、`stddef.h`、`stdlib.h`、`string.h`、`sys/socket.h`、`unistd.h`。

### [`NetlinkList`](../../../mars/comm/jni/ifaddrs.cc#L43) · struct_specifier

公共运行时 / 托管与原生桥接 · `NetlinkList`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_next`](../../../mars/comm/jni/ifaddrs.cc#L44)|`struct NetlinkList*`|`NetlinkList` 的成员，承载 `struct NetlinkList*`|2788|
|[`m_data`](../../../mars/comm/jni/ifaddrs.cc#L45)|`struct nlmsghdr*`|`NetlinkList` 的成员，承载 `struct nlmsghdr*`|2788|
|[`m_size`](../../../mars/comm/jni/ifaddrs.cc#L46)|`unsigned int`|`NetlinkList` 的成员，承载 `unsigned int`|2788|

### [`ScopedDL`](../../../mars/comm/jni/ifaddrs.cc#L584) · class_specifier

公共运行时 / 托管与原生桥接 · `ScopedDL`；代表操作：`ScopedDL`、`~ScopedDL`、`GetSymbol`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`handle_`](../../../mars/comm/jni/ifaddrs.cc#L608)|`void*`|`ScopedDL` 的成员，承载 `void*`|2788|

## 2790 · [`mars/comm/jni/jnicat/jnicat_core.cpp`](../../../mars/comm/jni/jnicat/jnicat_core.cpp) †

公共运行时 / 托管与原生桥接 / jnicat。上游：—。下游：`android/log.h`、`2791`。

### [`jobject_compare_t`](../../../mars/comm/jni/jnicat/jnicat_core.cpp#L529) · struct_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jobject_compare_t`；代表操作：`jobject_compare_t`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`env_`](../../../mars/comm/jni/jnicat/jnicat_core.cpp#L541)|`JNIEnv*`|`jobject_compare_t` 的成员，承载 `JNIEnv*`|2790|
|[`obj_`](../../../mars/comm/jni/jnicat/jnicat_core.cpp#L542)|`jobject`|`jobject_compare_t` 的成员，承载 `jobject`|2790|

## 2791 · [`mars/comm/jni/jnicat/jnicat_core.h`](../../../mars/comm/jni/jnicat/jnicat_core.h) †

公共运行时 / 托管与原生桥接 / jnicat。上游：`0021`、`0023`、`2699`、`2716`、`2790`、`3069`、`3376`、`3378`、`3422`、`3424`。下游：`cassert`、`cstdarg`、`cstring`、`jni.h`、`map`、`2843`、`mutex`、`pthread.h`、`string`、`type_traits`、`vector`。

### [`jcache`](../../../mars/comm/jni/jnicat/jnicat_core.h#L32) · class_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jcache`；代表操作：`release`、`init`、`set_auto_detach`、`is_auto_detach`、`set_exception_handler`、`check_exception`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`shared`](../../../mars/comm/jni/jnicat/jnicat_core.h#L41)|`jcache*`|`jcache` 的成员，承载 `jcache*`|2791|
|[`java_vm`](../../../mars/comm/jni/jnicat/jnicat_core.h#L45)|`JavaVM*`|`jcache` 的成员，承载 `JavaVM*`|2791|
|[`__get_field_map`](../../../mars/comm/jni/jnicat/jnicat_core.h#L77)|`field_map_t*`|`jcache` 的成员，承载 `field_map_t*`|2791|
|[`__get_method_map`](../../../mars/comm/jni/jnicat/jnicat_core.h#L78)|`method_map_t*`|`jcache` 的成员，承载 `method_map_t*`|2791|
|[`instance_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L85)|`jcache*`|`jcache` 的成员，承载 `jcache*`|2791|
|[`vm_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L87)|`JavaVM*`|`jcache` 的成员，承载 `JavaVM*`|2791|
|[`classmap_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L88)|`class_map_t`|`jcache` 的成员，承载 `class_map_t`|2791|
|[`fieldmap_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L89)|`class_field_map_t`|`jcache` 的成员，承载 `class_field_map_t`|2791|
|[`methodmap_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L90)|`class_method_map_t`|`jcache` 的成员，承载 `class_method_map_t`|2791|
|[`mutex_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L91)|`std::mutex`|`jcache` 的成员，承载 `std::mutex`|2791|
|[`is_auto_detach_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L92)|`bool`|`jcache` 的成员，承载 `bool`|2791|
|[`exception_handler_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L93)|`C2JavaExceptionHandler`|`jcache` 的成员，承载 `C2JavaExceptionHandler`|2791|

### [`is_j_arithmetic`](../../../mars/comm/jni/jnicat/jnicat_core.h#L138) · struct_specifier

公共运行时 / 托管与原生桥接 / jnicat · `is_j_arithmetic`；代表操作：—。

### [`is_c_arithmetic`](../../../mars/comm/jni/jnicat/jnicat_core.h#L147) · struct_specifier

公共运行时 / 托管与原生桥接 / jnicat · `is_c_arithmetic`；代表操作：—。

### [`jni_type_traits`](../../../mars/comm/jni/jnicat/jnicat_core.h#L349) · struct_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jni_type_traits`；代表操作：—。

### [`jni_type_traits<jstring>`](../../../mars/comm/jni/jnicat/jnicat_core.h#L355) · struct_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jni_type_traits<jstring>`；代表操作：—。

### [`jref`](../../../mars/comm/jni/jnicat/jnicat_core.h#L551) · class_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jref`；代表操作：`jref`、`~jref`、`value`、`set_value`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`env_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L599)|`JNIEnv*`|`jref` 的成员，承载 `JNIEnv*`|2791|
|[`obj_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L600)|`jobject`|`jref` 的成员，承载 `jobject`|2791|
|[`cls_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L601)|`jclass`|`jref` 的成员，承载 `jclass`|2791|
|[`fid_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L602)|`jfieldID`|`jref` 的成员，承载 `jfieldID`|2791|
|[`value_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L603)|`T`|`jref` 的成员，承载 `T`|2791|

### [`jarray`](../../../mars/comm/jni/jnicat/jnicat_core.h#L633) · class_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jarray`；代表操作：`jarray`、`~jarray`、`data()`、`size`、`empty`、`__get_ptr() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`env_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L691)|`JNIEnv*`|`jarray` 的成员，承载 `JNIEnv*`|2791|
|[`array_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L692)|`jarray_type`|`jarray` 的成员，承载 `jarray_type`|2791|
|[`ptr_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L693)|`j_type*`|`jarray` 的成员，承载 `j_type*`|2791|
|[`size_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L694)|`size_t`|`jarray` 的成员，承载 `size_t`|2791|

### [`jbuffer`](../../../mars/comm/jni/jnicat/jnicat_core.h#L697) · class_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jbuffer`；代表操作：`jbuffer`、`~jbuffer`、`data()`、`size`、`empty`、`to_bytebuffer`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L735)|`uint8_t*`|`jbuffer` 的成员，承载 `uint8_t*`|2791|
|[`size_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L736)|`int64_t`|`jbuffer` 的成员，承载 `int64_t`|2791|

### [`jcacheitem`](../../../mars/comm/jni/jnicat/jnicat_core.h#L741) · struct_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jcacheitem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`classname`](../../../mars/comm/jni/jnicat/jnicat_core.h#L742)|`char*`|`jcacheitem` 的成员，承载 `char*`|2791|
|[`name`](../../../mars/comm/jni/jnicat/jnicat_core.h#L743)|`char*`|名称|2791|
|[`signature`](../../../mars/comm/jni/jnicat/jnicat_core.h#L744)|`char*`|`jcacheitem` 的成员，承载 `char*`|2791|
|[`type`](../../../mars/comm/jni/jnicat/jnicat_core.h#L745)|`jcachetype`|类型|2791|

### [`jnativeitem`](../../../mars/comm/jni/jnicat/jnicat_core.h#L748) · struct_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jnativeitem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`classname`](../../../mars/comm/jni/jnicat/jnicat_core.h#L749)|`char*`|`jnativeitem` 的成员，承载 `char*`|2791|
|[`methods`](../../../mars/comm/jni/jnicat/jnicat_core.h#L750)|`JNINativeMethod*`|`jnativeitem` 的成员，承载 `JNINativeMethod*`|2791|
|[`count`](../../../mars/comm/jni/jnicat/jnicat_core.h#L751)|`size_t`|计数|2791|

### [`jnienv_ptr`](../../../mars/comm/jni/jnicat/jnicat_core.h#L835) · class_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jnienv_ptr`；代表操作：`jnienv_ptr`、`~jnienv_ptr`、`*() const`、`operator->() const`、`get() const`、`detach`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`vm_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L962)|`JavaVM*`|`jnienv_ptr` 的成员，承载 `JavaVM*`|2791|
|[`env_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L963)|`JNIEnv*`|`jnienv_ptr` 的成员，承载 `JNIEnv*`|2791|
|[`attached_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L964)|`bool`|`jnienv_ptr` 的成员，承载 `bool`|2791|

### [`jObject`](../../../mars/comm/jni/jnicat/jnicat_core.h#L1057) · class_specifier

公共运行时 / 托管与原生桥接 / jnicat · `jObject`；代表操作：`jObject`、`~jObject`、`raw`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`env_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L1078)|`jnienv_ptr`|`jObject` 的成员，承载 `jnienv_ptr`|2791|
|[`object_`](../../../mars/comm/jni/jnicat/jnicat_core.h#L1079)|`jobject`|`jObject` 的成员，承载 `jobject`|2791|

## 2793 · [`mars/comm/jni/jnicat/jnicat_object_wrapper.h`](../../../mars/comm/jni/jnicat/jnicat_object_wrapper.h)

公共运行时 / 托管与原生桥接 / jnicat。上游：`0023`、`2699`、`3378`、`3424`。下游：`2792`、`memory`。

### [`JniObjectWrapper`](../../../mars/comm/jni/jnicat/jnicat_object_wrapper.h#L101) · class_specifier

公共运行时 / 托管与原生桥接 / jnicat · `JniObjectWrapper`；代表操作：`JniObjectWrapper`、`~JniObjectWrapper`、`instantiate`、`instance`、`get() const`、`object(JNIEnv* env, jobject instance)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mObject`](../../../mars/comm/jni/jnicat/jnicat_object_wrapper.h#L102)|`T*`|`JniObjectWrapper` 的成员，承载 `T*`|2793|

## 2795 · [`mars/comm/jni/util/JNI_OnLoad.h`](../../../mars/comm/jni/util/JNI_OnLoad.h) †

公共运行时 / 托管与原生桥接 / util。上游：`3069`。下游：`jni.h`、`2736`。

### [`JniOnload_t`](../../../mars/comm/jni/util/JNI_OnLoad.h#L18) · struct_specifier

公共运行时 / 托管与原生桥接 / util · `JniOnload_t`；代表操作：`JniOnload_t`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`func`](../../../mars/comm/jni/util/JNI_OnLoad.h#L21)|`JniOnLoadFunc`|`JniOnload_t` 的成员，承载 `JniOnLoadFunc`|2795|

## 2799 · [`mars/comm/jni/util/scope_jenv.h`](../../../mars/comm/jni/util/scope_jenv.h)

公共运行时 / 托管与原生桥接 / util。上游：`0021`、`0024`、`2716`、`2794`、`2798`、`2802`、`3069`、`3374`、`3376`、`3419`、`3420`、`3422`、`3563`。下游：`jni.h`。

### [`ScopeJEnv`](../../../mars/comm/jni/util/scope_jenv.h#L25) · class_specifier

公共运行时 / 托管与原生桥接 / util · `ScopeJEnv`；代表操作：`ScopeJEnv`、`~ScopeJEnv`、`Status`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`GetEnv`](../../../mars/comm/jni/util/scope_jenv.h#L30)|`JNIEnv*`|`ScopeJEnv` 的成员，承载 `JNIEnv*`|2799|
|[`env_`](../../../mars/comm/jni/util/scope_jenv.h#L34)|`JNIEnv*`|`ScopeJEnv` 的成员，承载 `JNIEnv*`|2799|
|[`status_`](../../../mars/comm/jni/util/scope_jenv.h#L35)|`int`|`ScopeJEnv` 的成员，承载 `int`|2799|

## 2801 · [`mars/comm/jni/util/scoped_jstring.h`](../../../mars/comm/jni/util/scoped_jstring.h)

公共运行时 / 托管与原生桥接 / util。上游：`0021`、`0023`、`0024`、`0034`、`2716`、`2794`、`2796`、`2800`、`3374`、`3375`、`3419`、`3420`、`3422`、`3424`、`3563`。下游：`jni.h`。

### [`ScopedJstring`](../../../mars/comm/jni/util/scoped_jstring.h#L25) · class_specifier

公共运行时 / 托管与原生桥接 / util · `ScopedJstring`；代表操作：`ScopedJstring`、`~ScopedJstring`、`GetJstr`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`GetChar`](../../../mars/comm/jni/util/scoped_jstring.h#L32)|`char*`|`ScopedJstring` 的成员，承载 `char*`|2801|
|[`SafeGetChar`](../../../mars/comm/jni/util/scoped_jstring.h#L33)|`char*`|`ScopedJstring` 的成员，承载 `char*`|2801|
|[`env_`](../../../mars/comm/jni/util/scoped_jstring.h#L42)|`JNIEnv*`|`ScopedJstring` 的成员，承载 `JNIEnv*`|2801|
|[`jstr_`](../../../mars/comm/jni/util/scoped_jstring.h#L43)|`jstring`|`ScopedJstring` 的成员，承载 `jstring`|2801|
|[`char_`](../../../mars/comm/jni/util/scoped_jstring.h#L44)|`char*`|`ScopedJstring` 的成员，承载 `char*`|2801|
|[`jstr2char_`](../../../mars/comm/jni/util/scoped_jstring.h#L45)|`bool`|`ScopedJstring` 的成员，承载 `bool`|2801|

## 2802 · [`mars/comm/jni/util/var_cache.cc`](../../../mars/comm/jni/util/var_cache.cc) †

公共运行时 / 托管与原生桥接 / util。上游：—。下游：`android/log.h`、`2730`、`2799`、`2803`、`2892`、`set`、`stdlib.h`。

### [`method_struct`](../../../mars/comm/jni/util/var_cache.cc#L42) · struct_specifier

公共运行时 / 托管与原生桥接 / util · `method_struct`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`methodName`](../../../mars/comm/jni/util/var_cache.cc#L43)|`std::string`|`method_struct` 的成员，承载 `std::string`|2802|
|[`signature`](../../../mars/comm/jni/util/var_cache.cc#L44)|`std::string`|`method_struct` 的成员，承载 `std::string`|2802|
|[`mid`](../../../mars/comm/jni/util/var_cache.cc#L45)|`jmethodID`|`method_struct` 的成员，承载 `jmethodID`|2802|

### [`field_struct`](../../../mars/comm/jni/util/var_cache.cc#L48) · struct_specifier

公共运行时 / 托管与原生桥接 / util · `field_struct`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fieldName`](../../../mars/comm/jni/util/var_cache.cc#L49)|`std::string`|`field_struct` 的成员，承载 `std::string`|2802|
|[`signature`](../../../mars/comm/jni/util/var_cache.cc#L50)|`std::string`|`field_struct` 的成员，承载 `std::string`|2802|
|[`fid`](../../../mars/comm/jni/util/var_cache.cc#L51)|`jfieldID`|`field_struct` 的成员，承载 `jfieldID`|2802|

## 2803 · [`mars/comm/jni/util/var_cache.h`](../../../mars/comm/jni/util/var_cache.h)

公共运行时 / 托管与原生桥接 / util。上游：`0021`、`0024`、`2716`、`2794`、`2796`、`2798`、`2802`、`3069`、`3374`、`3419`、`3420`、`3422`、`3563`。下游：`jni.h`、`list`、`map`、`2896`、`string`。

### [`JniMethodInfo`](../../../mars/comm/jni/util/var_cache.h#L32) · struct_specifier

公共运行时 / 托管与原生桥接 / util · `JniMethodInfo`；代表操作：`JniMethodInfo`、`operator<`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`classname`](../../../mars/comm/jni/util/var_cache.h#L53)|`std::string`|`JniMethodInfo` 的成员，承载 `std::string`|2803|
|[`methodname`](../../../mars/comm/jni/util/var_cache.h#L54)|`std::string`|`JniMethodInfo` 的成员，承载 `std::string`|2803|
|[`methodsig`](../../../mars/comm/jni/util/var_cache.h#L55)|`std::string`|`JniMethodInfo` 的成员，承载 `std::string`|2803|

### [`VarCache`](../../../mars/comm/jni/util/var_cache.h#L58) · class_specifier

公共运行时 / 托管与原生桥接 / util · `VarCache`；代表操作：`Release`、`~VarCache`、`SetJvm`、`GetClass`、`CacheClass`、`GetStaticMethodId`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Singleton`](../../../mars/comm/jni/util/var_cache.h#L60)|`VarCache*`|`VarCache` 的成员，承载 `VarCache*`|2803|
|[`GetJvm`](../../../mars/comm/jni/util/var_cache.h#L64)|`JavaVM*`|`VarCache` 的成员，承载 `JavaVM*`|2803|
|[`instance_`](../../../mars/comm/jni/util/var_cache.h#L86)|`VarCache*`|`VarCache` 的成员，承载 `VarCache*`|2803|
|[`vm_`](../../../mars/comm/jni/util/var_cache.h#L88)|`JavaVM*`|`VarCache` 的成员，承载 `JavaVM*`|2803|
|[`class_map_`](../../../mars/comm/jni/util/var_cache.h#L90)|`std::map<std::string, jclass>`|`VarCache` 的成员，承载 `std::map<std::string, jclass>`|2803|
|[`static_method_map_`](../../../mars/comm/jni/util/var_cache.h#L91)|`std::map<jclass, std::list<method_struct> >`|`VarCache` 的成员，承载 `std::map<jclass, std::list<method_struct> >`|2803|
|[`method_map_`](../../../mars/comm/jni/util/var_cache.h#L92)|`std::map<jclass, std::list<method_struct> >`|`VarCache` 的成员，承载 `std::map<jclass, std::list<method_struct> >`|2803|
|[`field_map_`](../../../mars/comm/jni/util/var_cache.h#L93)|`std::map<jclass, std::list<field_struct> >`|`VarCache` 的成员，承载 `std::map<jclass, std::list<field_struct> >`|2803|
|[`class_map_lock_`](../../../mars/comm/jni/util/var_cache.h#L95)|`SpinLock`|`VarCache` 的成员，承载 `SpinLock`|2803|
|[`static_method_map_lock_`](../../../mars/comm/jni/util/var_cache.h#L96)|`SpinLock`|`VarCache` 的成员，承载 `SpinLock`|2803|
|[`method_map_lock_`](../../../mars/comm/jni/util/var_cache.h#L97)|`SpinLock`|`VarCache` 的成员，承载 `SpinLock`|2803|
|[`field_map_lock_`](../../../mars/comm/jni/util/var_cache.h#L98)|`SpinLock`|`VarCache` 的成员，承载 `SpinLock`|2803|

## 2806 · [`mars/comm/memdbg.cc`](../../../mars/comm/memdbg.cc) †

公共运行时。上游：—。下游：`assert.h`、`2730`、`2804`、`2990`、`stdio.h`、`stdlib.h`、`unistd.h`、`vector`。

### [`CrtMem`](../../../mars/comm/memdbg.cc#L42) · struct_specifier

公共运行时 · `CrtMem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_crtFileName`](../../../mars/comm/memdbg.cc#L43)|`char*`|`CrtMem` 的成员，承载 `char*`|2806|
|[`_crtLine`](../../../mars/comm/memdbg.cc#L44)|`int`|`CrtMem` 的成员，承载 `int`|2806|
|[`_crtFuncName`](../../../mars/comm/memdbg.cc#L45)|`char*`|`CrtMem` 的成员，承载 `char*`|2806|
|[`_crtMemAddr`](../../../mars/comm/memdbg.cc#L46)|`void*`|`CrtMem` 的成员，承载 `void*`|2806|
|[`_crtMemLen`](../../../mars/comm/memdbg.cc#L47)|`size_t`|`CrtMem` 的成员，承载 `size_t`|2806|
|[`_crtMemoryType`](../../../mars/comm/memdbg.cc#L48)|`TMemoryType`|`CrtMem` 的成员，承载 `TMemoryType`|2806|

## 2808 · [`mars/comm/messagequeue/callback.h`](../../../mars/comm/messagequeue/callback.h)

公共运行时 / 异步消息投递。上游：`3464`。下游：`0133`、`2810`、`2898`、`2990`。

### [`CallBack`](../../../mars/comm/messagequeue/callback.h#L32) · class_specifier

公共运行时 / 异步消息投递 · `CallBack`；代表操作：`CallBack`、`set`、`()`、`invalidate`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cb_handler_`](../../../mars/comm/messagequeue/callback.h#L88)|`MessageHandler_t`|`CallBack` 的成员，承载 `MessageHandler_t`|2808|
|[`title_`](../../../mars/comm/messagequeue/callback.h#L89)|`MessageTitle_t`|`CallBack` 的成员，承载 `MessageTitle_t`|2808|
|[`cb_func_`](../../../mars/comm/messagequeue/callback.h#L90)|`T`|`CallBack` 的成员，承载 `T`|2808|
|[`mutex_`](../../../mars/comm/messagequeue/callback.h#L91)|`comm::Mutex`|`CallBack` 的成员，承载 `comm::Mutex`|2808|
|[`valid_`](../../../mars/comm/messagequeue/callback.h#L92)|`bool`|`CallBack` 的成员，承载 `bool`|2808|

## 2809 · [`mars/comm/messagequeue/message_queue.cc`](../../../mars/comm/messagequeue/message_queue.cc) †

公共运行时 / 异步消息投递。上游：—。下游：`algorithm`、`inttypes.h`、`list`、`map`、`0133`、`2721`、`2728`、`2737`、`2771`、`2810`、`2892`、`2902`、`string`、`thread`。

### [`MessageWrapper`](../../../mars/comm/messagequeue/message_queue.cc#L60) · struct_specifier

公共运行时 / 异步消息投递 · `MessageWrapper`；代表操作：`MessageWrapper`、`~MessageWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`postid`](../../../mars/comm/messagequeue/message_queue.cc#L82)|`MessagePost_t`|`MessageWrapper` 的成员，承载 `MessagePost_t`|2809|
|[`message`](../../../mars/comm/messagequeue/message_queue.cc#L83)|`Message`|`MessageWrapper` 的成员，承载 `Message`|2809|
|[`timing`](../../../mars/comm/messagequeue/message_queue.cc#L85)|`MessageTiming`|`MessageWrapper` 的成员，承载 `MessageTiming`|2809|
|[`periodstatus`](../../../mars/comm/messagequeue/message_queue.cc#L86)|`TMessageTiming`|`MessageWrapper` 的成员，承载 `TMessageTiming`|2809|
|[`record_time`](../../../mars/comm/messagequeue/message_queue.cc#L87)|`uint64_t`|`MessageWrapper` 的成员，承载 `uint64_t`|2809|
|[`wait_end_cond`](../../../mars/comm/messagequeue/message_queue.cc#L88)|`std::shared_ptr<Condition>`|`MessageWrapper` 的成员，承载 `std::shared_ptr<Condition>`|2809|

### [`HandlerWrapper`](../../../mars/comm/messagequeue/message_queue.cc#L91) · struct_specifier

公共运行时 / 异步消息投递 · `HandlerWrapper`；代表操作：`HandlerWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`reg`](../../../mars/comm/messagequeue/message_queue.cc#L101)|`MessageHandler_t`|`HandlerWrapper` 的成员，承载 `MessageHandler_t`|2809|
|[`handler`](../../../mars/comm/messagequeue/message_queue.cc#L102)|`MessageHandler`|`HandlerWrapper` 的成员，承载 `MessageHandler`|2809|
|[`recvbroadcast`](../../../mars/comm/messagequeue/message_queue.cc#L103)|`bool`|`HandlerWrapper` 的成员，承载 `bool`|2809|

### [`RunLoopInfo`](../../../mars/comm/messagequeue/message_queue.cc#L106) · struct_specifier

公共运行时 / 异步消息投递 · `RunLoopInfo`；代表操作：`RunLoopInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`runing_cond`](../../../mars/comm/messagequeue/message_queue.cc#L111)|`std::shared_ptr<Condition>`|`RunLoopInfo` 的成员，承载 `std::shared_ptr<Condition>`|2809|
|[`runing_message_id`](../../../mars/comm/messagequeue/message_queue.cc#L112)|`MessagePost_t`|`RunLoopInfo` 的成员，承载 `MessagePost_t`|2809|
|[`runing_message`](../../../mars/comm/messagequeue/message_queue.cc#L113)|`Message*`|`RunLoopInfo` 的成员，承载 `Message*`|2809|
|[`runing_handler`](../../../mars/comm/messagequeue/message_queue.cc#L114)|`std::list<MessageHandler_t>`|`RunLoopInfo` 的成员，承载 `std::list<MessageHandler_t>`|2809|

### [`Cond`](../../../mars/comm/messagequeue/message_queue.cc#L117) · class_specifier

公共运行时 / 异步消息投递 · `Cond`；基类 / 接口：`: public RunloopCond`；代表操作：`Cond`、`Wait`、`Notify`、`operator=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cond_`](../../../mars/comm/messagequeue/message_queue.cc#L139)|`Condition`|`Cond` 的成员，承载 `Condition`|2809|

### [`MessageQueueContent`](../../../mars/comm/messagequeue/message_queue.cc#L142) · struct_specifier

公共运行时 / 异步消息投递 · `MessageQueueContent`；代表操作：`MessageQueueContent`、`operator=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`invoke_reg`](../../../mars/comm/messagequeue/message_queue.cc#L151)|`MessageHandler_t`|`MessageQueueContent` 的成员，承载 `MessageHandler_t`|2809|
|[`breakflag`](../../../mars/comm/messagequeue/message_queue.cc#L152)|`bool`|`MessageQueueContent` 的成员，承载 `bool`|2809|
|[`breaker`](../../../mars/comm/messagequeue/message_queue.cc#L153)|`std::shared_ptr<RunloopCond>`|`MessageQueueContent` 的成员，承载 `std::shared_ptr<RunloopCond>`|2809|
|[`lst_message`](../../../mars/comm/messagequeue/message_queue.cc#L154)|`std::list<MessageWrapper*>`|`MessageQueueContent` 的成员，承载 `std::list<MessageWrapper*>`|2809|
|[`lst_handler`](../../../mars/comm/messagequeue/message_queue.cc#L155)|`std::list<HandlerWrapper*>`|`MessageQueueContent` 的成员，承载 `std::list<HandlerWrapper*>`|2809|
|[`lst_runloop_info`](../../../mars/comm/messagequeue/message_queue.cc#L157)|`std::list<RunLoopInfo>`|`MessageQueueContent` 的成员，承载 `std::list<RunLoopInfo>`|2809|

## 2810 · [`mars/comm/messagequeue/message_queue.h`](../../../mars/comm/messagequeue/message_queue.h) †

公共运行时 / 异步消息投递。上游：`0035`、`2712`、`2762`、`2763`、`2808`、`2809`、`2887`、`3408`、`3438`、`3439`、`3441`、`3445`、`3449`、`3450`、`3451`、`3454`、`3455`、`3459`、`3463`、`3466`、`3468`、`3485`、`3486`、`3491`、`3493`。下游：`functional`、`0084`、`0501`、`2337`、`2599`、`2659`、`2886`、`2898`、`2902`、`2990`、`string`、`string.h`。

### [`MessageHandler_t`](../../../mars/comm/messagequeue/message_queue.h#L59) · struct_specifier

公共运行时 / 异步消息投递 · `MessageHandler_t`；代表操作：`MessageHandler_t`、`operator==`、`operator!=`、`isbroadcast`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`queue`](../../../mars/comm/messagequeue/message_queue.h#L71)|`MessageQueue_t`|`MessageHandler_t` 的成员，承载 `MessageQueue_t`|2810|
|[`seq`](../../../mars/comm/messagequeue/message_queue.h#L72)|`unsigned int`|帧序号|2810|

### [`MessagePost_t`](../../../mars/comm/messagequeue/message_queue.h#L75) · struct_specifier

公共运行时 / 异步消息投递 · `MessagePost_t`；代表操作：`MessagePost_t`、`operator==`、`operator!=`、`ToString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`reg`](../../../mars/comm/messagequeue/message_queue.h#L84)|`MessageHandler_t`|`MessagePost_t` 的成员，承载 `MessageHandler_t`|2810|
|[`seq`](../../../mars/comm/messagequeue/message_queue.h#L85)|`unsigned int`|帧序号|2810|

### [`MessageTitle_t`](../../../mars/comm/messagequeue/message_queue.h#L94) · struct_specifier

公共运行时 / 异步消息投递 · `MessageTitle_t`；代表操作：`MessageTitle_t`、`operator==`、`operator!=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`title`](../../../mars/comm/messagequeue/message_queue.h#L108)|`uintptr_t`|`MessageTitle_t` 的成员，承载 `uintptr_t`|2810|

### [`Message`](../../../mars/comm/messagequeue/message_queue.h#L111) · struct_specifier

公共运行时 / 异步消息投递 · `Message`；代表操作：`Message`、`operator==`、`ToString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`title`](../../../mars/comm/messagequeue/message_queue.h#L155)|`MessageTitle_t`|`Message` 的成员，承载 `MessageTitle_t`|2810|
|[`body1`](../../../mars/comm/messagequeue/message_queue.h#L156)|`boost::any`|`Message` 的成员，承载 `boost::any`|2810|
|[`body2`](../../../mars/comm/messagequeue/message_queue.h#L157)|`boost::any`|`Message` 的成员，承载 `boost::any`|2810|
|[`anr_timeout`](../../../mars/comm/messagequeue/message_queue.h#L158)|`int64_t`|`Message` 的成员，承载 `int64_t`|2810|
|[`msg_name`](../../../mars/comm/messagequeue/message_queue.h#L160)|`std::string`|`Message` 的成员，承载 `std::string`|2810|
|[`create_time`](../../../mars/comm/messagequeue/message_queue.h#L161)|`uint64_t`|`Message` 的成员，承载 `uint64_t`|2810|
|[`execute_time`](../../../mars/comm/messagequeue/message_queue.h#L162)|`uint64_t`|`Message` 的成员，承载 `uint64_t`|2810|

### [`MessageTiming`](../../../mars/comm/messagequeue/message_queue.h#L166) · struct_specifier

公共运行时 / 异步消息投递 · `MessageTiming`；代表操作：`MessageTiming`、`ToString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/comm/messagequeue/message_queue.h#L192)|`TMessageTiming`|类型|2810|
|[`after`](../../../mars/comm/messagequeue/message_queue.h#L193)|`int64_t`|`MessageTiming` 的成员，承载 `int64_t`|2810|
|[`period`](../../../mars/comm/messagequeue/message_queue.h#L194)|`int64_t`|`MessageTiming` 的成员，承载 `int64_t`|2810|

### [`RunLoop`](../../../mars/comm/messagequeue/message_queue.h#L357) · class_specifier

公共运行时 / 异步消息投递 · `RunLoop`；代表操作：`RunLoop`、`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`breaker_func_`](../../../mars/comm/messagequeue/message_queue.h#L376)|`boost::function<bool()>`|`RunLoop` 的成员，承载 `boost::function<bool()>`|2810|
|[`duty_func_`](../../../mars/comm/messagequeue/message_queue.h#L377)|`boost::function<void()>`|`RunLoop` 的成员，承载 `boost::function<void()>`|2810|

### [`RunloopCond`](../../../mars/comm/messagequeue/message_queue.h#L380) · class_specifier

公共运行时 / 异步消息投递 · `RunloopCond`；代表操作：`RunloopCond`、`~RunloopCond`、`CurrentCond`、`Wait`、`Notify`、`operator=`。

### [`MessageQueueCreater`](../../../mars/comm/messagequeue/message_queue.h#L397) · class_specifier

公共运行时 / 异步消息投递 · `MessageQueueCreater`；代表操作：`MessageQueueCreater`、`~MessageQueueCreater`、`GetMessageQueue`、`CreateMessageQueue`、`CancelAndWait`、`CreateNewMessageQueue`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`thread_`](../../../mars/comm/messagequeue/message_queue.h#L424)|`Thread`|`MessageQueueCreater` 的成员，承载 `Thread`|2810|
|[`messagequeue_mutex_`](../../../mars/comm/messagequeue/message_queue.h#L425)|`Mutex`|`MessageQueueCreater` 的成员，承载 `Mutex`|2810|
|[`messagequeue_id_`](../../../mars/comm/messagequeue/message_queue.h#L426)|`MessageQueue_t`|`MessageQueueCreater` 的成员，承载 `MessageQueue_t`|2810|
|[`breaker_`](../../../mars/comm/messagequeue/message_queue.h#L427)|`std::shared_ptr<RunloopCond>`|`MessageQueueCreater` 的成员，承载 `std::shared_ptr<RunloopCond>`|2810|

### [`AsyncResult`](../../../mars/comm/messagequeue/message_queue.h#L431) · class_specifier

公共运行时 / 异步消息投递 · `AsyncResult`；代表操作：`AsyncResult`、`operator()`、`() const`、`Invoke`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wrapper_`](../../../mars/comm/messagequeue/message_queue.h#L516)|`std::shared_ptr<AsyncResultWrapper>`|`AsyncResult` 的成员，承载 `std::shared_ptr<AsyncResultWrapper>`|2810|

### [`AsyncResult.AsyncResultWrapper`](../../../mars/comm/messagequeue/message_queue.h#L433) · struct_specifier

公共运行时 / 异步消息投递 · `AsyncResult.AsyncResultWrapper`；代表操作：`AsyncResultWrapper`、`~AsyncResultWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`result_holder`](../../../mars/comm/messagequeue/message_queue.h#L446)|`R*`|`AsyncResult.AsyncResultWrapper` 的成员，承载 `R*`|2810|
|[`invoke_function`](../../../mars/comm/messagequeue/message_queue.h#L448)|`boost::function<R()>`|`AsyncResult.AsyncResultWrapper` 的成员，承载 `boost::function<R()>`|2810|
|[`callback_function`](../../../mars/comm/messagequeue/message_queue.h#L449)|`boost::function<void(const R&, bool)>`|`AsyncResult.AsyncResultWrapper` 的成员，承载 `boost::function<void(const R&, bool)>`|2810|
|[`result_valid`](../../../mars/comm/messagequeue/message_queue.h#L451)|`bool`|`AsyncResult.AsyncResultWrapper` 的成员，承载 `bool`|2810|
|[`result`](../../../mars/comm/messagequeue/message_queue.h#L452)|`R*`|`AsyncResult.AsyncResultWrapper` 的成员，承载 `R*`|2810|

### [`AsyncResult<void>`](../../../mars/comm/messagequeue/message_queue.h#L520) · class_specifier

公共运行时 / 异步消息投递 · `AsyncResult<void>`；代表操作：`AsyncResult`、`operator()`、`Result`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wrapper_`](../../../mars/comm/messagequeue/message_queue.h#L573)|`std::shared_ptr<AsyncResultWrapper>`|`AsyncResult<void>` 的成员，承载 `std::shared_ptr<AsyncResultWrapper>`|2810|

### [`AsyncResult<void>.AsyncResultWrapper`](../../../mars/comm/messagequeue/message_queue.h#L522) · struct_specifier

公共运行时 / 异步消息投递 · `AsyncResult<void>.AsyncResultWrapper`；代表操作：`AsyncResultWrapper`、`~AsyncResultWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`invoke_function`](../../../mars/comm/messagequeue/message_queue.h#L530)|`boost::function<void()>`|`AsyncResult<void>.AsyncResultWrapper` 的成员，承载 `boost::function<void()>`|2810|
|[`callback_function`](../../../mars/comm/messagequeue/message_queue.h#L531)|`boost::function<void(bool)>`|`AsyncResult<void>.AsyncResultWrapper` 的成员，承载 `boost::function<void(bool)>`|2810|
|[`result_valid`](../../../mars/comm/messagequeue/message_queue.h#L532)|`bool`|`AsyncResult<void>.AsyncResultWrapper` 的成员，承载 `bool`|2810|

### [`AsyncResult<R&>`](../../../mars/comm/messagequeue/message_queue.h#L577) · class_specifier

公共运行时 / 异步消息投递 · `AsyncResult<R&>`；代表操作：`AsyncResult`、`operator()`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wrapper_`](../../../mars/comm/messagequeue/message_queue.h#L633)|`std::shared_ptr<AsyncResultWrapper>`|`AsyncResult<R&>` 的成员，承载 `std::shared_ptr<AsyncResultWrapper>`|2810|

### [`AsyncResult<R&>.AsyncResultWrapper`](../../../mars/comm/messagequeue/message_queue.h#L579) · struct_specifier

公共运行时 / 异步消息投递 · `AsyncResult<R&>.AsyncResultWrapper`；代表操作：`AsyncResultWrapper`、`~AsyncResultWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`invoke_function`](../../../mars/comm/messagequeue/message_queue.h#L587)|`boost::function<R&()>`|`AsyncResult<R&>.AsyncResultWrapper` 的成员，承载 `boost::function<R&()>`|2810|
|[`callback_function`](../../../mars/comm/messagequeue/message_queue.h#L588)|`boost::function<void(R&, bool)>`|`AsyncResult<R&>.AsyncResultWrapper` 的成员，承载 `boost::function<void(R&, bool)>`|2810|
|[`result_valid`](../../../mars/comm/messagequeue/message_queue.h#L590)|`bool`|`AsyncResult<R&>.AsyncResultWrapper` 的成员，承载 `bool`|2810|
|[`result`](../../../mars/comm/messagequeue/message_queue.h#L591)|`R*`|`AsyncResult<R&>.AsyncResultWrapper` 的成员，承载 `R*`|2810|

### [`AsyncResult<const R&>`](../../../mars/comm/messagequeue/message_queue.h#L637) · class_specifier

公共运行时 / 异步消息投递 · `AsyncResult<const R&>`；代表操作：`AsyncResult`、`operator()`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wrapper_`](../../../mars/comm/messagequeue/message_queue.h#L693)|`std::shared_ptr<AsyncResultWrapper>`|`AsyncResult<const R&>` 的成员，承载 `std::shared_ptr<AsyncResultWrapper>`|2810|

### [`AsyncResult<const R&>.AsyncResultWrapper`](../../../mars/comm/messagequeue/message_queue.h#L639) · struct_specifier

公共运行时 / 异步消息投递 · `AsyncResult<const R&>.AsyncResultWrapper`；代表操作：`AsyncResultWrapper`、`~AsyncResultWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`invoke_function`](../../../mars/comm/messagequeue/message_queue.h#L647)|`boost::function<const R&()>`|`AsyncResult<const R&>.AsyncResultWrapper` 的成员，承载 `boost::function<const R&()>`|2810|
|[`callback_function`](../../../mars/comm/messagequeue/message_queue.h#L648)|`boost::function<void(const R&, bool)>`|`AsyncResult<const R&>.AsyncResultWrapper` 的成员，承载 `boost::function<void(const R&, bool)>`|2810|
|[`result_valid`](../../../mars/comm/messagequeue/message_queue.h#L650)|`bool`|`AsyncResult<const R&>.AsyncResultWrapper` 的成员，承载 `bool`|2810|
|[`result`](../../../mars/comm/messagequeue/message_queue.h#L651)|`R*`|`AsyncResult<const R&>.AsyncResultWrapper` 的成员，承载 `R*`|2810|

### [`ScopeRegister`](../../../mars/comm/messagequeue/message_queue.h#L751) · class_specifier

公共运行时 / 异步消息投递 · `ScopeRegister`；代表操作：`ScopeRegister`、`~ScopeRegister`、`Cancel`、`CancelAndWait`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_reg`](../../../mars/comm/messagequeue/message_queue.h#L765)|`MessageHandler_t*`|`ScopeRegister` 的成员，承载 `MessageHandler_t*`|2810|

## 2813 · [`mars/comm/move_wrapper.h`](../../../mars/comm/move_wrapper.h)

公共运行时。上游：`3439`、`3448`、`3462`、`3465`。下游：—。

### [`copy_wrapper_helper`](../../../mars/comm/move_wrapper.h#L24) · class_specifier

公共运行时 · `copy_wrapper_helper`；代表操作：`copy_constructor`、`destructor`。

### [`copy_wrapper_helper_ref`](../../../mars/comm/move_wrapper.h#L39) · class_specifier

公共运行时 · `copy_wrapper_helper_ref`；代表操作：—。

### [`move_wrapper`](../../../mars/comm/move_wrapper.h#L50) · class_specifier

公共运行时 · `move_wrapper`；代表操作：`move_wrapper`、`~move_wrapper`、`&()`、`&() const`、`operator->()`、`operator->() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_t`](../../../mars/comm/move_wrapper.h#L114)|`S`|`move_wrapper` 的成员，承载 `S`|2813|

## 2814 · [`mars/comm/network/getaddrinfo_with_timeout.cc`](../../../mars/comm/network/getaddrinfo_with_timeout.cc) †

公共运行时 / 网络环境。上游：—。下游：`2804`、`2815`、`2860`、`2891`、`2892`、`2893`、`2898`、`2902`、`2990`、`sys/socket.h`、`sys/types.h`、`vector`、`winsock2.h`、`ws2tcpip.h`。

### [`DnsItem`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L32) · struct_specifier

公共运行时 / 网络环境 · `DnsItem`；代表操作：`DnsItem`、`EqualParameter`、`ToString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`threadid`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L33)|`thread_tid`|`DnsItem` 的成员，承载 `thread_tid`|2814|
|[`node`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L35)|`char*`|`DnsItem` 的成员，承载 `char*`|2814|
|[`service`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L36)|`char*`|`DnsItem` 的成员，承载 `char*`|2814|
|[`hints`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L37)|`struct addrinfo*`|`DnsItem` 的成员，承载 `struct addrinfo*`|2814|
|[`res`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L38)|`struct addrinfo*`|`DnsItem` 的成员，承载 `struct addrinfo*`|2814|
|[`error_code`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L41)|`int`|`DnsItem` 的成员，承载 `int`|2814|
|[`status`](../../../mars/comm/network/getaddrinfo_with_timeout.cc#L42)|`int`|状态|2814|

## 2818 · [`mars/comm/network/getgateway.c`](../../../mars/comm/network/getgateway.c)

公共运行时 / 网络环境。上游：—。下游：`TargetConditionals.h`、`ctype.h`、`2819`、`net/if.h`、`netinet/in.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/param.h`、`sys/socket.h`、`sys/sysctl.h`、`unistd.h`、`unknwn.h`、`winreg.h`、`winsock2.h`。

### [`匿名@251`](../../../mars/comm/network/getgateway.c#L251) · struct_specifier

公共运行时 / 网络环境 · `匿名@251`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_rtm`](../../../mars/comm/network/getgateway.c#L252)|`struct rt_msghdr`|`匿名@251` 的成员，承载 `struct rt_msghdr`|2818|
|[`m_space`](../../../mars/comm/network/getgateway.c#L253)|`char`|`匿名@251` 的成员，承载 `char`|2818|

## 2821 · [`mars/comm/network/getifaddrs.h`](../../../mars/comm/network/getifaddrs.h)

公共运行时 / 网络环境。上游：`2820`、`2824`、`2835`、`2859`、`3395`。下游：`string`、`string.h`、`vector`。

### [`ifaddrinfo_ipv4_t`](../../../mars/comm/network/getifaddrs.h#L28) · struct_specifier

公共运行时 / 网络环境 · `ifaddrinfo_ipv4_t`；代表操作：`ifaddrinfo_ipv4_t`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ifa_name`](../../../mars/comm/network/getifaddrs.h#L34)|`std::string`|`ifaddrinfo_ipv4_t` 的成员，承载 `std::string`|2821|
|[`ifa_ip`](../../../mars/comm/network/getifaddrs.h#L35)|`uint32_t`|`ifaddrinfo_ipv4_t` 的成员，承载 `uint32_t`|2821|
|[`ip`](../../../mars/comm/network/getifaddrs.h#L36)|`char`|`ifaddrinfo_ipv4_t` 的成员，承载 `char`|2821|

### [`ifaddrinfo_ip_t`](../../../mars/comm/network/getifaddrs.h#L39) · struct_specifier

公共运行时 / 网络环境 · `ifaddrinfo_ip_t`；代表操作：`ifaddrinfo_ip_t`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ifa_family`](../../../mars/comm/network/getifaddrs.h#L47)|`uint8_t`|`ifaddrinfo_ip_t` 的成员，承载 `uint8_t`|2821|
|[`ifa_name`](../../../mars/comm/network/getifaddrs.h#L48)|`std::string`|`ifaddrinfo_ip_t` 的成员，承载 `std::string`|2821|
|[`ifa_ip`](../../../mars/comm/network/getifaddrs.h#L49)|`uint32_t`|`ifaddrinfo_ip_t` 的成员，承载 `uint32_t`|2821|
|[`ip`](../../../mars/comm/network/getifaddrs.h#L50)|`char`|`ifaddrinfo_ip_t` 的成员，承载 `char`|2821|
|[`ifa_flags`](../../../mars/comm/network/getifaddrs.h#L51)|`unsigned int`|`ifaddrinfo_ip_t` 的成员，承载 `unsigned int`|2821|

## 2822 · [`mars/comm/network/local_routetable.cc`](../../../mars/comm/network/local_routetable.cc) †

公共运行时 / 网络环境。上游：—。下游：`arpa/inet.h`、`err.h`、`errno.h`、`2823`、`2836`、`2990`、`net/if.h`、`net/if_dl.h`、`net/if_types.h`、`net/if_var.h`、`netdb.h`、`netinet/in.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/param.h`、`sys/socket.h`、`sys/sysctl.h`、`sys/time.h`、`time.h`、`unistd.h`。

### [`bits`](../../../mars/comm/network/local_routetable.cc#L69) · struct_specifier

公共运行时 / 网络环境 · `bits`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`b_mask`](../../../mars/comm/network/local_routetable.cc#L70)|`uint32_t`|`bits` 的成员，承载 `uint32_t`|2822|
|[`b_val`](../../../mars/comm/network/local_routetable.cc#L71)|`char`|`bits` 的成员，承载 `char`|2822|

### [`sa_u`](../../../mars/comm/network/local_routetable.cc#L85) · union_specifier

公共运行时 / 网络环境 · `sa_u`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/comm/network/local_routetable.cc#L86)|`uint32_t`|`sa_u` 的成员，承载 `uint32_t`|2822|
|[`u_sa`](../../../mars/comm/network/local_routetable.cc#L87)|`struct sockaddr`|`sa_u` 的成员，承载 `struct sockaddr`|2822|
|[`u_data`](../../../mars/comm/network/local_routetable.cc#L88)|`u_short`|`sa_u` 的成员，承载 `u_short`|2822|

## 2826 · [`mars/comm/objc/Reachability.h`](../../../mars/comm/objc/Reachability.h)

公共运行时 / Apple 适配。上游：`2827`、`2835`。下游：`Foundation/Foundation.h`、`SystemConfiguration/SystemConfiguration.h`、`TargetConditionals.h`。

### [`MarsReachability`](../../../mars/comm/objc/Reachability.h#L61) · class_interface

公共运行时 / Apple 适配 · `MarsReachability`；代表操作：`reachabilityWithHostName`、`reachabilityWithAddress`、`reachabilityForInternetConnection`、`reachabilityForLocalWiFi`、`getCacheReachabilityStatus`、`MarsstartNotifier`。

## 2827 · [`mars/comm/objc/Reachability.mm`](../../../mars/comm/objc/Reachability.mm) †

公共运行时 / Apple 适配。上游：—。下游：`CoreFoundation/CoreFoundation.h`、`arpa/inet.h`、`ifaddrs.h`、`2826`、`netdb.h`、`netinet/in.h`、`netinet6/in6.h`、`sys/socket.h`。

### [`MarsReachability`](../../../mars/comm/objc/Reachability.mm#L90) · class_implementation

公共运行时 / Apple 适配 · `MarsReachability`；代表操作：`ReachabilityCallback`、`MarsstartNotifier`、`MarsstopNotifier`、`dealloc`、`reachabilityWithHostName`、`reachabilityWithAddress`。

## 2828 · [`mars/comm/objc/ThreadOperationQueue.h`](../../../mars/comm/objc/ThreadOperationQueue.h)

公共运行时 / Apple 适配。上游：`2829`。下游：`Foundation/Foundation.h`。

### [`ThreadQueue`](../../../mars/comm/objc/ThreadOperationQueue.h#L25) · class_interface

公共运行时 / Apple 适配 · `ThreadQueue`；代表操作：`RunWithTarget`。

## 2829 · [`mars/comm/objc/ThreadOperationQueue.mm`](../../../mars/comm/objc/ThreadOperationQueue.mm) †

公共运行时 / Apple 适配。上游：—。下游：`2828`、`2837`。

### [`__CThreadWarp`](../../../mars/comm/objc/ThreadOperationQueue.mm#L38) · class_interface

公共运行时 / Apple 适配 · `__CThreadWarp`；代表操作：`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_arg`](../../../mars/comm/objc/ThreadOperationQueue.mm#L47)|`@property(nonatomic, assign) void* m_arg;`|`__CThreadWarp` 的成员，承载 `@property(nonatomic, assign) void* m_arg;`|2829|

### [`__CThreadWarp`](../../../mars/comm/objc/ThreadOperationQueue.mm#L50) · class_implementation

公共运行时 / Apple 适配 · `__CThreadWarp`；代表操作：`init`、`Run`。

### [`__ThreadWarp`](../../../mars/comm/objc/ThreadOperationQueue.mm#L76) · class_interface

公共运行时 / Apple 适配 · `__ThreadWarp`；代表操作：`Run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_target`](../../../mars/comm/objc/ThreadOperationQueue.mm#L83)|`@property(nonatomic, retain) id m_target;`|`__ThreadWarp` 的成员，承载 `@property(nonatomic, retain) id m_target;`|2829|
|[`m_sel`](../../../mars/comm/objc/ThreadOperationQueue.mm#L84)|`@property(nonatomic, assign) SEL m_sel;`|`__ThreadWarp` 的成员，承载 `@property(nonatomic, assign) SEL m_sel;`|2829|
|[`m_arg`](../../../mars/comm/objc/ThreadOperationQueue.mm#L85)|`@property(nonatomic, retain) id m_arg;`|`__ThreadWarp` 的成员，承载 `@property(nonatomic, retain) id m_arg;`|2829|

### [`__ThreadWarp`](../../../mars/comm/objc/ThreadOperationQueue.mm#L88) · class_implementation

公共运行时 / Apple 适配 · `__ThreadWarp`；代表操作：`init`、`dealloc`、`Run`。

### [`ThreadQueue`](../../../mars/comm/objc/ThreadOperationQueue.mm#L116) · class_implementation

公共运行时 / Apple 适配 · `ThreadQueue`；代表操作：`RunWithTarget`。

## 2832 · [`mars/comm/objc/ip_icmp.h`](../../../mars/comm/objc/ip_icmp.h)

公共运行时 / Apple 适配。上游：`3404`。下游：`sys/appleapiopts.h`。

### [`icmp_ra_addr`](../../../mars/comm/objc/ip_icmp.h#L76) · struct_specifier

公共运行时 / Apple 适配 · `icmp_ra_addr`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ira_addr`](../../../mars/comm/objc/ip_icmp.h#L77)|`u_int32_t`|`icmp_ra_addr` 的成员，承载 `u_int32_t`|2832|
|[`ira_preference`](../../../mars/comm/objc/ip_icmp.h#L78)|`u_int32_t`|`icmp_ra_addr` 的成员，承载 `u_int32_t`|2832|

### [`icmp`](../../../mars/comm/objc/ip_icmp.h#L84) · struct_specifier

公共运行时 / Apple 适配 · `icmp`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`icmp_type`](../../../mars/comm/objc/ip_icmp.h#L85)|`u_char`|`icmp` 的成员，承载 `u_char`|2832|
|[`icmp_code`](../../../mars/comm/objc/ip_icmp.h#L86)|`u_char`|`icmp` 的成员，承载 `u_char`|2832|
|[`icmp_cksum`](../../../mars/comm/objc/ip_icmp.h#L87)|`u_short`|`icmp` 的成员，承载 `u_short`|2832|
|[`icmp_hun`](../../../mars/comm/objc/ip_icmp.h#L108)|`union { u_char ih_pptr; /* ICMP_PARAMPROB */ struct in_addr ih_gwaddr; /* ICMP_REDIRECT */ stru`|`icmp` 的成员，承载 `union { u_char ih_pptr; /* ICMP_PARAMPROB */ struct in_addr ih_gwaddr; /* ICMP_REDIRECT */ stru`|2832|
|[`icmp_dun`](../../../mars/comm/objc/ip_icmp.h#L132)|`union { struct id_ts { n_time its_otime; n_time its_rtime; n_time its_ttime; } id_ts; struct id`|`icmp` 的成员，承载 `union { struct id_ts { n_time its_otime; n_time its_rtime; n_time its_ttime; } id_ts; struct id`|2832|

### [`icmp.匿名@88`](../../../mars/comm/objc/ip_icmp.h#L88) · union_specifier

公共运行时 / Apple 适配 · `icmp.匿名@88`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ih_pptr`](../../../mars/comm/objc/ip_icmp.h#L89)|`u_char`|`icmp.匿名@88` 的成员，承载 `u_char`|2832|
|[`ih_gwaddr`](../../../mars/comm/objc/ip_icmp.h#L90)|`struct in_addr`|`icmp.匿名@88` 的成员，承载 `struct in_addr`|2832|
|[`ih_idseq`](../../../mars/comm/objc/ip_icmp.h#L94)|`struct ih_idseq { n_short icd_id; n_short icd_seq; }`|`icmp.匿名@88` 的成员，承载 `struct ih_idseq { n_short icd_id; n_short icd_seq; }`|2832|
|[`ih_void`](../../../mars/comm/objc/ip_icmp.h#L95)|`int`|`icmp.匿名@88` 的成员，承载 `int`|2832|
|[`ih_pmtu`](../../../mars/comm/objc/ip_icmp.h#L101)|`struct ih_pmtu { n_short ipm_void; n_short ipm_nextmtu; }`|`icmp.匿名@88` 的成员，承载 `struct ih_pmtu { n_short ipm_void; n_short ipm_nextmtu; }`|2832|
|[`ih_rtradv`](../../../mars/comm/objc/ip_icmp.h#L107)|`struct ih_rtradv { u_char irt_num_addrs; u_char irt_wpa; u_int16_t irt_lifetime; }`|`icmp.匿名@88` 的成员，承载 `struct ih_rtradv { u_char irt_num_addrs; u_char irt_wpa; u_int16_t irt_lifetime; }`|2832|

### [`icmp.匿名@88.ih_idseq`](../../../mars/comm/objc/ip_icmp.h#L91) · struct_specifier

公共运行时 / Apple 适配 · `icmp.匿名@88.ih_idseq`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`icd_id`](../../../mars/comm/objc/ip_icmp.h#L92)|`n_short`|`icmp.匿名@88.ih_idseq` 的成员，承载 `n_short`|2832|
|[`icd_seq`](../../../mars/comm/objc/ip_icmp.h#L93)|`n_short`|`icmp.匿名@88.ih_idseq` 的成员，承载 `n_short`|2832|

### [`icmp.匿名@88.ih_pmtu`](../../../mars/comm/objc/ip_icmp.h#L98) · struct_specifier

公共运行时 / Apple 适配 · `icmp.匿名@88.ih_pmtu`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ipm_void`](../../../mars/comm/objc/ip_icmp.h#L99)|`n_short`|`icmp.匿名@88.ih_pmtu` 的成员，承载 `n_short`|2832|
|[`ipm_nextmtu`](../../../mars/comm/objc/ip_icmp.h#L100)|`n_short`|`icmp.匿名@88.ih_pmtu` 的成员，承载 `n_short`|2832|

### [`icmp.匿名@88.ih_rtradv`](../../../mars/comm/objc/ip_icmp.h#L103) · struct_specifier

公共运行时 / Apple 适配 · `icmp.匿名@88.ih_rtradv`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`irt_num_addrs`](../../../mars/comm/objc/ip_icmp.h#L104)|`u_char`|`icmp.匿名@88.ih_rtradv` 的成员，承载 `u_char`|2832|
|[`irt_wpa`](../../../mars/comm/objc/ip_icmp.h#L105)|`u_char`|`icmp.匿名@88.ih_rtradv` 的成员，承载 `u_char`|2832|
|[`irt_lifetime`](../../../mars/comm/objc/ip_icmp.h#L106)|`u_int16_t`|`icmp.匿名@88.ih_rtradv` 的成员，承载 `u_int16_t`|2832|

### [`icmp.匿名@119`](../../../mars/comm/objc/ip_icmp.h#L119) · union_specifier

公共运行时 / Apple 适配 · `icmp.匿名@119`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`id_ts`](../../../mars/comm/objc/ip_icmp.h#L124)|`struct id_ts { n_time its_otime; n_time its_rtime; n_time its_ttime; }`|`icmp.匿名@119` 的成员，承载 `struct id_ts { n_time its_otime; n_time its_rtime; n_time its_ttime; }`|2832|
|[`id_ip`](../../../mars/comm/objc/ip_icmp.h#L128)|`struct id_ip { struct ip idi_ip; /* options and then 64 bits of data */ }`|`icmp.匿名@119` 的成员，承载 `struct id_ip { struct ip idi_ip; /* options and then 64 bits of data */ }`|2832|
|[`id_radv`](../../../mars/comm/objc/ip_icmp.h#L129)|`struct icmp_ra_addr`|`icmp.匿名@119` 的成员，承载 `struct icmp_ra_addr`|2832|
|[`id_mask`](../../../mars/comm/objc/ip_icmp.h#L130)|`u_int32_t`|`icmp.匿名@119` 的成员，承载 `u_int32_t`|2832|
|[`id_data`](../../../mars/comm/objc/ip_icmp.h#L131)|`char`|`icmp.匿名@119` 的成员，承载 `char`|2832|

### [`icmp.匿名@119.id_ts`](../../../mars/comm/objc/ip_icmp.h#L120) · struct_specifier

公共运行时 / Apple 适配 · `icmp.匿名@119.id_ts`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`its_otime`](../../../mars/comm/objc/ip_icmp.h#L121)|`n_time`|`icmp.匿名@119.id_ts` 的成员，承载 `n_time`|2832|
|[`its_rtime`](../../../mars/comm/objc/ip_icmp.h#L122)|`n_time`|`icmp.匿名@119.id_ts` 的成员，承载 `n_time`|2832|
|[`its_ttime`](../../../mars/comm/objc/ip_icmp.h#L123)|`n_time`|`icmp.匿名@119.id_ts` 的成员，承载 `n_time`|2832|

### [`icmp.匿名@119.id_ip`](../../../mars/comm/objc/ip_icmp.h#L125) · struct_specifier

公共运行时 / Apple 适配 · `icmp.匿名@119.id_ip`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`idi_ip`](../../../mars/comm/objc/ip_icmp.h#L126)|`struct ip`|`icmp.匿名@119.id_ip` 的成员，承载 `struct ip`|2832|

## 2834 · [`mars/comm/objc/objc_timer.mm`](../../../mars/comm/objc/objc_timer.mm) †

公共运行时 / Apple 适配。上游：—。下游：`Foundation/Foundation.h`、`list`、`2712`、`2804`、`2833`、`2892`。

### [`TimerRuner`](../../../mars/comm/objc/objc_timer.mm#L32) · class_interface

公共运行时 / Apple 适配 · `TimerRuner`；代表操作：`Run`。

### [`TimerRuner`](../../../mars/comm/objc/objc_timer.mm#L51) · class_implementation

公共运行时 / Apple 适配 · `TimerRuner`；代表操作：`Run`。

## 2836 · [`mars/comm/objc/route.h`](../../../mars/comm/objc/route.h)

公共运行时 / Apple 适配。上游：`2822`。下游：`stdint.h`、`sys/appleapiopts.h`、`sys/socket.h`、`sys/types.h`。

### [`rt_metrics`](../../../mars/comm/objc/route.h#L75) · struct_specifier

公共运行时 / Apple 适配 · `rt_metrics`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rmx_locks`](../../../mars/comm/objc/route.h#L76)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_mtu`](../../../mars/comm/objc/route.h#L77)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_hopcount`](../../../mars/comm/objc/route.h#L78)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_expire`](../../../mars/comm/objc/route.h#L79)|`int32_t`|`rt_metrics` 的成员，承载 `int32_t`|2836|
|[`rmx_recvpipe`](../../../mars/comm/objc/route.h#L80)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_sendpipe`](../../../mars/comm/objc/route.h#L81)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_ssthresh`](../../../mars/comm/objc/route.h#L82)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_rtt`](../../../mars/comm/objc/route.h#L83)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_rttvar`](../../../mars/comm/objc/route.h#L84)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_pksent`](../../../mars/comm/objc/route.h#L85)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|
|[`rmx_filler`](../../../mars/comm/objc/route.h#L86)|`u_int32_t`|`rt_metrics` 的成员，承载 `u_int32_t`|2836|

### [`rtstat`](../../../mars/comm/objc/route.h#L136) · struct_specifier

公共运行时 / Apple 适配 · `rtstat`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rts_badredirect`](../../../mars/comm/objc/route.h#L137)|`short`|`rtstat` 的成员，承载 `short`|2836|
|[`rts_dynamic`](../../../mars/comm/objc/route.h#L138)|`short`|`rtstat` 的成员，承载 `short`|2836|
|[`rts_newgateway`](../../../mars/comm/objc/route.h#L139)|`short`|`rtstat` 的成员，承载 `short`|2836|
|[`rts_unreach`](../../../mars/comm/objc/route.h#L140)|`short`|`rtstat` 的成员，承载 `short`|2836|
|[`rts_wildcard`](../../../mars/comm/objc/route.h#L141)|`short`|`rtstat` 的成员，承载 `short`|2836|

### [`rt_msghdr`](../../../mars/comm/objc/route.h#L147) · struct_specifier

公共运行时 / Apple 适配 · `rt_msghdr`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rtm_msglen`](../../../mars/comm/objc/route.h#L148)|`u_short`|`rt_msghdr` 的成员，承载 `u_short`|2836|
|[`rtm_version`](../../../mars/comm/objc/route.h#L149)|`u_char`|`rt_msghdr` 的成员，承载 `u_char`|2836|
|[`rtm_type`](../../../mars/comm/objc/route.h#L150)|`u_char`|`rt_msghdr` 的成员，承载 `u_char`|2836|
|[`rtm_index`](../../../mars/comm/objc/route.h#L151)|`u_short`|`rt_msghdr` 的成员，承载 `u_short`|2836|
|[`rtm_flags`](../../../mars/comm/objc/route.h#L152)|`int`|`rt_msghdr` 的成员，承载 `int`|2836|
|[`rtm_addrs`](../../../mars/comm/objc/route.h#L153)|`int`|`rt_msghdr` 的成员，承载 `int`|2836|
|[`rtm_pid`](../../../mars/comm/objc/route.h#L154)|`pid_t`|`rt_msghdr` 的成员，承载 `pid_t`|2836|
|[`rtm_seq`](../../../mars/comm/objc/route.h#L155)|`int`|`rt_msghdr` 的成员，承载 `int`|2836|
|[`rtm_errno`](../../../mars/comm/objc/route.h#L156)|`int`|`rt_msghdr` 的成员，承载 `int`|2836|
|[`rtm_use`](../../../mars/comm/objc/route.h#L157)|`int`|`rt_msghdr` 的成员，承载 `int`|2836|
|[`rtm_inits`](../../../mars/comm/objc/route.h#L158)|`u_int32_t`|`rt_msghdr` 的成员，承载 `u_int32_t`|2836|
|[`rtm_rmx`](../../../mars/comm/objc/route.h#L159)|`struct rt_metrics`|`rt_msghdr` 的成员，承载 `struct rt_metrics`|2836|

### [`rt_msghdr2`](../../../mars/comm/objc/route.h#L162) · struct_specifier

公共运行时 / Apple 适配 · `rt_msghdr2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rtm_msglen`](../../../mars/comm/objc/route.h#L163)|`u_short`|`rt_msghdr2` 的成员，承载 `u_short`|2836|
|[`rtm_version`](../../../mars/comm/objc/route.h#L164)|`u_char`|`rt_msghdr2` 的成员，承载 `u_char`|2836|
|[`rtm_type`](../../../mars/comm/objc/route.h#L165)|`u_char`|`rt_msghdr2` 的成员，承载 `u_char`|2836|
|[`rtm_index`](../../../mars/comm/objc/route.h#L166)|`u_short`|`rt_msghdr2` 的成员，承载 `u_short`|2836|
|[`rtm_flags`](../../../mars/comm/objc/route.h#L167)|`int`|`rt_msghdr2` 的成员，承载 `int`|2836|
|[`rtm_addrs`](../../../mars/comm/objc/route.h#L168)|`int`|`rt_msghdr2` 的成员，承载 `int`|2836|
|[`rtm_refcnt`](../../../mars/comm/objc/route.h#L169)|`int32_t`|`rt_msghdr2` 的成员，承载 `int32_t`|2836|
|[`rtm_parentflags`](../../../mars/comm/objc/route.h#L170)|`int`|`rt_msghdr2` 的成员，承载 `int`|2836|
|[`rtm_reserved`](../../../mars/comm/objc/route.h#L171)|`int`|`rt_msghdr2` 的成员，承载 `int`|2836|
|[`rtm_use`](../../../mars/comm/objc/route.h#L172)|`int`|`rt_msghdr2` 的成员，承载 `int`|2836|
|[`rtm_inits`](../../../mars/comm/objc/route.h#L173)|`u_int32_t`|`rt_msghdr2` 的成员，承载 `u_int32_t`|2836|
|[`rtm_rmx`](../../../mars/comm/objc/route.h#L174)|`struct rt_metrics`|`rt_msghdr2` 的成员，承载 `struct rt_metrics`|2836|

### [`rt_addrinfo`](../../../mars/comm/objc/route.h#L239) · struct_specifier

公共运行时 / Apple 适配 · `rt_addrinfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rti_addrs`](../../../mars/comm/objc/route.h#L240)|`int`|`rt_addrinfo` 的成员，承载 `int`|2836|
|[`rti_info`](../../../mars/comm/objc/route.h#L241)|`struct sockaddr*`|`rt_addrinfo` 的成员，承载 `struct sockaddr*`|2836|

## 2837 · [`mars/comm/objc/scope_autoreleasepool.h`](../../../mars/comm/objc/scope_autoreleasepool.h)

公共运行时 / Apple 适配。上游：`2829`、`2835`、`2838`、`3564`。下游：—。

### [`Scope_AutoReleasePool`](../../../mars/comm/objc/scope_autoreleasepool.h#L23) · class_specifier

公共运行时 / Apple 适配 · `Scope_AutoReleasePool`；代表操作：`Scope_AutoReleasePool`、`~Scope_AutoReleasePool`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_pool`](../../../mars/comm/objc/scope_autoreleasepool.h#L33)|`id`|`Scope_AutoReleasePool` 的成员，承载 `id`|2837|

## 2843 · [`mars/comm/owl/mpl/typelist.h`](../../../mars/comm/owl/mpl/typelist.h)

公共运行时 / owl / 模板元编程。上游：`2791`。下游：`cstddef`、`type_traits`、`utility`。

### [`null_t`](../../../mars/comm/owl/mpl/typelist.h#L25) · struct_specifier

公共运行时 / owl / 模板元编程 · `null_t`；代表操作：—。

### [`typelist`](../../../mars/comm/owl/mpl/typelist.h#L28) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist`；代表操作：—。

### [`make_typelist_<>`](../../../mars/comm/owl/mpl/typelist.h#L41) · struct_specifier

公共运行时 / owl / 模板元编程 · `make_typelist_<>`；代表操作：—。

### [`make_typelist_<Head, Types...>`](../../../mars/comm/owl/mpl/typelist.h#L46) · struct_specifier

公共运行时 / owl / 模板元编程 · `make_typelist_<Head, Types...>`；代表操作：—。

### [`typelist_size<null_t>`](../../../mars/comm/owl/mpl/typelist.h#L55) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_size<null_t>`；代表操作：—。

### [`typelist_size<typelist<Head, Tail>>`](../../../mars/comm/owl/mpl/typelist.h#L60) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_size<typelist<Head, Tail>>`；代表操作：—。

### [`typelist_find<null_t, T>`](../../../mars/comm/owl/mpl/typelist.h#L69) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_find<null_t, T>`；代表操作：—。

### [`typelist_find<typelist<T, Tail>, T>`](../../../mars/comm/owl/mpl/typelist.h#L74) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_find<typelist<T, Tail>, T>`；代表操作：—。

### [`typelist_find<typelist<Head, Tail>, T>`](../../../mars/comm/owl/mpl/typelist.h#L79) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_find<typelist<Head, Tail>, T>`；代表操作：—。

### [`typelist_find_if_<null_t, Predicate>`](../../../mars/comm/owl/mpl/typelist.h#L89) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_find_if_<null_t, Predicate>`；代表操作：—。

### [`typelist_find_if_<typelist<Head, Tail>, Predicate>`](../../../mars/comm/owl/mpl/typelist.h#L94) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_find_if_<typelist<Head, Tail>, Predicate>`；代表操作：—。

### [`typelist_at_<null_t, I>`](../../../mars/comm/owl/mpl/typelist.h#L110) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_at_<null_t, I>`；代表操作：—。

### [`typelist_at_<typelist<T, Tail>, 0>`](../../../mars/comm/owl/mpl/typelist.h#L115) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_at_<typelist<T, Tail>, 0>`；代表操作：—。

### [`typelist_at_<typelist<Head, Tail>, I>`](../../../mars/comm/owl/mpl/typelist.h#L120) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_at_<typelist<Head, Tail>, I>`；代表操作：—。

### [`typelist_contains`](../../../mars/comm/owl/mpl/typelist.h#L126) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_contains`；代表操作：—。

### [`typelist_append_helper<Typelist, std::index_sequence<I...>, Types...>`](../../../mars/comm/owl/mpl/typelist.h#L135) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_append_helper<Typelist, std::index_sequence<I...>, Types...>`；代表操作：—。

### [`typelist_append_`](../../../mars/comm/owl/mpl/typelist.h#L140) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_append_`；代表操作：—。

### [`typelist_append_<null_t, Types...>`](../../../mars/comm/owl/mpl/typelist.h#L147) · struct_specifier

公共运行时 / owl / 模板元编程 · `typelist_append_<null_t, Types...>`；代表操作：—。

### [`pair`](../../../mars/comm/owl/mpl/typelist.h#L155) · struct_specifier

公共运行时 / owl / 模板元编程 · `pair`；代表操作：—。

### [`typemap_get_<null_t, Key>`](../../../mars/comm/owl/mpl/typelist.h#L172) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_get_<null_t, Key>`；代表操作：—。

### [`typemap_get_<typelist<Head, Tail>, Key>`](../../../mars/comm/owl/mpl/typelist.h#L177) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_get_<typelist<Head, Tail>, Key>`；代表操作：—。

### [`typemap_get_<typelist<pair<Key, Value>, Tail>, Key>`](../../../mars/comm/owl/mpl/typelist.h#L182) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_get_<typelist<pair<Key, Value>, Tail>, Key>`；代表操作：—。

### [`typemap_contains`](../../../mars/comm/owl/mpl/typelist.h#L188) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_contains`；代表操作：—。

### [`typemap_as_list_<null_t, IsKeyList>`](../../../mars/comm/owl/mpl/typelist.h#L196) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_as_list_<null_t, IsKeyList>`；代表操作：—。

### [`typemap_as_list_<typelist<pair<Key, Value>, Tail>, IsKeyList>`](../../../mars/comm/owl/mpl/typelist.h#L201) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_as_list_<typelist<pair<Key, Value>, Tail>, IsKeyList>`；代表操作：—。

### [`typemap_flip_<null_t>`](../../../mars/comm/owl/mpl/typelist.h#L226) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_flip_<null_t>`；代表操作：—。

### [`typemap_flip_<typelist<pair<Key, Value>, Tail>>`](../../../mars/comm/owl/mpl/typelist.h#L231) · struct_specifier

公共运行时 / owl / 模板元编程 · `typemap_flip_<typelist<pair<Key, Value>, Tail>>`；代表操作：—。

## 2844 · [`mars/comm/platform_comm.h`](../../../mars/comm/platform_comm.h) †

公共运行时。上游：`0025`、`0036`、`2711`、`2725`、`2761`、`2794`、`2824`、`2835`、`2840`、`2845`、`2852`、`2854`、`2859`、`2861`、`2869`、`2871`、`2908`、`2948`、`2955`、`3386`、`3395`、`3411`、`3419`、`3430`、`3432`、`3438`、`3440`、`3446`、`3448`、`3454`、`3456`、`3460`、`3462`、`3465`、`3469`、`3471`、`3478`、`3481`、`3491`、`3498`。下游：`TargetConditionals.h`、`functional`、`2893`、`memory`、`string`。

### [`WifiInfo`](../../../mars/comm/platform_comm.h#L83) · struct_specifier

公共运行时 · `WifiInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ssid`](../../../mars/comm/platform_comm.h#L84)|`std::string`|`WifiInfo` 的成员，承载 `std::string`|2844|
|[`bssid`](../../../mars/comm/platform_comm.h#L85)|`std::string`|`WifiInfo` 的成员，承载 `std::string`|2844|

### [`SIMInfo`](../../../mars/comm/platform_comm.h#L90) · struct_specifier

公共运行时 · `SIMInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`isp_code`](../../../mars/comm/platform_comm.h#L91)|`std::string`|`SIMInfo` 的成员，承载 `std::string`|2844|
|[`isp_name`](../../../mars/comm/platform_comm.h#L92)|`std::string`|`SIMInfo` 的成员，承载 `std::string`|2844|

### [`APNInfo`](../../../mars/comm/platform_comm.h#L96) · struct_specifier

公共运行时 · `APNInfo`；代表操作：`APNInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nettype`](../../../mars/comm/platform_comm.h#L99)|`int`|`APNInfo` 的成员，承载 `int`|2844|
|[`sub_nettype`](../../../mars/comm/platform_comm.h#L100)|`int`|`APNInfo` 的成员，承载 `int`|2844|
|[`extra_info`](../../../mars/comm/platform_comm.h#L101)|`std::string`|`APNInfo` 的成员，承载 `std::string`|2844|

### [`RadioAccessNetworkInfo`](../../../mars/comm/platform_comm.h#L132) · struct_specifier

公共运行时 · `RadioAccessNetworkInfo`；代表操作：`Is2G`、`Is3G`、`Is4G`、`Is5G`、`IsUnknown`、`IsNR`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`radio_access_network`](../../../mars/comm/platform_comm.h#L222)|`std::string`|`RadioAccessNetworkInfo` 的成员，承载 `std::string`|2844|

### [`NetworkInfoCallback`](../../../mars/comm/platform_comm.h#L278) · class_specifier

公共运行时 · `NetworkInfoCallback`；代表操作：`NetworkInfoCallback`、`~NetworkInfoCallback`、`getProxyInfo`、`getAPNInfo`、`getNetInfo`、`getNetTypeForStatistics`。

### [`AlarmCallback`](../../../mars/comm/platform_comm.h#L317) · class_specifier

公共运行时 · `AlarmCallback`；代表操作：`AlarmCallback`、`~AlarmCallback`、`stopAlarm`、`startAlarm`。

### [`WakeUpLockCallback`](../../../mars/comm/platform_comm.h#L330) · class_specifier

公共运行时 · `WakeUpLockCallback`；代表操作：`WakeUpLockCallback`、`~WakeUpLockCallback`、`wakeupLock_new()`、`wakeupLock_delete`、`wakeupLock_Lock`、`wakeupLock_Lock_Timeout`。

## 2848 · [`mars/comm/ptrbuffer.h`](../../../mars/comm/ptrbuffer.h)

公共运行时。上游：`2733`、`2847`、`3566`、`3568`、`3570`、`3572`、`3574`。下游：`string.h`、`sys/types.h`。

### [`PtrBuffer`](../../../mars/comm/ptrbuffer.h#L25) · class_specifier

公共运行时 · `PtrBuffer`；代表操作：`PtrBuffer`、`~PtrBuffer`、`Write`、`Read`、`Seek`、`Length`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Ptr`](../../../mars/comm/ptrbuffer.h#L76)|`void*`|`PtrBuffer` 的成员，承载 `void*`|2848|
|[`PosPtr`](../../../mars/comm/ptrbuffer.h#L77)|`void*`|`PtrBuffer` 的成员，承载 `void*`|2848|
|[`Ptr`](../../../mars/comm/ptrbuffer.h#L78)|`void*`|`PtrBuffer` 的成员，承载 `void*`|2848|
|[`PosPtr`](../../../mars/comm/ptrbuffer.h#L79)|`void*`|`PtrBuffer` 的成员，承载 `void*`|2848|
|[`parray_`](../../../mars/comm/ptrbuffer.h#L95)|`unsigned char*`|`PtrBuffer` 的成员，承载 `unsigned char*`|2848|
|[`pos_`](../../../mars/comm/ptrbuffer.h#L96)|`off_t`|`PtrBuffer` 的成员，承载 `off_t`|2848|
|[`length_`](../../../mars/comm/ptrbuffer.h#L97)|`size_t`|`PtrBuffer` 的成员，承载 `size_t`|2848|
|[`max_length_`](../../../mars/comm/ptrbuffer.h#L98)|`size_t`|`PtrBuffer` 的成员，承载 `size_t`|2848|

## 2851 · [`mars/comm/singleton.h`](../../../mars/comm/singleton.h) †

公共运行时。上游：`0026`、`0029`、`0035`、`2773`、`2850`、`2955`、`3387`、`3389`、`3391`、`3393`、`3408`、`3409`、`3420`、`3430`、`3454`、`3455`、`3461`、`3471`、`3472`、`3484`、`3491`、`3502`、`3510`。下游：`list`、`2220`、`2804`、`2892`、`memory`、`thread`。

### [`CreateInstanceHelper`](../../../mars/comm/singleton.h#L157) · class_specifier

公共运行时 · `CreateInstanceHelper`；代表操作：`operator()()`。

### [`DestoryInstanceHelper`](../../../mars/comm/singleton.h#L165) · class_specifier

公共运行时 · `DestoryInstanceHelper`；代表操作：`operator()`。

### [`Singleton`](../../../mars/comm/singleton.h#L173) · class_specifier

公共运行时 · `Singleton`；代表操作：`Singleton`、`~Singleton`、`ReleaseAll`、`Release`、`Instance`、`Instance_Weak`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`std`](../../../mars/comm/singleton.h#L258)|`NO_DESTROY`|`Singleton` 的成员，承载 `NO_DESTROY`|2851|

### [`Singleton.SingletonInfo`](../../../mars/comm/singleton.h#L175) · class_specifier

公共运行时 · `Singleton.SingletonInfo`；代表操作：`~SingletonInfo`、`DoRelease`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`GetInstance`](../../../mars/comm/singleton.h#L180)|`void*`|`Singleton.SingletonInfo` 的成员，承载 `void*`|2851|

### [`Singleton.SingletonInstance`](../../../mars/comm/singleton.h#L185) · class_specifier

公共运行时 · `Singleton.SingletonInstance`；代表操作：—。

### [`Singleton.SingletonInfoImpl`](../../../mars/comm/singleton.h#L200) · class_specifier

公共运行时 · `Singleton.SingletonInfoImpl`；基类 / 接口：`: public SingletonInfo`；代表操作：`SingletonInfoImpl`、`DoRelease`、`GetInstance() const`。

## 2854 · [`mars/comm/socket/complexconnect.cc`](../../../mars/comm/socket/complexconnect.cc) †

公共运行时 / 套接字 I/O。上游：`2761`。下游：`algorithm`、`inttypes.h`、`limits.h`、`2741`、`2767`、`2785`、`2844`、`2855`、`2864`、`2867`、`2872`、`2902`、`2990`、`math.h`。

### [`ConnectCheckFSM`](../../../mars/comm/socket/complexconnect.cc#L127) · class_specifier

公共运行时 / 套接字 I/O · `ConnectCheckFSM`；基类 / 接口：`: public TcpClientFSM`；代表操作：`ConnectCheckFSM`、`CheckStatus`、`TotalRtt`、`Timeout`、`_OnCreate`、`_OnConnect`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`connect_timeout_`](../../../mars/comm/socket/complexconnect.cc#L242)|`unsigned int`|`ConnectCheckFSM` 的成员，承载 `unsigned int`|2854|
|[`index_`](../../../mars/comm/socket/complexconnect.cc#L243)|`unsigned int`|`ConnectCheckFSM` 的成员，承载 `unsigned int`|2854|
|[`observer_`](../../../mars/comm/socket/complexconnect.cc#L244)|`MComplexConnect*`|`ConnectCheckFSM` 的成员，承载 `MComplexConnect*`|2854|
|[`check_status_`](../../../mars/comm/socket/complexconnect.cc#L245)|`TCheckStatus`|`ConnectCheckFSM` 的成员，承载 `TCheckStatus`|2854|
|[`checkfintime_`](../../../mars/comm/socket/complexconnect.cc#L246)|`uint64_t`|`ConnectCheckFSM` 的成员，承载 `uint64_t`|2854|

### [`ConnectHttpTunelCheckFSM`](../../../mars/comm/socket/complexconnect.cc#L249) · class_specifier

公共运行时 / 套接字 I/O · `ConnectHttpTunelCheckFSM`；基类 / 接口：`: public ConnectCheckFSM`；代表操作：`ConnectHttpTunelCheckFSM`、`_OnConnected`、`_OnRecv`、`_OnRequestSend`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`username_`](../../../mars/comm/socket/complexconnect.cc#L365)|`std::string`|`ConnectHttpTunelCheckFSM` 的成员，承载 `std::string`|2854|
|[`password_`](../../../mars/comm/socket/complexconnect.cc#L366)|`std::string`|`ConnectHttpTunelCheckFSM` 的成员，承载 `std::string`|2854|

### [`ConnectSocks5CheckFSM`](../../../mars/comm/socket/complexconnect.cc#L369) · class_specifier

公共运行时 / 套接字 I/O · `ConnectSocks5CheckFSM`；基类 / 接口：`: public ConnectCheckFSM`；代表操作：`ConnectSocks5CheckFSM`、`_OnConnected`、`_OnRecv`、`_OnRequestSend`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`username_`](../../../mars/comm/socket/complexconnect.cc#L539)|`std::string`|`ConnectSocks5CheckFSM` 的成员，承载 `std::string`|2854|
|[`password_`](../../../mars/comm/socket/complexconnect.cc#L540)|`std::string`|`ConnectSocks5CheckFSM` 的成员，承载 `std::string`|2854|
|[`kSocks5Version`](../../../mars/comm/socket/complexconnect.cc#L543)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocks5AuthVersion`](../../../mars/comm/socket/complexconnect.cc#L544)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSockstNAuthMethos`](../../../mars/comm/socket/complexconnect.cc#L545)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocks5NoAuth`](../../../mars/comm/socket/complexconnect.cc#L546)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocks5UsrNamePwdAuth`](../../../mars/comm/socket/complexconnect.cc#L547)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocks5RespStatus`](../../../mars/comm/socket/complexconnect.cc#L548)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocks5ConnectCmd`](../../../mars/comm/socket/complexconnect.cc#L549)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocks5RsvVal`](../../../mars/comm/socket/complexconnect.cc#L550)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocksATYPIPv4`](../../../mars/comm/socket/complexconnect.cc#L551)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocksATYPHost`](../../../mars/comm/socket/complexconnect.cc#L552)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|
|[`kSocksATYPIPv6`](../../../mars/comm/socket/complexconnect.cc#L553)|`uint8_t`|`ConnectSocks5CheckFSM` 的成员，承载 `uint8_t`|2854|

## 2855 · [`mars/comm/socket/complexconnect.h`](../../../mars/comm/socket/complexconnect.h)

公共运行时 / 套接字 I/O。上游：`2762`、`2854`、`3399`、`3438`、`3460`、`3462`、`3480`。下游：`2741`、`2882`、`stddef.h`、`vector`。

### [`MComplexConnect`](../../../mars/comm/socket/complexconnect.h#L38) · class_specifier

公共运行时 / 套接字 I/O · `MComplexConnect`；代表操作：`~MComplexConnect`、`OnCreated`、`OnConnect`、`OnConnected`、`OnShouldVerify`、`OnVerifySend`。

### [`ComplexConnect`](../../../mars/comm/socket/complexconnect.h#L78) · class_specifier

公共运行时 / 套接字 I/O · `ComplexConnect`；代表操作：`ComplexConnect`、`~ComplexConnect`、`ConnectImpatient`、`TryCount`、`Index`、`ErrorCode`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`timeout_`](../../../mars/comm/socket/complexconnect.h#L139)|`unsigned int`|`ComplexConnect` 的成员，承载 `unsigned int`|2855|
|[`interval_`](../../../mars/comm/socket/complexconnect.h#L140)|`unsigned int`|`ComplexConnect` 的成员，承载 `unsigned int`|2855|
|[`error_interval_`](../../../mars/comm/socket/complexconnect.h#L141)|`unsigned int`|`ComplexConnect` 的成员，承载 `unsigned int`|2855|
|[`max_connect_`](../../../mars/comm/socket/complexconnect.h#L142)|`unsigned int`|`ComplexConnect` 的成员，承载 `unsigned int`|2855|
|[`trycount_`](../../../mars/comm/socket/complexconnect.h#L144)|`unsigned int`|`ComplexConnect` 的成员，承载 `unsigned int`|2855|
|[`index_`](../../../mars/comm/socket/complexconnect.h#L145)|`int`|`ComplexConnect` 的成员，承载 `int`|2855|
|[`errcode_`](../../../mars/comm/socket/complexconnect.h#L146)|`int`|`ComplexConnect` 的成员，承载 `int`|2855|
|[`index_conn_rtt_`](../../../mars/comm/socket/complexconnect.h#L148)|`int`|`ComplexConnect` 的成员，承载 `int`|2855|
|[`index_conn_totalcost_`](../../../mars/comm/socket/complexconnect.h#L149)|`int`|`ComplexConnect` 的成员，承载 `int`|2855|
|[`totalcost_`](../../../mars/comm/socket/complexconnect.h#L150)|`int`|`ComplexConnect` 的成员，承载 `int`|2855|
|[`is_interrupted_`](../../../mars/comm/socket/complexconnect.h#L151)|`bool`|`ComplexConnect` 的成员，承载 `bool`|2855|
|[`is_connective_check_failed_`](../../../mars/comm/socket/complexconnect.h#L152)|`bool`|`ComplexConnect` 的成员，承载 `bool`|2855|
|[`need_detail_log_`](../../../mars/comm/socket/complexconnect.h#L153)|`bool`|`ComplexConnect` 的成员，承载 `bool`|2855|
|[`v4_timeout_`](../../../mars/comm/socket/complexconnect.h#L154)|`unsigned int`|`ComplexConnect` 的成员，承载 `unsigned int`|2855|
|[`v6_timeout_`](../../../mars/comm/socket/complexconnect.h#L155)|`unsigned int`|`ComplexConnect` 的成员，承载 `unsigned int`|2855|
|[`indepent_timeout_`](../../../mars/comm/socket/complexconnect.h#L156)|`bool`|`ComplexConnect` 的成员，承载 `bool`|2855|

## 2858 · [`mars/comm/socket/ipv6_address_utils.h`](../../../mars/comm/socket/ipv6_address_utils.h) †

公共运行时 / 套接字 I/O。上游：`2863`。下游：`mstcpip.h`、`netinet/in.h`。

### [`uwp_in6_addr`](../../../mars/comm/socket/ipv6_address_utils.h#L92) · struct_specifier

公共运行时 / 套接字 I/O · `uwp_in6_addr`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`s6_addr32`](../../../mars/comm/socket/ipv6_address_utils.h#L93)|`UINT`|`uwp_in6_addr` 的成员，承载 `UINT`|2858|

## 2859 · [`mars/comm/socket/local_ipstack.cc`](../../../mars/comm/socket/local_ipstack.cc) †

公共运行时 / 套接字 I/O。上游：—。下游：`Iphlpapi.h`、`WS2tcpip.h`、`WinSock2.h`、`2817`、`2819`、`2821`、`2823`、`2844`、`2860`、`2882`、`2990`、`string`、`strings.h`、`vector`、`winsock.h`。

### [`sockaddr_union`](../../../mars/comm/socket/local_ipstack.cc#L37) · union_specifier

公共运行时 / 套接字 I/O · `sockaddr_union`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`generic`](../../../mars/comm/socket/local_ipstack.cc#L38)|`struct sockaddr`|`sockaddr_union` 的成员，承载 `struct sockaddr`|2859|
|[`in`](../../../mars/comm/socket/local_ipstack.cc#L39)|`struct sockaddr_in`|`sockaddr_union` 的成员，承载 `struct sockaddr_in`|2859|
|[`in6`](../../../mars/comm/socket/local_ipstack.cc#L40)|`struct sockaddr_in6`|`sockaddr_union` 的成员，承载 `struct sockaddr_in6`|2859|

## 2864 · [`mars/comm/socket/socket_address.h`](../../../mars/comm/socket/socket_address.h)

公共运行时 / 套接字 I/O。上游：`2761`、`2764`、`2779`、`2817`、`2824`、`2852`、`2854`、`2863`、`2869`、`2872`、`2873`、`2876`、`2877`、`2879`、`3395`、`3397`、`3399`、`3402`、`3404`、`3438`、`3446`、`3460`、`3462`、`3463`、`3473`。下游：`2860`、`2882`、`string.h`。

### [`socket_address`](../../../mars/comm/socket/socket_address.h#L28) · class_specifier

公共运行时 / 套接字 I/O · `socket_address`；代表操作：`socket_address`、`address_length`、`port`、`valid`、`valid_server_address`、`valid_broadcast_address`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`url`](../../../mars/comm/socket/socket_address.h#L41)|`char*`|`socket_address` 的成员，承载 `char*`|2864|
|[`ip`](../../../mars/comm/socket/socket_address.h#L42)|`char*`|`socket_address` 的成员，承载 `char*`|2864|
|[`ipv6`](../../../mars/comm/socket/socket_address.h#L43)|`char*`|`socket_address` 的成员，承载 `char*`|2864|
|[`_asv4`](../../../mars/comm/socket/socket_address.h#L77)|`sockaddr_in*`|`socket_address` 的成员，承载 `sockaddr_in*`|2864|
|[`_asv6`](../../../mars/comm/socket/socket_address.h#L78)|`sockaddr_in6*`|`socket_address` 的成员，承载 `sockaddr_in6*`|2864|
|[`addr_`](../../../mars/comm/socket/socket_address.h#L81)|`struct sockaddr_storage`|`socket_address` 的成员，承载 `struct sockaddr_storage`|2864|
|[`ip_`](../../../mars/comm/socket/socket_address.h#L82)|`char`|`socket_address` 的成员，承载 `char`|2864|
|[`url_`](../../../mars/comm/socket/socket_address.h#L83)|`char`|`socket_address` 的成员，承载 `char`|2864|

## 2870 · [`mars/comm/socket/tcpclient.h`](../../../mars/comm/socket/tcpclient.h)

公共运行时 / 套接字 I/O。上游：`2869`。下游：`list`、`2867`、`2882`、`2892`、`2898`。

### [`MTcpEvent`](../../../mars/comm/socket/tcpclient.h#L35) · class_specifier

公共运行时 / 套接字 I/O · `MTcpEvent`；代表操作：`~MTcpEvent`、`OnConnect`、`OnDisConnect`、`OnError`、`OnWrote`、`OnAllWrote`。

### [`TcpClient`](../../../mars/comm/socket/tcpclient.h#L50) · class_specifier

公共运行时 / 套接字 I/O · `TcpClient`；代表操作：`TcpClient`、`~TcpClient`、`Connect`、`Disconnect`、`DisconnectAndWait`、`HaveDataRead`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ip_`](../../../mars/comm/socket/tcpclient.h#L100)|`char*`|`TcpClient` 的成员，承载 `char*`|2870|
|[`port_`](../../../mars/comm/socket/tcpclient.h#L101)|`uint16_t`|`TcpClient` 的成员，承载 `uint16_t`|2870|
|[`socket_`](../../../mars/comm/socket/tcpclient.h#L104)|`SOCKET`|`TcpClient` 的成员，承载 `SOCKET`|2870|
|[`have_read_data_`](../../../mars/comm/socket/tcpclient.h#L105)|`bool`|`TcpClient` 的成员，承载 `bool`|2870|
|[`will_disconnect_`](../../../mars/comm/socket/tcpclient.h#L106)|`bool`|`TcpClient` 的成员，承载 `bool`|2870|
|[`writedbufid_`](../../../mars/comm/socket/tcpclient.h#L107)|`int`|`TcpClient` 的成员，承载 `int`|2870|
|[`lst_buffer_`](../../../mars/comm/socket/tcpclient.h#L108)|`std::list<AutoBuffer*>`|`TcpClient` 的成员，承载 `std::list<AutoBuffer*>`|2870|
|[`thread_`](../../../mars/comm/socket/tcpclient.h#L110)|`Thread`|`TcpClient` 的成员，承载 `Thread`|2870|
|[`write_mutex_`](../../../mars/comm/socket/tcpclient.h#L111)|`Mutex`|`TcpClient` 的成员，承载 `Mutex`|2870|
|[`read_disconnect_mutex_`](../../../mars/comm/socket/tcpclient.h#L112)|`Mutex`|`TcpClient` 的成员，承载 `Mutex`|2870|
|[`connect_mutex_`](../../../mars/comm/socket/tcpclient.h#L113)|`Mutex`|`TcpClient` 的成员，承载 `Mutex`|2870|
|[`pipe_`](../../../mars/comm/socket/tcpclient.h#L115)|`SocketBreaker`|`TcpClient` 的成员，承载 `SocketBreaker`|2870|
|[`timeout_`](../../../mars/comm/socket/tcpclient.h#L117)|`int`|`TcpClient` 的成员，承载 `int`|2870|
|[`status_`](../../../mars/comm/socket/tcpclient.h#L118)|`TTcpStatus`|`TcpClient` 的成员，承载 `TTcpStatus`|2870|

## 2872 · [`mars/comm/socket/tcpclient_fsm.h`](../../../mars/comm/socket/tcpclient_fsm.h)

公共运行时 / 套接字 I/O。上游：`2761`、`2854`、`2871`。下游：`2732`、`2864`、`2882`。

### [`TcpClientFSM`](../../../mars/comm/socket/tcpclient_fsm.h#L34) · class_specifier

公共运行时 / 套接字 I/O · `TcpClientFSM`；代表操作：`TcpClientFSM`、`~TcpClientFSM`、`RequestSend`、`Status`、`LastStatus`、`IsEndStatus`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`IP`](../../../mars/comm/socket/tcpclient_fsm.h#L58)|`char*`|`TcpClientFSM` 的成员，承载 `char*`|2872|
|[`status_`](../../../mars/comm/socket/tcpclient_fsm.h#L95)|`TSocketStatus`|`TcpClientFSM` 的成员，承载 `TSocketStatus`|2872|
|[`last_status_`](../../../mars/comm/socket/tcpclient_fsm.h#L96)|`TSocketStatus`|`TcpClientFSM` 的成员，承载 `TSocketStatus`|2872|
|[`error_`](../../../mars/comm/socket/tcpclient_fsm.h#L97)|`int`|`TcpClientFSM` 的成员，承载 `int`|2872|
|[`remote_close_`](../../../mars/comm/socket/tcpclient_fsm.h#L98)|`bool`|`TcpClientFSM` 的成员，承载 `bool`|2872|
|[`request_send_`](../../../mars/comm/socket/tcpclient_fsm.h#L99)|`bool`|`TcpClientFSM` 的成员，承载 `bool`|2872|
|[`addr_`](../../../mars/comm/socket/tcpclient_fsm.h#L101)|`socket_address`|`TcpClientFSM` 的成员，承载 `socket_address`|2872|
|[`sock_`](../../../mars/comm/socket/tcpclient_fsm.h#L102)|`SOCKET`|`TcpClientFSM` 的成员，承载 `SOCKET`|2872|
|[`start_connecttime_`](../../../mars/comm/socket/tcpclient_fsm.h#L104)|`uint64_t`|`TcpClientFSM` 的成员，承载 `uint64_t`|2872|
|[`end_connecttime_`](../../../mars/comm/socket/tcpclient_fsm.h#L105)|`uint64_t`|`TcpClientFSM` 的成员，承载 `uint64_t`|2872|
|[`send_buf_`](../../../mars/comm/socket/tcpclient_fsm.h#L107)|`AutoBuffer`|`TcpClientFSM` 的成员，承载 `AutoBuffer`|2872|
|[`recv_buf_`](../../../mars/comm/socket/tcpclient_fsm.h#L108)|`AutoBuffer`|`TcpClientFSM` 的成员，承载 `AutoBuffer`|2872|

## 2874 · [`mars/comm/socket/tcpserver.h`](../../../mars/comm/socket/tcpserver.h)

公共运行时 / 套接字 I/O。上游：`2873`。下游：`2867`、`2882`、`2891`、`2893`、`2898`。

### [`MTcpServer`](../../../mars/comm/socket/tcpserver.h#L39) · class_specifier

公共运行时 / 套接字 I/O · `MTcpServer`；代表操作：`~MTcpServer`、`OnCreate`、`OnAccept`、`OnError`。

### [`TcpServer`](../../../mars/comm/socket/tcpserver.h#L48) · class_specifier

公共运行时 / 套接字 I/O · `TcpServer`；代表操作：`TcpServer`、`~TcpServer`、`Socket`、`StartAndWait`、`StopAndWait`、`__ListenThread`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`thread_`](../../../mars/comm/socket/tcpserver.h#L68)|`mars::comm::Thread`|`TcpServer` 的成员，承载 `mars::comm::Thread`|2874|
|[`mutex_`](../../../mars/comm/socket/tcpserver.h#L69)|`mars::comm::Mutex`|`TcpServer` 的成员，承载 `mars::comm::Mutex`|2874|
|[`cond_`](../../../mars/comm/socket/tcpserver.h#L70)|`mars::comm::Condition`|`TcpServer` 的成员，承载 `mars::comm::Condition`|2874|
|[`listen_sock_`](../../../mars/comm/socket/tcpserver.h#L72)|`SOCKET`|`TcpServer` 的成员，承载 `SOCKET`|2874|
|[`bind_addr_`](../../../mars/comm/socket/tcpserver.h#L73)|`socket_address*`|`TcpServer` 的成员，承载 `socket_address*`|2874|
|[`backlog_`](../../../mars/comm/socket/tcpserver.h#L74)|`int`|`TcpServer` 的成员，承载 `int`|2874|
|[`breaker_`](../../../mars/comm/socket/tcpserver.h#L76)|`mars::comm::SocketBreaker`|`TcpServer` 的成员，承载 `mars::comm::SocketBreaker`|2874|

## 2876 · [`mars/comm/socket/tcpserver_fsm.h`](../../../mars/comm/socket/tcpserver_fsm.h)

公共运行时 / 套接字 I/O。上游：`2875`。下游：`2732`、`2864`、`2882`、`2892`、`2893`、`2990`。

### [`TcpServerFSM`](../../../mars/comm/socket/tcpserver_fsm.h#L37) · class_specifier

公共运行时 / 套接字 I/O · `TcpServerFSM`；代表操作：`TcpServerFSM`、`~TcpServerFSM`、`Status`、`IsEndStatus`、`Socket`、`Port`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`IP`](../../../mars/comm/socket/tcpserver_fsm.h#L56)|`char*`|`TcpServerFSM` 的成员，承载 `char*`|2876|
|[`status_`](../../../mars/comm/socket/tcpserver_fsm.h#L94)|`TSocketStatus`|`TcpServerFSM` 的成员，承载 `TSocketStatus`|2876|
|[`sock_`](../../../mars/comm/socket/tcpserver_fsm.h#L95)|`SOCKET`|`TcpServerFSM` 的成员，承载 `SOCKET`|2876|
|[`addr_`](../../../mars/comm/socket/tcpserver_fsm.h#L96)|`socket_address`|`TcpServerFSM` 的成员，承载 `socket_address`|2876|
|[`ip_`](../../../mars/comm/socket/tcpserver_fsm.h#L97)|`char`|`TcpServerFSM` 的成员，承载 `char`|2876|
|[`send_buf_`](../../../mars/comm/socket/tcpserver_fsm.h#L99)|`AutoBuffer`|`TcpServerFSM` 的成员，承载 `AutoBuffer`|2876|
|[`recv_buf_`](../../../mars/comm/socket/tcpserver_fsm.h#L100)|`AutoBuffer`|`TcpServerFSM` 的成员，承载 `AutoBuffer`|2876|
|[`is_write_fd_set_`](../../../mars/comm/socket/tcpserver_fsm.h#L102)|`bool`|`TcpServerFSM` 的成员，承载 `bool`|2876|
|[`write_fd_set_mutex_`](../../../mars/comm/socket/tcpserver_fsm.h#L103)|`Mutex`|`TcpServerFSM` 的成员，承载 `Mutex`|2876|

## 2877 · [`mars/comm/socket/udpclient.cc`](../../../mars/comm/socket/udpclient.cc)

公共运行时 / 套接字 I/O。上游：—。下游：`0133`、`2864`、`2878`、`2990`。

### [`UdpSendData`](../../../mars/comm/socket/udpclient.cc#L37) · struct_specifier

公共运行时 / 套接字 I/O · `UdpSendData`；代表操作：`UdpSendData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/comm/socket/udpclient.cc#L42)|`AutoBuffer`|数据|2877|

## 2878 · [`mars/comm/socket/udpclient.h`](../../../mars/comm/socket/udpclient.h)

公共运行时 / 套接字 I/O。上游：`2877`、`2879`、`3467`、`3468`。下游：`list`、`2732`、`2867`、`2882`、`2893`、`2898`、`string`。

### [`IAsyncUdpClientEvent`](../../../mars/comm/socket/udpclient.h#L40) · class_specifier

公共运行时 / 套接字 I/O · `IAsyncUdpClientEvent`；代表操作：`~IAsyncUdpClientEvent`、`OnError`、`OnDataGramRead`、`OnDataSent`。

### [`UdpClient`](../../../mars/comm/socket/udpclient.h#L49) · class_specifier

公共运行时 / 套接字 I/O · `UdpClient`；代表操作：`UdpClient`、`~UdpClient`、`SendBlock`、`ReadBlock`、`Break`、`HasBuuferToSend`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fd_socket_`](../../../mars/comm/socket/udpclient.h#L76)|`SOCKET`|`UdpClient` 的成员，承载 `SOCKET`|2878|
|[`is_v6_ip_`](../../../mars/comm/socket/udpclient.h#L77)|`bool`|`UdpClient` 的成员，承载 `bool`|2878|
|[`addr_`](../../../mars/comm/socket/udpclient.h#L78)|`struct sockaddr_in`|`UdpClient` 的成员，承载 `struct sockaddr_in`|2878|
|[`addr_v6_`](../../../mars/comm/socket/udpclient.h#L79)|`struct sockaddr_in6`|`UdpClient` 的成员，承载 `struct sockaddr_in6`|2878|
|[`event_`](../../../mars/comm/socket/udpclient.h#L80)|`IAsyncUdpClientEvent*`|`UdpClient` 的成员，承载 `IAsyncUdpClientEvent*`|2878|
|[`breaker_`](../../../mars/comm/socket/udpclient.h#L82)|`SocketBreaker`|`UdpClient` 的成员，承载 `SocketBreaker`|2878|
|[`selector_`](../../../mars/comm/socket/udpclient.h#L83)|`SocketSelect`|`UdpClient` 的成员，承载 `SocketSelect`|2878|
|[`thread_`](../../../mars/comm/socket/udpclient.h#L84)|`Thread*`|`UdpClient` 的成员，承载 `Thread*`|2878|
|[`list_buffer_`](../../../mars/comm/socket/udpclient.h#L86)|`std::list<UdpSendData>`|`UdpClient` 的成员，承载 `std::list<UdpSendData>`|2878|
|[`mutex_`](../../../mars/comm/socket/udpclient.h#L87)|`Mutex`|`UdpClient` 的成员，承载 `Mutex`|2878|

## 2879 · [`mars/comm/socket/udpserver.cc`](../../../mars/comm/socket/udpserver.cc)

公共运行时 / 套接字 I/O。上游：—。下游：`0133`、`2864`、`2878`、`2880`、`2990`。

### [`UdpServerSendData`](../../../mars/comm/socket/udpserver.cc#L38) · struct_specifier

公共运行时 / 套接字 I/O · `UdpServerSendData`；代表操作：`UdpServerSendData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/comm/socket/udpserver.cc#L44)|`AutoBuffer`|数据|2879|
|[`addr`](../../../mars/comm/socket/udpserver.cc#L45)|`struct sockaddr_in`|`UdpServerSendData` 的成员，承载 `struct sockaddr_in`|2879|

## 2880 · [`mars/comm/socket/udpserver.h`](../../../mars/comm/socket/udpserver.h)

公共运行时 / 套接字 I/O。上游：`2879`。下游：`list`、`2732`、`2867`、`2882`、`2892`、`2893`、`2898`、`string`。

### [`IAsyncUdpServerEvent`](../../../mars/comm/socket/udpserver.h#L41) · class_specifier

公共运行时 / 套接字 I/O · `IAsyncUdpServerEvent`；代表操作：`~IAsyncUdpServerEvent`、`OnError`、`OnDataGramRead`。

### [`UdpServer`](../../../mars/comm/socket/udpserver.h#L49) · class_specifier

公共运行时 / 套接字 I/O · `UdpServer`；代表操作：`UdpServer`、`~UdpServer`、`SendBroadcast`、`SendAsync`、`__InitSocket`、`__DoSelect`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fd_socket_`](../../../mars/comm/socket/udpserver.h#L65)|`SOCKET`|`UdpServer` 的成员，承载 `SOCKET`|2880|
|[`event_`](../../../mars/comm/socket/udpserver.h#L66)|`IAsyncUdpServerEvent*`|`UdpServer` 的成员，承载 `IAsyncUdpServerEvent*`|2880|
|[`breaker_`](../../../mars/comm/socket/udpserver.h#L68)|`SocketBreaker`|`UdpServer` 的成员，承载 `SocketBreaker`|2880|
|[`selector_`](../../../mars/comm/socket/udpserver.h#L69)|`SocketSelect`|`UdpServer` 的成员，承载 `SocketSelect`|2880|
|[`thread_`](../../../mars/comm/socket/udpserver.h#L70)|`Thread*`|`UdpServer` 的成员，承载 `Thread*`|2880|
|[`list_buffer_`](../../../mars/comm/socket/udpserver.h#L72)|`std::list<UdpServerSendData>`|`UdpServer` 的成员，承载 `std::list<UdpServerSendData>`|2880|
|[`mutex_`](../../../mars/comm/socket/udpserver.h#L73)|`Mutex`|`UdpServer` 的成员，承载 `Mutex`|2880|

## 2884 · [`mars/comm/string_cast.h`](../../../mars/comm/string_cast.h) †

公共运行时。上游：`2786`、`2990`、`3399`、`3560`。下游：`inttypes.h`、`limits`、`2886`、`stdint.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`strings.h`。

### [`string_cast`](../../../mars/comm/string_cast.h#L88) · class_specifier

公共运行时 · `string_cast`；代表操作：`string_cast`、`str() const`、`*() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/comm/string_cast.h#L170)|`char*`|`string_cast` 的成员，承载 `char*`|2884|
|[`value_cache_`](../../../mars/comm/string_cast.h#L171)|`char`|`string_cast` 的成员，承载 `char`|2884|

### [`__signed_number_cast`](../../../mars/comm/string_cast.h#L177) · class_specifier

公共运行时 · `__signed_number_cast`；代表操作：`__signed_number_cast`、`() const`、`valid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/comm/string_cast.h#L213)|`intmax_t`|`__signed_number_cast` 的成员，承载 `intmax_t`|2884|
|[`vaild_`](../../../mars/comm/string_cast.h#L214)|`bool`|`__signed_number_cast` 的成员，承载 `bool`|2884|

### [`__unsigned_number_cast`](../../../mars/comm/string_cast.h#L218) · class_specifier

公共运行时 · `__unsigned_number_cast`；代表操作：`__unsigned_number_cast`、`() const`、`valid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/comm/string_cast.h#L253)|`uintmax_t`|`__unsigned_number_cast` 的成员，承载 `uintmax_t`|2884|
|[`vaild_`](../../../mars/comm/string_cast.h#L254)|`bool`|`__unsigned_number_cast` 的成员，承载 `bool`|2884|

### [`__float_number_cast`](../../../mars/comm/string_cast.h#L258) · class_specifier

公共运行时 · `__float_number_cast`；代表操作：`__float_number_cast`、`() const`、`valid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/comm/string_cast.h#L282)|`double`|`__float_number_cast` 的成员，承载 `double`|2884|
|[`vaild_`](../../../mars/comm/string_cast.h#L283)|`bool`|`__float_number_cast` 的成员，承载 `bool`|2884|

### [`number_cast`](../../../mars/comm/string_cast.h#L288) · class_specifier

公共运行时 · `number_cast`；代表操作：—。

### [`number_cast<int8_t>`](../../../mars/comm/string_cast.h#L291) · class_specifier

公共运行时 · `number_cast<int8_t>`；基类 / 接口：`: public detail::__signed_number_cast<int8_t>`；代表操作：`number_cast`。

### [`number_cast<int16_t>`](../../../mars/comm/string_cast.h#L296) · class_specifier

公共运行时 · `number_cast<int16_t>`；基类 / 接口：`: public detail::__signed_number_cast<int16_t>`；代表操作：`number_cast`。

### [`number_cast<int32_t>`](../../../mars/comm/string_cast.h#L301) · class_specifier

公共运行时 · `number_cast<int32_t>`；基类 / 接口：`: public detail::__signed_number_cast<int32_t>`；代表操作：`number_cast`。

### [`number_cast<long>`](../../../mars/comm/string_cast.h#L306) · class_specifier

公共运行时 · `number_cast<long>`；基类 / 接口：`: public detail::__signed_number_cast<long>`；代表操作：`number_cast`。

### [`number_cast<long long>`](../../../mars/comm/string_cast.h#L311) · class_specifier

公共运行时 · `number_cast<long long>`；基类 / 接口：`: public detail::__signed_number_cast<long long>`；代表操作：`number_cast`。

### [`number_cast<uint8_t>`](../../../mars/comm/string_cast.h#L317) · class_specifier

公共运行时 · `number_cast<uint8_t>`；基类 / 接口：`: public detail::__unsigned_number_cast<uint8_t>`；代表操作：`number_cast`。

### [`number_cast<uint16_t>`](../../../mars/comm/string_cast.h#L322) · class_specifier

公共运行时 · `number_cast<uint16_t>`；基类 / 接口：`: public detail::__unsigned_number_cast<uint16_t>`；代表操作：`number_cast`。

### [`number_cast<uint32_t>`](../../../mars/comm/string_cast.h#L327) · class_specifier

公共运行时 · `number_cast<uint32_t>`；基类 / 接口：`: public detail::__unsigned_number_cast<uint32_t>`；代表操作：`number_cast`。

### [`number_cast<unsigned long>`](../../../mars/comm/string_cast.h#L332) · class_specifier

公共运行时 · `number_cast<unsigned long>`；基类 / 接口：`: public detail::__unsigned_number_cast<unsigned long>`；代表操作：`number_cast`。

### [`number_cast<unsigned long long>`](../../../mars/comm/string_cast.h#L337) · class_specifier

公共运行时 · `number_cast<unsigned long long>`；基类 / 接口：`: public detail::__unsigned_number_cast<unsigned long long>`；代表操作：`number_cast`。

### [`number_cast<float>`](../../../mars/comm/string_cast.h#L343) · class_specifier

公共运行时 · `number_cast<float>`；基类 / 接口：`: public detail::__float_number_cast<float>`；代表操作：`number_cast`。

### [`number_cast<double>`](../../../mars/comm/string_cast.h#L348) · class_specifier

公共运行时 · `number_cast<double>`；基类 / 接口：`: public detail::__float_number_cast<double>`；代表操作：`number_cast`。

### [`number_cast<const char*>`](../../../mars/comm/string_cast.h#L354) · class_specifier

公共运行时 · `number_cast<const char*>`；代表操作：`number_cast`、`*() const`、`valid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/comm/string_cast.h#L372)|`char*`|`number_cast<const char*>` 的成员，承载 `char*`|2884|
|[`vaild_`](../../../mars/comm/string_cast.h#L373)|`bool`|`number_cast<const char*>` 的成员，承载 `bool`|2884|

### [`number_cast<bool>`](../../../mars/comm/string_cast.h#L389) · class_specifier

公共运行时 · `number_cast<bool>`；代表操作：`number_cast`、`() const`、`valid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/comm/string_cast.h#L419)|`bool`|`number_cast<bool>` 的成员，承载 `bool`|2884|
|[`vaild_`](../../../mars/comm/string_cast.h#L420)|`bool`|`number_cast<bool>` 的成员，承载 `bool`|2884|

## 2885 · [`mars/comm/strutil.cc`](../../../mars/comm/strutil.cc) †

公共运行时。上游：—。下游：`Windows.h`、`algorithm`、`ctype.h`、`locale`、`2886`、`2990`、`openssl/md5.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`my_equal`](../../../mars/comm/strutil.cc#L306) · struct_specifier

公共运行时 · `my_equal`；代表操作：`my_equal`、`operator()`。

## 2886 · [`mars/comm/strutil.h`](../../../mars/comm/strutil.h)

公共运行时。上游：`2784`、`2785`、`2810`、`2861`、`2863`、`2884`、`2885`、`2932`、`3399`、`3401`、`3420`、`3456`、`3462`、`3475`、`3566`。下游：`sstream`、`string`、`vector`。

### [`default_delimiters`](../../../mars/comm/strutil.h#L72) · struct_specifier

公共运行时 · `default_delimiters`；代表操作：—。

### [`default_delimiters<std::string>`](../../../mars/comm/strutil.h#L74) · struct_specifier

公共运行时 · `default_delimiters<std::string>`；代表操作：`value()`。

### [`default_delimiters<std::wstring>`](../../../mars/comm/strutil.h#L80) · struct_specifier

公共运行时 · `default_delimiters<std::wstring>`；代表操作：`value()`。

### [`Tokenizer`](../../../mars/comm/strutil.h#L87) · class_specifier

公共运行时 · `Tokenizer`；代表操作：`Tokenizer`、`Reset`、`GetToken`、`NextToken`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offset_`](../../../mars/comm/strutil.h#L131)|`typename T::size_type`|`Tokenizer` 的成员，承载 `typename T::size_type`|2886|
|[`string_`](../../../mars/comm/strutil.h#L133)|`T`|`Tokenizer` 的成员，承载 `T`|2886|
|[`token_`](../../../mars/comm/strutil.h#L134)|`T`|`Tokenizer` 的成员，承载 `T`|2886|
|[`delimiters_`](../../../mars/comm/strutil.h#L135)|`T`|`Tokenizer` 的成员，承载 `T`|2886|

## 2887 · [`mars/comm/test_case/MessageQueue_test.cpp`](../../../mars/comm/test_case/MessageQueue_test.cpp)

公共运行时 / test_case。上游：—。下游：`0133`、`2810`、`2898`、`3031`。

### [`AsyncResult1`](../../../mars/comm/test_case/MessageQueue_test.cpp#L55) · class_specifier

公共运行时 / test_case · `AsyncResult1`；代表操作：`AsyncResult1`、`operator()`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_function_holder`](../../../mars/comm/test_case/MessageQueue_test.cpp#L139)|`boost::function<R()>`|`AsyncResult1` 的成员，承载 `boost::function<R()>`|2887|
|[`m_callback_function_holder`](../../../mars/comm/test_case/MessageQueue_test.cpp#L140)|`boost::function<void(R&)>`|`AsyncResult1` 的成员，承载 `boost::function<void(R&)>`|2887|
|[`m_result_holder`](../../../mars/comm/test_case/MessageQueue_test.cpp#L141)|`R`|`AsyncResult1` 的成员，承载 `R`|2887|
|[`m_result_valid_holder`](../../../mars/comm/test_case/MessageQueue_test.cpp#L142)|`bool`|`AsyncResult1` 的成员，承载 `bool`|2887|

## 2894 · [`mars/comm/thread/mutexvector.h`](../../../mars/comm/thread/mutexvector.h)

公共运行时 / 线程与同步。上游：—。下游：`2891`、`2892`。

### [`MutexVector`](../../../mars/comm/thread/mutexvector.h#L25) · class_specifier

公共运行时 / 线程与同步 · `MutexVector`；代表操作：`MutexVector`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_cond`](../../../mars/comm/thread/mutexvector.h#L35)|`Condition`|`MutexVector` 的成员，承载 `Condition`|2894|
|[`m_mutex`](../../../mars/comm/thread/mutexvector.h#L36)|`Mutex`|`MutexVector` 的成员，承载 `Mutex`|2894|
|[`m_vec`](../../../mars/comm/thread/mutexvector.h#L37)|`int`|`MutexVector` 的成员，承载 `int`|2894|
|[`m_count`](../../../mars/comm/thread/mutexvector.h#L38)|`int`|`MutexVector` 的成员，承载 `int`|2894|

### [`ScopedMutexVector`](../../../mars/comm/thread/mutexvector.h#L41) · class_specifier

公共运行时 / 线程与同步 · `ScopedMutexVector`；代表操作：`ScopedMutexVector`、`~ScopedMutexVector`、`IsLocked`、`Lock`、`UnLock`、`TryLock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`vec_`](../../../mars/comm/thread/mutexvector.h#L130)|`int`|`ScopedMutexVector` 的成员，承载 `int`|2894|
|[`islocked_`](../../../mars/comm/thread/mutexvector.h#L131)|`bool`|`ScopedMutexVector` 的成员，承载 `bool`|2894|

## 2895 · [`mars/comm/thread/runnable.h`](../../../mars/comm/thread/runnable.h)

公共运行时 / 线程与同步。上游：`2920`、`2941`。下游：—。

### [`Runnable`](../../../mars/comm/thread/runnable.h#L16) · struct_specifier

公共运行时 / 线程与同步 · `Runnable`；代表操作：`~Runnable`、`run`。

### [`RunnableFunctor`](../../../mars/comm/thread/runnable.h#L25) · class_specifier

公共运行时 / 线程与同步 · `RunnableFunctor`；基类 / 接口：`: public Runnable`；代表操作：`RunnableFunctor`、`run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`func_`](../../../mars/comm/thread/runnable.h#L34)|`T`|`RunnableFunctor` 的成员，承载 `T`|2895|

### [`RunnableFunctor<T*>`](../../../mars/comm/thread/runnable.h#L38) · class_specifier

公共运行时 / 线程与同步 · `RunnableFunctor<T*>`；基类 / 接口：`: public Runnable`；代表操作：`RunnableFunctor`、`run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`func_`](../../../mars/comm/thread/runnable.h#L51)|`T*`|`RunnableFunctor<T*>` 的成员，承载 `T*`|2895|

### [`RunnableFunctor<Runnable>`](../../../mars/comm/thread/runnable.h#L55) · class_specifier

公共运行时 / 线程与同步 · `RunnableFunctor<Runnable>`；基类 / 接口：`: public Runnable`；代表操作：`RunnableFunctor`。

### [`RunnableFunctor<Runnable*>`](../../../mars/comm/thread/runnable.h#L60) · class_specifier

公共运行时 / 线程与同步 · `RunnableFunctor<Runnable*>`；基类 / 接口：`: public Runnable`；代表操作：`RunnableFunctor`、`run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`func_`](../../../mars/comm/thread/runnable.h#L73)|`Runnable*`|`RunnableFunctor<Runnable*>` 的成员，承载 `Runnable*`|2895|

### [`TransformImplement`](../../../mars/comm/thread/runnable.h#L78) · struct_specifier

公共运行时 / 线程与同步 · `TransformImplement`；代表操作：`transform(const T& t)`。

## 2896 · [`mars/comm/thread/spinlock.h`](../../../mars/comm/thread/spinlock.h)

公共运行时 / 线程与同步。上游：`2803`、`2917`、`2938`。下游：`../../arch/powerpc/include/uapi/asm/unistd.h`、`Windows.h`、`libkern/OSAtomic.h`、`2890`、`os/lock.h`、`processthreadsapi.h`、`sched.h`。

### [`SpinLock`](../../../mars/comm/thread/spinlock.h#L41) · class_specifier

公共运行时 / 线程与同步 · `SpinLock`；代表操作：`SpinLock`、`lock`、`unlock`、`trylock`、`internal()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`lock_`](../../../mars/comm/thread/spinlock.h#L73)|`splock`|`SpinLock` 的成员，承载 `splock`|2896|

### [`SpinLock`](../../../mars/comm/thread/spinlock.h#L119) · class_specifier

公共运行时 / 线程与同步 · `SpinLock`；代表操作：`SpinLock`、`trylock`、`lock`、`unlock`、`internal()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state_`](../../../mars/comm/thread/spinlock.h#L126)|`uint32_t`|`SpinLock` 的成员，承载 `uint32_t`|2896|

## 2900 · [`mars/comm/tickcount.h`](../../../mars/comm/tickcount.h) †

公共运行时。上游：`2762`、`2869`、`2899`、`3399`、`3439`、`3470`、`3472`、`3474`、`3484`、`3566`。下游：`stdint.h`。

### [`tickcountdiff_t`](../../../mars/comm/tickcount.h#L25) · class_specifier

公共运行时 · `tickcountdiff_t`；代表操作：`tickcountdiff_t`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tickcount_diff_`](../../../mars/comm/tickcount.h#L51)|`int64_t`|`tickcountdiff_t` 的成员，承载 `int64_t`|2900|

### [`tickcount_t`](../../../mars/comm/tickcount.h#L54) · class_specifier

公共运行时 · `tickcount_t`；代表操作：`tickcount_t`、`operator-`、`operator+`、`get`、`gettickspan`、`operator<`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tickcount_`](../../../mars/comm/tickcount.h#L116)|`uint64_t`|`tickcount_t` 的成员，承载 `uint64_t`|2900|

## 2903 · [`mars/comm/tinyxml2.cc`](../../../mars/comm/tinyxml2.cc)

公共运行时。上游：`0012`。下游：`cstdarg`、`cstddef`、`2904`、`new`、`stdarg.h`、`stddef.h`。

### [`Entity`](../../../mars/comm/tinyxml2.cc#L116) · struct_specifier

公共运行时 · `Entity`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pattern`](../../../mars/comm/tinyxml2.cc#L117)|`char*`|`Entity` 的成员，承载 `char*`|2903|
|[`length`](../../../mars/comm/tinyxml2.cc#L118)|`int`|长度|2903|
|[`value`](../../../mars/comm/tinyxml2.cc#L119)|`char`|`Entity` 的成员，承载 `char`|2903|

### [`LongFitsIntoSizeTMinusOne`](../../../mars/comm/tinyxml2.cc#L1700) · struct_specifier

公共运行时 · `LongFitsIntoSizeTMinusOne`；代表操作：`Fits`。

### [`LongFitsIntoSizeTMinusOne<false>`](../../../mars/comm/tinyxml2.cc#L1707) · struct_specifier

公共运行时 · `LongFitsIntoSizeTMinusOne<false>`；代表操作：`Fits`。

## 2904 · [`mars/comm/tinyxml2.h`](../../../mars/comm/tinyxml2.h) †

公共运行时。上游：`0012`、`2903`、`3470`。下游：`android/log.h`、`assert.h`、`cctype`、`climits`、`cstdio`、`cstdlib`、`cstring`、`ctype.h`、`limits.h`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`StrPair`](../../../mars/comm/tinyxml2.h#L126) · class_specifier

公共运行时 · `StrPair`；代表操作：`StrPair`、`~StrPair`、`Set`、`Empty`、`SetInternedStr`、`SetStr`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`GetStr`](../../../mars/comm/tinyxml2.h#L154)|`char*`|`StrPair` 的成员，承载 `char*`|2904|
|[`ParseText`](../../../mars/comm/tinyxml2.h#L167)|`char*`|`StrPair` 的成员，承载 `char*`|2904|
|[`ParseName`](../../../mars/comm/tinyxml2.h#L168)|`char*`|`StrPair` 的成员，承载 `char*`|2904|
|[`_flags`](../../../mars/comm/tinyxml2.h#L178)|`int`|`StrPair` 的成员，承载 `int`|2904|
|[`_start`](../../../mars/comm/tinyxml2.h#L179)|`char*`|`StrPair` 的成员，承载 `char*`|2904|
|[`_end`](../../../mars/comm/tinyxml2.h#L180)|`char*`|`StrPair` 的成员，承载 `char*`|2904|

### [`DynArray`](../../../mars/comm/tinyxml2.h#L192) · class_specifier

公共运行时 · `DynArray`；代表操作：`DynArray`、`~DynArray`、`Clear`、`Push`、`PushArr(int count)`、`Pop`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_mem`](../../../mars/comm/tinyxml2.h#L293)|`T*`|`DynArray` 的成员，承载 `T*`|2904|
|[`_pool`](../../../mars/comm/tinyxml2.h#L294)|`T`|`DynArray` 的成员，承载 `T`|2904|
|[`_allocated`](../../../mars/comm/tinyxml2.h#L295)|`int`|`DynArray` 的成员，承载 `int`|2904|
|[`_size`](../../../mars/comm/tinyxml2.h#L296)|`int`|`DynArray` 的成员，承载 `int`|2904|

### [`MemPool`](../../../mars/comm/tinyxml2.h#L303) · class_specifier

公共运行时 · `MemPool`；代表操作：`MemPool`、`~MemPool`、`ItemSize`、`Free`、`SetTracked`、`Clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Alloc`](../../../mars/comm/tinyxml2.h#L311)|`void*`|`MemPool` 的成员，承载 `void*`|2904|

### [`MemPoolT`](../../../mars/comm/tinyxml2.h#L321) · class_specifier

公共运行时 · `MemPoolT`；基类 / 接口：`: public MemPool`；代表操作：`MemPoolT`、`~MemPoolT`、`Clear`、`ItemSize`、`CurrentAllocs`、`Alloc()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_blockPtrs`](../../../mars/comm/tinyxml2.h#L430)|`DynArray<Block*, 10>`|`MemPoolT` 的成员，承载 `DynArray<Block*, 10>`|2904|
|[`_root`](../../../mars/comm/tinyxml2.h#L431)|`Item*`|`MemPoolT` 的成员，承载 `Item*`|2904|
|[`_currentAllocs`](../../../mars/comm/tinyxml2.h#L433)|`int`|`MemPoolT` 的成员，承载 `int`|2904|
|[`_nAllocs`](../../../mars/comm/tinyxml2.h#L434)|`int`|`MemPoolT` 的成员，承载 `int`|2904|
|[`_maxAllocs`](../../../mars/comm/tinyxml2.h#L435)|`int`|`MemPoolT` 的成员，承载 `int`|2904|
|[`_nUntracked`](../../../mars/comm/tinyxml2.h#L436)|`int`|`MemPoolT` 的成员，承载 `int`|2904|

### [`MemPoolT.Item`](../../../mars/comm/tinyxml2.h#L423) · union_specifier

公共运行时 · `MemPoolT.Item`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`next`](../../../mars/comm/tinyxml2.h#L424)|`Item*`|`MemPoolT.Item` 的成员，承载 `Item*`|2904|
|[`itemData`](../../../mars/comm/tinyxml2.h#L425)|`char`|`MemPoolT.Item` 的成员，承载 `char`|2904|

### [`MemPoolT.Block`](../../../mars/comm/tinyxml2.h#L427) · struct_specifier

公共运行时 · `MemPoolT.Block`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`items`](../../../mars/comm/tinyxml2.h#L428)|`Item`|`MemPoolT.Block` 的成员，承载 `Item`|2904|

### [`XMLUtil`](../../../mars/comm/tinyxml2.h#L528) · class_specifier

公共运行时 · `XMLUtil`；代表操作：`SkipWhiteSpace(const char* p)`、`SkipWhiteSpace(char* p)`、`IsWhiteSpace`、`IsNameStartChar`、`IsNameChar`、`StringEqual`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ReadBOM`](../../../mars/comm/tinyxml2.h#L574)|`char*`|`XMLUtil` 的成员，承载 `char*`|2904|
|[`GetCharacterRef`](../../../mars/comm/tinyxml2.h#L577)|`char*`|`XMLUtil` 的成员，承载 `char*`|2904|

## 2905 · [`mars/comm/unique_resource.h`](../../../mars/comm/unique_resource.h) †

公共运行时。上游：`2852`、`2907`。下游：`2782`、`2882`、`2990`、`utility`。

### [`SocketTraits`](../../../mars/comm/unique_resource.h#L13) · struct_specifier

公共运行时 · `SocketTraits`；代表操作：`InvalidValue`、`Free`。

### [`FDTraits`](../../../mars/comm/unique_resource.h#L25) · struct_specifier

公共运行时 · `FDTraits`；代表操作：`InvalidValue`、`Free`。

### [`FileTraits`](../../../mars/comm/unique_resource.h#L37) · struct_specifier

公共运行时 · `FileTraits`；代表操作：`InvalidValue()`、`Free`。

### [`UniqueResource`](../../../mars/comm/unique_resource.h#L51) · class_specifier

公共运行时 · `UniqueResource`；代表操作：`UniqueResource`、`~UniqueResource`、`invalid_value`、`reset`、`release`、`is_valid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data_`](../../../mars/comm/unique_resource.h#L58)|`struct Data : public Traits { explicit Data(const T& t) : v(t) { xdebug2_if(v != Traits::Invali`|`UniqueResource` 的成员，承载 `struct Data : public Traits { explicit Data(const T& t) : v(t) { xdebug2_if(v != Traits::Invali`|2905|

### [`UniqueResource.Data`](../../../mars/comm/unique_resource.h#L53) · struct_specifier

公共运行时 · `UniqueResource.Data`；基类 / 接口：`: public Traits`；代表操作：`Data`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/comm/unique_resource.h#L57)|`T`|`UniqueResource.Data` 的成员，承载 `T`|2905|

## 2907 · [`mars/comm/unique_resource_factory.h`](../../../mars/comm/unique_resource_factory.h)

公共运行时。上游：`2906`。下游：`2905`、`sys/socket.h`、`winsock2.h`。

### [`UniqueResourceFactory`](../../../mars/comm/unique_resource_factory.h#L11) · class_specifier

公共运行时 · `UniqueResourceFactory`；代表操作：`CreateSocket`、`OpenFileReadOnly`、`OpenFileUpdate`、`CreateNewFile`、`OpenPFileReadOnly`、`OpenPFileUpdate`。

## 2910 · [`mars/comm/unix/socket/socketbreaker.h`](../../../mars/comm/unix/socket/socketbreaker.h)

公共运行时 / Unix 适配 / 套接字 I/O。上游：`2865`、`2909`、`2911`。下游：`mutex`。

### [`SocketBreaker`](../../../mars/comm/unix/socket/socketbreaker.h#L28) · class_specifier

公共运行时 / Unix 适配 / 套接字 I/O · `SocketBreaker`；代表操作：`SocketBreaker`、`~SocketBreaker`、`IsCreateSuc`、`ReCreate`、`Close`、`Break`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pipes_`](../../../mars/comm/unix/socket/socketbreaker.h#L53)|`int`|`SocketBreaker` 的成员，承载 `int`|2910|
|[`create_success_`](../../../mars/comm/unix/socket/socketbreaker.h#L54)|`bool`|`SocketBreaker` 的成员，承载 `bool`|2910|
|[`breaked_`](../../../mars/comm/unix/socket/socketbreaker.h#L55)|`bool`|`SocketBreaker` 的成员，承载 `bool`|2910|
|[`reason_`](../../../mars/comm/unix/socket/socketbreaker.h#L56)|`int`|`SocketBreaker` 的成员，承载 `int`|2910|
|[`mutex_`](../../../mars/comm/unix/socket/socketbreaker.h#L57)|`std::mutex`|`SocketBreaker` 的成员，承载 `std::mutex`|2910|

## 2913 · [`mars/comm/unix/socket/socketpoll.h`](../../../mars/comm/unix/socket/socketpoll.h)

公共运行时 / Unix 适配 / 套接字 I/O。上游：`2866`、`2912`。下游：`map`、`2865`、`2882`、`poll.h`、`vector`。

### [`PollEvent`](../../../mars/comm/unix/socket/socketpoll.h#L33) · struct_specifier

公共运行时 / Unix 适配 / 套接字 I/O · `PollEvent`；代表操作：`PollEvent`、`Readable`、`Writealbe`、`HangUp`、`Error`、`Invalid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`UserData`](../../../mars/comm/unix/socket/socketpoll.h#L45)|`void*`|`PollEvent` 的成员，承载 `void*`|2913|
|[`poll_event_`](../../../mars/comm/unix/socket/socketpoll.h#L49)|`pollfd`|`PollEvent` 的成员，承载 `pollfd`|2913|
|[`user_data_`](../../../mars/comm/unix/socket/socketpoll.h#L50)|`void*`|`PollEvent` 的成员，承载 `void*`|2913|

### [`SocketPoll`](../../../mars/comm/unix/socket/socketpoll.h#L53) · class_specifier

公共运行时 / Unix 适配 / 套接字 I/O · `SocketPoll`；代表操作：`SocketPoll`、`~SocketPoll`、`Consign`、`AddEvent`、`ReadEvent`、`WriteEvent`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`autoclear_`](../../../mars/comm/unix/socket/socketpoll.h#L85)|`bool`|`SocketPoll` 的成员，承载 `bool`|2913|
|[`events_`](../../../mars/comm/unix/socket/socketpoll.h#L87)|`std::vector<pollfd>`|`SocketPoll` 的成员，承载 `std::vector<pollfd>`|2913|
|[`events_user_data_`](../../../mars/comm/unix/socket/socketpoll.h#L88)|`std::map<SOCKET, void*>`|`SocketPoll` 的成员，承载 `std::map<SOCKET, void*>`|2913|
|[`triggered_events_`](../../../mars/comm/unix/socket/socketpoll.h#L89)|`std::vector<PollEvent>`|`SocketPoll` 的成员，承载 `std::vector<PollEvent>`|2913|
|[`ret_`](../../../mars/comm/unix/socket/socketpoll.h#L91)|`int`|`SocketPoll` 的成员，承载 `int`|2913|
|[`errno_`](../../../mars/comm/unix/socket/socketpoll.h#L92)|`int`|`SocketPoll` 的成员，承载 `int`|2913|

## 2915 · [`mars/comm/unix/socket/socketselect.h`](../../../mars/comm/unix/socket/socketselect.h)

公共运行时 / Unix 适配 / 套接字 I/O。上游：`2867`、`2914`。下游：`TargetConditionals.h`、`2866`、`sys/event.h`。

### [`SocketSelect`](../../../mars/comm/unix/socket/socketselect.h#L26) · class_specifier

公共运行时 / Unix 适配 / 套接字 I/O · `SocketSelect`；代表操作：`SocketSelect`、`~SocketSelect`、`PreSelect`、`Read_FD_SET`、`Write_FD_SET`、`Exception_FD_SET`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kq_`](../../../mars/comm/unix/socket/socketselect.h#L57)|`int`|`SocketSelect` 的成员，承载 `int`|2915|
|[`events_`](../../../mars/comm/unix/socket/socketselect.h#L58)|`struct kevent*`|`SocketSelect` 的成员，承载 `struct kevent*`|2915|
|[`trigered_events_`](../../../mars/comm/unix/socket/socketselect.h#L59)|`int`|`SocketSelect` 的成员，承载 `int`|2915|
|[`errno_`](../../../mars/comm/unix/socket/socketselect.h#L61)|`int`|`SocketSelect` 的成员，承载 `int`|2915|
|[`autoclear_`](../../../mars/comm/unix/socket/socketselect.h#L62)|`bool`|`SocketSelect` 的成员，承载 `bool`|2915|

### [`SocketSelect`](../../../mars/comm/unix/socket/socketselect.h#L67) · class_specifier

公共运行时 / Unix 适配 / 套接字 I/O · `SocketSelect`；代表操作：`SocketSelect`、`~SocketSelect`、`PreSelect`、`Read_FD_SET`、`Write_FD_SET`、`Exception_FD_SET`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`socket_poll_`](../../../mars/comm/unix/socket/socketselect.h#L99)|`SocketPoll`|`SocketSelect` 的成员，承载 `SocketPoll`|2915|

## 2916 · [`mars/comm/unix/thread/condition.h`](../../../mars/comm/unix/thread/condition.h)

公共运行时 / Unix 适配 / 线程与同步。上游：`2891`。下游：`climits`、`errno.h`、`2730`、`2890`、`2892`、`pthread.h`、`sys/time.h`。

### [`Condition`](../../../mars/comm/unix/thread/condition.h#L28) · class_specifier

公共运行时 / Unix 适配 / 线程与同步 · `Condition`；代表操作：`Condition`、`~Condition`、`wait`、`notifyOne`、`notifyAll`、`cancelAnyWayNotify`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`condition_`](../../../mars/comm/unix/thread/condition.h#L162)|`pthread_cond_t`|`Condition` 的成员，承载 `pthread_cond_t`|2916|
|[`mutex_`](../../../mars/comm/unix/thread/condition.h#L163)|`Mutex`|`Condition` 的成员，承载 `Mutex`|2916|
|[`anyway_notify_`](../../../mars/comm/unix/thread/condition.h#L164)|`unsigned int`|`Condition` 的成员，承载 `unsigned int`|2916|

## 2917 · [`mars/comm/unix/thread/lock.h`](../../../mars/comm/unix/thread/lock.h)

公共运行时 / Unix 适配 / 线程与同步。上游：`2892`。下游：`2730`、`2893`、`2896`、`2902`、`unistd.h`。

### [`BaseScopedLock`](../../../mars/comm/unix/thread/lock.h#L26) · class_specifier

公共运行时 / Unix 适配 / 线程与同步 · `BaseScopedLock`；代表操作：`BaseScopedLock`、`~BaseScopedLock`、`islocked`、`lock`、`unlock`、`trylock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`islocked_`](../../../mars/comm/unix/thread/lock.h#L113)|`bool`|`BaseScopedLock` 的成员，承载 `bool`|2917|

## 2918 · [`mars/comm/unix/thread/mutex.h`](../../../mars/comm/unix/thread/mutex.h)

公共运行时 / Unix 适配 / 线程与同步。上游：`2893`。下游：`errno.h`、`2730`、`2902`、`pthread.h`、`stdint.h`、`sys/time.h`。

### [`Mutex`](../../../mars/comm/unix/thread/mutex.h#L26) · class_specifier

公共运行时 / Unix 适配 / 线程与同步 · `Mutex`；代表操作：`Mutex`、`~Mutex`、`lock`、`unlock`、`trylock`、`timedlock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`magic_`](../../../mars/comm/unix/thread/mutex.h#L273)|`uintptr_t`|`Mutex` 的成员，承载 `uintptr_t`|2918|
|[`mutex_`](../../../mars/comm/unix/thread/mutex.h#L274)|`pthread_mutex_t`|`Mutex` 的成员，承载 `pthread_mutex_t`|2918|
|[`attr_`](../../../mars/comm/unix/thread/mutex.h#L275)|`pthread_mutexattr_t`|`Mutex` 的成员，承载 `pthread_mutexattr_t`|2918|

## 2920 · [`mars/comm/unix/thread/thread.h`](../../../mars/comm/unix/thread/thread.h) †

公共运行时 / Unix 适配 / 线程与同步。上游：`2898`。下游：`errno.h`、`inttypes.h`、`2730`、`2891`、`2895`、`pthread.h`、`signal.h`、`stdlib.h`、`string.h`。

### [`ThreadUtil`](../../../mars/comm/unix/thread/thread.h#L38) · class_specifier

公共运行时 / Unix 适配 / 线程与同步 · `ThreadUtil`；代表操作：`yield`、`sleep`、`usleep`、`currentthreadid`、`isruning`、`join`。

### [`Thread`](../../../mars/comm/unix/thread/thread.h#L79) · class_specifier

公共运行时 / Unix 适配 / 线程与同步 · `Thread`；代表操作：`Thread`、`~Thread`、`start`、`start_after`、`cancel_after`、`start_periodic`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`runable_ref_`](../../../mars/comm/unix/thread/thread.h#L518)|`RunnableReference*`|`Thread` 的成员，承载 `RunnableReference*`|2920|
|[`attr_`](../../../mars/comm/unix/thread/thread.h#L519)|`pthread_attr_t`|`Thread` 的成员，承载 `pthread_attr_t`|2920|
|[`outside_join_`](../../../mars/comm/unix/thread/thread.h#L520)|`bool`|`Thread` 的成员，承载 `bool`|2920|

### [`Thread.RunnableReference`](../../../mars/comm/unix/thread/thread.h#L81) · class_specifier

公共运行时 / Unix 适配 / 线程与同步 · `Thread.RunnableReference`；代表操作：`RunnableReference`、`~RunnableReference`、`AddRef`、`RemoveRef`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`target`](../../../mars/comm/unix/thread/thread.h#L129)|`Runnable*`|`Thread.RunnableReference` 的成员，承载 `Runnable*`|2920|
|[`count`](../../../mars/comm/unix/thread/thread.h#L130)|`int`|计数|2920|
|[`tid`](../../../mars/comm/unix/thread/thread.h#L131)|`thread_tid`|`Thread.RunnableReference` 的成员，承载 `thread_tid`|2920|
|[`isjoined`](../../../mars/comm/unix/thread/thread.h#L132)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2920|
|[`isended`](../../../mars/comm/unix/thread/thread.h#L133)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2920|
|[`aftertime`](../../../mars/comm/unix/thread/thread.h#L134)|`long`|`Thread.RunnableReference` 的成员，承载 `long`|2920|
|[`periodictime`](../../../mars/comm/unix/thread/thread.h#L135)|`long`|`Thread.RunnableReference` 的成员，承载 `long`|2920|
|[`iscanceldelaystart`](../../../mars/comm/unix/thread/thread.h#L136)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2920|
|[`condtime`](../../../mars/comm/unix/thread/thread.h#L137)|`Condition`|`Thread.RunnableReference` 的成员，承载 `Condition`|2920|
|[`splock`](../../../mars/comm/unix/thread/thread.h#L138)|`SpinLock`|`Thread.RunnableReference` 的成员，承载 `SpinLock`|2920|
|[`isinthread`](../../../mars/comm/unix/thread/thread.h#L139)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2920|
|[`killsig`](../../../mars/comm/unix/thread/thread.h#L140)|`int`|`Thread.RunnableReference` 的成员，承载 `int`|2920|
|[`thread_name`](../../../mars/comm/unix/thread/thread.h#L141)|`char`|`Thread.RunnableReference` 的成员，承载 `char`|2920|

## 2924 · [`mars/comm/windows/SocketSelect/SocketSelect2.h`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h)

公共运行时 / Windows 适配 / SocketSelect。上游：—。下游：`map`、`2882`、`2892`、`2926`、`2990`、`vector`。

### [`SocketSelect`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L27) · class_specifier

公共运行时 / Windows 适配 / SocketSelect · `SocketSelect`；代表操作：`SocketSelect`、`~SocketSelect`、`PreSelect`、`Read_FD_SET`、`Write_FD_SET`、`Exception_FD_SET`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`autoclear_`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L58)|`bool`|`SocketSelect` 的成员，承载 `bool`|2924|
|[`m_broken`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L60)|`bool`|`SocketSelect` 的成员，承载 `bool`|2924|
|[`m_filter_map`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L62)|`std::map<SOCKET, int>`|`SocketSelect` 的成员，承载 `std::map<SOCKET, int>`|2924|
|[`vec_events_`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L63)|`std::vector<WSAEVENT>`|`SocketSelect` 的成员，承载 `std::vector<WSAEVENT>`|2924|
|[`errno_`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L64)|`int`|`SocketSelect` 的成员，承载 `int`|2924|
|[`writefd_`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L66)|`fd_set`|`SocketSelect` 的成员，承载 `fd_set`|2924|
|[`readfd_`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L67)|`fd_set`|`SocketSelect` 的成员，承载 `fd_set`|2924|
|[`exceptionfd_`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h#L68)|`fd_set`|`SocketSelect` 的成员，承载 `fd_set`|2924|

## 2926 · [`mars/comm/windows/SocketSelect/socketbreaker.h`](../../../mars/comm/windows/SocketSelect/socketbreaker.h)

公共运行时 / Windows 适配 / SocketSelect。上游：`2924`、`2925`。下游：`2882`、`2892`。

### [`SocketBreaker`](../../../mars/comm/windows/SocketSelect/socketbreaker.h#L10) · class_specifier

公共运行时 / Windows 适配 / SocketSelect · `SocketBreaker`；代表操作：`SocketBreaker`、`~SocketBreaker`、`IsCreateSuc`、`ReCreate`、`Close`、`Break`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_mutex`](../../../mars/comm/windows/SocketSelect/socketbreaker.h#L36)|`Mutex`|`SocketBreaker` 的成员，承载 `Mutex`|2926|
|[`m_event`](../../../mars/comm/windows/SocketSelect/socketbreaker.h#L37)|`WSAEVENT`|`SocketBreaker` 的成员，承载 `WSAEVENT`|2926|
|[`m_create_success`](../../../mars/comm/windows/SocketSelect/socketbreaker.h#L38)|`bool`|`SocketBreaker` 的成员，承载 `bool`|2926|
|[`m_broken`](../../../mars/comm/windows/SocketSelect/socketbreaker.h#L39)|`bool`|`SocketBreaker` 的成员，承载 `bool`|2926|
|[`m_exception`](../../../mars/comm/windows/SocketSelect/socketbreaker.h#L40)|`int`|`SocketBreaker` 的成员，承载 `int`|2926|
|[`m_reason`](../../../mars/comm/windows/SocketSelect/socketbreaker.h#L41)|`int`|`SocketBreaker` 的成员，承载 `int`|2926|

## 2929 · [`mars/comm/windows/TssGC.h`](../../../mars/comm/windows/TssGC.h)

公共运行时 / Windows 适配。上游：`2928`。下游：`list`、`map`、`set`、`windows.h`、`xthreads.h`。

### [`TssResList`](../../../mars/comm/windows/TssGC.h#L24) · struct_specifier

公共运行时 / Windows 适配 · `TssResList`；代表操作：`add`、`clearAll`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pfnFree`](../../../mars/comm/windows/TssGC.h#L25)|`tss_dtor_t`|`TssResList` 的成员，承载 `tss_dtor_t`|2929|
|[`m_list`](../../../mars/comm/windows/TssGC.h#L26)|`std::map<DWORD, void*>`|`TssResList` 的成员，承载 `std::map<DWORD, void*>`|2929|

### [`TssGC`](../../../mars/comm/windows/TssGC.h#L48) · class_specifier

公共运行时 / Windows 适配 · `TssGC`；代表操作：`add`、`uninit`、`init`、`lock`、`unlock`、`checkThread`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mTssList`](../../../mars/comm/windows/TssGC.h#L56)|`std::map<void*, TssResList>`|`TssGC` 的成员，承载 `std::map<void*, TssResList>`|2929|
|[`mLock`](../../../mars/comm/windows/TssGC.h#L57)|`CRITICAL_SECTION`|`TssGC` 的成员，承载 `CRITICAL_SECTION`|2929|
|[`mLockInitFlag`](../../../mars/comm/windows/TssGC.h#L58)|`bool`|`TssGC` 的成员，承载 `bool`|2929|
|[`mLastCheckTime`](../../../mars/comm/windows/TssGC.h#L59)|`DWORD`|`TssGC` 的成员，承载 `DWORD`|2929|

## 2931 · [`mars/comm/windows/dirent.h`](../../../mars/comm/windows/dirent.h) †

公共运行时 / Windows 适配。上游：`2944`。下游：`assert.h`、`stdlib.h`、`string.h`、`tchar.h`、`windows.h`。

### [`dirent`](../../../mars/comm/windows/dirent.h#L59) · struct_specifier

公共运行时 / Windows 适配 · `dirent`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`d_name`](../../../mars/comm/windows/dirent.h#L61)|`char`|`dirent` 的成员，承载 `char`|2931|
|[`data`](../../../mars/comm/windows/dirent.h#L64)|`WIN32_FIND_DATA`|数据|2931|

### [`DIR`](../../../mars/comm/windows/dirent.h#L67) · struct_specifier

公共运行时 / Windows 适配 · `DIR`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`current`](../../../mars/comm/windows/dirent.h#L69)|`dirent`|`DIR` 的成员，承载 `dirent`|2931|
|[`cached`](../../../mars/comm/windows/dirent.h#L72)|`int`|`DIR` 的成员，承载 `int`|2931|
|[`search_handle`](../../../mars/comm/windows/dirent.h#L75)|`HANDLE`|`DIR` 的成员，承载 `HANDLE`|2931|
|[`patt`](../../../mars/comm/windows/dirent.h#L78)|`TCHAR`|`DIR` 的成员，承载 `TCHAR`|2931|

## 2933 · [`mars/comm/windows/projdef.h`](../../../mars/comm/windows/projdef.h) †

公共运行时 / Windows 适配。上游：`2846`、`2932`、`4201`、`4203`、`4205`、`4217`、`4223`、`4252`。下游：`WinSock2.h`、`Windows.h`、`basetsd.h`、`io.h`、`stdint.h`、`stdio.h`、`string.h`、`winapifamily.h`。

### [`tcp_info`](../../../mars/comm/windows/projdef.h#L112) · struct_specifier

公共运行时 / Windows 适配 · `tcp_info`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/comm/windows/projdef.h#L113)|`void*`|`tcp_info` 的成员，承载 `void*`|2933|

## 2936 · [`mars/comm/windows/sys/time.h`](../../../mars/comm/windows/sys/time.h) †

公共运行时 / Windows 适配 / sys。上游：`2902`、`2935`。下游：`Windows.h`、`winsock2.h`。

### [`timespec`](../../../mars/comm/windows/sys/time.h#L33) · struct_specifier

公共运行时 / Windows 适配 / sys · `timespec`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tv_sec`](../../../mars/comm/windows/sys/time.h#L34)|`long`|`timespec` 的成员，承载 `long`|2936|
|[`tv_nsec`](../../../mars/comm/windows/sys/time.h#L35)|`long`|`timespec` 的成员，承载 `long`|2936|

### [`timezone`](../../../mars/comm/windows/sys/time.h#L39) · struct_specifier

公共运行时 / Windows 适配 / sys · `timezone`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tz_minuteswest`](../../../mars/comm/windows/sys/time.h#L40)|`int`|`timezone` 的成员，承载 `int`|2936|
|[`tz_dsttime`](../../../mars/comm/windows/sys/time.h#L41)|`int`|`timezone` 的成员，承载 `int`|2936|

## 2937 · [`mars/comm/windows/thread/condition.h`](../../../mars/comm/windows/thread/condition.h)

公共运行时 / Windows 适配 / 线程与同步。上游：`2891`、`2941`。下游：`climits`、`errno.h`、`2363`、`2730`、`2890`、`2892`。

### [`Condition`](../../../mars/comm/windows/thread/condition.h#L27) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `Condition`；代表操作：`Condition`、`~Condition`、`wait`、`notifyOne`、`notifyAll`、`cancelAnyWayNotify`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`condition_`](../../../mars/comm/windows/thread/condition.h#L101)|`boost::condition`|`Condition` 的成员，承载 `boost::condition`|2937|
|[`mutex_`](../../../mars/comm/windows/thread/condition.h#L102)|`Mutex`|`Condition` 的成员，承载 `Mutex`|2937|
|[`anyway_notify_`](../../../mars/comm/windows/thread/condition.h#L103)|`unsigned int`|`Condition` 的成员，承载 `unsigned int`|2937|

## 2938 · [`mars/comm/windows/thread/lock.h`](../../../mars/comm/windows/thread/lock.h)

公共运行时 / Windows 适配 / 线程与同步。上游：`2892`。下游：`2730`、`2893`、`2896`、`unistd.h`。

### [`BaseScopedLock`](../../../mars/comm/windows/thread/lock.h#L24) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `BaseScopedLock`；代表操作：`BaseScopedLock`、`~BaseScopedLock`、`islocked`、`timedlock`、`lock`、`unlock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`islocked_`](../../../mars/comm/windows/thread/lock.h#L97)|`bool`|`BaseScopedLock` 的成员，承载 `bool`|2938|

## 2939 · [`mars/comm/windows/thread/mutex.h`](../../../mars/comm/windows/thread/mutex.h)

公共运行时 / Windows 适配 / 线程与同步。上游：`2893`。下游：`errno.h`、`2730`、`mutex`。

### [`Mutex`](../../../mars/comm/windows/thread/mutex.h#L27) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `Mutex`；代表操作：`Mutex`、`~Mutex`、`lock`、`unlock`、`trylock`、`islocked`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex_`](../../../mars/comm/windows/thread/mutex.h#L69)|`std::mutex`|`Mutex` 的成员，承载 `std::mutex`|2939|

### [`RecursiveMutex`](../../../mars/comm/windows/thread/mutex.h#L72) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `RecursiveMutex`；代表操作：`RecursiveMutex`、`~RecursiveMutex`、`lock`、`unlock`、`trylock`、`islocked`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_mutex`](../../../mars/comm/windows/thread/mutex.h#L114)|`std::recursive_mutex`|`RecursiveMutex` 的成员，承载 `std::recursive_mutex`|2939|

## 2940 · [`mars/comm/windows/thread/thread-interupte.cpp`](../../../mars/comm/windows/thread/thread-interupte.cpp) †

公共运行时 / Windows 适配 / 线程与同步。上游：—。下游：`Activation.h`、`algorithm`、`atomic`、`0086`、`0378`、`0423`、`1850`、`2364`、`2377`、`2402`、`2432`、`2455`、`2486`、`2489`、`memory`、`mutex`、`process.h`、`stdio.h`、`windows.h`、`windows.system.threading.h`、`wrl\client.h`、`wrl\event.h`、`wrl\ftm.h`、`wrl\wrappers\corewrappers.h`。

### [`_REASON_CONTEXT`](../../../mars/comm/windows/thread/thread-interupte.cpp#L99) · struct_specifier

公共运行时 / Windows 适配 / 线程与同步 · `_REASON_CONTEXT`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Version`](../../../mars/comm/windows/thread/thread-interupte.cpp#L100)|`ULONG`|`_REASON_CONTEXT` 的成员，承载 `ULONG`|2940|
|[`Flags`](../../../mars/comm/windows/thread/thread-interupte.cpp#L101)|`DWORD`|`_REASON_CONTEXT` 的成员，承载 `DWORD`|2940|
|[`Reason`](../../../mars/comm/windows/thread/thread-interupte.cpp#L110)|`union { LPWSTR SimpleReasonString; struct { HMODULE LocalizedReasonModule; ULONG LocalizedReaso`|`_REASON_CONTEXT` 的成员，承载 `union { LPWSTR SimpleReasonString; struct { HMODULE LocalizedReasonModule; ULONG LocalizedReaso`|2940|

### [`_REASON_CONTEXT.匿名@102`](../../../mars/comm/windows/thread/thread-interupte.cpp#L102) · union_specifier

公共运行时 / Windows 适配 / 线程与同步 · `_REASON_CONTEXT.匿名@102`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`SimpleReasonString`](../../../mars/comm/windows/thread/thread-interupte.cpp#L103)|`LPWSTR`|`_REASON_CONTEXT.匿名@102` 的成员，承载 `LPWSTR`|2940|
|[`Detailed`](../../../mars/comm/windows/thread/thread-interupte.cpp#L109)|`struct { HMODULE LocalizedReasonModule; ULONG LocalizedReasonId; ULONG ReasonStringCount; LPWST`|`_REASON_CONTEXT.匿名@102` 的成员，承载 `struct { HMODULE LocalizedReasonModule; ULONG LocalizedReasonId; ULONG ReasonStringCount; LPWST`|2940|

### [`_REASON_CONTEXT.匿名@102.匿名@104`](../../../mars/comm/windows/thread/thread-interupte.cpp#L104) · struct_specifier

公共运行时 / Windows 适配 / 线程与同步 · `_REASON_CONTEXT.匿名@102.匿名@104`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LocalizedReasonModule`](../../../mars/comm/windows/thread/thread-interupte.cpp#L105)|`HMODULE`|`_REASON_CONTEXT.匿名@102.匿名@104` 的成员，承载 `HMODULE`|2940|
|[`LocalizedReasonId`](../../../mars/comm/windows/thread/thread-interupte.cpp#L106)|`ULONG`|`_REASON_CONTEXT.匿名@102.匿名@104` 的成员，承载 `ULONG`|2940|
|[`ReasonStringCount`](../../../mars/comm/windows/thread/thread-interupte.cpp#L107)|`ULONG`|`_REASON_CONTEXT.匿名@102.匿名@104` 的成员，承载 `ULONG`|2940|
|[`ReasonStrings`](../../../mars/comm/windows/thread/thread-interupte.cpp#L108)|`LPWSTR*`|`_REASON_CONTEXT.匿名@102.匿名@104` 的成员，承载 `LPWSTR*`|2940|

## 2941 · [`mars/comm/windows/thread/thread.h`](../../../mars/comm/windows/thread/thread.h)

公共运行时 / Windows 适配 / 线程与同步。上游：`2898`。下游：`errno.h`、`2730`、`2895`、`2937`、`3152`、`stdlib.h`、`xtimec.h`。

### [`ThreadUtil`](../../../mars/comm/windows/thread/thread.h#L35) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `ThreadUtil`；代表操作：`yield`、`sleep`、`usleep`、`currentthreadid`、`isruning`、`createThread`。

### [`Thread`](../../../mars/comm/windows/thread/thread.h#L109) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `Thread`；代表操作：`Thread`、`~Thread`、`start`、`start_after`、`cancel_after`、`start_periodic`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_runableref`](../../../mars/comm/windows/thread/thread.h#L448)|`RunnableReference*`|`Thread` 的成员，承载 `RunnableReference*`|2941|
|[`outside_join_`](../../../mars/comm/windows/thread/thread.h#L449)|`bool`|`Thread` 的成员，承载 `bool`|2941|

### [`Thread.RunnableReference`](../../../mars/comm/windows/thread/thread.h#L111) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `Thread.RunnableReference`；代表操作：`RunnableReference`、`~RunnableReference`、`AddRef`、`RemoveRef`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`target`](../../../mars/comm/windows/thread/thread.h#L164)|`Runnable*`|`Thread.RunnableReference` 的成员，承载 `Runnable*`|2941|
|[`count`](../../../mars/comm/windows/thread/thread.h#L165)|`int`|计数|2941|
|[`m_th`](../../../mars/comm/windows/thread/thread.h#L167)|`thread_handler`|`Thread.RunnableReference` 的成员，承载 `thread_handler`|2941|
|[`isjoined`](../../../mars/comm/windows/thread/thread.h#L168)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2941|
|[`isended`](../../../mars/comm/windows/thread/thread.h#L169)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2941|
|[`aftertime`](../../../mars/comm/windows/thread/thread.h#L170)|`unsigned int`|`Thread.RunnableReference` 的成员，承载 `unsigned int`|2941|
|[`periodictime`](../../../mars/comm/windows/thread/thread.h#L171)|`unsigned int`|`Thread.RunnableReference` 的成员，承载 `unsigned int`|2941|
|[`iscanceldelaystart`](../../../mars/comm/windows/thread/thread.h#L172)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2941|
|[`condtime`](../../../mars/comm/windows/thread/thread.h#L173)|`Condition`|`Thread.RunnableReference` 的成员，承载 `Condition`|2941|
|[`splock`](../../../mars/comm/windows/thread/thread.h#L174)|`SpinLock`|`Thread.RunnableReference` 的成员，承载 `SpinLock`|2941|
|[`isinthread`](../../../mars/comm/windows/thread/thread.h#L175)|`bool`|`Thread.RunnableReference` 的成员，承载 `bool`|2941|
|[`killsig`](../../../mars/comm/windows/thread/thread.h#L176)|`int`|`Thread.RunnableReference` 的成员，承载 `int`|2941|

## 2942 · [`mars/comm/windows/thread/tss.h`](../../../mars/comm/windows/thread/tss.h) †

公共运行时 / Windows 适配 / 线程与同步。上游：—。下游：`TssGC.h`、`2730`、`thr/threads.h`。

### [`TssValuePack`](../../../mars/comm/windows/thread/tss.h#L17) · struct_specifier

公共运行时 / Windows 适配 / 线程与同步 · `TssValuePack`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_cleanup`](../../../mars/comm/windows/thread/tss.h#L18)|`tss_dtor_t`|`TssValuePack` 的成员，承载 `tss_dtor_t`|2942|
|[`m_pVal`](../../../mars/comm/windows/thread/tss.h#L19)|`void*`|`TssValuePack` 的成员，承载 `void*`|2942|

### [`Tss`](../../../mars/comm/windows/thread/tss.h#L22) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `Tss`；代表操作：`Tss`、`~Tss`、`get() const`、`set`、`on_thread_exitOrTssFreeed`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_dwTlsIndex`](../../../mars/comm/windows/thread/tss.h#L59)|`int`|`Tss` 的成员，承载 `int`|2942|
|[`m_cleanup`](../../../mars/comm/windows/thread/tss.h#L60)|`tss_dtor_t`|`Tss` 的成员，承载 `tss_dtor_t`|2942|

### [`Tss`](../../../mars/comm/windows/thread/tss.h#L76) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `Tss`；代表操作：`Tss`、`~Tss`、`get() const`、`set`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_dwTlsIndex`](../../../mars/comm/windows/thread/tss.h#L102)|`int`|`Tss` 的成员，承载 `int`|2942|
|[`m_cleanup`](../../../mars/comm/windows/thread/tss.h#L103)|`tss_dtor_t`|`Tss` 的成员，承载 `tss_dtor_t`|2942|

### [`Tss`](../../../mars/comm/windows/thread/tss.h#L112) · class_specifier

公共运行时 / Windows 适配 / 线程与同步 · `Tss`；代表操作：`Tss`、`~Tss`、`get() const`、`set`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_key`](../../../mars/comm/windows/thread/tss.h#L136)|`tss_t`|`Tss` 的成员，承载 `tss_t`|2942|

## 2949 · [`mars/comm/windows/win32/winhttp.h`](../../../mars/comm/windows/win32/winhttp.h) †

公共运行时 / Windows 适配 / win32。上游：—。下游：`WinInet.h`、`poppack.h`、`pshpack4.h`、`pshpack8.h`。

### [`WINHTTP_ASYNC_RESULT`](../../../mars/comm/windows/win32/winhttp.h#L106) · struct_specifier

公共运行时 / Windows 适配 / win32 · `WINHTTP_ASYNC_RESULT`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dwResult`](../../../mars/comm/windows/win32/winhttp.h#L107)|`DWORD_PTR`|`WINHTTP_ASYNC_RESULT` 的成员，承载 `DWORD_PTR`|2949|
|[`dwError`](../../../mars/comm/windows/win32/winhttp.h#L108)|`DWORD`|`WINHTTP_ASYNC_RESULT` 的成员，承载 `DWORD`|2949|

### [`WINHTTP_PROXY_INFO`](../../../mars/comm/windows/win32/winhttp.h#L181) · struct_specifier

公共运行时 / Windows 适配 / win32 · `WINHTTP_PROXY_INFO`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dwAccessType`](../../../mars/comm/windows/win32/winhttp.h#L182)|`DWORD`|`WINHTTP_PROXY_INFO` 的成员，承载 `DWORD`|2949|
|[`lpszProxy`](../../../mars/comm/windows/win32/winhttp.h#L183)|`LPWSTR`|`WINHTTP_PROXY_INFO` 的成员，承载 `LPWSTR`|2949|
|[`lpszProxyBypass`](../../../mars/comm/windows/win32/winhttp.h#L184)|`LPWSTR`|`WINHTTP_PROXY_INFO` 的成员，承载 `LPWSTR`|2949|

### [`WINHTTP_AUTOPROXY_OPTIONS`](../../../mars/comm/windows/win32/winhttp.h#L190) · struct_specifier

公共运行时 / Windows 适配 / win32 · `WINHTTP_AUTOPROXY_OPTIONS`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dwFlags`](../../../mars/comm/windows/win32/winhttp.h#L191)|`DWORD`|`WINHTTP_AUTOPROXY_OPTIONS` 的成员，承载 `DWORD`|2949|
|[`dwAutoDetectFlags`](../../../mars/comm/windows/win32/winhttp.h#L192)|`DWORD`|`WINHTTP_AUTOPROXY_OPTIONS` 的成员，承载 `DWORD`|2949|
|[`lpszAutoConfigUrl`](../../../mars/comm/windows/win32/winhttp.h#L193)|`LPCWSTR`|`WINHTTP_AUTOPROXY_OPTIONS` 的成员，承载 `LPCWSTR`|2949|
|[`lpvReserved`](../../../mars/comm/windows/win32/winhttp.h#L194)|`LPVOID`|`WINHTTP_AUTOPROXY_OPTIONS` 的成员，承载 `LPVOID`|2949|
|[`dwReserved`](../../../mars/comm/windows/win32/winhttp.h#L195)|`DWORD`|`WINHTTP_AUTOPROXY_OPTIONS` 的成员，承载 `DWORD`|2949|
|[`fAutoLogonIfChallenged`](../../../mars/comm/windows/win32/winhttp.h#L196)|`BOOL`|`WINHTTP_AUTOPROXY_OPTIONS` 的成员，承载 `BOOL`|2949|

### [`WINHTTP_CERTIFICATE_INFO`](../../../mars/comm/windows/win32/winhttp.h#L214) · struct_specifier

公共运行时 / Windows 适配 / win32 · `WINHTTP_CERTIFICATE_INFO`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ftExpiry`](../../../mars/comm/windows/win32/winhttp.h#L219)|`FILETIME`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `FILETIME`|2949|
|[`ftStart`](../../../mars/comm/windows/win32/winhttp.h#L225)|`FILETIME`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `FILETIME`|2949|
|[`lpszSubjectInfo`](../../../mars/comm/windows/win32/winhttp.h#L232)|`LPWSTR`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `LPWSTR`|2949|
|[`lpszIssuerInfo`](../../../mars/comm/windows/win32/winhttp.h#L239)|`LPWSTR`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `LPWSTR`|2949|
|[`lpszProtocolName`](../../../mars/comm/windows/win32/winhttp.h#L246)|`LPWSTR`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `LPWSTR`|2949|
|[`lpszSignatureAlgName`](../../../mars/comm/windows/win32/winhttp.h#L253)|`LPWSTR`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `LPWSTR`|2949|
|[`lpszEncryptionAlgName`](../../../mars/comm/windows/win32/winhttp.h#L260)|`LPWSTR`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `LPWSTR`|2949|
|[`dwKeySize`](../../../mars/comm/windows/win32/winhttp.h#L266)|`DWORD`|`WINHTTP_CERTIFICATE_INFO` 的成员，承载 `DWORD`|2949|

### [`WINHTTP_CONNECTION_INFO`](../../../mars/comm/windows/win32/winhttp.h#L271) · struct_specifier

公共运行时 / Windows 适配 / win32 · `WINHTTP_CONNECTION_INFO`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cbSize`](../../../mars/comm/windows/win32/winhttp.h#L272)|`DWORD`|`WINHTTP_CONNECTION_INFO` 的成员，承载 `DWORD`|2949|
|[`LocalAddress`](../../../mars/comm/windows/win32/winhttp.h#L273)|`SOCKADDR_STORAGE`|`WINHTTP_CONNECTION_INFO` 的成员，承载 `SOCKADDR_STORAGE`|2949|
|[`RemoteAddress`](../../../mars/comm/windows/win32/winhttp.h#L274)|`SOCKADDR_STORAGE`|`WINHTTP_CONNECTION_INFO` 的成员，承载 `SOCKADDR_STORAGE`|2949|

### [`tagWINHTTP_CREDS`](../../../mars/comm/windows/win32/winhttp.h#L504) · struct_specifier

公共运行时 / Windows 适配 / win32 · `tagWINHTTP_CREDS`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`lpszUserName`](../../../mars/comm/windows/win32/winhttp.h#L505)|`LPSTR`|`tagWINHTTP_CREDS` 的成员，承载 `LPSTR`|2949|
|[`lpszPassword`](../../../mars/comm/windows/win32/winhttp.h#L506)|`LPSTR`|`tagWINHTTP_CREDS` 的成员，承载 `LPSTR`|2949|
|[`lpszRealm`](../../../mars/comm/windows/win32/winhttp.h#L507)|`LPSTR`|`tagWINHTTP_CREDS` 的成员，承载 `LPSTR`|2949|
|[`dwAuthScheme`](../../../mars/comm/windows/win32/winhttp.h#L508)|`DWORD`|`tagWINHTTP_CREDS` 的成员，承载 `DWORD`|2949|
|[`lpszHostName`](../../../mars/comm/windows/win32/winhttp.h#L509)|`LPSTR`|`tagWINHTTP_CREDS` 的成员，承载 `LPSTR`|2949|
|[`dwPort`](../../../mars/comm/windows/win32/winhttp.h#L510)|`DWORD`|`tagWINHTTP_CREDS` 的成员，承载 `DWORD`|2949|

### [`tagWINHTTP_CREDS_EX`](../../../mars/comm/windows/win32/winhttp.h#L515) · struct_specifier

公共运行时 / Windows 适配 / win32 · `tagWINHTTP_CREDS_EX`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`lpszUserName`](../../../mars/comm/windows/win32/winhttp.h#L516)|`LPSTR`|`tagWINHTTP_CREDS_EX` 的成员，承载 `LPSTR`|2949|
|[`lpszPassword`](../../../mars/comm/windows/win32/winhttp.h#L517)|`LPSTR`|`tagWINHTTP_CREDS_EX` 的成员，承载 `LPSTR`|2949|
|[`lpszRealm`](../../../mars/comm/windows/win32/winhttp.h#L518)|`LPSTR`|`tagWINHTTP_CREDS_EX` 的成员，承载 `LPSTR`|2949|
|[`dwAuthScheme`](../../../mars/comm/windows/win32/winhttp.h#L519)|`DWORD`|`tagWINHTTP_CREDS_EX` 的成员，承载 `DWORD`|2949|
|[`lpszHostName`](../../../mars/comm/windows/win32/winhttp.h#L520)|`LPSTR`|`tagWINHTTP_CREDS_EX` 的成员，承载 `LPSTR`|2949|
|[`dwPort`](../../../mars/comm/windows/win32/winhttp.h#L521)|`DWORD`|`tagWINHTTP_CREDS_EX` 的成员，承载 `DWORD`|2949|
|[`lpszUrl`](../../../mars/comm/windows/win32/winhttp.h#L522)|`LPSTR`|`tagWINHTTP_CREDS_EX` 的成员，承载 `LPSTR`|2949|

### [`WINHTTP_CURRENT_USER_IE_PROXY_CONFIG`](../../../mars/comm/windows/win32/winhttp.h#L973) · struct_specifier

公共运行时 / Windows 适配 / win32 · `WINHTTP_CURRENT_USER_IE_PROXY_CONFIG`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fAutoDetect`](../../../mars/comm/windows/win32/winhttp.h#L974)|`BOOL`|`WINHTTP_CURRENT_USER_IE_PROXY_CONFIG` 的成员，承载 `BOOL`|2949|
|[`lpszAutoConfigUrl`](../../../mars/comm/windows/win32/winhttp.h#L975)|`LPWSTR`|`WINHTTP_CURRENT_USER_IE_PROXY_CONFIG` 的成员，承载 `LPWSTR`|2949|
|[`lpszProxy`](../../../mars/comm/windows/win32/winhttp.h#L976)|`LPWSTR`|`WINHTTP_CURRENT_USER_IE_PROXY_CONFIG` 的成员，承载 `LPWSTR`|2949|
|[`lpszProxyBypass`](../../../mars/comm/windows/win32/winhttp.h#L977)|`LPWSTR`|`WINHTTP_CURRENT_USER_IE_PROXY_CONFIG` 的成员，承载 `LPWSTR`|2949|

## 2961 · [`mars/comm/windows/zlib/deflate.c`](../../../mars/comm/windows/zlib/deflate.c) †

公共运行时 / Windows 适配 / zlib。上游：—。下游：`2962`。

### [`config_s`](../../../mars/comm/windows/zlib/deflate.c#L115) · struct_specifier

公共运行时 / Windows 适配 / zlib · `config_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`good_length`](../../../mars/comm/windows/zlib/deflate.c#L116)|`ush`|`config_s` 的成员，承载 `ush`|2961|
|[`max_lazy`](../../../mars/comm/windows/zlib/deflate.c#L117)|`ush`|`config_s` 的成员，承载 `ush`|2961|
|[`nice_length`](../../../mars/comm/windows/zlib/deflate.c#L118)|`ush`|`config_s` 的成员，承载 `ush`|2961|
|[`max_chain`](../../../mars/comm/windows/zlib/deflate.c#L119)|`ush`|`config_s` 的成员，承载 `ush`|2961|
|[`func`](../../../mars/comm/windows/zlib/deflate.c#L120)|`compress_func`|`config_s` 的成员，承载 `compress_func`|2961|

### [`static_tree_desc_s`](../../../mars/comm/windows/zlib/deflate.c#L153) · struct_specifier

公共运行时 / Windows 适配 / zlib · `static_tree_desc_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/comm/windows/zlib/deflate.c#L154)|`int`|`static_tree_desc_s` 的成员，承载 `int`|2961|

## 2962 · [`mars/comm/windows/zlib/deflate.h`](../../../mars/comm/windows/zlib/deflate.h) †

公共运行时 / Windows 适配 / zlib。上游：`2961`、`2976`。下游：`2982`。

### [`ct_data_s`](../../../mars/comm/windows/zlib/deflate.h#L64) · struct_specifier

公共运行时 / Windows 适配 / zlib · `ct_data_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fc`](../../../mars/comm/windows/zlib/deflate.h#L68)|`union { ush freq; /* frequency count */ ush code; /* bit string */ }`|`ct_data_s` 的成员，承载 `union { ush freq; /* frequency count */ ush code; /* bit string */ }`|2962|
|[`dl`](../../../mars/comm/windows/zlib/deflate.h#L72)|`union { ush dad; /* father node in Huffman tree */ ush len; /* length of bit string */ }`|`ct_data_s` 的成员，承载 `union { ush dad; /* father node in Huffman tree */ ush len; /* length of bit string */ }`|2962|

### [`ct_data_s.匿名@65`](../../../mars/comm/windows/zlib/deflate.h#L65) · union_specifier

公共运行时 / Windows 适配 / zlib · `ct_data_s.匿名@65`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`freq`](../../../mars/comm/windows/zlib/deflate.h#L66)|`ush`|`ct_data_s.匿名@65` 的成员，承载 `ush`|2962|
|[`code`](../../../mars/comm/windows/zlib/deflate.h#L67)|`ush`|`ct_data_s.匿名@65` 的成员，承载 `ush`|2962|

### [`ct_data_s.匿名@69`](../../../mars/comm/windows/zlib/deflate.h#L69) · union_specifier

公共运行时 / Windows 适配 / zlib · `ct_data_s.匿名@69`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dad`](../../../mars/comm/windows/zlib/deflate.h#L70)|`ush`|`ct_data_s.匿名@69` 的成员，承载 `ush`|2962|
|[`len`](../../../mars/comm/windows/zlib/deflate.h#L71)|`ush`|`ct_data_s.匿名@69` 的成员，承载 `ush`|2962|

### [`tree_desc_s`](../../../mars/comm/windows/zlib/deflate.h#L82) · struct_specifier

公共运行时 / Windows 适配 / zlib · `tree_desc_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dyn_tree`](../../../mars/comm/windows/zlib/deflate.h#L83)|`ct_data*`|`tree_desc_s` 的成员，承载 `ct_data*`|2962|
|[`max_code`](../../../mars/comm/windows/zlib/deflate.h#L84)|`int`|`tree_desc_s` 的成员，承载 `int`|2962|
|[`stat_desc`](../../../mars/comm/windows/zlib/deflate.h#L85)|`static_tree_desc*`|`tree_desc_s` 的成员，承载 `static_tree_desc*`|2962|

### [`internal_state`](../../../mars/comm/windows/zlib/deflate.h#L96) · struct_specifier

公共运行时 / Windows 适配 / zlib · `internal_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`strm`](../../../mars/comm/windows/zlib/deflate.h#L97)|`z_streamp`|`internal_state` 的成员，承载 `z_streamp`|2962|
|[`status`](../../../mars/comm/windows/zlib/deflate.h#L98)|`int`|状态|2962|
|[`pending_buf`](../../../mars/comm/windows/zlib/deflate.h#L99)|`Bytef*`|`internal_state` 的成员，承载 `Bytef*`|2962|
|[`pending_buf_size`](../../../mars/comm/windows/zlib/deflate.h#L100)|`ulg`|`internal_state` 的成员，承载 `ulg`|2962|
|[`pending_out`](../../../mars/comm/windows/zlib/deflate.h#L101)|`Bytef*`|`internal_state` 的成员，承载 `Bytef*`|2962|
|[`pending`](../../../mars/comm/windows/zlib/deflate.h#L102)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`wrap`](../../../mars/comm/windows/zlib/deflate.h#L103)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`gzhead`](../../../mars/comm/windows/zlib/deflate.h#L104)|`gz_headerp`|`internal_state` 的成员，承载 `gz_headerp`|2962|
|[`gzindex`](../../../mars/comm/windows/zlib/deflate.h#L105)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`method`](../../../mars/comm/windows/zlib/deflate.h#L106)|`Byte`|`internal_state` 的成员，承载 `Byte`|2962|
|[`last_flush`](../../../mars/comm/windows/zlib/deflate.h#L107)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`w_size`](../../../mars/comm/windows/zlib/deflate.h#L111)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`w_bits`](../../../mars/comm/windows/zlib/deflate.h#L112)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`w_mask`](../../../mars/comm/windows/zlib/deflate.h#L113)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`window`](../../../mars/comm/windows/zlib/deflate.h#L115)|`Bytef*`|`internal_state` 的成员，承载 `Bytef*`|2962|
|[`window_size`](../../../mars/comm/windows/zlib/deflate.h#L125)|`ulg`|`internal_state` 的成员，承载 `ulg`|2962|
|[`prev`](../../../mars/comm/windows/zlib/deflate.h#L130)|`Posf*`|`internal_state` 的成员，承载 `Posf*`|2962|
|[`head`](../../../mars/comm/windows/zlib/deflate.h#L136)|`Posf*`|`internal_state` 的成员，承载 `Posf*`|2962|
|[`ins_h`](../../../mars/comm/windows/zlib/deflate.h#L138)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`hash_size`](../../../mars/comm/windows/zlib/deflate.h#L139)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`hash_bits`](../../../mars/comm/windows/zlib/deflate.h#L140)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`hash_mask`](../../../mars/comm/windows/zlib/deflate.h#L141)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`hash_shift`](../../../mars/comm/windows/zlib/deflate.h#L143)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`block_start`](../../../mars/comm/windows/zlib/deflate.h#L150)|`long`|`internal_state` 的成员，承载 `long`|2962|
|[`match_length`](../../../mars/comm/windows/zlib/deflate.h#L155)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`prev_match`](../../../mars/comm/windows/zlib/deflate.h#L156)|`IPos`|`internal_state` 的成员，承载 `IPos`|2962|
|[`match_available`](../../../mars/comm/windows/zlib/deflate.h#L157)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`strstart`](../../../mars/comm/windows/zlib/deflate.h#L158)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`match_start`](../../../mars/comm/windows/zlib/deflate.h#L159)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`lookahead`](../../../mars/comm/windows/zlib/deflate.h#L160)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`prev_length`](../../../mars/comm/windows/zlib/deflate.h#L162)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`max_chain_length`](../../../mars/comm/windows/zlib/deflate.h#L167)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`max_lazy_match`](../../../mars/comm/windows/zlib/deflate.h#L173)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`level`](../../../mars/comm/windows/zlib/deflate.h#L184)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`strategy`](../../../mars/comm/windows/zlib/deflate.h#L185)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`good_match`](../../../mars/comm/windows/zlib/deflate.h#L187)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`nice_match`](../../../mars/comm/windows/zlib/deflate.h#L190)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`dyn_ltree`](../../../mars/comm/windows/zlib/deflate.h#L194)|`struct ct_data_s`|`internal_state` 的成员，承载 `struct ct_data_s`|2962|
|[`dyn_dtree`](../../../mars/comm/windows/zlib/deflate.h#L195)|`struct ct_data_s`|`internal_state` 的成员，承载 `struct ct_data_s`|2962|
|[`bl_tree`](../../../mars/comm/windows/zlib/deflate.h#L196)|`struct ct_data_s`|`internal_state` 的成员，承载 `struct ct_data_s`|2962|
|[`l_desc`](../../../mars/comm/windows/zlib/deflate.h#L198)|`struct tree_desc_s`|`internal_state` 的成员，承载 `struct tree_desc_s`|2962|
|[`d_desc`](../../../mars/comm/windows/zlib/deflate.h#L199)|`struct tree_desc_s`|`internal_state` 的成员，承载 `struct tree_desc_s`|2962|
|[`bl_desc`](../../../mars/comm/windows/zlib/deflate.h#L200)|`struct tree_desc_s`|`internal_state` 的成员，承载 `struct tree_desc_s`|2962|
|[`bl_count`](../../../mars/comm/windows/zlib/deflate.h#L202)|`ush`|`internal_state` 的成员，承载 `ush`|2962|
|[`heap`](../../../mars/comm/windows/zlib/deflate.h#L205)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`heap_len`](../../../mars/comm/windows/zlib/deflate.h#L206)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`heap_max`](../../../mars/comm/windows/zlib/deflate.h#L207)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`depth`](../../../mars/comm/windows/zlib/deflate.h#L212)|`uch`|`internal_state` 的成员，承载 `uch`|2962|
|[`l_buf`](../../../mars/comm/windows/zlib/deflate.h#L216)|`uchf*`|`internal_state` 的成员，承载 `uchf*`|2962|
|[`lit_bufsize`](../../../mars/comm/windows/zlib/deflate.h#L218)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`last_lit`](../../../mars/comm/windows/zlib/deflate.h#L238)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`d_buf`](../../../mars/comm/windows/zlib/deflate.h#L240)|`ushf*`|`internal_state` 的成员，承载 `ushf*`|2962|
|[`opt_len`](../../../mars/comm/windows/zlib/deflate.h#L246)|`ulg`|`internal_state` 的成员，承载 `ulg`|2962|
|[`static_len`](../../../mars/comm/windows/zlib/deflate.h#L247)|`ulg`|`internal_state` 的成员，承载 `ulg`|2962|
|[`matches`](../../../mars/comm/windows/zlib/deflate.h#L248)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`insert`](../../../mars/comm/windows/zlib/deflate.h#L249)|`uInt`|`internal_state` 的成员，承载 `uInt`|2962|
|[`compressed_len`](../../../mars/comm/windows/zlib/deflate.h#L252)|`ulg`|`internal_state` 的成员，承载 `ulg`|2962|
|[`bits_sent`](../../../mars/comm/windows/zlib/deflate.h#L253)|`ulg`|`internal_state` 的成员，承载 `ulg`|2962|
|[`bi_buf`](../../../mars/comm/windows/zlib/deflate.h#L256)|`ush`|`internal_state` 的成员，承载 `ush`|2962|
|[`bi_valid`](../../../mars/comm/windows/zlib/deflate.h#L260)|`int`|`internal_state` 的成员，承载 `int`|2962|
|[`high_water`](../../../mars/comm/windows/zlib/deflate.h#L265)|`ulg`|`internal_state` 的成员，承载 `ulg`|2962|

## 2964 · [`mars/comm/windows/zlib/gzguts.h`](../../../mars/comm/windows/zlib/gzguts.h) †

公共运行时 / Windows 适配 / zlib。上游：`2963`、`2965`、`2966`、`2967`、`2981`。下游：`errno.h`、`io.h`、`limits.h`、`2980`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`windows.h`。

### [`gz_state`](../../../mars/comm/windows/zlib/gzguts.h#L146) · struct_specifier

公共运行时 / Windows 适配 / zlib · `gz_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`x`](../../../mars/comm/windows/zlib/gzguts.h#L148)|`struct gzFile_s`|`gz_state` 的成员，承载 `struct gzFile_s`|2964|
|[`mode`](../../../mars/comm/windows/zlib/gzguts.h#L153)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`fd`](../../../mars/comm/windows/zlib/gzguts.h#L154)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`path`](../../../mars/comm/windows/zlib/gzguts.h#L155)|`char*`|`gz_state` 的成员，承载 `char*`|2964|
|[`size`](../../../mars/comm/windows/zlib/gzguts.h#L156)|`unsigned`|大小|2964|
|[`want`](../../../mars/comm/windows/zlib/gzguts.h#L157)|`unsigned`|`gz_state` 的成员，承载 `unsigned`|2964|
|[`in`](../../../mars/comm/windows/zlib/gzguts.h#L158)|`unsigned char*`|`gz_state` 的成员，承载 `unsigned char*`|2964|
|[`out`](../../../mars/comm/windows/zlib/gzguts.h#L159)|`unsigned char*`|`gz_state` 的成员，承载 `unsigned char*`|2964|
|[`direct`](../../../mars/comm/windows/zlib/gzguts.h#L160)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`how`](../../../mars/comm/windows/zlib/gzguts.h#L162)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`start`](../../../mars/comm/windows/zlib/gzguts.h#L163)|`z_off64_t`|`gz_state` 的成员，承载 `z_off64_t`|2964|
|[`eof`](../../../mars/comm/windows/zlib/gzguts.h#L164)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`past`](../../../mars/comm/windows/zlib/gzguts.h#L165)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`level`](../../../mars/comm/windows/zlib/gzguts.h#L167)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`strategy`](../../../mars/comm/windows/zlib/gzguts.h#L168)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`skip`](../../../mars/comm/windows/zlib/gzguts.h#L170)|`z_off64_t`|`gz_state` 的成员，承载 `z_off64_t`|2964|
|[`seek`](../../../mars/comm/windows/zlib/gzguts.h#L171)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`err`](../../../mars/comm/windows/zlib/gzguts.h#L173)|`int`|`gz_state` 的成员，承载 `int`|2964|
|[`msg`](../../../mars/comm/windows/zlib/gzguts.h#L174)|`char*`|`gz_state` 的成员，承载 `char*`|2964|
|[`strm`](../../../mars/comm/windows/zlib/gzguts.h#L176)|`z_stream`|`gz_state` 的成员，承载 `z_stream`|2964|

## 2973 · [`mars/comm/windows/zlib/inflate.h`](../../../mars/comm/windows/zlib/inflate.h) †

公共运行时 / Windows 适配 / zlib。上游：`2968`、`2969`、`2972`。下游：—。

### [`inflate_state`](../../../mars/comm/windows/zlib/inflate.h#L81) · struct_specifier

公共运行时 / Windows 适配 / zlib · `inflate_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mode`](../../../mars/comm/windows/zlib/inflate.h#L82)|`inflate_mode`|`inflate_state` 的成员，承载 `inflate_mode`|2973|
|[`last`](../../../mars/comm/windows/zlib/inflate.h#L83)|`int`|`inflate_state` 的成员，承载 `int`|2973|
|[`wrap`](../../../mars/comm/windows/zlib/inflate.h#L84)|`int`|`inflate_state` 的成员，承载 `int`|2973|
|[`havedict`](../../../mars/comm/windows/zlib/inflate.h#L85)|`int`|`inflate_state` 的成员，承载 `int`|2973|
|[`flags`](../../../mars/comm/windows/zlib/inflate.h#L86)|`int`|`inflate_state` 的成员，承载 `int`|2973|
|[`dmax`](../../../mars/comm/windows/zlib/inflate.h#L87)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`check`](../../../mars/comm/windows/zlib/inflate.h#L88)|`unsigned long`|`inflate_state` 的成员，承载 `unsigned long`|2973|
|[`total`](../../../mars/comm/windows/zlib/inflate.h#L89)|`unsigned long`|`inflate_state` 的成员，承载 `unsigned long`|2973|
|[`head`](../../../mars/comm/windows/zlib/inflate.h#L90)|`gz_headerp`|`inflate_state` 的成员，承载 `gz_headerp`|2973|
|[`wbits`](../../../mars/comm/windows/zlib/inflate.h#L92)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`wsize`](../../../mars/comm/windows/zlib/inflate.h#L93)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`whave`](../../../mars/comm/windows/zlib/inflate.h#L94)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`wnext`](../../../mars/comm/windows/zlib/inflate.h#L95)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`window`](../../../mars/comm/windows/zlib/inflate.h#L96)|`unsigned char*`|`inflate_state` 的成员，承载 `unsigned char*`|2973|
|[`hold`](../../../mars/comm/windows/zlib/inflate.h#L98)|`unsigned long`|`inflate_state` 的成员，承载 `unsigned long`|2973|
|[`bits`](../../../mars/comm/windows/zlib/inflate.h#L99)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`length`](../../../mars/comm/windows/zlib/inflate.h#L101)|`unsigned`|长度|2973|
|[`offset`](../../../mars/comm/windows/zlib/inflate.h#L102)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`extra`](../../../mars/comm/windows/zlib/inflate.h#L104)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`lencode`](../../../mars/comm/windows/zlib/inflate.h#L106)|`code*`|`inflate_state` 的成员，承载 `code*`|2973|
|[`distcode`](../../../mars/comm/windows/zlib/inflate.h#L107)|`code*`|`inflate_state` 的成员，承载 `code*`|2973|
|[`lenbits`](../../../mars/comm/windows/zlib/inflate.h#L108)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`distbits`](../../../mars/comm/windows/zlib/inflate.h#L109)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`ncode`](../../../mars/comm/windows/zlib/inflate.h#L111)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`nlen`](../../../mars/comm/windows/zlib/inflate.h#L112)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`ndist`](../../../mars/comm/windows/zlib/inflate.h#L113)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`have`](../../../mars/comm/windows/zlib/inflate.h#L114)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|
|[`next`](../../../mars/comm/windows/zlib/inflate.h#L115)|`code*`|`inflate_state` 的成员，承载 `code*`|2973|
|[`lens`](../../../mars/comm/windows/zlib/inflate.h#L116)|`unsigned short`|`inflate_state` 的成员，承载 `unsigned short`|2973|
|[`work`](../../../mars/comm/windows/zlib/inflate.h#L117)|`unsigned short`|`inflate_state` 的成员，承载 `unsigned short`|2973|
|[`codes`](../../../mars/comm/windows/zlib/inflate.h#L118)|`code`|`inflate_state` 的成员，承载 `code`|2973|
|[`sane`](../../../mars/comm/windows/zlib/inflate.h#L119)|`int`|`inflate_state` 的成员，承载 `int`|2973|
|[`back`](../../../mars/comm/windows/zlib/inflate.h#L120)|`int`|`inflate_state` 的成员，承载 `int`|2973|
|[`was`](../../../mars/comm/windows/zlib/inflate.h#L121)|`unsigned`|`inflate_state` 的成员，承载 `unsigned`|2973|

## 2975 · [`mars/comm/windows/zlib/inftrees.h`](../../../mars/comm/windows/zlib/inftrees.h) †

公共运行时 / Windows 适配 / zlib。上游：`2968`、`2969`、`2972`、`2974`。下游：—。

### [`code`](../../../mars/comm/windows/zlib/inftrees.h#L24) · struct_specifier

公共运行时 / Windows 适配 / zlib · `code`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`op`](../../../mars/comm/windows/zlib/inftrees.h#L25)|`unsigned char`|`code` 的成员，承载 `unsigned char`|2975|
|[`bits`](../../../mars/comm/windows/zlib/inftrees.h#L26)|`unsigned char`|`code` 的成员，承载 `unsigned char`|2975|
|[`val`](../../../mars/comm/windows/zlib/inftrees.h#L27)|`unsigned short`|`code` 的成员，承载 `unsigned short`|2975|

## 2976 · [`mars/comm/windows/zlib/trees.c`](../../../mars/comm/windows/zlib/trees.c) †

公共运行时 / Windows 适配 / zlib。上游：—。下游：`ctype.h`、`2962`、`2977`、`stdio.h`。

### [`static_tree_desc_s`](../../../mars/comm/windows/zlib/trees.c#L116) · struct_specifier

公共运行时 / Windows 适配 / zlib · `static_tree_desc_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`static_tree`](../../../mars/comm/windows/zlib/trees.c#L117)|`ct_data*`|`static_tree_desc_s` 的成员，承载 `ct_data*`|2976|
|[`extra_bits`](../../../mars/comm/windows/zlib/trees.c#L118)|`intf*`|`static_tree_desc_s` 的成员，承载 `intf*`|2976|
|[`extra_base`](../../../mars/comm/windows/zlib/trees.c#L119)|`int`|`static_tree_desc_s` 的成员，承载 `int`|2976|
|[`elems`](../../../mars/comm/windows/zlib/trees.c#L120)|`int`|`static_tree_desc_s` 的成员，承载 `int`|2976|
|[`max_length`](../../../mars/comm/windows/zlib/trees.c#L121)|`int`|`static_tree_desc_s` 的成员，承载 `int`|2976|

## 2980 · [`mars/comm/windows/zlib/zlib.h`](../../../mars/comm/windows/zlib/zlib.h) †

公共运行时 / Windows 适配 / zlib。上游：`2958`、`2964`、`2978`、`2982`。下游：`2979`。

### [`z_stream_s`](../../../mars/comm/windows/zlib/zlib.h#L85) · struct_specifier

公共运行时 / Windows 适配 / zlib · `z_stream_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`next_in`](../../../mars/comm/windows/zlib/zlib.h#L86)|`z_const*`|`z_stream_s` 的成员，承载 `z_const*`|2980|
|[`avail_in`](../../../mars/comm/windows/zlib/zlib.h#L87)|`uInt`|`z_stream_s` 的成员，承载 `uInt`|2980|
|[`total_in`](../../../mars/comm/windows/zlib/zlib.h#L88)|`uLong`|`z_stream_s` 的成员，承载 `uLong`|2980|
|[`next_out`](../../../mars/comm/windows/zlib/zlib.h#L90)|`Bytef*`|`z_stream_s` 的成员，承载 `Bytef*`|2980|
|[`avail_out`](../../../mars/comm/windows/zlib/zlib.h#L91)|`uInt`|`z_stream_s` 的成员，承载 `uInt`|2980|
|[`total_out`](../../../mars/comm/windows/zlib/zlib.h#L92)|`uLong`|`z_stream_s` 的成员，承载 `uLong`|2980|
|[`msg`](../../../mars/comm/windows/zlib/zlib.h#L94)|`z_const*`|`z_stream_s` 的成员，承载 `z_const*`|2980|
|[`state`](../../../mars/comm/windows/zlib/zlib.h#L95)|`struct internal_state*`|`z_stream_s` 的成员，承载 `struct internal_state*`|2980|
|[`zalloc`](../../../mars/comm/windows/zlib/zlib.h#L97)|`alloc_func`|`z_stream_s` 的成员，承载 `alloc_func`|2980|
|[`zfree`](../../../mars/comm/windows/zlib/zlib.h#L98)|`free_func`|`z_stream_s` 的成员，承载 `free_func`|2980|
|[`opaque`](../../../mars/comm/windows/zlib/zlib.h#L99)|`voidpf`|`z_stream_s` 的成员，承载 `voidpf`|2980|
|[`data_type`](../../../mars/comm/windows/zlib/zlib.h#L101)|`int`|`z_stream_s` 的成员，承载 `int`|2980|
|[`adler`](../../../mars/comm/windows/zlib/zlib.h#L102)|`uLong`|`z_stream_s` 的成员，承载 `uLong`|2980|
|[`reserved`](../../../mars/comm/windows/zlib/zlib.h#L103)|`uLong`|`z_stream_s` 的成员，承载 `uLong`|2980|

### [`gz_header_s`](../../../mars/comm/windows/zlib/zlib.h#L112) · struct_specifier

公共运行时 / Windows 适配 / zlib · `gz_header_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`text`](../../../mars/comm/windows/zlib/zlib.h#L113)|`int`|消息文本|2980|
|[`time`](../../../mars/comm/windows/zlib/zlib.h#L114)|`uLong`|`gz_header_s` 的成员，承载 `uLong`|2980|
|[`xflags`](../../../mars/comm/windows/zlib/zlib.h#L115)|`int`|`gz_header_s` 的成员，承载 `int`|2980|
|[`os`](../../../mars/comm/windows/zlib/zlib.h#L116)|`int`|`gz_header_s` 的成员，承载 `int`|2980|
|[`extra`](../../../mars/comm/windows/zlib/zlib.h#L117)|`Bytef*`|`gz_header_s` 的成员，承载 `Bytef*`|2980|
|[`extra_len`](../../../mars/comm/windows/zlib/zlib.h#L118)|`uInt`|`gz_header_s` 的成员，承载 `uInt`|2980|
|[`extra_max`](../../../mars/comm/windows/zlib/zlib.h#L119)|`uInt`|`gz_header_s` 的成员，承载 `uInt`|2980|
|[`name`](../../../mars/comm/windows/zlib/zlib.h#L120)|`Bytef*`|名称|2980|
|[`name_max`](../../../mars/comm/windows/zlib/zlib.h#L121)|`uInt`|`gz_header_s` 的成员，承载 `uInt`|2980|
|[`comment`](../../../mars/comm/windows/zlib/zlib.h#L122)|`Bytef*`|`gz_header_s` 的成员，承载 `Bytef*`|2980|
|[`comm_max`](../../../mars/comm/windows/zlib/zlib.h#L123)|`uInt`|`gz_header_s` 的成员，承载 `uInt`|2980|
|[`hcrc`](../../../mars/comm/windows/zlib/zlib.h#L124)|`int`|`gz_header_s` 的成员，承载 `int`|2980|
|[`done`](../../../mars/comm/windows/zlib/zlib.h#L125)|`int`|`gz_header_s` 的成员，承载 `int`|2980|

### [`gzFile_s`](../../../mars/comm/windows/zlib/zlib.h#L1609) · struct_specifier

公共运行时 / Windows 适配 / zlib · `gzFile_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`have`](../../../mars/comm/windows/zlib/zlib.h#L1610)|`unsigned`|`gzFile_s` 的成员，承载 `unsigned`|2980|
|[`next`](../../../mars/comm/windows/zlib/zlib.h#L1611)|`unsigned char*`|`gzFile_s` 的成员，承载 `unsigned char*`|2980|
|[`pos`](../../../mars/comm/windows/zlib/zlib.h#L1612)|`z_off64_t`|`gzFile_s` 的成员，承载 `z_off64_t`|2980|

### [`internal_state`](../../../mars/comm/windows/zlib/zlib.h#L1679) · struct_specifier

公共运行时 / Windows 适配 / zlib · `internal_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/comm/windows/zlib/zlib.h#L1680)|`int`|`internal_state` 的成员，承载 `int`|2980|

## 2981 · [`mars/comm/windows/zlib/zutil.c`](../../../mars/comm/windows/zlib/zutil.c) †

公共运行时 / Windows 适配 / zlib。上游：—。下游：`2964`、`2982`。

### [`internal_state`](../../../mars/comm/windows/zlib/zutil.c#L14) · struct_specifier

公共运行时 / Windows 适配 / zlib · `internal_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/comm/windows/zlib/zutil.c#L15)|`int`|`internal_state` 的成员，承载 `int`|2981|

### [`ptr_table_s`](../../../mars/comm/windows/zlib/zutil.c#L225) · struct_specifier

公共运行时 / Windows 适配 / zlib · `ptr_table_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`org_ptr`](../../../mars/comm/windows/zlib/zutil.c#L226)|`voidpf`|`ptr_table_s` 的成员，承载 `voidpf`|2981|
|[`new_ptr`](../../../mars/comm/windows/zlib/zutil.c#L227)|`voidpf`|`ptr_table_s` 的成员，承载 `voidpf`|2981|

## 2990 · [`mars/comm/xlogger/xlogger.h`](../../../mars/comm/xlogger/xlogger.h) †

公共运行时 / 日志前端。上游：`0016`、`0018`、`0021`、`0024`、`0025`、`0035`、`2699`、`2712`、`2714`、`2716`、`2725`、`2727`、`2735`、`2738`、`2742`、`2746`、`2761`、`2764`、`2775`、`2779`、`2784`、`2794`、`2796`、`2806`、`2808`、`2810`、`2814`、`2820`、`2822`、`2824`、`2835`、`2852`、`2854`、`2856`、`2859`、`2861`、`2863`、`2868`、`2869`、`2871`、`2873`、`2875`、`2876`、`2877`、`2879`、`2885`、`2905`、`2908`、`2909`、`2912`、`2914`、`2924`、`2925`、`2927`、`2948`、`2989`、`3072`、`3374`、`3376`、`3381`、`3383`、`3385`、`3387`、`3389`、`3391`、`3393`、`3395`、`3397`、`3399`、`3400`、`3401`、`3402`、`3404`、`3406`、`3408`、`3410`、`3411`、`3419`、`3420`、`3422`、`3424`、`3425`、`3430`、`3432`、`3434`、`3436`、`3438`、`3440`、`3442`、`3446`、`3448`、`3450`、`3452`、`3454`、`3456`、`3458`、`3460`、`3462`、`3465`、`3467`、`3469`、`3471`、`3474`、`3475`、`3476`、`3478`、`3479`、`3481`、`3483`、`3485`、`3489`、`3491`、`3493`、`3563`、`3564`、`3577`、`3578`、`4137`、`4218`、`4222`、`4652`、`4799`。下游：`assert.h`、`2884`、`2986`、`2994`、`stdlib.h`、`string`、`sys/cdefs.h`、`sys/time.h`。

### [`XLOGGER_STATIC_ASSERTION_FAILURE<true>`](../../../mars/comm/xlogger/xlogger.h#L46) · struct_specifier

公共运行时 / 日志前端 · `XLOGGER_STATIC_ASSERTION_FAILURE<true>`；代表操作：—。

### [`xlogger_static_assert_test`](../../../mars/comm/xlogger/xlogger.h#L50) · struct_specifier

公共运行时 / 日志前端 · `xlogger_static_assert_test`；代表操作：—。

### [`TypeSafeFormat`](../../../mars/comm/xlogger/xlogger.h#L60) · struct_specifier

公共运行时 / 日志前端 · `TypeSafeFormat`；代表操作：`TypeSafeFormat`。

### [`XLoggerTag`](../../../mars/comm/xlogger/xlogger.h#L65) · struct_specifier

公共运行时 / 日志前端 · `XLoggerTag`；代表操作：`XLoggerTag`。

### [`XLoggerInfoNull`](../../../mars/comm/xlogger/xlogger.h#L69) · struct_specifier

公共运行时 / 日志前端 · `XLoggerInfoNull`；代表操作：`XLoggerInfoNull`。

### [`XScopeTracer`](../../../mars/comm/xlogger/xlogger.h#L278) · class_specifier

公共运行时 / 日志前端 · `XScopeTracer`；代表操作：`XScopeTracer`、`~XScopeTracer`、`Exit`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_enable`](../../../mars/comm/xlogger/xlogger.h#L299)|`bool`|`XScopeTracer` 的成员，承载 `bool`|2990|
|[`m_info`](../../../mars/comm/xlogger/xlogger.h#L300)|`XLoggerInfo`|`XScopeTracer` 的成员，承载 `XLoggerInfo`|2990|
|[`XLOGGER_INFO_INITIALIZER`](../../../mars/comm/xlogger/xlogger.h#L300)|`XLoggerInfo`|`XScopeTracer` 的成员，承载 `XLoggerInfo`|2990|
|[`m_name`](../../../mars/comm/xlogger/xlogger.h#L301)|`char`|`XScopeTracer` 的成员，承载 `char`|2990|
|[`m_tv`](../../../mars/comm/xlogger/xlogger.h#L302)|`timeval`|`XScopeTracer` 的成员，承载 `timeval`|2990|
|[`m_exitmsg`](../../../mars/comm/xlogger/xlogger.h#L304)|`std::string`|`XScopeTracer` 的成员，承载 `std::string`|2990|

## 2992 · [`mars/comm/xlogger/xlogger_category.h`](../../../mars/comm/xlogger/xlogger_category.h)

公共运行时 / 日志前端。上游：`2991`、`3576`。下游：`functional`、`2994`。

### [`XloggerCategory`](../../../mars/comm/xlogger/xlogger_category.h#L12) · class_specifier

公共运行时 / 日志前端 · `XloggerCategory`；代表操作：`DelayRelease`、`XloggerCategory`、`__Release`、`GetAppender`、`GetLevel`、`SetLevel`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`NewInstance`](../../../mars/comm/xlogger/xlogger_category.h#L14)|`XloggerCategory*`|`XloggerCategory` 的成员，承载 `XloggerCategory*`|2992|
|[`level_`](../../../mars/comm/xlogger/xlogger_category.h#L36)|`TLogLevel`|`XloggerCategory` 的成员，承载 `TLogLevel`|2992|
|[`kLevelNone`](../../../mars/comm/xlogger/xlogger_category.h#L36)|`TLogLevel`|`XloggerCategory` 的成员，承载 `TLogLevel`|2992|
|[`appender_`](../../../mars/comm/xlogger/xlogger_category.h#L37)|`uintptr_t`|`XloggerCategory` 的成员，承载 `uintptr_t`|2992|
|[`appender_func_`](../../../mars/comm/xlogger/xlogger_category.h#L38)|`std::function<void(const XLoggerInfo* _info, const char* _log)>`|`XloggerCategory` 的成员，承载 `std::function<void(const XLoggerInfo* _info, const char* _log)>`|2992|

## 2994 · [`mars/comm/xlogger/xloggerbase.h`](../../../mars/comm/xlogger/xloggerbase.h) †

公共运行时 / 日志前端。上游：`2729`、`2784`、`2957`、`2983`、`2990`、`2992`、`2993`、`3557`、`3562`、`3565`、`3566`、`3567`、`3568`、`3575`、`4207`、`4648`、`4652`。下游：`stdarg.h`、`stdint.h`、`sys/time.h`、`time.h`。

### [`XLoggerInfo_t`](../../../mars/comm/xlogger/xloggerbase.h#L41) · struct_specifier

公共运行时 / 日志前端 · `XLoggerInfo_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`level`](../../../mars/comm/xlogger/xloggerbase.h#L42)|`TLogLevel`|`XLoggerInfo_t` 的成员，承载 `TLogLevel`|2994|
|[`tag`](../../../mars/comm/xlogger/xloggerbase.h#L43)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|2994|
|[`filename`](../../../mars/comm/xlogger/xloggerbase.h#L44)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|2994|
|[`func_name`](../../../mars/comm/xlogger/xloggerbase.h#L45)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|2994|
|[`line`](../../../mars/comm/xlogger/xloggerbase.h#L46)|`int`|`XLoggerInfo_t` 的成员，承载 `int`|2994|
|[`timeval`](../../../mars/comm/xlogger/xloggerbase.h#L48)|`struct timeval`|`XLoggerInfo_t` 的成员，承载 `struct timeval`|2994|
|[`pid`](../../../mars/comm/xlogger/xloggerbase.h#L49)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|2994|
|[`tid`](../../../mars/comm/xlogger/xloggerbase.h#L50)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|2994|
|[`maintid`](../../../mars/comm/xlogger/xloggerbase.h#L51)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|2994|
|[`traceLog`](../../../mars/comm/xlogger/xloggerbase.h#L52)|`int`|`XLoggerInfo_t` 的成员，承载 `int`|2994|

## 3072 · [`mars/libraries/mars_android_sdk/jni/longlink_packer.cc`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc)

SDK 分发 / 完整 Android SDK / 托管与原生桥接。上游：—。下游：`arpa/inet.h`、`2732`、`2990`、`3074`、`3488`、`3578`。

### [`__STNetMsgXpHeader`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc#L37) · struct_specifier

SDK 分发 / 完整 Android SDK / 托管与原生桥接 · `__STNetMsgXpHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`head_length`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc#L38)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|3072|
|[`client_version`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc#L39)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|3072|
|[`cmdid`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc#L40)|`uint32_t`|命令号|3072|
|[`seq`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc#L41)|`uint32_t`|帧序号|3072|
|[`body_length`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc#L42)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|3072|

## 3074 · [`mars/libraries/mars_android_sdk/jni/longlink_packer.h`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h) †

SDK 分发 / 完整 Android SDK / 托管与原生桥接。上游：`3072`。下游：`functional`、`stdint.h`、`stdlib.h`。

### [`longlink_tracker`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L45) · class_specifier

SDK 分发 / 完整 Android SDK / 托管与原生桥接 · `longlink_tracker`；代表操作：`~longlink_tracker`。

### [`LongLinkEncoder`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L53) · class_specifier

SDK 分发 / 完整 Android SDK / 托管与原生桥接 · `LongLinkEncoder`；代表操作：`LongLinkEncoder`、`SetEncoderVersion`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`longlink_pack`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L70)|`std::function<void(uint32_t _cmdid, uint32_t _seq, const AutoBuffer& _body, const AutoBuffer& _`|`LongLinkEncoder` 的成员，承载 `std::function<void(uint32_t _cmdid, uint32_t _seq, const AutoBuffer& _body, const AutoBuffer& _`|3074|
|[`longlink_unpack`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L88)|`std::function<int(const AutoBuffer& _packed, uint32_t& _cmdid, uint32_t& _seq, size_t& _package`|`LongLinkEncoder` 的成员，承载 `std::function<int(const AutoBuffer& _packed, uint32_t& _cmdid, uint32_t& _seq, size_t& _package`|3074|
|[`longlink_noop_cmdid`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L91)|`std::function<uint32_t()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t()>`|3074|
|[`longlink_noop_isresp`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L94)|`std::function< bool(uint32_t _taskid, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _b`|`LongLinkEncoder` 的成员，承载 `std::function< bool(uint32_t _taskid, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _b`|3074|
|[`signal_keep_cmdid`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L95)|`std::function<uint32_t()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t()>`|3074|
|[`longlink_noop_req_body`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L96)|`std::function<void(AutoBuffer& _body, AutoBuffer& _extend)>`|`LongLinkEncoder` 的成员，承载 `std::function<void(AutoBuffer& _body, AutoBuffer& _extend)>`|3074|
|[`longlink_noop_resp_body`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L97)|`std::function<void(const AutoBuffer& _body, const AutoBuffer& _extend)>`|`LongLinkEncoder` 的成员，承载 `std::function<void(const AutoBuffer& _body, const AutoBuffer& _extend)>`|3074|
|[`longlink_noop_interval`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L98)|`std::function<uint32_t()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t()>`|3074|
|[`longlink_complexconnect_need_verify`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L99)|`std::function<bool()>`|`LongLinkEncoder` 的成员，承载 `std::function<bool()>`|3074|
|[`longlink_ispush`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L105)|`std::function<bool(uint32_t _cmdid, uint32_t _taskid, const AutoBuffer& _body, const AutoBuffer`|`LongLinkEncoder` 的成员，承载 `std::function<bool(uint32_t _cmdid, uint32_t _taskid, const AutoBuffer& _body, const AutoBuffer`|3074|
|[`longlink_identify_isresp`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L111)|`std::function<bool(uint32_t _sent_seq, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _`|`LongLinkEncoder` 的成员，承载 `std::function<bool(uint32_t _sent_seq, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _`|3074|
|[`packer_encoder_version`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h#L112)|`int`|`LongLinkEncoder` 的成员，承载 `int`|3074|

## 3077 · [`mars/libraries/mars_android_sdk/jni/shortlink_packer.h`](../../../mars/libraries/mars_android_sdk/jni/shortlink_packer.h) †

SDK 分发 / 完整 Android SDK / 托管与原生桥接。上游：`3075`。下游：`map`、`string`。

### [`shortlink_tracker`](../../../mars/libraries/mars_android_sdk/jni/shortlink_packer.h#L31) · class_specifier

SDK 分发 / 完整 Android SDK / 托管与原生桥接 · `shortlink_tracker`；代表操作：`~shortlink_tracker`。

## 3081 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java)

SDK 分发 / 完整 Android SDK。上游：`3082`、`4636`。下游：`android.content.BroadcastReceiver`、`android.content.Context`、`android.content.Intent`、`android.net.ConnectivityManager`、`android.net.NetworkInfo`、`android.net.wifi.WifiInfo`、`android.net.wifi.WifiManager`、`android.util.Log`。

### [`BaseEvent`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java#L16) · class_declaration

SDK 分发 / 完整 Android SDK · `BaseEvent`；代表操作：`onCreate`、`onDestroy`、`onNetworkChange`、`onForeground`、`onSingalCrash`、`onExceptionCrash`。

### [`BaseEvent.ConnectionReceiver`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java#L28) · class_declaration

SDK 分发 / 完整 Android SDK · `BaseEvent.ConnectionReceiver`；基类 / 接口：`extends BroadcastReceiver`；代表操作：`onReceive`、`checkConnInfo`、`isNetworkChange`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`lastActiveNetworkInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java#L30)|`NetworkInfo`|`BaseEvent.ConnectionReceiver` 的成员，承载 `NetworkInfo`|3081|
|[`lastWifiInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java#L31)|`WifiInfo`|`BaseEvent.ConnectionReceiver` 的成员，承载 `WifiInfo`|3081|
|[`lastConnected`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java#L32)|`boolean`|`BaseEvent.ConnectionReceiver` 的成员，承载 `boolean`|3081|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java#L34)|`String`|日志标签|3081|

## 3082 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars.java)

SDK 分发 / 完整 Android SDK。上游：`3092`、`3096`、`4633`。下游：`android.content.Context`、`android.os.Handler`、`java.util.ArrayList`、`java.util.Arrays`、`3081`、`3083`、`3090`、`3099`。

### [`Mars`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars.java#L15) · class_declaration

SDK 生命周期；代表操作：`loadDefaultMarsLibrary`、`init`、`onCreate`、`onDestroy`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hasInitialized`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars.java#L28)|`boolean`|`Mars` 的成员，承载 `boolean`|3082|

## 3083 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java)

SDK 分发 / 完整 Android SDK。上游：`3082`。下游：`android.content.Context`、`3084`、`3085`、`3093`、`3095`、`3097`。

### [`Mars2ManagerBootstrap`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java#L11) · class_declaration

注册 Mars 2 管理器；代表操作：`Mars2ManagerBootstrap`、`initialize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`initialized`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java#L12)|`boolean`|`Mars2ManagerBootstrap` 的成员，承载 `boolean`|3083|
|[`marsContext`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java#L13)|`com.tencent.mars.app.Context`|`Mars2ManagerBootstrap` 的成员，承载 `com.tencent.mars.app.Context`|3083|
|[`appManager`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java#L14)|`AppManager`|`Mars2ManagerBootstrap` 的成员，承载 `AppManager`|3083|
|[`stnManager`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java#L15)|`StnManager`|`Mars2ManagerBootstrap` 的成员，承载 `StnManager`|3083|
|[`sdtManager`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java#L16)|`SdtManager`|`Mars2ManagerBootstrap` 的成员，承载 `SdtManager`|3083|

## 3084 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java)

SDK 分发 / 完整 Android SDK / 应用工程。上游：`3083`、`3085`、`4501`、`4627`、`4633`、`4636`。下游：—。

### [`AppLogic`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L7) · class_declaration

SDK 分发 / 完整 Android SDK / 应用工程 · `AppLogic`；代表操作：`setCallBack`、`getAppFilePath`、`getAccountInfo`、`getClientVersion`、`getDeviceType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L9)|`String`|日志标签|3084|
|[`callBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L86)|`ICallBack`|`AppLogic` 的成员，承载 `ICallBack`|3084|

### [`AppLogic.AccountInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L14) · class_declaration

SDK 分发 / 完整 Android SDK / 应用工程 · `AppLogic.AccountInfo`；代表操作：`AccountInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uin`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L19)|`long`|`AppLogic.AccountInfo` 的成员，承载 `long`|3084|
|[`userName`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L24)|`String`|`AppLogic.AccountInfo` 的成员，承载 `String`|3084|

### [`AppLogic.DeviceInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L38) · class_declaration

SDK 分发 / 完整 Android SDK / 应用工程 · `AppLogic.DeviceInfo`；代表操作：`DeviceInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`devicename`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L43)|`String`|`AppLogic.DeviceInfo` 的成员，承载 `String`|3084|
|[`devicetype`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L48)|`String`|`AppLogic.DeviceInfo` 的成员，承载 `String`|3084|

### [`AppLogic.ICallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java#L59) · interface_declaration

SDK 分发 / 完整 Android SDK / 应用工程 · `AppLogic.ICallBack`；代表操作：`getAppFilePath`、`getAccountInfo`、`getClientVersion`、`getDeviceType`。

## 3085 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java)

SDK 分发 / 完整 Android SDK / 应用工程。上游：`3083`。下游：`3084`、`3086`。

### [`AppManager`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java#L3) · class_declaration

SDK 分发 / 完整 Android SDK / 应用工程 · `AppManager`；代表操作：`AppManager`、`setCallback`、`OnJniCreateAppManagerFromHandle`、`OnJniCreateAppManagerFromContext`、`OnJniDestroyAppManager`、`OnJniSetCallback`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nativeHandle`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java#L4)|`long`|`AppManager` 的成员，承载 `long`|3085|
|[`callbackHandle`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java#L5)|`long`|`AppManager` 的成员，承载 `long`|3085|

### [`AppManager.CallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java#L7) · interface_declaration

SDK 分发 / 完整 Android SDK / 应用工程 · `AppManager.CallBack`；代表操作：`getAppFilePath`、`getAccountInfo`、`getClientVersion`、`getDeviceType`。

## 3086 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/Context.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/Context.java)

SDK 分发 / 完整 Android SDK / 应用工程。上游：`3085`、`3093`、`3097`。下游：—。

### [`Context`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/Context.java#L3) · class_declaration

SDK 分发 / 完整 Android SDK / 应用工程 · `Context`；代表操作：`Context`、`addManager`、`OnJniCreateContext`、`OnJniDestroyContext`、`OnJniCreateContextFromHandle`、`OnJniInit`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nativeHandle`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/Context.java#L4)|`long`|`Context` 的成员，承载 `long`|3086|

## 3087 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java)

SDK 分发 / 完整 Android SDK / 公共运行时。上游：`3090`。下游：`android.app.AlarmManager`、`android.app.PendingIntent`、`android.content.BroadcastReceiver`、`android.content.Context`、`android.content.Intent`、`android.content.IntentFilter`、`android.os.Build`、`android.os.Process`、`android.os.SystemClock`、`java.util.Comparator`、`java.util.Iterator`、`java.util.TreeSet`、`3091`、`3099`。

### [`Alarm`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L24) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `Alarm`；基类 / 接口：`extends BroadcastReceiver`；代表操作：`onAlarm`、`resetAlarm`、`start`、`stop`、`setAlarmMgr`、`cancelAlarmMgr`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L26)|`String`|日志标签|3087|
|[`KEXTRA_ID`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L27)|`String`|`Alarm` 的成员，承载 `String`|3087|
|[`KEXTRA_PID`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L28)|`String`|`Alarm` 的成员，承载 `String`|3087|
|[`wakerlock`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L36)|`WakerLock`|`Alarm` 的成员，承载 `WakerLock`|3087|
|[`bc_alarm`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L37)|`Alarm`|`Alarm` 的成员，承载 `Alarm`|3087|
|[`alarm_waiting_set`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L48)|`TreeSet<Object[]>`|`Alarm` 的成员，承载 `TreeSet<Object[]>`|3087|

### [`Alarm.TSetData`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L30) · enum_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `Alarm.TSetData`；代表操作：—。

### [`Alarm.ComparatorAlarm`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java#L41) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `Alarm.ComparatorAlarm`；基类 / 接口：`implements Comparator<Object[]>`；代表操作：`compare`。

## 3088 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java)

SDK 分发 / 完整 Android SDK / 公共运行时。上游：`3090`。下游：`android.content.ComponentName`、`android.content.Context`、`android.content.Intent`、`android.content.pm.ActivityInfo`、`android.content.pm.PackageInfo`、`android.content.pm.PackageManager`、`android.content.pm.ResolveInfo`、`android.net.ConnectivityManager`、`android.net.NetworkInfo`、`android.net.wifi.WifiInfo`、`android.net.wifi.WifiManager`、`android.provider.Settings`、`android.telephony.PhoneStateListener`、`android.telephony.SignalStrength`、`android.telephony.TelephonyManager`、`java.util.List`、`3099`。

### [`NetStatusUtil`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L23) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `NetStatusUtil`；代表操作：`dumpNetStatus`、`isConnected`、`getNetTypeString`、`getNetWorkType`、`getNetType`、`getISPCode`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L25)|`String`|日志标签|3088|
|[`NON_NETWORK`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L26)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`WIFI`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L27)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`UNINET`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L28)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`UNIWAP`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L29)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`WAP_3G`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L30)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`NET_3G`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L31)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`CMWAP`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L32)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`CMNET`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L33)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`CTWAP`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L34)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`CTNET`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L35)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`MOBILE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L36)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`LTE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L37)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`POLICY_NONE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L42)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`POLICY_REJECT_METERED_BACKGROUND`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L46)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`TBACKGROUND_NOT_LIMITED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L48)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`TBACKGROUND_PROCESS_LIMITED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L49)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`TBACKGROUND_DATA_LIMITED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L50)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`TBACKGROUND_WIFI_LIMITED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L51)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`NO_SIM_OPERATOR`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L53)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`NETTYPE_NOT_WIFI`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L563)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`NETTYPE_WIFI`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L564)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`UNKNOW_TYPE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L566)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|
|[`nowStrength`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L592)|`int`|`NetStatusUtil` 的成员，承载 `int`|3088|

### [`NetStatusUtil.StrengthListener`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java#L594) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `NetStatusUtil.StrengthListener`；基类 / 接口：`extends PhoneStateListener`；代表操作：`onSignalStrengthsChanged`。

## 3089 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java)

SDK 分发 / 完整 Android SDK / 公共运行时。上游：`3090`。下游：`android.content.Context`、`android.net.wifi.WifiInfo`、`android.net.wifi.WifiManager`、`android.telephony.PhoneStateListener`、`android.telephony.SignalStrength`、`android.telephony.TelephonyManager`。

### [`NetworkSignalUtil`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java#L10) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `NetworkSignalUtil`；代表操作：`InitNetworkSignalUtil`、`getNetworkSignalStrength`、`getGSMSignalStrength`、`getWifiSignalStrength`、`calSignalStrength`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`strength`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java#L11)|`long`|`NetworkSignalUtil` 的成员，承载 `long`|3089|
|[`context`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java#L12)|`Context`|上下文|3089|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java#L13)|`String`|日志标签|3089|

## 3090 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java)

SDK 分发 / 完整 Android SDK / 公共运行时。上游：`3082`。下游：`android.content.Context`、`android.net.ConnectivityManager`、`android.net.NetworkInfo`、`android.net.Proxy`、`android.net.wifi.WifiManager`、`android.os.Handler`、`android.telephony.TelephonyManager`、`android.util.Log`、`3087`、`3088`、`3089`、`3091`。

### [`PlatformComm`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L16) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `PlatformComm`；代表操作：`init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L18)|`String`|日志标签|3090|
|[`IS_PROXY_ON`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L20)|`boolean`|`PlatformComm` 的成员，承载 `boolean`|3090|
|[`context`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L23)|`Context`|上下文|3090|
|[`handler`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L24)|`Handler`|`PlatformComm` 的成员，承载 `Handler`|3090|
|[`ENoNet`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L26)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`EWifi`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L27)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`EMobile`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L28)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`EOtherNet`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L29)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_NOT_WIFI`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L31)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_WIFI`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L32)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_WAP`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L33)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_2G`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L34)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_3G`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L35)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_4G`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L36)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_UNKNOWN`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L37)|`int`|`PlatformComm` 的成员，承载 `int`|3090|
|[`NETTYPE_NON`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L38)|`int`|`PlatformComm` 的成员，承载 `int`|3090|

### [`PlatformComm.WifiInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L43) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `PlatformComm.WifiInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ssid`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L44)|`String`|`PlatformComm.WifiInfo` 的成员，承载 `String`|3090|
|[`bssid`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L45)|`String`|`PlatformComm.WifiInfo` 的成员，承载 `String`|3090|

### [`PlatformComm.SIMInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L51) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `PlatformComm.SIMInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ispCode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L52)|`String`|`PlatformComm.SIMInfo` 的成员，承载 `String`|3090|
|[`ispName`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L53)|`String`|`PlatformComm.SIMInfo` 的成员，承载 `String`|3090|

### [`PlatformComm.APNInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L59) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `PlatformComm.APNInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`netType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L60)|`int`|`PlatformComm.APNInfo` 的成员，承载 `int`|3090|
|[`subNetType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L61)|`int`|`PlatformComm.APNInfo` 的成员，承载 `int`|3090|
|[`extraInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L62)|`String`|`PlatformComm.APNInfo` 的成员，承载 `String`|3090|

### [`PlatformComm.C2Java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java#L72) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `PlatformComm.C2Java`；代表操作：`getNetInfo`、`getProxyInfo`、`getStatisticsNetType`、`startAlarm`、`stopAlarm`、`getCurWifiInfo`。

## 3091 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java)

SDK 分发 / 完整 Android SDK / 公共运行时。上游：`3087`、`3090`。下游：`android.content.Context`、`android.os.Handler`、`android.os.PowerManager`。

### [`WakerLock`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java#L7) · class_declaration

SDK 分发 / 完整 Android SDK / 公共运行时 · `WakerLock`；代表操作：`run`、`WakerLock`、`finalize`、`lock`、`unLock`、`isLocking`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java#L8)|`String`|日志标签|3091|
|[`wakeLock`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java#L10)|`PowerManager.WakeLock`|`WakerLock` 的成员，承载 `PowerManager.WakeLock`|3091|
|[`mHandler`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java#L11)|`Handler`|`WakerLock` 的成员，承载 `Handler`|3091|
|[`mReleaser`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java#L12)|`Runnable`|`WakerLock` 的成员，承载 `Runnable`|3091|

## 3092 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java)

SDK 分发 / 完整 Android SDK / 网络诊断。上游：`4517`、`4633`、`4636`。下游：`java.util.ArrayList`、`3082`。

### [`SdtLogic`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L11) · class_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SdtLogic`；代表操作：`setCallBack`、`setHttpNetcheckCGI`、`getLoadLibraries`、`reportSignalDetectResults`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L13)|`String`|日志标签|3092|
|[`callBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L50)|`ICallBack`|`SdtLogic` 的成员，承载 `ICallBack`|3092|

### [`SdtLogic.NetCheckType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L15) · interface_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SdtLogic.NetCheckType`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kPingCheck`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L16)|`int`|`SdtLogic.NetCheckType` 的成员，承载 `int`|3092|
|[`kDnsCheck`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L17)|`int`|`SdtLogic.NetCheckType` 的成员，承载 `int`|3092|
|[`kNewDnsCheck`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L18)|`int`|`SdtLogic.NetCheckType` 的成员，承载 `int`|3092|
|[`kTcpCheck`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L19)|`int`|`SdtLogic.NetCheckType` 的成员，承载 `int`|3092|
|[`kHttpCheck`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L20)|`int`|`SdtLogic.NetCheckType` 的成员，承载 `int`|3092|

### [`SdtLogic.TcpCheckErrCode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L23) · interface_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SdtLogic.TcpCheckErrCode`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kTcpSucc`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L24)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kTcpNonErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L25)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kSelectErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L26)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kPipeIntr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L27)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kSndRcvErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L28)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kAssertErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L29)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kTimeoutErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L30)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kSelectExpErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L31)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kPipeExp`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L32)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kConnectErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L33)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|
|[`kTcpRespErr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L34)|`int`|`SdtLogic.TcpCheckErrCode` 的成员，承载 `int`|3092|

### [`SdtLogic.ICallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java#L44) · interface_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SdtLogic.ICallBack`；代表操作：`reportSignalDetectResults`。

## 3093 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java)

SDK 分发 / 完整 Android SDK / 网络诊断。上游：`3083`。下游：`3086`。

### [`SdtManager`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java#L5) · class_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SdtManager`；代表操作：`SdtManager`、`setCallback`、`OnJniCreateSdtManagerFromHandle`、`OnJniCreateSdtManagerFromContext`、`OnJniDestroySdtManager`、`OnJniSetCallback`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nativeHandle`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java#L6)|`long`|`SdtManager` 的成员，承载 `long`|3093|
|[`callbackHandle`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java#L7)|`long`|`SdtManager` 的成员，承载 `long`|3093|

### [`SdtManager.CallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java#L9) · interface_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SdtManager.CallBack`；代表操作：`reportSignalDetectResults`。

## 3094 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java)

SDK 分发 / 完整 Android SDK / 网络诊断。上游：`4513`、`4517`。下游：`java.util.Arrays`。

### [`SignalDetectResult`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L9) · class_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SignalDetectResult`；代表操作：`toString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`details`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L11)|`ResultDetail[]`|`SignalDetectResult` 的成员，承载 `ResultDetail[]`|3094|

### [`SignalDetectResult.ResultDetail`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L13) · class_declaration

SDK 分发 / 完整 Android SDK / 网络诊断 · `SignalDetectResult.ResultDetail`；代表操作：`toString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`detectType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L15)|`int`|`SignalDetectResult.ResultDetail` 的成员，承载 `int`|3094|
|[`errorCode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L17)|`int`|`SignalDetectResult.ResultDetail` 的成员，承载 `int`|3094|
|[`networkType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L19)|`int`|`SignalDetectResult.ResultDetail` 的成员，承载 `int`|3094|
|[`detectIP`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L21)|`String`|`SignalDetectResult.ResultDetail` 的成员，承载 `String`|3094|
|[`connTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L23)|`long`|`SignalDetectResult.ResultDetail` 的成员，承载 `long`|3094|
|[`port`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L25)|`int`|端口|3094|
|[`rtt`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L27)|`int`|`SignalDetectResult.ResultDetail` 的成员，承载 `int`|3094|
|[`rttStr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L29)|`String`|`SignalDetectResult.ResultDetail` 的成员，承载 `String`|3094|
|[`httpStatusCode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L31)|`int`|`SignalDetectResult.ResultDetail` 的成员，承载 `int`|3094|
|[`pingCheckCount`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L33)|`int`|`SignalDetectResult.ResultDetail` 的成员，承载 `int`|3094|
|[`pingLossRate`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L35)|`String`|`SignalDetectResult.ResultDetail` 的成员，承载 `String`|3094|
|[`dnsDomain`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L37)|`String`|`SignalDetectResult.ResultDetail` 的成员，承载 `String`|3094|
|[`localDns`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L39)|`String`|`SignalDetectResult.ResultDetail` 的成员，承载 `String`|3094|
|[`dnsIP1`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L41)|`String`|`SignalDetectResult.ResultDetail` 的成员，承载 `String`|3094|
|[`dnsIP2`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java#L43)|`String`|`SignalDetectResult.ResultDetail` 的成员，承载 `String`|3094|

## 3095 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/Mars2StnManagerCallBack.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/Mars2StnManagerCallBack.java)

SDK 分发 / 完整 Android SDK / 信令任务调度。上游：`3083`。下游：`java.io.ByteArrayOutputStream`、`3096`、`3097`。

### [`Mars2StnManagerCallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/Mars2StnManagerCallBack.java#L5) · class_declaration

回接旧版 STN 回调；基类 / 接口：`implements StnManager.CallBack`；代表操作：`callback`、`makesureAuthed`、`trafficData`、`onNewDns`、`onPush`、`req2Buf`。

## 3096 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java)

SDK 分发 / 完整 Android SDK / 信令任务调度。上游：`3095`、`3097`、`4493`、`4501`、`4626`、`4629`、`4633`、`4636`。下游：`java.io.ByteArrayOutputStream`、`java.util.ArrayList`、`java.util.HashMap`、`java.util.Map`、`java.util.concurrent.atomic.AtomicInteger`、`3082`。

### [`StnLogic`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L15) · class_declaration

声明任务和 JNI 入口；代表操作：`getCallBack`、`setCallBack`、`setLonglinkSvrAddr`、`setShortlinkSvrAddr`、`setDebugIP`、`startTask`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L17)|`String`|日志标签|3096|
|[`INVALID_TASK_ID`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L106)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectOK`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L109)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectFalse`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L110)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectDial`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L111)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectDns`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L112)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectSocket`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L113)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectHttp`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L114)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectNetMsgXP`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L115)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectEnDecode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L116)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectServer`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L117)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ectLocal`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L118)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`FIRSTPKGTIMEOUT`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L121)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`PKGPKGTIMEOUT`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L122)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`READWRITETIMEOUT`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L123)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`TASKTIMEOUT`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L124)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SOCKETNETWORKCHANGE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L126)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SOCKETMAKESOCKETPREPARED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L127)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SOCKETWRITENWITHNONBLOCK`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L128)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SOCKETREADONCE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L129)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SOCKETSHUTDOWN`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L130)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SOCKETRECVERR`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L131)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SOCKETSENDERR`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L132)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`HTTPSPLITHTTPHEADANDBODY`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L134)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`HTTPPARSESTATUSLINE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L135)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`NETMSGXPHANDLEBUFFERERR`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L137)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`DNSMAKESOCKETPREPARED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L139)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`NETWORK_UNKNOWN`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L143)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`NETWORK_UNAVAILABLE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L144)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`GATEWAY_FAILED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L145)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SERVER_FAILED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L146)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`CONNECTTING`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L147)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`CONNECTED`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L148)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`SERVER_DOWN`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L149)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ECHECK_NOW`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L152)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ECHECK_NEXT`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L153)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`ECHECK_NEVER`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L154)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`RESP_FAIL_HANDLE_NORMAL`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L157)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`RESP_FAIL_HANDLE_DEFAULT`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L158)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`RESP_FAIL_HANDLE_SESSION_TIMEOUT`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L159)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`RESP_FAIL_HANDLE_TASK_END`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L160)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`TASK_END_SUCCESS`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L162)|`int`|`StnLogic` 的成员，承载 `int`|3096|
|[`callBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L166)|`ICallBack`|`StnLogic` 的成员，承载 `ICallBack`|3096|

### [`StnLogic.Task`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L24) · class_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `StnLogic.Task`；代表操作：`Task`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ENORMAL`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L25)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`EFAST`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L26)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_HIGHEST`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L29)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_0`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L30)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_1`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L31)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_2`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L32)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_3`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L33)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_NORMAL`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L34)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_4`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L35)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_5`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L36)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETASK_PRIORITY_LOWEST`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L37)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`EShort`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L40)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ELong`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L41)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`EBoth`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L42)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETransportProtocolTCP`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L45)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`ETransportProtocolQUIC`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L46)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`taskID`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L78)|`int`|任务标识，定位包装器|3096|
|[`channelSelect`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L79)|`int`|允许的传输通道|3096|
|[`cmdID`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L80)|`int`|业务命令|3096|
|[`cgi`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L81)|`String`|请求路径|3096|
|[`shortLinkHostList`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L82)|`ArrayList<String>`|短链目标列表|3096|
|[`sendOnly`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L85)|`boolean`|`StnLogic.Task` 的成员，承载 `boolean`|3096|
|[`needAuthed`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L86)|`boolean`|`StnLogic.Task` 的成员，承载 `boolean`|3096|
|[`limitFlow`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L87)|`boolean`|`StnLogic.Task` 的成员，承载 `boolean`|3096|
|[`limitFrequency`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L88)|`boolean`|`StnLogic.Task` 的成员，承载 `boolean`|3096|
|[`channelStrategy`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L90)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`networkStatusSensitive`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L91)|`boolean`|`StnLogic.Task` 的成员，承载 `boolean`|3096|
|[`priority`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L92)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`retryCount`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L93)|`int`|重试次数设置|3096|
|[`serverProcessCost`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L94)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`totalTimeout`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L95)|`int`|总超时（毫秒）|3096|
|[`userContext`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L96)|`Object`|调用方上下文|3096|
|[`reportArg`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L97)|`String`|`StnLogic.Task` 的成员，承载 `String`|3096|
|[`headers`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L98)|`Map<String, String>`|`StnLogic.Task` 的成员，承载 `Map<String, String>`|3096|
|[`longPolling`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L99)|`boolean`|`StnLogic.Task` 的成员，承载 `boolean`|3096|
|[`longPollingTimeout`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L100)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`clientSequenceId`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L101)|`int`|`StnLogic.Task` 的成员，承载 `int`|3096|
|[`needRealtimeNetInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L102)|`boolean`|`StnLogic.Task` 的成员，承载 `boolean`|3096|
|[`extraInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L103)|`Map<String, String>`|`StnLogic.Task` 的成员，承载 `Map<String, String>`|3096|

### [`StnLogic.CgiProfile`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L172) · class_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `StnLogic.CgiProfile`；代表操作：`CgiProfile`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`taskStartTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L173)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`startConnectTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L174)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`connectSuccessfulTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L175)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`startHandshakeTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L176)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`handshakeSuccessfulTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L177)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`startSendPacketTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L178)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`sendPacketFinishedTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L179)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`startReadPacketTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L180)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`readPacketFinishedTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L181)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`startEncodePacketTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L182)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`encodePacketFinishedTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L183)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`startDecodePacketTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L184)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`decodePacketFinishedTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L185)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`rtt`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L186)|`long`|`StnLogic.CgiProfile` 的成员，承载 `long`|3096|
|[`channelType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L187)|`int`|`StnLogic.CgiProfile` 的成员，承载 `int`|3096|
|[`protocolType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L188)|`int`|`StnLogic.CgiProfile` 的成员，承载 `int`|3096|
|[`netType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L189)|`String`|`StnLogic.CgiProfile` 的成员，承载 `String`|3096|

### [`StnLogic.ICallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L214) · interface_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `StnLogic.ICallBack`；代表操作：`makesureAuthed`、`onNewDns`、`onPush`、`req2Buf`、`buf2Resp`、`onTaskEnd`。

### [`StnLogic.ISequenceCallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java#L314) · interface_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `StnLogic.ISequenceCallBack`；基类 / 接口：`extends ICallBack`；代表操作：`req2Buf`、`buf2Resp`。

## 3097 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java)

SDK 分发 / 完整 Android SDK / 信令任务调度。上游：`3083`、`3095`。下游：`java.io.ByteArrayOutputStream`、`3086`、`3096`。

### [`StnManager`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java#L7) · class_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `StnManager`；代表操作：`StnManager`、`setCallback`、`OnJniCreateStnManagerFromHandle`、`OnJniCreateStnManagerFromContext`、`OnJniDestroyStnManager`、`OnJniSetCallback`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nativeHandle`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java#L8)|`long`|`StnManager` 的成员，承载 `long`|3097|
|[`callbackHandle`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java#L9)|`long`|`StnManager` 的成员，承载 `long`|3097|

### [`StnManager.CallBack`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java#L11) · interface_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `StnManager.CallBack`；代表操作：`makesureAuthed`、`trafficData`、`onNewDns`、`onPush`、`req2Buf`、`buf2Resp`。

## 3098 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java)

SDK 分发 / 完整 Android SDK / 信令任务调度。上游：`4513`、`4519`。下游：`java.util.Arrays`。

### [`TaskProfile`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L10) · class_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `TaskProfile`；代表操作：`toString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`taskId`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L12)|`int`|`TaskProfile` 的成员，承载 `int`|3098|
|[`cmdId`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L13)|`int`|命令路由键|3098|
|[`cgi`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L14)|`String`|请求路径|3098|
|[`startTaskTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L15)|`long`|`TaskProfile` 的成员，承载 `long`|3098|
|[`endTaskTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L16)|`long`|`TaskProfile` 的成员，承载 `long`|3098|
|[`dyntimeStatus`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L17)|`int`|`TaskProfile` 的成员，承载 `int`|3098|
|[`errCode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L18)|`int`|`TaskProfile` 的成员，承载 `int`|3098|
|[`errType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L19)|`int`|`TaskProfile` 的成员，承载 `int`|3098|
|[`channelSelect`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L20)|`int`|允许的传输通道|3098|
|[`historyNetLinkers`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L21)|`ConnectProfile[]`|`TaskProfile` 的成员，承载 `ConnectProfile[]`|3098|

### [`TaskProfile.ConnectProfile`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L23) · class_declaration

SDK 分发 / 完整 Android SDK / 信令任务调度 · `TaskProfile.ConnectProfile`；代表操作：`toString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`startTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L24)|`long`|`TaskProfile.ConnectProfile` 的成员，承载 `long`|3098|
|[`dnsTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L25)|`long`|`TaskProfile.ConnectProfile` 的成员，承载 `long`|3098|
|[`dnsEndTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L26)|`long`|`TaskProfile.ConnectProfile` 的成员，承载 `long`|3098|
|[`connTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L27)|`long`|`TaskProfile.ConnectProfile` 的成员，承载 `long`|3098|
|[`connErrCode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L28)|`int`|`TaskProfile.ConnectProfile` 的成员，承载 `int`|3098|
|[`tryIPCount`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L29)|`int`|`TaskProfile.ConnectProfile` 的成员，承载 `int`|3098|
|[`ip`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L30)|`String`|`TaskProfile.ConnectProfile` 的成员，承载 `String`|3098|
|[`port`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L31)|`int`|端口|3098|
|[`host`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L32)|`String`|目标主机|3098|
|[`ipType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L33)|`int`|`TaskProfile.ConnectProfile` 的成员，承载 `int`|3098|
|[`disconnTime`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L34)|`long`|`TaskProfile.ConnectProfile` 的成员，承载 `long`|3098|
|[`disconnErrType`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L35)|`long`|`TaskProfile.ConnectProfile` 的成员，承载 `long`|3098|
|[`disconnErrCode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java#L36)|`long`|`TaskProfile.ConnectProfile` 的成员，承载 `long`|3098|

## 3099 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java)

SDK 分发 / 完整 Android SDK / 日志采集与写入。上游：`3082`、`3087`、`3088`、`3100`。下游：`android.content.Context`、`android.os.Handler`、`android.os.Looper`、`android.os.Process`、`android.widget.Toast`、`java.util.HashMap`、`java.util.Map`。

### [`Log`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L16) · class_declaration

SDK 分发 / 完整 Android SDK / 日志采集与写入 · `Log`；代表操作：`logV`、`logI`、`logD`、`logW`、`logE`、`logF`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L17)|`String`|日志标签|3099|
|[`LEVEL_VERBOSE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L19)|`int`|`Log` 的成员，承载 `int`|3099|
|[`LEVEL_DEBUG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L20)|`int`|`Log` 的成员，承载 `int`|3099|
|[`LEVEL_INFO`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L21)|`int`|`Log` 的成员，承载 `int`|3099|
|[`LEVEL_WARNING`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L22)|`int`|`Log` 的成员，承载 `int`|3099|
|[`LEVEL_ERROR`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L23)|`int`|`Log` 的成员，承载 `int`|3099|
|[`LEVEL_FATAL`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L24)|`int`|`Log` 的成员，承载 `int`|3099|
|[`LEVEL_NONE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L25)|`int`|`Log` 的成员，承载 `int`|3099|
|[`level`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L28)|`int`|`Log` 的成员，承载 `int`|3099|
|[`toastSupportContext`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L29)|`Context`|`Log` 的成员，承载 `Context`|3099|
|[`debugLog`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L69)|`LogImp`|`Log` 的成员，承载 `LogImp`|3099|
|[`handler`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L70)|`Handler`|`Log` 的成员，承载 `Handler`|3099|
|[`logImp`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L182)|`LogImp`|`Log` 的成员，承载 `LogImp`|3099|
|[`sLogInstanceMap`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L403)|`Map<String, LogInstance>`|`Log` 的成员，承载 `Map<String, LogInstance>`|3099|

### [`Log.LogImp`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L31) · interface_declaration

SDK 分发 / 完整 Android SDK / 日志采集与写入 · `Log.LogImp`；代表操作：`logV`、`logI`、`logD`、`logW`、`logE`、`logF`。

### [`Log.LogInstance`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L437) · class_declaration

SDK 分发 / 完整 Android SDK / 日志采集与写入 · `Log.LogInstance`；代表操作：`LogInstance`、`f`、`e`、`w`、`i`、`d`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mLogInstancePtr`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L439)|`long`|`Log.LogInstance` 的成员，承载 `long`|3099|
|[`mPrefix`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L441)|`String`|`Log.LogInstance` 的成员，承载 `String`|3099|

## 3100 · [`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java)

SDK 分发 / 完整 Android SDK / 日志采集与写入。上游：—。下游：`com.tencent.mars.xlog.Xlog.AppednerModeAsync`、`com.tencent.mars.xlog.Xlog.LEVEL_INFO`、`3099`。

### [`Xlog`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L7) · class_declaration

SDK 分发 / 完整 Android SDK / 日志采集与写入 · `Xlog`；基类 / 接口：`implements Log.LogImp`；代表操作：`open`、`decryptTag`、`logV`、`logD`、`logI`、`logW`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LEVEL_ALL`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L9)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`LEVEL_VERBOSE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L10)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`LEVEL_DEBUG`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L11)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`LEVEL_INFO`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L12)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`LEVEL_WARNING`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L13)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`LEVEL_ERROR`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L14)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`LEVEL_FATAL`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L15)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`LEVEL_NONE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L16)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL1`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L18)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL2`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L19)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL3`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L20)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL4`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L21)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL5`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L22)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL6`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L23)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL7`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L24)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL8`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L25)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`COMPRESS_LEVEL9`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L26)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`AppednerModeAsync`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L28)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`AppednerModeSync`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L29)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`ZLIB_MODE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L31)|`int`|`Xlog` 的成员，承载 `int`|3100|
|[`ZSTD_MODE`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L32)|`int`|`Xlog` 的成员，承载 `int`|3100|

### [`Xlog.XLoggerInfo`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L34) · class_declaration

SDK 分发 / 完整 Android SDK / 日志采集与写入 · `Xlog.XLoggerInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`level`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L35)|`int`|`Xlog.XLoggerInfo` 的成员，承载 `int`|3100|
|[`tag`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L36)|`String`|`Xlog.XLoggerInfo` 的成员，承载 `String`|3100|
|[`filename`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L37)|`String`|`Xlog.XLoggerInfo` 的成员，承载 `String`|3100|
|[`funcname`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L38)|`String`|`Xlog.XLoggerInfo` 的成员，承载 `String`|3100|
|[`line`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L39)|`int`|`Xlog.XLoggerInfo` 的成员，承载 `int`|3100|
|[`pid`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L40)|`long`|`Xlog.XLoggerInfo` 的成员，承载 `long`|3100|
|[`tid`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L41)|`long`|`Xlog.XLoggerInfo` 的成员，承载 `long`|3100|
|[`maintid`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L42)|`long`|`Xlog.XLoggerInfo` 的成员，承载 `long`|3100|

### [`Xlog.XLogConfig`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L45) · class_declaration

SDK 分发 / 完整 Android SDK / 日志采集与写入 · `Xlog.XLogConfig`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`level`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L46)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3100|
|[`mode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L47)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3100|
|[`logdir`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L48)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3100|
|[`nameprefix`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L49)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3100|
|[`pubkey`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L50)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3100|
|[`compressmode`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L51)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3100|
|[`compresslevel`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L52)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3100|
|[`cachedir`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L53)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3100|
|[`cachedays`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L54)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3100|

## 3106 · [`mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java)

SDK 分发 / 独立日志 SDK / 日志采集与写入。上游：`3107`。下游：`android.content.Context`、`android.os.Handler`、`android.os.Looper`、`android.os.Process`、`android.widget.Toast`、`java.util.HashMap`、`java.util.Map`。

### [`Log`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L16) · class_declaration

SDK 分发 / 独立日志 SDK / 日志采集与写入 · `Log`；代表操作：`logV`、`logI`、`logD`、`logW`、`logE`、`logF`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L17)|`String`|日志标签|3106|
|[`LEVEL_VERBOSE`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L19)|`int`|`Log` 的成员，承载 `int`|3106|
|[`LEVEL_DEBUG`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L20)|`int`|`Log` 的成员，承载 `int`|3106|
|[`LEVEL_INFO`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L21)|`int`|`Log` 的成员，承载 `int`|3106|
|[`LEVEL_WARNING`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L22)|`int`|`Log` 的成员，承载 `int`|3106|
|[`LEVEL_ERROR`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L23)|`int`|`Log` 的成员，承载 `int`|3106|
|[`LEVEL_FATAL`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L24)|`int`|`Log` 的成员，承载 `int`|3106|
|[`LEVEL_NONE`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L25)|`int`|`Log` 的成员，承载 `int`|3106|
|[`level`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L28)|`int`|`Log` 的成员，承载 `int`|3106|
|[`toastSupportContext`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L29)|`Context`|`Log` 的成员，承载 `Context`|3106|
|[`debugLog`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L69)|`LogImp`|`Log` 的成员，承载 `LogImp`|3106|
|[`handler`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L70)|`Handler`|`Log` 的成员，承载 `Handler`|3106|
|[`logImp`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L182)|`LogImp`|`Log` 的成员，承载 `LogImp`|3106|
|[`sLogInstanceMap`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L403)|`Map<String, LogInstance>`|`Log` 的成员，承载 `Map<String, LogInstance>`|3106|

### [`Log.LogImp`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L31) · interface_declaration

SDK 分发 / 独立日志 SDK / 日志采集与写入 · `Log.LogImp`；代表操作：`logV`、`logI`、`logD`、`logW`、`logE`、`logF`。

### [`Log.LogInstance`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L437) · class_declaration

SDK 分发 / 独立日志 SDK / 日志采集与写入 · `Log.LogInstance`；代表操作：`LogInstance`、`f`、`e`、`w`、`i`、`d`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mLogInstancePtr`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L439)|`long`|`Log.LogInstance` 的成员，承载 `long`|3106|
|[`mPrefix`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java#L441)|`String`|`Log.LogInstance` 的成员，承载 `String`|3106|

## 3107 · [`mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java)

SDK 分发 / 独立日志 SDK / 日志采集与写入。上游：—。下游：`3106`。

### [`Xlog`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L3) · class_declaration

SDK 分发 / 独立日志 SDK / 日志采集与写入 · `Xlog`；基类 / 接口：`implements Log.LogImp`；代表操作：`open`、`decryptTag`、`logV`、`logD`、`logI`、`logW`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LEVEL_ALL`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L5)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`LEVEL_VERBOSE`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L6)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`LEVEL_DEBUG`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L7)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`LEVEL_INFO`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L8)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`LEVEL_WARNING`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L9)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`LEVEL_ERROR`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L10)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`LEVEL_FATAL`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L11)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`LEVEL_NONE`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L12)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL1`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L14)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL2`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L15)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL3`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L16)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL4`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L17)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL5`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L18)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL6`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L19)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL7`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L20)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL8`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L21)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`COMPRESS_LEVEL9`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L22)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`AppednerModeAsync`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L24)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`AppednerModeSync`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L25)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`ZLIB_MODE`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L27)|`int`|`Xlog` 的成员，承载 `int`|3107|
|[`ZSTD_MODE`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L28)|`int`|`Xlog` 的成员，承载 `int`|3107|

### [`Xlog.XLoggerInfo`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L30) · class_declaration

SDK 分发 / 独立日志 SDK / 日志采集与写入 · `Xlog.XLoggerInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`level`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L31)|`int`|`Xlog.XLoggerInfo` 的成员，承载 `int`|3107|
|[`tag`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L32)|`String`|`Xlog.XLoggerInfo` 的成员，承载 `String`|3107|
|[`filename`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L33)|`String`|`Xlog.XLoggerInfo` 的成员，承载 `String`|3107|
|[`funcname`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L34)|`String`|`Xlog.XLoggerInfo` 的成员，承载 `String`|3107|
|[`line`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L35)|`int`|`Xlog.XLoggerInfo` 的成员，承载 `int`|3107|
|[`pid`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L36)|`long`|`Xlog.XLoggerInfo` 的成员，承载 `long`|3107|
|[`tid`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L37)|`long`|`Xlog.XLoggerInfo` 的成员，承载 `long`|3107|
|[`maintid`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L38)|`long`|`Xlog.XLoggerInfo` 的成员，承载 `long`|3107|

### [`Xlog.XLogConfig`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L41) · class_declaration

SDK 分发 / 独立日志 SDK / 日志采集与写入 · `Xlog.XLogConfig`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`level`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L42)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3107|
|[`mode`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L43)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3107|
|[`logdir`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L44)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3107|
|[`nameprefix`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L45)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3107|
|[`pubkey`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L46)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3107|
|[`compressmode`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L47)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3107|
|[`compresslevel`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L48)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3107|
|[`cachedir`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L49)|`String`|`Xlog.XLogConfig` 的成员，承载 `String`|3107|
|[`cachedays`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java#L50)|`int`|`Xlog.XLogConfig` 的成员，承载 `int`|3107|

## 3121 · [`mars/lint/cpplint.py`](../../../mars/lint/cpplint.py)

源码规范检查。上游：`3124`。下游：`codecs`、`copy`、`getopt`、`math`、`os`、`re`、`sre_compile`、`string`、`sys`、`unicodedata`。

### [`_IncludeState`](../../../mars/lint/cpplint.py#L592) · class_definition

源码规范检查 · `_IncludeState`；代表操作：`__init__`、`FindHeader`、`ResetSection`、`SetLastHeader`、`CanonicalizeAlphabeticalOrder`、`IsInAlphabeticalOrder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_INITIAL_SECTION`](../../../mars/lint/cpplint.py#L606)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_MY_H_SECTION`](../../../mars/lint/cpplint.py#L607)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_C_SECTION`](../../../mars/lint/cpplint.py#L608)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_CPP_SECTION`](../../../mars/lint/cpplint.py#L609)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_OTHER_H_SECTION`](../../../mars/lint/cpplint.py#L610)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_TYPE_NAMES`](../../../mars/lint/cpplint.py#L612)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_SECTION_NAMES`](../../../mars/lint/cpplint.py#L619)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`include_list`](../../../mars/lint/cpplint.py#L628)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L653)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_last_header`](../../../mars/lint/cpplint.py#L655)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_last_header`](../../../mars/lint/cpplint.py#L665)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L725)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_last_header`](../../../mars/lint/cpplint.py#L727)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L731)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_last_header`](../../../mars/lint/cpplint.py#L733)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L737)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L739)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L742)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L746)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_section`](../../../mars/lint/cpplint.py#L749)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|
|[`_last_header`](../../../mars/lint/cpplint.py#L752)|`动态类型`|`_IncludeState` 的成员，承载 `动态类型`|3121|

### [`_CppLintState`](../../../mars/lint/cpplint.py#L757) · class_definition

源码规范检查 · `_CppLintState`；代表操作：`__init__`、`SetOutputFormat`、`SetVerboseLevel`、`SetCountingStyle`、`SetFilters`、`AddFilters`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`verbose_level`](../../../mars/lint/cpplint.py#L761)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`error_count`](../../../mars/lint/cpplint.py#L762)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`filters`](../../../mars/lint/cpplint.py#L764)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`_filters_backup`](../../../mars/lint/cpplint.py#L766)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`counting`](../../../mars/lint/cpplint.py#L767)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`errors_by_category`](../../../mars/lint/cpplint.py#L768)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`output_format`](../../../mars/lint/cpplint.py#L773)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`skip_lines`](../../../mars/lint/cpplint.py#L774)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`output_format`](../../../mars/lint/cpplint.py#L778)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`verbose_level`](../../../mars/lint/cpplint.py#L783)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`counting`](../../../mars/lint/cpplint.py#L788)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`filters`](../../../mars/lint/cpplint.py#L805)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`_filters_backup`](../../../mars/lint/cpplint.py#L821)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`filters`](../../../mars/lint/cpplint.py#L825)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`error_count`](../../../mars/lint/cpplint.py#L829)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|
|[`errors_by_category`](../../../mars/lint/cpplint.py#L830)|`动态类型`|`_CppLintState` 的成员，承载 `动态类型`|3121|

### [`_FunctionState`](../../../mars/lint/cpplint.py#L917) · class_definition

源码规范检查 · `_FunctionState`；代表操作：`__init__`、`Begin`、`Count`、`Check`、`End`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_NORMAL_TRIGGER`](../../../mars/lint/cpplint.py#L920)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`_TEST_TRIGGER`](../../../mars/lint/cpplint.py#L921)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`in_a_function`](../../../mars/lint/cpplint.py#L924)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`lines_in_function`](../../../mars/lint/cpplint.py#L925)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`current_function`](../../../mars/lint/cpplint.py#L926)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`in_a_function`](../../../mars/lint/cpplint.py#L934)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`lines_in_function`](../../../mars/lint/cpplint.py#L935)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`current_function`](../../../mars/lint/cpplint.py#L936)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|
|[`in_a_function`](../../../mars/lint/cpplint.py#L970)|`动态类型`|`_FunctionState` 的成员，承载 `动态类型`|3121|

### [`_IncludeError`](../../../mars/lint/cpplint.py#L973) · class_definition

源码规范检查 · `_IncludeError`；代表操作：—。

### [`FileInfo`](../../../mars/lint/cpplint.py#L978) · class_definition

源码规范检查 · `FileInfo`；代表操作：`__init__`、`FullName`、`RepositoryName`、`Split`、`BaseName`、`Extension`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_filename`](../../../mars/lint/cpplint.py#L986)|`动态类型`|`FileInfo` 的成员，承载 `动态类型`|3121|

### [`CleansedLines`](../../../mars/lint/cpplint.py#L1295) · class_definition

源码规范检查 · `CleansedLines`；代表操作：`__init__`、`NumLines`、`_CollapseStrings`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`elided`](../../../mars/lint/cpplint.py#L1307)|`动态类型`|`CleansedLines` 的成员，承载 `动态类型`|3121|
|[`lines`](../../../mars/lint/cpplint.py#L1308)|`动态类型`|`CleansedLines` 的成员，承载 `动态类型`|3121|
|[`raw_lines`](../../../mars/lint/cpplint.py#L1309)|`动态类型`|`CleansedLines` 的成员，承载 `动态类型`|3121|
|[`num_lines`](../../../mars/lint/cpplint.py#L1310)|`动态类型`|`CleansedLines` 的成员，承载 `动态类型`|3121|
|[`lines_without_raw_strings`](../../../mars/lint/cpplint.py#L1311)|`动态类型`|`CleansedLines` 的成员，承载 `动态类型`|3121|

### [`_BlockInfo`](../../../mars/lint/cpplint.py#L2002) · class_definition

源码规范检查 · `_BlockInfo`；代表操作：`__init__`、`CheckBegin`、`CheckEnd`、`IsBlockInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seen_open_brace`](../../../mars/lint/cpplint.py#L2006)|`动态类型`|`_BlockInfo` 的成员，承载 `动态类型`|3121|
|[`open_parentheses`](../../../mars/lint/cpplint.py#L2007)|`动态类型`|`_BlockInfo` 的成员，承载 `动态类型`|3121|
|[`inline_asm`](../../../mars/lint/cpplint.py#L2008)|`动态类型`|`_BlockInfo` 的成员，承载 `动态类型`|3121|
|[`check_namespace_indentation`](../../../mars/lint/cpplint.py#L2009)|`动态类型`|`_BlockInfo` 的成员，承载 `动态类型`|3121|

### [`_ExternCInfo`](../../../mars/lint/cpplint.py#L2051) · class_definition

源码规范检查 · `_ExternCInfo`；代表操作：`__init__`。

### [`_ClassInfo`](../../../mars/lint/cpplint.py#L2058) · class_definition

源码规范检查 · `_ClassInfo`；代表操作：`__init__`、`CheckBegin`、`CheckEnd`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/lint/cpplint.py#L2063)|`动态类型`|名称|3121|
|[`starting_linenum`](../../../mars/lint/cpplint.py#L2064)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`is_derived`](../../../mars/lint/cpplint.py#L2065)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`check_namespace_indentation`](../../../mars/lint/cpplint.py#L2066)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`access`](../../../mars/lint/cpplint.py#L2068)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`is_struct`](../../../mars/lint/cpplint.py#L2069)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`access`](../../../mars/lint/cpplint.py#L2071)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`is_struct`](../../../mars/lint/cpplint.py#L2072)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`class_indent`](../../../mars/lint/cpplint.py#L2076)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`last_line`](../../../mars/lint/cpplint.py#L2083)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`last_line`](../../../mars/lint/cpplint.py#L2089)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|
|[`is_derived`](../../../mars/lint/cpplint.py#L2095)|`动态类型`|`_ClassInfo` 的成员，承载 `动态类型`|3121|

### [`_NamespaceInfo`](../../../mars/lint/cpplint.py#L2128) · class_definition

源码规范检查 · `_NamespaceInfo`；代表操作：`__init__`、`CheckEnd`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/lint/cpplint.py#L2133)|`动态类型`|名称|3121|
|[`starting_linenum`](../../../mars/lint/cpplint.py#L2134)|`动态类型`|`_NamespaceInfo` 的成员，承载 `动态类型`|3121|
|[`check_namespace_indentation`](../../../mars/lint/cpplint.py#L2135)|`动态类型`|`_NamespaceInfo` 的成员，承载 `动态类型`|3121|

### [`_PreprocessorInfo`](../../../mars/lint/cpplint.py#L2190) · class_definition

源码规范检查 · `_PreprocessorInfo`；代表操作：`__init__`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`stack_before_if`](../../../mars/lint/cpplint.py#L2195)|`动态类型`|`_PreprocessorInfo` 的成员，承载 `动态类型`|3121|
|[`stack_before_else`](../../../mars/lint/cpplint.py#L2198)|`动态类型`|`_PreprocessorInfo` 的成员，承载 `动态类型`|3121|
|[`seen_else`](../../../mars/lint/cpplint.py#L2201)|`动态类型`|`_PreprocessorInfo` 的成员，承载 `动态类型`|3121|

### [`NestingState`](../../../mars/lint/cpplint.py#L2204) · class_definition

源码规范检查 · `NestingState`；代表操作：`__init__`、`SeenOpenBrace`、`InNamespaceBody`、`InExternC`、`InClassDeclaration`、`InAsmBlock`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`stack`](../../../mars/lint/cpplint.py#L2214)|`动态类型`|`NestingState` 的成员，承载 `动态类型`|3121|
|[`previous_stack_top`](../../../mars/lint/cpplint.py#L2225)|`动态类型`|`NestingState` 的成员，承载 `动态类型`|3121|
|[`pp_stack`](../../../mars/lint/cpplint.py#L2228)|`动态类型`|`NestingState` 的成员，承载 `动态类型`|3121|
|[`stack`](../../../mars/lint/cpplint.py#L2359)|`动态类型`|`NestingState` 的成员，承载 `动态类型`|3121|
|[`stack`](../../../mars/lint/cpplint.py#L2372)|`动态类型`|`NestingState` 的成员，承载 `动态类型`|3121|
|[`previous_stack_top`](../../../mars/lint/cpplint.py#L2397)|`动态类型`|`NestingState` 的成员，承载 `动态类型`|3121|
|[`previous_stack_top`](../../../mars/lint/cpplint.py#L2399)|`动态类型`|`NestingState` 的成员，承载 `动态类型`|3121|

## 3123 · [`mars/lint/cpplint_error_fix.py`](../../../mars/lint/cpplint_error_fix.py)

源码规范检查。上游：—。下游：`codecs`、`os`、`platform`、`re`、`sre_compile`、`stat`、`sys`。

### [`__ErrorInfo`](../../../mars/lint/cpplint_error_fix.py#L100) · class_definition

源码规范检查 · `__ErrorInfo`；代表操作：`__init__`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`filename`](../../../mars/lint/cpplint_error_fix.py#L104)|`动态类型`|`__ErrorInfo` 的成员，承载 `动态类型`|3123|
|[`filename`](../../../mars/lint/cpplint_error_fix.py#L109)|`动态类型`|`__ErrorInfo` 的成员，承载 `动态类型`|3123|
|[`linenum`](../../../mars/lint/cpplint_error_fix.py#L110)|`动态类型`|`__ErrorInfo` 的成员，承载 `动态类型`|3123|
|[`message`](../../../mars/lint/cpplint_error_fix.py#L111)|`动态类型`|`__ErrorInfo` 的成员，承载 `动态类型`|3123|
|[`category`](../../../mars/lint/cpplint_error_fix.py#L112)|`动态类型`|`__ErrorInfo` 的成员，承载 `动态类型`|3123|
|[`confidence`](../../../mars/lint/cpplint_error_fix.py#L113)|`动态类型`|`__ErrorInfo` 的成员，承载 `动态类型`|3123|

## 3124 · [`mars/lint/cpplint_project_scan.py`](../../../mars/lint/cpplint_project_scan.py)

源码规范检查。上游：—。下游：`codecs`、`3121`、`3122`、`os`、`platform`、`stat`、`sys`、`xml`、`xml.dom`。

### [`cpplint_ex`](../../../mars/lint/cpplint_project_scan.py#L17) · class_definition

源码规范检查 · `cpplint_ex`；代表操作：`__init__`、`__walk`、`check`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`report_file`](../../../mars/lint/cpplint_project_scan.py#L19)|`动态类型`|`cpplint_ex` 的成员，承载 `动态类型`|3124|
|[`allfiles`](../../../mars/lint/cpplint_project_scan.py#L20)|`动态类型`|`cpplint_ex` 的成员，承载 `动态类型`|3124|
|[`allfiles`](../../../mars/lint/cpplint_project_scan.py#L45)|`动态类型`|`cpplint_ex` 的成员，承载 `动态类型`|3124|

## 3127 · [`mars/mars_utils.py`](../../../mars/mars_utils.py)

跨平台构建与 SDK 组装。上游：`2701`、`2702`、`2703`、`2704`、`2705`。下游：`glob`、`hashlib`、`os`、`shutil`、`subprocess`、`time`、`typing`。

### [`bcolors`](../../../mars/mars_utils.py#L99) · class_definition

跨平台构建与 SDK 组装 · `bcolors`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`HEADER`](../../../mars/mars_utils.py#L100)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|
|[`OKBLUE`](../../../mars/mars_utils.py#L101)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|
|[`OKGREEN`](../../../mars/mars_utils.py#L102)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|
|[`WARNING`](../../../mars/mars_utils.py#L103)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|
|[`FAIL`](../../../mars/mars_utils.py#L104)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|
|[`ENDC`](../../../mars/mars_utils.py#L105)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|
|[`BOLD`](../../../mars/mars_utils.py#L106)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|
|[`UNDERLINE`](../../../mars/mars_utils.py#L107)|`动态类型`|`bcolors` 的成员，承载 `动态类型`|3127|

## 3377 · [`mars/sdt/jni/sdt_manager_callback_wrapper.h`](../../../mars/sdt/jni/sdt_manager_callback_wrapper.h)

网络诊断 / 托管与原生桥接。上游：`3376`、`3378`。下游：`jni.h`、`3380`。

### [`SdtManagerJniCallback`](../../../mars/sdt/jni/sdt_manager_callback_wrapper.h#L14) · class_specifier

网络诊断 / 托管与原生桥接 · `SdtManagerJniCallback`；基类 / 接口：`: public Callback`；代表操作：`SdtManagerJniCallback`、`~SdtManagerJniCallback`、`ReportNetCheckResult`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`callback_inst_`](../../../mars/sdt/jni/sdt_manager_callback_wrapper.h#L20)|`jobject`|`SdtManagerJniCallback` 的成员，承载 `jobject`|3377|
|[`callbacks_class_`](../../../mars/sdt/jni/sdt_manager_callback_wrapper.h#L21)|`jclass`|`SdtManagerJniCallback` 的成员，承载 `jclass`|3377|

## 3378 · [`mars/sdt/jni/sdt_manager_wrapper.cc`](../../../mars/sdt/jni/sdt_manager_wrapper.cc) †

网络诊断 / 托管与原生桥接。上游：—。下游：`0031`、`2791`、`2793`、`3377`、`3380`、`3384`。

### [`JniSdtManager`](../../../mars/sdt/jni/sdt_manager_wrapper.cc#L16) · class_specifier

网络诊断 / 托管与原生桥接 · `JniSdtManager`；代表操作：`JniCreateSdtManagerFromHandle`、`JniCreateSdtManagerFromContext`、`JniOnDestroySdtManager`、`JniSetCallback`、`JniGetLoadLibraries`、`JniSetHttpNetCheckCGI`。

## 3379 · [`mars/sdt/netchecker_profile.h`](../../../mars/sdt/netchecker_profile.h)

网络诊断。上游：`3374`、`3376`、`3409`。下游：`map`、`3373`、`3380`、`stdint.h`、`string`、`vector`。

### [`CheckResultProfile`](../../../mars/sdt/netchecker_profile.h#L35) · struct_specifier

网络诊断 · `CheckResultProfile`；代表操作：`CheckResultProfile`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`netcheck_type`](../../../mars/sdt/netchecker_profile.h#L63)|`int`|`CheckResultProfile` 的成员，承载 `int`|3379|
|[`error_code`](../../../mars/sdt/netchecker_profile.h#L65)|`int`|`CheckResultProfile` 的成员，承载 `int`|3379|
|[`network_type`](../../../mars/sdt/netchecker_profile.h#L66)|`int`|`CheckResultProfile` 的成员，承载 `int`|3379|
|[`ip`](../../../mars/sdt/netchecker_profile.h#L68)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|
|[`port`](../../../mars/sdt/netchecker_profile.h#L69)|`unsigned int`|端口|3379|
|[`conntime`](../../../mars/sdt/netchecker_profile.h#L70)|`uint64_t`|`CheckResultProfile` 的成员，承载 `uint64_t`|3379|
|[`rtt`](../../../mars/sdt/netchecker_profile.h#L71)|`uint64_t`|`CheckResultProfile` 的成员，承载 `uint64_t`|3379|
|[`rtt_str`](../../../mars/sdt/netchecker_profile.h#L72)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|
|[`url`](../../../mars/sdt/netchecker_profile.h#L74)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|
|[`status_code`](../../../mars/sdt/netchecker_profile.h#L75)|`int`|`CheckResultProfile` 的成员，承载 `int`|3379|
|[`checkcount`](../../../mars/sdt/netchecker_profile.h#L77)|`unsigned int`|`CheckResultProfile` 的成员，承载 `unsigned int`|3379|
|[`loss_rate`](../../../mars/sdt/netchecker_profile.h#L78)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|
|[`domain_name`](../../../mars/sdt/netchecker_profile.h#L80)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|
|[`local_dns`](../../../mars/sdt/netchecker_profile.h#L81)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|
|[`ip1`](../../../mars/sdt/netchecker_profile.h#L82)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|
|[`ip2`](../../../mars/sdt/netchecker_profile.h#L83)|`std::string`|`CheckResultProfile` 的成员，承载 `std::string`|3379|

### [`CheckRequestProfile`](../../../mars/sdt/netchecker_profile.h#L86) · struct_specifier

网络诊断 · `CheckRequestProfile`；代表操作：`CheckRequestProfile`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`longlink_items`](../../../mars/sdt/netchecker_profile.h#L102)|`CheckIPPorts`|`CheckRequestProfile` 的成员，承载 `CheckIPPorts`|3379|
|[`shortlink_items`](../../../mars/sdt/netchecker_profile.h#L103)|`CheckIPPorts`|`CheckRequestProfile` 的成员，承载 `CheckIPPorts`|3379|
|[`mode`](../../../mars/sdt/netchecker_profile.h#L105)|`int`|`CheckRequestProfile` 的成员，承载 `int`|3379|
|[`check_status`](../../../mars/sdt/netchecker_profile.h#L106)|`CheckStatus`|`CheckRequestProfile` 的成员，承载 `CheckStatus`|3379|
|[`total_timeout`](../../../mars/sdt/netchecker_profile.h#L108)|`uint32_t`|`CheckRequestProfile` 的成员，承载 `uint32_t`|3379|
|[`checkresult_profiles`](../../../mars/sdt/netchecker_profile.h#L110)|`std::vector<CheckResultProfile>`|`CheckRequestProfile` 的成员，承载 `std::vector<CheckResultProfile>`|3379|

## 3380 · [`mars/sdt/sdt.h`](../../../mars/sdt/sdt.h) †

网络诊断。上游：`3374`、`3377`、`3378`、`3379`、`3382`、`3384`、`3386`、`3388`、`3390`、`3392`、`3394`、`3407`、`3409`、`3452`。下游：`map`、`memory`、`stdint.h`、`stdlib.h`、`string`、`vector`。

### [`CheckIPPort`](../../../mars/sdt/sdt.h#L36) · struct_specifier

网络诊断 · `CheckIPPort`；代表操作：`CheckIPPort`、`operator<`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ip`](../../../mars/sdt/sdt.h#L59)|`std::string`|`CheckIPPort` 的成员，承载 `std::string`|3380|
|[`port`](../../../mars/sdt/sdt.h#L60)|`uint16_t`|端口|3380|

### [`Callback`](../../../mars/sdt/sdt.h#L109) · class_specifier

网络诊断 · `Callback`；代表操作：`~Callback`、`ReportNetCheckResult`。

### [`SdtNativeCallback`](../../../mars/sdt/sdt.h#L119) · class_specifier

网络诊断 · `SdtNativeCallback`；代表操作：`SdtNativeCallback`、`~SdtNativeCallback`、`ReportNetCheckResult`。

## 3384 · [`mars/sdt/sdt_manager.h`](../../../mars/sdt/sdt_manager.h)

网络诊断。上游：`3378`、`3381`、`3383`、`3408`、`3452`。下游：`map`、`2696`、`2698`、`3380`、`mutex`、`string`、`vector`。

### [`SdtManager`](../../../mars/sdt/sdt_manager.h#L22) · class_specifier

网络诊断 · `SdtManager`；基类 / 接口：`: public mars::boot::BaseManager`；代表操作：`SdtManager`、`~SdtManager`、`GetName`、`Init`、`UnInit`、`OnCreate`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/sdt/sdt_manager.h#L31)|`mars::boot::Context*`|`SdtManager` 的成员，承载 `mars::boot::Context*`|3384|
|[`callback_`](../../../mars/sdt/sdt_manager.h#L52)|`Callback*`|`SdtManager` 的成员，承载 `Callback*`|3384|
|[`sdt_core_`](../../../mars/sdt/sdt_manager.h#L53)|`SdtCore*`|`SdtManager` 的成员，承载 `SdtCore*`|3384|

## 3386 · [`mars/sdt/src/activecheck/basechecker.h`](../../../mars/sdt/src/activecheck/basechecker.h)

网络诊断 / 诊断检查器。上游：`3385`、`3388`、`3390`、`3392`、`3394`。下游：`2844`、`2893`、`2898`、`3380`、`netchecker_profile.h`、`string`、`vector`。

### [`BaseChecker`](../../../mars/sdt/src/activecheck/basechecker.h#L36) · class_specifier

网络诊断 / 诊断检查器 · `BaseChecker`；代表操作：`BaseChecker`、`~BaseChecker`、`StartDoCheck`、`CancelDoCheck`、`__DoCheck`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`is_canceled_`](../../../mars/sdt/src/activecheck/basechecker.h#L49)|`bool`|`BaseChecker` 的成员，承载 `bool`|3386|

## 3388 · [`mars/sdt/src/activecheck/dnschecker.h`](../../../mars/sdt/src/activecheck/dnschecker.h)

网络诊断 / 诊断检查器。上游：`3387`、`3408`。下游：`3380`、`3386`。

### [`DnsChecker`](../../../mars/sdt/src/activecheck/dnschecker.h#L30) · class_specifier

网络诊断 / 诊断检查器 · `DnsChecker`；基类 / 接口：`: public BaseChecker`；代表操作：`DnsChecker`、`~DnsChecker`、`StartDoCheck`、`__DoCheck`。

## 3390 · [`mars/sdt/src/activecheck/httpchecker.h`](../../../mars/sdt/src/activecheck/httpchecker.h)

网络诊断 / 诊断检查器。上游：`3383`、`3389`、`3408`。下游：`3380`、`3386`、`string`。

### [`HttpChecker`](../../../mars/sdt/src/activecheck/httpchecker.h#L31) · class_specifier

网络诊断 / 诊断检查器 · `HttpChecker`；基类 / 接口：`: public BaseChecker`；代表操作：`HttpChecker`、`~HttpChecker`、`StartDoCheck`、`SetHttpNetcheckCGI`、`__DoCheck`。

## 3392 · [`mars/sdt/src/activecheck/pingchecker.h`](../../../mars/sdt/src/activecheck/pingchecker.h)

网络诊断 / 诊断检查器。上游：`3391`、`3408`。下游：`3380`、`3386`。

### [`PingChecker`](../../../mars/sdt/src/activecheck/pingchecker.h#L30) · class_specifier

网络诊断 / 诊断检查器 · `PingChecker`；基类 / 接口：`: public BaseChecker`；代表操作：`PingChecker`、`~PingChecker`、`StartDoCheck`、`__DoCheck`。

## 3394 · [`mars/sdt/src/activecheck/tcpchecker.h`](../../../mars/sdt/src/activecheck/tcpchecker.h)

网络诊断 / 诊断检查器。上游：`3393`、`3408`。下游：`2732`、`3380`、`3386`。

### [`TcpChecker`](../../../mars/sdt/src/activecheck/tcpchecker.h#L31) · class_specifier

网络诊断 / 诊断检查器 · `TcpChecker`；基类 / 接口：`: public BaseChecker`；代表操作：`TcpChecker`、`~TcpChecker`、`StartDoCheck`、`__DoCheck`、`__NoopReq`、`__NoopResp`。

## 3396 · [`mars/sdt/src/checkimpl/base_netinfo_query.h`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h)

网络诊断 / 网络探测执行。上游：`3395`。下游：`2860`、`string`。

### [`BaseNetInfo`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L16) · class_specifier

网络诊断 / 网络探测执行 · `BaseNetInfo`；代表操作：`BaseNetInfo`、`~BaseNetInfo`、`ToString`、`nettype`、`ip_stack`、`detail_nettype_info`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nettype_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L56)|`int`|`BaseNetInfo` 的成员，承载 `int`|3396|
|[`detail_nettype_info_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L57)|`std::string`|`BaseNetInfo` 的成员，承载 `std::string`|3396|
|[`ip_stack_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L59)|`TLocalIPStack`|`BaseNetInfo` 的成员，承载 `TLocalIPStack`|3396|
|[`ipstack_detect_info_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L60)|`std::string`|`BaseNetInfo` 的成员，承载 `std::string`|3396|
|[`net_gateway_info_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L62)|`std::string`|`BaseNetInfo` 的成员，承载 `std::string`|3396|
|[`net_dnssvr_info_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L63)|`std::string`|`BaseNetInfo` 的成员，承载 `std::string`|3396|
|[`net_interface_info_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L64)|`std::string`|`BaseNetInfo` 的成员，承载 `std::string`|3396|
|[`route_info_`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h#L65)|`std::string`|`BaseNetInfo` 的成员，承载 `std::string`|3396|

## 3397 · [`mars/sdt/src/checkimpl/dnsquery.cc`](../../../mars/sdt/src/checkimpl/dnsquery.cc)

网络诊断 / 网络探测执行。上游：—。下游：`Iphlpapi.h`、`TargetConditionals.h`、`algorithm`、`ctype.h`、`fstream`、`2864`、`2990`、`3398`、`3412`、`resolv.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`sys/system_properties.h`、`sys/types.h`、`unistd.h`、`vector`、`windows.h`。

### [`DNS_HEADER`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L49) · struct_specifier

网络诊断 / 网络探测执行 · `DNS_HEADER`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`id`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L50)|`unsigned short`|标识|3397|
|[`rd`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L52)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`tc`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L53)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`aa`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L54)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`opcode`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L55)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`qr`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L56)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`rcode`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L58)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`cd`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L59)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`ad`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L60)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`z`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L61)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`ra`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L62)|`unsigned char`|`DNS_HEADER` 的成员，承载 `unsigned char`|3397|
|[`q_count`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L64)|`unsigned short`|`DNS_HEADER` 的成员，承载 `unsigned short`|3397|
|[`ans_count`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L65)|`unsigned short`|`DNS_HEADER` 的成员，承载 `unsigned short`|3397|
|[`auth_count`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L66)|`unsigned short`|`DNS_HEADER` 的成员，承载 `unsigned short`|3397|
|[`add_count`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L67)|`unsigned short`|`DNS_HEADER` 的成员，承载 `unsigned short`|3397|

### [`QUESTION`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L71) · struct_specifier

网络诊断 / 网络探测执行 · `QUESTION`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`qtype`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L72)|`unsigned short`|`QUESTION` 的成员，承载 `unsigned short`|3397|
|[`qclass`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L73)|`unsigned short`|`QUESTION` 的成员，承载 `unsigned short`|3397|

### [`R_DATA`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L77) · struct_specifier

网络诊断 / 网络探测执行 · `R_DATA`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L78)|`unsigned short`|类型|3397|
|[`_class`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L79)|`unsigned short`|`R_DATA` 的成员，承载 `unsigned short`|3397|
|[`ttl`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L80)|`unsigned int`|`R_DATA` 的成员，承载 `unsigned int`|3397|
|[`data_len`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L81)|`unsigned short`|`R_DATA` 的成员，承载 `unsigned short`|3397|

### [`RES_RECORD`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L86) · struct_specifier

网络诊断 / 网络探测执行 · `RES_RECORD`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L87)|`unsigned char*`|名称|3397|
|[`resource`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L88)|`struct R_DATA*`|`RES_RECORD` 的成员，承载 `struct R_DATA*`|3397|
|[`rdata`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L89)|`unsigned char*`|`RES_RECORD` 的成员，承载 `unsigned char*`|3397|

### [`QUERY`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L93) · struct_specifier

网络诊断 / 网络探测执行 · `QUERY`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L94)|`unsigned char*`|名称|3397|
|[`ques`](../../../mars/sdt/src/checkimpl/dnsquery.cc#L95)|`struct QUESTION*`|`QUERY` 的成员，承载 `struct QUESTION*`|3397|

## 3398 · [`mars/sdt/src/checkimpl/dnsquery.h`](../../../mars/sdt/src/checkimpl/dnsquery.h) †

网络诊断 / 网络探测执行。上游：`3387`、`3397`、`3402`、`3440`。下游：`2882`。

### [`socket_ipinfo_t`](../../../mars/sdt/src/checkimpl/dnsquery.h#L33) · struct_specifier

网络诊断 / 网络探测执行 · `socket_ipinfo_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size`](../../../mars/sdt/src/checkimpl/dnsquery.h#L34)|`int`|大小|3398|
|[`ip`](../../../mars/sdt/src/checkimpl/dnsquery.h#L37)|`struct in_addr`|`socket_ipinfo_t` 的成员，承载 `struct in_addr`|3398|

## 3400 · [`mars/sdt/src/checkimpl/http_detector.h`](../../../mars/sdt/src/checkimpl/http_detector.h)

网络诊断 / 网络探测执行。上游：`3399`。下游：`map`、`0501`、`2780`、`2865`、`2893`、`2898`、`2990`、`string`、`vector`。

### [`HTTPDetectReq`](../../../mars/sdt/src/checkimpl/http_detector.h#L21) · class_specifier

网络诊断 / 网络探测执行 · `HTTPDetectReq`；代表操作：`HTTPDetectReq`、`~HTTPDetectReq`、`ToString`、`SetTimeOut`、`SetPost`、`SetPriorIPs`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`detect_url_`](../../../mars/sdt/src/checkimpl/http_detector.h#L58)|`std::string`|`HTTPDetectReq` 的成员，承载 `std::string`|3400|
|[`prior_ip_`](../../../mars/sdt/src/checkimpl/http_detector.h#L60)|`std::vector<std::string>`|`HTTPDetectReq` 的成员，承载 `std::vector<std::string>`|3400|
|[`extra_header_`](../../../mars/sdt/src/checkimpl/http_detector.h#L62)|`std::map<std::string, std::string>`|`HTTPDetectReq` 的成员，承载 `std::map<std::string, std::string>`|3400|
|[`total_timeout_`](../../../mars/sdt/src/checkimpl/http_detector.h#L63)|`unsigned long long`|`HTTPDetectReq` 的成员，承载 `unsigned long long`|3400|
|[`http_method_`](../../../mars/sdt/src/checkimpl/http_detector.h#L64)|`std::string`|`HTTPDetectReq` 的成员，承载 `std::string`|3400|
|[`post_data_`](../../../mars/sdt/src/checkimpl/http_detector.h#L65)|`std::string`|`HTTPDetectReq` 的成员，承载 `std::string`|3400|

### [`HTTPDectectResult`](../../../mars/sdt/src/checkimpl/http_detector.h#L68) · class_specifier

网络诊断 / 网络探测执行 · `HTTPDectectResult`；代表操作：`HTTPDectectResult`、`~HTTPDectectResult`、`ToString`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`detect_url_`](../../../mars/sdt/src/checkimpl/http_detector.h#L147)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`connect_ip_port_`](../../../mars/sdt/src/checkimpl/http_detector.h#L148)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`is_timeout_`](../../../mars/sdt/src/checkimpl/http_detector.h#L149)|`bool`|`HTTPDectectResult` 的成员，承载 `bool`|3400|
|[`logic_error_msg_`](../../../mars/sdt/src/checkimpl/http_detector.h#L151)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`dns_start_time_`](../../../mars/sdt/src/checkimpl/http_detector.h#L153)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`dns_errno_`](../../../mars/sdt/src/checkimpl/http_detector.h#L154)|`int`|`HTTPDectectResult` 的成员，承载 `int`|3400|
|[`dns_errmsg_`](../../../mars/sdt/src/checkimpl/http_detector.h#L155)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`dns_cost_`](../../../mars/sdt/src/checkimpl/http_detector.h#L156)|`unsigned long long`|`HTTPDectectResult` 的成员，承载 `unsigned long long`|3400|
|[`dns_resolved_ip_`](../../../mars/sdt/src/checkimpl/http_detector.h#L157)|`std::vector<std::string>`|`HTTPDectectResult` 的成员，承载 `std::vector<std::string>`|3400|
|[`tcp_start_connect_time_`](../../../mars/sdt/src/checkimpl/http_detector.h#L159)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`tcp_connect_cost_`](../../../mars/sdt/src/checkimpl/http_detector.h#L160)|`unsigned long long`|`HTTPDectectResult` 的成员，承载 `unsigned long long`|3400|
|[`first_packet_cost_`](../../../mars/sdt/src/checkimpl/http_detector.h#L161)|`unsigned long long`|`HTTPDectectResult` 的成员，承载 `unsigned long long`|3400|
|[`tcp_connect_errno_`](../../../mars/sdt/src/checkimpl/http_detector.h#L162)|`int`|`HTTPDectectResult` 的成员，承载 `int`|3400|
|[`tcp_connect_errmsg_`](../../../mars/sdt/src/checkimpl/http_detector.h#L163)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`tcp_rw_errno_`](../../../mars/sdt/src/checkimpl/http_detector.h#L164)|`int`|`HTTPDectectResult` 的成员，承载 `int`|3400|
|[`tcp_rw_errmsg_`](../../../mars/sdt/src/checkimpl/http_detector.h#L165)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`http_send_req_time_`](../../../mars/sdt/src/checkimpl/http_detector.h#L168)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`http_recv_resp_time_`](../../../mars/sdt/src/checkimpl/http_detector.h#L169)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`http_status_code_`](../../../mars/sdt/src/checkimpl/http_detector.h#L170)|`int`|`HTTPDectectResult` 的成员，承载 `int`|3400|
|[`http_req_packet_size_`](../../../mars/sdt/src/checkimpl/http_detector.h#L171)|`size_t`|`HTTPDectectResult` 的成员，承载 `size_t`|3400|
|[`http_resp_packet_size_`](../../../mars/sdt/src/checkimpl/http_detector.h#L172)|`size_t`|`HTTPDectectResult` 的成员，承载 `size_t`|3400|
|[`http_send_req_cost_`](../../../mars/sdt/src/checkimpl/http_detector.h#L173)|`unsigned long long`|`HTTPDectectResult` 的成员，承载 `unsigned long long`|3400|
|[`http_recv_resp_cost_`](../../../mars/sdt/src/checkimpl/http_detector.h#L174)|`unsigned long long`|`HTTPDectectResult` 的成员，承载 `unsigned long long`|3400|
|[`http_errmsg_`](../../../mars/sdt/src/checkimpl/http_detector.h#L175)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|
|[`http_resp_header_`](../../../mars/sdt/src/checkimpl/http_detector.h#L176)|`std::string`|`HTTPDectectResult` 的成员，承载 `std::string`|3400|

### [`HTTPDetector`](../../../mars/sdt/src/checkimpl/http_detector.h#L179) · class_specifier

网络诊断 / 网络探测执行 · `HTTPDetector`；代表操作：`HTTPDetector`、`~HTTPDetector`、`StartSync`、`CancelAndWait`、`__Run`、`__Detect`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kDefaultDNSTimeout`](../../../mars/sdt/src/checkimpl/http_detector.h#L182)|`unsigned long long`|`HTTPDetector` 的成员，承载 `unsigned long long`|3400|
|[`req_`](../../../mars/sdt/src/checkimpl/http_detector.h#L201)|`HTTPDetectReq`|`HTTPDetector` 的成员，承载 `HTTPDetectReq`|3400|
|[`result_`](../../../mars/sdt/src/checkimpl/http_detector.h#L202)|`HTTPDectectResult`|`HTTPDetector` 的成员，承载 `HTTPDectectResult`|3400|
|[`mutex_`](../../../mars/sdt/src/checkimpl/http_detector.h#L204)|`mars::comm::Mutex`|`HTTPDetector` 的成员，承载 `mars::comm::Mutex`|3400|
|[`worker_thread_`](../../../mars/sdt/src/checkimpl/http_detector.h#L205)|`mars::comm::Thread`|`HTTPDetector` 的成员，承载 `mars::comm::Thread`|3400|
|[`breaker_`](../../../mars/sdt/src/checkimpl/http_detector.h#L206)|`mars::comm::SocketBreaker`|`HTTPDetector` 的成员，承载 `mars::comm::SocketBreaker`|3400|
|[`callback_`](../../../mars/sdt/src/checkimpl/http_detector.h#L208)|`DetectEndCallBack`|`HTTPDetector` 的成员，承载 `DetectEndCallBack`|3400|
|[`dns_`](../../../mars/sdt/src/checkimpl/http_detector.h#L210)|`mars::comm::DNS`|`HTTPDetector` 的成员，承载 `mars::comm::DNS`|3400|
|[`dns_breaker_`](../../../mars/sdt/src/checkimpl/http_detector.h#L211)|`mars::comm::DNSBreaker`|`HTTPDetector` 的成员，承载 `mars::comm::DNSBreaker`|3400|

## 3401 · [`mars/sdt/src/checkimpl/http_url_parser.h`](../../../mars/sdt/src/checkimpl/http_url_parser.h)

网络诊断 / 网络探测执行。上游：`3399`、`3402`。下游：`algorithm`、`locale`、`2886`、`2990`、`string`。

### [`HttpUrlParser`](../../../mars/sdt/src/checkimpl/http_url_parser.h#L32) · class_specifier

网络诊断 / 网络探测执行 · `HttpUrlParser`；代表操作：`HttpUrlParser`、`Host()`、`Port`、`Path()`、`Parse`、`ci_find_substr`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`port_`](../../../mars/sdt/src/checkimpl/http_url_parser.h#L157)|`uint16_t`|`HttpUrlParser` 的成员，承载 `uint16_t`|3401|
|[`url_`](../../../mars/sdt/src/checkimpl/http_url_parser.h#L158)|`std::string`|`HttpUrlParser` 的成员，承载 `std::string`|3401|
|[`host_`](../../../mars/sdt/src/checkimpl/http_url_parser.h#L159)|`std::string`|`HttpUrlParser` 的成员，承载 `std::string`|3401|
|[`path_`](../../../mars/sdt/src/checkimpl/http_url_parser.h#L160)|`std::string`|`HttpUrlParser` 的成员，承载 `std::string`|3401|

### [`HttpUrlParser.my_equal`](../../../mars/sdt/src/checkimpl/http_url_parser.h#L130) · struct_specifier

网络诊断 / 网络探测执行 · `HttpUrlParser.my_equal`；代表操作：`my_equal`、`operator()`。

## 3405 · [`mars/sdt/src/checkimpl/pingquery.h`](../../../mars/sdt/src/checkimpl/pingquery.h) †

网络诊断 / 网络探测执行。上游：`3391`、`3404`。下游：`0133`、`2712`、`2867`、`2882`、`string`、`vector`。

### [`PingStatus`](../../../mars/sdt/src/checkimpl/pingquery.h#L44) · struct_specifier

网络诊断 / 网络探测执行 · `PingStatus`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`res`](../../../mars/sdt/src/checkimpl/pingquery.h#L45)|`std::string`|`PingStatus` 的成员，承载 `std::string`|3405|
|[`loss_rate`](../../../mars/sdt/src/checkimpl/pingquery.h#L46)|`double`|`PingStatus` 的成员，承载 `double`|3405|
|[`minrtt`](../../../mars/sdt/src/checkimpl/pingquery.h#L47)|`double`|`PingStatus` 的成员，承载 `double`|3405|
|[`avgrtt`](../../../mars/sdt/src/checkimpl/pingquery.h#L48)|`double`|`PingStatus` 的成员，承载 `double`|3405|
|[`maxrtt`](../../../mars/sdt/src/checkimpl/pingquery.h#L49)|`double`|`PingStatus` 的成员，承载 `double`|3405|
|[`ip`](../../../mars/sdt/src/checkimpl/pingquery.h#L50)|`char`|`PingStatus` 的成员，承载 `char`|3405|

### [`PingQuery`](../../../mars/sdt/src/checkimpl/pingquery.h#L53) · class_specifier

网络诊断 / 网络探测执行 · `PingQuery`；代表操作：`PingQuery`、`~PingQuery`、`GetPingStatus`、`RunPingQuery`、`proc_v4`、`__prepareSendAddr`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pingresult_`](../../../mars/sdt/src/checkimpl/pingquery.h#L116)|`std::string`|`PingQuery` 的成员，承载 `std::string`|3405|
|[`nsent_`](../../../mars/sdt/src/checkimpl/pingquery.h#L119)|`int`|`PingQuery` 的成员，承载 `int`|3405|
|[`sockfd_`](../../../mars/sdt/src/checkimpl/pingquery.h#L120)|`int`|`PingQuery` 的成员，承载 `int`|3405|
|[`vecrtts_`](../../../mars/sdt/src/checkimpl/pingquery.h#L121)|`std::vector<double>`|`PingQuery` 的成员，承载 `std::vector<double>`|3405|
|[`sendtimes_`](../../../mars/sdt/src/checkimpl/pingquery.h#L122)|`int`|`PingQuery` 的成员，承载 `int`|3405|
|[`sendcount_`](../../../mars/sdt/src/checkimpl/pingquery.h#L123)|`int`|`PingQuery` 的成员，承载 `int`|3405|
|[`readcount_`](../../../mars/sdt/src/checkimpl/pingquery.h#L124)|`int`|`PingQuery` 的成员，承载 `int`|3405|
|[`interval_`](../../../mars/sdt/src/checkimpl/pingquery.h#L125)|`int`|`PingQuery` 的成员，承载 `int`|3405|
|[`timeout_`](../../../mars/sdt/src/checkimpl/pingquery.h#L126)|`int`|`PingQuery` 的成员，承载 `int`|3405|
|[`sendaddr_`](../../../mars/sdt/src/checkimpl/pingquery.h#L127)|`struct sockaddr`|`PingQuery` 的成员，承载 `struct sockaddr`|3405|
|[`recvaddr_`](../../../mars/sdt/src/checkimpl/pingquery.h#L128)|`struct sockaddr`|`PingQuery` 的成员，承载 `struct sockaddr`|3405|
|[`readwrite_breaker_`](../../../mars/sdt/src/checkimpl/pingquery.h#L129)|`mars::comm::SocketBreaker`|`PingQuery` 的成员，承载 `mars::comm::SocketBreaker`|3405|
|[`alarm_`](../../../mars/sdt/src/checkimpl/pingquery.h#L130)|`mars::comm::Alarm`|`PingQuery` 的成员，承载 `mars::comm::Alarm`|3405|
|[`traffic_monitor_`](../../../mars/sdt/src/checkimpl/pingquery.h#L132)|`NetCheckTrafficMonitor*`|`PingQuery` 的成员，承载 `NetCheckTrafficMonitor*`|3405|

## 3407 · [`mars/sdt/src/checkimpl/tcpquery.h`](../../../mars/sdt/src/checkimpl/tcpquery.h)

网络诊断 / 网络探测执行。上游：`3393`、`3402`、`3406`。下游：`2732`、`2867`、`2882`、`2893`、`3380`。

### [`TcpQuery`](../../../mars/sdt/src/checkimpl/tcpquery.h#L34) · class_specifier

网络诊断 / 网络探测执行 · `TcpQuery`；代表操作：`TcpQuery`、`~TcpQuery`、`tcp_send`、`tcp_receive`、`send_break`、`getStatus`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ip_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L56)|`char*`|`TcpQuery` 的成员，承载 `char*`|3407|
|[`port_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L57)|`uint16_t`|`TcpQuery` 的成员，承载 `uint16_t`|3407|
|[`sock_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L58)|`SOCKET`|`TcpQuery` 的成员，承载 `SOCKET`|3407|
|[`pipe_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L59)|`comm::SocketBreaker`|`TcpQuery` 的成员，承载 `comm::SocketBreaker`|3407|
|[`select_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L60)|`comm::SocketSelect`|`TcpQuery` 的成员，承载 `comm::SocketSelect`|3407|
|[`status_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L61)|`TcpStatus`|`TcpQuery` 的成员，承载 `TcpStatus`|3407|
|[`errcode_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L62)|`int`|`TcpQuery` 的成员，承载 `int`|3407|
|[`conn_timeout_`](../../../mars/sdt/src/checkimpl/tcpquery.h#L63)|`unsigned int`|`TcpQuery` 的成员，承载 `unsigned int`|3407|

## 3409 · [`mars/sdt/src/sdt_core.h`](../../../mars/sdt/src/sdt_core.h)

网络诊断。上游：`3381`、`3383`、`3408`。下游：`list`、`map`、`2698`、`2851`、`2893`、`2898`、`3373`、`3379`、`3380`、`vector`。

### [`SdtCore`](../../../mars/sdt/src/sdt_core.h#L40) · class_specifier

网络诊断 · `SdtCore`；代表操作：`StartCheck`、`CancelCheck`、`CancelAndWait`、`SdtCore`、`~SdtCore`、`__InitCheckReq`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/sdt/src/sdt_core.h#L69)|`mars::boot::Context*`|`SdtCore` 的成员，承载 `mars::boot::Context*`|3409|
|[`thread_`](../../../mars/sdt/src/sdt_core.h#L71)|`comm::Thread`|`SdtCore` 的成员，承载 `comm::Thread`|3409|
|[`check_list_`](../../../mars/sdt/src/sdt_core.h#L73)|`std::list<BaseChecker*>`|`SdtCore` 的成员，承载 `std::list<BaseChecker*>`|3409|
|[`check_request_`](../../../mars/sdt/src/sdt_core.h#L75)|`CheckRequestProfile`|`SdtCore` 的成员，承载 `CheckRequestProfile`|3409|
|[`cancel_`](../../../mars/sdt/src/sdt_core.h#L76)|`bool`|`SdtCore` 的成员，承载 `bool`|3409|
|[`checking_`](../../../mars/sdt/src/sdt_core.h#L77)|`bool`|`SdtCore` 的成员，承载 `bool`|3409|
|[`checking_mutex_`](../../../mars/sdt/src/sdt_core.h#L78)|`comm::Mutex`|`SdtCore` 的成员，承载 `comm::Mutex`|3409|
|[`netcheck_cgi_`](../../../mars/sdt/src/sdt_core.h#L79)|`std::string`|`SdtCore` 的成员，承载 `std::string`|3409|

## 3410 · [`mars/sdt/src/tools/netchecker_socketutils.hpp`](../../../mars/sdt/src/tools/netchecker_socketutils.hpp)

网络诊断 / tools。上游：`3393`、`3406`。下游：`WS2tcpip.h`、`arpa/inet.h`、`constants.h`、`2732`、`2867`、`2882`、`2902`、`2990`、`3417`、`sdt.h`、`sys/socket.h`。

### [`NetCheckerSocketUtils`](../../../mars/sdt/src/tools/netchecker_socketutils.hpp#L31) · class_specifier

网络诊断 / tools · `NetCheckerSocketUtils`；代表操作：`makeNonBlockSocket`、`writenWithNonBlock`、`readnWithNonBlock`。

## 3412 · [`mars/sdt/src/tools/netchecker_trafficmonitor.h`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h)

网络诊断 / tools。上游：`3397`、`3404`、`3406`、`3411`。下游：`limits.h`、`2892`、`2893`。

### [`NetCheckTrafficMonitor`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L28) · class_specifier

网络诊断 / tools · `NetCheckTrafficMonitor`；代表操作：`NetCheckTrafficMonitor`、`~NetCheckTrafficMonitor`、`sendLimitCheck`、`recvLimitCheck`、`reset`、`__data`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`wifi_recv_data_size_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L47)|`unsigned long`|`NetCheckTrafficMonitor` 的成员，承载 `unsigned long`|3412|
|[`wifi_send_data_size_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L48)|`unsigned long`|`NetCheckTrafficMonitor` 的成员，承载 `unsigned long`|3412|
|[`mobile_recv_data_size_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L49)|`unsigned long`|`NetCheckTrafficMonitor` 的成员，承载 `unsigned long`|3412|
|[`mobile_send_data_size_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L50)|`unsigned long`|`NetCheckTrafficMonitor` 的成员，承载 `unsigned long`|3412|
|[`wifi_data_threshold_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L51)|`unsigned long`|`NetCheckTrafficMonitor` 的成员，承载 `unsigned long`|3412|
|[`mobile_data_threshold_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L52)|`unsigned long`|`NetCheckTrafficMonitor` 的成员，承载 `unsigned long`|3412|
|[`is_ignore_recv_data_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L53)|`bool`|`NetCheckTrafficMonitor` 的成员，承载 `bool`|3412|
|[`mutex_`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h#L54)|`mars::comm::Mutex`|`NetCheckTrafficMonitor` 的成员，承载 `mars::comm::Mutex`|3412|

## 3418 · [`mars/stn/dns_profile.h`](../../../mars/stn/dns_profile.h)

信令任务调度。上游：`3456`。下游：`2902`、`3488`、`string`。

### [`DnsProfile`](../../../mars/stn/dns_profile.h#L33) · struct_specifier

信令任务调度 · `DnsProfile`；代表操作：`DnsProfile`、`Reset`、`OnFailed`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start_time`](../../../mars/stn/dns_profile.h#L55)|`uint64_t`|`DnsProfile` 的成员，承载 `uint64_t`|3418|
|[`end_time`](../../../mars/stn/dns_profile.h#L56)|`uint64_t`|`DnsProfile` 的成员，承载 `uint64_t`|3418|
|[`host`](../../../mars/stn/dns_profile.h#L58)|`std::string`|目标主机|3418|
|[`err_type`](../../../mars/stn/dns_profile.h#L60)|`int`|`DnsProfile` 的成员，承载 `int`|3418|
|[`err_code`](../../../mars/stn/dns_profile.h#L61)|`int`|业务结果码|3418|
|[`dnstype`](../../../mars/stn/dns_profile.h#L63)|`int`|`DnsProfile` 的成员，承载 `int`|3418|

## 3421 · [`mars/stn/jni/stn_logic_C2Java.h`](../../../mars/stn/jni/stn_logic_C2Java.h)

信令任务调度 / 托管与原生桥接。上游：`3419`、`3489`。下游：`2732`、`3495`、`memory`、`vector`。

### [`StnNativeCallback`](../../../mars/stn/jni/stn_logic_C2Java.h#L79) · class_specifier

信令任务调度 / 托管与原生桥接 · `StnNativeCallback`；代表操作：`StnNativeCallback`、`~StnNativeCallback`、`OnTaskEnd`、`OnPush`、`OnNewDns`、`Req2Buf`。

## 3423 · [`mars/stn/jni/stn_manager_callback_wrapper.h`](../../../mars/stn/jni/stn_manager_callback_wrapper.h)

信令任务调度 / 托管与原生桥接。上游：`3422`、`3424`。下游：`jni.h`、`3488`。

### [`StnManagerJniCallback`](../../../mars/stn/jni/stn_manager_callback_wrapper.h#L14) · class_specifier

信令任务调度 / 托管与原生桥接 · `StnManagerJniCallback`；基类 / 接口：`: public Callback`；代表操作：`StnManagerJniCallback`、`~StnManagerJniCallback`、`MakesureAuthed`、`TrafficData`、`OnNewDns`、`OnPush`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`callback_inst_`](../../../mars/stn/jni/stn_manager_callback_wrapper.h#L20)|`jobject`|`StnManagerJniCallback` 的成员，承载 `jobject`|3423|
|[`callbacks_class_`](../../../mars/stn/jni/stn_manager_callback_wrapper.h#L21)|`jclass`|`StnManagerJniCallback` 的成员，承载 `jclass`|3423|

## 3424 · [`mars/stn/jni/stn_manager_wrapper.cc`](../../../mars/stn/jni/stn_manager_wrapper.cc) †

信令任务调度 / 托管与原生桥接。上游：—。下游：`2698`、`2791`、`2793`、`2797`、`2801`、`2990`、`3423`、`3488`、`3494`。

### [`JniStnManager`](../../../mars/stn/jni/stn_manager_wrapper.cc#L19) · class_specifier

信令任务调度 / 托管与原生桥接 · `JniStnManager`；代表操作：`JniCreateStnManagerFromHandle`、`JniCreateStnManagerFromContext`、`JniOnDestroyStnManager`、`JniSetCallback`、`JniSetLonglinkSvrAddr`、`JniSetShortlinkSvrAddr`。

## 3425 · [`mars/stn/proto/longlink_packer.cc`](../../../mars/stn/proto/longlink_packer.cc)

信令任务调度 / 协议定义与编解码。上游：—。下游：`arpa/inet.h`、`2732`、`2990`、`3426`、`3488`、`3578`。

### [`__STNetMsgXpHeader`](../../../mars/stn/proto/longlink_packer.cc#L37) · struct_specifier

信令任务调度 / 协议定义与编解码 · `__STNetMsgXpHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`head_length`](../../../mars/stn/proto/longlink_packer.cc#L38)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|3425|
|[`client_version`](../../../mars/stn/proto/longlink_packer.cc#L39)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|3425|
|[`cmdid`](../../../mars/stn/proto/longlink_packer.cc#L40)|`uint32_t`|命令号|3425|
|[`seq`](../../../mars/stn/proto/longlink_packer.cc#L41)|`uint32_t`|帧序号|3425|
|[`body_length`](../../../mars/stn/proto/longlink_packer.cc#L42)|`uint32_t`|`__STNetMsgXpHeader` 的成员，承载 `uint32_t`|3425|

## 3426 · [`mars/stn/proto/longlink_packer.h`](../../../mars/stn/proto/longlink_packer.h) †

信令任务调度 / 协议定义与编解码。上游：`3393`、`3425`、`3439`、`3442`、`3443`、`3446`、`3448`、`3451`、`3454`、`3467`。下游：`functional`、`stdint.h`、`stdlib.h`。

### [`longlink_tracker`](../../../mars/stn/proto/longlink_packer.h#L45) · class_specifier

信令任务调度 / 协议定义与编解码 · `longlink_tracker`；代表操作：`~longlink_tracker`。

### [`LongLinkEncoder`](../../../mars/stn/proto/longlink_packer.h#L53) · class_specifier

信令任务调度 / 协议定义与编解码 · `LongLinkEncoder`；代表操作：`LongLinkEncoder`、`SetEncoderVersion`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`longlink_pack`](../../../mars/stn/proto/longlink_packer.h#L70)|`std::function<void(uint32_t _cmdid, uint32_t _seq, const AutoBuffer& _body, const AutoBuffer& _`|`LongLinkEncoder` 的成员，承载 `std::function<void(uint32_t _cmdid, uint32_t _seq, const AutoBuffer& _body, const AutoBuffer& _`|3426|
|[`longlink_unpack`](../../../mars/stn/proto/longlink_packer.h#L88)|`std::function<int(const AutoBuffer& _packed, uint32_t& _cmdid, uint32_t& _seq, size_t& _package`|`LongLinkEncoder` 的成员，承载 `std::function<int(const AutoBuffer& _packed, uint32_t& _cmdid, uint32_t& _seq, size_t& _package`|3426|
|[`longlink_noop_cmdid`](../../../mars/stn/proto/longlink_packer.h#L91)|`std::function<uint32_t()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t()>`|3426|
|[`longlink_noop_isresp`](../../../mars/stn/proto/longlink_packer.h#L94)|`std::function< bool(uint32_t _taskid, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _b`|`LongLinkEncoder` 的成员，承载 `std::function< bool(uint32_t _taskid, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _b`|3426|
|[`signal_keep_cmdid`](../../../mars/stn/proto/longlink_packer.h#L95)|`std::function<uint32_t()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t()>`|3426|
|[`longlink_noop_req_body`](../../../mars/stn/proto/longlink_packer.h#L96)|`std::function<void(AutoBuffer& _body, AutoBuffer& _extend)>`|`LongLinkEncoder` 的成员，承载 `std::function<void(AutoBuffer& _body, AutoBuffer& _extend)>`|3426|
|[`longlink_noop_resp_body`](../../../mars/stn/proto/longlink_packer.h#L97)|`std::function<void(const AutoBuffer& _body, const AutoBuffer& _extend)>`|`LongLinkEncoder` 的成员，承载 `std::function<void(const AutoBuffer& _body, const AutoBuffer& _extend)>`|3426|
|[`longlink_noop_interval`](../../../mars/stn/proto/longlink_packer.h#L98)|`std::function<uint32_t()>`|`LongLinkEncoder` 的成员，承载 `std::function<uint32_t()>`|3426|
|[`longlink_complexconnect_need_verify`](../../../mars/stn/proto/longlink_packer.h#L99)|`std::function<bool()>`|`LongLinkEncoder` 的成员，承载 `std::function<bool()>`|3426|
|[`longlink_ispush`](../../../mars/stn/proto/longlink_packer.h#L105)|`std::function<bool(uint32_t _cmdid, uint32_t _taskid, const AutoBuffer& _body, const AutoBuffer`|`LongLinkEncoder` 的成员，承载 `std::function<bool(uint32_t _cmdid, uint32_t _taskid, const AutoBuffer& _body, const AutoBuffer`|3426|
|[`longlink_identify_isresp`](../../../mars/stn/proto/longlink_packer.h#L111)|`std::function<bool(uint32_t _sent_seq, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _`|`LongLinkEncoder` 的成员，承载 `std::function<bool(uint32_t _sent_seq, uint32_t _cmdid, uint32_t _recv_seq, const AutoBuffer& _`|3426|
|[`packer_encoder_version`](../../../mars/stn/proto/longlink_packer.h#L113)|`int`|`LongLinkEncoder` 的成员，承载 `int`|3426|

## 3428 · [`mars/stn/proto/shortlink_packer.h`](../../../mars/stn/proto/shortlink_packer.h) †

信令任务调度 / 协议定义与编解码。上游：`3427`、`3460`、`3462`。下游：`map`、`string`。

### [`shortlink_tracker`](../../../mars/stn/proto/shortlink_packer.h#L31) · class_specifier

信令任务调度 / 协议定义与编解码 · `shortlink_tracker`；代表操作：`~shortlink_tracker`。

## 3431 · [`mars/stn/src/anti_avalanche.h`](../../../mars/stn/src/anti_avalanche.h)

信令任务调度。上游：`3430`、`3454`。下游：`2698`。

### [`AntiAvalanche`](../../../mars/stn/src/anti_avalanche.h#L35) · class_specifier

信令任务调度 · `AntiAvalanche`；代表操作：`AntiAvalanche`、`~AntiAvalanche`、`Check`、`OnSignalActive`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/src/anti_avalanche.h#L48)|`boot::Context*`|`AntiAvalanche` 的成员，承载 `boot::Context*`|3431|
|[`frequency_limit_`](../../../mars/stn/src/anti_avalanche.h#L49)|`FrequencyLimit*`|`AntiAvalanche` 的成员，承载 `FrequencyLimit*`|3431|
|[`flow_limit_`](../../../mars/stn/src/anti_avalanche.h#L50)|`FlowLimit*`|`AntiAvalanche` 的成员，承载 `FlowLimit*`|3431|

## 3433 · [`mars/stn/src/dynamic_timeout.h`](../../../mars/stn/src/dynamic_timeout.h)

信令任务调度。上游：`3432`、`3448`、`3454`、`3462`、`3465`、`3478`。下游：`bitset`、`string`。

### [`DynamicTimeout`](../../../mars/stn/src/dynamic_timeout.h#L32) · class_specifier

信令任务调度 · `DynamicTimeout`；代表操作：`DynamicTimeout`、`~DynamicTimeout`、`ResetStatus`、`CgiTaskStatistic`、`GetStatus`、`__StatusSwitch`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dyntime_status_`](../../../mars/stn/src/dynamic_timeout.h#L47)|`int`|`DynamicTimeout` 的成员，承载 `int`|3433|
|[`dyntime_continuous_good_count_`](../../../mars/stn/src/dynamic_timeout.h#L48)|`unsigned int`|`DynamicTimeout` 的成员，承载 `unsigned int`|3433|
|[`dyntime_latest_bigpkg_goodtime_`](../../../mars/stn/src/dynamic_timeout.h#L49)|`unsigned long`|`DynamicTimeout` 的成员，承载 `unsigned long`|3433|
|[`dyntime_failed_normal_count_`](../../../mars/stn/src/dynamic_timeout.h#L50)|`std::bitset<10>`|`DynamicTimeout` 的成员，承载 `std::bitset<10>`|3433|
|[`dyntime_fncount_latstmodify_time_`](../../../mars/stn/src/dynamic_timeout.h#L51)|`unsigned long`|`DynamicTimeout` 的成员，承载 `unsigned long`|3433|
|[`dyntime_fncount_pos_`](../../../mars/stn/src/dynamic_timeout.h#L52)|`size_t`|`DynamicTimeout` 的成员，承载 `size_t`|3433|

## 3435 · [`mars/stn/src/flow_limit.h`](../../../mars/stn/src/flow_limit.h)

信令任务调度。上游：`3430`、`3434`。下游：`stdint.h`。

### [`FlowLimit`](../../../mars/stn/src/flow_limit.h#L30) · class_specifier

信令任务调度 · `FlowLimit`；代表操作：`FlowLimit`、`~FlowLimit`、`Check`、`Active`、`__FlashCurVol`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`funnel_speed_`](../../../mars/stn/src/flow_limit.h#L42)|`uint64_t`|`FlowLimit` 的成员，承载 `uint64_t`|3435|
|[`cur_funnel_vol_`](../../../mars/stn/src/flow_limit.h#L43)|`uint64_t`|`FlowLimit` 的成员，承载 `uint64_t`|3435|
|[`time_lastflow_computer_`](../../../mars/stn/src/flow_limit.h#L44)|`uint64_t`|`FlowLimit` 的成员，承载 `uint64_t`|3435|

## 3437 · [`mars/stn/src/frequency_limit.h`](../../../mars/stn/src/frequency_limit.h)

信令任务调度。上游：`3430`、`3436`。下游：`vector`。

### [`STAvalancheRecord`](../../../mars/stn/src/frequency_limit.h#L31) · struct_specifier

信令任务调度 · `STAvalancheRecord`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hash_`](../../../mars/stn/src/frequency_limit.h#L32)|`unsigned long`|`STAvalancheRecord` 的成员，承载 `unsigned long`|3437|
|[`count_`](../../../mars/stn/src/frequency_limit.h#L33)|`int`|`STAvalancheRecord` 的成员，承载 `int`|3437|
|[`time_last_update_`](../../../mars/stn/src/frequency_limit.h#L34)|`unsigned long`|`STAvalancheRecord` 的成员，承载 `unsigned long`|3437|

### [`FrequencyLimit`](../../../mars/stn/src/frequency_limit.h#L37) · class_specifier

信令任务调度 · `FrequencyLimit`；代表操作：`FrequencyLimit`、`~FrequencyLimit`、`Check`、`__ClearRecord`、`__InsertRecord`、`__CheckRecord`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`iarr_record_`](../../../mars/stn/src/frequency_limit.h#L53)|`std::vector<STAvalancheRecord>`|`FrequencyLimit` 的成员，承载 `std::vector<STAvalancheRecord>`|3437|
|[`itime_record_clear_`](../../../mars/stn/src/frequency_limit.h#L54)|`unsigned long`|`FrequencyLimit` 的成员，承载 `unsigned long`|3437|

## 3438 · [`mars/stn/src/longlink.cc`](../../../mars/stn/src/longlink.cc) †

信令任务调度。上游：—。下游：`algorithm`、`cstdint`、`0015`、`0019`、`0029`、`0032`、`0133`、`2732`、`2741`、`2810`、`2844`、`2855`、`2857`、`2860`、`2864`、`2882`、`2892`、`2990`、`3417`、`3439`、`3472`、`3494`。

### [`LongLinkConnectObserver`](../../../mars/stn/src/longlink.cc#L65) · class_specifier

信令任务调度 · `LongLinkConnectObserver`；基类 / 接口：`: public MComplexConnect`；代表操作：`LongLinkConnectObserver`、`OnCreated`、`OnConnect`、`OnConnected`、`OnShouldVerify`、`OnVerifySend`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`connecting_index_`](../../../mars/stn/src/longlink.cc#L160)|`char`|`LongLinkConnectObserver` 的成员，承载 `char`|3438|

## 3439 · [`mars/stn/src/longlink.h`](../../../mars/stn/src/longlink.h)

信令任务调度。上游：`3438`、`3441`、`3445`、`3450`、`3455`、`3458`、`3468`、`3482`。下游：`list`、`0501`、`2220`、`2698`、`2712`、`2810`、`2813`、`2867`、`2893`、`2898`、`2900`、`3426`、`3443`、`3457`、`3488`、`3495`、`string`。

### [`LongLinkNWriteData`](../../../mars/stn/src/longlink.h#L57) · struct_specifier

信令任务调度 · `LongLinkNWriteData`；代表操作：`LongLinkNWriteData`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`writelen`](../../../mars/stn/src/longlink.h#L61)|`ssize_t`|`LongLinkNWriteData` 的成员，承载 `ssize_t`|3439|
|[`task`](../../../mars/stn/src/longlink.h#L62)|`Task`|`LongLinkNWriteData` 的成员，承载 `Task`|3439|

### [`StreamResp`](../../../mars/stn/src/longlink.h#L65) · struct_specifier

信令任务调度 · `StreamResp`；代表操作：`StreamResp`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`task`](../../../mars/stn/src/longlink.h#L70)|`Task`|`StreamResp` 的成员，承载 `Task`|3439|
|[`stream`](../../../mars/stn/src/longlink.h#L71)|`move_wrapper<AutoBuffer>`|`StreamResp` 的成员，承载 `move_wrapper<AutoBuffer>`|3439|
|[`extension`](../../../mars/stn/src/longlink.h#L72)|`move_wrapper<AutoBuffer>`|`StreamResp` 的成员，承载 `move_wrapper<AutoBuffer>`|3439|

### [`LongLink`](../../../mars/stn/src/longlink.h#L75) · class_specifier

信令任务调度 · `LongLink`；代表操作：`LongLink`、`~LongLink`、`Send`、`SendWhenNoData`、`Stop`、`MakeSureConnected`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`SignalConnection`](../../../mars/stn/src/longlink.h#L114)|`boost::signals2::signal<void(TLongLinkStatus _connectStatus, const std::string& _channel_id)>`|`LongLink` 的成员，承载 `boost::signals2::signal<void(TLongLinkStatus _connectStatus, const std::string& _channel_id)>`|3439|
|[`broadcast_linkstatus_signal_`](../../../mars/stn/src/longlink.h#L115)|`boost::signals2::signal<void(const ConnectProfile& _connprofile)>`|`LongLink` 的成员，承载 `boost::signals2::signal<void(const ConnectProfile& _connprofile)>`|3439|
|[`OnHandshakeCompleted`](../../../mars/stn/src/longlink.h#L117)|`boost::function<void(uint32_t _tls_version, mars::stn::TlsHandshakeFrom _from)>`|`LongLink` 的成员，承载 `boost::function<void(uint32_t _tls_version, mars::stn::TlsHandshakeFrom _from)>`|3439|
|[`OnSend`](../../../mars/stn/src/longlink.h#L118)|`boost::function<void(uint32_t _taskid)>`|`LongLink` 的成员，承载 `boost::function<void(uint32_t _taskid)>`|3439|
|[`OnRecv`](../../../mars/stn/src/longlink.h#L119)|`boost::function<void(uint32_t _taskid, size_t _cachedsize, size_t _package_size)>`|`LongLink` 的成员，承载 `boost::function<void(uint32_t _taskid, size_t _cachedsize, size_t _package_size)>`|3439|
|[`OnResponse`](../../../mars/stn/src/longlink.h#L128)|`boost::function<void(const std::string& _name, ErrCmdType _error_type, int _error_code, uint32_`|`LongLink` 的成员，承载 `boost::function<void(const std::string& _name, ErrCmdType _error_type, int _error_code, uint32_`|3439|
|[`fun_network_report_`](../../../mars/stn/src/longlink.h#L130)|`boost::function<void(int _line, ErrCmdType _errtype, int _errcode, const std::string& _ip, uint`|`LongLink` 的成员，承载 `boost::function<void(int _line, ErrCmdType _errtype, int _errcode, const std::string& _ip, uint`|3439|
|[`OnNoopAlarmSet`](../../../mars/stn/src/longlink.h#L131)|`boost::function<void(uint64_t _interval)>`|`LongLink` 的成员，承载 `boost::function<void(uint64_t _interval)>`|3439|
|[`OnNoopAlarmReceived`](../../../mars/stn/src/longlink.h#L132)|`boost::function<void(bool _noop_timeout)>`|`LongLink` 的成员，承载 `boost::function<void(bool _noop_timeout)>`|3439|
|[`context_`](../../../mars/stn/src/longlink.h#L215)|`boot::Context*`|`LongLink` 的成员，承载 `boot::Context*`|3439|
|[`asyncreg_`](../../../mars/stn/src/longlink.h#L216)|`comm::MessageQueue::ScopeRegister`|`LongLink` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3439|
|[`netsource_`](../../../mars/stn/src/longlink.h#L217)|`std::shared_ptr<NetSource>`|`LongLink` 的成员，承载 `std::shared_ptr<NetSource>`|3439|
|[`config_`](../../../mars/stn/src/longlink.h#L218)|`LonglinkConfig`|`LongLink` 的成员，承载 `LonglinkConfig`|3439|
|[`mutex_`](../../../mars/stn/src/longlink.h#L220)|`comm::Mutex`|`LongLink` 的成员，承载 `comm::Mutex`|3439|
|[`thread_`](../../../mars/stn/src/longlink.h#L221)|`comm::Thread`|`LongLink` 的成员，承载 `comm::Thread`|3439|
|[`tracker_`](../../../mars/stn/src/longlink.h#L223)|`boost::scoped_ptr<longlink_tracker>`|`LongLink` 的成员，承载 `boost::scoped_ptr<longlink_tracker>`|3439|
|[`dns_util_`](../../../mars/stn/src/longlink.h#L224)|`NetSource::DnsUtil`|`LongLink` 的成员，承载 `NetSource::DnsUtil`|3439|
|[`connectbreak_`](../../../mars/stn/src/longlink.h#L225)|`comm::SocketBreaker`|`LongLink` 的成员，承载 `comm::SocketBreaker`|3439|
|[`connectstatus_`](../../../mars/stn/src/longlink.h#L226)|`TLongLinkStatus`|`LongLink` 的成员，承载 `TLongLinkStatus`|3439|
|[`conn_profile_`](../../../mars/stn/src/longlink.h#L227)|`ConnectProfile`|`LongLink` 的成员，承载 `ConnectProfile`|3439|
|[`disconnectinternalcode_`](../../../mars/stn/src/longlink.h#L228)|`LongLinkErrCode::TDisconnectInternalCode`|`LongLink` 的成员，承载 `LongLinkErrCode::TDisconnectInternalCode`|3439|
|[`readwritebreak_`](../../../mars/stn/src/longlink.h#L230)|`comm::SocketBreaker`|`LongLink` 的成员，承载 `comm::SocketBreaker`|3439|
|[`identifychecker_`](../../../mars/stn/src/longlink.h#L231)|`LongLinkIdentifyChecker`|`LongLink` 的成员，承载 `LongLinkIdentifyChecker`|3439|
|[`lstsenddata_`](../../../mars/stn/src/longlink.h#L232)|`std::list<std::pair<Task, move_wrapper<AutoBuffer>>>`|`LongLink` 的成员，承载 `std::list<std::pair<Task, move_wrapper<AutoBuffer>>>`|3439|
|[`lastrecvtime_`](../../../mars/stn/src/longlink.h#L233)|`tickcount_t`|`LongLink` 的成员，承载 `tickcount_t`|3439|
|[`alarmnooptimeout_`](../../../mars/stn/src/longlink.h#L234)|`comm::Alarm`|`LongLink` 的成员，承载 `comm::Alarm`|3439|
|[`isnooping_`](../../../mars/stn/src/longlink.h#L235)|`bool`|`LongLink` 的成员，承载 `bool`|3439|
|[`smartheartbeat_`](../../../mars/stn/src/longlink.h#L237)|`SmartHeartbeat*`|`LongLink` 的成员，承载 `SmartHeartbeat*`|3439|
|[`wakelock_`](../../../mars/stn/src/longlink.h#L238)|`comm::WakeUpLock*`|`LongLink` 的成员，承载 `comm::WakeUpLock*`|3439|
|[`lastheartbeat_`](../../../mars/stn/src/longlink.h#L241)|`unsigned long long`|`LongLink` 的成员，承载 `unsigned long long`|3439|
|[`longlink_disconnect_reason_text_`](../../../mars/stn/src/longlink.h#L242)|`std::string`|`LongLink` 的成员，承载 `std::string`|3439|
|[`svr_trig_off_`](../../../mars/stn/src/longlink.h#L243)|`bool`|`LongLink` 的成员，承载 `bool`|3439|

## 3441 · [`mars/stn/src/longlink_connect_monitor.h`](../../../mars/stn/src/longlink_connect_monitor.h)

信令任务调度。上游：`3440`、`3445`、`3498`。下游：`2698`、`2712`、`2810`、`2893`、`2898`、`3439`、`string`。

### [`LongLinkConnectMonitor`](../../../mars/stn/src/longlink_connect_monitor.h#L38) · class_specifier

信令任务调度 · `LongLinkConnectMonitor`；代表操作：`LongLinkConnectMonitor`、`~LongLinkConnectMonitor`、`MakeSureConnected`、`NetworkChange`、`OnHeartbeatAlarmSet`、`OnHeartbeatAlarmReceived`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_longlink_reset_`](../../../mars/stn/src/longlink_connect_monitor.h#L58)|`boost::function<void()>`|`LongLinkConnectMonitor` 的成员，承载 `boost::function<void()>`|3441|
|[`context_`](../../../mars/stn/src/longlink_connect_monitor.h#L82)|`boot::Context*`|`LongLinkConnectMonitor` 的成员，承载 `boot::Context*`|3441|
|[`asyncreg_`](../../../mars/stn/src/longlink_connect_monitor.h#L83)|`comm::MessageQueue::ScopeRegister`|`LongLinkConnectMonitor` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3441|
|[`rebuild_alarm_`](../../../mars/stn/src/longlink_connect_monitor.h#L86)|`comm::Alarm`|`LongLinkConnectMonitor` 的成员，承载 `comm::Alarm`|3441|
|[`wake_alarm_`](../../../mars/stn/src/longlink_connect_monitor.h#L87)|`comm::Alarm`|`LongLinkConnectMonitor` 的成员，承载 `comm::Alarm`|3441|
|[`mutex_`](../../../mars/stn/src/longlink_connect_monitor.h#L88)|`comm::Mutex`|`LongLinkConnectMonitor` 的成员，承载 `comm::Mutex`|3441|
|[`status_`](../../../mars/stn/src/longlink_connect_monitor.h#L90)|`LongLink::TLongLinkStatus`|`LongLinkConnectMonitor` 的成员，承载 `LongLink::TLongLinkStatus`|3441|
|[`last_connect_time_`](../../../mars/stn/src/longlink_connect_monitor.h#L91)|`uint64_t`|`LongLinkConnectMonitor` 的成员，承载 `uint64_t`|3441|
|[`last_connect_net_type_`](../../../mars/stn/src/longlink_connect_monitor.h#L92)|`int`|`LongLinkConnectMonitor` 的成员，承载 `int`|3441|
|[`thread_`](../../../mars/stn/src/longlink_connect_monitor.h#L94)|`comm::Thread`|`LongLinkConnectMonitor` 的成员，承载 `comm::Thread`|3441|
|[`testmutex_`](../../../mars/stn/src/longlink_connect_monitor.h#L95)|`comm::Mutex`|`LongLinkConnectMonitor` 的成员，承载 `comm::Mutex`|3441|
|[`conti_suc_count_`](../../../mars/stn/src/longlink_connect_monitor.h#L97)|`int`|`LongLinkConnectMonitor` 的成员，承载 `int`|3441|
|[`isstart_`](../../../mars/stn/src/longlink_connect_monitor.h#L98)|`bool`|`LongLinkConnectMonitor` 的成员，承载 `bool`|3441|
|[`is_keep_alive_`](../../../mars/stn/src/longlink_connect_monitor.h#L99)|`bool`|`LongLinkConnectMonitor` 的成员，承载 `bool`|3441|
|[`current_interval_index_`](../../../mars/stn/src/longlink_connect_monitor.h#L100)|`int`|`LongLinkConnectMonitor` 的成员，承载 `int`|3441|
|[`rebuild_longlink_`](../../../mars/stn/src/longlink_connect_monitor.h#L101)|`bool`|`LongLinkConnectMonitor` 的成员，承载 `bool`|3441|
|[`net_source_`](../../../mars/stn/src/longlink_connect_monitor.h#L102)|`std::shared_ptr<NetSource>`|`LongLinkConnectMonitor` 的成员，承载 `std::shared_ptr<NetSource>`|3441|
|[`is_released_`](../../../mars/stn/src/longlink_connect_monitor.h#L103)|`bool`|`LongLinkConnectMonitor` 的成员，承载 `bool`|3441|

## 3443 · [`mars/stn/src/longlink_identify_checker.h`](../../../mars/stn/src/longlink_identify_checker.h)

信令任务调度。上游：`3439`、`3442`。下游：`2698`、`2732`、`3426`、`stdint.h`、`string`。

### [`LongLinkIdentifyChecker`](../../../mars/stn/src/longlink_identify_checker.h#L32) · class_specifier

信令任务调度 · `LongLinkIdentifyChecker`；代表操作：`LongLinkIdentifyChecker`、`~LongLinkIdentifyChecker`、`GetIdentifyBuffer`、`SetID`、`IsIdentifyResp`、`OnIdentifyResp`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/src/longlink_identify_checker.h#L49)|`mars::boot::Context*`|`LongLinkIdentifyChecker` 的成员，承载 `mars::boot::Context*`|3443|
|[`has_checked_`](../../../mars/stn/src/longlink_identify_checker.h#L50)|`bool`|`LongLinkIdentifyChecker` 的成员，承载 `bool`|3443|
|[`cmd_id_`](../../../mars/stn/src/longlink_identify_checker.h#L51)|`uint32_t`|`LongLinkIdentifyChecker` 的成员，承载 `uint32_t`|3443|
|[`taskid_`](../../../mars/stn/src/longlink_identify_checker.h#L52)|`uint32_t`|`LongLinkIdentifyChecker` 的成员，承载 `uint32_t`|3443|
|[`hash_code_buffer_`](../../../mars/stn/src/longlink_identify_checker.h#L53)|`AutoBuffer`|`LongLinkIdentifyChecker` 的成员，承载 `AutoBuffer`|3443|
|[`channel_id_`](../../../mars/stn/src/longlink_identify_checker.h#L55)|`std::string`|`LongLinkIdentifyChecker` 的成员，承载 `std::string`|3443|
|[`is_minorlong_`](../../../mars/stn/src/longlink_identify_checker.h#L56)|`bool`|`LongLinkIdentifyChecker` 的成员，承载 `bool`|3443|

## 3445 · [`mars/stn/src/longlink_metadata.h`](../../../mars/stn/src/longlink_metadata.h)

信令任务调度。上游：`3444`、`3449`、`3455`。下游：`2698`、`2810`、`3439`、`3441`、`3459`、`3468`、`3488`、`memory`。

### [`LongLinkMetaData`](../../../mars/stn/src/longlink_metadata.h#L36) · class_specifier

信令任务调度 · `LongLinkMetaData`；代表操作：`LongLinkMetaData`、`~LongLinkMetaData`、`Channel`、`Monitor`、`SignalKeeper`、`Checker`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`longlink_`](../../../mars/stn/src/longlink_metadata.h#L78)|`std::shared_ptr<LongLink>`|`LongLinkMetaData` 的成员，承载 `std::shared_ptr<LongLink>`|3445|
|[`longlink_monitor_`](../../../mars/stn/src/longlink_metadata.h#L79)|`std::shared_ptr<LongLinkConnectMonitor>`|`LongLinkMetaData` 的成员，承载 `std::shared_ptr<LongLinkConnectMonitor>`|3445|
|[`netsource_checker_`](../../../mars/stn/src/longlink_metadata.h#L80)|`std::shared_ptr<NetSourceTimerCheck>`|`LongLinkMetaData` 的成员，承载 `std::shared_ptr<NetSourceTimerCheck>`|3445|
|[`signal_keeper_`](../../../mars/stn/src/longlink_metadata.h#L81)|`std::shared_ptr<SignallingKeeper>`|`LongLinkMetaData` 的成员，承载 `std::shared_ptr<SignallingKeeper>`|3445|
|[`config_`](../../../mars/stn/src/longlink_metadata.h#L82)|`LonglinkConfig`|`LongLinkMetaData` 的成员，承载 `LonglinkConfig`|3445|
|[`asyncreg_`](../../../mars/stn/src/longlink_metadata.h#L83)|`comm::MessageQueue::ScopeRegister`|`LongLinkMetaData` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3445|

## 3447 · [`mars/stn/src/longlink_speed_test.h`](../../../mars/stn/src/longlink_speed_test.h)

信令任务调度。上游：`3440`、`3446`、`3458`。下游：`2732`、`2867`、`2882`、`3457`、`memory`、`string`、`vector`。

### [`LongLinkSpeedTestItem`](../../../mars/stn/src/longlink_speed_test.h#L44) · class_specifier

信令任务调度 · `LongLinkSpeedTestItem`；代表操作：`LongLinkSpeedTestItem`、`~LongLinkSpeedTestItem`、`HandleFDISSet`、`HandleSetFD`、`GetSocket`、`GetIP`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ip_`](../../../mars/stn/src/longlink_speed_test.h#L65)|`std::string`|`LongLinkSpeedTestItem` 的成员，承载 `std::string`|3447|
|[`port_`](../../../mars/stn/src/longlink_speed_test.h#L66)|`unsigned int`|`LongLinkSpeedTestItem` 的成员，承载 `unsigned int`|3447|
|[`socket_`](../../../mars/stn/src/longlink_speed_test.h#L67)|`SOCKET`|`LongLinkSpeedTestItem` 的成员，承载 `SOCKET`|3447|
|[`state_`](../../../mars/stn/src/longlink_speed_test.h#L68)|`int`|`LongLinkSpeedTestItem` 的成员，承载 `int`|3447|
|[`before_connect_time_`](../../../mars/stn/src/longlink_speed_test.h#L70)|`uint64_t`|`LongLinkSpeedTestItem` 的成员，承载 `uint64_t`|3447|
|[`after_connect_time_`](../../../mars/stn/src/longlink_speed_test.h#L71)|`uint64_t`|`LongLinkSpeedTestItem` 的成员，承载 `uint64_t`|3447|
|[`req_ab_`](../../../mars/stn/src/longlink_speed_test.h#L73)|`AutoBuffer`|`LongLinkSpeedTestItem` 的成员，承载 `AutoBuffer`|3447|
|[`resp_ab_`](../../../mars/stn/src/longlink_speed_test.h#L74)|`AutoBuffer`|`LongLinkSpeedTestItem` 的成员，承载 `AutoBuffer`|3447|

### [`LongLinkSpeedTest`](../../../mars/stn/src/longlink_speed_test.h#L77) · class_specifier

信令任务调度 · `LongLinkSpeedTest`；代表操作：`LongLinkSpeedTest`、`~LongLinkSpeedTest`、`GetFastestSocket`、`GetNetSource`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`netsource_`](../../../mars/stn/src/longlink_speed_test.h#L91)|`std::shared_ptr<NetSource>`|`LongLinkSpeedTest` 的成员，承载 `std::shared_ptr<NetSource>`|3447|
|[`breaker_`](../../../mars/stn/src/longlink_speed_test.h#L92)|`comm::SocketBreaker`|`LongLinkSpeedTest` 的成员，承载 `comm::SocketBreaker`|3447|
|[`selector_`](../../../mars/stn/src/longlink_speed_test.h#L93)|`comm::SocketSelect`|`LongLinkSpeedTest` 的成员，承载 `comm::SocketSelect`|3447|

## 3448 · [`mars/stn/src/longlink_task_manager.cc`](../../../mars/stn/src/longlink_task_manager.cc) †

信令任务调度。上游：—。下游：`algorithm`、`0019`、`0133`、`2726`、`2732`、`2813`、`2844`、`2892`、`2902`、`2990`、`3417`、`3426`、`3433`、`3449`、`3451`、`3494`、`3495`。

### [`find_task`](../../../mars/stn/src/longlink_task_manager.cc#L915) · struct_specifier

信令任务调度 · `find_task`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`taskid`](../../../mars/stn/src/longlink_task_manager.cc#L922)|`uint32_t`|任务编号|3448|

## 3449 · [`mars/stn/src/longlink_task_manager.h`](../../../mars/stn/src/longlink_task_manager.h)

信令任务调度。上游：`3448`、`3454`。下游：`list`、`0501`、`2698`、`2810`、`3445`、`3477`、`3488`、`set`、`stdint.h`。

### [`LongLinkTaskManager`](../../../mars/stn/src/longlink_task_manager.h#L52) · class_specifier

信令任务调度 · `LongLinkTaskManager`；代表操作：`LongLinkTaskManager`、`~LongLinkTaskManager`、`StartTask`、`StopTask`、`HasTask`、`ClearTasks`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_callback_`](../../../mars/stn/src/longlink_task_manager.h#L56)|`boost::function< int(ErrCmdType _err_type, int _err_code, int _fail_handle, const Task& _task,`|`LongLinkTaskManager` 的成员，承载 `boost::function< int(ErrCmdType _err_type, int _err_code, int _fail_handle, const Task& _task,`|3449|
|[`fun_notify_retry_all_tasks`](../../../mars/stn/src/longlink_task_manager.h#L60)|`boost::function< void(ErrCmdType _err_type, int _err_code, int _fail_handle, uint32_t _src_task`|`LongLinkTaskManager` 的成员，承载 `boost::function< void(ErrCmdType _err_type, int _err_code, int _fail_handle, uint32_t _src_task`|3449|
|[`fun_notify_network_err_`](../../../mars/stn/src/longlink_task_manager.h#L67)|`boost::function<void(const std::string& _name, int _line, ErrCmdType _err_type, int _err_code,`|`LongLinkTaskManager` 的成员，承载 `boost::function<void(const std::string& _name, int _line, ErrCmdType _err_type, int _err_code,`|3449|
|[`fun_anti_avalanche_check_`](../../../mars/stn/src/longlink_task_manager.h#L68)|`boost::function<bool(const Task& _task, const void* _buffer, int _len)>`|`LongLinkTaskManager` 的成员，承载 `boost::function<bool(const Task& _task, const void* _buffer, int _len)>`|3449|
|[`fun_on_push_`](../../../mars/stn/src/longlink_task_manager.h#L75)|`boost::function<void(const std::string& _channel_id, uint32_t _cmdid, uint32_t _taskid, const A`|`LongLinkTaskManager` 的成员，承载 `boost::function<void(const std::string& _channel_id, uint32_t _cmdid, uint32_t _taskid, const A`|3449|
|[`get_real_host_`](../../../mars/stn/src/longlink_task_manager.h#L78)|`boost::function<size_t(const std::string& _user_id, std::vector<std::string>& _host_list, bool`|`LongLinkTaskManager` 的成员，承载 `boost::function<size_t(const std::string& _user_id, std::vector<std::string>& _host_list, bool`|3449|
|[`on_handshake_ready_`](../../../mars/stn/src/longlink_task_manager.h#L80)|`boost::function<void(uint32_t _version, mars::stn::TlsHandshakeFrom _from)>`|`LongLinkTaskManager` 的成员，承载 `boost::function<void(uint32_t _version, mars::stn::TlsHandshakeFrom _from)>`|3449|
|[`should_intercept_result_`](../../../mars/stn/src/longlink_task_manager.h#L81)|`boost::function<bool(int _error_code)>`|`LongLinkTaskManager` 的成员，承载 `boost::function<bool(int _error_code)>`|3449|
|[`context_`](../../../mars/stn/src/longlink_task_manager.h#L169)|`boot::Context*`|`LongLinkTaskManager` 的成员，承载 `boot::Context*`|3449|
|[`asyncreg_`](../../../mars/stn/src/longlink_task_manager.h#L170)|`comm::MessageQueue::ScopeRegister`|`LongLinkTaskManager` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3449|
|[`lst_cmd_`](../../../mars/stn/src/longlink_task_manager.h#L171)|`std::list<TaskProfile>`|`LongLinkTaskManager` 的成员，承载 `std::list<TaskProfile>`|3449|
|[`lastbatcherrortime_`](../../../mars/stn/src/longlink_task_manager.h#L172)|`uint64_t`|`LongLinkTaskManager` 的成员，承载 `uint64_t`|3449|
|[`retry_interval_`](../../../mars/stn/src/longlink_task_manager.h#L173)|`unsigned long`|`LongLinkTaskManager` 的成员，承载 `unsigned long`|3449|
|[`tasks_continuous_fail_count_`](../../../mars/stn/src/longlink_task_manager.h#L174)|`unsigned int`|`LongLinkTaskManager` 的成员，承载 `unsigned int`|3449|
|[`longlink_metas_`](../../../mars/stn/src/longlink_task_manager.h#L176)|`std::map<std::string, std::shared_ptr<LongLinkMetaData> >`|`LongLinkTaskManager` 的成员，承载 `std::map<std::string, std::shared_ptr<LongLinkMetaData> >`|3449|
|[`longlink_id_`](../../../mars/stn/src/longlink_task_manager.h#L177)|`std::map<std::string, int>`|`LongLinkTaskManager` 的成员，承载 `std::map<std::string, int>`|3449|
|[`netsource_`](../../../mars/stn/src/longlink_task_manager.h#L180)|`std::shared_ptr<NetSource>`|`LongLinkTaskManager` 的成员，承载 `std::shared_ptr<NetSource>`|3449|
|[`wakeup_lock_`](../../../mars/stn/src/longlink_task_manager.h#L184)|`comm::WakeUpLock*`|`LongLinkTaskManager` 的成员，承载 `comm::WakeUpLock*`|3449|
|[`meta_mutex_`](../../../mars/stn/src/longlink_task_manager.h#L188)|`comm::Mutex`|`LongLinkTaskManager` 的成员，承载 `comm::Mutex`|3449|
|[`meta_mutex_`](../../../mars/stn/src/longlink_task_manager.h#L191)|`comm::RecursiveMutex`|`LongLinkTaskManager` 的成员，承载 `comm::RecursiveMutex`|3449|
|[`mutex_`](../../../mars/stn/src/longlink_task_manager.h#L193)|`comm::Mutex`|`LongLinkTaskManager` 的成员，承载 `comm::Mutex`|3449|
|[`forbid_tls_host_`](../../../mars/stn/src/longlink_task_manager.h#L194)|`std::set<std::string>`|`LongLinkTaskManager` 的成员，承载 `std::set<std::string>`|3449|
|[`task_intercept_`](../../../mars/stn/src/longlink_task_manager.h#L195)|`TaskIntercept`|`LongLinkTaskManager` 的成员，承载 `TaskIntercept`|3449|
|[`already_release_manager_`](../../../mars/stn/src/longlink_task_manager.h#L196)|`bool`|`LongLinkTaskManager` 的成员，承载 `bool`|3449|
|[`default_longlink_encoder`](../../../mars/stn/src/longlink_task_manager.h#L197)|`LongLinkEncoder*`|`LongLinkTaskManager` 的成员，承载 `LongLinkEncoder*`|3449|

## 3453 · [`mars/stn/src/net_check_logic.h`](../../../mars/stn/src/net_check_logic.h) †

信令任务调度。上游：`3452`、`3454`。下游：`list`、`2698`、`3457`、`string`。

### [`NetCheckLogic`](../../../mars/stn/src/net_check_logic.h#L36) · class_specifier

信令任务调度 · `NetCheckLogic`；代表操作：`NetCheckLogic`、`~NetCheckLogic`、`UpdateLongLinkInfo`、`UpdateShortLinkInfo`、`__ShouldNetCheck`、`__StartNetCheck`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/src/net_check_logic.h#L57)|`boot::Context*`|`NetCheckLogic` 的成员，承载 `boot::Context*`|3453|
|[`frequency_limit_`](../../../mars/stn/src/net_check_logic.h#L58)|`CommFrequencyLimit*`|`NetCheckLogic` 的成员，承载 `CommFrequencyLimit*`|3453|
|[`dns_util_`](../../../mars/stn/src/net_check_logic.h#L59)|`NetSource::DnsUtil`|`NetCheckLogic` 的成员，承载 `NetSource::DnsUtil`|3453|
|[`last_netcheck_time_`](../../../mars/stn/src/net_check_logic.h#L61)|`unsigned long long`|`NetCheckLogic` 的成员，承载 `unsigned long long`|3453|
|[`longlink_taskstatus_item_`](../../../mars/stn/src/net_check_logic.h#L63)|`NetTaskStatusItem`|`NetCheckLogic` 的成员，承载 `NetTaskStatusItem`|3453|
|[`shortlink_taskstatus_item_`](../../../mars/stn/src/net_check_logic.h#L65)|`NetTaskStatusItem`|`NetCheckLogic` 的成员，承载 `NetTaskStatusItem`|3453|
|[`net_source_`](../../../mars/stn/src/net_check_logic.h#L66)|`std::shared_ptr<NetSource>`|`NetCheckLogic` 的成员，承载 `std::shared_ptr<NetSource>`|3453|

### [`NetCheckLogic.NetTaskStatusItem`](../../../mars/stn/src/net_check_logic.h#L45) · struct_specifier

信令任务调度 · `NetCheckLogic.NetTaskStatusItem`；代表操作：`NetTaskStatusItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`records`](../../../mars/stn/src/net_check_logic.h#L46)|`uint32_t`|`NetCheckLogic.NetTaskStatusItem` 的成员，承载 `uint32_t`|3453|
|[`last_failedtime`](../../../mars/stn/src/net_check_logic.h#L47)|`uint64_t`|`NetCheckLogic.NetTaskStatusItem` 的成员，承载 `uint64_t`|3453|

## 3455 · [`mars/stn/src/net_core.h`](../../../mars/stn/src/net_core.h)

信令任务调度。上游：`3420`、`3454`、`3491`、`3493`。下游：`0501`、`2220`、`2698`、`2810`、`2851`、`2857`、`3417`、`3439`、`3445`、`3488`、`memory`、`string`、`unordered_map`、`vector`。

### [`NetCore`](../../../mars/stn/src/net_core.h#L68) · class_specifier

信令任务调度 · `NetCore`；代表操作：`GetMessageQueueId`、`CancelAndWait`、`StartTask`、`StopTask`、`HasTask`、`ClearTasks`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`task_process_hook_`](../../../mars/stn/src/net_core.h#L88)|`boost::function<void(Task& _task)>`|`NetCore` 的成员，承载 `boost::function<void(Task& _task)>`|3455|
|[`task_callback_hook_`](../../../mars/stn/src/net_core.h#L90)|`boost::function<int(int _from, ErrCmdType _err_type, int _err_code, int _fail_handle, const Tas`|`NetCore` 的成员，承载 `boost::function<int(int _from, ErrCmdType _err_type, int _err_code, int _fail_handle, const Tas`|3455|
|[`push_preprocess_signal_`](../../../mars/stn/src/net_core.h#L91)|`boost::signals2::signal<void(uint32_t _cmdid, const AutoBuffer& _buffer)>`|`NetCore` 的成员，承载 `boost::signals2::signal<void(uint32_t _cmdid, const AutoBuffer& _buffer)>`|3455|
|[`packer_encoder_version_`](../../../mars/stn/src/net_core.h#L232)|`int`|`NetCore` 的成员，承载 `int`|3455|
|[`packer_encoder_name_`](../../../mars/stn/src/net_core.h#L233)|`std::string`|`NetCore` 的成员，承载 `std::string`|3455|
|[`need_use_longlink_`](../../../mars/stn/src/net_core.h#L234)|`bool`|`NetCore` 的成员，承载 `bool`|3455|
|[`already_release_net_`](../../../mars/stn/src/net_core.h#L235)|`bool`|`NetCore` 的成员，承载 `bool`|3455|
|[`messagequeue_creater_`](../../../mars/stn/src/net_core.h#L236)|`comm::MessageQueue::MessageQueueCreater`|`NetCore` 的成员，承载 `comm::MessageQueue::MessageQueueCreater`|3455|
|[`asyncreg_`](../../../mars/stn/src/net_core.h#L237)|`comm::MessageQueue::ScopeRegister`|`NetCore` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3455|
|[`context_`](../../../mars/stn/src/net_core.h#L238)|`boot::Context*`|`NetCore` 的成员，承载 `boot::Context*`|3455|
|[`net_source_`](../../../mars/stn/src/net_core.h#L239)|`std::shared_ptr<NetSource>`|`NetCore` 的成员，承载 `std::shared_ptr<NetSource>`|3455|
|[`netcheck_logic_`](../../../mars/stn/src/net_core.h#L240)|`NetCheckLogic*`|`NetCore` 的成员，承载 `NetCheckLogic*`|3455|
|[`anti_avalanche_`](../../../mars/stn/src/net_core.h#L241)|`AntiAvalanche*`|`NetCore` 的成员，承载 `AntiAvalanche*`|3455|
|[`dynamic_timeout_`](../../../mars/stn/src/net_core.h#L243)|`DynamicTimeout*`|`NetCore` 的成员，承载 `DynamicTimeout*`|3455|
|[`shortlink_task_manager_`](../../../mars/stn/src/net_core.h#L244)|`ShortLinkTaskManager*`|`NetCore` 的成员，承载 `ShortLinkTaskManager*`|3455|
|[`shortlink_error_count_`](../../../mars/stn/src/net_core.h#L245)|`int`|`NetCore` 的成员，承载 `int`|3455|
|[`zombie_task_manager_`](../../../mars/stn/src/net_core.h#L248)|`ZombieTaskManager*`|`NetCore` 的成员，承载 `ZombieTaskManager*`|3455|
|[`longlink_task_manager_`](../../../mars/stn/src/net_core.h#L249)|`LongLinkTaskManager*`|`NetCore` 的成员，承载 `LongLinkTaskManager*`|3455|
|[`timing_sync_`](../../../mars/stn/src/net_core.h#L251)|`TimingSync*`|`NetCore` 的成员，承载 `TimingSync*`|3455|
|[`shortlink_try_flag_`](../../../mars/stn/src/net_core.h#L254)|`bool`|`NetCore` 的成员，承载 `bool`|3455|
|[`all_connect_status_`](../../../mars/stn/src/net_core.h#L255)|`int`|`NetCore` 的成员，承载 `int`|3455|
|[`longlink_connect_status_`](../../../mars/stn/src/net_core.h#L256)|`int`|`NetCore` 的成员，承载 `int`|3455|
|[`default_longlink_encoder`](../../../mars/stn/src/net_core.h#L257)|`LongLinkEncoder*`|`NetCore` 的成员，承载 `LongLinkEncoder*`|3455|
|[`wakeup_lock_`](../../../mars/stn/src/net_core.h#L260)|`comm::WakeUpLock*`|`NetCore` 的成员，承载 `comm::WakeUpLock*`|3455|

## 3457 · [`mars/stn/src/net_source.h`](../../../mars/stn/src/net_source.h)

信令任务调度。上游：`3420`、`3439`、`3440`、`3447`、`3452`、`3453`、`3454`、`3456`、`3459`、`3460`、`3463`、`3491`。下游：`map`、`0029`、`0501`、`2698`、`2780`、`2893`、`3417`、`3470`、`3484`、`string`、`tuple`、`vector`。

### [`NetSource`](../../../mars/stn/src/net_source.h#L42) · class_specifier

信令任务调度 · `NetSource`；代表操作：`SetLongLink`、`SetShortlink`、`SetBackupIPs`、`SetDebugIP`、`SetMinorLongDebugIP`、`SetLowPriorityLonglinkPorts`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_need_use_IPv6_`](../../../mars/stn/src/net_source.h#L74)|`boost::function<bool()>`|`NetSource` 的成员，承载 `boost::function<bool()>`|3457|
|[`GetWeakNetworkLogic`](../../../mars/stn/src/net_source.h#L156)|`WeakNetworkLogic*`|`NetSource` 的成员，承载 `WeakNetworkLogic*`|3457|
|[`context_`](../../../mars/stn/src/net_source.h#L180)|`boot::Context*`|`NetSource` 的成员，承载 `boot::Context*`|3457|
|[`ipportstrategy_`](../../../mars/stn/src/net_source.h#L182)|`SimpleIPPortSort`|`NetSource` 的成员，承载 `SimpleIPPortSort`|3457|
|[`v4_timeout_`](../../../mars/stn/src/net_source.h#L183)|`uint32_t`|`NetSource` 的成员，承载 `uint32_t`|3457|
|[`v6_timeout_`](../../../mars/stn/src/net_source.h#L184)|`uint32_t`|`NetSource` 的成员，承载 `uint32_t`|3457|
|[`weak_network_logic_`](../../../mars/stn/src/net_source.h#L185)|`WeakNetworkLogic*`|`NetSource` 的成员，承载 `WeakNetworkLogic*`|3457|
|[`sg_longlink_hosts`](../../../mars/stn/src/net_source.h#L190)|`std::vector<std::string>`|`NetSource` 的成员，承载 `std::vector<std::string>`|3457|
|[`sg_longlink_ports`](../../../mars/stn/src/net_source.h#L191)|`std::vector<uint16_t>`|`NetSource` 的成员，承载 `std::vector<uint16_t>`|3457|
|[`sg_longlink_debugip`](../../../mars/stn/src/net_source.h#L192)|`std::string`|`NetSource` 的成员，承载 `std::string`|3457|
|[`sg_minorlong_debugip`](../../../mars/stn/src/net_source.h#L194)|`std::string`|`NetSource` 的成员，承载 `std::string`|3457|
|[`sg_minorlong_port`](../../../mars/stn/src/net_source.h#L195)|`uint16_t`|`NetSource` 的成员，承载 `uint16_t`|3457|
|[`sg_shortlink_port`](../../../mars/stn/src/net_source.h#L197)|`int`|`NetSource` 的成员，承载 `int`|3457|
|[`sg_shortlink_debugip`](../../../mars/stn/src/net_source.h#L198)|`std::string`|`NetSource` 的成员，承载 `std::string`|3457|
|[`sg_host_backupips_mapping`](../../../mars/stn/src/net_source.h#L199)|`std::map<std::string, std::vector<std::string>>`|`NetSource` 的成员，承载 `std::map<std::string, std::vector<std::string>>`|3457|
|[`sg_lowpriority_longlink_ports`](../../../mars/stn/src/net_source.h#L200)|`std::vector<uint16_t>`|`NetSource` 的成员，承载 `std::vector<uint16_t>`|3457|
|[`sg_host_debugip_mapping`](../../../mars/stn/src/net_source.h#L202)|`std::map<std::string, std::string>`|`NetSource` 的成员，承载 `std::map<std::string, std::string>`|3457|
|[`sg_cgi_debug_mapping`](../../../mars/stn/src/net_source.h#L204)|`std::map<std::string, std::pair<std::string, uint16_t>>`|`NetSource` 的成员，承载 `std::map<std::string, std::pair<std::string, uint16_t>>`|3457|
|[`sg_quic_reopen_tick`](../../../mars/stn/src/net_source.h#L207)|`tickcount_t`|`NetSource` 的成员，承载 `tickcount_t`|3457|
|[`sg_quic_enabled`](../../../mars/stn/src/net_source.h#L208)|`bool`|`NetSource` 的成员，承载 `bool`|3457|
|[`sg_quic_default_timeout_source`](../../../mars/stn/src/net_source.h#L211)|`TimeoutSource`|`NetSource` 的成员，承载 `TimeoutSource`|3457|
|[`sg_quic_default_rw_timeoutms`](../../../mars/stn/src/net_source.h#L212)|`unsigned`|`NetSource` 的成员，承载 `unsigned`|3457|
|[`sg_cgi_quic_rw_timeoutms_mapping`](../../../mars/stn/src/net_source.h#L213)|`std::map<std::string, unsigned>`|`NetSource` 的成员，承载 `std::map<std::string, unsigned>`|3457|
|[`quic_default_connect_timeout_source_`](../../../mars/stn/src/net_source.h#L215)|`TimeoutSource`|`NetSource` 的成员，承载 `TimeoutSource`|3457|
|[`quic_default_conn_timeoutms_`](../../../mars/stn/src/net_source.h#L216)|`unsigned`|`NetSource` 的成员，承载 `unsigned`|3457|
|[`cgi_quic_connect_timeoutms_mapping_`](../../../mars/stn/src/net_source.h#L217)|`std::map<std::string, unsigned>`|`NetSource` 的成员，承载 `std::map<std::string, unsigned>`|3457|
|[`quic_forbidden_`](../../../mars/stn/src/net_source.h#L218)|`bool`|`NetSource` 的成员，承载 `bool`|3457|
|[`sg_ipv6_enabled`](../../../mars/stn/src/net_source.h#L221)|`bool`|`NetSource` 的成员，承载 `bool`|3457|
|[`sg_ip_mutex`](../../../mars/stn/src/net_source.h#L223)|`comm::Mutex`|`NetSource` 的成员，承载 `comm::Mutex`|3457|

### [`NetSource.DnsUtil`](../../../mars/stn/src/net_source.h#L44) · class_specifier

信令任务调度 · `NetSource.DnsUtil`；代表操作：`DnsUtil`、`~DnsUtil`、`Cancel`、`__OnNewDns`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/src/net_source.h#L67)|`boot::Context*`|`NetSource.DnsUtil` 的成员，承载 `boot::Context*`|3457|
|[`new_dns_`](../../../mars/stn/src/net_source.h#L68)|`comm::DNS`|`NetSource.DnsUtil` 的成员，承载 `comm::DNS`|3457|
|[`dns_`](../../../mars/stn/src/net_source.h#L69)|`comm::DNS`|`NetSource.DnsUtil` 的成员，承载 `comm::DNS`|3457|
|[`already_release_`](../../../mars/stn/src/net_source.h#L70)|`bool`|`NetSource.DnsUtil` 的成员，承载 `bool`|3457|

## 3459 · [`mars/stn/src/netsource_timercheck.h`](../../../mars/stn/src/netsource_timercheck.h)

信令任务调度。上游：`3445`、`3454`、`3458`。下游：`0029`、`2220`、`2698`、`2810`、`2867`、`2898`、`3457`。

### [`NetSourceTimerCheck`](../../../mars/stn/src/netsource_timercheck.h#L41) · class_specifier

信令任务调度 · `NetSourceTimerCheck`；代表操作：`NetSourceTimerCheck`、`~NetSourceTimerCheck`、`CancelConnect`、`__Run`、`__TryConnnect`、`__OnActiveChanged`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_time_check_suc_`](../../../mars/stn/src/netsource_timercheck.h#L52)|`boost::function<void()>`|`NetSourceTimerCheck` 的成员，承载 `boost::function<void()>`|3459|
|[`context_`](../../../mars/stn/src/netsource_timercheck.h#L63)|`boot::Context*`|`NetSourceTimerCheck` 的成员，承载 `boot::Context*`|3459|
|[`thread_`](../../../mars/stn/src/netsource_timercheck.h#L64)|`comm::Thread`|`NetSourceTimerCheck` 的成员，承载 `comm::Thread`|3459|
|[`active_connection_`](../../../mars/stn/src/netsource_timercheck.h#L65)|`boost::signals2::scoped_connection`|`NetSourceTimerCheck` 的成员，承载 `boost::signals2::scoped_connection`|3459|
|[`net_source_`](../../../mars/stn/src/netsource_timercheck.h#L66)|`std::shared_ptr<NetSource>`|`NetSourceTimerCheck` 的成员，承载 `std::shared_ptr<NetSource>`|3459|
|[`breaker_`](../../../mars/stn/src/netsource_timercheck.h#L67)|`comm::SocketBreaker`|`NetSourceTimerCheck` 的成员，承载 `comm::SocketBreaker`|3459|
|[`seletor_`](../../../mars/stn/src/netsource_timercheck.h#L68)|`comm::SocketSelect`|`NetSourceTimerCheck` 的成员，承载 `comm::SocketSelect`|3459|
|[`frequency_limit_`](../../../mars/stn/src/netsource_timercheck.h#L69)|`CommFrequencyLimit*`|`NetSourceTimerCheck` 的成员，承载 `CommFrequencyLimit*`|3459|
|[`asyncreg_`](../../../mars/stn/src/netsource_timercheck.h#L72)|`comm::MessageQueue::ScopeRegister`|`NetSourceTimerCheck` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3459|
|[`asyncpost_`](../../../mars/stn/src/netsource_timercheck.h#L73)|`comm::MessageQueue::MessagePost_t`|`NetSourceTimerCheck` 的成员，承载 `comm::MessageQueue::MessagePost_t`|3459|
|[`dns_util_`](../../../mars/stn/src/netsource_timercheck.h#L74)|`NetSource::DnsUtil`|`NetSourceTimerCheck` 的成员，承载 `NetSource::DnsUtil`|3459|

## 3461 · [`mars/stn/src/proxy_test.h`](../../../mars/stn/src/proxy_test.h)

信令任务调度。上游：`3460`、`3491`、`3493`。下游：`2851`、`2867`、`2882`、`string`、`vector`。

### [`ProxyTest`](../../../mars/stn/src/proxy_test.h#L38) · class_specifier

信令任务调度 · `ProxyTest`；代表操作：`ProxyIsAvailable`、`ProxyTest`、`~ProxyTest`、`__Connect`、`__ReadWrite`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`testproxybreak_`](../../../mars/stn/src/proxy_test.h#L57)|`comm::SocketBreaker`|`ProxyTest` 的成员，承载 `comm::SocketBreaker`|3461|

## 3462 · [`mars/stn/src/shortlink.cc`](../../../mars/stn/src/shortlink.cc) †

信令任务调度。上游：—。下游：`algorithm`、`iterator`、`0015`、`0019`、`0032`、`0133`、`2767`、`2785`、`2813`、`2844`、`2853`、`2855`、`2857`、`2860`、`2864`、`2882`、`2886`、`2902`、`2990`、`3428`、`3433`、`3463`、`3474`、`3480`、`3484`、`3494`、`tuple`。

### [`ShortLinkConnectObserver`](../../../mars/stn/src/shortlink.cc#L77) · class_specifier

信令任务调度 · `ShortLinkConnectObserver`；基类 / 接口：`: public MComplexConnect`；代表操作：`ShortLinkConnectObserver`、`OnCreated`、`OnConnect`、`OnConnected`、`LastErrorCode`、`Rtt`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ConnectingIndex`](../../../mars/stn/src/shortlink.cc#L116)|`char`|`ShortLinkConnectObserver` 的成员，承载 `char`|3462|
|[`rtt_`](../../../mars/stn/src/shortlink.cc#L124)|`int`|`ShortLinkConnectObserver` 的成员，承载 `int`|3462|
|[`last_err_`](../../../mars/stn/src/shortlink.cc#L125)|`int`|`ShortLinkConnectObserver` 的成员，承载 `int`|3462|

## 3463 · [`mars/stn/src/shortlink.h`](../../../mars/stn/src/shortlink.h)

信令任务调度。上游：`3450`、`3462`、`3466`。下游：`condition_variable`、`map`、`0501`、`2220`、`2698`、`2732`、`2785`、`2810`、`2864`、`2867`、`2898`、`3457`、`3464`、`3473`、`3488`、`3495`、`memory`、`mutex`、`string`、`vector`。

### [`ShortLink`](../../../mars/stn/src/shortlink.h#L50) · class_specifier

信令任务调度 · `ShortLink`；基类 / 接口：`: public ShortLinkInterface`；代表操作：`ShortLink`、`~ShortLink`、`Profile`、`SetConnectParams`、`SendRequest`、`SetSentCount`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/src/shortlink.h#L107)|`boot::Context*`|`ShortLink` 的成员，承载 `boot::Context*`|3463|
|[`asyncreg_`](../../../mars/stn/src/shortlink.h#L108)|`comm::MessageQueue::ScopeRegister`|`ShortLink` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3463|
|[`net_source_`](../../../mars/stn/src/shortlink.h#L109)|`std::shared_ptr<NetSource>`|`ShortLink` 的成员，承载 `std::shared_ptr<NetSource>`|3463|
|[`socketOperator_`](../../../mars/stn/src/shortlink.h#L110)|`std::unique_ptr<SocketOperator>`|`ShortLink` 的成员，承载 `std::unique_ptr<SocketOperator>`|3463|
|[`task_`](../../../mars/stn/src/shortlink.h#L111)|`Task`|`ShortLink` 的成员，承载 `Task`|3463|
|[`thread_`](../../../mars/stn/src/shortlink.h#L112)|`comm::Thread`|`ShortLink` 的成员，承载 `comm::Thread`|3463|
|[`req2buf_thread_`](../../../mars/stn/src/shortlink.h#L113)|`std::shared_ptr<comm::Thread>`|`ShortLink` 的成员，承载 `std::shared_ptr<comm::Thread>`|3463|
|[`req2buf_ready_mtx`](../../../mars/stn/src/shortlink.h#L114)|`std::mutex`|`ShortLink` 的成员，承载 `std::mutex`|3463|
|[`req2buf_ready_cv`](../../../mars/stn/src/shortlink.h#L115)|`std::condition_variable`|`ShortLink` 的成员，承载 `std::condition_variable`|3463|
|[`is_req2buf_ready`](../../../mars/stn/src/shortlink.h#L116)|`std::atomic<bool>`|`ShortLink` 的成员，承载 `std::atomic<bool>`|3463|
|[`conn_profile_`](../../../mars/stn/src/shortlink.h#L118)|`ConnectProfile`|`ShortLink` 的成员，承载 `ConnectProfile`|3463|
|[`dns_util_`](../../../mars/stn/src/shortlink.h#L119)|`NetSource::DnsUtil`|`ShortLink` 的成员，承载 `NetSource::DnsUtil`|3463|
|[`use_proxy_`](../../../mars/stn/src/shortlink.h#L120)|`bool`|`ShortLink` 的成员，承载 `bool`|3463|
|[`send_body_`](../../../mars/stn/src/shortlink.h#L121)|`AutoBuffer`|`ShortLink` 的成员，承载 `AutoBuffer`|3463|
|[`send_extend_`](../../../mars/stn/src/shortlink.h#L122)|`AutoBuffer`|`ShortLink` 的成员，承载 `AutoBuffer`|3463|
|[`outter_vec_addr_`](../../../mars/stn/src/shortlink.h#L124)|`std::vector<IPPortItem>`|`ShortLink` 的成员，承载 `std::vector<IPPortItem>`|3463|
|[`v4connect_timeout_ms_`](../../../mars/stn/src/shortlink.h#L125)|`uint32_t`|`ShortLink` 的成员，承载 `uint32_t`|3463|
|[`v6connect_timeout_ms_`](../../../mars/stn/src/shortlink.h#L126)|`uint32_t`|`ShortLink` 的成员，承载 `uint32_t`|3463|
|[`tracker_`](../../../mars/stn/src/shortlink.h#L128)|`boost::scoped_ptr<shortlink_tracker>`|`ShortLink` 的成员，承载 `boost::scoped_ptr<shortlink_tracker>`|3463|
|[`is_keep_alive_`](../../../mars/stn/src/shortlink.h#L129)|`bool`|`ShortLink` 的成员，承载 `bool`|3463|
|[`is_start_req2buf_thread`](../../../mars/stn/src/shortlink.h#L130)|`bool`|`ShortLink` 的成员，承载 `bool`|3463|
|[`is_req2buf_result`](../../../mars/stn/src/shortlink.h#L131)|`bool`|`ShortLink` 的成员，承载 `bool`|3463|
|[`sent_count`](../../../mars/stn/src/shortlink.h#L132)|`int`|`ShortLink` 的成员，承载 `int`|3463|

## 3464 · [`mars/stn/src/shortlink_interface.h`](../../../mars/stn/src/shortlink_interface.h) †

信令任务调度。上游：`3463`。下游：`atomic`、`condition_variable`、`functional`、`0501`、`2732`、`2808`、`3488`、`3495`、`mutex`。

### [`ShortLinkInterface`](../../../mars/stn/src/shortlink_interface.h#L36) · class_specifier

信令任务调度 · `ShortLinkInterface`；代表操作：`~ShortLinkInterface`、`SendRequest`、`SetSentCount`、`Profile`、`IsKeepAlive`、`SetUseProtocol`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`func_network_report`](../../../mars/stn/src/shortlink_interface.h#L63)|`CallBack<boost::function<void(int _line, ErrCmdType _errtype, int _errcode, const std::string&`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(int _line, ErrCmdType _errtype, int _errcode, const std::string&`|3464|
|[`OnResponse`](../../../mars/stn/src/shortlink_interface.h#L71)|`CallBack<boost::function<void(ShortLinkInterface* _worker, ErrCmdType _err_type, int _status, A`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, ErrCmdType _err_type, int _status, A`|3464|
|[`OnSend`](../../../mars/stn/src/shortlink_interface.h#L72)|`CallBack<boost::function<void(ShortLinkInterface* _worker)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker)>>`|3464|
|[`OnRecv`](../../../mars/stn/src/shortlink_interface.h#L74)|`CallBack<boost::function<void(ShortLinkInterface* _worker, unsigned int _cached_size, unsigned`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, unsigned int _cached_size, unsigned`|3464|
|[`OnHandshakeCompleted`](../../../mars/stn/src/shortlink_interface.h#L75)|`boost::function<void(uint32_t _tls_version, mars::stn::TlsHandshakeFrom _from)>`|`ShortLinkInterface` 的成员，承载 `boost::function<void(uint32_t _tls_version, mars::stn::TlsHandshakeFrom _from)>`|3464|
|[`GetCacheSocket`](../../../mars/stn/src/shortlink_interface.h#L76)|`boost::function<SOCKET(const IPPortItem& _address)>`|`ShortLinkInterface` 的成员，承载 `boost::function<SOCKET(const IPPortItem& _address)>`|3464|
|[`func_host_filter`](../../../mars/stn/src/shortlink_interface.h#L81)|`std::function<size_t(const std::string& _user_id, std::vector<std::string>& _hostlist, const st`|`ShortLinkInterface` 的成员，承载 `std::function<size_t(const std::string& _user_id, std::vector<std::string>& _hostlist, const st`|3464|
|[`func_add_weak_net_info`](../../../mars/stn/src/shortlink_interface.h#L82)|`std::function<void(bool _connect_timeout, struct tcp_info& _info)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(bool _connect_timeout, struct tcp_info& _info)>`|3464|
|[`func_weak_net_report`](../../../mars/stn/src/shortlink_interface.h#L83)|`std::function<void(bool _timeout, struct tcp_info& _info)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(bool _timeout, struct tcp_info& _info)>`|3464|
|[`on_handshake_ready_`](../../../mars/stn/src/shortlink_interface.h#L85)|`std::function<void(uint32_t _version, mars::stn::TlsHandshakeFrom _from)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(uint32_t _version, mars::stn::TlsHandshakeFrom _from)>`|3464|
|[`fun_anti_avalanche_check_`](../../../mars/stn/src/shortlink_interface.h#L86)|`boost::function<bool(const Task& _task, const void* _buffer, int _len)>`|`ShortLinkInterface` 的成员，承载 `boost::function<bool(const Task& _task, const void* _buffer, int _len)>`|3464|
|[`OnGetInterceptTaskInfo`](../../../mars/stn/src/shortlink_interface.h#L87)|`std::function<bool(const std::string& _name, std::string& _last_data)>`|`ShortLinkInterface` 的成员，承载 `std::function<bool(const std::string& _name, std::string& _last_data)>`|3464|
|[`OnGetStatus`](../../../mars/stn/src/shortlink_interface.h#L88)|`std::function<int()>`|`ShortLinkInterface` 的成员，承载 `std::function<int()>`|3464|
|[`fun_shortlink_response_`](../../../mars/stn/src/shortlink_interface.h#L89)|`boost::function<void(int _status_code)>`|`ShortLinkInterface` 的成员，承载 `boost::function<void(int _status_code)>`|3464|
|[`fun_notify_retry_all_tasks`](../../../mars/stn/src/shortlink_interface.h#L92)|`boost::function< void(ErrCmdType _err_type, int _err_code, int _fail_handle, uint32_t _src_task`|`ShortLinkInterface` 的成员，承载 `boost::function< void(ErrCmdType _err_type, int _err_code, int _fail_handle, uint32_t _src_task`|3464|
|[`fun_notify_network_err_`](../../../mars/stn/src/shortlink_interface.h#L103)|`boost::function<void(int _line, ErrCmdType _err_type, int _err_code, const std::string& _ip, co`|`ShortLinkInterface` 的成员，承载 `boost::function<void(int _line, ErrCmdType _err_type, int _err_code, const std::string& _ip, co`|3464|
|[`OnCgiTaskStatistic`](../../../mars/stn/src/shortlink_interface.h#L105)|`CallBack<boost::function<void(ShortLinkInterface* _worker, unsigned int body_length)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, unsigned int body_length)>>`|3464|
|[`should_intercept_result_`](../../../mars/stn/src/shortlink_interface.h#L107)|`std::function<bool(int _error_code)>`|`ShortLinkInterface` 的成员，承载 `std::function<bool(int _error_code)>`|3464|
|[`OnAddInterceptTask`](../../../mars/stn/src/shortlink_interface.h#L108)|`std::function<void(const std::string& _name, const std::string& _data)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(const std::string& _name, const std::string& _data)>`|3464|
|[`OnSocketPoolReport`](../../../mars/stn/src/shortlink_interface.h#L109)|`std::function<void(bool _is_reused, bool _has_received, bool _is_decode_ok)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(bool _is_reused, bool _has_received, bool _is_decode_ok)>`|3464|
|[`OnSocketPoolTryAddCache`](../../../mars/stn/src/shortlink_interface.h#L110)|`std::function<void(IPPortItem item, ConnectProfile& _conn_profile)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(IPPortItem item, ConnectProfile& _conn_profile)>`|3464|
|[`task_connection_detail_`](../../../mars/stn/src/shortlink_interface.h#L116)|`std::function<void(const int _error_type, const int _error_code, const int _use_ip_index, const`|`ShortLinkInterface` 的成员，承载 `std::function<void(const int _error_type, const int _error_code, const int _use_ip_index, const`|3464|
|[`fun_callback_`](../../../mars/stn/src/shortlink_interface.h#L119)|`boost::function< int(ErrCmdType _err_type, int _err_code, int _fail_handle, const Task& _task,`|`ShortLinkInterface` 的成员，承载 `boost::function< int(ErrCmdType _err_type, int _err_code, int _fail_handle, const Task& _task,`|3464|
|[`on_timeout_or_remote_shutdown_`](../../../mars/stn/src/shortlink_interface.h#L120)|`std::function<void(const TaskProfile& _profile)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(const TaskProfile& _profile)>`|3464|
|[`on_set_use_proxy_`](../../../mars/stn/src/shortlink_interface.h#L122)|`std::function<void(bool _user_proxy)>`|`ShortLinkInterface` 的成员，承载 `std::function<void(bool _user_proxy)>`|3464|
|[`on_reset_fail_count_`](../../../mars/stn/src/shortlink_interface.h#L123)|`std::function<void()>`|`ShortLinkInterface` 的成员，承载 `std::function<void()>`|3464|
|[`on_increase_fail_count_`](../../../mars/stn/src/shortlink_interface.h#L124)|`std::function<void()>`|`ShortLinkInterface` 的成员，承载 `std::function<void()>`|3464|
|[`OnSingleRespHandle`](../../../mars/stn/src/shortlink_interface.h#L132)|`CallBack<boost::function<bool(ShortLinkInterface* _worker, ErrCmdType _err_type, int _err_code,`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<bool(ShortLinkInterface* _worker, ErrCmdType _err_type, int _err_code,`|3464|
|[`OnReq2BufTime`](../../../mars/stn/src/shortlink_interface.h#L134)|`CallBack<boost::function<void(ShortLinkInterface* _worker, uint64_t begin_req2buf_time, uint64_`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, uint64_t begin_req2buf_time, uint64_`|3464|
|[`OnBuf2RespTime`](../../../mars/stn/src/shortlink_interface.h#L137)|`CallBack< boost::function<void(ShortLinkInterface* _worker, uint64_t begin_buf2resp_time, uint6`|`ShortLinkInterface` 的成员，承载 `CallBack< boost::function<void(ShortLinkInterface* _worker, uint64_t begin_buf2resp_time, uint6`|3464|
|[`OnClientSequenceId`](../../../mars/stn/src/shortlink_interface.h#L138)|`CallBack<boost::function<void(ShortLinkInterface* _worker, int client_sequence_id)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, int client_sequence_id)>>`|3464|
|[`OnServerSequenceId`](../../../mars/stn/src/shortlink_interface.h#L139)|`CallBack<boost::function<void(ShortLinkInterface* _worker, int server_sequence_id)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, int server_sequence_id)>>`|3464|
|[`OnRecvDataTime`](../../../mars/stn/src/shortlink_interface.h#L142)|`CallBack< boost::function<void(ShortLinkInterface* _worker, size_t receive_data_size, uint64_t`|`ShortLinkInterface` 的成员，承载 `CallBack< boost::function<void(ShortLinkInterface* _worker, size_t receive_data_size, uint64_t`|3464|
|[`OnUpdateTimeout`](../../../mars/stn/src/shortlink_interface.h#L149)|`CallBack<boost::function<void(ShortLinkInterface* _worker, uint64_t loop_start_task_time, uint6`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, uint64_t loop_start_task_time, uint6`|3464|
|[`OnSetForceNoRetry`](../../../mars/stn/src/shortlink_interface.h#L150)|`CallBack<boost::function<void(ShortLinkInterface* _worker, bool force_no_retry)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, bool force_no_retry)>>`|3464|
|[`OnIncreateRemainRetryCount`](../../../mars/stn/src/shortlink_interface.h#L151)|`CallBack<boost::function<void(ShortLinkInterface* _worker, bool before)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, bool before)>>`|3464|
|[`OnSetLastFailedStatus`](../../../mars/stn/src/shortlink_interface.h#L152)|`CallBack<boost::function<void(ShortLinkInterface* _worker)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker)>>`|3464|
|[`OnUpdateConnectProfile`](../../../mars/stn/src/shortlink_interface.h#L153)|`CallBack<boost::function<void(ShortLinkInterface* worker, ConnectProfile connect_profile)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* worker, ConnectProfile connect_profile)>>`|3464|
|[`OnTotalCheckAuthTime`](../../../mars/stn/src/shortlink_interface.h#L156)|`CallBack<boost::function< void(ShortLinkInterface* _worker, uint64_t begin_check_auth_time, uin`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function< void(ShortLinkInterface* _worker, uint64_t begin_check_auth_time, uin`|3464|
|[`OnMakeSureAuthTime`](../../../mars/stn/src/shortlink_interface.h#L159)|`CallBack<boost::function< void(ShortLinkInterface* _worker, uint64_t begin_make_sure_auth_time,`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function< void(ShortLinkInterface* _worker, uint64_t begin_make_sure_auth_time,`|3464|
|[`OnSetFirstAuthFlag`](../../../mars/stn/src/shortlink_interface.h#L160)|`CallBack<boost::function<void(ShortLinkInterface* _worker, FirstAuthFlag first_auth_flag)>>`|`ShortLinkInterface` 的成员，承载 `CallBack<boost::function<void(ShortLinkInterface* _worker, FirstAuthFlag first_auth_flag)>>`|3464|
|[`auth_mtx`](../../../mars/stn/src/shortlink_interface.h#L162)|`std::mutex`|`ShortLinkInterface` 的成员，承载 `std::mutex`|3464|
|[`auth_cv`](../../../mars/stn/src/shortlink_interface.h#L163)|`std::condition_variable`|`ShortLinkInterface` 的成员，承载 `std::condition_variable`|3464|
|[`is_authed`](../../../mars/stn/src/shortlink_interface.h#L164)|`std::atomic<bool>`|`ShortLinkInterface` 的成员，承载 `std::atomic<bool>`|3464|
|[`on_destroy`](../../../mars/stn/src/shortlink_interface.h#L165)|`std::atomic<bool>`|`ShortLinkInterface` 的成员，承载 `std::atomic<bool>`|3464|

## 3465 · [`mars/stn/src/shortlink_task_manager.cc`](../../../mars/stn/src/shortlink_task_manager.cc) †

信令任务调度。上游：—。下游：`algorithm`、`0015`、`0019`、`0133`、`2726`、`2732`、`2813`、`2844`、`2892`、`2902`、`2990`、`3417`、`3433`、`3451`、`3466`、`3484`、`3494`、`set`。

### [`find_seq`](../../../mars/stn/src/shortlink_task_manager.cc#L724) · struct_specifier

信令任务调度 · `find_seq`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`p_worker`](../../../mars/stn/src/shortlink_task_manager.cc#L736)|`ShortLinkInterface*`|`find_seq` 的成员，承载 `ShortLinkInterface*`|3465|

## 3466 · [`mars/stn/src/shortlink_task_manager.h`](../../../mars/stn/src/shortlink_task_manager.h)

信令任务调度。上游：`3454`、`3465`。下游：`functional`、`list`、`map`、`0501`、`2698`、`2810`、`3463`、`3474`、`3477`、`3488`、`3495`、`stdint.h`。

### [`ShortLinkTaskManager`](../../../mars/stn/src/shortlink_task_manager.h#L52) · class_specifier

信令任务调度 · `ShortLinkTaskManager`；代表操作：`ShortLinkTaskManager`、`~ShortLinkTaskManager`、`StartTask`、`StopTask`、`HasTask`、`ClearTasks`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_callback_`](../../../mars/stn/src/shortlink_task_manager.h#L56)|`boost::function< int(ErrCmdType _err_type, int _err_code, int _fail_handle, const Task& _task,`|`ShortLinkTaskManager` 的成员，承载 `boost::function< int(ErrCmdType _err_type, int _err_code, int _fail_handle, const Task& _task,`|3466|
|[`fun_notify_network_err_`](../../../mars/stn/src/shortlink_task_manager.h#L63)|`boost::function<void(int _line, ErrCmdType _err_type, int _err_code, const std::string& _ip, co`|`ShortLinkTaskManager` 的成员，承载 `boost::function<void(int _line, ErrCmdType _err_type, int _err_code, const std::string& _ip, co`|3466|
|[`fun_anti_avalanche_check_`](../../../mars/stn/src/shortlink_task_manager.h#L64)|`boost::function<bool(const Task& _task, const void* _buffer, int _len)>`|`ShortLinkTaskManager` 的成员，承载 `boost::function<bool(const Task& _task, const void* _buffer, int _len)>`|3466|
|[`fun_shortlink_response_`](../../../mars/stn/src/shortlink_task_manager.h#L65)|`boost::function<void(int _status_code)>`|`ShortLinkTaskManager` 的成员，承载 `boost::function<void(int _status_code)>`|3466|
|[`fun_notify_retry_all_tasks`](../../../mars/stn/src/shortlink_task_manager.h#L68)|`boost::function< void(ErrCmdType _err_type, int _err_code, int _fail_handle, uint32_t _src_task`|`ShortLinkTaskManager` 的成员，承载 `boost::function< void(ErrCmdType _err_type, int _err_code, int _fail_handle, uint32_t _src_task`|3466|
|[`get_real_host_strict_match_`](../../../mars/stn/src/shortlink_task_manager.h#L73)|`std::function<size_t(const std::string& _user_id, std::vector<std::string>& _host_list, const s`|`ShortLinkTaskManager` 的成员，承载 `std::function<size_t(const std::string& _user_id, std::vector<std::string>& _host_list, const s`|3466|
|[`add_weaknet_info_`](../../../mars/stn/src/shortlink_task_manager.h#L75)|`std::function<void(bool _connect_timeout, struct tcp_info& _info)>`|`ShortLinkTaskManager` 的成员，承载 `std::function<void(bool _connect_timeout, struct tcp_info& _info)>`|3466|
|[`get_real_host_`](../../../mars/stn/src/shortlink_task_manager.h#L81)|`std::function<size_t(const std::string& _user_id, std::vector<std::string>& _host_list, bool _s`|`ShortLinkTaskManager` 的成员，承载 `std::function<size_t(const std::string& _user_id, std::vector<std::string>& _host_list, bool _s`|3466|
|[`task_connection_detail_`](../../../mars/stn/src/shortlink_task_manager.h#L87)|`std::function<void(const int _error_type, const int _error_code, const int _use_ip_index, const`|`ShortLinkTaskManager` 的成员，承载 `std::function<void(const int _error_type, const int _error_code, const int _use_ip_index, const`|3466|
|[`choose_protocol_`](../../../mars/stn/src/shortlink_task_manager.h#L89)|`std::function<int(TaskProfile& _profile)>`|`ShortLinkTaskManager` 的成员，承载 `std::function<int(TaskProfile& _profile)>`|3466|
|[`on_timeout_or_remote_shutdown_`](../../../mars/stn/src/shortlink_task_manager.h#L90)|`std::function<void(const TaskProfile& _profile)>`|`ShortLinkTaskManager` 的成员，承载 `std::function<void(const TaskProfile& _profile)>`|3466|
|[`on_handshake_ready_`](../../../mars/stn/src/shortlink_task_manager.h#L91)|`std::function<void(uint32_t _version, mars::stn::TlsHandshakeFrom _from)>`|`ShortLinkTaskManager` 的成员，承载 `std::function<void(uint32_t _version, mars::stn::TlsHandshakeFrom _from)>`|3466|
|[`can_use_tls_`](../../../mars/stn/src/shortlink_task_manager.h#L92)|`std::function<bool(const std::vector<std::string> _host_list)>`|`ShortLinkTaskManager` 的成员，承载 `std::function<bool(const std::vector<std::string> _host_list)>`|3466|
|[`should_intercept_result_`](../../../mars/stn/src/shortlink_task_manager.h#L93)|`std::function<bool(int _error_code)>`|`ShortLinkTaskManager` 的成员，承载 `std::function<bool(int _error_code)>`|3466|
|[`context_`](../../../mars/stn/src/shortlink_task_manager.h#L199)|`boot::Context*`|`ShortLinkTaskManager` 的成员，承载 `boot::Context*`|3466|
|[`asyncreg_`](../../../mars/stn/src/shortlink_task_manager.h#L200)|`comm::MessageQueue::ScopeRegister`|`ShortLinkTaskManager` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3466|
|[`net_source_`](../../../mars/stn/src/shortlink_task_manager.h#L201)|`std::shared_ptr<NetSource>`|`ShortLinkTaskManager` 的成员，承载 `std::shared_ptr<NetSource>`|3466|
|[`lst_cmd_`](../../../mars/stn/src/shortlink_task_manager.h#L203)|`std::list<TaskProfile>`|`ShortLinkTaskManager` 的成员，承载 `std::list<TaskProfile>`|3466|
|[`default_use_proxy_`](../../../mars/stn/src/shortlink_task_manager.h#L205)|`bool`|`ShortLinkTaskManager` 的成员，承载 `bool`|3466|
|[`tasks_continuous_fail_count_`](../../../mars/stn/src/shortlink_task_manager.h#L206)|`unsigned int`|`ShortLinkTaskManager` 的成员，承载 `unsigned int`|3466|
|[`debug_host_`](../../../mars/stn/src/shortlink_task_manager.h#L208)|`std::string`|`ShortLinkTaskManager` 的成员，承载 `std::string`|3466|
|[`wakeup_lock_`](../../../mars/stn/src/shortlink_task_manager.h#L210)|`comm::WakeUpLock*`|`ShortLinkTaskManager` 的成员，承载 `comm::WakeUpLock*`|3466|
|[`socket_pool_`](../../../mars/stn/src/shortlink_task_manager.h#L212)|`SocketPool`|`ShortLinkTaskManager` 的成员，承载 `SocketPool`|3466|
|[`task_intercept_`](../../../mars/stn/src/shortlink_task_manager.h#L213)|`TaskIntercept`|`ShortLinkTaskManager` 的成员，承载 `TaskIntercept`|3466|
|[`already_release_manager_`](../../../mars/stn/src/shortlink_task_manager.h#L214)|`bool`|`ShortLinkTaskManager` 的成员，承载 `bool`|3466|
|[`m_tls_group_name_`](../../../mars/stn/src/shortlink_task_manager.h#L215)|`std::string`|`ShortLinkTaskManager` 的成员，承载 `std::string`|3466|
|[`is_handle_reqresp_buff_in_worker_`](../../../mars/stn/src/shortlink_task_manager.h#L216)|`bool`|`ShortLinkTaskManager` 的成员，承载 `bool`|3466|

## 3468 · [`mars/stn/src/signalling_keeper.h`](../../../mars/stn/src/signalling_keeper.h)

信令任务调度。上游：`3420`、`3445`、`3454`、`3467`、`3491`、`3493`。下游：`0501`、`2810`、`2878`、`3439`。

### [`SignallingKeeper`](../../../mars/stn/src/signalling_keeper.h#L32) · class_specifier

信令任务调度 · `SignallingKeeper`；基类 / 接口：`: comm::IAsyncUdpClientEvent`；代表操作：`SetStrategy`、`SignallingKeeper`、`~SignallingKeeper`、`OnNetWorkDataChanged`、`Keep`、`Stop`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_send_signalling_buffer_`](../../../mars/stn/src/signalling_keeper.h#L51)|`boost::function<unsigned int(const AutoBuffer&, const AutoBuffer&, int)>`|`SignallingKeeper` 的成员，承载 `boost::function<unsigned int(const AutoBuffer&, const AutoBuffer&, int)>`|3468|
|[`msgreg_`](../../../mars/stn/src/signalling_keeper.h#L58)|`comm::MessageQueue::ScopeRegister`|`SignallingKeeper` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3468|
|[`last_touch_time_`](../../../mars/stn/src/signalling_keeper.h#L59)|`uint64_t`|`SignallingKeeper` 的成员，承载 `uint64_t`|3468|
|[`keeping_`](../../../mars/stn/src/signalling_keeper.h#L60)|`bool`|`SignallingKeeper` 的成员，承载 `bool`|3468|
|[`postid_`](../../../mars/stn/src/signalling_keeper.h#L61)|`comm::MessageQueue::MessagePost_t`|`SignallingKeeper` 的成员，承载 `comm::MessageQueue::MessagePost_t`|3468|
|[`ip_`](../../../mars/stn/src/signalling_keeper.h#L63)|`std::string`|`SignallingKeeper` 的成员，承载 `std::string`|3468|
|[`port_`](../../../mars/stn/src/signalling_keeper.h#L64)|`unsigned int`|`SignallingKeeper` 的成员，承载 `unsigned int`|3468|
|[`udp_client_`](../../../mars/stn/src/signalling_keeper.h#L65)|`comm::UdpClient`|`SignallingKeeper` 的成员，承载 `comm::UdpClient`|3468|
|[`use_UDP_`](../../../mars/stn/src/signalling_keeper.h#L66)|`bool`|`SignallingKeeper` 的成员，承载 `bool`|3468|

## 3469 · [`mars/stn/src/simple_ipport_sort.cc`](../../../mars/stn/src/simple_ipport_sort.cc) †

信令任务调度。上游：—。下游：`algorithm`、`deque`、`0015`、`0019`、`0044`、`0133`、`0492`、`2844`、`2849`、`2882`、`2902`、`2990`、`3470`、`math.h`、`unistd.h`。

### [`BanItem`](../../../mars/stn/src/simple_ipport_sort.cc#L90) · struct_specifier

信令任务调度 · `BanItem`；代表操作：`BanItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ip`](../../../mars/stn/src/simple_ipport_sort.cc#L91)|`std::string`|`BanItem` 的成员，承载 `std::string`|3469|
|[`port`](../../../mars/stn/src/simple_ipport_sort.cc#L92)|`uint16_t`|端口|3469|
|[`records`](../../../mars/stn/src/simple_ipport_sort.cc#L93)|`uint8_t`|`BanItem` 的成员，承载 `uint8_t`|3469|
|[`last_fail_time`](../../../mars/stn/src/simple_ipport_sort.cc#L94)|`tickcount_t`|`BanItem` 的成员，承载 `tickcount_t`|3469|
|[`last_suc_time`](../../../mars/stn/src/simple_ipport_sort.cc#L95)|`tickcount_t`|`BanItem` 的成员，承载 `tickcount_t`|3469|

## 3470 · [`mars/stn/src/simple_ipport_sort.h`](../../../mars/stn/src/simple_ipport_sort.h)

信令任务调度。上游：`3457`、`3469`。下游：`deque`、`map`、`2698`、`2892`、`2900`、`2904`、`3488`、`string`、`vector`。

### [`SimpleIPPortSort`](../../../mars/stn/src/simple_ipport_sort.h#L40) · class_specifier

信令任务调度 · `SimpleIPPortSort`；代表操作：`SimpleIPPortSort`、`~SimpleIPPortSort`、`InitHistory2BannedList`、`RemoveBannedList`、`Update`、`SortandFilter`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/src/simple_ipport_sort.h#L78)|`boot::Context*`|`SimpleIPPortSort` 的成员，承载 `boot::Context*`|3470|
|[`hostpath_`](../../../mars/stn/src/simple_ipport_sort.h#L79)|`std::string`|`SimpleIPPortSort` 的成员，承载 `std::string`|3470|
|[`recordsxml_`](../../../mars/stn/src/simple_ipport_sort.h#L80)|`tinyxml2::XMLDocument`|`SimpleIPPortSort` 的成员，承载 `tinyxml2::XMLDocument`|3470|
|[`mutex_`](../../../mars/stn/src/simple_ipport_sort.h#L82)|`comm::Mutex`|`SimpleIPPortSort` 的成员，承载 `comm::Mutex`|3470|
|[`_ban_fail_list_`](../../../mars/stn/src/simple_ipport_sort.h#L83)|`std::vector<BanItem>`|`SimpleIPPortSort` 的成员，承载 `std::vector<BanItem>`|3470|
|[`_server_bans_`](../../../mars/stn/src/simple_ipport_sort.h#L84)|`std::map<std::string, uint64_t>`|`SimpleIPPortSort` 的成员，承载 `std::map<std::string, uint64_t>`|3470|
|[`IPv6_ban_flag_`](../../../mars/stn/src/simple_ipport_sort.h#L86)|`uint8_t`|`SimpleIPPortSort` 的成员，承载 `uint8_t`|3470|
|[`IPv4_ban_flag_`](../../../mars/stn/src/simple_ipport_sort.h#L87)|`uint8_t`|`SimpleIPPortSort` 的成员，承载 `uint8_t`|3470|
|[`ban_v6_`](../../../mars/stn/src/simple_ipport_sort.h#L88)|`bool`|`SimpleIPPortSort` 的成员，承载 `bool`|3470|

## 3472 · [`mars/stn/src/smart_heartbeat.h`](../../../mars/stn/src/smart_heartbeat.h)

信令任务调度。上游：`3420`、`3438`、`3471`。下游：`2698`、`2851`、`2900`、`3417`、`3475`、`string`。

### [`NetHeartbeatInfo`](../../../mars/stn/src/smart_heartbeat.h#L45) · class_specifier

信令任务调度 · `NetHeartbeatInfo`；代表操作：`NetHeartbeatInfo`、`Clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`net_detail_`](../../../mars/stn/src/smart_heartbeat.h#L55)|`std::string`|`NetHeartbeatInfo` 的成员，承载 `std::string`|3472|
|[`net_type_`](../../../mars/stn/src/smart_heartbeat.h#L56)|`int`|`NetHeartbeatInfo` 的成员，承载 `int`|3472|
|[`cur_heart_`](../../../mars/stn/src/smart_heartbeat.h#L58)|`unsigned int`|`NetHeartbeatInfo` 的成员，承载 `unsigned int`|3472|
|[`heart_type_`](../../../mars/stn/src/smart_heartbeat.h#L59)|`TSmartHeartBeatType`|`NetHeartbeatInfo` 的成员，承载 `TSmartHeartBeatType`|3472|
|[`is_stable_`](../../../mars/stn/src/smart_heartbeat.h#L60)|`bool`|`NetHeartbeatInfo` 的成员，承载 `bool`|3472|
|[`last_modify_time_`](../../../mars/stn/src/smart_heartbeat.h#L61)|`time_t`|`NetHeartbeatInfo` 的成员，承载 `time_t`|3472|
|[`fail_heart_count_`](../../../mars/stn/src/smart_heartbeat.h#L63)|`unsigned int`|`NetHeartbeatInfo` 的成员，承载 `unsigned int`|3472|
|[`succ_heart_count_`](../../../mars/stn/src/smart_heartbeat.h#L64)|`unsigned int`|`NetHeartbeatInfo` 的成员，承载 `unsigned int`|3472|
|[`min_heart_fail_count_`](../../../mars/stn/src/smart_heartbeat.h#L65)|`unsigned int`|`NetHeartbeatInfo` 的成员，承载 `unsigned int`|3472|

### [`SmartHeartbeat`](../../../mars/stn/src/smart_heartbeat.h#L70) · class_specifier

信令任务调度 · `SmartHeartbeat`；代表操作：`SmartHeartbeat`、`~SmartHeartbeat`、`OnHeartbeatStart`、`OnLongLinkEstablished`、`OnLongLinkDisconnect`、`OnHeartResult`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`report_smart_heart_`](../../../mars/stn/src/smart_heartbeat.h#L76)|`boost::function<void(mars::boot::Context* _context, TSmartHeartBeatAction _action, const NetHea`|`SmartHeartbeat` 的成员，承载 `boost::function<void(mars::boot::Context* _context, TSmartHeartBeatAction _action, const NetHea`|3472|
|[`context_`](../../../mars/stn/src/smart_heartbeat.h#L103)|`mars::boot::Context*`|`SmartHeartbeat` 的成员，承载 `mars::boot::Context*`|3472|
|[`is_wait_heart_response_`](../../../mars/stn/src/smart_heartbeat.h#L104)|`bool`|`SmartHeartbeat` 的成员，承载 `bool`|3472|
|[`success_heart_count_`](../../../mars/stn/src/smart_heartbeat.h#L106)|`unsigned int`|`SmartHeartbeat` 的成员，承载 `unsigned int`|3472|
|[`last_heart_`](../../../mars/stn/src/smart_heartbeat.h#L108)|`unsigned int`|`SmartHeartbeat` 的成员，承载 `unsigned int`|3472|
|[`pre_heart_`](../../../mars/stn/src/smart_heartbeat.h#L109)|`unsigned int`|`SmartHeartbeat` 的成员，承载 `unsigned int`|3472|
|[`cur_heart_`](../../../mars/stn/src/smart_heartbeat.h#L110)|`unsigned int`|`SmartHeartbeat` 的成员，承载 `unsigned int`|3472|
|[`current_net_heart_info_`](../../../mars/stn/src/smart_heartbeat.h#L111)|`NetHeartbeatInfo`|`SmartHeartbeat` 的成员，承载 `NetHeartbeatInfo`|3472|
|[`ini_`](../../../mars/stn/src/smart_heartbeat.h#L113)|`SpecialINI`|`SmartHeartbeat` 的成员，承载 `SpecialINI`|3472|
|[`doze_mode_count_`](../../../mars/stn/src/smart_heartbeat.h#L115)|`int`|`SmartHeartbeat` 的成员，承载 `int`|3472|
|[`normal_mode_count_`](../../../mars/stn/src/smart_heartbeat.h#L116)|`int`|`SmartHeartbeat` 的成员，承载 `int`|3472|
|[`noop_start_tick_`](../../../mars/stn/src/smart_heartbeat.h#L117)|`tickcount_t`|`SmartHeartbeat` 的成员，承载 `tickcount_t`|3472|
|[`outer_setted_heart_`](../../../mars/stn/src/smart_heartbeat.h#L119)|`int`|`SmartHeartbeat` 的成员，承载 `int`|3472|

## 3473 · [`mars/stn/src/socket_operator.h`](../../../mars/stn/src/socket_operator.h)

信令任务调度。上游：`3463`、`3480`。下游：`2732`、`2741`、`2864`、`2882`、`memory`、`string`、`vector`。

### [`SocketProfile`](../../../mars/stn/src/socket_operator.h#L22) · struct_specifier

信令任务调度 · `SocketProfile`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rtt`](../../../mars/stn/src/socket_operator.h#L23)|`uint32_t`|`SocketProfile` 的成员，承载 `uint32_t`|3473|
|[`index`](../../../mars/stn/src/socket_operator.h#L24)|`int`|`SocketProfile` 的成员，承载 `int`|3473|
|[`errorCode`](../../../mars/stn/src/socket_operator.h#L25)|`int`|`SocketProfile` 的成员，承载 `int`|3473|
|[`totalCost`](../../../mars/stn/src/socket_operator.h#L26)|`uint32_t`|`SocketProfile` 的成员，承载 `uint32_t`|3473|
|[`is0rtt`](../../../mars/stn/src/socket_operator.h#L27)|`int`|`SocketProfile` 的成员，承载 `int`|3473|

### [`OPBreaker`](../../../mars/stn/src/socket_operator.h#L30) · class_specifier

信令任务调度 · `OPBreaker`；代表操作：`~OPBreaker`、`IsBreak`、`Break`。

### [`SocketOperator`](../../../mars/stn/src/socket_operator.h#L38) · class_specifier

信令任务调度 · `SocketOperator`；代表操作：`SocketOperator`、`~SocketOperator`、`Connect`、`Send`、`Recv`、`Close`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`profile_`](../../../mars/stn/src/socket_operator.h#L74)|`SocketProfile`|`SocketOperator` 的成员，承载 `SocketProfile`|3473|
|[`breaker_`](../../../mars/stn/src/socket_operator.h#L75)|`std::unique_ptr<OPBreaker>`|`SocketOperator` 的成员，承载 `std::unique_ptr<OPBreaker>`|3473|

## 3474 · [`mars/stn/src/socket_pool.h`](../../../mars/stn/src/socket_pool.h)

信令任务调度。上游：`3462`、`3466`。下游：`list`、`2882`、`2892`、`2893`、`2900`、`2990`、`3488`。

### [`CacheSocketItem`](../../../mars/stn/src/socket_pool.h#L37) · class_specifier

信令任务调度 · `CacheSocketItem`；代表操作：`CacheSocketItem`、`IsSame`、`HasTimeout`、`CloseSocket`、`IsSubStream`、`CreateStream`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`address_info`](../../../mars/stn/src/socket_pool.h#L86)|`IPPortItem`|`CacheSocketItem` 的成员，承载 `IPPortItem`|3474|
|[`start_tick`](../../../mars/stn/src/socket_pool.h#L87)|`tickcount_t`|`CacheSocketItem` 的成员，承载 `tickcount_t`|3474|
|[`socket_fd`](../../../mars/stn/src/socket_pool.h#L88)|`SOCKET`|`CacheSocketItem` 的成员，承载 `SOCKET`|3474|
|[`timeout`](../../../mars/stn/src/socket_pool.h#L89)|`uint32_t`|超时配置|3474|

### [`SocketPool`](../../../mars/stn/src/socket_pool.h#L95) · class_specifier

信令任务调度 · `SocketPool`；代表操作：`SocketPool`、`~SocketPool`、`GetSocket`、`AddCache`、`CleanTimeout`、`Clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DEFAULT_MAX_KEEPALIVE_TIME`](../../../mars/stn/src/socket_pool.h#L97)|`int`|`SocketPool` 的成员，承载 `int`|3474|
|[`mutex_`](../../../mars/stn/src/socket_pool.h#L251)|`comm::Mutex`|`SocketPool` 的成员，承载 `comm::Mutex`|3474|
|[`use_cache_`](../../../mars/stn/src/socket_pool.h#L252)|`bool`|`SocketPool` 的成员，承载 `bool`|3474|
|[`socket_pool_`](../../../mars/stn/src/socket_pool.h#L253)|`std::list<CacheSocketItem>`|`SocketPool` 的成员，承载 `std::list<CacheSocketItem>`|3474|
|[`is_baned_`](../../../mars/stn/src/socket_pool.h#L254)|`bool`|`SocketPool` 的成员，承载 `bool`|3474|
|[`ban_start_tick_`](../../../mars/stn/src/socket_pool.h#L255)|`tickcount_t`|`SocketPool` 的成员，承载 `tickcount_t`|3474|

## 3475 · [`mars/stn/src/special_ini.h`](../../../mars/stn/src/special_ini.h)

信令任务调度。上游：`3472`。下游：`2786`、`2886`、`2990`、`3180`。

### [`SpecialINI`](../../../mars/stn/src/special_ini.h#L32) · class_specifier

信令任务调度 · `SpecialINI`；基类 / 接口：`: public INI`；代表操作：`SpecialINI`、`Create`、`Select`。

## 3477 · [`mars/stn/src/task_intercept.h`](../../../mars/stn/src/task_intercept.h)

信令任务调度。上游：`3449`、`3466`、`3476`。下游：`map`、`string`。

### [`TaskInterceptInfo`](../../../mars/stn/src/task_intercept.h#L7) · struct_specifier

信令任务调度 · `TaskInterceptInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/stn/src/task_intercept.h#L8)|`std::string`|名称|3477|
|[`intercept_time`](../../../mars/stn/src/task_intercept.h#L9)|`uint64_t`|`TaskInterceptInfo` 的成员，承载 `uint64_t`|3477|
|[`data`](../../../mars/stn/src/task_intercept.h#L10)|`std::string`|数据|3477|

### [`TaskIntercept`](../../../mars/stn/src/task_intercept.h#L13) · class_specifier

信令任务调度 · `TaskIntercept`；代表操作：`TaskIntercept`、`~TaskIntercept`、`AddInterceptTask`、`GetInterceptTaskInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`intercept_tasks_`](../../../mars/stn/src/task_intercept.h#L23)|`std::map<std::string, TaskInterceptInfo>`|`TaskIntercept` 的成员，承载 `std::map<std::string, TaskInterceptInfo>`|3477|

## 3479 · [`mars/stn/src/tcp_socket_operator.cc`](../../../mars/stn/src/tcp_socket_operator.cc)

信令任务调度。上游：—。下游：`2853`、`2882`、`2990`、`3417`、`3480`、`memory`。

### [`TcpBreaker`](../../../mars/stn/src/tcp_socket_operator.cc#L34) · class_specifier

信令任务调度 · `TcpBreaker`；基类 / 接口：`: public OPBreaker`；代表操作：`TcpBreaker`、`IsBreak`、`Break`。

## 3480 · [`mars/stn/src/tcp_socket_operator.h`](../../../mars/stn/src/tcp_socket_operator.h)

信令任务调度。上游：`3462`、`3479`。下游：`2855`、`2865`、`3473`、`3488`、`memory`。

### [`TcpSocketOperator`](../../../mars/stn/src/tcp_socket_operator.h#L18) · class_specifier

信令任务调度 · `TcpSocketOperator`；基类 / 接口：`: public SocketOperator`；代表操作：`TcpSocketOperator`、`~TcpSocketOperator`、`Connect`、`Close`、`GetCloseFunction`、`GetCreateStreamFunc`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`observer_`](../../../mars/stn/src/tcp_socket_operator.h#L64)|`std::shared_ptr<comm::MComplexConnect>`|`TcpSocketOperator` 的成员，承载 `std::shared_ptr<comm::MComplexConnect>`|3480|
|[`sBreaker_`](../../../mars/stn/src/tcp_socket_operator.h#L65)|`comm::SocketBreaker`|`TcpSocketOperator` 的成员，承载 `comm::SocketBreaker`|3480|
|[`v4_timeout_`](../../../mars/stn/src/tcp_socket_operator.h#L66)|`uint32_t`|`TcpSocketOperator` 的成员，承载 `uint32_t`|3480|
|[`v6_timeout_`](../../../mars/stn/src/tcp_socket_operator.h#L67)|`uint32_t`|`TcpSocketOperator` 的成员，承载 `uint32_t`|3480|

## 3482 · [`mars/stn/src/timing_sync.h`](../../../mars/stn/src/timing_sync.h)

信令任务调度。上游：`3454`、`3481`。下游：`0029`、`0501`、`2220`、`2698`、`2712`、`2893`、`3439`。

### [`TimingSync`](../../../mars/stn/src/timing_sync.h#L36) · class_specifier

信令任务调度 · `TimingSync`；代表操作：`TimingSync`、`~TimingSync`、`OnLongLinkStatuChanged`、`OnActiveChanged`、`OnNetworkChange`、`__OnAlarm`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/src/timing_sync.h#L49)|`boot::Context*`|`TimingSync` 的成员，承载 `boot::Context*`|3482|
|[`alarm_`](../../../mars/stn/src/timing_sync.h#L50)|`comm::Alarm`|`TimingSync` 的成员，承载 `comm::Alarm`|3482|
|[`timing_sync_active_connection_`](../../../mars/stn/src/timing_sync.h#L53)|`boost::signals2::scoped_connection`|`TimingSync` 的成员，承载 `boost::signals2::scoped_connection`|3482|

## 3484 · [`mars/stn/src/weak_network_logic.h`](../../../mars/stn/src/weak_network_logic.h)

信令任务调度。上游：`3457`、`3462`、`3465`、`3483`。下游：`0029`、`2851`、`2900`、`3495`。

### [`WeakNetworkLogic`](../../../mars/stn/src/weak_network_logic.h#L31) · class_specifier

信令任务调度 · `WeakNetworkLogic`；代表操作：`IsCurrentNetworkWeak`、`OnConnectEvent`、`OnPkgEvent`、`OnTaskEvent`、`IsLastValidConnectFail`、`WeakNetworkLogic`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`report_weak_logic_`](../../../mars/stn/src/weak_network_logic.h#L34)|`boost::function<void(int _key, int _value, bool _is_important)>`|`WeakNetworkLogic` 的成员，承载 `boost::function<void(int _key, int _value, bool _is_important)>`|3484|
|[`first_mark_tick_`](../../../mars/stn/src/weak_network_logic.h#L52)|`tickcount_t`|`WeakNetworkLogic` 的成员，承载 `tickcount_t`|3484|
|[`last_mark_tick_`](../../../mars/stn/src/weak_network_logic.h#L53)|`tickcount_t`|`WeakNetworkLogic` 的成员，承载 `tickcount_t`|3484|
|[`is_curr_weak_`](../../../mars/stn/src/weak_network_logic.h#L54)|`bool`|`WeakNetworkLogic` 的成员，承载 `bool`|3484|
|[`connect_after_weak_`](../../../mars/stn/src/weak_network_logic.h#L55)|`unsigned int`|`WeakNetworkLogic` 的成员，承载 `unsigned int`|3484|
|[`last_connect_fail_tick_`](../../../mars/stn/src/weak_network_logic.h#L56)|`tickcount_t`|`WeakNetworkLogic` 的成员，承载 `tickcount_t`|3484|
|[`last_connect_suc_tick_`](../../../mars/stn/src/weak_network_logic.h#L57)|`tickcount_t`|`WeakNetworkLogic` 的成员，承载 `tickcount_t`|3484|
|[`cgi_fail_num_`](../../../mars/stn/src/weak_network_logic.h#L58)|`uint32_t`|`WeakNetworkLogic` 的成员，承载 `uint32_t`|3484|

## 3485 · [`mars/stn/src/zombie_task_manager.cc`](../../../mars/stn/src/zombie_task_manager.cc) †

信令任务调度。上游：—。下游：`0133`、`2810`、`2902`、`2990`、`3486`。

### [`ZombieTask`](../../../mars/stn/src/zombie_task_manager.cc#L34) · struct_specifier

信令任务调度 · `ZombieTask`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`task`](../../../mars/stn/src/zombie_task_manager.cc#L35)|`Task`|`ZombieTask` 的成员，承载 `Task`|3485|
|[`save_time`](../../../mars/stn/src/zombie_task_manager.cc#L36)|`uint64_t`|`ZombieTask` 的成员，承载 `uint64_t`|3485|

## 3486 · [`mars/stn/src/zombie_task_manager.h`](../../../mars/stn/src/zombie_task_manager.h)

信令任务调度。上游：`3454`、`3485`。下游：`list`、`0501`、`2810`、`3488`、`stdint.h`。

### [`ZombieTaskManager`](../../../mars/stn/src/zombie_task_manager.h#L38) · class_specifier

信令任务调度 · `ZombieTaskManager`；代表操作：`ZombieTaskManager`、`~ZombieTaskManager`、`SaveTask`、`StopTask`、`HasTask`、`ClearTasks`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_start_task_`](../../../mars/stn/src/zombie_task_manager.h#L40)|`boost::function<void(const Task& _task)>`|`ZombieTaskManager` 的成员，承载 `boost::function<void(const Task& _task)>`|3486|
|[`fun_callback_`](../../../mars/stn/src/zombie_task_manager.h#L43)|`boost::function< int(ErrCmdType _errtype, int _errcode, int _fail_handle, const Task& _task, un`|`ZombieTaskManager` 的成员，承载 `boost::function< int(ErrCmdType _errtype, int _errcode, int _fail_handle, const Task& _task, un`|3486|
|[`asyncreg_`](../../../mars/stn/src/zombie_task_manager.h#L65)|`comm::MessageQueue::ScopeRegister`|`ZombieTaskManager` 的成员，承载 `comm::MessageQueue::ScopeRegister`|3486|
|[`lsttask_`](../../../mars/stn/src/zombie_task_manager.h#L66)|`std::list<ZombieTask>`|`ZombieTaskManager` 的成员，承载 `std::list<ZombieTask>`|3486|
|[`net_core_last_start_task_time_`](../../../mars/stn/src/zombie_task_manager.h#L67)|`uint64_t`|`ZombieTaskManager` 的成员，承载 `uint64_t`|3486|

## 3488 · [`mars/stn/stn.h`](../../../mars/stn/stn.h)

信令任务调度。上游：`3072`、`3418`、`3419`、`3423`、`3424`、`3425`、`3430`、`3434`、`3436`、`3439`、`3442`、`3445`、`3446`、`3449`、`3451`、`3452`、`3454`、`3455`、`3456`、`3458`、`3463`、`3464`、`3466`、`3470`、`3474`、`3480`、`3481`、`3486`、`3487`、`3490`、`3492`、`3493`、`3494`、`3495`、`4137`、`4142`、`4218`、`4222`、`4799`、`4804`。下游：`functional`、`map`、`2732`、`stdint.h`、`string`、`vector`。

### [`Task`](../../../mars/stn/stn.h#L60) · struct_specifier

信令任务调度 · `Task`；代表操作：`Task`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kChannelShort`](../../../mars/stn/stn.h#L63)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelLong`](../../../mars/stn/stn.h#L64)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelBoth`](../../../mars/stn/stn.h#L65)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelMinorLong`](../../../mars/stn/stn.h#L66)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelNormal`](../../../mars/stn/stn.h#L67)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelAll`](../../../mars/stn/stn.h#L68)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelNormalStrategy`](../../../mars/stn/stn.h#L70)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelFastStrategy`](../../../mars/stn/stn.h#L71)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kChannelDisasterRecoveryStategy`](../../../mars/stn/stn.h#L72)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTransportProtocolDefault`](../../../mars/stn/stn.h#L74)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTransportProtocolTCP`](../../../mars/stn/stn.h#L75)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTransportProtocolQUIC`](../../../mars/stn/stn.h#L76)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTransportProtocolMixed`](../../../mars/stn/stn.h#L77)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriorityHighest`](../../../mars/stn/stn.h#L79)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriority0`](../../../mars/stn/stn.h#L80)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriority1`](../../../mars/stn/stn.h#L81)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriority2`](../../../mars/stn/stn.h#L82)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriority3`](../../../mars/stn/stn.h#L83)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriorityNormal`](../../../mars/stn/stn.h#L84)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriority4`](../../../mars/stn/stn.h#L85)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriority5`](../../../mars/stn/stn.h#L86)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kTaskPriorityLowest`](../../../mars/stn/stn.h#L87)|`int`|`Task` 的成员，承载 `int`|3488|
|[`kInvalidTaskID`](../../../mars/stn/stn.h#L89)|`uint32_t`|`Task` 的成员，承载 `uint32_t`|3488|
|[`kNoopTaskID`](../../../mars/stn/stn.h#L90)|`uint32_t`|`Task` 的成员，承载 `uint32_t`|3488|
|[`kLongLinkIdentifyCheckerTaskID`](../../../mars/stn/stn.h#L91)|`uint32_t`|`Task` 的成员，承载 `uint32_t`|3488|
|[`kSignallingKeeperTaskID`](../../../mars/stn/stn.h#L92)|`uint32_t`|`Task` 的成员，承载 `uint32_t`|3488|
|[`kMinorLonglinkCmdMask`](../../../mars/stn/stn.h#L93)|`uint32_t`|`Task` 的成员，承载 `uint32_t`|3488|
|[`taskid`](../../../mars/stn/stn.h#L99)|`uint32_t`|任务编号|3488|
|[`cmdid`](../../../mars/stn/stn.h#L100)|`uint32_t`|命令号|3488|
|[`channel_id`](../../../mars/stn/stn.h#L101)|`uint64_t`|`Task` 的成员，承载 `uint64_t`|3488|
|[`channel_select`](../../../mars/stn/stn.h#L102)|`int32_t`|通道选择|3488|
|[`transport_protocol`](../../../mars/stn/stn.h#L103)|`int32_t`|`Task` 的成员，承载 `int32_t`|3488|
|[`cgi`](../../../mars/stn/stn.h#L104)|`std::string`|请求路径|3488|
|[`send_only`](../../../mars/stn/stn.h#L107)|`bool`|`Task` 的成员，承载 `bool`|3488|
|[`need_authed`](../../../mars/stn/stn.h#L108)|`bool`|`Task` 的成员，承载 `bool`|3488|
|[`limit_flow`](../../../mars/stn/stn.h#L109)|`bool`|`Task` 的成员，承载 `bool`|3488|
|[`limit_frequency`](../../../mars/stn/stn.h#L110)|`bool`|`Task` 的成员，承载 `bool`|3488|
|[`network_status_sensitive`](../../../mars/stn/stn.h#L112)|`bool`|`Task` 的成员，承载 `bool`|3488|
|[`channel_strategy`](../../../mars/stn/stn.h#L113)|`int32_t`|`Task` 的成员，承载 `int32_t`|3488|
|[`priority`](../../../mars/stn/stn.h#L114)|`int32_t`|`Task` 的成员，承载 `int32_t`|3488|
|[`retry_count`](../../../mars/stn/stn.h#L116)|`int32_t`|重试次数配置|3488|
|[`server_process_cost`](../../../mars/stn/stn.h#L117)|`int32_t`|`Task` 的成员，承载 `int32_t`|3488|
|[`total_timeout`](../../../mars/stn/stn.h#L118)|`int32_t`|`Task` 的成员，承载 `int32_t`|3488|
|[`long_polling`](../../../mars/stn/stn.h#L119)|`bool`|`Task` 的成员，承载 `bool`|3488|
|[`long_polling_timeout`](../../../mars/stn/stn.h#L120)|`int32_t`|`Task` 的成员，承载 `int32_t`|3488|
|[`user_context`](../../../mars/stn/stn.h#L122)|`void*`|`Task` 的成员，承载 `void*`|3488|
|[`report_arg`](../../../mars/stn/stn.h#L123)|`std::string`|`Task` 的成员，承载 `std::string`|3488|
|[`channel_name`](../../../mars/stn/stn.h#L124)|`std::string`|`Task` 的成员，承载 `std::string`|3488|
|[`group_name`](../../../mars/stn/stn.h#L125)|`std::string`|`Task` 的成员，承载 `std::string`|3488|
|[`user_id`](../../../mars/stn/stn.h#L126)|`std::string`|`Task` 的成员，承载 `std::string`|3488|
|[`protocol`](../../../mars/stn/stn.h#L127)|`int`|`Task` 的成员，承载 `int`|3488|
|[`headers`](../../../mars/stn/stn.h#L129)|`std::map<std::string, std::string>`|`Task` 的成员，承载 `std::map<std::string, std::string>`|3488|
|[`shortlink_host_list`](../../../mars/stn/stn.h#L130)|`std::vector<std::string>`|`Task` 的成员，承载 `std::vector<std::string>`|3488|
|[`shortlink_fallback_hostlist`](../../../mars/stn/stn.h#L131)|`std::vector<std::string>`|`Task` 的成员，承载 `std::vector<std::string>`|3488|
|[`longlink_host_list`](../../../mars/stn/stn.h#L132)|`std::vector<std::string>`|`Task` 的成员，承载 `std::vector<std::string>`|3488|
|[`minorlong_host_list`](../../../mars/stn/stn.h#L133)|`std::vector<std::string>`|`Task` 的成员，承载 `std::vector<std::string>`|3488|
|[`quic_host_list`](../../../mars/stn/stn.h#L134)|`std::vector<std::string>`|`Task` 的成员，承载 `std::vector<std::string>`|3488|
|[`max_minorlinks`](../../../mars/stn/stn.h#L135)|`int32_t`|`Task` 的成员，承载 `int32_t`|3488|
|[`function`](../../../mars/stn/stn.h#L137)|`std::string`|`Task` 的成员，承载 `std::string`|3488|
|[`cgi_prefix`](../../../mars/stn/stn.h#L138)|`std::string`|`Task` 的成员，承载 `std::string`|3488|
|[`redirect_type`](../../../mars/stn/stn.h#L139)|`HostRedirectType`|`Task` 的成员，承载 `HostRedirectType`|3488|
|[`client_sequence_id`](../../../mars/stn/stn.h#L140)|`unsigned short`|`Task` 的成员，承载 `unsigned short`|3488|
|[`server_sequence_id`](../../../mars/stn/stn.h#L141)|`unsigned short`|`Task` 的成员，承载 `unsigned short`|3488|
|[`need_realtime_netinfo`](../../../mars/stn/stn.h#L142)|`bool`|`Task` 的成员，承载 `bool`|3488|
|[`extra_info`](../../../mars/stn/stn.h#L145)|`std::map<std::string, std::string>`|`Task` 的成员，承载 `std::map<std::string, std::string>`|3488|

### [`CgiProfile`](../../../mars/stn/stn.h#L148) · struct_specifier

信令任务调度 · `CgiProfile`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start_time`](../../../mars/stn/stn.h#L150)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`start_connect_time`](../../../mars/stn/stn.h#L151)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`connect_successful_time`](../../../mars/stn/stn.h#L152)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`start_tls_handshake_time`](../../../mars/stn/stn.h#L153)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`tls_handshake_successful_time`](../../../mars/stn/stn.h#L154)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`start_send_packet_time`](../../../mars/stn/stn.h#L155)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`send_packet_finished_time`](../../../mars/stn/stn.h#L156)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`start_read_packet_time`](../../../mars/stn/stn.h#L157)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`read_packet_finished_time`](../../../mars/stn/stn.h#L158)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`start_encode_packet_time`](../../../mars/stn/stn.h#L159)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`encode_packet_finished_time`](../../../mars/stn/stn.h#L160)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`start_decode_packet_time`](../../../mars/stn/stn.h#L161)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`decode_packet_finished_time`](../../../mars/stn/stn.h#L162)|`uint64_t`|`CgiProfile` 的成员，承载 `uint64_t`|3488|
|[`channel_type`](../../../mars/stn/stn.h#L164)|`int`|`CgiProfile` 的成员，承载 `int`|3488|
|[`transport_protocol`](../../../mars/stn/stn.h#L165)|`int`|`CgiProfile` 的成员，承载 `int`|3488|
|[`rtt`](../../../mars/stn/stn.h#L166)|`int`|`CgiProfile` 的成员，承载 `int`|3488|
|[`nettype`](../../../mars/stn/stn.h#L167)|`std::string`|`CgiProfile` 的成员，承载 `std::string`|3488|

### [`ConnectCtrl`](../../../mars/stn/stn.h#L170) · struct_specifier

信令任务调度 · `ConnectCtrl`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`from_source`](../../../mars/stn/stn.h#L171)|`int`|`ConnectCtrl` 的成员，承载 `int`|3488|
|[`interval_ms`](../../../mars/stn/stn.h#L172)|`unsigned`|`ConnectCtrl` 的成员，承载 `unsigned`|3488|
|[`ipv4_timeout_ms`](../../../mars/stn/stn.h#L173)|`unsigned`|`ConnectCtrl` 的成员，承载 `unsigned`|3488|
|[`ipv6_timeout_ms`](../../../mars/stn/stn.h#L174)|`unsigned`|`ConnectCtrl` 的成员，承载 `unsigned`|3488|
|[`maxconn`](../../../mars/stn/stn.h#L175)|`unsigned`|`ConnectCtrl` 的成员，承载 `unsigned`|3488|
|[`ipv4_zerortt_check_ms`](../../../mars/stn/stn.h#L176)|`unsigned`|`ConnectCtrl` 的成员，承载 `unsigned`|3488|
|[`ipv6_zerortt_check_ms`](../../../mars/stn/stn.h#L177)|`unsigned`|`ConnectCtrl` 的成员，承载 `unsigned`|3488|

### [`ConnectPorts`](../../../mars/stn/stn.h#L179) · struct_specifier

信令任务调度 · `ConnectPorts`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`from_source`](../../../mars/stn/stn.h#L180)|`int`|`ConnectPorts` 的成员，承载 `int`|3488|
|[`ports`](../../../mars/stn/stn.h#L181)|`std::vector<uint16_t>`|`ConnectPorts` 的成员，承载 `std::vector<uint16_t>`|3488|

### [`LonglinkConfig`](../../../mars/stn/stn.h#L184) · struct_specifier

信令任务调度 · `LonglinkConfig`；代表操作：`LonglinkConfig`、`IsMain`、`(*dns_func)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/stn/stn.h#L198)|`std::string`|名称|3488|
|[`host_list`](../../../mars/stn/stn.h#L199)|`std::vector<std::string>`|`LonglinkConfig` 的成员，承载 `std::vector<std::string>`|3488|
|[`is_keep_alive`](../../../mars/stn/stn.h#L200)|`bool`|`LonglinkConfig` 的成员，承载 `bool`|3488|
|[`group`](../../../mars/stn/stn.h#L201)|`std::string`|`LonglinkConfig` 的成员，承载 `std::string`|3488|
|[`longlink_encoder`](../../../mars/stn/stn.h#L202)|`LongLinkEncoder*`|`LonglinkConfig` 的成员，承载 `LongLinkEncoder*`|3488|
|[`isMain`](../../../mars/stn/stn.h#L203)|`bool`|`LonglinkConfig` 的成员，承载 `bool`|3488|
|[`link_type`](../../../mars/stn/stn.h#L204)|`int`|`LonglinkConfig` 的成员，承载 `int`|3488|
|[`packer_encoder_version`](../../../mars/stn/stn.h#L205)|`int`|`LonglinkConfig` 的成员，承载 `int`|3488|
|[`packer_encoder_name`](../../../mars/stn/stn.h#L206)|`std::string`|`LonglinkConfig` 的成员，承载 `std::string`|3488|
|[`need_tls`](../../../mars/stn/stn.h#L210)|`bool`|`LonglinkConfig` 的成员，承载 `bool`|3488|

### [`QuicParameters`](../../../mars/stn/stn.h#L213) · struct_specifier

信令任务调度 · `QuicParameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`enable_0rtt`](../../../mars/stn/stn.h#L214)|`bool`|`QuicParameters` 的成员，承载 `bool`|3488|
|[`alpn`](../../../mars/stn/stn.h#L215)|`std::string`|`QuicParameters` 的成员，承载 `std::string`|3488|
|[`hostname`](../../../mars/stn/stn.h#L216)|`std::string`|`QuicParameters` 的成员，承载 `std::string`|3488|
|[`conn_timeout_ms`](../../../mars/stn/stn.h#L217)|`unsigned`|`QuicParameters` 的成员，承载 `unsigned`|3488|

### [`ShortlinkConfig`](../../../mars/stn/stn.h#L219) · struct_specifier

信令任务调度 · `ShortlinkConfig`；代表操作：`ShortlinkConfig`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`use_proxy`](../../../mars/stn/stn.h#L224)|`bool`|`ShortlinkConfig` 的成员，承载 `bool`|3488|
|[`use_tls`](../../../mars/stn/stn.h#L225)|`bool`|`ShortlinkConfig` 的成员，承载 `bool`|3488|
|[`use_quic`](../../../mars/stn/stn.h#L226)|`bool`|`ShortlinkConfig` 的成员，承载 `bool`|3488|
|[`quic`](../../../mars/stn/stn.h#L227)|`QuicParameters`|`ShortlinkConfig` 的成员，承载 `QuicParameters`|3488|
|[`tls_group`](../../../mars/stn/stn.h#L228)|`std::string`|`ShortlinkConfig` 的成员，承载 `std::string`|3488|

### [`LongLinkErrCode`](../../../mars/stn/stn.h#L353) · class_specifier

信令任务调度 · `LongLinkErrCode`；代表操作：—。

### [`IPPortItem`](../../../mars/stn/stn.h#L403) · struct_specifier

信令任务调度 · `IPPortItem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`str_ip`](../../../mars/stn/stn.h#L404)|`std::string`|`IPPortItem` 的成员，承载 `std::string`|3488|
|[`port`](../../../mars/stn/stn.h#L405)|`uint16_t`|端口|3488|
|[`source_type`](../../../mars/stn/stn.h#L406)|`IPSourceType`|`IPPortItem` 的成员，承载 `IPSourceType`|3488|
|[`str_host`](../../../mars/stn/stn.h#L407)|`std::string`|`IPPortItem` 的成员，承载 `std::string`|3488|
|[`transport_protocol`](../../../mars/stn/stn.h#L408)|`int`|`IPPortItem` 的成员，承载 `int`|3488|
|[`from_source`](../../../mars/stn/stn.h#L409)|`unsigned`|`IPPortItem` 的成员，承载 `unsigned`|3488|

### [`Callback`](../../../mars/stn/stn.h#L465) · class_specifier

信令任务调度 · `Callback`；代表操作：`~Callback`、`MakesureAuthed`、`TrafficData`、`OnNewDns`、`OnPush`、`Req2Buf`。

## 3490 · [`mars/stn/stn_callback_bridge.h`](../../../mars/stn/stn_callback_bridge.h) †

信令任务调度。上游：`3489`、`3491`、`3493`。下游：`2732`、`3488`、`3495`、`string`。

### [`StnCallbackBridge`](../../../mars/stn/stn_callback_bridge.h#L25) · class_specifier

信令任务调度 · `StnCallbackBridge`；代表操作：`StnCallbackBridge`、`~StnCallbackBridge`、`SetCallback`、`MakesureAuthed`、`TrafficData`、`OnNewDns`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sg_callback`](../../../mars/stn/stn_callback_bridge.h#L98)|`Callback*`|`StnCallbackBridge` 的成员，承载 `Callback*`|3490|

## 3494 · [`mars/stn/stn_manager.h`](../../../mars/stn/stn_manager.h) †

信令任务调度。上游：`3420`、`3424`、`3430`、`3438`、`3442`、`3448`、`3452`、`3454`、`3456`、`3462`、`3465`、`3481`、`3491`、`3493`。下游：`2696`、`2698`、`3488`、`memory`。

### [`StnManager`](../../../mars/stn/stn_manager.h#L26) · class_specifier

信令任务调度 · `StnManager`；基类 / 接口：`: public mars::boot::BaseManager`；代表操作：`StnManager`、`~StnManager`、`GetName`、`OnInitConfigBeforeOnCreate`、`OnInitConfigBeforeOnCreateV2`、`OnCreate`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context_`](../../../mars/stn/stn_manager.h#L33)|`mars::boot::Context*`|`StnManager` 的成员，承载 `mars::boot::Context*`|3494|
|[`GetStnCallbackBridge`](../../../mars/stn/stn_manager.h#L52)|`StnCallbackBridge*`|`StnManager` 的成员，承载 `StnCallbackBridge*`|3494|
|[`ReportDnsProfileFunc`](../../../mars/stn/stn_manager.h#L141)|`std::function<void(const ::mars::stn::DnsProfile& _dns_profile)>`|`StnManager` 的成员，承载 `std::function<void(const ::mars::stn::DnsProfile& _dns_profile)>`|3494|
|[`callback_`](../../../mars/stn/stn_manager.h#L249)|`Callback*`|`StnManager` 的成员，承载 `Callback*`|3494|
|[`callback_bridge_`](../../../mars/stn/stn_manager.h#L250)|`StnCallbackBridge*`|`StnManager` 的成员，承载 `StnCallbackBridge*`|3494|
|[`net_core_`](../../../mars/stn/stn_manager.h#L251)|`std::shared_ptr<NetCore>`|`StnManager` 的成员，承载 `std::shared_ptr<NetCore>`|3494|
|[`packer_encoder_version_`](../../../mars/stn/stn_manager.h#L252)|`int`|`StnManager` 的成员，承载 `int`|3494|
|[`packer_encoder_name_`](../../../mars/stn/stn_manager.h#L253)|`std::string`|`StnManager` 的成员，承载 `std::string`|3494|
|[`empty_longlink_hosts`](../../../mars/stn/stn_manager.h#L254)|`std::vector<std::string>`|`StnManager` 的成员，承载 `std::vector<std::string>`|3494|
|[`default_longlink_encoder`](../../../mars/stn/stn_manager.h#L255)|`LongLinkEncoder*`|`StnManager` 的成员，承载 `LongLinkEncoder*`|3494|
|[`default_tls_group_name`](../../../mars/stn/stn_manager.h#L256)|`std::string`|`StnManager` 的成员，承载 `std::string`|3494|

## 3495 · [`mars/stn/task_profile.h`](../../../mars/stn/task_profile.h) †

信令任务调度。上游：`3419`、`3421`、`3422`、`3439`、`3448`、`3454`、`3463`、`3464`、`3466`、`3478`、`3484`、`3490`。下游：`list`、`2741`、`2882`、`2902`、`3417`、`3488`、`memory`。

### [`ProfileExtension`](../../../mars/stn/task_profile.h#L36) · struct_specifier

信令任务调度 · `ProfileExtension`；代表操作：`ProfileExtension`、`~ProfileExtension`、`Reset`。

### [`NoopProfile`](../../../mars/stn/task_profile.h#L46) · struct_specifier

信令任务调度 · `NoopProfile`；代表操作：`NoopProfile`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`success`](../../../mars/stn/task_profile.h#L59)|`bool`|`NoopProfile` 的成员，承载 `bool`|3495|
|[`noop_internal`](../../../mars/stn/task_profile.h#L60)|`uint64_t`|`NoopProfile` 的成员，承载 `uint64_t`|3495|
|[`noop_actual_internal`](../../../mars/stn/task_profile.h#L61)|`uint64_t`|`NoopProfile` 的成员，承载 `uint64_t`|3495|
|[`noop_cost`](../../../mars/stn/task_profile.h#L62)|`uint64_t`|`NoopProfile` 的成员，承载 `uint64_t`|3495|
|[`noop_starttime`](../../../mars/stn/task_profile.h#L63)|`uint64_t`|`NoopProfile` 的成员，承载 `uint64_t`|3495|

### [`ConnectProfile`](../../../mars/stn/task_profile.h#L66) · struct_specifier

信令任务调度 · `ConnectProfile`；代表操作：`ConnectProfile`、`Reset`、`(*closefunc)`、`(*createstream_func)`、`(*issubstream_func)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`net_type`](../../../mars/stn/task_profile.h#L163)|`std::string`|`ConnectProfile` 的成员，承载 `std::string`|3495|
|[`nettype_for_report`](../../../mars/stn/task_profile.h#L164)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`ispcode`](../../../mars/stn/task_profile.h#L165)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`tid`](../../../mars/stn/task_profile.h#L166)|`intmax_t`|`ConnectProfile` 的成员，承载 `intmax_t`|3495|
|[`start_time`](../../../mars/stn/task_profile.h#L168)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`dns_time`](../../../mars/stn/task_profile.h#L169)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`dns_endtime`](../../../mars/stn/task_profile.h#L170)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`ip_items`](../../../mars/stn/task_profile.h#L171)|`std::vector<IPPortItem>`|`ConnectProfile` 的成员，承载 `std::vector<IPPortItem>`|3495|
|[`conn_reason`](../../../mars/stn/task_profile.h#L173)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`conn_time`](../../../mars/stn/task_profile.h#L174)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`conn_errcode`](../../../mars/stn/task_profile.h#L175)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`rw_errcode`](../../../mars/stn/task_profile.h#L176)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`conn_rtt`](../../../mars/stn/task_profile.h#L177)|`unsigned int`|`ConnectProfile` 的成员，承载 `unsigned int`|3495|
|[`conn_cost`](../../../mars/stn/task_profile.h#L178)|`unsigned long`|`ConnectProfile` 的成员，承载 `unsigned long`|3495|
|[`tryip_count`](../../../mars/stn/task_profile.h#L179)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`send_request_cost`](../../../mars/stn/task_profile.h#L180)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`recv_reponse_cost`](../../../mars/stn/task_profile.h#L181)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`certverify_cost`](../../../mars/stn/task_profile.h#L182)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`is0rtt`](../../../mars/stn/task_profile.h#L183)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`is_fast_fallback_tcp`](../../../mars/stn/task_profile.h#L184)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`quic_rw_timeout_source`](../../../mars/stn/task_profile.h#L185)|`TimeoutSource`|`ConnectProfile` 的成员，承载 `TimeoutSource`|3495|
|[`quic_rw_timeout_ms`](../../../mars/stn/task_profile.h#L186)|`unsigned`|`ConnectProfile` 的成员，承载 `unsigned`|3495|
|[`quic_conn_timeout_source`](../../../mars/stn/task_profile.h#L187)|`TimeoutSource`|`ConnectProfile` 的成员，承载 `TimeoutSource`|3495|
|[`quic_conn_timeout_ms`](../../../mars/stn/task_profile.h#L188)|`unsigned`|`ConnectProfile` 的成员，承载 `unsigned`|3495|
|[`ip`](../../../mars/stn/task_profile.h#L190)|`std::string`|`ConnectProfile` 的成员，承载 `std::string`|3495|
|[`port`](../../../mars/stn/task_profile.h#L191)|`uint16_t`|端口|3495|
|[`host`](../../../mars/stn/task_profile.h#L192)|`std::string`|目标主机|3495|
|[`ip_type`](../../../mars/stn/task_profile.h#L193)|`IPSourceType`|`ConnectProfile` 的成员，承载 `IPSourceType`|3495|
|[`local_ip`](../../../mars/stn/task_profile.h#L194)|`std::string`|`ConnectProfile` 的成员，承载 `std::string`|3495|
|[`local_port`](../../../mars/stn/task_profile.h#L195)|`uint16_t`|`ConnectProfile` 的成员，承载 `uint16_t`|3495|
|[`ip_index`](../../../mars/stn/task_profile.h#L196)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`transport_protocol`](../../../mars/stn/task_profile.h#L197)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`link_type`](../../../mars/stn/task_profile.h#L198)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`tried_443port`](../../../mars/stn/task_profile.h#L199)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`tried_80port`](../../../mars/stn/task_profile.h#L200)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`disconn_time`](../../../mars/stn/task_profile.h#L202)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`disconn_errtype`](../../../mars/stn/task_profile.h#L203)|`ErrCmdType`|`ConnectProfile` 的成员，承载 `ErrCmdType`|3495|
|[`disconn_errcode`](../../../mars/stn/task_profile.h#L204)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`disconn_signal`](../../../mars/stn/task_profile.h#L205)|`unsigned int`|`ConnectProfile` 的成员，承载 `unsigned int`|3495|
|[`nat64`](../../../mars/stn/task_profile.h#L207)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`noop_profiles`](../../../mars/stn/task_profile.h#L209)|`std::vector<NoopProfile>`|`ConnectProfile` 的成员，承载 `std::vector<NoopProfile>`|3495|
|[`extension_ptr`](../../../mars/stn/task_profile.h#L211)|`std::shared_ptr<ProfileExtension>`|`ConnectProfile` 的成员，承载 `std::shared_ptr<ProfileExtension>`|3495|
|[`proxy_info`](../../../mars/stn/task_profile.h#L212)|`mars::comm::ProxyInfo`|`ConnectProfile` 的成员，承载 `mars::comm::ProxyInfo`|3495|
|[`socket_fd`](../../../mars/stn/task_profile.h#L215)|`SOCKET`|`ConnectProfile` 的成员，承载 `SOCKET`|3495|
|[`keepalive_timeout`](../../../mars/stn/task_profile.h#L219)|`uint32_t`|`ConnectProfile` 的成员，承载 `uint32_t`|3495|
|[`is_reused_fd`](../../../mars/stn/task_profile.h#L220)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`local_net_stack`](../../../mars/stn/task_profile.h#L221)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`req_byte_count`](../../../mars/stn/task_profile.h#L222)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`cgi`](../../../mars/stn/task_profile.h#L223)|`std::string`|请求路径|3495|
|[`ipv6_connect_failed`](../../../mars/stn/task_profile.h#L224)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`ipv6only_but_v4_successful`](../../../mars/stn/task_profile.h#L225)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`ipv6_failed_but_v4_successful`](../../../mars/stn/task_profile.h#L226)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`dual_stack_but_use_v4`](../../../mars/stn/task_profile.h#L227)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`connection_identify`](../../../mars/stn/task_profile.h#L229)|`std::string`|`ConnectProfile` 的成员，承载 `std::string`|3495|
|[`tls_handshake_mismatch`](../../../mars/stn/task_profile.h#L230)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`tls_handshake_success`](../../../mars/stn/task_profile.h#L231)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`start_connect_time`](../../../mars/stn/task_profile.h#L234)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`connect_successful_time`](../../../mars/stn/task_profile.h#L235)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`start_tls_handshake_time`](../../../mars/stn/task_profile.h#L236)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`tls_handshake_successful_time`](../../../mars/stn/task_profile.h#L237)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`start_send_packet_time`](../../../mars/stn/task_profile.h#L238)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`start_read_packet_time`](../../../mars/stn/task_profile.h#L239)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`read_packet_finished_time`](../../../mars/stn/task_profile.h#L240)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`retrans_byte_count`](../../../mars/stn/task_profile.h#L241)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`start_encode_packet_time`](../../../mars/stn/task_profile.h#L242)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`encode_packet_finished_time`](../../../mars/stn/task_profile.h#L243)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`start_decode_packet_time`](../../../mars/stn/task_profile.h#L244)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`decode_packet_finished_time`](../../../mars/stn/task_profile.h#L245)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`channel_type`](../../../mars/stn/task_profile.h#L247)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`rtt_by_socket`](../../../mars/stn/task_profile.h#L248)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`netlabel`](../../../mars/stn/task_profile.h#L249)|`std::string`|`ConnectProfile` 的成员，承载 `std::string`|3495|
|[`app_nettype`](../../../mars/stn/task_profile.h#L250)|`int`|`ConnectProfile` 的成员，承载 `int`|3495|
|[`begin_connect_timestamp_ms`](../../../mars/stn/task_profile.h#L253)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`end_connect_timestamp_ms`](../../../mars/stn/task_profile.h#L254)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`used_connect_port_source`](../../../mars/stn/task_profile.h#L256)|`unsigned`|`ConnectProfile` 的成员，承载 `unsigned`|3495|
|[`used_connect_strategy_source`](../../../mars/stn/task_profile.h#L257)|`unsigned`|`ConnectProfile` 的成员，承载 `unsigned`|3495|
|[`task_id`](../../../mars/stn/task_profile.h#L259)|`uint32_t`|`ConnectProfile` 的成员，承载 `uint32_t`|3495|
|[`start_get_network_lab_time`](../../../mars/stn/task_profile.h#L261)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`end_get_network_lab_time`](../../../mars/stn/task_profile.h#L262)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`is_pack_mmtls`](../../../mars/stn/task_profile.h#L264)|`bool`|`ConnectProfile` 的成员，承载 `bool`|3495|
|[`start_pack_mmtls_time`](../../../mars/stn/task_profile.h#L265)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|
|[`end_pack_mmtls_time`](../../../mars/stn/task_profile.h#L266)|`uint64_t`|`ConnectProfile` 的成员，承载 `uint64_t`|3495|

### [`TransferProfile`](../../../mars/stn/task_profile.h#L269) · struct_specifier

信令任务调度 · `TransferProfile`；代表操作：`TransferProfile`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`task`](../../../mars/stn/task_profile.h#L307)|`Task`|`TransferProfile` 的成员，承载 `Task`|3495|
|[`connect_profile`](../../../mars/stn/task_profile.h#L308)|`ConnectProfile`|`TransferProfile` 的成员，承载 `ConnectProfile`|3495|
|[`loop_start_task_time`](../../../mars/stn/task_profile.h#L310)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`first_start_send_time`](../../../mars/stn/task_profile.h#L311)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`start_send_time`](../../../mars/stn/task_profile.h#L312)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`last_receive_pkg_time`](../../../mars/stn/task_profile.h#L313)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`read_write_timeout`](../../../mars/stn/task_profile.h#L314)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`first_pkg_timeout`](../../../mars/stn/task_profile.h#L315)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`sent_size`](../../../mars/stn/task_profile.h#L317)|`size_t`|`TransferProfile` 的成员，承载 `size_t`|3495|
|[`send_data_size`](../../../mars/stn/task_profile.h#L318)|`size_t`|`TransferProfile` 的成员，承载 `size_t`|3495|
|[`received_size`](../../../mars/stn/task_profile.h#L319)|`size_t`|`TransferProfile` 的成员，承载 `size_t`|3495|
|[`receive_data_size`](../../../mars/stn/task_profile.h#L320)|`size_t`|`TransferProfile` 的成员，承载 `size_t`|3495|
|[`external_ip`](../../../mars/stn/task_profile.h#L322)|`std::string`|`TransferProfile` 的成员，承载 `std::string`|3495|
|[`error_type`](../../../mars/stn/task_profile.h#L324)|`int`|`TransferProfile` 的成员，承载 `int`|3495|
|[`error_code`](../../../mars/stn/task_profile.h#L325)|`int`|`TransferProfile` 的成员，承载 `int`|3495|
|[`begin_first_get_host_time`](../../../mars/stn/task_profile.h#L327)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`end_first_get_host_time`](../../../mars/stn/task_profile.h#L328)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`begin_retry_get_host_time`](../../../mars/stn/task_profile.h#L329)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`end_retry_get_host_time`](../../../mars/stn/task_profile.h#L330)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`begin_make_sure_auth_time`](../../../mars/stn/task_profile.h#L331)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`end_make_sure_auth_time`](../../../mars/stn/task_profile.h#L332)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`begin_req2buf_time`](../../../mars/stn/task_profile.h#L333)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`end_req2buf_time`](../../../mars/stn/task_profile.h#L334)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`begin_buf2resp_time`](../../../mars/stn/task_profile.h#L335)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`end_buf2resp_time`](../../../mars/stn/task_profile.h#L336)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`begin_check_auth_time`](../../../mars/stn/task_profile.h#L337)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|
|[`end_check_auth_time`](../../../mars/stn/task_profile.h#L338)|`uint64_t`|`TransferProfile` 的成员，承载 `uint64_t`|3495|

### [`PrepareProfile`](../../../mars/stn/task_profile.h#L341) · struct_specifier

信令任务调度 · `PrepareProfile`；代表操作：`PrepareProfile`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start_task_call_time`](../../../mars/stn/task_profile.h#L342)|`uint64_t`|`PrepareProfile` 的成员，承载 `uint64_t`|3495|
|[`begin_process_hosts_time`](../../../mars/stn/task_profile.h#L343)|`uint64_t`|`PrepareProfile` 的成员，承载 `uint64_t`|3495|
|[`end_process_hosts_time`](../../../mars/stn/task_profile.h#L344)|`uint64_t`|`PrepareProfile` 的成员，承载 `uint64_t`|3495|

### [`TaskProfile`](../../../mars/stn/task_profile.h#L377) · struct_specifier

信令任务调度 · `TaskProfile`；代表操作：`ComputeTaskTimeout`、`TaskProfile`、`InitSendParam`、`PushHistory`、`GetFailStep`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`task`](../../../mars/stn/task_profile.h#L467)|`Task`|`TaskProfile` 的成员，承载 `Task`|3495|
|[`prepare_profile`](../../../mars/stn/task_profile.h#L468)|`PrepareProfile`|`TaskProfile` 的成员，承载 `PrepareProfile`|3495|
|[`transfer_profile`](../../../mars/stn/task_profile.h#L469)|`TransferProfile`|`TaskProfile` 的成员，承载 `TransferProfile`|3495|
|[`running_id`](../../../mars/stn/task_profile.h#L470)|`intptr_t`|`TaskProfile` 的成员，承载 `intptr_t`|3495|
|[`task_timeout`](../../../mars/stn/task_profile.h#L472)|`uint64_t`|`TaskProfile` 的成员，承载 `uint64_t`|3495|
|[`start_task_time`](../../../mars/stn/task_profile.h#L473)|`uint64_t`|`TaskProfile` 的成员，承载 `uint64_t`|3495|
|[`end_task_time`](../../../mars/stn/task_profile.h#L474)|`uint64_t`|`TaskProfile` 的成员，承载 `uint64_t`|3495|
|[`retry_start_time`](../../../mars/stn/task_profile.h#L475)|`uint64_t`|`TaskProfile` 的成员，承载 `uint64_t`|3495|
|[`remain_retry_count`](../../../mars/stn/task_profile.h#L477)|`int`|`TaskProfile` 的成员，承载 `int`|3495|
|[`force_no_retry`](../../../mars/stn/task_profile.h#L478)|`bool`|`TaskProfile` 的成员，承载 `bool`|3495|
|[`last_failed_dyntime_status`](../../../mars/stn/task_profile.h#L480)|`int`|`TaskProfile` 的成员，承载 `int`|3495|
|[`current_dyntime_status`](../../../mars/stn/task_profile.h#L481)|`int`|`TaskProfile` 的成员，承载 `int`|3495|
|[`antiavalanche_checked`](../../../mars/stn/task_profile.h#L483)|`bool`|`TaskProfile` 的成员，承载 `bool`|3495|
|[`use_proxy`](../../../mars/stn/task_profile.h#L485)|`bool`|`TaskProfile` 的成员，承载 `bool`|3495|
|[`retry_time_interval`](../../../mars/stn/task_profile.h#L486)|`uint64_t`|`TaskProfile` 的成员，承载 `uint64_t`|3495|
|[`err_type`](../../../mars/stn/task_profile.h#L488)|`ErrCmdType`|`TaskProfile` 的成员，承载 `ErrCmdType`|3495|
|[`err_code`](../../../mars/stn/task_profile.h#L489)|`int`|业务结果码|3495|
|[`link_type`](../../../mars/stn/task_profile.h#L490)|`int`|`TaskProfile` 的成员，承载 `int`|3495|
|[`allow_sessiontimeout_retry`](../../../mars/stn/task_profile.h#L491)|`bool`|`TaskProfile` 的成员，承载 `bool`|3495|
|[`history_transfer_profiles`](../../../mars/stn/task_profile.h#L493)|`std::vector<TransferProfile>`|`TaskProfile` 的成员，承载 `std::vector<TransferProfile>`|3495|
|[`channel_name`](../../../mars/stn/task_profile.h#L494)|`std::string`|`TaskProfile` 的成员，承载 `std::string`|3495|
|[`is_weak_network`](../../../mars/stn/task_profile.h#L497)|`bool`|`TaskProfile` 的成员，承载 `bool`|3495|
|[`is_last_valid_connect_fail`](../../../mars/stn/task_profile.h#L498)|`bool`|`TaskProfile` 的成员，承载 `bool`|3495|
|[`first_auth_flag`](../../../mars/stn/task_profile.h#L500)|`FirstAuthFlag`|`TaskProfile` 的成员，承载 `FirstAuthFlag`|3495|
|[`is_first_check_auth`](../../../mars/stn/task_profile.h#L501)|`bool`|`TaskProfile` 的成员，承载 `bool`|3495|

## 3498 · [`mars/stn/test_cases/longlink_connect_monitor_test.cc`](../../../mars/stn/test_cases/longlink_connect_monitor_test.cc) †

信令任务调度 / 测试场景。上游：—。下游：`GtestEx.h`、`HookUtil.h`、`TestUtils.h`、`active_logic.h`、`app.h`、`include/mock_spy.h`、`2844`、`3031`、`3441`、`utils.h`。

### [`TestInputItem`](../../../mars/stn/test_cases/longlink_connect_monitor_test.cc#L37) · struct_specifier

信令任务调度 / 测试场景 · `TestInputItem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/stn/test_cases/longlink_connect_monitor_test.cc#L38)|`int`|类型|3498|
|[`interval`](../../../mars/stn/test_cases/longlink_connect_monitor_test.cc#L39)|`int`|`TestInputItem` 的成员，承载 `int`|3498|

## 3499 · [`mars/stn/test_cases/longlink_task_manager_test.cc`](../../../mars/stn/test_cases/longlink_task_manager_test.cc) †

信令任务调度 / 测试场景。上游：—。下游：`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../mmcomm/active_logic.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MMNetSource.h`、`../MmNetComm.h`、`../anti_avalanche.h`、`../longlink_svr_push.h`、`../longlink_task_manager.h`、`../network_logic.h`、`GtestEx.h`、`TestUtils.h`、`2898`、`3031`、`3509`。

### [`CDetour`](../../../mars/stn/test_cases/longlink_task_manager_test.cc#L99) · class_specifier

信令任务调度 / 测试场景 · `CDetour`；代表操作：`Mine_SingleRespHandle`、`(CDetour::*Real_SingleRespHandle)`。

## 3500 · [`mars/stn/test_cases/longlink_test.cc`](../../../mars/stn/test_cases/longlink_test.cc) †

信令任务调度 / 测试场景。上游：—。下游：`../../../comm/utils.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../mmcomm/active_logic.h`、`../../mmcomm/new_getdns.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MMNetSource.h`、`../longlink.h`、`TestUtils.h`、`2898`、`3031`、`3509`。

### [`LongLinkScene`](../../../mars/stn/test_cases/longlink_test.cc#L24) · class_specifier

信令任务调度 / 测试场景 · `LongLinkScene`；基类 / 接口：`: public BaseScene`；代表操作：`LongLinkScene`、`~LongLinkScene`、`Reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`longlinkSceneName`](../../../mars/stn/test_cases/longlink_test.cc#L38)|`std::string`|`LongLinkScene` 的成员，承载 `std::string`|3500|
|[`ipPortItems`](../../../mars/stn/test_cases/longlink_test.cc#L39)|`std::vector<IPPortItem>`|`LongLinkScene` 的成员，承载 `std::vector<IPPortItem>`|3500|
|[`expectValues`](../../../mars/stn/test_cases/longlink_test.cc#L40)|`std::vector<std::pair<int, int>>`|`LongLinkScene` 的成员，承载 `std::vector<std::pair<int, int>>`|3500|
|[`expectUseTime`](../../../mars/stn/test_cases/longlink_test.cc#L41)|`uint64_t`|`LongLinkScene` 的成员，承载 `uint64_t`|3500|

### [`LongLinkObserver2`](../../../mars/stn/test_cases/longlink_test.cc#L211) · class_specifier

信令任务调度 / 测试场景 · `LongLinkObserver2`；基类 / 接口：`: public MLongLinkObserver2`；代表操作：`OnStartSendTime`、`OnResponse`、`OnPkgRecvTime`。

### [`CDetour`](../../../mars/stn/test_cases/longlink_test.cc#L226) · class_specifier

信令任务调度 / 测试场景 · `CDetour`；代表操作：`Mine_GetLongLinkItems`、`Mine_GetMixLongLinkItems`、`Mine_ReportLongIP`、`(CDetour::*Real_GetLongLinkItems)`、`(CDetour::*Real_GetMixLongLinkItems)`、`(CDetour::*Real_ReportLongIP)`。

## 3501 · [`mars/stn/test_cases/mock_server_controlutil.h`](../../../mars/stn/test_cases/mock_server_controlutil.h)

信令任务调度 / 测试场景。上游：—。下游：`string`、`vector`。

### [`ServerStatusItem`](../../../mars/stn/test_cases/mock_server_controlutil.h#L17) · class_specifier

信令任务调度 / 测试场景 · `ServerStatusItem`；代表操作：`ServerStatusItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`strIP`](../../../mars/stn/test_cases/mock_server_controlutil.h#L19)|`std::string`|`ServerStatusItem` 的成员，承载 `std::string`|3501|
|[`nPort`](../../../mars/stn/test_cases/mock_server_controlutil.h#L20)|`uint16_t`|`ServerStatusItem` 的成员，承载 `uint16_t`|3501|
|[`isRunning`](../../../mars/stn/test_cases/mock_server_controlutil.h#L21)|`bool`|`ServerStatusItem` 的成员，承载 `bool`|3501|

### [`MockServerControlUtils`](../../../mars/stn/test_cases/mock_server_controlutil.h#L35) · class_specifier

信令任务调度 / 测试场景 · `MockServerControlUtils`；代表操作：`setServerStatus`、`startNormalEcho`、`killNormalEcho`、`startNormalEchoServer`、`killNormalEchoServer`、`startNormalEchoServerList`。

## 3502 · [`mars/stn/test_cases/net_core_test.cc`](../../../mars/stn/test_cases/net_core_test.cc) †

信令任务调度 / 测试场景。上游：—。下游：`../../../network/net_core.h`、`../../mmcomm/active_logic.h`、`../../mmcomm/new_getdns.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`2851`、`2898`、`3031`、`3509`。

### [`LongLinkObserver2`](../../../mars/stn/test_cases/net_core_test.cc#L46) · class_specifier

信令任务调度 / 测试场景 · `LongLinkObserver2`；基类 / 接口：`: public MLongLinkObserver2`；代表操作：`OnStartSendTime`、`OnResponse`、`OnPkgRecvTime`。

### [`CDetour`](../../../mars/stn/test_cases/net_core_test.cc#L61) · class_specifier

信令任务调度 / 测试场景 · `CDetour`；代表操作：`Mine_Target1`、`Mine_Target2`、`(CDetour::*Real_Target1)`、`(CDetour::*Real_Target2)`。

## 3504 · [`mars/stn/test_cases/shortlink_ipswitch_test.cc`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc) †

信令任务调度 / 测试场景。上游：—。下游：`../../../comm/singleton.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../../mmcomm/ActiveLogic.h`、`../../../mmcomm/MMNewGetDns.h`、`../../../network/MMHostInfoLogic.h`、`../../../network/MMNetCore.h`、`../../../network/MMShortLink.h`、`../../../network/MMShortLinkTaskManager.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MmNetComm.h`、`GtestEx.h`、`HookUtil.h`、`MockServerControlUtils.h`、`TestUtils.h`、`UtilFunc.h`、`3031`、`stdlib.h`。

### [`STCmdShortLinkTask`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L37) · struct_specifier

信令任务调度 / 测试场景 · `STCmdShortLinkTask`；代表操作：`STCmdShortLinkTask`、`~STCmdShortLinkTask`、`ComputeTaskTimeout`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nHashCode`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L65)|`int`|`STCmdShortLinkTask` 的成员，承载 `int`|3504|
|[`netCmd`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L66)|`CNetCmd`|`STCmdShortLinkTask` 的成员，承载 `CNetCmd`|3504|
|[`nStartTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L67)|`unsigned long long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long long`|3504|
|[`maxretrycount`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L68)|`int`|`STCmdShortLinkTask` 的成员，承载 `int`|3504|
|[`init_firstpkg_timeout`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L69)|`int`|`STCmdShortLinkTask` 的成员，承载 `int`|3504|
|[`tasktimeout`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L70)|`unsigned long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long`|3504|
|[`nSendSize`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L72)|`int`|`STCmdShortLinkTask` 的成员，承载 `int`|3504|
|[`nLastRecvTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L73)|`unsigned long long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long long`|3504|
|[`nStartSendTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L74)|`unsigned long long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long long`|3504|
|[`nReadWriteTimeOut`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L76)|`unsigned long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long`|3504|
|[`nFirstPkgTimeOut`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L77)|`unsigned long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long`|3504|
|[`remainretrycount`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L78)|`int`|`STCmdShortLinkTask` 的成员，承载 `int`|3504|
|[`useProxy`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L79)|`bool`|`STCmdShortLinkTask` 的成员，承载 `bool`|3504|
|[`pWorker`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L81)|`MMShortLink*`|`STCmdShortLinkTask` 的成员，承载 `MMShortLink*`|3504|
|[`nRetryInterval`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L82)|`unsigned long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long`|3504|
|[`nRetryStartTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L83)|`unsigned long long`|`STCmdShortLinkTask` 的成员，承载 `unsigned long long`|3504|
|[`recv_totalsize`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L85)|`unsigned int`|`STCmdShortLinkTask` 的成员，承载 `unsigned int`|3504|
|[`recv_cachedsize`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L86)|`unsigned int`|`STCmdShortLinkTask` 的成员，承载 `unsigned int`|3504|

### [`IpSwitchTimeItem`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L111) · class_specifier

信令任务调度 / 测试场景 · `IpSwitchTimeItem`；代表操作：`reset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`startTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L114)|`unsigned long long`|`IpSwitchTimeItem` 的成员，承载 `unsigned long long`|3504|
|[`findHardcodeIpTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L115)|`unsigned long long`|`IpSwitchTimeItem` 的成员，承载 `unsigned long long`|3504|
|[`connectHardcodeIpTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L116)|`unsigned long long`|`IpSwitchTimeItem` 的成员，承载 `unsigned long long`|3504|
|[`switchBackNewdnsIpTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L117)|`unsigned long long`|`IpSwitchTimeItem` 的成员，承载 `unsigned long long`|3504|

### [`IpSwitchTimeCost`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L127) · class_specifier

信令任务调度 / 测试场景 · `IpSwitchTimeCost`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`findHardcodeIpCost`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L130)|`unsigned long long`|`IpSwitchTimeCost` 的成员，承载 `unsigned long long`|3504|
|[`connectHardcodeIpCost`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L131)|`unsigned long long`|`IpSwitchTimeCost` 的成员，承载 `unsigned long long`|3504|
|[`switchBackNewdnsIpCost`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L132)|`unsigned long long`|`IpSwitchTimeCost` 的成员，承载 `unsigned long long`|3504|

### [`IpSwitchParam`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L134) · class_specifier

信令任务调度 / 测试场景 · `IpSwitchParam`；代表操作：`IpSwitchParam`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`isForeGround`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L137)|`bool`|`IpSwitchParam` 的成员，承载 `bool`|3504|
|[`isStartTask`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L138)|`bool`|`IpSwitchParam` 的成员，承载 `bool`|3504|
|[`startTaskInterval`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L139)|`unsigned long long`|`IpSwitchParam` 的成员，承载 `unsigned long long`|3504|
|[`idcHostTable`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L141)|`std::vector<std::pair<std::string, std::string> >`|`IpSwitchParam` 的成员，承载 `std::vector<std::pair<std::string, std::string> >`|3504|
|[`eventNames`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L142)|`std::vector<std::string>`|`IpSwitchParam` 的成员，承载 `std::vector<std::string>`|3504|
|[`expectMaxCostTime`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc#L144)|`IpSwitchTimeCost`|`IpSwitchParam` 的成员，承载 `IpSwitchTimeCost`|3504|

## 3507 · [`mars/stn/test_cases/smart_heartbeat_test.cc`](../../../mars/stn/test_cases/smart_heartbeat_test.cc) †

信令任务调度 / 测试场景。上游：—。下游：`../../../comm/platform_comm.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../mmcomm/active_logic.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../smart_heartbeat.h`、`GtestEx.h`、`TestUtils.h`、`2898`、`3031`、`3509`。

### [`CDetour`](../../../mars/stn/test_cases/smart_heartbeat_test.cc#L23) · class_specifier

信令任务调度 / 测试场景 · `CDetour`；代表操作：`Mine_IsActive`、`(CDetour::*Real_IsActive)`。

## 3509 · [`mars/stn/test_cases/util_func.h`](../../../mars/stn/test_cases/util_func.h) †

信令任务调度 / 测试场景。上游：`3496`、`3497`、`3499`、`3500`、`3502`、`3503`、`3506`、`3507`。下游：`../../../log/windows/dirent.h`、`direct.h`、`2786`、`2898`、`3508`、`string`、`vector`。

### [`UtilFunc`](../../../mars/stn/test_cases/util_func.h#L45) · class_specifier

信令任务调度 / 测试场景 · `UtilFunc`；代表操作：`del_files`、`execute_cmd`、`save_wording_to_ini`、`get_wording_from_ini`。

## 3510 · [`mars/stn/test_cases/whole_test.cc`](../../../mars/stn/test_cases/whole_test.cc) †

信令任务调度 / 测试场景。上游：—。下游：`../../../comm/singleton.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../../mmcomm/ActiveLogic.h`、`../../../mmcomm/MMNewGetDns.h`、`../../../network/MMHostInfoLogic.h`、`../../../network/MMLongLinkTaskManager.h`、`../../../network/MMNetCore.h`、`../../../network/MMNetSourceTimerCheck.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MmNetComm.h`、`GtestEx.h`、`MockServerControlUtils.h`、`TestUtils.h`、`UtilFunc.h`、`2851`、`3031`、`stdlib.h`。

### [`CDetour`](../../../mars/stn/test_cases/whole_test.cc#L37) · class_specifier

信令任务调度 / 测试场景 · `CDetour`；代表操作：`Mine_GetLongLinkItems`、`Mine_GetMixLongLinkItems`、`Mine_ReportLongIP`、`Mine_MakeSureConnected`、`Mine_RunConnect`、`Mine_ConnectStatus`。

### [`TestTimeItem`](../../../mars/stn/test_cases/whole_test.cc#L76) · class_specifier

信令任务调度 / 测试场景 · `TestTimeItem`；代表操作：`TestTimeItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`startTime`](../../../mars/stn/test_cases/whole_test.cc#L79)|`unsigned long long`|`TestTimeItem` 的成员，承载 `unsigned long long`|3510|
|[`findHardcodeIpTime`](../../../mars/stn/test_cases/whole_test.cc#L80)|`unsigned long long`|`TestTimeItem` 的成员，承载 `unsigned long long`|3510|
|[`connectHardcodeIpTime`](../../../mars/stn/test_cases/whole_test.cc#L81)|`unsigned long long`|`TestTimeItem` 的成员，承载 `unsigned long long`|3510|
|[`connectNewdnsIpTime`](../../../mars/stn/test_cases/whole_test.cc#L82)|`unsigned long long`|`TestTimeItem` 的成员，承载 `unsigned long long`|3510|
|[`connectSatelliteIdcNewdnsIpTime`](../../../mars/stn/test_cases/whole_test.cc#L83)|`unsigned long long`|`TestTimeItem` 的成员，承载 `unsigned long long`|3510|
|[`connectMainIdcNewdnsIpTime`](../../../mars/stn/test_cases/whole_test.cc#L84)|`unsigned long long`|`TestTimeItem` 的成员，承载 `unsigned long long`|3510|
|[`switchBackToSatelliteIdcTime`](../../../mars/stn/test_cases/whole_test.cc#L85)|`unsigned long long`|`TestTimeItem` 的成员，承载 `unsigned long long`|3510|

### [`TestCostItem`](../../../mars/stn/test_cases/whole_test.cc#L99) · class_specifier

信令任务调度 / 测试场景 · `TestCostItem`；代表操作：`TestCostItem`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`findHardcodeIPcost`](../../../mars/stn/test_cases/whole_test.cc#L102)|`unsigned long long`|`TestCostItem` 的成员，承载 `unsigned long long`|3510|
|[`connectHardcodeIPcost`](../../../mars/stn/test_cases/whole_test.cc#L103)|`unsigned long long`|`TestCostItem` 的成员，承载 `unsigned long long`|3510|
|[`connNewdnsIPcost`](../../../mars/stn/test_cases/whole_test.cc#L104)|`unsigned long long`|`TestCostItem` 的成员，承载 `unsigned long long`|3510|
|[`ConnectSatelliteNewdnsIpCost`](../../../mars/stn/test_cases/whole_test.cc#L105)|`unsigned long long`|`TestCostItem` 的成员，承载 `unsigned long long`|3510|
|[`ConnectMainNewdnsIpCost`](../../../mars/stn/test_cases/whole_test.cc#L106)|`unsigned long long`|`TestCostItem` 的成员，承载 `unsigned long long`|3510|
|[`SwitchBackToSatelliteIdcCost`](../../../mars/stn/test_cases/whole_test.cc#L107)|`unsigned long long`|`TestCostItem` 的成员，承载 `unsigned long long`|3510|

### [`WholeTestParam`](../../../mars/stn/test_cases/whole_test.cc#L546) · class_specifier

信令任务调度 / 测试场景 · `WholeTestParam`；代表操作：`WholeTestParam`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`isForeGround`](../../../mars/stn/test_cases/whole_test.cc#L549)|`bool`|`WholeTestParam` 的成员，承载 `bool`|3510|
|[`timeAccelerateMilliSec`](../../../mars/stn/test_cases/whole_test.cc#L550)|`unsigned long long`|`WholeTestParam` 的成员，承载 `unsigned long long`|3510|
|[`isStartTask`](../../../mars/stn/test_cases/whole_test.cc#L551)|`bool`|`WholeTestParam` 的成员，承载 `bool`|3510|
|[`startTaskInterval`](../../../mars/stn/test_cases/whole_test.cc#L552)|`unsigned long long`|`WholeTestParam` 的成员，承载 `unsigned long long`|3510|
|[`expectMaxTime`](../../../mars/stn/test_cases/whole_test.cc#L553)|`unsigned long long`|`WholeTestParam` 的成员，承载 `unsigned long long`|3510|
|[`index`](../../../mars/stn/test_cases/whole_test.cc#L554)|`int`|`WholeTestParam` 的成员，承载 `int`|3510|
|[`testType`](../../../mars/stn/test_cases/whole_test.cc#L555)|`int`|`WholeTestParam` 的成员，承载 `int`|3510|
|[`expectMaxCostTime`](../../../mars/stn/test_cases/whole_test.cc#L556)|`TestCostItem`|`WholeTestParam` 的成员，承载 `TestCostItem`|3510|
|[`eventNames`](../../../mars/stn/test_cases/whole_test.cc#L557)|`std::vector<std::string>`|`WholeTestParam` 的成员，承载 `std::vector<std::string>`|3510|
|[`restoreSatelliteIdcIPs`](../../../mars/stn/test_cases/whole_test.cc#L558)|`std::vector<IPPortItem>`|`WholeTestParam` 的成员，承载 `std::vector<IPPortItem>`|3510|
|[`restoreNewdnsIPs`](../../../mars/stn/test_cases/whole_test.cc#L559)|`std::vector<IPPortItem>`|`WholeTestParam` 的成员，承载 `std::vector<IPPortItem>`|3510|
|[`idcHostTable`](../../../mars/stn/test_cases/whole_test.cc#L560)|`std::vector<std::pair<std::string, std::string> >`|`WholeTestParam` 的成员，承载 `std::vector<std::pair<std::string, std::string> >`|3510|

## 3514 · [`mars/stn/test_support_mock/network_mock.cc`](../../../mars/stn/test_support_mock/network_mock.cc)

信令任务调度 / 测试替身。上游：—。下游：`../error_log_report.h_`、`longlink_speed_test.h`、`net_comm.h`、`vector`。

### [`MMNewSpeedTest`](../../../mars/stn/test_support_mock/network_mock.cc#L5) · class_specifier

信令任务调度 / 测试替身 · `MMNewSpeedTest`；代表操作：`MMNewSpeedTest`、`~MMNewSpeedTest`、`StartAsyncSpeedTest`。

### [`CMMSpeedTest`](../../../mars/stn/test_support_mock/network_mock.cc#L20) · class_specifier

信令任务调度 / 测试替身 · `CMMSpeedTest`；代表操作：`CMMSpeedTest`、`~CMMSpeedTest`、`StartAsyncSpeedTest`。

## 3516 · [`mars/stn/test_support_mock/platform_logic.cc`](../../../mars/stn/test_support_mock/platform_logic.cc)

信令任务调度 / 测试替身。上游：—。下游：`sstream`、`string`。

### [`AccountInfo`](../../../mars/stn/test_support_mock/platform_logic.cc#L13) · struct_specifier

信令任务调度 / 测试替身 · `AccountInfo`；代表操作：`AccountInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uin`](../../../mars/stn/test_support_mock/platform_logic.cc#L16)|`int`|`AccountInfo` 的成员，承载 `int`|3516|
|[`username`](../../../mars/stn/test_support_mock/platform_logic.cc#L17)|`std::string`|`AccountInfo` 的成员，承载 `std::string`|3516|
|[`qquin`](../../../mars/stn/test_support_mock/platform_logic.cc#L18)|`int`|`AccountInfo` 的成员，承载 `int`|3516|

## 3518 · [`mars/xlog/appender.h`](../../../mars/xlog/appender.h)

日志采集与写入。上游：`3383`、`3491`、`3493`、`3563`、`3564`、`3565`、`3566`、`3575`、`3579`、`4042`、`4052`、`4071`、`4207`、`4688`、`4711`、`4810`、`4831`、`4840`、`4842`、`4849`。下游：`stdint.h`、`string`、`vector`。

### [`XLogConfig`](../../../mars/xlog/appender.h#L52) · struct_specifier

日志采集与写入 · `XLogConfig`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mode_`](../../../mars/xlog/appender.h#L53)|`TAppenderMode`|`XLogConfig` 的成员，承载 `TAppenderMode`|3518|
|[`kAppenderAsync`](../../../mars/xlog/appender.h#L53)|`TAppenderMode`|`XLogConfig` 的成员，承载 `TAppenderMode`|3518|
|[`logdir_`](../../../mars/xlog/appender.h#L54)|`std::string`|`XLogConfig` 的成员，承载 `std::string`|3518|
|[`nameprefix_`](../../../mars/xlog/appender.h#L55)|`std::string`|`XLogConfig` 的成员，承载 `std::string`|3518|
|[`pub_key_`](../../../mars/xlog/appender.h#L56)|`std::string`|`XLogConfig` 的成员，承载 `std::string`|3518|
|[`compress_mode_`](../../../mars/xlog/appender.h#L57)|`TCompressMode`|`XLogConfig` 的成员，承载 `TCompressMode`|3518|
|[`kZlib`](../../../mars/xlog/appender.h#L57)|`TCompressMode`|`XLogConfig` 的成员，承载 `TCompressMode`|3518|
|[`compress_level_`](../../../mars/xlog/appender.h#L58)|`int`|`XLogConfig` 的成员，承载 `int`|3518|
|[`cachedir_`](../../../mars/xlog/appender.h#L59)|`std::string`|`XLogConfig` 的成员，承载 `std::string`|3518|
|[`cache_days_`](../../../mars/xlog/appender.h#L60)|`int`|`XLogConfig` 的成员，承载 `int`|3518|

## 3535 · [`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c) †

日志采集与写入 / 加解密 / decode_log_file_c_impl / micro-ecc-master。上游：—。下游：`3527`、`3530`、`3532`、`3533`、`3536`、`3537`。

### [`uECC_Curve_t`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L139) · struct_specifier

日志采集与写入 / 加解密 / decode_log_file_c_impl / micro-ecc-master · `uECC_Curve_t`；代表操作：`(*double_jacobian)`、`(*mod_sqrt)`、`(*x_side)`、`(*mmod_fast)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`num_words`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L140)|`wordcount_t`|`uECC_Curve_t` 的成员，承载 `wordcount_t`|3535|
|[`num_bytes`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L141)|`wordcount_t`|`uECC_Curve_t` 的成员，承载 `wordcount_t`|3535|
|[`num_n_bits`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L142)|`bitcount_t`|`uECC_Curve_t` 的成员，承载 `bitcount_t`|3535|
|[`p`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L143)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3535|
|[`n`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L144)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3535|
|[`G`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L145)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3535|
|[`b`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c#L146)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3535|

## 3536 · [`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h) †

日志采集与写入 / 加解密 / decode_log_file_c_impl / micro-ecc-master。上游：`3524`、`3535`、`3537`。下游：`stdint.h`。

### [`uECC_HashContext`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h#L298) · struct_specifier

日志采集与写入 / 加解密 / decode_log_file_c_impl / micro-ecc-master · `uECC_HashContext`；代表操作：`(*init_hash)`、`(*update_hash)`、`(*finish_hash)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`block_size`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h#L302)|`unsigned`|`uECC_HashContext` 的成员，承载 `unsigned`|3536|
|[`result_size`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h#L303)|`unsigned`|`uECC_HashContext` 的成员，承载 `unsigned`|3536|
|[`tmp`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h#L304)|`uint8_t*`|`uECC_HashContext` 的成员，承载 `uint8_t*`|3536|

## 3538 · [`mars/xlog/crypt/decode_mars_crypt_log_file.py`](../../../mars/xlog/crypt/decode_mars_crypt_log_file.py)

日志采集与写入 / 加解密。上游：—。下游：`binascii`、`glob`、`os`、`pyelliptic`、`struct`、`sys`、`traceback`、`zlib`、`zstandard`。

### [`ZstdDecompressReader`](../../../mars/xlog/crypt/decode_mars_crypt_log_file.py#L31) · class_definition

日志采集与写入 / 加解密 · `ZstdDecompressReader`；代表操作：`__init__`、`read`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/xlog/crypt/decode_mars_crypt_log_file.py#L33)|`动态类型`|缓冲区|3538|

## 3539 · [`mars/xlog/crypt/decode_mars_nocrypt_log_file.py`](../../../mars/xlog/crypt/decode_mars_nocrypt_log_file.py)

日志采集与写入 / 加解密。上游：—。下游：`binascii`、`glob`、`os`、`struct`、`sys`、`traceback`、`zlib`、`zstandard`。

### [`ZstdDecompressReader`](../../../mars/xlog/crypt/decode_mars_nocrypt_log_file.py#L30) · class_definition

日志采集与写入 / 加解密 · `ZstdDecompressReader`；代表操作：`__init__`、`read`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/xlog/crypt/decode_mars_nocrypt_log_file.py#L32)|`动态类型`|缓冲区|3539|

## 3542 · [`mars/xlog/crypt/log_crypt.h`](../../../mars/xlog/crypt/log_crypt.h)

日志采集与写入 / 加解密。上游：`3541`、`3569`、`3571`、`3573`。下游：`2732`、`stdint.h`、`string`。

### [`LogCrypt`](../../../mars/xlog/crypt/log_crypt.h#L32) · class_specifier

日志采集与写入 / 加解密 · `LogCrypt`；代表操作：`LogCrypt`、`~LogCrypt`、`GetHeaderLen`、`GetTailerLen`、`GetLogHour`、`UpdateLogHour`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seq_`](../../../mars/xlog/crypt/log_crypt.h#L70)|`uint16_t`|`LogCrypt` 的成员，承载 `uint16_t`|3542|
|[`tea_key_`](../../../mars/xlog/crypt/log_crypt.h#L71)|`uint32_t`|`LogCrypt` 的成员，承载 `uint32_t`|3542|
|[`client_pubkey_`](../../../mars/xlog/crypt/log_crypt.h#L72)|`char`|`LogCrypt` 的成员，承载 `char`|3542|
|[`is_crypt_`](../../../mars/xlog/crypt/log_crypt.h#L73)|`bool`|`LogCrypt` 的成员，承载 `bool`|3542|

## 3543 · [`mars/xlog/crypt/log_magic_num.h`](../../../mars/xlog/crypt/log_magic_num.h)

日志采集与写入 / 加解密。上游：`3541`、`3569`、`3571`、`3573`。下游：—。

### [`LogMagicNum`](../../../mars/xlog/crypt/log_magic_num.h#L19) · class_specifier

日志采集与写入 / 加解密 · `LogMagicNum`；代表操作：`LogMagicNum`、`MagicStartIsValid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kMagicSyncZlibStart`](../../../mars/xlog/crypt/log_magic_num.h#L23)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicSyncNoCryptZlibStart`](../../../mars/xlog/crypt/log_magic_num.h#L24)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicAsyncZlibStart`](../../../mars/xlog/crypt/log_magic_num.h#L25)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicAsyncNoCryptZlibStart`](../../../mars/xlog/crypt/log_magic_num.h#L26)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicSyncZstdStart`](../../../mars/xlog/crypt/log_magic_num.h#L28)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicSyncNoCryptZstdStart`](../../../mars/xlog/crypt/log_magic_num.h#L29)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicAsyncZstdStart`](../../../mars/xlog/crypt/log_magic_num.h#L30)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicAsyncNoCryptZstdStart`](../../../mars/xlog/crypt/log_magic_num.h#L31)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|
|[`kMagicEnd`](../../../mars/xlog/crypt/log_magic_num.h#L33)|`char`|`LogMagicNum` 的成员，承载 `char`|3543|

## 3554 · [`mars/xlog/crypt/micro-ecc-master/uECC.c`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c) †

日志采集与写入 / 加解密 / micro-ecc-master。上游：—。下游：`3546`、`3549`、`3551`、`3552`、`3555`、`3556`。

### [`uECC_Curve_t`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L139) · struct_specifier

日志采集与写入 / 加解密 / micro-ecc-master · `uECC_Curve_t`；代表操作：`(*double_jacobian)`、`(*mod_sqrt)`、`(*x_side)`、`(*mmod_fast)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`num_words`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L140)|`wordcount_t`|`uECC_Curve_t` 的成员，承载 `wordcount_t`|3554|
|[`num_bytes`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L141)|`wordcount_t`|`uECC_Curve_t` 的成员，承载 `wordcount_t`|3554|
|[`num_n_bits`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L142)|`bitcount_t`|`uECC_Curve_t` 的成员，承载 `bitcount_t`|3554|
|[`p`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L143)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3554|
|[`n`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L144)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3554|
|[`G`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L145)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3554|
|[`b`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c#L146)|`uECC_word_t`|`uECC_Curve_t` 的成员，承载 `uECC_word_t`|3554|

## 3555 · [`mars/xlog/crypt/micro-ecc-master/uECC.h`](../../../mars/xlog/crypt/micro-ecc-master/uECC.h) †

日志采集与写入 / 加解密 / micro-ecc-master。上游：`3541`、`3554`、`3556`。下游：`stdint.h`。

### [`uECC_HashContext`](../../../mars/xlog/crypt/micro-ecc-master/uECC.h#L302) · struct_specifier

日志采集与写入 / 加解密 / micro-ecc-master · `uECC_HashContext`；代表操作：`(*init_hash)`、`(*update_hash)`、`(*finish_hash)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`block_size`](../../../mars/xlog/crypt/micro-ecc-master/uECC.h#L308)|`unsigned`|`uECC_HashContext` 的成员，承载 `unsigned`|3555|
|[`result_size`](../../../mars/xlog/crypt/micro-ecc-master/uECC.h#L309)|`unsigned`|`uECC_HashContext` 的成员，承载 `unsigned`|3555|
|[`tmp`](../../../mars/xlog/crypt/micro-ecc-master/uECC.h#L310)|`uint8_t*`|`uECC_HashContext` 的成员，承载 `uint8_t*`|3555|

## 3560 · [`mars/xlog/export_include/xlogger/xlogger.h`](../../../mars/xlog/export_include/xlogger/xlogger.h) †

日志采集与写入 / export_include / 日志前端。上游：—。下游：`assert.h`、`2884`、`3559`、`3561`、`stdlib.h`、`string`、`sys/cdefs.h`。

### [`XLOGGER_STATIC_ASSERTION_FAILURE<true>`](../../../mars/xlog/export_include/xlogger/xlogger.h#L33) · struct_specifier

日志采集与写入 / export_include / 日志前端 · `XLOGGER_STATIC_ASSERTION_FAILURE<true>`；代表操作：—。

### [`xlogger_static_assert_test`](../../../mars/xlog/export_include/xlogger/xlogger.h#L37) · struct_specifier

日志采集与写入 / export_include / 日志前端 · `xlogger_static_assert_test`；代表操作：—。

### [`TypeSafeFormat`](../../../mars/xlog/export_include/xlogger/xlogger.h#L44) · struct_specifier

日志采集与写入 / export_include / 日志前端 · `TypeSafeFormat`；代表操作：`TypeSafeFormat`。

### [`XLoggerTag`](../../../mars/xlog/export_include/xlogger/xlogger.h#L48) · struct_specifier

日志采集与写入 / export_include / 日志前端 · `XLoggerTag`；代表操作：`XLoggerTag`。

### [`XLoggerInfoNull`](../../../mars/xlog/export_include/xlogger/xlogger.h#L52) · struct_specifier

日志采集与写入 / export_include / 日志前端 · `XLoggerInfoNull`；代表操作：`XLoggerInfoNull`。

### [`XScopeTracer`](../../../mars/xlog/export_include/xlogger/xlogger.h#L299) · class_specifier

日志采集与写入 / export_include / 日志前端 · `XScopeTracer`；代表操作：`XScopeTracer`、`~XScopeTracer`、`Exit`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_enable`](../../../mars/xlog/export_include/xlogger/xlogger.h#L352)|`bool`|`XScopeTracer` 的成员，承载 `bool`|3560|
|[`m_info`](../../../mars/xlog/export_include/xlogger/xlogger.h#L353)|`XLoggerInfo`|`XScopeTracer` 的成员，承载 `XLoggerInfo`|3560|
|[`m_name`](../../../mars/xlog/export_include/xlogger/xlogger.h#L354)|`char`|`XScopeTracer` 的成员，承载 `char`|3560|
|[`m_tv`](../../../mars/xlog/export_include/xlogger/xlogger.h#L355)|`timeval`|`XScopeTracer` 的成员，承载 `timeval`|3560|
|[`m_exitmsg`](../../../mars/xlog/export_include/xlogger/xlogger.h#L357)|`std::string`|`XScopeTracer` 的成员，承载 `std::string`|3560|

## 3561 · [`mars/xlog/export_include/xlogger/xloggerbase.h`](../../../mars/xlog/export_include/xlogger/xloggerbase.h) †

日志采集与写入 / export_include / 日志前端。上游：`3560`。下游：`stdarg.h`、`stdint.h`、`sys/time.h`、`time.h`。

### [`XLoggerInfo_t`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L41) · struct_specifier

日志采集与写入 / export_include / 日志前端 · `XLoggerInfo_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`level`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L42)|`TLogLevel`|`XLoggerInfo_t` 的成员，承载 `TLogLevel`|3561|
|[`tag`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L43)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|3561|
|[`filename`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L44)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|3561|
|[`func_name`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L45)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|3561|
|[`line`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L46)|`int`|`XLoggerInfo_t` 的成员，承载 `int`|3561|
|[`timeval`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L48)|`struct timeval`|`XLoggerInfo_t` 的成员，承载 `struct timeval`|3561|
|[`pid`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L49)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|3561|
|[`tid`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L50)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|3561|
|[`maintid`](../../../mars/xlog/export_include/xlogger/xloggerbase.h#L51)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|3561|

## 3566 · [`mars/xlog/src/appender.cc`](../../../mars/xlog/src/appender.cc) †

日志采集与写入。上游：—。下游：`algorithm`、`assert.h`、`ctype.h`、`inttypes.h`、`locale`、`0133`、`0492`、`0495`、`0498`、`0602`、`2732`、`2737`、`2812`、`2830`、`2848`、`2886`、`2891`、`2892`、`2898`、`2900`、`2902`、`2923`、`2994`、`3518`、`3570`、`3572`、`3574`、`3575`、`stdio.h`、`string`、`sys/mount.h`、`unistd.h`、`windows.h`、`zlib.h`。

### [`ScopeErrno`](../../../mars/xlog/src/appender.cc#L100) · class_specifier

日志采集与写入 · `ScopeErrno`；代表操作：`ScopeErrno`、`~ScopeErrno`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_errno`](../../../mars/xlog/src/appender.cc#L114)|`int`|`ScopeErrno` 的成员，承载 `int`|3566|

## 3570 · [`mars/xlog/src/log_base_buffer.h`](../../../mars/xlog/src/log_base_buffer.h)

日志采集与写入。上游：`3566`、`3569`、`3571`、`3572`、`3574`。下游：`2732`、`2848`、`stdint.h`、`string`。

### [`LogBaseBuffer`](../../../mars/xlog/src/log_base_buffer.h#L35) · class_specifier

日志采集与写入 · `LogBaseBuffer`；代表操作：`LogBaseBuffer`、`~LogBaseBuffer`、`GetPeriodLogs`、`GetPeriodLogsWithTimeoutMs`、`Compress`、`Flush`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buff_`](../../../mars/xlog/src/log_base_buffer.h#L73)|`PtrBuffer`|`LogBaseBuffer` 的成员，承载 `PtrBuffer`|3570|
|[`is_compress_`](../../../mars/xlog/src/log_base_buffer.h#L74)|`bool`|`LogBaseBuffer` 的成员，承载 `bool`|3570|
|[`log_crypt_`](../../../mars/xlog/src/log_base_buffer.h#L75)|`class LogCrypt*`|`LogBaseBuffer` 的成员，承载 `class LogCrypt*`|3570|
|[`is_crypt_`](../../../mars/xlog/src/log_base_buffer.h#L76)|`bool`|`LogBaseBuffer` 的成员，承载 `bool`|3570|
|[`remain_nocrypt_len_`](../../../mars/xlog/src/log_base_buffer.h#L77)|`size_t`|`LogBaseBuffer` 的成员，承载 `size_t`|3570|

## 3572 · [`mars/xlog/src/log_zlib_buffer.h`](../../../mars/xlog/src/log_zlib_buffer.h)

日志采集与写入。上游：`3566`、`3571`。下游：`2732`、`2848`、`3570`、`stdint.h`、`string`、`zlib.h`、`zlib/zlib.h`。

### [`LogZlibBuffer`](../../../mars/xlog/src/log_zlib_buffer.h#L41) · class_specifier

日志采集与写入 · `LogZlibBuffer`；基类 / 接口：`: public LogBaseBuffer`；代表操作：`LogZlibBuffer`、`~LogZlibBuffer`、`Compress`、`Flush`、`__Reset`、`__GetMagicSyncStart`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cstream_`](../../../mars/xlog/src/log_zlib_buffer.h#L56)|`z_stream`|`LogZlibBuffer` 的成员，承载 `z_stream`|3572|

## 3574 · [`mars/xlog/src/log_zstd_buffer.h`](../../../mars/xlog/src/log_zstd_buffer.h)

日志采集与写入。上游：`3566`、`3573`。下游：`2732`、`2848`、`3570`、`3907`、`stdint.h`、`string`。

### [`LogZstdBuffer`](../../../mars/xlog/src/log_zstd_buffer.h#L37) · class_specifier

日志采集与写入 · `LogZstdBuffer`；基类 / 接口：`: public LogBaseBuffer`；代表操作：`LogZstdBuffer`、`~LogZstdBuffer`、`Compress`、`Flush`、`__Reset`、`__GetMagicSyncStart`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cctx_`](../../../mars/xlog/src/log_zstd_buffer.h#L52)|`ZSTD_CCtx*`|`LogZstdBuffer` 的成员，承载 `ZSTD_CCtx*`|3574|

## 3575 · [`mars/xlog/src/xlogger_appender.h`](../../../mars/xlog/src/xlogger_appender.h)

日志采集与写入。上游：`3566`、`3576`。下游：`0602`、`2891`、`2898`、`2994`、`3518`。

### [`XloggerAppender`](../../../mars/xlog/src/xlogger_appender.h#L11) · class_specifier

日志采集与写入 · `XloggerAppender`；代表操作：`DelayRelease`、`Release`、`Open`、`Write`、`SetMode`、`Flush`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`NewInstance`](../../../mars/xlog/src/xlogger_appender.h#L13)|`XloggerAppender*`|`XloggerAppender` 的成员，承载 `XloggerAppender*`|3575|
|[`NewInstance`](../../../mars/xlog/src/xlogger_appender.h#L14)|`XloggerAppender*`|`XloggerAppender` 的成员，承载 `XloggerAppender*`|3575|
|[`Dump`](../../../mars/xlog/src/xlogger_appender.h#L26)|`char*`|`XloggerAppender` 的成员，承载 `char*`|3575|
|[`config_`](../../../mars/xlog/src/xlogger_appender.h#L75)|`XLogConfig`|`XloggerAppender` 的成员，承载 `XLogConfig`|3575|
|[`log_buff_`](../../../mars/xlog/src/xlogger_appender.h#L76)|`LogBaseBuffer*`|`XloggerAppender` 的成员，承载 `LogBaseBuffer*`|3575|
|[`mmap_file_`](../../../mars/xlog/src/xlogger_appender.h#L77)|`boost::iostreams::mapped_file`|`XloggerAppender` 的成员，承载 `boost::iostreams::mapped_file`|3575|
|[`thread_async_`](../../../mars/xlog/src/xlogger_appender.h#L78)|`comm::Thread`|`XloggerAppender` 的成员，承载 `comm::Thread`|3575|
|[`mutex_buffer_async_`](../../../mars/xlog/src/xlogger_appender.h#L79)|`comm::Mutex`|`XloggerAppender` 的成员，承载 `comm::Mutex`|3575|
|[`mutex_log_file_`](../../../mars/xlog/src/xlogger_appender.h#L80)|`comm::Mutex`|`XloggerAppender` 的成员，承载 `comm::Mutex`|3575|
|[`logfile_`](../../../mars/xlog/src/xlogger_appender.h#L81)|`FILE*`|`XloggerAppender` 的成员，承载 `FILE*`|3575|
|[`openfiletime_`](../../../mars/xlog/src/xlogger_appender.h#L82)|`time_t`|`XloggerAppender` 的成员，承载 `time_t`|3575|
|[`consolelog_open_`](../../../mars/xlog/src/xlogger_appender.h#L84)|`bool`|`XloggerAppender` 的成员，承载 `bool`|3575|
|[`consolelog_open_`](../../../mars/xlog/src/xlogger_appender.h#L86)|`bool`|`XloggerAppender` 的成员，承载 `bool`|3575|
|[`log_close_`](../../../mars/xlog/src/xlogger_appender.h#L88)|`bool`|`XloggerAppender` 的成员，承载 `bool`|3575|
|[`cond_buffer_async_`](../../../mars/xlog/src/xlogger_appender.h#L89)|`comm::Condition`|`XloggerAppender` 的成员，承载 `comm::Condition`|3575|
|[`max_file_size_`](../../../mars/xlog/src/xlogger_appender.h#L90)|`uint64_t`|`XloggerAppender` 的成员，承载 `uint64_t`|3575|
|[`max_alive_time_`](../../../mars/xlog/src/xlogger_appender.h#L91)|`long`|`XloggerAppender` 的成员，承载 `long`|3575|
|[`last_time_`](../../../mars/xlog/src/xlogger_appender.h#L93)|`time_t`|`XloggerAppender` 的成员，承载 `time_t`|3575|
|[`last_tick_`](../../../mars/xlog/src/xlogger_appender.h#L94)|`uint64_t`|`XloggerAppender` 的成员，承载 `uint64_t`|3575|
|[`last_file_path_`](../../../mars/xlog/src/xlogger_appender.h#L95)|`char`|`XloggerAppender` 的成员，承载 `char`|3575|
|[`thread_timeout_cache_`](../../../mars/xlog/src/xlogger_appender.h#L97)|`std::unique_ptr<comm::Thread>`|`XloggerAppender` 的成员，承载 `std::unique_ptr<comm::Thread>`|3575|
|[`thread_moveold_`](../../../mars/xlog/src/xlogger_appender.h#L98)|`std::unique_ptr<comm::Thread>`|`XloggerAppender` 的成员，承载 `std::unique_ptr<comm::Thread>`|3575|
|[`thread_timeout_log_`](../../../mars/xlog/src/xlogger_appender.h#L99)|`std::unique_ptr<comm::Thread>`|`XloggerAppender` 的成员，承载 `std::unique_ptr<comm::Thread>`|3575|
