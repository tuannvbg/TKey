package app.vikey.ui

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import app.vikey.R
import app.vikey.ime.FireworksStyles
import app.vikey.ime.VisualizerView

/** The fireworks styles, each with a live preview (always in English), and a radio to pick the one used on holidays. */
@Composable
fun FireworksStyleDialog(prefs: SharedPreferences, onDismiss: () -> Unit) {
    var sel by remember { mutableIntStateOf(FireworksStyles.get(prefs)) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.fw_pick_title)) },
        text = {
            Column {
                Text(stringResource(R.string.fw_pick_hint), style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                LazyColumn(Modifier.heightIn(max = 420.dp)) {
                    items(FireworksStyles.ids) { id ->
                        Column(Modifier.fillMaxWidth()
                            .clickable { sel = id; prefs.edit().putInt(FireworksStyles.KEY, id).apply() }
                            .padding(vertical = 6.dp)) {
                            if (id != FireworksStyles.RANDOM) {
                                AndroidView(
                                    factory = { c ->
                                        VisualizerView(c).apply {
                                            autoDemo = true
                                            greeting = "Happy New Year"
                                            bigText = "2027"
                                            season = FireworksStyles.season(id)
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(52.dp)
                                        .clip(RoundedCornerShape(10.dp)).background(Color.Black)
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                RadioButton(selected = sel == id, onClick = {
                                    sel = id; prefs.edit().putInt(FireworksStyles.KEY, id).apply()
                                })
                                Text(stringResource(FireworksStyles.nameRes(id)))
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(android.R.string.ok)) } }
    )
}
