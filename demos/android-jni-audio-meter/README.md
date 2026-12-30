# Android JNI Audio Meter

[English](#english) · [日本語](#日本語) · [中文说明 · JNI 音频电平计算](#中文说明)

## English

A small Kotlin and C++ project that demonstrates how an Android library passes PCM16 samples to native code and returns peak and RMS levels through JNI. The sample app generates its inputs locally and requires no microphone permission, account, or server.

## Run locally

Open this sample directory in Android Studio with JDK 17. Install Android SDK Platform 35, NDK 27.0.12077973, and CMake 3.22.1 through SDK Manager, then run the **app** configuration on an Android API 24+ device or emulator.

For a command-line build, use Gradle 8.11.1 and set the Android SDK location through `ANDROID_HOME` or Android Studio's generated `local.properties`:

```sh
gradle :app:assembleDebug
```

| Sample | Expected peak | Expected RMS |
| --- | ---: | ---: |
| Silence | 0.0000 | 0.0000 |
| Half-scale sine | 0.5000 | 0.3536 |
| Full-scale PCM minimum | 1.0000 | 1.0000 |

## Design

- `:app` generates deterministic sample buffers and displays the measurements.
- `:meter` exposes a typed Kotlin API and loads the native library.
- C++ reads the PCM16 array, normalizes samples by 32768, computes the two ratios, and releases the array with `JNI_ABORT` because it does not modify the input. The Kotlin-facing result uses linear amplitude ratios in the range 0–1.

The JNI call is synchronous. The sample app passes only small buffers. A production app should measure larger buffers off the UI thread.

---

## 日本語

Kotlin で生成した PCM16 のサンプルを JNI 経由で C++ に渡し、ピーク値と実効値（RMS）を画面に表示します。録音権限やアカウント、サーバーは不要です。

### 実行と確認

Android Studio でこのサンプルのディレクトリを開きます。JDK 17、Android SDK 35、NDK 27.0.12077973、CMake 3.22.1 を用意し、API 24 以上の端末またはエミュレーターで `app` を実行します。

| 入力 | ピーク値 | 実効値 |
| --- | ---: | ---: |
| 無音 | 0.0000 | 0.0000 |
| 振幅が最大値の半分の正弦波 | 0.5000 | 0.3536 |
| PCM16 の最小値（−32768） | 1.0000 | 1.0000 |

`meter` の C++ 側で各値を 32768 で割り、線形スケールで計算します。JNI 呼び出しは同期処理のため、長い音声を扱う場合はバックグラウンドスレッドで実行してください。

---

## 中文说明

这个示例演示 Kotlin 如何通过 JNI 把一段 PCM16 音频交给 C++，再把计算结果返回给 Android 界面。样本由程序生成，不需要麦克风权限、账号或服务器。

**怎么看结果？** 峰值表示最强的瞬间，均方根（RMS）反映整段信号的有效幅度。两者都是 0 到 1 的线性比例。

| 测试输入 | 峰值 | 均方根 |
| --- | ---: | ---: |
| 静音 | 0.0000 | 0.0000 |
| 半幅正弦波 | 0.5000 | 0.3536 |
| PCM16 最小值（−32768） | 1.0000 | 1.0000 |

在 Android Studio 中打开本示例目录。使用 JDK 17、Android SDK 35、NDK 27.0.12077973 和 CMake 3.22.1，在 API 24 以上（含）的设备或模拟器运行 `app`。

`app` 负责生成样本，`meter` 提供 Kotlin 接口，C++ 按 32768 归一化后计算结果。JNI 调用是同步的，处理大段音频时应移到后台线程。
