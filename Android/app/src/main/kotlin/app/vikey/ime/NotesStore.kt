package app.vikey.ime

import android.content.Context
import org.json.JSONArray

/** Ghi chú của người dùng, lưu trong SharedPreferences "vikey" (khoá "notes", mảng JSON). */
object NotesStore {
    const val MAX = 1000
    private const val KEY = "notes"

    fun all(c: Context): MutableList<String> {
        val s = Settings.prefs(c).getString(KEY, null) ?: return mutableListOf()
        return try {
            val a = JSONArray(s)
            MutableList(a.length()) { a.getString(it) }
        } catch (e: Exception) { mutableListOf() }
    }

    var sort = 0   // 0 mới nhất, 1 cũ nhất, 2 A–Z
    fun sortMode(c: Context) = Settings.prefs(c).getInt("notes_sort", 0)
    fun nextSort(c: Context): Int { val m = (sortMode(c) + 1) % 3; Settings.prefs(c).edit().putInt("notes_sort", m).apply(); return m }
    /** Chỉ số gốc của các ghi chú theo thứ tự hiển thị. */
    fun order(c: Context): List<Int> {
        val l = all(c); val idx = l.indices.toList()
        return when (sortMode(c)) {
            1 -> idx.reversed()
            2 -> idx.sortedBy { l[it].lowercase() }
            else -> idx
        }
    }

    private fun save(c: Context, l: List<String>) {
        Settings.prefs(c).edit().putString(KEY, JSONArray(l).toString()).apply()
    }

    fun add(c: Context, t: String) {
        val x = t.trim().take(MAX); if (x.isEmpty()) return
        save(c, listOf(x) + all(c))          // mới nhất ở trên cùng
    }

    fun update(c: Context, i: Int, t: String) {
        val l = all(c); if (i !in l.indices) return
        val x = t.trim().take(MAX)
        if (x.isEmpty()) l.removeAt(i) else l[i] = x
        save(c, l)
    }

    fun remove(c: Context, i: Int) {
        val l = all(c); if (i in l.indices) { l.removeAt(i); save(c, l) }
    }

    /** Xuất ra JSON: {"app":"vikey-notes","version":2,"notes":[...],"shortcuts":[{"k":..,"v":..}]}; chỉ gồm phần được chọn. */
    fun exportJson(c: Context, notes: Boolean = true, shortcuts: Boolean = true): String {
        val o = org.json.JSONObject().put("app", "vikey-notes").put("version", 2)
        if (notes) o.put("notes", JSONArray(all(c)))
        if (shortcuts) o.put("shortcuts", ShortcutStore.toJson(c))
        return o.toString(2)
    }

    /** Nhập phần được chọn từ JSON (đối tượng có "notes"/"shortcuts" hoặc mảng thuần = ghi chú); gộp, bỏ mục trùng.
     *  Trả về (số ghi chú mới, số gõ tắt mới), null nếu file sai. */
    fun importCounts(c: Context, text: String, notes: Boolean = true, shortcuts: Boolean = true): Pair<Int, Int>? {
        return try {
            val s = text.trim().removePrefix("\uFEFF")
            val obj = if (s.startsWith("[")) null else org.json.JSONObject(s)
            val a = if (obj == null) JSONArray(s) else obj.optJSONArray("notes")
            val sc = obj?.optJSONArray("shortcuts")
            if (obj != null && a == null && sc == null) return null
            var n = 0
            if (notes && a != null) {
                val cur = all(c); val have = cur.toHashSet()
                for (i in 0 until a.length()) {
                    val x = a.optString(i, "").trim().take(MAX)
                    if (x.isNotEmpty() && have.add(x)) { cur.add(x); n++ }
                }
                if (n > 0) save(c, cur)
            }
            val m = if (shortcuts && sc != null) ShortcutStore.importArray(c, sc) else 0
            n to m
        } catch (e: Exception) { null }
    }

    fun importJson(c: Context, text: String, notes: Boolean = true, shortcuts: Boolean = true): Int =
        importCounts(c, text, notes, shortcuts)?.let { it.first + it.second } ?: -1
}
