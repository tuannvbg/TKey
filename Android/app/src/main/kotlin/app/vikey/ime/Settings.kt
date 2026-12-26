package app.vikey.ime

import android.content.Context
import android.content.SharedPreferences

/** Settings the app writes and the keyboard reads (same keys as the Mac and iOS apps). */
object Settings {
    const val AUTO_SWITCH = "AutoSwitchByTyping"
    const val PAUSE_AFTER_MANUAL = "PauseAutoAfterManual"
    const val MODERN_ORTHOGRAPHY = "ModernOrthography"
    const val TELEX_STYLE = "TelexStyle"   // Int: 0 Telex, 1 Simple Telex 1, 2 Simple Telex 2 (D56), 3 VNI, 4 Telex + VNI
    const val TYPING_STATUS = "TypingStatus"   // true: a line at the keyboard's top left says which typing style is on; on by default
    const val SMART_MARKS = "SmartMarks"   // true: ê, ươ and uô close by themselves (tiengs gives tiếng); an experiment, off by default
    const val SMART_TRIAL = "SmartTrial"   // true only while the try-out room is open; set by the room, never by the user
    const val TRIAL_STYLE = "TrialStyleBackup"   // Int: the typing style to put back when the try-out room closes (the room may change it for the demo); absent when no room is open
    const val SEASON_STATUS = "SeasonStatus"   // true: the typing-style line also shows under an effect the user picked (season row); on by default
    const val SPELLING = "Spelling"
    const val RESTORE_IF_INVALID = "RestoreIfInvalidWord"
    const val ENGLISH_FOR_WEB_FIELDS = "EnglishForWebFields"
    const val SUGGEST_IN_WEB = "SuggestInWebFields"   // true: suggestions, auto-correct and learning also work in fields that ask the keyboard not to (browsers, web pages); off by default
    const val EMOJI_SIZE = "EmojiGridSize"   // Int: 0 Vikey (original grid: 6-7 columns), 1 TKey (big emoji that grow with the keyboard height)
    const val AUTO_CAPITALIZE = "AutoCapitalize"
    const val DOUBLE_SPACE_PERIOD = "DoubleSpacePeriod"
    const val HAPTICS = "Haptics"
    const val DIAGNOSTICS = "KeyboardDiagnostics"
    const val SUGGESTIONS = "Suggestions"
    const val AUTO_CORRECT = "AutoCorrect"
    const val LANGUAGE = "Language"
    const val STYLE_SWITCH_VI = "StyleSwitchVi"
    const val DID_ONBOARD = "didOnboard"
    const val EMOJI_TONE = "emojiTone"
    const val CLIP_HISTORY = "ClipHistory"   // keep a history of what the user copies (for the clipboard tab)
    const val NOTES_STAY = "NotesStayAfterSave"   // true: after saving a new note stay in the box to add more
    const val EXPORT_NOTES = "ExportNotes"   // export/import includes the notes
    const val EXPORT_SHORTCUTS = "ExportShortcuts"   // export/import includes the shortcuts
    const val NUMBER_ROW = "NumberRow"   // a row of digits above the letters
    const val KEYBOARD_THEME = "KeyboardTheme"   // a KeyboardThemes id, or "auto" (follow the system)
    const val LEARN_WORDS = "LearnWords"   // learn the words typed, for the strip (UserWords); stays on the device
    const val RESPECT_INCOGNITO = "RespectIncognito"   // where an app asks keyboards not to learn (a private browser tab), TKey stops learning there; off by default
    const val ONE_HAND = "OneHand"   // Int: the keyboard shrunk to one side for one hand. 0 off (default), 1 left, 2 right
    const val ONE_HAND_SIDE = "OneHandSide"   // Int: the side it takes when turned on by holding the emoji key (1 left, default; 2 right)
    const val KEY_SIZE = "KeyboardSize"   // Int 0..4: the keys' height, 2 (the middle) is the default
    const val KEY_SOUND = "KeySound"   // the system key click with each key, as well as the vibration (with vibration off it always plays)
    const val SPACE_FEEDBACK = "SpaceFeedback"   // 0 off, 1 vibrate, 2 sound, 3 both (space bar only)
    const val SPACE_SOUND = "SpaceSound"   // which sound the space bar plays, 0..5
    const val SPACE_SOUND_EN = "SpaceSoundEn"
    const val VISUALIZER = "Visualizer"            // 0 off, 1 bars, 2 wave, 3 particles, 4 pulse
    const val VISUALIZER_THEME = "VisualizerTheme" // 0 neon, 1 sunset, 2 ocean, 3 rainbow
    const val VISUALIZER_MODE = "VisualizerMode"   // 0 default, 1 tkey
    const val VISUALIZER_SEASON = "VisualizerSeason"   // 0 auto, 1 off, 2 snow, 3 confetti, 4 fireworks, 5 blossom
    const val VISUALIZER_LAYER = "VisualizerLayer"   // 0 suggestion strip, 1 full keyboard, 2 above keyboard
    // am phim cach khi go English
    const val SPACE_LABEL = "SpaceLabel"   // Int: the name on the space bar. 0 TKey (default), 1 the typing language (Tiếng Việt / English)
    const val EXPORT_LEARNED = "ExportLearned"   // export/import includes the learned words
    const val PHRASE_SUGGEST = "PhraseSuggest"   // while a word is typed, the strip offers it with the word that often follows ("bão táp"); on by default
    const val STRIP_SETTINGS = "StripSettingsButton"   // a gear at the strip's right end opens TKey's settings; on by default
    const val EMOJI_SUGGEST = "EmojiSuggest"   // the strip's third cell offers an emoji for the word just typed
    const val EMOJI_SEARCH = "EmojiBySearch"   // true: any word brings up the emoji the emoji search finds for it (Laban Key); false: only chat words and whole emoji names
    const val SPACE_SIDE_KEY = "SpaceSideKey"   // Int: the key left of the space bar. 0 switch keyboard (default), 1 period, 2 TKey's settings, 3 notes
    const val EMOJI_REPLACE = "EmojiReplaceWord"   // true: a tap swaps the word for the emoji; false: the emoji goes in after the word
    const val APP_LANGUAGE = "AppLanguage"   // String: TKey's own language on Android 12 and older (a language tag; empty: the phone's). Android 13+ has the system per-app language.
    const val CALC_HINTS = "CalcHints"   // true: a sum that cannot be worked out (5=, 1/0=) gets a message on the strip saying why; off by default (no message)
    const val DEV_BAR = "DevBar"   // true: a row of developer keys (Esc, Tab, Ctrl, arrows, / - |) above the keys; off by default
    const val TYPING_FEEL = "TypingFeel"   // Int 0..4: how hard each key tap vibrates; 2 (the middle, default) is the phone's own tick
    /** The app's hidden menu: "review:<time>" shows the review nudge the next time the keyboard opens. */
    const val DEBUG_NUDGE = "DebugNudge"

