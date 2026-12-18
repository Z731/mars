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

启动时先申请存储权限（`WRITE_EXTERNAL_STORAGE`），拿到结果后再执行以下配置；Android 6 及以上没有授权时公共目录建不出来，日志文件就写不出来：

```java
String logPath = granted
        ? Environment.getExternalStorageDirectory().getPath() + "/logsample/xlog"
        : getFilesDir().getPath() + "/xlog";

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
| 日志目录 | 已授权：`/sdcard/logsample/xlog`；拒绝授权：应用私有目录 `files/xlog`（不需要权限） |
| 最低文件日志级别 | `DEBUG` |
| 写入模式 | 异步 |
| 日志文件名前缀 | `LOGSAMPLE` |
| 控制台日志 | 开启（xlog 的控制台输出要经过 appender，所以拒绝权限时 appender 也照常打开） |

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
- Mars XLog Java 源码：`mars/libraries/mars_xlog_sdk/src/main/java`
- 使用 CMake 通过外部 Native Build 编译代码。
- 使用 C++ Shared Runtime：`ANDROID_STL=c++_shared`。
- 64 位 JNI 库来自本地 Mars AAR；32 位 JNI 库来自 API 16 本地构建。构建时复制到应用的 `build` 目录，不覆盖源码目录内的旧库。

## 本地 Mars 构建

以下命令从仓库根目录执行，使用 JDK 11、Android NDK 21.1、CMake 3.10.2 和 NDK 30 的 LLVM 归档工具。SDK 路径和 NDK 版本可按本机环境调整。先构建与仓库头文件版本一致、兼容 API 19 的 OpenSSL；原有 ARMv7 OpenSSL 静态库不支持 API 19。

```sh
export ANDROID_HOME="$HOME/Library/Android/sdk"
export NDK="$ANDROID_HOME/ndk/21.1.6352462"
export TOOLS="$ANDROID_HOME/ndk/30.0.16248370/toolchains/llvm/prebuilt/darwin-x86_64/bin"
export CMAKE="$ANDROID_HOME/cmake/3.10.2.4988404/bin/cmake"
export OPENSSL_BUILD="$PWD/mars/cmake_build/openssl-api19"
mkdir -p "$OPENSSL_BUILD"
curl -fsSL https://github.com/openssl/openssl/archive/refs/tags/OpenSSL_1_1_1l.tar.gz |
  tar -xz -C "$OPENSSL_BUILD" --strip-components=1
(
  cd "$OPENSSL_BUILD"
  export ANDROID_NDK_HOME="$NDK"
  export PATH="$NDK/toolchains/llvm/prebuilt/darwin-x86_64/bin:$PATH"
  ./Configure android-arm -D__ANDROID_API__=19 no-shared no-tests
  make -j8 AR="$TOOLS/llvm-ar" RANLIB="$TOOLS/llvm-ranlib" build_libs
)
```

配置并编译各 ABI。API 16 构建仅需 `marsxlog`，不链接 OpenSSL：

```sh
configure_mars() {
  "$CMAKE" -Hmars -B"$1" \
    -DCMAKE_BUILD_TYPE=Release -DANDROID_ABI="$2" -DANDROID_PLATFORM="$3" \
    -DANDROID_NDK="$NDK" -DANDROID_STL=c++_shared \
    -DCMAKE_TOOLCHAIN_FILE="$NDK/build/cmake/android.toolchain.cmake" \
    -DCMAKE_AR="$TOOLS/llvm-ar" -DCMAKE_RANLIB="$TOOLS/llvm-ranlib" "${@:4}"
}
configure_mars mars/cmake_build/android-armeabi-v7a-api16 armeabi-v7a android-16
"$CMAKE" --build mars/cmake_build/android-armeabi-v7a-api16 --target marsxlog -- -j8
configure_mars mars/cmake_build/android-armeabi-v7a-api19 armeabi-v7a android-19 \
  -DSSL_LIB="$OPENSSL_BUILD/libssl.a" -DCRYPT_LIB="$OPENSSL_BUILD/libcrypto.a"
"$CMAKE" --build mars/cmake_build/android-armeabi-v7a-api19 -- -j8
configure_mars mars/cmake_build/fresh-arm64-v8a arm64-v8a android-21
"$CMAKE" --build mars/cmake_build/fresh-arm64-v8a -- -j8
```

将编译结果放入 SDK 的本地产物目录并打包 AAR：

```sh
for abi in armeabi-v7a arm64-v8a; do
  if [ "$abi" = armeabi-v7a ]; then
    src=mars/cmake_build/android-armeabi-v7a-api19
  else
    src=mars/cmake_build/fresh-arm64-v8a
  fi
  dst="mars/libraries/mars_android_sdk/libs/$abi"
  mkdir -p "$dst"
  cp "$src/libmarsstn.so" "$src/libmarsxlog.so" "$dst/"
  cp "$NDK/sources/cxx-stl/llvm-libc++/libs/$abi/libc++_shared.so" "$dst/"
done
JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home" \
  mars/gradlew -p mars --no-daemon :libraries:mars_android_sdk:assembleRelease
```

然后使用各样例目录中的 Gradle Wrapper 构建。生成目录不纳入版本控制；缺少 AAR 或 API 16 的 `libmarsxlog.so` 时应先执行以上步骤。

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
