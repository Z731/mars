# Server · 类型和成员对照

[分卷索引](index.md) · [文件依赖](Server-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 4150 · [`samples/Server/app/src/androidTest/java/tencent/com/marssampleserver/ExampleInstrumentedTest.java`](../../../samples/Server/app/src/androidTest/java/tencent/com/marssampleserver/ExampleInstrumentedTest.java)

示例服务端 / 应用工程 / 设备测试 / marssampleserver。上游：—。下游：`android.content.Context`、`android.support.test.InstrumentationRegistry`、`android.support.test.runner.AndroidJUnit4`、`org.junit.Assert.*`、`org.junit.Test`、`org.junit.runner.RunWith`。

### [`ExampleInstrumentedTest`](../../../samples/Server/app/src/androidTest/java/tencent/com/marssampleserver/ExampleInstrumentedTest.java#L31) · class_declaration

示例服务端 / 应用工程 / 设备测试 / marssampleserver · `ExampleInstrumentedTest`；代表操作：`useAppContext`。

## 4161 · [`samples/Server/app/src/test/java/tencent/com/marssampleserver/ExampleUnitTest.java`](../../../samples/Server/app/src/test/java/tencent/com/marssampleserver/ExampleUnitTest.java)

示例服务端 / 应用工程 / 单元测试 / marssampleserver。上游：—。下游：`org.junit.Assert.*`、`org.junit.Test`。

### [`ExampleUnitTest`](../../../samples/Server/app/src/test/java/tencent/com/marssampleserver/ExampleUnitTest.java#L26) · class_declaration

示例服务端 / 应用工程 / 单元测试 / marssampleserver · `ExampleUnitTest`；代表操作：`addition_isCorrect`。

## 4170 · [`samples/Server/server/src/main/java/com/tencent/mars/datacenter/CacheData.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/datacenter/CacheData.java)

示例服务端 / 数据访问。上游：`4171`、`4175`。下游：`java.sql.Connection`、`java.sql.DriverManager`、`java.sql.PreparedStatement`、`java.sql.SQLException`、`org.apache.log4j.Logger`。

### [`CacheData`](../../../samples/Server/server/src/main/java/com/tencent/mars/datacenter/CacheData.java#L27) · class_declaration

示例服务端 / 数据访问 · `CacheData`；代表操作：`prepareStatement`、`connect`、`disconnect`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/datacenter/CacheData.java#L29)|`Logger`|日志输出器|4170|
|[`connection`](../../../samples/Server/server/src/main/java/com/tencent/mars/datacenter/CacheData.java#L31)|`Connection`|`CacheData` 的成员，承载 `Connection`|4170|

## 4171 · [`samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java)

示例服务端 / 话题会话与推送。上游：`4174`、`4175`。下游：`io.netty.channel.ChannelHandlerContext`、`java.sql.PreparedStatement`、`java.sql.ResultSet`、`java.sql.SQLException`、`java.util.HashMap`、`java.util.Map`、`4170`。

### [`ProxySession`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java#L30) · class_declaration

示例服务端 / 话题会话与推送 · `ProxySession`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`uin`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java#L153)|`int`|`ProxySession` 的成员，承载 `int`|4171|
|[`key`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java#L154)|`String`|`ProxySession` 的成员，承载 `String`|4171|

### [`ProxySession.Manager`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java#L32) · class_declaration

示例服务端 / 话题会话与推送 · `ProxySession.Manager`；代表操作：`statement`、`connect`、`disconnect`、`get`、`getChannelContextByUin`、`getChannelContextByClientAddr`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`channels`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java#L34)|`Map<String, ChannelHandlerContext>`|`ProxySession.Manager` 的成员，承载 `Map<String, ChannelHandlerContext>`|4171|
|[`cachedStatement`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java#L35)|`Map<String, PreparedStatement>`|`ProxySession.Manager` 的成员，承载 `Map<String, PreparedStatement>`|4171|

## 4172 · [`samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java)

示例服务端 / 话题会话与推送。上游：`4174`。下游：`io.netty.channel.ChannelHandlerContext`、`java.util.concurrent.ConcurrentHashMap`、`java.util.concurrent.ConcurrentLinkedDeque`、`org.apache.log4j.Logger`、`4173`、`4177`、`4180`。

### [`TopicChats`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L31) · class_declaration

维护话题连接并广播；代表操作：`getInstance`、`TopicChats`、`joinTopic`、`leftTopic`、`pushMessage`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L33)|`Logger`|日志输出器|4172|
|[`conDetails`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L35)|`String[][]`|`TopicChats` 的成员，承载 `String[][]`|4172|
|[`topicJoiners`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L41)|`ConcurrentHashMap<String, ConcurrentLinkedDeque<ChannelHandlerContext>>`|话题与连接队列的映射|4172|
|[`topicChats`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L43)|`TopicChats`|`TopicChats` 的成员，承载 `TopicChats`|4172|

### [`TopicChats.Pusher`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L95) · class_declaration

示例服务端 / 话题会话与推送 · `TopicChats.Pusher`；基类 / 接口：`extends Thread`；代表操作：`Pusher`、`run`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topicName`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L97)|`String`|`TopicChats.Pusher` 的成员，承载 `String`|4172|
|[`content`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L98)|`String`|内容|4172|
|[`from`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L99)|`String`|来源|4172|
|[`ctx`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java#L100)|`ChannelHandlerContext`|`TopicChats.Pusher` 的成员，承载 `ChannelHandlerContext`|4172|

## 4173 · [`samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java)

示例服务端 / TCP 接入与转发。上游：`4172`、`4174`、`4191`。下游：`java.io.ByteArrayOutputStream`、`java.io.DataInputStream`、`java.io.DataOutputStream`、`java.io.IOException`、`java.io.InputStream`、`org.apache.log4j.Logger`、`4181`。

### [`NetMsgHeader`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L30) · class_declaration

读写长链帧头；代表操作：`decode`、`encode`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L32)|`Logger`|日志输出器|4173|
|[`FIXED_HEADER_SKIP`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L34)|`int`|`NetMsgHeader` 的成员，承载 `int`|4173|
|[`CMDID_NOOPING`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L36)|`int`|`NetMsgHeader` 的成员，承载 `int`|4173|
|[`CMDID_NOOPING_RESP`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L37)|`int`|`NetMsgHeader` 的成员，承载 `int`|4173|
|[`CLIENTVERSION`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L39)|`int`|`NetMsgHeader` 的成员，承载 `int`|4173|
|[`headLength`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L41)|`int`|帧头长度|4173|
|[`clientVersion`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L42)|`int`|客户端版本|4173|
|[`cmdId`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L43)|`int`|命令路由键|4173|
|[`seq`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L44)|`int`|帧序号|4173|
|[`options`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L46)|`byte[]`|可选配置|4173|
|[`body`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L47)|`byte[]`|载荷|4173|

### [`NetMsgHeader.InvalidHeaderException`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java#L51) · class_declaration

示例服务端 / TCP 接入与转发 · `NetMsgHeader.InvalidHeaderException`；基类 / 接口：`extends Exception`；代表操作：`InvalidHeaderException`。

## 4174 · [`samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java)

示例服务端 / TCP 接入与转发。上游：`4175`。下游：`io.netty.buffer.ByteBuf`、`io.netty.buffer.ByteBufInputStream`、`io.netty.channel.ChannelHandlerContext`、`io.netty.channel.ChannelInboundHandlerAdapter`、`io.netty.util.ReferenceCountUtil`、`java.io.ByteArrayInputStream`、`java.io.InputStream`、`java.util.HashMap`、`java.util.Map`、`java.util.Timer`、`java.util.TimerTask`、`java.util.concurrent.ConcurrentHashMap`、`javax.ws.rs.client.Client`、`javax.ws.rs.client.ClientBuilder`、`javax.ws.rs.client.Entity`、`javax.ws.rs.core.MediaType`、`org.apache.commons.io.IOUtils`、`org.apache.log4j.Logger`、`org.glassfish.jersey.client.ClientConfig`、`4171`、`4172`、`4173`、`4176`、`4179`、`4181`。

### [`NetMsgHeaderHandler`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java#L49) · class_declaration

命令路由与响应转发；基类 / 接口：`extends ChannelInboundHandlerAdapter`；代表操作：`NetMsgHeaderHandler`、`channelActive`、`channelRead`、`exceptionCaught`、`doHttpRequest`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java#L51)|`Logger`|日志输出器|4174|
|[`CMD_PATH_MAP`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java#L53)|`Map<Integer, String>`|命令到 CGI 的映射|4174|
|[`linkTimeout`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java#L61)|`ConcurrentHashMap<ChannelHandlerContext, Long>`|连接活动时间索引|4174|
|[`checker`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java#L62)|`ContextTimeoutChecker`|`NetMsgHeaderHandler` 的成员，承载 `ContextTimeoutChecker`|4174|

### [`NetMsgHeaderHandler.ContextTimeoutChecker`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java#L192) · class_declaration

示例服务端 / TCP 接入与转发 · `NetMsgHeaderHandler.ContextTimeoutChecker`；基类 / 接口：`extends TimerTask`；代表操作：`run`。

## 4175 · [`samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java)

示例服务端 / TCP 接入与转发。上游：—。下游：`io.netty.bootstrap.ServerBootstrap`、`io.netty.channel.Channel`、`io.netty.channel.ChannelFuture`、`io.netty.channel.ChannelHandler`、`io.netty.channel.ChannelInitializer`、`io.netty.channel.ChannelOption`、`io.netty.channel.EventLoopGroup`、`io.netty.channel.nio.NioEventLoopGroup`、`io.netty.channel.socket.SocketChannel`、`io.netty.channel.socket.nio.NioServerSocketChannel`、`java.util.Properties`、`org.apache.log4j.PropertyConfigurator`、`4170`、`4171`、`4174`。

### [`ProxyServer`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java#L41) · class_declaration

启动 TCP 代理；代表操作：`ProxyServer`、`start`、`main`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`port`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java#L62)|`int`|端口|4175|
|[`bossGroup`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java#L64)|`EventLoopGroup`|`ProxyServer` 的成员，承载 `EventLoopGroup`|4175|
|[`workerGroup`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java#L66)|`EventLoopGroup`|`ProxyServer` 的成员，承载 `EventLoopGroup`|4175|
|[`serverBootstrap`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java#L68)|`ServerBootstrap`|`ProxyServer` 的成员，承载 `ServerBootstrap`|4175|
|[`channelHandler`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java#L70)|`ChannelHandler`|`ProxyServer` 的成员，承载 `ChannelHandler`|4175|

### [`ProxyServer.ChannelInitializerImpl`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java#L108) · class_declaration

示例服务端 / TCP 接入与转发 · `ProxyServer.ChannelInitializerImpl`；基类 / 接口：`extends ChannelInitializer<T>`；代表操作：`initChannel`。

## 4176 · [`samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java)

示例服务端 / 聊天交互 / 协议定义与编解码。上游：`4174`、`4185`。下游：`4178`。

### [`Chat`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L6) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat`；代表操作：`Chat`、`registerAllExtensions`、`getDescriptor`、`assignDescriptors`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageRequest_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2303)|`com.google.protobuf.Descriptors.Descriptor`|`Chat` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4176|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageRequest_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2306)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Chat` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4176|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageResponse_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2308)|`com.google.protobuf.Descriptors.Descriptor`|`Chat` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4176|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageResponse_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2311)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Chat` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4176|
|[`descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2318)|`com.google.protobuf.Descriptors.FileDescriptor`|`Chat` 的成员，承载 `com.google.protobuf.Descriptors.FileDescriptor`|4176|

### [`Chat.SendMessageRequestOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L11) · interface_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageRequestOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.chat.proto.SendMessageRequest) com.google.protobuf.MessageOrBuilder`；代表操作：`hasAccessToken`、`getAccessToken`、`getAccessTokenBytes`、`hasFrom`、`getFrom`、`getFromBytes`。

### [`Chat.SendMessageRequest`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L88) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageRequest`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.chat.proto.SendMessageRequest)`；代表操作：`SendMessageRequest`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L99)|`SendMessageRequest`|`Chat.SendMessageRequest` 的成员，承载 `SendMessageRequest`|4176|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L108)|`com.google.protobuf.UnknownFieldSet`|`Chat.SendMessageRequest` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4176|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L191)|`com.google.protobuf.Parser<SendMessageRequest>`|`Chat.SendMessageRequest` 的成员，承载 `com.google.protobuf.Parser<SendMessageRequest>`|4176|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L206)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4176|
|[`ACCESS_TOKEN_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L207)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4176|
|[`accessToken_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L208)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4176|
|[`FROM_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L249)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4176|
|[`from_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L250)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4176|
|[`TO_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L291)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4176|
|[`to_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L292)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4176|
|[`TEXT_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L333)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4176|
|[`text_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L334)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4176|
|[`TOPIC_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L375)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4176|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L376)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4176|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L424)|`byte`|`Chat.SendMessageRequest` 的成员，承载 `byte`|4176|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L475)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4176|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L506)|`long`|`Chat.SendMessageRequest` 的成员，承载 `long`|4176|

### [`Chat.SendMessageRequest.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L582) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageRequest.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.chat.proto`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L762)|`int`|`Chat.SendMessageRequest.Builder` 的成员，承载 `int`|4176|
|[`accessToken_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L764)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4176|
|[`from_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L840)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4176|
|[`to_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L916)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4176|
|[`text_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L992)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4176|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1068)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4176|

