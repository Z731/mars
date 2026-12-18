# core · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](core-types.md)

## mars · 跨平台构建与 SDK 组装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0013|[`mars/CMakeLists.txt`](../../../mars/CMakeLists.txt)|CMake 目标与源文件装配|`0014`、`0028`、`0038`、`2695`、`2708`、`3371`、`3414`、`3517`、`3633`|`0012`|

## mars/app · 应用信息与回调

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0014|[`mars/app/CMakeLists.txt`](../../../mars/app/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`4209`|
|0015|[`mars/app/app.h`](../../../mars/app/app.h)|头文件：AccountInfo|`2741`、`memory`、`stdint.h`、`string`|`0017`、`0019`、`0022`、`0023`、`0024`、`0025`、`3438`、`3440`、`3454`、`3462`、`3465`、`3469`、`3471`、`3481`、`4133`、`4217`、`4795`|
|0016|[`mars/app/app_logic.cc`](../../../mars/app/app_logic.cc)|C++ 实现：SetCallback|`TargetConditionals.h`、`0017`、`0019`、`0032`、`2698`、`2728`、`2737`、`2780`、`2804`、`2830`、`2902`、`2990`|—|
|0017|[`mars/app/app_logic.h`](../../../mars/app/app_logic.h)|头文件：app_logic|`0015`、`2741`、`string`|`0016`、`4042`、`4133`、`4217`、`4711`、`4795`|
|0018|[`mars/app/app_manager.cc`](../../../mars/app/app_manager.cc)|C++ 实现：AppManager::AppManager|`TargetConditionals.h`、`0019`、`2712`、`2780`、`2830`、`2990`|—|
|0019|[`mars/app/app_manager.h`](../../../mars/app/app_manager.h)|头文件：AppManager|`0015`、`2696`、`2698`、`2741`、`2902`、`3578`、`memory`、`thread`、`typeindex`、`unordered_map`|`0016`、`0018`、`0023`、`3438`、`3440`、`3448`、`3454`、`3462`、`3465`、`3469`、`3471`、`3481`|
|0020|[`mars/app/compiler_util.h`](../../../mars/app/compiler_util.h)|头文件：compiler_util|—|—|

## mars/app/jni · 应用信息与回调 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0021|[`mars/app/jni/app_manager_callback_wrapper.cc`](../../../mars/app/jni/app_manager_callback_wrapper.cc)|C++ 实现：AppManagerJniCallback::AppManagerJniCallback|`0022`、`2791`、`2797`、`2799`、`2801`、`2803`、`2892`、`2893`、`2990`|—|
|0022|[`mars/app/jni/app_manager_callback_wrapper.h`](../../../mars/app/jni/app_manager_callback_wrapper.h)|头文件：AppManagerJniCallback|`jni.h`、`0015`|`0021`、`0023`|
|0023|[`mars/app/jni/app_manager_wrapper.cc`](../../../mars/app/jni/app_manager_wrapper.cc)|C++ 实现：JniAppManager|`jni.h`、`0015`、`0019`、`0022`、`2698`、`2791`、`2793`、`2801`|—|
|0024|[`mars/app/jni/com_tencent_mars_app_AppLogic_C2Java.cc`](../../../mars/app/jni/com_tencent_mars_app_AppLogic_C2Java.cc)|C++ 实现：SetAppLogicNativeCallback|`jni.h`、`0015`、`2732`、`2797`、`2799`、`2801`、`2803`、`2892`、`2893`、`2990`、`sstream`|—|

## mars/app/src · 应用信息与回调

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0025|[`mars/app/src/traffic_statistics.cc`](../../../mars/app/src/traffic_statistics.cc)|C++ 实现：TrafficStatistics::TrafficStatistics|`0015`、`0026`、`2844`、`2892`、`2902`、`2990`、`time.h`|—|
|0026|[`mars/app/src/traffic_statistics.h`](../../../mars/app/src/traffic_statistics.h)|头文件：TrafficStatistics|`0501`、`2220`、`2851`、`2893`|`0025`|

## mars/app/src/wp · 应用信息与回调 / wp

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0027|[`mars/app/src/wp/platform_logic.cpp`](../../../mars/app/src/wp/platform_logic.cpp)|C++ 实现：getUserNameNoLog|`../../interface/app.h`、`comm\platform_comm.h`、`runtime_logic.h`、`runtime_utils.h`、`xlogger.h`|—|

## mars/baseevent · 网络及前后台事件

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0028|[`mars/baseevent/CMakeLists.txt`](../../../mars/baseevent/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`4209`|
|0029|[`mars/baseevent/active_logic.h`](../../../mars/baseevent/active_logic.h)|头文件：ActiveLogic|`2220`、`2712`、`2851`、`2893`、`memory`|`0035`、`3420`、`3430`、`3438`、`3440`、`3454`、`3457`、`3459`、`3471`、`3482`、`3484`、`3491`、`3493`|
|0030|[`mars/baseevent/base_logic.h`](../../../mars/baseevent/base_logic.h)|头文件：base_logic|`stdint.h`、`string`|`0034`、`0036`、`4042`、`4252`、`4711`|
|0031|[`mars/baseevent/baseevent.h`](../../../mars/baseevent/baseevent.h)|头文件：baseevent|`jni.h`、`string`、`vector`|`0034`、`3375`、`3378`、`3381`、`3420`、`3491`、`3493`|
|0032|[`mars/baseevent/baseprjevent.h`](../../../mars/baseevent/baseprjevent.h)|头文件：baseprjevent|`2220`|`0016`、`0035`、`0036`、`0037`、`3381`、`3420`、`3438`、`3454`、`3462`、`3491`|
|0033|[`mars/baseevent/compiler_util.h`](../../../mars/baseevent/compiler_util.h)|头文件：compiler_util|—|—|

## mars/baseevent/jni · 网络及前后台事件 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0034|[`mars/baseevent/jni/com_tencent_mars_BaseEvent.cc`](../../../mars/baseevent/jni/com_tencent_mars_BaseEvent.cc)|C++ 实现：getLoadModuleVec()|`android/log.h`、`jni.h`、`0030`、`0031`、`2801`|—|

## mars/baseevent/src · 网络及前后台事件

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0035|[`mars/baseevent/src/active_logic.cc`](../../../mars/baseevent/src/active_logic.cc)|C++ 实现：onForeground|`0029`、`0032`、`0133`、`2737`、`2810`、`2851`、`2892`、`2893`、`2902`、`2990`|—|
|0036|[`mars/baseevent/src/baseprj.cc`](../../../mars/baseevent/src/baseprj.cc)|C++ 实现：OnCreate|`0030`、`0032`、`2736`、`2844`、`2892`、`2902`|—|
|0037|[`mars/baseevent/src/baseprjevent.cc`](../../../mars/baseevent/src/baseprjevent.cc)|C++ 实现：baseprjevent|`0032`|—|

## mars/boot · 管理器注册与查询

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2695|[`mars/boot/CMakeLists.txt`](../../../mars/boot/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`|
|2696|[`mars/boot/base_manager.h`](../../../mars/boot/base_manager.h)|头文件：BaseManager|`map`、`mutex`、`string`、`vector`|`0019`、`2698`、`2699`、`3384`、`3494`|
|2697|[`mars/boot/context.cc`](../../../mars/boot/context.cc)|C++ 实现：Context::CreateContext(const std::string& context_id)|`2698`、`sstream`|—|
|2698|[`mars/boot/context.h`](../../../mars/boot/context.h)|头文件：Context|`atomic`、`map`、`2696`、`memory`、`mutex`、`string`、`vector`|`0016`、`0019`、`0023`、`2697`、`2699`、`2712`、`3381`、`3384`、`3409`、`3420`、`3424`、`3431`、`3439`、`3441`、`3443`、`3445`、`3449`、`3451`、`3453`、`3455`、`3457`、`3459`、`3463`、`3466`、`3470`、`3472`、`3482`、`3494`|

## mars/boot/jni · 管理器注册与查询 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2699|[`mars/boot/jni/context_wrapper.cc`](../../../mars/boot/jni/context_wrapper.cc)|C++ 实现：JniContext|`jni.h`、`2696`、`2698`、`2791`、`2793`、`2990`|—|

## mars · 跨平台构建与 SDK 组装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2700|[`mars/build.gradle`](../../../mars/build.gradle)|构建配置：build|`com.android.tools.build:gradle:4.1.0`、`digital.wup:android-maven-publish:3.6.2`|`0012`|
|2701|[`mars/build_android.py`](../../../mars/build_android.py)|Python 脚本：system_is_windows|`glob`、`3127`、`os`、`platform`、`shutil`、`sys`、`time`|`0009`、`0011`|
|2702|[`mars/build_ios.py`](../../../mars/build_ios.py)|Python 脚本：build_ios|`glob`、`3127`、`os`、`sys`|`0011`|
|2703|[`mars/build_osx.py`](../../../mars/build_osx.py)|Python 脚本：build_osx|`glob`、`3127`、`os`、`sys`|`0011`|
|2704|[`mars/build_watch.py`](../../../mars/build_watch.py)|Python 脚本：build_watch|`glob`、`3127`、`os`、`sys`|—|
|2705|[`mars/build_windows.py`](../../../mars/build_windows.py)|Python 脚本：build_windows|`argparse`、`glob`、`3127`、`os`、`shutil`、`time`、`typing`|`0011`|

## mars/comm/.settings · 公共运行时 / .settings

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2706|[`mars/comm/.settings/org.eclipse.core.resources.prefs`](../../../mars/comm/.settings/org.eclipse.core.resources.prefs)|工程文件：org.eclipse.core.resources|—|—|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2707|[`mars/comm/CMakeExtraFlags.txt`](../../../mars/comm/CMakeExtraFlags.txt)|文本说明：CMakeExtraFlags|—|—|
|2708|[`mars/comm/CMakeLists.txt`](../../../mars/comm/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`4209`|
|2709|[`mars/comm/adler32.c`](../../../mars/comm/adler32.c)|C 实现：adler32|`stddef.h`|—|
|2710|[`mars/comm/adler32.h`](../../../mars/comm/adler32.h)|头文件：adler32|`sys/types.h`|`2733`、`3436`|
|2711|[`mars/comm/alarm.cc`](../../../mars/comm/alarm.cc)|C++ 实现：Alarm::Start|`2712`、`2715`、`2730`、`2844`、`2892`、`2902`|—|
|2712|[`mars/comm/alarm.h`](../../../mars/comm/alarm.h)|头文件：Alarm|`0133`、`2698`、`2726`、`2810`、`2990`|`0018`、`0029`、`2711`、`2715`、`2834`、`2946`、`2954`、`2955`、`3405`、`3439`、`3441`、`3482`、`3491`、`3493`|

## mars/comm/alarm · 公共运行时 / 定时唤醒

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2713|[`mars/comm/alarm/CMakeLists.txt`](../../../mars/comm/alarm/CMakeLists.txt)|CMake 目标与源文件装配|—|—|
|2714|[`mars/comm/alarm/alarm_manager.cc`](../../../mars/comm/alarm/alarm_manager.cc)|C++ 实现：AlarmManager::AlarmManager|`2715`、`2990`|—|
|2715|[`mars/comm/alarm/alarm_manager.h`](../../../mars/comm/alarm/alarm_manager.h)|头文件：Callback|`2712`|`2711`、`2714`|

## mars/comm/alarm/jni · 公共运行时 / 定时唤醒 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2716|[`mars/comm/alarm/jni/alarm_manager_callback_wrapper.cc`](../../../mars/comm/alarm/jni/alarm_manager_callback_wrapper.cc)|C++ 实现：AlarmManagerJniCallback::AlarmManagerJniCallback|`2717`、`2791`、`2797`、`2799`、`2801`、`2803`、`2892`、`2893`、`2990`|—|
|2717|[`mars/comm/alarm/jni/alarm_manager_callback_wrapper.h`](../../../mars/comm/alarm/jni/alarm_manager_callback_wrapper.h)|头文件：AlarmManagerJniCallback|`jni.h`、`mars/alarm/alarm_manager.h`|`2716`|

## mars/comm/android · 公共运行时 / Android 平台适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2718|[`mars/comm/android/android_alarm.h`](../../../mars/comm/android/android_alarm.h)|头文件：android_alarm|`linux/ioctl.h`、`linux/time.h`|`2901`|
|2719|[`mars/comm/android/dumpcrash_stack.cc`](../../../mars/comm/android/dumpcrash_stack.cc)|C++ 实现：__ParseStack|`2720`、`2730`|—|
|2720|[`mars/comm/android/dumpcrash_stack.h`](../../../mars/comm/android/dumpcrash_stack.h)|头文件：DumpCrashStack|`string`、`vector`|`2719`|
|2721|[`mars/comm/android/fatal_assert.h`](../../../mars/comm/android/fatal_assert.h)|头文件：__sigqueue|`signal.h`、`stdlib.h`、`sys/syscall.h`、`unistd.h`|`2727`、`2809`|
|2722|[`mars/comm/android/getprocessname.c`](../../../mars/comm/android/getprocessname.c)|C 实现：getprocessname()|`2730`、`stdio.h`、`unistd.h`|—|
|2723|[`mars/comm/android/getprocessname.h`](../../../mars/comm/android/getprocessname.h)|头文件：getprocessname|—|—|
|2724|[`mars/comm/android/shm.h`](../../../mars/comm/android/shm.h)|头文件：shmget|`asm/unistd.h`、`sys/syscall.h`|—|
|2725|[`mars/comm/android/wakeuplock.cc`](../../../mars/comm/android/wakeuplock.cc)|C++ 实现：WakeUpLock::WakeUpLock|`2726`、`2730`、`2844`、`2990`|—|
|2726|[`mars/comm/android/wakeuplock.h`](../../../mars/comm/android/wakeuplock.h)|头文件：WakeUpLock|`stdint.h`|`2712`、`2725`、`3448`、`3465`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2727|[`mars/comm/anr.cc`](../../../mars/comm/anr.cc)|C++ 实现：startup|`algorithm`、`inttypes.h`、`2721`、`2728`、`2804`、`2892`、`2898`、`2902`、`2990`、`vector`|—|
|2728|[`mars/comm/anr.h`](../../../mars/comm/anr.h)|头文件：check_content|`2220`、`string`|`0016`、`2727`、`2809`|

## mars/comm/assert · 公共运行时 / assert

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2729|[`mars/comm/assert/__assert.c`](../../../mars/comm/assert/__assert.c)|C 实现：__ASSERT|`assert.h`、`2744`、`2994`、`signal.h`、`stdio.h`、`string.h`|—|
|2730|[`mars/comm/assert/__assert.h`](../../../mars/comm/assert/__assert.h)|头文件：__assert|`stdarg.h`、`sys/cdefs.h`|`2711`、`2719`、`2722`、`2725`、`2731`、`2733`、`2763`、`2768`、`2786`、`2788`、`2796`、`2798`、`2800`、`2802`、`2806`、`2847`、`2856`、`2912`、`2916`、`2917`、`2918`、`2920`、`2937`、`2938`、`2939`、`2941`、`2942`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2731|[`mars/comm/autobuffer.cc`](../../../mars/comm/autobuffer.cc)|C++ 实现：AutoBuffer::AutoBuffer|`inttypes.h`、`2730`、`2732`、`stdint.h`、`stdlib.h`|—|
|2732|[`mars/comm/autobuffer.h`](../../../mars/comm/autobuffer.h)|头文件：AutoBuffer|`string.h`、`sys/types.h`|`0024`、`2731`、`2733`、`2761`、`2785`、`2796`、`2852`、`2869`、`2872`、`2876`、`2878`、`2880`、`3072`、`3374`、`3394`、`3402`、`3406`、`3407`、`3410`、`3419`、`3421`、`3425`、`3438`、`3443`、`3446`、`3447`、`3448`、`3463`、`3464`、`3465`、`3473`、`3488`、`3490`、`3492`、`3542`、`3562`、`3566`、`3570`、`3572`、`3574`、`4134`、`4136`、`4137`、`4142`、`4216`、`4218`、`4222`、`4250`、`4251`、`4253`、`4699`、`4796`、`4798`、`4799`、`4804`、`4838`|
|2733|[`mars/comm/basepacker.cc`](../../../mars/comm/basepacker.cc)|C++ 实现：LongLinkPack|`2710`、`2730`、`2732`、`2734`、`2848`、`2882`、`stdlib.h`|—|
|2734|[`mars/comm/basepacker.h`](../../../mars/comm/basepacker.h)|头文件：basepacker|`string`|`2733`|
|2735|[`mars/comm/boost_exception.cc`](../../../mars/comm/boost_exception.cc)|C++ 实现：throw_exception|`exception`、`2990`|—|
|2736|[`mars/comm/bootregister.h`](../../../mars/comm/bootregister.h)|头文件：BootRegister_Add|`vector`|`0036`、`2746`、`2795`|
|2737|[`mars/comm/bootrun.h`](../../../mars/comm/bootrun.h)|头文件：__boot_run_atstartup|`2744`、`stdlib.h`|`0016`、`0035`、`2809`、`3381`、`3420`、`3491`、`3566`|
|2738|[`mars/comm/cache_with_timeout.h`](../../../mars/comm/cache_with_timeout.h)|头文件：CacheWithTimeout|`cinttypes`、`2883`、`2902`、`2990`、`mutex`|—|
|2739|[`mars/comm/channel.h`](../../../mars/comm/channel.h)|头文件：Channel|`cinttypes`、`condition_variable`、`list`|`2740`、`3569`|
|2740|[`mars/comm/channel_unittest.cc`](../../../mars/comm/channel_unittest.cc)|C++ 实现：main|`iostream`、`2739`、`3031`、`string`、`thread`|—|
|2741|[`mars/comm/comm_data.h`](../../../mars/comm/comm_data.h)|头文件：ProxyInfo|`cstdint`、`string`|`0015`、`0017`、`0019`、`2854`、`2855`、`3438`、`3460`、`3473`、`3495`|
|2742|[`mars/comm/comm_frequency_limit.cc`](../../../mars/comm/comm_frequency_limit.cc)|C++ 实现：CommFrequencyLimit::CommFrequencyLimit|`2743`、`2902`、`2990`|—|
|2743|[`mars/comm/comm_frequency_limit.h`](../../../mars/comm/comm_frequency_limit.h)|头文件：CommFrequencyLimit|`cstddef`、`list`、`stdint.h`|`2742`、`3452`、`3458`|
|2744|[`mars/comm/compiler_util.h`](../../../mars/comm/compiler_util.h)|头文件：compiler_util|—|`2729`、`2737`、`2921`、`2993`、`3374`、`3419`|

## mars/comm/corepattern · 公共运行时 / 通用设计模式

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2745|[`mars/comm/corepattern/ServiceImpl.inl`](../../../mars/comm/corepattern/ServiceImpl.inl)|工程文件：ServiceImpl|—|`2746`|
|2746|[`mars/comm/corepattern/coreservice_base.cc`](../../../mars/comm/corepattern/coreservice_base.cc)|C++ 实现：CoreServiceBase::CoreServiceBase|`2736`、`2745`、`2747`、`2990`、`set`|—|
|2747|[`mars/comm/corepattern/coreservice_base.h`](../../../mars/comm/corepattern/coreservice_base.h)|头文件：CoreServiceBase|`2748`、`vector`|`2746`、`2750`、`2752`|
|2748|[`mars/comm/corepattern/service_base.h`](../../../mars/comm/corepattern/service_base.h)|头文件：ServiceBase|`map`、`set`、`string`|`2747`、`2754`、`2756`、`2758`|

## mars/comm/corepattern/test · 公共运行时 / 通用设计模式 / 单元测试

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2749|[`mars/comm/corepattern/test/TestCoreService.cpp`](../../../mars/comm/corepattern/test/TestCoreService.cpp)|C++ 实现：TestCoreService::TestCoreService|`ServiceUtil.h`、`2750`|—|
|2750|[`mars/comm/corepattern/test/TestCoreService.h`](../../../mars/comm/corepattern/test/TestCoreService.h)|头文件：TestCoreService|`2747`|`2749`、`2751`、`2753`、`2759`|
|2751|[`mars/comm/corepattern/test/TestCoreService2.cpp`](../../../mars/comm/corepattern/test/TestCoreService2.cpp)|C++ 实现：TestCoreService2::~TestCoreService2|`ServiceUtil.h`、`2750`、`2752`|—|
|2752|[`mars/comm/corepattern/test/TestCoreService2.h`](../../../mars/comm/corepattern/test/TestCoreService2.h)|头文件：TestCoreService2|`2747`|`2751`、`2755`、`2757`、`2759`|
|2753|[`mars/comm/corepattern/test/TestService.cpp`](../../../mars/comm/corepattern/test/TestService.cpp)|C++ 实现：TestService::~TestService|`ServiceUtil.h`、`2750`、`2754`|—|
|2754|[`mars/comm/corepattern/test/TestService.h`](../../../mars/comm/corepattern/test/TestService.h)|头文件：TestService|`2748`|`2753`、`2755`、`2757`、`2759`|
|2755|[`mars/comm/corepattern/test/TestService2.cpp`](../../../mars/comm/corepattern/test/TestService2.cpp)|C++ 实现：TestService2::~TestService2|`ServiceUtil.h`、`2752`、`2754`、`2756`|—|
|2756|[`mars/comm/corepattern/test/TestService2.h`](../../../mars/comm/corepattern/test/TestService2.h)|头文件：TestService2|`2748`|`2755`、`2757`、`2759`|
|2757|[`mars/comm/corepattern/test/TestService3.cpp`](../../../mars/comm/corepattern/test/TestService3.cpp)|C++ 实现：TestService3::~TestService3|`ServiceUtil.h`、`2752`、`2754`、`2756`、`2758`|—|
|2758|[`mars/comm/corepattern/test/TestService3.h`](../../../mars/comm/corepattern/test/TestService3.h)|头文件：TestService3|`2748`|`2757`、`2759`|
|2759|[`mars/comm/corepattern/test/hello-jni.cpp`](../../../mars/comm/corepattern/test/hello-jni.cpp)|C++ 实现：jstring Java_com_example_hellojni_HelloJni_stringFromJNI|`jni.h`、`2750`、`2752`、`2754`、`2756`、`2758`、`string.h`|—|

## mars/comm/coroutine · 公共运行时 / 协程切换

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2760|[`mars/comm/coroutine/coro_async.h`](../../../mars/comm/coroutine/coro_async.h)|头文件：WaitThread|`0555`、`2763`、`2898`|`2764`、`2794`|
|2761|[`mars/comm/coroutine/coro_socket.cc`](../../../mars/comm/coroutine/coro_socket.cc)|C++ 实现：TaskInfo|`climits`、`list`、`0555`、`2732`、`2762`、`2763`、`2844`、`2852`、`2854`、`2864`、`2872`、`2892`、`2902`、`2990`|—|
|2762|[`mars/comm/coroutine/coro_socket.h`](../../../mars/comm/coroutine/coro_socket.h)|头文件：SocketSelect|`2765`、`2810`、`2855`、`2866`、`2867`、`2882`、`2900`|`2761`|
|2763|[`mars/comm/coroutine/coroutine.h`](../../../mars/comm/coroutine/coroutine.h)|头文件：Wrapper|`0342`、`0555`、`2326`、`2730`、`2810`|`2760`、`2761`、`2794`|
|2764|[`mars/comm/coroutine/dns.cc`](../../../mars/comm/coroutine/dns.cc)|C++ 实现：dnsinfo|`2760`、`2765`、`2817`、`2864`、`2882`、`2892`、`2990`|—|
|2765|[`mars/comm/coroutine/dns.h`](../../../mars/comm/coroutine/dns.h)|头文件：DNSBreaker|`string`、`vector`|`2762`、`2764`|

## mars/comm/crypt · 公共运行时 / 加解密

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2766|[`mars/comm/crypt/ibase64.cc`](../../../mars/comm/crypt/ibase64.cc)|C++ 实现：EncodeBase64|`2767`、`stdlib.h`、`string.h`|—|
|2767|[`mars/comm/crypt/ibase64.h`](../../../mars/comm/crypt/ibase64.h)|头文件：ibase64|—|`2766`、`2854`、`3460`、`3462`|
|2768|[`mars/comm/crypt/pkcs7_padding.c`](../../../mars/comm/crypt/pkcs7_padding.c)|C 实现：pkcs7_padding_plus_len|`2730`、`string.h`|—|
|2769|[`mars/comm/crypt/pkcs7_padding.h`](../../../mars/comm/crypt/pkcs7_padding.h)|头文件：pkcs7_padding|—|—|

## mars/comm/debugger · 公共运行时 / debugger

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2770|[`mars/comm/debugger/debugger_utils.c`](../../../mars/comm/debugger/debugger_utils.c)|C 实现：isDebuggerPerforming|`sys/sysctl.h`、`unistd.h`|—|
|2771|[`mars/comm/debugger/debugger_utils.h`](../../../mars/comm/debugger/debugger_utils.h)|头文件：debugger_utils|—|`2809`|
|2772|[`mars/comm/debugger/spy.inl`](../../../mars/comm/debugger/spy.inl)|工程文件：spy|—|`2778`|
|2773|[`mars/comm/debugger/spy_base.h`](../../../mars/comm/debugger/spy_base.h)|头文件：Spy|`map`、`0084`、`2851`、`string`|—|
|2774|[`mars/comm/debugger/spy_impl_helper.inl`](../../../mars/comm/debugger/spy_impl_helper.inl)|工程文件：spy_impl_helper|—|`2777`|
|2775|[`mars/comm/debugger/test_spy_sample.cc`](../../../mars/comm/debugger/test_spy_sample.cc)|C++ 实现：Test_Spy_Sample::Test_Spy_Sample|`2776`、`2778`、`2990`|—|
|2776|[`mars/comm/debugger/test_spy_sample.h`](../../../mars/comm/debugger/test_spy_sample.h)|头文件：Test_Spy_Sample|—|`2775`、`2777`|
|2777|[`mars/comm/debugger/testspy.cc`](../../../mars/comm/debugger/testspy.cc)|C++ 实现：TSpy::SpyHookLogFunc|`2774`、`2776`、`2778`|—|
|2778|[`mars/comm/debugger/testspy.h`](../../../mars/comm/debugger/testspy.h)|头文件：TSpy|`2772`|`2775`、`2777`|

## mars/comm/dns · 公共运行时 / 域名解析

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2779|[`mars/comm/dns/dns.cc`](../../../mars/comm/dns/dns.cc)|C++ 实现：dnsinfo|`2780`、`2804`、`2815`、`2817`、`2860`、`2864`、`2882`、`2891`、`2892`、`2898`、`2902`、`2990`|—|
|2780|[`mars/comm/dns/dns.h`](../../../mars/comm/dns/dns.h)|头文件：DNSBreaker|`map`、`0501`、`string`、`vector`|`0016`、`0018`、`2779`、`3399`、`3400`、`3457`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2781|[`mars/comm/fd_info.cc`](../../../mars/comm/fd_info.cc)|C++ 实现：get_fd_path|`errno.h`、`fcntl.h`、`2782`、`string.h`、`sys/fcntl.h`、`sys/param.h`、`sys/stat.h`、`sys/types.h`、`unistd.h`|—|
|2782|[`mars/comm/fd_info.h`](../../../mars/comm/fd_info.h)|头文件：FDI|`list`、`string`|`2781`、`2905`|
|2783|[`mars/comm/has_member.h`](../../../mars/comm/has_member.h)|头文件：bool_type|—|—|
|2784|[`mars/comm/http.cc`](../../../mars/comm/http.cc)|C++ 实现：TestChunkProvider|`algorithm`、`cstddef`、`cstdint`、`2785`、`2886`、`2990`、`2994`、`stdio.h`、`stdlib.h`|—|
|2785|[`mars/comm/http.h`](../../../mars/comm/http.h)|头文件：less|`list`、`map`、`2732`、`2886`、`string`|`2784`、`2854`、`3075`、`3399`、`3402`、`3427`、`3460`、`3462`、`3463`、`4139`、`4220`、`4801`|
|2786|[`mars/comm/ini.h`](../../../mars/comm/ini.h)|头文件：INI|`ctype.h`、`map`、`2730`、`2884`、`stdint.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`|`3475`、`3509`|

## mars/comm/jni · 公共运行时 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2787|[`mars/comm/jni/comm.h`](../../../mars/comm/jni/comm.h)|头文件：ByteArrayFromJava|`cstdlib`、`cstring`、`jni.h`|—|
|2788|[`mars/comm/jni/ifaddrs.cc`](../../../mars/comm/jni/ifaddrs.cc)|C++ 实现：NetlinkList|`android/api-level.h`、`dlfcn.h`、`errno.h`、`linux/netlink.h`、`linux/rtnetlink.h`、`2730`、`2789`、`net/if_arp.h`、`netinet/in.h`、`netpacket/packet.h`、`stddef.h`、`stdlib.h`、`string.h`、`sys/socket.h`、`unistd.h`|—|
|2789|[`mars/comm/jni/ifaddrs.h`](../../../mars/comm/jni/ifaddrs.h)|头文件：ifaddrs|`sys/cdefs.h`|`2788`、`2820`|

## mars/comm/jni/jnicat · 公共运行时 / 托管与原生桥接 / jnicat

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2790|[`mars/comm/jni/jnicat/jnicat_core.cpp`](../../../mars/comm/jni/jnicat/jnicat_core.cpp)|C++ 实现：jobject_compare_t|`android/log.h`、`2791`|—|
|2791|[`mars/comm/jni/jnicat/jnicat_core.h`](../../../mars/comm/jni/jnicat/jnicat_core.h)|头文件：jcache|`cassert`、`cstdarg`、`cstring`、`jni.h`、`map`、`2843`、`mutex`、`pthread.h`、`string`、`type_traits`、`vector`|`0021`、`0023`、`2699`、`2716`、`2790`、`3069`、`3376`、`3378`、`3422`、`3424`|
|2792|[`mars/comm/jni/jnicat/jnicat_jni_handle.h`](../../../mars/comm/jni/jnicat/jnicat_jni_handle.h)|头文件：getHandleField|`jni.h`|`2793`|
|2793|[`mars/comm/jni/jnicat/jnicat_object_wrapper.h`](../../../mars/comm/jni/jnicat/jnicat_object_wrapper.h)|头文件：JniObjectWrapper|`2792`、`memory`|`0023`、`2699`、`3378`、`3424`|

## mars/comm/jni · 公共运行时 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2794|[`mars/comm/jni/platform_comm.cc`](../../../mars/comm/jni/platform_comm.cc)|C++ 实现：OnPlatformNetworkChange|`fcntl.h`、`jni.h`、`0133`、`2215`、`2760`、`2763`、`2797`、`2799`、`2801`、`2803`、`2844`、`2892`、`2902`、`2990`|—|

## mars/comm/jni/util · 公共运行时 / 托管与原生桥接 / util

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2795|[`mars/comm/jni/util/JNI_OnLoad.h`](../../../mars/comm/jni/util/JNI_OnLoad.h)|头文件：JniOnload_t|`jni.h`、`2736`|`3069`|
|2796|[`mars/comm/jni/util/comm_function.cc`](../../../mars/comm/jni/util/comm_function.cc)|C++ 实现：getExceptionSummary|`android/log.h`、`jni.h`、`2730`、`2732`、`2797`、`2801`、`2803`、`2990`、`string`|—|
|2797|[`mars/comm/jni/util/comm_function.h`](../../../mars/comm/jni/util/comm_function.h)|头文件：comm_function|`jni.h`、`map`、`string`|`0021`、`0024`、`2716`、`2794`、`2796`、`3374`、`3419`、`3420`、`3422`、`3424`、`3563`|
|2798|[`mars/comm/jni/util/scope_jenv.cc`](../../../mars/comm/jni/util/scope_jenv.cc)|C++ 实现：ScopeJEnv::ScopeJEnv|`cstdio`、`2730`、`2799`、`2803`、`pthread.h`、`stddef.h`、`unistd.h`|—|
|2799|[`mars/comm/jni/util/scope_jenv.h`](../../../mars/comm/jni/util/scope_jenv.h)|头文件：ScopeJEnv|`jni.h`|`0021`、`0024`、`2716`、`2794`、`2798`、`2802`、`3069`、`3374`、`3376`、`3419`、`3420`、`3422`、`3563`|
|2800|[`mars/comm/jni/util/scoped_jstring.cc`](../../../mars/comm/jni/util/scoped_jstring.cc)|C++ 实现：ScopedJstring::ScopedJstring|`2730`、`2801`、`stddef.h`、`string.h`|—|
|2801|[`mars/comm/jni/util/scoped_jstring.h`](../../../mars/comm/jni/util/scoped_jstring.h)|头文件：ScopedJstring|`jni.h`|`0021`、`0023`、`0024`、`0034`、`2716`、`2794`、`2796`、`2800`、`3374`、`3375`、`3419`、`3420`、`3422`、`3424`、`3563`|
|2802|[`mars/comm/jni/util/var_cache.cc`](../../../mars/comm/jni/util/var_cache.cc)|C++ 实现：method_struct|`android/log.h`、`2730`、`2799`、`2803`、`2892`、`set`、`stdlib.h`|—|
|2803|[`mars/comm/jni/util/var_cache.h`](../../../mars/comm/jni/util/var_cache.h)|头文件：JniMethodInfo|`jni.h`、`list`、`map`、`2896`、`string`|`0021`、`0024`、`2716`、`2794`、`2796`、`2798`、`2802`、`3069`、`3374`、`3419`、`3420`、`3422`、`3563`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2804|[`mars/comm/macro.h`](../../../mars/comm/macro.h)|头文件：macro|—|`0016`、`2727`、`2779`、`2806`、`2814`、`2834`、`2835`、`2845`、`2851`|
|2805|[`mars/comm/marcotoolkit.h`](../../../mars/comm/marcotoolkit.h)|头文件：MT_MAX|—|`3456`|
|2806|[`mars/comm/memdbg.cc`](../../../mars/comm/memdbg.cc)|C++ 实现：CrtMem|`assert.h`、`2730`、`2804`、`2990`、`stdio.h`、`stdlib.h`、`unistd.h`、`vector`|—|
|2807|[`mars/comm/memdbg.h`](../../../mars/comm/memdbg.h)|头文件：memdbg|`stddef.h`|—|

## mars/comm/messagequeue · 公共运行时 / 异步消息投递

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2808|[`mars/comm/messagequeue/callback.h`](../../../mars/comm/messagequeue/callback.h)|头文件：CallBack|`0133`、`2810`、`2898`、`2990`|`3464`|
|2809|[`mars/comm/messagequeue/message_queue.cc`](../../../mars/comm/messagequeue/message_queue.cc)|C++ 实现：MessageWrapper|`algorithm`、`inttypes.h`、`list`、`map`、`0133`、`2721`、`2728`、`2737`、`2771`、`2810`、`2892`、`2902`、`string`、`thread`|—|
|2810|[`mars/comm/messagequeue/message_queue.h`](../../../mars/comm/messagequeue/message_queue.h)|头文件：MessageHandler_t|`functional`、`0084`、`0501`、`2337`、`2599`、`2659`、`2886`、`2898`、`2902`、`2990`、`string`、`string.h`|`0035`、`2712`、`2762`、`2763`、`2808`、`2809`、`2887`、`3408`、`3438`、`3439`、`3441`、`3445`、`3449`、`3450`、`3451`、`3454`、`3455`、`3459`、`3463`、`3466`、`3468`、`3485`、`3486`、`3491`、`3493`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2811|[`mars/comm/mmap_util.cc`](../../../mars/comm/mmap_util.cc)|C++ 实现：IsMmapFileOpenSucc|`0492`、`2812`、`stdio.h`、`unistd.h`|—|
|2812|[`mars/comm/mmap_util.h`](../../../mars/comm/mmap_util.h)|头文件：mmap_util|`0602`|`2811`、`3566`|
|2813|[`mars/comm/move_wrapper.h`](../../../mars/comm/move_wrapper.h)|头文件：copy_wrapper_helper|—|`3439`、`3448`、`3462`、`3465`|

## mars/comm/network · 公共运行时 / 网络环境

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2814|[`mars/comm/network/getaddrinfo_with_timeout.cc`](../../../mars/comm/network/getaddrinfo_with_timeout.cc)|C++ 实现：DnsItem|`2804`、`2815`、`2860`、`2891`、`2892`、`2893`、`2898`、`2902`、`2990`、`sys/socket.h`、`sys/types.h`、`vector`、`winsock2.h`、`ws2tcpip.h`|—|
|2815|[`mars/comm/network/getaddrinfo_with_timeout.h`](../../../mars/comm/network/getaddrinfo_with_timeout.h)|头文件：getaddrinfo_with_timeout|`Winsock2.h`、`netdb.h`|`2779`、`2814`、`2824`、`2861`|
|2816|[`mars/comm/network/getdnssvraddrs.cc`](../../../mars/comm/network/getdnssvraddrs.cc)|C++ 实现：getdnssvraddrs|`IPHlpApi.h`、`TargetConditionals.h`、`2817`、`resolv.h`、`stdio.h`、`sys/system_properties.h`、`windows.h`|—|
|2817|[`mars/comm/network/getdnssvraddrs.h`](../../../mars/comm/network/getdnssvraddrs.h)|头文件：getdnssvraddrs|`2864`、`vector`|`2764`、`2779`、`2816`、`2824`、`2859`、`3395`|
|2818|[`mars/comm/network/getgateway.c`](../../../mars/comm/network/getgateway.c)|C 实现：匿名@251|`TargetConditionals.h`、`ctype.h`、`2819`、`net/if.h`、`netinet/in.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/param.h`、`sys/socket.h`、`sys/sysctl.h`、`unistd.h`、`unknwn.h`、`winreg.h`、`winsock2.h`|—|
|2819|[`mars/comm/network/getgateway.h`](../../../mars/comm/network/getgateway.h)|头文件：getgateway|`stdint.h`|`2818`、`2824`、`2859`、`3395`、`3404`|
|2820|[`mars/comm/network/getifaddrs.cc`](../../../mars/comm/network/getifaddrs.cc)|C++ 实现：getifaddrs_ipv4|`arpa/inet.h`、`ifaddrs.h`、`iphlpapi.h`、`2789`、`2821`、`2882`、`2990`、`net/if.h`、`sys/socket.h`、`ws2tcpip.h`|—|
|2821|[`mars/comm/network/getifaddrs.h`](../../../mars/comm/network/getifaddrs.h)|头文件：ifaddrinfo_ipv4_t|`string`、`string.h`、`vector`|`2820`、`2824`、`2835`、`2859`、`3395`|
|2822|[`mars/comm/network/local_routetable.cc`](../../../mars/comm/network/local_routetable.cc)|C++ 实现：bits|`arpa/inet.h`、`err.h`、`errno.h`、`2823`、`2836`、`2990`、`net/if.h`、`net/if_dl.h`、`net/if_types.h`、`net/if_var.h`、`netdb.h`、`netinet/in.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/param.h`、`sys/socket.h`、`sys/sysctl.h`、`sys/time.h`、`time.h`、`unistd.h`|—|
|2823|[`mars/comm/network/local_routetable.h`](../../../mars/comm/network/local_routetable.h)|头文件：local_routetable|`string`|`2822`、`2824`、`2859`|
|2824|[`mars/comm/network/netinfo_util.cc`](../../../mars/comm/network/netinfo_util.cc)|C++ 实现：GetNetworkType|`2815`、`2817`、`2819`、`2821`、`2823`、`2825`、`2844`、`2860`、`2864`、`2882`、`2990`、`vector`|—|
|2825|[`mars/comm/network/netinfo_util.h`](../../../mars/comm/network/netinfo_util.h)|头文件：netinfo_util|`string`、`vector`|`2824`、`3454`|

## mars/comm/objc · 公共运行时 / Apple 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2826|[`mars/comm/objc/Reachability.h`](../../../mars/comm/objc/Reachability.h)|头文件：MarsReachability|`Foundation/Foundation.h`、`SystemConfiguration/SystemConfiguration.h`、`TargetConditionals.h`|`2827`、`2835`|
|2827|[`mars/comm/objc/Reachability.mm`](../../../mars/comm/objc/Reachability.mm)|ObjC++ 实现：MarsReachability|`CoreFoundation/CoreFoundation.h`、`arpa/inet.h`、`ifaddrs.h`、`2826`、`netdb.h`、`netinet/in.h`、`netinet6/in6.h`、`sys/socket.h`|—|
|2828|[`mars/comm/objc/ThreadOperationQueue.h`](../../../mars/comm/objc/ThreadOperationQueue.h)|头文件：ThreadQueue|`Foundation/Foundation.h`|`2829`|
|2829|[`mars/comm/objc/ThreadOperationQueue.mm`](../../../mars/comm/objc/ThreadOperationQueue.mm)|ObjC++ 实现：__CThreadWarp|`2828`、`2837`|—|
|2830|[`mars/comm/objc/data_protect_attr.h`](../../../mars/comm/objc/data_protect_attr.h)|头文件：data_protect_attr|—|`0016`、`0018`、`2831`、`3566`|
|2831|[`mars/comm/objc/data_protect_attr.mm`](../../../mars/comm/objc/data_protect_attr.mm)|ObjC++ 实现：setAttrProtectionNone|`Foundation/Foundation.h`、`TargetConditionals.h`、`2830`|—|
|2832|[`mars/comm/objc/ip_icmp.h`](../../../mars/comm/objc/ip_icmp.h)|头文件：icmp_ra_addr|`sys/appleapiopts.h`|`3404`|
|2833|[`mars/comm/objc/objc_timer.h`](../../../mars/comm/objc/objc_timer.h)|头文件：objc_timer|`sys/types.h`|`2834`、`2835`|
|2834|[`mars/comm/objc/objc_timer.mm`](../../../mars/comm/objc/objc_timer.mm)|ObjC++ 实现：TimerRuner|`Foundation/Foundation.h`、`list`、`2712`、`2804`、`2833`、`2892`|—|
|2835|[`mars/comm/objc/platform_comm.mm`](../../../mars/comm/objc/platform_comm.mm)|ObjC++ 实现：__GetSystemVersion|`CFNetwork/CFProxySupport.h`、`CoreFoundation/CFData.h`、`CoreLocation/CoreLocation.h`、`CoreTelephony/CTCarrier.h`、`CoreTelephony/CTTelephonyNetworkInfo.h`、`CoreWLAN/CWInterface.h`、`CoreWLAN/CWWiFiClient.h`、`Foundation/Foundation.h`、`MacTypes.h`、`NetworkExtension/NetworkExtension.h`、`Security/SecCertificate.h`、`Security/SecPolicy.h`、`Security/SecTrust.h`、`SystemConfiguration/CaptiveNetwork.h`、`TargetConditionals.h`、`UIKit/UIApplication.h`、`functional`、`2804`、`2821`、`2826`、`2833`、`2837`、`2844`、`2892`、`2893`、`2985`、`2990`|—|
|2836|[`mars/comm/objc/route.h`](../../../mars/comm/objc/route.h)|头文件：rt_metrics|`stdint.h`、`sys/appleapiopts.h`、`sys/socket.h`、`sys/types.h`|`2822`|
|2837|[`mars/comm/objc/scope_autoreleasepool.h`](../../../mars/comm/objc/scope_autoreleasepool.h)|头文件：Scope_AutoReleasePool|—|`2829`、`2835`、`2838`、`3564`|
|2838|[`mars/comm/objc/scope_autoreleasepool.mm`](../../../mars/comm/objc/scope_autoreleasepool.mm)|ObjC++ 实现：comm_export_symbols_3|`Foundation/Foundation.h`、`2837`|—|
|2839|[`mars/comm/objc/xlogger_threadinfo.mm`](../../../mars/comm/objc/xlogger_threadinfo.mm)|ObjC++ 实现：xlogger_pid|`Foundation/NSThread.h`、`pthread.h`、`unistd.h`|—|

## mars/comm/ohos · 公共运行时 / 鸿蒙适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2840|[`mars/comm/ohos/platform_comm.cc`](../../../mars/comm/ohos/platform_comm.cc)|C++ 实现：getNetworkInfoCallback|`2844`|—|

## mars/comm/ohos/sys · 公共运行时 / 鸿蒙适配 / sys

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2841|[`mars/comm/ohos/sys/cdefs.h`](../../../mars/comm/ohos/sys/cdefs.h)|头文件：cdefs|—|—|

## mars/comm/owl/mpl · 公共运行时 / owl / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2842|[`mars/comm/owl/mpl/preprocessor.h`](../../../mars/comm/owl/mpl/preprocessor.h)|头文件：preprocessor|—|—|
|2843|[`mars/comm/owl/mpl/typelist.h`](../../../mars/comm/owl/mpl/typelist.h)|头文件：null_t|`cstddef`、`type_traits`、`utility`|`2791`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2844|[`mars/comm/platform_comm.h`](../../../mars/comm/platform_comm.h)|头文件：WifiInfo|`TargetConditionals.h`、`functional`、`2893`、`memory`、`string`|`0025`、`0036`、`2711`、`2725`、`2761`、`2794`、`2824`、`2835`、`2840`、`2845`、`2852`、`2854`、`2859`、`2861`、`2869`、`2871`、`2908`、`2948`、`2955`、`3386`、`3395`、`3411`、`3419`、`3430`、`3432`、`3438`、`3440`、`3446`、`3448`、`3454`、`3456`、`3460`、`3462`、`3465`、`3469`、`3471`、`3478`、`3481`、`3491`、`3498`|
|2845|[`mars/comm/platform_comm_base.cc`](../../../mars/comm/platform_comm_base.cc)|C++ 实现：SetWiFiIdCallBack|`2804`、`2844`、`mutex`、`utility`|—|
|2846|[`mars/comm/projdef.h`](../../../mars/comm/projdef.h)|头文件：projdef|`2933`|—|
|2847|[`mars/comm/ptrbuffer.cc`](../../../mars/comm/ptrbuffer.cc)|C++ 实现：PtrBuffer::PtrBuffer|`2730`、`2848`、`string.h`|—|
|2848|[`mars/comm/ptrbuffer.h`](../../../mars/comm/ptrbuffer.h)|头文件：PtrBuffer|`string.h`、`sys/types.h`|`2733`、`2847`、`3566`、`3568`、`3570`、`3572`、`3574`|
|2849|[`mars/comm/shuffle.h`](../../../mars/comm/shuffle.h)|头文件：random_shuffle|`cstdlib`、`iterator`、`3218`、`utility`|`3399`、`3456`、`3469`|
|2850|[`mars/comm/singleton.cc`](../../../mars/comm/singleton.cc)|C++ 实现：Singleton::ReleaseAll|`2851`|—|
|2851|[`mars/comm/singleton.h`](../../../mars/comm/singleton.h)|头文件：CreateInstanceHelper|`list`、`2220`、`2804`、`2892`、`memory`、`thread`|`0026`、`0029`、`0035`、`2773`、`2850`、`2955`、`3387`、`3389`、`3391`、`3393`、`3408`、`3409`、`3420`、`3430`、`3454`、`3455`、`3461`、`3471`、`3472`、`3484`、`3491`、`3502`、`3510`|

## mars/comm/socket · 公共运行时 / 套接字 I/O

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2852|[`mars/comm/socket/block_socket.cc`](../../../mars/comm/socket/block_socket.cc)|C++ 实现：block_socket_connect|`2732`、`2844`、`2864`、`2867`、`2902`、`2905`、`2990`|`2761`|
|2853|[`mars/comm/socket/block_socket.h`](../../../mars/comm/socket/block_socket.h)|头文件：block_socket|`2882`|`3399`、`3460`、`3462`、`3479`|
|2854|[`mars/comm/socket/complexconnect.cc`](../../../mars/comm/socket/complexconnect.cc)|C++ 实现：ConnectCheckFSM|`algorithm`、`inttypes.h`、`limits.h`、`2741`、`2767`、`2785`、`2844`、`2855`、`2864`、`2867`、`2872`、`2902`、`2990`、`math.h`|`2761`|
|2855|[`mars/comm/socket/complexconnect.h`](../../../mars/comm/socket/complexconnect.h)|头文件：MComplexConnect|`2741`、`2882`、`stddef.h`、`vector`|`2762`、`2854`、`3399`、`3438`、`3460`、`3462`、`3480`|
|2856|[`mars/comm/socket/getsocktcpinfo.cc`](../../../mars/comm/socket/getsocktcpinfo.cc)|C++ 实现：getsocktcpinfo|`2730`、`2857`、`2990`、`string.h`、`sys/socket.h`|—|
|2857|[`mars/comm/socket/getsocktcpinfo.h`](../../../mars/comm/socket/getsocktcpinfo.h)|头文件：getsocktcpinfo|`netinet/in.h`、`netinet/tcp.h`|`2856`、`3438`、`3455`、`3460`、`3462`|
|2858|[`mars/comm/socket/ipv6_address_utils.h`](../../../mars/comm/socket/ipv6_address_utils.h)|头文件：uwp_in6_addr|`mstcpip.h`、`netinet/in.h`|`2863`|
|2859|[`mars/comm/socket/local_ipstack.cc`](../../../mars/comm/socket/local_ipstack.cc)|C++ 实现：sockaddr_union|`Iphlpapi.h`、`WS2tcpip.h`、`WinSock2.h`、`2817`、`2819`、`2821`、`2823`、`2844`、`2860`、`2882`、`2990`、`string`、`strings.h`、`vector`、`winsock.h`|—|
|2860|[`mars/comm/socket/local_ipstack.h`](../../../mars/comm/socket/local_ipstack.h)|头文件：local_ipstack|`string`|`2779`、`2814`、`2824`、`2859`、`2861`、`2864`、`3395`、`3396`、`3438`、`3454`、`3460`、`3462`|
|2861|[`mars/comm/socket/nat64_prefix_util.cc`](../../../mars/comm/socket/nat64_prefix_util.cc)|C++ 实现：GetSuffixZeroCount|`2815`、`2844`、`2860`、`2862`、`2882`、`2886`、`2990`|—|
|2862|[`mars/comm/socket/nat64_prefix_util.h`](../../../mars/comm/socket/nat64_prefix_util.h)|头文件：nat64_prefix_util|`string`|`2861`、`2863`|
|2863|[`mars/comm/socket/socket_address.cc`](../../../mars/comm/socket/socket_address.cc)|C++ 实现：socket_address::socket_address|`2858`、`2862`、`2864`、`2886`、`2990`、`stdio.h`、`string.h`|—|
|2864|[`mars/comm/socket/socket_address.h`](../../../mars/comm/socket/socket_address.h)|头文件：socket_address|`2860`、`2882`、`string.h`|`2761`、`2764`、`2779`、`2817`、`2824`、`2852`、`2854`、`2863`、`2869`、`2872`、`2873`、`2876`、`2877`、`2879`、`3395`、`3397`、`3399`、`3402`、`3404`、`3438`、`3446`、`3460`、`3462`、`3463`、`3473`|
|2865|[`mars/comm/socket/socketbreaker.h`](../../../mars/comm/socket/socketbreaker.h)|头文件：socketbreaker|`../windows/SocketSelect/socketselect2.h`、`2910`|`2913`、`3400`、`3480`|
|2866|[`mars/comm/socket/socketpoll.h`](../../../mars/comm/socket/socketpoll.h)|头文件：socketpoll|`../windows/SocketSelect/socketselect2.h`、`2913`|`2762`、`2915`|
|2867|[`mars/comm/socket/socketselect.h`](../../../mars/comm/socket/socketselect.h)|头文件：socketselect|`../windows/socketselect/socketselect2.h`、`2915`|`2762`、`2852`、`2854`、`2870`、`2871`、`2874`、`2875`、`2878`、`2880`、`3404`、`3405`、`3406`、`3407`、`3410`、`3439`、`3447`、`3459`、`3461`、`3463`|
|2868|[`mars/comm/socket/tcp_fsm_handler.h`](../../../mars/comm/socket/tcp_fsm_handler.h)|头文件：TcpFSMHandler|`2990`|—|
|2869|[`mars/comm/socket/tcpclient.cc`](../../../mars/comm/socket/tcpclient.cc)|C++ 实现：TcpClient::TcpClient|`0133`、`2732`、`2844`、`2864`、`2870`、`2898`、`2900`、`2990`|—|
|2870|[`mars/comm/socket/tcpclient.h`](../../../mars/comm/socket/tcpclient.h)|头文件：MTcpEvent|`list`、`2867`、`2882`、`2892`、`2898`|`2869`|
|2871|[`mars/comm/socket/tcpclient_fsm.cc`](../../../mars/comm/socket/tcpclient_fsm.cc)|C++ 实现：TcpClientFSM::TcpClientFSM|`limits.h`、`2844`、`2867`、`2872`、`2882`、`2902`、`2990`、`stdlib.h`|—|
|2872|[`mars/comm/socket/tcpclient_fsm.h`](../../../mars/comm/socket/tcpclient_fsm.h)|头文件：TcpClientFSM|`2732`、`2864`、`2882`|`2761`、`2854`、`2871`|
|2873|[`mars/comm/socket/tcpserver.cc`](../../../mars/comm/socket/tcpserver.cc)|C++ 实现：TcpServer::TcpServer|`0133`、`2864`、`2874`、`2892`、`2990`、`stdlib.h`|—|
|2874|[`mars/comm/socket/tcpserver.h`](../../../mars/comm/socket/tcpserver.h)|头文件：MTcpServer|`2867`、`2882`、`2891`、`2893`、`2898`|`2873`|
|2875|[`mars/comm/socket/tcpserver_fsm.cc`](../../../mars/comm/socket/tcpserver_fsm.cc)|C++ 实现：TcpServerFSM::TcpServerFSM|`limits.h`、`2867`、`2876`、`2990`、`stdlib.h`|—|
|2876|[`mars/comm/socket/tcpserver_fsm.h`](../../../mars/comm/socket/tcpserver_fsm.h)|头文件：TcpServerFSM|`2732`、`2864`、`2882`、`2892`、`2893`、`2990`|`2875`|
|2877|[`mars/comm/socket/udpclient.cc`](../../../mars/comm/socket/udpclient.cc)|C++ 实现：UdpSendData|`0133`、`2864`、`2878`、`2990`|—|
|2878|[`mars/comm/socket/udpclient.h`](../../../mars/comm/socket/udpclient.h)|头文件：IAsyncUdpClientEvent|`list`、`2732`、`2867`、`2882`、`2893`、`2898`、`string`|`2877`、`2879`、`3467`、`3468`|
|2879|[`mars/comm/socket/udpserver.cc`](../../../mars/comm/socket/udpserver.cc)|C++ 实现：UdpServerSendData|`0133`、`2864`、`2878`、`2880`、`2990`|—|
|2880|[`mars/comm/socket/udpserver.h`](../../../mars/comm/socket/udpserver.h)|头文件：IAsyncUdpServerEvent|`list`、`2732`、`2867`、`2882`、`2892`、`2893`、`2898`、`string`|`2879`|
|2881|[`mars/comm/socket/unix_socket.cc`](../../../mars/comm/socket/unix_socket.cc)|C++ 实现：socket_set_nobio|`asm/ioctls.h`、`fcntl.h`、`2882`、`2930`、`stdio.h`、`string.h`、`windows.h`、`ws2tcpip.h`|—|
|2882|[`mars/comm/socket/unix_socket.h`](../../../mars/comm/socket/unix_socket.h)|头文件：unix_socket|`arpa/inet.h`、`errno.h`、`net/if.h`、`netdb.h`、`netinet/in.h`、`netinet/tcp.h`、`stdint.h`、`sys/select.h`、`sys/socket.h`、`sys/uio.h`、`unistd.h`、`winsock2.h`、`ws2tcpip.h`|`2733`、`2762`、`2764`、`2779`、`2820`、`2824`、`2853`、`2855`、`2859`、`2861`、`2864`、`2870`、`2871`、`2872`、`2874`、`2876`、`2878`、`2880`、`2881`、`2905`、`2913`、`2924`、`2926`、`3395`、`3398`、`3402`、`3405`、`3407`、`3410`、`3438`、`3440`、`3446`、`3447`、`3456`、`3461`、`3462`、`3469`、`3473`、`3474`、`3479`、`3495`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2883|[`mars/comm/stlutil.h`](../../../mars/comm/stlutil.h)|头文件：Exist|`algorithm`、`list`、`map`、`unordered_map`|`2738`|
|2884|[`mars/comm/string_cast.h`](../../../mars/comm/string_cast.h)|头文件：string_cast|`inttypes.h`、`limits`、`2886`、`stdint.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`strings.h`|`2786`、`2990`、`3399`、`3560`|
|2885|[`mars/comm/strutil.cc`](../../../mars/comm/strutil.cc)|C++ 实现：my_equal|`Windows.h`、`algorithm`、`ctype.h`、`locale`、`2886`、`2990`、`openssl/md5.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|2886|[`mars/comm/strutil.h`](../../../mars/comm/strutil.h)|头文件：default_delimiters|`sstream`、`string`、`vector`|`2784`、`2785`、`2810`、`2861`、`2863`、`2884`、`2885`、`2932`、`3399`、`3401`、`3420`、`3456`、`3462`、`3475`、`3566`|

## mars/comm/test_case · 公共运行时 / test_case

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2887|[`mars/comm/test_case/MessageQueue_test.cpp`](../../../mars/comm/test_case/MessageQueue_test.cpp)|C++ 实现：AsyncResult1|`0133`、`2810`、`2898`、`3031`|—|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2888|[`mars/comm/test_memdbg.c.test`](../../../mars/comm/test_memdbg.c.test)|工程文件：test_memdbg.c|—|—|
|2889|[`mars/comm/test_memdbg_cpp.cpp.test`](../../../mars/comm/test_memdbg_cpp.cpp.test)|工程文件：test_memdbg_cpp.cpp|—|—|

## mars/comm/thread · 公共运行时 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2890|[`mars/comm/thread/atomic_oper.h`](../../../mars/comm/thread/atomic_oper.h)|头文件：atomic_dec32|`atomic.h`、`builtins.h`、`c_asm.h`、`intrin.h`、`machine/builtins.h`、`stdint.h`|`2896`、`2916`、`2937`、`3487`、`3491`、`3493`|
|2891|[`mars/comm/thread/condition.h`](../../../mars/comm/thread/condition.h)|头文件：condition|`2916`、`2937`|`2779`、`2814`、`2874`、`2894`、`2920`、`3566`、`3575`|
|2892|[`mars/comm/thread/lock.h`](../../../mars/comm/thread/lock.h)|头文件：lock|`2917`、`2938`|`0021`、`0024`、`0025`、`0035`、`0036`、`2711`、`2716`、`2727`、`2761`、`2764`、`2779`、`2794`、`2802`、`2809`、`2814`、`2834`、`2835`、`2851`、`2870`、`2873`、`2876`、`2880`、`2894`、`2916`、`2924`、`2926`、`2937`、`2948`、`3376`、`3385`、`3408`、`3412`、`3422`、`3438`、`3440`、`3448`、`3452`、`3456`、`3465`、`3470`、`3474`、`3481`、`3566`、`3576`|
|2893|[`mars/comm/thread/mutex.h`](../../../mars/comm/thread/mutex.h)|头文件：mutex|`2918`、`2939`|`0021`、`0024`、`0026`、`0029`、`0035`、`2716`、`2814`、`2835`、`2844`、`2874`、`2876`、`2878`、`2880`、`2917`、`2938`、`2946`、`2948`、`3376`、`3386`、`3400`、`3407`、`3409`、`3412`、`3422`、`3439`、`3441`、`3457`、`3474`、`3482`、`3493`、`3576`|
|2894|[`mars/comm/thread/mutexvector.h`](../../../mars/comm/thread/mutexvector.h)|头文件：MutexVector|`2891`、`2892`|—|
|2895|[`mars/comm/thread/runnable.h`](../../../mars/comm/thread/runnable.h)|头文件：Runnable|—|`2920`、`2941`|
|2896|[`mars/comm/thread/spinlock.h`](../../../mars/comm/thread/spinlock.h)|头文件：SpinLock|`../../arch/powerpc/include/uapi/asm/unistd.h`、`Windows.h`、`libkern/OSAtomic.h`、`2890`、`os/lock.h`、`processthreadsapi.h`、`sched.h`|`2803`、`2917`、`2938`|
|2897|[`mars/comm/thread/test_case.cpp_`](../../../mars/comm/thread/test_case.cpp_)|工程文件：test_case|—|—|
|2898|[`mars/comm/thread/thread.h`](../../../mars/comm/thread/thread.h)|头文件：thread|`2920`、`2941`|`2727`、`2760`、`2779`、`2808`、`2810`、`2814`、`2869`、`2870`、`2874`、`2878`、`2880`、`2887`、`2991`、`3386`、`3400`、`3409`、`3439`、`3441`、`3456`、`3459`、`3463`、`3499`、`3500`、`3502`、`3503`、`3507`、`3509`、`3566`、`3575`、`4253`|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2899|[`mars/comm/tickcount.cc`](../../../mars/comm/tickcount.cc)|C++ 实现：tickcount_t::tickcount_t|`2900`、`2902`|—|
|2900|[`mars/comm/tickcount.h`](../../../mars/comm/tickcount.h)|头文件：tickcountdiff_t|`stdint.h`|`2762`、`2869`、`2899`、`3399`、`3439`、`3470`、`3472`、`3474`、`3484`、`3566`|
|2901|[`mars/comm/time_utils.c`](../../../mars/comm/time_utils.c)|C 实现：gettickcount|`TargetConditionals.h`、`assert.h`、`errno.h`、`fcntl.h`、`linux/ioctl.h`、`mach/kern_return.h`、`mach/mach_time.h`、`2718`、`stdatomic.h`、`stdint.h`、`sys/sysctl.h`、`sys/time.h`、`time.h`、`unistd.h`、`windows.h`|—|
|2902|[`mars/comm/time_utils.h`](../../../mars/comm/time_utils.h)|头文件：time_diff_abs_us|`2936`、`math.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`sys/time.h`、`time.h`|`0016`、`0019`、`0025`、`0035`、`0036`、`2711`、`2727`、`2738`、`2742`、`2761`、`2779`、`2794`、`2809`、`2810`、`2814`、`2852`、`2854`、`2871`、`2899`、`2917`、`2918`、`3387`、`3389`、`3391`、`3393`、`3402`、`3404`、`3410`、`3418`、`3432`、`3434`、`3436`、`3440`、`3446`、`3448`、`3452`、`3456`、`3462`、`3465`、`3467`、`3469`、`3471`、`3476`、`3485`、`3495`、`3566`|
|2903|[`mars/comm/tinyxml2.cc`](../../../mars/comm/tinyxml2.cc)|C++ 实现：Entity|`cstdarg`、`cstddef`、`2904`、`new`、`stdarg.h`、`stddef.h`|`0012`|
|2904|[`mars/comm/tinyxml2.h`](../../../mars/comm/tinyxml2.h)|头文件：StrPair|`android/log.h`、`assert.h`、`cctype`、`climits`、`cstdio`、`cstdlib`、`cstring`、`ctype.h`、`limits.h`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|`0012`、`2903`、`3470`|
|2905|[`mars/comm/unique_resource.h`](../../../mars/comm/unique_resource.h)|头文件：SocketTraits|`2782`、`2882`、`2990`、`utility`|`2852`、`2907`|
|2906|[`mars/comm/unique_resource_factory.cc`](../../../mars/comm/unique_resource_factory.cc)|C++ 实现：string2wstring|`fcntl.h`、`io.h`、`2907`、`stddef.h`、`stringapiset.h`、`sys/stat.h`、`sys/types.h`|—|
|2907|[`mars/comm/unique_resource_factory.h`](../../../mars/comm/unique_resource_factory.h)|头文件：UniqueResourceFactory|`2905`、`sys/socket.h`、`winsock2.h`|`2906`|

## mars/comm/unix · 公共运行时 / Unix 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2908|[`mars/comm/unix/platform_comm.cc`](../../../mars/comm/unix/platform_comm.cc)|C++ 实现：OnPlatformNetworkChange|`2844`、`2985`、`2990`|—|

## mars/comm/unix/socket · 公共运行时 / Unix 适配 / 套接字 I/O

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2909|[`mars/comm/unix/socket/socketbreaker.cc`](../../../mars/comm/unix/socket/socketbreaker.cc)|C++ 实现：SocketBreaker::SocketBreaker|`cstdint`、`fcntl.h`、`2910`、`2990`、`poll.h`、`unistd.h`|—|
|2910|[`mars/comm/unix/socket/socketbreaker.h`](../../../mars/comm/unix/socket/socketbreaker.h)|头文件：SocketBreaker|`mutex`|`2865`、`2909`、`2911`|
|2911|[`mars/comm/unix/socket/socketbreaker_unittest.cc`](../../../mars/comm/unix/socket/socketbreaker_unittest.cc)|C++ 实现：TEST|`2910`、`3031`|—|
|2912|[`mars/comm/unix/socket/socketpoll.cc`](../../../mars/comm/unix/socket/socketpoll.cc)|C++ 实现：PollEvent::PollEvent|`algorithm`、`2730`、`2913`、`2990`|—|
|2913|[`mars/comm/unix/socket/socketpoll.h`](../../../mars/comm/unix/socket/socketpoll.h)|头文件：PollEvent|`map`、`2865`、`2882`、`poll.h`、`vector`|`2866`、`2912`|
|2914|[`mars/comm/unix/socket/socketselect.cc`](../../../mars/comm/unix/socket/socketselect.cc)|C++ 实现：SocketSelect::SocketSelect|`algorithm`、`2915`、`2990`、`poll.h`|—|
|2915|[`mars/comm/unix/socket/socketselect.h`](../../../mars/comm/unix/socket/socketselect.h)|头文件：SocketSelect|`TargetConditionals.h`、`2866`、`sys/event.h`|`2867`、`2914`|

## mars/comm/unix/thread · 公共运行时 / Unix 适配 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2916|[`mars/comm/unix/thread/condition.h`](../../../mars/comm/unix/thread/condition.h)|头文件：Condition|`climits`、`errno.h`、`2730`、`2890`、`2892`、`pthread.h`、`sys/time.h`|`2891`|
|2917|[`mars/comm/unix/thread/lock.h`](../../../mars/comm/unix/thread/lock.h)|头文件：BaseScopedLock|`2730`、`2893`、`2896`、`2902`、`unistd.h`|`2892`|
|2918|[`mars/comm/unix/thread/mutex.h`](../../../mars/comm/unix/thread/mutex.h)|头文件：Mutex|`errno.h`、`2730`、`2902`、`pthread.h`、`stdint.h`、`sys/time.h`|`2893`|
|2919|[`mars/comm/unix/thread/test_case.cpp_`](../../../mars/comm/unix/thread/test_case.cpp_)|工程文件：test_case|—|—|
|2920|[`mars/comm/unix/thread/thread.h`](../../../mars/comm/unix/thread/thread.h)|头文件：ThreadUtil|`errno.h`、`inttypes.h`、`2730`、`2891`、`2895`、`pthread.h`、`signal.h`、`stdlib.h`、`string.h`|`2898`|

## mars/comm/unix · 公共运行时 / Unix 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2921|[`mars/comm/unix/xlogger_threadinfo.cc`](../../../mars/comm/unix/xlogger_threadinfo.cc)|C++ 实现：intmax_t xlogger_pid|`inttypes.h`、`2744`、`sys/syscall.h`、`unistd.h`|—|

## mars/comm · 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2922|[`mars/comm/utils.cmake`](../../../mars/comm/utils.cmake)|构建规则：utils|—|—|
|2923|[`mars/comm/verinfo.h`](../../../mars/comm/verinfo.h)|头文件：verinfo|—|`3566`|

## mars/comm/windows/SocketSelect · 公共运行时 / Windows 适配 / SocketSelect

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2924|[`mars/comm/windows/SocketSelect/SocketSelect2.h`](../../../mars/comm/windows/SocketSelect/SocketSelect2.h)|头文件：SocketSelect|`map`、`2882`、`2892`、`2926`、`2990`、`vector`|—|
|2925|[`mars/comm/windows/SocketSelect/socketbreaker.cc`](../../../mars/comm/windows/SocketSelect/socketbreaker.cc)|C++ 实现：SocketBreaker::SocketBreaker|`2926`、`2990`|—|
|2926|[`mars/comm/windows/SocketSelect/socketbreaker.h`](../../../mars/comm/windows/SocketSelect/socketbreaker.h)|头文件：SocketBreaker|`2882`、`2892`|`2924`、`2925`|
|2927|[`mars/comm/windows/SocketSelect/socketselect2.cc`](../../../mars/comm/windows/SocketSelect/socketselect2.cc)|C++ 实现：__SO_RCVTIMEO|`2990`、`socketselect2.h`|—|

## mars/comm/windows · 公共运行时 / Windows 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2928|[`mars/comm/windows/TssGC.cpp`](../../../mars/comm/windows/TssGC.cpp)|C++ 实现：TssGC::lock|`TlHelp32.h`、`2929`|—|
|2929|[`mars/comm/windows/TssGC.h`](../../../mars/comm/windows/TssGC.h)|头文件：TssResList|`list`、`map`、`set`、`windows.h`、`xthreads.h`|`2928`|
|2930|[`mars/comm/windows/VersionHelpers.h`](../../../mars/comm/windows/VersionHelpers.h)|头文件：IsWindowsVersionOrGreater|`Windows.h`|`2881`|
|2931|[`mars/comm/windows/dirent.h`](../../../mars/comm/windows/dirent.h)|头文件：dirent|`assert.h`、`stdlib.h`、`string.h`、`tchar.h`、`windows.h`|`2944`|
|2932|[`mars/comm/windows/projdef.cc`](../../../mars/comm/windows/projdef.cc)|C++ 实现：mars_fopen_utf8(const char* _path, const char* _model)|`Windows.h`、`2886`、`2933`|—|
|2933|[`mars/comm/windows/projdef.h`](../../../mars/comm/windows/projdef.h)|头文件：tcp_info|`WinSock2.h`、`Windows.h`、`basetsd.h`、`io.h`、`stdint.h`、`stdio.h`、`string.h`、`winapifamily.h`|`2846`、`2932`、`4201`、`4203`、`4205`、`4217`、`4223`、`4252`|

## mars/comm/windows/sys · 公共运行时 / Windows 适配 / sys

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2934|[`mars/comm/windows/sys/cdefs.h`](../../../mars/comm/windows/sys/cdefs.h)|头文件：cdefs|—|`2944`|
|2935|[`mars/comm/windows/sys/time.c`](../../../mars/comm/windows/sys/time.c)|C 实现：gettimeofday|`2936`、`stdio.h`、`windows.h`|—|
|2936|[`mars/comm/windows/sys/time.h`](../../../mars/comm/windows/sys/time.h)|头文件：timespec|`Windows.h`、`winsock2.h`|`2902`、`2935`|

## mars/comm/windows/thread · 公共运行时 / Windows 适配 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2937|[`mars/comm/windows/thread/condition.h`](../../../mars/comm/windows/thread/condition.h)|头文件：Condition|`climits`、`errno.h`、`2363`、`2730`、`2890`、`2892`|`2891`、`2941`|
|2938|[`mars/comm/windows/thread/lock.h`](../../../mars/comm/windows/thread/lock.h)|头文件：BaseScopedLock|`2730`、`2893`、`2896`、`unistd.h`|`2892`|
|2939|[`mars/comm/windows/thread/mutex.h`](../../../mars/comm/windows/thread/mutex.h)|头文件：Mutex|`errno.h`、`2730`、`mutex`|`2893`|
|2940|[`mars/comm/windows/thread/thread-interupte.cpp`](../../../mars/comm/windows/thread/thread-interupte.cpp)|C++ 实现：_REASON_CONTEXT|`Activation.h`、`algorithm`、`atomic`、`0086`、`0378`、`0423`、`1850`、`2364`、`2377`、`2402`、`2432`、`2455`、`2486`、`2489`、`memory`、`mutex`、`process.h`、`stdio.h`、`windows.h`、`windows.system.threading.h`、`wrl\client.h`、`wrl\event.h`、`wrl\ftm.h`、`wrl\wrappers\corewrappers.h`|—|
|2941|[`mars/comm/windows/thread/thread.h`](../../../mars/comm/windows/thread/thread.h)|头文件：ThreadUtil|`errno.h`、`2730`、`2895`、`2937`、`3152`、`stdlib.h`、`xtimec.h`|`2898`|
|2942|[`mars/comm/windows/thread/tss.h`](../../../mars/comm/windows/thread/tss.h)|头文件：TssValuePack|`TssGC.h`、`2730`、`thr/threads.h`|—|

## mars/comm/windows · 公共运行时 / Windows 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2943|[`mars/comm/windows/unistd.cpp`](../../../mars/comm/windows/unistd.cpp)|C++ 实现：thread_sleep|`chrono`、`2944`、`thread`|—|
|2944|[`mars/comm/windows/unistd.h`](../../../mars/comm/windows/unistd.h)|头文件：unistd|`io.h`、`2931`、`2934`、`process.h`|`2943`|
|2945|[`mars/comm/windows/uwp_compatible.cpp`](../../../mars/comm/windows/uwp_compatible.cpp)|C++ 实现：toWcsForPath(const char* src, int len)|`atlbase.h`、`windows.h`|—|

## mars/comm/windows/win32 · 公共运行时 / Windows 适配 / win32

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2946|[`mars/comm/windows/win32/NetUtil.cpp`](../../../mars/comm/windows/win32/NetUtil.cpp)|C++ 实现：w2c(char* pcstr, size_t len, const wchar_t* pwstr)|`Winhttp.h`、`iostream`、`map`、`2712`、`2893`、`string`、`windows.h`|—|
|2947|[`mars/comm/windows/win32/NetUtil.h`](../../../mars/comm/windows/win32/NetUtil.h)|头文件：NetUtil|`Windows.h`、`string`|`2948`|
|2948|[`mars/comm/windows/win32/platform_comm.cpp`](../../../mars/comm/windows/win32/platform_comm.cpp)|C++ 实现：getProxyInfo|`functional`、`2844`、`2892`、`2893`、`2947`、`2985`、`2990`、`string`|—|
|2949|[`mars/comm/windows/win32/winhttp.h`](../../../mars/comm/windows/win32/winhttp.h)|头文件：WINHTTP_ASYNC_RESULT|`WinInet.h`、`poppack.h`、`pshpack4.h`、`pshpack8.h`|—|

## mars/comm/windows/wp8/PlatformComm · 公共运行时 / Windows 适配 / wp8 / PlatformComm

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2950|[`mars/comm/windows/wp8/PlatformComm/CallbackImpl_Comm.cs`](../../../mars/comm/windows/wp8/PlatformComm/CallbackImpl_Comm.cs)|工程文件：CallbackImpl_Comm|—|—|
|2951|[`mars/comm/windows/wp8/PlatformComm/PlatformComm.csproj`](../../../mars/comm/windows/wp8/PlatformComm/PlatformComm.csproj)|工程文件：PlatformComm|—|—|

## mars/comm/windows/wp8/PlatformComm/Properties · 公共运行时 / Windows 适配 / wp8 / PlatformComm / Properties

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2952|[`mars/comm/windows/wp8/PlatformComm/Properties/AssemblyInfo.cs`](../../../mars/comm/windows/wp8/PlatformComm/Properties/AssemblyInfo.cs)|工程文件：AssemblyInfo|—|—|

## mars/comm/windows/wp8 · 公共运行时 / Windows 适配 / wp8

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2953|[`mars/comm/windows/wp8/platform_comm.cpp`](../../../mars/comm/windows/wp8/platform_comm.cpp)|C++ 实现：isWifi|`comm\platform_comm.h`、`comm\xlogger\xlogger.h`、`2955`、`2956`|—|
|2954|[`mars/comm/windows/wp8/runtime_comm.cpp`](../../../mars/comm/windows/wp8/runtime_comm.cpp)|C++ 实现：Cs2Runtime_Comm::OnAlarm|`2712`、`2955`|—|
|2955|[`mars/comm/windows/wp8/runtime_comm.h`](../../../mars/comm/windows/wp8/runtime_comm.h)|头文件：sealed|`../../log/loglogic/log_logic.h`、`appender.h`、`2712`、`2844`、`2851`、`xlogger.h`|`2953`、`2954`|
|2956|[`mars/comm/windows/wp8/runtime_utils.h`](../../../mars/comm/windows/wp8/runtime_utils.h)|头文件：toMbs(char* dst, const wchar_t* src, int len)|`stddef.h`、`string`|`2953`|

## mars/comm/windows · 公共运行时 / Windows 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2957|[`mars/comm/windows/xlogger_threadinfo.cpp`](../../../mars/comm/windows/xlogger_threadinfo.cpp)|C++ 实现：xlogger_pid|`2994`、`stdint.h`、`windows.h`|—|

## mars/comm/windows/zlib · 公共运行时 / Windows 适配 / zlib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2958|[`mars/comm/windows/zlib/compress.c`](../../../mars/comm/windows/zlib/compress.c)|C 实现：compress2|`2980`|—|
|2959|[`mars/comm/windows/zlib/crc32.c`](../../../mars/comm/windows/zlib/crc32.c)|C 实现：make_crc_table|`2960`、`2982`、`stdio.h`|—|
|2960|[`mars/comm/windows/zlib/crc32.h`](../../../mars/comm/windows/zlib/crc32.h)|头文件：crc32|—|`2959`|
|2961|[`mars/comm/windows/zlib/deflate.c`](../../../mars/comm/windows/zlib/deflate.c)|C 实现：config_s|`2962`|—|
|2962|[`mars/comm/windows/zlib/deflate.h`](../../../mars/comm/windows/zlib/deflate.h)|头文件：ct_data_s|`2982`|`2961`、`2976`|
|2963|[`mars/comm/windows/zlib/gzclose.c`](../../../mars/comm/windows/zlib/gzclose.c)|C 实现：gzclose|`2964`|—|
|2964|[`mars/comm/windows/zlib/gzguts.h`](../../../mars/comm/windows/zlib/gzguts.h)|头文件：gz_state|`errno.h`、`io.h`、`limits.h`、`2980`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`windows.h`|`2963`、`2965`、`2966`、`2967`、`2981`|
|2965|[`mars/comm/windows/zlib/gzlib.c`](../../../mars/comm/windows/zlib/gzlib.c)|C 实现：gz_reset|`fcntl.h`、`2964`|—|
|2966|[`mars/comm/windows/zlib/gzread.c`](../../../mars/comm/windows/zlib/gzread.c)|C 实现：gz_load|`2964`|—|
|2967|[`mars/comm/windows/zlib/gzwrite.c`](../../../mars/comm/windows/zlib/gzwrite.c)|C 实现：gz_init|`2964`、`stdarg.h`|—|
|2968|[`mars/comm/windows/zlib/infback.c`](../../../mars/comm/windows/zlib/infback.c)|C 实现：inflateBackInit_|`2970`、`2971`、`2973`、`2975`、`2982`|—|
|2969|[`mars/comm/windows/zlib/inffast.c`](../../../mars/comm/windows/zlib/inffast.c)|C 实现：inflate_fast|`2970`、`2973`、`2975`、`2982`|—|
|2970|[`mars/comm/windows/zlib/inffast.h`](../../../mars/comm/windows/zlib/inffast.h)|头文件：inffast|—|`2968`、`2969`、`2972`|
|2971|[`mars/comm/windows/zlib/inffixed.h`](../../../mars/comm/windows/zlib/inffixed.h)|头文件：inffixed|—|`2968`、`2972`|
|2972|[`mars/comm/windows/zlib/inflate.c`](../../../mars/comm/windows/zlib/inflate.c)|C 实现：inflateResetKeep|`2970`、`2971`、`2973`、`2975`、`2982`、`stdio.h`|—|
|2973|[`mars/comm/windows/zlib/inflate.h`](../../../mars/comm/windows/zlib/inflate.h)|头文件：inflate_state|—|`2968`、`2969`、`2972`|
|2974|[`mars/comm/windows/zlib/inftrees.c`](../../../mars/comm/windows/zlib/inftrees.c)|C 实现：inflate_table|`2975`、`2982`|—|
|2975|[`mars/comm/windows/zlib/inftrees.h`](../../../mars/comm/windows/zlib/inftrees.h)|头文件：code|—|`2968`、`2969`、`2972`、`2974`|
|2976|[`mars/comm/windows/zlib/trees.c`](../../../mars/comm/windows/zlib/trees.c)|C 实现：static_tree_desc_s|`ctype.h`、`2962`、`2977`、`stdio.h`|—|
|2977|[`mars/comm/windows/zlib/trees.h`](../../../mars/comm/windows/zlib/trees.h)|头文件：trees|—|`2976`|
|2978|[`mars/comm/windows/zlib/uncompr.c`](../../../mars/comm/windows/zlib/uncompr.c)|C 实现：uncompress|`2980`|—|
|2979|[`mars/comm/windows/zlib/zconf.h`](../../../mars/comm/windows/zlib/zconf.h)|头文件：zconf|`limits.h`、`stddef.h`、`unistd.h`、`unixio.h`、`windows.h`|`2980`|
|2980|[`mars/comm/windows/zlib/zlib.h`](../../../mars/comm/windows/zlib/zlib.h)|头文件：z_stream_s|`2979`|`2958`、`2964`、`2978`、`2982`|
|2981|[`mars/comm/windows/zlib/zutil.c`](../../../mars/comm/windows/zlib/zutil.c)|C 实现：internal_state|`2964`、`2982`|—|
|2982|[`mars/comm/windows/zlib/zutil.h`](../../../mars/comm/windows/zlib/zutil.h)|头文件：zutil|`alloc.h`、`malloc.h`、`2980`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`unix.h`|`2959`、`2962`、`2968`、`2969`、`2972`、`2974`、`2981`|

## mars/comm/xlogger · 公共运行时 / 日志前端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2983|[`mars/comm/xlogger/android_xlog.h`](../../../mars/comm/xlogger/android_xlog.h)|头文件：__ComLogV|`2994`|`4652`|
|2984|[`mars/comm/xlogger/loginfo_extract.c`](../../../mars/comm/xlogger/loginfo_extract.c)|C 实现：ExtractFileName(const char* _path)|`2985`、`stddef.h`、`string.h`|—|
|2985|[`mars/comm/xlogger/loginfo_extract.h`](../../../mars/comm/xlogger/loginfo_extract.h)|头文件：loginfo_extract|—|`2835`、`2908`、`2948`、`2984`、`3562`、`3564`、`3568`、`3577`|
|2986|[`mars/comm/xlogger/preprocessor.h`](../../../mars/comm/xlogger/preprocessor.h)|头文件：preprocessor|—|`2990`|
|2987|[`mars/comm/xlogger/test.cpp_`](../../../mars/comm/xlogger/test.cpp_)|工程文件：test|—|—|
|2988|[`mars/comm/xlogger/test_for_c.c_`](../../../mars/comm/xlogger/test_for_c.c_)|工程文件：test_for_c|—|—|
|2989|[`mars/comm/xlogger/xlogger.cc`](../../../mars/comm/xlogger/xlogger.cc)|C++ 实现：XLogger::XLogger|`2990`|—|
|2990|[`mars/comm/xlogger/xlogger.h`](../../../mars/comm/xlogger/xlogger.h)|头文件：XLOGGER_STATIC_ASSERTION_FAILURE<true>|`assert.h`、`2884`、`2986`、`2994`、`stdlib.h`、`string`、`sys/cdefs.h`、`sys/time.h`|`0016`、`0018`、`0021`、`0024`、`0025`、`0035`、`2699`、`2712`、`2714`、`2716`、`2725`、`2727`、`2735`、`2738`、`2742`、`2746`、`2761`、`2764`、`2775`、`2779`、`2784`、`2794`、`2796`、`2806`、`2808`、`2810`、`2814`、`2820`、`2822`、`2824`、`2835`、`2852`、`2854`、`2856`、`2859`、`2861`、`2863`、`2868`、`2869`、`2871`、`2873`、`2875`、`2876`、`2877`、`2879`、`2885`、`2905`、`2908`、`2909`、`2912`、`2914`、`2924`、`2925`、`2927`、`2948`、`2989`、`3072`、`3374`、`3376`、`3381`、`3383`、`3385`、`3387`、`3389`、`3391`、`3393`、`3395`、`3397`、`3399`、`3400`、`3401`、`3402`、`3404`、`3406`、`3408`、`3410`、`3411`、`3419`、`3420`、`3422`、`3424`、`3425`、`3430`、`3432`、`3434`、`3436`、`3438`、`3440`、`3442`、`3446`、`3448`、`3450`、`3452`、`3454`、`3456`、`3458`、`3460`、`3462`、`3465`、`3467`、`3469`、`3471`、`3474`、`3475`、`3476`、`3478`、`3479`、`3481`、`3483`、`3485`、`3489`、`3491`、`3493`、`3563`、`3564`、`3577`、`3578`、`4137`、`4218`、`4222`、`4652`、`4799`|
|2991|[`mars/comm/xlogger/xlogger_category.cc`](../../../mars/comm/xlogger/xlogger_category.cc)|C++ 实现：XloggerCategory::NewInstance( uintptr_t _appender, std::function<void(const XLoggerInfo* _info, cons|`functional`、`2898`、`2992`|—|
|2992|[`mars/comm/xlogger/xlogger_category.h`](../../../mars/comm/xlogger/xlogger_category.h)|头文件：XloggerCategory|`functional`、`2994`|`2991`、`3576`|
|2993|[`mars/comm/xlogger/xloggerbase.c`](../../../mars/comm/xlogger/xloggerbase.c)|C 实现：xlogger_Level|`2744`、`2994`、`stdio.h`|—|
|2994|[`mars/comm/xlogger/xloggerbase.h`](../../../mars/comm/xlogger/xloggerbase.h)|头文件：XLoggerInfo_t|`stdarg.h`、`stdint.h`、`sys/time.h`、`time.h`|`2729`、`2784`、`2957`、`2983`、`2990`、`2992`、`2993`、`3557`、`3562`、`3565`、`3566`、`3567`、`3568`、`3575`、`4207`、`4648`、`4652`|

## mars · 跨平台构建与 SDK 组装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2995|[`mars/cppcheck_project_scan.bat`](../../../mars/cppcheck_project_scan.bat)|批处理：cppcheck_project_scan|—|—|
|2996|[`mars/cpplint_project_scan.bat`](../../../mars/cpplint_project_scan.bat)|批处理：cpplint_project_scan|—|—|
|3058|[`mars/gradle.properties`](../../../mars/gradle.properties)|属性配置：gradle|—|—|

## mars/gradle · 构建与发布

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3059|[`mars/gradle/WeChatNativeDepend.gradle`](../../../mars/gradle/WeChatNativeDepend.gradle)|构建配置：WeChatNativeDepend|—|—|
|3060|[`mars/gradle/WeChatPublish.gradle`](../../../mars/gradle/WeChatPublish.gradle)|构建配置：WeChatPublish|—|—|

## mars/gradle/wrapper · 构建与发布 / Gradle 引导

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3061|[`mars/gradle/wrapper/gradle-wrapper.jar`](../../../mars/gradle/wrapper/gradle-wrapper.jar)|Java 归档：gradle-wrapper|—|—|
|3062|[`mars/gradle/wrapper/gradle-wrapper.properties`](../../../mars/gradle/wrapper/gradle-wrapper.properties)|属性配置：gradle-wrapper|—|—|

## mars · 跨平台构建与 SDK 组装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3063|[`mars/gradlew`](../../../mars/gradlew)|工程文件：gradlew|—|—|
|3064|[`mars/gradlew.bat`](../../../mars/gradlew.bat)|批处理：gradlew|—|—|
|3065|[`mars/ios.toolchain.cmake`](../../../mars/ios.toolchain.cmake)|构建规则：ios.toolchain|—|—|

## mars/libraries · SDK 分发

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3066|[`mars/libraries/Readme.md`](../../../mars/libraries/Readme.md)|说明文档：Readme|—|—|

## mars/libraries/mars_android_sdk · SDK 分发 / 完整 Android SDK

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3067|[`mars/libraries/mars_android_sdk/build.gradle`](../../../mars/libraries/mars_android_sdk/build.gradle)|构建配置：build|—|`3413`|
|3068|[`mars/libraries/mars_android_sdk/gradle.properties`](../../../mars/libraries/mars_android_sdk/gradle.properties)|属性配置：gradle|—|—|

## mars/libraries/mars_android_sdk/jni · SDK 分发 / 完整 Android SDK / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3069|[`mars/libraries/mars_android_sdk/jni/JNI_OnLoad.cc`](../../../mars/libraries/mars_android_sdk/jni/JNI_OnLoad.cc)|C++ 实现：MyExceptionHandler|`2791`、`2795`、`2799`、`2803`|—|
|3070|[`mars/libraries/mars_android_sdk/jni/export.exp`](../../../mars/libraries/mars_android_sdk/jni/export.exp)|工程文件：export|—|—|
|3071|[`mars/libraries/mars_android_sdk/jni/import.cc`](../../../mars/libraries/mars_android_sdk/jni/import.cc)|C++ 实现：ImportLibs|—|—|
|3072|[`mars/libraries/mars_android_sdk/jni/longlink_packer.cc`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc)|C++ 实现：__STNetMsgXpHeader|`arpa/inet.h`、`2732`、`2990`、`3074`、`3488`、`3578`|—|
|3073|[`mars/libraries/mars_android_sdk/jni/longlink_packer.cc.rewriteme`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.cc.rewriteme)|工程文件：longlink_packer.cc|—|—|
|3074|[`mars/libraries/mars_android_sdk/jni/longlink_packer.h`](../../../mars/libraries/mars_android_sdk/jni/longlink_packer.h)|头文件：longlink_tracker|`functional`、`stdint.h`、`stdlib.h`|`3072`|
|3075|[`mars/libraries/mars_android_sdk/jni/shortlink_packer.cc`](../../../mars/libraries/mars_android_sdk/jni/shortlink_packer.cc)|C++ 实现：shortlink_packer|`2785`、`3077`|—|
|3076|[`mars/libraries/mars_android_sdk/jni/shortlink_packer.cc.rewriteme`](../../../mars/libraries/mars_android_sdk/jni/shortlink_packer.cc.rewriteme)|工程文件：shortlink_packer.cc|—|—|
|3077|[`mars/libraries/mars_android_sdk/jni/shortlink_packer.h`](../../../mars/libraries/mars_android_sdk/jni/shortlink_packer.h)|头文件：shortlink_tracker|`map`、`string`|`3075`|
|3078|[`mars/libraries/mars_android_sdk/jni/stnproto_logic.h`](../../../mars/libraries/mars_android_sdk/jni/stnproto_logic.h)|头文件：stnproto_logic|`stdint.h`|—|

## mars/libraries/mars_android_sdk · SDK 分发 / 完整 Android SDK

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3079|[`mars/libraries/mars_android_sdk/proguard-rules.pro`](../../../mars/libraries/mars_android_sdk/proguard-rules.pro)|混淆规则：proguard-rules|—|—|

## mars/libraries/mars_android_sdk/src/main · SDK 分发 / 完整 Android SDK

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3080|[`mars/libraries/mars_android_sdk/src/main/AndroidManifest.xml`](../../../mars/libraries/mars_android_sdk/src/main/AndroidManifest.xml)|XML 定义：AndroidManifest|—|—|

## mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars · SDK 分发 / 完整 Android SDK

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3081|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/BaseEvent.java)|Java 类型：BaseEvent|`android.content.BroadcastReceiver`、`android.content.Context`、`android.content.Intent`、`android.net.ConnectivityManager`、`android.net.NetworkInfo`、`android.net.wifi.WifiInfo`、`android.net.wifi.WifiManager`、`android.util.Log`|`3082`、`4636`|
|3082|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars.java)|Java 类型：SDK 生命周期|`android.content.Context`、`android.os.Handler`、`java.util.ArrayList`、`java.util.Arrays`、`3081`、`3083`、`3090`、`3099`|`3092`、`3096`、`4633`|
|3083|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/Mars2ManagerBootstrap.java)|Java 类型：注册 Mars 2 管理器|`android.content.Context`、`3084`、`3085`、`3093`、`3095`、`3097`|`3082`|

## mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app · SDK 分发 / 完整 Android SDK / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3084|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppLogic.java)|Java 类型：AppLogic|—|`3083`、`3085`、`4501`、`4627`、`4633`、`4636`|
|3085|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/AppManager.java)|Java 类型：AppManager|`3084`、`3086`|`3083`|
|3086|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/Context.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/app/Context.java)|Java 类型：Context|—|`3085`、`3093`、`3097`|

## mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm · SDK 分发 / 完整 Android SDK / 公共运行时

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3087|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/Alarm.java)|Java 类型：Alarm|`android.app.AlarmManager`、`android.app.PendingIntent`、`android.content.BroadcastReceiver`、`android.content.Context`、`android.content.Intent`、`android.content.IntentFilter`、`android.os.Build`、`android.os.Process`、`android.os.SystemClock`、`java.util.Comparator`、`java.util.Iterator`、`java.util.TreeSet`、`3091`、`3099`|`3090`|
|3088|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetStatusUtil.java)|Java 类型：NetStatusUtil|`android.content.ComponentName`、`android.content.Context`、`android.content.Intent`、`android.content.pm.ActivityInfo`、`android.content.pm.PackageInfo`、`android.content.pm.PackageManager`、`android.content.pm.ResolveInfo`、`android.net.ConnectivityManager`、`android.net.NetworkInfo`、`android.net.wifi.WifiInfo`、`android.net.wifi.WifiManager`、`android.provider.Settings`、`android.telephony.PhoneStateListener`、`android.telephony.SignalStrength`、`android.telephony.TelephonyManager`、`java.util.List`、`3099`|`3090`|
|3089|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/NetworkSignalUtil.java)|Java 类型：NetworkSignalUtil|`android.content.Context`、`android.net.wifi.WifiInfo`、`android.net.wifi.WifiManager`、`android.telephony.PhoneStateListener`、`android.telephony.SignalStrength`、`android.telephony.TelephonyManager`|`3090`|
|3090|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/PlatformComm.java)|Java 类型：PlatformComm|`android.content.Context`、`android.net.ConnectivityManager`、`android.net.NetworkInfo`、`android.net.Proxy`、`android.net.wifi.WifiManager`、`android.os.Handler`、`android.telephony.TelephonyManager`、`android.util.Log`、`3087`、`3088`、`3089`、`3091`|`3082`|
|3091|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/comm/WakerLock.java)|Java 类型：WakerLock|`android.content.Context`、`android.os.Handler`、`android.os.PowerManager`|`3087`、`3090`|

## mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt · SDK 分发 / 完整 Android SDK / 网络诊断

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3092|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtLogic.java)|Java 类型：SdtLogic|`java.util.ArrayList`、`3082`|`4517`、`4633`、`4636`|
|3093|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SdtManager.java)|Java 类型：SdtManager|`3086`|`3083`|
|3094|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/sdt/SignalDetectResult.java)|Java 类型：SignalDetectResult|`java.util.Arrays`|`4513`、`4517`|

## mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn · SDK 分发 / 完整 Android SDK / 信令任务调度

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3095|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/Mars2StnManagerCallBack.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/Mars2StnManagerCallBack.java)|Java 类型：回接旧版 STN 回调|`java.io.ByteArrayOutputStream`、`3096`、`3097`|`3083`|
|3096|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnLogic.java)|Java 类型：声明任务和 JNI 入口|`java.io.ByteArrayOutputStream`、`java.util.ArrayList`、`java.util.HashMap`、`java.util.Map`、`java.util.concurrent.atomic.AtomicInteger`、`3082`|`3095`、`3097`、`4493`、`4501`、`4626`、`4629`、`4633`、`4636`|
|3097|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/StnManager.java)|Java 类型：StnManager|`java.io.ByteArrayOutputStream`、`3086`、`3096`|`3083`、`3095`|
|3098|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/stn/TaskProfile.java)|Java 类型：TaskProfile|`java.util.Arrays`|`4513`、`4519`|

## mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog · SDK 分发 / 完整 Android SDK / 日志采集与写入

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3099|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Log.java)|Java 类型：Log|`android.content.Context`、`android.os.Handler`、`android.os.Looper`、`android.os.Process`、`android.widget.Toast`、`java.util.HashMap`、`java.util.Map`|`3082`、`3087`、`3088`、`3100`|
|3100|[`mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java`](../../../mars/libraries/mars_android_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java)|Java 类型：Xlog|`com.tencent.mars.xlog.Xlog.AppednerModeAsync`、`com.tencent.mars.xlog.Xlog.LEVEL_INFO`、`3099`|—|

## mars/libraries/mars_xlog_sdk · SDK 分发 / 独立日志 SDK

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3101|[`mars/libraries/mars_xlog_sdk/build.gradle`](../../../mars/libraries/mars_xlog_sdk/build.gradle)|构建配置：build|—|`3413`|
|3102|[`mars/libraries/mars_xlog_sdk/gradle.properties`](../../../mars/libraries/mars_xlog_sdk/gradle.properties)|属性配置：gradle|—|—|

## mars/libraries/mars_xlog_sdk/jni · SDK 分发 / 独立日志 SDK / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3103|[`mars/libraries/mars_xlog_sdk/jni/import.cc`](../../../mars/libraries/mars_xlog_sdk/jni/import.cc)|C++ 实现：ImportLibs|—|—|

