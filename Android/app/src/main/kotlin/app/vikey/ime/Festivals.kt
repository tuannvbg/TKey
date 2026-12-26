package app.vikey.ime

import android.content.Context
import android.content.SharedPreferences
import java.util.Calendar

/** One festival of the year: when it is (solar month 0-11 and day, or the lunar date), the effect it turns on and its look. */
class Festival(
    val id: String,
    val season: VisualizerView.Season,
    val tone: Int = 0,          // 1: gold, red and white sparks
    val shapeTheme: Int = 0,    // 1: Tet shapes (apricot and peach blossom, the zodiac)
    val showYear: Boolean = false,
    val wishes: Boolean = false,
    val shapesOK: Boolean = false,   // heart, star and flower fireworks may be used (festive days only; never a solemn day)
    val legacy: Boolean = false,   // its name and greeting come from the older tables (SeasonalEffect)
    val matches: (month: Int, day: Int, lunar: IntArray) -> Boolean,
)

/** The festivals the keyboard knows. To add one: a line in [all], its greeting in [GREET] (15 languages). The first one that
 *  matches today (and is turned on in the festival screen) wins, so a specific day goes before a whole month. */
object Festivals {
    const val PREFIX = "Fest_"
    const val STATUS_PREFIX = "FestStatus_"   // per festival: does the typing-style line show on that festive day (on by default)
    private var off: Set<String> = emptySet()

    val all: List<Festival> = listOf(
        Festival("army", VisualizerView.Season.FIREWORKS_TKEY, tone = 1) { m, d, _ -> m == 11 && d == 22 },
        Festival("christmas", VisualizerView.Season.SNOW, wishes = true, legacy = true) { m, d, _ -> m == 11 && d in 20..26 },
        Festival("newyear", VisualizerView.Season.FIREWORKS_TKEY, tone = 1, showYear = true, wishes = true, shapesOK = true, legacy = true) { m, d, _ -> (m == 11 && d >= 29) || (m == 0 && d <= 2) },
        Festival("tet", VisualizerView.Season.FIREWORKS_TKEY, tone = 1, shapeTheme = 1, showYear = true, wishes = true, shapesOK = true, legacy = true) { _, _, l -> (l[1] == 1 && l[0] in 1..3) || (l[1] == 12 && l[0] >= 29) },
        Festival("valentine", VisualizerView.Season.FIREWORKS_SHAPES, shapesOK = true, legacy = true) { m, d, _ -> m == 1 && d == 14 },
        Festival("womens_day", VisualizerView.Season.FIREWORKS_SHAPES, shapesOK = true) { m, d, _ -> m == 2 && d == 8 },
        Festival("hungking", VisualizerView.Season.FIREWORKS_TKEY, tone = 1) { _, _, l -> l[1] == 3 && l[0] == 10 },
        Festival("liberation", VisualizerView.Season.FIREWORKS_TKEY, tone = 1) { m, d, _ -> m == 3 && d == 30 },
        Festival("labour", VisualizerView.Season.CONFETTI) { m, d, _ -> m == 4 && d == 1 },
        Festival("children", VisualizerView.Season.CONFETTI) { m, d, _ -> m == 5 && d == 1 },
        Festival("vuvan", VisualizerView.Season.BLOSSOM) { _, _, l -> l[1] == 7 && l[0] == 15 },
        Festival("martyrs", VisualizerView.Season.BLOSSOM) { m, d, _ -> m == 6 && d == 27 },
        Festival("nationalday", VisualizerView.Season.FIREWORKS_TKEY, tone = 1, legacy = true) { m, d, _ -> m == 8 && d == 2 },
        Festival("midautumn", VisualizerView.Season.BLOSSOM, legacy = true) { _, _, l -> l[1] == 8 && l[0] == 15 },
        Festival("vnwomen", VisualizerView.Season.BLOSSOM) { m, d, _ -> m == 9 && d == 20 },
        Festival("teachers", VisualizerView.Season.BLOSSOM) { m, d, _ -> m == 10 && d == 20 },
        Festival("culture", VisualizerView.Season.BLOSSOM) { m, d, _ -> m == 10 && d == 24 },
        Festival("spring", VisualizerView.Season.BLOSSOM, legacy = true) { m, _, _ -> m == 2 },
    )

    fun byId(id: String?): Festival? = all.firstOrNull { it.id == id }

