package app.vikey.ime

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.SoundPool
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.HapticFeedbackConstants
import android.view.View
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/** One short, crisp tick per key. The phone's own TICK effect where it says it has one; many phones list a vibrator but
 *  play nothing for the predefined effects (the keys then stayed still, in Vikey too), so they get a short buzz instead.
 *  Or the system key click when haptics are off. */
class KeyHaptics(private val ctx: Context) {
    private val vibrator: Vibrator? = if (Build.VERSION.SDK_INT >= 31)
        (ctx.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
    else @Suppress("DEPRECATION") ctx.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    private val tick: VibrationEffect? = when {
        Build.VERSION.SDK_INT >= 30 && vibrator?.areAllEffectsSupported(VibrationEffect.EFFECT_TICK) == Vibrator.VIBRATION_EFFECT_SUPPORT_YES ->
            VibrationEffect.createPredefined(VibrationEffect.EFFECT_TICK)
        Build.VERSION.SDK_INT >= 26 -> VibrationEffect.createOneShot(18, VibrationEffect.DEFAULT_AMPLITUDE)
        else -> null
    }
    private val audio = ctx.getSystemService(Context.AUDIO_SERVICE) as? AudioManager

    fun tick(view: View) {
        val v = vibrator
        if (v != null && v.hasVibrator()) {
            if (tick != null) v.vibrate(tick) else @Suppress("DEPRECATION") v.vibrate(18)
        } else view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP, HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING)
    }

    /** The system's key click: silent where the phone's "touch sounds" are off. */
    fun click() { audio?.playSoundEffect(AudioManager.FX_KEYPRESS_STANDARD) }

    // TKey's own click (Settings > key click sound): it plays whatever the phone's touch sounds setting says, at the system volume
    private var pool: SoundPool? = null
    private var clickId = 0
    private var loaded = false

    fun prepareSound() {
        if (pool != null) return
        try {
            val f = File(ctx.cacheDir, "key-click.wav")
            if (!f.exists() || f.length() == 0L) f.writeBytes(wav())
            val attrs = AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()
            val sp = SoundPool.Builder().setMaxStreams(4).setAudioAttributes(attrs).build()
            sp.setOnLoadCompleteListener { _, _, status -> loaded = status == 0 }
            clickId = sp.load(f.path, 1); pool = sp
        } catch (_: Exception) { }
    }

    fun sound() { if (pool == null) prepareSound(); if (loaded) pool?.play(clickId, 0.7f, 0.7f, 1, 0, 1f) }

    /** A 35 ms click: a short sine burst that dies away at once, 16-bit mono WAV. */
    private fun wav(): ByteArray {
        val rate = 44100; val n = rate * 35 / 1000
        val pcm = ByteBuffer.allocate(n * 2).order(ByteOrder.LITTLE_ENDIAN)
        for (i in 0 until n) { val t = i / rate.toDouble(); pcm.putShort((sin(2 * PI * 2400 * t) * exp(-t / 0.004) * 20000).toInt().toShort()) }
        val data = pcm.array()
        val h = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        h.put("RIFF".toByteArray()); h.putInt(36 + data.size); h.put("WAVE".toByteArray()); h.put("fmt ".toByteArray())
        h.putInt(16); h.putShort(1); h.putShort(1); h.putInt(rate); h.putInt(rate * 2); h.putShort(2); h.putShort(16)
        h.put("data".toByteArray()); h.putInt(data.size)
        return h.array() + data
    }
}
