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
        title = { Text(if (vi) "Thành ngữ, cụm từ (${Idioms.entries().size})" else "Idioms and phrases (${Idioms.entries().size})") },
        text = {
            Column {
                OutlinedTextField(newText, { newText = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    label = { Text(if (vi) "Cụm mới, từ 2 đến 12 từ" else "New phrase, 2 to 12 words") })
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(if (editing != null) (if (vi) "Đang sửa một cụm" else "Editing a phrase") else (if (vi) "Gõ cả cụm, ví dụ: mưa dầm thấm lâu" else "Type the whole phrase"),
                        Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    if (editing != null) TextButton({ editing = null; newText = "" }) { Text(if (vi) "Hủy" else "Cancel") }
                    Button({
                        val old = editing
                        if (if (old != null) Idioms.replace(ctx, old, newText) else Idioms.add(ctx, newText)) { newText = ""; editing = null; version++ }
                    }, enabled = canAdd) { Text(if (editing != null) (if (vi) "Lưu" else "Save") else (if (vi) "Thêm" else "Add")) }
                }
                HorizontalDivider(Modifier.padding(vertical = 6.dp))
                OutlinedTextField(query, { query = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(if (vi) "Tìm trong danh sách" else "Search the list") })
                Spacer(Modifier.height(4.dp))
                if (rows.isEmpty()) {
                    Text(if (vi) "Không có cụm nào." else "No phrases.", style = MaterialTheme.typography.bodySmall)
                } else {
                    LazyColumn(Modifier.heightIn(max = 260.dp)) {
                        items(rows, key = { it.first }) { (text, own) ->
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(text)
                                    if (own) Text(if (vi) "của anh" else "yours", style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                TextButton({ newText = text; editing = text }) { Text(if (vi) "Sửa" else "Edit") }
                                TextButton({ Idioms.remove(ctx, text); if (editing == text) { editing = null; newText = "" }; version++ }) { Text(if (own) (if (vi) "Xóa" else "Delete") else (if (vi) "Ẩn" else "Hide")) }
                            }
                        }
                    }
                }
                if (Idioms.hiddenCount > 0) {
                    TextButton({ Idioms.restoreHidden(ctx); version++ }) {
                        Text(if (vi) "Hiện lại ${Idioms.hiddenCount} cụm đã ẩn" else "Show the ${Idioms.hiddenCount} hidden phrases")
                    }
                }
            }
        },
        confirmButton = { TextButton(onDismiss) { Text(if (vi) "Xong" else "Done") } }
    )
}
