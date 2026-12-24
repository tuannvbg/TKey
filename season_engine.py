IME = "Android/app/src/main/kotlin/app/vikey/ime"

open(f"{IME}/LunarCalendar.kt", "w", encoding="utf-8").write(r'''package app.vikey.ime

import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.PI

/** Vietnamese lunar calendar (Ho Ngoc Duc's algorithm, GMT+7). Solar <-> lunar date. */
object LunarCalendar {
    private const val TZ = 7.0
    private val dr = PI / 180.0

    fun jdFromDate(dd: Int, mm: Int, yy: Int): Int {
        val a = (14 - mm) / 12
        val y = yy + 4800 - a
        val m = mm + 12 * a - 3
        var jd = dd + (153 * m + 2) / 5 + 365 * y + y / 4 - y / 100 + y / 400 - 32045
        if (jd < 2299161) jd = dd + (153 * m + 2) / 5 + 365 * y + y / 4 - 32083
        return jd
    }

    private fun newMoon(k: Int): Double {
        val T = k / 1236.85
        val T2 = T * T; val T3 = T2 * T
        var jd1 = 2415020.75933 + 29.53058868 * k + 0.0001178 * T2 - 0.000000155 * T3
        jd1 += 0.00033 * sin((166.56 + 132.87 * T - 0.009173 * T2) * dr)
        val M = 359.2242 + 29.10535608 * k - 0.0000333 * T2 - 0.00000347 * T3
        val mpr = 306.0253 + 385.81691806 * k + 0.0107306 * T2 + 0.00001236 * T3
        val f = 21.2964 + 390.67050646 * k - 0.0016528 * T2 - 0.00000239 * T3
        var c1 = (0.1734 - 0.000393 * T) * sin(M * dr) + 0.0021 * sin(2 * dr * M)
        c1 -= 0.4068 * sin(mpr * dr) + 0.0161 * sin(dr * 2 * mpr)
        c1 -= 0.0004 * sin(dr * 3 * mpr)
        c1 += 0.0104 * sin(dr * 2 * f) - 0.0051 * sin(dr * (M + mpr))
        c1 -= 0.0074 * sin(dr * (M - mpr)) + 0.0004 * sin(dr * (2 * f + M))
        c1 -= 0.0004 * sin(dr * (2 * f - M)) - 0.0006 * sin(dr * (2 * f + mpr))
        c1 += 0.0010 * sin(dr * (2 * f - mpr)) + 0.0005 * sin(dr * (2 * mpr + M))
        val deltat = if (T < -11) 0.001 + 0.000839 * T + 0.0002261 * T2 - 0.00000845 * T3 - 0.000000081 * T * T3
        else -0.000278 + 0.000265 * T + 0.000262 * T2
        return jd1 + c1 - deltat
    }

    private fun sunLongitude(jdn: Double): Double {
        val T = (jdn - 2451545.0) / 36525
        val T2 = T * T
        val m = 357.52910 + 35999.05030 * T - 0.0001559 * T2 - 0.00000048 * T * T2
        val l0 = 280.46645 + 36000.76983 * T + 0.0003032 * T2
        var dl = (1.914600 - 0.004817 * T - 0.000014 * T2) * sin(dr * m)
        dl += (0.019993 - 0.000101 * T) * sin(dr * 2 * m) + 0.000290 * sin(dr * 3 * m)
        var l = l0 + dl
        l *= dr
        l -= PI * 2 * floor(l / (PI * 2))
        return l
    }

    private fun getNewMoonDay(k: Int): Int = floor(newMoon(k) + 0.5 + TZ / 24).toInt()
    private fun getSunLongitude(dayNumber: Int): Int = floor(sunLongitude(dayNumber - 0.5 - TZ / 24) / PI * 6).toInt()

    private fun getLunarMonth11(yy: Int): Int {
        val off = jdFromDate(31, 12, yy) - 2415021
        val k = floor(off / 29.530588853).toInt()
        var nm = getNewMoonDay(k)
        val sunLong = getSunLongitude(nm)
        if (sunLong >= 9) nm = getNewMoonDay(k - 1)
        return nm
    }

    private fun getLeapMonthOffset(a11: Int): Int {
        val k = floor((a11 - 2415021.076998695) / 29.530588853 + 0.5).toInt()
        var last = 0
        var i = 1
        var arc = getSunLongitude(getNewMoonDay(k + i))
        do {
            last = arc; i++
            arc = getSunLongitude(getNewMoonDay(k + i))
        } while (arc != last && i < 14)
        return i - 1
    }

    /** Returns [day, month, year, leap] of the lunar date for a solar date. */
    fun convertSolar2Lunar(dd: Int, mm: Int, yy: Int): IntArray {
        val dayNumber = jdFromDate(dd, mm, yy)
        val k = floor((dayNumber - 2415021.076998695) / 29.530588853).toInt()
        var monthStart = getNewMoonDay(k + 1)
        if (monthStart > dayNumber) monthStart = getNewMoonDay(k)
        var a11 = getLunarMonth11(yy)
        var b11 = a11
        var lunarYear: Int
        if (a11 >= monthStart) { lunarYear = yy; a11 = getLunarMonth11(yy - 1) }
        else { lunarYear = yy + 1; b11 = getLunarMonth11(yy + 1) }
        val lunarDay = dayNumber - monthStart + 1
        val diff = (monthStart - a11) / 29
        var lunarLeap = 0
        var lunarMonth = diff + 11
        if (b11 - a11 > 365) {
            val leap = getLeapMonthOffset(a11)
            if (diff >= leap) { lunarMonth = diff + 10; if (diff == leap) lunarLeap = 1 }
        }
        if (lunarMonth > 12) lunarMonth -= 12
        if (lunarMonth >= 11 && diff < 4) lunarYear -= 1
        return intArrayOf(lunarDay, lunarMonth, lunarYear, lunarLeap)
    }
}
''')
print("[UP] LunarCalendar.kt")

