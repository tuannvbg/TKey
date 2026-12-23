package app.vikey.ui

import android.content.Context
import android.content.ContextWrapper
import android.content.SharedPreferences
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.UnfoldMore
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import app.vikey.R
import app.vikey.ime.Settings
import java.util.Locale

/** Android 12 and older have no per-app language setting (Android 13+ opens the system one, see MainScreen): TKey keeps
 *  the choice itself in Settings.APP_LANGUAGE. UiLocale reads it for the keyboard and the notes/shortcut boxes, the
 *  activities through UiLocale.wrap; choosing one recreates the screen. Nothing is drawn on Android 13+. */
@Composable
fun AppLanguageRow(prefs: SharedPreferences) {
    if (Build.VERSION.SDK_INT >= 33) return
    val ctx = LocalContext.current
    var open by remember { mutableStateOf(false) }
    var chosen by remember { mutableStateOf(prefs.getString(Settings.APP_LANGUAGE, "") ?: "") }
    val tags = listOf("", "en", "vi", "be", "cs", "de", "fr", "hi", "ja", "km", "ko", "lo", "ru", "ta", "uk", "zh")
    val system = stringResource(R.string.applang_system)
    fun nameOf(tag: String): String =
        if (tag.isEmpty()) system else Locale(tag).let { l -> l.getDisplayLanguage(l).replaceFirstChar { it.uppercase(l) } }
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(stringResource(R.string.app_language), Modifier.weight(1f))
        Box {
            Row(
                Modifier.clip(RoundedCornerShape(8.dp)).clickable { open = true }
                    .background(MaterialTheme.colorScheme.onSurface.copy(alpha = 0.06f))
                    .padding(start = 12.dp, end = 6.dp, top = 6.dp, bottom = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(nameOf(chosen), maxLines = 1)
                Icon(Icons.Outlined.UnfoldMore, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                tags.forEach { tag ->
                    DropdownMenuItem(
                        text = { Text(nameOf(tag)) },
                        onClick = {
                            open = false
                            if (tag != chosen) {
                                chosen = tag
                                prefs.edit().putString(Settings.APP_LANGUAGE, tag).apply()
                                ctx.findActivity()?.recreate()
                            }
                        },
                        leadingIcon = { if (chosen == tag) Icon(Icons.Outlined.Check, null) else Spacer(Modifier.size(24.dp)) }
                    )
                }
            }
        }
    }
    HorizontalDivider(Modifier.padding(start = 16.dp))
}

private fun Context.findActivity(): android.app.Activity? {
    var c: Context = this
    while (c is ContextWrapper) { if (c is android.app.Activity) return c; c = c.baseContext }
    return null
}