### [`Chat.SendMessageResponseOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1155) · interface_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponseOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.chat.proto.SendMessageResponse) com.google.protobuf.MessageOrBuilder`；代表操作：`hasErrCode`、`getErrCode`、`hasErrMsg`、`getErrMsg`、`getErrMsgBytes`、`hasFrom`。

### [`Chat.SendMessageResponse`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1227) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponse`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.chat.proto.SendMessageResponse)`；代表操作：`SendMessageResponse`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1238)|`SendMessageResponse`|`Chat.SendMessageResponse` 的成员，承载 `SendMessageResponse`|4176|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1247)|`com.google.protobuf.UnknownFieldSet`|`Chat.SendMessageResponse` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4176|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1329)|`com.google.protobuf.Parser<SendMessageResponse>`|`Chat.SendMessageResponse` 的成员，承载 `com.google.protobuf.Parser<SendMessageResponse>`|4176|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1426)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`ERR_CODE_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1427)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`errCode_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1428)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`ERR_MSG_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1442)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`errMsg_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1443)|`java.lang.Object`|`Chat.SendMessageResponse` 的成员，承载 `java.lang.Object`|4176|
|[`FROM_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1484)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`from_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1485)|`java.lang.Object`|`Chat.SendMessageResponse` 的成员，承载 `java.lang.Object`|4176|
|[`TEXT_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1526)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`text_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1527)|`java.lang.Object`|`Chat.SendMessageResponse` 的成员，承载 `java.lang.Object`|4176|
|[`TOPIC_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1568)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1569)|`java.lang.Object`|`Chat.SendMessageResponse` 的成员，承载 `java.lang.Object`|4176|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1617)|`byte`|`Chat.SendMessageResponse` 的成员，承载 `byte`|4176|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1668)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4176|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1699)|`long`|`Chat.SendMessageResponse` 的成员，承载 `long`|4176|

### [`Chat.SendMessageResponse.Error`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1347) · enum_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponse.Error`；基类 / 接口：`implements com.google.protobuf.ProtocolMessageEnum`；代表操作：`getNumber`、`valueOf`、`internalGetValueMap`、`findValueByNumber`、`getValueDescriptor`、`getDescriptorForType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ERR_OK_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1362)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4176|
|[`ERR_SYS_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1366)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4176|
|[`internalValueMap`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1384)|`com.google.protobuf.Internal.EnumLiteMap<Error>`|`Chat.SendMessageResponse.Error` 的成员，承载 `com.google.protobuf.Internal.EnumLiteMap<Error>`|4176|
|[`VALUES`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1404)|`Error[]`|`Chat.SendMessageResponse.Error` 的成员，承载 `Error[]`|4176|
|[`index`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1415)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4176|
|[`value`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1416)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4176|

### [`Chat.SendMessageResponse.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1775) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponse.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.chat.proto`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1953)|`int`|`Chat.SendMessageResponse.Builder` 的成员，承载 `int`|4176|
|[`errCode_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1955)|`int`|`Chat.SendMessageResponse.Builder` 的成员，承载 `int`|4176|
|[`errMsg_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1987)|`java.lang.Object`|`Chat.SendMessageResponse.Builder` 的成员，承载 `java.lang.Object`|4176|
|[`from_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2063)|`java.lang.Object`|`Chat.SendMessageResponse.Builder` 的成员，承载 `java.lang.Object`|4176|
|[`text_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2139)|`java.lang.Object`|`Chat.SendMessageResponse.Builder` 的成员，承载 `java.lang.Object`|4176|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L2215)|`java.lang.Object`|`Chat.SendMessageResponse.Builder` 的成员，承载 `java.lang.Object`|4176|

## 4177 · [`samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java)

示例服务端 / 聊天交互 / 协议定义与编解码。上游：`4172`、`4512`。下游：`4178`。

### [`Messagepush`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L6) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Messagepush`；代表操作：`Messagepush`、`registerAllExtensions`、`getDescriptor`、`assignDescriptors`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_static_com_tencent_mars_sample_chat_proto_MessagePush_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L826)|`com.google.protobuf.Descriptors.Descriptor`|`Messagepush` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4177|
|[`internal_static_com_tencent_mars_sample_chat_proto_MessagePush_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L829)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Messagepush` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4177|
|[`descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L836)|`com.google.protobuf.Descriptors.FileDescriptor`|`Messagepush` 的成员，承载 `com.google.protobuf.Descriptors.FileDescriptor`|4177|

### [`Messagepush.MessagePushOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L11) · interface_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Messagepush.MessagePushOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.chat.proto.MessagePush) com.google.protobuf.MessageOrBuilder`；代表操作：`hasTopic`、`getTopic`、`getTopicBytes`、`hasContent`、`getContent`、`getContentBytes`。

### [`Messagepush.MessagePush`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L60) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Messagepush.MessagePush`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.chat.proto.MessagePush) M`；代表操作：`MessagePush`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L71)|`MessagePush`|`Messagepush.MessagePush` 的成员，承载 `MessagePush`|4177|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L80)|`com.google.protobuf.UnknownFieldSet`|`Messagepush.MessagePush` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4177|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L151)|`com.google.protobuf.Parser<MessagePush>`|`Messagepush.MessagePush` 的成员，承载 `com.google.protobuf.Parser<MessagePush>`|4177|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L166)|`int`|`Messagepush.MessagePush` 的成员，承载 `int`|4177|
|[`TOPIC_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L167)|`int`|`Messagepush.MessagePush` 的成员，承载 `int`|4177|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L168)|`java.lang.Object`|`Messagepush.MessagePush` 的成员，承载 `java.lang.Object`|4177|
|[`CONTENT_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L209)|`int`|`Messagepush.MessagePush` 的成员，承载 `int`|4177|
|[`content_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L210)|`java.lang.Object`|`Messagepush.MessagePush` 的成员，承载 `java.lang.Object`|4177|
|[`FROM_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L251)|`int`|`Messagepush.MessagePush` 的成员，承载 `int`|4177|
|[`from_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L252)|`java.lang.Object`|`Messagepush.MessagePush` 的成员，承载 `java.lang.Object`|4177|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L298)|`byte`|`Messagepush.MessagePush` 的成员，承载 `byte`|4177|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L335)|`int`|`Messagepush.MessagePush` 的成员，承载 `int`|4177|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L358)|`long`|`Messagepush.MessagePush` 的成员，承载 `long`|4177|

