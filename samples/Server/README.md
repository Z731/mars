# Mars Server 示例

## 项目简介

本示例展示 Mars 客户端与服务端之间的聊天通信流程：客户端通过 TCP 长连接接入 Netty 代理，代理将部分请求转发给本机 Jetty/Jersey HTTP 服务；发送消息成功后，服务端向同一话题中的其他连接广播消息。

## 目录结构

- `server/`：Java 服务端模块，包含 Netty 代理、业务逻辑、HTTP CGI、Proto 协议定义和测试。
- `app/`：Android 示例应用目录。当前根工程的 `settings.gradle` 只包含 `:server`，因此 `app/` 不属于此 Gradle 工程。
- `start_server.py`：启动菜单脚本。
- `gradlew`、`gradlew.bat`：Gradle Wrapper 启动脚本。

## 主要组件

### TCP 代理

`server/src/main/java/com/tencent/mars/proxy/ProxyServer.java` 使用 Netty 创建 TCP 服务，默认监听 **8081**。新连接进入 `NetMsgHeaderHandler`，由它解码消息、识别命令并处理心跳，或将请求转发至 HTTP 服务。

### HTTP CGI 服务

Jetty 默认监听 **8080**，由 Jersey 扫描 `com.tencent.mars.webserver` 包中的资源类。示例 CGI 包括 Hello、会话列表和发送消息。发送消息 CGI 解析 Protobuf 请求并返回响应。

### 话题广播与会话

- `logicserver/TopicChats.java` 管理示例话题及连接成员；消息发送成功后，会把 Protobuf 推送消息发送给该话题中的其他连接。
- `logicserver/ProxySession.java` 演示使用 SQLite 保存连接会话信息。

### 协议定义

- `server/src/main/proto/main.proto`：命令 ID、Hello 和会话列表等消息。
- `server/src/main/proto/chat.proto`：发送消息请求与响应。
- `server/src/main/java/com/tencent/mars/proxy/NetMsgHeader.java`：TCP 包头的编码与解码。包头包含长度、客户端版本、命令 ID、序号和 body 长度。

## 请求流程

1. 客户端连接 Netty 代理，代理记录连接并将其加入示例话题。
2. 代理解码 TCP 消息头，根据命令 ID 分派请求。
3. Hello、Hello2 和发送消息请求被转发到 `http://localhost:8080/` 下对应的 CGI。
4. CGI 处理 Protobuf 请求并返回 Protobuf 响应。
5. 对于成功的发送消息请求，代理将消息广播给同一话题中的其他连接，并把响应返回给发送方。

## 启动

在本目录运行：

```sh
python start_server.py
```

选择菜单中的平台选项后，脚本会调用 `:server:startProxyServer` Gradle 任务。该任务生成并启动代理与 Web 服务脚本，并配置 Android 设备到主机端口的 `adb reverse` 转发（8081 和 8080）。

也可以直接调用 Gradle Wrapper：

```sh
./gradlew :server:startProxyServer
```

Windows 使用：

```bat
gradlew.bat :server:startProxyServer
```

## 测试

服务端测试代码位于 `server/src/test/`，包含 CGI 和 Web 应用相关测试。

