package app.vikey.ui
import app.vikey.ime.SeasonalEffect
import app.vikey.ime.FireworksStyles
import app.vikey.ime.Festivals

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
    var showApps by remember { mutableStateOf(false) }
    var showLock by remember { mutableStateOf(false) }
    var pause by remember { pref(Settings.PAUSE_AFTER_MANUAL) }
    var webEnglish by remember { pref(Settings.ENGLISH_FOR_WEB_FIELDS) }
    var modern by remember { pref(Settings.MODERN_ORTHOGRAPHY) }
    var telexStyle by remember { mutableStateOf(prefs.getInt(Settings.TELEX_STYLE, 0)) }
    var spelling by remember { pref(Settings.SPELLING) }
    var restore by remember { pref(Settings.RESTORE_IF_INVALID) }
    var smartMarks by remember { pref(Settings.SMART_MARKS) }
    val trialCtx = androidx.compose.ui.platform.LocalContext.current
    androidx.compose.runtime.LaunchedEffect(Unit) {   // a trial left behind by a crash: switch it off and put the typing style back
        val tp = Settings.prefs(trialCtx)
        val backup = tp.getInt(Settings.TRIAL_STYLE, -1)
        val e = tp.edit().putBoolean(Settings.SMART_TRIAL, false).remove(Settings.TRIAL_STYLE)
        if (backup >= 0) { e.putInt(Settings.TELEX_STYLE, backup); telexStyle = backup }
        e.apply()
    }
    var typingStatus by remember { pref(Settings.TYPING_STATUS) }
    var styleSwitchVi by remember { mutableStateOf(prefs.getBoolean(Settings.STYLE_SWITCH_VI, true)) }
    var autoCap by remember { pref(Settings.AUTO_CAPITALIZE) }
    var doubleSpace by remember { pref(Settings.DOUBLE_SPACE_PERIOD) }
    var haptics by remember { pref(Settings.HAPTICS) }
    var numberRow by remember { pref(Settings.NUMBER_ROW) }
    var spaceLabel by remember { mutableStateOf(prefs.getInt(Settings.SPACE_LABEL, 0)) }
    var keySize by remember { mutableStateOf(prefs.getInt(Settings.KEY_SIZE, 2)) }
    var keySound by remember { pref(Settings.KEY_SOUND) }
    var devBar by remember { pref(Settings.DEV_BAR) }
    var typingFeel by remember { mutableStateOf(prefs.getInt(Settings.TYPING_FEEL, 2)) }
    var oneHand by remember { mutableStateOf(prefs.getInt(Settings.ONE_HAND, 0)) }
    DisposableEffect(prefs) {   // the keyboard's own buttons change it too: show what is saved
        val l = android.content.SharedPreferences.OnSharedPreferenceChangeListener { p, k -> if (k == Settings.ONE_HAND) oneHand = p.getInt(k, 0) }
        prefs.registerOnSharedPreferenceChangeListener(l)
        onDispose { prefs.unregisterOnSharedPreferenceChangeListener(l) }
    }
    var sideKey by remember { mutableStateOf(prefs.getInt(Settings.SPACE_SIDE_KEY, 0)) }
    var diagnostics by remember { pref(Settings.DIAGNOSTICS) }
    var suggestions by remember { pref(Settings.SUGGESTIONS) }
    var autoCorrect by remember { pref(Settings.AUTO_CORRECT) }
    var emojiSuggest by remember { pref(Settings.EMOJI_SUGGEST) }
    var emojiReplace by remember { pref(Settings.EMOJI_REPLACE) }
    var emojiSearch by remember { pref(Settings.EMOJI_SEARCH) }
    var learnWords by remember { pref(Settings.LEARN_WORDS) }
    var respectIncognito by remember { pref(Settings.RESPECT_INCOGNITO) }
    var suggestInWeb by remember { pref(Settings.SUGGEST_IN_WEB) }
    var phraseSuggest by remember { pref(Settings.PHRASE_SUGGEST) }
    var calcHints by remember { pref(Settings.CALC_HINTS) }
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
            if (exportNotes) (ctx.getString(R.string.m_notes)) else null,
            if (exportShortcuts) (ctx.getString(R.string.m_shortcuts)) else null,
            if (exportLearned) (ctx.getString(R.string.m_learned_words)) else null)
        return if (p.size == 3) (ctx.getString(R.string.m_notes_shortcuts_and_learned_words)) else p.joinToString(" " + ctx.getString(R.string.and_word) + " ")
    }
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) try {
            ctx.contentResolver.openOutputStream(uri)?.use { it.write(NotesStore.exportJson(ctx, exportNotes, exportShortcuts, exportLearned).toByteArray()) }
            val parts = listOfNotNull(
                if (exportNotes) ctx.getString(R.string.notes_count, NotesStore.all(ctx).size) else null,
                if (exportShortcuts) ctx.getString(R.string.shortcuts_count, app.vikey.ime.ShortcutStore.all(ctx).size) else null,
                if (exportLearned) ctx.getString(R.string.learned_count, UserWords.shared.wordCount) else null)
            toast(ctx.getString(R.string.exported_fmt, parts.joinToString(ctx.getString(R.string.list_sep))))
        } catch (e: Exception) { toast(ctx.getString(R.string.m_export_failed)) }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            val text = try { ctx.contentResolver.openInputStream(uri)?.use { String(it.readBytes()) } } catch (e: Exception) { null }
            val r = if (text == null) null else NotesStore.importAll(ctx, text, exportNotes, exportShortcuts, exportLearned)
            if (r == null) toast(ctx.getString(R.string.m_invalid_file)) else {
                val parts = listOfNotNull(
                    if (exportNotes) ctx.getString(R.string.notes_count, r.notes) else null,
                    if (exportShortcuts) ctx.getString(R.string.shortcuts_count, r.shortcuts) else null,
                    if (exportLearned) ctx.getString(R.string.learned_count, r.learned) else null,
                    if (exportLearned && r.emoji > 0) ctx.getString(R.string.emojihints_count, r.emoji) else null,
                    if (exportLearned && r.idioms > 0) ctx.getString(R.string.idioms_count, r.idioms) else null,
                    if (exportLearned && r.apps > 0) ctx.getString(R.string.apps_count, r.apps) else null)
                toast(ctx.getString(R.string.imported_fmt, parts.joinToString(ctx.getString(R.string.list_sep))))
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
                    Tip(R.string.telex_style, R.string.telex_style_tip2, Modifier.weight(1f))
                    var open by remember { mutableStateOf(false) }
                    val names = listOf("Telex", stringResource(R.string.telex_simple1), stringResource(R.string.telex_simple2), "VNI", "Telex + VNI")
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[telexStyle.coerceIn(0, 4)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { telexStyle = i; prefs.edit().putInt(Settings.TELEX_STYLE, i).also { e -> if (styleSwitchVi) { e.putInt(Settings.LANGUAGE, 1) } }.apply(); if ((i == 3 || i == 4) && !numberRow) { numberRow = true; save(Settings.NUMBER_ROW, true) }; open = false }, leadingIcon = { if (telexStyle == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                var lessonOpen by remember { mutableStateOf(false) }
                var roomOpen by remember { mutableStateOf(false) }   // also opened from the end of the lessons
                Row(Modifier.fillMaxWidth().clickable { lessonOpen = true }.padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.learn_title), Modifier.weight(1f))
                    Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                if (lessonOpen) TypingLessonScreen(telexStyle, { st ->
                    telexStyle = st; prefs.edit().putInt(Settings.TELEX_STYLE, st).putInt(Settings.LANGUAGE, 1).apply()
                    if ((st == 3 || st == 4) && !numberRow) { numberRow = true; save(Settings.NUMBER_ROW, true) }
                    if (smartMarks) { smartMarks = false; save(Settings.SMART_MARKS, false) }   // the lessons are standard typing
                }, { st -> telexStyle = st; prefs.edit().putInt(Settings.TELEX_STYLE, st).apply() }, { lessonOpen = false; roomOpen = true }) { lessonOpen = false }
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
                ToggleRow(R.string.restore, R.string.restore_tip, restore, enabled = spelling) { restore = it; save(Settings.RESTORE_IF_INVALID, it) }
                var styleLanguageMenu by remember { mutableStateOf(false) }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.style_lang_title), modifier = Modifier.weight(1f))
                    Box(Modifier.weight(1f)) {
                        TextButton(onClick = { styleLanguageMenu = true }) {
                            Text(stringResource(if (styleSwitchVi) R.string.style_lang_vi else R.string.style_lang_keep))
                        }
                        DropdownMenu(expanded = styleLanguageMenu, onDismissRequest = { styleLanguageMenu = false }) {
                            listOf(true to R.string.style_lang_vi, false to R.string.style_lang_keep).forEach { (switch, label) ->
                                DropdownMenuItem(text = { Text(stringResource(label)) }, onClick = {
                                    styleSwitchVi = switch
                                    save(Settings.STYLE_SWITCH_VI, switch)
                                    styleLanguageMenu = false
                                }, leadingIcon = { if (styleSwitchVi == switch) Icon(Icons.Outlined.Check, null) })
                            }
                        }
                    }
                }
                ToggleRow(R.string.typing_status, R.string.typing_status_tip, typingStatus) { typingStatus = it; save(Settings.TYPING_STATUS, it) }
                ToggleRow(R.string.smart_marks, R.string.smart_marks_tip, smartMarks) { smartMarks = it; save(Settings.SMART_MARKS, it) }
                Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(stringResource(R.string.smart_warn), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.error)
                    OutlinedButton({ smartMarks = false; save(Settings.SMART_MARKS, false); lessonOpen = true }) { Text(stringResource(R.string.smart_learn_btn)) }
                    Text(stringResource(R.string.smart_note), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button({ roomOpen = true }) { Text(stringResource(R.string.smart_room_btn)) }
                        OutlinedButton({ openFeedback(ctx) }) { Text(stringResource(R.string.send_feedback)) }
                    }
                    if (roomOpen) SmartRoomScreen(telexStyle, smartMarks, { st ->
                        telexStyle = st; prefs.edit().putInt(Settings.TELEX_STYLE, st).putInt(Settings.LANGUAGE, 1).apply()
                        if ((st == 3 || st == 4) && !numberRow) { numberRow = true; save(Settings.NUMBER_ROW, true) }
                    }, { st -> telexStyle = st; prefs.edit().putInt(Settings.TELEX_STYLE, st).apply() }, { smartMarks = true; save(Settings.SMART_MARKS, true) }, { openFeedback(ctx) },
                        { smartMarks = false; save(Settings.SMART_MARKS, false); roomOpen = false; lessonOpen = true }) { roomOpen = false }
                }
            }
            Spacer(Modifier.height(16.dp))
        }
        item {
            SectionTitle(stringResource(R.string.sec_keyboard))
            Card {
                ToggleRow(R.string.suggestions, R.string.suggestions_tip, suggestions) { suggestions = it; save(Settings.SUGGESTIONS, it) }
                ToggleRow(R.string.autocorrect, R.string.autocorrect_tip, autoCorrect) { autoCorrect = it; save(Settings.AUTO_CORRECT, it) }
                ToggleRow(R.string.calc_hints, R.string.calc_hints_tip, calcHints, enabled = suggestions) { calcHints = it; save(Settings.CALC_HINTS, it) }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_emoji_suggestions))
                        Text(ctx.getString(R.string.m_shows_an_emoji_for_the_word_you_ju),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(emojiSuggest, { emojiSuggest = it; save(Settings.EMOJI_SUGGEST, it) })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_emoji_for_any_word_like_laban_key))
                        Text(ctx.getString(R.string.m_on_uses_the_emoji_search_for_any_w),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(emojiSearch, { emojiSearch = it; save(Settings.EMOJI_SEARCH, it) }, enabled = emojiSuggest)
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_replace_the_word_with_the_emoji))
                        Text(ctx.getString(R.string.m_on_tapping_the_suggested_emoji_rep),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(emojiReplace, { emojiReplace = it; save(Settings.EMOJI_REPLACE, it) }, enabled = emojiSuggest)
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_emoji_size_in_the_grid))
                        Text(ctx.getString(R.string.m_vikey_the_original_grid_3_rows_and),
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
                        Text(ctx.getString(R.string.m_learn_the_words_you_type))
                        Text(ctx.getString(R.string.m_suggestions_favour_the_words_and_p),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(learnWords, { learnWords = it; save(Settings.LEARN_WORDS, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_respect_incognito))
                        Text(ctx.getString(R.string.m_respect_incognito_desc),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(respectIncognito, { respectIncognito = it; save(Settings.RESPECT_INCOGNITO, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_suggestions_in_web_and_browser_fie))
                        Text(ctx.getString(R.string.m_on_suggestions_auto_correct_and_le),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(suggestInWeb, { suggestInWeb = it; save(Settings.SUGGEST_IN_WEB, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_phrase_suggestions_while_typing))
                        Text(ctx.getString(R.string.m_on_right_after_a_word_the_strip_of),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(phraseSuggest, { phraseSuggest = it; save(Settings.PHRASE_SUGGEST, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_settings_button_on_the_strip))
                        Text(ctx.getString(R.string.m_on_a_gear_at_the_right_end_of_the),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(stripSettings, { stripSettings = it; save(Settings.STRIP_SETTINGS, it) })
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(ctx.getString(R.string.m_forget_the_learned_words), Modifier.weight(1f))
                    TextButton({
                        UserWords.install(ctx); UserWords.shared.clear()
                        android.widget.Toast.makeText(ctx, ctx.getString(R.string.m_learned_words_cleared), android.widget.Toast.LENGTH_SHORT).show()
                    }) { Text(ctx.getString(R.string.m_clear)) }
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(ctx.getString(R.string.m_browse_and_forget_single_words), Modifier.weight(1f))
                    TextButton({ showLearned = true }) { Text(ctx.getString(R.string.m_open)) }
                }
                if (showLearned) LearnedWordsDialog(vi) { showLearned = false }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(ctx.getString(R.string.m_my_emoji_for_words), Modifier.weight(1f))
                    TextButton({ showEmoji = true }) { Text(ctx.getString(R.string.m_open)) }
                }
                if (showEmoji) UserEmojiDialog(vi) { showEmoji = false }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(ctx.getString(R.string.m_my_idioms_and_phrases), Modifier.weight(1f))
                    TextButton({ showIdioms = true }) { Text(ctx.getString(R.string.m_open)) }
                }
                if (showIdioms) IdiomsDialog(vi) { showIdioms = false }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(ctx.getString(R.string.apps_row), Modifier.weight(1f))
                    TextButton({ showApps = true }) { Text(ctx.getString(R.string.m_open)) }
                }
                if (showApps) ExcludedAppsDialog { showApps = false }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(ctx.getString(R.string.lock_title), Modifier.weight(1f))
                    TextButton({ showLock = true }) { Text(ctx.getString(R.string.m_open)) }
                }
                if (showLock) AppLangLockDialog { showLock = false }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                ToggleRow(R.string.autocap, R.string.autocap_tip, autoCap) { autoCap = it; save(Settings.AUTO_CAPITALIZE, it) }
                ToggleRow(R.string.haptics, R.string.haptics_tip, haptics) { haptics = it; save(Settings.HAPTICS, it) }
                ToggleRow(R.string.key_sound, R.string.key_sound_tip, keySound) { keySound = it; save(Settings.KEY_SOUND, it) }
                Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp).alpha(if (haptics) 1f else 0.4f)) {
                    Tip(R.string.typing_feel, R.string.typing_feel_tip)
                    Slider(
                        value = typingFeel.toFloat(),
                        onValueChange = { v ->
                            val n = Math.round(v)
                            if (n != typingFeel) {
                                typingFeel = n
                                prefs.edit().putInt(Settings.TYPING_FEEL, n).apply()
                                app.vikey.ime.TypingFeel.level = n
                                app.vikey.ime.TypingFeel.preview(ctx)
                            }
                        },
                        valueRange = 0f..4f, steps = 3, enabled = haptics,
                    )
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(stringResource(R.string.feel_soft), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(stringResource(R.string.feel_firm), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.space_fb, R.string.space_fb_tip, Modifier.weight(1f))
                    var spaceFb by remember { mutableStateOf(prefs.getInt(Settings.SPACE_FEEDBACK, 0)) }
                    var open by remember { mutableStateOf(false) }
                    val names = listOf(stringResource(R.string.space_fb_off), stringResource(R.string.space_fb_vibrate), stringResource(R.string.space_fb_sound), stringResource(R.string.space_fb_both))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[spaceFb.coerceIn(0, 3)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { spaceFb = i; prefs.edit().putInt(Settings.SPACE_FEEDBACK, i).apply(); app.vikey.ime.SpaceFeedback.play(ctx, i); open = false }, leadingIcon = { if (spaceFb == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.space_snd, R.string.space_snd_tip, Modifier.weight(1f))
                    var spaceSnd by remember { mutableStateOf(prefs.getInt(Settings.SPACE_SOUND, 0)) }
                    var sndOpen by remember { mutableStateOf(false) }
                    LaunchedEffect(Unit) { app.vikey.ime.SpaceFeedback.prepare(ctx) }
                    val sndNames = listOf(stringResource(R.string.space_snd_0), stringResource(R.string.space_snd_1), stringResource(R.string.space_snd_2), stringResource(R.string.space_snd_3), stringResource(R.string.space_snd_4), stringResource(R.string.space_snd_5), stringResource(R.string.space_snd_6), stringResource(R.string.space_snd_7), stringResource(R.string.space_snd_8), stringResource(R.string.space_snd_9), stringResource(R.string.space_snd_10), stringResource(R.string.space_snd_11))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { sndOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(sndNames[spaceSnd.coerceIn(0, 11)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(sndOpen, { sndOpen = false }) {
                            sndNames.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { spaceSnd = i; prefs.edit().putInt(Settings.SPACE_SOUND, i).apply(); app.vikey.ime.SpaceFeedback.play(ctx, 2, i); sndOpen = false }, leadingIcon = { if (spaceSnd == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Tip(R.string.space_snd_en, R.string.space_snd_en_tip, Modifier.weight(1f))
                var spaceSndEn by remember { mutableStateOf(prefs.getInt(Settings.SPACE_SOUND_EN, 0)) }
                var sndEnOpen by remember { mutableStateOf(false) }
                val sndNamesEn = listOf(stringResource(R.string.space_snd_0), stringResource(R.string.space_snd_1), stringResource(R.string.space_snd_2), stringResource(R.string.space_snd_3), stringResource(R.string.space_snd_4), stringResource(R.string.space_snd_5), stringResource(R.string.space_snd_6), stringResource(R.string.space_snd_7), stringResource(R.string.space_snd_8), stringResource(R.string.space_snd_9), stringResource(R.string.space_snd_10), stringResource(R.string.space_snd_11))
                Box {
                    Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { sndEnOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(sndNamesEn[spaceSndEn.coerceIn(0, 11)], maxLines = 1)
                        Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    DropdownMenu(sndEnOpen, { sndEnOpen = false }) {
                        sndNamesEn.forEachIndexed { i, n ->
                            DropdownMenuItem({ Text(n) }, { spaceSndEn = i; prefs.edit().putInt(Settings.SPACE_SOUND_EN, i).apply(); app.vikey.ime.SpaceFeedback.play(ctx, 2, i); sndEnOpen = false }, leadingIcon = { if (spaceSndEn == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                        }
                    }
                }
            }
            HorizontalDivider(Modifier.padding(start = 16.dp))
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.visualizer, R.string.visualizer_tip, Modifier.weight(1f))
                    var vis by remember { mutableStateOf(prefs.getInt(Settings.VISUALIZER, 0)) }
                    var visOpen by remember { mutableStateOf(false) }
                    val visNames = listOf(stringResource(R.string.vis_off), stringResource(R.string.vis_bars), stringResource(R.string.vis_wave), stringResource(R.string.vis_particles), stringResource(R.string.vis_pulse))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { visOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(visNames[vis.coerceIn(0, 4)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(visOpen, { visOpen = false }) {
                            visNames.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { vis = i; prefs.edit().putInt(Settings.VISUALIZER, i).apply(); visOpen = false }, leadingIcon = { if (vis == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.visualizer_mode, R.string.visualizer_mode_tip, Modifier.weight(1f))
                    var md by remember { mutableStateOf(prefs.getInt(Settings.VISUALIZER_MODE, 0)) }
                    var mdOpen by remember { mutableStateOf(false) }
                    val mdNames = listOf(stringResource(R.string.vis_mode_default), stringResource(R.string.vis_mode_tkey))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { mdOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(mdNames[md.coerceIn(0, 1)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(mdOpen, { mdOpen = false }) {
                            mdNames.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { md = i; prefs.edit().putInt(Settings.VISUALIZER_MODE, i).apply(); mdOpen = false }, leadingIcon = { if (md == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                var seas by remember { mutableStateOf(prefs.getInt(Settings.VISUALIZER_SEASON, 0)) }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.visualizer_season, R.string.visualizer_season_tip, Modifier.weight(1f))
                    var seasOpen by remember { mutableStateOf(false) }
                    val seasNames = listOf(stringResource(R.string.season_auto), stringResource(R.string.vis_off), stringResource(R.string.vis_snow), stringResource(R.string.vis_confetti), stringResource(R.string.vis_fireworks_basic), stringResource(R.string.vis_blossom), stringResource(R.string.vis_fireworks_grand), stringResource(R.string.vis_fireworks_tkey))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { seasOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(seasNames[seas.coerceIn(0, 7)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(seasOpen, { seasOpen = false }) {
                            seasNames.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { seas = i; prefs.edit().putInt(Settings.VISUALIZER_SEASON, i).apply(); seasOpen = false }, leadingIcon = { if (seas == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                var seasStatus by remember { mutableStateOf(prefs.getBoolean(Settings.SEASON_STATUS, true)) }
                ToggleRow(R.string.typing_status, R.string.season_status_tip, seasStatus, enabled = seas >= 2) { seasStatus = it; prefs.edit().putBoolean(Settings.SEASON_STATUS, it).apply() }
                var fwOpen by remember { mutableStateOf(false) }
                Row(Modifier.fillMaxWidth().clickable { fwOpen = true }.padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.fest_title), Modifier.weight(1f))
                    Text(stringResource(FireworksStyles.nameRes(FireworksStyles.get(prefs))), Modifier.widthIn(max = 170.dp), color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, textAlign = androidx.compose.ui.text.style.TextAlign.End)
                    Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                if (fwOpen) FestivalScreen(prefs) { fwOpen = false }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.visualizer_layer, R.string.visualizer_layer_tip, Modifier.weight(1f))
                    var vl by remember { mutableStateOf(prefs.getInt(Settings.VISUALIZER_LAYER, 0)) }
                    var vlOpen by remember { mutableStateOf(false) }
                    val vlNames = listOf(stringResource(R.string.visualizer_layer_strip), stringResource(R.string.visualizer_layer_full), stringResource(R.string.visualizer_layer_above))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { vlOpen = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(vlNames[vl.coerceIn(0, 2)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(vlOpen, { vlOpen = false }) {
                            vlNames.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { vl = i; prefs.edit().putInt(Settings.VISUALIZER_LAYER, i).apply(); vlOpen = false }, leadingIcon = { if (vl == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                run {
                    val hk = SeasonalEffect.activeKey(java.util.Calendar.getInstance())
                    var dismissed by remember { mutableStateOf(hk != null && SeasonalEffect.dismissedToday(prefs, hk)) }
                    if (hk != null && prefs.getInt(Settings.VISUALIZER_SEASON, 0) == 0 && !dismissed) {
                        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(stringResource(R.string.season_today, Festivals.title(LocalContext.current, hk)), Modifier.weight(1f))
                            Text(stringResource(R.string.season_off_today), Modifier.clickable { SeasonalEffect.dismissToday(prefs, hk); dismissed = true }.padding(8.dp), color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                ToggleRow(R.string.number_row, R.string.number_row_tip, numberRow) { numberRow = it; save(Settings.NUMBER_ROW, it) }
                ToggleRow(R.string.dev_bar, R.string.dev_bar_tip, devBar) { devBar = it; save(Settings.DEV_BAR, it) }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.key_size, R.string.key_size_tip, Modifier.weight(1f))
                    var open by remember { mutableStateOf(false) }
                    val names = listOf("1", "2", "3", "4", "5")
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[keySize.coerceIn(0, 4)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { keySize = i; prefs.edit().putInt(Settings.KEY_SIZE, i).apply(); open = false }, leadingIcon = { if (keySize == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.side_key, R.string.side_key_tip, Modifier.weight(1f))
                    var open by remember { mutableStateOf(false) }
                    val names = listOf(stringResource(R.string.side_globe), stringResource(R.string.side_period), stringResource(R.string.side_settings), stringResource(R.string.side_notes))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[sideKey.coerceIn(0, 3)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { sideKey = i; prefs.edit().putInt(Settings.SPACE_SIDE_KEY, i).apply(); open = false }, leadingIcon = { if (sideKey == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.space_label, R.string.space_label_tip, Modifier.weight(1f))
                    var open by remember { mutableStateOf(false) }
                    val names = listOf("TKey", "Tiếng Việt / English")
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[spaceLabel.coerceIn(0, 1)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, { spaceLabel = i; prefs.edit().putInt(Settings.SPACE_LABEL, i).apply(); open = false }, leadingIcon = { if (spaceLabel == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Tip(R.string.one_hand, R.string.one_hand_tip, Modifier.weight(1f))
                    var open by remember { mutableStateOf(false) }
                    val names = listOf(stringResource(R.string.one_hand_off), stringResource(R.string.one_hand_left), stringResource(R.string.one_hand_right))
                    Box {
                        Row(Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }.background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f)).padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(names[oneHand.coerceIn(0, 2)], maxLines = 1)
                            Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(open, { open = false }) {
                            names.forEachIndexed { i, n ->
                                DropdownMenuItem({ Text(n) }, {
                                    oneHand = i
                                    val ed = prefs.edit(); ed.putInt(Settings.ONE_HAND, i); if (i != 0) ed.putInt(Settings.ONE_HAND_SIDE, i); ed.apply()
                                    open = false
                                }, leadingIcon = { if (oneHand == i) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) })
                            }
                        }
                    }
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                ToggleRow(R.string.double_space, R.string.double_space_tip, doubleSpace, last = true) { doubleSpace = it; save(Settings.DOUBLE_SPACE_PERIOD, it) }
            }
            Spacer(Modifier.height(16.dp))
        }
        item {
            SectionTitle(ctx.getString(R.string.m_notes_2))
            Card {
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_keep_adding_after_saving))
                        Text(ctx.getString(R.string.m_off_leave_to_the_notes_menu_after),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(notesStay, { notesStay = it; save(Settings.NOTES_STAY, it) })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_keep_clipboard_history))
                        Text(ctx.getString(R.string.m_keeps_what_you_copy_so_you_can_pas),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(clipHistory, { clipHistory = it; save(Settings.CLIP_HISTORY, it) })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_export_and_import_notes))
                        Text(ctx.getString(R.string.m_several_on_one_shared_file_only_on),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(exportNotes, { if (it || exportShortcuts || exportLearned) { exportNotes = it; save(Settings.EXPORT_NOTES, it) } })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_export_and_import_shortcuts))
                        Text(ctx.getString(R.string.m_at_least_one_must_stay_on),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(exportShortcuts, { if (it || exportNotes || exportLearned) { exportShortcuts = it; save(Settings.EXPORT_SHORTCUTS, it) } })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(ctx.getString(R.string.m_export_and_import_learned_words))
                        Text(ctx.getString(R.string.m_the_words_and_phrases_you_type_mos),
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(exportLearned, { if (it || exportNotes || exportShortcuts) { exportLearned = it; save(Settings.EXPORT_LEARNED, it) } })
                }
                HorizontalDivider(Modifier.padding(start = 16.dp))
                LinkRow(ctx.getString(R.string.export_to_file, whatLabel())) {
                    exportLauncher.launch(if (listOf(exportNotes, exportShortcuts, exportLearned).count { it } > 1) "tkey-backup.json" else if (exportNotes) "tkey-notes.json" else if (exportShortcuts) "tkey-shortcuts.json" else "tkey-learned.json")
                }
                LinkRow(ctx.getString(R.string.import_from_file, whatLabel())) { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }
            }
            Footer(ctx.getString(R.string.m_export_keeps_your_data_across_rein))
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
                AppLanguageRow(prefs)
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
            BuildNotesFooter()   // which build is running: one line per update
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
        Text(stringResource(title), Modifier.weight(1f, fill = false))   // the title gives way, so the (?) is never squeezed out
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
