package app.vikey.ime

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.sin

/** Feedback for the space bar only (Settings > space bar feedback): 0 off, 1 vibrate, 2 sound, 3 both.
 *  Longer buzz and its own set of sounds (all made in code, no audio files): 0 beep, 1 tap, 2 wood, 3 drop,
 *  4 chime, 5 pop, 6 bird, 7 wind, 8 waves, 9 thunder, 10 rain, 11 cricket. */
object SpaceFeedback {
    const val COUNT = 12
    private const val RATE = 44100
    private const val SND_VER = 2   // tang moi khi doi synth(), de khong dung lai file cache cu

    private var pool: SoundPool? = null
    private val ids = IntArray(COUNT)
    private val ready = ConcurrentHashMap.newKeySet<Int>()   // an toan giua callback SoundPool va luong UI
    private var vibrator: Vibrator? = null

    @Synchronized
    fun prepare(ctx: Context) {
        if (pool != null) return
        try {
            val app = ctx.applicationContext
            vibrator = if (Build.VERSION.SDK_INT >= 31)
                (app.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
            else @Suppress("DEPRECATION") app.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator

            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
            val sp = SoundPool.Builder().setMaxStreams(2).setAudioAttributes(attrs).build()
            sp.setOnLoadCompleteListener { _, sid, status -> if (status == 0) ready.add(sid) }
            for (k in 0 until COUNT) {
                val f = File(app.cacheDir, "space-snd-v$SND_VER-$k.wav")
                if (!f.exists() || f.length() == 0L) f.writeBytes(wav(k))
                ids[k] = sp.load(f.path, 1)
            }
            pool = sp
        } catch (_: Exception) { }
    }

    fun play(ctx: Context, mode: Int, sound: Int = 0) {
        if (mode <= 0) return
        prepare(ctx)
        if (mode == 1 || mode == 3) {
            val v = vibrator
            if (v != null && v.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= 26) v.vibrate(VibrationEffect.createOneShot(45, VibrationEffect.DEFAULT_AMPLITUDE))
                else @Suppress("DEPRECATION") v.vibrate(45)
            }
        }
        if (mode == 2 || mode == 3) {
            val sid = ids[sound.coerceIn(0, COUNT - 1)]
            if (sid != 0 && sid in ready) pool?.play(sid, 0.9f, 0.9f, 1, 0, 1f)
        }
    }

    private fun lowpass(x: DoubleArray, a: Double): DoubleArray {
        val y = DoubleArray(x.size); var s = 0.0
        for (i in x.indices) { s += a * (x[i] - s); y[i] = s }
        return y
    }

    private fun noise(n: Int): DoubleArray { val r = java.util.Random(7); return DoubleArray(n) { r.nextDouble() * 2 - 1 } }

    private fun norm(y: DoubleArray, peak: Double): DoubleArray {
        var m = 1e-9
        for (v in y) if (abs(v) > m) m = abs(v)
        return DoubleArray(y.size) { y[it] / m * peak }
    }

    private fun synth(kind: Int): DoubleArray {
        val ms = intArrayOf(70, 30, 90, 90, 220, 70, 240, 280, 320, 380, 300, 260)[kind]
        val n = RATE * ms / 1000
        val y = DoubleArray(n)
        when (kind) {
            in 0..5 -> {
                val rnd = java.util.Random(7)
                var phase = 0.0; var lp = 0.0
                for (i in 0 until n) {
                    val t = i / RATE.toDouble()
                    y[i] = when (kind) {
                        0 -> sin(2 * PI * 900 * t) * exp(-t / 0.015)
                        1 -> { lp += 0.25 * ((rnd.nextDouble() * 2 - 1) - lp); lp * exp(-t / 0.005) * 3 }
                        2 -> (sin(2 * PI * 420 * t) + 0.5 * sin(2 * PI * 840 * t)) * exp(-t / 0.02) * 0.7
                        3 -> { phase += 2 * PI * (600 + 9000 * t) / RATE; sin(phase) * exp(-t / 0.03) }
                        4 -> (sin(2 * PI * 1320 * t) + 0.5 * sin(2 * PI * 1980 * t)) * exp(-t / 0.06) * 0.7
                        else -> { phase += 2 * PI * (1200 - 10000 * t) / RATE; sin(phase) * exp(-t / 0.012) }
                    }
                }
            }
            6 -> for (st in doubleArrayOf(0.0, 0.11)) {
                var ph = 0.0
                for (i in 0 until n) {
                    val u = i / RATE.toDouble() - st
                    if (u < 0 || u >= 0.07) continue
                    ph += 2 * PI * (2800 + 1800 * u / 0.07) / RATE
                    y[i] += sin(ph) * sin(PI * u / 0.07) * 0.8
                }
            }
            7 -> {
                val l = lowpass(noise(n), 0.07)
                for (i in 0 until n) { val s = sin(PI * (i / RATE.toDouble()) / 0.28); y[i] = l[i] * s * s }
            }
            8 -> {
                val l = lowpass(noise(n), 0.04)
                for (i in 0 until n) {
                    val t = i / RATE.toDouble()
                    val env = if (t < 0.18) Math.pow(t / 0.18, 1.5) else exp(-(t - 0.18) / 0.07)
                    y[i] = l[i] * env
                }
            }
            9 -> {
                val nz = noise(n)
                val r0 = lowpass(nz, 0.015)
                for (i in 0 until n) r0[i] *= exp(-(i / RATE.toDouble()) / 0.12)
                val r = norm(r0, 1.0)
                for (i in 0 until n) y[i] = nz[i] * exp(-(i / RATE.toDouble()) / 0.006) * 0.9 + r[i] * 0.9
            }
            10 -> for (d in arrayOf(doubleArrayOf(0.0, 1500.0), doubleArrayOf(0.09, 1900.0), doubleArrayOf(0.18, 1250.0))) {
                var ph = 0.0
                for (i in 0 until n) {
                    val u = i / RATE.toDouble() - d[0]
                    if (u < 0) continue
                    ph += 2 * PI * (d[1] + 3500 * u) / RATE
                    y[i] += sin(ph) * exp(-u / 0.018) * 0.8
                }
            }
            11 -> for (st in doubleArrayOf(0.0, 0.075, 0.15)) {
                for (i in 0 until n) {
                    val u = i / RATE.toDouble() - st
                    if (u < 0 || u >= 0.055) continue
                    y[i] += sin(2 * PI * 4300 * u) * (0.6 + 0.4 * sin(2 * PI * 90 * u)) * sin(PI * u / 0.055) * 0.7
                }
            }
        }
        return when (kind) { 7 -> norm(y, 0.8); 8 -> norm(y, 0.85); 9 -> norm(y, 0.9); else -> y }
    }

    private fun wav(kind: Int): ByteArray {
        val y = synth(kind)
        val pcm = ByteBuffer.allocate(y.size * 2).order(ByteOrder.LITTLE_ENDIAN)
        for (v in y) pcm.putShort((v.coerceIn(-1.0, 1.0) * 20000).toInt().toShort())
        val data = pcm.array()
        val h = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        h.put("RIFF".toByteArray()); h.putInt(36 + data.size); h.put("WAVE".toByteArray()); h.put("fmt ".toByteArray())
        h.putInt(16); h.putShort(1); h.putShort(1); h.putInt(RATE); h.putInt(RATE * 2); h.putShort(2); h.putShort(16)
        h.put("data".toByteArray()); h.putInt(data.size)
        return h.array() + data
    }
}
