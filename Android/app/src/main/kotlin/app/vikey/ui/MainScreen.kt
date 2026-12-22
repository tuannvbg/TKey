package app.vikey.ui

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import app.vikey.ime.NotesStore
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Keyboard
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.UnfoldMore
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import app.vikey.BuildConfig
import app.vikey.KeyboardStatus
import app.vikey.R
import app.vikey.ime.KBLog
import app.vikey.ime.Settings
import app.vikey.ime.UserWords

/** Settings (shared with the keyboard), a place to try it, and the keyboard's status. Port of iOS/App/MainView.swift. */
@Composable
fun MainScreen(onReviewOnboarding: () -> Unit, onAcknowledgements: () -> Unit, onThemes: () -> Unit) {
    val ctx = LocalContext.current
    val prefs = remember { Settings.prefs(ctx) }
    fun pref(key: String): MutableState<Boolean> = mutableStateOf(prefs.getBoolean(key, Settings.defaults[key] ?: false))
    var autoSwitch by remember { pref(Settings.AUTO_SWITCH) }
    var showLearned by remember { mutableStateOf(false) }
    var showEmoji by remember { mutableStateOf(false) }
    var showIdioms by remember { mutableStateOf(false) }
    var pause by remember { pref(Settings.PAUSE_AFTER_MANUAL) }
    var webEnglish by remember { pref(Settings.ENGLISH_FOR_WEB_FIELDS) }
    var modern by remember { pref(Settings.MODERN_ORTHOGRAPHY) }
    var telexStyle by remember { mutableStateOf(prefs.getInt(Settings.TELEX_STYLE, 0)) }
    var spelling by remember { pref(Settings.SPELLING) }
    var restore by remember { pref(Settings.RESTORE_IF_INVALID) }
    var autoCap by remember { pref(Settings.AUTO_CAPITALIZE) }
    var doubleSpace by remember { pref(Settings.DOUBLE_SPACE_PERIOD) }
    var haptics by remember { pref(Settings.HAPTICS) }
    var numberRow by remember { pref(Settings.NUMBER_ROW) }
    var diagnostics by remember { pref(Settings.DIAGNOSTICS) }
    var suggestions by remember { pref(Settings.SUGGESTIONS) }
    var autoCorrect by remember { pref(Settings.AUTO_CORRECT) }
    var emojiSuggest by remember { pref(Settings.EMOJI_SUGGEST) }
    var emojiReplace by remember { pref(Settings.EMOJI_REPLACE) }
    var emojiSearch by remember { pref(Settings.EMOJI_SEARCH) }
    var learnWords by remember { pref(Settings.LEARN_WORDS) }
    var suggestInWeb by remember { pref(Settings.SUGGEST_IN_WEB) }
    var phraseSuggest by remember { pref(Settings.PHRASE_SUGGEST) }
    var stripSettings by remember { pref(Settings.STRIP_SETTINGS) }
    var emojiSize by remember { mutableStateOf(prefs.getInt(Settings.EMOJI_SIZE, 0)) }
    fun save(key: String, v: Boolean) = prefs.edit().putBoolean(key, v).apply()
    var notesStay by remember { pref(Settings.NOTES_STAY) }
    var clipHistory by remember { pref(Settings.CLIP_HISTORY) }
    var exportNotes by remember { pref(Settings.EXPORT_NOTES) }
    var exportShortcuts by remember { pref(Settings.EXPORT_SHORTCUTS) }
    var exportLearned by remember { pref(Settings.EXPORT_LEARNED) }
    remember { UserWords.install(ctx) }   // the learned words are read from their file before an export
    val vi = ctx.resources.configuration.locales[0].language == "vi"
    fun toast(s: String) = android.widget.Toast.makeText(ctx, s, android.widget.Toast.LENGTH_LONG).show()
    fun whatLabel(): String {
        val p = listOfNotNull(
            if (exportNotes) (if (vi) "ghi chú" else "notes") else null,
            if (exportShortcuts) (if (vi) "gõ tắt" else "shortcuts") else null,
            if (exportLearned) (if (vi) "từ đã học" else "learned words") else null)
        return if (p.size == 3) (if (vi) "ghi chú, gõ tắt và từ đã học" else "notes, shortcuts and learned words") else p.joinToString(if (vi) " và " else " and ")
    }
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) try {
            ctx.contentResolver.openOutputStream(uri)?.use { it.write(NotesStore.exportJson(ctx, exportNotes, exportShortcuts, exportLearned).toByteArray()) }
            val parts = listOfNotNull(
                if (exportNotes) "${NotesStore.all(ctx).size} " + (if (vi) "ghi chú" else "notes") else null,
                if (exportShortcuts) "${app.vikey.ime.ShortcutStore.all(ctx).size} " + (if (vi) "gõ tắt" else "shortcuts") else null,
                if (exportLearned) "${UserWords.shared.wordCount} " + (if (vi) "từ đã học" else "learned words") else null)
            toast((if (vi) "Đã xuất " else "Exported ") + parts.joinToString(", "))
        } catch (e: Exception) { toast(if (vi) "Không xuất được file" else "Export failed") }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            val text = try { ctx.contentResolver.openInputStream(uri)?.use { String(it.readBytes()) } } catch (e: Exception) { null }
            val r = if (text == null) null else NotesStore.importAll(ctx, text, exportNotes, exportShortcuts, exportLearned)
            if (r == null) toast(if (vi) "File không hợp lệ" else "Invalid file") else {
                val parts = listOfNotNull(
                    if (exportNotes) "${r.notes} " + (if (vi) "ghi chú" else "notes") else null,
                    if (exportShortcuts) "${r.shortcuts} " + (if (vi) "gõ tắt" else "shortcuts") else null,
                    if (exportLearned) "${r.learned} " + (if (vi) "từ đã học" else "learned words") else null,
                    if (exportLearned && r.emoji > 0) "${r.emoji} " + (if (vi) "gợi ý emoji" else "emoji hints") else null,
                    if (exportLearned && r.idioms > 0) "${r.idioms} " + (if (vi) "thành ngữ" else "idioms") else null)
                toast((if (vi) "Đã nhập mới: " else "Imported new: ") + parts.joinToString(", "))
            }
        }
    }
    var added by remember { mutableStateOf(KeyboardStatus.isAdded(ctx)) }
    var selected by remember { mutableStateOf(KeyboardStatus.isSelected(ctx)) }
    var sample by remember { mutableStateOf("") }
    var logText by remember { mutableStateOf(KBLog.read(ctx)) }
    /** The hidden menu: five taps on the version (Tony, 2026-11-07, as on iOS). */
    var debugMenu by remember { mutableStateOf(prefs.getBoolean("debugMenu", false)) }
    var versionTaps by remember { mutableStateOf(0) }
    var debugSent by remember { mutableStateOf<String?>(null) }
    val owner = LocalLifecycleOwner.current
    DisposableEffect(owner) {
        val obs = LifecycleEventObserver { _, e -> if (e == Lifecycle.Event.ON_RESUME) { added = KeyboardStatus.isAdded(ctx); selected = KeyboardStatus.isSelected(ctx); logText = KBLog.read(ctx) } }
        owner.lifecycle.addObserver(obs); onDispose { owner.lifecycle.removeObserver(obs) }
    }

    LazyColumn(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).statusBarsPadding().navigationBarsPadding().imePadding(), contentPadding = PaddingValues(16.dp)) {
        item {   // the wordmark header (design/BRAND.md)
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(start = 4.dp, top = 8.dp, bottom = 16.dp)) {
                Image(painterResource(R.drawable.logo), null, Modifier.size(40.dp).clip(RoundedCornerShape(9.dp)))
                Spacer(Modifier.width(12.dp)); Wordmark(32.sp)
                Spacer(Modifier.weight(1f))
                // send feedback, top right of the header (Tony picked the capsule with text on iOS)
                Row(Modifier.clip(RoundedCornerShape(50)).background(brand.copy(alpha = 0.12f)).clickable { openFeedback(ctx) }.padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Forum, null, Modifier.size(18.dp), tint = brand); Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.feedback_short), color = brand, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        if (!added || !selected) item {
            Card {
                Row(Modifier.clickable { if (!added) KeyboardStatus.openSettings(ctx) else KeyboardStatus.showPicker(ctx) }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Keyboard, null, tint = brand); Spacer(Modifier.width(12.dp))
                    Text(stringResource(if (!added) R.string.add_keyboard else R.string.select_keyboard), color = brand)
                }
            }
            if (!added) Footer(stringResource(R.string.add_keyboard_footer))
            Spacer(Modifier.height(16.dp))
        }
        item {
            SectionTitle(stringResource(R.string.try_keyboard))
            Card { OutlinedTextField(sample, { sample = it }, Modifier.fillMaxWidth().padding(8.dp), placeholder = { Text(stringResource(R.string.try_placeholder)) }, minLines = 2, maxLines = 5,
                keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences)) }
            Spacer(Modifier.height(16.dp))
        }
        item {
            SectionTitle(stringResource(R.string.sec_auto))
            Card {
                ToggleRow(R.string.auto_switch, R.string.auto_switch_tip, autoSwitch) { autoSwitch = it; save(Settings.AUTO_SWITCH, it) }
                ToggleRow(R.string.pause, R.string.pause_tip, pause, enabled = autoSwitch) { pause = it; save(Settings.PAUSE_AFTER_MANUAL, it) }
                ToggleRow(R.string.web_english, R.string.web_english_tip, webEnglish, last = true) { webEnglish = it; save(Settings.ENGLISH_FOR_WEB_FIELDS, it) }
            }
            Spacer(Modifier.height(16.dp))
        }
        item {
            SectionTitle(stringResource(R.string.sec_vietnamese))
            Card {
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.telex_style, R.string.telex_style_tip, Modifier.weight(1f))
                    var open by remember { mutableStateOf(false) }
                    val names = listOf("Telex", stringResource(R.string.telex_simple1), stringResource(R.string.telex_simple2))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[telexStyle.coerceIn(0, 2)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { telexStyle = i; prefs.edit().putInt(Settings.TELEX_STYLE, i).apply(); open = false }, leadingIcon = { if (telexStyle == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.tone_placement, R.string.tone_placement_tip, Modifier.weight(1f))
                    // a menu like the iOS picker: the value and a chevron, never two lines
                    var open by remember { mutableStateOf(false) }
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(if (modern) "hoà, thuý" else "hòa, thúy", maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            DropdownMenuItem({ Text("hoà, thuý") }, { modern = true; save(Settings.MODERN_ORTHOGRAPHY, true); open = false }, leadingIcon = { if (modern) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            DropdownMenuItem({ Text("hòa, thúy") }, { modern = false; save(Settings.MODERN_ORTHOGRAPHY, false); open = false }, leadingIcon = { if (!modern) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                ToggleRow(R.string.spelling, R.string.spelling_tip, spelling) { spelling = it; save(Settings.SPELLING, it) }
                ToggleRow(R.string.restore, R.string.restore_tip, restore, enabled = spelling, last = true) { restore = it; save(Settings.RESTORE_IF_INVALID, it) }
            }
            Spacer(Modifier.height(16.dp))
        }
        item {
            SectionTitle(stringResource(R.string.sec_keyboard))
            Card {
                ToggleRow(R.string.suggestions, R.string.suggestions_tip, suggestions) { suggestions = it; save(Settings.SUGGESTIONS, it) }
                ToggleRow(R.string.autocorrect, R.string.autocorrect_tip, autoCorrect) { autoCorrect = it; save(Settings.AUTO_CORRECT, it) }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Gợi ý emoji" else "Emoji suggestions")
                        Text(if (vi) "Hiện emoji hợp với từ vừa gõ ở ô thứ ba của dải gợi ý, ví dụ ok → 👌, Việt Nam → 🇻🇳." else "Shows an emoji for the word you just typed in the strip's third cell, e.g. ok → 👌, Việt Nam → 🇻🇳.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(emojiSuggest, { emojiSuggest = it; save(Settings.EMOJI_SUGGEST, it) })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Gợi ý emoji theo từ (như Laban Key)" else "Emoji for any word (like Laban Key)")
                        Text(if (vi) "Bật: dùng chính công cụ tìm emoji cho mọi từ, ví dụ mưa → 🌧, lửa → 🔥. Tắt: chỉ vài từ chat phổ biến và tên emoji đầy đủ, ít gợi ý hơn." else "On: uses the emoji search for any word, e.g. mưa → 🌧, lửa → 🔥. Off: only a few chat words and whole emoji names, so fewer suggestions.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(emojiSearch, { emojiSearch = it; save(Settings.EMOJI_SEARCH, it) }, enabled = emojiSuggest)
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Thay chữ bằng emoji" else "Replace the word with the emoji")
                        Text(if (vi) "Bật: chạm emoji gợi ý sẽ thay cho chữ vừa gõ. Tắt: chèn emoji ngay sau chữ." else "On: tapping the suggested emoji replaces the word. Off: the emoji goes in right after the word.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(emojiReplace, { emojiReplace = it; save(Settings.EMOJI_REPLACE, it) }, enabled = emojiSuggest)
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Cỡ emoji trong bảng" else "Emoji size in the grid")
                        Text(if (vi) "Vikey: kiểu gốc, 3 hàng và khoảng 6–7 cột. TKey: emoji to, tăng theo chiều cao bàn phím." else "Vikey: the original grid, 3 rows and about 6–7 columns. TKey: big emoji that grow with the keyboard height.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    var open by remember { mutableStateOf(false) }
                    val names = listOf("Vikey", "TKey")
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[emojiSize.coerceIn(0, 1)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { emojiSize = i; prefs.edit().putInt(Settings.EMOJI_SIZE, i).apply(); open = false }, leadingIcon = { if (emojiSize == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Học từ bạn hay gõ" else "Learn the words you type")
                        Text(if (vi) "Gợi ý ưu tiên những từ và cụm từ bạn hay dùng. Chỉ lưu từ, ngay trên máy; bỏ qua ô mật khẩu, web, email." else "Suggestions favour the words and phrases you use most. Only words are kept, on this device; password, web and email fields are skipped.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(learnWords, { learnWords = it; save(Settings.LEARN_WORDS, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Gợi ý ở ô web và trình duyệt" else "Suggestions in web and browser fields")
                        Text(if (vi) "Bật: gợi ý, sửa chữ và học từ cả ở ô mà trang web yêu cầu không gợi ý (như Gemini, ô tìm kiếm). Ô mật khẩu, địa chỉ web và email vẫn bị bỏ qua." else "On: suggestions, auto-correct and learning also work in fields where a page asks for none (such as Gemini or search boxes). Password, web-address and email fields are still skipped.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(suggestInWeb, { suggestInWeb = it; save(Settings.SUGGEST_IN_WEB, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Gợi ý cụm từ khi đang gõ" else "Phrase suggestions while typing")
                        Text(if (vi) "Bật: gõ xong \"bão\" là dải gợi ý hiện luôn \"bão táp\", \"bão lũ\"… (từ hay đi sau, kèm từ bạn hay gõ). Chạm vào để chèn từ thứ hai và dấu cách." else "On: right after a word, the strip offers it with the word that often follows (\"bão táp\"). Tap to add the second word and a space.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(phraseSuggest, { phraseSuggest = it; save(Settings.PHRASE_SUGGEST, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Nút cài đặt trên dải gợi ý" else "Settings button on the strip")
                        Text(if (vi) "Bật: có biểu tượng bánh răng ở đầu phải dải gợi ý, chạm vào là mở thẳng cài đặt TKey." else "On: a gear at the right end of the strip opens TKey's settings in one tap.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(stripSettings, { stripSettings = it; save(Settings.STRIP_SETTINGS, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (vi) "Xóa các từ đã học" else "Forget the learned words", Modifier.weight(1f))
                    TextButton({
                        UserWords.install(ctx); UserWords.shared.clear()
                        android.widget.Toast.makeText(ctx, if (vi) "Đã xóa các từ đã học" else "Learned words cleared", android.widget.Toast.LENGTH_SHORT).show()
                    }) { Text(if (vi) "Xóa" else "Clear") }
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (vi) "Xem và xóa từng từ" else "Browse and forget single words", Modifier.weight(1f))
                    TextButton({ showLearned = true }) { Text(if (vi) "Mở" else "Open") }
                }
                if (showLearned) LearnedWordsDialog(vi) { showLearned = false }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (vi) "Emoji riêng cho từ" else "My emoji for words", Modifier.weight(1f))
                    TextButton({ showEmoji = true }) { Text(if (vi) "Mở" else "Open") }
                }
                if (showEmoji) UserEmojiDialog(vi) { showEmoji = false }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (vi) "Thành ngữ và cụm từ riêng" else "My idioms and phrases", Modifier.weight(1f))
                    TextButton({ showIdioms = true }) { Text(if (vi) "Mở" else "Open") }
                }
                if (showIdioms) IdiomsDialog(vi) { showIdioms = false }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                ToggleRow(R.string.autocap, R.string.autocap_tip, autoCap) { autoCap = it; save(Settings.AUTO_CAPITALIZE, it) }
                ToggleRow(R.string.haptics, R.string.haptics_tip, haptics) { haptics = it; save(Settings.HAPTICS, it) }
                ToggleRow(R.string.number_row, R.string.number_row_tip, numberRow) { numberRow = it; save(Settings.NUMBER_ROW, it) }
                ToggleRow(R.string.double_space, R.string.double_space_tip, doubleSpace, last = true) { doubleSpace = it; save(Settings.DOUBLE_SPACE_PERIOD, it) }
            }
            Spacer(Modifier.height(16.dp))
        }
        item {
            SectionTitle(if (vi) "Ghi chú" else "Notes")
            Card {
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Ở lại nhập tiếp sau khi lưu" else "Keep adding after saving")
                        Text(if (vi) "Tắt: lưu xong thoát về menu ghi chú như Laban Key" else "Off: leave to the notes menu after saving",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(notesStay, { notesStay = it; save(Settings.NOTES_STAY, it) })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Lưu lịch sử bảng nhớ tạm" else "Keep clipboard history")
                        Text(if (vi) "Lưu những gì bạn sao chép để chèn lại. Nội dung nhạy cảm (mật khẩu) được bỏ qua." else "Keeps what you copy so you can paste it again. Sensitive content (passwords) is skipped.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(clipHistory, { clipHistory = it; save(Settings.CLIP_HISTORY, it) })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Xuất và nhập ghi chú" else "Export and import notes")
                        Text(if (vi) "Bật nhiều mục: một file chung. Chỉ bật một mục: file riêng cho mục đó." else "Several on: one shared file. Only one on: a separate file for it.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(exportNotes, { if (it || exportShortcuts || exportLearned) { exportNotes = it; save(Settings.EXPORT_NOTES, it) } })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Xuất và nhập gõ tắt" else "Export and import shortcuts")
                        Text(if (vi) "Luôn phải bật ít nhất một mục." else "At least one must stay on.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(exportShortcuts, { if (it || exportNotes || exportLearned) { exportShortcuts = it; save(Settings.EXPORT_SHORTCUTS, it) } })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (vi) "Xuất và nhập từ đã học" else "Export and import learned words")
                        Text(if (vi) "Các từ và cụm từ bạn hay gõ, cùng emoji riêng cho từ (khoá \"emoji\") và thành ngữ riêng (khoá \"idioms\"); nhập gộp vào, không nhân đôi." else "The words and phrases you type most, your own emoji for words (the \"emoji\" key) and your own idioms (the \"idioms\" key); importing merges them, never doubling.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(exportLearned, { if (it || exportNotes || exportShortcuts) { exportLearned = it; save(Settings.EXPORT_LEARNED, it) } })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                LinkRow((if (vi) "Xuất " else "Export ") + whatLabel() + (if (vi) " ra file" else " to file")) {
                    exportLauncher.launch(if (listOf(exportNotes, exportShortcuts, exportLearned).count { it } > 1) "tkey-backup.json" else if (exportNotes) "tkey-notes.json" else if (exportShortcuts) "tkey-shortcuts.json" else "tkey-learned.json")
                }
                LinkRow((if (vi) "Nhập " else "Import ") + whatLabel() + (if (vi) " từ file" else " from file")) { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }
            }
            Footer(if (vi) "Xuất để giữ dữ liệu khi gỡ hoặc cài lại TKey. Nhập chỉ lấy mục đang bật, gộp và bỏ mục trùng." else "Export keeps your data across reinstalls. Import only takes what is switched on, merges and skips duplicates.")
            Spacer(Modifier.height(16.dp))
        }
        if (debugMenu) item {
            SectionTitle(stringResource(R.string.sec_hidden))
            Card {
                ToggleRow(R.string.diagnostics, R.string.diagnostics_tip, diagnostics) { diagnostics = it; save(Settings.DIAGNOSTICS, it) }
                if (diagnostics) {
                    LinkRow(stringResource(R.string.send_log), icon = { Icon(Icons.Outlined.Share, null, tint = brand) }) {
                        val i = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_SUBJECT, "TKey keyboard log").putExtra(Intent.EXTRA_TEXT, logText.ifEmpty { ctx.getString(R.string.log_empty_share) })
                        ctx.startActivity(Intent.createChooser(i, null))
                    }
                    LinkRow(stringResource(R.string.clear_log), color = MaterialTheme.colorScheme.error) { KBLog.clear(ctx); logText = "" }
                    Text(if (logText.isEmpty()) stringResource(R.string.log_empty) else stringResource(R.string.log_lines, logText.lines().count { it.isNotEmpty() }),
                        style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(16.dp))
                    HorizontalDivider(Modifier.padding(start = 16.dp))
                }
                // the keyboard's nudges, shown the next time the keyboard opens (after the mark's intro)
                fun sendNudge(k: String) { prefs.edit().putString(Settings.DEBUG_NUDGE, "$k:${System.currentTimeMillis() / 1000.0}").apply(); debugSent = k }
                LinkRow(stringResource(R.string.show_review_nudge), icon = { Icon(Icons.Outlined.StarOutline, null, tint = brand) }) { sendNudge("review") }
                Row(Modifier.fillMaxWidth().clickable { debugMenu = false; prefs.edit().putBoolean("debugMenu", false).apply() }.padding(16.dp)) {
                    Text(stringResource(R.string.hide_menu), color = MaterialTheme.colorScheme.error)
                }
            }
            Footer(debugSent?.let { stringResource(R.string.nudge_sent_review) } ?: stringResource(R.string.hidden_menu_footer))
            Spacer(Modifier.height(16.dp))
        }
        item {
            Card {
                // per-app language (Android 13+), like the iOS row that opens the app's page in Settings
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    Row(Modifier.fillMaxWidth().clickable { KeyboardStatus.openAppLanguage(ctx) }.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(stringResource(R.string.app_language), Modifier.weight(1f))
                        Text(appLanguageName(ctx), color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                    }
                    HorizontalDivider(Modifier.padding(start = 16.dp))
                }
                LinkRow(stringResource(R.string.theme_title), onClick = onThemes)
                LinkRow(stringResource(R.string.review_onboarding), onClick = onReviewOnboarding)
                LinkRow(stringResource(R.string.acknowledgements), onClick = onAcknowledgements)
                LinkRow(stringResource(R.string.send_feedback)) { openFeedback(ctx) }
                LinkRow("GitHub") { ctx.startActivity(Intent(Intent.ACTION_VIEW, android.net.Uri.parse(PROJECT_URL))) }
                // version (build), like iOS; five taps show or hide the hidden menu
                Row(Modifier.fillMaxWidth().clickable(interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }, indication = null) {
                    versionTaps++
                    if (versionTaps >= 5) { versionTaps = 0; debugMenu = !debugMenu; prefs.edit().putBoolean("debugMenu", debugMenu).apply(); if (debugMenu) logText = KBLog.read(ctx) }
                }.padding(16.dp)) {
                    Text(stringResource(R.string.version), Modifier.weight(1f)); Text("${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Footer(stringResource(R.string.footer))
        }
    }
}

// Where the project lives and where feedback goes: change these two when the repo is renamed or the GitHub Pages site is up.
private const val PROJECT_URL = "https://github.com/tuannvbg/TKey"
private const val FEEDBACK_URL = "https://github.com/tuannvbg/TKey/issues/new"

/** Opens the feedback page (GitHub Issues). */
private fun openFeedback(ctx: android.content.Context) {
    ctx.startActivity(Intent(Intent.ACTION_VIEW, android.net.Uri.parse(FEEDBACK_URL)))
}

/** The language the app shows, in that language ("Tiếng Việt", "English"), like the iOS row: the strings resolve to
 *  vi or en whatever the phone's language is, so the name comes from the strings, not the system locale. */
private fun appLanguageName(c: android.content.Context): String {
    val l = java.util.Locale(c.getString(R.string.lang_code))
    return l.getDisplayLanguage(l).replaceFirstChar { it.uppercase(l) }
}

@Composable fun Wordmark(size: androidx.compose.ui.unit.TextUnit) {
    Row { Text("T", fontSize = size, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground); Text("Key", fontSize = size, fontWeight = FontWeight.Bold, color = brand) }
}

@Composable fun SectionTitle(t: String) = Text(t.uppercase(), style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(start = 16.dp, bottom = 6.dp))
@Composable fun Footer(t: String) = Text(t, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(16.dp, 6.dp))
@Composable fun Card(content: @Composable ColumnScope.() -> Unit) = Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.surfaceVariant), content = content)

/** A setting's title with a (?) that explains it. */
@Composable fun Tip(title: Int, tip: Int, modifier: Modifier = Modifier) {
    var shown by remember { mutableStateOf(false) }
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(stringResource(title))
        Spacer(Modifier.width(6.dp))
        Box {
            Icon(Icons.AutoMirrored.Outlined.HelpOutline, null, Modifier.size(18.dp).clickable { shown = true }, tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f))
            // below the (?) like the iOS popover; focusable so Back and a tap outside close it
            val below = with(androidx.compose.ui.platform.LocalDensity.current) { 24.dp.roundToPx() }
            if (shown) Popup(onDismissRequest = { shown = false }, alignment = Alignment.TopStart, offset = androidx.compose.ui.unit.IntOffset(0, below),
                properties = androidx.compose.ui.window.PopupProperties(focusable = true)) {
                Surface(Modifier.widthIn(max = 280.dp), shape = RoundedCornerShape(12.dp), tonalElevation = 6.dp, shadowElevation = 6.dp) {
                    Text(stringResource(tip), Modifier.padding(14.dp), style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable fun ToggleRow(title: Int, tip: Int, value: Boolean, enabled: Boolean = true, last: Boolean = false, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f).alpha(if (enabled) 1f else 0.4f)) { Tip(title, tip) }
        Switch(value, onChange, enabled = enabled)
    }
    if (!last) HorizontalDivider(Modifier.padding(start = 16.dp))
}

@Composable fun LinkRow(title: String, color: Color = brand, icon: (@Composable () -> Unit)? = null, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        icon?.let { it(); Spacer(Modifier.width(12.dp)) }
        Text(title, color = color)
    }
    HorizontalDivider(Modifier.padding(start = 16.dp))
}
