# android · 文件依赖与职责

[分卷索引与口径](index.md) · [类型与字段](android-types.md)

## samples/android · Android 平台适配

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4484|[`samples/android/.gitignore`](../../../samples/android/.gitignore)|工程文件：忽略本地构建输出|—|—|

## samples/android/marsSampleChat · Android 平台适配 / 聊天客户端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4485|[`samples/android/marsSampleChat/.gitignore`](../../../samples/android/marsSampleChat/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4486|[`samples/android/marsSampleChat/README.md`](../../../samples/android/marsSampleChat/README.md)|说明文档：marsSampleChat|`4498`、`4499`、`4501`、`4503`、`4504`、`4505`、`4507`、`4511`、`4512`、`4524`、`4525`、`4526`、`4627`、`4629`、`4632`、`4633`|`0011`|

## samples/android/marsSampleChat/app · Android 平台适配 / 聊天客户端 / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4487|[`samples/android/marsSampleChat/app/.gitignore`](../../../samples/android/marsSampleChat/app/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4488|[`samples/android/marsSampleChat/app/build.gradle`](../../../samples/android/marsSampleChat/app/build.gradle)|构建配置：build|`com.android.support.test:rules:0.5`、`com.android.support.test:runner:0.5`、`com.android.support:appcompat-v7:26.1.0`、`com.android.support:cardview-v7:26.1.0`、`com.android.support:design:26.1.0`、`com.android.support:support-v4:26.1.0`、`com.google.code.gson:gson:2.8.5`、`com.google.protobuf:protobuf-lite:3.0.0`、`com.squareup.okhttp3:okhttp:3.12.13`|`0012`、`4612`|
|4489|[`samples/android/marsSampleChat/app/proguard-rules.pro`](../../../samples/android/marsSampleChat/app/proguard-rules.pro)|混淆规则：proguard-rules|—|—|
|4490|[`samples/android/marsSampleChat/app/release.jks`](../../../samples/android/marsSampleChat/app/release.jks)|工程文件：release|—|—|

## samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample · Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4491|[`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java)|Java 类型：设备端本地对照测试|`android.support.test.filters.LargeTest`、`android.support.test.runner.AndroidJUnit4`、`android.util.Log`、`com.tencent.mars.sample.proto.Main`、`java.util.concurrent.CountDownLatch`、`java.util.concurrent.TimeUnit`、`okhttp3.MediaType`、`okhttp3.OkHttpClient`、`okhttp3.Request`、`okhttp3.RequestBody`、`okhttp3.Response`、`org.junit.Assert.assertEquals`、`org.junit.Assert.assertTrue`、`org.junit.Test`、`org.junit.runner.RunWith`、`4627`、`4629`|—|
|4492|[`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java)|Java 类型：MarsServiceProxyTest|`android.support.test.filters.LargeTest`、`android.support.test.runner.AndroidJUnit4`、`com.google.gson.JsonObject`、`com.tencent.mars.xlog.Log`、`java.util.concurrent.TimeUnit`、`org.hamcrest.CoreMatchers.is`、`org.hamcrest.CoreMatchers.not`、`org.hamcrest.MatcherAssert.assertThat`、`org.junit.Before`、`org.junit.Test`、`org.junit.runner.RunWith`、`4624`、`4626`、`4627`、`4628`|`4494`|
|4493|[`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/StnJniCompatibilityTest.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/StnJniCompatibilityTest.java)|Java 类型：验证两代回调签名|`android.support.test.runner.AndroidJUnit4`、`java.io.ByteArrayOutputStream`、`java.lang.reflect.InvocationHandler`、`java.lang.reflect.Method`、`java.lang.reflect.Proxy`、`3096`、`org.junit.Assert.assertEquals`、`org.junit.Assert.assertTrue`、`org.junit.Test`、`org.junit.runner.RunWith`|—|

## samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/suite · Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试 / suite

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4494|[`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/suite/UnitTestSuite.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/suite/UnitTestSuite.java)|Java 类型：UnitTestSuite|`org.junit.runner.RunWith`、`org.junit.runners.Suite`、`4492`|—|

## samples/android/marsSampleChat/app/src/main · Android 平台适配 / 聊天客户端 / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4495|[`samples/android/marsSampleChat/app/src/main/AndroidManifest.xml`](../../../samples/android/marsSampleChat/app/src/main/AndroidManifest.xml)|XML 定义：AndroidManifest|—|—|
|4496|[`samples/android/marsSampleChat/app/src/main/ic_launcher-web.png`](../../../samples/android/marsSampleChat/app/src/main/ic_launcher-web.png)|图像资源：ic_launcher-web|—|—|

## samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample · Android 平台适配 / 聊天客户端 / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4497|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/AppCompatPreferenceActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/AppCompatPreferenceActivity.java)|Java 类型：AppCompatPreferenceActivity|`android.content.res.Configuration`、`android.os.Bundle`、`android.preference.PreferenceActivity`、`android.support.annotation.LayoutRes`、`android.support.annotation.Nullable`、`android.support.v7.app.ActionBar`、`android.support.v7.app.AppCompatDelegate`、`android.support.v7.widget.Toolbar`、`android.view.MenuInflater`、`android.view.View`、`android.view.ViewGroup`|`4502`|
|4498|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java)|Java 类型：Conversation|`android.databinding.BaseObservable`、`android.databinding.Bindable`|`4486`、`4499`、`4500`|
|4499|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java)|Java 类型：展示话题列表|`android.Manifest`、`android.content.Intent`、`android.content.pm.PackageManager`、`android.os.Bundle`、`android.support.annotation.NonNull`、`android.support.v4.app.ActivityCompat`、`android.support.v4.content.ContextCompat`、`android.support.v4.widget.SwipeRefreshLayout`、`android.support.v7.app.AlertDialog`、`android.support.v7.app.AppCompatActivity`、`android.support.v7.widget.DefaultItemAnimator`、`android.support.v7.widget.LinearLayoutManager`、`android.support.v7.widget.RecyclerView`、`android.support.v7.widget.Toolbar`、`android.view.Menu`、`android.view.MenuItem`、`android.view.View`、`android.widget.ProgressBar`、`android.widget.TextView`、`com.tencent.mars.sample.proto.Main`、`com.tencent.mars.xlog.Log`、`java.util.LinkedList`、`java.util.List`、`4498`、`4500`、`4503`、`4511`、`4516`、`4520`、`4521`、`4522`、`4621`、`4627`、`4629`|`4486`|
|4500|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java)|Java 类型：ConversationListAdapter|`android.databinding.DataBindingUtil`、`android.support.v7.widget.RecyclerView`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`com.tencent.mars.sample.databinding.ItemConversationBinding`、`java.util.ArrayList`、`java.util.List`、`4498`|`4499`|
|4501|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java)|Java 类型：应用配置和回调注入|`android.app.ActivityManager`、`android.app.Application`、`android.content.Context`、`android.os.Environment`、`com.tencent.mars.xlog.Log`、`com.tencent.mars.xlog.Xlog`、`java.util.Random`、`3084`、`3096`、`4508`、`4627`、`4632`、`4633`、`4634`、`4635`|`4486`、`4503`、`4504`、`4507`、`4512`|
|4502|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java)|Java 类型：SettingsActivity|`android.annotation.TargetApi`、`android.content.Context`、`android.content.Intent`、`android.content.res.Configuration`、`android.media.Ringtone`、`android.media.RingtoneManager`、`android.net.Uri`、`android.os.Build`、`android.os.Bundle`、`android.preference.ListPreference`、`android.preference.Preference`、`android.preference.PreferenceActivity`、`android.preference.PreferenceFragment`、`android.preference.PreferenceManager`、`android.preference.RingtonePreference`、`android.support.v7.app.ActionBar`、`android.text.TextUtils`、`android.view.MenuItem`、`java.util.List`、`4497`|—|

## samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat · Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4503|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java)|Java 类型：ChatActivity|`android.content.DialogInterface`、`android.content.Intent`、`android.os.Bundle`、`android.support.v7.app.AlertDialog`、`android.support.v7.app.AppCompatActivity`、`android.support.v7.widget.Toolbar`、`android.text.Editable`、`android.text.InputFilter`、`android.text.TextWatcher`、`android.view.View`、`android.view.View.OnClickListener`、`android.view.WindowManager`、`android.widget.Button`、`android.widget.EditText`、`android.widget.ListView`、`android.widget.TextView`、`com.tencent.mars.sample.R`、`java.util.Observable`、`java.util.Observer`、`4501`、`4504`、`4505`、`4506`、`4507`、`4508`、`4509`、`4521`、`4522`、`4627`|`4486`、`4499`、`4504`|
|4504|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java)|Java 类型：维护内存消息|`android.content.BroadcastReceiver`、`android.content.Context`、`android.content.Intent`、`android.content.IntentFilter`、`java.text.SimpleDateFormat`、`java.util.ArrayList`、`java.util.Date`、`java.util.List`、`java.util.Observable`、`java.util.concurrent.ConcurrentHashMap`、`4501`、`4503`、`4505`、`4520`|`4486`、`4503`|
|4505|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java)|Java 类型：ChatMsgEntity|—|`4486`、`4503`、`4504`、`4506`|
|4506|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java)|Java 类型：ChatMsgViewAdapter|`android.content.Context`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.BaseAdapter`、`android.widget.TextView`、`com.tencent.mars.sample.R`、`java.util.List`、`4505`|`4503`|
|4507|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java)|Java 类型：封装仅长链发送的文本消息|`android.os.Handler`、`android.os.Looper`、`com.tencent.mars.sample.chat.proto.Chat`、`com.tencent.mars.sample.proto.Main`、`4501`、`4624`、`4629`|`4486`、`4503`|

## samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core · Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4508|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java)|Java 类型：ActivityEvent|`android.app.Activity`、`android.content.Context`、`android.content.Intent`、`android.content.pm.ActivityInfo`、`android.content.pm.PackageManager`、`com.tencent.mars.xlog.Log`、`java.util.HashMap`、`java.util.Map`、`4509`|`4501`、`4503`、`4509`|
|4509|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEventConnection.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEventConnection.java)|Java 类型：ActivityEventConnection|`java.lang.annotation.ElementType`、`java.lang.annotation.Retention`、`java.lang.annotation.RetentionPolicy`、`java.lang.annotation.Target`、`4508`|`4503`、`4508`|
|4510|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/BusinessHandler.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/BusinessHandler.java)|Java 类型：BusinessHandler|`4630`|`4511`、`4512`、`4513`|
|4511|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java)|Java 类型：MainService|`java.util.concurrent.LinkedBlockingQueue`、`4510`、`4512`、`4513`、`4630`、`4631`|`4486`、`4499`|
|4512|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MessageHandler.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MessageHandler.java)|Java 类型：MessageHandler|`android.content.Intent`、`com.tencent.mars.xlog.Log`、`4177`、`4501`、`4510`、`4520`、`4630`|`4486`、`4511`|
|4513|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java)|Java 类型：StatisticHandler|`com.google.gson.Gson`、`com.tencent.mars.xlog.Log`、`java.nio.charset.Charset`、`java.util.concurrent.LinkedBlockingDeque`、`3094`、`3098`、`4510`、`4621`、`4630`|`4511`、`4515`、`4517`、`4519`|

## samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/databinding · Android 平台适配 / 聊天客户端 / 应用工程 / 视图绑定

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4514|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/databinding/CustomDataBinding.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/databinding/CustomDataBinding.java)|Java 类型：CustomDataBinding|`android.databinding.BindingAdapter`、`android.databinding.BindingConversion`、`android.text.Editable`、`android.text.TextWatcher`、`android.widget.EditText`、`com.tencent.mars.sample.R`、`4523`|—|

## samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic · Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4515|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/FlowReportFragment.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/FlowReportFragment.java)|Java 类型：FlowReportFragment|`android.content.Context`、`android.os.Bundle`、`android.support.annotation.Nullable`、`android.support.v4.app.Fragment`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.TextView`、`com.tencent.mars.sample.R`、`4513`|`4516`|
|4516|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java)|Java 类型：ReportDisplayActivity|`android.os.Bundle`、`android.support.v4.app.FragmentManager`、`android.support.v4.app.FragmentTransaction`、`android.support.v7.app.AppCompatActivity`、`android.support.v7.widget.Toolbar`、`android.widget.RadioButton`、`android.widget.RadioGroup`、`com.tencent.mars.sample.R`、`4515`、`4517`、`4519`、`4521`、`4522`、`4627`|`4499`|
|4517|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java)|Java 类型：SdtReportFragment|`android.content.Context`、`android.os.Bundle`、`android.support.annotation.Nullable`、`android.support.v4.app.Fragment`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.ListView`、`com.tencent.mars.sample.R`、`java.util.ArrayList`、`java.util.concurrent.LinkedBlockingDeque`、`3092`、`3094`、`4513`、`4518`、`4519`|`4516`|
|4518|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java)|Java 类型：StatisticsAdapter|`android.content.Context`、`android.graphics.Color`、`android.view.Gravity`、`android.view.View`、`android.view.ViewGroup`、`android.widget.BaseAdapter`、`android.widget.ImageView`、`android.widget.LinearLayout`、`android.widget.TextView`、`java.util.List`|`4517`、`4519`|
|4519|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java)|Java 类型：TaskReportFragment|`android.content.Context`、`android.os.Bundle`、`android.support.annotation.Nullable`、`android.support.v4.app.Fragment`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.ListView`、`com.tencent.mars.sample.R`、`java.util.ArrayList`、`java.util.concurrent.LinkedBlockingDeque`、`3098`、`4513`、`4518`|`4516`、`4517`|

## samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils · Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4520|[`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java)|Java 类型：Constants|—|`4499`、`4504`、`4512`|

## samples/android/marsSampleChat/app/src/main/java/utils/bindsimple · Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 / 属性绑定

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4521|[`samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindSimple.java`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindSimple.java)|Java 类型：BindSimple|`android.app.Activity`、`android.content.res.Resources`、`android.view.View`、`java.lang.reflect.Field`、`4522`|`4499`、`4503`、`4516`|
|4522|[`samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindView.java`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindView.java)|Java 类型：BindView|`java.lang.annotation.Retention`、`java.lang.annotation.RetentionPolicy`|`4499`、`4503`、`4516`、`4521`|
|4523|[`samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindableString.java`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindableString.java)|Java 类型：BindableString|`android.annotation.TargetApi`、`android.databinding.BaseObservable`、`android.os.Build`、`java.util.Objects`|`4514`|

## samples/android/marsSampleChat/app/src/main/proto · Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4524|[`samples/android/marsSampleChat/app/src/main/proto/chat.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto)|消息契约：发信请求与响应|—|`4486`|
|4525|[`samples/android/marsSampleChat/app/src/main/proto/main.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto)|消息契约：HelloRequest|—|`4486`|
|4526|[`samples/android/marsSampleChat/app/src/main/proto/messagepush.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/messagepush.proto)|消息契约：话题推送载荷|—|`4486`|
|4527|[`samples/android/marsSampleChat/app/src/main/proto/topic.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/topic.proto)|消息契约：TopicRequest|—|—|

## samples/android/marsSampleChat/app/src/main/res/drawable-hdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / drawable-hdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4528|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatfrom_bg_focused.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatfrom_bg_focused.9.png)|图像资源：chatfrom_bg_focused.9|—|—|
|4529|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatfrom_bg_normal.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatfrom_bg_normal.9.png)|图像资源：chatfrom_bg_normal.9|—|—|
|4530|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatfrom_bg_pressed.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatfrom_bg_pressed.9.png)|图像资源：chatfrom_bg_pressed.9|—|—|
|4531|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatto_bg_focused.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatto_bg_focused.9.png)|图像资源：chatto_bg_focused.9|—|—|
|4532|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatto_bg_normal.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatto_bg_normal.9.png)|图像资源：chatto_bg_normal.9|—|—|
|4533|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatto_bg_pressed.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/chatto_bg_pressed.9.png)|图像资源：chatto_bg_pressed.9|—|—|
|4534|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/edittext1.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/edittext1.9.png)|图像资源：edittext1.9|—|—|
|4535|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/ic_info_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/ic_info_black_24dp.png)|图像资源：ic_info_black_24dp|—|—|
|4536|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/ic_notifications_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/ic_notifications_black_24dp.png)|图像资源：ic_notifications_black_24dp|—|—|
|4537|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/ic_sync_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/ic_sync_black_24dp.png)|图像资源：ic_sync_black_24dp|—|—|
|4538|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/icon.jpg`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/icon.jpg)|工程文件：icon|—|—|
|4539|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/layout_bg1.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/layout_bg1.9.png)|图像资源：layout_bg1.9|—|—|
|4540|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mini_avatar_shadow.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mini_avatar_shadow.png)|图像资源：mini_avatar_shadow|—|—|
|4541|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mm_title_back_focused.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mm_title_back_focused.9.png)|图像资源：mm_title_back_focused.9|—|—|
|4542|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mm_title_back_normal.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mm_title_back_normal.9.png)|图像资源：mm_title_back_normal.9|—|—|
|4543|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mm_title_back_pressed.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mm_title_back_pressed.9.png)|图像资源：mm_title_back_pressed.9|—|—|
|4544|[`samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mmtitle_bg.9.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-hdpi/mmtitle_bg.9.png)|图像资源：mmtitle_bg.9|—|—|

## samples/android/marsSampleChat/app/src/main/res/drawable-mdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / drawable-mdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4545|[`samples/android/marsSampleChat/app/src/main/res/drawable-mdpi/ic_info_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-mdpi/ic_info_black_24dp.png)|图像资源：ic_info_black_24dp|—|—|
|4546|[`samples/android/marsSampleChat/app/src/main/res/drawable-mdpi/ic_notifications_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-mdpi/ic_notifications_black_24dp.png)|图像资源：ic_notifications_black_24dp|—|—|
|4547|[`samples/android/marsSampleChat/app/src/main/res/drawable-mdpi/ic_sync_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-mdpi/ic_sync_black_24dp.png)|图像资源：ic_sync_black_24dp|—|—|

## samples/android/marsSampleChat/app/src/main/res/drawable-xhdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / drawable-xhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4548|[`samples/android/marsSampleChat/app/src/main/res/drawable-xhdpi/ic_info_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xhdpi/ic_info_black_24dp.png)|图像资源：ic_info_black_24dp|—|—|
|4549|[`samples/android/marsSampleChat/app/src/main/res/drawable-xhdpi/ic_notifications_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xhdpi/ic_notifications_black_24dp.png)|图像资源：ic_notifications_black_24dp|—|—|
|4550|[`samples/android/marsSampleChat/app/src/main/res/drawable-xhdpi/ic_sync_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xhdpi/ic_sync_black_24dp.png)|图像资源：ic_sync_black_24dp|—|—|

## samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / drawable-xxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4551|[`samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/ic_info_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/ic_info_black_24dp.png)|图像资源：ic_info_black_24dp|—|—|
|4552|[`samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/ic_notifications_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/ic_notifications_black_24dp.png)|图像资源：ic_notifications_black_24dp|—|—|
|4553|[`samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/ic_sync_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/ic_sync_black_24dp.png)|图像资源：ic_sync_black_24dp|—|—|
|4554|[`samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/main_menu_selector.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xxhdpi/main_menu_selector.xml)|XML 定义：main_menu_selector|—|—|

## samples/android/marsSampleChat/app/src/main/res/drawable-xxxhdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / drawable-xxxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4555|[`samples/android/marsSampleChat/app/src/main/res/drawable-xxxhdpi/ic_info_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xxxhdpi/ic_info_black_24dp.png)|图像资源：ic_info_black_24dp|—|—|
|4556|[`samples/android/marsSampleChat/app/src/main/res/drawable-xxxhdpi/ic_notifications_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xxxhdpi/ic_notifications_black_24dp.png)|图像资源：ic_notifications_black_24dp|—|—|
|4557|[`samples/android/marsSampleChat/app/src/main/res/drawable-xxxhdpi/ic_sync_black_24dp.png`](../../../samples/android/marsSampleChat/app/src/main/res/drawable-xxxhdpi/ic_sync_black_24dp.png)|图像资源：ic_sync_black_24dp|—|—|

## samples/android/marsSampleChat/app/src/main/res/drawable · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / 图形资源

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4558|[`samples/android/marsSampleChat/app/src/main/res/drawable/chatfrom_bg.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/chatfrom_bg.xml)|XML 定义：chatfrom_bg|—|—|
|4559|[`samples/android/marsSampleChat/app/src/main/res/drawable/chatto_bg.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/chatto_bg.xml)|XML 定义：chatto_bg|—|—|
|4560|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_info_black_24dp.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_info_black_24dp.xml)|XML 定义：ic_info_black_24dp|—|—|
|4561|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_camera.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_camera.xml)|XML 定义：ic_menu_camera|—|—|
|4562|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_gallery.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_gallery.xml)|XML 定义：ic_menu_gallery|—|—|
|4563|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_manage.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_manage.xml)|XML 定义：ic_menu_manage|—|—|
|4564|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_send.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_send.xml)|XML 定义：ic_menu_send|—|—|
|4565|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_share.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_share.xml)|XML 定义：ic_menu_share|—|—|
|4566|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_slideshow.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_menu_slideshow.xml)|XML 定义：ic_menu_slideshow|—|—|
|4567|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_notifications_black_24dp.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_notifications_black_24dp.xml)|XML 定义：ic_notifications_black_24dp|—|—|
|4568|[`samples/android/marsSampleChat/app/src/main/res/drawable/ic_sync_black_24dp.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/ic_sync_black_24dp.xml)|XML 定义：ic_sync_black_24dp|—|—|
|4569|[`samples/android/marsSampleChat/app/src/main/res/drawable/selector_btn_back.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/selector_btn_back.xml)|XML 定义：selector_btn_back|—|—|
|4570|[`samples/android/marsSampleChat/app/src/main/res/drawable/side_nav_bar.xml`](../../../samples/android/marsSampleChat/app/src/main/res/drawable/side_nav_bar.xml)|XML 定义：side_nav_bar|—|—|

## samples/android/marsSampleChat/app/src/main/res/layout · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / 视图布局

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4571|[`samples/android/marsSampleChat/app/src/main/res/layout/activity_chat.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/activity_chat.xml)|XML 定义：activity_chat|—|—|
|4572|[`samples/android/marsSampleChat/app/src/main/res/layout/activity_conversation.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/activity_conversation.xml)|XML 定义：activity_conversation|—|—|
|4573|[`samples/android/marsSampleChat/app/src/main/res/layout/activity_report_display.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/activity_report_display.xml)|XML 定义：activity_report_display|—|—|
|4574|[`samples/android/marsSampleChat/app/src/main/res/layout/app_bar_conversation.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/app_bar_conversation.xml)|XML 定义：app_bar_conversation|—|—|
|4575|[`samples/android/marsSampleChat/app/src/main/res/layout/chatting_item_msg_text_left.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/chatting_item_msg_text_left.xml)|XML 定义：chatting_item_msg_text_left|—|—|
|4576|[`samples/android/marsSampleChat/app/src/main/res/layout/chatting_item_msg_text_right.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/chatting_item_msg_text_right.xml)|XML 定义：chatting_item_msg_text_right|—|—|
|4577|[`samples/android/marsSampleChat/app/src/main/res/layout/content_conversation.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/content_conversation.xml)|XML 定义：content_conversation|—|—|
|4578|[`samples/android/marsSampleChat/app/src/main/res/layout/fragment_flowreport.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/fragment_flowreport.xml)|XML 定义：fragment_flowreport|—|—|
|4579|[`samples/android/marsSampleChat/app/src/main/res/layout/fragment_sdt_report.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/fragment_sdt_report.xml)|XML 定义：fragment_sdt_report|—|—|
|4580|[`samples/android/marsSampleChat/app/src/main/res/layout/fragment_taskreport.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/fragment_taskreport.xml)|XML 定义：fragment_taskreport|—|—|
|4581|[`samples/android/marsSampleChat/app/src/main/res/layout/item_conversation.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/item_conversation.xml)|XML 定义：item_conversation|—|—|
|4582|[`samples/android/marsSampleChat/app/src/main/res/layout/nav_header_conversation.xml`](../../../samples/android/marsSampleChat/app/src/main/res/layout/nav_header_conversation.xml)|XML 定义：nav_header_conversation|—|—|

## samples/android/marsSampleChat/app/src/main/res/menu · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / menu

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4583|[`samples/android/marsSampleChat/app/src/main/res/menu/activity_conversation_drawer.xml`](../../../samples/android/marsSampleChat/app/src/main/res/menu/activity_conversation_drawer.xml)|XML 定义：activity_conversation_drawer|—|—|
|4584|[`samples/android/marsSampleChat/app/src/main/res/menu/conversation.xml`](../../../samples/android/marsSampleChat/app/src/main/res/menu/conversation.xml)|XML 定义：conversation|—|—|
|4585|[`samples/android/marsSampleChat/app/src/main/res/menu/menu_main.xml`](../../../samples/android/marsSampleChat/app/src/main/res/menu/menu_main.xml)|XML 定义：menu_main|—|—|