### [`Messagepush.MessagePush.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L434) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Messagepush.MessagePush.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.chat.proto`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L584)|`int`|`Messagepush.MessagePush.Builder` 的成员，承载 `int`|4177|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L586)|`java.lang.Object`|`Messagepush.MessagePush.Builder` 的成员，承载 `java.lang.Object`|4177|
|[`content_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L662)|`java.lang.Object`|`Messagepush.MessagePush.Builder` 的成员，承载 `java.lang.Object`|4177|
|[`from_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java#L738)|`java.lang.Object`|`Messagepush.MessagePush.Builder` 的成员，承载 `java.lang.Object`|4177|

## 4178 · [`samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java)

示例服务端 / 聊天交互 / 协议定义与编解码。上游：`4176`、`4177`。下游：—。

### [`Topic`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L6) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic`；代表操作：`Topic`、`registerAllExtensions`、`getDescriptor`、`assignDescriptors`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_static_com_tencent_mars_sample_chat_proto_TopicRequest_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1148)|`com.google.protobuf.Descriptors.Descriptor`|`Topic` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4178|
|[`internal_static_com_tencent_mars_sample_chat_proto_TopicRequest_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1151)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Topic` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4178|
|[`internal_static_com_tencent_mars_sample_chat_proto_TopicResponse_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1153)|`com.google.protobuf.Descriptors.Descriptor`|`Topic` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4178|
|[`internal_static_com_tencent_mars_sample_chat_proto_TopicResponse_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1156)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Topic` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4178|
|[`descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1163)|`com.google.protobuf.Descriptors.FileDescriptor`|`Topic` 的成员，承载 `com.google.protobuf.Descriptors.FileDescriptor`|4178|

### [`Topic.TopicRequestOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L11) · interface_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic.TopicRequestOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.chat.proto.TopicRequest) com.google.protobuf.MessageOrBuilder`；代表操作：`hasTopic`、`getTopic`、`getTopicBytes`。

### [`Topic.TopicRequest`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L32) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic.TopicRequest`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.chat.proto.TopicRequest)`；代表操作：`TopicRequest`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L43)|`TopicRequest`|`Topic.TopicRequest` 的成员，承载 `TopicRequest`|4178|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L52)|`com.google.protobuf.UnknownFieldSet`|`Topic.TopicRequest` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4178|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L111)|`com.google.protobuf.Parser<TopicRequest>`|`Topic.TopicRequest` 的成员，承载 `com.google.protobuf.Parser<TopicRequest>`|4178|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L126)|`int`|`Topic.TopicRequest` 的成员，承载 `int`|4178|
|[`TOPIC_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L127)|`int`|`Topic.TopicRequest` 的成员，承载 `int`|4178|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L128)|`java.lang.Object`|`Topic.TopicRequest` 的成员，承载 `java.lang.Object`|4178|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L172)|`byte`|`Topic.TopicRequest` 的成员，承载 `byte`|4178|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L195)|`int`|`Topic.TopicRequest` 的成员，承载 `int`|4178|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L210)|`long`|`Topic.TopicRequest` 的成员，承载 `long`|4178|

### [`Topic.TopicRequest.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L286) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic.TopicRequest.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.chat.proto`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L406)|`int`|`Topic.TopicRequest.Builder` 的成员，承载 `int`|4178|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L408)|`java.lang.Object`|`Topic.TopicRequest.Builder` 的成员，承载 `java.lang.Object`|4178|

### [`Topic.TopicResponseOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L495) · interface_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic.TopicResponseOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.chat.proto.TopicResponse) com.google.protobuf.MessageOrBuilder`；代表操作：`hasErrCode`、`getErrCode`、`hasErrMsg`、`getErrMsg`、`getErrMsgBytes`。

### [`Topic.TopicResponse`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L525) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic.TopicResponse`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.chat.proto.TopicResponse)`；代表操作：`TopicResponse`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L536)|`TopicResponse`|`Topic.TopicResponse` 的成员，承载 `TopicResponse`|4178|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L545)|`com.google.protobuf.UnknownFieldSet`|`Topic.TopicResponse` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4178|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L609)|`com.google.protobuf.Parser<TopicResponse>`|`Topic.TopicResponse` 的成员，承载 `com.google.protobuf.Parser<TopicResponse>`|4178|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L706)|`int`|`Topic.TopicResponse` 的成员，承载 `int`|4178|
|[`ERR_CODE_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L707)|`int`|`Topic.TopicResponse` 的成员，承载 `int`|4178|
|[`errCode_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L708)|`int`|`Topic.TopicResponse` 的成员，承载 `int`|4178|
|[`ERR_MSG_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L722)|`int`|`Topic.TopicResponse` 的成员，承载 `int`|4178|
|[`errMsg_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L723)|`java.lang.Object`|`Topic.TopicResponse` 的成员，承载 `java.lang.Object`|4178|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L768)|`byte`|`Topic.TopicResponse` 的成员，承载 `byte`|4178|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L798)|`int`|`Topic.TopicResponse` 的成员，承载 `int`|4178|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L817)|`long`|`Topic.TopicResponse` 的成员，承载 `long`|4178|

### [`Topic.TopicResponse.Error`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L627) · enum_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic.TopicResponse.Error`；基类 / 接口：`implements com.google.protobuf.ProtocolMessageEnum`；代表操作：`getNumber`、`valueOf`、`internalGetValueMap`、`findValueByNumber`、`getValueDescriptor`、`getDescriptorForType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ERR_OK_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L642)|`int`|`Topic.TopicResponse.Error` 的成员，承载 `int`|4178|
|[`ERR_SYS_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L646)|`int`|`Topic.TopicResponse.Error` 的成员，承载 `int`|4178|
|[`internalValueMap`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L664)|`com.google.protobuf.Internal.EnumLiteMap<Error>`|`Topic.TopicResponse.Error` 的成员，承载 `com.google.protobuf.Internal.EnumLiteMap<Error>`|4178|
|[`VALUES`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L684)|`Error[]`|`Topic.TopicResponse.Error` 的成员，承载 `Error[]`|4178|
|[`index`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L695)|`int`|`Topic.TopicResponse.Error` 的成员，承载 `int`|4178|
|[`value`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L696)|`int`|`Topic.TopicResponse.Error` 的成员，承载 `int`|4178|

### [`Topic.TopicResponse.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L893) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Topic.TopicResponse.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.chat.proto`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1026)|`int`|`Topic.TopicResponse.Builder` 的成员，承载 `int`|4178|
|[`errCode_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1028)|`int`|`Topic.TopicResponse.Builder` 的成员，承载 `int`|4178|
|[`errMsg_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java#L1060)|`java.lang.Object`|`Topic.TopicResponse.Builder` 的成员，承载 `java.lang.Object`|4178|

## 4179 · [`samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java)

示例服务端 / 协议定义与编解码。上游：`4174`、`4182`、`4183`、`4184`、`4191`、`4192`、`4193`。下游：—。

### [`Main`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L6) · class_declaration

示例服务端 / 协议定义与编解码 · `Main`；代表操作：`Main`、`registerAllExtensions`、`getDescriptor`、`assignDescriptors`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_static_com_tencent_mars_sample_proto_HelloRequest_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3711)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4179|
|[`internal_static_com_tencent_mars_sample_proto_HelloRequest_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3714)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4179|
|[`internal_static_com_tencent_mars_sample_proto_HelloResponse_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3716)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4179|
|[`internal_static_com_tencent_mars_sample_proto_HelloResponse_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3719)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4179|
|[`internal_static_com_tencent_mars_sample_proto_Conversation_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3721)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4179|
|[`internal_static_com_tencent_mars_sample_proto_Conversation_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3724)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4179|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListRequest_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3726)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4179|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListRequest_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3729)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4179|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListResponse_descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3731)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4179|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListResponse_fieldAccessorTable`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3734)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4179|
|[`descriptor`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3741)|`com.google.protobuf.Descriptors.FileDescriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.FileDescriptor`|4179|

### [`Main.CmdID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L14) · enum_declaration

