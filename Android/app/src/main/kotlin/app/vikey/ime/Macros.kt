package app.vikey.ime

import android.content.ClipboardManager
import android.content.Context
import java.text.DateFormat
import java.util.Date

/** Variables in a shortcut's text: {date}, {time} (in the language TKey speaks) and {clip} (what was just copied).
 *  They are filled in when the shortcut is typed, never stored. A password manager's copy (marked sensitive) gives nothing. */
object Macros {
    fun has(s: String) = s.contains('{') && s.contains('}')

    /** vietnamese: the keyboard is typing Vietnamese, so the date and time read the Vietnamese way (23/12/2026, 16:26)
     *  whatever language the app's own screens are in; otherwise they follow the language TKey speaks. */
    fun expand(c: Context, s: String, vietnamese: Boolean = false): String {
        if (!has(s)) return s
        val loc = if (vietnamese) java.util.Locale("vi", "VN") else UiLocale.locales(c).get(0)
        val now = Date()
        var r = s
        if (r.contains("{date}")) r = r.replace("{date}", DateFormat.getDateInstance(DateFormat.SHORT, loc).format(now))
        if (r.contains("{time}")) r = r.replace("{time}", DateFormat.getTimeInstance(DateFormat.SHORT, loc).format(now))
        if (r.contains("{clip}")) r = r.replace("{clip}", clip(c))
        return r
    }

    private fun clip(c: Context): String {
        val cm = c.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager ?: return ""
        val d = cm.primaryClip ?: return ""
        if (d.itemCount == 0) return ""
        if (d.description?.extras?.getBoolean("android.content.extra.IS_SENSITIVE", false) == true) return ""
        return d.getItemAt(0).coerceToText(c)?.toString().orEmpty()
    }
}
