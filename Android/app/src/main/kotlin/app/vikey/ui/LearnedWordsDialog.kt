package app.vikey.ui

import androidx.compose.foundation.layout.*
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
        title = { Text(if (vi) "Từ đã học (${UserWords.shared.wordCount})" else "Learned words (${UserWords.shared.wordCount})") },
        text = {
            Column {
                OutlinedTextField(query, { query = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(if (vi) "Tìm từ" else "Search") })
                Spacer(Modifier.height(8.dp))
                if (rows.isEmpty()) {
                    Text(if (vi) "Chưa có từ nào." else "No words yet.", style = MaterialTheme.typography.bodySmall)
                } else {
                    LazyColumn(Modifier.heightIn(max = 360.dp)) {
                        items(rows, key = { it.first }) { (word, count) ->
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(word)
                                    Text(if (vi) "gõ $count lần" else "typed $count times", style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                TextButton({ UserWords.shared.remove(word); version++ }) { Text(if (vi) "Xóa" else "Forget") }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onDismiss) { Text(if (vi) "Xong" else "Done") } }
    )
}
