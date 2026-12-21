package app.vikey.ime

import android.content.ClipboardManager
import android.content.Context
import org.json.JSONArray

/** Lịch sử bảng nhớ tạm: tối đa 30 mục, mới nhất ở trên, bỏ trùng; bỏ qua nội dung Android đánh dấu nhạy cảm; có thể ghim tối đa 10 mục. */
object ClipStore {
    const val MAX_ITEMS = 30
    private const val KEY = "clips"
    private const val LAST = "clip_last"
    private const val PIN_KEY = "clips_pinned"
    const val MAX_PINNED = 10

    /** Các mục đã ghim (mới ghim ở trên); không bị đẩy ra khỏi lịch sử khi đủ 30 mục và không bị "Xoá hết". */
    fun pinned(c: Context): MutableList<String> {
        val s = Settings.prefs(c).getString(PIN_KEY, null) ?: return mutableListOf()
        return try { val a = JSONArray(s); MutableList(a.length()) { a.getString(it) } } catch (e: Exception) { mutableListOf() }
    }
    private fun savePins(c: Context, l: List<String>) { Settings.prefs(c).edit().putString(PIN_KEY, JSONArray(l).toString()).apply() }

    /** Ghim hoặc bỏ ghim; trả về false nếu đã đủ MAX_PINNED mục ghim (không ghim thêm được). */
    fun togglePin(c: Context, t: String): Boolean {
        val p = pinned(c)
        if (p.remove(t)) {
            savePins(c, p)
            val l = all(c); l.remove(t); l.add(0, t); save(c, l.take(MAX_ITEMS))   // về lại lịch sử, ở trên cùng
            return true
        }
        if (p.size >= MAX_PINNED) return false
        p.add(0, t); savePins(c, p)
        val l = all(c); if (l.remove(t)) save(c, l)
        return true
    }

    /** Xoá một mục dù đang ghim hay không. */
    fun removeText(c: Context, t: String) {
        val p = pinned(c); if (p.remove(t)) savePins(c, p)
        val l = all(c); if (l.remove(t)) save(c, l)
    }

    fun all(c: Context): MutableList<String> {
        val s = Settings.prefs(c).getString(KEY, null) ?: return mutableListOf()
        return try { val a = JSONArray(s); MutableList(a.length()) { a.getString(it) } } catch (e: Exception) { mutableListOf() }
    }

    private fun save(c: Context, l: List<String>) { Settings.prefs(c).edit().putString(KEY, JSONArray(l).toString()).apply() }

    fun remove(c: Context, i: Int) { val l = all(c); if (i in l.indices) { l.removeAt(i); save(c, l) } }
    fun clear(c: Context) { save(c, emptyList()) }

    /** Đọc clipboard hiện tại và thêm vào lịch sử (nếu bật và chưa lấy mục này). */
    fun pull(c: Context) {
        if (!Settings.bool(c, Settings.CLIP_HISTORY)) return
        try {
            val cm = c.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = cm.primaryClip ?: return
            if (clip.itemCount == 0) return
            if (clip.description?.extras?.getBoolean("android.content.extra.IS_SENSITIVE", false) == true) return
            val t = clip.getItemAt(0).coerceToText(c)?.toString()?.trim().orEmpty().take(NotesStore.MAX)
            if (t.isEmpty()) return
            val p = Settings.prefs(c)
            if (p.getString(LAST, null) == t) return
            p.edit().putString(LAST, t).apply()
            if (pinned(c).contains(t)) return   // đã ghim thì không thêm vào lịch sử
            val l = all(c); l.remove(t); l.add(0, t)
            save(c, l.take(MAX_ITEMS))
        } catch (_: Exception) {}
    }
}
