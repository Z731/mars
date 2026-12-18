# Mars 仓库第三方库总结

本文总结仓库中源码集成的第三方库，以及示例、测试和构建中使用的第三方依赖。

按源码、构建声明与工具引用整理，不是对所有平台解析后的传递依赖锁定清单。源码存在不代表打入 APK；`androidTest` 依赖不属于生产运行时。各文件引用见[分卷索引](catalog/index.md)，跨工程调用见[技术评审](technical-review.md)。

## 源码集成的核心依赖

| 第三方库 | 仓库位置 | 简介 | 官方主页 | GitHub |
| --- | --- | --- | --- | --- |
| [Boost](https://www.boost.org/) | [`mars/boost/`](../../mars/boost) | 提供协程、上下文切换、智能指针、字符串处理、系统、线程等 C++ 基础设施。Mars 的公共模块和网络模块多处依赖 Boost 接口。 | [boost.org](https://www.boost.org/) | [boostorg/boost](https://github.com/boostorg/boost) |
| [OpenSSL](https://openssl.org/) | [`mars/openssl/`](../../mars/openssl) | 提供 TLS、证书、摘要、随机数、对称与非对称加密等密码学能力，并按 Android、iOS、macOS、Linux 和 Windows 平台提供预构建库或源代码集成。 | [openssl.org](https://openssl.org/) | [openssl/openssl](https://github.com/openssl/openssl) |
| [Zstandard](https://facebook.github.io/zstd/) | [`mars/zstd/`](../../mars/zstd) | 高性能无损压缩库，用于日志压缩、数据压缩和相关工具支持；仓库同时包含 C 实现、命令行工具、测试、字典压缩及 zlib 包装层。 | [facebook.github.io/zstd](https://facebook.github.io/zstd/) | [facebook/zstd](https://github.com/facebook/zstd) |
| [xxHash](https://xxhash.com/) | [`mars/zstd/lib/common/xxhash.c`](../../mars/zstd/lib/common/xxhash.c) | Zstandard 内部使用的极高速非加密哈希算法，用于校验、分块处理及压缩实现中的快速哈希计算。 | [xxhash.com](https://xxhash.com/) | [Cyan4973/xxhash](https://github.com/Cyan4973/xxhash) |
| [micro-ecc](https://github.com/kmackay/micro-ecc) | [`mars/xlog/crypt/micro-ecc-master/`](../../mars/xlog/crypt/micro-ecc-master) | 小型、面向嵌入式的椭圆曲线 ECDH/ECDSA 实现，用于 Xlog 日志加密或解密相关支持；具有低内存占用、无动态内存分配和多平台 C 实现等特点。 | [micro-ecc README](https://github.com/kmackay/micro-ecc) | [kmackay/micro-ecc](https://github.com/kmackay/micro-ecc) |
| [RapidJSON](https://rapidjson.org/) | [`mars/rapidjson/`](../../mars/rapidjson) | 纯头文件 C++ JSON 解析和生成库，用于快速处理 JSON 文本、文档模型、Schema、流式输入输出及序列化场景。 | [rapidjson.org](https://rapidjson.org/) | [Tencent/rapidjson](https://github.com/Tencent/rapidjson) |
| [TinyXML2](https://leethomason.github.io/tinyxml2/) | [`mars/comm/tinyxml2.cc`](../../mars/comm/tinyxml2.cc) 与 [`mars/comm/tinyxml2.h`](../../mars/comm/tinyxml2.h) | 小型 C++ XML DOM 解析器，用于读取、遍历和生成 XML 文档。 | [tinyxml2 文档](https://leethomason.github.io/tinyxml2/) | [leethomason/tinyxml2](https://github.com/leethomason/tinyxml2) |
| [zlib](https://zlib.net/) | [`mars/comm/windows/zlib/`](../../mars/comm/windows/zlib) | Windows 平台集成的 DEFLATE/zlib/gzip 压缩与解压实现，供公共通信模块及 Xlog/Zstd 相关场景使用。 | [zlib.net](https://zlib.net/) | [madler/zlib](https://github.com/madler/zlib) |
| [Google Protocol Buffers](https://protobuf.dev/) | [`samples/Windows/proto/protobuf/`](../../samples/Windows/proto/protobuf)、[`samples/iOS/iOSDemo/Proto/protobuf/`](../../samples/iOS/iOSDemo/Proto/protobuf) | 提供跨语言结构化二进制消息序列化；仓库的 Windows 和 iOS 示例均集成了生成代码、运行时或 .NET/Objective-C 相关头文件和实现。Android 示例还使用 Android Gradle 中的 Protobuf 插件和 Lite 运行时。 | [protobuf.dev](https://protobuf.dev/) | [protocolbuffers/protobuf](https://github.com/protocolbuffers/protobuf) |
| [GoogleTest](https://google.github.io/googletest/) | [`mars/googletest/`](../../mars/googletest) | Google 的 C++ 单元测试框架，用于测试断言、测试套件组织、运行器和跨平台测试支持。 | [google.github.io/googletest](https://google.github.io/googletest/) | [google/googletest](https://github.com/google/googletest) |
| [GoogleMock](https://google.github.io/googletest/gmock_for_dummies.html) | [`mars/googlemock/`](../../mars/googlemock) | GoogleTest 配套的 C++ Mock 框架，提供接口替身、期望行为和参数匹配能力。 | [google.github.io/googletest/gmock](https://google.github.io/googletest/gmock_for_dummies.html) | [google/googletest](https://github.com/google/googletest) |
| [WTL](https://sourceforge.net/projects/wtl/) | [`samples/Windows/WTL/`](../../samples/Windows/WTL) | Windows Template Library，为 ATL/MFC 风格的轻量 Win32 窗口、控件、对话框和消息映射提供 C++ 模板封装。 | [SourceForge WTL](https://sourceforge.net/projects/wtl/) | [Win32-WTL/WTL](https://github.com/Win32-WTL/WTL) |

## Android 示例依赖

| 第三方库 | 声明位置 | 版本 | 简介 | 官方主页 | GitHub |
| --- | --- | --- | --- | --- | --- |
| [Android Support AppCompat](https://developer.android.com/jetpack/androidx/releases/appcompat) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 26.1.0 | 提供向后兼容的 Activity、主题和基础 UI 能力。 | [AndroidX/AppCompat](https://developer.android.com/jetpack/androidx/releases/appcompat) | [androidx/androidx](https://github.com/androidx/androidx) |
| [Android Support CardView](https://developer.android.com/develop/ui/views/layout/cardview) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 26.1.0 | 提供卡片阴影和圆角容器。 | [CardView](https://developer.android.com/develop/ui/views/layout/cardview) | [androidx/androidx](https://github.com/androidx/androidx) |
| [Android Support Design](https://m3.material.io/develop/android) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 26.1.0 | 提供 Material 风格控件和布局支持。 | [Material Components](https://developer.android.com/jetpack/androidx/releases/compose-material) | [material-components/material-components-android](https://github.com/material-components/material-components-android) |
| [Android Support V4](https://developer.android.com/jetpack/androidx/releases/core) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 26.1.0 | 提供兼容库、Fragment、辅助类等基础支持能力。 | [AndroidX Core](https://developer.android.com/jetpack/androidx/releases/core) | [androidx/androidx](https://github.com/androidx/androidx) |
| [Gson](https://github.com/google/gson) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 2.8.5 | 在 Java 对象与 JSON 之间进行序列化和反序列化。 | [gson.dev](https://github.com/google/gson) | [google/gson](https://github.com/google/gson) |
| [Protocol Buffers Lite](https://protobuf.dev/) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 3.0.0 | Android 端精简版 Protobuf Runtime，用于生成的 Java 消息类型。 | [protobuf.dev](https://protobuf.dev/) | [protocolbuffers/protobuf](https://github.com/protocolbuffers/protobuf) |
| [OkHttp](https://square.github.io/okhttp/) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 3.12.13 | 仅用于设备端对照测试。 | [官网](https://square.github.io/okhttp/) | [源码](https://github.com/square/okhttp) |
| OkHttp 旧接口 / Protobuf Nano | [原始基准](../../samples/benchmark/BenchMarkTest.java) | OkHttp 2 系接口，具体版本未锁定 | 宿主需提供旧包，区别于聊天 app 的 Lite 和 OkHttp 3。 | [OkHttp](https://square.github.io/okhttp/) | [Nano](https://github.com/protocolbuffers/protobuf/tree/v3.0.0/javanano) |
| [Android Test Runner](https://developer.android.com/training/testing/) | [`marsSampleChat/app/build.gradle`](../../samples/android/marsSampleChat/app/build.gradle) | 0.5 | 提供 Android instrumentation 测试运行器及测试规则。 | [developer.android.com/training/testing](https://developer.android.com/training/testing/) | [android/android-test](https://github.com/android/android-test) |
| [Espresso](https://developer.android.com/training/testing/espresso) | [`xlogSample/app/build.gradle`](../../samples/android/xlogSample/app/build.gradle) | 2.2.2 | Android UI 自动化测试框架，用于界面交互、控件匹配和同步等待。 | [developer.android.com/training/testing/espresso](https://developer.android.com/training/testing/espresso) | [android/android-test](https://github.com/android/android-test) |
| [JUnit](https://junit.org/) | [`xlogSample/app/build.gradle`](../../samples/android/xlogSample/app/build.gradle) | 4.12 | 提供 Java/Android 本地单元测试 API 和运行基础。 | [junit.org](https://junit.org/) | [junit-team/junit4](https://github.com/junit-team/junit4) |
| [Android Support AppCompat](https://developer.android.com/jetpack/androidx/releases/appcompat) | [`Server/app/build.gradle`](../../samples/Server/app/build.gradle) | 24.1.1 | 为 Server Android 示例提供兼容主题、Activity 和基础 UI 能力。 | [AndroidX/AppCompat](https://developer.android.com/jetpack/androidx/releases/appcompat) | [androidx/androidx](https://github.com/androidx/androidx) |
| [Espresso](https://developer.android.com/training/testing/espresso) | [`Server/app/build.gradle`](../../samples/Server/app/build.gradle) | 2.2.2 | 为 Server Android 示例提供 UI instrumentation 测试。 | [developer.android.com/training/testing/espresso](https://developer.android.com/training/testing/espresso) | [android/android-test](https://github.com/android/android-test) |
| [JUnit](https://junit.org/) | [`Server/app/build.gradle`](../../samples/Server/app/build.gradle) | 4.12 | 为 Server Android 示例提供本地单元测试。 | [junit.org](https://junit.org/) | [junit-team/junit4](https://github.com/junit-team/junit4) |

## iOS 和其他示例依赖

| 第三方库 | 仓库位置 | 简介 | 官方主页 | GitHub |
| --- | --- | --- | --- | --- |
| [AFNetworking](https://afnetworking.com/) | [`samples/benchmark/benchmark_afnetworking_mars.mm`](../../samples/benchmark/benchmark_afnetworking_mars.mm) | iOS 网络性能基准示例中的传统 HTTP 客户端，用于与 Mars 短连接进行耗时、成功率和弱网恢复对比。 | [afnetworking.com](https://afnetworking.com/) | [AFNetworking/AFNetworking](https://github.com/AFNetworking/AFNetworking) |
| [Protocol Buffers Objective-C](https://protobuf.dev/) | [`samples/iOS/iOSDemo/Proto/protobuf/`](../../samples/iOS/iOSDemo/Proto/protobuf) | iOS 示例中的 Objective-C Protobuf 消息类型和运行时实现。 | [protobuf.dev](https://protobuf.dev/) | [protocolbuffers/protobuf](https://github.com/protocolbuffers/protobuf) |

## Server 示例依赖

| 第三方库 | 声明位置 | 版本 | 简介 | 官方主页 | GitHub |
| --- | --- | --- | --- | --- | --- |
| [Netty](https://netty.io/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 4.0.4.Final | 提供代理服务器的高性能异步网络通信、编解码器和事件循环。 | [netty.io](https://netty.io/) | [netty/netty](https://github.com/netty/netty) |
| [Jersey](https://eclipse-ee4j.github.io/jersey/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 2.14 | 提供示例 Web 服务端的 JAX-RS HTTP Servlet/REST 能力。 | [eclipse-ee4j.github.io/jersey](https://eclipse-ee4j.github.io/jersey/) | [eclipse-ee4j/jersey](https://github.com/eclipse-ee4j/jersey) |
| [Protocol Buffers Java](https://protobuf.dev/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 2.6.1 | Server 示例中 Java 消息的序列化、反序列化和生成代码运行时。 | [protobuf.dev](https://protobuf.dev/) | [protocolbuffers/protobuf](https://github.com/protocolbuffers/protobuf) |
| [Apache Commons Codec](https://commons.apache.org/proper/commons-codec/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 1.9 | 提供 Base64、Hex、摘要等编解码工具。 | [commons.apache.org/proper/commons-codec](https://commons.apache.org/proper/commons-codec/) | [apache/commons-codec](https://github.com/apache/commons-codec) |
| [Apache Commons Lang](https://commons.apache.org/proper/commons-lang/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 3.1 | 提供字符串、对象、数字和反射等通用工具扩展。 | [commons.apache.org/proper/commons-lang](https://commons.apache.org/proper/commons-lang/) | [apache/commons-lang](https://github.com/apache/commons-lang) |
| [Apache Commons IO](https://commons.apache.org/proper/commons-io/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 1.3.2 | 提供文件、流、文件名和输入输出的通用工具。 | [commons.apache.org/proper/commons-io](https://commons.apache.org/proper/commons-io/) | [apache/commons-io](https://github.com/apache/commons-io) |
| [SQLite JDBC](https://github.com/xerial/sqlite-jdbc) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 3.7.2 | Server 示例使用 SQLite 保存或查询本地数据，并提供 JDBC 驱动。 | [xerial.github.io/sqlite-jdbc](https://xerial.github.io/sqlite-jdbc/) | [xerial/sqlite-jdbc](https://github.com/xerial/sqlite-jdbc) |
| [Log4j 1.x](https://logging.apache.org/log4j/1.2/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 1.2.15 | 提供示例服务端的日志输出、级别和 Appender 配置。 | [logging.apache.org/log4j/1.2](https://logging.apache.org/log4j/1.2/) | [apache/logging-log4j1](https://github.com/apache/logging-log4j1) |
| [JUnit](https://junit.org/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 4.11 | 为 Server 示例提供 Java 单元测试和断言能力。 | [junit.org](https://junit.org/) | [junit-team/junit4](https://github.com/junit-team/junit4) |

## 构建与发布工具依赖

| 工具或插件 | 声明位置 | 版本 | 简介 | 官方主页 | 官方源码/GitHub |
| --- | --- | --- | --- | --- | --- |
| [Android Gradle Plugin](https://developer.android.com/build) | [`mars/build.gradle`](../../mars/build.gradle) | 4.1.0 | 构建和打包 Android Library/Application，配置 Native 构建、AAR、资源和签名等流程。 | [developer.android.com/build](https://developer.android.com/build) | [AOSP 官方源码（非 GitHub）](https://android.googlesource.com/platform/tools/base/) |
| [android-maven-publish](https://plugins.gradle.org/plugin/digital.wup.android-maven-publish) | [`mars/build.gradle`](../../mars/build.gradle) | 3.6.2 | 配合 Gradle 发布 Android AAR/Maven 构件。 | [gradle/wup](https://plugins.gradle.org/plugin/digital.wup.android-maven-publish) | [wupdigital/android-maven-publish](https://github.com/wupdigital/android-maven-publish) |
| [android-maven-gradle-plugin](https://plugins.gradle.org/plugin/com.github.dcendents.android-maven) | [`marsSampleChat/build.gradle`](../../samples/android/marsSampleChat/build.gradle) | 2.1 | 为示例工程提供 Android Maven/发布相关 Gradle 配置。 | [Gradle Plugin Portal](https://plugins.gradle.org/plugin/com.github.dcendents.android-maven) | [dcendents/android-maven-gradle-plugin](https://github.com/dcendents/android-maven-gradle-plugin) |
| [Protobuf Gradle Plugin](https://github.com/google/protobuf-gradle-plugin) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | 0.7.3 | Server 子工程声明，区别于根工程 classpath。 | [protobuf.dev](https://protobuf.dev/) | [google/protobuf-gradle-plugin](https://github.com/google/protobuf-gradle-plugin) |
| [Protobuf Gradle Plugin（Android 示例）](https://github.com/google/protobuf-gradle-plugin) | [`marsSampleChat/build.gradle`](../../samples/android/marsSampleChat/build.gradle) | 0.8.8 | 为当前 Android 聊天示例生成并编译 Protobuf Lite 源码。 | [protobuf.dev](https://protobuf.dev/) | [google/protobuf-gradle-plugin](https://github.com/google/protobuf-gradle-plugin) |
| [Protobuf Gradle Plugin（Server 示例）](https://github.com/google/protobuf-gradle-plugin) | [`Server/build.gradle`](../../samples/Server/build.gradle) | 0.7.6 | 为旧版 Java/Android Server 示例生成 Protobuf Java 源码。 | [protobuf.dev](https://protobuf.dev/) | [google/protobuf-gradle-plugin](https://github.com/google/protobuf-gradle-plugin) |
| [Eclipse Jetty](https://jetty.org/) | [`samples/Server/server/build.gradle`](../../samples/Server/server/build.gradle) | Gradle 旧版 Jetty 插件 | 在开发环境中启动示例 HTTP/Web 服务，并提供上下文路径、端口和停止任务。 | [jetty.org](https://jetty.org/) | [jetty/jetty.project](https://github.com/jetty/jetty.project) |
| [CMake](https://cmake.org/) | [`mars/CMakeLists.txt`](../../mars/CMakeLists.txt) 等 | 无固定版本声明 | 管理跨平台 C/C++ 构建、子目录、依赖库和平台预处理选项。 | [cmake.org](https://cmake.org/) | [Kitware/CMake](https://github.com/Kitware/CMake) |

## 工程补充与可选依赖

|工程 / 引用点|库与官方或开源链接|用途与边界|
|---|---|---|
|[Xlog 解码脚本](../../mars/xlog/crypt)|[pyelliptic](https://pypi.org/project/pyelliptic/)、[python-zstandard](https://github.com/indygreg/python-zstandard)|密钥与解码工具依赖，不是 Android Java 依赖；C 解码工具也带有 [micro-ecc 副本](../../mars/xlog/crypt/decode_log_file_c_impl/micro-ecc-master)|
|[Zstd 命令行](../../mars/zstd/build/cmake/programs/CMakeLists.txt)|[XZ / liblzma](https://tukaani.org/xz/)、[LZ4](https://github.com/lz4/lz4)|可选编译开关，不代表 Mars 默认启用|
|[Server](../../samples/Server/server/build.gradle)|[Jersey Client](https://eclipse-ee4j.github.io/jersey/)、[SQLite](https://sqlite.org/)、[protoc](https://github.com/protocolbuffers/protobuf)|Client 2.14 有测试声明；SQLite JDBC 打开内存数据库；protoc 2.6.1|
|[聊天 app](../../samples/android/marsSampleChat/app/build.gradle)|[protoc / Java Lite](https://github.com/protocolbuffers/protobuf)、[Android Test Rules](https://github.com/android/android-test)|编译器与 Lite 生成器 3.0.0；设备端测试规则 0.5|
|[Mac Proto](../../samples/Mac/Proto) / [iOS Proto](../../samples/iOS/iOSDemo/Proto)|[Protocol Buffers](https://protobuf.dev/)、[Objective-C 实现参考](https://github.com/alexeyxo/protobuf-objc)|仓库包含协议和本地运行时代码；实现参考不代表已核实具体上游提交|
|[构建脚本](../../mars) / [Server 根配置](../../samples/Server/build.gradle)|[Gradle](https://gradle.org/)、[Android Gradle Plugin](https://developer.android.com/build)、[NDK](https://developer.android.com/ndk)、[Python](https://www.python.org/)|独立 wrapper 与工具链；Server 根工程另声明 AGP 2.1.2|
|[检查工具](../../mars/lint)|[AStyle](https://astyle.sourceforge.net/)、[Cppcheck](https://cppcheck.sourceforge.io/)、[cpplint](https://github.com/cpplint/cpplint)、[ClangFormat](https://clang.llvm.org/docs/ClangFormat.html)|开发工具、配置或说明资料，非运行时链接库|

## 说明

- 本文区分“源码仓库集成”和“示例或构建依赖”：前者直接随核心源码或平台产物存在，后者主要由 `build.gradle` 或示例工程引入。
- 仓库中的 Android Support 库属于旧版支持库体系；部分示例仍保留，实际新项目可迁移到 AndroidX 对应组件。
- 依赖版本以当前源码中的构建声明为准；部分第三方目录已是源码快照、预构建二进制或旧版本集成，升级时需同时验证接口和许可证兼容性。
