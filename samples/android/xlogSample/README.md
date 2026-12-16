# xlogSample

`xlogSample` 是一个用于演示 Mars XLog Android 集成方式的最小示例工程。它展示了如何在 Java 层初始化 XLog，以及如何在 JNI/C++ 层通过多种宏和兼容接口写日志。

## 功能概览

- 初始化 Mars XLog 日志实现。
- 将日志同时输出到控制台和日志文件。
- 在 Native 层演示日志级别、格式化参数、函数作用域和断言日志。
- 展示 JNI 调用：C++ 生成字符串并返回给 Java Activity。
- 支持 `armeabi-v7a` 和 `arm64-v8a` 两种 ABI。

## 日志初始化

[MainActivity.java](app/src/main/java/com/tencent/mars/xlogsample/MainActivity.java) 是示例的唯一入口。

启动时执行以下配置：

```java
String logPath = Environment.getExternalStorageDirectory().getPath()
        + "/logsample/xlog";

Xlog xlog = new Xlog();
Log.setLogImp(xlog);
Log.setConsoleLogOpen(true);
Log.appenderOpen(
        Xlog.LEVEL_DEBUG,
        Xlog.AppednerModeAsync,
        "",
        logPath,
        "LOGSAMPLE",
        0
);
```

配置含义：

| 配置项 | 倾向 |
| --- | --- |
| 日志目录 | `/sdcard/logsample/xlog` |
| 最低文件日志级别 | `DEBUG` |
| 写入模式 | 异步 |
| 日志文件名前缀 | `LOGSAMPLE` |
| 控制台日志 | 开启 |

## JNI 与 Native 日志

[native-lib.cpp](app/src/main/jni/native-lib.cpp) 通过 JNI 方法 `stringFromJNI()` 演示了 XLog 的 C++ 用法：

- `xinfo_function()`：记录函数作用域日志。
- `xdebug2()`：记录格式化 Debug 日志。
- `xverbose2()`：记录 Verbose 日志。
- `xassert2()`：根据表达式结果记录断言日志。
- `LOGD()` / `LOGI()`：记录带自定义 Tag 的日志。
- `__android_log_print()`：兼容 Android `alog` 风格的日志接口。
- `__android_log_write()`：写入纯文本日志。
- `__android_log_assert()`：记录 Android 风格断言。

Native 函数最终向 Java 返回：

```cpp
"Hello from C++"
```

相关日志宏位于：

- [android_xlog.h](app/src/main/jni/export_include/xlogger/android_xlog.h)
- [xlogger.h](app/src/main/jni/export_include/xlogger/xlogger.h)
- [xloggerbase.h](app/src/main/jni/export_include/xlogger/xloggerbase.h)

## Native 构建

[CMakeLists.txt](app/src/main/jni/CMakeLists.txt) 完成以下工作：

1. 引入 `export_include` 头文件目录。
2. 将 `native-lib.cpp` 编译为共享库 `native-lib`。
3. 链接 Android 系统日志库 `log`。
4. 根据当前 ABI 链接对应的 `libmarsxlog.so`。

[app/build.gradle](app/build.gradle) 中的关键配置：

- `compileSdkVersion`：26
- `minSdkVersion`：16
- `targetSdkVersion`：26
- Mars XLog 依赖：`com.tencent.mars:mars-xlog:1.2.6`
- 使用 CMake 通过外部 Native Build 编译代码。
- 使用 C++ Shared Runtime：`ANDROID_STL=c++_shared`。
- 构建时从 XLog AAR 中提取各 ABI 的 JNI 共享库。

## 动态库加载顺序

`MainActivity` 按以下顺序加载动态库：

```java
System.loadLibrary("c++_shared");
System.loadLibrary("marsxlog");
System.loadLibrary("native-lib");
```

最后加载的 `native-lib` 依赖前两个库，因此保持该加载顺序很重要。

## 调用流程

```text
MainActivity.onCreate()
  -> 初始化 Xlog
  -> 设置控制台日志
  -> 打开异步日志 Appender
  -> 加载 JNI 共享库
  -> 调用 stringFromJNI()
  -> native-lib.cpp 写入各类 XLog 日志
  -> 返回 "Hello from C++"
  -> TextView 显示返回值
```

## 工程用途

该工程适合作为：

- Android Java + JNI 集成 Mars XLog 的最小参考。
- 调试异步文件日志、控制台日志和日志级别过滤的示例。
- 测试 C++ XLog 宏及 Android 日志兼容宏的验证工程。
- 理解 XLog 初始化、Native 库加载和 CMake 链接方式的入门工程。
