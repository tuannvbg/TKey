package app.vikey.ime

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.View

/** Settings.TYPING_FEEL: how hard each key tap vibrates, five steps from soft (0) to firm (4). The middle step (2) is
 *  the phone's own tick, exactly as before; the others are a short buzz of their own length and strength. */
object TypingFeel {
    var level = 2
    private val DUR = longArrayOf(6, 10, 18, 26, 40)
    private val AMP = intArrayOf(40, 90, 160, 210, 255)
    private var vib: Vibrator? = null

    @Suppress("DEPRECATION")
    private fun vibrator(ctx: Context): Vibrator? {
        vib?.let { return it }
        val v = if (Build.VERSION.SDK_INT >= 31) (ctx.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
                else ctx.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        vib = v
        return v
    }

    /** A key tap: the phone's own tick at the middle step, else this level's buzz. */
    fun tick(ctx: Context, view: View, fallback: KeyHaptics) {
        if (level == 2) { fallback.tick(view); return }
        val v = vibrator(ctx)
        if (v == null || !v.hasVibrator()) { fallback.tick(view); return }
        buzz(v, level.coerceIn(0, 4))
    }

    /** The slider in the settings: feel the level now. */
    fun preview(ctx: Context) {
        val v = vibrator(ctx) ?: return
        if (v.hasVibrator()) buzz(v, level.coerceIn(0, 4))
    }

    @Suppress("DEPRECATION")
    private fun buzz(v: Vibrator, i: Int) {
        if (Build.VERSION.SDK_INT >= 26) {
            val amp = if (v.hasAmplitudeControl()) AMP[i] else VibrationEffect.DEFAULT_AMPLITUDE
            v.vibrate(VibrationEffect.createOneShot(DUR[i], amp))
        } else {
            v.vibrate(DUR[i])
        }
    }
}
