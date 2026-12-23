package app.vikey.ime

import android.app.LocaleManager
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Build
import android.os.LocaleList

/** The language the keyboard speaks: the one chosen for TKey in the phone's per-app language settings (Android 13+), if
 *  there is one, else the phone's. Resources.getSystem() can't tell the two apart: once a per-app language is set it
 *  follows that language in this process, so the keyboard spoke two languages at once (notes tabs in the phone's,
 *  the rest in the app's). Asking the LocaleManager gives the same answer on every call.
 *  Android 12 and older have no per-app language: TKey keeps the choice itself (Settings.APP_LANGUAGE). */
object UiLocale {
    fun locales(c: Context): LocaleList {
        if (Build.VERSION.SDK_INT >= 33) {
            val app = (c.getSystemService(Context.LOCALE_SERVICE) as? LocaleManager)?.applicationLocales
            if (app != null && !app.isEmpty) return app
        } else {
            val tag = Settings.prefs(c).getString(Settings.APP_LANGUAGE, "") ?: ""
            if (tag.isNotEmpty()) return LocaleList.forLanguageTags(tag)
        }
        return Resources.getSystem().configuration.locales
    }

    fun language(c: Context): String = locales(c).get(0).language

    fun string(c: Context, id: Int, vararg a: Any): String {
        val cfg = Configuration(c.resources.configuration); cfg.setLocales(locales(c))
        val ctx = c.createConfigurationContext(cfg)
        return if (a.isEmpty()) ctx.getString(id) else ctx.getString(id, *a)
    }

    /** The context an activity of the app uses (attachBaseContext): TKey's own language on Android 12 and older. */
    fun wrap(base: Context): Context {
        if (Build.VERSION.SDK_INT >= 33) return base
        val tag = Settings.prefs(base).getString(Settings.APP_LANGUAGE, "") ?: ""
        if (tag.isEmpty()) return base
        val cfg = Configuration(base.resources.configuration)
        cfg.setLocales(LocaleList.forLanguageTags(tag))
        return base.createConfigurationContext(cfg)
    }
}
