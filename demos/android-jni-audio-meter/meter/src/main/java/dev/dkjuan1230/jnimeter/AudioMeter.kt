package dev.dkjuan1230.jnimeter

/** Measures mono PCM16 using full-scale amplitude 32768. */
object AudioMeter {
    init {
        System.loadLibrary("audio_meter")
    }

    data class Reading(val peak: Double, val rms: Double)

    /** Both results are linear ratios in [0, 1]. An empty buffer measures as silence. */
    fun measure(samples: ShortArray): Reading {
        val result = nativeMeasure(samples)
        return Reading(peak = result[0], rms = result[1])
    }

    private external fun nativeMeasure(samples: ShortArray): DoubleArray
}
