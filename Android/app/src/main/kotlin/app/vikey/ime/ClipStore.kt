package app.vikey.ime

import android.content.ClipboardManager
import android.content.Context
import org.json.JSONArray

/** Lịch sử bảng nhớ tạm: tối đa 30 mục, mới nhất ở trên, bỏ trùng; bỏ qua nội dung Android đánh dấu nhạy cảm. */
object ClipStore {
    const val MAX_ITEMS = 30
    private const val KEY = "clips"
    private const val LAST = "clip_last"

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
            val l = all(c); l.remove(t); l.add(0, t)
            save(c, l.take(MAX_ITEMS))
        } catch (_: Exception) {}
    }
}
