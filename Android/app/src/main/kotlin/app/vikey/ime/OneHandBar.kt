package app.vikey.ime

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.view.MotionEvent
import android.view.View
import kotlin.math.min

/** The strip beside the one-handed keyboard (Settings.ONE_HAND): two buttons, one to move the keyboard to the other side
 *  of the screen, one to give it the full width back. Drawn, like the keys, in the theme's colours. */
class OneHandBar(ctx: Context, private val onSwap: () -> Unit, private val onFull: () -> Unit) : View(ctx) {
    private val d = resources.displayMetrics.density
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var fill = Color.LTGRAY
    private var ink = Color.BLACK
    private var side = 1   // where the keyboard is: 1 left (this bar is on its right), 2 right
    private var down = -1

    fun colors(buttonFill: Int, icon: Int) { fill = buttonFill; ink = icon; invalidate() }
    fun setSide(s: Int) { if (side != s) { side = s; invalidate() } }

    private fun button(i: Int): RectF {
        val bw = min(width - 8 * d, 44 * d); val gap = 14 * d
        val top = (height - (2 * bw + gap)) / 2f; val x = (width - bw) / 2f
        return RectF(x, top + i * (bw + gap), x + bw, top + i * (bw + gap) + bw)
    }

    /** An arrow along a line, its head at the tip. */
    private fun arrow(c: Canvas, x0: Float, x1: Float, y: Float) {
        val dir = if (x1 > x0) 1f else -1f; val s = 5.5f * d
        c.drawLine(x0, y, x1, y, paint)
        c.drawLine(x1, y, x1 - dir * s, y - s, paint); c.drawLine(x1, y, x1 - dir * s, y + s, paint)
    }

    override fun onDraw(c: Canvas) {
        for (i in 0..1) {
            val r = button(i); val cx = r.centerX(); val cy = r.centerY(); val h = 9 * d
            paint.style = Paint.Style.FILL; paint.color = fill
            c.drawRoundRect(r, 10 * d, 10 * d, paint)
            paint.style = Paint.Style.STROKE; paint.color = ink; paint.strokeWidth = 2.2f * d; paint.strokeCap = Paint.Cap.ROUND
            if (i == 0) {   // to the other side: the arrow points the way the keyboard goes
                if (side == 1) arrow(c, cx - h, cx + h, cy) else arrow(c, cx + h, cx - h, cy)
            } else {   // the full width: both ways
                arrow(c, cx, cx + h, cy); arrow(c, cx, cx - h, cy)
            }
        }
    }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN -> { down = (0..1).firstOrNull { button(it).contains(e.x, e.y) } ?: -1; return true }
            MotionEvent.ACTION_UP -> {
                val hit = (0..1).firstOrNull { button(it).contains(e.x, e.y) } ?: -1
                if (hit >= 0 && hit == down) { performHapticFeedback(android.view.HapticFeedbackConstants.KEYBOARD_TAP); if (hit == 0) onSwap() else onFull() }
                down = -1
            }
            MotionEvent.ACTION_CANCEL -> down = -1
        }
        return true
    }
}
