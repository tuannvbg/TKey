package app.vikey.ime

import java.text.Normalizer

/** What the strip offers for selected text (1.0.41): another letter case, or the Vietnamese accents taken off.
 *  Pure text in, text out, so it is tested without a phone. */
object TextTools {
    private val MARKS = Regex("\\p{M}+")

    /** Hello -> Hello, Việt Nam -> Viet Nam, Đà Nẵng -> Da Nang. */
    fun removeAccents(s: String): String =
        Normalizer.normalize(s, Normalizer.Form.NFD).replace(MARKS, "")
            .replace('đ', 'd').replace('Đ', 'D')
            .let { Normalizer.normalize(it, Normalizer.Form.NFC) }

    /** The first letter of every word a capital, the rest lower case: việt nam -> Việt Nam. */
    fun title(s: String): String {
        val b = StringBuilder(s.length)
        var start = true
        for (ch in s) {
            if (ch.isWhitespace()) { b.append(ch); start = true; continue }
            b.append(if (start) ch.uppercaseChar() else ch.lowercaseChar())
            if (ch.isLetterOrDigit()) start = false
        }
        return b.toString()
    }

    /** Up to three results for the strip, best first, none equal to the selected text. The accent-free one leads when the
     *  text has accents; the cases follow the way a case button cycles: lower goes to Title, then UPPER; UPPER goes to
     *  lower, then Title; anything else (a sentence start, mixed) to Title, then UPPER, then lower. Nothing for text without letters. */
    fun options(s: String): List<String> {
        if (s.none { it.isLetter() }) return emptyList()
        val up = s.uppercase(); val low = s.lowercase(); val title = title(s)
        val cases = when {
            s == up -> listOf(low, title)
            s == low -> listOf(title, up)
            else -> listOf(title, up, low)
        }
        return (listOf(removeAccents(s)) + cases).filter { it != s }.distinct().take(3)
    }
}
