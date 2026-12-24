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
import kotlin.math.cos
import kotlin.math.sin

/** The typing visualizer on the keyboard's top strip.
 *  Two modes: Default (calm bars clipped in the dark strip) and TKey (a floating player pill).
 *  Four looks and four colour themes, plus seasonal particles. Off by default. */
class VisualizerView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs), Choreographer.FrameCallback {

    enum class Style(val id: Int) { OFF(0), BARS(1), WAVE(2), MIRROR(3), DOTS(4) }

    companion object {
        private val THEMES = arrayOf(
            intArrayOf(0xFF00E5FF.toInt(), 0xFF7C4DFF.toInt(), 0xFFFF4081.toInt()),
            intArrayOf(0xFFFF9800.toInt(), 0xFFFF4081.toInt(), 0xFF9C27B0.toInt()),
            intArrayOf(0xFF00BCD4.toInt(), 0xFF3F51B5.toInt(), 0xFF00E676.toInt()),
            intArrayOf(0xFFF44336.toInt(), 0xFFFFEB3B.toInt(), 0xFF4CAF50.toInt(), 0xFF2196F3.toInt(), 0xFF9C27B0.toInt())
        )
    }

    /** 0 = Default (bars clipped inside the dark strip), 1 = TKey (a rounded player pill). */
    var mode: Int = 0
        set(v) { field = v; invalidate() }

    var style: Style = Style.OFF
        set(v) { if (field != v) { field = v; if (v == Style.OFF && season == Season.NONE) stop() else start() } }
    var themeIndex: Int = 0
        set(v) { field = v; shader = null; invalidate() }

