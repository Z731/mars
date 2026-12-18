# vendor · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](vendor-types.md)

## mars/googlemock · C++ 模拟对象

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2997|[`mars/googlemock/.clang-format`](../../../mars/googlemock/.clang-format)|工程文件：.clang-format|—|—|

## mars/googlemock/include/gmock · C++ 模拟对象 / 公开头文件 / gmock

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2998|[`mars/googlemock/include/gmock/gmock-actions.h`](../../../mars/googlemock/include/gmock/gmock-actions.h)|头文件：BuiltInDefaultValueGetter|`algorithm`、`errno.h`、`functional`、`3011`、`3012`、`3013`、`memory`、`string`、`tuple`、`type_traits`、`utility`|`3002`、`3005`、`3006`|
|2999|[`mars/googlemock/include/gmock/gmock-cardinalities.h`](../../../mars/googlemock/include/gmock/gmock-cardinalities.h)|头文件：CardinalityInterface|`limits.h`、`3012`、`3031`、`memory`、`ostream`|`3005`、`3006`、`3015`|
|3000|[`mars/googlemock/include/gmock/gmock-function-mocker.h`](../../../mars/googlemock/include/gmock/gmock-function-mocker.h)|头文件：ThisRefAdjuster|`3005`、`3011`、`3013`、`type_traits`、`utility`|`3006`|
|3001|[`mars/googlemock/include/gmock/gmock-matchers.h`](../../../mars/googlemock/include/gmock/gmock-matchers.h)|头文件：StringMatchResultListener|`algorithm`、`cmath`、`exception`、`functional`、`initializer_list`、`ios`、`iterator`、`limits`、`3009`、`3011`、`3012`、`3013`、`3031`、`memory`、`ostream`、`sstream`、`string`、`type_traits`、`utility`、`vector`|`3003`、`3005`、`3006`、`3017`|
|3002|[`mars/googlemock/include/gmock/gmock-more-actions.h`](../../../mars/googlemock/include/gmock/gmock-more-actions.h)|头文件：InvokeArgumentAction|`2998`、`3008`、`3012`、`memory`、`utility`|`3006`|
|3003|[`mars/googlemock/include/gmock/gmock-more-matchers.h`](../../../mars/googlemock/include/gmock/gmock-more-matchers.h)|头文件：IsEmptyMatcher|`3001`、`ostream`、`string`|`3006`|
|3004|[`mars/googlemock/include/gmock/gmock-nice-strict.h`](../../../mars/googlemock/include/gmock/gmock-nice-strict.h)|头文件：NiceMockImpl|`cstdint`、`3005`、`3012`、`type_traits`|`3006`|
|3005|[`mars/googlemock/include/gmock/gmock-spec-builders.h`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h)|头文件：UntypedOnCallSpecBase|`cstdint`、`functional`、`map`、`2998`、`2999`、`3001`、`3011`、`3012`、`3031`、`memory`、`ostream`、`set`、`sstream`、`stdexcept`、`string`、`type_traits`、`utility`、`vector`|`3000`、`3004`、`3018`|
|3006|[`mars/googlemock/include/gmock/gmock.h`](../../../mars/googlemock/include/gmock/gmock.h)|头文件：gmock|`2998`、`2999`、`3000`、`3001`、`3002`、`3003`、`3004`、`3011`、`3012`|`3014`、`3016`、`3018`、`3019`、`3020`、`4435`、`4445`|

## mars/googlemock/include/gmock/internal/custom · C++ 模拟对象 / 公开头文件 / gmock / internal / custom

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3007|[`mars/googlemock/include/gmock/internal/custom/README.md`](../../../mars/googlemock/include/gmock/internal/custom/README.md)|说明文档：Customization Points|—|—|
|3008|[`mars/googlemock/include/gmock/internal/custom/gmock-generated-actions.h`](../../../mars/googlemock/include/gmock/internal/custom/gmock-generated-actions.h)|头文件：gmock-generated-actions|—|`3002`|
|3009|[`mars/googlemock/include/gmock/internal/custom/gmock-matchers.h`](../../../mars/googlemock/include/gmock/internal/custom/gmock-matchers.h)|头文件：gmock-matchers|—|`3001`|
|3010|[`mars/googlemock/include/gmock/internal/custom/gmock-port.h`](../../../mars/googlemock/include/gmock/internal/custom/gmock-port.h)|头文件：gmock-port|—|`3012`|

## mars/googlemock/include/gmock/internal · C++ 模拟对象 / 公开头文件 / gmock / internal

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3011|[`mars/googlemock/include/gmock/internal/gmock-internal-utils.h`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h)|头文件：KindOf|`3012`、`3031`、`ostream`、`stdio.h`、`string`、`type_traits`、`vector`|`2998`、`3000`、`3001`、`3005`、`3006`、`3015`、`3016`|
|3012|[`mars/googlemock/include/gmock/internal/gmock-port.h`](../../../mars/googlemock/include/gmock/internal/gmock-port.h)|头文件：gmock-port|`absl/flags/declare.h`、`absl/flags/flag.h`、`assert.h`、`cstdint`、`iostream`、`3010`、`3043`、`stdlib.h`|`2998`、`2999`、`3001`、`3002`、`3004`、`3005`、`3006`、`3011`、`3016`、`3019`|
|3013|[`mars/googlemock/include/gmock/internal/gmock-pp.h`](../../../mars/googlemock/include/gmock/internal/gmock-pp.h)|头文件：gmock-pp|—|`2998`、`3000`、`3001`|

## mars/googlemock/src · C++ 模拟对象

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3014|[`mars/googlemock/src/gmock-all.cc`](../../../mars/googlemock/src/gmock-all.cc)|C++ 实现：gmock-all|`3006`、`src/gmock-cardinalities.cc`、`src/gmock-internal-utils.cc`、`src/gmock-matchers.cc`、`src/gmock-spec-builders.cc`、`src/gmock.cc`|—|
|3015|[`mars/googlemock/src/gmock-cardinalities.cc`](../../../mars/googlemock/src/gmock-cardinalities.cc)|C++ 实现：BetweenCardinalityImpl|`limits.h`、`2999`、`3011`、`3031`、`ostream`、`sstream`、`string`|—|
|3016|[`mars/googlemock/src/gmock-internal-utils.cc`](../../../mars/googlemock/src/gmock-internal-utils.cc)|C++ 实现：GoogleTestFailureReporter|`array`、`cctype`、`cstdint`、`cstring`、`ctype.h`、`iostream`、`3006`、`3011`、`3012`、`3031`、`ostream`、`string`、`vector`|—|
|3017|[`mars/googlemock/src/gmock-matchers.cc`](../../../mars/googlemock/src/gmock-matchers.cc)|C++ 实现：MaxBipartiteMatchState|`iostream`、`3001`、`sstream`、`string`、`string.h`、`vector`|—|
|3018|[`mars/googlemock/src/gmock-spec-builders.cc`](../../../mars/googlemock/src/gmock-spec-builders.cc)|C++ 实现：MockObjectState|`iostream`、`map`、`3005`、`3006`、`3031`、`3043`、`memory`、`qurt_event.h`、`set`、`sstream`、`stdlib.h`、`string`、`unistd.h`、`unordered_map`、`vector`|—|
|3019|[`mars/googlemock/src/gmock.cc`](../../../mars/googlemock/src/gmock.cc)|C++ 实现：ParseGoogleMockFlagValue(const char* str, const char* flag_name, bool def_optional)|`3006`、`3012`、`string`|—|
|3020|[`mars/googlemock/src/gmock_main.cc`](../../../mars/googlemock/src/gmock_main.cc)|C++ 实现：setup|`iostream`、`3006`、`3031`、`tchar.h`|—|

## mars/googletest · C++ 单测框架

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3021|[`mars/googletest/.clang-format`](../../../mars/googletest/.clang-format)|工程文件：.clang-format|—|—|

## mars/googletest/include/gtest · C++ 单测框架 / 公开头文件 / gtest

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3022|[`mars/googletest/include/gtest/gtest-assertion-result.h`](../../../mars/googletest/include/gtest/gtest-assertion-result.h)|头文件：AssertionResult|`3025`、`3043`、`memory`、`ostream`、`string`、`type_traits`|`3031`、`3032`、`3047`、`3056`|
|3023|[`mars/googletest/include/gtest/gtest-death-test.h`](../../../mars/googletest/include/gtest/gtest-death-test.h)|头文件：ExitedWithCode|`3038`|`3031`、`3048`|
|3024|[`mars/googletest/include/gtest/gtest-matchers.h`](../../../mars/googletest/include/gtest/gtest-matchers.h)|头文件：MatchResultListener|`atomic`、`functional`、`3027`、`3040`、`3043`、`memory`、`ostream`、`string`、`type_traits`|`3031`、`3038`、`3051`|
|3025|[`mars/googletest/include/gtest/gtest-message.h`](../../../mars/googletest/include/gtest/gtest-message.h)|头文件：Message|`absl/strings/internal/has_absl_stringify.h`、`absl/strings/str_cat.h`、`limits`、`3043`、`memory`、`ostream`、`sstream`、`string`、`type_traits`|`3022`、`3031`、`3040`、`3047`、`3048`、`3049`、`3052`|
|3026|[`mars/googletest/include/gtest/gtest-param-test.h`](../../../mars/googletest/include/gtest/gtest-param-test.h)|头文件：FooTest|`iterator`、`3040`、`3041`、`3043`、`utility`|`3031`|
|3027|[`mars/googletest/include/gtest/gtest-printers.h`](../../../mars/googletest/include/gtest/gtest-printers.h)|头文件：ContainerPrinter|`absl/strings/internal/has_absl_stringify.h`、`absl/strings/str_cat.h`、`functional`、`3036`、`3040`、`3043`、`memory`、`ostream`、`sstream`、`string`、`tuple`、`type_traits`、`typeinfo`、`utility`、`vector`|`3024`、`3031`、`3041`、`3053`|
|3028|[`mars/googletest/include/gtest/gtest-spi.h`](../../../mars/googletest/include/gtest/gtest-spi.h)|头文件：TestPartResultReporterInterface|`3031`、`string`|`3050`、`3052`、`3056`|
|3029|[`mars/googletest/include/gtest/gtest-test-part.h`](../../../mars/googletest/include/gtest/gtest-test-part.h)|头文件：TestPartResult|`iosfwd`、`3040`、`3044`、`ostream`、`string`、`vector`|`3031`、`3041`、`3054`|
|3030|[`mars/googletest/include/gtest/gtest-typed-test.h`](../../../mars/googletest/include/gtest/gtest-typed-test.h)|头文件：FooTest|`3040`、`3043`、`3045`|`3031`、`3055`|
|3031|[`mars/googletest/include/gtest/gtest.h`](../../../mars/googletest/include/gtest/gtest.h)|头文件：GTestNonCopyable|`cstddef`、`cstdint`、`iomanip`、`limits`、`3022`、`3023`、`3024`、`3025`、`3026`、`3027`、`3029`、`3030`、`3032`、`3033`、`3040`、`3044`、`memory`、`ostream`、`set`、`sstream`、`string`、`type_traits`、`vector`|`2740`、`2887`、`2911`、`2999`、`3001`、`3005`、`3011`、`3015`、`3016`、`3018`、`3020`、`3028`、`3046`、`3050`、`3055`、`3056`、`3057`、`3496`、`3497`、`3498`、`3499`、`3500`、`3502`、`3503`、`3504`、`3506`、`3507`、`3510`、`3567`、`3725`、`3726`、`3755`、`3756`、`3769`、`3770`、`3771`、`3772`、`3773`、`3774`|
|3032|[`mars/googletest/include/gtest/gtest_pred_impl.h`](../../../mars/googletest/include/gtest/gtest_pred_impl.h)|头文件：AssertPred1Helper|`3022`、`3040`、`3043`|`3031`|
|3033|[`mars/googletest/include/gtest/gtest_prod.h`](../../../mars/googletest/include/gtest/gtest_prod.h)|头文件：gtest_prod|—|`3031`|

## mars/googletest/include/gtest/internal/custom · C++ 单测框架 / 公开头文件 / gtest / internal / custom

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3034|[`mars/googletest/include/gtest/internal/custom/README.md`](../../../mars/googletest/include/gtest/internal/custom/README.md)|说明文档：Customization Points|—|—|
|3035|[`mars/googletest/include/gtest/internal/custom/gtest-port.h`](../../../mars/googletest/include/gtest/internal/custom/gtest-port.h)|头文件：gtest-port|—|`3043`|
|3036|[`mars/googletest/include/gtest/internal/custom/gtest-printers.h`](../../../mars/googletest/include/gtest/internal/custom/gtest-printers.h)|头文件：gtest-printers|—|`3027`|
|3037|[`mars/googletest/include/gtest/internal/custom/gtest.h`](../../../mars/googletest/include/gtest/internal/custom/gtest.h)|头文件：gtest|—|`3048`、`3056`|

## mars/googletest/include/gtest/internal · C++ 单测框架 / 公开头文件 / gtest / internal

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3038|[`mars/googletest/include/gtest/internal/gtest-death-test-internal.h`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h)|头文件：DeathTestFactory|`3024`、`3040`、`memory`、`stdio.h`、`string`|`3023`|
|3039|[`mars/googletest/include/gtest/internal/gtest-filepath.h`](../../../mars/googletest/include/gtest/internal/gtest-filepath.h)|头文件：FilePath|`3043`、`3044`、`string`|`3040`、`3049`|
|3040|[`mars/googletest/include/gtest/internal/gtest-internal.h`](../../../mars/googletest/include/gtest/internal/gtest-internal.h)|头文件：IgnoredValue|`cstdint`、`ctype.h`、`float.h`、`functional`、`iomanip`、`limits`、`map`、`3025`、`3039`、`3043`、`3044`、`3045`、`set`、`stdexcept`、`stdlib.h`、`string`、`string.h`、`sys/types.h`、`sys/wait.h`、`type_traits`、`unistd.h`、`utility`、`vector`|`3024`、`3026`、`3027`、`3029`、`3030`、`3031`、`3032`、`3038`、`3041`、`3051`、`3052`|
|3041|[`mars/googletest/include/gtest/internal/gtest-param-util.h`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h)|头文件：TestParamInfo|`cassert`、`ctype.h`、`iterator`、`map`、`3027`、`3029`、`3040`、`3043`、`memory`、`ostream`、`set`、`string`、`tuple`、`type_traits`、`utility`、`vector`|`3026`|
|3042|[`mars/googletest/include/gtest/internal/gtest-port-arch.h`](../../../mars/googletest/include/gtest/internal/gtest-port-arch.h)|头文件：gtest-port-arch|`TargetConditionals.h`、`winapifamily.h`|`3043`|
|3043|[`mars/googletest/include/gtest/internal/gtest-port.h`](../../../mars/googletest/include/gtest/internal/gtest-port.h)|头文件：Secret|`AvailabilityMacros.h`、`TargetConditionals.h`、`absl/flags/declare.h`、`absl/flags/flag.h`、`absl/flags/reflection.h`、`absl/strings/string_view.h`、`absl/types/any.h`、`absl/types/optional.h`、`absl/types/variant.h`、`android/api-level.h`、`any`、`cerrno`、`condition_variable`、`cstdint`、`ctype.h`、`direct.h`、`io.h`、`iostream`、`limits`、`locale`、`3035`、`3042`、`memory`、`mutex`、`optional`、`ostream`、`pthread.h`、`re2/re2.h`、`regex.h`、`stddef.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`string_view`、`strings.h`、`sys/stat.h`、`sys/types.h`、`time.h`、`tuple`、`type_traits`、`typeinfo`、`unistd.h`、`variant`、`vector`|`3012`、`3018`、`3022`、`3024`、`3025`、`3026`、`3027`、`3030`、`3032`、`3039`、`3040`、`3041`、`3044`、`3045`、`3048`、`3049`、`3050`、`3051`、`3052`、`3053`、`3054`、`3056`|
|3044|[`mars/googletest/include/gtest/internal/gtest-string.h`](../../../mars/googletest/include/gtest/internal/gtest-string.h)|头文件：String|`cstdint`、`3043`、`mem.h`、`sstream`、`string`、`string.h`|`3029`、`3031`、`3039`、`3040`、`3048`、`3049`、`3052`|
|3045|[`mars/googletest/include/gtest/internal/gtest-type-util.h`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h)|头文件：None|`acxx_demangle.h`、`cxxabi.h`、`3043`、`string`、`type_traits`、`typeinfo`|`3030`、`3040`|

## mars/googletest/src · C++ 单测框架

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3046|[`mars/googletest/src/gtest-all.cc`](../../../mars/googletest/src/gtest-all.cc)|C++ 实现：gtest-all|`3031`、`src/gtest-assertion-result.cc`、`src/gtest-death-test.cc`、`src/gtest-filepath.cc`、`src/gtest-matchers.cc`、`src/gtest-port.cc`、`src/gtest-printers.cc`、`src/gtest-test-part.cc`、`src/gtest-typed-test.cc`、`src/gtest.cc`|—|
|3047|[`mars/googletest/src/gtest-assertion-result.cc`](../../../mars/googletest/src/gtest-assertion-result.cc)|C++ 实现：AssertionResult::AssertionResult|`3022`、`3025`、`string`、`utility`|—|
|3048|[`mars/googletest/src/gtest-death-test.cc`](../../../mars/googletest/src/gtest-death-test.cc)|C++ 实现：DeathTestImpl|`crt_externs.h`、`errno.h`、`fcntl.h`、`functional`、`lib/fdio/fd.h`、`lib/fdio/io.h`、`lib/fdio/spawn.h`、`lib/zx/channel.h`、`lib/zx/port.h`、`lib/zx/process.h`、`lib/zx/socket.h`、`limits.h`、`3023`、`3025`、`3037`、`3043`、`3044`、`memory`、`signal.h`、`spawn.h`、`src/gtest-internal-inl.h`、`sstream`、`stdarg.h`、`string`、`sys/mman.h`、`sys/wait.h`、`utility`、`vector`、`windows.h`、`zircon/processargs.h`、`zircon/syscalls.h`、`zircon/syscalls/policy.h`、`zircon/syscalls/port.h`|—|
|3049|[`mars/googletest/src/gtest-filepath.cc`](../../../mars/googletest/src/gtest-filepath.cc)|C++ 实现：IsPathSeparator|`climits`、`direct.h`、`io.h`、`iterator`、`limits.h`、`3025`、`3039`、`3043`、`3044`、`stdlib.h`、`string`、`windows.h`|—|
|3050|[`mars/googletest/src/gtest-internal-inl.h`](../../../mars/googletest/src/gtest-internal-inl.h)|头文件：GTestFlagSaver|`algorithm`、`arpa/inet.h`、`cstdint`、`errno.h`、`3028`、`3031`、`3043`、`memory`、`netdb.h`、`set`、`stddef.h`、`stdlib.h`、`string`、`string.h`、`vector`、`windows.h`|—|
|3051|[`mars/googletest/src/gtest-matchers.cc`](../../../mars/googletest/src/gtest-matchers.cc)|C++ 实现：Matcher<const std::string&>::Matcher|`3024`、`3040`、`3043`、`string`|—|
|3052|[`mars/googletest/src/gtest-port.cc`](../../../mars/googletest/src/gtest-port.cc)|C++ 实现：MemoryIsNotDeallocated|`crtdbg.h`、`cstdint`、`devctl.h`、`fcntl.h`、`fstream`、`io.h`、`limits.h`、`mach/mach_init.h`、`mach/task.h`、`mach/vm_map.h`、`map`、`3025`、`3028`、`3040`、`3043`、`3044`、`memory`、`ostream`、`procinfo.h`、`src/gtest-internal-inl.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`sys/procfs.h`、`sys/stat.h`、`sys/sysctl.h`、`sys/types.h`、`sys/user.h`、`unistd.h`、`utility`、`vector`、`windows.h`、`zircon/process.h`、`zircon/syscalls.h`|—|
|3053|[`mars/googletest/src/gtest-printers.cc`](../../../mars/googletest/src/gtest-printers.cc)|C++ 实现：PrintByteSegmentInObjectTo|`cctype`、`cstdint`、`cwchar`、`iomanip`、`ios`、`3027`、`3043`、`ostream`、`src/gtest-internal-inl.h`、`stdio.h`、`string`、`type_traits`|—|
|3054|[`mars/googletest/src/gtest-test-part.cc`](../../../mars/googletest/src/gtest-test-part.cc)|C++ 实现：TestPartResult::ExtractSummary|`3029`、`3043`、`ostream`、`src/gtest-internal-inl.h`、`string`|—|
|3055|[`mars/googletest/src/gtest-typed-test.cc`](../../../mars/googletest/src/gtest-typed-test.cc)|C++ 实现：SkipSpaces(const char* str)|`3030`、`3031`、`set`、`string`、`vector`|—|
|3056|[`mars/googletest/src/gtest.cc`](../../../mars/googletest/src/gtest.cc)|C++ 实现：FailureTest|`absl/container/flat_hash_set.h`、`absl/debugging/failure_signal_handler.h`、`absl/debugging/stacktrace.h`、`absl/debugging/symbolize.h`、`absl/flags/parse.h`、`absl/flags/usage.h`、`absl/strings/str_cat.h`、`absl/strings/str_replace.h`、`absl/strings/string_view.h`、`absl/strings/strip.h`、`algorithm`、`arpa/inet.h`、`chrono`、`cmath`、`crt_externs.h`、`crtdbg.h`、`cstdint`、`cstdlib`、`cstring`、`ctype.h`、`fcntl.h`、`initializer_list`、`io.h`、`iomanip`、`ios`、`iostream`、`iterator`、`limits`、`limits.h`、`list`、`map`、`3022`、`3028`、`3031`、`3037`、`3043`、`netdb.h`、`ostream`、`sched.h`、`set`、`src/gtest-internal-inl.h`、`sstream`、`stdarg.h`、`stdexcept`、`stdio.h`、`stdlib.h`、`string`、`strings.h`、`sys/mman.h`、`sys/socket.h`、`sys/stat.h`、`sys/time.h`、`sys/timeb.h`、`sys/types.h`、`time.h`、`unistd.h`、`unordered_set`、`utility`、`vector`、`wchar.h`、`wctype.h`、`windows.h`|—|
|3057|[`mars/googletest/src/gtest_main.cc`](../../../mars/googletest/src/gtest_main.cc)|C++ 实现：setup|`cstdio`、`3031`|—|

