# Server · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](Server-types.md)

## samples/Server · 示例服务端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4144|[`samples/Server/.gitignore`](../../../samples/Server/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4145|[`samples/Server/README.md`](../../../samples/Server/README.md)|说明文档：Mars Server 示例|`4199`|`0011`|

## samples/Server/app · 示例服务端 / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4146|[`samples/Server/app/.gitignore`](../../../samples/Server/app/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4147|[`samples/Server/app/CMakeLists.txt`](../../../samples/Server/app/CMakeLists.txt)|CMake 目标与源文件装配|—|—|
|4148|[`samples/Server/app/build.gradle`](../../../samples/Server/app/build.gradle)|构建配置：build|`com.android.support.test.espresso:espresso-core:2.2.2`、`com.android.support:appcompat-v7:24.1.1`、`junit:junit:4.12`|`0012`|
|4149|[`samples/Server/app/proguard-rules.pro`](../../../samples/Server/app/proguard-rules.pro)|混淆规则：proguard-rules|—|—|

## samples/Server/app/src/androidTest/java/tencent/com/marssampleserver · 示例服务端 / 应用工程 / 设备测试 / marssampleserver

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4150|[`samples/Server/app/src/androidTest/java/tencent/com/marssampleserver/ExampleInstrumentedTest.java`](../../../samples/Server/app/src/androidTest/java/tencent/com/marssampleserver/ExampleInstrumentedTest.java)|Java 类型：ExampleInstrumentedTest|`android.content.Context`、`android.support.test.InstrumentationRegistry`、`android.support.test.runner.AndroidJUnit4`、`org.junit.Assert.*`、`org.junit.Test`、`org.junit.runner.RunWith`|—|

## samples/Server/app/src/main · 示例服务端 / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4151|[`samples/Server/app/src/main/AndroidManifest.xml`](../../../samples/Server/app/src/main/AndroidManifest.xml)|XML 定义：AndroidManifest|—|—|

## samples/Server/app/src/main/cpp · 示例服务端 / 应用工程 / cpp

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4152|[`samples/Server/app/src/main/cpp/native-lib.cpp`](../../../samples/Server/app/src/main/cpp/native-lib.cpp)|C++ 实现：native-lib|`jni.h`、`string`|—|

## samples/Server/app/src/main/res/mipmap-hdpi · 示例服务端 / 应用工程 / 界面资源 / mipmap-hdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4153|[`samples/Server/app/src/main/res/mipmap-hdpi/ic_launcher.png`](../../../samples/Server/app/src/main/res/mipmap-hdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/Server/app/src/main/res/mipmap-mdpi · 示例服务端 / 应用工程 / 界面资源 / mipmap-mdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4154|[`samples/Server/app/src/main/res/mipmap-mdpi/ic_launcher.png`](../../../samples/Server/app/src/main/res/mipmap-mdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/Server/app/src/main/res/mipmap-xhdpi · 示例服务端 / 应用工程 / 界面资源 / mipmap-xhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4155|[`samples/Server/app/src/main/res/mipmap-xhdpi/ic_launcher.png`](../../../samples/Server/app/src/main/res/mipmap-xhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/Server/app/src/main/res/mipmap-xxhdpi · 示例服务端 / 应用工程 / 界面资源 / mipmap-xxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4156|[`samples/Server/app/src/main/res/mipmap-xxhdpi/ic_launcher.png`](../../../samples/Server/app/src/main/res/mipmap-xxhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/Server/app/src/main/res/mipmap-xxxhdpi · 示例服务端 / 应用工程 / 界面资源 / mipmap-xxxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4157|[`samples/Server/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png`](../../../samples/Server/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/Server/app/src/main/res/values · 示例服务端 / 应用工程 / 界面资源 / 资源常量

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4158|[`samples/Server/app/src/main/res/values/colors.xml`](../../../samples/Server/app/src/main/res/values/colors.xml)|XML 定义：colors|—|—|
|4159|[`samples/Server/app/src/main/res/values/strings.xml`](../../../samples/Server/app/src/main/res/values/strings.xml)|XML 定义：strings|—|—|
|4160|[`samples/Server/app/src/main/res/values/styles.xml`](../../../samples/Server/app/src/main/res/values/styles.xml)|XML 定义：styles|—|—|

