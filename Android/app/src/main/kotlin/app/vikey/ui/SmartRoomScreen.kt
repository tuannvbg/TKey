package app.vikey.ui

import android.content.Context
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import app.vikey.R

/** One line of the try-out room: the words, and the keys for them with Auto-close marks on (no mark keys for iê, ươ, uô). Each
 *  pair is checked by Android/Tests/hybrid (style 10, 13 and 14). */
private class RoomLine(val target: String, val telex: String, val vni: String)

private val roomLines = listOf(
    RoomLine("tiếng", "tiengs", "tieng1"), RoomLine("việc", "viecj", "viec5"), RoomLine("nhiều", "nhieuf", "nhieu2"),
    RoomLine("rượu", "ruouj", "ruou5"), RoomLine("người", "nguoif", "nguoi2"), RoomLine("muốn", "muons", "muon1"),
    RoomLine("xuống", "xuongs", "xuong1"), RoomLine("cuộc", "cuocj", "cuoc5"), RoomLine("Việt Nam", "Vietj Nam", "Viet5 Nam"),
    RoomLine("Người Việt Nam yêu nước", "Nguoif Vietj Nam yeu nuocs", "Nguoi2 Viet5 Nam yeu nuoc1"),
)

/** The try-out room for Auto-close marks: type each line, get a score (the share of lines right), the time and the speed.
 *  It is open to everyone, also to people who type Telex or VNI well: it is an experiment and the feedback button is here. */
