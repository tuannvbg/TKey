package app.vikey.ime

import android.content.SharedPreferences
import app.vikey.R

/** The fireworks style the user picked for holidays (the picker with live previews is in the settings). */
object FireworksStyles {
    const val KEY = "FireworksStyle"
    const val RANDOM = 5
    val ids = listOf(0, 1, 2, 3, 4, 5)

    fun get(p: SharedPreferences): Int = p.getInt(KEY, 0).coerceIn(0, 5)

    fun season(id: Int): VisualizerView.Season = when (id) {
        1 -> VisualizerView.Season.FIREWORKS
        2 -> VisualizerView.Season.FIREWORKS_GRAND
        3 -> VisualizerView.Season.FIREWORKS_SHAPES
        4 -> VisualizerView.Season.FIREWORKS_TYPING
        else -> VisualizerView.Season.FIREWORKS_TKEY
    }

    fun nameRes(id: Int): Int = when (id) {
        1 -> R.string.vis_fireworks_basic
        2 -> R.string.vis_fireworks_grand
        3 -> R.string.fw_style_shapes
        4 -> R.string.fw_style_typing
        5 -> R.string.fw_style_random
        else -> R.string.vis_fireworks_tkey
    }

    /** The calendar asks for the holiday fireworks (the TKey style is that marker): give the style the user picked. */
    fun resolve(s: VisualizerView.Season, p: SharedPreferences, shapesOK: Boolean = true): VisualizerView.Season {
        if (s != VisualizerView.Season.FIREWORKS_TKEY) return s
        val id = get(p)
        val r = if (id == RANDOM) season((0..4).random()) else season(id)
        // hearts and stars do not belong on a solemn day: it gets the TKey fireworks instead
        return if (r == VisualizerView.Season.FIREWORKS_SHAPES && !shapesOK) VisualizerView.Season.FIREWORKS_TKEY else r
    }
}
