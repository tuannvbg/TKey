package app.vikey.ime

import android.content.SharedPreferences
import java.util.Calendar
import app.vikey.R

/** Detects the holiday of a given day (solar and lunar) and which effect it turns on. */
object SeasonalEffect {
    private const val DISMISS = "SeasonDismissed"

    fun activeKey(c: Calendar): String? {
        val m = c.get(Calendar.MONTH); val d = c.get(Calendar.DAY_OF_MONTH); val y = c.get(Calendar.YEAR)
        if (m == 11 && d in 20..26) return "christmas"
        if ((m == 11 && d == 31) || (m == 0 && d == 1)) return "newyear"
        if (m == 1 && d == 14) return "valentine"
        if (m == 8 && d == 2) return "nationalday"
        if (m == 2) return "spring"
        val lunar = LunarCalendar.convertSolar2Lunar(d, m + 1, y)
        val ld = lunar[0]; val lm = lunar[1]
        if (lm == 1 && ld in 1..3) return "tet"
        if (lm == 8 && ld == 15) return "midautumn"
        return null
    }

    fun seasonFor(key: String?): VisualizerView.Season = when (key) {
        "christmas" -> VisualizerView.Season.SNOW
        "newyear", "tet", "nationalday" -> VisualizerView.Season.FIREWORKS
        "valentine", "midautumn", "spring" -> VisualizerView.Season.BLOSSOM
        else -> VisualizerView.Season.NONE
    }

    fun nameResForKey(key: String): Int = when (key) {
        "christmas" -> R.string.holiday_christmas
        "newyear" -> R.string.holiday_newyear
        "tet" -> R.string.holiday_tet
        "midautumn" -> R.string.holiday_midautumn
        "nationalday" -> R.string.holiday_nationalday
        "valentine" -> R.string.holiday_valentine
        "spring" -> R.string.holiday_spring
        else -> R.string.holiday_christmas
    }

    private fun todayId(c: Calendar = Calendar.getInstance()): Int =
        c.get(Calendar.YEAR) * 1000 + c.get(Calendar.DAY_OF_YEAR)

    fun dismissedToday(prefs: SharedPreferences, key: String): Boolean {
        val v = prefs.getString(DISMISS, "") ?: ""
        return v == "$key:${todayId()}"
    }

    fun dismissToday(prefs: SharedPreferences, key: String) {
        prefs.edit().putString(DISMISS, "$key:${todayId()}").apply()
    }
}
