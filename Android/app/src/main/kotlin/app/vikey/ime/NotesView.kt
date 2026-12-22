package app.vikey.ime

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextUtils
import android.text.style.StyleSpan
import android.view.Gravity
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import app.vikey.R

/** Bảng trong bàn phím như Laban Key: ‹ quay lại và ba tab (Ghi chú, Bảng nhớ tạm, Gõ tắt). Bấm một mục để chèn, giữ lâu để sửa/xoá.
 *  Ghi chú và bảng nhớ tạm có thêm ★ để ghim lên đầu; nút kính lúp mở ô tìm (gõ bằng chính bàn phím bên dưới, không phân biệt dấu). */
class NotesView(ctx: Context) : LinearLayout(ctx) {
    interface Listener {
        fun notesInsert(text: String)
        fun notesClose()
        fun notesEdit(index: Int)           // -1 = ghi chú mới
        fun notesEditShortcut(index: Int)   // -1 = gõ tắt mới
        fun notesStartSearch()              // bấm kính lúp hoặc ô tìm: bàn phím chữ hiện bên dưới để gõ
        fun notesSearchBack()               // ‹ trong ô tìm: thoát tìm kiếm
    }
    companion object {
        /** Chiều cao (dp) của bảng khi vừa tìm vừa gõ: ô tìm và khoảng hai kết quả, bàn phím chữ ở dưới. */
        const val SEARCH_HEIGHT = 150f
    }
    var listener: Listener? = null
    var dark = false
    var tab = 0   // 0 ghi chú, 1 bảng nhớ tạm, 2 gõ tắt
    var searching = false; private set
    private var query = ""
    private var confirmTab = -1   // tab đang chờ bấm lần hai để "xoá hết"
    private val resetConfirm = Runnable { confirmTab = -1; load() }
    private val d = resources.displayMetrics.density
    private val accent = Color.parseColor("#2F6BFF")
    private val list = LinearLayout(ctx).apply { orientation = VERTICAL }
    private val actions = LinearLayout(ctx).apply { gravity = Gravity.CENTER_VERTICAL }
    private val caption = TextView(ctx).apply { textSize = 13f; alpha = 0.6f; maxLines = 1; ellipsize = TextUtils.TruncateAt.END }
    private val back = TextView(ctx)
    private val bar = LinearLayout(ctx).apply { gravity = Gravity.CENTER_VERTICAL }
    private val searchBar = LinearLayout(ctx).apply { gravity = Gravity.CENTER_VERTICAL; visibility = View.GONE }
    private val searchBack = TextView(ctx)
    private val field = TextView(ctx)
    private val tabText = ArrayList<TextView>()
    private val tabLine = ArrayList<View>()

    private fun isVi() = android.content.res.Resources.getSystem().configuration.locales[0].language == "vi"
    private fun px(v: Int) = (v * d).toInt()

