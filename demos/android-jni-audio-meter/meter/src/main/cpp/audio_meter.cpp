#include <jni.h>

#include <algorithm>
#include <cmath>

extern "C" JNIEXPORT jdoubleArray JNICALL
Java_dev_dkjuan1230_jnimeter_AudioMeter_nativeMeasure(
        JNIEnv* env, jobject, jshortArray samples) {
    const jsize count = env->GetArrayLength(samples);
    double peak = 0.0;
    double sumSquares = 0.0;
    constexpr double fullScale = 32768.0;

    if (count > 0) {
        jshort* data = env->GetShortArrayElements(samples, nullptr);
        if (data == nullptr) {
            return nullptr;  // Preserve the pending JVM exception.
        }

        for (jsize index = 0; index < count; ++index) {
            const double sample = data[index] / fullScale;
            peak = std::max(peak, std::abs(sample));
            sumSquares += sample * sample;
        }

        env->ReleaseShortArrayElements(samples, data, JNI_ABORT);
    }

    const jdouble values[] = {
        peak,
        count == 0 ? 0.0 : std::sqrt(sumSquares / count)
    };
    jdoubleArray result = env->NewDoubleArray(2);
    if (result != nullptr) {
        env->SetDoubleArrayRegion(result, 0, 2, values);
    }
    return result;
}
