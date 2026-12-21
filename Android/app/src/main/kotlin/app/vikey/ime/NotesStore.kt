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
}
