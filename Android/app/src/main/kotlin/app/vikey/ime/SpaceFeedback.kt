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
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/** Feedback for the space bar only (Settings > space bar feedback): 0 off, 1 vibrate, 2 sound, 3 both.
 *  Longer buzz and its own set of sounds (made in code, no audio files), so a slip on the space bar is easy to notice. */
object SpaceFeedback {
    const val COUNT = 6
    private const val RATE = 44100
    private var pool: SoundPool? = null
    private val ids = IntArray(COUNT)
    private val ready = HashSet<Int>()
    private var vibrator: Vibrator? = null

    fun prepare(ctx: Context) {
        if (pool != null) return
        try {
            val app = ctx.applicationContext
            vibrator = if (Build.VERSION.SDK_INT >= 31)
                (app.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
            else @Suppress("DEPRECATION") app.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            val attrs = AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
            val sp = SoundPool.Builder().setMaxStreams(2).setAudioAttributes(attrs).build()
            sp.setOnLoadCompleteListener { _, sid, status -> if (status == 0) ready.add(sid) }
            for (k in 0 until COUNT) {
                val f = File(app.cacheDir, "space-snd-$k.wav")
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

    private fun wav(kind: Int): ByteArray {
        val ms = intArrayOf(70, 30, 90, 90, 220, 70)[kind]
        val n = RATE * ms / 1000
        val pcm = ByteBuffer.allocate(n * 2).order(ByteOrder.LITTLE_ENDIAN)
        val rnd = java.util.Random(7)
        var phase = 0.0; var lp = 0.0
        for (i in 0 until n) {
            val t = i / RATE.toDouble()
            val v: Double = when (kind) {
                0 -> sin(2 * PI * 900 * t) * exp(-t / 0.015)
                1 -> { lp += 0.25 * ((rnd.nextDouble() * 2 - 1) - lp); lp * exp(-t / 0.005) * 3 }
                2 -> (sin(2 * PI * 420 * t) + 0.5 * sin(2 * PI * 840 * t)) * exp(-t / 0.02) * 0.7
                3 -> { phase += 2 * PI * (600 + 9000 * t) / RATE; sin(phase) * exp(-t / 0.03) }
                4 -> (sin(2 * PI * 1320 * t) + 0.5 * sin(2 * PI * 1980 * t)) * exp(-t / 0.06) * 0.7
                5 -> { phase += 2 * PI * (1200 - 10000 * t) / RATE; sin(phase) * exp(-t / 0.012) }
                else -> 0.0
            }
            pcm.putShort((v.coerceIn(-1.0, 1.0) * 20000).toInt().toShort())
        }
        val data = pcm.array()
        val h = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        h.put("RIFF".toByteArray()); h.putInt(36 + data.size); h.put("WAVE".toByteArray()); h.put("fmt ".toByteArray())
        h.putInt(16); h.putShort(1); h.putShort(1); h.putInt(RATE); h.putInt(RATE * 2); h.putShort(2); h.putShort(16)
        h.put("data".toByteArray()); h.putInt(data.size)
        return h.array() + data
    }
}
