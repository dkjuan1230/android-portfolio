# ささき あきな | Android Portfolio

[English](#english) · [日本語](#日本語) · [中文说明 · Android 作品导航](#中文说明)

## English

Senior Android developer with over 10 years of native Android development experience in Kotlin and Java. My work includes automotive HMI, Android SDK development, JNI integration, and commercial Android applications.

## Public projects

**Start with [three Kotlin/JVM simulations](demos/android-state-examples).** Run the [checks](demos/android-state-examples/Checks.kt) locally with JDK 17 and Kotlin. These independent examples use synthetic events. The professional experience below describes my role on production teams.

| Project | What it demonstrates |
| --- | --- |
| [Device sync, vehicle settings and payment callbacks](demos/android-state-examples) | Replayed readings, late responses and a payment timeout, with executable checks. |
| [Android JNI Audio Meter](demos/android-jni-audio-meter) | A Kotlin Android library and C++ JNI bridge that measure peak and RMS levels from generated PCM16 samples. |
| [Android Workshop Recorder](https://github.com/dkjuan1230/android-vehicle-maintenance) | Repair step timers, photo capture, Room drafts, and submission recovery. |
| [In-Vehicle Android Manual](https://github.com/dkjuan1230/android-automotive-manual) | Multilingual navigation, search, WebView content, and video playback. |
| [Android WebView Lab](https://github.com/dkjuan1230/android-webview-lab) | Offline examples for investigating blank WebView screens and comparing rendering callbacks. |
| [Offline Android Work Orders](https://github.com/dkjuan1230/android-offline-work-orders) | Automatic retries with Kotlin, Room and WorkManager, alongside a manual Java and SQLite simulation of a lost acknowledgement. |

[Related iOS app](https://github.com/dkjuan1230/ios-vehicle-maintenance) · [Illustration editor](https://github.com/dkjuan1230/technical-illustration-tool)

## Selected professional work

- **Connected health devices.** Implemented Android connectivity over Bluetooth and Wi-Fi, synchronized heart rate, respiration and blood pressure readings, and uploaded them for clinician review.
- **Financial app maintenance.** Investigated customer reports and fixed Android defects after release.
- **Automotive HMI.** Worked on in-vehicle human–machine interaction and underlying Android design.
- **Push-to-talk Android SDK.** Worked on the Android SDK and JNI wrappers for interaction with the native layer.
- **Android payment SDK.** Independently implemented the Android side, integrating and wrapping third-party payment SDKs, communicating with backend services, storing data locally, and submitting payment information through the integrated channels.
- **Commercial Android clients.** Independently implemented Android clients in delivery, real estate, and health management, working with backend developers on integration.
- **Multi-screen device control.** Implemented Bluetooth and Wi-Fi connectivity, signal transmission, and device controls on Android.
- **Interactive education.** Contributed to voice hardware integration and user interaction modules.

---

## 日本語

Kotlin と Java を中心に、Android ネイティブアプリの開発に10年以上携わってきました。車載 HMI、Android 向け SDK、JNI によるネイティブ連携、業務アプリの開発経験があります。

### 公開プロジェクト

| プロジェクト | 確認できること |
| --- | --- |
| [機器同期・車載設定・決済処理](demos/android-state-examples#日本語) | Kotlin/JVM の独立した模擬例。重複データ、古い応答、タイムアウトを実機や実取引なしで確認できます。 |
| [オフライン作業指示](https://github.com/dkjuan1230/android-offline-work-orders#日本語) | 完了通知の応答が届かないとき、Kotlin の自動再送と Java の手動再送で二重登録を防ぐ仕組み |
| [WebView の表示検証](https://github.com/dkjuan1230/android-webview-lab#日本語) | 読み込み完了後も画面が空白になる原因の切り分け |
| [車載電子マニュアル](https://github.com/dkjuan1230/android-automotive-manual#日本語) | 同名の見出しを区別し、検索結果と目次、表示ページを一致させる処理 |
| [整備作業の記録](https://github.com/dkjuan1230/android-vehicle-maintenance#日本語) | 工程ごとの計測、Room への下書き保存、写真の送信再開 |
| [JNI 音声レベル計測](demos/android-jni-audio-meter#日本語) | Kotlin と C++ の間で PCM データと計測結果を受け渡す方法 |

[iOS 版の整備記録](https://github.com/dkjuan1230/ios-vehicle-maintenance#日本語) · [整備図の編集ツール](https://github.com/dkjuan1230/technical-illustration-tool#日本語)

### 実務での担当範囲

- 健康管理機器と Android 端末を Bluetooth・Wi-Fi で接続し、心拍数、呼吸、血圧のデータを同期して医師が確認できるようサーバーへ送信する処理を担当しました。
- 金融アプリのリリース後、顧客から報告された Android の不具合を調査し、修正しました。
- 車載 HMI と Android の基盤設計に参加し、マルチスクリーン制御では Bluetooth・Wi-Fi 接続、信号伝送、機器制御を実装しました。
- トランシーバー向け Android SDK と JNI ラッパーの開発に携わりました。決済 SDK では外部 SDK の統合、サーバー通信、データ保存、決済リクエストの送信まで Android 側を単独で担当しました。
- 配送、不動産、健康管理の各アプリで Android クライアントを単独で開発し、バックエンド担当者と結合テストを行いました。教育分野では音声機器との連携と対話機能を担当しました。

---

## 中文说明

我有十多年的原生 Android 开发经验，主要使用 Kotlin 和 Java，工作涉及车载人机交互（HMI）、SDK 开发、JNI 封装和商业应用交付。

### 按问题选项目

| 你想了解什么？ | 先看哪个项目？ | 可以验证什么？ |
| --- | --- | --- |
| 设备重连、车载设置和支付超时如何处理？ | [三个 Kotlin 模拟示例](demos/android-state-examples#中文说明) | 在本地运行断言，验证读数去重、过期回调丢弃和交易状态查询。 |
| 工单提交成功却没收到回执，再发一次会重复吗？ | [离线工单](https://github.com/dkjuan1230/android-offline-work-orders) | 对比 Kotlin 自动重试与 Java 手动重试，观察回执数量。 |
| 网页加载完成，为什么屏幕还是空白？ | [WebView 排障实验](https://github.com/dkjuan1230/android-webview-lab) | 对比正常、控件隐藏和正文为空时的画面与回调。 |
| 车载手册里有两个同名章节，搜索结果该跳到哪一页？ | [多语言车载手册](https://github.com/dkjuan1230/android-automotive-manual) | 跟踪搜索结果、目录选中项和 WebView 页面如何保持一致。 |
| 维修照片传到一半失败，如何接着传？ | [Android 维修记录](https://github.com/dkjuan1230/android-vehicle-maintenance) | 查看分步计时、Room 草稿和逐张保存上传进度的实现。 |
| Kotlin 怎样把音频样本交给 C++ 计算？ | [JNI 音频电平示例](demos/android-jni-audio-meter) | 用三组已知输入核对峰值和均方根，无需录音。 |

### 商业项目中的个人职责

- **健康设备接入**　负责 Android 端的蓝牙和 Wi-Fi 连接，同步心率、呼吸、血压读数并上传服务器，供医生查看。
- **金融应用维护**　上线后根据客户反馈定位并修复 Android 缺陷。
- **车载与设备互联**：参与车载交互和 Android 应用设计。在多屏控制项目中实现蓝牙、Wi-Fi 连接、信号传输和设备控制。
- **对讲与支付 SDK**：负责对讲产品的 Android SDK 和 JNI 封装。独立实现支付 SDK 的 Android 端，包括第三方渠道接入、后台交互、本地存储和支付请求提交。
- **应用交付**：独立开发配送、房产和健康管理应用的 Android 客户端，与后端工程师联调。在互动教育项目中参与语音硬件接入和交互模块开发。

表格链接指向公开作品。商业经历仅说明个人分工，公开示例使用的素材和运行环境可能与实际交付版本不同。

### 相关作品

[iOS 维修记录](https://github.com/dkjuan1230/ios-vehicle-maintenance) · [技术插图工具](https://github.com/dkjuan1230/technical-illustration-tool)
