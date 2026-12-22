package app.vikey.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import app.vikey.R
import app.vikey.ime.KeyboardTheme
import app.vikey.ime.KeyboardThemes
import app.vikey.ime.Settings

/** Picks the keyboard's colour theme: "Automatic" (follows the phone) and the fixed colour themes. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ThemeScreen(back: () -> Unit) {
    val ctx = LocalContext.current
    val prefs = remember { Settings.prefs(ctx) }
    var selected by remember { mutableStateOf(prefs.getString(Settings.KEYBOARD_THEME, KeyboardThemes.AUTO) ?: KeyboardThemes.AUTO) }
    androidx.activity.compose.BackHandler(onBack = back)
    fun choose(id: String) { selected = id; prefs.edit().putString(Settings.KEYBOARD_THEME, id).apply() }
    val entries: List<KeyboardTheme?> = listOf<KeyboardTheme?>(null) + KeyboardThemes.all   // null is "Automatic"
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).statusBarsPadding().navigationBarsPadding()) {
        TopAppBar(title = { Text(stringResource(R.string.theme_title)) }, navigationIcon = { IconButton(back) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background))
        LazyColumn(contentPadding = PaddingValues(16.dp)) {
            items(entries.chunked(2)) { row ->
                Row(Modifier.fillMaxWidth().padding(bottom = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    for (t in row) {
                        val id = t?.id ?: KeyboardThemes.AUTO
                        ThemeCard(t, selected == id, Modifier.weight(1f)) { choose(id) }
                    }
                    if (row.size == 1) Spacer(Modifier.weight(1f))
                }
            }
            item { Footer(stringResource(R.string.theme_note)) }
        }
    }
}

@Composable
private fun ThemeCard(theme: KeyboardTheme?, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    Column(modifier.clip(shape).background(MaterialTheme.colorScheme.surfaceVariant)
        .then(if (selected) Modifier.border(2.dp, brand, shape) else Modifier).clickable(onClick = onClick).padding(8.dp)) {
        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))) {
            if (theme == null) {   // Automatic: the stock light and dark side by side
                MiniKeys(KeyboardThemes.light, Modifier.weight(1f))
                MiniKeys(KeyboardThemes.dark, Modifier.weight(1f))
            } else MiniKeys(theme, Modifier.weight(1f))
        }
        Text((if (selected) "\u2713 " else "") + stringResource(theme?.name ?: R.string.theme_auto), Modifier.padding(top = 6.dp),
            style = MaterialTheme.typography.bodyMedium, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
    }
}

/** A small keyboard: two rows of keys in the theme's colours. */
@Composable
private fun MiniKeys(theme: KeyboardTheme, modifier: Modifier) {
    Column(modifier.background(Color(theme.background)).padding(8.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
        repeat(3) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(4) { Box(Modifier.weight(1f).height(14.dp).clip(RoundedCornerShape(3.dp)).background(Color(theme.key))) }
            }
        }
    }
}
