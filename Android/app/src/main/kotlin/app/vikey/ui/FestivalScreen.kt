package app.vikey.ui

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import app.vikey.R
import app.vikey.ime.Festival
import app.vikey.ime.Festivals
import app.vikey.ime.FireworksStyles
import app.vikey.ime.SeasonalEffect
import app.vikey.ime.Settings
import app.vikey.ime.VisualizerView

/** A live preview of an effect on the keyboard's strip (the greeting and the year are always in English here). */
@Composable
private fun FxPreview(setup: VisualizerView.() -> Unit) {
    AndroidView(
        factory = { c -> VisualizerView(c).apply { autoDemo = true; setup() } },
        modifier = Modifier.fillMaxWidth().height(52.dp).clip(RoundedCornerShape(10.dp)).background(Color.Black)
    )
}

/** Festivals and fireworks, laid out like the theme picker: the fireworks styles, then each festival of the year with a
 *  preview and a switch. A new festival in [Festivals] shows up here by itself. */
@Composable
fun FestivalScreen(prefs: SharedPreferences, onBack: () -> Unit) {
    val ctx = LocalContext.current
    var sel by remember { mutableIntStateOf(FireworksStyles.get(prefs)) }
    Dialog(onDismissRequest = onBack, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) }
                    Text(stringResource(R.string.fest_title), style = MaterialTheme.typography.titleLarge)
                }
                LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item {
                        Column {
                            Text(stringResource(R.string.fw_pick_title), style = MaterialTheme.typography.titleMedium)
                            Text(stringResource(R.string.fw_pick_hint), style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    items(FireworksStyles.ids) { id ->
                        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.surface)
                            .clickable { sel = id; prefs.edit().putInt(FireworksStyles.KEY, id).apply() }.padding(10.dp)) {
                            if (id != FireworksStyles.RANDOM) {
                                FxPreview {
                                    greeting = "Happy New Year"; bigText = "2027"
                                    tone = 1
                                    season = FireworksStyles.season(id)
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = sel == id, onClick = { sel = id; prefs.edit().putInt(FireworksStyles.KEY, id).apply() })
                                Text(stringResource(FireworksStyles.nameRes(id)))
                            }
                        }
                    }
                    item {
                        Column(Modifier.padding(top = 8.dp)) {
                            Text(stringResource(R.string.fest_list), style = MaterialTheme.typography.titleMedium)
                            Text(stringResource(R.string.fest_hint), style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    items(Festivals.all, key = { it.id }) { f ->
                        var on by remember(f.id) { mutableStateOf(Festivals.isOn(prefs, f.id)) }
                        Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(MaterialTheme.colorScheme.surface).padding(10.dp)) {
                            key(sel) { FxPreview { applyFestival(f, prefs) } }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(Festivals.title(ctx, f.id), Modifier.weight(1f).padding(start = 4.dp))
                                Switch(checked = on, onCheckedChange = { on = it; Festivals.setOn(prefs, f.id, it) })
                            }
                            var st by remember(f.id) { mutableStateOf(Festivals.statusOn(prefs, f.id)) }
                            val canShow = on && prefs.getBoolean(Settings.TYPING_STATUS, true)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(stringResource(R.string.typing_status), Modifier.weight(1f).padding(start = 4.dp), style = MaterialTheme.typography.bodyMedium,
                                    color = if (canShow) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant)
                                Switch(checked = st, enabled = canShow, onCheckedChange = { st = it; Festivals.setStatusOn(prefs, f.id, it) })
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun VisualizerView.applyFestival(f: Festival, prefs: SharedPreferences) {
    greeting = SeasonalEffect.greeting(f.id, "en")
    greetingList = null   // a preview holds the greeting still
    bigText = if (f.showYear) "2027" else null
    tone = f.tone
    shapeTheme = f.shapeTheme
    zodiac = if (f.shapeTheme == 1) SeasonalEffect.zodiacEmoji(2027) else null
    season = FireworksStyles.resolve(f.season, prefs, f.shapesOK)
}
