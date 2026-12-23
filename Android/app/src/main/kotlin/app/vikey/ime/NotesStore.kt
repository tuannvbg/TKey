package app.vikey.ime

import android.content.Context
import org.json.JSONArray

/** Ghi chú của người dùng, lưu trong SharedPreferences "vikey" (khoá "notes", mảng JSON). */
object NotesStore {
    const val MAX = 1000
    private const val KEY = "notes"
    private const val PIN_KEY = "notes_pinned"   // mảng JSON các ghi chú đã ghim (theo nội dung)

    private val MARKS = Regex("\\p{M}+")
    /** Chữ thường, bỏ dấu (đ → d) để tìm "nguyen" ra "Nguyễn". */
    fun fold(s: String): String =
        java.text.Normalizer.normalize(s.lowercase(), java.text.Normalizer.Form.NFD).replace(MARKS, "").replace('đ', 'd')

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

    /** Ghim hoặc bỏ ghim một ghi chú; trả về true nếu giờ đã ghim. */
    fun togglePin(c: Context, text: String): Boolean {
        val p = pinned(c)
        val now = if (p.contains(text)) { p.remove(text); false } else { p.add(text); true }
        savePins(c, p)
        return now
    }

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
        val base = when (sortMode(c)) {
            1 -> idx.reversed()
            2 -> idx.sortedBy { l[it].lowercase() }
            else -> idx
        }
        val p = pinned(c)
        if (p.isEmpty()) return base
        return base.filter { l[it] in p } + base.filter { l[it] !in p }   // ghim lên đầu, giữ thứ tự sắp xếp trong mỗi nhóm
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
        val old = l[i]
        if (x.isEmpty()) l.removeAt(i) else l[i] = x
        save(c, l)
        movePin(c, old, if (x.isEmpty()) null else x)
    }

    fun remove(c: Context, i: Int) {
        val l = all(c); if (i in l.indices) { val old = l.removeAt(i); save(c, l); movePin(c, old, null) }
    }

    /** Xoá mọi ghi chú chưa ghim (ghi chú đã ghim được giữ); trả về số ghi chú đã xoá. */
    fun clearUnpinned(c: Context): Int {
        val l = all(c); val p = pinned(c)
        val keep = l.filter { it in p }
        val n = l.size - keep.size
        if (n > 0) save(c, keep)
        return n
    }

    /** Ghi chú đổi nội dung thì ghim đi theo; bị xoá thì bỏ ghim (trừ khi còn bản trùng nội dung). */
    private fun movePin(c: Context, old: String, new: String?) {
        if (old == new) return
        val p = pinned(c); if (!p.contains(old)) return
        if (new == null && all(c).contains(old)) return
        val r = linkedSetOf<String>()
        for (x in p) { if (x != old) r.add(x) else if (new != null) r.add(new) }
        savePins(c, r)
    }

    /** Xuất ra JSON: {"app":"vikey-notes","version":2,"notes":[...],"shortcuts":[{"k":..,"v":..}]}; chỉ gồm phần được chọn. */
    fun exportJson(c: Context, notes: Boolean = true, shortcuts: Boolean = true, learned: Boolean = false): String {
        val o = org.json.JSONObject().put("app", "vikey-notes").put("version", 2)
        if (notes) {
            o.put("notes", JSONArray(all(c)))
            val p = pinned(c).filter { all(c).contains(it) }
            if (p.isNotEmpty()) o.put("pinned", JSONArray(p))   // file cũ không có khoá này vẫn nhập được
        }
        if (shortcuts) {
            o.put("shortcuts", ShortcutStore.toJson(c))
            val have = ShortcutStore.all(c).map { it.first }.toHashSet()
            val sp = ShortcutStore.pinned(c).filter { it in have }
            if (sp.isNotEmpty()) o.put("shortcutsPinned", JSONArray(sp))
        }
        if (learned) {
            o.put("learned", JSONArray(UserWords.shared.exportLines()))   // the words typed most, as lines of UserWords' file
            UserEmoji.load(c); if (UserEmoji.count > 0) o.put("emoji", UserEmoji.toJson())   // the user's own emoji for words
            Idioms.load(c)   // the user's own idioms, and the built-in ones they hid
            if (Idioms.mineCount > 0) o.put("idioms", Idioms.toJson())
            if (Idioms.hiddenCount > 0) o.put("idiomsHidden", Idioms.hiddenJson())
            if (ExcludedApps.all(c).isNotEmpty()) o.put("excludedApps", ExcludedApps.toJson(c))   // the apps where TKey is off
        }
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
                val pa = obj?.optJSONArray("pinned")
                if (pa != null) {
                    val p = pinned(c); var changed = false
                    for (i in 0 until pa.length()) {
                        val x = pa.optString(i, "").trim().take(MAX)
                        if (x.isNotEmpty() && cur.contains(x) && p.add(x)) changed = true
                    }
                    if (changed) savePins(c, p)
                }
            }
            val m = if (shortcuts && sc != null) ShortcutStore.importArray(c, sc) else 0
            if (shortcuts && sc != null) obj?.optJSONArray("shortcutsPinned")?.let { ShortcutStore.mergePins(c, it) }
            n to m
        } catch (e: Exception) { null }
    }

    /** Like importCounts, and the learned words ("learned") and the emoji for words ("emoji") too; null if the
     *  file is none of these. */
    fun importAll(c: Context, text: String, notes: Boolean, shortcuts: Boolean, learned: Boolean): ImportResult? {
        val s = text.trim().removePrefix("\uFEFF")
        val obj = if (s.startsWith("[")) null else try { org.json.JSONObject(s) } catch (e: Exception) { null }
        val la = obj?.optJSONArray("learned")
        val eo = obj?.optJSONObject("emoji")
        val ia = obj?.optJSONArray("idioms"); val ha = obj?.optJSONArray("idiomsHidden")
        val xa = obj?.optJSONArray("excludedApps")
        val base = importCounts(c, text, notes, shortcuts)
        if (base == null && la == null && eo == null && ia == null && ha == null && xa == null) return null
        val l = if (learned && la != null) UserWords.shared.importLines((0 until la.length()).map { la.optString(it, "") }) else 0
        val e = if (learned && eo != null) UserEmoji.merge(c, eo) else 0
        val i = if (learned && (ia != null || ha != null)) Idioms.merge(c, ia, ha) else 0
        val x = if (learned && xa != null) ExcludedApps.mergeFrom(c, (0 until xa.length()).map { xa.optString(it, "") }) else 0
        return ImportResult(base?.first ?: 0, base?.second ?: 0, l, e, i, x)
    }

    /** What an import added that was new: notes, shortcuts, learned words, the user's emoji for words, the user's idioms. */
    data class ImportResult(val notes: Int, val shortcuts: Int, val learned: Int, val emoji: Int, val idioms: Int = 0, val apps: Int = 0)

    fun importJson(c: Context, text: String, notes: Boolean = true, shortcuts: Boolean = true): Int =
        importCounts(c, text, notes, shortcuts)?.let { it.first + it.second } ?: -1
}