    private val bars = FloatArray(28)
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0x40000000 }
    private var shader: LinearGradient? = null
    private var last = 0L
    private var running = false
    private var animT = 0f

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
        animT += dt
        for (i in bars.indices) bars[i] = (bars[i] - dt * 2.2f).coerceAtLeast(0f)
        invalidate()
        Choreographer.getInstance().postFrameCallback(this)
    }

    private fun ensureShader() {
        if (shader != null && width > 0) return
        shader = LinearGradient(0f, 0f, width.toFloat(), 0f, THEMES[themeIndex % THEMES.size], null, Shader.TileMode.CLAMP)
    }

    override fun onDraw(canvas: Canvas) {
        if (width == 0) return
        if (style == Style.OFF && season == Season.NONE) return
        canvas.save()
        canvas.clipRect(0f, 0f, width.toFloat(), height.toFloat())
        ensureShader()
        val n = bars.size
        val gap = width * 0.006f
        val bw = (width - gap * (n - 1)) / n
        val h = height.toFloat()
        // TKey sits above the suggestion words: it draws only in the top slice; Default uses the whole strip
        val usableH = if (mode == 1) h * 0.42f else h
        val inset = if (mode == 1) usableH * 0.14f else 0f
        if (mode == 1) canvas.drawRoundRect(0f, 0f, width.toFloat(), usableH, usableH / 2f, usableH / 2f, bgPaint)
        val top0 = inset
        val bot = usableH - inset
        val bandH = bot - top0
        val midY = (top0 + bot) / 2f
        paint.shader = shader
        when (style) {
            Style.BARS -> for (i in 0 until n) {
                val bh = bars[i].coerceIn(0f, 1f) * bandH
                if (bh <= 0f) continue
                val x = i * (bw + gap)
                canvas.drawRoundRect(x, bot - bh, x + bw, bot, bw / 2, bw / 2, paint)
            }
            Style.WAVE -> {
                val path = Path()
                for (i in 0 until n) {
                    val x = i * (bw + gap) + bw / 2
                    val y = bot - bars[i].coerceIn(0f, 1f) * bandH * 0.9f - bandH * 0.05f
                    if (i == 0) path.moveTo(x, y) else {
                        val px = (i - 1) * (bw + gap) + bw / 2
                        val py = bot - bars[i - 1].coerceIn(0f, 1f) * bandH * 0.9f - bandH * 0.05f
                        path.quadTo((px + x) / 2, (py + y) / 2, x, y)
                    }
                }
                paint.style = Paint.Style.STROKE
                paint.strokeWidth = bw * 0.6f
                paint.strokeCap = Paint.Cap.ROUND
                canvas.drawPath(path, paint)
                paint.style = Paint.Style.FILL
            }
            Style.MIRROR -> for (i in 0 until n) {
                val bh = bars[i].coerceIn(0f, 1f) * bandH
                if (bh <= 0f) continue
                val x = i * (bw + gap)
                canvas.drawRoundRect(x, midY - bh / 2f, x + bw, midY + bh / 2f, bw / 2, bw / 2, paint)
            }
            Style.DOTS -> for (i in 0 until n) {
                val v = bars[i].coerceIn(0f, 1f)
                val x = i * (bw + gap) + bw / 2
                val r = bw * (0.25f + v * 0.35f)
                val y = (bot - v * bandH * 0.8f - r).coerceIn(top0 + r, bot - r)
                canvas.drawCircle(x, y, r, paint)
            }
            Style.OFF -> {}
        }
        paint.shader = null
        drawSeason(canvas)
        canvas.restore()
    }

    private fun drawSeason(canvas: Canvas) {
        if (season == Season.NONE) return
        val w = width.toFloat(); val h = height.toFloat()
        if (w <= 0f || h <= 0f) return
        val unit = w * 0.004f
        paint.shader = null
        paint.style = Paint.Style.FILL
        when (season) {
            Season.SNOW -> {
                for (i in 0 until 48) {
                    val seed = i * 2654435761L
                    val rx = ((seed ushr 8) and 0xFFFF).toFloat() / 65535f
                    val rs = ((seed ushr 20) and 0xFF).toFloat() / 255f
                    val speed = 0.06f + rs * 0.12f
                    val y = ((animT * speed + rx) % 1f) * h
                    val x = rx * w + sin(animT * (0.8f + rs) + i.toFloat()) * w * 0.01f
                    val r = unit * (0.6f + rs * 0.9f)
                    paint.color = 0xCCFFFFFF.toInt()
                    canvas.drawCircle(x, y, r, paint)
                }
            }
            Season.BLOSSOM -> {
                val colors = intArrayOf(0xFFFFB7C5.toInt(), 0xFFFF8FA3.toInt(), 0xFFF48FB1.toInt())
                for (i in 0 until 40) {
                    val seed = i * 40503L
                    val rx = ((seed ushr 8) and 0xFFFF).toFloat() / 65535f
                    val rs = ((seed ushr 20) and 0xFF).toFloat() / 255f
                    val speed = 0.05f + rs * 0.09f
                    val y = ((animT * speed + rx) % 1f) * h
                    val sway = sin(animT * (1.0f + rs) + i.toFloat())
                    val x = rx * w + sway * w * 0.02f
                    val size = unit * (0.9f + rs * 0.8f)
                    paint.color = colors[i % colors.size]
                    val save = canvas.save()
                    canvas.translate(x, y)
                    canvas.rotate(sway * 40f + i * 12f)
                    canvas.drawOval(-size, -size * 0.6f, size, size * 0.6f, paint)
                    canvas.restoreToCount(save)
                }
            }
            Season.FIREWORKS -> {
                val bursts = 3
                val sparks = 18
                val palette = THEMES[themeIndex % THEMES.size]
                for (b in 0 until bursts) {
                    val life = ((animT * 0.45f + b / bursts.toFloat()) % 1f)
                    val cx = (0.18f + (((b * 7919) % 100) / 100f) * 0.64f) * w
                    val cy = (0.28f + (((b * 104729) % 100) / 100f) * 0.42f) * h
                    val r = life * h * 0.5f
                    val alpha = ((1f - life) * 255f).toInt().coerceIn(0, 255)
                    val base = palette[b % palette.size]
                    paint.color = (alpha shl 24) or (base and 0x00FFFFFF)
                    for (k in 0 until sparks) {
                        val ang = k / sparks.toFloat() * 6.2831855f
                        val px = cx + cos(ang) * r
                        val py = cy + sin(ang) * r + life * life * h * 0.18f
                        canvas.drawCircle(px, py, unit * 1.1f, paint)
                    }
                }
            }
            Season.CONFETTI -> {
                val colors = intArrayOf(0xFFFF4081.toInt(), 0xFFFFEB3B.toInt(), 0xFF00E5FF.toInt(), 0xFF76FF03.toInt(), 0xFFFF9800.toInt(), 0xFFB388FF.toInt())
                for (i in 0 until 44) {
                    val seed = i * 69069L + 12345L
                    val rx = ((seed ushr 8) and 0xFFFF).toFloat() / 65535f
                    val rs = ((seed ushr 20) and 0xFF).toFloat() / 255f
                    val speed = 0.10f + rs * 0.14f
                    val y = ((animT * speed + rx) % 1f) * h
                    val x = rx * w + sin(animT * (1.2f + rs) + i.toFloat()) * w * 0.015f
                    val size = unit * (0.9f + rs * 0.9f)
                    paint.color = colors[i % colors.size]
                    val save = canvas.save()
                    canvas.translate(x, y)
                    canvas.rotate(animT * (120f + rs * 240f) + i * 31f)
                    canvas.drawRect(-size, -size * 0.45f, size, size * 0.45f, paint)
                    canvas.restoreToCount(save)
                }
            }
            Season.NONE -> {}
        }
    }

    enum class Season { NONE, SNOW, FIREWORKS, BLOSSOM, CONFETTI }
    var season: Season = Season.NONE
        set(value) { field = value; if (value != Season.NONE) start() else if (style == Style.OFF) stop() else invalidate() }

    fun pauseAnimation() { stop() }
    fun resumeAnimation() { if (style != Style.OFF || season != Season.NONE) start() }

    override fun onDetachedFromWindow() { super.onDetachedFromWindow(); stop() }
}
