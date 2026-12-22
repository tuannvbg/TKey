package app.vikey.ime

import android.content.Context
import android.graphics.Paint
import org.json.JSONArray
import java.text.Normalizer

/** Emoji data + search (English, Vietnamese, and the raw Telex keys); port of App/Model/EmojiSearch.swift. */
class Emoji(val char: String, val group: Int, val version: Double, val nameEN: String, val nameVI: String,
            val skins: List<String>, val popularity: Int, val terms: List<Term>) {
    fun withSkin(tone: Int) = if (tone > 0 && skins.size == 5) skins[tone - 1] else char
    override fun equals(other: Any?) = other is Emoji && other.char == char
    override fun hashCode() = char.hashCode()
}

class Term(val text: String, val weight: Int) {   // weight: name 3, keyword 2
    val folded = EmojiIndex.fold(text)
    val words = folded.split(" ").filter { it.isNotEmpty() }
    val exactWords = text.lowercase().split(" ").filter { it.isNotEmpty() }.toSet()
}

class EmojiIndex private constructor(val all: List<Emoji>) {
    /** An emoji by its character (Frequently Used keeps characters). */
    val byChar: Map<String, Emoji> by lazy { all.associateBy { it.char } }

    companion object {
        @Volatile private var shared: EmojiIndex? = null
        fun get(c: Context): EmojiIndex = shared ?: synchronized(this) { shared ?: load(c).also { shared = it } }
        /** The index if it is already loaded, never loading it (the suggestion strip must not wait for the asset). */
        fun peek(): EmojiIndex? = shared

        private fun load(c: Context): EmojiIndex {
            val rows = try { JSONArray(c.assets.open("Emoji.json").bufferedReader().readText()) } catch (e: Exception) { return EmojiIndex(emptyList()) }
            val paint = Paint()
            val out = ArrayList<Emoji>(rows.length())
            for (i in 0 until rows.length()) {
                val r = rows.optJSONArray(i) ?: continue
                if (r.length() < 8) continue
                val ch = r.optString(0); if (ch.isEmpty() || (!paint.hasGlyph(ch) && ch != "\uD83C\uDDE8\uD83C\uDDF6")) continue   // only what this Android can draw
                val en = r.optString(3); val vi = r.optString(4)
                val terms = ArrayList<Term>()
                for (s in listOf(en, vi)) if (s.isNotEmpty()) terms.add(Term(s, 3))
                for (k in (r.optString(5) + " | " + r.optString(6)).split(" | ")) if (k.isNotEmpty()) terms.add(Term(k, 2))
                // emoticons (":D", "=))", "^_^") rank like names: typing one exactly puts its emoji first (Tony)
                if (r.length() > 9) for (t in r.optString(9).split(" ")) if (t.isNotEmpty()) terms.add(Term(t, 3))
                val skins = ArrayList<String>(); r.optJSONArray(7)?.let { a -> for (j in 0 until a.length()) skins.add(a.optString(j)) }
                out.add(Emoji(ch, r.optInt(1), r.optDouble(2, 0.0), en, vi, skins, if (r.length() > 8) r.optInt(8) else 0, terms))
            }
            return EmojiIndex(out)
        }

        /** Function words that never bring up an emoji ("và", "the"): the search would hang one on them by their keywords. */
        private val STOP = hashSetOf(
            "và", "là", "có", "không", "tôi", "bạn", "anh", "em", "chị", "ông", "bà", "mình", "chúng", "đã", "sẽ", "đang", "của", "cho", "với",
            "này", "kia", "đó", "thì", "mà", "cũng", "ở", "trong", "ngoài", "trên", "dưới", "khi", "nếu", "vì", "nên", "để", "từ", "đến", "được",
            "bị", "các", "những", "một", "hai", "ba", "nhưng", "hay", "hoặc", "lại", "vẫn", "còn", "như", "sao", "đi", "ra", "vào", "rồi", "nào", "gì", "biển", "cây",
            "the", "an", "and", "or", "but", "if", "of", "to", "in", "on", "at", "for", "with", "from", "by", "is", "are", "was", "were", "be", "been",
            "am", "you", "he", "she", "it", "we", "they", "me", "my", "your", "his", "her", "our", "their", "this", "that", "these", "those", "what",
            "who", "when", "where", "why", "how", "do", "does", "did", "have", "has", "had", "will", "would", "can", "could", "not", "no", "so", "as",
            "up", "out", "about", "all", "just", "there", "here", "then", "than", "too", "very", "one", "two",
        )

        /** Lowercase, no accents, đ → d. */
        fun fold(s: String): String = Normalizer.normalize(s.lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{Mn}+"), "").replace('đ', 'd')
    }

    /** Whole names (English and Vietnamese, and the part after "flag: " / "cờ: ") of the emoji people use, keyed as typed
     *  (accents kept) and, for names without accents or of several words, without accents too. Only whole names: a
     *  keyword such as "you" or "time" would hang an emoji on ordinary words. */
    private val byName: Map<String, Emoji> by lazy {
        val best = HashMap<String, Emoji>()
        for (e in all) {
            if (e.popularity < 1) continue
            for (nm in listOf(e.nameEN, e.nameVI)) {
                val low = nm.lowercase().trim()
                val parts = if (low.contains(": ")) listOf(low, low.substringAfter(": ")) else listOf(low)
                for (p in parts) {
                    if (p.length < 2 || !p.all { it.isLetterOrDigit() || it == ' ' }) continue
                    val keys = if (fold(p) == p || p.contains(' ')) setOf(p, fold(p)) else setOf(p)
                    for (k in keys) { val cur = best[k]; if (cur == null || e.popularity > cur.popularity) best[k] = e }
                }
            }
        }
        best
    }

    /** The emoji to offer for a word or two just typed: the hand-picked ones for chat words (EmojiHints), else the one
     *  whose whole name it is ("Việt Nam" → the flag). */
    fun suggest(phrase: String): Emoji? {
        val q = phrase.lowercase().trim()
        if (q.length < 2) return null
        EmojiHints.lookup(q)?.let { ch -> byChar[ch]?.let { return it } }
        return byName[q]
    }

    @Volatile private var searchTable: Map<String, Emoji>? = null

    /** Builds, once and off the typing path, the answer of the emoji search for every word and phrase that has one, so a
     *  lookup while typing is a single map read (instant, like the word suggestions). For each emoji, the whole names and
     *  keywords and the words in them are scored with the panel's own search scoring against that emoji's terms; a key
     *  keeps the emoji that scores best. Whole words only (55 is a keyword equal to a word, 70 a name's); popular emoji
     *  and short names win ties; nothing for function words. No word list of its own. */
    fun prepareSearch() {
        if (searchTable != null) return
        val best = HashMap<String, Emoji>(32768)
        val bestV = HashMap<String, Double>(32768)
        for ((i, e) in all.withIndex()) {
            val keys = HashSet<String>()
            for (t in e.terms) {
                val low = t.text.lowercase().trim()
                if (low.isEmpty() || low.length > 40) continue
                val bases = if (low.contains(": ")) listOf(low, low.substringAfter(": ")) else listOf(low)   // "cờ: Việt Nam" is also "việt nam"
                for (base in bases) {
                    keys.add(base)
                    val ws = base.split(" ").filter { it.isNotEmpty() }
                    if (ws.size in 2..4) keys.addAll(ws)
                }
            }
            val variants = HashSet<String>()
            for (k in keys) { variants.add(k); variants.add(fold(k)) }   // as typed with accents, and without
            for (k in variants) {
                if (k.length < 2 || k in STOP || !k.all { it.isLetterOrDigit() || it == ' ' }) continue
                val words = k.split(" ").filter { it.isNotEmpty() }.map { it to fold(it) }
                val s = score(words, e.terms)
                if (s < 55) continue
                val v = s + 3.0 * e.popularity - 2.0 * e.nameEN.split(' ').size - i * 0.0005
                if (v > (bestV[k] ?: -1e9)) { bestV[k] = v; best[k] = e }
            }
        }
        searchTable = best
    }

    /** The emoji EmojiHints names for the word, if any: it goes before what the search finds. */
    fun hint(phrase: String): Emoji? = EmojiHints.lookup(phrase.lowercase().trim())?.let { byChar[it] }

    /** Laban Key style: the emoji the search finds for the word (or two words) just typed. Nothing until the table is built. */
    fun searchSuggest(phrase: String): Emoji? = searchTable?.get(phrase.lowercase().trim())

    /** Best matches first. `raw` is the keys as typed; the Telex reading of the same keys is searched too. */
    fun search(raw: String, limit: Int = 200, among: List<Emoji>? = null): List<Emoji> {
        val q = raw.lowercase().trim()
        if (q.isEmpty()) return emptyList()
        val variants = arrayListOf(q)
        val t = Telex.convert(q); if (t != q) variants.add(t)
        val queries = variants.map { v -> v.split(" ").filter { it.isNotEmpty() }.map { it to fold(it) } }
        val scored = ArrayList<Triple<Int, Int, Emoji>>()
        for ((i, e) in (among ?: all).withIndex()) {
            var best = 0
            for (words in queries) best = maxOf(best, score(words, e.terms))
            if (best > 0) scored.add(Triple(best * 2 + e.popularity, i, e))
        }
        scored.sortWith(compareByDescending<Triple<Int, Int, Emoji>> { it.first }.thenBy { it.second })
        return scored.take(limit).map { it.third }
    }

    private fun score(words: List<Pair<String, String>>, terms: List<Term>): Int {
        var total = 0
        val whole = words.joinToString(" ") { it.second }
        for ((exact, folded) in words) {
            var best = 0
            val accented = exact != folded
            for (t in terms) {
                val name = t.weight == 3
                var s = 0
                if (t.folded == whole) s = if (name) 100 else 65
                else for (tw in t.words) if (tw.startsWith(folded)) {
                    s = maxOf(s, if (tw.length == folded.length) (if (name) 70 else 55) else (if (name) 45 else 30))
                    if (tw.length == folded.length) break
                }
                if (s <= 0) continue
                if (exact in t.exactWords) s += 10 else if (accented) s -= 40
                if (name) s += maxOf(0, 6 - t.words.size)
                best = maxOf(best, s)
            }
            if (best <= 0) return 0
            total += best
        }
        return total / words.size
    }
}

/** Where Frequently Used is kept: the keyboard's own SharedPreferences ("vikey"); a map in tests. */
interface UsageStore {
    fun get(key: String): String?
    fun put(key: String, value: String)
}

/** The keyboard's SharedPreferences as a UsageStore (written in the background, like every keyboard preference). */
class PrefsStore(private val p: android.content.SharedPreferences) : UsageStore {
    override fun get(key: String): String? = p.getString(key, null)
    override fun put(key: String, value: String) { p.edit().putString(key, value).apply() }
}

/** Frequently Used emoji, ranked like Apple's keyboard (D68; port of EmojiUsage in App/Model/EmojiSearch.swift): every pick
 *  gets the next number; a pick made n picks ago weighs 1 / (1 + 0.1 n), and an emoji's score is the sum of its picks. The
 *  list keeps its order: a picked emoji moves to where its new score fits; a new one comes in while there are fewer than 30,
 *  or when it beats the last one, which leaves (else it joins at the end: the list can grow past 30, only the first 30
 *  show). Once there are 1,000 picks only the last 500 are kept. Until there are enough picks, the starters fill the block. */
object EmojiUsage {
    const val KEY = "EmojiRecents"
    /** Before D68: one fading score per emoji (each pick +1, the others x 0.97), as "char\tscore" lines. Read once. */
    const val LEGACY_KEY = "EmojiUsage"
    const val LIST_SIZE = 30
    /** Until enough picks exist, the block is filled with the emoji people use most. */
    val starter = listOf("😂", "❤️", "🥰", "😍", "😭", "👍", "🙏", "😊", "🔥", "😘", "🤣", "🥺", "😅", "🎉", "💕", "😁", "🙂", "😉",
                         "🤔", "👏", "😎", "💪", "✨", "😢", "🙌", "💯", "😆", "🤗", "😴", "👌")

