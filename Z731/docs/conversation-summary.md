# Mars｜单页总结与对话归档

## 总览

Mars 是跨平台网络与日志组件。本仓库把 C/C++ 内核、本地 Android SDK、聊天与日志样例、Java 示例服务端放在一起。最有代表性的验证是：一台手机发出文本，经本地服务端处理后，另一台手机收到推送并显示。它验证了从业务到原生网络再回到界面的完整路径。

## 指标

|范围|结果|解读|
|---|---|---|
|源码快照 `0f50470e`|4,854 个跟踪文件，736 个目录（含根）|内核树 4,024、样例 818、根文件与原文档 12；包含第三方、资源和生成代码，不含本轮新增文档|
|本地 SDK|ARMv7、ARM64；两台设备各通过 2 项 JNI 测试|旧接口和带序号接口均有历史验证|
|端到端|两台设备列表请求成功，双机收发通过|HTTP 8080 与 TCP 8081 分别有功能证据|
|性能对照|OkHttp 500/500，平均 36 ms；Mars 短链多次中途停滞|一次人工干预后完成的 500 次不能用于性能排名|

## 结论

**可用作接入参考，不宜据此承诺生产性能。** 主要技术成果是打通 Mars 2 manager、JNI 与旧业务回调。优先保留短链停滞现场并取得线程栈，再做无干预对照；Server 测试编译与 macOS 运行验证单独跟踪。数字来自下方历史记录，并非本轮复测。

## 关键文档入口

|读者|入口|
|---|---|
|研发与评审|[技术评审稿：四张关系图、两页模块表、字段与路线图](technical-review.md) · [第三方库与开源链接](third-party-libraries.md)|
|代码接手人|[目录、包、全部文件、类型与字段分卷](catalog/index.md) · [核心库概览](mars.md)|
|负责人 / 面试官|[一页 PPT 与会议逐页稿](briefing.md) · [30 秒、2 分钟、5 分钟、30 分钟口述稿](interview.md)|
|联调与复验|[服务手册](../../samples/Server/运行服务手册.md) · [真机调试与基准](../../samples/android/marsSampleChat/真机调试与基准测试总结.md)|

---

## 对话归档

本文按时间顺序汇总本仓库（`Z731/mars`）中与 AI 助手的全部对话：构建、部署、服务端、本地 Mars 依赖、聊天通信修复、断点调试、基准测试以及后续文档整理。原始提问记录在根目录的 `Z731_Chat_mars.txt`。

## 1. 约定

- 提交信息使用中文。
- 移植代码或添加测试时，只做移植 / 只增加测试代码，不修复已有问题。
- `Z731_Chat_mars.txt` 是用户自己维护的记录，不由助手改写其内容。
- Android 旧工程构建使用 Java 8 / Java 11（Android Studio 自带 JBR）；服务端需要 Java 8。

## 2. 对话时间线

| 阶段 | 用户请求 | 结果 |
| --- | --- | --- |
| 1 | 编译 `samples/android`、`marsSampleChat`，并“修复” | 旧 Gradle / 依赖仓库问题经调整后，Debug APK 构建成功 |
| 2 | 部署 `marsSampleChat`、`xlogSample` 到真机 | 两个样例均构建并启动 |
| 3 | 编译、运行 `samples/Server` | WAR 构建成功，Jetty 8080 与 Netty 8081 启动并验证 |
| 4 | 安装 Java 8、生成运行服务手册、配置 PATH | Java 8 装入用户目录；手册为 `samples/Server/运行服务手册.md`；`platform-tools` 已加入 `~/.zshrc` |
| 5 | `samples/Server` 是否为 `marsSampleChat` 服务端；配置客户端地址和端口转发；如何测试通信 | 确认是配套服务端；Debug 构建将 `marsopen.cn` 映射到设备 `127.0.0.1`；`adb reverse` 转发 8080/8081 |
| 6 | 多设备时 `adb reverse` 报 `more than one device` | 改用 `adb -s <序列号>`，两台设备都设置转发 |
| 7 | 编译 Mars（Android / macOS），并将 `samples/android` 切换到本地编译版本 | 生成本地 AAR 与 xlog 库；保持各样例原最低 Android 版本 |
| 8 | 部署新构建到真机、修复聊天通信、附加断点调试器 | 见第 5、6 节 |
| 9 | 运行 `samples/benchmark` | 见第 7 节 |
| 10 | 总结 `mars`、各样例、第三方库等为 md 文档 | 见第 8 节 |
| 11 | 整合项目、架构、依赖、文件和字段清单，形成评审、汇报和面试材料 | 见上方关键文档入口；本轮只更新 Markdown |

