# root · 文件依赖与职责

[分卷索引与口径](index.md)

## . · 工程入口、治理与记录

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0001|[`.code.yaml`](../../../.code.yaml)|工程文件：.code|—|—|
|0002|[`.gitignore`](../../../.gitignore)|工程文件：忽略本地构建输出|—|—|
|0003|[`CONTRIBUTING.md`](../../../CONTRIBUTING.md)|说明文档：Contributing to Mars|—|—|
|0004|[`Copyright Notice of Boost`](../../../Copyright%20Notice%20of%20Boost)|工程文件：Boost 版权声明|—|—|
|0005|[`LICENSE`](../../../LICENSE)|工程文件：许可条款|—|—|
|0006|[`README.md`](../../../README.md)|说明文档：README|—|`0011`|
|0007|[`Z731_Chat_mars.txt`](../../../Z731_Chat_mars.txt)|文本说明：联调提问记录|—|`0011`|
|0008|[`clang_format_ignore.txt`](../../../clang_format_ignore.txt)|文本说明：格式化排除项|—|—|
|0009|[`codecc.sh`](../../../codecc.sh)|Shell 脚本：旧版 Android 扫描构建|`2701`|—|

## docs · 文档

|ID|文件（仓库相对路径）|职责 / 首个符号|依赖 → ID 或原引用|被引用 ← ID|
|---|---|---|---|---|
|0010|[`Z731/docs/conversation-summary.md`](../conversation-summary.md)|说明文档：Mars 仓库对话总结|—|—|
|0011|[`Z731/docs/mars.md`](../mars.md)|说明文档：Mars 仓库总结|`0006`、`0007`、`2701`、`2702`、`2703`、`2705`、`4145`、`4199`、`4486`、`4640`、`4679`|—|
|0012|[`Z731/docs/third-party-libraries.md`](../third-party-libraries.md)|说明文档：Mars 仓库第三方库总结|`0013`、`2700`、`2903`、`2904`、`3845`、`4148`、`4162`、`4169`、`4488`、`4603`、`4642`、`4678`、`4681`|—|