    /** The picks and the list. Stored as text: "next\tN", "list\te1\te2…", then one "e\tp1,p2,…" line per emoji. */
    internal class State {
        var next = 0                                   // the number the next pick gets
        val picks = LinkedHashMap<String, ArrayList<Int>>()
        val list = ArrayList<String>()

        fun score(e: String): Double {
            var sum = 0.0
            for (p in picks[e] ?: return 0.0) if (next - p >= 1) sum += 1 / (1 + 0.1 * (next - p).toDouble())
            return sum
        }

        fun pick(e: String) {
            picks.getOrPut(e) { ArrayList() }.add(next)
            next += 1
            val s = score(e)
            val at = list.indexOf(e)
            if (at >= 0) list.removeAt(at)
            else if (list.size >= LIST_SIZE && score(list.last()) < s) list.removeAt(list.size - 1)
            val i = list.indexOfFirst { score(it) < s }
            list.add(if (i < 0) list.size else i, e)
            if (next > 1000) {   // keep the last 500 picks, numbered from 0; their weights stay the same
                val first = next - 500
                val it = picks.entries.iterator()
                while (it.hasNext()) {
                    val en = it.next()
                    val kept = en.value.filter { p -> p >= first }.map { p -> p - first }
                    if (kept.isEmpty()) it.remove() else { en.value.clear(); en.value.addAll(kept) }
                }
                next -= first
            }
        }

