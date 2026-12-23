package app.vikey.ui

/** What this build has, one line for each update, newest last. It shows under the about text in the settings, so anyone
 *  can tell which build is running when the version number is the same. Add a line with every update. */
object BuildNotes {
    val lines = listOf(
        "1.0.38 · 12 ngôn ngữ giao diện",
        "1.0.38 · Ứng dụng tạm tắt TKey (gõ thẳng)",
        "1.0.38 · Dải gợi ý: ô thứ hai rộng ra khi trống ô thứ ba",
        "1.0.38 · Dải gợi ý: từ dài chỉ một gợi ý",
        "1.0.38 · Dải gợi ý: bỏ dần cụm bị cắt đến khi ô đầu hiện đủ",
        "1.0.38 · Lời ghi công mới: nhánh độc lập, 12 ngôn ngữ",
        "1.0.38 · Bàn phím nói đúng ngôn ngữ đã chọn cho TKey",
    )
    val text: String get() = lines.joinToString("\n") { "• $it" }
}
