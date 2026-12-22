package app.vikey.ime

import android.content.Context
import java.io.File
import java.text.Normalizer
import kotlin.math.pow

/**
 * The words this user types, learned on the device: how often each word was typed (and when last) and which word
 * follows which. The suggestion strip puts them before the built-in models' guesses (VikeyIME). Only words are kept,
 * never sentences; nothing leaves the phone. One text file: "u<TAB>word<TAB>count<TAB>day" and
 * "b<TAB>previous<TAB>word<TAB>count<TAB>day"; a word line may end with two more numbers (capital / lower case counts). Old, rarely used words weigh less (half-life 90 days) and the
 * least weighty are dropped when the lists grow too long.
 */
class UserWordStore(private val file: File?) {
    /** cap / low: times the word was typed in the middle of a sentence with a capital (a name) or in lower case. */
    class Entry(var count: Int, var day: Int, var cap: Int = 0, var low: Int = 0)

    private val lock = Any()
    private val words = HashMap<String, Entry>()
    private val pairs = HashMap<String, HashMap<String, Entry>>()
    private var unsaved = 0
    @Volatile private var saving = false

    companion object {
        const val MAX_WORDS = 20_000
        const val KEEP_WORDS = 15_000
        const val MAX_PAIRS = 60_000
        const val KEEP_PAIRS = 45_000
        /** A word is offered only after it was typed this many times (a typo typed once is not a habit). */
        const val MIN_USES = 2
        private const val HALF_LIFE_DAYS = 90.0

        fun dayNumber(): Int = (System.currentTimeMillis() / 86_400_000L).toInt()
        fun norm(s: String): String = Normalizer.normalize(s, Normalizer.Form.NFC).lowercase()

        /** Letters (with their marks) and apostrophes, 2 to 24 long: no digits, links, codes. */
        fun valid(w: String): Boolean {
            if (w.length < 2 || w.length > 24) return false
            var letters = 0
            for (ch in w) {
                if (ch.isLetter() || Character.getType(ch) == Character.NON_SPACING_MARK.toInt()) letters++
                else if (ch != '\'' && ch != '’') return false
            }
            return letters >= 2
        }
    }

    private fun weight(e: Entry, day: Int): Double = e.count * 0.5.pow(maxOf(0, day - e.day) / HALF_LIFE_DAYS)

    private fun bump(m: HashMap<String, Entry>, key: String, day: Int, cap: Int = 0, low: Int = 0) {
        val e = m[key]
        if (e == null) { m[key] = Entry(1, day, cap, low); return }
        if (e.count < 60_000) e.count++
        e.day = day
        if (e.cap < 60_000) e.cap += cap
        if (e.low < 60_000) e.low += low
    }

    /** The word as the strip shows it: with its capital when, inside sentences, it was typed with one more often than
     *  without (names, places: "Thương"); a capital at the start of a sentence says nothing (the keyboard puts it there). */
    private fun shown(w: String, e: Entry): String = if (e.cap > e.low) w.substring(0, 1).uppercase() + w.substring(1) else w

    /** `word` was typed after `prev` (null at the start of a sentence). */
    fun learn(prev: String?, word: String, day: Int = dayNumber()) {
        val w = norm(word)
        if (!valid(w)) return
        val raw = Normalizer.normalize(word, Normalizer.Form.NFC)
        val title = raw.length >= 2 && raw[0].isUpperCase() && raw.substring(1).none { it.isUpperCase() }
        val lower = raw.none { it.isUpperCase() }
        var flushNow = false
        synchronized(lock) {
            bump(words, w, day, if (prev != null && title) 1 else 0, if (prev != null && lower) 1 else 0)
            val p = prev?.let { norm(it) }
            if (p != null && valid(p)) bump(pairs.getOrPut(p) { HashMap() }, w, day)
            unsaved++
            if (unsaved >= 40) flushNow = true
        }
        if (flushNow) flushAsync()
    }

