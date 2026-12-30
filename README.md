# ささき あきな | Android Portfolio

[中文说明 · Android 作品导航](#中文说明)

Senior Android developer with over 10 years of native Android development experience in Kotlin and Java. My work includes automotive HMI, Android SDK development, JNI integration, and commercial Android applications.

## Public projects

| Project | What it demonstrates |
| --- | --- |
| [Android JNI Audio Meter](demos/android-jni-audio-meter) | A Kotlin Android library and C++ JNI bridge that measure peak and RMS levels from generated PCM16 samples. |
| [Android Workshop Recorder](https://github.com/dkjuan1230/android-vehicle-maintenance) | Repair step timers, photo capture, Room drafts, and submission recovery. |
| [In-Vehicle Android Manual](https://github.com/dkjuan1230/android-automotive-manual) | Multilingual navigation, search, WebView content, and video playback. |
| [Android WebView Lab](https://github.com/dkjuan1230/android-webview-lab) | Offline examples for investigating blank WebView screens and comparing rendering callbacks. |
| [Offline Android Work Orders](https://github.com/dkjuan1230/android-offline-work-orders) | Automatic retries with Kotlin, Room and WorkManager, alongside a manual Java and SQLite simulation of a lost acknowledgement. |

## Selected professional work

- **Automotive HMI.** Worked on in-vehicle human–machine interaction and underlying Android design.
- **Push-to-talk Android SDK.** Worked on the Android SDK and JNI wrappers for interaction with the native layer.
- **Android payment SDK.** Independently implemented the Android side, integrating and wrapping third-party payment SDKs, communicating with backend services, storing data locally, and submitting payment information through the integrated channels.
- **Commercial Android clients.** Independently implemented Android clients in delivery, real estate, and health management, working with backend developers on integration.
- **Multi-screen device control.** Implemented Bluetooth and Wi-Fi connectivity, signal transmission, and device controls on Android.
- **Interactive education.** Contributed to voice hardware integration and user interaction modules.

---

## 中文说明

我有十多年的原生 Android 开发经验，主要使用 Kotlin 和 Java，工作涉及车载人机交互（HMI）、SDK 开发、JNI 封装和商业应用交付。

### 按问题选项目

| 你想了解什么？ | 先看哪个项目？ | 可以验证什么？ |
| --- | --- | --- |
| 工单提交成功却没收到回执，再发一次会重复吗？ | [离线工单](https://github.com/dkjuan1230/android-offline-work-orders) | 对比 Kotlin 自动重试与 Java 手动重试，观察回执数量。 |
| 网页加载完成，为什么屏幕还是空白？ | [WebView 排障实验](https://github.com/dkjuan1230/android-webview-lab) | 对比正常、控件隐藏和正文为空时的画面与回调。 |
| 车载手册里有两个同名章节，搜索结果该跳到哪一页？ | [多语言车载手册](https://github.com/dkjuan1230/android-automotive-manual) | 跟踪搜索结果、目录选中项和 WebView 页面如何保持一致。 |
| 维修照片传到一半失败，如何接着传？ | [Android 维修记录](https://github.com/dkjuan1230/android-vehicle-maintenance) | 查看分步计时、Room 草稿和逐张保存上传进度的实现。 |
| Kotlin 怎样把音频样本交给 C++ 计算？ | [JNI 音频电平示例](demos/android-jni-audio-meter) | 用三组已知输入核对峰值和均方根，无需录音。 |

### 商业项目中的个人职责

- **车载与设备互联**：参与车载交互和 Android 应用设计。在多屏控制项目中实现蓝牙、Wi-Fi 连接、信号传输和设备控制。
- **对讲与支付 SDK**：负责对讲产品的 Android SDK 和 JNI 封装。独立实现支付 SDK 的 Android 端，包括第三方渠道接入、后台交互、本地存储和支付请求提交。
- **应用交付**：独立开发配送、房产和健康管理应用的 Android 客户端，与后端工程师联调。在互动教育项目中参与语音硬件接入和交互模块开发。

表格链接指向公开作品。商业经历仅说明个人分工，公开示例使用的素材和运行环境可能与实际交付版本不同。