    val defaults = mapOf(
        NUMBER_ROW to true,
        AUTO_SWITCH to true, TYPING_STATUS to true, PAUSE_AFTER_MANUAL to true, MODERN_ORTHOGRAPHY to true, SPELLING to true,
        RESTORE_IF_INVALID to true, ENGLISH_FOR_WEB_FIELDS to true, SUGGEST_IN_WEB to false, PHRASE_SUGGEST to true, STRIP_SETTINGS to true, AUTO_CAPITALIZE to true, DOUBLE_SPACE_PERIOD to true,
        NOTES_STAY to true, EXPORT_NOTES to true, EXPORT_SHORTCUTS to true, CLIP_HISTORY to true, EMOJI_SUGGEST to true, EMOJI_SEARCH to true, EMOJI_REPLACE to false, HAPTICS to true, DIAGNOSTICS to false, SUGGESTIONS to true, AUTO_CORRECT to true, LEARN_WORDS to true, RESPECT_INCOGNITO to false, KEY_SOUND to false, EXPORT_LEARNED to true,
    )

    fun prefs(c: Context): SharedPreferences = c.getSharedPreferences("vikey", Context.MODE_PRIVATE)
    fun bool(c: Context, key: String) = prefs(c).getBoolean(key, defaults[key] ?: false)
}