    /** The learned words that go on from `prefix`, the ones typed most and lately first; after `prev` they weigh more. */
    fun completions(prefix: String, prev: String?, limit: Int, day: Int = dayNumber()): List<String> {
        val pre = norm(prefix)
        if (pre.isEmpty() || limit <= 0) return emptyList()
        return synchronized(lock) {
            val after = prev?.let { pairs[norm(it)] }
            val scored = ArrayList<Pair<String, Double>>()
            for ((w, e) in words) {
                if (e.count < MIN_USES || w.length <= pre.length || !w.startsWith(pre)) continue
                var s = weight(e, day)
                val pe = after?.get(w)
                if (pe != null) s += 3 * weight(pe, day)
                scored.add(Pair(shown(w, e), s))
            }
            scored.sortWith(compareByDescending<Pair<String, Double>> { it.second }.thenBy { it.first })
            scored.take(limit).map { it.first }
        }
    }

    /** The words this user typed after `prev`, most and latest first. */
    fun next(prev: String, limit: Int, day: Int = dayNumber()): List<String> {
        val p = norm(prev)
        if (p.isEmpty() || limit <= 0) return emptyList()
        return synchronized(lock) {
            val m = pairs[p]
            if (m == null) emptyList<String>() else {
                val scored = ArrayList<Pair<String, Double>>()
                for ((w, e) in m) if (e.count >= MIN_USES) scored.add(Pair(words[w]?.let { shown(w, it) } ?: w, weight(e, day)))
                scored.sortWith(compareByDescending<Pair<String, Double>> { it.second }.thenBy { it.first })
                scored.take(limit).map { it.first }
            }
        }
    }

    /** Everything learned, one line each (as in the file), for the export. */
    fun exportLines(): List<String> = synchronized(lock) {
        val out = ArrayList<String>(words.size + 16)
        for ((w, e) in words) out.add("u\t$w\t${e.count}\t${e.day}\t${e.cap}\t${e.low}")
        for ((p, m) in pairs) for ((w, e) in m) out.add("b\t$p\t$w\t${e.count}\t${e.day}")
        out
    }

    /** Merge lines from an export: new words are added, known ones keep the larger count and the later day (so the
     *  same file imported twice changes nothing). Returns how many words were new. */
    fun importLines(lines: List<String>): Int {
        var added = 0
        synchronized(lock) {
            for (line in lines) {
                val t = line.split('\t')
                try {
                    if ((t.size == 4 || t.size == 6) && t[0] == "u") {
                        val w = norm(t[1])
                        if (valid(w) && merge(words, w, t[2], t[3], t.getOrNull(4) ?: "0", t.getOrNull(5) ?: "0")) added++
                    } else if (t.size == 5 && t[0] == "b") {
                        val p = norm(t[1]); val w = norm(t[2])
                        if (valid(p) && valid(w)) merge(pairs.getOrPut(p) { HashMap() }, w, t[3], t[4])
                    }
                } catch (_: NumberFormatException) {}
            }
            unsaved++
        }
        flushAsync()
        return added
    }

    private fun merge(m: HashMap<String, Entry>, key: String, count: String, day: String, cap: String = "0", low: String = "0"): Boolean {
        val c = count.toInt().coerceIn(1, 60_000)
        val d = day.toInt().coerceAtLeast(0)
        val cp = cap.toInt().coerceIn(0, 60_000)
        val lw = low.toInt().coerceIn(0, 60_000)
        val e = m[key]
        if (e == null) { m[key] = Entry(c, d, cp, lw); return true }
        if (c > e.count) e.count = c
        if (d > e.day) e.day = d
        if (cp > e.cap) e.cap = cp
        if (lw > e.low) e.low = lw
        return false
    }

    /** Learned words for a manager screen: those containing `query` (empty = all), the ones weighing most first, as
     *  the strip would show them with how often each was typed. */
    fun list(query: String, limit: Int, day: Int = dayNumber()): List<Pair<String, Int>> {
        val q = norm(query.trim())
        return synchronized(lock) {
            val out = ArrayList<Triple<String, Int, Double>>()
            for ((w, e) in words) if (q.isEmpty() || w.contains(q)) out.add(Triple(shown(w, e), e.count, weight(e, day)))
            out.sortWith(compareByDescending<Triple<String, Int, Double>> { it.third }.thenBy { it.first })
            out.take(limit).map { Pair(it.first, it.second) }
        }
    }

