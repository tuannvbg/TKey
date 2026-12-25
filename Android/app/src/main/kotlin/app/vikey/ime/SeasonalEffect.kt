package app.vikey.ime

import android.content.SharedPreferences
import java.util.Calendar
import app.vikey.R

/** Detects the holiday of a given day (solar and lunar), which effect it turns on, the year to show in sparks and the
 *  greeting in the interface language (15 languages). */
object SeasonalEffect {
    private const val DISMISS = "SeasonDismissed"

    fun activeKey(c: Calendar): String? {
        val m = c.get(Calendar.MONTH); val d = c.get(Calendar.DAY_OF_MONTH); val y = c.get(Calendar.YEAR)
        if (m == 11 && d in 20..26) return "christmas"
        if ((m == 11 && d >= 29) || (m == 0 && d <= 2)) return "newyear"
        if (m == 1 && d == 14) return "valentine"
        if (m == 8 && d == 2) return "nationalday"
        if (m == 2) return "spring"
        val lunar = LunarCalendar.convertSolar2Lunar(d, m + 1, y)
        val ld = lunar[0]; val lm = lunar[1]
        if (lm == 1 && ld in 1..3) return "tet"
        if (lm == 12 && ld >= 29) return "tet"
        if (lm == 8 && ld == 15) return "midautumn"
        return null
    }

    fun seasonFor(key: String?): VisualizerView.Season = when (key) {
        "christmas" -> VisualizerView.Season.SNOW
        "newyear", "tet", "nationalday" -> VisualizerView.Season.FIREWORKS_TKEY
        "valentine", "midautumn", "spring" -> VisualizerView.Season.BLOSSOM
        else -> VisualizerView.Season.NONE
    }

    /** The year shown in sparks: the coming solar year for the new year, the lunar new year's year for Tet. */
    fun yearText(key: String, c: Calendar): String? = when (key) {
        "newyear" -> (if (c.get(Calendar.MONTH) == 11) c.get(Calendar.YEAR) + 1 else c.get(Calendar.YEAR)).toString()
        "tet" -> {
            val l = LunarCalendar.convertSolar2Lunar(c.get(Calendar.DAY_OF_MONTH), c.get(Calendar.MONTH) + 1, c.get(Calendar.YEAR))
            (if (l[1] == 12) l[2] + 1 else l[2]).toString()
        }
        else -> null
    }

    /** The greeting of the holiday in the language (a language code such as "vi"); English when there is none. */
    fun greeting(key: String, lang: String): String? {
        val m = GREETINGS[key] ?: return null
        return m[lang] ?: m["en"]
    }

    /** True when this phone's fonts have the letters of the text (so the greeting will not show as boxes). */
    fun canDraw(text: String): Boolean {
        val p = android.graphics.Paint()
        var i = 0
        while (i < text.length) {
            val cp = text.codePointAt(i); i += Character.charCount(cp)
            if (!Character.isLetter(cp)) continue
            if (!p.hasGlyph(String(Character.toChars(cp)))) return false
        }
        return true
    }

    /** The greeting in the language when the phone can draw it, else the English one. */
    fun greetingDrawable(key: String, lang: String): String? {
        val g = greeting(key, lang) ?: return null
        return if (canDraw(g)) g else greeting(key, "en")
    }