## 3. 构建与环境修复

- `marsSampleChat`：移除无法解析的 Bintray / JFrog 插件依赖，升级 Android Gradle Plugin 到 4.1.0；起初从镜像获取含原生库的 `mars-core:1.2.6`，后续改为本地 AAR。
- `xlogSample`：增加依赖镜像并升级 AGP；Gradle 自动安装 NDK 21.1.6352462 与 CMake 3.10.2。
- `samples/Server`：Gradle 2.14.1 必须用 Java 8；修正 Log4j 坐标并排除未使用的传递依赖。`:server:assemble` 成功，完整 `:server:build` 因测试源码引用缺失的 `com.tencent.mars.misc.Log` 失败，测试代码未改。
- 构建 JDK：Java 21 会因“不再支持源选项 7”失败；构建命令需设置 `ANDROID_SDK_ROOT=$HOME/Library/Android/sdk`。
- 编译 Mars 时的环境问题：
  - NDK 21 自带归档工具在当前 macOS 上崩溃，改用 NDK 30 的 `llvm-ar` / `llvm-ranlib`。
  - 仓库自带 ARMv7 OpenSSL 不能链接 API 19，用 OpenSSL 1.1.1l 源码针对 API 19 重新编译。
  - API 16 只编译 `marsxlog`；ARM64 使用 API 21。

## 4. 本地 Mars 依赖

- `marsSampleChat`：应用与 wrapper 依赖 `mars/libraries/mars_android_sdk/build/outputs/aar/mars_android_sdk-release.aar`，不再下载 `mars-core`；AAR 缺失时构建显式报错。
- `xlogSample`：使用本地 xlog Java 源码，并把本地 ARMv7 / ARM64 的 `libmarsxlog.so` 复制到生成目录后链接。
- 最低版本保持不变（聊天 API 19，xlog API 16），并包含 `armeabi-v7a` 与 `arm64-v8a`。
- 重新编译 Mars 后必须重新打包 AAR。

## 5. 聊天通信修复

**现象**：聊天客户端无法连接服务端，日志出现 `stn_manager is empty`、`callback_bridget is null`；更早还出现 `UnsatisfiedLinkError`。

**根因**：本地 Mars native 库是 Mars 2 架构，要求先注册 App、STN、SDT manager，并让 STN callback bridge 持有回调；示例仍只使用旧版 `StnLogic` 回调。

**修改**：

| 位置 | 内容 |
| --- | --- |
| `StnLogic.java` | 对齐 JNI 签名，增加任务字段与 `ISequenceCallBack`，保持原 `ICallBack` 兼容 |
| `Mars2ManagerBootstrap.java`、`Context`、`AppManager`、`SdtManager`、`StnManager` | 新增 Java manager 包装，在 `Mars.init()` 中创建并注册 |
| `Mars2StnManagerCallBack.java` | 将 Mars 2 STN 回调转发到旧版 `ICallBack` |
| `import.cc`、`JNI_OnLoad.cc`、`mars/CMakeLists.txt` | 保证 manager JNI 注册单元被链接并在加载时执行 |
| `stn_manager_wrapper.cc` | `JniSetCallback` 后调用 `GetStnCallbackBridge()`，使 bridge 绑定回调 |
| `MarsServiceNative.java` | 顺序改为 `Mars.init` → 设置版本 → `Mars.onCreate` → 设置 Debug IP 与服务端地址 → 建立长连接 |
| `SampleApplicaton.java` | 提供 `AppLogic` 回调，Debug 构建映射 `marsopen.cn` → `127.0.0.1` |
| `StnJniCompatibilityTest.java` | 设备端 JNI 兼容测试（旧回调与带序列号回调各一项） |

**验证**：

- ARMv7（API 19）与 ARM64（API 21）native 库、AAR、APK 构建成功；两台设备上 JNI 测试各 2 项通过。
- 两台设备的 `/mars/getconvlist` 均返回 `err(0, 0, 0)`，并连接 `127.0.0.1:8080/8081`。
- OPPO 发送的消息 `mars2e2e20261216` 在华为端聊天界面收到并显示。