示例服务端 / 协议定义与编解码 · `Main.CmdID`；基类 / 接口：`implements com.google.protobuf.ProtocolMessageEnum`；代表操作：`getNumber`、`valueOf`、`internalGetValueMap`、`findValueByNumber`、`getValueDescriptor`、`getDescriptorForType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CMD_ID_INVALID_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L57)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_UNKNOWN_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L61)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_HELLO_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L65)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_AUTH_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L69)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_SEND_MESSAGE_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L73)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_CONVERSATION_LIST_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L77)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_JOINTOPIC_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L81)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_LEFTTOPIC_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L85)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`CMD_ID_HELLO2_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L89)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`internalValueMap`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L114)|`com.google.protobuf.Internal.EnumLiteMap<CmdID>`|`Main.CmdID` 的成员，承载 `com.google.protobuf.Internal.EnumLiteMap<CmdID>`|4179|
|[`VALUES`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L134)|`CmdID[]`|`Main.CmdID` 的成员，承载 `CmdID[]`|4179|
|[`index`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L145)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|
|[`value`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L146)|`int`|`Main.CmdID` 的成员，承载 `int`|4179|

### [`Main.HelloRequestOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L156) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloRequestOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.HelloRequest) com.google.protobuf.MessageOrBuilder`；代表操作：`hasUser`、`getUser`、`getUserBytes`、`hasText`、`getText`、`getTextBytes`。

### [`Main.HelloRequest`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L200) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloRequest`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.HelloRequest) Hello`；代表操作：`HelloRequest`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L211)|`HelloRequest`|`Main.HelloRequest` 的成员，承载 `HelloRequest`|4179|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L220)|`com.google.protobuf.UnknownFieldSet`|`Main.HelloRequest` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4179|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L290)|`com.google.protobuf.Parser<HelloRequest>`|`Main.HelloRequest` 的成员，承载 `com.google.protobuf.Parser<HelloRequest>`|4179|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L305)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4179|
|[`USER_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L306)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4179|
|[`user_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L307)|`java.lang.Object`|`Main.HelloRequest` 的成员，承载 `java.lang.Object`|4179|
|[`TEXT_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L348)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4179|
|[`text_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L349)|`java.lang.Object`|`Main.HelloRequest` 的成员，承载 `java.lang.Object`|4179|
|[`DUMP_CONTENT_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L390)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4179|
|[`dumpContent_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L391)|`com.google.protobuf.ByteString`|`Main.HelloRequest` 的成员，承载 `com.google.protobuf.ByteString`|4179|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L410)|`byte`|`Main.HelloRequest` 的成员，承载 `byte`|4179|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L443)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4179|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L466)|`long`|`Main.HelloRequest` 的成员，承载 `long`|4179|

### [`Main.HelloRequest.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L542) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloRequest.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Hell`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L686)|`int`|`Main.HelloRequest.Builder` 的成员，承载 `int`|4179|
|[`user_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L688)|`java.lang.Object`|`Main.HelloRequest.Builder` 的成员，承载 `java.lang.Object`|4179|
|[`text_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L764)|`java.lang.Object`|`Main.HelloRequest.Builder` 的成员，承载 `java.lang.Object`|4179|
|[`dumpContent_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L840)|`com.google.protobuf.ByteString`|`Main.HelloRequest.Builder` 的成员，承载 `com.google.protobuf.ByteString`|4179|

### [`Main.HelloResponseOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L886) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloResponseOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.HelloResponse) com.google.protobuf.MessageOrBuilder`；代表操作：`hasRetcode`、`getRetcode`、`hasErrmsg`、`getErrmsg`、`getErrmsgBytes`、`hasDumpContent`。

### [`Main.HelloResponse`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L925) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloResponse`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.HelloResponse) Hell`；代表操作：`HelloResponse`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L936)|`HelloResponse`|`Main.HelloResponse` 的成员，承载 `HelloResponse`|4179|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L945)|`com.google.protobuf.UnknownFieldSet`|`Main.HelloResponse` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4179|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1014)|`com.google.protobuf.Parser<HelloResponse>`|`Main.HelloResponse` 的成员，承载 `com.google.protobuf.Parser<HelloResponse>`|4179|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1029)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4179|
|[`RETCODE_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1030)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4179|
|[`retcode_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1031)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4179|
|[`ERRMSG_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1045)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4179|
|[`errmsg_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1046)|`java.lang.Object`|`Main.HelloResponse` 的成员，承载 `java.lang.Object`|4179|
|[`DUMP_CONTENT_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1087)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4179|
|[`dumpContent_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1088)|`com.google.protobuf.ByteString`|`Main.HelloResponse` 的成员，承载 `com.google.protobuf.ByteString`|4179|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1107)|`byte`|`Main.HelloResponse` 的成员，承载 `byte`|4179|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1136)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4179|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1159)|`long`|`Main.HelloResponse` 的成员，承载 `long`|4179|

### [`Main.HelloResponse.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1235) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloResponse.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Hell`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1373)|`int`|`Main.HelloResponse.Builder` 的成员，承载 `int`|4179|
|[`retcode_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1375)|`int`|`Main.HelloResponse.Builder` 的成员，承载 `int`|4179|
|[`errmsg_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1407)|`java.lang.Object`|`Main.HelloResponse.Builder` 的成员，承载 `java.lang.Object`|4179|
|[`dumpContent_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1483)|`com.google.protobuf.ByteString`|`Main.HelloResponse.Builder` 的成员，承载 `com.google.protobuf.ByteString`|4179|

### [`Main.ConversationOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1529) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.Conversation) com.google.protobuf.MessageOrBuilder`；代表操作：`hasTopic`、`getTopic`、`getTopicBytes`、`hasNotice`、`getNotice`、`getNoticeBytes`。

### [`Main.Conversation`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1578) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.Conversation`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.Conversation) Conve`；代表操作：`Conversation`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1589)|`Conversation`|`Main.Conversation` 的成员，承载 `Conversation`|4179|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1598)|`com.google.protobuf.UnknownFieldSet`|`Main.Conversation` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4179|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1669)|`com.google.protobuf.Parser<Conversation>`|`Main.Conversation` 的成员，承载 `com.google.protobuf.Parser<Conversation>`|4179|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1684)|`int`|`Main.Conversation` 的成员，承载 `int`|4179|
|[`TOPIC_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1685)|`int`|`Main.Conversation` 的成员，承载 `int`|4179|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1686)|`java.lang.Object`|`Main.Conversation` 的成员，承载 `java.lang.Object`|4179|
|[`NOTICE_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1727)|`int`|`Main.Conversation` 的成员，承载 `int`|4179|
|[`notice_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1728)|`java.lang.Object`|`Main.Conversation` 的成员，承载 `java.lang.Object`|4179|
|[`NAME_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1769)|`int`|`Main.Conversation` 的成员，承载 `int`|4179|
|[`name_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1770)|`java.lang.Object`|`Main.Conversation` 的成员，承载 `java.lang.Object`|4179|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1816)|`byte`|`Main.Conversation` 的成员，承载 `byte`|4179|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1853)|`int`|`Main.Conversation` 的成员，承载 `int`|4179|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1876)|`long`|`Main.Conversation` 的成员，承载 `long`|4179|

### [`Main.Conversation.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1952) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.Conversation.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Conv`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2102)|`int`|`Main.Conversation.Builder` 的成员，承载 `int`|4179|
|[`topic_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2104)|`java.lang.Object`|`Main.Conversation.Builder` 的成员，承载 `java.lang.Object`|4179|
|[`notice_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2180)|`java.lang.Object`|`Main.Conversation.Builder` 的成员，承载 `java.lang.Object`|4179|
|[`name_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2256)|`java.lang.Object`|`Main.Conversation.Builder` 的成员，承载 `java.lang.Object`|4179|

### [`Main.ConversationListRequestOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2343) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequestOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.ConversationListRequest) com.google.protobuf.MessageOrBuilder`；代表操作：`hasAccessToken`、`getAccessToken`、`getAccessTokenBytes`、`hasType`、`getType`。

### [`Main.ConversationListRequest`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2373) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequest`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.ConversationListRequest)`；代表操作：`ConversationListRequest`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2384)|`ConversationListRequest`|`Main.ConversationListRequest` 的成员，承载 `ConversationListRequest`|4179|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2393)|`com.google.protobuf.UnknownFieldSet`|`Main.ConversationListRequest` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4179|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2457)|`com.google.protobuf.Parser<ConversationListRequest>`|`Main.ConversationListRequest` 的成员，承载 `com.google.protobuf.Parser<ConversationListRequest>`|4179|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2581)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4179|
|[`ACCESS_TOKEN_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2582)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4179|
|[`accessToken_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2583)|`java.lang.Object`|`Main.ConversationListRequest` 的成员，承载 `java.lang.Object`|4179|
|[`TYPE_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2624)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4179|
|[`type_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2625)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4179|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2643)|`byte`|`Main.ConversationListRequest` 的成员，承载 `byte`|4179|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2673)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4179|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2692)|`long`|`Main.ConversationListRequest` 的成员，承载 `long`|4179|

