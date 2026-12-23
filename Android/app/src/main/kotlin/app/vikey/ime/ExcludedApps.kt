package app.vikey.ime

import android.content.Context
import org.json.JSONArray

/** Apps where TKey types exactly what is pressed (Termux, games): no Telex, no auto switch, no suggestions, no
 *  auto-correct, no strip. Kept in the settings as one package name per line; travels in the import/export file
 *  ("excludedApps"), with the learned words. */
object ExcludedApps {
    private const val KEY = "excluded_apps"
    private val PACKAGE = Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+$")

    fun valid(pkg: String): Boolean = pkg.length <= 255 && PACKAGE.matches(pkg)

    fun parse(s: String?): Set<String> =
        if (s.isNullOrEmpty()) emptySet() else s.lineSequence().map { it.trim() }.filter { valid(it) }.toCollection(LinkedHashSet())

    fun encode(set: Set<String>): String = set.filter { valid(it) }.sorted().joinToString("\n")

    /** The set with the valid, new names added, and how many were new. */
    fun merge(base: Set<String>, incoming: List<String>): Pair<Set<String>, Int> {
        val out = LinkedHashSet(base); var n = 0
        for (p in incoming) { val t = p.trim(); if (valid(t) && out.add(t)) n++ }
        return out to n
    }

    fun all(c: Context): Set<String> = parse(Settings.prefs(c).getString(KEY, null))

    /** TKey's own app is never switched off (its note box needs the keyboard). */
    fun has(c: Context, pkg: String?): Boolean = pkg != null && pkg != c.packageName && pkg in all(c)

    fun set(c: Context, pkg: String, on: Boolean) {
        val cur = LinkedHashSet(all(c))
        if (if (on) cur.add(pkg) else cur.remove(pkg)) Settings.prefs(c).edit().putString(KEY, encode(cur)).apply()
    }

    fun toJson(c: Context): JSONArray = JSONArray(all(c).sorted())

    fun mergeFrom(c: Context, incoming: List<String>): Int {
        val (merged, n) = merge(all(c), incoming)
        if (n > 0) Settings.prefs(c).edit().putString(KEY, encode(merged)).apply()
        return n
    }
}