## samples/Server/app/src/test/java/tencent/com/marssampleserver · 示例服务端 / 应用工程 / 单元测试 / marssampleserver

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4161|[`samples/Server/app/src/test/java/tencent/com/marssampleserver/ExampleUnitTest.java`](../../../samples/Server/app/src/test/java/tencent/com/marssampleserver/ExampleUnitTest.java)|Java 类型：ExampleUnitTest|`org.junit.Assert.*`、`org.junit.Test`|—|

## samples/Server · 示例服务端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4162|[`samples/Server/build.gradle`](../../../samples/Server/build.gradle)|构建配置：build|`com.android.tools.build:gradle:2.1.2`、`com.google.protobuf:protobuf-gradle-plugin:0.7.6`|`0012`|
|4163|[`samples/Server/gradle.properties`](../../../samples/Server/gradle.properties)|属性配置：gradle|—|—|

## samples/Server/gradle/wrapper · 示例服务端 / 构建与发布 / Gradle 引导

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4164|[`samples/Server/gradle/wrapper/gradle-wrapper.jar`](../../../samples/Server/gradle/wrapper/gradle-wrapper.jar)|Java 归档：gradle-wrapper|—|—|
|4165|[`samples/Server/gradle/wrapper/gradle-wrapper.properties`](../../../samples/Server/gradle/wrapper/gradle-wrapper.properties)|属性配置：gradle-wrapper|—|—|

## samples/Server · 示例服务端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4166|[`samples/Server/gradlew`](../../../samples/Server/gradlew)|工程文件：gradlew|—|—|
|4167|[`samples/Server/gradlew.bat`](../../../samples/Server/gradlew.bat)|批处理：gradlew|—|—|

## samples/Server/server · 示例服务端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4168|[`samples/Server/server/.gitignore`](../../../samples/Server/server/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4169|[`samples/Server/server/build.gradle`](../../../samples/Server/server/build.gradle)|构建配置：build|`com.google.protobuf:protobuf-gradle-plugin:0.7.3`、`com.google.protobuf:protobuf-java:2.6.1`、`commons-codec:commons-codec:1.9`、`io.netty:netty-all:4.0.4.Final`、`junit:junit:4.11`、`log4j:log4j:1.2.15`、`org.apache.commons:commons-io:1.3.2`、`org.apache.commons:commons-lang3:3.1`、`org.glassfish.jersey.containers:jersey-container-servlet:2.14`、`org.glassfish.jersey.core:jersey-client:2.14`、`org.xerial:sqlite-jdbc:3.7.2`|`0012`、`4195`|

## samples/Server/server/src/main/java/com/tencent/mars/datacenter · 示例服务端 / 数据访问

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4170|[`samples/Server/server/src/main/java/com/tencent/mars/datacenter/CacheData.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/datacenter/CacheData.java)|Java 类型：CacheData|`java.sql.Connection`、`java.sql.DriverManager`、`java.sql.PreparedStatement`、`java.sql.SQLException`、`org.apache.log4j.Logger`|`4171`、`4175`|

## samples/Server/server/src/main/java/com/tencent/mars/logicserver · 示例服务端 / 话题会话与推送

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4171|[`samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/ProxySession.java)|Java 类型：ProxySession|`io.netty.channel.ChannelHandlerContext`、`java.sql.PreparedStatement`、`java.sql.ResultSet`、`java.sql.SQLException`、`java.util.HashMap`、`java.util.Map`、`4170`|`4174`、`4175`|
|4172|[`samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/logicserver/TopicChats.java)|Java 类型：维护话题连接并广播|`io.netty.channel.ChannelHandlerContext`、`java.util.concurrent.ConcurrentHashMap`、`java.util.concurrent.ConcurrentLinkedDeque`、`org.apache.log4j.Logger`、`4173`、`4177`、`4180`|`4174`|

## samples/Server/server/src/main/java/com/tencent/mars/proxy · 示例服务端 / TCP 接入与转发

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4173|[`samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java)|Java 类型：读写长链帧头|`java.io.ByteArrayOutputStream`、`java.io.DataInputStream`、`java.io.DataOutputStream`、`java.io.IOException`、`java.io.InputStream`、`org.apache.log4j.Logger`、`4181`|`4172`、`4174`、`4191`|
|4174|[`samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/NetMsgHeaderHandler.java)|Java 类型：命令路由与响应转发|`io.netty.buffer.ByteBuf`、`io.netty.buffer.ByteBufInputStream`、`io.netty.channel.ChannelHandlerContext`、`io.netty.channel.ChannelInboundHandlerAdapter`、`io.netty.util.ReferenceCountUtil`、`java.io.ByteArrayInputStream`、`java.io.InputStream`、`java.util.HashMap`、`java.util.Map`、`java.util.Timer`、`java.util.TimerTask`、`java.util.concurrent.ConcurrentHashMap`、`javax.ws.rs.client.Client`、`javax.ws.rs.client.ClientBuilder`、`javax.ws.rs.client.Entity`、`javax.ws.rs.core.MediaType`、`org.apache.commons.io.IOUtils`、`org.apache.log4j.Logger`、`org.glassfish.jersey.client.ClientConfig`、`4171`、`4172`、`4173`、`4176`、`4179`、`4181`|`4175`|
|4175|[`samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/proxy/ProxyServer.java)|Java 类型：启动 TCP 代理|`io.netty.bootstrap.ServerBootstrap`、`io.netty.channel.Channel`、`io.netty.channel.ChannelFuture`、`io.netty.channel.ChannelHandler`、`io.netty.channel.ChannelInitializer`、`io.netty.channel.ChannelOption`、`io.netty.channel.EventLoopGroup`、`io.netty.channel.nio.NioEventLoopGroup`、`io.netty.channel.socket.SocketChannel`、`io.netty.channel.socket.nio.NioServerSocketChannel`、`java.util.Properties`、`org.apache.log4j.PropertyConfigurator`、`4170`、`4171`、`4174`|—|

## samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto · 示例服务端 / 聊天交互 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4176|[`samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java)|Java 类型：Chat|`4178`|`4174`、`4185`|
|4177|[`samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Messagepush.java)|Java 类型：Messagepush|`4178`|`4172`、`4512`|
|4178|[`samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/chat/proto/Topic.java)|Java 类型：Topic|—|`4176`、`4177`|

## samples/Server/server/src/main/java/com/tencent/mars/sample/proto · 示例服务端 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4179|[`samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/sample/proto/Main.java)|Java 类型：Main|—|`4174`、`4182`、`4183`、`4184`、`4191`、`4192`、`4193`|

## samples/Server/server/src/main/java/com/tencent/mars/utils · 示例服务端 / 辅助工具

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4180|[`samples/Server/server/src/main/java/com/tencent/mars/utils/BaseConstants.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/utils/BaseConstants.java)|Java 类型：BaseConstants|—|`4172`|
|4181|[`samples/Server/server/src/main/java/com/tencent/mars/utils/LogUtils.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/utils/LogUtils.java)|Java 类型：LogUtils|—|`4173`、`4174`、`4182`、`4183`、`4184`、`4185`|

## samples/Server/server/src/main/java/com/tencent/mars/webserver · 示例服务端 / HTTP 接口

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4182|[`samples/Server/server/src/main/java/com/tencent/mars/webserver/EchoCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/EchoCgi.java)|Java 类型：EchoCgi|`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`4179`、`4181`|`4184`|
|4183|[`samples/Server/server/src/main/java/com/tencent/mars/webserver/GetConversationListCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/GetConversationListCgi.java)|Java 类型：返回话题列表|`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`java.util.LinkedList`、`java.util.List`、`java.util.Properties`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`org.apache.log4j.PropertyConfigurator`、`4179`、`4181`|—|
|4184|[`samples/Server/server/src/main/java/com/tencent/mars/webserver/HelloCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/HelloCgi.java)|Java 类型：HelloCgi|`com.google.protobuf.ByteString`、`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`java.util.Random`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`4179`、`4181`、`4182`|—|
|4185|[`samples/Server/server/src/main/java/com/tencent/mars/webserver/SendMessageCgi.java`](../../../samples/Server/server/src/main/java/com/tencent/mars/webserver/SendMessageCgi.java)|Java 类型：解析发信请求并构造响应|`java.io.IOException`、`java.io.InputStream`、`java.io.OutputStream`、`javax.ws.rs.Consumes`、`javax.ws.rs.POST`、`javax.ws.rs.Path`、`javax.ws.rs.Produces`、`javax.ws.rs.core.Response`、`javax.ws.rs.core.StreamingOutput`、`org.apache.log4j.Logger`、`4176`、`4181`|—|

## samples/Server/server/src/main/proto · 示例服务端 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4186|[`samples/Server/server/src/main/proto/chat.proto`](../../../samples/Server/server/src/main/proto/chat.proto)|消息契约：发信请求与响应|—|—|
|4187|[`samples/Server/server/src/main/proto/main.proto`](../../../samples/Server/server/src/main/proto/main.proto)|消息契约：HelloRequest|—|—|
|4188|[`samples/Server/server/src/main/proto/messagepush.proto`](../../../samples/Server/server/src/main/proto/messagepush.proto)|消息契约：话题推送载荷|—|—|
|4189|[`samples/Server/server/src/main/proto/topic.proto`](../../../samples/Server/server/src/main/proto/topic.proto)|消息契约：TopicRequest|—|—|

## samples/Server/server/src/main/webapp/WEB-INF · 示例服务端 / webapp / WEB-INF

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4190|[`samples/Server/server/src/main/webapp/WEB-INF/web.xml`](../../../samples/Server/server/src/main/webapp/WEB-INF/web.xml)|XML 定义：web|—|—|

## samples/Server/server/src/test/java/com/tencent/mars/proxy · 示例服务端 / 单元测试 / TCP 接入与转发

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4191|[`samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/proxy/EchoCgiTest.java)|Java 类型：EchoCgiTest|`com.tencent.mars.misc.Log`、`io.netty.bootstrap.Bootstrap`、`io.netty.buffer.ByteBuf`、`io.netty.buffer.ByteBufInputStream`、`io.netty.channel.ChannelFuture`、`io.netty.channel.ChannelHandlerContext`、`io.netty.channel.ChannelInboundHandlerAdapter`、`io.netty.channel.ChannelInitializer`、`io.netty.channel.ChannelOption`、`io.netty.channel.EventLoopGroup`、`io.netty.channel.nio.NioEventLoopGroup`、`io.netty.channel.socket.SocketChannel`、`io.netty.channel.socket.nio.NioSocketChannel`、`io.netty.util.ReferenceCountUtil`、`org.junit.Test`、`4173`、`4179`|—|

## samples/Server/server/src/test/java/com/tencent/mars/webserver · 示例服务端 / 单元测试 / HTTP 接口

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4192|[`samples/Server/server/src/test/java/com/tencent/mars/webserver/EchoCgiTest.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/EchoCgiTest.java)|Java 类型：EchoCgiTest|`com.google.protobuf.InvalidProtocolBufferException`、`junit.framework.Assert`、`org.junit.Test`、`4179`、`4194`|—|
|4193|[`samples/Server/server/src/test/java/com/tencent/mars/webserver/GetConversationListCgiTest.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/GetConversationListCgiTest.java)|Java 类型：GetConversationListCgiTest|`com.tencent.mars.misc.Log`、`java.util.List`、`junit.framework.Assert`、`org.junit.Test`、`4179`、`4194`|—|
|4194|[`samples/Server/server/src/test/java/com/tencent/mars/webserver/WebAppTestFramework.java`](../../../samples/Server/server/src/test/java/com/tencent/mars/webserver/WebAppTestFramework.java)|Java 类型：WebAppTestFramework|`java.io.ByteArrayInputStream`、`java.io.InputStream`、`javax.ws.rs.client.Client`、`javax.ws.rs.client.ClientBuilder`、`javax.ws.rs.client.Entity`、`javax.ws.rs.core.MediaType`、`org.glassfish.jersey.client.ClientConfig`|`4192`、`4193`|

## samples/Server · 示例服务端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4195|[`samples/Server/settings.gradle`](../../../samples/Server/settings.gradle)|构建配置：settings|`4169`|—|

## samples/Server/src/main/java/com/tencent/mars/sample/chat/proto · 示例服务端 / 聊天交互 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4196|[`samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java`](../../../samples/Server/src/main/java/com/tencent/mars/sample/chat/proto/Chat.java)|Java 类型：Chat|—|—|

## samples/Server/src/main/java/com/tencent/mars/sample/proto · 示例服务端 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4197|[`samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java`](../../../samples/Server/src/main/java/com/tencent/mars/sample/proto/Main.java)|Java 类型：Main|—|—|

## samples/Server · 示例服务端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4198|[`samples/Server/start_server.py`](../../../samples/Server/start_server.py)|Python 脚本：main|`os`、`sys`|—|
|4199|[`samples/Server/运行服务手册.md`](../../../samples/Server/%E8%BF%90%E8%A1%8C%E6%9C%8D%E5%8A%A1%E6%89%8B%E5%86%8C.md)|说明文档：Mars Server 运行手册|—|`0011`、`4145`|