### [`Main.ConversationListRequest.FilterType`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2475) · enum_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequest.FilterType`；基类 / 接口：`implements com.google.protobuf.ProtocolMessageEnum`；代表操作：`getNumber`、`valueOf`、`internalGetValueMap`、`findValueByNumber`、`getValueDescriptor`、`getDescriptorForType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DEFAULT_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2502)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4179|
|[`ALL_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2506)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4179|
|[`NEAR_BY_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2510)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4179|
|[`FRIENDS_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2514)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4179|
|[`HOT_VALUE`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2518)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4179|
|[`internalValueMap`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2539)|`com.google.protobuf.Internal.EnumLiteMap<FilterType>`|`Main.ConversationListRequest.FilterType` 的成员，承载 `com.google.protobuf.Internal.EnumLiteMap<FilterType>`|4179|
|[`VALUES`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2559)|`FilterType[]`|`Main.ConversationListRequest.FilterType` 的成员，承载 `FilterType[]`|4179|
|[`index`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2570)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4179|
|[`value`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2571)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4179|

### [`Main.ConversationListRequest.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2768) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequest.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Conv`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2901)|`int`|`Main.ConversationListRequest.Builder` 的成员，承载 `int`|4179|
|[`accessToken_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2903)|`java.lang.Object`|`Main.ConversationListRequest.Builder` 的成员，承载 `java.lang.Object`|4179|
|[`type_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2979)|`int`|`Main.ConversationListRequest.Builder` 的成员，承载 `int`|4179|

### [`Main.ConversationListResponseOrBuilder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3022) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListResponseOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.ConversationListResponse) com.google.protobuf.MessageOrBuilder`；代表操作：`getListList`、`getList`、`getListCount`、`getListOrBuilderList`、`getListOrBuilder`。

### [`Main.ConversationListResponse`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3053) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListResponse`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.ConversationListResponse)`；代表操作：`ConversationListResponse`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3064)|`ConversationListResponse`|`Main.ConversationListResponse` 的成员，承载 `ConversationListResponse`|4179|
|[`unknownFields`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3073)|`com.google.protobuf.UnknownFieldSet`|`Main.ConversationListResponse` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4179|
|[`PARSER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3137)|`com.google.protobuf.Parser<ConversationListResponse>`|`Main.ConversationListResponse` 的成员，承载 `com.google.protobuf.Parser<ConversationListResponse>`|4179|
|[`LIST_FIELD_NUMBER`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3152)|`int`|`Main.ConversationListResponse` 的成员，承载 `int`|4179|
|[`list_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3153)|`java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|`Main.ConversationListResponse` 的成员，承载 `java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|4179|
|[`memoizedIsInitialized`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3190)|`byte`|`Main.ConversationListResponse` 的成员，承载 `byte`|4179|
|[`memoizedSerializedSize`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3215)|`int`|`Main.ConversationListResponse` 的成员，承载 `int`|4179|
|[`serialVersionUID`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3230)|`long`|`Main.ConversationListResponse` 的成员，承载 `long`|4179|

### [`Main.ConversationListResponse.Builder`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3306) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListResponse.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Conv`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3457)|`int`|`Main.ConversationListResponse.Builder` 的成员，承载 `int`|4179|
|[`list_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3459)|`java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|`Main.ConversationListResponse.Builder` 的成员，承载 `java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|4179|
|[`listBuilder_`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3469)|`com.google.protobuf.RepeatedFieldBuilder< com.tencent.mars.sample.proto.Main.Conversation, com.`|`Main.ConversationListResponse.Builder` 的成员，承载 `com.google.protobuf.RepeatedFieldBuilder< com.tencent.mars.sample.proto.Main.Conversation, com.`|4179|

## 4180 · [`samples/Server/server/src/main/java/com/tencent/mars/utils/BaseConstants.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/utils/BaseConstants.java)

示例服务端 / 辅助工具。上游：`4172`。下游：—。

### [`BaseConstants`](../../../samples/Server/server/src/main/java/com/tencent/mars/utils/BaseConstants.java#L20) · interface_declaration

示例服务端 / 辅助工具 · `BaseConstants`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`MESSAGE_PUSH`](../../../samples/Server/server/src/main/java/com/tencent/mars/utils/BaseConstants.java#L22)|`int`|`BaseConstants` 的成员，承载 `int`|4180|

## 4181 · [`samples/Server/server/src/main/java/com/tencent/mars/utils/LogUtils.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/utils/LogUtils.java)

示例服务端 / 辅助工具。上游：`4173`、`4174`、`4182`、`4183`、`4184`、`4185`。下游：—。

### [`LogUtils`](../../../samples/Server/server/src/main/java/com/tencent/mars/utils/LogUtils.java#L20) · class_declaration

示例服务端 / 辅助工具 · `LogUtils`；代表操作：`format`。

## 4182 · [`samples/Server/server/src/main/java/com/tencent/mars/webserver/EchoCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/EchoCgi.java)

示例服务端 / HTTP 接口。上游：`4184`。下游：`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`4179`、`4181`。

### [`EchoCgi`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/EchoCgi.java#L34) · class_declaration

示例服务端 / HTTP 接口 · `EchoCgi`；代表操作：`hello`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/EchoCgi.java#L37)|`Logger`|日志输出器|4182|

## 4183 · [`samples/Server/server/src/main/java/com/tencent/mars/webserver/GetConversationListCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/GetConversationListCgi.java)

示例服务端 / HTTP 接口。上游：—。下游：`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`java.util.LinkedList`、`java.util.List`、`java.util.Properties`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`org.apache.log4j.PropertyConfigurator`、`4179`、`4181`。

### [`GetConversationListCgi`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/GetConversationListCgi.java#L38) · class_declaration

返回话题列表；代表操作：`getconvlist`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/GetConversationListCgi.java#L59)|`Logger`|日志输出器|4183|
|[`conDetails`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/GetConversationListCgi.java#L61)|`String[][]`|`GetConversationListCgi` 的成员，承载 `String[][]`|4183|

## 4184 · [`samples/Server/server/src/main/java/com/tencent/mars/webserver/HelloCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/HelloCgi.java)

示例服务端 / HTTP 接口。上游：—。下游：`com.google.protobuf.ByteString`、`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`java.util.Random`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`4179`、`4181`、`4182`。

### [`HelloCgi`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/HelloCgi.java#L20) · class_declaration

示例服务端 / HTTP 接口 · `HelloCgi`；代表操作：`hello`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/HelloCgi.java#L23)|`Logger`|日志输出器|4184|

## 4185 · [`samples/Server/server/src/main/java/com/tencent/mars/webserver/SendMessageCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/SendMessageCgi.java)

