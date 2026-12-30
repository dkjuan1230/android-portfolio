# Reading pen integration

[English](#english) · [日本語](#日本語) · [中文说明](#中文说明)　/　[Portfolio](../README.md)

## English

I owned the Android reading pen module for an education product. The phone and tablet apps shared the same business logic. I adapted the interface for both form factors.

### When is the pen ready?

A user can select a Wi-Fi network while the pen is still offline. I handled Bluetooth connection and reconnection separately from Wi-Fi setup, so the app could show progress through those stages.

| User action | What the app needs to track |
| --- | --- |
| Select a nearby pen | Discovery results, the selected device and the Bluetooth connection |
| Choose a network | Available networks, signal strength, user input and the device’s connection result |
| Download a reading pack | The selected content, download progress and device messages |
| Return after a disconnect | Whether the Bluetooth link has recovered and what the device reports about the current operation |

### Beyond setup

I implemented device binding and unbinding, MQTT message handling and the app-side firmware update flow. I also handled playback, recording, and downloads and deletion of reading and audio packs.

Elsewhere in the same product, I owned Android payments and order processing, including referral checkout and shipping addresses. I built the course and album lists.

### Workflow · 処理の流れ · 流程图

```mermaid
flowchart LR
  A[Discover pen] --> B[Connect via Bluetooth]
  B --> C[Choose Wi-Fi]
  C --> D[Wait for device]
  D --> E[Show setup result]
  B -. Link lost .-> F[Reconnect]
  F --> B
```

## 日本語

### 音声ペン連携

教育アプリで音声ペン連携の Android モジュール全体を担当しました。スマートフォンとタブレットで業務ロジックを共有し、画面サイズに合わせて表示と操作を調整しました。

### 接続先を選んだ後に何を確認するか

Wi-Fi の選択だけでは、ペンの接続が完了したかどうかは分かりません。周辺機器の検索、Bluetooth 接続、Wi-Fi 設定、ペン側の結果確認を分けて扱いました。Bluetooth 切断後の自動再接続も実装しました。

機器の登録と解除、MQTT メッセージ処理、アプリからのファームウェア更新、音声再生・録音、教材と音声データのダウンロード・削除を担当しました。再接続時には、通信の復旧と進行中のダウンロードの状態を個別に確認する必要があります。

同じ製品で Android の決済・注文処理、友人紹介経由の注文、配送先管理、講座とアルバムの一覧も担当しました。

## 中文说明

### 点读笔接入

我负责教育应用的 Android 点读笔模块。手机和平板共用业务逻辑，我负责双端适配。

### 用户选中了 Wi-Fi，点读笔就能用了吗？

选中网络只说明用户指定了目标。应用还要等待点读笔返回连接结果。我把附近设备扫描、蓝牙连接、网络选择和配网结果分开处理，并实现了蓝牙断线后的自动重连。

| 现象 | 排查时先看什么 |
| --- | --- |
| 找不到笔 | 蓝牙是否可用，扫描结果里是否有目标设备 |
| 找到笔，但配网一直等待 | 手机是否已连上笔，网络信息是否已提交，设备是否返回结果 |
| 蓝牙恢复，资源包还没显示完成 | 分别核对连接状态、当前下载任务和设备消息 |

我还负责绑定与解绑、MQTT 消息处理、应用端固件升级、语音播放和录音，以及点读包和音频包的下载与删除。上表是排查思路。

同一产品中，我还负责 Android 支付和订单流程，开发了好友推荐下单、收货地址管理、课程和专辑列表。

---

[Android portfolio](../README.md) · [GitHub profile](https://github.com/dkjuan1230)
