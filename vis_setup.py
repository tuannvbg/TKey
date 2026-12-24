import os
IME = "Android/app/src/main/kotlin/app/vikey/ime"
RES = "Android/app/src/main/res"

os.makedirs(IME, exist_ok=True)
open(os.path.join(IME, "VisualizerView.kt"), "w", encoding="utf-8").write(r'''package app.vikey.ime

import android.content.Context
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Shader
import android.util.AttributeSet
import android.view.Choreographer
import android.view.View
import kotlin.math.abs

/** The typing visualizer: colourful spectrum bars that jump with typing speed.
 *  Off by default. Drawn as a thin band over the keyboard's top; kick() is called on each key. */
class VisualizerView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs), Choreographer.FrameCallback {

    enum class Style(val id: Int) { OFF(0), BARS(1), WAVE(2), PARTICLES(3), PULSE(4) }

    companion object {
        private val THEMES = arrayOf(
            intArrayOf(0xFF00E5FF.toInt(), 0xFF7C4DFF.toInt(), 0xFFFF4081.toInt()),
            intArrayOf(0xFFFF9800.toInt(), 0xFFFF4081.toInt(), 0xFF9C27B0.toInt()),
            intArrayOf(0xFF00BCD4.toInt(), 0xFF3F51B5.toInt(), 0xFF00E676.toInt()),
            intArrayOf(0xFFF44336.toInt(), 0xFFFFEB3B.toInt(), 0xFF4CAF50.toInt(), 0xFF2196F3.toInt(), 0xFF9C27B0.toInt())
        )
    }

    var style: Style = Style.OFF
        set(v) { if (field != v) { field = v; if (v == Style.OFF) stop() else start() } }
    var themeIndex: Int = 0
        set(v) { field = v; shader = null; invalidate() }

    private val bars = FloatArray(28)
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var shader: LinearGradient? = null
    private var last = 0L
    private var running = false

    fun kick(strength: Float = 1f) {
        if (style == Style.OFF) return
        val n = bars.size
        val center = n / 2
        for (i in 0 until n) {
            val d = abs(i - center).toFloat() / n
            val bell = (1f - d * 1.6f).coerceAtLeast(0f)
            bars[i] = (bars[i] + bell * strength * (0.7f + Math.random().toFloat() * 0.5f)).coerceAtMost(1.2f)
        }
        if (!running) start()
    }

    private fun start() {
        if (running) return
        running = true; last = 0L
        Choreographer.getInstance().postFrameCallback(this)
    }

    private fun stop() {
        running = false
        Choreographer.getInstance().removeFrameCallback(this)
        invalidate()
    }

    override fun doFrame(frameTimeNanos: Long) {
        if (!running) return
        val dt = if (last == 0L) 0.016f else ((frameTimeNanos - last) / 1e9f).coerceAtMost(0.05f)
        last = frameTimeNanos
        for (i in bars.indices) bars[i] = (bars[i] - dt * 2.2f).coerceAtLeast(0f)
        invalidate()
        Choreographer.getInstance().postFrameCallback(this)
    }

    private fun ensureShader() {
        if (shader != null && width > 0) return
        val colors = THEMES[themeIndex % THEMES.size]
        shader = LinearGradient(0f, 0f, width.toFloat(), 0f, colors, null, Shader.TileMode.CLAMP)
    }

    override fun onDraw(canvas: Canvas) {
        if (style == Style.OFF || width == 0) return
        ensureShader()
        paint.shader = shader
        val n = bars.size
        val gap = width * 0.006f
        val bw = (width - gap * (n - 1)) / n
        val h = height.toFloat()

        if (style == Style.WAVE) {
            val path = Path()
            for (i in 0 until n) {
                val x = i * (bw + gap) + bw / 2
                val y = h - bars[i].coerceIn(0f, 1f) * h
                if (i == 0) path.moveTo(x, y) else {
                    val px = (i - 1) * (bw + gap) + bw / 2
                    val py = h - bars[i - 1].coerceIn(0f, 1f) * h
                    path.quadTo((px + x) / 2, (py + y) / 2, x, y)
                }
            }
            paint.style = Paint.Style.STROKE
            paint.strokeWidth = bw * 0.6f
            paint.strokeCap = Paint.Cap.ROUND
            canvas.drawPath(path, paint)
            paint.style = Paint.Style.FILL
        } else {
            for (i in 0 until n) {
                val bh = bars[i].coerceIn(0f, 1f) * h
                if (bh <= 0f) continue
                val x = i * (bw + gap)
                canvas.drawRoundRect(x, h - bh, x + bw, h, bw / 2, bw / 2, paint)
            }
        }
        paint.shader = null
    }

    override fun onDetachedFromWindow() { super.onDetachedFromWindow(); stop() }
}
''')

# Settings constants
sp = os.path.join(IME, "Settings.kt")
s = open(sp, encoding="utf-8").read()
if "VISUALIZER" not in s:
    s = s.replace('    const val SPACE_SOUND_EN = "SpaceSoundEn"',
        '    const val SPACE_SOUND_EN = "SpaceSoundEn"\n'
        '    const val VISUALIZER = "Visualizer"            // 0 off, 1 bars, 2 wave, 3 particles, 4 pulse\n'
        '    const val VISUALIZER_THEME = "VisualizerTheme" // 0 neon, 1 sunset, 2 ocean, 3 rainbow', 1)
    open(sp, "w", encoding="utf-8").write(s)
    print("[UP] Settings.kt: +VISUALIZER, +VISUALIZER_THEME")
else:
    print("[OK] Settings.kt already patched")

# Strings
en = ('<resources>\n'
 '    <string name="visualizer">Typing effect</string>\n'
 '    <string name="visualizer_tip">Colourful bars dance with your typing speed. Off by default so it never distracts.</string>\n'
 '    <string name="vis_off">Off</string>\n'
 '    <string name="vis_bars">Spectrum bars</string>\n'
 '    <string name="vis_wave">Wave</string>\n'
 '    <string name="vis_particles">Particles</string>\n'
 '    <string name="vis_pulse">Pulse</string>\n'
 '</resources>\n')
vi = ('<resources>\n'
 '    <string name="visualizer">Hiệu ứng gõ phím</string>\n'
 '    <string name="visualizer_tip">Thanh màu nhảy theo tốc độ gõ. Mặc định tắt để không phân tâm.</string>\n'
 '    <string name="vis_off">Tắt</string>\n'
 '    <string name="vis_bars">Cột nhạc</string>\n'
 '    <string name="vis_wave">Sóng</string>\n'
 '    <string name="vis_particles">Hạt</string>\n'
 '    <string name="vis_pulse">Vòng</string>\n'
 '</resources>\n')
for folder, body in [("values", en), ("values-vi", vi)]:
    d = os.path.join(RES, folder)
    os.makedirs(d, exist_ok=True)
    open(os.path.join(d, "strings_visualizer.xml"), "w", encoding="utf-8").write(body)
    print(f"[UP] {folder}/strings_visualizer.xml")