    /** Forget one word: it and every pair it is in, either side. Returns whether it was known. */
    fun remove(word: String): Boolean {
        val w = norm(word)
        var known: Boolean
        synchronized(lock) {
            known = words.remove(w) != null
            if (pairs.remove(w) != null) known = true
            for (m in pairs.values) if (m.remove(w) != null) known = true
            pairs.values.removeAll { it.isEmpty() }
            if (known) unsaved++
        }
        if (known) flushAsync()
        return known
    }

    val wordCount: Int get() = synchronized(lock) { words.size }

    /** Forget everything learned, in memory and on disk. */
    fun clear() {
        synchronized(lock) {
            words.clear(); pairs.clear(); unsaved = 0
            try { file?.delete() } catch (_: Exception) {}
        }
    }

    fun load() {
        val f = file ?: return
        synchronized(lock) {
            try {
                if (!f.exists()) return
                f.forEachLine { line ->
                    val t = line.split('\t')
                    try {
                        if ((t.size == 4 || t.size == 6) && t[0] == "u") {
                            val w = norm(t[1])
                            if (valid(w)) words[w] = Entry(t[2].toInt(), t[3].toInt(), t.getOrNull(4)?.toInt() ?: 0, t.getOrNull(5)?.toInt() ?: 0)
                        } else if (t.size == 5 && t[0] == "b") {
                            val p = norm(t[1]); val w = norm(t[2])
                            if (valid(p) && valid(w)) pairs.getOrPut(p) { HashMap() }[w] = Entry(t[3].toInt(), t[4].toInt())
                        }
                    } catch (_: NumberFormatException) {}
                }
            } catch (_: Exception) {}
        }
    }

    /** Write what changed since the last write (a no-op when nothing did). */
    fun flush() {
        val f = file ?: return
        synchronized(lock) {
            if (unsaved == 0) return
            unsaved = 0
            prune(dayNumber())
            val sb = StringBuilder()
            for ((w, e) in words) sb.append("u\t").append(w).append('\t').append(e.count).append('\t').append(e.day).append('\t').append(e.cap).append('\t').append(e.low).append('\n')
            for ((p, m) in pairs) for ((w, e) in m) sb.append("b\t").append(p).append('\t').append(w).append('\t').append(e.count).append('\t').append(e.day).append('\n')
            try {
                val tmp = File(f.parentFile, f.name + ".tmp")
                tmp.writeText(sb.toString())
                if (!tmp.renameTo(f)) { f.delete(); tmp.renameTo(f) }
            } catch (_: Exception) {}
        }
    }

    private fun flushAsync() {
        if (saving) return
        saving = true
        Thread { try { flush() } finally { saving = false } }.start()
    }

    private fun prune(day: Int) {
        if (words.size > MAX_WORDS) {
            val drop = words.entries.sortedBy { weight(it.value, day) }.take(words.size - KEEP_WORDS).map { it.key }
            for (k in drop) words.remove(k)
        }
        var total = 0
        for (m in pairs.values) total += m.size
        if (total > MAX_PAIRS) {
            val all = ArrayList<Triple<String, String, Double>>(total)
            for ((p, m) in pairs) for ((w, e) in m) all.add(Triple(p, w, weight(e, day)))
            all.sortBy { it.third }
            for (t in all.take(total - KEEP_PAIRS)) pairs[t.first]?.remove(t.second)
            pairs.values.removeAll { it.isEmpty() }
        }
    }
}

/** The one store the keyboard and the app share (the same process). */
object UserWords {
    @Volatile var shared: UserWordStore = UserWordStore(null)
    private var installedFor: File? = null

    @Synchronized fun install(ctx: Context) {
        val f = File(ctx.applicationContext.filesDir, "learned_words.tsv")
        if (installedFor == f) return
        installedFor = f
        val s = UserWordStore(f)
        shared = s
        Thread { s.load() }.start()
    }
}