## samples/android/marsSampleChat/app/src/main/res/mipmap-hdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / mipmap-hdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4586|[`samples/android/marsSampleChat/app/src/main/res/mipmap-hdpi/ic_launcher.png`](../../../samples/android/marsSampleChat/app/src/main/res/mipmap-hdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/marsSampleChat/app/src/main/res/mipmap-mdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / mipmap-mdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4587|[`samples/android/marsSampleChat/app/src/main/res/mipmap-mdpi/ic_launcher.png`](../../../samples/android/marsSampleChat/app/src/main/res/mipmap-mdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/marsSampleChat/app/src/main/res/mipmap-xhdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / mipmap-xhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4588|[`samples/android/marsSampleChat/app/src/main/res/mipmap-xhdpi/ic_launcher.png`](../../../samples/android/marsSampleChat/app/src/main/res/mipmap-xhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/marsSampleChat/app/src/main/res/mipmap-xxhdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / mipmap-xxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4589|[`samples/android/marsSampleChat/app/src/main/res/mipmap-xxhdpi/ic_launcher.png`](../../../samples/android/marsSampleChat/app/src/main/res/mipmap-xxhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/marsSampleChat/app/src/main/res/mipmap-xxxhdpi · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / mipmap-xxxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4590|[`samples/android/marsSampleChat/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png`](../../../samples/android/marsSampleChat/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/marsSampleChat/app/src/main/res/values-v21 · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / values-v21

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4591|[`samples/android/marsSampleChat/app/src/main/res/values-v21/styles.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values-v21/styles.xml)|XML 定义：styles|—|—|

## samples/android/marsSampleChat/app/src/main/res/values-w820dp · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / values-w820dp

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4592|[`samples/android/marsSampleChat/app/src/main/res/values-w820dp/dimens.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values-w820dp/dimens.xml)|XML 定义：dimens|—|—|

