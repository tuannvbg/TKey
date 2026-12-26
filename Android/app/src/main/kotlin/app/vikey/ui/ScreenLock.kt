package app.vikey.ui

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext

private fun Context.findActivity(): Activity? {
    var c: Context = this
    while (c is ContextWrapper) {
        if (c is Activity) return c
        c = c.baseContext
    }
    return null
}

/** The practice screens (Learn Vietnamese typing, the try-out room) need the height of an upright phone: sideways, the card
 *  hides behind the keyboard. On a screen under 600 dp on its smaller side they hold the phone upright while they are open and
 *  give the rotation back when they close. Tablets and foldables, which have room, turn freely. */
@Composable
fun PortraitOnSmallScreens() {
    val ctx = LocalContext.current
    val small = LocalConfiguration.current.smallestScreenWidthDp < 600
    DisposableEffect(small) {
        val activity = ctx.findActivity()
        val before = activity?.requestedOrientation
        if (small && activity != null) activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        onDispose { if (small && activity != null && before != null) activity.requestedOrientation = before }
    }
}
