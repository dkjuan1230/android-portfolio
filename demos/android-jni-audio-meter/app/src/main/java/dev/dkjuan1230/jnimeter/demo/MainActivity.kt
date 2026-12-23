package dev.dkjuan1230.jnimeter.demo

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import dev.dkjuan1230.jnimeter.AudioMeter
import java.util.Locale
import kotlin.math.PI
import kotlin.math.roundToInt
import kotlin.math.sin

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val padding = (24 * resources.displayMetrics.density).roundToInt()
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding, padding, padding)
        }
        content.addView(TextView(this).apply {
            text = "PCM16 audio meter"
            textSize = 24f
        })
        val reading = TextView(this).apply {
            text = "Select a sample buffer to measure its peak and RMS."
            textSize = 18f
        }
        content.addView(reading)
        addSample(content, reading, "Silence") { ShortArray(480) }
        addSample(content, reading, "Half-scale sine") {
            ShortArray(480) { index ->
                (16384 * sin(2 * PI * index / 48)).roundToInt().toShort()
            }
        }
        addSample(content, reading, "Full-scale PCM minimum") {
            shortArrayOf(Short.MIN_VALUE)
        }
        setContentView(content)
    }

    private fun addSample(
        content: LinearLayout,
        reading: TextView,
        label: String,
        samples: () -> ShortArray
    ) {
        content.addView(Button(this).apply {
            text = label
            setOnClickListener {
                val result = AudioMeter.measure(samples())
                reading.text = String.format(
                    Locale.ROOT, "%s\nPeak %.4f\nRMS %.4f", label, result.peak, result.rms
                )
            }
        })
    }
}