    private val WISHES: Map<String, List<String>> = mapOf(
        "vi" to listOf("Sức khỏe", "Bình an", "Thành công", "Thịnh vượng", "Hạnh phúc"),
        "en" to listOf("Health", "Peace", "Success", "Prosperity", "Happiness"),
        "be" to listOf("Здароўе", "Спакой", "Поспех", "Росквіт", "Шчасце"),
        "cs" to listOf("Zdraví", "Pokoj", "Úspěch", "Prosperita", "Štěstí"),
        "de" to listOf("Gesundheit", "Frieden", "Erfolg", "Wohlstand", "Glück"),
        "fr" to listOf("Santé", "Paix", "Succès", "Prospérité", "Bonheur"),
        "hi" to listOf("स्वास्थ्य", "शांति", "सफलता", "समृद्धि", "खुशी"),
        "ja" to listOf("健康", "平和", "成功", "繁栄", "幸せ"),
        "km" to listOf("សុខភាព", "សន្តិភាព", "ជោគជ័យ", "ភាពរុងរឿង", "សុភមង្គល"),
        "ko" to listOf("건강", "평화", "성공", "번영", "행복"),
        "lo" to listOf("ສຸຂະພາບ", "ສັນຕິພາບ", "ຄວາມສຳເລັດ", "ຄວາມຈະເລີນຮຸ່ງເຮືອງ", "ຄວາມສຸກ"),
        "ru" to listOf("Здоровье", "Мир", "Успех", "Процветание", "Счастье"),
        "ta" to listOf("ஆரோக்கியம்", "அமைதி", "வெற்றி", "செழிப்பு", "மகிழ்ச்சி"),
        "uk" to listOf("Здоров’я", "Мир", "Успіх", "Процвітання", "Щастя"),
        "zh" to listOf("健康", "平安", "成功", "繁荣", "幸福"),
    )

    /** The greeting, then wishes (health, peace, success...) in the language: the effect shows them one after another. */
    fun greetingList(key: String, lang: String): List<String>? {
        val main = greetingDrawable(key, lang) ?: return null
        val l = if (canDraw(main) && greeting(key, lang) == main) lang else "en"
        val out = ArrayList<String>()
        out.add(main)
        if (key == "newyear" || key == "tet" || key == "christmas") {
            if (key == "tet" && l == "vi") { out.add("Vạn sự như ý"); out.add("An khang thịnh vượng") }
            WISHES[l]?.let { out.addAll(it) }
        }
        return out
    }

    /** The zodiac animal of a lunar year (2027 is the goat). */
    fun zodiacEmoji(year: Int): String =
        listOf("🐀", "🐂", "🐅", "🐇", "🐉", "🐍", "🐎", "🐐", "🐒", "🐓", "🐕", "🐖")[((year - 4) % 12 + 12) % 12]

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

