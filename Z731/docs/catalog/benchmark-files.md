# benchmark · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](benchmark-types.md)

## samples/benchmark · 网络对照实验

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4678|[`samples/benchmark/BenchMarkTest.java`](../../../samples/benchmark/BenchMarkTest.java)|Java 类型：BenchMarkTest|`com.google.protobuf.nano.CodedOutputByteBufferNano`、`com.squareup.okhttp.MediaType`、`com.squareup.okhttp.OkHttpClient`、`com.squareup.okhttp.Request`、`com.squareup.okhttp.RequestBody`、`com.squareup.okhttp.Response`、`com.squareup.okhttp.ResponseBody`、`com.tencent.mars.sample.proto.Main`、`com.tencent.mars.xlog.Log`、`java.io.IOException`、`java.util.Random`、`java.util.concurrent.TimeUnit`、`4627`、`4629`|`0012`、`4679`|
|4679|[`samples/benchmark/README.md`](../../../samples/benchmark/README.md)|说明文档：Mars Benchmark|`4678`、`4680`、`4681`|`0011`|
|4680|[`samples/benchmark/benchmark_afnetworking_mars.h`](../../../samples/benchmark/benchmark_afnetworking_mars.h)|头文件：BenchMark|`UINotifyDelegate.h`|`4679`、`4681`|
|4681|[`samples/benchmark/benchmark_afnetworking_mars.mm`](../../../samples/benchmark/benchmark_afnetworking_mars.mm)|ObjC++ 实现：AFProtobufRequestSerializer|`AFNetworking/AFNetworking.h`、`CgiTask.h`、`CommandId.h`、`Foundation/Foundation.h`、`LogUtil.h`、`Main.pb.h`、`NetworkService.h`、`4680`|`0012`、`4679`|