    init {
        orientation = VERTICAL
        back.apply { text = "\u2039"; textSize = 26f; gravity = Gravity.CENTER; setPadding(px(16), 0, px(12), 0); setOnClickListener { listener?.notesClose() } }
        bar.addView(back, LayoutParams(-2, px(48)))
        val names = if (isVi()) listOf("GHI CHÚ", "BẢNG NHỚ TẠM", "GÕ TẮT") else listOf("NOTES", "CLIPBOARD", "SHORTCUTS")
        for ((i, n) in names.withIndex()) {
            val col = LinearLayout(ctx).apply { orientation = VERTICAL; setOnClickListener { tab = i; confirmTab = -1; load() } }
            val tv = TextView(ctx).apply { text = n; textSize = 13f; typeface = Typeface.DEFAULT_BOLD; gravity = Gravity.CENTER; maxLines = 2 }
            val line = View(ctx)
            col.addView(tv, LayoutParams(-1, 0, 1f)); col.addView(line, LayoutParams(-1, px(3)))
            tabText.add(tv); tabLine.add(line)
            bar.addView(col, LayoutParams(0, px(48), 1f).apply { setMargins(px(2), 0, px(2), 0) })
        }
        addView(bar, LayoutParams(-1, -2))

        searchBack.apply { text = "\u2039"; textSize = 26f; gravity = Gravity.CENTER; setPadding(px(16), 0, px(12), 0); setOnClickListener { listener?.notesSearchBack() } }
        field.apply { textSize = 16f; gravity = Gravity.CENTER_VERTICAL; maxLines = 1; ellipsize = TextUtils.TruncateAt.END; setPadding(px(14), 0, px(14), 0); setOnClickListener { listener?.notesStartSearch() } }
        searchBar.addView(searchBack, LayoutParams(-2, px(44)))
        searchBar.addView(field, LayoutParams(0, px(36), 1f).apply { setMargins(0, 0, px(10), 0) })
        addView(searchBar, LayoutParams(-1, -2))

        addView(actions, LayoutParams(-1, px(40)))
        addView(ScrollView(ctx).apply { addView(list) }, LayoutParams(-1, 0, 1f))
        updateField()
    }

    /** Bật/tắt chế độ tìm: tắt thì xoá từ khoá và quay về danh sách đầy đủ. */
    fun setSearching(on: Boolean) {
        if (on == searching) return
        searching = on; query = ""
        bar.visibility = if (on) View.GONE else View.VISIBLE
        actions.visibility = if (on) View.GONE else View.VISIBLE
        searchBar.visibility = if (on) View.VISIBLE else View.GONE
        updateField()
        load()
    }

    /** Từ khoá đang gõ (đã đọc theo Telex nếu đang gõ tiếng Việt). */
    fun setQuery(display: String) {
        query = display
        updateField()
        load()
    }

    private fun updateField() {
        field.text = if (query.isEmpty()) (if (isVi()) "Tìm kiếm" else "Search") else query + "\u258F"
        field.alpha = if (query.isEmpty()) 0.6f else 1f
    }

    private fun actionBtn(s: String, size: Float, fg: Int, click: () -> Unit) = TextView(context).apply {
        text = s; textSize = size; setTextColor(fg); gravity = Gravity.CENTER
        setPadding(px(14), 0, px(14), 0); setOnClickListener { click() }
    }

    private fun iconBtn(res: Int, fg: Int, click: () -> Unit) = ImageView(context).apply {
        setImageResource(res); setColorFilter(fg)
        setPadding(px(14), px(10), px(14), px(10)); setOnClickListener { click() }
    }

    private fun toast(s: String) = Toast.makeText(context, s, Toast.LENGTH_SHORT).show()

    private fun empty(fg: Int, msg: String) {
        list.addView(TextView(context).apply {
            text = msg; setTextColor(fg); alpha = 0.6f; gravity = Gravity.CENTER; setPadding(px(24), px(if (searching) 12 else 32), px(24), 0)
        }, LayoutParams(-1, -2))
    }

    /** pinned: null = không có nút ghim (gõ tắt); true/false = đã/chưa ghim, bấm ★ để đổi. */
    private fun card(fg: Int, bg: Int, content: CharSequence, pinned: Boolean?, onPin: () -> Unit, click: () -> Unit, long: () -> Unit) {
        val row = LinearLayout(context).apply {
            gravity = Gravity.CENTER_VERTICAL
            background = GradientDrawable().apply { setColor(bg); cornerRadius = 10 * d }
        }
        val v = if (searching) 8 else 12
        val tv = TextView(context).apply {
            text = content; maxLines = if (searching) 1 else 2; ellipsize = TextUtils.TruncateAt.END
            textSize = 16f; setTextColor(fg)
            setPadding(px(16), px(v), px(if (pinned == null) 16 else 4), px(v))
            setOnClickListener { click() }
            setOnLongClickListener { long(); true }
        }
        row.addView(tv, LayoutParams(0, -2, 1f))
        if (pinned != null) {
            row.addView(TextView(context).apply {
                text = if (pinned) "\u2605" else "\u2606"; textSize = 20f; gravity = Gravity.CENTER
                setTextColor(if (pinned) accent else fg); alpha = if (pinned) 1f else 0.45f
                setPadding(px(12), 0, px(14), 0)
                setOnClickListener { onPin() }
            }, LayoutParams(-2, -1))
        }
        list.addView(row, LayoutParams(-1, -2).apply { setMargins(px(8), px(3), px(8), px(3)) })
    }

