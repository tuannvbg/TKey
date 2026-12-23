package app.vikey.ime

import android.content.Context

/** Apps where TKey holds one language (1.0.41): 1 Vietnamese, 0 English. In such an app TKey starts in that language
 *  and does not switch by itself; leaving it brings back the language the user had. Kept in the settings as one
 *  "package=language" line per app. An app on the TKey-off list (ExcludedApps) types as pressed and ignores this. */
object AppLangLock {
    private const val KEY = "appLanguageLock"

    fun parse(s: String?): Map<String, Int> {
        if (s.isNullOrEmpty()) return emptyMap()
        val out = LinkedHashMap<String, Int>()
        for (line in s.lineSequence()) {
            val i = line.lastIndexOf('=')
            if (i <= 0) continue
            val pkg = line.substring(0, i).trim()
            val lang = line.substring(i + 1).trim().toIntOrNull() ?: continue
            if (ExcludedApps.valid(pkg) && (lang == 0 || lang == 1)) out[pkg] = lang
        }
        return out
    }

    fun encode(m: Map<String, Int>): String =
        m.filter { ExcludedApps.valid(it.key) && (it.value == 0 || it.value == 1) }
            .toSortedMap().entries.joinToString("\n") { "${it.key}=${it.value}" }

    fun all(c: Context): Map<String, Int> = parse(Settings.prefs(c).getString(KEY, null))

    /** The held language of the app in front, or null. TKey's own app is never held (its note box needs the keyboard as it is). */
    fun get(c: Context, pkg: String?): Int? = if (pkg == null || pkg == c.packageName) null else all(c)[pkg]

    /** lang null: let the app go. */
    fun set(c: Context, pkg: String, lang: Int?) {
        if (!ExcludedApps.valid(pkg)) return
        val m = LinkedHashMap(all(c))
        if (lang == null) m.remove(pkg) else m[pkg] = lang
        Settings.prefs(c).edit().putString(KEY, encode(m)).apply()
    }

    /** The next step when a row is tapped: not held -> Vietnamese -> English -> not held. */
    fun next(lang: Int?): Int? = when (lang) { null -> 1; 1 -> 0; else -> null }
}