open(f"{IME}/SeasonalEffect.kt", "w", encoding="utf-8").write(r'''package app.vikey.ime

import android.content.SharedPreferences
import java.util.Calendar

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
''')
print("[UP] SeasonalEffect.kt")

sp = f"{IME}/Settings.kt"
s = open(sp, encoding="utf-8").read()
if "VISUALIZER_SEASON" not in s:
    s = s.replace('    const val VISUALIZER_SNOW = "VisualizerSnow"   // Christmas snow overlay',
        '    const val VISUALIZER_SNOW = "VisualizerSnow"   // Christmas snow overlay\n'
        '    const val VISUALIZER_SEASON = "VisualizerSeason" // 0 auto, 1 off, 2 snow, 3 confetti, 4 fireworks, 5 blossom', 1)
    open(sp, "w", encoding="utf-8").write(s)
    print("[UP] Settings.kt: +VISUALIZER_SEASON")

vp = f"{IME}/VikeyIME.kt"
s = open(vp, encoding="utf-8").read()
s = s.replace("        v.snow = p.getBoolean(Settings.VISUALIZER_SNOW, false)",
"""        val manual = p.getInt(Settings.VISUALIZER_SEASON, 0)
        v.season = when {
            manual == 0 -> {
                val key = SeasonalEffect.activeKey(java.util.Calendar.getInstance())
                if (key != null && !SeasonalEffect.dismissedToday(p, key)) SeasonalEffect.seasonFor(key) else VisualizerView.Season.NONE
            }
            manual in 1..5 -> VisualizerView.Season.values()[manual - 1]
            else -> VisualizerView.Season.NONE
        }""", 1)
s = s.replace("key == Settings.VISUALIZER_THEME || key == Settings.VISUALIZER_SNOW",
              "key == Settings.VISUALIZER_THEME || key == Settings.VISUALIZER_SNOW || key == Settings.VISUALIZER_SEASON", 1)
open(vp, "w", encoding="utf-8").write(s)
print("[UP] VikeyIME.kt: season auto logic")

mp = "Android/app/src/main/kotlin/app/vikey/ui/MainScreen.kt"
s = open(mp, encoding="utf-8").read()
if "import app.vikey.ime.SeasonalEffect" not in s:
    s = s.replace("\n", "\nimport app.vikey.ime.SeasonalEffect\n", 1)
    open(mp, "w", encoding="utf-8").write(s)
    print("[UP] MainScreen.kt: import SeasonalEffect")
