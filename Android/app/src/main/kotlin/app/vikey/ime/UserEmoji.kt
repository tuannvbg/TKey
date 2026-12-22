package app.vikey.ime

import android.content.Context
import org.json.JSONObject
import java.text.Normalizer

/** The user's own emoji for words: "bão" → 🌀. It comes in with an import file ({"emoji": {"bão": "🌀"}}), is kept in the
 *  settings, and wins over EmojiHints. A key is one or two words (the strip looks at the last two); a value is one emoji. */
object UserEmoji {
    private const val KEY = "user_emoji"
    @Volatile private var exact: Map<String, String> = emptyMap()
    @Volatile private var folded: Map<String, String> = emptyMap()   // two-word keys without accents, like EmojiHints

    val count: Int get() = exact.size

    fun norm(k: String): String = Normalizer.normalize(k, Normalizer.Form.NFC).lowercase().trim().replace(Regex("\\s+"), " ")

    /** One or two words made of letters and digits, at most 40 characters. */
    fun validKey(k: String): Boolean {
        if (k.isEmpty() || k.length > 40) return false
        val w = k.split(' ')
        return w.size <= 2 && w.all { it.isNotEmpty() && it.all(Char::isLetterOrDigit) }
    }

    /** Something that can be one emoji: not empty, short, no spaces. (The emoji list decides whether it really is one.) */
    fun validValue(v: String): Boolean = v.isNotEmpty() && v.length <= 20 && v.none { it.isWhitespace() }

    fun lookup(phrase: String): String? = exact[phrase] ?: folded[EmojiIndex.fold(phrase)]

    /** Replaces the table in memory (the settings are written by merge). */
    fun set(m: Map<String, String>) {
        exact = m
        folded = m.entries.filter { it.key.contains(' ') }.associate { EmojiIndex.fold(it.key) to it.value }
    }

    fun load(c: Context) {
        val s = Settings.prefs(c).getString(KEY, null) ?: return set(emptyMap())
        try {
            val o = JSONObject(s)
            set(o.keys().asSequence().associateWith { o.getString(it) })
        } catch (_: Exception) { set(emptyMap()) }
    }

    fun toJson(): JSONObject = JSONObject().also { o -> exact.toSortedMap().forEach { (k, v) -> o.put(k, v) } }

    private fun save(c: Context, m: Map<String, String>) {
        set(m)
        Settings.prefs(c).edit().putString(KEY, toJson().toString()).apply()
    }

    /** The pairs whose word or emoji contains the query (accents ignored), by word. */
    fun list(query: String = ""): List<Pair<String, String>> {
        val q = EmojiIndex.fold(query.trim())
        return exact.toSortedMap().entries.filter { q.isEmpty() || EmojiIndex.fold(it.key).contains(q) || it.value == query.trim() }
            .map { it.key to it.value }
    }

    /** Adds or changes one pair from the screen; false when the word or the emoji is not valid. */
    fun put(c: Context, word: String, emoji: String): Boolean {
        val k = norm(word); val v = emoji.trim()
        if (!validKey(k) || !validValue(v)) return false
        load(c)
        save(c, LinkedHashMap(exact).also { it[k] = v })
        return true
    }

    fun remove(c: Context, word: String) {
        load(c)
        save(c, LinkedHashMap(exact).also { it.remove(norm(word)) })
    }

    /** Adds the valid pairs of an import file (a key already there takes the new emoji); returns how many keys were new. */
    fun merge(c: Context, o: JSONObject): Int {
        load(c)
        val m = LinkedHashMap(exact)
        var added = 0
        for (k0 in o.keys()) {
            val k = norm(k0); val v = o.optString(k0, "").trim()
            if (!validKey(k) || !validValue(v)) continue
            if (m.put(k, v) == null) added++
        }
        save(c, m)
        return added
    }
}
