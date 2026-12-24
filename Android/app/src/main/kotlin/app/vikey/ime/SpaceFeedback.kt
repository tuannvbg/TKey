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
 *  Longer buzz and a lower tone than the other keys, so a slip on the space bar is easy to notice. */
object SpaceFeedback {
    private var pool: SoundPool? = null
    private var id = 0
    private var loaded = false
    private var vibrator: Vibrator? = null

    private fun prepare(ctx: Context) {
        if (pool != null) return
        try {
            val app = ctx.applicationContext
            vibrator = if (Build.VERSION.SDK_INT >= 31)
                (app.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
            else @Suppress("DEPRECATION") app.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            val f = File(app.cacheDir, "space-click.wav")
            if (!f.exists() || f.length() == 0L) f.writeBytes(wav())
            val attrs = AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
            val sp = SoundPool.Builder().setMaxStreams(2).setAudioAttributes(attrs).build()
            sp.setOnLoadCompleteListener { _, _, status -> loaded = status == 0 }
            id = sp.load(f.path, 1); pool = sp
        } catch (_: Exception) { }
    }

    fun play(ctx: Context, mode: Int) {
        if (mode <= 0) return
        prepare(ctx)
        if (mode == 1 || mode == 3) {
            val v = vibrator
            if (v != null && v.hasVibrator()) {
                if (Build.VERSION.SDK_INT >= 26) v.vibrate(VibrationEffect.createOneShot(45, VibrationEffect.DEFAULT_AMPLITUDE))
                else @Suppress("DEPRECATION") v.vibrate(45)
            }
        }
        if ((mode == 2 || mode == 3) && loaded) pool?.play(id, 0.9f, 0.9f, 1, 0, 1f)
    }

    private fun wav(): ByteArray {
        val rate = 44100; val n = rate * 70 / 1000
        val pcm = ByteBuffer.allocate(n * 2).order(ByteOrder.LITTLE_ENDIAN)
        for (i in 0 until n) { val t = i / rate.toDouble(); pcm.putShort((sin(2 * PI * 900 * t) * exp(-t / 0.015) * 20000).toInt().toShort()) }
        val data = pcm.array()
        val h = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        h.put("RIFF".toByteArray()); h.putInt(36 + data.size); h.put("WAVE".toByteArray()); h.put("fmt ".toByteArray())
        h.putInt(16); h.putShort(1); h.putShort(1); h.putInt(rate); h.putInt(rate * 2); h.putShort(2); h.putShort(16)
        h.put("data".toByteArray()); h.putInt(data.size)
        return h.array() + data
    }
}
