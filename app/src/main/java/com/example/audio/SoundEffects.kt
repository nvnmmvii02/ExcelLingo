package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.asin
import kotlin.math.sin

class SoundEffects {
    @Volatile
    var enabled: Boolean = true

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    fun playTap() {
        if (!enabled) return
        scope.launch { playTone(freqHz = 520.0, durationMs = 55, triangle = false, volume = 0.12f) }
    }

    fun playCorrect() {
        if (!enabled) return
        scope.launch {
            playTone(freqHz = 523.25, durationMs = 120, triangle = true, volume = 0.22f)
            delay(15)
            playTone(freqHz = 659.25, durationMs = 120, triangle = true, volume = 0.22f)
            delay(15)
            playTone(freqHz = 783.99, durationMs = 200, triangle = true, volume = 0.24f)
        }
    }

    fun playWrong() {
        if (!enabled) return
        scope.launch {
            playTone(freqHz = 220.0, durationMs = 150, triangle = true, volume = 0.20f)
            delay(20)
            playTone(freqHz = 175.0, durationMs = 220, triangle = true, volume = 0.20f)
        }
    }

    fun playLevelComplete() {
        if (!enabled) return
        scope.launch {
            val notes = listOf(523.25, 659.25, 783.99, 1046.5)
            for (freq in notes) {
                playTone(freqHz = freq, durationMs = 180, triangle = true, volume = 0.24f)
                delay(20)
            }
        }
    }

    private fun playTone(freqHz: Double, durationMs: Int, triangle: Boolean, volume: Float) {
        val sampleRate = 22050
        val count = (sampleRate * (durationMs / 1000.0)).toInt().coerceAtLeast(1)
        val samples = ShortArray(count)
        for (i in 0 until count) {
            val t = i.toDouble() / sampleRate
            val envelope = (1.0 - (i.toDouble() / count)).coerceIn(0.0, 1.0)
            val wave = if (triangle) {
                (2.0 / PI) * asin(sin(2.0 * PI * freqHz * t))
            } else {
                sin(2.0 * PI * freqHz * t)
            }
            samples[i] = (wave * Short.MAX_VALUE * volume * envelope).toInt()
                .coerceIn(Short.MIN_VALUE.toInt(), Short.MAX_VALUE.toInt()).toShort()
        }

        try {
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(samples.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(samples, 0, samples.size)
            track.play()
            Thread.sleep(durationMs.toLong() + 15L)
            track.stop()
            track.release()
        } catch (_: Throwable) {
            // Audio device unavailable in headless/test environment
        }
    }
}