## mars/libraries/mars_xlog_sdk · SDK 分发 / 独立日志 SDK

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3104|[`mars/libraries/mars_xlog_sdk/proguard-rules.pro`](../../../mars/libraries/mars_xlog_sdk/proguard-rules.pro)|混淆规则：proguard-rules|—|—|

## mars/libraries/mars_xlog_sdk/src/main · SDK 分发 / 独立日志 SDK

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3105|[`mars/libraries/mars_xlog_sdk/src/main/AndroidManifest.xml`](../../../mars/libraries/mars_xlog_sdk/src/main/AndroidManifest.xml)|XML 定义：AndroidManifest|—|—|

## mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog · SDK 分发 / 独立日志 SDK / 日志采集与写入

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3106|[`mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Log.java)|Java 类型：Log|`android.content.Context`、`android.os.Handler`、`android.os.Looper`、`android.os.Process`、`android.widget.Toast`、`java.util.HashMap`、`java.util.Map`|`3107`|
|3107|[`mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java`](../../../mars/libraries/mars_xlog_sdk/src/main/java/com/tencent/mars/xlog/Xlog.java)|Java 类型：Xlog|`3106`|—|

## mars/lint · 源码规范检查

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3108|[`mars/lint/AStyle.exe`](../../../mars/lint/AStyle.exe)|工程文件：AStyle|—|—|
|3109|[`mars/lint/Artistic Style.mhtml`](../../../mars/lint/Artistic%20Style.mhtml)|工程文件：Artistic Style|—|—|
|3110|[`mars/lint/Clang-Format Style Options - Clang 3.7 documentation.mhtml`](../../../mars/lint/Clang-Format%20Style%20Options%20-%20Clang%203.7%20documentation.mhtml)|工程文件：Clang-Format Style Options - Clang 3.7 documentation|—|—|

## mars/lint/Cppcheck/cfg · 源码规范检查 / Cppcheck / cfg

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3111|[`mars/lint/Cppcheck/cfg/avr.cfg`](../../../mars/lint/Cppcheck/cfg/avr.cfg)|规则配置：avr|—|—|
|3112|[`mars/lint/Cppcheck/cfg/gtk.cfg`](../../../mars/lint/Cppcheck/cfg/gtk.cfg)|规则配置：gtk|—|—|
|3113|[`mars/lint/Cppcheck/cfg/posix.cfg`](../../../mars/lint/Cppcheck/cfg/posix.cfg)|规则配置：posix|—|—|
|3114|[`mars/lint/Cppcheck/cfg/qt.cfg`](../../../mars/lint/Cppcheck/cfg/qt.cfg)|规则配置：qt|—|—|
|3115|[`mars/lint/Cppcheck/cfg/sdl.cfg`](../../../mars/lint/Cppcheck/cfg/sdl.cfg)|规则配置：sdl|—|—|
|3116|[`mars/lint/Cppcheck/cfg/std.cfg`](../../../mars/lint/Cppcheck/cfg/std.cfg)|规则配置：std|—|—|
|3117|[`mars/lint/Cppcheck/cfg/windows.cfg`](../../../mars/lint/Cppcheck/cfg/windows.cfg)|规则配置：windows|—|—|

## mars/lint/Cppcheck · 源码规范检查 / Cppcheck

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3118|[`mars/lint/Cppcheck/cppcheck-core.dll`](../../../mars/lint/Cppcheck/cppcheck-core.dll)|工程文件：cppcheck-core|—|—|
|3119|[`mars/lint/Cppcheck/cppcheck.exe`](../../../mars/lint/Cppcheck/cppcheck.exe)|工程文件：cppcheck|—|—|

## mars/lint · 源码规范检查

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3120|[`mars/lint/astyle.opt`](../../../mars/lint/astyle.opt)|工程文件：astyle|—|—|
|3121|[`mars/lint/cpplint.py`](../../../mars/lint/cpplint.py)|Python 脚本：_IncludeState|`codecs`、`copy`、`getopt`、`math`、`os`、`re`、`sre_compile`、`string`、`sys`、`unicodedata`|`3124`|
|3122|[`mars/lint/cpplint_custom_rules.py`](../../../mars/lint/cpplint_custom_rules.py)|Python 脚本：get_scan_paths|`os`|`3124`|
|3123|[`mars/lint/cpplint_error_fix.py`](../../../mars/lint/cpplint_error_fix.py)|Python 脚本：__ErrorInfo|`codecs`、`os`、`platform`、`re`、`sre_compile`、`stat`、`sys`|—|
|3124|[`mars/lint/cpplint_project_scan.py`](../../../mars/lint/cpplint_project_scan.py)|Python 脚本：cpplint_ex|`codecs`、`3121`、`3122`、`os`、`platform`、`stat`、`sys`、`xml`、`xml.dom`|—|

## mars/mars-log-mac.xcodeproj · 跨平台构建与 SDK 组装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3125|[`mars/mars-log-mac.xcodeproj/project.pbxproj`](../../../mars/mars-log-mac.xcodeproj/project.pbxproj)|Xcode 工程：project|—|—|

## mars/mars-log-mac.xcodeproj/project.xcworkspace · 跨平台构建与 SDK 组装 / project.xcworkspace

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3126|[`mars/mars-log-mac.xcodeproj/project.xcworkspace/contents.xcworkspacedata`](../../../mars/mars-log-mac.xcodeproj/project.xcworkspace/contents.xcworkspacedata)|工程文件：contents|—|—|

## mars · 跨平台构建与 SDK 组装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3127|[`mars/mars_utils.py`](../../../mars/mars_utils.py)|Python 脚本：bcolors|`glob`、`hashlib`、`os`、`shutil`、`subprocess`、`time`、`typing`|`2701`、`2702`、`2703`、`2704`、`2705`|

## mars/sdt · 网络诊断

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3371|[`mars/sdt/CMakeLists.txt`](../../../mars/sdt/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`4209`|
|3372|[`mars/sdt/compiler_util.h`](../../../mars/sdt/compiler_util.h)|头文件：compiler_util|—|—|
|3373|[`mars/sdt/constants.h`](../../../mars/sdt/constants.h)|头文件：constants|—|`3379`、`3381`、`3387`、`3389`、`3391`、`3393`、`3399`、`3402`、`3404`、`3408`、`3409`、`3452`|

## mars/sdt/jni · 网络诊断 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3374|[`mars/sdt/jni/com_tencent_mars_sdt_SdtLogic_C2Java.cc`](../../../mars/sdt/jni/com_tencent_mars_sdt_SdtLogic_C2Java.cc)|C++ 实现：SetSdtNativeCallback|`jni.h`、`2732`、`2744`、`2797`、`2799`、`2801`、`2803`、`2990`、`3379`、`3380`、`vector`|—|
|3375|[`mars/sdt/jni/com_tencent_mars_sdt_SdtLogic_Java2C.cc`](../../../mars/sdt/jni/com_tencent_mars_sdt_SdtLogic_Java2C.cc)|C++ 实现：Java_com_tencent_mars_sdt_SdtLogic_getLoadLibraries|`jni.h`、`0031`、`2801`、`3382`|—|
|3376|[`mars/sdt/jni/sdt_manager_callback_wrapper.cc`](../../../mars/sdt/jni/sdt_manager_callback_wrapper.cc)|C++ 实现：SdtManagerJniCallback::SdtManagerJniCallback|`2791`、`2799`、`2892`、`2893`、`2990`、`3377`、`3379`、`vector`|—|
|3377|[`mars/sdt/jni/sdt_manager_callback_wrapper.h`](../../../mars/sdt/jni/sdt_manager_callback_wrapper.h)|头文件：SdtManagerJniCallback|`jni.h`、`3380`|`3376`、`3378`|
|3378|[`mars/sdt/jni/sdt_manager_wrapper.cc`](../../../mars/sdt/jni/sdt_manager_wrapper.cc)|C++ 实现：JniSdtManager|`0031`、`2791`、`2793`、`3377`、`3380`、`3384`|—|

## mars/sdt · 网络诊断

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3379|[`mars/sdt/netchecker_profile.h`](../../../mars/sdt/netchecker_profile.h)|头文件：CheckResultProfile|`map`、`3373`、`3380`、`stdint.h`、`string`、`vector`|`3374`、`3376`、`3409`|
|3380|[`mars/sdt/sdt.h`](../../../mars/sdt/sdt.h)|头文件：CheckIPPort|`map`、`memory`、`stdint.h`、`stdlib.h`、`string`、`vector`|`3374`、`3377`、`3378`、`3379`、`3382`、`3384`、`3386`、`3388`、`3390`、`3392`、`3394`、`3407`、`3409`、`3452`|
|3381|[`mars/sdt/sdt_logic.cc`](../../../mars/sdt/sdt_logic.cc)|C++ 实现：onCreate|`0031`、`0032`、`2698`、`2737`、`2990`、`3373`、`3382`、`3384`、`3409`|—|
|3382|[`mars/sdt/sdt_logic.h`](../../../mars/sdt/sdt_logic.h)|头文件：sdt_logic|`3380`|`3375`、`3381`、`3389`、`3402`|
|3383|[`mars/sdt/sdt_manager.cc`](../../../mars/sdt/sdt_manager.cc)|C++ 实现：SdtManager::SdtManager|`2990`、`3384`、`3390`、`3409`、`3518`|—|
|3384|[`mars/sdt/sdt_manager.h`](../../../mars/sdt/sdt_manager.h)|头文件：SdtManager|`map`、`2696`、`2698`、`3380`、`mutex`、`string`、`vector`|`3378`、`3381`、`3383`、`3408`、`3452`|

## mars/sdt/src/activecheck · 网络诊断 / 诊断检查器

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3385|[`mars/sdt/src/activecheck/basechecker.cc`](../../../mars/sdt/src/activecheck/basechecker.cc)|C++ 实现：BaseChecker::BaseChecker|`2892`、`2990`、`3386`|—|
|3386|[`mars/sdt/src/activecheck/basechecker.h`](../../../mars/sdt/src/activecheck/basechecker.h)|头文件：BaseChecker|`2844`、`2893`、`2898`、`3380`、`netchecker_profile.h`、`string`、`vector`|`3385`、`3388`、`3390`、`3392`、`3394`|
|3387|[`mars/sdt/src/activecheck/dnschecker.cc`](../../../mars/sdt/src/activecheck/dnschecker.cc)|C++ 实现：DnsChecker::DnsChecker|`2851`、`2902`、`2990`、`3373`、`3388`、`3398`|—|
|3388|[`mars/sdt/src/activecheck/dnschecker.h`](../../../mars/sdt/src/activecheck/dnschecker.h)|头文件：DnsChecker|`3380`、`3386`|`3387`、`3408`|
|3389|[`mars/sdt/src/activecheck/httpchecker.cc`](../../../mars/sdt/src/activecheck/httpchecker.cc)|C++ 实现：HttpChecker::HttpChecker|`2851`、`2902`、`2990`、`3373`、`3382`、`3390`、`3403`|—|
|3390|[`mars/sdt/src/activecheck/httpchecker.h`](../../../mars/sdt/src/activecheck/httpchecker.h)|头文件：HttpChecker|`3380`、`3386`、`string`|`3383`、`3389`、`3408`|
|3391|[`mars/sdt/src/activecheck/pingchecker.cc`](../../../mars/sdt/src/activecheck/pingchecker.cc)|C++ 实现：PingChecker::PingChecker|`2851`、`2902`、`2990`、`3373`、`3392`、`3405`|—|
|3392|[`mars/sdt/src/activecheck/pingchecker.h`](../../../mars/sdt/src/activecheck/pingchecker.h)|头文件：PingChecker|`3380`、`3386`|`3391`、`3408`|
|3393|[`mars/sdt/src/activecheck/tcpchecker.cc`](../../../mars/sdt/src/activecheck/tcpchecker.cc)|C++ 实现：TcpChecker::TcpChecker|`2851`、`2902`、`2990`、`3373`、`3394`、`3407`、`3410`、`3426`、`3492`|—|
|3394|[`mars/sdt/src/activecheck/tcpchecker.h`](../../../mars/sdt/src/activecheck/tcpchecker.h)|头文件：TcpChecker|`2732`、`3380`、`3386`|`3393`、`3408`|

## mars/sdt/src/checkimpl · 网络诊断 / 网络探测执行

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3395|[`mars/sdt/src/checkimpl/base_netinfo_query.cc`](../../../mars/sdt/src/checkimpl/base_netinfo_query.cc)|C++ 实现：BaseNetInfo::BaseNetInfo|`2817`、`2819`、`2821`、`2844`、`2860`、`2864`、`2882`、`2990`、`3396`|—|
|3396|[`mars/sdt/src/checkimpl/base_netinfo_query.h`](../../../mars/sdt/src/checkimpl/base_netinfo_query.h)|头文件：BaseNetInfo|`2860`、`string`|`3395`|
|3397|[`mars/sdt/src/checkimpl/dnsquery.cc`](../../../mars/sdt/src/checkimpl/dnsquery.cc)|C++ 实现：DNS_HEADER|`Iphlpapi.h`、`TargetConditionals.h`、`algorithm`、`ctype.h`、`fstream`、`2864`、`2990`、`3398`、`3412`、`resolv.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`sys/system_properties.h`、`sys/types.h`、`unistd.h`、`vector`、`windows.h`|—|
|3398|[`mars/sdt/src/checkimpl/dnsquery.h`](../../../mars/sdt/src/checkimpl/dnsquery.h)|头文件：socket_ipinfo_t|`2882`|`3387`、`3397`、`3402`、`3440`|
|3399|[`mars/sdt/src/checkimpl/http_detector.cc`](../../../mars/sdt/src/checkimpl/http_detector.cc)|C++ 实现：GetCurTimeStr|`0133`、`2780`、`2785`、`2849`、`2853`、`2855`、`2864`、`2884`、`2886`、`2900`、`2990`、`3373`、`3400`、`3401`、`string.h`|—|
|3400|[`mars/sdt/src/checkimpl/http_detector.h`](../../../mars/sdt/src/checkimpl/http_detector.h)|头文件：HTTPDetectReq|`map`、`0501`、`2780`、`2865`、`2893`、`2898`、`2990`、`string`、`vector`|`3399`|
|3401|[`mars/sdt/src/checkimpl/http_url_parser.h`](../../../mars/sdt/src/checkimpl/http_url_parser.h)|头文件：HttpUrlParser|`algorithm`、`locale`、`2886`、`2990`、`string`|`3399`、`3402`|
|3402|[`mars/sdt/src/checkimpl/httpquery.cc`](../../../mars/sdt/src/checkimpl/httpquery.cc)|C++ 实现：string_strnstr(const char* _src, const char* _sfind, int _pos)|`cstddef`、`2732`、`2785`、`2864`、`2882`、`2902`、`2990`、`3373`、`3382`、`3398`、`3401`、`3403`、`3407`|—|
|3403|[`mars/sdt/src/checkimpl/httpquery.h`](../../../mars/sdt/src/checkimpl/httpquery.h)|头文件：httpquery|`string`|`3389`、`3402`|
|3404|[`mars/sdt/src/checkimpl/pingquery.cc`](../../../mars/sdt/src/checkimpl/pingquery.cc)|C++ 实现：clearPingStatus|`TargetConditionals.h`、`arpa/inet.h`、`errno.h`、`fcntl.h`、`2819`、`2832`、`2864`、`2867`、`2902`、`2990`、`3373`、`3405`、`3412`、`math.h`、`netdb.h`、`netinet/in_systm.h`、`netinet/ip.h`、`netinet/ip_icmp.h`、`signal.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/socket.h`、`sys/time.h`、`sys/types.h`、`sys/un.h`、`time.h`、`unistd.h`|—|
|3405|[`mars/sdt/src/checkimpl/pingquery.h`](../../../mars/sdt/src/checkimpl/pingquery.h)|头文件：PingStatus|`0133`、`2712`、`2867`、`2882`、`string`、`vector`|`3391`、`3404`|
|3406|[`mars/sdt/src/checkimpl/tcpquery.cc`](../../../mars/sdt/src/checkimpl/tcpquery.cc)|C++ 实现：TcpQuery::TcpQuery|`2732`、`2867`、`2990`、`3407`、`3410`、`3412`|—|
|3407|[`mars/sdt/src/checkimpl/tcpquery.h`](../../../mars/sdt/src/checkimpl/tcpquery.h)|头文件：TcpQuery|`2732`、`2867`、`2882`、`2893`、`3380`|`3393`、`3402`、`3406`|

## mars/sdt/src · 网络诊断

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3408|[`mars/sdt/src/sdt_core.cc`](../../../mars/sdt/src/sdt_core.cc)|C++ 实现：编排诊断检查|`algorithm`、`0133`、`2810`、`2851`、`2892`、`2990`、`3373`、`3384`、`3388`、`3390`、`3392`、`3394`、`3409`|—|
|3409|[`mars/sdt/src/sdt_core.h`](../../../mars/sdt/src/sdt_core.h)|头文件：编排诊断检查|`list`、`map`、`2698`、`2851`、`2893`、`2898`、`3373`、`3379`、`3380`、`vector`|`3381`、`3383`、`3408`|

## mars/sdt/src/tools · 网络诊断 / tools

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3410|[`mars/sdt/src/tools/netchecker_socketutils.hpp`](../../../mars/sdt/src/tools/netchecker_socketutils.hpp)|模板头：NetCheckerSocketUtils|`WS2tcpip.h`、`arpa/inet.h`、`constants.h`、`2732`、`2867`、`2882`、`2902`、`2990`、`3417`、`sdt.h`、`sys/socket.h`|`3393`、`3406`|
|3411|[`mars/sdt/src/tools/netchecker_trafficmonitor.cc`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.cc)|C++ 实现：NetCheckTrafficMonitor::NetCheckTrafficMonitor|`2844`、`2990`、`3412`|—|
|3412|[`mars/sdt/src/tools/netchecker_trafficmonitor.h`](../../../mars/sdt/src/tools/netchecker_trafficmonitor.h)|头文件：NetCheckTrafficMonitor|`limits.h`、`2892`、`2893`|`3397`、`3404`、`3406`、`3411`|

## mars · 跨平台构建与 SDK 组装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3413|[`mars/settings.gradle`](../../../mars/settings.gradle)|构建配置：settings|`3067`、`3101`|—|

## mars/stn · 信令任务调度

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3414|[`mars/stn/CMakeLists.txt`](../../../mars/stn/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`4209`|
|3415|[`mars/stn/build_ios.sh`](../../../mars/stn/build_ios.sh)|Shell 脚本：build_ios|—|—|
|3416|[`mars/stn/compiler_util.h`](../../../mars/stn/compiler_util.h)|头文件：compiler_util|—|—|
|3417|[`mars/stn/config.h`](../../../mars/stn/config.h)|头文件：config|`string`|`3410`、`3420`、`3432`、`3438`、`3440`、`3448`、`3454`、`3455`、`3456`、`3457`、`3458`、`3460`、`3465`、`3471`、`3472`、`3479`、`3495`|
|3418|[`mars/stn/dns_profile.h`](../../../mars/stn/dns_profile.h)|头文件：DnsProfile|`2902`、`3488`、`string`|`3456`|

## mars/stn/jni · 信令任务调度 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3419|[`mars/stn/jni/com_tencent_mars_stn_StnLogic_C2Java.cc`](../../../mars/stn/jni/com_tencent_mars_stn_StnLogic_C2Java.cc)|C++ 实现：SetStnNativeCallback|`jni.h`、`2220`、`2732`、`2744`、`2797`、`2799`、`2801`、`2803`、`2844`、`2990`、`3421`、`3488`、`3495`、`vector`|—|
|3420|[`mars/stn/jni/com_tencent_mars_stn_StnLogic_Java2C.cc`](../../../mars/stn/jni/com_tencent_mars_stn_StnLogic_Java2C.cc)|C++ 实现：Java_com_tencent_mars_stn_StnLogic_getLoadLibraries|`android/log.h`、`jni.h`、`map`、`0029`、`0031`、`0032`、`2698`、`2737`、`2797`、`2799`、`2801`、`2803`、`2851`、`2886`、`2990`、`3417`、`3429`、`3455`、`3457`、`3468`、`3472`、`3492`、`3494`、`string`、`unistd.h`|—|
|3421|[`mars/stn/jni/stn_logic_C2Java.h`](../../../mars/stn/jni/stn_logic_C2Java.h)|头文件：StnNativeCallback|`2732`、`3495`、`memory`、`vector`|`3419`、`3489`|
|3422|[`mars/stn/jni/stn_manager_callback_wrapper.cc`](../../../mars/stn/jni/stn_manager_callback_wrapper.cc)|C++ 实现：StnManagerJniCallback::StnManagerJniCallback|`2791`、`2797`、`2799`、`2801`、`2803`、`2892`、`2893`、`2990`、`3423`、`3495`|—|
|3423|[`mars/stn/jni/stn_manager_callback_wrapper.h`](../../../mars/stn/jni/stn_manager_callback_wrapper.h)|头文件：StnManagerJniCallback|`jni.h`、`3488`|`3422`、`3424`|
|3424|[`mars/stn/jni/stn_manager_wrapper.cc`](../../../mars/stn/jni/stn_manager_wrapper.cc)|C++ 实现：JniStnManager|`2698`、`2791`、`2793`、`2797`、`2801`、`2990`、`3423`、`3488`、`3494`|—|

## mars/stn/proto · 信令任务调度 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3425|[`mars/stn/proto/longlink_packer.cc`](../../../mars/stn/proto/longlink_packer.cc)|C++ 实现：__STNetMsgXpHeader|`arpa/inet.h`、`2732`、`2990`、`3426`、`3488`、`3578`|—|
|3426|[`mars/stn/proto/longlink_packer.h`](../../../mars/stn/proto/longlink_packer.h)|头文件：longlink_tracker|`functional`、`stdint.h`、`stdlib.h`|`3393`、`3425`、`3439`、`3442`、`3443`、`3446`、`3448`、`3451`、`3454`、`3467`|
|3427|[`mars/stn/proto/shortlink_packer.cc`](../../../mars/stn/proto/shortlink_packer.cc)|C++ 实现：shortlink_packer|`2785`、`3428`|—|
|3428|[`mars/stn/proto/shortlink_packer.h`](../../../mars/stn/proto/shortlink_packer.h)|头文件：shortlink_tracker|`map`、`string`|`3427`、`3460`、`3462`|
|3429|[`mars/stn/proto/stnproto_logic.h`](../../../mars/stn/proto/stnproto_logic.h)|头文件：stnproto_logic|`stdint.h`|`3420`|

## mars/stn/src · 信令任务调度

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3430|[`mars/stn/src/anti_avalanche.cc`](../../../mars/stn/src/anti_avalanche.cc)|C++ 实现：抑制请求雪崩|`0029`、`2844`、`2851`、`2990`、`3431`、`3435`、`3437`、`3488`、`3494`|—|
|3431|[`mars/stn/src/anti_avalanche.h`](../../../mars/stn/src/anti_avalanche.h)|头文件：抑制请求雪崩|`2698`|`3430`、`3454`|
|3432|[`mars/stn/src/dynamic_timeout.cc`](../../../mars/stn/src/dynamic_timeout.cc)|C++ 实现：动态估算超时|`2844`、`2902`、`2990`、`3417`、`3433`、`string`|—|
|3433|[`mars/stn/src/dynamic_timeout.h`](../../../mars/stn/src/dynamic_timeout.h)|头文件：动态估算超时|`bitset`、`string`|`3432`、`3448`、`3454`、`3462`、`3465`、`3478`|
|3434|[`mars/stn/src/flow_limit.cc`](../../../mars/stn/src/flow_limit.cc)|C++ 实现：FlowLimit::FlowLimit|`algorithm`、`2902`、`2990`、`3435`、`3488`|—|
|3435|[`mars/stn/src/flow_limit.h`](../../../mars/stn/src/flow_limit.h)|头文件：FlowLimit|`stdint.h`|`3430`、`3434`|
|3436|[`mars/stn/src/frequency_limit.cc`](../../../mars/stn/src/frequency_limit.cc)|C++ 实现：FrequencyLimit::FrequencyLimit|`2710`、`2902`、`2990`、`3437`、`3488`|—|
|3437|[`mars/stn/src/frequency_limit.h`](../../../mars/stn/src/frequency_limit.h)|头文件：STAvalancheRecord|`vector`|`3430`、`3436`|
|3438|[`mars/stn/src/longlink.cc`](../../../mars/stn/src/longlink.cc)|C++ 实现：长连接收发循环|`algorithm`、`cstdint`、`0015`、`0019`、`0029`、`0032`、`0133`、`2732`、`2741`、`2810`、`2844`、`2855`、`2857`、`2860`、`2864`、`2882`、`2892`、`2990`、`3417`、`3439`、`3472`、`3494`|—|
|3439|[`mars/stn/src/longlink.h`](../../../mars/stn/src/longlink.h)|头文件：长连接收发循环|`list`、`0501`、`2220`、`2698`、`2712`、`2810`、`2813`、`2867`、`2893`、`2898`、`2900`、`3426`、`3443`、`3457`、`3488`、`3495`、`string`|`3438`、`3441`、`3445`、`3450`、`3455`、`3458`、`3468`、`3482`|
|3440|[`mars/stn/src/longlink_connect_monitor.cc`](../../../mars/stn/src/longlink_connect_monitor.cc)|C++ 实现：__LongLinkStateToSystemLog|`algorithm`、`android/log.h`、`0015`、`0019`、`0029`、`0133`、`2844`、`2882`、`2892`、`2902`、`2990`、`3398`、`3417`、`3441`、`3447`、`3457`、`sstream`|—|
|3441|[`mars/stn/src/longlink_connect_monitor.h`](../../../mars/stn/src/longlink_connect_monitor.h)|头文件：LongLinkConnectMonitor|`2698`、`2712`、`2810`、`2893`、`2898`、`3439`、`string`|`3440`、`3445`、`3498`|
|3442|[`mars/stn/src/longlink_identify_checker.cc`](../../../mars/stn/src/longlink_identify_checker.cc)|C++ 实现：LongLinkIdentifyChecker::LongLinkIdentifyChecker|`2990`、`3426`、`3443`、`3488`、`3494`|—|
|3443|[`mars/stn/src/longlink_identify_checker.h`](../../../mars/stn/src/longlink_identify_checker.h)|头文件：LongLinkIdentifyChecker|`2698`、`2732`、`3426`、`stdint.h`、`string`|`3439`、`3442`|
|3444|[`mars/stn/src/longlink_metadata.cc`](../../../mars/stn/src/longlink_metadata.cc)|C++ 实现：LongLinkMetaData::LongLinkMetaData|`3445`、`3451`|—|
|3445|[`mars/stn/src/longlink_metadata.h`](../../../mars/stn/src/longlink_metadata.h)|头文件：LongLinkMetaData|`2698`、`2810`、`3439`、`3441`、`3459`、`3468`、`3488`、`memory`|`3444`、`3449`、`3455`|
|3446|[`mars/stn/src/longlink_speed_test.cc`](../../../mars/stn/src/longlink_speed_test.cc)|C++ 实现：LongLinkSpeedTestItem::LongLinkSpeedTestItem|`2732`、`2844`、`2864`、`2882`、`2902`、`2990`、`3426`、`3447`、`3488`|—|
|3447|[`mars/stn/src/longlink_speed_test.h`](../../../mars/stn/src/longlink_speed_test.h)|头文件：LongLinkSpeedTestItem|`2732`、`2867`、`2882`、`3457`、`memory`、`string`、`vector`|`3440`、`3446`、`3458`|
|3448|[`mars/stn/src/longlink_task_manager.cc`](../../../mars/stn/src/longlink_task_manager.cc)|C++ 实现：跟踪长链任务收发|`algorithm`、`0019`、`0133`、`2726`、`2732`、`2813`、`2844`、`2892`、`2902`、`2990`、`3417`、`3426`、`3433`、`3449`、`3451`、`3494`、`3495`|—|
|3449|[`mars/stn/src/longlink_task_manager.h`](../../../mars/stn/src/longlink_task_manager.h)|头文件：跟踪长链任务收发|`list`、`0501`、`2698`、`2810`、`3445`、`3477`、`3488`、`set`、`stdint.h`|`3448`、`3454`|
|3450|[`mars/stn/src/net_channel_factory.cc`](../../../mars/stn/src/net_channel_factory.cc)|C++ 实现：net_channel_factory|`2810`、`2990`、`3439`、`3451`、`3463`|—|
|3451|[`mars/stn/src/net_channel_factory.h`](../../../mars/stn/src/net_channel_factory.h)|头文件：net_channel_factory|`functional`、`2698`、`2810`、`3426`、`3488`、`string`、`vector`|`3444`、`3448`、`3450`、`3465`|
|3452|[`mars/stn/src/net_check_logic.cc`](../../../mars/stn/src/net_check_logic.cc)|C++ 实现：NetCheckLogic::NetCheckLogic|`map`、`0133`、`2743`、`2892`、`2902`、`2990`、`3373`、`3380`、`3384`、`3453`、`3457`、`3488`、`3494`、`vector`|—|
|3453|[`mars/stn/src/net_check_logic.h`](../../../mars/stn/src/net_check_logic.h)|头文件：NetCheckLogic|`list`、`2698`、`3457`、`string`|`3452`、`3454`|
|3454|[`mars/stn/src/net_core.cc`](../../../mars/stn/src/net_core.cc)|C++ 实现：选择长短链并分派任务|`0015`、`0019`、`0029`、`0032`、`0133`、`2215`、`2810`、`2825`、`2844`、`2851`、`2860`、`2990`、`3417`、`3426`、`3431`、`3433`、`3449`、`3453`、`3455`、`3457`、`3459`、`3466`、`3468`、`3482`、`3486`、`3488`、`3494`、`3495`、`mutex`、`stdlib.h`|—|
|3455|[`mars/stn/src/net_core.h`](../../../mars/stn/src/net_core.h)|头文件：选择长短链并分派任务|`0501`、`2220`、`2698`、`2810`、`2851`、`2857`、`3417`、`3439`、`3445`、`3488`、`memory`、`string`、`unordered_map`、`vector`|`3420`、`3454`、`3491`、`3493`|
|3456|[`mars/stn/src/net_source.cc`](../../../mars/stn/src/net_source.cc)|C++ 实现：组织连接候选地址|`algorithm`、`0133`、`2805`、`2844`、`2849`、`2882`、`2886`、`2892`、`2898`、`2902`、`2990`、`3417`、`3418`、`3457`、`3488`、`3494`、`set`、`stdlib.h`、`time.h`、`unistd.h`|—|
|3457|[`mars/stn/src/net_source.h`](../../../mars/stn/src/net_source.h)|头文件：组织连接候选地址|`map`、`0029`、`0501`、`2698`、`2780`、`2893`、`3417`、`3470`、`3484`、`string`、`tuple`、`vector`|`3420`、`3439`、`3440`、`3447`、`3452`、`3453`、`3454`、`3456`、`3459`、`3460`、`3463`、`3491`|
|3458|[`mars/stn/src/netsource_timercheck.cc`](../../../mars/stn/src/netsource_timercheck.cc)|C++ 实现：NetSourceTimerCheck::NetSourceTimerCheck|`0133`、`2743`、`2990`、`3417`、`3439`、`3447`、`3459`、`3488`、`unistd.h`|—|
|3459|[`mars/stn/src/netsource_timercheck.h`](../../../mars/stn/src/netsource_timercheck.h)|头文件：NetSourceTimerCheck|`0029`、`2220`、`2698`、`2810`、`2867`、`2898`、`3457`|`3445`、`3454`、`3458`|
|3460|[`mars/stn/src/proxy_test.cc`](../../../mars/stn/src/proxy_test.cc)|C++ 实现：ProxyTest::~ProxyTest|`2741`、`2767`、`2785`、`2844`、`2853`、`2855`、`2857`、`2860`、`2864`、`2990`、`3417`、`3428`、`3457`、`3461`|—|
|3461|[`mars/stn/src/proxy_test.h`](../../../mars/stn/src/proxy_test.h)|头文件：ProxyTest|`2851`、`2867`、`2882`、`string`、`vector`|`3460`、`3491`、`3493`|
|3462|[`mars/stn/src/shortlink.cc`](../../../mars/stn/src/shortlink.cc)|C++ 实现：短链请求执行|`algorithm`、`iterator`、`0015`、`0019`、`0032`、`0133`、`2767`、`2785`、`2813`、`2844`、`2853`、`2855`、`2857`、`2860`、`2864`、`2882`、`2886`、`2902`、`2990`、`3428`、`3433`、`3463`、`3474`、`3480`、`3484`、`3494`、`tuple`|—|
|3463|[`mars/stn/src/shortlink.h`](../../../mars/stn/src/shortlink.h)|头文件：短链请求执行|`condition_variable`、`map`、`0501`、`2220`、`2698`、`2732`、`2785`、`2810`、`2864`、`2867`、`2898`、`3457`、`3464`、`3473`、`3488`、`3495`、`memory`、`mutex`、`string`、`vector`|`3450`、`3462`、`3466`|
|3464|[`mars/stn/src/shortlink_interface.h`](../../../mars/stn/src/shortlink_interface.h)|头文件：ShortLinkInterface|`atomic`、`condition_variable`、`functional`、`0501`、`2732`、`2808`、`3488`、`3495`、`mutex`|`3463`|
|3465|[`mars/stn/src/shortlink_task_manager.cc`](../../../mars/stn/src/shortlink_task_manager.cc)|C++ 实现：管理短链队列、重试和超时|`algorithm`、`0015`、`0019`、`0133`、`2726`、`2732`、`2813`、`2844`、`2892`、`2902`、`2990`、`3417`、`3433`、`3451`、`3466`、`3484`、`3494`、`set`|—|
|3466|[`mars/stn/src/shortlink_task_manager.h`](../../../mars/stn/src/shortlink_task_manager.h)|头文件：管理短链队列、重试和超时|`functional`、`list`、`map`、`0501`、`2698`、`2810`、`3463`、`3474`、`3477`、`3488`、`3495`、`stdint.h`|`3454`、`3465`|
|3467|[`mars/stn/src/signalling_keeper.cc`](../../../mars/stn/src/signalling_keeper.cc)|C++ 实现：SignallingKeeper::SignallingKeeper|`0133`、`2878`、`2902`、`2990`、`3426`、`3468`、`string`、`vector`|—|
|3468|[`mars/stn/src/signalling_keeper.h`](../../../mars/stn/src/signalling_keeper.h)|头文件：SignallingKeeper|`0501`、`2810`、`2878`、`3439`|`3420`、`3445`、`3454`、`3467`、`3491`、`3493`|
|3469|[`mars/stn/src/simple_ipport_sort.cc`](../../../mars/stn/src/simple_ipport_sort.cc)|C++ 实现：BanItem|`algorithm`、`deque`、`0015`、`0019`、`0044`、`0133`、`0492`、`2844`、`2849`、`2882`、`2902`、`2990`、`3470`、`math.h`、`unistd.h`|—|
|3470|[`mars/stn/src/simple_ipport_sort.h`](../../../mars/stn/src/simple_ipport_sort.h)|头文件：SimpleIPPortSort|`deque`、`map`、`2698`、`2892`、`2900`、`2904`、`3488`、`string`、`vector`|`3457`、`3469`|
|3471|[`mars/stn/src/smart_heartbeat.cc`](../../../mars/stn/src/smart_heartbeat.cc)|C++ 实现：调整心跳间隔|`algorithm`、`0015`、`0019`、`0029`、`0492`、`2844`、`2851`、`2902`、`2990`、`3417`、`3472`、`time.h`、`unistd.h`|—|
|3472|[`mars/stn/src/smart_heartbeat.h`](../../../mars/stn/src/smart_heartbeat.h)|头文件：调整心跳间隔|`2698`、`2851`、`2900`、`3417`、`3475`、`string`|`3420`、`3438`、`3471`|
|3473|[`mars/stn/src/socket_operator.h`](../../../mars/stn/src/socket_operator.h)|头文件：SocketProfile|`2732`、`2741`、`2864`、`2882`、`memory`、`string`、`vector`|`3463`、`3480`|
|3474|[`mars/stn/src/socket_pool.h`](../../../mars/stn/src/socket_pool.h)|头文件：CacheSocketItem|`list`、`2882`、`2892`、`2893`、`2900`、`2990`、`3488`|`3462`、`3466`|
|3475|[`mars/stn/src/special_ini.h`](../../../mars/stn/src/special_ini.h)|头文件：SpecialINI|`2786`、`2886`、`2990`、`3180`|`3472`|
|3476|[`mars/stn/src/task_intercept.cc`](../../../mars/stn/src/task_intercept.cc)|C++ 实现：TaskIntercept::AddInterceptTask|`2902`、`2990`、`3477`|—|
|3477|[`mars/stn/src/task_intercept.h`](../../../mars/stn/src/task_intercept.h)|头文件：TaskInterceptInfo|`map`、`string`|`3449`、`3466`、`3476`|
|3478|[`mars/stn/src/task_profile.cc`](../../../mars/stn/src/task_profile.cc)|C++ 实现：__SetLastFailedStatus|`2844`、`2990`、`3433`、`3495`|—|
|3479|[`mars/stn/src/tcp_socket_operator.cc`](../../../mars/stn/src/tcp_socket_operator.cc)|C++ 实现：TcpBreaker|`2853`、`2882`、`2990`、`3417`、`3480`、`memory`|—|
|3480|[`mars/stn/src/tcp_socket_operator.h`](../../../mars/stn/src/tcp_socket_operator.h)|头文件：TcpSocketOperator|`2855`、`2865`、`3473`、`3488`、`memory`|`3462`、`3479`|
|3481|[`mars/stn/src/timing_sync.cc`](../../../mars/stn/src/timing_sync.cc)|C++ 实现：GetAlarmTime|`0015`、`0019`、`0133`、`2844`、`2892`、`2990`、`3482`、`3488`、`3494`|—|
|3482|[`mars/stn/src/timing_sync.h`](../../../mars/stn/src/timing_sync.h)|头文件：TimingSync|`0029`、`0501`、`2220`、`2698`、`2712`、`2893`、`3439`|`3454`、`3481`|
|3483|[`mars/stn/src/weak_network_logic.cc`](../../../mars/stn/src/weak_network_logic.cc)|C++ 实现：WeakNetworkLogic::WeakNetworkLogic|`2990`、`3484`|—|
|3484|[`mars/stn/src/weak_network_logic.h`](../../../mars/stn/src/weak_network_logic.h)|头文件：WeakNetworkLogic|`0029`、`2851`、`2900`、`3495`|`3457`、`3462`、`3465`、`3483`|
|3485|[`mars/stn/src/zombie_task_manager.cc`](../../../mars/stn/src/zombie_task_manager.cc)|C++ 实现：ZombieTask|`0133`、`2810`、`2902`、`2990`、`3486`|—|
|3486|[`mars/stn/src/zombie_task_manager.h`](../../../mars/stn/src/zombie_task_manager.h)|头文件：ZombieTaskManager|`list`、`0501`、`2810`、`3488`、`stdint.h`|`3454`、`3485`|

## mars/stn · 信令任务调度

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3487|[`mars/stn/stn.cc`](../../../mars/stn/stn.cc)|C++ 实现：Task::Task|`0187`、`2890`、`3488`|—|
|3488|[`mars/stn/stn.h`](../../../mars/stn/stn.h)|头文件：Task|`functional`、`map`、`2732`、`stdint.h`、`string`、`vector`|`3072`、`3418`、`3419`、`3423`、`3424`、`3425`、`3430`、`3434`、`3436`、`3439`、`3442`、`3445`、`3446`、`3449`、`3451`、`3452`、`3454`、`3455`、`3456`、`3458`、`3463`、`3464`、`3466`、`3470`、`3474`、`3480`、`3481`、`3486`、`3487`、`3490`、`3492`、`3493`、`3494`、`3495`、`4137`、`4142`、`4218`、`4222`、`4799`、`4804`|
|3489|[`mars/stn/stn_callback_bridge.cc`](../../../mars/stn/stn_callback_bridge.cc)|C++ 实现：StnCallbackBridge::StnCallbackBridge|`2220`、`2990`、`3421`、`3490`、`3492`|—|
|3490|[`mars/stn/stn_callback_bridge.h`](../../../mars/stn/stn_callback_bridge.h)|头文件：StnCallbackBridge|`2732`、`3488`、`3495`、`string`|`3489`、`3491`、`3493`|
|3491|[`mars/stn/stn_logic.cc`](../../../mars/stn/stn_logic.cc)|C++ 实现：onInitConfigBeforeOnCreate|`locale`、`map`、`0029`、`0031`、`0032`、`0495`、`0498`、`2220`、`2712`、`2737`、`2810`、`2844`、`2851`、`2890`、`2990`、`3455`、`3457`、`3461`、`3468`、`3490`、`3492`、`3494`、`3518`、`stdlib.h`、`string`|—|
|3492|[`mars/stn/stn_logic.h`](../../../mars/stn/stn_logic.h)|头文件：stn_logic|`map`、`2732`、`3488`、`memory`、`stdint.h`、`string`、`vector`|`3393`、`3420`、`3489`、`3491`、`4141`、`4201`、`4203`、`4205`、`4223`、`4252`、`4803`|
|3493|[`mars/stn/stn_manager.cc`](../../../mars/stn/stn_manager.cc)|C++ 实现：StnManager::StnManager|`iostream`、`locale`、`map`、`0029`、`0031`、`0187`、`0495`、`0498`、`2712`、`2810`、`2890`、`2893`、`2990`、`3455`、`3461`、`3468`、`3488`、`3490`、`3494`、`3518`、`random`、`stdlib.h`|—|
|3494|[`mars/stn/stn_manager.h`](../../../mars/stn/stn_manager.h)|头文件：StnManager|`2696`、`2698`、`3488`、`memory`|`3420`、`3424`、`3430`、`3438`、`3442`、`3448`、`3452`、`3454`、`3456`、`3462`、`3465`、`3481`、`3491`、`3493`|
|3495|[`mars/stn/task_profile.h`](../../../mars/stn/task_profile.h)|头文件：ProfileExtension|`list`、`2741`、`2882`、`2902`、`3417`、`3488`、`memory`|`3419`、`3421`、`3422`、`3439`、`3448`、`3454`、`3463`、`3464`、`3466`、`3478`、`3484`、`3490`|

## mars/stn/test_cases · 信令任务调度 / 测试场景

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3496|[`mars/stn/test_cases/anti_avalanche_test.cc`](../../../mars/stn/test_cases/anti_avalanche_test.cc)|C++ 实现：IMPLEMENT_MINE_HOOK_GLOBAL_FUNCITON0|`../../../comm/platform_comm.h`、`../../../comm/singleton.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../../network/anti_avalanche.h`、`../../../network/host_info_logic.h`、`../../../network/net_core.h`、`../../../network/shortlink.h`、`../../mmcomm/active_logic.h`、`../../mmcomm/new_getdns.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MmNetComm.h`、`GtestEx.h`、`HookUtil.h`、`TestUtils.h`、`3031`、`3509`、`stdio.h`、`stdlib.h`|—|
|3497|[`mars/stn/test_cases/hostorder_test.cc`](../../../mars/stn/test_cases/hostorder_test.cc)|C++ 实现：startNewdnsMockServer|`../../../comm/singleton.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MmNetComm.h`、`GtestEx.h`、`TestUtils.h`、`active_logic.h`、`host_info_logic.h`、`3031`、`3509`、`net_core.h`、`new_getdns.h`、`stdio.h`、`stdlib.h`|—|
|3498|[`mars/stn/test_cases/longlink_connect_monitor_test.cc`](../../../mars/stn/test_cases/longlink_connect_monitor_test.cc)|C++ 实现：TestInputItem|`GtestEx.h`、`HookUtil.h`、`TestUtils.h`、`active_logic.h`、`app.h`、`include/mock_spy.h`、`2844`、`3031`、`3441`、`utils.h`|—|
|3499|[`mars/stn/test_cases/longlink_task_manager_test.cc`](../../../mars/stn/test_cases/longlink_task_manager_test.cc)|C++ 实现：CDetour|`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../mmcomm/active_logic.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MMNetSource.h`、`../MmNetComm.h`、`../anti_avalanche.h`、`../longlink_svr_push.h`、`../longlink_task_manager.h`、`../network_logic.h`、`GtestEx.h`、`TestUtils.h`、`2898`、`3031`、`3509`|—|
|3500|[`mars/stn/test_cases/longlink_test.cc`](../../../mars/stn/test_cases/longlink_test.cc)|C++ 实现：LongLinkScene|`../../../comm/utils.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../mmcomm/active_logic.h`、`../../mmcomm/new_getdns.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MMNetSource.h`、`../longlink.h`、`TestUtils.h`、`2898`、`3031`、`3509`|—|
|3501|[`mars/stn/test_cases/mock_server_controlutil.h`](../../../mars/stn/test_cases/mock_server_controlutil.h)|头文件：ServerStatusItem|`string`、`vector`|—|
|3502|[`mars/stn/test_cases/net_core_test.cc`](../../../mars/stn/test_cases/net_core_test.cc)|C++ 实现：LongLinkObserver2|`../../../network/net_core.h`、`../../mmcomm/active_logic.h`、`../../mmcomm/new_getdns.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`2851`、`2898`、`3031`、`3509`|—|
|3503|[`mars/stn/test_cases/net_source_test.cc`](../../../mars/stn/test_cases/net_source_test.cc)|C++ 实现：PUBC_TEST|`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../../network/MMNetSource.h`、`../../test/include/mock_spy.h`、`GtestEx.h`、`TestUtils.h`、`2898`、`3031`、`3509`|—|
|3504|[`mars/stn/test_cases/shortlink_ipswitch_test.cc`](../../../mars/stn/test_cases/shortlink_ipswitch_test.cc)|C++ 实现：STCmdShortLinkTask|`../../../comm/singleton.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../../mmcomm/ActiveLogic.h`、`../../../mmcomm/MMNewGetDns.h`、`../../../network/MMHostInfoLogic.h`、`../../../network/MMNetCore.h`、`../../../network/MMShortLink.h`、`../../../network/MMShortLinkTaskManager.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MmNetComm.h`、`GtestEx.h`、`HookUtil.h`、`MockServerControlUtils.h`、`TestUtils.h`、`UtilFunc.h`、`3031`、`stdlib.h`|—|
|3505|[`mars/stn/test_cases/shortlink_ipswitch_test.ini`](../../../mars/stn/test_cases/shortlink_ipswitch_test.ini)|工程文件：shortlink_ipswitch_test|—|—|
|3506|[`mars/stn/test_cases/signalling_keeper_test.cc`](../../../mars/stn/test_cases/signalling_keeper_test.cc)|C++ 实现：onCreate|`../../../comm/singleton.h`、`../../../network/longlink_task_manager.h`、`../../../network/net_core.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../signalling_keeper.h`、`GtestEx.h`、`TestUtils.h`、`3031`、`3509`、`stdlib.h`|—|
|3507|[`mars/stn/test_cases/smart_heartbeat_test.cc`](../../../mars/stn/test_cases/smart_heartbeat_test.cc)|C++ 实现：CDetour|`../../../comm/platform_comm.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../mmcomm/active_logic.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../smart_heartbeat.h`、`GtestEx.h`、`TestUtils.h`、`2898`、`3031`、`3509`|—|
|3508|[`mars/stn/test_cases/test_constants.h`](../../../mars/stn/test_cases/test_constants.h)|头文件：test_constants|—|`3509`|
|3509|[`mars/stn/test_cases/util_func.h`](../../../mars/stn/test_cases/util_func.h)|头文件：UtilFunc|`../../../log/windows/dirent.h`、`direct.h`、`2786`、`2898`、`3508`、`string`、`vector`|`3496`、`3497`、`3499`、`3500`、`3502`、`3503`、`3506`、`3507`|
|3510|[`mars/stn/test_cases/whole_test.cc`](../../../mars/stn/test_cases/whole_test.cc)|C++ 实现：CDetour|`../../../comm/singleton.h`、`../../../comm/xlogger/xloggerbase.h`、`../../../log/appender.h`、`../../../mmcomm/ActiveLogic.h`、`../../../mmcomm/MMNewGetDns.h`、`../../../network/MMHostInfoLogic.h`、`../../../network/MMLongLinkTaskManager.h`、`../../../network/MMNetCore.h`、`../../../network/MMNetSourceTimerCheck.h`、`../../test/include/hook.h`、`../../test/include/mock_spy.h`、`../MmNetComm.h`、`GtestEx.h`、`MockServerControlUtils.h`、`TestUtils.h`、`UtilFunc.h`、`2851`、`3031`、`stdlib.h`|—|
|3511|[`mars/stn/test_cases/whole_test.ini`](../../../mars/stn/test_cases/whole_test.ini)|工程文件：whole_test|—|—|

## mars/stn/test_support_mock · 信令任务调度 / 测试替身

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3512|[`mars/stn/test_support_mock/comm_mock.cc`](../../../mars/stn/test_support_mock/comm_mock.cc)|C++ 实现：doEcdsaVerify|`string`|—|
|3513|[`mars/stn/test_support_mock/mock_callback_logic.cc`](../../../mars/stn/test_support_mock/mock_callback_logic.cc)|C++ 实现：onTaskEnd|`string`、`vector`|—|
|3514|[`mars/stn/test_support_mock/network_mock.cc`](../../../mars/stn/test_support_mock/network_mock.cc)|C++ 实现：MMNewSpeedTest|`../error_log_report.h_`、`longlink_speed_test.h`、`net_comm.h`、`vector`|—|
|3515|[`mars/stn/test_support_mock/platform_comm_impl.mm`](../../../mars/stn/test_support_mock/platform_comm_impl.mm)|ObjC++ 实现：printConsoleLog|`Foundation/Foundation.h`、`string`|—|
|3516|[`mars/stn/test_support_mock/platform_logic.cc`](../../../mars/stn/test_support_mock/platform_logic.cc)|C++ 实现：AccountInfo|`sstream`、`string`|—|

## mars/xlog · 日志采集与写入

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3517|[`mars/xlog/CMakeLists.txt`](../../../mars/xlog/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`4209`|
|3518|[`mars/xlog/appender.h`](../../../mars/xlog/appender.h)|头文件：日志缓冲与落盘|`stdint.h`、`string`、`vector`|`3383`、`3491`、`3493`、`3563`、`3564`、`3565`、`3566`、`3575`、`3579`、`4042`、`4052`、`4071`、`4207`、`4688`、`4711`、`4810`、`4831`、`4840`、`4842`、`4849`|
|3519|[`mars/xlog/build_android.sh`](../../../mars/xlog/build_android.sh)|Shell 脚本：build_android|—|—|
|3520|[`mars/xlog/compiler_util.h`](../../../mars/xlog/compiler_util.h)|头文件：compiler_util|—|—|
|3521|[`mars/xlog/copy_log_export.py`](../../../mars/xlog/copy_log_export.py)|Python 脚本：cpHeaderFiles|`os`、`shutil`|—|

## mars/xlog/crypt/decode_log_file_c_impl · 日志采集与写入 / 加解密 / decode_log_file_c_impl

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3522|[`mars/xlog/crypt/decode_log_file_c_impl/CMakeLists.txt`](../../../mars/xlog/crypt/decode_log_file_c_impl/CMakeLists.txt)|CMake 目标与源文件装配|—|—|
|3523|[`mars/xlog/crypt/decode_log_file_c_impl/README.md`](../../../mars/xlog/crypt/decode_log_file_c_impl/README.md)|说明文档：README|—|—|
|3524|[`mars/xlog/crypt/decode_log_file_c_impl/decode_log_file.c`](../../../mars/xlog/crypt/decode_log_file_c_impl/decode_log_file.c)|C 实现：Hex2Buffer|`dirent.h`、`3536`、`3907`、`stdio.h`、`stdlib.h`、`string.h`、`sys/stat.h`、`sys/types.h`、`unistd.h`、`zlib.h`|—|

## mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master · 日志采集与写入 / 加解密 / decode_log_file_c_impl / micro-ecc-master

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3525|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/LICENSE.txt`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/LICENSE.txt)|文本说明：许可条款|—|—|
|3526|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/README.md`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/README.md)|说明文档：README|—|—|
|3527|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_arm.inc`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_arm.inc)|包含片段：asm_arm|`3528`、`3529`|`3535`|
|3528|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_arm_mult_square.inc`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_arm_mult_square.inc)|包含片段：asm_arm_mult_square|—|`3527`|
|3529|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_arm_mult_square_umaal.inc`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_arm_mult_square_umaal.inc)|包含片段：asm_arm_mult_square_umaal|—|`3527`|
|3530|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_avr.inc`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_avr.inc)|包含片段：asm_avr|`3531`|`3535`|
|3531|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_avr_mult_square.inc`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/asm_avr_mult_square.inc)|包含片段：asm_avr_mult_square|—|`3530`|
|3532|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/curve-specific.inc`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/curve-specific.inc)|包含片段：curve-specific|—|`3535`|
|3533|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/platform-specific.inc`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/platform-specific.inc)|包含片段：platform-specific|`fcntl.h`、`3534`、`sys/types.h`、`unistd.h`、`wincrypt.h`、`windows.h`|`3535`|
|3534|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/types.h`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/types.h)|头文件：types|—|`3533`、`3537`|
|3535|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.c)|C 实现：uECC_Curve_t|`3527`、`3530`、`3532`、`3533`、`3536`、`3537`|—|
|3536|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC.h)|头文件：uECC_HashContext|`stdint.h`|`3524`、`3535`、`3537`|
|3537|[`mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC_vli.h`](../../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master/uECC_vli.h)|头文件：uECC_vli|`3534`、`3536`|`3535`|

## mars/xlog/crypt · 日志采集与写入 / 加解密

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3538|[`mars/xlog/crypt/decode_mars_crypt_log_file.py`](../../../mars/xlog/crypt/decode_mars_crypt_log_file.py)|Python 脚本：ZstdDecompressReader|`binascii`、`glob`、`os`、`pyelliptic`、`struct`、`sys`、`traceback`、`zlib`、`zstandard`|—|
|3539|[`mars/xlog/crypt/decode_mars_nocrypt_log_file.py`](../../../mars/xlog/crypt/decode_mars_nocrypt_log_file.py)|Python 脚本：ZstdDecompressReader|`binascii`、`glob`、`os`、`struct`、`sys`、`traceback`、`zlib`、`zstandard`|—|
|3540|[`mars/xlog/crypt/gen_key.py`](../../../mars/xlog/crypt/gen_key.py)|Python 脚本：gen_key|`binascii`、`pyelliptic`|—|
|3541|[`mars/xlog/crypt/log_crypt.cc`](../../../mars/xlog/crypt/log_crypt.cc)|C++ 实现：__TeaEncrypt|`algorithm`、`errno.h`、`3542`、`3543`、`3555`、`stdio.h`、`stdlib.h`、`string.h`、`sys/time.h`、`time.h`|—|
|3542|[`mars/xlog/crypt/log_crypt.h`](../../../mars/xlog/crypt/log_crypt.h)|头文件：LogCrypt|`2732`、`stdint.h`、`string`|`3541`、`3569`、`3571`、`3573`|
|3543|[`mars/xlog/crypt/log_magic_num.h`](../../../mars/xlog/crypt/log_magic_num.h)|头文件：LogMagicNum|—|`3541`、`3569`、`3571`、`3573`|

## mars/xlog/crypt/micro-ecc-master · 日志采集与写入 / 加解密 / micro-ecc-master

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3544|[`mars/xlog/crypt/micro-ecc-master/LICENSE.txt`](../../../mars/xlog/crypt/micro-ecc-master/LICENSE.txt)|文本说明：许可条款|—|—|
|3545|[`mars/xlog/crypt/micro-ecc-master/README.md`](../../../mars/xlog/crypt/micro-ecc-master/README.md)|说明文档：README|—|—|
|3546|[`mars/xlog/crypt/micro-ecc-master/asm_arm.inc`](../../../mars/xlog/crypt/micro-ecc-master/asm_arm.inc)|包含片段：asm_arm|`3547`、`3548`|`3554`|
|3547|[`mars/xlog/crypt/micro-ecc-master/asm_arm_mult_square.inc`](../../../mars/xlog/crypt/micro-ecc-master/asm_arm_mult_square.inc)|包含片段：asm_arm_mult_square|—|`3546`|
|3548|[`mars/xlog/crypt/micro-ecc-master/asm_arm_mult_square_umaal.inc`](../../../mars/xlog/crypt/micro-ecc-master/asm_arm_mult_square_umaal.inc)|包含片段：asm_arm_mult_square_umaal|—|`3546`|
|3549|[`mars/xlog/crypt/micro-ecc-master/asm_avr.inc`](../../../mars/xlog/crypt/micro-ecc-master/asm_avr.inc)|包含片段：asm_avr|`3550`|`3554`|
|3550|[`mars/xlog/crypt/micro-ecc-master/asm_avr_mult_square.inc`](../../../mars/xlog/crypt/micro-ecc-master/asm_avr_mult_square.inc)|包含片段：asm_avr_mult_square|—|`3549`|
|3551|[`mars/xlog/crypt/micro-ecc-master/curve-specific.inc`](../../../mars/xlog/crypt/micro-ecc-master/curve-specific.inc)|包含片段：curve-specific|—|`3554`|
|3552|[`mars/xlog/crypt/micro-ecc-master/platform-specific.inc`](../../../mars/xlog/crypt/micro-ecc-master/platform-specific.inc)|包含片段：platform-specific|`fcntl.h`、`3553`、`sys/types.h`、`unistd.h`、`wincrypt.h`、`windows.h`|`3554`|
|3553|[`mars/xlog/crypt/micro-ecc-master/types.h`](../../../mars/xlog/crypt/micro-ecc-master/types.h)|头文件：types|—|`3552`、`3556`|
|3554|[`mars/xlog/crypt/micro-ecc-master/uECC.c`](../../../mars/xlog/crypt/micro-ecc-master/uECC.c)|C 实现：uECC_Curve_t|`3546`、`3549`、`3551`、`3552`、`3555`、`3556`|—|
|3555|[`mars/xlog/crypt/micro-ecc-master/uECC.h`](../../../mars/xlog/crypt/micro-ecc-master/uECC.h)|头文件：uECC_HashContext|`stdint.h`|`3541`、`3554`、`3556`|
|3556|[`mars/xlog/crypt/micro-ecc-master/uECC_vli.h`](../../../mars/xlog/crypt/micro-ecc-master/uECC_vli.h)|头文件：uECC_vli|`3553`、`3555`|`3554`|

## mars/xlog/export_include/xlogger · 日志采集与写入 / export_include / 日志前端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3557|[`mars/xlog/export_include/xlogger/android_xlog.h`](../../../mars/xlog/export_include/xlogger/android_xlog.h)|头文件：__ComLogV|`2994`|—|
|3558|[`mars/xlog/export_include/xlogger/loginfo_extract.h`](../../../mars/xlog/export_include/xlogger/loginfo_extract.h)|头文件：loginfo_extract|—|—|
|3559|[`mars/xlog/export_include/xlogger/preprocessor.h`](../../../mars/xlog/export_include/xlogger/preprocessor.h)|头文件：_f1|—|`3560`|
|3560|[`mars/xlog/export_include/xlogger/xlogger.h`](../../../mars/xlog/export_include/xlogger/xlogger.h)|头文件：XLOGGER_STATIC_ASSERTION_FAILURE<true>|`assert.h`、`2884`、`3559`、`3561`、`stdlib.h`、`string`、`sys/cdefs.h`|—|
|3561|[`mars/xlog/export_include/xlogger/xloggerbase.h`](../../../mars/xlog/export_include/xlogger/xloggerbase.h)|头文件：XLoggerInfo_t|`stdarg.h`、`stdint.h`、`sys/time.h`、`time.h`|`3560`|

## mars/xlog/jni · 日志采集与写入 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3562|[`mars/xlog/jni/ConsoleLog.cc`](../../../mars/xlog/jni/ConsoleLog.cc)|C++ 实现：ConsoleLog|`android/log.h`、`2732`、`2985`、`2994`、`stdio.h`、`string.h`|—|
|3563|[`mars/xlog/jni/Java2C_Xlog.cc`](../../../mars/xlog/jni/Java2C_Xlog.cc)|C++ 实现：Java_com_tencent_mars_xlog_Xlog_newXlogInstance|`jni.h`、`2797`、`2799`、`2801`、`2803`、`2990`、`3518`、`3579`、`string`、`vector`|—|

## mars/xlog/objc · 日志采集与写入 / Apple 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3564|[`mars/xlog/objc/objc_console.mm`](../../../mars/xlog/objc/objc_console.mm)|ObjC++ 实现：mars|`Foundation/Foundation.h`、`2837`、`2985`、`2990`、`3518`、`os/log.h`|—|

## mars/xlog/ohos · 日志采集与写入 / 鸿蒙适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3565|[`mars/xlog/ohos/ConsoleLog.cc`](../../../mars/xlog/ohos/ConsoleLog.cc)|C++ 实现：ConsoleLog|`algorithm`、`cstdio`、`hilog/log.h`、`2994`、`3518`|—|

## mars/xlog/src · 日志采集与写入

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3566|[`mars/xlog/src/appender.cc`](../../../mars/xlog/src/appender.cc)|C++ 实现：日志缓冲与落盘|`algorithm`、`assert.h`、`ctype.h`、`inttypes.h`、`locale`、`0133`、`0492`、`0495`、`0498`、`0602`、`2732`、`2737`、`2812`、`2830`、`2848`、`2886`、`2891`、`2892`、`2898`、`2900`、`2902`、`2923`、`2994`、`3518`、`3570`、`3572`、`3574`、`3575`、`stdio.h`、`string`、`sys/mount.h`、`unistd.h`、`windows.h`、`zlib.h`|—|
|3567|[`mars/xlog/src/appender_unittest.cc`](../../../mars/xlog/src/appender_unittest.cc)|C++ 实现：calc_dump_required_length|`cstring`、`2994`、`3031`、`string`|—|
|3568|[`mars/xlog/src/formater.cc`](../../../mars/xlog/src/formater.cc)|C++ 实现：log_formater|`algorithm`、`assert.h`、`inttypes.h`、`limits.h`、`2848`、`2985`、`2994`、`stdio.h`|—|
|3569|[`mars/xlog/src/log_base_buffer.cc`](../../../mars/xlog/src/log_base_buffer.cc)|C++ 实现：LogBaseBuffer::GetPeriodLogsWithTimeoutMs|`algorithm`、`assert.h`、`cstdio`、`errno.h`、`2739`、`3542`、`3543`、`3570`、`stdio.h`、`string.h`、`thread`|—|
|3570|[`mars/xlog/src/log_base_buffer.h`](../../../mars/xlog/src/log_base_buffer.h)|头文件：LogBaseBuffer|`2732`、`2848`、`stdint.h`、`string`|`3566`、`3569`、`3571`、`3572`、`3574`|
|3571|[`mars/xlog/src/log_zlib_buffer.cc`](../../../mars/xlog/src/log_zlib_buffer.cc)|C++ 实现：LogZlibBuffer::LogZlibBuffer|`algorithm`、`assert.h`、`cstdio`、`errno.h`、`3542`、`3543`、`3570`、`3572`、`stdio.h`、`string.h`、`sys/time.h`、`time.h`|—|
|3572|[`mars/xlog/src/log_zlib_buffer.h`](../../../mars/xlog/src/log_zlib_buffer.h)|头文件：LogZlibBuffer|`2732`、`2848`、`3570`、`stdint.h`、`string`、`zlib.h`、`zlib/zlib.h`|`3566`、`3571`|
|3573|[`mars/xlog/src/log_zstd_buffer.cc`](../../../mars/xlog/src/log_zstd_buffer.cc)|C++ 实现：LogZstdBuffer::LogZstdBuffer|`algorithm`、`assert.h`、`cstdio`、`errno.h`、`3542`、`3543`、`3574`、`stdio.h`、`string.h`、`sys/time.h`、`time.h`|—|
|3574|[`mars/xlog/src/log_zstd_buffer.h`](../../../mars/xlog/src/log_zstd_buffer.h)|头文件：LogZstdBuffer|`2732`、`2848`、`3570`、`3907`、`stdint.h`、`string`|`3566`、`3573`|
|3575|[`mars/xlog/src/xlogger_appender.h`](../../../mars/xlog/src/xlogger_appender.h)|头文件：XloggerAppender|`0602`、`2891`、`2898`、`2994`、`3518`|`3566`、`3576`|
|3576|[`mars/xlog/src/xlogger_interface.cc`](../../../mars/xlog/src/xlogger_interface.cc)|C++ 实现：NewXloggerInstance(const XLogConfig& _config, TLogLevel _level)|`functional`、`map`、`2892`、`2893`、`2992`、`3575`、`3579`|—|

## mars/xlog/unix · 日志采集与写入 / Unix 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3577|[`mars/xlog/unix/ConsoleLog.cc`](../../../mars/xlog/unix/ConsoleLog.cc)|C++ 实现：ConsoleLog|`2985`、`2990`|—|

## mars/xlog · 日志采集与写入

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3578|[`mars/xlog/xlogger.h`](../../../mars/xlog/xlogger.h)|头文件：xlogger|`2990`|`0019`、`3072`、`3425`、`4042`、`4048`、`4071`、`4137`、`4142`、`4218`、`4688`、`4695`、`4711`、`4717`、`4799`、`4804`、`4831`、`4840`、`4842`、`4849`|
|3579|[`mars/xlog/xlogger_interface.h`](../../../mars/xlog/xlogger_interface.h)|头文件：xlogger_interface|`3518`、`stdint.h`、`xloggerbase.h`|`3563`、`3576`|