## samples/android/marsSampleChat/app/src/main/res/values · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / 资源常量

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4593|[`samples/android/marsSampleChat/app/src/main/res/values/colors.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values/colors.xml)|XML 定义：colors|—|—|
|4594|[`samples/android/marsSampleChat/app/src/main/res/values/dimens.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values/dimens.xml)|XML 定义：dimens|—|—|
|4595|[`samples/android/marsSampleChat/app/src/main/res/values/drawables.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values/drawables.xml)|XML 定义：drawables|—|—|
|4596|[`samples/android/marsSampleChat/app/src/main/res/values/ids.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values/ids.xml)|XML 定义：ids|—|—|
|4597|[`samples/android/marsSampleChat/app/src/main/res/values/strings.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values/strings.xml)|XML 定义：strings|—|—|
|4598|[`samples/android/marsSampleChat/app/src/main/res/values/styles.xml`](../../../samples/android/marsSampleChat/app/src/main/res/values/styles.xml)|XML 定义：styles|—|—|

## samples/android/marsSampleChat/app/src/main/res/xml · Android 平台适配 / 聊天客户端 / 应用工程 / 界面资源 / xml

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4599|[`samples/android/marsSampleChat/app/src/main/res/xml/pref_data_sync.xml`](../../../samples/android/marsSampleChat/app/src/main/res/xml/pref_data_sync.xml)|XML 定义：pref_data_sync|—|—|
|4600|[`samples/android/marsSampleChat/app/src/main/res/xml/pref_general.xml`](../../../samples/android/marsSampleChat/app/src/main/res/xml/pref_general.xml)|XML 定义：pref_general|—|—|
|4601|[`samples/android/marsSampleChat/app/src/main/res/xml/pref_headers.xml`](../../../samples/android/marsSampleChat/app/src/main/res/xml/pref_headers.xml)|XML 定义：pref_headers|—|—|
|4602|[`samples/android/marsSampleChat/app/src/main/res/xml/pref_notification.xml`](../../../samples/android/marsSampleChat/app/src/main/res/xml/pref_notification.xml)|XML 定义：pref_notification|—|—|

## samples/android/marsSampleChat · Android 平台适配 / 聊天客户端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4603|[`samples/android/marsSampleChat/build.gradle`](../../../samples/android/marsSampleChat/build.gradle)|构建配置：build|`com.android.tools.build:gradle:4.1.0`、`com.github.dcendents:android-maven-gradle-plugin:2.1`、`com.google.protobuf:protobuf-gradle-plugin:0.8.8`|`0012`|
|4604|[`samples/android/marsSampleChat/checkstyle.xml`](../../../samples/android/marsSampleChat/checkstyle.xml)|XML 定义：checkstyle|—|—|
|4605|[`samples/android/marsSampleChat/gradle.properties`](../../../samples/android/marsSampleChat/gradle.properties)|属性配置：gradle|—|—|

## samples/android/marsSampleChat/gradle · Android 平台适配 / 聊天客户端 / 构建与发布

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4606|[`samples/android/marsSampleChat/gradle/WeChatNativeDepend.gradle`](../../../samples/android/marsSampleChat/gradle/WeChatNativeDepend.gradle)|构建配置：WeChatNativeDepend|—|—|
|4607|[`samples/android/marsSampleChat/gradle/WeChatPublish.gradle`](../../../samples/android/marsSampleChat/gradle/WeChatPublish.gradle)|构建配置：WeChatPublish|—|—|

## samples/android/marsSampleChat/gradle/wrapper · Android 平台适配 / 聊天客户端 / 构建与发布 / Gradle 引导

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4608|[`samples/android/marsSampleChat/gradle/wrapper/gradle-wrapper.jar`](../../../samples/android/marsSampleChat/gradle/wrapper/gradle-wrapper.jar)|Java 归档：gradle-wrapper|—|—|
|4609|[`samples/android/marsSampleChat/gradle/wrapper/gradle-wrapper.properties`](../../../samples/android/marsSampleChat/gradle/wrapper/gradle-wrapper.properties)|属性配置：gradle-wrapper|—|—|

## samples/android/marsSampleChat · Android 平台适配 / 聊天客户端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4610|[`samples/android/marsSampleChat/gradlew`](../../../samples/android/marsSampleChat/gradlew)|工程文件：gradlew|—|—|
|4611|[`samples/android/marsSampleChat/gradlew.bat`](../../../samples/android/marsSampleChat/gradlew.bat)|批处理：gradlew|—|—|
|4612|[`samples/android/marsSampleChat/settings.gradle`](../../../samples/android/marsSampleChat/settings.gradle)|构建配置：settings|`4488`、`4614`|—|

## samples/android/marsSampleChat/wrapper · Android 平台适配 / 聊天客户端 / 服务封装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4613|[`samples/android/marsSampleChat/wrapper/.gitignore`](../../../samples/android/marsSampleChat/wrapper/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4614|[`samples/android/marsSampleChat/wrapper/build.gradle`](../../../samples/android/marsSampleChat/wrapper/build.gradle)|构建配置：build|`com.google.code.gson:gson:2.8.5`、`com.google.protobuf:protobuf-lite:3.0.0`|`4612`|
|4615|[`samples/android/marsSampleChat/wrapper/gradle.properties`](../../../samples/android/marsSampleChat/wrapper/gradle.properties)|属性配置：gradle|—|—|
|4616|[`samples/android/marsSampleChat/wrapper/proguard-rules.pro`](../../../samples/android/marsSampleChat/wrapper/proguard-rules.pro)|混淆规则：proguard-rules|—|—|

## samples/android/marsSampleChat/wrapper/src/main · Android 平台适配 / 聊天客户端 / 服务封装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4617|[`samples/android/marsSampleChat/wrapper/src/main/AndroidManifest.xml`](../../../samples/android/marsSampleChat/wrapper/src/main/AndroidManifest.xml)|XML 定义：AndroidManifest|—|—|

## samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote · Android 平台适配 / 聊天客户端 / 服务封装 / Binder 接口 / 跨进程代理与任务包装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4618|[`samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsPushMessageFilter.aidl`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsPushMessageFilter.aidl)|IPC 契约：MarsPushMessageFilter|—|`4619`、`4627`、`4633`、`4636`|
|4619|[`samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsService.aidl`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsService.aidl)|IPC 契约：MarsService|`4618`、`4620`|`4627`、`4633`、`4636`|
|4620|[`samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsTaskWrapper.aidl`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsTaskWrapper.aidl)|IPC 契约：MarsTaskWrapper|—|`4619`、`4625`、`4627`、`4633`、`4636`|

## samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print · Android 平台适配 / 聊天客户端 / 服务封装 / 辅助工具 / print

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4621|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java)|Java 类型：BaseConstants|—|`4499`、`4513`、`4636`|
|4622|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BundleFormat.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BundleFormat.java)|Java 类型：BundleFormat|`android.os.Bundle`、`java.util.Set`|`4625`|
|4623|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java)|Java 类型：MemoryDump|—|`4626`、`4629`|

## samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper · Android 平台适配 / 聊天客户端 / 服务封装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4624|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/TaskProperty.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/TaskProperty.java)|Java 类型：TaskProperty|`java.lang.annotation.Documented`、`java.lang.annotation.ElementType`、`java.lang.annotation.Inherited`、`java.lang.annotation.Retention`、`java.lang.annotation.RetentionPolicy`、`java.lang.annotation.Target`|`4492`、`4507`、`4625`|

## samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote · Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4625|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/AbstractTaskWrapper.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/AbstractTaskWrapper.java)|Java 类型：AbstractTaskWrapper|`android.os.Bundle`、`4620`、`4622`、`4624`、`4628`|`4626`、`4629`|
|4626|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java)|Java 类型：JsonMarsTaskWrapper|`com.google.gson.JsonObject`、`com.google.gson.JsonParser`、`com.tencent.mars.xlog.Log`、`3096`、`4623`、`4625`|`4492`|
|4627|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java)|Java 类型：绑定服务并提交任务|`android.app.Service`、`android.content.ComponentName`、`android.content.Context`、`android.content.Intent`、`android.content.ServiceConnection`、`android.os.IBinder`、`android.os.Looper`、`android.os.RemoteException`、`com.tencent.mars.xlog.Log`、`java.util.concurrent.ConcurrentHashMap`、`java.util.concurrent.LinkedBlockingQueue`、`3084`、`4618`、`4619`、`4620`、`4628`、`4630`、`4631`|`4486`、`4491`、`4492`、`4499`、`4501`、`4503`、`4516`、`4678`|
|4628|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java)|Java 类型：MarsTaskProperty|—|`4492`、`4625`、`4627`、`4636`|
|4629|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java)|Java 类型：NanoMarsTaskWrapper|`com.google.protobuf.GeneratedMessageLite`、`com.tencent.mars.xlog.Log`、`3096`、`4623`、`4625`|`4486`、`4491`、`4499`、`4507`、`4678`|
|4630|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessage.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessage.java)|Java 类型：PushMessage|—|`4510`、`4511`、`4512`、`4513`、`4627`、`4631`|
|4631|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessageHandler.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessageHandler.java)|Java 类型：PushMessageHandler|`4630`|`4511`、`4627`|

## samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service · Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4632|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java)|Java 类型：DebugMarsServiceProfile|`4634`|`4486`、`4501`、`4633`|
|4633|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java)|Java 类型：服务进程启动和销毁|`android.app.Service`、`android.content.Intent`、`android.os.Bundle`、`android.os.Handler`、`android.os.IBinder`、`android.os.Looper`、`android.os.RemoteException`、`com.tencent.mars.xlog.Log`、`3082`、`3084`、`3092`、`3096`、`4618`、`4619`、`4620`、`4632`、`4634`、`4635`、`4636`|`4486`、`4501`|
|4634|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfile.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfile.java)|Java 类型：MarsServiceProfile|—|`4501`、`4632`、`4633`、`4635`、`4636`|
|4635|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfileFactory.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfileFactory.java)|Java 类型：MarsServiceProfileFactory|`4634`|`4501`、`4633`|
|4636|[`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java)|Java 类型：任务登记、序列化与结束回调|`android.content.Context`、`android.os.Bundle`、`android.os.RemoteException`、`com.tencent.mars.xlog.Log`、`java.io.ByteArrayOutputStream`、`java.io.File`、`java.io.IOException`、`java.nio.charset.Charset`、`java.util.ArrayList`、`java.util.Map`、`java.util.concurrent.ConcurrentHashMap`、`java.util.concurrent.ConcurrentLinkedQueue`、`3081`、`3084`、`3092`、`3096`、`4618`、`4619`、`4620`、`4621`、`4628`、`4634`|`4633`|

