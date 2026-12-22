package app.vikey.ime

import app.vikey.R

/** A colour theme for the keyboard. [dark] picks the ink (white on a dark theme, black on a light one). Colours are ARGB ints. */
class KeyboardTheme(val id: String, val name: Int, val dark: Boolean, val background: Int, val key: Int, val pressed: Int, val raised: Int)

/** The themes the keyboard offers. "auto" is not in the list: it follows the system's light or dark mode with the stock colours. */
object KeyboardThemes {
    const val AUTO = "auto"

    val light = KeyboardTheme("light", R.string.theme_light, false, 0xFFD9DDE9.toInt(), 0xFFFDFFFF.toInt(), 0xFFEEF0F5.toInt(), 0xFFFFFFFF.toInt())
    val dark = KeyboardTheme("dark", R.string.theme_dark, true, 0xFF17181F.toInt(), 0xFF3D3E44.toInt(), 0xFF616267.toInt(), 0xFF6B6B6B.toInt())

    val all = listOf(
        light,
        dark,
        KeyboardTheme("black", R.string.theme_black, true, 0xFF000000.toInt(), 0xFF262628.toInt(), 0xFF48484C.toInt(), 0xFF5A5A5E.toInt()),
        KeyboardTheme("blue", R.string.theme_blue, false, 0xFFC8DEFA.toInt(), 0xFFFAFCFF.toInt(), 0xFFE0ECFC.toInt(), 0xFFFFFFFF.toInt()),
        KeyboardTheme("green", R.string.theme_green, false, 0xFFCDEBD7.toInt(), 0xFFFAFFFC.toInt(), 0xFFE2F4E8.toInt(), 0xFFFFFFFF.toInt()),
        KeyboardTheme("pink", R.string.theme_pink, false, 0xFFFAD6E2.toInt(), 0xFFFFFBFC.toInt(), 0xFFFAE6EE.toInt(), 0xFFFFFFFF.toInt()),
        KeyboardTheme("purple", R.string.theme_purple, false, 0xFFE0D6F8.toInt(), 0xFFFCFBFF.toInt(), 0xFFEDE7FB.toInt(), 0xFFFFFFFF.toInt()),
        KeyboardTheme("midnight", R.string.theme_midnight, true, 0xFF101830.toInt(), 0xFF28365C.toInt(), 0xFF425486.toInt(), 0xFF506296.toInt()),
        KeyboardTheme("forest", R.string.theme_forest, true, 0xFF0E2018.toInt(), 0xFF244032.toInt(), 0xFF3C624E.toInt(), 0xFF4C745E.toInt()),
        KeyboardTheme("plum", R.string.theme_plum, true, 0xFF1C1230.toInt(), 0xFF3A2A5C.toInt(), 0xFF584486.toInt(), 0xFF685496.toInt()),
    )

    /** The theme saved under [id], or null for "auto" (and for an id this version does not know). */
    fun byId(id: String?): KeyboardTheme? = all.firstOrNull { it.id == id }
}
