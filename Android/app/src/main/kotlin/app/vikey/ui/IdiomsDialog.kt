package app.vikey.ui

import androidx.compose.foundation.layout.*
import app.vikey.R
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.vikey.ime.Idioms

/** The idioms and phrases of the phrase cells: the built-in ones and the user's own. Search, add, delete (the user's own) or
 *  hide (built-in), and bring the hidden ones back. Same data as the "idioms" keys of the import/export file. */
@Composable
fun IdiomsDialog(vi: Boolean, onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    remember { Idioms.load(ctx) }
    var query by remember { mutableStateOf("") }
    var newText by remember { mutableStateOf("") }
    var editing by remember { mutableStateOf<String?>(null) }
    var version by remember { mutableIntStateOf(0) }
    val rows = remember(query, version) { Idioms.entries(query).take(300) }
    val canAdd = Idioms.valid(Idioms.norm(newText))
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(ctx.getString(R.string.i_idioms_and_phrases_1, Idioms.entries().size)) },
        text = {
            Column {
                OutlinedTextField(newText, { newText = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    label = { Text(ctx.getString(R.string.i_new_phrase_2_to_12_words)) })
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (editing != null) (ctx.getString(R.string.i_editing_a_phrase)) else (ctx.getString(R.string.i_type_the_whole_phrase)),
                        Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    if (editing != null) TextButton({ editing = null; newText = "" }) { Text(ctx.getString(R.string.i_cancel)) }
                    Button({
                        val old = editing
                        if (if (old != null) Idioms.replace(ctx, old, newText) else Idioms.add(ctx, newText)) { newText = ""; editing = null; version++ }
                    }, enabled = canAdd) { Text(if (editing != null) (ctx.getString(R.string.i_save)) else (ctx.getString(R.string.i_add))) }
                }
                HorizontalDivider(Modifier.padding(vertical = 6.dp))
                OutlinedTextField(query, { query = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(ctx.getString(R.string.i_search_the_list)) })
                Spacer(Modifier.height(4.dp))
                if (rows.isEmpty()) {
                    Text(ctx.getString(R.string.i_no_phrases), style = MaterialTheme.typography.bodySmall)
                } else {
                    LazyColumn(Modifier.heightIn(max = 260.dp)) {
                        items(rows, key = { it.first }) { (text, own) ->
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(text)
                                    if (own) Text(ctx.getString(R.string.i_yours), style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                TextButton({ newText = text; editing = text }) { Text(ctx.getString(R.string.i_edit)) }
                                TextButton({ Idioms.remove(ctx, text); if (editing == text) { editing = null; newText = "" }; version++ }) { Text(if (own) (ctx.getString(R.string.i_delete)) else (ctx.getString(R.string.i_hide))) }
                            }
                        }
                    }
                }
                if (Idioms.hiddenCount > 0) {
                    TextButton({ Idioms.restoreHidden(ctx); version++ }) {
                        Text(ctx.getString(R.string.i_show_the_1_hidden_phrases, Idioms.hiddenCount))
                    }
                }
            }
        },
        confirmButton = { TextButton(onDismiss) { Text(ctx.getString(R.string.i_done)) } }
    )
}