## samples/android/marsSampleChat/wrapper/src/main/res/values · Android 平台适配 / 聊天客户端 / 服务封装 / 界面资源 / 资源常量

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4637|[`samples/android/marsSampleChat/wrapper/src/main/res/values/strings.xml`](../../../samples/android/marsSampleChat/wrapper/src/main/res/values/strings.xml)|XML 定义：strings|—|—|

## samples/android/marsSampleChat · Android 平台适配 / 聊天客户端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4638|[`samples/android/marsSampleChat/真机调试与基准测试总结.md`](../../../samples/android/marsSampleChat/%E7%9C%9F%E6%9C%BA%E8%B0%83%E8%AF%95%E4%B8%8E%E5%9F%BA%E5%87%86%E6%B5%8B%E8%AF%95%E6%80%BB%E7%BB%93.md)|说明文档：marsSampleChat 真机调试与基准测试总结|—|—|

## samples/android/xlogSample · Android 平台适配 / 日志最小示例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4639|[`samples/android/xlogSample/.gitignore`](../../../samples/android/xlogSample/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4640|[`samples/android/xlogSample/README.md`](../../../samples/android/xlogSample/README.md)|说明文档：xlogSample|`4642`、`4646`、`4647`、`4648`、`4650`、`4651`、`4652`|`0011`|

## samples/android/xlogSample/app · Android 平台适配 / 日志最小示例 / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4641|[`samples/android/xlogSample/app/.gitignore`](../../../samples/android/xlogSample/app/.gitignore)|工程文件：忽略本地构建输出|—|—|
|4642|[`samples/android/xlogSample/app/build.gradle`](../../../samples/android/xlogSample/app/build.gradle)|构建配置：build|`com.android.support.test.espresso:espresso-core:2.2.2`、`com.android.support:appcompat-v7:26.1.0`、`junit:junit:4.12`|`0012`、`4640`、`4677`|
|4643|[`samples/android/xlogSample/app/proguard-rules.pro`](../../../samples/android/xlogSample/app/proguard-rules.pro)|混淆规则：proguard-rules|—|—|

## samples/android/xlogSample/app/src/androidTest/java/com/tencent/mars/xlogsample · Android 平台适配 / 日志最小示例 / 应用工程 / 设备测试 / xlogsample

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4644|[`samples/android/xlogSample/app/src/androidTest/java/com/tencent/mars/xlogsample/ExampleInstrumentedTest.java`](../../../samples/android/xlogSample/app/src/androidTest/java/com/tencent/mars/xlogsample/ExampleInstrumentedTest.java)|Java 类型：ExampleInstrumentedTest|`android.content.Context`、`android.support.test.InstrumentationRegistry`、`android.support.test.runner.AndroidJUnit4`、`org.junit.Assert.*`、`org.junit.Test`、`org.junit.runner.RunWith`|—|

## samples/android/xlogSample/app/src/main · Android 平台适配 / 日志最小示例 / 应用工程

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4645|[`samples/android/xlogSample/app/src/main/AndroidManifest.xml`](../../../samples/android/xlogSample/app/src/main/AndroidManifest.xml)|XML 定义：AndroidManifest|—|—|

## samples/android/xlogSample/app/src/main/java/com/tencent/mars/xlogsample · Android 平台适配 / 日志最小示例 / 应用工程 / xlogsample

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4646|[`samples/android/xlogSample/app/src/main/java/com/tencent/mars/xlogsample/MainActivity.java`](../../../samples/android/xlogSample/app/src/main/java/com/tencent/mars/xlogsample/MainActivity.java)|Java 类型：MainActivity|`android.os.Bundle`、`android.os.Environment`、`android.support.v7.app.AppCompatActivity`、`android.widget.TextView`、`com.tencent.mars.xlog.Log`、`com.tencent.mars.xlog.Xlog`|`4640`|

## samples/android/xlogSample/app/src/main/jni · Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4647|[`samples/android/xlogSample/app/src/main/jni/CMakeLists.txt`](../../../samples/android/xlogSample/app/src/main/jni/CMakeLists.txt)|CMake 目标与源文件装配|—|`4640`|

## samples/android/xlogSample/app/src/main/jni/export_include/xlogger · Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4648|[`samples/android/xlogSample/app/src/main/jni/export_include/xlogger/android_xlog.h`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/android_xlog.h)|头文件：__ComLogV|`2994`|`4640`|
|4649|[`samples/android/xlogSample/app/src/main/jni/export_include/xlogger/preprocessor.h`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/preprocessor.h)|头文件：_f1|—|`4650`|
|4650|[`samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h)|头文件：XLOGGER_STATIC_ASSERTION_FAILURE<true>|`assert.h`、`4649`、`4651`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`sys/cdefs.h`|`4640`|
|4651|[`samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h)|头文件：XLoggerInfo_t|`stdarg.h`、`stdint.h`、`sys/time.h`、`time.h`|`4640`、`4650`|

## samples/android/xlogSample/app/src/main/jni · Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4652|[`samples/android/xlogSample/app/src/main/jni/native-lib.cpp`](../../../samples/android/xlogSample/app/src/main/jni/native-lib.cpp)|C++ 实现：Java_com_tencent_mars_xlogsample_MainActivity_stringFromJNI|`jni.h`、`2983`、`2990`、`2994`、`string`|`4640`|

## samples/android/xlogSample/app/src/main/jniLibs/jni/arm64-v8a · Android 平台适配 / 日志最小示例 / 应用工程 / jniLibs / 托管与原生桥接 / arm64-v8a

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4653|[`samples/android/xlogSample/app/src/main/jniLibs/jni/arm64-v8a/libc++_shared.so`](../../../samples/android/xlogSample/app/src/main/jniLibs/jni/arm64-v8a/libc%2B%2B_shared.so)|工程文件：libc++_shared|—|—|
|4654|[`samples/android/xlogSample/app/src/main/jniLibs/jni/arm64-v8a/libmarsxlog.so`](../../../samples/android/xlogSample/app/src/main/jniLibs/jni/arm64-v8a/libmarsxlog.so)|工程文件：libmarsxlog|—|—|

