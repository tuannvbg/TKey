package app.vikey.ime

import android.content.Context
import org.json.JSONArray
import java.text.Normalizer

/** Idioms, proverbs and set phrases for the phrase cells: after the word or words just typed, the strip offers the rest of
 *  a phrase that begins with them ("mưa" → "mưa dầm thấm lâu"). Three sources: the built-in list (assets/Idioms.txt, the
 *  commoner first), the user's own phrases (kept in the settings, first in line) and a set of built-in phrases the user
 *  hid. The user's phrases and the hidden ones go in and out of the import/export file ("idioms", "idiomsHidden"). */
object Idioms {
    private const val USER = "user_idioms"
    private const val HIDDEN = "hidden_idioms"
    @Volatile private var builtin: List<String> = emptyList()
    @Volatile private var mine: List<String> = emptyList()
    @Volatile private var hidden: Set<String> = emptySet()
    @Volatile private var list: List<List<String>> = emptyList()   // what the strip uses
    /** A first word that starts more phrases than this is too common to offer one ("một", "ăn"), unless two words were typed. */
    const val COMMON_START = 5

    val mineCount: Int get() = mine.size
    val hiddenCount: Int get() = hidden.size

    fun norm(s: String): String = Normalizer.normalize(s, Normalizer.Form.NFC).lowercase().trim().replace(Regex("\\s+"), " ")

    /** Two to twelve words of letters and digits, at most 80 characters. */
    fun valid(s: String): Boolean {
        if (s.isEmpty() || s.length > 80) return false
        val w = s.split(' ')
        return w.size in 2..12 && w.all { it.isNotEmpty() && it.all(Char::isLetterOrDigit) }
    }

    private fun rebuild() { list = (mine + builtin.filter { it !in hidden }).distinct().map { it.split(' ') } }

    /** Tests: the built-in list only. */
    fun set(l: List<List<String>>) { builtin = l.map { it.joinToString(" ") }; mine = emptyList(); hidden = emptySet(); rebuild() }

    fun load(c: Context) {
        if (builtin.isEmpty()) builtin = try {
            c.assets.open("Idioms.txt").bufferedReader(Charsets.UTF_8).useLines { lines ->
                lines.map { norm(it) }.filter { it.isNotEmpty() && !it.startsWith("#") }.toList()
            }
        } catch (_: Exception) { emptyList() }
        val p = Settings.prefs(c)
        mine = readArray(p.getString(USER, null))
        hidden = readArray(p.getString(HIDDEN, null)).toSet()
        rebuild()
    }

    private fun readArray(s: String?): List<String> = try {
        if (s == null) emptyList() else JSONArray(s).let { a -> (0 until a.length()).map { a.optString(it, "") }.filter { it.isNotEmpty() } }
    } catch (_: Exception) { emptyList() }

    private fun save(c: Context) {
        Settings.prefs(c).edit().putString(USER, JSONArray(mine).toString()).putString(HIDDEN, JSONArray(hidden.toList()).toString()).apply()
        rebuild()
    }

    /** The phrases to show on screen: (phrase, is the user's own), the user's first; `query` ignores accents. */
    fun entries(query: String = ""): List<Pair<String, Boolean>> {
        val q = EmojiIndex.fold(query.trim())
        val all = mine.map { it to true } + builtin.distinct().filter { it !in hidden && it !in mine }.map { it to false }
        return if (q.isEmpty()) all else all.filter { EmojiIndex.fold(it.first).contains(q) }
    }

    /** Adds one of the user's own phrases; false when it is not valid or already there. */
    fun add(c: Context, text: String): Boolean {
        val t = norm(text)
        if (!valid(t)) return false
        load(c)
        if (t in mine) return false
        mine = listOf(t) + mine
        hidden = hidden - t
        save(c)
        return true
    }

    /** The user's own phrase is deleted; a built-in one is hidden (so an update of the app does not bring it back). */
    fun remove(c: Context, text: String) {
        load(c)
        if (text in mine) mine = mine - text else hidden = hidden + text
        save(c)
    }

    /** Changes a phrase: the user's own one is rewritten in place; a built-in one is hidden and the new text becomes the user's own. */
    fun replace(c: Context, old: String, text: String): Boolean {
        val t = norm(text)
        if (!valid(t)) return false
        load(c)
        if (t == old) return true
        if (old in mine) mine = mine.map { if (it == old) t else it }.distinct() else { hidden = hidden + old; mine = listOf(t) + mine.filter { it != t } }
        hidden = hidden - t
        save(c)
        return true
    }

    fun restoreHidden(c: Context) { load(c); hidden = emptySet(); save(c) }

    fun toJson(): JSONArray = JSONArray(mine)
    fun hiddenJson(): JSONArray = JSONArray(hidden.toList().sorted())

    /** Merges an import file: new valid phrases of the user (returns how many) and the hidden ones. */
    fun merge(c: Context, own: JSONArray?, hide: JSONArray?): Int {
        load(c)
        var added = 0
        val m = ArrayList(mine)
        if (own != null) for (i in 0 until own.length()) {
            val t = norm(own.optString(i, ""))
            if (valid(t) && t !in m) { m.add(t); added++ }
        }
        mine = m
        if (hide != null) hidden = hidden + (0 until hide.length()).map { norm(hide.optString(it, "")) }.filter { it.isNotEmpty() }
        save(c)
        return added
    }

    /** The rest of up to `limit` phrases that begin with the last words typed (the longest match of up to 3 words first). */
    fun rest(typed: List<String>, limit: Int): List<String> = match(typed, limit).second

    /** Like rest, with how many of the typed words the phrases matched (0 when none); two or more is a sure match. */
    fun match(typed: List<String>, limit: Int): Pair<Int, List<String>> {
        for (k in minOf(3, typed.size) downTo 1) {
            val tail = typed.takeLast(k)
            val hits = list.filter { it.size > k && it.subList(0, k) == tail }
            if (hits.isEmpty()) continue
            if (k == 1 && hits.size > COMMON_START) return 0 to emptyList()
            return k to hits.map { it.drop(k).joinToString(" ") }.distinct().take(limit)
        }
        return 0 to emptyList()
    }

    private val FUNCTION_WORDS = setOf("là", "và", "của", "với", "thì", "mà", "để", "cho", "có", "được", "bị", "này", "đó", "ở", "trong",
        "những", "các", "một", "đã", "sẽ", "đang", "rất", "cũng", "còn", "nhưng", "vì", "nên", "khi", "nếu", "làm", "như", "đây", "thế")

    /** A word that reads as the second word of a phrase: letters, at least two, and not a word that only joins others ("mưa làm"). */
    fun goodSecond(w: String): Boolean = w.length >= 2 && w.all { it.isLetter() } && w.lowercase() !in FUNCTION_WORDS
}
