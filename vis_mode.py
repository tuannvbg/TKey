IME = "Android/app/src/main/kotlin/app/vikey/ime"
RES = "Android/app/src/main/res"

open(f"{IME}/VisualizerView.kt", "w", encoding="utf-8").write(r'''package app.vikey.ime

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

/** The typing visualizer on the keyboard's top strip.
 *  Two modes: Default (calm bars clipped in the dark strip) and TKey (a floating player pill).
 *  Four looks and four colour themes. Off by default. */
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
        set(v) { if (field != v) { field = v; if (v == Style.OFF) stop() else start() } }
    var themeIndex: Int = 0
        set(v) { field = v; shader = null; invalidate() }

    private val bars = FloatArray(28)
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = 0x40000000 }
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
        shader = LinearGradient(0f, 0f, width.toFloat(), 0f, THEMES[themeIndex % THEMES.size], null, Shader.TileMode.CLAMP)
    }

    override fun onDraw(canvas: Canvas) {
        if (style == Style.OFF || width == 0) return
        canvas.save()
        canvas.clipRect(0f, 0f, width.toFloat(), height.toFloat())
        ensureShader()
        val n = bars.size
        val gap = width * 0.006f
        val bw = (width - gap * (n - 1)) / n
        val h = height.toFloat()
        val inset = if (mode == 1) h * 0.14f else 0f
        if (mode == 1) canvas.drawRoundRect(0f, 0f, width.toFloat(), h, h / 2f, h / 2f, bgPaint)
        val top0 = inset
        val bot = h - inset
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
        canvas.restore()
    }

    override fun onDetachedFromWindow() { super.onDetachedFromWindow(); stop() }
}
''')
print("[UP] VisualizerView.kt: added mode (Default / TKey pill)")

en = '''<resources>
    <string name="visualizer">Typing effect</string>
    <string name="visualizer_tip">A spectrum band on the keyboard\\'s top strip. Off by default.</string>
    <string name="vis_off">Off</string>
    <string name="vis_bars">Spectrum bars</string>
    <string name="vis_wave">Wave</string>
    <string name="vis_particles">Mirror</string>
    <string name="vis_pulse">Glowing dots</string>
    <string name="visualizer_mode">Effect style</string>
    <string name="visualizer_mode_tip">Default keeps it calm inside the dark strip; TKey floats it like a music-player pill.</string>
    <string name="vis_mode_default">Default</string>
    <string name="vis_mode_tkey">TKey</string>
    <string name="visualizer_theme">Effect colours</string>
    <string name="visualizer_theme_tip">The colour theme the effect uses.</string>
    <string name="vis_theme_neon">Neon</string>
    <string name="vis_theme_sunset">Sunset</string>
    <string name="vis_theme_ocean">Ocean</string>
    <string name="vis_theme_rainbow">Rainbow</string>
</resources>
'''
vi = '''<resources>
    <string name="visualizer">Hiệu ứng gõ phím</string>
    <string name="visualizer_tip">Dải màu trên mép trên bàn phím. Mặc định tắt.</string>
    <string name="vis_off">Tắt</string>
    <string name="vis_bars">Cột nhạc</string>
    <string name="vis_wave">Sóng</string>
    <string name="vis_particles">Gương</string>
    <string name="vis_pulse">Chấm sáng</string>
    <string name="visualizer_mode">Kiểu hiển thị</string>
    <string name="visualizer_mode_tip">Default giữ hiệu ứng gọn trong dải đen; TKey nổi thành thanh nhạc bo tròn.</string>
    <string name="vis_mode_default">Default</string>
    <string name="vis_mode_tkey">TKey</string>
    <string name="visualizer_theme">Bộ màu hiệu ứng</string>
    <string name="visualizer_theme_tip">Bảng màu cho hiệu ứng.</string>
    <string name="vis_theme_neon">Neon</string>
    <string name="vis_theme_sunset">Hoàng hôn</string>
    <string name="vis_theme_ocean">Đại dương</string>
    <string name="vis_theme_rainbow">Cầu vồng</string>
</resources>
'''
open(f"{RES}/values/strings_visualizer.xml", "w", encoding="utf-8").write(en)
open(f"{RES}/values-vi/strings_visualizer.xml", "w", encoding="utf-8").write(vi)
print("[UP] strings: mode labels added")

# Settings key
sp = f"{IME}/Settings.kt"
s = open(sp, encoding="utf-8").read()
if "VISUALIZER_MODE" not in s:
    s = s.replace('    const val VISUALIZER_THEME = "VisualizerTheme" // 0 neon, 1 sunset, 2 ocean, 3 rainbow',
        '    const val VISUALIZER_THEME = "VisualizerTheme" // 0 neon, 1 sunset, 2 ocean, 3 rainbow\n'
        '    const val VISUALIZER_MODE = "VisualizerMode"   // 0 default, 1 tkey', 1)
    open(sp, "w", encoding="utf-8").write(s)
    print("[UP] Settings.kt: +VISUALIZER_MODE")
else:
    print("[OK] VISUALIZER_MODE exists")

# VikeyIME: read mode
vp = f"{IME}/VikeyIME.kt"
s = open(vp, encoding="utf-8").read()
if "visualizer?.mode" not in s:
    anchor = "visualizer?.themeIndex = p.getInt(Settings.VISUALIZER_THEME, 0)"
    s = s.replace(anchor, anchor + "\n        visualizer?.mode = p.getInt(Settings.VISUALIZER_MODE, 0)", 1)
    open(vp, "w", encoding="utf-8").write(s)
    print("[UP] VikeyIME.kt: reads VISUALIZER_MODE")
else:
    print("[OK] mode already read")

# MainScreen: mode dropdown row
mp = "Android/app/src/main/kotlin/app/vikey/ui/MainScreen.kt"
s = open(mp, encoding="utf-8").read()
if "R.string.visualizer_mode" in s:
    print("[OK] mode row already present")
else:
    block = '''                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.visualizer_mode, R.string.visualizer_mode_tip, Modifier.weight(1f))
                    var md by remember { mutableStateOf(prefs.getInt(Settings.VISUALIZER_MODE, 0)) }
                    var mdOpen by remember { mutableStateOf(false) }
                    val mdNames = listOf(stringResource(R.string.vis_mode_default), stringResource(R.string.vis_mode_tkey))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { mdOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(mdNames[md.coerceIn(0, 1)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(mdOpen, { mdOpen = false }) {
                            mdNames.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { md = i; prefs.edit().putInt(Settings.VISUALIZER_MODE, i).apply(); mdOpen = false }, leadingIcon = { if (md == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
'''
    a = "                ToggleRow(R.string.number_row"
    i = s.find(a)
    if i == -1:
        print("[ERR] anchor not found")
    else:
        s = s[:i] + block + s[i:]
        open(mp, "w", encoding="utf-8").write(s)
        print("[UP] MainScreen.kt: mode dropdown row inserted")