## samples/android/xlogSample/app/src/main/jniLibs/jni/armeabi-v7a · Android 平台适配 / 日志最小示例 / 应用工程 / jniLibs / 托管与原生桥接 / armeabi-v7a

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4655|[`samples/android/xlogSample/app/src/main/jniLibs/jni/armeabi-v7a/libc++_shared.so`](../../../samples/android/xlogSample/app/src/main/jniLibs/jni/armeabi-v7a/libc%2B%2B_shared.so)|工程文件：libc++_shared|—|—|
|4656|[`samples/android/xlogSample/app/src/main/jniLibs/jni/armeabi-v7a/libmarsxlog.so`](../../../samples/android/xlogSample/app/src/main/jniLibs/jni/armeabi-v7a/libmarsxlog.so)|工程文件：libmarsxlog|—|—|

## samples/android/xlogSample/app/src/main/res/layout · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / 视图布局

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4657|[`samples/android/xlogSample/app/src/main/res/layout/activity_main.xml`](../../../samples/android/xlogSample/app/src/main/res/layout/activity_main.xml)|XML 定义：activity_main|—|—|

## samples/android/xlogSample/app/src/main/res/mipmap-hdpi · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / mipmap-hdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4658|[`samples/android/xlogSample/app/src/main/res/mipmap-hdpi/ic_launcher.png`](../../../samples/android/xlogSample/app/src/main/res/mipmap-hdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/xlogSample/app/src/main/res/mipmap-mdpi · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / mipmap-mdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4659|[`samples/android/xlogSample/app/src/main/res/mipmap-mdpi/ic_launcher.png`](../../../samples/android/xlogSample/app/src/main/res/mipmap-mdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/xlogSample/app/src/main/res/mipmap-xhdpi · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / mipmap-xhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4660|[`samples/android/xlogSample/app/src/main/res/mipmap-xhdpi/ic_launcher.png`](../../../samples/android/xlogSample/app/src/main/res/mipmap-xhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/xlogSample/app/src/main/res/mipmap-xxhdpi · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / mipmap-xxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4661|[`samples/android/xlogSample/app/src/main/res/mipmap-xxhdpi/ic_launcher.png`](../../../samples/android/xlogSample/app/src/main/res/mipmap-xxhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/xlogSample/app/src/main/res/mipmap-xxxhdpi · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / mipmap-xxxhdpi

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4662|[`samples/android/xlogSample/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png`](../../../samples/android/xlogSample/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png)|图像资源：ic_launcher|—|—|

## samples/android/xlogSample/app/src/main/res/values-w820dp · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / values-w820dp

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4663|[`samples/android/xlogSample/app/src/main/res/values-w820dp/dimens.xml`](../../../samples/android/xlogSample/app/src/main/res/values-w820dp/dimens.xml)|XML 定义：dimens|—|—|

## samples/android/xlogSample/app/src/main/res/values · Android 平台适配 / 日志最小示例 / 应用工程 / 界面资源 / 资源常量

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4664|[`samples/android/xlogSample/app/src/main/res/values/colors.xml`](../../../samples/android/xlogSample/app/src/main/res/values/colors.xml)|XML 定义：colors|—|—|
|4665|[`samples/android/xlogSample/app/src/main/res/values/dimens.xml`](../../../samples/android/xlogSample/app/src/main/res/values/dimens.xml)|XML 定义：dimens|—|—|
|4666|[`samples/android/xlogSample/app/src/main/res/values/strings.xml`](../../../samples/android/xlogSample/app/src/main/res/values/strings.xml)|XML 定义：strings|—|—|
|4667|[`samples/android/xlogSample/app/src/main/res/values/styles.xml`](../../../samples/android/xlogSample/app/src/main/res/values/styles.xml)|XML 定义：styles|—|—|

## samples/android/xlogSample/app/src/test/java/com/tencent/mars/xlogsample · Android 平台适配 / 日志最小示例 / 应用工程 / 单元测试 / xlogsample

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4668|[`samples/android/xlogSample/app/src/test/java/com/tencent/mars/xlogsample/ExampleUnitTest.java`](../../../samples/android/xlogSample/app/src/test/java/com/tencent/mars/xlogsample/ExampleUnitTest.java)|Java 类型：ExampleUnitTest|`org.junit.Assert.*`、`org.junit.Test`|—|

## samples/android/xlogSample · Android 平台适配 / 日志最小示例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4669|[`samples/android/xlogSample/build.gradle`](../../../samples/android/xlogSample/build.gradle)|构建配置：build|`com.android.tools.build:gradle:4.1.0`|—|
|4670|[`samples/android/xlogSample/gradle.properties`](../../../samples/android/xlogSample/gradle.properties)|属性配置：gradle|—|—|

## samples/android/xlogSample/gradle · Android 平台适配 / 日志最小示例 / 构建与发布

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4671|[`samples/android/xlogSample/gradle/WeChatNativeDepend.gradle`](../../../samples/android/xlogSample/gradle/WeChatNativeDepend.gradle)|构建配置：WeChatNativeDepend|—|—|
|4672|[`samples/android/xlogSample/gradle/WeChatPublish.gradle`](../../../samples/android/xlogSample/gradle/WeChatPublish.gradle)|构建配置：WeChatPublish|—|—|

## samples/android/xlogSample/gradle/wrapper · Android 平台适配 / 日志最小示例 / 构建与发布 / Gradle 引导

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4673|[`samples/android/xlogSample/gradle/wrapper/gradle-wrapper.jar`](../../../samples/android/xlogSample/gradle/wrapper/gradle-wrapper.jar)|Java 归档：gradle-wrapper|—|—|
|4674|[`samples/android/xlogSample/gradle/wrapper/gradle-wrapper.properties`](../../../samples/android/xlogSample/gradle/wrapper/gradle-wrapper.properties)|属性配置：gradle-wrapper|—|—|

## samples/android/xlogSample · Android 平台适配 / 日志最小示例

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|4675|[`samples/android/xlogSample/gradlew`](../../../samples/android/xlogSample/gradlew)|工程文件：gradlew|—|—|
|4676|[`samples/android/xlogSample/gradlew.bat`](../../../samples/android/xlogSample/gradlew.bat)|批处理：gradlew|—|—|
|4677|[`samples/android/xlogSample/settings.gradle`](../../../samples/android/xlogSample/settings.gradle)|构建配置：settings|`4642`|—|
