package app.vikey.ime

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** Gõ tắt của riêng Vikey: viết tắt (chữ ASCII thường) → nội dung đầy đủ. Bộ gõ thay khi gõ xong từ và bấm cách. */
object ShortcutStore {
    private const val KEY = "shortcuts"
    private const val PIN_KEY = "shortcuts_pinned"   // mảng JSON các viết tắt đã ghim
    private const val SORT_KEY = "shortcuts_sort"

    fun pinned(c: Context): MutableSet<String> {
        val s = Settings.prefs(c).getString(PIN_KEY, null) ?: return linkedSetOf()
        return try {
            val a = JSONArray(s); val r = linkedSetOf<String>()
            for (i in 0 until a.length()) r.add(a.getString(i))
            r
        } catch (e: Exception) { linkedSetOf() }
    }

    private fun savePins(c: Context, p: Set<String>) {
        Settings.prefs(c).edit().putString(PIN_KEY, JSONArray(p.toList()).toString()).apply()
    }

    /** Ghim hoặc bỏ ghim một viết tắt; trả về true nếu giờ đã ghim. */
    fun togglePin(c: Context, abbr: String): Boolean {
        val p = pinned(c)
        val now = if (p.contains(abbr)) { p.remove(abbr); false } else { p.add(abbr); true }
        savePins(c, p)
        return now
    }

    private fun renamePin(c: Context, old: String, new: String?) {
        val p = pinned(c); if (!p.contains(old)) return
        p.remove(old); if (new != null) p.add(new)
        savePins(c, p)
    }

    /** Nhập danh sách ghim từ file xuất: chỉ nhận viết tắt đang có. */
    fun mergePins(c: Context, a: JSONArray) {
        val have = all(c).map { it.first }.toHashSet(); val p = pinned(c); var changed = false
        for (i in 0 until a.length()) { val k = a.optString(i, "").trim().lowercase(); if (k in have && p.add(k)) changed = true }
        if (changed) savePins(c, p)
    }

    fun sortMode(c: Context) = Settings.prefs(c).getInt(SORT_KEY, 0)   // 0 mới nhất, 1 cũ nhất, 2 A–Z
    fun nextSort(c: Context): Int { val m = (sortMode(c) + 1) % 3; Settings.prefs(c).edit().putInt(SORT_KEY, m).apply(); return m }

    /** Chỉ số gốc của các gõ tắt theo thứ tự hiển thị: đã ghim lên đầu, rồi theo kiểu sắp xếp. */
    fun order(c: Context): List<Int> {
        val l = all(c); val idx = l.indices.toList()
        val base = when (sortMode(c)) {
            1 -> idx.reversed()
            2 -> idx.sortedBy { l[it].first }
            else -> idx
        }
        val p = pinned(c)
        if (p.isEmpty()) return base
        return base.filter { l[it].first in p } + base.filter { l[it].first !in p }
    }

    /** Xoá mọi gõ tắt chưa ghim (mục đã ghim được giữ); trả về số mục đã xoá. */
    fun clearUnpinned(c: Context): Int {
        val l = all(c); val p = pinned(c)
        val keep = l.filter { it.first in p }
        val n = l.size - keep.size
        if (n > 0) save(c, keep)
        return n
    }

    fun valid(abbr: String) = abbr.isNotEmpty() && abbr.length <= 20 && abbr.all { it in 'a'..'z' }

    fun all(c: Context): MutableList<Pair<String, String>> {
        val s = Settings.prefs(c).getString(KEY, null) ?: return mutableListOf()
        return try {
            val a = JSONArray(s)
            MutableList(a.length()) { val o = a.getJSONObject(it); o.getString("k") to o.getString("v") }
        } catch (e: Exception) { mutableListOf() }
    }

    fun toJson(c: Context): JSONArray = JSONArray().also { a -> all(c).forEach { a.put(JSONObject().put("k", it.first).put("v", it.second)) } }

    private fun save(c: Context, l: List<Pair<String, String>>) {
        val a = JSONArray(); l.forEach { a.put(JSONObject().put("k", it.first).put("v", it.second)) }
        Settings.prefs(c).edit().putString(KEY, a.toString()).apply()
    }

    /** Thêm hoặc sửa (i = -1: thêm). Trùng viết tắt thì ghi đè mục cũ. */
    fun put(c: Context, i: Int, abbr: String, text: String) {
        val k = abbr.trim().lowercase(); val v = text.trim().take(NotesStore.MAX)
        if (!valid(k) || v.isEmpty()) return
        val l = all(c)
        val old = if (i in l.indices) l[i].first else null
        if (i in l.indices) l.removeAt(i)
        l.removeAll { it.first == k }
        l.add(0, k to v)
        save(c, l)
        if (old != null && old != k) renamePin(c, old, k)   // đổi viết tắt thì ghim đi theo
    }

    fun remove(c: Context, i: Int) {
        val l = all(c)
        if (i in l.indices) { val k = l.removeAt(i).first; save(c, l); renamePin(c, k, null) }
    }

    fun map(c: Context): Map<String, String> = all(c).toMap()

    /** Nhập từ mảng JSON; mục có viết tắt đã tồn tại thì giữ bản hiện có. Trả về số mục mới. */
    fun importArray(c: Context, a: JSONArray): Int {
        val l = all(c); val have = l.map { it.first }.toHashSet(); var n = 0
        for (i in 0 until a.length()) {
            val o = a.optJSONObject(i) ?: continue
            val k = o.optString("k").trim().lowercase(); val v = o.optString("v").trim().take(NotesStore.MAX)
            if (valid(k) && v.isNotEmpty() && have.add(k)) { l.add(k to v); n++ }
        }
        if (n > 0) save(c, l)
        return n
    }
}
