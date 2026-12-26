package app.vikey.ui

import android.content.Context
import app.vikey.R

/** What this build has, one line for each update, newest last. It shows under the about text in the settings, so anyone
 *  can tell which build is running when the version number is the same. Add a line with every update: the version here,
 *  the words as a string (bn_...) in every language, so the notes follow TKey's interface language. */
object BuildNotes {
    private val lines = listOf(
        "1.0.38" to R.string.bn_languages,
        "1.0.38" to R.string.bn_apps_off,
        "1.0.38" to R.string.bn_strip_wide,
        "1.0.38" to R.string.bn_strip_long,
        "1.0.38" to R.string.bn_strip_cut,
        "1.0.38" to R.string.bn_credits,
        "1.0.38" to R.string.bn_keyboard_language,
        "1.0.38" to R.string.bn_help_icons,
        "1.0.38" to R.string.bn_new_languages,
        "1.0.39" to R.string.bn_side_key,
        "1.0.39" to R.string.bn_macros,
        "1.0.39" to R.string.bn_trackpad_v,
        "1.0.39" to R.string.bn_incognito,
        "1.0.39" to R.string.bn_one_hand,
        "1.0.39" to R.string.bn_size_sound,
        "1.0.39" to R.string.bn_space_label,
        "1.0.40" to R.string.bn_app_language,
        "1.0.40" to R.string.bn_phrase_default,
        "1.0.41" to R.string.bn_case_tools,
        "1.0.41" to R.string.bn_remove_accents,
        "1.0.41" to R.string.bn_app_lock,
        "1.0.41" to R.string.bn_calc,
        "1.0.41" to R.string.bn_vni,
        "1.0.41" to R.string.bn_space_fb,
        "1.0.41" to R.string.bn_numrow_default,
        "1.0.42" to R.string.bn_fest_1,
        "1.0.42" to R.string.bn_fest_2,
        "1.0.42" to R.string.bn_fest_3,
        "1.0.42" to R.string.bn_fest_4,
        "1.0.42" to R.string.bn_season_effects,
        "1.0.42" to R.string.bn_festive,
        "1.0.42" to R.string.bn_hybrid,
        "1.0.42" to R.string.bn_learn,
        "1.0.42" to R.string.bn_smart,
        "1.0.42" to R.string.bn_status,
        "1.0.42" to R.string.bn_style_lang_choice,
        "1.0.42" to R.string.bn_room_trial,
        "1.0.42" to R.string.bn_style_vi,
        "1.0.42" to R.string.bn_learn_done,
        "1.0.42" to R.string.bn_practice_layout,
        "1.0.42" to R.string.bn_fest_status,
        "1.0.42" to R.string.bn_season_status,
    )
    fun text(c: Context): String = lines.joinToString("\n") { (version, id) -> "• $version · ${c.getString(id)}" }

    /** Only the lines of the newest version: what the settings show until the list is opened. */
    fun latest(c: Context): String {
        val v = lines.last().first
        return lines.filter { it.first == v }.joinToString("\n") { (version, id) -> "• $version · ${c.getString(id)}" }
    }
}
