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

/** One line to type: what it should become, and the keys that make it in Telex and in VNI. The targets are Vietnamese in
 *  every interface language; only the words around them are translated. Each pair is checked by Android/Tests/hybrid. */
private class Lesson(val target: String, val telex: String, val vni: String)

private val lessons = listOf(
    Lesson("ă", "aw", "a8"), Lesson("â", "aa", "a6"), Lesson("ê", "ee", "e6"), Lesson("ô", "oo", "o6"),
    Lesson("ơ", "ow", "o7"), Lesson("ư", "uw", "u7"), Lesson("đ", "dd", "d9"),
    Lesson("má", "mas", "ma1"), Lesson("mà", "maf", "ma2"), Lesson("mả", "mar", "ma3"), Lesson("mã", "max", "ma4"), Lesson("mạ", "maj", "ma5"),
    Lesson("tiếng", "tieengs", "tie6ng1"), Lesson("Việt", "Vieetj", "Vie6t5"), Lesson("Việt Nam", "Vieetj Nam", "Vie6t5 Nam"),
    Lesson("đường", "dduwowngf", "d9u7o7ng2"), Lesson("Xin chào", "Xin chaof", "Xin chao2"), Lesson("Cảm ơn", "Carm own", "Ca3m o7n"),
    Lesson("Chúc mừng năm mới", "Chucs muwngf nawm mowis", "Chuc1 mu7ng2 na8m mo7i1"),
)

/** Learn Vietnamese typing: pick Telex or VNI and type each line; the keys to press show under it. Practising needs a
 *  style that takes those keys: Telex + VNI takes both, so one tap can switch to it ([onStyle] saves it). */
@Composable
fun TypingLessonScreen(style: Int, onStyle: (Int) -> Unit, onRestoreStyle: (Int) -> Unit, onRoom: () -> Unit, onBack: () -> Unit) {
    val ctx = LocalContext.current
    PortraitOnSmallScreens()   // a small phone is held upright here: sideways there is no room for the card above the keyboard
    val startStyle = remember { style }   // leaving the lessons puts this typing style back
    DisposableEffect(Unit) {
        onDispose { onRestoreStyle(startStyle) }
    }
    var tab by remember { mutableIntStateOf(if (style == 3) 1 else 0) }   // 0 Telex, 1 VNI
    var index by remember { mutableIntStateOf(0) }
    var typed by remember { mutableStateOf("") }
    var cleared by remember { mutableIntStateOf(0) }   // lines where Clear was pressed
    var usedClear by remember { mutableStateOf(false) }
    var field by remember { mutableStateOf<EditText?>(null) }
    val tkeyOn = remember {
        android.provider.Settings.Secure.getString(ctx.contentResolver, android.provider.Settings.Secure.DEFAULT_INPUT_METHOD)
            ?.startsWith(ctx.packageName) == true
    }
    val lesson = lessons.getOrNull(index)
    val done = lesson != null && typed.trim() == lesson.target
    val onSurface = MaterialTheme.colorScheme.onSurface.toArgb()
    val muted = MaterialTheme.colorScheme.onSurfaceVariant.toArgb()
    val hintText = stringResource(R.string.learn_field_hint)
    fun imm() = ctx.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    fun focusField() { field?.let { it.requestFocus(); imm().showSoftInput(it, 0) } }
    fun restart() { index = 0; cleared = 0; usedClear = false; field?.setText("") }
    // the keyboard reads the typing style when an input starts: hide it and bring it back so the new style is the one it types with
    fun restartInput() { field?.let { f -> f.clearFocus(); imm().hideSoftInputFromWindow(f.windowToken, 0); f.postDelayed({ f.requestFocus(); imm().showSoftInput(f, 0) }, 250) } }
    LaunchedEffect(Unit) { onStyle(if (tab == 1) 3 else 0) }   // standard typing from the first line: plain Telex, or plain VNI if VNI was on
    LaunchedEffect(field) { field?.let { f -> f.postDelayed({ f.requestFocus(); imm().showSoftInput(f, 0) }, 200) } }

    Dialog(onDismissRequest = onBack, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
                    Text(stringResource(R.string.learn_title), style = MaterialTheme.typography.titleLarge)
                }
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item {
                        Text(stringResource(R.string.learn_intro), style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Telex", "VNI").forEachIndexed { i, name ->
                                val on = tab == i
                                Box(Modifier.clip(RoundedCornerShape(8.dp))
                                    .background(if (on) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
                                    .clickable { tab = i; onStyle(if (i == 1) 3 else 0); field?.setText(""); restartInput() }
                                    .padding(horizontal = 16.dp, vertical = 8.dp)) {
                                    Text(name, color = if (on) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                        fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                    item {
                        Text(stringResource(R.string.learn_standard_note), style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (!tkeyOn) item {
                        Text(stringResource(R.string.learn_need_tkey), color = MaterialTheme.colorScheme.error)
                    }
                    item {
                        Card {
                            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                if (lesson == null) {
                                    Text(stringResource(R.string.learn_finish), style = MaterialTheme.typography.titleMedium)
                                    Text(stringResource(R.string.learn_result, lessons.size - cleared, lessons.size), color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold)
                                    Text(stringResource(if (cleared == 0) R.string.learn_msg_top else R.string.learn_msg_ok))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button({ restart() }) { Text(stringResource(R.string.learn_restart)) }
                                        OutlinedButton({ onRoom() }) { Text(stringResource(R.string.smart_room_btn)) }
                                    }
                                } else {
                                    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text(stringResource(R.string.learn_progress, index + 1, lessons.size), style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                                        if (done) Text(stringResource(R.string.learn_good), color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold)
                                        else TextButton({ usedClear = true; field?.setText(""); focusField() }) { Text(stringResource(R.string.learn_again)) }
                                    }
                                    Text(stringResource(R.string.learn_type_this), style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text(lesson.target, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(stringResource(R.string.learn_keys) + ": ", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text(if (tab == 0) lesson.telex else lesson.vni, fontFamily = FontFamily.Monospace,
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
                                                    override fun afterTextChanged(s: Editable?) { typed = s?.toString() ?: "" }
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
                                            Button({
                                                if (usedClear) cleared += 1
                                                usedClear = false
                                                index += 1
                                                field?.setText("")
                                                focusField()
                                            }) { Text(stringResource(R.string.learn_next)) }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(stringResource(R.string.learn_marks), style = MaterialTheme.typography.labelLarge)
                            Text(if (tab == 0) "aa = â   ee = ê   oo = ô   aw = ă   ow = ơ   uw = ư   dd = đ"
                                 else "a6 = â   e6 = ê   o6 = ô   a8 = ă   o7 = ơ   u7 = ư   d9 = đ",
                                fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall)
                            Spacer(Modifier.height(4.dp))
                            Text(stringResource(R.string.learn_tones), style = MaterialTheme.typography.labelLarge)
                            Text(if (tab == 0) "s = á   f = à   r = ả   x = ã   j = ạ" else "1 = á   2 = à   3 = ả   4 = ã   5 = ạ",
                                fontFamily = FontFamily.Monospace, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
