package app.vikey.ime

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
        canvas.save()
        canvas.clipRect(0f, 0f, width.toFloat(), height.toFloat())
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
        canvas.restore()
    }

    override fun onDetachedFromWindow() { super.onDetachedFromWindow(); stop() }
}
