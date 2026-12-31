package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.Executors
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Zero-permission, offline procedural toybox sound synthesizer built on Android AudioTrack.
 * Produces warm marimba pops, musical match chimes, gentle cartoon boops, sparkle hint
 * arpeggios, and victory fanfares tailored for young children.
 */
class ToyboxSoundEngine {

    @Volatile
    var isEnabled: Boolean = true

    private val executor = Executors.newSingleThreadExecutor()
    private val activeTracks = CopyOnWriteArrayList<AudioTrack>()

    private data class ToneNote(
        val freqStartHz: Double,
        val freqEndHz: Double = freqStartHz,
        val startMs: Int = 0,
        val durationMs: Int = 140,
        val amplitude: Double = 0.45,
        val decayRate: Double = 7.5,
    )

    fun playButtonTap() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 523.25, freqEndHz = 659.25, durationMs = 55, amplitude = 0.35, decayRate = 18.0),
            )
        )
    }

    fun playCardFlip() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 440.0, freqEndHz = 622.25, durationMs = 68, amplitude = 0.38, decayRate = 15.0),
            )
        )
    }

    fun playPreviewFlip() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 659.25, freqEndHz = 523.25, startMs = 0, durationMs = 80, amplitude = 0.34, decayRate = 12.0),
                ToneNote(freqStartHz = 523.25, freqEndHz = 392.0, startMs = 55, durationMs = 95, amplitude = 0.34, decayRate = 11.0),
            )
        )
    }

    fun playTick() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 880.0, freqEndHz = 820.0, durationMs = 36, amplitude = 0.20, decayRate = 28.0),
            )
        )
    }

    fun playMatch(combo: Int) {
        val baseMultiplier = when {
            combo <= 1 -> 1.0
            combo == 2 -> 1.12246 // whole tone up
            combo == 3 -> 1.25992 // major third up
            else -> 1.49831 // fifth up
        }
        playSequence(
            listOf(
                ToneNote(freqStartHz = 523.25 * baseMultiplier, startMs = 0, durationMs = 150, amplitude = 0.42, decayRate = 7.5),
                ToneNote(freqStartHz = 659.25 * baseMultiplier, startMs = 75, durationMs = 180, amplitude = 0.44, decayRate = 6.5),
                ToneNote(freqStartHz = 783.99 * baseMultiplier, startMs = 150, durationMs = 240, amplitude = 0.46, decayRate = 5.5),
            )
        )
    }

    fun playMismatch() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 330.0, freqEndHz = 294.0, startMs = 0, durationMs = 105, amplitude = 0.34, decayRate = 10.0),
                ToneNote(freqStartHz = 262.0, freqEndHz = 220.0, startMs = 100, durationMs = 140, amplitude = 0.32, decayRate = 9.0),
            )
        )
    }

    fun playHint() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 587.33, startMs = 0, durationMs = 120, amplitude = 0.32, decayRate = 9.5),
                ToneNote(freqStartHz = 739.99, startMs = 65, durationMs = 125, amplitude = 0.34, decayRate = 9.0),
                ToneNote(freqStartHz = 880.00, startMs = 130, durationMs = 140, amplitude = 0.36, decayRate = 8.0),
                ToneNote(freqStartHz = 1174.66, startMs = 195, durationMs = 230, amplitude = 0.38, decayRate = 6.0),
            )
        )
    }

    fun playLockedBump() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 220.0, freqEndHz = 185.0, durationMs = 80, amplitude = 0.30, decayRate = 16.0),
            )
        )
    }

    fun playVictoryFanfare() {
        playSequence(
            listOf(
                ToneNote(freqStartHz = 523.25, startMs = 0, durationMs = 140, amplitude = 0.42, decayRate = 7.0),
                ToneNote(freqStartHz = 659.25, startMs = 110, durationMs = 140, amplitude = 0.44, decayRate = 7.0),
                ToneNote(freqStartHz = 783.99, startMs = 220, durationMs = 150, amplitude = 0.46, decayRate = 6.5),
                ToneNote(freqStartHz = 1046.50, startMs = 340, durationMs = 240, amplitude = 0.48, decayRate = 5.0),
                ToneNote(freqStartHz = 783.99, startMs = 500, durationMs = 150, amplitude = 0.40, decayRate = 7.0),
                ToneNote(freqStartHz = 1046.50, startMs = 620, durationMs = 420, amplitude = 0.50, decayRate = 3.8),
                ToneNote(freqStartHz = 1318.51, startMs = 620, durationMs = 420, amplitude = 0.32, decayRate = 4.2),
            )
        )
    }

    private fun playSequence(notes: List<ToneNote>) {
        if (!isEnabled || notes.isEmpty()) return
        executor.execute {
            runCatching {
                val pcm = synthesizeNotes(notes)
                playPcmBuffer(pcm)
            }
        }
    }

    private fun synthesizeNotes(notes: List<ToneNote>): ShortArray {
        val totalDurationMs = notes.maxOf { it.startMs + it.durationMs } + 20
        val totalSamples = (SAMPLE_RATE * totalDurationMs) / 1000
        val mix = DoubleArray(totalSamples)

        for (note in notes) {
            val startIdx = (SAMPLE_RATE * note.startMs) / 1000
            val sampleCount = (SAMPLE_RATE * note.durationMs) / 1000
            var phase = 0.0
            val attackSamples = (SAMPLE_RATE * 0.008).toInt().coerceAtLeast(1)

            for (i in 0 until sampleCount) {
                val idx = startIdx + i
                if (idx >= totalSamples) break
                val tNorm = i.toDouble() / sampleCount.toDouble()
                val tSec = i.toDouble() / SAMPLE_RATE.toDouble()
                val freq = note.freqStartHz + (note.freqEndHz - note.freqStartHz) * tNorm
                phase += 2.0 * PI * freq / SAMPLE_RATE

                // Smooth attack + warm exponential marimba decay
                val attack = if (i < attackSamples) i.toDouble() / attackSamples else 1.0
                val tailFade = if (i > sampleCount - attackSamples) {
                    (sampleCount - i).toDouble() / attackSamples
                } else {
                    1.0
                }
                val envelope = attack * tailFade * exp(-note.decayRate * tSec)

                // Warm marimba timbre: fundamental + gentle 2nd harmonic + tiny 3rd sparkle
                val wave = 0.78 * sin(phase) + 0.17 * sin(phase * 2.0) + 0.05 * sin(phase * 3.0)
                mix[idx] += wave * envelope * note.amplitude
            }
        }

        val out = ShortArray(totalSamples)
        for (i in 0 until totalSamples) {
            val clamped = mix[i].coerceIn(-0.95, 0.95)
            out[i] = (clamped * Short.MAX_VALUE).toInt().toShort()
        }
        return out
    }

    private fun playPcmBuffer(pcm: ShortArray) {
        val byteCount = pcm.size * 2
        if (byteCount <= 0) return

        // Prune finished tracks so we never leak audio handles
        activeTracks.removeAll { track ->
            val finished = runCatching {
                track.playState == AudioTrack.PLAYSTATE_STOPPED ||
                    track.playbackHeadPosition >= pcm.size
            }.getOrDefault(true)
            if (finished && track.playState != AudioTrack.PLAYSTATE_PLAYING) {
                runCatching { track.release() }
                true
            } else {
                false
            }
        }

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
                    .setSampleRate(SAMPLE_RATE)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setTransferMode(AudioTrack.MODE_STATIC)
            .setBufferSizeInBytes(byteCount)
            .build()

        if (track.state != AudioTrack.STATE_INITIALIZED) {
            track.release()
            return
        }

        track.write(pcm, 0, pcm.size)
        track.setNotificationMarkerPosition(pcm.size)
        track.setPlaybackPositionUpdateListener(
            object : AudioTrack.OnPlaybackPositionUpdateListener {
                override fun onMarkerReached(t: AudioTrack?) {
                    t?.let {
                        activeTracks.remove(it)
                        runCatching {
                            it.stop()
                            it.release()
                        }
                    }
                }

                override fun onPeriodicNotification(t: AudioTrack?) = Unit
            }
        )
        activeTracks.add(track)
        track.play()
    }

    fun release() {
        activeTracks.forEach { track ->
            runCatching {
                track.stop()
                track.release()
            }
        }
        activeTracks.clear()
        executor.shutdownNow()
    }

    companion object {
        private const val SAMPLE_RATE = 22050
    }
}
