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
import app.vikey.ime.UserWords

/** The words the keyboard learned, with a search box and a button to forget one word (the strip stops offering it). */
@Composable
fun LearnedWordsDialog(vi: Boolean, onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    remember { UserWords.install(ctx) }
    var query by remember { mutableStateOf("") }
    var version by remember { mutableIntStateOf(0) }
    val rows = remember(query, version) { UserWords.shared.list(query, 200) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(ctx.getString(R.string.l_learned_words_1, UserWords.shared.wordCount)) },
        text = {
            Column {
                OutlinedTextField(query, { query = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(ctx.getString(R.string.l_search)) })
                Spacer(Modifier.height(8.dp))
                if (rows.isEmpty()) {
                    Text(ctx.getString(R.string.l_no_words_yet), style = MaterialTheme.typography.bodySmall)
                } else {
                    LazyColumn(Modifier.heightIn(max = 360.dp)) {
                        items(rows, key = { it.first }) { (word, count) ->
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(word)
                                    Text(ctx.getString(R.string.l_typed_1_times, count), style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                TextButton({ UserWords.shared.remove(word); version++ }) { Text(ctx.getString(R.string.l_forget)) }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onDismiss) { Text(ctx.getString(R.string.i_done)) } }
    )
}
