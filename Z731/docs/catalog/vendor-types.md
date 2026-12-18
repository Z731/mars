# vendor · 类型和成员对照

[分卷索引](index.md) · [文件依赖](vendor-files.md)

上下游指声明文件的引用关系，不等价于字段读写。未知业务语义按声明类型和所属对象描述。方法仅列代表项。

## 2998 · [`mars/googlemock/include/gmock/gmock-actions.h`](../../../mars/googlemock/include/gmock/gmock-actions.h) †

C++ 模拟对象 / 公开头文件 / gmock。上游：`3002`、`3005`、`3006`。下游：`algorithm`、`errno.h`、`functional`、`3011`、`3012`、`3013`、`memory`、`string`、`tuple`、`type_traits`、`utility`。

### [`BuiltInDefaultValueGetter`](../../../mars/googlemock/include/gmock/gmock-actions.h#L170) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BuiltInDefaultValueGetter`；代表操作：`Get`。

### [`BuiltInDefaultValueGetter<T, false>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L174) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BuiltInDefaultValueGetter<T, false>`；代表操作：`Get`。

### [`BuiltInDefaultValue`](../../../mars/googlemock/include/gmock/gmock-actions.h#L192) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BuiltInDefaultValue`；代表操作：`Exists`、`Get`。

### [`BuiltInDefaultValue<const T>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L207) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BuiltInDefaultValue<const T>`；代表操作：`Exists`、`Get`。

### [`BuiltInDefaultValue<T*>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L216) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BuiltInDefaultValue<T*>`；代表操作：`Exists`、`Get()`。

### [`FixedValueProducer`](../../../mars/googlemock/include/gmock/gmock-actions.h#L618) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FixedValueProducer`；基类 / 接口：`: public ValueProducer`；代表操作：`FixedValueProducer`、`Produce`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L624)|`T`|`FixedValueProducer` 的成员，承载 `T`|2998|

### [`FactoryValueProducer`](../../../mars/googlemock/include/gmock/gmock-actions.h#L629) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FactoryValueProducer`；基类 / 接口：`: public ValueProducer`；代表操作：`FactoryValueProducer`、`Produce`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`factory_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L636)|`FactoryFunction`|`FactoryValueProducer` 的成员，承载 `FactoryFunction`|2998|

### [`DefaultValue<T&>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L647) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DefaultValue<T&>`；代表操作：`Set`、`Clear`、`IsSet`、`Exists`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`address_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L675)|`T*`|`DefaultValue<T&>` 的成员，承载 `T*`|2998|

### [`DefaultValue<void>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L681) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DefaultValue<void>`；代表操作：`Exists`、`Get`。

### [`ActionInterface`](../../../mars/googlemock/include/gmock/gmock-actions.h#L697) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ActionInterface`；代表操作：`ActionInterface`、`~ActionInterface`、`Perform`。

### [`Action<R(Args...)>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L726) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Action<R(Args...)>`；代表操作：`Action`、`IsDoDefault`、`Perform`、`() const`、`Init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fun_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L836)|`::std::function<F>`|`Action<R(Args...)>` 的成员，承载 `::std::function<F>`|2998|

### [`Action<R(Args...)>.ActionAdapter`](../../../mars/googlemock/include/gmock/gmock-actions.h#L732) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Action<R(Args...)>.ActionAdapter`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impl_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L734)|`::std::shared_ptr<ActionInterface<F>>`|`Action<R(Args...)>.ActionAdapter` 的成员，承载 `::std::shared_ptr<ActionInterface<F>>`|2998|

### [`Action<R(Args...)>.IgnoreArgs`](../../../mars/googlemock/include/gmock/gmock-actions.h#L826) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Action<R(Args...)>.IgnoreArgs`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_impl`](../../../mars/googlemock/include/gmock/gmock-actions.h#L832)|`FunctionImpl`|`Action<R(Args...)>.IgnoreArgs` 的成员，承载 `FunctionImpl`|2998|

### [`PolymorphicAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L861) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PolymorphicAction`；代表操作：`PolymorphicAction`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impl_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L887)|`Impl`|`PolymorphicAction` 的成员，承载 `Impl`|2998|

### [`PolymorphicAction.MonomorphicImpl`](../../../mars/googlemock/include/gmock/gmock-actions.h#L872) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PolymorphicAction.MonomorphicImpl`；基类 / 接口：`: public ActionInterface<F>`；代表操作：`MonomorphicImpl`、`Perform`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impl_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L884)|`Impl`|`PolymorphicAction.MonomorphicImpl` 的成员，承载 `Impl`|2998|

### [`ByMoveWrapper`](../../../mars/googlemock/include/gmock/gmock-actions.h#L914) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ByMoveWrapper`；代表操作：`ByMoveWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`payload`](../../../mars/googlemock/include/gmock/gmock-actions.h#L916)|`T`|`ByMoveWrapper` 的成员，承载 `T`|2998|

### [`ReturnAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L921) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnAction`；代表操作：`ReturnAction`、`() &&`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1078)|`R`|`ReturnAction` 的成员，承载 `R`|2998|

### [`ReturnAction.Impl`](../../../mars/googlemock/include/gmock/gmock-actions.h#L950) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnAction.Impl`；代表操作：`Impl`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1075)|`std::shared_ptr<State>`|`ReturnAction.Impl` 的成员，承载 `std::shared_ptr<State>`|2998|

### [`ReturnAction.Impl.State`](../../../mars/googlemock/include/gmock/gmock-actions.h#L976) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnAction.Impl.State`；代表操作：`State`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`input_value`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1005)|`R`|`ReturnAction.Impl.State` 的成员，承载 `R`|2998|
|[`value`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1072)|`U`|`ReturnAction.Impl.State` 的成员，承载 `U`|2998|

### [`ReturnAction<ByMoveWrapper<T>>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1087) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnAction<ByMoveWrapper<T>>`；代表操作：`ReturnAction`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1110)|`std::shared_ptr<State>`|`ReturnAction<ByMoveWrapper<T>>` 的成员，承载 `std::shared_ptr<State>`|2998|

### [`ReturnAction<ByMoveWrapper<T>>.State`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1103) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnAction<ByMoveWrapper<T>>.State`；代表操作：`State`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1106)|`T`|`ReturnAction<ByMoveWrapper<T>>.State` 的成员，承载 `T`|2998|
|[`called`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1107)|`bool`|`ReturnAction<ByMoveWrapper<T>>.State` 的成员，承载 `bool`|2998|

### [`ReturnNullAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1114) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnNullAction`；代表操作：`Perform`。

### [`ReturnVoidAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1126) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnVoidAction`；代表操作：`Perform`。

### [`ReturnRefAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1139) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnRefAction`；代表操作：`ReturnRefAction`、`() const`。

### [`ReturnRefAction.Impl`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1160) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnRefAction.Impl`；基类 / 接口：`: public ActionInterface<F>`；代表操作：`Impl`、`Perform`。

### [`ReturnRefOfCopyAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1180) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnRefOfCopyAction`；代表操作：`ReturnRefOfCopyAction`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1215)|`T`|`ReturnRefOfCopyAction` 的成员，承载 `T`|2998|

### [`ReturnRefOfCopyAction.Impl`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1202) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnRefOfCopyAction.Impl`；基类 / 接口：`: public ActionInterface<F>`；代表操作：`Impl`、`Perform`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1212)|`T`|`ReturnRefOfCopyAction.Impl` 的成员，承载 `T`|2998|

### [`ReturnRoundRobinAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1221) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnRoundRobinAction`；代表操作：`ReturnRoundRobinAction`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1245)|`std::shared_ptr<State>`|`ReturnRoundRobinAction` 的成员，承载 `std::shared_ptr<State>`|2998|

### [`ReturnRoundRobinAction.State`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1235) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnRoundRobinAction.State`；代表操作：`Next`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`values`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1242)|`std::vector<T>`|`ReturnRoundRobinAction.State` 的成员，承载 `std::vector<T>`|2998|
|[`i`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1243)|`size_t`|`ReturnRoundRobinAction.State` 的成员，承载 `size_t`|2998|

### [`DoDefaultAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1249) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DoDefaultAction`；代表操作：`() const`。

### [`AssignAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1262) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `AssignAction`；代表操作：`AssignAction`、`Perform`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1272)|`T1*`|`AssignAction` 的成员，承载 `T1*`|2998|
|[`value_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1273)|`T2`|`AssignAction` 的成员，承载 `T2`|2998|

### [`SetErrnoAndReturnAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1281) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SetErrnoAndReturnAction`；代表操作：`SetErrnoAndReturnAction`、`Perform`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`errno_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1292)|`int`|`SetErrnoAndReturnAction` 的成员，承载 `int`|2998|
|[`result_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1293)|`T`|`SetErrnoAndReturnAction` 的成员，承载 `T`|2998|

### [`SetArgumentPointeeAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1301) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SetArgumentPointeeAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1302)|`A`|`SetArgumentPointeeAction` 的成员，承载 `A`|2998|

### [`InvokeMethodAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1312) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `InvokeMethodAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`obj_ptr`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1313)|`Class*`|`InvokeMethodAction` 的成员，承载 `Class*`|2998|
|[`method_ptr`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1314)|`MethodPtr`|`InvokeMethodAction` 的成员，承载 `MethodPtr`|2998|

### [`InvokeWithoutArgsAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1328) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `InvokeWithoutArgsAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_impl`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1329)|`FunctionImpl`|`InvokeWithoutArgsAction` 的成员，承载 `FunctionImpl`|2998|

### [`InvokeMethodWithoutArgsAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1341) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `InvokeMethodWithoutArgsAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`obj_ptr`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1342)|`Class*`|`InvokeMethodWithoutArgsAction` 的成员，承载 `Class*`|2998|
|[`method_ptr`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1343)|`MethodPtr`|`InvokeMethodWithoutArgsAction` 的成员，承载 `MethodPtr`|2998|

### [`IgnoreResultAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1356) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `IgnoreResultAction`；代表操作：`IgnoreResultAction`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`action_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1401)|`A`|`IgnoreResultAction` 的成员，承载 `A`|2998|

### [`IgnoreResultAction.Impl`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1380) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `IgnoreResultAction.Impl`；基类 / 接口：`: public ActionInterface<F>`；代表操作：`Impl`、`Perform`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`action_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1398)|`Action<OriginalFunction>`|`IgnoreResultAction.Impl` 的成员，承载 `Action<OriginalFunction>`|2998|

### [`WithArgsAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1405) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WithArgsAction`；代表操作：`() &&`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_action`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1406)|`InnerAction`|`WithArgsAction` 的成员，承载 `InnerAction`|2998|

### [`DoAllAction<FinalAction>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1475) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DoAllAction<FinalAction>`；代表操作：`DoAllAction`、`() &&`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`final_action_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1507)|`FinalAction`|`DoAllAction<FinalAction>` 的成员，承载 `FinalAction`|2998|

### [`DoAllAction<FinalAction>.UserConstructorTag`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1477) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DoAllAction<FinalAction>.UserConstructorTag`；代表操作：—。

### [`DoAllAction<InitialAction, OtherActions...>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1513) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DoAllAction<InitialAction, OtherActions...>`；基类 / 接口：`: private DoAllAction<OtherActions...>`；代表操作：`DoAllAction`、`() &&`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`initial_action_`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1642)|`InitialAction`|`DoAllAction<InitialAction, OtherActions...>` 的成员，承载 `InitialAction`|2998|

### [`DoAllAction<InitialAction, OtherActions...>.UserConstructorTag`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1568) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DoAllAction<InitialAction, OtherActions...>.UserConstructorTag`；代表操作：—。

### [`ReturnNewAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1646) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnNewAction`；代表操作：`operator()() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`params`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1654)|`std::tuple<Params...>`|`ReturnNewAction` 的成员，承载 `std::tuple<Params...>`|2998|

### [`ReturnArgAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1658) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnArgAction`；代表操作：`operator()`。

### [`SaveArgAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1668) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SaveArgAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pointer`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1669)|`Ptr`|`SaveArgAction` 的成员，承载 `Ptr`|2998|

### [`SaveArgPointeeAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1678) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SaveArgPointeeAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pointer`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1679)|`Ptr`|`SaveArgPointeeAction` 的成员，承载 `Ptr`|2998|

### [`SetArgRefereeAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1688) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SetArgRefereeAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1689)|`T`|`SetArgRefereeAction` 的成员，承载 `T`|2998|

### [`SetArrayArgumentAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1702) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SetArrayArgumentAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`first`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1703)|`I1`|`SetArrayArgumentAction` 的成员，承载 `I1`|2998|
|[`last`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1704)|`I2`|`SetArrayArgumentAction` 的成员，承载 `I2`|2998|

### [`DeleteArgAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1716) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `DeleteArgAction`；代表操作：`operator()`。

### [`ReturnPointeeAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1724) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReturnPointeeAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pointer`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1725)|`Ptr`|`ReturnPointeeAction` 的成员，承载 `Ptr`|2998|

### [`ThrowAction`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1734) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ThrowAction`；代表操作：`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`exception`](../../../mars/googlemock/include/gmock/gmock-actions.h#L1735)|`T`|`ThrowAction` 的成员，承载 `T`|2998|

### [`ExcessiveArg`](../../../mars/googlemock/include/gmock/gmock-actions.h#L2084) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ExcessiveArg`；代表操作：—。

### [`ImplBase`](../../../mars/googlemock/include/gmock/gmock-actions.h#L2092) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ImplBase`；代表操作：—。

### [`ImplBase.Holder`](../../../mars/googlemock/include/gmock/gmock-actions.h#L2093) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ImplBase.Holder`；代表操作：`&() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/googlemock/include/gmock/gmock-actions.h#L2096)|`std::shared_ptr<Impl>`|`ImplBase.Holder` 的成员，承载 `std::shared_ptr<Impl>`|2998|

### [`ActionImpl<R(Args...), Impl>`](../../../mars/googlemock/include/gmock/gmock-actions.h#L2103) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ActionImpl<R(Args...), Impl>`；基类 / 接口：`: ImplBase<Impl>::type`；代表操作：`ActionImpl`、`operator()`、`Apply`。

## 2999 · [`mars/googlemock/include/gmock/gmock-cardinalities.h`](../../../mars/googlemock/include/gmock/gmock-cardinalities.h) †

C++ 模拟对象 / 公开头文件 / gmock。上游：`3005`、`3006`、`3015`。下游：`limits.h`、`3012`、`3031`、`memory`、`ostream`。

### [`CardinalityInterface`](../../../mars/googlemock/include/gmock/gmock-cardinalities.h#L66) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `CardinalityInterface`；代表操作：`~CardinalityInterface`、`ConservativeLowerBound`、`ConservativeUpperBound`、`IsSatisfiedByCallCount`、`IsSaturatedByCallCount`、`DescribeTo`。

## 3000 · [`mars/googlemock/include/gmock/gmock-function-mocker.h`](../../../mars/googlemock/include/gmock/gmock-function-mocker.h)

C++ 模拟对象 / 公开头文件 / gmock。上游：`3006`。下游：`3005`、`3011`、`3013`、`type_traits`、`utility`。

### [`ThisRefAdjuster`](../../../mars/googlemock/include/gmock/gmock-function-mocker.h#L53) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ThisRefAdjuster`；代表操作：`Adjust`。

## 3001 · [`mars/googlemock/include/gmock/gmock-matchers.h`](../../../mars/googlemock/include/gmock/gmock-matchers.h) †

C++ 模拟对象 / 公开头文件 / gmock。上游：`3003`、`3005`、`3006`、`3017`。下游：`algorithm`、`cmath`、`exception`、`functional`、`initializer_list`、`ios`、`iterator`、`limits`、`3009`、`3011`、`3012`、`3013`、`3031`、`memory`、`ostream`、`sstream`、`string`、`type_traits`、`utility`、`vector`。

### [`StringMatchResultListener`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L306) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `StringMatchResultListener`；基类 / 接口：`: public MatchResultListener`；代表操作：`StringMatchResultListener`、`str`、`Clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ss_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L317)|`::std::stringstream`|`StringMatchResultListener` 的成员，承载 `::std::stringstream`|3001|

### [`MatcherCastImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L339) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MatcherCastImpl`；代表操作：`Cast`、`CastImpl`。

### [`MatcherCastImpl<T, Matcher<U>>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L404) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MatcherCastImpl<T, Matcher<U>>`；代表操作：`Cast`。

### [`MatcherCastImpl<T, Matcher<U>>.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L411) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MatcherCastImpl<T, Matcher<U>>.Impl`；基类 / 接口：`: public MatcherInterface<T>`；代表操作：`Impl`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`source_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L451)|`Matcher<U>`|`MatcherCastImpl<T, Matcher<U>>.Impl` 的成员，承载 `Matcher<U>`|3001|

### [`MatcherCastImpl<T, Matcher<T>>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L458) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MatcherCastImpl<T, Matcher<T>>`；代表操作：`Cast`。

### [`MatcherBaseImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L465) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MatcherBaseImpl`；代表操作：`MatcherBaseImpl`、`() const`。

### [`MatcherBaseImpl<Derived<Ts...>>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L478) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MatcherBaseImpl<Derived<Ts...>>`；代表操作：`MatcherBaseImpl`、`() const`、`Apply`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`params_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L504)|`std::tuple<Ts...>`|`MatcherBaseImpl<Derived<Ts...>>` 的成员，承载 `std::tuple<Ts...>`|3001|

### [`TuplePrefix`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L613) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TuplePrefix`；代表操作：`Matches`、`ExplainMatchFailuresTo`。

### [`TuplePrefix<0>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L661) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TuplePrefix<0>`；代表操作：`Matches`、`ExplainMatchFailuresTo`。

### [`TransformTupleValuesHelper`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L706) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TransformTupleValuesHelper`；代表操作：`Run`。

### [`TransformTupleValuesHelper.IterateOverTuple`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L719) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TransformTupleValuesHelper.IterateOverTuple`；代表操作：`operator()`。

### [`TransformTupleValuesHelper.IterateOverTuple<Tup, 0>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L726) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TransformTupleValuesHelper.IterateOverTuple<Tup, 0>`；代表操作：`operator()`。

### [`AnythingMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L745) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `AnythingMatcher`；代表操作：`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

### [`IsNullMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L764) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `IsNullMatcher`；代表操作：`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

### [`NotNullMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L778) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `NotNullMatcher`；代表操作：`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

### [`RefMatcher<T&>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L807) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `RefMatcher<T&>`；代表操作：`RefMatcher`、`() const`。

### [`RefMatcher<T&>.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L831) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `RefMatcher<T&>.Impl`；基类 / 接口：`: public MatcherInterface<Super&>`；代表操作：`Impl`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

### [`StrEqualityMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L896) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `StrEqualityMatcher`；代表操作：`StrEqualityMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`、`DescribeToHelper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`string_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L957)|`StringType`|`StrEqualityMatcher` 的成员，承载 `StringType`|3001|
|[`expect_eq_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L958)|`bool`|`StrEqualityMatcher` 的成员，承载 `bool`|3001|
|[`case_sensitive_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L959)|`bool`|`StrEqualityMatcher` 的成员，承载 `bool`|3001|

### [`HasSubstrMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L966) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `HasSubstrMatcher`；代表操作：`HasSubstrMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`substring_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1013)|`StringType`|`HasSubstrMatcher` 的成员，承载 `StringType`|3001|

### [`StartsWithMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1020) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `StartsWithMatcher`；代表操作：`StartsWithMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`prefix_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1067)|`StringType`|`StartsWithMatcher` 的成员，承载 `StringType`|3001|

### [`EndsWithMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1074) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `EndsWithMatcher`；代表操作：`EndsWithMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`suffix_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1121)|`StringType`|`EndsWithMatcher` 的成员，承载 `StringType`|3001|

### [`WhenBase64UnescapedMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1126) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WhenBase64UnescapedMatcher`；代表操作：`WhenBase64UnescapedMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1160)|`Matcher<const std::string&>`|`WhenBase64UnescapedMatcher` 的成员，承载 `Matcher<const std::string&>`|3001|

### [`PairMatchBase`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1172) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PairMatchBase`；代表操作：`() const`。

### [`PairMatchBase.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1189) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PairMatchBase.Impl`；基类 / 接口：`: public MatcherInterface<Tuple>`；代表操作：`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

### [`Eq2Matcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1204) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Eq2Matcher`；基类 / 接口：`: public PairMatchBase<Eq2Matcher, std::equal_to<>>`；代表操作：`Desc()`。

### [`Ne2Matcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1208) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Ne2Matcher`；基类 / 接口：`: public PairMatchBase<Ne2Matcher, std::not_equal_to<>>`；代表操作：`Desc()`。

### [`Lt2Matcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1212) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Lt2Matcher`；基类 / 接口：`: public PairMatchBase<Lt2Matcher, std::less<>>`；代表操作：`Desc()`。

### [`Gt2Matcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1216) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Gt2Matcher`；基类 / 接口：`: public PairMatchBase<Gt2Matcher, std::greater<>>`；代表操作：`Desc()`。

### [`Le2Matcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1220) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Le2Matcher`；基类 / 接口：`: public PairMatchBase<Le2Matcher, std::less_equal<>>`；代表操作：`Desc()`。

### [`Ge2Matcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1224) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Ge2Matcher`；基类 / 接口：`: public PairMatchBase<Ge2Matcher, std::greater_equal<>>`；代表操作：`Desc()`。

### [`NotMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1234) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `NotMatcherImpl`；基类 / 接口：`: public MatcherInterface<const T&>`；代表操作：`NotMatcherImpl`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1252)|`Matcher<T>`|`NotMatcherImpl` 的成员，承载 `Matcher<T>`|3001|

### [`NotMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1258) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `NotMatcher`；代表操作：`NotMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1270)|`InnerMatcher`|`NotMatcher` 的成员，承载 `InnerMatcher`|3001|

### [`AllOfMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1278) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `AllOfMatcherImpl`；基类 / 接口：`: public MatcherInterface<const T&>`；代表操作：`AllOfMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1331)|`std::vector<Matcher<T>>`|`AllOfMatcherImpl` 的成员，承载 `std::vector<Matcher<T>>`|3001|

### [`VariadicMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1339) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `VariadicMatcher`；代表操作：`VariadicMatcher`、`() const`、`CreateVariadicMatcher`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1372)|`std::tuple<Args...>`|`VariadicMatcher` 的成员，承载 `std::tuple<Args...>`|3001|

### [`AnyOfMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1383) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `AnyOfMatcherImpl`；基类 / 接口：`: public MatcherInterface<const T&>`；代表操作：`AnyOfMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1436)|`std::vector<Matcher<T>>`|`AnyOfMatcherImpl` 的成员，承载 `std::vector<Matcher<T>>`|3001|

### [`ConditionalMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1445) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ConditionalMatcher`；代表操作：`ConditionalMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`condition_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1460)|`bool`|`ConditionalMatcher` 的成员，承载 `bool`|3001|
|[`matcher_true_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1461)|`MatcherTrue`|`ConditionalMatcher` 的成员，承载 `MatcherTrue`|3001|
|[`matcher_false_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1462)|`MatcherFalse`|`ConditionalMatcher` 的成员，承载 `MatcherFalse`|3001|

### [`SomeOfArrayMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1467) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SomeOfArrayMatcher`；代表操作：`SomeOfArrayMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1486)|`::std::vector<T>`|`SomeOfArrayMatcher` 的成员，承载 `::std::vector<T>`|3001|

### [`TrulyMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1498) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TrulyMatcher`；代表操作：`TrulyMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`predicate_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1529)|`Predicate`|`TrulyMatcher` 的成员，承载 `Predicate`|3001|

### [`MatcherAsPredicate`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1535) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MatcherAsPredicate`；代表操作：`MatcherAsPredicate`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1565)|`M`|`MatcherAsPredicate` 的成员，承载 `M`|3001|

### [`PredicateFormatterFromMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1571) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PredicateFormatterFromMatcher`；代表操作：`PredicateFormatterFromMatcher`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1615)|`M`|`PredicateFormatterFromMatcher` 的成员，承载 `M`|3001|

### [`IsNanMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1630) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `IsNanMatcher`；代表操作：`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

### [`FloatingEqMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1647) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FloatingEqMatcher`；代表操作：`FloatingEqMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`expected_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1783)|`FloatType`|`FloatingEqMatcher` 的成员，承载 `FloatType`|3001|
|[`nan_eq_nan_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1784)|`bool`|`FloatingEqMatcher` 的成员，承载 `bool`|3001|
|[`max_abs_error_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1786)|`FloatType`|`FloatingEqMatcher` 的成员，承载 `FloatType`|3001|

### [`FloatingEqMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1672) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FloatingEqMatcher.Impl`；基类 / 接口：`: public MatcherInterface<T>`；代表操作：`Impl`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`、`HasMaxAbsError`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`expected_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1758)|`FloatType`|`FloatingEqMatcher.Impl` 的成员，承载 `FloatType`|3001|
|[`nan_eq_nan_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1759)|`bool`|`FloatingEqMatcher.Impl` 的成员，承载 `bool`|3001|
|[`max_abs_error_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1761)|`FloatType`|`FloatingEqMatcher.Impl` 的成员，承载 `FloatType`|3001|

### [`FloatingEq2Matcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1795) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FloatingEq2Matcher`；代表操作：`FloatingEq2Matcher`、`() const`、`Init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`max_abs_error_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1860)|`FloatType`|`FloatingEq2Matcher` 的成员，承载 `FloatType`|3001|
|[`nan_eq_nan_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1861)|`bool`|`FloatingEq2Matcher` 的成员，承载 `bool`|3001|

### [`FloatingEq2Matcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1826) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FloatingEq2Matcher.Impl`；基类 / 接口：`: public MatcherInterface<Tuple>`；代表操作：`Impl`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`max_abs_error_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1852)|`FloatType`|`FloatingEq2Matcher.Impl` 的成员，承载 `FloatType`|3001|
|[`nan_eq_nan_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1853)|`bool`|`FloatingEq2Matcher.Impl` 的成员，承载 `bool`|3001|

### [`PointeeMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1867) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PointeeMatcher`；代表操作：`PointeeMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1918)|`InnerMatcher`|`PointeeMatcher` 的成员，承载 `InnerMatcher`|3001|

### [`PointeeMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1887) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PointeeMatcher.Impl`；基类 / 接口：`: public MatcherInterface<Pointer>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1915)|`Matcher<const Pointee&>`|`PointeeMatcher.Impl` 的成员，承载 `Matcher<const Pointee&>`|3001|

### [`PointerMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1926) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PointerMatcher`；代表操作：`PointerMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1976)|`InnerMatcher`|`PointerMatcher` 的成员，承载 `InnerMatcher`|3001|

### [`PointerMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1946) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PointerMatcher.Impl`；基类 / 接口：`: public MatcherInterface<PointerType>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1973)|`Matcher<Pointer>`|`PointerMatcher.Impl` 的成员，承载 `Matcher<Pointer>`|3001|

### [`WhenDynamicCastToMatcherBase`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L1987) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WhenDynamicCastToMatcherBase`；代表操作：`WhenDynamicCastToMatcherBase`、`DescribeTo`、`DescribeNegationTo`、`GetToName`、`GetCastTypeDescription`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2003)|`Matcher<To>`|`WhenDynamicCastToMatcherBase` 的成员，承载 `Matcher<To>`|3001|

### [`WhenDynamicCastToMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2016) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WhenDynamicCastToMatcher`；基类 / 接口：`: public WhenDynamicCastToMatcherBase<To>`；代表操作：`WhenDynamicCastToMatcher`、`MatchAndExplain`。

### [`WhenDynamicCastToMatcher<To&>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2031) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WhenDynamicCastToMatcher<To&>`；基类 / 接口：`: public WhenDynamicCastToMatcherBase<To&>`；代表操作：`WhenDynamicCastToMatcher`、`MatchAndExplain`。

### [`FieldMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2052) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FieldMatcher`；代表操作：`FieldMatcher`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`、`MatchAndExplainImpl`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Class`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2102)|`FieldType`|`FieldMatcher` 的成员，承载 `FieldType`|3001|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2103)|`Matcher<const FieldType&>`|`FieldMatcher` 的成员，承载 `Matcher<const FieldType&>`|3001|
|[`whose_field_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2107)|`std::string`|`FieldMatcher` 的成员，承载 `std::string`|3001|

### [`PropertyMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2116) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PropertyMatcher`；代表操作：`PropertyMatcher`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`、`MatchAndExplainImpl`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`property_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2170)|`Property`|`PropertyMatcher` 的成员，承载 `Property`|3001|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2171)|`Matcher<RefToConstProperty>`|`PropertyMatcher` 的成员，承载 `Matcher<RefToConstProperty>`|3001|
|[`whose_property_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2175)|`std::string`|`PropertyMatcher` 的成员，承载 `std::string`|3001|

### [`CallableTraits`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2181) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `CallableTraits`；代表操作：`CheckIsValid`、`Invoke`。

### [`CallableTraits<ResType (*)(ArgType)>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2194) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `CallableTraits<ResType (*)(ArgType)>`；代表操作：`CheckIsValid`、`Invoke`。

### [`ResultOfMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2211) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ResultOfMatcher`；代表操作：`ResultOfMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`result_description_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2291)|`std::string`|`ResultOfMatcher` 的成员，承载 `std::string`|3001|
|[`callable_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2292)|`CallableStorageType`|`ResultOfMatcher` 的成员，承载 `CallableStorageType`|3001|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2293)|`InnerMatcher`|`ResultOfMatcher` 的成员，承载 `InnerMatcher`|3001|

### [`ResultOfMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2235) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ResultOfMatcher.Impl`；基类 / 接口：`: public MatcherInterface<T>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`result_description_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2281)|`std::string`|`ResultOfMatcher.Impl` 的成员，承载 `std::string`|3001|
|[`callable_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2287)|`CallableStorageType`|`ResultOfMatcher.Impl` 的成员，承载 `CallableStorageType`|3001|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2288)|`Matcher<ResultType>`|`ResultOfMatcher.Impl` 的成员，承载 `Matcher<ResultType>`|3001|

### [`SizeIsMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2298) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SizeIsMatcher`；代表操作：`SizeIsMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2340)|`SizeMatcher`|`SizeIsMatcher` 的成员，承载 `SizeMatcher`|3001|

### [`SizeIsMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2309) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SizeIsMatcher.Impl`；基类 / 接口：`: public MatcherInterface<Container>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2336)|`Matcher<SizeType>`|`SizeIsMatcher.Impl` 的成员，承载 `Matcher<SizeType>`|3001|

### [`BeginEndDistanceIsMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2346) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BeginEndDistanceIsMatcher`；代表操作：`BeginEndDistanceIsMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`distance_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2396)|`DistanceMatcher`|`BeginEndDistanceIsMatcher` 的成员，承载 `DistanceMatcher`|3001|

### [`BeginEndDistanceIsMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2357) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BeginEndDistanceIsMatcher.Impl`；基类 / 接口：`: public MatcherInterface<Container>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`distance_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2392)|`Matcher<DistanceType>`|`BeginEndDistanceIsMatcher.Impl` 的成员，承载 `Matcher<DistanceType>`|3001|

### [`ContainerEqMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2410) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ContainerEqMatcher`；代表操作：`ContainerEqMatcher`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`expected_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2484)|`StlContainer`|`ContainerEqMatcher` 的成员，承载 `StlContainer`|3001|

### [`LessComparator`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2488) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `LessComparator`；代表操作：`operator()`。

### [`WhenSortedByMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2497) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WhenSortedByMatcher`；代表操作：`WhenSortedByMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`comparator_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2569)|`Comparator`|`WhenSortedByMatcher` 的成员，承载 `Comparator`|3001|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2570)|`ContainerMatcher`|`WhenSortedByMatcher` 的成员，承载 `ContainerMatcher`|3001|

### [`WhenSortedByMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2509) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WhenSortedByMatcher.Impl`；基类 / 接口：`: public MatcherInterface<LhsContainer>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`comparator_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2561)|`Comparator`|`WhenSortedByMatcher.Impl` 的成员，承载 `Comparator`|3001|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2562)|`Matcher<const ::std::vector<LhsValue>&>`|`WhenSortedByMatcher.Impl` 的成员，承载 `Matcher<const ::std::vector<LhsValue>&>`|3001|

### [`PointwiseMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2578) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PointwiseMatcher`；代表操作：`PointwiseMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tuple_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2690)|`TupleMatcher`|`PointwiseMatcher` 的成员，承载 `TupleMatcher`|3001|
|[`rhs_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2691)|`RhsStlContainer`|`PointwiseMatcher` 的成员，承载 `RhsStlContainer`|3001|

### [`PointwiseMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2609) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PointwiseMatcher.Impl`；基类 / 接口：`: public MatcherInterface<LhsContainer>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mono_tuple_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2685)|`Matcher<InnerMatcherArg>`|`PointwiseMatcher.Impl` 的成员，承载 `Matcher<InnerMatcherArg>`|3001|
|[`rhs_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2686)|`RhsStlContainer`|`PointwiseMatcher.Impl` 的成员，承载 `RhsStlContainer`|3001|

### [`QuantifierMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2696) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `QuantifierMatcherImpl`；基类 / 接口：`: public MatcherInterface<Container>`；代表操作：`QuantifierMatcherImpl`、`MatchAndExplainImpl`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2780)|`Matcher<const Element&>`|`QuantifierMatcherImpl` 的成员，承载 `Matcher<const Element&>`|3001|

### [`ContainsMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2786) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ContainsMatcherImpl`；基类 / 接口：`: public QuantifierMatcherImpl<Container>`；代表操作：`ContainsMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

### [`EachMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2812) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `EachMatcherImpl`；基类 / 接口：`: public QuantifierMatcherImpl<Container>`；代表操作：`EachMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

### [`ContainsTimesMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2838) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ContainsTimesMatcherImpl`；基类 / 接口：`: public QuantifierMatcherImpl<Container>`；代表操作：`ContainsTimesMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2866)|`Matcher<size_t>`|`ContainsTimesMatcherImpl` 的成员，承载 `Matcher<size_t>`|3001|

### [`ContainsTimesMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2871) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ContainsTimesMatcher`；代表操作：`ContainsTimesMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2883)|`M`|`ContainsTimesMatcher` 的成员，承载 `M`|3001|
|[`count_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2884)|`Matcher<size_t>`|`ContainsTimesMatcher` 的成员，承载 `Matcher<size_t>`|3001|

### [`ContainsMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2889) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ContainsMatcher`；代表操作：`ContainsMatcher`、`() const`、`Times`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2904)|`M`|`ContainsMatcher` 的成员，承载 `M`|3001|

### [`EachMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2909) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `EachMatcher`；代表操作：`EachMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2920)|`M`|`EachMatcher` 的成员，承载 `M`|3001|

### [`Rank1`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2923) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Rank1`；代表操作：—。

### [`Rank0`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2924) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Rank0`；基类 / 接口：`: Rank1`；代表操作：—。

### [`KeyMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2952) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `KeyMatcherImpl`；基类 / 接口：`: public MatcherInterface<PairType>`；代表操作：`KeyMatcherImpl`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2989)|`Matcher<const KeyType&>`|`KeyMatcherImpl` 的成员，承载 `Matcher<const KeyType&>`|3001|

### [`KeyMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L2994) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `KeyMatcher`；代表操作：`KeyMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_for_key_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3005)|`M`|`KeyMatcher` 的成员，承载 `M`|3001|

### [`AddressMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3010) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `AddressMatcher`；代表操作：`AddressMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3048)|`InnerMatcher`|`AddressMatcher` 的成员，承载 `InnerMatcher`|3001|

### [`AddressMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3022) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `AddressMatcher.Impl`；基类 / 接口：`: public MatcherInterface<Type>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3046)|`Matcher<Address>`|`AddressMatcher.Impl` 的成员，承载 `Matcher<Address>`|3001|

### [`PairMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3054) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PairMatcherImpl`；基类 / 接口：`: public MatcherInterface<PairType>`；代表操作：`PairMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`、`ExplainSuccess`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`first_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3131)|`Matcher<const FirstType&>`|`PairMatcherImpl` 的成员，承载 `Matcher<const FirstType&>`|3001|
|[`second_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3132)|`Matcher<const SecondType&>`|`PairMatcherImpl` 的成员，承载 `Matcher<const SecondType&>`|3001|

### [`PairMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3137) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `PairMatcher`；代表操作：`PairMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`first_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3149)|`FirstMatcher`|`PairMatcher` 的成员，承载 `FirstMatcher`|3001|
|[`second_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3150)|`SecondMatcher`|`PairMatcher` 的成员，承载 `SecondMatcher`|3001|

### [`FieldsAreMatcherImpl<Struct, IndexSequence<I...>>`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3275) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FieldsAreMatcherImpl<Struct, IndexSequence<I...>>`；基类 / 接口：`: public MatcherInterface<Struct>`；代表操作：`FieldsAreMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`、`MatchInternal`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3346)|`MatchersType`|`FieldsAreMatcherImpl<Struct, IndexSequence<I...>>` 的成员，承载 `MatchersType`|3001|

### [`FieldsAreMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3350) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FieldsAreMatcher`；代表操作：`FieldsAreMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3362)|`std::tuple<Inner...>`|`FieldsAreMatcher` 的成员，承载 `std::tuple<Inner...>`|3001|

### [`ElementsAreMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3367) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ElementsAreMatcherImpl`；基类 / 接口：`: public MatcherInterface<Container>`；代表操作：`ElementsAreMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`、`Elements`、`count`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3507)|`::std::vector<Matcher<const Element&>>`|`ElementsAreMatcherImpl` 的成员，承载 `::std::vector<Matcher<const Element&>>`|3001|

### [`UnorderedMatcherRequire`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3560) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `UnorderedMatcherRequire`；代表操作：—。

### [`UnorderedElementsAreMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3611) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `UnorderedElementsAreMatcherImpl`；基类 / 接口：`: public MatcherInterface<Container>, public UnorderedElementsAreMatcherImplBase`；代表操作：`UnorderedElementsAreMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`、`AnalyzeElements`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3684)|`::std::vector<Matcher<const Element&>>`|`UnorderedElementsAreMatcherImpl` 的成员，承载 `::std::vector<Matcher<const Element&>>`|3001|

### [`CastAndAppendTransform`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3690) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `CastAndAppendTransform`；代表操作：`operator()`。

### [`UnorderedElementsAreMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3699) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `UnorderedElementsAreMatcher`；代表操作：`UnorderedElementsAreMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3721)|`MatcherTuple`|`UnorderedElementsAreMatcher` 的成员，承载 `MatcherTuple`|3001|

### [`ElementsAreMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3726) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ElementsAreMatcher`；代表操作：`ElementsAreMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3750)|`MatcherTuple`|`ElementsAreMatcher` 的成员，承载 `MatcherTuple`|3001|

### [`UnorderedElementsAreArrayMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3755) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `UnorderedElementsAreArrayMatcher`；代表操作：`UnorderedElementsAreArrayMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`match_flags_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3770)|`UnorderedMatcherRequire::Flags`|`UnorderedElementsAreArrayMatcher` 的成员，承载 `UnorderedMatcherRequire::Flags`|3001|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3771)|`::std::vector<T>`|`UnorderedElementsAreArrayMatcher` 的成员，承载 `::std::vector<T>`|3001|

### [`ElementsAreArrayMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3776) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ElementsAreArrayMatcher`；代表操作：`ElementsAreArrayMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3792)|`::std::vector<T>`|`ElementsAreArrayMatcher` 的成员，承载 `::std::vector<T>`|3001|

### [`BoundSecondMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3805) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BoundSecondMatcher`；代表操作：`BoundSecondMatcher`、`() const`、`operator=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tuple2_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3856)|`Tuple2Matcher`|`BoundSecondMatcher` 的成员，承载 `Tuple2Matcher`|3001|
|[`second_value_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3857)|`Second`|`BoundSecondMatcher` 的成员，承载 `Second`|3001|

### [`BoundSecondMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3831) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `BoundSecondMatcher.Impl`；基类 / 接口：`: public MatcherInterface<T>`；代表操作：`Impl`、`DescribeTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mono_tuple2_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3852)|`Matcher<const ArgTuple&>`|`BoundSecondMatcher.Impl` 的成员，承载 `Matcher<const ArgTuple&>`|3001|
|[`second_value_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3853)|`Second`|`BoundSecondMatcher.Impl` 的成员，承载 `Second`|3001|

### [`OptionalMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3881) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `OptionalMatcher`；代表操作：`OptionalMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3929)|`ValueMatcher`|`OptionalMatcher` 的成员，承载 `ValueMatcher`|3001|

### [`OptionalMatcher.Impl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3892) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `OptionalMatcher.Impl`；基类 / 接口：`: public MatcherInterface<Optional>`；代表操作：`Impl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3925)|`Matcher<ValueType>`|`OptionalMatcher.Impl` 的成员，承载 `Matcher<ValueType>`|3001|

### [`VariantMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3941) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `VariantMatcher`；代表操作：`VariantMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`、`GetTypeName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L3989)|`::testing::Matcher<const T&>`|`VariantMatcher` 的成员，承载 `::testing::Matcher<const T&>`|3001|

### [`AnyCastMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L4002) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `AnyCastMatcher`；代表操作：`AnyCastMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`、`GetTypeName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L4050)|`::testing::Matcher<const T&>`|`AnyCastMatcher` 的成员，承载 `::testing::Matcher<const T&>`|3001|

### [`ArgsMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L4057) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ArgsMatcherImpl`；基类 / 接口：`: public MatcherInterface<ArgsTuple>`；代表操作：`ArgsMatcherImpl`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`、`PrintIndices`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L4115)|`MonomorphicInnerMatcher`|`ArgsMatcherImpl` 的成员，承载 `MonomorphicInnerMatcher`|3001|

### [`ArgsMatcher`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L4119) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ArgsMatcher`；代表操作：`ArgsMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inner_matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L4130)|`InnerMatcher`|`ArgsMatcher` 的成员，承载 `InnerMatcher`|3001|

### [`WithWhatMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L5271) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `WithWhatMatcherImpl`；代表操作：`WithWhatMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L5294)|`Matcher<std::string>`|`WithWhatMatcherImpl` 的成员，承载 `Matcher<std::string>`|3001|

### [`ExceptionMatcherImpl`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L5303) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ExceptionMatcherImpl`；代表操作：`ExceptionMatcherImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matcher_`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L5381)|`Matcher<const Err&>`|`ExceptionMatcherImpl` 的成员，承载 `Matcher<const Err&>`|3001|

### [`ExceptionMatcherImpl.NeverThrown`](../../../mars/googlemock/include/gmock/gmock-matchers.h#L5304) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ExceptionMatcherImpl.NeverThrown`；代表操作：`what() const noexcept`。

## 3002 · [`mars/googlemock/include/gmock/gmock-more-actions.h`](../../../mars/googlemock/include/gmock/gmock-more-actions.h) †

C++ 模拟对象 / 公开头文件 / gmock。上游：`3006`。下游：`2998`、`3008`、`3012`、`memory`、`utility`。

### [`InvokeArgumentAction`](../../../mars/googlemock/include/gmock/gmock-more-actions.h#L600) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `InvokeArgumentAction`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`params`](../../../mars/googlemock/include/gmock/gmock-more-actions.h#L615)|`internal::FlatTuple<Params...>`|`InvokeArgumentAction` 的成员，承载 `internal::FlatTuple<Params...>`|3002|

## 3003 · [`mars/googlemock/include/gmock/gmock-more-matchers.h`](../../../mars/googlemock/include/gmock/gmock-more-matchers.h) †

C++ 模拟对象 / 公开头文件 / gmock。上游：`3006`。下游：`3001`、`ostream`、`string`。

### [`IsEmptyMatcher`](../../../mars/googlemock/include/gmock/gmock-more-matchers.h#L64) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `IsEmptyMatcher`；代表操作：`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

## 3004 · [`mars/googlemock/include/gmock/gmock-nice-strict.h`](../../../mars/googlemock/include/gmock/gmock-nice-strict.h) †

C++ 模拟对象 / 公开头文件 / gmock。上游：`3006`。下游：`cstdint`、`3005`、`3012`、`type_traits`。

### [`NiceMockImpl`](../../../mars/googlemock/include/gmock/gmock-nice-strict.h#L111) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `NiceMockImpl`；代表操作：`NiceMockImpl`、`~NiceMockImpl`。

### [`NaggyMockImpl`](../../../mars/googlemock/include/gmock/gmock-nice-strict.h#L123) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `NaggyMockImpl`；代表操作：`NaggyMockImpl`、`~NaggyMockImpl`。

### [`StrictMockImpl`](../../../mars/googlemock/include/gmock/gmock-nice-strict.h#L135) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `StrictMockImpl`；代表操作：`StrictMockImpl`、`~StrictMockImpl`。

## 3005 · [`mars/googlemock/include/gmock/gmock-spec-builders.h`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h) †

C++ 模拟对象 / 公开头文件 / gmock。上游：`3000`、`3004`、`3018`。下游：`cstdint`、`functional`、`map`、`2998`、`2999`、`3001`、`3011`、`3012`、`3031`、`memory`、`ostream`、`set`、`sstream`、`stdexcept`、`string`、`type_traits`、`utility`、`vector`。

### [`UntypedOnCallSpecBase`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L239) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `UntypedOnCallSpecBase`；代表操作：`UntypedOnCallSpecBase`、`file() const`、`line`、`AssertSpecProperty`、`ExpectSpecProperty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L271)|`char*`|`UntypedOnCallSpecBase` 的成员，承载 `char*`|3005|
|[`line_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L272)|`int`|`UntypedOnCallSpecBase` 的成员，承载 `int`|3005|
|[`last_clause_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L276)|`Clause`|`UntypedOnCallSpecBase` 的成员，承载 `Clause`|3005|

### [`OnCallSpec`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L281) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `OnCallSpec`；基类 / 接口：`: public UntypedOnCallSpecBase`；代表操作：`OnCallSpec`、`Matches`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L349)|`ArgumentMatcherTuple`|`OnCallSpec` 的成员，承载 `ArgumentMatcherTuple`|3005|
|[`extra_matcher_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L350)|`Matcher<const ArgumentTuple&>`|`OnCallSpec` 的成员，承载 `Matcher<const ArgumentTuple&>`|3005|
|[`action_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L351)|`Action<F>`|`OnCallSpec` 的成员，承载 `Action<F>`|3005|

### [`ExpectationSet`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L560) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ExpectationSet`；代表操作：`ExpectationSet`、`operator==`、`operator!=`、`size`、`begin`、`end`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`expectations_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L609)|`Expectation::Set`|`ExpectationSet` 的成员，承载 `Expectation::Set`|3005|

### [`TypedExpectation<R(Args...)>`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L878) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TypedExpectation<R(Args...)>`；基类 / 接口：`: public ExpectationBase`；代表操作：`TypedExpectation`、`~TypedExpectation`、`MaybeDescribeExtraMatcherTo`、`GetHandle`、`Matches`、`GTEST_EXCLUSIVE_LOCK_REQUIRED_`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`GetActionForArguments`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1218)|`Action<F>*`|`TypedExpectation<R(Args...)>` 的成员，承载 `Action<F>*`|3005|
|[`owner_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1257)|`FunctionMocker<F>*`|`TypedExpectation<R(Args...)>` 的成员，承载 `FunctionMocker<F>*`|3005|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1258)|`ArgumentMatcherTuple`|`TypedExpectation<R(Args...)>` 的成员，承载 `ArgumentMatcherTuple`|3005|
|[`extra_matcher_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1259)|`Matcher<const ArgumentTuple&>`|`TypedExpectation<R(Args...)>` 的成员，承载 `Matcher<const ArgumentTuple&>`|3005|
|[`repeated_action_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1260)|`Action<F>`|`TypedExpectation<R(Args...)>` 的成员，承载 `Action<F>`|3005|

### [`TypedExpectation<R(Args...)>.ActionAdaptor`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1099) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `TypedExpectation<R(Args...)>.ActionAdaptor`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`once_action`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1100)|`std::shared_ptr<OnceAction<R(Args...)>>`|`TypedExpectation<R(Args...)>.ActionAdaptor` 的成员，承载 `std::shared_ptr<OnceAction<R(Args...)>>`|3005|

### [`MockSpec`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1282) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MockSpec`；代表操作：`MockSpec`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function_mocker_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1328)|`internal::FunctionMocker<F>*`|`MockSpec` 的成员，承载 `internal::FunctionMocker<F>*`|3005|
|[`matchers_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1330)|`ArgumentMatcherTuple`|`MockSpec` 的成员，承载 `ArgumentMatcherTuple`|3005|

### [`ReferenceOrValueWrapper`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1343) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReferenceOrValueWrapper`；代表操作：`ReferenceOrValueWrapper`、`Unwrap`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1360)|`T`|`ReferenceOrValueWrapper` 的成员，承载 `T`|3005|

### [`ReferenceOrValueWrapper<T&>`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1366) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `ReferenceOrValueWrapper<T&>`；代表操作：`ReferenceOrValueWrapper`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_ptr_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1376)|`T*`|`ReferenceOrValueWrapper<T&>` 的成员，承载 `T*`|3005|

### [`Cleanup`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1393) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `Cleanup`；代表操作：`Cleanup`、`~Cleanup`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`f_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1399)|`std::function<void()>`|`Cleanup` 的成员，承载 `std::function<void()>`|3005|

### [`UntypedFunctionMockerBase::UninterestingCallCleanupHandler`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1402) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `UntypedFunctionMockerBase::UninterestingCallCleanupHandler`；代表操作：`~UninterestingCallCleanupHandler`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`reaction`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1403)|`CallReaction`|`UntypedFunctionMockerBase::UninterestingCallCleanupHandler` 的成员，承载 `CallReaction`|3005|

### [`UntypedFunctionMockerBase::FailureCleanupHandler`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1411) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `UntypedFunctionMockerBase::FailureCleanupHandler`；代表操作：`~FailureCleanupHandler`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`untyped_expectation`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1415)|`ExpectationBase*`|`UntypedFunctionMockerBase::FailureCleanupHandler` 的成员，承载 `ExpectationBase*`|3005|
|[`found`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1416)|`bool`|`UntypedFunctionMockerBase::FailureCleanupHandler` 的成员，承载 `bool`|3005|
|[`is_excessive`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1417)|`bool`|`UntypedFunctionMockerBase::FailureCleanupHandler` 的成员，承载 `bool`|3005|

### [`FunctionMocker<R(Args...)>`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1441) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `FunctionMocker<R(Args...)>`；基类 / 接口：`: public UntypedFunctionMockerBase`；代表操作：`FunctionMocker`、`~FunctionMocker`、`GTEST_LOCK_EXCLUDED_`、`FindOnCallSpec(const ArgumentTuple& args) const`、`PerformDefaultAction`、`ClearDefaultActionsLocked`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`UntypedFindMatchingExpectation`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1643)|`ExpectationBase*`|`FunctionMocker<R(Args...)>` 的成员，承载 `ExpectationBase*`|3005|
|[`FindMatchingExpectationLocked`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1677)|`TypedExpectation<F>*`|`FunctionMocker<R(Args...)>` 的成员，承载 `TypedExpectation<F>*`|3005|

### [`MockFunction<R(Args...)>`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1908) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MockFunction<R(Args...)>`；代表操作：`MockFunction`、`AsStdFunction`、`Call`、`gmock_Call`、`~MockFunction`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mock_`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1939)|`FunctionMocker<R(Args...)>`|`MockFunction<R(Args...)>` 的成员，承载 `FunctionMocker<R(Args...)>`|3005|

### [`SignatureOf<R(Args...)>`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1958) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SignatureOf<R(Args...)>`；代表操作：—。

### [`SignatureOf<C<F>, typename std::enable_if<std::is_function<F>::value>::type>`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L1963) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock · `SignatureOf<C<F>, typename std::enable_if<std::is_function<F>::value>::type>`；基类 / 接口：`: SignatureOf<F>`；代表操作：—。

### [`MockFunction`](../../../mars/googlemock/include/gmock/gmock-spec-builders.h#L2033) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock · `MockFunction`；基类 / 接口：`: public internal::MockFunction<internal::SignatureOfT<F>>`；代表操作：—。

## 3011 · [`mars/googlemock/include/gmock/internal/gmock-internal-utils.h`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h) †

C++ 模拟对象 / 公开头文件 / gmock / internal。上游：`2998`、`3000`、`3001`、`3005`、`3006`、`3015`、`3016`。下游：`3012`、`3031`、`ostream`、`stdio.h`、`string`、`type_traits`、`vector`。

### [`KindOf`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L131) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `KindOf`；代表操作：—。

### [`FailureReporterInterface`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L222) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `FailureReporterInterface`；代表操作：`~FailureReporterInterface`、`ReportFailure`。

### [`WithoutMatchers`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L298) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `WithoutMatchers`；代表操作：`WithoutMatchers`、`WithoutMatchers GetWithoutMatchers`。

### [`StlContainerView`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L342) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `StlContainerView`；代表操作：`ConstReference`、`Copy`。

### [`StlContainerView<Element[N]>`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L357) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `StlContainerView<Element[N]>`；代表操作：`ConstReference`、`Copy`。

### [`StlContainerView< ::std::tuple<ElementPointer, Size> >`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L381) · class_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `StlContainerView< ::std::tuple<ElementPointer, Size> >`；代表操作：`ConstReference`、`Copy`。

### [`RemoveConstFromKey`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L408) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `RemoveConstFromKey`；代表操作：—。

### [`RemoveConstFromKey<std::pair<const K, V> >`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L414) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `RemoveConstFromKey<std::pair<const K, V> >`；代表操作：—。

### [`Function<R(Args...)>`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L457) · struct_specifier

C++ 模拟对象 / 公开头文件 / gmock / internal · `Function<R(Args...)>`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ArgumentCount`](../../../mars/googlemock/include/gmock/internal/gmock-internal-utils.h#L459)|`size_t`|`Function<R(Args...)>` 的成员，承载 `size_t`|3011|

## 3015 · [`mars/googlemock/src/gmock-cardinalities.cc`](../../../mars/googlemock/src/gmock-cardinalities.cc) †

C++ 模拟对象。上游：—。下游：`limits.h`、`2999`、`3011`、`3031`、`ostream`、`sstream`、`string`。

### [`BetweenCardinalityImpl`](../../../mars/googlemock/src/gmock-cardinalities.cc#L50) · class_specifier

C++ 模拟对象 · `BetweenCardinalityImpl`；基类 / 接口：`: public CardinalityInterface`；代表操作：`BetweenCardinalityImpl`、`ConservativeLowerBound`、`ConservativeUpperBound`、`IsSatisfiedByCallCount`、`IsSaturatedByCallCount`、`DescribeTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`min_`](../../../mars/googlemock/src/gmock-cardinalities.cc#L86)|`int`|`BetweenCardinalityImpl` 的成员，承载 `int`|3015|
|[`max_`](../../../mars/googlemock/src/gmock-cardinalities.cc#L87)|`int`|`BetweenCardinalityImpl` 的成员，承载 `int`|3015|

## 3016 · [`mars/googlemock/src/gmock-internal-utils.cc`](../../../mars/googlemock/src/gmock-internal-utils.cc) †

C++ 模拟对象。上游：—。下游：`array`、`cctype`、`cstdint`、`cstring`、`ctype.h`、`iostream`、`3006`、`3011`、`3012`、`3031`、`ostream`、`string`、`vector`。

### [`GoogleTestFailureReporter`](../../../mars/googlemock/src/gmock-internal-utils.cc#L101) · class_specifier

C++ 模拟对象 · `GoogleTestFailureReporter`；基类 / 接口：`: public FailureReporterInterface`；代表操作：`ReportFailure`。

## 3017 · [`mars/googlemock/src/gmock-matchers.cc`](../../../mars/googlemock/src/gmock-matchers.cc) †

C++ 模拟对象。上游：—。下游：`iostream`、`3001`、`sstream`、`string`、`string.h`、`vector`。

### [`MaxBipartiteMatchState`](../../../mars/googlemock/src/gmock-matchers.cc#L124) · class_specifier

C++ 模拟对象 · `MaxBipartiteMatchState`；代表操作：`MaxBipartiteMatchState`、`Compute`、`TryAugment`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kUnused`](../../../mars/googlemock/src/gmock-matchers.cc#L166)|`size_t`|`MaxBipartiteMatchState` 的成员，承载 `size_t`|3017|
|[`graph_`](../../../mars/googlemock/src/gmock-matchers.cc#L210)|`MatchMatrix*`|`MaxBipartiteMatchState` 的成员，承载 `MatchMatrix*`|3017|
|[`left_`](../../../mars/googlemock/src/gmock-matchers.cc#L222)|`::std::vector<size_t>`|`MaxBipartiteMatchState` 的成员，承载 `::std::vector<size_t>`|3017|
|[`right_`](../../../mars/googlemock/src/gmock-matchers.cc#L223)|`::std::vector<size_t>`|`MaxBipartiteMatchState` 的成员，承载 `::std::vector<size_t>`|3017|

## 3018 · [`mars/googlemock/src/gmock-spec-builders.cc`](../../../mars/googlemock/src/gmock-spec-builders.cc) †

C++ 模拟对象。上游：—。下游：`iostream`、`map`、`3005`、`3006`、`3031`、`3043`、`memory`、`qurt_event.h`、`set`、`sstream`、`stdlib.h`、`string`、`unistd.h`、`unordered_map`、`vector`。

### [`MockObjectState`](../../../mars/googlemock/src/gmock-spec-builders.cc#L464) · struct_specifier

C++ 模拟对象 · `MockObjectState`；代表操作：`MockObjectState`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`first_used_file`](../../../mars/googlemock/src/gmock-spec-builders.cc#L470)|`char*`|`MockObjectState` 的成员，承载 `char*`|3018|
|[`first_used_line`](../../../mars/googlemock/src/gmock-spec-builders.cc#L471)|`int`|`MockObjectState` 的成员，承载 `int`|3018|
|[`first_used_test_suite`](../../../mars/googlemock/src/gmock-spec-builders.cc#L472)|`::std::string`|`MockObjectState` 的成员，承载 `::std::string`|3018|
|[`first_used_test`](../../../mars/googlemock/src/gmock-spec-builders.cc#L473)|`::std::string`|`MockObjectState` 的成员，承载 `::std::string`|3018|
|[`leakable`](../../../mars/googlemock/src/gmock-spec-builders.cc#L474)|`bool`|`MockObjectState` 的成员，承载 `bool`|3018|
|[`function_mockers`](../../../mars/googlemock/src/gmock-spec-builders.cc#L475)|`FunctionMockers`|`MockObjectState` 的成员，承载 `FunctionMockers`|3018|

### [`MockObjectRegistry`](../../../mars/googlemock/src/gmock-spec-builders.cc#L482) · class_specifier

C++ 模拟对象 · `MockObjectRegistry`；代表操作：`~MockObjectRegistry`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`states_`](../../../mars/googlemock/src/gmock-spec-builders.cc#L542)|`StateMap`|`MockObjectRegistry` 的成员，承载 `StateMap`|3018|

## 3024 · [`mars/googletest/include/gtest/gtest-matchers.h`](../../../mars/googletest/include/gtest/gtest-matchers.h) †

C++ 单测框架 / 公开头文件 / gtest。上游：`3031`、`3038`、`3051`。下游：`atomic`、`functional`、`3027`、`3040`、`3043`、`memory`、`ostream`、`string`、`type_traits`。

### [`MatchResultListener`](../../../mars/googletest/include/gtest/gtest-matchers.h#L78) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatchResultListener`；代表操作：`MatchResultListener`、`~MatchResultListener`、`stream()`、`IsInterested`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`stream_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L104)|`::std::ostream*`|`MatchResultListener` 的成员，承载 `::std::ostream*`|3024|

### [`MatcherInterface`](../../../mars/googletest/include/gtest/gtest-matchers.h#L140) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatcherInterface`；基类 / 接口：`: public MatcherDescriberInterface`；代表操作：`MatchAndExplain`。

### [`DummyMatchResultListener`](../../../mars/googletest/include/gtest/gtest-matchers.h#L183) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `DummyMatchResultListener`；基类 / 接口：`: public MatchResultListener`；代表操作：`DummyMatchResultListener`。

### [`StreamMatchResultListener`](../../../mars/googletest/include/gtest/gtest-matchers.h#L195) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `StreamMatchResultListener`；基类 / 接口：`: public MatchResultListener`；代表操作：`StreamMatchResultListener`。

### [`SharedPayloadBase`](../../../mars/googletest/include/gtest/gtest-matchers.h#L206) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `SharedPayloadBase`；代表操作：`Ref`、`Unref`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ref`](../../../mars/googletest/include/gtest/gtest-matchers.h#L207)|`std::atomic<int>`|`SharedPayloadBase` 的成员，承载 `std::atomic<int>`|3024|

### [`SharedPayload`](../../../mars/googletest/include/gtest/gtest-matchers.h#L213) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `SharedPayload`；基类 / 接口：`: SharedPayloadBase`；代表操作：`SharedPayload`、`Destroy`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googletest/include/gtest/gtest-matchers.h#L221)|`T`|`SharedPayload` 的成员，承载 `T`|3024|

### [`MatcherBase`](../../../mars/googletest/include/gtest/gtest-matchers.h#L228) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatcherBase`；基类 / 接口：`: private MatcherDescriberInterface`；代表操作：`MatchAndExplain`、`Matches`、`DescribeTo`、`DescribeNegationTo`、`ExplainMatchResultTo`、`GetDescriber() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`vtable_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L452)|`VTable*`|`MatcherBase` 的成员，承载 `VTable*`|3024|
|[`buffer_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L453)|`Buffer`|`MatcherBase` 的成员，承载 `Buffer`|3024|

### [`MatcherBase.VTable`](../../../mars/googletest/include/gtest/gtest-matchers.h#L316) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatcherBase.VTable`；代表操作：`(*match_and_explain)`、`(*describe)`、`(*shared_destroy)`。

### [`MatcherBase.Buffer`](../../../mars/googletest/include/gtest/gtest-matchers.h#L380) · union_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatcherBase.Buffer`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/googletest/include/gtest/gtest-matchers.h#L382)|`void*`|`MatcherBase.Buffer` 的成员，承载 `void*`|3024|
|[`d`](../../../mars/googletest/include/gtest/gtest-matchers.h#L383)|`double`|`MatcherBase.Buffer` 的成员，承载 `double`|3024|
|[`i`](../../../mars/googletest/include/gtest/gtest-matchers.h#L384)|`int64_t`|`MatcherBase.Buffer` 的成员，承载 `int64_t`|3024|
|[`shared`](../../../mars/googletest/include/gtest/gtest-matchers.h#L386)|`SharedPayloadBase*`|`MatcherBase.Buffer` 的成员，承载 `SharedPayloadBase*`|3024|

### [`MatcherBase.ValuePolicy`](../../../mars/googletest/include/gtest/gtest-matchers.h#L403) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatcherBase.ValuePolicy`；代表操作：`Init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`shared_destroy`](../../../mars/googletest/include/gtest/gtest-matchers.h#L414)|`auto`|`MatcherBase.ValuePolicy` 的成员，承载 `auto`|3024|

### [`MatcherBase.ValuePolicy<M, false>`](../../../mars/googletest/include/gtest/gtest-matchers.h#L418) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatcherBase.ValuePolicy<M, false>`；代表操作：`Init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`shared_destroy`](../../../mars/googletest/include/gtest/gtest-matchers.h#L427)|`auto`|`MatcherBase.ValuePolicy<M, false>` 的成员，承载 `auto`|3024|

### [`MatcherBase.ValuePolicy<const MatcherInterface<U>*, B>`](../../../mars/googletest/include/gtest/gtest-matchers.h#L431) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatcherBase.ValuePolicy<const MatcherInterface<U>*, B>`；代表操作：`Init`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`shared_destroy`](../../../mars/googletest/include/gtest/gtest-matchers.h#L441)|`auto`|`MatcherBase.ValuePolicy<const MatcherInterface<U>*, B>` 的成员，承载 `auto`|3024|

### [`Matcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L463) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `Matcher`；基类 / 接口：`: public internal::MatcherBase<T>`；代表操作：`Matcher`。

### [`PolymorphicMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L617) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `PolymorphicMatcher`；代表操作：`PolymorphicMatcher`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impl_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L654)|`Impl`|`PolymorphicMatcher` 的成员，承载 `Impl`|3024|

### [`PolymorphicMatcher.MonomorphicImpl`](../../../mars/googletest/include/gtest/gtest-matchers.h#L636) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `PolymorphicMatcher.MonomorphicImpl`；基类 / 接口：`: public MatcherInterface<T>`；代表操作：`MonomorphicImpl`、`DescribeTo`、`DescribeNegationTo`、`MatchAndExplain`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impl_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L651)|`Impl`|`PolymorphicMatcher.MonomorphicImpl` 的成员，承载 `Impl`|3024|

### [`ComparisonBase`](../../../mars/googletest/include/gtest/gtest-matchers.h#L692) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `ComparisonBase`；代表操作：`ComparisonBase`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rhs_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L721)|`Rhs`|`ComparisonBase` 的成员，承载 `Rhs`|3024|

### [`EqMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L725) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `EqMatcher`；基类 / 接口：`: public ComparisonBase<EqMatcher<Rhs>, Rhs, std::equal_to<>>`；代表操作：`EqMatcher`、`Desc()`、`NegatedDesc()`。

### [`NeMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L733) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `NeMatcher`；基类 / 接口：`: public ComparisonBase<NeMatcher<Rhs>, Rhs, std::not_equal_to<>>`；代表操作：`NeMatcher`、`Desc()`、`NegatedDesc()`。

### [`LtMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L742) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `LtMatcher`；基类 / 接口：`: public ComparisonBase<LtMatcher<Rhs>, Rhs, std::less<>>`；代表操作：`LtMatcher`、`Desc()`、`NegatedDesc()`。

### [`GtMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L750) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `GtMatcher`；基类 / 接口：`: public ComparisonBase<GtMatcher<Rhs>, Rhs, std::greater<>>`；代表操作：`GtMatcher`、`Desc()`、`NegatedDesc()`。

### [`LeMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L758) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `LeMatcher`；基类 / 接口：`: public ComparisonBase<LeMatcher<Rhs>, Rhs, std::less_equal<>>`；代表操作：`LeMatcher`、`Desc()`、`NegatedDesc()`。

### [`GeMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L767) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `GeMatcher`；基类 / 接口：`: public ComparisonBase<GeMatcher<Rhs>, Rhs, std::greater_equal<>>`；代表操作：`GeMatcher`、`Desc()`、`NegatedDesc()`。

### [`MatchesRegexMatcher`](../../../mars/googletest/include/gtest/gtest-matchers.h#L783) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `MatchesRegexMatcher`；代表操作：`MatchesRegexMatcher`、`MatchAndExplain`、`DescribeTo`、`DescribeNegationTo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`regex_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L829)|`std::shared_ptr<const RE>`|`MatchesRegexMatcher` 的成员，承载 `std::shared_ptr<const RE>`|3024|
|[`full_match_`](../../../mars/googletest/include/gtest/gtest-matchers.h#L830)|`bool`|`MatchesRegexMatcher` 的成员，承载 `bool`|3024|

## 3026 · [`mars/googletest/include/gtest/gtest-param-test.h`](../../../mars/googletest/include/gtest/gtest-param-test.h) †

C++ 单测框架 / 公开头文件 / gtest。上游：`3031`。下游：`iterator`、`3040`、`3041`、`3043`、`utility`。

### [`FooTest`](../../../mars/googletest/include/gtest/gtest-param-test.h#L55) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `FooTest`；基类 / 接口：`: public ::testing::TestWithParam<const char*>`；代表操作：—。

### [`BaseTest`](../../../mars/googletest/include/gtest/gtest-param-test.h#L157) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `BaseTest`；基类 / 接口：`: public ::testing::Test`；代表操作：—。

### [`DerivedTest`](../../../mars/googletest/include/gtest/gtest-param-test.h#L162) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `DerivedTest`；基类 / 接口：`: public BaseTest, public ::testing::WithParamInterface<int>`；代表操作：—。

## 3027 · [`mars/googletest/include/gtest/gtest-printers.h`](../../../mars/googletest/include/gtest/gtest-printers.h) †

C++ 单测框架 / 公开头文件 / gtest。上游：`3024`、`3031`、`3041`、`3053`。下游：`absl/strings/internal/has_absl_stringify.h`、`absl/strings/str_cat.h`、`functional`、`3036`、`3040`、`3043`、`memory`、`ostream`、`sstream`、`string`、`tuple`、`type_traits`、`typeinfo`、`utility`、`vector`。

### [`ContainerPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L136) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `ContainerPrinter`；代表操作：`PrintValue`。

### [`FunctionPointerPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L173) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `FunctionPointerPrinter`；代表操作：`PrintValue`。

### [`PointerPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L188) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `PointerPrinter`；代表操作：`PrintValue`。

### [`LookupBlocker`](../../../mars/googletest/include/gtest/gtest-printers.h#L208) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `LookupBlocker`；代表操作：—。

### [`StreamPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L211) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `StreamPrinter`；代表操作：`PrintValue`。

### [`ProtobufPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L231) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `ProtobufPrinter`；代表操作：`PrintValue`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kProtobufOneLinerMaxLength`](../../../mars/googletest/include/gtest/gtest-printers.h#L235)|`size_t`|`ProtobufPrinter` 的成员，承载 `size_t`|3027|

### [`ConvertibleToIntegerPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L249) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `ConvertibleToIntegerPrinter`；代表操作：`PrintValue`。

### [`ConvertibleToStringViewPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L262) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `ConvertibleToStringViewPrinter`；代表操作：`PrintValue`。

### [`ConvertibleToAbslStringifyPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L271) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `ConvertibleToAbslStringifyPrinter`；代表操作：`PrintValue`。

### [`RawBytesPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L286) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `RawBytesPrinter`；代表操作：`PrintValue`。

### [`FallbackPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L298) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `FallbackPrinter`；代表操作：`PrintValue`。

### [`FindFirstPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L307) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `FindFirstPrinter`；基类 / 接口：`: FindFirstPrinter<T, E, Printers...>`；代表操作：—。

### [`FindFirstPrinter< T, decltype(Printer::PrintValue(std::declval<const T&>(), nullptr)), Printer, Printers...>`](../../../mars/googletest/include/gtest/gtest-printers.h#L310) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `FindFirstPrinter< T, decltype(Printer::PrintValue(std::declval<const T&>(), nullptr)), Printer, Printers...>`；代表操作：—。

### [`FormatForComparison`](../../../mars/googletest/include/gtest/gtest-printers.h#L355) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `FormatForComparison`；代表操作：`Format`。

### [`FormatForComparison<ToPrint[N], OtherOperand>`](../../../mars/googletest/include/gtest/gtest-printers.h#L364) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `FormatForComparison<ToPrint[N], OtherOperand>`；代表操作：`Format`。

### [`UniversalPrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L790) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter`；代表操作：`Print`、`GTEST_DISABLE_MSC_WARNINGS_POP_`、`UniversalPrintArray`、`str`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Print`](../../../mars/googletest/include/gtest/gtest-printers.h#L1147)|`class UniversalPrinter<T&> { public: // MSVC warns about adding const to a function type, so we`|`UniversalPrinter` 的成员，承载 `class UniversalPrinter<T&> { public: // MSVC warns about adding const to a function type, so we`|3027|

### [`UniversalPrinter.UniversalPrinter<const T>`](../../../mars/googletest/include/gtest/gtest-printers.h#L816) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<const T>`；基类 / 接口：`: public UniversalPrinter<T>`；代表操作：—。

### [`UniversalPrinter.UniversalPrinter<Any>`](../../../mars/googletest/include/gtest/gtest-printers.h#L823) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<Any>`；代表操作：`Print`、`GetTypeName`。

### [`UniversalPrinter.UniversalPrinter<Optional<T>>`](../../../mars/googletest/include/gtest/gtest-printers.h#L851) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<Optional<T>>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<decltype(Nullopt())>`](../../../mars/googletest/include/gtest/gtest-printers.h#L865) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<decltype(Nullopt())>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<Variant<T...>>`](../../../mars/googletest/include/gtest/gtest-printers.h#L879) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<Variant<T...>>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<Variant<T...>>.Visitor`](../../../mars/googletest/include/gtest/gtest-printers.h#L892) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<Variant<T...>>.Visitor`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`os`](../../../mars/googletest/include/gtest/gtest-printers.h#L899)|`::std::ostream*`|`UniversalPrinter.UniversalPrinter<Variant<T...>>.Visitor` 的成员，承载 `::std::ostream*`|3027|
|[`index`](../../../mars/googletest/include/gtest/gtest-printers.h#L900)|`std::size_t`|`UniversalPrinter.UniversalPrinter<Variant<T...>>.Visitor` 的成员，承载 `std::size_t`|3027|

### [`UniversalPrinter.UniversalPrinter<T[N]>`](../../../mars/googletest/include/gtest/gtest-printers.h#L953) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T[N]>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>`](../../../mars/googletest/include/gtest/gtest-printers.h#L964) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>`；代表操作：`Print`、`GTEST_DISABLE_MSC_WARNINGS_POP_`、`UniversalTersePrint`、`UniversalPrint`、`TersePrintPrefixToStrings`、`UniversalTersePrintTupleFieldsToStrings`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter`](../../../mars/googletest/include/gtest/gtest-printers.h#L987) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<T&>`](../../../mars/googletest/include/gtest/gtest-printers.h#L994) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<T&>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<std::reference_wrapper<T>>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1001) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<std::reference_wrapper<T>>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<T[N]>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1008) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<T[N]>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1015) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char*>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1026) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char*>`；基类 / 接口：`: public UniversalTersePrinter<const char*>`；代表操作：—。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char8_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1031) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char8_t*>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char8_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1042) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char8_t*>`；基类 / 接口：`: public UniversalTersePrinter<const char8_t*>`；代表操作：—。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char16_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1047) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char16_t*>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char16_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1058) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char16_t*>`；基类 / 接口：`: public UniversalTersePrinter<const char16_t*>`；代表操作：—。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char32_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1062) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const char32_t*>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char32_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1073) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<char32_t*>`；基类 / 接口：`: public UniversalTersePrinter<const char32_t*>`；代表操作：—。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const wchar_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1078) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<const wchar_t*>`；代表操作：`Print`。

### [`UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<wchar_t*>`](../../../mars/googletest/include/gtest/gtest-printers.h#L1091) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `UniversalPrinter.UniversalPrinter<T&>.UniversalTersePrinter<wchar_t*>`；代表操作：`Print`。

## 3030 · [`mars/googletest/include/gtest/gtest-typed-test.h`](../../../mars/googletest/include/gtest/gtest-typed-test.h) †

C++ 单测框架 / 公开头文件 / gtest。上游：`3031`、`3055`。下游：`3040`、`3043`、`3045`。

### [`FooTest`](../../../mars/googletest/include/gtest/gtest-typed-test.h#L48) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `FooTest`；基类 / 接口：`: public testing::Test`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`shared_`](../../../mars/googletest/include/gtest/gtest-typed-test.h#L52)|`T`|`FooTest` 的成员，承载 `T`|3030|
|[`value_`](../../../mars/googletest/include/gtest/gtest-typed-test.h#L53)|`T`|`FooTest` 的成员，承载 `T`|3030|

### [`FooTest`](../../../mars/googletest/include/gtest/gtest-typed-test.h#L126) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `FooTest`；基类 / 接口：`: public testing::Test`；代表操作：—。

## 3031 · [`mars/googletest/include/gtest/gtest.h`](../../../mars/googletest/include/gtest/gtest.h) †

C++ 单测框架 / 公开头文件 / gtest。上游：`2740`、`2887`、`2911`、`2999`、`3001`、`3005`、`3011`、`3015`、`3016`、`3018`、`3020`、`3028`、`3046`、`3050`、`3055`、`3056`、`3057`、`3496`、`3497`、`3498`、`3499`、`3500`、`3502`、`3503`、`3504`、`3506`、`3507`、`3510`、`3567`、`3725`、`3726`、`3755`、`3756`、`3769`、`3770`、`3771`、`3772`、`3773`、`3774`。下游：`cstddef`、`cstdint`、`iomanip`、`limits`、`3022`、`3023`、`3024`、`3025`、`3026`、`3027`、`3029`、`3030`、`3032`、`3033`、`3040`、`3044`、`memory`、`ostream`、`set`、`sstream`、`string`、`type_traits`、`vector`。

### [`GTestNonCopyable`](../../../mars/googletest/include/gtest/gtest.h#L197) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `GTestNonCopyable`；代表操作：`GTestNonCopyable`、`~GTestNonCopyable`。

### [`TestProperty`](../../../mars/googletest/include/gtest/gtest.h#L370) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `TestProperty`；代表操作：`TestProperty`、`key() const`、`value() const`、`SetValue`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`key_`](../../../mars/googletest/include/gtest/gtest.h#L389)|`std::string`|`TestProperty` 的成员，承载 `std::string`|3031|
|[`value_`](../../../mars/googletest/include/gtest/gtest.h#L391)|`std::string`|`TestProperty` 的成员，承载 `std::string`|3031|

### [`Environment`](../../../mars/googletest/include/gtest/gtest.h#L894) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `Environment`；代表操作：`~Environment`、`SetUp`、`TearDown`、`Setup()`。

### [`Environment.Setup_should_be_spelled_SetUp`](../../../mars/googletest/include/gtest/gtest.h#L908) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `Environment.Setup_should_be_spelled_SetUp`；代表操作：—。

### [`TestEventListener`](../../../mars/googletest/include/gtest/gtest.h#L926) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `TestEventListener`；代表操作：`~TestEventListener`、`OnTestProgramStart`、`OnTestIterationStart`、`OnEnvironmentsSetUpStart`、`OnEnvironmentsSetUpEnd`、`OnTestSuiteStart`。

### [`EmptyTestEventListener`](../../../mars/googletest/include/gtest/gtest.h#L993) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `EmptyTestEventListener`；基类 / 接口：`: public TestEventListener`；代表操作：`OnTestProgramStart`、`OnTestIterationStart`、`OnEnvironmentsSetUpStart`、`OnEnvironmentsSetUpEnd`、`OnTestSuiteStart`、`OnTestCaseStart`。

### [`faketype`](../../../mars/googletest/include/gtest/gtest.h#L1370) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest · `faketype`；代表操作：—。

### [`EqHelper`](../../../mars/googletest/include/gtest/gtest.h#L1386) · class_specifier

C++ 单测框架 / 公开头文件 / gtest · `EqHelper`；代表操作：`Compare`。

## 3038 · [`mars/googletest/include/gtest/internal/gtest-death-test-internal.h`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h) †

C++ 单测框架 / 公开头文件 / gtest / internal。上游：`3023`。下游：`3024`、`3040`、`memory`、`stdio.h`、`string`。

### [`DeathTestFactory`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h#L154) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `DeathTestFactory`；代表操作：`~DeathTestFactory`、`Create`。

### [`DefaultDeathTestFactory`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h#L163) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `DefaultDeathTestFactory`；基类 / 接口：`: public DeathTestFactory`；代表操作：`Create`。

### [`InternalRunDeathTestFlag`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h#L272) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `InternalRunDeathTestFlag`；代表操作：`InternalRunDeathTestFlag`、`~InternalRunDeathTestFlag`、`line`、`index`、`write_fd`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file_`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h#L288)|`std::string`|`InternalRunDeathTestFlag` 的成员，承载 `std::string`|3038|
|[`line_`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h#L289)|`int`|`InternalRunDeathTestFlag` 的成员，承载 `int`|3038|
|[`index_`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h#L290)|`int`|`InternalRunDeathTestFlag` 的成员，承载 `int`|3038|
|[`write_fd_`](../../../mars/googletest/include/gtest/internal/gtest-death-test-internal.h#L291)|`int`|`InternalRunDeathTestFlag` 的成员，承载 `int`|3038|

## 3040 · [`mars/googletest/include/gtest/internal/gtest-internal.h`](../../../mars/googletest/include/gtest/internal/gtest-internal.h) †

C++ 单测框架 / 公开头文件 / gtest / internal。上游：`3024`、`3026`、`3027`、`3029`、`3030`、`3031`、`3032`、`3038`、`3041`、`3051`、`3052`。下游：`cstdint`、`ctype.h`、`float.h`、`functional`、`iomanip`、`limits`、`map`、`3025`、`3039`、`3043`、`3044`、`3045`、`set`、`stdexcept`、`stdlib.h`、`string`、`string.h`、`sys/types.h`、`sys/wait.h`、`type_traits`、`unistd.h`、`utility`、`vector`。

### [`IgnoredValue`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L127) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `IgnoredValue`；代表操作：`IgnoredValue`。

### [`IgnoredValue.Sink`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L128) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `IgnoredValue.Sink`；代表操作：—。

### [`FloatingPoint`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L246) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `FloatingPoint`；代表操作：`FloatingPoint`、`ReinterpretBits`、`Infinity`、`exponent_bits`、`fraction_bits`、`sign_bit`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kBitCount`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L255)|`size_t`|`FloatingPoint` 的成员，承载 `size_t`|3040|
|[`kFractionBitCount`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L258)|`size_t`|`FloatingPoint` 的成员，承载 `size_t`|3040|
|[`kExponentBitCount`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L262)|`size_t`|`FloatingPoint` 的成员，承载 `size_t`|3040|
|[`kSignBitMask`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L265)|`Bits`|`FloatingPoint` 的成员，承载 `Bits`|3040|
|[`kFractionBitMask`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L268)|`Bits`|`FloatingPoint` 的成员，承载 `Bits`|3040|
|[`kExponentBitMask`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L272)|`Bits`|`FloatingPoint` 的成员，承载 `Bits`|3040|
|[`kMaxUlps`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L286)|`uint32_t`|`FloatingPoint` 的成员，承载 `uint32_t`|3040|
|[`u_`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L387)|`FloatingPointUnion`|`FloatingPoint` 的成员，承载 `FloatingPointUnion`|3040|

### [`FloatingPoint.FloatingPointUnion`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L348) · union_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `FloatingPoint.FloatingPointUnion`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value_`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L349)|`RawType`|`FloatingPoint.FloatingPointUnion` 的成员，承载 `RawType`|3040|
|[`bits_`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L350)|`Bits`|`FloatingPoint.FloatingPointUnion` 的成员，承载 `Bits`|3040|

### [`TypeIdHelper`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L404) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TypeIdHelper`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy_`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L409)|`bool`|`TypeIdHelper` 的成员，承载 `bool`|3040|

### [`TestFactoryBase`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L436) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TestFactoryBase`；代表操作：`~TestFactoryBase`、`TestFactoryBase`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CreateTest`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L442)|`Test*`|`TestFactoryBase` 的成员，承载 `Test*`|3040|

### [`TestFactoryImpl`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L455) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TestFactoryImpl`；基类 / 接口：`: public TestFactoryBase`；代表操作：`CreateTest() override`。

### [`CodeLocation`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L477) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `CodeLocation`；代表操作：`CodeLocation`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L481)|`std::string`|`CodeLocation` 的成员，承载 `std::string`|3040|
|[`line`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L482)|`int`|`CodeLocation` 的成员，承载 `int`|3040|

### [`SuiteApiResolver`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L500) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `SuiteApiResolver`；基类 / 接口：`: T`；代表操作：`GetSetUpCaseOrSuite`、`GetTearDownCaseOrSuite`。

### [`DefaultNameGenerator`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L661) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `DefaultNameGenerator`；代表操作：`GetName`。

### [`NameGeneratorSelector`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L669) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `NameGeneratorSelector`；代表操作：—。

### [`TypeParameterizedTest`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L698) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TypeParameterizedTest`；代表操作：`Register`。

### [`TypeParameterizedTest<Fixture, TestSel, internal::None>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L741) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TypeParameterizedTest<Fixture, TestSel, internal::None>`；代表操作：`Register`。

### [`TypeParameterizedTestSuite`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L762) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TypeParameterizedTestSuite`；代表操作：`Register`。

### [`TypeParameterizedTestSuite<Fixture, internal::None, Types>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L799) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TypeParameterizedTestSuite<Fixture, internal::None, Types>`；代表操作：`Register`。

### [`TrueWithString`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L842) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TrueWithString`；代表操作：`TrueWithString`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L847)|`std::string`|`TrueWithString` 的成员，承载 `std::string`|3040|

### [`HasDebugStringAndShortDebugString`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L881) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `HasDebugStringAndShortDebugString`；代表操作：`CheckDebugString`、`CheckShortDebugString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L899)|`bool`|`HasDebugStringAndShortDebugString` 的成员，承载 `bool`|3040|

### [`IsHashTable`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L954) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `IsHashTable`；代表操作：`test`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L964)|`bool`|`IsHashTable` 的成员，承载 `bool`|3040|

### [`IsRecursiveContainerImpl<C, false>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L975) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `IsRecursiveContainerImpl<C, false>`；基类 / 接口：`: public std::false_type`；代表操作：—。

### [`IsRecursiveContainerImpl<C, true>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L982) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `IsRecursiveContainerImpl<C, true>`；代表操作：—。

### [`IsRecursiveContainer`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L997) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `IsRecursiveContainer`；基类 / 接口：`: public IsRecursiveContainerImpl<C>::type`；代表操作：—。

### [`RelationToSourceReference`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1074) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `RelationToSourceReference`；代表操作：—。

### [`RelationToSourceCopy`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1075) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `RelationToSourceCopy`；代表操作：—。

### [`NativeArray`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1086) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `NativeArray`；代表操作：`NativeArray`、`~NativeArray`、`size`、`begin`、`end`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`array_`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1141)|`Element*`|`NativeArray` 的成员，承载 `Element*`|3040|
|[`size_`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1142)|`size_t`|`NativeArray` 的成员，承载 `size_t`|3040|

### [`IndexSequence`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1148) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `IndexSequence`；代表操作：—。

### [`DoubleSequence<true, IndexSequence<I...>, sizeofT>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1156) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `DoubleSequence<true, IndexSequence<I...>, sizeofT>`；代表操作：—。

### [`DoubleSequence<false, IndexSequence<I...>, sizeofT>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1160) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `DoubleSequence<false, IndexSequence<I...>, sizeofT>`；代表操作：—。

### [`MakeIndexSequenceImpl`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1167) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `MakeIndexSequenceImpl`；基类 / 接口：`: DoubleSequence<N % 2 == 1, typename MakeIndexSequenceImpl<N / 2>::type, N / 2>::type`；代表操作：—。

### [`MakeIndexSequenceImpl<0>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1172) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `MakeIndexSequenceImpl<0>`；基类 / 接口：`: IndexSequence<>`；代表操作：—。

### [`Ignore`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1181) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `Ignore`；代表操作：`Ignore`。

### [`ElemFromListImpl<IndexSequence<I...>>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1188) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ElemFromListImpl<IndexSequence<I...>>`；代表操作：`Apply`。

### [`ElemFromList`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1198) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ElemFromList`；代表操作：—。

### [`FlatTupleConstructTag`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1204) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `FlatTupleConstructTag`；代表操作：—。

### [`FlatTupleElemBase<FlatTuple<T...>, I>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1213) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `FlatTupleElemBase<FlatTuple<T...>, I>`；代表操作：`FlatTupleElemBase`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1219)|`value_type`|`FlatTupleElemBase<FlatTuple<T...>, I>` 的成员，承载 `value_type`|3040|

### [`FlatTupleBase<FlatTuple<T...>, IndexSequence<Idx...>>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1226) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `FlatTupleBase<FlatTuple<T...>, IndexSequence<Idx...>>`；基类 / 接口：`: FlatTupleElemBase<FlatTuple<T...>, Idx>...`；代表操作：`FlatTupleBase`、`Apply`。

### [`FlatTuple`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1266) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `FlatTuple`；基类 / 接口：`: private FlatTupleBase<FlatTuple<T...>, typename MakeIndexSequence<sizeof...(T)>::type>`；代表操作：`FlatTuple`。

### [`tuple_size<testing::internal::FlatTuple<Ts...>>`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1321) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `tuple_size<testing::internal::FlatTuple<Ts...>>`；基类 / 接口：`: std::integral_constant<size_t, sizeof...(Ts)>`；代表操作：—。

### [`NeverThrown`](../../../mars/googletest/include/gtest/internal/gtest-internal.h#L1363) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `NeverThrown`；代表操作：`what() const noexcept`。

## 3041 · [`mars/googletest/include/gtest/internal/gtest-param-util.h`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h) †

C++ 单测框架 / 公开头文件 / gtest / internal。上游：`3026`。下游：`cassert`、`ctype.h`、`iterator`、`map`、`3027`、`3029`、`3040`、`3043`、`memory`、`ostream`、`set`、`string`、`tuple`、`type_traits`、`utility`、`vector`。

### [`TestParamInfo`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L62) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TestParamInfo`；代表操作：`TestParamInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`param`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L65)|`ParamType`|`TestParamInfo` 的成员，承载 `ParamType`|3041|
|[`index`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L66)|`size_t`|`TestParamInfo` 的成员，承载 `size_t`|3041|

### [`PrintToStringParamName`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L71) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `PrintToStringParamName`；代表操作：`operator()`。

### [`ParamIteratorInterface`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L98) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParamIteratorInterface`；代表操作：`~ParamIteratorInterface`、`Advance`、`Equals`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`BaseGenerator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L104)|`ParamGeneratorInterface<T>*`|`ParamIteratorInterface` 的成员，承载 `ParamGeneratorInterface<T>*`|3041|
|[`Clone`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L112)|`ParamIteratorInterface*`|`ParamIteratorInterface` 的成员，承载 `ParamIteratorInterface*`|3041|
|[`Current`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L117)|`T*`|`ParamIteratorInterface` 的成员，承载 `T*`|3041|

### [`ParamIterator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L128) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParamIterator`；代表操作：`ParamIterator`、`operator->() const`、`operator++`、`operator==`、`operator!=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impl_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L164)|`std::unique_ptr<ParamIteratorInterface<T>>`|`ParamIterator` 的成员，承载 `std::unique_ptr<ParamIteratorInterface<T>>`|3041|

### [`ParamGeneratorInterface`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L170) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParamGeneratorInterface`；代表操作：`~ParamGeneratorInterface`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Begin`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L177)|`ParamIteratorInterface<T>*`|`ParamGeneratorInterface` 的成员，承载 `ParamIteratorInterface<T>*`|3041|
|[`End`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L178)|`ParamIteratorInterface<T>*`|`ParamGeneratorInterface` 的成员，承载 `ParamIteratorInterface<T>*`|3041|

### [`ParamGenerator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L187) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParamGenerator`；代表操作：`ParamGenerator`、`begin`、`end`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`impl_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L203)|`std::shared_ptr<const ParamGeneratorInterface<T>>`|`ParamGenerator` 的成员，承载 `std::shared_ptr<const ParamGeneratorInterface<T>>`|3041|

### [`RangeGenerator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L211) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `RangeGenerator`；基类 / 接口：`: public ParamGeneratorInterface<T>`；代表操作：`RangeGenerator`、`~RangeGenerator`、`Begin() const override`、`End() const override`、`CalculateEndIndex`、`operator=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`begin_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L284)|`T`|`RangeGenerator` 的成员，承载 `T`|3041|
|[`end_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L285)|`T`|`RangeGenerator` 的成员，承载 `T`|3041|
|[`step_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L286)|`IncrementT`|`RangeGenerator` 的成员，承载 `IncrementT`|3041|
|[`end_index_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L289)|`int`|`RangeGenerator` 的成员，承载 `int`|3041|

### [`RangeGenerator.Iterator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L228) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `RangeGenerator.Iterator`；基类 / 接口：`: public ParamIteratorInterface<T>`；代表操作：`Iterator`、`~Iterator`、`BaseGenerator() const override`、`Advance`、`Clone() const override`、`Current() const override`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L268)|`ParamGeneratorInterface<T>*`|`RangeGenerator.Iterator` 的成员，承载 `ParamGeneratorInterface<T>*`|3041|
|[`value_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L269)|`T`|`RangeGenerator.Iterator` 的成员，承载 `T`|3041|
|[`index_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L270)|`int`|`RangeGenerator.Iterator` 的成员，承载 `int`|3041|
|[`step_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L271)|`IncrementT`|`RangeGenerator.Iterator` 的成员，承载 `IncrementT`|3041|

### [`ValuesInIteratorRangeGenerator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L297) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ValuesInIteratorRangeGenerator`；基类 / 接口：`: public ParamGeneratorInterface<T>`；代表操作：`ValuesInIteratorRangeGenerator`、`~ValuesInIteratorRangeGenerator`、`Begin() const override`、`End() const override`、`operator=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`container_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L373)|`ContainerType`|`ValuesInIteratorRangeGenerator` 的成员，承载 `ContainerType`|3041|

### [`ValuesInIteratorRangeGenerator.Iterator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L314) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ValuesInIteratorRangeGenerator.Iterator`；基类 / 接口：`: public ParamIteratorInterface<T>`；代表操作：`Iterator`、`~Iterator`、`BaseGenerator() const override`、`Advance`、`Clone() const override`、`Current() const override`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L360)|`ParamGeneratorInterface<T>*`|`ValuesInIteratorRangeGenerator.Iterator` 的成员，承载 `ParamGeneratorInterface<T>*`|3041|
|[`iterator_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L361)|`typename ContainerType::const_iterator`|`ValuesInIteratorRangeGenerator.Iterator` 的成员，承载 `typename ContainerType::const_iterator`|3041|
|[`value_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L367)|`std::unique_ptr<const T>`|`ValuesInIteratorRangeGenerator.Iterator` 的成员，承载 `std::unique_ptr<const T>`|3041|

### [`ParameterizedTestFactory`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L399) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParameterizedTestFactory`；基类 / 接口：`: public TestFactoryBase`；代表操作：`ParameterizedTestFactory`、`CreateTest() override`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`parameter_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L410)|`ParamType`|`ParameterizedTestFactory` 的成员，承载 `ParamType`|3041|

### [`TestMetaFactoryBase`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L421) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TestMetaFactoryBase`；代表操作：`~TestMetaFactoryBase`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CreateTestFactory`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L425)|`TestFactoryBase*`|`TestMetaFactoryBase` 的成员，承载 `TestFactoryBase*`|3041|

### [`TestMetaFactory`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L437) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TestMetaFactory`；基类 / 接口：`: public TestMetaFactoryBase<typename TestSuite::ParamType>`；代表操作：`TestMetaFactory`、`CreateTestFactory(ParamType parameter) override`。

### [`ParameterizedTestSuiteInfoBase`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L463) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParameterizedTestSuiteInfoBase`；代表操作：`~ParameterizedTestSuiteInfoBase`、`GetTestSuiteTypeId`、`RegisterTests`、`ParameterizedTestSuiteInfoBase`。

### [`ParameterizedTestSuiteInfo`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L506) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParameterizedTestSuiteInfo`；基类 / 接口：`: public ParameterizedTestSuiteInfoBase`；代表操作：`ParameterizedTestSuiteInfo`、`GetTestSuiteTypeId`、`AddTestPattern`、`AddTestSuiteInstantiation`、`RegisterTests`、`IsValidParamName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`test_suite_name_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L670)|`std::string`|`ParameterizedTestSuiteInfo` 的成员，承载 `std::string`|3041|
|[`code_location_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L671)|`CodeLocation`|`ParameterizedTestSuiteInfo` 的成员，承载 `CodeLocation`|3041|
|[`tests_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L672)|`TestInfoContainer`|`ParameterizedTestSuiteInfo` 的成员，承载 `TestInfoContainer`|3041|
|[`instantiations_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L673)|`InstantiationContainer`|`ParameterizedTestSuiteInfo` 的成员，承载 `InstantiationContainer`|3041|

### [`ParameterizedTestSuiteInfo.TestInfo`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L621) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParameterizedTestSuiteInfo.TestInfo`；代表操作：`TestInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`test_suite_base_name`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L630)|`std::string`|`ParameterizedTestSuiteInfo.TestInfo` 的成员，承载 `std::string`|3041|
|[`test_base_name`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L631)|`std::string`|`ParameterizedTestSuiteInfo.TestInfo` 的成员，承载 `std::string`|3041|
|[`test_meta_factory`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L632)|`std::unique_ptr<TestMetaFactoryBase<ParamType>>`|`ParameterizedTestSuiteInfo.TestInfo` 的成员，承载 `std::unique_ptr<TestMetaFactoryBase<ParamType>>`|3041|
|[`code_location`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L633)|`CodeLocation`|`ParameterizedTestSuiteInfo.TestInfo` 的成员，承载 `CodeLocation`|3041|

### [`ParameterizedTestSuiteInfo.InstantiationInfo`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L639) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParameterizedTestSuiteInfo.InstantiationInfo`；代表操作：`InstantiationInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L650)|`std::string`|名称|3041|
|[`generator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L651)|`GeneratorCreationFunc*`|`ParameterizedTestSuiteInfo.InstantiationInfo` 的成员，承载 `GeneratorCreationFunc*`|3041|
|[`name_func`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L652)|`ParamNameGeneratorFunc*`|`ParameterizedTestSuiteInfo.InstantiationInfo` 的成员，承载 `ParamNameGeneratorFunc*`|3041|
|[`file`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L653)|`char*`|`ParameterizedTestSuiteInfo.InstantiationInfo` 的成员，承载 `char*`|3041|
|[`line`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L654)|`int`|`ParameterizedTestSuiteInfo.InstantiationInfo` 的成员，承载 `int`|3041|

### [`ParameterizedTestSuiteRegistry`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L692) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParameterizedTestSuiteRegistry`；代表操作：`ParameterizedTestSuiteRegistry`、`~ParameterizedTestSuiteRegistry`、`GetTestSuitePatternHolder( const char* test_suite_name, CodeLocation code_location)`、`RegisterTests`、`GetTestCasePatternHolder( const char* test_case_name, CodeLocation code_location)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`test_suite_infos_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L750)|`TestSuiteInfoContainer`|`ParameterizedTestSuiteRegistry` 的成员，承载 `TestSuiteInfoContainer`|3041|

### [`TypeParameterizedTestSuiteRegistry`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L761) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TypeParameterizedTestSuiteRegistry`；代表操作：`RegisterTestSuite`、`RegisterInstantiation`、`CheckForInstantiations`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`suites_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L783)|`std::map<std::string, TypeParameterizedTestSuiteInfo>`|`TypeParameterizedTestSuiteRegistry` 的成员，承载 `std::map<std::string, TypeParameterizedTestSuiteInfo>`|3041|

### [`TypeParameterizedTestSuiteRegistry.TypeParameterizedTestSuiteInfo`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L775) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TypeParameterizedTestSuiteRegistry.TypeParameterizedTestSuiteInfo`；代表操作：`TypeParameterizedTestSuiteInfo`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`code_location`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L779)|`CodeLocation`|`TypeParameterizedTestSuiteRegistry.TypeParameterizedTestSuiteInfo` 的成员，承载 `CodeLocation`|3041|
|[`instantiated`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L780)|`bool`|`TypeParameterizedTestSuiteRegistry.TypeParameterizedTestSuiteInfo` 的成员，承载 `bool`|3041|

### [`ValueArray`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L800) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ValueArray`；代表操作：`ValueArray`、`() const`、`MakeVector`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L815)|`FlatTuple<Ts...>`|`ValueArray` 的成员，承载 `FlatTuple<Ts...>`|3041|

### [`CartesianProductGenerator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L821) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `CartesianProductGenerator`；基类 / 接口：`: public ParamGeneratorInterface<::std::tuple<T...>>`；代表操作：`CartesianProductGenerator`、`~CartesianProductGenerator`、`Begin() const override`、`End() const override`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`generators_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L934)|`std::tuple<ParamGenerator<T>...>`|`CartesianProductGenerator` 的成员，承载 `std::tuple<ParamGenerator<T>...>`|3041|

### [`CartesianProductGenerator.IteratorImpl<IndexSequence<I...>>`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L841) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `CartesianProductGenerator.IteratorImpl<IndexSequence<I...>>`；基类 / 接口：`: public ParamIteratorInterface<ParamType>`；代表操作：`IteratorImpl`、`~IteratorImpl`、`BaseGenerator() const override`、`Advance`、`Clone() const override`、`Current() const override`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L925)|`ParamGeneratorInterface<ParamType>*`|`CartesianProductGenerator.IteratorImpl<IndexSequence<I...>>` 的成员，承载 `ParamGeneratorInterface<ParamType>*`|3041|
|[`begin_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L926)|`std::tuple<typename ParamGenerator<T>::iterator...>`|`CartesianProductGenerator.IteratorImpl<IndexSequence<I...>>` 的成员，承载 `std::tuple<typename ParamGenerator<T>::iterator...>`|3041|
|[`end_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L927)|`std::tuple<typename ParamGenerator<T>::iterator...>`|`CartesianProductGenerator.IteratorImpl<IndexSequence<I...>>` 的成员，承载 `std::tuple<typename ParamGenerator<T>::iterator...>`|3041|
|[`current_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L928)|`std::tuple<typename ParamGenerator<T>::iterator...>`|`CartesianProductGenerator.IteratorImpl<IndexSequence<I...>>` 的成员，承载 `std::tuple<typename ParamGenerator<T>::iterator...>`|3041|
|[`current_value_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L929)|`std::shared_ptr<ParamType>`|`CartesianProductGenerator.IteratorImpl<IndexSequence<I...>>` 的成员，承载 `std::shared_ptr<ParamType>`|3041|

### [`CartesianProductHolder`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L938) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `CartesianProductHolder`；代表操作：`CartesianProductHolder`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`generators_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L948)|`std::tuple<Gen...>`|`CartesianProductHolder` 的成员，承载 `std::tuple<Gen...>`|3041|

### [`ParamGeneratorConverter`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L952) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParamGeneratorConverter`；基类 / 接口：`: public ParamGeneratorInterface<To>`；代表操作：`ParamGeneratorConverter`、`Begin() const override`、`End() const override`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`generator_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L1005)|`ParamGenerator<From>`|`ParamGeneratorConverter` 的成员，承载 `ParamGenerator<From>`|3041|

### [`ParamGeneratorConverter.Iterator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L965) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParamGeneratorConverter.Iterator`；基类 / 接口：`: public ParamIteratorInterface<To>`；代表操作：`Iterator`、`~Iterator`、`BaseGenerator() const override`、`Advance`、`Clone() const override`、`Current() const override`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L999)|`ParamGeneratorInterface<To>*`|`ParamGeneratorConverter.Iterator` 的成员，承载 `ParamGeneratorInterface<To>*`|3041|
|[`it_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L1000)|`ParamIterator<From>`|`ParamGeneratorConverter.Iterator` 的成员，承载 `ParamIterator<From>`|3041|
|[`end_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L1001)|`ParamIterator<From>`|`ParamGeneratorConverter.Iterator` 的成员，承载 `ParamIterator<From>`|3041|
|[`value_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L1002)|`std::shared_ptr<To>`|`ParamGeneratorConverter.Iterator` 的成员，承载 `std::shared_ptr<To>`|3041|

### [`ParamConverterGenerator`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L1009) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ParamConverterGenerator`；代表操作：`ParamConverterGenerator`、`() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`generator_`](../../../mars/googletest/include/gtest/internal/gtest-param-util.h#L1020)|`ParamGenerator<Gen>`|`ParamConverterGenerator` 的成员，承载 `ParamGenerator<Gen>`|3041|

## 3043 · [`mars/googletest/include/gtest/internal/gtest-port.h`](../../../mars/googletest/include/gtest/internal/gtest-port.h) †

C++ 单测框架 / 公开头文件 / gtest / internal。上游：`3012`、`3018`、`3022`、`3024`、`3025`、`3026`、`3027`、`3030`、`3032`、`3039`、`3040`、`3041`、`3044`、`3045`、`3048`、`3049`、`3050`、`3051`、`3052`、`3053`、`3054`、`3056`。下游：`AvailabilityMacros.h`、`TargetConditionals.h`、`absl/flags/declare.h`、`absl/flags/flag.h`、`absl/flags/reflection.h`、`absl/strings/string_view.h`、`absl/types/any.h`、`absl/types/optional.h`、`absl/types/variant.h`、`android/api-level.h`、`any`、`cerrno`、`condition_variable`、`cstdint`、`ctype.h`、`direct.h`、`io.h`、`iostream`、`limits`、`locale`、`3035`、`3042`、`memory`、`mutex`、`optional`、`ostream`、`pthread.h`、`re2/re2.h`、`regex.h`、`stddef.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`string_view`、`strings.h`、`sys/stat.h`、`sys/types.h`、`time.h`、`tuple`、`type_traits`、`typeinfo`、`unistd.h`、`variant`、`vector`。

### [`Secret`](../../../mars/googletest/include/gtest/internal/gtest-port.h#L925) · class_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `Secret`；代表操作：`Secret`。

### [`ConstRef`](../../../mars/googletest/include/gtest/internal/gtest-port.h#L1107) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ConstRef`；代表操作：—。

### [`ConstRef<T&>`](../../../mars/googletest/include/gtest/internal/gtest-port.h#L1111) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ConstRef<T&>`；代表操作：—。

## 3045 · [`mars/googletest/include/gtest/internal/gtest-type-util.h`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h)

C++ 单测框架 / 公开头文件 / gtest / internal。上游：`3030`、`3040`。下游：`acxx_demangle.h`、`cxxabi.h`、`3043`、`string`、`type_traits`、`typeinfo`。

### [`None`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L138) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `None`；代表操作：—。

### [`TemplateSel`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L153) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TemplateSel`；代表操作：—。

### [`TemplateSel.Bind`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L155) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `TemplateSel.Bind`；代表操作：—。

### [`Templates`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L163) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `Templates`；代表操作：—。

### [`Templates<Head_>`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L169) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `Templates<Head_>`；代表操作：—。

### [`Types`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L176) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `Types`；代表操作：—。

### [`Types<Head_>`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L182) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `Types<Head_>`；代表操作：—。

### [`ProxyTypeList`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L190) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `ProxyTypeList`；代表操作：—。

### [`is_proxy_type_list`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L195) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `is_proxy_type_list`；基类 / 接口：`: std::false_type`；代表操作：—。

### [`is_proxy_type_list<ProxyTypeList<Ts...>>`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L198) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `is_proxy_type_list<ProxyTypeList<Ts...>>`；基类 / 接口：`: std::true_type`；代表操作：—。

### [`GenerateTypeList`](../../../mars/googletest/include/gtest/internal/gtest-type-util.h#L204) · struct_specifier

C++ 单测框架 / 公开头文件 / gtest / internal · `GenerateTypeList`；代表操作：—。

## 3048 · [`mars/googletest/src/gtest-death-test.cc`](../../../mars/googletest/src/gtest-death-test.cc) †

C++ 单测框架。上游：—。下游：`crt_externs.h`、`errno.h`、`fcntl.h`、`functional`、`lib/fdio/fd.h`、`lib/fdio/io.h`、`lib/fdio/spawn.h`、`lib/zx/channel.h`、`lib/zx/port.h`、`lib/zx/process.h`、`lib/zx/socket.h`、`limits.h`、`3023`、`3025`、`3037`、`3043`、`3044`、`memory`、`signal.h`、`spawn.h`、`src/gtest-internal-inl.h`、`sstream`、`stdarg.h`、`string`、`sys/mman.h`、`sys/wait.h`、`utility`、`vector`、`windows.h`、`zircon/processargs.h`、`zircon/syscalls.h`、`zircon/syscalls/policy.h`、`zircon/syscalls/port.h`。

### [`DeathTestImpl`](../../../mars/googletest/src/gtest-death-test.cc#L404) · class_specifier

C++ 单测框架 · `DeathTestImpl`；基类 / 接口：`: public DeathTest`；代表操作：`DeathTestImpl`、`~DeathTestImpl`、`Abort`、`Passed`、`statement() const`、`spawned`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`statement_`](../../../mars/googletest/src/gtest-death-test.cc#L445)|`char*`|`DeathTestImpl` 的成员，承载 `char*`|3048|
|[`matcher_`](../../../mars/googletest/src/gtest-death-test.cc#L447)|`Matcher<const std::string&>`|`DeathTestImpl` 的成员，承载 `Matcher<const std::string&>`|3048|
|[`spawned_`](../../../mars/googletest/src/gtest-death-test.cc#L449)|`bool`|`DeathTestImpl` 的成员，承载 `bool`|3048|
|[`status_`](../../../mars/googletest/src/gtest-death-test.cc#L451)|`int`|`DeathTestImpl` 的成员，承载 `int`|3048|
|[`outcome_`](../../../mars/googletest/src/gtest-death-test.cc#L453)|`DeathTestOutcome`|`DeathTestImpl` 的成员，承载 `DeathTestOutcome`|3048|
|[`read_fd_`](../../../mars/googletest/src/gtest-death-test.cc#L457)|`int`|`DeathTestImpl` 的成员，承载 `int`|3048|
|[`write_fd_`](../../../mars/googletest/src/gtest-death-test.cc#L461)|`int`|`DeathTestImpl` 的成员，承载 `int`|3048|

### [`WindowsDeathTest`](../../../mars/googletest/src/gtest-death-test.cc#L671) · class_specifier

C++ 单测框架 · `WindowsDeathTest`；基类 / 接口：`: public DeathTestImpl`；代表操作：`WindowsDeathTest`、`Wait`、`AssumeRole`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file_`](../../../mars/googletest/src/gtest-death-test.cc#L685)|`char*`|`WindowsDeathTest` 的成员，承载 `char*`|3048|
|[`line_`](../../../mars/googletest/src/gtest-death-test.cc#L687)|`int`|`WindowsDeathTest` 的成员，承载 `int`|3048|
|[`write_handle_`](../../../mars/googletest/src/gtest-death-test.cc#L689)|`AutoHandle`|`WindowsDeathTest` 的成员，承载 `AutoHandle`|3048|
|[`child_handle_`](../../../mars/googletest/src/gtest-death-test.cc#L691)|`AutoHandle`|`WindowsDeathTest` 的成员，承载 `AutoHandle`|3048|
|[`event_handle_`](../../../mars/googletest/src/gtest-death-test.cc#L696)|`AutoHandle`|`WindowsDeathTest` 的成员，承载 `AutoHandle`|3048|

### [`FuchsiaDeathTest`](../../../mars/googletest/src/gtest-death-test.cc#L831) · class_specifier

C++ 单测框架 · `FuchsiaDeathTest`；基类 / 接口：`: public DeathTestImpl`；代表操作：`FuchsiaDeathTest`、`Wait`、`AssumeRole`、`GetErrorLogs`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file_`](../../../mars/googletest/src/gtest-death-test.cc#L846)|`char*`|`FuchsiaDeathTest` 的成员，承载 `char*`|3048|
|[`line_`](../../../mars/googletest/src/gtest-death-test.cc#L848)|`int`|`FuchsiaDeathTest` 的成员，承载 `int`|3048|
|[`captured_stderr_`](../../../mars/googletest/src/gtest-death-test.cc#L850)|`std::string`|`FuchsiaDeathTest` 的成员，承载 `std::string`|3048|
|[`child_process_`](../../../mars/googletest/src/gtest-death-test.cc#L852)|`zx::process`|`FuchsiaDeathTest` 的成员，承载 `zx::process`|3048|
|[`exception_channel_`](../../../mars/googletest/src/gtest-death-test.cc#L853)|`zx::channel`|`FuchsiaDeathTest` 的成员，承载 `zx::channel`|3048|
|[`stderr_socket_`](../../../mars/googletest/src/gtest-death-test.cc#L854)|`zx::socket`|`FuchsiaDeathTest` 的成员，承载 `zx::socket`|3048|

### [`ForkingDeathTest`](../../../mars/googletest/src/gtest-death-test.cc#L1054) · class_specifier

C++ 单测框架 · `ForkingDeathTest`；基类 / 接口：`: public DeathTestImpl`；代表操作：`ForkingDeathTest`、`Wait`、`set_child_pid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`child_pid_`](../../../mars/googletest/src/gtest-death-test.cc#L1066)|`pid_t`|`ForkingDeathTest` 的成员，承载 `pid_t`|3048|

### [`NoExecDeathTest`](../../../mars/googletest/src/gtest-death-test.cc#L1090) · class_specifier

C++ 单测框架 · `NoExecDeathTest`；基类 / 接口：`: public ForkingDeathTest`；代表操作：`NoExecDeathTest`、`AssumeRole`。

### [`ExecDeathTest`](../../../mars/googletest/src/gtest-death-test.cc#L1145) · class_specifier

C++ 单测框架 · `ExecDeathTest`；基类 / 接口：`: public ForkingDeathTest`；代表操作：`ExecDeathTest`、`AssumeRole`、`GetArgvsForDeathTestChildProcess`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file_`](../../../mars/googletest/src/gtest-death-test.cc#L1165)|`char*`|`ExecDeathTest` 的成员，承载 `char*`|3048|
|[`line_`](../../../mars/googletest/src/gtest-death-test.cc#L1167)|`int`|`ExecDeathTest` 的成员，承载 `int`|3048|

### [`ExecDeathTestArgs`](../../../mars/googletest/src/gtest-death-test.cc#L1172) · struct_specifier

C++ 单测框架 · `ExecDeathTestArgs`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`argv`](../../../mars/googletest/src/gtest-death-test.cc#L1173)|`char*`|`ExecDeathTestArgs` 的成员，承载 `char*`|3048|
|[`close_fd`](../../../mars/googletest/src/gtest-death-test.cc#L1174)|`int`|`ExecDeathTestArgs` 的成员，承载 `int`|3048|

## 3050 · [`mars/googletest/src/gtest-internal-inl.h`](../../../mars/googletest/src/gtest-internal-inl.h) †

C++ 单测框架。上游：—。下游：`algorithm`、`arpa/inet.h`、`cstdint`、`errno.h`、`3028`、`3031`、`3043`、`memory`、`netdb.h`、`set`、`stddef.h`、`stdlib.h`、`string`、`string.h`、`vector`、`windows.h`。

### [`GTestFlagSaver`](../../../mars/googletest/src/gtest-internal-inl.h#L140) · class_specifier

C++ 单测框架 · `GTestFlagSaver`；代表操作：`GTestFlagSaver`、`~GTestFlagSaver`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`also_run_disabled_tests_`](../../../mars/googletest/src/gtest-internal-inl.h#L196)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`break_on_failure_`](../../../mars/googletest/src/gtest-internal-inl.h#L197)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`catch_exceptions_`](../../../mars/googletest/src/gtest-internal-inl.h#L198)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`color_`](../../../mars/googletest/src/gtest-internal-inl.h#L199)|`std::string`|`GTestFlagSaver` 的成员，承载 `std::string`|3050|
|[`death_test_style_`](../../../mars/googletest/src/gtest-internal-inl.h#L200)|`std::string`|`GTestFlagSaver` 的成员，承载 `std::string`|3050|
|[`death_test_use_fork_`](../../../mars/googletest/src/gtest-internal-inl.h#L201)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`fail_fast_`](../../../mars/googletest/src/gtest-internal-inl.h#L202)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`filter_`](../../../mars/googletest/src/gtest-internal-inl.h#L203)|`std::string`|`GTestFlagSaver` 的成员，承载 `std::string`|3050|
|[`internal_run_death_test_`](../../../mars/googletest/src/gtest-internal-inl.h#L204)|`std::string`|`GTestFlagSaver` 的成员，承载 `std::string`|3050|
|[`list_tests_`](../../../mars/googletest/src/gtest-internal-inl.h#L205)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`output_`](../../../mars/googletest/src/gtest-internal-inl.h#L206)|`std::string`|`GTestFlagSaver` 的成员，承载 `std::string`|3050|
|[`brief_`](../../../mars/googletest/src/gtest-internal-inl.h#L207)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`print_time_`](../../../mars/googletest/src/gtest-internal-inl.h#L208)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`print_utf8_`](../../../mars/googletest/src/gtest-internal-inl.h#L209)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`random_seed_`](../../../mars/googletest/src/gtest-internal-inl.h#L210)|`int32_t`|`GTestFlagSaver` 的成员，承载 `int32_t`|3050|
|[`repeat_`](../../../mars/googletest/src/gtest-internal-inl.h#L211)|`int32_t`|`GTestFlagSaver` 的成员，承载 `int32_t`|3050|
|[`recreate_environments_when_repeating_`](../../../mars/googletest/src/gtest-internal-inl.h#L212)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`shuffle_`](../../../mars/googletest/src/gtest-internal-inl.h#L213)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|
|[`stack_trace_depth_`](../../../mars/googletest/src/gtest-internal-inl.h#L214)|`int32_t`|`GTestFlagSaver` 的成员，承载 `int32_t`|3050|
|[`stream_result_to_`](../../../mars/googletest/src/gtest-internal-inl.h#L215)|`std::string`|`GTestFlagSaver` 的成员，承载 `std::string`|3050|
|[`throw_on_failure_`](../../../mars/googletest/src/gtest-internal-inl.h#L216)|`bool`|`GTestFlagSaver` 的成员，承载 `bool`|3050|

### [`TestPropertyKeyIs`](../../../mars/googletest/src/gtest-internal-inl.h#L342) · class_specifier

C++ 单测框架 · `TestPropertyKeyIs`；代表操作：`TestPropertyKeyIs`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`key_`](../../../mars/googletest/src/gtest-internal-inl.h#L355)|`std::string`|`TestPropertyKeyIs` 的成员，承载 `std::string`|3050|

### [`OsStackTraceGetterInterface`](../../../mars/googletest/src/gtest-internal-inl.h#L408) · class_specifier

C++ 单测框架 · `OsStackTraceGetterInterface`；代表操作：`OsStackTraceGetterInterface`、`~OsStackTraceGetterInterface`、`CurrentStackTrace`、`UponLeavingGTest`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kElidedFramesMarker`](../../../mars/googletest/src/gtest-internal-inl.h#L428)|`char*`|`OsStackTraceGetterInterface` 的成员，承载 `char*`|3050|

### [`OsStackTraceGetter`](../../../mars/googletest/src/gtest-internal-inl.h#L437) · class_specifier

C++ 单测框架 · `OsStackTraceGetter`；基类 / 接口：`: public OsStackTraceGetterInterface`；代表操作：`OsStackTraceGetter`、`CurrentStackTrace`、`UponLeavingGTest`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex_`](../../../mars/googletest/src/gtest-internal-inl.h#L446)|`Mutex`|`OsStackTraceGetter` 的成员，承载 `Mutex`|3050|
|[`caller_frame_`](../../../mars/googletest/src/gtest-internal-inl.h#L452)|`void*`|`OsStackTraceGetter` 的成员，承载 `void*`|3050|

### [`TraceInfo`](../../../mars/googletest/src/gtest-internal-inl.h#L460) · struct_specifier

C++ 单测框架 · `TraceInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file`](../../../mars/googletest/src/gtest-internal-inl.h#L461)|`char*`|`TraceInfo` 的成员，承载 `char*`|3050|
|[`line`](../../../mars/googletest/src/gtest-internal-inl.h#L462)|`int`|`TraceInfo` 的成员，承载 `int`|3050|
|[`message`](../../../mars/googletest/src/gtest-internal-inl.h#L463)|`std::string`|`TraceInfo` 的成员，承载 `std::string`|3050|

### [`DefaultGlobalTestPartResultReporter`](../../../mars/googletest/src/gtest-internal-inl.h#L468) · class_specifier

C++ 单测框架 · `DefaultGlobalTestPartResultReporter`；基类 / 接口：`: public TestPartResultReporterInterface`；代表操作：`DefaultGlobalTestPartResultReporter`、`ReportTestPartResult`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`unit_test_`](../../../mars/googletest/src/gtest-internal-inl.h#L477)|`UnitTestImpl*`|`DefaultGlobalTestPartResultReporter` 的成员，承载 `UnitTestImpl*`|3050|

### [`DefaultPerThreadTestPartResultReporter`](../../../mars/googletest/src/gtest-internal-inl.h#L487) · class_specifier

C++ 单测框架 · `DefaultPerThreadTestPartResultReporter`；基类 / 接口：`: public TestPartResultReporterInterface`；代表操作：`DefaultPerThreadTestPartResultReporter`、`ReportTestPartResult`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`unit_test_`](../../../mars/googletest/src/gtest-internal-inl.h#L496)|`UnitTestImpl*`|`DefaultPerThreadTestPartResultReporter` 的成员，承载 `UnitTestImpl*`|3050|

### [`TestResultAccessor`](../../../mars/googletest/src/gtest-internal-inl.h#L1041) · class_specifier

C++ 单测框架 · `TestResultAccessor`；代表操作：`RecordProperty`、`ClearTestPartResults`。

### [`StreamingListener`](../../../mars/googletest/src/gtest-internal-inl.h#L1062) · class_specifier

C++ 单测框架 · `StreamingListener`；基类 / 接口：`: public EmptyTestEventListener`；代表操作：`UrlEncode`、`StreamingListener`、`OnTestProgramStart`、`OnTestProgramEnd`、`OnTestIterationStart`、`OnTestIterationEnd`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`socket_writer_`](../../../mars/googletest/src/gtest-internal-inl.h#L1205)|`std::unique_ptr<AbstractSocketWriter>`|`StreamingListener` 的成员，承载 `std::unique_ptr<AbstractSocketWriter>`|3050|

### [`StreamingListener.AbstractSocketWriter`](../../../mars/googletest/src/gtest-internal-inl.h#L1065) · class_specifier

C++ 单测框架 · `StreamingListener.AbstractSocketWriter`；代表操作：`~AbstractSocketWriter`、`Send`、`CloseConnection`、`SendLn`。

### [`StreamingListener.SocketWriter`](../../../mars/googletest/src/gtest-internal-inl.h#L1080) · class_specifier

C++ 单测框架 · `StreamingListener.SocketWriter`；基类 / 接口：`: public AbstractSocketWriter`；代表操作：`SocketWriter`、`~SocketWriter`、`Send`、`MakeConnection`、`CloseConnection`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sockfd_`](../../../mars/googletest/src/gtest-internal-inl.h#L1116)|`int`|`StreamingListener.SocketWriter` 的成员，承载 `int`|3050|
|[`host_name_`](../../../mars/googletest/src/gtest-internal-inl.h#L1117)|`std::string`|`StreamingListener.SocketWriter` 的成员，承载 `std::string`|3050|
|[`port_num_`](../../../mars/googletest/src/gtest-internal-inl.h#L1118)|`std::string`|`StreamingListener.SocketWriter` 的成员，承载 `std::string`|3050|

## 3052 · [`mars/googletest/src/gtest-port.cc`](../../../mars/googletest/src/gtest-port.cc) †

C++ 单测框架。上游：—。下游：`crtdbg.h`、`cstdint`、`devctl.h`、`fcntl.h`、`fstream`、`io.h`、`limits.h`、`mach/mach_init.h`、`mach/task.h`、`mach/vm_map.h`、`map`、`3025`、`3028`、`3040`、`3043`、`3044`、`memory`、`ostream`、`procinfo.h`、`src/gtest-internal-inl.h`、`stdio.h`、`stdlib.h`、`string`、`string.h`、`sys/procfs.h`、`sys/stat.h`、`sys/sysctl.h`、`sys/types.h`、`sys/user.h`、`unistd.h`、`utility`、`vector`、`windows.h`、`zircon/process.h`、`zircon/syscalls.h`。

### [`MemoryIsNotDeallocated`](../../../mars/googletest/src/gtest-port.cc#L357) · class_specifier

C++ 单测框架 · `MemoryIsNotDeallocated`；代表操作：`MemoryIsNotDeallocated`、`~MemoryIsNotDeallocated`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`old_crtdbg_flag_`](../../../mars/googletest/src/gtest-port.cc#L372)|`int`|`MemoryIsNotDeallocated` 的成员，承载 `int`|3052|

### [`ThreadWithParamSupport`](../../../mars/googletest/src/gtest-port.cc#L428) · class_specifier

C++ 单测框架 · `ThreadWithParamSupport`；基类 / 接口：`: public ThreadWithParamBase`；代表操作：`CreateThread`、`ThreadMain`、`ThreadWithParamSupport`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`WINAPI`](../../../mars/googletest/src/gtest-port.cc#L458)|`DWORD`|`ThreadWithParamSupport` 的成员，承载 `DWORD`|3052|

### [`ThreadWithParamSupport.ThreadMainParam`](../../../mars/googletest/src/gtest-port.cc#L450) · struct_specifier

C++ 单测框架 · `ThreadWithParamSupport.ThreadMainParam`；代表操作：`ThreadMainParam`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`runnable_`](../../../mars/googletest/src/gtest-port.cc#L453)|`std::unique_ptr<Runnable>`|`ThreadWithParamSupport.ThreadMainParam` 的成员，承载 `std::unique_ptr<Runnable>`|3052|
|[`thread_can_start_`](../../../mars/googletest/src/gtest-port.cc#L455)|`Notification*`|`ThreadWithParamSupport.ThreadMainParam` 的成员，承载 `Notification*`|3052|

### [`ThreadLocalRegistryImpl`](../../../mars/googletest/src/gtest-port.cc#L492) · class_specifier

C++ 单测框架 · `ThreadLocalRegistryImpl`；代表操作：`GetValueOnCurrentThread( const ThreadLocalBase* thread_local_instance)`、`OnThreadLocalDestroyed`、`OnThreadExit`、`StartWatcherThreadFor`、`WatcherThreadFunc`、`GetThreadLocalsMapLocked()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`WINAPI`](../../../mars/googletest/src/gtest-port.cc#L621)|`DWORD`|`ThreadLocalRegistryImpl` 的成员，承载 `DWORD`|3052|
|[`mutex_`](../../../mars/googletest/src/gtest-port.cc#L642)|`Mutex`|`ThreadLocalRegistryImpl` 的成员，承载 `Mutex`|3052|
|[`thread_map_mutex_`](../../../mars/googletest/src/gtest-port.cc#L644)|`Mutex`|`ThreadLocalRegistryImpl` 的成员，承载 `Mutex`|3052|

### [`CapturedStream`](../../../mars/googletest/src/gtest-port.cc#L1032) · class_specifier

C++ 单测框架 · `CapturedStream`；代表操作：`CapturedStream`、`~CapturedStream`、`GetCapturedString`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fd_`](../../../mars/googletest/src/gtest-port.cc#L1135)|`int`|`CapturedStream` 的成员，承载 `int`|3052|
|[`uncaptured_fd_`](../../../mars/googletest/src/gtest-port.cc#L1136)|`int`|`CapturedStream` 的成员，承载 `int`|3052|
|[`filename_`](../../../mars/googletest/src/gtest-port.cc#L1138)|`::std::string`|`CapturedStream` 的成员，承载 `::std::string`|3052|

## 3056 · [`mars/googletest/src/gtest.cc`](../../../mars/googletest/src/gtest.cc) †

C++ 单测框架。上游：—。下游：`absl/container/flat_hash_set.h`、`absl/debugging/failure_signal_handler.h`、`absl/debugging/stacktrace.h`、`absl/debugging/symbolize.h`、`absl/flags/parse.h`、`absl/flags/usage.h`、`absl/strings/str_cat.h`、`absl/strings/str_replace.h`、`absl/strings/string_view.h`、`absl/strings/strip.h`、`algorithm`、`arpa/inet.h`、`chrono`、`cmath`、`crt_externs.h`、`crtdbg.h`、`cstdint`、`cstdlib`、`cstring`、`ctype.h`、`fcntl.h`、`initializer_list`、`io.h`、`iomanip`、`ios`、`iostream`、`iterator`、`limits`、`limits.h`、`list`、`map`、`3022`、`3028`、`3031`、`3037`、`3043`、`netdb.h`、`ostream`、`sched.h`、`set`、`src/gtest-internal-inl.h`、`sstream`、`stdarg.h`、`stdexcept`、`stdio.h`、`stdlib.h`、`string`、`strings.h`、`sys/mman.h`、`sys/socket.h`、`sys/stat.h`、`sys/time.h`、`sys/timeb.h`、`sys/types.h`、`time.h`、`unistd.h`、`unordered_set`、`utility`、`vector`、`wchar.h`、`wctype.h`、`windows.h`。

### [`FailureTest`](../../../mars/googletest/src/gtest.cc#L477) · class_specifier

C++ 单测框架 · `FailureTest`；基类 / 接口：`: public Test`；代表操作：`FailureTest`、`TestBody`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`loc_`](../../../mars/googletest/src/gtest.cc#L495)|`CodeLocation`|`FailureTest` 的成员，承载 `CodeLocation`|3056|
|[`error_message_`](../../../mars/googletest/src/gtest.cc#L496)|`std::string`|`FailureTest` 的成员，承载 `std::string`|3056|
|[`as_error_`](../../../mars/googletest/src/gtest.cc#L497)|`bool`|`FailureTest` 的成员，承载 `bool`|3056|

### [`UnitTestFilter`](../../../mars/googletest/src/gtest.cc#L757) · class_specifier

C++ 单测框架 · `UnitTestFilter`；代表操作：`UnitTestFilter`、`MatchesName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`glob_patterns_`](../../../mars/googletest/src/gtest.cc#L791)|`std::vector<std::string>`|`UnitTestFilter` 的成员，承载 `std::vector<std::string>`|3056|
|[`exact_match_patterns_`](../../../mars/googletest/src/gtest.cc#L792)|`std::unordered_set<std::string>`|`UnitTestFilter` 的成员，承载 `std::unordered_set<std::string>`|3056|

### [`PositiveAndNegativeUnitTestFilter`](../../../mars/googletest/src/gtest.cc#L795) · class_specifier

C++ 单测框架 · `PositiveAndNegativeUnitTestFilter`；代表操作：`PositiveAndNegativeUnitTestFilter`、`MatchesTest`、`MatchesName`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`positive_filter_`](../../../mars/googletest/src/gtest.cc#L845)|`UnitTestFilter`|`PositiveAndNegativeUnitTestFilter` 的成员，承载 `UnitTestFilter`|3056|
|[`negative_filter_`](../../../mars/googletest/src/gtest.cc#L846)|`UnitTestFilter`|`PositiveAndNegativeUnitTestFilter` 的成员，承载 `UnitTestFilter`|3056|

### [`Timer`](../../../mars/googletest/src/gtest.cc#L1149) · class_specifier

C++ 单测框架 · `Timer`；代表操作：`Timer`、`Elapsed`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start_`](../../../mars/googletest/src/gtest.cc#L1168)|`clock::time_point`|`Timer` 的成员，承载 `clock::time_point`|3056|

### [`InternalStrings`](../../../mars/googletest/src/gtest.cc#L1368) · class_specifier

C++ 单测框架 · `InternalStrings`；代表操作：`GetId`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ids_`](../../../mars/googletest/src/gtest.cc#L1379)|`IdMap`|`InternalStrings` 的成员，承载 `IdMap`|3056|

### [`Hunk`](../../../mars/googletest/src/gtest.cc#L1406) · class_specifier

C++ 单测框架 · `Hunk`；代表操作：`Hunk`、`PushLine`、`PrintTo`、`has_edits`、`FlushEdits`、`PrintHeader`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`left_start_`](../../../mars/googletest/src/gtest.cc#L1469)|`size_t`|`Hunk` 的成员，承载 `size_t`|3056|
|[`right_start_`](../../../mars/googletest/src/gtest.cc#L1469)|`size_t`|`Hunk` 的成员，承载 `size_t`|3056|
|[`adds_`](../../../mars/googletest/src/gtest.cc#L1470)|`size_t`|`Hunk` 的成员，承载 `size_t`|3056|
|[`removes_`](../../../mars/googletest/src/gtest.cc#L1470)|`size_t`|`Hunk` 的成员，承载 `size_t`|3056|
|[`common_`](../../../mars/googletest/src/gtest.cc#L1470)|`size_t`|`Hunk` 的成员，承载 `size_t`|3056|
|[`hunk_`](../../../mars/googletest/src/gtest.cc#L1471)|`std::list<std::pair<char, const char*> >`|`Hunk` 的成员，承载 `std::list<std::pair<char, const char*> >`|3056|
|[`hunk_adds_`](../../../mars/googletest/src/gtest.cc#L1471)|`std::list<std::pair<char, const char*> >`|`Hunk` 的成员，承载 `std::list<std::pair<char, const char*> >`|3056|
|[`hunk_removes_`](../../../mars/googletest/src/gtest.cc#L1471)|`std::list<std::pair<char, const char*> >`|`Hunk` 的成员，承载 `std::list<std::pair<char, const char*> >`|3056|

### [`PrettyUnitTestResultPrinter`](../../../mars/googletest/src/gtest.cc#L3352) · class_specifier

C++ 单测框架 · `PrettyUnitTestResultPrinter`；基类 / 接口：`: public TestEventListener`；代表操作：`PrettyUnitTestResultPrinter`、`PrintTestName`、`OnTestProgramStart`、`OnTestIterationStart`、`OnEnvironmentsSetUpStart`、`OnEnvironmentsSetUpEnd`。

### [`BriefUnitTestResultPrinter`](../../../mars/googletest/src/gtest.cc#L3660) · class_specifier

C++ 单测框架 · `BriefUnitTestResultPrinter`；基类 / 接口：`: public TestEventListener`；代表操作：`BriefUnitTestResultPrinter`、`PrintTestName`、`OnTestProgramStart`、`OnTestIterationStart`、`OnEnvironmentsSetUpStart`、`OnEnvironmentsSetUpEnd`。

### [`TestEventRepeater`](../../../mars/googletest/src/gtest.cc#L3765) · class_specifier

C++ 单测框架 · `TestEventRepeater`；基类 / 接口：`: public TestEventListener`；代表操作：`TestEventRepeater`、`~TestEventRepeater`、`Append`、`forwarding_enabled`、`set_forwarding_enabled`、`OnTestProgramStart`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`Release`](../../../mars/googletest/src/gtest.cc#L3770)|`TestEventListener*`|`TestEventRepeater` 的成员，承载 `TestEventListener*`|3056|
|[`forwarding_enabled_`](../../../mars/googletest/src/gtest.cc#L3803)|`bool`|`TestEventRepeater` 的成员，承载 `bool`|3056|
|[`listeners_`](../../../mars/googletest/src/gtest.cc#L3805)|`std::vector<TestEventListener*>`|`TestEventRepeater` 的成员，承载 `std::vector<TestEventListener*>`|3056|

### [`XmlUnitTestResultPrinter`](../../../mars/googletest/src/gtest.cc#L3897) · class_specifier

C++ 单测框架 · `XmlUnitTestResultPrinter`；基类 / 接口：`: public EmptyTestEventListener`；代表操作：`XmlUnitTestResultPrinter`、`OnTestIterationEnd`、`ListTestsMatchingFilter`、`PrintXmlTestsList`、`IsNormalizableWhitespace`、`IsValidXmlCharacter`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`output_file_`](../../../mars/googletest/src/gtest.cc#L3985)|`std::string`|`XmlUnitTestResultPrinter` 的成员，承载 `std::string`|3056|

### [`JsonUnitTestResultPrinter`](../../../mars/googletest/src/gtest.cc#L4454) · class_specifier

C++ 单测框架 · `JsonUnitTestResultPrinter`；基类 / 接口：`: public EmptyTestEventListener`；代表操作：`JsonUnitTestResultPrinter`、`OnTestIterationEnd`、`PrintJsonTestList`、`EscapeJson`、`OutputJsonKey`、`OutputJsonTestSuiteForTestResult`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`output_file_`](../../../mars/googletest/src/gtest.cc#L4508)|`std::string`|`JsonUnitTestResultPrinter` 的成员，承载 `std::string`|3056|

### [`ScopedPrematureExitFile`](../../../mars/googletest/src/gtest.cc#L5036) · class_specifier

C++ 单测框架 · `ScopedPrematureExitFile`；代表操作：`ScopedPrematureExitFile`、`~ScopedPrematureExitFile`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`premature_exit_filepath_`](../../../mars/googletest/src/gtest.cc#L5066)|`std::string`|`ScopedPrematureExitFile` 的成员，承载 `std::string`|3056|

### [`TestSuiteNameIs`](../../../mars/googletest/src/gtest.cc#L5722) · class_specifier

C++ 单测框架 · `TestSuiteNameIs`；代表操作：`TestSuiteNameIs`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name_`](../../../mars/googletest/src/gtest.cc#L5734)|`std::string`|`TestSuiteNameIs` 的成员，承载 `std::string`|3056|

### [`ClassUniqueToAlwaysTrue`](../../../mars/googletest/src/gtest.cc#L6307) · class_specifier

C++ 单测框架 · `ClassUniqueToAlwaysTrue`；代表操作：—。

## 3128 · [`mars/openssl/include/openssl/aes.h`](../../../mars/openssl/include/openssl/aes.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`、`stddef.h`。

### [`aes_key_st`](../../../mars/openssl/include/openssl/aes.h#L31) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `aes_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rd_key`](../../../mars/openssl/include/openssl/aes.h#L33)|`unsigned long`|`aes_key_st` 的成员，承载 `unsigned long`|3128|
|[`rd_key`](../../../mars/openssl/include/openssl/aes.h#L35)|`unsigned int`|`aes_key_st` 的成员，承载 `unsigned int`|3128|
|[`rounds`](../../../mars/openssl/include/openssl/aes.h#L37)|`int`|`aes_key_st` 的成员，承载 `int`|3128|

## 3129 · [`mars/openssl/include/openssl/asn1.h`](../../../mars/openssl/include/openssl/asn1.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/asn1err.h`、`openssl/bio.h`、`openssl/bn.h`、`openssl/e_os2.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`、`openssl/symhacks.h`、`time.h`。

### [`asn1_string_st`](../../../mars/openssl/include/openssl/asn1.h#L146) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `asn1_string_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/include/openssl/asn1.h#L147)|`int`|长度|3129|
|[`type`](../../../mars/openssl/include/openssl/asn1.h#L148)|`int`|类型|3129|
|[`data`](../../../mars/openssl/include/openssl/asn1.h#L149)|`unsigned char*`|数据|3129|
|[`flags`](../../../mars/openssl/include/openssl/asn1.h#L155)|`long`|`asn1_string_st` 的成员，承载 `long`|3129|

### [`ASN1_ENCODING_st`](../../../mars/openssl/include/openssl/asn1.h#L164) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_ENCODING_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`enc`](../../../mars/openssl/include/openssl/asn1.h#L165)|`unsigned char*`|`ASN1_ENCODING_st` 的成员，承载 `unsigned char*`|3129|
|[`len`](../../../mars/openssl/include/openssl/asn1.h#L166)|`long`|`ASN1_ENCODING_st` 的成员，承载 `long`|3129|
|[`modified`](../../../mars/openssl/include/openssl/asn1.h#L167)|`int`|`ASN1_ENCODING_st` 的成员，承载 `int`|3129|

### [`asn1_string_table_st`](../../../mars/openssl/include/openssl/asn1.h#L186) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `asn1_string_table_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nid`](../../../mars/openssl/include/openssl/asn1.h#L187)|`int`|`asn1_string_table_st` 的成员，承载 `int`|3129|
|[`minsize`](../../../mars/openssl/include/openssl/asn1.h#L188)|`long`|`asn1_string_table_st` 的成员，承载 `long`|3129|
|[`maxsize`](../../../mars/openssl/include/openssl/asn1.h#L189)|`long`|`asn1_string_table_st` 的成员，承载 `long`|3129|
|[`mask`](../../../mars/openssl/include/openssl/asn1.h#L190)|`unsigned long`|`asn1_string_table_st` 的成员，承载 `unsigned long`|3129|
|[`flags`](../../../mars/openssl/include/openssl/asn1.h#L191)|`unsigned long`|`asn1_string_table_st` 的成员，承载 `unsigned long`|3129|

### [`asn1_type_st`](../../../mars/openssl/include/openssl/asn1.h#L444) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `asn1_type_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/asn1.h#L445)|`int`|类型|3129|
|[`value`](../../../mars/openssl/include/openssl/asn1.h#L472)|`union { char *ptr; ASN1_BOOLEAN boolean; ASN1_STRING *asn1_string; ASN1_OBJECT *object; ASN1_IN`|`asn1_type_st` 的成员，承载 `union { char *ptr; ASN1_BOOLEAN boolean; ASN1_STRING *asn1_string; ASN1_OBJECT *object; ASN1_IN`|3129|

### [`asn1_type_st.匿名@446`](../../../mars/openssl/include/openssl/asn1.h#L446) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `asn1_type_st.匿名@446`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/openssl/include/openssl/asn1.h#L447)|`char*`|`asn1_type_st.匿名@446` 的成员，承载 `char*`|3129|
|[`boolean`](../../../mars/openssl/include/openssl/asn1.h#L448)|`ASN1_BOOLEAN`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_BOOLEAN`|3129|
|[`asn1_string`](../../../mars/openssl/include/openssl/asn1.h#L449)|`ASN1_STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_STRING*`|3129|
|[`object`](../../../mars/openssl/include/openssl/asn1.h#L450)|`ASN1_OBJECT*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_OBJECT*`|3129|
|[`integer`](../../../mars/openssl/include/openssl/asn1.h#L451)|`ASN1_INTEGER*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_INTEGER*`|3129|
|[`enumerated`](../../../mars/openssl/include/openssl/asn1.h#L452)|`ASN1_ENUMERATED*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_ENUMERATED*`|3129|
|[`bit_string`](../../../mars/openssl/include/openssl/asn1.h#L453)|`ASN1_BIT_STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_BIT_STRING*`|3129|
|[`octet_string`](../../../mars/openssl/include/openssl/asn1.h#L454)|`ASN1_OCTET_STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_OCTET_STRING*`|3129|
|[`printablestring`](../../../mars/openssl/include/openssl/asn1.h#L455)|`ASN1_PRINTABLESTRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_PRINTABLESTRING*`|3129|
|[`t61string`](../../../mars/openssl/include/openssl/asn1.h#L456)|`ASN1_T61STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_T61STRING*`|3129|
|[`ia5string`](../../../mars/openssl/include/openssl/asn1.h#L457)|`ASN1_IA5STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_IA5STRING*`|3129|
|[`generalstring`](../../../mars/openssl/include/openssl/asn1.h#L458)|`ASN1_GENERALSTRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_GENERALSTRING*`|3129|
|[`bmpstring`](../../../mars/openssl/include/openssl/asn1.h#L459)|`ASN1_BMPSTRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_BMPSTRING*`|3129|
|[`universalstring`](../../../mars/openssl/include/openssl/asn1.h#L460)|`ASN1_UNIVERSALSTRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_UNIVERSALSTRING*`|3129|
|[`utctime`](../../../mars/openssl/include/openssl/asn1.h#L461)|`ASN1_UTCTIME*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_UTCTIME*`|3129|
|[`generalizedtime`](../../../mars/openssl/include/openssl/asn1.h#L462)|`ASN1_GENERALIZEDTIME*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_GENERALIZEDTIME*`|3129|
|[`visiblestring`](../../../mars/openssl/include/openssl/asn1.h#L463)|`ASN1_VISIBLESTRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_VISIBLESTRING*`|3129|
|[`utf8string`](../../../mars/openssl/include/openssl/asn1.h#L464)|`ASN1_UTF8STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_UTF8STRING*`|3129|
|[`set`](../../../mars/openssl/include/openssl/asn1.h#L469)|`ASN1_STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_STRING*`|3129|
|[`sequence`](../../../mars/openssl/include/openssl/asn1.h#L470)|`ASN1_STRING*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_STRING*`|3129|
|[`asn1_value`](../../../mars/openssl/include/openssl/asn1.h#L471)|`ASN1_VALUE*`|`asn1_type_st.匿名@446` 的成员，承载 `ASN1_VALUE*`|3129|

### [`BIT_STRING_BITNAME_st`](../../../mars/openssl/include/openssl/asn1.h#L483) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `BIT_STRING_BITNAME_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitnum`](../../../mars/openssl/include/openssl/asn1.h#L484)|`int`|`BIT_STRING_BITNAME_st` 的成员，承载 `int`|3129|
|[`lname`](../../../mars/openssl/include/openssl/asn1.h#L485)|`char*`|`BIT_STRING_BITNAME_st` 的成员，承载 `char*`|3129|
|[`sname`](../../../mars/openssl/include/openssl/asn1.h#L486)|`char*`|`BIT_STRING_BITNAME_st` 的成员，承载 `char*`|3129|

## 3132 · [`mars/openssl/include/openssl/asn1t.h`](../../../mars/openssl/include/openssl/asn1t.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/asn1.h`、`openssl/e_os2.h`、`stddef.h`。

### [`ASN1_TEMPLATE_st`](../../../mars/openssl/include/openssl/asn1t.h#L468) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_TEMPLATE_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`flags`](../../../mars/openssl/include/openssl/asn1t.h#L469)|`unsigned long`|`ASN1_TEMPLATE_st` 的成员，承载 `unsigned long`|3132|
|[`tag`](../../../mars/openssl/include/openssl/asn1t.h#L470)|`long`|`ASN1_TEMPLATE_st` 的成员，承载 `long`|3132|
|[`offset`](../../../mars/openssl/include/openssl/asn1t.h#L471)|`unsigned long`|`ASN1_TEMPLATE_st` 的成员，承载 `unsigned long`|3132|
|[`field_name`](../../../mars/openssl/include/openssl/asn1t.h#L472)|`char*`|`ASN1_TEMPLATE_st` 的成员，承载 `char*`|3132|
|[`item`](../../../mars/openssl/include/openssl/asn1t.h#L473)|`ASN1_ITEM_EXP*`|`ASN1_TEMPLATE_st` 的成员，承载 `ASN1_ITEM_EXP*`|3132|

### [`ASN1_ADB_st`](../../../mars/openssl/include/openssl/asn1t.h#L484) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_ADB_st`；代表操作：`(*adb_cb)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`flags`](../../../mars/openssl/include/openssl/asn1t.h#L485)|`unsigned long`|`ASN1_ADB_st` 的成员，承载 `unsigned long`|3132|
|[`offset`](../../../mars/openssl/include/openssl/asn1t.h#L486)|`unsigned long`|`ASN1_ADB_st` 的成员，承载 `unsigned long`|3132|
|[`tbl`](../../../mars/openssl/include/openssl/asn1t.h#L488)|`ASN1_ADB_TABLE*`|`ASN1_ADB_st` 的成员，承载 `ASN1_ADB_TABLE*`|3132|
|[`tblcount`](../../../mars/openssl/include/openssl/asn1t.h#L489)|`long`|`ASN1_ADB_st` 的成员，承载 `long`|3132|
|[`default_tt`](../../../mars/openssl/include/openssl/asn1t.h#L490)|`ASN1_TEMPLATE*`|`ASN1_ADB_st` 的成员，承载 `ASN1_TEMPLATE*`|3132|
|[`null_tt`](../../../mars/openssl/include/openssl/asn1t.h#L491)|`ASN1_TEMPLATE*`|`ASN1_ADB_st` 的成员，承载 `ASN1_TEMPLATE*`|3132|

### [`ASN1_ADB_TABLE_st`](../../../mars/openssl/include/openssl/asn1t.h#L494) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_ADB_TABLE_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/openssl/include/openssl/asn1t.h#L495)|`long`|`ASN1_ADB_TABLE_st` 的成员，承载 `long`|3132|
|[`tt`](../../../mars/openssl/include/openssl/asn1t.h#L496)|`ASN1_TEMPLATE`|`ASN1_ADB_TABLE_st` 的成员，承载 `ASN1_TEMPLATE`|3132|

### [`ASN1_ITEM_st`](../../../mars/openssl/include/openssl/asn1t.h#L580) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_ITEM_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`itype`](../../../mars/openssl/include/openssl/asn1t.h#L581)|`char`|`ASN1_ITEM_st` 的成员，承载 `char`|3132|
|[`utype`](../../../mars/openssl/include/openssl/asn1t.h#L583)|`long`|`ASN1_ITEM_st` 的成员，承载 `long`|3132|
|[`templates`](../../../mars/openssl/include/openssl/asn1t.h#L584)|`ASN1_TEMPLATE*`|`ASN1_ITEM_st` 的成员，承载 `ASN1_TEMPLATE*`|3132|
|[`tcount`](../../../mars/openssl/include/openssl/asn1t.h#L586)|`long`|`ASN1_ITEM_st` 的成员，承载 `long`|3132|
|[`funcs`](../../../mars/openssl/include/openssl/asn1t.h#L587)|`void*`|`ASN1_ITEM_st` 的成员，承载 `void*`|3132|
|[`size`](../../../mars/openssl/include/openssl/asn1t.h#L588)|`long`|大小|3132|
|[`sname`](../../../mars/openssl/include/openssl/asn1t.h#L589)|`char*`|`ASN1_ITEM_st` 的成员，承载 `char*`|3132|

### [`ASN1_TLC_st`](../../../mars/openssl/include/openssl/asn1t.h#L650) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_TLC_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`valid`](../../../mars/openssl/include/openssl/asn1t.h#L651)|`char`|`ASN1_TLC_st` 的成员，承载 `char`|3132|
|[`ret`](../../../mars/openssl/include/openssl/asn1t.h#L652)|`int`|`ASN1_TLC_st` 的成员，承载 `int`|3132|
|[`plen`](../../../mars/openssl/include/openssl/asn1t.h#L653)|`long`|`ASN1_TLC_st` 的成员，承载 `long`|3132|
|[`ptag`](../../../mars/openssl/include/openssl/asn1t.h#L654)|`int`|`ASN1_TLC_st` 的成员，承载 `int`|3132|
|[`pclass`](../../../mars/openssl/include/openssl/asn1t.h#L655)|`int`|`ASN1_TLC_st` 的成员，承载 `int`|3132|
|[`hdrlen`](../../../mars/openssl/include/openssl/asn1t.h#L656)|`int`|`ASN1_TLC_st` 的成员，承载 `int`|3132|

### [`ASN1_EXTERN_FUNCS_st`](../../../mars/openssl/include/openssl/asn1t.h#L682) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_EXTERN_FUNCS_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`app_data`](../../../mars/openssl/include/openssl/asn1t.h#L683)|`void*`|`ASN1_EXTERN_FUNCS_st` 的成员，承载 `void*`|3132|
|[`asn1_ex_new`](../../../mars/openssl/include/openssl/asn1t.h#L684)|`ASN1_ex_new_func*`|`ASN1_EXTERN_FUNCS_st` 的成员，承载 `ASN1_ex_new_func*`|3132|
|[`asn1_ex_free`](../../../mars/openssl/include/openssl/asn1t.h#L685)|`ASN1_ex_free_func*`|`ASN1_EXTERN_FUNCS_st` 的成员，承载 `ASN1_ex_free_func*`|3132|
|[`asn1_ex_clear`](../../../mars/openssl/include/openssl/asn1t.h#L686)|`ASN1_ex_free_func*`|`ASN1_EXTERN_FUNCS_st` 的成员，承载 `ASN1_ex_free_func*`|3132|
|[`asn1_ex_d2i`](../../../mars/openssl/include/openssl/asn1t.h#L687)|`ASN1_ex_d2i*`|`ASN1_EXTERN_FUNCS_st` 的成员，承载 `ASN1_ex_d2i*`|3132|
|[`asn1_ex_i2d`](../../../mars/openssl/include/openssl/asn1t.h#L688)|`ASN1_ex_i2d*`|`ASN1_EXTERN_FUNCS_st` 的成员，承载 `ASN1_ex_i2d*`|3132|
|[`asn1_ex_print`](../../../mars/openssl/include/openssl/asn1t.h#L689)|`ASN1_ex_print_func*`|`ASN1_EXTERN_FUNCS_st` 的成员，承载 `ASN1_ex_print_func*`|3132|

### [`ASN1_PRIMITIVE_FUNCS_st`](../../../mars/openssl/include/openssl/asn1t.h#L692) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_PRIMITIVE_FUNCS_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`app_data`](../../../mars/openssl/include/openssl/asn1t.h#L693)|`void*`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `void*`|3132|
|[`flags`](../../../mars/openssl/include/openssl/asn1t.h#L694)|`unsigned long`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `unsigned long`|3132|
|[`prim_new`](../../../mars/openssl/include/openssl/asn1t.h#L695)|`ASN1_ex_new_func*`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `ASN1_ex_new_func*`|3132|
|[`prim_free`](../../../mars/openssl/include/openssl/asn1t.h#L696)|`ASN1_ex_free_func*`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `ASN1_ex_free_func*`|3132|
|[`prim_clear`](../../../mars/openssl/include/openssl/asn1t.h#L697)|`ASN1_ex_free_func*`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `ASN1_ex_free_func*`|3132|
|[`prim_c2i`](../../../mars/openssl/include/openssl/asn1t.h#L698)|`ASN1_primitive_c2i*`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `ASN1_primitive_c2i*`|3132|
|[`prim_i2c`](../../../mars/openssl/include/openssl/asn1t.h#L699)|`ASN1_primitive_i2c*`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `ASN1_primitive_i2c*`|3132|
|[`prim_print`](../../../mars/openssl/include/openssl/asn1t.h#L700)|`ASN1_primitive_print*`|`ASN1_PRIMITIVE_FUNCS_st` 的成员，承载 `ASN1_primitive_print*`|3132|

### [`ASN1_AUX_st`](../../../mars/openssl/include/openssl/asn1t.h#L719) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_AUX_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`app_data`](../../../mars/openssl/include/openssl/asn1t.h#L720)|`void*`|`ASN1_AUX_st` 的成员，承载 `void*`|3132|
|[`flags`](../../../mars/openssl/include/openssl/asn1t.h#L721)|`int`|`ASN1_AUX_st` 的成员，承载 `int`|3132|
|[`ref_offset`](../../../mars/openssl/include/openssl/asn1t.h#L722)|`int`|`ASN1_AUX_st` 的成员，承载 `int`|3132|
|[`ref_lock`](../../../mars/openssl/include/openssl/asn1t.h#L723)|`int`|`ASN1_AUX_st` 的成员，承载 `int`|3132|
|[`asn1_cb`](../../../mars/openssl/include/openssl/asn1t.h#L724)|`ASN1_aux_cb*`|`ASN1_AUX_st` 的成员，承载 `ASN1_aux_cb*`|3132|
|[`enc_offset`](../../../mars/openssl/include/openssl/asn1t.h#L725)|`int`|`ASN1_AUX_st` 的成员，承载 `int`|3132|

### [`ASN1_PRINT_ARG_st`](../../../mars/openssl/include/openssl/asn1t.h#L729) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_PRINT_ARG_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`out`](../../../mars/openssl/include/openssl/asn1t.h#L730)|`BIO*`|`ASN1_PRINT_ARG_st` 的成员，承载 `BIO*`|3132|
|[`indent`](../../../mars/openssl/include/openssl/asn1t.h#L731)|`int`|`ASN1_PRINT_ARG_st` 的成员，承载 `int`|3132|
|[`pctx`](../../../mars/openssl/include/openssl/asn1t.h#L732)|`ASN1_PCTX*`|`ASN1_PRINT_ARG_st` 的成员，承载 `ASN1_PCTX*`|3132|

### [`ASN1_STREAM_ARG_st`](../../../mars/openssl/include/openssl/asn1t.h#L736) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASN1_STREAM_ARG_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`out`](../../../mars/openssl/include/openssl/asn1t.h#L738)|`BIO*`|`ASN1_STREAM_ARG_st` 的成员，承载 `BIO*`|3132|
|[`ndef_bio`](../../../mars/openssl/include/openssl/asn1t.h#L740)|`BIO*`|`ASN1_STREAM_ARG_st` 的成员，承载 `BIO*`|3132|
|[`boundary`](../../../mars/openssl/include/openssl/asn1t.h#L742)|`unsigned char*`|`ASN1_STREAM_ARG_st` 的成员，承载 `unsigned char*`|3132|

## 3135 · [`mars/openssl/include/openssl/bio.h`](../../../mars/openssl/include/openssl/bio.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/bioerr.h`、`openssl/crypto.h`、`openssl/e_os2.h`、`stdarg.h`、`stdio.h`。

### [`bio_dgram_sctp_sndinfo`](../../../mars/openssl/include/openssl/bio.h#L266) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `bio_dgram_sctp_sndinfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`snd_sid`](../../../mars/openssl/include/openssl/bio.h#L267)|`uint16_t`|`bio_dgram_sctp_sndinfo` 的成员，承载 `uint16_t`|3135|
|[`snd_flags`](../../../mars/openssl/include/openssl/bio.h#L268)|`uint16_t`|`bio_dgram_sctp_sndinfo` 的成员，承载 `uint16_t`|3135|
|[`snd_ppid`](../../../mars/openssl/include/openssl/bio.h#L269)|`uint32_t`|`bio_dgram_sctp_sndinfo` 的成员，承载 `uint32_t`|3135|
|[`snd_context`](../../../mars/openssl/include/openssl/bio.h#L270)|`uint32_t`|`bio_dgram_sctp_sndinfo` 的成员，承载 `uint32_t`|3135|

### [`bio_dgram_sctp_rcvinfo`](../../../mars/openssl/include/openssl/bio.h#L273) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `bio_dgram_sctp_rcvinfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rcv_sid`](../../../mars/openssl/include/openssl/bio.h#L274)|`uint16_t`|`bio_dgram_sctp_rcvinfo` 的成员，承载 `uint16_t`|3135|
|[`rcv_ssn`](../../../mars/openssl/include/openssl/bio.h#L275)|`uint16_t`|`bio_dgram_sctp_rcvinfo` 的成员，承载 `uint16_t`|3135|
|[`rcv_flags`](../../../mars/openssl/include/openssl/bio.h#L276)|`uint16_t`|`bio_dgram_sctp_rcvinfo` 的成员，承载 `uint16_t`|3135|
|[`rcv_ppid`](../../../mars/openssl/include/openssl/bio.h#L277)|`uint32_t`|`bio_dgram_sctp_rcvinfo` 的成员，承载 `uint32_t`|3135|
|[`rcv_tsn`](../../../mars/openssl/include/openssl/bio.h#L278)|`uint32_t`|`bio_dgram_sctp_rcvinfo` 的成员，承载 `uint32_t`|3135|
|[`rcv_cumtsn`](../../../mars/openssl/include/openssl/bio.h#L279)|`uint32_t`|`bio_dgram_sctp_rcvinfo` 的成员，承载 `uint32_t`|3135|
|[`rcv_context`](../../../mars/openssl/include/openssl/bio.h#L280)|`uint32_t`|`bio_dgram_sctp_rcvinfo` 的成员，承载 `uint32_t`|3135|

### [`bio_dgram_sctp_prinfo`](../../../mars/openssl/include/openssl/bio.h#L283) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `bio_dgram_sctp_prinfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pr_policy`](../../../mars/openssl/include/openssl/bio.h#L284)|`uint16_t`|`bio_dgram_sctp_prinfo` 的成员，承载 `uint16_t`|3135|
|[`pr_value`](../../../mars/openssl/include/openssl/bio.h#L285)|`uint32_t`|`bio_dgram_sctp_prinfo` 的成员，承载 `uint32_t`|3135|

### [`BIO_sock_info_u`](../../../mars/openssl/include/openssl/bio.h#L692) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `BIO_sock_info_u`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`addr`](../../../mars/openssl/include/openssl/bio.h#L693)|`BIO_ADDR*`|`BIO_sock_info_u` 的成员，承载 `BIO_ADDR*`|3135|

## 3137 · [`mars/openssl/include/openssl/blowfish.h`](../../../mars/openssl/include/openssl/blowfish.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/e_os2.h`、`openssl/opensslconf.h`。

### [`bf_key_st`](../../../mars/openssl/include/openssl/blowfish.h#L34) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `bf_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`P`](../../../mars/openssl/include/openssl/blowfish.h#L35)|`BF_LONG`|`bf_key_st` 的成员，承载 `BF_LONG`|3137|
|[`S`](../../../mars/openssl/include/openssl/blowfish.h#L36)|`BF_LONG`|`bf_key_st` 的成员，承载 `BF_LONG`|3137|

## 3140 · [`mars/openssl/include/openssl/buffer.h`](../../../mars/openssl/include/openssl/buffer.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/buffererr.h`、`openssl/crypto.h`、`openssl/ossl_typ.h`、`stddef.h`、`sys/types.h`。

### [`buf_mem_st`](../../../mars/openssl/include/openssl/buffer.h#L38) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `buf_mem_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/include/openssl/buffer.h#L39)|`size_t`|长度|3140|
|[`data`](../../../mars/openssl/include/openssl/buffer.h#L40)|`char*`|数据|3140|
|[`max`](../../../mars/openssl/include/openssl/buffer.h#L41)|`size_t`|`buf_mem_st` 的成员，承载 `size_t`|3140|
|[`flags`](../../../mars/openssl/include/openssl/buffer.h#L42)|`unsigned long`|`buf_mem_st` 的成员，承载 `unsigned long`|3140|

## 3142 · [`mars/openssl/include/openssl/camellia.h`](../../../mars/openssl/include/openssl/camellia.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`、`stddef.h`。

### [`camellia_key_st`](../../../mars/openssl/include/openssl/camellia.h#L38) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `camellia_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u`](../../../mars/openssl/include/openssl/camellia.h#L42)|`union { double d; /* ensures 64-bit align */ KEY_TABLE_TYPE rd_key; }`|`camellia_key_st` 的成员，承载 `union { double d; /* ensures 64-bit align */ KEY_TABLE_TYPE rd_key; }`|3142|
|[`grand_rounds`](../../../mars/openssl/include/openssl/camellia.h#L43)|`int`|`camellia_key_st` 的成员，承载 `int`|3142|

### [`camellia_key_st.匿名@39`](../../../mars/openssl/include/openssl/camellia.h#L39) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `camellia_key_st.匿名@39`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`d`](../../../mars/openssl/include/openssl/camellia.h#L40)|`double`|`camellia_key_st.匿名@39` 的成员，承载 `double`|3142|
|[`rd_key`](../../../mars/openssl/include/openssl/camellia.h#L41)|`KEY_TABLE_TYPE`|`camellia_key_st.匿名@39` 的成员，承载 `KEY_TABLE_TYPE`|3142|

## 3143 · [`mars/openssl/include/openssl/cast.h`](../../../mars/openssl/include/openssl/cast.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`。

### [`cast_key_st`](../../../mars/openssl/include/openssl/cast.h#L28) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `cast_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/openssl/include/openssl/cast.h#L29)|`CAST_LONG`|数据|3143|
|[`short_key`](../../../mars/openssl/include/openssl/cast.h#L30)|`int`|`cast_key_st` 的成员，承载 `int`|3143|

## 3149 · [`mars/openssl/include/openssl/conf.h`](../../../mars/openssl/include/openssl/conf.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/bio.h`、`openssl/conferr.h`、`openssl/e_os2.h`、`openssl/lhash.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`。

### [`CONF_VALUE`](../../../mars/openssl/include/openssl/conf.h#L24) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `CONF_VALUE`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`section`](../../../mars/openssl/include/openssl/conf.h#L25)|`char*`|`CONF_VALUE` 的成员，承载 `char*`|3149|
|[`name`](../../../mars/openssl/include/openssl/conf.h#L26)|`char*`|名称|3149|
|[`value`](../../../mars/openssl/include/openssl/conf.h#L27)|`char*`|`CONF_VALUE` 的成员，承载 `char*`|3149|

### [`conf_method_st`](../../../mars/openssl/include/openssl/conf.h#L37) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `conf_method_st`；代表操作：`(*init)`、`(*destroy)`、`(*destroy_data)`、`(*load_bio)`、`(*dump)`、`(*is_number)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/openssl/include/openssl/conf.h#L38)|`char*`|名称|3149|

### [`conf_st`](../../../mars/openssl/include/openssl/conf.h#L103) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `conf_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`meth`](../../../mars/openssl/include/openssl/conf.h#L104)|`CONF_METHOD*`|`conf_st` 的成员，承载 `CONF_METHOD*`|3149|
|[`meth_data`](../../../mars/openssl/include/openssl/conf.h#L105)|`void*`|`conf_st` 的成员，承载 `void*`|3149|
|[`data`](../../../mars/openssl/include/openssl/conf.h#L106)|`LHASH_OF*`|数据|3149|

## 3152 · [`mars/openssl/include/openssl/crypto.h`](../../../mars/openssl/include/openssl/crypto.h) †

加密接口与平台预编译包 / 公开头文件。上游：`2941`。下游：`openssl/cryptoerr.h`、`openssl/e_os2.h`、`openssl/ebcdic.h`、`openssl/opensslconf.h`、`openssl/opensslv.h`、`openssl/ossl_typ.h`、`openssl/safestack.h`、`openssl/symhacks.h`、`pthread.h`、`stdio.h`、`stdlib.h`、`time.h`。

### [`CRYPTO_dynlock`](../../../mars/openssl/include/openssl/crypto.h#L61) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `CRYPTO_dynlock`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/openssl/include/openssl/crypto.h#L62)|`int`|`CRYPTO_dynlock` 的成员，承载 `int`|3152|

### [`crypto_ex_data_st`](../../../mars/openssl/include/openssl/crypto.h#L86) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `crypto_ex_data_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sk`](../../../mars/openssl/include/openssl/crypto.h#L87)|`STACK_OF*`|`crypto_ex_data_st` 的成员，承载 `STACK_OF*`|3152|

### [`crypto_threadid_st`](../../../mars/openssl/include/openssl/crypto.h#L229) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `crypto_threadid_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/openssl/include/openssl/crypto.h#L230)|`int`|`crypto_threadid_st` 的成员，承载 `int`|3152|

## 3156 · [`mars/openssl/include/openssl/des.h`](../../../mars/openssl/include/openssl/des.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/e_os2.h`、`openssl/opensslconf.h`。

### [`DES_ks`](../../../mars/openssl/include/openssl/des.h#L35) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `DES_ks`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ks`](../../../mars/openssl/include/openssl/des.h#L42)|`union { DES_cblock cblock; /* * make sure things are correct size on machines with 8 byte longs`|`DES_ks` 的成员，承载 `union { DES_cblock cblock; /* * make sure things are correct size on machines with 8 byte longs`|3156|

### [`DES_ks.匿名@36`](../../../mars/openssl/include/openssl/des.h#L36) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `DES_ks.匿名@36`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cblock`](../../../mars/openssl/include/openssl/des.h#L37)|`DES_cblock`|`DES_ks.匿名@36` 的成员，承载 `DES_cblock`|3156|
|[`deslong`](../../../mars/openssl/include/openssl/des.h#L41)|`DES_LONG`|`DES_ks.匿名@36` 的成员，承载 `DES_LONG`|3156|

## 3164 · [`mars/openssl/include/openssl/ec.h`](../../../mars/openssl/include/openssl/ec.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/asn1.h`、`openssl/bn.h`、`openssl/ecerr.h`、`openssl/opensslconf.h`、`openssl/symhacks.h`。

### [`EC_builtin_curve`](../../../mars/openssl/include/openssl/ec.h#L404) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `EC_builtin_curve`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nid`](../../../mars/openssl/include/openssl/ec.h#L405)|`int`|`EC_builtin_curve` 的成员，承载 `int`|3164|
|[`comment`](../../../mars/openssl/include/openssl/ec.h#L406)|`char*`|`EC_builtin_curve` 的成员，承载 `char*`|3164|

## 3168 · [`mars/openssl/include/openssl/engine.h`](../../../mars/openssl/include/openssl/engine.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/bn.h`、`openssl/dh.h`、`openssl/dsa.h`、`openssl/ec.h`、`openssl/engineerr.h`、`openssl/err.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/rand.h`、`openssl/rsa.h`、`openssl/symhacks.h`、`openssl/ui.h`、`openssl/x509.h`。

### [`ENGINE_CMD_DEFN_st`](../../../mars/openssl/include/openssl/engine.h#L251) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ENGINE_CMD_DEFN_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cmd_num`](../../../mars/openssl/include/openssl/engine.h#L252)|`unsigned int`|`ENGINE_CMD_DEFN_st` 的成员，承载 `unsigned int`|3168|
|[`cmd_name`](../../../mars/openssl/include/openssl/engine.h#L253)|`char*`|`ENGINE_CMD_DEFN_st` 的成员，承载 `char*`|3168|
|[`cmd_desc`](../../../mars/openssl/include/openssl/engine.h#L254)|`char*`|`ENGINE_CMD_DEFN_st` 的成员，承载 `char*`|3168|
|[`cmd_flags`](../../../mars/openssl/include/openssl/engine.h#L255)|`unsigned int`|`ENGINE_CMD_DEFN_st` 的成员，承载 `unsigned int`|3168|

### [`st_dynamic_MEM_fns`](../../../mars/openssl/include/openssl/engine.h#L662) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `st_dynamic_MEM_fns`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`malloc_fn`](../../../mars/openssl/include/openssl/engine.h#L663)|`dyn_MEM_malloc_fn`|`st_dynamic_MEM_fns` 的成员，承载 `dyn_MEM_malloc_fn`|3168|
|[`realloc_fn`](../../../mars/openssl/include/openssl/engine.h#L664)|`dyn_MEM_realloc_fn`|`st_dynamic_MEM_fns` 的成员，承载 `dyn_MEM_realloc_fn`|3168|
|[`free_fn`](../../../mars/openssl/include/openssl/engine.h#L665)|`dyn_MEM_free_fn`|`st_dynamic_MEM_fns` 的成员，承载 `dyn_MEM_free_fn`|3168|

### [`st_dynamic_fns`](../../../mars/openssl/include/openssl/engine.h#L672) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `st_dynamic_fns`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`static_state`](../../../mars/openssl/include/openssl/engine.h#L673)|`void*`|`st_dynamic_fns` 的成员，承载 `void*`|3168|
|[`mem_fns`](../../../mars/openssl/include/openssl/engine.h#L674)|`dynamic_MEM_fns`|`st_dynamic_fns` 的成员，承载 `dynamic_MEM_fns`|3168|

## 3170 · [`mars/openssl/include/openssl/err.h`](../../../mars/openssl/include/openssl/err.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`errno.h`、`openssl/bio.h`、`openssl/e_os2.h`、`openssl/lhash.h`、`openssl/ossl_typ.h`、`stdio.h`、`stdlib.h`。

### [`err_state_st`](../../../mars/openssl/include/openssl/err.h#L43) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `err_state_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`err_flags`](../../../mars/openssl/include/openssl/err.h#L44)|`int`|`err_state_st` 的成员，承载 `int`|3170|
|[`err_buffer`](../../../mars/openssl/include/openssl/err.h#L45)|`unsigned long`|`err_state_st` 的成员，承载 `unsigned long`|3170|
|[`err_data`](../../../mars/openssl/include/openssl/err.h#L46)|`char*`|`err_state_st` 的成员，承载 `char*`|3170|
|[`err_data_flags`](../../../mars/openssl/include/openssl/err.h#L47)|`int`|`err_state_st` 的成员，承载 `int`|3170|
|[`err_file`](../../../mars/openssl/include/openssl/err.h#L48)|`char*`|`err_state_st` 的成员，承载 `char*`|3170|
|[`err_line`](../../../mars/openssl/include/openssl/err.h#L49)|`int`|`err_state_st` 的成员，承载 `int`|3170|
|[`top`](../../../mars/openssl/include/openssl/err.h#L50)|`int`|`err_state_st` 的成员，承载 `int`|3170|
|[`bottom`](../../../mars/openssl/include/openssl/err.h#L50)|`int`|`err_state_st` 的成员，承载 `int`|3170|

### [`ERR_string_data_st`](../../../mars/openssl/include/openssl/err.h#L213) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ERR_string_data_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`error`](../../../mars/openssl/include/openssl/err.h#L214)|`unsigned long`|`ERR_string_data_st` 的成员，承载 `unsigned long`|3170|
|[`string`](../../../mars/openssl/include/openssl/err.h#L215)|`char*`|`ERR_string_data_st` 的成员，承载 `char*`|3170|

## 3171 · [`mars/openssl/include/openssl/evp.h`](../../../mars/openssl/include/openssl/evp.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/bio.h`、`openssl/evperr.h`、`openssl/objects.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/symhacks.h`。

### [`EVP_CTRL_TLS1_1_MULTIBLOCK_PARAM`](../../../mars/openssl/include/openssl/evp.h#L366) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `EVP_CTRL_TLS1_1_MULTIBLOCK_PARAM`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`out`](../../../mars/openssl/include/openssl/evp.h#L367)|`unsigned char*`|`EVP_CTRL_TLS1_1_MULTIBLOCK_PARAM` 的成员，承载 `unsigned char*`|3171|
|[`inp`](../../../mars/openssl/include/openssl/evp.h#L368)|`unsigned char*`|`EVP_CTRL_TLS1_1_MULTIBLOCK_PARAM` 的成员，承载 `unsigned char*`|3171|
|[`len`](../../../mars/openssl/include/openssl/evp.h#L369)|`size_t`|`EVP_CTRL_TLS1_1_MULTIBLOCK_PARAM` 的成员，承载 `size_t`|3171|
|[`interleave`](../../../mars/openssl/include/openssl/evp.h#L370)|`unsigned int`|`EVP_CTRL_TLS1_1_MULTIBLOCK_PARAM` 的成员，承载 `unsigned int`|3171|

### [`evp_cipher_info_st`](../../../mars/openssl/include/openssl/evp.h#L396) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `evp_cipher_info_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cipher`](../../../mars/openssl/include/openssl/evp.h#L397)|`EVP_CIPHER*`|`evp_cipher_info_st` 的成员，承载 `EVP_CIPHER*`|3171|
|[`iv`](../../../mars/openssl/include/openssl/evp.h#L398)|`unsigned char`|`evp_cipher_info_st` 的成员，承载 `unsigned char`|3171|

## 3174 · [`mars/openssl/include/openssl/idea.h`](../../../mars/openssl/include/openssl/idea.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`。

### [`idea_key_st`](../../../mars/openssl/include/openssl/idea.h#L28) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `idea_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/openssl/include/openssl/idea.h#L29)|`IDEA_INT`|数据|3174|

## 3178 · [`mars/openssl/include/openssl/md2.h`](../../../mars/openssl/include/openssl/md2.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`、`stddef.h`。

### [`MD2state_st`](../../../mars/openssl/include/openssl/md2.h#L26) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `MD2state_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`num`](../../../mars/openssl/include/openssl/md2.h#L27)|`unsigned int`|`MD2state_st` 的成员，承载 `unsigned int`|3178|
|[`data`](../../../mars/openssl/include/openssl/md2.h#L28)|`unsigned char`|数据|3178|
|[`cksm`](../../../mars/openssl/include/openssl/md2.h#L29)|`MD2_INT`|`MD2state_st` 的成员，承载 `MD2_INT`|3178|
|[`state`](../../../mars/openssl/include/openssl/md2.h#L30)|`MD2_INT`|`MD2state_st` 的成员，承载 `MD2_INT`|3178|

## 3179 · [`mars/openssl/include/openssl/md4.h`](../../../mars/openssl/include/openssl/md4.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`。

### [`MD4state_st`](../../../mars/openssl/include/openssl/md4.h#L33) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `MD4state_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`A`](../../../mars/openssl/include/openssl/md4.h#L34)|`MD4_LONG`|`MD4state_st` 的成员，承载 `MD4_LONG`|3179|
|[`B`](../../../mars/openssl/include/openssl/md4.h#L34)|`MD4_LONG`|`MD4state_st` 的成员，承载 `MD4_LONG`|3179|
|[`C`](../../../mars/openssl/include/openssl/md4.h#L34)|`MD4_LONG`|`MD4state_st` 的成员，承载 `MD4_LONG`|3179|
|[`D`](../../../mars/openssl/include/openssl/md4.h#L34)|`MD4_LONG`|`MD4state_st` 的成员，承载 `MD4_LONG`|3179|
|[`Nl`](../../../mars/openssl/include/openssl/md4.h#L35)|`MD4_LONG`|`MD4state_st` 的成员，承载 `MD4_LONG`|3179|
|[`Nh`](../../../mars/openssl/include/openssl/md4.h#L35)|`MD4_LONG`|`MD4state_st` 的成员，承载 `MD4_LONG`|3179|
|[`data`](../../../mars/openssl/include/openssl/md4.h#L36)|`MD4_LONG`|数据|3179|
|[`num`](../../../mars/openssl/include/openssl/md4.h#L37)|`unsigned int`|`MD4state_st` 的成员，承载 `unsigned int`|3179|

## 3180 · [`mars/openssl/include/openssl/md5.h`](../../../mars/openssl/include/openssl/md5.h) †

加密接口与平台预编译包 / 公开头文件。上游：`3475`。下游：`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`。

### [`MD5state_st`](../../../mars/openssl/include/openssl/md5.h#L33) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `MD5state_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`A`](../../../mars/openssl/include/openssl/md5.h#L34)|`MD5_LONG`|`MD5state_st` 的成员，承载 `MD5_LONG`|3180|
|[`B`](../../../mars/openssl/include/openssl/md5.h#L34)|`MD5_LONG`|`MD5state_st` 的成员，承载 `MD5_LONG`|3180|
|[`C`](../../../mars/openssl/include/openssl/md5.h#L34)|`MD5_LONG`|`MD5state_st` 的成员，承载 `MD5_LONG`|3180|
|[`D`](../../../mars/openssl/include/openssl/md5.h#L34)|`MD5_LONG`|`MD5state_st` 的成员，承载 `MD5_LONG`|3180|
|[`Nl`](../../../mars/openssl/include/openssl/md5.h#L35)|`MD5_LONG`|`MD5state_st` 的成员，承载 `MD5_LONG`|3180|
|[`Nh`](../../../mars/openssl/include/openssl/md5.h#L35)|`MD5_LONG`|`MD5state_st` 的成员，承载 `MD5_LONG`|3180|
|[`data`](../../../mars/openssl/include/openssl/md5.h#L36)|`MD5_LONG`|数据|3180|
|[`num`](../../../mars/openssl/include/openssl/md5.h#L37)|`unsigned int`|`MD5state_st` 的成员，承载 `unsigned int`|3180|

## 3181 · [`mars/openssl/include/openssl/mdc2.h`](../../../mars/openssl/include/openssl/mdc2.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/des.h`、`openssl/opensslconf.h`、`stdlib.h`。

### [`mdc2_ctx_st`](../../../mars/openssl/include/openssl/mdc2.h#L25) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `mdc2_ctx_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`num`](../../../mars/openssl/include/openssl/mdc2.h#L26)|`unsigned int`|`mdc2_ctx_st` 的成员，承载 `unsigned int`|3181|
|[`data`](../../../mars/openssl/include/openssl/mdc2.h#L27)|`unsigned char`|数据|3181|
|[`h`](../../../mars/openssl/include/openssl/mdc2.h#L28)|`DES_cblock`|`mdc2_ctx_st` 的成员，承载 `DES_cblock`|3181|
|[`hh`](../../../mars/openssl/include/openssl/mdc2.h#L28)|`DES_cblock`|`mdc2_ctx_st` 的成员，承载 `DES_cblock`|3181|
|[`pad_type`](../../../mars/openssl/include/openssl/mdc2.h#L29)|`int`|`mdc2_ctx_st` 的成员，承载 `int`|3181|

## 3184 · [`mars/openssl/include/openssl/objects.h`](../../../mars/openssl/include/openssl/objects.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/asn1.h`、`openssl/bio.h`、`openssl/obj_mac.h`、`openssl/objectserr.h`。

### [`obj_name_st`](../../../mars/openssl/include/openssl/objects.h#L35) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `obj_name_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/objects.h#L36)|`int`|类型|3184|
|[`alias`](../../../mars/openssl/include/openssl/objects.h#L37)|`int`|`obj_name_st` 的成员，承载 `int`|3184|
|[`name`](../../../mars/openssl/include/openssl/objects.h#L38)|`char*`|名称|3184|
|[`data`](../../../mars/openssl/include/openssl/objects.h#L39)|`char*`|数据|3184|

## 3216 · [`mars/openssl/include/openssl/pkcs7.h`](../../../mars/openssl/include/openssl/pkcs7.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/asn1.h`、`openssl/bio.h`、`openssl/e_os2.h`、`openssl/ossl_typ.h`、`openssl/pkcs7err.h`、`openssl/symhacks.h`。

### [`pkcs7_issuer_and_serial_st`](../../../mars/openssl/include/openssl/pkcs7.h#L32) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_issuer_and_serial_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`issuer`](../../../mars/openssl/include/openssl/pkcs7.h#L33)|`X509_NAME*`|`pkcs7_issuer_and_serial_st` 的成员，承载 `X509_NAME*`|3216|
|[`serial`](../../../mars/openssl/include/openssl/pkcs7.h#L34)|`ASN1_INTEGER*`|`pkcs7_issuer_and_serial_st` 的成员，承载 `ASN1_INTEGER*`|3216|

### [`pkcs7_signer_info_st`](../../../mars/openssl/include/openssl/pkcs7.h#L37) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_signer_info_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/pkcs7.h#L38)|`ASN1_INTEGER*`|`pkcs7_signer_info_st` 的成员，承载 `ASN1_INTEGER*`|3216|
|[`issuer_and_serial`](../../../mars/openssl/include/openssl/pkcs7.h#L39)|`PKCS7_ISSUER_AND_SERIAL*`|`pkcs7_signer_info_st` 的成员，承载 `PKCS7_ISSUER_AND_SERIAL*`|3216|
|[`digest_alg`](../../../mars/openssl/include/openssl/pkcs7.h#L40)|`X509_ALGOR*`|`pkcs7_signer_info_st` 的成员，承载 `X509_ALGOR*`|3216|
|[`auth_attr`](../../../mars/openssl/include/openssl/pkcs7.h#L41)|`STACK_OF*`|`pkcs7_signer_info_st` 的成员，承载 `STACK_OF*`|3216|
|[`digest_enc_alg`](../../../mars/openssl/include/openssl/pkcs7.h#L42)|`X509_ALGOR*`|`pkcs7_signer_info_st` 的成员，承载 `X509_ALGOR*`|3216|
|[`enc_digest`](../../../mars/openssl/include/openssl/pkcs7.h#L43)|`ASN1_OCTET_STRING*`|`pkcs7_signer_info_st` 的成员，承载 `ASN1_OCTET_STRING*`|3216|
|[`unauth_attr`](../../../mars/openssl/include/openssl/pkcs7.h#L44)|`STACK_OF*`|`pkcs7_signer_info_st` 的成员，承载 `STACK_OF*`|3216|
|[`pkey`](../../../mars/openssl/include/openssl/pkcs7.h#L46)|`EVP_PKEY*`|`pkcs7_signer_info_st` 的成员，承载 `EVP_PKEY*`|3216|

### [`pkcs7_recip_info_st`](../../../mars/openssl/include/openssl/pkcs7.h#L51) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_recip_info_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/pkcs7.h#L52)|`ASN1_INTEGER*`|`pkcs7_recip_info_st` 的成员，承载 `ASN1_INTEGER*`|3216|
|[`issuer_and_serial`](../../../mars/openssl/include/openssl/pkcs7.h#L53)|`PKCS7_ISSUER_AND_SERIAL*`|`pkcs7_recip_info_st` 的成员，承载 `PKCS7_ISSUER_AND_SERIAL*`|3216|
|[`key_enc_algor`](../../../mars/openssl/include/openssl/pkcs7.h#L54)|`X509_ALGOR*`|`pkcs7_recip_info_st` 的成员，承载 `X509_ALGOR*`|3216|
|[`enc_key`](../../../mars/openssl/include/openssl/pkcs7.h#L55)|`ASN1_OCTET_STRING*`|`pkcs7_recip_info_st` 的成员，承载 `ASN1_OCTET_STRING*`|3216|
|[`cert`](../../../mars/openssl/include/openssl/pkcs7.h#L56)|`X509*`|`pkcs7_recip_info_st` 的成员，承载 `X509*`|3216|

### [`pkcs7_signed_st`](../../../mars/openssl/include/openssl/pkcs7.h#L61) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_signed_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/pkcs7.h#L62)|`ASN1_INTEGER*`|`pkcs7_signed_st` 的成员，承载 `ASN1_INTEGER*`|3216|
|[`md_algs`](../../../mars/openssl/include/openssl/pkcs7.h#L63)|`STACK_OF*`|`pkcs7_signed_st` 的成员，承载 `STACK_OF*`|3216|
|[`cert`](../../../mars/openssl/include/openssl/pkcs7.h#L64)|`STACK_OF*`|`pkcs7_signed_st` 的成员，承载 `STACK_OF*`|3216|
|[`crl`](../../../mars/openssl/include/openssl/pkcs7.h#L65)|`STACK_OF*`|`pkcs7_signed_st` 的成员，承载 `STACK_OF*`|3216|
|[`signer_info`](../../../mars/openssl/include/openssl/pkcs7.h#L66)|`STACK_OF*`|`pkcs7_signed_st` 的成员，承载 `STACK_OF*`|3216|
|[`contents`](../../../mars/openssl/include/openssl/pkcs7.h#L67)|`struct pkcs7_st*`|`pkcs7_signed_st` 的成员，承载 `struct pkcs7_st*`|3216|

### [`pkcs7_enc_content_st`](../../../mars/openssl/include/openssl/pkcs7.h#L74) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_enc_content_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`content_type`](../../../mars/openssl/include/openssl/pkcs7.h#L75)|`ASN1_OBJECT*`|`pkcs7_enc_content_st` 的成员，承载 `ASN1_OBJECT*`|3216|
|[`algorithm`](../../../mars/openssl/include/openssl/pkcs7.h#L76)|`X509_ALGOR*`|`pkcs7_enc_content_st` 的成员，承载 `X509_ALGOR*`|3216|
|[`enc_data`](../../../mars/openssl/include/openssl/pkcs7.h#L77)|`ASN1_OCTET_STRING*`|`pkcs7_enc_content_st` 的成员，承载 `ASN1_OCTET_STRING*`|3216|
|[`cipher`](../../../mars/openssl/include/openssl/pkcs7.h#L78)|`EVP_CIPHER*`|`pkcs7_enc_content_st` 的成员，承载 `EVP_CIPHER*`|3216|

### [`pkcs7_enveloped_st`](../../../mars/openssl/include/openssl/pkcs7.h#L81) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_enveloped_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/pkcs7.h#L82)|`ASN1_INTEGER*`|`pkcs7_enveloped_st` 的成员，承载 `ASN1_INTEGER*`|3216|
|[`recipientinfo`](../../../mars/openssl/include/openssl/pkcs7.h#L83)|`STACK_OF*`|`pkcs7_enveloped_st` 的成员，承载 `STACK_OF*`|3216|
|[`enc_data`](../../../mars/openssl/include/openssl/pkcs7.h#L84)|`PKCS7_ENC_CONTENT*`|`pkcs7_enveloped_st` 的成员，承载 `PKCS7_ENC_CONTENT*`|3216|

### [`pkcs7_signedandenveloped_st`](../../../mars/openssl/include/openssl/pkcs7.h#L87) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_signedandenveloped_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/pkcs7.h#L88)|`ASN1_INTEGER*`|`pkcs7_signedandenveloped_st` 的成员，承载 `ASN1_INTEGER*`|3216|
|[`md_algs`](../../../mars/openssl/include/openssl/pkcs7.h#L89)|`STACK_OF*`|`pkcs7_signedandenveloped_st` 的成员，承载 `STACK_OF*`|3216|
|[`cert`](../../../mars/openssl/include/openssl/pkcs7.h#L90)|`STACK_OF*`|`pkcs7_signedandenveloped_st` 的成员，承载 `STACK_OF*`|3216|
|[`crl`](../../../mars/openssl/include/openssl/pkcs7.h#L91)|`STACK_OF*`|`pkcs7_signedandenveloped_st` 的成员，承载 `STACK_OF*`|3216|
|[`signer_info`](../../../mars/openssl/include/openssl/pkcs7.h#L92)|`STACK_OF*`|`pkcs7_signedandenveloped_st` 的成员，承载 `STACK_OF*`|3216|
|[`enc_data`](../../../mars/openssl/include/openssl/pkcs7.h#L93)|`PKCS7_ENC_CONTENT*`|`pkcs7_signedandenveloped_st` 的成员，承载 `PKCS7_ENC_CONTENT*`|3216|
|[`recipientinfo`](../../../mars/openssl/include/openssl/pkcs7.h#L94)|`STACK_OF*`|`pkcs7_signedandenveloped_st` 的成员，承载 `STACK_OF*`|3216|

### [`pkcs7_digest_st`](../../../mars/openssl/include/openssl/pkcs7.h#L97) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_digest_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/pkcs7.h#L98)|`ASN1_INTEGER*`|`pkcs7_digest_st` 的成员，承载 `ASN1_INTEGER*`|3216|
|[`md`](../../../mars/openssl/include/openssl/pkcs7.h#L99)|`X509_ALGOR*`|`pkcs7_digest_st` 的成员，承载 `X509_ALGOR*`|3216|
|[`contents`](../../../mars/openssl/include/openssl/pkcs7.h#L100)|`struct pkcs7_st*`|`pkcs7_digest_st` 的成员，承载 `struct pkcs7_st*`|3216|
|[`digest`](../../../mars/openssl/include/openssl/pkcs7.h#L101)|`ASN1_OCTET_STRING*`|`pkcs7_digest_st` 的成员，承载 `ASN1_OCTET_STRING*`|3216|

### [`pkcs7_encrypted_st`](../../../mars/openssl/include/openssl/pkcs7.h#L104) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_encrypted_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/pkcs7.h#L105)|`ASN1_INTEGER*`|`pkcs7_encrypted_st` 的成员，承载 `ASN1_INTEGER*`|3216|
|[`enc_data`](../../../mars/openssl/include/openssl/pkcs7.h#L106)|`PKCS7_ENC_CONTENT*`|`pkcs7_encrypted_st` 的成员，承载 `PKCS7_ENC_CONTENT*`|3216|

### [`pkcs7_st`](../../../mars/openssl/include/openssl/pkcs7.h#L109) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`asn1`](../../../mars/openssl/include/openssl/pkcs7.h#L114)|`unsigned char*`|`pkcs7_st` 的成员，承载 `unsigned char*`|3216|
|[`length`](../../../mars/openssl/include/openssl/pkcs7.h#L115)|`long`|长度|3216|
|[`state`](../../../mars/openssl/include/openssl/pkcs7.h#L119)|`int`|`pkcs7_st` 的成员，承载 `int`|3216|
|[`detached`](../../../mars/openssl/include/openssl/pkcs7.h#L120)|`int`|`pkcs7_st` 的成员，承载 `int`|3216|
|[`type`](../../../mars/openssl/include/openssl/pkcs7.h#L121)|`ASN1_OBJECT*`|类型|3216|
|[`d`](../../../mars/openssl/include/openssl/pkcs7.h#L143)|`union { char *ptr; /* NID_pkcs7_data */ ASN1_OCTET_STRING *data; /* NID_pkcs7_signed */ PKCS7_S`|`pkcs7_st` 的成员，承载 `union { char *ptr; /* NID_pkcs7_data */ ASN1_OCTET_STRING *data; /* NID_pkcs7_signed */ PKCS7_S`|3216|

### [`pkcs7_st.匿名@127`](../../../mars/openssl/include/openssl/pkcs7.h#L127) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `pkcs7_st.匿名@127`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/openssl/include/openssl/pkcs7.h#L128)|`char*`|`pkcs7_st.匿名@127` 的成员，承载 `char*`|3216|
|[`data`](../../../mars/openssl/include/openssl/pkcs7.h#L130)|`ASN1_OCTET_STRING*`|数据|3216|
|[`sign`](../../../mars/openssl/include/openssl/pkcs7.h#L132)|`PKCS7_SIGNED*`|`pkcs7_st.匿名@127` 的成员，承载 `PKCS7_SIGNED*`|3216|
|[`enveloped`](../../../mars/openssl/include/openssl/pkcs7.h#L134)|`PKCS7_ENVELOPE*`|`pkcs7_st.匿名@127` 的成员，承载 `PKCS7_ENVELOPE*`|3216|
|[`signed_and_enveloped`](../../../mars/openssl/include/openssl/pkcs7.h#L136)|`PKCS7_SIGN_ENVELOPE*`|`pkcs7_st.匿名@127` 的成员，承载 `PKCS7_SIGN_ENVELOPE*`|3216|
|[`digest`](../../../mars/openssl/include/openssl/pkcs7.h#L138)|`PKCS7_DIGEST*`|`pkcs7_st.匿名@127` 的成员，承载 `PKCS7_DIGEST*`|3216|
|[`encrypted`](../../../mars/openssl/include/openssl/pkcs7.h#L140)|`PKCS7_ENCRYPT*`|`pkcs7_st.匿名@127` 的成员，承载 `PKCS7_ENCRYPT*`|3216|
|[`other`](../../../mars/openssl/include/openssl/pkcs7.h#L142)|`ASN1_TYPE*`|`pkcs7_st.匿名@127` 的成员，承载 `ASN1_TYPE*`|3216|

## 3218 · [`mars/openssl/include/openssl/rand.h`](../../../mars/openssl/include/openssl/rand.h) †

加密接口与平台预编译包 / 公开头文件。上游：`2849`。下游：`openssl/e_os2.h`、`openssl/ossl_typ.h`、`openssl/randerr.h`、`stdlib.h`。

### [`rand_meth_st`](../../../mars/openssl/include/openssl/rand.h#L22) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `rand_meth_st`；代表操作：`(*seed)`、`(*bytes)`、`(*cleanup)`、`(*add)`、`(*pseudorand)`、`(*status)`。

## 3221 · [`mars/openssl/include/openssl/rc2.h`](../../../mars/openssl/include/openssl/rc2.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`。

### [`rc2_key_st`](../../../mars/openssl/include/openssl/rc2.h#L28) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `rc2_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/openssl/include/openssl/rc2.h#L29)|`RC2_INT`|数据|3221|

## 3222 · [`mars/openssl/include/openssl/rc4.h`](../../../mars/openssl/include/openssl/rc4.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`、`stddef.h`。

### [`rc4_key_st`](../../../mars/openssl/include/openssl/rc4.h#L21) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `rc4_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`x`](../../../mars/openssl/include/openssl/rc4.h#L22)|`RC4_INT`|`rc4_key_st` 的成员，承载 `RC4_INT`|3222|
|[`y`](../../../mars/openssl/include/openssl/rc4.h#L22)|`RC4_INT`|`rc4_key_st` 的成员，承载 `RC4_INT`|3222|
|[`data`](../../../mars/openssl/include/openssl/rc4.h#L23)|`RC4_INT`|数据|3222|

## 3223 · [`mars/openssl/include/openssl/rc5.h`](../../../mars/openssl/include/openssl/rc5.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/opensslconf.h`。

### [`rc5_key_st`](../../../mars/openssl/include/openssl/rc5.h#L36) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `rc5_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rounds`](../../../mars/openssl/include/openssl/rc5.h#L38)|`int`|`rc5_key_st` 的成员，承载 `int`|3223|
|[`data`](../../../mars/openssl/include/openssl/rc5.h#L39)|`RC5_32_INT`|数据|3223|

## 3224 · [`mars/openssl/include/openssl/ripemd.h`](../../../mars/openssl/include/openssl/ripemd.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`。

### [`RIPEMD160state_st`](../../../mars/openssl/include/openssl/ripemd.h#L28) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `RIPEMD160state_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`A`](../../../mars/openssl/include/openssl/ripemd.h#L29)|`RIPEMD160_LONG`|`RIPEMD160state_st` 的成员，承载 `RIPEMD160_LONG`|3224|
|[`B`](../../../mars/openssl/include/openssl/ripemd.h#L29)|`RIPEMD160_LONG`|`RIPEMD160state_st` 的成员，承载 `RIPEMD160_LONG`|3224|
|[`C`](../../../mars/openssl/include/openssl/ripemd.h#L29)|`RIPEMD160_LONG`|`RIPEMD160state_st` 的成员，承载 `RIPEMD160_LONG`|3224|
|[`D`](../../../mars/openssl/include/openssl/ripemd.h#L29)|`RIPEMD160_LONG`|`RIPEMD160state_st` 的成员，承载 `RIPEMD160_LONG`|3224|
|[`E`](../../../mars/openssl/include/openssl/ripemd.h#L29)|`RIPEMD160_LONG`|`RIPEMD160state_st` 的成员，承载 `RIPEMD160_LONG`|3224|
|[`Nl`](../../../mars/openssl/include/openssl/ripemd.h#L30)|`RIPEMD160_LONG`|`RIPEMD160state_st` 的成员，承载 `RIPEMD160_LONG`|3224|
|[`Nh`](../../../mars/openssl/include/openssl/ripemd.h#L30)|`RIPEMD160_LONG`|`RIPEMD160state_st` 的成员，承载 `RIPEMD160_LONG`|3224|
|[`data`](../../../mars/openssl/include/openssl/ripemd.h#L31)|`RIPEMD160_LONG`|数据|3224|
|[`num`](../../../mars/openssl/include/openssl/ripemd.h#L32)|`unsigned int`|`RIPEMD160state_st` 的成员，承载 `unsigned int`|3224|

## 3225 · [`mars/openssl/include/openssl/rsa.h`](../../../mars/openssl/include/openssl/rsa.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/asn1.h`、`openssl/bio.h`、`openssl/bn.h`、`openssl/crypto.h`、`openssl/opensslconf.h`、`openssl/ossl_typ.h`、`openssl/rsaerr.h`。

### [`rsa_pss_params_st`](../../../mars/openssl/include/openssl/rsa.h#L283) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `rsa_pss_params_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hashAlgorithm`](../../../mars/openssl/include/openssl/rsa.h#L284)|`X509_ALGOR*`|`rsa_pss_params_st` 的成员，承载 `X509_ALGOR*`|3225|
|[`maskGenAlgorithm`](../../../mars/openssl/include/openssl/rsa.h#L285)|`X509_ALGOR*`|`rsa_pss_params_st` 的成员，承载 `X509_ALGOR*`|3225|
|[`saltLength`](../../../mars/openssl/include/openssl/rsa.h#L286)|`ASN1_INTEGER*`|`rsa_pss_params_st` 的成员，承载 `ASN1_INTEGER*`|3225|
|[`trailerField`](../../../mars/openssl/include/openssl/rsa.h#L287)|`ASN1_INTEGER*`|`rsa_pss_params_st` 的成员，承载 `ASN1_INTEGER*`|3225|
|[`maskHash`](../../../mars/openssl/include/openssl/rsa.h#L289)|`X509_ALGOR*`|`rsa_pss_params_st` 的成员，承载 `X509_ALGOR*`|3225|

### [`rsa_oaep_params_st`](../../../mars/openssl/include/openssl/rsa.h#L294) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `rsa_oaep_params_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hashFunc`](../../../mars/openssl/include/openssl/rsa.h#L295)|`X509_ALGOR*`|`rsa_oaep_params_st` 的成员，承载 `X509_ALGOR*`|3225|
|[`maskGenFunc`](../../../mars/openssl/include/openssl/rsa.h#L296)|`X509_ALGOR*`|`rsa_oaep_params_st` 的成员，承载 `X509_ALGOR*`|3225|
|[`pSourceFunc`](../../../mars/openssl/include/openssl/rsa.h#L297)|`X509_ALGOR*`|`rsa_oaep_params_st` 的成员，承载 `X509_ALGOR*`|3225|
|[`maskHash`](../../../mars/openssl/include/openssl/rsa.h#L299)|`X509_ALGOR*`|`rsa_oaep_params_st` 的成员，承载 `X509_ALGOR*`|3225|

## 3228 · [`mars/openssl/include/openssl/seed.h`](../../../mars/openssl/include/openssl/seed.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/crypto.h`、`openssl/e_os2.h`、`openssl/opensslconf.h`、`sys/types.h`。

### [`seed_key_st`](../../../mars/openssl/include/openssl/seed.h#L60) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `seed_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/openssl/include/openssl/seed.h#L62)|`unsigned long`|数据|3228|
|[`data`](../../../mars/openssl/include/openssl/seed.h#L64)|`unsigned int`|数据|3228|

## 3229 · [`mars/openssl/include/openssl/sha.h`](../../../mars/openssl/include/openssl/sha.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/e_os2.h`、`stddef.h`。

### [`SHAstate_st`](../../../mars/openssl/include/openssl/sha.h#L34) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SHAstate_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`h0`](../../../mars/openssl/include/openssl/sha.h#L35)|`SHA_LONG`|`SHAstate_st` 的成员，承载 `SHA_LONG`|3229|
|[`h1`](../../../mars/openssl/include/openssl/sha.h#L35)|`SHA_LONG`|`SHAstate_st` 的成员，承载 `SHA_LONG`|3229|
|[`h2`](../../../mars/openssl/include/openssl/sha.h#L35)|`SHA_LONG`|`SHAstate_st` 的成员，承载 `SHA_LONG`|3229|
|[`h3`](../../../mars/openssl/include/openssl/sha.h#L35)|`SHA_LONG`|`SHAstate_st` 的成员，承载 `SHA_LONG`|3229|
|[`h4`](../../../mars/openssl/include/openssl/sha.h#L35)|`SHA_LONG`|`SHAstate_st` 的成员，承载 `SHA_LONG`|3229|
|[`Nl`](../../../mars/openssl/include/openssl/sha.h#L36)|`SHA_LONG`|`SHAstate_st` 的成员，承载 `SHA_LONG`|3229|
|[`Nh`](../../../mars/openssl/include/openssl/sha.h#L36)|`SHA_LONG`|`SHAstate_st` 的成员，承载 `SHA_LONG`|3229|
|[`data`](../../../mars/openssl/include/openssl/sha.h#L37)|`SHA_LONG`|数据|3229|
|[`num`](../../../mars/openssl/include/openssl/sha.h#L38)|`unsigned int`|`SHAstate_st` 的成员，承载 `unsigned int`|3229|

### [`SHA256state_st`](../../../mars/openssl/include/openssl/sha.h#L51) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SHA256state_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`h`](../../../mars/openssl/include/openssl/sha.h#L52)|`SHA_LONG`|`SHA256state_st` 的成员，承载 `SHA_LONG`|3229|
|[`Nl`](../../../mars/openssl/include/openssl/sha.h#L53)|`SHA_LONG`|`SHA256state_st` 的成员，承载 `SHA_LONG`|3229|
|[`Nh`](../../../mars/openssl/include/openssl/sha.h#L53)|`SHA_LONG`|`SHA256state_st` 的成员，承载 `SHA_LONG`|3229|
|[`data`](../../../mars/openssl/include/openssl/sha.h#L54)|`SHA_LONG`|数据|3229|
|[`num`](../../../mars/openssl/include/openssl/sha.h#L55)|`unsigned int`|`SHA256state_st` 的成员，承载 `unsigned int`|3229|
|[`md_len`](../../../mars/openssl/include/openssl/sha.h#L55)|`unsigned int`|`SHA256state_st` 的成员，承载 `unsigned int`|3229|

### [`SHA512state_st`](../../../mars/openssl/include/openssl/sha.h#L95) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SHA512state_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`h`](../../../mars/openssl/include/openssl/sha.h#L96)|`SHA_LONG64`|`SHA512state_st` 的成员，承载 `SHA_LONG64`|3229|
|[`Nl`](../../../mars/openssl/include/openssl/sha.h#L97)|`SHA_LONG64`|`SHA512state_st` 的成员，承载 `SHA_LONG64`|3229|
|[`Nh`](../../../mars/openssl/include/openssl/sha.h#L97)|`SHA_LONG64`|`SHA512state_st` 的成员，承载 `SHA_LONG64`|3229|
|[`u`](../../../mars/openssl/include/openssl/sha.h#L101)|`union { SHA_LONG64 d[SHA_LBLOCK]; unsigned char p[SHA512_CBLOCK]; }`|`SHA512state_st` 的成员，承载 `union { SHA_LONG64 d[SHA_LBLOCK]; unsigned char p[SHA512_CBLOCK]; }`|3229|
|[`num`](../../../mars/openssl/include/openssl/sha.h#L102)|`unsigned int`|`SHA512state_st` 的成员，承载 `unsigned int`|3229|
|[`md_len`](../../../mars/openssl/include/openssl/sha.h#L102)|`unsigned int`|`SHA512state_st` 的成员，承载 `unsigned int`|3229|

### [`SHA512state_st.匿名@98`](../../../mars/openssl/include/openssl/sha.h#L98) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `SHA512state_st.匿名@98`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`d`](../../../mars/openssl/include/openssl/sha.h#L99)|`SHA_LONG64`|`SHA512state_st.匿名@98` 的成员，承载 `SHA_LONG64`|3229|
|[`p`](../../../mars/openssl/include/openssl/sha.h#L100)|`unsigned char`|`SHA512state_st.匿名@98` 的成员，承载 `unsigned char`|3229|

## 3230 · [`mars/openssl/include/openssl/srp.h`](../../../mars/openssl/include/openssl/srp.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/bn.h`、`openssl/crypto.h`、`openssl/opensslconf.h`、`openssl/safestack.h`、`stdio.h`、`string.h`。

### [`SRP_gN_cache_st`](../../../mars/openssl/include/openssl/srp.h#L30) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SRP_gN_cache_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`b64_bn`](../../../mars/openssl/include/openssl/srp.h#L31)|`char*`|`SRP_gN_cache_st` 的成员，承载 `char*`|3230|
|[`bn`](../../../mars/openssl/include/openssl/srp.h#L32)|`BIGNUM*`|`SRP_gN_cache_st` 的成员，承载 `BIGNUM*`|3230|

### [`SRP_user_pwd_st`](../../../mars/openssl/include/openssl/srp.h#L38) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SRP_user_pwd_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`id`](../../../mars/openssl/include/openssl/srp.h#L40)|`char*`|标识|3230|
|[`s`](../../../mars/openssl/include/openssl/srp.h#L41)|`BIGNUM*`|`SRP_user_pwd_st` 的成员，承载 `BIGNUM*`|3230|
|[`v`](../../../mars/openssl/include/openssl/srp.h#L42)|`BIGNUM*`|`SRP_user_pwd_st` 的成员，承载 `BIGNUM*`|3230|
|[`g`](../../../mars/openssl/include/openssl/srp.h#L44)|`BIGNUM*`|`SRP_user_pwd_st` 的成员，承载 `BIGNUM*`|3230|
|[`N`](../../../mars/openssl/include/openssl/srp.h#L45)|`BIGNUM*`|`SRP_user_pwd_st` 的成员，承载 `BIGNUM*`|3230|
|[`info`](../../../mars/openssl/include/openssl/srp.h#L47)|`char*`|`SRP_user_pwd_st` 的成员，承载 `char*`|3230|

### [`SRP_VBASE_st`](../../../mars/openssl/include/openssl/srp.h#L54) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SRP_VBASE_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`users_pwd`](../../../mars/openssl/include/openssl/srp.h#L55)|`STACK_OF*`|`SRP_VBASE_st` 的成员，承载 `STACK_OF*`|3230|
|[`gN_cache`](../../../mars/openssl/include/openssl/srp.h#L56)|`STACK_OF*`|`SRP_VBASE_st` 的成员，承载 `STACK_OF*`|3230|
|[`seed_key`](../../../mars/openssl/include/openssl/srp.h#L58)|`char*`|`SRP_VBASE_st` 的成员，承载 `char*`|3230|
|[`default_g`](../../../mars/openssl/include/openssl/srp.h#L59)|`BIGNUM*`|`SRP_VBASE_st` 的成员，承载 `BIGNUM*`|3230|
|[`default_N`](../../../mars/openssl/include/openssl/srp.h#L60)|`BIGNUM*`|`SRP_VBASE_st` 的成员，承载 `BIGNUM*`|3230|

### [`SRP_gN_st`](../../../mars/openssl/include/openssl/srp.h#L66) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SRP_gN_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`id`](../../../mars/openssl/include/openssl/srp.h#L67)|`char*`|标识|3230|
|[`g`](../../../mars/openssl/include/openssl/srp.h#L68)|`BIGNUM*`|`SRP_gN_st` 的成员，承载 `BIGNUM*`|3230|
|[`N`](../../../mars/openssl/include/openssl/srp.h#L69)|`BIGNUM*`|`SRP_gN_st` 的成员，承载 `BIGNUM*`|3230|

## 3232 · [`mars/openssl/include/openssl/ssl.h`](../../../mars/openssl/include/openssl/ssl.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/async.h`、`openssl/bio.h`、`openssl/buffer.h`、`openssl/comp.h`、`openssl/crypto.h`、`openssl/ct.h`、`openssl/dtls1.h`、`openssl/e_os2.h`、`openssl/hmac.h`、`openssl/lhash.h`、`openssl/opensslconf.h`、`openssl/pem.h`、`openssl/safestack.h`、`openssl/srtp.h`、`openssl/ssl2.h`、`openssl/ssl3.h`、`openssl/sslerr.h`、`openssl/symhacks.h`、`openssl/tls1.h`、`openssl/x509.h`。

### [`srtp_protection_profile_st`](../../../mars/openssl/include/openssl/ssl.h#L222) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `srtp_protection_profile_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/openssl/include/openssl/ssl.h#L223)|`char*`|名称|3232|
|[`id`](../../../mars/openssl/include/openssl/ssl.h#L224)|`unsigned long`|标识|3232|

## 3240 · [`mars/openssl/include/openssl/tls1.h`](../../../mars/openssl/include/openssl/tls1.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/buffer.h`、`openssl/x509.h`。

### [`tls_session_ticket_ext_st`](../../../mars/openssl/include/openssl/tls1.h#L1229) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `tls_session_ticket_ext_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/include/openssl/tls1.h#L1230)|`unsigned short`|长度|3240|
|[`data`](../../../mars/openssl/include/openssl/tls1.h#L1231)|`void*`|数据|3240|

## 3243 · [`mars/openssl/include/openssl/txt_db.h`](../../../mars/openssl/include/openssl/txt_db.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/bio.h`、`openssl/lhash.h`、`openssl/opensslconf.h`、`openssl/safestack.h`。

### [`txt_db_st`](../../../mars/openssl/include/openssl/txt_db.h#L33) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `txt_db_st`；代表操作：`(**qual)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`num_fields`](../../../mars/openssl/include/openssl/txt_db.h#L34)|`int`|`txt_db_st` 的成员，承载 `int`|3243|
|[`data`](../../../mars/openssl/include/openssl/txt_db.h#L35)|`STACK_OF*`|数据|3243|
|[`index`](../../../mars/openssl/include/openssl/txt_db.h#L36)|`LHASH_OF*`|`txt_db_st` 的成员，承载 `LHASH_OF*`|3243|
|[`error`](../../../mars/openssl/include/openssl/txt_db.h#L38)|`long`|`txt_db_st` 的成员，承载 `long`|3243|
|[`arg1`](../../../mars/openssl/include/openssl/txt_db.h#L39)|`long`|`txt_db_st` 的成员，承载 `long`|3243|
|[`arg2`](../../../mars/openssl/include/openssl/txt_db.h#L40)|`long`|`txt_db_st` 的成员，承载 `long`|3243|
|[`arg_row`](../../../mars/openssl/include/openssl/txt_db.h#L41)|`OPENSSL_STRING*`|`txt_db_st` 的成员，承载 `OPENSSL_STRING*`|3243|

## 3246 · [`mars/openssl/include/openssl/whrlpool.h`](../../../mars/openssl/include/openssl/whrlpool.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/e_os2.h`、`openssl/opensslconf.h`、`stddef.h`。

### [`WHIRLPOOL_CTX`](../../../mars/openssl/include/openssl/whrlpool.h#L26) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `WHIRLPOOL_CTX`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`H`](../../../mars/openssl/include/openssl/whrlpool.h#L31)|`union { unsigned char c[WHIRLPOOL_DIGEST_LENGTH]; /* double q is here to ensure 64-bit alignmen`|`WHIRLPOOL_CTX` 的成员，承载 `union { unsigned char c[WHIRLPOOL_DIGEST_LENGTH]; /* double q is here to ensure 64-bit alignmen`|3246|
|[`data`](../../../mars/openssl/include/openssl/whrlpool.h#L32)|`unsigned char`|数据|3246|
|[`bitoff`](../../../mars/openssl/include/openssl/whrlpool.h#L33)|`unsigned int`|`WHIRLPOOL_CTX` 的成员，承载 `unsigned int`|3246|
|[`bitlen`](../../../mars/openssl/include/openssl/whrlpool.h#L34)|`size_t`|`WHIRLPOOL_CTX` 的成员，承载 `size_t`|3246|

### [`WHIRLPOOL_CTX.匿名@27`](../../../mars/openssl/include/openssl/whrlpool.h#L27) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `WHIRLPOOL_CTX.匿名@27`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`c`](../../../mars/openssl/include/openssl/whrlpool.h#L28)|`unsigned char`|`WHIRLPOOL_CTX.匿名@27` 的成员，承载 `unsigned char`|3246|
|[`q`](../../../mars/openssl/include/openssl/whrlpool.h#L30)|`double`|`WHIRLPOOL_CTX.匿名@27` 的成员，承载 `double`|3246|

## 3247 · [`mars/openssl/include/openssl/x509.h`](../../../mars/openssl/include/openssl/x509.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/asn1.h`、`openssl/bio.h`、`openssl/buffer.h`、`openssl/dh.h`、`openssl/dsa.h`、`openssl/e_os2.h`、`openssl/ec.h`、`openssl/evp.h`、`openssl/ossl_typ.h`、`openssl/pkcs7.h`、`openssl/rsa.h`、`openssl/safestack.h`、`openssl/sha.h`、`openssl/symhacks.h`、`openssl/x509_vfy.h`、`openssl/x509err.h`。

### [`X509_algor_st`](../../../mars/openssl/include/openssl/x509.h#L59) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `X509_algor_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`algorithm`](../../../mars/openssl/include/openssl/x509.h#L60)|`ASN1_OBJECT*`|`X509_algor_st` 的成员，承载 `ASN1_OBJECT*`|3247|
|[`parameter`](../../../mars/openssl/include/openssl/x509.h#L61)|`ASN1_TYPE*`|`X509_algor_st` 的成员，承载 `ASN1_TYPE*`|3247|

### [`X509_val_st`](../../../mars/openssl/include/openssl/x509.h#L66) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `X509_val_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`notBefore`](../../../mars/openssl/include/openssl/x509.h#L67)|`ASN1_TIME*`|`X509_val_st` 的成员，承载 `ASN1_TIME*`|3247|
|[`notAfter`](../../../mars/openssl/include/openssl/x509.h#L68)|`ASN1_TIME*`|`X509_val_st` 的成员，承载 `ASN1_TIME*`|3247|

### [`x509_trust_st`](../../../mars/openssl/include/openssl/x509.h#L103) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `x509_trust_st`；代表操作：`(*check_trust)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`trust`](../../../mars/openssl/include/openssl/x509.h#L104)|`int`|`x509_trust_st` 的成员，承载 `int`|3247|
|[`flags`](../../../mars/openssl/include/openssl/x509.h#L105)|`int`|`x509_trust_st` 的成员，承载 `int`|3247|
|[`name`](../../../mars/openssl/include/openssl/x509.h#L107)|`char*`|名称|3247|
|[`arg1`](../../../mars/openssl/include/openssl/x509.h#L108)|`int`|`x509_trust_st` 的成员，承载 `int`|3247|
|[`arg2`](../../../mars/openssl/include/openssl/x509.h#L109)|`void*`|`x509_trust_st` 的成员，承载 `void*`|3247|

### [`private_key_st`](../../../mars/openssl/include/openssl/x509.h#L230) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `private_key_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/x509.h#L231)|`int`|`private_key_st` 的成员，承载 `int`|3247|
|[`enc_algor`](../../../mars/openssl/include/openssl/x509.h#L233)|`X509_ALGOR*`|`private_key_st` 的成员，承载 `X509_ALGOR*`|3247|
|[`enc_pkey`](../../../mars/openssl/include/openssl/x509.h#L234)|`ASN1_OCTET_STRING*`|`private_key_st` 的成员，承载 `ASN1_OCTET_STRING*`|3247|
|[`dec_pkey`](../../../mars/openssl/include/openssl/x509.h#L236)|`EVP_PKEY*`|`private_key_st` 的成员，承载 `EVP_PKEY*`|3247|
|[`key_length`](../../../mars/openssl/include/openssl/x509.h#L238)|`int`|`private_key_st` 的成员，承载 `int`|3247|
|[`key_data`](../../../mars/openssl/include/openssl/x509.h#L239)|`char*`|`private_key_st` 的成员，承载 `char*`|3247|
|[`key_free`](../../../mars/openssl/include/openssl/x509.h#L240)|`int`|`private_key_st` 的成员，承载 `int`|3247|
|[`cipher`](../../../mars/openssl/include/openssl/x509.h#L242)|`EVP_CIPHER_INFO`|`private_key_st` 的成员，承载 `EVP_CIPHER_INFO`|3247|

### [`X509_info_st`](../../../mars/openssl/include/openssl/x509.h#L245) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `X509_info_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`x509`](../../../mars/openssl/include/openssl/x509.h#L246)|`X509*`|`X509_info_st` 的成员，承载 `X509*`|3247|
|[`crl`](../../../mars/openssl/include/openssl/x509.h#L247)|`X509_CRL*`|`X509_info_st` 的成员，承载 `X509_CRL*`|3247|
|[`x_pkey`](../../../mars/openssl/include/openssl/x509.h#L248)|`X509_PKEY*`|`X509_info_st` 的成员，承载 `X509_PKEY*`|3247|
|[`enc_cipher`](../../../mars/openssl/include/openssl/x509.h#L249)|`EVP_CIPHER_INFO`|`X509_info_st` 的成员，承载 `EVP_CIPHER_INFO`|3247|
|[`enc_len`](../../../mars/openssl/include/openssl/x509.h#L250)|`int`|`X509_info_st` 的成员，承载 `int`|3247|
|[`enc_data`](../../../mars/openssl/include/openssl/x509.h#L251)|`char*`|`X509_info_st` 的成员，承载 `char*`|3247|

### [`Netscape_spkac_st`](../../../mars/openssl/include/openssl/x509.h#L260) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `Netscape_spkac_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pubkey`](../../../mars/openssl/include/openssl/x509.h#L261)|`X509_PUBKEY*`|`Netscape_spkac_st` 的成员，承载 `X509_PUBKEY*`|3247|
|[`challenge`](../../../mars/openssl/include/openssl/x509.h#L262)|`ASN1_IA5STRING*`|`Netscape_spkac_st` 的成员，承载 `ASN1_IA5STRING*`|3247|

### [`Netscape_spki_st`](../../../mars/openssl/include/openssl/x509.h#L265) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `Netscape_spki_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`spkac`](../../../mars/openssl/include/openssl/x509.h#L266)|`NETSCAPE_SPKAC*`|`Netscape_spki_st` 的成员，承载 `NETSCAPE_SPKAC*`|3247|
|[`sig_algor`](../../../mars/openssl/include/openssl/x509.h#L267)|`X509_ALGOR`|`Netscape_spki_st` 的成员，承载 `X509_ALGOR`|3247|
|[`signature`](../../../mars/openssl/include/openssl/x509.h#L268)|`ASN1_BIT_STRING*`|`Netscape_spki_st` 的成员，承载 `ASN1_BIT_STRING*`|3247|

### [`Netscape_certificate_sequence`](../../../mars/openssl/include/openssl/x509.h#L272) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `Netscape_certificate_sequence`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/x509.h#L273)|`ASN1_OBJECT*`|类型|3247|
|[`certs`](../../../mars/openssl/include/openssl/x509.h#L274)|`STACK_OF*`|`Netscape_certificate_sequence` 的成员，承载 `STACK_OF*`|3247|

### [`PBEPARAM_st`](../../../mars/openssl/include/openssl/x509.h#L286) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `PBEPARAM_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`salt`](../../../mars/openssl/include/openssl/x509.h#L287)|`ASN1_OCTET_STRING*`|`PBEPARAM_st` 的成员，承载 `ASN1_OCTET_STRING*`|3247|
|[`iter`](../../../mars/openssl/include/openssl/x509.h#L288)|`ASN1_INTEGER*`|`PBEPARAM_st` 的成员，承载 `ASN1_INTEGER*`|3247|

### [`PBE2PARAM_st`](../../../mars/openssl/include/openssl/x509.h#L293) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `PBE2PARAM_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`keyfunc`](../../../mars/openssl/include/openssl/x509.h#L294)|`X509_ALGOR*`|`PBE2PARAM_st` 的成员，承载 `X509_ALGOR*`|3247|
|[`encryption`](../../../mars/openssl/include/openssl/x509.h#L295)|`X509_ALGOR*`|`PBE2PARAM_st` 的成员，承载 `X509_ALGOR*`|3247|

### [`PBKDF2PARAM_st`](../../../mars/openssl/include/openssl/x509.h#L298) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `PBKDF2PARAM_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`salt`](../../../mars/openssl/include/openssl/x509.h#L300)|`ASN1_TYPE*`|`PBKDF2PARAM_st` 的成员，承载 `ASN1_TYPE*`|3247|
|[`iter`](../../../mars/openssl/include/openssl/x509.h#L301)|`ASN1_INTEGER*`|`PBKDF2PARAM_st` 的成员，承载 `ASN1_INTEGER*`|3247|
|[`keylength`](../../../mars/openssl/include/openssl/x509.h#L302)|`ASN1_INTEGER*`|`PBKDF2PARAM_st` 的成员，承载 `ASN1_INTEGER*`|3247|
|[`prf`](../../../mars/openssl/include/openssl/x509.h#L303)|`X509_ALGOR*`|`PBKDF2PARAM_st` 的成员，承载 `X509_ALGOR*`|3247|

### [`SCRYPT_PARAMS_st`](../../../mars/openssl/include/openssl/x509.h#L307) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SCRYPT_PARAMS_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`salt`](../../../mars/openssl/include/openssl/x509.h#L308)|`ASN1_OCTET_STRING*`|`SCRYPT_PARAMS_st` 的成员，承载 `ASN1_OCTET_STRING*`|3247|
|[`costParameter`](../../../mars/openssl/include/openssl/x509.h#L309)|`ASN1_INTEGER*`|`SCRYPT_PARAMS_st` 的成员，承载 `ASN1_INTEGER*`|3247|
|[`blockSize`](../../../mars/openssl/include/openssl/x509.h#L310)|`ASN1_INTEGER*`|`SCRYPT_PARAMS_st` 的成员，承载 `ASN1_INTEGER*`|3247|
|[`parallelizationParameter`](../../../mars/openssl/include/openssl/x509.h#L311)|`ASN1_INTEGER*`|`SCRYPT_PARAMS_st` 的成员，承载 `ASN1_INTEGER*`|3247|
|[`keyLength`](../../../mars/openssl/include/openssl/x509.h#L312)|`ASN1_INTEGER*`|`SCRYPT_PARAMS_st` 的成员，承载 `ASN1_INTEGER*`|3247|

## 3250 · [`mars/openssl/include/openssl/x509v3.h`](../../../mars/openssl/include/openssl/x509v3.h) †

加密接口与平台预编译包 / 公开头文件。上游：—。下游：`openssl/bio.h`、`openssl/conf.h`、`openssl/x509.h`、`openssl/x509v3err.h`。

### [`v3_ext_method`](../../../mars/openssl/include/openssl/x509v3.h#L49) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `v3_ext_method`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ext_nid`](../../../mars/openssl/include/openssl/x509v3.h#L50)|`int`|`v3_ext_method` 的成员，承载 `int`|3250|
|[`ext_flags`](../../../mars/openssl/include/openssl/x509v3.h#L51)|`int`|`v3_ext_method` 的成员，承载 `int`|3250|
|[`it`](../../../mars/openssl/include/openssl/x509v3.h#L53)|`ASN1_ITEM_EXP*`|`v3_ext_method` 的成员，承载 `ASN1_ITEM_EXP*`|3250|
|[`ext_new`](../../../mars/openssl/include/openssl/x509v3.h#L55)|`X509V3_EXT_NEW`|`v3_ext_method` 的成员，承载 `X509V3_EXT_NEW`|3250|
|[`ext_free`](../../../mars/openssl/include/openssl/x509v3.h#L56)|`X509V3_EXT_FREE`|`v3_ext_method` 的成员，承载 `X509V3_EXT_FREE`|3250|
|[`d2i`](../../../mars/openssl/include/openssl/x509v3.h#L57)|`X509V3_EXT_D2I`|`v3_ext_method` 的成员，承载 `X509V3_EXT_D2I`|3250|
|[`i2d`](../../../mars/openssl/include/openssl/x509v3.h#L58)|`X509V3_EXT_I2D`|`v3_ext_method` 的成员，承载 `X509V3_EXT_I2D`|3250|
|[`i2s`](../../../mars/openssl/include/openssl/x509v3.h#L60)|`X509V3_EXT_I2S`|`v3_ext_method` 的成员，承载 `X509V3_EXT_I2S`|3250|
|[`s2i`](../../../mars/openssl/include/openssl/x509v3.h#L61)|`X509V3_EXT_S2I`|`v3_ext_method` 的成员，承载 `X509V3_EXT_S2I`|3250|
|[`i2v`](../../../mars/openssl/include/openssl/x509v3.h#L63)|`X509V3_EXT_I2V`|`v3_ext_method` 的成员，承载 `X509V3_EXT_I2V`|3250|
|[`v2i`](../../../mars/openssl/include/openssl/x509v3.h#L64)|`X509V3_EXT_V2I`|`v3_ext_method` 的成员，承载 `X509V3_EXT_V2I`|3250|
|[`i2r`](../../../mars/openssl/include/openssl/x509v3.h#L66)|`X509V3_EXT_I2R`|`v3_ext_method` 的成员，承载 `X509V3_EXT_I2R`|3250|
|[`r2i`](../../../mars/openssl/include/openssl/x509v3.h#L67)|`X509V3_EXT_R2I`|`v3_ext_method` 的成员，承载 `X509V3_EXT_R2I`|3250|
|[`usr_data`](../../../mars/openssl/include/openssl/x509v3.h#L68)|`void*`|`v3_ext_method` 的成员，承载 `void*`|3250|

### [`X509V3_CONF_METHOD_st`](../../../mars/openssl/include/openssl/x509v3.h#L71) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `X509V3_CONF_METHOD_st`；代表操作：`(*free_string)`、`(*free_section)`。

### [`v3_ext_ctx`](../../../mars/openssl/include/openssl/x509v3.h#L79) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `v3_ext_ctx`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`flags`](../../../mars/openssl/include/openssl/x509v3.h#L82)|`int`|`v3_ext_ctx` 的成员，承载 `int`|3250|
|[`issuer_cert`](../../../mars/openssl/include/openssl/x509v3.h#L83)|`X509*`|`v3_ext_ctx` 的成员，承载 `X509*`|3250|
|[`subject_cert`](../../../mars/openssl/include/openssl/x509v3.h#L84)|`X509*`|`v3_ext_ctx` 的成员，承载 `X509*`|3250|
|[`subject_req`](../../../mars/openssl/include/openssl/x509v3.h#L85)|`X509_REQ*`|`v3_ext_ctx` 的成员，承载 `X509_REQ*`|3250|
|[`crl`](../../../mars/openssl/include/openssl/x509v3.h#L86)|`X509_CRL*`|`v3_ext_ctx` 的成员，承载 `X509_CRL*`|3250|
|[`db_meth`](../../../mars/openssl/include/openssl/x509v3.h#L87)|`X509V3_CONF_METHOD*`|`v3_ext_ctx` 的成员，承载 `X509V3_CONF_METHOD*`|3250|
|[`db`](../../../mars/openssl/include/openssl/x509v3.h#L88)|`void*`|`v3_ext_ctx` 的成员，承载 `void*`|3250|

### [`BASIC_CONSTRAINTS_st`](../../../mars/openssl/include/openssl/x509v3.h#L103) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `BASIC_CONSTRAINTS_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ca`](../../../mars/openssl/include/openssl/x509v3.h#L104)|`int`|`BASIC_CONSTRAINTS_st` 的成员，承载 `int`|3250|
|[`pathlen`](../../../mars/openssl/include/openssl/x509v3.h#L105)|`ASN1_INTEGER*`|`BASIC_CONSTRAINTS_st` 的成员，承载 `ASN1_INTEGER*`|3250|

### [`PKEY_USAGE_PERIOD_st`](../../../mars/openssl/include/openssl/x509v3.h#L108) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `PKEY_USAGE_PERIOD_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`notBefore`](../../../mars/openssl/include/openssl/x509v3.h#L109)|`ASN1_GENERALIZEDTIME*`|`PKEY_USAGE_PERIOD_st` 的成员，承载 `ASN1_GENERALIZEDTIME*`|3250|
|[`notAfter`](../../../mars/openssl/include/openssl/x509v3.h#L110)|`ASN1_GENERALIZEDTIME*`|`PKEY_USAGE_PERIOD_st` 的成员，承载 `ASN1_GENERALIZEDTIME*`|3250|

### [`otherName_st`](../../../mars/openssl/include/openssl/x509v3.h#L113) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `otherName_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type_id`](../../../mars/openssl/include/openssl/x509v3.h#L114)|`ASN1_OBJECT*`|`otherName_st` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`value`](../../../mars/openssl/include/openssl/x509v3.h#L115)|`ASN1_TYPE*`|`otherName_st` 的成员，承载 `ASN1_TYPE*`|3250|

### [`EDIPartyName_st`](../../../mars/openssl/include/openssl/x509v3.h#L118) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `EDIPartyName_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nameAssigner`](../../../mars/openssl/include/openssl/x509v3.h#L119)|`ASN1_STRING*`|`EDIPartyName_st` 的成员，承载 `ASN1_STRING*`|3250|
|[`partyName`](../../../mars/openssl/include/openssl/x509v3.h#L120)|`ASN1_STRING*`|`EDIPartyName_st` 的成员，承载 `ASN1_STRING*`|3250|

### [`GENERAL_NAME_st`](../../../mars/openssl/include/openssl/x509v3.h#L123) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `GENERAL_NAME_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/x509v3.h#L133)|`int`|类型|3250|
|[`d`](../../../mars/openssl/include/openssl/x509v3.h#L152)|`union { char *ptr; OTHERNAME *otherName; /* otherName */ ASN1_IA5STRING *rfc822Name; ASN1_IA5ST`|`GENERAL_NAME_st` 的成员，承载 `union { char *ptr; OTHERNAME *otherName; /* otherName */ ASN1_IA5STRING *rfc822Name; ASN1_IA5ST`|3250|

### [`GENERAL_NAME_st.匿名@134`](../../../mars/openssl/include/openssl/x509v3.h#L134) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `GENERAL_NAME_st.匿名@134`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/openssl/include/openssl/x509v3.h#L135)|`char*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `char*`|3250|
|[`otherName`](../../../mars/openssl/include/openssl/x509v3.h#L136)|`OTHERNAME*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `OTHERNAME*`|3250|
|[`rfc822Name`](../../../mars/openssl/include/openssl/x509v3.h#L137)|`ASN1_IA5STRING*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_IA5STRING*`|3250|
|[`dNSName`](../../../mars/openssl/include/openssl/x509v3.h#L138)|`ASN1_IA5STRING*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_IA5STRING*`|3250|
|[`x400Address`](../../../mars/openssl/include/openssl/x509v3.h#L139)|`ASN1_TYPE*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_TYPE*`|3250|
|[`directoryName`](../../../mars/openssl/include/openssl/x509v3.h#L140)|`X509_NAME*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `X509_NAME*`|3250|
|[`ediPartyName`](../../../mars/openssl/include/openssl/x509v3.h#L141)|`EDIPARTYNAME*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `EDIPARTYNAME*`|3250|
|[`uniformResourceIdentifier`](../../../mars/openssl/include/openssl/x509v3.h#L142)|`ASN1_IA5STRING*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_IA5STRING*`|3250|
|[`iPAddress`](../../../mars/openssl/include/openssl/x509v3.h#L143)|`ASN1_OCTET_STRING*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_OCTET_STRING*`|3250|
|[`registeredID`](../../../mars/openssl/include/openssl/x509v3.h#L144)|`ASN1_OBJECT*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`ip`](../../../mars/openssl/include/openssl/x509v3.h#L146)|`ASN1_OCTET_STRING*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_OCTET_STRING*`|3250|
|[`dirn`](../../../mars/openssl/include/openssl/x509v3.h#L147)|`X509_NAME*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `X509_NAME*`|3250|
|[`ia5`](../../../mars/openssl/include/openssl/x509v3.h#L148)|`ASN1_IA5STRING*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_IA5STRING*`|3250|
|[`rid`](../../../mars/openssl/include/openssl/x509v3.h#L150)|`ASN1_OBJECT*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`other`](../../../mars/openssl/include/openssl/x509v3.h#L151)|`ASN1_TYPE*`|`GENERAL_NAME_st.匿名@134` 的成员，承载 `ASN1_TYPE*`|3250|

### [`ACCESS_DESCRIPTION_st`](../../../mars/openssl/include/openssl/x509v3.h#L155) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ACCESS_DESCRIPTION_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`method`](../../../mars/openssl/include/openssl/x509v3.h#L156)|`ASN1_OBJECT*`|`ACCESS_DESCRIPTION_st` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`location`](../../../mars/openssl/include/openssl/x509v3.h#L157)|`GENERAL_NAME*`|`ACCESS_DESCRIPTION_st` 的成员，承载 `GENERAL_NAME*`|3250|

### [`DIST_POINT_NAME_st`](../../../mars/openssl/include/openssl/x509v3.h#L172) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `DIST_POINT_NAME_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/x509v3.h#L173)|`int`|类型|3250|
|[`name`](../../../mars/openssl/include/openssl/x509v3.h#L177)|`union { GENERAL_NAMES *fullname; STACK_OF(X509_NAME_ENTRY) *relativename; }`|名称|3250|
|[`dpname`](../../../mars/openssl/include/openssl/x509v3.h#L179)|`X509_NAME*`|`DIST_POINT_NAME_st` 的成员，承载 `X509_NAME*`|3250|

### [`DIST_POINT_NAME_st.匿名@174`](../../../mars/openssl/include/openssl/x509v3.h#L174) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `DIST_POINT_NAME_st.匿名@174`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fullname`](../../../mars/openssl/include/openssl/x509v3.h#L175)|`GENERAL_NAMES*`|`DIST_POINT_NAME_st.匿名@174` 的成员，承载 `GENERAL_NAMES*`|3250|
|[`relativename`](../../../mars/openssl/include/openssl/x509v3.h#L176)|`STACK_OF*`|`DIST_POINT_NAME_st.匿名@174` 的成员，承载 `STACK_OF*`|3250|

### [`DIST_POINT_st`](../../../mars/openssl/include/openssl/x509v3.h#L196) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `DIST_POINT_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`distpoint`](../../../mars/openssl/include/openssl/x509v3.h#L197)|`DIST_POINT_NAME*`|`DIST_POINT_st` 的成员，承载 `DIST_POINT_NAME*`|3250|
|[`reasons`](../../../mars/openssl/include/openssl/x509v3.h#L198)|`ASN1_BIT_STRING*`|`DIST_POINT_st` 的成员，承载 `ASN1_BIT_STRING*`|3250|
|[`CRLissuer`](../../../mars/openssl/include/openssl/x509v3.h#L199)|`GENERAL_NAMES*`|`DIST_POINT_st` 的成员，承载 `GENERAL_NAMES*`|3250|
|[`dp_reasons`](../../../mars/openssl/include/openssl/x509v3.h#L200)|`int`|`DIST_POINT_st` 的成员，承载 `int`|3250|

### [`AUTHORITY_KEYID_st`](../../../mars/openssl/include/openssl/x509v3.h#L207) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `AUTHORITY_KEYID_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`keyid`](../../../mars/openssl/include/openssl/x509v3.h#L208)|`ASN1_OCTET_STRING*`|`AUTHORITY_KEYID_st` 的成员，承载 `ASN1_OCTET_STRING*`|3250|
|[`issuer`](../../../mars/openssl/include/openssl/x509v3.h#L209)|`GENERAL_NAMES*`|`AUTHORITY_KEYID_st` 的成员，承载 `GENERAL_NAMES*`|3250|
|[`serial`](../../../mars/openssl/include/openssl/x509v3.h#L210)|`ASN1_INTEGER*`|`AUTHORITY_KEYID_st` 的成员，承载 `ASN1_INTEGER*`|3250|

### [`SXNET_ID_st`](../../../mars/openssl/include/openssl/x509v3.h#L215) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SXNET_ID_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`zone`](../../../mars/openssl/include/openssl/x509v3.h#L216)|`ASN1_INTEGER*`|`SXNET_ID_st` 的成员，承载 `ASN1_INTEGER*`|3250|
|[`user`](../../../mars/openssl/include/openssl/x509v3.h#L217)|`ASN1_OCTET_STRING*`|`SXNET_ID_st` 的成员，承载 `ASN1_OCTET_STRING*`|3250|

### [`SXNET_st`](../../../mars/openssl/include/openssl/x509v3.h#L222) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `SXNET_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`version`](../../../mars/openssl/include/openssl/x509v3.h#L223)|`ASN1_INTEGER*`|`SXNET_st` 的成员，承载 `ASN1_INTEGER*`|3250|
|[`ids`](../../../mars/openssl/include/openssl/x509v3.h#L224)|`STACK_OF*`|`SXNET_st` 的成员，承载 `STACK_OF*`|3250|

### [`NOTICEREF_st`](../../../mars/openssl/include/openssl/x509v3.h#L227) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `NOTICEREF_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`organization`](../../../mars/openssl/include/openssl/x509v3.h#L228)|`ASN1_STRING*`|`NOTICEREF_st` 的成员，承载 `ASN1_STRING*`|3250|
|[`noticenos`](../../../mars/openssl/include/openssl/x509v3.h#L229)|`STACK_OF*`|`NOTICEREF_st` 的成员，承载 `STACK_OF*`|3250|

### [`USERNOTICE_st`](../../../mars/openssl/include/openssl/x509v3.h#L232) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `USERNOTICE_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`noticeref`](../../../mars/openssl/include/openssl/x509v3.h#L233)|`NOTICEREF*`|`USERNOTICE_st` 的成员，承载 `NOTICEREF*`|3250|
|[`exptext`](../../../mars/openssl/include/openssl/x509v3.h#L234)|`ASN1_STRING*`|`USERNOTICE_st` 的成员，承载 `ASN1_STRING*`|3250|

### [`POLICYQUALINFO_st`](../../../mars/openssl/include/openssl/x509v3.h#L237) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `POLICYQUALINFO_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pqualid`](../../../mars/openssl/include/openssl/x509v3.h#L238)|`ASN1_OBJECT*`|`POLICYQUALINFO_st` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`d`](../../../mars/openssl/include/openssl/x509v3.h#L243)|`union { ASN1_IA5STRING *cpsuri; USERNOTICE *usernotice; ASN1_TYPE *other; }`|`POLICYQUALINFO_st` 的成员，承载 `union { ASN1_IA5STRING *cpsuri; USERNOTICE *usernotice; ASN1_TYPE *other; }`|3250|

### [`POLICYQUALINFO_st.匿名@239`](../../../mars/openssl/include/openssl/x509v3.h#L239) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `POLICYQUALINFO_st.匿名@239`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cpsuri`](../../../mars/openssl/include/openssl/x509v3.h#L240)|`ASN1_IA5STRING*`|`POLICYQUALINFO_st.匿名@239` 的成员，承载 `ASN1_IA5STRING*`|3250|
|[`usernotice`](../../../mars/openssl/include/openssl/x509v3.h#L241)|`USERNOTICE*`|`POLICYQUALINFO_st.匿名@239` 的成员，承载 `USERNOTICE*`|3250|
|[`other`](../../../mars/openssl/include/openssl/x509v3.h#L242)|`ASN1_TYPE*`|`POLICYQUALINFO_st.匿名@239` 的成员，承载 `ASN1_TYPE*`|3250|

### [`POLICYINFO_st`](../../../mars/openssl/include/openssl/x509v3.h#L248) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `POLICYINFO_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`policyid`](../../../mars/openssl/include/openssl/x509v3.h#L249)|`ASN1_OBJECT*`|`POLICYINFO_st` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`qualifiers`](../../../mars/openssl/include/openssl/x509v3.h#L250)|`STACK_OF*`|`POLICYINFO_st` 的成员，承载 `STACK_OF*`|3250|

### [`POLICY_MAPPING_st`](../../../mars/openssl/include/openssl/x509v3.h#L257) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `POLICY_MAPPING_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`issuerDomainPolicy`](../../../mars/openssl/include/openssl/x509v3.h#L258)|`ASN1_OBJECT*`|`POLICY_MAPPING_st` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`subjectDomainPolicy`](../../../mars/openssl/include/openssl/x509v3.h#L259)|`ASN1_OBJECT*`|`POLICY_MAPPING_st` 的成员，承载 `ASN1_OBJECT*`|3250|

### [`GENERAL_SUBTREE_st`](../../../mars/openssl/include/openssl/x509v3.h#L266) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `GENERAL_SUBTREE_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base`](../../../mars/openssl/include/openssl/x509v3.h#L267)|`GENERAL_NAME*`|`GENERAL_SUBTREE_st` 的成员，承载 `GENERAL_NAME*`|3250|
|[`minimum`](../../../mars/openssl/include/openssl/x509v3.h#L268)|`ASN1_INTEGER*`|`GENERAL_SUBTREE_st` 的成员，承载 `ASN1_INTEGER*`|3250|
|[`maximum`](../../../mars/openssl/include/openssl/x509v3.h#L269)|`ASN1_INTEGER*`|`GENERAL_SUBTREE_st` 的成员，承载 `ASN1_INTEGER*`|3250|

### [`NAME_CONSTRAINTS_st`](../../../mars/openssl/include/openssl/x509v3.h#L274) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `NAME_CONSTRAINTS_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`permittedSubtrees`](../../../mars/openssl/include/openssl/x509v3.h#L275)|`STACK_OF*`|`NAME_CONSTRAINTS_st` 的成员，承载 `STACK_OF*`|3250|
|[`excludedSubtrees`](../../../mars/openssl/include/openssl/x509v3.h#L276)|`STACK_OF*`|`NAME_CONSTRAINTS_st` 的成员，承载 `STACK_OF*`|3250|

### [`POLICY_CONSTRAINTS_st`](../../../mars/openssl/include/openssl/x509v3.h#L279) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `POLICY_CONSTRAINTS_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`requireExplicitPolicy`](../../../mars/openssl/include/openssl/x509v3.h#L280)|`ASN1_INTEGER*`|`POLICY_CONSTRAINTS_st` 的成员，承载 `ASN1_INTEGER*`|3250|
|[`inhibitPolicyMapping`](../../../mars/openssl/include/openssl/x509v3.h#L281)|`ASN1_INTEGER*`|`POLICY_CONSTRAINTS_st` 的成员，承载 `ASN1_INTEGER*`|3250|

### [`PROXY_POLICY_st`](../../../mars/openssl/include/openssl/x509v3.h#L285) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `PROXY_POLICY_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`policyLanguage`](../../../mars/openssl/include/openssl/x509v3.h#L286)|`ASN1_OBJECT*`|`PROXY_POLICY_st` 的成员，承载 `ASN1_OBJECT*`|3250|
|[`policy`](../../../mars/openssl/include/openssl/x509v3.h#L287)|`ASN1_OCTET_STRING*`|`PROXY_POLICY_st` 的成员，承载 `ASN1_OCTET_STRING*`|3250|

### [`PROXY_CERT_INFO_EXTENSION_st`](../../../mars/openssl/include/openssl/x509v3.h#L290) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `PROXY_CERT_INFO_EXTENSION_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pcPathLengthConstraint`](../../../mars/openssl/include/openssl/x509v3.h#L291)|`ASN1_INTEGER*`|`PROXY_CERT_INFO_EXTENSION_st` 的成员，承载 `ASN1_INTEGER*`|3250|
|[`proxyPolicy`](../../../mars/openssl/include/openssl/x509v3.h#L292)|`PROXY_POLICY*`|`PROXY_CERT_INFO_EXTENSION_st` 的成员，承载 `PROXY_POLICY*`|3250|

### [`ISSUING_DIST_POINT_st`](../../../mars/openssl/include/openssl/x509v3.h#L298) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ISSUING_DIST_POINT_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`distpoint`](../../../mars/openssl/include/openssl/x509v3.h#L299)|`DIST_POINT_NAME*`|`ISSUING_DIST_POINT_st` 的成员，承载 `DIST_POINT_NAME*`|3250|
|[`onlyuser`](../../../mars/openssl/include/openssl/x509v3.h#L300)|`int`|`ISSUING_DIST_POINT_st` 的成员，承载 `int`|3250|
|[`onlyCA`](../../../mars/openssl/include/openssl/x509v3.h#L301)|`int`|`ISSUING_DIST_POINT_st` 的成员，承载 `int`|3250|
|[`onlysomereasons`](../../../mars/openssl/include/openssl/x509v3.h#L302)|`ASN1_BIT_STRING*`|`ISSUING_DIST_POINT_st` 的成员，承载 `ASN1_BIT_STRING*`|3250|
|[`indirectCRL`](../../../mars/openssl/include/openssl/x509v3.h#L303)|`int`|`ISSUING_DIST_POINT_st` 的成员，承载 `int`|3250|
|[`onlyattr`](../../../mars/openssl/include/openssl/x509v3.h#L304)|`int`|`ISSUING_DIST_POINT_st` 的成员，承载 `int`|3250|

### [`x509_purpose_st`](../../../mars/openssl/include/openssl/x509v3.h#L403) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `x509_purpose_st`；代表操作：`(*check_purpose)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`purpose`](../../../mars/openssl/include/openssl/x509v3.h#L404)|`int`|`x509_purpose_st` 的成员，承载 `int`|3250|
|[`trust`](../../../mars/openssl/include/openssl/x509v3.h#L405)|`int`|`x509_purpose_st` 的成员，承载 `int`|3250|
|[`flags`](../../../mars/openssl/include/openssl/x509v3.h#L406)|`int`|`x509_purpose_st` 的成员，承载 `int`|3250|
|[`name`](../../../mars/openssl/include/openssl/x509v3.h#L408)|`char*`|名称|3250|
|[`sname`](../../../mars/openssl/include/openssl/x509v3.h#L409)|`char*`|`x509_purpose_st` 的成员，承载 `char*`|3250|
|[`usr_data`](../../../mars/openssl/include/openssl/x509v3.h#L410)|`void*`|`x509_purpose_st` 的成员，承载 `void*`|3250|

### [`ASRange_st`](../../../mars/openssl/include/openssl/x509v3.h#L725) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASRange_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`min`](../../../mars/openssl/include/openssl/x509v3.h#L726)|`ASN1_INTEGER*`|`ASRange_st` 的成员，承载 `ASN1_INTEGER*`|3250|
|[`max`](../../../mars/openssl/include/openssl/x509v3.h#L726)|`ASN1_INTEGER*`|`ASRange_st` 的成员，承载 `ASN1_INTEGER*`|3250|

### [`ASIdOrRange_st`](../../../mars/openssl/include/openssl/x509v3.h#L732) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASIdOrRange_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/x509v3.h#L733)|`int`|类型|3250|
|[`u`](../../../mars/openssl/include/openssl/x509v3.h#L737)|`union { ASN1_INTEGER *id; ASRange *range; }`|`ASIdOrRange_st` 的成员，承载 `union { ASN1_INTEGER *id; ASRange *range; }`|3250|

### [`ASIdOrRange_st.匿名@734`](../../../mars/openssl/include/openssl/x509v3.h#L734) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `ASIdOrRange_st.匿名@734`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`id`](../../../mars/openssl/include/openssl/x509v3.h#L735)|`ASN1_INTEGER*`|标识|3250|
|[`range`](../../../mars/openssl/include/openssl/x509v3.h#L736)|`ASRange*`|`ASIdOrRange_st.匿名@734` 的成员，承载 `ASRange*`|3250|

### [`ASIdentifierChoice_st`](../../../mars/openssl/include/openssl/x509v3.h#L746) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASIdentifierChoice_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/x509v3.h#L747)|`int`|类型|3250|
|[`u`](../../../mars/openssl/include/openssl/x509v3.h#L751)|`union { ASN1_NULL *inherit; ASIdOrRanges *asIdsOrRanges; }`|`ASIdentifierChoice_st` 的成员，承载 `union { ASN1_NULL *inherit; ASIdOrRanges *asIdsOrRanges; }`|3250|

### [`ASIdentifierChoice_st.匿名@748`](../../../mars/openssl/include/openssl/x509v3.h#L748) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `ASIdentifierChoice_st.匿名@748`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inherit`](../../../mars/openssl/include/openssl/x509v3.h#L749)|`ASN1_NULL*`|`ASIdentifierChoice_st.匿名@748` 的成员，承载 `ASN1_NULL*`|3250|
|[`asIdsOrRanges`](../../../mars/openssl/include/openssl/x509v3.h#L750)|`ASIdOrRanges*`|`ASIdentifierChoice_st.匿名@748` 的成员，承载 `ASIdOrRanges*`|3250|

### [`ASIdentifiers_st`](../../../mars/openssl/include/openssl/x509v3.h#L754) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `ASIdentifiers_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`asnum`](../../../mars/openssl/include/openssl/x509v3.h#L755)|`ASIdentifierChoice*`|`ASIdentifiers_st` 的成员，承载 `ASIdentifierChoice*`|3250|
|[`rdi`](../../../mars/openssl/include/openssl/x509v3.h#L755)|`ASIdentifierChoice*`|`ASIdentifiers_st` 的成员，承载 `ASIdentifierChoice*`|3250|

### [`IPAddressRange_st`](../../../mars/openssl/include/openssl/x509v3.h#L763) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `IPAddressRange_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`min`](../../../mars/openssl/include/openssl/x509v3.h#L764)|`ASN1_BIT_STRING*`|`IPAddressRange_st` 的成员，承载 `ASN1_BIT_STRING*`|3250|
|[`max`](../../../mars/openssl/include/openssl/x509v3.h#L764)|`ASN1_BIT_STRING*`|`IPAddressRange_st` 的成员，承载 `ASN1_BIT_STRING*`|3250|

### [`IPAddressOrRange_st`](../../../mars/openssl/include/openssl/x509v3.h#L770) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `IPAddressOrRange_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/x509v3.h#L771)|`int`|类型|3250|
|[`u`](../../../mars/openssl/include/openssl/x509v3.h#L775)|`union { ASN1_BIT_STRING *addressPrefix; IPAddressRange *addressRange; }`|`IPAddressOrRange_st` 的成员，承载 `union { ASN1_BIT_STRING *addressPrefix; IPAddressRange *addressRange; }`|3250|

### [`IPAddressOrRange_st.匿名@772`](../../../mars/openssl/include/openssl/x509v3.h#L772) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `IPAddressOrRange_st.匿名@772`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`addressPrefix`](../../../mars/openssl/include/openssl/x509v3.h#L773)|`ASN1_BIT_STRING*`|`IPAddressOrRange_st.匿名@772` 的成员，承载 `ASN1_BIT_STRING*`|3250|
|[`addressRange`](../../../mars/openssl/include/openssl/x509v3.h#L774)|`IPAddressRange*`|`IPAddressOrRange_st.匿名@772` 的成员，承载 `IPAddressRange*`|3250|

### [`IPAddressChoice_st`](../../../mars/openssl/include/openssl/x509v3.h#L784) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `IPAddressChoice_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`type`](../../../mars/openssl/include/openssl/x509v3.h#L785)|`int`|类型|3250|
|[`u`](../../../mars/openssl/include/openssl/x509v3.h#L789)|`union { ASN1_NULL *inherit; IPAddressOrRanges *addressesOrRanges; }`|`IPAddressChoice_st` 的成员，承载 `union { ASN1_NULL *inherit; IPAddressOrRanges *addressesOrRanges; }`|3250|

### [`IPAddressChoice_st.匿名@786`](../../../mars/openssl/include/openssl/x509v3.h#L786) · union_specifier

加密接口与平台预编译包 / 公开头文件 · `IPAddressChoice_st.匿名@786`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`inherit`](../../../mars/openssl/include/openssl/x509v3.h#L787)|`ASN1_NULL*`|`IPAddressChoice_st.匿名@786` 的成员，承载 `ASN1_NULL*`|3250|
|[`addressesOrRanges`](../../../mars/openssl/include/openssl/x509v3.h#L788)|`IPAddressOrRanges*`|`IPAddressChoice_st.匿名@786` 的成员，承载 `IPAddressOrRanges*`|3250|

### [`IPAddressFamily_st`](../../../mars/openssl/include/openssl/x509v3.h#L792) · struct_specifier

加密接口与平台预编译包 / 公开头文件 · `IPAddressFamily_st`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`addressFamily`](../../../mars/openssl/include/openssl/x509v3.h#L793)|`ASN1_OCTET_STRING*`|`IPAddressFamily_st` 的成员，承载 `ASN1_OCTET_STRING*`|3250|
|[`ipAddressChoice`](../../../mars/openssl/include/openssl/x509v3.h#L794)|`IPAddressChoice*`|`IPAddressFamily_st` 的成员，承载 `IPAddressChoice*`|3250|

## 3262 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`vector`。

### [`CodedInputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L25) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `CodedInputData`；代表操作：`CodedInputData`、`~CodedInputData`、`isAtEnd`、`checkLastTagWas`、`readTag`、`readBool`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L26)|`uint8_t*`|`CodedInputData` 的成员，承载 `uint8_t*`|3262|
|[`bufferSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L27)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`bufferSizeAfterLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L28)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`bufferPos`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L29)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`lastTag`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L30)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`currentLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L33)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`recursionDepth`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L36)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`recursionLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L37)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`sizeLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L40)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3262|
|[`readString`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L65)|`NSString*`|`CodedInputData` 的成员，承载 `NSString*`|3262|
|[`readData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L66)|`NSData*`|`CodedInputData` 的成员，承载 `NSData*`|3262|
|[`m_fieldStack`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedInputData.h#L102)|`std::vector<int32_t>*`|`CodedInputData` 的成员，承载 `std::vector<int32_t>*`|3262|

## 3263 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`。

### [`CodedOutputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h#L24) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `CodedOutputData`；代表操作：`checkNoSpaceLeft`、`CodedOutputData`、`spaceLeft`、`seek`、`writeRawByte`、`writeTag`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h#L25)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3263|
|[`bufferLength`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h#L26)|`size_t`|`CodedOutputData` 的成员，承载 `size_t`|3263|
|[`position`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h#L27)|`int32_t`|`CodedOutputData` 的成员，承载 `int32_t`|3263|
|[`curWritePointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/CodedOutputData.h#L38)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3263|

## 3265 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h)

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers。上游：—。下游：`3264`。

### [`匿名@14`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L14) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `匿名@14`；代表操作：—。

### [`匿名@15`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L15) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `匿名@15`；代表操作：—。

### [`WXPBGeneratedMessage`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L17) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `WXPBGeneratedMessage`；代表操作：`setBaseRequest`、`baseResponse`、`continueFlag`。

## 3266 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers。上游：`3270`。下游：`Foundation/Foundation.h`、`3264`、`3271`。

### [`PBFieldInfo`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L51) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `PBFieldInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_fieldNumber`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L52)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3266|
|[`_fieldLabel`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L53)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3266|
|[`_fieldType`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L54)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3266|
|[`_isPacked`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L55)|`BOOL`|`PBFieldInfo` 的成员，承载 `BOOL`|3266|
|[`_enumInitValue`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L56)|`int`|`PBFieldInfo` 的成员，承载 `int`|3266|
|[`_fieldName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L57)|`char*`|`PBFieldInfo` 的成员，承载 `char*`|3266|

### [`PBFieldInfo.匿名@58`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L58) · union_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `PBFieldInfo.匿名@58`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_messageClassName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L59)|`char*`|`PBFieldInfo.匿名@58` 的成员，承载 `char*`|3266|
|[`Class`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L60)|`__unsafe_unretained`|`PBFieldInfo.匿名@58` 的成员，承载 `__unsafe_unretained`|3266|
|[`_isEnumValidFunc`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/GeneratedMessage.h#L61)|`IsEnumValidFunc`|`PBFieldInfo.匿名@58` 的成员，承载 `IsEnumValidFunc`|3266|

## 3269 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`3267`。

### [`ProtobufLiteAdapterDelegate`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h#L12) · protocol_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `ProtobufLiteAdapterDelegate`；代表操作：`ShouldLog`、`LogWithinCommon`。

### [`ProtobufLiteAdapter`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h#L22) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.framework / Headers · `ProtobufLiteAdapter`；代表操作：`SetupWithDelegate`。

## 3276 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`vector`。

### [`KeyValueHolder`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L24) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `KeyValueHolder`；代表操作：`KeyValueHolder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`computedKVSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L25)|`uint16_t`|`KeyValueHolder` 的成员，承载 `uint16_t`|3276|
|[`keySize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L26)|`uint16_t`|`KeyValueHolder` 的成员，承载 `uint16_t`|3276|
|[`valueSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L27)|`uint32_t`|`KeyValueHolder` 的成员，承载 `uint32_t`|3276|
|[`offset`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L28)|`uint32_t`|`KeyValueHolder` 的成员，承载 `uint32_t`|3276|
|[`toNSData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L33)|`NSData*`|`KeyValueHolder` 的成员，承载 `NSData*`|3276|

### [`CodedInputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L40) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `CodedInputData`；代表操作：`CodedInputData`、`~CodedInputData`、`isAtEnd`、`checkLastTagWas`、`readTag`、`readBool`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L41)|`uint8_t*`|`CodedInputData` 的成员，承载 `uint8_t*`|3276|
|[`bufferSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L42)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`bufferSizeAfterLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L43)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`bufferPos`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L44)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`lastTag`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L45)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`currentLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L48)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`recursionDepth`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L51)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`recursionLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L52)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`sizeLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L55)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3276|
|[`readString`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L80)|`NSString*`|`CodedInputData` 的成员，承载 `NSString*`|3276|
|[`readData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L81)|`NSData*`|`CodedInputData` 的成员，承载 `NSData*`|3276|
|[`readString`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L83)|`NSString*`|`CodedInputData` 的成员，承载 `NSString*`|3276|
|[`m_fieldStack`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedInputData.h#L120)|`std::vector<int32_t>*`|`CodedInputData` 的成员，承载 `std::vector<int32_t>*`|3276|

## 3277 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`。

### [`SmallBuffer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L25) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `SmallBuffer`；代表操作：`SmallBuffer`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L26)|`uint8_t`|长度|3277|
|[`buffer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L27)|`uint8_t`|缓冲区|3277|

### [`NormalBufferWrap`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L35) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `NormalBufferWrap`；代表操作：`NormalBufferWrap`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L36)|`size_t`|长度|3277|
|[`ptr`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L37)|`void*`|`NormalBufferWrap` 的成员，承载 `void*`|3277|

### [`CodedOutputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L46) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `CodedOutputData`；代表操作：`checkNoSpaceLeft`、`CodedOutputData`、`spaceLeft`、`seek`、`writeRawByte`、`writeTag`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L47)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3277|
|[`bufferLength`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L48)|`size_t`|`CodedOutputData` 的成员，承载 `size_t`|3277|
|[`position`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L49)|`int32_t`|`CodedOutputData` 的成员，承载 `int32_t`|3277|
|[`curWritePointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/CodedOutputData.h#L62)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3277|

## 3279 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h)

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers。上游：—。下游：`3278`。

### [`匿名@14`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L14) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `匿名@14`；代表操作：—。

### [`匿名@15`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L15) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `匿名@15`；代表操作：—。

### [`WXPBGeneratedMessage`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L17) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `WXPBGeneratedMessage`；代表操作：`hadIncloudeUnKnownField`、`setBaseRequest`、`baseResponse`、`continueFlag`。

## 3280 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers。上游：`3284`。下游：`Foundation/Foundation.h`、`3278`、`3285`。

### [`PBFieldInfo`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L51) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `PBFieldInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_fieldNumber`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L52)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3280|
|[`_fieldLabel`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L53)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3280|
|[`_fieldType`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L54)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3280|
|[`_isPacked`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L55)|`BOOL`|`PBFieldInfo` 的成员，承载 `BOOL`|3280|
|[`_enumInitValue`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L56)|`int`|`PBFieldInfo` 的成员，承载 `int`|3280|
|[`_fieldName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L57)|`char*`|`PBFieldInfo` 的成员，承载 `char*`|3280|

### [`PBFieldInfo.匿名@58`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L58) · union_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `PBFieldInfo.匿名@58`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_messageClassName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L59)|`char*`|`PBFieldInfo.匿名@58` 的成员，承载 `char*`|3280|
|[`Class`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L60)|`__unsafe_unretained`|`PBFieldInfo.匿名@58` 的成员，承载 `__unsafe_unretained`|3280|
|[`_isEnumValidFunc`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/GeneratedMessage.h#L61)|`IsEnumValidFunc`|`PBFieldInfo.匿名@58` 的成员，承载 `IsEnumValidFunc`|3280|

## 3283 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`3281`。

### [`ProtobufLiteAdapterDelegate`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h#L12) · protocol_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `ProtobufLiteAdapterDelegate`；代表操作：`ShouldLog`、`LogWithinCommon`。

### [`ProtobufLiteAdapter`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-arm64/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h#L22) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-arm64 / ProtobufLite.framework / Headers · `ProtobufLiteAdapter`；代表操作：`SetupWithDelegate`。

## 3291 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`vector`。

### [`KeyValueHolder`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L24) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `KeyValueHolder`；代表操作：`KeyValueHolder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`computedKVSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L25)|`uint16_t`|`KeyValueHolder` 的成员，承载 `uint16_t`|3291|
|[`keySize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L26)|`uint16_t`|`KeyValueHolder` 的成员，承载 `uint16_t`|3291|
|[`valueSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L27)|`uint32_t`|`KeyValueHolder` 的成员，承载 `uint32_t`|3291|
|[`offset`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L28)|`uint32_t`|`KeyValueHolder` 的成员，承载 `uint32_t`|3291|
|[`toNSData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L33)|`NSData*`|`KeyValueHolder` 的成员，承载 `NSData*`|3291|

### [`CodedInputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L40) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `CodedInputData`；代表操作：`CodedInputData`、`~CodedInputData`、`isAtEnd`、`checkLastTagWas`、`readTag`、`readBool`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L41)|`uint8_t*`|`CodedInputData` 的成员，承载 `uint8_t*`|3291|
|[`bufferSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L42)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`bufferSizeAfterLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L43)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`bufferPos`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L44)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`lastTag`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L45)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`currentLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L48)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`recursionDepth`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L51)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`recursionLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L52)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`sizeLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L55)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3291|
|[`readString`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L80)|`NSString*`|`CodedInputData` 的成员，承载 `NSString*`|3291|
|[`readData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L81)|`NSData*`|`CodedInputData` 的成员，承载 `NSData*`|3291|
|[`readString`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L83)|`NSString*`|`CodedInputData` 的成员，承载 `NSString*`|3291|
|[`m_fieldStack`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedInputData.h#L120)|`std::vector<int32_t>*`|`CodedInputData` 的成员，承载 `std::vector<int32_t>*`|3291|

## 3292 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`。

### [`SmallBuffer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L25) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `SmallBuffer`；代表操作：`SmallBuffer`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L26)|`uint8_t`|长度|3292|
|[`buffer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L27)|`uint8_t`|缓冲区|3292|

### [`NormalBufferWrap`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L35) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `NormalBufferWrap`；代表操作：`NormalBufferWrap`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L36)|`size_t`|长度|3292|
|[`ptr`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L37)|`void*`|`NormalBufferWrap` 的成员，承载 `void*`|3292|

### [`CodedOutputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L46) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `CodedOutputData`；代表操作：`checkNoSpaceLeft`、`CodedOutputData`、`spaceLeft`、`seek`、`writeRawByte`、`writeTag`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L47)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3292|
|[`bufferLength`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L48)|`size_t`|`CodedOutputData` 的成员，承载 `size_t`|3292|
|[`position`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L49)|`int32_t`|`CodedOutputData` 的成员，承载 `int32_t`|3292|
|[`curWritePointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/CodedOutputData.h#L62)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3292|

## 3294 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage%2BWeChat.h)

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers。上游：—。下游：`3293`。

### [`匿名@14`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage%2BWeChat.h#L14) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `匿名@14`；代表操作：—。

### [`匿名@15`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage%2BWeChat.h#L15) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `匿名@15`；代表操作：—。

### [`WXPBGeneratedMessage`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage%2BWeChat.h#L17) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `WXPBGeneratedMessage`；代表操作：`hadIncloudeUnKnownField`、`setBaseRequest`、`baseResponse`、`continueFlag`。

## 3295 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers。上游：`3299`。下游：`Foundation/Foundation.h`、`3293`、`3300`。

### [`PBFieldInfo`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L51) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `PBFieldInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_fieldNumber`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L52)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3295|
|[`_fieldLabel`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L53)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3295|
|[`_fieldType`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L54)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3295|
|[`_isPacked`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L55)|`BOOL`|`PBFieldInfo` 的成员，承载 `BOOL`|3295|
|[`_enumInitValue`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L56)|`int`|`PBFieldInfo` 的成员，承载 `int`|3295|
|[`_fieldName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L57)|`char*`|`PBFieldInfo` 的成员，承载 `char*`|3295|

### [`PBFieldInfo.匿名@58`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L58) · union_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `PBFieldInfo.匿名@58`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_messageClassName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L59)|`char*`|`PBFieldInfo.匿名@58` 的成员，承载 `char*`|3295|
|[`Class`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L60)|`__unsafe_unretained`|`PBFieldInfo.匿名@58` 的成员，承载 `__unsafe_unretained`|3295|
|[`_isEnumValidFunc`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/GeneratedMessage.h#L61)|`IsEnumValidFunc`|`PBFieldInfo.匿名@58` 的成员，承载 `IsEnumValidFunc`|3295|

## 3298 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtobufLiteAdapter.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers。上游：—。下游：`Foundation/Foundation.h`、`3296`。

### [`ProtobufLiteAdapterDelegate`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtobufLiteAdapter.h#L12) · protocol_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `ProtobufLiteAdapterDelegate`；代表操作：`ShouldLog`、`LogWithinCommon`。

### [`ProtobufLiteAdapter`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-maccatalyst/ProtobufLite.framework/Versions/A/Headers/ProtobufLiteAdapter.h#L22) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-maccatalyst / ProtobufLite.framework / Versions / A / Headers · `ProtobufLiteAdapter`；代表操作：`SetupWithDelegate`。

## 3304 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`vector`。

### [`KeyValueHolder`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L24) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `KeyValueHolder`；代表操作：`KeyValueHolder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`computedKVSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L25)|`uint16_t`|`KeyValueHolder` 的成员，承载 `uint16_t`|3304|
|[`keySize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L26)|`uint16_t`|`KeyValueHolder` 的成员，承载 `uint16_t`|3304|
|[`valueSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L27)|`uint32_t`|`KeyValueHolder` 的成员，承载 `uint32_t`|3304|
|[`offset`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L28)|`uint32_t`|`KeyValueHolder` 的成员，承载 `uint32_t`|3304|
|[`toNSData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L33)|`NSData*`|`KeyValueHolder` 的成员，承载 `NSData*`|3304|

### [`CodedInputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L40) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `CodedInputData`；代表操作：`CodedInputData`、`~CodedInputData`、`isAtEnd`、`checkLastTagWas`、`readTag`、`readBool`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L41)|`uint8_t*`|`CodedInputData` 的成员，承载 `uint8_t*`|3304|
|[`bufferSize`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L42)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`bufferSizeAfterLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L43)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`bufferPos`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L44)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`lastTag`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L45)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`currentLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L48)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`recursionDepth`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L51)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`recursionLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L52)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`sizeLimit`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L55)|`int32_t`|`CodedInputData` 的成员，承载 `int32_t`|3304|
|[`readString`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L80)|`NSString*`|`CodedInputData` 的成员，承载 `NSString*`|3304|
|[`readData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L81)|`NSData*`|`CodedInputData` 的成员，承载 `NSData*`|3304|
|[`readString`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L83)|`NSString*`|`CodedInputData` 的成员，承载 `NSString*`|3304|
|[`m_fieldStack`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedInputData.h#L120)|`std::vector<int32_t>*`|`CodedInputData` 的成员，承载 `std::vector<int32_t>*`|3304|

## 3305 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`MacTypes.h`、`UIKit/UIKit.h`。

### [`SmallBuffer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L25) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `SmallBuffer`；代表操作：`SmallBuffer`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L26)|`uint8_t`|长度|3305|
|[`buffer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L27)|`uint8_t`|缓冲区|3305|

### [`NormalBufferWrap`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L35) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `NormalBufferWrap`；代表操作：`NormalBufferWrap`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L36)|`size_t`|长度|3305|
|[`ptr`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L37)|`void*`|`NormalBufferWrap` 的成员，承载 `void*`|3305|

### [`CodedOutputData`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L46) · class_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `CodedOutputData`；代表操作：`checkNoSpaceLeft`、`CodedOutputData`、`spaceLeft`、`seek`、`writeRawByte`、`writeTag`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bufferPointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L47)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3305|
|[`bufferLength`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L48)|`size_t`|`CodedOutputData` 的成员，承载 `size_t`|3305|
|[`position`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L49)|`int32_t`|`CodedOutputData` 的成员，承载 `int32_t`|3305|
|[`curWritePointer`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/CodedOutputData.h#L62)|`uint8_t*`|`CodedOutputData` 的成员，承载 `uint8_t*`|3305|

## 3307 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage+WeChat.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h)

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers。上游：—。下游：`3306`。

### [`匿名@14`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L14) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `匿名@14`；代表操作：—。

### [`匿名@15`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L15) · class_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `匿名@15`；代表操作：—。

### [`WXPBGeneratedMessage`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage%2BWeChat.h#L17) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `WXPBGeneratedMessage`；代表操作：`hadIncloudeUnKnownField`、`setBaseRequest`、`baseResponse`、`continueFlag`。

## 3308 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers。上游：`3312`。下游：`Foundation/Foundation.h`、`3306`、`3313`。

### [`PBFieldInfo`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L51) · struct_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `PBFieldInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_fieldNumber`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L52)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3308|
|[`_fieldLabel`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L53)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3308|
|[`_fieldType`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L54)|`Byte`|`PBFieldInfo` 的成员，承载 `Byte`|3308|
|[`_isPacked`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L55)|`BOOL`|`PBFieldInfo` 的成员，承载 `BOOL`|3308|
|[`_enumInitValue`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L56)|`int`|`PBFieldInfo` 的成员，承载 `int`|3308|
|[`_fieldName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L57)|`char*`|`PBFieldInfo` 的成员，承载 `char*`|3308|

### [`PBFieldInfo.匿名@58`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L58) · union_specifier

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `PBFieldInfo.匿名@58`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`_messageClassName`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L59)|`char*`|`PBFieldInfo.匿名@58` 的成员，承载 `char*`|3308|
|[`Class`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L60)|`__unsafe_unretained`|`PBFieldInfo.匿名@58` 的成员，承载 `__unsafe_unretained`|3308|
|[`_isEnumValidFunc`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/GeneratedMessage.h#L61)|`IsEnumValidFunc`|`PBFieldInfo.匿名@58` 的成员，承载 `IsEnumValidFunc`|3308|

## 3311 · [`mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h) †

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers。上游：—。下游：`Foundation/Foundation.h`、`3309`。

### [`ProtobufLiteAdapterDelegate`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h#L12) · protocol_declaration

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `ProtobufLiteAdapterDelegate`；代表操作：`ShouldLog`、`LogWithinCommon`。

### [`ProtobufLiteAdapter`](../../../mars/openssl/openssl_lib_iOS/ProtobufLite.xcframework/ios-x86_64-simulator/ProtobufLite.framework/Headers/ProtobufLiteAdapter.h#L22) · class_interface

加密接口与平台预编译包 / openssl_lib_iOS / ProtobufLite.xcframework / ios-x86_64-simulator / ProtobufLite.framework / Headers · `ProtobufLiteAdapter`；代表操作：`SetupWithDelegate`。

## 3336 · [`mars/rapidjson/allocators.h`](../../../mars/rapidjson/allocators.h) †

JSON 编解码。上游：`3352`、`3353`、`3366`。下游：`3365`。

### [`MemoryPoolAllocator`](../../../mars/rapidjson/allocators.h#L102) · class_specifier

JSON 编解码 · `MemoryPoolAllocator`；代表操作：`MemoryPoolAllocator`、`~MemoryPoolAllocator`、`Clear`、`Capacity`、`Size`、`Malloc(size_t size)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kNeedFree`](../../../mars/rapidjson/allocators.h#L104)|`bool`|`MemoryPoolAllocator` 的成员，承载 `bool`|3336|
|[`kDefaultChunkCapacity`](../../../mars/rapidjson/allocators.h#L251)|`int`|`MemoryPoolAllocator` 的成员，承载 `int`|3336|
|[`chunkHead_`](../../../mars/rapidjson/allocators.h#L262)|`ChunkHeader*`|`MemoryPoolAllocator` 的成员，承载 `ChunkHeader*`|3336|
|[`chunk_capacity_`](../../../mars/rapidjson/allocators.h#L263)|`size_t`|`MemoryPoolAllocator` 的成员，承载 `size_t`|3336|
|[`userBuffer_`](../../../mars/rapidjson/allocators.h#L264)|`void*`|`MemoryPoolAllocator` 的成员，承载 `void*`|3336|
|[`baseAllocator_`](../../../mars/rapidjson/allocators.h#L265)|`BaseAllocator*`|`MemoryPoolAllocator` 的成员，承载 `BaseAllocator*`|3336|
|[`ownBaseAllocator_`](../../../mars/rapidjson/allocators.h#L266)|`BaseAllocator*`|`MemoryPoolAllocator` 的成员，承载 `BaseAllocator*`|3336|

### [`MemoryPoolAllocator.ChunkHeader`](../../../mars/rapidjson/allocators.h#L256) · struct_specifier

JSON 编解码 · `MemoryPoolAllocator.ChunkHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`capacity`](../../../mars/rapidjson/allocators.h#L257)|`size_t`|`MemoryPoolAllocator.ChunkHeader` 的成员，承载 `size_t`|3336|
|[`size`](../../../mars/rapidjson/allocators.h#L258)|`size_t`|大小|3336|
|[`next`](../../../mars/rapidjson/allocators.h#L259)|`ChunkHeader*`|`MemoryPoolAllocator.ChunkHeader` 的成员，承载 `ChunkHeader*`|3336|

## 3337 · [`mars/rapidjson/document.h`](../../../mars/rapidjson/document.h) †

JSON 编解码。上游：`3363`、`3367`。下游：`iterator`、`limits`、`3338`、`3350`、`3354`、`3359`、`3366`、`new`、`utility`。

### [`GenericMember`](../../../mars/rapidjson/document.h#L71) · struct_specifier

JSON 编解码 · `GenericMember`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/rapidjson/document.h#L72)|`GenericValue<Encoding, Allocator>`|名称|3337|
|[`value`](../../../mars/rapidjson/document.h#L73)|`GenericValue<Encoding, Allocator>`|`GenericMember` 的成员，承载 `GenericValue<Encoding, Allocator>`|3337|

### [`GenericMemberIterator`](../../../mars/rapidjson/document.h#L101) · class_specifier

JSON 编解码 · `GenericMemberIterator`；基类 / 接口：`: public std::iterator<std::random_access_iterator_tag , typename internal::MaybeAddConst<Const,GenericMember<Encoding,Allocator> >::Type>`；代表操作：`GenericMemberIterator`、`operator++`、`operator--`、`operator+`、`operator-`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr_`](../../../mars/rapidjson/document.h#L193)|`Pointer`|`GenericMemberIterator` 的成员，承载 `Pointer`|3337|

### [`GenericMemberIterator<false,Encoding,Allocator>`](../../../mars/rapidjson/document.h#L205) · struct_specifier

JSON 编解码 · `GenericMemberIterator<false,Encoding,Allocator>`；代表操作：—。

### [`GenericMemberIterator<true,Encoding,Allocator>`](../../../mars/rapidjson/document.h#L211) · struct_specifier

JSON 编解码 · `GenericMemberIterator<true,Encoding,Allocator>`；代表操作：—。

### [`GenericStringRef`](../../../mars/rapidjson/document.h#L249) · struct_specifier

JSON 编解码 · `GenericStringRef`；代表操作：`GenericStringRef`、`*() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`s`](../../../mars/rapidjson/document.h#L324)|`Ch*`|`GenericStringRef` 的成员，承载 `Ch*`|3337|
|[`length`](../../../mars/rapidjson/document.h#L325)|`SizeType`|长度|3337|

### [`IsGenericValueImpl`](../../../mars/rapidjson/document.h#L394) · struct_specifier

JSON 编解码 · `IsGenericValueImpl`；基类 / 接口：`: FalseType`；代表操作：—。

### [`IsGenericValueImpl<T, typename Void<typename T::EncodingType>::Type, typename Void<typename T::AllocatorType>::Type>`](../../../mars/rapidjson/document.h#L397) · struct_specifier

JSON 编解码 · `IsGenericValueImpl<T, typename Void<typename T::EncodingType>::Type, typename Void<typename T::AllocatorType>::Type>`；基类 / 接口：`: IsBaseOf<GenericValue<typename T::EncodingType, typename T::AllocatorType>, T>::Type`；代表操作：—。

### [`IsGenericValue`](../../../mars/rapidjson/document.h#L401) · struct_specifier

JSON 编解码 · `IsGenericValue`；基类 / 接口：`: IsGenericValueImpl<T>::Type`；代表操作：—。

### [`TypeHelper`](../../../mars/rapidjson/document.h#L411) · struct_specifier

JSON 编解码 · `TypeHelper`；代表操作：—。

### [`TypeHelper<ValueType, bool>`](../../../mars/rapidjson/document.h#L414) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, bool>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, int>`](../../../mars/rapidjson/document.h#L422) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, int>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, unsigned>`](../../../mars/rapidjson/document.h#L430) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, unsigned>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, int64_t>`](../../../mars/rapidjson/document.h#L438) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, int64_t>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, uint64_t>`](../../../mars/rapidjson/document.h#L446) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, uint64_t>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, double>`](../../../mars/rapidjson/document.h#L454) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, double>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, float>`](../../../mars/rapidjson/document.h#L462) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, float>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, const typename ValueType::Ch*>`](../../../mars/rapidjson/document.h#L470) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, const typename ValueType::Ch*>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, std::basic_string<typename ValueType::Ch> >`](../../../mars/rapidjson/document.h#L480) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, std::basic_string<typename ValueType::Ch> >`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, typename ValueType::Array>`](../../../mars/rapidjson/document.h#L489) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, typename ValueType::Array>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, typename ValueType::ConstArray>`](../../../mars/rapidjson/document.h#L498) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, typename ValueType::ConstArray>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, typename ValueType::Object>`](../../../mars/rapidjson/document.h#L505) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, typename ValueType::Object>`；代表操作：`Is`、`Get`。

### [`TypeHelper<ValueType, typename ValueType::ConstObject>`](../../../mars/rapidjson/document.h#L514) · struct_specifier

JSON 编解码 · `TypeHelper<ValueType, typename ValueType::ConstObject>`；代表操作：`Is`、`Get`。

### [`GenericValue`](../../../mars/rapidjson/document.h#L540) · class_specifier

JSON 编解码 · `GenericValue`；代表操作：`GenericValue`、`~GenericValue`、`operator=`、`swap`、`operator==`、`operator!=`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kDefaultArrayCapacity`](../../../mars/rapidjson/document.h#L1842)|`SizeType`|`GenericValue` 的成员，承载 `SizeType`|3337|
|[`kDefaultObjectCapacity`](../../../mars/rapidjson/document.h#L1843)|`SizeType`|`GenericValue` 的成员，承载 `SizeType`|3337|
|[`data_`](../../../mars/rapidjson/document.h#L2006)|`Data`|`GenericValue` 的成员，承载 `Data`|3337|

### [`GenericValue.Flag`](../../../mars/rapidjson/document.h#L1845) · struct_specifier

JSON 编解码 · `GenericValue.Flag`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`payload`](../../../mars/rapidjson/document.h#L1847)|`char`|`GenericValue.Flag` 的成员，承载 `char`|3337|
|[`payload`](../../../mars/rapidjson/document.h#L1849)|`char`|`GenericValue.Flag` 的成员，承载 `char`|3337|
|[`payload`](../../../mars/rapidjson/document.h#L1851)|`char`|`GenericValue.Flag` 的成员，承载 `char`|3337|
|[`flags`](../../../mars/rapidjson/document.h#L1853)|`uint16_t`|`GenericValue.Flag` 的成员，承载 `uint16_t`|3337|

### [`GenericValue.String`](../../../mars/rapidjson/document.h#L1856) · struct_specifier

JSON 编解码 · `GenericValue.String`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length`](../../../mars/rapidjson/document.h#L1857)|`SizeType`|长度|3337|
|[`hashcode`](../../../mars/rapidjson/document.h#L1858)|`SizeType`|`GenericValue.String` 的成员，承载 `SizeType`|3337|
|[`str`](../../../mars/rapidjson/document.h#L1859)|`Ch*`|`GenericValue.String` 的成员，承载 `Ch*`|3337|

### [`GenericValue.ShortString`](../../../mars/rapidjson/document.h#L1870) · struct_specifier

JSON 编解码 · `GenericValue.ShortString`；代表操作：`Usable`、`SetLength`、`GetLength`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`str`](../../../mars/rapidjson/document.h#L1872)|`Ch`|`GenericValue.ShortString` 的成员，承载 `Ch`|3337|

### [`GenericValue.Number`](../../../mars/rapidjson/document.h#L1880) · union_specifier

JSON 编解码 · `GenericValue.Number`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`i`](../../../mars/rapidjson/document.h#L1885)|`struct I { int i; char padding[4]; }`|`GenericValue.Number` 的成员，承载 `struct I { int i; char padding[4]; }`|3337|
|[`u`](../../../mars/rapidjson/document.h#L1889)|`struct U { unsigned u; char padding2[4]; }`|`GenericValue.Number` 的成员，承载 `struct U { unsigned u; char padding2[4]; }`|3337|
|[`i`](../../../mars/rapidjson/document.h#L1894)|`struct I { char padding[4]; int i; }`|`GenericValue.Number` 的成员，承载 `struct I { char padding[4]; int i; }`|3337|
|[`u`](../../../mars/rapidjson/document.h#L1898)|`struct U { char padding2[4]; unsigned u; }`|`GenericValue.Number` 的成员，承载 `struct U { char padding2[4]; unsigned u; }`|3337|
|[`i64`](../../../mars/rapidjson/document.h#L1900)|`int64_t`|`GenericValue.Number` 的成员，承载 `int64_t`|3337|
|[`u64`](../../../mars/rapidjson/document.h#L1901)|`uint64_t`|`GenericValue.Number` 的成员，承载 `uint64_t`|3337|
|[`d`](../../../mars/rapidjson/document.h#L1902)|`double`|`GenericValue.Number` 的成员，承载 `double`|3337|

### [`GenericValue.Number.I`](../../../mars/rapidjson/document.h#L1882) · struct_specifier

JSON 编解码 · `GenericValue.Number.I`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`i`](../../../mars/rapidjson/document.h#L1883)|`int`|`GenericValue.Number.I` 的成员，承载 `int`|3337|
|[`padding`](../../../mars/rapidjson/document.h#L1884)|`char`|`GenericValue.Number.I` 的成员，承载 `char`|3337|

### [`GenericValue.Number.U`](../../../mars/rapidjson/document.h#L1886) · struct_specifier

JSON 编解码 · `GenericValue.Number.U`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u`](../../../mars/rapidjson/document.h#L1887)|`unsigned`|`GenericValue.Number.U` 的成员，承载 `unsigned`|3337|
|[`padding2`](../../../mars/rapidjson/document.h#L1888)|`char`|`GenericValue.Number.U` 的成员，承载 `char`|3337|

### [`GenericValue.Number.I`](../../../mars/rapidjson/document.h#L1891) · struct_specifier

JSON 编解码 · `GenericValue.Number.I`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`padding`](../../../mars/rapidjson/document.h#L1892)|`char`|`GenericValue.Number.I` 的成员，承载 `char`|3337|
|[`i`](../../../mars/rapidjson/document.h#L1893)|`int`|`GenericValue.Number.I` 的成员，承载 `int`|3337|

### [`GenericValue.Number.U`](../../../mars/rapidjson/document.h#L1895) · struct_specifier

JSON 编解码 · `GenericValue.Number.U`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`padding2`](../../../mars/rapidjson/document.h#L1896)|`char`|`GenericValue.Number.U` 的成员，承载 `char`|3337|
|[`u`](../../../mars/rapidjson/document.h#L1897)|`unsigned`|`GenericValue.Number.U` 的成员，承载 `unsigned`|3337|

### [`GenericValue.ObjectData`](../../../mars/rapidjson/document.h#L1905) · struct_specifier

JSON 编解码 · `GenericValue.ObjectData`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size`](../../../mars/rapidjson/document.h#L1906)|`SizeType`|大小|3337|
|[`capacity`](../../../mars/rapidjson/document.h#L1907)|`SizeType`|`GenericValue.ObjectData` 的成员，承载 `SizeType`|3337|
|[`members`](../../../mars/rapidjson/document.h#L1908)|`Member*`|`GenericValue.ObjectData` 的成员，承载 `Member*`|3337|

### [`GenericValue.ArrayData`](../../../mars/rapidjson/document.h#L1911) · struct_specifier

JSON 编解码 · `GenericValue.ArrayData`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size`](../../../mars/rapidjson/document.h#L1912)|`SizeType`|大小|3337|
|[`capacity`](../../../mars/rapidjson/document.h#L1913)|`SizeType`|`GenericValue.ArrayData` 的成员，承载 `SizeType`|3337|
|[`elements`](../../../mars/rapidjson/document.h#L1914)|`GenericValue*`|`GenericValue.ArrayData` 的成员，承载 `GenericValue*`|3337|

### [`GenericValue.Data`](../../../mars/rapidjson/document.h#L1917) · union_specifier

JSON 编解码 · `GenericValue.Data`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`s`](../../../mars/rapidjson/document.h#L1918)|`String`|`GenericValue.Data` 的成员，承载 `String`|3337|
|[`ss`](../../../mars/rapidjson/document.h#L1919)|`ShortString`|`GenericValue.Data` 的成员，承载 `ShortString`|3337|
|[`n`](../../../mars/rapidjson/document.h#L1920)|`Number`|`GenericValue.Data` 的成员，承载 `Number`|3337|
|[`o`](../../../mars/rapidjson/document.h#L1921)|`ObjectData`|`GenericValue.Data` 的成员，承载 `ObjectData`|3337|
|[`a`](../../../mars/rapidjson/document.h#L1922)|`ArrayData`|`GenericValue.Data` 的成员，承载 `ArrayData`|3337|
|[`f`](../../../mars/rapidjson/document.h#L1923)|`Flag`|`GenericValue.Data` 的成员，承载 `Flag`|3337|

### [`GenericDocument`](../../../mars/rapidjson/document.h#L2024) · class_specifier

JSON 编解码 · `GenericDocument`；基类 / 接口：`: public GenericValue<Encoding, Allocator>`；代表操作：`GenericDocument`、`~GenericDocument`、`swap`、`HasParseError`、`GetParseError`、`GetErrorOffset`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kDefaultStackCapacity`](../../../mars/rapidjson/document.h#L2394)|`size_t`|`GenericDocument` 的成员，承载 `size_t`|3337|
|[`allocator_`](../../../mars/rapidjson/document.h#L2395)|`Allocator*`|`GenericDocument` 的成员，承载 `Allocator*`|3337|
|[`ownAllocator_`](../../../mars/rapidjson/document.h#L2396)|`Allocator*`|`GenericDocument` 的成员，承载 `Allocator*`|3337|
|[`stack_`](../../../mars/rapidjson/document.h#L2397)|`internal::Stack<StackAllocator>`|`GenericDocument` 的成员，承载 `internal::Stack<StackAllocator>`|3337|
|[`parseResult_`](../../../mars/rapidjson/document.h#L2398)|`ParseResult`|`GenericDocument` 的成员，承载 `ParseResult`|3337|

### [`GenericDocument.ClearStackOnExit`](../../../mars/rapidjson/document.h#L2318) · struct_specifier

JSON 编解码 · `GenericDocument.ClearStackOnExit`；代表操作：`ClearStackOnExit`、`~ClearStackOnExit`。

### [`GenericArray`](../../../mars/rapidjson/document.h#L2439) · class_specifier

JSON 编解码 · `GenericArray`；代表操作：`GenericArray`、`~GenericArray`、`Size`、`Capacity`、`Empty`、`Clear`。

### [`GenericObject`](../../../mars/rapidjson/document.h#L2492) · class_specifier

JSON 编解码 · `GenericObject`；代表操作：`GenericObject`、`~GenericObject`、`MemberCount`、`ObjectEmpty`、`MemberBegin`、`MemberEnd`。

## 3338 · [`mars/rapidjson/encodedstream.h`](../../../mars/rapidjson/encodedstream.h) †

JSON 编解码。上游：`3337`、`3366`。下游：`3359`、`3368`。

### [`EncodedInputStream<UTF8<>, MemoryStream>`](../../../mars/rapidjson/encodedstream.h#L68) · class_specifier

JSON 编解码 · `EncodedInputStream<UTF8<>, MemoryStream>`；代表操作：`EncodedInputStream`、`Peek`、`Take`、`Tell`、`Put`、`Flush`。

### [`EncodedOutputStream`](../../../mars/rapidjson/encodedstream.h#L100) · class_specifier

JSON 编解码 · `EncodedOutputStream`；代表操作：`EncodedOutputStream`、`Put`、`Flush`、`Peek`、`Take`、`Tell`。

### [`AutoUTFInputStream`](../../../mars/rapidjson/encodedstream.h#L135) · class_specifier

JSON 编解码 · `AutoUTFInputStream`；代表操作：`AutoUTFInputStream`、`GetType`、`HasBOM`、`Peek`、`Take`、`Tell`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`is_`](../../../mars/rapidjson/encodedstream.h#L220)|`InputByteStream*`|`AutoUTFInputStream` 的成员，承载 `InputByteStream*`|3338|
|[`type_`](../../../mars/rapidjson/encodedstream.h#L221)|`UTFType`|`AutoUTFInputStream` 的成员，承载 `UTFType`|3338|
|[`current_`](../../../mars/rapidjson/encodedstream.h#L222)|`Ch`|`AutoUTFInputStream` 的成员，承载 `Ch`|3338|
|[`takeFunc_`](../../../mars/rapidjson/encodedstream.h#L223)|`TakeFunc`|`AutoUTFInputStream` 的成员，承载 `TakeFunc`|3338|
|[`hasBOM_`](../../../mars/rapidjson/encodedstream.h#L224)|`bool`|`AutoUTFInputStream` 的成员，承载 `bool`|3338|

### [`AutoUTFOutputStream`](../../../mars/rapidjson/encodedstream.h#L233) · class_specifier

JSON 编解码 · `AutoUTFOutputStream`；代表操作：`AutoUTFOutputStream`、`GetType`、`Put`、`Flush`、`Peek`、`Take`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`os_`](../../../mars/rapidjson/encodedstream.h#L282)|`OutputByteStream*`|`AutoUTFOutputStream` 的成员，承载 `OutputByteStream*`|3338|
|[`type_`](../../../mars/rapidjson/encodedstream.h#L283)|`UTFType`|`AutoUTFOutputStream` 的成员，承载 `UTFType`|3338|
|[`putFunc_`](../../../mars/rapidjson/encodedstream.h#L284)|`PutFunc`|`AutoUTFOutputStream` 的成员，承载 `PutFunc`|3338|

## 3339 · [`mars/rapidjson/encodings.h`](../../../mars/rapidjson/encodings.h) †

JSON 编解码。上游：`3368`。下游：`3365`。

### [`UTF16`](../../../mars/rapidjson/encodings.h#L269) · struct_specifier

JSON 编解码 · `UTF16`；代表操作：`Encode`、`EncodeUnsafe`、`Decode`、`Validate`。

### [`UTF16LE`](../../../mars/rapidjson/encodings.h#L342) · struct_specifier

JSON 编解码 · `UTF16LE`；基类 / 接口：`: UTF16<CharType>`；代表操作：`TakeBOM`、`Take`、`PutBOM`、`Put`。

### [`UTF16BE`](../../../mars/rapidjson/encodings.h#L375) · struct_specifier

JSON 编解码 · `UTF16BE`；基类 / 接口：`: UTF16<CharType>`；代表操作：`TakeBOM`、`Take`、`PutBOM`、`Put`。

### [`UTF32`](../../../mars/rapidjson/encodings.h#L418) · struct_specifier

JSON 编解码 · `UTF32`；代表操作：`Encode`、`EncodeUnsafe`、`Decode`、`Validate`。

### [`UTF32LE`](../../../mars/rapidjson/encodings.h#L457) · struct_specifier

JSON 编解码 · `UTF32LE`；基类 / 接口：`: UTF32<CharType>`；代表操作：`TakeBOM`、`Take`、`PutBOM`、`Put`。

### [`UTF32BE`](../../../mars/rapidjson/encodings.h#L496) · struct_specifier

JSON 编解码 · `UTF32BE`；基类 / 接口：`: UTF32<CharType>`；代表操作：`TakeBOM`、`Take`、`PutBOM`、`Put`。

### [`ASCII`](../../../mars/rapidjson/encodings.h#L542) · struct_specifier

JSON 编解码 · `ASCII`；代表操作：`Encode`、`EncodeUnsafe`、`Decode`、`Validate`、`TakeBOM`、`Take`。

### [`AutoUTF`](../../../mars/rapidjson/encodings.h#L615) · struct_specifier

JSON 编解码 · `AutoUTF`；代表操作：`Encode`、`EncodeUnsafe`、`Decode`、`Validate`。

### [`Transcoder`](../../../mars/rapidjson/encodings.h#L658) · struct_specifier

JSON 编解码 · `Transcoder`；代表操作：`Transcode`、`TranscodeUnsafe`、`Validate`。

### [`Transcoder<Encoding, Encoding>`](../../../mars/rapidjson/encodings.h#L691) · struct_specifier

JSON 编解码 · `Transcoder<Encoding, Encoding>`；代表操作：`Transcode`、`TranscodeUnsafe`、`Validate`。

## 3341 · [`mars/rapidjson/error/error.h`](../../../mars/rapidjson/error/error.h) †

JSON 编解码 / error。上游：`3340`、`3366`。下游：`3365`。

### [`ParseResult`](../../../mars/rapidjson/error/error.h#L106) · struct_specifier

JSON 编解码 / error · `ParseResult`；代表操作：`ParseResult`、`Code`、`Offset`、`() const`、`IsError`、`operator==`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`code_`](../../../mars/rapidjson/error/error.h#L133)|`ParseErrorCode`|`ParseResult` 的成员，承载 `ParseErrorCode`|3341|
|[`offset_`](../../../mars/rapidjson/error/error.h#L134)|`size_t`|`ParseResult` 的成员，承载 `size_t`|3341|

## 3360 · [`mars/rapidjson/msinttypes/inttypes.h`](../../../mars/rapidjson/msinttypes/inttypes.h) †

JSON 编解码 / msinttypes。上游：`3365`。下游：`3361`。

### [`imaxdiv_t`](../../../mars/rapidjson/msinttypes/inttypes.h#L57) · struct_specifier

JSON 编解码 / msinttypes · `imaxdiv_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`quot`](../../../mars/rapidjson/msinttypes/inttypes.h#L58)|`intmax_t`|`imaxdiv_t` 的成员，承载 `intmax_t`|3360|
|[`rem`](../../../mars/rapidjson/msinttypes/inttypes.h#L59)|`intmax_t`|`imaxdiv_t` 的成员，承载 `intmax_t`|3360|

## 3363 · [`mars/rapidjson/pointer.h`](../../../mars/rapidjson/pointer.h) †

JSON 编解码。上游：`3367`。下游：`3337`、`3349`。

### [`GenericPointer`](../../../mars/rapidjson/pointer.h#L81) · class_specifier

JSON 编解码 · `GenericPointer`；代表操作：`GenericPointer`、`~GenericPointer`、`Append`、`IsValid`、`GetParseErrorOffset`、`GetParseErrorCode`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`allocator_`](../../../mars/rapidjson/pointer.h#L1039)|`Allocator*`|`GenericPointer` 的成员，承载 `Allocator*`|3363|
|[`ownAllocator_`](../../../mars/rapidjson/pointer.h#L1040)|`Allocator*`|`GenericPointer` 的成员，承载 `Allocator*`|3363|
|[`nameBuffer_`](../../../mars/rapidjson/pointer.h#L1041)|`Ch*`|`GenericPointer` 的成员，承载 `Ch*`|3363|
|[`tokens_`](../../../mars/rapidjson/pointer.h#L1042)|`Token*`|`GenericPointer` 的成员，承载 `Token*`|3363|
|[`tokenCount_`](../../../mars/rapidjson/pointer.h#L1043)|`size_t`|`GenericPointer` 的成员，承载 `size_t`|3363|
|[`parseErrorOffset_`](../../../mars/rapidjson/pointer.h#L1044)|`size_t`|`GenericPointer` 的成员，承载 `size_t`|3363|
|[`parseErrorCode_`](../../../mars/rapidjson/pointer.h#L1045)|`PointerParseErrorCode`|`GenericPointer` 的成员，承载 `PointerParseErrorCode`|3363|

### [`GenericPointer.Token`](../../../mars/rapidjson/pointer.h#L99) · struct_specifier

JSON 编解码 · `GenericPointer.Token`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/rapidjson/pointer.h#L100)|`Ch*`|名称|3363|
|[`length`](../../../mars/rapidjson/pointer.h#L101)|`SizeType`|长度|3363|
|[`index`](../../../mars/rapidjson/pointer.h#L102)|`SizeType`|`GenericPointer.Token` 的成员，承载 `SizeType`|3363|

### [`GenericPointer.PercentDecodeStream`](../../../mars/rapidjson/pointer.h#L980) · class_specifier

JSON 编解码 · `GenericPointer.PercentDecodeStream`；代表操作：`PercentDecodeStream`、`Take`、`Tell`、`IsValid`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`src_`](../../../mars/rapidjson/pointer.h#L1017)|`Ch*`|`GenericPointer.PercentDecodeStream` 的成员，承载 `Ch*`|3363|
|[`head_`](../../../mars/rapidjson/pointer.h#L1018)|`Ch*`|`GenericPointer.PercentDecodeStream` 的成员，承载 `Ch*`|3363|
|[`end_`](../../../mars/rapidjson/pointer.h#L1019)|`Ch*`|`GenericPointer.PercentDecodeStream` 的成员，承载 `Ch*`|3363|
|[`valid_`](../../../mars/rapidjson/pointer.h#L1020)|`bool`|`GenericPointer.PercentDecodeStream` 的成员，承载 `bool`|3363|

### [`GenericPointer.PercentEncodeStream`](../../../mars/rapidjson/pointer.h#L1025) · class_specifier

JSON 编解码 · `GenericPointer.PercentEncodeStream`；代表操作：`PercentEncodeStream`、`Put`。

## 3364 · [`mars/rapidjson/prettywriter.h`](../../../mars/rapidjson/prettywriter.h) †

JSON 编解码。上游：—。下游：`3370`。

### [`PrettyWriter`](../../../mars/rapidjson/prettywriter.h#L43) · class_specifier

JSON 编解码 · `PrettyWriter`；基类 / 接口：`: public Writer<OutputStream, SourceEncoding, TargetEncoding, StackAllocator, writeFlags>`；代表操作：`PrettyWriter`、`Null`、`Bool`、`Int`、`Uint`、`Int64`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`indentChar_`](../../../mars/rapidjson/prettywriter.h#L239)|`Ch`|`PrettyWriter` 的成员，承载 `Ch`|3364|
|[`indentCharCount_`](../../../mars/rapidjson/prettywriter.h#L240)|`unsigned`|`PrettyWriter` 的成员，承载 `unsigned`|3364|
|[`formatOptions_`](../../../mars/rapidjson/prettywriter.h#L241)|`PrettyFormatOptions`|`PrettyWriter` 的成员，承载 `PrettyFormatOptions`|3364|

## 3365 · [`mars/rapidjson/rapidjson.h`](../../../mars/rapidjson/rapidjson.h) †

JSON 编解码。上游：`3336`、`3339`、`3341`、`3344`、`3345`、`3346`、`3348`、`3349`、`3350`、`3351`、`3356`、`3368`。下游：`cassert`、`cstdlib`、`cstring`、`endian.h`、`inttypes.h`、`3360`、`3361`、`rapidjson/...`、`stdint.h`、`string`。

### [`StaticAssertTest`](../../../mars/rapidjson/rapidjson.h#L416) · struct_specifier

JSON 编解码 · `StaticAssertTest`；代表操作：—。

## 3366 · [`mars/rapidjson/reader.h`](../../../mars/rapidjson/reader.h) †

JSON 编解码。上游：`3337`。下游：`emmintrin.h`、`intrin.h`、`limits`、`3336`、`3338`、`3341`、`3350`、`3353`、`3355`、`3368`、`nmmintrin.h`、`stdexcept`。

### [`BaseReaderHandler`](../../../mars/rapidjson/reader.h#L196) · struct_specifier

JSON 编解码 · `BaseReaderHandler`；代表操作：`Default`、`Null`、`Bool`、`Int`、`Uint`、`Int64`。

### [`StreamLocalCopy<Stream, 1>`](../../../mars/rapidjson/reader.h#L229) · class_specifier

JSON 编解码 · `StreamLocalCopy<Stream, 1>`；代表操作：`StreamLocalCopy`、`~StreamLocalCopy`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`s`](../../../mars/rapidjson/reader.h#L234)|`Stream`|`StreamLocalCopy<Stream, 1>` 的成员，承载 `Stream`|3366|

### [`StreamLocalCopy<Stream, 0>`](../../../mars/rapidjson/reader.h#L244) · class_specifier

JSON 编解码 · `StreamLocalCopy<Stream, 0>`；代表操作：`StreamLocalCopy`。

### [`GenericReader`](../../../mars/rapidjson/reader.h#L466) · class_specifier

JSON 编解码 · `GenericReader`；代表操作：`GenericReader`、`Parse`、`HasParseError`、`GetParseErrorCode`、`GetErrorOffset`、`SetParseError`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`IterativeParsingState`](../../../mars/rapidjson/reader.h#L1482)|`RAPIDJSON_FORCEINLINE`|`GenericReader` 的成员，承载 `RAPIDJSON_FORCEINLINE`|3366|
|[`kDefaultStackCapacity`](../../../mars/rapidjson/reader.h#L1856)|`size_t`|`GenericReader` 的成员，承载 `size_t`|3366|
|[`stack_`](../../../mars/rapidjson/reader.h#L1857)|`internal::Stack<StackAllocator>`|`GenericReader` 的成员，承载 `internal::Stack<StackAllocator>`|3366|
|[`parseResult_`](../../../mars/rapidjson/reader.h#L1858)|`ParseResult`|`GenericReader` 的成员，承载 `ParseResult`|3366|

### [`GenericReader.ClearStackOnExit`](../../../mars/rapidjson/reader.h#L550) · struct_specifier

JSON 编解码 · `GenericReader.ClearStackOnExit`；代表操作：`ClearStackOnExit`、`~ClearStackOnExit`。

### [`GenericReader.StackStream`](../../../mars/rapidjson/reader.h#L777) · class_specifier

JSON 编解码 · `GenericReader.StackStream`；代表操作：`StackStream`、`Put`、`Push(SizeType count)`、`Length`、`Pop()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`length_`](../../../mars/rapidjson/reader.h#L803)|`SizeType`|`GenericReader.StackStream` 的成员，承载 `SizeType`|3366|

### [`GenericReader.NumberStream<InputStream, false, false>`](../../../mars/rapidjson/reader.h#L1073) · class_specifier

JSON 编解码 · `GenericReader.NumberStream<InputStream, false, false>`；代表操作：`NumberStream`、`~NumberStream`、`Peek`、`TakePush`、`Take`、`Push`。

### [`GenericReader.NumberStream<InputStream, true, false>`](../../../mars/rapidjson/reader.h#L1096) · class_specifier

JSON 编解码 · `GenericReader.NumberStream<InputStream, true, false>`；基类 / 接口：`: public NumberStream<InputStream, false, false>`；代表操作：`NumberStream`、`~NumberStream`、`TakePush`、`Push`、`Length`、`Pop()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`stackStream`](../../../mars/rapidjson/reader.h#L1119)|`StackStream<char>`|`GenericReader.NumberStream<InputStream, true, false>` 的成员，承载 `StackStream<char>`|3366|

### [`GenericReader.NumberStream<InputStream, true, true>`](../../../mars/rapidjson/reader.h#L1123) · class_specifier

JSON 编解码 · `GenericReader.NumberStream<InputStream, true, true>`；基类 / 接口：`: public NumberStream<InputStream, true, false>`；代表操作：`NumberStream`、`~NumberStream`、`Take`。

## 3367 · [`mars/rapidjson/schema.h`](../../../mars/rapidjson/schema.h) †

JSON 编解码。上游：—。下游：`cmath`、`3337`、`3352`、`3363`、`3369`、`regex`。

### [`ISchemaValidator`](../../../mars/rapidjson/schema.h#L138) · class_specifier

JSON 编解码 · `ISchemaValidator`；代表操作：`~ISchemaValidator`、`IsValid`。

### [`ISchemaStateFactory`](../../../mars/rapidjson/schema.h#L148) · class_specifier

JSON 编解码 · `ISchemaStateFactory`；代表操作：`~ISchemaStateFactory`、`DestroySchemaValidator`、`GetHashCode`、`DestroryHasher`、`FreeState`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CreateSchemaValidator`](../../../mars/rapidjson/schema.h#L151)|`ISchemaValidator*`|`ISchemaStateFactory` 的成员，承载 `ISchemaValidator*`|3367|
|[`CreateHasher`](../../../mars/rapidjson/schema.h#L153)|`void*`|`ISchemaStateFactory` 的成员，承载 `void*`|3367|
|[`MallocState`](../../../mars/rapidjson/schema.h#L156)|`void*`|`ISchemaStateFactory` 的成员，承载 `void*`|3367|

### [`Hasher`](../../../mars/rapidjson/schema.h#L165) · class_specifier

JSON 编解码 · `Hasher`；代表操作：`Hasher`、`Null`、`Bool`、`Int`、`Uint`、`Int64`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kDefaultSize`](../../../mars/rapidjson/schema.h#L224)|`size_t`|`Hasher` 的成员，承载 `size_t`|3367|
|[`stack_`](../../../mars/rapidjson/schema.h#L254)|`Stack<Allocator>`|`Hasher` 的成员，承载 `Stack<Allocator>`|3367|

### [`Hasher.Number`](../../../mars/rapidjson/schema.h#L225) · struct_specifier

JSON 编解码 · `Hasher.Number`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u`](../../../mars/rapidjson/schema.h#L229)|`union U { uint64_t u; int64_t i; }`|`Hasher.Number` 的成员，承载 `union U { uint64_t u; int64_t i; }`|3367|
|[`d`](../../../mars/rapidjson/schema.h#L230)|`double`|`Hasher.Number` 的成员，承载 `double`|3367|

### [`Hasher.Number.U`](../../../mars/rapidjson/schema.h#L226) · union_specifier

JSON 编解码 · `Hasher.Number.U`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u`](../../../mars/rapidjson/schema.h#L227)|`uint64_t`|`Hasher.Number.U` 的成员，承载 `uint64_t`|3367|
|[`i`](../../../mars/rapidjson/schema.h#L228)|`int64_t`|`Hasher.Number.U` 的成员，承载 `int64_t`|3367|

### [`SchemaValidationContext`](../../../mars/rapidjson/schema.h#L261) · struct_specifier

JSON 编解码 · `SchemaValidationContext`；代表操作：`SchemaValidationContext`、`~SchemaValidationContext`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`schema`](../../../mars/rapidjson/schema.h#L314)|`SchemaType*`|`SchemaValidationContext` 的成员，承载 `SchemaType*`|3367|
|[`valueSchema`](../../../mars/rapidjson/schema.h#L315)|`SchemaType*`|`SchemaValidationContext` 的成员，承载 `SchemaType*`|3367|
|[`invalidKeyword`](../../../mars/rapidjson/schema.h#L316)|`Ch*`|`SchemaValidationContext` 的成员，承载 `Ch*`|3367|
|[`hasher`](../../../mars/rapidjson/schema.h#L317)|`void*`|`SchemaValidationContext` 的成员，承载 `void*`|3367|
|[`arrayElementHashCodes`](../../../mars/rapidjson/schema.h#L318)|`void*`|`SchemaValidationContext` 的成员，承载 `void*`|3367|
|[`validators`](../../../mars/rapidjson/schema.h#L319)|`ISchemaValidator*`|`SchemaValidationContext` 的成员，承载 `ISchemaValidator*`|3367|
|[`validatorCount`](../../../mars/rapidjson/schema.h#L320)|`SizeType`|`SchemaValidationContext` 的成员，承载 `SizeType`|3367|
|[`patternPropertiesValidators`](../../../mars/rapidjson/schema.h#L321)|`ISchemaValidator*`|`SchemaValidationContext` 的成员，承载 `ISchemaValidator*`|3367|
|[`patternPropertiesValidatorCount`](../../../mars/rapidjson/schema.h#L322)|`SizeType`|`SchemaValidationContext` 的成员，承载 `SizeType`|3367|
|[`patternPropertiesSchemas`](../../../mars/rapidjson/schema.h#L323)|`SchemaType*`|`SchemaValidationContext` 的成员，承载 `SchemaType*`|3367|
|[`patternPropertiesSchemaCount`](../../../mars/rapidjson/schema.h#L324)|`SizeType`|`SchemaValidationContext` 的成员，承载 `SizeType`|3367|
|[`valuePatternValidatorType`](../../../mars/rapidjson/schema.h#L325)|`PatternValidatorType`|`SchemaValidationContext` 的成员，承载 `PatternValidatorType`|3367|
|[`objectPatternValidatorType`](../../../mars/rapidjson/schema.h#L326)|`PatternValidatorType`|`SchemaValidationContext` 的成员，承载 `PatternValidatorType`|3367|
|[`arrayElementIndex`](../../../mars/rapidjson/schema.h#L327)|`SizeType`|`SchemaValidationContext` 的成员，承载 `SizeType`|3367|
|[`propertyExist`](../../../mars/rapidjson/schema.h#L328)|`bool*`|`SchemaValidationContext` 的成员，承载 `bool*`|3367|
|[`inArray`](../../../mars/rapidjson/schema.h#L329)|`bool`|`SchemaValidationContext` 的成员，承载 `bool`|3367|
|[`valueUniqueness`](../../../mars/rapidjson/schema.h#L330)|`bool`|`SchemaValidationContext` 的成员，承载 `bool`|3367|
|[`arrayUniqueness`](../../../mars/rapidjson/schema.h#L331)|`bool`|`SchemaValidationContext` 的成员，承载 `bool`|3367|

### [`Schema`](../../../mars/rapidjson/schema.h#L338) · class_specifier

JSON 编解码 · `Schema`；代表操作：`Schema`、`~Schema`、`BeginValue`、`EndValue`、`Null`、`Bool`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`allocator_`](../../../mars/rapidjson/schema.h#L1220)|`AllocatorType*`|`Schema` 的成员，承载 `AllocatorType*`|3367|
|[`enum_`](../../../mars/rapidjson/schema.h#L1221)|`uint64_t*`|`Schema` 的成员，承载 `uint64_t*`|3367|
|[`enumCount_`](../../../mars/rapidjson/schema.h#L1222)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`allOf_`](../../../mars/rapidjson/schema.h#L1223)|`SchemaArray`|`Schema` 的成员，承载 `SchemaArray`|3367|
|[`anyOf_`](../../../mars/rapidjson/schema.h#L1224)|`SchemaArray`|`Schema` 的成员，承载 `SchemaArray`|3367|
|[`oneOf_`](../../../mars/rapidjson/schema.h#L1225)|`SchemaArray`|`Schema` 的成员，承载 `SchemaArray`|3367|
|[`not_`](../../../mars/rapidjson/schema.h#L1226)|`SchemaType*`|`Schema` 的成员，承载 `SchemaType*`|3367|
|[`type_`](../../../mars/rapidjson/schema.h#L1227)|`unsigned`|`Schema` 的成员，承载 `unsigned`|3367|
|[`validatorCount_`](../../../mars/rapidjson/schema.h#L1228)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`notValidatorIndex_`](../../../mars/rapidjson/schema.h#L1229)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`properties_`](../../../mars/rapidjson/schema.h#L1231)|`Property*`|`Schema` 的成员，承载 `Property*`|3367|
|[`additionalPropertiesSchema_`](../../../mars/rapidjson/schema.h#L1232)|`SchemaType*`|`Schema` 的成员，承载 `SchemaType*`|3367|
|[`patternProperties_`](../../../mars/rapidjson/schema.h#L1233)|`PatternProperty*`|`Schema` 的成员，承载 `PatternProperty*`|3367|
|[`patternPropertyCount_`](../../../mars/rapidjson/schema.h#L1234)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`propertyCount_`](../../../mars/rapidjson/schema.h#L1235)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`minProperties_`](../../../mars/rapidjson/schema.h#L1236)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`maxProperties_`](../../../mars/rapidjson/schema.h#L1237)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`additionalProperties_`](../../../mars/rapidjson/schema.h#L1238)|`bool`|`Schema` 的成员，承载 `bool`|3367|
|[`hasDependencies_`](../../../mars/rapidjson/schema.h#L1239)|`bool`|`Schema` 的成员，承载 `bool`|3367|
|[`hasRequired_`](../../../mars/rapidjson/schema.h#L1240)|`bool`|`Schema` 的成员，承载 `bool`|3367|
|[`hasSchemaDependencies_`](../../../mars/rapidjson/schema.h#L1241)|`bool`|`Schema` 的成员，承载 `bool`|3367|
|[`additionalItemsSchema_`](../../../mars/rapidjson/schema.h#L1243)|`SchemaType*`|`Schema` 的成员，承载 `SchemaType*`|3367|
|[`itemsList_`](../../../mars/rapidjson/schema.h#L1244)|`SchemaType*`|`Schema` 的成员，承载 `SchemaType*`|3367|
|[`itemsTuple_`](../../../mars/rapidjson/schema.h#L1245)|`SchemaType*`|`Schema` 的成员，承载 `SchemaType*`|3367|
|[`itemsTupleCount_`](../../../mars/rapidjson/schema.h#L1246)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`minItems_`](../../../mars/rapidjson/schema.h#L1247)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`maxItems_`](../../../mars/rapidjson/schema.h#L1248)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`additionalItems_`](../../../mars/rapidjson/schema.h#L1249)|`bool`|`Schema` 的成员，承载 `bool`|3367|
|[`uniqueItems_`](../../../mars/rapidjson/schema.h#L1250)|`bool`|`Schema` 的成员，承载 `bool`|3367|
|[`pattern_`](../../../mars/rapidjson/schema.h#L1252)|`RegexType*`|`Schema` 的成员，承载 `RegexType*`|3367|
|[`minLength_`](../../../mars/rapidjson/schema.h#L1253)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`maxLength_`](../../../mars/rapidjson/schema.h#L1254)|`SizeType`|`Schema` 的成员，承载 `SizeType`|3367|
|[`minimum_`](../../../mars/rapidjson/schema.h#L1256)|`SValue`|`Schema` 的成员，承载 `SValue`|3367|
|[`maximum_`](../../../mars/rapidjson/schema.h#L1257)|`SValue`|`Schema` 的成员，承载 `SValue`|3367|
|[`multipleOf_`](../../../mars/rapidjson/schema.h#L1258)|`SValue`|`Schema` 的成员，承载 `SValue`|3367|
|[`exclusiveMinimum_`](../../../mars/rapidjson/schema.h#L1259)|`bool`|`Schema` 的成员，承载 `bool`|3367|
|[`exclusiveMaximum_`](../../../mars/rapidjson/schema.h#L1260)|`bool`|`Schema` 的成员，承载 `bool`|3367|

### [`Schema.SchemaArray`](../../../mars/rapidjson/schema.h#L944) · struct_specifier

JSON 编解码 · `Schema.SchemaArray`；代表操作：`SchemaArray`、`~SchemaArray`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`schemas`](../../../mars/rapidjson/schema.h#L947)|`SchemaType*`|`Schema.SchemaArray` 的成员，承载 `SchemaType*`|3367|
|[`begin`](../../../mars/rapidjson/schema.h#L948)|`SizeType`|`Schema.SchemaArray` 的成员，承载 `SizeType`|3367|
|[`count`](../../../mars/rapidjson/schema.h#L949)|`SizeType`|计数|3367|

### [`Schema.Property`](../../../mars/rapidjson/schema.h#L1197) · struct_specifier

JSON 编解码 · `Schema.Property`；代表操作：`Property`、`~Property`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/rapidjson/schema.h#L1200)|`SValue`|名称|3367|
|[`schema`](../../../mars/rapidjson/schema.h#L1201)|`SchemaType*`|`Schema.Property` 的成员，承载 `SchemaType*`|3367|
|[`dependenciesSchema`](../../../mars/rapidjson/schema.h#L1202)|`SchemaType*`|`Schema.Property` 的成员，承载 `SchemaType*`|3367|
|[`dependenciesValidatorIndex`](../../../mars/rapidjson/schema.h#L1203)|`SizeType`|`Schema.Property` 的成员，承载 `SizeType`|3367|
|[`dependencies`](../../../mars/rapidjson/schema.h#L1204)|`bool*`|`Schema.Property` 的成员，承载 `bool*`|3367|
|[`required`](../../../mars/rapidjson/schema.h#L1205)|`bool`|`Schema.Property` 的成员，承载 `bool`|3367|

### [`Schema.PatternProperty`](../../../mars/rapidjson/schema.h#L1208) · struct_specifier

JSON 编解码 · `Schema.PatternProperty`；代表操作：`PatternProperty`、`~PatternProperty`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`schema`](../../../mars/rapidjson/schema.h#L1216)|`SchemaType*`|`Schema.PatternProperty` 的成员，承载 `SchemaType*`|3367|
|[`pattern`](../../../mars/rapidjson/schema.h#L1217)|`RegexType*`|`Schema.PatternProperty` 的成员，承载 `RegexType*`|3367|

### [`TokenHelper`](../../../mars/rapidjson/schema.h#L1264) · struct_specifier

JSON 编解码 · `TokenHelper`；代表操作：`AppendIndexToken`。

### [`TokenHelper<Stack, char>`](../../../mars/rapidjson/schema.h#L1276) · struct_specifier

JSON 编解码 · `TokenHelper<Stack, char>`；代表操作：`AppendIndexToken`。

### [`IGenericRemoteSchemaDocumentProvider`](../../../mars/rapidjson/schema.h#L1299) · class_specifier

JSON 编解码 · `IGenericRemoteSchemaDocumentProvider`；代表操作：`~IGenericRemoteSchemaDocumentProvider`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`GetRemoteDocument`](../../../mars/rapidjson/schema.h#L1304)|`SchemaDocumentType*`|`IGenericRemoteSchemaDocumentProvider` 的成员，承载 `SchemaDocumentType*`|3367|

### [`GenericSchemaDocument`](../../../mars/rapidjson/schema.h#L1320) · class_specifier

JSON 编解码 · `GenericSchemaDocument`；代表操作：`GenericSchemaDocument`、`~GenericSchemaDocument`、`CreateSchemaRecursive`、`CreateSchema`、`HandleRefSchema`、`GetSchema(const PointerType& pointer) const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kInitialSchemaMapSize`](../../../mars/rapidjson/schema.h#L1518)|`size_t`|`GenericSchemaDocument` 的成员，承载 `size_t`|3367|
|[`kInitialSchemaRefSize`](../../../mars/rapidjson/schema.h#L1519)|`size_t`|`GenericSchemaDocument` 的成员，承载 `size_t`|3367|
|[`remoteProvider_`](../../../mars/rapidjson/schema.h#L1521)|`IRemoteSchemaDocumentProviderType*`|`GenericSchemaDocument` 的成员，承载 `IRemoteSchemaDocumentProviderType*`|3367|
|[`allocator_`](../../../mars/rapidjson/schema.h#L1522)|`Allocator*`|`GenericSchemaDocument` 的成员，承载 `Allocator*`|3367|
|[`ownAllocator_`](../../../mars/rapidjson/schema.h#L1523)|`Allocator*`|`GenericSchemaDocument` 的成员，承载 `Allocator*`|3367|
|[`root_`](../../../mars/rapidjson/schema.h#L1524)|`SchemaType*`|`GenericSchemaDocument` 的成员，承载 `SchemaType*`|3367|
|[`schemaMap_`](../../../mars/rapidjson/schema.h#L1525)|`internal::Stack<Allocator>`|`GenericSchemaDocument` 的成员，承载 `internal::Stack<Allocator>`|3367|
|[`schemaRef_`](../../../mars/rapidjson/schema.h#L1526)|`internal::Stack<Allocator>`|`GenericSchemaDocument` 的成员，承载 `internal::Stack<Allocator>`|3367|

### [`GenericSchemaDocument.SchemaRefEntry`](../../../mars/rapidjson/schema.h#L1409) · struct_specifier

JSON 编解码 · `GenericSchemaDocument.SchemaRefEntry`；代表操作：`SchemaRefEntry`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`source`](../../../mars/rapidjson/schema.h#L1411)|`PointerType`|`GenericSchemaDocument.SchemaRefEntry` 的成员，承载 `PointerType`|3367|
|[`target`](../../../mars/rapidjson/schema.h#L1412)|`PointerType`|`GenericSchemaDocument.SchemaRefEntry` 的成员，承载 `PointerType`|3367|
|[`schema`](../../../mars/rapidjson/schema.h#L1413)|`SchemaType*`|`GenericSchemaDocument.SchemaRefEntry` 的成员，承载 `SchemaType*`|3367|

### [`GenericSchemaDocument.SchemaEntry`](../../../mars/rapidjson/schema.h#L1416) · struct_specifier

JSON 编解码 · `GenericSchemaDocument.SchemaEntry`；代表操作：`SchemaEntry`、`~SchemaEntry`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pointer`](../../../mars/rapidjson/schema.h#L1424)|`PointerType`|`GenericSchemaDocument.SchemaEntry` 的成员，承载 `PointerType`|3367|
|[`schema`](../../../mars/rapidjson/schema.h#L1425)|`SchemaType*`|`GenericSchemaDocument.SchemaEntry` 的成员，承载 `SchemaType*`|3367|
|[`owned`](../../../mars/rapidjson/schema.h#L1426)|`bool`|`GenericSchemaDocument.SchemaEntry` 的成员，承载 `bool`|3367|

### [`GenericSchemaValidator`](../../../mars/rapidjson/schema.h#L1553) · class_specifier

JSON 编解码 · `GenericSchemaValidator`；基类 / 接口：`: public internal::ISchemaStateFactory<typename SchemaDocumentType::SchemaType>, public internal::ISchemaValidator`；代表操作：`GenericSchemaValidator`、`~GenericSchemaValidator`、`Reset`、`IsValid`、`GetInvalidSchemaPointer`、`GetInvalidSchemaKeyword() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kDefaultSchemaStackCapacity`](../../../mars/rapidjson/schema.h#L1917)|`size_t`|`GenericSchemaValidator` 的成员，承载 `size_t`|3367|
|[`kDefaultDocumentStackCapacity`](../../../mars/rapidjson/schema.h#L1918)|`size_t`|`GenericSchemaValidator` 的成员，承载 `size_t`|3367|
|[`schemaDocument_`](../../../mars/rapidjson/schema.h#L1919)|`SchemaDocumentType*`|`GenericSchemaValidator` 的成员，承载 `SchemaDocumentType*`|3367|
|[`stateAllocator_`](../../../mars/rapidjson/schema.h#L1922)|`StateAllocator*`|`GenericSchemaValidator` 的成员，承载 `StateAllocator*`|3367|
|[`ownStateAllocator_`](../../../mars/rapidjson/schema.h#L1923)|`StateAllocator*`|`GenericSchemaValidator` 的成员，承载 `StateAllocator*`|3367|
|[`schemaStack_`](../../../mars/rapidjson/schema.h#L1924)|`internal::Stack<StateAllocator>`|`GenericSchemaValidator` 的成员，承载 `internal::Stack<StateAllocator>`|3367|
|[`documentStack_`](../../../mars/rapidjson/schema.h#L1925)|`internal::Stack<StateAllocator>`|`GenericSchemaValidator` 的成员，承载 `internal::Stack<StateAllocator>`|3367|
|[`valid_`](../../../mars/rapidjson/schema.h#L1926)|`bool`|`GenericSchemaValidator` 的成员，承载 `bool`|3367|
|[`depth_`](../../../mars/rapidjson/schema.h#L1928)|`unsigned`|`GenericSchemaValidator` 的成员，承载 `unsigned`|3367|

### [`SchemaValidatingReader`](../../../mars/rapidjson/schema.h#L1953) · class_specifier

JSON 编解码 · `SchemaValidatingReader`；代表操作：`SchemaValidatingReader`、`operator()`、`IsValid`、`GetInvalidSchemaKeyword() const`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`parseResult_`](../../../mars/rapidjson/schema.h#L1996)|`ParseResult`|`SchemaValidatingReader` 的成员，承载 `ParseResult`|3367|
|[`invalidSchemaPointer_`](../../../mars/rapidjson/schema.h#L1997)|`PointerType`|`SchemaValidatingReader` 的成员，承载 `PointerType`|3367|
|[`invalidSchemaKeyword_`](../../../mars/rapidjson/schema.h#L1998)|`Ch*`|`SchemaValidatingReader` 的成员，承载 `Ch*`|3367|
|[`invalidDocumentPointer_`](../../../mars/rapidjson/schema.h#L1999)|`PointerType`|`SchemaValidatingReader` 的成员，承载 `PointerType`|3367|
|[`isValid_`](../../../mars/rapidjson/schema.h#L2000)|`bool`|`SchemaValidatingReader` 的成员，承载 `bool`|3367|

## 3368 · [`mars/rapidjson/stream.h`](../../../mars/rapidjson/stream.h) †

JSON 编解码。上游：`3338`、`3342`、`3343`、`3352`、`3354`、`3357`、`3358`、`3359`、`3362`、`3366`、`3369`、`3370`。下游：`3339`、`3365`。

### [`GenericStringStream`](../../../mars/rapidjson/stream.h#L110) · struct_specifier

JSON 编解码 · `GenericStringStream`；代表操作：`GenericStringStream`、`Peek`、`Take`、`Tell`、`PutBegin()`、`Put`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`src_`](../../../mars/rapidjson/stream.h#L124)|`Ch*`|`GenericStringStream` 的成员，承载 `Ch*`|3368|
|[`head_`](../../../mars/rapidjson/stream.h#L125)|`Ch*`|`GenericStringStream` 的成员，承载 `Ch*`|3368|

### [`StreamTraits<GenericStringStream<Encoding> >`](../../../mars/rapidjson/stream.h#L129) · struct_specifier

JSON 编解码 · `StreamTraits<GenericStringStream<Encoding> >`；代表操作：—。

### [`GenericInsituStringStream`](../../../mars/rapidjson/stream.h#L144) · struct_specifier

JSON 编解码 · `GenericInsituStringStream`；代表操作：`GenericInsituStringStream`、`Peek`、`Take`、`Tell`、`Put`、`PutBegin()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`src_`](../../../mars/rapidjson/stream.h#L164)|`Ch*`|`GenericInsituStringStream` 的成员，承载 `Ch*`|3368|
|[`dst_`](../../../mars/rapidjson/stream.h#L165)|`Ch*`|`GenericInsituStringStream` 的成员，承载 `Ch*`|3368|
|[`head_`](../../../mars/rapidjson/stream.h#L166)|`Ch*`|`GenericInsituStringStream` 的成员，承载 `Ch*`|3368|

### [`StreamTraits<GenericInsituStringStream<Encoding> >`](../../../mars/rapidjson/stream.h#L170) · struct_specifier

JSON 编解码 · `StreamTraits<GenericInsituStringStream<Encoding> >`；代表操作：—。

## 3370 · [`mars/rapidjson/writer.h`](../../../mars/rapidjson/writer.h) †

JSON 编解码。上游：`3364`。下游：`emmintrin.h`、`intrin.h`、`3347`、`3349`、`3353`、`3354`、`3368`、`3369`、`new`、`nmmintrin.h`。

### [`Writer`](../../../mars/rapidjson/writer.h#L87) · class_specifier

JSON 编解码 · `Writer`；代表操作：`Writer`、`Reset`、`IsComplete`、`GetMaxDecimalPlaces`、`SetMaxDecimalPlaces`、`Null`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kDefaultMaxDecimalPlaces`](../../../mars/rapidjson/writer.h#L91)|`int`|`Writer` 的成员，承载 `int`|3370|
|[`kDefaultLevelDepth`](../../../mars/rapidjson/writer.h#L262)|`size_t`|`Writer` 的成员，承载 `size_t`|3370|
|[`os_`](../../../mars/rapidjson/writer.h#L464)|`OutputStream*`|`Writer` 的成员，承载 `OutputStream*`|3370|
|[`level_stack_`](../../../mars/rapidjson/writer.h#L465)|`internal::Stack<StackAllocator>`|`Writer` 的成员，承载 `internal::Stack<StackAllocator>`|3370|
|[`maxDecimalPlaces_`](../../../mars/rapidjson/writer.h#L466)|`int`|`Writer` 的成员，承载 `int`|3370|
|[`hasRoot_`](../../../mars/rapidjson/writer.h#L467)|`bool`|`Writer` 的成员，承载 `bool`|3370|

### [`Writer.Level`](../../../mars/rapidjson/writer.h#L256) · struct_specifier

JSON 编解码 · `Writer.Level`；代表操作：`Level`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`valueCount`](../../../mars/rapidjson/writer.h#L258)|`size_t`|`Writer.Level` 的成员，承载 `size_t`|3370|
|[`inArray`](../../../mars/rapidjson/writer.h#L259)|`bool`|`Writer.Level` 的成员，承载 `bool`|3370|

## 3662 · [`mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/benchmark.c`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/benchmark.c) †

Zstandard 压缩工具链 / contrib / experimental_dict_builders / benchmarkDictBuilder。上游：—。下游：`ctype.h`、`errno.h`、`io.h`、`3663`、`random.h`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`util.h`、`zdict.h`、`zstd_internal.h`。

### [`dictInfo`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/benchmark.c#L67) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / benchmarkDictBuilder · `dictInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictBuffer`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/benchmark.c#L68)|`void*`|`dictInfo` 的成员，承载 `void*`|3662|
|[`dictSize`](../../../mars/zstd/contrib/experimental_dict_builders/benchmarkDictBuilder/benchmark.c#L69)|`size_t`|`dictInfo` 的成员，承载 `size_t`|3662|

## 3666 · [`mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c) †

Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover。上游：—。下游：`3667`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zdict.h`、`zstd_internal.h`。

### [`FASTCOVER_ctx_t`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L82) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover · `FASTCOVER_ctx_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`samples`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L83)|`BYTE*`|`FASTCOVER_ctx_t` 的成员，承载 `BYTE*`|3666|
|[`offsets`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L84)|`size_t*`|`FASTCOVER_ctx_t` 的成员，承载 `size_t*`|3666|
|[`samplesSizes`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L85)|`size_t*`|`FASTCOVER_ctx_t` 的成员，承载 `size_t*`|3666|
|[`nbSamples`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L86)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3666|
|[`nbTrainSamples`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L87)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3666|
|[`nbTestSamples`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L88)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3666|
|[`nbDmers`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L89)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3666|
|[`freqs`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L90)|`U32*`|`FASTCOVER_ctx_t` 的成员，承载 `U32*`|3666|
|[`segmentFreqs`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L91)|`U16*`|`FASTCOVER_ctx_t` 的成员，承载 `U16*`|3666|
|[`d`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L92)|`unsigned`|`FASTCOVER_ctx_t` 的成员，承载 `unsigned`|3666|

### [`FASTCOVER_segment_t`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L116) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover · `FASTCOVER_segment_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`begin`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L117)|`U32`|`FASTCOVER_segment_t` 的成员，承载 `U32`|3666|
|[`end`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L118)|`U32`|`FASTCOVER_segment_t` 的成员，承载 `U32`|3666|
|[`score`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L119)|`U32`|`FASTCOVER_segment_t` 的成员，承载 `U32`|3666|

### [`fast_best_s`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L424) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover · `fast_best_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L425)|`ZSTD_pthread_mutex_t`|`fast_best_s` 的成员，承载 `ZSTD_pthread_mutex_t`|3666|
|[`cond`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L426)|`ZSTD_pthread_cond_t`|`fast_best_s` 的成员，承载 `ZSTD_pthread_cond_t`|3666|
|[`liveJobs`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L427)|`size_t`|`fast_best_s` 的成员，承载 `size_t`|3666|
|[`dict`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L428)|`void*`|`fast_best_s` 的成员，承载 `void*`|3666|
|[`dictSize`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L429)|`size_t`|`fast_best_s` 的成员，承载 `size_t`|3666|
|[`parameters`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L430)|`ZDICT_fastCover_params_t`|`fast_best_s` 的成员，承载 `ZDICT_fastCover_params_t`|3666|
|[`compressedSize`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L431)|`size_t`|`fast_best_s` 的成员，承载 `size_t`|3666|

### [`FASTCOVER_tryParameters_data_s`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L539) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover · `FASTCOVER_tryParameters_data_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ctx`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L540)|`FASTCOVER_ctx_t*`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `FASTCOVER_ctx_t*`|3666|
|[`best`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L541)|`FASTCOVER_best_t*`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `FASTCOVER_best_t*`|3666|
|[`dictBufferCapacity`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L542)|`size_t`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `size_t`|3666|
|[`parameters`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.c#L543)|`ZDICT_fastCover_params_t`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `ZDICT_fastCover_params_t`|3666|

## 3667 · [`mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h) †

Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover。上游：`3666`、`3668`。下游：`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zdict.h`、`zstd_internal.h`。

### [`ZDICT_fastCover_params_t`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L15) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / fastCover · `ZDICT_fastCover_params_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`k`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L16)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3667|
|[`d`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L17)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3667|
|[`f`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L18)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3667|
|[`steps`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L19)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3667|
|[`nbThreads`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L21)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3667|
|[`splitPoint`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L23)|`double`|`ZDICT_fastCover_params_t` 的成员，承载 `double`|3667|
|[`zParams`](../../../mars/zstd/contrib/experimental_dict_builders/fastCover/fastCover.h#L26)|`ZDICT_params_t`|`ZDICT_fastCover_params_t` 的成员，承载 `ZDICT_params_t`|3667|

## 3672 · [`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h)

Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder。上游：`3671`、`3673`。下游：`ctype.h`、`errno.h`、`fileio.h`、`platform.h`、`stdio.h`、`stdlib.h`、`string.h`、`util.h`、`zdict.h`、`zstd_internal.h`。

### [`fileStats`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L16) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder · `fileStats`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`totalSizeToLoad`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L17)|`U64`|`fileStats` 的成员，承载 `U64`|3672|
|[`oneSampleTooLarge`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L18)|`unsigned`|`fileStats` 的成员，承载 `unsigned`|3672|
|[`nbSamples`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L19)|`unsigned`|`fileStats` 的成员，承载 `unsigned`|3672|

### [`sampleInfo`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L22) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder · `sampleInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcBuffer`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L23)|`void*`|`sampleInfo` 的成员，承载 `void*`|3672|
|[`samplesSizes`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L24)|`size_t*`|`sampleInfo` 的成员，承载 `size_t*`|3672|
|[`nbSamples`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/io.h#L25)|`size_t`|`sampleInfo` 的成员，承载 `size_t`|3672|

## 3674 · [`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.c`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.c) †

Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder。上游：—。下游：`3675`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`util.h`、`zdict.h`。

### [`RANDOM_segment_t`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.c#L55) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder · `RANDOM_segment_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`begin`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.c#L56)|`U32`|`RANDOM_segment_t` 的成员，承载 `U32`|3674|
|[`end`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.c#L57)|`U32`|`RANDOM_segment_t` 的成员，承载 `U32`|3674|

## 3675 · [`mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.h`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.h) †

Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder。上游：`3673`、`3674`。下游：`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`zdict.h`、`zstd_internal.h`。

### [`ZDICT_random_params_t`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.h#L12) · struct_specifier

Zstandard 压缩工具链 / contrib / experimental_dict_builders / randomDictBuilder · `ZDICT_random_params_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`k`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.h#L13)|`unsigned`|`ZDICT_random_params_t` 的成员，承载 `unsigned`|3675|
|[`zParams`](../../../mars/zstd/contrib/experimental_dict_builders/randomDictBuilder/random.h#L14)|`ZDICT_params_t`|`ZDICT_random_params_t` 的成员，承载 `ZDICT_params_t`|3675|

## 3683 · [`mars/zstd/contrib/largeNbDicts/largeNbDicts.c`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c) †

Zstandard 压缩工具链 / contrib / largeNbDicts。上游：—。下游：`assert.h`、`benchfn.h`、`limits.h`、`3907`、`stddef.h`、`stdio.h`、`stdlib.h`、`util.h`、`zdict.h`。

### [`buffer_t`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L73) · struct_specifier

Zstandard 压缩工具链 / contrib / largeNbDicts · `buffer_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L74)|`void*`|`buffer_t` 的成员，承载 `void*`|3683|
|[`size`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L75)|`size_t`|大小|3683|
|[`capacity`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L76)|`size_t`|`buffer_t` 的成员，承载 `size_t`|3683|

### [`slice_collection_t`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L201) · struct_specifier

Zstandard 压缩工具链 / contrib / largeNbDicts · `slice_collection_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`slicePtrs`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L202)|`void*`|`slice_collection_t` 的成员，承载 `void*`|3683|
|[`capacities`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L203)|`size_t*`|`slice_collection_t` 的成员，承载 `size_t*`|3683|
|[`nbSlices`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L204)|`size_t`|`slice_collection_t` 的成员，承载 `size_t`|3683|

### [`buffer_collection_t`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L284) · struct_specifier

Zstandard 压缩工具链 / contrib / largeNbDicts · `buffer_collection_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L285)|`buffer_t`|缓冲区|3683|
|[`slices`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L286)|`slice_collection_t`|`buffer_collection_t` 的成员，承载 `slice_collection_t`|3683|

### [`ddict_collection_t`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L372) · struct_specifier

Zstandard 压缩工具链 / contrib / largeNbDicts · `ddict_collection_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ddicts`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L373)|`ZSTD_DDict*`|`ddict_collection_t` 的成员，承载 `ZSTD_DDict*`|3683|
|[`nbDDict`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L374)|`size_t`|`ddict_collection_t` 的成员，承载 `size_t`|3683|

### [`decompressInstructions`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L466) · struct_specifier

Zstandard 压缩工具链 / contrib / largeNbDicts · `decompressInstructions`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dctx`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L467)|`ZSTD_DCtx*`|`decompressInstructions` 的成员，承载 `ZSTD_DCtx*`|3683|
|[`nbDicts`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L468)|`size_t`|`decompressInstructions` 的成员，承载 `size_t`|3683|
|[`dictNb`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L469)|`size_t`|`decompressInstructions` 的成员，承载 `size_t`|3683|
|[`dictionaries`](../../../mars/zstd/contrib/largeNbDicts/largeNbDicts.c#L470)|`ddict_collection_t`|`decompressInstructions` 的成员，承载 `ddict_collection_t`|3683|

## 3696 · [`mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c`](../../../mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c) †

Zstandard 压缩工具链 / contrib / linux-kernel / fs / btrfs。上游：—。下游：`compression.h`、`linux/bio.h`、`linux/err.h`、`linux/init.h`、`linux/kernel.h`、`linux/mm.h`、`linux/pagemap.h`、`linux/refcount.h`、`linux/sched.h`、`linux/slab.h`、`linux/zstd.h`。

### [`workspace`](../../../mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c#L40) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / fs / btrfs · `workspace`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mem`](../../../mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c#L41)|`void*`|`workspace` 的成员，承载 `void*`|3696|
|[`size`](../../../mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c#L42)|`size_t`|大小|3696|
|[`buf`](../../../mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c#L43)|`char*`|`workspace` 的成员，承载 `char*`|3696|
|[`list`](../../../mars/zstd/contrib/linux-kernel/fs/btrfs/zstd.c#L44)|`struct list_head`|集合|3696|

## 3697 · [`mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c`](../../../mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c)

Zstandard 压缩工具链 / contrib / linux-kernel / fs / squashfs。上游：—。下游：`decompressor.h`、`linux/buffer_head.h`、`linux/mutex.h`、`linux/slab.h`、`linux/vmalloc.h`、`linux/zstd.h`、`page_actor.h`、`squashfs.h`、`squashfs_fs.h`、`squashfs_fs_sb.h`。

### [`workspace`](../../../mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c#L32) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / fs / squashfs · `workspace`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mem`](../../../mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c#L33)|`void*`|`workspace` 的成员，承载 `void*`|3697|
|[`mem_size`](../../../mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c#L34)|`size_t`|`workspace` 的成员，承载 `size_t`|3697|
|[`window_size`](../../../mars/zstd/contrib/linux-kernel/fs/squashfs/zstd_wrapper.c#L35)|`size_t`|`workspace` 的成员，承载 `size_t`|3697|

## 3698 · [`mars/zstd/contrib/linux-kernel/include/linux/xxhash.h`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h)

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux。上游：—。下游：`linux/types.h`。

### [`xxh32_state`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L123) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `xxh32_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`total_len_32`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L124)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|
|[`large_len`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L125)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|
|[`v1`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L126)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|
|[`v2`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L127)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|
|[`v3`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L128)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|
|[`v4`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L129)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|
|[`mem32`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L130)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|
|[`memsize`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L131)|`uint32_t`|`xxh32_state` 的成员，承载 `uint32_t`|3698|

### [`xxh64_state`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L137) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `xxh64_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`total_len`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L138)|`uint64_t`|`xxh64_state` 的成员，承载 `uint64_t`|3698|
|[`v1`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L139)|`uint64_t`|`xxh64_state` 的成员，承载 `uint64_t`|3698|
|[`v2`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L140)|`uint64_t`|`xxh64_state` 的成员，承载 `uint64_t`|3698|
|[`v3`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L141)|`uint64_t`|`xxh64_state` 的成员，承载 `uint64_t`|3698|
|[`v4`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L142)|`uint64_t`|`xxh64_state` 的成员，承载 `uint64_t`|3698|
|[`mem64`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L143)|`uint64_t`|`xxh64_state` 的成员，承载 `uint64_t`|3698|
|[`memsize`](../../../mars/zstd/contrib/linux-kernel/include/linux/xxhash.h#L144)|`uint32_t`|`xxh64_state` 的成员，承载 `uint32_t`|3698|

## 3699 · [`mars/zstd/contrib/linux-kernel/include/linux/zstd.h`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h)

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux。上游：—。下游：`linux/types.h`。

### [`ZSTD_compressionParameters`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L139) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `ZSTD_compressionParameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`windowLog`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L140)|`unsigned int`|`ZSTD_compressionParameters` 的成员，承载 `unsigned int`|3699|
|[`chainLog`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L141)|`unsigned int`|`ZSTD_compressionParameters` 的成员，承载 `unsigned int`|3699|
|[`hashLog`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L142)|`unsigned int`|`ZSTD_compressionParameters` 的成员，承载 `unsigned int`|3699|
|[`searchLog`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L143)|`unsigned int`|`ZSTD_compressionParameters` 的成员，承载 `unsigned int`|3699|
|[`searchLength`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L144)|`unsigned int`|`ZSTD_compressionParameters` 的成员，承载 `unsigned int`|3699|
|[`targetLength`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L145)|`unsigned int`|`ZSTD_compressionParameters` 的成员，承载 `unsigned int`|3699|
|[`strategy`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L146)|`ZSTD_strategy`|`ZSTD_compressionParameters` 的成员，承载 `ZSTD_strategy`|3699|

### [`ZSTD_frameParameters`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L160) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `ZSTD_frameParameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`contentSizeFlag`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L161)|`unsigned int`|`ZSTD_frameParameters` 的成员，承载 `unsigned int`|3699|
|[`checksumFlag`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L162)|`unsigned int`|`ZSTD_frameParameters` 的成员，承载 `unsigned int`|3699|
|[`noDictIDFlag`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L163)|`unsigned int`|`ZSTD_frameParameters` 的成员，承载 `unsigned int`|3699|

### [`ZSTD_parameters`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L171) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `ZSTD_parameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cParams`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L172)|`ZSTD_compressionParameters`|`ZSTD_parameters` 的成员，承载 `ZSTD_compressionParameters`|3699|
|[`fParams`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L173)|`ZSTD_frameParameters`|`ZSTD_parameters` 的成员，承载 `ZSTD_frameParameters`|3699|

### [`ZSTD_inBuffer_s`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L485) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `ZSTD_inBuffer_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`src`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L486)|`void*`|`ZSTD_inBuffer_s` 的成员，承载 `void*`|3699|
|[`size`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L487)|`size_t`|大小|3699|
|[`pos`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L488)|`size_t`|`ZSTD_inBuffer_s` 的成员，承载 `size_t`|3699|

### [`ZSTD_outBuffer_s`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L498) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `ZSTD_outBuffer_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dst`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L499)|`void*`|`ZSTD_outBuffer_s` 的成员，承载 `void*`|3699|
|[`size`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L500)|`size_t`|大小|3699|
|[`pos`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L501)|`size_t`|`ZSTD_outBuffer_s` 的成员，承载 `size_t`|3699|

### [`ZSTD_frameParams`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L934) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 公开头文件 / linux · `ZSTD_frameParams`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`frameContentSize`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L935)|`unsigned long long`|`ZSTD_frameParams` 的成员，承载 `unsigned long long`|3699|
|[`windowSize`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L936)|`unsigned int`|`ZSTD_frameParams` 的成员，承载 `unsigned int`|3699|
|[`dictID`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L937)|`unsigned int`|`ZSTD_frameParams` 的成员，承载 `unsigned int`|3699|
|[`checksumFlag`](../../../mars/zstd/contrib/linux-kernel/include/linux/zstd.h#L938)|`unsigned int`|`ZSTD_frameParams` 的成员，承载 `unsigned int`|3699|

## 3706 · [`mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h) †

Zstandard 压缩工具链 / contrib / linux-kernel / lib。上游：`3711`、`3712`、`3713`、`3715`、`3716`。下游：`3710`、`3717`。

### [`BIT_CStream_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L70) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `BIT_CStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L71)|`size_t`|`BIT_CStream_t` 的成员，承载 `size_t`|3706|
|[`bitPos`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L72)|`int`|`BIT_CStream_t` 的成员，承载 `int`|3706|
|[`startPtr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L73)|`char*`|`BIT_CStream_t` 的成员，承载 `char*`|3706|
|[`ptr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L74)|`char*`|`BIT_CStream_t` 的成员，承载 `char*`|3706|
|[`endPtr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L75)|`char*`|`BIT_CStream_t` 的成员，承载 `char*`|3706|

### [`BIT_DStream_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L103) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `BIT_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L104)|`size_t`|`BIT_DStream_t` 的成员，承载 `size_t`|3706|
|[`bitsConsumed`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L105)|`unsigned`|`BIT_DStream_t` 的成员，承载 `unsigned`|3706|
|[`ptr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L106)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3706|
|[`start`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/bitstream.h#L107)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3706|

## 3707 · [`mars/zstd/contrib/linux-kernel/lib/zstd/compress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c) †

Zstandard 压缩工具链 / contrib / linux-kernel / lib。上游：—。下游：`linux/kernel.h`、`linux/module.h`、`linux/string.h`、`3711`、`3714`、`3717`、`3719`、`3720`。

### [`ZSTD_CCtx_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L51) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_CCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nextSrc`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L52)|`BYTE*`|`ZSTD_CCtx_s` 的成员，承载 `BYTE*`|3707|
|[`base`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L53)|`BYTE*`|`ZSTD_CCtx_s` 的成员，承载 `BYTE*`|3707|
|[`dictBase`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L54)|`BYTE*`|`ZSTD_CCtx_s` 的成员，承载 `BYTE*`|3707|
|[`dictLimit`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L55)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`lowLimit`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L56)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`nextToUpdate`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L57)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`nextToUpdate3`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L58)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`hashLog3`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L59)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`loadedDictEnd`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L60)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`forceWindow`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L61)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`forceRawDict`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L62)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`stage`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L63)|`ZSTD_compressionStage_e`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_compressionStage_e`|3707|
|[`rep`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L64)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`repToConfirm`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L65)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`dictID`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L66)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`params`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L67)|`ZSTD_parameters`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_parameters`|3707|
|[`workSpace`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L68)|`void*`|`ZSTD_CCtx_s` 的成员，承载 `void*`|3707|
|[`workSpaceSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L69)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3707|
|[`blockSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L70)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3707|
|[`frameContentSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L71)|`U64`|`ZSTD_CCtx_s` 的成员，承载 `U64`|3707|
|[`xxhState`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L72)|`struct xxh64_state`|`ZSTD_CCtx_s` 的成员，承载 `struct xxh64_state`|3707|
|[`customMem`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L73)|`ZSTD_customMem`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_customMem`|3707|
|[`seqStore`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L75)|`seqStore_t`|`ZSTD_CCtx_s` 的成员，承载 `seqStore_t`|3707|
|[`hashTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L76)|`U32*`|`ZSTD_CCtx_s` 的成员，承载 `U32*`|3707|
|[`hashTable3`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L77)|`U32*`|`ZSTD_CCtx_s` 的成员，承载 `U32*`|3707|
|[`chainTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L78)|`U32*`|`ZSTD_CCtx_s` 的成员，承载 `U32*`|3707|
|[`hufTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L79)|`HUF_CElt*`|`ZSTD_CCtx_s` 的成员，承载 `HUF_CElt*`|3707|
|[`flagStaticTables`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L80)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3707|
|[`flagStaticHufTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L81)|`HUF_repeat`|`ZSTD_CCtx_s` 的成员，承载 `HUF_repeat`|3707|
|[`offcodeCTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L82)|`FSE_CTable`|`ZSTD_CCtx_s` 的成员，承载 `FSE_CTable`|3707|
|[`matchlengthCTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L83)|`FSE_CTable`|`ZSTD_CCtx_s` 的成员，承载 `FSE_CTable`|3707|
|[`litlengthCTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L84)|`FSE_CTable`|`ZSTD_CCtx_s` 的成员，承载 `FSE_CTable`|3707|
|[`tmpCounters`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L85)|`unsigned`|`ZSTD_CCtx_s` 的成员，承载 `unsigned`|3707|

### [`ZSTD_CDict_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2835) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_CDict_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictBuffer`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2836)|`void*`|`ZSTD_CDict_s` 的成员，承载 `void*`|3707|
|[`dictContent`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2837)|`void*`|`ZSTD_CDict_s` 的成员，承载 `void*`|3707|
|[`dictContentSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2838)|`size_t`|`ZSTD_CDict_s` 的成员，承载 `size_t`|3707|
|[`refContext`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2839)|`ZSTD_CCtx*`|`ZSTD_CDict_s` 的成员，承载 `ZSTD_CCtx*`|3707|

### [`ZSTD_CStream_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2947) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_CStream_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cctx`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2948)|`ZSTD_CCtx*`|`ZSTD_CStream_s` 的成员，承载 `ZSTD_CCtx*`|3707|
|[`cdictLocal`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2949)|`ZSTD_CDict*`|`ZSTD_CStream_s` 的成员，承载 `ZSTD_CDict*`|3707|
|[`cdict`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2950)|`ZSTD_CDict*`|`ZSTD_CStream_s` 的成员，承载 `ZSTD_CDict*`|3707|
|[`inBuff`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2951)|`char*`|`ZSTD_CStream_s` 的成员，承载 `char*`|3707|
|[`inBuffSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2952)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`inToCompress`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2953)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`inBuffPos`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2954)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`inBuffTarget`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2955)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`blockSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2956)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`outBuff`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2957)|`char*`|`ZSTD_CStream_s` 的成员，承载 `char*`|3707|
|[`outBuffSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2958)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`outBuffContentSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2959)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`outBuffFlushedSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2960)|`size_t`|`ZSTD_CStream_s` 的成员，承载 `size_t`|3707|
|[`stage`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2961)|`ZSTD_cStreamStage`|`ZSTD_CStream_s` 的成员，承载 `ZSTD_cStreamStage`|3707|
|[`checksum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2962)|`U32`|`ZSTD_CStream_s` 的成员，承载 `U32`|3707|
|[`frameEnded`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2963)|`U32`|`ZSTD_CStream_s` 的成员，承载 `U32`|3707|
|[`pledgedSrcSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2964)|`U64`|`ZSTD_CStream_s` 的成员，承载 `U64`|3707|
|[`inputProcessed`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2965)|`U64`|`ZSTD_CStream_s` 的成员，承载 `U64`|3707|
|[`params`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2966)|`ZSTD_parameters`|`ZSTD_CStream_s` 的成员，承载 `ZSTD_parameters`|3707|
|[`customMem`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/compress.c#L2967)|`ZSTD_customMem`|`ZSTD_CStream_s` 的成员，承载 `ZSTD_customMem`|3707|

## 3708 · [`mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c) †

Zstandard 压缩工具链 / contrib / linux-kernel / lib。上游：—。下游：`linux/kernel.h`、`linux/module.h`、`linux/string.h`、`3711`、`3714`、`3717`、`3719`。

### [`ZSTD_entropyTables_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L66) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_entropyTables_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L67)|`FSE_DTable`|`ZSTD_entropyTables_t` 的成员，承载 `FSE_DTable`|3708|
|[`OFTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L68)|`FSE_DTable`|`ZSTD_entropyTables_t` 的成员，承载 `FSE_DTable`|3708|
|[`MLTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L69)|`FSE_DTable`|`ZSTD_entropyTables_t` 的成员，承载 `FSE_DTable`|3708|
|[`hufTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L70)|`HUF_DTable`|`ZSTD_entropyTables_t` 的成员，承载 `HUF_DTable`|3708|
|[`workspace`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L71)|`U64`|`ZSTD_entropyTables_t` 的成员，承载 `U64`|3708|
|[`rep`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L72)|`U32`|`ZSTD_entropyTables_t` 的成员，承载 `U32`|3708|

### [`ZSTD_DCtx_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L75) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTptr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L76)|`FSE_DTable*`|`ZSTD_DCtx_s` 的成员，承载 `FSE_DTable*`|3708|
|[`MLTptr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L77)|`FSE_DTable*`|`ZSTD_DCtx_s` 的成员，承载 `FSE_DTable*`|3708|
|[`OFTptr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L78)|`FSE_DTable*`|`ZSTD_DCtx_s` 的成员，承载 `FSE_DTable*`|3708|
|[`HUFptr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L79)|`HUF_DTable*`|`ZSTD_DCtx_s` 的成员，承载 `HUF_DTable*`|3708|
|[`entropy`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L80)|`ZSTD_entropyTables_t`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_entropyTables_t`|3708|
|[`previousDstEnd`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L81)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3708|
|[`base`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L82)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3708|
|[`vBase`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L83)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3708|
|[`dictEnd`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L84)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3708|
|[`expected`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L85)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3708|
|[`fParams`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L86)|`ZSTD_frameParams`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_frameParams`|3708|
|[`bType`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L87)|`blockType_e`|`ZSTD_DCtx_s` 的成员，承载 `blockType_e`|3708|
|[`stage`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L88)|`ZSTD_dStage`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_dStage`|3708|
|[`litEntropy`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L89)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3708|
|[`fseEntropy`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L90)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3708|
|[`xxhState`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L91)|`struct xxh64_state`|`ZSTD_DCtx_s` 的成员，承载 `struct xxh64_state`|3708|
|[`headerSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L92)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3708|
|[`dictID`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L93)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3708|
|[`litPtr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L94)|`BYTE*`|`ZSTD_DCtx_s` 的成员，承载 `BYTE*`|3708|
|[`customMem`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L95)|`ZSTD_customMem`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_customMem`|3708|
|[`litSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L96)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3708|
|[`rleSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L97)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3708|
|[`litBuffer`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L98)|`BYTE`|`ZSTD_DCtx_s` 的成员，承载 `BYTE`|3708|
|[`headerBuffer`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L99)|`BYTE`|`ZSTD_DCtx_s` 的成员，承载 `BYTE`|3708|

### [`blockProperties_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L384) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L385)|`blockType_e`|`blockProperties_t` 的成员，承载 `blockType_e`|3708|
|[`lastBlock`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L386)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3708|
|[`origSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L387)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3708|

### [`FSE_decode_t4`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L568) · union_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `FSE_decode_t4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`realData`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L569)|`FSE_decode_t`|`FSE_decode_t4` 的成员，承载 `FSE_decode_t`|3708|
|[`alignedBy4`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L570)|`U32`|`FSE_decode_t4` 的成员，承载 `U32`|3708|

### [`seq_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L858) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L859)|`size_t`|`seq_t` 的成员，承载 `size_t`|3708|
|[`matchLength`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L860)|`size_t`|`seq_t` 的成员，承载 `size_t`|3708|
|[`offset`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L861)|`size_t`|`seq_t` 的成员，承载 `size_t`|3708|
|[`match`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L862)|`BYTE*`|`seq_t` 的成员，承载 `BYTE*`|3708|

### [`seqState_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L865) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L866)|`BIT_DStream_t`|`seqState_t` 的成员，承载 `BIT_DStream_t`|3708|
|[`stateLL`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L867)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3708|
|[`stateOffb`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L868)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3708|
|[`stateML`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L869)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3708|
|[`prevOffset`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L870)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3708|
|[`base`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L871)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3708|
|[`pos`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L872)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3708|
|[`gotoDict`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L873)|`uPtrDiff`|`seqState_t` 的成员，承载 `uPtrDiff`|3708|

### [`ZSTD_DDict_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1979) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_DDict_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictBuffer`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1980)|`void*`|`ZSTD_DDict_s` 的成员，承载 `void*`|3708|
|[`dictContent`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1981)|`void*`|`ZSTD_DDict_s` 的成员，承载 `void*`|3708|
|[`dictSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1982)|`size_t`|`ZSTD_DDict_s` 的成员，承载 `size_t`|3708|
|[`entropy`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1983)|`ZSTD_entropyTables_t`|`ZSTD_DDict_s` 的成员，承载 `ZSTD_entropyTables_t`|3708|
|[`dictID`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1984)|`U32`|`ZSTD_DDict_s` 的成员，承载 `U32`|3708|
|[`entropyPresent`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1985)|`U32`|`ZSTD_DDict_s` 的成员，承载 `U32`|3708|
|[`cMem`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L1986)|`ZSTD_customMem`|`ZSTD_DDict_s` 的成员，承载 `ZSTD_customMem`|3708|

### [`ZSTD_DStream_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2160) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_DStream_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dctx`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2161)|`ZSTD_DCtx*`|`ZSTD_DStream_s` 的成员，承载 `ZSTD_DCtx*`|3708|
|[`ddictLocal`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2162)|`ZSTD_DDict*`|`ZSTD_DStream_s` 的成员，承载 `ZSTD_DDict*`|3708|
|[`ddict`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2163)|`ZSTD_DDict*`|`ZSTD_DStream_s` 的成员，承载 `ZSTD_DDict*`|3708|
|[`fParams`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2164)|`ZSTD_frameParams`|`ZSTD_DStream_s` 的成员，承载 `ZSTD_frameParams`|3708|
|[`stage`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2165)|`ZSTD_dStreamStage`|`ZSTD_DStream_s` 的成员，承载 `ZSTD_dStreamStage`|3708|
|[`inBuff`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2166)|`char*`|`ZSTD_DStream_s` 的成员，承载 `char*`|3708|
|[`inBuffSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2167)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`inPos`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2168)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`maxWindowSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2169)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`outBuff`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2170)|`char*`|`ZSTD_DStream_s` 的成员，承载 `char*`|3708|
|[`outBuffSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2171)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`outStart`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2172)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`outEnd`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2173)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`blockSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2174)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`headerBuffer`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2175)|`BYTE`|`ZSTD_DStream_s` 的成员，承载 `BYTE`|3708|
|[`lhSize`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2176)|`size_t`|`ZSTD_DStream_s` 的成员，承载 `size_t`|3708|
|[`customMem`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2177)|`ZSTD_customMem`|`ZSTD_DStream_s` 的成员，承载 `ZSTD_customMem`|3708|
|[`legacyContext`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2178)|`void*`|`ZSTD_DStream_s` 的成员，承载 `void*`|3708|
|[`previousLegacyVersion`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2179)|`U32`|`ZSTD_DStream_s` 的成员，承载 `U32`|3708|
|[`legacyVersion`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2180)|`U32`|`ZSTD_DStream_s` 的成员，承载 `U32`|3708|
|[`hostageByte`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/decompress.c#L2181)|`U32`|`ZSTD_DStream_s` 的成员，承载 `U32`|3708|

## 3711 · [`mars/zstd/contrib/linux-kernel/lib/zstd/fse.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h) †

Zstandard 压缩工具链 / contrib / linux-kernel / lib。上游：`3707`、`3708`、`3709`、`3712`、`3713`、`3715`、`3716`。下游：`linux/types.h`、`3706`。

### [`FSE_CState_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L295) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `FSE_CState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L296)|`ptrdiff_t`|`FSE_CState_t` 的成员，承载 `ptrdiff_t`|3711|
|[`stateTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L297)|`void*`|`FSE_CState_t` 的成员，承载 `void*`|3711|
|[`symbolTT`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L298)|`void*`|`FSE_CState_t` 的成员，承载 `void*`|3711|
|[`stateLog`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L299)|`unsigned`|`FSE_CState_t` 的成员，承载 `unsigned`|3711|

### [`FSE_DState_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L354) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `FSE_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L355)|`size_t`|`FSE_DState_t` 的成员，承载 `size_t`|3711|
|[`table`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L356)|`void*`|`FSE_DState_t` 的成员，承载 `void*`|3711|

### [`FSE_symbolCompressionTransform`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L423) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `FSE_symbolCompressionTransform`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deltaFindState`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L424)|`int`|`FSE_symbolCompressionTransform` 的成员，承载 `int`|3711|
|[`deltaNbBits`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L425)|`U32`|`FSE_symbolCompressionTransform` 的成员，承载 `U32`|3711|

### [`FSE_DTableHeader`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L471) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `FSE_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L472)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3711|
|[`fastMode`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L473)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3711|

### [`FSE_decode_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L476) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `FSE_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L477)|`unsigned short`|`FSE_decode_t` 的成员，承载 `unsigned short`|3711|
|[`symbol`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L478)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3711|
|[`nbBits`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/fse.h#L479)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3711|

## 3715 · [`mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c)

Zstandard 压缩工具链 / contrib / linux-kernel / lib。上游：—。下游：`linux/kernel.h`、`linux/string.h`、`3706`、`3711`、`3714`。

### [`HUF_CElt_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L144) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `HUF_CElt_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`val`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L145)|`U16`|`HUF_CElt_s` 的成员，承载 `U16`|3715|
|[`nbBits`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L146)|`BYTE`|`HUF_CElt_s` 的成员，承载 `BYTE`|3715|

### [`nodeElt_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L283) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `nodeElt_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L284)|`U32`|计数|3715|
|[`parent`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L285)|`U16`|`nodeElt_s` 的成员，承载 `U16`|3715|
|[`byte`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L286)|`BYTE`|`nodeElt_s` 的成员，承载 `BYTE`|3715|
|[`nbBits`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L287)|`BYTE`|`nodeElt_s` 的成员，承载 `BYTE`|3715|

### [`rankPos`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L384) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `rankPos`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L385)|`U32`|`rankPos` 的成员，承载 `U32`|3715|
|[`curr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_compress.c#L386)|`U32`|`rankPos` 的成员，承载 `U32`|3715|

## 3716 · [`mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c) †

Zstandard 压缩工具链 / contrib / linux-kernel / lib。上游：—。下游：`linux/compiler.h`、`linux/kernel.h`、`linux/string.h`、`3706`、`3711`、`3714`。

### [`DTableDesc`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L67) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `DTableDesc`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`maxTableLog`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L68)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3716|
|[`tableType`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L69)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3716|
|[`tableLog`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L70)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3716|
|[`reserved`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L71)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3716|

### [`HUF_DEltX2`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L85) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `HUF_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L86)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3716|
|[`nbBits`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L87)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3716|

### [`HUF_DEltX4`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L381) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `HUF_DEltX4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L382)|`U16`|`HUF_DEltX4` 的成员，承载 `U16`|3716|
|[`nbBits`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L383)|`BYTE`|`HUF_DEltX4` 的成员，承载 `BYTE`|3716|
|[`length`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L384)|`BYTE`|长度|3716|

### [`sortedSymbol_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L387) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L388)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3716|
|[`weight`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L389)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3716|

### [`algo_time_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L858) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L859)|`U32`|`algo_time_t` 的成员，承载 `U32`|3716|
|[`decode256Time`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/huf_decompress.c#L860)|`U32`|`algo_time_t` 的成员，承载 `U32`|3716|

## 3719 · [`mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h) †

Zstandard 压缩工具链 / contrib / linux-kernel / lib。上游：`3707`、`3708`、`3718`。下游：`linux/compiler.h`、`linux/kernel.h`、`linux/xxhash.h`、`linux/zstd.h`、`3710`、`3717`。

### [`ZSTD_match_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L155) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_match_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`off`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L156)|`U32`|`ZSTD_match_t` 的成员，承载 `U32`|3719|
|[`len`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L157)|`U32`|`ZSTD_match_t` 的成员，承载 `U32`|3719|

### [`ZSTD_optimal_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L160) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_optimal_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`price`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L161)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3719|
|[`off`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L162)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3719|
|[`mlen`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L163)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3719|
|[`litlen`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L164)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3719|
|[`rep`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L165)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3719|

### [`seqDef_s`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L168) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `seqDef_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offset`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L169)|`U32`|`seqDef_s` 的成员，承载 `U32`|3719|
|[`litLength`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L170)|`U16`|`seqDef_s` 的成员，承载 `U16`|3719|
|[`matchLength`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L171)|`U16`|`seqDef_s` 的成员，承载 `U16`|3719|

### [`seqStore_t`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L174) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequencesStart`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L175)|`seqDef*`|`seqStore_t` 的成员，承载 `seqDef*`|3719|
|[`sequences`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L176)|`seqDef*`|`seqStore_t` 的成员，承载 `seqDef*`|3719|
|[`litStart`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L177)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3719|
|[`lit`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L178)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3719|
|[`llCode`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L179)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3719|
|[`mlCode`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L180)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3719|
|[`ofCode`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L181)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3719|
|[`longLengthID`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L182)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`longLengthPos`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L183)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`priceTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L185)|`ZSTD_optimal_t*`|`seqStore_t` 的成员，承载 `ZSTD_optimal_t*`|3719|
|[`matchTable`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L186)|`ZSTD_match_t*`|`seqStore_t` 的成员，承载 `ZSTD_match_t*`|3719|
|[`matchLengthFreq`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L187)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3719|
|[`litLengthFreq`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L188)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3719|
|[`litFreq`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L189)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3719|
|[`offCodeFreq`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L190)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3719|
|[`matchLengthSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L191)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`matchSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L192)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`litLengthSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L193)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`litSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L194)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`offCodeSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L195)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`log2matchLengthSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L196)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`log2matchSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L197)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`log2litLengthSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L198)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`log2litSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L199)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`log2offCodeSum`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L200)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`factor`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L201)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`staticPrices`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L202)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`cachedPrice`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L203)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`cachedLitLength`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L204)|`U32`|`seqStore_t` 的成员，承载 `U32`|3719|
|[`cachedLiterals`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L205)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3719|

### [`ZSTD_customMem`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L215) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_customMem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`customAlloc`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L216)|`ZSTD_allocFunction`|`ZSTD_customMem` 的成员，承载 `ZSTD_allocFunction`|3719|
|[`customFree`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L217)|`ZSTD_freeFunction`|`ZSTD_customMem` 的成员，承载 `ZSTD_freeFunction`|3719|
|[`opaque`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L218)|`void*`|`ZSTD_customMem` 的成员，承载 `void*`|3719|

### [`ZSTD_stack`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L226) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / lib · `ZSTD_stack`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L227)|`void*`|`ZSTD_stack` 的成员，承载 `void*`|3719|
|[`end`](../../../mars/zstd/contrib/linux-kernel/lib/zstd/zstd_internal.h#L228)|`void*`|`ZSTD_stack` 的成员，承载 `void*`|3719|

## 3725 · [`mars/zstd/contrib/linux-kernel/test/UserlandTest.cpp`](../../../mars/zstd/contrib/linux-kernel/test/UserlandTest.cpp)

Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试。上游：—。下游：`iostream`、`linux/zstd.h`、`3031`、`memory`、`string`。

### [`WorkspaceDeleter`](../../../mars/zstd/contrib/linux-kernel/test/UserlandTest.cpp#L13) · struct_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试 · `WorkspaceDeleter`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`memory`](../../../mars/zstd/contrib/linux-kernel/test/UserlandTest.cpp#L14)|`void*`|`WorkspaceDeleter` 的成员，承载 `void*`|3725|

## 3726 · [`mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp)

Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试。上游：—。下游：`array`、`iostream`、`linux/errno.h`、`linux/xxhash.h`、`3031`、`memory`、`string`、`xxhash.h`。

### [`XXH32State`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp#L39) · class_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试 · `XXH32State`；代表操作：`XXH32State`、`reset`、`update`、`testDigest`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kernelState`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp#L40)|`struct xxh32_state`|`XXH32State` 的成员，承载 `struct xxh32_state`|3726|
|[`state`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp#L41)|`XXH32_state_t`|`XXH32State` 的成员，承载 `XXH32_state_t`|3726|

### [`XXH64State`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp#L72) · class_specifier

Zstandard 压缩工具链 / contrib / linux-kernel / 单元测试 · `XXH64State`；代表操作：`XXH64State`、`reset`、`update`、`testDigest`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kernelState`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp#L73)|`struct xxh64_state`|`XXH64State` 的成员，承载 `struct xxh64_state`|3726|
|[`state`](../../../mars/zstd/contrib/linux-kernel/test/XXHashUserlandTest.cpp#L74)|`XXH64_state_t`|`XXH64State` 的成员，承载 `XXH64_state_t`|3726|

## 3742 · [`mars/zstd/contrib/pzstd/ErrorHolder.h`](../../../mars/zstd/contrib/pzstd/ErrorHolder.h)

Zstandard 压缩工具链 / contrib / pzstd。上游：`3747`、`3753`。下游：`atomic`、`cassert`、`stdexcept`、`string`。

### [`ErrorHolder`](../../../mars/zstd/contrib/pzstd/ErrorHolder.h#L19) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd · `ErrorHolder`；代表操作：`ErrorHolder`、`hasError`、`setError`、`check`、`getError`、`~ErrorHolder`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`error_`](../../../mars/zstd/contrib/pzstd/ErrorHolder.h#L20)|`std::atomic<bool>`|`ErrorHolder` 的成员，承载 `std::atomic<bool>`|3742|
|[`message_`](../../../mars/zstd/contrib/pzstd/ErrorHolder.h#L21)|`std::string`|`ErrorHolder` 的成员，承载 `std::string`|3742|

## 3743 · [`mars/zstd/contrib/pzstd/Logging.h`](../../../mars/zstd/contrib/pzstd/Logging.h)

Zstandard 压缩工具链 / contrib / pzstd。上游：`3747`。下游：`cstdio`、`mutex`。

### [`Logger`](../../../mars/zstd/contrib/pzstd/Logging.h#L21) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd · `Logger`；代表操作：`Logger`、`logsAt`、`operator()`、`update`、`clear`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex_`](../../../mars/zstd/contrib/pzstd/Logging.h#L22)|`std::mutex`|`Logger` 的成员，承载 `std::mutex`|3743|
|[`out_`](../../../mars/zstd/contrib/pzstd/Logging.h#L23)|`FILE*`|`Logger` 的成员，承载 `FILE*`|3743|
|[`level_`](../../../mars/zstd/contrib/pzstd/Logging.h#L24)|`int`|`Logger` 的成员，承载 `int`|3743|
|[`lastUpdate_`](../../../mars/zstd/contrib/pzstd/Logging.h#L27)|`Clock::time_point`|`Logger` 的成员，承载 `Clock::time_point`|3743|
|[`refreshRate_`](../../../mars/zstd/contrib/pzstd/Logging.h#L28)|`std::chrono::milliseconds`|`Logger` 的成员，承载 `std::chrono::milliseconds`|3743|

## 3745 · [`mars/zstd/contrib/pzstd/Options.h`](../../../mars/zstd/contrib/pzstd/Options.h)

Zstandard 压缩工具链 / contrib / pzstd。上游：`3744`、`3747`、`3753`。下游：`cstdint`、`3907`、`string`、`vector`。

### [`Options`](../../../mars/zstd/contrib/pzstd/Options.h#L21) · struct_specifier

Zstandard 压缩工具链 / contrib / pzstd · `Options`；代表操作：`Options`、`parse`、`determineParameters`、`getOutputFile`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`numThreads`](../../../mars/zstd/contrib/pzstd/Options.h#L24)|`unsigned`|`Options` 的成员，承载 `unsigned`|3745|
|[`maxWindowLog`](../../../mars/zstd/contrib/pzstd/Options.h#L25)|`unsigned`|`Options` 的成员，承载 `unsigned`|3745|
|[`compressionLevel`](../../../mars/zstd/contrib/pzstd/Options.h#L26)|`unsigned`|`Options` 的成员，承载 `unsigned`|3745|
|[`decompress`](../../../mars/zstd/contrib/pzstd/Options.h#L27)|`bool`|`Options` 的成员，承载 `bool`|3745|
|[`inputFiles`](../../../mars/zstd/contrib/pzstd/Options.h#L28)|`std::vector<std::string>`|`Options` 的成员，承载 `std::vector<std::string>`|3745|
|[`outputFile`](../../../mars/zstd/contrib/pzstd/Options.h#L29)|`std::string`|`Options` 的成员，承载 `std::string`|3745|
|[`overwrite`](../../../mars/zstd/contrib/pzstd/Options.h#L30)|`bool`|`Options` 的成员，承载 `bool`|3745|
|[`keepSource`](../../../mars/zstd/contrib/pzstd/Options.h#L31)|`bool`|`Options` 的成员，承载 `bool`|3745|
|[`writeMode`](../../../mars/zstd/contrib/pzstd/Options.h#L32)|`WriteMode`|`Options` 的成员，承载 `WriteMode`|3745|
|[`checksum`](../../../mars/zstd/contrib/pzstd/Options.h#L33)|`bool`|`Options` 的成员，承载 `bool`|3745|
|[`verbosity`](../../../mars/zstd/contrib/pzstd/Options.h#L34)|`int`|`Options` 的成员，承载 `int`|3745|

## 3747 · [`mars/zstd/contrib/pzstd/Pzstd.h`](../../../mars/zstd/contrib/pzstd/Pzstd.h)

Zstandard 压缩工具链 / contrib / pzstd。上游：`3746`、`3753`。下游：`cstddef`、`cstdint`、`3742`、`3743`、`3745`、`3760`、`3763`、`3764`、`3766`、`3767`、`3907`、`memory`。

### [`SharedState`](../../../mars/zstd/contrib/pzstd/Pzstd.h#L37) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd · `SharedState`；代表操作：`SharedState`、`~SharedState`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`log`](../../../mars/zstd/contrib/pzstd/Pzstd.h#L84)|`Logger`|`SharedState` 的成员，承载 `Logger`|3747|
|[`errorHolder`](../../../mars/zstd/contrib/pzstd/Pzstd.h#L85)|`ErrorHolder`|`SharedState` 的成员，承载 `ErrorHolder`|3747|
|[`cStreamPool`](../../../mars/zstd/contrib/pzstd/Pzstd.h#L86)|`std::unique_ptr<ResourcePool<ZSTD_CStream>>`|`SharedState` 的成员，承载 `std::unique_ptr<ResourcePool<ZSTD_CStream>>`|3747|
|[`dStreamPool`](../../../mars/zstd/contrib/pzstd/Pzstd.h#L87)|`std::unique_ptr<ResourcePool<ZSTD_DStream>>`|`SharedState` 的成员，承载 `std::unique_ptr<ResourcePool<ZSTD_DStream>>`|3747|

## 3750 · [`mars/zstd/contrib/pzstd/SkippableFrame.h`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h)

Zstandard 压缩工具链 / contrib / pzstd。上游：`3746`、`3749`。下游：`array`、`cstddef`、`cstdint`、`cstdio`、`3763`。

### [`SkippableFrame`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h#L37) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd · `SkippableFrame`；代表操作：`SkippableFrame`、`tryRead`、`data`、`frameSize`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`kSize`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h#L39)|`std::size_t`|`SkippableFrame` 的成员，承载 `std::size_t`|3750|
|[`frameSize_`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h#L42)|`std::uint32_t`|`SkippableFrame` 的成员，承载 `std::uint32_t`|3750|
|[`data_`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h#L43)|`std::array<std::uint8_t, kSize>`|`SkippableFrame` 的成员，承载 `std::array<std::uint8_t, kSize>`|3750|
|[`kSkippableFrameMagicNumber`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h#L44)|`std::uint32_t`|`SkippableFrame` 的成员，承载 `std::uint32_t`|3750|
|[`kFrameContentsSize`](../../../mars/zstd/contrib/pzstd/SkippableFrame.h#L46)|`std::uint32_t`|`SkippableFrame` 的成员，承载 `std::uint32_t`|3750|

## 3760 · [`mars/zstd/contrib/pzstd/utils/Buffer.h`](../../../mars/zstd/contrib/pzstd/utils/Buffer.h)

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具。上游：`3747`。下游：`array`、`cstddef`、`memory`、`utils/Range.h`。

### [`Buffer`](../../../mars/zstd/contrib/pzstd/utils/Buffer.h#L27) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `Buffer`；代表操作：`delete_buffer`、`Buffer`、`splitAt`、`advance`、`subtract`、`range`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer_`](../../../mars/zstd/contrib/pzstd/utils/Buffer.h#L28)|`std::shared_ptr<unsigned char>`|`Buffer` 的成员，承载 `std::shared_ptr<unsigned char>`|3760|
|[`range_`](../../../mars/zstd/contrib/pzstd/utils/Buffer.h#L29)|`MutableByteRange`|`Buffer` 的成员，承载 `MutableByteRange`|3760|

## 3763 · [`mars/zstd/contrib/pzstd/utils/Range.h`](../../../mars/zstd/contrib/pzstd/utils/Range.h)

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具。上游：`3746`、`3747`、`3749`、`3750`。下游：`cstddef`、`cstring`、`stdexcept`、`string`、`type_traits`、`utils/Likely.h`。

### [`IsCharPointer`](../../../mars/zstd/contrib/pzstd/utils/Range.h#L32) · struct_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `IsCharPointer`；代表操作：—。

### [`IsCharPointer<char*>`](../../../mars/zstd/contrib/pzstd/utils/Range.h#L35) · struct_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `IsCharPointer<char*>`；代表操作：—。

### [`IsCharPointer<const char*>`](../../../mars/zstd/contrib/pzstd/utils/Range.h#L40) · struct_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `IsCharPointer<const char*>`；代表操作：—。

### [`Range`](../../../mars/zstd/contrib/pzstd/utils/Range.h#L48) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `Range`；代表操作：`Range`、`size`、`empty`、`data`、`begin`、`end`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`b_`](../../../mars/zstd/contrib/pzstd/utils/Range.h#L49)|`Iter`|`Range` 的成员，承载 `Iter`|3763|
|[`e_`](../../../mars/zstd/contrib/pzstd/utils/Range.h#L50)|`Iter`|`Range` 的成员，承载 `Iter`|3763|

## 3764 · [`mars/zstd/contrib/pzstd/utils/ResourcePool.h`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h)

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具。上游：`3747`。下游：`cassert`、`functional`、`memory`、`mutex`、`vector`。

### [`ResourcePool`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L31) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `ResourcePool`；代表操作：`ResourcePool`、`get`、`~ResourcePool`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex_`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L39)|`std::mutex`|`ResourcePool` 的成员，承载 `std::mutex`|3764|
|[`factory_`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L40)|`Factory`|`ResourcePool` 的成员，承载 `Factory`|3764|
|[`free_`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L41)|`Free`|`ResourcePool` 的成员，承载 `Free`|3764|
|[`resources_`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L42)|`std::vector<T*>`|`ResourcePool` 的成员，承载 `std::vector<T*>`|3764|
|[`inUse_`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L43)|`unsigned`|`ResourcePool` 的成员，承载 `unsigned`|3764|

### [`ResourcePool.Deleter`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L79) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `ResourcePool.Deleter`；代表操作：`Deleter`、`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pool_`](../../../mars/zstd/contrib/pzstd/utils/ResourcePool.h#L80)|`ResourcePool*`|`ResourcePool.Deleter` 的成员，承载 `ResourcePool*`|3764|

## 3765 · [`mars/zstd/contrib/pzstd/utils/ScopeGuard.h`](../../../mars/zstd/contrib/pzstd/utils/ScopeGuard.h)

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具。上游：`3744`、`3746`。下游：`utility`。

### [`ScopeGuard`](../../../mars/zstd/contrib/pzstd/utils/ScopeGuard.h#L26) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `ScopeGuard`；代表操作：`ScopeGuard`、`dismiss`、`~ScopeGuard`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function`](../../../mars/zstd/contrib/pzstd/utils/ScopeGuard.h#L27)|`Function`|`ScopeGuard` 的成员，承载 `Function`|3765|
|[`dismissed`](../../../mars/zstd/contrib/pzstd/utils/ScopeGuard.h#L28)|`bool`|`ScopeGuard` 的成员，承载 `bool`|3765|

## 3766 · [`mars/zstd/contrib/pzstd/utils/ThreadPool.h`](../../../mars/zstd/contrib/pzstd/utils/ThreadPool.h)

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具。上游：`3746`、`3747`。下游：`cstddef`、`functional`、`thread`、`utils/WorkQueue.h`、`vector`。

### [`ThreadPool`](../../../mars/zstd/contrib/pzstd/utils/ThreadPool.h#L20) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `ThreadPool`；代表操作：`ThreadPool`、`~ThreadPool`、`add`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`threads_`](../../../mars/zstd/contrib/pzstd/utils/ThreadPool.h#L21)|`std::vector<std::thread>`|`ThreadPool` 的成员，承载 `std::vector<std::thread>`|3766|
|[`tasks_`](../../../mars/zstd/contrib/pzstd/utils/ThreadPool.h#L23)|`WorkQueue<std::function<void()>>`|`ThreadPool` 的成员，承载 `WorkQueue<std::function<void()>>`|3766|

## 3767 · [`mars/zstd/contrib/pzstd/utils/WorkQueue.h`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h)

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具。上游：`3746`、`3747`。下游：`atomic`、`cassert`、`condition_variable`、`cstddef`、`functional`、`mutex`、`queue`、`utils/Buffer.h`。

### [`WorkQueue`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L25) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `WorkQueue`；代表操作：`full`、`WorkQueue`、`push`、`pop`、`setMaxSize`、`finish`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L27)|`std::mutex`|`WorkQueue` 的成员，承载 `std::mutex`|3767|
|[`readerCv_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L28)|`std::condition_variable`|`WorkQueue` 的成员，承载 `std::condition_variable`|3767|
|[`writerCv_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L29)|`std::condition_variable`|`WorkQueue` 的成员，承载 `std::condition_variable`|3767|
|[`finishCv_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L30)|`std::condition_variable`|`WorkQueue` 的成员，承载 `std::condition_variable`|3767|
|[`queue_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L32)|`std::queue<T>`|`WorkQueue` 的成员，承载 `std::queue<T>`|3767|
|[`done_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L33)|`bool`|`WorkQueue` 的成员，承载 `bool`|3767|
|[`maxSize_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L34)|`std::size_t`|`WorkQueue` 的成员，承载 `std::size_t`|3767|

### [`BufferWorkQueue`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L142) · class_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 · `BufferWorkQueue`；代表操作：`BufferWorkQueue`、`push`、`pop`、`setMaxSize`、`finish`、`size`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`queue_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L143)|`WorkQueue<Buffer>`|`BufferWorkQueue` 的成员，承载 `WorkQueue<Buffer>`|3767|
|[`size_`](../../../mars/zstd/contrib/pzstd/utils/WorkQueue.h#L144)|`std::atomic<std::size_t>`|`BufferWorkQueue` 的成员，承载 `std::atomic<std::size_t>`|3767|

## 3774 · [`mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp`](../../../mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp)

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 / 单元测试。上游：—。下游：`iostream`、`3031`、`memory`、`mutex`、`thread`、`utils/Buffer.h`、`utils/WorkQueue.h`、`vector`。

### [`Popper`](../../../mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp#L23) · struct_specifier

Zstandard 压缩工具链 / contrib / pzstd / 辅助工具 / 单元测试 · `Popper`；代表操作：`operator()`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`queue`](../../../mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp#L24)|`WorkQueue<int>*`|`Popper` 的成员，承载 `WorkQueue<int>*`|3774|
|[`results`](../../../mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp#L25)|`int*`|`Popper` 的成员，承载 `int*`|3774|
|[`mutex`](../../../mars/zstd/contrib/pzstd/utils/test/WorkQueueTest.cpp#L26)|`std::mutex*`|`Popper` 的成员，承载 `std::mutex*`|3774|

## 3776 · [`mars/zstd/contrib/seekable_format/examples/parallel_compression.c`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c)

Zstandard 压缩工具链 / contrib / seekable_format / 使用示例。上游：—。下游：`3907`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`unistd.h`、`windows.h`、`xxhash.h`、`zstd_errors.h`、`zstd_seekable.h`。

### [`job`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L94) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format / 使用示例 · `job`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`src`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L95)|`void*`|`job` 的成员，承载 `void*`|3776|
|[`srcSize`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L96)|`size_t`|`job` 的成员，承载 `size_t`|3776|
|[`dst`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L97)|`void*`|`job` 的成员，承载 `void*`|3776|
|[`dstSize`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L98)|`size_t`|`job` 的成员，承载 `size_t`|3776|
|[`checksum`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L100)|`unsigned`|`job` 的成员，承载 `unsigned`|3776|
|[`compressionLevel`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L102)|`int`|`job` 的成员，承载 `int`|3776|
|[`done`](../../../mars/zstd/contrib/seekable_format/examples/parallel_compression.c#L103)|`int`|`job` 的成员，承载 `int`|3776|

## 3777 · [`mars/zstd/contrib/seekable_format/examples/parallel_processing.c`](../../../mars/zstd/contrib/seekable_format/examples/parallel_processing.c)

Zstandard 压缩工具链 / contrib / seekable_format / 使用示例。上游：—。下游：`errno.h`、`3907`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`unistd.h`、`windows.h`、`zstd_errors.h`、`zstd_seekable.h`。

### [`sum_job`](../../../mars/zstd/contrib/seekable_format/examples/parallel_processing.c#L100) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format / 使用示例 · `sum_job`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fname`](../../../mars/zstd/contrib/seekable_format/examples/parallel_processing.c#L101)|`char*`|`sum_job` 的成员，承载 `char*`|3777|
|[`sum`](../../../mars/zstd/contrib/seekable_format/examples/parallel_processing.c#L102)|`unsigned long long`|`sum_job` 的成员，承载 `unsigned long long`|3777|
|[`frameNb`](../../../mars/zstd/contrib/seekable_format/examples/parallel_processing.c#L103)|`unsigned`|`sum_job` 的成员，承载 `unsigned`|3777|
|[`done`](../../../mars/zstd/contrib/seekable_format/examples/parallel_processing.c#L104)|`int`|`sum_job` 的成员，承载 `int`|3777|

## 3781 · [`mars/zstd/contrib/seekable_format/zstd_seekable.h`](../../../mars/zstd/contrib/seekable_format/zstd_seekable.h) †

Zstandard 压缩工具链 / contrib / seekable_format。上游：`3783`、`3784`。下游：`3907`、`stdio.h`。

### [`ZSTD_seekable_customFile`](../../../mars/zstd/contrib/seekable_format/zstd_seekable.h#L183) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `ZSTD_seekable_customFile`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`opaque`](../../../mars/zstd/contrib/seekable_format/zstd_seekable.h#L184)|`void*`|`ZSTD_seekable_customFile` 的成员，承载 `void*`|3781|
|[`read`](../../../mars/zstd/contrib/seekable_format/zstd_seekable.h#L185)|`ZSTD_seekable_read*`|`ZSTD_seekable_customFile` 的成员，承载 `ZSTD_seekable_read*`|3781|
|[`seek`](../../../mars/zstd/contrib/seekable_format/zstd_seekable.h#L186)|`ZSTD_seekable_seek*`|`ZSTD_seekable_customFile` 的成员，承载 `ZSTD_seekable_seek*`|3781|

## 3783 · [`mars/zstd/contrib/seekable_format/zstdseek_compress.c`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c)

Zstandard 压缩工具链 / contrib / seekable_format。上游：—。下游：`assert.h`、`limits.h`、`3781`、`3907`、`mem.h`、`stdlib.h`、`xxhash.h`、`zstd_errors.h`。

### [`framelogEntry_t`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L39) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `framelogEntry_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cSize`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L40)|`U32`|`framelogEntry_t` 的成员，承载 `U32`|3783|
|[`dSize`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L41)|`U32`|`framelogEntry_t` 的成员，承载 `U32`|3783|
|[`checksum`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L42)|`U32`|`framelogEntry_t` 的成员，承载 `U32`|3783|

### [`ZSTD_frameLog_s`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L45) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `ZSTD_frameLog_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`entries`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L46)|`framelogEntry_t*`|`ZSTD_frameLog_s` 的成员，承载 `framelogEntry_t*`|3783|
|[`size`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L47)|`U32`|大小|3783|
|[`capacity`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L48)|`U32`|`ZSTD_frameLog_s` 的成员，承载 `U32`|3783|
|[`checksumFlag`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L50)|`int`|`ZSTD_frameLog_s` 的成员，承载 `int`|3783|
|[`seekTablePos`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L53)|`U32`|`ZSTD_frameLog_s` 的成员，承载 `U32`|3783|
|[`seekTableIndex`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L54)|`U32`|`ZSTD_frameLog_s` 的成员，承载 `U32`|3783|

### [`ZSTD_seekable_CStream_s`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L57) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `ZSTD_seekable_CStream_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cstream`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L58)|`ZSTD_CStream*`|`ZSTD_seekable_CStream_s` 的成员，承载 `ZSTD_CStream*`|3783|
|[`framelog`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L59)|`ZSTD_frameLog`|`ZSTD_seekable_CStream_s` 的成员，承载 `ZSTD_frameLog`|3783|
|[`frameCSize`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L61)|`U32`|`ZSTD_seekable_CStream_s` 的成员，承载 `U32`|3783|
|[`frameDSize`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L62)|`U32`|`ZSTD_seekable_CStream_s` 的成员，承载 `U32`|3783|
|[`xxhState`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L64)|`XXH64_state_t`|`ZSTD_seekable_CStream_s` 的成员，承载 `XXH64_state_t`|3783|
|[`maxFrameSize`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L66)|`U32`|`ZSTD_seekable_CStream_s` 的成员，承载 `U32`|3783|
|[`writingSeekTable`](../../../mars/zstd/contrib/seekable_format/zstdseek_compress.c#L68)|`int`|`ZSTD_seekable_CStream_s` 的成员，承载 `int`|3783|

## 3784 · [`mars/zstd/contrib/seekable_format/zstdseek_decompress.c`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c)

Zstandard 压缩工具链 / contrib / seekable_format。上游：—。下游：`assert.h`、`limits.h`、`3781`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`windows.h`、`xxhash.h`、`zstd_errors.h`。

### [`buffWrapper_t`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L105) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `buffWrapper_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L106)|`void*`|`buffWrapper_t` 的成员，承载 `void*`|3784|
|[`size`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L107)|`size_t`|大小|3784|
|[`pos`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L108)|`size_t`|`buffWrapper_t` 的成员，承载 `size_t`|3784|

### [`seekEntry_t`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L143) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `seekEntry_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cOffset`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L144)|`U64`|`seekEntry_t` 的成员，承载 `U64`|3784|
|[`dOffset`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L145)|`U64`|`seekEntry_t` 的成员，承载 `U64`|3784|
|[`checksum`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L146)|`U32`|`seekEntry_t` 的成员，承载 `U32`|3784|

### [`seekTable_t`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L149) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `seekTable_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`entries`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L150)|`seekEntry_t*`|`seekTable_t` 的成员，承载 `seekEntry_t*`|3784|
|[`tableLen`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L151)|`size_t`|`seekTable_t` 的成员，承载 `size_t`|3784|
|[`checksumFlag`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L153)|`int`|`seekTable_t` 的成员，承载 `int`|3784|

### [`ZSTD_seekable_s`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L158) · struct_specifier

Zstandard 压缩工具链 / contrib / seekable_format · `ZSTD_seekable_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dstream`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L159)|`ZSTD_DStream*`|`ZSTD_seekable_s` 的成员，承载 `ZSTD_DStream*`|3784|
|[`seekTable`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L160)|`seekTable_t`|`ZSTD_seekable_s` 的成员，承载 `seekTable_t`|3784|
|[`src`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L161)|`ZSTD_seekable_customFile`|`ZSTD_seekable_s` 的成员，承载 `ZSTD_seekable_customFile`|3784|
|[`decompressedOffset`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L163)|`U64`|`ZSTD_seekable_s` 的成员，承载 `U64`|3784|
|[`curFrame`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L164)|`U32`|`ZSTD_seekable_s` 的成员，承载 `U32`|3784|
|[`inBuff`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L166)|`BYTE`|`ZSTD_seekable_s` 的成员，承载 `BYTE`|3784|
|[`outBuff`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L167)|`BYTE`|`ZSTD_seekable_s` 的成员，承载 `BYTE`|3784|
|[`in`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L170)|`ZSTD_inBuffer`|`ZSTD_seekable_s` 的成员，承载 `ZSTD_inBuffer`|3784|
|[`buffWrapper`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L171)|`buffWrapper_t`|`ZSTD_seekable_s` 的成员，承载 `buffWrapper_t`|3784|
|[`xxhState`](../../../mars/zstd/contrib/seekable_format/zstdseek_decompress.c#L173)|`XXH64_state_t`|`ZSTD_seekable_s` 的成员，承载 `XXH64_state_t`|3784|

## 3791 · [`mars/zstd/contrib/single_file_decoder/examples/emscripten.c`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c) †

Zstandard 压缩工具链 / contrib / single_file_decoder / 使用示例。上游：—。下游：`../zstddeclib.c`、`GLES2/gl2.h`、`GLES2/gl2ext.h`、`emscripten/emscripten.h`、`emscripten/html5.h`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`vec2`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c#L341) · struct_specifier

Zstandard 压缩工具链 / contrib / single_file_decoder / 使用示例 · `vec2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`x`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c#L342)|`float`|`vec2` 的成员，承载 `float`|3791|
|[`y`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c#L343)|`float`|`vec2` 的成员，承载 `float`|3791|

### [`posTex2d`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c#L349) · struct_specifier

Zstandard 压缩工具链 / contrib / single_file_decoder / 使用示例 · `posTex2d`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pos`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c#L350)|`struct vec2`|`posTex2d` 的成员，承载 `struct vec2`|3791|
|[`uv0`](../../../mars/zstd/contrib/single_file_decoder/examples/emscripten.c#L351)|`struct vec2`|`posTex2d` 的成员，承载 `struct vec2`|3791|

## 3801 · [`mars/zstd/doc/educational_decoder/zstd_decompress.c`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c)

Zstandard 压缩工具链 / 使用文档 / educational_decoder。上游：—。下游：`3802`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`ostream_t`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L66) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `ostream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L67)|`u8*`|`ostream_t` 的成员，承载 `u8*`|3801|
|[`len`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L68)|`size_t`|`ostream_t` 的成员，承载 `size_t`|3801|

### [`istream_t`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L71) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `istream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ptr`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L72)|`u8*`|`istream_t` 的成员，承载 `u8*`|3801|
|[`len`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L73)|`size_t`|`istream_t` 的成员，承载 `size_t`|3801|
|[`bit_offset`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L76)|`int`|`istream_t` 的成员，承载 `int`|3801|

### [`HUF_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L143) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `HUF_dtable`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbols`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L144)|`u8*`|`HUF_dtable` 的成员，承载 `u8*`|3801|
|[`num_bits`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L145)|`u8*`|`HUF_dtable` 的成员，承载 `u8*`|3801|
|[`max_bits`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L146)|`int`|`HUF_dtable` 的成员，承载 `int`|3801|

### [`FSE_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L192) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `FSE_dtable`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbols`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L193)|`u8*`|`FSE_dtable` 的成员，承载 `u8*`|3801|
|[`num_bits`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L194)|`u8*`|`FSE_dtable` 的成员，承载 `u8*`|3801|
|[`new_state_base`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L195)|`u16*`|`FSE_dtable` 的成员，承载 `u16*`|3801|
|[`accuracy_log`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L196)|`int`|`FSE_dtable` 的成员，承载 `int`|3801|

### [`frame_header_t`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L253) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `frame_header_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`window_size`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L256)|`size_t`|`frame_header_t` 的成员，承载 `size_t`|3801|
|[`frame_content_size`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L258)|`size_t`|`frame_header_t` 的成员，承载 `size_t`|3801|
|[`dictionary_id`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L261)|`u32`|`frame_header_t` 的成员，承载 `u32`|3801|
|[`content_checksum_flag`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L264)|`int`|`frame_header_t` 的成员，承载 `int`|3801|
|[`single_segment_flag`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L266)|`int`|`frame_header_t` 的成员，承载 `int`|3801|

### [`frame_context_t`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L270) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `frame_context_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`header`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L271)|`frame_header_t`|`frame_context_t` 的成员，承载 `frame_header_t`|3801|
|[`current_total_output`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L275)|`size_t`|`frame_context_t` 的成员，承载 `size_t`|3801|
|[`dict_content`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L277)|`u8*`|`frame_context_t` 的成员，承载 `u8*`|3801|
|[`dict_content_len`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L278)|`size_t`|`frame_context_t` 的成员，承载 `size_t`|3801|
|[`literals_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L282)|`HUF_dtable`|`frame_context_t` 的成员，承载 `HUF_dtable`|3801|
|[`ll_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L283)|`FSE_dtable`|`frame_context_t` 的成员，承载 `FSE_dtable`|3801|
|[`ml_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L284)|`FSE_dtable`|`frame_context_t` 的成员，承载 `FSE_dtable`|3801|
|[`of_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L285)|`FSE_dtable`|`frame_context_t` 的成员，承载 `FSE_dtable`|3801|
|[`previous_offsets`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L288)|`u64`|`frame_context_t` 的成员，承载 `u64`|3801|

### [`dictionary_s`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L293) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `dictionary_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`literals_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L295)|`HUF_dtable`|`dictionary_s` 的成员，承载 `HUF_dtable`|3801|
|[`ll_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L296)|`FSE_dtable`|`dictionary_s` 的成员，承载 `FSE_dtable`|3801|
|[`ml_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L297)|`FSE_dtable`|`dictionary_s` 的成员，承载 `FSE_dtable`|3801|
|[`of_dtable`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L298)|`FSE_dtable`|`dictionary_s` 的成员，承载 `FSE_dtable`|3801|
|[`content`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L301)|`u8*`|内容|3801|
|[`content_size`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L302)|`size_t`|`dictionary_s` 的成员，承载 `size_t`|3801|
|[`previous_offsets`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L305)|`u64`|`dictionary_s` 的成员，承载 `u64`|3801|
|[`dictionary_id`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L307)|`u32`|`dictionary_s` 的成员，承载 `u32`|3801|

### [`sequence_command_t`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L312) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `sequence_command_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`literal_length`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L313)|`u32`|`sequence_command_t` 的成员，承载 `u32`|3801|
|[`match_length`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L314)|`u32`|`sequence_command_t` 的成员，承载 `u32`|3801|
|[`offset`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L315)|`u32`|`sequence_command_t` 的成员，承载 `u32`|3801|

### [`sequence_states_t`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L938) · struct_specifier

Zstandard 压缩工具链 / 使用文档 / educational_decoder · `sequence_states_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ll_table`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L939)|`FSE_dtable`|`sequence_states_t` 的成员，承载 `FSE_dtable`|3801|
|[`of_table`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L940)|`FSE_dtable`|`sequence_states_t` 的成员，承载 `FSE_dtable`|3801|
|[`ml_table`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L941)|`FSE_dtable`|`sequence_states_t` 的成员，承载 `FSE_dtable`|3801|
|[`ll_state`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L943)|`u16`|`sequence_states_t` 的成员，承载 `u16`|3801|
|[`of_state`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L944)|`u16`|`sequence_states_t` 的成员，承载 `u16`|3801|
|[`ml_state`](../../../mars/zstd/doc/educational_decoder/zstd_decompress.c#L945)|`u16`|`sequence_states_t` 的成员，承载 `u16`|3801|

## 3819 · [`mars/zstd/examples/multiple_simple_compression.c`](../../../mars/zstd/examples/multiple_simple_compression.c)

Zstandard 压缩工具链 / 使用示例。上游：`3815`。下游：`3816`、`3907`、`stdio.h`、`stdlib.h`、`string.h`。

### [`resources`](../../../mars/zstd/examples/multiple_simple_compression.c#L18) · struct_specifier

Zstandard 压缩工具链 / 使用示例 · `resources`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fBuffer`](../../../mars/zstd/examples/multiple_simple_compression.c#L19)|`void*`|`resources` 的成员，承载 `void*`|3819|
|[`cBuffer`](../../../mars/zstd/examples/multiple_simple_compression.c#L20)|`void*`|`resources` 的成员，承载 `void*`|3819|
|[`fBufferSize`](../../../mars/zstd/examples/multiple_simple_compression.c#L21)|`size_t`|`resources` 的成员，承载 `size_t`|3819|
|[`cBufferSize`](../../../mars/zstd/examples/multiple_simple_compression.c#L22)|`size_t`|`resources` 的成员，承载 `size_t`|3819|
|[`cctx`](../../../mars/zstd/examples/multiple_simple_compression.c#L23)|`ZSTD_CCtx*`|`resources` 的成员，承载 `ZSTD_CCtx*`|3819|

## 3820 · [`mars/zstd/examples/multiple_streaming_compression.c`](../../../mars/zstd/examples/multiple_streaming_compression.c)

Zstandard 压缩工具链 / 使用示例。上游：`3815`。下游：`3816`、`3907`、`stdio.h`、`stdlib.h`、`string.h`。

### [`resources`](../../../mars/zstd/examples/multiple_streaming_compression.c#L23) · struct_specifier

Zstandard 压缩工具链 / 使用示例 · `resources`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffIn`](../../../mars/zstd/examples/multiple_streaming_compression.c#L24)|`void*`|`resources` 的成员，承载 `void*`|3820|
|[`buffOut`](../../../mars/zstd/examples/multiple_streaming_compression.c#L25)|`void*`|`resources` 的成员，承载 `void*`|3820|
|[`buffInSize`](../../../mars/zstd/examples/multiple_streaming_compression.c#L26)|`size_t`|`resources` 的成员，承载 `size_t`|3820|
|[`buffOutSize`](../../../mars/zstd/examples/multiple_streaming_compression.c#L27)|`size_t`|`resources` 的成员，承载 `size_t`|3820|
|[`cctx`](../../../mars/zstd/examples/multiple_streaming_compression.c#L28)|`ZSTD_CCtx*`|`resources` 的成员，承载 `ZSTD_CCtx*`|3820|

## 3829 · [`mars/zstd/lib/common/bitstream.h`](../../../mars/zstd/lib/common/bitstream.h) †

Zstandard 压缩工具链 / lib / 共享实现。上游：`3837`、`3838`。下游：`immintrin.h`、`intrinsics.h`、`3833`、`3836`、`3840`。

### [`BIT_CStream_t`](../../../mars/zstd/lib/common/bitstream.h#L74) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `BIT_CStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/common/bitstream.h#L75)|`size_t`|`BIT_CStream_t` 的成员，承载 `size_t`|3829|
|[`bitPos`](../../../mars/zstd/lib/common/bitstream.h#L76)|`unsigned`|`BIT_CStream_t` 的成员，承载 `unsigned`|3829|
|[`startPtr`](../../../mars/zstd/lib/common/bitstream.h#L77)|`char*`|`BIT_CStream_t` 的成员，承载 `char*`|3829|
|[`ptr`](../../../mars/zstd/lib/common/bitstream.h#L78)|`char*`|`BIT_CStream_t` 的成员，承载 `char*`|3829|
|[`endPtr`](../../../mars/zstd/lib/common/bitstream.h#L79)|`char*`|`BIT_CStream_t` 的成员，承载 `char*`|3829|

### [`BIT_DStream_t`](../../../mars/zstd/lib/common/bitstream.h#L107) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `BIT_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/common/bitstream.h#L108)|`size_t`|`BIT_DStream_t` 的成员，承载 `size_t`|3829|
|[`bitsConsumed`](../../../mars/zstd/lib/common/bitstream.h#L109)|`unsigned`|`BIT_DStream_t` 的成员，承载 `unsigned`|3829|
|[`ptr`](../../../mars/zstd/lib/common/bitstream.h#L110)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3829|
|[`start`](../../../mars/zstd/lib/common/bitstream.h#L111)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3829|
|[`limitPtr`](../../../mars/zstd/lib/common/bitstream.h#L112)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3829|

## 3831 · [`mars/zstd/lib/common/cpu.h`](../../../mars/zstd/lib/common/cpu.h) †

Zstandard 压缩工具链 / lib / 共享实现。上游：—。下游：`intrin.h`、`3840`、`string.h`。

### [`ZSTD_cpuid_t`](../../../mars/zstd/lib/common/cpu.h#L27) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `ZSTD_cpuid_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`f1c`](../../../mars/zstd/lib/common/cpu.h#L28)|`U32`|`ZSTD_cpuid_t` 的成员，承载 `U32`|3831|
|[`f1d`](../../../mars/zstd/lib/common/cpu.h#L29)|`U32`|`ZSTD_cpuid_t` 的成员，承载 `U32`|3831|
|[`f7b`](../../../mars/zstd/lib/common/cpu.h#L30)|`U32`|`ZSTD_cpuid_t` 的成员，承载 `U32`|3831|
|[`f7c`](../../../mars/zstd/lib/common/cpu.h#L31)|`U32`|`ZSTD_cpuid_t` 的成员，承载 `U32`|3831|

## 3837 · [`mars/zstd/lib/common/fse.h`](../../../mars/zstd/lib/common/fse.h) †

Zstandard 压缩工具链 / lib / 共享实现。上游：`3834`、`3838`、`3849`。下游：`3829`、`stddef.h`。

### [`FSE_CState_t`](../../../mars/zstd/lib/common/fse.h#L402) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `FSE_CState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/zstd/lib/common/fse.h#L403)|`ptrdiff_t`|`FSE_CState_t` 的成员，承载 `ptrdiff_t`|3837|
|[`stateTable`](../../../mars/zstd/lib/common/fse.h#L404)|`void*`|`FSE_CState_t` 的成员，承载 `void*`|3837|
|[`symbolTT`](../../../mars/zstd/lib/common/fse.h#L405)|`void*`|`FSE_CState_t` 的成员，承载 `void*`|3837|
|[`stateLog`](../../../mars/zstd/lib/common/fse.h#L406)|`unsigned`|`FSE_CState_t` 的成员，承载 `unsigned`|3837|

### [`FSE_DState_t`](../../../mars/zstd/lib/common/fse.h#L461) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `FSE_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/common/fse.h#L462)|`size_t`|`FSE_DState_t` 的成员，承载 `size_t`|3837|
|[`table`](../../../mars/zstd/lib/common/fse.h#L463)|`void*`|`FSE_DState_t` 的成员，承载 `void*`|3837|

### [`FSE_symbolCompressionTransform`](../../../mars/zstd/lib/common/fse.h#L530) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `FSE_symbolCompressionTransform`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deltaFindState`](../../../mars/zstd/lib/common/fse.h#L531)|`int`|`FSE_symbolCompressionTransform` 的成员，承载 `int`|3837|
|[`deltaNbBits`](../../../mars/zstd/lib/common/fse.h#L532)|`U32`|`FSE_symbolCompressionTransform` 的成员，承载 `U32`|3837|

### [`FSE_DTableHeader`](../../../mars/zstd/lib/common/fse.h#L608) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `FSE_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/common/fse.h#L609)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3837|
|[`fastMode`](../../../mars/zstd/lib/common/fse.h#L610)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3837|

### [`FSE_decode_t`](../../../mars/zstd/lib/common/fse.h#L613) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `FSE_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/common/fse.h#L614)|`unsigned short`|`FSE_decode_t` 的成员，承载 `unsigned short`|3837|
|[`symbol`](../../../mars/zstd/lib/common/fse.h#L615)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3837|
|[`nbBits`](../../../mars/zstd/lib/common/fse.h#L616)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3837|

## 3840 · [`mars/zstd/lib/common/mem.h`](../../../mars/zstd/lib/common/mem.h) †

Zstandard 压缩工具链 / lib / 共享实现。上游：`3829`、`3831`、`3834`、`3839`、`3849`。下游：`intrin.h`、`limits.h`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`。

### [`unalign16`](../../../mars/zstd/lib/common/mem.h#L236) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalign16`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L236)|`U16`|`unalign16` 的成员，承载 `U16`|3840|

### [`unalign32`](../../../mars/zstd/lib/common/mem.h#L237) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalign32`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L238)|`U32`|`unalign32` 的成员，承载 `U32`|3840|

### [`unalign64`](../../../mars/zstd/lib/common/mem.h#L240) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalign64`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L241)|`U64`|`unalign64` 的成员，承载 `U64`|3840|

### [`unalignArch`](../../../mars/zstd/lib/common/mem.h#L243) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalignArch`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L244)|`size_t`|`unalignArch` 的成员，承载 `size_t`|3840|

### [`unalign16`](../../../mars/zstd/lib/common/mem.h#L248) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalign16`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L249)|`U16`|`unalign16` 的成员，承载 `U16`|3840|

### [`unalign32`](../../../mars/zstd/lib/common/mem.h#L251) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalign32`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L252)|`U32`|`unalign32` 的成员，承载 `U32`|3840|

### [`unalign64`](../../../mars/zstd/lib/common/mem.h#L254) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalign64`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L255)|`U64`|`unalign64` 的成员，承载 `U64`|3840|

### [`unalignArch`](../../../mars/zstd/lib/common/mem.h#L257) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalignArch`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`v`](../../../mars/zstd/lib/common/mem.h#L258)|`size_t`|`unalignArch` 的成员，承载 `size_t`|3840|

## 3841 · [`mars/zstd/lib/common/pool.c`](../../../mars/zstd/lib/common/pool.c)

Zstandard 压缩工具链 / lib / 共享实现。上游：—。下游：`3833`、`3842`、`3844`、`3849`、`stddef.h`。

### [`POOL_job_s`](../../../mars/zstd/lib/common/pool.c#L29) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `POOL_job_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`function`](../../../mars/zstd/lib/common/pool.c#L30)|`POOL_function`|`POOL_job_s` 的成员，承载 `POOL_function`|3841|
|[`opaque`](../../../mars/zstd/lib/common/pool.c#L31)|`void*`|`POOL_job_s` 的成员，承载 `void*`|3841|

### [`POOL_ctx_s`](../../../mars/zstd/lib/common/pool.c#L34) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `POOL_ctx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`customMem`](../../../mars/zstd/lib/common/pool.c#L35)|`ZSTD_customMem`|`POOL_ctx_s` 的成员，承载 `ZSTD_customMem`|3841|
|[`threads`](../../../mars/zstd/lib/common/pool.c#L37)|`ZSTD_pthread_t*`|`POOL_ctx_s` 的成员，承载 `ZSTD_pthread_t*`|3841|
|[`threadCapacity`](../../../mars/zstd/lib/common/pool.c#L38)|`size_t`|`POOL_ctx_s` 的成员，承载 `size_t`|3841|
|[`threadLimit`](../../../mars/zstd/lib/common/pool.c#L39)|`size_t`|`POOL_ctx_s` 的成员，承载 `size_t`|3841|
|[`queue`](../../../mars/zstd/lib/common/pool.c#L42)|`POOL_job*`|`POOL_ctx_s` 的成员，承载 `POOL_job*`|3841|
|[`queueHead`](../../../mars/zstd/lib/common/pool.c#L43)|`size_t`|`POOL_ctx_s` 的成员，承载 `size_t`|3841|
|[`queueTail`](../../../mars/zstd/lib/common/pool.c#L44)|`size_t`|`POOL_ctx_s` 的成员，承载 `size_t`|3841|
|[`queueSize`](../../../mars/zstd/lib/common/pool.c#L45)|`size_t`|`POOL_ctx_s` 的成员，承载 `size_t`|3841|
|[`numThreadsBusy`](../../../mars/zstd/lib/common/pool.c#L48)|`size_t`|`POOL_ctx_s` 的成员，承载 `size_t`|3841|
|[`queueEmpty`](../../../mars/zstd/lib/common/pool.c#L50)|`int`|`POOL_ctx_s` 的成员，承载 `int`|3841|
|[`queueMutex`](../../../mars/zstd/lib/common/pool.c#L53)|`ZSTD_pthread_mutex_t`|`POOL_ctx_s` 的成员，承载 `ZSTD_pthread_mutex_t`|3841|
|[`queuePushCond`](../../../mars/zstd/lib/common/pool.c#L55)|`ZSTD_pthread_cond_t`|`POOL_ctx_s` 的成员，承载 `ZSTD_pthread_cond_t`|3841|
|[`queuePopCond`](../../../mars/zstd/lib/common/pool.c#L57)|`ZSTD_pthread_cond_t`|`POOL_ctx_s` 的成员，承载 `ZSTD_pthread_cond_t`|3841|
|[`shutdown`](../../../mars/zstd/lib/common/pool.c#L59)|`int`|`POOL_ctx_s` 的成员，承载 `int`|3841|

### [`POOL_ctx_s`](../../../mars/zstd/lib/common/pool.c#L313) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `POOL_ctx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dummy`](../../../mars/zstd/lib/common/pool.c#L314)|`int`|`POOL_ctx_s` 的成员，承载 `int`|3841|

## 3844 · [`mars/zstd/lib/common/threading.h`](../../../mars/zstd/lib/common/threading.h) †

Zstandard 压缩工具链 / lib / 共享实现。上游：`3841`、`3843`。下游：`3833`、`pthread.h`、`windows.h`。

### [`ZSTD_pthread_t`](../../../mars/zstd/lib/common/threading.h#L63) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `ZSTD_pthread_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`handle`](../../../mars/zstd/lib/common/threading.h#L64)|`HANDLE`|`ZSTD_pthread_t` 的成员，承载 `HANDLE`|3844|
|[`arg`](../../../mars/zstd/lib/common/threading.h#L66)|`void*`|`ZSTD_pthread_t` 的成员，承载 `void*`|3844|

## 3845 · [`mars/zstd/lib/common/xxhash.c`](../../../mars/zstd/lib/common/xxhash.c) †

Zstandard 压缩工具链 / lib / 共享实现。上游：`0012`、`3846`。下游：`intrinsics.h`、`3846`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`。

### [`unalign`](../../../mars/zstd/lib/common/xxhash.c#L182) · union_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u32`](../../../mars/zstd/lib/common/xxhash.c#L183)|`U32`|`unalign` 的成员，承载 `U32`|3845|
|[`u64`](../../../mars/zstd/lib/common/xxhash.c#L184)|`U64`|`unalign` 的成员，承载 `U64`|3845|

## 3846 · [`mars/zstd/lib/common/xxhash.h`](../../../mars/zstd/lib/common/xxhash.h) †

Zstandard 压缩工具链 / lib / 共享实现。上游：`3845`、`3849`。下游：`3845`、`stddef.h`。

### [`XXH32_canonical_t`](../../../mars/zstd/lib/common/xxhash.h#L239) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `XXH32_canonical_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`digest`](../../../mars/zstd/lib/common/xxhash.h#L240)|`unsigned char`|`XXH32_canonical_t` 的成员，承载 `unsigned char`|3846|

### [`XXH64_canonical_t`](../../../mars/zstd/lib/common/xxhash.h#L242) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `XXH64_canonical_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`digest`](../../../mars/zstd/lib/common/xxhash.h#L243)|`unsigned char`|`XXH64_canonical_t` 的成员，承载 `unsigned char`|3846|

### [`XXH32_state_s`](../../../mars/zstd/lib/common/xxhash.h#L267) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `XXH32_state_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`total_len_32`](../../../mars/zstd/lib/common/xxhash.h#L268)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`large_len`](../../../mars/zstd/lib/common/xxhash.h#L269)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`v1`](../../../mars/zstd/lib/common/xxhash.h#L270)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`v2`](../../../mars/zstd/lib/common/xxhash.h#L271)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`v3`](../../../mars/zstd/lib/common/xxhash.h#L272)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`v4`](../../../mars/zstd/lib/common/xxhash.h#L273)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`mem32`](../../../mars/zstd/lib/common/xxhash.h#L274)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`memsize`](../../../mars/zstd/lib/common/xxhash.h#L275)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|
|[`reserved`](../../../mars/zstd/lib/common/xxhash.h#L276)|`unsigned`|`XXH32_state_s` 的成员，承载 `unsigned`|3846|

### [`XXH64_state_s`](../../../mars/zstd/lib/common/xxhash.h#L279) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `XXH64_state_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`total_len`](../../../mars/zstd/lib/common/xxhash.h#L280)|`unsigned long long`|`XXH64_state_s` 的成员，承载 `unsigned long long`|3846|
|[`v1`](../../../mars/zstd/lib/common/xxhash.h#L281)|`unsigned long long`|`XXH64_state_s` 的成员，承载 `unsigned long long`|3846|
|[`v2`](../../../mars/zstd/lib/common/xxhash.h#L282)|`unsigned long long`|`XXH64_state_s` 的成员，承载 `unsigned long long`|3846|
|[`v3`](../../../mars/zstd/lib/common/xxhash.h#L283)|`unsigned long long`|`XXH64_state_s` 的成员，承载 `unsigned long long`|3846|
|[`v4`](../../../mars/zstd/lib/common/xxhash.h#L284)|`unsigned long long`|`XXH64_state_s` 的成员，承载 `unsigned long long`|3846|
|[`mem64`](../../../mars/zstd/lib/common/xxhash.h#L285)|`unsigned long long`|`XXH64_state_s` 的成员，承载 `unsigned long long`|3846|
|[`memsize`](../../../mars/zstd/lib/common/xxhash.h#L286)|`unsigned`|`XXH64_state_s` 的成员，承载 `unsigned`|3846|
|[`reserved`](../../../mars/zstd/lib/common/xxhash.h#L287)|`unsigned`|`XXH64_state_s` 的成员，承载 `unsigned`|3846|

## 3849 · [`mars/zstd/lib/common/zstd_internal.h`](../../../mars/zstd/lib/common/zstd_internal.h) †

Zstandard 压缩工具链 / lib / 共享实现。上游：`3841`、`3847`。下游：`3830`、`3833`、`3836`、`3837`、`3839`、`3840`、`3846`、`3907`。

### [`seqDef_s`](../../../mars/zstd/lib/common/zstd_internal.h#L265) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `seqDef_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offset`](../../../mars/zstd/lib/common/zstd_internal.h#L266)|`U32`|`seqDef_s` 的成员，承载 `U32`|3849|
|[`litLength`](../../../mars/zstd/lib/common/zstd_internal.h#L267)|`U16`|`seqDef_s` 的成员，承载 `U16`|3849|
|[`matchLength`](../../../mars/zstd/lib/common/zstd_internal.h#L268)|`U16`|`seqDef_s` 的成员，承载 `U16`|3849|

### [`seqStore_t`](../../../mars/zstd/lib/common/zstd_internal.h#L271) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequencesStart`](../../../mars/zstd/lib/common/zstd_internal.h#L272)|`seqDef*`|`seqStore_t` 的成员，承载 `seqDef*`|3849|
|[`sequences`](../../../mars/zstd/lib/common/zstd_internal.h#L273)|`seqDef*`|`seqStore_t` 的成员，承载 `seqDef*`|3849|
|[`litStart`](../../../mars/zstd/lib/common/zstd_internal.h#L274)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3849|
|[`lit`](../../../mars/zstd/lib/common/zstd_internal.h#L275)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3849|
|[`llCode`](../../../mars/zstd/lib/common/zstd_internal.h#L276)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3849|
|[`mlCode`](../../../mars/zstd/lib/common/zstd_internal.h#L277)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3849|
|[`ofCode`](../../../mars/zstd/lib/common/zstd_internal.h#L278)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3849|
|[`maxNbSeq`](../../../mars/zstd/lib/common/zstd_internal.h#L279)|`size_t`|`seqStore_t` 的成员，承载 `size_t`|3849|
|[`maxNbLit`](../../../mars/zstd/lib/common/zstd_internal.h#L280)|`size_t`|`seqStore_t` 的成员，承载 `size_t`|3849|
|[`longLengthID`](../../../mars/zstd/lib/common/zstd_internal.h#L281)|`U32`|`seqStore_t` 的成员，承载 `U32`|3849|
|[`longLengthPos`](../../../mars/zstd/lib/common/zstd_internal.h#L282)|`U32`|`seqStore_t` 的成员，承载 `U32`|3849|

### [`ZSTD_frameSizeInfo`](../../../mars/zstd/lib/common/zstd_internal.h#L291) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `ZSTD_frameSizeInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`compressedSize`](../../../mars/zstd/lib/common/zstd_internal.h#L292)|`size_t`|`ZSTD_frameSizeInfo` 的成员，承载 `size_t`|3849|
|[`decompressedBound`](../../../mars/zstd/lib/common/zstd_internal.h#L293)|`unsigned long long`|`ZSTD_frameSizeInfo` 的成员，承载 `unsigned long long`|3849|

### [`blockProperties_t`](../../../mars/zstd/lib/common/zstd_internal.h#L338) · struct_specifier

Zstandard 压缩工具链 / lib / 共享实现 · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/common/zstd_internal.h#L339)|`blockType_e`|`blockProperties_t` 的成员，承载 `blockType_e`|3849|
|[`lastBlock`](../../../mars/zstd/lib/common/zstd_internal.h#L340)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3849|
|[`origSize`](../../../mars/zstd/lib/common/zstd_internal.h#L341)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3849|

## 3850 · [`mars/zstd/lib/compress/fse_compress.c`](../../../mars/zstd/lib/compress/fse_compress.c) †

Zstandard 压缩工具链 / lib / 压缩。上游：—。下游：`bitstream.h`、`compiler.h`、`debug.h`、`error_private.h`、`fse.h`、`3852`、`mem.h`、`stdlib.h`、`string.h`。

### [`fseWkspMax_t`](../../../mars/zstd/lib/compress/fse_compress.c#L778) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `fseWkspMax_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CTable_max`](../../../mars/zstd/lib/compress/fse_compress.c#L779)|`FSE_CTable`|`fseWkspMax_t` 的成员，承载 `FSE_CTable`|3850|
|[`scratchBuffer`](../../../mars/zstd/lib/compress/fse_compress.c#L780)|`BYTE`|`fseWkspMax_t` 的成员，承载 `BYTE`|3850|

## 3853 · [`mars/zstd/lib/compress/huf_compress.c`](../../../mars/zstd/lib/compress/huf_compress.c) †

Zstandard 压缩工具链 / lib / 压缩。上游：—。下游：`bitstream.h`、`compiler.h`、`error_private.h`、`fse.h`、`huf.h`、`3852`、`stdio.h`、`string.h`。

### [`HUF_CElt_s`](../../../mars/zstd/lib/compress/huf_compress.c#L133) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `HUF_CElt_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`val`](../../../mars/zstd/lib/compress/huf_compress.c#L134)|`U16`|`HUF_CElt_s` 的成员，承载 `U16`|3853|
|[`nbBits`](../../../mars/zstd/lib/compress/huf_compress.c#L135)|`BYTE`|`HUF_CElt_s` 的成员，承载 `BYTE`|3853|

### [`nodeElt_s`](../../../mars/zstd/lib/compress/huf_compress.c#L256) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `nodeElt_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../mars/zstd/lib/compress/huf_compress.c#L257)|`U32`|计数|3853|
|[`parent`](../../../mars/zstd/lib/compress/huf_compress.c#L258)|`U16`|`nodeElt_s` 的成员，承载 `U16`|3853|
|[`byte`](../../../mars/zstd/lib/compress/huf_compress.c#L259)|`BYTE`|`nodeElt_s` 的成员，承载 `BYTE`|3853|
|[`nbBits`](../../../mars/zstd/lib/compress/huf_compress.c#L260)|`BYTE`|`nodeElt_s` 的成员，承载 `BYTE`|3853|

### [`rankPos`](../../../mars/zstd/lib/compress/huf_compress.c#L357) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `rankPos`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base`](../../../mars/zstd/lib/compress/huf_compress.c#L358)|`U32`|`rankPos` 的成员，承载 `U32`|3853|
|[`current`](../../../mars/zstd/lib/compress/huf_compress.c#L359)|`U32`|`rankPos` 的成员，承载 `U32`|3853|

### [`HUF_compress_tables_t`](../../../mars/zstd/lib/compress/huf_compress.c#L719) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `HUF_compress_tables_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../mars/zstd/lib/compress/huf_compress.c#L720)|`unsigned`|计数|3853|
|[`CTable`](../../../mars/zstd/lib/compress/huf_compress.c#L721)|`HUF_CElt`|`HUF_compress_tables_t` 的成员，承载 `HUF_CElt`|3853|
|[`nodeTable`](../../../mars/zstd/lib/compress/huf_compress.c#L722)|`huffNodeTable`|`HUF_compress_tables_t` 的成员，承载 `huffNodeTable`|3853|

## 3854 · [`mars/zstd/lib/compress/zstd_compress.c`](../../../mars/zstd/lib/compress/zstd_compress.c) †

Zstandard 压缩工具链 / lib / 压缩。上游：—。下游：`cpu.h`、`fse.h`、`huf.h`、`limits.h`、`3852`、`3855`、`3857`、`3859`、`3862`、`3864`、`3866`、`3868`、`3870`、`mem.h`、`string.h`。

### [`ZSTD_CDict_s`](../../../mars/zstd/lib/compress/zstd_compress.c#L43) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_CDict_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictContent`](../../../mars/zstd/lib/compress/zstd_compress.c#L44)|`void*`|`ZSTD_CDict_s` 的成员，承载 `void*`|3854|
|[`dictContentSize`](../../../mars/zstd/lib/compress/zstd_compress.c#L45)|`size_t`|`ZSTD_CDict_s` 的成员，承载 `size_t`|3854|
|[`entropyWorkspace`](../../../mars/zstd/lib/compress/zstd_compress.c#L46)|`U32*`|`ZSTD_CDict_s` 的成员，承载 `U32*`|3854|
|[`workspace`](../../../mars/zstd/lib/compress/zstd_compress.c#L47)|`ZSTD_cwksp`|`ZSTD_CDict_s` 的成员，承载 `ZSTD_cwksp`|3854|
|[`matchState`](../../../mars/zstd/lib/compress/zstd_compress.c#L48)|`ZSTD_matchState_t`|`ZSTD_CDict_s` 的成员，承载 `ZSTD_matchState_t`|3854|
|[`cBlockState`](../../../mars/zstd/lib/compress/zstd_compress.c#L49)|`ZSTD_compressedBlockState_t`|`ZSTD_CDict_s` 的成员，承载 `ZSTD_compressedBlockState_t`|3854|
|[`customMem`](../../../mars/zstd/lib/compress/zstd_compress.c#L50)|`ZSTD_customMem`|`ZSTD_CDict_s` 的成员，承载 `ZSTD_customMem`|3854|
|[`dictID`](../../../mars/zstd/lib/compress/zstd_compress.c#L51)|`U32`|`ZSTD_CDict_s` 的成员，承载 `U32`|3854|
|[`compressionLevel`](../../../mars/zstd/lib/compress/zstd_compress.c#L52)|`int`|`ZSTD_CDict_s` 的成员，承载 `int`|3854|

## 3855 · [`mars/zstd/lib/compress/zstd_compress_internal.h`](../../../mars/zstd/lib/compress/zstd_compress_internal.h) †

Zstandard 压缩工具链 / lib / 压缩。上游：`3854`、`3857`、`3861`、`3862`、`3863`、`3864`、`3865`、`3866`、`3868`、`3869`、`3870`、`3871`。下游：`3860`、`3872`、`zstd_internal.h`。

### [`ZSTD_prefixDict_s`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L51) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_prefixDict_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dict`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L52)|`void*`|`ZSTD_prefixDict_s` 的成员，承载 `void*`|3855|
|[`dictSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L53)|`size_t`|`ZSTD_prefixDict_s` 的成员，承载 `size_t`|3855|
|[`dictContentType`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L54)|`ZSTD_dictContentType_e`|`ZSTD_prefixDict_s` 的成员，承载 `ZSTD_dictContentType_e`|3855|

### [`ZSTD_localDict`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L57) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_localDict`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictBuffer`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L58)|`void*`|`ZSTD_localDict` 的成员，承载 `void*`|3855|
|[`dict`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L59)|`void*`|`ZSTD_localDict` 的成员，承载 `void*`|3855|
|[`dictSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L60)|`size_t`|`ZSTD_localDict` 的成员，承载 `size_t`|3855|
|[`dictContentType`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L61)|`ZSTD_dictContentType_e`|`ZSTD_localDict` 的成员，承载 `ZSTD_dictContentType_e`|3855|
|[`cdict`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L62)|`ZSTD_CDict*`|`ZSTD_localDict` 的成员，承载 `ZSTD_CDict*`|3855|

### [`ZSTD_hufCTables_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L65) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_hufCTables_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`CTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L66)|`U32`|`ZSTD_hufCTables_t` 的成员，承载 `U32`|3855|
|[`repeatMode`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L67)|`HUF_repeat`|`ZSTD_hufCTables_t` 的成员，承载 `HUF_repeat`|3855|

### [`ZSTD_fseCTables_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L70) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_fseCTables_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offcodeCTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L71)|`FSE_CTable`|`ZSTD_fseCTables_t` 的成员，承载 `FSE_CTable`|3855|
|[`matchlengthCTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L72)|`FSE_CTable`|`ZSTD_fseCTables_t` 的成员，承载 `FSE_CTable`|3855|
|[`litlengthCTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L73)|`FSE_CTable`|`ZSTD_fseCTables_t` 的成员，承载 `FSE_CTable`|3855|
|[`offcode_repeatMode`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L74)|`FSE_repeat`|`ZSTD_fseCTables_t` 的成员，承载 `FSE_repeat`|3855|
|[`matchlength_repeatMode`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L75)|`FSE_repeat`|`ZSTD_fseCTables_t` 的成员，承载 `FSE_repeat`|3855|
|[`litlength_repeatMode`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L76)|`FSE_repeat`|`ZSTD_fseCTables_t` 的成员，承载 `FSE_repeat`|3855|

### [`ZSTD_entropyCTables_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L79) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_entropyCTables_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`huf`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L80)|`ZSTD_hufCTables_t`|`ZSTD_entropyCTables_t` 的成员，承载 `ZSTD_hufCTables_t`|3855|
|[`fse`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L81)|`ZSTD_fseCTables_t`|`ZSTD_entropyCTables_t` 的成员，承载 `ZSTD_fseCTables_t`|3855|

### [`ZSTD_match_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L84) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_match_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`off`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L85)|`U32`|`ZSTD_match_t` 的成员，承载 `U32`|3855|
|[`len`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L86)|`U32`|`ZSTD_match_t` 的成员，承载 `U32`|3855|

### [`ZSTD_optimal_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L89) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_optimal_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`price`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L90)|`int`|`ZSTD_optimal_t` 的成员，承载 `int`|3855|
|[`off`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L91)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3855|
|[`mlen`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L92)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3855|
|[`litlen`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L93)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3855|
|[`rep`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L94)|`U32`|`ZSTD_optimal_t` 的成员，承载 `U32`|3855|

### [`optState_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L99) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `optState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litFreq`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L101)|`unsigned*`|`optState_t` 的成员，承载 `unsigned*`|3855|
|[`litLengthFreq`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L102)|`unsigned*`|`optState_t` 的成员，承载 `unsigned*`|3855|
|[`matchLengthFreq`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L103)|`unsigned*`|`optState_t` 的成员，承载 `unsigned*`|3855|
|[`offCodeFreq`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L104)|`unsigned*`|`optState_t` 的成员，承载 `unsigned*`|3855|
|[`matchTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L105)|`ZSTD_match_t*`|`optState_t` 的成员，承载 `ZSTD_match_t*`|3855|
|[`priceTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L106)|`ZSTD_optimal_t*`|`optState_t` 的成员，承载 `ZSTD_optimal_t*`|3855|
|[`litSum`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L108)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`litLengthSum`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L109)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`matchLengthSum`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L110)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`offCodeSum`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L111)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`litSumBasePrice`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L112)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`litLengthSumBasePrice`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L113)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`matchLengthSumBasePrice`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L114)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`offCodeSumBasePrice`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L115)|`U32`|`optState_t` 的成员，承载 `U32`|3855|
|[`priceType`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L116)|`ZSTD_OptPrice_e`|`optState_t` 的成员，承载 `ZSTD_OptPrice_e`|3855|
|[`symbolCosts`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L117)|`ZSTD_entropyCTables_t*`|`optState_t` 的成员，承载 `ZSTD_entropyCTables_t*`|3855|
|[`literalCompressionMode`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L118)|`ZSTD_literalCompressionMode_e`|`optState_t` 的成员，承载 `ZSTD_literalCompressionMode_e`|3855|

### [`ZSTD_compressedBlockState_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L121) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_compressedBlockState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`entropy`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L122)|`ZSTD_entropyCTables_t`|`ZSTD_compressedBlockState_t` 的成员，承载 `ZSTD_entropyCTables_t`|3855|
|[`rep`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L123)|`U32`|`ZSTD_compressedBlockState_t` 的成员，承载 `U32`|3855|

### [`ZSTD_window_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L126) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_window_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nextSrc`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L127)|`BYTE*`|`ZSTD_window_t` 的成员，承载 `BYTE*`|3855|
|[`base`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L128)|`BYTE*`|`ZSTD_window_t` 的成员，承载 `BYTE*`|3855|
|[`dictBase`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L129)|`BYTE*`|`ZSTD_window_t` 的成员，承载 `BYTE*`|3855|
|[`dictLimit`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L130)|`U32`|`ZSTD_window_t` 的成员，承载 `U32`|3855|
|[`lowLimit`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L131)|`U32`|`ZSTD_window_t` 的成员，承载 `U32`|3855|

### [`ZSTD_matchState_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L135) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_matchState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`window`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L136)|`ZSTD_window_t`|`ZSTD_matchState_t` 的成员，承载 `ZSTD_window_t`|3855|
|[`loadedDictEnd`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L137)|`U32`|`ZSTD_matchState_t` 的成员，承载 `U32`|3855|
|[`nextToUpdate`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L144)|`U32`|`ZSTD_matchState_t` 的成员，承载 `U32`|3855|
|[`hashLog3`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L145)|`U32`|`ZSTD_matchState_t` 的成员，承载 `U32`|3855|
|[`hashTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L146)|`U32*`|`ZSTD_matchState_t` 的成员，承载 `U32*`|3855|
|[`hashTable3`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L147)|`U32*`|`ZSTD_matchState_t` 的成员，承载 `U32*`|3855|
|[`chainTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L148)|`U32*`|`ZSTD_matchState_t` 的成员，承载 `U32*`|3855|
|[`opt`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L149)|`optState_t`|`ZSTD_matchState_t` 的成员，承载 `optState_t`|3855|
|[`dictMatchState`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L150)|`ZSTD_matchState_t*`|`ZSTD_matchState_t` 的成员，承载 `ZSTD_matchState_t*`|3855|
|[`cParams`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L151)|`ZSTD_compressionParameters`|`ZSTD_matchState_t` 的成员，承载 `ZSTD_compressionParameters`|3855|

### [`ZSTD_blockState_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L154) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_blockState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`prevCBlock`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L155)|`ZSTD_compressedBlockState_t*`|`ZSTD_blockState_t` 的成员，承载 `ZSTD_compressedBlockState_t*`|3855|
|[`nextCBlock`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L156)|`ZSTD_compressedBlockState_t*`|`ZSTD_blockState_t` 的成员，承载 `ZSTD_compressedBlockState_t*`|3855|
|[`matchState`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L157)|`ZSTD_matchState_t`|`ZSTD_blockState_t` 的成员，承载 `ZSTD_matchState_t`|3855|

### [`ldmEntry_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L160) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ldmEntry_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offset`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L161)|`U32`|`ldmEntry_t` 的成员，承载 `U32`|3855|
|[`checksum`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L162)|`U32`|`ldmEntry_t` 的成员，承载 `U32`|3855|

### [`ldmState_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L165) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ldmState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`window`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L166)|`ZSTD_window_t`|`ldmState_t` 的成员，承载 `ZSTD_window_t`|3855|
|[`hashTable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L167)|`ldmEntry_t*`|`ldmState_t` 的成员，承载 `ldmEntry_t*`|3855|
|[`bucketOffsets`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L168)|`BYTE*`|`ldmState_t` 的成员，承载 `BYTE*`|3855|
|[`hashPower`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L169)|`U64`|`ldmState_t` 的成员，承载 `U64`|3855|

### [`ldmParams_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L173) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ldmParams_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`enableLdm`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L174)|`U32`|`ldmParams_t` 的成员，承载 `U32`|3855|
|[`hashLog`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L175)|`U32`|`ldmParams_t` 的成员，承载 `U32`|3855|
|[`bucketSizeLog`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L176)|`U32`|`ldmParams_t` 的成员，承载 `U32`|3855|
|[`minMatchLength`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L177)|`U32`|`ldmParams_t` 的成员，承载 `U32`|3855|
|[`hashRateLog`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L178)|`U32`|`ldmParams_t` 的成员，承载 `U32`|3855|
|[`windowLog`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L179)|`U32`|`ldmParams_t` 的成员，承载 `U32`|3855|

### [`rawSeq`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L182) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `rawSeq`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offset`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L183)|`U32`|`rawSeq` 的成员，承载 `U32`|3855|
|[`litLength`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L184)|`U32`|`rawSeq` 的成员，承载 `U32`|3855|
|[`matchLength`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L185)|`U32`|`rawSeq` 的成员，承载 `U32`|3855|

### [`rawSeqStore_t`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L188) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `rawSeqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`seq`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L189)|`rawSeq*`|帧序号|3855|
|[`pos`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L190)|`size_t`|`rawSeqStore_t` 的成员，承载 `size_t`|3855|
|[`size`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L191)|`size_t`|大小|3855|
|[`capacity`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L192)|`size_t`|`rawSeqStore_t` 的成员，承载 `size_t`|3855|

### [`SeqCollector`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L195) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `SeqCollector`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`collectSequences`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L196)|`int`|`SeqCollector` 的成员，承载 `int`|3855|
|[`seqStart`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L197)|`ZSTD_Sequence*`|`SeqCollector` 的成员，承载 `ZSTD_Sequence*`|3855|
|[`seqIndex`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L198)|`size_t`|`SeqCollector` 的成员，承载 `size_t`|3855|
|[`maxSequences`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L199)|`size_t`|`SeqCollector` 的成员，承载 `size_t`|3855|

### [`ZSTD_CCtx_params_s`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L202) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_CCtx_params_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`format`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L203)|`ZSTD_format_e`|`ZSTD_CCtx_params_s` 的成员，承载 `ZSTD_format_e`|3855|
|[`cParams`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L204)|`ZSTD_compressionParameters`|`ZSTD_CCtx_params_s` 的成员，承载 `ZSTD_compressionParameters`|3855|
|[`fParams`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L205)|`ZSTD_frameParameters`|`ZSTD_CCtx_params_s` 的成员，承载 `ZSTD_frameParameters`|3855|
|[`compressionLevel`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L207)|`int`|`ZSTD_CCtx_params_s` 的成员，承载 `int`|3855|
|[`forceWindow`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L208)|`int`|`ZSTD_CCtx_params_s` 的成员，承载 `int`|3855|
|[`targetCBlockSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L210)|`size_t`|`ZSTD_CCtx_params_s` 的成员，承载 `size_t`|3855|
|[`srcSizeHint`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L213)|`int`|`ZSTD_CCtx_params_s` 的成员，承载 `int`|3855|
|[`attachDictPref`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L217)|`ZSTD_dictAttachPref_e`|`ZSTD_CCtx_params_s` 的成员，承载 `ZSTD_dictAttachPref_e`|3855|
|[`literalCompressionMode`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L218)|`ZSTD_literalCompressionMode_e`|`ZSTD_CCtx_params_s` 的成员，承载 `ZSTD_literalCompressionMode_e`|3855|
|[`nbWorkers`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L221)|`int`|`ZSTD_CCtx_params_s` 的成员，承载 `int`|3855|
|[`jobSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L222)|`size_t`|`ZSTD_CCtx_params_s` 的成员，承载 `size_t`|3855|
|[`overlapLog`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L223)|`int`|`ZSTD_CCtx_params_s` 的成员，承载 `int`|3855|
|[`rsyncable`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L224)|`int`|`ZSTD_CCtx_params_s` 的成员，承载 `int`|3855|
|[`ldmParams`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L227)|`ldmParams_t`|`ZSTD_CCtx_params_s` 的成员，承载 `ldmParams_t`|3855|
|[`customMem`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L230)|`ZSTD_customMem`|`ZSTD_CCtx_params_s` 的成员，承载 `ZSTD_customMem`|3855|

### [`ZSTD_CCtx_s`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L233) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_CCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`stage`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L234)|`ZSTD_compressionStage_e`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_compressionStage_e`|3855|
|[`cParamsChanged`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L235)|`int`|`ZSTD_CCtx_s` 的成员，承载 `int`|3855|
|[`bmi2`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L237)|`int`|`ZSTD_CCtx_s` 的成员，承载 `int`|3855|
|[`requestedParams`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L239)|`ZSTD_CCtx_params`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_CCtx_params`|3855|
|[`appliedParams`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L240)|`ZSTD_CCtx_params`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_CCtx_params`|3855|
|[`dictID`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L241)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3855|
|[`workspace`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L243)|`ZSTD_cwksp`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_cwksp`|3855|
|[`blockSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L244)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`pledgedSrcSizePlusOne`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L245)|`unsigned long long`|`ZSTD_CCtx_s` 的成员，承载 `unsigned long long`|3855|
|[`consumedSrcSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L246)|`unsigned long long`|`ZSTD_CCtx_s` 的成员，承载 `unsigned long long`|3855|
|[`producedCSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L247)|`unsigned long long`|`ZSTD_CCtx_s` 的成员，承载 `unsigned long long`|3855|
|[`xxhState`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L248)|`XXH64_state_t`|`ZSTD_CCtx_s` 的成员，承载 `XXH64_state_t`|3855|
|[`customMem`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L249)|`ZSTD_customMem`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_customMem`|3855|
|[`staticSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L250)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`seqCollector`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L251)|`SeqCollector`|`ZSTD_CCtx_s` 的成员，承载 `SeqCollector`|3855|
|[`isFirstBlock`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L252)|`int`|`ZSTD_CCtx_s` 的成员，承载 `int`|3855|
|[`seqStore`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L254)|`seqStore_t`|`ZSTD_CCtx_s` 的成员，承载 `seqStore_t`|3855|
|[`ldmState`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L255)|`ldmState_t`|`ZSTD_CCtx_s` 的成员，承载 `ldmState_t`|3855|
|[`ldmSequences`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L256)|`rawSeq*`|`ZSTD_CCtx_s` 的成员，承载 `rawSeq*`|3855|
|[`maxNbLdmSequences`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L257)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`externSeqStore`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L258)|`rawSeqStore_t`|`ZSTD_CCtx_s` 的成员，承载 `rawSeqStore_t`|3855|
|[`blockState`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L259)|`ZSTD_blockState_t`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_blockState_t`|3855|
|[`entropyWorkspace`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L260)|`U32*`|`ZSTD_CCtx_s` 的成员，承载 `U32*`|3855|
|[`inBuff`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L263)|`char*`|`ZSTD_CCtx_s` 的成员，承载 `char*`|3855|
|[`inBuffSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L264)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`inToCompress`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L265)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`inBuffPos`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L266)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`inBuffTarget`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L267)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`outBuff`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L268)|`char*`|`ZSTD_CCtx_s` 的成员，承载 `char*`|3855|
|[`outBuffSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L269)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`outBuffContentSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L270)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`outBuffFlushedSize`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L271)|`size_t`|`ZSTD_CCtx_s` 的成员，承载 `size_t`|3855|
|[`streamStage`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L272)|`ZSTD_cStreamStage`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_cStreamStage`|3855|
|[`frameEnded`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L273)|`U32`|`ZSTD_CCtx_s` 的成员，承载 `U32`|3855|
|[`localDict`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L276)|`ZSTD_localDict`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_localDict`|3855|
|[`cdict`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L277)|`ZSTD_CDict*`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_CDict*`|3855|
|[`prefixDict`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L278)|`ZSTD_prefixDict`|`ZSTD_CCtx_s` 的成员，承载 `ZSTD_prefixDict`|3855|
|[`mtctx`](../../../mars/zstd/lib/compress/zstd_compress_internal.h#L282)|`ZSTDMT_CCtx*`|`ZSTD_CCtx_s` 的成员，承载 `ZSTDMT_CCtx*`|3855|

## 3860 · [`mars/zstd/lib/compress/zstd_cwksp.h`](../../../mars/zstd/lib/compress/zstd_cwksp.h) †

Zstandard 压缩工具链 / lib / 压缩。上游：`3855`。下游：`zstd_internal.h`。

### [`ZSTD_cwksp`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L137) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTD_cwksp`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`workspace`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L138)|`void*`|`ZSTD_cwksp` 的成员，承载 `void*`|3860|
|[`workspaceEnd`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L139)|`void*`|`ZSTD_cwksp` 的成员，承载 `void*`|3860|
|[`objectEnd`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L141)|`void*`|`ZSTD_cwksp` 的成员，承载 `void*`|3860|
|[`tableEnd`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L142)|`void*`|`ZSTD_cwksp` 的成员，承载 `void*`|3860|
|[`tableValidEnd`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L143)|`void*`|`ZSTD_cwksp` 的成员，承载 `void*`|3860|
|[`allocStart`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L144)|`void*`|`ZSTD_cwksp` 的成员，承载 `void*`|3860|
|[`allocFailed`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L146)|`int`|`ZSTD_cwksp` 的成员，承载 `int`|3860|
|[`workspaceOversizedDuration`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L147)|`int`|`ZSTD_cwksp` 的成员，承载 `int`|3860|
|[`phase`](../../../mars/zstd/lib/compress/zstd_cwksp.h#L148)|`ZSTD_cwksp_alloc_phase_e`|`ZSTD_cwksp` 的成员，承载 `ZSTD_cwksp_alloc_phase_e`|3860|

## 3869 · [`mars/zstd/lib/compress/zstd_opt.c`](../../../mars/zstd/lib/compress/zstd_opt.c) †

Zstandard 压缩工具链 / lib / 压缩。上游：—。下游：`3852`、`3855`、`3870`。

### [`repcodes_s`](../../../mars/zstd/lib/compress/zstd_opt.c#L900) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `repcodes_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rep`](../../../mars/zstd/lib/compress/zstd_opt.c#L901)|`U32`|`repcodes_s` 的成员，承载 `U32`|3869|

## 3871 · [`mars/zstd/lib/compress/zstdmt_compress.c`](../../../mars/zstd/lib/compress/zstdmt_compress.c) †

Zstandard 压缩工具链 / lib / 压缩。上游：—。下游：`limits.h`、`3855`、`3868`、`3872`、`mem.h`、`pool.h`、`stdio.h`、`string.h`、`sys/times.h`、`threading.h`、`unistd.h`。

### [`buffer_s`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L96) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `buffer_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L97)|`void*`|`buffer_s` 的成员，承载 `void*`|3871|
|[`capacity`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L98)|`size_t`|`buffer_s` 的成员，承载 `size_t`|3871|

### [`ZSTDMT_bufferPool_s`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L103) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTDMT_bufferPool_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`poolMutex`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L104)|`ZSTD_pthread_mutex_t`|`ZSTDMT_bufferPool_s` 的成员，承载 `ZSTD_pthread_mutex_t`|3871|
|[`bufferSize`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L105)|`size_t`|`ZSTDMT_bufferPool_s` 的成员，承载 `size_t`|3871|
|[`totalBuffers`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L106)|`unsigned`|`ZSTDMT_bufferPool_s` 的成员，承载 `unsigned`|3871|
|[`nbBuffers`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L107)|`unsigned`|`ZSTDMT_bufferPool_s` 的成员，承载 `unsigned`|3871|
|[`cMem`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L108)|`ZSTD_customMem`|`ZSTDMT_bufferPool_s` 的成员，承载 `ZSTD_customMem`|3871|
|[`bTable`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L109)|`buffer_t`|`ZSTDMT_bufferPool_s` 的成员，承载 `buffer_t`|3871|

### [`ZSTDMT_CCtxPool`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L335) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTDMT_CCtxPool`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`poolMutex`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L336)|`ZSTD_pthread_mutex_t`|`ZSTDMT_CCtxPool` 的成员，承载 `ZSTD_pthread_mutex_t`|3871|
|[`totalCCtx`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L337)|`int`|`ZSTDMT_CCtxPool` 的成员，承载 `int`|3871|
|[`availCCtx`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L338)|`int`|`ZSTDMT_CCtxPool` 的成员，承载 `int`|3871|
|[`cMem`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L339)|`ZSTD_customMem`|`ZSTDMT_CCtxPool` 的成员，承载 `ZSTD_customMem`|3871|
|[`cctx`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L340)|`ZSTD_CCtx*`|`ZSTDMT_CCtxPool` 的成员，承载 `ZSTD_CCtx*`|3871|

### [`range_t`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L438) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `range_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L439)|`void*`|`range_t` 的成员，承载 `void*`|3871|
|[`size`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L440)|`size_t`|大小|3871|

### [`serialState_t`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L443) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `serialState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L445)|`ZSTD_pthread_mutex_t`|`serialState_t` 的成员，承载 `ZSTD_pthread_mutex_t`|3871|
|[`cond`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L446)|`ZSTD_pthread_cond_t`|`serialState_t` 的成员，承载 `ZSTD_pthread_cond_t`|3871|
|[`params`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L447)|`ZSTD_CCtx_params`|`serialState_t` 的成员，承载 `ZSTD_CCtx_params`|3871|
|[`ldmState`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L448)|`ldmState_t`|`serialState_t` 的成员，承载 `ldmState_t`|3871|
|[`xxhState`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L449)|`XXH64_state_t`|`serialState_t` 的成员，承载 `XXH64_state_t`|3871|
|[`nextJobID`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L450)|`unsigned`|`serialState_t` 的成员，承载 `unsigned`|3871|
|[`ldmWindowMutex`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L454)|`ZSTD_pthread_mutex_t`|`serialState_t` 的成员，承载 `ZSTD_pthread_mutex_t`|3871|
|[`ldmWindowCond`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L455)|`ZSTD_pthread_cond_t`|`serialState_t` 的成员，承载 `ZSTD_pthread_cond_t`|3871|
|[`ldmWindow`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L456)|`ZSTD_window_t`|`serialState_t` 的成员，承载 `ZSTD_window_t`|3871|

### [`ZSTDMT_jobDescription`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L603) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTDMT_jobDescription`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`consumed`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L604)|`size_t`|`ZSTDMT_jobDescription` 的成员，承载 `size_t`|3871|
|[`cSize`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L605)|`size_t`|`ZSTDMT_jobDescription` 的成员，承载 `size_t`|3871|
|[`job_mutex`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L606)|`ZSTD_pthread_mutex_t`|`ZSTDMT_jobDescription` 的成员，承载 `ZSTD_pthread_mutex_t`|3871|
|[`job_cond`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L607)|`ZSTD_pthread_cond_t`|`ZSTDMT_jobDescription` 的成员，承载 `ZSTD_pthread_cond_t`|3871|
|[`cctxPool`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L608)|`ZSTDMT_CCtxPool*`|`ZSTDMT_jobDescription` 的成员，承载 `ZSTDMT_CCtxPool*`|3871|
|[`bufPool`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L609)|`ZSTDMT_bufferPool*`|`ZSTDMT_jobDescription` 的成员，承载 `ZSTDMT_bufferPool*`|3871|
|[`seqPool`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L610)|`ZSTDMT_seqPool*`|`ZSTDMT_jobDescription` 的成员，承载 `ZSTDMT_seqPool*`|3871|
|[`serial`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L611)|`serialState_t*`|`ZSTDMT_jobDescription` 的成员，承载 `serialState_t*`|3871|
|[`dstBuff`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L612)|`buffer_t`|`ZSTDMT_jobDescription` 的成员，承载 `buffer_t`|3871|
|[`prefix`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L613)|`range_t`|`ZSTDMT_jobDescription` 的成员，承载 `range_t`|3871|
|[`src`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L614)|`range_t`|`ZSTDMT_jobDescription` 的成员，承载 `range_t`|3871|
|[`jobID`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L615)|`unsigned`|`ZSTDMT_jobDescription` 的成员，承载 `unsigned`|3871|
|[`firstJob`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L616)|`unsigned`|`ZSTDMT_jobDescription` 的成员，承载 `unsigned`|3871|
|[`lastJob`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L617)|`unsigned`|`ZSTDMT_jobDescription` 的成员，承载 `unsigned`|3871|
|[`params`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L618)|`ZSTD_CCtx_params`|`ZSTDMT_jobDescription` 的成员，承载 `ZSTD_CCtx_params`|3871|
|[`cdict`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L619)|`ZSTD_CDict*`|`ZSTDMT_jobDescription` 的成员，承载 `ZSTD_CDict*`|3871|
|[`fullFrameSize`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L620)|`unsigned long long`|`ZSTDMT_jobDescription` 的成员，承载 `unsigned long long`|3871|
|[`dstFlushed`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L621)|`size_t`|`ZSTDMT_jobDescription` 的成员，承载 `size_t`|3871|
|[`frameChecksumNeeded`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L622)|`unsigned`|`ZSTDMT_jobDescription` 的成员，承载 `unsigned`|3871|

### [`inBuff_t`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L777) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `inBuff_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`prefix`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L778)|`range_t`|`inBuff_t` 的成员，承载 `range_t`|3871|
|[`buffer`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L779)|`buffer_t`|缓冲区|3871|
|[`filled`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L780)|`size_t`|`inBuff_t` 的成员，承载 `size_t`|3871|

### [`roundBuff_t`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L783) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `roundBuff_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L784)|`BYTE*`|缓冲区|3871|
|[`capacity`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L789)|`size_t`|`roundBuff_t` 的成员，承载 `size_t`|3871|
|[`pos`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L790)|`size_t`|`roundBuff_t` 的成员，承载 `size_t`|3871|

### [`rsyncState_t`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L801) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `rsyncState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`hash`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L802)|`U64`|`rsyncState_t` 的成员，承载 `U64`|3871|
|[`hitMask`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L803)|`U64`|`rsyncState_t` 的成员，承载 `U64`|3871|
|[`primePower`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L804)|`U64`|`rsyncState_t` 的成员，承载 `U64`|3871|

### [`ZSTDMT_CCtx_s`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L807) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `ZSTDMT_CCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`factory`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L808)|`POOL_ctx*`|`ZSTDMT_CCtx_s` 的成员，承载 `POOL_ctx*`|3871|
|[`jobs`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L809)|`ZSTDMT_jobDescription*`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTDMT_jobDescription*`|3871|
|[`bufPool`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L810)|`ZSTDMT_bufferPool*`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTDMT_bufferPool*`|3871|
|[`cctxPool`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L811)|`ZSTDMT_CCtxPool*`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTDMT_CCtxPool*`|3871|
|[`seqPool`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L812)|`ZSTDMT_seqPool*`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTDMT_seqPool*`|3871|
|[`params`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L813)|`ZSTD_CCtx_params`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTD_CCtx_params`|3871|
|[`targetSectionSize`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L814)|`size_t`|`ZSTDMT_CCtx_s` 的成员，承载 `size_t`|3871|
|[`targetPrefixSize`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L815)|`size_t`|`ZSTDMT_CCtx_s` 的成员，承载 `size_t`|3871|
|[`jobReady`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L816)|`int`|`ZSTDMT_CCtx_s` 的成员，承载 `int`|3871|
|[`inBuff`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L817)|`inBuff_t`|`ZSTDMT_CCtx_s` 的成员，承载 `inBuff_t`|3871|
|[`roundBuff`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L818)|`roundBuff_t`|`ZSTDMT_CCtx_s` 的成员，承载 `roundBuff_t`|3871|
|[`serial`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L819)|`serialState_t`|`ZSTDMT_CCtx_s` 的成员，承载 `serialState_t`|3871|
|[`rsync`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L820)|`rsyncState_t`|`ZSTDMT_CCtx_s` 的成员，承载 `rsyncState_t`|3871|
|[`singleBlockingThread`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L821)|`unsigned`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned`|3871|
|[`jobIDMask`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L822)|`unsigned`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned`|3871|
|[`doneJobID`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L823)|`unsigned`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned`|3871|
|[`nextJobID`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L824)|`unsigned`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned`|3871|
|[`frameEnded`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L825)|`unsigned`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned`|3871|
|[`allJobsCompleted`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L826)|`unsigned`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned`|3871|
|[`frameContentSize`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L827)|`unsigned long long`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned long long`|3871|
|[`consumed`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L828)|`unsigned long long`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned long long`|3871|
|[`produced`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L829)|`unsigned long long`|`ZSTDMT_CCtx_s` 的成员，承载 `unsigned long long`|3871|
|[`cMem`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L830)|`ZSTD_customMem`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTD_customMem`|3871|
|[`cdictLocal`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L831)|`ZSTD_CDict*`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTD_CDict*`|3871|
|[`cdict`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L832)|`ZSTD_CDict*`|`ZSTDMT_CCtx_s` 的成员，承载 `ZSTD_CDict*`|3871|

### [`syncPoint_t`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L1956) · struct_specifier

Zstandard 压缩工具链 / lib / 压缩 · `syncPoint_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`toLoad`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L1957)|`size_t`|`syncPoint_t` 的成员，承载 `size_t`|3871|
|[`flush`](../../../mars/zstd/lib/compress/zstdmt_compress.c#L1958)|`int`|`syncPoint_t` 的成员，承载 `int`|3871|

## 3873 · [`mars/zstd/lib/decompress/huf_decompress.c`](../../../mars/zstd/lib/decompress/huf_decompress.c) †

Zstandard 压缩工具链 / lib / 解压。上游：—。下游：`bitstream.h`、`compiler.h`、`error_private.h`、`fse.h`、`huf.h`、`string.h`。

### [`DTableDesc`](../../../mars/zstd/lib/decompress/huf_decompress.c#L128) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `DTableDesc`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`maxTableLog`](../../../mars/zstd/lib/decompress/huf_decompress.c#L129)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3873|
|[`tableType`](../../../mars/zstd/lib/decompress/huf_decompress.c#L130)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3873|
|[`tableLog`](../../../mars/zstd/lib/decompress/huf_decompress.c#L131)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3873|
|[`reserved`](../../../mars/zstd/lib/decompress/huf_decompress.c#L132)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3873|

### [`HUF_DEltX1`](../../../mars/zstd/lib/decompress/huf_decompress.c#L146) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `HUF_DEltX1`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/decompress/huf_decompress.c#L147)|`BYTE`|`HUF_DEltX1` 的成员，承载 `BYTE`|3873|
|[`nbBits`](../../../mars/zstd/lib/decompress/huf_decompress.c#L148)|`BYTE`|`HUF_DEltX1` 的成员，承载 `BYTE`|3873|

### [`HUF_DEltX2`](../../../mars/zstd/lib/decompress/huf_decompress.c#L501) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `HUF_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/lib/decompress/huf_decompress.c#L502)|`U16`|`HUF_DEltX2` 的成员，承载 `U16`|3873|
|[`nbBits`](../../../mars/zstd/lib/decompress/huf_decompress.c#L503)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3873|
|[`length`](../../../mars/zstd/lib/decompress/huf_decompress.c#L504)|`BYTE`|长度|3873|

### [`sortedSymbol_t`](../../../mars/zstd/lib/decompress/huf_decompress.c#L506) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/lib/decompress/huf_decompress.c#L507)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3873|
|[`weight`](../../../mars/zstd/lib/decompress/huf_decompress.c#L508)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3873|

### [`algo_time_t`](../../../mars/zstd/lib/decompress/huf_decompress.c#L1066) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/lib/decompress/huf_decompress.c#L1067)|`U32`|`algo_time_t` 的成员，承载 `U32`|3873|
|[`decode256Time`](../../../mars/zstd/lib/decompress/huf_decompress.c#L1068)|`U32`|`algo_time_t` 的成员，承载 `U32`|3873|

## 3874 · [`mars/zstd/lib/decompress/zstd_ddict.c`](../../../mars/zstd/lib/decompress/zstd_ddict.c)

Zstandard 压缩工具链 / lib / 解压。上游：—。下游：`cpu.h`、`fse.h`、`huf.h`、`3875`、`3879`、`mem.h`、`string.h`、`zstd_legacy.h`。

### [`ZSTD_DDict_s`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L35) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `ZSTD_DDict_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictBuffer`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L36)|`void*`|`ZSTD_DDict_s` 的成员，承载 `void*`|3874|
|[`dictContent`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L37)|`void*`|`ZSTD_DDict_s` 的成员，承载 `void*`|3874|
|[`dictSize`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L38)|`size_t`|`ZSTD_DDict_s` 的成员，承载 `size_t`|3874|
|[`entropy`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L39)|`ZSTD_entropyDTables_t`|`ZSTD_DDict_s` 的成员，承载 `ZSTD_entropyDTables_t`|3874|
|[`dictID`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L40)|`U32`|`ZSTD_DDict_s` 的成员，承载 `U32`|3874|
|[`entropyPresent`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L41)|`U32`|`ZSTD_DDict_s` 的成员，承载 `U32`|3874|
|[`cMem`](../../../mars/zstd/lib/decompress/zstd_ddict.c#L42)|`ZSTD_customMem`|`ZSTD_DDict_s` 的成员，承载 `ZSTD_customMem`|3874|

## 3877 · [`mars/zstd/lib/decompress/zstd_decompress_block.c`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c) †

Zstandard 压缩工具链 / lib / 解压。上游：—。下游：`compiler.h`、`cpu.h`、`fse.h`、`huf.h`、`3875`、`3878`、`3879`、`mem.h`、`string.h`、`zstd_internal.h`。

### [`seq_t`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L690) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L691)|`size_t`|`seq_t` 的成员，承载 `size_t`|3877|
|[`matchLength`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L692)|`size_t`|`seq_t` 的成员，承载 `size_t`|3877|
|[`offset`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L693)|`size_t`|`seq_t` 的成员，承载 `size_t`|3877|
|[`match`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L694)|`BYTE*`|`seq_t` 的成员，承载 `BYTE*`|3877|

### [`ZSTD_fseState`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L697) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `ZSTD_fseState`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L698)|`size_t`|`ZSTD_fseState` 的成员，承载 `size_t`|3877|
|[`table`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L699)|`ZSTD_seqSymbol*`|`ZSTD_fseState` 的成员，承载 `ZSTD_seqSymbol*`|3877|

### [`seqState_t`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L702) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L703)|`BIT_DStream_t`|`seqState_t` 的成员，承载 `BIT_DStream_t`|3877|
|[`stateLL`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L704)|`ZSTD_fseState`|`seqState_t` 的成员，承载 `ZSTD_fseState`|3877|
|[`stateOffb`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L705)|`ZSTD_fseState`|`seqState_t` 的成员，承载 `ZSTD_fseState`|3877|
|[`stateML`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L706)|`ZSTD_fseState`|`seqState_t` 的成员，承载 `ZSTD_fseState`|3877|
|[`prevOffset`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L707)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3877|
|[`prefixStart`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L708)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3877|
|[`dictEnd`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L709)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3877|
|[`pos`](../../../mars/zstd/lib/decompress/zstd_decompress_block.c#L710)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3877|

## 3879 · [`mars/zstd/lib/decompress/zstd_decompress_internal.h`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h)

Zstandard 压缩工具链 / lib / 解压。上游：`3874`、`3876`、`3877`、`3878`。下游：`mem.h`、`zstd_internal.h`。

### [`ZSTD_seqSymbol_header`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L47) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `ZSTD_seqSymbol_header`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`fastMode`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L48)|`U32`|`ZSTD_seqSymbol_header` 的成员，承载 `U32`|3879|
|[`tableLog`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L49)|`U32`|`ZSTD_seqSymbol_header` 的成员，承载 `U32`|3879|

### [`ZSTD_seqSymbol`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L52) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `ZSTD_seqSymbol`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nextState`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L53)|`U16`|`ZSTD_seqSymbol` 的成员，承载 `U16`|3879|
|[`nbAdditionalBits`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L54)|`BYTE`|`ZSTD_seqSymbol` 的成员，承载 `BYTE`|3879|
|[`nbBits`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L55)|`BYTE`|`ZSTD_seqSymbol` 的成员，承载 `BYTE`|3879|
|[`baseValue`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L56)|`U32`|`ZSTD_seqSymbol` 的成员，承载 `U32`|3879|

### [`ZSTD_entropyDTables_t`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L61) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `ZSTD_entropyDTables_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L62)|`ZSTD_seqSymbol`|`ZSTD_entropyDTables_t` 的成员，承载 `ZSTD_seqSymbol`|3879|
|[`OFTable`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L63)|`ZSTD_seqSymbol`|`ZSTD_entropyDTables_t` 的成员，承载 `ZSTD_seqSymbol`|3879|
|[`MLTable`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L65)|`ZSTD_seqSymbol`|`ZSTD_entropyDTables_t` 的成员，承载 `ZSTD_seqSymbol`|3879|
|[`hufTable`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L67)|`HUF_DTable`|`ZSTD_entropyDTables_t` 的成员，承载 `HUF_DTable`|3879|
|[`rep`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L68)|`U32`|`ZSTD_entropyDTables_t` 的成员，承载 `U32`|3879|

### [`ZSTD_DCtx_s`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L90) · struct_specifier

Zstandard 压缩工具链 / lib / 解压 · `ZSTD_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTptr`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L91)|`ZSTD_seqSymbol*`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_seqSymbol*`|3879|
|[`MLTptr`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L92)|`ZSTD_seqSymbol*`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_seqSymbol*`|3879|
|[`OFTptr`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L93)|`ZSTD_seqSymbol*`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_seqSymbol*`|3879|
|[`HUFptr`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L94)|`HUF_DTable*`|`ZSTD_DCtx_s` 的成员，承载 `HUF_DTable*`|3879|
|[`entropy`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L95)|`ZSTD_entropyDTables_t`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_entropyDTables_t`|3879|
|[`workspace`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L96)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3879|
|[`previousDstEnd`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L97)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3879|
|[`prefixStart`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L98)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3879|
|[`virtualStart`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L99)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3879|
|[`dictEnd`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L100)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3879|
|[`expected`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L101)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`fParams`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L102)|`ZSTD_frameHeader`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_frameHeader`|3879|
|[`decodedSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L103)|`U64`|`ZSTD_DCtx_s` 的成员，承载 `U64`|3879|
|[`bType`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L104)|`blockType_e`|`ZSTD_DCtx_s` 的成员，承载 `blockType_e`|3879|
|[`stage`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L106)|`ZSTD_dStage`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_dStage`|3879|
|[`litEntropy`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L107)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3879|
|[`fseEntropy`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L108)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3879|
|[`xxhState`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L109)|`XXH64_state_t`|`ZSTD_DCtx_s` 的成员，承载 `XXH64_state_t`|3879|
|[`headerSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L110)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`format`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L111)|`ZSTD_format_e`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_format_e`|3879|
|[`litPtr`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L112)|`BYTE*`|`ZSTD_DCtx_s` 的成员，承载 `BYTE*`|3879|
|[`customMem`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L113)|`ZSTD_customMem`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_customMem`|3879|
|[`litSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L114)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`rleSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L115)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`staticSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L116)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`bmi2`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L117)|`int`|`ZSTD_DCtx_s` 的成员，承载 `int`|3879|
|[`ddictLocal`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L121)|`ZSTD_DDict*`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_DDict*`|3879|
|[`ddict`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L122)|`ZSTD_DDict*`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_DDict*`|3879|
|[`dictID`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L123)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3879|
|[`ddictIsCold`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L124)|`int`|`ZSTD_DCtx_s` 的成员，承载 `int`|3879|
|[`dictUses`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L125)|`ZSTD_dictUses_e`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_dictUses_e`|3879|
|[`streamStage`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L128)|`ZSTD_dStreamStage`|`ZSTD_DCtx_s` 的成员，承载 `ZSTD_dStreamStage`|3879|
|[`inBuff`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L129)|`char*`|`ZSTD_DCtx_s` 的成员，承载 `char*`|3879|
|[`inBuffSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L130)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`inPos`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L131)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`maxWindowSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L132)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`outBuff`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L133)|`char*`|`ZSTD_DCtx_s` 的成员，承载 `char*`|3879|
|[`outBuffSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L134)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`outStart`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L135)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`outEnd`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L136)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`lhSize`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L137)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3879|
|[`legacyContext`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L138)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3879|
|[`previousLegacyVersion`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L139)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3879|
|[`legacyVersion`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L140)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3879|
|[`hostageByte`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L141)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3879|
|[`noForwardProgress`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L142)|`int`|`ZSTD_DCtx_s` 的成员，承载 `int`|3879|
|[`litBuffer`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L145)|`BYTE`|`ZSTD_DCtx_s` 的成员，承载 `BYTE`|3879|
|[`headerBuffer`](../../../mars/zstd/lib/decompress/zstd_decompress_internal.h#L146)|`BYTE`|`ZSTD_DCtx_s` 的成员，承载 `BYTE`|3879|

## 3884 · [`mars/zstd/lib/dictBuilder/cover.c`](../../../mars/zstd/lib/dictBuilder/cover.c) †

Zstandard 压缩工具链 / lib / dictBuilder。上游：—。下游：`3885`、`3890`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zstd_internal.h`。

### [`COVER_map_pair_t_s`](../../../mars/zstd/lib/dictBuilder/cover.c#L82) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_map_pair_t_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`key`](../../../mars/zstd/lib/dictBuilder/cover.c#L83)|`U32`|`COVER_map_pair_t_s` 的成员，承载 `U32`|3884|
|[`value`](../../../mars/zstd/lib/dictBuilder/cover.c#L84)|`U32`|`COVER_map_pair_t_s` 的成员，承载 `U32`|3884|

### [`COVER_map_s`](../../../mars/zstd/lib/dictBuilder/cover.c#L87) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_map_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/zstd/lib/dictBuilder/cover.c#L88)|`COVER_map_pair_t*`|数据|3884|
|[`sizeLog`](../../../mars/zstd/lib/dictBuilder/cover.c#L89)|`U32`|`COVER_map_s` 的成员，承载 `U32`|3884|
|[`size`](../../../mars/zstd/lib/dictBuilder/cover.c#L90)|`U32`|大小|3884|
|[`sizeMask`](../../../mars/zstd/lib/dictBuilder/cover.c#L91)|`U32`|`COVER_map_s` 的成员，承载 `U32`|3884|

### [`COVER_ctx_t`](../../../mars/zstd/lib/dictBuilder/cover.c#L204) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_ctx_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`samples`](../../../mars/zstd/lib/dictBuilder/cover.c#L205)|`BYTE*`|`COVER_ctx_t` 的成员，承载 `BYTE*`|3884|
|[`offsets`](../../../mars/zstd/lib/dictBuilder/cover.c#L206)|`size_t*`|`COVER_ctx_t` 的成员，承载 `size_t*`|3884|
|[`samplesSizes`](../../../mars/zstd/lib/dictBuilder/cover.c#L207)|`size_t*`|`COVER_ctx_t` 的成员，承载 `size_t*`|3884|
|[`nbSamples`](../../../mars/zstd/lib/dictBuilder/cover.c#L208)|`size_t`|`COVER_ctx_t` 的成员，承载 `size_t`|3884|
|[`nbTrainSamples`](../../../mars/zstd/lib/dictBuilder/cover.c#L209)|`size_t`|`COVER_ctx_t` 的成员，承载 `size_t`|3884|
|[`nbTestSamples`](../../../mars/zstd/lib/dictBuilder/cover.c#L210)|`size_t`|`COVER_ctx_t` 的成员，承载 `size_t`|3884|
|[`suffix`](../../../mars/zstd/lib/dictBuilder/cover.c#L211)|`U32*`|`COVER_ctx_t` 的成员，承载 `U32*`|3884|
|[`suffixSize`](../../../mars/zstd/lib/dictBuilder/cover.c#L212)|`size_t`|`COVER_ctx_t` 的成员，承载 `size_t`|3884|
|[`freqs`](../../../mars/zstd/lib/dictBuilder/cover.c#L213)|`U32*`|`COVER_ctx_t` 的成员，承载 `U32*`|3884|
|[`dmerAt`](../../../mars/zstd/lib/dictBuilder/cover.c#L214)|`U32*`|`COVER_ctx_t` 的成员，承载 `U32*`|3884|
|[`d`](../../../mars/zstd/lib/dictBuilder/cover.c#L215)|`unsigned`|`COVER_ctx_t` 的成员，承载 `unsigned`|3884|

### [`COVER_tryParameters_data_s`](../../../mars/zstd/lib/dictBuilder/cover.c#L1071) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_tryParameters_data_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ctx`](../../../mars/zstd/lib/dictBuilder/cover.c#L1072)|`COVER_ctx_t*`|`COVER_tryParameters_data_s` 的成员，承载 `COVER_ctx_t*`|3884|
|[`best`](../../../mars/zstd/lib/dictBuilder/cover.c#L1073)|`COVER_best_t*`|`COVER_tryParameters_data_s` 的成员，承载 `COVER_best_t*`|3884|
|[`dictBufferCapacity`](../../../mars/zstd/lib/dictBuilder/cover.c#L1074)|`size_t`|`COVER_tryParameters_data_s` 的成员，承载 `size_t`|3884|
|[`parameters`](../../../mars/zstd/lib/dictBuilder/cover.c#L1075)|`ZDICT_cover_params_t`|`COVER_tryParameters_data_s` 的成员，承载 `ZDICT_cover_params_t`|3884|

## 3885 · [`mars/zstd/lib/dictBuilder/cover.h`](../../../mars/zstd/lib/dictBuilder/cover.h)

Zstandard 压缩工具链 / lib / dictBuilder。上游：`3884`、`3888`。下游：`3890`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zstd_internal.h`。

### [`COVER_best_s`](../../../mars/zstd/lib/dictBuilder/cover.h#L23) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_best_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex`](../../../mars/zstd/lib/dictBuilder/cover.h#L24)|`ZSTD_pthread_mutex_t`|`COVER_best_s` 的成员，承载 `ZSTD_pthread_mutex_t`|3885|
|[`cond`](../../../mars/zstd/lib/dictBuilder/cover.h#L25)|`ZSTD_pthread_cond_t`|`COVER_best_s` 的成员，承载 `ZSTD_pthread_cond_t`|3885|
|[`liveJobs`](../../../mars/zstd/lib/dictBuilder/cover.h#L26)|`size_t`|`COVER_best_s` 的成员，承载 `size_t`|3885|
|[`dict`](../../../mars/zstd/lib/dictBuilder/cover.h#L27)|`void*`|`COVER_best_s` 的成员，承载 `void*`|3885|
|[`dictSize`](../../../mars/zstd/lib/dictBuilder/cover.h#L28)|`size_t`|`COVER_best_s` 的成员，承载 `size_t`|3885|
|[`parameters`](../../../mars/zstd/lib/dictBuilder/cover.h#L29)|`ZDICT_cover_params_t`|`COVER_best_s` 的成员，承载 `ZDICT_cover_params_t`|3885|
|[`compressedSize`](../../../mars/zstd/lib/dictBuilder/cover.h#L30)|`size_t`|`COVER_best_s` 的成员，承载 `size_t`|3885|

### [`COVER_segment_t`](../../../mars/zstd/lib/dictBuilder/cover.h#L36) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_segment_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`begin`](../../../mars/zstd/lib/dictBuilder/cover.h#L37)|`U32`|`COVER_segment_t` 的成员，承载 `U32`|3885|
|[`end`](../../../mars/zstd/lib/dictBuilder/cover.h#L38)|`U32`|`COVER_segment_t` 的成员，承载 `U32`|3885|
|[`score`](../../../mars/zstd/lib/dictBuilder/cover.h#L39)|`U32`|`COVER_segment_t` 的成员，承载 `U32`|3885|

### [`COVER_epoch_info_t`](../../../mars/zstd/lib/dictBuilder/cover.h#L45) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_epoch_info_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`num`](../../../mars/zstd/lib/dictBuilder/cover.h#L46)|`U32`|`COVER_epoch_info_t` 的成员，承载 `U32`|3885|
|[`size`](../../../mars/zstd/lib/dictBuilder/cover.h#L47)|`U32`|大小|3885|

### [`COVER_dictSelection`](../../../mars/zstd/lib/dictBuilder/cover.h#L53) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `COVER_dictSelection`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictContent`](../../../mars/zstd/lib/dictBuilder/cover.h#L54)|`BYTE*`|`COVER_dictSelection` 的成员，承载 `BYTE*`|3885|
|[`dictSize`](../../../mars/zstd/lib/dictBuilder/cover.h#L55)|`size_t`|`COVER_dictSelection` 的成员，承载 `size_t`|3885|
|[`totalCompressedSize`](../../../mars/zstd/lib/dictBuilder/cover.h#L56)|`size_t`|`COVER_dictSelection` 的成员，承载 `size_t`|3885|

## 3886 · [`mars/zstd/lib/dictBuilder/divsufsort.c`](../../../mars/zstd/lib/dictBuilder/divsufsort.c) †

Zstandard 压缩工具链 / lib / dictBuilder。上游：—。下游：`assert.h`、`3887`、`stdio.h`、`stdlib.h`。

### [`_trbudget_t`](../../../mars/zstd/lib/dictBuilder/divsufsort.c#L1156) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `_trbudget_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`chance`](../../../mars/zstd/lib/dictBuilder/divsufsort.c#L1157)|`int`|`_trbudget_t` 的成员，承载 `int`|3886|
|[`remain`](../../../mars/zstd/lib/dictBuilder/divsufsort.c#L1158)|`int`|`_trbudget_t` 的成员，承载 `int`|3886|
|[`incval`](../../../mars/zstd/lib/dictBuilder/divsufsort.c#L1159)|`int`|`_trbudget_t` 的成员，承载 `int`|3886|
|[`count`](../../../mars/zstd/lib/dictBuilder/divsufsort.c#L1160)|`int`|计数|3886|

## 3888 · [`mars/zstd/lib/dictBuilder/fastcover.c`](../../../mars/zstd/lib/dictBuilder/fastcover.c) †

Zstandard 压缩工具链 / lib / dictBuilder。上游：—。下游：`3885`、`3890`、`mem.h`、`pool.h`、`stdio.h`、`stdlib.h`、`string.h`、`threading.h`、`time.h`、`zstd_internal.h`。

### [`FASTCOVER_accel_t`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L87) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `FASTCOVER_accel_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`finalize`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L88)|`unsigned`|`FASTCOVER_accel_t` 的成员，承载 `unsigned`|3888|
|[`skip`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L89)|`unsigned`|`FASTCOVER_accel_t` 的成员，承载 `unsigned`|3888|

### [`FASTCOVER_ctx_t`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L109) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `FASTCOVER_ctx_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`samples`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L110)|`BYTE*`|`FASTCOVER_ctx_t` 的成员，承载 `BYTE*`|3888|
|[`offsets`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L111)|`size_t*`|`FASTCOVER_ctx_t` 的成员，承载 `size_t*`|3888|
|[`samplesSizes`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L112)|`size_t*`|`FASTCOVER_ctx_t` 的成员，承载 `size_t*`|3888|
|[`nbSamples`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L113)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3888|
|[`nbTrainSamples`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L114)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3888|
|[`nbTestSamples`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L115)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3888|
|[`nbDmers`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L116)|`size_t`|`FASTCOVER_ctx_t` 的成员，承载 `size_t`|3888|
|[`freqs`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L117)|`U32*`|`FASTCOVER_ctx_t` 的成员，承载 `U32*`|3888|
|[`d`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L118)|`unsigned`|`FASTCOVER_ctx_t` 的成员，承载 `unsigned`|3888|
|[`f`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L119)|`unsigned`|`FASTCOVER_ctx_t` 的成员，承载 `unsigned`|3888|
|[`accelParams`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L120)|`FASTCOVER_accel_t`|`FASTCOVER_ctx_t` 的成员，承载 `FASTCOVER_accel_t`|3888|

### [`FASTCOVER_tryParameters_data_s`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L430) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `FASTCOVER_tryParameters_data_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ctx`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L431)|`FASTCOVER_ctx_t*`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `FASTCOVER_ctx_t*`|3888|
|[`best`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L432)|`COVER_best_t*`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `COVER_best_t*`|3888|
|[`dictBufferCapacity`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L433)|`size_t`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `size_t`|3888|
|[`parameters`](../../../mars/zstd/lib/dictBuilder/fastcover.c#L434)|`ZDICT_cover_params_t`|`FASTCOVER_tryParameters_data_s` 的成员，承载 `ZDICT_cover_params_t`|3888|

## 3889 · [`mars/zstd/lib/dictBuilder/zdict.c`](../../../mars/zstd/lib/dictBuilder/zdict.c) †

Zstandard 压缩工具链 / lib / dictBuilder。上游：—。下游：`fse.h`、`huf.h`、`3887`、`3890`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`xxhash.h`、`zstd_internal.h`。

### [`dictItem`](../../../mars/zstd/lib/dictBuilder/zdict.c#L209) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `dictItem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`pos`](../../../mars/zstd/lib/dictBuilder/zdict.c#L210)|`U32`|`dictItem` 的成员，承载 `U32`|3889|
|[`length`](../../../mars/zstd/lib/dictBuilder/zdict.c#L211)|`U32`|长度|3889|
|[`savings`](../../../mars/zstd/lib/dictBuilder/zdict.c#L212)|`U32`|`dictItem` 的成员，承载 `U32`|3889|

### [`EStats_ress_t`](../../../mars/zstd/lib/dictBuilder/zdict.c#L653) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `EStats_ress_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dict`](../../../mars/zstd/lib/dictBuilder/zdict.c#L654)|`ZSTD_CDict*`|`EStats_ress_t` 的成员，承载 `ZSTD_CDict*`|3889|
|[`zc`](../../../mars/zstd/lib/dictBuilder/zdict.c#L655)|`ZSTD_CCtx*`|`EStats_ress_t` 的成员，承载 `ZSTD_CCtx*`|3889|
|[`workPlace`](../../../mars/zstd/lib/dictBuilder/zdict.c#L656)|`void*`|`EStats_ress_t` 的成员，承载 `void*`|3889|

### [`offsetCount_t`](../../../mars/zstd/lib/dictBuilder/zdict.c#L748) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `offsetCount_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`offset`](../../../mars/zstd/lib/dictBuilder/zdict.c#L749)|`U32`|`offsetCount_t` 的成员，承载 `U32`|3889|
|[`count`](../../../mars/zstd/lib/dictBuilder/zdict.c#L750)|`U32`|计数|3889|

## 3890 · [`mars/zstd/lib/dictBuilder/zdict.h`](../../../mars/zstd/lib/dictBuilder/zdict.h) †

Zstandard 压缩工具链 / lib / dictBuilder。上游：`3884`、`3885`、`3888`、`3889`。下游：`stddef.h`。

### [`ZDICT_params_t`](../../../mars/zstd/lib/dictBuilder/zdict.h#L81) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `ZDICT_params_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`compressionLevel`](../../../mars/zstd/lib/dictBuilder/zdict.h#L82)|`int`|`ZDICT_params_t` 的成员，承载 `int`|3890|
|[`notificationLevel`](../../../mars/zstd/lib/dictBuilder/zdict.h#L83)|`unsigned`|`ZDICT_params_t` 的成员，承载 `unsigned`|3890|
|[`dictID`](../../../mars/zstd/lib/dictBuilder/zdict.h#L85)|`unsigned`|`ZDICT_params_t` 的成员，承载 `unsigned`|3890|

### [`ZDICT_cover_params_t`](../../../mars/zstd/lib/dictBuilder/zdict.h#L92) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `ZDICT_cover_params_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`k`](../../../mars/zstd/lib/dictBuilder/zdict.h#L93)|`unsigned`|`ZDICT_cover_params_t` 的成员，承载 `unsigned`|3890|
|[`d`](../../../mars/zstd/lib/dictBuilder/zdict.h#L94)|`unsigned`|`ZDICT_cover_params_t` 的成员，承载 `unsigned`|3890|
|[`steps`](../../../mars/zstd/lib/dictBuilder/zdict.h#L95)|`unsigned`|`ZDICT_cover_params_t` 的成员，承载 `unsigned`|3890|
|[`nbThreads`](../../../mars/zstd/lib/dictBuilder/zdict.h#L97)|`unsigned`|`ZDICT_cover_params_t` 的成员，承载 `unsigned`|3890|
|[`splitPoint`](../../../mars/zstd/lib/dictBuilder/zdict.h#L99)|`double`|`ZDICT_cover_params_t` 的成员，承载 `double`|3890|
|[`shrinkDict`](../../../mars/zstd/lib/dictBuilder/zdict.h#L103)|`unsigned`|`ZDICT_cover_params_t` 的成员，承载 `unsigned`|3890|
|[`shrinkDictMaxRegression`](../../../mars/zstd/lib/dictBuilder/zdict.h#L106)|`unsigned`|`ZDICT_cover_params_t` 的成员，承载 `unsigned`|3890|
|[`zParams`](../../../mars/zstd/lib/dictBuilder/zdict.h#L108)|`ZDICT_params_t`|`ZDICT_cover_params_t` 的成员，承载 `ZDICT_params_t`|3890|

### [`ZDICT_fastCover_params_t`](../../../mars/zstd/lib/dictBuilder/zdict.h#L111) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `ZDICT_fastCover_params_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`k`](../../../mars/zstd/lib/dictBuilder/zdict.h#L112)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`d`](../../../mars/zstd/lib/dictBuilder/zdict.h#L113)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`f`](../../../mars/zstd/lib/dictBuilder/zdict.h#L114)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`steps`](../../../mars/zstd/lib/dictBuilder/zdict.h#L115)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`nbThreads`](../../../mars/zstd/lib/dictBuilder/zdict.h#L117)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`splitPoint`](../../../mars/zstd/lib/dictBuilder/zdict.h#L119)|`double`|`ZDICT_fastCover_params_t` 的成员，承载 `double`|3890|
|[`accel`](../../../mars/zstd/lib/dictBuilder/zdict.h#L123)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`shrinkDict`](../../../mars/zstd/lib/dictBuilder/zdict.h#L125)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`shrinkDictMaxRegression`](../../../mars/zstd/lib/dictBuilder/zdict.h#L128)|`unsigned`|`ZDICT_fastCover_params_t` 的成员，承载 `unsigned`|3890|
|[`zParams`](../../../mars/zstd/lib/dictBuilder/zdict.h#L131)|`ZDICT_params_t`|`ZDICT_fastCover_params_t` 的成员，承载 `ZDICT_params_t`|3890|

### [`ZDICT_legacy_params_t`](../../../mars/zstd/lib/dictBuilder/zdict.h#L254) · struct_specifier

Zstandard 压缩工具链 / lib / dictBuilder · `ZDICT_legacy_params_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`selectivityLevel`](../../../mars/zstd/lib/dictBuilder/zdict.h#L255)|`unsigned`|`ZDICT_legacy_params_t` 的成员，承载 `unsigned`|3890|
|[`zParams`](../../../mars/zstd/lib/dictBuilder/zdict.h#L256)|`ZDICT_params_t`|`ZDICT_legacy_params_t` 的成员，承载 `ZDICT_params_t`|3890|

## 3892 · [`mars/zstd/lib/legacy/zstd_v01.c`](../../../mars/zstd/lib/legacy/zstd_v01.c) †

Zstandard 压缩工具链 / lib / legacy。上游：—。下游：`error_private.h`、`immintrin.h`、`intrin.h`、`3893`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`FSE_CStream_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L59) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_CStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v01.c#L60)|`size_t`|`FSE_CStream_t` 的成员，承载 `size_t`|3892|
|[`bitPos`](../../../mars/zstd/lib/legacy/zstd_v01.c#L61)|`int`|`FSE_CStream_t` 的成员，承载 `int`|3892|
|[`startPtr`](../../../mars/zstd/lib/legacy/zstd_v01.c#L62)|`char*`|`FSE_CStream_t` 的成员，承载 `char*`|3892|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v01.c#L63)|`char*`|`FSE_CStream_t` 的成员，承载 `char*`|3892|
|[`endPtr`](../../../mars/zstd/lib/legacy/zstd_v01.c#L64)|`char*`|`FSE_CStream_t` 的成员，承载 `char*`|3892|

### [`FSE_CState_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L67) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_CState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`value`](../../../mars/zstd/lib/legacy/zstd_v01.c#L68)|`ptrdiff_t`|`FSE_CState_t` 的成员，承载 `ptrdiff_t`|3892|
|[`stateTable`](../../../mars/zstd/lib/legacy/zstd_v01.c#L69)|`void*`|`FSE_CState_t` 的成员，承载 `void*`|3892|
|[`symbolTT`](../../../mars/zstd/lib/legacy/zstd_v01.c#L70)|`void*`|`FSE_CState_t` 的成员，承载 `void*`|3892|
|[`stateLog`](../../../mars/zstd/lib/legacy/zstd_v01.c#L71)|`unsigned`|`FSE_CState_t` 的成员，承载 `unsigned`|3892|

### [`FSE_DStream_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L74) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v01.c#L75)|`size_t`|`FSE_DStream_t` 的成员，承载 `size_t`|3892|
|[`bitsConsumed`](../../../mars/zstd/lib/legacy/zstd_v01.c#L76)|`unsigned`|`FSE_DStream_t` 的成员，承载 `unsigned`|3892|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v01.c#L77)|`char*`|`FSE_DStream_t` 的成员，承载 `char*`|3892|
|[`start`](../../../mars/zstd/lib/legacy/zstd_v01.c#L78)|`char*`|`FSE_DStream_t` 的成员，承载 `char*`|3892|

### [`FSE_DState_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L81) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/legacy/zstd_v01.c#L82)|`size_t`|`FSE_DState_t` 的成员，承载 `size_t`|3892|
|[`table`](../../../mars/zstd/lib/legacy/zstd_v01.c#L83)|`void*`|`FSE_DState_t` 的成员，承载 `void*`|3892|

### [`FSE_decode_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L119) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/legacy/zstd_v01.c#L120)|`unsigned short`|`FSE_decode_t` 的成员，承载 `unsigned short`|3892|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v01.c#L121)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3892|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v01.c#L122)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3892|

### [`unalign`](../../../mars/zstd/lib/legacy/zstd_v01.c#L236) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u16`](../../../mars/zstd/lib/legacy/zstd_v01.c#L237)|`U16`|`unalign` 的成员，承载 `U16`|3892|
|[`u32`](../../../mars/zstd/lib/legacy/zstd_v01.c#L238)|`U32`|`unalign` 的成员，承载 `U32`|3892|
|[`u64`](../../../mars/zstd/lib/legacy/zstd_v01.c#L239)|`U64`|`unalign` 的成员，承载 `U64`|3892|

### [`FSE_symbolCompressionTransform`](../../../mars/zstd/lib/legacy/zstd_v01.c#L334) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_symbolCompressionTransform`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`deltaFindState`](../../../mars/zstd/lib/legacy/zstd_v01.c#L335)|`int`|`FSE_symbolCompressionTransform` 的成员，承载 `int`|3892|
|[`deltaNbBits`](../../../mars/zstd/lib/legacy/zstd_v01.c#L336)|`U32`|`FSE_symbolCompressionTransform` 的成员，承载 `U32`|3892|

### [`FSE_DTableHeader`](../../../mars/zstd/lib/legacy/zstd_v01.c#L394) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v01.c#L395)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3892|
|[`fastMode`](../../../mars/zstd/lib/legacy/zstd_v01.c#L396)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3892|

### [`HUF_CElt_s`](../../../mars/zstd/lib/legacy/zstd_v01.c#L926) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_CElt_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`val`](../../../mars/zstd/lib/legacy/zstd_v01.c#L927)|`U16`|`HUF_CElt_s` 的成员，承载 `U16`|3892|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v01.c#L928)|`BYTE`|`HUF_CElt_s` 的成员，承载 `BYTE`|3892|

### [`nodeElt_s`](../../../mars/zstd/lib/legacy/zstd_v01.c#L931) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `nodeElt_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`count`](../../../mars/zstd/lib/legacy/zstd_v01.c#L932)|`U32`|计数|3892|
|[`parent`](../../../mars/zstd/lib/legacy/zstd_v01.c#L933)|`U16`|`nodeElt_s` 的成员，承载 `U16`|3892|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v01.c#L934)|`BYTE`|`nodeElt_s` 的成员，承载 `BYTE`|3892|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v01.c#L935)|`BYTE`|`nodeElt_s` 的成员，承载 `BYTE`|3892|

### [`HUF_DElt`](../../../mars/zstd/lib/legacy/zstd_v01.c#L941) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DElt`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v01.c#L942)|`BYTE`|`HUF_DElt` 的成员，承载 `BYTE`|3892|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v01.c#L943)|`BYTE`|`HUF_DElt` 的成员，承载 `BYTE`|3892|

### [`blockProperties_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1406) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1407)|`blockType_t`|`blockProperties_t` 的成员，承载 `blockType_t`|3892|
|[`origSize`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1408)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3892|

### [`seqStore_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1411) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1412)|`void*`|缓冲区|3892|
|[`offsetStart`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1413)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3892|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1414)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3892|
|[`offCodeStart`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1415)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`offCode`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1416)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`litStart`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1417)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`lit`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1418)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`litLengthStart`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1419)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1420)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`matchLengthStart`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1421)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1422)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`dumpsStart`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1423)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1424)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3892|

### [`ZSTD_Cctx_s`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1427) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTD_Cctx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1428)|`BYTE*`|`ZSTD_Cctx_s` 的成员，承载 `BYTE*`|3892|
|[`current`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1429)|`U32`|`ZSTD_Cctx_s` 的成员，承载 `U32`|3892|
|[`nextUpdate`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1430)|`U32`|`ZSTD_Cctx_s` 的成员，承载 `U32`|3892|
|[`seqStore`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1431)|`seqStore_t`|`ZSTD_Cctx_s` 的成员，承载 `seqStore_t`|3892|
|[`hashTable`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1433)|`__m256i`|`ZSTD_Cctx_s` 的成员，承载 `__m256i`|3892|
|[`hashTable`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1435)|`U32`|`ZSTD_Cctx_s` 的成员，承载 `U32`|3892|
|[`buffer`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1437)|`BYTE`|缓冲区|3892|

### [`seq_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1686) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1687)|`size_t`|`seq_t` 的成员，承载 `size_t`|3892|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1688)|`size_t`|`seq_t` 的成员，承载 `size_t`|3892|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1689)|`size_t`|`seq_t` 的成员，承载 `size_t`|3892|

### [`seqState_t`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1692) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1693)|`FSE_DStream_t`|`seqState_t` 的成员，承载 `FSE_DStream_t`|3892|
|[`stateLL`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1694)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3892|
|[`stateOffb`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1695)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3892|
|[`stateML`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1696)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3892|
|[`prevOffset`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1697)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3892|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1698)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3892|
|[`dumpsEnd`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1699)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3892|

### [`ZSTDv01_Dctx_s`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1851) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv01_Dctx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1852)|`U32`|`ZSTDv01_Dctx_s` 的成员，承载 `U32`|3892|
|[`OffTable`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1853)|`U32`|`ZSTDv01_Dctx_s` 的成员，承载 `U32`|3892|
|[`MLTable`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1854)|`U32`|`ZSTDv01_Dctx_s` 的成员，承载 `U32`|3892|
|[`previousDstEnd`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1855)|`void*`|`ZSTDv01_Dctx_s` 的成员，承载 `void*`|3892|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1856)|`void*`|`ZSTDv01_Dctx_s` 的成员，承载 `void*`|3892|
|[`expected`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1857)|`size_t`|`ZSTDv01_Dctx_s` 的成员，承载 `size_t`|3892|
|[`bType`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1858)|`blockType_t`|`ZSTDv01_Dctx_s` 的成员，承载 `blockType_t`|3892|
|[`phase`](../../../mars/zstd/lib/legacy/zstd_v01.c#L1859)|`U32`|`ZSTDv01_Dctx_s` 的成员，承载 `U32`|3892|

## 3894 · [`mars/zstd/lib/legacy/zstd_v02.c`](../../../mars/zstd/lib/legacy/zstd_v02.c) †

Zstandard 压缩工具链 / lib / legacy。上游：—。下游：`error_private.h`、`immintrin.h`、`intrin.h`、`3895`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`unalign`](../../../mars/zstd/lib/legacy/zstd_v02.c#L174) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u16`](../../../mars/zstd/lib/legacy/zstd_v02.c#L175)|`U16`|`unalign` 的成员，承载 `U16`|3894|
|[`u32`](../../../mars/zstd/lib/legacy/zstd_v02.c#L176)|`U32`|`unalign` 的成员，承载 `U32`|3894|
|[`u64`](../../../mars/zstd/lib/legacy/zstd_v02.c#L177)|`U64`|`unalign` 的成员，承载 `U64`|3894|

### [`BIT_DStream_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L329) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `BIT_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v02.c#L330)|`size_t`|`BIT_DStream_t` 的成员，承载 `size_t`|3894|
|[`bitsConsumed`](../../../mars/zstd/lib/legacy/zstd_v02.c#L331)|`unsigned`|`BIT_DStream_t` 的成员，承载 `unsigned`|3894|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v02.c#L332)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3894|
|[`start`](../../../mars/zstd/lib/legacy/zstd_v02.c#L333)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3894|

### [`FSE_DState_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L675) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/legacy/zstd_v02.c#L676)|`size_t`|`FSE_DState_t` 的成员，承载 `size_t`|3894|
|[`table`](../../../mars/zstd/lib/legacy/zstd_v02.c#L677)|`void*`|`FSE_DState_t` 的成员，承载 `void*`|3894|

### [`FSE_DTableHeader`](../../../mars/zstd/lib/legacy/zstd_v02.c#L698) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v02.c#L699)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3894|
|[`fastMode`](../../../mars/zstd/lib/legacy/zstd_v02.c#L700)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3894|

### [`FSE_decode_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L703) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/legacy/zstd_v02.c#L704)|`unsigned short`|`FSE_decode_t` 的成员，承载 `unsigned short`|3894|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v02.c#L705)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3894|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v02.c#L706)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3894|

### [`HUF_DEltX2`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1525) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1526)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3894|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1527)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3894|

### [`HUF_DEltX4`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1530) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DEltX4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1531)|`U16`|`HUF_DEltX4` 的成员，承载 `U16`|3894|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1532)|`BYTE`|`HUF_DEltX4` 的成员，承载 `BYTE`|3894|
|[`length`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1533)|`BYTE`|长度|3894|

### [`sortedSymbol_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1536) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1537)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3894|
|[`weight`](../../../mars/zstd/lib/legacy/zstd_v02.c#L1538)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3894|

### [`HUF_DDescX6`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2234) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DDescX6`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2235)|`BYTE`|`HUF_DDescX6` 的成员，承载 `BYTE`|3894|
|[`nbBytes`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2236)|`BYTE`|`HUF_DDescX6` 的成员，承载 `BYTE`|3894|

### [`HUF_DSeqX6`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2238) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DSeqX6`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2239)|`BYTE`|`HUF_DSeqX6` 的成员，承载 `BYTE`|3894|
|[`sequence`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2240)|`U32`|`HUF_DSeqX6` 的成员，承载 `U32`|3894|

### [`algo_time_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2629) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2630)|`U32`|`algo_time_t` 的成员，承载 `U32`|3894|
|[`decode256Time`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2631)|`U32`|`algo_time_t` 的成员，承载 `U32`|3894|

### [`blockProperties_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2859) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2860)|`blockType_t`|`blockProperties_t` 的成员，承载 `blockType_t`|3894|
|[`origSize`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2861)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3894|

### [`seqStore_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2864) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2865)|`void*`|缓冲区|3894|
|[`offsetStart`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2866)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3894|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2867)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3894|
|[`offCodeStart`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2868)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`offCode`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2869)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`litStart`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2870)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`lit`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2871)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`litLengthStart`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2872)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2873)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`matchLengthStart`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2874)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2875)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`dumpsStart`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2876)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2877)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3894|

### [`ZSTD_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2892) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTD_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2893)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3894|
|[`OffTable`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2894)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3894|
|[`MLTable`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2895)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3894|
|[`previousDstEnd`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2896)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3894|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2897)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3894|
|[`expected`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2898)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3894|
|[`bType`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2899)|`blockType_t`|`ZSTD_DCtx_s` 的成员，承载 `blockType_t`|3894|
|[`phase`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2900)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3894|
|[`litPtr`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2901)|`BYTE*`|`ZSTD_DCtx_s` 的成员，承载 `BYTE*`|3894|
|[`litSize`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2902)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3894|
|[`litBuffer`](../../../mars/zstd/lib/legacy/zstd_v02.c#L2903)|`BYTE`|`ZSTD_DCtx_s` 的成员，承载 `BYTE`|3894|

### [`seq_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3126) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3127)|`size_t`|`seq_t` 的成员，承载 `size_t`|3894|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3128)|`size_t`|`seq_t` 的成员，承载 `size_t`|3894|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3129)|`size_t`|`seq_t` 的成员，承载 `size_t`|3894|

### [`seqState_t`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3132) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3133)|`BIT_DStream_t`|`seqState_t` 的成员，承载 `BIT_DStream_t`|3894|
|[`stateLL`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3134)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3894|
|[`stateOffb`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3135)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3894|
|[`stateML`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3136)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3894|
|[`prevOffset`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3137)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3894|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3138)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3894|
|[`dumpsEnd`](../../../mars/zstd/lib/legacy/zstd_v02.c#L3139)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3894|

## 3896 · [`mars/zstd/lib/legacy/zstd_v03.c`](../../../mars/zstd/lib/legacy/zstd_v03.c) †

Zstandard 压缩工具链 / lib / legacy。上游：—。下游：`error_private.h`、`immintrin.h`、`intrin.h`、`3897`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`unalign`](../../../mars/zstd/lib/legacy/zstd_v03.c#L174) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u16`](../../../mars/zstd/lib/legacy/zstd_v03.c#L175)|`U16`|`unalign` 的成员，承载 `U16`|3896|
|[`u32`](../../../mars/zstd/lib/legacy/zstd_v03.c#L176)|`U32`|`unalign` 的成员，承载 `U32`|3896|
|[`u64`](../../../mars/zstd/lib/legacy/zstd_v03.c#L177)|`U64`|`unalign` 的成员，承载 `U64`|3896|

### [`BIT_DStream_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L329) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `BIT_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v03.c#L330)|`size_t`|`BIT_DStream_t` 的成员，承载 `size_t`|3896|
|[`bitsConsumed`](../../../mars/zstd/lib/legacy/zstd_v03.c#L331)|`unsigned`|`BIT_DStream_t` 的成员，承载 `unsigned`|3896|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v03.c#L332)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3896|
|[`start`](../../../mars/zstd/lib/legacy/zstd_v03.c#L333)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3896|

### [`FSE_DState_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L674) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/legacy/zstd_v03.c#L675)|`size_t`|`FSE_DState_t` 的成员，承载 `size_t`|3896|
|[`table`](../../../mars/zstd/lib/legacy/zstd_v03.c#L676)|`void*`|`FSE_DState_t` 的成员，承载 `void*`|3896|

### [`FSE_DTableHeader`](../../../mars/zstd/lib/legacy/zstd_v03.c#L697) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v03.c#L698)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3896|
|[`fastMode`](../../../mars/zstd/lib/legacy/zstd_v03.c#L699)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3896|

### [`FSE_decode_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L702) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/legacy/zstd_v03.c#L703)|`unsigned short`|`FSE_decode_t` 的成员，承载 `unsigned short`|3896|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v03.c#L704)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3896|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v03.c#L705)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3896|

### [`HUF_DEltX2`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1517) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1518)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3896|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1519)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3896|

### [`HUF_DEltX4`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1522) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DEltX4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1523)|`U16`|`HUF_DEltX4` 的成员，承载 `U16`|3896|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1524)|`BYTE`|`HUF_DEltX4` 的成员，承载 `BYTE`|3896|
|[`length`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1525)|`BYTE`|长度|3896|

### [`sortedSymbol_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1528) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1529)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3896|
|[`weight`](../../../mars/zstd/lib/legacy/zstd_v03.c#L1530)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3896|

### [`algo_time_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2227) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2228)|`U32`|`algo_time_t` 的成员，承载 `U32`|3896|
|[`decode256Time`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2229)|`U32`|`algo_time_t` 的成员，承载 `U32`|3896|

### [`blockProperties_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2457) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2458)|`blockType_t`|`blockProperties_t` 的成员，承载 `blockType_t`|3896|
|[`origSize`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2459)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3896|

### [`seqStore_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2462) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2463)|`void*`|缓冲区|3896|
|[`offsetStart`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2464)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3896|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2465)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3896|
|[`offCodeStart`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2466)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`offCode`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2467)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`litStart`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2468)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`lit`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2469)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`litLengthStart`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2470)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2471)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`matchLengthStart`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2472)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2473)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`dumpsStart`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2474)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2475)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3896|

### [`ZSTD_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2490) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTD_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2491)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3896|
|[`OffTable`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2492)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3896|
|[`MLTable`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2493)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3896|
|[`previousDstEnd`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2494)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3896|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2495)|`void*`|`ZSTD_DCtx_s` 的成员，承载 `void*`|3896|
|[`expected`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2496)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3896|
|[`bType`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2497)|`blockType_t`|`ZSTD_DCtx_s` 的成员，承载 `blockType_t`|3896|
|[`phase`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2498)|`U32`|`ZSTD_DCtx_s` 的成员，承载 `U32`|3896|
|[`litPtr`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2499)|`BYTE*`|`ZSTD_DCtx_s` 的成员，承载 `BYTE*`|3896|
|[`litSize`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2500)|`size_t`|`ZSTD_DCtx_s` 的成员，承载 `size_t`|3896|
|[`litBuffer`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2501)|`BYTE`|`ZSTD_DCtx_s` 的成员，承载 `BYTE`|3896|

### [`seq_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2724) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2725)|`size_t`|`seq_t` 的成员，承载 `size_t`|3896|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2726)|`size_t`|`seq_t` 的成员，承载 `size_t`|3896|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2727)|`size_t`|`seq_t` 的成员，承载 `size_t`|3896|

### [`seqState_t`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2730) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2731)|`BIT_DStream_t`|`seqState_t` 的成员，承载 `BIT_DStream_t`|3896|
|[`stateLL`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2732)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3896|
|[`stateOffb`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2733)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3896|
|[`stateML`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2734)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3896|
|[`prevOffset`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2735)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3896|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2736)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3896|
|[`dumpsEnd`](../../../mars/zstd/lib/legacy/zstd_v03.c#L2737)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3896|

## 3898 · [`mars/zstd/lib/legacy/zstd_v04.c`](../../../mars/zstd/lib/legacy/zstd_v04.c) †

Zstandard 压缩工具链 / lib / legacy。上游：—。下游：`debug.h`、`error_private.h`、`intrin.h`、`3899`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`unalign`](../../../mars/zstd/lib/legacy/zstd_v04.c#L145) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u16`](../../../mars/zstd/lib/legacy/zstd_v04.c#L146)|`U16`|`unalign` 的成员，承载 `U16`|3898|
|[`u32`](../../../mars/zstd/lib/legacy/zstd_v04.c#L147)|`U32`|`unalign` 的成员，承载 `U32`|3898|
|[`u64`](../../../mars/zstd/lib/legacy/zstd_v04.c#L148)|`U64`|`unalign` 的成员，承载 `U64`|3898|

### [`ZSTD_parameters`](../../../mars/zstd/lib/legacy/zstd_v04.c#L264) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTD_parameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcSize`](../../../mars/zstd/lib/legacy/zstd_v04.c#L265)|`U64`|`ZSTD_parameters` 的成员，承载 `U64`|3898|
|[`windowLog`](../../../mars/zstd/lib/legacy/zstd_v04.c#L266)|`U32`|`ZSTD_parameters` 的成员，承载 `U32`|3898|
|[`contentLog`](../../../mars/zstd/lib/legacy/zstd_v04.c#L267)|`U32`|`ZSTD_parameters` 的成员，承载 `U32`|3898|
|[`hashLog`](../../../mars/zstd/lib/legacy/zstd_v04.c#L268)|`U32`|`ZSTD_parameters` 的成员，承载 `U32`|3898|
|[`searchLog`](../../../mars/zstd/lib/legacy/zstd_v04.c#L269)|`U32`|`ZSTD_parameters` 的成员，承载 `U32`|3898|
|[`searchLength`](../../../mars/zstd/lib/legacy/zstd_v04.c#L270)|`U32`|`ZSTD_parameters` 的成员，承载 `U32`|3898|
|[`strategy`](../../../mars/zstd/lib/legacy/zstd_v04.c#L271)|`ZSTD_strategy`|`ZSTD_parameters` 的成员，承载 `ZSTD_strategy`|3898|

### [`BIT_DStream_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L603) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `BIT_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v04.c#L604)|`size_t`|`BIT_DStream_t` 的成员，承载 `size_t`|3898|
|[`bitsConsumed`](../../../mars/zstd/lib/legacy/zstd_v04.c#L605)|`unsigned`|`BIT_DStream_t` 的成员，承载 `unsigned`|3898|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v04.c#L606)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3898|
|[`start`](../../../mars/zstd/lib/legacy/zstd_v04.c#L607)|`char*`|`BIT_DStream_t` 的成员，承载 `char*`|3898|

### [`FSE_DState_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L853) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/legacy/zstd_v04.c#L854)|`size_t`|`FSE_DState_t` 的成员，承载 `size_t`|3898|
|[`table`](../../../mars/zstd/lib/legacy/zstd_v04.c#L855)|`void*`|`FSE_DState_t` 的成员，承载 `void*`|3898|

### [`FSE_DTableHeader`](../../../mars/zstd/lib/legacy/zstd_v04.c#L875) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v04.c#L876)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3898|
|[`fastMode`](../../../mars/zstd/lib/legacy/zstd_v04.c#L877)|`U16`|`FSE_DTableHeader` 的成员，承载 `U16`|3898|

### [`FSE_decode_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L880) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSE_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/legacy/zstd_v04.c#L881)|`unsigned short`|`FSE_decode_t` 的成员，承载 `unsigned short`|3898|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v04.c#L882)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3898|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v04.c#L883)|`unsigned char`|`FSE_decode_t` 的成员，承载 `unsigned char`|3898|

### [`HUF_DEltX2`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1675) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1676)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3898|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1677)|`BYTE`|`HUF_DEltX2` 的成员，承载 `BYTE`|3898|

### [`HUF_DEltX4`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1680) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUF_DEltX4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1681)|`U16`|`HUF_DEltX4` 的成员，承载 `U16`|3898|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1682)|`BYTE`|`HUF_DEltX4` 的成员，承载 `BYTE`|3898|
|[`length`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1683)|`BYTE`|长度|3898|

### [`sortedSymbol_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1686) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1687)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3898|
|[`weight`](../../../mars/zstd/lib/legacy/zstd_v04.c#L1688)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3898|

### [`algo_time_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2381) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2382)|`U32`|`algo_time_t` 的成员，承载 `U32`|3898|
|[`decode256Time`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2383)|`U32`|`algo_time_t` 的成员，承载 `U32`|3898|

### [`blockProperties_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2513) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2514)|`blockType_t`|`blockProperties_t` 的成员，承载 `blockType_t`|3898|
|[`origSize`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2515)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3898|

### [`ZSTDv04_Dctx_s`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2545) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv04_Dctx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2546)|`U32`|`ZSTDv04_Dctx_s` 的成员，承载 `U32`|3898|
|[`OffTable`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2547)|`U32`|`ZSTDv04_Dctx_s` 的成员，承载 `U32`|3898|
|[`MLTable`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2548)|`U32`|`ZSTDv04_Dctx_s` 的成员，承载 `U32`|3898|
|[`previousDstEnd`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2549)|`void*`|`ZSTDv04_Dctx_s` 的成员，承载 `void*`|3898|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2550)|`void*`|`ZSTDv04_Dctx_s` 的成员，承载 `void*`|3898|
|[`vBase`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2551)|`void*`|`ZSTDv04_Dctx_s` 的成员，承载 `void*`|3898|
|[`dictEnd`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2552)|`void*`|`ZSTDv04_Dctx_s` 的成员，承载 `void*`|3898|
|[`expected`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2553)|`size_t`|`ZSTDv04_Dctx_s` 的成员，承载 `size_t`|3898|
|[`headerSize`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2554)|`size_t`|`ZSTDv04_Dctx_s` 的成员，承载 `size_t`|3898|
|[`params`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2555)|`ZSTD_parameters`|`ZSTDv04_Dctx_s` 的成员，承载 `ZSTD_parameters`|3898|
|[`bType`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2556)|`blockType_t`|`ZSTDv04_Dctx_s` 的成员，承载 `blockType_t`|3898|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2557)|`ZSTD_dStage`|`ZSTDv04_Dctx_s` 的成员，承载 `ZSTD_dStage`|3898|
|[`litPtr`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2558)|`BYTE*`|`ZSTDv04_Dctx_s` 的成员，承载 `BYTE*`|3898|
|[`litSize`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2559)|`size_t`|`ZSTDv04_Dctx_s` 的成员，承载 `size_t`|3898|
|[`litBuffer`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2560)|`BYTE`|`ZSTDv04_Dctx_s` 的成员，承载 `BYTE`|3898|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2561)|`BYTE`|`ZSTDv04_Dctx_s` 的成员，承载 `BYTE`|3898|

### [`seq_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2857) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2858)|`size_t`|`seq_t` 的成员，承载 `size_t`|3898|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2859)|`size_t`|`seq_t` 的成员，承载 `size_t`|3898|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2860)|`size_t`|`seq_t` 的成员，承载 `size_t`|3898|

### [`seqState_t`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2863) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2864)|`BIT_DStream_t`|`seqState_t` 的成员，承载 `BIT_DStream_t`|3898|
|[`stateLL`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2865)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3898|
|[`stateOffb`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2866)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3898|
|[`stateML`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2867)|`FSE_DState_t`|`seqState_t` 的成员，承载 `FSE_DState_t`|3898|
|[`prevOffset`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2868)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3898|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2869)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3898|
|[`dumpsEnd`](../../../mars/zstd/lib/legacy/zstd_v04.c#L2870)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3898|

### [`ZBUFFv04_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3446) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZBUFFv04_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`zc`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3447)|`ZSTD_DCtx*`|`ZBUFFv04_DCtx_s` 的成员，承载 `ZSTD_DCtx*`|3898|
|[`params`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3448)|`ZSTD_parameters`|`ZBUFFv04_DCtx_s` 的成员，承载 `ZSTD_parameters`|3898|
|[`inBuff`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3449)|`char*`|`ZBUFFv04_DCtx_s` 的成员，承载 `char*`|3898|
|[`inBuffSize`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3450)|`size_t`|`ZBUFFv04_DCtx_s` 的成员，承载 `size_t`|3898|
|[`inPos`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3451)|`size_t`|`ZBUFFv04_DCtx_s` 的成员，承载 `size_t`|3898|
|[`outBuff`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3452)|`char*`|`ZBUFFv04_DCtx_s` 的成员，承载 `char*`|3898|
|[`outBuffSize`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3453)|`size_t`|`ZBUFFv04_DCtx_s` 的成员，承载 `size_t`|3898|
|[`outStart`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3454)|`size_t`|`ZBUFFv04_DCtx_s` 的成员，承载 `size_t`|3898|
|[`outEnd`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3455)|`size_t`|`ZBUFFv04_DCtx_s` 的成员，承载 `size_t`|3898|
|[`hPos`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3456)|`size_t`|`ZBUFFv04_DCtx_s` 的成员，承载 `size_t`|3898|
|[`dict`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3457)|`char*`|`ZBUFFv04_DCtx_s` 的成员，承载 `char*`|3898|
|[`dictSize`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3458)|`size_t`|`ZBUFFv04_DCtx_s` 的成员，承载 `size_t`|3898|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3459)|`ZBUFF_dStage`|`ZBUFFv04_DCtx_s` 的成员，承载 `ZBUFF_dStage`|3898|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v04.c#L3460)|`unsigned char`|`ZBUFFv04_DCtx_s` 的成员，承载 `unsigned char`|3898|

## 3900 · [`mars/zstd/lib/legacy/zstd_v05.c`](../../../mars/zstd/lib/legacy/zstd_v05.c) †

Zstandard 压缩工具链 / lib / legacy。上游：—。下游：`error_private.h`、`intrin.h`、`3901`、`stddef.h`、`stdint.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`unalign`](../../../mars/zstd/lib/legacy/zstd_v05.c#L171) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u16`](../../../mars/zstd/lib/legacy/zstd_v05.c#L172)|`U16`|`unalign` 的成员，承载 `U16`|3900|
|[`u32`](../../../mars/zstd/lib/legacy/zstd_v05.c#L173)|`U32`|`unalign` 的成员，承载 `U32`|3900|
|[`u64`](../../../mars/zstd/lib/legacy/zstd_v05.c#L174)|`U64`|`unalign` 的成员，承载 `U64`|3900|
|[`st`](../../../mars/zstd/lib/legacy/zstd_v05.c#L175)|`size_t`|`unalign` 的成员，承载 `size_t`|3900|

### [`seqStore_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L544) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/lib/legacy/zstd_v05.c#L545)|`void*`|缓冲区|3900|
|[`offsetStart`](../../../mars/zstd/lib/legacy/zstd_v05.c#L546)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3900|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v05.c#L547)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3900|
|[`offCodeStart`](../../../mars/zstd/lib/legacy/zstd_v05.c#L548)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`offCode`](../../../mars/zstd/lib/legacy/zstd_v05.c#L549)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`litStart`](../../../mars/zstd/lib/legacy/zstd_v05.c#L550)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`lit`](../../../mars/zstd/lib/legacy/zstd_v05.c#L551)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`litLengthStart`](../../../mars/zstd/lib/legacy/zstd_v05.c#L552)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v05.c#L553)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`matchLengthStart`](../../../mars/zstd/lib/legacy/zstd_v05.c#L554)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v05.c#L555)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`dumpsStart`](../../../mars/zstd/lib/legacy/zstd_v05.c#L556)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v05.c#L557)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3900|
|[`matchLengthFreq`](../../../mars/zstd/lib/legacy/zstd_v05.c#L559)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3900|
|[`litLengthFreq`](../../../mars/zstd/lib/legacy/zstd_v05.c#L560)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3900|
|[`litFreq`](../../../mars/zstd/lib/legacy/zstd_v05.c#L561)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3900|
|[`offCodeFreq`](../../../mars/zstd/lib/legacy/zstd_v05.c#L562)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3900|
|[`matchLengthSum`](../../../mars/zstd/lib/legacy/zstd_v05.c#L563)|`U32`|`seqStore_t` 的成员，承载 `U32`|3900|
|[`litLengthSum`](../../../mars/zstd/lib/legacy/zstd_v05.c#L564)|`U32`|`seqStore_t` 的成员，承载 `U32`|3900|
|[`litSum`](../../../mars/zstd/lib/legacy/zstd_v05.c#L565)|`U32`|`seqStore_t` 的成员，承载 `U32`|3900|
|[`offCodeSum`](../../../mars/zstd/lib/legacy/zstd_v05.c#L566)|`U32`|`seqStore_t` 的成员，承载 `U32`|3900|

### [`BITv05_DStream_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L740) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `BITv05_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v05.c#L741)|`size_t`|`BITv05_DStream_t` 的成员，承载 `size_t`|3900|
|[`bitsConsumed`](../../../mars/zstd/lib/legacy/zstd_v05.c#L742)|`unsigned`|`BITv05_DStream_t` 的成员，承载 `unsigned`|3900|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v05.c#L743)|`char*`|`BITv05_DStream_t` 的成员，承载 `char*`|3900|
|[`start`](../../../mars/zstd/lib/legacy/zstd_v05.c#L744)|`char*`|`BITv05_DStream_t` 的成员，承载 `char*`|3900|

### [`FSEv05_DState_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L980) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv05_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/legacy/zstd_v05.c#L981)|`size_t`|`FSEv05_DState_t` 的成员，承载 `size_t`|3900|
|[`table`](../../../mars/zstd/lib/legacy/zstd_v05.c#L982)|`void*`|`FSEv05_DState_t` 的成员，承载 `void*`|3900|

### [`FSEv05_DTableHeader`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1002) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv05_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1003)|`U16`|`FSEv05_DTableHeader` 的成员，承载 `U16`|3900|
|[`fastMode`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1004)|`U16`|`FSEv05_DTableHeader` 的成员，承载 `U16`|3900|

### [`FSEv05_decode_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1007) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv05_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1008)|`unsigned short`|`FSEv05_decode_t` 的成员，承载 `unsigned short`|3900|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1009)|`unsigned char`|`FSEv05_decode_t` 的成员，承载 `unsigned char`|3900|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1010)|`unsigned char`|`FSEv05_decode_t` 的成员，承载 `unsigned char`|3900|

### [`HUFv05_DEltX2`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1824) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUFv05_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1825)|`BYTE`|`HUFv05_DEltX2` 的成员，承载 `BYTE`|3900|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1826)|`BYTE`|`HUFv05_DEltX2` 的成员，承载 `BYTE`|3900|

### [`HUFv05_DEltX4`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1829) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUFv05_DEltX4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1830)|`U16`|`HUFv05_DEltX4` 的成员，承载 `U16`|3900|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1831)|`BYTE`|`HUFv05_DEltX4` 的成员，承载 `BYTE`|3900|
|[`length`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1832)|`BYTE`|长度|3900|

### [`sortedSymbol_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1835) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1836)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3900|
|[`weight`](../../../mars/zstd/lib/legacy/zstd_v05.c#L1837)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3900|

### [`algo_time_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2612) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2613)|`U32`|`algo_time_t` 的成员，承载 `U32`|3900|
|[`decode256Time`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2614)|`U32`|`algo_time_t` 的成员，承载 `U32`|3900|

### [`blockProperties_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2736) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2737)|`blockType_t`|`blockProperties_t` 的成员，承载 `blockType_t`|3900|
|[`origSize`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2738)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3900|

### [`ZSTDv05_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2773) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv05_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2774)|`FSEv05_DTable`|`ZSTDv05_DCtx_s` 的成员，承载 `FSEv05_DTable`|3900|
|[`OffTable`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2775)|`FSEv05_DTable`|`ZSTDv05_DCtx_s` 的成员，承载 `FSEv05_DTable`|3900|
|[`MLTable`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2776)|`FSEv05_DTable`|`ZSTDv05_DCtx_s` 的成员，承载 `FSEv05_DTable`|3900|
|[`hufTableX4`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2777)|`unsigned`|`ZSTDv05_DCtx_s` 的成员，承载 `unsigned`|3900|
|[`previousDstEnd`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2778)|`void*`|`ZSTDv05_DCtx_s` 的成员，承载 `void*`|3900|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2779)|`void*`|`ZSTDv05_DCtx_s` 的成员，承载 `void*`|3900|
|[`vBase`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2780)|`void*`|`ZSTDv05_DCtx_s` 的成员，承载 `void*`|3900|
|[`dictEnd`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2781)|`void*`|`ZSTDv05_DCtx_s` 的成员，承载 `void*`|3900|
|[`expected`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2782)|`size_t`|`ZSTDv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`headerSize`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2783)|`size_t`|`ZSTDv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`params`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2784)|`ZSTDv05_parameters`|`ZSTDv05_DCtx_s` 的成员，承载 `ZSTDv05_parameters`|3900|
|[`bType`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2785)|`blockType_t`|`ZSTDv05_DCtx_s` 的成员，承载 `blockType_t`|3900|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2787)|`ZSTDv05_dStage`|`ZSTDv05_DCtx_s` 的成员，承载 `ZSTDv05_dStage`|3900|
|[`flagStaticTables`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2788)|`U32`|`ZSTDv05_DCtx_s` 的成员，承载 `U32`|3900|
|[`litPtr`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2789)|`BYTE*`|`ZSTDv05_DCtx_s` 的成员，承载 `BYTE*`|3900|
|[`litSize`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2790)|`size_t`|`ZSTDv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`litBuffer`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2791)|`BYTE`|`ZSTDv05_DCtx_s` 的成员，承载 `BYTE`|3900|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v05.c#L2792)|`BYTE`|`ZSTDv05_DCtx_s` 的成员，承载 `BYTE`|3900|

### [`seq_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3286) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3287)|`size_t`|`seq_t` 的成员，承载 `size_t`|3900|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3288)|`size_t`|`seq_t` 的成员，承载 `size_t`|3900|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3289)|`size_t`|`seq_t` 的成员，承载 `size_t`|3900|

### [`seqState_t`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3292) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3293)|`BITv05_DStream_t`|`seqState_t` 的成员，承载 `BITv05_DStream_t`|3900|
|[`stateLL`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3294)|`FSEv05_DState_t`|`seqState_t` 的成员，承载 `FSEv05_DState_t`|3900|
|[`stateOffb`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3295)|`FSEv05_DState_t`|`seqState_t` 的成员，承载 `FSEv05_DState_t`|3900|
|[`stateML`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3296)|`FSEv05_DState_t`|`seqState_t` 的成员，承载 `FSEv05_DState_t`|3900|
|[`prevOffset`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3297)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3900|
|[`dumps`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3298)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3900|
|[`dumpsEnd`](../../../mars/zstd/lib/legacy/zstd_v05.c#L3299)|`BYTE*`|`seqState_t` 的成员，承载 `BYTE*`|3900|

### [`ZBUFFv05_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4030) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZBUFFv05_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`zc`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4031)|`ZSTDv05_DCtx*`|`ZBUFFv05_DCtx_s` 的成员，承载 `ZSTDv05_DCtx*`|3900|
|[`params`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4032)|`ZSTDv05_parameters`|`ZBUFFv05_DCtx_s` 的成员，承载 `ZSTDv05_parameters`|3900|
|[`inBuff`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4033)|`char*`|`ZBUFFv05_DCtx_s` 的成员，承载 `char*`|3900|
|[`inBuffSize`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4034)|`size_t`|`ZBUFFv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`inPos`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4035)|`size_t`|`ZBUFFv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`outBuff`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4036)|`char*`|`ZBUFFv05_DCtx_s` 的成员，承载 `char*`|3900|
|[`outBuffSize`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4037)|`size_t`|`ZBUFFv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`outStart`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4038)|`size_t`|`ZBUFFv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`outEnd`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4039)|`size_t`|`ZBUFFv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`hPos`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4040)|`size_t`|`ZBUFFv05_DCtx_s` 的成员，承载 `size_t`|3900|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4041)|`ZBUFFv05_dStage`|`ZBUFFv05_DCtx_s` 的成员，承载 `ZBUFFv05_dStage`|3900|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v05.c#L4042)|`unsigned char`|`ZBUFFv05_DCtx_s` 的成员，承载 `unsigned char`|3900|

## 3901 · [`mars/zstd/lib/legacy/zstd_v05.h`](../../../mars/zstd/lib/legacy/zstd_v05.h) †

Zstandard 压缩工具链 / lib / legacy。上游：`3891`、`3900`。下游：`mem.h`、`stddef.h`。

### [`ZSTDv05_parameters`](../../../mars/zstd/lib/legacy/zstd_v05.h#L92) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv05_parameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcSize`](../../../mars/zstd/lib/legacy/zstd_v05.h#L93)|`U64`|`ZSTDv05_parameters` 的成员，承载 `U64`|3901|
|[`windowLog`](../../../mars/zstd/lib/legacy/zstd_v05.h#L94)|`U32`|`ZSTDv05_parameters` 的成员，承载 `U32`|3901|
|[`contentLog`](../../../mars/zstd/lib/legacy/zstd_v05.h#L95)|`U32`|`ZSTDv05_parameters` 的成员，承载 `U32`|3901|
|[`hashLog`](../../../mars/zstd/lib/legacy/zstd_v05.h#L96)|`U32`|`ZSTDv05_parameters` 的成员，承载 `U32`|3901|
|[`searchLog`](../../../mars/zstd/lib/legacy/zstd_v05.h#L97)|`U32`|`ZSTDv05_parameters` 的成员，承载 `U32`|3901|
|[`searchLength`](../../../mars/zstd/lib/legacy/zstd_v05.h#L98)|`U32`|`ZSTDv05_parameters` 的成员，承载 `U32`|3901|
|[`targetLength`](../../../mars/zstd/lib/legacy/zstd_v05.h#L99)|`U32`|`ZSTDv05_parameters` 的成员，承载 `U32`|3901|
|[`strategy`](../../../mars/zstd/lib/legacy/zstd_v05.h#L100)|`ZSTDv05_strategy`|`ZSTDv05_parameters` 的成员，承载 `ZSTDv05_strategy`|3901|

## 3902 · [`mars/zstd/lib/legacy/zstd_v06.c`](../../../mars/zstd/lib/legacy/zstd_v06.c) †

Zstandard 压缩工具链 / lib / legacy。上游：—。下游：`error_private.h`、`immintrin.h`、`intrin.h`、`3903`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`。

### [`unalign`](../../../mars/zstd/lib/legacy/zstd_v06.c#L168) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u16`](../../../mars/zstd/lib/legacy/zstd_v06.c#L169)|`U16`|`unalign` 的成员，承载 `U16`|3902|
|[`u32`](../../../mars/zstd/lib/legacy/zstd_v06.c#L170)|`U32`|`unalign` 的成员，承载 `U32`|3902|
|[`u64`](../../../mars/zstd/lib/legacy/zstd_v06.c#L171)|`U64`|`unalign` 的成员，承载 `U64`|3902|
|[`st`](../../../mars/zstd/lib/legacy/zstd_v06.c#L172)|`size_t`|`unalign` 的成员，承载 `size_t`|3902|

### [`ZSTDv06_match_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L565) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv06_match_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`off`](../../../mars/zstd/lib/legacy/zstd_v06.c#L566)|`U32`|`ZSTDv06_match_t` 的成员，承载 `U32`|3902|
|[`len`](../../../mars/zstd/lib/legacy/zstd_v06.c#L567)|`U32`|`ZSTDv06_match_t` 的成员，承载 `U32`|3902|

### [`ZSTDv06_optimal_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L570) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv06_optimal_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`price`](../../../mars/zstd/lib/legacy/zstd_v06.c#L571)|`U32`|`ZSTDv06_optimal_t` 的成员，承载 `U32`|3902|
|[`off`](../../../mars/zstd/lib/legacy/zstd_v06.c#L572)|`U32`|`ZSTDv06_optimal_t` 的成员，承载 `U32`|3902|
|[`mlen`](../../../mars/zstd/lib/legacy/zstd_v06.c#L573)|`U32`|`ZSTDv06_optimal_t` 的成员，承载 `U32`|3902|
|[`litlen`](../../../mars/zstd/lib/legacy/zstd_v06.c#L574)|`U32`|`ZSTDv06_optimal_t` 的成员，承载 `U32`|3902|
|[`rep`](../../../mars/zstd/lib/legacy/zstd_v06.c#L575)|`U32`|`ZSTDv06_optimal_t` 的成员，承载 `U32`|3902|

### [`ZSTDv06_stats_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L578) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv06_stats_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`unused`](../../../mars/zstd/lib/legacy/zstd_v06.c#L579)|`U32`|`ZSTDv06_stats_t` 的成员，承载 `U32`|3902|

### [`seqStore_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L582) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/lib/legacy/zstd_v06.c#L583)|`void*`|缓冲区|3902|
|[`offsetStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L584)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3902|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v06.c#L585)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3902|
|[`offCodeStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L586)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3902|
|[`litStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L587)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3902|
|[`lit`](../../../mars/zstd/lib/legacy/zstd_v06.c#L588)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3902|
|[`litLengthStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L589)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3902|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v06.c#L590)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3902|
|[`llCodeStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L591)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3902|
|[`matchLengthStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L592)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3902|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v06.c#L593)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3902|
|[`mlCodeStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L594)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3902|
|[`longLengthID`](../../../mars/zstd/lib/legacy/zstd_v06.c#L595)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`longLengthPos`](../../../mars/zstd/lib/legacy/zstd_v06.c#L596)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`priceTable`](../../../mars/zstd/lib/legacy/zstd_v06.c#L598)|`ZSTDv06_optimal_t*`|`seqStore_t` 的成员，承载 `ZSTDv06_optimal_t*`|3902|
|[`matchTable`](../../../mars/zstd/lib/legacy/zstd_v06.c#L599)|`ZSTDv06_match_t*`|`seqStore_t` 的成员，承载 `ZSTDv06_match_t*`|3902|
|[`matchLengthFreq`](../../../mars/zstd/lib/legacy/zstd_v06.c#L600)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3902|
|[`litLengthFreq`](../../../mars/zstd/lib/legacy/zstd_v06.c#L601)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3902|
|[`litFreq`](../../../mars/zstd/lib/legacy/zstd_v06.c#L602)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3902|
|[`offCodeFreq`](../../../mars/zstd/lib/legacy/zstd_v06.c#L603)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3902|
|[`matchLengthSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L604)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`matchSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L605)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`litLengthSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L606)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`litSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L607)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`offCodeSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L608)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`log2matchLengthSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L609)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`log2matchSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L610)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`log2litLengthSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L611)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`log2litSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L612)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`log2offCodeSum`](../../../mars/zstd/lib/legacy/zstd_v06.c#L613)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`factor`](../../../mars/zstd/lib/legacy/zstd_v06.c#L614)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`cachedPrice`](../../../mars/zstd/lib/legacy/zstd_v06.c#L615)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`cachedLitLength`](../../../mars/zstd/lib/legacy/zstd_v06.c#L616)|`U32`|`seqStore_t` 的成员，承载 `U32`|3902|
|[`cachedLiterals`](../../../mars/zstd/lib/legacy/zstd_v06.c#L617)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3902|
|[`stats`](../../../mars/zstd/lib/legacy/zstd_v06.c#L618)|`ZSTDv06_stats_t`|`seqStore_t` 的成员，承载 `ZSTDv06_stats_t`|3902|

### [`BITv06_DStream_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L832) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `BITv06_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v06.c#L833)|`size_t`|`BITv06_DStream_t` 的成员，承载 `size_t`|3902|
|[`bitsConsumed`](../../../mars/zstd/lib/legacy/zstd_v06.c#L834)|`unsigned`|`BITv06_DStream_t` 的成员，承载 `unsigned`|3902|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v06.c#L835)|`char*`|`BITv06_DStream_t` 的成员，承载 `char*`|3902|
|[`start`](../../../mars/zstd/lib/legacy/zstd_v06.c#L836)|`char*`|`BITv06_DStream_t` 的成员，承载 `char*`|3902|

### [`FSEv06_DState_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1082) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv06_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1083)|`size_t`|`FSEv06_DState_t` 的成员，承载 `size_t`|3902|
|[`table`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1084)|`void*`|`FSEv06_DState_t` 的成员，承载 `void*`|3902|

### [`FSEv06_DTableHeader`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1103) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv06_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1104)|`U16`|`FSEv06_DTableHeader` 的成员，承载 `U16`|3902|
|[`fastMode`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1105)|`U16`|`FSEv06_DTableHeader` 的成员，承载 `U16`|3902|

### [`FSEv06_decode_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1108) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv06_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1109)|`unsigned short`|`FSEv06_decode_t` 的成员，承载 `unsigned short`|3902|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1110)|`unsigned char`|`FSEv06_decode_t` 的成员，承载 `unsigned char`|3902|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v06.c#L1111)|`unsigned char`|`FSEv06_decode_t` 的成员，承载 `unsigned char`|3902|

### [`HUFv06_DEltX2`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2060) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUFv06_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2061)|`BYTE`|`HUFv06_DEltX2` 的成员，承载 `BYTE`|3902|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2062)|`BYTE`|`HUFv06_DEltX2` 的成员，承载 `BYTE`|3902|

### [`HUFv06_DEltX4`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2065) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUFv06_DEltX4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2066)|`U16`|`HUFv06_DEltX4` 的成员，承载 `U16`|3902|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2067)|`BYTE`|`HUFv06_DEltX4` 的成员，承载 `BYTE`|3902|
|[`length`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2068)|`BYTE`|长度|3902|

### [`sortedSymbol_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2071) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2072)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3902|
|[`weight`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2073)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3902|

### [`algo_time_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2764) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2765)|`U32`|`algo_time_t` 的成员，承载 `U32`|3902|
|[`decode256Time`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2766)|`U32`|`algo_time_t` 的成员，承载 `U32`|3902|

### [`ZSTDv06_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2968) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv06_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2969)|`FSEv06_DTable`|`ZSTDv06_DCtx_s` 的成员，承载 `FSEv06_DTable`|3902|
|[`OffTable`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2970)|`FSEv06_DTable`|`ZSTDv06_DCtx_s` 的成员，承载 `FSEv06_DTable`|3902|
|[`MLTable`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2971)|`FSEv06_DTable`|`ZSTDv06_DCtx_s` 的成员，承载 `FSEv06_DTable`|3902|
|[`hufTableX4`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2972)|`unsigned`|`ZSTDv06_DCtx_s` 的成员，承载 `unsigned`|3902|
|[`previousDstEnd`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2973)|`void*`|`ZSTDv06_DCtx_s` 的成员，承载 `void*`|3902|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2974)|`void*`|`ZSTDv06_DCtx_s` 的成员，承载 `void*`|3902|
|[`vBase`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2975)|`void*`|`ZSTDv06_DCtx_s` 的成员，承载 `void*`|3902|
|[`dictEnd`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2976)|`void*`|`ZSTDv06_DCtx_s` 的成员，承载 `void*`|3902|
|[`expected`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2977)|`size_t`|`ZSTDv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`headerSize`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2978)|`size_t`|`ZSTDv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`fParams`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2979)|`ZSTDv06_frameParams`|`ZSTDv06_DCtx_s` 的成员，承载 `ZSTDv06_frameParams`|3902|
|[`bType`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2980)|`blockType_t`|`ZSTDv06_DCtx_s` 的成员，承载 `blockType_t`|3902|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2982)|`ZSTDv06_dStage`|`ZSTDv06_DCtx_s` 的成员，承载 `ZSTDv06_dStage`|3902|
|[`flagRepeatTable`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2983)|`U32`|`ZSTDv06_DCtx_s` 的成员，承载 `U32`|3902|
|[`litPtr`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2984)|`BYTE*`|`ZSTDv06_DCtx_s` 的成员，承载 `BYTE*`|3902|
|[`litSize`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2985)|`size_t`|`ZSTDv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`litBuffer`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2986)|`BYTE`|`ZSTDv06_DCtx_s` 的成员，承载 `BYTE`|3902|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v06.c#L2987)|`BYTE`|`ZSTDv06_DCtx_s` 的成员，承载 `BYTE`|3902|

### [`blockProperties_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3195) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3196)|`blockType_t`|`blockProperties_t` 的成员，承载 `blockType_t`|3902|
|[`origSize`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3197)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3902|

### [`seq_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3515) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3516)|`size_t`|`seq_t` 的成员，承载 `size_t`|3902|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3517)|`size_t`|`seq_t` 的成员，承载 `size_t`|3902|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3518)|`size_t`|`seq_t` 的成员，承载 `size_t`|3902|

### [`seqState_t`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3521) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3522)|`BITv06_DStream_t`|`seqState_t` 的成员，承载 `BITv06_DStream_t`|3902|
|[`stateLL`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3523)|`FSEv06_DState_t`|`seqState_t` 的成员，承载 `FSEv06_DState_t`|3902|
|[`stateOffb`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3524)|`FSEv06_DState_t`|`seqState_t` 的成员，承载 `FSEv06_DState_t`|3902|
|[`stateML`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3525)|`FSEv06_DState_t`|`seqState_t` 的成员，承载 `FSEv06_DState_t`|3902|
|[`prevOffset`](../../../mars/zstd/lib/legacy/zstd_v06.c#L3526)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3902|

### [`ZBUFFv06_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4249) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZBUFFv06_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`zd`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4250)|`ZSTDv06_DCtx*`|`ZBUFFv06_DCtx_s` 的成员，承载 `ZSTDv06_DCtx*`|3902|
|[`fParams`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4251)|`ZSTDv06_frameParams`|`ZBUFFv06_DCtx_s` 的成员，承载 `ZSTDv06_frameParams`|3902|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4252)|`ZBUFFv06_dStage`|`ZBUFFv06_DCtx_s` 的成员，承载 `ZBUFFv06_dStage`|3902|
|[`inBuff`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4253)|`char*`|`ZBUFFv06_DCtx_s` 的成员，承载 `char*`|3902|
|[`inBuffSize`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4254)|`size_t`|`ZBUFFv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`inPos`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4255)|`size_t`|`ZBUFFv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`outBuff`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4256)|`char*`|`ZBUFFv06_DCtx_s` 的成员，承载 `char*`|3902|
|[`outBuffSize`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4257)|`size_t`|`ZBUFFv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`outStart`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4258)|`size_t`|`ZBUFFv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`outEnd`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4259)|`size_t`|`ZBUFFv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`blockSize`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4260)|`size_t`|`ZBUFFv06_DCtx_s` 的成员，承载 `size_t`|3902|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4261)|`BYTE`|`ZBUFFv06_DCtx_s` 的成员，承载 `BYTE`|3902|
|[`lhSize`](../../../mars/zstd/lib/legacy/zstd_v06.c#L4262)|`size_t`|`ZBUFFv06_DCtx_s` 的成员，承载 `size_t`|3902|

## 3903 · [`mars/zstd/lib/legacy/zstd_v06.h`](../../../mars/zstd/lib/legacy/zstd_v06.h) †

Zstandard 压缩工具链 / lib / legacy。上游：`3891`、`3902`。下游：`stddef.h`。

### [`ZSTDv06_frameParams_s`](../../../mars/zstd/lib/legacy/zstd_v06.h#L93) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv06_frameParams_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`frameContentSize`](../../../mars/zstd/lib/legacy/zstd_v06.h#L94)|`unsigned long long`|`ZSTDv06_frameParams_s` 的成员，承载 `unsigned long long`|3903|
|[`windowLog`](../../../mars/zstd/lib/legacy/zstd_v06.h#L95)|`unsigned`|`ZSTDv06_frameParams_s` 的成员，承载 `unsigned`|3903|

## 3904 · [`mars/zstd/lib/legacy/zstd_v07.c`](../../../mars/zstd/lib/legacy/zstd_v07.c) †

Zstandard 压缩工具链 / lib / legacy。上游：—。下游：`error_private.h`、`immintrin.h`、`intrin.h`、`3905`、`stddef.h`、`stdint.h`、`stdlib.h`、`string.h`、`xxhash.h`。

### [`ZSTDv07_customMem`](../../../mars/zstd/lib/legacy/zstd_v07.c#L64) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv07_customMem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`customAlloc`](../../../mars/zstd/lib/legacy/zstd_v07.c#L65)|`ZSTDv07_allocFunction`|`ZSTDv07_customMem` 的成员，承载 `ZSTDv07_allocFunction`|3904|
|[`customFree`](../../../mars/zstd/lib/legacy/zstd_v07.c#L66)|`ZSTDv07_freeFunction`|`ZSTDv07_customMem` 的成员，承载 `ZSTDv07_freeFunction`|3904|
|[`opaque`](../../../mars/zstd/lib/legacy/zstd_v07.c#L67)|`void*`|`ZSTDv07_customMem` 的成员，承载 `void*`|3904|

### [`unalign`](../../../mars/zstd/lib/legacy/zstd_v07.c#L331) · union_specifier

Zstandard 压缩工具链 / lib / legacy · `unalign`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`u16`](../../../mars/zstd/lib/legacy/zstd_v07.c#L332)|`U16`|`unalign` 的成员，承载 `U16`|3904|
|[`u32`](../../../mars/zstd/lib/legacy/zstd_v07.c#L333)|`U32`|`unalign` 的成员，承载 `U32`|3904|
|[`u64`](../../../mars/zstd/lib/legacy/zstd_v07.c#L334)|`U64`|`unalign` 的成员，承载 `U64`|3904|
|[`st`](../../../mars/zstd/lib/legacy/zstd_v07.c#L335)|`size_t`|`unalign` 的成员，承载 `size_t`|3904|

### [`BITv07_DStream_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L508) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `BITv07_DStream_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`bitContainer`](../../../mars/zstd/lib/legacy/zstd_v07.c#L509)|`size_t`|`BITv07_DStream_t` 的成员，承载 `size_t`|3904|
|[`bitsConsumed`](../../../mars/zstd/lib/legacy/zstd_v07.c#L510)|`unsigned`|`BITv07_DStream_t` 的成员，承载 `unsigned`|3904|
|[`ptr`](../../../mars/zstd/lib/legacy/zstd_v07.c#L511)|`char*`|`BITv07_DStream_t` 的成员，承载 `char*`|3904|
|[`start`](../../../mars/zstd/lib/legacy/zstd_v07.c#L512)|`char*`|`BITv07_DStream_t` 的成员，承载 `char*`|3904|

### [`FSEv07_DState_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L859) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv07_DState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/lib/legacy/zstd_v07.c#L860)|`size_t`|`FSEv07_DState_t` 的成员，承载 `size_t`|3904|
|[`table`](../../../mars/zstd/lib/legacy/zstd_v07.c#L861)|`void*`|`FSEv07_DState_t` 的成员，承载 `void*`|3904|

### [`FSEv07_DTableHeader`](../../../mars/zstd/lib/legacy/zstd_v07.c#L876) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv07_DTableHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v07.c#L877)|`U16`|`FSEv07_DTableHeader` 的成员，承载 `U16`|3904|
|[`fastMode`](../../../mars/zstd/lib/legacy/zstd_v07.c#L878)|`U16`|`FSEv07_DTableHeader` 的成员，承载 `U16`|3904|

### [`FSEv07_decode_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L881) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `FSEv07_decode_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`newState`](../../../mars/zstd/lib/legacy/zstd_v07.c#L882)|`unsigned short`|`FSEv07_decode_t` 的成员，承载 `unsigned short`|3904|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v07.c#L883)|`unsigned char`|`FSEv07_decode_t` 的成员，承载 `unsigned char`|3904|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v07.c#L884)|`unsigned char`|`FSEv07_decode_t` 的成员，承载 `unsigned char`|3904|

### [`DTableDesc`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1876) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `DTableDesc`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`maxTableLog`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1877)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3904|
|[`tableType`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1878)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3904|
|[`tableLog`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1879)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3904|
|[`reserved`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1880)|`BYTE`|`DTableDesc` 的成员，承载 `BYTE`|3904|

### [`HUFv07_DEltX2`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1893) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUFv07_DEltX2`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`byte`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1894)|`BYTE`|`HUFv07_DEltX2` 的成员，承载 `BYTE`|3904|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v07.c#L1895)|`BYTE`|`HUFv07_DEltX2` 的成员，承载 `BYTE`|3904|

### [`HUFv07_DEltX4`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2201) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `HUFv07_DEltX4`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`sequence`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2202)|`U16`|`HUFv07_DEltX4` 的成员，承载 `U16`|3904|
|[`nbBits`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2203)|`BYTE`|`HUFv07_DEltX4` 的成员，承载 `BYTE`|3904|
|[`length`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2204)|`BYTE`|长度|3904|

### [`sortedSymbol_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2207) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `sortedSymbol_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`symbol`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2208)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3904|
|[`weight`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2209)|`BYTE`|`sortedSymbol_t` 的成员，承载 `BYTE`|3904|

### [`algo_time_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2701) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `algo_time_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableTime`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2702)|`U32`|`algo_time_t` 的成员，承载 `U32`|3904|
|[`decode256Time`](../../../mars/zstd/lib/legacy/zstd_v07.c#L2703)|`U32`|`algo_time_t` 的成员，承载 `U32`|3904|

### [`ZSTDv07_match_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3043) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv07_match_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`off`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3044)|`U32`|`ZSTDv07_match_t` 的成员，承载 `U32`|3904|
|[`len`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3045)|`U32`|`ZSTDv07_match_t` 的成员，承载 `U32`|3904|

### [`ZSTDv07_optimal_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3048) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv07_optimal_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`price`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3049)|`U32`|`ZSTDv07_optimal_t` 的成员，承载 `U32`|3904|
|[`off`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3050)|`U32`|`ZSTDv07_optimal_t` 的成员，承载 `U32`|3904|
|[`mlen`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3051)|`U32`|`ZSTDv07_optimal_t` 的成员，承载 `U32`|3904|
|[`litlen`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3052)|`U32`|`ZSTDv07_optimal_t` 的成员，承载 `U32`|3904|
|[`rep`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3053)|`U32`|`ZSTDv07_optimal_t` 的成员，承载 `U32`|3904|

### [`ZSTDv07_stats_s`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3056) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv07_stats_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`unused`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3057)|`U32`|`ZSTDv07_stats_s` 的成员，承载 `U32`|3904|

### [`seqStore_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3060) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqStore_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3061)|`void*`|缓冲区|3904|
|[`offsetStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3062)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3904|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3063)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3904|
|[`offCodeStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3064)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3904|
|[`litStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3065)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3904|
|[`lit`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3066)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3904|
|[`litLengthStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3067)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3904|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3068)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3904|
|[`llCodeStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3069)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3904|
|[`matchLengthStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3070)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3904|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3071)|`U16*`|`seqStore_t` 的成员，承载 `U16*`|3904|
|[`mlCodeStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3072)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3904|
|[`longLengthID`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3073)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`longLengthPos`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3074)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`priceTable`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3076)|`ZSTDv07_optimal_t*`|`seqStore_t` 的成员，承载 `ZSTDv07_optimal_t*`|3904|
|[`matchTable`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3077)|`ZSTDv07_match_t*`|`seqStore_t` 的成员，承载 `ZSTDv07_match_t*`|3904|
|[`matchLengthFreq`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3078)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3904|
|[`litLengthFreq`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3079)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3904|
|[`litFreq`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3080)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3904|
|[`offCodeFreq`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3081)|`U32*`|`seqStore_t` 的成员，承载 `U32*`|3904|
|[`matchLengthSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3082)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`matchSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3083)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`litLengthSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3084)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`litSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3085)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`offCodeSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3086)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`log2matchLengthSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3087)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`log2matchSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3088)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`log2litLengthSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3089)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`log2litSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3090)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`log2offCodeSum`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3091)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`factor`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3092)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`cachedPrice`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3093)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`cachedLitLength`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3094)|`U32`|`seqStore_t` 的成员，承载 `U32`|3904|
|[`cachedLiterals`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3095)|`BYTE*`|`seqStore_t` 的成员，承载 `BYTE*`|3904|
|[`stats`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3096)|`ZSTDv07_stats_t`|`seqStore_t` 的成员，承载 `ZSTDv07_stats_t`|3904|

### [`ZSTDv07_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3184) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv07_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`LLTable`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3185)|`FSEv07_DTable`|`ZSTDv07_DCtx_s` 的成员，承载 `FSEv07_DTable`|3904|
|[`OffTable`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3186)|`FSEv07_DTable`|`ZSTDv07_DCtx_s` 的成员，承载 `FSEv07_DTable`|3904|
|[`MLTable`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3187)|`FSEv07_DTable`|`ZSTDv07_DCtx_s` 的成员，承载 `FSEv07_DTable`|3904|
|[`hufTable`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3188)|`HUFv07_DTable`|`ZSTDv07_DCtx_s` 的成员，承载 `HUFv07_DTable`|3904|
|[`previousDstEnd`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3189)|`void*`|`ZSTDv07_DCtx_s` 的成员，承载 `void*`|3904|
|[`base`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3190)|`void*`|`ZSTDv07_DCtx_s` 的成员，承载 `void*`|3904|
|[`vBase`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3191)|`void*`|`ZSTDv07_DCtx_s` 的成员，承载 `void*`|3904|
|[`dictEnd`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3192)|`void*`|`ZSTDv07_DCtx_s` 的成员，承载 `void*`|3904|
|[`expected`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3193)|`size_t`|`ZSTDv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`rep`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3194)|`U32`|`ZSTDv07_DCtx_s` 的成员，承载 `U32`|3904|
|[`fParams`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3195)|`ZSTDv07_frameParams`|`ZSTDv07_DCtx_s` 的成员，承载 `ZSTDv07_frameParams`|3904|
|[`bType`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3196)|`blockType_t`|`ZSTDv07_DCtx_s` 的成员，承载 `blockType_t`|3904|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3198)|`ZSTDv07_dStage`|`ZSTDv07_DCtx_s` 的成员，承载 `ZSTDv07_dStage`|3904|
|[`litEntropy`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3199)|`U32`|`ZSTDv07_DCtx_s` 的成员，承载 `U32`|3904|
|[`fseEntropy`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3200)|`U32`|`ZSTDv07_DCtx_s` 的成员，承载 `U32`|3904|
|[`xxhState`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3201)|`XXH64_state_t`|`ZSTDv07_DCtx_s` 的成员，承载 `XXH64_state_t`|3904|
|[`headerSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3202)|`size_t`|`ZSTDv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`dictID`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3203)|`U32`|`ZSTDv07_DCtx_s` 的成员，承载 `U32`|3904|
|[`litPtr`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3204)|`BYTE*`|`ZSTDv07_DCtx_s` 的成员，承载 `BYTE*`|3904|
|[`customMem`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3205)|`ZSTDv07_customMem`|`ZSTDv07_DCtx_s` 的成员，承载 `ZSTDv07_customMem`|3904|
|[`litSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3206)|`size_t`|`ZSTDv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`litBuffer`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3207)|`BYTE`|`ZSTDv07_DCtx_s` 的成员，承载 `BYTE`|3904|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3208)|`BYTE`|`ZSTDv07_DCtx_s` 的成员，承载 `BYTE`|3904|

### [`blockProperties_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3528) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `blockProperties_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`blockType`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3529)|`blockType_t`|`blockProperties_t` 的成员，承载 `blockType_t`|3904|
|[`origSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3530)|`U32`|`blockProperties_t` 的成员，承载 `U32`|3904|

### [`seq_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3852) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seq_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`litLength`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3853)|`size_t`|`seq_t` 的成员，承载 `size_t`|3904|
|[`matchLength`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3854)|`size_t`|`seq_t` 的成员，承载 `size_t`|3904|
|[`offset`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3855)|`size_t`|`seq_t` 的成员，承载 `size_t`|3904|

### [`seqState_t`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3858) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `seqState_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`DStream`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3859)|`BITv07_DStream_t`|`seqState_t` 的成员，承载 `BITv07_DStream_t`|3904|
|[`stateLL`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3860)|`FSEv07_DState_t`|`seqState_t` 的成员，承载 `FSEv07_DState_t`|3904|
|[`stateOffb`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3861)|`FSEv07_DState_t`|`seqState_t` 的成员，承载 `FSEv07_DState_t`|3904|
|[`stateML`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3862)|`FSEv07_DState_t`|`seqState_t` 的成员，承载 `FSEv07_DState_t`|3904|
|[`prevOffset`](../../../mars/zstd/lib/legacy/zstd_v07.c#L3863)|`size_t`|`seqState_t` 的成员，承载 `size_t`|3904|

### [`ZSTDv07_DDict_s`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4610) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv07_DDict_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dict`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4611)|`void*`|`ZSTDv07_DDict_s` 的成员，承载 `void*`|3904|
|[`dictSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4612)|`size_t`|`ZSTDv07_DDict_s` 的成员，承载 `size_t`|3904|
|[`refContext`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4613)|`ZSTDv07_DCtx*`|`ZSTDv07_DDict_s` 的成员，承载 `ZSTDv07_DCtx*`|3904|

### [`ZBUFFv07_DCtx_s`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4739) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZBUFFv07_DCtx_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`zd`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4740)|`ZSTDv07_DCtx*`|`ZBUFFv07_DCtx_s` 的成员，承载 `ZSTDv07_DCtx*`|3904|
|[`fParams`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4741)|`ZSTDv07_frameParams`|`ZBUFFv07_DCtx_s` 的成员，承载 `ZSTDv07_frameParams`|3904|
|[`stage`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4742)|`ZBUFFv07_dStage`|`ZBUFFv07_DCtx_s` 的成员，承载 `ZBUFFv07_dStage`|3904|
|[`inBuff`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4743)|`char*`|`ZBUFFv07_DCtx_s` 的成员，承载 `char*`|3904|
|[`inBuffSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4744)|`size_t`|`ZBUFFv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`inPos`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4745)|`size_t`|`ZBUFFv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`outBuff`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4746)|`char*`|`ZBUFFv07_DCtx_s` 的成员，承载 `char*`|3904|
|[`outBuffSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4747)|`size_t`|`ZBUFFv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`outStart`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4748)|`size_t`|`ZBUFFv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`outEnd`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4749)|`size_t`|`ZBUFFv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`blockSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4750)|`size_t`|`ZBUFFv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`headerBuffer`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4751)|`BYTE`|`ZBUFFv07_DCtx_s` 的成员，承载 `BYTE`|3904|
|[`lhSize`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4752)|`size_t`|`ZBUFFv07_DCtx_s` 的成员，承载 `size_t`|3904|
|[`customMem`](../../../mars/zstd/lib/legacy/zstd_v07.c#L4753)|`ZSTDv07_customMem`|`ZBUFFv07_DCtx_s` 的成员，承载 `ZSTDv07_customMem`|3904|

## 3905 · [`mars/zstd/lib/legacy/zstd_v07.h`](../../../mars/zstd/lib/legacy/zstd_v07.h) †

Zstandard 压缩工具链 / lib / legacy。上游：`3891`、`3904`。下游：`stddef.h`。

### [`ZSTDv07_frameParams`](../../../mars/zstd/lib/legacy/zstd_v07.h#L112) · struct_specifier

Zstandard 压缩工具链 / lib / legacy · `ZSTDv07_frameParams`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`frameContentSize`](../../../mars/zstd/lib/legacy/zstd_v07.h#L113)|`unsigned long long`|`ZSTDv07_frameParams` 的成员，承载 `unsigned long long`|3905|
|[`windowSize`](../../../mars/zstd/lib/legacy/zstd_v07.h#L114)|`unsigned`|`ZSTDv07_frameParams` 的成员，承载 `unsigned`|3905|
|[`dictID`](../../../mars/zstd/lib/legacy/zstd_v07.h#L115)|`unsigned`|`ZSTDv07_frameParams` 的成员，承载 `unsigned`|3905|
|[`checksumFlag`](../../../mars/zstd/lib/legacy/zstd_v07.h#L116)|`unsigned`|`ZSTDv07_frameParams` 的成员，承载 `unsigned`|3905|

## 3907 · [`mars/zstd/lib/zstd.h`](../../../mars/zstd/lib/zstd.h) †

Zstandard 压缩工具链 / lib。上游：`3524`、`3574`、`3683`、`3745`、`3747`、`3776`、`3777`、`3778`、`3779`、`3780`、`3781`、`3783`、`3784`、`3816`、`3817`、`3818`、`3819`、`3820`、`3821`、`3822`、`3823`、`3824`、`3825`、`3828`、`3842`、`3849`、`3868`、`3872`、`3875`、`3878`、`3880`、`3913`、`3914`、`3919`、`3920`、`3933`、`3942`、`3943`、`3945`、`3946`、`3949`、`3950`、`3958`、`3960`、`3961`、`3963`、`3966`、`3967`、`3968`、`3992`、`3993`、`3995`、`3996`、`4002`、`4006`、`4012`、`4015`、`4018`、`4019`、`4028`、`4035`。下游：`limits.h`、`stddef.h`。

### [`ZSTD_bounds`](../../../mars/zstd/lib/zstd.h#L416) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_bounds`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`error`](../../../mars/zstd/lib/zstd.h#L417)|`size_t`|`ZSTD_bounds` 的成员，承载 `size_t`|3907|
|[`lowerBound`](../../../mars/zstd/lib/zstd.h#L418)|`int`|`ZSTD_bounds` 的成员，承载 `int`|3907|
|[`upperBound`](../../../mars/zstd/lib/zstd.h#L419)|`int`|`ZSTD_bounds` 的成员，承载 `int`|3907|

### [`ZSTD_inBuffer_s`](../../../mars/zstd/lib/zstd.h#L559) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_inBuffer_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`src`](../../../mars/zstd/lib/zstd.h#L560)|`void*`|`ZSTD_inBuffer_s` 的成员，承载 `void*`|3907|
|[`size`](../../../mars/zstd/lib/zstd.h#L561)|`size_t`|大小|3907|
|[`pos`](../../../mars/zstd/lib/zstd.h#L562)|`size_t`|`ZSTD_inBuffer_s` 的成员，承载 `size_t`|3907|

### [`ZSTD_outBuffer_s`](../../../mars/zstd/lib/zstd.h#L565) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_outBuffer_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dst`](../../../mars/zstd/lib/zstd.h#L566)|`void*`|`ZSTD_outBuffer_s` 的成员，承载 `void*`|3907|
|[`size`](../../../mars/zstd/lib/zstd.h#L567)|`size_t`|大小|3907|
|[`pos`](../../../mars/zstd/lib/zstd.h#L568)|`size_t`|`ZSTD_outBuffer_s` 的成员，承载 `size_t`|3907|

### [`ZSTD_Sequence`](../../../mars/zstd/lib/zstd.h#L1098) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_Sequence`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`matchPos`](../../../mars/zstd/lib/zstd.h#L1099)|`unsigned int`|`ZSTD_Sequence` 的成员，承载 `unsigned int`|3907|
|[`offset`](../../../mars/zstd/lib/zstd.h#L1107)|`unsigned int`|`ZSTD_Sequence` 的成员，承载 `unsigned int`|3907|
|[`litLength`](../../../mars/zstd/lib/zstd.h#L1108)|`unsigned int`|`ZSTD_Sequence` 的成员，承载 `unsigned int`|3907|
|[`matchLength`](../../../mars/zstd/lib/zstd.h#L1109)|`unsigned int`|`ZSTD_Sequence` 的成员，承载 `unsigned int`|3907|
|[`rep`](../../../mars/zstd/lib/zstd.h#L1113)|`unsigned int`|`ZSTD_Sequence` 的成员，承载 `unsigned int`|3907|

### [`ZSTD_compressionParameters`](../../../mars/zstd/lib/zstd.h#L1116) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_compressionParameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`windowLog`](../../../mars/zstd/lib/zstd.h#L1118)|`unsigned`|`ZSTD_compressionParameters` 的成员，承载 `unsigned`|3907|
|[`chainLog`](../../../mars/zstd/lib/zstd.h#L1120)|`unsigned`|`ZSTD_compressionParameters` 的成员，承载 `unsigned`|3907|
|[`hashLog`](../../../mars/zstd/lib/zstd.h#L1121)|`unsigned`|`ZSTD_compressionParameters` 的成员，承载 `unsigned`|3907|
|[`searchLog`](../../../mars/zstd/lib/zstd.h#L1122)|`unsigned`|`ZSTD_compressionParameters` 的成员，承载 `unsigned`|3907|
|[`minMatch`](../../../mars/zstd/lib/zstd.h#L1123)|`unsigned`|`ZSTD_compressionParameters` 的成员，承载 `unsigned`|3907|
|[`targetLength`](../../../mars/zstd/lib/zstd.h#L1124)|`unsigned`|`ZSTD_compressionParameters` 的成员，承载 `unsigned`|3907|
|[`strategy`](../../../mars/zstd/lib/zstd.h#L1125)|`ZSTD_strategy`|`ZSTD_compressionParameters` 的成员，承载 `ZSTD_strategy`|3907|

### [`ZSTD_frameParameters`](../../../mars/zstd/lib/zstd.h#L1128) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_frameParameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`contentSizeFlag`](../../../mars/zstd/lib/zstd.h#L1129)|`int`|`ZSTD_frameParameters` 的成员，承载 `int`|3907|
|[`checksumFlag`](../../../mars/zstd/lib/zstd.h#L1130)|`int`|`ZSTD_frameParameters` 的成员，承载 `int`|3907|
|[`noDictIDFlag`](../../../mars/zstd/lib/zstd.h#L1131)|`int`|`ZSTD_frameParameters` 的成员，承载 `int`|3907|

### [`ZSTD_parameters`](../../../mars/zstd/lib/zstd.h#L1135) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_parameters`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cParams`](../../../mars/zstd/lib/zstd.h#L1136)|`ZSTD_compressionParameters`|`ZSTD_parameters` 的成员，承载 `ZSTD_compressionParameters`|3907|
|[`fParams`](../../../mars/zstd/lib/zstd.h#L1137)|`ZSTD_frameParameters`|`ZSTD_parameters` 的成员，承载 `ZSTD_frameParameters`|3907|

### [`ZSTD_customMem`](../../../mars/zstd/lib/zstd.h#L1374) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_customMem`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`customAlloc`](../../../mars/zstd/lib/zstd.h#L1375)|`ZSTD_allocFunction`|`ZSTD_customMem` 的成员，承载 `ZSTD_allocFunction`|3907|
|[`customFree`](../../../mars/zstd/lib/zstd.h#L1376)|`ZSTD_freeFunction`|`ZSTD_customMem` 的成员，承载 `ZSTD_freeFunction`|3907|
|[`opaque`](../../../mars/zstd/lib/zstd.h#L1377)|`void*`|`ZSTD_customMem` 的成员，承载 `void*`|3907|

### [`ZSTD_frameProgression`](../../../mars/zstd/lib/zstd.h#L1812) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_frameProgression`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ingested`](../../../mars/zstd/lib/zstd.h#L1813)|`unsigned long long`|`ZSTD_frameProgression` 的成员，承载 `unsigned long long`|3907|
|[`consumed`](../../../mars/zstd/lib/zstd.h#L1814)|`unsigned long long`|`ZSTD_frameProgression` 的成员，承载 `unsigned long long`|3907|
|[`produced`](../../../mars/zstd/lib/zstd.h#L1815)|`unsigned long long`|`ZSTD_frameProgression` 的成员，承载 `unsigned long long`|3907|
|[`flushed`](../../../mars/zstd/lib/zstd.h#L1816)|`unsigned long long`|`ZSTD_frameProgression` 的成员，承载 `unsigned long long`|3907|
|[`currentJobID`](../../../mars/zstd/lib/zstd.h#L1817)|`unsigned`|`ZSTD_frameProgression` 的成员，承载 `unsigned`|3907|
|[`nbActiveWorkers`](../../../mars/zstd/lib/zstd.h#L1818)|`unsigned`|`ZSTD_frameProgression` 的成员，承载 `unsigned`|3907|

### [`ZSTD_frameHeader`](../../../mars/zstd/lib/zstd.h#L2024) · struct_specifier

Zstandard 压缩工具链 / lib · `ZSTD_frameHeader`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`frameContentSize`](../../../mars/zstd/lib/zstd.h#L2026)|`unsigned long long`|`ZSTD_frameHeader` 的成员，承载 `unsigned long long`|3907|
|[`windowSize`](../../../mars/zstd/lib/zstd.h#L2027)|`unsigned long long`|`ZSTD_frameHeader` 的成员，承载 `unsigned long long`|3907|
|[`blockSizeMax`](../../../mars/zstd/lib/zstd.h#L2028)|`unsigned`|`ZSTD_frameHeader` 的成员，承载 `unsigned`|3907|
|[`frameType`](../../../mars/zstd/lib/zstd.h#L2029)|`ZSTD_frameType_e`|`ZSTD_frameHeader` 的成员，承载 `ZSTD_frameType_e`|3907|
|[`headerSize`](../../../mars/zstd/lib/zstd.h#L2030)|`unsigned`|`ZSTD_frameHeader` 的成员，承载 `unsigned`|3907|
|[`dictID`](../../../mars/zstd/lib/zstd.h#L2031)|`unsigned`|`ZSTD_frameHeader` 的成员，承载 `unsigned`|3907|
|[`checksumFlag`](../../../mars/zstd/lib/zstd.h#L2032)|`unsigned`|`ZSTD_frameHeader` 的成员，承载 `unsigned`|3907|

## 3911 · [`mars/zstd/programs/benchfn.c`](../../../mars/zstd/programs/benchfn.c)

Zstandard 压缩工具链 / 命令行工具。上游：—。下游：`assert.h`、`3912`、`3923`、`stdio.h`、`stdlib.h`、`string.h`。

### [`BMK_timedFnState_s`](../../../mars/zstd/programs/benchfn.c#L160) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_timedFnState_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`timeSpent_ns`](../../../mars/zstd/programs/benchfn.c#L161)|`PTime`|`BMK_timedFnState_s` 的成员，承载 `PTime`|3911|
|[`timeBudget_ns`](../../../mars/zstd/programs/benchfn.c#L162)|`PTime`|`BMK_timedFnState_s` 的成员，承载 `PTime`|3911|
|[`runBudget_ns`](../../../mars/zstd/programs/benchfn.c#L163)|`PTime`|`BMK_timedFnState_s` 的成员，承载 `PTime`|3911|
|[`fastestRun`](../../../mars/zstd/programs/benchfn.c#L164)|`BMK_runTime_t`|`BMK_timedFnState_s` 的成员，承载 `BMK_runTime_t`|3911|
|[`nbLoops`](../../../mars/zstd/programs/benchfn.c#L165)|`unsigned`|`BMK_timedFnState_s` 的成员，承载 `unsigned`|3911|
|[`coolTime`](../../../mars/zstd/programs/benchfn.c#L166)|`UTIL_time_t`|`BMK_timedFnState_s` 的成员，承载 `UTIL_time_t`|3911|

## 3912 · [`mars/zstd/programs/benchfn.h`](../../../mars/zstd/programs/benchfn.h) †

Zstandard 压缩工具链 / 命令行工具。上游：`3911`、`3913`。下游：`stddef.h`。

### [`BMK_runTime_t`](../../../mars/zstd/programs/benchfn.h#L31) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_runTime_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`nanoSecPerRun`](../../../mars/zstd/programs/benchfn.h#L32)|`double`|`BMK_runTime_t` 的成员，承载 `double`|3912|
|[`sumOfReturn`](../../../mars/zstd/programs/benchfn.h#L33)|`size_t`|`BMK_runTime_t` 的成员，承载 `size_t`|3912|

### [`BMK_runOutcome_t`](../../../mars/zstd/programs/benchfn.h#L45) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_runOutcome_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_never_ever_use_directly`](../../../mars/zstd/programs/benchfn.h#L46)|`BMK_runTime_t`|`BMK_runOutcome_t` 的成员，承载 `BMK_runTime_t`|3912|
|[`error_result_never_ever_use_directly`](../../../mars/zstd/programs/benchfn.h#L47)|`size_t`|`BMK_runOutcome_t` 的成员，承载 `size_t`|3912|
|[`error_tag_never_ever_use_directly`](../../../mars/zstd/programs/benchfn.h#L48)|`int`|`BMK_runOutcome_t` 的成员，承载 `int`|3912|

### [`BMK_benchParams_t`](../../../mars/zstd/programs/benchfn.h#L62) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_benchParams_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`benchFn`](../../../mars/zstd/programs/benchfn.h#L63)|`BMK_benchFn_t`|`BMK_benchParams_t` 的成员，承载 `BMK_benchFn_t`|3912|
|[`benchPayload`](../../../mars/zstd/programs/benchfn.h#L64)|`void*`|`BMK_benchParams_t` 的成员，承载 `void*`|3912|
|[`initFn`](../../../mars/zstd/programs/benchfn.h#L66)|`BMK_initFn_t`|`BMK_benchParams_t` 的成员，承载 `BMK_initFn_t`|3912|
|[`initPayload`](../../../mars/zstd/programs/benchfn.h#L67)|`void*`|`BMK_benchParams_t` 的成员，承载 `void*`|3912|
|[`errorFn`](../../../mars/zstd/programs/benchfn.h#L69)|`BMK_errorFn_t`|`BMK_benchParams_t` 的成员，承载 `BMK_errorFn_t`|3912|
|[`blockCount`](../../../mars/zstd/programs/benchfn.h#L74)|`size_t`|`BMK_benchParams_t` 的成员，承载 `size_t`|3912|
|[`srcBuffers`](../../../mars/zstd/programs/benchfn.h#L77)|`void*`|`BMK_benchParams_t` 的成员，承载 `void*`|3912|
|[`srcSizes`](../../../mars/zstd/programs/benchfn.h#L78)|`size_t*`|`BMK_benchParams_t` 的成员，承载 `size_t*`|3912|
|[`dstBuffers`](../../../mars/zstd/programs/benchfn.h#L79)|`void*`|`BMK_benchParams_t` 的成员，承载 `void*`|3912|
|[`dstCapacities`](../../../mars/zstd/programs/benchfn.h#L81)|`size_t*`|`BMK_benchParams_t` 的成员，承载 `size_t*`|3912|
|[`blockResults`](../../../mars/zstd/programs/benchfn.h#L82)|`size_t*`|`BMK_benchParams_t` 的成员，承载 `size_t*`|3912|

### [`BMK_timedFnState_shell`](../../../mars/zstd/programs/benchfn.h#L164) · union_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_timedFnState_shell`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`never_access_space`](../../../mars/zstd/programs/benchfn.h#L165)|`char`|`BMK_timedFnState_shell` 的成员，承载 `char`|3912|
|[`alignment_enforcer`](../../../mars/zstd/programs/benchfn.h#L166)|`long long`|`BMK_timedFnState_shell` 的成员，承载 `long long`|3912|

## 3913 · [`mars/zstd/programs/benchzstd.c`](../../../mars/zstd/programs/benchzstd.c) †

Zstandard 压缩工具链 / 命令行工具。上游：—。下游：`assert.h`、`errno.h`、`3907`、`3912`、`3914`、`3916`、`3921`、`3923`、`3925`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`xxhash.h`、`zstd_errors.h`。

### [`blockParam_t`](../../../mars/zstd/programs/benchzstd.c#L159) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `blockParam_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcPtr`](../../../mars/zstd/programs/benchzstd.c#L160)|`void*`|`blockParam_t` 的成员，承载 `void*`|3913|
|[`srcSize`](../../../mars/zstd/programs/benchzstd.c#L161)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|3913|
|[`cPtr`](../../../mars/zstd/programs/benchzstd.c#L162)|`void*`|`blockParam_t` 的成员，承载 `void*`|3913|
|[`cRoom`](../../../mars/zstd/programs/benchzstd.c#L163)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|3913|
|[`cSize`](../../../mars/zstd/programs/benchzstd.c#L164)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|3913|
|[`resPtr`](../../../mars/zstd/programs/benchzstd.c#L165)|`void*`|`blockParam_t` 的成员，承载 `void*`|3913|
|[`resSize`](../../../mars/zstd/programs/benchzstd.c#L166)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|3913|

### [`BMK_initCCtxArgs`](../../../mars/zstd/programs/benchzstd.c#L208) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_initCCtxArgs`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cctx`](../../../mars/zstd/programs/benchzstd.c#L209)|`ZSTD_CCtx*`|`BMK_initCCtxArgs` 的成员，承载 `ZSTD_CCtx*`|3913|
|[`dictBuffer`](../../../mars/zstd/programs/benchzstd.c#L210)|`void*`|`BMK_initCCtxArgs` 的成员，承载 `void*`|3913|
|[`dictBufferSize`](../../../mars/zstd/programs/benchzstd.c#L211)|`size_t`|`BMK_initCCtxArgs` 的成员，承载 `size_t`|3913|
|[`cLevel`](../../../mars/zstd/programs/benchzstd.c#L212)|`int`|`BMK_initCCtxArgs` 的成员，承载 `int`|3913|
|[`comprParams`](../../../mars/zstd/programs/benchzstd.c#L213)|`ZSTD_compressionParameters*`|`BMK_initCCtxArgs` 的成员，承载 `ZSTD_compressionParameters*`|3913|
|[`adv`](../../../mars/zstd/programs/benchzstd.c#L214)|`BMK_advancedParams_t*`|`BMK_initCCtxArgs` 的成员，承载 `BMK_advancedParams_t*`|3913|

### [`BMK_initDCtxArgs`](../../../mars/zstd/programs/benchzstd.c#L223) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_initDCtxArgs`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dctx`](../../../mars/zstd/programs/benchzstd.c#L224)|`ZSTD_DCtx*`|`BMK_initDCtxArgs` 的成员，承载 `ZSTD_DCtx*`|3913|
|[`dictBuffer`](../../../mars/zstd/programs/benchzstd.c#L225)|`void*`|`BMK_initDCtxArgs` 的成员，承载 `void*`|3913|
|[`dictBufferSize`](../../../mars/zstd/programs/benchzstd.c#L226)|`size_t`|`BMK_initDCtxArgs` 的成员，承载 `size_t`|3913|

## 3914 · [`mars/zstd/programs/benchzstd.h`](../../../mars/zstd/programs/benchzstd.h) †

Zstandard 压缩工具链 / 命令行工具。上游：`3913`、`3933`。下游：`3907`、`stddef.h`。

### [`BMK_benchResult_t`](../../../mars/zstd/programs/benchzstd.h#L47) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_benchResult_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cSize`](../../../mars/zstd/programs/benchzstd.h#L48)|`size_t`|`BMK_benchResult_t` 的成员，承载 `size_t`|3914|
|[`cSpeed`](../../../mars/zstd/programs/benchzstd.h#L49)|`unsigned long long`|`BMK_benchResult_t` 的成员，承载 `unsigned long long`|3914|
|[`dSpeed`](../../../mars/zstd/programs/benchzstd.h#L50)|`unsigned long long`|`BMK_benchResult_t` 的成员，承载 `unsigned long long`|3914|
|[`cMem`](../../../mars/zstd/programs/benchzstd.h#L51)|`size_t`|`BMK_benchResult_t` 的成员，承载 `size_t`|3914|

### [`BMK_advancedParams_t`](../../../mars/zstd/programs/benchzstd.h#L99) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `BMK_advancedParams_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mode`](../../../mars/zstd/programs/benchzstd.h#L100)|`BMK_mode_t`|`BMK_advancedParams_t` 的成员，承载 `BMK_mode_t`|3914|
|[`nbSeconds`](../../../mars/zstd/programs/benchzstd.h#L101)|`unsigned`|`BMK_advancedParams_t` 的成员，承载 `unsigned`|3914|
|[`blockSize`](../../../mars/zstd/programs/benchzstd.h#L102)|`size_t`|`BMK_advancedParams_t` 的成员，承载 `size_t`|3914|
|[`nbWorkers`](../../../mars/zstd/programs/benchzstd.h#L103)|`int`|`BMK_advancedParams_t` 的成员，承载 `int`|3914|
|[`realTime`](../../../mars/zstd/programs/benchzstd.h#L104)|`unsigned`|`BMK_advancedParams_t` 的成员，承载 `unsigned`|3914|
|[`additionalParam`](../../../mars/zstd/programs/benchzstd.h#L105)|`int`|`BMK_advancedParams_t` 的成员，承载 `int`|3914|
|[`ldmFlag`](../../../mars/zstd/programs/benchzstd.h#L106)|`int`|`BMK_advancedParams_t` 的成员，承载 `int`|3914|
|[`ldmMinMatch`](../../../mars/zstd/programs/benchzstd.h#L107)|`int`|`BMK_advancedParams_t` 的成员，承载 `int`|3914|
|[`ldmHashLog`](../../../mars/zstd/programs/benchzstd.h#L108)|`int`|`BMK_advancedParams_t` 的成员，承载 `int`|3914|
|[`ldmBucketSizeLog`](../../../mars/zstd/programs/benchzstd.h#L109)|`int`|`BMK_advancedParams_t` 的成员，承载 `int`|3914|
|[`ldmHashRateLog`](../../../mars/zstd/programs/benchzstd.h#L110)|`int`|`BMK_advancedParams_t` 的成员，承载 `int`|3914|
|[`literalCompressionMode`](../../../mars/zstd/programs/benchzstd.h#L111)|`ZSTD_literalCompressionMode_e`|`BMK_advancedParams_t` 的成员，承载 `ZSTD_literalCompressionMode_e`|3914|

## 3917 · [`mars/zstd/programs/dibio.c`](../../../mars/zstd/programs/dibio.c) †

Zstandard 压缩工具链 / 命令行工具。上游：—。下游：`assert.h`、`errno.h`、`error_private.h`、`3918`、`3921`、`3923`、`3925`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`。

### [`fileStats`](../../../mars/zstd/programs/dibio.c#L241) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `fileStats`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`totalSizeToLoad`](../../../mars/zstd/programs/dibio.c#L242)|`U64`|`fileStats` 的成员，承载 `U64`|3917|
|[`oneSampleTooLarge`](../../../mars/zstd/programs/dibio.c#L243)|`unsigned`|`fileStats` 的成员，承载 `unsigned`|3917|
|[`nbSamples`](../../../mars/zstd/programs/dibio.c#L244)|`unsigned`|`fileStats` 的成员，承载 `unsigned`|3917|

## 3919 · [`mars/zstd/programs/fileio.c`](../../../mars/zstd/programs/fileio.c) †

Zstandard 压缩工具链 / 命令行工具。上游：—。下游：`assert.h`、`errno.h`、`execinfo.h`、`io.h`、`limits.h`、`lz4.h`、`lz4frame.h`、`lzma.h`、`3907`、`3920`、`3921`、`3923`、`3925`、`mem.h`、`signal.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/stat.h`、`windows.h`、`zlib.h`、`zstd_errors.h`。

### [`FIO_display_prefs_s`](../../../mars/zstd/programs/fileio.c#L83) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `FIO_display_prefs_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`displayLevel`](../../../mars/zstd/programs/fileio.c#L84)|`int`|`FIO_display_prefs_s` 的成员，承载 `int`|3919|
|[`noProgress`](../../../mars/zstd/programs/fileio.c#L86)|`U32`|`FIO_display_prefs_s` 的成员，承载 `U32`|3919|

### [`FIO_prefs_s`](../../../mars/zstd/programs/fileio.c#L306) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `FIO_prefs_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`compressionType`](../../../mars/zstd/programs/fileio.c#L308)|`FIO_compressionType_t`|`FIO_prefs_s` 的成员，承载 `FIO_compressionType_t`|3919|
|[`sparseFileSupport`](../../../mars/zstd/programs/fileio.c#L309)|`U32`|`FIO_prefs_s` 的成员，承载 `U32`|3919|
|[`dictIDFlag`](../../../mars/zstd/programs/fileio.c#L310)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`checksumFlag`](../../../mars/zstd/programs/fileio.c#L311)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`blockSize`](../../../mars/zstd/programs/fileio.c#L312)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`overlapLog`](../../../mars/zstd/programs/fileio.c#L313)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`adaptiveMode`](../../../mars/zstd/programs/fileio.c#L314)|`U32`|`FIO_prefs_s` 的成员，承载 `U32`|3919|
|[`rsyncable`](../../../mars/zstd/programs/fileio.c#L315)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`minAdaptLevel`](../../../mars/zstd/programs/fileio.c#L316)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`maxAdaptLevel`](../../../mars/zstd/programs/fileio.c#L317)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`ldmFlag`](../../../mars/zstd/programs/fileio.c#L318)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`ldmHashLog`](../../../mars/zstd/programs/fileio.c#L319)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`ldmMinMatch`](../../../mars/zstd/programs/fileio.c#L320)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`ldmBucketSizeLog`](../../../mars/zstd/programs/fileio.c#L321)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`ldmHashRateLog`](../../../mars/zstd/programs/fileio.c#L322)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`streamSrcSize`](../../../mars/zstd/programs/fileio.c#L323)|`size_t`|`FIO_prefs_s` 的成员，承载 `size_t`|3919|
|[`targetCBlockSize`](../../../mars/zstd/programs/fileio.c#L324)|`size_t`|`FIO_prefs_s` 的成员，承载 `size_t`|3919|
|[`srcSizeHint`](../../../mars/zstd/programs/fileio.c#L325)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`testMode`](../../../mars/zstd/programs/fileio.c#L326)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`literalCompressionMode`](../../../mars/zstd/programs/fileio.c#L327)|`ZSTD_literalCompressionMode_e`|`FIO_prefs_s` 的成员，承载 `ZSTD_literalCompressionMode_e`|3919|
|[`removeSrcFile`](../../../mars/zstd/programs/fileio.c#L330)|`U32`|`FIO_prefs_s` 的成员，承载 `U32`|3919|
|[`overwrite`](../../../mars/zstd/programs/fileio.c#L331)|`U32`|`FIO_prefs_s` 的成员，承载 `U32`|3919|
|[`memLimit`](../../../mars/zstd/programs/fileio.c#L334)|`unsigned`|`FIO_prefs_s` 的成员，承载 `unsigned`|3919|
|[`nbWorkers`](../../../mars/zstd/programs/fileio.c#L335)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|
|[`excludeCompressedFiles`](../../../mars/zstd/programs/fileio.c#L337)|`int`|`FIO_prefs_s` 的成员，承载 `int`|3919|

### [`cRess_t`](../../../mars/zstd/programs/fileio.c#L770) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `cRess_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcFile`](../../../mars/zstd/programs/fileio.c#L771)|`FILE*`|`cRess_t` 的成员，承载 `FILE*`|3919|
|[`dstFile`](../../../mars/zstd/programs/fileio.c#L772)|`FILE*`|`cRess_t` 的成员，承载 `FILE*`|3919|
|[`srcBuffer`](../../../mars/zstd/programs/fileio.c#L773)|`void*`|`cRess_t` 的成员，承载 `void*`|3919|
|[`srcBufferSize`](../../../mars/zstd/programs/fileio.c#L774)|`size_t`|`cRess_t` 的成员，承载 `size_t`|3919|
|[`dstBuffer`](../../../mars/zstd/programs/fileio.c#L775)|`void*`|`cRess_t` 的成员，承载 `void*`|3919|
|[`dstBufferSize`](../../../mars/zstd/programs/fileio.c#L776)|`size_t`|`cRess_t` 的成员，承载 `size_t`|3919|
|[`dictFileName`](../../../mars/zstd/programs/fileio.c#L777)|`char*`|`cRess_t` 的成员，承载 `char*`|3919|
|[`cctx`](../../../mars/zstd/programs/fileio.c#L778)|`ZSTD_CStream*`|`cRess_t` 的成员，承载 `ZSTD_CStream*`|3919|

### [`dRess_t`](../../../mars/zstd/programs/fileio.c#L1708) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `dRess_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcBuffer`](../../../mars/zstd/programs/fileio.c#L1709)|`void*`|`dRess_t` 的成员，承载 `void*`|3919|
|[`srcBufferSize`](../../../mars/zstd/programs/fileio.c#L1710)|`size_t`|`dRess_t` 的成员，承载 `size_t`|3919|
|[`srcBufferLoaded`](../../../mars/zstd/programs/fileio.c#L1711)|`size_t`|`dRess_t` 的成员，承载 `size_t`|3919|
|[`dstBuffer`](../../../mars/zstd/programs/fileio.c#L1712)|`void*`|`dRess_t` 的成员，承载 `void*`|3919|
|[`dstBufferSize`](../../../mars/zstd/programs/fileio.c#L1713)|`size_t`|`dRess_t` 的成员，承载 `size_t`|3919|
|[`dctx`](../../../mars/zstd/programs/fileio.c#L1714)|`ZSTD_DStream*`|`dRess_t` 的成员，承载 `ZSTD_DStream*`|3919|
|[`dstFile`](../../../mars/zstd/programs/fileio.c#L1715)|`FILE*`|`dRess_t` 的成员，承载 `FILE*`|3919|

### [`fileInfo_t`](../../../mars/zstd/programs/fileio.c#L2622) · struct_specifier

Zstandard 压缩工具链 / 命令行工具 · `fileInfo_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`decompressedSize`](../../../mars/zstd/programs/fileio.c#L2623)|`U64`|`fileInfo_t` 的成员，承载 `U64`|3919|
|[`compressedSize`](../../../mars/zstd/programs/fileio.c#L2624)|`U64`|`fileInfo_t` 的成员，承载 `U64`|3919|
|[`windowSize`](../../../mars/zstd/programs/fileio.c#L2625)|`U64`|`fileInfo_t` 的成员，承载 `U64`|3919|
|[`numActualFrames`](../../../mars/zstd/programs/fileio.c#L2626)|`int`|`fileInfo_t` 的成员，承载 `int`|3919|
|[`numSkippableFrames`](../../../mars/zstd/programs/fileio.c#L2627)|`int`|`fileInfo_t` 的成员，承载 `int`|3919|
|[`decompUnavailable`](../../../mars/zstd/programs/fileio.c#L2628)|`int`|`fileInfo_t` 的成员，承载 `int`|3919|
|[`usesCheck`](../../../mars/zstd/programs/fileio.c#L2629)|`int`|`fileInfo_t` 的成员，承载 `int`|3919|
|[`nbFiles`](../../../mars/zstd/programs/fileio.c#L2630)|`U32`|`fileInfo_t` 的成员，承载 `U32`|3919|

## 3945 · [`mars/zstd/tests/decodecorpus.c`](../../../mars/zstd/tests/decodecorpus.c)

Zstandard 压缩工具链 / 测试用例。上游：—。下游：`limits.h`、`3907`、`math.h`、`mem.h`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zdict.h`、`zstd_compress.c`、`zstd_internal.h`。

### [`frameHeader_t`](../../../mars/zstd/tests/decodecorpus.c#L190) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `frameHeader_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`contentSize`](../../../mars/zstd/tests/decodecorpus.c#L191)|`size_t`|`frameHeader_t` 的成员，承载 `size_t`|3945|
|[`windowSize`](../../../mars/zstd/tests/decodecorpus.c#L192)|`unsigned`|`frameHeader_t` 的成员，承载 `unsigned`|3945|

### [`cblockStats_t`](../../../mars/zstd/tests/decodecorpus.c#L196) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `cblockStats_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`rep`](../../../mars/zstd/tests/decodecorpus.c#L197)|`U32`|`cblockStats_t` 的成员，承载 `U32`|3945|
|[`hufInit`](../../../mars/zstd/tests/decodecorpus.c#L199)|`int`|`cblockStats_t` 的成员，承载 `int`|3945|
|[`hufDist`](../../../mars/zstd/tests/decodecorpus.c#L201)|`BYTE`|`cblockStats_t` 的成员，承载 `BYTE`|3945|
|[`hufTable`](../../../mars/zstd/tests/decodecorpus.c#L202)|`U32`|`cblockStats_t` 的成员，承载 `U32`|3945|
|[`fseInit`](../../../mars/zstd/tests/decodecorpus.c#L204)|`int`|`cblockStats_t` 的成员，承载 `int`|3945|
|[`offcodeCTable`](../../../mars/zstd/tests/decodecorpus.c#L205)|`FSE_CTable`|`cblockStats_t` 的成员，承载 `FSE_CTable`|3945|
|[`matchlengthCTable`](../../../mars/zstd/tests/decodecorpus.c#L206)|`FSE_CTable`|`cblockStats_t` 的成员，承载 `FSE_CTable`|3945|
|[`litlengthCTable`](../../../mars/zstd/tests/decodecorpus.c#L207)|`FSE_CTable`|`cblockStats_t` 的成员，承载 `FSE_CTable`|3945|
|[`litlengthSymbolSet`](../../../mars/zstd/tests/decodecorpus.c#L211)|`BYTE`|`cblockStats_t` 的成员，承载 `BYTE`|3945|
|[`offsetSymbolSet`](../../../mars/zstd/tests/decodecorpus.c#L212)|`BYTE`|`cblockStats_t` 的成员，承载 `BYTE`|3945|
|[`matchlengthSymbolSet`](../../../mars/zstd/tests/decodecorpus.c#L213)|`BYTE`|`cblockStats_t` 的成员，承载 `BYTE`|3945|

### [`frame_t`](../../../mars/zstd/tests/decodecorpus.c#L216) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `frame_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/zstd/tests/decodecorpus.c#L217)|`void*`|数据|3945|
|[`dataStart`](../../../mars/zstd/tests/decodecorpus.c#L218)|`void*`|`frame_t` 的成员，承载 `void*`|3945|
|[`dataEnd`](../../../mars/zstd/tests/decodecorpus.c#L219)|`void*`|`frame_t` 的成员，承载 `void*`|3945|
|[`src`](../../../mars/zstd/tests/decodecorpus.c#L221)|`void*`|`frame_t` 的成员，承载 `void*`|3945|
|[`srcStart`](../../../mars/zstd/tests/decodecorpus.c#L222)|`void*`|`frame_t` 的成员，承载 `void*`|3945|
|[`srcEnd`](../../../mars/zstd/tests/decodecorpus.c#L223)|`void*`|`frame_t` 的成员，承载 `void*`|3945|
|[`header`](../../../mars/zstd/tests/decodecorpus.c#L225)|`frameHeader_t`|`frame_t` 的成员，承载 `frameHeader_t`|3945|
|[`stats`](../../../mars/zstd/tests/decodecorpus.c#L227)|`cblockStats_t`|`frame_t` 的成员，承载 `cblockStats_t`|3945|
|[`oldStats`](../../../mars/zstd/tests/decodecorpus.c#L228)|`cblockStats_t`|`frame_t` 的成员，承载 `cblockStats_t`|3945|

### [`dictInfo`](../../../mars/zstd/tests/decodecorpus.c#L231) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `dictInfo`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`useDict`](../../../mars/zstd/tests/decodecorpus.c#L232)|`int`|`dictInfo` 的成员，承载 `int`|3945|
|[`dictID`](../../../mars/zstd/tests/decodecorpus.c#L233)|`U32`|`dictInfo` 的成员，承载 `U32`|3945|
|[`dictContentSize`](../../../mars/zstd/tests/decodecorpus.c#L234)|`size_t`|`dictInfo` 的成员，承载 `size_t`|3945|
|[`dictContent`](../../../mars/zstd/tests/decodecorpus.c#L235)|`BYTE*`|`dictInfo` 的成员，承载 `BYTE*`|3945|

### [`匿名@253`](../../../mars/zstd/tests/decodecorpus.c#L253) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `匿名@253`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`contentSize`](../../../mars/zstd/tests/decodecorpus.c#L254)|`int`|`匿名@253` 的成员，承载 `int`|3945|

## 3955 · [`mars/zstd/tests/fuzz/fuzz.py`](../../../mars/zstd/tests/fuzz/fuzz.py)

Zstandard 压缩工具链 / 测试用例 / fuzz。上游：—。下游：`argparse`、`contextlib`、`os`、`re`、`shlex`、`shutil`、`subprocess`、`sys`、`tempfile`。

### [`InputType`](../../../mars/zstd/tests/fuzz/fuzz.py#L27) · class_definition

Zstandard 压缩工具链 / 测试用例 / fuzz · `InputType`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`RAW_DATA`](../../../mars/zstd/tests/fuzz/fuzz.py#L28)|`动态类型`|`InputType` 的成员，承载 `动态类型`|3955|
|[`COMPRESSED_DATA`](../../../mars/zstd/tests/fuzz/fuzz.py#L29)|`动态类型`|`InputType` 的成员，承载 `动态类型`|3955|
|[`DICTIONARY_DATA`](../../../mars/zstd/tests/fuzz/fuzz.py#L30)|`动态类型`|`InputType` 的成员，承载 `动态类型`|3955|

### [`FrameType`](../../../mars/zstd/tests/fuzz/fuzz.py#L33) · class_definition

Zstandard 压缩工具链 / 测试用例 / fuzz · `FrameType`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`ZSTD`](../../../mars/zstd/tests/fuzz/fuzz.py#L34)|`动态类型`|`FrameType` 的成员，承载 `动态类型`|3955|
|[`BLOCK`](../../../mars/zstd/tests/fuzz/fuzz.py#L35)|`动态类型`|`FrameType` 的成员，承载 `动态类型`|3955|

### [`TargetInfo`](../../../mars/zstd/tests/fuzz/fuzz.py#L38) · class_definition

Zstandard 压缩工具链 / 测试用例 / fuzz · `TargetInfo`；代表操作：`__init__`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`input_type`](../../../mars/zstd/tests/fuzz/fuzz.py#L40)|`动态类型`|`TargetInfo` 的成员，承载 `动态类型`|3955|
|[`frame_type`](../../../mars/zstd/tests/fuzz/fuzz.py#L41)|`动态类型`|`TargetInfo` 的成员，承载 `动态类型`|3955|

## 3956 · [`mars/zstd/tests/fuzz/fuzz_data_producer.c`](../../../mars/zstd/tests/fuzz/fuzz_data_producer.c)

Zstandard 压缩工具链 / 测试用例 / fuzz。上游：—。下游：`3957`。

### [`FUZZ_dataProducer_s`](../../../mars/zstd/tests/fuzz/fuzz_data_producer.c#L12) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / fuzz · `FUZZ_dataProducer_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/zstd/tests/fuzz/fuzz_data_producer.c#L13)|`uint8_t*`|数据|3956|
|[`size`](../../../mars/zstd/tests/fuzz/fuzz_data_producer.c#L14)|`size_t`|大小|3956|

## 3967 · [`mars/zstd/tests/fuzz/zstd_helpers.h`](../../../mars/zstd/tests/fuzz/zstd_helpers.h) †

Zstandard 压缩工具链 / 测试用例 / fuzz。上游：`3950`、`3951`、`3952`、`3953`、`3960`、`3962`、`3964`、`3965`、`3966`。下游：`3907`、`3957`、`stdint.h`。

### [`FUZZ_dict_t`](../../../mars/zstd/tests/fuzz/zstd_helpers.h#L36) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / fuzz · `FUZZ_dict_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buff`](../../../mars/zstd/tests/fuzz/zstd_helpers.h#L37)|`void*`|`FUZZ_dict_t` 的成员，承载 `void*`|3967|
|[`size`](../../../mars/zstd/tests/fuzz/zstd_helpers.h#L38)|`size_t`|大小|3967|

## 3968 · [`mars/zstd/tests/fuzzer.c`](../../../mars/zstd/tests/fuzzer.c) †

Zstandard 压缩工具链 / 测试用例。上游：—。下游：`assert.h`、`datagen.h`、`fse.h`、`malloc/malloc.h`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zdict.h`、`zstd_errors.h`、`zstdmt_compress.h`。

### [`mallocCounter_t`](../../../mars/zstd/tests/fuzzer.c#L148) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `mallocCounter_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`totalMalloc`](../../../mars/zstd/tests/fuzzer.c#L149)|`unsigned long long`|`mallocCounter_t` 的成员，承载 `unsigned long long`|3968|
|[`currentMalloc`](../../../mars/zstd/tests/fuzzer.c#L150)|`size_t`|`mallocCounter_t` 的成员，承载 `size_t`|3968|
|[`peakMalloc`](../../../mars/zstd/tests/fuzzer.c#L151)|`size_t`|`mallocCounter_t` 的成员，承载 `size_t`|3968|
|[`nbMalloc`](../../../mars/zstd/tests/fuzzer.c#L152)|`unsigned`|`mallocCounter_t` 的成员，承载 `unsigned`|3968|
|[`nbFree`](../../../mars/zstd/tests/fuzzer.c#L153)|`unsigned`|`mallocCounter_t` 的成员，承载 `unsigned`|3968|

## 3992 · [`mars/zstd/tests/invalidDictionaries.c`](../../../mars/zstd/tests/invalidDictionaries.c)

Zstandard 压缩工具链 / 测试用例。上游：—。下游：`3907`、`stddef.h`。

### [`dictionary_s`](../../../mars/zstd/tests/invalidDictionaries.c#L31) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `dictionary_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/zstd/tests/invalidDictionaries.c#L32)|`char*`|数据|3992|
|[`size`](../../../mars/zstd/tests/invalidDictionaries.c#L33)|`size_t`|大小|3992|

## 3996 · [`mars/zstd/tests/paramgrill.c`](../../../mars/zstd/tests/paramgrill.c) †

Zstandard 压缩工具链 / 测试用例。上游：—。下游：`assert.h`、`benchfn.h`、`benchzstd.h`、`datagen.h`、`3907`、`math.h`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zstd_errors.h`、`zstd_internal.h`。

### [`paramValues_t`](../../../mars/zstd/tests/paramgrill.c#L114) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `paramValues_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`vals`](../../../mars/zstd/tests/paramgrill.c#L115)|`U32`|`paramValues_t` 的成员，承载 `U32`|3996|

### [`memoTable_t`](../../../mars/zstd/tests/paramgrill.c#L278) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `memoTable_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`tableType`](../../../mars/zstd/tests/paramgrill.c#L279)|`memoTableType_t`|`memoTable_t` 的成员，承载 `memoTableType_t`|3996|
|[`table`](../../../mars/zstd/tests/paramgrill.c#L280)|`BYTE*`|`memoTable_t` 的成员，承载 `BYTE*`|3996|
|[`tableLen`](../../../mars/zstd/tests/paramgrill.c#L281)|`size_t`|`memoTable_t` 的成员，承载 `size_t`|3996|
|[`varArray`](../../../mars/zstd/tests/paramgrill.c#L282)|`varInds_t`|`memoTable_t` 的成员，承载 `varInds_t`|3996|
|[`varLen`](../../../mars/zstd/tests/paramgrill.c#L283)|`size_t`|`memoTable_t` 的成员，承载 `size_t`|3996|

### [`winnerInfo_t`](../../../mars/zstd/tests/paramgrill.c#L286) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `winnerInfo_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`result`](../../../mars/zstd/tests/paramgrill.c#L287)|`BMK_benchResult_t`|`winnerInfo_t` 的成员，承载 `BMK_benchResult_t`|3996|
|[`params`](../../../mars/zstd/tests/paramgrill.c#L288)|`paramValues_t`|`winnerInfo_t` 的成员，承载 `paramValues_t`|3996|

### [`constraint_t`](../../../mars/zstd/tests/paramgrill.c#L291) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `constraint_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cSpeed`](../../../mars/zstd/tests/paramgrill.c#L292)|`U32`|`constraint_t` 的成员，承载 `U32`|3996|
|[`dSpeed`](../../../mars/zstd/tests/paramgrill.c#L293)|`U32`|`constraint_t` 的成员，承载 `U32`|3996|
|[`cMem`](../../../mars/zstd/tests/paramgrill.c#L294)|`U32`|`constraint_t` 的成员，承载 `U32`|3996|

### [`winner_ll_node`](../../../mars/zstd/tests/paramgrill.c#L298) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `winner_ll_node`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`res`](../../../mars/zstd/tests/paramgrill.c#L299)|`winnerInfo_t`|`winner_ll_node` 的成员，承载 `winnerInfo_t`|3996|
|[`next`](../../../mars/zstd/tests/paramgrill.c#L300)|`winner_ll_node*`|`winner_ll_node` 的成员，承载 `winner_ll_node*`|3996|

### [`BMK_initCCtxArgs`](../../../mars/zstd/tests/paramgrill.c#L1034) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `BMK_initCCtxArgs`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cctx`](../../../mars/zstd/tests/paramgrill.c#L1035)|`ZSTD_CCtx*`|`BMK_initCCtxArgs` 的成员，承载 `ZSTD_CCtx*`|3996|
|[`dictBuffer`](../../../mars/zstd/tests/paramgrill.c#L1036)|`void*`|`BMK_initCCtxArgs` 的成员，承载 `void*`|3996|
|[`dictBufferSize`](../../../mars/zstd/tests/paramgrill.c#L1037)|`size_t`|`BMK_initCCtxArgs` 的成员，承载 `size_t`|3996|
|[`cLevel`](../../../mars/zstd/tests/paramgrill.c#L1038)|`int`|`BMK_initCCtxArgs` 的成员，承载 `int`|3996|
|[`comprParams`](../../../mars/zstd/tests/paramgrill.c#L1039)|`paramValues_t*`|`BMK_initCCtxArgs` 的成员，承载 `paramValues_t*`|3996|

### [`BMK_initDCtxArgs`](../../../mars/zstd/tests/paramgrill.c#L1057) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `BMK_initDCtxArgs`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dctx`](../../../mars/zstd/tests/paramgrill.c#L1058)|`ZSTD_DCtx*`|`BMK_initDCtxArgs` 的成员，承载 `ZSTD_DCtx*`|3996|
|[`dictBuffer`](../../../mars/zstd/tests/paramgrill.c#L1059)|`void*`|`BMK_initDCtxArgs` 的成员，承载 `void*`|3996|
|[`dictBufferSize`](../../../mars/zstd/tests/paramgrill.c#L1060)|`size_t`|`BMK_initDCtxArgs` 的成员，承载 `size_t`|3996|

### [`buffers_t`](../../../mars/zstd/tests/paramgrill.c#L1114) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `buffers_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcBuffer`](../../../mars/zstd/tests/paramgrill.c#L1115)|`void*`|`buffers_t` 的成员，承载 `void*`|3996|
|[`srcSize`](../../../mars/zstd/tests/paramgrill.c#L1116)|`size_t`|`buffers_t` 的成员，承载 `size_t`|3996|
|[`srcPtrs`](../../../mars/zstd/tests/paramgrill.c#L1117)|`void*`|`buffers_t` 的成员，承载 `void*`|3996|
|[`srcSizes`](../../../mars/zstd/tests/paramgrill.c#L1118)|`size_t*`|`buffers_t` 的成员，承载 `size_t*`|3996|
|[`dstPtrs`](../../../mars/zstd/tests/paramgrill.c#L1119)|`void*`|`buffers_t` 的成员，承载 `void*`|3996|
|[`dstCapacities`](../../../mars/zstd/tests/paramgrill.c#L1120)|`size_t*`|`buffers_t` 的成员，承载 `size_t*`|3996|
|[`dstSizes`](../../../mars/zstd/tests/paramgrill.c#L1121)|`size_t*`|`buffers_t` 的成员，承载 `size_t*`|3996|
|[`resPtrs`](../../../mars/zstd/tests/paramgrill.c#L1122)|`void*`|`buffers_t` 的成员，承载 `void*`|3996|
|[`resSizes`](../../../mars/zstd/tests/paramgrill.c#L1123)|`size_t*`|`buffers_t` 的成员，承载 `size_t*`|3996|
|[`nbBlocks`](../../../mars/zstd/tests/paramgrill.c#L1124)|`size_t`|`buffers_t` 的成员，承载 `size_t`|3996|
|[`maxBlockSize`](../../../mars/zstd/tests/paramgrill.c#L1125)|`size_t`|`buffers_t` 的成员，承载 `size_t`|3996|

### [`contexts_t`](../../../mars/zstd/tests/paramgrill.c#L1128) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `contexts_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dictSize`](../../../mars/zstd/tests/paramgrill.c#L1129)|`size_t`|`contexts_t` 的成员，承载 `size_t`|3996|
|[`dictBuffer`](../../../mars/zstd/tests/paramgrill.c#L1130)|`void*`|`contexts_t` 的成员，承载 `void*`|3996|
|[`cctx`](../../../mars/zstd/tests/paramgrill.c#L1131)|`ZSTD_CCtx*`|`contexts_t` 的成员，承载 `ZSTD_CCtx*`|3996|
|[`dctx`](../../../mars/zstd/tests/paramgrill.c#L1132)|`ZSTD_DCtx*`|`contexts_t` 的成员，承载 `ZSTD_DCtx*`|3996|

### [`level_constraints_t`](../../../mars/zstd/tests/paramgrill.c#L1793) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `level_constraints_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`cSpeed_min`](../../../mars/zstd/tests/paramgrill.c#L1794)|`U64`|`level_constraints_t` 的成员，承载 `U64`|3996|
|[`dSpeed_min`](../../../mars/zstd/tests/paramgrill.c#L1795)|`U64`|`level_constraints_t` 的成员，承载 `U64`|3996|
|[`windowLog_max`](../../../mars/zstd/tests/paramgrill.c#L1796)|`U32`|`level_constraints_t` 的成员，承载 `U32`|3996|
|[`strategy_max`](../../../mars/zstd/tests/paramgrill.c#L1797)|`ZSTD_strategy`|`level_constraints_t` 的成员，承载 `ZSTD_strategy`|3996|

## 3998 · [`mars/zstd/tests/poolTests.c`](../../../mars/zstd/tests/poolTests.c)

Zstandard 压缩工具链 / 测试用例。上游：—。下游：`pool.h`、`stddef.h`、`stdio.h`、`threading.h`、`timefn.h`、`util.h`。

### [`data`](../../../mars/zstd/tests/poolTests.c#L28) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `data`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mutex`](../../../mars/zstd/tests/poolTests.c#L29)|`ZSTD_pthread_mutex_t`|`data` 的成员，承载 `ZSTD_pthread_mutex_t`|3998|
|[`data`](../../../mars/zstd/tests/poolTests.c#L30)|`unsigned`|数据|3998|
|[`i`](../../../mars/zstd/tests/poolTests.c#L31)|`size_t`|`data` 的成员，承载 `size_t`|3998|

### [`poolTest_t`](../../../mars/zstd/tests/poolTests.c#L91) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `poolTest_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mut`](../../../mars/zstd/tests/poolTests.c#L92)|`ZSTD_pthread_mutex_t`|`poolTest_t` 的成员，承载 `ZSTD_pthread_mutex_t`|3998|
|[`countdown`](../../../mars/zstd/tests/poolTests.c#L93)|`int`|`poolTest_t` 的成员，承载 `int`|3998|
|[`val`](../../../mars/zstd/tests/poolTests.c#L94)|`int`|`poolTest_t` 的成员，承载 `int`|3998|
|[`max`](../../../mars/zstd/tests/poolTests.c#L95)|`int`|`poolTest_t` 的成员，承载 `int`|3998|
|[`cond`](../../../mars/zstd/tests/poolTests.c#L96)|`ZSTD_pthread_cond_t`|`poolTest_t` 的成员，承载 `ZSTD_pthread_cond_t`|3998|

### [`abruptEndCanary_t`](../../../mars/zstd/tests/poolTests.c#L177) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `abruptEndCanary_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`mut`](../../../mars/zstd/tests/poolTests.c#L178)|`ZSTD_pthread_mutex_t`|`abruptEndCanary_t` 的成员，承载 `ZSTD_pthread_mutex_t`|3998|
|[`val`](../../../mars/zstd/tests/poolTests.c#L179)|`int`|`abruptEndCanary_t` 的成员，承载 `int`|3998|

## 4002 · [`mars/zstd/tests/regression/config.h`](../../../mars/zstd/tests/regression/config.h)

Zstandard 压缩工具链 / 测试用例 / regression。上游：`4001`、`4007`、`4011`。下游：`3907`、`4004`、`stddef.h`。

### [`param_value_t`](../../../mars/zstd/tests/regression/config.h#L21) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `param_value_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`param`](../../../mars/zstd/tests/regression/config.h#L22)|`ZSTD_cParameter`|`param_value_t` 的成员，承载 `ZSTD_cParameter`|4002|
|[`value`](../../../mars/zstd/tests/regression/config.h#L23)|`int`|`param_value_t` 的成员，承载 `int`|4002|

### [`param_values_t`](../../../mars/zstd/tests/regression/config.h#L26) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `param_values_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`size`](../../../mars/zstd/tests/regression/config.h#L27)|`size_t`|大小|4002|
|[`data`](../../../mars/zstd/tests/regression/config.h#L28)|`param_value_t*`|数据|4002|

### [`config_t`](../../../mars/zstd/tests/regression/config.h#L34) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `config_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/zstd/tests/regression/config.h#L35)|`char*`|名称|4002|
|[`cli_args`](../../../mars/zstd/tests/regression/config.h#L40)|`char*`|`config_t` 的成员，承载 `char*`|4002|
|[`param_values`](../../../mars/zstd/tests/regression/config.h#L45)|`param_values_t`|`config_t` 的成员，承载 `param_values_t`|4002|
|[`use_dictionary`](../../../mars/zstd/tests/regression/config.h#L50)|`int`|`config_t` 的成员，承载 `int`|4002|
|[`no_pledged_src_size`](../../../mars/zstd/tests/regression/config.h#L55)|`int`|`config_t` 的成员，承载 `int`|4002|

## 4003 · [`mars/zstd/tests/regression/data.c`](../../../mars/zstd/tests/regression/data.c)

Zstandard 压缩工具链 / 测试用例 / regression。上游：—。下游：`assert.h`、`curl/curl.h`、`errno.h`、`4004`、`mem.h`、`stdio.h`、`string.h`、`sys/stat.h`、`util.h`、`xxhash.h`。

### [`curl_data_t`](../../../mars/zstd/tests/regression/data.c#L293) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `curl_data_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file`](../../../mars/zstd/tests/regression/data.c#L294)|`FILE*`|`curl_data_t` 的成员，承载 `FILE*`|4003|
|[`xxhash64`](../../../mars/zstd/tests/regression/data.c#L295)|`XXH64_state_t`|`curl_data_t` 的成员，承载 `XXH64_state_t`|4003|
|[`error`](../../../mars/zstd/tests/regression/data.c#L296)|`int`|`curl_data_t` 的成员，承载 `int`|4003|

## 4004 · [`mars/zstd/tests/regression/data.h`](../../../mars/zstd/tests/regression/data.h)

Zstandard 压缩工具链 / 测试用例 / regression。上游：`4002`、`4003`、`4007`、`4011`。下游：`stddef.h`、`stdint.h`。

### [`data_resource_t`](../../../mars/zstd/tests/regression/data.h#L22) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `data_resource_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`url`](../../../mars/zstd/tests/regression/data.h#L23)|`char*`|`data_resource_t` 的成员，承载 `char*`|4004|
|[`xxhash64`](../../../mars/zstd/tests/regression/data.h#L24)|`uint64_t`|`data_resource_t` 的成员，承载 `uint64_t`|4004|
|[`path`](../../../mars/zstd/tests/regression/data.h#L25)|`char*`|`data_resource_t` 的成员，承载 `char*`|4004|

### [`data_t`](../../../mars/zstd/tests/regression/data.h#L28) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `data_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/zstd/tests/regression/data.h#L29)|`data_resource_t`|数据|4004|
|[`dict`](../../../mars/zstd/tests/regression/data.h#L30)|`data_resource_t`|`data_t` 的成员，承载 `data_resource_t`|4004|
|[`type`](../../../mars/zstd/tests/regression/data.h#L31)|`data_type_t`|类型|4004|
|[`name`](../../../mars/zstd/tests/regression/data.h#L32)|`char*`|名称|4004|

### [`data_buffer_t`](../../../mars/zstd/tests/regression/data.h#L60) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `data_buffer_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/zstd/tests/regression/data.h#L61)|`uint8_t*`|数据|4004|
|[`size`](../../../mars/zstd/tests/regression/data.h#L62)|`size_t`|大小|4004|
|[`capacity`](../../../mars/zstd/tests/regression/data.h#L63)|`size_t`|`data_buffer_t` 的成员，承载 `size_t`|4004|

### [`data_filenames_t`](../../../mars/zstd/tests/regression/data.h#L105) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `data_filenames_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffer`](../../../mars/zstd/tests/regression/data.h#L106)|`char*`|缓冲区|4004|
|[`filenames`](../../../mars/zstd/tests/regression/data.h#L107)|`char*`|`data_filenames_t` 的成员，承载 `char*`|4004|
|[`size`](../../../mars/zstd/tests/regression/data.h#L108)|`unsigned`|大小|4004|

### [`data_buffers_t`](../../../mars/zstd/tests/regression/data.h#L125) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `data_buffers_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`buffers`](../../../mars/zstd/tests/regression/data.h#L126)|`data_buffer_t*`|`data_buffers_t` 的成员，承载 `data_buffer_t*`|4004|
|[`size`](../../../mars/zstd/tests/regression/data.h#L127)|`size_t`|大小|4004|

## 4006 · [`mars/zstd/tests/regression/method.c`](../../../mars/zstd/tests/regression/method.c)

Zstandard 压缩工具链 / 测试用例 / regression。上游：—。下游：`3907`、`4007`、`stdio.h`、`stdlib.h`。

### [`buffer_state_t`](../../../mars/zstd/tests/regression/method.c#L38) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `buffer_state_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`base`](../../../mars/zstd/tests/regression/method.c#L39)|`method_state_t`|`buffer_state_t` 的成员，承载 `method_state_t`|4006|
|[`inputs`](../../../mars/zstd/tests/regression/method.c#L40)|`data_buffers_t`|`buffer_state_t` 的成员，承载 `data_buffers_t`|4006|
|[`dictionary`](../../../mars/zstd/tests/regression/method.c#L41)|`data_buffer_t`|`buffer_state_t` 的成员，承载 `data_buffer_t`|4006|
|[`compressed`](../../../mars/zstd/tests/regression/method.c#L42)|`data_buffer_t`|`buffer_state_t` 的成员，承载 `data_buffer_t`|4006|
|[`decompressed`](../../../mars/zstd/tests/regression/method.c#L43)|`data_buffer_t`|`buffer_state_t` 的成员，承载 `data_buffer_t`|4006|

## 4007 · [`mars/zstd/tests/regression/method.h`](../../../mars/zstd/tests/regression/method.h)

Zstandard 压缩工具链 / 测试用例 / regression。上游：`4006`、`4011`。下游：`4002`、`4004`、`4009`、`stddef.h`。

### [`method_state_t`](../../../mars/zstd/tests/regression/method.h#L24) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `method_state_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`data`](../../../mars/zstd/tests/regression/method.h#L25)|`data_t*`|数据|4007|

### [`method_t`](../../../mars/zstd/tests/regression/method.h#L31) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `method_t`；代表操作：`(*compress)`、`(*destroy)`。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`name`](../../../mars/zstd/tests/regression/method.h#L32)|`char*`|名称|4007|

## 4009 · [`mars/zstd/tests/regression/result.h`](../../../mars/zstd/tests/regression/result.h)

Zstandard 压缩工具链 / 测试用例 / regression。上游：`4007`、`4008`。下游：`stddef.h`。

### [`result_data_t`](../../../mars/zstd/tests/regression/result.h#L31) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `result_data_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`total_size`](../../../mars/zstd/tests/regression/result.h#L32)|`size_t`|`result_data_t` 的成员，承载 `size_t`|4009|

### [`result_t`](../../../mars/zstd/tests/regression/result.h#L39) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `result_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`internal_error`](../../../mars/zstd/tests/regression/result.h#L40)|`result_error_t`|`result_t` 的成员，承载 `result_error_t`|4009|
|[`internal_data`](../../../mars/zstd/tests/regression/result.h#L41)|`result_data_t`|`result_t` 的成员，承载 `result_data_t`|4009|

## 4011 · [`mars/zstd/tests/regression/test.c`](../../../mars/zstd/tests/regression/test.c)

Zstandard 压缩工具链 / 测试用例 / regression。上游：—。下游：`assert.h`、`getopt.h`、`4002`、`4004`、`4007`、`stdio.h`、`string.h`。

### [`option_extra`](../../../mars/zstd/tests/regression/test.c#L79) · struct_specifier

Zstandard 压缩工具链 / 测试用例 / regression · `option_extra`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`id`](../../../mars/zstd/tests/regression/test.c#L80)|`int`|标识|4011|
|[`help`](../../../mars/zstd/tests/regression/test.c#L81)|`char*`|`option_extra` 的成员，承载 `char*`|4011|
|[`opt_type`](../../../mars/zstd/tests/regression/test.c#L82)|`option_type`|`option_extra` 的成员，承载 `option_type`|4011|
|[`value`](../../../mars/zstd/tests/regression/test.c#L83)|`char*`|`option_extra` 的成员，承载 `char*`|4011|

## 4014 · [`mars/zstd/tests/seqgen.h`](../../../mars/zstd/tests/seqgen.h)

Zstandard 压缩工具链 / 测试用例。上游：`4013`、`4019`。下游：`stddef.h`、`xxhash.h`。

### [`SEQ_stream`](../../../mars/zstd/tests/seqgen.h#L27) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `SEQ_stream`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`xxh`](../../../mars/zstd/tests/seqgen.h#L28)|`XXH64_state_t`|`SEQ_stream` 的成员，承载 `XXH64_state_t`|4014|
|[`seed`](../../../mars/zstd/tests/seqgen.h#L29)|`unsigned`|`SEQ_stream` 的成员，承载 `unsigned`|4014|
|[`state`](../../../mars/zstd/tests/seqgen.h#L30)|`int`|`SEQ_stream` 的成员，承载 `int`|4014|
|[`saved`](../../../mars/zstd/tests/seqgen.h#L31)|`unsigned`|`SEQ_stream` 的成员，承载 `unsigned`|4014|
|[`bytesLeft`](../../../mars/zstd/tests/seqgen.h#L32)|`size_t`|`SEQ_stream` 的成员，承载 `size_t`|4014|

### [`SEQ_outBuffer`](../../../mars/zstd/tests/seqgen.h#L37) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `SEQ_outBuffer`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`dst`](../../../mars/zstd/tests/seqgen.h#L38)|`void*`|`SEQ_outBuffer` 的成员，承载 `void*`|4014|
|[`size`](../../../mars/zstd/tests/seqgen.h#L39)|`size_t`|大小|4014|
|[`pos`](../../../mars/zstd/tests/seqgen.h#L40)|`size_t`|`SEQ_outBuffer` 的成员，承载 `size_t`|4014|

## 4019 · [`mars/zstd/tests/zstreamtest.c`](../../../mars/zstd/tests/zstreamtest.c) †

Zstandard 压缩工具链 / 测试用例。上游：—。下游：`assert.h`、`datagen.h`、`3907`、`4014`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`timefn.h`、`util.h`、`xxhash.h`、`zdict.h`、`zstd_errors.h`、`zstdmt_compress.h`。

### [`buffer_t`](../../../mars/zstd/tests/zstreamtest.c#L134) · struct_specifier

Zstandard 压缩工具链 / 测试用例 · `buffer_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`start`](../../../mars/zstd/tests/zstreamtest.c#L135)|`void*`|`buffer_t` 的成员，承载 `void*`|4019|
|[`size`](../../../mars/zstd/tests/zstreamtest.c#L136)|`size_t`|大小|4019|
|[`filled`](../../../mars/zstd/tests/zstreamtest.c#L137)|`size_t`|`buffer_t` 的成员，承载 `size_t`|4019|

## 4027 · [`mars/zstd/zlibWrapper/examples/minigzip.c`](../../../mars/zstd/zlibWrapper/examples/minigzip.c) †

Zstandard 压缩工具链 / zlibWrapper / 使用示例。上游：—。下游：`fcntl.h`、`io.h`、`stdio.h`、`stdlib.h`、`string.h`、`sys/mman.h`、`sys/stat.h`、`sys/types.h`、`unistd.h`、`unix.h`、`windows.h`、`zstd_zlibwrapper.h`。

### [`gzFile_s`](../../../mars/zstd/zlibWrapper/examples/minigzip.c#L169) · struct_specifier

Zstandard 压缩工具链 / zlibWrapper / 使用示例 · `gzFile_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`file`](../../../mars/zstd/zlibWrapper/examples/minigzip.c#L170)|`FILE*`|`gzFile_s` 的成员，承载 `FILE*`|4027|
|[`write`](../../../mars/zstd/zlibWrapper/examples/minigzip.c#L171)|`int`|`gzFile_s` 的成员，承载 `int`|4027|
|[`err`](../../../mars/zstd/zlibWrapper/examples/minigzip.c#L172)|`int`|`gzFile_s` 的成员，承载 `int`|4027|
|[`msg`](../../../mars/zstd/zlibWrapper/examples/minigzip.c#L173)|`char*`|`gzFile_s` 的成员，承载 `char*`|4027|
|[`strm`](../../../mars/zstd/zlibWrapper/examples/minigzip.c#L174)|`z_stream`|`gzFile_s` 的成员，承载 `z_stream`|4027|

## 4028 · [`mars/zstd/zlibWrapper/examples/zwrapbench.c`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c) †

Zstandard 压缩工具链 / zlibWrapper / 使用示例。上游：—。下游：`ctype.h`、`datagen.h`、`errno.h`、`3907`、`mem.h`、`stdio.h`、`stdlib.h`、`string.h`、`time.h`、`timefn.h`、`util.h`、`xxhash.h`、`zstd_zlibwrapper.h`。

### [`blockParam_t`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L144) · struct_specifier

Zstandard 压缩工具链 / zlibWrapper / 使用示例 · `blockParam_t`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`srcPtr`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L145)|`z_const*`|`blockParam_t` 的成员，承载 `z_const*`|4028|
|[`srcSize`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L146)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|4028|
|[`cPtr`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L147)|`char*`|`blockParam_t` 的成员，承载 `char*`|4028|
|[`cRoom`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L148)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|4028|
|[`cSize`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L149)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|4028|
|[`resPtr`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L150)|`char*`|`blockParam_t` 的成员，承载 `char*`|4028|
|[`resSize`](../../../mars/zstd/zlibWrapper/examples/zwrapbench.c#L151)|`size_t`|`blockParam_t` 的成员，承载 `size_t`|4028|

## 4030 · [`mars/zstd/zlibWrapper/gzcompatibility.h`](../../../mars/zstd/zlibWrapper/gzcompatibility.h) †

Zstandard 压缩工具链 / zlibWrapper。上游：`4031`。下游：`stddef.h`。

### [`gzFile_s`](../../../mars/zstd/zlibWrapper/gzcompatibility.h#L29) · struct_specifier

Zstandard 压缩工具链 / zlibWrapper · `gzFile_s`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`have`](../../../mars/zstd/zlibWrapper/gzcompatibility.h#L30)|`unsigned`|`gzFile_s` 的成员，承载 `unsigned`|4030|
|[`next`](../../../mars/zstd/zlibWrapper/gzcompatibility.h#L31)|`unsigned char*`|`gzFile_s` 的成员，承载 `unsigned char*`|4030|
|[`pos`](../../../mars/zstd/zlibWrapper/gzcompatibility.h#L32)|`z_off64_t`|`gzFile_s` 的成员，承载 `z_off64_t`|4030|

## 4031 · [`mars/zstd/zlibWrapper/gzguts.h`](../../../mars/zstd/zlibWrapper/gzguts.h) †

Zstandard 压缩工具链 / zlibWrapper。上游：`4029`、`4032`、`4033`、`4034`。下游：`errno.h`、`fcntl.h`、`io.h`、`limits.h`、`4030`、`4036`、`stddef.h`、`stdio.h`、`stdlib.h`、`string.h`、`unistd.h`、`windows.h`。

### [`gz_state`](../../../mars/zstd/zlibWrapper/gzguts.h#L178) · struct_specifier

Zstandard 压缩工具链 / zlibWrapper · `gz_state`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`x`](../../../mars/zstd/zlibWrapper/gzguts.h#L180)|`struct gzFile_s`|`gz_state` 的成员，承载 `struct gzFile_s`|4031|
|[`mode`](../../../mars/zstd/zlibWrapper/gzguts.h#L185)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`fd`](../../../mars/zstd/zlibWrapper/gzguts.h#L186)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`path`](../../../mars/zstd/zlibWrapper/gzguts.h#L187)|`char*`|`gz_state` 的成员，承载 `char*`|4031|
|[`size`](../../../mars/zstd/zlibWrapper/gzguts.h#L188)|`unsigned`|大小|4031|
|[`want`](../../../mars/zstd/zlibWrapper/gzguts.h#L189)|`unsigned`|`gz_state` 的成员，承载 `unsigned`|4031|
|[`in`](../../../mars/zstd/zlibWrapper/gzguts.h#L190)|`unsigned char*`|`gz_state` 的成员，承载 `unsigned char*`|4031|
|[`out`](../../../mars/zstd/zlibWrapper/gzguts.h#L191)|`unsigned char*`|`gz_state` 的成员，承载 `unsigned char*`|4031|
|[`direct`](../../../mars/zstd/zlibWrapper/gzguts.h#L192)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`how`](../../../mars/zstd/zlibWrapper/gzguts.h#L194)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`start`](../../../mars/zstd/zlibWrapper/gzguts.h#L195)|`z_off64_t`|`gz_state` 的成员，承载 `z_off64_t`|4031|
|[`eof`](../../../mars/zstd/zlibWrapper/gzguts.h#L196)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`past`](../../../mars/zstd/zlibWrapper/gzguts.h#L197)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`level`](../../../mars/zstd/zlibWrapper/gzguts.h#L199)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`strategy`](../../../mars/zstd/zlibWrapper/gzguts.h#L200)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`skip`](../../../mars/zstd/zlibWrapper/gzguts.h#L202)|`z_off64_t`|`gz_state` 的成员，承载 `z_off64_t`|4031|
|[`seek`](../../../mars/zstd/zlibWrapper/gzguts.h#L203)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`err`](../../../mars/zstd/zlibWrapper/gzguts.h#L205)|`int`|`gz_state` 的成员，承载 `int`|4031|
|[`msg`](../../../mars/zstd/zlibWrapper/gzguts.h#L206)|`char*`|`gz_state` 的成员，承载 `char*`|4031|
|[`strm`](../../../mars/zstd/zlibWrapper/gzguts.h#L208)|`z_stream`|`gz_state` 的成员，承载 `z_stream`|4031|

### [`gz_statep`](../../../mars/zstd/zlibWrapper/gzguts.h#L211) · union_specifier

Zstandard 压缩工具链 / zlibWrapper · `gz_statep`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`state`](../../../mars/zstd/zlibWrapper/gzguts.h#L212)|`gz_state*`|`gz_statep` 的成员，承载 `gz_state*`|4031|
|[`file`](../../../mars/zstd/zlibWrapper/gzguts.h#L213)|`gzFile`|`gz_statep` 的成员，承载 `gzFile`|4031|

## 4035 · [`mars/zstd/zlibWrapper/zstd_zlibwrapper.c`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c) †

Zstandard 压缩工具链 / zlibWrapper。上游：—。下游：`3907`、`4036`、`stdarg.h`、`stdio.h`、`stdlib.h`、`zlib.h`、`zstd_internal.h`。

### [`ZWRAP_CCtx`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L95) · struct_specifier

Zstandard 压缩工具链 / zlibWrapper · `ZWRAP_CCtx`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`zbc`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L96)|`ZSTD_CStream*`|`ZWRAP_CCtx` 的成员，承载 `ZSTD_CStream*`|4035|
|[`compressionLevel`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L97)|`int`|`ZWRAP_CCtx` 的成员，承载 `int`|4035|
|[`streamEnd`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L98)|`int`|`ZWRAP_CCtx` 的成员，承载 `int`|4035|
|[`totalInBytes`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L99)|`unsigned long long`|`ZWRAP_CCtx` 的成员，承载 `unsigned long long`|4035|
|[`customMem`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L100)|`ZSTD_customMem`|`ZWRAP_CCtx` 的成员，承载 `ZSTD_customMem`|4035|
|[`allocFunc`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L101)|`z_stream`|`ZWRAP_CCtx` 的成员，承载 `z_stream`|4035|
|[`inBuffer`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L102)|`ZSTD_inBuffer`|`ZWRAP_CCtx` 的成员，承载 `ZSTD_inBuffer`|4035|
|[`outBuffer`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L103)|`ZSTD_outBuffer`|`ZWRAP_CCtx` 的成员，承载 `ZSTD_outBuffer`|4035|
|[`comprState`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L104)|`ZWRAP_state_t`|`ZWRAP_CCtx` 的成员，承载 `ZWRAP_state_t`|4035|
|[`pledgedSrcSize`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L105)|`unsigned long long`|`ZWRAP_CCtx` 的成员，承载 `unsigned long long`|4035|

### [`ZWRAP_DCtx`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L472) · struct_specifier

Zstandard 压缩工具链 / zlibWrapper · `ZWRAP_DCtx`；代表操作：—。

|字段|类型 / 标签|含义与作用|上下游见本文件 ID|
|---|---|---|---|
|[`zbd`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L473)|`ZSTD_DStream*`|`ZWRAP_DCtx` 的成员，承载 `ZSTD_DStream*`|4035|
|[`headerBuf`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L474)|`char`|`ZWRAP_DCtx` 的成员，承载 `char`|4035|
|[`errorCount`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L475)|`int`|`ZWRAP_DCtx` 的成员，承载 `int`|4035|
|[`totalInBytes`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L476)|`unsigned long long`|`ZWRAP_DCtx` 的成员，承载 `unsigned long long`|4035|
|[`decompState`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L477)|`ZWRAP_state_t`|`ZWRAP_DCtx` 的成员，承载 `ZWRAP_state_t`|4035|
|[`inBuffer`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L478)|`ZSTD_inBuffer`|`ZWRAP_DCtx` 的成员，承载 `ZSTD_inBuffer`|4035|
|[`outBuffer`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L479)|`ZSTD_outBuffer`|`ZWRAP_DCtx` 的成员，承载 `ZSTD_outBuffer`|4035|
|[`stream_size`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L482)|`int`|`ZWRAP_DCtx` 的成员，承载 `int`|4035|
|[`version`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L483)|`char*`|`ZWRAP_DCtx` 的成员，承载 `char*`|4035|
|[`windowBits`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L484)|`int`|`ZWRAP_DCtx` 的成员，承载 `int`|4035|
|[`customMem`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L485)|`ZSTD_customMem`|`ZWRAP_DCtx` 的成员，承载 `ZSTD_customMem`|4035|
|[`allocFunc`](../../../mars/zstd/zlibWrapper/zstd_zlibwrapper.c#L486)|`z_stream`|`ZWRAP_DCtx` 的成员，承载 `z_stream`|4035|
