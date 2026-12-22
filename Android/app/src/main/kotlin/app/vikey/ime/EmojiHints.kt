package app.vikey.ime

/** Emoji for the words where the emoji search alone picks a wrong one or none (Laban Key's answers, seen on screen), and the
 *  chat words people type most: the word as typed, lowercase → the emoji it brings up. Add a line to fix or add one. A word is looked up with its accents first, then without. */
object EmojiHints {
    private val chat = mapOf(
        "ok" to "\uD83D\uDC4C", "okay" to "\uD83D\uDC4C", "oke" to "\uD83D\uDC4C", "okie" to "\uD83D\uDC4C",
        "haha" to "\uD83D\uDE02", "hihi" to "\uD83D\uDE04", "hehe" to "\uD83D\uDE06", "huhu" to "\uD83D\uDE2D", "kaka" to "\uD83D\uDE02",
        "like" to "\uD83D\uDC4D", "yes" to "\uD83D\uDC4D", "good" to "\uD83D\uDC4D", "nice" to "\uD83D\uDC4D", "great" to "\uD83D\uDC4D",
        "tốt" to "\uD83D\uDC4D", "tuyệt" to "\uD83D\uDC4D", "tuyệt vời" to "\uD83D\uDC4D", "giỏi" to "\uD83D\uDC4F", "hay" to "\uD83D\uDC4D",
        "love" to "\u2764\uFE0F", "yêu" to "\u2764\uFE0F", "thương" to "\u2764\uFE0F", "tim" to "\u2764\uFE0F",
        "thanks" to "\uD83D\uDE4F", "thank you" to "\uD83D\uDE4F", "cảm ơn" to "\uD83D\uDE4F", "cám ơn" to "\uD83D\uDE4F", "xin lỗi" to "\uD83D\uDE4F", "sorry" to "\uD83D\uDE4F", "please" to "\uD83D\uDE4F",
        "hello" to "\uD83D\uDC4B", "hi" to "\uD83D\uDC4B", "xin chào" to "\uD83D\uDC4B", "chào" to "\uD83D\uDC4B", "bye" to "\uD83D\uDC4B", "tạm biệt" to "\uD83D\uDC4B",
        "chúc mừng" to "🥳", "congrats" to "\uD83C\uDF89", "party" to "\uD83C\uDF89", "sinh nhật" to "\uD83C\uDF82", "birthday" to "\uD83C\uDF82",
        "đẹp" to "\uD83D\uDE0D", "cool" to "\uD83D\uDE0E", "ngầu" to "\uD83D\uDE0E", "wow" to "\uD83D\uDE2E",
        "vui" to "\uD83D\uDE0A", "happy" to "\uD83D\uDE0A", "cười" to "\uD83D\uDE04", "buồn" to "\uD83D\uDE22", "sad" to "\uD83D\uDE22", "khóc" to "\uD83D\uDE2D",
        "giận" to "\uD83D\uDE21", "angry" to "\uD83D\uDE21", "mệt" to "\uD83D\uDE2B", "tired" to "\uD83D\uDE2B", "ngủ ngon" to "😴", "ngủ" to "\uD83D\uDE34", "sleep" to "\uD83D\uDE34",
        "ngon" to "\uD83D\uDE0B", "yummy" to "\uD83D\uDE0B", "nóng" to "\uD83E\uDD75", "lạnh" to "\uD83E\uDD76",
        "tiền" to "\uD83D\uDCB0", "money" to "\uD83D\uDCB0", "nhà" to "\uD83C\uDFE0", "cà phê" to "\u2615", "coffee" to "\u2615", "bia" to "\uD83C\uDF7A", "beer" to "\uD83C\uDF7A",
        "phở" to "\uD83C\uDF5C", "cơm" to "\uD83C\uDF5A", "pizza" to "\uD83C\uDF55", "mưa" to "\uD83C\uDF27\uFE0F", "gió" to "\uD83C\uDF2C\uFE0F", "xe" to "\uD83D\uDE97", "xe hơi" to "\uD83D\uDE97", "con mèo" to "\uD83D\uDC08", "nắng" to "\u2600\uFE0F", "lửa" to "\uD83D\uDD25", "fire" to "\uD83D\uDD25",
        "việt nam" to "\uD83C\uDDFB\uD83C\uDDF3", "vietnam" to "\uD83C\uDDFB\uD83C\uDDF3", "vn" to "\uD83C\uDDFB\uD83C\uDDF3",
    )

    // By group: what the emoji search alone gets wrong or misses (the words people type most)
    private val more = mapOf(
        // Đồ ăn
        "đồ ăn" to "🍔", "bún" to "🍜", "bún bò" to "🍜", "bún chả" to "🍜", "bánh mì" to "🥖", "cơm tấm" to "🍚", "gà rán" to "🍗", "thịt" to "🍖", "trà sữa" to "🧋", "trà" to "🍵", "bánh kem" to "🎂", "socola" to "🍫", "kem" to "🍦", "lẩu" to "🍲", "nước" to "💧", "nước ngọt" to "🥤", "rau" to "🥬", "cam" to "🍊", "nho" to "🍇", "rượu" to "🍷", "thèm" to "🤤",
        // Thời tiết
        "lạnh" to "🥶", "tuyết" to "❄️", "trời mưa" to "🌧️", "sương" to "🌫️", "dù" to "☂️",
        // Phương tiện
        "xe tải" to "🚚", "trực thăng" to "🚁", "cứu hỏa" to "🚒", "xe lửa" to "🚆",
        // Cảm xúc
        "ốm" to "😷", "bệnh" to "😷", "bị bệnh" to "🤒", "cảm" to "🤧", "cảm cúm" to "🤧", "sốt" to "🤒", "đau" to "🤕", "đau đầu" to "🤕", "vui" to "😊", "nhớ" to "🥺", "chán" to "🥱", "hạnh phúc" to "😊", "giận" to "😡", "tức" to "😠", "tức giận" to "😡", "bực" to "😤", "bực mình" to "😤", "buồn" to "😢", "ngạc nhiên" to "😮", "buồn ngủ" to "😴", "xấu hổ" to "😳", "lo lắng" to "😟", "thèm" to "🤤",
        // Con vật
        "heo" to "🐷", "lợn" to "🐷", "con heo" to "🐷", "bò" to "🐄", "chuột" to "🐭", "cọp" to "🐯", "cừu" to "🐑", "gấu trúc" to "🐼", "cá voi" to "🐳",
    )

    private val table = chat + more

    private val exact: Map<String, String> = table
    // without accents only for phrases of several words ("cam on"): a single word like "nha" or "mua" must not bring up the house or the rain
    private val folded: Map<String, String> by lazy { table.entries.filter { it.key.contains(' ') }.associate { EmojiIndex.fold(it.key) to it.value } }

    /** The user's own emoji (UserEmoji, from an import file) first, then the built-in ones. */
    fun lookup(phrase: String): String? = UserEmoji.lookup(phrase) ?: exact[phrase] ?: folded[EmojiIndex.fold(phrase)]
}
