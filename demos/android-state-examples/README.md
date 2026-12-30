# Android state handling in Kotlin

[English](#english) · [日本語](#日本語) · [中文说明](#中文说明)

## English

Three standalone Kotlin/JVM examples model events that can arrive twice, late or out of order. Start with [the executable checks](Checks.kt). The examples run on one thread with in-memory state and synthetic inputs. No Android SDK, network, real hardware or transaction is involved.

| Scenario | Invariant to check |
| --- | --- |
| [Device sync](DeviceSync.kt) | A simulated Bluetooth sample arrives again over Wi-Fi after a lost reply. The receiver stores each device and sequence pair once, even after the queue drains. |
| [Vehicle settings](VehicleSettings.kt) | A delayed brightness confirmation from a disconnected session cannot overwrite the latest value. A new view reads the current snapshot from the retained model. |
| [Payment callbacks](PaymentFlow.kt) | A timeout triggers a status query. The first definitive result for the matching attempt wins. This assumes authoritative final callbacks. |

### Run with JDK 17 and the Kotlin CLI

From this directory, run the two commands below. A failed check stops the program.

```sh
kotlinc DeviceSync.kt VehicleSettings.kt PaymentFlow.kt Checks.kt -include-runtime -d examples.jar
java -jar examples.jar
```

```text
Device: 2 samples stored, 0 pending
Vehicle: both models retain 80 after a stale reply
Payment: A paid after query, B cancelled
```

For a real app, persist outstanding operations across process death, define how sequence numbers survive device resets and reconcile payment results with the backend. See [Android work orders](https://github.com/dkjuan1230/android-offline-work-orders) for a database-backed retry example.

## 日本語

遅延や重複が起きる場面を、Kotlin/JVM で再現します。[確認コード](Checks.kt)を読むと、操作の順序と期待値が分かります。JDK 17 と Kotlin CLI を用意し、このディレクトリで上記の2つのコマンドを実行してください。

- **機器との同期**　応答が届かず、Bluetooth と Wi-Fi 経由で同じデータが届いても、機器 ID と連番の組み合わせで重複を除きます。保存件数は2件、未送信は0件です。
- **車載設定**　切断前の応答が遅れて届いても、2車種とも明るさは80のままです。保持したモデルから画面の状態を読み直せます。
- **決済処理**　タイムアウト時は状態を照会します。取引 A は支払い完了、B はキャンセルになり、重複した通知で確定結果が変わることはありません。

単一スレッド、メモリ上の模擬データで確認しています。実機通信、Android の画面やプロセスの復元、実際の決済は対象外です。

## 中文说明

这三个例子用纯 Kotlin 模拟异步回调。先看[检查代码](Checks.kt)，在当前目录用 JDK 17 和 Kotlin 命令行工具运行上面的两条命令。任一断言失败都会中断执行。

- **设备同步**　蓝牙上报成功但回执丢失，切换到 Wi-Fi 后再次收到同一条数据。接收端按设备和序号去重，最终保存两条，待传零条。
- **车载设置**　亮度从 50 调到 20 时断连，重连后调到 80。两种车型都应忽略迟到的旧回调，从保留的状态读取 80。
- **支付回调**　超时先查询状态，按交易编号接收最终结果。A 支付成功，B 取消，重复回调不会改写结果。

示例只验证单线程内存逻辑。没有接入硬件、车机界面或真实支付渠道。实际落地还要处理进程退出、设备重置后序号复用及服务端对账等问题。
