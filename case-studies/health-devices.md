# Health device SDK integration

[English](#english) · [日本語](#日本語) · [中文说明](#中文说明)　/　[Portfolio](../README.md)

## English

I built Android screens for blood pressure monitors, pulse wave devices, ambulatory ECG recorders and Huawei watches and bands. Another team maintained the hardware SDK. I called its APIs, presented measurements and submitted readings to the backend for clinician review.

### Reading a measurement and saving it

In the blood pressure workflow, the app can display a measurement before the server confirms that it has saved the record. That distinction matters when someone reports that a reading appears on the phone but is missing from their history.

| Boundary | What to verify |
| --- | --- |
| Device SDK → app | Did the SDK deliver a measurement to the Android screen? |
| Screen → submission | Were the measurement time, systolic and diastolic pressure and pulse included in the submission? |
| Backend → app | Did the server acknowledge the record or report an error? |

This example describes blood pressure data. The device types had different screens and measurement formats. Clinical assessment belonged to the care team.

### Workflow · 処理の流れ · 流程图

```mermaid
sequenceDiagram
  participant SDK as Device SDK
  participant App as Android UI
  participant Server as Backend
  App->>SDK: Request measurement data
  SDK-->>App: Return readings
  App->>App: Display readings
  App->>Server: Submit measurement
  Server-->>App: Confirm or report error
```

## 日本語

### 健康測定機器の SDK 連携

血圧計、脈波測定機器、ホルター心電計、Huawei のスマートウォッチとバンドに対応する Android 画面を開発しました。機器との通信は他部署の SDK が担当し、私は SDK の呼び出し、測定値の表示、サーバーへの送信を担当しました。

### 画面に値が出ても履歴に残らない場合

血圧の同期では、端末が測定値を受け取った時点とサーバーが保存を確認した時点を分けて考えます。SDK からの測定値、送信時の測定日時・最高血圧・最低血圧・脈拍、サーバーの応答を順に確認します。

図は血圧測定の例です。機器によって画面とデータ形式は異なります。測定結果の医学的な判断は医療従事者が行います。

## 中文说明

### 健康设备 SDK 接入

我负责血压计、脉搏波设备、动态心电记录仪和华为手表、手环的 Android 业务页面。硬件连接 SDK 由其他部门开发。我负责调用 SDK、展示测量结果并上报服务器，供医生查看。

### 手机已经显示血压，为什么还要确认服务器响应？

测量值已经返回和服务端已经保存是两个不同阶段。如果用户能在手机上看到读数，但在历史记录里找不到，可以沿三处边界核对。

1. SDK 是否把测量结果交给 Android 页面。
2. 提交时是否带上测量时间、收缩压、舒张压和脉搏。
3. 服务器是否确认保存，或返回需要界面处理的错误。

图中以血压数据为例。不同设备的数据结构和界面各有差异，临床评估由医护人员完成。

---

[Android portfolio](../README.md) · [GitHub profile](https://github.com/dkjuan1230)