## 6. 断点调试

**结果**：已命中两处 Java 断点并取得调用栈（均在华为 LIO_AN00m）：

- 主进程 `ConversationActivity.onCreate`（`ConversationActivity.java:81`）。
- `:marsservice` 进程 `MarsServiceStub.onTaskEnd`（`MarsServiceStub.java:217`），上一层为 `Mars2StnManagerCallBack.onTaskEnd`，说明 Mars 2 到旧回调的桥接在运行时生效。

未对 native C++ 附加调试器。

**中途多次失败的原因**：Android Studio 通过 ADB 占用应用的 JDWP 通道，JDWP 同一时间只允许一个调试器连接，`jdb` 因此一直卡在握手。按用户选择正常退出 Android Studio 后立即成功。

**副作用**：退出 Android Studio 使 ADB 守护进程重启，`adb reverse` 映射丢失，命中时任务以 `errType=4, errCode=-10087` 结束。重新设置映射后恢复正常。

**调试步骤**：`am set-debug-app -w` 让应用等待 → `adb forward tcp:<端口> jdwp:<pid>` → `jdb -attach 127.0.0.1:<端口>` → `stop in ...` 并 `cont` → 结束后 `am clear-debug-app` 与 `adb forward --remove-all`。

## 7. samples/benchmark

`samples/benchmark` 不是独立工程：硬编码已不可用的 `118.89.24.72`，依赖 protobuf-nano 和 OkHttp 2。按用户选择，不改原文件，在 `marsSampleChat` 中新增仅测试用的 `BenchMarkInstrumentedTest.java`，并为 androidTest 增加 `okhttp3:3.12.13`；目标改为本地服务端。

OPPO PDNM00 上的结果：

| 项目 | 结果 |
| --- | --- |
| OkHttp | 500/500 通过，成功率 100%，平均 36 ms，总计 19 秒 |
| Mars 短连接 | 停滞前成功率 100%，平均约 90–108 ms；多次在第 250～434 个任务附近停滞，最长超过 6 分钟 |

- 一次因对服务进程发送 `kill -3` 才继续，跑完 500/500，总计 221 秒，平均 442 ms 不能代表真实性能。
- 停滞时最后一条日志是 `task add into shortlink readwrite`，之后没有 `__Run` 日志，推测 shortlink 工作线程未启动；未取得线程堆栈，原因未确定，也未修复。
- 华为 LIO_AN00m 内存和交换区几乎占满，测试线程长时间处于 D 状态，未跑出结果。
- 观察日志时应持续把 `adb logcat | grep` 写入文件；Mars 的 verbose 日志会让 logcat 环形缓冲在数秒内回绕。

详细记录见 `samples/android/marsSampleChat/真机调试与基准测试总结.md`。

## 8. 文档与提交

由对话产生或维护的文档：

| 文档 | 内容 |
| --- | --- |
| `samples/Server/运行服务手册.md` | 服务启动、端口、真机连接 |
| `samples/android/marsSampleChat/README.md` | 本地 Mars 依赖、初始化顺序、真机调试说明 |
| `samples/android/marsSampleChat/真机调试与基准测试总结.md` | 聊天修复、断点调试、基准测试 |
| `Z731/docs/mars.md` | `mars` 目录总结 |
| `Z731/docs/third-party-libraries.md` | 仓库第三方库总结（含官方链接、GitHub 链接和简介） |
| `Z731/docs/conversation-summary.md` | 本文 |

提交按“中文提交信息”约定进行；仓库 `.gitignore` 忽略 `mars/libraries/*/`，其中新增的 SDK Java 源文件需 `git add -f` 才会被提交。

## 9. 遗留事项

- Mars 短连接基准的停滞问题：需在停滞时抓取 shortlink 工作线程状态后再定位。
- 华为设备基准测试未跑出结果（内存压力）。
- `samples/Server` 完整 `:server:build` 仍因测试源码引用缺失的 `com.tencent.mars.misc.Log` 失败，按“不修复已有问题”的约定未改动。
- 调试只覆盖 Java 层，未对 native C++ 做断点调试。
- macOS `mars.framework`（x86_64）仅构建，未做运行验证。