        fun encode(): String = buildString {
            append("next\t").append(next).append('\n')
            append("list"); for (e in list) append('\t').append(e); append('\n')
            for ((e, ps) in picks) { append(e).append('\t').append(ps.joinToString(",")).append('\n') }
        }

        companion object {
            fun decode(s: String?): State? {
                if (s.isNullOrEmpty()) return null
                val st = State()
                for (line in s.split('\n')) {
                    if (line.isEmpty()) continue
                    val parts = line.split('\t')
                    when (parts[0]) {
                        "next" -> st.next = parts.getOrNull(1)?.toIntOrNull() ?: 0
                        "list" -> st.list.addAll(parts.drop(1).filter { it.isNotEmpty() })
                        else -> if (parts.size == 2) st.picks[parts[0]] = ArrayList(parts[1].split(',').mapNotNull { it.toIntOrNull() })
                    }
                }
                return st
            }
        }
    }

    fun record(char: String, d: UsageStore) {
        val s = State.decode(d.get(KEY)) ?: State()
        s.pick(char)
        d.put(KEY, s.encode())
    }

    fun frequent(d: UsageStore, n: Int): List<String> {
        val list = ArrayList(State.decode(d.get(KEY))?.list ?: emptyList<String>())
        for (e in starter) if (list.size < n && e !in list) list.add(e)
        return list.take(n)
    }

    /** Starts the list from the old fading scores (Android before D68), once: lowest score first, each emoji picked about as
     *  many times as its score (1 to 20), so the order stays. */
    fun migrate(d: UsageStore) {
        if (d.get(KEY) != null) return
        val scores = HashMap<String, Double>()
        for (l in (d.get(LEGACY_KEY) ?: "").split("\n")) { val i = l.lastIndexOf('\t'); if (i > 0) l.substring(i + 1).toDoubleOrNull()?.let { scores[l.substring(0, i)] = it } }
        if (scores.isEmpty()) return
        val s = State()
        for ((e, v) in scores.entries.sortedWith { a, b -> if (a.value != b.value) a.value.compareTo(b.value) else b.key.compareTo(a.key) }) {
            repeat(minOf(20, maxOf(1, Math.round(v).toInt()))) { s.pick(e) }
        }
        d.put(KEY, s.encode())
    }
}
