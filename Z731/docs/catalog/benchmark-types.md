# benchmark · 类型和成员对照

[分卷索引](index.md) · [文件依赖](benchmark-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 4678 · [`samples/benchmark/BenchMarkTest.java`](../../../samples/benchmark/BenchMarkTest.java)

网络对照实验。上游：`0012`、`4679`。下游：`com.google.protobuf.nano.CodedOutputByteBufferNano`、`com.squareup.okhttp.MediaType`、`com.squareup.okhttp.OkHttpClient`、`com.squareup.okhttp.Request`、`com.squareup.okhttp.RequestBody`、`com.squareup.okhttp.Response`、`com.squareup.okhttp.ResponseBody`、`com.tencent.mars.sample.proto.Main`、`com.tencent.mars.xlog.Log`、`java.io.IOException`、`java.util.Random`、`java.util.concurrent.TimeUnit`、`4627`、`4629`。

### [`BenchMarkTest`](../../../samples/benchmark/BenchMarkTest.java#L37) · class_declaration

网络对照实验 · `BenchMarkTest`；代表操作：`BenchMarkTest`、`StartMarsTest`、`StartOkHttpTest`、`StartSensitivityTest`、`doOkHttpRequest`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/benchmark/BenchMarkTest.java#L39)|`String`|日志标签|4678|
|[`start_time`](../../../samples/benchmark/BenchMarkTest.java#L40)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`task_time`](../../../samples/benchmark/BenchMarkTest.java#L41)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`task_cnt`](../../../samples/benchmark/BenchMarkTest.java#L42)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`task_suc`](../../../samples/benchmark/BenchMarkTest.java#L43)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`suc_time`](../../../samples/benchmark/BenchMarkTest.java#L44)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`okhttp_start_time`](../../../samples/benchmark/BenchMarkTest.java#L46)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`okhttp_task_time`](../../../samples/benchmark/BenchMarkTest.java#L47)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`okhttp_task_cnt`](../../../samples/benchmark/BenchMarkTest.java#L48)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`okhttp_task_suc`](../../../samples/benchmark/BenchMarkTest.java#L49)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`okhttp_suc_time`](../../../samples/benchmark/BenchMarkTest.java#L50)|`long`|`BenchMarkTest` 的成员，承载 `long`|4678|
|[`scene`](../../../samples/benchmark/BenchMarkTest.java#L60)|`BenchMarkScene`|`BenchMarkTest` 的成员，承载 `BenchMarkScene`|4678|

### [`BenchMarkTest.BenchMarkScene`](../../../samples/benchmark/BenchMarkTest.java#L55) · enum_declaration

网络对照实验 · `BenchMarkTest.BenchMarkScene`；代表操作：—。

### [`BenchMarkTest.HelloTaskWrapper`](../../../samples/benchmark/BenchMarkTest.java#L62) · class_declaration

网络对照实验 · `BenchMarkTest.HelloTaskWrapper`；基类 / 接口：`extends NanoMarsTaskWrapper<Main.HelloRequest, Main.HelloResponse>`；代表操作：`HelloTaskWrapper`、`onPreEncode`、`onPostDecode`、`onTaskEnd`。

## 4680 · [`samples/benchmark/benchmark_afnetworking_mars.h`](../../../samples/benchmark/benchmark_afnetworking_mars.h)

网络对照实验。上游：`4679`、`4681`。下游：`UINotifyDelegate.h`。

### [`BenchMark`](../../../samples/benchmark/benchmark_afnetworking_mars.h#L25) · class_interface

网络对照实验 · `BenchMark`；代表操作：`StartAfnetworkingTest`、`StartMarsTest`、`StartSensitivityTest`。

## 4681 · [`samples/benchmark/benchmark_afnetworking_mars.mm`](../../../samples/benchmark/benchmark_afnetworking_mars.mm) †

网络对照实验。上游：`0012`、`4679`。下游：`AFNetworking/AFNetworking.h`、`CgiTask.h`、`CommandId.h`、`Foundation/Foundation.h`、`LogUtil.h`、`Main.pb.h`、`NetworkService.h`、`4680`。

### [`AFProtobufRequestSerializer`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L29) · class_interface

网络对照实验 · `AFProtobufRequestSerializer`；代表操作：—。

### [`AFProtobufRequestSerializer`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L32) · class_implementation

网络对照实验 · `AFProtobufRequestSerializer`；代表操作：`requestBySerializingRequest`。

### [`BenchMark`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L53) · class_interface

网络对照实验 · `BenchMark`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start_time`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L55)|`@property (nonatomic) UInt64 start_time;`|`BenchMark` 的成员，承载 `@property (nonatomic) UInt64 start_time;`|4681|
|[`task_time`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L56)|`@property (nonatomic) UInt64 task_time;`|`BenchMark` 的成员，承载 `@property (nonatomic) UInt64 task_time;`|4681|
|[`task_cnt`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L57)|`@property (nonatomic) UInt64 task_cnt;`|`BenchMark` 的成员，承载 `@property (nonatomic) UInt64 task_cnt;`|4681|
|[`task_suc`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L58)|`@property (nonatomic) UInt64 task_suc;`|`BenchMark` 的成员，承载 `@property (nonatomic) UInt64 task_suc;`|4681|
|[`suc_time`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L59)|`@property (nonatomic) UInt64 suc_time;`|`BenchMark` 的成员，承载 `@property (nonatomic) UInt64 suc_time;`|4681|
|[`scene`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L60)|`@property (nonatomic) uint32_t scene;`|`BenchMark` 的成员，承载 `@property (nonatomic) uint32_t scene;`|4681|
|[`trycnt`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L61)|`@property (nonatomic) int32_t trycnt;`|`BenchMark` 的成员，承载 `@property (nonatomic) int32_t trycnt;`|4681|

### [`BenchMark`](../../../samples/benchmark/benchmark_afnetworking_mars.mm#L65) · class_implementation

网络对照实验 · `BenchMark`；代表操作：`makeDumpData`、`StartAfnetworkingTest`、`doAFNetworking`、`onTaskEnd`、`StartMarsTest`、`requestSendData`。
