# Android Portfolio

[English](#english) · [日本語](#日本語) · [中文说明](#中文说明)

## English

I have 10+ years in Android development. These three cases describe the features I built as part of a team.

### Commercial case studies

The workflow diagrams are simplified reconstructions. Client source, production assets and user data are excluded.

| Case | My contribution |
| --- | --- |
| [Reading pen integration](case-studies/reading-pen.md) | Bluetooth reconnection, Wi-Fi setup, MQTT, firmware update flows, audio and content management. Shared phone and tablet logic. |
| [Interactive learning games](case-studies/game-audio.md) | Recording, level checks, playback, AMR conversion, speech API requests, JavaScript callbacks and cached course resources. |
| [Health device integration](case-studies/health-devices.md) | Built screens for blood pressure, pulse wave and ECG devices and wearables. Integrated an SDK supplied by another team to display and submit readings. |

### Other professional work

- **Automotive HMI** · Contributed to Android interface design and investigated WebView crashes and rendering on constrained hardware.
- **Push-to-talk and payment SDKs** · Worked on Android SDK and JNI wrappers for push-to-talk. Owned the Android payment module in a team project, including provider integration and backend communication.
- **Application delivery** · Independently implemented Android clients for delivery, real estate and health management products with backend engineers. Maintained a financial app and fixed defects reported by customers.
- **Multi-screen controls** · Implemented connectivity, command transmission and remote control on Android.

### Public applications

#### [AutoStep · Android workshop records](https://github.com/dkjuan1230/android-vehicle-maintenance)

**What if the third photo fails?** [The recording flow](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/TaskSubmission.kt#L28-L60) saves each local path and remote URL as the upload finishes. A retry keeps mappings for files that still exist. Registering the final record is a separate operation.

- [Timer](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/StepTimer.kt) → [Submission snapshot](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/TaskSnapshot.kt) → [Five JUnit tests](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/test/java/com/dhst/autostep/manager/RecordingTest.kt#L9-L82). I ran these five tests on the JVM. They cover pause and resume, stale callbacks, snapshot isolation, missing images and sync metadata.
- [Failed upload and draft recovery test](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/test/java/com/dhst/autostep/DraftRecoveryTest.kt#L79-L102) and [speech callback handling](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/vendor/java/com/dhst/autostep/util/VoiceRecognizer.kt#L308-L350) are additional code paths to inspect. The five tests above do not exercise live uploads or speech recognition. Those require a compatible backend or vendor SDK.

#### [In-vehicle manual · multilingual WebView](https://github.com/dkjuan1230/android-automotive-manual)

**What if two sections share a title?** [Search returns the HTML path](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/multilanguage/SearchActivity.java#L1334-L1344) when available. [The activity selects the navigation method](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/multilanguage/MainActivity.java#L900-L922), falling back to the title only when the path is missing. [The manual fragment](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/manual/fragment/UserManualFragment.java#L545-L610) coordinates selection and page loading. The public build includes sample content.

Also available · [iOS workshop recorder](https://github.com/dkjuan1230/ios-vehicle-maintenance) · [Technical illustration editor](https://github.com/dkjuan1230/technical-illustration-tool)

### Independent experiments

[Audio recording and device reconnection](tools/) · [Run the checks](tools/Checks.java) — independently written for this portfolio. Android audio compiled against API 35. Device events are simulated.

[JNI audio meter](https://github.com/dkjuan1230/android-portfolio/tree/main/demos/android-jni-audio-meter) · [WebView rendering](https://github.com/dkjuan1230/android-webview-lab) · [Offline work orders](https://github.com/dkjuan1230/android-offline-work-orders) · [Kotlin state simulations](https://github.com/dkjuan1230/android-portfolio/tree/main/demos/android-state-examples)

These experiments use sample inputs and illustrate isolated behaviors. They do not contain the commercial implementations.

## 日本語

### 業務での担当範囲

業務用コードは非公開です。以下はチーム開発で私が担当した範囲をまとめたもので、図は説明用に描き直しました。

- **[音声ペン](case-studies/reading-pen.md#日本語)**　Bluetooth 自動再接続、Wi-Fi 設定、MQTT、ファームウェア更新、音声・教材管理、タブレット対応を担当しました。
- **[学習ゲーム](case-studies/game-audio.md#日本語)**　録音、音量検出、再生、AMR 変換、音声認識 API と JavaScript の連携、教材のキャッシュを実装しました。
- **[健康測定機器](case-studies/health-devices.md#日本語)**　他部署が提供する SDK を組み込み、血圧計、脈波測定機器、長時間心電計、ウェアラブル機器の画面と測定値の送信処理を担当しました。

このほか、車載 HMI の設計と WebView の不具合調査、通話 SDK の JNI 連携、Android 決済モジュール全体、複数画面の遠隔操作に携わりました。配送、不動産、健康管理の各 Android アプリを単独で実装し、金融アプリでは顧客から報告された不具合を修正しました。

### 公開アプリとコードの読み方

**[整備記録アプリ](https://github.com/dkjuan1230/android-vehicle-maintenance#日本語)**　3枚目の送信が失敗した場合、[送信処理](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/TaskSubmission.kt#L28-L60)は保存済みのパスと URL を照合し、元ファイルが残っている送信済みの写真をスキップします。作業記録全体の登録は別の処理です。

[タイマー](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/StepTimer.kt)と[送信用データのコピー](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/TaskSnapshot.kt)を確認し、[JUnit テスト5件](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/test/java/com/dhst/autostep/manager/RecordingTest.kt#L9-L82)を JVM 上で実行しました。計測の再開、古い通知、編集内容の分離、画像の欠落、同期情報を検証しています。[下書きの復旧テスト](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/test/java/com/dhst/autostep/DraftRecoveryTest.kt#L79-L102)と[音声認識のコールバック](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/vendor/java/com/dhst/autostep/util/VoiceRecognizer.kt#L308-L350)も参照できます。実際の送信や音声認識はこの5件の対象外です。

**[車載電子マニュアル](https://github.com/dkjuan1230/android-automotive-manual#日本語)**　同じ見出しがある場合、[検索結果](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/multilanguage/SearchActivity.java#L1334-L1344)の HTML パスを[画面遷移](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/multilanguage/MainActivity.java#L900-L922)で優先し、パスがない場合のみタイトルを使います。[目次と本文の同期](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/manual/fragment/UserManualFragment.java#L545-L610)も確認できます。公開版はサンプルコンテンツを使用しています。

[iOS 版の整備記録](https://github.com/dkjuan1230/ios-vehicle-maintenance#日本語) · [整備図編集ツール](https://github.com/dkjuan1230/technical-illustration-tool#日本語)

### 個人の技術検証

[録音処理と機器の自動再接続](tools/README.md#日本語) · [検証コード](tools/Checks.java)　公開用に独自に実装し、接続イベントは模擬ドライバーで検証しました。

[JNI 音声計測](https://github.com/dkjuan1230/android-portfolio/tree/main/demos/android-jni-audio-meter#日本語) · [WebView 表示検証](https://github.com/dkjuan1230/android-webview-lab#日本語) · [オフライン再送](https://github.com/dkjuan1230/android-offline-work-orders#日本語) · [Kotlin 模擬例](https://github.com/dkjuan1230/android-portfolio/tree/main/demos/android-state-examples#日本語)

## 中文说明

### 商业项目与个人分工

以下是我在团队中的实际职责。商业源码未公开，流程图为讲解重绘。

- **[点读笔](case-studies/reading-pen.md#中文说明)**　蓝牙自动重连、Wi-Fi 配网、MQTT 消息、应用端固件升级、音频及资源管理、平板适配。
- **[互动学习游戏](case-studies/game-audio.md#中文说明)**　录音、分贝检测、回放、AMR 转换、识别服务请求、JavaScript 回调和课程缓存。
- **[健康设备](case-studies/health-devices.md#中文说明)**　调用其他部门提供的 SDK，负责血压计、脉搏波设备、动态心电记录仪、手表及手环的 Android 页面、读数展示和上报。

其他经历包括车载 HMI 设计与 WebView 排障、对讲 SDK 与 JNI 封装、完整的 Android 支付模块和多屏遥控。我还独立开发过配送、房产与健康管理产品的 Android 客户端，并根据客户反馈修复金融应用上线后的缺陷。

### 公开应用与代码导读

**[Android 维修记录](https://github.com/dkjuan1230/android-vehicle-maintenance#中文说明)**　第三张照片上传失败时，[上传逻辑](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/TaskSubmission.kt#L28-L60)会保存已完成的本地路径与远端 URL。重试时只保留本地文件仍存在的映射，跳过已上传照片。整份记录的提交需要另外确认。

从[计时器](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/StepTimer.kt)和[提交快照](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/main/java/com/dhst/autostep/manager/TaskSnapshot.kt)可以追到[五个 JUnit 测试](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/test/java/com/dhst/autostep/manager/RecordingTest.kt#L9-L82)。我在 JVM 上运行了这五项测试，覆盖暂停与恢复、过期回调、快照隔离、图片缺失和同步信息。另可查看[草稿恢复测试](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/test/java/com/dhst/autostep/DraftRecoveryTest.kt#L79-L102)和[语音识别回调](https://github.com/dkjuan1230/android-vehicle-maintenance/blob/c0b2a488ce1508546bbcbc537622072609856e12/app/src/vendor/java/com/dhst/autostep/util/VoiceRecognizer.kt#L308-L350)。这五个测试不覆盖真实上传或语音服务，联调需要兼容的后端或厂商 SDK。

**[车载电子手册](https://github.com/dkjuan1230/android-automotive-manual#中文说明)**　两个章节同名时，[搜索页](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/multilanguage/SearchActivity.java#L1334-L1344)会尽量返回 HTML 路径，[主页](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/multilanguage/MainActivity.java#L900-L922)优先按路径跳转，缺少路径时才按标题定位。再看[目录选中与正文加载](https://github.com/dkjuan1230/android-automotive-manual/blob/557bd3079bc35e7312a8eef2f5f26de1f8d0295a/app/src/main/java/com/autolink/manual/fragment/UserManualFragment.java#L545-L610)。公开版使用示例内容。

[iOS 维修记录](https://github.com/dkjuan1230/ios-vehicle-maintenance#中文说明) · [技术插图编辑器](https://github.com/dkjuan1230/technical-illustration-tool#中文说明)

### 独立技术实验

[录音处理与设备重连](tools/README.md#中文说明) · [验证代码](tools/Checks.java)　为作品集独立编写，设备连接使用模拟回调验证。

[JNI 音频电平](https://github.com/dkjuan1230/android-portfolio/tree/main/demos/android-jni-audio-meter#中文说明) · [WebView 白屏](https://github.com/dkjuan1230/android-webview-lab#中文说明) · [离线工单](https://github.com/dkjuan1230/android-offline-work-orders#中文说明) · [Kotlin 状态模拟](https://github.com/dkjuan1230/android-portfolio/tree/main/demos/android-state-examples#中文说明)

这些实验用于单独验证技术问题，和商业项目的实现分开维护。
