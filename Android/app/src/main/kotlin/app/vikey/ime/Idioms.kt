package app.vikey.ime

import android.content.Context
import java.text.Normalizer

/** Idioms, proverbs and set phrases (assets/Idioms.txt, one per line, the commoner first). After the word or words just
 *  typed, the strip offers the rest of a phrase that begins with them: "mưa" → "mưa dầm thấm lâu". */
object Idioms {
    @Volatile private var list: List<List<String>> = emptyList()
    /** A first word that starts more phrases than this is too common to offer one ("một", "ăn"), unless two words were typed. */
    const val COMMON_START = 5

    fun set(l: List<List<String>>) { list = l }

    fun load(c: Context) {
        if (list.isNotEmpty()) return
        list = try {
            c.assets.open("Idioms.txt").bufferedReader(Charsets.UTF_8).useLines { lines ->
                lines.map { Normalizer.normalize(it, Normalizer.Form.NFC).trim().lowercase() }
                    .filter { it.isNotEmpty() && !it.startsWith("#") }
                    .map { it.split(' ') }.toList()
            }
        } catch (_: Exception) { emptyList() }
    }

    /** The rest of up to `limit` phrases that begin with the last words typed (the longest match of up to 3 words first). */
    fun rest(typed: List<String>, limit: Int): List<String> {
        for (k in minOf(3, typed.size) downTo 1) {
            val tail = typed.takeLast(k)
            val hits = list.filter { it.size > k && it.subList(0, k) == tail }
            if (hits.isEmpty()) continue
            if (k == 1 && hits.size > COMMON_START) return emptyList()
            return hits.map { it.drop(k).joinToString(" ") }.distinct().take(limit)
        }
        return emptyList()
    }

    private val FUNCTION_WORDS = setOf("là", "và", "của", "với", "thì", "mà", "để", "cho", "có", "được", "bị", "này", "đó", "ở", "trong",
        "những", "các", "một", "đã", "sẽ", "đang", "rất", "cũng", "còn", "nhưng", "vì", "nên", "khi", "nếu", "làm", "như", "đây", "thế")

    /** A word that reads as the second word of a phrase: letters, at least two, and not a word that only joins others ("mưa làm"). */
    fun goodSecond(w: String): Boolean = w.length >= 2 && w.all { it.isLetter() } && w.lowercase() !in FUNCTION_WORDS
}
