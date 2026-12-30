# Voice input in learning games

[English](#english) · [日本語](#日本語) · [中文说明](#中文说明)　/　[Portfolio](../README.md)

## English

I implemented the Android side of voice input for interactive learning games. The game needed a result it could act on after a learner spoke. My work covered recording, sound level checks, playback, format conversion, the speech recognition API and the JavaScript callback.

### Three different outcomes

| Stage | What it tells the game | What it does not establish |
| --- | --- | --- |
| Sound level check | How loud the recorded signal was | Whether the learner said the expected words |
| Conversion and upload | Whether audio could be prepared and sent | Whether recognition succeeded |
| Recognition response | The service’s result for the recording | Whether the game has received the callback |

I converted the recording to AMR for the recognition request. The Android layer handled the response and passed the result back to the web game through JavaScript. The recognition service provided the speech analysis.

I also handled background music, looping audio, sound effects, course downloads and local caching. The diagram follows the recognition path. Playback and level checks could be triggered separately.

### Workflow · 処理の流れ · 流程图

```mermaid
sequenceDiagram
  participant Game as Web game
  participant App as Android
  participant API as Speech service
  Game->>App: Start recording
  Game->>App: Finish recording
  App->>App: Convert recording to AMR
  App->>API: Upload audio
  API-->>App: Recognition response
  App-->>Game: JavaScript callback
```

## 日本語

### 学習ゲームの音声入力

学習ゲームの Android 側で、録音、音量レベルの検出、再生、音声形式の変換、音声認識 API との連携、JavaScript による結果通知を担当しました。

### 録音できたのにゲームが進まない場合

音量の検出で確認できるのは入力の大きさです。発話内容の判定は音声認識サービスが行います。録音データを AMR に変換して送信し、Android 側で応答を受け取り、JavaScript のコールバックでゲームに結果を返しました。

切り分ける際は、音声ファイルの変換、送信、認識結果の受信、ゲームへの通知を順に確認します。図は認識処理の流れを示しています。音量確認と再生には別の操作もあります。

BGM、ループ再生、効果音の制御と、教材のダウンロードおよび端末内キャッシュも担当しました。

## 中文说明

### 互动学习游戏的语音输入

我负责互动学习游戏 Android 端的录音、分贝检测、回放、格式转换、语音识别接口接入，以及向网页游戏回传结果。

### 已经能回放，游戏为什么还没收到结果？

回放能确认录音可用。分贝检测衡量声音强弱，发音内容由语音识别服务分析。我把录音转换为 AMR 后上传，处理服务端响应，再通过 JavaScript 回调把结果交给游戏。

排查时可以分四步确认：转换是否生成目标文件、请求是否发出、服务是否返回识别结果、游戏是否收到回调。图中展示的是识别路径，分贝检测和回放也可以单独触发。

我还负责背景音乐、循环播放和音效控制，以及课程资源下载与本地缓存。

---

[Android portfolio](../README.md) · [GitHub profile](https://github.com/dkjuan1230)
