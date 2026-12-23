package app.vikey.ui

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.vikey.R
import app.vikey.ime.AppLangLock
import app.vikey.ime.NotesStore

private data class LockRow(val label: String, val pkg: String)

/** The apps with an icon on the launcher (Android 11+ shows an app only these, see the manifest's queries). */
private fun lockApps(c: Context): List<LockRow> {
    val pm = c.packageManager
    val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
    val found = if (Build.VERSION.SDK_INT >= 33) pm.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0))
        else @Suppress("DEPRECATION") pm.queryIntentActivities(intent, 0)
    return found.map { LockRow(it.loadLabel(pm).toString(), it.activityInfo.packageName) }
        .filter { it.pkg != c.packageName }.distinctBy { it.pkg }
}

/** The apps where TKey holds one language: search, tap a row to go not held -> VI -> EN -> not held. Held ones come first. */
@Composable
fun AppLangLockDialog(onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    var query by remember { mutableStateOf("") }
    var version by remember { mutableIntStateOf(0) }
    val apps = remember { lockApps(ctx) }
    val locks = remember(version) { AppLangLock.all(ctx) }
    val rows = remember(query, version) {
        val known = apps.map { it.pkg }.toSet()
        val all = apps + locks.keys.filter { it !in known }.map { LockRow(it, it) }   // one that is held but not listed (removed, or no icon)
        val q = NotesStore.fold(query.trim())
        all.filter { q.isEmpty() || NotesStore.fold(it.label).contains(q) || it.pkg.contains(q) }
            .sortedWith(compareByDescending<LockRow> { it.pkg in locks }.thenBy { NotesStore.fold(it.label) })
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("${ctx.getString(R.string.lock_title)} (${locks.size})") },
        text = {
            Column {
                Text(ctx.getString(R.string.lock_hint), style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(query, { query = it }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(ctx.getString(R.string.lock_search)) })
                Spacer(Modifier.height(4.dp))
                if (rows.isEmpty()) {
                    Text(ctx.getString(R.string.lock_none), style = MaterialTheme.typography.bodySmall)
                } else {
                    LazyColumn(Modifier.heightIn(max = 300.dp)) {
                        items(rows, key = { it.pkg }) { app ->
                            val lang = locks[app.pkg]
                            Row(Modifier.fillMaxWidth().clickable { AppLangLock.set(ctx, app.pkg, AppLangLock.next(lang)); version++ },
                                verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f).padding(vertical = 6.dp)) {
                                    Text(app.label, maxLines = 1)
                                    Text(app.pkg, style = MaterialTheme.typography.bodySmall, maxLines = 1,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text(
                                    when (lang) { 1 -> "VI"; 0 -> "EN"; else -> "\u2014" },
                                    color = if (lang == null) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.primary,
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onDismiss) { Text(ctx.getString(R.string.i_done)) } }
    )
}