    fun refresh(p: SharedPreferences) { off = all.filter { !p.getBoolean(PREFIX + it.id, true) }.map { it.id }.toSet() }
    fun isOn(p: SharedPreferences, id: String): Boolean = p.getBoolean(PREFIX + id, true)
    fun statusOn(p: SharedPreferences, id: String): Boolean = p.getBoolean(STATUS_PREFIX + id, true)
    fun setStatusOn(p: SharedPreferences, id: String, on: Boolean) { p.edit().putBoolean(STATUS_PREFIX + id, on).apply() }
    fun setOn(p: SharedPreferences, id: String, on: Boolean) {
        p.edit().putBoolean(PREFIX + id, on).apply()
        off = if (on) off - id else off + id
    }

    /** The festival of the day (solar and lunar), or null. */
    fun active(c: Calendar): String? {
        val m = c.get(Calendar.MONTH); val d = c.get(Calendar.DAY_OF_MONTH); val y = c.get(Calendar.YEAR)
        val lunar = LunarCalendar.convertSolar2Lunar(d, m + 1, y)
        for (f in all) if (f.id !in off && f.matches(m, d, lunar)) return f.id
        return null
    }

    /** The greeting of a festival that is not in the older tables (null for the others). */
    fun greeting(id: String, lang: String): String? {
        val m = GREET[id] ?: return null
        return m[lang] ?: m["en"]
    }

    /** The festival's name for lists and the settings banner, in the interface language. */
    fun title(c: Context, id: String): String {
        val f = byId(id)
        if (f == null || f.legacy) return c.getString(SeasonalEffect.nameResForKey(id))
        return greeting(id, UiLocale.language(c)) ?: id
    }

