package app.vikey.ime

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** Bảng ghi chú trong bàn phím: ‹ quay lại, tiêu đề, + thêm; bấm một mục để chèn, giữ lâu để sửa. */
class NotesView(ctx: Context) : LinearLayout(ctx) {
    interface Listener {
        fun notesInsert(text: String)
        fun notesClose()
        fun notesEdit(index: Int)   // -1 = ghi chú mới
    }
    var listener: Listener? = null
    var dark = false
    private val d = resources.displayMetrics.density
    private val list = LinearLayout(ctx).apply { orientation = VERTICAL }
    private val title = TextView(ctx)
    private var sortBtn: TextView? = null

    init {
        orientation = VERTICAL
        val bar = LinearLayout(ctx).apply { gravity = Gravity.CENTER_VERTICAL }
        fun btn(s: String, click: () -> Unit) = TextView(ctx).apply {
            text = s; textSize = 26f; gravity = Gravity.CENTER
            setPadding((16 * d).toInt(), 0, (16 * d).toInt(), 0)
            setOnClickListener { click() }
        }
        bar.addView(btn("\u2039") { listener?.notesClose() }, LayoutParams(-2, (48 * d).toInt()))
        title.apply { text = if (isVi()) "Ghi chú" else "Notes"; textSize = 17f; typeface = Typeface.DEFAULT_BOLD }
        bar.addView(title, LayoutParams(0, -2, 1f).apply { gravity = Gravity.CENTER_VERTICAL })
        bar.addView(btn("\u21C5") { NotesStore.nextSort(ctx); load() }.also { it.textSize = 20f; sortBtn = it }, LayoutParams(-2, (48 * d).toInt()))
        bar.addView(btn("+") { listener?.notesEdit(-1) }, LayoutParams(-2, (48 * d).toInt()))
        addView(bar, LayoutParams(-1, -2))
        addView(ScrollView(ctx).apply { addView(list) }, LayoutParams(-1, 0, 1f))
    }

    private fun isVi() = android.content.res.Resources.getSystem().configuration.locales[0].language == "vi"

    fun load() {
        val fg = if (dark) Color.WHITE else Color.BLACK
        val card = if (dark) Color.argb(40, 255, 255, 255) else Color.argb(200, 255, 255, 255)
        title.setTextColor(fg)
        val vi = isVi()
        title.text = (if (vi) "Ghi chú" else "Notes") + " · " + when (NotesStore.sortMode(context)) { 1 -> if (vi) "cũ nhất" else "oldest"; 2 -> "A–Z"; else -> if (vi) "mới nhất" else "newest" }
        for (i in 0 until childCount) (getChildAt(i) as? LinearLayout)?.let { b ->
            for (j in 0 until b.childCount) (b.getChildAt(j) as? TextView)?.setTextColor(fg)
        }
        list.removeAllViews()
        val notes = NotesStore.all(context)
        if (notes.isEmpty()) {
            list.addView(TextView(context).apply {
                text = if (isVi()) "Chưa có ghi chú. Bấm + để thêm." else "No notes yet. Tap + to add one."
                setTextColor(fg); alpha = 0.6f; gravity = Gravity.CENTER; setPadding(0, (32 * d).toInt(), 0, 0)
            }, LayoutParams(-1, -2))
            return
        }
        for (i in NotesStore.order(context)) {
            val n = notes[i]
            val row = TextView(context).apply {
                text = n.replace('\n', ' '); maxLines = 2; ellipsize = android.text.TextUtils.TruncateAt.END
                textSize = 16f; setTextColor(fg)
                setPadding((16 * d).toInt(), (12 * d).toInt(), (16 * d).toInt(), (12 * d).toInt())
                background = android.graphics.drawable.GradientDrawable().apply { setColor(card); cornerRadius = 10 * d }
                setOnClickListener { listener?.notesInsert(n) }
                setOnLongClickListener { listener?.notesEdit(i); true }
            }
            list.addView(row, LayoutParams(-1, -2).apply { setMargins((8 * d).toInt(), (3 * d).toInt(), (8 * d).toInt(), (3 * d).toInt()) })
        }
    }
}
