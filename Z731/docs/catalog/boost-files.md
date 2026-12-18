# boost · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](boost-types.md)

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0038|[`mars/boost/CMakeLists.txt`](../../../mars/boost/CMakeLists.txt)|CMake 目标与源文件装配|—|`0013`、`4209`|

## mars/boost/accumulators · Boost 模板与平台实现 / accumulators

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0039|[`mars/boost/accumulators/accumulators_fwd.hpp`](../../../mars/boost/accumulators/accumulators_fwd.hpp)|模板头：ignore_variable|`0048`、`0187`、`0802`、`1500`、`1863`、`1870`、`1977`、`1983`、`1984`、`1987`、`2576`、`2656`|`0044`|

## mars/boost/accumulators/numeric/detail · Boost 模板与平台实现 / accumulators / numeric / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0040|[`mars/boost/accumulators/numeric/detail/function1.hpp`](../../../mars/boost/accumulators/numeric/detail/function1.hpp)|模板头：function1|`0186`、`0801`、`2521`、`2615`|`0044`|
|0041|[`mars/boost/accumulators/numeric/detail/function2.hpp`](../../../mars/boost/accumulators/numeric/detail/function2.hpp)|模板头：function2|`0042`|`0044`|
|0042|[`mars/boost/accumulators/numeric/detail/function_n.hpp`](../../../mars/boost/accumulators/numeric/detail/function_n.hpp)|模板头：function_name|`0801`、`1659`、`1870`、`1883`、`1962`、`1976`、`1984`、`1986`、`1995`、`1996`、`1997`、`1998`、`2001`、`2002`、`2521`、`2615`|`0041`|
|0043|[`mars/boost/accumulators/numeric/detail/pod_singleton.hpp`](../../../mars/boost/accumulators/numeric/detail/pod_singleton.hpp)|模板头：pod_singleton|—|`0044`|

## mars/boost/accumulators/numeric · Boost 模板与平台实现 / accumulators / numeric

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0044|[`mars/boost/accumulators/numeric/functional.hpp`](../../../mars/boost/accumulators/numeric/functional.hpp)|模板头：unary_function|`functional`、`limits`、`0039`、`0040`、`0041`、`0043`、`0045`、`0046`、`0047`、`0048`、`0800`、`1475`、`2337`、`2525`、`2582`、`2585`、`2588`、`2611`、`2641`、`2656`|`3469`|

## mars/boost/accumulators/numeric/functional · Boost 模板与平台实现 / accumulators / numeric / functional

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0045|[`mars/boost/accumulators/numeric/functional/complex.hpp`](../../../mars/boost/accumulators/numeric/functional/complex.hpp)|模板头：one_complex|`complex`、`0048`、`1552`、`2599`、`2633`、`2656`|`0044`|
|0046|[`mars/boost/accumulators/numeric/functional/valarray.hpp`](../../../mars/boost/accumulators/numeric/functional/valarray.hpp)|模板头：make_valarray|`functional`、`0048`、`0086`、`0800`、`0806`、`1549`、`2599`、`2600`、`2611`、`2635`、`2656`、`valarray`|`0044`|
|0047|[`mars/boost/accumulators/numeric/functional/vector.hpp`](../../../mars/boost/accumulators/numeric/functional/vector.hpp)|模板头：make_vector|`functional`、`0048`、`0086`、`0800`、`1549`、`2599`、`2600`、`2611`、`2636`、`2656`、`vector`|`0044`|

## mars/boost/accumulators/numeric · Boost 模板与平台实现 / accumulators / numeric

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0048|[`mars/boost/accumulators/numeric/functional_fwd.hpp`](../../../mars/boost/accumulators/numeric/functional_fwd.hpp)|模板头：tag|`1475`、`1555`、`2576`、`2599`、`2656`|`0039`、`0044`、`0045`、`0046`、`0047`|

## mars/boost/algorithm · Boost 模板与平台实现 / algorithm

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0049|[`mars/boost/algorithm/all_of.hpp`](../../../mars/boost/algorithm/all_of.hpp)|模板头：all_of|`algorithm`、`2131`、`2176`|—|
|0050|[`mars/boost/algorithm/any_of.hpp`](../../../mars/boost/algorithm/any_of.hpp)|模板头：any_of|`algorithm`、`2131`、`2176`|—|
|0051|[`mars/boost/algorithm/copy_if.hpp`](../../../mars/boost/algorithm/copy_if.hpp)|模板头：copy_if|`algorithm`、`2131`、`2176`|—|
|0052|[`mars/boost/algorithm/copy_n.hpp`](../../../mars/boost/algorithm/copy_n.hpp)|模板头：copy_n|`algorithm`|—|
|0053|[`mars/boost/algorithm/find_if_not.hpp`](../../../mars/boost/algorithm/find_if_not.hpp)|模板头：find_if_not|`algorithm`、`2131`、`2176`|—|
|0054|[`mars/boost/algorithm/iota.hpp`](../../../mars/boost/algorithm/iota.hpp)|模板头：iota|`2131`、`2176`、`numeric`|—|
|0055|[`mars/boost/algorithm/is_partitioned.hpp`](../../../mars/boost/algorithm/is_partitioned.hpp)|模板头：is_partitioned|`algorithm`、`2131`、`2176`|—|
|0056|[`mars/boost/algorithm/is_permutation.hpp`](../../../mars/boost/algorithm/is_permutation.hpp)|模板头：value_predicate|`algorithm`、`functional`、`iterator`、`2131`、`2176`、`2599`、`2656`、`utility`|—|
|0057|[`mars/boost/algorithm/is_sorted.hpp`](../../../mars/boost/algorithm/is_sorted.hpp)|模板头：is_sorted_until|`algorithm`、`functional`、`iterator`、`1474`、`2131`、`2176`、`2599`、`2656`|—|
|0058|[`mars/boost/algorithm/none_of.hpp`](../../../mars/boost/algorithm/none_of.hpp)|模板头：none_of|`algorithm`、`2131`、`2176`|—|
|0059|[`mars/boost/algorithm/one_of.hpp`](../../../mars/boost/algorithm/one_of.hpp)|模板头：one_of|`algorithm`、`boost/algorithm/cxx11/none_of.hpp`、`2131`、`2176`|—|
|0060|[`mars/boost/algorithm/partition_copy.hpp`](../../../mars/boost/algorithm/partition_copy.hpp)|模板头：partition_copy|`algorithm`、`2131`、`2176`、`utility`|—|
|0061|[`mars/boost/algorithm/partition_point.hpp`](../../../mars/boost/algorithm/partition_point.hpp)|模板头：partition_point|`algorithm`、`2131`、`2176`|—|

## mars/boost/algorithm/string · Boost 模板与平台实现 / algorithm / string

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0062|[`mars/boost/algorithm/string/classification.hpp`](../../../mars/boost/algorithm/string/classification.hpp)|模板头：is_classified|`algorithm`、`locale`、`0067`、`0075`、`2129`、`2204`|`0077`|
|0063|[`mars/boost/algorithm/string/compare.hpp`](../../../mars/boost/algorithm/string/compare.hpp)|模板头：is_equal|`locale`、`0065`|`0073`、`0076`|
|0064|[`mars/boost/algorithm/string/concept.hpp`](../../../mars/boost/algorithm/string/concept.hpp)|模板头：FinderConcept|`0186`、`2131`、`2176`、`2183`|`0074`|
|0065|[`mars/boost/algorithm/string/config.hpp`](../../../mars/boost/algorithm/string/config.hpp)|模板头：config|`0187`、`0476`|`0063`、`0067`、`0068`、`0069`、`0070`、`0071`、`0072`、`0073`、`0074`、`0075`、`0076`、`0077`|
|0066|[`mars/boost/algorithm/string/constants.hpp`](../../../mars/boost/algorithm/string/constants.hpp)|模板头：constants|—|`0069`、`0073`|

## mars/boost/algorithm/string/detail · Boost 模板与平台实现 / algorithm / string / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0067|[`mars/boost/algorithm/string/detail/classification.hpp`](../../../mars/boost/algorithm/string/detail/classification.hpp)|模板头：is_classifiedF|`algorithm`、`functional`、`locale`、`0065`、`0075`、`2131`、`2176`、`2611`|`0062`|
|0068|[`mars/boost/algorithm/string/detail/find_iterator.hpp`](../../../mars/boost/algorithm/string/detail/find_iterator.hpp)|模板头：find_iterator_base|`0065`、`0501`、`0632`、`0634`、`2183`|`0072`|
|0069|[`mars/boost/algorithm/string/detail/finder.hpp`](../../../mars/boost/algorithm/string/detail/finder.hpp)|模板头：first_finderF|`0065`、`0066`、`0453`、`2129`、`2131`、`2175`、`2176`、`2183`|`0073`|
|0070|[`mars/boost/algorithm/string/detail/trim.hpp`](../../../mars/boost/algorithm/string/detail/trim.hpp)|模板头：trim_end_iter_select|`0065`、`0453`|`0077`|
|0071|[`mars/boost/algorithm/string/detail/util.hpp`](../../../mars/boost/algorithm/string/detail/util.hpp)|模板头：empty_container|`functional`、`0065`、`2183`|`0074`|

## mars/boost/algorithm/string · Boost 模板与平台实现 / algorithm / string

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0072|[`mars/boost/algorithm/string/find_iterator.hpp`](../../../mars/boost/algorithm/string/find_iterator.hpp)|模板头：find_iterator|`0065`、`0068`、`0632`、`0634`、`2129`、`2131`、`2176`、`2181`、`2183`|`0074`|
|0073|[`mars/boost/algorithm/string/finder.hpp`](../../../mars/boost/algorithm/string/finder.hpp)|模板头：first_finder|`0063`、`0065`、`0066`、`0069`、`2131`、`2136`、`2176`、`2181`、`2183`|`0076`|
|0074|[`mars/boost/algorithm/string/iter_find.hpp`](../../../mars/boost/algorithm/string/iter_find.hpp)|模板头：iter_find|`algorithm`、`iterator`、`0064`、`0065`、`0071`、`0072`、`0638`、`2129`、`2131`、`2176`、`2181`、`2183`、`2204`|`0076`|
|0075|[`mars/boost/algorithm/string/predicate_facade.hpp`](../../../mars/boost/algorithm/string/predicate_facade.hpp)|模板头：predicate_facade|`0065`|`0062`、`0067`|
|0076|[`mars/boost/algorithm/string/split.hpp`](../../../mars/boost/algorithm/string/split.hpp)|模板头：split|`0063`、`0065`、`0073`、`0074`|`0751`|
|0077|[`mars/boost/algorithm/string/trim.hpp`](../../../mars/boost/algorithm/string/trim.hpp)|模板头：trim_left_copy_if|`locale`、`0062`、`0065`、`0070`、`2129`、`2131`、`2136`、`2176`、`2183`|`0751`|

## mars/boost/align · Boost 模板与平台实现 / align

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0078|[`mars/boost/align/align.hpp`](../../../mars/boost/align/align.hpp)|模板头：align|`0080`、`0081`、`0187`|`2265`|

## mars/boost/align/detail · Boost 模板与平台实现 / align / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0079|[`mars/boost/align/detail/address.hpp`](../../../mars/boost/align/detail/address.hpp)|模板头：address|`cstddef`、`0378`|`0080`|
|0080|[`mars/boost/align/detail/align.hpp`](../../../mars/boost/align/detail/align.hpp)|模板头：align(std::size_t alignment, std::size_t size, void*& ptr, std::size_t& space)|`cstddef`、`0079`、`0082`、`0086`|`0078`|
|0081|[`mars/boost/align/detail/align_cxx11.hpp`](../../../mars/boost/align/detail/align_cxx11.hpp)|模板头：align_cxx11|`memory`|`0078`|
|0082|[`mars/boost/align/detail/is_alignment.hpp`](../../../mars/boost/align/detail/is_alignment.hpp)|模板头：BOOST_NOEXCEPT|`cstddef`、`0187`|`0080`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0083|[`mars/boost/aligned_storage.hpp`](../../../mars/boost/aligned_storage.hpp)|模板头：aligned_storage|`2528`|`2237`、`2690`|
|0084|[`mars/boost/any.hpp`](../../../mars/boost/any.hpp)|模板头：any|`algorithm`、`0187`、`1475`、`2337`、`2507`、`2514`、`2525`、`2536`、`2576`、`2597`、`2599`、`2612`、`2615`、`2656`|`2773`、`2810`|
|0085|[`mars/boost/array.hpp`](../../../mars/boost/array.hpp)|模板头：array|`algorithm`、`cstddef`、`0086`、`0187`、`0453`、`0476`、`0529`、`2338`、`2507`、`stdexcept`|`0641`、`0642`、`2140`|
|0086|[`mars/boost/assert.hpp`](../../../mars/boost/assert.hpp)|模板头：assert|`assert.h`、`0187`、`0379`|`0046`、`0047`、`0080`、`0085`、`0091`、`0092`、`0159`、`0162`、`0263`、`0290`、`0293`、`0315`、`0316`、`0318`、`0320`、`0321`、`0343`、`0347`、`0350`、`0352`、`0353`、`0355`、`0356`、`0358`、`0359`、`0360`、`0361`、`0362`、`0363`、`0364`、`0365`、`0368`、`0375`、`0454`、`0490`、`0497`、`0499`、`0517`、`0524`、`0566`、`0604`、`0605`、`0650`、`0721`、`0722`、`0725`、`0726`、`0736`、`0745`、`0746`、`0749`、`0750`、`0753`、`0759`、`0760`、`0785`、`0792`、`1691`、`2024`、`2032`、`2040`、`2041`、`2073`、`2112`、`2113`、`2118`、`2119`、`2120`、`2121`、`2124`、`2125`、`2126`、`2140`、`2161`、`2162`、`2179`、`2183`、`2188`、`2191`、`2200`、`2202`、`2214`、`2223`、`2224`、`2225`、`2227`、`2228`、`2237`、`2254`、`2259`、`2273`、`2281`、`2299`、`2316`、`2323`、`2324`、`2325`、`2332`、`2333`、`2334`、`2335`、`2343`、`2348`、`2383`、`2398`、`2432`、`2441`、`2445`、`2448`、`2451`、`2462`、`2463`、`2464`、`2466`、`2467`、`2468`、`2469`、`2470`、`2482`、`2494`、`2495`、`2499`、`2501`、`2503`、`2504`、`2508`、`2509`、`2664`、`2673`、`2677`、`2940`|
|0087|[`mars/boost/atomic.hpp`](../../../mars/boost/atomic.hpp)|模板头：atomic|`0088`|`0750`、`2360`、`2409`、`2410`、`2465`、`2482`|

## mars/boost/atomic · Boost 模板与平台实现 / atomic

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0088|[`mars/boost/atomic/atomic.hpp`](../../../mars/boost/atomic/atomic.hpp)|模板头：atomic|`0089`、`0090`、`0092`、`0110`、`0132`|`0087`|
|0089|[`mars/boost/atomic/atomic_flag.hpp`](../../../mars/boost/atomic/atomic_flag.hpp)|模板头：atomic_flag|`0090`、`0091`、`0110`|`0088`|
|0090|[`mars/boost/atomic/capabilities.hpp`](../../../mars/boost/atomic/capabilities.hpp)|模板头：capabilities|`0105`、`0106`、`0130`|`0088`、`0089`、`0114`、`0116`、`0117`、`0118`、`0119`、`0120`、`0121`、`0122`、`0123`、`0124`、`0125`、`0127`、`0128`、`0132`、`0650`|

## mars/boost/atomic/detail · Boost 模板与平台实现 / atomic / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0091|[`mars/boost/atomic/detail/atomic_flag.hpp`](../../../mars/boost/atomic/detail/atomic_flag.hpp)|模板头：atomic_flag|`0086`、`0105`、`0112`、`0771`|`0089`|
|0092|[`mars/boost/atomic/detail/atomic_template.hpp`](../../../mars/boost/atomic/detail/atomic_template.hpp)|模板头：classify|`cstddef`、`0086`、`0093`、`0105`、`0111`、`0378`、`2588`、`2601`|`0088`|
|0093|[`mars/boost/atomic/detail/bitwise_cast.hpp`](../../../mars/boost/atomic/detail/bitwise_cast.hpp)|模板头：BOOST_NOEXCEPT|`cstring`、`0105`|`0092`|
|0094|[`mars/boost/atomic/detail/caps_gcc_alpha.hpp`](../../../mars/boost/atomic/detail/caps_gcc_alpha.hpp)|模板头：caps_gcc_alpha|`0105`|—|
|0095|[`mars/boost/atomic/detail/caps_gcc_arm.hpp`](../../../mars/boost/atomic/detail/caps_gcc_arm.hpp)|模板头：caps_gcc_arm|`0105`|—|
|0096|[`mars/boost/atomic/detail/caps_gcc_atomic.hpp`](../../../mars/boost/atomic/detail/caps_gcc_atomic.hpp)|模板头：caps_gcc_atomic|`0105`、`0106`|—|
|0097|[`mars/boost/atomic/detail/caps_gcc_ppc.hpp`](../../../mars/boost/atomic/detail/caps_gcc_ppc.hpp)|模板头：caps_gcc_ppc|`0105`|—|
|0098|[`mars/boost/atomic/detail/caps_gcc_sparc.hpp`](../../../mars/boost/atomic/detail/caps_gcc_sparc.hpp)|模板头：caps_gcc_sparc|`0105`|—|
|0099|[`mars/boost/atomic/detail/caps_gcc_sync.hpp`](../../../mars/boost/atomic/detail/caps_gcc_sync.hpp)|模板头：caps_gcc_sync|`0105`|—|
|0100|[`mars/boost/atomic/detail/caps_gcc_x86.hpp`](../../../mars/boost/atomic/detail/caps_gcc_x86.hpp)|模板头：caps_gcc_x86|`0105`|—|
|0101|[`mars/boost/atomic/detail/caps_linux_arm.hpp`](../../../mars/boost/atomic/detail/caps_linux_arm.hpp)|模板头：caps_linux_arm|`0105`|—|
|0102|[`mars/boost/atomic/detail/caps_msvc_arm.hpp`](../../../mars/boost/atomic/detail/caps_msvc_arm.hpp)|模板头：caps_msvc_arm|`0105`|—|
|0103|[`mars/boost/atomic/detail/caps_msvc_x86.hpp`](../../../mars/boost/atomic/detail/caps_msvc_x86.hpp)|模板头：caps_msvc_x86|`0105`|—|
|0104|[`mars/boost/atomic/detail/caps_windows.hpp`](../../../mars/boost/atomic/detail/caps_windows.hpp)|模板头：caps_windows|`0105`|—|
|0105|[`mars/boost/atomic/detail/config.hpp`](../../../mars/boost/atomic/detail/config.hpp)|模板头：config|`0187`|`0090`、`0091`、`0092`、`0093`、`0094`、`0095`、`0096`、`0097`、`0098`、`0099`、`0100`、`0101`、`0102`、`0103`、`0104`、`0106`、`0107`、`0108`、`0109`、`0111`、`0112`、`0113`、`0114`、`0115`、`0116`、`0117`、`0118`、`0119`、`0120`、`0121`、`0122`、`0123`、`0124`、`0125`、`0126`、`0127`、`0128`、`0129`、`0130`、`0131`|
|0106|[`mars/boost/atomic/detail/int_sizes.hpp`](../../../mars/boost/atomic/detail/int_sizes.hpp)|模板头：int_sizes|`limits.h`、`0105`、`0378`、`wchar.h`|`0090`、`0096`、`0118`|
|0107|[`mars/boost/atomic/detail/interlocked.hpp`](../../../mars/boost/atomic/detail/interlocked.hpp)|模板头：interlocked|`intrin.h`、`0105`、`windows.h`|`0125`、`0127`、`0128`|
|0108|[`mars/boost/atomic/detail/link.hpp`](../../../mars/boost/atomic/detail/link.hpp)|模板头：link|`0105`、`0194`|`0109`|
|0109|[`mars/boost/atomic/detail/lockpool.hpp`](../../../mars/boost/atomic/detail/lockpool.hpp)|模板头：lockpool|`0105`、`0108`|`0114`、`0650`|
|0110|[`mars/boost/atomic/detail/operations.hpp`](../../../mars/boost/atomic/detail/operations.hpp)|模板头：operations|`0112`、`0114`|`0088`、`0089`、`0132`|
|0111|[`mars/boost/atomic/detail/operations_fwd.hpp`](../../../mars/boost/atomic/detail/operations_fwd.hpp)|模板头：operations_fwd|`cstddef`、`0105`|`0092`、`0112`、`0114`、`0116`、`0117`、`0118`、`0119`、`0120`、`0121`、`0122`、`0124`、`0125`、`0127`、`0128`|
|0112|[`mars/boost/atomic/detail/operations_lockfree.hpp`](../../../mars/boost/atomic/detail/operations_lockfree.hpp)|模板头：operations_lockfree|`0105`、`0111`、`0130`|`0091`、`0110`、`0650`|
|0113|[`mars/boost/atomic/detail/ops_cas_based.hpp`](../../../mars/boost/atomic/detail/ops_cas_based.hpp)|模板头：cas_based_exchange|`0105`、`0131`、`0771`|`0118`、`0120`、`0122`、`0124`、`0127`|
|0114|[`mars/boost/atomic/detail/ops_emulated.hpp`](../../../mars/boost/atomic/detail/ops_emulated.hpp)|模板头：emulated_operations|`cstddef`、`0090`、`0105`、`0109`、`0111`、`0131`、`0771`|`0110`|
|0115|[`mars/boost/atomic/detail/ops_extending_cas_based.hpp`](../../../mars/boost/atomic/detail/ops_extending_cas_based.hpp)|模板头：extending_cas_based_operations|`cstddef`、`0105`、`0131`、`0771`|`0117`、`0118`、`0120`、`0121`、`0124`、`0127`、`0128`|
|0116|[`mars/boost/atomic/detail/ops_gcc_alpha.hpp`](../../../mars/boost/atomic/detail/ops_gcc_alpha.hpp)|模板头：gcc_alpha_operations_base|`0090`、`0105`、`0111`、`0131`、`0771`|—|
|0117|[`mars/boost/atomic/detail/ops_gcc_arm.hpp`](../../../mars/boost/atomic/detail/ops_gcc_arm.hpp)|模板头：gcc_arm_operations_base|`0090`、`0105`、`0111`、`0115`、`0131`、`0378`、`0771`|—|
|0118|[`mars/boost/atomic/detail/ops_gcc_atomic.hpp`](../../../mars/boost/atomic/detail/ops_gcc_atomic.hpp)|模板头：gcc_atomic_operations|`0090`、`0105`、`0106`、`0111`、`0113`、`0115`、`0123`、`0131`、`0771`|—|
|0119|[`mars/boost/atomic/detail/ops_gcc_ppc.hpp`](../../../mars/boost/atomic/detail/ops_gcc_ppc.hpp)|模板头：gcc_ppc_operations_base|`0090`、`0105`、`0111`、`0131`、`0771`|—|
|0120|[`mars/boost/atomic/detail/ops_gcc_sparc.hpp`](../../../mars/boost/atomic/detail/ops_gcc_sparc.hpp)|模板头：gcc_sparc_cas_base|`0090`、`0105`、`0111`、`0113`、`0115`、`0131`、`0771`|—|
|0121|[`mars/boost/atomic/detail/ops_gcc_sync.hpp`](../../../mars/boost/atomic/detail/ops_gcc_sync.hpp)|模板头：gcc_sync_operations_base|`0090`、`0105`、`0111`、`0115`、`0131`、`0771`|—|
|0122|[`mars/boost/atomic/detail/ops_gcc_x86.hpp`](../../../mars/boost/atomic/detail/ops_gcc_x86.hpp)|模板头：gcc_x86_operations_base|`0090`、`0105`、`0111`、`0113`、`0123`、`0131`、`0771`|—|
|0123|[`mars/boost/atomic/detail/ops_gcc_x86_dcas.hpp`](../../../mars/boost/atomic/detail/ops_gcc_x86_dcas.hpp)|模板头：gcc_dcas_x86_64|`0090`、`0105`、`0131`、`0378`、`0771`|`0118`、`0122`|
|0124|[`mars/boost/atomic/detail/ops_linux_arm.hpp`](../../../mars/boost/atomic/detail/ops_linux_arm.hpp)|模板头：linux_arm_cas_base|`0090`、`0105`、`0111`、`0113`、`0115`、`0131`、`0771`|—|
|0125|[`mars/boost/atomic/detail/ops_msvc_arm.hpp`](../../../mars/boost/atomic/detail/ops_msvc_arm.hpp)|模板头：msvc_arm_operations_base|`intrin.h`、`0090`、`0105`、`0107`、`0111`、`0126`、`0131`、`0771`、`2607`|—|
|0126|[`mars/boost/atomic/detail/ops_msvc_common.hpp`](../../../mars/boost/atomic/detail/ops_msvc_common.hpp)|模板头：ops_msvc_common|`0105`|`0125`、`0127`、`0128`|
|0127|[`mars/boost/atomic/detail/ops_msvc_x86.hpp`](../../../mars/boost/atomic/detail/ops_msvc_x86.hpp)|模板头：msvc_x86_operations_base|`0090`、`0105`、`0107`、`0111`、`0113`、`0115`、`0126`、`0131`、`0378`、`0771`、`2607`|—|
|0128|[`mars/boost/atomic/detail/ops_windows.hpp`](../../../mars/boost/atomic/detail/ops_windows.hpp)|模板头：windows_operations_base|`0090`、`0105`、`0107`、`0111`、`0115`、`0126`、`0131`、`0771`、`2607`|—|
|0129|[`mars/boost/atomic/detail/pause.hpp`](../../../mars/boost/atomic/detail/pause.hpp)|模板头：BOOST_NOEXCEPT|`0105`|`0650`|
|0130|[`mars/boost/atomic/detail/platform.hpp`](../../../mars/boost/atomic/detail/platform.hpp)|模板头：platform|`0105`|`0090`、`0112`|
|0131|[`mars/boost/atomic/detail/storage_type.hpp`](../../../mars/boost/atomic/detail/storage_type.hpp)|模板头：buffer_storage|`cstddef`、`cstring`、`0105`、`0378`|`0113`、`0114`、`0115`、`0116`、`0117`、`0118`、`0119`、`0120`、`0121`、`0122`、`0123`、`0124`、`0125`、`0127`、`0128`|

## mars/boost/atomic · Boost 模板与平台实现 / atomic

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0132|[`mars/boost/atomic/fences.hpp`](../../../mars/boost/atomic/fences.hpp)|模板头：BOOST_NOEXCEPT|`0090`、`0110`、`0771`|`0088`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0133|[`mars/boost/bind.hpp`](../../../mars/boost/bind.hpp)|模板头：bind|`0135`|`0035`、`2257`、`2398`、`2432`、`2464`、`2465`、`2499`、`2712`、`2794`、`2808`、`2809`、`2869`、`2873`、`2877`、`2879`、`2887`、`3399`、`3405`、`3408`、`3438`、`3440`、`3448`、`3452`、`3454`、`3456`、`3458`、`3462`、`3465`、`3467`、`3469`、`3481`、`3485`、`3566`、`4252`|

## mars/boost/bind · Boost 模板与平台实现 / bind

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0134|[`mars/boost/bind/arg.hpp`](../../../mars/boost/bind/arg.hpp)|模板头：arg|`0187`、`0624`、`2337`|`0135`、`0144`、`0145`|
|0135|[`mars/boost/bind/bind.hpp`](../../../mars/boost/bind/bind.hpp)|模板头：result_traits|`0134`、`0136`、`0137`、`0138`、`0139`、`0144`、`0145`、`0187`、`0332`、`0335`、`0476`、`0624`、`0770`、`2215`、`2513`、`2693`、`utility`|`0133`|
|0136|[`mars/boost/bind/bind_cc.hpp`](../../../mars/boost/bind/bind_cc.hpp)|模板头：BOOST_BIND|—|`0135`|
|0137|[`mars/boost/bind/bind_mf2_cc.hpp`](../../../mars/boost/bind/bind_mf2_cc.hpp)|模板头：BOOST_BIND|—|`0135`|
|0138|[`mars/boost/bind/bind_mf_cc.hpp`](../../../mars/boost/bind/bind_mf_cc.hpp)|模板头：BOOST_BIND|—|`0135`|
|0139|[`mars/boost/bind/bind_template.hpp`](../../../mars/boost/bind/bind_template.hpp)|模板头：operator()|—|`0135`|
|0140|[`mars/boost/bind/mem_fn.hpp`](../../../mars/boost/bind/mem_fn.hpp)|模板头：mf|`0141`、`0142`、`0143`、`0187`、`0476`、`0530`|`0770`|
|0141|[`mars/boost/bind/mem_fn_cc.hpp`](../../../mars/boost/bind/mem_fn_cc.hpp)|模板头：mem_fn_cc|—|`0140`|
|0142|[`mars/boost/bind/mem_fn_template.hpp`](../../../mars/boost/bind/mem_fn_template.hpp)|模板头：mem_fn_template|—|`0140`|
|0143|[`mars/boost/bind/mem_fn_vw.hpp`](../../../mars/boost/bind/mem_fn_vw.hpp)|模板头：mem_fn_vw|—|`0140`|
|0144|[`mars/boost/bind/placeholders.hpp`](../../../mars/boost/bind/placeholders.hpp)|模板头：_1|`0134`、`0187`|`0135`|
|0145|[`mars/boost/bind/storage.hpp`](../../../mars/boost/bind/storage.hpp)|模板头：storage1|`0134`、`0187`|`0135`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0146|[`mars/boost/blank.hpp`](../../../mars/boost/blank.hpp)|模板头：blank|`iosfwd`、`0147`、`0460`、`1446`、`2582`、`2594`、`2602`|`2690`|
|0147|[`mars/boost/blank_fwd.hpp`](../../../mars/boost/blank_fwd.hpp)|模板头：blank_fwd|—|`0146`、`2691`|
|0148|[`mars/boost/boost.vcxproj.filters`](../../../mars/boost/boost.vcxproj.filters)|工程文件：boost.vcxproj|—|—|
|0149|[`mars/boost/boost_stdexcept`](../../../mars/boost/boost_stdexcept)|工程文件：boost_stdexcept|—|`0258`|
|0150|[`mars/boost/call_traits.hpp`](../../../mars/boost/call_traits.hpp)|模板头：call_traits|`0187`、`0446`|`2214`、`2681`|
|0151|[`mars/boost/cerrno.hpp`](../../../mars/boost/cerrno.hpp)|模板头：cerrno|`cerrno`|`2341`、`2343`|
|0152|[`mars/boost/checked_delete.hpp`](../../../mars/boost/checked_delete.hpp)|模板头：checked_delete|`0330`|`2223`、`2285`、`2307`、`2332`、`2333`、`2334`、`2335`、`2649`|

## mars/boost/chrono · Boost 模板与平台实现 / chrono

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0153|[`mars/boost/chrono/ceil.hpp`](../../../mars/boost/chrono/ceil.hpp)|模板头：ceil|`0172`|`2398`、`2461`、`2462`、`2463`、`2467`、`2468`、`2469`、`2492`、`2493`、`2494`、`2495`、`2501`|
|0154|[`mars/boost/chrono/chrono.hpp`](../../../mars/boost/chrono/chrono.hpp)|模板头：chrono|`0172`、`0174`、`0176`|`0157`、`2443`、`2449`、`2450`、`2454`、`2457`、`2459`|
|0155|[`mars/boost/chrono/clock_string.hpp`](../../../mars/boost/chrono/clock_string.hpp)|模板头：clock_string|`string`|`0173`、`0174`、`0175`|
|0156|[`mars/boost/chrono/config.hpp`](../../../mars/boost/chrono/config.hpp)|模板头：config|`0187`、`0194`、`1732`、`time.h`|`0159`、`0160`、`0162`、`0163`、`0164`、`0165`、`0167`、`0168`、`0169`、`0170`、`0172`、`0173`、`0174`、`0175`|

## mars/boost/chrono/detail/inlined · Boost 模板与平台实现 / chrono / 内部实现 / inlined

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0157|[`mars/boost/chrono/detail/inlined/chrono.hpp`](../../../mars/boost/chrono/detail/inlined/chrono.hpp)|模板头：chrono|`0154`、`0158`、`0161`、`0166`、`0171`、`2344`、`2507`、`2692`|`0174`|

## mars/boost/chrono/detail/inlined/mac · Boost 模板与平台实现 / chrono / 内部实现 / inlined / mac

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0158|[`mars/boost/chrono/detail/inlined/mac/chrono.hpp`](../../../mars/boost/chrono/detail/inlined/mac/chrono.hpp)|模板头：system_clock::now|`mach/mach_time.h`、`sys/time.h`|`0157`|
|0159|[`mars/boost/chrono/detail/inlined/mac/process_cpu_clocks.hpp`](../../../mars/boost/chrono/detail/inlined/mac/process_cpu_clocks.hpp)|模板头：tick_factor|`0086`、`0156`、`0173`、`sys/time.h`、`sys/times.h`、`unistd.h`|`0164`|
|0160|[`mars/boost/chrono/detail/inlined/mac/thread_clock.hpp`](../../../mars/boost/chrono/detail/inlined/mac/thread_clock.hpp)|模板头：thread_clock::now|`cassert`、`mach/thread_act.h`、`0156`、`0175`、`pthread.h`|`0165`|

## mars/boost/chrono/detail/inlined/posix · Boost 模板与平台实现 / chrono / 内部实现 / inlined / posix

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0161|[`mars/boost/chrono/detail/inlined/posix/chrono.hpp`](../../../mars/boost/chrono/detail/inlined/posix/chrono.hpp)|模板头：system_clock::now|`time.h`|`0157`|
|0162|[`mars/boost/chrono/detail/inlined/posix/process_cpu_clocks.hpp`](../../../mars/boost/chrono/detail/inlined/posix/process_cpu_clocks.hpp)|模板头：tick_factor|`0086`、`0156`、`0173`、`sys/times.h`、`time.h`、`unistd.h`|`0164`|
|0163|[`mars/boost/chrono/detail/inlined/posix/thread_clock.hpp`](../../../mars/boost/chrono/detail/inlined/posix/thread_clock.hpp)|模板头：thread_clock::now|`cassert`、`0156`、`0175`、`pthread.h`、`sys/times.h`、`unistd.h`|`0165`|

## mars/boost/chrono/detail/inlined · Boost 模板与平台实现 / chrono / 内部实现 / inlined

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0164|[`mars/boost/chrono/detail/inlined/process_cpu_clocks.hpp`](../../../mars/boost/chrono/detail/inlined/process_cpu_clocks.hpp)|模板头：process_cpu_clocks|`0156`、`0159`、`0162`、`0167`、`0173`、`2344`、`2507`、`2692`|`0173`|
|0165|[`mars/boost/chrono/detail/inlined/thread_clock.hpp`](../../../mars/boost/chrono/detail/inlined/thread_clock.hpp)|模板头：thread_clock|`0156`、`0160`、`0163`、`0168`、`0171`、`0175`、`2344`、`2507`、`2692`|`0175`|

## mars/boost/chrono/detail/inlined/win · Boost 模板与平台实现 / chrono / 内部实现 / inlined / win

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0166|[`mars/boost/chrono/detail/inlined/win/chrono.hpp`](../../../mars/boost/chrono/detail/inlined/win/chrono.hpp)|模板头：double get_nanosecs_per_tic|`0465`、`0474`、`0475`|`0157`|
|0167|[`mars/boost/chrono/detail/inlined/win/process_cpu_clocks.hpp`](../../../mars/boost/chrono/detail/inlined/win/process_cpu_clocks.hpp)|模板头：process_real_cpu_clock::now|`cassert`、`0156`、`0173`、`0463`、`0465`、`0466`、`time.h`|`0164`|
|0168|[`mars/boost/chrono/detail/inlined/win/thread_clock.hpp`](../../../mars/boost/chrono/detail/inlined/win/thread_clock.hpp)|模板头：thread_clock::now|`cassert`、`0156`、`0175`、`0464`、`0465`、`0467`|`0165`|

## mars/boost/chrono/detail · Boost 模板与平台实现 / chrono / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0169|[`mars/boost/chrono/detail/is_evenly_divisible_by.hpp`](../../../mars/boost/chrono/detail/is_evenly_divisible_by.hpp)|模板头：is_evenly_divisible_by|`0156`、`1539`、`2210`|`0172`|
|0170|[`mars/boost/chrono/detail/static_assert.hpp`](../../../mars/boost/chrono/detail/static_assert.hpp)|模板头：static_assert|`0156`、`0806`、`1446`、`2337`|`0172`|
|0171|[`mars/boost/chrono/detail/system.hpp`](../../../mars/boost/chrono/detail/system.hpp)|模板头：system|`2343`、`2692`|`0157`、`0165`、`0173`、`0174`、`0175`|

## mars/boost/chrono · Boost 模板与平台实现 / chrono

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0172|[`mars/boost/chrono/duration.hpp`](../../../mars/boost/chrono/duration.hpp)|模板头：is_duration|`climits`、`limits`、`0156`、`0169`、`0170`、`0192`、`0193`、`0378`、`0476`、`0540`、`1539`、`2212`、`2530`、`2570`、`2578`、`2585`、`2604`、`2656`|`0153`、`0154`、`0173`、`0174`、`0175`、`0176`、`2348`、`2352`、`2353`、`2360`、`2362`、`2383`、`2417`、`2441`、`2448`、`2472`|
|0173|[`mars/boost/chrono/process_cpu_clocks.hpp`](../../../mars/boost/chrono/process_cpu_clocks.hpp)|模板头：process_times|`iostream`、`0155`、`0156`、`0164`、`0171`、`0172`、`0176`、`0192`、`0193`、`1688`、`2530`|`0159`、`0162`、`0164`、`0167`|
|0174|[`mars/boost/chrono/system_clocks.hpp`](../../../mars/boost/chrono/system_clocks.hpp)|模板头：clock_string<system_clock, CharT>|`ctime`、`0155`、`0156`、`0157`、`0171`、`0172`、`0176`、`0192`、`0193`|`0154`、`2352`、`2353`、`2362`、`2398`、`2417`、`2432`、`2461`、`2462`、`2463`、`2467`、`2468`、`2469`、`2470`、`2492`、`2493`、`2494`、`2495`、`2501`、`2502`|
|0175|[`mars/boost/chrono/thread_clock.hpp`](../../../mars/boost/chrono/thread_clock.hpp)|模板头：clock_string<thread_clock, CharT>|`0155`、`0156`、`0165`、`0171`、`0172`、`0176`、`0192`、`0193`|`0160`、`0163`、`0165`、`0168`|
|0176|[`mars/boost/chrono/time_point.hpp`](../../../mars/boost/chrono/time_point.hpp)|模板头：common_type<chrono::time_point<Clock, Duration1>, chrono::time_point<Clock, Duration2> >|`iostream`、`0172`、`0192`、`0193`|`0154`、`0173`、`0174`、`0175`、`2348`、`2352`、`2353`、`2360`、`2362`、`2383`、`2417`、`2441`、`2448`|

## mars/boost/concept · Boost 模板与平台实现 / concept

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0177|[`mars/boost/concept/assert.hpp`](../../../mars/boost/concept/assert.hpp)|模板头：assert|`0179`、`0182`、`0184`、`0187`、`0476`|`0185`、`0186`|

## mars/boost/concept/detail · Boost 模板与平台实现 / concept / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0178|[`mars/boost/concept/detail/backward_compatibility.hpp`](../../../mars/boost/concept/detail/backward_compatibility.hpp)|模板头：backward_compatibility|—|`0179`、`0182`、`0183`、`0184`、`0185`|
|0179|[`mars/boost/concept/detail/borland.hpp`](../../../mars/boost/concept/detail/borland.hpp)|模板头：require<void(*)(Model)>|`0178`、`1870`|`0177`|
|0180|[`mars/boost/concept/detail/concept_def.hpp`](../../../mars/boost/concept/detail/concept_def.hpp)|模板头：concept_def|`1870`、`1871`、`1993`、`1997`|`0186`、`0633`|
|0181|[`mars/boost/concept/detail/concept_undef.hpp`](../../../mars/boost/concept/detail/concept_undef.hpp)|模板头：concept_undef|—|`0186`、`0633`|
|0182|[`mars/boost/concept/detail/general.hpp`](../../../mars/boost/concept/detail/general.hpp)|模板头：instantiate|`0178`、`0183`、`0187`、`1475`、`1870`|`0177`|
|0183|[`mars/boost/concept/detail/has_constraints.hpp`](../../../mars/boost/concept/detail/has_constraints.hpp)|模板头：wrap_constraints|`0178`、`0476`、`1446`|`0182`、`0184`|
|0184|[`mars/boost/concept/detail/msvc.hpp`](../../../mars/boost/concept/detail/msvc.hpp)|模板头：check|`0178`、`0183`、`0187`、`1475`、`1870`|`0177`|

## mars/boost/concept · Boost 模板与平台实现 / concept

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0185|[`mars/boost/concept/usage.hpp`](../../../mars/boost/concept/usage.hpp)|模板头：usage_requirements|`0177`、`0178`、`0476`|`0186`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0186|[`mars/boost/concept_check.hpp`](../../../mars/boost/concept_check.hpp)|模板头：Integer<char>|`iterator`、`0177`、`0180`、`0181`、`0185`、`0476`、`0806`、`1446`、`2533`、`2599`、`2605`、`utility`|`0040`、`0064`、`0633`、`2064`、`2065`、`2066`、`2067`、`2068`、`2069`、`2071`、`2072`、`2073`、`2074`、`2075`、`2076`、`2077`、`2078`、`2079`、`2080`、`2081`、`2082`、`2083`、`2084`、`2085`、`2086`、`2087`、`2088`、`2089`、`2090`、`2091`、`2092`、`2093`、`2094`、`2095`、`2096`、`2097`、`2098`、`2099`、`2100`、`2101`、`2102`、`2103`、`2104`、`2105`、`2106`、`2107`、`2108`、`2109`、`2110`、`2111`、`2112`、`2113`、`2114`、`2115`、`2116`、`2118`、`2123`、`2134`、`2162`、`2163`、`2443`、`2450`|
|0187|[`mars/boost/config.hpp`](../../../mars/boost/config.hpp)|模板头：config|`0244`、`0245`、`0246`、`0257`、`0258`|`0039`、`0065`、`0078`、`0082`、`0084`、`0085`、`0086`、`0105`、`0134`、`0135`、`0140`、`0144`、`0145`、`0150`、`0156`、`0177`、`0182`、`0184`、`0192`、`0194`、`0243`、`0260`、`0261`、`0262`、`0263`、`0264`、`0265`、`0266`、`0267`、`0269`、`0270`、`0272`、`0273`、`0274`、`0275`、`0276`、`0277`、`0278`、`0279`、`0280`、`0281`、`0282`、`0283`、`0284`、`0285`、`0286`、`0287`、`0289`、`0290`、`0293`、`0295`、`0296`、`0297`、`0298`、`0299`、`0300`、`0301`、`0302`、`0303`、`0304`、`0305`、`0306`、`0307`、`0308`、`0309`、`0310`、`0311`、`0312`、`0313`、`0315`、`0316`、`0318`、`0319`、`0320`、`0321`、`0322`、`0323`、`0324`、`0325`、`0326`、`0327`、`0328`、`0329`、`0331`、`0332`、`0333`、`0334`、`0335`、`0336`、`0337`、`0338`、`0339`、`0340`、`0341`、`0343`、`0344`、`0346`、`0347`、`0348`、`0349`、`0350`、`0351`、`0352`、`0353`、`0354`、`0355`、`0356`、`0357`、`0358`、`0359`、`0360`、`0361`、`0362`、`0363`、`0364`、`0365`、`0366`、`0368`、`0369`、`0370`、`0371`、`0372`、`0373`、`0374`、`0375`、`0376`、`0377`、`0378`、`0382`、`0383`、`0417`、`0419`、`0444`、`0446`、`0447`、`0449`、`0451`、`0452`、`0454`、`0457`、`0460`、`0461`、`0462`、`0469`、`0476`、`0481`、`0484`、`0485`、`0488`、`0493`、`0494`、`0496`、`0497`、`0498`、`0499`、`0505`、`0517`、`0518`、`0523`、`0524`、`0525`、`0526`、`0528`、`0529`、`0530`、`0533`、`0534`、`0535`、`0536`、`0539`、`0540`、`0541`、`0542`、`0545`、`0546`、`0547`、`0548`、`0549`、`0550`、`0551`、`0552`、`0553`、`0560`、`0562`、`0563`、`0567`、`0568`、`0569`、`0572`、`0573`、`0574`、`0578`、`0579`、`0580`、`0582`、`0583`、`0584`、`0585`、`0588`、`0589`、`0592`、`0594`、`0599`、`0602`、`0603`、`0604`、`0605`、`0606`、`0607`、`0609`、`0610`、`0613`、`0614`、`0615`、`0616`、`0619`、`0620`、`0621`、`0623`、`0626`、`0632`、`0633`、`0634`、`0639`、`0640`、`0641`、`0642`、`0643`、`0644`、`0645`、`0646`、`0647`、`0648`、`0649`、`0650`、`0720`、`0721`、`0733`、`0736`、`0743`、`0756`、`0758`、`0761`、`0765`、`0772`、`0773`、`0774`、`0775`、`0776`、`0778`、`0779`、`0780`、`0781`、`0782`、`0785`、`0786`、`0787`、`0788`、`0789`、`0790`、`0791`、`0792`、`0793`、`0794`、`0806`、`0827`、`0834`、`0838`、`0840`、`0847`、`0879`、`1591`、`1654`、`1669`、`1672`、`1675`、`1676`、`1679`、`1682`、`1688`、`1691`、`1700`、`2023`、`2025`、`2029`、`2033`、`2034`、`2036`、`2037`、`2038`、`2041`、`2044`、`2045`、`2049`、`2053`、`2054`、`2070`、`2127`、`2133`、`2135`、`2138`、`2144`、`2147`、`2154`、`2157`、`2158`、`2166`、`2167`、`2180`、`2183`、`2185`、`2186`、`2191`、`2205`、`2214`、`2222`、`2225`、`2233`、`2236`、`2247`、`2254`、`2257`、`2262`、`2268`、`2269`、`2279`、`2284`、`2285`、`2286`、`2287`、`2307`、`2308`、`2309`、`2312`、`2313`、`2314`、`2317`、`2322`、`2323`、`2324`、`2325`、`2326`、`2329`、`2330`、`2332`、`2333`、`2334`、`2335`、`2337`、`2340`、`2365`、`2366`、`2367`、`2368`、`2372`、`2378`、`2379`、`2380`、`2382`、`2384`、`2386`、`2387`、`2388`、`2392`、`2393`、`2395`、`2396`、`2404`、`2423`、`2507`、`2508`、`2512`、`2514`、`2516`、`2520`、`2522`、`2525`、`2526`、`2527`、`2528`、`2529`、`2530`、`2537`、`2538`、`2540`、`2541`、`2542`、`2543`、`2546`、`2550`、`2566`、`2567`、`2568`、`2573`、`2579`、`2588`、`2592`、`2593`、`2598`、`2600`、`2602`、`2609`、`2611`、`2612`、`2613`、`2614`、`2615`、`2616`、`2618`、`2619`、`2622`、`2626`、`2651`、`2659`、`2661`、`2665`、`2670`、`2672`、`2673`、`2674`、`2675`、`2677`、`2678`、`2679`、`2681`、`2683`、`2687`、`2689`、`3487`、`3493`|

## mars/boost/config/abi · Boost 模板与平台实现 / 编译配置 / abi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0188|[`mars/boost/config/abi/borland_prefix.hpp`](../../../mars/boost/config/abi/borland_prefix.hpp)|模板头：borland_prefix|—|—|
|0189|[`mars/boost/config/abi/borland_suffix.hpp`](../../../mars/boost/config/abi/borland_suffix.hpp)|模板头：borland_suffix|—|—|
|0190|[`mars/boost/config/abi/msvc_prefix.hpp`](../../../mars/boost/config/abi/msvc_prefix.hpp)|模板头：msvc_prefix|—|—|
|0191|[`mars/boost/config/abi/msvc_suffix.hpp`](../../../mars/boost/config/abi/msvc_suffix.hpp)|模板头：msvc_suffix|—|—|

## mars/boost/config · Boost 模板与平台实现 / 编译配置

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0192|[`mars/boost/config/abi_prefix.hpp`](../../../mars/boost/config/abi_prefix.hpp)|模板头：abi_prefix|`0187`|`0172`、`0173`、`0174`、`0175`、`0176`、`0494`、`0496`、`0497`、`0498`、`0499`、`0601`、`0602`、`0603`、`0606`、`2343`、`2346`、`2347`、`2348`、`2349`、`2350`、`2351`、`2352`、`2353`、`2354`、`2355`、`2356`、`2357`、`2358`、`2359`、`2360`、`2361`、`2362`、`2383`、`2390`、`2394`、`2398`、`2399`、`2402`、`2405`、`2406`、`2408`、`2410`、`2411`、`2412`、`2413`、`2414`、`2415`、`2417`、`2419`、`2420`、`2421`、`2425`、`2428`、`2430`、`2431`、`2440`、`2441`、`2442`、`2444`、`2445`、`2446`、`2447`、`2448`、`2451`、`2455`、`2456`、`2461`、`2462`、`2463`、`2464`、`2465`、`2466`、`2467`、`2468`、`2469`、`2470`、`2471`、`2472`、`2475`、`2478`、`2481`、`2482`、`2484`、`2485`、`2488`、`2489`、`2490`、`2493`、`2494`、`2495`、`2496`、`2498`、`2499`、`2500`、`2501`、`2502`、`2503`、`2504`、`2506`|
|0193|[`mars/boost/config/abi_suffix.hpp`](../../../mars/boost/config/abi_suffix.hpp)|模板头：abi_suffix|—|`0172`、`0173`、`0174`、`0175`、`0176`、`0494`、`0496`、`0497`、`0498`、`0499`、`0601`、`0602`、`0603`、`0606`、`2343`、`2346`、`2347`、`2348`、`2349`、`2350`、`2351`、`2352`、`2353`、`2354`、`2355`、`2356`、`2357`、`2358`、`2359`、`2360`、`2361`、`2362`、`2383`、`2390`、`2394`、`2398`、`2399`、`2402`、`2405`、`2406`、`2408`、`2410`、`2411`、`2412`、`2413`、`2414`、`2415`、`2417`、`2419`、`2420`、`2421`、`2425`、`2428`、`2430`、`2431`、`2440`、`2441`、`2442`、`2444`、`2445`、`2446`、`2447`、`2448`、`2451`、`2455`、`2456`、`2461`、`2462`、`2463`、`2464`、`2465`、`2466`、`2467`、`2468`、`2469`、`2470`、`2471`、`2472`、`2475`、`2478`、`2481`、`2482`、`2484`、`2485`、`2488`、`2489`、`2490`、`2493`、`2494`、`2495`、`2496`、`2498`、`2499`、`2500`、`2501`、`2502`、`2503`、`2504`、`2506`|
|0194|[`mars/boost/config/auto_link.hpp`](../../../mars/boost/config/auto_link.hpp)|模板头：auto_link|`0187`、`2692`|`0108`、`0156`、`0296`、`0346`、`0382`、`0493`、`0570`、`0571`、`0582`、`2340`、`2382`|

## mars/boost/config/compiler · Boost 模板与平台实现 / 编译配置 / compiler

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0195|[`mars/boost/config/compiler/borland.hpp`](../../../mars/boost/config/compiler/borland.hpp)|模板头：borland|`climits`、`cstring`、`cwchar`、`errno.h`、`float.h`、`limits.h`、`wchar.h`|`0244`|
|0196|[`mars/boost/config/compiler/clang.hpp`](../../../mars/boost/config/compiler/clang.hpp)|模板头：clang|—|`0244`|
|0197|[`mars/boost/config/compiler/codegear.hpp`](../../../mars/boost/config/compiler/codegear.hpp)|模板头：codegear|`cstring`、`errno.h`|`0244`|
|0198|[`mars/boost/config/compiler/comeau.hpp`](../../../mars/boost/config/compiler/comeau.hpp)|模板头：comeau|`0199`|`0244`|
|0199|[`mars/boost/config/compiler/common_edg.hpp`](../../../mars/boost/config/compiler/common_edg.hpp)|模板头：common_edg|—|`0198`、`0200`、`0201`、`0205`、`0206`、`0207`、`0208`、`0214`|
|0200|[`mars/boost/config/compiler/compaq_cxx.hpp`](../../../mars/boost/config/compiler/compaq_cxx.hpp)|模板头：compaq_cxx|`0199`|`0244`|
|0201|[`mars/boost/config/compiler/cray.hpp`](../../../mars/boost/config/compiler/cray.hpp)|模板头：cray|`0199`|`0244`|
|0202|[`mars/boost/config/compiler/digitalmars.hpp`](../../../mars/boost/config/compiler/digitalmars.hpp)|模板头：digitalmars|`cstddef`|`0244`|
|0203|[`mars/boost/config/compiler/gcc.hpp`](../../../mars/boost/config/compiler/gcc.hpp)|模板头：gcc|`cstddef`、`stddef.h`|`0207`、`0244`|
|0204|[`mars/boost/config/compiler/gcc_xml.hpp`](../../../mars/boost/config/compiler/gcc_xml.hpp)|模板头：gcc_xml|—|`0244`|
|0205|[`mars/boost/config/compiler/greenhills.hpp`](../../../mars/boost/config/compiler/greenhills.hpp)|模板头：greenhills|`0199`|`0244`|
|0206|[`mars/boost/config/compiler/hp_acc.hpp`](../../../mars/boost/config/compiler/hp_acc.hpp)|模板头：hp_acc|`0199`|`0244`|
|0207|[`mars/boost/config/compiler/intel.hpp`](../../../mars/boost/config/compiler/intel.hpp)|模板头：assert_no_intrinsic_wchar_t<wchar_t>|`cwchar`、`0199`、`0203`、`0217`|`0244`|
|0208|[`mars/boost/config/compiler/kai.hpp`](../../../mars/boost/config/compiler/kai.hpp)|模板头：kai|`0199`|`0244`|
|0209|[`mars/boost/config/compiler/metrowerks.hpp`](../../../mars/boost/config/compiler/metrowerks.hpp)|模板头：metrowerks|—|`0244`|
|0210|[`mars/boost/config/compiler/mpw.hpp`](../../../mars/boost/config/compiler/mpw.hpp)|模板头：mpw|—|`0244`|
|0211|[`mars/boost/config/compiler/nvcc.hpp`](../../../mars/boost/config/compiler/nvcc.hpp)|模板头：nvcc|—|`0244`|
|0212|[`mars/boost/config/compiler/pathscale.hpp`](../../../mars/boost/config/compiler/pathscale.hpp)|模板头：pathscale|—|`0244`|
|0213|[`mars/boost/config/compiler/pgi.hpp`](../../../mars/boost/config/compiler/pgi.hpp)|模板头：pgi|—|`0244`|
|0214|[`mars/boost/config/compiler/sgi_mipspro.hpp`](../../../mars/boost/config/compiler/sgi_mipspro.hpp)|模板头：sgi_mipspro|`0199`|`0244`|
|0215|[`mars/boost/config/compiler/sunpro_cc.hpp`](../../../mars/boost/config/compiler/sunpro_cc.hpp)|模板头：sunpro_cc|—|`0244`|
|0216|[`mars/boost/config/compiler/vacpp.hpp`](../../../mars/boost/config/compiler/vacpp.hpp)|模板头：vacpp|—|`0244`|
|0217|[`mars/boost/config/compiler/visualc.hpp`](../../../mars/boost/config/compiler/visualc.hpp)|模板头：visualc|—|`0207`、`0244`|
|0218|[`mars/boost/config/compiler/xlcpp.hpp`](../../../mars/boost/config/compiler/xlcpp.hpp)|模板头：xlcpp|—|—|

## mars/boost/config/no_tr1 · Boost 模板与平台实现 / 编译配置 / no_tr1

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0219|[`mars/boost/config/no_tr1/cmath.hpp`](../../../mars/boost/config/no_tr1/cmath.hpp)|模板头：cmath|`cmath`|`0425`、`0523`、`0524`、`0762`、`0765`、`1671`、`2035`|
|0220|[`mars/boost/config/no_tr1/complex.hpp`](../../../mars/boost/config/no_tr1/complex.hpp)|模板头：complex|`complex`|`0763`|
|0221|[`mars/boost/config/no_tr1/functional.hpp`](../../../mars/boost/config/no_tr1/functional.hpp)|模板头：functional|`functional`|`0505`、`2325`|
|0222|[`mars/boost/config/no_tr1/memory.hpp`](../../../mars/boost/config/no_tr1/memory.hpp)|模板头：memory|`memory`|`0530`、`2285`、`2335`|
|0223|[`mars/boost/config/no_tr1/utility.hpp`](../../../mars/boost/config/no_tr1/utility.hpp)|模板头：utility|`utility`|`0247`、`0248`、`0251`、`0252`、`0253`、`0254`|

## mars/boost/config/platform · Boost 模板与平台实现 / 编译配置 / platform

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0224|[`mars/boost/config/platform/aix.hpp`](../../../mars/boost/config/platform/aix.hpp)|模板头：aix|`0242`|`0245`|
|0225|[`mars/boost/config/platform/amigaos.hpp`](../../../mars/boost/config/platform/amigaos.hpp)|模板头：amigaos|—|`0245`|
|0226|[`mars/boost/config/platform/beos.hpp`](../../../mars/boost/config/platform/beos.hpp)|模板头：beos|`0242`|`0245`|
|0227|[`mars/boost/config/platform/bsd.hpp`](../../../mars/boost/config/platform/bsd.hpp)|模板头：bsd|`0242`|`0245`|
|0228|[`mars/boost/config/platform/cloudabi.hpp`](../../../mars/boost/config/platform/cloudabi.hpp)|模板头：cloudabi|—|—|
|0229|[`mars/boost/config/platform/cray.hpp`](../../../mars/boost/config/platform/cray.hpp)|模板头：cray|`0242`|`0245`|
|0230|[`mars/boost/config/platform/cygwin.hpp`](../../../mars/boost/config/platform/cygwin.hpp)|模板头：cygwin|`0242`、`sys/types.h`、`unistd.h`|`0245`|
|0231|[`mars/boost/config/platform/haiku.hpp`](../../../mars/boost/config/platform/haiku.hpp)|模板头：haiku|`0242`|—|
|0232|[`mars/boost/config/platform/hpux.hpp`](../../../mars/boost/config/platform/hpux.hpp)|模板头：hpux|`0242`|`0245`|
|0233|[`mars/boost/config/platform/irix.hpp`](../../../mars/boost/config/platform/irix.hpp)|模板头：irix|`0242`|`0245`|
|0234|[`mars/boost/config/platform/linux.hpp`](../../../mars/boost/config/platform/linux.hpp)|模板头：linux|`cstdlib`、`0242`、`stdlib.h`|`0245`|
|0235|[`mars/boost/config/platform/macos.hpp`](../../../mars/boost/config/platform/macos.hpp)|模板头：macos|`0242`|`0245`|
|0236|[`mars/boost/config/platform/qnxnto.hpp`](../../../mars/boost/config/platform/qnxnto.hpp)|模板头：qnxnto|`0242`|`0245`|
|0237|[`mars/boost/config/platform/solaris.hpp`](../../../mars/boost/config/platform/solaris.hpp)|模板头：solaris|`0242`|`0245`|
|0238|[`mars/boost/config/platform/symbian.hpp`](../../../mars/boost/config/platform/symbian.hpp)|模板头：symbian|`cstdlib`、`0242`、`stdlib.h`、`sys/endian.h`|`0245`|
|0239|[`mars/boost/config/platform/vms.hpp`](../../../mars/boost/config/platform/vms.hpp)|模板头：vms|—|`0245`|
|0240|[`mars/boost/config/platform/vxworks.hpp`](../../../mars/boost/config/platform/vxworks.hpp)|模板头：tms|`cstdint`、`ioLib.h`、`0242`、`signal.h`、`sys/time.h`、`sysLib.h`、`tickLib.h`、`time.h`、`version.h`|`0245`|
|0241|[`mars/boost/config/platform/win32.hpp`](../../../mars/boost/config/platform/win32.hpp)|模板头：win32|`_mingw.h`|`0245`|

## mars/boost/config · Boost 模板与平台实现 / 编译配置

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0242|[`mars/boost/config/posix_features.hpp`](../../../mars/boost/config/posix_features.hpp)|模板头：posix_features|`unistd.h`|`0224`、`0226`、`0227`、`0229`、`0230`、`0231`、`0232`、`0233`、`0234`、`0235`、`0236`、`0237`、`0238`、`0240`、`0245`、`0252`|
|0243|[`mars/boost/config/requires_threads.hpp`](../../../mars/boost/config/requires_threads.hpp)|模板头：requires_threads|`0187`|`2396`|
|0244|[`mars/boost/config/select_compiler_config.hpp`](../../../mars/boost/config/select_compiler_config.hpp)|模板头：select_compiler_config|`0195`、`0196`、`0197`、`0198`、`0200`、`0201`、`0202`、`0203`、`0204`、`0205`、`0206`、`0207`、`0208`、`0209`、`0210`、`0211`、`0212`、`0213`、`0214`、`0215`、`0216`、`0217`|`0187`|
|0245|[`mars/boost/config/select_platform_config.hpp`](../../../mars/boost/config/select_platform_config.hpp)|模板头：select_platform_config|`0224`、`0225`、`0226`、`0227`、`0229`、`0230`、`0232`、`0233`、`0234`、`0235`、`0236`、`0237`、`0238`、`0239`、`0240`、`0241`、`0242`|`0187`|
|0246|[`mars/boost/config/select_stdlib_config.hpp`](../../../mars/boost/config/select_stdlib_config.hpp)|模板头：select_stdlib_config|`cstddef`、`0247`、`0248`、`0249`、`0250`、`0251`、`0252`、`0253`、`0254`、`0255`、`0256`、`stddef.h`、`utility`|`0187`|

## mars/boost/config/stdlib · Boost 模板与平台实现 / 编译配置 / stdlib

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0247|[`mars/boost/config/stdlib/dinkumware.hpp`](../../../mars/boost/config/stdlib/dinkumware.hpp)|模板头：dinkumware|`exception`、`0223`、`typeinfo`|`0246`|
|0248|[`mars/boost/config/stdlib/libcomo.hpp`](../../../mars/boost/config/stdlib/libcomo.hpp)|模板头：libcomo|`0223`|`0246`|
|0249|[`mars/boost/config/stdlib/libcpp.hpp`](../../../mars/boost/config/stdlib/libcpp.hpp)|模板头：libcpp|`ciso646`|`0246`|
|0250|[`mars/boost/config/stdlib/libstdcpp3.hpp`](../../../mars/boost/config/stdlib/libstdcpp3.hpp)|模板头：libstdcpp3|`unistd.h`|`0246`|
|0251|[`mars/boost/config/stdlib/modena.hpp`](../../../mars/boost/config/stdlib/modena.hpp)|模板头：modena|`0223`|`0246`|
|0252|[`mars/boost/config/stdlib/msl.hpp`](../../../mars/boost/config/stdlib/msl.hpp)|模板头：msl|`cstddef`、`0223`、`0242`|`0246`|
|0253|[`mars/boost/config/stdlib/roguewave.hpp`](../../../mars/boost/config/stdlib/roguewave.hpp)|模板头：roguewave|`0223`|`0246`|
|0254|[`mars/boost/config/stdlib/sgi.hpp`](../../../mars/boost/config/stdlib/sgi.hpp)|模板头：sgi|`0223`、`string`、`unistd.h`|`0246`|
|0255|[`mars/boost/config/stdlib/stlport.hpp`](../../../mars/boost/config/stdlib/stlport.hpp)|模板头：stlport|`algorithm`、`cstddef`、`stdlib.h`、`string.h`、`unistd.h`|`0246`|
|0256|[`mars/boost/config/stdlib/vacpp.hpp`](../../../mars/boost/config/stdlib/vacpp.hpp)|模板头：vacpp|`unistd.h`|`0246`|

## mars/boost/config · Boost 模板与平台实现 / 编译配置

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0257|[`mars/boost/config/suffix.hpp`](../../../mars/boost/config/suffix.hpp)|模板头：suffix|`cstddef`、`limits.h`、`typeinfo`|`0187`|
|0258|[`mars/boost/config/user.hpp`](../../../mars/boost/config/user.hpp)|模板头：user|`0149`|`0187`|
|0259|[`mars/boost/config/warning_disable.hpp`](../../../mars/boost/config/warning_disable.hpp)|模板头：warning_disable|—|`0734`、`2341`|

## mars/boost/container · Boost 模板与平台实现 / container

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0260|[`mars/boost/container/allocator_traits.hpp`](../../../mars/boost/container/allocator_traits.hpp)|模板头：is_std_allocator|`0187`、`0261`、`0267`、`0268`、`0276`、`0279`、`0280`、`0282`、`0286`、`0544`、`0547`、`0554`、`0778`、`0794`、`2337`|`0263`、`0269`、`0270`、`0271`、`0274`、`0288`、`0293`、`2371`|
|0261|[`mars/boost/container/container_fwd.hpp`](../../../mars/boost/container/container_fwd.hpp)|模板头：ordered_range_t|`cstddef`、`0187`、`0280`|`0260`、`0293`、`0641`、`0642`、`0649`|

## mars/boost/container/detail · Boost 模板与平台实现 / container / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0262|[`mars/boost/container/detail/addressof.hpp`](../../../mars/boost/container/detail/addressof.hpp)|模板头：addressof(T& obj)|`cstddef`、`0187`|`0271`|
|0263|[`mars/boost/container/detail/advanced_insert_int.hpp`](../../../mars/boost/container/detail/advanced_insert_int.hpp)|模板头：move_insert_range_proxy|`0086`、`0187`、`0260`、`0267`、`0268`、`0269`、`0270`、`0272`、`0273`、`0274`、`0276`、`0282`、`0283`、`0284`、`0286`、`0336`、`0778`、`0794`|`0293`|
|0264|[`mars/boost/container/detail/algorithm.hpp`](../../../mars/boost/container/detail/algorithm.hpp)|模板头：algorithm|`0187`、`0541`|`0293`|
|0265|[`mars/boost/container/detail/alloc_helpers.hpp`](../../../mars/boost/container/detail/alloc_helpers.hpp)|模板头：swap_alloc|`0187`、`0772`、`0794`|`0293`|
|0266|[`mars/boost/container/detail/allocation_type.hpp`](../../../mars/boost/container/detail/allocation_type.hpp)|模板头：allocation_type|`0187`、`0267`、`0268`、`0286`|`0293`|
|0267|[`mars/boost/container/detail/config_begin.hpp`](../../../mars/boost/container/detail/config_begin.hpp)|模板头：config_begin|`0187`|`0260`、`0263`、`0266`、`0270`、`0271`、`0274`、`0276`、`0278`、`0283`、`0284`、`0285`、`0287`、`0288`、`0289`、`0290`、`0293`|
|0268|[`mars/boost/container/detail/config_end.hpp`](../../../mars/boost/container/detail/config_end.hpp)|模板头：config_end|—|`0260`、`0263`、`0266`、`0270`、`0271`、`0274`、`0276`、`0278`、`0283`、`0284`、`0285`、`0287`、`0288`、`0289`、`0290`、`0293`|
|0269|[`mars/boost/container/detail/copy_move_algo.hpp`](../../../mars/boost/container/detail/copy_move_algo.hpp)|模板头：are_elements_contiguous|`cstring`、`0187`、`0260`、`0272`、`0273`、`0276`、`0282`、`0336`、`0772`、`0788`、`0794`|`0263`、`0293`|
|0270|[`mars/boost/container/detail/destroyers.hpp`](../../../mars/boost/container/detail/destroyers.hpp)|模板头：scoped_deallocator|`0187`、`0260`、`0267`、`0268`、`0281`、`0285`、`0286`|`0263`、`0293`|
|0271|[`mars/boost/container/detail/dispatch_uses_allocator.hpp`](../../../mars/boost/container/detail/dispatch_uses_allocator.hpp)|模板头：is_constructible|`0260`、`0262`、`0267`、`0268`、`0276`、`0278`、`0282`、`0286`、`0291`、`0336`、`0778`、`0794`|`0288`|
|0272|[`mars/boost/container/detail/iterator.hpp`](../../../mars/boost/container/detail/iterator.hpp)|模板头：iterator|`0187`、`0545`|`0263`、`0269`、`0273`、`0274`、`0293`|
|0273|[`mars/boost/container/detail/iterator_to_raw_pointer.hpp`](../../../mars/boost/container/detail/iterator_to_raw_pointer.hpp)|模板头：iterator_to_element_ptr|`0187`、`0272`、`0281`、`0554`|`0263`、`0269`、`0293`|
|0274|[`mars/boost/container/detail/iterators.hpp`](../../../mars/boost/container/detail/iterators.hpp)|模板头：constant_iterator|`0187`、`0260`、`0267`、`0268`、`0272`、`0282`、`0284`、`0286`、`0549`、`0778`、`0794`、`2337`|`0263`、`0293`|
|0275|[`mars/boost/container/detail/min_max.hpp`](../../../mars/boost/container/detail/min_max.hpp)|模板头：min_max|`0187`|`0277`|
|0276|[`mars/boost/container/detail/mpl.hpp`](../../../mars/boost/container/detail/mpl.hpp)|模板头：select1st|`cstddef`、`0187`、`0267`、`0268`、`0286`、`0547`、`0785`|`0260`、`0263`、`0269`、`0271`、`0278`、`0285`、`0288`、`0293`|
|0277|[`mars/boost/container/detail/next_capacity.hpp`](../../../mars/boost/container/detail/next_capacity.hpp)|模板头：next_capacity_calculator<SizeType, NextCapacityDouble>|`0187`、`0275`、`0290`|`0293`|
|0278|[`mars/boost/container/detail/pair.hpp`](../../../mars/boost/container/detail/pair.hpp)|模板头：is_pair|`0187`、`0267`、`0268`、`0276`、`0280`、`0282`、`0286`、`0546`、`0772`、`0794`|`0271`、`0288`|
|0279|[`mars/boost/container/detail/placement_new.hpp`](../../../mars/boost/container/detail/placement_new.hpp)|模板头：boost_container_new_t|`0187`|`0260`|
|0280|[`mars/boost/container/detail/std_fwd.hpp`](../../../mars/boost/container/detail/std_fwd.hpp)|模板头：std_fwd|`0187`、`0783`、`0784`|`0260`、`0261`、`0278`、`0289`、`0292`|
|0281|[`mars/boost/container/detail/to_raw_pointer.hpp`](../../../mars/boost/container/detail/to_raw_pointer.hpp)|模板头：to_raw_pointer|`0187`、`0551`|`0270`、`0273`、`0293`|
|0282|[`mars/boost/container/detail/type_traits.hpp`](../../../mars/boost/container/detail/type_traits.hpp)|模板头：type_traits|`0187`、`0785`|`0260`、`0263`、`0269`、`0271`、`0274`、`0278`、`0284`、`0285`、`0288`、`0291`、`0293`|
|0283|[`mars/boost/container/detail/value_init.hpp`](../../../mars/boost/container/detail/value_init.hpp)|模板头：value_init|`0187`、`0267`、`0268`、`0286`|`0263`|
|0284|[`mars/boost/container/detail/variadic_templates_tools.hpp`](../../../mars/boost/container/detail/variadic_templates_tools.hpp)|模板头：tuple<>|`cstddef`、`0187`、`0267`、`0268`、`0282`、`0286`|`0263`、`0274`|
|0285|[`mars/boost/container/detail/version_type.hpp`](../../../mars/boost/container/detail/version_type.hpp)|模板头：version_type|`0187`、`0267`、`0268`、`0276`、`0282`、`0286`|`0270`、`0293`|
|0286|[`mars/boost/container/detail/workaround.hpp`](../../../mars/boost/container/detail/workaround.hpp)|模板头：workaround|`0187`|`0260`、`0263`、`0266`、`0270`、`0271`、`0274`、`0276`、`0278`、`0283`、`0284`、`0285`、`0287`、`0288`、`0289`、`0290`、`0292`、`0293`|

## mars/boost/container · Boost 模板与平台实现 / container

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0287|[`mars/boost/container/new_allocator.hpp`](../../../mars/boost/container/new_allocator.hpp)|模板头：new_allocator_bool|`cstddef`、`0187`、`0267`、`0268`、`0286`、`0290`|`0293`|
|0288|[`mars/boost/container/scoped_allocator.hpp`](../../../mars/boost/container/scoped_allocator.hpp)|模板头：is_scoped_allocator_imp|`0260`、`0267`、`0268`、`0271`、`0276`、`0278`、`0282`、`0286`、`0289`、`0336`、`0772`、`0778`、`0794`|`2370`、`2375`、`2432`|
|0289|[`mars/boost/container/scoped_allocator_fwd.hpp`](../../../mars/boost/container/scoped_allocator_fwd.hpp)|模板头：scoped_allocator_fwd|`0187`、`0267`、`0268`、`0280`、`0286`、`0292`、`0778`|`0288`|
|0290|[`mars/boost/container/throw_exception.hpp`](../../../mars/boost/container/throw_exception.hpp)|模板头：throw_bad_alloc|`cstdlib`、`0086`、`0187`、`0267`、`0268`、`0286`、`new`、`stdexcept`|`0277`、`0287`、`0293`|
|0291|[`mars/boost/container/uses_allocator.hpp`](../../../mars/boost/container/uses_allocator.hpp)|模板头：constructible_with_allocator_suffix|`0282`、`0292`|`0271`|
|0292|[`mars/boost/container/uses_allocator_fwd.hpp`](../../../mars/boost/container/uses_allocator_fwd.hpp)|模板头：std_allocator_arg_holder|`0280`、`0286`|`0289`、`0291`|
|0293|[`mars/boost/container/vector.hpp`](../../../mars/boost/container/vector.hpp)|模板头：vec_iterator|`initializer_list`、`0086`、`0187`、`0260`、`0261`、`0263`、`0264`、`0265`、`0266`、`0267`、`0268`、`0269`、`0270`、`0272`、`0273`、`0274`、`0276`、`0277`、`0281`、`0282`、`0285`、`0286`、`0287`、`0290`、`0336`、`0378`、`0554`、`0772`、`0778`、`0782`、`0788`、`0791`、`0794`|`2380`|

## mars/boost/context · Boost 模板与平台实现 / context

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0294|[`mars/boost/context/all.hpp`](../../../mars/boost/context/all.hpp)|模板头：all|`0314`、`0318`、`0320`、`0324`、`0325`、`0326`、`0327`|—|

## mars/boost/context/detail · Boost 模板与平台实现 / context / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0295|[`mars/boost/context/detail/apply.hpp`](../../../mars/boost/context/detail/apply.hpp)|模板头：apply_impl|`functional`、`0187`、`0296`、`0311`、`0312`、`tuple`、`type_traits`、`utility`|`0315`、`0316`|
|0296|[`mars/boost/context/detail/config.hpp`](../../../mars/boost/context/detail/config.hpp)|模板头：config|`0187`、`0194`、`0476`、`utility`|`0295`、`0297`、`0300`、`0301`、`0302`、`0303`、`0304`、`0305`、`0306`、`0307`、`0308`、`0309`、`0310`、`0311`、`0312`、`0313`、`0314`、`0315`、`0316`、`0318`、`0320`、`0321`、`0322`、`0323`、`0326`、`0327`、`0328`、`0372`、`0722`|
|0297|[`mars/boost/context/detail/disable_overload.hpp`](../../../mars/boost/context/detail/disable_overload.hpp)|模板头：disable_overload|`0187`、`0296`、`type_traits`|`0315`、`0316`|
|0298|[`mars/boost/context/detail/exception.hpp`](../../../mars/boost/context/detail/exception.hpp)|模板头：forced_unwind|`0187`、`0300`|`0316`|
|0299|[`mars/boost/context/detail/exchange.hpp`](../../../mars/boost/context/detail/exchange.hpp)|模板头：exchange|`algorithm`、`0187`、`utility`|`0316`|
|0300|[`mars/boost/context/detail/fcontext.hpp`](../../../mars/boost/context/detail/fcontext.hpp)|模板头：transfer_t|`0187`、`0296`、`0378`|`0298`、`0315`、`0316`、`0347`、`0363`、`0364`、`0365`|
|0301|[`mars/boost/context/detail/fcontext_arm.hpp`](../../../mars/boost/context/detail/fcontext_arm.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0302|[`mars/boost/context/detail/fcontext_arm_mac.hpp`](../../../mars/boost/context/detail/fcontext_arm_mac.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0303|[`mars/boost/context/detail/fcontext_arm_win.hpp`](../../../mars/boost/context/detail/fcontext_arm_win.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0304|[`mars/boost/context/detail/fcontext_i386.hpp`](../../../mars/boost/context/detail/fcontext_i386.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0305|[`mars/boost/context/detail/fcontext_i386_win.hpp`](../../../mars/boost/context/detail/fcontext_i386_win.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0306|[`mars/boost/context/detail/fcontext_mips.hpp`](../../../mars/boost/context/detail/fcontext_mips.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0307|[`mars/boost/context/detail/fcontext_ppc.hpp`](../../../mars/boost/context/detail/fcontext_ppc.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0308|[`mars/boost/context/detail/fcontext_sparc.hpp`](../../../mars/boost/context/detail/fcontext_sparc.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0309|[`mars/boost/context/detail/fcontext_x86_64.hpp`](../../../mars/boost/context/detail/fcontext_x86_64.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0310|[`mars/boost/context/detail/fcontext_x86_64_win.hpp`](../../../mars/boost/context/detail/fcontext_x86_64_win.hpp)|模板头：stack_t|`cstddef`、`0187`、`0296`、`0378`|—|
|0311|[`mars/boost/context/detail/index_sequence.hpp`](../../../mars/boost/context/detail/index_sequence.hpp)|模板头：index_sequence|`cstddef`、`0187`、`0296`|`0295`、`0313`|
|0312|[`mars/boost/context/detail/invoke.hpp`](../../../mars/boost/context/detail/invoke.hpp)|模板头：invoke|`functional`、`0187`、`0296`、`type_traits`、`utility`|`0295`|
|0313|[`mars/boost/context/detail/tuple.hpp`](../../../mars/boost/context/detail/tuple.hpp)|模板头：tuple_head< std::tuple< T ... > >|`0187`、`0296`、`0311`、`tuple`、`utility`|`0316`|

## mars/boost/context · Boost 模板与平台实现 / context

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0314|[`mars/boost/context/execution_context.hpp`](../../../mars/boost/context/execution_context.hpp)|模板头：execution_context|`0296`、`0315`、`0316`|`0294`、`0720`|
|0315|[`mars/boost/context/execution_context_v1.hpp`](../../../mars/boost/context/execution_context_v1.hpp)|模板头：data_t|`algorithm`、`atomic`、`cstddef`、`cstdint`、`cstdlib`、`functional`、`0086`、`0187`、`0295`、`0296`、`0297`、`0300`、`0318`、`0319`、`0323`、`0325`、`0326`、`0555`、`memory`、`ostream`、`tuple`、`utility`|`0314`|
|0316|[`mars/boost/context/execution_context_v2.hpp`](../../../mars/boost/context/execution_context_v2.hpp)|模板头：record|`algorithm`、`cstddef`、`cstdint`、`cstdlib`、`functional`、`0086`、`0187`、`0295`、`0296`、`0297`、`0298`、`0299`、`0300`、`0313`、`0317`、`0318`、`0319`、`0323`、`0325`、`0326`、`0555`、`memory`、`ostream`、`tuple`、`utility`|`0314`|
|0317|[`mars/boost/context/execution_context_v2_void.ipp`](../../../mars/boost/context/execution_context_v2_void.ipp)|内联实现：record_void|—|`0316`|
|0318|[`mars/boost/context/fixedsize_stack.hpp`](../../../mars/boost/context/fixedsize_stack.hpp)|模板头：basic_fixedsize_stack|`cstddef`、`cstdlib`、`0086`、`0187`、`0296`、`0326`、`0327`、`new`、`valgrind/valgrind.h`|`0294`、`0315`、`0316`|
|0319|[`mars/boost/context/flags.hpp`](../../../mars/boost/context/flags.hpp)|模板头：exec_ontop_arg_t|`0187`|`0315`、`0316`|
|0320|[`mars/boost/context/pooled_fixedsize_stack.hpp`](../../../mars/boost/context/pooled_fixedsize_stack.hpp)|模板头：basic_pooled_fixedsize_stack|`atomic`、`boost/pool/pool.hpp`、`cstddef`、`cstdlib`、`0086`、`0187`、`0296`、`0326`、`0327`、`new`、`valgrind/valgrind.h`|`0294`|

## mars/boost/context/posix · Boost 模板与平台实现 / context / posix

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0321|[`mars/boost/context/posix/protected_fixedsize_stack.hpp`](../../../mars/boost/context/posix/protected_fixedsize_stack.hpp)|模板头：basic_protected_fixedsize_stack|`cmath`、`cstddef`、`fcntl.h`、`0086`、`0187`、`0296`、`0326`、`0327`、`new`、`sys/mman.h`、`sys/stat.h`、`unistd.h`、`valgrind/valgrind.h`|`0324`|
|0322|[`mars/boost/context/posix/segmented_stack.hpp`](../../../mars/boost/context/posix/segmented_stack.hpp)|模板头：basic_segmented_stack|`cstddef`、`0187`、`0296`、`0326`、`0327`、`new`|`0325`|

## mars/boost/context · Boost 模板与平台实现 / context

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0323|[`mars/boost/context/preallocated.hpp`](../../../mars/boost/context/preallocated.hpp)|模板头：preallocated|`cstddef`、`0187`、`0296`|`0315`、`0316`|
|0324|[`mars/boost/context/protected_fixedsize_stack.hpp`](../../../mars/boost/context/protected_fixedsize_stack.hpp)|模板头：protected_fixedsize_stack|`0187`、`0321`、`0328`|`0294`|
|0325|[`mars/boost/context/segmented_stack.hpp`](../../../mars/boost/context/segmented_stack.hpp)|模板头：segmented_stack|`0187`、`0322`|`0294`、`0315`、`0316`|
|0326|[`mars/boost/context/stack_context.hpp`](../../../mars/boost/context/stack_context.hpp)|模板头：stack_context|`cstddef`、`0187`、`0296`|`0294`、`0315`、`0316`、`0318`、`0320`、`0321`、`0322`、`0328`、`0722`|
|0327|[`mars/boost/context/stack_traits.hpp`](../../../mars/boost/context/stack_traits.hpp)|模板头：stack_traits|`cstddef`、`0187`、`0296`|`0294`、`0318`、`0320`、`0321`、`0322`、`0328`、`0721`、`0722`|

## mars/boost/context/windows · Boost 模板与平台实现 / context / Windows 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0328|[`mars/boost/context/windows/protected_fixedsize_stack.hpp`](../../../mars/boost/context/windows/protected_fixedsize_stack.hpp)|模板头：basic_protected_fixedsize_stack|`cmath`、`cstddef`、`0187`、`0296`、`0326`、`0327`、`new`、`windows.h`|`0324`|

## mars/boost/core · Boost 模板与平台实现 / 事件分发

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0329|[`mars/boost/core/addressof.hpp`](../../../mars/boost/core/addressof.hpp)|模板头：addr_impl_ref|`cstddef`、`0187`、`0476`|`1691`、`2285`、`2650`|
|0330|[`mars/boost/core/checked_delete.hpp`](../../../mars/boost/core/checked_delete.hpp)|模板头：checked_deleter|—|`0152`|
|0331|[`mars/boost/core/demangle.hpp`](../../../mars/boost/core/demangle.hpp)|模板头：scoped_demangled_name|`cstddef`、`cstdlib`、`cxxabi.h`、`0187`、`string`|`0341`、`0481`、`0484`、`0485`、`2519`|
|0332|[`mars/boost/core/enable_if.hpp`](../../../mars/boost/core/enable_if.hpp)|模板头：enable_if_has_type|`0187`|`0135`、`1691`、`2210`、`2212`、`2346`、`2387`、`2394`、`2398`、`2432`、`2438`、`2439`、`2656`、`2671`、`2672`|
|0333|[`mars/boost/core/explicit_operator_bool.hpp`](../../../mars/boost/core/explicit_operator_bool.hpp)|模板头：unspecified_bool|`0187`|`1691`、`2657`|
|0334|[`mars/boost/core/ignore_unused.hpp`](../../../mars/boost/core/ignore_unused.hpp)|模板头：ignore_unused|`0187`|`2463`|
|0335|[`mars/boost/core/is_same.hpp`](../../../mars/boost/core/is_same.hpp)|模板头：is_same|`0187`|`0135`|
|0336|[`mars/boost/core/no_exceptions_support.hpp`](../../../mars/boost/core/no_exceptions_support.hpp)|模板头：no_exceptions_support|`0187`、`0476`|`0263`、`0269`、`0271`、`0288`、`0293`、`0408`、`0456`、`0497`、`2223`、`2464`、`2465`、`2499`、`2503`|
|0337|[`mars/boost/core/noncopyable.hpp`](../../../mars/boost/core/noncopyable.hpp)|模板头：noncopyable|`0187`|`1664`、`2665`|
|0338|[`mars/boost/core/ref.hpp`](../../../mars/boost/core/ref.hpp)|模板头：ref_workaround_tag|`0187`、`0476`、`2650`|`2215`、`2398`、`2432`|
|0339|[`mars/boost/core/scoped_enum.hpp`](../../../mars/boost/core/scoped_enum.hpp)|模板头：native_type|`0187`|`0458`、`2381`、`2434`、`2435`、`2437`|
|0340|[`mars/boost/core/swap.hpp`](../../../mars/boost/core/swap.hpp)|模板头：swap_impl|`algorithm`、`cstddef`、`0187`、`utility`|`1691`、`2338`、`2430`、`2481`、`2660`|
|0341|[`mars/boost/core/typeinfo.hpp`](../../../mars/boost/core/typeinfo.hpp)|模板头：typeinfo|`functional`、`0187`、`0331`、`0379`、`typeinfo`|`0459`、`0484`|

## mars/boost/coroutine · Boost 模板与平台实现 / 协程切换

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0342|[`mars/boost/coroutine/all.hpp`](../../../mars/boost/coroutine/all.hpp)|模板头：all|`0344`、`0345`、`0366`、`0367`、`0370`、`0371`、`0372`、`0373`、`0374`、`0375`|`2763`|
|0343|[`mars/boost/coroutine/asymmetric_coroutine.hpp`](../../../mars/boost/coroutine/asymmetric_coroutine.hpp)|模板头：push_coroutine|`cstddef`、`iterator`、`0086`、`0187`、`0344`、`0346`、`0347`、`0350`、`0352`、`0353`、`0354`、`0355`、`0356`、`0357`、`0366`、`0372`、`0373`、`0790`、`2043`、`2507`、`2657`、`memory`|`0345`|
|0344|[`mars/boost/coroutine/attributes.hpp`](../../../mars/boost/coroutine/attributes.hpp)|模板头：attributes|`cstddef`、`0187`、`0367`、`0372`|`0342`、`0343`、`0358`、`0359`|
|0345|[`mars/boost/coroutine/coroutine.hpp`](../../../mars/boost/coroutine/coroutine.hpp)|模板头：coroutine|`0343`、`0376`|`0342`|

## mars/boost/coroutine/detail · Boost 模板与平台实现 / 协程切换 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0346|[`mars/boost/coroutine/detail/config.hpp`](../../../mars/boost/coroutine/detail/config.hpp)|模板头：config|`0187`、`0194`、`0476`|`0343`、`0347`、`0351`、`0352`、`0353`、`0354`、`0355`、`0356`、`0357`、`0359`、`0360`、`0361`、`0362`、`0363`、`0364`、`0365`、`0366`、`0368`、`0369`、`0373`、`0374`、`0375`、`0377`、`0726`|
|0347|[`mars/boost/coroutine/detail/coroutine_context.hpp`](../../../mars/boost/coroutine/detail/coroutine_context.hpp)|模板头：coroutine_context|`cstddef`、`0086`、`0187`、`0300`、`0346`、`0351`、`0373`|`0343`、`0348`、`0352`、`0353`、`0354`、`0355`、`0356`、`0357`、`0358`、`0360`、`0723`|
|0348|[`mars/boost/coroutine/detail/data.hpp`](../../../mars/boost/coroutine/detail/data.hpp)|模板头：data_t|`0187`、`0347`|`0363`、`0364`、`0365`、`0723`|
|0349|[`mars/boost/coroutine/detail/flags.hpp`](../../../mars/boost/coroutine/detail/flags.hpp)|模板头：unwind_t|`0187`|`0350`、`0352`、`0353`、`0355`、`0356`、`0358`、`0360`、`0361`、`0365`|
|0350|[`mars/boost/coroutine/detail/parameters.hpp`](../../../mars/boost/coroutine/detail/parameters.hpp)|模板头：parameters|`0086`、`0187`、`0349`|`0343`、`0352`、`0355`、`0360`、`0365`|
|0351|[`mars/boost/coroutine/detail/preallocated.hpp`](../../../mars/boost/coroutine/detail/preallocated.hpp)|模板头：preallocated|`cstddef`、`0187`、`0346`、`0373`|`0347`、`0353`、`0356`、`0359`、`0360`、`0361`|
|0352|[`mars/boost/coroutine/detail/pull_coroutine_impl.hpp`](../../../mars/boost/coroutine/detail/pull_coroutine_impl.hpp)|模板头：pull_coroutine_impl|`0086`、`0187`、`0346`、`0347`、`0349`、`0350`、`0364`、`0366`、`0491`、`2507`、`2649`|`0343`、`0353`、`0354`|
|0353|[`mars/boost/coroutine/detail/pull_coroutine_object.hpp`](../../../mars/boost/coroutine/detail/pull_coroutine_object.hpp)|模板头：pull_coroutine_context|`0086`、`0187`、`0346`、`0347`、`0349`、`0351`、`0352`、`0364`、`0366`、`0367`、`0373`、`0378`、`0456`、`0491`、`0790`|`0343`|
|0354|[`mars/boost/coroutine/detail/pull_coroutine_synthesized.hpp`](../../../mars/boost/coroutine/detail/pull_coroutine_synthesized.hpp)|模板头：pull_coroutine_synthesized|`0187`、`0346`、`0347`、`0352`|`0343`|
|0355|[`mars/boost/coroutine/detail/push_coroutine_impl.hpp`](../../../mars/boost/coroutine/detail/push_coroutine_impl.hpp)|模板头：push_coroutine_impl|`0086`、`0187`、`0346`、`0347`、`0349`、`0350`、`0365`、`0366`、`0491`、`2507`、`2649`|`0343`、`0356`、`0357`|
|0356|[`mars/boost/coroutine/detail/push_coroutine_object.hpp`](../../../mars/boost/coroutine/detail/push_coroutine_object.hpp)|模板头：push_coroutine_context|`0086`、`0187`、`0346`、`0347`、`0349`、`0351`、`0355`、`0365`、`0366`、`0367`、`0373`、`0378`、`0491`、`0790`|`0343`|
|0357|[`mars/boost/coroutine/detail/push_coroutine_synthesized.hpp`](../../../mars/boost/coroutine/detail/push_coroutine_synthesized.hpp)|模板头：push_coroutine_synthesized|`0187`、`0346`、`0347`、`0355`|`0343`|
|0358|[`mars/boost/coroutine/detail/setup.hpp`](../../../mars/boost/coroutine/detail/setup.hpp)|模板头：setup|`0086`、`0187`、`0344`、`0347`、`0349`、`0790`、`2536`、`2578`、`2599`|`0365`|
|0359|[`mars/boost/coroutine/detail/symmetric_coroutine_call.hpp`](../../../mars/boost/coroutine/detail/symmetric_coroutine_call.hpp)|模板头：symmetric_coroutine_call|`0086`、`0187`、`0344`、`0346`、`0351`、`0360`、`0361`、`0362`、`0372`、`0373`、`0790`、`2657`|`0376`|
|0360|[`mars/boost/coroutine/detail/symmetric_coroutine_impl.hpp`](../../../mars/boost/coroutine/detail/symmetric_coroutine_impl.hpp)|模板头：symmetric_coroutine_impl|`0086`、`0187`、`0346`、`0347`、`0349`、`0350`、`0351`、`0363`、`0366`、`0373`、`0378`、`2649`|`0359`、`0361`|
|0361|[`mars/boost/coroutine/detail/symmetric_coroutine_object.hpp`](../../../mars/boost/coroutine/detail/symmetric_coroutine_object.hpp)|模板头：destroy|`0086`、`0187`、`0346`、`0349`、`0351`、`0360`、`0362`、`0366`、`0373`、`0790`|`0359`|
|0362|[`mars/boost/coroutine/detail/symmetric_coroutine_yield.hpp`](../../../mars/boost/coroutine/detail/symmetric_coroutine_yield.hpp)|模板头：symmetric_coroutine_yield|`algorithm`、`0086`、`0187`、`0346`、`0366`、`0790`、`2507`、`2599`、`2656`、`2657`|`0359`、`0361`、`0376`|
|0363|[`mars/boost/coroutine/detail/trampoline.hpp`](../../../mars/boost/coroutine/detail/trampoline.hpp)|模板头：trampoline|`0086`、`0187`、`0300`、`0346`、`0348`、`0378`|`0360`|
|0364|[`mars/boost/coroutine/detail/trampoline_pull.hpp`](../../../mars/boost/coroutine/detail/trampoline_pull.hpp)|模板头：trampoline_pull|`0086`、`0187`、`0300`、`0346`、`0348`、`0378`|`0352`、`0353`|
|0365|[`mars/boost/coroutine/detail/trampoline_push.hpp`](../../../mars/boost/coroutine/detail/trampoline_push.hpp)|模板头：trampoline_push|`cstddef`、`0086`、`0187`、`0300`、`0346`、`0348`、`0349`、`0350`、`0358`、`0366`、`0367`、`0378`、`0491`、`0790`|`0355`、`0356`|

## mars/boost/coroutine · Boost 模板与平台实现 / 协程切换

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0366|[`mars/boost/coroutine/exceptions.hpp`](../../../mars/boost/coroutine/exceptions.hpp)|模板头：forced_unwind|`0187`、`0346`、`0458`、`2343`、`2344`、`2566`、`stdexcept`、`string`|`0342`、`0343`、`0352`、`0353`、`0355`、`0356`、`0360`、`0361`、`0362`、`0365`、`0724`|
|0367|[`mars/boost/coroutine/flags.hpp`](../../../mars/boost/coroutine/flags.hpp)|模板头：flags|—|`0342`、`0344`、`0353`、`0356`、`0365`|

## mars/boost/coroutine/posix · Boost 模板与平台实现 / 协程切换 / posix

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0368|[`mars/boost/coroutine/posix/protected_stack_allocator.hpp`](../../../mars/boost/coroutine/posix/protected_stack_allocator.hpp)|模板头：basic_protected_stack_allocator|`cmath`、`cstddef`、`fcntl.h`、`0086`、`0187`、`0346`、`0373`、`0374`、`new`、`sys/mman.h`、`sys/stat.h`、`unistd.h`、`valgrind/valgrind.h`|`0370`|
|0369|[`mars/boost/coroutine/posix/segmented_stack_allocator.hpp`](../../../mars/boost/coroutine/posix/segmented_stack_allocator.hpp)|模板头：basic_segmented_stack_allocator|`cstddef`、`0187`、`0346`、`0373`、`0374`、`new`|`0371`|

## mars/boost/coroutine · Boost 模板与平台实现 / 协程切换

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0370|[`mars/boost/coroutine/protected_stack_allocator.hpp`](../../../mars/boost/coroutine/protected_stack_allocator.hpp)|模板头：protected_stack_allocator|`0187`、`0368`、`0377`|`0342`|
|0371|[`mars/boost/coroutine/segmented_stack_allocator.hpp`](../../../mars/boost/coroutine/segmented_stack_allocator.hpp)|模板头：segmented_stack_allocator|`0187`、`0369`|`0342`、`0372`|
|0372|[`mars/boost/coroutine/stack_allocator.hpp`](../../../mars/boost/coroutine/stack_allocator.hpp)|模板头：stack_allocator|`cstddef`、`0187`、`0296`、`0371`、`0375`|`0342`、`0343`、`0344`、`0359`|
|0373|[`mars/boost/coroutine/stack_context.hpp`](../../../mars/boost/coroutine/stack_context.hpp)|模板头：stack_context|`cstddef`、`0187`、`0346`|`0342`、`0343`、`0347`、`0351`、`0353`、`0356`、`0359`、`0360`、`0361`、`0368`、`0369`、`0375`、`0726`|
|0374|[`mars/boost/coroutine/stack_traits.hpp`](../../../mars/boost/coroutine/stack_traits.hpp)|模板头：stack_traits|`cstddef`、`0187`、`0346`|`0342`、`0368`、`0369`、`0375`、`0377`、`0725`、`0726`|
|0375|[`mars/boost/coroutine/standard_stack_allocator.hpp`](../../../mars/boost/coroutine/standard_stack_allocator.hpp)|模板头：basic_standard_stack_allocator|`cstddef`、`cstdlib`、`0086`、`0187`、`0346`、`0373`、`0374`、`2507`、`new`、`valgrind/valgrind.h`|`0342`、`0372`|
|0376|[`mars/boost/coroutine/symmetric_coroutine.hpp`](../../../mars/boost/coroutine/symmetric_coroutine.hpp)|模板头：symmetric_coroutine|`0187`、`0359`、`0362`|`0345`|

## mars/boost/coroutine/windows · Boost 模板与平台实现 / 协程切换 / Windows 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0377|[`mars/boost/coroutine/windows/protected_stack_allocator.hpp`](../../../mars/boost/coroutine/windows/protected_stack_allocator.hpp)|模板头：basic_protected_stack_allocator|`cmath`、`cstddef`、`0187`、`0346`、`0374`、`new`、`windows.h`|`0370`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0378|[`mars/boost/cstdint.hpp`](../../../mars/boost/cstdint.hpp)|模板头：cstdint|`inttypes.h`、`limits.h`、`0187`、`0756`、`stddef.h`、`stdint.h`|`0079`、`0092`、`0106`、`0117`、`0123`、`0127`、`0131`、`0172`、`0293`、`0300`、`0301`、`0302`、`0303`、`0304`、`0305`、`0306`、`0307`、`0308`、`0309`、`0310`、`0353`、`0356`、`0360`、`0363`、`0364`、`0365`、`0382`、`0398`、`0402`、`0420`、`0425`、`0435`、`0437`、`0445`、`0468`、`0497`、`0524`、`0527`、`0531`、`0539`、`0601`、`0604`、`0606`、`0616`、`0753`、`0760`、`0765`、`0769`、`1685`、`2030`、`2032`、`2035`、`2038`、`2159`、`2200`、`2205`、`2207`、`2208`、`2210`、`2212`、`2290`、`2343`、`2398`、`2464`、`2465`、`2506`、`2667`、`2940`|
|0379|[`mars/boost/current_function.hpp`](../../../mars/boost/current_function.hpp)|模板头：current_function_helper|—|`0086`、`0341`、`0484`、`2347`、`2507`|

## mars/boost/date_time · Boost 模板与平台实现 / date_time

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0380|[`mars/boost/date_time/adjust_functors.hpp`](../../../mars/boost/date_time/adjust_functors.hpp)|模板头：day_functor|`0384`、`0440`|`0407`、`0413`|
|0381|[`mars/boost/date_time/c_time.hpp`](../../../mars/boost/date_time/c_time.hpp)|模板头：c_time|`ctime`、`0382`、`2507`、`stdexcept`、`string`、`sys/time.h`、`time.h`|`0385`、`0399`、`0420`、`0423`、`0433`|
|0382|[`mars/boost/date_time/compiler_config.hpp`](../../../mars/boost/date_time/compiler_config.hpp)|模板头：compiler_config|`cstdlib`、`locale`、`0187`、`0194`、`0378`、`0419`、`0476`|`0381`、`0390`、`0391`、`0393`、`0396`、`0398`、`0400`、`0401`、`0409`、`0410`、`0414`、`0420`、`0425`、`0427`、`0435`、`0437`、`0439`、`0728`|
|0383|[`mars/boost/date_time/constrained_value.hpp`](../../../mars/boost/date_time/constrained_value.hpp)|模板头：constrained_value|`exception`、`0187`、`1475`、`2507`、`2574`、`stdexcept`|`0404`、`0405`、`0409`、`0410`、`0411`|
|0384|[`mars/boost/date_time/date.hpp`](../../../mars/boost/date_time/date.hpp)|模板头：date|`0431`、`0441`、`1688`|`0380`、`0393`、`0403`、`0413`|
|0385|[`mars/boost/date_time/date_clock_device.hpp`](../../../mars/boost/date_time/date_clock_device.hpp)|模板头：day_clock|`0381`|`0413`|
|0386|[`mars/boost/date_time/date_defs.hpp`](../../../mars/boost/date_time/date_defs.hpp)|模板头：date_defs|—|`0395`、`0397`、`0398`、`0409`、`0410`|
|0387|[`mars/boost/date_time/date_duration.hpp`](../../../mars/boost/date_time/date_duration.hpp)|模板头：date_duration|`0431`、`1688`|`0388`、`0406`|
|0388|[`mars/boost/date_time/date_duration_types.hpp`](../../../mars/boost/date_time/date_duration_types.hpp)|模板头：weeks_duration|`0387`、`0417`、`0431`|`0406`、`0407`|
|0389|[`mars/boost/date_time/date_format_simple.hpp`](../../../mars/boost/date_time/date_format_simple.hpp)|模板头：simple_format|`0421`|`0400`、`0401`、`0728`|
|0390|[`mars/boost/date_time/date_formatting.hpp`](../../../mars/boost/date_time/date_formatting.hpp)|模板头：month_formatter|`iomanip`、`0382`、`0418`、`sstream`、`string`|`0400`|
|0391|[`mars/boost/date_time/date_formatting_limited.hpp`](../../../mars/boost/date_time/date_formatting_limited.hpp)|模板头：month_formatter|`iomanip`、`0382`、`0418`、`sstream`、`string`|`0400`、`0401`|
|0392|[`mars/boost/date_time/date_formatting_locales.hpp`](../../../mars/boost/date_time/date_formatting_locales.hpp)|模板头：ostream_month_formatter|`iomanip`、`0395`、`0418`、`0419`、`0421`、`sstream`|`0408`|
|0393|[`mars/boost/date_time/date_generators.hpp`](../../../mars/boost/date_time/date_generators.hpp)|模板头：year_based_generator|`0382`、`0384`、`2507`、`sstream`、`stdexcept`|`0397`、`0413`、`0727`|
|0394|[`mars/boost/date_time/date_iterator.hpp`](../../../mars/boost/date_time/date_iterator.hpp)|模板头：date_itr_base|`iterator`|`0413`|
|0395|[`mars/boost/date_time/date_names_put.hpp`](../../../mars/boost/date_time/date_names_put.hpp)|模板头：date_names_put|`locale`、`0386`、`0419`、`0421`、`0431`、`0639`|`0392`|
|0396|[`mars/boost/date_time/date_parsing.hpp`](../../../mars/boost/date_time/date_parsing.hpp)|模板头：convert_to_lower|`algorithm`、`cctype`、`iterator`、`locale`、`0382`、`0421`、`0639`、`2510`、`string`|`0414`、`0728`|
|0397|[`mars/boost/date_time/dst_rules.hpp`](../../../mars/boost/date_time/dst_rules.hpp)|模板头：dst_calculator|`0386`、`0393`、`0422`、`stdexcept`|`0428`|
|0398|[`mars/boost/date_time/filetime_functions.hpp`](../../../mars/boost/date_time/filetime_functions.hpp)|模板头：FILETIME|`0378`、`0382`、`0386`、`0432`、`windows.h`|`0420`、`0423`|

## mars/boost/date_time/gregorian · Boost 模板与平台实现 / date_time / gregorian

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0399|[`mars/boost/date_time/gregorian/conversion.hpp`](../../../mars/boost/date_time/gregorian/conversion.hpp)|模板头：to_tm|`cstring`、`0381`、`0413`、`0431`、`2507`、`stdexcept`、`string`|`0423`|
|0400|[`mars/boost/date_time/gregorian/formatters.hpp`](../../../mars/boost/date_time/gregorian/formatters.hpp)|模板头：to_simple_string_type|`0382`、`0389`、`0390`、`0391`、`0413`、`0418`|`0728`|
|0401|[`mars/boost/date_time/gregorian/formatters_limited.hpp`](../../../mars/boost/date_time/gregorian/formatters_limited.hpp)|模板头：to_simple_string|`0382`、`0389`、`0391`、`0413`、`0418`|`0728`|
|0402|[`mars/boost/date_time/gregorian/greg_calendar.hpp`](../../../mars/boost/date_time/gregorian/greg_calendar.hpp)|模板头：gregorian_calendar|`0378`、`0405`、`0410`、`0412`、`0415`、`0417`|`0403`、`0413`|
|0403|[`mars/boost/date_time/gregorian/greg_date.hpp`](../../../mars/boost/date_time/gregorian/greg_date.hpp)|模板头：date|`0384`、`0402`、`0406`、`0431`、`2507`|`0407`、`0413`|
|0404|[`mars/boost/date_time/gregorian/greg_day.hpp`](../../../mars/boost/date_time/gregorian/greg_day.hpp)|模板头：bad_day_of_month|`0383`、`stdexcept`、`string`|`0412`|
|0405|[`mars/boost/date_time/gregorian/greg_day_of_year.hpp`](../../../mars/boost/date_time/gregorian/greg_day_of_year.hpp)|模板头：bad_day_of_year|`0383`、`stdexcept`、`string`|`0402`|
|0406|[`mars/boost/date_time/gregorian/greg_duration.hpp`](../../../mars/boost/date_time/gregorian/greg_duration.hpp)|模板头：date_duration|`0387`、`0388`、`0417`、`0431`|`0403`、`0407`、`0413`|
|0407|[`mars/boost/date_time/gregorian/greg_duration_types.hpp`](../../../mars/boost/date_time/gregorian/greg_duration_types.hpp)|模板头：greg_durations_config|`0380`、`0388`、`0403`、`0406`、`0417`|`0413`、`0424`|
|0408|[`mars/boost/date_time/gregorian/greg_facet.hpp`](../../../mars/boost/date_time/gregorian/greg_facet.hpp)|模板头：greg_facet_config|`exception`、`iostream`、`locale`、`0336`、`0392`、`0413`、`0414`、`memory`、`string`|`0728`|
|0409|[`mars/boost/date_time/gregorian/greg_month.hpp`](../../../mars/boost/date_time/gregorian/greg_month.hpp)|模板头：bad_month|`algorithm`、`cctype`、`map`、`0382`、`0383`、`0386`、`2219`、`stdexcept`、`string`|`0412`、`0728`、`0729`|
|0410|[`mars/boost/date_time/gregorian/greg_weekday.hpp`](../../../mars/boost/date_time/gregorian/greg_weekday.hpp)|模板头：bad_weekday|`0382`、`0383`、`0386`、`stdexcept`、`string`|`0402`、`0730`|
|0411|[`mars/boost/date_time/gregorian/greg_year.hpp`](../../../mars/boost/date_time/gregorian/greg_year.hpp)|模板头：bad_year|`0383`、`stdexcept`、`string`|`0412`|
|0412|[`mars/boost/date_time/gregorian/greg_ymd.hpp`](../../../mars/boost/date_time/gregorian/greg_ymd.hpp)|模板头：greg_ymd|`0404`、`0409`、`0411`、`0431`、`0441`|`0402`|
|0413|[`mars/boost/date_time/gregorian/gregorian_types.hpp`](../../../mars/boost/date_time/gregorian/gregorian_types.hpp)|模板头：gregorian_types|`0380`、`0384`、`0385`、`0393`、`0394`、`0402`、`0403`、`0406`、`0407`、`0422`|`0399`、`0400`、`0401`、`0408`、`0414`、`0425`|
|0414|[`mars/boost/date_time/gregorian/parsers.hpp`](../../../mars/boost/date_time/gregorian/parsers.hpp)|模板头：from_string|`0382`、`0396`、`0413`、`0421`、`sstream`、`string`|`0408`、`0728`|

## mars/boost/date_time · Boost 模板与平台实现 / date_time

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0415|[`mars/boost/date_time/gregorian_calendar.hpp`](../../../mars/boost/date_time/gregorian_calendar.hpp)|模板头：gregorian_calendar_base|`0416`|`0402`|
|0416|[`mars/boost/date_time/gregorian_calendar.ipp`](../../../mars/boost/date_time/gregorian_calendar.ipp)|内联实现：gregorian_calendar_base<ymd_type_,date_int_type_>::day_of_week|—|`0415`|
|0417|[`mars/boost/date_time/int_adapter.hpp`](../../../mars/boost/date_time/int_adapter.hpp)|模板头：int_adapter|`0187`、`0419`、`0431`、`0756`、`ostream`|`0388`、`0402`、`0406`、`0407`、`0437`|
|0418|[`mars/boost/date_time/iso_format.hpp`](../../../mars/boost/date_time/iso_format.hpp)|模板头：iso_format_base|`0421`|`0390`、`0391`、`0392`、`0400`、`0401`|
|0419|[`mars/boost/date_time/locale_config.hpp`](../../../mars/boost/date_time/locale_config.hpp)|模板头：locale_config|`0187`、`0476`|`0382`、`0392`、`0395`、`0417`|
|0420|[`mars/boost/date_time/microsec_time_clock.hpp`](../../../mars/boost/date_time/microsec_time_clock.hpp)|模板头：microsec_clock|`0378`、`0381`、`0382`、`0398`、`0433`、`0476`、`2219`|`0428`、`2488`|
|0421|[`mars/boost/date_time/parse_format_base.hpp`](../../../mars/boost/date_time/parse_format_base.hpp)|模板头：parse_format_base|—|`0389`、`0392`、`0395`、`0396`、`0414`、`0418`|
|0422|[`mars/boost/date_time/period.hpp`](../../../mars/boost/date_time/period.hpp)|模板头：period|`1688`|`0397`、`0413`、`0430`|

## mars/boost/date_time/posix_time · Boost 模板与平台实现 / date_time / posix_time

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0423|[`mars/boost/date_time/posix_time/conversion.hpp`](../../../mars/boost/date_time/posix_time/conversion.hpp)|模板头：from_time_t|`cstring`、`0381`、`0398`、`0399`、`0426`、`0429`、`0437`|`0753`、`2467`、`2472`、`2506`、`2940`|
|0424|[`mars/boost/date_time/posix_time/date_duration_operators.hpp`](../../../mars/boost/date_time/posix_time/date_duration_operators.hpp)|模板头：operator+|`0407`、`0429`|`0428`|
|0425|[`mars/boost/date_time/posix_time/posix_time_config.hpp`](../../../mars/boost/date_time/posix_time/posix_time_config.hpp)|模板头：time_duration|`cstdlib`、`0219`、`0378`、`0382`、`0413`、`0435`、`0437`、`0440`、`0756`|`0426`、`0427`|
|0426|[`mars/boost/date_time/posix_time/posix_time_duration.hpp`](../../../mars/boost/date_time/posix_time/posix_time_duration.hpp)|模板头：hours|`0425`|`0423`、`0428`、`0430`、`2462`|
|0427|[`mars/boost/date_time/posix_time/posix_time_system.hpp`](../../../mars/boost/date_time/posix_time/posix_time_system.hpp)|模板头：posix_time_system|`0382`、`0425`、`0438`、`0439`|`0428`、`0429`|
|0428|[`mars/boost/date_time/posix_time/posix_time_types.hpp`](../../../mars/boost/date_time/posix_time/posix_time_types.hpp)|模板头：posix_time_types|`0397`、`0420`、`0424`、`0426`、`0427`、`0429`、`0430`、`0433`、`0436`|`2488`|
|0429|[`mars/boost/date_time/posix_time/ptime.hpp`](../../../mars/boost/date_time/posix_time/ptime.hpp)|模板头：ptime|`0427`、`0432`|`0423`、`0424`、`0428`、`0430`|
|0430|[`mars/boost/date_time/posix_time/time_period.hpp`](../../../mars/boost/date_time/posix_time/time_period.hpp)|模板头：time_period|`0422`、`0426`、`0429`|`0428`|

## mars/boost/date_time · Boost 模板与平台实现 / date_time

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0431|[`mars/boost/date_time/special_defs.hpp`](../../../mars/boost/date_time/special_defs.hpp)|模板头：special_defs|—|`0384`、`0387`、`0388`、`0395`、`0399`、`0403`、`0406`、`0412`、`0417`、`0432`、`0435`、`0439`、`0729`|
|0432|[`mars/boost/date_time/time.hpp`](../../../mars/boost/date_time/time.hpp)|模板头：base_time|`0431`、`0434`、`1688`、`string`|`0398`、`0429`|
|0433|[`mars/boost/date_time/time_clock.hpp`](../../../mars/boost/date_time/time_clock.hpp)|模板头：second_clock|`0381`、`2219`|`0420`、`0428`、`2488`|
|0434|[`mars/boost/date_time/time_defs.hpp`](../../../mars/boost/date_time/time_defs.hpp)|模板头：time_defs|—|`0432`、`0435`、`0437`、`0438`|
|0435|[`mars/boost/date_time/time_duration.hpp`](../../../mars/boost/date_time/time_duration.hpp)|模板头：time_duration|`0378`、`0382`、`0431`、`0434`、`1688`、`2337`|`0425`|
|0436|[`mars/boost/date_time/time_iterator.hpp`](../../../mars/boost/date_time/time_iterator.hpp)|模板头：time_itr|—|`0428`|
|0437|[`mars/boost/date_time/time_resolution_traits.hpp`](../../../mars/boost/date_time/time_resolution_traits.hpp)|模板头：time_resolution_traits_bi32_impl|`0378`、`0382`、`0417`、`0434`|`0423`、`0425`|
|0438|[`mars/boost/date_time/time_system_counted.hpp`](../../../mars/boost/date_time/time_system_counted.hpp)|模板头：counted_time_rep|`0434`、`string`|`0427`|
|0439|[`mars/boost/date_time/time_system_split.hpp`](../../../mars/boost/date_time/time_system_split.hpp)|模板头：split_timedate_system|`0382`、`0431`、`string`|`0427`|
|0440|[`mars/boost/date_time/wrapping_int.hpp`](../../../mars/boost/date_time/wrapping_int.hpp)|模板头：wrapping_int|—|`0380`、`0425`|
|0441|[`mars/boost/date_time/year_month_day.hpp`](../../../mars/boost/date_time/year_month_day.hpp)|模板头：year_month_day_base|—|`0384`、`0412`|

## mars/boost/detail · Boost 模板与平台实现 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0442|[`mars/boost/detail/atomic_redef_macros.hpp`](../../../mars/boost/detail/atomic_redef_macros.hpp)|模板头：atomic_redef_macros|—|`2432`|
|0443|[`mars/boost/detail/atomic_undef_macros.hpp`](../../../mars/boost/detail/atomic_undef_macros.hpp)|模板头：atomic_undef_macros|—|`2432`|
|0444|[`mars/boost/detail/basic_pointerbuf.hpp`](../../../mars/boost/detail/basic_pointerbuf.hpp)|模板头：basic_pointerbuf|`0187`、`streambuf`|`0642`|
|0445|[`mars/boost/detail/bitmask.hpp`](../../../mars/boost/detail/bitmask.hpp)|模板头：bitmask|`0378`|`0497`|
|0446|[`mars/boost/detail/call_traits.hpp`](../../../mars/boost/detail/call_traits.hpp)|模板头：ct_imp2|`cstddef`、`0187`、`0476`、`2570`、`2583`、`2595`|`0150`|
|0447|[`mars/boost/detail/container_fwd.hpp`](../../../mars/boost/detail/container_fwd.hpp)|模板头：container_fwd|`bitset`、`complex`、`cstddef`、`deque`、`list`、`map`、`0187`、`0476`、`set`、`string`、`vector`|`0526`|
|0448|[`mars/boost/detail/endian.hpp`](../../../mars/boost/detail/endian.hpp)|模板头：endian|`1786`|`0760`|
|0449|[`mars/boost/detail/fenv.hpp`](../../../mars/boost/detail/fenv.hpp)|模板头：fenv|`../include/fenv.h`、`bits/fenv.h`、`features.h`、`fenv.h`、`0187`、`stdio.h`|`0765`|
|0450|[`mars/boost/detail/indirect_traits.hpp`](../../../mars/boost/detail/indirect_traits.hpp)|模板头：is_reference_to_const|`0476`、`0800`、`0878`、`1446`、`1462`、`1475`、`1549`、`2575`、`2576`、`2586`、`2590`、`2591`、`2595`、`2597`、`2606`、`2612`、`2614`、`2615`|`0629`|
|0451|[`mars/boost/detail/interlocked.hpp`](../../../mars/boost/detail/interlocked.hpp)|模板头：interlocked|`intrin.h`、`0187`、`windows.h`|`2494`、`2496`、`2499`、`2501`、`2504`|
|0452|[`mars/boost/detail/is_xxx.hpp`](../../../mars/boost/detail/is_xxx.hpp)|模板头：is_xxx|`0187`、`1446`、`1897`|`1717`|
|0453|[`mars/boost/detail/iterator.hpp`](../../../mars/boost/detail/iterator.hpp)|模板头：iterator|`iterator`|`0069`、`0070`、`0085`、`0566`、`0631`、`0632`、`0633`、`0635`、`2146`|
|0454|[`mars/boost/detail/lcast_precision.hpp`](../../../mars/boost/detail/lcast_precision.hpp)|模板头：lcast_abstract_stub|`climits`、`ios`、`limits`、`0086`、`0187`、`0540`、`1475`、`2337`、`2569`|`0641`|
|0455|[`mars/boost/detail/lightweight_mutex.hpp`](../../../mars/boost/detail/lightweight_mutex.hpp)|模板头：lightweight_mutex|`2279`|`0745`|
|0456|[`mars/boost/detail/no_exceptions_support.hpp`](../../../mars/boost/detail/no_exceptions_support.hpp)|模板头：no_exceptions_support|`0336`|`0353`、`0519`、`0562`、`0604`、`0744`、`0773`、`1661`、`2690`|
|0457|[`mars/boost/detail/reference_content.hpp`](../../../mars/boost/detail/reference_content.hpp)|模板头：reference_content|`0187`、`1446`、`1659`、`2556`|`1691`、`2681`、`2690`|
|0458|[`mars/boost/detail/scoped_enum_emulation.hpp`](../../../mars/boost/detail/scoped_enum_emulation.hpp)|模板头：scoped_enum_emulation|`0339`|`0366`、`0497`|
|0459|[`mars/boost/detail/sp_typeinfo.hpp`](../../../mars/boost/detail/sp_typeinfo.hpp)|模板头：sp_typeinfo|`0341`|`0517`、`2288`、`2289`、`2290`、`2291`、`2292`、`2293`、`2294`、`2295`、`2296`、`2297`、`2298`、`2299`、`2300`、`2301`、`2302`、`2303`、`2304`、`2305`、`2306`|
|0460|[`mars/boost/detail/templated_streams.hpp`](../../../mars/boost/detail/templated_streams.hpp)|模板头：templated_streams|`0187`|`0146`、`2686`|
|0461|[`mars/boost/detail/utf8_codecvt_facet.hpp`](../../../mars/boost/detail/utf8_codecvt_facet.hpp)|模板头：utf8_codecvt_facet|`cstddef`、`cwchar`、`locale`、`0187`、`0476`|`0462`、`0495`|
|0462|[`mars/boost/detail/utf8_codecvt_facet.ipp`](../../../mars/boost/detail/utf8_codecvt_facet.ipp)|内联实现：std::codecvt_base::result utf8_codecvt_facet::do_in|`cassert`、`cstdlib`、`0187`、`0461`、`0756`|`0740`|

## mars/boost/detail/winapi · Boost 模板与平台实现 / 内部实现 / winapi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0463|[`mars/boost/detail/winapi/GetCurrentProcess.hpp`](../../../mars/boost/detail/winapi/GetCurrentProcess.hpp)|模板头：GetCurrentProcess|`0468`|`0167`、`0472`|
|0464|[`mars/boost/detail/winapi/GetCurrentThread.hpp`](../../../mars/boost/detail/winapi/GetCurrentThread.hpp)|模板头：GetCurrentThread|`0468`|`0168`、`0473`|
|0465|[`mars/boost/detail/winapi/GetLastError.hpp`](../../../mars/boost/detail/winapi/GetLastError.hpp)|模板头：GetLastError|`0468`|`0166`、`0167`、`0168`|
|0466|[`mars/boost/detail/winapi/GetProcessTimes.hpp`](../../../mars/boost/detail/winapi/GetProcessTimes.hpp)|模板头：GetProcessTimes|`0468`、`0469`、`0474`|`0167`|
|0467|[`mars/boost/detail/winapi/GetThreadTimes.hpp`](../../../mars/boost/detail/winapi/GetThreadTimes.hpp)|模板头：GetThreadTimes|`0468`、`0474`|`0168`|
|0468|[`mars/boost/detail/winapi/basic_types.hpp`](../../../mars/boost/detail/winapi/basic_types.hpp)|模板头：匿名@208|`cstdarg`、`kfuncs.h`、`0378`、`0469`、`windows.h`、`winerror.h`|`0463`、`0464`、`0465`、`0466`、`0467`、`0470`、`0472`、`0473`、`0474`、`0475`|
|0469|[`mars/boost/detail/winapi/config.hpp`](../../../mars/boost/detail/winapi/config.hpp)|模板头：config|`_mingw.h`、`0187`|`0466`、`0468`、`0471`|
|0470|[`mars/boost/detail/winapi/crypt.hpp`](../../../mars/boost/detail/winapi/crypt.hpp)|模板头：crypt_enum_providers|`0468`、`0471`、`wincrypt.h`|`2665`|

## mars/boost/detail/winapi/detail · Boost 模板与平台实现 / 内部实现 / winapi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0471|[`mars/boost/detail/winapi/detail/cast_ptr.hpp`](../../../mars/boost/detail/winapi/detail/cast_ptr.hpp)|模板头：cast_ptr|`0469`|`0470`|

## mars/boost/detail/winapi · Boost 模板与平台实现 / 内部实现 / winapi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0472|[`mars/boost/detail/winapi/process.hpp`](../../../mars/boost/detail/winapi/process.hpp)|模板头：process|`0463`、`0468`|`2665`|
|0473|[`mars/boost/detail/winapi/thread.hpp`](../../../mars/boost/detail/winapi/thread.hpp)|模板头：thread|`0464`、`0468`|`2665`|
|0474|[`mars/boost/detail/winapi/time.hpp`](../../../mars/boost/detail/winapi/time.hpp)|模板头：GetSystemTime|`0468`、`1850`|`0166`、`0466`、`0467`|
|0475|[`mars/boost/detail/winapi/timers.hpp`](../../../mars/boost/detail/winapi/timers.hpp)|模板头：QueryPerformanceCounter|`0468`|`0166`、`2665`|

## mars/boost/detail · Boost 模板与平台实现 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0476|[`mars/boost/detail/workaround.hpp`](../../../mars/boost/detail/workaround.hpp)|模板头：workaround|`0187`|`0065`、`0085`、`0135`、`0140`、`0172`、`0177`、`0183`、`0185`、`0186`、`0296`、`0329`、`0336`、`0338`、`0346`、`0382`、`0419`、`0420`、`0446`、`0447`、`0450`、`0461`、`0493`、`0501`、`0517`、`0528`、`0534`、`0557`、`0562`、`0563`、`0572`、`0573`、`0574`、`0580`、`0583`、`0588`、`0589`、`0599`、`0602`、`0603`、`0604`、`0606`、`0607`、`0609`、`0610`、`0613`、`0614`、`0615`、`0619`、`0621`、`0623`、`0626`、`0628`、`0632`、`0635`、`0642`、`0644`、`0647`、`0735`、`0765`、`0851`、`1668`、`1669`、`1688`、`1695`、`1696`、`1700`、`1704`、`1714`、`1715`、`1716`、`2031`、`2129`、`2135`、`2144`、`2157`、`2183`、`2185`、`2202`、`2214`、`2224`、`2285`、`2306`、`2323`、`2325`、`2332`、`2333`、`2334`、`2335`、`2337`、`2382`、`2448`、`2451`、`2507`、`2508`、`2511`、`2525`、`2528`、`2542`、`2566`、`2572`、`2577`、`2579`、`2580`、`2581`、`2590`、`2591`、`2593`、`2596`、`2609`、`2611`、`2612`、`2613`、`2615`、`2616`、`2618`、`2619`、`2626`、`2659`、`2670`、`2672`、`2675`、`2683`、`2689`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0477|[`mars/boost/enable_shared_from_this.hpp`](../../../mars/boost/enable_shared_from_this.hpp)|模板头：enable_shared_from_this|`2324`|`2262`、`2432`、`2470`、`4215`|

## mars/boost/exception · Boost 模板与平台实现 / exception

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0478|[`mars/boost/exception/current_exception_cast.hpp`](../../../mars/boost/exception/current_exception_cast.hpp)|模板头：current_exception_cast()|—|`0485`|

## mars/boost/exception/detail · Boost 模板与平台实现 / exception / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0479|[`mars/boost/exception/detail/clone_current_exception.hpp`](../../../mars/boost/exception/detail/clone_current_exception.hpp)|模板头：clone_current_exception|—|`0733`|
|0480|[`mars/boost/exception/detail/error_info_impl.hpp`](../../../mars/boost/exception/detail/error_info_impl.hpp)|模板头：error_info_base|`string`|`0487`、`0488`|
|0481|[`mars/boost/exception/detail/exception_ptr.hpp`](../../../mars/boost/exception/detail/exception_ptr.hpp)|模板头：exception_ptr|`ios`、`0187`、`0331`、`0484`、`0485`、`0486`、`0488`、`2219`、`new`、`stdexcept`、`stdlib.h`|`0491`|
|0482|[`mars/boost/exception/detail/is_output_streamable.hpp`](../../../mars/boost/exception/detail/is_output_streamable.hpp)|模板头：partial_ordering_helper1|`ostream`|`0489`|
|0483|[`mars/boost/exception/detail/object_hex_dump.hpp`](../../../mars/boost/exception/detail/object_hex_dump.hpp)|模板头：object_hex_dump|`cstdlib`、`iomanip`、`ios`、`0484`、`sstream`、`string`|`0490`|
|0484|[`mars/boost/exception/detail/type_info.hpp`](../../../mars/boost/exception/detail/type_info.hpp)|模板头：type_info_|`0187`、`0331`、`0341`、`0379`、`string`|`0481`、`0483`、`0487`|

## mars/boost/exception · Boost 模板与平台实现 / exception

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0485|[`mars/boost/exception/diagnostic_information.hpp`](../../../mars/boost/exception/diagnostic_information.hpp)|模板头：current_exception_diagnostic_information|`exception`、`0187`、`0331`、`0478`、`0487`、`0488`、`2656`、`sstream`、`string`|`0481`|
|0486|[`mars/boost/exception/exception.hpp`](../../../mars/boost/exception/exception.hpp)|模板头：refcount_ptr|—|`0481`、`0487`、`0488`、`0733`、`2507`|
|0487|[`mars/boost/exception/get_error_info.hpp`](../../../mars/boost/exception/get_error_info.hpp)|模板头：get_info|`0480`、`0484`、`0486`、`2219`|`0485`|
|0488|[`mars/boost/exception/info.hpp`](../../../mars/boost/exception/info.hpp)|模板头：error_info_container_impl|`map`、`0187`、`0480`、`0486`、`0490`、`2219`|`0481`、`0485`|
|0489|[`mars/boost/exception/to_string.hpp`](../../../mars/boost/exception/to_string.hpp)|模板头：has_to_string_impl<T,true>|`0482`、`2656`、`sstream`|`0490`|
|0490|[`mars/boost/exception/to_string_stub.hpp`](../../../mars/boost/exception/to_string_stub.hpp)|模板头：to_string_dispatcher|`0086`、`0483`、`0489`|`0488`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0491|[`mars/boost/exception_ptr.hpp`](../../../mars/boost/exception_ptr.hpp)|模板头：exception_ptr|`0481`|`0352`、`0353`、`0355`、`0356`、`0365`、`2405`、`2425`、`2432`|
|0492|[`mars/boost/filesystem.hpp`](../../../mars/boost/filesystem.hpp)|模板头：filesystem|`0493`、`0494`、`0497`、`0498`、`0500`|`2811`、`3469`、`3471`、`3566`|

## mars/boost/filesystem · Boost 模板与平台实现 / filesystem

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0493|[`mars/boost/filesystem/config.hpp`](../../../mars/boost/filesystem/config.hpp)|模板头：config|`0187`、`0194`、`0476`、`2339`、`2507`|`0492`、`0495`、`0497`、`0498`、`0499`、`0734`、`0736`、`0737`、`0738`、`0740`、`0741`、`0742`|
|0494|[`mars/boost/filesystem/convenience.hpp`](../../../mars/boost/filesystem/convenience.hpp)|模板头：extension|`0187`、`0192`、`0193`、`0497`、`2343`|`0492`|

## mars/boost/filesystem/detail · Boost 模板与平台实现 / filesystem / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0495|[`mars/boost/filesystem/detail/utf8_codecvt_facet.hpp`](../../../mars/boost/filesystem/detail/utf8_codecvt_facet.hpp)|模板头：utf8_codecvt_facet|`0461`、`0493`|`0736`、`3491`、`3493`、`3566`|

## mars/boost/filesystem · Boost 模板与平台实现 / filesystem

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0496|[`mars/boost/filesystem/fstream.hpp`](../../../mars/boost/filesystem/fstream.hpp)|模板头：basic_filebuf|`fstream`、`iosfwd`、`0187`、`0192`、`0193`、`0498`|`0500`|
|0497|[`mars/boost/filesystem/operations.hpp`](../../../mars/boost/filesystem/operations.hpp)|模板头：space_info|`ctime`、`fstream`、`0086`、`0187`、`0192`、`0193`、`0336`、`0378`、`0445`、`0458`、`0493`、`0498`、`2136`、`2190`、`2219`、`2343`、`2344`、`2599`、`2656`、`stack`、`string`、`utility`、`vector`|`0492`、`0494`、`0500`、`0735`、`0736`、`0739`|
|0498|[`mars/boost/filesystem/path.hpp`](../../../mars/boost/filesystem/path.hpp)|模板头：path::iterator|`algorithm`、`cassert`、`cstring`、`iosfwd`、`iterator`、`locale`、`0187`、`0192`、`0193`、`0493`、`0499`、`0529`、`0556`、`0634`、`2219`、`2337`、`2343`、`2344`、`2588`、`stdexcept`、`string`|`0492`、`0496`、`0497`、`0736`、`0738`、`3491`、`3493`、`3566`|
|0499|[`mars/boost/filesystem/path_traits.hpp`](../../../mars/boost/filesystem/path_traits.hpp)|模板头：is_pathable|`cwchar`、`iterator`、`list`、`locale`、`0086`、`0187`、`0192`、`0193`、`0493`、`2343`、`2536`、`2571`、`2656`、`string`、`vector`|`0498`、`0734`、`0737`|
|0500|[`mars/boost/filesystem/string_file.hpp`](../../../mars/boost/filesystem/string_file.hpp)|模板头：save_string_file|`0496`、`0497`、`string`|`0492`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0501|[`mars/boost/function.hpp`](../../../mars/boost/function.hpp)|模板头：function|`functional`、`0476`、`0505`、`0506`、`0507`、`0508`、`0509`、`0510`、`0511`、`0512`、`0513`、`0514`、`0515`、`0516`、`1914`|`0026`、`0068`、`2221`、`2254`、`2257`、`2367`、`2409`、`2410`、`2432`、`2780`、`2810`、`3400`、`3439`、`3449`、`3455`、`3457`、`3463`、`3464`、`3466`、`3468`、`3482`、`3486`|

## mars/boost/function/detail · Boost 模板与平台实现 / function / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0502|[`mars/boost/function/detail/function_iterate.hpp`](../../../mars/boost/function/detail/function_iterate.hpp)|模板头：function_iterate|`0504`|—|
|0503|[`mars/boost/function/detail/gen_maybe_include.pl`](../../../mars/boost/function/detail/gen_maybe_include.pl)|工程文件：gen_maybe_include|—|—|
|0504|[`mars/boost/function/detail/maybe_include.hpp`](../../../mars/boost/function/detail/maybe_include.hpp)|模板头：maybe_include|`0519`|`0502`、`0506`、`0507`、`0508`、`0509`、`0510`、`0511`、`0512`、`0513`、`0514`、`0515`、`0516`|
|0505|[`mars/boost/function/detail/prologue.hpp`](../../../mars/boost/function/detail/prologue.hpp)|模板头：prologue|`algorithm`、`cassert`、`0187`、`0221`、`0517`、`0770`、`1870`、`1896`、`1897`、`1913`、`1965`、`2507`、`2588`、`2605`|`0501`、`0519`|

## mars/boost/function · Boost 模板与平台实现 / function

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0506|[`mars/boost/function/function0.hpp`](../../../mars/boost/function/function0.hpp)|模板头：function0|`0504`|`0501`|
|0507|[`mars/boost/function/function1.hpp`](../../../mars/boost/function/function1.hpp)|模板头：function1|`0504`|`0501`|
|0508|[`mars/boost/function/function10.hpp`](../../../mars/boost/function/function10.hpp)|模板头：function10|`0504`|`0501`|
|0509|[`mars/boost/function/function2.hpp`](../../../mars/boost/function/function2.hpp)|模板头：function2|`0504`|`0501`|
|0510|[`mars/boost/function/function3.hpp`](../../../mars/boost/function/function3.hpp)|模板头：function3|`0504`|`0501`|
|0511|[`mars/boost/function/function4.hpp`](../../../mars/boost/function/function4.hpp)|模板头：function4|`0504`|`0501`|
|0512|[`mars/boost/function/function5.hpp`](../../../mars/boost/function/function5.hpp)|模板头：function5|`0504`|`0501`|
|0513|[`mars/boost/function/function6.hpp`](../../../mars/boost/function/function6.hpp)|模板头：function6|`0504`|`0501`|
|0514|[`mars/boost/function/function7.hpp`](../../../mars/boost/function/function7.hpp)|模板头：function7|`0504`|`0501`|
|0515|[`mars/boost/function/function8.hpp`](../../../mars/boost/function/function8.hpp)|模板头：function8|`0504`|`0501`|
|0516|[`mars/boost/function/function9.hpp`](../../../mars/boost/function/function9.hpp)|模板头：function9|`0504`|`0501`|
|0517|[`mars/boost/function/function_base.hpp`](../../../mars/boost/function/function_base.hpp)|模板头：function_buffer|`cstring`、`0086`、`0187`、`0459`、`0476`、`0518`、`0520`、`0531`、`1446`、`1475`、`2215`、`2529`、`2531`、`2562`、`2563`、`2576`、`2588`、`2606`、`2656`、`memory`、`new`、`stdexcept`、`string`|`0505`|
|0518|[`mars/boost/function/function_fwd.hpp`](../../../mars/boost/function/function_fwd.hpp)|模板头：swap|`0187`|`0517`|
|0519|[`mars/boost/function/function_template.hpp`](../../../mars/boost/function/function_template.hpp)|模板头：BOOST_FUNCTION_FUNCTION_INVOKER|`0456`、`0505`、`0794`|`0504`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0520|[`mars/boost/function_equal.hpp`](../../../mars/boost/function_equal.hpp)|模板头：function_equal_impl|—|`0517`|
|0521|[`mars/boost/function_output_iterator.hpp`](../../../mars/boost/function_output_iterator.hpp)|模板头：function_output_iterator|`iterator`|`2229`|

## mars/boost/functional · Boost 模板与平台实现 / functional

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0522|[`mars/boost/functional/hash.hpp`](../../../mars/boost/functional/hash.hpp)|模板头：hash|`0527`|`2184`、`2398`|

## mars/boost/functional/hash/detail · Boost 模板与平台实现 / functional / hash / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0523|[`mars/boost/functional/hash/detail/float_functions.hpp`](../../../mars/boost/functional/hash/detail/float_functions.hpp)|模板头：call_ldexp|`0187`、`0219`|`0524`|
|0524|[`mars/boost/functional/hash/detail/hash_float.hpp`](../../../mars/boost/functional/hash/detail/hash_float.hpp)|模板头：enable_binary_hash|`cstring`、`0086`、`0187`、`0219`、`0378`、`0523`、`0525`、`0537`、`0756`、`2656`|`0527`|
|0525|[`mars/boost/functional/hash/detail/limits.hpp`](../../../mars/boost/functional/hash/detail/limits.hpp)|模板头：limits|`float.h`、`0187`、`0756`|`0524`|

## mars/boost/functional/hash · Boost 模板与平台实现 / functional / hash

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0526|[`mars/boost/functional/hash/extensions.hpp`](../../../mars/boost/functional/hash/extensions.hpp)|模板头：call_hash_impl|`array`、`0187`、`0447`、`0527`、`1976`、`1987`、`2337`、`2571`、`2656`、`memory`、`tuple`|`0527`|
|0527|[`mars/boost/functional/hash/hash.hpp`](../../../mars/boost/functional/hash/hash.hpp)|模板头：enable_hash_value|`functional`、`0378`、`0524`、`0526`、`0528`、`0756`、`2583`、`2588`、`2595`、`2656`、`string`、`typeindex`|`0522`、`0526`|
|0528|[`mars/boost/functional/hash/hash_fwd.hpp`](../../../mars/boost/functional/hash/hash_fwd.hpp)|模板头：hash_fwd|`cstddef`、`0187`、`0476`|`0527`、`0529`|

## mars/boost/functional · Boost 模板与平台实现 / functional

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0529|[`mars/boost/functional/hash_fwd.hpp`](../../../mars/boost/functional/hash_fwd.hpp)|模板头：hash_fwd|`0187`、`0528`|`0085`、`0498`、`2680`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0530|[`mars/boost/get_pointer.hpp`](../../../mars/boost/get_pointer.hpp)|模板头：get_pointer(T * p)|`0187`、`0222`|`0140`|
|0531|[`mars/boost/integer.hpp`](../../../mars/boost/integer.hpp)|模板头：int_fast_t|`0378`、`0539`、`0540`、`0756`、`2337`|`0517`、`0536`、`0642`、`2030`、`2037`|

## mars/boost/integer · Boost 模板与平台实现 / integer

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0532|[`mars/boost/integer/common_factor.hpp`](../../../mars/boost/integer/common_factor.hpp)|模板头：common_factor|`0533`、`0534`|—|
|0533|[`mars/boost/integer/common_factor_ct.hpp`](../../../mars/boost/integer/common_factor_ct.hpp)|模板头：static_gcd_helper_t|`0187`、`0539`|`0532`|
|0534|[`mars/boost/integer/common_factor_rt.hpp`](../../../mars/boost/integer/common_factor_rt.hpp)|模板头：gcd_evaluator|`climits`、`0187`、`0476`、`0539`、`0756`|`0532`、`2214`|
|0535|[`mars/boost/integer/integer_log2.hpp`](../../../mars/boost/integer/integer_log2.hpp)|模板头：max_pow2_less|`assert.h`、`climits`、`0187`、`0756`|`1720`|
|0536|[`mars/boost/integer/integer_mask.hpp`](../../../mars/boost/integer/integer_mask.hpp)|模板头：high_bit_mask_t|`climits`、`cstddef`、`0187`、`0531`、`0539`、`0756`|`2035`、`2038`|
|0537|[`mars/boost/integer/static_log2.hpp`](../../../mars/boost/integer/static_log2.hpp)|模板头：choose_initial_n|`0539`|`0524`、`2035`|
|0538|[`mars/boost/integer/static_min_max.hpp`](../../../mars/boost/integer/static_min_max.hpp)|模板头：static_signed_min|`0539`|—|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0539|[`mars/boost/integer_fwd.hpp`](../../../mars/boost/integer_fwd.hpp)|模板头：integer_fwd|`climits`、`cstddef`、`0187`、`0378`、`0756`|`0531`、`0533`、`0534`、`0536`、`0537`、`0538`|
|0540|[`mars/boost/integer_traits.hpp`](../../../mars/boost/integer_traits.hpp)|模板头：integer_traits|`limits.h`、`0187`、`0756`、`wchar.h`|`0172`、`0454`、`0531`、`0616`、`0620`、`0743`、`2024`、`2210`、`2212`|

## mars/boost/intrusive/detail · Boost 模板与平台实现 / intrusive / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0541|[`mars/boost/intrusive/detail/algorithm.hpp`](../../../mars/boost/intrusive/detail/algorithm.hpp)|模板头：algo_pred_equal|`0187`|`0264`|
|0542|[`mars/boost/intrusive/detail/config_begin.hpp`](../../../mars/boost/intrusive/detail/config_begin.hpp)|模板头：config_begin|`0187`|`0547`、`0549`、`0551`、`0554`|
|0543|[`mars/boost/intrusive/detail/config_end.hpp`](../../../mars/boost/intrusive/detail/config_end.hpp)|模板头：config_end|—|`0547`、`0549`、`0551`、`0554`|
|0544|[`mars/boost/intrusive/detail/has_member_function_callable_with.hpp`](../../../mars/boost/intrusive/detail/has_member_function_callable_with.hpp)|模板头：no_type|`cstddef`、`0778`、`0794`|`0260`|
|0545|[`mars/boost/intrusive/detail/iterator.hpp`](../../../mars/boost/intrusive/detail/iterator.hpp)|模板头：iterator|`cstddef`、`0187`、`0550`、`0779`、`0781`|`0272`、`0549`|
|0546|[`mars/boost/intrusive/detail/minimal_pair_header.hpp`](../../../mars/boost/intrusive/detail/minimal_pair_header.hpp)|模板头：minimal_pair_header|`bits/stl_pair.h`、`0187`、`utility`|`0278`|
|0547|[`mars/boost/intrusive/detail/mpl.hpp`](../../../mars/boost/intrusive/detail/mpl.hpp)|模板头：ls_zeros|`cstddef`、`0187`、`0542`、`0543`、`0785`|`0260`、`0276`、`0549`、`0554`|
|0548|[`mars/boost/intrusive/detail/pointer_element.hpp`](../../../mars/boost/intrusive/detail/pointer_element.hpp)|模板头：first_param|`0187`、`0552`|`0551`、`0554`|
|0549|[`mars/boost/intrusive/detail/reverse_iterator.hpp`](../../../mars/boost/intrusive/detail/reverse_iterator.hpp)|模板头：reverse_iterator|`0187`、`0542`、`0543`、`0545`、`0547`|`0274`|
|0550|[`mars/boost/intrusive/detail/std_fwd.hpp`](../../../mars/boost/intrusive/detail/std_fwd.hpp)|模板头：std_fwd|`0187`、`0783`、`0784`|`0545`|
|0551|[`mars/boost/intrusive/detail/to_raw_pointer.hpp`](../../../mars/boost/intrusive/detail/to_raw_pointer.hpp)|模板头：to_raw_pointer(T* p)|`0187`、`0542`、`0543`、`0548`|`0281`|
|0552|[`mars/boost/intrusive/detail/workaround.hpp`](../../../mars/boost/intrusive/detail/workaround.hpp)|模板头：workaround|`0187`|`0548`、`0553`、`0554`|

## mars/boost/intrusive · Boost 模板与平台实现 / intrusive

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0553|[`mars/boost/intrusive/pointer_rebind.hpp`](../../../mars/boost/intrusive/pointer_rebind.hpp)|模板头：pointer_has_rebind|`0187`、`0552`|`0554`|
|0554|[`mars/boost/intrusive/pointer_traits.hpp`](../../../mars/boost/intrusive/pointer_traits.hpp)|模板头：pointer_traits|`cstddef`、`0542`、`0543`、`0547`、`0548`、`0552`、`0553`|`0260`、`0273`、`0293`、`2374`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0555|[`mars/boost/intrusive_ptr.hpp`](../../../mars/boost/intrusive_ptr.hpp)|模板头：intrusive_ptr|`2325`|`0315`、`0316`、`2262`、`2495`、`2502`、`2760`、`2761`、`2763`|

## mars/boost/io/detail · Boost 模板与平台实现 / io / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0556|[`mars/boost/io/detail/quoted_manip.hpp`](../../../mars/boost/io/detail/quoted_manip.hpp)|模板头：quoted_proxy|`ios`、`iosfwd`、`iterator`、`0557`、`string`|`0498`|

## mars/boost/io · Boost 模板与平台实现 / io

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0557|[`mars/boost/io/ios_state.hpp`](../../../mars/boost/io/ios_state.hpp)|模板头：ios_flags_saver|`ios`、`locale`、`0476`、`0558`、`ostream`、`streambuf`、`string`|`0556`、`2347`、`2398`、`2668`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0558|[`mars/boost/io_fwd.hpp`](../../../mars/boost/io_fwd.hpp)|模板头：io_fwd|`iosfwd`|`0557`|

## mars/boost/iostreams · Boost 模板与平台实现 / iostreams

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0559|[`mars/boost/iostreams/categories.hpp`](../../../mars/boost/iostreams/categories.hpp)|模板头：any_tag|—|`0561`、`0562`、`0563`、`0566`、`0600`、`0601`、`0620`、`0621`、`0623`|
|0560|[`mars/boost/iostreams/char_traits.hpp`](../../../mars/boost/iostreams/char_traits.hpp)|模板头：char_traits<wchar_t>|`cstddef`、`cstdio`、`cwchar`、`0187`、`0569`、`0580`、`string`|`0568`、`0605`、`0619`|
|0561|[`mars/boost/iostreams/checked_operations.hpp`](../../../mars/boost/iostreams/checked_operations.hpp)|模板头：read_write_if_impl<input>|`0559`、`0573`、`0575`、`0579`、`0584`、`0586`、`0608`、`0617`、`0619`、`0620`、`0621`、`0623`、`2507`|`0568`|
|0562|[`mars/boost/iostreams/close.hpp`](../../../mars/boost/iostreams/close.hpp)|模板头：close_boost_stream|`0187`、`0456`、`0476`、`0559`、`0565`、`0573`、`0575`、`0588`、`0591`、`0596`、`0599`、`0607`、`0612`、`0621`、`1474`、`1475`、`2578`、`2588`、`2612`、`2615`|`0602`、`0611`|
|0563|[`mars/boost/iostreams/concepts.hpp`](../../../mars/boost/iostreams/concepts.hpp)|模板头：device|`0187`、`0476`、`0559`、`0583`、`0588`、`0616`、`2337`、`2578`|`0602`|
|0564|[`mars/boost/iostreams/constants.hpp`](../../../mars/boost/iostreams/constants.hpp)|模板头：constants|`0588`|`0603`、`0604`、`0605`、`0606`、`0613`|

## mars/boost/iostreams/detail/adapter · Boost 模板与平台实现 / iostreams / 内部实现 / adapter

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0565|[`mars/boost/iostreams/detail/adapter/non_blocking_adapter.hpp`](../../../mars/boost/iostreams/detail/adapter/non_blocking_adapter.hpp)|模板头：non_blocking_adapter|`0588`、`0619`、`0620`、`0621`、`0623`|`0562`、`0604`|
|0566|[`mars/boost/iostreams/detail/adapter/range_adapter.hpp`](../../../mars/boost/iostreams/detail/adapter/range_adapter.hpp)|模板头：range_adapter|`algorithm`、`cstddef`、`iosfwd`、`0086`、`0453`、`0559`、`0573`、`0575`、`0586`、`0616`、`1475`、`2507`、`2578`、`2656`|`0604`|

## mars/boost/iostreams/detail · Boost 模板与平台实现 / iostreams / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0567|[`mars/boost/iostreams/detail/bool_trait_def.hpp`](../../../mars/boost/iostreams/detail/bool_trait_def.hpp)|模板头：bool_trait_def|`0187`、`0595`、`0878`、`1446`、`1870`、`1976`、`2549`|`0589`、`0621`|
|0568|[`mars/boost/iostreams/detail/buffer.hpp`](../../../mars/boost/iostreams/detail/buffer.hpp)|模板头：basic_buffer|`algorithm`、`0187`、`0560`、`0561`、`0588`、`0619`、`0621`、`1475`、`2599`、`memory`|`0605`|
|0569|[`mars/boost/iostreams/detail/char_traits.hpp`](../../../mars/boost/iostreams/detail/char_traits.hpp)|模板头：char_traits|`cstddef`、`cstdio`、`cstring`、`iosfwd`、`0187`、`0580`|`0560`、`0604`、`0605`、`0619`、`0623`|

## mars/boost/iostreams/detail/config · Boost 模板与平台实现 / iostreams / 内部实现 / 编译配置

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0570|[`mars/boost/iostreams/detail/config/auto_link.hpp`](../../../mars/boost/iostreams/detail/config/auto_link.hpp)|模板头：auto_link|`0194`|`0601`、`0602`、`0603`、`0606`|
|0571|[`mars/boost/iostreams/detail/config/bzip2.hpp`](../../../mars/boost/iostreams/detail/config/bzip2.hpp)|模板头：bzip2|`0194`|`0603`|
|0572|[`mars/boost/iostreams/detail/config/codecvt.hpp`](../../../mars/boost/iostreams/detail/config/codecvt.hpp)|模板头：codecvt|`cstddef`、`locale`、`0187`、`0476`、`0580`|`0616`|
|0573|[`mars/boost/iostreams/detail/config/disable_warnings.hpp`](../../../mars/boost/iostreams/detail/config/disable_warnings.hpp)|模板头：disable_warnings|`0187`、`0476`|`0561`、`0562`、`0566`、`0589`、`0605`、`0607`、`0609`、`0610`、`0613`、`0614`、`0616`、`0619`、`0620`、`0621`、`0623`|
|0574|[`mars/boost/iostreams/detail/config/dyn_link.hpp`](../../../mars/boost/iostreams/detail/config/dyn_link.hpp)|模板头：dyn_link|`0187`、`0476`|`0601`、`0602`、`0603`、`0606`、`0743`|
|0575|[`mars/boost/iostreams/detail/config/enable_warnings.hpp`](../../../mars/boost/iostreams/detail/config/enable_warnings.hpp)|模板头：enable_warnings|—|`0561`、`0562`、`0566`、`0589`、`0605`、`0607`、`0609`、`0610`、`0613`、`0614`、`0616`、`0619`、`0620`、`0621`、`0623`|
|0576|[`mars/boost/iostreams/detail/config/fpos.hpp`](../../../mars/boost/iostreams/detail/config/fpos.hpp)|模板头：fpos|—|`0616`|
|0577|[`mars/boost/iostreams/detail/config/limits.hpp`](../../../mars/boost/iostreams/detail/config/limits.hpp)|模板头：limits|—|`0605`|
|0578|[`mars/boost/iostreams/detail/config/rtl.hpp`](../../../mars/boost/iostreams/detail/config/rtl.hpp)|模板头：rtl|`0187`、`0581`|`0743`、`0744`|
|0579|[`mars/boost/iostreams/detail/config/unreachable_return.hpp`](../../../mars/boost/iostreams/detail/config/unreachable_return.hpp)|模板头：unreachable_return|`0187`|`0561`|
|0580|[`mars/boost/iostreams/detail/config/wide_streams.hpp`](../../../mars/boost/iostreams/detail/config/wide_streams.hpp)|模板头：wide_streams|`cstddef`、`0187`、`0476`|`0560`、`0569`、`0572`、`0588`、`0590`、`0593`、`0602`、`0603`、`0606`、`0621`|
|0581|[`mars/boost/iostreams/detail/config/windows_posix.hpp`](../../../mars/boost/iostreams/detail/config/windows_posix.hpp)|模板头：windows_posix|—|`0578`、`0587`、`0594`、`0601`、`0743`、`0744`|
|0582|[`mars/boost/iostreams/detail/config/zlib.hpp`](../../../mars/boost/iostreams/detail/config/zlib.hpp)|模板头：zlib|`0187`、`0194`|`0606`|

## mars/boost/iostreams/detail · Boost 模板与平台实现 / iostreams / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0583|[`mars/boost/iostreams/detail/default_arg.hpp`](../../../mars/boost/iostreams/detail/default_arg.hpp)|模板头：default_arg|`0187`、`0476`、`1474`|`0563`|
|0584|[`mars/boost/iostreams/detail/dispatch.hpp`](../../../mars/boost/iostreams/detail/dispatch.hpp)|模板头：dispatch|`0187`、`0591`、`0621`、`1659`、`2578`|`0561`、`0607`、`0609`、`0613`、`0619`、`0620`、`0623`|
|0585|[`mars/boost/iostreams/detail/enable_if_stream.hpp`](../../../mars/boost/iostreams/detail/enable_if_stream.hpp)|模板头：enable_if_stream|`0187`、`0622`、`2656`|`0599`|
|0586|[`mars/boost/iostreams/detail/error.hpp`](../../../mars/boost/iostreams/detail/error.hpp)|模板头：cant_read|`0588`|`0561`、`0566`、`0604`、`0743`|
|0587|[`mars/boost/iostreams/detail/file_handle.hpp`](../../../mars/boost/iostreams/detail/file_handle.hpp)|模板头：file_handle|`0581`|`0601`、`0744`|
|0588|[`mars/boost/iostreams/detail/ios.hpp`](../../../mars/boost/iostreams/detail/ios.hpp)|模板头：failure|`exception`、`ios`、`iosfwd`、`istream`、`0187`、`0476`、`0580`、`ostream`|`0562`、`0563`、`0564`、`0565`、`0568`、`0586`、`0594`、`0600`、`0601`、`0602`、`0603`、`0604`、`0606`、`0616`、`0619`、`0620`、`0623`、`0743`|
|0589|[`mars/boost/iostreams/detail/is_iterator_range.hpp`](../../../mars/boost/iostreams/detail/is_iterator_range.hpp)|模板头：is_iterator_range|`0187`、`0476`、`0567`、`0573`、`0575`|`0621`|
|0590|[`mars/boost/iostreams/detail/path.hpp`](../../../mars/boost/iostreams/detail/path.hpp)|模板头：path|`cstring`、`cwchar`、`0580`、`2337`、`2513`、`2599`、`string`|`0601`、`0602`|
|0591|[`mars/boost/iostreams/detail/select.hpp`](../../../mars/boost/iostreams/detail/select.hpp)|模板头：select|`1462`、`1474`、`1475`、`1659`、`2573`|`0562`、`0584`、`0621`|
|0592|[`mars/boost/iostreams/detail/select_by_size.hpp`](../../../mars/boost/iostreams/detail/select_by_size.hpp)|模板头：case_|`0187`、`1870`、`1942`、`2529`、`2618`|`0621`|
|0593|[`mars/boost/iostreams/detail/streambuf.hpp`](../../../mars/boost/iostreams/detail/streambuf.hpp)|模板头：streambuf|`0580`、`streambuf`、`streambuf.h`|`0607`、`0609`、`0619`、`0620`、`0623`|
|0594|[`mars/boost/iostreams/detail/system_failure.hpp`](../../../mars/boost/iostreams/detail/system_failure.hpp)|模板头：system_failure|`cstring`、`errno.h`、`0187`、`0581`、`0588`、`2507`、`string`、`string.h`、`windows.h`|`0743`、`0744`|
|0595|[`mars/boost/iostreams/detail/template_params.hpp`](../../../mars/boost/iostreams/detail/template_params.hpp)|模板头：template_params|`1881`、`1883`、`1976`|`0567`、`0605`、`0615`|

## mars/boost/iostreams/detail/vc6 · Boost 模板与平台实现 / iostreams / 内部实现 / vc6

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0596|[`mars/boost/iostreams/detail/vc6/close.hpp`](../../../mars/boost/iostreams/detail/vc6/close.hpp)|模板头：close_tag|—|`0562`|
|0597|[`mars/boost/iostreams/detail/vc6/read.hpp`](../../../mars/boost/iostreams/detail/vc6/read.hpp)|模板头：true_eof_impl<true>|—|`0619`|
|0598|[`mars/boost/iostreams/detail/vc6/write.hpp`](../../../mars/boost/iostreams/detail/vc6/write.hpp)|模板头：write_device_impl|—|`0623`|

## mars/boost/iostreams/detail · Boost 模板与平台实现 / iostreams / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0599|[`mars/boost/iostreams/detail/wrap_unwrap.hpp`](../../../mars/boost/iostreams/detail/wrap_unwrap.hpp)|模板头：wrapped_type|`0187`、`0476`、`0585`、`0622`、`1446`、`1462`、`1474`、`1475`、`2215`|`0562`、`0607`、`0609`、`0610`、`0613`、`0614`、`0619`、`0620`、`0621`、`0623`|

## mars/boost/iostreams/device · Boost 模板与平台实现 / iostreams / device

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0600|[`mars/boost/iostreams/device/back_inserter.hpp`](../../../mars/boost/iostreams/device/back_inserter.hpp)|模板头：back_insert_device|`0559`、`0588`|`0604`|
|0601|[`mars/boost/iostreams/device/file_descriptor.hpp`](../../../mars/boost/iostreams/device/file_descriptor.hpp)|模板头：file_descriptor|`0192`、`0193`、`0378`、`0559`、`0570`、`0574`、`0581`、`0587`、`0588`、`0590`、`0616`、`2219`、`string`|`0743`|
|0602|[`mars/boost/iostreams/device/mapped_file.hpp`](../../../mars/boost/iostreams/device/mapped_file.hpp)|模板头：mapped_file_base|`cstddef`、`0187`、`0192`、`0193`、`0476`、`0562`、`0563`、`0570`、`0574`、`0580`、`0588`、`0590`、`0612`、`0616`、`2219`、`2337`、`2507`、`2599`、`string`、`utility`|`0744`、`2812`、`3566`、`3575`|

## mars/boost/iostreams/filter · Boost 模板与平台实现 / iostreams / filter

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0603|[`mars/boost/iostreams/filter/bzip2.hpp`](../../../mars/boost/iostreams/filter/bzip2.hpp)|模板头：bzip2_params|`cassert`、`0187`、`0192`、`0193`、`0476`、`0564`、`0570`、`0571`、`0574`、`0580`、`0588`、`0605`、`0615`、`2599`、`memory`、`new`|—|
|0604|[`mars/boost/iostreams/filter/gzip.hpp`](../../../mars/boost/iostreams/filter/gzip.hpp)|模板头：gzip_params|`algorithm`、`cstddef`、`cstdio`、`ctime`、`0086`、`0187`、`0378`、`0456`、`0476`、`0564`、`0565`、`0566`、`0569`、`0586`、`0588`、`0600`、`0606`、`0611`、`0615`、`0618`、`2507`、`memory`|—|
|0605|[`mars/boost/iostreams/filter/symmetric.hpp`](../../../mars/boost/iostreams/filter/symmetric.hpp)|模板头：impl|`0086`、`0187`、`0560`、`0564`、`0568`、`0569`、`0573`、`0575`、`0577`、`0595`、`0611`、`0615`、`0621`、`1942`、`1962`、`1975`、`1976`、`2219`、`memory`|`0603`、`0606`|
|0606|[`mars/boost/iostreams/filter/zlib.hpp`](../../../mars/boost/iostreams/filter/zlib.hpp)|模板头：zlib_params|`cassert`、`iosfwd`、`0187`、`0192`、`0193`、`0378`、`0476`、`0564`、`0570`、`0574`、`0580`、`0582`、`0588`、`0605`、`0615`、`2599`、`memory`、`new`|`0604`|

## mars/boost/iostreams · Boost 模板与平台实现 / iostreams

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0607|[`mars/boost/iostreams/flush.hpp`](../../../mars/boost/iostreams/flush.hpp)|模板头：flush_device_impl|`0187`、`0476`、`0573`、`0575`、`0584`、`0593`、`0599`、`0612`、`0621`、`1475`|`0562`、`0611`|
|0608|[`mars/boost/iostreams/get.hpp`](../../../mars/boost/iostreams/get.hpp)|模板头：get|`0619`|`0561`|
|0609|[`mars/boost/iostreams/imbue.hpp`](../../../mars/boost/iostreams/imbue.hpp)|模板头：imbue_impl|`0187`、`0476`、`0573`、`0575`、`0584`、`0593`、`0599`、`0612`、`1475`|`0611`|
|0610|[`mars/boost/iostreams/input_sequence.hpp`](../../../mars/boost/iostreams/input_sequence.hpp)|模板头：input_sequence_impl|`0187`、`0476`、`0573`、`0575`、`0599`、`0612`、`0621`、`1475`、`utility`|`0611`|
|0611|[`mars/boost/iostreams/operations.hpp`](../../../mars/boost/iostreams/operations.hpp)|模板头：operations|`0562`、`0607`、`0609`、`0610`、`0612`、`0613`、`0614`、`0619`、`0620`、`0623`|`0604`、`0605`|
|0612|[`mars/boost/iostreams/operations_fwd.hpp`](../../../mars/boost/iostreams/operations_fwd.hpp)|模板头：custom_tag|`1549`、`2573`|`0562`、`0602`、`0607`、`0609`、`0610`、`0611`、`0613`、`0614`、`0619`、`0620`、`0623`|
|0613|[`mars/boost/iostreams/optimal_buffer_size.hpp`](../../../mars/boost/iostreams/optimal_buffer_size.hpp)|模板头：optimal_buffer_size_impl|`0187`、`0476`、`0564`、`0573`、`0575`、`0584`、`0599`、`0612`、`1475`|`0611`|
|0614|[`mars/boost/iostreams/output_sequence.hpp`](../../../mars/boost/iostreams/output_sequence.hpp)|模板头：output_sequence_impl|`0187`、`0476`、`0573`、`0575`、`0599`、`0612`、`0621`、`1475`、`utility`|`0611`|
|0615|[`mars/boost/iostreams/pipeline.hpp`](../../../mars/boost/iostreams/pipeline.hpp)|模板头：pipeline_base|`0187`、`0476`、`0595`、`0621`、`1446`、`1962`、`1976`、`2337`、`2573`|`0603`、`0604`、`0605`、`0606`|
|0616|[`mars/boost/iostreams/positioning.hpp`](../../../mars/boost/iostreams/positioning.hpp)|模板头：stream_offset_to_streamoff|`0187`、`0378`、`0540`、`0572`、`0573`、`0575`、`0576`、`0588`|`0563`、`0566`、`0601`、`0602`、`0620`|
|0617|[`mars/boost/iostreams/put.hpp`](../../../mars/boost/iostreams/put.hpp)|模板头：put|`0623`|`0561`|
|0618|[`mars/boost/iostreams/putback.hpp`](../../../mars/boost/iostreams/putback.hpp)|模板头：putback|`0619`|`0604`|
|0619|[`mars/boost/iostreams/read.hpp`](../../../mars/boost/iostreams/read.hpp)|模板头：true_eof_impl<true>|`0187`、`0476`、`0560`、`0569`、`0573`、`0575`、`0584`、`0588`、`0593`、`0597`、`0599`、`0612`、`1475`|`0561`、`0565`、`0568`、`0608`、`0611`、`0618`|
|0620|[`mars/boost/iostreams/seek.hpp`](../../../mars/boost/iostreams/seek.hpp)|模板头：seek_device_impl|`0187`、`0540`、`0559`、`0573`、`0575`、`0584`、`0588`、`0593`、`0599`、`0612`、`0616`、`1475`|`0561`、`0565`、`0611`|
|0621|[`mars/boost/iostreams/traits.hpp`](../../../mars/boost/iostreams/traits.hpp)|模板头：is_std_io|`iosfwd`、`0187`、`0476`、`0559`、`0567`、`0573`、`0575`、`0580`、`0589`、`0591`、`0592`、`0599`、`0622`、`1446`、`1462`、`1474`、`1480`、`1552`、`2182`、`2204`、`2215`、`2578`|`0561`、`0562`、`0565`、`0568`、`0584`、`0605`、`0607`、`0610`、`0614`、`0615`、`0623`|
|0622|[`mars/boost/iostreams/traits_fwd.hpp`](../../../mars/boost/iostreams/traits_fwd.hpp)|模板头：traits_fwd|`iosfwd`|`0585`、`0599`、`0621`|
|0623|[`mars/boost/iostreams/write.hpp`](../../../mars/boost/iostreams/write.hpp)|模板头：write_device_impl|`0187`、`0476`、`0559`、`0569`、`0573`、`0575`、`0584`、`0588`、`0593`、`0598`、`0599`、`0612`、`0621`、`1475`|`0561`、`0565`、`0611`、`0617`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0624|[`mars/boost/is_placeholder.hpp`](../../../mars/boost/is_placeholder.hpp)|模板头：is_placeholder|—|`0134`、`0135`|
|0625|[`mars/boost/iterator.hpp`](../../../mars/boost/iterator.hpp)|模板头：iterator|`cstddef`、`iterator`|`0631`、`0634`、`0637`、`0638`|

## mars/boost/iterator/detail · Boost 模板与平台实现 / iterator / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0626|[`mars/boost/iterator/detail/config_def.hpp`](../../../mars/boost/iterator/detail/config_def.hpp)|模板头：v|`0187`、`0476`、`2578`|`0628`、`0629`、`0630`、`0631`、`0632`、`0634`、`0638`|
|0627|[`mars/boost/iterator/detail/config_undef.hpp`](../../../mars/boost/iterator/detail/config_undef.hpp)|模板头：config_undef|—|`0628`、`0629`、`0630`、`0631`、`0632`、`0634`、`0638`|
|0628|[`mars/boost/iterator/detail/enable_if.hpp`](../../../mars/boost/iterator/detail/enable_if.hpp)|模板头：enabled|`0476`、`0626`、`0627`、`1474`|`0631`、`0634`、`0638`|
|0629|[`mars/boost/iterator/detail/facade_iterator_category.hpp`](../../../mars/boost/iterator/detail/facade_iterator_category.hpp)|模板头：input_output_iterator_tag|`0450`、`0626`、`0627`、`0632`、`0800`、`0806`、`1462`、`1474`、`1475`、`1552`、`2576`、`2578`、`2597`、`2599`|`0634`|

## mars/boost/iterator · Boost 模板与平台实现 / iterator

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0630|[`mars/boost/iterator/interoperable.hpp`](../../../mars/boost/iterator/interoperable.hpp)|模板头：interoperable|`0626`、`0627`、`1446`、`1552`、`2578`|`0634`|
|0631|[`mars/boost/iterator/iterator_adaptor.hpp`](../../../mars/boost/iterator/iterator_adaptor.hpp)|模板头：is_convertible<use_default,To>|`0453`、`0625`、`0626`、`0627`、`0628`、`0632`、`0634`、`0635`、`0800`、`1549`、`1552`、`2337`、`2525`、`2578`、`2599`、`2615`|`0637`、`0638`、`2044`、`2053`、`2054`、`2127`、`2188`、`2509`|
|0632|[`mars/boost/iterator/iterator_categories.hpp`](../../../mars/boost/iterator/iterator_categories.hpp)|模板头：no_traversal_tag|`0187`、`0453`、`0476`、`0626`、`0627`、`0878`、`1462`、`1474`、`1555`、`2337`、`2578`|`0068`、`0072`、`0629`、`0631`、`0633`、`0634`、`0638`、`2112`、`2127`、`2141`、`2153`、`2162`、`2188`|
|0633|[`mars/boost/iterator/iterator_concepts.hpp`](../../../mars/boost/iterator/iterator_concepts.hpp)|模板头：WritableIterator|`algorithm`、`0180`、`0181`、`0186`、`0187`、`0453`、`0632`、`0756`、`0800`、`1446`、`1475`、`1552`、`2337`、`2588`、`2599`|`2103`、`2134`|
|0634|[`mars/boost/iterator/iterator_facade.hpp`](../../../mars/boost/iterator/iterator_facade.hpp)|模板头：always_bool2|`0187`、`0625`、`0626`、`0627`、`0628`、`0629`、`0630`、`0632`、`0635`、`0799`、`0800`、`0801`、`1462`、`1474`、`1475`、`1549`、`1552`、`2337`、`2521`、`2523`、`2524`、`2578`、`2594`、`2599`、`2611`、`2615`、`2650`|`0068`、`0072`、`0498`、`0631`、`2050`、`2057`、`2127`、`2139`、`2161`、`2162`、`2179`、`2183`、`2188`、`2237`、`2665`|
|0635|[`mars/boost/iterator/iterator_traits.hpp`](../../../mars/boost/iterator/iterator_traits.hpp)|模板头：iterator_value|`0453`、`0476`|`0631`、`0634`、`2050`、`2063`、`2127`、`2132`、`2155`、`2161`、`2162`、`2172`、`2173`、`2183`、`2190`、`2192`、`2195`、`2203`、`2204`、`2224`|
|0636|[`mars/boost/iterator/minimum_category.hpp`](../../../mars/boost/iterator/minimum_category.hpp)|模板头：minimum_category_impl<true,false>|`0878`、`1555`、`2337`、`2578`、`2599`|`2509`|
|0637|[`mars/boost/iterator/reverse_iterator.hpp`](../../../mars/boost/iterator/reverse_iterator.hpp)|模板头：reverse_iterator|`0625`、`0631`、`1662`|`2055`、`2198`、`2224`|
|0638|[`mars/boost/iterator/transform_iterator.hpp`](../../../mars/boost/iterator/transform_iterator.hpp)|模板头：transform_iterator_base|`0625`、`0626`、`0627`、`0628`、`0631`、`0632`、`1446`、`1549`、`2550`、`2573`、`2575`、`2576`、`2586`、`2597`、`2611`、`2615`、`2659`|`0074`、`2053`、`2054`、`2059`、`2188`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0639|[`mars/boost/lexical_cast.hpp`](../../../mars/boost/lexical_cast.hpp)|模板头：lexical_cast|`0187`、`0640`、`0649`、`2183`|`0395`、`0396`、`0751`|

## mars/boost/lexical_cast · Boost 模板与平台实现 / lexical_cast

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0640|[`mars/boost/lexical_cast/bad_lexical_cast.hpp`](../../../mars/boost/lexical_cast/bad_lexical_cast.hpp)|模板头：BOOST_NOEXCEPT_OR_NOTHROW|`exception`、`0187`、`2507`、`typeinfo`|`0639`|

## mars/boost/lexical_cast/detail · Boost 模板与平台实现 / lexical_cast / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0641|[`mars/boost/lexical_cast/detail/converter_lexical.hpp`](../../../mars/boost/lexical_cast/detail/converter_lexical.hpp)|模板头：normalize_single_byte_char|`array`、`cstddef`、`0085`、`0187`、`0261`、`0454`、`0642`、`0645`、`0648`、`0756`、`1446`、`1474`、`1475`、`2183`、`2337`、`2551`、`2559`、`2584`、`2588`、`string`|`0649`|
|0642|[`mars/boost/lexical_cast/detail/converter_lexical_streams.hpp`](../../../mars/boost/lexical_cast/detail/converter_lexical_streams.hpp)|模板头：basic_unlockedbuf|`array`、`cstddef`、`cstdio`、`cstring`、`cwchar`、`istream`、`locale`、`0085`、`0187`、`0261`、`0444`、`0476`、`0531`、`0644`、`0646`、`0647`、`0756`、`1475`、`1664`、`2183`、`2337`、`2584`、`2588`、`2595`、`2608`、`sstream`、`string`、`strstream`|`0641`|
|0643|[`mars/boost/lexical_cast/detail/converter_numeric.hpp`](../../../mars/boost/lexical_cast/detail/converter_numeric.hpp)|模板头：detect_precision_loss|`0187`、`0756`、`1462`、`1474`、`1475`、`1668`、`2570`、`2574`、`2584`、`2588`、`2601`、`2608`|`0649`|
|0644|[`mars/boost/lexical_cast/detail/inf_nan.hpp`](../../../mars/boost/lexical_cast/detail/inf_nan.hpp)|模板头：lc_iequal|`cstddef`、`cstring`、`0187`、`0476`、`0646`、`0756`、`0762`、`0764`|`0642`|
|0645|[`mars/boost/lexical_cast/detail/is_character.hpp`](../../../mars/boost/lexical_cast/detail/is_character.hpp)|模板头：is_character|`0187`、`1446`、`2599`|`0641`、`0649`|
|0646|[`mars/boost/lexical_cast/detail/lcast_char_constants.hpp`](../../../mars/boost/lexical_cast/detail/lcast_char_constants.hpp)|模板头：lcast_char_constants|`0187`|`0642`、`0644`、`0647`|
|0647|[`mars/boost/lexical_cast/detail/lcast_unsigned_converters.hpp`](../../../mars/boost/lexical_cast/detail/lcast_unsigned_converters.hpp)|模板头：lcast_put_unsigned|`climits`、`cstddef`、`cstdio`、`cstring`、`locale`、`0187`、`0476`、`0646`、`0756`、`1475`、`1664`、`2337`、`2601`、`2608`、`string`|`0642`|
|0648|[`mars/boost/lexical_cast/detail/widest_char.hpp`](../../../mars/boost/lexical_cast/detail/widest_char.hpp)|模板头：widest_char|`0187`|`0641`|

## mars/boost/lexical_cast · Boost 模板与平台实现 / lexical_cast

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0649|[`mars/boost/lexical_cast/try_lexical_convert.hpp`](../../../mars/boost/lexical_cast/try_lexical_convert.hpp)|模板头：is_stdstring|`0187`、`0261`、`0641`、`0643`、`0645`、`1446`、`1474`、`1475`、`2183`、`2570`、`2599`、`string`|`0639`|

## mars/boost/libs/atomic/src · Boost 模板与平台实现 / libs / atomic

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0650|[`mars/boost/libs/atomic/src/lockpool.cpp`](../../../mars/boost/libs/atomic/src/lockpool.cpp)|C++ 实现：lockpool::scoped_lock::~scoped_lock|`cstddef`、`0086`、`0090`、`0109`、`0112`、`0129`、`0187`、`0771`、`pthread.h`|—|

## mars/boost/libs/context/src/asm · Boost 模板与平台实现 / libs / context / asm

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0651|[`mars/boost/libs/context/src/asm/jump_arm64_aapcs_elf_gas.S`](../../../mars/boost/libs/context/src/asm/jump_arm64_aapcs_elf_gas.S)|汇编实现：jump_arm64_aapcs_elf_gas|—|—|
|0652|[`mars/boost/libs/context/src/asm/jump_arm64_aapcs_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_arm64_aapcs_macho_gas.S)|汇编实现：jump_arm64_aapcs_macho_gas|—|—|
|0653|[`mars/boost/libs/context/src/asm/jump_arm_aapcs_elf_gas.S`](../../../mars/boost/libs/context/src/asm/jump_arm_aapcs_elf_gas.S)|汇编实现：jump_arm_aapcs_elf_gas|—|—|
|0654|[`mars/boost/libs/context/src/asm/jump_arm_aapcs_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_arm_aapcs_macho_gas.S)|汇编实现：jump_arm_aapcs_macho_gas|—|—|
|0655|[`mars/boost/libs/context/src/asm/jump_arm_aapcs_pe_armasm.asm`](../../../mars/boost/libs/context/src/asm/jump_arm_aapcs_pe_armasm.asm)|汇编实现：jump_arm_aapcs_pe_armasm|—|—|
|0656|[`mars/boost/libs/context/src/asm/jump_combined_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_combined_sysv_macho_gas.S)|汇编实现：jump_combined_sysv_macho_gas|`0660`、`0665`、`0668`、`0673`|—|
|0657|[`mars/boost/libs/context/src/asm/jump_i386_ms_pe_gas.asm`](../../../mars/boost/libs/context/src/asm/jump_i386_ms_pe_gas.asm)|汇编实现：jump_i386_ms_pe_gas|—|—|
|0658|[`mars/boost/libs/context/src/asm/jump_i386_ms_pe_masm.asm`](../../../mars/boost/libs/context/src/asm/jump_i386_ms_pe_masm.asm)|汇编实现：jump_i386_ms_pe_masm|—|—|
|0659|[`mars/boost/libs/context/src/asm/jump_i386_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/jump_i386_sysv_elf_gas.S)|汇编实现：jump_i386_sysv_elf_gas|—|—|
|0660|[`mars/boost/libs/context/src/asm/jump_i386_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_i386_sysv_macho_gas.S)|汇编实现：jump_i386_sysv_macho_gas|—|`0656`、`0661`|
|0661|[`mars/boost/libs/context/src/asm/jump_i386_x86_64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_i386_x86_64_sysv_macho_gas.S)|汇编实现：jump_i386_x86_64_sysv_macho_gas|`0660`、`0673`|—|
|0662|[`mars/boost/libs/context/src/asm/jump_mips32_o32_elf_gas.S`](../../../mars/boost/libs/context/src/asm/jump_mips32_o32_elf_gas.S)|汇编实现：jump_mips32_o32_elf_gas|—|—|
|0663|[`mars/boost/libs/context/src/asm/jump_ppc32_ppc64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_ppc32_ppc64_sysv_macho_gas.S)|汇编实现：jump_ppc32_ppc64_sysv_macho_gas|`0665`、`0668`|—|
|0664|[`mars/boost/libs/context/src/asm/jump_ppc32_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/jump_ppc32_sysv_elf_gas.S)|汇编实现：jump_ppc32_sysv_elf_gas|—|—|
|0665|[`mars/boost/libs/context/src/asm/jump_ppc32_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_ppc32_sysv_macho_gas.S)|汇编实现：jump_ppc32_sysv_macho_gas|—|`0656`、`0663`|
|0666|[`mars/boost/libs/context/src/asm/jump_ppc32_sysv_xcoff_gas.S`](../../../mars/boost/libs/context/src/asm/jump_ppc32_sysv_xcoff_gas.S)|汇编实现：jump_ppc32_sysv_xcoff_gas|—|—|
|0667|[`mars/boost/libs/context/src/asm/jump_ppc64_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/jump_ppc64_sysv_elf_gas.S)|汇编实现：jump_ppc64_sysv_elf_gas|—|—|
|0668|[`mars/boost/libs/context/src/asm/jump_ppc64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_ppc64_sysv_macho_gas.S)|汇编实现：jump_ppc64_sysv_macho_gas|—|`0656`、`0663`|
|0669|[`mars/boost/libs/context/src/asm/jump_ppc64_sysv_xcoff_gas.S`](../../../mars/boost/libs/context/src/asm/jump_ppc64_sysv_xcoff_gas.S)|汇编实现：jump_ppc64_sysv_xcoff_gas|—|—|
|0670|[`mars/boost/libs/context/src/asm/jump_x86_64_ms_pe_gas.asm`](../../../mars/boost/libs/context/src/asm/jump_x86_64_ms_pe_gas.asm)|汇编实现：jump_x86_64_ms_pe_gas|—|—|
|0671|[`mars/boost/libs/context/src/asm/jump_x86_64_ms_pe_masm.asm`](../../../mars/boost/libs/context/src/asm/jump_x86_64_ms_pe_masm.asm)|汇编实现：jump_x86_64_ms_pe_masm|—|—|
|0672|[`mars/boost/libs/context/src/asm/jump_x86_64_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/jump_x86_64_sysv_elf_gas.S)|汇编实现：jump_x86_64_sysv_elf_gas|—|—|
|0673|[`mars/boost/libs/context/src/asm/jump_x86_64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/jump_x86_64_sysv_macho_gas.S)|汇编实现：jump_x86_64_sysv_macho_gas|—|`0656`、`0661`|
|0674|[`mars/boost/libs/context/src/asm/make_arm64_aapcs_elf_gas.S`](../../../mars/boost/libs/context/src/asm/make_arm64_aapcs_elf_gas.S)|汇编实现：make_arm64_aapcs_elf_gas|—|—|
|0675|[`mars/boost/libs/context/src/asm/make_arm64_aapcs_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_arm64_aapcs_macho_gas.S)|汇编实现：make_arm64_aapcs_macho_gas|—|—|
|0676|[`mars/boost/libs/context/src/asm/make_arm_aapcs_elf_gas.S`](../../../mars/boost/libs/context/src/asm/make_arm_aapcs_elf_gas.S)|汇编实现：make_arm_aapcs_elf_gas|—|—|
|0677|[`mars/boost/libs/context/src/asm/make_arm_aapcs_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_arm_aapcs_macho_gas.S)|汇编实现：make_arm_aapcs_macho_gas|—|—|
|0678|[`mars/boost/libs/context/src/asm/make_arm_aapcs_pe_armasm.asm`](../../../mars/boost/libs/context/src/asm/make_arm_aapcs_pe_armasm.asm)|汇编实现：make_arm_aapcs_pe_armasm|—|—|
|0679|[`mars/boost/libs/context/src/asm/make_combined_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_combined_sysv_macho_gas.S)|汇编实现：make_combined_sysv_macho_gas|`0683`、`0688`、`0691`、`0696`|—|
|0680|[`mars/boost/libs/context/src/asm/make_i386_ms_pe_gas.asm`](../../../mars/boost/libs/context/src/asm/make_i386_ms_pe_gas.asm)|汇编实现：make_i386_ms_pe_gas|—|—|
|0681|[`mars/boost/libs/context/src/asm/make_i386_ms_pe_masm.asm`](../../../mars/boost/libs/context/src/asm/make_i386_ms_pe_masm.asm)|汇编实现：make_i386_ms_pe_masm|—|—|
|0682|[`mars/boost/libs/context/src/asm/make_i386_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/make_i386_sysv_elf_gas.S)|汇编实现：make_i386_sysv_elf_gas|—|—|
|0683|[`mars/boost/libs/context/src/asm/make_i386_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_i386_sysv_macho_gas.S)|汇编实现：make_i386_sysv_macho_gas|—|`0679`、`0684`|
|0684|[`mars/boost/libs/context/src/asm/make_i386_x86_64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_i386_x86_64_sysv_macho_gas.S)|汇编实现：make_i386_x86_64_sysv_macho_gas|`0683`、`0696`|—|
|0685|[`mars/boost/libs/context/src/asm/make_mips32_o32_elf_gas.S`](../../../mars/boost/libs/context/src/asm/make_mips32_o32_elf_gas.S)|汇编实现：make_mips32_o32_elf_gas|—|—|
|0686|[`mars/boost/libs/context/src/asm/make_ppc32_ppc64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_ppc32_ppc64_sysv_macho_gas.S)|汇编实现：make_ppc32_ppc64_sysv_macho_gas|`0688`、`0691`|—|
|0687|[`mars/boost/libs/context/src/asm/make_ppc32_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/make_ppc32_sysv_elf_gas.S)|汇编实现：make_ppc32_sysv_elf_gas|—|—|
|0688|[`mars/boost/libs/context/src/asm/make_ppc32_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_ppc32_sysv_macho_gas.S)|汇编实现：make_ppc32_sysv_macho_gas|—|`0679`、`0686`|
|0689|[`mars/boost/libs/context/src/asm/make_ppc32_sysv_xcoff_gas.S`](../../../mars/boost/libs/context/src/asm/make_ppc32_sysv_xcoff_gas.S)|汇编实现：make_ppc32_sysv_xcoff_gas|—|—|
|0690|[`mars/boost/libs/context/src/asm/make_ppc64_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/make_ppc64_sysv_elf_gas.S)|汇编实现：make_ppc64_sysv_elf_gas|—|—|
|0691|[`mars/boost/libs/context/src/asm/make_ppc64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_ppc64_sysv_macho_gas.S)|汇编实现：make_ppc64_sysv_macho_gas|—|`0679`、`0686`|
|0692|[`mars/boost/libs/context/src/asm/make_ppc64_sysv_xcoff_gas.S`](../../../mars/boost/libs/context/src/asm/make_ppc64_sysv_xcoff_gas.S)|汇编实现：make_ppc64_sysv_xcoff_gas|—|—|
|0693|[`mars/boost/libs/context/src/asm/make_x86_64_ms_pe_gas.asm`](../../../mars/boost/libs/context/src/asm/make_x86_64_ms_pe_gas.asm)|汇编实现：make_x86_64_ms_pe_gas|—|—|
|0694|[`mars/boost/libs/context/src/asm/make_x86_64_ms_pe_masm.asm`](../../../mars/boost/libs/context/src/asm/make_x86_64_ms_pe_masm.asm)|汇编实现：make_x86_64_ms_pe_masm|—|—|
|0695|[`mars/boost/libs/context/src/asm/make_x86_64_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/make_x86_64_sysv_elf_gas.S)|汇编实现：make_x86_64_sysv_elf_gas|—|—|
|0696|[`mars/boost/libs/context/src/asm/make_x86_64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/make_x86_64_sysv_macho_gas.S)|汇编实现：make_x86_64_sysv_macho_gas|—|`0679`、`0684`|
|0697|[`mars/boost/libs/context/src/asm/ontop_arm64_aapcs_elf_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_arm64_aapcs_elf_gas.S)|汇编实现：ontop_arm64_aapcs_elf_gas|—|—|
|0698|[`mars/boost/libs/context/src/asm/ontop_arm64_aapcs_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_arm64_aapcs_macho_gas.S)|汇编实现：ontop_arm64_aapcs_macho_gas|—|—|
|0699|[`mars/boost/libs/context/src/asm/ontop_arm_aapcs_elf_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_arm_aapcs_elf_gas.S)|汇编实现：ontop_arm_aapcs_elf_gas|—|—|
|0700|[`mars/boost/libs/context/src/asm/ontop_arm_aapcs_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_arm_aapcs_macho_gas.S)|汇编实现：ontop_arm_aapcs_macho_gas|—|—|
|0701|[`mars/boost/libs/context/src/asm/ontop_arm_aapcs_pe_armasm.asm`](../../../mars/boost/libs/context/src/asm/ontop_arm_aapcs_pe_armasm.asm)|汇编实现：ontop_arm_aapcs_pe_armasm|—|—|
|0702|[`mars/boost/libs/context/src/asm/ontop_combined_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_combined_sysv_macho_gas.S)|汇编实现：ontop_combined_sysv_macho_gas|`0706`、`0711`、`0714`、`0719`|—|
|0703|[`mars/boost/libs/context/src/asm/ontop_i386_ms_pe_gas.asm`](../../../mars/boost/libs/context/src/asm/ontop_i386_ms_pe_gas.asm)|汇编实现：ontop_i386_ms_pe_gas|—|—|
|0704|[`mars/boost/libs/context/src/asm/ontop_i386_ms_pe_masm.asm`](../../../mars/boost/libs/context/src/asm/ontop_i386_ms_pe_masm.asm)|汇编实现：ontop_i386_ms_pe_masm|—|—|
|0705|[`mars/boost/libs/context/src/asm/ontop_i386_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_i386_sysv_elf_gas.S)|汇编实现：ontop_i386_sysv_elf_gas|—|—|
|0706|[`mars/boost/libs/context/src/asm/ontop_i386_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_i386_sysv_macho_gas.S)|汇编实现：ontop_i386_sysv_macho_gas|—|`0702`、`0707`|
|0707|[`mars/boost/libs/context/src/asm/ontop_i386_x86_64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_i386_x86_64_sysv_macho_gas.S)|汇编实现：ontop_i386_x86_64_sysv_macho_gas|`0706`、`0719`|—|
|0708|[`mars/boost/libs/context/src/asm/ontop_mips32_o32_elf_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_mips32_o32_elf_gas.S)|汇编实现：ontop_mips32_o32_elf_gas|—|—|
|0709|[`mars/boost/libs/context/src/asm/ontop_ppc32_ppc64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_ppc32_ppc64_sysv_macho_gas.S)|汇编实现：ontop_ppc32_ppc64_sysv_macho_gas|`0711`、`0714`|—|
|0710|[`mars/boost/libs/context/src/asm/ontop_ppc32_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_ppc32_sysv_elf_gas.S)|汇编实现：ontop_ppc32_sysv_elf_gas|—|—|
|0711|[`mars/boost/libs/context/src/asm/ontop_ppc32_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_ppc32_sysv_macho_gas.S)|汇编实现：ontop_ppc32_sysv_macho_gas|—|`0702`、`0709`|
|0712|[`mars/boost/libs/context/src/asm/ontop_ppc32_sysv_xcoff_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_ppc32_sysv_xcoff_gas.S)|汇编实现：ontop_ppc32_sysv_xcoff_gas|—|—|
|0713|[`mars/boost/libs/context/src/asm/ontop_ppc64_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_ppc64_sysv_elf_gas.S)|汇编实现：ontop_ppc64_sysv_elf_gas|—|—|
|0714|[`mars/boost/libs/context/src/asm/ontop_ppc64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_ppc64_sysv_macho_gas.S)|汇编实现：ontop_ppc64_sysv_macho_gas|—|`0702`、`0709`|
|0715|[`mars/boost/libs/context/src/asm/ontop_ppc64_sysv_xcoff_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_ppc64_sysv_xcoff_gas.S)|汇编实现：ontop_ppc64_sysv_xcoff_gas|—|—|
|0716|[`mars/boost/libs/context/src/asm/ontop_x86_64_ms_pe_gas.asm`](../../../mars/boost/libs/context/src/asm/ontop_x86_64_ms_pe_gas.asm)|汇编实现：ontop_x86_64_ms_pe_gas|—|—|
|0717|[`mars/boost/libs/context/src/asm/ontop_x86_64_ms_pe_masm.asm`](../../../mars/boost/libs/context/src/asm/ontop_x86_64_ms_pe_masm.asm)|汇编实现：ontop_x86_64_ms_pe_masm|—|—|
|0718|[`mars/boost/libs/context/src/asm/ontop_x86_64_sysv_elf_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_x86_64_sysv_elf_gas.S)|汇编实现：ontop_x86_64_sysv_elf_gas|—|—|
|0719|[`mars/boost/libs/context/src/asm/ontop_x86_64_sysv_macho_gas.S`](../../../mars/boost/libs/context/src/asm/ontop_x86_64_sysv_macho_gas.S)|汇编实现：ontop_x86_64_sysv_macho_gas|—|`0702`、`0707`|

## mars/boost/libs/context/src · Boost 模板与平台实现 / libs / context

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0720|[`mars/boost/libs/context/src/execution_context.cpp`](../../../mars/boost/libs/context/src/execution_context.cpp)|C++ 实现：activation_record_initializer::activation_record_initializer|`0187`、`0314`|—|

## mars/boost/libs/context/src/posix · Boost 模板与平台实现 / libs / context / posix

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0721|[`mars/boost/libs/context/src/posix/stack_traits.cpp`](../../../mars/boost/libs/context/src/posix/stack_traits.cpp)|C++ 实现：pagesize_|`algorithm`、`cmath`、`0086`、`0187`、`0327`、`2345`、`mutex`、`signal.h`、`sys/resource.h`、`sys/time.h`、`unistd.h`|—|

## mars/boost/libs/context/src/windows · Boost 模板与平台实现 / libs / context / Windows 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0722|[`mars/boost/libs/context/src/windows/stack_traits.cpp`](../../../mars/boost/libs/context/src/windows/stack_traits.cpp)|C++ 实现：system_info_|`algorithm`、`cmath`、`cstddef`、`cstring`、`0086`、`0296`、`0326`、`0327`、`2345`、`mutex`、`stdexcept`、`windows.h`|—|

## mars/boost/libs/coroutine/src/detail · Boost 模板与平台实现 / libs / 协程切换 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0723|[`mars/boost/libs/coroutine/src/detail/coroutine_context.cpp`](../../../mars/boost/libs/coroutine/src/detail/coroutine_context.cpp)|C++ 实现：coroutine_context::coroutine_context|`0347`、`0348`|—|

## mars/boost/libs/coroutine/src · Boost 模板与平台实现 / libs / 协程切换

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0724|[`mars/boost/libs/coroutine/src/exceptions.cpp`](../../../mars/boost/libs/coroutine/src/exceptions.cpp)|C++ 实现：coroutine_error_category|`0366`|—|

## mars/boost/libs/coroutine/src/posix · Boost 模板与平台实现 / libs / 协程切换 / posix

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0725|[`mars/boost/libs/coroutine/src/posix/stack_traits.cpp`](../../../mars/boost/libs/coroutine/src/posix/stack_traits.cpp)|C++ 实现：pagesize_|`algorithm`、`cmath`、`0086`、`0374`、`2345`、`signal.h`、`sys/resource.h`、`sys/time.h`、`unistd.h`|—|

## mars/boost/libs/coroutine/src/windows · Boost 模板与平台实现 / libs / 协程切换 / Windows 适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0726|[`mars/boost/libs/coroutine/src/windows/stack_traits.cpp`](../../../mars/boost/libs/coroutine/src/windows/stack_traits.cpp)|C++ 实现：system_info_|`algorithm`、`cmath`、`cstddef`、`cstring`、`0086`、`0346`、`0373`、`0374`、`2345`、`stdexcept`、`windows.h`|—|

## mars/boost/libs/date_time/src/gregorian · Boost 模板与平台实现 / libs / date_time / gregorian

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0727|[`mars/boost/libs/date_time/src/gregorian/date_generators.cpp`](../../../mars/boost/libs/date_time/src/gregorian/date_generators.cpp)|C++ 实现：nth_as_str(int ele)|`0393`|—|
|0728|[`mars/boost/libs/date_time/src/gregorian/greg_month.cpp`](../../../mars/boost/libs/date_time/src/gregorian/greg_month.cpp)|C++ 实现：greg_month::get_month_map_ptr|`0382`、`0389`、`0396`、`0400`、`0401`、`0408`、`0409`、`0414`、`0729`|—|
|0729|[`mars/boost/libs/date_time/src/gregorian/greg_names.hpp`](../../../mars/boost/libs/date_time/src/gregorian/greg_names.hpp)|模板头：greg_names|`0409`、`0431`|`0728`、`0730`|
|0730|[`mars/boost/libs/date_time/src/gregorian/greg_weekday.cpp`](../../../mars/boost/libs/date_time/src/gregorian/greg_weekday.cpp)|C++ 实现：greg_weekday::as_short_string() const|`0410`、`0729`|—|
|0731|[`mars/boost/libs/date_time/src/gregorian/gregorian_types.cpp`](../../../mars/boost/libs/date_time/src/gregorian/gregorian_types.cpp)|C++ 实现：gregorian_types|—|—|

## mars/boost/libs/date_time/src/posix_time · Boost 模板与平台实现 / libs / date_time / posix_time

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0732|[`mars/boost/libs/date_time/src/posix_time/posix_time_types.cpp`](../../../mars/boost/libs/date_time/src/posix_time/posix_time_types.cpp)|C++ 实现：posix_time_types|—|—|

## mars/boost/libs/exception/src · Boost 模板与平台实现 / libs / exception

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0733|[`mars/boost/libs/exception/src/clone_current_exception_non_intrusive.cpp`](../../../mars/boost/libs/exception/src/clone_current_exception_non_intrusive.cpp)|C++ 实现：exception_record|`malloc.h`、`0187`、`0479`、`0486`、`2219`、`typeinfo`、`windows.h`|—|

## mars/boost/libs/filesystem/src · Boost 模板与平台实现 / libs / filesystem

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0734|[`mars/boost/libs/filesystem/src/codecvt_error_category.cpp`](../../../mars/boost/libs/filesystem/src/codecvt_error_category.cpp)|C++ 实现：codecvt_error_cat|`cassert`、`cstdlib`、`locale`、`0259`、`0493`、`0499`、`2343`、`vector`|—|
|0735|[`mars/boost/libs/filesystem/src/operations.cpp`](../../../mars/boost/libs/filesystem/src/operations.cpp)|C++ 实现：_REPARSE_DATA_BUFFER|`cerrno`、`cstdio`、`cstdlib`、`cstring`、`dirent.h`、`fcntl.h`、`io.h`、`iostream`、`limits`、`limits.h`、`0476`、`0497`、`2216`、`stdio.h`、`sys/mount.h`、`sys/param.h`、`sys/stat.h`、`sys/statvfs.h`、`sys/types.h`、`sys/utime.h`、`sys/vfs.h`、`unistd.h`、`utime.h`、`vector`、`windows.h`、`winnt.h`|—|
|0736|[`mars/boost/libs/filesystem/src/path.cpp`](../../../mars/boost/libs/filesystem/src/path.cpp)|C++ 实现：is_letter|`algorithm`、`cassert`、`cstddef`、`cstring`、`iomanip`、`iostream`、`0086`、`0187`、`0493`、`0495`、`0497`、`0498`、`0742`、`2216`、`2343`、`windows.h`|—|
|0737|[`mars/boost/libs/filesystem/src/path_traits.cpp`](../../../mars/boost/libs/filesystem/src/path_traits.cpp)|C++ 实现：convert_aux|`cstring`、`cwchar`、`locale`、`0493`、`0499`、`2216`、`2344`|—|
|0738|[`mars/boost/libs/filesystem/src/portability.cpp`](../../../mars/boost/libs/filesystem/src/portability.cpp)|C++ 实现：native|`cstring`、`0493`、`0498`|—|
|0739|[`mars/boost/libs/filesystem/src/unique_path.cpp`](../../../mars/boost/libs/filesystem/src/unique_path.cpp)|C++ 实现：fail|`cassert`、`fcntl.h`、`0497`、`unistd.h`、`wincrypt.h`、`windows.h`|—|
|0740|[`mars/boost/libs/filesystem/src/utf8_codecvt_facet.cpp`](../../../mars/boost/libs/filesystem/src/utf8_codecvt_facet.cpp)|C++ 实现：utf8_codecvt_facet|`0462`、`0493`|—|
|0741|[`mars/boost/libs/filesystem/src/windows_file_codecvt.cpp`](../../../mars/boost/libs/filesystem/src/windows_file_codecvt.cpp)|C++ 实现：windows_file_codecvt::do_in|`cwchar`、`0493`、`0742`、`windows.h`|—|
|0742|[`mars/boost/libs/filesystem/src/windows_file_codecvt.hpp`](../../../mars/boost/libs/filesystem/src/windows_file_codecvt.hpp)|模板头：windows_file_codecvt|`locale`、`0493`|`0736`、`0741`|

## mars/boost/libs/iostreams/src · Boost 模板与平台实现 / libs / iostreams

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0743|[`mars/boost/libs/iostreams/src/file_descriptor.cpp`](../../../mars/boost/libs/iostreams/src/file_descriptor.cpp)|C++ 实现：file_descriptor_impl|`cassert`、`cerrno`、`cstdio`、`fcntl.h`、`io.h`、`0187`、`0540`、`0574`、`0578`、`0581`、`0586`、`0588`、`0594`、`0601`、`2507`、`sys/stat.h`、`sys/types.h`、`unistd.h`、`windows.h`|—|
|0744|[`mars/boost/libs/iostreams/src/mapped_file.cpp`](../../../mars/boost/libs/iostreams/src/mapped_file.cpp)|C++ 实现：mapped_file_impl|`cassert`、`errno.h`、`fcntl.h`、`0456`、`0578`、`0581`、`0587`、`0594`、`0602`、`2507`、`sys/mman.h`、`sys/stat.h`、`sys/types.h`、`unistd.h`、`windows.h`|—|

## mars/boost/libs/smart_ptr/src · Boost 模板与平台实现 / libs / 指针所有权

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0745|[`mars/boost/libs/smart_ptr/src/sp_collector.cpp`](../../../mars/boost/libs/smart_ptr/src/sp_collector.cpp)|C++ 实现：count_layout|`cstdlib`、`deque`、`iostream`、`map`、`0086`、`0455`、`2219`|—|
|0746|[`mars/boost/libs/smart_ptr/src/sp_debug_hooks.cpp`](../../../mars/boost/libs/smart_ptr/src/sp_debug_hooks.cpp)|C++ 实现：get_new_handler|`cstdlib`、`0086`、`new`|—|

## mars/boost/libs/system/src · Boost 模板与平台实现 / libs / system

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0747|[`mars/boost/libs/system/src/error_code.cpp`](../../../mars/boost/libs/system/src/error_code.cpp)|C++ 实现：error_code|`2341`、`2343`|—|

## mars/boost/libs/thread/src · Boost 模板与平台实现 / libs / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0748|[`mars/boost/libs/thread/src/future.cpp`](../../../mars/boost/libs/thread/src/future.cpp)|C++ 实现：future_error_category|`2382`、`2434`、`string`|—|

## mars/boost/libs/thread/src/pthread · Boost 模板与平台实现 / libs / 线程与同步 / pthread

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0749|[`mars/boost/libs/thread/src/pthread/once.cpp`](../../../mars/boost/libs/thread/src/pthread/once.cpp)|C++ 实现：delete_epoch_tss_data|`0086`、`0750`、`2382`、`2455`、`2466`、`2507`、`memory`、`pthread.h`、`stdlib.h`、`string.h`|—|
|0750|[`mars/boost/libs/thread/src/pthread/once_atomic.cpp`](../../../mars/boost/libs/thread/src/pthread/once_atomic.cpp)|C++ 实现：BOOST_NOEXCEPT|`0086`、`0087`、`0771`、`2337`、`2382`、`2455`、`2466`、`pthread.h`|`0749`|
|0751|[`mars/boost/libs/thread/src/pthread/thread.cpp`](../../../mars/boost/libs/thread/src/pthread/thread.cpp)|C++ 实现：thread_exit_callback_node|`fstream`、`0076`、`0077`、`0639`、`2364`、`2382`、`2432`、`2452`、`2455`、`2486`、`2489`、`2506`、`set`、`string`、`string.h`、`sys/sysctl.h`、`sys/sysinfo.h`、`sys/types.h`、`unistd.h`、`vector`|—|

## mars/boost/libs/thread/src · Boost 模板与平台实现 / libs / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0752|[`mars/boost/libs/thread/src/tss_null.cpp`](../../../mars/boost/libs/thread/src/tss_null.cpp)|C++ 实现：tss_cleanup_implemented|`2382`|—|

## mars/boost/libs/thread/src/win32 · Boost 模板与平台实现 / libs / 线程与同步 / win32

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0753|[`mars/boost/libs/thread/src/win32/thread.cpp`](../../../mars/boost/libs/thread/src/win32/thread.cpp)|C++ 实现：ThreadProxyData|`Activation.h`、`algorithm`、`atomic`、`0086`、`0378`、`0423`、`1850`、`2364`、`2377`、`2402`、`2432`、`2455`、`2486`、`2488`、`2489`、`memory`、`mutex`、`process.h`、`stdio.h`、`windows.h`、`windows.system.threading.h`、`wrl\client.h`、`wrl\event.h`、`wrl\ftm.h`、`wrl\wrappers\corewrappers.h`|—|
|0754|[`mars/boost/libs/thread/src/win32/tss_dll.cpp`](../../../mars/boost/libs/thread/src/win32/tss_dll.cpp)|C++ 实现：tss_cleanup_implemented|`2382`、`2402`、`windows.h`|—|
|0755|[`mars/boost/libs/thread/src/win32/tss_pe.cpp`](../../../mars/boost/libs/thread/src/win32/tss_pe.cpp)|C++ 实现：tss_cleanup_implemented|`cstdlib`、`2382`、`2402`、`stdlib.h`、`windows.h`|—|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0756|[`mars/boost/limits.hpp`](../../../mars/boost/limits.hpp)|模板头：numeric_limits<BOOST_LLT>|`climits`、`limits`、`0187`|`0378`、`0417`、`0425`、`0462`、`0524`、`0525`、`0527`、`0531`、`0534`、`0535`、`0536`、`0539`、`0540`、`0633`、`0641`、`0642`、`0643`、`0644`、`0647`、`0762`、`1672`、`1675`、`1676`、`1679`、`1682`、`2027`、`2029`、`2030`、`2036`、`2037`、`2041`|
|0757|[`mars/boost/make_shared.hpp`](../../../mars/boost/make_shared.hpp)|模板头：make_shared|`2327`|`2262`|

## mars/boost/math · Boost 模板与平台实现 / math

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0758|[`mars/boost/math/common_factor_ct.hpp`](../../../mars/boost/math/common_factor_ct.hpp)|模板头：static_gcd_helper_t|`0187`、`0769`、`1482`|`2690`|

## mars/boost/math/policies · Boost 模板与平台实现 / math / policies

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0759|[`mars/boost/math/policies/policy.hpp`](../../../mars/boost/math/policies/policy.hpp)|模板头：precision|`limits`、`limits.h`、`0086`、`0765`、`0807`、`1450`、`1451`、`1464`、`1475`、`1501`、`1561`、`1566`、`1588`、`1597`、`2337`、`2599`、`math.h`、`stddef.h`、`stdlib.h`|`0763`|

## mars/boost/math/special_functions/detail · Boost 模板与平台实现 / math / special_functions / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0760|[`mars/boost/math/special_functions/detail/fp_traits.hpp`](../../../mars/boost/math/special_functions/detail/fp_traits.hpp)|模板头：native_tag|`cstring`、`0086`、`0378`、`0448`、`2337`、`2585`|`0762`、`0764`|
|0761|[`mars/boost/math/special_functions/detail/round_fwd.hpp`](../../../mars/boost/math/special_functions/detail/round_fwd.hpp)|模板头：round_fwd|`0187`、`0766`|`0763`|

## mars/boost/math/special_functions · Boost 模板与平台实现 / math / special_functions

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0762|[`mars/boost/math/special_functions/fpclassify.hpp`](../../../mars/boost/math/special_functions/fpclassify.hpp)|模板头：is_nan_helper|`float.h`、`0219`、`0756`、`0760`、`0763`、`0767`、`2585`、`math.h`、`quadmath.h`|`0644`|
|0763|[`mars/boost/math/special_functions/math_fwd.hpp`](../../../mars/boost/math/special_functions/math_fwd.hpp)|模板头：laguerre_result|`0220`、`0759`、`0761`、`0766`、`1450`、`2656`|`0762`、`0764`|
|0764|[`mars/boost/math/special_functions/sign.hpp`](../../../mars/boost/math/special_functions/sign.hpp)|模板头：signbit_impl|`0760`、`0763`、`0765`|`0644`|

## mars/boost/math/tools · Boost 模板与平台实现 / math / tools

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0765|[`mars/boost/math/tools/config.hpp`](../../../mars/boost/math/tools/config.hpp)|模板头：is_integer_for_rounding|`algorithm`、`cfloat`、`climits`、`float.h`、`iomanip`、`iostream`、`limits`、`0187`、`0219`、`0378`、`0449`、`0476`、`0768`、`1663`、`1732`、`2513`、`2585`、`2588`、`math.h`、`type_traits`、`typeinfo`|`0759`、`0764`、`0766`、`0767`|
|0766|[`mars/boost/math/tools/promotion.hpp`](../../../mars/boost/math/tools/promotion.hpp)|模板头：promote_arg|`0765`、`0800`、`1475`、`1549`、`1552`、`2337`、`2578`、`2585`、`2588`、`2599`、`2612`|`0761`、`0763`|
|0767|[`mars/boost/math/tools/real_cast.hpp`](../../../mars/boost/math/tools/real_cast.hpp)|模板头：real_cast|`0765`|`0762`|
|0768|[`mars/boost/math/tools/user.hpp`](../../../mars/boost/math/tools/user.hpp)|模板头：user|—|`0765`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0769|[`mars/boost/math_fwd.hpp`](../../../mars/boost/math_fwd.hpp)|模板头：math_fwd|`0378`|`0758`|
|0770|[`mars/boost/mem_fn.hpp`](../../../mars/boost/mem_fn.hpp)|模板头：mem_fn|`0140`|`0135`、`0505`|
|0771|[`mars/boost/memory_order.hpp`](../../../mars/boost/memory_order.hpp)|模板头：memory_order|—|`0091`、`0113`、`0114`、`0115`、`0116`、`0117`、`0118`、`0119`、`0120`、`0121`、`0122`、`0123`、`0124`、`0125`、`0127`、`0128`、`0132`、`0650`、`0750`|

## mars/boost/move · Boost 模板与平台实现 / move

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0772|[`mars/boost/move/adl_move_swap.hpp`](../../../mars/boost/move/adl_move_swap.hpp)|模板头：dont_care|`algorithm`、`bits/move.h`、`bits/stl_algobase.h`、`bits/stl_move.h`、`cstddef`、`0187`、`0794`、`type_traits`、`utility`|`0265`、`0269`、`0278`、`0288`、`0293`、`0792`、`2683`|
|0773|[`mars/boost/move/algorithm.hpp`](../../../mars/boost/move/algorithm.hpp)|模板头：move|`algorithm`、`0187`、`0456`、`0776`、`0777`、`0788`、`0794`、`memory`|`0790`|
|0774|[`mars/boost/move/core.hpp`](../../../mars/boost/move/core.hpp)|模板头：rv|`0187`、`0776`、`0777`、`0780`、`0785`、`0787`|`0791`、`0794`|
|0775|[`mars/boost/move/default_delete.hpp`](../../../mars/boost/move/default_delete.hpp)|模板头：def_del_compatible_cond|`cstddef`、`0187`、`0776`、`0777`、`0786`、`0787`、`0794`、`2337`|`0792`|

## mars/boost/move/detail · Boost 模板与平台实现 / move / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0776|[`mars/boost/move/detail/config_begin.hpp`](../../../mars/boost/move/detail/config_begin.hpp)|模板头：config_begin|`0187`|`0773`、`0774`、`0775`、`0785`、`0788`、`0789`、`0790`、`0791`、`0792`、`0793`、`0794`|
|0777|[`mars/boost/move/detail/config_end.hpp`](../../../mars/boost/move/detail/config_end.hpp)|模板头：config_end|—|`0773`、`0774`、`0775`、`0785`、`0788`、`0789`、`0790`、`0791`、`0792`、`0793`、`0794`|
|0778|[`mars/boost/move/detail/fwd_macros.hpp`](../../../mars/boost/move/detail/fwd_macros.hpp)|模板头：unvoid|`0187`、`0787`|`0260`、`0263`、`0271`、`0274`、`0288`、`0289`、`0293`、`0544`、`0789`|
|0779|[`mars/boost/move/detail/iterator_traits.hpp`](../../../mars/boost/move/detail/iterator_traits.hpp)|模板头：iterator_traits|`cstddef`、`0187`、`0783`、`0784`|`0545`、`0788`|
|0780|[`mars/boost/move/detail/meta_utils.hpp`](../../../mars/boost/move/detail/meta_utils.hpp)|模板头：is_different|`cstddef`、`0187`、`0781`|`0774`、`0782`、`0785`、`0791`、`0794`|
|0781|[`mars/boost/move/detail/meta_utils_core.hpp`](../../../mars/boost/move/detail/meta_utils_core.hpp)|模板头：if_c|`0187`|`0545`、`0780`|
|0782|[`mars/boost/move/detail/move_helpers.hpp`](../../../mars/boost/move/detail/move_helpers.hpp)|模板头：move_helpers|`0187`、`0780`、`0794`|`0293`、`2366`|
|0783|[`mars/boost/move/detail/std_ns_begin.hpp`](../../../mars/boost/move/detail/std_ns_begin.hpp)|模板头：std_ns_begin|—|`0280`、`0550`、`0779`|
|0784|[`mars/boost/move/detail/std_ns_end.hpp`](../../../mars/boost/move/detail/std_ns_end.hpp)|模板头：std_ns_end|—|`0280`、`0550`、`0779`|
|0785|[`mars/boost/move/detail/type_traits.hpp`](../../../mars/boost/move/detail/type_traits.hpp)|模板头：is_reference|`cstddef`、`0086`、`0187`、`0776`、`0777`、`0780`、`0787`、`2337`、`msl_utility`|`0276`、`0282`、`0547`、`0774`、`0791`|
|0786|[`mars/boost/move/detail/unique_ptr_meta_utils.hpp`](../../../mars/boost/move/detail/unique_ptr_meta_utils.hpp)|模板头：nat|`cstddef`、`0187`|`0775`、`0789`、`0792`|
|0787|[`mars/boost/move/detail/workaround.hpp`](../../../mars/boost/move/detail/workaround.hpp)|模板头：workaround|`0187`|`0774`、`0775`、`0778`、`0785`、`0789`、`0792`|

## mars/boost/move · Boost 模板与平台实现 / move

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0788|[`mars/boost/move/iterator.hpp`](../../../mars/boost/move/iterator.hpp)|模板头：move_iterator|`0187`、`0776`、`0777`、`0779`、`0794`|`0269`、`0293`、`0773`、`0790`|
|0789|[`mars/boost/move/make_unique.hpp`](../../../mars/boost/move/make_unique.hpp)|模板头：unique_ptr_if|`cstddef`、`0187`、`0776`、`0777`、`0778`、`0786`、`0787`、`0792`、`0794`|`2377`|
|0790|[`mars/boost/move/move.hpp`](../../../mars/boost/move/move.hpp)|模板头：move|`0187`、`0773`、`0776`、`0777`、`0788`、`0791`、`0793`|`0343`、`0353`、`0356`、`0358`、`0359`、`0361`、`0362`、`0365`、`2683`|
|0791|[`mars/boost/move/traits.hpp`](../../../mars/boost/move/traits.hpp)|模板头：has_trivial_destructor_after_move|`0187`、`0774`、`0776`、`0777`、`0780`、`0785`|`0293`、`0790`、`0793`、`2394`|
|0792|[`mars/boost/move/unique_ptr.hpp`](../../../mars/boost/move/unique_ptr.hpp)|模板头：is_noncopyable|`cstddef`、`0086`、`0187`、`0772`、`0775`、`0776`、`0777`、`0786`、`0787`、`0794`、`2337`|`0789`、`2373`、`2377`|
|0793|[`mars/boost/move/utility.hpp`](../../../mars/boost/move/utility.hpp)|模板头：move_if_noexcept|`0187`、`0776`、`0777`、`0791`、`0794`、`utility`|`0790`、`1691`、`2394`|
|0794|[`mars/boost/move/utility_core.hpp`](../../../mars/boost/move/utility_core.hpp)|模板头：enable_move_utility_emulation|`0187`、`0774`、`0776`、`0777`、`0780`、`2337`、`utility`|`0260`、`0263`、`0265`、`0269`、`0271`、`0274`、`0278`、`0288`、`0293`、`0519`、`0544`、`0772`、`0773`、`0775`、`0782`、`0788`、`0789`、`0792`、`0793`|

## mars/boost/mpl · Boost 模板与平台实现 / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0795|[`mars/boost/mpl/O1_size.hpp`](../../../mars/boost/mpl/O1_size.hpp)|模板头：O1_size|`0796`、`0809`、`0878`、`0889`、`1569`|`1465`、`1487`、`1567`、`2690`|
|0796|[`mars/boost/mpl/O1_size_fwd.hpp`](../../../mars/boost/mpl/O1_size_fwd.hpp)|模板头：O1_size_fwd|—|`0795`、`0809`、`1502`、`1598`|
|0797|[`mars/boost/mpl/advance.hpp`](../../../mars/boost/mpl/advance.hpp)|模板头：advance_impl|`0798`、`0803`、`0811`、`0812`、`0889`、`0891`、`1436`、`1475`、`1495`、`1540`、`1546`、`1593`|`0817`、`1554`、`2672`|
|0798|[`mars/boost/mpl/advance_fwd.hpp`](../../../mars/boost/mpl/advance_fwd.hpp)|模板头：advance_fwd|`0820`|`0797`、`1607`|
|0799|[`mars/boost/mpl/always.hpp`](../../../mars/boost/mpl/always.hpp)|模板头：always|`0816`、`0886`、`1414`|`0634`、`1488`、`1717`、`1718`|
|0800|[`mars/boost/mpl/and.hpp`](../../../mars/boost/mpl/and.hpp)|模板头：and|`0850`、`0867`、`0878`、`0880`、`0889`、`0890`、`1446`|`0044`、`0046`、`0047`、`0450`、`0629`、`0631`、`0633`、`0634`、`0766`、`1486`、`1539`、`1662`、`1677`、`1706`、`1707`、`1711`、`1717`、`1719`、`2139`、`2159`、`2173`|
|0801|[`mars/boost/mpl/apply.hpp`](../../../mars/boost/mpl/apply.hpp)|模板头：apply|`0802`、`0803`、`0830`、`0831`、`0839`、`0840`、`0850`、`0851`、`0853`、`0867`、`0878`、`0886`、`0891`、`1414`、`1415`、`1418`、`1419`、`1493`、`1497`、`1555`、`1870`、`1871`、`1913`、`1914`|`0040`、`0042`、`0634`、`0856`、`0872`、`0873`、`0874`、`1427`、`1488`、`1542`、`1566`、`1694`、`1711`、`1717`、`1719`|
|0802|[`mars/boost/mpl/apply_fwd.hpp`](../../../mars/boost/mpl/apply_fwd.hpp)|模板头：apply_fwd|`0827`、`0850`、`0867`、`0886`、`0891`、`1414`、`1418`、`1497`、`1870`、`1871`、`1914`|`0039`、`0801`|
|0803|[`mars/boost/mpl/apply_wrap.hpp`](../../../mars/boost/mpl/apply_wrap.hpp)|模板头：apply_wrap_impl0_bcb|`0815`、`0824`、`0827`、`0830`、`0831`、`0840`、`0850`、`0851`、`0860`、`0867`、`0881`、`0884`、`0886`、`1412`、`1415`、`1418`、`1497`、`1871`、`1913`、`1914`、`1954`|`0797`、`0801`、`0811`、`0812`、`0892`、`0893`、`1444`、`1454`、`1706`、`1718`|
|0804|[`mars/boost/mpl/arg.hpp`](../../../mars/boost/mpl/arg.hpp)|模板头：arg<i_>|`0805`、`0813`、`0816`、`0830`、`0839`、`0847`、`0850`、`0867`、`0886`、`0887`、`0891`、`1414`、`1418`、`1497`、`1870`、`1913`、`1914`|`0859`、`1464`、`1555`、`1567`、`2691`|
|0805|[`mars/boost/mpl/arg_fwd.hpp`](../../../mars/boost/mpl/arg_fwd.hpp)|模板头：arg_fwd|`0810`、`0891`|`0804`、`1485`|
|0806|[`mars/boost/mpl/assert.hpp`](../../../mars/boost/mpl/assert.hpp)|模板头：assert|`cstddef`、`0187`、`0810`、`0830`、`0833`、`0834`、`0840`、`0842`、`0845`、`0847`、`0851`、`0886`、`0890`、`1436`、`1437`、`1475`、`1549`、`1870`|`0046`、`0170`、`0186`、`0629`、`0887`、`1425`、`1426`、`1694`、`1711`、`1719`、`2205`、`2690`|
|0807|[`mars/boost/mpl/at.hpp`](../../../mars/boost/mpl/at.hpp)|模板头：at_c|`0808`、`0817`、`0878`、`0889`、`0891`、`1540`、`1569`|`0759`|
|0808|[`mars/boost/mpl/at_fwd.hpp`](../../../mars/boost/mpl/at_fwd.hpp)|模板头：at_fwd|—|`0807`、`1571`、`1599`|

## mars/boost/mpl/aux_ · Boost 模板与平台实现 / 模板元编程 / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0809|[`mars/boost/mpl/aux_/O1_size_impl.hpp`](../../../mars/boost/mpl/aux_/O1_size_impl.hpp)|模板头：O1_size_impl|`0796`、`0832`、`0840`、`0847`、`0851`、`0864`、`1475`、`1540`|`0795`|
|0810|[`mars/boost/mpl/aux_/adl_barrier.hpp`](../../../mars/boost/mpl/aux_/adl_barrier.hpp)|模板头：adl_barrier|`0822`、`0833`、`0851`|`0805`、`0806`、`0888`、`1447`、`1481`、`1483`、`1484`、`1541`、`1555`、`1591`、`1660`|
|0811|[`mars/boost/mpl/aux_/advance_backward.hpp`](../../../mars/boost/mpl/aux_/advance_backward.hpp)|模板头：advance_backward|`0803`、`0831`、`0850`、`0867`、`0891`、`1499`、`1559`、`1870`、`1913`、`1914`|`0797`|
|0812|[`mars/boost/mpl/aux_/advance_forward.hpp`](../../../mars/boost/mpl/aux_/advance_forward.hpp)|模板头：advance_forward|`0803`、`0831`、`0850`、`0867`、`0891`、`1499`、`1547`、`1870`、`1913`、`1914`|`0797`|
|0813|[`mars/boost/mpl/aux_/arg_typedef.hpp`](../../../mars/boost/mpl/aux_/arg_typedef.hpp)|模板头：arg_typedef|`0839`、`0851`|`0804`|
|0814|[`mars/boost/mpl/aux_/arithmetic_op.hpp`](../../../mars/boost/mpl/aux_/arithmetic_op.hpp)|模板头：AUX778076_OP_IMPL_NAME<integral_c_tag,integral_c_tag>|`0847`、`0850`、`0851`、`0867`、`0879`、`0893`、`1436`、`1482`、`1870`|`1544`、`1556`、`1594`|
|0815|[`mars/boost/mpl/aux_/arity.hpp`](../../../mars/boost/mpl/aux_/arity.hpp)|模板头：arity|`0830`、`0847`、`0891`|`0803`、`0816`、`0889`、`1560`|
|0816|[`mars/boost/mpl/aux_/arity_spec.hpp`](../../../mars/boost/mpl/aux_/arity_spec.hpp)|模板头：arity_spec|`0815`、`0830`、`0839`、`0847`、`0848`、`1418`、`1433`、`1480`、`1497`|`0799`、`0804`、`1444`|
|0817|[`mars/boost/mpl/aux_/at_impl.hpp`](../../../mars/boost/mpl/aux_/at_impl.hpp)|模板头：at_impl|`0797`、`1434`、`1442`、`1453`|`0807`|
|0818|[`mars/boost/mpl/aux_/begin_end_impl.hpp`](../../../mars/boost/mpl/aux_/begin_end_impl.hpp)|模板头：begin_type|`0831`、`0861`、`0886`、`1434`、`1443`、`1462`、`1570`、`1659`|`1442`|
|0819|[`mars/boost/mpl/aux_/clear_impl.hpp`](../../../mars/boost/mpl/aux_/clear_impl.hpp)|模板头：clear_impl|`0831`、`1434`、`1449`|`1448`|
|0820|[`mars/boost/mpl/aux_/common_name_wknd.hpp`](../../../mars/boost/mpl/aux_/common_name_wknd.hpp)|模板头：common_name_wknd|`0851`|`0798`、`0869`、`1455`、`1464`、`1542`、`1548`|
|0821|[`mars/boost/mpl/aux_/comparison_op.hpp`](../../../mars/boost/mpl/aux_/comparison_op.hpp)|模板头：AUX778076_OP_IMPL_NAME<integral_c_tag,integral_c_tag>|`0837`、`0847`、`0850`、`0867`、`0893`、`1436`、`1446`、`1870`|`1459`、`1469`、`1470`、`1495`、`1496`、`1550`|

## mars/boost/mpl/aux_/config · Boost 模板与平台实现 / 模板元编程 / aux_ / 编译配置

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0822|[`mars/boost/mpl/aux_/config/adl.hpp`](../../../mars/boost/mpl/aux_/config/adl.hpp)|模板头：adl|`0833`、`0838`、`0840`、`0851`|`0810`|
|0823|[`mars/boost/mpl/aux_/config/arrays.hpp`](../../../mars/boost/mpl/aux_/config/arrays.hpp)|模板头：arrays|`0840`、`0851`|`1437`、`1580`|
|0824|[`mars/boost/mpl/aux_/config/bcc.hpp`](../../../mars/boost/mpl/aux_/config/bcc.hpp)|模板头：bcc|`0851`|`0803`、`1565`|
|0825|[`mars/boost/mpl/aux_/config/bind.hpp`](../../../mars/boost/mpl/aux_/config/bind.hpp)|模板头：bind|`0840`、`0851`|`1444`、`1445`|
|0826|[`mars/boost/mpl/aux_/config/compiler.hpp`](../../../mars/boost/mpl/aux_/config/compiler.hpp)|模板头：compiler|`0827`、`0830`、`0833`、`0840`、`0848`、`0851`|`0867`|
|0827|[`mars/boost/mpl/aux_/config/ctps.hpp`](../../../mars/boost/mpl/aux_/config/ctps.hpp)|模板头：ctps|`0187`、`0851`|`0802`、`0803`、`0826`、`0839`、`0856`、`0857`、`0869`、`0874`、`0880`、`0886`、`0893`、`1427`、`1428`、`1429`、`1435`、`1444`、`1475`、`1482`、`1485`、`1509`、`1545`、`1554`、`1565`、`1581`、`1598`、`1599`、`1600`、`1602`、`1603`、`1604`、`1605`、`1606`、`1607`、`1644`、`1649`、`1650`、`1651`、`1652`、`1653`、`1654`、`1655`、`1656`、`1657`、`1658`、`2676`、`2684`、`2685`、`2688`|
|0828|[`mars/boost/mpl/aux_/config/dependent_nttp.hpp`](../../../mars/boost/mpl/aux_/config/dependent_nttp.hpp)|模板头：dependent_nttp|`0833`、`0851`|`2207`、`2208`|
|0829|[`mars/boost/mpl/aux_/config/dmc_ambiguous_ctps.hpp`](../../../mars/boost/mpl/aux_/config/dmc_ambiguous_ctps.hpp)|模板头：dmc_ambiguous_ctps|`0851`|`0859`、`1444`、`1445`|
|0830|[`mars/boost/mpl/aux_/config/dtp.hpp`](../../../mars/boost/mpl/aux_/config/dtp.hpp)|模板头：dtp|`0851`|`0801`、`0803`、`0804`、`0806`、`0815`、`0816`、`0826`、`0889`、`1413`、`1444`、`1560`|
|0831|[`mars/boost/mpl/aux_/config/eti.hpp`](../../../mars/boost/mpl/aux_/config/eti.hpp)|模板头：eti|`0840`、`0851`|`0801`、`0803`、`0811`、`0812`、`0818`、`0819`、`0857`、`0871`、`0882`、`0885`、`0889`、`0893`、`1432`、`1436`、`1453`、`1486`、`1546`、`1553`、`1569`、`1593`|
|0832|[`mars/boost/mpl/aux_/config/forwarding.hpp`](../../../mars/boost/mpl/aux_/config/forwarding.hpp)|模板头：forwarding|`0851`|`0809`、`0852`、`0892`、`1425`、`1426`、`1454`、`1488`、`1568`|
|0833|[`mars/boost/mpl/aux_/config/gcc.hpp`](../../../mars/boost/mpl/aux_/config/gcc.hpp)|模板头：gcc|—|`0806`、`0810`、`0822`、`0826`、`0828`、`0843`、`0848`、`0849`、`0882`、`0890`、`1462`、`1473`|
|0834|[`mars/boost/mpl/aux_/config/gpu.hpp`](../../../mars/boost/mpl/aux_/config/gpu.hpp)|模板头：gpu|`0187`|`0806`|
|0835|[`mars/boost/mpl/aux_/config/has_apply.hpp`](../../../mars/boost/mpl/aux_/config/has_apply.hpp)|模板头：has_apply|`0836`、`0840`、`0851`|`0860`|
|0836|[`mars/boost/mpl/aux_/config/has_xxx.hpp`](../../../mars/boost/mpl/aux_/config/has_xxx.hpp)|模板头：has_xxx|`0844`、`0851`|`0835`、`1473`|
|0837|[`mars/boost/mpl/aux_/config/integral.hpp`](../../../mars/boost/mpl/aux_/config/integral.hpp)|模板头：integral|`0840`、`0851`|`0821`、`0879`、`1436`、`1475`、`1546`、`2206`、`2207`、`2208`、`2209`|
|0838|[`mars/boost/mpl/aux_/config/intel.hpp`](../../../mars/boost/mpl/aux_/config/intel.hpp)|模板头：intel|`0187`|`0822`、`0863`|
|0839|[`mars/boost/mpl/aux_/config/lambda.hpp`](../../../mars/boost/mpl/aux_/config/lambda.hpp)|模板头：lambda|`0827`、`0848`|`0801`、`0804`、`0813`、`0816`、`0877`、`0878`、`0889`、`1432`、`1434`、`1493`、`1494`|
|0840|[`mars/boost/mpl/aux_/config/msvc.hpp`](../../../mars/boost/mpl/aux_/config/msvc.hpp)|模板头：msvc|`0187`|`0801`、`0803`、`0806`、`0809`、`0822`、`0823`、`0825`、`0826`、`0831`、`0835`、`0837`、`0841`、`0842`、`0843`、`0845`、`0848`、`0863`、`0876`、`0878`、`0884`、`0886`、`0887`、`0893`、`1424`、`1437`、`1462`、`1473`、`1486`、`1508`、`1551`、`1552`、`1659`|
|0841|[`mars/boost/mpl/aux_/config/msvc_typename.hpp`](../../../mars/boost/mpl/aux_/config/msvc_typename.hpp)|模板头：msvc_typename|`0840`、`0851`|`1473`|
|0842|[`mars/boost/mpl/aux_/config/nttp.hpp`](../../../mars/boost/mpl/aux_/config/nttp.hpp)|模板头：nttp|`0840`、`0851`|`0806`、`0891`|
|0843|[`mars/boost/mpl/aux_/config/operators.hpp`](../../../mars/boost/mpl/aux_/config/operators.hpp)|模板头：operators|`0833`、`0840`、`0851`|`0894`、`1583`|
|0844|[`mars/boost/mpl/aux_/config/overload_resolution.hpp`](../../../mars/boost/mpl/aux_/config/overload_resolution.hpp)|模板头：overload_resolution|`0851`|`0836`、`0889`|
|0845|[`mars/boost/mpl/aux_/config/pp_counter.hpp`](../../../mars/boost/mpl/aux_/config/pp_counter.hpp)|模板头：pp_counter|`0840`|`0806`|
|0846|[`mars/boost/mpl/aux_/config/preprocessor.hpp`](../../../mars/boost/mpl/aux_/config/preprocessor.hpp)|模板头：preprocessor|`0851`|`0867`、`1412`、`1413`、`1414`、`1415`、`1416`、`1418`、`1421`、`1422`、`1501`、`1597`、`1605`|
|0847|[`mars/boost/mpl/aux_/config/static_constant.hpp`](../../../mars/boost/mpl/aux_/config/static_constant.hpp)|模板头：static_constant|`0187`|`0804`、`0806`、`0809`、`0814`、`0815`、`0816`、`0821`、`0852`、`0863`、`0870`、`0871`、`0893`、`1425`、`1426`、`1429`、`1432`、`1444`、`1446`、`1454`、`1473`、`1482`、`1484`、`1485`、`1546`、`1577`、`2206`、`2207`、`2208`、`2209`|
|0848|[`mars/boost/mpl/aux_/config/ttp.hpp`](../../../mars/boost/mpl/aux_/config/ttp.hpp)|模板头：ttp|`0833`、`0840`、`0851`|`0816`、`0826`、`0839`、`0859`、`0875`、`0889`、`1432`、`1444`、`1565`、`2685`|
|0849|[`mars/boost/mpl/aux_/config/typeof.hpp`](../../../mars/boost/mpl/aux_/config/typeof.hpp)|模板头：typeof|`0833`|`1598`、`1599`、`1600`、`1601`、`1602`、`1603`、`1604`、`1605`、`1606`、`1610`、`1611`、`1642`、`1643`、`1644`、`1645`、`1646`、`1649`、`1650`、`1651`、`1652`、`1653`、`1654`、`1655`、`1656`、`1657`、`1658`|
|0850|[`mars/boost/mpl/aux_/config/use_preprocessed.hpp`](../../../mars/boost/mpl/aux_/config/use_preprocessed.hpp)|模板头：use_preprocessed|—|`0800`、`0801`、`0802`、`0803`、`0804`、`0811`、`0812`、`0814`、`0821`、`0856`、`0859`、`0873`、`0874`、`0876`、`1427`、`1432`、`1444`、`1445`、`1501`、`1529`、`1530`、`1531`、`1532`、`1533`、`1534`、`1535`、`1536`、`1537`、`1538`、`1552`、`1555`、`1565`、`1597`、`1649`、`1650`、`1651`、`1652`、`1653`、`1654`、`1655`、`1656`、`1657`、`1658`|
|0851|[`mars/boost/mpl/aux_/config/workaround.hpp`](../../../mars/boost/mpl/aux_/config/workaround.hpp)|模板头：workaround|`0476`|`0801`、`0803`、`0806`、`0809`、`0810`、`0813`、`0814`、`0820`、`0822`、`0823`、`0824`、`0825`、`0826`、`0827`、`0828`、`0829`、`0830`、`0831`、`0832`、`0835`、`0836`、`0837`、`0841`、`0842`、`0843`、`0844`、`0846`、`0848`、`0857`、`0863`、`0867`、`0870`、`0876`、`0878`、`0880`、`0882`、`0884`、`0887`、`0890`、`0893`、`1424`、`1430`、`1431`、`1436`、`1437`、`1462`、`1473`、`1475`、`1482`、`1483`、`1486`、`1488`、`1507`、`1508`、`1551`、`1565`、`1569`、`1577`、`1605`、`1607`、`1659`|

## mars/boost/mpl/aux_ · Boost 模板与平台实现 / 模板元编程 / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0852|[`mars/boost/mpl/aux_/contains_impl.hpp`](../../../mars/boost/mpl/aux_/contains_impl.hpp)|模板头：contains_impl|`0832`、`0847`、`1434`、`1442`、`1452`、`1463`、`1549`、`2599`|`1451`|
|0853|[`mars/boost/mpl/aux_/count_args.hpp`](../../../mars/boost/mpl/aux_/count_args.hpp)|模板头：AUX778076_IS_ARG_TEMPLATE_NAME|`1418`、`1421`、`1870`、`1899`、`1900`、`1913`、`1965`|`0801`、`1429`、`1444`|
|0854|[`mars/boost/mpl/aux_/empty_impl.hpp`](../../../mars/boost/mpl/aux_/empty_impl.hpp)|模板头：empty_impl|`1434`、`1442`、`1457`、`2599`|`1456`|
|0855|[`mars/boost/mpl/aux_/find_if_pred.hpp`](../../../mars/boost/mpl/aux_/find_if_pred.hpp)|模板头：find_if_pred|`0872`、`1549`|`1464`|
|0856|[`mars/boost/mpl/aux_/fold_impl.hpp`](../../../mars/boost/mpl/aux_/fold_impl.hpp)|模板头：fold_impl|`0801`、`0827`、`0850`、`0857`、`0867`、`1453`、`1475`、`1548`、`2599`|`1465`|
|0857|[`mars/boost/mpl/aux_/fold_impl_body.hpp`](../../../mars/boost/mpl/aux_/fold_impl_body.hpp)|模板头：AUX778076_FOLD_IMPL_NAME|`0827`、`0831`、`0851`、`0891`、`1421`、`1499`、`1870`、`1887`、`1914`|`0856`、`0874`|
|0858|[`mars/boost/mpl/aux_/front_impl.hpp`](../../../mars/boost/mpl/aux_/front_impl.hpp)|模板头：front_impl|`1434`、`1442`、`1453`、`1467`|`1466`|
|0859|[`mars/boost/mpl/aux_/full_lambda.hpp`](../../../mars/boost/mpl/aux_/full_lambda.hpp)|模板头：lambda_or|`0804`、`0829`、`0848`、`0850`、`0867`、`0875`、`0889`、`1414`、`1415`、`1418`、`1421`、`1432`、`1445`、`1446`、`1475`、`1481`、`1494`、`1497`、`1560`、`1565`、`1870`、`1871`、`1913`、`1914`|`1493`|
|0860|[`mars/boost/mpl/aux_/has_apply.hpp`](../../../mars/boost/mpl/aux_/has_apply.hpp)|模板头：has_apply|`0835`、`1473`|`0803`|
|0861|[`mars/boost/mpl/aux_/has_begin.hpp`](../../../mars/boost/mpl/aux_/has_begin.hpp)|模板头：has_begin|`1473`|`0818`、`1486`、`1569`|
|0862|[`mars/boost/mpl/aux_/has_key_impl.hpp`](../../../mars/boost/mpl/aux_/has_key_impl.hpp)|模板头：has_key_impl|`1434`、`1472`|`1471`|
|0863|[`mars/boost/mpl/aux_/has_rebind.hpp`](../../../mars/boost/mpl/aux_/has_rebind.hpp)|模板头：has_rebind|`0838`、`0840`、`0847`、`0851`、`0883`、`1435`、`1437`、`1446`、`1473`、`1475`、`2575`|`1432`|
|0864|[`mars/boost/mpl/aux_/has_size.hpp`](../../../mars/boost/mpl/aux_/has_size.hpp)|模板头：has_size|`1473`|`0809`|
|0865|[`mars/boost/mpl/aux_/has_tag.hpp`](../../../mars/boost/mpl/aux_/has_tag.hpp)|模板头：has_tag|`1473`|`1486`、`1569`、`1593`|
|0866|[`mars/boost/mpl/aux_/has_type.hpp`](../../../mars/boost/mpl/aux_/has_type.hpp)|模板头：has_type|`1473`|`1425`、`1426`、`1565`|
|0867|[`mars/boost/mpl/aux_/include_preprocessed.hpp`](../../../mars/boost/mpl/aux_/include_preprocessed.hpp)|模板头：include_preprocessed|`0826`、`0846`、`0851`、`1870`、`2014`|`0800`、`0801`、`0802`、`0803`、`0804`、`0811`、`0812`、`0814`、`0821`、`0856`、`0859`、`0873`、`0874`、`0876`、`1427`、`1432`、`1444`、`1445`、`1501`、`1552`、`1555`、`1565`、`1597`|
|0868|[`mars/boost/mpl/aux_/insert_impl.hpp`](../../../mars/boost/mpl/aux_/insert_impl.hpp)|模板头：insert_impl|`0889`、`1434`、`1448`、`1490`、`1563`、`1567`、`2599`|`1476`|
|0869|[`mars/boost/mpl/aux_/inserter_algorithm.hpp`](../../../mars/boost/mpl/aux_/inserter_algorithm.hpp)|模板头：inserter_algorithm|`0820`、`0827`、`0886`、`0889`、`1414`、`1418`、`1439`、`1448`、`1462`、`1468`、`1475`、`1561`、`1563`、`1860`|`1566`、`1595`|
|0870|[`mars/boost/mpl/aux_/integral_wrapper.hpp`](../../../mars/boost/mpl/aux_/integral_wrapper.hpp)|模板头：AUX_WRAPPER_VALUE_TYPE|`0847`、`0851`、`0891`、`1431`、`1484`、`1870`|`1480`、`1482`、`1540`、`1590`|
|0871|[`mars/boost/mpl/aux_/is_msvc_eti_arg.hpp`](../../../mars/boost/mpl/aux_/is_msvc_eti_arg.hpp)|模板头：is_msvc_eti_arg|`0831`、`0847`、`1437`|`0882`、`0885`、`1569`|
|0872|[`mars/boost/mpl/aux_/iter_apply.hpp`](../../../mars/boost/mpl/aux_/iter_apply.hpp)|模板头：iter_apply1|`0801`、`1453`|`0855`|
|0873|[`mars/boost/mpl/aux_/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|`0801`、`0850`、`0867`、`1436`、`1474`、`1475`、`1499`、`1547`、`1866`、`1870`、`1887`、`1913`、`1965`|`1488`|
|0874|[`mars/boost/mpl/aux_/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/iter_fold_impl.hpp)|模板头：iter_fold_impl|`0801`、`0827`、`0850`、`0857`、`0867`、`1475`、`1548`、`2599`|`1487`|
|0875|[`mars/boost/mpl/aux_/lambda_arity_param.hpp`](../../../mars/boost/mpl/aux_/lambda_arity_param.hpp)|模板头：lambda_arity_param|`0848`|`0859`、`0877`、`0889`、`1494`、`2685`|
|0876|[`mars/boost/mpl/aux_/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/lambda_no_ctps.hpp)|模板头：lambda_or|`0840`、`0850`、`0851`、`0867`、`0878`、`0889`、`1414`、`1415`、`1418`、`1421`、`1432`、`1436`、`1445`、`1446`、`1474`、`1475`、`1485`、`1494`、`1497`、`1560`、`1870`、`1871`、`1913`、`1914`|`1493`|
|0877|[`mars/boost/mpl/aux_/lambda_spec.hpp`](../../../mars/boost/mpl/aux_/lambda_spec.hpp)|模板头：lambda_spec|`0839`、`0875`、`1418`、`1481`、`1494`、`1659`|`1509`、`1568`|
|0878|[`mars/boost/mpl/aux_/lambda_support.hpp`](../../../mars/boost/mpl/aux_/lambda_support.hpp)|模板头：lambda_support|`0839`、`0840`、`0851`、`0888`、`1415`、`1418`、`1437`、`1481`、`1870`、`1913`、`1952`、`2020`|`0450`、`0567`、`0632`、`0636`、`0795`、`0800`、`0801`、`0807`、`0876`、`0880`、`0893`、`1440`、`1442`、`1448`、`1451`、`1453`、`1456`、`1462`、`1463`、`1464`、`1465`、`1466`、`1471`、`1474`、`1475`、`1476`、`1486`、`1487`、`1488`、`1489`、`1490`、`1493`、`1545`、`1546`、`1548`、`1549`、`1552`、`1553`、`1561`、`1563`、`1588`、`1592`、`2206`、`2207`、`2208`、`2209`、`2688`、`2689`|
|0879|[`mars/boost/mpl/aux_/largest_int.hpp`](../../../mars/boost/mpl/aux_/largest_int.hpp)|模板头：integral_rank<bool>|`0187`、`0837`、`1475`、`1480`|`0814`、`2207`、`2208`|
|0880|[`mars/boost/mpl/aux_/logical_op.hpp`](../../../mars/boost/mpl/aux_/logical_op.hpp)|模板头：logical_op|`0827`、`0851`、`0878`、`0889`、`0890`、`1413`、`1415`、`1416`、`1418`、`1422`、`1446`、`1497`、`1870`、`1887`、`1913`|`0800`、`1552`|
|0881|[`mars/boost/mpl/aux_/msvc_dtw.hpp`](../../../mars/boost/mpl/aux_/msvc_dtw.hpp)|模板头：AUX778076_MSVC_DTW_NAME|`1418`|`0803`|
|0882|[`mars/boost/mpl/aux_/msvc_eti_base.hpp`](../../../mars/boost/mpl/aux_/msvc_eti_base.hpp)|模板头：msvc_eti_base_impl|`0831`、`0833`、`0851`、`0871`|`0893`、`1454`、`1546`、`1553`、`1588`|
|0883|[`mars/boost/mpl/aux_/msvc_is_class.hpp`](../../../mars/boost/mpl/aux_/msvc_is_class.hpp)|模板头：is_class_helper|`1435`、`1437`、`1446`、`1475`、`2597`|`0863`、`1486`|
|0884|[`mars/boost/mpl/aux_/msvc_never_true.hpp`](../../../mars/boost/mpl/aux_/msvc_never_true.hpp)|模板头：msvc_never_true|`0840`、`0851`|`0803`|
|0885|[`mars/boost/mpl/aux_/msvc_type.hpp`](../../../mars/boost/mpl/aux_/msvc_type.hpp)|模板头：msvc_type_impl|`0831`、`0871`|`1453`|
|0886|[`mars/boost/mpl/aux_/na.hpp`](../../../mars/boost/mpl/aux_/na.hpp)|模板头：is_na|`0827`、`0840`、`0888`、`1446`|`0799`、`0801`、`0802`、`0803`、`0804`、`0806`、`0818`、`0869`、`0887`、`0889`、`0893`、`1444`、`1445`、`1494`、`1501`、`1509`、`1527`、`1578`、`1583`、`1595`、`1597`、`1646`、`2691`|
|0887|[`mars/boost/mpl/aux_/na_assert.hpp`](../../../mars/boost/mpl/aux_/na_assert.hpp)|模板头：na_assert|`0806`、`0840`、`0851`、`0886`、`2337`|`0804`|
|0888|[`mars/boost/mpl/aux_/na_fwd.hpp`](../../../mars/boost/mpl/aux_/na_fwd.hpp)|模板头：struct|`0810`|`0878`、`0886`|
|0889|[`mars/boost/mpl/aux_/na_spec.hpp`](../../../mars/boost/mpl/aux_/na_spec.hpp)|模板头：na_spec|`0815`、`0830`、`0831`、`0839`、`0844`、`0848`、`0875`、`0886`、`0891`、`1413`、`1415`、`1418`、`1433`、`1446`、`1480`、`1494`|`0795`、`0797`、`0800`、`0807`、`0859`、`0868`、`0869`、`0876`、`0880`、`0893`、`1440`、`1442`、`1448`、`1451`、`1453`、`1454`、`1456`、`1462`、`1463`、`1464`、`1465`、`1466`、`1471`、`1473`、`1474`、`1475`、`1476`、`1486`、`1487`、`1488`、`1489`、`1490`、`1542`、`1543`、`1545`、`1546`、`1548`、`1549`、`1552`、`1553`、`1554`、`1560`、`1561`、`1563`、`1567`、`1569`、`1588`、`1592`、`1659`、`2206`、`2207`、`2208`、`2209`|
|0890|[`mars/boost/mpl/aux_/nested_type_wknd.hpp`](../../../mars/boost/mpl/aux_/nested_type_wknd.hpp)|模板头：nested_type_wknd|`0833`、`0851`|`0800`、`0806`、`0880`、`1549`、`1552`|
|0891|[`mars/boost/mpl/aux_/nttp_decl.hpp`](../../../mars/boost/mpl/aux_/nttp_decl.hpp)|模板头：nttp_decl|`0842`、`1870`|`0797`、`0801`、`0802`、`0804`、`0805`、`0807`、`0811`、`0812`、`0815`、`0857`、`0870`、`0889`、`0893`、`1428`、`1429`、`1432`、`1437`、`1444`、`1481`、`1485`、`1541`、`1549`、`1555`、`1560`、`1599`、`1604`、`1607`、`1645`|
|0892|[`mars/boost/mpl/aux_/numeric_cast_utils.hpp`](../../../mars/boost/mpl/aux_/numeric_cast_utils.hpp)|模板头：cast1st_impl|`0803`、`0832`、`1551`|`0893`|
|0893|[`mars/boost/mpl/aux_/numeric_op.hpp`](../../../mars/boost/mpl/aux_/numeric_op.hpp)|模板头：AUX778076_OP_IMPL_NAME|`0803`、`0827`、`0831`、`0840`、`0847`、`0851`、`0878`、`0882`、`0886`、`0889`、`0891`、`0892`、`1412`、`1413`、`1415`、`1416`、`1418`、`1419`、`1421`、`1422`、`1436`、`1475`、`1497`、`1551`、`1593`、`1870`、`1887`、`1913`、`1914`|`0814`、`0821`|
|0894|[`mars/boost/mpl/aux_/overload_names.hpp`](../../../mars/boost/mpl/aux_/overload_names.hpp)|模板头：overload_names|`0843`、`1424`、`1431`|`1577`、`1583`|

## mars/boost/mpl/aux_/preprocessed/bcc · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / bcc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0895|[`mars/boost/mpl/aux_/preprocessed/bcc/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|0896|[`mars/boost/mpl/aux_/preprocessed/bcc/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|0897|[`mars/boost/mpl/aux_/preprocessed/bcc/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/and.hpp)|模板头：and_impl|—|—|
|0898|[`mars/boost/mpl/aux_/preprocessed/bcc/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/apply.hpp)|模板头：apply< F,na,na,na,na,na >|—|—|
|0899|[`mars/boost/mpl/aux_/preprocessed/bcc/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|0900|[`mars/boost/mpl/aux_/preprocessed/bcc/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/apply_wrap.hpp)|模板头：apply_wrap_impl0_bcb|—|—|
|0901|[`mars/boost/mpl/aux_/preprocessed/bcc/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/arg.hpp)|模板头：apply|—|—|
|0902|[`mars/boost/mpl/aux_/preprocessed/bcc/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|0903|[`mars/boost/mpl/aux_/preprocessed/bcc/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/bind.hpp)|模板头：resolve_bind_arg|—|—|
|0904|[`mars/boost/mpl/aux_/preprocessed/bcc/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|0905|[`mars/boost/mpl/aux_/preprocessed/bcc/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/bitand.hpp)|模板头：bitand_impl|—|—|
|0906|[`mars/boost/mpl/aux_/preprocessed/bcc/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/bitor.hpp)|模板头：bitor_impl|—|—|
|0907|[`mars/boost/mpl/aux_/preprocessed/bcc/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/bitxor.hpp)|模板头：bitxor_impl|—|—|
|0908|[`mars/boost/mpl/aux_/preprocessed/bcc/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0909|[`mars/boost/mpl/aux_/preprocessed/bcc/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/divides.hpp)|模板头：divides_impl|—|—|
|0910|[`mars/boost/mpl/aux_/preprocessed/bcc/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/equal_to.hpp)|模板头：equal_to_impl|—|—|
|0911|[`mars/boost/mpl/aux_/preprocessed/bcc/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|0912|[`mars/boost/mpl/aux_/preprocessed/bcc/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/full_lambda.hpp)|模板头：lambda_or|—|—|
|0913|[`mars/boost/mpl/aux_/preprocessed/bcc/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/greater.hpp)|模板头：greater_impl|—|—|
|0914|[`mars/boost/mpl/aux_/preprocessed/bcc/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|0915|[`mars/boost/mpl/aux_/preprocessed/bcc/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/inherit.hpp)|模板头：inherit5|—|—|
|0916|[`mars/boost/mpl/aux_/preprocessed/bcc/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|0917|[`mars/boost/mpl/aux_/preprocessed/bcc/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|0918|[`mars/boost/mpl/aux_/preprocessed/bcc/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|0919|[`mars/boost/mpl/aux_/preprocessed/bcc/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/less.hpp)|模板头：less_impl|—|—|
|0920|[`mars/boost/mpl/aux_/preprocessed/bcc/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/less_equal.hpp)|模板头：less_equal_impl|—|—|
|0921|[`mars/boost/mpl/aux_/preprocessed/bcc/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0922|[`mars/boost/mpl/aux_/preprocessed/bcc/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|0923|[`mars/boost/mpl/aux_/preprocessed/bcc/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0924|[`mars/boost/mpl/aux_/preprocessed/bcc/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/minus.hpp)|模板头：minus_impl|—|—|
|0925|[`mars/boost/mpl/aux_/preprocessed/bcc/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/modulus.hpp)|模板头：modulus_impl|—|—|
|0926|[`mars/boost/mpl/aux_/preprocessed/bcc/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|0927|[`mars/boost/mpl/aux_/preprocessed/bcc/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/or.hpp)|模板头：or_impl|—|—|
|0928|[`mars/boost/mpl/aux_/preprocessed/bcc/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/placeholders.hpp)|模板头：placeholders|—|—|
|0929|[`mars/boost/mpl/aux_/preprocessed/bcc/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/plus.hpp)|模板头：plus_impl|—|—|
|0930|[`mars/boost/mpl/aux_/preprocessed/bcc/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/quote.hpp)|模板头：quote_impl|—|—|
|0931|[`mars/boost/mpl/aux_/preprocessed/bcc/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/reverse_fold_impl.hpp)|模板头：reverse_fold_chunk<0>|—|—|
|0932|[`mars/boost/mpl/aux_/preprocessed/bcc/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_chunk<0>|—|—|
|0933|[`mars/boost/mpl/aux_/preprocessed/bcc/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0934|[`mars/boost/mpl/aux_/preprocessed/bcc/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|0935|[`mars/boost/mpl/aux_/preprocessed/bcc/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/shift_left.hpp)|模板头：shift_left_impl|—|—|
|0936|[`mars/boost/mpl/aux_/preprocessed/bcc/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/shift_right.hpp)|模板头：shift_right_impl|—|—|
|0937|[`mars/boost/mpl/aux_/preprocessed/bcc/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/template_arity.hpp)|模板头：template_arity_impl|—|—|
|0938|[`mars/boost/mpl/aux_/preprocessed/bcc/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/times.hpp)|模板头：times_impl|—|—|
|0939|[`mars/boost/mpl/aux_/preprocessed/bcc/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|0940|[`mars/boost/mpl/aux_/preprocessed/bcc/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0941|[`mars/boost/mpl/aux_/preprocessed/bcc/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessed/bcc551 · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / bcc551

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0942|[`mars/boost/mpl/aux_/preprocessed/bcc551/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|0943|[`mars/boost/mpl/aux_/preprocessed/bcc551/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|0944|[`mars/boost/mpl/aux_/preprocessed/bcc551/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/and.hpp)|模板头：and_impl|—|—|
|0945|[`mars/boost/mpl/aux_/preprocessed/bcc551/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/apply.hpp)|模板头：apply< F,na,na,na,na,na >|—|—|
|0946|[`mars/boost/mpl/aux_/preprocessed/bcc551/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|0947|[`mars/boost/mpl/aux_/preprocessed/bcc551/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/apply_wrap.hpp)|模板头：apply_wrap_impl0< 0 , F >|—|—|
|0948|[`mars/boost/mpl/aux_/preprocessed/bcc551/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/arg.hpp)|模板头：apply|—|—|
|0949|[`mars/boost/mpl/aux_/preprocessed/bcc551/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|0950|[`mars/boost/mpl/aux_/preprocessed/bcc551/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/bind.hpp)|模板头：resolve_bind_arg|—|—|
|0951|[`mars/boost/mpl/aux_/preprocessed/bcc551/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|0952|[`mars/boost/mpl/aux_/preprocessed/bcc551/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/bitand.hpp)|模板头：bitand_impl|—|—|
|0953|[`mars/boost/mpl/aux_/preprocessed/bcc551/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/bitor.hpp)|模板头：bitor_impl|—|—|
|0954|[`mars/boost/mpl/aux_/preprocessed/bcc551/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/bitxor.hpp)|模板头：bitxor_impl|—|—|
|0955|[`mars/boost/mpl/aux_/preprocessed/bcc551/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0956|[`mars/boost/mpl/aux_/preprocessed/bcc551/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/divides.hpp)|模板头：divides_impl|—|—|
|0957|[`mars/boost/mpl/aux_/preprocessed/bcc551/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/equal_to.hpp)|模板头：equal_to_impl|—|—|
|0958|[`mars/boost/mpl/aux_/preprocessed/bcc551/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|0959|[`mars/boost/mpl/aux_/preprocessed/bcc551/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/full_lambda.hpp)|模板头：lambda_or|—|—|
|0960|[`mars/boost/mpl/aux_/preprocessed/bcc551/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/greater.hpp)|模板头：greater_impl|—|—|
|0961|[`mars/boost/mpl/aux_/preprocessed/bcc551/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|0962|[`mars/boost/mpl/aux_/preprocessed/bcc551/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/inherit.hpp)|模板头：inherit5|—|—|
|0963|[`mars/boost/mpl/aux_/preprocessed/bcc551/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|0964|[`mars/boost/mpl/aux_/preprocessed/bcc551/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|0965|[`mars/boost/mpl/aux_/preprocessed/bcc551/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|0966|[`mars/boost/mpl/aux_/preprocessed/bcc551/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/less.hpp)|模板头：less_impl|—|—|
|0967|[`mars/boost/mpl/aux_/preprocessed/bcc551/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/less_equal.hpp)|模板头：less_equal_impl|—|—|
|0968|[`mars/boost/mpl/aux_/preprocessed/bcc551/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0969|[`mars/boost/mpl/aux_/preprocessed/bcc551/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|0970|[`mars/boost/mpl/aux_/preprocessed/bcc551/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0971|[`mars/boost/mpl/aux_/preprocessed/bcc551/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/minus.hpp)|模板头：minus_impl|—|—|
|0972|[`mars/boost/mpl/aux_/preprocessed/bcc551/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/modulus.hpp)|模板头：modulus_impl|—|—|
|0973|[`mars/boost/mpl/aux_/preprocessed/bcc551/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|0974|[`mars/boost/mpl/aux_/preprocessed/bcc551/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/or.hpp)|模板头：or_impl|—|—|
|0975|[`mars/boost/mpl/aux_/preprocessed/bcc551/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/placeholders.hpp)|模板头：placeholders|—|—|
|0976|[`mars/boost/mpl/aux_/preprocessed/bcc551/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/plus.hpp)|模板头：plus_impl|—|—|
|0977|[`mars/boost/mpl/aux_/preprocessed/bcc551/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/quote.hpp)|模板头：quote|—|—|
|0978|[`mars/boost/mpl/aux_/preprocessed/bcc551/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/reverse_fold_impl.hpp)|模板头：reverse_fold_chunk<0>|—|—|
|0979|[`mars/boost/mpl/aux_/preprocessed/bcc551/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_chunk<0>|—|—|
|0980|[`mars/boost/mpl/aux_/preprocessed/bcc551/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0981|[`mars/boost/mpl/aux_/preprocessed/bcc551/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|0982|[`mars/boost/mpl/aux_/preprocessed/bcc551/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/shift_left.hpp)|模板头：shift_left_impl|—|—|
|0983|[`mars/boost/mpl/aux_/preprocessed/bcc551/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/shift_right.hpp)|模板头：shift_right_impl|—|—|
|0984|[`mars/boost/mpl/aux_/preprocessed/bcc551/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/template_arity.hpp)|模板头：template_arity_impl|—|—|
|0985|[`mars/boost/mpl/aux_/preprocessed/bcc551/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/times.hpp)|模板头：times_impl|—|—|
|0986|[`mars/boost/mpl/aux_/preprocessed/bcc551/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|0987|[`mars/boost/mpl/aux_/preprocessed/bcc551/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|0988|[`mars/boost/mpl/aux_/preprocessed/bcc551/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc551/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessed/bcc_pre590 · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / bcc_pre590

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0989|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|0990|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|0991|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/and.hpp)|模板头：and_impl|—|—|
|0992|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/apply.hpp)|模板头：apply< F,na,na,na,na,na >|—|—|
|0993|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|0994|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/apply_wrap.hpp)|模板头：apply_wrap_impl0< 0 , F >|—|—|
|0995|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/arg.hpp)|模板头：apply|—|—|
|0996|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|0997|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/bind.hpp)|模板头：resolve_bind_arg|—|—|
|0998|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|0999|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/bitand.hpp)|模板头：bitand_impl|—|—|
|1000|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/bitor.hpp)|模板头：bitor_impl|—|—|
|1001|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/bitxor.hpp)|模板头：bitxor_impl|—|—|
|1002|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1003|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/divides.hpp)|模板头：divides_impl|—|—|
|1004|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/equal_to.hpp)|模板头：equal_to_impl|—|—|
|1005|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1006|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/full_lambda.hpp)|模板头：lambda_or|—|—|
|1007|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/greater.hpp)|模板头：greater_impl|—|—|
|1008|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|1009|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/inherit.hpp)|模板头：inherit5|—|—|
|1010|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1011|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1012|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1013|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/less.hpp)|模板头：less_impl|—|—|
|1014|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/less_equal.hpp)|模板头：less_equal_impl|—|—|
|1015|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1016|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|1017|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1018|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/minus.hpp)|模板头：minus_impl|—|—|
|1019|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/modulus.hpp)|模板头：modulus_impl|—|—|
|1020|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|1021|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/or.hpp)|模板头：or_impl|—|—|
|1022|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/placeholders.hpp)|模板头：placeholders|—|—|
|1023|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/plus.hpp)|模板头：plus_impl|—|—|
|1024|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/quote.hpp)|模板头：quote|—|—|
|1025|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/reverse_fold_impl.hpp)|模板头：reverse_fold_chunk<0>|—|—|
|1026|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_chunk<0>|—|—|
|1027|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1028|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|1029|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/shift_left.hpp)|模板头：shift_left_impl|—|—|
|1030|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/shift_right.hpp)|模板头：shift_right_impl|—|—|
|1031|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/template_arity.hpp)|模板头：template_arity_impl|—|—|
|1032|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/times.hpp)|模板头：times_impl|—|—|
|1033|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|1034|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1035|[`mars/boost/mpl/aux_/preprocessed/bcc_pre590/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/bcc_pre590/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessed/dmc · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / dmc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1036|[`mars/boost/mpl/aux_/preprocessed/dmc/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1037|[`mars/boost/mpl/aux_/preprocessed/dmc/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1038|[`mars/boost/mpl/aux_/preprocessed/dmc/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/and.hpp)|模板头：and_impl|—|—|
|1039|[`mars/boost/mpl/aux_/preprocessed/dmc/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/apply.hpp)|模板头：apply< F,na,na,na,na,na >|—|—|
|1040|[`mars/boost/mpl/aux_/preprocessed/dmc/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1041|[`mars/boost/mpl/aux_/preprocessed/dmc/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/apply_wrap.hpp)|模板头：apply_wrap0|—|—|
|1042|[`mars/boost/mpl/aux_/preprocessed/dmc/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/arg.hpp)|模板头：apply|—|—|
|1043|[`mars/boost/mpl/aux_/preprocessed/dmc/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|1044|[`mars/boost/mpl/aux_/preprocessed/dmc/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/bind.hpp)|模板头：resolve_bind_arg|—|—|
|1045|[`mars/boost/mpl/aux_/preprocessed/dmc/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1046|[`mars/boost/mpl/aux_/preprocessed/dmc/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/bitand.hpp)|模板头：bitand_impl|—|—|
|1047|[`mars/boost/mpl/aux_/preprocessed/dmc/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/bitor.hpp)|模板头：bitor_impl|—|—|
|1048|[`mars/boost/mpl/aux_/preprocessed/dmc/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/bitxor.hpp)|模板头：bitxor_impl|—|—|
|1049|[`mars/boost/mpl/aux_/preprocessed/dmc/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1050|[`mars/boost/mpl/aux_/preprocessed/dmc/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/divides.hpp)|模板头：divides_impl|—|—|
|1051|[`mars/boost/mpl/aux_/preprocessed/dmc/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/equal_to.hpp)|模板头：equal_to_impl|—|—|
|1052|[`mars/boost/mpl/aux_/preprocessed/dmc/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1053|[`mars/boost/mpl/aux_/preprocessed/dmc/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/full_lambda.hpp)|模板头：lambda_or|—|—|
|1054|[`mars/boost/mpl/aux_/preprocessed/dmc/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/greater.hpp)|模板头：greater_impl|—|—|
|1055|[`mars/boost/mpl/aux_/preprocessed/dmc/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|1056|[`mars/boost/mpl/aux_/preprocessed/dmc/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/inherit.hpp)|模板头：inherit5|—|—|
|1057|[`mars/boost/mpl/aux_/preprocessed/dmc/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1058|[`mars/boost/mpl/aux_/preprocessed/dmc/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1059|[`mars/boost/mpl/aux_/preprocessed/dmc/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1060|[`mars/boost/mpl/aux_/preprocessed/dmc/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/less.hpp)|模板头：less_impl|—|—|
|1061|[`mars/boost/mpl/aux_/preprocessed/dmc/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/less_equal.hpp)|模板头：less_equal_impl|—|—|
|1062|[`mars/boost/mpl/aux_/preprocessed/dmc/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1063|[`mars/boost/mpl/aux_/preprocessed/dmc/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|1064|[`mars/boost/mpl/aux_/preprocessed/dmc/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1065|[`mars/boost/mpl/aux_/preprocessed/dmc/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/minus.hpp)|模板头：minus_impl|—|—|
|1066|[`mars/boost/mpl/aux_/preprocessed/dmc/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/modulus.hpp)|模板头：modulus_impl|—|—|
|1067|[`mars/boost/mpl/aux_/preprocessed/dmc/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|1068|[`mars/boost/mpl/aux_/preprocessed/dmc/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/or.hpp)|模板头：or_impl|—|—|
|1069|[`mars/boost/mpl/aux_/preprocessed/dmc/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/placeholders.hpp)|模板头：placeholders|—|—|
|1070|[`mars/boost/mpl/aux_/preprocessed/dmc/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/plus.hpp)|模板头：plus_impl|—|—|
|1071|[`mars/boost/mpl/aux_/preprocessed/dmc/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/quote.hpp)|模板头：quote_impl|—|—|
|1072|[`mars/boost/mpl/aux_/preprocessed/dmc/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/reverse_fold_impl.hpp)|模板头：reverse_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1073|[`mars/boost/mpl/aux_/preprocessed/dmc/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1074|[`mars/boost/mpl/aux_/preprocessed/dmc/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1075|[`mars/boost/mpl/aux_/preprocessed/dmc/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|1076|[`mars/boost/mpl/aux_/preprocessed/dmc/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/shift_left.hpp)|模板头：shift_left_impl|—|—|
|1077|[`mars/boost/mpl/aux_/preprocessed/dmc/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/shift_right.hpp)|模板头：shift_right_impl|—|—|
|1078|[`mars/boost/mpl/aux_/preprocessed/dmc/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/template_arity.hpp)|模板头：template_arity|—|—|
|1079|[`mars/boost/mpl/aux_/preprocessed/dmc/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/times.hpp)|模板头：times_impl|—|—|
|1080|[`mars/boost/mpl/aux_/preprocessed/dmc/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|1081|[`mars/boost/mpl/aux_/preprocessed/dmc/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1082|[`mars/boost/mpl/aux_/preprocessed/dmc/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/dmc/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessed/gcc · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / gcc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1083|[`mars/boost/mpl/aux_/preprocessed/gcc/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1084|[`mars/boost/mpl/aux_/preprocessed/gcc/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1085|[`mars/boost/mpl/aux_/preprocessed/gcc/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/and.hpp)|模板头：and_impl|—|—|
|1086|[`mars/boost/mpl/aux_/preprocessed/gcc/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/apply.hpp)|模板头：apply< F,na,na,na,na,na >|—|—|
|1087|[`mars/boost/mpl/aux_/preprocessed/gcc/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1088|[`mars/boost/mpl/aux_/preprocessed/gcc/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/apply_wrap.hpp)|模板头：apply_wrap0|—|—|
|1089|[`mars/boost/mpl/aux_/preprocessed/gcc/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/arg.hpp)|模板头：apply|—|—|
|1090|[`mars/boost/mpl/aux_/preprocessed/gcc/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|1091|[`mars/boost/mpl/aux_/preprocessed/gcc/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/bind.hpp)|模板头：resolve_bind_arg|—|—|
|1092|[`mars/boost/mpl/aux_/preprocessed/gcc/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1093|[`mars/boost/mpl/aux_/preprocessed/gcc/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/bitand.hpp)|模板头：bitand_impl|—|—|
|1094|[`mars/boost/mpl/aux_/preprocessed/gcc/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/bitor.hpp)|模板头：bitor_impl|—|—|
|1095|[`mars/boost/mpl/aux_/preprocessed/gcc/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/bitxor.hpp)|模板头：bitxor_impl|—|—|
|1096|[`mars/boost/mpl/aux_/preprocessed/gcc/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1097|[`mars/boost/mpl/aux_/preprocessed/gcc/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/divides.hpp)|模板头：divides_impl|—|—|
|1098|[`mars/boost/mpl/aux_/preprocessed/gcc/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/equal_to.hpp)|模板头：equal_to_impl|—|—|
|1099|[`mars/boost/mpl/aux_/preprocessed/gcc/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1100|[`mars/boost/mpl/aux_/preprocessed/gcc/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/full_lambda.hpp)|模板头：lambda_or|—|—|
|1101|[`mars/boost/mpl/aux_/preprocessed/gcc/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/greater.hpp)|模板头：greater_impl|—|—|
|1102|[`mars/boost/mpl/aux_/preprocessed/gcc/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|1103|[`mars/boost/mpl/aux_/preprocessed/gcc/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/inherit.hpp)|模板头：inherit5|—|—|
|1104|[`mars/boost/mpl/aux_/preprocessed/gcc/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1105|[`mars/boost/mpl/aux_/preprocessed/gcc/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1106|[`mars/boost/mpl/aux_/preprocessed/gcc/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1107|[`mars/boost/mpl/aux_/preprocessed/gcc/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/less.hpp)|模板头：less_impl|—|—|
|1108|[`mars/boost/mpl/aux_/preprocessed/gcc/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/less_equal.hpp)|模板头：less_equal_impl|—|—|
|1109|[`mars/boost/mpl/aux_/preprocessed/gcc/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1110|[`mars/boost/mpl/aux_/preprocessed/gcc/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|1111|[`mars/boost/mpl/aux_/preprocessed/gcc/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1112|[`mars/boost/mpl/aux_/preprocessed/gcc/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/minus.hpp)|模板头：minus_impl|—|—|
|1113|[`mars/boost/mpl/aux_/preprocessed/gcc/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/modulus.hpp)|模板头：modulus_impl|—|—|
|1114|[`mars/boost/mpl/aux_/preprocessed/gcc/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|1115|[`mars/boost/mpl/aux_/preprocessed/gcc/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/or.hpp)|模板头：or_impl|—|—|
|1116|[`mars/boost/mpl/aux_/preprocessed/gcc/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/placeholders.hpp)|模板头：placeholders|—|—|
|1117|[`mars/boost/mpl/aux_/preprocessed/gcc/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/plus.hpp)|模板头：plus_impl|—|—|
|1118|[`mars/boost/mpl/aux_/preprocessed/gcc/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/quote.hpp)|模板头：quote_impl|—|—|
|1119|[`mars/boost/mpl/aux_/preprocessed/gcc/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/reverse_fold_impl.hpp)|模板头：reverse_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1120|[`mars/boost/mpl/aux_/preprocessed/gcc/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1121|[`mars/boost/mpl/aux_/preprocessed/gcc/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1122|[`mars/boost/mpl/aux_/preprocessed/gcc/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|1123|[`mars/boost/mpl/aux_/preprocessed/gcc/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/shift_left.hpp)|模板头：shift_left_impl|—|—|
|1124|[`mars/boost/mpl/aux_/preprocessed/gcc/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/shift_right.hpp)|模板头：shift_right_impl|—|—|
|1125|[`mars/boost/mpl/aux_/preprocessed/gcc/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/template_arity.hpp)|模板头：arity_tag|—|—|
|1126|[`mars/boost/mpl/aux_/preprocessed/gcc/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/times.hpp)|模板头：times_impl|—|—|
|1127|[`mars/boost/mpl/aux_/preprocessed/gcc/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|1128|[`mars/boost/mpl/aux_/preprocessed/gcc/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1129|[`mars/boost/mpl/aux_/preprocessed/gcc/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/gcc/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessed/msvc60 · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / msvc60

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1130|[`mars/boost/mpl/aux_/preprocessed/msvc60/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1131|[`mars/boost/mpl/aux_/preprocessed/msvc60/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1132|[`mars/boost/mpl/aux_/preprocessed/msvc60/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/and.hpp)|模板头：and_impl|—|—|
|1133|[`mars/boost/mpl/aux_/preprocessed/msvc60/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/apply.hpp)|模板头：apply0<int>|—|—|
|1134|[`mars/boost/mpl/aux_/preprocessed/msvc60/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1135|[`mars/boost/mpl/aux_/preprocessed/msvc60/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/apply_wrap.hpp)|模板头：msvc_apply0|—|—|
|1136|[`mars/boost/mpl/aux_/preprocessed/msvc60/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/arg.hpp)|模板头：apply|—|—|
|1137|[`mars/boost/mpl/aux_/preprocessed/msvc60/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/basic_bind.hpp)|模板头：resolve_arg_impl|—|—|
|1138|[`mars/boost/mpl/aux_/preprocessed/msvc60/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/bind.hpp)|模板头：resolve_arg_impl|—|—|
|1139|[`mars/boost/mpl/aux_/preprocessed/msvc60/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1140|[`mars/boost/mpl/aux_/preprocessed/msvc60/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/bitand.hpp)|模板头：bitand_impl< na,na >|—|—|
|1141|[`mars/boost/mpl/aux_/preprocessed/msvc60/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/bitor.hpp)|模板头：bitor_impl< na,na >|—|—|
|1142|[`mars/boost/mpl/aux_/preprocessed/msvc60/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/bitxor.hpp)|模板头：bitxor_impl< na,na >|—|—|
|1143|[`mars/boost/mpl/aux_/preprocessed/msvc60/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/deque.hpp)|模板头：deque_chooser<0>|—|—|
|1144|[`mars/boost/mpl/aux_/preprocessed/msvc60/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/divides.hpp)|模板头：divides_impl< na,na >|—|—|
|1145|[`mars/boost/mpl/aux_/preprocessed/msvc60/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/equal_to.hpp)|模板头：equal_to_impl< na,na >|—|—|
|1146|[`mars/boost/mpl/aux_/preprocessed/msvc60/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/fold_impl.hpp)|模板头：fold_chunk<0>|—|—|
|1147|[`mars/boost/mpl/aux_/preprocessed/msvc60/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/full_lambda.hpp)|模板头：lambda_or|—|—|
|1148|[`mars/boost/mpl/aux_/preprocessed/msvc60/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/greater.hpp)|模板头：greater_impl< na,na >|—|—|
|1149|[`mars/boost/mpl/aux_/preprocessed/msvc60/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/greater_equal.hpp)|模板头：greater_equal_impl< na,na >|—|—|
|1150|[`mars/boost/mpl/aux_/preprocessed/msvc60/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/inherit.hpp)|模板头：inherit2_impl|—|—|
|1151|[`mars/boost/mpl/aux_/preprocessed/msvc60/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1152|[`mars/boost/mpl/aux_/preprocessed/msvc60/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/iter_fold_impl.hpp)|模板头：iter_fold_chunk<0>|—|—|
|1153|[`mars/boost/mpl/aux_/preprocessed/msvc60/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1154|[`mars/boost/mpl/aux_/preprocessed/msvc60/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/less.hpp)|模板头：less_impl< na,na >|—|—|
|1155|[`mars/boost/mpl/aux_/preprocessed/msvc60/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/less_equal.hpp)|模板头：less_equal_impl< na,na >|—|—|
|1156|[`mars/boost/mpl/aux_/preprocessed/msvc60/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/list.hpp)|模板头：list_chooser<0>|—|—|
|1157|[`mars/boost/mpl/aux_/preprocessed/msvc60/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/list_c.hpp)|模板头：list_c_chooser<0>|—|—|
|1158|[`mars/boost/mpl/aux_/preprocessed/msvc60/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/map.hpp)|模板头：map_chooser<0>|—|—|
|1159|[`mars/boost/mpl/aux_/preprocessed/msvc60/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/minus.hpp)|模板头：minus_impl< na,na >|—|—|
|1160|[`mars/boost/mpl/aux_/preprocessed/msvc60/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/modulus.hpp)|模板头：modulus_impl< na,na >|—|—|
|1161|[`mars/boost/mpl/aux_/preprocessed/msvc60/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/not_equal_to.hpp)|模板头：not_equal_to_impl< na,na >|—|—|
|1162|[`mars/boost/mpl/aux_/preprocessed/msvc60/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/or.hpp)|模板头：or_impl|—|—|
|1163|[`mars/boost/mpl/aux_/preprocessed/msvc60/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/placeholders.hpp)|模板头：placeholders|—|—|
|1164|[`mars/boost/mpl/aux_/preprocessed/msvc60/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/plus.hpp)|模板头：plus_impl< na,na >|—|—|
|1165|[`mars/boost/mpl/aux_/preprocessed/msvc60/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/quote.hpp)|模板头：quote|—|—|
|1166|[`mars/boost/mpl/aux_/preprocessed/msvc60/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/reverse_fold_impl.hpp)|模板头：reverse_fold_chunk<0>|—|—|
|1167|[`mars/boost/mpl/aux_/preprocessed/msvc60/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_chunk<0>|—|—|
|1168|[`mars/boost/mpl/aux_/preprocessed/msvc60/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/set.hpp)|模板头：set_chooser<0>|—|—|
|1169|[`mars/boost/mpl/aux_/preprocessed/msvc60/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/set_c.hpp)|模板头：set_c_chooser<0>|—|—|
|1170|[`mars/boost/mpl/aux_/preprocessed/msvc60/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/shift_left.hpp)|模板头：shift_left_impl< na,na >|—|—|
|1171|[`mars/boost/mpl/aux_/preprocessed/msvc60/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/shift_right.hpp)|模板头：shift_right_impl< na,na >|—|—|
|1172|[`mars/boost/mpl/aux_/preprocessed/msvc60/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/template_arity.hpp)|模板头：template_arity_impl|—|—|
|1173|[`mars/boost/mpl/aux_/preprocessed/msvc60/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/times.hpp)|模板头：times_impl< na,na >|—|—|
|1174|[`mars/boost/mpl/aux_/preprocessed/msvc60/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/unpack_args.hpp)|模板头：unpack_args_impl|—|—|
|1175|[`mars/boost/mpl/aux_/preprocessed/msvc60/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/vector.hpp)|模板头：vector_chooser<0>|—|—|
|1176|[`mars/boost/mpl/aux_/preprocessed/msvc60/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc60/vector_c.hpp)|模板头：vector_c_chooser<0>|—|—|

## mars/boost/mpl/aux_/preprocessed/msvc70 · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / msvc70

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1177|[`mars/boost/mpl/aux_/preprocessed/msvc70/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1178|[`mars/boost/mpl/aux_/preprocessed/msvc70/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1179|[`mars/boost/mpl/aux_/preprocessed/msvc70/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/and.hpp)|模板头：and_impl|—|—|
|1180|[`mars/boost/mpl/aux_/preprocessed/msvc70/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/apply.hpp)|模板头：apply0<int>|—|—|
|1181|[`mars/boost/mpl/aux_/preprocessed/msvc70/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1182|[`mars/boost/mpl/aux_/preprocessed/msvc70/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/apply_wrap.hpp)|模板头：apply_wrap0|—|—|
|1183|[`mars/boost/mpl/aux_/preprocessed/msvc70/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/arg.hpp)|模板头：apply|—|—|
|1184|[`mars/boost/mpl/aux_/preprocessed/msvc70/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/basic_bind.hpp)|模板头：resolve_arg_impl|—|—|
|1185|[`mars/boost/mpl/aux_/preprocessed/msvc70/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/bind.hpp)|模板头：resolve_arg_impl|—|—|
|1186|[`mars/boost/mpl/aux_/preprocessed/msvc70/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1187|[`mars/boost/mpl/aux_/preprocessed/msvc70/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/bitand.hpp)|模板头：bitand_impl< na,na >|—|—|
|1188|[`mars/boost/mpl/aux_/preprocessed/msvc70/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/bitor.hpp)|模板头：bitor_impl< na,na >|—|—|
|1189|[`mars/boost/mpl/aux_/preprocessed/msvc70/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/bitxor.hpp)|模板头：bitxor_impl< na,na >|—|—|
|1190|[`mars/boost/mpl/aux_/preprocessed/msvc70/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/deque.hpp)|模板头：deque_chooser<0>|—|—|
|1191|[`mars/boost/mpl/aux_/preprocessed/msvc70/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/divides.hpp)|模板头：divides_impl< na,na >|—|—|
|1192|[`mars/boost/mpl/aux_/preprocessed/msvc70/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/equal_to.hpp)|模板头：equal_to_impl< na,na >|—|—|
|1193|[`mars/boost/mpl/aux_/preprocessed/msvc70/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/fold_impl.hpp)|模板头：fold_chunk<0>|—|—|
|1194|[`mars/boost/mpl/aux_/preprocessed/msvc70/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/full_lambda.hpp)|模板头：lambda_or|—|—|
|1195|[`mars/boost/mpl/aux_/preprocessed/msvc70/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/greater.hpp)|模板头：greater_impl< na,na >|—|—|
|1196|[`mars/boost/mpl/aux_/preprocessed/msvc70/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/greater_equal.hpp)|模板头：greater_equal_impl< na,na >|—|—|
|1197|[`mars/boost/mpl/aux_/preprocessed/msvc70/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/inherit.hpp)|模板头：inherit2_impl|—|—|
|1198|[`mars/boost/mpl/aux_/preprocessed/msvc70/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1199|[`mars/boost/mpl/aux_/preprocessed/msvc70/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/iter_fold_impl.hpp)|模板头：iter_fold_chunk<0>|—|—|
|1200|[`mars/boost/mpl/aux_/preprocessed/msvc70/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1201|[`mars/boost/mpl/aux_/preprocessed/msvc70/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/less.hpp)|模板头：less_impl< na,na >|—|—|
|1202|[`mars/boost/mpl/aux_/preprocessed/msvc70/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/less_equal.hpp)|模板头：less_equal_impl< na,na >|—|—|
|1203|[`mars/boost/mpl/aux_/preprocessed/msvc70/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/list.hpp)|模板头：list_chooser<0>|—|—|
|1204|[`mars/boost/mpl/aux_/preprocessed/msvc70/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/list_c.hpp)|模板头：list_c_chooser<0>|—|—|
|1205|[`mars/boost/mpl/aux_/preprocessed/msvc70/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/map.hpp)|模板头：map_chooser<0>|—|—|
|1206|[`mars/boost/mpl/aux_/preprocessed/msvc70/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/minus.hpp)|模板头：minus_impl< na,na >|—|—|
|1207|[`mars/boost/mpl/aux_/preprocessed/msvc70/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/modulus.hpp)|模板头：modulus_impl< na,na >|—|—|
|1208|[`mars/boost/mpl/aux_/preprocessed/msvc70/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/not_equal_to.hpp)|模板头：not_equal_to_impl< na,na >|—|—|
|1209|[`mars/boost/mpl/aux_/preprocessed/msvc70/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/or.hpp)|模板头：or_impl|—|—|
|1210|[`mars/boost/mpl/aux_/preprocessed/msvc70/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/placeholders.hpp)|模板头：placeholders|—|—|
|1211|[`mars/boost/mpl/aux_/preprocessed/msvc70/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/plus.hpp)|模板头：plus_impl< na,na >|—|—|
|1212|[`mars/boost/mpl/aux_/preprocessed/msvc70/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/quote.hpp)|模板头：quote_impl|—|—|
|1213|[`mars/boost/mpl/aux_/preprocessed/msvc70/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/reverse_fold_impl.hpp)|模板头：reverse_fold_chunk<0>|—|—|
|1214|[`mars/boost/mpl/aux_/preprocessed/msvc70/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_chunk<0>|—|—|
|1215|[`mars/boost/mpl/aux_/preprocessed/msvc70/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/set.hpp)|模板头：set_chooser<0>|—|—|
|1216|[`mars/boost/mpl/aux_/preprocessed/msvc70/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/set_c.hpp)|模板头：set_c_chooser<0>|—|—|
|1217|[`mars/boost/mpl/aux_/preprocessed/msvc70/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/shift_left.hpp)|模板头：shift_left_impl< na,na >|—|—|
|1218|[`mars/boost/mpl/aux_/preprocessed/msvc70/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/shift_right.hpp)|模板头：shift_right_impl< na,na >|—|—|
|1219|[`mars/boost/mpl/aux_/preprocessed/msvc70/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/template_arity.hpp)|模板头：template_arity_impl|—|—|
|1220|[`mars/boost/mpl/aux_/preprocessed/msvc70/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/times.hpp)|模板头：times_impl< na,na >|—|—|
|1221|[`mars/boost/mpl/aux_/preprocessed/msvc70/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/unpack_args.hpp)|模板头：unpack_args_impl|—|—|
|1222|[`mars/boost/mpl/aux_/preprocessed/msvc70/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/vector.hpp)|模板头：vector_chooser<0>|—|—|
|1223|[`mars/boost/mpl/aux_/preprocessed/msvc70/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/msvc70/vector_c.hpp)|模板头：vector_c_chooser<0>|—|—|

## mars/boost/mpl/aux_/preprocessed/mwcw · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / mwcw

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1224|[`mars/boost/mpl/aux_/preprocessed/mwcw/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1225|[`mars/boost/mpl/aux_/preprocessed/mwcw/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1226|[`mars/boost/mpl/aux_/preprocessed/mwcw/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/and.hpp)|模板头：and_impl|—|—|
|1227|[`mars/boost/mpl/aux_/preprocessed/mwcw/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/apply.hpp)|模板头：apply< F,na,na,na,na,na >|—|—|
|1228|[`mars/boost/mpl/aux_/preprocessed/mwcw/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1229|[`mars/boost/mpl/aux_/preprocessed/mwcw/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/apply_wrap.hpp)|模板头：apply_wrap_impl0< 0 , F >|—|—|
|1230|[`mars/boost/mpl/aux_/preprocessed/mwcw/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/arg.hpp)|模板头：apply|—|—|
|1231|[`mars/boost/mpl/aux_/preprocessed/mwcw/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|1232|[`mars/boost/mpl/aux_/preprocessed/mwcw/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/bind.hpp)|模板头：resolve_bind_arg|—|—|
|1233|[`mars/boost/mpl/aux_/preprocessed/mwcw/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1234|[`mars/boost/mpl/aux_/preprocessed/mwcw/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/bitand.hpp)|模板头：bitand_impl|—|—|
|1235|[`mars/boost/mpl/aux_/preprocessed/mwcw/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/bitor.hpp)|模板头：bitor_impl|—|—|
|1236|[`mars/boost/mpl/aux_/preprocessed/mwcw/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/bitxor.hpp)|模板头：bitxor_impl|—|—|
|1237|[`mars/boost/mpl/aux_/preprocessed/mwcw/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1238|[`mars/boost/mpl/aux_/preprocessed/mwcw/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/divides.hpp)|模板头：divides_impl|—|—|
|1239|[`mars/boost/mpl/aux_/preprocessed/mwcw/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/equal_to.hpp)|模板头：equal_to_impl|—|—|
|1240|[`mars/boost/mpl/aux_/preprocessed/mwcw/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1241|[`mars/boost/mpl/aux_/preprocessed/mwcw/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/full_lambda.hpp)|模板头：lambda_or|—|—|
|1242|[`mars/boost/mpl/aux_/preprocessed/mwcw/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/greater.hpp)|模板头：greater_impl|—|—|
|1243|[`mars/boost/mpl/aux_/preprocessed/mwcw/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|1244|[`mars/boost/mpl/aux_/preprocessed/mwcw/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/inherit.hpp)|模板头：inherit5|—|—|
|1245|[`mars/boost/mpl/aux_/preprocessed/mwcw/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1246|[`mars/boost/mpl/aux_/preprocessed/mwcw/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1247|[`mars/boost/mpl/aux_/preprocessed/mwcw/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1248|[`mars/boost/mpl/aux_/preprocessed/mwcw/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/less.hpp)|模板头：less_impl|—|—|
|1249|[`mars/boost/mpl/aux_/preprocessed/mwcw/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/less_equal.hpp)|模板头：less_equal_impl|—|—|
|1250|[`mars/boost/mpl/aux_/preprocessed/mwcw/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1251|[`mars/boost/mpl/aux_/preprocessed/mwcw/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|1252|[`mars/boost/mpl/aux_/preprocessed/mwcw/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1253|[`mars/boost/mpl/aux_/preprocessed/mwcw/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/minus.hpp)|模板头：minus_impl|—|—|
|1254|[`mars/boost/mpl/aux_/preprocessed/mwcw/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/modulus.hpp)|模板头：modulus_impl|—|—|
|1255|[`mars/boost/mpl/aux_/preprocessed/mwcw/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|1256|[`mars/boost/mpl/aux_/preprocessed/mwcw/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/or.hpp)|模板头：or_impl|—|—|
|1257|[`mars/boost/mpl/aux_/preprocessed/mwcw/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/placeholders.hpp)|模板头：placeholders|—|—|
|1258|[`mars/boost/mpl/aux_/preprocessed/mwcw/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/plus.hpp)|模板头：plus_impl|—|—|
|1259|[`mars/boost/mpl/aux_/preprocessed/mwcw/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/quote.hpp)|模板头：quote_impl|—|—|
|1260|[`mars/boost/mpl/aux_/preprocessed/mwcw/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/reverse_fold_impl.hpp)|模板头：reverse_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1261|[`mars/boost/mpl/aux_/preprocessed/mwcw/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1262|[`mars/boost/mpl/aux_/preprocessed/mwcw/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1263|[`mars/boost/mpl/aux_/preprocessed/mwcw/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|1264|[`mars/boost/mpl/aux_/preprocessed/mwcw/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/shift_left.hpp)|模板头：shift_left_impl|—|—|
|1265|[`mars/boost/mpl/aux_/preprocessed/mwcw/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/shift_right.hpp)|模板头：shift_right_impl|—|—|
|1266|[`mars/boost/mpl/aux_/preprocessed/mwcw/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/template_arity.hpp)|模板头：template_arity|—|—|
|1267|[`mars/boost/mpl/aux_/preprocessed/mwcw/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/times.hpp)|模板头：times_impl|—|—|
|1268|[`mars/boost/mpl/aux_/preprocessed/mwcw/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|1269|[`mars/boost/mpl/aux_/preprocessed/mwcw/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1270|[`mars/boost/mpl/aux_/preprocessed/mwcw/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/mwcw/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessed/no_ctps · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / no_ctps

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1271|[`mars/boost/mpl/aux_/preprocessed/no_ctps/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1272|[`mars/boost/mpl/aux_/preprocessed/no_ctps/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1273|[`mars/boost/mpl/aux_/preprocessed/no_ctps/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/and.hpp)|模板头：and_impl|—|—|
|1274|[`mars/boost/mpl/aux_/preprocessed/no_ctps/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/apply.hpp)|模板头：apply4|—|—|
|1275|[`mars/boost/mpl/aux_/preprocessed/no_ctps/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1276|[`mars/boost/mpl/aux_/preprocessed/no_ctps/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/apply_wrap.hpp)|模板头：apply_wrap0|—|—|
|1277|[`mars/boost/mpl/aux_/preprocessed/no_ctps/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/arg.hpp)|模板头：apply|—|—|
|1278|[`mars/boost/mpl/aux_/preprocessed/no_ctps/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/basic_bind.hpp)|模板头：resolve_arg_impl|—|—|
|1279|[`mars/boost/mpl/aux_/preprocessed/no_ctps/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/bind.hpp)|模板头：resolve_arg_impl|—|—|
|1280|[`mars/boost/mpl/aux_/preprocessed/no_ctps/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1281|[`mars/boost/mpl/aux_/preprocessed/no_ctps/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/bitand.hpp)|模板头：bitand_impl|—|—|
|1282|[`mars/boost/mpl/aux_/preprocessed/no_ctps/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/bitor.hpp)|模板头：bitor_impl|—|—|
|1283|[`mars/boost/mpl/aux_/preprocessed/no_ctps/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/bitxor.hpp)|模板头：bitxor_impl|—|—|
|1284|[`mars/boost/mpl/aux_/preprocessed/no_ctps/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/deque.hpp)|模板头：deque_chooser<0>|—|—|
|1285|[`mars/boost/mpl/aux_/preprocessed/no_ctps/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/divides.hpp)|模板头：divides_impl|—|—|
|1286|[`mars/boost/mpl/aux_/preprocessed/no_ctps/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/equal_to.hpp)|模板头：equal_to_impl|—|—|
|1287|[`mars/boost/mpl/aux_/preprocessed/no_ctps/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/fold_impl.hpp)|模板头：fold_chunk<0>|—|—|
|1288|[`mars/boost/mpl/aux_/preprocessed/no_ctps/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/full_lambda.hpp)|模板头：lambda_or|—|—|
|1289|[`mars/boost/mpl/aux_/preprocessed/no_ctps/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/greater.hpp)|模板头：greater_impl|—|—|
|1290|[`mars/boost/mpl/aux_/preprocessed/no_ctps/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|1291|[`mars/boost/mpl/aux_/preprocessed/no_ctps/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/inherit.hpp)|模板头：inherit2_impl|—|—|
|1292|[`mars/boost/mpl/aux_/preprocessed/no_ctps/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1293|[`mars/boost/mpl/aux_/preprocessed/no_ctps/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/iter_fold_impl.hpp)|模板头：iter_fold_chunk<0>|—|—|
|1294|[`mars/boost/mpl/aux_/preprocessed/no_ctps/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1295|[`mars/boost/mpl/aux_/preprocessed/no_ctps/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/less.hpp)|模板头：less_impl|—|—|
|1296|[`mars/boost/mpl/aux_/preprocessed/no_ctps/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/less_equal.hpp)|模板头：less_equal_impl|—|—|
|1297|[`mars/boost/mpl/aux_/preprocessed/no_ctps/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/list.hpp)|模板头：list_chooser<0>|—|—|
|1298|[`mars/boost/mpl/aux_/preprocessed/no_ctps/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/list_c.hpp)|模板头：list_c_chooser<0>|—|—|
|1299|[`mars/boost/mpl/aux_/preprocessed/no_ctps/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/map.hpp)|模板头：map_chooser<0>|—|—|
|1300|[`mars/boost/mpl/aux_/preprocessed/no_ctps/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/minus.hpp)|模板头：minus_impl|—|—|
|1301|[`mars/boost/mpl/aux_/preprocessed/no_ctps/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/modulus.hpp)|模板头：modulus_impl|—|—|
|1302|[`mars/boost/mpl/aux_/preprocessed/no_ctps/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|1303|[`mars/boost/mpl/aux_/preprocessed/no_ctps/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/or.hpp)|模板头：or_impl|—|—|
|1304|[`mars/boost/mpl/aux_/preprocessed/no_ctps/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/placeholders.hpp)|模板头：placeholders|—|—|
|1305|[`mars/boost/mpl/aux_/preprocessed/no_ctps/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/plus.hpp)|模板头：plus_impl|—|—|
|1306|[`mars/boost/mpl/aux_/preprocessed/no_ctps/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/quote.hpp)|模板头：quote_impl|—|—|
|1307|[`mars/boost/mpl/aux_/preprocessed/no_ctps/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/reverse_fold_impl.hpp)|模板头：reverse_fold_chunk<0>|—|—|
|1308|[`mars/boost/mpl/aux_/preprocessed/no_ctps/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_chunk<0>|—|—|
|1309|[`mars/boost/mpl/aux_/preprocessed/no_ctps/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/set.hpp)|模板头：set_chooser<0>|—|—|
|1310|[`mars/boost/mpl/aux_/preprocessed/no_ctps/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/set_c.hpp)|模板头：set_c_chooser<0>|—|—|
|1311|[`mars/boost/mpl/aux_/preprocessed/no_ctps/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/shift_left.hpp)|模板头：shift_left_impl|—|—|
|1312|[`mars/boost/mpl/aux_/preprocessed/no_ctps/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/shift_right.hpp)|模板头：shift_right_impl|—|—|
|1313|[`mars/boost/mpl/aux_/preprocessed/no_ctps/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/template_arity.hpp)|模板头：template_arity_impl|—|—|
|1314|[`mars/boost/mpl/aux_/preprocessed/no_ctps/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/times.hpp)|模板头：times_impl|—|—|
|1315|[`mars/boost/mpl/aux_/preprocessed/no_ctps/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/unpack_args.hpp)|模板头：unpack_args_impl|—|—|
|1316|[`mars/boost/mpl/aux_/preprocessed/no_ctps/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/vector.hpp)|模板头：vector_chooser<0>|—|—|
|1317|[`mars/boost/mpl/aux_/preprocessed/no_ctps/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ctps/vector_c.hpp)|模板头：vector_c_chooser<0>|—|—|

## mars/boost/mpl/aux_/preprocessed/no_ttp · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / no_ttp

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1318|[`mars/boost/mpl/aux_/preprocessed/no_ttp/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1319|[`mars/boost/mpl/aux_/preprocessed/no_ttp/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1320|[`mars/boost/mpl/aux_/preprocessed/no_ttp/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/and.hpp)|模板头：and_impl|—|—|
|1321|[`mars/boost/mpl/aux_/preprocessed/no_ttp/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/apply.hpp)|模板头：apply< F,na,na,na,na,na >|—|—|
|1322|[`mars/boost/mpl/aux_/preprocessed/no_ttp/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1323|[`mars/boost/mpl/aux_/preprocessed/no_ttp/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/apply_wrap.hpp)|模板头：apply_wrap0|—|—|
|1324|[`mars/boost/mpl/aux_/preprocessed/no_ttp/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/arg.hpp)|模板头：apply|—|—|
|1325|[`mars/boost/mpl/aux_/preprocessed/no_ttp/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|1326|[`mars/boost/mpl/aux_/preprocessed/no_ttp/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/bind.hpp)|模板头：resolve_bind_arg|—|—|
|1327|[`mars/boost/mpl/aux_/preprocessed/no_ttp/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1328|[`mars/boost/mpl/aux_/preprocessed/no_ttp/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/bitand.hpp)|模板头：bitand_impl|—|—|
|1329|[`mars/boost/mpl/aux_/preprocessed/no_ttp/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/bitor.hpp)|模板头：bitor_impl|—|—|
|1330|[`mars/boost/mpl/aux_/preprocessed/no_ttp/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/bitxor.hpp)|模板头：bitxor_impl|—|—|
|1331|[`mars/boost/mpl/aux_/preprocessed/no_ttp/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1332|[`mars/boost/mpl/aux_/preprocessed/no_ttp/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/divides.hpp)|模板头：divides_impl|—|—|
|1333|[`mars/boost/mpl/aux_/preprocessed/no_ttp/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/equal_to.hpp)|模板头：equal_to_impl|—|—|
|1334|[`mars/boost/mpl/aux_/preprocessed/no_ttp/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1335|[`mars/boost/mpl/aux_/preprocessed/no_ttp/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/full_lambda.hpp)|模板头：lambda_or|—|—|
|1336|[`mars/boost/mpl/aux_/preprocessed/no_ttp/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/greater.hpp)|模板头：greater_impl|—|—|
|1337|[`mars/boost/mpl/aux_/preprocessed/no_ttp/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|1338|[`mars/boost/mpl/aux_/preprocessed/no_ttp/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/inherit.hpp)|模板头：inherit5|—|—|
|1339|[`mars/boost/mpl/aux_/preprocessed/no_ttp/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1340|[`mars/boost/mpl/aux_/preprocessed/no_ttp/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1341|[`mars/boost/mpl/aux_/preprocessed/no_ttp/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1342|[`mars/boost/mpl/aux_/preprocessed/no_ttp/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/less.hpp)|模板头：less_impl|—|—|
|1343|[`mars/boost/mpl/aux_/preprocessed/no_ttp/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/less_equal.hpp)|模板头：less_equal_impl|—|—|
|1344|[`mars/boost/mpl/aux_/preprocessed/no_ttp/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1345|[`mars/boost/mpl/aux_/preprocessed/no_ttp/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|1346|[`mars/boost/mpl/aux_/preprocessed/no_ttp/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1347|[`mars/boost/mpl/aux_/preprocessed/no_ttp/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/minus.hpp)|模板头：minus_impl|—|—|
|1348|[`mars/boost/mpl/aux_/preprocessed/no_ttp/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/modulus.hpp)|模板头：modulus_impl|—|—|
|1349|[`mars/boost/mpl/aux_/preprocessed/no_ttp/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|1350|[`mars/boost/mpl/aux_/preprocessed/no_ttp/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/or.hpp)|模板头：or_impl|—|—|
|1351|[`mars/boost/mpl/aux_/preprocessed/no_ttp/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/placeholders.hpp)|模板头：placeholders|—|—|
|1352|[`mars/boost/mpl/aux_/preprocessed/no_ttp/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/plus.hpp)|模板头：plus_impl|—|—|
|1353|[`mars/boost/mpl/aux_/preprocessed/no_ttp/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/quote.hpp)|模板头：quote|—|—|
|1354|[`mars/boost/mpl/aux_/preprocessed/no_ttp/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/reverse_fold_impl.hpp)|模板头：reverse_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1355|[`mars/boost/mpl/aux_/preprocessed/no_ttp/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1356|[`mars/boost/mpl/aux_/preprocessed/no_ttp/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1357|[`mars/boost/mpl/aux_/preprocessed/no_ttp/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|1358|[`mars/boost/mpl/aux_/preprocessed/no_ttp/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/shift_left.hpp)|模板头：shift_left_impl|—|—|
|1359|[`mars/boost/mpl/aux_/preprocessed/no_ttp/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/shift_right.hpp)|模板头：shift_right_impl|—|—|
|1360|[`mars/boost/mpl/aux_/preprocessed/no_ttp/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/template_arity.hpp)|模板头：template_arity_impl|—|—|
|1361|[`mars/boost/mpl/aux_/preprocessed/no_ttp/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/times.hpp)|模板头：times_impl|—|—|
|1362|[`mars/boost/mpl/aux_/preprocessed/no_ttp/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|1363|[`mars/boost/mpl/aux_/preprocessed/no_ttp/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1364|[`mars/boost/mpl/aux_/preprocessed/no_ttp/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/no_ttp/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessed/plain · Boost 模板与平台实现 / 模板元编程 / aux_ / preprocessed / plain

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1365|[`mars/boost/mpl/aux_/preprocessed/plain/advance_backward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/advance_backward.hpp)|模板头：advance_backward<0>|—|—|
|1366|[`mars/boost/mpl/aux_/preprocessed/plain/advance_forward.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/advance_forward.hpp)|模板头：advance_forward<0>|—|—|
|1367|[`mars/boost/mpl/aux_/preprocessed/plain/and.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/and.hpp)|模板头：and_impl|—|—|
|1368|[`mars/boost/mpl/aux_/preprocessed/plain/apply.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/apply.hpp)|模板头：apply0|—|—|
|1369|[`mars/boost/mpl/aux_/preprocessed/plain/apply_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/apply_fwd.hpp)|模板头：apply_fwd|—|—|
|1370|[`mars/boost/mpl/aux_/preprocessed/plain/apply_wrap.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/apply_wrap.hpp)|模板头：apply_wrap0|—|—|
|1371|[`mars/boost/mpl/aux_/preprocessed/plain/arg.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/arg.hpp)|模板头：apply|—|—|
|1372|[`mars/boost/mpl/aux_/preprocessed/plain/basic_bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/basic_bind.hpp)|模板头：resolve_bind_arg|—|—|
|1373|[`mars/boost/mpl/aux_/preprocessed/plain/bind.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/bind.hpp)|模板头：resolve_bind_arg|—|—|
|1374|[`mars/boost/mpl/aux_/preprocessed/plain/bind_fwd.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/bind_fwd.hpp)|模板头：bind_fwd|—|—|
|1375|[`mars/boost/mpl/aux_/preprocessed/plain/bitand.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/bitand.hpp)|模板头：bitand_impl|—|—|
|1376|[`mars/boost/mpl/aux_/preprocessed/plain/bitor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/bitor.hpp)|模板头：bitor_impl|—|—|
|1377|[`mars/boost/mpl/aux_/preprocessed/plain/bitxor.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/bitxor.hpp)|模板头：bitxor_impl|—|—|
|1378|[`mars/boost/mpl/aux_/preprocessed/plain/deque.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/deque.hpp)|模板头：deque< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1379|[`mars/boost/mpl/aux_/preprocessed/plain/divides.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/divides.hpp)|模板头：divides_impl|—|—|
|1380|[`mars/boost/mpl/aux_/preprocessed/plain/equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/equal_to.hpp)|模板头：equal_to_impl|—|—|
|1381|[`mars/boost/mpl/aux_/preprocessed/plain/fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/fold_impl.hpp)|模板头：fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1382|[`mars/boost/mpl/aux_/preprocessed/plain/full_lambda.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/full_lambda.hpp)|模板头：lambda_or|—|—|
|1383|[`mars/boost/mpl/aux_/preprocessed/plain/greater.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/greater.hpp)|模板头：greater_impl|—|—|
|1384|[`mars/boost/mpl/aux_/preprocessed/plain/greater_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/greater_equal.hpp)|模板头：greater_equal_impl|—|—|
|1385|[`mars/boost/mpl/aux_/preprocessed/plain/inherit.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/inherit.hpp)|模板头：inherit2|—|—|
|1386|[`mars/boost/mpl/aux_/preprocessed/plain/iter_fold_if_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/iter_fold_if_impl.hpp)|模板头：iter_fold_if_null_step|—|—|
|1387|[`mars/boost/mpl/aux_/preprocessed/plain/iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/iter_fold_impl.hpp)|模板头：iter_fold_impl< 0,First,Last,State,ForwardOp >|—|—|
|1388|[`mars/boost/mpl/aux_/preprocessed/plain/lambda_no_ctps.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/lambda_no_ctps.hpp)|模板头：lambda_or|—|—|
|1389|[`mars/boost/mpl/aux_/preprocessed/plain/less.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/less.hpp)|模板头：less_impl|—|—|
|1390|[`mars/boost/mpl/aux_/preprocessed/plain/less_equal.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/less_equal.hpp)|模板头：less_equal_impl|—|—|
|1391|[`mars/boost/mpl/aux_/preprocessed/plain/list.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/list.hpp)|模板头：list< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1392|[`mars/boost/mpl/aux_/preprocessed/plain/list_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/list_c.hpp)|模板头：list_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX|—|—|
|1393|[`mars/boost/mpl/aux_/preprocessed/plain/map.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/map.hpp)|模板头：map< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1394|[`mars/boost/mpl/aux_/preprocessed/plain/minus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/minus.hpp)|模板头：minus_impl|—|—|
|1395|[`mars/boost/mpl/aux_/preprocessed/plain/modulus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/modulus.hpp)|模板头：modulus_impl|—|—|
|1396|[`mars/boost/mpl/aux_/preprocessed/plain/not_equal_to.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/not_equal_to.hpp)|模板头：not_equal_to_impl|—|—|
|1397|[`mars/boost/mpl/aux_/preprocessed/plain/or.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/or.hpp)|模板头：or_impl|—|—|
|1398|[`mars/boost/mpl/aux_/preprocessed/plain/placeholders.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/placeholders.hpp)|模板头：placeholders|—|—|
|1399|[`mars/boost/mpl/aux_/preprocessed/plain/plus.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/plus.hpp)|模板头：plus_impl|—|—|
|1400|[`mars/boost/mpl/aux_/preprocessed/plain/quote.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/quote.hpp)|模板头：quote_impl|—|—|
|1401|[`mars/boost/mpl/aux_/preprocessed/plain/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/reverse_fold_impl.hpp)|模板头：reverse_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1402|[`mars/boost/mpl/aux_/preprocessed/plain/reverse_iter_fold_impl.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/reverse_iter_fold_impl.hpp)|模板头：reverse_iter_fold_impl< 0,First,Last,State,BackwardOp,ForwardOp >|—|—|
|1403|[`mars/boost/mpl/aux_/preprocessed/plain/set.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/set.hpp)|模板头：set< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1404|[`mars/boost/mpl/aux_/preprocessed/plain/set_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/set_c.hpp)|模板头：set_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_MAX,|—|—|
|1405|[`mars/boost/mpl/aux_/preprocessed/plain/shift_left.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/shift_left.hpp)|模板头：shift_left_impl|—|—|
|1406|[`mars/boost/mpl/aux_/preprocessed/plain/shift_right.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/shift_right.hpp)|模板头：shift_right_impl|—|—|
|1407|[`mars/boost/mpl/aux_/preprocessed/plain/template_arity.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/template_arity.hpp)|模板头：template_arity|—|—|
|1408|[`mars/boost/mpl/aux_/preprocessed/plain/times.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/times.hpp)|模板头：times_impl|—|—|
|1409|[`mars/boost/mpl/aux_/preprocessed/plain/unpack_args.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/unpack_args.hpp)|模板头：unpack_args_impl< 0,F,Args >|—|—|
|1410|[`mars/boost/mpl/aux_/preprocessed/plain/vector.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/vector.hpp)|模板头：vector< na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na, na , na, na, na >|—|—|
|1411|[`mars/boost/mpl/aux_/preprocessed/plain/vector_c.hpp`](../../../mars/boost/mpl/aux_/preprocessed/plain/vector_c.hpp)|模板头：vector_c< T, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX, LONG_MAX , LONG_MAX, LONG_MAX, LONG_M|—|—|

## mars/boost/mpl/aux_/preprocessor · Boost 模板与平台实现 / 模板元编程 / aux_ / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1412|[`mars/boost/mpl/aux_/preprocessor/add.hpp`](../../../mars/boost/mpl/aux_/preprocessor/add.hpp)|模板头：add|`0846`、`1423`、`1859`、`1870`|`0803`、`0893`、`1444`|
|1413|[`mars/boost/mpl/aux_/preprocessor/def_params_tail.hpp`](../../../mars/boost/mpl/aux_/preprocessor/def_params_tail.hpp)|模板头：def_params_tail|`0830`、`0846`、`1417`、`1422`、`1497`、`1859`、`1866`、`1870`、`1871`、`1895`、`1911`、`1913`、`1954`、`1965`、`2017`|`0880`、`0889`、`0893`、`1444`|
|1414|[`mars/boost/mpl/aux_/preprocessor/default_params.hpp`](../../../mars/boost/mpl/aux_/preprocessor/default_params.hpp)|模板头：default_params|`0846`、`1870`、`1871`、`1913`、`1965`、`2017`|`0799`、`0801`、`0802`、`0804`、`0859`、`0869`、`0876`、`1444`、`1445`、`1545`|
|1415|[`mars/boost/mpl/aux_/preprocessor/enum.hpp`](../../../mars/boost/mpl/aux_/preprocessor/enum.hpp)|模板头：enum|`0846`、`1870`、`1871`、`1965`|`0801`、`0803`、`0859`、`0876`、`0878`、`0880`、`0889`、`0893`、`1419`、`1444`|
|1416|[`mars/boost/mpl/aux_/preprocessor/ext_params.hpp`](../../../mars/boost/mpl/aux_/preprocessor/ext_params.hpp)|模板头：ext_params|`0846`、`1417`、`1422`、`1859`、`1866`、`1870`、`1871`、`1965`、`2017`|`0880`、`0893`、`1444`|
|1417|[`mars/boost/mpl/aux_/preprocessor/filter_params.hpp`](../../../mars/boost/mpl/aux_/preprocessor/filter_params.hpp)|模板头：filter_params|—|`1413`、`1416`|
|1418|[`mars/boost/mpl/aux_/preprocessor/params.hpp`](../../../mars/boost/mpl/aux_/preprocessor/params.hpp)|模板头：params|`0846`、`1870`、`1871`、`1913`、`1965`|`0801`、`0802`、`0803`、`0804`、`0816`、`0853`、`0859`、`0869`、`0876`、`0877`、`0878`、`0880`、`0881`、`0889`、`0893`、`1419`、`1432`、`1434`、`1444`、`1445`、`1545`、`1565`|
|1419|[`mars/boost/mpl/aux_/preprocessor/partial_spec_params.hpp`](../../../mars/boost/mpl/aux_/preprocessor/partial_spec_params.hpp)|模板头：partial_spec_params|`1415`、`1418`、`1422`、`1497`、`1871`|`0801`、`0893`、`1444`|
|1420|[`mars/boost/mpl/aux_/preprocessor/range.hpp`](../../../mars/boost/mpl/aux_/preprocessor/range.hpp)|模板头：range|`1859`、`1986`、`2003`|`1432`|
|1421|[`mars/boost/mpl/aux_/preprocessor/repeat.hpp`](../../../mars/boost/mpl/aux_/preprocessor/repeat.hpp)|模板头：repeat|`0846`、`1870`、`1965`|`0853`、`0857`、`0859`、`0876`、`0893`、`1428`、`1432`、`1444`|
|1422|[`mars/boost/mpl/aux_/preprocessor/sub.hpp`](../../../mars/boost/mpl/aux_/preprocessor/sub.hpp)|模板头：sub|`0846`、`1423`、`1866`、`1870`|`0880`、`0893`、`1413`、`1416`、`1419`|
|1423|[`mars/boost/mpl/aux_/preprocessor/tuple.hpp`](../../../mars/boost/mpl/aux_/preprocessor/tuple.hpp)|模板头：tuple|—|`1412`、`1422`|

## mars/boost/mpl/aux_ · Boost 模板与平台实现 / 模板元编程 / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1424|[`mars/boost/mpl/aux_/ptr_to_ref.hpp`](../../../mars/boost/mpl/aux_/ptr_to_ref.hpp)|模板头：ptr_to_ref|`0840`、`0851`、`1431`|`0894`|
|1425|[`mars/boost/mpl/aux_/push_back_impl.hpp`](../../../mars/boost/mpl/aux_/push_back_impl.hpp)|模板头：has_push_back_arg|`0806`、`0832`、`0847`、`0866`、`1434`、`1562`、`2599`|`1561`|
|1426|[`mars/boost/mpl/aux_/push_front_impl.hpp`](../../../mars/boost/mpl/aux_/push_front_impl.hpp)|模板头：has_push_front_arg|`0806`、`0832`、`0847`、`0866`、`1434`、`1564`、`2599`|`1563`|
|1427|[`mars/boost/mpl/aux_/reverse_fold_impl.hpp`](../../../mars/boost/mpl/aux_/reverse_fold_impl.hpp)|模板头：reverse_fold_impl|`0801`、`0827`、`0850`、`0867`、`1428`、`1453`、`1475`、`1548`、`2599`|`1567`|
|1428|[`mars/boost/mpl/aux_/reverse_fold_impl_body.hpp`](../../../mars/boost/mpl/aux_/reverse_fold_impl_body.hpp)|模板头：AUX778076_FOLD_IMPL_NAME|`0827`、`0891`、`1421`、`1499`、`1866`、`1870`、`1887`、`1913`、`1914`|`1427`|
|1429|[`mars/boost/mpl/aux_/sequence_wrapper.hpp`](../../../mars/boost/mpl/aux_/sequence_wrapper.hpp)|模板头：AUX778076_SEQUENCE_NAME|`0827`、`0847`、`0853`、`0891`、`1866`、`1871`、`1896`、`1897`、`1898`、`1914`、`1965`、`2017`|`1501`、`1597`|
|1430|[`mars/boost/mpl/aux_/size_impl.hpp`](../../../mars/boost/mpl/aux_/size_impl.hpp)|模板头：size_impl|`0851`、`1434`、`1442`、`1454`、`1589`|`1588`|
|1431|[`mars/boost/mpl/aux_/static_cast.hpp`](../../../mars/boost/mpl/aux_/static_cast.hpp)|模板头：static_cast|`0851`|`0870`、`0894`、`1424`、`1436`、`1475`、`1577`|
|1432|[`mars/boost/mpl/aux_/template_arity.hpp`](../../../mars/boost/mpl/aux_/template_arity.hpp)|模板头：arity_tag|`0831`、`0839`、`0847`、`0848`、`0850`、`0863`、`0867`、`0891`、`1418`、`1420`、`1421`、`1433`、`1435`、`1480`、`1497`、`1870`、`1871`、`1913`、`1914`、`1995`|`0859`、`0876`、`2685`|
|1433|[`mars/boost/mpl/aux_/template_arity_fwd.hpp`](../../../mars/boost/mpl/aux_/template_arity_fwd.hpp)|模板头：template_arity_fwd|—|`0816`、`0889`、`1432`、`1494`|
|1434|[`mars/boost/mpl/aux_/traits_lambda_spec.hpp`](../../../mars/boost/mpl/aux_/traits_lambda_spec.hpp)|模板头：traits_lambda_spec|`0839`、`1418`、`1570`、`1659`|`0817`、`0818`、`0819`、`0852`、`0854`、`0858`、`0862`、`0868`、`1425`、`1426`、`1430`|
|1435|[`mars/boost/mpl/aux_/type_wrapper.hpp`](../../../mars/boost/mpl/aux_/type_wrapper.hpp)|模板头：type_wrapper|`0827`|`0863`、`0883`、`1432`、`1444`、`1473`、`1485`、`1577`、`1580`、`1599`、`1606`、`1646`|
|1436|[`mars/boost/mpl/aux_/value_wknd.hpp`](../../../mars/boost/mpl/aux_/value_wknd.hpp)|模板头：value_wknd|`0831`、`0837`、`0851`、`1431`、`1480`|`0797`、`0806`、`0814`、`0821`、`0873`、`0876`、`0893`、`1454`、`1475`、`1599`、`1607`、`2681`、`2690`|
|1437|[`mars/boost/mpl/aux_/yes_no.hpp`](../../../mars/boost/mpl/aux_/yes_no.hpp)|模板头：yes_no_tag|`0823`、`0840`、`0851`、`0891`|`0806`、`0863`、`0871`、`0878`、`0883`、`1444`、`1473`、`1485`、`1569`、`1577`、`1583`|

## mars/boost/mpl · Boost 模板与平台实现 / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1438|[`mars/boost/mpl/back_fwd.hpp`](../../../mars/boost/mpl/back_fwd.hpp)|模板头：back_fwd|—|`1600`|
|1439|[`mars/boost/mpl/back_inserter.hpp`](../../../mars/boost/mpl/back_inserter.hpp)|模板头：back_inserter|`1479`、`1561`|`0869`|
|1440|[`mars/boost/mpl/base.hpp`](../../../mars/boost/mpl/base.hpp)|模板头：base|`0878`、`0889`|`1576`、`1578`|
|1441|[`mars/boost/mpl/begin.hpp`](../../../mars/boost/mpl/begin.hpp)|模板头：begin|`1442`|`1694`|
|1442|[`mars/boost/mpl/begin_end.hpp`](../../../mars/boost/mpl/begin_end.hpp)|模板头：begin_end|`0818`、`0878`、`0889`、`1443`、`1569`|`0817`、`0852`、`0854`、`0858`、`1430`、`1441`、`1458`、`1465`、`1486`、`1487`、`1488`、`1542`、`1554`、`1567`、`2690`|
|1443|[`mars/boost/mpl/begin_end_fwd.hpp`](../../../mars/boost/mpl/begin_end_fwd.hpp)|模板头：begin_end_fwd|—|`0818`、`1442`、`1503`、`1572`、`1601`|
|1444|[`mars/boost/mpl/bind.hpp`](../../../mars/boost/mpl/bind.hpp)|模板头：resolve_bind_arg|`0803`、`0816`、`0825`、`0827`、`0829`、`0830`、`0847`、`0848`、`0850`、`0853`、`0867`、`0886`、`0891`、`1412`、`1413`、`1414`、`1415`、`1416`、`1418`、`1419`、`1421`、`1435`、`1437`、`1445`、`1497`、`1547`、`1555`、`1560`、`1870`、`1871`、`1913`、`1914`、`2597`|`1493`、`1595`|
|1445|[`mars/boost/mpl/bind_fwd.hpp`](../../../mars/boost/mpl/bind_fwd.hpp)|模板头：bind_fwd|`0825`、`0829`、`0850`、`0867`、`0886`、`1414`、`1418`、`1497`、`1870`、`1871`、`1914`|`0859`、`0876`、`1444`|
|1446|[`mars/boost/mpl/bool.hpp`](../../../mars/boost/mpl/bool.hpp)|模板头：bool|`0847`、`1447`、`1484`|`0146`、`0170`、`0183`、`0186`、`0450`、`0452`、`0457`、`0517`、`0567`、`0599`、`0615`、`0621`、`0630`、`0633`、`0638`、`0641`、`0645`、`0649`、`0800`、`0821`、`0859`、`0863`、`0876`、`0880`、`0883`、`0886`、`0889`、`1473`、`1485`、`1486`、`1494`、`1523`、`1549`、`1552`、`1577`、`1603`、`1659`、`1677`、`1691`、`1708`、`1710`、`2034`、`2035`、`2039`、`2041`、`2151`、`2159`、`2178`、`2205`、`2221`、`2235`、`2240`、`2387`、`2516`、`2659`、`2676`、`2687`、`2690`|
|1447|[`mars/boost/mpl/bool_fwd.hpp`](../../../mars/boost/mpl/bool_fwd.hpp)|模板头：bool_fwd|`0810`|`1446`、`2676`|
|1448|[`mars/boost/mpl/clear.hpp`](../../../mars/boost/mpl/clear.hpp)|模板头：clear|`0819`、`0878`、`0889`、`1449`、`1569`|`0868`、`0869`|
|1449|[`mars/boost/mpl/clear_fwd.hpp`](../../../mars/boost/mpl/clear_fwd.hpp)|模板头：clear_fwd|—|`0819`、`1448`、`1504`、`1573`、`1602`|
|1450|[`mars/boost/mpl/comparison.hpp`](../../../mars/boost/mpl/comparison.hpp)|模板头：comparison|`1459`、`1469`、`1470`、`1495`、`1496`、`1550`|`0759`、`0763`|
|1451|[`mars/boost/mpl/contains.hpp`](../../../mars/boost/mpl/contains.hpp)|模板头：contains|`0852`、`0878`、`0889`、`1452`、`1569`|`0759`|
|1452|[`mars/boost/mpl/contains_fwd.hpp`](../../../mars/boost/mpl/contains_fwd.hpp)|模板头：contains_fwd|—|`0852`、`1451`|
|1453|[`mars/boost/mpl/deref.hpp`](../../../mars/boost/mpl/deref.hpp)|模板头：deref|`0831`、`0878`、`0885`、`0889`|`0817`、`0856`、`0858`、`0872`、`1427`、`1509`、`1542`、`1554`、`2620`、`2672`、`2681`、`2687`、`2690`|
|1454|[`mars/boost/mpl/distance.hpp`](../../../mars/boost/mpl/distance.hpp)|模板头：distance_impl|`0803`、`0832`、`0847`、`0882`、`0889`、`1436`、`1455`、`1487`、`1490`、`1540`、`1547`、`1593`|`1430`、`1554`、`2672`|
|1455|[`mars/boost/mpl/distance_fwd.hpp`](../../../mars/boost/mpl/distance_fwd.hpp)|模板头：distance_fwd|`0820`|`1454`、`1607`|
|1456|[`mars/boost/mpl/empty.hpp`](../../../mars/boost/mpl/empty.hpp)|模板头：empty|`0854`、`0878`、`0889`、`1457`、`1569`|`2690`|
|1457|[`mars/boost/mpl/empty_fwd.hpp`](../../../mars/boost/mpl/empty_fwd.hpp)|模板头：empty_fwd|—|`0854`、`1456`、`1505`、`1574`、`1603`|
|1458|[`mars/boost/mpl/end.hpp`](../../../mars/boost/mpl/end.hpp)|模板头：end|`1442`|`1694`、`1704`|
|1459|[`mars/boost/mpl/equal_to.hpp`](../../../mars/boost/mpl/equal_to.hpp)|模板头：equal_to|`0821`|`1450`、`1676`、`1677`、`2690`|
|1460|[`mars/boost/mpl/erase_fwd.hpp`](../../../mars/boost/mpl/erase_fwd.hpp)|模板头：erase_fwd|—|`1575`|
|1461|[`mars/boost/mpl/erase_key_fwd.hpp`](../../../mars/boost/mpl/erase_key_fwd.hpp)|模板头：erase_key_fwd|—|`1576`|
|1462|[`mars/boost/mpl/eval_if.hpp`](../../../mars/boost/mpl/eval_if.hpp)|模板头：eval_if|`0833`、`0840`、`0851`、`0878`、`0889`、`1475`|`0450`、`0591`、`0599`、`0621`、`0629`、`0632`、`0634`、`0643`、`0818`、`0869`、`1488`、`1566`、`1576`、`1578`、`1581`、`1593`、`1595`、`1677`、`1708`、`1717`、`2145`、`2146`、`2166`、`2178`、`2181`、`2659`、`2687`、`2690`|
|1463|[`mars/boost/mpl/find.hpp`](../../../mars/boost/mpl/find.hpp)|模板头：find|`0878`、`0889`、`1464`、`1568`|`0852`、`1704`|
|1464|[`mars/boost/mpl/find_if.hpp`](../../../mars/boost/mpl/find_if.hpp)|模板头：find_if|`0804`、`0820`、`0855`、`0878`、`0889`、`1488`|`0759`、`1463`、`2690`|
|1465|[`mars/boost/mpl/fold.hpp`](../../../mars/boost/mpl/fold.hpp)|模板头：fold|`0795`、`0856`、`0878`、`0889`、`1442`|`1566`、`1579`、`1595`、`2146`、`2690`|
|1466|[`mars/boost/mpl/front.hpp`](../../../mars/boost/mpl/front.hpp)|模板头：front|`0858`、`0878`、`0889`、`1467`、`1569`|`2690`|
|1467|[`mars/boost/mpl/front_fwd.hpp`](../../../mars/boost/mpl/front_fwd.hpp)|模板头：front_fwd|—|`0858`、`1466`、`1506`、`1604`|
|1468|[`mars/boost/mpl/front_inserter.hpp`](../../../mars/boost/mpl/front_inserter.hpp)|模板头：front_inserter|`1479`、`1563`|`0869`|
|1469|[`mars/boost/mpl/greater.hpp`](../../../mars/boost/mpl/greater.hpp)|模板头：greater|`0821`|`1450`|
|1470|[`mars/boost/mpl/greater_equal.hpp`](../../../mars/boost/mpl/greater_equal.hpp)|模板头：greater_equal|`0821`|`1450`|
|1471|[`mars/boost/mpl/has_key.hpp`](../../../mars/boost/mpl/has_key.hpp)|模板头：has_key|`0862`、`0878`、`0889`、`1472`、`1569`|`1581`、`1704`|
|1472|[`mars/boost/mpl/has_key_fwd.hpp`](../../../mars/boost/mpl/has_key_fwd.hpp)|模板头：has_key_fwd|—|`0862`、`1471`、`1577`|
|1473|[`mars/boost/mpl/has_xxx.hpp`](../../../mars/boost/mpl/has_xxx.hpp)|模板头：msvc_incomplete_array|`0833`、`0836`、`0840`、`0841`、`0847`、`0851`、`0889`、`1435`、`1437`、`1446`、`1475`、`1868`、`1870`、`1883`、`1976`、`1984`、`2575`|`0860`、`0861`、`0863`、`0864`、`0865`、`0866`、`2158`、`2178`、`2659`|
|1474|[`mars/boost/mpl/identity.hpp`](../../../mars/boost/mpl/identity.hpp)|模板头：identity|`0878`、`0889`|`0057`、`0562`、`0583`、`0591`、`0599`、`0621`、`0628`、`0629`、`0632`、`0634`、`0641`、`0643`、`0649`、`0873`、`0876`、`1486`、`1566`、`1576`、`1578`、`1581`、`1677`、`1708`、`1717`、`2130`、`2146`、`2162`、`2166`、`2254`、`2257`、`2519`、`2659`、`2687`、`2690`|
|1475|[`mars/boost/mpl/if.hpp`](../../../mars/boost/mpl/if.hpp)|模板头：if_c|`0827`、`0837`、`0851`、`0878`、`0889`、`1431`、`1436`|`0044`、`0048`、`0084`、`0182`、`0184`、`0383`、`0450`、`0454`、`0517`、`0562`、`0566`、`0568`、`0591`、`0599`、`0607`、`0609`、`0610`、`0613`、`0614`、`0619`、`0620`、`0623`、`0629`、`0633`、`0634`、`0641`、`0642`、`0643`、`0647`、`0649`、`0759`、`0766`、`0797`、`0806`、`0809`、`0856`、`0859`、`0863`、`0869`、`0873`、`0874`、`0876`、`0879`、`0883`、`0893`、`1427`、`1462`、`1473`、`1486`、`1488`、`1542`、`1543`、`1571`、`1581`、`1661`、`1671`、`1672`、`1677`、`1691`、`1706`、`1717`、`2035`、`2041`、`2049`、`2050`、`2151`、`2152`、`2162`、`2183`、`2188`、`2224`、`2235`、`2508`、`2519`、`2622`、`2659`、`2689`、`2690`|
|1476|[`mars/boost/mpl/insert.hpp`](../../../mars/boost/mpl/insert.hpp)|模板头：insert|`0868`、`0878`、`0889`、`1477`、`1569`|`1579`、`1704`|
|1477|[`mars/boost/mpl/insert_fwd.hpp`](../../../mars/boost/mpl/insert_fwd.hpp)|模板头：insert_fwd|—|`1476`、`1578`|
|1478|[`mars/boost/mpl/insert_range_fwd.hpp`](../../../mars/boost/mpl/insert_range_fwd.hpp)|模板头：insert_range_fwd|—|`1579`|
|1479|[`mars/boost/mpl/inserter.hpp`](../../../mars/boost/mpl/inserter.hpp)|模板头：inserter|—|`1439`、`1468`|
|1480|[`mars/boost/mpl/int.hpp`](../../../mars/boost/mpl/int.hpp)|模板头：int|`0870`、`1481`|`0621`、`0816`、`0879`、`0889`、`1432`、`1436`、`1491`、`1494`、`1676`、`2035`、`2151`、`2211`、`2619`、`2626`、`2644`、`2681`、`2687`、`2690`|
|1481|[`mars/boost/mpl/int_fwd.hpp`](../../../mars/boost/mpl/int_fwd.hpp)|模板头：int_fwd|`0810`、`0891`|`0859`、`0877`、`0878`、`1480`、`2685`|
|1482|[`mars/boost/mpl/integral_c.hpp`](../../../mars/boost/mpl/integral_c.hpp)|模板头：() const|`0827`、`0847`、`0851`、`0870`、`1483`|`0758`、`0814`、`1528`、`1546`、`1648`、`1671`、`1674`、`1675`、`1682`、`1683`、`2206`、`2207`、`2208`、`2209`|
|1483|[`mars/boost/mpl/integral_c_fwd.hpp`](../../../mars/boost/mpl/integral_c_fwd.hpp)|模板头：integral_c_fwd|`0810`、`0851`|`1482`|
|1484|[`mars/boost/mpl/integral_c_tag.hpp`](../../../mars/boost/mpl/integral_c_tag.hpp)|模板头：integral_c_tag|`0810`、`0847`|`0870`、`1446`|
|1485|[`mars/boost/mpl/is_placeholder.hpp`](../../../mars/boost/mpl/is_placeholder.hpp)|模板头：is_placeholder|`0805`、`0827`、`0847`、`0891`、`1435`、`1437`、`1446`|`0876`|
|1486|[`mars/boost/mpl/is_sequence.hpp`](../../../mars/boost/mpl/is_sequence.hpp)|模板头：is_sequence_impl|`0800`、`0831`、`0840`、`0851`、`0861`、`0865`、`0878`、`0883`、`0889`、`1442`、`1446`、`1474`、`1475`、`1549`、`1570`、`1659`、`2575`、`2599`|`1595`、`2690`|
|1487|[`mars/boost/mpl/iter_fold.hpp`](../../../mars/boost/mpl/iter_fold.hpp)|模板头：iter_fold|`0795`、`0874`、`0878`、`0889`、`1442`、`1493`|`1454`、`1542`、`2681`|
|1488|[`mars/boost/mpl/iter_fold_if.hpp`](../../../mars/boost/mpl/iter_fold_if.hpp)|模板头：iter_fold_if_pred|`0799`、`0801`、`0832`、`0851`、`0873`、`0878`、`0889`、`1442`、`1462`、`1475`、`1539`、`1553`、`2599`|`1464`、`2690`|
|1489|[`mars/boost/mpl/iterator_category.hpp`](../../../mars/boost/mpl/iterator_category.hpp)|模板头：iterator_category|`0878`、`0889`|`1554`|
|1490|[`mars/boost/mpl/iterator_range.hpp`](../../../mars/boost/mpl/iterator_range.hpp)|模板头：iterator_range|`0878`、`0889`|`0868`、`1454`、`2690`|
|1491|[`mars/boost/mpl/iterator_tags.hpp`](../../../mars/boost/mpl/iterator_tags.hpp)|模板头：forward_iterator_tag|`1480`|`1509`、`1554`、`1581`、`1607`、`1694`|
|1492|[`mars/boost/mpl/key_type_fwd.hpp`](../../../mars/boost/mpl/key_type_fwd.hpp)|模板头：key_type_fwd|—|`1582`|
|1493|[`mars/boost/mpl/lambda.hpp`](../../../mars/boost/mpl/lambda.hpp)|模板头：lambda|`0839`、`0859`、`0876`、`0878`、`1444`、`1494`|`0801`、`1487`、`1566`、`1595`、`1716`、`1717`|
|1494|[`mars/boost/mpl/lambda_fwd.hpp`](../../../mars/boost/mpl/lambda_fwd.hpp)|模板头：lambda_fwd|`0839`、`0875`、`0886`、`1433`、`1446`、`1480`、`1660`|`0859`、`0876`、`0877`、`0889`、`1493`|
|1495|[`mars/boost/mpl/less.hpp`](../../../mars/boost/mpl/less.hpp)|模板头：less|`0821`|`0797`、`1450`、`1542`、`1543`、`1676`、`2690`|
|1496|[`mars/boost/mpl/less_equal.hpp`](../../../mars/boost/mpl/less_equal.hpp)|模板头：less_equal|`0821`|`1450`|

## mars/boost/mpl/limits · Boost 模板与平台实现 / 模板元编程 / limits

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1497|[`mars/boost/mpl/limits/arity.hpp`](../../../mars/boost/mpl/limits/arity.hpp)|模板头：arity|—|`0801`、`0802`、`0803`、`0804`、`0816`、`0859`、`0876`、`0880`、`0893`、`1413`、`1419`、`1432`、`1444`、`1445`、`1555`、`1565`、`2691`|
|1498|[`mars/boost/mpl/limits/list.hpp`](../../../mars/boost/mpl/limits/list.hpp)|模板头：list|—|`1501`、`2687`、`2691`|
|1499|[`mars/boost/mpl/limits/unrolling.hpp`](../../../mars/boost/mpl/limits/unrolling.hpp)|模板头：unrolling|—|`0811`、`0812`、`0857`、`0873`、`1428`|
|1500|[`mars/boost/mpl/limits/vector.hpp`](../../../mars/boost/mpl/limits/vector.hpp)|模板头：vector|—|`0039`、`1597`|

## mars/boost/mpl · Boost 模板与平台实现 / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1501|[`mars/boost/mpl/list.hpp`](../../../mars/boost/mpl/list.hpp)|模板头：list|`0846`、`0850`、`0867`、`0886`、`1429`、`1498`、`1870`、`1913`、`2014`|`0759`、`1704`、`2682`|

## mars/boost/mpl/list/aux_ · Boost 模板与平台实现 / 模板元编程 / list / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1502|[`mars/boost/mpl/list/aux_/O1_size.hpp`](../../../mars/boost/mpl/list/aux_/O1_size.hpp)|模板头：O1_size_impl< aux::list_tag >|`0796`、`1526`|`1527`|
|1503|[`mars/boost/mpl/list/aux_/begin_end.hpp`](../../../mars/boost/mpl/list/aux_/begin_end.hpp)|模板头：begin_impl< aux::list_tag >|`1443`、`1508`、`1509`、`1526`|`1527`|
|1504|[`mars/boost/mpl/list/aux_/clear.hpp`](../../../mars/boost/mpl/list/aux_/clear.hpp)|模板头：clear_impl< aux::list_tag >|`1449`、`1508`、`1526`|`1527`|
|1505|[`mars/boost/mpl/list/aux_/empty.hpp`](../../../mars/boost/mpl/list/aux_/empty.hpp)|模板头：empty_impl< aux::list_tag >|`1457`、`1526`、`1549`|`1527`|
|1506|[`mars/boost/mpl/list/aux_/front.hpp`](../../../mars/boost/mpl/list/aux_/front.hpp)|模板头：front_impl< aux::list_tag >|`1467`、`1526`|`1527`|
|1507|[`mars/boost/mpl/list/aux_/include_preprocessed.hpp`](../../../mars/boost/mpl/list/aux_/include_preprocessed.hpp)|模板头：include_preprocessed|`0851`、`1870`、`2014`|`1529`、`1530`、`1531`、`1532`、`1533`、`1534`、`1535`、`1536`、`1537`、`1538`|
|1508|[`mars/boost/mpl/list/aux_/item.hpp`](../../../mars/boost/mpl/list/aux_/item.hpp)|模板头：l_item|`0840`、`0851`、`1526`、`1540`|`1503`、`1504`、`1509`、`1524`、`1527`|
|1509|[`mars/boost/mpl/list/aux_/iterator.hpp`](../../../mars/boost/mpl/list/aux_/iterator.hpp)|模板头：l_iter|`0827`、`0877`、`0886`、`1453`、`1491`、`1508`、`1548`|`1503`|
|1510|[`mars/boost/mpl/list/aux_/numbered.hpp`](../../../mars/boost/mpl/list/aux_/numbered.hpp)|模板头：list1|`1870`、`1887`、`1897`、`1899`|—|
|1511|[`mars/boost/mpl/list/aux_/numbered_c.hpp`](../../../mars/boost/mpl/list/aux_/numbered_c.hpp)|模板头：list1_c|`1870`、`1887`、`1897`、`1899`|—|
|1512|[`mars/boost/mpl/list/aux_/pop_front.hpp`](../../../mars/boost/mpl/list/aux_/pop_front.hpp)|模板头：pop_front_impl< aux::list_tag >|`1526`、`1548`、`1558`|`1527`|

## mars/boost/mpl/list/aux_/preprocessed/plain · Boost 模板与平台实现 / 模板元编程 / list / aux_ / preprocessed / plain

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1513|[`mars/boost/mpl/list/aux_/preprocessed/plain/list10.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list10.hpp)|模板头：list1|—|—|
|1514|[`mars/boost/mpl/list/aux_/preprocessed/plain/list10_c.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list10_c.hpp)|模板头：list1_c|—|—|
|1515|[`mars/boost/mpl/list/aux_/preprocessed/plain/list20.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list20.hpp)|模板头：list11|—|—|
|1516|[`mars/boost/mpl/list/aux_/preprocessed/plain/list20_c.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list20_c.hpp)|模板头：list11_c|—|—|
|1517|[`mars/boost/mpl/list/aux_/preprocessed/plain/list30.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list30.hpp)|模板头：list21|—|—|
|1518|[`mars/boost/mpl/list/aux_/preprocessed/plain/list30_c.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list30_c.hpp)|模板头：list21_c|—|—|
|1519|[`mars/boost/mpl/list/aux_/preprocessed/plain/list40.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list40.hpp)|模板头：list31|—|—|
|1520|[`mars/boost/mpl/list/aux_/preprocessed/plain/list40_c.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list40_c.hpp)|模板头：list31_c|—|—|
|1521|[`mars/boost/mpl/list/aux_/preprocessed/plain/list50.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list50.hpp)|模板头：list41|—|—|
|1522|[`mars/boost/mpl/list/aux_/preprocessed/plain/list50_c.hpp`](../../../mars/boost/mpl/list/aux_/preprocessed/plain/list50_c.hpp)|模板头：list41_c|—|—|

## mars/boost/mpl/list/aux_ · Boost 模板与平台实现 / 模板元编程 / list / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1523|[`mars/boost/mpl/list/aux_/push_back.hpp`](../../../mars/boost/mpl/list/aux_/push_back.hpp)|模板头：has_push_back_impl< aux::list_tag >|`1446`、`1526`、`1562`|`1527`|
|1524|[`mars/boost/mpl/list/aux_/push_front.hpp`](../../../mars/boost/mpl/list/aux_/push_front.hpp)|模板头：push_front_impl< aux::list_tag >|`1508`、`1526`、`1547`、`1564`|`1527`|
|1525|[`mars/boost/mpl/list/aux_/size.hpp`](../../../mars/boost/mpl/list/aux_/size.hpp)|模板头：size_impl< aux::list_tag >|`1526`、`1589`|`1527`|
|1526|[`mars/boost/mpl/list/aux_/tag.hpp`](../../../mars/boost/mpl/list/aux_/tag.hpp)|模板头：tag|—|`1502`、`1503`、`1504`、`1505`、`1506`、`1508`、`1512`、`1523`、`1524`、`1525`|

## mars/boost/mpl/list · Boost 模板与平台实现 / 模板元编程 / list

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1527|[`mars/boost/mpl/list/list0.hpp`](../../../mars/boost/mpl/list/list0.hpp)|模板头：list0<na>|`0886`、`1502`、`1503`、`1504`、`1505`、`1506`、`1508`、`1512`、`1523`、`1524`、`1525`、`1540`|`1528`、`1529`|
|1528|[`mars/boost/mpl/list/list0_c.hpp`](../../../mars/boost/mpl/list/list0_c.hpp)|模板头：list0_c|`1482`、`1527`|`1530`|
|1529|[`mars/boost/mpl/list/list10.hpp`](../../../mars/boost/mpl/list/list10.hpp)|模板头：list10|`0850`、`1507`、`1527`、`1914`|`1531`|
|1530|[`mars/boost/mpl/list/list10_c.hpp`](../../../mars/boost/mpl/list/list10_c.hpp)|模板头：list10_c|`0850`、`1507`、`1528`、`1914`|`1532`|
|1531|[`mars/boost/mpl/list/list20.hpp`](../../../mars/boost/mpl/list/list20.hpp)|模板头：list20|`0850`、`1507`、`1529`、`1914`|`1533`|
|1532|[`mars/boost/mpl/list/list20_c.hpp`](../../../mars/boost/mpl/list/list20_c.hpp)|模板头：list20_c|`0850`、`1507`、`1530`、`1914`|`1534`|
|1533|[`mars/boost/mpl/list/list30.hpp`](../../../mars/boost/mpl/list/list30.hpp)|模板头：list30|`0850`、`1507`、`1531`、`1914`|`1535`|
|1534|[`mars/boost/mpl/list/list30_c.hpp`](../../../mars/boost/mpl/list/list30_c.hpp)|模板头：list30_c|`0850`、`1507`、`1532`、`1914`|`1536`|
|1535|[`mars/boost/mpl/list/list40.hpp`](../../../mars/boost/mpl/list/list40.hpp)|模板头：list40|`0850`、`1507`、`1533`、`1914`|`1537`|
|1536|[`mars/boost/mpl/list/list40_c.hpp`](../../../mars/boost/mpl/list/list40_c.hpp)|模板头：list40_c|`0850`、`1507`、`1534`、`1914`|`1538`|
|1537|[`mars/boost/mpl/list/list50.hpp`](../../../mars/boost/mpl/list/list50.hpp)|模板头：list50|`0850`、`1507`、`1535`、`1914`|—|
|1538|[`mars/boost/mpl/list/list50_c.hpp`](../../../mars/boost/mpl/list/list50_c.hpp)|模板头：list50_c|`0850`、`1507`、`1536`、`1914`|—|

## mars/boost/mpl · Boost 模板与平台实现 / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1539|[`mars/boost/mpl/logical.hpp`](../../../mars/boost/mpl/logical.hpp)|模板头：logical|`0800`、`1549`、`1552`|`0169`、`0172`、`1488`、`2690`|
|1540|[`mars/boost/mpl/long.hpp`](../../../mars/boost/mpl/long.hpp)|模板头：long|`0870`、`1541`|`0797`、`0807`、`0809`、`1454`、`1508`、`1527`、`1580`、`1583`、`1598`、`1599`、`1606`、`1646`、`2690`|
|1541|[`mars/boost/mpl/long_fwd.hpp`](../../../mars/boost/mpl/long_fwd.hpp)|模板头：long_fwd|`0810`、`0891`|`1540`|
|1542|[`mars/boost/mpl/max_element.hpp`](../../../mars/boost/mpl/max_element.hpp)|模板头：select_max|`0801`、`0820`、`0889`、`1442`、`1453`、`1475`、`1487`、`1495`|`2690`|
|1543|[`mars/boost/mpl/min_max.hpp`](../../../mars/boost/mpl/min_max.hpp)|模板头：min|`0889`、`1475`、`1495`|`1554`|
|1544|[`mars/boost/mpl/minus.hpp`](../../../mars/boost/mpl/minus.hpp)|模板头：minus|`0814`|`1598`、`1607`|
|1545|[`mars/boost/mpl/multiplies.hpp`](../../../mars/boost/mpl/multiplies.hpp)|模板头：multiplies|`0827`、`0878`、`0889`、`1414`、`1418`、`1594`|`1676`|
|1546|[`mars/boost/mpl/negate.hpp`](../../../mars/boost/mpl/negate.hpp)|模板头：negate_tag|`0831`、`0837`、`0847`、`0878`、`0882`、`0889`、`1482`|`0797`|
|1547|[`mars/boost/mpl/next.hpp`](../../../mars/boost/mpl/next.hpp)|模板头：next|`1548`|`0812`、`0873`、`1444`、`1454`、`1524`、`1580`、`1581`、`1607`、`2620`、`2681`、`2687`、`2690`|
|1548|[`mars/boost/mpl/next_prior.hpp`](../../../mars/boost/mpl/next_prior.hpp)|模板头：next_prior|`0820`、`0878`、`0889`|`0856`、`0874`、`1427`、`1509`、`1512`、`1547`、`1554`、`1559`、`1600`、`1606`|
|1549|[`mars/boost/mpl/not.hpp`](../../../mars/boost/mpl/not.hpp)|模板头：not_impl|`0878`、`0889`、`0890`、`0891`、`1446`|`0046`、`0047`、`0450`、`0612`、`0631`、`0634`、`0638`、`0766`、`0806`、`0852`、`0855`、`1486`、`1505`、`1539`、`1568`、`1574`、`1595`、`1677`、`1691`、`1704`、`1706`、`1707`、`1717`、`2139`、`2183`、`2670`、`2672`、`2690`|
|1550|[`mars/boost/mpl/not_equal_to.hpp`](../../../mars/boost/mpl/not_equal_to.hpp)|模板头：not_equal_to|`0821`|`1450`|
|1551|[`mars/boost/mpl/numeric_cast.hpp`](../../../mars/boost/mpl/numeric_cast.hpp)|模板头：BOOST_MPL_AUX_NUMERIC_CAST|`0840`、`0851`|`0892`、`0893`|
|1552|[`mars/boost/mpl/or.hpp`](../../../mars/boost/mpl/or.hpp)|模板头：or|`0840`、`0850`、`0867`、`0878`、`0880`、`0889`、`0890`、`1446`|`0045`、`0621`、`0629`、`0630`、`0631`、`0633`、`0634`、`0766`、`1539`、`1595`、`1717`、`2139`、`2151`、`2183`、`2519`、`2659`、`2687`|
|1553|[`mars/boost/mpl/pair.hpp`](../../../mars/boost/mpl/pair.hpp)|模板头：pair|`0831`、`0878`、`0882`、`0889`|`1488`、`1554`、`1717`、`2681`、`2690`|
|1554|[`mars/boost/mpl/pair_view.hpp`](../../../mars/boost/mpl/pair_view.hpp)|模板头：prior_pair_iter|`0797`、`0827`、`0889`、`1442`、`1453`、`1454`、`1489`、`1491`、`1543`、`1548`、`1553`|`1595`|
|1555|[`mars/boost/mpl/placeholders.hpp`](../../../mars/boost/mpl/placeholders.hpp)|模板头：placeholders|`0804`、`0810`、`0850`、`0867`、`0891`、`1497`、`1870`、`1914`|`0048`、`0632`、`0636`、`0801`、`1444`、`1579`、`1716`|
|1556|[`mars/boost/mpl/plus.hpp`](../../../mars/boost/mpl/plus.hpp)|模板头：plus|`0814`|`1607`|
|1557|[`mars/boost/mpl/pop_back_fwd.hpp`](../../../mars/boost/mpl/pop_back_fwd.hpp)|模板头：pop_back_fwd|—|`1610`|
|1558|[`mars/boost/mpl/pop_front_fwd.hpp`](../../../mars/boost/mpl/pop_front_fwd.hpp)|模板头：pop_front_fwd|—|`1512`、`1611`|
|1559|[`mars/boost/mpl/prior.hpp`](../../../mars/boost/mpl/prior.hpp)|模板头：prior|`1548`|`0811`、`1580`、`1607`|
|1560|[`mars/boost/mpl/protect.hpp`](../../../mars/boost/mpl/protect.hpp)|模板头：protect|`0815`、`0830`、`0889`、`0891`|`0859`、`0876`、`1444`、`1566`、`2681`、`2690`|
|1561|[`mars/boost/mpl/push_back.hpp`](../../../mars/boost/mpl/push_back.hpp)|模板头：push_back|`0878`、`0889`、`1425`、`1562`、`1569`|`0759`、`0869`、`1439`|
|1562|[`mars/boost/mpl/push_back_fwd.hpp`](../../../mars/boost/mpl/push_back_fwd.hpp)|模板头：push_back_fwd|—|`1425`、`1523`、`1561`、`1642`|
|1563|[`mars/boost/mpl/push_front.hpp`](../../../mars/boost/mpl/push_front.hpp)|模板头：push_front|`0878`、`0889`、`1426`、`1564`、`1569`|`0868`、`0869`、`1468`、`1704`、`2690`|
|1564|[`mars/boost/mpl/push_front_fwd.hpp`](../../../mars/boost/mpl/push_front_fwd.hpp)|模板头：push_front_fwd|—|`1426`、`1524`、`1563`、`1643`|
|1565|[`mars/boost/mpl/quote.hpp`](../../../mars/boost/mpl/quote.hpp)|模板头：quote_impl<T,false>|`0824`、`0827`、`0848`、`0850`、`0851`、`0866`、`0867`、`1418`、`1497`、`1659`、`1870`、`1914`|`0859`|
|1566|[`mars/boost/mpl/remove_if.hpp`](../../../mars/boost/mpl/remove_if.hpp)|模板头：remove_if_helper|`0801`、`0869`、`1462`、`1465`、`1474`、`1493`、`1560`、`1567`|`0759`|
|1567|[`mars/boost/mpl/reverse_fold.hpp`](../../../mars/boost/mpl/reverse_fold.hpp)|模板头：reverse_fold|`0795`、`0804`、`0889`、`1427`、`1442`|`0868`、`1566`、`1595`|
|1568|[`mars/boost/mpl/same_as.hpp`](../../../mars/boost/mpl/same_as.hpp)|模板头：same_as|`0832`、`0877`、`1549`、`2599`|`1463`、`2690`|
|1569|[`mars/boost/mpl/sequence_tag.hpp`](../../../mars/boost/mpl/sequence_tag.hpp)|模板头：sequence_tag|`0831`、`0851`、`0861`、`0865`、`0871`、`0889`、`1437`、`1570`|`0795`、`0807`、`1442`、`1448`、`1451`、`1456`、`1466`、`1471`、`1476`、`1561`、`1563`、`1588`|
|1570|[`mars/boost/mpl/sequence_tag_fwd.hpp`](../../../mars/boost/mpl/sequence_tag_fwd.hpp)|模板头：sequence_tag_fwd|—|`0818`、`1434`、`1486`、`1569`|

## mars/boost/mpl/set/aux_ · Boost 模板与平台实现 / 模板元编程 / set / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1571|[`mars/boost/mpl/set/aux_/at_impl.hpp`](../../../mars/boost/mpl/set/aux_/at_impl.hpp)|模板头：at_impl< aux::set_tag >|`0808`、`1475`、`1577`、`1585`、`1659`|`1587`|
|1572|[`mars/boost/mpl/set/aux_/begin_end_impl.hpp`](../../../mars/boost/mpl/set/aux_/begin_end_impl.hpp)|模板头：begin_impl< aux::set_tag >|`1443`、`1581`|`1587`|
|1573|[`mars/boost/mpl/set/aux_/clear_impl.hpp`](../../../mars/boost/mpl/set/aux_/clear_impl.hpp)|模板头：clear_impl< aux::set_tag >|`1449`、`1583`、`1585`|`1587`|
|1574|[`mars/boost/mpl/set/aux_/empty_impl.hpp`](../../../mars/boost/mpl/set/aux_/empty_impl.hpp)|模板头：empty_impl< aux::set_tag >|`1457`、`1549`、`1585`|`1587`|
|1575|[`mars/boost/mpl/set/aux_/erase_impl.hpp`](../../../mars/boost/mpl/set/aux_/erase_impl.hpp)|模板头：erase_impl< aux::set_tag >|`1460`、`1576`、`1585`|`1587`|
|1576|[`mars/boost/mpl/set/aux_/erase_key_impl.hpp`](../../../mars/boost/mpl/set/aux_/erase_key_impl.hpp)|模板头：erase_key_impl< aux::set_tag >|`1440`、`1461`、`1462`、`1474`、`1577`、`1580`、`1585`、`2599`|`1575`、`1587`|
|1577|[`mars/boost/mpl/set/aux_/has_key_impl.hpp`](../../../mars/boost/mpl/set/aux_/has_key_impl.hpp)|模板头：has_key_impl< aux::set_tag >|`0847`、`0851`、`0894`、`1431`、`1435`、`1437`、`1446`、`1472`、`1585`|`1571`、`1576`、`1578`、`1587`|
|1578|[`mars/boost/mpl/set/aux_/insert_impl.hpp`](../../../mars/boost/mpl/set/aux_/insert_impl.hpp)|模板头：set_insert_impl|`0886`、`1440`、`1462`、`1474`、`1477`、`1577`、`1580`、`1585`、`2599`|`1587`|
|1579|[`mars/boost/mpl/set/aux_/insert_range_impl.hpp`](../../../mars/boost/mpl/set/aux_/insert_range_impl.hpp)|模板头：insert_range_impl< aux::set_tag >|`1465`、`1476`、`1478`、`1555`、`1585`|`1587`|
|1580|[`mars/boost/mpl/set/aux_/item.hpp`](../../../mars/boost/mpl/set/aux_/item.hpp)|模板头：s_item|`0823`、`1435`、`1540`、`1547`、`1559`、`1583`、`1659`|`1576`、`1578`、`1587`|
|1581|[`mars/boost/mpl/set/aux_/iterator.hpp`](../../../mars/boost/mpl/set/aux_/iterator.hpp)|模板头：s_iter_get|`0827`、`1462`、`1471`、`1474`、`1475`、`1491`、`1547`、`1583`|`1572`、`1587`|
|1582|[`mars/boost/mpl/set/aux_/key_type_impl.hpp`](../../../mars/boost/mpl/set/aux_/key_type_impl.hpp)|模板头：key_type_impl< aux::set_tag >|`1492`、`1585`|`1587`|
|1583|[`mars/boost/mpl/set/aux_/set0.hpp`](../../../mars/boost/mpl/set/aux_/set0.hpp)|模板头：set0|`0843`、`0886`、`0894`、`1437`、`1540`、`1585`、`1659`、`1870`|`1573`、`1580`、`1581`、`1587`|
|1584|[`mars/boost/mpl/set/aux_/size_impl.hpp`](../../../mars/boost/mpl/set/aux_/size_impl.hpp)|模板头：size_impl< aux::set_tag >|`1585`、`1589`|`1587`|
|1585|[`mars/boost/mpl/set/aux_/tag.hpp`](../../../mars/boost/mpl/set/aux_/tag.hpp)|模板头：tag|—|`1571`、`1573`、`1574`、`1575`、`1576`、`1577`、`1578`、`1579`、`1582`、`1583`、`1584`、`1586`、`1587`|
|1586|[`mars/boost/mpl/set/aux_/value_type_impl.hpp`](../../../mars/boost/mpl/set/aux_/value_type_impl.hpp)|模板头：value_type_impl< aux::set_tag >|`1585`、`1596`|`1587`|

## mars/boost/mpl/set · Boost 模板与平台实现 / 模板元编程 / set

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1587|[`mars/boost/mpl/set/set0.hpp`](../../../mars/boost/mpl/set/set0.hpp)|模板头：set0|`1571`、`1572`、`1573`、`1574`、`1575`、`1576`、`1577`、`1578`、`1579`、`1580`、`1581`、`1582`、`1583`、`1584`、`1585`、`1586`|`1704`|

## mars/boost/mpl · Boost 模板与平台实现 / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1588|[`mars/boost/mpl/size.hpp`](../../../mars/boost/mpl/size.hpp)|模板头：size|`0878`、`0882`、`0889`、`1430`、`1569`、`1589`|`0759`、`2672`|
|1589|[`mars/boost/mpl/size_fwd.hpp`](../../../mars/boost/mpl/size_fwd.hpp)|模板头：size_fwd|—|`1430`、`1525`、`1584`、`1588`、`1644`|
|1590|[`mars/boost/mpl/size_t.hpp`](../../../mars/boost/mpl/size_t.hpp)|模板头：size_t|`0870`、`1591`|`1592`、`2243`、`2622`、`2642`、`2690`|
|1591|[`mars/boost/mpl/size_t_fwd.hpp`](../../../mars/boost/mpl/size_t_fwd.hpp)|模板头：size_t_fwd|`cstddef`、`0187`、`0810`|`1590`|
|1592|[`mars/boost/mpl/sizeof.hpp`](../../../mars/boost/mpl/sizeof.hpp)|模板头：sizeof|`0878`、`0889`、`1590`|`2690`|
|1593|[`mars/boost/mpl/tag.hpp`](../../../mars/boost/mpl/tag.hpp)|模板头：tag_impl|`0831`、`0865`、`1462`、`1659`|`0797`、`0893`、`1454`|
|1594|[`mars/boost/mpl/times.hpp`](../../../mars/boost/mpl/times.hpp)|模板头：times|`0814`|`1545`|
|1595|[`mars/boost/mpl/transform.hpp`](../../../mars/boost/mpl/transform.hpp)|模板头：transform1_impl|`0869`、`0886`、`1444`、`1462`、`1465`、`1486`、`1493`、`1549`、`1552`、`1554`、`1567`|`2147`、`2690`|
|1596|[`mars/boost/mpl/value_type_fwd.hpp`](../../../mars/boost/mpl/value_type_fwd.hpp)|模板头：value_type_fwd|—|`1586`|
|1597|[`mars/boost/mpl/vector.hpp`](../../../mars/boost/mpl/vector.hpp)|模板头：vector|`0846`、`0850`、`0867`、`0886`、`1429`、`1500`、`1870`、`1913`、`2014`|`0759`、`2146`|

## mars/boost/mpl/vector/aux_ · Boost 模板与平台实现 / 模板元编程 / vector / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1598|[`mars/boost/mpl/vector/aux_/O1_size.hpp`](../../../mars/boost/mpl/vector/aux_/O1_size.hpp)|模板头：O1_size_impl< aux::vector_tag >|`0796`、`0827`、`0849`、`1540`、`1544`、`1645`|`1644`、`1647`|
|1599|[`mars/boost/mpl/vector/aux_/at.hpp`](../../../mars/boost/mpl/vector/aux_/at.hpp)|模板头：v_at_impl|`0808`、`0827`、`0849`、`0891`、`1435`、`1436`、`1540`、`1645`、`1659`|`1600`、`1604`、`1607`、`1647`|
|1600|[`mars/boost/mpl/vector/aux_/back.hpp`](../../../mars/boost/mpl/vector/aux_/back.hpp)|模板头：back_impl< aux::vector_tag >|`0827`、`0849`、`1438`、`1548`、`1599`、`1645`|`1647`|
|1601|[`mars/boost/mpl/vector/aux_/begin_end.hpp`](../../../mars/boost/mpl/vector/aux_/begin_end.hpp)|模板头：begin_impl< aux::vector_tag >|`0849`、`1443`、`1607`、`1645`|`1647`|
|1602|[`mars/boost/mpl/vector/aux_/clear.hpp`](../../../mars/boost/mpl/vector/aux_/clear.hpp)|模板头：clear_impl< aux::vector_tag >|`0827`、`0849`、`1449`、`1645`、`1646`|`1647`|
|1603|[`mars/boost/mpl/vector/aux_/empty.hpp`](../../../mars/boost/mpl/vector/aux_/empty.hpp)|模板头：empty_impl< aux::vector_tag >|`0827`、`0849`、`1446`、`1457`、`1645`、`2599`|`1647`|
|1604|[`mars/boost/mpl/vector/aux_/front.hpp`](../../../mars/boost/mpl/vector/aux_/front.hpp)|模板头：front_impl< aux::vector_tag >|`0827`、`0849`、`0891`、`1467`、`1599`、`1645`|`1647`|
|1605|[`mars/boost/mpl/vector/aux_/include_preprocessed.hpp`](../../../mars/boost/mpl/vector/aux_/include_preprocessed.hpp)|模板头：include_preprocessed|`0827`、`0846`、`0849`、`0851`、`1870`、`2014`|`1649`、`1650`、`1651`、`1652`、`1653`、`1654`、`1655`、`1656`、`1657`、`1658`|
|1606|[`mars/boost/mpl/vector/aux_/item.hpp`](../../../mars/boost/mpl/vector/aux_/item.hpp)|模板头：v_item|`0827`、`0849`、`1435`、`1540`、`1548`、`1659`|`1610`、`1611`、`1642`、`1643`、`1647`|
|1607|[`mars/boost/mpl/vector/aux_/iterator.hpp`](../../../mars/boost/mpl/vector/aux_/iterator.hpp)|模板头：v_iter|`0798`、`0827`、`0851`、`0891`、`1436`、`1455`、`1491`、`1544`、`1547`、`1556`、`1559`、`1599`|`1601`、`1646`、`1647`|
|1608|[`mars/boost/mpl/vector/aux_/numbered.hpp`](../../../mars/boost/mpl/vector/aux_/numbered.hpp)|模板头：push_front_impl< aux::vector_tag<BOOST_PP_DEC(i_)> >|`1870`、`1871`、`1887`、`1897`、`1899`、`1965`|—|
|1609|[`mars/boost/mpl/vector/aux_/numbered_c.hpp`](../../../mars/boost/mpl/vector/aux_/numbered_c.hpp)|模板头：numbered_c|`1870`、`1871`、`1887`、`1897`、`1899`、`1965`|—|
|1610|[`mars/boost/mpl/vector/aux_/pop_back.hpp`](../../../mars/boost/mpl/vector/aux_/pop_back.hpp)|模板头：pop_back_impl< aux::vector_tag >|`0849`、`1557`、`1606`、`1645`|`1647`|
|1611|[`mars/boost/mpl/vector/aux_/pop_front.hpp`](../../../mars/boost/mpl/vector/aux_/pop_front.hpp)|模板头：pop_front_impl< aux::vector_tag >|`0849`、`1558`、`1606`、`1645`|`1647`|

## mars/boost/mpl/vector/aux_/preprocessed/no_ctps · Boost 模板与平台实现 / 模板元编程 / vector / aux_ / preprocessed / no_ctps

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1612|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector10.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector10.hpp)|模板头：v_at_impl<0>|—|—|
|1613|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector10_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector10_c.hpp)|模板头：vector1_c|—|—|
|1614|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector20.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector20.hpp)|模板头：vector11|—|—|
|1615|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector20_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector20_c.hpp)|模板头：vector11_c|—|—|
|1616|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector30.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector30.hpp)|模板头：vector21|—|—|
|1617|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector30_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector30_c.hpp)|模板头：vector21_c|—|—|
|1618|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector40.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector40.hpp)|模板头：vector31|—|—|
|1619|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector40_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector40_c.hpp)|模板头：vector31_c|—|—|
|1620|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector50.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector50.hpp)|模板头：vector41|—|—|
|1621|[`mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector50_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/no_ctps/vector50_c.hpp)|模板头：vector41_c|—|—|

## mars/boost/mpl/vector/aux_/preprocessed/plain · Boost 模板与平台实现 / 模板元编程 / vector / aux_ / preprocessed / plain

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1622|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector10.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector10.hpp)|模板头：v_at< V,0 >|—|—|
|1623|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector10_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector10_c.hpp)|模板头：vector1_c|—|—|
|1624|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector20.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector20.hpp)|模板头：vector11|—|—|
|1625|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector20_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector20_c.hpp)|模板头：vector11_c|—|—|
|1626|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector30.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector30.hpp)|模板头：vector21|—|—|
|1627|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector30_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector30_c.hpp)|模板头：vector21_c|—|—|
|1628|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector40.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector40.hpp)|模板头：vector31|—|—|
|1629|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector40_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector40_c.hpp)|模板头：vector31_c|—|—|
|1630|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector50.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector50.hpp)|模板头：vector41|—|—|
|1631|[`mars/boost/mpl/vector/aux_/preprocessed/plain/vector50_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/plain/vector50_c.hpp)|模板头：vector41_c|—|—|

## mars/boost/mpl/vector/aux_/preprocessed/typeof_based · Boost 模板与平台实现 / 模板元编程 / vector / aux_ / preprocessed / typeof_based

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1632|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector10.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector10.hpp)|模板头：vector1|—|—|
|1633|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector10_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector10_c.hpp)|模板头：vector1_c|—|—|
|1634|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector20.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector20.hpp)|模板头：vector11|—|—|
|1635|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector20_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector20_c.hpp)|模板头：vector11_c|—|—|
|1636|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector30.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector30.hpp)|模板头：vector21|—|—|
|1637|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector30_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector30_c.hpp)|模板头：vector21_c|—|—|
|1638|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector40.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector40.hpp)|模板头：vector31|—|—|
|1639|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector40_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector40_c.hpp)|模板头：vector31_c|—|—|
|1640|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector50.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector50.hpp)|模板头：vector41|—|—|
|1641|[`mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector50_c.hpp`](../../../mars/boost/mpl/vector/aux_/preprocessed/typeof_based/vector50_c.hpp)|模板头：vector41_c|—|—|

## mars/boost/mpl/vector/aux_ · Boost 模板与平台实现 / 模板元编程 / vector / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1642|[`mars/boost/mpl/vector/aux_/push_back.hpp`](../../../mars/boost/mpl/vector/aux_/push_back.hpp)|模板头：push_back_impl< aux::vector_tag >|`0849`、`1562`、`1606`、`1645`|`1647`|
|1643|[`mars/boost/mpl/vector/aux_/push_front.hpp`](../../../mars/boost/mpl/vector/aux_/push_front.hpp)|模板头：push_front_impl< aux::vector_tag >|`0849`、`1564`、`1606`、`1645`|`1647`|
|1644|[`mars/boost/mpl/vector/aux_/size.hpp`](../../../mars/boost/mpl/vector/aux_/size.hpp)|模板头：size_impl< aux::vector_tag >|`0827`、`0849`、`1589`、`1598`、`1645`|`1647`|
|1645|[`mars/boost/mpl/vector/aux_/tag.hpp`](../../../mars/boost/mpl/vector/aux_/tag.hpp)|模板头：tag|`0849`、`0891`|`1598`、`1599`、`1600`、`1601`、`1602`、`1603`、`1604`、`1610`、`1611`、`1642`、`1643`、`1644`、`1646`、`1647`|
|1646|[`mars/boost/mpl/vector/aux_/vector0.hpp`](../../../mars/boost/mpl/vector/aux_/vector0.hpp)|模板头：vector0<na>|`0849`、`0886`、`1435`、`1540`、`1607`、`1645`、`1659`|`1602`、`1647`|

## mars/boost/mpl/vector · Boost 模板与平台实现 / 模板元编程 / vector

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1647|[`mars/boost/mpl/vector/vector0.hpp`](../../../mars/boost/mpl/vector/vector0.hpp)|模板头：vector0|`1598`、`1599`、`1600`、`1601`、`1602`、`1603`、`1604`、`1606`、`1607`、`1610`、`1611`、`1642`、`1643`、`1644`、`1645`、`1646`|`1648`、`1649`|
|1648|[`mars/boost/mpl/vector/vector0_c.hpp`](../../../mars/boost/mpl/vector/vector0_c.hpp)|模板头：vector0_c|`1482`、`1647`|`1650`|
|1649|[`mars/boost/mpl/vector/vector10.hpp`](../../../mars/boost/mpl/vector/vector10.hpp)|模板头：vector10|`0827`、`0849`、`0850`、`1605`、`1647`、`1914`|`1650`、`1651`|
|1650|[`mars/boost/mpl/vector/vector10_c.hpp`](../../../mars/boost/mpl/vector/vector10_c.hpp)|模板头：vector10_c|`0827`、`0849`、`0850`、`1605`、`1648`、`1649`、`1914`|`1652`|
|1651|[`mars/boost/mpl/vector/vector20.hpp`](../../../mars/boost/mpl/vector/vector20.hpp)|模板头：vector20|`0827`、`0849`、`0850`、`1605`、`1649`、`1914`|`1652`、`1653`|
|1652|[`mars/boost/mpl/vector/vector20_c.hpp`](../../../mars/boost/mpl/vector/vector20_c.hpp)|模板头：vector20_c|`0827`、`0849`、`0850`、`1605`、`1650`、`1651`、`1914`|`1654`|
|1653|[`mars/boost/mpl/vector/vector30.hpp`](../../../mars/boost/mpl/vector/vector30.hpp)|模板头：vector30|`0827`、`0849`、`0850`、`1605`、`1651`、`1914`|`1654`、`1655`|
|1654|[`mars/boost/mpl/vector/vector30_c.hpp`](../../../mars/boost/mpl/vector/vector30_c.hpp)|模板头：vector30_c|`0187`、`0827`、`0849`、`0850`、`1605`、`1652`、`1653`、`1914`|`1656`|
|1655|[`mars/boost/mpl/vector/vector40.hpp`](../../../mars/boost/mpl/vector/vector40.hpp)|模板头：vector40|`0827`、`0849`、`0850`、`1605`、`1653`、`1914`|`1656`、`1657`|
|1656|[`mars/boost/mpl/vector/vector40_c.hpp`](../../../mars/boost/mpl/vector/vector40_c.hpp)|模板头：vector40_c|`0827`、`0849`、`0850`、`1605`、`1654`、`1655`、`1914`|`1658`|
|1657|[`mars/boost/mpl/vector/vector50.hpp`](../../../mars/boost/mpl/vector/vector50.hpp)|模板头：vector50|`0827`、`0849`、`0850`、`1605`、`1655`、`1914`|`1658`|
|1658|[`mars/boost/mpl/vector/vector50_c.hpp`](../../../mars/boost/mpl/vector/vector50_c.hpp)|模板头：vector50_c|`0827`、`0849`、`0850`、`1605`、`1656`、`1657`、`1914`|—|

## mars/boost/mpl · Boost 模板与平台实现 / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1659|[`mars/boost/mpl/void.hpp`](../../../mars/boost/mpl/void.hpp)|模板头：is_void_|`0840`、`0851`、`0889`、`1446`、`1660`|`0042`、`0457`、`0584`、`0591`、`0818`、`0877`、`1434`、`1486`、`1565`、`1571`、`1580`、`1583`、`1593`、`1599`、`1606`、`1646`|
|1660|[`mars/boost/mpl/void_fwd.hpp`](../../../mars/boost/mpl/void_fwd.hpp)|模板头：void_fwd|`0810`|`1494`、`1659`|

## mars/boost/multi_index/detail · Boost 模板与平台实现 / multi_index / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1661|[`mars/boost/multi_index/detail/scope_guard.hpp`](../../../mars/boost/multi_index/detail/scope_guard.hpp)|模板头：scope_guard_impl_base|`0456`、`1475`|`2224`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1662|[`mars/boost/next_prior.hpp`](../../../mars/boost/next_prior.hpp)|模板头：next_impl2|`iterator`、`0800`、`2552`、`2553`、`2557`、`2558`、`2567`、`2588`、`2604`、`2607`|`0637`、`2044`、`2063`、`2161`、`2162`、`2432`、`2439`、`2649`|
|1663|[`mars/boost/non_type.hpp`](../../../mars/boost/non_type.hpp)|模板头：non_type|—|`0765`|
|1664|[`mars/boost/noncopyable.hpp`](../../../mars/boost/noncopyable.hpp)|模板头：noncopyable|`0337`|`0642`、`0647`、`2140`、`2221`、`2241`、`2254`、`2255`、`2343`、`2579`、`2649`|
|1665|[`mars/boost/none.hpp`](../../../mars/boost/none.hpp)|模板头：none_instance|`1666`|`1691`|
|1666|[`mars/boost/none_t.hpp`](../../../mars/boost/none_t.hpp)|模板头：none_helper|—|`1665`|

## mars/boost/numeric/conversion · Boost 模板与平台实现 / numeric / conversion

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1667|[`mars/boost/numeric/conversion/bounds.hpp`](../../../mars/boost/numeric/conversion/bounds.hpp)|模板头：bounds|`1672`|`1674`|
|1668|[`mars/boost/numeric/conversion/cast.hpp`](../../../mars/boost/numeric/conversion/cast.hpp)|模板头：numeric_cast|`0476`、`1670`、`1679`、`1685`、`2513`|`0643`|
|1669|[`mars/boost/numeric/conversion/conversion_traits.hpp`](../../../mars/boost/numeric/conversion/conversion_traits.hpp)|模板头：conversion_traits|`0187`、`0476`、`1673`|`1670`|
|1670|[`mars/boost/numeric/conversion/converter.hpp`](../../../mars/boost/numeric/conversion/converter.hpp)|模板头：converter|`1669`、`1671`、`1674`|`1668`|
|1671|[`mars/boost/numeric/conversion/converter_policies.hpp`](../../../mars/boost/numeric/conversion/converter_policies.hpp)|模板头：Trunc|`functional`、`0219`、`1475`、`1482`、`2507`、`2570`、`typeinfo`|`1670`、`1679`、`1685`|

## mars/boost/numeric/conversion/detail · Boost 模板与平台实现 / numeric / conversion / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1672|[`mars/boost/numeric/conversion/detail/bounds.hpp`](../../../mars/boost/numeric/conversion/detail/bounds.hpp)|模板头：Integral|`0187`、`0756`、`1475`|`1667`|
|1673|[`mars/boost/numeric/conversion/detail/conversion_traits.hpp`](../../../mars/boost/numeric/conversion/detail/conversion_traits.hpp)|模板头：non_trivial_traits_impl|`1675`、`1676`、`1677`、`1682`、`1683`、`2570`、`2599`、`2612`|`1669`、`1674`|
|1674|[`mars/boost/numeric/conversion/detail/converter.hpp`](../../../mars/boost/numeric/conversion/detail/converter.hpp)|模板头：for_round_style|`functional`、`1482`、`1667`、`1673`、`1677`、`2599`|`1670`|
|1675|[`mars/boost/numeric/conversion/detail/int_float_mixture.hpp`](../../../mars/boost/numeric/conversion/detail/int_float_mixture.hpp)|模板头：get_int_float_mixture|`0187`、`0756`、`1482`、`1677`、`1684`|`1673`、`1676`|
|1676|[`mars/boost/numeric/conversion/detail/is_subranged.hpp`](../../../mars/boost/numeric/conversion/detail/is_subranged.hpp)|模板头：subranged_Sig2Unsig|`0187`、`0756`、`1459`、`1480`、`1495`、`1545`、`1675`、`1677`、`1682`、`1683`、`2599`|`1673`|
|1677|[`mars/boost/numeric/conversion/detail/meta.hpp`](../../../mars/boost/numeric/conversion/detail/meta.hpp)|模板头：equal_to|`0800`、`1446`、`1459`、`1462`、`1474`、`1475`、`1549`、`2612`|`1673`、`1674`、`1675`、`1676`、`1682`、`1683`|
|1678|[`mars/boost/numeric/conversion/detail/numeric_cast_traits.hpp`](../../../mars/boost/numeric/conversion/detail/numeric_cast_traits.hpp)|模板头：numeric_cast_traits < BOOST_PP_SEQ_ELEM(BOOST_NUMERIC_CONVERSION_A, BOOST_NUMERIC_CONVERSION_SEQ_A()|`1680`、`1681`、`1941`、`1992`、`2002`|`1685`|
|1679|[`mars/boost/numeric/conversion/detail/old_numeric_cast.hpp`](../../../mars/boost/numeric/conversion/detail/old_numeric_cast.hpp)|模板头：signed_numeric_limits|`cassert`、`0187`、`0756`、`1671`、`2513`、`typeinfo`|`1668`|

## mars/boost/numeric/conversion/detail/preprocessed · Boost 模板与平台实现 / numeric / conversion / 内部实现 / preprocessed

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1680|[`mars/boost/numeric/conversion/detail/preprocessed/numeric_cast_traits_common.hpp`](../../../mars/boost/numeric/conversion/detail/preprocessed/numeric_cast_traits_common.hpp)|模板头：numeric_cast_traits < char , char >|—|`1678`|
|1681|[`mars/boost/numeric/conversion/detail/preprocessed/numeric_cast_traits_long_long.hpp`](../../../mars/boost/numeric/conversion/detail/preprocessed/numeric_cast_traits_long_long.hpp)|模板头：numeric_cast_traits < char , mars_boost::long_long_type >|—|`1678`|

## mars/boost/numeric/conversion/detail · Boost 模板与平台实现 / numeric / conversion / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1682|[`mars/boost/numeric/conversion/detail/sign_mixture.hpp`](../../../mars/boost/numeric/conversion/detail/sign_mixture.hpp)|模板头：get_sign_mixture|`0187`、`0756`、`1482`、`1677`、`1686`|`1673`、`1676`|
|1683|[`mars/boost/numeric/conversion/detail/udt_builtin_mixture.hpp`](../../../mars/boost/numeric/conversion/detail/udt_builtin_mixture.hpp)|模板头：for_udt_builtin_mixture|`1482`、`1677`、`1687`、`2570`|`1673`、`1676`|

## mars/boost/numeric/conversion · Boost 模板与平台实现 / numeric / conversion

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1684|[`mars/boost/numeric/conversion/int_float_mixture_enum.hpp`](../../../mars/boost/numeric/conversion/int_float_mixture_enum.hpp)|模板头：int_float_mixture_enum|—|`1675`|
|1685|[`mars/boost/numeric/conversion/numeric_cast_traits.hpp`](../../../mars/boost/numeric/conversion/numeric_cast_traits.hpp)|模板头：numeric_cast_traits|`0378`、`1671`、`1678`|`1668`|
|1686|[`mars/boost/numeric/conversion/sign_mixture_enum.hpp`](../../../mars/boost/numeric/conversion/sign_mixture_enum.hpp)|模板头：sign_mixture_enum|—|`1682`|
|1687|[`mars/boost/numeric/conversion/udt_builtin_mixture_enum.hpp`](../../../mars/boost/numeric/conversion/udt_builtin_mixture_enum.hpp)|模板头：udt_builtin_mixture_enum|—|`1683`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1688|[`mars/boost/operators.hpp`](../../../mars/boost/operators.hpp)|模板头：empty_base|`cstddef`、`iterator`、`0187`、`0476`|`0173`、`0384`、`0387`、`0422`、`0432`、`0435`、`2214`|
|1689|[`mars/boost/optional.hpp`](../../../mars/boost/optional.hpp)|模板头：optional|`1691`|`2237`、`2238`、`2246`、`2248`、`2432`|

## mars/boost/optional · Boost 模板与平台实现 / optional

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1690|[`mars/boost/optional/bad_optional_access.hpp`](../../../mars/boost/optional/bad_optional_access.hpp)|模板头：bad_optional_access|`stdexcept`、`string`|`1691`|
|1691|[`mars/boost/optional/optional.hpp`](../../../mars/boost/optional/optional.hpp)|模板头：aligned_storage|`iosfwd`、`0086`、`0187`、`0329`、`0332`、`0333`、`0340`、`0457`、`0793`、`1446`、`1475`、`1549`、`1665`、`1690`、`1692`、`2337`、`2507`、`2513`、`2529`、`2536`、`2555`、`2574`、`2589`、`2592`、`2593`、`2597`、`2598`、`2599`、`2611`、`2615`、`2618`、`2653`、`new`|`1689`、`2053`、`2054`、`2152`|
|1692|[`mars/boost/optional/optional_fwd.hpp`](../../../mars/boost/optional/optional_fwd.hpp)|模板头：optional_fwd|—|`1691`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1693|[`mars/boost/parameter.hpp`](../../../mars/boost/parameter.hpp)|模板头：parameter|`1711`、`1713`、`1714`、`1715`、`1716`、`1717`、`1718`、`1719`|`2256`|

## mars/boost/parameter/aux_ · Boost 模板与平台实现 / parameter / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1694|[`mars/boost/parameter/aux_/arg_list.hpp`](../../../mars/boost/parameter/aux_/arg_list.hpp)|模板头：empty_arg_list|`0801`、`0806`、`1441`、`1458`、`1491`、`1696`、`1697`、`1699`、`1703`、`1709`、`1710`、`1712`、`1905`、`1975`、`1976`、`2525`、`2599`|`1706`、`1717`|
|1695|[`mars/boost/parameter/aux_/cast.hpp`](../../../mars/boost/parameter/aux_/cast.hpp)|模板头：use_default_tag|`0476`、`2525`、`2611`|`1718`|
|1696|[`mars/boost/parameter/aux_/default.hpp`](../../../mars/boost/parameter/aux_/default.hpp)|模板头：default_|`0476`|`1694`、`1713`、`1717`|
|1697|[`mars/boost/parameter/aux_/is_maybe.hpp`](../../../mars/boost/parameter/aux_/is_maybe.hpp)|模板头：maybe_base|`2573`|`1694`|
|1698|[`mars/boost/parameter/aux_/overloads.hpp`](../../../mars/boost/parameter/aux_/overloads.hpp)|模板头：const|—|—|
|1699|[`mars/boost/parameter/aux_/parameter_requirements.hpp`](../../../mars/boost/parameter/aux_/parameter_requirements.hpp)|模板头：parameter_requirements|—|`1694`|
|1700|[`mars/boost/parameter/aux_/parenthesized_type.hpp`](../../../mars/boost/parameter/aux_/parenthesized_type.hpp)|模板头：unaryfunptr_arg_type<void(*)(Arg)>|`0187`、`0476`|`1718`|

## mars/boost/parameter/aux_/preprocessor · Boost 模板与平台实现 / parameter / aux_ / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1701|[`mars/boost/parameter/aux_/preprocessor/flatten.hpp`](../../../mars/boost/parameter/aux_/preprocessor/flatten.hpp)|模板头：flatten|`1702`、`1866`、`1870`、`1911`、`1982`、`1988`、`1996`、`1997`、`2017`、`2018`|`1718`|
|1702|[`mars/boost/parameter/aux_/preprocessor/for_each.hpp`](../../../mars/boost/parameter/aux_/preprocessor/for_each.hpp)|模板头：for_each|`1863`、`1870`、`1894`、`1907`、`1910`、`1959`、`1962`、`1965`、`1968`、`2016`|`1701`|

## mars/boost/parameter/aux_ · Boost 模板与平台实现 / parameter / aux_

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1703|[`mars/boost/parameter/aux_/result_of0.hpp`](../../../mars/boost/parameter/aux_/result_of0.hpp)|模板头：result_of0|`2659`|`1694`、`1706`、`1711`、`1719`|
|1704|[`mars/boost/parameter/aux_/set.hpp`](../../../mars/boost/parameter/aux_/set.hpp)|模板头：insert_|`0476`、`1458`、`1463`、`1471`、`1476`、`1501`、`1549`、`1563`、`1587`|`1717`|
|1705|[`mars/boost/parameter/aux_/tag.hpp`](../../../mars/boost/parameter/aux_/tag.hpp)|模板头：tag|`1706`、`1708`|`1713`、`1717`|
|1706|[`mars/boost/parameter/aux_/tagged_argument.hpp`](../../../mars/boost/parameter/aux_/tagged_argument.hpp)|模板头：tagged_argument_base|`0800`、`0803`、`1475`、`1549`、`1694`、`1703`、`1709`、`2578`、`2597`、`2599`|`1705`、`1717`|
|1707|[`mars/boost/parameter/aux_/template_keyword.hpp`](../../../mars/boost/parameter/aux_/template_keyword.hpp)|模板头：template_keyword_tag|`0800`、`1549`、`2578`、`2597`|`1717`|
|1708|[`mars/boost/parameter/aux_/unwrap_cv_reference.hpp`](../../../mars/boost/parameter/aux_/unwrap_cv_reference.hpp)|模板头：is_cv_reference_wrapper|`1446`、`1462`、`1474`、`1710`|`1705`、`1713`、`1717`|
|1709|[`mars/boost/parameter/aux_/void.hpp`](../../../mars/boost/parameter/aux_/void.hpp)|模板头：void_|—|`1694`、`1706`、`1711`、`1715`、`1717`、`1719`|
|1710|[`mars/boost/parameter/aux_/yesno.hpp`](../../../mars/boost/parameter/aux_/yesno.hpp)|模板头：yesno|`1446`|`1694`、`1708`、`1717`|

## mars/boost/parameter · Boost 模板与平台实现 / parameter

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1711|[`mars/boost/parameter/binding.hpp`](../../../mars/boost/parameter/binding.hpp)|模板头：binding0|`0800`、`0801`、`0806`、`1703`、`1709`、`2599`|`1693`、`1718`|
|1712|[`mars/boost/parameter/config.hpp`](../../../mars/boost/parameter/config.hpp)|模板头：config|—|`1694`、`1715`、`1717`|
|1713|[`mars/boost/parameter/keyword.hpp`](../../../mars/boost/parameter/keyword.hpp)|模板头：keyword|`1696`、`1705`、`1708`|`1693`、`1716`|
|1714|[`mars/boost/parameter/macros.hpp`](../../../mars/boost/parameter/macros.hpp)|模板头：macros|`0476`、`1863`、`1870`、`1881`、`1957`、`1962`、`1975`、`1976`、`1987`、`2017`|`1693`|
|1715|[`mars/boost/parameter/match.hpp`](../../../mars/boost/parameter/match.hpp)|模板头：match|`0476`、`1709`、`1712`、`1866`、`1905`、`1984`、`1993`|`1693`、`1718`|
|1716|[`mars/boost/parameter/name.hpp`](../../../mars/boost/parameter/name.hpp)|模板头：name_tag_base|`0476`、`1493`、`1555`、`1713`、`1719`、`1870`、`1884`、`1891`、`1894`、`2014`、`2016`、`2017`、`2656`|`1693`|
|1717|[`mars/boost/parameter/parameters.hpp`](../../../mars/boost/parameter/parameters.hpp)|模板头：unmatched_argument|`0452`、`0799`、`0800`、`0801`、`1462`、`1474`、`1475`、`1493`、`1549`、`1552`、`1553`、`1694`、`1696`、`1704`、`1705`、`1706`、`1707`、`1708`、`1709`、`1710`、`1712`、`1866`、`1870`、`1905`、`1941`、`1974`、`1975`、`1976`、`1979`、`1981`、`1984`、`1986`、`1992`、`2576`、`2599`、`2615`|`1693`、`1718`|
|1718|[`mars/boost/parameter/preprocessor.hpp`](../../../mars/boost/parameter/preprocessor.hpp)|模板头：unwrap_predicate<void*>|`0799`、`0803`、`1695`、`1700`、`1701`、`1711`、`1715`、`1717`、`1872`、`1881`、`1883`、`1884`、`1892`、`1975`、`1976`、`1982`、`1987`、`1993`、`1994`、`1995`、`1997`、`1998`、`1999`、`2002`、`2016`、`2017`|`1693`|
|1719|[`mars/boost/parameter/value_type.hpp`](../../../mars/boost/parameter/value_type.hpp)|模板头：value_type0|`0800`、`0801`、`0806`、`1703`、`1709`、`2599`|`1693`、`1716`|

## mars/boost/pending · Boost 模板与平台实现 / pending

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1720|[`mars/boost/pending/integer_log2.hpp`](../../../mars/boost/pending/integer_log2.hpp)|模板头：integer_log2|`0535`|`2029`|

## mars/boost/pool/detail · Boost 模板与平台实现 / pool / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1721|[`mars/boost/pool/detail/for.m4`](../../../mars/boost/pool/detail/for.m4)|工程文件：for|—|—|
|1722|[`mars/boost/pool/detail/guard.hpp`](../../../mars/boost/pool/detail/guard.hpp)|模板头：guard|—|—|
|1723|[`mars/boost/pool/detail/pool_construct.bat`](../../../mars/boost/pool/detail/pool_construct.bat)|批处理：pool_construct|—|—|
|1724|[`mars/boost/pool/detail/pool_construct.ipp`](../../../mars/boost/pool/detail/pool_construct.ipp)|内联实现：construct(T0 & a0)|—|—|
|1725|[`mars/boost/pool/detail/pool_construct.m4`](../../../mars/boost/pool/detail/pool_construct.m4)|工程文件：pool_construct|—|—|
|1726|[`mars/boost/pool/detail/pool_construct.sh`](../../../mars/boost/pool/detail/pool_construct.sh)|Shell 脚本：pool_construct|—|—|
|1727|[`mars/boost/pool/detail/pool_construct_simple.bat`](../../../mars/boost/pool/detail/pool_construct_simple.bat)|批处理：pool_construct_simple|—|—|
|1728|[`mars/boost/pool/detail/pool_construct_simple.ipp`](../../../mars/boost/pool/detail/pool_construct_simple.ipp)|内联实现：construct(const T0 & a0)|—|—|
|1729|[`mars/boost/pool/detail/pool_construct_simple.m4`](../../../mars/boost/pool/detail/pool_construct_simple.m4)|工程文件：pool_construct_simple|—|—|
|1730|[`mars/boost/pool/detail/pool_construct_simple.sh`](../../../mars/boost/pool/detail/pool_construct_simple.sh)|Shell 脚本：pool_construct_simple|—|—|

## mars/boost/pool · Boost 模板与平台实现 / pool

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1731|[`mars/boost/pool/simple_segregated_storage.hpp`](../../../mars/boost/pool/simple_segregated_storage.hpp)|模板头：simple_segregated_storage|`boost/pool/poolfwd.hpp`、`functional`|—|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1732|[`mars/boost/predef.h`](../../../mars/boost/predef.h)|头文件：predef|`1733`、`1753`、`1790`、`1800`、`1804`、`1824`、`1848`、`1850`、`1856`|`0156`、`0765`、`2282`、`2322`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1733|[`mars/boost/predef/architecture.h`](../../../mars/boost/predef/architecture.h)|头文件：architecture|`1734`、`1735`、`1736`、`1737`、`1738`、`1739`、`1740`、`1741`、`1742`、`1743`、`1744`、`1745`、`1746`、`1747`、`1748`、`1749`、`1752`|`1732`、`1849`|

## mars/boost/predef/architecture · Boost 模板与平台实现 / 平台预定义 / architecture

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1734|[`mars/boost/predef/architecture/alpha.h`](../../../mars/boost/predef/architecture/alpha.h)|头文件：alpha|`1789`、`1823`、`1857`|`1733`|
|1735|[`mars/boost/predef/architecture/arm.h`](../../../mars/boost/predef/architecture/arm.h)|头文件：arm|`1789`、`1823`、`1857`|`1733`|
|1736|[`mars/boost/predef/architecture/blackfin.h`](../../../mars/boost/predef/architecture/blackfin.h)|头文件：blackfin|`1789`、`1823`、`1857`|`1733`|
|1737|[`mars/boost/predef/architecture/convex.h`](../../../mars/boost/predef/architecture/convex.h)|头文件：convex|`1789`、`1823`、`1857`|`1733`|
|1738|[`mars/boost/predef/architecture/ia64.h`](../../../mars/boost/predef/architecture/ia64.h)|头文件：ia64|`1789`、`1823`、`1857`|`1733`|
|1739|[`mars/boost/predef/architecture/m68k.h`](../../../mars/boost/predef/architecture/m68k.h)|头文件：m68k|`1789`、`1823`、`1857`|`1733`|
|1740|[`mars/boost/predef/architecture/mips.h`](../../../mars/boost/predef/architecture/mips.h)|头文件：mips|`1789`、`1823`、`1857`|`1733`|
|1741|[`mars/boost/predef/architecture/parisc.h`](../../../mars/boost/predef/architecture/parisc.h)|头文件：parisc|`1789`、`1823`、`1857`|`1733`|
|1742|[`mars/boost/predef/architecture/ppc.h`](../../../mars/boost/predef/architecture/ppc.h)|头文件：ppc|`1789`、`1823`、`1857`|`1733`|
|1743|[`mars/boost/predef/architecture/pyramid.h`](../../../mars/boost/predef/architecture/pyramid.h)|头文件：pyramid|`1789`、`1823`、`1857`|`1733`|
|1744|[`mars/boost/predef/architecture/rs6k.h`](../../../mars/boost/predef/architecture/rs6k.h)|头文件：rs6k|`1789`、`1823`、`1857`|`1733`|
|1745|[`mars/boost/predef/architecture/sparc.h`](../../../mars/boost/predef/architecture/sparc.h)|头文件：sparc|`1789`、`1823`、`1857`|`1733`|
|1746|[`mars/boost/predef/architecture/superh.h`](../../../mars/boost/predef/architecture/superh.h)|头文件：superh|`1789`、`1823`、`1857`|`1733`|
|1747|[`mars/boost/predef/architecture/sys370.h`](../../../mars/boost/predef/architecture/sys370.h)|头文件：sys370|`1789`、`1823`、`1857`|`1733`|
|1748|[`mars/boost/predef/architecture/sys390.h`](../../../mars/boost/predef/architecture/sys390.h)|头文件：sys390|`1789`、`1823`、`1857`|`1733`|
|1749|[`mars/boost/predef/architecture/x86.h`](../../../mars/boost/predef/architecture/x86.h)|头文件：x86|`1750`、`1751`、`1789`|`1733`、`1750`、`1751`|

## mars/boost/predef/architecture/x86 · Boost 模板与平台实现 / 平台预定义 / architecture / x86

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1750|[`mars/boost/predef/architecture/x86/32.h`](../../../mars/boost/predef/architecture/x86/32.h)|头文件：32|`1749`、`1789`、`1823`、`1857`|`1749`|
|1751|[`mars/boost/predef/architecture/x86/64.h`](../../../mars/boost/predef/architecture/x86/64.h)|头文件：64|`1749`、`1789`、`1823`、`1857`|`1749`|

## mars/boost/predef/architecture · Boost 模板与平台实现 / 平台预定义 / architecture

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1752|[`mars/boost/predef/architecture/z.h`](../../../mars/boost/predef/architecture/z.h)|头文件：z|`1789`、`1823`、`1857`|`1733`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1753|[`mars/boost/predef/compiler.h`](../../../mars/boost/predef/compiler.h)|头文件：compiler|`1754`、`1755`、`1756`、`1757`、`1758`、`1759`、`1760`、`1761`、`1762`、`1763`、`1764`、`1765`、`1766`、`1767`、`1768`、`1769`、`1770`、`1771`、`1772`、`1773`、`1774`、`1775`、`1776`、`1777`、`1778`、`1779`、`1780`、`1781`、`1782`|`1732`|

## mars/boost/predef/compiler · Boost 模板与平台实现 / 平台预定义 / compiler

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1754|[`mars/boost/predef/compiler/borland.h`](../../../mars/boost/predef/compiler/borland.h)|头文件：borland|`1785`、`1789`、`1823`、`1857`|`1753`|
|1755|[`mars/boost/predef/compiler/clang.h`](../../../mars/boost/predef/compiler/clang.h)|头文件：clang|`1785`、`1789`、`1823`、`1857`|`1753`、`1763`、`1771`、`1781`|
|1756|[`mars/boost/predef/compiler/comeau.h`](../../../mars/boost/predef/compiler/comeau.h)|头文件：comeau|`1785`、`1789`、`1823`、`1857`|`1753`|
|1757|[`mars/boost/predef/compiler/compaq.h`](../../../mars/boost/predef/compiler/compaq.h)|头文件：compaq|`1785`、`1789`、`1823`、`1857`|`1753`|
|1758|[`mars/boost/predef/compiler/diab.h`](../../../mars/boost/predef/compiler/diab.h)|头文件：diab|`1785`、`1789`、`1823`、`1857`|`1753`|
|1759|[`mars/boost/predef/compiler/digitalmars.h`](../../../mars/boost/predef/compiler/digitalmars.h)|头文件：digitalmars|`1785`、`1789`、`1823`、`1857`|`1753`|
|1760|[`mars/boost/predef/compiler/dignus.h`](../../../mars/boost/predef/compiler/dignus.h)|头文件：dignus|`1785`、`1789`、`1823`、`1857`|`1753`|
|1761|[`mars/boost/predef/compiler/edg.h`](../../../mars/boost/predef/compiler/edg.h)|头文件：edg|`1785`、`1789`、`1823`、`1857`|`1753`|
|1762|[`mars/boost/predef/compiler/ekopath.h`](../../../mars/boost/predef/compiler/ekopath.h)|头文件：ekopath|`1785`、`1789`、`1823`、`1857`|`1753`|
|1763|[`mars/boost/predef/compiler/gcc.h`](../../../mars/boost/predef/compiler/gcc.h)|头文件：gcc|`1755`、`1785`、`1789`、`1823`、`1857`|`1753`|
|1764|[`mars/boost/predef/compiler/gcc_xml.h`](../../../mars/boost/predef/compiler/gcc_xml.h)|头文件：gcc_xml|`1785`、`1789`、`1823`、`1857`|`1753`|
|1765|[`mars/boost/predef/compiler/greenhills.h`](../../../mars/boost/predef/compiler/greenhills.h)|头文件：greenhills|`1785`、`1789`、`1823`、`1857`|`1753`|
|1766|[`mars/boost/predef/compiler/hp_acc.h`](../../../mars/boost/predef/compiler/hp_acc.h)|头文件：hp_acc|`1785`、`1789`、`1823`、`1857`|`1753`|
|1767|[`mars/boost/predef/compiler/iar.h`](../../../mars/boost/predef/compiler/iar.h)|头文件：iar|`1785`、`1789`、`1823`、`1857`|`1753`|
|1768|[`mars/boost/predef/compiler/ibm.h`](../../../mars/boost/predef/compiler/ibm.h)|头文件：ibm|`1785`、`1789`、`1823`、`1857`|`1753`|
|1769|[`mars/boost/predef/compiler/intel.h`](../../../mars/boost/predef/compiler/intel.h)|头文件：intel|`1785`、`1789`、`1823`、`1857`|`1753`|
|1770|[`mars/boost/predef/compiler/kai.h`](../../../mars/boost/predef/compiler/kai.h)|头文件：kai|`1785`、`1789`、`1823`、`1857`|`1753`|
|1771|[`mars/boost/predef/compiler/llvm.h`](../../../mars/boost/predef/compiler/llvm.h)|头文件：llvm|`1755`、`1785`、`1789`、`1823`、`1857`|`1753`|
|1772|[`mars/boost/predef/compiler/metaware.h`](../../../mars/boost/predef/compiler/metaware.h)|头文件：metaware|`1785`、`1789`、`1823`、`1857`|`1753`|
|1773|[`mars/boost/predef/compiler/metrowerks.h`](../../../mars/boost/predef/compiler/metrowerks.h)|头文件：metrowerks|`1785`、`1789`、`1823`、`1857`|`1753`|
|1774|[`mars/boost/predef/compiler/microtec.h`](../../../mars/boost/predef/compiler/microtec.h)|头文件：microtec|`1785`、`1789`、`1823`、`1857`|`1753`|
|1775|[`mars/boost/predef/compiler/mpw.h`](../../../mars/boost/predef/compiler/mpw.h)|头文件：mpw|`1785`、`1789`、`1823`、`1857`|`1753`|
|1776|[`mars/boost/predef/compiler/palm.h`](../../../mars/boost/predef/compiler/palm.h)|头文件：palm|`1785`、`1789`、`1823`、`1857`|`1753`|
|1777|[`mars/boost/predef/compiler/pgi.h`](../../../mars/boost/predef/compiler/pgi.h)|头文件：pgi|`1785`、`1789`、`1823`、`1857`|`1753`|
|1778|[`mars/boost/predef/compiler/sgi_mipspro.h`](../../../mars/boost/predef/compiler/sgi_mipspro.h)|头文件：sgi_mipspro|`1785`、`1789`、`1823`、`1857`|`1753`|
|1779|[`mars/boost/predef/compiler/sunpro.h`](../../../mars/boost/predef/compiler/sunpro.h)|头文件：sunpro|`1785`、`1789`、`1823`、`1857`|`1753`|
|1780|[`mars/boost/predef/compiler/tendra.h`](../../../mars/boost/predef/compiler/tendra.h)|头文件：tendra|`1785`、`1789`、`1823`、`1857`|`1753`|
|1781|[`mars/boost/predef/compiler/visualc.h`](../../../mars/boost/predef/compiler/visualc.h)|头文件：visualc|`1755`、`1785`、`1789`、`1823`、`1857`|`1753`|
|1782|[`mars/boost/predef/compiler/watcom.h`](../../../mars/boost/predef/compiler/watcom.h)|头文件：watcom|`1785`、`1789`、`1823`、`1857`|`1753`|

## mars/boost/predef/detail · Boost 模板与平台实现 / 平台预定义 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1783|[`mars/boost/predef/detail/_cassert.h`](../../../mars/boost/predef/detail/_cassert.h)|头文件：_cassert|`assert.h`、`cassert`|`1806`|
|1784|[`mars/boost/predef/detail/_exception.h`](../../../mars/boost/predef/detail/_exception.h)|头文件：_exception|`exception`|`1812`|
|1785|[`mars/boost/predef/detail/comp_detected.h`](../../../mars/boost/predef/detail/comp_detected.h)|头文件：comp_detected|—|`1754`、`1755`、`1756`、`1757`、`1758`、`1759`、`1760`、`1761`、`1762`、`1763`、`1764`、`1765`、`1766`、`1767`、`1768`、`1769`、`1770`、`1771`、`1772`、`1773`、`1774`、`1775`、`1776`、`1777`、`1778`、`1779`、`1780`、`1781`、`1782`|
|1786|[`mars/boost/predef/detail/endian_compat.h`](../../../mars/boost/predef/detail/endian_compat.h)|头文件：endian_compat|`1849`|`0448`|
|1787|[`mars/boost/predef/detail/os_detected.h`](../../../mars/boost/predef/detail/os_detected.h)|头文件：os_detected|—|`1825`、`1826`、`1827`、`1828`、`1829`、`1830`、`1831`、`1832`、`1833`、`1834`、`1835`、`1836`、`1837`、`1838`、`1839`、`1840`、`1841`、`1842`、`1843`、`1844`、`1846`、`1847`|
|1788|[`mars/boost/predef/detail/platform_detected.h`](../../../mars/boost/predef/detail/platform_detected.h)|头文件：platform_detected|—|`1851`、`1852`、`1853`、`1854`、`1855`|
|1789|[`mars/boost/predef/detail/test.h`](../../../mars/boost/predef/detail/test.h)|头文件：test|—|`1734`、`1735`、`1736`、`1737`、`1738`、`1739`、`1740`、`1741`、`1742`、`1743`、`1744`、`1745`、`1746`、`1747`、`1748`、`1749`、`1750`、`1751`、`1752`、`1754`、`1755`、`1756`、`1757`、`1758`、`1759`、`1760`、`1761`、`1762`、`1763`、`1764`、`1765`、`1766`、`1767`、`1768`、`1769`、`1770`、`1771`、`1772`、`1773`、`1774`、`1775`、`1776`、`1777`、`1778`、`1779`、`1780`、`1781`、`1782`、`1791`、`1792`、`1794`、`1796`、`1798`、`1801`、`1802`、`1803`、`1807`、`1808`、`1809`、`1810`、`1813`、`1814`、`1815`、`1816`、`1817`、`1818`、`1819`、`1820`、`1821`、`1822`、`1823`、`1825`、`1826`、`1827`、`1828`、`1829`、`1830`、`1831`、`1832`、`1833`、`1834`、`1835`、`1836`、`1837`、`1838`、`1839`、`1840`、`1841`、`1842`、`1843`、`1844`、`1845`、`1846`、`1847`、`1849`、`1851`、`1852`、`1853`、`1854`、`1855`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1790|[`mars/boost/predef/hardware.h`](../../../mars/boost/predef/hardware.h)|头文件：hardware|`1791`|`1732`|

## mars/boost/predef/hardware · Boost 模板与平台实现 / 平台预定义 / hardware

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1791|[`mars/boost/predef/hardware/simd.h`](../../../mars/boost/predef/hardware/simd.h)|头文件：simd|`1789`、`1792`、`1794`、`1796`、`1798`、`1857`|`1790`|

## mars/boost/predef/hardware/simd · Boost 模板与平台实现 / 平台预定义 / hardware / simd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1792|[`mars/boost/predef/hardware/simd/arm.h`](../../../mars/boost/predef/hardware/simd/arm.h)|头文件：arm|`1789`、`1793`、`1857`|`1791`|

## mars/boost/predef/hardware/simd/arm · Boost 模板与平台实现 / 平台预定义 / hardware / simd / arm

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1793|[`mars/boost/predef/hardware/simd/arm/versions.h`](../../../mars/boost/predef/hardware/simd/arm/versions.h)|头文件：versions|`1857`|`1792`|

## mars/boost/predef/hardware/simd · Boost 模板与平台实现 / 平台预定义 / hardware / simd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1794|[`mars/boost/predef/hardware/simd/ppc.h`](../../../mars/boost/predef/hardware/simd/ppc.h)|头文件：ppc|`1789`、`1795`、`1857`|`1791`|

## mars/boost/predef/hardware/simd/ppc · Boost 模板与平台实现 / 平台预定义 / hardware / simd / ppc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1795|[`mars/boost/predef/hardware/simd/ppc/versions.h`](../../../mars/boost/predef/hardware/simd/ppc/versions.h)|头文件：versions|`1857`|`1794`|

## mars/boost/predef/hardware/simd · Boost 模板与平台实现 / 平台预定义 / hardware / simd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1796|[`mars/boost/predef/hardware/simd/x86.h`](../../../mars/boost/predef/hardware/simd/x86.h)|头文件：x86|`1789`、`1797`、`1857`|`1791`、`1798`|

## mars/boost/predef/hardware/simd/x86 · Boost 模板与平台实现 / 平台预定义 / hardware / simd / x86

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1797|[`mars/boost/predef/hardware/simd/x86/versions.h`](../../../mars/boost/predef/hardware/simd/x86/versions.h)|头文件：versions|`1857`|`1796`|

## mars/boost/predef/hardware/simd · Boost 模板与平台实现 / 平台预定义 / hardware / simd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1798|[`mars/boost/predef/hardware/simd/x86_amd.h`](../../../mars/boost/predef/hardware/simd/x86_amd.h)|头文件：x86_amd|`1789`、`1796`、`1799`、`1857`|`1791`|

## mars/boost/predef/hardware/simd/x86_amd · Boost 模板与平台实现 / 平台预定义 / hardware / simd / x86_amd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1799|[`mars/boost/predef/hardware/simd/x86_amd/versions.h`](../../../mars/boost/predef/hardware/simd/x86_amd/versions.h)|头文件：versions|`1857`|`1798`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1800|[`mars/boost/predef/language.h`](../../../mars/boost/predef/language.h)|头文件：language|`1801`、`1802`、`1803`|`1732`|

## mars/boost/predef/language · Boost 模板与平台实现 / 平台预定义 / language

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1801|[`mars/boost/predef/language/objc.h`](../../../mars/boost/predef/language/objc.h)|头文件：objc|`1789`、`1823`、`1857`|`1800`|
|1802|[`mars/boost/predef/language/stdc.h`](../../../mars/boost/predef/language/stdc.h)|头文件：stdc|`1789`、`1823`、`1857`|`1800`|
|1803|[`mars/boost/predef/language/stdcpp.h`](../../../mars/boost/predef/language/stdcpp.h)|头文件：stdcpp|`1789`、`1823`、`1857`|`1800`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1804|[`mars/boost/predef/library.h`](../../../mars/boost/predef/library.h)|头文件：library|`1805`、`1811`|`1732`|

## mars/boost/predef/library · Boost 模板与平台实现 / 平台预定义 / library

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1805|[`mars/boost/predef/library/c.h`](../../../mars/boost/predef/library/c.h)|头文件：c|`1806`、`1807`、`1808`、`1809`、`1810`|`1804`|

## mars/boost/predef/library/c · Boost 模板与平台实现 / 平台预定义 / library / c

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1806|[`mars/boost/predef/library/c/_prefix.h`](../../../mars/boost/predef/library/c/_prefix.h)|头文件：_prefix|`1783`|`1805`、`1807`、`1808`、`1809`、`1810`|
|1807|[`mars/boost/predef/library/c/gnu.h`](../../../mars/boost/predef/library/c/gnu.h)|头文件：gnu|`cstddef`、`1789`、`1806`、`1823`、`1857`、`stddef.h`|`1805`、`1849`|
|1808|[`mars/boost/predef/library/c/uc.h`](../../../mars/boost/predef/library/c/uc.h)|头文件：uc|`1789`、`1806`、`1823`、`1857`|`1805`|
|1809|[`mars/boost/predef/library/c/vms.h`](../../../mars/boost/predef/library/c/vms.h)|头文件：vms|`1789`、`1806`、`1823`、`1857`|`1805`|
|1810|[`mars/boost/predef/library/c/zos.h`](../../../mars/boost/predef/library/c/zos.h)|头文件：zos|`1789`、`1806`、`1823`、`1857`|`1805`|

## mars/boost/predef/library · Boost 模板与平台实现 / 平台预定义 / library

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1811|[`mars/boost/predef/library/std.h`](../../../mars/boost/predef/library/std.h)|头文件：std|`1812`、`1813`、`1814`、`1815`、`1816`、`1817`、`1818`、`1819`、`1820`、`1821`、`1822`|`1804`|

## mars/boost/predef/library/std · Boost 模板与平台实现 / 平台预定义 / library / std

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1812|[`mars/boost/predef/library/std/_prefix.h`](../../../mars/boost/predef/library/std/_prefix.h)|头文件：_prefix|`1784`|`1811`、`1813`、`1814`、`1815`、`1816`、`1817`、`1818`、`1819`、`1820`、`1821`、`1822`|
|1813|[`mars/boost/predef/library/std/cxx.h`](../../../mars/boost/predef/library/std/cxx.h)|头文件：cxx|`1789`、`1812`、`1823`、`1857`|`1811`|
|1814|[`mars/boost/predef/library/std/dinkumware.h`](../../../mars/boost/predef/library/std/dinkumware.h)|头文件：dinkumware|`1789`、`1812`、`1823`、`1857`|`1811`|
|1815|[`mars/boost/predef/library/std/libcomo.h`](../../../mars/boost/predef/library/std/libcomo.h)|头文件：libcomo|`1789`、`1812`、`1823`、`1857`|`1811`|
|1816|[`mars/boost/predef/library/std/modena.h`](../../../mars/boost/predef/library/std/modena.h)|头文件：modena|`1789`、`1812`、`1823`、`1857`|`1811`|
|1817|[`mars/boost/predef/library/std/msl.h`](../../../mars/boost/predef/library/std/msl.h)|头文件：msl|`1789`、`1812`、`1823`、`1857`|`1811`|
|1818|[`mars/boost/predef/library/std/roguewave.h`](../../../mars/boost/predef/library/std/roguewave.h)|头文件：roguewave|`1789`、`1812`、`1823`、`1857`|`1811`|
|1819|[`mars/boost/predef/library/std/sgi.h`](../../../mars/boost/predef/library/std/sgi.h)|头文件：sgi|`1789`、`1812`、`1823`、`1857`|`1811`|
|1820|[`mars/boost/predef/library/std/stdcpp3.h`](../../../mars/boost/predef/library/std/stdcpp3.h)|头文件：stdcpp3|`1789`、`1812`、`1823`、`1857`|`1811`|
|1821|[`mars/boost/predef/library/std/stlport.h`](../../../mars/boost/predef/library/std/stlport.h)|头文件：stlport|`1789`、`1812`、`1823`、`1857`|`1811`|
|1822|[`mars/boost/predef/library/std/vacpp.h`](../../../mars/boost/predef/library/std/vacpp.h)|头文件：vacpp|`1789`、`1812`、`1823`、`1857`|`1811`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1823|[`mars/boost/predef/make.h`](../../../mars/boost/predef/make.h)|头文件：make|`1789`|`1734`、`1735`、`1736`、`1737`、`1738`、`1739`、`1740`、`1741`、`1742`、`1743`、`1744`、`1745`、`1746`、`1747`、`1748`、`1750`、`1751`、`1752`、`1754`、`1755`、`1756`、`1757`、`1758`、`1759`、`1760`、`1761`、`1762`、`1763`、`1764`、`1765`、`1766`、`1767`、`1768`、`1769`、`1770`、`1771`、`1772`、`1773`、`1774`、`1775`、`1776`、`1777`、`1778`、`1779`、`1780`、`1781`、`1782`、`1801`、`1802`、`1803`、`1807`、`1808`、`1809`、`1810`、`1813`、`1814`、`1815`、`1816`、`1817`、`1818`、`1819`、`1820`、`1821`、`1822`、`1825`、`1826`、`1827`、`1828`、`1829`、`1835`、`1836`、`1837`、`1838`、`1839`、`1840`、`1841`、`1842`、`1843`、`1844`、`1845`、`1846`、`1847`、`1849`、`1851`、`1852`、`1853`、`1854`、`1855`|
|1824|[`mars/boost/predef/os.h`](../../../mars/boost/predef/os.h)|头文件：os|`1825`、`1826`、`1827`、`1828`、`1829`、`1835`、`1836`、`1837`、`1838`、`1839`、`1840`、`1841`、`1842`、`1843`、`1844`、`1845`、`1846`、`1847`|`1732`|

## mars/boost/predef/os · Boost 模板与平台实现 / 平台预定义 / os

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1825|[`mars/boost/predef/os/aix.h`](../../../mars/boost/predef/os/aix.h)|头文件：aix|`1787`、`1789`、`1823`、`1857`|`1824`|
|1826|[`mars/boost/predef/os/amigaos.h`](../../../mars/boost/predef/os/amigaos.h)|头文件：amigaos|`1787`、`1789`、`1823`、`1857`|`1824`|
|1827|[`mars/boost/predef/os/android.h`](../../../mars/boost/predef/os/android.h)|头文件：android|`1787`、`1789`、`1823`、`1857`|`1824`、`1849`|
|1828|[`mars/boost/predef/os/beos.h`](../../../mars/boost/predef/os/beos.h)|头文件：beos|`1787`、`1789`、`1823`、`1857`|`1824`|
|1829|[`mars/boost/predef/os/bsd.h`](../../../mars/boost/predef/os/bsd.h)|头文件：bsd|`1787`、`1789`、`1823`、`1830`、`1831`、`1832`、`1833`、`1834`、`1841`、`1857`、`sys/param.h`|`1824`、`1830`、`1831`、`1832`、`1833`、`1834`、`1849`|

## mars/boost/predef/os/bsd · Boost 模板与平台实现 / 平台预定义 / os / bsd

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1830|[`mars/boost/predef/os/bsd/bsdi.h`](../../../mars/boost/predef/os/bsd/bsdi.h)|头文件：bsdi|`1787`、`1789`、`1829`|`1829`|
|1831|[`mars/boost/predef/os/bsd/dragonfly.h`](../../../mars/boost/predef/os/bsd/dragonfly.h)|头文件：dragonfly|`1787`、`1789`、`1829`|`1829`|
|1832|[`mars/boost/predef/os/bsd/free.h`](../../../mars/boost/predef/os/bsd/free.h)|头文件：free|`1787`、`1789`、`1829`|`1829`|
|1833|[`mars/boost/predef/os/bsd/net.h`](../../../mars/boost/predef/os/bsd/net.h)|头文件：net|`1787`、`1789`、`1829`|`1829`|
|1834|[`mars/boost/predef/os/bsd/open.h`](../../../mars/boost/predef/os/bsd/open.h)|头文件：open|`1787`、`1789`、`1829`|`1829`|

## mars/boost/predef/os · Boost 模板与平台实现 / 平台预定义 / os

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1835|[`mars/boost/predef/os/cygwin.h`](../../../mars/boost/predef/os/cygwin.h)|头文件：cygwin|`1787`、`1789`、`1823`、`1857`|`1824`|
|1836|[`mars/boost/predef/os/haiku.h`](../../../mars/boost/predef/os/haiku.h)|头文件：haiku|`1787`、`1789`、`1823`、`1857`|`1824`|
|1837|[`mars/boost/predef/os/hpux.h`](../../../mars/boost/predef/os/hpux.h)|头文件：hpux|`1787`、`1789`、`1823`、`1857`|`1824`|
|1838|[`mars/boost/predef/os/ios.h`](../../../mars/boost/predef/os/ios.h)|头文件：ios|`1787`、`1789`、`1823`、`1857`|`1824`、`1841`|
|1839|[`mars/boost/predef/os/irix.h`](../../../mars/boost/predef/os/irix.h)|头文件：irix|`1787`、`1789`、`1823`、`1857`|`1824`|
|1840|[`mars/boost/predef/os/linux.h`](../../../mars/boost/predef/os/linux.h)|头文件：linux|`1787`、`1789`、`1823`、`1857`|`1824`|
|1841|[`mars/boost/predef/os/macos.h`](../../../mars/boost/predef/os/macos.h)|头文件：macos|`1787`、`1789`、`1823`、`1838`、`1857`|`1824`、`1829`、`1849`|
|1842|[`mars/boost/predef/os/os400.h`](../../../mars/boost/predef/os/os400.h)|头文件：os400|`1787`、`1789`、`1823`、`1857`|`1824`|
|1843|[`mars/boost/predef/os/qnxnto.h`](../../../mars/boost/predef/os/qnxnto.h)|头文件：qnxnto|`1787`、`1789`、`1823`、`1857`|`1824`|
|1844|[`mars/boost/predef/os/solaris.h`](../../../mars/boost/predef/os/solaris.h)|头文件：solaris|`1787`、`1789`、`1823`、`1857`|`1824`|
|1845|[`mars/boost/predef/os/unix.h`](../../../mars/boost/predef/os/unix.h)|头文件：unix|`1789`、`1823`、`1857`|`1824`|
|1846|[`mars/boost/predef/os/vms.h`](../../../mars/boost/predef/os/vms.h)|头文件：vms|`1787`、`1789`、`1823`、`1857`|`1824`|
|1847|[`mars/boost/predef/os/windows.h`](../../../mars/boost/predef/os/windows.h)|头文件：windows|`1787`、`1789`、`1823`、`1857`|`1824`、`1849`、`1852`、`1853`、`1854`、`1855`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1848|[`mars/boost/predef/other.h`](../../../mars/boost/predef/other.h)|头文件：other|`1849`|`1732`|

## mars/boost/predef/other · Boost 模板与平台实现 / 平台预定义 / other

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1849|[`mars/boost/predef/other/endian.h`](../../../mars/boost/predef/other/endian.h)|头文件：endian|`machine/endian.h`、`1733`、`1789`、`1807`、`1823`、`1827`、`1829`、`1841`、`1847`、`1857`、`sys/endian.h`|`1786`、`1848`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1850|[`mars/boost/predef/platform.h`](../../../mars/boost/predef/platform.h)|头文件：platform|`1851`、`1852`、`1853`、`1854`、`1855`|`0474`、`0753`、`1732`、`2228`、`2340`、`2398`、`2502`、`2504`、`2940`|

## mars/boost/predef/platform · Boost 模板与平台实现 / 平台预定义 / platform

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1851|[`mars/boost/predef/platform/mingw.h`](../../../mars/boost/predef/platform/mingw.h)|头文件：mingw|`_mingw.h`、`1788`、`1789`、`1823`、`1857`|`1850`|
|1852|[`mars/boost/predef/platform/windows_desktop.h`](../../../mars/boost/predef/platform/windows_desktop.h)|头文件：windows_desktop|`1788`、`1789`、`1823`、`1847`、`1857`|`1850`|
|1853|[`mars/boost/predef/platform/windows_phone.h`](../../../mars/boost/predef/platform/windows_phone.h)|头文件：windows_phone|`1788`、`1789`、`1823`、`1847`、`1857`|`1850`|
|1854|[`mars/boost/predef/platform/windows_runtime.h`](../../../mars/boost/predef/platform/windows_runtime.h)|头文件：windows_runtime|`1788`、`1789`、`1823`、`1847`、`1857`|`1850`|
|1855|[`mars/boost/predef/platform/windows_store.h`](../../../mars/boost/predef/platform/windows_store.h)|头文件：windows_store|`1788`、`1789`、`1823`、`1847`、`1857`|`1850`|

## mars/boost/predef · Boost 模板与平台实现 / 平台预定义

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1856|[`mars/boost/predef/version.h`](../../../mars/boost/predef/version.h)|头文件：version|`1857`|`1732`|
|1857|[`mars/boost/predef/version_number.h`](../../../mars/boost/predef/version_number.h)|头文件：version_number|—|`1734`、`1735`、`1736`、`1737`、`1738`、`1739`、`1740`、`1741`、`1742`、`1743`、`1744`、`1745`、`1746`、`1747`、`1748`、`1750`、`1751`、`1752`、`1754`、`1755`、`1756`、`1757`、`1758`、`1759`、`1760`、`1761`、`1762`、`1763`、`1764`、`1765`、`1766`、`1767`、`1768`、`1769`、`1770`、`1771`、`1772`、`1773`、`1774`、`1775`、`1776`、`1777`、`1778`、`1779`、`1780`、`1781`、`1782`、`1791`、`1792`、`1793`、`1794`、`1795`、`1796`、`1797`、`1798`、`1799`、`1801`、`1802`、`1803`、`1807`、`1808`、`1809`、`1810`、`1813`、`1814`、`1815`、`1816`、`1817`、`1818`、`1819`、`1820`、`1821`、`1822`、`1825`、`1826`、`1827`、`1828`、`1829`、`1835`、`1836`、`1837`、`1838`、`1839`、`1840`、`1841`、`1842`、`1843`、`1844`、`1845`、`1846`、`1847`、`1849`、`1851`、`1852`、`1853`、`1854`、`1855`、`1856`|

## mars/boost/preprocessor · Boost 模板与平台实现 / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1858|[`mars/boost/preprocessor/arithmetic.hpp`](../../../mars/boost/preprocessor/arithmetic.hpp)|模板头：arithmetic|`1859`、`1860`、`1862`、`1863`、`1864`、`1865`、`1866`|`2251`|

## mars/boost/preprocessor/arithmetic · Boost 模板与平台实现 / 宏展开 / arithmetic

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1859|[`mars/boost/preprocessor/arithmetic/add.hpp`](../../../mars/boost/preprocessor/arithmetic/add.hpp)|模板头：add|`1860`、`1863`、`1875`、`1885`、`2017`|`1412`、`1413`、`1416`、`1420`、`1858`、`1865`、`1987`、`2629`|
|1860|[`mars/boost/preprocessor/arithmetic/dec.hpp`](../../../mars/boost/preprocessor/arithmetic/dec.hpp)|模板头：dec|`1875`|`0869`、`1858`、`1859`、`1865`、`1866`、`1887`、`1941`、`1979`、`1980`、`1981`、`1989`、`1990`、`1995`、`1996`、`1997`、`1998`、`2147`|

## mars/boost/preprocessor/arithmetic/detail · Boost 模板与平台实现 / 宏展开 / arithmetic / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1861|[`mars/boost/preprocessor/arithmetic/detail/div_base.hpp`](../../../mars/boost/preprocessor/arithmetic/detail/div_base.hpp)|模板头：div_base|`1863`、`1866`、`1873`、`1875`、`1885`、`2017`、`2018`|`1862`、`1864`|

## mars/boost/preprocessor/arithmetic · Boost 模板与平台实现 / 宏展开 / arithmetic

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1862|[`mars/boost/preprocessor/arithmetic/div.hpp`](../../../mars/boost/preprocessor/arithmetic/div.hpp)|模板头：div|`1861`、`1875`、`2017`|`1858`、`2147`|
|1863|[`mars/boost/preprocessor/arithmetic/inc.hpp`](../../../mars/boost/preprocessor/arithmetic/inc.hpp)|模板头：inc|`1875`|`0039`、`1702`、`1714`、`1858`、`1859`、`1861`、`1913`、`1941`、`1952`、`1979`、`1980`、`1981`、`1997`、`2000`、`2651`|
|1864|[`mars/boost/preprocessor/arithmetic/mod.hpp`](../../../mars/boost/preprocessor/arithmetic/mod.hpp)|模板头：mod|`1861`、`1875`、`2017`|`1858`、`2652`|
|1865|[`mars/boost/preprocessor/arithmetic/mul.hpp`](../../../mars/boost/preprocessor/arithmetic/mul.hpp)|模板头：mul|`1859`、`1860`、`1875`、`1885`、`2017`、`2018`|`1858`、`2147`|
|1866|[`mars/boost/preprocessor/arithmetic/sub.hpp`](../../../mars/boost/preprocessor/arithmetic/sub.hpp)|模板头：sub|`1860`、`1875`、`1885`、`2017`|`0873`、`1413`、`1416`、`1422`、`1428`、`1429`、`1701`、`1715`、`1717`、`1858`、`1861`、`1873`、`1987`|

## mars/boost/preprocessor/array · Boost 模板与平台实现 / 宏展开 / array

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1867|[`mars/boost/preprocessor/array/data.hpp`](../../../mars/boost/preprocessor/array/data.hpp)|模板头：data|`1875`、`2017`|`1868`|
|1868|[`mars/boost/preprocessor/array/elem.hpp`](../../../mars/boost/preprocessor/array/elem.hpp)|模板头：elem|`1867`、`1869`、`1875`、`2017`|`1473`、`1941`|
|1869|[`mars/boost/preprocessor/array/size.hpp`](../../../mars/boost/preprocessor/array/size.hpp)|模板头：size|`1875`、`2017`|`1868`、`1941`|

## mars/boost/preprocessor · Boost 模板与平台实现 / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1870|[`mars/boost/preprocessor/cat.hpp`](../../../mars/boost/preprocessor/cat.hpp)|模板头：cat|`1875`|`0039`、`0042`、`0179`、`0180`、`0182`、`0184`、`0505`、`0567`、`0592`、`0801`、`0802`、`0804`、`0806`、`0811`、`0812`、`0814`、`0821`、`0853`、`0857`、`0859`、`0867`、`0870`、`0873`、`0876`、`0878`、`0880`、`0891`、`0893`、`1412`、`1413`、`1414`、`1415`、`1416`、`1418`、`1421`、`1422`、`1428`、`1432`、`1444`、`1445`、`1473`、`1501`、`1507`、`1510`、`1511`、`1555`、`1565`、`1583`、`1597`、`1605`、`1608`、`1609`、`1701`、`1702`、`1714`、`1716`、`1717`、`1874`、`1885`、`1886`、`1889`、`1906`、`1907`、`1909`、`1941`、`1950`、`1951`、`1974`、`1975`、`1979`、`1980`、`1981`、`1982`、`1983`、`1985`、`1986`、`1987`、`1992`、`1993`、`1995`、`2002`、`2013`、`2017`、`2018`、`2019`、`2020`、`2021`、`2022`、`2158`、`2162`、`2251`、`2621`、`2629`、`2637`、`2644`、`2652`、`2659`、`2681`、`2682`、`2687`、`2690`、`2691`|
|1871|[`mars/boost/preprocessor/comma_if.hpp`](../../../mars/boost/preprocessor/comma_if.hpp)|模板头：comma_if|`1962`|`0180`、`0801`、`0802`、`0803`、`0859`、`0876`、`1413`、`1414`、`1415`、`1416`、`1418`、`1419`、`1429`、`1432`、`1444`、`1445`、`1608`、`1609`、`2162`、`2644`|

## mars/boost/preprocessor/comparison · Boost 模板与平台实现 / 宏展开 / comparison

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1872|[`mars/boost/preprocessor/comparison/equal.hpp`](../../../mars/boost/preprocessor/comparison/equal.hpp)|模板头：equal|`1874`、`1875`、`1958`|`1718`|
|1873|[`mars/boost/preprocessor/comparison/less_equal.hpp`](../../../mars/boost/preprocessor/comparison/less_equal.hpp)|模板头：less_equal|`1866`、`1875`、`1959`|`1861`、`1988`|
|1874|[`mars/boost/preprocessor/comparison/not_equal.hpp`](../../../mars/boost/preprocessor/comparison/not_equal.hpp)|模板头：not_equal|`1870`、`1875`、`1884`|`1872`、`2000`|

## mars/boost/preprocessor/config · Boost 模板与平台实现 / 宏展开 / 编译配置

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1875|[`mars/boost/preprocessor/config/config.hpp`](../../../mars/boost/preprocessor/config/config.hpp)|模板头：config|—|`1859`、`1860`、`1861`、`1862`、`1863`、`1864`、`1865`、`1866`、`1867`、`1868`、`1869`、`1870`、`1872`、`1873`、`1874`、`1881`、`1882`、`1883`、`1884`、`1885`、`1886`、`1888`、`1889`、`1891`、`1892`、`1893`、`1894`、`1902`、`1903`、`1907`、`1908`、`1942`、`1944`、`1952`、`1953`、`1954`、`1955`、`1956`、`1957`、`1958`、`1959`、`1960`、`1962`、`1964`、`1974`、`1975`、`1976`、`1977`、`1978`、`1979`、`1980`、`1981`、`1982`、`1983`、`1984`、`1986`、`1987`、`1988`、`1989`、`1990`、`1991`、`1992`、`1993`、`1994`、`1996`、`1997`、`1998`、`2000`、`2001`、`2002`、`2003`、`2004`、`2014`、`2015`、`2016`、`2017`、`2018`、`2019`、`2020`、`2021`、`2022`|

## mars/boost/preprocessor/control · Boost 模板与平台实现 / 宏展开 / control

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1876|[`mars/boost/preprocessor/control/deduce_d.hpp`](../../../mars/boost/preprocessor/control/deduce_d.hpp)|模板头：deduce_d|`1885`、`1888`|`2652`|

## mars/boost/preprocessor/control/detail/dmc · Boost 模板与平台实现 / 宏展开 / control / 内部实现 / dmc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1877|[`mars/boost/preprocessor/control/detail/dmc/while.hpp`](../../../mars/boost/preprocessor/control/detail/dmc/while.hpp)|模板头：while|`1884`、`1957`、`2016`|`1885`|

## mars/boost/preprocessor/control/detail/edg · Boost 模板与平台实现 / 宏展开 / control / 内部实现 / edg

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1878|[`mars/boost/preprocessor/control/detail/edg/while.hpp`](../../../mars/boost/preprocessor/control/detail/edg/while.hpp)|模板头：while|`1883`、`2016`|`1885`|

## mars/boost/preprocessor/control/detail/msvc · Boost 模板与平台实现 / 宏展开 / control / 内部实现 / msvc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1879|[`mars/boost/preprocessor/control/detail/msvc/while.hpp`](../../../mars/boost/preprocessor/control/detail/msvc/while.hpp)|模板头：while|`1883`、`2016`|`1885`|

## mars/boost/preprocessor/control/detail · Boost 模板与平台实现 / 宏展开 / control / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1880|[`mars/boost/preprocessor/control/detail/while.hpp`](../../../mars/boost/preprocessor/control/detail/while.hpp)|模板头：while|`1884`、`1957`、`2016`|`1885`|

## mars/boost/preprocessor/control · Boost 模板与平台实现 / 宏展开 / control

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1881|[`mars/boost/preprocessor/control/expr_if.hpp`](../../../mars/boost/preprocessor/control/expr_if.hpp)|模板头：expr_if|`1875`、`1882`、`1957`|`0595`、`1714`、`1718`、`1900`、`2251`、`2260`|
|1882|[`mars/boost/preprocessor/control/expr_iif.hpp`](../../../mars/boost/preprocessor/control/expr_iif.hpp)|模板头：expr_iif|`1875`|`1881`、`1945`、`1946`、`1948`、`1970`、`1972`、`2000`、`2644`|
|1883|[`mars/boost/preprocessor/control/if.hpp`](../../../mars/boost/preprocessor/control/if.hpp)|模板头：if|`1875`、`1884`、`1957`|`0042`、`0595`、`1473`、`1718`、`1878`、`1879`、`1912`、`1962`、`1971`、`1973`、`1989`、`1994`、`1995`、`1996`、`1997`、`1998`|
|1884|[`mars/boost/preprocessor/control/iif.hpp`](../../../mars/boost/preprocessor/control/iif.hpp)|模板头：iif|`1875`|`1716`、`1718`、`1874`、`1877`、`1880`、`1883`、`1888`、`1890`、`1945`、`1946`、`1947`、`1948`、`1970`、`1972`、`1988`、`1996`、`1997`、`2015`、`2162`、`2637`|
|1885|[`mars/boost/preprocessor/control/while.hpp`](../../../mars/boost/preprocessor/control/while.hpp)|模板头：while|`1870`、`1875`、`1877`、`1878`、`1879`、`1880`、`1886`、`1888`、`1950`、`1951`、`1955`|`1859`、`1861`、`1865`、`1866`、`1876`、`1950`、`1951`、`1987`、`2147`、`2652`|

## mars/boost/preprocessor/debug · Boost 模板与平台实现 / 宏展开 / debug

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1886|[`mars/boost/preprocessor/debug/error.hpp`](../../../mars/boost/preprocessor/debug/error.hpp)|模板头：error|`1870`、`1875`|`1885`、`1950`、`1951`、`1974`、`1979`、`1982`、`1985`、`1986`、`1987`、`1995`|

## mars/boost/preprocessor · Boost 模板与平台实现 / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1887|[`mars/boost/preprocessor/dec.hpp`](../../../mars/boost/preprocessor/dec.hpp)|模板头：dec|`1860`|`0857`、`0873`、`0880`、`0893`、`1428`、`1510`、`1511`、`1608`、`1609`、`2629`、`2644`|

## mars/boost/preprocessor/detail · Boost 模板与平台实现 / 宏展开 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1888|[`mars/boost/preprocessor/detail/auto_rec.hpp`](../../../mars/boost/preprocessor/detail/auto_rec.hpp)|模板头：auto_rec|`1875`、`1884`、`1890`|`1876`、`1885`、`1950`、`1951`、`1968`、`1969`、`1974`、`1979`、`1982`、`1985`、`1986`、`1987`、`1995`|
|1889|[`mars/boost/preprocessor/detail/check.hpp`](../../../mars/boost/preprocessor/detail/check.hpp)|模板头：check|`1870`、`1875`|`1891`、`1892`、`1893`|

## mars/boost/preprocessor/detail/dmc · Boost 模板与平台实现 / 宏展开 / 内部实现 / dmc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1890|[`mars/boost/preprocessor/detail/dmc/auto_rec.hpp`](../../../mars/boost/preprocessor/detail/dmc/auto_rec.hpp)|模板头：auto_rec|`1884`|`1888`|

## mars/boost/preprocessor/detail · Boost 模板与平台实现 / 宏展开 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1891|[`mars/boost/preprocessor/detail/is_binary.hpp`](../../../mars/boost/preprocessor/detail/is_binary.hpp)|模板头：is_binary|`1875`、`1889`|`1716`、`1944`|
|1892|[`mars/boost/preprocessor/detail/is_nullary.hpp`](../../../mars/boost/preprocessor/detail/is_nullary.hpp)|模板头：is_nullary|`1875`、`1889`|`1718`|
|1893|[`mars/boost/preprocessor/detail/is_unary.hpp`](../../../mars/boost/preprocessor/detail/is_unary.hpp)|模板头：is_unary|`1875`、`1889`|`2162`、`2637`|
|1894|[`mars/boost/preprocessor/detail/split.hpp`](../../../mars/boost/preprocessor/detail/split.hpp)|模板头：split|`1875`|`1702`、`1716`、`1907`|

## mars/boost/preprocessor · Boost 模板与平台实现 / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1895|[`mars/boost/preprocessor/empty.hpp`](../../../mars/boost/preprocessor/empty.hpp)|模板头：empty|`1902`|`1413`|
|1896|[`mars/boost/preprocessor/enum.hpp`](../../../mars/boost/preprocessor/enum.hpp)|模板头：enum|`1974`|`0505`、`1429`、`2681`、`2682`、`2691`|
|1897|[`mars/boost/preprocessor/enum_params.hpp`](../../../mars/boost/preprocessor/enum_params.hpp)|模板头：enum_params|`1976`|`0452`、`0505`、`1429`、`1510`、`1511`、`1608`、`1609`、`2644`、`2691`|
|1898|[`mars/boost/preprocessor/enum_params_with_a_default.hpp`](../../../mars/boost/preprocessor/enum_params_with_a_default.hpp)|模板头：enum_params_with_a_default|`1977`|`1429`|
|1899|[`mars/boost/preprocessor/enum_shifted_params.hpp`](../../../mars/boost/preprocessor/enum_shifted_params.hpp)|模板头：enum_shifted_params|`1981`|`0853`、`1510`、`1511`、`1608`、`1609`、`2691`|
|1900|[`mars/boost/preprocessor/expr_if.hpp`](../../../mars/boost/preprocessor/expr_if.hpp)|模板头：expr_if|`1881`|`0853`|

## mars/boost/preprocessor/facilities/detail · Boost 模板与平台实现 / 宏展开 / facilities / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1901|[`mars/boost/preprocessor/facilities/detail/is_empty.hpp`](../../../mars/boost/preprocessor/facilities/detail/is_empty.hpp)|模板头：is_empty|`1964`|`1908`|

## mars/boost/preprocessor/facilities · Boost 模板与平台实现 / 宏展开 / facilities

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1902|[`mars/boost/preprocessor/facilities/empty.hpp`](../../../mars/boost/preprocessor/facilities/empty.hpp)|模板头：empty|`1875`|`1895`、`1904`、`1962`、`1963`、`1985`、`1992`、`2147`、`2652`|
|1903|[`mars/boost/preprocessor/facilities/expand.hpp`](../../../mars/boost/preprocessor/facilities/expand.hpp)|模板头：expand|`1875`|`2017`、`2018`、`2516`|
|1904|[`mars/boost/preprocessor/facilities/identity.hpp`](../../../mars/boost/preprocessor/facilities/identity.hpp)|模板头：identity|`1902`、`2016`|`1907`、`1911`、`2000`、`2147`、`2625`、`2652`|
|1905|[`mars/boost/preprocessor/facilities/intercept.hpp`](../../../mars/boost/preprocessor/facilities/intercept.hpp)|模板头：intercept|—|`1694`、`1715`、`1717`、`1977`、`2404`、`2659`|
|1906|[`mars/boost/preprocessor/facilities/is_1.hpp`](../../../mars/boost/preprocessor/facilities/is_1.hpp)|模板头：is_1|`1870`、`1907`|`2015`|
|1907|[`mars/boost/preprocessor/facilities/is_empty.hpp`](../../../mars/boost/preprocessor/facilities/is_empty.hpp)|模板头：is_empty|`1870`、`1875`、`1894`、`1904`、`1908`、`2017`|`1702`、`1906`|
|1908|[`mars/boost/preprocessor/facilities/is_empty_variadic.hpp`](../../../mars/boost/preprocessor/facilities/is_empty_variadic.hpp)|模板头：is_empty_variadic|`1875`、`1901`、`1964`|`1907`|
|1909|[`mars/boost/preprocessor/facilities/overload.hpp`](../../../mars/boost/preprocessor/facilities/overload.hpp)|模板头：overload|`1870`、`2022`|`2017`、`2018`、`2020`|

## mars/boost/preprocessor · Boost 模板与平台实现 / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1910|[`mars/boost/preprocessor/for.hpp`](../../../mars/boost/preprocessor/for.hpp)|模板头：for|`1985`|`1702`|
|1911|[`mars/boost/preprocessor/identity.hpp`](../../../mars/boost/preprocessor/identity.hpp)|模板头：identity|`1904`|`1413`、`1701`|
|1912|[`mars/boost/preprocessor/if.hpp`](../../../mars/boost/preprocessor/if.hpp)|模板头：if|`1883`|`2629`|
|1913|[`mars/boost/preprocessor/inc.hpp`](../../../mars/boost/preprocessor/inc.hpp)|模板头：inc|`1863`|`0505`、`0801`、`0803`、`0804`、`0811`、`0812`、`0853`、`0859`、`0873`、`0876`、`0878`、`0880`、`0893`、`1413`、`1414`、`1418`、`1428`、`1432`、`1444`、`1501`、`1597`、`2629`、`2644`、`2687`|
|1914|[`mars/boost/preprocessor/iterate.hpp`](../../../mars/boost/preprocessor/iterate.hpp)|模板头：iterate|`1941`|`0501`、`0801`、`0802`、`0803`、`0804`、`0811`、`0812`、`0857`、`0859`、`0876`、`0893`、`1428`、`1429`、`1432`、`1444`、`1445`、`1529`、`1530`、`1531`、`1532`、`1533`、`1534`、`1535`、`1536`、`1537`、`1538`、`1555`、`1565`、`1649`、`1650`、`1651`、`1652`、`1653`、`1654`、`1655`、`1656`、`1657`、`1658`|
|1915|[`mars/boost/preprocessor/iteration.hpp`](../../../mars/boost/preprocessor/iteration.hpp)|模板头：iteration|`1941`、`1942`、`1943`|`2251`|

## mars/boost/preprocessor/iteration/detail/bounds · Boost 模板与平台实现 / 宏展开 / iteration / 内部实现 / bounds

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1916|[`mars/boost/preprocessor/iteration/detail/bounds/lower1.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/lower1.hpp)|模板头：lower1|`2007`|`1927`|
|1917|[`mars/boost/preprocessor/iteration/detail/bounds/lower2.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/lower2.hpp)|模板头：lower2|`2007`|`1928`|
|1918|[`mars/boost/preprocessor/iteration/detail/bounds/lower3.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/lower3.hpp)|模板头：lower3|`2007`|`1929`|
|1919|[`mars/boost/preprocessor/iteration/detail/bounds/lower4.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/lower4.hpp)|模板头：lower4|`2007`|`1930`|
|1920|[`mars/boost/preprocessor/iteration/detail/bounds/lower5.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/lower5.hpp)|模板头：lower5|`2007`|`1931`|
|1921|[`mars/boost/preprocessor/iteration/detail/bounds/upper1.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/upper1.hpp)|模板头：upper1|`2007`|`1927`|
|1922|[`mars/boost/preprocessor/iteration/detail/bounds/upper2.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/upper2.hpp)|模板头：upper2|`2007`|`1928`|
|1923|[`mars/boost/preprocessor/iteration/detail/bounds/upper3.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/upper3.hpp)|模板头：upper3|`2007`|`1929`|
|1924|[`mars/boost/preprocessor/iteration/detail/bounds/upper4.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/upper4.hpp)|模板头：upper4|`2007`|`1930`|
|1925|[`mars/boost/preprocessor/iteration/detail/bounds/upper5.hpp`](../../../mars/boost/preprocessor/iteration/detail/bounds/upper5.hpp)|模板头：upper5|`2007`|`1931`|

## mars/boost/preprocessor/iteration/detail · Boost 模板与平台实现 / 宏展开 / iteration / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1926|[`mars/boost/preprocessor/iteration/detail/finish.hpp`](../../../mars/boost/preprocessor/iteration/detail/finish.hpp)|模板头：finish|`2007`|`1937`|

## mars/boost/preprocessor/iteration/detail/iter · Boost 模板与平台实现 / 宏展开 / iteration / 内部实现 / iter

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1927|[`mars/boost/preprocessor/iteration/detail/iter/forward1.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/forward1.hpp)|模板头：forward1|`1916`、`1921`、`1932`|—|
|1928|[`mars/boost/preprocessor/iteration/detail/iter/forward2.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/forward2.hpp)|模板头：forward2|`1917`、`1922`、`1933`|—|
|1929|[`mars/boost/preprocessor/iteration/detail/iter/forward3.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/forward3.hpp)|模板头：forward3|`1918`、`1923`、`1934`|—|
|1930|[`mars/boost/preprocessor/iteration/detail/iter/forward4.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/forward4.hpp)|模板头：forward4|`1919`、`1924`、`1935`|—|
|1931|[`mars/boost/preprocessor/iteration/detail/iter/forward5.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/forward5.hpp)|模板头：forward5|`1920`、`1925`、`1936`|—|
|1932|[`mars/boost/preprocessor/iteration/detail/iter/reverse1.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/reverse1.hpp)|模板头：reverse1|—|`1927`|
|1933|[`mars/boost/preprocessor/iteration/detail/iter/reverse2.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/reverse2.hpp)|模板头：reverse2|—|`1928`|
|1934|[`mars/boost/preprocessor/iteration/detail/iter/reverse3.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/reverse3.hpp)|模板头：reverse3|—|`1929`|
|1935|[`mars/boost/preprocessor/iteration/detail/iter/reverse4.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/reverse4.hpp)|模板头：reverse4|—|`1930`|
|1936|[`mars/boost/preprocessor/iteration/detail/iter/reverse5.hpp`](../../../mars/boost/preprocessor/iteration/detail/iter/reverse5.hpp)|模板头：reverse5|—|`1931`|

## mars/boost/preprocessor/iteration/detail · Boost 模板与平台实现 / 宏展开 / iteration / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1937|[`mars/boost/preprocessor/iteration/detail/local.hpp`](../../../mars/boost/preprocessor/iteration/detail/local.hpp)|模板头：local|`1926`、`1938`、`1940`|—|
|1938|[`mars/boost/preprocessor/iteration/detail/rlocal.hpp`](../../../mars/boost/preprocessor/iteration/detail/rlocal.hpp)|模板头：rlocal|—|`1937`|
|1939|[`mars/boost/preprocessor/iteration/detail/self.hpp`](../../../mars/boost/preprocessor/iteration/detail/self.hpp)|模板头：self|—|—|
|1940|[`mars/boost/preprocessor/iteration/detail/start.hpp`](../../../mars/boost/preprocessor/iteration/detail/start.hpp)|模板头：start|`2007`|`1937`|

## mars/boost/preprocessor/iteration · Boost 模板与平台实现 / 宏展开 / iteration

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1941|[`mars/boost/preprocessor/iteration/iterate.hpp`](../../../mars/boost/preprocessor/iteration/iterate.hpp)|模板头：iterate|`1860`、`1863`、`1868`、`1869`、`1870`、`2013`、`2017`|`1678`、`1717`、`1914`、`1915`、`2629`、`2659`|
|1942|[`mars/boost/preprocessor/iteration/local.hpp`](../../../mars/boost/preprocessor/iteration/local.hpp)|模板头：local|`1875`、`2013`、`2017`|`0592`、`0605`、`1915`、`2147`、`2644`|
|1943|[`mars/boost/preprocessor/iteration/self.hpp`](../../../mars/boost/preprocessor/iteration/self.hpp)|模板头：self|—|`1915`、`2644`|

## mars/boost/preprocessor/list · Boost 模板与平台实现 / 宏展开 / list

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1944|[`mars/boost/preprocessor/list/adt.hpp`](../../../mars/boost/preprocessor/list/adt.hpp)|模板头：adt|`1875`、`1891`、`1958`、`2016`|`1945`、`1946`、`1947`、`1948`、`1952`|

## mars/boost/preprocessor/list/detail/dmc · Boost 模板与平台实现 / 宏展开 / list / 内部实现 / dmc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1945|[`mars/boost/preprocessor/list/detail/dmc/fold_left.hpp`](../../../mars/boost/preprocessor/list/detail/dmc/fold_left.hpp)|模板头：fold_left|`1882`、`1884`、`1944`、`2017`|`1950`|

## mars/boost/preprocessor/list/detail/edg · Boost 模板与平台实现 / 宏展开 / list / 内部实现 / edg

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1946|[`mars/boost/preprocessor/list/detail/edg/fold_left.hpp`](../../../mars/boost/preprocessor/list/detail/edg/fold_left.hpp)|模板头：fold_left|`1882`、`1884`、`1944`、`2016`|`1950`|
|1947|[`mars/boost/preprocessor/list/detail/edg/fold_right.hpp`](../../../mars/boost/preprocessor/list/detail/edg/fold_right.hpp)|模板头：fold_right|`1884`、`1944`、`2016`|`1951`|

## mars/boost/preprocessor/list/detail · Boost 模板与平台实现 / 宏展开 / list / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1948|[`mars/boost/preprocessor/list/detail/fold_left.hpp`](../../../mars/boost/preprocessor/list/detail/fold_left.hpp)|模板头：fold_left|`1882`、`1884`、`1944`、`2016`|`1950`|
|1949|[`mars/boost/preprocessor/list/detail/fold_right.hpp`](../../../mars/boost/preprocessor/list/detail/fold_right.hpp)|模板头：fold_right|`1950`、`1953`|`1951`|

## mars/boost/preprocessor/list · Boost 模板与平台实现 / 宏展开 / list

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1950|[`mars/boost/preprocessor/list/fold_left.hpp`](../../../mars/boost/preprocessor/list/fold_left.hpp)|模板头：fold_left|`1870`、`1885`、`1886`、`1888`、`1945`、`1946`、`1948`|`1885`、`1949`、`1953`|
|1951|[`mars/boost/preprocessor/list/fold_right.hpp`](../../../mars/boost/preprocessor/list/fold_right.hpp)|模板头：fold_right|`1870`、`1885`、`1886`、`1888`、`1947`、`1949`|`1885`|
|1952|[`mars/boost/preprocessor/list/for_each_i.hpp`](../../../mars/boost/preprocessor/list/for_each_i.hpp)|模板头：for_each_i|`1863`、`1875`、`1944`、`1985`、`2017`、`2018`|`0878`|
|1953|[`mars/boost/preprocessor/list/reverse.hpp`](../../../mars/boost/preprocessor/list/reverse.hpp)|模板头：reverse|`1875`、`1950`|`1949`|

## mars/boost/preprocessor/logical · Boost 模板与平台实现 / 宏展开 / logical

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1954|[`mars/boost/preprocessor/logical/and.hpp`](../../../mars/boost/preprocessor/logical/and.hpp)|模板头：and|`1875`、`1955`、`1957`|`0803`、`1413`|
|1955|[`mars/boost/preprocessor/logical/bitand.hpp`](../../../mars/boost/preprocessor/logical/bitand.hpp)|模板头：bitand|`1875`|`1885`、`1954`、`2000`|
|1956|[`mars/boost/preprocessor/logical/bitor.hpp`](../../../mars/boost/preprocessor/logical/bitor.hpp)|模板头：bitor|`1875`|`1960`|
|1957|[`mars/boost/preprocessor/logical/bool.hpp`](../../../mars/boost/preprocessor/logical/bool.hpp)|模板头：bool|`1875`|`1714`、`1877`、`1880`、`1881`、`1883`、`1954`、`1959`、`1960`、`1970`、`1972`、`1985`、`1990`|
|1958|[`mars/boost/preprocessor/logical/compl.hpp`](../../../mars/boost/preprocessor/logical/compl.hpp)|模板头：compl|`1875`|`1872`、`1944`、`1959`、`1990`|
|1959|[`mars/boost/preprocessor/logical/not.hpp`](../../../mars/boost/preprocessor/logical/not.hpp)|模板头：not|`1875`、`1957`、`1958`|`1702`、`1873`、`2644`|
|1960|[`mars/boost/preprocessor/logical/or.hpp`](../../../mars/boost/preprocessor/logical/or.hpp)|模板头：or|`1875`、`1956`、`1957`|`2638`|

## mars/boost/preprocessor/punctuation · Boost 模板与平台实现 / 宏展开 / punctuation

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1961|[`mars/boost/preprocessor/punctuation/comma.hpp`](../../../mars/boost/preprocessor/punctuation/comma.hpp)|模板头：comma|—|`1962`、`2147`|
|1962|[`mars/boost/preprocessor/punctuation/comma_if.hpp`](../../../mars/boost/preprocessor/punctuation/comma_if.hpp)|模板头：comma_if|`1875`、`1883`、`1902`、`1961`|`0042`、`0605`、`0615`、`1702`、`1714`、`1871`、`1974`、`1975`、`1976`、`1979`、`1980`、`1981`|

## mars/boost/preprocessor/punctuation/detail · Boost 模板与平台实现 / 宏展开 / punctuation / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1963|[`mars/boost/preprocessor/punctuation/detail/is_begin_parens.hpp`](../../../mars/boost/preprocessor/punctuation/detail/is_begin_parens.hpp)|模板头：is_begin_parens|`1902`|`1964`|

## mars/boost/preprocessor/punctuation · Boost 模板与平台实现 / 宏展开 / punctuation

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1964|[`mars/boost/preprocessor/punctuation/is_begin_parens.hpp`](../../../mars/boost/preprocessor/punctuation/is_begin_parens.hpp)|模板头：is_begin_parens|`1875`、`1963`|`1901`、`1908`|

## mars/boost/preprocessor · Boost 模板与平台实现 / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1965|[`mars/boost/preprocessor/repeat.hpp`](../../../mars/boost/preprocessor/repeat.hpp)|模板头：repeat|`1986`|`0505`、`0853`、`0873`、`1413`、`1414`、`1415`、`1416`、`1418`、`1421`、`1429`、`1608`、`1609`、`1702`、`2644`、`2681`、`2687`、`2690`、`2691`|
|1966|[`mars/boost/preprocessor/repeat_from_to.hpp`](../../../mars/boost/preprocessor/repeat_from_to.hpp)|模板头：repeat_from_to|`1987`|`2644`|
|1967|[`mars/boost/preprocessor/repetition.hpp`](../../../mars/boost/preprocessor/repetition.hpp)|模板头：repetition|`1968`、`1969`、`1974`、`1975`、`1976`、`1977`、`1978`、`1979`、`1980`、`1981`、`1982`、`1983`、`1984`、`1985`、`1986`、`1987`|`2147`、`2230`、`2251`、`2252`|

## mars/boost/preprocessor/repetition · Boost 模板与平台实现 / 宏展开 / repetition

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1968|[`mars/boost/preprocessor/repetition/deduce_r.hpp`](../../../mars/boost/preprocessor/repetition/deduce_r.hpp)|模板头：deduce_r|`1888`、`1985`|`1702`、`1967`|
|1969|[`mars/boost/preprocessor/repetition/deduce_z.hpp`](../../../mars/boost/preprocessor/repetition/deduce_z.hpp)|模板头：deduce_z|`1888`、`1986`|`1967`|

## mars/boost/preprocessor/repetition/detail/dmc · Boost 模板与平台实现 / 宏展开 / repetition / 内部实现 / dmc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1970|[`mars/boost/preprocessor/repetition/detail/dmc/for.hpp`](../../../mars/boost/preprocessor/repetition/detail/dmc/for.hpp)|模板头：for|`1882`、`1884`、`1957`、`2016`|`1985`|

## mars/boost/preprocessor/repetition/detail/edg · Boost 模板与平台实现 / 宏展开 / repetition / 内部实现 / edg

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1971|[`mars/boost/preprocessor/repetition/detail/edg/for.hpp`](../../../mars/boost/preprocessor/repetition/detail/edg/for.hpp)|模板头：for|`1883`、`2016`|`1985`|

## mars/boost/preprocessor/repetition/detail · Boost 模板与平台实现 / 宏展开 / repetition / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1972|[`mars/boost/preprocessor/repetition/detail/for.hpp`](../../../mars/boost/preprocessor/repetition/detail/for.hpp)|模板头：for|`1882`、`1884`、`1957`、`2016`|`1985`|

## mars/boost/preprocessor/repetition/detail/msvc · Boost 模板与平台实现 / 宏展开 / repetition / 内部实现 / msvc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1973|[`mars/boost/preprocessor/repetition/detail/msvc/for.hpp`](../../../mars/boost/preprocessor/repetition/detail/msvc/for.hpp)|模板头：for|`1883`、`2016`|`1985`|

## mars/boost/preprocessor/repetition · Boost 模板与平台实现 / 宏展开 / repetition

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1974|[`mars/boost/preprocessor/repetition/enum.hpp`](../../../mars/boost/preprocessor/repetition/enum.hpp)|模板头：enum|`1870`、`1875`、`1886`、`1888`、`1962`、`1986`、`2017`、`2018`|`1717`、`1896`、`1967`、`2629`、`2642`|
|1975|[`mars/boost/preprocessor/repetition/enum_binary_params.hpp`](../../../mars/boost/preprocessor/repetition/enum_binary_params.hpp)|模板头：enum_binary_params|`1870`、`1875`、`1962`、`1986`、`2017`、`2018`|`0605`、`1694`、`1714`、`1717`、`1718`、`1967`、`1977`、`1978`、`2651`、`2659`|
|1976|[`mars/boost/preprocessor/repetition/enum_params.hpp`](../../../mars/boost/preprocessor/repetition/enum_params.hpp)|模板头：enum_params|`1875`、`1962`、`1986`|`0042`、`0526`、`0567`、`0595`、`0605`、`0615`、`1473`、`1694`、`1714`、`1717`、`1718`、`1897`、`1967`、`2162`、`2404`、`2629`、`2651`、`2659`|
|1977|[`mars/boost/preprocessor/repetition/enum_params_with_a_default.hpp`](../../../mars/boost/preprocessor/repetition/enum_params_with_a_default.hpp)|模板头：enum_params_with_a_default|`1875`、`1905`、`1975`|`0039`、`1898`、`1967`|
|1978|[`mars/boost/preprocessor/repetition/enum_params_with_defaults.hpp`](../../../mars/boost/preprocessor/repetition/enum_params_with_defaults.hpp)|模板头：enum_params_with_defaults|`1875`、`1975`|`1967`|
|1979|[`mars/boost/preprocessor/repetition/enum_shifted.hpp`](../../../mars/boost/preprocessor/repetition/enum_shifted.hpp)|模板头：enum_shifted|`1860`、`1863`、`1870`、`1875`、`1886`、`1888`、`1962`、`1986`、`2017`、`2018`|`1717`、`1967`|
|1980|[`mars/boost/preprocessor/repetition/enum_shifted_binary_params.hpp`](../../../mars/boost/preprocessor/repetition/enum_shifted_binary_params.hpp)|模板头：enum_shifted_binary_params|`1860`、`1863`、`1870`、`1875`、`1962`、`1986`、`2017`、`2018`|`1967`|
|1981|[`mars/boost/preprocessor/repetition/enum_shifted_params.hpp`](../../../mars/boost/preprocessor/repetition/enum_shifted_params.hpp)|模板头：enum_shifted_params|`1860`、`1863`、`1870`、`1875`、`1962`、`1986`|`1717`、`1899`、`1967`、`2659`|
|1982|[`mars/boost/preprocessor/repetition/enum_trailing.hpp`](../../../mars/boost/preprocessor/repetition/enum_trailing.hpp)|模板头：enum_trailing|`1870`、`1875`、`1886`、`1888`、`1986`、`2017`、`2018`|`1701`、`1718`、`1967`、`2637`|
|1983|[`mars/boost/preprocessor/repetition/enum_trailing_binary_params.hpp`](../../../mars/boost/preprocessor/repetition/enum_trailing_binary_params.hpp)|模板头：enum_trailing_binary_params|`1870`、`1875`、`1986`、`2017`、`2018`|`0039`、`1967`|
|1984|[`mars/boost/preprocessor/repetition/enum_trailing_params.hpp`](../../../mars/boost/preprocessor/repetition/enum_trailing_params.hpp)|模板头：enum_trailing_params|`1875`、`1986`|`0039`、`0042`、`1473`、`1715`、`1717`、`1967`、`2629`、`2659`|
|1985|[`mars/boost/preprocessor/repetition/for.hpp`](../../../mars/boost/preprocessor/repetition/for.hpp)|模板头：for|`1870`、`1886`、`1888`、`1902`、`1957`、`1970`、`1971`、`1972`、`1973`|`1910`、`1952`、`1967`、`1968`、`1996`、`1997`、`1998`|
|1986|[`mars/boost/preprocessor/repetition/repeat.hpp`](../../../mars/boost/preprocessor/repetition/repeat.hpp)|模板头：repeat|`1870`、`1875`、`1886`、`1888`、`2016`|`0042`、`1420`、`1717`、`1965`、`1967`、`1969`、`1974`、`1975`、`1976`、`1979`、`1980`、`1981`、`1982`、`1983`、`1984`、`1987`、`2162`、`2621`、`2637`|
|1987|[`mars/boost/preprocessor/repetition/repeat_from_to.hpp`](../../../mars/boost/preprocessor/repetition/repeat_from_to.hpp)|模板头：repeat_from_to|`1859`、`1866`、`1870`、`1875`、`1885`、`1886`、`1888`、`1986`、`2017`、`2018`|`0039`、`0526`、`1714`、`1718`、`1966`、`1967`、`2404`、`2651`|

## mars/boost/preprocessor/selection · Boost 模板与平台实现 / 宏展开 / selection

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1988|[`mars/boost/preprocessor/selection/max.hpp`](../../../mars/boost/preprocessor/selection/max.hpp)|模板头：max|`1873`、`1875`、`1884`|`1701`|

## mars/boost/preprocessor/seq · Boost 模板与平台实现 / 宏展开 / seq

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1989|[`mars/boost/preprocessor/seq/cat.hpp`](../../../mars/boost/preprocessor/seq/cat.hpp)|模板头：cat|`1860`、`1875`、`1883`、`1995`、`2001`、`2002`、`2016`|`2637`、`2652`|

## mars/boost/preprocessor/seq/detail · Boost 模板与平台实现 / 宏展开 / seq / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1990|[`mars/boost/preprocessor/seq/detail/is_empty.hpp`](../../../mars/boost/preprocessor/seq/detail/is_empty.hpp)|模板头：is_empty|`1860`、`1875`、`1957`、`1958`、`2002`|`1996`、`1997`、`2000`|
|1991|[`mars/boost/preprocessor/seq/detail/split.hpp`](../../../mars/boost/preprocessor/seq/detail/split.hpp)|模板头：split|`1875`|`1994`、`2000`|

## mars/boost/preprocessor/seq · Boost 模板与平台实现 / 宏展开 / seq

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|1992|[`mars/boost/preprocessor/seq/elem.hpp`](../../../mars/boost/preprocessor/seq/elem.hpp)|模板头：elem|`1870`、`1875`、`1902`|`1678`、`1717`、`2001`|
|1993|[`mars/boost/preprocessor/seq/enum.hpp`](../../../mars/boost/preprocessor/seq/enum.hpp)|模板头：enum|`1870`、`1875`、`2002`|`0180`、`1715`、`1718`、`2638`|
|1994|[`mars/boost/preprocessor/seq/first_n.hpp`](../../../mars/boost/preprocessor/seq/first_n.hpp)|模板头：first_n|`1875`、`1883`、`1991`、`2016`、`2017`|`1718`、`2003`|
|1995|[`mars/boost/preprocessor/seq/fold_left.hpp`](../../../mars/boost/preprocessor/seq/fold_left.hpp)|模板头：fold_left|`1860`、`1870`、`1883`、`1886`、`1888`、`2001`、`2002`|`0042`、`1432`、`1718`、`1989`、`2004`、`2638`|
|1996|[`mars/boost/preprocessor/seq/for_each.hpp`](../../../mars/boost/preprocessor/seq/for_each.hpp)|模板头：for_each|`1860`、`1875`、`1883`、`1884`、`1985`、`1990`、`2001`、`2002`、`2017`、`2018`|`0042`、`1701`|
|1997|[`mars/boost/preprocessor/seq/for_each_i.hpp`](../../../mars/boost/preprocessor/seq/for_each_i.hpp)|模板头：for_each_i|`1860`、`1863`、`1875`、`1883`、`1884`、`1985`、`1990`、`2001`、`2002`、`2017`、`2018`|`0042`、`0180`、`1701`、`1718`、`2162`、`2637`|
|1998|[`mars/boost/preprocessor/seq/for_each_product.hpp`](../../../mars/boost/preprocessor/seq/for_each_product.hpp)|模板头：for_each_product|`1860`、`1875`、`1883`、`1985`、`2001`、`2002`、`2017`、`2018`|`0042`、`1718`|
|1999|[`mars/boost/preprocessor/seq/push_back.hpp`](../../../mars/boost/preprocessor/seq/push_back.hpp)|模板头：push_back|—|`1718`|
|2000|[`mars/boost/preprocessor/seq/rest_n.hpp`](../../../mars/boost/preprocessor/seq/rest_n.hpp)|模板头：rest_n|`1863`、`1874`、`1875`、`1882`、`1904`、`1955`、`1990`、`1991`、`2017`|`2003`|
|2001|[`mars/boost/preprocessor/seq/seq.hpp`](../../../mars/boost/preprocessor/seq/seq.hpp)|模板头：seq|`1875`、`1992`|`0042`、`1989`、`1995`、`1996`、`1997`、`1998`、`2004`|
|2002|[`mars/boost/preprocessor/seq/size.hpp`](../../../mars/boost/preprocessor/seq/size.hpp)|模板头：size|`1870`、`1875`|`0042`、`1678`、`1718`、`1989`、`1990`、`1993`、`1995`、`1996`、`1997`、`1998`、`2162`、`2652`、`2691`|
|2003|[`mars/boost/preprocessor/seq/subseq.hpp`](../../../mars/boost/preprocessor/seq/subseq.hpp)|模板头：subseq|`1875`、`1994`、`2000`|`1420`|
|2004|[`mars/boost/preprocessor/seq/transform.hpp`](../../../mars/boost/preprocessor/seq/transform.hpp)|模板头：transform|`1875`、`1995`、`2001`、`2017`、`2018`|`2637`、`2652`|

## mars/boost/preprocessor/slot/detail · Boost 模板与平台实现 / 宏展开 / slot / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2005|[`mars/boost/preprocessor/slot/detail/counter.hpp`](../../../mars/boost/preprocessor/slot/detail/counter.hpp)|模板头：counter|`2007`|—|
|2006|[`mars/boost/preprocessor/slot/detail/def.hpp`](../../../mars/boost/preprocessor/slot/detail/def.hpp)|模板头：def|—|`2013`|
|2007|[`mars/boost/preprocessor/slot/detail/shared.hpp`](../../../mars/boost/preprocessor/slot/detail/shared.hpp)|模板头：shared|—|`1916`、`1917`、`1918`、`1919`、`1920`、`1921`、`1922`、`1923`、`1924`、`1925`、`1926`、`1940`、`2005`、`2008`、`2009`、`2010`、`2011`、`2012`|
|2008|[`mars/boost/preprocessor/slot/detail/slot1.hpp`](../../../mars/boost/preprocessor/slot/detail/slot1.hpp)|模板头：slot1|`2007`|—|
|2009|[`mars/boost/preprocessor/slot/detail/slot2.hpp`](../../../mars/boost/preprocessor/slot/detail/slot2.hpp)|模板头：slot2|`2007`|—|
|2010|[`mars/boost/preprocessor/slot/detail/slot3.hpp`](../../../mars/boost/preprocessor/slot/detail/slot3.hpp)|模板头：slot3|`2007`|—|
|2011|[`mars/boost/preprocessor/slot/detail/slot4.hpp`](../../../mars/boost/preprocessor/slot/detail/slot4.hpp)|模板头：slot4|`2007`|—|
|2012|[`mars/boost/preprocessor/slot/detail/slot5.hpp`](../../../mars/boost/preprocessor/slot/detail/slot5.hpp)|模板头：slot5|`2007`|—|

## mars/boost/preprocessor/slot · Boost 模板与平台实现 / 宏展开 / slot

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2013|[`mars/boost/preprocessor/slot/slot.hpp`](../../../mars/boost/preprocessor/slot/slot.hpp)|模板头：slot|`1870`、`2006`|`1941`、`1942`|

## mars/boost/preprocessor · Boost 模板与平台实现 / 宏展开

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2014|[`mars/boost/preprocessor/stringize.hpp`](../../../mars/boost/preprocessor/stringize.hpp)|模板头：stringize|`1875`|`0867`、`1501`、`1507`、`1597`、`1605`、`1716`|

## mars/boost/preprocessor/tuple/detail · Boost 模板与平台实现 / 宏展开 / tuple / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2015|[`mars/boost/preprocessor/tuple/detail/is_single_return.hpp`](../../../mars/boost/preprocessor/tuple/detail/is_single_return.hpp)|模板头：is_single_return|`1875`、`1884`、`1906`、`2019`|`2017`、`2018`|

## mars/boost/preprocessor/tuple · Boost 模板与平台实现 / 宏展开 / tuple

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2016|[`mars/boost/preprocessor/tuple/eat.hpp`](../../../mars/boost/preprocessor/tuple/eat.hpp)|模板头：eat|`1875`|`1702`、`1716`、`1718`、`1877`、`1878`、`1879`、`1880`、`1904`、`1944`、`1946`、`1947`、`1948`、`1970`、`1971`、`1972`、`1973`、`1986`、`1989`、`1994`、`2162`、`2637`|
|2017|[`mars/boost/preprocessor/tuple/elem.hpp`](../../../mars/boost/preprocessor/tuple/elem.hpp)|模板头：elem|`1870`、`1875`、`1903`、`1909`、`2015`、`2018`、`2021`|`1413`、`1414`、`1416`、`1429`、`1701`、`1714`、`1716`、`1718`、`1859`、`1861`、`1862`、`1864`、`1865`、`1866`、`1867`、`1868`、`1869`、`1907`、`1941`、`1942`、`1945`、`1952`、`1974`、`1975`、`1979`、`1980`、`1982`、`1983`、`1987`、`1994`、`1996`、`1997`、`1998`、`2000`、`2004`、`2147`|
|2018|[`mars/boost/preprocessor/tuple/rem.hpp`](../../../mars/boost/preprocessor/tuple/rem.hpp)|模板头：rem|`1870`、`1875`、`1903`、`1909`、`2015`|`1701`、`1861`、`1865`、`1952`、`1974`、`1975`、`1979`、`1980`、`1982`、`1983`、`1987`、`1996`、`1997`、`1998`、`2004`、`2017`|
|2019|[`mars/boost/preprocessor/tuple/size.hpp`](../../../mars/boost/preprocessor/tuple/size.hpp)|模板头：size|`1870`、`1875`、`2022`|`2015`、`2020`|
|2020|[`mars/boost/preprocessor/tuple/to_list.hpp`](../../../mars/boost/preprocessor/tuple/to_list.hpp)|模板头：to_list|`1870`、`1875`、`1909`、`2019`、`2022`|`0878`|

## mars/boost/preprocessor/variadic · Boost 模板与平台实现 / 宏展开 / variadic

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2021|[`mars/boost/preprocessor/variadic/elem.hpp`](../../../mars/boost/preprocessor/variadic/elem.hpp)|模板头：elem|`1870`、`1875`|`2017`|
|2022|[`mars/boost/preprocessor/variadic/size.hpp`](../../../mars/boost/preprocessor/variadic/size.hpp)|模板头：size|`1870`、`1875`|`1909`、`2019`、`2020`|

## mars/boost/random/detail · Boost 模板与平台实现 / random / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2023|[`mars/boost/random/detail/config.hpp`](../../../mars/boost/random/detail/config.hpp)|模板头：config|`0187`|`2031`、`2037`、`2038`、`2041`|
|2024|[`mars/boost/random/detail/const_mod.hpp`](../../../mars/boost/random/detail/const_mod.hpp)|模板头：const_mod|`0086`、`0540`、`2025`、`2026`、`2030`、`2337`、`2608`|`2035`|
|2025|[`mars/boost/random/detail/disable_warnings.hpp`](../../../mars/boost/random/detail/disable_warnings.hpp)|模板头：disable_warnings|`0187`|`2024`、`2030`、`2035`、`2037`、`2038`、`2042`|
|2026|[`mars/boost/random/detail/enable_warnings.hpp`](../../../mars/boost/random/detail/enable_warnings.hpp)|模板头：enable_warnings|—|`2024`、`2030`、`2035`、`2037`、`2038`、`2042`|
|2027|[`mars/boost/random/detail/generator_bits.hpp`](../../../mars/boost/random/detail/generator_bits.hpp)|模板头：generator_bits|`0756`|`2035`、`2037`|
|2028|[`mars/boost/random/detail/generator_seed_seq.hpp`](../../../mars/boost/random/detail/generator_seed_seq.hpp)|模板头：generator_seed_seq|—|`2038`|
|2029|[`mars/boost/random/detail/integer_log2.hpp`](../../../mars/boost/random/detail/integer_log2.hpp)|模板头：integer_log2_impl|`0187`、`0756`、`1720`|`2030`、`2035`|
|2030|[`mars/boost/random/detail/large_arithmetic.hpp`](../../../mars/boost/random/detail/large_arithmetic.hpp)|模板头：div_t|`0378`、`0531`、`0756`、`2025`、`2026`、`2029`|`2024`|
|2031|[`mars/boost/random/detail/operators.hpp`](../../../mars/boost/random/detail/operators.hpp)|模板头：operators|`0476`、`2023`|`2041`|
|2032|[`mars/boost/random/detail/polynomial.hpp`](../../../mars/boost/random/detail/polynomial.hpp)|模板头：polynomial_ops|`algorithm`、`cstddef`、`limits`、`0086`、`0378`、`vector`|`2038`|
|2033|[`mars/boost/random/detail/ptr_helper.hpp`](../../../mars/boost/random/detail/ptr_helper.hpp)|模板头：ptr_helper|`0187`|`2038`、`2042`|
|2034|[`mars/boost/random/detail/seed.hpp`](../../../mars/boost/random/detail/seed.hpp)|模板头：disable_seed|`0187`、`1446`、`2570`、`2656`|`2038`|
|2035|[`mars/boost/random/detail/seed_impl.hpp`](../../../mars/boost/random/detail/seed_impl.hpp)|模板头：seed_type|`0219`、`0378`、`0536`、`0537`、`1446`、`1475`、`1480`、`2024`、`2025`、`2026`、`2027`、`2029`、`2036`、`2039`、`2507`、`stdexcept`|`2038`|
|2036|[`mars/boost/random/detail/signed_unsigned_tools.hpp`](../../../mars/boost/random/detail/signed_unsigned_tools.hpp)|模板头：subtract|`0187`、`0756`、`2039`|`2035`、`2041`|
|2037|[`mars/boost/random/detail/uniform_int_float.hpp`](../../../mars/boost/random/detail/uniform_int_float.hpp)|模板头：uniform_int_float|`0187`、`0531`、`0756`、`2023`、`2025`、`2026`、`2027`|`2041`|

## mars/boost/random · Boost 模板与平台实现 / random

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2038|[`mars/boost/random/mersenne_twister.hpp`](../../../mars/boost/random/mersenne_twister.hpp)|模板头：mersenne_twister_engine|`iosfwd`、`istream`、`0187`、`0378`、`0536`、`2023`、`2025`、`2026`、`2028`、`2032`、`2033`、`2034`、`2035`、`stdexcept`|`2664`|
|2039|[`mars/boost/random/traits.hpp`](../../../mars/boost/random/traits.hpp)|模板头：make_unsigned_imp|`limits`、`1446`、`2588`、`2601`、`2608`|`2035`、`2036`、`2041`|
|2040|[`mars/boost/random/uniform_int.hpp`](../../../mars/boost/random/uniform_int.hpp)|模板头：uniform_int|`0086`、`2041`|`2664`|
|2041|[`mars/boost/random/uniform_int_distribution.hpp`](../../../mars/boost/random/uniform_int_distribution.hpp)|模板头：uniform_int_distribution|`ios`、`iosfwd`、`istream`、`0086`、`0187`、`0756`、`1446`、`1475`、`2023`、`2031`、`2036`、`2037`、`2039`|`2040`|
|2042|[`mars/boost/random/variate_generator.hpp`](../../../mars/boost/random/variate_generator.hpp)|模板头：variate_generator|`2025`、`2026`、`2033`|`2664`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2043|[`mars/boost/range.hpp`](../../../mars/boost/range.hpp)|模板头：range|`2177`、`2182`、`2187`、`2202`|`0343`|

## mars/boost/range/adaptor · Boost 模板与平台实现 / 区间算法 / adaptor

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2044|[`mars/boost/range/adaptor/adjacent_filtered.hpp`](../../../mars/boost/range/adaptor/adjacent_filtered.hpp)|模板头：skip_iterator|`0187`、`0631`、`1662`、`2045`、`2131`、`2134`、`2176`、`2182`|`2061`、`2062`|
|2045|[`mars/boost/range/adaptor/argument_fwd.hpp`](../../../mars/boost/range/adaptor/argument_fwd.hpp)|模板头：holder|`0187`|`2044`、`2046`、`2048`、`2050`、`2053`、`2054`、`2056`、`2057`、`2059`|
|2046|[`mars/boost/range/adaptor/copied.hpp`](../../../mars/boost/range/adaptor/copied.hpp)|模板头：copied|`2045`、`2056`、`2134`、`2182`、`2201`|`2062`|
|2047|[`mars/boost/range/adaptor/define_adaptor.hpp`](../../../mars/boost/range/adaptor/define_adaptor.hpp)|模板头：define_adaptor|`2512`|—|
|2048|[`mars/boost/range/adaptor/filtered.hpp`](../../../mars/boost/range/adaptor/filtered.hpp)|模板头：filtered_range|`boost/iterator/filter_iterator.hpp`、`2045`、`2134`、`2152`、`2182`|`2062`|
|2049|[`mars/boost/range/adaptor/formatted.hpp`](../../../mars/boost/range/adaptor/formatted.hpp)|模板头：formatted_holder|`0187`、`1475`、`2131`、`2134`、`2176`、`2181`、`2183`、`2571`、`2613`、`ostream`|`2062`|
|2050|[`mars/boost/range/adaptor/indexed.hpp`](../../../mars/boost/range/adaptor/indexed.hpp)|模板头：indexed|`0634`、`0635`、`1475`、`2045`、`2131`、`2135`、`2176`、`2182`、`2200`、`2203`、`2512`、`2578`|`2062`|
|2051|[`mars/boost/range/adaptor/indirected.hpp`](../../../mars/boost/range/adaptor/indirected.hpp)|模板头：indirected_range|`boost/iterator/indirect_iterator.hpp`、`2134`、`2182`|`2062`|
|2052|[`mars/boost/range/adaptor/map.hpp`](../../../mars/boost/range/adaptor/map.hpp)|模板头：map_keys_forwarder|`2059`、`2134`、`2182`、`2195`、`2204`|`2062`、`2189`|
|2053|[`mars/boost/range/adaptor/replaced.hpp`](../../../mars/boost/range/adaptor/replaced.hpp)|模板头：replace_value|`0187`、`0631`、`0638`、`1691`、`2045`、`2131`、`2134`、`2176`、`2182`、`2204`|`2062`|
|2054|[`mars/boost/range/adaptor/replaced_if.hpp`](../../../mars/boost/range/adaptor/replaced_if.hpp)|模板头：replace_value_if|`0187`、`0631`、`0638`、`1691`、`2045`、`2131`、`2134`、`2176`、`2182`、`2204`|`2062`|
|2055|[`mars/boost/range/adaptor/reversed.hpp`](../../../mars/boost/range/adaptor/reversed.hpp)|模板头：reversed_range|`0637`、`2134`、`2182`|`2062`|
|2056|[`mars/boost/range/adaptor/sliced.hpp`](../../../mars/boost/range/adaptor/sliced.hpp)|模板头：sliced|`2045`、`2134`、`2182`、`2201`|`2046`、`2062`|
|2057|[`mars/boost/range/adaptor/strided.hpp`](../../../mars/boost/range/adaptor/strided.hpp)|模板头：strided_iterator|`iterator`、`0634`、`2045`、`2182`|`2062`|
|2058|[`mars/boost/range/adaptor/tokenized.hpp`](../../../mars/boost/range/adaptor/tokenized.hpp)|模板头：tokenized_range|`boost/regex.hpp`、`2182`|`2062`|
|2059|[`mars/boost/range/adaptor/transformed.hpp`](../../../mars/boost/range/adaptor/transformed.hpp)|模板头：transform_iterator_gen|`0638`、`2045`、`2134`、`2152`、`2182`、`2659`|`2052`、`2062`|
|2060|[`mars/boost/range/adaptor/type_erased.hpp`](../../../mars/boost/range/adaptor/type_erased.hpp)|模板头：type_erased|`2127`、`2134`、`2183`、`2195`、`2204`|—|
|2061|[`mars/boost/range/adaptor/uniqued.hpp`](../../../mars/boost/range/adaptor/uniqued.hpp)|模板头：unique_forwarder|`2044`、`2134`|`2062`|

## mars/boost/range · Boost 模板与平台实现 / 区间算法

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2062|[`mars/boost/range/adaptors.hpp`](../../../mars/boost/range/adaptors.hpp)|模板头：adaptors|`2044`、`2046`、`2048`、`2049`、`2050`、`2051`、`2052`、`2053`、`2054`、`2055`、`2056`、`2057`、`2058`、`2059`、`2061`|—|
|2063|[`mars/boost/range/algorithm.hpp`](../../../mars/boost/range/algorithm.hpp)|模板头：algorithm|`algorithm`、`0635`、`1662`、`2064`、`2065`、`2066`、`2067`、`2068`、`2069`、`2070`、`2071`、`2072`、`2073`、`2074`、`2075`、`2076`、`2077`、`2078`、`2079`、`2080`、`2081`、`2082`、`2083`、`2084`、`2085`、`2086`、`2087`、`2088`、`2089`、`2090`、`2091`、`2092`、`2093`、`2094`、`2095`、`2096`、`2097`、`2098`、`2099`、`2100`、`2101`、`2102`、`2103`、`2104`、`2105`、`2106`、`2107`、`2108`、`2109`、`2110`、`2111`、`2113`、`2114`、`2115`、`2116`、`2134`、`2165`、`2173`、`2182`|—|

## mars/boost/range/algorithm · Boost 模板与平台实现 / 区间算法 / algorithm

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2064|[`mars/boost/range/algorithm/adjacent_find.hpp`](../../../mars/boost/range/algorithm/adjacent_find.hpp)|模板头：adjacent_find|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`、`2204`|`2063`|
|2065|[`mars/boost/range/algorithm/binary_search.hpp`](../../../mars/boost/range/algorithm/binary_search.hpp)|模板头：binary_search|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2066|[`mars/boost/range/algorithm/copy.hpp`](../../../mars/boost/range/algorithm/copy.hpp)|模板头：copy|`algorithm`、`0186`、`2131`、`2134`、`2176`、`2182`|`2063`|
|2067|[`mars/boost/range/algorithm/copy_backward.hpp`](../../../mars/boost/range/algorithm/copy_backward.hpp)|模板头：copy_backward|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2068|[`mars/boost/range/algorithm/count.hpp`](../../../mars/boost/range/algorithm/count.hpp)|模板头：range_difference<SinglePassRange>::type count|`algorithm`、`0186`、`2131`、`2134`、`2173`、`2176`|`2063`|
|2069|[`mars/boost/range/algorithm/count_if.hpp`](../../../mars/boost/range/algorithm/count_if.hpp)|模板头：mars_boost::range_difference<SinglePassRange>::type count_if|`algorithm`、`0186`、`2131`、`2134`、`2173`、`2176`|`2063`|
|2070|[`mars/boost/range/algorithm/equal.hpp`](../../../mars/boost/range/algorithm/equal.hpp)|模板头：equal_impl|`iterator`、`0187`、`2134`|`2063`、`2183`、`2202`|
|2071|[`mars/boost/range/algorithm/equal_range.hpp`](../../../mars/boost/range/algorithm/equal_range.hpp)|模板头：equal_range|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2072|[`mars/boost/range/algorithm/fill.hpp`](../../../mars/boost/range/algorithm/fill.hpp)|模板头：fill|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2073|[`mars/boost/range/algorithm/fill_n.hpp`](../../../mars/boost/range/algorithm/fill_n.hpp)|模板头：fill_n|`algorithm`、`0086`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2074|[`mars/boost/range/algorithm/find.hpp`](../../../mars/boost/range/algorithm/find.hpp)|模板头：disable_if< is_const<SinglePassRange>, BOOST_DEDUCED_TYPENAME range_iterator<SinglePassRange>::type |`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2075|[`mars/boost/range/algorithm/find_end.hpp`](../../../mars/boost/range/algorithm/find_end.hpp)|模板头：disable_if< is_const<ForwardRange1>, BOOST_DEDUCED_TYPENAME range_iterator< ForwardRange1 >::type >:|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2076|[`mars/boost/range/algorithm/find_first_of.hpp`](../../../mars/boost/range/algorithm/find_first_of.hpp)|模板头：disable_if< is_const<SinglePassRange1>, BOOST_DEDUCED_TYPENAME range_iterator<SinglePassRange1>::typ|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2077|[`mars/boost/range/algorithm/find_if.hpp`](../../../mars/boost/range/algorithm/find_if.hpp)|模板头：disable_if< is_const<SinglePassRange>, BOOST_DEDUCED_TYPENAME range_iterator<SinglePassRange>::type |`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2078|[`mars/boost/range/algorithm/for_each.hpp`](../../../mars/boost/range/algorithm/for_each.hpp)|模板头：for_each_impl|`algorithm`、`0186`、`2131`、`2134`、`2176`、`2215`、`2656`、`xutility`|`2063`|
|2079|[`mars/boost/range/algorithm/generate.hpp`](../../../mars/boost/range/algorithm/generate.hpp)|模板头：generate|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2080|[`mars/boost/range/algorithm/heap_algorithm.hpp`](../../../mars/boost/range/algorithm/heap_algorithm.hpp)|模板头：heap_algorithm|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2081|[`mars/boost/range/algorithm/inplace_merge.hpp`](../../../mars/boost/range/algorithm/inplace_merge.hpp)|模板头：inplace_merge|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2082|[`mars/boost/range/algorithm/lexicographical_compare.hpp`](../../../mars/boost/range/algorithm/lexicographical_compare.hpp)|模板头：lexicographical_compare|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2083|[`mars/boost/range/algorithm/lower_bound.hpp`](../../../mars/boost/range/algorithm/lower_bound.hpp)|模板头：disable_if< is_const<ForwardRange>, BOOST_DEDUCED_TYPENAME range_iterator<ForwardRange>::type >::typ|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2084|[`mars/boost/range/algorithm/max_element.hpp`](../../../mars/boost/range/algorithm/max_element.hpp)|模板头：range_iterator<ForwardRange>::type max_element|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2085|[`mars/boost/range/algorithm/merge.hpp`](../../../mars/boost/range/algorithm/merge.hpp)|模板头：merge|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2086|[`mars/boost/range/algorithm/min_element.hpp`](../../../mars/boost/range/algorithm/min_element.hpp)|模板头：range_iterator<ForwardRange>::type min_element|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2087|[`mars/boost/range/algorithm/mismatch.hpp`](../../../mars/boost/range/algorithm/mismatch.hpp)|模板头：mismatch_impl|`algorithm`、`0186`、`2131`、`2134`、`2173`、`2176`|`2063`|
|2088|[`mars/boost/range/algorithm/nth_element.hpp`](../../../mars/boost/range/algorithm/nth_element.hpp)|模板头：nth_element|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2089|[`mars/boost/range/algorithm/partial_sort.hpp`](../../../mars/boost/range/algorithm/partial_sort.hpp)|模板头：partial_sort|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2090|[`mars/boost/range/algorithm/partial_sort_copy.hpp`](../../../mars/boost/range/algorithm/partial_sort_copy.hpp)|模板头：range_iterator<RandomAccessRange>::type partial_sort_copy|`algorithm`、`0186`、`2131`、`2134`、`2176`、`2204`|`2063`|
|2091|[`mars/boost/range/algorithm/partition.hpp`](../../../mars/boost/range/algorithm/partition.hpp)|模板头：range_iterator<ForwardRange>::type partition|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2092|[`mars/boost/range/algorithm/permutation.hpp`](../../../mars/boost/range/algorithm/permutation.hpp)|模板头：next_permutation|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2093|[`mars/boost/range/algorithm/random_shuffle.hpp`](../../../mars/boost/range/algorithm/random_shuffle.hpp)|模板头：random_shuffle|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2094|[`mars/boost/range/algorithm/remove.hpp`](../../../mars/boost/range/algorithm/remove.hpp)|模板头：range_iterator<ForwardRange>::type remove|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2095|[`mars/boost/range/algorithm/remove_copy.hpp`](../../../mars/boost/range/algorithm/remove_copy.hpp)|模板头：remove_copy|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2096|[`mars/boost/range/algorithm/remove_copy_if.hpp`](../../../mars/boost/range/algorithm/remove_copy_if.hpp)|模板头：remove_copy_if|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2097|[`mars/boost/range/algorithm/remove_if.hpp`](../../../mars/boost/range/algorithm/remove_if.hpp)|模板头：mars_boost::range_iterator<ForwardRange>::type remove_if|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2098|[`mars/boost/range/algorithm/replace.hpp`](../../../mars/boost/range/algorithm/replace.hpp)|模板头：replace|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2099|[`mars/boost/range/algorithm/replace_copy.hpp`](../../../mars/boost/range/algorithm/replace_copy.hpp)|模板头：replace_copy|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2100|[`mars/boost/range/algorithm/replace_copy_if.hpp`](../../../mars/boost/range/algorithm/replace_copy_if.hpp)|模板头：replace_copy_if|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2101|[`mars/boost/range/algorithm/replace_if.hpp`](../../../mars/boost/range/algorithm/replace_if.hpp)|模板头：replace_if|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2102|[`mars/boost/range/algorithm/reverse.hpp`](../../../mars/boost/range/algorithm/reverse.hpp)|模板头：reverse|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2103|[`mars/boost/range/algorithm/reverse_copy.hpp`](../../../mars/boost/range/algorithm/reverse_copy.hpp)|模板头：reverse_copy|`algorithm`、`0186`、`0633`、`2131`、`2134`、`2176`|`2063`|
|2104|[`mars/boost/range/algorithm/rotate.hpp`](../../../mars/boost/range/algorithm/rotate.hpp)|模板头：rotate|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2105|[`mars/boost/range/algorithm/rotate_copy.hpp`](../../../mars/boost/range/algorithm/rotate_copy.hpp)|模板头：rotate_copy|`algorithm`、`0186`、`2131`、`2134`、`2176`、`2181`|`2063`|
|2106|[`mars/boost/range/algorithm/search.hpp`](../../../mars/boost/range/algorithm/search.hpp)|模板头：range_iterator<ForwardRange1>::type search|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2107|[`mars/boost/range/algorithm/search_n.hpp`](../../../mars/boost/range/algorithm/search_n.hpp)|模板头：search_n_impl|`algorithm`、`iterator`、`0186`、`2131`、`2134`、`2165`、`2176`、`2204`|`2063`|
|2108|[`mars/boost/range/algorithm/set_algorithm.hpp`](../../../mars/boost/range/algorithm/set_algorithm.hpp)|模板头：includes|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2109|[`mars/boost/range/algorithm/sort.hpp`](../../../mars/boost/range/algorithm/sort.hpp)|模板头：sort|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2110|[`mars/boost/range/algorithm/stable_partition.hpp`](../../../mars/boost/range/algorithm/stable_partition.hpp)|模板头：range_iterator<BidirectionalRange>::type stable_partition|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2111|[`mars/boost/range/algorithm/stable_sort.hpp`](../../../mars/boost/range/algorithm/stable_sort.hpp)|模板头：stable_sort|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2112|[`mars/boost/range/algorithm/swap_ranges.hpp`](../../../mars/boost/range/algorithm/swap_ranges.hpp)|模板头：swap_ranges_impl|`algorithm`、`0086`、`0186`、`0632`、`2131`、`2134`、`2176`、`2181`|—|
|2113|[`mars/boost/range/algorithm/transform.hpp`](../../../mars/boost/range/algorithm/transform.hpp)|模板头：transform|`algorithm`、`0086`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2114|[`mars/boost/range/algorithm/unique.hpp`](../../../mars/boost/range/algorithm/unique.hpp)|模板头：range_return<ForwardRange,re>::type unique|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|
|2115|[`mars/boost/range/algorithm/unique_copy.hpp`](../../../mars/boost/range/algorithm/unique_copy.hpp)|模板头：unique_copy|`algorithm`、`0186`、`2131`、`2134`、`2176`|`2063`|
|2116|[`mars/boost/range/algorithm/upper_bound.hpp`](../../../mars/boost/range/algorithm/upper_bound.hpp)|模板头：disable_if< is_const<ForwardRange>, BOOST_DEDUCED_TYPENAME range_iterator<ForwardRange>::type >::typ|`algorithm`、`0186`、`2131`、`2134`、`2165`、`2176`|`2063`|

## mars/boost/range · Boost 模板与平台实现 / 区间算法

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2117|[`mars/boost/range/algorithm_ext.hpp`](../../../mars/boost/range/algorithm_ext.hpp)|模板头：algorithm_ext|`2118`、`2119`、`2120`、`2121`、`2122`、`2123`、`2124`、`2125`、`2126`|—|

## mars/boost/range/algorithm_ext · Boost 模板与平台实现 / 区间算法 / algorithm_ext

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2118|[`mars/boost/range/algorithm_ext/copy_n.hpp`](../../../mars/boost/range/algorithm_ext/copy_n.hpp)|模板头：copy_n|`algorithm`、`0086`、`0186`、`2131`、`2134`、`2174`、`2176`、`2181`、`2182`|`2117`|
|2119|[`mars/boost/range/algorithm_ext/erase.hpp`](../../../mars/boost/range/algorithm_ext/erase.hpp)|模板头：erase|`0086`、`2131`、`2134`、`2135`、`2173`、`2176`、`2183`|`2117`|
|2120|[`mars/boost/range/algorithm_ext/for_each.hpp`](../../../mars/boost/range/algorithm_ext/for_each.hpp)|模板头：for_each_impl|`0086`、`2131`、`2134`、`2135`、`2173`、`2176`|`2117`|
|2121|[`mars/boost/range/algorithm_ext/insert.hpp`](../../../mars/boost/range/algorithm_ext/insert.hpp)|模板头：insert|`0086`、`2131`、`2134`、`2135`、`2173`、`2176`|`2117`|
|2122|[`mars/boost/range/algorithm_ext/iota.hpp`](../../../mars/boost/range/algorithm_ext/iota.hpp)|模板头：iota|`2131`、`2134`、`2135`、`2176`、`2181`|`2117`|
|2123|[`mars/boost/range/algorithm_ext/is_sorted.hpp`](../../../mars/boost/range/algorithm_ext/is_sorted.hpp)|模板头：is_sorted|`algorithm`、`boost/detail/is_sorted.hpp`、`0186`、`2131`、`2134`、`2176`、`2204`|`2117`|
|2124|[`mars/boost/range/algorithm_ext/overwrite.hpp`](../../../mars/boost/range/algorithm_ext/overwrite.hpp)|模板头：overwrite|`0086`、`2131`、`2134`、`2135`、`2173`、`2176`、`2181`|`2117`|
|2125|[`mars/boost/range/algorithm_ext/push_back.hpp`](../../../mars/boost/range/algorithm_ext/push_back.hpp)|模板头：push_back|`0086`、`2131`、`2134`、`2135`、`2160`、`2173`、`2176`|`2117`|
|2126|[`mars/boost/range/algorithm_ext/push_front.hpp`](../../../mars/boost/range/algorithm_ext/push_front.hpp)|模板头：push_front|`0086`、`2131`、`2134`、`2135`、`2160`、`2173`、`2176`|`2117`|

## mars/boost/range · Boost 模板与平台实现 / 区间算法

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2127|[`mars/boost/range/any_range.hpp`](../../../mars/boost/range/any_range.hpp)|模板头：any_range_default_help|`0187`、`0631`、`0632`、`0634`、`0635`、`2134`、`2139`、`2183`、`2195`、`2204`|`2060`|
|2128|[`mars/boost/range/as_array.hpp`](../../../mars/boost/range/as_array.hpp)|模板头：as_array|`2171`、`2182`|—|
|2129|[`mars/boost/range/as_literal.hpp`](../../../mars/boost/range/as_literal.hpp)|模板头：length|`cstring`、`cwchar`、`0476`、`2143`、`2171`、`2182`|`0062`、`0069`、`0072`、`0074`、`0077`|
|2130|[`mars/boost/range/atl.hpp`](../../../mars/boost/range/atl.hpp)|模板头：pointee< ATL::CAutoPtr<E> >|`atlbase.h`、`atldef.h`、`basetyps.h`、`boost/iterator/indirect_iterator.hpp`、`boost/iterator/zip_iterator.hpp`、`boost/pointee.hpp`、`1474`、`2162`、`2512`|`2188`|
|2131|[`mars/boost/range/begin.hpp`](../../../mars/boost/range/begin.hpp)|模板头：range_iterator<C>::type range_begin|`2135`、`2144`、`2181`|`0049`、`0050`、`0051`、`0053`、`0054`、`0055`、`0056`、`0057`、`0058`、`0059`、`0060`、`0061`、`0064`、`0067`、`0069`、`0072`、`0073`、`0074`、`0077`、`2044`、`2049`、`2050`、`2053`、`2054`、`2064`、`2065`、`2066`、`2067`、`2068`、`2069`、`2071`、`2072`、`2073`、`2074`、`2075`、`2076`、`2077`、`2078`、`2079`、`2080`、`2081`、`2082`、`2083`、`2084`、`2085`、`2086`、`2087`、`2088`、`2089`、`2090`、`2091`、`2092`、`2093`、`2094`、`2095`、`2096`、`2097`、`2098`、`2099`、`2100`、`2101`、`2102`、`2103`、`2104`、`2105`、`2106`、`2107`、`2108`、`2109`、`2110`、`2111`、`2112`、`2113`、`2114`、`2115`、`2116`、`2118`、`2119`、`2120`、`2121`、`2122`、`2123`、`2124`、`2125`、`2126`、`2134`、`2148`、`2161`、`2162`、`2165`、`2174`、`2175`、`2177`、`2188`、`2191`、`2196`、`2200`|
|2132|[`mars/boost/range/category.hpp`](../../../mars/boost/range/category.hpp)|模板头：range_category|`0635`、`2135`、`2181`|`2187`、`2191`|
|2133|[`mars/boost/range/combine.hpp`](../../../mars/boost/range/combine.hpp)|模板头：combined_range|`boost/iterator/zip_iterator.hpp`、`0187`、`2147`、`2148`、`2183`|—|
|2134|[`mars/boost/range/concepts.hpp`](../../../mars/boost/range/concepts.hpp)|模板头：IncrementableIteratorConcept|`0186`、`0633`、`2131`、`2163`、`2176`、`2181`、`2204`、`2615`|`2044`、`2046`、`2048`、`2049`、`2051`、`2052`、`2053`、`2054`、`2055`、`2056`、`2059`、`2060`、`2061`、`2063`、`2064`、`2065`、`2066`、`2067`、`2068`、`2069`、`2070`、`2071`、`2072`、`2073`、`2074`、`2075`、`2076`、`2077`、`2078`、`2079`、`2080`、`2081`、`2082`、`2083`、`2084`、`2085`、`2086`、`2087`、`2088`、`2089`、`2090`、`2091`、`2092`、`2093`、`2094`、`2095`、`2096`、`2097`、`2098`、`2099`、`2100`、`2101`、`2102`、`2103`、`2104`、`2105`、`2106`、`2107`、`2108`、`2109`、`2110`、`2111`、`2112`、`2113`、`2114`、`2115`、`2116`、`2118`、`2119`、`2120`、`2121`、`2122`、`2123`、`2124`、`2125`、`2126`、`2127`、`2142`、`2162`、`2186`、`2191`、`2201`|
|2135|[`mars/boost/range/config.hpp`](../../../mars/boost/range/config.hpp)|模板头：config|`0187`、`0476`|`2050`、`2119`、`2120`、`2121`、`2122`、`2124`、`2125`、`2126`、`2131`、`2132`、`2136`、`2142`、`2151`、`2160`、`2167`、`2168`、`2170`、`2173`、`2175`、`2176`、`2181`、`2190`、`2192`、`2195`、`2198`、`2200`、`2201`、`2202`、`2203`、`2204`|
|2136|[`mars/boost/range/const_iterator.hpp`](../../../mars/boost/range/const_iterator.hpp)|模板头：range_const_iterator_helper|`cstddef`、`2135`、`2158`、`2193`、`2611`、`2615`、`utility`|`0073`、`0077`、`0497`、`2162`、`2176`、`2181`、`2188`|
|2137|[`mars/boost/range/const_reverse_iterator.hpp`](../../../mars/boost/range/const_reverse_iterator.hpp)|模板头：range_const_reverse_iterator|`2198`、`2615`|`2187`|
|2138|[`mars/boost/range/counting_range.hpp`](../../../mars/boost/range/counting_range.hpp)|模板头：counting_range|`boost/iterator/counting_iterator.hpp`、`0187`、`2181`、`2183`、`2204`|—|

## mars/boost/range/detail · Boost 模板与平台实现 / 区间算法 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2139|[`mars/boost/range/detail/any_iterator.hpp`](../../../mars/boost/range/detail/any_iterator.hpp)|模板头：is_const_reference|`0634`、`0800`、`1549`、`1552`、`2140`、`2141`、`2142`、`2576`、`2597`、`2615`、`2656`|`2127`|
|2140|[`mars/boost/range/detail/any_iterator_buffer.hpp`](../../../mars/boost/range/detail/any_iterator_buffer.hpp)|模板头：any_iterator_buffer|`0085`、`0086`、`1664`、`2337`|`2139`、`2141`|
|2141|[`mars/boost/range/detail/any_iterator_interface.hpp`](../../../mars/boost/range/detail/any_iterator_interface.hpp)|模板头：const_reference_type_generator|`0632`、`2140`、`2521`、`2525`、`2597`、`2611`、`2615`|`2139`、`2142`|
|2142|[`mars/boost/range/detail/any_iterator_wrapper.hpp`](../../../mars/boost/range/detail/any_iterator_wrapper.hpp)|模板头：any_incrementable_iterator_wrapper|`boost/cast.hpp`、`2134`、`2135`、`2141`|`2139`|
|2143|[`mars/boost/range/detail/as_literal.hpp`](../../../mars/boost/range/detail/as_literal.hpp)|模板头：as_literal|`2154`、`2182`|`2129`|
|2144|[`mars/boost/range/detail/begin.hpp`](../../../mars/boost/range/detail/begin.hpp)|模板头：range_begin<std_container_>|`0187`、`0476`、`2151`、`2181`|`2131`、`2154`|
|2145|[`mars/boost/range/detail/collection_traits.hpp`](../../../mars/boost/range/detail/collection_traits.hpp)|模板头：collection_traits|`1462`、`2146`、`2571`、`2595`|—|
|2146|[`mars/boost/range/detail/collection_traits_detail.hpp`](../../../mars/boost/range/detail/collection_traits_detail.hpp)|模板头：default_container_traits|`cstddef`、`0453`、`1462`、`1465`、`1474`、`1597`、`2571`、`2576`、`2578`、`2595`、`2612`、`2614`、`string`|`2145`|
|2147|[`mars/boost/range/detail/combine_cxx03.hpp`](../../../mars/boost/range/detail/combine_cxx03.hpp)|模板头：combined_result|`boost/iterator/zip_iterator.hpp`、`boost/preprocessor/control.hpp`、`list`、`0187`、`1595`、`1860`、`1862`、`1865`、`1885`、`1902`、`1904`、`1942`、`1961`、`1967`、`2017`、`2149`、`2150`、`2183`、`2615`、`2659`、`vector`|`2133`|
|2148|[`mars/boost/range/detail/combine_cxx11.hpp`](../../../mars/boost/range/detail/combine_cxx11.hpp)|模板头：combine|`boost/iterator/zip_iterator.hpp`、`fstream`、`2131`、`2176`、`2181`、`2183`|`2133`|
|2149|[`mars/boost/range/detail/combine_no_rvalue.hpp`](../../../mars/boost/range/detail/combine_no_rvalue.hpp)|模板头：combine_no_rvalue|—|`2147`|
|2150|[`mars/boost/range/detail/combine_rvalue.hpp`](../../../mars/boost/range/detail/combine_rvalue.hpp)|模板头：combine_rvalue|—|`2147`|
|2151|[`mars/boost/range/detail/common.hpp`](../../../mars/boost/range/detail/common.hpp)|模板头：range_helper|`cstddef`、`1446`、`1475`、`1480`、`1552`、`2135`、`2168`、`2605`|`2144`、`2154`、`2155`、`2156`、`2157`、`2160`、`2169`、`2172`|
|2152|[`mars/boost/range/detail/default_constructible_unary_fn.hpp`](../../../mars/boost/range/detail/default_constructible_unary_fn.hpp)|模板头：default_constructible_unary_fn_wrapper|`1475`、`1691`、`2561`|`2048`、`2059`|
|2153|[`mars/boost/range/detail/demote_iterator_traversal_tag.hpp`](../../../mars/boost/range/detail/demote_iterator_traversal_tag.hpp)|模板头：inner_demote_iterator_traversal_tag|`0632`|`2161`|
|2154|[`mars/boost/range/detail/detail_str.hpp`](../../../mars/boost/range/detail/detail_str.hpp)|模板头：range_iterator_<char_array_>|`0187`、`2144`、`2151`、`2157`、`2169`、`2172`、`2181`|`2143`|
|2155|[`mars/boost/range/detail/difference_type.hpp`](../../../mars/boost/range/detail/difference_type.hpp)|模板头：range_difference_type_<std_container_>|`0635`、`2151`|—|
|2156|[`mars/boost/range/detail/empty.hpp`](../../../mars/boost/range/detail/empty.hpp)|模板头：range_empty<std_container_>|`2151`|—|
|2157|[`mars/boost/range/detail/end.hpp`](../../../mars/boost/range/detail/end.hpp)|模板头：range_end<std_container_>|`0187`、`0476`、`2151`、`2160`、`2181`|`2154`、`2176`|
|2158|[`mars/boost/range/detail/extract_optional_type.hpp`](../../../mars/boost/range/detail/extract_optional_type.hpp)|模板头：extract_optional_type|`0187`、`1473`、`1870`|`2136`、`2190`|
|2159|[`mars/boost/range/detail/has_member_size.hpp`](../../../mars/boost/range/detail/has_member_size.hpp)|模板头：has_member_size_impl|`0378`、`0800`、`1446`、`2575`、`2590`|`2200`|
|2160|[`mars/boost/range/detail/implementation_help.hpp`](../../../mars/boost/range/detail/implementation_help.hpp)|模板头：boost_range_silence_warning|`cstddef`、`2135`、`2151`、`2599`、`string.h`、`wchar.h`|`2125`、`2126`、`2157`、`2176`|
|2161|[`mars/boost/range/detail/join_iterator.hpp`](../../../mars/boost/range/detail/join_iterator.hpp)|模板头：join_iterator_link|`iterator`、`0086`、`0634`、`0635`、`1662`、`2131`、`2153`、`2175`、`2176`、`2204`、`2521`、`2525`、`2611`、`2615`|`2186`|
|2162|[`mars/boost/range/detail/microsoft.hpp`](../../../mars/boost/range/detail/microsoft.hpp)|模板头：using_type_as_tag|`algorithm`、`boost/preprocessor/list/for_each.hpp`、`iterator`、`0086`、`0186`、`0632`、`0634`、`0635`、`1474`、`1475`、`1662`、`1870`、`1871`、`1884`、`1893`、`1976`、`1986`、`1997`、`2002`、`2016`、`2131`、`2134`、`2136`、`2173`、`2174`、`2175`、`2176`、`2181`、`2182`、`2190`、`2194`、`2196`、`2201`、`2204`、`2576`、`2599`、`2612`、`2650`、`2656`、`vector`|`2130`、`2188`|
|2163|[`mars/boost/range/detail/misc_concept.hpp`](../../../mars/boost/range/detail/misc_concept.hpp)|模板头：SameTypeConcept|`0186`|`2134`|
|2164|[`mars/boost/range/detail/msvc_has_iterator_workaround.hpp`](../../../mars/boost/range/detail/msvc_has_iterator_workaround.hpp)|模板头：has_iterator< ::boost::cb_details::iterator<Buff, Traits> >|—|`2190`|
|2165|[`mars/boost/range/detail/range_return.hpp`](../../../mars/boost/range/detail/range_return.hpp)|模板头：range_return|`2131`、`2176`、`2182`|`2063`、`2064`、`2074`、`2075`、`2076`、`2077`、`2083`、`2084`、`2086`、`2091`、`2094`、`2097`、`2102`、`2106`、`2107`、`2110`、`2114`、`2116`|
|2166|[`mars/boost/range/detail/remove_extent.hpp`](../../../mars/boost/range/detail/remove_extent.hpp)|模板头：select|`cstddef`、`0187`、`1462`、`1474`、`2599`|`2172`|
|2167|[`mars/boost/range/detail/safe_bool.hpp`](../../../mars/boost/range/detail/safe_bool.hpp)|模板头：safe_bool|`0187`、`2135`|`2183`|
|2168|[`mars/boost/range/detail/sfinae.hpp`](../../../mars/boost/range/detail/sfinae.hpp)|模板头：char_or_wchar_t_array_tag|`2135`、`2549`、`2571`、`utility`|`2151`|
|2169|[`mars/boost/range/detail/size_type.hpp`](../../../mars/boost/range/detail/size_type.hpp)|模板头：range_size_type_|`2151`|`2154`|
|2170|[`mars/boost/range/detail/sizer.hpp`](../../../mars/boost/range/detail/sizer.hpp)|模板头：sizer|`cstddef`、`2135`|—|
|2171|[`mars/boost/range/detail/str_types.hpp`](../../../mars/boost/range/detail/str_types.hpp)|模板头：range_mutable_iterator<T*>|`2181`、`2201`|`2128`、`2129`|
|2172|[`mars/boost/range/detail/value_type.hpp`](../../../mars/boost/range/detail/value_type.hpp)|模板头：range_value_type_<std_container_>|`0635`、`2151`、`2166`|`2154`|

## mars/boost/range · Boost 模板与平台实现 / 区间算法

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2173|[`mars/boost/range/difference_type.hpp`](../../../mars/boost/range/difference_type.hpp)|模板头：range_difference|`0635`、`0800`、`2135`、`2178`、`2181`、`2615`|`2063`、`2068`、`2069`、`2087`、`2119`、`2120`、`2121`、`2124`、`2125`、`2126`、`2162`、`2174`、`2183`、`2187`、`2201`、`2202`|
|2174|[`mars/boost/range/distance.hpp`](../../../mars/boost/range/distance.hpp)|模板头：range_difference<T>::type distance|`2131`、`2173`、`2176`|`2118`、`2162`、`2177`、`2191`|
|2175|[`mars/boost/range/empty.hpp`](../../../mars/boost/range/empty.hpp)|模板头：empty|`2131`、`2135`、`2176`|`0069`、`2161`、`2162`、`2177`|
|2176|[`mars/boost/range/end.hpp`](../../../mars/boost/range/end.hpp)|模板头：range_iterator<C>::type range_end|`2135`、`2136`、`2157`、`2160`、`2181`|`0049`、`0050`、`0051`、`0053`、`0054`、`0055`、`0056`、`0057`、`0058`、`0059`、`0060`、`0061`、`0064`、`0067`、`0069`、`0072`、`0073`、`0074`、`0077`、`2044`、`2049`、`2050`、`2053`、`2054`、`2064`、`2065`、`2066`、`2067`、`2068`、`2069`、`2071`、`2072`、`2073`、`2074`、`2075`、`2076`、`2077`、`2078`、`2079`、`2080`、`2081`、`2082`、`2083`、`2084`、`2085`、`2086`、`2087`、`2088`、`2089`、`2090`、`2091`、`2092`、`2093`、`2094`、`2095`、`2096`、`2097`、`2098`、`2099`、`2100`、`2101`、`2102`、`2103`、`2104`、`2105`、`2106`、`2107`、`2108`、`2109`、`2110`、`2111`、`2112`、`2113`、`2114`、`2115`、`2116`、`2118`、`2119`、`2120`、`2121`、`2122`、`2123`、`2124`、`2125`、`2126`、`2134`、`2148`、`2161`、`2162`、`2165`、`2174`、`2175`、`2177`、`2188`、`2191`、`2194`、`2200`|
|2177|[`mars/boost/range/functions.hpp`](../../../mars/boost/range/functions.hpp)|模板头：functions|`2131`、`2174`、`2175`、`2176`、`2194`、`2196`、`2200`|`2043`、`2183`|
|2178|[`mars/boost/range/has_range_iterator.hpp`](../../../mars/boost/range/has_range_iterator.hpp)|模板头：has_range_iterator_impl|`1446`、`1462`、`1473`、`2181`、`2615`、`2656`|`2173`、`2183`、`2187`、`2201`|
|2179|[`mars/boost/range/irange.hpp`](../../../mars/boost/range/irange.hpp)|模板头：integer_iterator|`0086`、`0634`、`2182`|—|
|2180|[`mars/boost/range/istream_range.hpp`](../../../mars/boost/range/istream_range.hpp)|模板头：istream_range|`iosfwd`、`iterator`、`0187`、`2182`|—|
|2181|[`mars/boost/range/iterator.hpp`](../../../mars/boost/range/iterator.hpp)|模板头：range_iterator|`1462`、`2135`、`2136`、`2190`、`2193`、`2576`、`2611`|`0072`、`0073`、`0074`、`2049`、`2105`、`2112`、`2118`、`2122`、`2124`、`2131`、`2132`、`2134`、`2138`、`2144`、`2148`、`2154`、`2157`、`2162`、`2171`、`2173`、`2176`、`2178`、`2183`、`2187`、`2192`、`2195`、`2197`、`2198`、`2203`、`2204`|
|2182|[`mars/boost/range/iterator_range.hpp`](../../../mars/boost/range/iterator_range.hpp)|模板头：iterator_range|`2183`、`2185`|`0621`、`2043`、`2044`、`2046`、`2048`、`2050`、`2051`、`2052`、`2053`、`2054`、`2055`、`2056`、`2057`、`2058`、`2059`、`2063`、`2066`、`2118`、`2128`、`2129`、`2143`、`2162`、`2165`、`2179`、`2180`、`2186`、`2202`|
|2183|[`mars/boost/range/iterator_range_core.hpp`](../../../mars/boost/range/iterator_range_core.hpp)|模板头：iterator_range_impl|`algorithm`、`cstddef`、`iterator`、`0086`、`0187`、`0476`、`0634`、`0635`、`1475`、`1549`、`1552`、`2070`、`2167`、`2173`、`2177`、`2178`、`2181`、`2569`、`2571`、`2573`、`2578`、`2586`、`2595`、`2599`、`2656`|`0064`、`0068`、`0069`、`0071`、`0072`、`0073`、`0074`、`0077`、`0639`、`0641`、`0642`、`0649`、`2049`、`2060`、`2119`、`2127`、`2133`、`2138`、`2147`、`2148`、`2182`、`2184`、`2185`|
|2184|[`mars/boost/range/iterator_range_hash.hpp`](../../../mars/boost/range/iterator_range_hash.hpp)|模板头：hash_value|`0522`、`2183`|—|
|2185|[`mars/boost/range/iterator_range_io.hpp`](../../../mars/boost/range/iterator_range_io.hpp)|模板头：iterator_range_io|`algorithm`、`cstddef`、`iterator`、`0187`、`0476`、`2183`、`ostream`、`ostream.h`|`2182`|
|2186|[`mars/boost/range/join.hpp`](../../../mars/boost/range/join.hpp)|模板头：joined_type|`0187`、`2134`、`2161`、`2182`|—|
|2187|[`mars/boost/range/metafunctions.hpp`](../../../mars/boost/range/metafunctions.hpp)|模板头：metafunctions|`2132`、`2137`、`2173`、`2178`、`2181`、`2192`、`2195`、`2197`、`2198`、`2199`、`2201`、`2204`|`2043`|
|2188|[`mars/boost/range/mfc.hpp`](../../../mars/boost/range/mfc.hpp)|模板头：mfc_ptr_array_iterator_super|`afx.h`、`afxcoll.h`、`cstddef`、`0086`、`0631`、`0632`、`0634`、`0638`、`1475`、`2130`、`2131`、`2136`、`2162`、`2176`、`2576`、`2614`、`2650`、`tchar.h`、`utility`|`2189`|
|2189|[`mars/boost/range/mfc_map.hpp`](../../../mars/boost/range/mfc_map.hpp)|模板头：select_first< CMap<KEY, ARG_KEY, VALUE, ARG_VALUE> >|`2052`、`2188`|—|
|2190|[`mars/boost/range/mutable_iterator.hpp`](../../../mars/boost/range/mutable_iterator.hpp)|模板头：range_mutable_iterator|`cstddef`、`0635`、`2135`、`2158`、`2164`、`2193`、`2615`、`utility`|`0497`、`2162`、`2181`|
|2191|[`mars/boost/range/numeric.hpp`](../../../mars/boost/range/numeric.hpp)|模板头：accumulate|`0086`、`0187`、`2131`、`2132`、`2134`、`2174`、`2176`、`2200`、`numeric`|—|
|2192|[`mars/boost/range/pointer.hpp`](../../../mars/boost/range/pointer.hpp)|模板头：range_pointer|`0635`、`2135`、`2181`|`2187`|
|2193|[`mars/boost/range/range_fwd.hpp`](../../../mars/boost/range/range_fwd.hpp)|模板头：range_fwd|—|`2136`、`2181`、`2190`|
|2194|[`mars/boost/range/rbegin.hpp`](../../../mars/boost/range/rbegin.hpp)|模板头：range_reverse_iterator<C>::type rbegin|`2176`、`2198`|`2162`、`2177`|
|2195|[`mars/boost/range/reference.hpp`](../../../mars/boost/range/reference.hpp)|模板头：range_reference|`0635`、`2135`、`2181`|`2052`、`2060`、`2127`、`2187`、`2202`|
|2196|[`mars/boost/range/rend.hpp`](../../../mars/boost/range/rend.hpp)|模板头：range_reverse_iterator<C>::type rend|`2131`、`2198`|`2162`、`2177`|
|2197|[`mars/boost/range/result_iterator.hpp`](../../../mars/boost/range/result_iterator.hpp)|模板头：range_result_iterator|`2181`|`2187`|
|2198|[`mars/boost/range/reverse_iterator.hpp`](../../../mars/boost/range/reverse_iterator.hpp)|模板头：range_reverse_iterator|`0637`、`2135`、`2181`、`2615`|`2137`、`2187`、`2194`、`2196`、`2199`|
|2199|[`mars/boost/range/reverse_result_iterator.hpp`](../../../mars/boost/range/reverse_result_iterator.hpp)|模板头：range_reverse_result_iterator|`2198`|`2187`|
|2200|[`mars/boost/range/size.hpp`](../../../mars/boost/range/size.hpp)|模板头：range_calculate_size|`0086`、`0378`、`2131`、`2135`、`2159`、`2176`、`2201`、`2649`|`2050`、`2177`、`2191`|
|2201|[`mars/boost/range/size_type.hpp`](../../../mars/boost/range/size_type.hpp)|模板头：has_size_type|`cstddef`、`2134`、`2135`、`2173`、`2178`、`2608`、`2611`、`2656`、`utility`|`2046`、`2056`、`2162`、`2171`、`2187`、`2200`、`2202`|
|2202|[`mars/boost/range/sub_range.hpp`](../../../mars/boost/range/sub_range.hpp)|模板头：sub_range_base|`0086`、`0476`、`2070`、`2135`、`2173`、`2182`、`2195`、`2201`、`2204`、`2597`、`2615`|`2043`|
|2203|[`mars/boost/range/traversal.hpp`](../../../mars/boost/range/traversal.hpp)|模板头：range_traversal|`0635`、`2135`、`2181`|`2050`|
|2204|[`mars/boost/range/value_type.hpp`](../../../mars/boost/range/value_type.hpp)|模板头：range_value|`0635`、`2135`、`2181`|`0062`、`0074`、`0621`、`2052`、`2053`、`2054`、`2060`、`2064`、`2090`、`2107`、`2123`、`2127`、`2134`、`2138`、`2161`、`2162`、`2187`、`2202`|

## mars/boost/ratio · Boost 模板与平台实现 / ratio

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2205|[`mars/boost/ratio/config.hpp`](../../../mars/boost/ratio/config.hpp)|模板头：config|`0187`、`0378`、`0806`、`1446`、`2337`|`2210`、`2212`、`2213`|

## mars/boost/ratio/detail/mpl · Boost 模板与平台实现 / ratio / 内部实现 / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2206|[`mars/boost/ratio/detail/mpl/abs.hpp`](../../../mars/boost/ratio/detail/mpl/abs.hpp)|模板头：abs_tag|`0837`、`0847`、`0878`、`0889`、`1482`|`2207`、`2208`、`2210`、`2212`|
|2207|[`mars/boost/ratio/detail/mpl/gcd.hpp`](../../../mars/boost/ratio/detail/mpl/gcd.hpp)|模板头：gcd_tag|`0378`、`0828`、`0837`、`0847`、`0878`、`0879`、`0889`、`1482`、`2206`|`2212`|
|2208|[`mars/boost/ratio/detail/mpl/lcm.hpp`](../../../mars/boost/ratio/detail/mpl/lcm.hpp)|模板头：lcm_tag|`0378`、`0828`、`0837`、`0847`、`0878`、`0879`、`0889`、`1482`、`2206`|`2212`|
|2209|[`mars/boost/ratio/detail/mpl/sign.hpp`](../../../mars/boost/ratio/detail/mpl/sign.hpp)|模板头：sign_tag|`0837`、`0847`、`0878`、`0889`、`1482`|`2210`、`2212`|

## mars/boost/ratio/detail · Boost 模板与平台实现 / ratio / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2210|[`mars/boost/ratio/detail/overflow_helpers.hpp`](../../../mars/boost/ratio/detail/overflow_helpers.hpp)|模板头：br_add<X, Y, 1>|`climits`、`cstdlib`、`limits`、`0332`、`0378`、`0540`、`2205`、`2206`、`2209`、`2566`|`0169`、`2212`|

## mars/boost/ratio/mpl · Boost 模板与平台实现 / ratio / 模板元编程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2211|[`mars/boost/ratio/mpl/rational_c_tag.hpp`](../../../mars/boost/ratio/mpl/rational_c_tag.hpp)|模板头：rational_c_tag|`1480`|`2212`|

## mars/boost/ratio · Boost 模板与平台实现 / ratio

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2212|[`mars/boost/ratio/ratio.hpp`](../../../mars/boost/ratio/ratio.hpp)|模板头：ratio|`climits`、`cstdlib`、`limits`、`0332`、`0378`、`0540`、`2205`、`2206`、`2207`、`2208`、`2209`、`2210`、`2211`、`2213`、`2214`、`2566`|`0172`|
|2213|[`mars/boost/ratio/ratio_fwd.hpp`](../../../mars/boost/ratio/ratio_fwd.hpp)|模板头：ratio_fwd|`2205`|`2212`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2214|[`mars/boost/rational.hpp`](../../../mars/boost/rational.hpp)|模板头：bad_rational|`cstddef`、`cstdlib`、`iomanip`、`ios`、`istream`、`limits`、`0086`、`0150`、`0187`、`0476`、`0534`、`1688`、`2337`、`2507`、`ostream`、`sstream`、`stdexcept`、`string`|`2212`|
|2215|[`mars/boost/ref.hpp`](../../../mars/boost/ref.hpp)|模板头：ref|`0338`|`0135`、`0517`、`0599`、`0621`、`2078`、`2235`、`2240`、`2257`、`2512`、`2794`、`3454`|
|2216|[`mars/boost/scoped_array.hpp`](../../../mars/boost/scoped_array.hpp)|模板头：scoped_array|`2332`|`0735`、`0736`、`0737`、`2262`、`2432`、`2439`|
|2217|[`mars/boost/scoped_ptr.hpp`](../../../mars/boost/scoped_ptr.hpp)|模板头：scoped_ptr|`2333`|`2225`、`2237`、`2262`|
|2218|[`mars/boost/shared_array.hpp`](../../../mars/boost/shared_array.hpp)|模板头：shared_array|`2334`|`2262`|
|2219|[`mars/boost/shared_ptr.hpp`](../../../mars/boost/shared_ptr.hpp)|模板头：shared_ptr|`2335`|`0409`、`0420`、`0433`、`0481`、`0487`、`0488`、`0497`、`0498`、`0601`、`0602`、`0605`、`0733`、`0745`、`2221`、`2222`、`2223`、`2253`、`2254`、`2255`、`2258`、`2259`、`2262`、`2323`、`2376`、`2413`、`2432`、`2470`、`2489`、`2664`|
|2220|[`mars/boost/signals2.hpp`](../../../mars/boost/signals2.hpp)|模板头：signals2|`2222`、`2223`、`2244`、`2246`、`2253`、`2254`、`2256`|`0026`、`0029`、`0032`、`2728`、`2851`、`3419`、`3439`、`3455`、`3459`、`3463`、`3482`、`3489`、`3491`|

## mars/boost/signals2 · Boost 模板与平台实现 / signals2

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2221|[`mars/boost/signals2/connection.hpp`](../../../mars/boost/signals2/connection.hpp)|模板头：garbage_collecting_lock|`0501`、`1446`、`1664`、`2219`、`2224`、`2229`、`2241`、`2257`、`2694`|`2237`、`2238`、`2253`、`2254`|
|2222|[`mars/boost/signals2/deconstruct.hpp`](../../../mars/boost/signals2/deconstruct.hpp)|模板头：postconstructor_invoker|`cstddef`、`0187`、`2219`、`2529`、`2611`、`2618`、`new`|`2220`|
|2223|[`mars/boost/signals2/deconstruct_ptr.hpp`](../../../mars/boost/signals2/deconstruct_ptr.hpp)|模板头：predestructing_deleter|`0086`、`0152`、`0336`、`2219`、`2249`、`2250`|`2220`|

## mars/boost/signals2/detail · Boost 模板与平台实现 / signals2 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2224|[`mars/boost/signals2/detail/auto_buffer.hpp`](../../../mars/boost/signals2/detail/auto_buffer.hpp)|模板头：store_n_objects|`algorithm`、`cstring`、`iterator`、`0086`、`0476`、`0635`、`0637`、`1475`、`1661`、`2338`、`2528`、`2529`、`2554`、`2556`、`2560`、`2561`、`2563`、`memory`、`stdexcept`|`2221`、`2237`|
|2225|[`mars/boost/signals2/detail/foreign_ptr.hpp`](../../../mars/boost/signals2/detail/foreign_ptr.hpp)|模板头：weak_ptr_traits|`algorithm`、`0086`、`0187`、`2217`、`2264`、`2660`、`memory`|`2258`|
|2226|[`mars/boost/signals2/detail/lwm_nop.hpp`](../../../mars/boost/signals2/detail/lwm_nop.hpp)|模板头：mutex|`2244`|`2247`|
|2227|[`mars/boost/signals2/detail/lwm_pthreads.hpp`](../../../mars/boost/signals2/detail/lwm_pthreads.hpp)|模板头：mutex|`0086`、`pthread.h`|`2247`|
|2228|[`mars/boost/signals2/detail/lwm_win32_cs.hpp`](../../../mars/boost/signals2/detail/lwm_win32_cs.hpp)|模板头：critical_section|`0086`、`1850`、`windows.h`|`2247`|
|2229|[`mars/boost/signals2/detail/null_output_iterator.hpp`](../../../mars/boost/signals2/detail/null_output_iterator.hpp)|模板头：does_nothing|`0521`|`2221`|
|2230|[`mars/boost/signals2/detail/preprocessed_arg_type.hpp`](../../../mars/boost/signals2/detail/preprocessed_arg_type.hpp)|模板头：std_functional_base|`1967`、`2236`|`2251`、`2252`|
|2231|[`mars/boost/signals2/detail/preprocessed_arg_type_template.hpp`](../../../mars/boost/signals2/detail/preprocessed_arg_type_template.hpp)|模板头：preprocessed_arg_type_template|—|—|
|2232|[`mars/boost/signals2/detail/replace_slot_function.hpp`](../../../mars/boost/signals2/detail/replace_slot_function.hpp)|模板头：replace_slot_function|`2258`|`2254`|
|2233|[`mars/boost/signals2/detail/result_type_wrapper.hpp`](../../../mars/boost/signals2/detail/result_type_wrapper.hpp)|模板头：void_type|`0187`|`2254`|
|2234|[`mars/boost/signals2/detail/signal_template.hpp`](../../../mars/boost/signals2/detail/signal_template.hpp)|模板头：slot_invoker|—|`2260`|
|2235|[`mars/boost/signals2/detail/signals_common.hpp`](../../../mars/boost/signals2/detail/signals_common.hpp)|模板头：is_signal|`1446`、`1475`、`2215`、`2255`、`2574`|`2240`、`2254`、`2257`|
|2236|[`mars/boost/signals2/detail/signals_common_macros.hpp`](../../../mars/boost/signals2/detail/signals_common_macros.hpp)|模板头：signals_common_macros|`0187`|`2230`、`2254`、`2257`|
|2237|[`mars/boost/signals2/detail/slot_call_iterator.hpp`](../../../mars/boost/signals2/detail/slot_call_iterator.hpp)|模板头：slot_call_iterator_cache|`0083`、`0086`、`0634`、`1689`、`2217`、`2221`、`2224`、`2241`、`2258`、`2521`、`2525`、`2694`|`2254`|
|2238|[`mars/boost/signals2/detail/slot_groups.hpp`](../../../mars/boost/signals2/detail/slot_groups.hpp)|模板头：group_key|`list`、`map`、`1689`、`2221`、`utility`|`2254`|
|2239|[`mars/boost/signals2/detail/slot_template.hpp`](../../../mars/boost/signals2/detail/slot_template.hpp)|模板头：slot|—|`2261`|
|2240|[`mars/boost/signals2/detail/tracked_objects_visitor.hpp`](../../../mars/boost/signals2/detail/tracked_objects_visitor.hpp)|模板头：tracked_objects_visitor|`1446`、`2215`、`2235`、`2258`、`2259`、`2586`、`2595`、`2614`、`2650`|`2257`|
|2241|[`mars/boost/signals2/detail/unique_lock.hpp`](../../../mars/boost/signals2/detail/unique_lock.hpp)|模板头：unique_lock|`1664`|`2221`、`2237`、`2254`|
|2242|[`mars/boost/signals2/detail/variadic_arg_type.hpp`](../../../mars/boost/signals2/detail/variadic_arg_type.hpp)|模板头：variadic_arg_type<0, T, Args...>|`functional`|`2243`、`2260`、`2261`|
|2243|[`mars/boost/signals2/detail/variadic_slot_invoker.hpp`](../../../mars/boost/signals2/detail/variadic_slot_invoker.hpp)|模板头：unsigned_meta_array|`1590`、`2242`、`2512`、`tuple`|`2260`|

## mars/boost/signals2 · Boost 模板与平台实现 / signals2

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2244|[`mars/boost/signals2/dummy_mutex.hpp`](../../../mars/boost/signals2/dummy_mutex.hpp)|模板头：dummy_mutex|—|`2220`、`2226`|
|2245|[`mars/boost/signals2/expired_slot.hpp`](../../../mars/boost/signals2/expired_slot.hpp)|模板头：expired_slot|`2264`|`2246`、`2248`、`2258`|
|2246|[`mars/boost/signals2/last_value.hpp`](../../../mars/boost/signals2/last_value.hpp)|模板头：no_slots_error|`1689`、`2245`、`2507`、`stdexcept`|`2220`|
|2247|[`mars/boost/signals2/mutex.hpp`](../../../mars/boost/signals2/mutex.hpp)|模板头：mutex|`0187`、`2226`、`2227`、`2228`|`2254`|
|2248|[`mars/boost/signals2/optional_last_value.hpp`](../../../mars/boost/signals2/optional_last_value.hpp)|模板头：optional_last_value|`1689`、`2245`|`2254`|
|2249|[`mars/boost/signals2/postconstructible.hpp`](../../../mars/boost/signals2/postconstructible.hpp)|模板头：postconstructible|—|`2223`|
|2250|[`mars/boost/signals2/predestructible.hpp`](../../../mars/boost/signals2/predestructible.hpp)|模板头：predestructible|—|`2223`|
|2251|[`mars/boost/signals2/preprocessed_signal.hpp`](../../../mars/boost/signals2/preprocessed_signal.hpp)|模板头：signal|`1858`、`1870`、`1881`、`1915`、`1967`、`2230`、`2525`、`2605`、`2656`|`2254`|
|2252|[`mars/boost/signals2/preprocessed_slot.hpp`](../../../mars/boost/signals2/preprocessed_slot.hpp)|模板头：slot|`1967`、`2230`、`2550`|`2257`|
|2253|[`mars/boost/signals2/shared_connection_block.hpp`](../../../mars/boost/signals2/shared_connection_block.hpp)|模板头：shared_connection_block|`2219`、`2221`、`2694`|`2220`|
|2254|[`mars/boost/signals2/signal.hpp`](../../../mars/boost/signals2/signal.hpp)|模板头：swap|`algorithm`、`functional`、`0086`、`0187`、`0501`、`1474`、`1664`、`2219`、`2221`、`2232`、`2233`、`2235`、`2236`、`2237`、`2238`、`2241`、`2247`、`2248`、`2251`、`2257`、`2260`|`2220`、`2256`|
|2255|[`mars/boost/signals2/signal_base.hpp`](../../../mars/boost/signals2/signal_base.hpp)|模板头：signal_base|`1664`、`2219`|`2235`、`2258`|
|2256|[`mars/boost/signals2/signal_type.hpp`](../../../mars/boost/signals2/signal_type.hpp)|模板头：signal_type|`1693`、`2254`、`2586`|`2220`|
|2257|[`mars/boost/signals2/slot.hpp`](../../../mars/boost/signals2/slot.hpp)|模板头：slot|`0133`、`0187`、`0501`、`1474`、`2215`、`2235`、`2236`、`2240`、`2252`、`2258`、`2261`、`2693`、`2694`|`2221`、`2254`|
|2258|[`mars/boost/signals2/slot_base.hpp`](../../../mars/boost/signals2/slot_base.hpp)|模板头：lock_weak_ptr_visitor|`2219`、`2225`、`2245`、`2255`、`2669`、`2690`、`2694`、`vector`|`2232`、`2237`、`2240`、`2257`|
|2259|[`mars/boost/signals2/trackable.hpp`](../../../mars/boost/signals2/trackable.hpp)|模板头：trackable_pointee|`0086`、`2219`、`2694`|`2240`|
|2260|[`mars/boost/signals2/variadic_signal.hpp`](../../../mars/boost/signals2/variadic_signal.hpp)|模板头：variadic_extended_signature<R (Args...)>|`1881`、`2234`、`2242`、`2243`、`2550`、`2605`、`2656`|`2254`|
|2261|[`mars/boost/signals2/variadic_slot.hpp`](../../../mars/boost/signals2/variadic_slot.hpp)|模板头：variadic_slot|`2239`、`2242`|`2257`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2262|[`mars/boost/smart_ptr.hpp`](../../../mars/boost/smart_ptr.hpp)|模板头：smart_ptr|`0187`、`0477`、`0555`、`0757`、`2216`、`2217`、`2218`、`2219`、`2694`|—|

## mars/boost/smart_ptr · Boost 模板与平台实现 / 指针所有权

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2263|[`mars/boost/smart_ptr/allocate_shared_array.hpp`](../../../mars/boost/smart_ptr/allocate_shared_array.hpp)|模板头：allocate_shared|`2266`、`2311`|`2327`|
|2264|[`mars/boost/smart_ptr/bad_weak_ptr.hpp`](../../../mars/boost/smart_ptr/bad_weak_ptr.hpp)|模板头：bad_weak_ptr|`exception`|`2225`、`2245`、`2285`|

## mars/boost/smart_ptr/detail · Boost 模板与平台实现 / 指针所有权 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2265|[`mars/boost/smart_ptr/detail/array_allocator.hpp`](../../../mars/boost/smart_ptr/detail/array_allocator.hpp)|模板头：ms_init_tag|`0078`、`2267`、`2268`、`2529`|`2266`|
|2266|[`mars/boost/smart_ptr/detail/array_count_impl.hpp`](../../../mars/boost/smart_ptr/detail/array_count_impl.hpp)|模板头：sp_counted_impl_pda<P, ms_in_allocator_tag, A>|`2265`、`2307`|`2263`、`2328`|
|2267|[`mars/boost/smart_ptr/detail/array_traits.hpp`](../../../mars/boost/smart_ptr/detail/array_traits.hpp)|模板头：array_base|`2612`|`2265`|
|2268|[`mars/boost/smart_ptr/detail/array_utility.hpp`](../../../mars/boost/smart_ptr/detail/array_utility.hpp)|模板头：ms_destroy|`0187`、`2561`、`2563`、`memory`|`2265`|
|2269|[`mars/boost/smart_ptr/detail/atomic_count.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count.hpp)|模板头：atomic_count|`0187`、`2270`、`2271`、`2272`、`2273`、`2275`、`2276`、`2277`、`2278`、`2310`|`2326`|
|2270|[`mars/boost/smart_ptr/detail/atomic_count_gcc.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_gcc.hpp)|模板头：atomic_count|`bits/atomicity.h`、`ext/atomicity.h`|`2269`|
|2271|[`mars/boost/smart_ptr/detail/atomic_count_gcc_x86.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_gcc_x86.hpp)|模板头：atomic_count|—|`2269`|
|2272|[`mars/boost/smart_ptr/detail/atomic_count_nt.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_nt.hpp)|模板头：atomic_count|—|`2269`|
|2273|[`mars/boost/smart_ptr/detail/atomic_count_pt.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_pt.hpp)|模板头：atomic_count|`0086`、`pthread.h`|`2269`|
|2274|[`mars/boost/smart_ptr/detail/atomic_count_solaris.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_solaris.hpp)|模板头：atomic_count|`atomic.h`|—|
|2275|[`mars/boost/smart_ptr/detail/atomic_count_spin.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_spin.hpp)|模板头：atomic_count|`2317`|`2269`|
|2276|[`mars/boost/smart_ptr/detail/atomic_count_std_atomic.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_std_atomic.hpp)|模板头：atomic_count|`atomic`、`cstdint`|`2269`|
|2277|[`mars/boost/smart_ptr/detail/atomic_count_sync.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_sync.hpp)|模板头：atomic_count|`ia64intrin.h`|`2269`|
|2278|[`mars/boost/smart_ptr/detail/atomic_count_win32.hpp`](../../../mars/boost/smart_ptr/detail/atomic_count_win32.hpp)|模板头：atomic_count|`2312`|`2269`|
|2279|[`mars/boost/smart_ptr/detail/lightweight_mutex.hpp`](../../../mars/boost/smart_ptr/detail/lightweight_mutex.hpp)|模板头：lightweight_mutex|`0187`、`2280`、`2281`、`2282`|`0455`、`2284`|
|2280|[`mars/boost/smart_ptr/detail/lwm_nop.hpp`](../../../mars/boost/smart_ptr/detail/lwm_nop.hpp)|模板头：lightweight_mutex|—|`2279`|
|2281|[`mars/boost/smart_ptr/detail/lwm_pthreads.hpp`](../../../mars/boost/smart_ptr/detail/lwm_pthreads.hpp)|模板头：lightweight_mutex|`0086`、`pthread.h`|`2279`|
|2282|[`mars/boost/smart_ptr/detail/lwm_win32_cs.hpp`](../../../mars/boost/smart_ptr/detail/lwm_win32_cs.hpp)|模板头：critical_section|`1732`、`windows.h`|`2279`|
|2283|[`mars/boost/smart_ptr/detail/operator_bool.hpp`](../../../mars/boost/smart_ptr/detail/operator_bool.hpp)|模板头：() const|—|`2325`、`2332`、`2333`、`2334`、`2335`|
|2284|[`mars/boost/smart_ptr/detail/quick_allocator.hpp`](../../../mars/boost/smart_ptr/detail/quick_allocator.hpp)|模板头：freeblock|`cstddef`、`0187`、`2279`、`2529`、`2618`、`new`|`2307`|
|2285|[`mars/boost/smart_ptr/detail/shared_count.hpp`](../../../mars/boost/smart_ptr/detail/shared_count.hpp)|模板头：sp_nothrow_tag|`functional`、`0152`、`0187`、`0222`、`0329`、`0476`、`2264`、`2287`、`2307`、`2308`、`2507`、`new`|`2334`、`2335`、`2336`|
|2286|[`mars/boost/smart_ptr/detail/sp_convertible.hpp`](../../../mars/boost/smart_ptr/detail/sp_convertible.hpp)|模板头：sp_convertible|`cstddef`、`0187`|`2325`、`2335`|
|2287|[`mars/boost/smart_ptr/detail/sp_counted_base.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base.hpp)|模板头：sp_counted_base|`0187`、`2288`、`2289`、`2290`、`2291`、`2293`、`2294`、`2295`、`2296`、`2297`、`2298`、`2299`、`2300`、`2302`、`2303`、`2304`、`2305`、`2306`、`2310`|`2285`、`2307`|
|2288|[`mars/boost/smart_ptr/detail/sp_counted_base_acc_ia64.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_acc_ia64.hpp)|模板头：sp_counted_base|`machine/sys/inline.h`、`0459`|`2287`|
|2289|[`mars/boost/smart_ptr/detail/sp_counted_base_aix.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_aix.hpp)|模板头：sp_counted_base|`builtins.h`、`0459`、`sys/atomic_op.h`|`2287`|
|2290|[`mars/boost/smart_ptr/detail/sp_counted_base_clang.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_clang.hpp)|模板头：sp_counted_base|`0378`、`0459`|`2287`|
|2291|[`mars/boost/smart_ptr/detail/sp_counted_base_cw_ppc.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_cw_ppc.hpp)|模板头：atomic_increment|`0459`|`2287`|
|2292|[`mars/boost/smart_ptr/detail/sp_counted_base_cw_x86.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_cw_x86.hpp)|模板头：atomic_exchange_and_add|`0459`|—|
|2293|[`mars/boost/smart_ptr/detail/sp_counted_base_gcc_ia64.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_gcc_ia64.hpp)|模板头：sp_counted_base|`0459`|`2287`|
|2294|[`mars/boost/smart_ptr/detail/sp_counted_base_gcc_mips.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_gcc_mips.hpp)|模板头：sp_counted_base|`0459`|`2287`|
|2295|[`mars/boost/smart_ptr/detail/sp_counted_base_gcc_ppc.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_gcc_ppc.hpp)|模板头：sp_counted_base|`0459`|`2287`|
|2296|[`mars/boost/smart_ptr/detail/sp_counted_base_gcc_sparc.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_gcc_sparc.hpp)|模板头：sp_counted_base|`inttypes.h`、`0459`|`2287`|
|2297|[`mars/boost/smart_ptr/detail/sp_counted_base_gcc_x86.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_gcc_x86.hpp)|模板头：sp_counted_base|`0459`|`2287`|
|2298|[`mars/boost/smart_ptr/detail/sp_counted_base_nt.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_nt.hpp)|模板头：sp_counted_base|`0459`|`2287`|
|2299|[`mars/boost/smart_ptr/detail/sp_counted_base_pt.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_pt.hpp)|模板头：sp_counted_base|`0086`、`0459`、`pthread.h`|`2287`|
|2300|[`mars/boost/smart_ptr/detail/sp_counted_base_snc_ps3.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_snc_ps3.hpp)|模板头：sp_counted_base|`inttypes.h`、`0459`|`2287`|
|2301|[`mars/boost/smart_ptr/detail/sp_counted_base_solaris.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_solaris.hpp)|模板头：sp_counted_base|`atomic.h`、`0459`|—|
|2302|[`mars/boost/smart_ptr/detail/sp_counted_base_spin.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_spin.hpp)|模板头：sp_counted_base|`0459`、`2317`|`2287`|
|2303|[`mars/boost/smart_ptr/detail/sp_counted_base_std_atomic.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_std_atomic.hpp)|模板头：sp_counted_base|`atomic`、`cstdint`、`0459`|`2287`|
|2304|[`mars/boost/smart_ptr/detail/sp_counted_base_sync.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_sync.hpp)|模板头：sp_counted_base|`ia64intrin.h`、`limits.h`、`0459`|`2287`|
|2305|[`mars/boost/smart_ptr/detail/sp_counted_base_vacpp_ppc.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_vacpp_ppc.hpp)|模板头：sp_counted_base|`0459`|`2287`|
|2306|[`mars/boost/smart_ptr/detail/sp_counted_base_w32.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_base_w32.hpp)|模板头：sp_counted_base|`0459`、`0476`、`2312`|`2287`|
|2307|[`mars/boost/smart_ptr/detail/sp_counted_impl.hpp`](../../../mars/boost/smart_ptr/detail/sp_counted_impl.hpp)|模板头：sp_counted_impl_p|`cstddef`、`0152`、`0187`、`2284`、`2287`、`memory`|`2266`、`2285`|
|2308|[`mars/boost/smart_ptr/detail/sp_disable_deprecated.hpp`](../../../mars/boost/smart_ptr/detail/sp_disable_deprecated.hpp)|模板头：sp_disable_deprecated|`0187`|`2285`、`2333`、`2335`|
|2309|[`mars/boost/smart_ptr/detail/sp_forward.hpp`](../../../mars/boost/smart_ptr/detail/sp_forward.hpp)|模板头：sp_forward|`0187`|`2329`|
|2310|[`mars/boost/smart_ptr/detail/sp_has_sync.hpp`](../../../mars/boost/smart_ptr/detail/sp_has_sync.hpp)|模板头：sp_has_sync|—|`2269`、`2287`、`2314`|
|2311|[`mars/boost/smart_ptr/detail/sp_if_array.hpp`](../../../mars/boost/smart_ptr/detail/sp_if_array.hpp)|模板头：sp_if_array<T[]>|`2335`|`2263`、`2328`|
|2312|[`mars/boost/smart_ptr/detail/sp_interlocked.hpp`](../../../mars/boost/smart_ptr/detail/sp_interlocked.hpp)|模板头：sp_interlocked|`intrin.h`、`0187`、`windows.h`|`2278`、`2306`、`2321`|
|2313|[`mars/boost/smart_ptr/detail/sp_nullptr_t.hpp`](../../../mars/boost/smart_ptr/detail/sp_nullptr_t.hpp)|模板头：sp_nullptr_t|`cstddef`、`0187`|`2325`、`2332`、`2333`、`2334`、`2335`|
|2314|[`mars/boost/smart_ptr/detail/spinlock.hpp`](../../../mars/boost/smart_ptr/detail/spinlock.hpp)|模板头：spinlock|`0187`、`2310`、`2315`、`2316`、`2318`、`2319`、`2320`、`2321`|`2317`|
|2315|[`mars/boost/smart_ptr/detail/spinlock_gcc_arm.hpp`](../../../mars/boost/smart_ptr/detail/spinlock_gcc_arm.hpp)|模板头：spinlock|`2322`|`2314`|
|2316|[`mars/boost/smart_ptr/detail/spinlock_nt.hpp`](../../../mars/boost/smart_ptr/detail/spinlock_nt.hpp)|模板头：spinlock|`0086`|`2314`|
|2317|[`mars/boost/smart_ptr/detail/spinlock_pool.hpp`](../../../mars/boost/smart_ptr/detail/spinlock_pool.hpp)|模板头：spinlock_pool|`cstddef`、`0187`、`2314`|`2275`、`2302`、`2335`|
|2318|[`mars/boost/smart_ptr/detail/spinlock_pt.hpp`](../../../mars/boost/smart_ptr/detail/spinlock_pt.hpp)|模板头：spinlock|`pthread.h`|`2314`|
|2319|[`mars/boost/smart_ptr/detail/spinlock_std_atomic.hpp`](../../../mars/boost/smart_ptr/detail/spinlock_std_atomic.hpp)|模板头：spinlock|`atomic`、`2322`|`2314`|
|2320|[`mars/boost/smart_ptr/detail/spinlock_sync.hpp`](../../../mars/boost/smart_ptr/detail/spinlock_sync.hpp)|模板头：spinlock|`ia64intrin.h`、`2322`|`2314`|
|2321|[`mars/boost/smart_ptr/detail/spinlock_w32.hpp`](../../../mars/boost/smart_ptr/detail/spinlock_w32.hpp)|模板头：spinlock|`2312`、`2322`|`2314`|
|2322|[`mars/boost/smart_ptr/detail/yield_k.hpp`](../../../mars/boost/smart_ptr/detail/yield_k.hpp)|模板头：yield|`_mingw.h`、`0187`、`1732`、`sched.h`、`thread`、`time.h`、`windows.h`|`2315`、`2319`、`2320`、`2321`|

## mars/boost/smart_ptr · Boost 模板与平台实现 / 指针所有权

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2323|[`mars/boost/smart_ptr/enable_shared_from_raw.hpp`](../../../mars/boost/smart_ptr/enable_shared_from_raw.hpp)|模板头：enable_shared_from_raw|`0086`、`0187`、`0476`、`2219`、`2694`|—|
|2324|[`mars/boost/smart_ptr/enable_shared_from_this.hpp`](../../../mars/boost/smart_ptr/enable_shared_from_this.hpp)|模板头：enable_shared_from_this|`0086`、`0187`、`2335`、`2336`|`0477`|
|2325|[`mars/boost/smart_ptr/intrusive_ptr.hpp`](../../../mars/boost/smart_ptr/intrusive_ptr.hpp)|模板头：intrusive_ptr|`iosfwd`、`0086`、`0187`、`0221`、`0476`、`2283`、`2286`、`2313`、`ostream`|`0555`|
|2326|[`mars/boost/smart_ptr/intrusive_ref_counter.hpp`](../../../mars/boost/smart_ptr/intrusive_ref_counter.hpp)|模板头：thread_unsafe_counter|`0187`、`2269`|`2763`|
|2327|[`mars/boost/smart_ptr/make_shared.hpp`](../../../mars/boost/smart_ptr/make_shared.hpp)|模板头：make_shared|`2263`、`2328`、`2329`|`0757`、`2358`、`2359`、`2361`、`2376`、`2432`|
|2328|[`mars/boost/smart_ptr/make_shared_array.hpp`](../../../mars/boost/smart_ptr/make_shared_array.hpp)|模板头：make_shared|`2266`、`2311`|`2327`|
|2329|[`mars/boost/smart_ptr/make_shared_object.hpp`](../../../mars/boost/smart_ptr/make_shared_object.hpp)|模板头：sp_aligned_storage|`cstddef`、`0187`、`2309`、`2335`、`2529`、`2618`、`new`|`2327`|
|2330|[`mars/boost/smart_ptr/make_unique.hpp`](../../../mars/boost/smart_ptr/make_unique.hpp)|模板头：up_if_object|`0187`、`memory`、`utility`|—|
|2331|[`mars/boost/smart_ptr/owner_less.hpp`](../../../mars/boost/smart_ptr/owner_less.hpp)|模板头：generic_owner_less|`functional`|—|
|2332|[`mars/boost/smart_ptr/scoped_array.hpp`](../../../mars/boost/smart_ptr/scoped_array.hpp)|模板头：scoped_array|`cstddef`、`0086`、`0152`、`0187`、`0476`、`2283`、`2313`|`2216`|
|2333|[`mars/boost/smart_ptr/scoped_ptr.hpp`](../../../mars/boost/smart_ptr/scoped_ptr.hpp)|模板头：scoped_ptr|`0086`、`0152`、`0187`、`0476`、`2283`、`2308`、`2313`、`memory`|`2217`|
|2334|[`mars/boost/smart_ptr/shared_array.hpp`](../../../mars/boost/smart_ptr/shared_array.hpp)|模板头：shared_array|`algorithm`、`cstddef`、`functional`、`0086`、`0152`、`0187`、`0476`、`2283`、`2285`、`2313`、`2335`、`memory`|`2218`|
|2335|[`mars/boost/smart_ptr/shared_ptr.hpp`](../../../mars/boost/smart_ptr/shared_ptr.hpp)|模板头：sp_element|`algorithm`、`cstddef`、`functional`、`iosfwd`、`0086`、`0152`、`0187`、`0222`、`0476`、`2283`、`2285`、`2286`、`2308`、`2313`、`2317`、`2507`、`ostream`、`typeinfo`|`2219`、`2311`、`2324`、`2329`、`2334`、`2336`、`2358`、`2359`、`2361`、`2376`|
|2336|[`mars/boost/smart_ptr/weak_ptr.hpp`](../../../mars/boost/smart_ptr/weak_ptr.hpp)|模板头：weak_ptr|`2285`、`2335`、`memory`|`2324`、`2694`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2337|[`mars/boost/static_assert.hpp`](../../../mars/boost/static_assert.hpp)|模板头：STATIC_ASSERTION_FAILURE<true>|`0187`、`0476`|`0044`、`0084`、`0134`、`0170`、`0260`、`0274`、`0435`、`0454`、`0498`、`0526`、`0531`、`0563`、`0590`、`0602`、`0615`、`0631`、`0632`、`0633`、`0634`、`0636`、`0641`、`0642`、`0647`、`0750`、`0759`、`0760`、`0766`、`0775`、`0785`、`0792`、`0794`、`0887`、`1691`、`2024`、`2140`、`2205`、`2214`、`2387`、`2392`、`2430`、`2443`、`2468`、`2469`、`2499`、`2501`、`2512`、`2515`、`2516`、`2519`、`2569`、`2573`、`2607`、`2608`、`2618`、`2666`、`2690`、`2810`|
|2338|[`mars/boost/swap.hpp`](../../../mars/boost/swap.hpp)|模板头：swap|`0340`|`0085`、`2224`|

## mars/boost/system · Boost 模板与平台实现 / system

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2339|[`mars/boost/system/api_config.hpp`](../../../mars/boost/system/api_config.hpp)|模板头：api_config|—|`0493`、`2340`|
|2340|[`mars/boost/system/config.hpp`](../../../mars/boost/system/config.hpp)|模板头：config|`0187`、`0194`、`1850`、`2339`|`2341`、`2343`|

## mars/boost/system/detail · Boost 模板与平台实现 / system / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2341|[`mars/boost/system/detail/error_code.ipp`](../../../mars/boost/system/detail/error_code.ipp)|内联实现：generic_error_category|`cassert`、`cstdlib`、`cstring`、`0151`、`0259`、`2340`、`2342`、`2343`、`vector`、`windows.h`|`0747`、`2343`|
|2342|[`mars/boost/system/detail/local_free_on_destruction.hpp`](../../../mars/boost/system/detail/local_free_on_destruction.hpp)|模板头：local_free_on_destruction|—|`2341`|

## mars/boost/system · Boost 模板与平台实现 / system

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2343|[`mars/boost/system/error_code.hpp`](../../../mars/boost/system/error_code.hpp)|模板头：is_error_code_enum|`functional`、`0086`、`0151`、`0192`、`0193`、`0378`、`1664`、`2340`、`2341`、`2656`、`ostream`、`stdexcept`、`string`|`0171`、`0366`、`0494`、`0497`、`0498`、`0499`、`0734`、`0736`、`0747`、`2341`、`2344`、`2406`、`2433`、`2434`|
|2344|[`mars/boost/system/system_error.hpp`](../../../mars/boost/system/system_error.hpp)|模板头：system_error::what() const throw()|`cassert`、`2343`、`stdexcept`、`string`|`0157`、`0164`、`0165`、`0366`、`0497`、`0498`、`0737`、`2406`、`2491`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2345|[`mars/boost/thread.hpp`](../../../mars/boost/thread.hpp)|模板头：thread|`2364`、`2406`、`2432`、`2452`、`2453`、`2455`、`2473`、`2477`、`2483`、`2488`、`2489`|`0721`、`0722`、`0725`、`0726`|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2346|[`mars/boost/thread/barrier.hpp`](../../../mars/boost/thread/barrier.hpp)|模板头：default_barrier_reseter|`0192`、`0193`、`0332`、`2364`、`2382`、`2384`、`2395`、`2448`、`2453`、`2507`、`2599`、`2605`、`2659`、`stdexcept`、`string`|—|
|2347|[`mars/boost/thread/caller_context.hpp`](../../../mars/boost/thread/caller_context.hpp)|模板头：caller_context_t|`iomanip`、`0192`、`0193`、`0379`、`0557`、`2382`、`2483`|—|
|2348|[`mars/boost/thread/completion_latch.hpp`](../../../mars/boost/thread/completion_latch.hpp)|模板头：completion_latch|`0086`、`0172`、`0176`、`0192`、`0193`、`2364`、`2367`、`2382`、`2383`、`2384`、`2448`、`2453`|—|

## mars/boost/thread/concurrent_queues · Boost 模板与平台实现 / 线程与同步 / concurrent_queues

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2349|[`mars/boost/thread/concurrent_queues/deque_adaptor.hpp`](../../../mars/boost/thread/concurrent_queues/deque_adaptor.hpp)|模板头：deque_adaptor_copyable_only|`0192`、`0193`、`2350`、`2356`、`2382`、`2394`|—|
|2350|[`mars/boost/thread/concurrent_queues/deque_base.hpp`](../../../mars/boost/thread/concurrent_queues/deque_base.hpp)|模板头：deque_base_copyable_only|`0192`、`0193`、`2356`、`2382`、`2394`、`2532`、`2579`|`2349`、`2351`|
|2351|[`mars/boost/thread/concurrent_queues/deque_views.hpp`](../../../mars/boost/thread/concurrent_queues/deque_views.hpp)|模板头：deque_back_view|`0192`、`0193`、`2350`、`2356`、`2382`、`2394`|—|

## mars/boost/thread/concurrent_queues/detail · Boost 模板与平台实现 / 线程与同步 / concurrent_queues / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2352|[`mars/boost/thread/concurrent_queues/detail/sync_deque_base.hpp`](../../../mars/boost/thread/concurrent_queues/detail/sync_deque_base.hpp)|模板头：sync_deque_base|`0172`、`0174`、`0176`、`0192`、`0193`、`2356`、`2364`、`2382`、`2394`、`2453`、`2507`|—|
|2353|[`mars/boost/thread/concurrent_queues/detail/sync_queue_base.hpp`](../../../mars/boost/thread/concurrent_queues/detail/sync_queue_base.hpp)|模板头：sync_queue_base|`0172`、`0174`、`0176`、`0192`、`0193`、`2356`、`2364`、`2382`、`2394`、`2453`、`2507`|`2359`、`2360`、`2361`|

## mars/boost/thread/concurrent_queues · Boost 模板与平台实现 / 线程与同步 / concurrent_queues

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2354|[`mars/boost/thread/concurrent_queues/queue_adaptor.hpp`](../../../mars/boost/thread/concurrent_queues/queue_adaptor.hpp)|模板头：queue_adaptor_copyable_only|`0192`、`0193`、`2355`、`2356`、`2382`、`2394`|—|
|2355|[`mars/boost/thread/concurrent_queues/queue_base.hpp`](../../../mars/boost/thread/concurrent_queues/queue_base.hpp)|模板头：queue_base_copyable_only|`0192`、`0193`、`2356`、`2382`、`2394`、`2532`、`2579`|`2354`、`2357`|
|2356|[`mars/boost/thread/concurrent_queues/queue_op_status.hpp`](../../../mars/boost/thread/concurrent_queues/queue_op_status.hpp)|模板头：sync_queue_is_closed|`0192`、`0193`、`2382`、`2394`|`2349`、`2350`、`2351`、`2352`、`2353`、`2354`、`2355`、`2357`、`2358`、`2359`、`2360`、`2361`、`2421`|
|2357|[`mars/boost/thread/concurrent_queues/queue_views.hpp`](../../../mars/boost/thread/concurrent_queues/queue_views.hpp)|模板头：queue_back_view|`0192`、`0193`、`2355`、`2356`、`2382`、`2394`|—|
|2358|[`mars/boost/thread/concurrent_queues/sync_bounded_queue.hpp`](../../../mars/boost/thread/concurrent_queues/sync_bounded_queue.hpp)|模板头：sync_bounded_queue|`0192`、`0193`、`2327`、`2335`、`2356`、`2364`、`2382`、`2394`、`2453`、`2507`|`2479`|
|2359|[`mars/boost/thread/concurrent_queues/sync_deque.hpp`](../../../mars/boost/thread/concurrent_queues/sync_deque.hpp)|模板头：sync_deque|`0192`、`0193`、`2327`、`2335`、`2353`、`2356`、`2364`、`2366`、`2382`、`2394`、`2453`、`2507`|—|
|2360|[`mars/boost/thread/concurrent_queues/sync_priority_queue.hpp`](../../../mars/boost/thread/concurrent_queues/sync_priority_queue.hpp)|模板头：priority_queue|`exception`、`0087`、`0172`、`0176`、`0192`、`0193`、`2353`、`2356`、`2364`、`2380`、`2382`、`2394`、`2453`、`queue`、`utility`|`2362`|
|2361|[`mars/boost/thread/concurrent_queues/sync_queue.hpp`](../../../mars/boost/thread/concurrent_queues/sync_queue.hpp)|模板头：sync_queue|`iostream`、`0192`、`0193`、`2327`、`2335`、`2353`、`2356`、`2364`、`2366`、`2382`、`2394`、`2453`、`2507`|`2408`、`2415`、`2419`、`2420`、`2480`、`2490`|
|2362|[`mars/boost/thread/concurrent_queues/sync_timed_queue.hpp`](../../../mars/boost/thread/concurrent_queues/sync_timed_queue.hpp)|模板头：scheduled_type|`boost/chrono/chrono_io.hpp`、`0172`、`0174`、`0176`、`0192`、`0193`、`2360`、`2382`|`2409`、`2410`|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2363|[`mars/boost/thread/condition.hpp`](../../../mars/boost/thread/condition.hpp)|模板头：condition|`2364`、`2382`|`2937`|
|2364|[`mars/boost/thread/condition_variable.hpp`](../../../mars/boost/thread/condition_variable.hpp)|模板头：condition_variable|`2396`、`2461`、`2495`|`0751`、`0753`、`2345`、`2346`、`2348`、`2352`、`2353`、`2358`、`2359`、`2360`、`2361`、`2363`、`2383`、`2432`、`2441`、`2468`、`2469`、`2491`、`2492`、`2940`|

## mars/boost/thread/csbl · Boost 模板与平台实现 / 线程与同步 / csbl

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2365|[`mars/boost/thread/csbl/deque.hpp`](../../../mars/boost/thread/csbl/deque.hpp)|模板头：deque|`boost/container/deque.hpp`、`deque`、`0187`|—|
|2366|[`mars/boost/thread/csbl/devector.hpp`](../../../mars/boost/thread/csbl/devector.hpp)|模板头：devector|`0187`、`0782`、`2380`|`2359`、`2361`|
|2367|[`mars/boost/thread/csbl/functional.hpp`](../../../mars/boost/thread/csbl/functional.hpp)|模板头：functional|`functional`、`0187`、`0501`|`2348`、`2422`|
|2368|[`mars/boost/thread/csbl/list.hpp`](../../../mars/boost/thread/csbl/list.hpp)|模板头：list|`boost/container/list.hpp`、`list`、`0187`|—|
|2369|[`mars/boost/thread/csbl/memory.hpp`](../../../mars/boost/thread/csbl/memory.hpp)|模板头：memory|`2370`、`2371`、`2373`、`2374`、`2375`、`2377`|—|

## mars/boost/thread/csbl/memory · Boost 模板与平台实现 / 线程与同步 / csbl / memory

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2370|[`mars/boost/thread/csbl/memory/allocator_arg.hpp`](../../../mars/boost/thread/csbl/memory/allocator_arg.hpp)|模板头：allocator_arg|`0288`、`2372`|`2369`、`2393`|
|2371|[`mars/boost/thread/csbl/memory/allocator_traits.hpp`](../../../mars/boost/thread/csbl/memory/allocator_traits.hpp)|模板头：allocator_traits|`0260`、`2372`|`2369`、`2393`|
|2372|[`mars/boost/thread/csbl/memory/config.hpp`](../../../mars/boost/thread/csbl/memory/config.hpp)|模板头：config|`0187`、`memory`|`2370`、`2371`、`2373`、`2374`、`2375`、`2376`、`2377`|
|2373|[`mars/boost/thread/csbl/memory/default_delete.hpp`](../../../mars/boost/thread/csbl/memory/default_delete.hpp)|模板头：default_delete|`0792`、`2372`|`2369`|
|2374|[`mars/boost/thread/csbl/memory/pointer_traits.hpp`](../../../mars/boost/thread/csbl/memory/pointer_traits.hpp)|模板头：pointer_traits|`0554`、`2372`|`2369`、`2393`|
|2375|[`mars/boost/thread/csbl/memory/scoped_allocator.hpp`](../../../mars/boost/thread/csbl/memory/scoped_allocator.hpp)|模板头：scoped_allocator|`0288`、`2372`|`2369`、`2393`|
|2376|[`mars/boost/thread/csbl/memory/shared_ptr.hpp`](../../../mars/boost/thread/csbl/memory/shared_ptr.hpp)|模板头：shared_ptr|`2219`、`2327`、`2335`、`2372`|`2395`|
|2377|[`mars/boost/thread/csbl/memory/unique_ptr.hpp`](../../../mars/boost/thread/csbl/memory/unique_ptr.hpp)|模板头：unique_ptr|`0789`、`0792`、`2372`|`0753`、`2369`、`2386`、`2399`、`2432`、`2940`|

## mars/boost/thread/csbl · Boost 模板与平台实现 / 线程与同步 / csbl

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2378|[`mars/boost/thread/csbl/queue.hpp`](../../../mars/boost/thread/csbl/queue.hpp)|模板头：queue|`boost/container/queue.hpp`、`0187`、`queue`|—|
|2379|[`mars/boost/thread/csbl/tuple.hpp`](../../../mars/boost/thread/csbl/tuple.hpp)|模板头：tuple|`0187`、`2512`、`tuple`|`2388`、`2432`|
|2380|[`mars/boost/thread/csbl/vector.hpp`](../../../mars/boost/thread/csbl/vector.hpp)|模板头：vector|`0187`、`0293`、`vector`|`2360`、`2366`、`2408`、`2421`、`2432`|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2381|[`mars/boost/thread/cv_status.hpp`](../../../mars/boost/thread/cv_status.hpp)|模板头：cv_status|`0339`|`2462`、`2495`|

## mars/boost/thread/detail · Boost 模板与平台实现 / 线程与同步 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2382|[`mars/boost/thread/detail/config.hpp`](../../../mars/boost/thread/detail/config.hpp)|模板头：config|`0187`、`0194`、`0476`、`2396`|`0748`、`0749`、`0750`、`0751`、`0752`、`0754`、`0755`、`2346`、`2347`、`2348`、`2349`、`2350`、`2351`、`2352`、`2353`、`2354`、`2355`、`2356`、`2357`、`2358`、`2359`、`2360`、`2361`、`2362`、`2363`、`2383`、`2385`、`2390`、`2391`、`2394`、`2397`、`2398`、`2401`、`2402`、`2406`、`2408`、`2411`、`2412`、`2413`、`2414`、`2415`、`2417`、`2419`、`2420`、`2421`、`2422`、`2425`、`2428`、`2430`、`2431`、`2432`、`2433`、`2434`、`2435`、`2437`、`2438`、`2439`、`2440`、`2441`、`2442`、`2445`、`2447`、`2448`、`2451`、`2454`、`2455`、`2456`、`2463`、`2464`、`2465`、`2470`、`2472`、`2474`、`2475`、`2476`、`2477`、`2478`、`2481`、`2482`、`2484`、`2489`、`2490`、`2491`、`2492`、`2496`、`2502`、`2503`、`2504`、`2506`|
|2383|[`mars/boost/thread/detail/counter.hpp`](../../../mars/boost/thread/detail/counter.hpp)|模板头：counter|`0086`、`0172`、`0176`、`0192`、`0193`、`2364`、`2382`、`2384`|`2348`、`2441`|
|2384|[`mars/boost/thread/detail/delete.hpp`](../../../mars/boost/thread/detail/delete.hpp)|模板头：delete|`0187`|`2346`、`2348`、`2383`、`2394`、`2401`、`2408`、`2411`、`2413`、`2414`、`2415`、`2419`、`2420`、`2421`、`2431`、`2441`、`2445`、`2449`、`2454`、`2456`、`2457`、`2461`、`2462`、`2463`、`2464`、`2467`、`2468`、`2469`、`2474`、`2475`、`2476`、`2478`、`2484`、`2485`、`2490`、`2498`、`2500`、`2501`|
|2385|[`mars/boost/thread/detail/force_cast.hpp`](../../../mars/boost/thread/detail/force_cast.hpp)|模板头：force_cast|`2382`|—|
|2386|[`mars/boost/thread/detail/function_wrapper.hpp`](../../../mars/boost/thread/detail/function_wrapper.hpp)|模板头：function_wrapper|`functional`、`0187`、`2377`、`2393`、`2394`、`memory`|—|
|2387|[`mars/boost/thread/detail/invoke.hpp`](../../../mars/boost/thread/detail/invoke.hpp)|模板头：invoke|`functional`、`0187`、`0332`、`1446`、`2337`、`2394`、`2574`、`2590`、`2595`、`2615`|`2388`、`2398`、`2432`、`2464`、`2465`、`2499`|
|2388|[`mars/boost/thread/detail/invoker.hpp`](../../../mars/boost/thread/detail/invoker.hpp)|模板头：invoker|`0187`、`2379`、`2387`、`2392`、`2394`、`2403`、`2404`、`2512`、`2659`|`2432`|
|2389|[`mars/boost/thread/detail/is_convertible.hpp`](../../../mars/boost/thread/detail/is_convertible.hpp)|模板头：is_convertible|`2394`、`2578`|`2398`、`2432`|
|2390|[`mars/boost/thread/detail/lockable_wrapper.hpp`](../../../mars/boost/thread/detail/lockable_wrapper.hpp)|模板头：lockable_wrapper|`initializer_list`、`0192`、`0193`、`2382`|`2445`、`2478`|
|2391|[`mars/boost/thread/detail/log.hpp`](../../../mars/boost/thread/detail/log.hpp)|模板头：dummy_stream_t|`iostream`、`2382`、`2445`、`2473`、`2483`|—|
|2392|[`mars/boost/thread/detail/make_tuple_indices.hpp`](../../../mars/boost/thread/detail/make_tuple_indices.hpp)|模板头：tuple_indices|`0187`、`2337`|`2388`、`2398`|
|2393|[`mars/boost/thread/detail/memory.hpp`](../../../mars/boost/thread/detail/memory.hpp)|模板头：allocator_destructor|`0187`、`2370`、`2371`、`2374`、`2375`|`2386`、`2395`、`2432`|
|2394|[`mars/boost/thread/detail/move.hpp`](../../../mars/boost/thread/detail/move.hpp)|模板头：thread_move_t|`0192`、`0193`、`0332`、`0791`、`0793`、`2382`、`2384`、`2524`、`2532`、`2536`、`2571`、`2578`、`2586`、`2612`、`2613`、`2615`、`type_traits`|`2349`、`2350`、`2351`、`2352`、`2353`、`2354`、`2355`、`2356`、`2357`、`2358`、`2359`、`2360`、`2361`、`2386`、`2387`、`2388`、`2389`、`2395`、`2398`、`2405`、`2408`、`2411`、`2413`、`2414`、`2415`、`2419`、`2420`、`2421`、`2428`、`2431`、`2432`、`2439`、`2443`、`2445`、`2448`、`2464`、`2465`、`2474`、`2475`、`2481`、`2484`、`2485`、`2490`、`2499`|
|2395|[`mars/boost/thread/detail/nullary_function.hpp`](../../../mars/boost/thread/detail/nullary_function.hpp)|模板头：nullary_function<void()>|`0187`、`2376`、`2393`、`2394`、`2536`|`2346`、`2422`|
|2396|[`mars/boost/thread/detail/platform.hpp`](../../../mars/boost/thread/detail/platform.hpp)|模板头：platform|`0187`、`0243`|`2364`、`2382`、`2400`、`2453`、`2455`、`2473`、`2486`|
|2397|[`mars/boost/thread/detail/singleton.hpp`](../../../mars/boost/thread/detail/singleton.hpp)|模板头：singleton|`2382`|—|
|2398|[`mars/boost/thread/detail/thread.hpp`](../../../mars/boost/thread/detail/thread.hpp)|模板头：thread_data|`algorithm`、`list`、`0086`、`0133`、`0153`、`0174`、`0192`、`0193`、`0332`、`0338`、`0378`、`0522`、`0557`、`1850`、`2382`、`2387`、`2389`、`2392`、`2394`、`2400`、`2406`、`2453`、`2506`、`2536`、`2599`、`2615`、`memory`、`ostream`、`stdlib.h`、`tuple`|`2486`|
|2399|[`mars/boost/thread/detail/thread_group.hpp`](../../../mars/boost/thread/detail/thread_group.hpp)|模板头：thread_group|`list`、`0192`、`0193`、`2377`、`2445`、`2453`、`2477`|`2483`|
|2400|[`mars/boost/thread/detail/thread_heap_alloc.hpp`](../../../mars/boost/thread/detail/thread_heap_alloc.hpp)|模板头：thread_heap_alloc|`2396`、`2471`、`2503`|`2398`、`2489`|
|2401|[`mars/boost/thread/detail/thread_interruption.hpp`](../../../mars/boost/thread/detail/thread_interruption.hpp)|模板头：disable_interruption|`2382`、`2384`|`2468`、`2469`、`2486`|
|2402|[`mars/boost/thread/detail/tss_hooks.hpp`](../../../mars/boost/thread/detail/tss_hooks.hpp)|模板头：tss_hooks|`0192`、`0193`、`2382`|`0753`、`0754`、`0755`、`2940`|
|2403|[`mars/boost/thread/detail/variadic_footer.hpp`](../../../mars/boost/thread/detail/variadic_footer.hpp)|模板头：variadic_footer|—|`2388`|
|2404|[`mars/boost/thread/detail/variadic_header.hpp`](../../../mars/boost/thread/detail/variadic_header.hpp)|模板头：variadic_header|`0187`、`1905`、`1976`、`1987`|`2388`|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2405|[`mars/boost/thread/exceptional_ptr.hpp`](../../../mars/boost/thread/exceptional_ptr.hpp)|模板头：exceptional_ptr|`0192`、`0193`、`0491`、`2394`|`2432`|
|2406|[`mars/boost/thread/exceptions.hpp`](../../../mars/boost/thread/exceptions.hpp)|模板头：thread_exception|`0192`、`0193`、`2343`、`2344`、`2382`、`stdexcept`、`string`|`2345`、`2398`、`2430`、`2443`、`2448`、`2463`、`2467`、`2470`、`2478`、`2498`、`2500`、`2504`|
|2407|[`mars/boost/thread/executor.hpp`](../../../mars/boost/thread/executor.hpp)|模板头：executor|`2411`、`2412`|`2432`|

## mars/boost/thread/executors · Boost 模板与平台实现 / 线程与同步 / executors

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2408|[`mars/boost/thread/executors/basic_thread_pool.hpp`](../../../mars/boost/thread/executors/basic_thread_pool.hpp)|模板头：basic_thread_pool|`0192`、`0193`、`2361`、`2380`、`2382`、`2384`、`2394`、`2422`、`2483`|`2428`、`2487`|

## mars/boost/thread/executors/detail · Boost 模板与平台实现 / 线程与同步 / executors / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2409|[`mars/boost/thread/executors/detail/priority_executor_base.hpp`](../../../mars/boost/thread/executors/detail/priority_executor_base.hpp)|模板头：priority_executor_base|`0087`、`0501`、`2362`、`2422`、`2483`|`2410`|
|2410|[`mars/boost/thread/executors/detail/scheduled_executor_base.hpp`](../../../mars/boost/thread/executors/detail/scheduled_executor_base.hpp)|模板头：scheduled_executor_base|`0087`、`0192`、`0193`、`0501`、`2362`、`2409`、`2422`、`2483`|`2416`、`2417`、`2418`|

## mars/boost/thread/executors · Boost 模板与平台实现 / 线程与同步 / executors

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2411|[`mars/boost/thread/executors/executor.hpp`](../../../mars/boost/thread/executors/executor.hpp)|模板头：executor|`0192`、`0193`、`2382`、`2384`、`2394`、`2422`|`2407`、`2412`、`2413`、`2421`|
|2412|[`mars/boost/thread/executors/executor_adaptor.hpp`](../../../mars/boost/thread/executors/executor_adaptor.hpp)|模板头：executor_adaptor|`0192`、`0193`、`2382`、`2411`|`2407`|
|2413|[`mars/boost/thread/executors/generic_executor_ref.hpp`](../../../mars/boost/thread/executors/generic_executor_ref.hpp)|模板头：executor_ref|`0192`、`0193`、`2219`、`2382`、`2384`、`2394`、`2411`|`2419`、`2420`、`2432`|
|2414|[`mars/boost/thread/executors/inline_executor.hpp`](../../../mars/boost/thread/executors/inline_executor.hpp)|模板头：inline_executor|`0192`、`0193`、`2382`、`2384`、`2394`、`2422`|—|
|2415|[`mars/boost/thread/executors/loop_executor.hpp`](../../../mars/boost/thread/executors/loop_executor.hpp)|模板头：loop_executor|`0192`、`0193`、`2361`、`2382`、`2384`、`2394`、`2422`|—|
|2416|[`mars/boost/thread/executors/scheduled_thread_pool.hpp`](../../../mars/boost/thread/executors/scheduled_thread_pool.hpp)|模板头：scheduled_thread_pool|`2410`|—|
|2417|[`mars/boost/thread/executors/scheduler.hpp`](../../../mars/boost/thread/executors/scheduler.hpp)|模板头：resubmitter|`0172`、`0174`、`0176`、`0192`、`0193`、`2382`、`2410`|—|
|2418|[`mars/boost/thread/executors/scheduling_adaptor.hpp`](../../../mars/boost/thread/executors/scheduling_adaptor.hpp)|模板头：scheduling_adpator|`2410`|—|
|2419|[`mars/boost/thread/executors/serial_executor.hpp`](../../../mars/boost/thread/executors/serial_executor.hpp)|模板头：serial_executor|`0192`、`0193`、`2361`、`2382`、`2384`、`2394`、`2413`、`2422`、`2432`、`2475`|—|
|2420|[`mars/boost/thread/executors/serial_executor_cont.hpp`](../../../mars/boost/thread/executors/serial_executor_cont.hpp)|模板头：serial_executor_cont|`0192`、`0193`、`2361`、`2382`、`2384`、`2394`、`2413`、`2422`、`2432`、`2475`|—|
|2421|[`mars/boost/thread/executors/thread_executor.hpp`](../../../mars/boost/thread/executors/thread_executor.hpp)|模板头：thread_executor|`0192`、`0193`、`2356`、`2380`、`2382`、`2384`、`2394`、`2411`、`2422`、`2475`、`2486`|—|
|2422|[`mars/boost/thread/executors/work.hpp`](../../../mars/boost/thread/executors/work.hpp)|模板头：work|`2367`、`2382`、`2395`|`2408`、`2409`、`2410`、`2411`、`2414`、`2415`、`2419`、`2420`、`2421`、`2490`|

## mars/boost/thread/experimental/config · Boost 模板与平台实现 / 线程与同步 / experimental / 编译配置

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2423|[`mars/boost/thread/experimental/config/inline_namespace.hpp`](../../../mars/boost/thread/experimental/config/inline_namespace.hpp)|模板头：inline_namespace|`0187`|`2426`、`2427`|

## mars/boost/thread/experimental · Boost 模板与平台实现 / 线程与同步 / experimental

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2424|[`mars/boost/thread/experimental/exception_list.hpp`](../../../mars/boost/thread/experimental/exception_list.hpp)|模板头：exception_list|`2425`|`2428`|

## mars/boost/thread/experimental/parallel/v1 · Boost 模板与平台实现 / 线程与同步 / experimental / parallel / v1

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2425|[`mars/boost/thread/experimental/parallel/v1/exception_list.hpp`](../../../mars/boost/thread/experimental/parallel/v1/exception_list.hpp)|模板头：BOOST_THREAD_INLINE_NAMESPACE|`exception`、`list`、`0192`、`0193`、`0491`、`2382`、`2426`|`2424`|
|2426|[`mars/boost/thread/experimental/parallel/v1/inline_namespace.hpp`](../../../mars/boost/thread/experimental/parallel/v1/inline_namespace.hpp)|模板头：BOOST_THREAD_INLINE_NAMESPACE|`2423`|`2425`|

## mars/boost/thread/experimental/parallel/v2 · Boost 模板与平台实现 / 线程与同步 / experimental / parallel / v2

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2427|[`mars/boost/thread/experimental/parallel/v2/inline_namespace.hpp`](../../../mars/boost/thread/experimental/parallel/v2/inline_namespace.hpp)|模板头：BOOST_THREAD_INLINE_NAMESPACE|`2423`|`2428`|
|2428|[`mars/boost/thread/experimental/parallel/v2/task_region.hpp`](../../../mars/boost/thread/experimental/parallel/v2/task_region.hpp)|模板头：BOOST_THREAD_INLINE_NAMESPACE|`0192`、`0193`、`2382`、`2394`、`2408`、`2424`、`2427`、`2432`|`2429`|

## mars/boost/thread/experimental · Boost 模板与平台实现 / 线程与同步 / experimental

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2429|[`mars/boost/thread/experimental/task_region.hpp`](../../../mars/boost/thread/experimental/task_region.hpp)|模板头：task_region|`2428`|—|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2430|[`mars/boost/thread/externally_locked.hpp`](../../../mars/boost/thread/externally_locked.hpp)|模板头：externally_locked|`0192`、`0193`、`0340`、`2337`、`2382`、`2406`、`2443`、`2447`、`2450`、`2478`、`2507`、`2599`|`2431`|
|2431|[`mars/boost/thread/externally_locked_stream.hpp`](../../../mars/boost/thread/externally_locked_stream.hpp)|模板头：stream_guard|`0192`、`0193`、`2382`、`2384`、`2394`、`2430`、`2447`、`2473`、`2478`|—|
|2432|[`mars/boost/thread/future.hpp`](../../../mars/boost/thread/future.hpp)|模板头：relocker|`algorithm`、`list`、`0086`、`0133`、`0174`、`0288`、`0332`、`0338`、`0442`、`0443`、`0477`、`0491`、`0501`、`1662`、`1689`、`2216`、`2219`、`2327`、`2364`、`2377`、`2379`、`2380`、`2382`、`2387`、`2388`、`2389`、`2393`、`2394`、`2405`、`2407`、`2413`、`2433`、`2434`、`2435`、`2436`、`2437`、`2438`、`2439`、`2442`、`2448`、`2453`、`2486`、`2488`、`2507`、`2532`、`2536`、`2579`、`2587`、`2605`、`2659`、`memory`、`utility`、`vector`|`0751`、`0753`、`2345`、`2419`、`2420`、`2428`、`2940`|

## mars/boost/thread/futures · Boost 模板与平台实现 / 线程与同步 / futures

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2433|[`mars/boost/thread/futures/future_error.hpp`](../../../mars/boost/thread/futures/future_error.hpp)|模板头：promise_moved|`2343`、`2382`、`2434`、`stdexcept`|`2432`|
|2434|[`mars/boost/thread/futures/future_error_code.hpp`](../../../mars/boost/thread/futures/future_error_code.hpp)|模板头：make_error_code|`0339`、`2343`、`2382`、`2566`|`0748`、`2432`、`2433`|
|2435|[`mars/boost/thread/futures/future_status.hpp`](../../../mars/boost/thread/futures/future_status.hpp)|模板头：future_status|`0339`、`2382`|`2432`|
|2436|[`mars/boost/thread/futures/is_future_type.hpp`](../../../mars/boost/thread/futures/is_future_type.hpp)|模板头：is_future_type|`2566`|`2432`、`2438`、`2439`|
|2437|[`mars/boost/thread/futures/launch.hpp`](../../../mars/boost/thread/futures/launch.hpp)|模板头：BOOST_SCOPED_ENUM_DECLARE_BEGIN|`0339`、`2382`|`2432`|
|2438|[`mars/boost/thread/futures/wait_for_all.hpp`](../../../mars/boost/thread/futures/wait_for_all.hpp)|模板头：wait_for_all|`0332`、`2382`、`2436`|`2432`|
|2439|[`mars/boost/thread/futures/wait_for_any.hpp`](../../../mars/boost/thread/futures/wait_for_any.hpp)|模板头：waiter_for_any_in_seq|`iterator`、`0332`、`1662`、`2216`、`2382`、`2394`、`2436`、`2442`、`2453`、`vector`|`2432`|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2440|[`mars/boost/thread/is_locked_by_this_thread.hpp`](../../../mars/boost/thread/is_locked_by_this_thread.hpp)|模板头：is_locked_by_this_thread|`0192`、`0193`、`2382`|`2445`、`2448`|
|2441|[`mars/boost/thread/latch.hpp`](../../../mars/boost/thread/latch.hpp)|模板头：latch|`0086`、`0172`、`0176`、`0192`、`0193`、`2364`、`2382`、`2383`、`2384`、`2448`、`2453`|—|
|2442|[`mars/boost/thread/lock_algorithms.hpp`](../../../mars/boost/thread/lock_algorithms.hpp)|模板头：is_mutex_type_wrapper|`algorithm`、`iterator`、`0192`、`0193`、`2382`、`2448`、`2451`|`2432`、`2439`、`2444`、`2452`、`2481`|
|2443|[`mars/boost/thread/lock_concepts.hpp`](../../../mars/boost/thread/lock_concepts.hpp)|模板头：BasicLock|`0154`、`0186`、`2337`、`2394`、`2406`、`2446`、`2447`、`2450`|`2430`、`2478`|
|2444|[`mars/boost/thread/lock_factories.hpp`](../../../mars/boost/thread/lock_factories.hpp)|模板头：make_unique_lock|`0192`、`0193`、`2442`、`2448`、`tuple`|`2481`|
|2445|[`mars/boost/thread/lock_guard.hpp`](../../../mars/boost/thread/lock_guard.hpp)|模板头：lock_guard|`0086`、`0192`、`0193`、`2382`、`2384`、`2390`、`2394`、`2440`、`2446`|`2391`、`2399`、`2452`、`2470`、`2481`、`2495`、`2505`|
|2446|[`mars/boost/thread/lock_options.hpp`](../../../mars/boost/thread/lock_options.hpp)|模板头：defer_lock_t|`0192`、`0193`|`2443`、`2445`、`2448`、`2452`、`2474`、`2476`、`2478`|
|2447|[`mars/boost/thread/lock_traits.hpp`](../../../mars/boost/thread/lock_traits.hpp)|模板头：is_strict_lock_sur_parolle|`0192`、`0193`、`2382`、`2566`|`2430`、`2431`、`2443`、`2478`|
|2448|[`mars/boost/thread/lock_types.hpp`](../../../mars/boost/thread/lock_types.hpp)|模板头：is_basic_lockable<unique_lock<T> >|`0086`、`0172`、`0176`、`0192`、`0193`、`0476`、`2382`、`2394`、`2406`、`2440`、`2446`、`2451`、`2488`|`2346`、`2348`、`2432`、`2441`、`2442`、`2444`、`2452`、`2462`、`2463`、`2467`、`2470`、`2481`、`2492`、`2495`、`2498`、`2500`|
|2449|[`mars/boost/thread/lockable_adapter.hpp`](../../../mars/boost/thread/lockable_adapter.hpp)|模板头：basic_lockable_adapter|`0154`、`2384`|—|
|2450|[`mars/boost/thread/lockable_concepts.hpp`](../../../mars/boost/thread/lockable_concepts.hpp)|模板头：BasicLockable|`0154`、`0186`|`2430`、`2443`、`2478`|
|2451|[`mars/boost/thread/lockable_traits.hpp`](../../../mars/boost/thread/lockable_traits.hpp)|模板头：has_member_lock|`0086`、`0192`、`0193`、`0476`、`2382`、`2575`|`2442`、`2448`、`2452`、`2453`、`2473`、`2474`、`2477`、`2478`|
|2452|[`mars/boost/thread/locks.hpp`](../../../mars/boost/thread/locks.hpp)|模板头：locks|`2442`、`2445`、`2446`、`2448`、`2451`|`0751`、`2345`|
|2453|[`mars/boost/thread/mutex.hpp`](../../../mars/boost/thread/mutex.hpp)|模板头：is_basic_lockable<mutex>|`2396`、`2451`、`2463`、`2498`|`2345`、`2346`、`2348`、`2352`、`2353`、`2358`、`2359`、`2360`、`2361`、`2398`、`2399`、`2432`、`2439`、`2441`、`2462`、`2468`、`2469`、`2470`、`2481`、`2491`、`2495`|
|2454|[`mars/boost/thread/null_mutex.hpp`](../../../mars/boost/thread/null_mutex.hpp)|模板头：null_mutex|`0154`、`2382`、`2384`|—|
|2455|[`mars/boost/thread/once.hpp`](../../../mars/boost/thread/once.hpp)|模板头：call_once|`0192`、`0193`、`2382`、`2396`、`2464`、`2465`、`2499`|`0749`、`0750`、`0751`、`0753`、`2345`、`2940`|
|2456|[`mars/boost/thread/ostream_buffer.hpp`](../../../mars/boost/thread/ostream_buffer.hpp)|模板头：ostream_buffer|`0192`、`0193`、`2382`、`2384`、`sstream`|—|
|2457|[`mars/boost/thread/poly_lockable.hpp`](../../../mars/boost/thread/poly_lockable.hpp)|模板头：basic_poly_lockable|`0154`、`2384`|`2458`、`2459`|
|2458|[`mars/boost/thread/poly_lockable_adapter.hpp`](../../../mars/boost/thread/poly_lockable_adapter.hpp)|模板头：poly_basic_lockable_adapter|`2457`|`2460`|
|2459|[`mars/boost/thread/poly_shared_lockable.hpp`](../../../mars/boost/thread/poly_shared_lockable.hpp)|模板头：shared_poly_lockable|`0154`、`2457`|`2460`|
|2460|[`mars/boost/thread/poly_shared_lockable_adapter.hpp`](../../../mars/boost/thread/poly_shared_lockable_adapter.hpp)|模板头：poly_shared_lockable_adapter|`2458`、`2459`|—|

## mars/boost/thread/pthread · Boost 模板与平台实现 / 线程与同步 / pthread

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2461|[`mars/boost/thread/pthread/condition_variable.hpp`](../../../mars/boost/thread/pthread/condition_variable.hpp)|模板头：lock_on_exit|`0153`、`0174`、`0192`、`0193`、`2384`、`2462`、`2466`、`2470`、`2472`|`2364`|
|2462|[`mars/boost/thread/pthread/condition_variable_fwd.hpp`](../../../mars/boost/thread/pthread/condition_variable_fwd.hpp)|模板头：condition_variable|`0086`、`0153`、`0174`、`0192`、`0193`、`0426`、`2381`、`2384`、`2448`、`2453`、`2472`、`2488`、`2506`、`2507`、`pthread.h`|`2461`、`2470`|
|2463|[`mars/boost/thread/pthread/mutex.hpp`](../../../mars/boost/thread/pthread/mutex.hpp)|模板头：mutex|`errno.h`、`0086`、`0153`、`0174`、`0192`、`0193`、`0334`、`2382`、`2384`、`2406`、`2448`、`2466`、`2472`、`2488`、`2506`、`2507`、`pthread.h`|`2453`|
|2464|[`mars/boost/thread/pthread/once.hpp`](../../../mars/boost/thread/pthread/once.hpp)|模板头：once_flag|`csignal`、`0086`、`0133`、`0192`、`0193`、`0336`、`0378`、`2382`、`2384`、`2387`、`2394`、`2466`、`pthread.h`|`2455`|
|2465|[`mars/boost/thread/pthread/once_atomic.hpp`](../../../mars/boost/thread/pthread/once_atomic.hpp)|模板头：once_flag|`0087`、`0133`、`0192`、`0193`、`0336`、`0378`、`2382`、`2387`、`2394`|`2455`|
|2466|[`mars/boost/thread/pthread/pthread_mutex_scoped_lock.hpp`](../../../mars/boost/thread/pthread/pthread_mutex_scoped_lock.hpp)|模板头：pthread_mutex_scoped_lock|`0086`、`0192`、`0193`、`pthread.h`|`0749`、`0750`、`2461`、`2463`、`2464`、`2467`|
|2467|[`mars/boost/thread/pthread/recursive_mutex.hpp`](../../../mars/boost/thread/pthread/recursive_mutex.hpp)|模板头：recursive_mutex|`errno.h`、`0086`、`0153`、`0174`、`0192`、`0193`、`0423`、`2384`、`2406`、`2448`、`2466`、`2472`、`2488`、`2507`、`pthread.h`、`unistd.h`|`2473`|
|2468|[`mars/boost/thread/pthread/shared_mutex.hpp`](../../../mars/boost/thread/pthread/shared_mutex.hpp)|模板头：shared_mutex|`0086`、`0153`、`0174`、`0192`、`0193`、`2337`、`2364`、`2384`、`2401`、`2453`|`2477`|
|2469|[`mars/boost/thread/pthread/shared_mutex_assert.hpp`](../../../mars/boost/thread/pthread/shared_mutex_assert.hpp)|模板头：shared_mutex|`0086`、`0153`、`0174`、`0192`、`0193`、`2337`、`2364`、`2384`、`2401`、`2453`|—|
|2470|[`mars/boost/thread/pthread/thread_data.hpp`](../../../mars/boost/thread/pthread/thread_data.hpp)|模板头：thread_attributes|`map`、`0086`、`0174`、`0192`、`0193`、`0477`、`2219`、`2382`、`2406`、`2445`、`2448`、`2453`、`2462`、`pthread.h`、`unistd.h`、`utility`、`vector`|`2461`、`2486`|
|2471|[`mars/boost/thread/pthread/thread_heap_alloc.hpp`](../../../mars/boost/thread/pthread/thread_heap_alloc.hpp)|模板头：do_heap_delete|`0192`、`0193`|`2400`|
|2472|[`mars/boost/thread/pthread/timespec.hpp`](../../../mars/boost/thread/pthread/timespec.hpp)|模板头：to_timespec|`0172`、`0192`、`0193`、`0423`、`2382`、`2488`、`pthread.h`、`sys/time.h`、`time.h`、`unistd.h`|`2461`、`2462`、`2463`、`2467`|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2473|[`mars/boost/thread/recursive_mutex.hpp`](../../../mars/boost/thread/recursive_mutex.hpp)|模板头：is_basic_lockable<recursive_mutex>|`2396`、`2451`、`2467`、`2500`|`2345`、`2391`、`2431`|
|2474|[`mars/boost/thread/reverse_lock.hpp`](../../../mars/boost/thread/reverse_lock.hpp)|模板头：reverse_lock|`2382`、`2384`、`2394`、`2446`、`2451`|—|
|2475|[`mars/boost/thread/scoped_thread.hpp`](../../../mars/boost/thread/scoped_thread.hpp)|模板头：strict_scoped_thread|`0192`、`0193`、`2382`、`2384`、`2394`、`2484`、`2486`|`2419`、`2420`、`2421`|
|2476|[`mars/boost/thread/shared_lock_guard.hpp`](../../../mars/boost/thread/shared_lock_guard.hpp)|模板头：shared_lock_guard|`2382`、`2384`、`2446`|—|
|2477|[`mars/boost/thread/shared_mutex.hpp`](../../../mars/boost/thread/shared_mutex.hpp)|模板头：is_basic_lockable<shared_mutex>|`2382`、`2451`、`2468`、`2501`|`2345`、`2399`|
|2478|[`mars/boost/thread/strict_lock.hpp`](../../../mars/boost/thread/strict_lock.hpp)|模板头：strict_lock|`0192`、`0193`、`2382`、`2384`、`2390`、`2406`、`2443`、`2446`、`2447`、`2450`、`2451`、`2507`|`2430`、`2431`、`2481`|
|2479|[`mars/boost/thread/sync_bounded_queue.hpp`](../../../mars/boost/thread/sync_bounded_queue.hpp)|模板头：sync_bounded_queue|`2358`|—|
|2480|[`mars/boost/thread/sync_queue.hpp`](../../../mars/boost/thread/sync_queue.hpp)|模板头：sync_queue|`2361`|—|
|2481|[`mars/boost/thread/synchronized_value.hpp`](../../../mars/boost/thread/synchronized_value.hpp)|模板头：const_strict_lock_ptr|`functional`、`0192`、`0193`、`0340`、`2382`、`2394`、`2442`、`2444`、`2445`、`2448`、`2453`、`2478`、`2654`、`2659`、`tuple`|—|
|2482|[`mars/boost/thread/testable_mutex.hpp`](../../../mars/boost/thread/testable_mutex.hpp)|模板头：testable_mutex|`0086`、`0087`、`0192`、`0193`、`2382`、`2486`|—|
|2483|[`mars/boost/thread/thread.hpp`](../../../mars/boost/thread/thread.hpp)|模板头：thread|`2399`、`2486`|`2345`、`2347`、`2391`、`2408`、`2409`、`2410`|
|2484|[`mars/boost/thread/thread_functors.hpp`](../../../mars/boost/thread/thread_functors.hpp)|模板头：detach|`0192`、`0193`、`2382`、`2384`、`2394`、`2486`|`2475`、`2485`|
|2485|[`mars/boost/thread/thread_guard.hpp`](../../../mars/boost/thread/thread_guard.hpp)|模板头：thread_guard|`0192`、`0193`、`2384`、`2394`、`2484`|—|
|2486|[`mars/boost/thread/thread_only.hpp`](../../../mars/boost/thread/thread_only.hpp)|模板头：thread_only|`2396`、`2398`、`2401`、`2470`、`2492`、`2502`|`0751`、`0753`、`2421`、`2432`、`2475`、`2482`、`2483`、`2484`、`2940`|
|2487|[`mars/boost/thread/thread_pool.hpp`](../../../mars/boost/thread/thread_pool.hpp)|模板头：thread_pool|`2408`|—|
|2488|[`mars/boost/thread/thread_time.hpp`](../../../mars/boost/thread/thread_time.hpp)|模板头：get_system_time|`0192`、`0193`、`0420`、`0428`、`0433`|`0753`、`2345`、`2432`、`2448`、`2462`、`2463`、`2467`、`2472`、`2494`、`2495`、`2501`、`2502`、`2506`|
|2489|[`mars/boost/thread/tss.hpp`](../../../mars/boost/thread/tss.hpp)|模板头：tss_cleanup_function|`0192`、`0193`、`2219`、`2382`、`2400`|`0751`、`0753`、`2345`、`2940`|
|2490|[`mars/boost/thread/user_scheduler.hpp`](../../../mars/boost/thread/user_scheduler.hpp)|模板头：user_scheduler|`0192`、`0193`、`2361`、`2382`、`2384`、`2394`、`2422`|—|

## mars/boost/thread/v2 · Boost 模板与平台实现 / 线程与同步 / v2

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2491|[`mars/boost/thread/v2/shared_mutex.hpp`](../../../mars/boost/thread/v2/shared_mutex.hpp)|模板头：shared_mutex|`boost/chrono.hpp`、`climits`、`2344`、`2364`、`2382`、`2453`|—|
|2492|[`mars/boost/thread/v2/thread.hpp`](../../../mars/boost/thread/v2/thread.hpp)|模板头：sleep_until|`0153`、`0174`、`2364`、`2382`、`2448`|`2486`|

## mars/boost/thread/win32 · Boost 模板与平台实现 / 线程与同步 / win32

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2493|[`mars/boost/thread/win32/basic_recursive_mutex.hpp`](../../../mars/boost/thread/win32/basic_recursive_mutex.hpp)|模板头：basic_recursive_mutex_impl|`0153`、`0174`、`0192`、`0193`、`2494`、`2504`|`2500`|
|2494|[`mars/boost/thread/win32/basic_timed_mutex.hpp`](../../../mars/boost/thread/win32/basic_timed_mutex.hpp)|模板头：basic_timed_mutex|`0086`、`0153`、`0174`、`0192`、`0193`、`0451`、`2488`、`2496`、`2504`、`2506`|`2493`、`2498`|
|2495|[`mars/boost/thread/win32/condition_variable.hpp`](../../../mars/boost/thread/win32/condition_variable.hpp)|模板头：basic_cv_list_entry|`algorithm`、`limits.h`、`0086`、`0153`、`0174`、`0192`、`0193`、`0555`、`2381`、`2445`、`2448`、`2453`、`2488`、`2496`、`2502`、`2504`、`2506`、`vector`|`2364`|
|2496|[`mars/boost/thread/win32/interlocked_read.hpp`](../../../mars/boost/thread/win32/interlocked_read.hpp)|模板头：interlocked_read_acquire|`0192`、`0193`、`0451`、`2382`|`2494`、`2495`、`2499`|
|2497|[`mars/boost/thread/win32/mfc_thread_init.hpp`](../../../mars/boost/thread/win32/mfc_thread_init.hpp)|模板头：WINAPI ExtRawDllMain|—|—|
|2498|[`mars/boost/thread/win32/mutex.hpp`](../../../mars/boost/thread/win32/mutex.hpp)|模板头：mutex|`0192`、`0193`、`2384`、`2406`、`2448`、`2494`|`2453`|
|2499|[`mars/boost/thread/win32/once.hpp`](../../../mars/boost/thread/win32/once.hpp)|模板头：once_flag|`cstddef`、`cstring`、`0086`、`0133`、`0192`、`0193`、`0336`、`0451`、`2337`、`2387`、`2394`、`2496`、`2504`|`2455`|
|2500|[`mars/boost/thread/win32/recursive_mutex.hpp`](../../../mars/boost/thread/win32/recursive_mutex.hpp)|模板头：recursive_mutex|`0192`、`0193`、`2384`、`2406`、`2448`、`2493`|`2473`|
|2501|[`mars/boost/thread/win32/shared_mutex.hpp`](../../../mars/boost/thread/win32/shared_mutex.hpp)|模板头：shared_mutex|`limits.h`、`0086`、`0153`、`0174`、`0192`、`0193`、`0451`、`2337`、`2384`、`2488`、`2504`|`2477`|
|2502|[`mars/boost/thread/win32/thread_data.hpp`](../../../mars/boost/thread/win32/thread_data.hpp)|模板头：thread_attributes|`map`、`0174`、`0192`、`0193`、`0555`、`1850`、`2382`、`2488`、`2503`、`2504`、`utility`、`vector`|`2486`、`2495`|
|2503|[`mars/boost/thread/win32/thread_heap_alloc.hpp`](../../../mars/boost/thread/win32/thread_heap_alloc.hpp)|模板头：do_heap_delete|`0086`、`0192`、`0193`、`0336`、`2382`、`2504`、`2507`、`new`、`stdexcept`、`windows.h`|`2400`、`2502`|
|2504|[`mars/boost/thread/win32/thread_primitives.hpp`](../../../mars/boost/thread/win32/thread_primitives.hpp)|模板头：__stdcall GetTickCount64emulation|`algorithm`、`kfuncs.h`、`0086`、`0192`、`0193`、`0451`、`1850`、`2382`、`2406`、`2507`、`thread`、`windows.h`|`2493`、`2494`、`2495`、`2499`、`2501`、`2502`、`2503`|

## mars/boost/thread · Boost 模板与平台实现 / 线程与同步

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2505|[`mars/boost/thread/with_lock_guard.hpp`](../../../mars/boost/thread/with_lock_guard.hpp)|模板头：with_lock_guard|`2445`、`2659`|—|
|2506|[`mars/boost/thread/xtime.hpp`](../../../mars/boost/thread/xtime.hpp)|模板头：xtime|`0192`、`0193`、`0378`、`0423`、`2382`、`2488`|`0751`、`2398`、`2462`、`2463`、`2494`、`2495`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2507|[`mars/boost/throw_exception.hpp`](../../../mars/boost/throw_exception.hpp)|模板头：throw_exception_assert_compatibility|`exception`、`0187`、`0379`、`0476`、`0486`|`0084`、`0085`、`0157`、`0164`、`0165`、`0343`、`0352`、`0355`、`0362`、`0375`、`0381`、`0383`、`0393`、`0399`、`0403`、`0493`、`0505`、`0561`、`0566`、`0594`、`0602`、`0604`、`0640`、`0743`、`0744`、`0749`、`1671`、`1691`、`2035`、`2214`、`2246`、`2285`、`2335`、`2346`、`2352`、`2353`、`2358`、`2359`、`2361`、`2430`、`2432`、`2462`、`2463`、`2467`、`2478`、`2503`、`2504`、`2508`、`2519`、`2666`|
|2508|[`mars/boost/token_functions.hpp`](../../../mars/boost/token_functions.hpp)|模板头：escaped_list_error|`algorithm`、`cctype`、`cwctype`、`0086`、`0187`、`0476`、`1475`、`2507`、`stdexcept`、`string`、`vector`|`2509`|
|2509|[`mars/boost/token_iterator.hpp`](../../../mars/boost/token_iterator.hpp)|模板头：token_iterator|`0086`、`0631`、`0636`、`2508`、`utility`|`2510`|
|2510|[`mars/boost/tokenizer.hpp`](../../../mars/boost/tokenizer.hpp)|模板头：tokenizer|`2509`|`0396`|

## mars/boost/tuple/detail · Boost 模板与平台实现 / tuple / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2511|[`mars/boost/tuple/detail/tuple_basic.hpp`](../../../mars/boost/tuple/detail/tuple_basic.hpp)|模板头：null_type|`0476`、`2535`、`2550`、`2660`、`utility`|`2512`|

## mars/boost/tuple · Boost 模板与平台实现 / tuple

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2512|[`mars/boost/tuple/tuple.hpp`](../../../mars/boost/tuple/tuple.hpp)|模板头：get|`0187`、`2215`、`2337`、`2511`|`2047`、`2050`、`2130`、`2243`、`2379`、`2388`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2513|[`mars/boost/type.hpp`](../../../mars/boost/type.hpp)|模板头：type|—|`0135`、`0590`、`0765`、`1668`、`1679`、`1691`|
|2514|[`mars/boost/type_index.hpp`](../../../mars/boost/type_index.hpp)|模板头：BOOST_NOEXCEPT|`0187`、`2515`、`2517`、`2518`、`2519`|`0084`、`2690`|

## mars/boost/type_index · Boost 模板与平台实现 / type_index

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2515|[`mars/boost/type_index/ctti_type_index.hpp`](../../../mars/boost/type_index/ctti_type_index.hpp)|模板头：ctti_data|`cstring`、`2337`、`2516`、`2520`、`2612`、`2615`|`2514`、`2517`|

## mars/boost/type_index/detail · Boost 模板与平台实现 / type_index / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2516|[`mars/boost/type_index/detail/compile_time_type_info.hpp`](../../../mars/boost/type_index/detail/compile_time_type_info.hpp)|模板头：ctti|`algorithm`、`0187`、`1446`、`1903`、`2337`|`2515`|
|2517|[`mars/boost/type_index/detail/ctti_register_class.hpp`](../../../mars/boost/type_index/detail/ctti_register_class.hpp)|模板头：ctti_register_class|`2515`|`2514`|
|2518|[`mars/boost/type_index/detail/stl_register_class.hpp`](../../../mars/boost/type_index/detail/stl_register_class.hpp)|模板头：stl_register_class|`2519`|`2514`|

## mars/boost/type_index · Boost 模板与平台实现 / type_index

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2519|[`mars/boost/type_index/stl_type_index.hpp`](../../../mars/boost/type_index/stl_type_index.hpp)|模板头：stl_type_index|`cstring`、`0331`、`1474`、`1475`、`1552`、`2337`、`2507`、`2520`、`2576`、`2597`、`2601`、`2606`、`2607`、`2612`、`2615`、`stdexcept`、`typeinfo`|`2514`、`2518`|
|2520|[`mars/boost/type_index/type_index_facade.hpp`](../../../mars/boost/type_index/type_index_facade.hpp)|模板头：type_index_facade|`cstring`、`iosfwd`、`0187`、`ostream`、`string`|`2515`、`2519`|

## mars/boost/type_traits · Boost 模板与平台实现 / 类型特征

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2521|[`mars/boost/type_traits/add_const.hpp`](../../../mars/boost/type_traits/add_const.hpp)|模板头：add_const|`2542`|`0040`、`0042`、`0634`、`2141`、`2161`、`2237`、`2534`、`2535`、`2556`、`2562`、`2607`、`2608`、`2690`|
|2522|[`mars/boost/type_traits/add_cv.hpp`](../../../mars/boost/type_traits/add_cv.hpp)|模板头：add_cv|`0187`|`2535`|
|2523|[`mars/boost/type_traits/add_lvalue_reference.hpp`](../../../mars/boost/type_traits/add_lvalue_reference.hpp)|模板头：add_lvalue_reference|`2525`|`0634`、`2556`、`2562`、`2578`|
|2524|[`mars/boost/type_traits/add_pointer.hpp`](../../../mars/boost/type_traits/add_pointer.hpp)|模板头：add_pointer|`2615`|`0634`、`2394`、`2536`、`2550`|
|2525|[`mars/boost/type_traits/add_reference.hpp`](../../../mars/boost/type_traits/add_reference.hpp)|模板头：add_reference_impl|`0187`、`0476`|`0044`、`0084`、`0631`、`1694`、`1695`、`2141`、`2161`、`2237`、`2251`、`2523`、`2554`、`2579`、`2582`、`2583`|
|2526|[`mars/boost/type_traits/add_rvalue_reference.hpp`](../../../mars/boost/type_traits/add_rvalue_reference.hpp)|模板头：add_rvalue_reference_helper|`0187`、`2597`、`2605`|`2537`、`2578`|
|2527|[`mars/boost/type_traits/add_volatile.hpp`](../../../mars/boost/type_traits/add_volatile.hpp)|模板头：add_volatile|`0187`|`2534`、`2535`、`2607`、`2608`|
|2528|[`mars/boost/type_traits/aligned_storage.hpp`](../../../mars/boost/type_traits/aligned_storage.hpp)|模板头：aligned_storage_imp|`cstddef`、`0187`、`0476`、`2529`、`2532`、`2594`、`2618`|`0083`、`2224`|
|2529|[`mars/boost/type_traits/alignment_of.hpp`](../../../mars/boost/type_traits/alignment_of.hpp)|模板头：alignment_of_hack|`cstddef`、`0187`、`2566`、`2568`|`0517`、`0592`、`1691`、`2222`、`2224`、`2265`、`2284`、`2329`、`2528`、`2618`、`2690`|
|2530|[`mars/boost/type_traits/common_type.hpp`](../../../mars/boost/type_traits/common_type.hpp)|模板头：common_type|`0187`、`2536`、`2537`、`2539`、`2548`|`0172`、`0173`|
|2531|[`mars/boost/type_traits/composite_traits.hpp`](../../../mars/boost/type_traits/composite_traits.hpp)|模板头：composite_traits|`2571`、`2583`、`2590`、`2591`、`2595`、`2597`、`2603`|`0517`|
|2532|[`mars/boost/type_traits/conditional.hpp`](../../../mars/boost/type_traits/conditional.hpp)|模板头：conditional|—|`2350`、`2355`、`2394`、`2432`、`2528`、`2534`、`2539`、`2540`、`2548`、`2607`、`2608`、`2618`|
|2533|[`mars/boost/type_traits/conversion_traits.hpp`](../../../mars/boost/type_traits/conversion_traits.hpp)|模板头：conversion_traits|`2578`|`0186`|
|2534|[`mars/boost/type_traits/copy_cv.hpp`](../../../mars/boost/type_traits/copy_cv.hpp)|模板头：copy_cv|`2521`、`2527`、`2532`、`2576`、`2606`|`2541`|
|2535|[`mars/boost/type_traits/cv_traits.hpp`](../../../mars/boost/type_traits/cv_traits.hpp)|模板头：cv_traits|`2521`、`2522`、`2527`、`2576`、`2606`、`2611`、`2612`、`2616`|`2511`|
|2536|[`mars/boost/type_traits/decay.hpp`](../../../mars/boost/type_traits/decay.hpp)|模板头：decay_imp|`2524`、`2571`、`2586`、`2610`、`2612`、`2615`|`0084`、`0358`、`0499`、`1691`、`2394`、`2395`、`2398`、`2432`、`2530`|
|2537|[`mars/boost/type_traits/declval.hpp`](../../../mars/boost/type_traits/declval.hpp)|模板头：declval|`0187`、`2526`|`2530`、`2554`、`2556`、`2572`、`2577`、`2578`、`2579`、`2581`、`2592`、`2593`、`2654`|

## mars/boost/type_traits/detail · Boost 模板与平台实现 / 类型特征 / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2538|[`mars/boost/type_traits/detail/common_arithmetic_type.hpp`](../../../mars/boost/type_traits/detail/common_arithmetic_type.hpp)|模板头：arithmetic_type<1>|`0187`|`2539`|
|2539|[`mars/boost/type_traits/detail/common_type_impl.hpp`](../../../mars/boost/type_traits/detail/common_type_impl.hpp)|模板头：common_type_impl<T, T>|`2532`、`2538`、`2540`、`2541`、`2575`、`2578`、`2591`、`2595`、`2603`、`2617`|`2530`|
|2540|[`mars/boost/type_traits/detail/composite_member_pointer_type.hpp`](../../../mars/boost/type_traits/detail/composite_member_pointer_type.hpp)|模板头：composite_member_pointer_type<T C::*, decltype(nullptr)>|`cstddef`、`0187`、`2532`、`2541`、`2574`、`2614`|`2539`|
|2541|[`mars/boost/type_traits/detail/composite_pointer_type.hpp`](../../../mars/boost/type_traits/detail/composite_pointer_type.hpp)|模板头：composite_pointer_type<T*, T*>|`cstddef`、`0187`、`2534`、`2574`、`2599`、`2605`、`2612`|`2539`、`2540`|
|2542|[`mars/boost/type_traits/detail/config.hpp`](../../../mars/boost/type_traits/detail/config.hpp)|模板头：config|`0187`、`0476`、`2692`|`2521`、`2547`、`2560`、`2568`、`2575`、`2578`、`2582`、`2583`、`2586`、`2590`、`2594`|
|2543|[`mars/boost/type_traits/detail/has_binary_operator.hpp`](../../../mars/boost/type_traits/detail/has_binary_operator.hpp)|模板头：no_operator|`0187`、`2549`、`2566`、`2574`、`2576`、`2578`、`2587`、`2588`、`2595`、`2599`、`2605`、`2612`、`2614`、`2615`|`2551`、`2552`、`2553`、`2557`、`2558`、`2559`|
|2544|[`mars/boost/type_traits/detail/is_function_ptr_helper.hpp`](../../../mars/boost/type_traits/detail/is_function_ptr_helper.hpp)|模板头：is_function_ptr_helper|—|`2586`|
|2545|[`mars/boost/type_traits/detail/is_function_ptr_tester.hpp`](../../../mars/boost/type_traits/detail/is_function_ptr_tester.hpp)|模板头：is_function_ptr_tester|`2549`|`2586`|
|2546|[`mars/boost/type_traits/detail/is_mem_fun_pointer_impl.hpp`](../../../mars/boost/type_traits/detail/is_mem_fun_pointer_impl.hpp)|模板头：is_mem_fun_pointer_impl|`0187`|`2590`|
|2547|[`mars/boost/type_traits/detail/is_mem_fun_pointer_tester.hpp`](../../../mars/boost/type_traits/detail/is_mem_fun_pointer_tester.hpp)|模板头：is_mem_fun_pointer_tester|`2542`、`2549`|`2590`|
|2548|[`mars/boost/type_traits/detail/mp_defer.hpp`](../../../mars/boost/type_traits/detail/mp_defer.hpp)|模板头：mp_valid_impl|`2532`、`2566`|`2530`|
|2549|[`mars/boost/type_traits/detail/yes_no_type.hpp`](../../../mars/boost/type_traits/detail/yes_no_type.hpp)|模板头：no_type|—|`0567`、`2168`、`2543`、`2545`、`2547`、`2569`、`2572`、`2575`、`2577`、`2578`、`2579`、`2580`、`2581`、`2586`、`2590`|

## mars/boost/type_traits · Boost 模板与平台实现 / 类型特征

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2550|[`mars/boost/type_traits/function_traits.hpp`](../../../mars/boost/type_traits/function_traits.hpp)|模板头：function_traits_helper<R (*)(void)>|`0187`、`2524`、`2586`|`0638`、`2252`、`2260`、`2511`、`2658`|
|2551|[`mars/boost/type_traits/has_left_shift.hpp`](../../../mars/boost/type_traits/has_left_shift.hpp)|模板头：has_left_shift|`2543`|`0641`|
|2552|[`mars/boost/type_traits/has_minus.hpp`](../../../mars/boost/type_traits/has_minus.hpp)|模板头：has_minus|`2543`|`1662`|
|2553|[`mars/boost/type_traits/has_minus_assign.hpp`](../../../mars/boost/type_traits/has_minus_assign.hpp)|模板头：has_minus_assign|`2543`|`1662`|
|2554|[`mars/boost/type_traits/has_nothrow_assign.hpp`](../../../mars/boost/type_traits/has_nothrow_assign.hpp)|模板头：has_nothrow_assign_imp|`2525`、`2537`、`2560`、`2566`、`2568`、`2571`、`2572`、`2576`、`2594`、`2597`、`2606`、`2615`|`2224`、`2592`|
|2555|[`mars/boost/type_traits/has_nothrow_constructor.hpp`](../../../mars/boost/type_traits/has_nothrow_constructor.hpp)|模板头：has_nothrow_constructor|`2561`、`2566`、`2568`、`2580`、`2609`|`1691`、`2690`|
|2556|[`mars/boost/type_traits/has_nothrow_copy.hpp`](../../../mars/boost/type_traits/has_nothrow_copy.hpp)|模板头：has_nothrow_copy_constructor|`2521`、`2523`、`2537`、`2562`、`2566`、`2568`、`2571`、`2579`、`2594`、`2597`、`2606`|`0457`、`2224`、`2593`、`2687`、`2690`|
|2557|[`mars/boost/type_traits/has_plus.hpp`](../../../mars/boost/type_traits/has_plus.hpp)|模板头：has_plus|`2543`|`1662`|
|2558|[`mars/boost/type_traits/has_plus_assign.hpp`](../../../mars/boost/type_traits/has_plus_assign.hpp)|模板头：has_plus_assign|`2543`|`1662`|
|2559|[`mars/boost/type_traits/has_right_shift.hpp`](../../../mars/boost/type_traits/has_right_shift.hpp)|模板头：has_right_shift|`2543`|`0641`|
|2560|[`mars/boost/type_traits/has_trivial_assign.hpp`](../../../mars/boost/type_traits/has_trivial_assign.hpp)|模板头：has_trivial_assign|`2542`、`2566`、`2568`、`2572`、`2576`、`2594`、`2606`|`2224`、`2554`、`2572`|
|2561|[`mars/boost/type_traits/has_trivial_constructor.hpp`](../../../mars/boost/type_traits/has_trivial_constructor.hpp)|模板头：has_trivial_constructor<void>|`2568`、`2580`、`2594`、`2599`、`2606`|`2152`、`2224`、`2268`、`2555`、`2602`|
|2562|[`mars/boost/type_traits/has_trivial_copy.hpp`](../../../mars/boost/type_traits/has_trivial_copy.hpp)|模板头：has_trivial_copy|`2521`、`2523`、`2568`、`2579`、`2594`、`2597`|`0517`、`2556`、`2602`|
|2563|[`mars/boost/type_traits/has_trivial_destructor.hpp`](../../../mars/boost/type_traits/has_trivial_destructor.hpp)|模板头：has_trivial_destructor|`2566`、`2568`、`2581`、`2594`、`2599`|`0517`、`2224`、`2268`、`2602`|
|2564|[`mars/boost/type_traits/has_trivial_move_assign.hpp`](../../../mars/boost/type_traits/has_trivial_move_assign.hpp)|模板头：has_trivial_move_assign|`2566`、`2568`、`2572`、`2576`、`2594`、`2597`、`2606`、`2611`|`2592`|
|2565|[`mars/boost/type_traits/has_trivial_move_constructor.hpp`](../../../mars/boost/type_traits/has_trivial_move_constructor.hpp)|模板头：has_trivial_move_constructor|`2566`、`2568`、`2577`、`2594`、`2606`、`2611`|`2593`|
|2566|[`mars/boost/type_traits/integral_constant.hpp`](../../../mars/boost/type_traits/integral_constant.hpp)|模板头：integral_constant|`0187`、`0476`|`0366`、`2210`、`2212`、`2434`、`2436`、`2447`、`2529`、`2543`、`2548`、`2554`、`2555`、`2556`、`2560`、`2563`、`2564`、`2565`、`2567`、`2569`、`2571`、`2572`、`2573`、`2575`、`2576`、`2577`、`2578`、`2580`、`2581`、`2583`、`2585`、`2588`、`2589`、`2590`、`2593`、`2595`、`2596`、`2598`、`2599`、`2603`、`2605`、`2606`、`2667`、`2688`、`2689`|
|2567|[`mars/boost/type_traits/integral_promotion.hpp`](../../../mars/boost/type_traits/integral_promotion.hpp)|模板头：need_promotion|`0187`、`2566`、`2576`、`2583`、`2606`、`2612`|`1662`|
|2568|[`mars/boost/type_traits/intrinsics.hpp`](../../../mars/boost/type_traits/intrinsics.hpp)|模板头：intrinsics|`algorithm`、`cstddef`、`0187`、`2542`、`2597`、`2599`、`2605`、`2606`、`msl_utility`、`type_traits.h`|`2529`、`2554`、`2555`、`2556`、`2560`、`2561`、`2562`、`2563`、`2564`、`2565`、`2569`、`2573`、`2575`、`2578`、`2582`、`2583`、`2593`、`2594`、`2596`、`2603`|
|2569|[`mars/boost/type_traits/is_abstract.hpp`](../../../mars/boost/type_traits/is_abstract.hpp)|模板头：is_abstract_imp|`2337`、`2549`、`2566`、`2568`、`2575`、`2596`|`0454`、`2183`、`2578`|
|2570|[`mars/boost/type_traits/is_arithmetic.hpp`](../../../mars/boost/type_traits/is_arithmetic.hpp)|模板头：is_arithmetic|`2585`、`2588`|`0172`、`0446`、`0643`、`0649`、`1671`、`1673`、`1683`、`2034`、`2578`、`2583`、`2587`、`2600`|
|2571|[`mars/boost/type_traits/is_array.hpp`](../../../mars/boost/type_traits/is_array.hpp)|模板头：is_array|`cstddef`、`2566`|`0499`、`0526`、`2049`、`2145`、`2146`、`2168`、`2183`、`2394`、`2531`、`2536`、`2554`、`2556`、`2575`、`2578`、`2579`、`2583`、`2590`、`2592`、`2593`|
|2572|[`mars/boost/type_traits/is_assignable.hpp`](../../../mars/boost/type_traits/is_assignable.hpp)|模板头：is_assignable_imp|`0476`、`2537`、`2549`、`2560`、`2566`、`2615`|`2554`、`2560`、`2564`|
|2573|[`mars/boost/type_traits/is_base_and_derived.hpp`](../../../mars/boost/type_traits/is_base_and_derived.hpp)|模板头：bd_helper|`0187`、`2337`、`2566`、`2568`、`2575`、`2578`、`2599`、`2612`|`0591`、`0612`、`0615`、`0638`、`1697`、`2183`、`2574`、`2579`、`2689`|
|2574|[`mars/boost/type_traits/is_base_of.hpp`](../../../mars/boost/type_traits/is_base_of.hpp)|模板头：is_base_of_imp|`2573`、`2575`、`2599`|`0383`、`0643`、`1691`、`2235`、`2387`、`2540`、`2541`、`2543`|
|2575|[`mars/boost/type_traits/is_class.hpp`](../../../mars/boost/type_traits/is_class.hpp)|模板头：is_class_impl|`2542`、`2549`、`2566`、`2568`、`2571`、`2586`、`2597`、`2600`、`2603`、`2605`|`0450`、`0638`、`0863`、`1473`、`1486`、`2159`、`2451`、`2539`、`2569`、`2573`、`2574`、`2581`、`2582`、`2583`、`2596`、`2602`、`2659`|
|2576|[`mars/boost/type_traits/is_const.hpp`](../../../mars/boost/type_traits/is_const.hpp)|模板头：is_const|`2566`|`0039`、`0048`、`0084`、`0450`、`0517`、`0629`、`0638`、`1717`、`2139`、`2146`、`2162`、`2181`、`2188`、`2519`、`2534`、`2535`、`2543`、`2554`、`2560`、`2564`、`2567`、`2607`、`2608`、`2670`、`2672`、`2690`|
|2577|[`mars/boost/type_traits/is_constructible.hpp`](../../../mars/boost/type_traits/is_constructible.hpp)|模板头：is_constructible_imp|`0476`、`2537`、`2549`、`2566`、`2578`、`2580`、`2581`|`2565`、`2579`|
|2578|[`mars/boost/type_traits/is_convertible.hpp`](../../../mars/boost/type_traits/is_convertible.hpp)|模板头：or_helper|`2523`、`2526`、`2537`、`2542`、`2549`、`2566`、`2568`、`2569`、`2570`、`2571`、`2586`、`2599`、`2605`、`2615`|`0172`、`0358`、`0562`、`0563`、`0566`、`0584`、`0621`、`0626`、`0629`、`0630`、`0631`、`0632`、`0634`、`0636`、`0766`、`1706`、`1707`、`2050`、`2146`、`2183`、`2389`、`2394`、`2533`、`2539`、`2543`、`2573`、`2577`、`2582`、`2583`|
|2579|[`mars/boost/type_traits/is_copy_constructible.hpp`](../../../mars/boost/type_traits/is_copy_constructible.hpp)|模板头：is_copy_constructible|`0187`、`0476`、`1664`、`2525`、`2537`、`2549`、`2571`、`2573`、`2577`、`2598`|`2350`、`2355`、`2432`、`2556`、`2562`|
|2580|[`mars/boost/type_traits/is_default_constructible.hpp`](../../../mars/boost/type_traits/is_default_constructible.hpp)|模板头：is_default_constructible_imp|`0476`、`2549`、`2566`、`2594`|`2555`、`2561`、`2577`|
|2581|[`mars/boost/type_traits/is_destructible.hpp`](../../../mars/boost/type_traits/is_destructible.hpp)|模板头：is_destructible_imp|`0476`、`2537`、`2549`、`2566`、`2575`、`2594`|`2563`、`2577`|
|2582|[`mars/boost/type_traits/is_empty.hpp`](../../../mars/boost/type_traits/is_empty.hpp)|模板头：empty_helper_t1|`2525`、`2542`、`2568`、`2575`、`2578`、`2612`|`0044`、`0146`、`2602`|
|2583|[`mars/boost/type_traits/is_enum.hpp`](../../../mars/boost/type_traits/is_enum.hpp)|模板头：is_class_or_union|`2525`、`2542`、`2566`、`2568`、`2570`、`2571`、`2575`、`2578`、`2586`、`2597`、`2603`|`0446`、`0527`、`2531`、`2567`、`2600`、`2601`、`2604`、`2607`、`2608`|
|2584|[`mars/boost/type_traits/is_float.hpp`](../../../mars/boost/type_traits/is_float.hpp)|模板头：is_float|`2585`|`0641`、`0642`、`0643`|
|2585|[`mars/boost/type_traits/is_floating_point.hpp`](../../../mars/boost/type_traits/is_floating_point.hpp)|模板头：is_floating_point|`2566`|`0044`、`0172`、`0760`、`0762`、`0765`、`0766`、`2570`、`2584`|
|2586|[`mars/boost/type_traits/is_function.hpp`](../../../mars/boost/type_traits/is_function.hpp)|模板头：is_function_chooser|`2542`、`2544`、`2545`、`2549`、`2597`|`0450`、`0638`、`2183`、`2240`、`2256`、`2394`、`2536`、`2550`、`2575`、`2578`、`2583`、`2594`、`2626`、`2627`、`2642`|
|2587|[`mars/boost/type_traits/is_fundamental.hpp`](../../../mars/boost/type_traits/is_fundamental.hpp)|模板头：is_fundamental|`2570`、`2605`|`2432`、`2543`|
|2588|[`mars/boost/type_traits/is_integral.hpp`](../../../mars/boost/type_traits/is_integral.hpp)|模板头：is_integral|`0187`、`2566`|`0044`、`0092`、`0498`、`0505`、`0517`、`0527`、`0562`、`0633`、`0641`、`0642`、`0643`、`0765`、`0766`、`1662`、`2039`、`2543`、`2570`、`2601`、`2604`、`2607`、`2608`|
|2589|[`mars/boost/type_traits/is_lvalue_reference.hpp`](../../../mars/boost/type_traits/is_lvalue_reference.hpp)|模板头：is_lvalue_reference|`2566`|`1691`、`2597`|
|2590|[`mars/boost/type_traits/is_member_function_pointer.hpp`](../../../mars/boost/type_traits/is_member_function_pointer.hpp)|模板头：is_member_function_pointer|`0476`、`2542`、`2546`、`2547`、`2549`、`2566`、`2571`、`2597`、`2612`|`0450`、`2159`、`2387`、`2531`、`2591`、`2659`|
|2591|[`mars/boost/type_traits/is_member_pointer.hpp`](../../../mars/boost/type_traits/is_member_pointer.hpp)|模板头：is_member_pointer|`0476`、`2590`|`0450`、`2531`、`2539`、`2600`|
|2592|[`mars/boost/type_traits/is_nothrow_move_assignable.hpp`](../../../mars/boost/type_traits/is_nothrow_move_assignable.hpp)|模板头：is_nothrow_move_assignable|`0187`、`2537`、`2554`、`2564`、`2571`、`2597`、`2656`|`1691`、`2690`|
|2593|[`mars/boost/type_traits/is_nothrow_move_constructible.hpp`](../../../mars/boost/type_traits/is_nothrow_move_constructible.hpp)|模板头：is_nothrow_move_constructible|`0187`、`0476`、`2537`、`2556`、`2565`、`2566`、`2568`、`2571`、`2656`|`1691`、`2687`、`2690`|
|2594|[`mars/boost/type_traits/is_pod.hpp`](../../../mars/boost/type_traits/is_pod.hpp)|模板头：is_pod|`cstddef`、`2542`、`2568`、`2586`、`2600`、`2605`|`0146`、`0634`、`2528`、`2554`、`2556`、`2560`、`2561`、`2562`、`2563`、`2564`、`2565`、`2580`、`2581`、`2618`、`2667`|
|2595|[`mars/boost/type_traits/is_pointer.hpp`](../../../mars/boost/type_traits/is_pointer.hpp)|模板头：is_pointer|`2566`|`0446`、`0450`、`0527`、`0642`、`2145`、`2146`、`2183`、`2240`、`2387`、`2531`、`2539`、`2543`、`2600`、`2614`、`2659`|
|2596|[`mars/boost/type_traits/is_polymorphic.hpp`](../../../mars/boost/type_traits/is_polymorphic.hpp)|模板头：is_polymorphic_imp1|`0476`、`2566`、`2568`、`2575`|`2569`|
|2597|[`mars/boost/type_traits/is_reference.hpp`](../../../mars/boost/type_traits/is_reference.hpp)|模板头：is_reference|`2589`、`2598`|`0084`、`0450`、`0629`、`0638`、`0883`、`1444`、`1691`、`1706`、`1707`、`2139`、`2141`、`2202`、`2519`、`2526`、`2531`、`2554`、`2556`、`2562`、`2564`、`2568`、`2575`、`2583`、`2586`、`2590`、`2592`|
|2598|[`mars/boost/type_traits/is_rvalue_reference.hpp`](../../../mars/boost/type_traits/is_rvalue_reference.hpp)|模板头：is_rvalue_reference|`0187`、`2566`|`1691`、`2579`、`2597`、`2690`|
|2599|[`mars/boost/type_traits/is_same.hpp`](../../../mars/boost/type_traits/is_same.hpp)|模板头：is_same|`2566`|`0045`、`0046`、`0047`、`0048`、`0056`、`0057`、`0084`、`0186`、`0358`、`0362`、`0497`、`0568`、`0590`、`0602`、`0603`、`0606`、`0629`、`0631`、`0633`、`0634`、`0636`、`0645`、`0649`、`0759`、`0766`、`0852`、`0854`、`0856`、`0868`、`0874`、`1425`、`1426`、`1427`、`1486`、`1488`、`1568`、`1576`、`1578`、`1603`、`1673`、`1674`、`1676`、`1691`、`1694`、`1706`、`1711`、`1717`、`1719`、`2160`、`2162`、`2166`、`2183`、`2346`、`2398`、`2430`、`2541`、`2543`、`2561`、`2563`、`2568`、`2573`、`2574`、`2578`、`2607`、`2608`、`2651`、`2687`、`2690`、`2810`|
|2600|[`mars/boost/type_traits/is_scalar.hpp`](../../../mars/boost/type_traits/is_scalar.hpp)|模板头：is_scalar|`0187`、`2570`、`2583`、`2591`、`2595`|`0046`、`0047`、`2575`、`2594`|
|2601|[`mars/boost/type_traits/is_signed.hpp`](../../../mars/boost/type_traits/is_signed.hpp)|模板头：is_signed_values|`climits`、`2583`、`2588`、`2612`|`0092`、`0643`、`0647`、`2039`、`2519`、`2607`、`2608`|
|2602|[`mars/boost/type_traits/is_stateless.hpp`](../../../mars/boost/type_traits/is_stateless.hpp)|模板头：is_stateless|`0187`、`2561`、`2562`、`2563`、`2575`、`2582`|`0146`|
|2603|[`mars/boost/type_traits/is_union.hpp`](../../../mars/boost/type_traits/is_union.hpp)|模板头：is_union|`2566`、`2568`|`2531`、`2539`、`2575`、`2583`|
|2604|[`mars/boost/type_traits/is_unsigned.hpp`](../../../mars/boost/type_traits/is_unsigned.hpp)|模板头：is_unsigned_values|`climits`、`2583`、`2588`、`2612`|`0172`、`1662`、`2607`、`2608`|
|2605|[`mars/boost/type_traits/is_void.hpp`](../../../mars/boost/type_traits/is_void.hpp)|模板头：is_void|`2566`|`0186`、`0505`、`2151`、`2251`、`2260`、`2346`、`2432`、`2526`、`2541`、`2543`、`2568`、`2575`、`2578`、`2587`、`2594`|
|2606|[`mars/boost/type_traits/is_volatile.hpp`](../../../mars/boost/type_traits/is_volatile.hpp)|模板头：is_volatile|`2566`|`0450`、`0517`、`2519`、`2534`、`2535`、`2554`、`2556`、`2560`、`2561`、`2564`、`2565`、`2567`、`2568`、`2607`、`2608`|
|2607|[`mars/boost/type_traits/make_signed.hpp`](../../../mars/boost/type_traits/make_signed.hpp)|模板头：make_signed|`2337`、`2521`、`2527`、`2532`、`2576`、`2583`、`2588`、`2599`、`2601`、`2604`、`2606`、`2612`|`0125`、`0127`、`0128`、`1662`、`2519`|
|2608|[`mars/boost/type_traits/make_unsigned.hpp`](../../../mars/boost/type_traits/make_unsigned.hpp)|模板头：make_unsigned|`2337`、`2521`、`2527`、`2532`、`2576`、`2583`、`2588`、`2599`、`2601`、`2604`、`2606`、`2612`|`0642`、`0643`、`0647`、`2024`、`2039`、`2201`|
|2609|[`mars/boost/type_traits/remove_all_extents.hpp`](../../../mars/boost/type_traits/remove_all_extents.hpp)|模板头：remove_all_extents|`cstddef`、`0187`、`0476`|`2555`|
|2610|[`mars/boost/type_traits/remove_bounds.hpp`](../../../mars/boost/type_traits/remove_bounds.hpp)|模板头：remove_bounds|`2613`|`2536`|
|2611|[`mars/boost/type_traits/remove_const.hpp`](../../../mars/boost/type_traits/remove_const.hpp)|模板头：remove_const|`cstddef`、`0187`、`0476`|`0044`、`0046`、`0047`、`0067`、`0634`、`0638`、`1691`、`1695`、`2136`、`2141`、`2161`、`2181`、`2201`、`2222`、`2535`、`2564`、`2565`|
|2612|[`mars/boost/type_traits/remove_cv.hpp`](../../../mars/boost/type_traits/remove_cv.hpp)|模板头：remove_cv|`cstddef`、`0187`、`0476`|`0084`、`0450`、`0562`、`0766`、`1673`、`1677`、`2146`、`2162`、`2267`、`2394`、`2515`、`2519`、`2535`、`2536`、`2541`、`2543`、`2567`、`2573`、`2582`、`2590`、`2601`、`2604`、`2607`、`2608`、`2614`、`2651`、`2659`|
|2613|[`mars/boost/type_traits/remove_extent.hpp`](../../../mars/boost/type_traits/remove_extent.hpp)|模板头：remove_extent|`cstddef`、`0187`、`0476`|`2049`、`2394`、`2610`|
|2614|[`mars/boost/type_traits/remove_pointer.hpp`](../../../mars/boost/type_traits/remove_pointer.hpp)|模板头：remove_pointer_imp|`0187`、`2595`、`2612`|`0450`、`2146`、`2188`、`2240`、`2540`、`2543`|
|2615|[`mars/boost/type_traits/remove_reference.hpp`](../../../mars/boost/type_traits/remove_reference.hpp)|模板头：remove_rvalue_ref|`0187`、`0476`|`0040`、`0042`、`0084`、`0450`、`0562`、`0631`、`0634`、`0638`、`1691`、`1717`、`2134`、`2136`、`2137`、`2139`、`2141`、`2147`、`2161`、`2173`、`2178`、`2190`、`2198`、`2202`、`2387`、`2394`、`2398`、`2515`、`2519`、`2524`、`2536`、`2543`、`2554`、`2572`、`2578`、`2651`、`2659`、`2679`|
|2616|[`mars/boost/type_traits/remove_volatile.hpp`](../../../mars/boost/type_traits/remove_volatile.hpp)|模板头：remove_volatile|`cstddef`、`0187`、`0476`|`2535`|
|2617|[`mars/boost/type_traits/type_identity.hpp`](../../../mars/boost/type_traits/type_identity.hpp)|模板头：type_identity|—|`2539`|
|2618|[`mars/boost/type_traits/type_with_alignment.hpp`](../../../mars/boost/type_traits/type_with_alignment.hpp)|模板头：max_align|`cstddef`、`0187`、`0476`、`2337`、`2529`、`2532`、`2594`|`0592`、`1691`、`2222`、`2284`、`2329`、`2528`|

## mars/boost/typeof/dmc · Boost 模板与平台实现 / typeof / dmc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2619|[`mars/boost/typeof/dmc/typeof_impl.hpp`](../../../mars/boost/typeof/dmc/typeof_impl.hpp)|模板头：encode_counter|`0187`、`0476`、`1480`|`2641`|

## mars/boost/typeof · Boost 模板与平台实现 / typeof

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2620|[`mars/boost/typeof/encode_decode.hpp`](../../../mars/boost/typeof/encode_decode.hpp)|模板头：encode_type|`1453`、`1547`、`2624`|`2625`、`2628`、`2637`、`2642`|
|2621|[`mars/boost/typeof/encode_decode_params.hpp`](../../../mars/boost/typeof/encode_decode_params.hpp)|模板头：encode_decode_params|`1870`、`1986`|`2628`、`2630`、`2632`|
|2622|[`mars/boost/typeof/int_encoding.hpp`](../../../mars/boost/typeof/int_encoding.hpp)|模板头：get_unsigned|`0187`、`1475`、`1590`|`2637`|
|2623|[`mars/boost/typeof/integral_template_param.hpp`](../../../mars/boost/typeof/integral_template_param.hpp)|模板头：integral_template_param|—|`2637`|
|2624|[`mars/boost/typeof/message.hpp`](../../../mars/boost/typeof/message.hpp)|模板头：message|—|`2620`、`2641`|
|2625|[`mars/boost/typeof/modifiers.hpp`](../../../mars/boost/typeof/modifiers.hpp)|模板头：modifiers|`1904`、`2620`|`2641`|

## mars/boost/typeof/msvc · Boost 模板与平台实现 / typeof / msvc

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2626|[`mars/boost/typeof/msvc/typeof_impl.hpp`](../../../mars/boost/typeof/msvc/typeof_impl.hpp)|模板头：encode_counter|`0187`、`0476`、`1480`、`2586`、`2656`、`typeinfo`|`2641`|

## mars/boost/typeof · Boost 模板与平台实现 / typeof

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2627|[`mars/boost/typeof/native.hpp`](../../../mars/boost/typeof/native.hpp)|模板头：native|`2586`、`2656`|`2641`|
|2628|[`mars/boost/typeof/pointers_data_members.hpp`](../../../mars/boost/typeof/pointers_data_members.hpp)|模板头：encode_type_impl<V, P0 P1::*>|`2620`、`2621`|`2641`|
|2629|[`mars/boost/typeof/register_functions.hpp`](../../../mars/boost/typeof/register_functions.hpp)|模板头：register_functions|`1859`、`1870`、`1887`、`1912`、`1913`、`1941`、`1974`、`1976`、`1984`|`2641`|
|2630|[`mars/boost/typeof/register_functions_iterate.hpp`](../../../mars/boost/typeof/register_functions_iterate.hpp)|模板头：encode_type_impl<V, R(*)(BOOST_PP_ENUM_PARAMS(n, P))>|`2621`、`2632`|—|
|2631|[`mars/boost/typeof/register_fundamental.hpp`](../../../mars/boost/typeof/register_fundamental.hpp)|模板头：register_fundamental|`2641`|`2641`|
|2632|[`mars/boost/typeof/register_mem_functions.hpp`](../../../mars/boost/typeof/register_mem_functions.hpp)|模板头：encode_type_impl<V, R(T::*)(BOOST_PP_ENUM_PARAMS(n, P)) BOOST_TYPEOF_qualifier>|`2621`|`2630`|

## mars/boost/typeof/std · Boost 模板与平台实现 / typeof / std

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2633|[`mars/boost/typeof/std/complex.hpp`](../../../mars/boost/typeof/std/complex.hpp)|模板头：complex|`complex`、`2641`|`0045`|
|2634|[`mars/boost/typeof/std/memory.hpp`](../../../mars/boost/typeof/std/memory.hpp)|模板头：memory|`2641`、`memory`|`2636`|
|2635|[`mars/boost/typeof/std/valarray.hpp`](../../../mars/boost/typeof/std/valarray.hpp)|模板头：valarray|`2641`、`valarray`|`0046`|
|2636|[`mars/boost/typeof/std/vector.hpp`](../../../mars/boost/typeof/std/vector.hpp)|模板头：vector|`2634`、`2641`、`vector`|`0047`|

## mars/boost/typeof · Boost 模板与平台实现 / typeof

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2637|[`mars/boost/typeof/template_encoding.hpp`](../../../mars/boost/typeof/template_encoding.hpp)|模板头：template_encoding|`1870`、`1884`、`1893`、`1982`、`1986`、`1989`、`1997`、`2004`、`2016`、`2620`、`2622`、`2623`、`2638`、`2640`|`2641`|
|2638|[`mars/boost/typeof/template_template_param.hpp`](../../../mars/boost/typeof/template_template_param.hpp)|模板头：encode_template|`1960`、`1993`、`1995`|`2637`|
|2639|[`mars/boost/typeof/type_encoding.hpp`](../../../mars/boost/typeof/type_encoding.hpp)|模板头：type_encoding|—|`2641`|
|2640|[`mars/boost/typeof/type_template_param.hpp`](../../../mars/boost/typeof/type_template_param.hpp)|模板头：type_template_param|—|`2637`|
|2641|[`mars/boost/typeof/typeof.hpp`](../../../mars/boost/typeof/typeof.hpp)|模板头：typeof|`2619`、`2624`、`2625`、`2626`、`2627`、`2628`、`2629`、`2631`、`2637`、`2639`、`2642`、`2643`|`0044`、`2631`、`2633`、`2634`、`2635`、`2636`|
|2642|[`mars/boost/typeof/typeof_impl.hpp`](../../../mars/boost/typeof/typeof_impl.hpp)|模板头：sizer|`1590`、`1974`、`2586`、`2620`、`2644`、`2656`|`2641`|
|2643|[`mars/boost/typeof/unsupported.hpp`](../../../mars/boost/typeof/unsupported.hpp)|模板头：typeof_emulation_is_unsupported_on_this_compiler|—|`2641`|
|2644|[`mars/boost/typeof/vector.hpp`](../../../mars/boost/typeof/vector.hpp)|模板头：push_back|`1480`、`1870`、`1871`、`1882`、`1887`、`1897`、`1913`、`1942`、`1943`、`1959`、`1965`、`1966`、`2645`、`2646`、`2647`、`2648`|`2642`|
|2645|[`mars/boost/typeof/vector100.hpp`](../../../mars/boost/typeof/vector100.hpp)|模板头：v_iter<V, mpl::int_<0> >|—|`2644`|
|2646|[`mars/boost/typeof/vector150.hpp`](../../../mars/boost/typeof/vector150.hpp)|模板头：v_iter<V, mpl::int_<0> >|—|`2644`|
|2647|[`mars/boost/typeof/vector200.hpp`](../../../mars/boost/typeof/vector200.hpp)|模板头：v_iter<V, mpl::int_<0> >|—|`2644`|
|2648|[`mars/boost/typeof/vector50.hpp`](../../../mars/boost/typeof/vector50.hpp)|模板头：v_iter<V, mpl::int_<0> >|—|`2644`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2649|[`mars/boost/utility.hpp`](../../../mars/boost/utility.hpp)|模板头：utility|`0152`、`1662`、`1664`、`2650`、`2651`、`2652`、`2656`、`2658`|`0352`、`0355`、`0360`、`2200`|

## mars/boost/utility · Boost 模板与平台实现 / utility

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2650|[`mars/boost/utility/addressof.hpp`](../../../mars/boost/utility/addressof.hpp)|模板头：addressof|`0329`|`0338`、`0634`、`2162`、`2188`、`2240`、`2649`|
|2651|[`mars/boost/utility/base_from_member.hpp`](../../../mars/boost/utility/base_from_member.hpp)|模板头：remove_cv_ref|`0187`、`1863`、`1975`、`1976`、`1987`、`2599`、`2612`、`2615`、`2656`|`2649`|
|2652|[`mars/boost/utility/binary.hpp`](../../../mars/boost/utility/binary.hpp)|模板头：binary|`1864`、`1870`、`1876`、`1885`、`1902`、`1904`、`1989`、`2002`、`2004`|`2649`|
|2653|[`mars/boost/utility/compare_pointees.hpp`](../../../mars/boost/utility/compare_pointees.hpp)|模板头：equal_pointees_t|`functional`|`1691`|
|2654|[`mars/boost/utility/declval.hpp`](../../../mars/boost/utility/declval.hpp)|模板头：declval|`2537`|`2481`、`2659`、`2672`、`2690`|

## mars/boost/utility/detail · Boost 模板与平台实现 / utility / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2655|[`mars/boost/utility/detail/result_of_iterate.hpp`](../../../mars/boost/utility/detail/result_of_iterate.hpp)|模板头：tr1_result_of<F(BOOST_RESULT_OF_ARGS)>|—|—|

## mars/boost/utility · Boost 模板与平台实现 / utility

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2656|[`mars/boost/utility/enable_if.hpp`](../../../mars/boost/utility/enable_if.hpp)|模板头：enable_if|`0332`|`0039`、`0044`、`0045`、`0046`、`0047`、`0048`、`0056`、`0057`、`0084`、`0172`、`0362`、`0485`、`0489`、`0497`、`0499`、`0517`、`0524`、`0526`、`0527`、`0566`、`0585`、`0763`、`1716`、`2034`、`2078`、`2139`、`2162`、`2178`、`2183`、`2201`、`2251`、`2260`、`2343`、`2592`、`2593`、`2626`、`2627`、`2642`、`2649`、`2651`、`2659`、`2670`、`2690`|
|2657|[`mars/boost/utility/explicit_operator_bool.hpp`](../../../mars/boost/utility/explicit_operator_bool.hpp)|模板头：explicit_operator_bool|`0333`|`0343`、`0359`、`0362`|
|2658|[`mars/boost/utility/identity_type.hpp`](../../../mars/boost/utility/identity_type.hpp)|模板头：identity_type|`2550`|`2649`|
|2659|[`mars/boost/utility/result_of.hpp`](../../../mars/boost/utility/result_of.hpp)|模板头：result_of_private_type|`0187`、`0476`、`1446`、`1462`、`1473`、`1474`、`1475`、`1552`、`1870`、`1905`、`1941`、`1975`、`1976`、`1981`、`1984`、`2575`、`2590`、`2595`、`2612`、`2615`、`2654`、`2656`|`0638`、`1703`、`2059`、`2147`、`2346`、`2388`、`2432`、`2481`、`2505`、`2810`|
|2660|[`mars/boost/utility/swap.hpp`](../../../mars/boost/utility/swap.hpp)|模板头：swap|`0340`|`2225`、`2511`|

## mars/boost/uuid/detail · Boost 模板与平台实现 / uuid / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2661|[`mars/boost/uuid/detail/config.hpp`](../../../mars/boost/uuid/detail/config.hpp)|模板头：config|`0187`|`2667`|
|2662|[`mars/boost/uuid/detail/uuid_generic.hpp`](../../../mars/boost/uuid/detail/uuid_generic.hpp)|模板头：uuid::is_nil|`string.h`|`2667`|
|2663|[`mars/boost/uuid/detail/uuid_x86.hpp`](../../../mars/boost/uuid/detail/uuid_x86.hpp)|模板头：__m128i load_unaligned_si128|`emmintrin.h`、`pmmintrin.h`、`smmintrin.h`|`2667`|

## mars/boost/uuid · Boost 模板与平台实现 / uuid

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2664|[`mars/boost/uuid/random_generator.hpp`](../../../mars/boost/uuid/random_generator.hpp)|模板头：basic_random_generator|`limits`、`0086`、`2038`、`2040`、`2042`、`2219`、`2665`、`2667`|—|
|2665|[`mars/boost/uuid/seed_rng.hpp`](../../../mars/boost/uuid/seed_rng.hpp)|模板头：seed_rng|`cstdio`、`cstdlib`、`cstring`、`ctime`、`limits`、`0187`、`0337`、`0470`、`0472`、`0473`、`0475`、`0634`、`2666`、`sys/time.h`、`sys/types.h`、`unistd.h`|`2664`|
|2666|[`mars/boost/uuid/sha1.hpp`](../../../mars/boost/uuid/sha1.hpp)|模板头：sha1|`cstddef`、`2337`、`2507`、`stdexcept`、`string`|`2665`|
|2667|[`mars/boost/uuid/uuid.hpp`](../../../mars/boost/uuid/uuid.hpp)|模板头：uuid|`cstddef`、`0378`、`2566`、`2594`、`2661`、`2662`、`2663`|`2664`、`2668`|
|2668|[`mars/boost/uuid/uuid_io.hpp`](../../../mars/boost/uuid/uuid_io.hpp)|模板头：to_char|`algorithm`、`ios`、`istream`、`locale`、`0557`、`2667`、`ostream`|—|

## mars/boost/variant · Boost 模板与平台实现 / variant

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2669|[`mars/boost/variant/apply_visitor.hpp`](../../../mars/boost/variant/apply_visitor.hpp)|模板头：apply_visitor|`2670`、`2671`、`2672`|`2258`、`2680`|

## mars/boost/variant/detail · Boost 模板与平台实现 / variant / 内部实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2670|[`mars/boost/variant/detail/apply_visitor_binary.hpp`](../../../mars/boost/variant/detail/apply_visitor_binary.hpp)|模板头：apply_visitor_binary_invoke|`0187`、`0476`、`1549`、`2576`、`2656`、`2672`、`2678`、`2679`|`2669`、`2671`|
|2671|[`mars/boost/variant/detail/apply_visitor_delayed.hpp`](../../../mars/boost/variant/detail/apply_visitor_delayed.hpp)|模板头：apply_visitor_delayed_t|`0332`、`2670`、`2672`、`2678`、`2679`、`2691`|`2669`|
|2672|[`mars/boost/variant/detail/apply_visitor_unary.hpp`](../../../mars/boost/variant/detail/apply_visitor_unary.hpp)|模板头：result_multideduce1|`0187`、`0332`、`0476`、`0797`、`1453`、`1454`、`1549`、`1588`、`2576`、`2654`、`2678`、`2679`|`2669`、`2670`、`2671`|
|2673|[`mars/boost/variant/detail/backup_holder.hpp`](../../../mars/boost/variant/detail/backup_holder.hpp)|模板头：backup_holder|`0086`、`0187`|`2687`、`2690`|
|2674|[`mars/boost/variant/detail/cast_storage.hpp`](../../../mars/boost/variant/detail/cast_storage.hpp)|模板头：cast_storage|`0187`|`2687`|
|2675|[`mars/boost/variant/detail/config.hpp`](../../../mars/boost/variant/detail/config.hpp)|模板头：config|`0187`、`0476`|`2690`、`2691`|
|2676|[`mars/boost/variant/detail/enable_recursive_fwd.hpp`](../../../mars/boost/variant/detail/enable_recursive_fwd.hpp)|模板头：recursive_flag|`0827`、`1446`、`1447`|`2690`|
|2677|[`mars/boost/variant/detail/forced_return.hpp`](../../../mars/boost/variant/detail/forced_return.hpp)|模板头：forced_return|`0086`、`0187`、`2678`|`2687`、`2690`|
|2678|[`mars/boost/variant/detail/generic_result_type.hpp`](../../../mars/boost/variant/detail/generic_result_type.hpp)|模板头：fake_return_void|`0187`|`2670`、`2671`、`2672`、`2677`、`2687`、`2690`|
|2679|[`mars/boost/variant/detail/has_result_type.hpp`](../../../mars/boost/variant/detail/has_result_type.hpp)|模板头：has_result_type|`0187`、`2615`|`2670`、`2671`、`2672`|
|2680|[`mars/boost/variant/detail/hash_variant.hpp`](../../../mars/boost/variant/detail/hash_variant.hpp)|模板头：variant_hasher|`0529`、`2669`、`2689`、`2691`|`2690`|
|2681|[`mars/boost/variant/detail/initializer.hpp`](../../../mars/boost/variant/detail/initializer.hpp)|模板头：make_initializer_node|`0150`、`0187`、`0457`、`1436`、`1453`、`1480`、`1487`、`1547`、`1553`、`1560`、`1870`、`1896`、`1965`、`2683`、`2688`、`2691`、`new`|`2690`|
|2682|[`mars/boost/variant/detail/make_variant_list.hpp`](../../../mars/boost/variant/detail/make_variant_list.hpp)|模板头：make_variant_list|`1501`、`1870`、`1896`、`2691`|`2690`|
|2683|[`mars/boost/variant/detail/move.hpp`](../../../mars/boost/variant/detail/move.hpp)|模板头：move_swap|`iterator`、`0187`、`0476`、`0772`、`0790`、`new`|`2681`、`2690`|
|2684|[`mars/boost/variant/detail/over_sequence.hpp`](../../../mars/boost/variant/detail/over_sequence.hpp)|模板头：over_sequence|`0827`|`2690`|
|2685|[`mars/boost/variant/detail/substitute_fwd.hpp`](../../../mars/boost/variant/detail/substitute_fwd.hpp)|模板头：substitute_fwd|`0827`、`0848`、`0875`、`1432`、`1481`|`2691`|
|2686|[`mars/boost/variant/detail/variant_io.hpp`](../../../mars/boost/variant/detail/variant_io.hpp)|模板头：printer|`iosfwd`、`0460`、`2689`、`2691`|`2690`|
|2687|[`mars/boost/variant/detail/visitation_impl.hpp`](../../../mars/boost/variant/detail/visitation_impl.hpp)|模板头：apply_visitor_unrolled|`0187`、`1446`、`1453`、`1462`、`1474`、`1480`、`1498`、`1547`、`1552`、`1870`、`1913`、`1965`、`2556`、`2593`、`2599`、`2673`、`2674`、`2677`、`2678`、`2691`|`2690`|

## mars/boost/variant · Boost 模板与平台实现 / variant

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2688|[`mars/boost/variant/recursive_wrapper_fwd.hpp`](../../../mars/boost/variant/recursive_wrapper_fwd.hpp)|模板头：is_recursive_wrapper_impl|`0827`、`0878`、`2566`|`2681`、`2690`|
|2689|[`mars/boost/variant/static_visitor.hpp`](../../../mars/boost/variant/static_visitor.hpp)|模板头：is_static_visitor_tag|`0187`、`0476`、`0878`、`1475`、`2566`、`2573`|`2680`、`2686`、`2690`|
|2690|[`mars/boost/variant/variant.hpp`](../../../mars/boost/variant/variant.hpp)|模板头：max_value|`climits`、`cstddef`、`0083`、`0146`、`0456`、`0457`、`0758`、`0795`、`0806`、`1436`、`1442`、`1446`、`1453`、`1456`、`1459`、`1462`、`1464`、`1465`、`1466`、`1474`、`1475`、`1480`、`1486`、`1488`、`1490`、`1495`、`1539`、`1540`、`1542`、`1547`、`1549`、`1553`、`1560`、`1563`、`1568`、`1590`、`1592`、`1595`、`1870`、`1965`、`2337`、`2514`、`2521`、`2529`、`2555`、`2556`、`2576`、`2592`、`2593`、`2598`、`2599`、`2654`、`2656`、`2673`、`2675`、`2676`、`2677`、`2678`、`2680`、`2681`、`2682`、`2683`、`2684`、`2686`、`2687`、`2688`、`2689`、`2691`、`new`|`2258`|
|2691|[`mars/boost/variant/variant_fwd.hpp`](../../../mars/boost/variant/variant_fwd.hpp)|模板头：convert_void|`0147`、`0804`、`0886`、`1497`、`1498`、`1870`、`1896`、`1897`、`1899`、`1965`、`2002`、`2675`、`2685`|`2671`、`2680`、`2681`、`2682`、`2686`、`2687`、`2690`|

## mars/boost · Boost 模板与平台实现

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|2692|[`mars/boost/version.hpp`](../../../mars/boost/version.hpp)|模板头：version|—|`0157`、`0164`、`0165`、`0171`、`0194`、`2542`|
|2693|[`mars/boost/visit_each.hpp`](../../../mars/boost/visit_each.hpp)|模板头：visit_each|—|`0135`、`2257`|
|2694|[`mars/boost/weak_ptr.hpp`](../../../mars/boost/weak_ptr.hpp)|模板头：weak_ptr|`2336`|`2221`、`2237`、`2253`、`2257`、`2258`、`2259`、`2262`、`2323`|
