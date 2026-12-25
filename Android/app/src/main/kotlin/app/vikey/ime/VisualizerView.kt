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
        if (season == Season.FIREWORKS_TYPING) spawnTap()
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
        drawFestiveText(canvas)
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
            Season.FIREWORKS -> drawFireworksBasic(canvas, w, h, unit)
            Season.FIREWORKS_GRAND -> drawFireworks(canvas, w, h, unit)
            Season.FIREWORKS_TKEY -> drawFireworksTkey(canvas, w, h, unit)
            Season.FIREWORKS_SHAPES -> drawFireworksShapes(canvas, w, h, unit)
            Season.FIREWORKS_TYPING -> drawFireworksTyping(canvas, w, h, unit)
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


    // ---- festive layer: the year in sparks and the greeting ----
    var greeting: String? = null
        set(v) { field = v; if (v != null) start(); invalidate() }
    var bigText: String? = null
        set(v) { if (field != v) { field = v; textPts = null; if (v != null) start(); invalidate() } }
    private var textPts: FloatArray? = null
    private var textW = 0f
    private val txtPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = android.graphics.Typeface.DEFAULT_BOLD
    }

    private fun rnd(n: Int): Float {
        var x = n * 1103515245 + 12345
        x = x xor (x ushr 15); x *= 0x2c1b3c6d; x = x xor (x ushr 12); x *= 0x297a2d39; x = x xor (x ushr 15)
        return (x and 0xFFFF) / 65535f
    }



    private fun bounce(t: Float): Float {
        val x = t.coerceIn(0f, 1f)
        return if (x < 0.7f) { val k = x / 0.7f; k * k } else { val k = (x - 0.7f) / 0.3f; 1f - 0.12f * sin(k * 3.1415927f) }
    }

    /** TKey fireworks: bursts and rockets stay in the top slice, so the suggestion words stay readable. */
    private fun drawFireworksTkey(canvas: Canvas, w: Float, h: Float, unit: Float) {
        val palette = intArrayOf(0xFFFFD54F.toInt(), 0xFFFF5252.toInt(), 0xFF69F0AE.toInt(), 0xFF40C4FF.toInt(),
            0xFFE040FB.toInt(), 0xFFFFAB40.toInt(), 0xFFFFFFFF.toInt())
        val band = h * BAND
        val bursts = 4
        val period = 2.6f
        for (b in 0 until bursts) {
            val u = animT / period + b / bursts.toFloat()
            val round = kotlin.math.floor(u).toInt()
            val life = u - round
            val seed = round * 37 + b * 811 + 5
            val cx = (0.08f + 0.84f * rnd(seed + 1)) * w
            val cy = band * (0.30f + 0.45f * rnd(seed + 2))
            val pal = if (tone != 0) toneCols else palette
            val base = fx(pal[(rnd(seed + 3) * pal.size).toInt() % pal.size])
            if (life < 0.2f) {
                val p = life / 0.2f
                val e = 1f - (1f - p) * (1f - p)
                val y0 = h * 0.62f
                val ry = y0 + (cy - y0) * e
                paint.color = if (onLight) 0xFFF9A825.toInt() else 0xFFFFE082.toInt()
                canvas.drawCircle(cx, ry, unit * 1.3f, paint)
                for (k in 1..4) {
                    paint.color = ((190 - k * 38) shl 24) or 0x00FFE082
                    canvas.drawCircle(cx, ry + k * unit * 2.2f, unit * (1.2f - k * 0.2f), paint)
                }
            } else {
                val q = (life - 0.2f) / 0.8f
                val r = (1f - (1f - q) * (1f - q) * (1f - q)) * band * (0.9f + 0.5f * rnd(seed + 4))
                val alpha = (Math.pow((1f - q).toDouble(), 1.2) * 235.0).toInt().coerceIn(0, 255)
                val size = unit * 1.8f * (1f - q * 0.45f)
                paint.color = (alpha shl 24) or (base and 0x00FFFFFF)
                for (k in 0 until 20) {
                    val ang = k / 20f * 6.2831855f
                    val sx = cx + cos(ang) * r * 1.6f
                    val sy = cy + sin(ang) * r + q * q * band * 0.35f
                    canvas.drawCircle(sx, sy, size, paint)
                    canvas.drawCircle(sx - cos(ang) * size * 2.2f, sy - sin(ang) * size * 2.2f, size * 0.6f, paint)
                }
                paint.color = (alpha shl 24) or (if (onLight) 0x003949AB else 0x00FFFFFF)
                for (k in 0 until 10) {
                    val ang = (k + 0.5f) / 10f * 6.2831855f
                    canvas.drawCircle(cx + cos(ang) * r * 0.9f, cy + sin(ang) * r * 0.55f + q * q * band * 0.3f, size * 0.75f, paint)
                }
            }
        }
    }

    /** TKey fireworks text: the greeting top left, the year top right, each with a random entrance every 9 seconds. */
    private fun drawTkeyText(canvas: Canvas, w: Float, h: Float, big: String?, gr: String?) {
        val cycLen = 9f
        val idx = kotlin.math.floor(animT / cycLen).toInt()
        val gl = greetingList
        val gtext = if (gl != null && gl.isNotEmpty()) gl[idx % gl.size] else gr
        val cyc = animT - idx * cycLen
        val band = h * BAND
        val env = minOf(cyc / 1.1f, (cycLen - cyc) / 1.0f).coerceIn(0f, 1f)
        if (env <= 0f) return
        val unit = w * 0.004f
        val ts = band * 0.8f
        val margin = w * 0.03f
        paint.shader = null
        var yearW = 0f
        txtPaint.textAlign = Paint.Align.LEFT
        if (big != null) { txtPaint.textSize = ts * 1.05f; yearW = txtPaint.measureText(big) }
        for (side in 0..1) {
            val text = (if (side == 0) gtext else big) ?: continue
            var size = if (side == 0) ts else ts * 1.05f
            txtPaint.textSize = size
            var tw = txtPaint.measureText(text)
            val room = if (side == 0 && big != null) w - yearW - margin * 3f else w - margin * 2f
            if (tw > room) { size *= room / tw; txtPaint.textSize = size; tw = room }
            val fm = txtPaint.fontMetrics
            val baseY = band / 2f - (fm.ascent + fm.descent) / 2f
            val x0 = if (side == 0) margin else w - margin - tw
            val ef = (rnd(idx * 13 + side * 5 + 3) * 6f).toInt().coerceIn(0, 5)
            val e = 1f - (1f - env) * (1f - env)
            var dx = 0f; var dy = 0f; var sc = 1f; var a = env
            when (ef) {
                0 -> dy = (1f - e) * band * 0.7f
                1 -> dx = (1f - e) * (if (side == 0) -w * 0.4f else w * 0.4f)
                2 -> dy = -(1f - bounce(env)) * band
                3 -> a = minOf(1f, (cycLen - cyc) / 1.0f).coerceIn(0f, 1f)
                4 -> a = env * (0.65f + 0.35f * sin(animT * 6f + side))
                else -> sc = 0.4f + 0.6f * e
            }
            val alpha = (a.coerceIn(0f, 1f) * 255f).toInt()
            val save = canvas.save()
            canvas.clipRect(0f, 0f, w, band * 1.3f)
            if (ef == 3) canvas.clipRect(x0 - 2f, 0f, x0 + tw * (cyc / 1.4f).coerceIn(0f, 1f) + 2f, band * 1.3f)
            canvas.translate(dx, dy)
            canvas.scale(sc, sc, x0 + tw / 2f, band / 2f)
            val glow = if (onLight) 0x00FFFFFF else if (side == 0) 0x00FFC107 else 0x00FF6F00
            txtPaint.setShadowLayer(unit * 3f, 0f, 0f, (alpha shl 24) or glow)
            txtPaint.color = (alpha shl 24) or (if (onLight) (if (side == 0) 0x00E65100 else 0x00B71C1C) else if (side == 0) 0x00FFF59D else 0x00FFD54F)
            canvas.drawText(text, x0, baseY, txtPaint)
            txtPaint.clearShadowLayer()
            canvas.restoreToCount(save)
        }
        txtPaint.textAlign = Paint.Align.CENTER
    }


    // ---- more fireworks: shapes, and a rocket per key press ----
    var autoDemo = false
    private val tapT = FloatArray(6) { -1f }
    private val tapX = FloatArray(6)
    private val tapC = IntArray(6)
    private var lastAuto = 0f
    private val shp = FloatArray(2)
    private val burstCols = intArrayOf(0xFFFFD54F.toInt(), 0xFFFF5252.toInt(), 0xFF69F0AE.toInt(), 0xFF40C4FF.toInt(),
        0xFFE040FB.toInt(), 0xFFFFAB40.toInt(), 0xFFFFFFFF.toInt())

    private fun spawnTap() {
        if (width <= 0) return
        var slot = 0
        for (i in tapT.indices) {
            if (tapT[i] < 0f) { slot = i; break }
            if (tapT[i] < tapT[slot]) slot = i
        }
        tapT[slot] = animT
        tapX[slot] = width * (0.08f + 0.84f * Math.random().toFloat())
        tapC[slot] = burstCols[(Math.random() * burstCols.size).toInt() % burstCols.size]
    }

    private fun drawFireworksTyping(canvas: Canvas, w: Float, h: Float, unit: Float) {
        if (autoDemo && animT - lastAuto > 0.9f) { lastAuto = animT; spawnTap() }
        val band = h * 0.42f
        for (i in tapT.indices) {
            if (tapT[i] < 0f) continue
            val life = (animT - tapT[i]) / 1.5f
            if (life >= 1f) { tapT[i] = -1f; continue }
            val cx = tapX[i]
            val cy = band * 0.55f
            if (life < 0.22f) {
                val p = life / 0.22f
                val e = 1f - (1f - p) * (1f - p)
                val y0 = h * 0.7f
                val ry = y0 + (cy - y0) * e
                paint.color = 0xFFFFE082.toInt()
                canvas.drawCircle(cx, ry, unit * 1.3f, paint)
                for (k in 1..4) {
                    paint.color = ((190 - k * 38) shl 24) or 0x00FFE082
                    canvas.drawCircle(cx, ry + k * unit * 2.2f, unit * (1.2f - k * 0.2f), paint)
                }
            } else {
                val q = (life - 0.22f) / 0.78f
                val r = (1f - (1f - q) * (1f - q) * (1f - q)) * band * 1.1f
                val alpha = (Math.pow((1f - q).toDouble(), 1.2) * 235.0).toInt().coerceIn(0, 255)
                val size = unit * 1.8f * (1f - q * 0.45f)
                paint.color = (alpha shl 24) or (tapC[i] and 0x00FFFFFF)
                for (k in 0 until 16) {
                    val ang = k / 16f * 6.2831855f
                    val sx = cx + cos(ang) * r * 1.5f
                    val sy = cy + sin(ang) * r + q * q * band * 0.3f
                    canvas.drawCircle(sx, sy, size, paint)
                    canvas.drawCircle(sx - cos(ang) * size * 2.2f, sy - sin(ang) * size * 2.2f, size * 0.6f, paint)
                }
            }
        }
    }

    private fun shapePoint(kind: Int, k: Int, n: Int, out: FloatArray) {
        val t = k / n.toFloat() * 6.2831855f
        when (kind) {
            0 -> {
                val s = sin(t)
                out[0] = 16f * s * s * s / 17f
                out[1] = -(13f * cos(t) - 5f * cos(2f * t) - 2f * cos(3f * t) - cos(4f * t)) / 17f
            }
            1 -> {
                val v = k / n.toFloat() * 10f
                val seg = v.toInt() % 10
                val f = v - v.toInt()
                val a0 = seg * 0.62831855f - 1.5707964f
                val a1 = (seg + 1) * 0.62831855f - 1.5707964f
                val r0 = if (seg % 2 == 0) 1f else 0.42f
                val r1 = if ((seg + 1) % 2 == 0) 1f else 0.42f
                out[0] = cos(a0) * r0 + (cos(a1) * r1 - cos(a0) * r0) * f
                out[1] = sin(a0) * r0 + (sin(a1) * r1 - sin(a0) * r0) * f
            }
            else -> {
                val r = 0.35f + 0.65f * abs(cos(2.5f * t))
                out[0] = cos(t) * r
                out[1] = sin(t) * r
            }
        }
    }

    /** Bursts that open into a heart, a star or a flower, in the top slice. */
    private fun drawFireworksShapes(canvas: Canvas, w: Float, h: Float, unit: Float) {
        val band = h * 0.42f
        val period = 3.4f
        val cols = intArrayOf(0xFFFF4081.toInt(), 0xFFFFD54F.toInt(), 0xFFF48FB1.toInt(), 0xFFFFD600.toInt(), 0xFFFF80AB.toInt(), 0xFFFFFFFF.toInt())
        for (b in 0 until 3) {
            val u = animT / period + b / 3f
            val round = kotlin.math.floor(u).toInt()
            val life = u - round
            val seed = round * 41 + b * 613 + 11
            val pick = (rnd(seed + 7) * 3f).toInt().coerceIn(0, 2)
            val kind0 = if (shapeTheme == 1) 3 + pick else pick
            val kind = if (kind0 == 5 && zodiac == null) 1 else kind0
            val cx = (0.15f + 0.7f * rnd(seed + 1)) * w
            val cy = h * 0.34f
            val s = band * (0.85f + 0.2f * rnd(seed + 2))
            val col = cols[kind]
            if (life < 0.18f) {
                val p = life / 0.18f
                val e = 1f - (1f - p) * (1f - p)
                val y0 = h * 0.7f
                val ry = y0 + (cy - y0) * e
                paint.color = 0xFFFFE082.toInt()
                canvas.drawCircle(cx, ry, unit * 1.3f, paint)
            } else {
                val q = (life - 0.18f) / 0.82f
                val f = (q / 0.45f).coerceIn(0f, 1f)
                val e = 1f - (1f - f) * (1f - f) * (1f - f)
                val a = if (q < 0.6f) 1f else ((1f - q) / 0.4f).coerceIn(0f, 1f)
                val fall = q * q * band * 0.25f
                paint.color = ((a * 255f).toInt() shl 24) or (col and 0x00FFFFFF)
                if (kind == 5) drawZodiac(canvas, cx, cy, s * e, fall, a, unit)
                else {
                    val n = 34
                    for (k in 0 until n) {
                        shapePoint(kind, k, n, shp)
                        canvas.drawCircle(cx + shp[0] * s * e, cy + shp[1] * s * e + fall, unit * 1.7f, paint)
                    }
                }
            }
        }
    }


    // ---- Tet shapes (apricot blossom, peach blossom, the year's zodiac), tone, countdown, rotating wishes ----
    var greetingList: List<String>? = null
    var tone = 0
    /** True on a light keyboard theme: the sparks and the text take deeper colours so they show. */
    var onLight = false
    private val BAND = 0.42f   // the share of the strip the bursts and the text use
    private fun fx(c: Int): Int {
        if (!onLight) return c
        return when (c) {
            0xFFFFFFFF.toInt() -> 0xFF3949AB.toInt()
            0xFFFFD54F.toInt() -> 0xFFF57F17.toInt()
            0xFFFFC107.toInt() -> 0xFFEF6C00.toInt()
            0xFFFFAB40.toInt() -> 0xFFE65100.toInt()
            0xFF69F0AE.toInt() -> 0xFF00A152.toInt()
            0xFF40C4FF.toInt() -> 0xFF0277BD.toInt()
            0xFFE040FB.toInt() -> 0xFF8E24AA.toInt()
            0xFFFF8A65.toInt() -> 0xFFD84315.toInt()
            else -> c
        }
    }
    var shapeTheme = 0
    var countdownTo = 0L
    private val toneCols = intArrayOf(0xFFFFD54F.toInt(), 0xFFFFC107.toInt(), 0xFFFF5252.toInt(), 0xFFFFFFFF.toInt(), 0xFFFF8A65.toInt())
    var zodiac: String? = null
        set(v) { if (field != v) { field = v; zPts = null; zCols = null } }
    private var zPts: FloatArray? = null
    private var zCols: IntArray? = null

    private fun buildZodiac() {
        val z = zodiac
        if (z == null) { zPts = FloatArray(0); zCols = IntArray(0); return }
        val sz = 64
        val bmp = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888)
        val c = Canvas(bmp)
        val p = Paint(Paint.ANTI_ALIAS_FLAG)
        p.textSize = sz * 0.8f
        p.textAlign = Paint.Align.CENTER
        val fm = p.fontMetrics
        c.drawText(z, sz / 2f, sz / 2f - (fm.ascent + fm.descent) / 2f, p)
        val pts = ArrayList<Float>()
        val cs = ArrayList<Int>()
        var y = 0
        while (y < sz) {
            var x = 0
            while (x < sz) {
                val px = bmp.getPixel(x, y)
                if ((px ushr 24) > 128 && (x + y) % 4 == 0) {
                    pts.add((x - sz / 2f) / (sz / 2f)); pts.add((y - sz / 2f) / (sz / 2f)); cs.add(px)
                }
                x += 2
            }
            y += 2
        }
        bmp.recycle()
        zPts = pts.toFloatArray()
        zCols = cs.toIntArray()
    }

    private fun drawZodiac(canvas: Canvas, cx: Float, cy: Float, s: Float, fall: Float, a: Float, unit: Float) {
        if (zPts == null) buildZodiac()
        val pts = zPts ?: return
        val cs = zCols ?: return
        val al = (a * 255f).toInt().coerceIn(0, 255)
        for (i in cs.indices) {
            paint.color = (al shl 24) or (cs[i] and 0x00FFFFFF)
            canvas.drawCircle(cx + pts[2 * i] * s, cy + pts[2 * i + 1] * s + fall, unit * 1.6f, paint)
        }
    }

    /** The last 10 seconds before midnight on New Year's Eve: a big number at the right; at 0 a salvo of fireworks. */
    private fun drawCountdown(canvas: Canvas, w: Float, h: Float) {
        val target = countdownTo
        if (target <= 0L) return
        val ms = target - System.currentTimeMillis()
        val unit = w * 0.004f
        paint.shader = null
        paint.style = Paint.Style.FILL
        if (ms in 1L..10000L) {
            val secs = ((ms + 999L) / 1000L).toInt()
            val frac = (ms % 1000L) / 1000f
            val band = h * 0.42f
            txtPaint.textAlign = Paint.Align.CENTER
            txtPaint.textSize = band * 1.3f
            val fm = txtPaint.fontMetrics
            val alpha = ((0.35f + 0.65f * frac) * 255f).toInt().coerceIn(0, 255)
            txtPaint.setShadowLayer(unit * 3f, 0f, 0f, (alpha shl 24) or 0x00FF6F00)
            txtPaint.color = (alpha shl 24) or 0x00FFD54F
            canvas.drawText(secs.toString(), w * 0.86f, h / 2f - (fm.ascent + fm.descent) / 2f, txtPaint)
            txtPaint.clearShadowLayer()
        } else if (ms <= 0L && ms > -9000L) {
            val e = -ms / 1000f
            for (b in 0 until 12) {
                val lt = (e - b * 0.7f) / 1.8f
                if (lt < 0f || lt > 1f) continue
                val cx = (0.08f + 0.84f * rnd(b * 17 + 3)) * w
                val cy = h * (0.25f + 0.4f * rnd(b * 17 + 5))
                val r = (1f - (1f - lt) * (1f - lt) * (1f - lt)) * h * 1.1f
                val alpha = (Math.pow((1f - lt).toDouble(), 1.2) * 240.0).toInt().coerceIn(0, 255)
                val size = unit * 2f * (1f - lt * 0.45f)
                paint.color = (alpha shl 24) or (burstCols[b % burstCols.size] and 0x00FFFFFF)
                for (k in 0 until 28) {
                    val ang = k / 28f * 6.2831855f
                    val sx = cx + cos(ang) * r * 1.5f
                    val sy = cy + sin(ang) * r + lt * lt * h * 0.3f
                    canvas.drawCircle(sx, sy, size, paint)
                    canvas.drawCircle(sx - cos(ang) * size * 2.2f, sy - sin(ang) * size * 2.2f, size * 0.6f, paint)
                }
            }
        }
    }

    private fun drawFireworksBasic(canvas: Canvas, w: Float, h: Float, unit: Float) {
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

    private fun drawFireworks(canvas: Canvas, w: Float, h: Float, unit: Float) {
        val palette = intArrayOf(0xFFFFD54F.toInt(), 0xFFFF5252.toInt(), 0xFF69F0AE.toInt(), 0xFF40C4FF.toInt(),
            0xFFE040FB.toInt(), 0xFFFFAB40.toInt(), 0xFFFFFFFF.toInt())
        val bursts = 6
        val period = 2.4f
        for (b in 0 until bursts) {
            val u = animT / period + b / bursts.toFloat()
            val round = kotlin.math.floor(u).toInt()
            val life = u - round
            val seed = round * 31 + b * 977
            val cx = (0.08f + 0.84f * rnd(seed + 1)) * w
            val cy = (0.18f + 0.5f * rnd(seed + 2)) * h
            val pal = if (tone != 0) toneCols else palette
            val base = pal[(rnd(seed + 3) * pal.size).toInt() % pal.size]
            if (life < 0.22f) {
                val p = life / 0.22f
                val e = 1f - (1f - p) * (1f - p)
                val ry = h + (cy - h) * e
                paint.color = 0xFFFFE082.toInt()
                canvas.drawCircle(cx, ry, unit * 1.3f, paint)
                for (k in 1..5) {
                    paint.color = ((200 - k * 34) shl 24) or 0x00FFE082
                    canvas.drawCircle(cx, ry + k * unit * 2.4f, unit * (1.2f - k * 0.15f), paint)
                }
            } else {
                val q = (life - 0.22f) / 0.78f
                val r = (1f - (1f - q) * (1f - q) * (1f - q)) * h * (0.9f + 0.6f * rnd(seed + 4))
                val alpha = (Math.pow((1f - q).toDouble(), 1.2) * 255.0).toInt().coerceIn(0, 255)
                val size = unit * 2.0f * (1f - q * 0.45f)
                val sparks = 24
                paint.color = (alpha shl 24) or (base and 0x00FFFFFF)
                for (k in 0 until sparks) {
                    val ang = k / sparks.toFloat() * 6.2831855f
                    val sx = cx + cos(ang) * r * 1.5f; val sy = cy + sin(ang) * r + q * q * h * 0.25f
                    canvas.drawCircle(sx, sy, size, paint)
                    canvas.drawCircle(sx - cos(ang) * size * 2.2f, sy - sin(ang) * size * 2.2f, size * 0.6f, paint)
                }
                paint.color = (alpha shl 24) or 0x00FFFFFF
                for (k in 0 until 12) {
                    val ang = (k + 0.5f) / 12f * 6.2831855f
                    canvas.drawCircle(cx + cos(ang) * r * 0.8f, cy + sin(ang) * r * 0.55f + q * q * h * 0.2f, size * 0.8f, paint)
                }
            }
        }
    }

    private fun buildTextPoints() {
        val s = bigText ?: return
        val th = (height * 0.8f).coerceAtLeast(24f)
        txtPaint.textSize = th
        val tw = txtPaint.measureText(s)
        val bw = (tw + 8f).toInt().coerceAtLeast(8)
        val bh = (th * 1.25f).toInt().coerceAtLeast(8)
        val bmp = android.graphics.Bitmap.createBitmap(bw, bh, android.graphics.Bitmap.Config.ARGB_8888)
        val c = Canvas(bmp)
        txtPaint.color = 0xFFFFFFFF.toInt()
        c.drawText(s, bw / 2f, th * 0.95f, txtPaint)
        val pts = ArrayList<Float>()
        var y = 0
        while (y < bh) {
            var x = 0
            while (x < bw) {
                if ((bmp.getPixel(x, y) ushr 24) > 128) { pts.add(x.toFloat()); pts.add(y.toFloat()) }
                x += 3
            }
            y += 3
        }
        bmp.recycle()
        textW = bw.toFloat()
        textPts = pts.toFloatArray()
    }

    private fun drawFestiveText(canvas: Canvas) {
        val w = width.toFloat(); val h = height.toFloat()
        if (w <= 0f || h <= 0f) return
        drawCountdown(canvas, w, h)
        val big = bigText; val gr = greeting
        if (big == null && gr == null) return
        if (season != Season.FIREWORKS_GRAND) { drawTkeyText(canvas, w, h, big, gr); return }
        val unit = w * 0.004f
        val cyc = animT % 10f
        paint.shader = null
        paint.style = Paint.Style.FILL
        if (big != null && cyc < 6f) {
            if (textPts == null) buildTextPoints()
            val pts = textPts ?: return
            val cx = w / 2f; val cy = h / 2f
            if (cyc < 1f) {
                val e = 1f - (1f - cyc) * (1f - cyc)
                val ry = h + (cy - h) * e
                paint.color = 0xFFFFE082.toInt()
                canvas.drawCircle(cx, ry, unit * 1.5f, paint)
                for (k in 1..6) {
                    paint.color = ((220 - k * 32) shl 24) or 0x00FFE082
                    canvas.drawCircle(cx, ry + k * unit * 2.4f, unit * (1.3f - k * 0.15f), paint)
                }
            } else {
                val e = ((cyc - 1f) / 1.4f).coerceIn(0f, 1f)
                val ease = 1f - (1f - e) * (1f - e) * (1f - e)
                val fade = if (cyc > 5.2f) ((6f - cyc) / 0.8f).coerceIn(0f, 1f) else 1f
                val ox = w / 2f - textW / 2f
                val oy = h / 2f - 0.59f * (h * 0.8f)
                val cols = intArrayOf(0xFFFFD54F.toInt(), 0xFFFF8A65.toInt(), 0xFFFFF59D.toInt())
                for (i in 0 until pts.size / 2) {
                    val tx = ox + pts[2 * i]; val ty = oy + pts[2 * i + 1]
                    val x = cx + (tx - cx) * ease
                    val y = cy + (ty - cy) * ease
                    val tw = 0.65f + 0.35f * sin(animT * 7f + i)
                    val a = (255f * fade * tw).toInt().coerceIn(0, 255)
                    paint.color = (a shl 24) or (cols[i % 3] and 0x00FFFFFF)
                    canvas.drawCircle(x, y, unit * 1.0f, paint)
                }
            }
        }
        if (gr != null) {
            val s0: Float; val s1: Float
            if (big == null) { s0 = 0.6f; s1 = 9.6f } else { s0 = 6.2f; s1 = 9.9f }
            if (cyc in s0..s1) {
                val a = minOf((cyc - s0) / 0.5f, (s1 - cyc) / 0.5f).coerceIn(0f, 1f)
                txtPaint.textSize = h * 0.46f
                val tw = txtPaint.measureText(gr)
                if (tw > w * 0.94f) txtPaint.textSize = txtPaint.textSize * (w * 0.94f / tw)
                val fm = txtPaint.fontMetrics
                val base = h / 2f - (fm.ascent + fm.descent) / 2f
                txtPaint.setShadowLayer(unit * 3f, 0f, 0f, ((a * 255f).toInt() shl 24) or 0x00FFC107)
                txtPaint.color = ((a * 255f).toInt() shl 24) or 0x00FFF59D
                canvas.drawText(gr, w / 2f, base, txtPaint)
                txtPaint.clearShadowLayer()
            }
        }
    }

    enum class Season { NONE, SNOW, FIREWORKS, BLOSSOM, CONFETTI, FIREWORKS_GRAND, FIREWORKS_TKEY, FIREWORKS_SHAPES, FIREWORKS_TYPING }
    var season: Season = Season.NONE
        set(value) { field = value; if (value != Season.NONE) start() else if (style == Style.OFF) stop() else invalidate() }

    fun pauseAnimation() { stop() }
    fun resumeAnimation() { if (style != Style.OFF || season != Season.NONE) start() }

    override fun onDetachedFromWindow() { super.onDetachedFromWindow(); stop() }
}