## mars/openssl/include/openssl · 加密接口与平台预编译包 / 公开头文件

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3128|[`mars/openssl/include/openssl/aes.h`](../../../mars/openssl/include/openssl/aes.h)|头文件：aes_key_st|`openssl/opensslconf.h`、`stddef.h`|—|
|3129|[`mars/openssl/include/openssl/asn1.h`](../../../mars/openssl/include/openssl/asn1.h)|头文件：asn1_string_st|`openssl/asn1err.h`、`openssl/bio.h`、`openssl/bn.h`、`openssl/e_os2.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`、`openssl/symhacks.h`、`time.h`|—|
|3130|[`mars/openssl/include/openssl/asn1_mac.h`](../../../mars/openssl/include/openssl/asn1_mac.h)|头文件：asn1_mac|—|—|
|3131|[`mars/openssl/include/openssl/asn1err.h`](../../../mars/openssl/include/openssl/asn1err.h)|头文件：asn1err|`openssl/symhacks.h`|—|
|3132|[`mars/openssl/include/openssl/asn1t.h`](../../../mars/openssl/include/openssl/asn1t.h)|头文件：ASN1_TEMPLATE_st|`openssl/asn1.h`、`openssl/e_os2.h`、`stddef.h`|—|
|3133|[`mars/openssl/include/openssl/async.h`](../../../mars/openssl/include/openssl/async.h)|头文件：async|`openssl/asyncerr.h`、`stdlib.h`|—|
|3134|[`mars/openssl/include/openssl/asyncerr.h`](../../../mars/openssl/include/openssl/asyncerr.h)|头文件：asyncerr|`openssl/symhacks.h`|—|
|3135|[`mars/openssl/include/openssl/bio.h`](../../../mars/openssl/include/openssl/bio.h)|头文件：bio_dgram_sctp_sndinfo|`openssl/bioerr.h`、`openssl/crypto.h`、`openssl/e_os2.h`、`stdarg.h`、`stdio.h`|—|
|3136|[`mars/openssl/include/openssl/bioerr.h`](../../../mars/openssl/include/openssl/bioerr.h)|头文件：bioerr|`openssl/symhacks.h`|—|
|3137|[`mars/openssl/include/openssl/blowfish.h`](../../../mars/openssl/include/openssl/blowfish.h)|头文件：bf_key_st|`openssl/e_os2.h`、`openssl/opensslconf.h`|—|
|3138|[`mars/openssl/include/openssl/bn.h`](../../../mars/openssl/include/openssl/bn.h)|头文件：bn|`openssl/bnerr.h`、`openssl/crypto.h`、`openssl/e_os2.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`stdio.h`|—|
|3139|[`mars/openssl/include/openssl/bnerr.h`](../../../mars/openssl/include/openssl/bnerr.h)|头文件：bnerr|`openssl/symhacks.h`|—|
|3140|[`mars/openssl/include/openssl/buffer.h`](../../../mars/openssl/include/openssl/buffer.h)|头文件：buf_mem_st|`openssl/buffererr.h`、`openssl/crypto.h`、`openssl/ossl_typ.h`、`stddef.h`、`sys/types.h`|—|
|3141|[`mars/openssl/include/openssl/buffererr.h`](../../../mars/openssl/include/openssl/buffererr.h)|头文件：buffererr|`openssl/symhacks.h`|—|
|3142|[`mars/openssl/include/openssl/camellia.h`](../../../mars/openssl/include/openssl/camellia.h)|头文件：camellia_key_st|`openssl/opensslconf.h`、`stddef.h`|—|
|3143|[`mars/openssl/include/openssl/cast.h`](../../../mars/openssl/include/openssl/cast.h)|头文件：cast_key_st|`openssl/opensslconf.h`|—|
|3144|[`mars/openssl/include/openssl/cmac.h`](../../../mars/openssl/include/openssl/cmac.h)|头文件：cmac|`openssl/evp.h`|—|
|3145|[`mars/openssl/include/openssl/cms.h`](../../../mars/openssl/include/openssl/cms.h)|头文件：cms|`openssl/cmserr.h`、`openssl/opensslconf.h`、`openssl/x509.h`、`openssl/x509v3.h`|—|
|3146|[`mars/openssl/include/openssl/cmserr.h`](../../../mars/openssl/include/openssl/cmserr.h)|头文件：cmserr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3147|[`mars/openssl/include/openssl/comp.h`](../../../mars/openssl/include/openssl/comp.h)|头文件：comp|`openssl/comperr.h`、`openssl/crypto.h`、`openssl/opensslconf.h`|—|
|3148|[`mars/openssl/include/openssl/comperr.h`](../../../mars/openssl/include/openssl/comperr.h)|头文件：comperr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3149|[`mars/openssl/include/openssl/conf.h`](../../../mars/openssl/include/openssl/conf.h)|头文件：CONF_VALUE|`openssl/bio.h`、`openssl/conferr.h`、`openssl/e_os2.h`、`openssl/lhash.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`|—|
|3150|[`mars/openssl/include/openssl/conf_api.h`](../../../mars/openssl/include/openssl/conf_api.h)|头文件：conf_api|`openssl/conf.h`、`openssl/lhash.h`|—|
|3151|[`mars/openssl/include/openssl/conferr.h`](../../../mars/openssl/include/openssl/conferr.h)|头文件：conferr|`openssl/symhacks.h`|—|
|3152|[`mars/openssl/include/openssl/crypto.h`](../../../mars/openssl/include/openssl/crypto.h)|头文件：CRYPTO_dynlock|`openssl/cryptoerr.h`、`openssl/e_os2.h`、`openssl/ebcdic.h`、`openssl/opensslconf.h`、`openssl/opensslv.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`、`openssl/symhacks.h`、`pthread.h`、`stdio.h`、`stdlib.h`、`time.h`|`2941`|
|3153|[`mars/openssl/include/openssl/cryptoerr.h`](../../../mars/openssl/include/openssl/cryptoerr.h)|头文件：cryptoerr|`openssl/symhacks.h`|—|
|3154|[`mars/openssl/include/openssl/ct.h`](../../../mars/openssl/include/openssl/ct.h)|头文件：ct|`openssl/cterr.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`、`openssl/x509.h`|—|
|3155|[`mars/openssl/include/openssl/cterr.h`](../../../mars/openssl/include/openssl/cterr.h)|头文件：cterr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3156|[`mars/openssl/include/openssl/des.h`](../../../mars/openssl/include/openssl/des.h)|头文件：DES_ks|`openssl/e_os2.h`、`openssl/opensslconf.h`|—|
|3157|[`mars/openssl/include/openssl/dh.h`](../../../mars/openssl/include/openssl/dh.h)|头文件：dh|`openssl/asn1.h`、`openssl/bio.h`、`openssl/bn.h`、`openssl/dherr.h`、`openssl/e_os2.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`|—|
|3158|[`mars/openssl/include/openssl/dherr.h`](../../../mars/openssl/include/openssl/dherr.h)|头文件：dherr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3159|[`mars/openssl/include/openssl/dsa.h`](../../../mars/openssl/include/openssl/dsa.h)|头文件：dsa|`openssl/bio.h`、`openssl/bn.h`、`openssl/crypto.h`、`openssl/dh.h`、`openssl/dsaerr.h`、`openssl/e_os2.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`|—|
|3160|[`mars/openssl/include/openssl/dsaerr.h`](../../../mars/openssl/include/openssl/dsaerr.h)|头文件：dsaerr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3161|[`mars/openssl/include/openssl/dtls1.h`](../../../mars/openssl/include/openssl/dtls1.h)|头文件：dtls1|—|—|
|3162|[`mars/openssl/include/openssl/e_os2.h`](../../../mars/openssl/include/openssl/e_os2.h)|头文件：e_os2|`inttypes.h`、`openssl/opensslconf.h`、`stdint.h`|—|
|3163|[`mars/openssl/include/openssl/ebcdic.h`](../../../mars/openssl/include/openssl/ebcdic.h)|头文件：ebcdic|`stdlib.h`|—|
|3164|[`mars/openssl/include/openssl/ec.h`](../../../mars/openssl/include/openssl/ec.h)|头文件：EC_builtin_curve|`openssl/asn1.h`、`openssl/bn.h`、`openssl/ecerr.h`、`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3165|[`mars/openssl/include/openssl/ecdh.h`](../../../mars/openssl/include/openssl/ecdh.h)|头文件：ecdh|`openssl/ec.h`|—|
|3166|[`mars/openssl/include/openssl/ecdsa.h`](../../../mars/openssl/include/openssl/ecdsa.h)|头文件：ecdsa|`openssl/ec.h`|—|
|3167|[`mars/openssl/include/openssl/ecerr.h`](../../../mars/openssl/include/openssl/ecerr.h)|头文件：ecerr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3168|[`mars/openssl/include/openssl/engine.h`](../../../mars/openssl/include/openssl/engine.h)|头文件：ENGINE_CMD_DEFN_st|`openssl/bn.h`、`openssl/dh.h`、`openssl/dsa.h`、`openssl/ec.h`、`openssl/engineerr.h`、`openssl/err.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/rand.h`、`openssl/rsa.h`、`openssl/symhacks.h`、`openssl/ui.h`、`openssl/x509.h`|—|
|3169|[`mars/openssl/include/openssl/engineerr.h`](../../../mars/openssl/include/openssl/engineerr.h)|头文件：engineerr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3170|[`mars/openssl/include/openssl/err.h`](../../../mars/openssl/include/openssl/err.h)|头文件：err_state_st|`errno.h`、`openssl/bio.h`、`openssl/e_os2.h`、`openssl/lhash.h`、`openssl/ossl_typ.h`、`stdio.h`、`stdlib.h`|—|
|3171|[`mars/openssl/include/openssl/evp.h`](../../../mars/openssl/include/openssl/evp.h)|头文件：EVP_CTRL_TLS1_1_MULTIBLOCK_PARAM|`openssl/bio.h`、`openssl/evperr.h`、`openssl/objects.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/symhacks.h`|—|
|3172|[`mars/openssl/include/openssl/evperr.h`](../../../mars/openssl/include/openssl/evperr.h)|头文件：evperr|`openssl/symhacks.h`|—|
|3173|[`mars/openssl/include/openssl/hmac.h`](../../../mars/openssl/include/openssl/hmac.h)|头文件：hmac|`openssl/evp.h`、`openssl/opensslconf.h`|—|
|3174|[`mars/openssl/include/openssl/idea.h`](../../../mars/openssl/include/openssl/idea.h)|头文件：idea_key_st|`openssl/opensslconf.h`|—|
|3175|[`mars/openssl/include/openssl/kdf.h`](../../../mars/openssl/include/openssl/kdf.h)|头文件：kdf|`openssl/kdferr.h`|—|
|3176|[`mars/openssl/include/openssl/kdferr.h`](../../../mars/openssl/include/openssl/kdferr.h)|头文件：kdferr|`openssl/symhacks.h`|—|
|3177|[`mars/openssl/include/openssl/lhash.h`](../../../mars/openssl/include/openssl/lhash.h)|头文件：lhash|`openssl/bio.h`、`openssl/e_os2.h`|—|
|3178|[`mars/openssl/include/openssl/md2.h`](../../../mars/openssl/include/openssl/md2.h)|头文件：MD2state_st|`openssl/opensslconf.h`、`stddef.h`|—|
|3179|[`mars/openssl/include/openssl/md4.h`](../../../mars/openssl/include/openssl/md4.h)|头文件：MD4state_st|`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`|—|
|3180|[`mars/openssl/include/openssl/md5.h`](../../../mars/openssl/include/openssl/md5.h)|头文件：MD5state_st|`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`|`3475`|
|3181|[`mars/openssl/include/openssl/mdc2.h`](../../../mars/openssl/include/openssl/mdc2.h)|头文件：mdc2_ctx_st|`openssl/des.h`、`openssl/opensslconf.h`、`stdlib.h`|—|
|3182|[`mars/openssl/include/openssl/modes.h`](../../../mars/openssl/include/openssl/modes.h)|头文件：modes|`stddef.h`|—|
|3183|[`mars/openssl/include/openssl/obj_mac.h`](../../../mars/openssl/include/openssl/obj_mac.h)|头文件：obj_mac|—|—|
|3184|[`mars/openssl/include/openssl/objects.h`](../../../mars/openssl/include/openssl/objects.h)|头文件：obj_name_st|`openssl/asn1.h`、`openssl/bio.h`、`openssl/obj_mac.h`、`openssl/objectserr.h`|—|
|3185|[`mars/openssl/include/openssl/objectserr.h`](../../../mars/openssl/include/openssl/objectserr.h)|头文件：objectserr|`openssl/symhacks.h`|—|
|3186|[`mars/openssl/include/openssl/ocsp.h`](../../../mars/openssl/include/openssl/ocsp.h)|头文件：ocsp|`openssl/ocsperr.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`、`openssl/x509.h`、`openssl/x509v3.h`|—|
|3187|[`mars/openssl/include/openssl/ocsperr.h`](../../../mars/openssl/include/openssl/ocsperr.h)|头文件：ocsperr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3188|[`mars/openssl/include/openssl/opensslconf-android.h`](../../../mars/openssl/include/openssl/opensslconf-android.h)|头文件：opensslconf-android|`openssl/opensslconf_android-arm.h`、`openssl/opensslconf_android-arm64.h`、`openssl/opensslconf_android-x86.h`、`openssl/opensslconf_android-x86_64.h`|—|
|3189|[`mars/openssl/include/openssl/opensslconf-apple.h`](../../../mars/openssl/include/openssl/opensslconf-apple.h)|头文件：opensslconf-apple|`TargetConditionals.h`、`openssl/opensslconf_ios_arm64.h`、`openssl/opensslconf_ios_sim_x86_64.h`、`openssl/opensslconf_macos_arm64.h`、`openssl/opensslconf_macos_x86_64.h`、`openssl/opensslconf_watchos_arm64_32.h`、`openssl/opensslconf_watchos_armv7k.h`、`openssl/opensslconf_watchos_sim_i386.h`|—|
|3190|[`mars/openssl/include/openssl/opensslconf-windows.h`](../../../mars/openssl/include/openssl/opensslconf-windows.h)|头文件：opensslconf-windows|`openssl/opensslconf_windows-x86.h`、`openssl/opensslconf_windows-x86_64.h`|—|
|3191|[`mars/openssl/include/openssl/opensslconf.h`](../../../mars/openssl/include/openssl/opensslconf.h)|头文件：opensslconf|`openssl/opensslconf-android.h`、`openssl/opensslconf-apple.h`、`openssl/opensslconf-harmony.h`、`openssl/opensslconf-windows.h`|—|
|3192|[`mars/openssl/include/openssl/opensslconf_android-arm.h`](../../../mars/openssl/include/openssl/opensslconf_android-arm.h)|头文件：opensslconf_android-arm|`openssl/opensslv.h`|—|
|3193|[`mars/openssl/include/openssl/opensslconf_android-arm64.h`](../../../mars/openssl/include/openssl/opensslconf_android-arm64.h)|头文件：opensslconf_android-arm64|`openssl/opensslv.h`|—|
|3194|[`mars/openssl/include/openssl/opensslconf_android-x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_android-x86_64.h)|头文件：opensslconf_android-x86_64|`openssl/opensslv.h`|—|
|3195|[`mars/openssl/include/openssl/opensslconf_android64-x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_android64-x86_64.h)|头文件：opensslconf_android64-x86_64|`openssl/opensslv.h`|—|
|3196|[`mars/openssl/include/openssl/opensslconf_catalyst_arm64.h`](../../../mars/openssl/include/openssl/opensslconf_catalyst_arm64.h)|头文件：opensslconf_catalyst_arm64|`openssl/opensslv.h`|—|
|3197|[`mars/openssl/include/openssl/opensslconf_catalyst_x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_catalyst_x86_64.h)|头文件：opensslconf_catalyst_x86_64|`openssl/opensslv.h`|—|
|3198|[`mars/openssl/include/openssl/opensslconf_ios_arm64.h`](../../../mars/openssl/include/openssl/opensslconf_ios_arm64.h)|头文件：opensslconf_ios_arm64|`openssl/opensslv.h`|—|
|3199|[`mars/openssl/include/openssl/opensslconf_ios_sim_x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_ios_sim_x86_64.h)|头文件：opensslconf_ios_sim_x86_64|`openssl/opensslv.h`|—|
|3200|[`mars/openssl/include/openssl/opensslconf_linux_x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_linux_x86_64.h)|头文件：opensslconf_linux_x86_64|`openssl/opensslv.h`|—|
|3201|[`mars/openssl/include/openssl/opensslconf_macos_arm64.h`](../../../mars/openssl/include/openssl/opensslconf_macos_arm64.h)|头文件：opensslconf_macos_arm64|`openssl/opensslv.h`|—|
|3202|[`mars/openssl/include/openssl/opensslconf_macos_x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_macos_x86_64.h)|头文件：opensslconf_macos_x86_64|`openssl/opensslv.h`|—|
|3203|[`mars/openssl/include/openssl/opensslconf_watchos_arm64_32.h`](../../../mars/openssl/include/openssl/opensslconf_watchos_arm64_32.h)|头文件：opensslconf_watchos_arm64_32|`openssl/opensslv.h`|—|
|3204|[`mars/openssl/include/openssl/opensslconf_watchos_armv7k.h`](../../../mars/openssl/include/openssl/opensslconf_watchos_armv7k.h)|头文件：opensslconf_watchos_armv7k|`openssl/opensslv.h`|—|
|3205|[`mars/openssl/include/openssl/opensslconf_watchos_sim_i386.h`](../../../mars/openssl/include/openssl/opensslconf_watchos_sim_i386.h)|头文件：opensslconf_watchos_sim_i386|`openssl/opensslv.h`|—|
|3206|[`mars/openssl/include/openssl/opensslconf_watchos_sim_x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_watchos_sim_x86_64.h)|头文件：opensslconf_watchos_sim_x86_64|`openssl/opensslv.h`|—|
|3207|[`mars/openssl/include/openssl/opensslconf_windows-x86.h`](../../../mars/openssl/include/openssl/opensslconf_windows-x86.h)|头文件：opensslconf_windows-x86|`openssl/opensslv.h`|—|
|3208|[`mars/openssl/include/openssl/opensslconf_windows-x86_64.h`](../../../mars/openssl/include/openssl/opensslconf_windows-x86_64.h)|头文件：opensslconf_windows-x86_64|`openssl/opensslv.h`|—|
|3209|[`mars/openssl/include/openssl/opensslv.h`](../../../mars/openssl/include/openssl/opensslv.h)|头文件：opensslv|—|—|
|3210|[`mars/openssl/include/openssl/ossl_typ.h`](../../../mars/openssl/include/openssl/ossl_typ.h)|头文件：ossl_typ|`limits.h`、`openssl/e_os2.h`|—|
|3211|[`mars/openssl/include/openssl/pem.h`](../../../mars/openssl/include/openssl/pem.h)|头文件：pem|`openssl/bio.h`、`openssl/e_os2.h`、`openssl/evp.h`、`openssl/pemerr.h`、`openssl/safestack.h`、`openssl/symhacks.h`、`openssl/x509.h`|—|
|3212|[`mars/openssl/include/openssl/pem2.h`](../../../mars/openssl/include/openssl/pem2.h)|头文件：pem2|`openssl/pemerr.h`|—|
|3213|[`mars/openssl/include/openssl/pemerr.h`](../../../mars/openssl/include/openssl/pemerr.h)|头文件：pemerr|`openssl/symhacks.h`|—|
|3214|[`mars/openssl/include/openssl/pkcs12.h`](../../../mars/openssl/include/openssl/pkcs12.h)|头文件：pkcs12|`openssl/bio.h`、`openssl/pkcs12err.h`、`openssl/x509.h`|—|
|3215|[`mars/openssl/include/openssl/pkcs12err.h`](../../../mars/openssl/include/openssl/pkcs12err.h)|头文件：pkcs12err|`openssl/symhacks.h`|—|
|3216|[`mars/openssl/include/openssl/pkcs7.h`](../../../mars/openssl/include/openssl/pkcs7.h)|头文件：pkcs7_issuer_and_serial_st|`openssl/asn1.h`、`openssl/bio.h`、`openssl/e_os2.h`、`openssl/ossl_typ.h`、`openssl/pkcs7err.h`、`openssl/symhacks.h`|—|
|3217|[`mars/openssl/include/openssl/pkcs7err.h`](../../../mars/openssl/include/openssl/pkcs7err.h)|头文件：pkcs7err|`openssl/symhacks.h`|—|
|3218|[`mars/openssl/include/openssl/rand.h`](../../../mars/openssl/include/openssl/rand.h)|头文件：rand_meth_st|`openssl/e_os2.h`、`openssl/ossl_typ.h`、`openssl/randerr.h`、`stdlib.h`|`2849`|
|3219|[`mars/openssl/include/openssl/rand_drbg.h`](../../../mars/openssl/include/openssl/rand_drbg.h)|头文件：rand_drbg|`openssl/obj_mac.h`、`openssl/ossl_typ.h`、`time.h`|—|
|3220|[`mars/openssl/include/openssl/randerr.h`](../../../mars/openssl/include/openssl/randerr.h)|头文件：randerr|`openssl/symhacks.h`|—|
|3221|[`mars/openssl/include/openssl/rc2.h`](../../../mars/openssl/include/openssl/rc2.h)|头文件：rc2_key_st|`openssl/opensslconf.h`|—|
|3222|[`mars/openssl/include/openssl/rc4.h`](../../../mars/openssl/include/openssl/rc4.h)|头文件：rc4_key_st|`openssl/opensslconf.h`、`stddef.h`|—|
|3223|[`mars/openssl/include/openssl/rc5.h`](../../../mars/openssl/include/openssl/rc5.h)|头文件：rc5_key_st|`openssl/opensslconf.h`|—|
|3224|[`mars/openssl/include/openssl/ripemd.h`](../../../mars/openssl/include/openssl/ripemd.h)|头文件：RIPEMD160state_st|`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`|—|
|3225|[`mars/openssl/include/openssl/rsa.h`](../../../mars/openssl/include/openssl/rsa.h)|头文件：rsa_pss_params_st|`openssl/asn1.h`、`openssl/bio.h`、`openssl/bn.h`、`openssl/crypto.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/rsaerr.h`|—|
|3226|[`mars/openssl/include/openssl/rsaerr.h`](../../../mars/openssl/include/openssl/rsaerr.h)|头文件：rsaerr|`openssl/symhacks.h`|—|
|3227|[`mars/openssl/include/openssl/safestack.h`](../../../mars/openssl/include/openssl/safestack.h)|头文件：safestack|`openssl/e_os2.h`、`openssl/stack.h`|—|
|3228|[`mars/openssl/include/openssl/seed.h`](../../../mars/openssl/include/openssl/seed.h)|头文件：seed_key_st|`openssl/crypto.h`、`openssl/e_os2.h`、`openssl/opensslconf.h`、`sys/types.h`|—|
|3229|[`mars/openssl/include/openssl/sha.h`](../../../mars/openssl/include/openssl/sha.h)|头文件：SHAstate_st|`openssl/e_os2.h`、`stddef.h`|—|
|3230|[`mars/openssl/include/openssl/srp.h`](../../../mars/openssl/include/openssl/srp.h)|头文件：SRP_gN_cache_st|`openssl/bn.h`、`openssl/crypto.h`、`openssl/opensslconf.h`、`openssl/safestack.h`、`stdio.h`、`string.h`|—|
|3231|[`mars/openssl/include/openssl/srtp.h`](../../../mars/openssl/include/openssl/srtp.h)|头文件：srtp|`openssl/ssl.h`|—|
|3232|[`mars/openssl/include/openssl/ssl.h`](../../../mars/openssl/include/openssl/ssl.h)|头文件：srtp_protection_profile_st|`openssl/async.h`、`openssl/bio.h`、`openssl/buffer.h`、`openssl/comp.h`、`openssl/crypto.h`、`openssl/ct.h`、`openssl/dtls1.h`、`openssl/e_os2.h`、`openssl/hmac.h`、`openssl/lhash.h`、`openssl/opensslconf.h`、`openssl/pem.h`、`openssl/safestack.h`、`openssl/srtp.h`、`openssl/ssl2.h`、`openssl/ssl3.h`、`openssl/sslerr.h`、`openssl/symhacks.h`、`openssl/tls1.h`、`openssl/x509.h`|—|
|3233|[`mars/openssl/include/openssl/ssl2.h`](../../../mars/openssl/include/openssl/ssl2.h)|头文件：ssl2|—|—|
|3234|[`mars/openssl/include/openssl/ssl3.h`](../../../mars/openssl/include/openssl/ssl3.h)|头文件：ssl3|`openssl/buffer.h`、`openssl/comp.h`、`openssl/evp.h`、`openssl/ssl.h`|—|
|3235|[`mars/openssl/include/openssl/sslerr.h`](../../../mars/openssl/include/openssl/sslerr.h)|头文件：sslerr|`openssl/symhacks.h`|—|
|3236|[`mars/openssl/include/openssl/stack.h`](../../../mars/openssl/include/openssl/stack.h)|头文件：stack|—|—|
|3237|[`mars/openssl/include/openssl/store.h`](../../../mars/openssl/include/openssl/store.h)|头文件：store|`openssl/ossl_typ.h`、`openssl/pem.h`、`openssl/storeerr.h`、`stdarg.h`|—|
|3238|[`mars/openssl/include/openssl/storeerr.h`](../../../mars/openssl/include/openssl/storeerr.h)|头文件：storeerr|`openssl/symhacks.h`|—|
|3239|[`mars/openssl/include/openssl/symhacks.h`](../../../mars/openssl/include/openssl/symhacks.h)|头文件：symhacks|`openssl/e_os2.h`|—|
|3240|[`mars/openssl/include/openssl/tls1.h`](../../../mars/openssl/include/openssl/tls1.h)|头文件：tls_session_ticket_ext_st|`openssl/buffer.h`、`openssl/x509.h`|—|
|3241|[`mars/openssl/include/openssl/ts.h`](../../../mars/openssl/include/openssl/ts.h)|头文件：ts|`openssl/asn1.h`、`openssl/bio.h`、`openssl/buffer.h`、`openssl/dh.h`、`openssl/dsa.h`、`openssl/evp.h`、`openssl/opensslconf.h`、`openssl/rsa.h`、`openssl/safestack.h`、`openssl/symhacks.h`、`openssl/tserr.h`、`openssl/x509.h`、`openssl/x509v3.h`|—|
|3242|[`mars/openssl/include/openssl/tserr.h`](../../../mars/openssl/include/openssl/tserr.h)|头文件：tserr|`openssl/opensslconf.h`、`openssl/symhacks.h`|—|
|3243|[`mars/openssl/include/openssl/txt_db.h`](../../../mars/openssl/include/openssl/txt_db.h)|头文件：txt_db_st|`openssl/bio.h`、`openssl/lhash.h`、`openssl/opensslconf.h`、`openssl/safestack.h`|—|
|3244|[`mars/openssl/include/openssl/ui.h`](../../../mars/openssl/include/openssl/ui.h)|头文件：ui|`openssl/crypto.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/pem.h`、`openssl/safestack.h`、`openssl/uierr.h`|—|
|3245|[`mars/openssl/include/openssl/uierr.h`](../../../mars/openssl/include/openssl/uierr.h)|头文件：uierr|`openssl/symhacks.h`|—|
|3246|[`mars/openssl/include/openssl/whrlpool.h`](../../../mars/openssl/include/openssl/whrlpool.h)|头文件：WHIRLPOOL_CTX|`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`|—|
|3247|[`mars/openssl/include/openssl/x509.h`](../../../mars/openssl/include/openssl/x509.h)|头文件：X509_algor_st|`openssl/asn1.h`、`openssl/bio.h`、`openssl/buffer.h`、`openssl/dh.h`、`openssl/dsa.h`、`openssl/e_os2.h`、`openssl/ec.h`、`openssl/evp.h`、`openssl/ossl_typ.h`、`openssl/pkcs7.h`、`openssl/rsa.h`、`openssl/safestack.h`、`openssl/sha.h`、`openssl/symhacks.h`、`openssl/x509_vfy.h`、`openssl/x509err.h`|—|
|3248|[`mars/openssl/include/openssl/x509_vfy.h`](../../../mars/openssl/include/openssl/x509_vfy.h)|头文件：x509_vfy|`openssl/bio.h`、`openssl/crypto.h`、`openssl/lhash.h`、`openssl/opensslconf.h`、`openssl/symhacks.h`、`openssl/x509.h`|—|
|3249|[`mars/openssl/include/openssl/x509err.h`](../../../mars/openssl/include/openssl/x509err.h)|头文件：x509err|`openssl/symhacks.h`|—|
|3250|[`mars/openssl/include/openssl/x509v3.h`](../../../mars/openssl/include/openssl/x509v3.h)|头文件：v3_ext_method|`openssl/bio.h`、`openssl/conf.h`、`openssl/x509.h`、`openssl/x509v3err.h`|—|
|3251|[`mars/openssl/include/openssl/x509v3err.h`](../../../mars/openssl/include/openssl/x509v3err.h)|头文件：x509v3err|`openssl/symhacks.h`|—|

## mars/openssl/objc · 加密接口与平台预编译包 / Apple 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3252|[`mars/openssl/objc/Objc2C_Openssl_Logic.mm`](../../../mars/openssl/objc/Objc2C_Openssl_Logic.mm)|ObjC++ 实现：openssl_export_symbols_0|`iCoreCrypt.h`|—|

## mars/openssl/openssl_lib_android/arm64-v8a · 加密接口与平台预编译包 / openssl_lib_android / arm64-v8a

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3253|[`mars/openssl/openssl_lib_android/arm64-v8a/libcrypto.a`](../../../mars/openssl/openssl_lib_android/arm64-v8a/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3254|[`mars/openssl/openssl_lib_android/arm64-v8a/libssl.a`](../../../mars/openssl/openssl_lib_android/arm64-v8a/libssl.a)|预编译静态库：libssl|—|—|

## mars/openssl/openssl_lib_android/armeabi-v7a · 加密接口与平台预编译包 / openssl_lib_android / armeabi-v7a

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3255|[`mars/openssl/openssl_lib_android/armeabi-v7a/libcrypto.a`](../../../mars/openssl/openssl_lib_android/armeabi-v7a/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3256|[`mars/openssl/openssl_lib_android/armeabi-v7a/libssl.a`](../../../mars/openssl/openssl_lib_android/armeabi-v7a/libssl.a)|预编译静态库：libssl|—|—|

## mars/openssl/openssl_lib_android/x86 · 加密接口与平台预编译包 / openssl_lib_android / x86

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3257|[`mars/openssl/openssl_lib_android/x86/libcrypto.a`](../../../mars/openssl/openssl_lib_android/x86/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3258|[`mars/openssl/openssl_lib_android/x86/libssl.a`](../../../mars/openssl/openssl_lib_android/x86/libssl.a)|预编译静态库：libssl|—|—|

## mars/openssl/openssl_lib_android/x86_64 · 加密接口与平台预编译包 / openssl_lib_android / x86_64

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3259|[`mars/openssl/openssl_lib_android/x86_64/libcrypto.a`](../../../mars/openssl/openssl_lib_android/x86_64/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3260|[`mars/openssl/openssl_lib_android/x86_64/libssl.a`](../../../mars/openssl/openssl_lib_android/x86_64/libssl.a)|预编译静态库：libssl|—|—|

## mars/openssl/openssl_lib_iOS/OpenSSL.xcframework · 加密接口与平台预编译包 / openssl_lib_iOS / OpenSSL.xcframework

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3261|[`mars/openssl/openssl_lib_iOS/OpenSSL.xcframework/Info.plist`](../../../mars/openssl/openssl_lib_iOS/OpenSSL.xcframework/Info.plist)|平台配置：Info|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3262|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h)|头文件：CodedInputData|`Foundation/Foundation.h`、`MacTypes.h`、`vector`|—|
|3263|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h)|头文件：CodedOutputData|`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`|—|
|3264|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage+ObjC.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage%2BObjC.h)|头文件：GeneratedMessage+ObjC|`Foundation/Foundation.h`|`3265`、`3266`|
|3265|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h)|头文件：匿名@14|`3264`|—|
|3266|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h)|头文件：PBFieldInfo|`Foundation/Foundation.h`、`3264`、`3271`|`3270`|
|3267|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/LogLevelDef.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/LogLevelDef.h)|头文件：LogLevelDef|—|`3269`|
|3268|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/PBUtility.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/PBUtility.h)|头文件：convertFloat64ToInt64|`Foundation/Foundation.h`、`MacTypes.h`|`3270`、`3271`|
|3269|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h)|头文件：ProtobufLiteAdapterDelegate|`Foundation/Foundation.h`、`3267`|—|
|3270|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtocolBuffers.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtocolBuffers.h)|头文件：ProtocolBuffers|`3266`、`3268`|—|
|3271|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/WireFormat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/WireFormat.h)|头文件：PBWireFormatMakeTag|`3268`|`3266`|

## mars/openssl/openssl_lib_iOS/ProtobufLite.framework · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3272|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Info.plist`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Info.plist)|平台配置：Info|—|—|
|3273|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/ProtobufLite`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/ProtobufLite)|工程文件：ProtobufLite|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.framework/_CodeSignature · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / _CodeSignature

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3274|[`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/_CodeSignature/CodeResources`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/_CodeSignature/CodeResources)|工程文件：CodeResources|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3275|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/Info.plist`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/Info.plist)|平台配置：Info|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3276|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h)|头文件：KeyValueHolder|`Foundation/Foundation.h`、`MacTypes.h`、`vector`|—|
|3277|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h)|头文件：SmallBuffer|`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`|—|
|3278|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage+ObjC.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage%2BObjC.h)|头文件：GeneratedMessage+ObjC|`Foundation/Foundation.h`|`3279`、`3280`|
|3279|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h)|头文件：匿名@14|`3278`|—|
|3280|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h)|头文件：PBFieldInfo|`Foundation/Foundation.h`、`3278`、`3285`|`3284`|
|3281|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/LogLevelDef.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/LogLevelDef.h)|头文件：LogLevelDef|—|`3283`|
|3282|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/PBUtility.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/PBUtility.h)|头文件：convertFloat64ToInt64|`Foundation/Foundation.h`、`MacTypes.h`|`3284`、`3285`|
|3283|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h)|头文件：ProtobufLiteAdapterDelegate|`Foundation/Foundation.h`、`3281`|—|
|3284|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtocolBuffers.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtocolBuffers.h)|头文件：ProtocolBuffers|`3280`、`3282`|—|
|3285|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/WireFormat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/WireFormat.h)|头文件：PBWireFormatMakeTag|`3282`|`3280`|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3286|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Info.plist`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Info.plist)|平台配置：Info|—|—|
|3287|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/ProtobufLite`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/ProtobufLite)|工程文件：ProtobufLite|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3288|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Headers`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Headers)|框架符号链接|—|—|
|3289|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/ProtobufLite`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/ProtobufLite)|框架符号链接|—|—|
|3290|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Resources`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Resources)|框架符号链接|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3291|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h)|头文件：KeyValueHolder|`Foundation/Foundation.h`、`MacTypes.h`、`vector`|—|
|3292|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h)|头文件：SmallBuffer|`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`|—|
|3293|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage+ObjC.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage%2BObjC.h)|头文件：GeneratedMessage+ObjC|`Foundation/Foundation.h`|`3294`、`3295`|
|3294|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage%2BWeChat.h)|头文件：匿名@14|`3293`|—|
|3295|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h)|头文件：PBFieldInfo|`Foundation/Foundation.h`、`3293`、`3300`|`3299`|
|3296|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/LogLevelDef.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/LogLevelDef.h)|头文件：LogLevelDef|—|`3298`|
|3297|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/PBUtility.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/PBUtility.h)|头文件：convertFloat64ToInt64|`Foundation/Foundation.h`、`MacTypes.h`|`3299`、`3300`|
|3298|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtobufLiteAdapter.h)|头文件：ProtobufLiteAdapterDelegate|`Foundation/Foundation.h`、`3296`|—|
|3299|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtocolBuffers.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtocolBuffers.h)|头文件：ProtocolBuffers|`3295`、`3297`|—|
|3300|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/WireFormat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/WireFormat.h)|头文件：PBWireFormatMakeTag|`3297`|`3295`|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3301|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/ProtobufLite`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/ProtobufLite)|工程文件：ProtobufLite|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Resources · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Resources

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3302|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Resources/Info.plist`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Resources/Info.plist)|平台配置：Info|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3303|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/Current`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/Current)|框架符号链接|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3304|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h)|头文件：KeyValueHolder|`Foundation/Foundation.h`、`MacTypes.h`、`vector`|—|
|3305|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h)|头文件：SmallBuffer|`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`|—|
|3306|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage+ObjC.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage%2BObjC.h)|头文件：GeneratedMessage+ObjC|`Foundation/Foundation.h`|`3307`、`3308`|
|3307|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h)|头文件：匿名@14|`3306`|—|
|3308|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h)|头文件：PBFieldInfo|`Foundation/Foundation.h`、`3306`、`3313`|`3312`|
|3309|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/LogLevelDef.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/LogLevelDef.h)|头文件：LogLevelDef|—|`3311`|
|3310|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/PBUtility.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/PBUtility.h)|头文件：convertFloat64ToInt64|`Foundation/Foundation.h`、`MacTypes.h`|`3312`、`3313`|
|3311|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h)|头文件：ProtobufLiteAdapterDelegate|`Foundation/Foundation.h`、`3309`|—|
|3312|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtocolBuffers.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtocolBuffers.h)|头文件：ProtocolBuffers|`3308`、`3310`|—|
|3313|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/WireFormat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/WireFormat.h)|头文件：PBWireFormatMakeTag|`3310`|`3308`|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3314|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Info.plist`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Info.plist)|平台配置：Info|—|—|
|3315|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/ProtobufLite`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/ProtobufLite)|工程文件：ProtobufLite|—|—|

## mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/_CodeSignature · 加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / _CodeSignature

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3316|[`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/_CodeSignature/CodeResources`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/_CodeSignature/CodeResources)|工程文件：CodeResources|—|—|

## mars/openssl/openssl_lib_iOS · 加密接口与平台预编译包 / openssl_lib_iOS

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3317|[`mars/openssl/openssl_lib_iOS/VERSION`](../../../mars/openssl/openssl_lib_iOS/VERSION)|工程文件：VERSION|—|—|
|3318|[`mars/openssl/openssl_lib_iOS/libcrypto.a`](../../../mars/openssl/openssl_lib_iOS/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3319|[`mars/openssl/openssl_lib_iOS/libssl.a`](../../../mars/openssl/openssl_lib_iOS/libssl.a)|预编译静态库：libssl|—|—|
|3320|[`mars/openssl/openssl_lib_iOS/split.sh`](../../../mars/openssl/openssl_lib_iOS/split.sh)|Shell 脚本：split|—|—|

## mars/openssl/openssl_lib_linux_x64 · 加密接口与平台预编译包 / openssl_lib_linux_x64

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3321|[`mars/openssl/openssl_lib_linux_x64/libcrypto.a`](../../../mars/openssl/openssl_lib_linux_x64/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3322|[`mars/openssl/openssl_lib_linux_x64/libssl.a`](../../../mars/openssl/openssl_lib_linux_x64/libssl.a)|预编译静态库：libssl|—|—|

## mars/openssl/openssl_lib_osx · 加密接口与平台预编译包 / openssl_lib_osx

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3323|[`mars/openssl/openssl_lib_osx/libcrypto`](../../../mars/openssl/openssl_lib_osx/libcrypto)|工程文件：libcrypto|—|—|
|3324|[`mars/openssl/openssl_lib_osx/libcrypto.a`](../../../mars/openssl/openssl_lib_osx/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3325|[`mars/openssl/openssl_lib_osx/libssl`](../../../mars/openssl/openssl_lib_osx/libssl)|工程文件：libssl|—|—|
|3326|[`mars/openssl/openssl_lib_osx/libssl.a`](../../../mars/openssl/openssl_lib_osx/libssl.a)|预编译静态库：libssl|—|—|

## mars/openssl/openssl_lib_watchOS · 加密接口与平台预编译包 / openssl_lib_watchOS

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3327|[`mars/openssl/openssl_lib_watchOS/libcrypto.a`](../../../mars/openssl/openssl_lib_watchOS/libcrypto.a)|预编译静态库：libcrypto|—|—|
|3328|[`mars/openssl/openssl_lib_watchOS/libssl.a`](../../../mars/openssl/openssl_lib_watchOS/libssl.a)|预编译静态库：libssl|—|—|

## mars/openssl/openssl_lib_windows · 加密接口与平台预编译包 / openssl_lib_windows

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3329|[`mars/openssl/openssl_lib_windows/VERSION`](../../../mars/openssl/openssl_lib_windows/VERSION)|工程文件：VERSION|—|—|

## mars/openssl/openssl_lib_windows/x64 · 加密接口与平台预编译包 / openssl_lib_windows / x64

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3330|[`mars/openssl/openssl_lib_windows/x64/libcrypto.lib`](../../../mars/openssl/openssl_lib_windows/x64/libcrypto.lib)|工程文件：libcrypto|—|—|
|3331|[`mars/openssl/openssl_lib_windows/x64/libssl.lib`](../../../mars/openssl/openssl_lib_windows/x64/libssl.lib)|工程文件：libssl|—|—|
|3332|[`mars/openssl/openssl_lib_windows/x64/ossl_static.pdb`](../../../mars/openssl/openssl_lib_windows/x64/ossl_static.pdb)|工程文件：ossl_static|—|—|

## mars/openssl/openssl_lib_windows/x86 · 加密接口与平台预编译包 / openssl_lib_windows / x86

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3333|[`mars/openssl/openssl_lib_windows/x86/libcrypto.lib`](../../../mars/openssl/openssl_lib_windows/x86/libcrypto.lib)|工程文件：libcrypto|—|—|
|3334|[`mars/openssl/openssl_lib_windows/x86/libssl.lib`](../../../mars/openssl/openssl_lib_windows/x86/libssl.lib)|工程文件：libssl|—|—|
|3335|[`mars/openssl/openssl_lib_windows/x86/ossl_static.pdb`](../../../mars/openssl/openssl_lib_windows/x86/ossl_static.pdb)|工程文件：ossl_static|—|—|

## mars/rapidjson · JSON 编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3336|[`mars/rapidjson/allocators.h`](../../../mars/rapidjson/allocators.h)|头文件：MemoryPoolAllocator|`3365`|`3352`、`3353`、`3366`|
|3337|[`mars/rapidjson/document.h`](../../../mars/rapidjson/document.h)|头文件：GenericMember|`iterator`、`limits`、`3338`、`3350`、`3354`、`3359`、`3366`、`new`、`utility`|`3363`、`3367`|
|3338|[`mars/rapidjson/encodedstream.h`](../../../mars/rapidjson/encodedstream.h)|头文件：EncodedInputStream<UTF8<>, MemoryStream>|`3359`、`3368`|`3337`、`3366`|
|3339|[`mars/rapidjson/encodings.h`](../../../mars/rapidjson/encodings.h)|头文件：UTF16|`3365`|`3368`|

## mars/rapidjson/error · JSON 编解码 / error

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3340|[`mars/rapidjson/error/en.h`](../../../mars/rapidjson/error/en.h)|头文件：en|`3341`|—|
|3341|[`mars/rapidjson/error/error.h`](../../../mars/rapidjson/error/error.h)|头文件：ParseResult|`3365`|`3340`、`3366`|

## mars/rapidjson · JSON 编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3342|[`mars/rapidjson/filereadstream.h`](../../../mars/rapidjson/filereadstream.h)|头文件：FileReadStream|`cstdio`、`3368`|—|
|3343|[`mars/rapidjson/filewritestream.h`](../../../mars/rapidjson/filewritestream.h)|头文件：FileWriteStream|`cstdio`、`3368`|—|
|3344|[`mars/rapidjson/fwd.h`](../../../mars/rapidjson/fwd.h)|头文件：fwd|`3365`|—|

## mars/rapidjson/internal · JSON 编解码 / internal

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3345|[`mars/rapidjson/internal/biginteger.h`](../../../mars/rapidjson/internal/biginteger.h)|头文件：biginteger|`intrin.h`、`3365`|`3355`|
|3346|[`mars/rapidjson/internal/diyfp.h`](../../../mars/rapidjson/internal/diyfp.h)|头文件：diyfp|`intrin.h`、`3365`|`3347`、`3355`|
|3347|[`mars/rapidjson/internal/dtoa.h`](../../../mars/rapidjson/internal/dtoa.h)|头文件：dtoa|`3346`、`3348`、`3349`|`3370`|
|3348|[`mars/rapidjson/internal/ieee754.h`](../../../mars/rapidjson/internal/ieee754.h)|头文件：ieee754|`3365`|`3347`、`3355`|
|3349|[`mars/rapidjson/internal/itoa.h`](../../../mars/rapidjson/internal/itoa.h)|头文件：itoa|`3365`|`3347`、`3363`、`3370`|
|3350|[`mars/rapidjson/internal/meta.h`](../../../mars/rapidjson/internal/meta.h)|头文件：meta|`3365`、`type_traits`|`3337`、`3366`|
|3351|[`mars/rapidjson/internal/pow10.h`](../../../mars/rapidjson/internal/pow10.h)|头文件：pow10|`3365`|`3355`|
|3352|[`mars/rapidjson/internal/regex.h`](../../../mars/rapidjson/internal/regex.h)|头文件：regex|`3336`、`3353`、`3368`|`3367`|
|3353|[`mars/rapidjson/internal/stack.h`](../../../mars/rapidjson/internal/stack.h)|头文件：stack|`3336`、`3356`|`3352`、`3358`、`3366`、`3369`、`3370`|
|3354|[`mars/rapidjson/internal/strfunc.h`](../../../mars/rapidjson/internal/strfunc.h)|头文件：strfunc|`3368`|`3337`、`3370`|
|3355|[`mars/rapidjson/internal/strtod.h`](../../../mars/rapidjson/internal/strtod.h)|头文件：strtod|`3345`、`3346`、`3348`、`3351`|`3366`|
|3356|[`mars/rapidjson/internal/swap.h`](../../../mars/rapidjson/internal/swap.h)|头文件：swap|`3365`|`3353`|

## mars/rapidjson · JSON 编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3357|[`mars/rapidjson/istreamwrapper.h`](../../../mars/rapidjson/istreamwrapper.h)|头文件：Tell|`iosfwd`、`3368`|—|
|3358|[`mars/rapidjson/memorybuffer.h`](../../../mars/rapidjson/memorybuffer.h)|头文件：Pop|`3353`、`3368`|—|
|3359|[`mars/rapidjson/memorystream.h`](../../../mars/rapidjson/memorystream.h)|头文件：memorystream|`3368`|`3337`、`3338`|

## mars/rapidjson/msinttypes · JSON 编解码 / msinttypes

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3360|[`mars/rapidjson/msinttypes/inttypes.h`](../../../mars/rapidjson/msinttypes/inttypes.h)|头文件：imaxdiv_t|`3361`|`3365`|
|3361|[`mars/rapidjson/msinttypes/stdint.h`](../../../mars/rapidjson/msinttypes/stdint.h)|头文件：stdint|`limits.h`、`wchar.h`|`3360`、`3365`|

## mars/rapidjson · JSON 编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3362|[`mars/rapidjson/ostreamwrapper.h`](../../../mars/rapidjson/ostreamwrapper.h)|头文件：ostreamwrapper|`iosfwd`、`3368`|—|
|3363|[`mars/rapidjson/pointer.h`](../../../mars/rapidjson/pointer.h)|头文件：GenericPointer|`3337`、`3349`|`3367`|
|3364|[`mars/rapidjson/prettywriter.h`](../../../mars/rapidjson/prettywriter.h)|头文件：PrettyWriter|`3370`|—|
|3365|[`mars/rapidjson/rapidjson.h`](../../../mars/rapidjson/rapidjson.h)|头文件：StaticAssertTest|`cassert`、`cstdlib`、`cstring`、`endian.h`、`inttypes.h`、`3360`、`3361`、`rapidjson/...`、`stdint.h`、`string`|`3336`、`3339`、`3341`、`3344`、`3345`、`3346`、`3348`、`3349`、`3350`、`3351`、`3356`、`3368`|
|3366|[`mars/rapidjson/reader.h`](../../../mars/rapidjson/reader.h)|头文件：BaseReaderHandler|`emmintrin.h`、`intrin.h`、`limits`、`3336`、`3338`、`3341`、`3350`、`3353`、`3355`、`3368`、`nmmintrin.h`、`stdexcept`|`3337`|
|3367|[`mars/rapidjson/schema.h`](../../../mars/rapidjson/schema.h)|头文件：ISchemaValidator|`cmath`、`3337`、`3352`、`3363`、`3369`、`regex`|—|
|3368|[`mars/rapidjson/stream.h`](../../../mars/rapidjson/stream.h)|头文件：GenericStringStream|`3339`、`3365`|`3338`、`3342`、`3343`、`3352`、`3354`、`3357`、`3358`、`3359`、`3362`、`3366`、`3369`、`3370`|
|3369|[`mars/rapidjson/stringbuffer.h`](../../../mars/rapidjson/stringbuffer.h)|头文件：PutUnsafe|`3353`、`3368`、`utility`|`3367`、`3370`|
|3370|[`mars/rapidjson/writer.h`](../../../mars/rapidjson/writer.h)|头文件：Writer|`emmintrin.h`、`intrin.h`、`3347`、`3349`、`3353`、`3354`、`3368`、`3369`、`new`、`nmmintrin.h`|`3364`|

## mars/zstd · Zstandard 压缩工具链

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3580|[`mars/zstd/.buckconfig`](../../../mars/zstd/.buckconfig)|工程文件：.buckconfig|—|—|
|3581|[`mars/zstd/.buckversion`](../../../mars/zstd/.buckversion)|工程文件：.buckversion|—|—|

## mars/zstd/.circleci · Zstandard 压缩工具链 / .circleci

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3582|[`mars/zstd/.circleci/config.yml`](../../../mars/zstd/.circleci/config.yml)|工程文件：config|—|—|

## mars/zstd/.circleci/images/primary · Zstandard 压缩工具链 / .circleci / images / primary

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3583|[`mars/zstd/.circleci/images/primary/Dockerfile`](../../../mars/zstd/.circleci/images/primary/Dockerfile)|工程文件：Dockerfile|—|—|

## mars/zstd · Zstandard 压缩工具链

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3584|[`mars/zstd/.cirrus.yml`](../../../mars/zstd/.cirrus.yml)|工程文件：.cirrus|—|—|
|3585|[`mars/zstd/.travis.yml`](../../../mars/zstd/.travis.yml)|工程文件：.travis|—|`3591`|
|3586|[`mars/zstd/CHANGELOG`](../../../mars/zstd/CHANGELOG)|工程文件：CHANGELOG|—|—|
|3587|[`mars/zstd/CODE_OF_CONDUCT.md`](../../../mars/zstd/CODE_OF_CONDUCT.md)|说明文档：Code of Conduct|—|—|
|3588|[`mars/zstd/CONTRIBUTING.md`](../../../mars/zstd/CONTRIBUTING.md)|说明文档：Contributing to Zstandard|`3589`、`3590`|`3591`|
|3589|[`mars/zstd/COPYING`](../../../mars/zstd/COPYING)|工程文件：COPYING|—|`3588`、`3591`|
|3590|[`mars/zstd/LICENSE`](../../../mars/zstd/LICENSE)|工程文件：许可条款|—|`3588`、`3591`|
|3591|[`mars/zstd/README.md`](../../../mars/zstd/README.md)|说明文档：README|`3585`、`3588`、`3589`、`3590`、`3804`|—|
|3592|[`mars/zstd/TESTING.md`](../../../mars/zstd/TESTING.md)|说明文档：TESTING|—|—|
|3593|[`mars/zstd/appveyor.yml`](../../../mars/zstd/appveyor.yml)|工程文件：appveyor|—|—|

## mars/zstd/build · Zstandard 压缩工具链 / 构建适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3594|[`mars/zstd/build/.gitignore`](../../../mars/zstd/build/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3595|[`mars/zstd/build/LICENSE`](../../../mars/zstd/build/LICENSE)|工程文件：许可条款|—|—|
|3596|[`mars/zstd/build/README.md`](../../../mars/zstd/build/README.md)|说明文档：README|—|—|

## mars/zstd/build/VS2008/fullbench · Zstandard 压缩工具链 / 构建适配 / VS2008 / fullbench

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3597|[`mars/zstd/build/VS2008/fullbench/fullbench.vcproj`](../../../mars/zstd/build/VS2008/fullbench/fullbench.vcproj)|工程文件：fullbench|—|—|

## mars/zstd/build/VS2008/fuzzer · Zstandard 压缩工具链 / 构建适配 / VS2008 / fuzzer

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3598|[`mars/zstd/build/VS2008/fuzzer/fuzzer.vcproj`](../../../mars/zstd/build/VS2008/fuzzer/fuzzer.vcproj)|工程文件：fuzzer|—|—|

## mars/zstd/build/VS2008 · Zstandard 压缩工具链 / 构建适配 / VS2008

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3599|[`mars/zstd/build/VS2008/zstd.sln`](../../../mars/zstd/build/VS2008/zstd.sln)|工程文件：zstd|—|—|

## mars/zstd/build/VS2008/zstd · Zstandard 压缩工具链 / 构建适配 / VS2008

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3600|[`mars/zstd/build/VS2008/zstd/zstd.vcproj`](../../../mars/zstd/build/VS2008/zstd/zstd.vcproj)|工程文件：zstd|—|—|

## mars/zstd/build/VS2008/zstdlib · Zstandard 压缩工具链 / 构建适配 / VS2008 / zstdlib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3601|[`mars/zstd/build/VS2008/zstdlib/zstdlib.vcproj`](../../../mars/zstd/build/VS2008/zstdlib/zstdlib.vcproj)|工程文件：zstdlib|—|—|

## mars/zstd/build/VS2010 · Zstandard 压缩工具链 / 构建适配 / VS2010

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3602|[`mars/zstd/build/VS2010/CompileAsCpp.props`](../../../mars/zstd/build/VS2010/CompileAsCpp.props)|工程文件：CompileAsCpp|—|—|

## mars/zstd/build/VS2010/datagen · Zstandard 压缩工具链 / 构建适配 / VS2010 / datagen

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3603|[`mars/zstd/build/VS2010/datagen/datagen.vcxproj`](../../../mars/zstd/build/VS2010/datagen/datagen.vcxproj)|VS 工程：datagen|—|—|

## mars/zstd/build/VS2010/fullbench-dll · Zstandard 压缩工具链 / 构建适配 / VS2010 / fullbench-dll

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3604|[`mars/zstd/build/VS2010/fullbench-dll/fullbench-dll.vcxproj`](../../../mars/zstd/build/VS2010/fullbench-dll/fullbench-dll.vcxproj)|VS 工程：fullbench-dll|—|—|

## mars/zstd/build/VS2010/fullbench · Zstandard 压缩工具链 / 构建适配 / VS2010 / fullbench

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3605|[`mars/zstd/build/VS2010/fullbench/fullbench.vcxproj`](../../../mars/zstd/build/VS2010/fullbench/fullbench.vcxproj)|VS 工程：fullbench|—|—|

## mars/zstd/build/VS2010/fuzzer · Zstandard 压缩工具链 / 构建适配 / VS2010 / fuzzer

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3606|[`mars/zstd/build/VS2010/fuzzer/fuzzer.vcxproj`](../../../mars/zstd/build/VS2010/fuzzer/fuzzer.vcxproj)|VS 工程：fuzzer|—|—|

## mars/zstd/build/VS2010/libzstd-dll · Zstandard 压缩工具链 / 构建适配 / VS2010 / libzstd-dll

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3607|[`mars/zstd/build/VS2010/libzstd-dll/libzstd-dll.rc`](../../../mars/zstd/build/VS2010/libzstd-dll/libzstd-dll.rc)|工程文件：libzstd-dll|—|—|
|3608|[`mars/zstd/build/VS2010/libzstd-dll/libzstd-dll.vcxproj`](../../../mars/zstd/build/VS2010/libzstd-dll/libzstd-dll.vcxproj)|VS 工程：libzstd-dll|—|—|

## mars/zstd/build/VS2010/libzstd · Zstandard 压缩工具链 / 构建适配 / VS2010 / libzstd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3609|[`mars/zstd/build/VS2010/libzstd/libzstd.vcxproj`](../../../mars/zstd/build/VS2010/libzstd/libzstd.vcxproj)|VS 工程：libzstd|—|—|

## mars/zstd/build/VS2010 · Zstandard 压缩工具链 / 构建适配 / VS2010

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3610|[`mars/zstd/build/VS2010/zstd.sln`](../../../mars/zstd/build/VS2010/zstd.sln)|工程文件：zstd|—|—|

## mars/zstd/build/VS2010/zstd · Zstandard 压缩工具链 / 构建适配 / VS2010

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3611|[`mars/zstd/build/VS2010/zstd/zstd.rc`](../../../mars/zstd/build/VS2010/zstd/zstd.rc)|工程文件：zstd|—|—|
|3612|[`mars/zstd/build/VS2010/zstd/zstd.vcxproj`](../../../mars/zstd/build/VS2010/zstd/zstd.vcxproj)|VS 工程：zstd|—|—|

## mars/zstd/build/VS_scripts · Zstandard 压缩工具链 / 构建适配 / VS_scripts

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3613|[`mars/zstd/build/VS_scripts/README.md`](../../../mars/zstd/build/VS_scripts/README.md)|说明文档：README|—|—|
|3614|[`mars/zstd/build/VS_scripts/build.VS2010.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2010.cmd)|工程文件：build.VS2010|—|—|
|3615|[`mars/zstd/build/VS_scripts/build.VS2012.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2012.cmd)|工程文件：build.VS2012|—|—|
|3616|[`mars/zstd/build/VS_scripts/build.VS2013.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2013.cmd)|工程文件：build.VS2013|—|—|
|3617|[`mars/zstd/build/VS_scripts/build.VS2015.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2015.cmd)|工程文件：build.VS2015|—|—|
|3618|[`mars/zstd/build/VS_scripts/build.VS2017.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2017.cmd)|工程文件：build.VS2017|—|—|
|3619|[`mars/zstd/build/VS_scripts/build.VS2017Community.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2017Community.cmd)|工程文件：build.VS2017Community|—|—|
|3620|[`mars/zstd/build/VS_scripts/build.VS2017Enterprise.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2017Enterprise.cmd)|工程文件：build.VS2017Enterprise|—|—|
|3621|[`mars/zstd/build/VS_scripts/build.VS2017Professional.cmd`](../../../mars/zstd/build/VS_scripts/build.VS2017Professional.cmd)|工程文件：build.VS2017Professional|—|—|
|3622|[`mars/zstd/build/VS_scripts/build.generic.cmd`](../../../mars/zstd/build/VS_scripts/build.generic.cmd)|工程文件：build.generic|—|—|

## mars/zstd/build/cmake · Zstandard 压缩工具链 / 构建适配 / cmake

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3623|[`mars/zstd/build/cmake/.gitignore`](../../../mars/zstd/build/cmake/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3624|[`mars/zstd/build/cmake/CMakeLists.txt`](../../../mars/zstd/build/cmake/CMakeLists.txt)|CMake 目标与源文件装配|`3629`、`3633`、`3637`、`3639`|—|

## mars/zstd/build/cmake/CMakeModules · Zstandard 压缩工具链 / 构建适配 / cmake / CMakeModules

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3625|[`mars/zstd/build/cmake/CMakeModules/AddZstdCompilationFlags.cmake`](../../../mars/zstd/build/cmake/CMakeModules/AddZstdCompilationFlags.cmake)|构建规则：AddZstdCompilationFlags|—|—|
|3626|[`mars/zstd/build/cmake/CMakeModules/FindLibLZ4.cmake`](../../../mars/zstd/build/cmake/CMakeModules/FindLibLZ4.cmake)|构建规则：FindLibLZ4|—|—|
|3627|[`mars/zstd/build/cmake/CMakeModules/GetZstdLibraryVersion.cmake`](../../../mars/zstd/build/cmake/CMakeModules/GetZstdLibraryVersion.cmake)|构建规则：GetZstdLibraryVersion|—|—|

## mars/zstd/build/cmake · Zstandard 压缩工具链 / 构建适配 / cmake

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3628|[`mars/zstd/build/cmake/README.md`](../../../mars/zstd/build/cmake/README.md)|说明文档：Cmake contributions|—|—|

## mars/zstd/build/cmake/contrib · Zstandard 压缩工具链 / 构建适配 / cmake / contrib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3629|[`mars/zstd/build/cmake/contrib/CMakeLists.txt`](../../../mars/zstd/build/cmake/contrib/CMakeLists.txt)|CMake 目标与源文件装配|`3630`、`3631`|`3624`|

## mars/zstd/build/cmake/contrib/gen_html · Zstandard 压缩工具链 / 构建适配 / cmake / contrib / gen_html

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3630|[`mars/zstd/build/cmake/contrib/gen_html/CMakeLists.txt`](../../../mars/zstd/build/cmake/contrib/gen_html/CMakeLists.txt)|CMake 目标与源文件装配|—|`3629`|

## mars/zstd/build/cmake/contrib/pzstd · Zstandard 压缩工具链 / 构建适配 / cmake / contrib / pzstd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3631|[`mars/zstd/build/cmake/contrib/pzstd/CMakeLists.txt`](../../../mars/zstd/build/cmake/contrib/pzstd/CMakeLists.txt)|CMake 目标与源文件装配|—|`3629`|

## mars/zstd/build/cmake/lib · Zstandard 压缩工具链 / 构建适配 / cmake / lib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3632|[`mars/zstd/build/cmake/lib/.gitignore`](../../../mars/zstd/build/cmake/lib/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3633|[`mars/zstd/build/cmake/lib/CMakeLists.txt`](../../../mars/zstd/build/cmake/lib/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`3624`|
|3634|[`mars/zstd/build/cmake/lib/cmake_uninstall.cmake.in`](../../../mars/zstd/build/cmake/lib/cmake_uninstall.cmake.in)|工程文件：cmake_uninstall.cmake|—|—|
|3635|[`mars/zstd/build/cmake/lib/pkgconfig.cmake`](../../../mars/zstd/build/cmake/lib/pkgconfig.cmake)|构建规则：pkgconfig|—|—|

## mars/zstd/build/cmake/programs · Zstandard 压缩工具链 / 构建适配 / cmake / 命令行工具

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3636|[`mars/zstd/build/cmake/programs/.gitignore`](../../../mars/zstd/build/cmake/programs/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3637|[`mars/zstd/build/cmake/programs/CMakeLists.txt`](../../../mars/zstd/build/cmake/programs/CMakeLists.txt)|CMake 目标与源文件装配|—|`3624`|

## mars/zstd/build/cmake/tests · Zstandard 压缩工具链 / 构建适配 / cmake / 测试用例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3638|[`mars/zstd/build/cmake/tests/.gitignore`](../../../mars/zstd/build/cmake/tests/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3639|[`mars/zstd/build/cmake/tests/CMakeLists.txt`](../../../mars/zstd/build/cmake/tests/CMakeLists.txt)|CMake 目标与源文件装配|—|`3624`|

## mars/zstd/build/meson · Zstandard 压缩工具链 / 构建适配 / meson

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3640|[`mars/zstd/build/meson/GetZstdLibraryVersion.py`](../../../mars/zstd/build/meson/GetZstdLibraryVersion.py)|Python 脚本：find_version_tuple|`argparse`、`re`|—|
|3641|[`mars/zstd/build/meson/InstallSymlink.py`](../../../mars/zstd/build/meson/InstallSymlink.py)|Python 脚本：install_symlink|`argparse`、`os`、`pathlib`|—|
|3642|[`mars/zstd/build/meson/README.md`](../../../mars/zstd/build/meson/README.md)|说明文档：README|—|—|

## mars/zstd/build/meson/contrib/gen_html · Zstandard 压缩工具链 / 构建适配 / meson / contrib / gen_html

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3643|[`mars/zstd/build/meson/contrib/gen_html/meson.build`](../../../mars/zstd/build/meson/contrib/gen_html/meson.build)|工程文件：meson|—|—|

## mars/zstd/build/meson/contrib · Zstandard 压缩工具链 / 构建适配 / meson / contrib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3644|[`mars/zstd/build/meson/contrib/meson.build`](../../../mars/zstd/build/meson/contrib/meson.build)|工程文件：meson|—|—|

## mars/zstd/build/meson/contrib/pzstd · Zstandard 压缩工具链 / 构建适配 / meson / contrib / pzstd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3645|[`mars/zstd/build/meson/contrib/pzstd/meson.build`](../../../mars/zstd/build/meson/contrib/pzstd/meson.build)|工程文件：meson|—|—|

## mars/zstd/build/meson/lib · Zstandard 压缩工具链 / 构建适配 / meson / lib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3646|[`mars/zstd/build/meson/lib/meson.build`](../../../mars/zstd/build/meson/lib/meson.build)|工程文件：meson|—|—|

## mars/zstd/build/meson · Zstandard 压缩工具链 / 构建适配 / meson

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3647|[`mars/zstd/build/meson/meson.build`](../../../mars/zstd/build/meson/meson.build)|工程文件：meson|—|—|
|3648|[`mars/zstd/build/meson/meson_options.txt`](../../../mars/zstd/build/meson/meson_options.txt)|文本说明：meson_options|—|—|

## mars/zstd/build/meson/programs · Zstandard 压缩工具链 / 构建适配 / meson / 命令行工具

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3649|[`mars/zstd/build/meson/programs/meson.build`](../../../mars/zstd/build/meson/programs/meson.build)|工程文件：meson|—|—|

## mars/zstd/build/meson/tests · Zstandard 压缩工具链 / 构建适配 / meson / 测试用例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3650|[`mars/zstd/build/meson/tests/meson.build`](../../../mars/zstd/build/meson/tests/meson.build)|工程文件：meson|—|—|
|3651|[`mars/zstd/build/meson/tests/valgrindTest.py`](../../../mars/zstd/build/meson/tests/valgrindTest.py)|Python 脚本：valgrindTest|`argparse`、`os`、`subprocess`、`tempfile`|—|

## mars/zstd/contrib/VS2005 · Zstandard 压缩工具链 / contrib / VS2005

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3652|[`mars/zstd/contrib/VS2005/README.md`](../../../mars/zstd/contrib/VS2005/README.md)|说明文档：README|—|—|

## mars/zstd/contrib/VS2005/fullbench · Zstandard 压缩工具链 / contrib / VS2005 / fullbench

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3653|[`mars/zstd/contrib/VS2005/fullbench/fullbench.vcproj`](../../../mars/zstd/contrib/VS2005/fullbench/fullbench.vcproj)|工程文件：fullbench|—|—|

## mars/zstd/contrib/VS2005/fuzzer · Zstandard 压缩工具链 / contrib / VS2005 / fuzzer

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3654|[`mars/zstd/contrib/VS2005/fuzzer/fuzzer.vcproj`](../../../mars/zstd/contrib/VS2005/fuzzer/fuzzer.vcproj)|工程文件：fuzzer|—|—|

## mars/zstd/contrib/VS2005 · Zstandard 压缩工具链 / contrib / VS2005

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3655|[`mars/zstd/contrib/VS2005/zstd.sln`](../../../mars/zstd/contrib/VS2005/zstd.sln)|工程文件：zstd|—|—|

## mars/zstd/contrib/VS2005/zstd · Zstandard 压缩工具链 / contrib / VS2005

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3656|[`mars/zstd/contrib/VS2005/zstd/zstd.vcproj`](../../../mars/zstd/contrib/VS2005/zstd/zstd.vcproj)|工程文件：zstd|—|—|

## mars/zstd/contrib/VS2005/zstdlib · Zstandard 压缩工具链 / contrib / VS2005 / zstdlib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3657|[`mars/zstd/contrib/VS2005/zstdlib/zstdlib.vcproj`](../../../mars/zstd/contrib/VS2005/zstdlib/zstdlib.vcproj)|工程文件：zstdlib|—|—|

## mars/zstd/contrib · Zstandard 压缩工具链 / contrib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3658|[`mars/zstd/contrib/cleanTabs`](../../../mars/zstd/contrib/cleanTabs)|工程文件：cleanTabs|—|—|

## mars/zstd/contrib/docker · Zstandard 压缩工具链 / contrib / docker

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3659|[`mars/zstd/contrib/docker/Dockerfile`](../../../mars/zstd/contrib/docker/Dockerfile)|工程文件：Dockerfile|—|—|
|3660|[`mars/zstd/contrib/docker/README.md`](../../../mars/zstd/contrib/docker/README.md)|说明文档：README|—|—|

## mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder · Zstandard 压缩工具链 / contrib / experimental_dict_builders / benchmarkDictBuilder

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3661|[`mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/README.md`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/README.md)|说明文档：README|—|—|
|3662|[`mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/benchmark.c`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/benchmark.c)|C 实现：dictInfo|`ctype.h`、`errno.h`、`io.h`、`3663`、`random.h`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`util.h`、`zdict.h`、`zstd_internal.h`|—|
|3663|[`mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/dictBuilder.h`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/dictBuilder.h)|头文件：dictBuilder|—|`3662`|
|3664|[`mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/test.sh`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/test.sh)|Shell 脚本：test|—|—|

## mars/zstd/contrib/experimental_dict_builders/fastCover · Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3665|[`mars/zstd/contrib/experimental_dict_builders/fastCover/README.md`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/README.md)|说明文档：README|—|—|
|3666|[`mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c)|C 实现：FASTCOVER_ctx_t|`3667`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zdict.h`、`zstd_internal.h`|—|
|3667|[`mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h)|头文件：ZDICT_fastCover_params_t|`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zdict.h`、`zstd_internal.h`|`3666`、`3668`|
|3668|[`mars/zstd/contrib/experimental_dict_builders/fastCover/main.c`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/main.c)|C 实现：FASTCOVER_trainFromFiles|`ctype.h`、`errno.h`、`io.h`、`3667`、`stdio.h`、`stdlib.h`、`string.h`、`util.h`、`zdict.h`|—|
|3669|[`mars/zstd/contrib/experimental_dict_builders/fastCover/test.sh`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/test.sh)|Shell 脚本：test|—|—|

## mars/zstd/contrib/experimental_dict_builders/randomDictBuilder · Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3670|[`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/README.md`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/README.md)|说明文档：README|—|—|
|3671|[`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.c`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.c)|C 实现：readU32FromChar|`ctype.h`、`errno.h`、`fileio.h`、`3672`、`platform.h`、`stdio.h`、`stdlib.h`、`string.h`、`util.h`、`zdict.h`|—|
|3672|[`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h)|头文件：fileStats|`ctype.h`、`errno.h`、`fileio.h`、`platform.h`、`stdio.h`、`stdlib.h`、`string.h`、`util.h`、`zdict.h`、`zstd_internal.h`|`3671`、`3673`|
|3673|[`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/main.c`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/main.c)|C 实现：RANDOM_trainFromFiles|`ctype.h`、`errno.h`、`3672`、`3675`、`stdio.h`、`stdlib.h`、`string.h`、`util.h`、`zdict.h`|—|
|3674|[`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.c`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.c)|C 实现：RANDOM_segment_t|`3675`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`util.h`、`zdict.h`|—|
|3675|[`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.h`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.h)|头文件：ZDICT_random_params_t|`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`zdict.h`、`zstd_internal.h`|`3673`、`3674`|
|3676|[`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/test.sh`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/test.sh)|Shell 脚本：test|—|—|

## mars/zstd/contrib/gen_html · Zstandard 压缩工具链 / contrib / gen_html

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3677|[`mars/zstd/contrib/gen_html/.gitignore`](../../../mars/zstd/contrib/gen_html/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3678|[`mars/zstd/contrib/gen_html/README.md`](../../../mars/zstd/contrib/gen_html/README.md)|说明文档：README|—|—|
|3679|[`mars/zstd/contrib/gen_html/gen-zstd-manual.sh`](../../../mars/zstd/contrib/gen_html/gen-zstd-manual.sh)|Shell 脚本：gen-zstd-manual|—|—|
|3680|[`mars/zstd/contrib/gen_html/gen_html.cpp`](../../../mars/zstd/contrib/gen_html/gen_html.cpp)|C++ 实现：trim|`fstream`、`iostream`、`sstream`、`vector`|—|

## mars/zstd/contrib/largeNbDicts · Zstandard 压缩工具链 / contrib / largeNbDicts

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3681|[`mars/zstd/contrib/largeNbDicts/.gitignore`](../../../mars/zstd/contrib/largeNbDicts/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3682|[`mars/zstd/contrib/largeNbDicts/README.md`](../../../mars/zstd/contrib/largeNbDicts/README.md)|说明文档：README|—|—|
|3683|[`mars/zstd/contrib/largeNbDicts/largeNbDicts.c`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c)|C 实现：buffer_t|`assert.h`、`benchfn.h`、`limits.h`、`3907`、`stddef.h`、`stdio.h`、`stdlib.h`、`util.h`、`zdict.h`|—|

## mars/zstd/contrib/linux-kernel · Zstandard 压缩工具链 / contrib / linux-kernel

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3684|[`mars/zstd/contrib/linux-kernel/.gitignore`](../../../mars/zstd/contrib/linux-kernel/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3685|[`mars/zstd/contrib/linux-kernel/0000-cover-letter.patch`](../../../mars/zstd/contrib/linux-kernel/0000-cover-letter.patch)|工程文件：0000-cover-letter|—|—|
|3686|[`mars/zstd/contrib/linux-kernel/0001-lib-Add-xxhash-module.patch`](../../../mars/zstd/contrib/linux-kernel/0001-lib-Add-xxhash-module.patch)|工程文件：0001-lib-Add-xxhash-module|—|—|
|3687|[`mars/zstd/contrib/linux-kernel/0002-lib-Add-zstd-modules.patch`](../../../mars/zstd/contrib/linux-kernel/0002-lib-Add-zstd-modules.patch)|工程文件：0002-lib-Add-zstd-modules|—|—|
|3688|[`mars/zstd/contrib/linux-kernel/0003-btrfs-Add-zstd-support.patch`](../../../mars/zstd/contrib/linux-kernel/0003-btrfs-Add-zstd-support.patch)|工程文件：0003-btrfs-Add-zstd-support|—|—|
|3689|[`mars/zstd/contrib/linux-kernel/0004-squashfs-Add-zstd-support.patch`](../../../mars/zstd/contrib/linux-kernel/0004-squashfs-Add-zstd-support.patch)|工程文件：0004-squashfs-Add-zstd-support|—|—|
|3690|[`mars/zstd/contrib/linux-kernel/0005-crypto-Add-zstd-support.patch`](../../../mars/zstd/contrib/linux-kernel/0005-crypto-Add-zstd-support.patch)|工程文件：0005-crypto-Add-zstd-support|—|—|
|3691|[`mars/zstd/contrib/linux-kernel/0006-squashfs-tools-Add-zstd-support.patch`](../../../mars/zstd/contrib/linux-kernel/0006-squashfs-tools-Add-zstd-support.patch)|工程文件：0006-squashfs-tools-Add-zstd-support|—|—|
|3692|[`mars/zstd/contrib/linux-kernel/COPYING`](../../../mars/zstd/contrib/linux-kernel/COPYING)|工程文件：COPYING|—|—|
|3693|[`mars/zstd/contrib/linux-kernel/README.md`](../../../mars/zstd/contrib/linux-kernel/README.md)|说明文档：Linux Kernel Patch|—|—|
|3694|[`mars/zstd/contrib/linux-kernel/btrfs-benchmark.sh`](../../../mars/zstd/contrib/linux-kernel/btrfs-benchmark.sh)|Shell 脚本：btrfs-benchmark|—|—|
|3695|[`mars/zstd/contrib/linux-kernel/btrfs-extract-benchmark.sh`](../../../mars/zstd/contrib/linux-kernel/btrfs-extract-benchmark.sh)|Shell 脚本：btrfs-extract-benchmark|—|—|

## mars/zstd/contrib/linux-kernel/fs/btrfs · Zstandard 压缩工具链 / contrib / linux-kernel / fs / btrfs

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3696|[`mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c`](../../../mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c)|C 实现：workspace|`compression.h`、`linux/bio.h`、`linux/err.h`、`linux/init.h`、`linux/kernel.h`、`linux/mm.h`、`linux/pagemap.h`、`linux/refcount.h`、`linux/sched.h`、`linux/slab.h`、`linux/zstd.h`|—|

## mars/zstd/contrib/linux-kernel/fs/squashfs · Zstandard 压缩工具链 / contrib / linux-kernel / fs / squashfs

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3697|[`mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c`](../../../mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c)|C 实现：workspace|`decompressor.h`、`linux/buffer_head.h`、`linux/mutex.h`、`linux/slab.h`、`linux/vmalloc.h`、`linux/zstd.h`、`page_actor.h`、`squashfs.h`、`squashfs_fs.h`、`squashfs_fs_sb.h`|—|

## mars/zstd/contrib/linux-kernel/include/linux · Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3698|[`mars/zstd/contrib/linux-kernel/include/linux/xxhash.h`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h)|头文件：xxh32_state|`linux/types.h`|—|
|3699|[`mars/zstd/contrib/linux-kernel/include/linux/zstd.h`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h)|头文件：ZSTD_compressionParameters|`linux/types.h`|—|

## mars/zstd/contrib/linux-kernel · Zstandard 压缩工具链 / contrib / linux-kernel

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3700|[`mars/zstd/contrib/linux-kernel/kernelize.sh`](../../../mars/zstd/contrib/linux-kernel/kernelize.sh)|Shell 脚本：kernelize|—|—|

## mars/zstd/contrib/linux-kernel/lib · Zstandard 压缩工具链 / contrib / linux-kernel / lib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3701|[`mars/zstd/contrib/linux-kernel/lib/Kconfig.diff`](../../../mars/zstd/contrib/linux-kernel/lib/Kconfig.diff)|工程文件：Kconfig|—|—|
|3702|[`mars/zstd/contrib/linux-kernel/lib/Makefile.diff`](../../../mars/zstd/contrib/linux-kernel/lib/Makefile.diff)|工程文件：Makefile|—|—|
|3703|[`mars/zstd/contrib/linux-kernel/lib/xxhash.c`](../../../mars/zstd/contrib/linux-kernel/lib/xxhash.c)|C 实现：xxh32_copy_state|`asm/unaligned.h`、`linux/compiler.h`、`linux/errno.h`、`linux/kernel.h`、`linux/module.h`、`linux/string.h`、`linux/xxhash.h`|—|

## mars/zstd/contrib/linux-kernel/lib/zstd · Zstandard 压缩工具链 / contrib / linux-kernel / lib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3704|[`mars/zstd/contrib/linux-kernel/lib/zstd/.clang-format`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/.clang-format)|工程文件：.clang-format|—|—|
|3705|[`mars/zstd/contrib/linux-kernel/lib/zstd/Makefile`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/Makefile)|工程文件：Makefile|—|—|
|3706|[`mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h)|头文件：BIT_CStream_t|`3710`、`3717`|`3711`、`3712`、`3713`、`3715`、`3716`|
|3707|[`mars/zstd/contrib/linux-kernel/lib/zstd/compress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c)|C 实现：ZSTD_CCtx_s|`linux/kernel.h`、`linux/module.h`、`linux/string.h`、`3711`、`3714`、`3717`、`3719`、`3720`|—|
|3708|[`mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c)|C 实现：ZSTD_entropyTables_t|`linux/kernel.h`、`linux/module.h`、`linux/string.h`、`3711`、`3714`、`3717`、`3719`|—|
|3709|[`mars/zstd/contrib/linux-kernel/lib/zstd/entropy_common.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/entropy_common.c)|C 实现：FSE_versionNumber|`3710`、`3711`、`3714`、`3717`|—|
|3710|[`mars/zstd/contrib/linux-kernel/lib/zstd/error_private.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/error_private.h)|头文件：ERR_isError|`linux/types.h`、`linux/zstd.h`|`3706`、`3709`、`3718`、`3719`|
|3711|[`mars/zstd/contrib/linux-kernel/lib/zstd/fse.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h)|头文件：FSE_CState_t|`linux/types.h`、`3706`|`3707`、`3708`、`3709`、`3712`、`3713`、`3715`、`3716`|
|3712|[`mars/zstd/contrib/linux-kernel/lib/zstd/fse_compress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse_compress.c)|C 实现：FSE_buildCTable_wksp|`linux/compiler.h`、`linux/kernel.h`、`linux/math64.h`、`linux/string.h`、`3706`、`3711`|—|
|3713|[`mars/zstd/contrib/linux-kernel/lib/zstd/fse_decompress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse_decompress.c)|C 实现：FSE_buildDTable_wksp|`linux/compiler.h`、`linux/kernel.h`、`linux/string.h`、`3706`、`3711`|—|
|3714|[`mars/zstd/contrib/linux-kernel/lib/zstd/huf.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf.h)|头文件：huf|`linux/types.h`、`3717`|`3707`、`3708`、`3709`、`3715`、`3716`|
|3715|[`mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c)|C 实现：HUF_CElt_s|`linux/kernel.h`、`linux/string.h`、`3706`、`3711`、`3714`|—|
|3716|[`mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c)|C 实现：DTableDesc|`linux/compiler.h`、`linux/kernel.h`、`linux/string.h`、`3706`、`3711`、`3714`|—|
|3717|[`mars/zstd/contrib/linux-kernel/lib/zstd/mem.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/mem.h)|头文件：ZSTD_32bits|`asm/unaligned.h`、`linux/string.h`、`linux/types.h`|`3706`、`3707`、`3708`、`3709`、`3714`、`3719`|
|3718|[`mars/zstd/contrib/linux-kernel/lib/zstd/zstd_common.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_common.c)|C 实现：ZSTD_initStack|`linux/kernel.h`、`3710`、`3719`|—|
|3719|[`mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h)|头文件：ZSTD_match_t|`linux/compiler.h`、`linux/kernel.h`、`linux/xxhash.h`、`linux/zstd.h`、`3710`、`3717`|`3707`、`3708`、`3718`|
|3720|[`mars/zstd/contrib/linux-kernel/lib/zstd/zstd_opt.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_opt.h)|头文件：ZSTD_setLog2Prices|—|`3707`|

## mars/zstd/contrib/linux-kernel · Zstandard 压缩工具链 / contrib / linux-kernel

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3721|[`mars/zstd/contrib/linux-kernel/squashfs-benchmark.sh`](../../../mars/zstd/contrib/linux-kernel/squashfs-benchmark.sh)|Shell 脚本：squashfs-benchmark|—|—|

## mars/zstd/contrib/linux-kernel/test · Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3722|[`mars/zstd/contrib/linux-kernel/test/.gitignore`](../../../mars/zstd/contrib/linux-kernel/test/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3723|[`mars/zstd/contrib/linux-kernel/test/DecompressCrash.c`](../../../mars/zstd/contrib/linux-kernel/test/DecompressCrash.c)|C 实现：crash|`linux/zstd.h`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3724|[`mars/zstd/contrib/linux-kernel/test/RoundTripCrash.c`](../../../mars/zstd/contrib/linux-kernel/test/RoundTripCrash.c)|C 实现：roundTripTest|`linux/xxhash.h`、`linux/zstd.h`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3725|[`mars/zstd/contrib/linux-kernel/test/UserlandTest.cpp`](../../../mars/zstd/contrib/linux-kernel/test/UserlandTest.cpp)|C++ 实现：WorkspaceDeleter|`iostream`、`linux/zstd.h`、`3031`、`memory`、`string`|—|
|3726|[`mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp)|C++ 实现：XXH32State|`array`、`iostream`、`linux/errno.h`、`linux/xxhash.h`、`3031`、`memory`、`string`、`xxhash.h`|—|

## mars/zstd/contrib/linux-kernel/test/include/asm · Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试 / 公开头文件 / asm

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3727|[`mars/zstd/contrib/linux-kernel/test/include/asm/unaligned.h`](../../../mars/zstd/contrib/linux-kernel/test/include/asm/unaligned.h)|头文件：_isLittleEndian|`assert.h`、`linux/string.h`、`linux/types.h`|—|

## mars/zstd/contrib/linux-kernel/test/include/linux · Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试 / 公开头文件 / linux

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3728|[`mars/zstd/contrib/linux-kernel/test/include/linux/compiler.h`](../../../mars/zstd/contrib/linux-kernel/test/include/linux/compiler.h)|头文件：compiler|—|—|
|3729|[`mars/zstd/contrib/linux-kernel/test/include/linux/errno.h`](../../../mars/zstd/contrib/linux-kernel/test/include/linux/errno.h)|头文件：errno|—|—|
|3730|[`mars/zstd/contrib/linux-kernel/test/include/linux/kernel.h`](../../../mars/zstd/contrib/linux-kernel/test/include/linux/kernel.h)|头文件：kernel|—|—|
|3731|[`mars/zstd/contrib/linux-kernel/test/include/linux/math64.h`](../../../mars/zstd/contrib/linux-kernel/test/include/linux/math64.h)|头文件：div_u64|`stdint.h`|—|
|3732|[`mars/zstd/contrib/linux-kernel/test/include/linux/module.h`](../../../mars/zstd/contrib/linux-kernel/test/include/linux/module.h)|头文件：module|—|—|
|3733|[`mars/zstd/contrib/linux-kernel/test/include/linux/string.h`](../../../mars/zstd/contrib/linux-kernel/test/include/linux/string.h)|头文件：string|—|—|
|3734|[`mars/zstd/contrib/linux-kernel/test/include/linux/types.h`](../../../mars/zstd/contrib/linux-kernel/test/include/linux/types.h)|头文件：types|`stddef.h`、`stdint.h`|—|

## mars/zstd/contrib/linux-kernel · Zstandard 压缩工具链 / contrib / linux-kernel

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3735|[`mars/zstd/contrib/linux-kernel/xxhash_test.c`](../../../mars/zstd/contrib/linux-kernel/xxhash_test.c)|C 实现：xxhash_test_open|`linux/crc32.h`、`linux/fs.h`、`linux/kernel.h`、`linux/module.h`、`linux/uaccess.h`、`linux/xxhash.h`|—|
|3736|[`mars/zstd/contrib/linux-kernel/zstd_compress_test.c`](../../../mars/zstd/contrib/linux-kernel/zstd_compress_test.c)|C 实现：zstd_compress_test_open|`linux/fs.h`、`linux/kernel.h`、`linux/module.h`、`linux/uaccess.h`、`linux/vmalloc.h`、`linux/zlib.h`、`linux/zstd.h`|—|
|3737|[`mars/zstd/contrib/linux-kernel/zstd_decompress_test.c`](../../../mars/zstd/contrib/linux-kernel/zstd_decompress_test.c)|C 实现：zstd_decompress_test_open|`linux/fs.h`、`linux/kernel.h`、`linux/module.h`、`linux/uaccess.h`、`linux/vmalloc.h`、`linux/zlib.h`、`linux/zstd.h`|—|

## mars/zstd/contrib/premake · Zstandard 压缩工具链 / contrib / premake

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3738|[`mars/zstd/contrib/premake/premake4.lua`](../../../mars/zstd/contrib/premake/premake4.lua)|工程文件：premake4|—|—|
|3739|[`mars/zstd/contrib/premake/zstd.lua`](../../../mars/zstd/contrib/premake/zstd.lua)|工程文件：zstd|—|—|

## mars/zstd/contrib/pzstd · Zstandard 压缩工具链 / contrib / pzstd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3740|[`mars/zstd/contrib/pzstd/.gitignore`](../../../mars/zstd/contrib/pzstd/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3741|[`mars/zstd/contrib/pzstd/BUCK`](../../../mars/zstd/contrib/pzstd/BUCK)|工程文件：BUCK|—|—|
|3742|[`mars/zstd/contrib/pzstd/ErrorHolder.h`](../../../mars/zstd/contrib/pzstd/ErrorHolder.h)|头文件：ErrorHolder|`atomic`、`cassert`、`stdexcept`、`string`|`3747`、`3753`|
|3743|[`mars/zstd/contrib/pzstd/Logging.h`](../../../mars/zstd/contrib/pzstd/Logging.h)|头文件：Logger|`cstdio`、`mutex`|`3747`|
|3744|[`mars/zstd/contrib/pzstd/Options.cpp`](../../../mars/zstd/contrib/pzstd/Options.cpp)|C++ 实现：defaultNumThreads|`algorithm`、`cassert`、`cstdio`、`cstring`、`iterator`、`3745`、`3765`、`thread`、`util.h`、`vector`|—|
|3745|[`mars/zstd/contrib/pzstd/Options.h`](../../../mars/zstd/contrib/pzstd/Options.h)|头文件：Options|`cstdint`、`3907`、`string`、`vector`|`3744`、`3747`、`3753`|
|3746|[`mars/zstd/contrib/pzstd/Pzstd.cpp`](../../../mars/zstd/contrib/pzstd/Pzstd.cpp)|C++ 实现：fileSizeOrZero|`chrono`、`cinttypes`、`cstddef`、`cstdio`、`3747`、`3750`、`3761`、`3763`、`3765`、`3766`、`3767`、`memory`、`platform.h`、`string`|—|
|3747|[`mars/zstd/contrib/pzstd/Pzstd.h`](../../../mars/zstd/contrib/pzstd/Pzstd.h)|头文件：SharedState|`cstddef`、`cstdint`、`3742`、`3743`、`3745`、`3760`、`3763`、`3764`、`3766`、`3767`、`3907`、`memory`|`3746`、`3753`|
|3748|[`mars/zstd/contrib/pzstd/README.md`](../../../mars/zstd/contrib/pzstd/README.md)|说明文档：Parallel Zstandard (PZstandard)|—|—|
|3749|[`mars/zstd/contrib/pzstd/SkippableFrame.cpp`](../../../mars/zstd/contrib/pzstd/SkippableFrame.cpp)|C++ 实现：SkippableFrame::SkippableFrame|`cstdio`、`3750`、`3763`、`mem.h`|—|
|3750|[`mars/zstd/contrib/pzstd/SkippableFrame.h`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h)|头文件：SkippableFrame|`array`、`cstddef`、`cstdint`、`cstdio`、`3763`|`3746`、`3749`|

## mars/zstd/contrib/pzstd/images · Zstandard 压缩工具链 / contrib / pzstd / images

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3751|[`mars/zstd/contrib/pzstd/images/Cspeed.png`](../../../mars/zstd/contrib/pzstd/images/Cspeed.png)|图像资源：Cspeed|—|—|
|3752|[`mars/zstd/contrib/pzstd/images/Dspeed.png`](../../../mars/zstd/contrib/pzstd/images/Dspeed.png)|图像资源：Dspeed|—|—|

## mars/zstd/contrib/pzstd · Zstandard 压缩工具链 / contrib / pzstd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3753|[`mars/zstd/contrib/pzstd/main.cpp`](../../../mars/zstd/contrib/pzstd/main.cpp)|C++ 实现：main|`3742`、`3745`、`3747`|—|

## mars/zstd/contrib/pzstd/test · Zstandard 压缩工具链 / contrib / pzstd / 单元测试

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3754|[`mars/zstd/contrib/pzstd/test/BUCK`](../../../mars/zstd/contrib/pzstd/test/BUCK)|工程文件：BUCK|—|—|
|3755|[`mars/zstd/contrib/pzstd/test/OptionsTest.cpp`](../../../mars/zstd/contrib/pzstd/test/OptionsTest.cpp)|C++ 实现：operator==|`Options.h`、`array`、`3031`|—|
|3756|[`mars/zstd/contrib/pzstd/test/PzstdTest.cpp`](../../../mars/zstd/contrib/pzstd/test/PzstdTest.cpp)|C++ 实现：TEST|`Pzstd.h`、`cstddef`、`cstdio`、`datagen.h`、`3031`、`memory`、`random`、`test/RoundTrip.h`、`utils/ScopeGuard.h`|—|
|3757|[`mars/zstd/contrib/pzstd/test/RoundTrip.h`](../../../mars/zstd/contrib/pzstd/test/RoundTrip.h)|头文件：check|`Options.h`、`Pzstd.h`、`cstdint`、`cstdio`、`memory`、`string`、`utils/ScopeGuard.h`|—|
|3758|[`mars/zstd/contrib/pzstd/test/RoundTripTest.cpp`](../../../mars/zstd/contrib/pzstd/test/RoundTripTest.cpp)|C++ 实现：writeData|`Options.h`、`cstddef`、`cstdio`、`cstdlib`、`datagen.h`、`memory`、`random`、`test/RoundTrip.h`、`utils/ScopeGuard.h`|—|

## mars/zstd/contrib/pzstd/utils · Zstandard 压缩工具链 / contrib / pzstd / 辅助工具

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3759|[`mars/zstd/contrib/pzstd/utils/BUCK`](../../../mars/zstd/contrib/pzstd/utils/BUCK)|工程文件：BUCK|—|—|
|3760|[`mars/zstd/contrib/pzstd/utils/Buffer.h`](../../../mars/zstd/contrib/pzstd/utils/Buffer.h)|头文件：Buffer|`array`、`cstddef`、`memory`、`utils/Range.h`|`3747`|
|3761|[`mars/zstd/contrib/pzstd/utils/FileSystem.h`](../../../mars/zstd/contrib/pzstd/utils/FileSystem.h)|头文件：status|`cerrno`、`cstdint`、`sys/stat.h`、`system_error`、`utils/Range.h`|`3746`|
|3762|[`mars/zstd/contrib/pzstd/utils/Likely.h`](../../../mars/zstd/contrib/pzstd/utils/Likely.h)|头文件：Likely|—|—|
|3763|[`mars/zstd/contrib/pzstd/utils/Range.h`](../../../mars/zstd/contrib/pzstd/utils/Range.h)|头文件：IsCharPointer|`cstddef`、`cstring`、`stdexcept`、`string`、`type_traits`、`utils/Likely.h`|`3746`、`3747`、`3749`、`3750`|
|3764|[`mars/zstd/contrib/pzstd/utils/ResourcePool.h`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h)|头文件：ResourcePool|`cassert`、`functional`、`memory`、`mutex`、`vector`|`3747`|
|3765|[`mars/zstd/contrib/pzstd/utils/ScopeGuard.h`](../../../mars/zstd/contrib/pzstd/utils/ScopeGuard.h)|头文件：ScopeGuard|`utility`|`3744`、`3746`|
|3766|[`mars/zstd/contrib/pzstd/utils/ThreadPool.h`](../../../mars/zstd/contrib/pzstd/utils/ThreadPool.h)|头文件：ThreadPool|`cstddef`、`functional`、`thread`、`utils/WorkQueue.h`、`vector`|`3746`、`3747`|
|3767|[`mars/zstd/contrib/pzstd/utils/WorkQueue.h`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h)|头文件：WorkQueue|`atomic`、`cassert`、`condition_variable`、`cstddef`、`functional`、`mutex`、`queue`、`utils/Buffer.h`|`3746`、`3747`|

## mars/zstd/contrib/pzstd/utils/test · Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 / 单元测试

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3768|[`mars/zstd/contrib/pzstd/utils/test/BUCK`](../../../mars/zstd/contrib/pzstd/utils/test/BUCK)|工程文件：BUCK|—|—|
|3769|[`mars/zstd/contrib/pzstd/utils/test/BufferTest.cpp`](../../../mars/zstd/contrib/pzstd/utils/test/BufferTest.cpp)|C++ 实现：deleter|`3031`、`memory`、`utils/Buffer.h`、`utils/Range.h`|—|
|3770|[`mars/zstd/contrib/pzstd/utils/test/RangeTest.cpp`](../../../mars/zstd/contrib/pzstd/utils/test/RangeTest.cpp)|C++ 实现：TEST|`3031`、`string`、`utils/Range.h`|—|
|3771|[`mars/zstd/contrib/pzstd/utils/test/ResourcePoolTest.cpp`](../../../mars/zstd/contrib/pzstd/utils/test/ResourcePoolTest.cpp)|C++ 实现：TEST|`atomic`、`3031`、`thread`、`utils/ResourcePool.h`|—|
|3772|[`mars/zstd/contrib/pzstd/utils/test/ScopeGuardTest.cpp`](../../../mars/zstd/contrib/pzstd/utils/test/ScopeGuardTest.cpp)|C++ 实现：TEST|`3031`、`utils/ScopeGuard.h`|—|
|3773|[`mars/zstd/contrib/pzstd/utils/test/ThreadPoolTest.cpp`](../../../mars/zstd/contrib/pzstd/utils/test/ThreadPoolTest.cpp)|C++ 实现：TEST|`atomic`、`iostream`、`3031`、`thread`、`utils/ThreadPool.h`、`vector`|—|
|3774|[`mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp`](../../../mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp)|C++ 实现：Popper|`iostream`、`3031`、`memory`、`mutex`、`thread`、`utils/Buffer.h`、`utils/WorkQueue.h`、`vector`|—|

## mars/zstd/contrib/seekable_format/examples · Zstandard 压缩工具链 / contrib / seekable_format / 使用示例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3775|[`mars/zstd/contrib/seekable_format/examples/.gitignore`](../../../mars/zstd/contrib/seekable_format/examples/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3776|[`mars/zstd/contrib/seekable_format/examples/parallel_compression.c`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c)|C 实现：job|`3907`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`unistd.h`、`windows.h`、`xxhash.h`、`zstd_errors.h`、`zstd_seekable.h`|—|
|3777|[`mars/zstd/contrib/seekable_format/examples/parallel_processing.c`](../../../mars/zstd/contrib/seekable_format/examples/parallel_processing.c)|C 实现：sum_job|`errno.h`、`3907`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`unistd.h`、`windows.h`、`zstd_errors.h`、`zstd_seekable.h`|—|
|3778|[`mars/zstd/contrib/seekable_format/examples/seekable_compression.c`](../../../mars/zstd/contrib/seekable_format/examples/seekable_compression.c)|C 实现：malloc_orDie(size_t size)|`3907`、`stdio.h`、`stdlib.h`、`string.h`、`zstd_seekable.h`|—|
|3779|[`mars/zstd/contrib/seekable_format/examples/seekable_decompression.c`](../../../mars/zstd/contrib/seekable_format/examples/seekable_decompression.c)|C 实现：malloc_orDie(size_t size)|`errno.h`、`3907`、`stdio.h`、`stdlib.h`、`string.h`、`zstd_errors.h`、`zstd_seekable.h`|—|
|3780|[`mars/zstd/contrib/seekable_format/examples/seekable_decompression_mem.c`](../../../mars/zstd/contrib/seekable_format/examples/seekable_decompression_mem.c)|C 实现：malloc_orDie(size_t size)|`errno.h`、`3907`、`stdio.h`、`stdlib.h`、`string.h`、`zstd_errors.h`、`zstd_seekable.h`|—|

## mars/zstd/contrib/seekable_format · Zstandard 压缩工具链 / contrib / seekable_format

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3781|[`mars/zstd/contrib/seekable_format/zstd_seekable.h`](../../../mars/zstd/contrib/seekable_format/zstd_seekable.h)|头文件：ZSTD_seekable_customFile|`3907`、`stdio.h`|`3783`、`3784`|
|3782|[`mars/zstd/contrib/seekable_format/zstd_seekable_compression_format.md`](../../../mars/zstd/contrib/seekable_format/zstd_seekable_compression_format.md)|说明文档：Zstandard Seekable Format|—|—|
|3783|[`mars/zstd/contrib/seekable_format/zstdseek_compress.c`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c)|C 实现：framelogEntry_t|`assert.h`、`limits.h`、`3781`、`3907`、`mem.h`、`stdlib.h`、`xxhash.h`、`zstd_errors.h`|—|
|3784|[`mars/zstd/contrib/seekable_format/zstdseek_decompress.c`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c)|C 实现：buffWrapper_t|`assert.h`、`limits.h`、`3781`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`windows.h`、`xxhash.h`、`zstd_errors.h`|—|

## mars/zstd/contrib/single_file_decoder · Zstandard 压缩工具链 / contrib / single_file_decoder

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3785|[`mars/zstd/contrib/single_file_decoder/.gitignore`](../../../mars/zstd/contrib/single_file_decoder/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3786|[`mars/zstd/contrib/single_file_decoder/README.md`](../../../mars/zstd/contrib/single_file_decoder/README.md)|说明文档：Single File Zstandard Decompression Library|—|—|
|3787|[`mars/zstd/contrib/single_file_decoder/build_test.sh`](../../../mars/zstd/contrib/single_file_decoder/build_test.sh)|Shell 脚本：build_test|—|—|
|3788|[`mars/zstd/contrib/single_file_decoder/combine.sh`](../../../mars/zstd/contrib/single_file_decoder/combine.sh)|Shell 脚本：combine|—|—|
|3789|[`mars/zstd/contrib/single_file_decoder/create_single_file_decoder.sh`](../../../mars/zstd/contrib/single_file_decoder/create_single_file_decoder.sh)|Shell 脚本：create_single_file_decoder|—|—|

## mars/zstd/contrib/single_file_decoder/examples · Zstandard 压缩工具链 / contrib / single_file_decoder / 使用示例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3790|[`mars/zstd/contrib/single_file_decoder/examples/README.md`](../../../mars/zstd/contrib/single_file_decoder/examples/README.md)|说明文档：Single File ZStandard Examples|`3794`|—|
|3791|[`mars/zstd/contrib/single_file_decoder/examples/emscripten.c`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c)|C 实现：vec2|`../zstddeclib.c`、`GLES2/gl2.h`、`GLES2/gl2ext.h`、`emscripten/emscripten.h`、`emscripten/html5.h`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3792|[`mars/zstd/contrib/single_file_decoder/examples/shell.html`](../../../mars/zstd/contrib/single_file_decoder/examples/shell.html)|工程文件：shell|—|—|
|3793|[`mars/zstd/contrib/single_file_decoder/examples/simple.c`](../../../mars/zstd/contrib/single_file_decoder/examples/simple.c)|C 实现：ZSTD_decompress|`../zstddeclib.c`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3794|[`mars/zstd/contrib/single_file_decoder/examples/testcard.png`](../../../mars/zstd/contrib/single_file_decoder/examples/testcard.png)|图像资源：testcard|—|`3790`|

## mars/zstd/contrib/single_file_decoder · Zstandard 压缩工具链 / contrib / single_file_decoder

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3795|[`mars/zstd/contrib/single_file_decoder/zstddeclib-in.c`](../../../mars/zstd/contrib/single_file_decoder/zstddeclib-in.c)|C 实现：zstddeclib-in|`debug.c`、`entropy_common.c`、`error_private.c`、`fse_decompress.c`、`huf_decompress.c`、`xxhash.c`、`zstd_common.c`、`zstd_ddict.c`、`zstd_decompress.c`、`zstd_decompress_block.c`|—|

## mars/zstd/contrib/snap · Zstandard 压缩工具链 / contrib / snap

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3796|[`mars/zstd/contrib/snap/snapcraft.yaml`](../../../mars/zstd/contrib/snap/snapcraft.yaml)|工程文件：snapcraft|—|—|

## mars/zstd/doc · Zstandard 压缩工具链 / 使用文档

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3797|[`mars/zstd/doc/README.md`](../../../mars/zstd/doc/README.md)|说明文档：README|—|—|

## mars/zstd/doc/educational_decoder · Zstandard 压缩工具链 / 使用文档 / educational_decoder

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3798|[`mars/zstd/doc/educational_decoder/.gitignore`](../../../mars/zstd/doc/educational_decoder/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3799|[`mars/zstd/doc/educational_decoder/README.md`](../../../mars/zstd/doc/educational_decoder/README.md)|说明文档：README|—|—|
|3800|[`mars/zstd/doc/educational_decoder/harness.c`](../../../mars/zstd/doc/educational_decoder/harness.c)|C 实现：read_file|`3802`、`stdio.h`、`stdlib.h`|—|
|3801|[`mars/zstd/doc/educational_decoder/zstd_decompress.c`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c)|C 实现：ostream_t|`3802`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3802|[`mars/zstd/doc/educational_decoder/zstd_decompress.h`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.h)|头文件：zstd_decompress|`stddef.h`|`3800`、`3801`|

## mars/zstd/doc/images · Zstandard 压缩工具链 / 使用文档 / images

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3803|[`mars/zstd/doc/images/CSpeed2.png`](../../../mars/zstd/doc/images/CSpeed2.png)|图像资源：CSpeed2|—|—|
|3804|[`mars/zstd/doc/images/DCspeed5.png`](../../../mars/zstd/doc/images/DCspeed5.png)|图像资源：DCspeed5|—|`3591`|
|3805|[`mars/zstd/doc/images/DSpeed3.png`](../../../mars/zstd/doc/images/DSpeed3.png)|图像资源：DSpeed3|—|—|
|3806|[`mars/zstd/doc/images/cdict_v136.png`](../../../mars/zstd/doc/images/cdict_v136.png)|图像资源：cdict_v136|—|—|
|3807|[`mars/zstd/doc/images/dict-cr.png`](../../../mars/zstd/doc/images/dict-cr.png)|图像资源：dict-cr|—|—|
|3808|[`mars/zstd/doc/images/dict-cs.png`](../../../mars/zstd/doc/images/dict-cs.png)|图像资源：dict-cs|—|—|
|3809|[`mars/zstd/doc/images/dict-ds.png`](../../../mars/zstd/doc/images/dict-ds.png)|图像资源：dict-ds|—|—|
|3810|[`mars/zstd/doc/images/zstd_cdict_v1_3_5.png`](../../../mars/zstd/doc/images/zstd_cdict_v1_3_5.png)|图像资源：zstd_cdict_v1_3_5|—|—|
|3811|[`mars/zstd/doc/images/zstd_logo86.png`](../../../mars/zstd/doc/images/zstd_logo86.png)|图像资源：zstd_logo86|—|—|

## mars/zstd/doc · Zstandard 压缩工具链 / 使用文档

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3812|[`mars/zstd/doc/zstd_compression_format.md`](../../../mars/zstd/doc/zstd_compression_format.md)|说明文档：zstd_compression_format|—|`3910`|
|3813|[`mars/zstd/doc/zstd_manual.html`](../../../mars/zstd/doc/zstd_manual.html)|工程文件：zstd_manual|—|—|

## mars/zstd/examples · Zstandard 压缩工具链 / 使用示例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3814|[`mars/zstd/examples/.gitignore`](../../../mars/zstd/examples/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3815|[`mars/zstd/examples/README.md`](../../../mars/zstd/examples/README.md)|说明文档：README|`3817`、`3818`、`3819`、`3820`、`3821`、`3822`、`3823`、`3824`、`3825`|—|
|3816|[`mars/zstd/examples/common.h`](../../../mars/zstd/examples/common.h)|头文件：fsize_orDie|`errno.h`、`3907`、`stdio.h`、`stdlib.h`、`string.h`、`sys/stat.h`|`3817`、`3818`、`3819`、`3820`、`3821`、`3822`、`3823`、`3824`、`3825`|
|3817|[`mars/zstd/examples/dictionary_compression.c`](../../../mars/zstd/examples/dictionary_compression.c)|C 实现：createCDict_orDie(const char* dictFileName, int cLevel)|`3816`、`3907`、`stdio.h`、`stdlib.h`、`string.h`|`3815`|
|3818|[`mars/zstd/examples/dictionary_decompression.c`](../../../mars/zstd/examples/dictionary_decompression.c)|C 实现：createDict_orDie(const char* dictFileName)|`3816`、`3907`、`stdio.h`、`stdlib.h`|`3815`|
|3819|[`mars/zstd/examples/multiple_simple_compression.c`](../../../mars/zstd/examples/multiple_simple_compression.c)|C 实现：resources|`3816`、`3907`、`stdio.h`、`stdlib.h`、`string.h`|`3815`|
|3820|[`mars/zstd/examples/multiple_streaming_compression.c`](../../../mars/zstd/examples/multiple_streaming_compression.c)|C 实现：resources|`3816`、`3907`、`stdio.h`、`stdlib.h`、`string.h`|`3815`|
|3821|[`mars/zstd/examples/simple_compression.c`](../../../mars/zstd/examples/simple_compression.c)|C 实现：compress_orDie|`3816`、`3907`、`stdio.h`、`stdlib.h`、`string.h`|`3815`|
|3822|[`mars/zstd/examples/simple_decompression.c`](../../../mars/zstd/examples/simple_decompression.c)|C 实现：decompress|`3816`、`3907`、`stdio.h`、`stdlib.h`|`3815`|
|3823|[`mars/zstd/examples/streaming_compression.c`](../../../mars/zstd/examples/streaming_compression.c)|C 实现：compressFile_orDie|`3816`、`3907`、`stdio.h`、`stdlib.h`、`string.h`|`3815`|
|3824|[`mars/zstd/examples/streaming_decompression.c`](../../../mars/zstd/examples/streaming_decompression.c)|C 实现：decompressFile_orDie|`3816`、`3907`、`stdio.h`、`stdlib.h`|`3815`|
|3825|[`mars/zstd/examples/streaming_memory_usage.c`](../../../mars/zstd/examples/streaming_memory_usage.c)|C 实现：readU32FromChar|`3816`、`3907`、`stdio.h`|`3815`|

## mars/zstd/lib · Zstandard 压缩工具链 / lib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3826|[`mars/zstd/lib/.gitignore`](../../../mars/zstd/lib/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3827|[`mars/zstd/lib/BUCK`](../../../mars/zstd/lib/BUCK)|工程文件：BUCK|—|—|
|3828|[`mars/zstd/lib/README.md`](../../../mars/zstd/lib/README.md)|说明文档：README|`3907`|—|

## mars/zstd/lib/common · Zstandard 压缩工具链 / lib / 共享实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3829|[`mars/zstd/lib/common/bitstream.h`](../../../mars/zstd/lib/common/bitstream.h)|头文件：BIT_CStream_t|`immintrin.h`、`intrinsics.h`、`3833`、`3836`、`3840`|`3837`、`3838`|
|3830|[`mars/zstd/lib/common/compiler.h`](../../../mars/zstd/lib/common/compiler.h)|头文件：compiler|`intrin.h`、`mmintrin.h`|`3838`、`3849`|
|3831|[`mars/zstd/lib/common/cpu.h`](../../../mars/zstd/lib/common/cpu.h)|头文件：ZSTD_cpuid_t|`intrin.h`、`3840`、`string.h`|—|
|3832|[`mars/zstd/lib/common/debug.c`](../../../mars/zstd/lib/common/debug.c)|C 实现：debug|`3833`|—|
|3833|[`mars/zstd/lib/common/debug.h`](../../../mars/zstd/lib/common/debug.h)|头文件：debug|`assert.h`、`stdio.h`|`3829`、`3832`、`3841`、`3844`、`3849`|
|3834|[`mars/zstd/lib/common/entropy_common.c`](../../../mars/zstd/lib/common/entropy_common.c)|C 实现：FSE_versionNumber|`3836`、`3837`、`3839`、`3840`|—|
|3835|[`mars/zstd/lib/common/error_private.c`](../../../mars/zstd/lib/common/error_private.c)|C 实现：ERR_getErrorString(ERR_enum code)|`3836`|—|
|3836|[`mars/zstd/lib/common/error_private.h`](../../../mars/zstd/lib/common/error_private.h)|头文件：ERR_isError|`3848`、`stddef.h`|`3829`、`3834`、`3835`、`3838`、`3847`、`3849`|
|3837|[`mars/zstd/lib/common/fse.h`](../../../mars/zstd/lib/common/fse.h)|头文件：FSE_CState_t|`3829`、`stddef.h`|`3834`、`3838`、`3849`|
|3838|[`mars/zstd/lib/common/fse_decompress.c`](../../../mars/zstd/lib/common/fse_decompress.c)|C 实现：FSE_createDTable(unsigned tableLog)|`3829`、`3830`、`3836`、`3837`、`stdlib.h`、`string.h`|—|
|3839|[`mars/zstd/lib/common/huf.h`](../../../mars/zstd/lib/common/huf.h)|头文件：huf|`3840`、`stddef.h`|`3834`、`3849`|
|3840|[`mars/zstd/lib/common/mem.h`](../../../mars/zstd/lib/common/mem.h)|头文件：unalign16|`intrin.h`、`limits.h`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`|`3829`、`3831`、`3834`、`3839`、`3849`|
|3841|[`mars/zstd/lib/common/pool.c`](../../../mars/zstd/lib/common/pool.c)|C 实现：POOL_job_s|`3833`、`3842`、`3844`、`3849`、`stddef.h`|—|
|3842|[`mars/zstd/lib/common/pool.h`](../../../mars/zstd/lib/common/pool.h)|头文件：pool|`3907`、`stddef.h`|`3841`|
|3843|[`mars/zstd/lib/common/threading.c`](../../../mars/zstd/lib/common/threading.c)|C 实现：worker|`errno.h`、`3844`、`process.h`、`stdlib.h`|—|
|3844|[`mars/zstd/lib/common/threading.h`](../../../mars/zstd/lib/common/threading.h)|头文件：ZSTD_pthread_t|`3833`、`pthread.h`、`windows.h`|`3841`、`3843`|
|3845|[`mars/zstd/lib/common/xxhash.c`](../../../mars/zstd/lib/common/xxhash.c)|C 实现：unalign|`intrinsics.h`、`3846`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`|`0012`、`3846`|
|3846|[`mars/zstd/lib/common/xxhash.h`](../../../mars/zstd/lib/common/xxhash.h)|头文件：XXH32_canonical_t|`3845`、`stddef.h`|`3845`、`3849`|
|3847|[`mars/zstd/lib/common/zstd_common.c`](../../../mars/zstd/lib/common/zstd_common.c)|C 实现：ZSTD_versionNumber|`3836`、`3849`、`stdlib.h`、`string.h`|—|
|3848|[`mars/zstd/lib/common/zstd_errors.h`](../../../mars/zstd/lib/common/zstd_errors.h)|头文件：zstd_errors|`stddef.h`|`3836`|
|3849|[`mars/zstd/lib/common/zstd_internal.h`](../../../mars/zstd/lib/common/zstd_internal.h)|头文件：seqDef_s|`3830`、`3833`、`3836`、`3837`、`3839`、`3840`、`3846`、`3907`|`3841`、`3847`|

## mars/zstd/lib/compress · Zstandard 压缩工具链 / lib / 压缩

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3850|[`mars/zstd/lib/compress/fse_compress.c`](../../../mars/zstd/lib/compress/fse_compress.c)|C 实现：fseWkspMax_t|`bitstream.h`、`compiler.h`、`debug.h`、`error_private.h`、`fse.h`、`3852`、`mem.h`、`stdlib.h`、`string.h`|—|
|3851|[`mars/zstd/lib/compress/hist.c`](../../../mars/zstd/lib/compress/hist.c)|C 实现：HIST_isError|`debug.h`、`error_private.h`、`3852`、`mem.h`|—|
|3852|[`mars/zstd/lib/compress/hist.h`](../../../mars/zstd/lib/compress/hist.h)|头文件：hist|`stddef.h`|`3850`、`3851`、`3853`、`3854`、`3869`|
|3853|[`mars/zstd/lib/compress/huf_compress.c`](../../../mars/zstd/lib/compress/huf_compress.c)|C 实现：HUF_CElt_s|`bitstream.h`、`compiler.h`、`error_private.h`、`fse.h`、`huf.h`、`3852`、`stdio.h`、`string.h`|—|
|3854|[`mars/zstd/lib/compress/zstd_compress.c`](../../../mars/zstd/lib/compress/zstd_compress.c)|C 实现：ZSTD_CDict_s|`cpu.h`、`fse.h`、`huf.h`、`limits.h`、`3852`、`3855`、`3857`、`3859`、`3862`、`3864`、`3866`、`3868`、`3870`、`mem.h`、`string.h`|—|
|3855|[`mars/zstd/lib/compress/zstd_compress_internal.h`](../../../mars/zstd/lib/compress/zstd_compress_internal.h)|头文件：ZSTD_prefixDict_s|`3860`、`3872`、`zstd_internal.h`|`3854`、`3857`、`3861`、`3862`、`3863`、`3864`、`3865`、`3866`、`3868`、`3869`、`3870`、`3871`|
|3856|[`mars/zstd/lib/compress/zstd_compress_literals.c`](../../../mars/zstd/lib/compress/zstd_compress_literals.c)|C 实现：ZSTD_noCompressLiterals|`3857`|—|
|3857|[`mars/zstd/lib/compress/zstd_compress_literals.h`](../../../mars/zstd/lib/compress/zstd_compress_literals.h)|头文件：zstd_compress_literals|`3855`|`3854`、`3856`|
|3858|[`mars/zstd/lib/compress/zstd_compress_sequences.c`](../../../mars/zstd/lib/compress/zstd_compress_sequences.c)|C 实现：ZSTD_getFSEMaxSymbolValue|`3859`|—|
|3859|[`mars/zstd/lib/compress/zstd_compress_sequences.h`](../../../mars/zstd/lib/compress/zstd_compress_sequences.h)|头文件：zstd_compress_sequences|`fse.h`、`zstd_internal.h`|`3854`、`3858`|
|3860|[`mars/zstd/lib/compress/zstd_cwksp.h`](../../../mars/zstd/lib/compress/zstd_cwksp.h)|头文件：ZSTD_cwksp|`zstd_internal.h`|`3855`|
|3861|[`mars/zstd/lib/compress/zstd_double_fast.c`](../../../mars/zstd/lib/compress/zstd_double_fast.c)|C 实现：ZSTD_fillDoubleHashTable|`3855`、`3862`|—|
|3862|[`mars/zstd/lib/compress/zstd_double_fast.h`](../../../mars/zstd/lib/compress/zstd_double_fast.h)|头文件：zstd_double_fast|`3855`、`mem.h`|`3854`、`3861`、`3867`|
|3863|[`mars/zstd/lib/compress/zstd_fast.c`](../../../mars/zstd/lib/compress/zstd_fast.c)|C 实现：ZSTD_fillHashTable|`3855`、`3864`|—|
|3864|[`mars/zstd/lib/compress/zstd_fast.h`](../../../mars/zstd/lib/compress/zstd_fast.h)|头文件：zstd_fast|`3855`、`mem.h`|`3854`、`3863`、`3867`|
|3865|[`mars/zstd/lib/compress/zstd_lazy.c`](../../../mars/zstd/lib/compress/zstd_lazy.c)|C 实现：ZSTD_updateDUBT|`3855`、`3866`|—|
|3866|[`mars/zstd/lib/compress/zstd_lazy.h`](../../../mars/zstd/lib/compress/zstd_lazy.h)|头文件：zstd_lazy|`3855`|`3854`、`3865`|
|3867|[`mars/zstd/lib/compress/zstd_ldm.c`](../../../mars/zstd/lib/compress/zstd_ldm.c)|C 实现：ZSTD_ldm_adjustParameters|`debug.h`、`3862`、`3864`、`3868`|—|
|3868|[`mars/zstd/lib/compress/zstd_ldm.h`](../../../mars/zstd/lib/compress/zstd_ldm.h)|头文件：zstd_ldm|`3855`、`3907`|`3854`、`3867`、`3871`|
|3869|[`mars/zstd/lib/compress/zstd_opt.c`](../../../mars/zstd/lib/compress/zstd_opt.c)|C 实现：repcodes_s|`3852`、`3855`、`3870`|—|
|3870|[`mars/zstd/lib/compress/zstd_opt.h`](../../../mars/zstd/lib/compress/zstd_opt.h)|头文件：zstd_opt|`3855`|`3854`、`3869`|
|3871|[`mars/zstd/lib/compress/zstdmt_compress.c`](../../../mars/zstd/lib/compress/zstdmt_compress.c)|C 实现：buffer_s|`limits.h`、`3855`、`3868`、`3872`、`mem.h`、`pool.h`、`stdio.h`、`string.h`、`sys/times.h`、`threading.h`、`unistd.h`|—|
|3872|[`mars/zstd/lib/compress/zstdmt_compress.h`](../../../mars/zstd/lib/compress/zstdmt_compress.h)|头文件：zstdmt_compress|`3907`、`stddef.h`|`3855`、`3871`|

## mars/zstd/lib/decompress · Zstandard 压缩工具链 / lib / 解压

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3873|[`mars/zstd/lib/decompress/huf_decompress.c`](../../../mars/zstd/lib/decompress/huf_decompress.c)|C 实现：DTableDesc|`bitstream.h`、`compiler.h`、`error_private.h`、`fse.h`、`huf.h`、`string.h`|—|
|3874|[`mars/zstd/lib/decompress/zstd_ddict.c`](../../../mars/zstd/lib/decompress/zstd_ddict.c)|C 实现：ZSTD_DDict_s|`cpu.h`、`fse.h`、`huf.h`、`3875`、`3879`、`mem.h`、`string.h`、`zstd_legacy.h`|—|
|3875|[`mars/zstd/lib/decompress/zstd_ddict.h`](../../../mars/zstd/lib/decompress/zstd_ddict.h)|头文件：zstd_ddict|`3907`、`stddef.h`|`3874`、`3876`、`3877`|
|3876|[`mars/zstd/lib/decompress/zstd_decompress.c`](../../../mars/zstd/lib/decompress/zstd_decompress.c)|C 实现：ZSTD_sizeof_DCtx|`cpu.h`、`fse.h`、`huf.h`、`3875`、`3878`、`3879`、`mem.h`、`string.h`、`zstd_internal.h`、`zstd_legacy.h`|—|
|3877|[`mars/zstd/lib/decompress/zstd_decompress_block.c`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c)|C 实现：seq_t|`compiler.h`、`cpu.h`、`fse.h`、`huf.h`、`3875`、`3878`、`3879`、`mem.h`、`string.h`、`zstd_internal.h`|—|
|3878|[`mars/zstd/lib/decompress/zstd_decompress_block.h`](../../../mars/zstd/lib/decompress/zstd_decompress_block.h)|头文件：zstd_decompress_block|`3879`、`3907`、`stddef.h`、`zstd_internal.h`|`3876`、`3877`|
|3879|[`mars/zstd/lib/decompress/zstd_decompress_internal.h`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h)|头文件：ZSTD_seqSymbol_header|`mem.h`、`zstd_internal.h`|`3874`、`3876`、`3877`、`3878`|

## mars/zstd/lib/deprecated · Zstandard 压缩工具链 / lib / deprecated

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3880|[`mars/zstd/lib/deprecated/zbuff.h`](../../../mars/zstd/lib/deprecated/zbuff.h)|头文件：zbuff|`3907`、`stddef.h`|`3881`、`3882`、`3883`|
|3881|[`mars/zstd/lib/deprecated/zbuff_common.c`](../../../mars/zstd/lib/deprecated/zbuff_common.c)|C 实现：ZBUFF_isError|`error_private.h`、`3880`|—|
|3882|[`mars/zstd/lib/deprecated/zbuff_compress.c`](../../../mars/zstd/lib/deprecated/zbuff_compress.c)|C 实现：ZBUFF_createCCtx(void)|`3880`|—|
|3883|[`mars/zstd/lib/deprecated/zbuff_decompress.c`](../../../mars/zstd/lib/deprecated/zbuff_decompress.c)|C 实现：ZBUFF_createDCtx(void)|`3880`|—|

## mars/zstd/lib/dictBuilder · Zstandard 压缩工具链 / lib / dictBuilder

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3884|[`mars/zstd/lib/dictBuilder/cover.c`](../../../mars/zstd/lib/dictBuilder/cover.c)|C 实现：COVER_map_pair_t_s|`3885`、`3890`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zstd_internal.h`|—|
|3885|[`mars/zstd/lib/dictBuilder/cover.h`](../../../mars/zstd/lib/dictBuilder/cover.h)|头文件：COVER_best_s|`3890`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zstd_internal.h`|`3884`、`3888`|
|3886|[`mars/zstd/lib/dictBuilder/divsufsort.c`](../../../mars/zstd/lib/dictBuilder/divsufsort.c)|C 实现：_trbudget_t|`assert.h`、`3887`、`stdio.h`、`stdlib.h`|—|
|3887|[`mars/zstd/lib/dictBuilder/divsufsort.h`](../../../mars/zstd/lib/dictBuilder/divsufsort.h)|头文件：divsufsort|—|`3886`、`3889`|
|3888|[`mars/zstd/lib/dictBuilder/fastcover.c`](../../../mars/zstd/lib/dictBuilder/fastcover.c)|C 实现：FASTCOVER_accel_t|`3885`、`3890`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zstd_internal.h`|—|
|3889|[`mars/zstd/lib/dictBuilder/zdict.c`](../../../mars/zstd/lib/dictBuilder/zdict.c)|C 实现：dictItem|`fse.h`、`huf.h`、`3887`、`3890`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`xxhash.h`、`zstd_internal.h`|—|
|3890|[`mars/zstd/lib/dictBuilder/zdict.h`](../../../mars/zstd/lib/dictBuilder/zdict.h)|头文件：ZDICT_params_t|`stddef.h`|`3884`、`3885`、`3888`、`3889`|

## mars/zstd/lib/legacy · Zstandard 压缩工具链 / lib / legacy

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3891|[`mars/zstd/lib/legacy/zstd_legacy.h`](../../../mars/zstd/lib/legacy/zstd_legacy.h)|头文件：ZSTD_isLegacy|`error_private.h`、`3893`、`3895`、`3897`、`3899`、`3901`、`3903`、`3905`、`mem.h`、`zstd_internal.h`|—|
|3892|[`mars/zstd/lib/legacy/zstd_v01.c`](../../../mars/zstd/lib/legacy/zstd_v01.c)|C 实现：FSE_CStream_t|`error_private.h`、`immintrin.h`、`intrin.h`、`3893`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3893|[`mars/zstd/lib/legacy/zstd_v01.h`](../../../mars/zstd/lib/legacy/zstd_v01.h)|头文件：zstd_v01|`stddef.h`|`3891`、`3892`|
|3894|[`mars/zstd/lib/legacy/zstd_v02.c`](../../../mars/zstd/lib/legacy/zstd_v02.c)|C 实现：unalign|`error_private.h`、`immintrin.h`、`intrin.h`、`3895`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3895|[`mars/zstd/lib/legacy/zstd_v02.h`](../../../mars/zstd/lib/legacy/zstd_v02.h)|头文件：zstd_v02|`stddef.h`|`3891`、`3894`|
|3896|[`mars/zstd/lib/legacy/zstd_v03.c`](../../../mars/zstd/lib/legacy/zstd_v03.c)|C 实现：unalign|`error_private.h`、`immintrin.h`、`intrin.h`、`3897`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3897|[`mars/zstd/lib/legacy/zstd_v03.h`](../../../mars/zstd/lib/legacy/zstd_v03.h)|头文件：zstd_v03|`stddef.h`|`3891`、`3896`|
|3898|[`mars/zstd/lib/legacy/zstd_v04.c`](../../../mars/zstd/lib/legacy/zstd_v04.c)|C 实现：unalign|`debug.h`、`error_private.h`、`intrin.h`、`3899`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3899|[`mars/zstd/lib/legacy/zstd_v04.h`](../../../mars/zstd/lib/legacy/zstd_v04.h)|头文件：zstd_v04|`stddef.h`|`3891`、`3898`|
|3900|[`mars/zstd/lib/legacy/zstd_v05.c`](../../../mars/zstd/lib/legacy/zstd_v05.c)|C 实现：unalign|`error_private.h`、`intrin.h`、`3901`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3901|[`mars/zstd/lib/legacy/zstd_v05.h`](../../../mars/zstd/lib/legacy/zstd_v05.h)|头文件：ZSTDv05_parameters|`mem.h`、`stddef.h`|`3891`、`3900`|
|3902|[`mars/zstd/lib/legacy/zstd_v06.c`](../../../mars/zstd/lib/legacy/zstd_v06.c)|C 实现：unalign|`error_private.h`、`immintrin.h`、`intrin.h`、`3903`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`|—|
|3903|[`mars/zstd/lib/legacy/zstd_v06.h`](../../../mars/zstd/lib/legacy/zstd_v06.h)|头文件：ZSTDv06_frameParams_s|`stddef.h`|`3891`、`3902`|
|3904|[`mars/zstd/lib/legacy/zstd_v07.c`](../../../mars/zstd/lib/legacy/zstd_v07.c)|C 实现：ZSTDv07_customMem|`error_private.h`、`immintrin.h`、`intrin.h`、`3905`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`、`xxhash.h`|—|
|3905|[`mars/zstd/lib/legacy/zstd_v07.h`](../../../mars/zstd/lib/legacy/zstd_v07.h)|头文件：ZSTDv07_frameParams|`stddef.h`|`3891`、`3904`|

## mars/zstd/lib · Zstandard 压缩工具链 / lib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3906|[`mars/zstd/lib/libzstd.pc.in`](../../../mars/zstd/lib/libzstd.pc.in)|工程文件：libzstd.pc|—|—|
|3907|[`mars/zstd/lib/zstd.h`](../../../mars/zstd/lib/zstd.h)|头文件：ZSTD_bounds|`limits.h`、`stddef.h`|`3524`、`3574`、`3683`、`3745`、`3747`、`3776`、`3777`、`3778`、`3779`、`3780`、`3781`、`3783`、`3784`、`3816`、`3817`、`3818`、`3819`、`3820`、`3821`、`3822`、`3823`、`3824`、`3825`、`3828`、`3842`、`3849`、`3868`、`3872`、`3875`、`3878`、`3880`、`3913`、`3914`、`3919`、`3920`、`3933`、`3942`、`3943`、`3945`、`3946`、`3949`、`3950`、`3958`、`3960`、`3961`、`3963`、`3966`、`3967`、`3968`、`3992`、`3993`、`3995`、`3996`、`4002`、`4006`、`4012`、`4015`、`4018`、`4019`、`4028`、`4035`|

## mars/zstd/programs · Zstandard 压缩工具链 / 命令行工具

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3908|[`mars/zstd/programs/.gitignore`](../../../mars/zstd/programs/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3909|[`mars/zstd/programs/BUCK`](../../../mars/zstd/programs/BUCK)|工程文件：BUCK|—|—|
|3910|[`mars/zstd/programs/README.md`](../../../mars/zstd/programs/README.md)|说明文档：README|`3812`|—|
|3911|[`mars/zstd/programs/benchfn.c`](../../../mars/zstd/programs/benchfn.c)|C 实现：BMK_timedFnState_s|`assert.h`、`3912`、`3923`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3912|[`mars/zstd/programs/benchfn.h`](../../../mars/zstd/programs/benchfn.h)|头文件：BMK_runTime_t|`stddef.h`|`3911`、`3913`|
|3913|[`mars/zstd/programs/benchzstd.c`](../../../mars/zstd/programs/benchzstd.c)|C 实现：blockParam_t|`assert.h`、`errno.h`、`3907`、`3912`、`3914`、`3916`、`3921`、`3923`、`3925`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`xxhash.h`、`zstd_errors.h`|—|
|3914|[`mars/zstd/programs/benchzstd.h`](../../../mars/zstd/programs/benchzstd.h)|头文件：BMK_benchResult_t|`3907`、`stddef.h`|`3913`、`3933`|
|3915|[`mars/zstd/programs/datagen.c`](../../../mars/zstd/programs/datagen.c)|C 实现：RDG_rand|`3916`、`3921`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3916|[`mars/zstd/programs/datagen.h`](../../../mars/zstd/programs/datagen.h)|头文件：datagen|`stddef.h`|`3913`、`3915`|
|3917|[`mars/zstd/programs/dibio.c`](../../../mars/zstd/programs/dibio.c)|C 实现：fileStats|`assert.h`、`errno.h`、`error_private.h`、`3918`、`3921`、`3923`、`3925`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3918|[`mars/zstd/programs/dibio.h`](../../../mars/zstd/programs/dibio.h)|头文件：dibio|`zdict.h`|`3917`、`3933`|
|3919|[`mars/zstd/programs/fileio.c`](../../../mars/zstd/programs/fileio.c)|C 实现：FIO_display_prefs_s|`assert.h`、`errno.h`、`execinfo.h`、`io.h`、`limits.h`、`lz4.h`、`lz4frame.h`、`lzma.h`、`3907`、`3920`、`3921`、`3923`、`3925`、`mem.h`、`signal.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/stat.h`、`windows.h`、`zlib.h`、`zstd_errors.h`|—|
|3920|[`mars/zstd/programs/fileio.h`](../../../mars/zstd/programs/fileio.h)|头文件：fileio|`3907`|`3919`、`3933`|
|3921|[`mars/zstd/programs/platform.h`](../../../mars/zstd/programs/platform.h)|头文件：IS_CONSOLE|`fcntl.h`、`io.h`、`stdio.h`、`unistd.h`、`windows.h`、`winioctl.h`|`3913`、`3915`、`3917`、`3919`、`3925`、`3933`|
|3922|[`mars/zstd/programs/timefn.c`](../../../mars/zstd/programs/timefn.c)|C 实现：UTIL_getTime|`3923`、`stdio.h`、`stdlib.h`|—|
|3923|[`mars/zstd/programs/timefn.h`](../../../mars/zstd/programs/timefn.h)|头文件：timefn|`Windows.h`、`mach/mach_time.h`、`stdint.h`、`time.h`|`3911`、`3913`、`3917`、`3919`、`3922`|
|3924|[`mars/zstd/programs/util.c`](../../../mars/zstd/programs/util.c)|C 实现：UTIL_fileExist|`assert.h`、`direct.h`、`errno.h`、`3925`、`sys/param.h`、`sys/sysctl.h`、`windows.h`|—|
|3925|[`mars/zstd/programs/util.h`](../../../mars/zstd/programs/util.h)|头文件：UTIL_realloc(void* ptr, size_t size)|`dirent.h`、`fcntl.h`、`io.h`、`3921`、`mem.h`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/resource.h`、`sys/stat.h`、`sys/types.h`、`sys/utime.h`、`time.h`、`unistd.h`、`utime.h`、`windows.h`|`3913`、`3917`、`3919`、`3924`、`3933`|

## mars/zstd/programs/windres · Zstandard 压缩工具链 / 命令行工具 / windres

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3926|[`mars/zstd/programs/windres/generate_res.bat`](../../../mars/zstd/programs/windres/generate_res.bat)|批处理：generate_res|—|—|
|3927|[`mars/zstd/programs/windres/verrsrc.h`](../../../mars/zstd/programs/windres/verrsrc.h)|头文件：verrsrc|—|—|
|3928|[`mars/zstd/programs/windres/zstd.rc`](../../../mars/zstd/programs/windres/zstd.rc)|工程文件：zstd|—|—|
|3929|[`mars/zstd/programs/windres/zstd32.res`](../../../mars/zstd/programs/windres/zstd32.res)|工程文件：zstd32|—|—|
|3930|[`mars/zstd/programs/windres/zstd64.res`](../../../mars/zstd/programs/windres/zstd64.res)|工程文件：zstd64|—|—|

## mars/zstd/programs · Zstandard 压缩工具链 / 命令行工具

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3931|[`mars/zstd/programs/zstd.1`](../../../mars/zstd/programs/zstd.1)|工程文件：zstd|—|—|
|3932|[`mars/zstd/programs/zstd.1.md`](../../../mars/zstd/programs/zstd.1.md)|说明文档：zstd.1|—|—|
|3933|[`mars/zstd/programs/zstdcli.c`](../../../mars/zstd/programs/zstdcli.c)|C 实现：usage|`errno.h`、`3907`、`3914`、`3918`、`3920`、`3921`、`3925`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3934|[`mars/zstd/programs/zstdgrep`](../../../mars/zstd/programs/zstdgrep)|工程文件：zstdgrep|—|—|
|3935|[`mars/zstd/programs/zstdgrep.1`](../../../mars/zstd/programs/zstdgrep.1)|工程文件：zstdgrep|—|—|
|3936|[`mars/zstd/programs/zstdgrep.1.md`](../../../mars/zstd/programs/zstdgrep.1.md)|说明文档：zstdgrep.1|—|—|
|3937|[`mars/zstd/programs/zstdless`](../../../mars/zstd/programs/zstdless)|工程文件：zstdless|—|—|
|3938|[`mars/zstd/programs/zstdless.1`](../../../mars/zstd/programs/zstdless.1)|工程文件：zstdless|—|—|
|3939|[`mars/zstd/programs/zstdless.1.md`](../../../mars/zstd/programs/zstdless.1.md)|说明文档：zstdless.1|—|—|

## mars/zstd/tests · Zstandard 压缩工具链 / 测试用例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3940|[`mars/zstd/tests/.gitignore`](../../../mars/zstd/tests/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3941|[`mars/zstd/tests/README.md`](../../../mars/zstd/tests/README.md)|说明文档：README|—|—|
|3942|[`mars/zstd/tests/bigdict.c`](../../../mars/zstd/tests/bigdict.c)|C 实现：compress|`assert.h`、`datagen.h`、`3907`、`mem.h`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`|—|
|3943|[`mars/zstd/tests/checkTag.c`](../../../mars/zstd/tests/checkTag.c)|C 实现：validate|`3907`、`stdio.h`、`string.h`|—|
|3944|[`mars/zstd/tests/datagencli.c`](../../../mars/zstd/tests/datagencli.c)|C 实现：usage|`datagen.h`、`stdio.h`、`util.h`|—|
|3945|[`mars/zstd/tests/decodecorpus.c`](../../../mars/zstd/tests/decodecorpus.c)|C 实现：frameHeader_t|`limits.h`、`3907`、`math.h`、`mem.h`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zdict.h`、`zstd_compress.c`、`zstd_internal.h`|—|
|3946|[`mars/zstd/tests/fullbench.c`](../../../mars/zstd/tests/fullbench.c)|C 实现：BMK_findMaxMem|`assert.h`、`benchfn.h`、`benchzstd.h`、`datagen.h`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`timefn.h`、`util.h`、`zstd_internal.h`|—|

## mars/zstd/tests/fuzz · Zstandard 压缩工具链 / 测试用例 / fuzz

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3947|[`mars/zstd/tests/fuzz/.gitignore`](../../../mars/zstd/tests/fuzz/.gitignore)|工程文件：忽略本地构建输出|—|—|
|3948|[`mars/zstd/tests/fuzz/README.md`](../../../mars/zstd/tests/fuzz/README.md)|说明文档：Fuzzing|—|—|
|3949|[`mars/zstd/tests/fuzz/block_decompress.c`](../../../mars/zstd/tests/fuzz/block_decompress.c)|C 实现：LLVMFuzzerTestOneInput|`3907`、`3958`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3950|[`mars/zstd/tests/fuzz/block_round_trip.c`](../../../mars/zstd/tests/fuzz/block_round_trip.c)|C 实现：roundTripTest|`3907`、`3957`、`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3951|[`mars/zstd/tests/fuzz/dictionary_decompress.c`](../../../mars/zstd/tests/fuzz/dictionary_decompress.c)|C 实现：LLVMFuzzerTestOneInput|`3957`、`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3952|[`mars/zstd/tests/fuzz/dictionary_loader.c`](../../../mars/zstd/tests/fuzz/dictionary_loader.c)|C 实现：compress|`3957`、`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3953|[`mars/zstd/tests/fuzz/dictionary_round_trip.c`](../../../mars/zstd/tests/fuzz/dictionary_round_trip.c)|C 实现：roundTripTest|`3957`、`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3954|[`mars/zstd/tests/fuzz/fuzz.h`](../../../mars/zstd/tests/fuzz/fuzz.h)|头文件：fuzz|`stddef.h`、`stdint.h`|`3958`、`3959`|
|3955|[`mars/zstd/tests/fuzz/fuzz.py`](../../../mars/zstd/tests/fuzz/fuzz.py)|Python 脚本：InputType|`argparse`、`contextlib`、`os`、`re`、`shlex`、`shutil`、`subprocess`、`sys`、`tempfile`|—|
|3956|[`mars/zstd/tests/fuzz/fuzz_data_producer.c`](../../../mars/zstd/tests/fuzz/fuzz_data_producer.c)|C 实现：FUZZ_dataProducer_s|`3957`|—|
|3957|[`mars/zstd/tests/fuzz/fuzz_data_producer.h`](../../../mars/zstd/tests/fuzz/fuzz_data_producer.h)|头文件：fuzz_data_producer|`3958`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`|`3950`、`3951`、`3952`、`3953`、`3956`、`3960`、`3961`、`3962`、`3963`、`3964`、`3967`|
|3958|[`mars/zstd/tests/fuzz/fuzz_helpers.h`](../../../mars/zstd/tests/fuzz/fuzz_helpers.h)|头文件：fuzz_helpers|`debug.h`、`3907`、`3954`、`stdint.h`、`stdio.h`、`stdlib.h`、`xxhash.h`|`3949`、`3950`、`3951`、`3952`、`3953`、`3957`、`3959`、`3960`、`3961`、`3962`、`3963`、`3964`、`3965`、`3966`|
|3959|[`mars/zstd/tests/fuzz/regression_driver.c`](../../../mars/zstd/tests/fuzz/regression_driver.c)|C 实现：main|`3954`、`3958`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`util.h`|—|
|3960|[`mars/zstd/tests/fuzz/simple_compress.c`](../../../mars/zstd/tests/fuzz/simple_compress.c)|C 实现：LLVMFuzzerTestOneInput|`3907`、`3957`、`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3961|[`mars/zstd/tests/fuzz/simple_decompress.c`](../../../mars/zstd/tests/fuzz/simple_decompress.c)|C 实现：LLVMFuzzerTestOneInput|`3907`、`3957`、`3958`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3962|[`mars/zstd/tests/fuzz/simple_round_trip.c`](../../../mars/zstd/tests/fuzz/simple_round_trip.c)|C 实现：roundTripTest|`3957`、`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3963|[`mars/zstd/tests/fuzz/stream_decompress.c`](../../../mars/zstd/tests/fuzz/stream_decompress.c)|C 实现：makeOutBuffer|`3907`、`3957`、`3958`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3964|[`mars/zstd/tests/fuzz/stream_round_trip.c`](../../../mars/zstd/tests/fuzz/stream_round_trip.c)|C 实现：makeOutBuffer|`3957`、`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`|—|
|3965|[`mars/zstd/tests/fuzz/zstd_frame_info.c`](../../../mars/zstd/tests/fuzz/zstd_frame_info.c)|C 实现：LLVMFuzzerTestOneInput|`3958`、`3967`、`stddef.h`、`stdio.h`、`stdlib.h`|—|
|3966|[`mars/zstd/tests/fuzz/zstd_helpers.c`](../../../mars/zstd/tests/fuzz/zstd_helpers.c)|C 实现：set|`3907`、`3958`、`3967`、`string.h`、`zdict.h`|—|
|3967|[`mars/zstd/tests/fuzz/zstd_helpers.h`](../../../mars/zstd/tests/fuzz/zstd_helpers.h)|头文件：FUZZ_dict_t|`3907`、`3957`、`stdint.h`|`3950`、`3951`、`3952`、`3953`、`3960`、`3962`、`3964`、`3965`、`3966`|

## mars/zstd/tests · Zstandard 压缩工具链 / 测试用例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3968|[`mars/zstd/tests/fuzzer.c`](../../../mars/zstd/tests/fuzzer.c)|C 实现：mallocCounter_t|`assert.h`、`datagen.h`、`fse.h`、`malloc/malloc.h`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zdict.h`、`zstd_errors.h`、`zstdmt_compress.h`|—|

## mars/zstd/tests/golden-compression · Zstandard 压缩工具链 / 测试用例 / golden-compression

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3969|[`mars/zstd/tests/golden-compression/huffman-compressed-larger`](../../../mars/zstd/tests/golden-compression/huffman-compressed-larger)|工程文件：huffman-compressed-larger|—|—|

## mars/zstd/tests/gzip · Zstandard 压缩工具链 / 测试用例 / gzip

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3970|[`mars/zstd/tests/gzip/gzip-env.sh`](../../../mars/zstd/tests/gzip/gzip-env.sh)|Shell 脚本：gzip-env|—|—|
|3971|[`mars/zstd/tests/gzip/helin-segv.sh`](../../../mars/zstd/tests/gzip/helin-segv.sh)|Shell 脚本：helin-segv|—|—|
|3972|[`mars/zstd/tests/gzip/help-version.sh`](../../../mars/zstd/tests/gzip/help-version.sh)|Shell 脚本：help-version|—|—|
|3973|[`mars/zstd/tests/gzip/hufts-segv.gz`](../../../mars/zstd/tests/gzip/hufts-segv.gz)|工程文件：hufts-segv|—|—|
|3974|[`mars/zstd/tests/gzip/hufts.sh`](../../../mars/zstd/tests/gzip/hufts.sh)|Shell 脚本：hufts|—|—|
|3975|[`mars/zstd/tests/gzip/init.cfg`](../../../mars/zstd/tests/gzip/init.cfg)|规则配置：init|—|—|
|3976|[`mars/zstd/tests/gzip/init.sh`](../../../mars/zstd/tests/gzip/init.sh)|Shell 脚本：init|—|—|
|3977|[`mars/zstd/tests/gzip/keep.sh`](../../../mars/zstd/tests/gzip/keep.sh)|Shell 脚本：keep|—|—|
|3978|[`mars/zstd/tests/gzip/list.sh`](../../../mars/zstd/tests/gzip/list.sh)|Shell 脚本：list|—|—|
|3979|[`mars/zstd/tests/gzip/memcpy-abuse.sh`](../../../mars/zstd/tests/gzip/memcpy-abuse.sh)|Shell 脚本：memcpy-abuse|—|—|
|3980|[`mars/zstd/tests/gzip/mixed.sh`](../../../mars/zstd/tests/gzip/mixed.sh)|Shell 脚本：mixed|—|—|
|3981|[`mars/zstd/tests/gzip/null-suffix-clobber.sh`](../../../mars/zstd/tests/gzip/null-suffix-clobber.sh)|Shell 脚本：null-suffix-clobber|—|—|
|3982|[`mars/zstd/tests/gzip/stdin.sh`](../../../mars/zstd/tests/gzip/stdin.sh)|Shell 脚本：stdin|—|—|
|3983|[`mars/zstd/tests/gzip/test-driver.sh`](../../../mars/zstd/tests/gzip/test-driver.sh)|Shell 脚本：test-driver|—|—|
|3984|[`mars/zstd/tests/gzip/trailing-nul.sh`](../../../mars/zstd/tests/gzip/trailing-nul.sh)|Shell 脚本：trailing-nul|—|—|
|3985|[`mars/zstd/tests/gzip/unpack-invalid.sh`](../../../mars/zstd/tests/gzip/unpack-invalid.sh)|Shell 脚本：unpack-invalid|—|—|
|3986|[`mars/zstd/tests/gzip/z-suffix.sh`](../../../mars/zstd/tests/gzip/z-suffix.sh)|Shell 脚本：z-suffix|—|—|
|3987|[`mars/zstd/tests/gzip/zdiff.sh`](../../../mars/zstd/tests/gzip/zdiff.sh)|Shell 脚本：zdiff|—|—|
|3988|[`mars/zstd/tests/gzip/zgrep-context.sh`](../../../mars/zstd/tests/gzip/zgrep-context.sh)|Shell 脚本：zgrep-context|—|—|
|3989|[`mars/zstd/tests/gzip/zgrep-f.sh`](../../../mars/zstd/tests/gzip/zgrep-f.sh)|Shell 脚本：zgrep-f|—|—|
|3990|[`mars/zstd/tests/gzip/zgrep-signal.sh`](../../../mars/zstd/tests/gzip/zgrep-signal.sh)|Shell 脚本：zgrep-signal|—|—|
|3991|[`mars/zstd/tests/gzip/znew-k.sh`](../../../mars/zstd/tests/gzip/znew-k.sh)|Shell 脚本：znew-k|—|—|

## mars/zstd/tests · Zstandard 压缩工具链 / 测试用例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|3992|[`mars/zstd/tests/invalidDictionaries.c`](../../../mars/zstd/tests/invalidDictionaries.c)|C 实现：dictionary_s|`3907`、`stddef.h`|—|
|3993|[`mars/zstd/tests/legacy.c`](../../../mars/zstd/tests/legacy.c)|C 实现：testSimpleAPI|`3907`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`zstd_errors.h`|—|
|3994|[`mars/zstd/tests/libzstd_partial_builds.sh`](../../../mars/zstd/tests/libzstd_partial_builds.sh)|Shell 脚本：libzstd_partial_builds|—|—|
|3995|[`mars/zstd/tests/longmatch.c`](../../../mars/zstd/tests/longmatch.c)|C 实现：compress|`3907`、`mem.h`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`|—|
|3996|[`mars/zstd/tests/paramgrill.c`](../../../mars/zstd/tests/paramgrill.c)|C 实现：paramValues_t|`assert.h`、`benchfn.h`、`benchzstd.h`、`datagen.h`、`3907`、`math.h`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zstd_errors.h`、`zstd_internal.h`|—|
|3997|[`mars/zstd/tests/playTests.sh`](../../../mars/zstd/tests/playTests.sh)|Shell 脚本：playTests|—|—|
|3998|[`mars/zstd/tests/poolTests.c`](../../../mars/zstd/tests/poolTests.c)|C 实现：data|`pool.h`、`stddef.h`、`stdio.h`、`threading.h`、`timefn.h`、`util.h`|—|
|3999|[`mars/zstd/tests/rateLimiter.py`](../../../mars/zstd/tests/rateLimiter.py)|Python 脚本：rateLimiter|`sys`、`time`|—|

## mars/zstd/tests/regression · Zstandard 压缩工具链 / 测试用例 / regression

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4000|[`mars/zstd/tests/regression/.gitignore`](../../../mars/zstd/tests/regression/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4001|[`mars/zstd/tests/regression/config.c`](../../../mars/zstd/tests/regression/config.c)|C 实现：config_skip_data|`4002`、`4005`|—|
|4002|[`mars/zstd/tests/regression/config.h`](../../../mars/zstd/tests/regression/config.h)|头文件：param_value_t|`3907`、`4004`、`stddef.h`|`4001`、`4007`、`4011`|
|4003|[`mars/zstd/tests/regression/data.c`](../../../mars/zstd/tests/regression/data.c)|C 实现：curl_data_t|`assert.h`、`curl/curl.h`、`errno.h`、`4004`、`mem.h`、`stdio.h`、`string.h`、`sys/stat.h`、`util.h`、`xxhash.h`|—|
|4004|[`mars/zstd/tests/regression/data.h`](../../../mars/zstd/tests/regression/data.h)|头文件：data_resource_t|`stddef.h`、`stdint.h`|`4002`、`4003`、`4007`、`4011`|
|4005|[`mars/zstd/tests/regression/levels.h`](../../../mars/zstd/tests/regression/levels.h)|头文件：levels|—|`4001`|
|4006|[`mars/zstd/tests/regression/method.c`](../../../mars/zstd/tests/regression/method.c)|C 实现：buffer_state_t|`3907`、`4007`、`stdio.h`、`stdlib.h`|—|
|4007|[`mars/zstd/tests/regression/method.h`](../../../mars/zstd/tests/regression/method.h)|头文件：method_state_t|`4002`、`4004`、`4009`、`stddef.h`|`4006`、`4011`|
|4008|[`mars/zstd/tests/regression/result.c`](../../../mars/zstd/tests/regression/result.c)|C 实现：result_get_error_string(result_t result)|`4009`|—|
|4009|[`mars/zstd/tests/regression/result.h`](../../../mars/zstd/tests/regression/result.h)|头文件：result_data_t|`stddef.h`|`4007`、`4008`|
|4010|[`mars/zstd/tests/regression/results.csv`](../../../mars/zstd/tests/regression/results.csv)|工程文件：results|—|—|
|4011|[`mars/zstd/tests/regression/test.c`](../../../mars/zstd/tests/regression/test.c)|C 实现：option_extra|`assert.h`、`getopt.h`、`4002`、`4004`、`4007`、`stdio.h`、`string.h`|—|

## mars/zstd/tests · Zstandard 压缩工具链 / 测试用例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4012|[`mars/zstd/tests/roundTripCrash.c`](../../../mars/zstd/tests/roundTripCrash.c)|C 实现：crash|`3907`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/stat.h`、`sys/types.h`、`xxhash.h`|—|
|4013|[`mars/zstd/tests/seqgen.c`](../../../mars/zstd/tests/seqgen.c)|C 实现：SEQ_randByte|`4014`、`mem.h`、`string.h`|—|
|4014|[`mars/zstd/tests/seqgen.h`](../../../mars/zstd/tests/seqgen.h)|头文件：SEQ_stream|`stddef.h`、`xxhash.h`|`4013`、`4019`|
|4015|[`mars/zstd/tests/symbols.c`](../../../mars/zstd/tests/symbols.c)|C 实现：main|`3907`、`stdio.h`、`zbuff.h`、`zdict.h`、`zstd_errors.h`|—|
|4016|[`mars/zstd/tests/test-zstd-speed.py`](../../../mars/zstd/tests/test-zstd-speed.py)|Python 脚本：hashfile|`argparse`、`hashlib`、`os`、`platform`、`string`、`subprocess`、`time`、`traceback`|—|
|4017|[`mars/zstd/tests/test-zstd-versions.py`](../../../mars/zstd/tests/test-zstd-versions.py)|Python 脚本：execute|`filecmp`、`glob`、`hashlib`、`os`、`shutil`、`subprocess`、`sys`|—|
|4018|[`mars/zstd/tests/zbufftest.c`](../../../mars/zstd/tests/zbufftest.c)|C 实现：FUZ_rand|`datagen.h`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zbuff.h`|—|
|4019|[`mars/zstd/tests/zstreamtest.c`](../../../mars/zstd/tests/zstreamtest.c)|C 实现：buffer_t|`assert.h`、`datagen.h`、`3907`、`4014`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zdict.h`、`zstd_errors.h`、`zstdmt_compress.h`|—|

## mars/zstd/zlibWrapper · Zstandard 压缩工具链 / zlibWrapper

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4020|[`mars/zstd/zlibWrapper/.gitignore`](../../../mars/zstd/zlibWrapper/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4021|[`mars/zstd/zlibWrapper/BUCK`](../../../mars/zstd/zlibWrapper/BUCK)|工程文件：BUCK|—|—|
|4022|[`mars/zstd/zlibWrapper/README.md`](../../../mars/zstd/zlibWrapper/README.md)|说明文档：README|`4023`|—|

## mars/zstd/zlibWrapper/examples · Zstandard 压缩工具链 / zlibWrapper / 使用示例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4023|[`mars/zstd/zlibWrapper/examples/example.c`](../../../mars/zstd/zlibWrapper/examples/example.c)|C 实现：myfree|`stdio.h`、`stdlib.h`、`string.h`、`zstd_zlibwrapper.h`|`4022`|
|4024|[`mars/zstd/zlibWrapper/examples/example_original.c`](../../../mars/zstd/zlibWrapper/examples/example_original.c)|C 实现：myfree|`stdio.h`、`stdlib.h`、`string.h`、`zlib.h`|—|
|4025|[`mars/zstd/zlibWrapper/examples/fitblk.c`](../../../mars/zstd/zlibWrapper/examples/fitblk.c)|C 实现：quit|`assert.h`、`stdio.h`、`stdlib.h`、`zstd_zlibwrapper.h`|—|
|4026|[`mars/zstd/zlibWrapper/examples/fitblk_original.c`](../../../mars/zstd/zlibWrapper/examples/fitblk_original.c)|C 实现：quit|`assert.h`、`stdio.h`、`stdlib.h`、`zlib.h`|—|
|4027|[`mars/zstd/zlibWrapper/examples/minigzip.c`](../../../mars/zstd/zlibWrapper/examples/minigzip.c)|C 实现：gzFile_s|`fcntl.h`、`io.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/mman.h`、`sys/stat.h`、`sys/types.h`、`unistd.h`、`unix.h`、`windows.h`、`zstd_zlibwrapper.h`|—|
|4028|[`mars/zstd/zlibWrapper/examples/zwrapbench.c`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c)|C 实现：blockParam_t|`ctype.h`、`datagen.h`、`errno.h`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`timefn.h`、`util.h`、`xxhash.h`、`zstd_zlibwrapper.h`|—|

## mars/zstd/zlibWrapper · Zstandard 压缩工具链 / zlibWrapper

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4029|[`mars/zstd/zlibWrapper/gzclose.c`](../../../mars/zstd/zlibWrapper/gzclose.c)|C 实现：gzclose|`4031`|—|
|4030|[`mars/zstd/zlibWrapper/gzcompatibility.h`](../../../mars/zstd/zlibWrapper/gzcompatibility.h)|头文件：gzFile_s|`stddef.h`|`4031`|
|4031|[`mars/zstd/zlibWrapper/gzguts.h`](../../../mars/zstd/zlibWrapper/gzguts.h)|头文件：gz_state|`errno.h`、`fcntl.h`、`io.h`、`limits.h`、`4030`、`4036`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`unistd.h`、`windows.h`|`4029`、`4032`、`4033`、`4034`|
|4032|[`mars/zstd/zlibWrapper/gzlib.c`](../../../mars/zstd/zlibWrapper/gzlib.c)|C 实现：gz_reset|`4031`|—|
|4033|[`mars/zstd/zlibWrapper/gzread.c`](../../../mars/zstd/zlibWrapper/gzread.c)|C 实现：gz_load|`BaseTsd.h`、`4031`|—|
|4034|[`mars/zstd/zlibWrapper/gzwrite.c`](../../../mars/zstd/zlibWrapper/gzwrite.c)|C 实现：gz_init|`assert.h`、`4031`、`stdarg.h`|—|
|4035|[`mars/zstd/zlibWrapper/zstd_zlibwrapper.c`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c)|C 实现：ZWRAP_CCtx|`3907`、`4036`、`stdarg.h`、`stdio.h`、`stdlib.h`、`zlib.h`、`zstd_internal.h`|—|
|4036|[`mars/zstd/zlibWrapper/zstd_zlibwrapper.h`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.h)|头文件：zstd_zlibwrapper|`zlib.h`|`4031`、`4035`|
