package app.vikey.ime

/** The developer key row (Settings.DEV_BAR): Esc, Tab, Ctrl, the arrows and three symbols, above the keys. The special
 *  keys are one-character private-use tokens inside a KeyKind.Char, so no `when` over KeyKind has to change. */
object DevKeys {
    const val ESC = "\uE001"
    const val TAB = "\uE002"
    const val CTRL = "\uE003"
    const val LEFT = "\uE004"
    const val UP = "\uE005"
    const val DOWN = "\uE006"
    const val RIGHT = "\uE007"

    /** The ten keys, left to right (equal widths, like the number row). */
    val row = listOf(ESC, TAB, CTRL, LEFT, UP, DOWN, RIGHT, "/", "-", "|")

    fun isDev(c: String) = c.length == 1 && c[0] in '\uE001'..'\uE007'

    /** What the key shows; null for an ordinary character. */
    fun label(c: String): String? = when (c) {
        ESC -> "Esc"
        TAB -> "Tab"
        CTRL -> "Ctrl"
        LEFT -> "\u2190"
        UP -> "\u2191"
        DOWN -> "\u2193"
        RIGHT -> "\u2192"
        else -> null
    }

    /** Text size (sp): words small so they fit a tenth of the width, arrows larger. */
    fun size(c: String): Float = if (c == LEFT || c == UP || c == DOWN || c == RIGHT) 19f else 13f
}