    fun load() {
        val vi = isVi()
        val fg = if (dark) Color.WHITE else Color.BLACK
        val bg = if (dark) Color.argb(40, 255, 255, 255) else Color.argb(200, 255, 255, 255)
        back.setTextColor(fg); caption.setTextColor(fg); searchBack.setTextColor(fg); field.setTextColor(fg)
        field.background = GradientDrawable().apply { setColor(bg); cornerRadius = 10 * d }
        for (i in tabText.indices) {
            tabText[i].setTextColor(if (i == tab) accent else fg)
            tabText[i].alpha = if (i == tab) 1f else 0.7f
            tabLine[i].setBackgroundColor(if (i == tab) accent else Color.TRANSPARENT)
        }
        val q = NotesStore.fold(query.trim())
        fun hit(s: String) = q.isEmpty() || NotesStore.fold(s).contains(q)
        // "Xoá hết" cần bấm hai lần (lần hai trong 4 giây); mục đã ghim được giữ lại
        fun clearButton(count: Int, noun: String, nounEn: String, doClear: () -> Unit) {
            val armed = confirmTab == tab && count > 0
            if (armed) caption.text = if (vi) "Xoá $count $noun (giữ mục đã ghim)" else "Delete $count $nounEn (pinned kept)"
            val label = if (armed) (if (vi) "BẤM LẠI ĐỂ XOÁ" else "TAP AGAIN") else (if (vi) "XOÁ HẾT" else "CLEAR ALL")
            actions.addView(actionBtn(label, 13f, if (armed) Color.parseColor("#E5484D") else fg) {
                removeCallbacks(resetConfirm)
                if (count == 0) { confirmTab = -1; toast(if (vi) "Không có gì để xoá" else "Nothing to delete") }
                else if (armed) { confirmTab = -1; doClear(); toast(if (vi) "Đã xoá" else "Deleted"); load() }
                else { confirmTab = tab; postDelayed(resetConfirm, 4000); load() }
            }, LayoutParams(-2, -1))
        }
        actions.removeAllViews()
        (caption.parent as? LinearLayout)?.removeView(caption)
        actions.addView(caption.apply { setPadding(px(16), 0, 0, 0) }, LayoutParams(0, -2, 1f))
        list.removeAllViews()
        when (tab) {
            0 -> {
                caption.text = when (NotesStore.sortMode(context)) { 1 -> if (vi) "Cũ nhất" else "Oldest"; 2 -> "A–Z"; else -> if (vi) "Mới nhất" else "Newest" }
                actions.addView(iconBtn(R.drawable.ic_search, fg) { listener?.notesStartSearch() }, LayoutParams(px(48), -1))
                actions.addView(actionBtn("\u21C5", 20f, fg) { NotesStore.nextSort(context); load() }, LayoutParams(-2, -1))
                val notes = NotesStore.all(context)
                val pins = NotesStore.pinned(context)
                clearButton(notes.count { it !in pins }, "ghi chú", "notes") { NotesStore.clearUnpinned(context) }
                actions.addView(actionBtn("+", 26f, fg) { listener?.notesEdit(-1) }, LayoutParams(-2, -1))
                if (!searching && notes.isEmpty()) empty(fg, if (vi) "Chưa có ghi chú. Bấm + để thêm." else "No notes yet. Tap + to add one.")
                for (i in NotesStore.order(context)) {
                    val n = notes[i]
                    if (!hit(n)) continue
                    card(fg, bg, n.replace('\n', ' '), n in pins, { NotesStore.togglePin(context, n); load() }, { listener?.notesInsert(n) }, { listener?.notesEdit(i) })
                }
            }
            1 -> {
                ClipStore.pull(context)
                val pins = ClipStore.pinned(context)
                val rows = pins.map { it to true } + ClipStore.all(context).filter { it !in pins }.map { it to false }
                caption.text = if (vi) "★ để ghim · giữ lâu để xoá" else "★ to pin · long-press to delete"
                actions.addView(iconBtn(R.drawable.ic_search, fg) { listener?.notesStartSearch() }, LayoutParams(px(48), -1))
                clearButton(rows.count { !it.second }, "mục", "items") { ClipStore.clear(context) }
                if (!searching) {
                    if (rows.isEmpty() && !Settings.bool(context, Settings.CLIP_HISTORY)) empty(fg, if (vi) "Đang tắt lịch sử bảng nhớ tạm. Bật trong cài đặt TKey." else "Clipboard history is off. Turn it on in TKey settings.")
                    else if (rows.isEmpty()) empty(fg, if (vi) "Chưa có gì. Sao chép một đoạn chữ để nó xuất hiện ở đây." else "Nothing yet. Copy some text and it will show up here.")
                }
                for ((t, p) in rows) {
                    if (!hit(t)) continue
                    card(fg, bg, t.replace('\n', ' '), p,
                        { if (!ClipStore.togglePin(context, t)) toast(if (vi) "Chỉ ghim được ${ClipStore.MAX_PINNED} mục" else "You can pin up to ${ClipStore.MAX_PINNED} items"); load() },
                        { listener?.notesInsert(t) },
                        { ClipStore.removeText(context, t); toast(if (vi) "Đã xoá" else "Deleted"); load() })
                }
            }
            else -> {
                caption.text = when (ShortcutStore.sortMode(context)) { 1 -> if (vi) "Cũ nhất" else "Oldest"; 2 -> "A–Z"; else -> if (vi) "Mới nhất" else "Newest" }
                actions.addView(iconBtn(R.drawable.ic_search, fg) { listener?.notesStartSearch() }, LayoutParams(px(48), -1))
                actions.addView(actionBtn("\u21C5", 20f, fg) { ShortcutStore.nextSort(context); load() }, LayoutParams(-2, -1))
                val sc = ShortcutStore.all(context)
                val pins = ShortcutStore.pinned(context)
                clearButton(sc.count { it.first !in pins }, "gõ tắt", "shortcuts") { ShortcutStore.clearUnpinned(context) }
                actions.addView(actionBtn("+", 26f, fg) { listener?.notesEditShortcut(-1) }, LayoutParams(-2, -1))
                if (!searching && sc.isEmpty()) empty(fg, if (vi) "Chưa có gõ tắt. Bấm + để thêm, ví dụ stk → số tài khoản. Gõ chữ viết tắt rồi bấm cách để thay." else "No shortcuts yet. Tap + to add one, e.g. addr → your address. Type it, then space, to expand.")
                for (i in ShortcutStore.order(context)) {
                    val p = sc[i]
                    if (!hit(p.first) && !hit(p.second)) continue
                    val s = SpannableStringBuilder(p.first).apply { setSpan(StyleSpan(Typeface.BOLD), 0, length, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE); append("  \u2192  " + p.second.replace('\n', ' ')) }
                    card(fg, bg, s, p.first in pins, { ShortcutStore.togglePin(context, p.first); load() }, { listener?.notesInsert(p.second) }, { listener?.notesEditShortcut(i) })
                }
            }
        }
        if (searching && list.childCount == 0) empty(fg, if (vi) "Không có kết quả." else "No results.")
    }
}
