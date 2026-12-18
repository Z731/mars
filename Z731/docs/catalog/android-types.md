# android · 类型和成员对照

[分卷索引](index.md) · [文件依赖](android-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 4491 · [`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试。上游：—。下游：`android.support.test.filters.LargeTest`、`android.support.test.runner.AndroidJUnit4`、`android.util.Log`、`com.tencent.mars.sample.proto.Main`、`java.util.concurrent.CountDownLatch`、`java.util.concurrent.TimeUnit`、`okhttp3.MediaType`、`okhttp3.OkHttpClient`、`okhttp3.Request`、`okhttp3.RequestBody`、`okhttp3.Response`、`org.junit.Assert.assertEquals`、`org.junit.Assert.assertTrue`、`org.junit.Test`、`org.junit.runner.RunWith`、`4627`、`4629`。

### [`BenchMarkInstrumentedTest`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L30) · class_declaration

设备端本地对照测试；代表操作：`sendMarsTask`、`marsShortLinkBenchmark`、`okHttpBenchmark`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L34)|`String`|日志标签|4491|
|[`MARS_HOST`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L35)|`String`|`BenchMarkInstrumentedTest` 的成员，承载 `String`|4491|
|[`CGI_PATH`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L36)|`String`|`BenchMarkInstrumentedTest` 的成员，承载 `String`|4491|
|[`HTTP_URL`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L37)|`String`|`BenchMarkInstrumentedTest` 的成员，承载 `String`|4491|
|[`TARGET_SUCCESS`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L38)|`int`|`BenchMarkInstrumentedTest` 的成员，承载 `int`|4491|
|[`MAX_ATTEMPTS`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L39)|`int`|`BenchMarkInstrumentedTest` 的成员，承载 `int`|4491|
|[`marsDone`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L41)|`CountDownLatch`|`BenchMarkInstrumentedTest` 的成员，承载 `CountDownLatch`|4491|
|[`marsStart`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L42)|`long`|`BenchMarkInstrumentedTest` 的成员，承载 `long`|4491|
|[`marsTaskTime`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L43)|`long`|`BenchMarkInstrumentedTest` 的成员，承载 `long`|4491|
|[`marsCount`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L44)|`long`|`BenchMarkInstrumentedTest` 的成员，承载 `long`|4491|
|[`marsSuccess`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L45)|`long`|`BenchMarkInstrumentedTest` 的成员，承载 `long`|4491|
|[`marsSuccessTime`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L46)|`long`|`BenchMarkInstrumentedTest` 的成员，承载 `long`|4491|

### [`BenchMarkInstrumentedTest.HelloTaskWrapper`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/BenchMarkInstrumentedTest.java#L48) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试 · `BenchMarkInstrumentedTest.HelloTaskWrapper`；基类 / 接口：`extends NanoMarsTaskWrapper<Main.HelloRequest.Builder, Main.HelloResponse.Builder>`；代表操作：`HelloTaskWrapper`、`onPreEncode`、`onPostDecode`、`onTaskEnd`。

## 4492 · [`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试。上游：`4494`。下游：`android.support.test.filters.LargeTest`、`android.support.test.runner.AndroidJUnit4`、`com.google.gson.JsonObject`、`com.tencent.mars.xlog.Log`、`java.util.concurrent.TimeUnit`、`org.hamcrest.CoreMatchers.is`、`org.hamcrest.CoreMatchers.not`、`org.hamcrest.MatcherAssert.assertThat`、`org.junit.Before`、`org.junit.Test`、`org.junit.runner.RunWith`、`4624`、`4626`、`4627`、`4628`。

### [`MarsServiceProxyTest`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java#L26) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试 · `MarsServiceProxyTest`；代表操作：`setUp`、`testCancelBeforeSent`、`testCancelAfterSent`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java#L30)|`String`|日志标签|4492|

### [`MarsServiceProxyTest.TestJsonMarsTaskWrapper`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java#L32) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试 · `MarsServiceProxyTest.TestJsonMarsTaskWrapper`；基类 / 接口：`extends JsonMarsTaskWrapper`；代表操作：`TestJsonMarsTaskWrapper`、`onPreEncode`、`onPostDecode`、`onTaskEnd`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`text`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java#L38)|`String`|消息文本|4492|
|[`errType`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java#L39)|`int`|`MarsServiceProxyTest.TestJsonMarsTaskWrapper` 的成员，承载 `int`|4492|
|[`errCode`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/MarsServiceProxyTest.java#L40)|`int`|`MarsServiceProxyTest.TestJsonMarsTaskWrapper` 的成员，承载 `int`|4492|

## 4493 · [`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/StnJniCompatibilityTest.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/StnJniCompatibilityTest.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试。上游：—。下游：`android.support.test.runner.AndroidJUnit4`、`java.io.ByteArrayOutputStream`、`java.lang.reflect.InvocationHandler`、`java.lang.reflect.Method`、`java.lang.reflect.Proxy`、`3096`、`org.junit.Assert.assertEquals`、`org.junit.Assert.assertTrue`、`org.junit.Test`、`org.junit.runner.RunWith`。

### [`StnJniCompatibilityTest`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/StnJniCompatibilityTest.java#L18) · class_declaration

验证两代回调签名；代表操作：`verifyCallback`、`legacyCallbackRemainsSupported`、`sequenceCallbackReceivesSequenceIds`。

## 4494 · [`samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/suite/UnitTestSuite.java`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/suite/UnitTestSuite.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试 / suite。上游：—。下游：`org.junit.runner.RunWith`、`org.junit.runners.Suite`、`4492`。

### [`UnitTestSuite`](../../../samples/android/marsSampleChat/app/src/androidTest/java/com/tencent/mars/sample/suite/UnitTestSuite.java#L13) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 设备测试 / suite · `UnitTestSuite`；代表操作：—。

## 4497 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/AppCompatPreferenceActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/AppCompatPreferenceActivity.java)

Android 平台适配 / 聊天客户端 / 应用工程。上游：`4502`。下游：`android.content.res.Configuration`、`android.os.Bundle`、`android.preference.PreferenceActivity`、`android.support.annotation.LayoutRes`、`android.support.annotation.Nullable`、`android.support.v7.app.ActionBar`、`android.support.v7.app.AppCompatDelegate`、`android.support.v7.widget.Toolbar`、`android.view.MenuInflater`、`android.view.View`、`android.view.ViewGroup`。

### [`AppCompatPreferenceActivity`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/AppCompatPreferenceActivity.java#L33) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `AppCompatPreferenceActivity`；基类 / 接口：`extends PreferenceActivity`；代表操作：`onCreate`、`onPostCreate`、`getSupportActionBar`、`setSupportActionBar`、`getMenuInflater`、`setContentView`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`delegate`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/AppCompatPreferenceActivity.java#L35)|`AppCompatDelegate`|`AppCompatPreferenceActivity` 的成员，承载 `AppCompatDelegate`|4497|

## 4498 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java)

Android 平台适配 / 聊天客户端 / 应用工程。上游：`4486`、`4499`、`4500`。下游：`android.databinding.BaseObservable`、`android.databinding.Bindable`。

### [`Conversation`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java#L23) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `Conversation`；基类 / 接口：`extends BaseObservable`；代表操作：`getName`、`setName`、`Conversation`、`getNotice`、`setNotice`、`getTopic`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java#L25)|`String`|名称|4498|
|[`topic`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java#L27)|`String`|话题标识|4498|
|[`notice`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/Conversation.java#L28)|`String`|公告|4498|

## 4499 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java)

Android 平台适配 / 聊天客户端 / 应用工程。上游：`4486`。下游：`android.Manifest`、`android.content.Intent`、`android.content.pm.PackageManager`、`android.os.Bundle`、`android.support.annotation.NonNull`、`android.support.v4.app.ActivityCompat`、`android.support.v4.content.ContextCompat`、`android.support.v4.widget.SwipeRefreshLayout`、`android.support.v7.app.AlertDialog`、`android.support.v7.app.AppCompatActivity`、`android.support.v7.widget.DefaultItemAnimator`、`android.support.v7.widget.LinearLayoutManager`、`android.support.v7.widget.RecyclerView`、`android.support.v7.widget.Toolbar`、`android.view.Menu`、`android.view.MenuItem`、`android.view.View`、`android.widget.ProgressBar`、`android.widget.TextView`、`com.tencent.mars.sample.proto.Main`、`com.tencent.mars.xlog.Log`、`java.util.LinkedList`、`java.util.List`、`4498`、`4500`、`4503`、`4511`、`4516`、`4520`、`4521`、`4522`、`4621`、`4627`、`4629`。

### [`ConversationActivity`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L53) · class_declaration

展示话题列表；基类 / 接口：`extends AppCompatActivity`；代表操作：`onCreate`、`onPause`、`onResume`、`initTopics`、`onCreateOptionsMenu`、`onOptionsItemSelected`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L55)|`String`|日志标签|4499|
|[`CONVERSATION_HOST`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L57)|`String`|`ConversationActivity` 的成员，承载 `String`|4499|
|[`conversationFilterType`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L59)|`int`|`ConversationActivity` 的成员，承载 `int`|4499|
|[`conversationListView`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L62)|`RecyclerView`|`ConversationActivity` 的成员，承载 `RecyclerView`|4499|
|[`swipeRefreshLayout`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L65)|`SwipeRefreshLayout`|`ConversationActivity` 的成员，承载 `SwipeRefreshLayout`|4499|
|[`progressBar`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L68)|`ProgressBar`|`ConversationActivity` 的成员，承载 `ProgressBar`|4499|
|[`mainToolbar`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L71)|`Toolbar`|`ConversationActivity` 的成员，承载 `Toolbar`|4499|
|[`textView`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L74)|`TextView`|`ConversationActivity` 的成员，承载 `TextView`|4499|
|[`conversationListAdapter`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L76)|`ConversationListAdapter`|`ConversationActivity` 的成员，承载 `ConversationListAdapter`|4499|
|[`taskGetConvList`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationActivity.java#L186)|`NanoMarsTaskWrapper<Main.ConversationListRequest.Builder, Main.ConversationListResponse.Builder`|`ConversationActivity` 的成员，承载 `NanoMarsTaskWrapper<Main.ConversationListRequest.Builder, Main.ConversationListResponse.Builder`|4499|

## 4500 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java)

Android 平台适配 / 聊天客户端 / 应用工程。上游：`4499`。下游：`android.databinding.DataBindingUtil`、`android.support.v7.widget.RecyclerView`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`com.tencent.mars.sample.databinding.ItemConversationBinding`、`java.util.ArrayList`、`java.util.List`、`4498`。

### [`ConversationListAdapter`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java#L32) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `ConversationListAdapter`；基类 / 接口：`extends RecyclerView.Adapter<ConversationListAdapter.BindingHolder> implements View.OnClickListener`；代表操作：`onCreateViewHolder`、`onBindViewHolder`、`getItemCount`、`onClick`、`setOnItemClickListener`、`addConversation`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java#L34)|`List<Conversation>`|集合|4500|
|[`onItemClickListener`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java#L36)|`OnItemClickListener`|`ConversationListAdapter` 的成员，承载 `OnItemClickListener`|4500|

### [`ConversationListAdapter.OnItemClickListener`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java#L82) · interface_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `ConversationListAdapter.OnItemClickListener`；代表操作：`onItemClick`。

### [`ConversationListAdapter.BindingHolder`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java#L86) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `ConversationListAdapter.BindingHolder`；基类 / 接口：`extends RecyclerView.ViewHolder`；代表操作：`BindingHolder`、`getBinding`、`setBinding`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`binding`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/ConversationListAdapter.java#L87)|`ItemConversationBinding`|`ConversationListAdapter.BindingHolder` 的成员，承载 `ItemConversationBinding`|4500|

## 4501 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java)

Android 平台适配 / 聊天客户端 / 应用工程。上游：`4486`、`4503`、`4504`、`4507`、`4512`。下游：`android.app.ActivityManager`、`android.app.Application`、`android.content.Context`、`android.os.Environment`、`com.tencent.mars.xlog.Log`、`com.tencent.mars.xlog.Xlog`、`java.util.Random`、`3084`、`3096`、`4508`、`4627`、`4632`、`4633`、`4634`、`4635`。

### [`SampleApplicaton`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java#L38) · class_declaration

应用配置和回调注入；基类 / 接口：`extends Application`；代表操作：`onCreate`、`onTerminate`、`openXlog`、`getContext`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java#L40)|`String`|日志标签|4501|
|[`context`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java#L42)|`Context`|上下文|4501|
|[`accountInfo`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java#L44)|`AppLogic.AccountInfo`|`SampleApplicaton` 的成员，承载 `AppLogic.AccountInfo`|4501|
|[`hasSetUserName`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java#L47)|`boolean`|`SampleApplicaton` 的成员，承载 `boolean`|4501|

### [`SampleApplicaton.SampleMarsServiceProfile`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SampleApplicaton.java#L49) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `SampleApplicaton.SampleMarsServiceProfile`；基类 / 接口：`extends DebugMarsServiceProfile`；代表操作：`longLinkHost`。

## 4502 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java)

Android 平台适配 / 聊天客户端 / 应用工程。上游：—。下游：`android.annotation.TargetApi`、`android.content.Context`、`android.content.Intent`、`android.content.res.Configuration`、`android.media.Ringtone`、`android.media.RingtoneManager`、`android.net.Uri`、`android.os.Build`、`android.os.Bundle`、`android.preference.ListPreference`、`android.preference.Preference`、`android.preference.PreferenceActivity`、`android.preference.PreferenceFragment`、`android.preference.PreferenceManager`、`android.preference.RingtonePreference`、`android.support.v7.app.ActionBar`、`android.text.TextUtils`、`android.view.MenuItem`、`java.util.List`、`4497`。

### [`SettingsActivity`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java#L49) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `SettingsActivity`；基类 / 接口：`extends AppCompatPreferenceActivity`；代表操作：`onPreferenceChange`、`isXLargeTablet`、`bindPreferenceSummaryToValue`、`onCreate`、`setupActionBar`、`onIsMultiPane`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sBindPreferenceSummaryToValueListener`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java#L54)|`Preference.OnPreferenceChangeListener`|`SettingsActivity` 的成员，承载 `Preference.OnPreferenceChangeListener`|4502|

### [`SettingsActivity.GeneralPreferenceFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java#L181) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `SettingsActivity.GeneralPreferenceFragment`；基类 / 接口：`extends PreferenceFragment`；代表操作：`onCreate`、`onOptionsItemSelected`。

### [`SettingsActivity.NotificationPreferenceFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java#L212) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `SettingsActivity.NotificationPreferenceFragment`；基类 / 接口：`extends PreferenceFragment`；代表操作：`onCreate`、`onOptionsItemSelected`。

### [`SettingsActivity.DataSyncPreferenceFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/SettingsActivity.java#L242) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 · `SettingsActivity.DataSyncPreferenceFragment`；基类 / 接口：`extends PreferenceFragment`；代表操作：`onCreate`、`onOptionsItemSelected`。

## 4503 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互。上游：`4486`、`4499`、`4504`。下游：`android.content.DialogInterface`、`android.content.Intent`、`android.os.Bundle`、`android.support.v7.app.AlertDialog`、`android.support.v7.app.AppCompatActivity`、`android.support.v7.widget.Toolbar`、`android.text.Editable`、`android.text.InputFilter`、`android.text.TextWatcher`、`android.view.View`、`android.view.View.OnClickListener`、`android.view.WindowManager`、`android.widget.Button`、`android.widget.EditText`、`android.widget.ListView`、`android.widget.TextView`、`com.tencent.mars.sample.R`、`java.util.Observable`、`java.util.Observer`、`4501`、`4504`、`4505`、`4506`、`4507`、`4508`、`4509`、`4521`、`4522`、`4627`。

### [`ChatActivity`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L46) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互 · `ChatActivity`；基类 / 接口：`extends AppCompatActivity implements Observer`；代表操作：`onCreate`、`onResume`、`onPause`、`onDestroy`、`update`、`onClickBtnSend`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L49)|`String`|日志标签|4503|
|[`btnSend`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L52)|`Button`|`ChatActivity` 的成员，承载 `Button`|4503|
|[`editTextContent`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L55)|`EditText`|`ChatActivity` 的成员，承载 `EditText`|4503|
|[`mainToolbar`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L58)|`Toolbar`|`ChatActivity` 的成员，承载 `Toolbar`|4503|
|[`titleText`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L61)|`TextView`|`ChatActivity` 的成员，承载 `TextView`|4503|
|[`listView`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L64)|`ListView`|`ChatActivity` 的成员，承载 `ListView`|4503|
|[`topicName`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L66)|`String`|`ChatActivity` 的成员，承载 `String`|4503|
|[`adapter`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatActivity.java#L68)|`ChatMsgViewAdapter`|`ChatActivity` 的成员，承载 `ChatMsgViewAdapter`|4503|

## 4504 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互。上游：`4486`、`4503`。下游：`android.content.BroadcastReceiver`、`android.content.Context`、`android.content.Intent`、`android.content.IntentFilter`、`java.text.SimpleDateFormat`、`java.util.ArrayList`、`java.util.Date`、`java.util.List`、`java.util.Observable`、`java.util.concurrent.ConcurrentHashMap`、`4501`、`4503`、`4505`、`4520`。

### [`ChatDataCore`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java#L36) · class_declaration

维护内存消息；基类 / 接口：`extends Observable`；代表操作：`getInstance`、`ChatDataCore`、`finalize`、`getTopicDatas`、`addData`、`getDate`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java#L38)|`String`|日志标签|4504|
|[`inst`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java#L40)|`ChatDataCore`|`ChatDataCore` 的成员，承载 `ChatDataCore`|4504|
|[`receiver`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java#L42)|`BroadcastReceiver`|`ChatDataCore` 的成员，承载 `BroadcastReceiver`|4504|
|[`dataArrays`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java#L43)|`ConcurrentHashMap<String, List<ChatMsgEntity>>`|`ChatDataCore` 的成员，承载 `ConcurrentHashMap<String, List<ChatMsgEntity>>`|4504|

### [`ChatDataCore.RecvMessageReceiver`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatDataCore.java#L86) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互 · `ChatDataCore.RecvMessageReceiver`；基类 / 接口：`extends BroadcastReceiver`；代表操作：`onReceive`。

## 4505 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互。上游：`4486`、`4503`、`4504`、`4506`。下游：—。

### [`ChatMsgEntity`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java#L22) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互 · `ChatMsgEntity`；代表操作：`getName`、`setName`、`getDate`、`setDate`、`getMessage`、`setMessage`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java#L23)|`String`|名称|4505|
|[`date`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java#L24)|`String`|`ChatMsgEntity` 的成员，承载 `String`|4505|
|[`message`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java#L25)|`String`|`ChatMsgEntity` 的成员，承载 `String`|4505|
|[`isComMeg`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgEntity.java#L26)|`boolean`|`ChatMsgEntity` 的成员，承载 `boolean`|4505|

## 4506 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互。上游：`4503`。下游：`android.content.Context`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.BaseAdapter`、`android.widget.TextView`、`com.tencent.mars.sample.R`、`java.util.List`、`4505`。

### [`ChatMsgViewAdapter`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L34) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互 · `ChatMsgViewAdapter`；基类 / 接口：`extends BaseAdapter`；代表操作：`ChatMsgViewAdapter`、`getCount`、`getItem`、`getItemId`、`getItemViewType`、`getViewTypeCount`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ITEMCOUNT`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L41)|`int`|`ChatMsgViewAdapter` 的成员，承载 `int`|4506|
|[`coll`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L42)|`List<ChatMsgEntity>`|`ChatMsgViewAdapter` 的成员，承载 `List<ChatMsgEntity>`|4506|
|[`inflater`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L43)|`LayoutInflater`|`ChatMsgViewAdapter` 的成员，承载 `LayoutInflater`|4506|

### [`ChatMsgViewAdapter.IMsgViewType`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L36) · interface_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互 · `ChatMsgViewAdapter.IMsgViewType`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`IMVT_COM_MSG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L37)|`int`|`ChatMsgViewAdapter.IMsgViewType` 的成员，承载 `int`|4506|
|[`IMVT_TO_MSG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L38)|`int`|`ChatMsgViewAdapter.IMsgViewType` 的成员，承载 `int`|4506|

### [`ChatMsgViewAdapter.ViewHolder`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L116) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互 · `ChatMsgViewAdapter.ViewHolder`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tvSendTime`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L117)|`TextView`|`ChatMsgViewAdapter.ViewHolder` 的成员，承载 `TextView`|4506|
|[`tvUserName`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L118)|`TextView`|`ChatMsgViewAdapter.ViewHolder` 的成员，承载 `TextView`|4506|
|[`tvContent`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L119)|`TextView`|`ChatMsgViewAdapter.ViewHolder` 的成员，承载 `TextView`|4506|
|[`isComMsg`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/ChatMsgViewAdapter.java#L120)|`boolean`|`ChatMsgViewAdapter.ViewHolder` 的成员，承载 `boolean`|4506|

## 4507 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 聊天交互。上游：`4486`、`4503`。下游：`android.os.Handler`、`android.os.Looper`、`com.tencent.mars.sample.chat.proto.Chat`、`com.tencent.mars.sample.proto.Main`、`4501`、`4624`、`4629`。

### [`TextMessageTask`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java#L31) · class_declaration

封装仅长链发送的文本消息；基类 / 接口：`extends NanoMarsTaskWrapper<Chat.SendMessageRequest.Builder, Chat.SendMessageResponse.Builder>`；代表操作：`TextMessageTask`、`onPreEncode`、`onPostDecode`、`onTaskEnd`、`onOK`、`onError`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`callback`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java#L40)|`Runnable`|回调引用|4507|
|[`onOK`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java#L42)|`Runnable`|成功处理|4507|
|[`onError`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java#L43)|`Runnable`|失败处理|4507|
|[`uiHandler`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/chat/TextMessageTask.java#L45)|`Handler`|主线程消息处理器|4507|

## 4508 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发。上游：`4501`、`4503`、`4509`。下游：`android.app.Activity`、`android.content.Context`、`android.content.Intent`、`android.content.pm.ActivityInfo`、`android.content.pm.PackageManager`、`com.tencent.mars.xlog.Log`、`java.util.HashMap`、`java.util.Map`、`4509`。

### [`ActivityEvent`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java#L33) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发 · `ActivityEvent`；代表操作：`bind`、`jumpTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java#L35)|`String`|日志标签|4508|
|[`CONNECT_CLASS_MAP`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java#L43)|`Map<Connect, Class<? extends Activity>>`|`ActivityEvent` 的成员，承载 `Map<Connect, Class<? extends Activity>>`|4508|

### [`ActivityEvent.Connect`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEvent.java#L37) · enum_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发 · `ActivityEvent.Connect`；代表操作：—。

## 4509 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEventConnection.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEventConnection.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发。上游：`4503`、`4508`。下游：`java.lang.annotation.ElementType`、`java.lang.annotation.Retention`、`java.lang.annotation.RetentionPolicy`、`java.lang.annotation.Target`、`4508`。

### [`ActivityEventConnection`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/ActivityEventConnection.java#L27) · annotation_type_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发 · `ActivityEventConnection`；代表操作：—。

## 4510 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/BusinessHandler.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/BusinessHandler.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发。上游：`4511`、`4512`、`4513`。下游：`4630`。

### [`BusinessHandler`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/BusinessHandler.java#L22) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发 · `BusinessHandler`；代表操作：`handleRecvMessage`。

## 4511 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发。上游：`4486`、`4499`。下游：`java.util.concurrent.LinkedBlockingQueue`、`4510`、`4512`、`4513`、`4630`、`4631`。

### [`MainService`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java#L25) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发 · `MainService`；基类 / 接口：`implements PushMessageHandler`；代表操作：`MainService`、`start`、`run`、`process`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java#L27)|`String`|日志标签|4511|
|[`recvThread`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java#L29)|`Thread`|`MainService` 的成员，承载 `Thread`|4511|
|[`pushMessages`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java#L31)|`LinkedBlockingQueue<PushMessage>`|`MainService` 的成员，承载 `LinkedBlockingQueue<PushMessage>`|4511|
|[`handlers`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java#L33)|`BusinessHandler[]`|`MainService` 的成员，承载 `BusinessHandler[]`|4511|
|[`pushReceiver`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MainService.java#L50)|`Runnable`|`MainService` 的成员，承载 `Runnable`|4511|

## 4512 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MessageHandler.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MessageHandler.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发。上游：`4486`、`4511`。下游：`android.content.Intent`、`com.tencent.mars.xlog.Log`、`4177`、`4501`、`4510`、`4520`、`4630`。

### [`MessageHandler`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MessageHandler.java#L30) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发 · `MessageHandler`；基类 / 接口：`extends BusinessHandler`；代表操作：`handleRecvMessage`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/MessageHandler.java#L32)|`String`|日志标签|4512|

## 4513 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发。上游：`4511`、`4515`、`4517`、`4519`。下游：`com.google.gson.Gson`、`com.tencent.mars.xlog.Log`、`java.nio.charset.Charset`、`java.util.concurrent.LinkedBlockingDeque`、`3094`、`3098`、`4510`、`4621`、`4630`。

### [`StatisticHandler`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L30) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 事件分发 · `StatisticHandler`；基类 / 接口：`extends BusinessHandler`；代表操作：`handleRecvMessage`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L32)|`String`|日志标签|4513|
|[`taskHistory`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L34)|`LinkedBlockingDeque<TaskProfile>`|`StatisticHandler` 的成员，承载 `LinkedBlockingDeque<TaskProfile>`|4513|
|[`sdtResults`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L36)|`LinkedBlockingDeque<SignalDetectResult>`|`StatisticHandler` 的成员，承载 `LinkedBlockingDeque<SignalDetectResult>`|4513|
|[`flows`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L38)|`LinkedBlockingDeque<String>`|`StatisticHandler` 的成员，承载 `LinkedBlockingDeque<String>`|4513|
|[`wifiRecvFlow`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L40)|`long`|`StatisticHandler` 的成员，承载 `long`|4513|
|[`wifiSendFlow`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L41)|`long`|`StatisticHandler` 的成员，承载 `long`|4513|
|[`mobileRecvFlow`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L42)|`long`|`StatisticHandler` 的成员，承载 `long`|4513|
|[`mobileSendFlow`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/core/StatisticHandler.java#L43)|`long`|`StatisticHandler` 的成员，承载 `long`|4513|

## 4514 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/databinding/CustomDataBinding.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/databinding/CustomDataBinding.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 视图绑定。上游：—。下游：`android.databinding.BindingAdapter`、`android.databinding.BindingConversion`、`android.text.Editable`、`android.text.TextWatcher`、`android.widget.EditText`、`com.tencent.mars.sample.R`、`4523`。

### [`CustomDataBinding`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/databinding/CustomDataBinding.java#L48) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 视图绑定 · `CustomDataBinding`；代表操作：`convertBindableToString`、`bindEditText`。

## 4515 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/FlowReportFragment.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/FlowReportFragment.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计。上游：`4516`。下游：`android.content.Context`、`android.os.Bundle`、`android.support.annotation.Nullable`、`android.support.v4.app.Fragment`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.TextView`、`com.tencent.mars.sample.R`、`4513`。

### [`FlowReportFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/FlowReportFragment.java#L32) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `FlowReportFragment`；基类 / 接口：`extends Fragment`；代表操作：`onAttach`、`onCreate`、`onCreateView`、`onViewCreated`、`onDestroyView`、`onDestroy`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/FlowReportFragment.java#L34)|`String`|日志标签|4515|
|[`textView`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/FlowReportFragment.java#L36)|`TextView`|`FlowReportFragment` 的成员，承载 `TextView`|4515|

## 4516 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计。上游：`4499`。下游：`android.os.Bundle`、`android.support.v4.app.FragmentManager`、`android.support.v4.app.FragmentTransaction`、`android.support.v7.app.AppCompatActivity`、`android.support.v7.widget.Toolbar`、`android.widget.RadioButton`、`android.widget.RadioGroup`、`com.tencent.mars.sample.R`、`4515`、`4517`、`4519`、`4521`、`4522`、`4627`。

### [`ReportDisplayActivity`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L31) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `ReportDisplayActivity`；基类 / 接口：`extends AppCompatActivity implements RadioGroup.OnCheckedChangeListener`；代表操作：`onCreate`、`onResume`、`onPause`、`onCheckedChanged`、`hideFragments`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L33)|`String`|日志标签|4516|
|[`mainSheet`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L36)|`RadioGroup`|`ReportDisplayActivity` 的成员，承载 `RadioGroup`|4516|
|[`toolbar`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L39)|`Toolbar`|`ReportDisplayActivity` 的成员，承载 `Toolbar`|4516|
|[`fragmentManager`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L41)|`FragmentManager`|`ReportDisplayActivity` 的成员，承载 `FragmentManager`|4516|
|[`flowReportFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L43)|`FlowReportFragment`|`ReportDisplayActivity` 的成员，承载 `FlowReportFragment`|4516|
|[`sdtReportFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L44)|`SdtReportFragment`|`ReportDisplayActivity` 的成员，承载 `SdtReportFragment`|4516|
|[`taskReportFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/ReportDisplayActivity.java#L45)|`TaskReportFragment`|`ReportDisplayActivity` 的成员，承载 `TaskReportFragment`|4516|

## 4517 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计。上游：`4516`。下游：`android.content.Context`、`android.os.Bundle`、`android.support.annotation.Nullable`、`android.support.v4.app.Fragment`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.ListView`、`com.tencent.mars.sample.R`、`java.util.ArrayList`、`java.util.concurrent.LinkedBlockingDeque`、`3092`、`3094`、`4513`、`4518`、`4519`。

### [`SdtReportFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java#L37) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `SdtReportFragment`；基类 / 接口：`extends Fragment`；代表操作：`onAttach`、`onCreate`、`onCreateView`、`onViewCreated`、`onDestroyView`、`onDestroy`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java#L39)|`String`|日志标签|4517|
|[`detectTypes`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java#L41)|`String[]`|`SdtReportFragment` 的成员，承载 `String[]`|4517|
|[`tableTitles`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java#L45)|`String[]`|`SdtReportFragment` 的成员，承载 `String[]`|4517|
|[`listView`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java#L49)|`ListView`|`SdtReportFragment` 的成员，承载 `ListView`|4517|
|[`adapter`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java#L50)|`StatisticsAdapter`|`SdtReportFragment` 的成员，承载 `StatisticsAdapter`|4517|
|[`table`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/SdtReportFragment.java#L52)|`ArrayList<StatisticsAdapter.TableRow>`|`SdtReportFragment` 的成员，承载 `ArrayList<StatisticsAdapter.TableRow>`|4517|

## 4518 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计。上游：`4517`、`4519`。下游：`android.content.Context`、`android.graphics.Color`、`android.view.Gravity`、`android.view.View`、`android.view.ViewGroup`、`android.widget.BaseAdapter`、`android.widget.ImageView`、`android.widget.LinearLayout`、`android.widget.TextView`、`java.util.List`。

### [`StatisticsAdapter`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L32) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `StatisticsAdapter`；基类 / 接口：`extends BaseAdapter`；代表操作：`StatisticsAdapter`、`getCount`、`getItemId`、`getItem`、`getView`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`context`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L34)|`Context`|上下文|4518|
|[`table`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L35)|`List<TableRow>`|`StatisticsAdapter` 的成员，承载 `List<TableRow>`|4518|

### [`StatisticsAdapter.TableRowView`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L61) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `StatisticsAdapter.TableRowView`；基类 / 接口：`extends LinearLayout`；代表操作：`TableRowView`。

### [`StatisticsAdapter.TableRow`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L87) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `StatisticsAdapter.TableRow`；代表操作：`TableRow`、`getSize`、`getCellValue`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cell`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L88)|`TableCell[]`|`StatisticsAdapter.TableRow` 的成员，承载 `TableCell[]`|4518|

### [`StatisticsAdapter.TableCell`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L107) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `StatisticsAdapter.TableCell`；代表操作：`TableCell`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`STRING`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L108)|`int`|`StatisticsAdapter.TableCell` 的成员，承载 `int`|4518|
|[`IMAGE`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L109)|`int`|`StatisticsAdapter.TableCell` 的成员，承载 `int`|4518|
|[`value`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L110)|`Object`|`StatisticsAdapter.TableCell` 的成员，承载 `Object`|4518|
|[`width`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L111)|`int`|`StatisticsAdapter.TableCell` 的成员，承载 `int`|4518|
|[`height`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L112)|`int`|`StatisticsAdapter.TableCell` 的成员，承载 `int`|4518|
|[`type`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/StatisticsAdapter.java#L113)|`int`|类型|4518|

## 4519 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计。上游：`4516`、`4517`。下游：`android.content.Context`、`android.os.Bundle`、`android.support.annotation.Nullable`、`android.support.v4.app.Fragment`、`android.view.LayoutInflater`、`android.view.View`、`android.view.ViewGroup`、`android.widget.ListView`、`com.tencent.mars.sample.R`、`java.util.ArrayList`、`java.util.concurrent.LinkedBlockingDeque`、`3098`、`4513`、`4518`。

### [`TaskReportFragment`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java#L36) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 运行统计 · `TaskReportFragment`；基类 / 接口：`extends Fragment`；代表操作：`onAttach`、`onCreate`、`onCreateView`、`onViewCreated`、`onDestroyView`、`onDestroy`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java#L38)|`String`|日志标签|4519|
|[`tableTitles`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java#L40)|`String[]`|`TaskReportFragment` 的成员，承载 `String[]`|4519|
|[`listView`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java#L44)|`ListView`|`TaskReportFragment` 的成员，承载 `ListView`|4519|
|[`adapter`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java#L45)|`StatisticsAdapter`|`TaskReportFragment` 的成员，承载 `StatisticsAdapter`|4519|
|[`LISTHEIGHT`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java#L47)|`int`|`TaskReportFragment` 的成员，承载 `int`|4519|
|[`table`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/statistic/TaskReportFragment.java#L49)|`ArrayList<StatisticsAdapter.TableRow>`|`TaskReportFragment` 的成员，承载 `ArrayList<StatisticsAdapter.TableRow>`|4519|

## 4520 · [`samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具。上游：`4499`、`4504`、`4512`。下游：—。

### [`Constants`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java#L20) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 · `Constants`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`PUSHCMD`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java#L22)|`int`|`Constants` 的成员，承载 `int`|4520|
|[`PUSHACTION`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java#L23)|`String`|`Constants` 的成员，承载 `String`|4520|
|[`STORAGE_REQUESTCODE`](../../../samples/android/marsSampleChat/app/src/main/java/com/tencent/mars/sample/utils/Constants.java#L25)|`int`|`Constants` 的成员，承载 `int`|4520|

## 4521 · [`samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindSimple.java`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindSimple.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 / 属性绑定。上游：`4499`、`4503`、`4516`。下游：`android.app.Activity`、`android.content.res.Resources`、`android.view.View`、`java.lang.reflect.Field`、`4522`。

### [`BindSimple`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindSimple.java#L28) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 / 属性绑定 · `BindSimple`；代表操作：`bind`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindSimple.java#L30)|`String`|日志标签|4521|

## 4522 · [`samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindView.java`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindView.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 / 属性绑定。上游：`4499`、`4503`、`4516`、`4521`。下游：`java.lang.annotation.Retention`、`java.lang.annotation.RetentionPolicy`。

### [`BindView`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindView.java#L25) · annotation_type_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 / 属性绑定 · `BindView`；代表操作：—。

## 4523 · [`samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindableString.java`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindableString.java)

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 / 属性绑定。上游：`4514`。下游：`android.annotation.TargetApi`、`android.databinding.BaseObservable`、`android.os.Build`、`java.util.Objects`。

### [`BindableString`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindableString.java#L42) · class_declaration

Android 平台适配 / 聊天客户端 / 应用工程 / 辅助工具 / 属性绑定 · `BindableString`；基类 / 接口：`extends BaseObservable`；代表操作：`get`、`set`、`isEmpty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../samples/android/marsSampleChat/app/src/main/java/utils/bindsimple/BindableString.java#L43)|`String`|`BindableString` 的成员，承载 `String`|4523|

## 4524 · [`samples/android/marsSampleChat/app/src/main/proto/chat.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto)

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码。上游：`4486`。下游：—。

### [`SendMessageRequest`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L4) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `SendMessageRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L5)|`required string#1`|访问凭据字段|4524|
|[`from`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L6)|`required string#2`|来源|4524|
|[`to`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L7)|`required string#3`|目标|4524|
|[`text`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L8)|`required string#4`|消息文本|4524|
|[`topic`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L9)|`required string#5`|话题标识|4524|

### [`SendMessageResponse`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L13) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `SendMessageResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_code`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L20)|`required int32#1`|业务结果码|4524|
|[`err_msg`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L21)|`required string#2`|业务提示|4524|
|[`from`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L22)|`required string#3`|来源|4524|
|[`text`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L23)|`required string#4`|消息文本|4524|
|[`topic`](../../../samples/android/marsSampleChat/app/src/main/proto/chat.proto#L24)|`required string#5`|话题标识|4524|

## 4525 · [`samples/android/marsSampleChat/app/src/main/proto/main.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto)

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码。上游：`4486`。下游：—。

### [`HelloRequest`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L16) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `HelloRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`user`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L17)|`required string#1`|`HelloRequest` 的消息项，承载 `required string`|4525|
|[`text`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L18)|`required string#2`|消息文本|4525|
|[`dump_content`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L19)|`optional bytes#3`|附加字节载荷|4525|

### [`HelloResponse`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L23) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `HelloResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`retcode`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L24)|`required int32#1`|返回码|4525|
|[`errmsg`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L25)|`optional string#2`|错误描述|4525|
|[`dump_content`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L26)|`optional bytes#3`|附加字节载荷|4525|

### [`Conversation`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L29) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `Conversation`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L30)|`required string#1`|话题标识|4525|
|[`notice`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L31)|`required string#2`|公告|4525|
|[`name`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L32)|`required string#3`|名称|4525|

### [`ConversationListRequest`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L35) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `ConversationListRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`access_token`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L44)|`required string#1`|访问凭据字段|4525|
|[`type`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L45)|`required int32#2`|类型|4525|

### [`ConversationListResponse`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L48) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `ConversationListResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`list`](../../../samples/android/marsSampleChat/app/src/main/proto/main.proto#L49)|`repeated Conversation#1`|集合|4525|

## 4526 · [`samples/android/marsSampleChat/app/src/main/proto/messagepush.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/messagepush.proto)

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码。上游：`4486`。下游：—。

### [`MessagePush`](../../../samples/android/marsSampleChat/app/src/main/proto/messagepush.proto#L4) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `MessagePush`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/android/marsSampleChat/app/src/main/proto/messagepush.proto#L5)|`required string#1`|话题标识|4526|
|[`content`](../../../samples/android/marsSampleChat/app/src/main/proto/messagepush.proto#L6)|`required string#2`|内容|4526|
|[`from`](../../../samples/android/marsSampleChat/app/src/main/proto/messagepush.proto#L7)|`required string#3`|来源|4526|

## 4527 · [`samples/android/marsSampleChat/app/src/main/proto/topic.proto`](../../../samples/android/marsSampleChat/app/src/main/proto/topic.proto)

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码。上游：—。下游：—。

### [`TopicRequest`](../../../samples/android/marsSampleChat/app/src/main/proto/topic.proto#L4) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `TopicRequest`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`topic`](../../../samples/android/marsSampleChat/app/src/main/proto/topic.proto#L5)|`required string#1`|话题标识|4527|

### [`TopicResponse`](../../../samples/android/marsSampleChat/app/src/main/proto/topic.proto#L9) · message

Android 平台适配 / 聊天客户端 / 应用工程 / 协议定义与编解码 · `TopicResponse`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_code`](../../../samples/android/marsSampleChat/app/src/main/proto/topic.proto#L16)|`required int32#1`|业务结果码|4527|
|[`err_msg`](../../../samples/android/marsSampleChat/app/src/main/proto/topic.proto#L17)|`required string#2`|业务提示|4527|

## 4618 · [`samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsPushMessageFilter.aidl`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsPushMessageFilter.aidl)

Android 平台适配 / 聊天客户端 / 服务封装 / Binder 接口 / 跨进程代理与任务包装。上游：`4619`、`4627`、`4633`、`4636`。下游：—。

### [`MarsPushMessageFilter`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsPushMessageFilter.aidl#L6) · interface

Android 平台适配 / 聊天客户端 / 服务封装 / Binder 接口 / 跨进程代理与任务包装 · `MarsPushMessageFilter`；代表操作：`onRecv`。

## 4619 · [`samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsService.aidl`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsService.aidl)

Android 平台适配 / 聊天客户端 / 服务封装 / Binder 接口 / 跨进程代理与任务包装。上游：`4627`、`4633`、`4636`。下游：`4618`、`4620`。

### [`MarsService`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsService.aidl#L9) · interface

Android 平台适配 / 聊天客户端 / 服务封装 / Binder 接口 / 跨进程代理与任务包装 · `MarsService`；代表操作：`send`、`cancel`、`registerPushMessageFilter`、`unregisterPushMessageFilter`、`setAccountInfo`、`setForeground`。

## 4620 · [`samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsTaskWrapper.aidl`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsTaskWrapper.aidl)

Android 平台适配 / 聊天客户端 / 服务封装 / Binder 接口 / 跨进程代理与任务包装。上游：`4619`、`4625`、`4627`、`4633`、`4636`。下游：—。

### [`MarsTaskWrapper`](../../../samples/android/marsSampleChat/wrapper/src/main/aidl/com/tencent/mars/sample/wrapper/remote/MarsTaskWrapper.aidl#L6) · interface

Android 平台适配 / 聊天客户端 / 服务封装 / Binder 接口 / 跨进程代理与任务包装 · `MarsTaskWrapper`；代表操作：`getProperties`、`req2buf`、`buf2resp`、`onTaskEnd`。

## 4621 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 辅助工具 / print。上游：`4499`、`4513`、`4636`。下游：—。

### [`BaseConstants`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java#L20) · interface_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 辅助工具 / print · `BaseConstants`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`PUSHMSG_CMDID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java#L22)|`int`|`BaseConstants` 的成员，承载 `int`|4621|
|[`FLOW_CMDID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java#L24)|`int`|`BaseConstants` 的成员，承载 `int`|4621|
|[`CONNSTATUS_CMDID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java#L26)|`int`|`BaseConstants` 的成员，承载 `int`|4621|
|[`CGIHISTORY_CMDID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java#L28)|`int`|`BaseConstants` 的成员，承载 `int`|4621|
|[`SDTRESULT_CMDID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BaseConstants.java#L30)|`int`|`BaseConstants` 的成员，承载 `int`|4621|

## 4622 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BundleFormat.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BundleFormat.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 辅助工具 / print。上游：`4625`。下游：`android.os.Bundle`、`java.util.Set`。

### [`BundleFormat`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/BundleFormat.java#L26) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 辅助工具 / print · `BundleFormat`；代表操作：`toString`。

## 4623 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 辅助工具 / print。上游：`4626`、`4629`。下游：—。

### [`MemoryDump`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java#L21) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 辅助工具 / print · `MemoryDump`；代表操作：`dumpHex`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`MASK_4BIT`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java#L23)|`int`|`MemoryDump` 的成员，承载 `int`|4623|
|[`MASK_8BIT`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java#L24)|`int`|`MemoryDump` 的成员，承载 `int`|4623|
|[`MASK_16BIT`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java#L25)|`int`|`MemoryDump` 的成员，承载 `int`|4623|
|[`MASK_32BIT`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/utils/print/MemoryDump.java#L26)|`int`|`MemoryDump` 的成员，承载 `int`|4623|

## 4624 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/TaskProperty.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/TaskProperty.java)

Android 平台适配 / 聊天客户端 / 服务封装。上游：`4492`、`4507`、`4625`。下游：`java.lang.annotation.Documented`、`java.lang.annotation.ElementType`、`java.lang.annotation.Inherited`、`java.lang.annotation.Retention`、`java.lang.annotation.RetentionPolicy`、`java.lang.annotation.Target`。

### [`TaskProperty`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/TaskProperty.java#L29) · annotation_type_declaration

Android 平台适配 / 聊天客户端 / 服务封装 · `TaskProperty`；代表操作：—。

## 4625 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/AbstractTaskWrapper.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/AbstractTaskWrapper.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装。上游：`4626`、`4629`。下游：`android.os.Bundle`、`4620`、`4622`、`4624`、`4628`。

### [`AbstractTaskWrapper`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/AbstractTaskWrapper.java#L29) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装 · `AbstractTaskWrapper`；基类 / 接口：`extends MarsTaskWrapper.Stub`；代表操作：`AbstractTaskWrapper`、`getProperties`、`onTaskEnd`、`setHttpRequest`、`setShortChannelSupport`、`setLongChannelSupport`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`properties`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/AbstractTaskWrapper.java#L31)|`Bundle`|`AbstractTaskWrapper` 的成员，承载 `Bundle`|4625|

## 4626 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装。上游：`4492`。下游：`com.google.gson.JsonObject`、`com.google.gson.JsonParser`、`com.tencent.mars.xlog.Log`、`3096`、`4623`、`4625`。

### [`JsonMarsTaskWrapper`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java#L14) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装 · `JsonMarsTaskWrapper`；基类 / 接口：`extends AbstractTaskWrapper`；代表操作：`JsonMarsTaskWrapper`、`req2buf`、`buf2resp`、`onPreEncode`、`onPostDecode`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java#L16)|`String`|日志标签|4626|
|[`request`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java#L18)|`JsonObject`|请求|4626|
|[`response`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/JsonMarsTaskWrapper.java#L19)|`JsonObject`|响应|4626|

## 4627 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装。上游：`4486`、`4491`、`4492`、`4499`、`4501`、`4503`、`4516`、`4678`。下游：`android.app.Service`、`android.content.ComponentName`、`android.content.Context`、`android.content.Intent`、`android.content.ServiceConnection`、`android.os.IBinder`、`android.os.Looper`、`android.os.RemoteException`、`com.tencent.mars.xlog.Log`、`java.util.concurrent.ConcurrentHashMap`、`java.util.concurrent.LinkedBlockingQueue`、`3084`、`4618`、`4619`、`4620`、`4628`、`4630`、`4631`。

### [`MarsServiceProxy`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L37) · class_declaration

绑定服务并提交任务；基类 / 接口：`implements ServiceConnection`；代表操作：`onRecv`、`MarsServiceProxy`、`init`、`setOnPushMessageListener`、`send`、`cancel`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L39)|`String`|日志标签|4627|
|[`SERVICE_DEFAULT_CLASSNAME`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L42)|`String`|`MarsServiceProxy` 的成员，承载 `String`|4627|
|[`service`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L44)|`MarsService`|`MarsServiceProxy` 的成员，承载 `MarsService`|4627|
|[`queue`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L46)|`LinkedBlockingQueue<MarsTaskWrapper>`|`MarsServiceProxy` 的成员，承载 `LinkedBlockingQueue<MarsTaskWrapper>`|4627|
|[`GLOBAL_CMD_ID_MAP`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L48)|`ConcurrentHashMap<String, Integer>`|`MarsServiceProxy` 的成员，承载 `ConcurrentHashMap<String, Integer>`|4627|
|[`gContext`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L50)|`Context`|`MarsServiceProxy` 的成员，承载 `Context`|4627|
|[`inst`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L51)|`MarsServiceProxy`|`MarsServiceProxy` 的成员，承载 `MarsServiceProxy`|4627|
|[`gPackageName`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L52)|`String`|`MarsServiceProxy` 的成员，承载 `String`|4627|
|[`gClassName`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L53)|`String`|`MarsServiceProxy` 的成员，承载 `String`|4627|
|[`worker`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L55)|`Worker`|`MarsServiceProxy` 的成员，承载 `Worker`|4627|
|[`accountInfo`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L56)|`AppLogic.AccountInfo`|`MarsServiceProxy` 的成员，承载 `AppLogic.AccountInfo`|4627|
|[`pushMessageHandlerHashMap`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L58)|`ConcurrentHashMap<Integer, PushMessageHandler>`|`MarsServiceProxy` 的成员，承载 `ConcurrentHashMap<Integer, PushMessageHandler>`|4627|
|[`filter`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L59)|`MarsPushMessageFilter`|`MarsServiceProxy` 的成员，承载 `MarsPushMessageFilter`|4627|

### [`MarsServiceProxy.Worker`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsServiceProxy.java#L225) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装 · `MarsServiceProxy.Worker`；基类 / 接口：`extends Thread`；代表操作：`run`。

## 4628 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装。上游：`4492`、`4625`、`4627`、`4636`。下游：—。

### [`MarsTaskProperty`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java#L22) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装 · `MarsTaskProperty`；代表操作：`MarsTaskProperty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`OPTIONS_HOST`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java#L28)|`String`|`MarsTaskProperty` 的成员，承载 `String`|4628|
|[`OPTIONS_CGI_PATH`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java#L29)|`String`|`MarsTaskProperty` 的成员，承载 `String`|4628|
|[`OPTIONS_CMD_ID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java#L30)|`String`|`MarsTaskProperty` 的成员，承载 `String`|4628|
|[`OPTIONS_CHANNEL_SHORT_SUPPORT`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java#L31)|`String`|`MarsTaskProperty` 的成员，承载 `String`|4628|
|[`OPTIONS_CHANNEL_LONG_SUPPORT`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java#L32)|`String`|`MarsTaskProperty` 的成员，承载 `String`|4628|
|[`OPTIONS_TASK_ID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/MarsTaskProperty.java#L33)|`String`|`MarsTaskProperty` 的成员，承载 `String`|4628|

## 4629 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装。上游：`4486`、`4491`、`4499`、`4507`、`4678`。下游：`com.google.protobuf.GeneratedMessageLite`、`com.tencent.mars.xlog.Log`、`3096`、`4623`、`4625`。

### [`NanoMarsTaskWrapper`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java#L27) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装 · `NanoMarsTaskWrapper`；基类 / 接口：`extends AbstractTaskWrapper`；代表操作：`NanoMarsTaskWrapper`、`req2buf`、`buf2resp`、`onPreEncode`、`onPostDecode`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java#L29)|`String`|日志标签|4629|
|[`request`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java#L31)|`T`|请求|4629|
|[`response`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/NanoMarsTaskWrapper.java#L32)|`R`|响应|4629|

## 4630 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessage.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessage.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装。上游：`4510`、`4511`、`4512`、`4513`、`4627`、`4631`。下游：—。

### [`PushMessage`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessage.java#L20) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装 · `PushMessage`；代表操作：`PushMessage`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cmdId`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessage.java#L27)|`int`|命令路由键|4630|
|[`buffer`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessage.java#L29)|`byte[]`|缓冲区|4630|

## 4631 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessageHandler.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessageHandler.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装。上游：`4511`、`4627`。下游：`4630`。

### [`PushMessageHandler`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/remote/PushMessageHandler.java#L4) · interface_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 跨进程代理与任务包装 · `PushMessageHandler`；代表操作：`process`。

## 4632 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调。上游：`4486`、`4501`、`4633`。下游：`4634`。

### [`DebugMarsServiceProfile`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java#L23) · class_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调 · `DebugMarsServiceProfile`；基类 / 接口：`implements MarsServiceProfile`；代表操作：`magic`、`productID`、`longLinkHost`、`longLinkPorts`、`shortLinkPort`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`MAGIC`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java#L25)|`short`|`DebugMarsServiceProfile` 的成员，承载 `short`|4632|
|[`PRODUCT_ID`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java#L26)|`short`|`DebugMarsServiceProfile` 的成员，承载 `short`|4632|
|[`LONG_LINK_HOST`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java#L27)|`String`|`DebugMarsServiceProfile` 的成员，承载 `String`|4632|
|[`LONG_LINK_PORTS`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java#L28)|`int[]`|`DebugMarsServiceProfile` 的成员，承载 `int[]`|4632|
|[`SHORT_LINK_PORT`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/DebugMarsServiceProfile.java#L29)|`int`|`DebugMarsServiceProfile` 的成员，承载 `int`|4632|

## 4633 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调。上游：`4486`、`4501`。下游：`android.app.Service`、`android.content.Intent`、`android.os.Bundle`、`android.os.Handler`、`android.os.IBinder`、`android.os.Looper`、`android.os.RemoteException`、`com.tencent.mars.xlog.Log`、`3082`、`3084`、`3092`、`3096`、`4618`、`4619`、`4620`、`4632`、`4634`、`4635`、`4636`。

### [`MarsServiceNative`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java#L39) · class_declaration

服务进程启动和销毁；基类 / 接口：`extends Service implements MarsService`；代表操作：`createMarsServiceProfile`、`setProfileFactory`、`setDebugIP`、`send`、`cancel`、`registerPushMessageFilter`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java#L41)|`String`|日志标签|4633|
|[`stub`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java#L43)|`MarsServiceStub`|`MarsServiceNative` 的成员，承载 `MarsServiceStub`|4633|
|[`gFactory`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java#L44)|`MarsServiceProfileFactory`|`MarsServiceNative` 的成员，承载 `MarsServiceProfileFactory`|4633|
|[`debugIP`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceNative.java#L50)|`String`|`MarsServiceNative` 的成员，承载 `String`|4633|

## 4634 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfile.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfile.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调。上游：`4501`、`4632`、`4633`、`4635`、`4636`。下游：—。

### [`MarsServiceProfile`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfile.java#L23) · interface_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调 · `MarsServiceProfile`；代表操作：`magic`、`productID`、`longLinkHost`、`longLinkPorts`、`shortLinkPort`。

## 4635 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfileFactory.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfileFactory.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调。上游：`4501`、`4633`。下游：`4634`。

### [`MarsServiceProfileFactory`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceProfileFactory.java#L7) · interface_declaration

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调 · `MarsServiceProfileFactory`；代表操作：`createMarsServiceProfile`。

## 4636 · [`samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java)

Android 平台适配 / 聊天客户端 / 服务封装 / 服务生命周期及回调。上游：`4633`。下游：`android.content.Context`、`android.os.Bundle`、`android.os.RemoteException`、`com.tencent.mars.xlog.Log`、`java.io.ByteArrayOutputStream`、`java.io.File`、`java.io.IOException`、`java.nio.charset.Charset`、`java.util.ArrayList`、`java.util.Map`、`java.util.concurrent.ConcurrentHashMap`、`java.util.concurrent.ConcurrentLinkedQueue`、`3081`、`3084`、`3092`、`3096`、`4618`、`4619`、`4620`、`4621`、`4628`、`4634`。

### [`MarsServiceStub`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L44) · class_declaration

任务登记、序列化与结束回调；基类 / 接口：`extends MarsService.Stub implements StnLogic.ICallBack, SdtLogic.ICallBack, AppLogic.ICallBack`；代表操作：`MarsServiceStub`、`send`、`cancel`、`registerPushMessageFilter`、`unregisterPushMessageFilter`、`setAccountInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`TAG`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L46)|`String`|日志标签|4636|
|[`profile`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L48)|`MarsServiceProfile`|配置或运行记录|4636|
|[`accountInfo`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L50)|`AppLogic.AccountInfo`|`MarsServiceStub` 的成员，承载 `AppLogic.AccountInfo`|4636|
|[`DEVICE_NAME`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L52)|`String`|`MarsServiceStub` 的成员，承载 `String`|4636|
|[`DEVICE_TYPE`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L53)|`String`|`MarsServiceStub` 的成员，承载 `String`|4636|
|[`info`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L54)|`AppLogic.DeviceInfo`|`MarsServiceStub` 的成员，承载 `AppLogic.DeviceInfo`|4636|
|[`context`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L56)|`Context`|上下文|4636|
|[`filters`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L58)|`ConcurrentLinkedQueue<MarsPushMessageFilter>`|`MarsServiceStub` 的成员，承载 `ConcurrentLinkedQueue<MarsPushMessageFilter>`|4636|
|[`clientVersion`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L60)|`int`|客户端版本|4636|
|[`FIXED_HEADER_SKIP`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L67)|`int`|`MarsServiceStub` 的成员，承载 `int`|4636|
|[`TASK_ID_TO_WRAPPER`](../../../samples/android/marsSampleChat/wrapper/src/main/java/com/tencent/mars/sample/wrapper/service/MarsServiceStub.java#L69)|`Map<Integer, MarsTaskWrapper>`|未完成任务索引|4636|

## 4644 · [`samples/android/xlogSample/app/src/androidTest/java/com/tencent/mars/xlogsample/ExampleInstrumentedTest.java`](../../../samples/android/xlogSample/app/src/androidTest/java/com/tencent/mars/xlogsample/ExampleInstrumentedTest.java)

Android 平台适配 / 日志最小示例 / 应用工程 / 设备测试 / xlogsample。上游：—。下游：`android.content.Context`、`android.support.test.InstrumentationRegistry`、`android.support.test.runner.AndroidJUnit4`、`org.junit.Assert.*`、`org.junit.Test`、`org.junit.runner.RunWith`。

### [`ExampleInstrumentedTest`](../../../samples/android/xlogSample/app/src/androidTest/java/com/tencent/mars/xlogsample/ExampleInstrumentedTest.java#L31) · class_declaration

Android 平台适配 / 日志最小示例 / 应用工程 / 设备测试 / xlogsample · `ExampleInstrumentedTest`；代表操作：`useAppContext`。

## 4646 · [`samples/android/xlogSample/app/src/main/java/com/tencent/mars/xlogsample/MainActivity.java`](../../../samples/android/xlogSample/app/src/main/java/com/tencent/mars/xlogsample/MainActivity.java)

Android 平台适配 / 日志最小示例 / 应用工程 / xlogsample。上游：`4640`。下游：`android.os.Bundle`、`android.os.Environment`、`android.support.v7.app.AppCompatActivity`、`android.widget.TextView`、`com.tencent.mars.xlog.Log`、`com.tencent.mars.xlog.Xlog`。

### [`MainActivity`](../../../samples/android/xlogSample/app/src/main/java/com/tencent/mars/xlogsample/MainActivity.java#L25) · class_declaration

Android 平台适配 / 日志最小示例 / 应用工程 / xlogsample · `MainActivity`；基类 / 接口：`extends AppCompatActivity`；代表操作：`onCreate`、`stringFromJNI`。

## 4650 · [`samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h) †

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端。上游：`4640`。下游：`assert.h`、`4649`、`4651`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`sys/cdefs.h`。

### [`XLOGGER_STATIC_ASSERTION_FAILURE<true>`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L45) · struct_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `XLOGGER_STATIC_ASSERTION_FAILURE<true>`；代表操作：—。

### [`xlogger_static_assert_test`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L46) · struct_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `xlogger_static_assert_test`；代表操作：—。

### [`TVariant`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L96) · class_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `TVariant`；代表操作：`TVariant`、`~TVariant`、`ToString() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_value`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L127)|`char*`|`TVariant` 的成员，承载 `char*`|4650|
|[`m_valuecache`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L128)|`char`|`TVariant` 的成员，承载 `char`|4650|

### [`TypeSafeFormat`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L133) · struct_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `TypeSafeFormat`；代表操作：`TypeSafeFormat`。

### [`XLoggerTag`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L134) · struct_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `XLoggerTag`；代表操作：`XLoggerTag`。

### [`XLoggerInfoNull`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L135) · struct_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `XLoggerInfoNull`；代表操作：`XLoggerInfoNull`。

### [`XScopeTracer`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L332) · class_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `XScopeTracer`；代表操作：`XScopeTracer`、`~XScopeTracer`、`Exit`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`m_enable`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L385)|`bool`|`XScopeTracer` 的成员，承载 `bool`|4650|
|[`m_info`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L386)|`XLoggerInfo`|`XScopeTracer` 的成员，承载 `XLoggerInfo`|4650|
|[`m_name`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L387)|`char`|`XScopeTracer` 的成员，承载 `char`|4650|
|[`m_tv`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L388)|`timeval`|`XScopeTracer` 的成员，承载 `timeval`|4650|
|[`m_exitmsg`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xlogger.h#L390)|`std::string`|`XScopeTracer` 的成员，承载 `std::string`|4650|

## 4651 · [`samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h) †

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端。上游：`4640`、`4650`。下游：`stdarg.h`、`stdint.h`、`sys/time.h`、`time.h`。

### [`XLoggerInfo_t`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L42) · struct_specifier

Android 平台适配 / 日志最小示例 / 应用工程 / 托管与原生桥接 / export_include / 日志前端 · `XLoggerInfo_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`level`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L43)|`TLogLevel`|`XLoggerInfo_t` 的成员，承载 `TLogLevel`|4651|
|[`tag`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L44)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|4651|
|[`filename`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L45)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|4651|
|[`func_name`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L46)|`char*`|`XLoggerInfo_t` 的成员，承载 `char*`|4651|
|[`line`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L47)|`int`|`XLoggerInfo_t` 的成员，承载 `int`|4651|
|[`timeval`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L49)|`struct timeval`|`XLoggerInfo_t` 的成员，承载 `struct timeval`|4651|
|[`pid`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L50)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|4651|
|[`tid`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L51)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|4651|
|[`maintid`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L52)|`intmax_t`|`XLoggerInfo_t` 的成员，承载 `intmax_t`|4651|
|[`traceLog`](../../../samples/android/xlogSample/app/src/main/jni/export_include/xlogger/xloggerbase.h#L53)|`int`|`XLoggerInfo_t` 的成员，承载 `int`|4651|

## 4668 · [`samples/android/xlogSample/app/src/test/java/com/tencent/mars/xlogsample/ExampleUnitTest.java`](../../../samples/android/xlogSample/app/src/test/java/com/tencent/mars/xlogsample/ExampleUnitTest.java)

Android 平台适配 / 日志最小示例 / 应用工程 / 单元测试 / xlogsample。上游：—。下游：`org.junit.Assert.*`、`org.junit.Test`。

### [`ExampleUnitTest`](../../../samples/android/xlogSample/app/src/test/java/com/tencent/mars/xlogsample/ExampleUnitTest.java#L26) · class_declaration

Android 平台适配 / 日志最小示例 / 应用工程 / 单元测试 / xlogsample · `ExampleUnitTest`；代表操作：`addition_isCorrect`。
