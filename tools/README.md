# Voice capture & device sessions

[English](#english) · [日本語](#日本語) · [中文说明](#中文说明)

## English

Independent implementations for code review. They use no client code, accounts or production endpoints.

- [VoiceClip](VoiceClip.java) writes mono PCM16 in bounded chunks, measures RMS in dBFS and finalizes the WAV header before renaming the temporary file. Closing without finishing discards the draft.
- [AndroidVoice](AndroidVoice.java) records up to 60 seconds at 16 kHz. Request RECORD_AUDIO in the host app, then call capture on a worker with a private cache directory. Set the stop flag on exit. Prepare playback off the UI thread, call start and release the player when done. Delete saved clips when no longer needed. Recognition is an optional interface only.
- [DeviceSession](DeviceSession.java) sequences Bluetooth, Wi-Fi and MQTT through an injected driver. Serialize events on one thread. Pass the original token to ready, lost or timer. A late success cannot advance the next step, but a Bluetooth drop still matters after MQTT connects. A timeout triggers a full reconnect after 1, 2, 4 or 8 seconds. Permanent errors stop retries.

### Run [local checks](Checks.java) from this directory with JDK 17

~~~sh
javac --release 8 -d out VoiceClip.java DeviceSession.java Checks.java
java -cp out portfolio.Checks
~~~

Checks cover silence, full scale, partial buffers, WAV layout, cancellation, duplicate callbacks, timeouts and retry limits. AndroidVoice was compiled against Android API 35. Microphone, playback and physical transport were not tested on a device. The driver is simulated.

## 日本語

業務経験をもとに、公開用に独自に実装しました。上記のコマンドで JDK 17 から検証できます。

- [録音処理](VoiceClip.java)は PCM16 の音量を測定し、録音完了時に WAV ファイルを確定します。[Android 側](AndroidVoice.java)では最長60秒の録音とローカル再生に対応します。音声認識はインターフェースのみです。
- [機器接続](DeviceSession.java)では Bluetooth、Wi-Fi、MQTT の接続順序を管理します。古い接続通知の無視、タイムアウト、最大4回の再試行、手動停止を模擬ドライバーで検証しました。

Android 側は API 35 でコンパイル済みです。録音・再生と機器接続の実機検証は行っていません。

## 中文说明

这两组代码为公开作品集独立编写。进入本目录，用 JDK 17 运行上方两条命令即可复查。

- [音频处理](VoiceClip.java)按块处理 PCM16，计算音量，完成后才写入 WAV 文件头并改名，取消时丢弃临时文件。[Android 端](AndroidVoice.java)支持最长 60 秒录音和本地播放，语音识别只定义了接口。
- [设备连接](DeviceSession.java)管理蓝牙、Wi-Fi、MQTT 三个步骤。连接成功后仍能响应本轮蓝牙断开，同时忽略上一轮的迟到回调。超时后依次等待 1、2、4、8 秒，手动停止会取消后续重试。

[本地检查](Checks.java)覆盖音量、文件格式、取消和重试等情况。Android 部分已通过 API 35 编译。设备驱动使用模拟回调，录音、播放与硬件连接尚未实机验证。
