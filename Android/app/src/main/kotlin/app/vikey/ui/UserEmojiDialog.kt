package app.vikey.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.vikey.ime.EmojiIndex
import app.vikey.ime.UserEmoji

/** The user's own emoji for words: search, add (pick the emoji by searching its name), change and delete. Same data as the JSON file. */
@Composable
fun UserEmojiDialog(vi: Boolean, onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    remember { UserEmoji.load(ctx) }
    var query by remember { mutableStateOf("") }
    var word by remember { mutableStateOf("") }
    var emojiQuery by remember { mutableStateOf("") }
    var picked by remember { mutableStateOf("") }
    var version by remember { mutableIntStateOf(0) }
    val rows = remember(query, version) { UserEmoji.list(query) }
    val choices = remember(emojiQuery) {
        if (emojiQuery.isBlank()) emptyList() else EmojiIndex.get(ctx).search(emojiQuery, 24).map { it.char }
    }
    val canAdd = UserEmoji.validKey(UserEmoji.norm(word)) && picked.isNotEmpty()
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (vi) "Emoji riêng (${UserEmoji.count})" else "My emoji (${UserEmoji.count})") },
        text = {
            Column {
                OutlinedTextField(word, { word = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    label = { Text(if (vi) "Từ hoặc cụm hai từ" else "Word or two words") })
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(emojiQuery, { emojiQuery = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    label = { Text(if (vi) "Tìm emoji theo tên (vd: bão, mèo)" else "Find the emoji by name") })
                if (choices.isNotEmpty()) {
                    LazyRow {
                        items(choices) { e ->
                            TextButton({ picked = e }) { Text(e, fontSize = 26.sp) }
                        }
                    }
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (picked.isEmpty()) (if (vi) "Chưa chọn emoji" else "No emoji picked") else (if (vi) "Đã chọn: " else "Picked: ") + picked,
                        Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    Button({
                        if (UserEmoji.put(ctx, word, picked)) { word = ""; picked = ""; emojiQuery = ""; version++ }
                    }, enabled = canAdd) { Text(if (vi) "Lưu" else "Save") }
                }
                HorizontalDivider(Modifier.padding(vertical = 6.dp))
                OutlinedTextField(query, { query = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(if (vi) "Tìm trong danh sách" else "Search the list") })
                Spacer(Modifier.height(4.dp))
                if (rows.isEmpty()) {
                    Text(if (vi) "Chưa có emoji riêng nào." else "No emoji of your own yet.", style = MaterialTheme.typography.bodySmall)
                } else {
                    LazyColumn(Modifier.heightIn(max = 240.dp)) {
                        items(rows, key = { it.first }) { (w, e) ->
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Text(e, fontSize = 24.sp)
                                Spacer(Modifier.width(12.dp))
                                Text(w, Modifier.weight(1f))
                                TextButton({ word = w; picked = e }) { Text(if (vi) "Sửa" else "Edit") }
                                TextButton({ UserEmoji.remove(ctx, w); version++ }) { Text(if (vi) "Xóa" else "Delete") }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onDismiss) { Text(if (vi) "Xong" else "Done") } }
    )
}