    private val GREET: Map<String, Map<String, String>> = mapOf(
        "army" to mapOf(
            "en" to "Vietnam People’s Army Day",
            "vi" to "Mừng ngày Quân đội nhân dân Việt Nam 22/12",
            "be" to "Дзень Народнай арміі В’етнама",
            "cs" to "Den Vietnamské lidové armády",
            "de" to "Tag der Vietnamesischen Volksarmee",
            "fr" to "Journée de l’Armée populaire du Vietnam",
            "hi" to "वियतनाम जन सेना दिवस",
            "ja" to "ベトナム人民軍創設記念日",
            "km" to "ទិវាកងទ័ពប្រជាជនវៀតណាម",
            "ko" to "베트남 인민군의 날",
            "lo" to "ວັນກອງທັບປະຊາຊົນຫວຽດນາມ",
            "ru" to "День Вьетнамской народной армии",
            "ta" to "வியட்நாம் மக்கள் இராணுவ தினம்",
            "uk" to "День Народної армії В’єтнаму",
            "zh" to "越南人民军建军节",
        ),
        "martyrs" to mapOf(
            "en" to "War Invalids and Martyrs’ Day",
            "vi" to "Ngày Thương binh Liệt sĩ 27/7",
            "be" to "Дзень інвалідаў вайны і загінулых герояў",
            "cs" to "Den vzpomínky na padlé a raněné hrdiny",
            "de" to "Gedenktag für Kriegsinvaliden und Gefallene",
            "fr" to "Journée des invalides de guerre et des martyrs",
            "hi" to "युद्ध-घायल और शहीद दिवस",
            "ja" to "傷病兵・戦没者追悼の日",
            "km" to "ទិវាយុទ្ធជនពិការ និងវីរជនពលីជីវិត",
            "ko" to "상이군인·열사의 날",
            "lo" to "ວັນທະຫານບາດເຈັບ ແລະ ວີລະຊົນ",
            "ru" to "День инвалидов войны и павших героев",
            "ta" to "போர் ஊனமுற்றோர் மற்றும் தியாகிகள் தினம்",
            "uk" to "День інвалідів війни та полеглих героїв",
            "zh" to "荣军烈士纪念日",
        ),
        "culture" to mapOf(
            "en" to "Vietnamese Culture Day",
            "vi" to "Chúc mừng ngày Văn hóa Việt Nam 24/11",
            "be" to "Дзень в’етнамскай культуры",
            "cs" to "Den vietnamské kultury",
            "de" to "Tag der vietnamesischen Kultur",
            "fr" to "Journée de la culture vietnamienne",
            "hi" to "वियतनामी संस्कृति दिवस",
            "ja" to "ベトナム文化の日",
            "km" to "ទិវាវប្បធម៌វៀតណាម",
            "ko" to "베트남 문화의 날",
            "lo" to "ວັນວັດທະນະທຳຫວຽດນາມ",
            "ru" to "День вьетнамской культуры",
            "ta" to "வியட்நாம் கலாச்சார தினம்",
            "uk" to "День в’єтнамської культури",
            "zh" to "越南文化日",
        ),
        "womens_day" to mapOf(
            "en" to "Happy International Women’s Day",
            "vi" to "Chúc mừng ngày Quốc tế Phụ nữ 8/3",
            "be" to "Са Днём жанчын 8 сакавіка",
            "cs" to "Mezinárodní den žen",
            "de" to "Alles Gute zum Weltfrauentag",
            "fr" to "Bonne Journée internationale des femmes",
            "hi" to "अंतरराष्ट्रीय महिला दिवस की शुभकामनाएं",
            "ja" to "国際女性デーおめでとう",
            "km" to "សូមជូនពរទិវាអន្តរជាតិនារី",
            "ko" to "세계 여성의 날을 축하합니다",
            "lo" to "ສຸກສັນວັນແມ່ຍິງສາກົນ",
            "ru" to "С Международным женским днём",
            "ta" to "சர்வதேச மகளிர் தின வாழ்த்துகள்",
            "uk" to "З Міжнародним жіночим днем",
            "zh" to "国际妇女节快乐",
        ),
        "hungking" to mapOf(
            "en" to "Hung Kings’ Commemoration Day",
            "vi" to "Giỗ Tổ Hùng Vương 10/3",
            "be" to "Дзень памяці каралёў Хунг",
            "cs" to "Den památky králů Hùng",
            "de" to "Gedenktag der Hùng-Könige",
            "fr" to "Commémoration des rois Hùng",
            "hi" to "हुंग राजाओं का स्मृति दिवस",
            "ja" to "フン王の命日",
            "km" to "ទិវារំលឹកស្តេចហ៊ុង",
            "ko" to "훙 왕 기일",
            "lo" to "ວັນລະນຶກກະສັດຮຸ່ງ",
            "ru" to "День памяти королей Хунг",
            "ta" to "ஹுங் மன்னர்கள் நினைவு நாள்",
            "uk" to "День пам’яті королів Хунг",
            "zh" to "雄王祭祖日",
        ),
        "liberation" to mapOf(
            "en" to "Happy Reunification Day (30/4)",
            "vi" to "Mừng ngày Giải phóng miền Nam 30/4",
            "be" to "Са Днём уз’яднання В’етнама (30.4)",
            "cs" to "Den znovusjednocení Vietnamu (30. 4.)",
            "de" to "Tag der Wiedervereinigung Vietnams (30.4.)",
            "fr" to "Jour de la réunification du Vietnam (30/4)",
            "hi" to "वियतनाम एकीकरण दिवस (30/4) की शुभकामनाएं",
            "ja" to "ベトナム統一記念日おめでとう（4/30）",
            "km" to "ទិវាបង្រួបបង្រួមវៀតណាម (៣០/៤)",
            "ko" to "베트남 통일 기념일을 축하합니다 (4/30)",
            "lo" to "ສຸກສັນວັນລວມຊາດຫວຽດນາມ (30/4)",
            "ru" to "С Днём воссоединения Вьетнама (30.4)",
            "ta" to "வியட்நாம் ஒருங்கிணைப்பு நாள் வாழ்த்துகள் (30/4)",
            "uk" to "З Днем возз’єднання В’єтнаму (30.4)",
            "zh" to "南方解放统一日快乐（4月30日）",
        ),
        "labour" to mapOf(
            "en" to "Happy International Workers’ Day",
            "vi" to "Chúc mừng ngày Quốc tế Lao động 1/5",
            "be" to "Са Днём працы",
            "cs" to "Svátek práce",
            "de" to "Alles Gute zum Tag der Arbeit",
            "fr" to "Bonne fête du Travail",
            "hi" to "अंतरराष्ट्रीय श्रमिक दिवस की शुभकामनाएं",
            "ja" to "メーデーおめでとう",
            "km" to "សូមជូនពរទិវាពលកម្មអន្តរជាតិ",
            "ko" to "노동절을 축하합니다",
            "lo" to "ສຸກສັນວັນກຳມະກອນສາກົນ",
            "ru" to "С Первомаем",
            "ta" to "தொழிலாளர் தின வாழ்த்துகள்",
            "uk" to "З Днем праці",
            "zh" to "劳动节快乐",
        ),
        "children" to mapOf(
            "en" to "Happy Children’s Day",
            "vi" to "Chúc mừng ngày Quốc tế Thiếu nhi 1/6",
            "be" to "Са Днём абароны дзяцей",
            "cs" to "Mezinárodní den dětí",
            "de" to "Alles Gute zum Kindertag",
            "fr" to "Bonne fête des enfants",
            "hi" to "बाल दिवस की शुभकामनाएं",
            "ja" to "子どもの日おめでとう",
            "km" to "សូមជូនពរទិវាកុមារ",
            "ko" to "어린이날을 축하합니다",
            "lo" to "ສຸກສັນວັນເດັກນ້ອຍ",
            "ru" to "С Днём защиты детей",
            "ta" to "குழந்தைகள் தின வாழ்த்துகள்",
            "uk" to "З Днем захисту дітей",
            "zh" to "儿童节快乐",
        ),
        "vuvan" to mapOf(
            "en" to "Vu Lan: honoring parents",
            "vi" to "Vu Lan báo hiếu, rằm tháng 7",
            "be" to "Ву Лан: шанаванне бацькоў",
            "cs" to "Vu Lan: úcta k rodičům",
            "de" to "Vu Lan: Ehrung der Eltern",
            "fr" to "Vu Lan : honorer ses parents",
            "hi" to "वू लान: माता-पिता का सम्मान",
            "ja" to "ヴーラン：親への感謝",
            "km" to "វូឡាន៖ គោរពមាតាបិតា",
            "ko" to "부란절: 부모님께 감사",
            "lo" to "ວູລານ: ຄາລະວະພໍ່ແມ່",
            "ru" to "Ву Лан: почитание родителей",
            "ta" to "வூ லான்: பெற்றோரை மதித்தல்",
            "uk" to "Ву Лан: шанування батьків",
            "zh" to "盂兰节：感恩父母",
        ),
        "vnwomen" to mapOf(
            "en" to "Happy Vietnamese Women’s Day",
            "vi" to "Chúc mừng ngày Phụ nữ Việt Nam 20/10",
            "be" to "Са Днём в’етнамскіх жанчын",
            "cs" to "Den vietnamských žen",
            "de" to "Tag der vietnamesischen Frauen",
            "fr" to "Journée des femmes vietnamiennes",
            "hi" to "वियतनामी महिला दिवस की शुभकामनाएं",
            "ja" to "ベトナム女性の日おめでとう",
            "km" to "សូមជូនពរទិវានារីវៀតណាម",
            "ko" to "베트남 여성의 날을 축하합니다",
            "lo" to "ສຸກສັນວັນແມ່ຍິງຫວຽດນາມ",
            "ru" to "С Днём вьетнамских женщин",
            "ta" to "வியட்நாம் மகளிர் தின வாழ்த்துகள்",
            "uk" to "З Днем в’єтнамських жінок",
            "zh" to "越南妇女节快乐",
        ),
        "teachers" to mapOf(
            "en" to "Happy Vietnamese Teachers’ Day",
            "vi" to "Chúc mừng ngày Nhà giáo Việt Nam 20/11",
            "be" to "Са Днём в’етнамскіх настаўнікаў",
            "cs" to "Den vietnamských učitelů",
            "de" to "Tag der vietnamesischen Lehrer",
            "fr" to "Journée des enseignants vietnamiens",
            "hi" to "वियतनामी शिक्षक दिवस की शुभकामनाएं",
            "ja" to "ベトナム教師の日おめでとう",
            "km" to "សូមជូនពរទិវាគ្រូបង្រៀនវៀតណាម",
            "ko" to "베트남 스승의 날을 축하합니다",
            "lo" to "ສຸກສັນວັນຄູອາຈານຫວຽດນາມ",
            "ru" to "С Днём вьетнамских учителей",
            "ta" to "வியட்நாம் ஆசிரியர் தின வாழ்த்துகள்",
            "uk" to "З Днем в’єтнамських учителів",
            "zh" to "越南教师节快乐",
        ),
    )
}