    private val GREETINGS: Map<String, Map<String, String>> = mapOf(
        "newyear" to mapOf(
            "vi" to "Chúc mừng năm mới",
            "en" to "Happy New Year",
            "be" to "З Новым годам",
            "cs" to "Šťastný nový rok",
            "de" to "Frohes neues Jahr",
            "fr" to "Bonne année",
            "hi" to "नया साल मुबारक",
            "ja" to "あけましておめでとう",
            "km" to "សួស្តីឆ្នាំថ្មី",
            "ko" to "새해 복 많이 받으세요",
            "lo" to "ສຸກສັນວັນປີໃໝ່",
            "ru" to "С Новым годом",
            "ta" to "புத்தாண்டு வாழ்த்துகள்",
            "uk" to "З Новим роком",
            "zh" to "新年快乐",
        ),
        "tet" to mapOf(
            "vi" to "Chúc mừng năm mới – Tết",
            "en" to "Happy Lunar New Year",
            "be" to "З Лунным Новым годам",
            "cs" to "Šťastný lunární nový rok",
            "de" to "Frohes Mondneujahr",
            "fr" to "Bonne année lunaire",
            "hi" to "चंद्र नववर्ष की शुभकामनाएं",
            "ja" to "旧正月おめでとう",
            "km" to "ជូនពរឆ្នាំថ្មី",
            "ko" to "설날 복 많이 받으세요",
            "lo" to "ສຸກສັນວັນປີໃໝ່",
            "ru" to "С Лунным Новым годом",
            "ta" to "சந்திர புத்தாண்டு வாழ்த்துகள்",
            "uk" to "З Місячним Новим роком",
            "zh" to "春节快乐",
        ),
        "christmas" to mapOf(
            "vi" to "Giáng sinh vui vẻ",
            "en" to "Merry Christmas",
            "be" to "З Калядамі",
            "cs" to "Veselé Vánoce",
            "de" to "Frohe Weihnachten",
            "fr" to "Joyeux Noël",
            "hi" to "क्रिसमस की शुभकामनाएं",
            "ja" to "メリークリスマス",
            "km" to "រីករាយបុណ្យណូអែល",
            "ko" to "메리 크리스마스",
            "lo" to "ສຸກສັນວັນຄຣິສມາດ",
            "ru" to "С Рождеством",
            "ta" to "கிறிஸ்துமஸ் வாழ்த்துகள்",
            "uk" to "З Різдвом",
            "zh" to "圣诞快乐",
        ),
        "valentine" to mapOf(
            "vi" to "Valentine ngọt ngào",
            "en" to "Happy Valentine's Day",
            "be" to "З Днём святога Валянціна",
            "cs" to "Šťastný Valentýn",
            "de" to "Alles Gute zum Valentinstag",
            "fr" to "Joyeuse Saint-Valentin",
            "hi" to "वैलेंटाइन डे की शुभकामनाएं",
            "ja" to "ハッピーバレンタイン",
            "km" to "រីករាយទិវាវ៉ាឡង់ទីន",
            "ko" to "해피 발렌타인데이",
            "lo" to "ສຸກສັນວັນວາເລັນທາຍ",
            "ru" to "С Днём святого Валентина",
            "ta" to "காதலர் தின வாழ்த்துகள்",
            "uk" to "З Днем святого Валентина",
            "zh" to "情人节快乐",
        ),
        "midautumn" to mapOf(
            "vi" to "Chúc Tết Trung thu vui vẻ",
            "en" to "Happy Mid-Autumn Festival",
            "be" to "Шчаслівага свята сярэдзіны восені",
            "cs" to "Šťastný svátek středu podzimu",
            "de" to "Frohes Mondfest",
            "fr" to "Joyeuse fête de la mi-automne",
            "hi" to "मध्य-शरद उत्सव की शुभकामनाएं",
            "ja" to "中秋節おめでとう",
            "km" to "រីករាយបុណ្យកណ្តាលរដូវស្លឹកឈើជ្រុះ",
            "ko" to "즐거운 추석 되세요",
            "lo" to "ສຸກສັນເທດສະການກາງລະດູໃບໄມ້ລົ່ນ",
            "ru" to "С праздником середины осени",
            "ta" to "நடு இலையுதிர் விழா வாழ்த்துகள்",
            "uk" to "Зі святом середини осені",
            "zh" to "中秋快乐",
        ),
        "nationalday" to mapOf(
            "vi" to "Mừng Quốc khánh 2/9",
            "en" to "Happy Vietnam National Day",
            "be" to "З Нацыянальным святам В'етнама",
            "cs" to "Státní svátek Vietnamu",
            "de" to "Nationalfeiertag Vietnams",
            "fr" to "Fête nationale du Vietnam",
            "hi" to "वियतनाम राष्ट्रीय दिवस की शुभकामनाएं",
            "ja" to "ベトナム建国記念日おめでとう",
            "km" to "រីករាយទិវាជាតិវៀតណាម",
            "ko" to "베트남 국경일을 축하합니다",
            "lo" to "ສຸກສັນວັນຊາດຫວຽດນາມ",
            "ru" to "С Национальным днём Вьетнама",
            "ta" to "வியட்நாம் தேசிய தின வாழ்த்துகள்",
            "uk" to "З Національним днем В'єтнаму",
            "zh" to "越南国庆节快乐",
        ),
        "spring" to mapOf(
            "vi" to "Xuân sang, vạn sự như ý",
            "en" to "Happy Spring",
            "be" to "Вітаем вясну",
            "cs" to "Vítejte, jaro",
            "de" to "Hallo Frühling",
            "fr" to "Bonjour le printemps",
            "hi" to "वसंत की शुभकामनाएं",
            "ja" to "ハッピースプリング",
            "km" to "សួស្តីរដូវផ្ការីក",
            "ko" to "봄이 왔어요",
            "lo" to "ສະບາຍດີລະດູໃບໄມ້ປົ່ງ",
            "ru" to "Здравствуй, весна",
            "ta" to "வசந்தகால வாழ்த்துகள்",
            "uk" to "Вітаємо весну",
            "zh" to "春意盎然",
        ),
    )
}
