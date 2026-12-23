# Android JNI Audio Meter

A small Kotlin and C++ project that demonstrates how an Android library passes PCM16 samples to native code and returns peak and RMS levels through JNI. The sample app generates its inputs locally and requires no microphone permission, account, or server.

## Run locally

Open the repository in Android Studio with JDK 17. Install Android SDK Platform 35, NDK 27.0.12077973, and CMake 3.22.1 through SDK Manager, then run the **app** configuration on an Android API 24+ device or emulator.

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