示例服务端 / HTTP 接口。上游：—。下游：`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`4176`、`4181`。

### [`SendMessageCgi`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/SendMessageCgi.java#L34) · class_declaration

解析发信请求并构造响应；代表操作：`sendmessage`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`logger`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/SendMessageCgi.java#L37)|`Logger`|日志输出器|4185|

## 4186 · [`samples/Server/server/src/main/proto/chat.proto`](../../../samples/Server/server/src/main/proto/chat.proto)

示例服务端 / 协议定义与编解码。上游：—。下游：—。

### [`SendMessageRequest`](../../../samples/Server/server/src/main/proto/chat.proto#L4) · message

示例服务端 / 协议定义与编解码 · `SendMessageRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/Server/server/src/main/proto/chat.proto#L5)|`required string#1`|访问凭据字段|4186|
|[`from`](../../../samples/Server/server/src/main/proto/chat.proto#L6)|`required string#2`|来源|4186|
|[`to`](../../../samples/Server/server/src/main/proto/chat.proto#L7)|`required string#3`|目标|4186|
|[`text`](../../../samples/Server/server/src/main/proto/chat.proto#L8)|`required string#4`|消息文本|4186|
|[`topic`](../../../samples/Server/server/src/main/proto/chat.proto#L9)|`required string#5`|话题标识|4186|

### [`SendMessageResponse`](../../../samples/Server/server/src/main/proto/chat.proto#L13) · message

示例服务端 / 协议定义与编解码 · `SendMessageResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_code`](../../../samples/Server/server/src/main/proto/chat.proto#L20)|`required int32#1`|业务结果码|4186|
|[`err_msg`](../../../samples/Server/server/src/main/proto/chat.proto#L21)|`required string#2`|业务提示|4186|
|[`from`](../../../samples/Server/server/src/main/proto/chat.proto#L22)|`required string#3`|来源|4186|
|[`text`](../../../samples/Server/server/src/main/proto/chat.proto#L23)|`required string#4`|消息文本|4186|
|[`topic`](../../../samples/Server/server/src/main/proto/chat.proto#L24)|`required string#5`|话题标识|4186|

## 4187 · [`samples/Server/server/src/main/proto/main.proto`](../../../samples/Server/server/src/main/proto/main.proto)

示例服务端 / 协议定义与编解码。上游：—。下游：—。

### [`HelloRequest`](../../../samples/Server/server/src/main/proto/main.proto#L16) · message

示例服务端 / 协议定义与编解码 · `HelloRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/Server/server/src/main/proto/main.proto#L17)|`required string#1`|`HelloRequest` 的消息项，承载 `required string`|4187|
|[`text`](../../../samples/Server/server/src/main/proto/main.proto#L18)|`required string#2`|消息文本|4187|
|[`dump_content`](../../../samples/Server/server/src/main/proto/main.proto#L19)|`optional bytes#3`|附加字节载荷|4187|

### [`HelloResponse`](../../../samples/Server/server/src/main/proto/main.proto#L23) · message

示例服务端 / 协议定义与编解码 · `HelloResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/Server/server/src/main/proto/main.proto#L24)|`required int32#1`|返回码|4187|
|[`errmsg`](../../../samples/Server/server/src/main/proto/main.proto#L25)|`optional string#2`|错误描述|4187|
|[`dump_content`](../../../samples/Server/server/src/main/proto/main.proto#L26)|`optional bytes#3`|附加字节载荷|4187|

### [`Conversation`](../../../samples/Server/server/src/main/proto/main.proto#L29) · message

示例服务端 / 协议定义与编解码 · `Conversation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Server/server/src/main/proto/main.proto#L30)|`required string#1`|话题标识|4187|
|[`notice`](../../../samples/Server/server/src/main/proto/main.proto#L31)|`required string#2`|公告|4187|
|[`name`](../../../samples/Server/server/src/main/proto/main.proto#L32)|`required string#3`|名称|4187|

### [`ConversationListRequest`](../../../samples/Server/server/src/main/proto/main.proto#L35) · message

示例服务端 / 协议定义与编解码 · `ConversationListRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/Server/server/src/main/proto/main.proto#L44)|`required string#1`|访问凭据字段|4187|
|[`type`](../../../samples/Server/server/src/main/proto/main.proto#L45)|`required int32#2`|类型|4187|

### [`ConversationListResponse`](../../../samples/Server/server/src/main/proto/main.proto#L48) · message

示例服务端 / 协议定义与编解码 · `ConversationListResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list`](../../../samples/Server/server/src/main/proto/main.proto#L49)|`repeated Conversation#1`|集合|4187|

## 4188 · [`samples/Server/server/src/main/proto/messagepush.proto`](../../../samples/Server/server/src/main/proto/messagepush.proto)

示例服务端 / 协议定义与编解码。上游：—。下游：—。

### [`MessagePush`](../../../samples/Server/server/src/main/proto/messagepush.proto#L4) · message

示例服务端 / 协议定义与编解码 · `MessagePush`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Server/server/src/main/proto/messagepush.proto#L5)|`required string#1`|话题标识|4188|
|[`content`](../../../samples/Server/server/src/main/proto/messagepush.proto#L6)|`required string#2`|内容|4188|
|[`from`](../../../samples/Server/server/src/main/proto/messagepush.proto#L7)|`required string#3`|来源|4188|

## 4189 · [`samples/Server/server/src/main/proto/topic.proto`](../../../samples/Server/server/src/main/proto/topic.proto)

示例服务端 / 协议定义与编解码。上游：—。下游：—。

### [`TopicRequest`](../../../samples/Server/server/src/main/proto/topic.proto#L4) · message

示例服务端 / 协议定义与编解码 · `TopicRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/Server/server/src/main/proto/topic.proto#L5)|`required string#1`|话题标识|4189|

### [`TopicResponse`](../../../samples/Server/server/src/main/proto/topic.proto#L9) · message

示例服务端 / 协议定义与编解码 · `TopicResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_code`](../../../samples/Server/server/src/main/proto/topic.proto#L16)|`required int32#1`|业务结果码|4189|
|[`err_msg`](../../../samples/Server/server/src/main/proto/topic.proto#L17)|`required string#2`|业务提示|4189|

## 4191 · [`samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java)

示例服务端 / 单元测试 / TCP 接入与转发。上游：—。下游：`com.tencent.mars.misc.Log`、`io.netty.bootstrap.Bootstrap`、`io.netty.buffer.ByteBuf`、`io.netty.buffer.ByteBufInputStream`、`io.netty.channel.ChannelFuture`、`io.netty.channel.ChannelHandlerContext`、`io.netty.channel.ChannelInboundHandlerAdapter`、`io.netty.channel.ChannelInitializer`、`io.netty.channel.ChannelOption`、`io.netty.channel.EventLoopGroup`、`io.netty.channel.nio.NioEventLoopGroup`、`io.netty.channel.socket.SocketChannel`、`io.netty.channel.socket.nio.NioSocketChannel`、`io.netty.util.ReferenceCountUtil`、`org.junit.Test`、`4173`、`4179`。

### [`EchoCgiTest`](../../../samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java#L38) · class_declaration

示例服务端 / 单元测试 / TCP 接入与转发 · `EchoCgiTest`；代表操作：`testHelloProxy`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java#L40)|`String`|日志标签|4191|

### [`EchoCgiTest.HelloClientHandler`](../../../samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java#L42) · class_declaration

示例服务端 / 单元测试 / TCP 接入与转发 · `EchoCgiTest.HelloClientHandler`；基类 / 接口：`extends ChannelInboundHandlerAdapter`；代表操作：`channelRead`、`channelActive`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`msgXp`](../../../samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java#L44)|`NetMsgHeader`|`EchoCgiTest.HelloClientHandler` 的成员，承载 `NetMsgHeader`|4191|

### [`EchoCgiTest.HelloClient`](../../../samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java#L85) · class_declaration

示例服务端 / 单元测试 / TCP 接入与转发 · `EchoCgiTest.HelloClient`；代表操作：`connect`。

## 4192 · [`samples/Server/server/src/test/java/com/tencent/mars/webserver/EchoCgiTest.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/EchoCgiTest.java)

示例服务端 / 单元测试 / HTTP 接口。上游：—。下游：`com.google.protobuf.InvalidProtocolBufferException`、`junit.framework.Assert`、`org.junit.Test`、`4179`、`4194`。

### [`EchoCgiTest`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/EchoCgiTest.java#L29) · class_declaration

示例服务端 / 单元测试 / HTTP 接口 · `EchoCgiTest`；代表操作：`testHello`、`testHelloFakeResponse`。

## 4193 · [`samples/Server/server/src/test/java/com/tencent/mars/webserver/GetConversationListCgiTest.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/GetConversationListCgiTest.java)

示例服务端 / 单元测试 / HTTP 接口。上游：—。下游：`com.tencent.mars.misc.Log`、`java.util.List`、`junit.framework.Assert`、`org.junit.Test`、`4179`、`4194`。

### [`GetConversationListCgiTest`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/GetConversationListCgiTest.java#L29) · class_declaration

示例服务端 / 单元测试 / HTTP 接口 · `GetConversationListCgiTest`；代表操作：`testGetConvList`。

## 4194 · [`samples/Server/server/src/test/java/com/tencent/mars/webserver/WebAppTestFramework.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/WebAppTestFramework.java)

示例服务端 / 单元测试 / HTTP 接口。上游：`4192`、`4193`。下游：`java.io.ByteArrayInputStream`、`java.io.InputStream`、`javax.ws.rs.client.Client`、`javax.ws.rs.client.ClientBuilder`、`javax.ws.rs.client.Entity`、`javax.ws.rs.core.MediaType`、`org.glassfish.jersey.client.ClientConfig`。

### [`WebAppTestFramework`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/WebAppTestFramework.java#L31) · class_declaration

示例服务端 / 单元测试 / HTTP 接口 · `WebAppTestFramework`；代表操作：`post`。

## 4196 · [`samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java)

示例服务端 / 聊天交互 / 协议定义与编解码。上游：—。下游：—。

### [`Chat`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L6) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat`；代表操作：`Chat`、`registerAllExtensions`、`getDescriptor`、`assignDescriptors`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageRequest_descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1643)|`com.google.protobuf.Descriptors.Descriptor`|`Chat` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4196|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageRequest_fieldAccessorTable`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1646)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Chat` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4196|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageResponse_descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1648)|`com.google.protobuf.Descriptors.Descriptor`|`Chat` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4196|
|[`internal_static_com_tencent_mars_sample_chat_proto_SendMessageResponse_fieldAccessorTable`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1651)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Chat` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4196|
|[`descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1658)|`com.google.protobuf.Descriptors.FileDescriptor`|`Chat` 的成员，承载 `com.google.protobuf.Descriptors.FileDescriptor`|4196|

### [`Chat.SendMessageRequestOrBuilder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L11) · interface_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageRequestOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.chat.proto.SendMessageRequest) com.google.protobuf.MessageOrBuilder`；代表操作：`hasAccessToken`、`getAccessToken`、`getAccessTokenBytes`、`hasFrom`、`getFrom`、`getFromBytes`。

### [`Chat.SendMessageRequest`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L74) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageRequest`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.chat.proto.SendMessageRequest)`；代表操作：`SendMessageRequest`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L85)|`SendMessageRequest`|`Chat.SendMessageRequest` 的成员，承载 `SendMessageRequest`|4196|
|[`unknownFields`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L94)|`com.google.protobuf.UnknownFieldSet`|`Chat.SendMessageRequest` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4196|
|[`PARSER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L171)|`com.google.protobuf.Parser<SendMessageRequest>`|`Chat.SendMessageRequest` 的成员，承载 `com.google.protobuf.Parser<SendMessageRequest>`|4196|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L186)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4196|
|[`ACCESS_TOKEN_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L187)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4196|
|[`accessToken_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L188)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4196|
|[`FROM_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L229)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4196|
|[`from_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L230)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4196|
|[`TO_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L271)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4196|
|[`to_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L272)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4196|
|[`TEXT_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L313)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4196|
|[`text_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L314)|`java.lang.Object`|`Chat.SendMessageRequest` 的成员，承载 `java.lang.Object`|4196|
|[`memoizedIsInitialized`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L361)|`byte`|`Chat.SendMessageRequest` 的成员，承载 `byte`|4196|
|[`memoizedSerializedSize`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L405)|`int`|`Chat.SendMessageRequest` 的成员，承载 `int`|4196|
|[`serialVersionUID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L432)|`long`|`Chat.SendMessageRequest` 的成员，承载 `long`|4196|

### [`Chat.SendMessageRequest.Builder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L508) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageRequest.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.chat.proto`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L673)|`int`|`Chat.SendMessageRequest.Builder` 的成员，承载 `int`|4196|
|[`accessToken_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L675)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4196|
|[`from_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L751)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4196|
|[`to_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L827)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4196|
|[`text_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L903)|`java.lang.Object`|`Chat.SendMessageRequest.Builder` 的成员，承载 `java.lang.Object`|4196|

### [`Chat.SendMessageResponseOrBuilder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L990) · interface_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponseOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.chat.proto.SendMessageResponse) com.google.protobuf.MessageOrBuilder`；代表操作：`hasErrCode`、`getErrCode`、`hasErrMsg`、`getErrMsg`、`getErrMsgBytes`。

### [`Chat.SendMessageResponse`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1020) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponse`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.chat.proto.SendMessageResponse)`；代表操作：`SendMessageResponse`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1031)|`SendMessageResponse`|`Chat.SendMessageResponse` 的成员，承载 `SendMessageResponse`|4196|
|[`unknownFields`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1040)|`com.google.protobuf.UnknownFieldSet`|`Chat.SendMessageResponse` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4196|
|[`PARSER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1104)|`com.google.protobuf.Parser<SendMessageResponse>`|`Chat.SendMessageResponse` 的成员，承载 `com.google.protobuf.Parser<SendMessageResponse>`|4196|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1201)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4196|
|[`ERR_CODE_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1202)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4196|
|[`errCode_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1203)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4196|
|[`ERR_MSG_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1217)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4196|
|[`errMsg_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1218)|`java.lang.Object`|`Chat.SendMessageResponse` 的成员，承载 `java.lang.Object`|4196|
|[`memoizedIsInitialized`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1263)|`byte`|`Chat.SendMessageResponse` 的成员，承载 `byte`|4196|
|[`memoizedSerializedSize`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1293)|`int`|`Chat.SendMessageResponse` 的成员，承载 `int`|4196|
|[`serialVersionUID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1312)|`long`|`Chat.SendMessageResponse` 的成员，承载 `long`|4196|

### [`Chat.SendMessageResponse.Error`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1122) · enum_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponse.Error`；基类 / 接口：`implements com.google.protobuf.ProtocolMessageEnum`；代表操作：`getNumber`、`valueOf`、`internalGetValueMap`、`findValueByNumber`、`getValueDescriptor`、`getDescriptorForType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ERR_OK_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1137)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4196|
|[`ERR_SYS_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1141)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4196|
|[`internalValueMap`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1159)|`com.google.protobuf.Internal.EnumLiteMap<Error>`|`Chat.SendMessageResponse.Error` 的成员，承载 `com.google.protobuf.Internal.EnumLiteMap<Error>`|4196|
|[`VALUES`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1179)|`Error[]`|`Chat.SendMessageResponse.Error` 的成员，承载 `Error[]`|4196|
|[`index`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1190)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4196|
|[`value`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1191)|`int`|`Chat.SendMessageResponse.Error` 的成员，承载 `int`|4196|

### [`Chat.SendMessageResponse.Builder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1388) · class_declaration

示例服务端 / 聊天交互 / 协议定义与编解码 · `Chat.SendMessageResponse.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.chat.proto`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1521)|`int`|`Chat.SendMessageResponse.Builder` 的成员，承载 `int`|4196|
|[`errCode_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1523)|`int`|`Chat.SendMessageResponse.Builder` 的成员，承载 `int`|4196|
|[`errMsg_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java#L1555)|`java.lang.Object`|`Chat.SendMessageResponse.Builder` 的成员，承载 `java.lang.Object`|4196|

## 4197 · [`samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java)

示例服务端 / 协议定义与编解码。上游：—。下游：—。

### [`Main`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L6) · class_declaration

示例服务端 / 协议定义与编解码 · `Main`；代表操作：`Main`、`registerAllExtensions`、`getDescriptor`、`assignDescriptors`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_static_com_tencent_mars_sample_proto_HelloRequest_descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3522)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4197|
|[`internal_static_com_tencent_mars_sample_proto_HelloRequest_fieldAccessorTable`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3525)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4197|
|[`internal_static_com_tencent_mars_sample_proto_HelloResponse_descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3527)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4197|
|[`internal_static_com_tencent_mars_sample_proto_HelloResponse_fieldAccessorTable`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3530)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4197|
|[`internal_static_com_tencent_mars_sample_proto_Conversation_descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3532)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4197|
|[`internal_static_com_tencent_mars_sample_proto_Conversation_fieldAccessorTable`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3535)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4197|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListRequest_descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3537)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4197|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListRequest_fieldAccessorTable`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3540)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4197|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListResponse_descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3542)|`com.google.protobuf.Descriptors.Descriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.Descriptor`|4197|
|[`internal_static_com_tencent_mars_sample_proto_ConversationListResponse_fieldAccessorTable`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3545)|`com.google.protobuf.GeneratedMessage.FieldAccessorTable`|`Main` 的成员，承载 `com.google.protobuf.GeneratedMessage.FieldAccessorTable`|4197|
|[`descriptor`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3552)|`com.google.protobuf.Descriptors.FileDescriptor`|`Main` 的成员，承载 `com.google.protobuf.Descriptors.FileDescriptor`|4197|

### [`Main.CmdID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L14) · enum_declaration

示例服务端 / 协议定义与编解码 · `Main.CmdID`；基类 / 接口：`implements com.google.protobuf.ProtocolMessageEnum`；代表操作：`getNumber`、`valueOf`、`internalGetValueMap`、`findValueByNumber`、`getValueDescriptor`、`getDescriptorForType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CMD_ID_INVALID_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L45)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|
|[`CMD_ID_UNKNOWN_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L49)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|
|[`CMD_ID_HELLO_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L53)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|
|[`CMD_ID_AUTH_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L57)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|
|[`CMD_ID_SEND_MESSAGE_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L61)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|
|[`CMD_ID_CONVERSATION_LIST_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L65)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|
|[`internalValueMap`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L87)|`com.google.protobuf.Internal.EnumLiteMap<CmdID>`|`Main.CmdID` 的成员，承载 `com.google.protobuf.Internal.EnumLiteMap<CmdID>`|4197|
|[`VALUES`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L107)|`CmdID[]`|`Main.CmdID` 的成员，承载 `CmdID[]`|4197|
|[`index`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L118)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|
|[`value`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L119)|`int`|`Main.CmdID` 的成员，承载 `int`|4197|

### [`Main.HelloRequestOrBuilder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L129) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloRequestOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.HelloRequest) com.google.protobuf.MessageOrBuilder`；代表操作：`hasUser`、`getUser`、`getUserBytes`、`hasText`、`getText`、`getTextBytes`。

### [`Main.HelloRequest`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L164) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloRequest`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.HelloRequest) Hello`；代表操作：`HelloRequest`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L175)|`HelloRequest`|`Main.HelloRequest` 的成员，承载 `HelloRequest`|4197|
|[`unknownFields`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L184)|`com.google.protobuf.UnknownFieldSet`|`Main.HelloRequest` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4197|
|[`PARSER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L249)|`com.google.protobuf.Parser<HelloRequest>`|`Main.HelloRequest` 的成员，承载 `com.google.protobuf.Parser<HelloRequest>`|4197|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L264)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4197|
|[`USER_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L265)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4197|
|[`user_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L266)|`java.lang.Object`|`Main.HelloRequest` 的成员，承载 `java.lang.Object`|4197|
|[`TEXT_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L307)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4197|
|[`text_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L308)|`java.lang.Object`|`Main.HelloRequest` 的成员，承载 `java.lang.Object`|4197|
|[`memoizedIsInitialized`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L353)|`byte`|`Main.HelloRequest` 的成员，承载 `byte`|4197|
|[`memoizedSerializedSize`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L383)|`int`|`Main.HelloRequest` 的成员，承载 `int`|4197|
|[`serialVersionUID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L402)|`long`|`Main.HelloRequest` 的成员，承载 `long`|4197|

### [`Main.HelloRequest.Builder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L478) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloRequest.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Hell`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L613)|`int`|`Main.HelloRequest.Builder` 的成员，承载 `int`|4197|
|[`user_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L615)|`java.lang.Object`|`Main.HelloRequest.Builder` 的成员，承载 `java.lang.Object`|4197|
|[`text_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L691)|`java.lang.Object`|`Main.HelloRequest.Builder` 的成员，承载 `java.lang.Object`|4197|

### [`Main.HelloResponseOrBuilder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L778) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloResponseOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.HelloResponse) com.google.protobuf.MessageOrBuilder`；代表操作：`hasRetcode`、`getRetcode`、`hasErrmsg`、`getErrmsg`、`getErrmsgBytes`。

### [`Main.HelloResponse`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L808) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloResponse`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.HelloResponse) Hell`；代表操作：`HelloResponse`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L819)|`HelloResponse`|`Main.HelloResponse` 的成员，承载 `HelloResponse`|4197|
|[`unknownFields`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L828)|`com.google.protobuf.UnknownFieldSet`|`Main.HelloResponse` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4197|
|[`PARSER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L892)|`com.google.protobuf.Parser<HelloResponse>`|`Main.HelloResponse` 的成员，承载 `com.google.protobuf.Parser<HelloResponse>`|4197|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L907)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4197|
|[`RETCODE_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L908)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4197|
|[`retcode_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L909)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4197|
|[`ERRMSG_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L923)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4197|
|[`errmsg_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L924)|`java.lang.Object`|`Main.HelloResponse` 的成员，承载 `java.lang.Object`|4197|
|[`memoizedIsInitialized`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L969)|`byte`|`Main.HelloResponse` 的成员，承载 `byte`|4197|
|[`memoizedSerializedSize`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L995)|`int`|`Main.HelloResponse` 的成员，承载 `int`|4197|
|[`serialVersionUID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1014)|`long`|`Main.HelloResponse` 的成员，承载 `long`|4197|

### [`Main.HelloResponse.Builder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1090) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.HelloResponse.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Hell`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1219)|`int`|`Main.HelloResponse.Builder` 的成员，承载 `int`|4197|
|[`retcode_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1221)|`int`|`Main.HelloResponse.Builder` 的成员，承载 `int`|4197|
|[`errmsg_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1253)|`java.lang.Object`|`Main.HelloResponse.Builder` 的成员，承载 `java.lang.Object`|4197|

### [`Main.ConversationOrBuilder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1340) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.Conversation) com.google.protobuf.MessageOrBuilder`；代表操作：`hasTopic`、`getTopic`、`getTopicBytes`、`hasNotice`、`getNotice`、`getNoticeBytes`。

### [`Main.Conversation`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1389) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.Conversation`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.Conversation) Conve`；代表操作：`Conversation`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1400)|`Conversation`|`Main.Conversation` 的成员，承载 `Conversation`|4197|
|[`unknownFields`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1409)|`com.google.protobuf.UnknownFieldSet`|`Main.Conversation` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4197|
|[`PARSER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1480)|`com.google.protobuf.Parser<Conversation>`|`Main.Conversation` 的成员，承载 `com.google.protobuf.Parser<Conversation>`|4197|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1495)|`int`|`Main.Conversation` 的成员，承载 `int`|4197|
|[`TOPIC_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1496)|`int`|`Main.Conversation` 的成员，承载 `int`|4197|
|[`topic_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1497)|`java.lang.Object`|`Main.Conversation` 的成员，承载 `java.lang.Object`|4197|
|[`NOTICE_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1538)|`int`|`Main.Conversation` 的成员，承载 `int`|4197|
|[`notice_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1539)|`java.lang.Object`|`Main.Conversation` 的成员，承载 `java.lang.Object`|4197|
|[`NAME_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1580)|`int`|`Main.Conversation` 的成员，承载 `int`|4197|
|[`name_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1581)|`java.lang.Object`|`Main.Conversation` 的成员，承载 `java.lang.Object`|4197|
|[`memoizedIsInitialized`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1627)|`byte`|`Main.Conversation` 的成员，承载 `byte`|4197|
|[`memoizedSerializedSize`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1664)|`int`|`Main.Conversation` 的成员，承载 `int`|4197|
|[`serialVersionUID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1687)|`long`|`Main.Conversation` 的成员，承载 `long`|4197|

### [`Main.Conversation.Builder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1763) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.Conversation.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Conv`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1913)|`int`|`Main.Conversation.Builder` 的成员，承载 `int`|4197|
|[`topic_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1915)|`java.lang.Object`|`Main.Conversation.Builder` 的成员，承载 `java.lang.Object`|4197|
|[`notice_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L1991)|`java.lang.Object`|`Main.Conversation.Builder` 的成员，承载 `java.lang.Object`|4197|
|[`name_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2067)|`java.lang.Object`|`Main.Conversation.Builder` 的成员，承载 `java.lang.Object`|4197|

### [`Main.ConversationListRequestOrBuilder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2154) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequestOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.ConversationListRequest) com.google.protobuf.MessageOrBuilder`；代表操作：`hasAccessToken`、`getAccessToken`、`getAccessTokenBytes`、`hasType`、`getType`。

### [`Main.ConversationListRequest`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2184) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequest`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.ConversationListRequest)`；代表操作：`ConversationListRequest`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2195)|`ConversationListRequest`|`Main.ConversationListRequest` 的成员，承载 `ConversationListRequest`|4197|
|[`unknownFields`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2204)|`com.google.protobuf.UnknownFieldSet`|`Main.ConversationListRequest` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4197|
|[`PARSER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2268)|`com.google.protobuf.Parser<ConversationListRequest>`|`Main.ConversationListRequest` 的成员，承载 `com.google.protobuf.Parser<ConversationListRequest>`|4197|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2392)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4197|
|[`ACCESS_TOKEN_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2393)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4197|
|[`accessToken_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2394)|`java.lang.Object`|`Main.ConversationListRequest` 的成员，承载 `java.lang.Object`|4197|
|[`TYPE_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2435)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4197|
|[`type_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2436)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4197|
|[`memoizedIsInitialized`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2454)|`byte`|`Main.ConversationListRequest` 的成员，承载 `byte`|4197|
|[`memoizedSerializedSize`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2484)|`int`|`Main.ConversationListRequest` 的成员，承载 `int`|4197|
|[`serialVersionUID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2503)|`long`|`Main.ConversationListRequest` 的成员，承载 `long`|4197|

### [`Main.ConversationListRequest.FilterType`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2286) · enum_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequest.FilterType`；基类 / 接口：`implements com.google.protobuf.ProtocolMessageEnum`；代表操作：`getNumber`、`valueOf`、`internalGetValueMap`、`findValueByNumber`、`getValueDescriptor`、`getDescriptorForType`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DEFAULT_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2313)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4197|
|[`ALL_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2317)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4197|
|[`NEAR_BY_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2321)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4197|
|[`FRIENDS_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2325)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4197|
|[`HOT_VALUE`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2329)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4197|
|[`internalValueMap`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2350)|`com.google.protobuf.Internal.EnumLiteMap<FilterType>`|`Main.ConversationListRequest.FilterType` 的成员，承载 `com.google.protobuf.Internal.EnumLiteMap<FilterType>`|4197|
|[`VALUES`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2370)|`FilterType[]`|`Main.ConversationListRequest.FilterType` 的成员，承载 `FilterType[]`|4197|
|[`index`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2381)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4197|
|[`value`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2382)|`int`|`Main.ConversationListRequest.FilterType` 的成员，承载 `int`|4197|

### [`Main.ConversationListRequest.Builder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2579) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListRequest.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Conv`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2712)|`int`|`Main.ConversationListRequest.Builder` 的成员，承载 `int`|4197|
|[`accessToken_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2714)|`java.lang.Object`|`Main.ConversationListRequest.Builder` 的成员，承载 `java.lang.Object`|4197|
|[`type_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2790)|`int`|`Main.ConversationListRequest.Builder` 的成员，承载 `int`|4197|

### [`Main.ConversationListResponseOrBuilder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2833) · interface_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListResponseOrBuilder`；基类 / 接口：`extends // @@protoc_insertion_point(interface_extends:com.tencent.mars.sample.proto.ConversationListResponse) com.google.protobuf.MessageOrBuilder`；代表操作：`getListList`、`getList`、`getListCount`、`getListOrBuilderList`、`getListOrBuilder`。

### [`Main.ConversationListResponse`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2864) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListResponse`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage implements // @@protoc_insertion_point(message_implements:com.tencent.mars.sample.proto.ConversationListResponse)`；代表操作：`ConversationListResponse`、`getDefaultInstance`、`getDefaultInstanceForType`、`getUnknownFields`、`getDescriptor`、`internalGetFieldAccessorTable`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`defaultInstance`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2875)|`ConversationListResponse`|`Main.ConversationListResponse` 的成员，承载 `ConversationListResponse`|4197|
|[`unknownFields`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2884)|`com.google.protobuf.UnknownFieldSet`|`Main.ConversationListResponse` 的成员，承载 `com.google.protobuf.UnknownFieldSet`|4197|
|[`PARSER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2948)|`com.google.protobuf.Parser<ConversationListResponse>`|`Main.ConversationListResponse` 的成员，承载 `com.google.protobuf.Parser<ConversationListResponse>`|4197|
|[`LIST_FIELD_NUMBER`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2963)|`int`|`Main.ConversationListResponse` 的成员，承载 `int`|4197|
|[`list_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L2964)|`java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|`Main.ConversationListResponse` 的成员，承载 `java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|4197|
|[`memoizedIsInitialized`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3001)|`byte`|`Main.ConversationListResponse` 的成员，承载 `byte`|4197|
|[`memoizedSerializedSize`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3026)|`int`|`Main.ConversationListResponse` 的成员，承载 `int`|4197|
|[`serialVersionUID`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3041)|`long`|`Main.ConversationListResponse` 的成员，承载 `long`|4197|

### [`Main.ConversationListResponse.Builder`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3117) · class_declaration

示例服务端 / 协议定义与编解码 · `Main.ConversationListResponse.Builder`；基类 / 接口：`extends com.google.protobuf.GeneratedMessage.Builder<Builder> implements // @@protoc_insertion_point(builder_implements:com.tencent.mars.sample.proto.Conv`；代表操作：`getDescriptor`、`internalGetFieldAccessorTable`、`Builder`、`maybeForceBuilderInitialization`、`create`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitField0_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3268)|`int`|`Main.ConversationListResponse.Builder` 的成员，承载 `int`|4197|
|[`list_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3270)|`java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|`Main.ConversationListResponse.Builder` 的成员，承载 `java.util.List<com.tencent.mars.sample.proto.Main.Conversation>`|4197|
|[`listBuilder_`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java#L3280)|`com.google.protobuf.RepeatedFieldBuilder< com.tencent.mars.sample.proto.Main.Conversation, com.`|`Main.ConversationListResponse.Builder` 的成员，承载 `com.google.protobuf.RepeatedFieldBuilder< com.tencent.mars.sample.proto.Main.Conversation, com.`|4197|
