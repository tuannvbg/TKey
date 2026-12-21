package app.vikey.ime

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

/** Gõ tắt của riêng Vikey: viết tắt (chữ ASCII thường) → nội dung đầy đủ. Bộ gõ thay khi gõ xong từ và bấm cách. */
object ShortcutStore {
    private const val KEY = "shortcuts"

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
        if (i in l.indices) l.removeAt(i)
        l.removeAll { it.first == k }
        l.add(0, k to v)
        save(c, l)
    }

    fun remove(c: Context, i: Int) { val l = all(c); if (i in l.indices) { l.removeAt(i); save(c, l) } }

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