@Composable
fun SmartRoomScreen(style: Int, smartOn: Boolean, onStyle: (Int) -> Unit, onRestoreStyle: (Int) -> Unit, onSmart: () -> Unit, onFeedback: () -> Unit, onLearn: () -> Unit, onBack: () -> Unit) {
    val ctx = LocalContext.current
    PortraitOnSmallScreens()   // a small phone is held upright here: sideways there is no room for the card above the keyboard
    val startStyle = remember { style }   // the room may change the typing style for the demo; leaving it puts this one back
    DisposableEffect(Unit) {   // the room turns Auto-close marks on for itself only
        val trialPrefs = app.vikey.ime.Settings.prefs(ctx)
        trialPrefs.edit().putBoolean(app.vikey.ime.Settings.SMART_TRIAL, true).putInt(app.vikey.ime.Settings.TRIAL_STYLE, startStyle).apply()
        onDispose {
            trialPrefs.edit().putBoolean(app.vikey.ime.Settings.SMART_TRIAL, false).remove(app.vikey.ime.Settings.TRIAL_STYLE).apply()
            onRestoreStyle(startStyle)
        }
    }
    val turnOnLabel = stringResource(R.string.room_turn_on_named, stringResource(R.string.smart_marks).replace(Regex("\\s*[（(].*$"), ""))
    var tab by remember { mutableIntStateOf(if (style == 3) 1 else 0) }   // 0 Telex, 1 VNI
    var index by remember { mutableIntStateOf(0) }
    var typed by remember { mutableStateOf("") }
    var right by remember { mutableIntStateOf(0) }
    var startMs by remember { mutableLongStateOf(0L) }
    var endMs by remember { mutableLongStateOf(0L) }
    var field by remember { mutableStateOf<EditText?>(null) }
    val tkeyOn = remember {
        android.provider.Settings.Secure.getString(ctx.contentResolver, android.provider.Settings.Secure.DEFAULT_INPUT_METHOD)
            ?.startsWith(ctx.packageName) == true
    }
    val usable = if (tab == 0) style != 3 else (style == 3 || style == 4)
    val line = roomLines.getOrNull(index)
    val done = line != null && typed.trim() == line.target
    val onSurface = MaterialTheme.colorScheme.onSurface.toArgb()
    val muted = MaterialTheme.colorScheme.onSurfaceVariant.toArgb()
    val hintText = stringResource(R.string.learn_field_hint)
    fun imm() = ctx.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    // the keyboard reads the typing style when an input starts: hide it and bring it back so the new style is the one it types with
    fun restartInput() { field?.let { f -> f.clearFocus(); imm().hideSoftInputFromWindow(f.windowToken, 0); f.postDelayed({ f.requestFocus(); imm().showSoftInput(f, 0) }, 250) } }
    fun focusField() { field?.let { it.requestFocus(); imm().showSoftInput(it, 0) } }
    LaunchedEffect(field) { field?.let { f -> f.postDelayed({ f.requestFocus(); imm().showSoftInput(f, 0) }, 200) } }
    fun next(correct: Boolean) {
        if (correct) right += 1
        index += 1
        field?.setText("")
        if (index >= roomLines.size) endMs = System.currentTimeMillis() else focusField()
    }
    fun restart() { index = 0; right = 0; startMs = 0L; endMs = 0L; field?.setText("") }

    Dialog(onDismissRequest = onBack, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
                    Text(stringResource(R.string.room_title), style = MaterialTheme.typography.titleLarge)
                }
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item {
                        Text(stringResource(R.string.room_intro), style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(stringResource(R.string.smart_warn), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                            OutlinedButton({ onLearn() }) { Text(stringResource(R.string.smart_learn_btn)) }
                        }
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Telex", "VNI").forEachIndexed { i, name ->
                                val on = tab == i
                                Box(Modifier.clip(RoundedCornerShape(8.dp))
                                    .background(if (on) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
                                    .clickable {
                                        tab = i; field?.setText("")
                                        val need = if (i == 1) 3 else 0   // plain VNI, or plain Telex: one tap, as in the lessons
                                        val fits = if (i == 1) (style == 3 || style == 4) else style != 3
                                        if (!fits) { onStyle(need); restartInput() }
                                    }
                                    .padding(horizontal = 16.dp, vertical = 8.dp)) {
                                    Text(name, color = if (on) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                    if (!smartOn) item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(stringResource(R.string.room_trial_note), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Button({
                                onSmart()
                                field?.let { it.clearFocus(); imm().hideSoftInputFromWindow(it.windowToken, 0) }
                            }) { Text(turnOnLabel) }
                        }
                    }
                    if (!usable) item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(stringResource(R.string.learn_switch_msg), color = MaterialTheme.colorScheme.error)
                            Button({
                                onStyle(4)
                                field?.let { it.clearFocus(); imm().hideSoftInputFromWindow(it.windowToken, 0) }
                            }) { Text(stringResource(R.string.learn_switch_btn)) }
                        }
                    }
                    if (!tkeyOn) item {
                        Text(stringResource(R.string.learn_need_tkey), color = MaterialTheme.colorScheme.error)
                    }
                    item {
                        Card {
                            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (line == null) {
                                    val seconds = if (startMs == 0L) 0 else ((endMs - startMs).coerceAtLeast(1000L) / 1000L).toInt()
                                    val score = right * 100 / roomLines.size
                                    val chars = roomLines.sumOf { it.target.length } * right / roomLines.size
                                    val perMinute = if (seconds > 0) chars * 60 / seconds else 0
                                    val stars = if (score >= 90) 3 else if (score >= 60) 2 else if (score > 0) 1 else 0
                                    Text("★".repeat(stars) + "☆".repeat(3 - stars), style = MaterialTheme.typography.headlineMedium,
                                        color = MaterialTheme.colorScheme.primary)
                                    Text(stringResource(R.string.room_result, score), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                                    Text(stringResource(R.string.room_summary, right, roomLines.size, seconds, perMinute),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    if (!smartOn) {
                                        Text(stringResource(R.string.room_like_msg), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                                        Button({ onSmart() }) { Text(turnOnLabel) }
                                    }
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button({ restart() }) { Text(stringResource(R.string.room_again)) }
                                        OutlinedButton({ onFeedback() }) { Text(stringResource(R.string.send_feedback)) }
                                    }
                                } else {
                                    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text(stringResource(R.string.learn_progress, index + 1, roomLines.size), style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                                        if (done) Text(stringResource(R.string.learn_good), color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold)
                                        else TextButton({ field?.setText(""); focusField() }) { Text(stringResource(R.string.learn_again)) }
                                    }
                                    Text(stringResource(R.string.learn_type_this), style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(line.target, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(stringResource(R.string.learn_keys) + ": ", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(if (tab == 0) line.telex else line.vni, fontFamily = FontFamily.Monospace,
                                            fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                                    }
                                    // the field and its button on one line: the button stays above the keyboard
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                    AndroidView(
                                        factory = { c ->
                                            EditText(c).apply {
                                                inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
                                                setSingleLine(true)
                                                textSize = 22f
                                                hint = hintText
                                                setTextColor(onSurface)
                                                setHintTextColor(muted)
                                                addTextChangedListener(object : TextWatcher {
                                                    override fun afterTextChanged(s: Editable?) {
                                                        typed = s?.toString() ?: ""
                                                        if (startMs == 0L && typed.isNotEmpty()) startMs = System.currentTimeMillis()
                                                    }
                                                    override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
                                                    override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
                                                })
                                                field = this
                                            }
                                        },
                                        modifier = Modifier.weight(1f)
                                    )
                                        if (done) {
                                            Spacer(Modifier.width(8.dp))
                                            Button({ next(true) }) { Text(stringResource(R.string.learn_next)) }
                                        } else {
                                            Spacer(Modifier.width(8.dp))
                                            OutlinedButton({ next(false) }) { Text(stringResource(R.string.room_skip)) }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
