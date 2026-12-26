package app.vikey.ime

import android.content.Context
import android.content.res.Configuration
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.MotionEvent
import android.view.View
import androidx.core.content.ContextCompat
import app.vikey.R
import kotlin.math.hypot
import kotlin.math.max

/** What a key does. */
sealed class KeyKind {
    data class Char(val c: String) : KeyKind()     // inserts this (letters stored lowercase; a longer string types every character)
    object Shift : KeyKind(); object Backspace : KeyKind(); object Space : KeyKind(); object Return : KeyKind()
    object Globe : KeyKind(); object Language : KeyKind(); object Emoji : KeyKind()
    object SideSettings : KeyKind(); object SideNotes : KeyKind()   // the key beside the space bar when the user picks TKey's settings or the notes for it
    data class Layer(val l: KeyboardView.Layer) : KeyKind()
}

/** One cell of the suggestion strip: a word for the one being typed, or a next word after a space. */
data class Suggestion(val text: String, val quoted: Boolean = false, val highlighted: Boolean = false, val kind: Kind = Kind.WORD, val dim: Int = 0) {   // dim: characters at the start drawn lighter (the word already typed, in a phrase)
    enum class Kind { WORD, NEXT, EMOJI, PHRASE, TOOL, NOTE }   // PHRASE: the word being typed and the one that often follows it ("bão táp")
}

/**
 * The iOS 26.5 system keyboard, measured on iOS (iPhone 17 Pro 402 pt, Pro Max 440 pt) and copied in dp: key 43 tall
 * (45 on Pro Max-size phones), rows 54 apart (56), 6 gaps, the side margin and the gaps fixed, the function keys
 * growing with the width, a 44 strip on top with the VI/EN element in its corner. One canvas, handling its own
 * touches, so fast typing between keys never gets lost. Port of iOS/Keyboard/KeyboardView.swift.
 */
class KeyboardView(ctx: Context) : View(ctx) {
    enum class Layer { LETTERS, NUMBERS, SYMBOLS, NUMPAD }   // NUMPAD: number, phone and decimal fields
    enum class Shift { OFF, ON, LOCKED }
    /** The text field's kind, like iOS's UIKeyboardType: email and web fields get @ and . keys, number fields a pad. */
    enum class Field { DEFAULT, EMAIL, URL, NUMBER_PAD, PHONE_PAD, DECIMAL_PAD, NUMBERS_PUNCTUATION }

    interface Listener {
        fun keyboardDidTap(kind: KeyKind)
        fun keyboardInsertAlternate(text: String)
        fun keyboardBackspaceRepeat(count: Int)
        fun keyboardMoveCursor(by: Int)
        fun keyboardMoveCursorLines(by: Int) {}   // cursor mode, sliding up (negative) or down: lines
        fun keyboardCursorModeEnded()
        fun keyboardPickSuggestion(index: Int)
        fun keyboardGlobeHold()
        /** The emoji key held: one-handed mode on or off. */
        fun keyboardOneHand() {}
        /** The gear at the strip's right end. */
        fun keyboardOpenSettings() {}
    }

    var listener: Listener? = null
    var layer: Layer = Layer.LETTERS
        set(v) { if (field != v) { field = v; rebuild() } }
    var shift: Shift = Shift.OFF
        set(v) { if (field != v) { field = v; invalidate() } }
    var dark = false
        set(v) { if (field != v) { field = v; mark.dark = v; nudge.dark = v; mark.keyFill = keyColor; invalidate() } }
    /** The chosen colour theme; null follows the system's light or dark mode with the stock colours. */
    var theme: KeyboardTheme? = null
        set(v) { if (field !== v) { field = v; mark.keyFill = keyColor; invalidate() } }
    var showsGlobe = false
        set(v) { if (field != v) { field = v; rebuild() } }
    /** The key beside the space bar (Settings.SPACE_SIDE_KEY): 0 switch keyboard, 1 period, 2 TKey's settings, 3 notes. */
    var sideKey = 0
        set(v) { if (field != v) { field = v; rebuild() } }
    var fieldType = Field.DEFAULT
        set(v) { if (field != v) { field = v; rebuild() } }
    /** The decimal pad's separator. */
    var decimalSeparator = "."
    /** The number pad keeps a Return key (a column on the right) when the field has an action: Android apps don't add
     *  a Done bar above the pad the way iOS apps do. */
    var numpadReturn = false
        set(v) { if (field != v) { field = v; if (layer == Layer.NUMPAD) rebuild() } }
    /** Emoji search: Return is a green checkmark ("done searching"), like the system keyboard (Tony). */
    var returnIsDone = false
        set(v) { if (field != v) { field = v; invalidate() } }
    var languageTitle = "TKey"   // the name on the space bar
        set(v) { if (field != v) { field = v; invalidate() } }
    var languageShort = "VI"
        set(v) { if (field != v) { field = v; mark.setLanguage(v == "VI", animatesLanguage); invalidate() } }
    /** Off while the keyboard comes up (the saved language is set, not switched to), on once it's shown. */
    var animatesLanguage = false
    var returnTitle: String? = null      // null: the return arrow
        set(v) { if (field != v) { field = v; relayout() } }
    var returnIsBlue = false
        set(v) { if (field != v) { field = v; invalidate() } }
    var haptics = false
    var keySound = false   // the key click as well as the vibration
        set(v) { field = v; if (v) feedback.prepareSound() }
    var spaceFeedback = 0   // space bar only: 0 off, 1 vibrate, 2 sound, 3 both
    var spaceSound = 0   // space bar sound: 0 beep, 1 tap, 2 wood, 3 drop, 4 chime, 5 pop
    var spaceSoundEn = 0   // am phim cach khi go English (cung danh sach)
    var diagnostics: String? = null
        set(v) { field = v; invalidate() }
    /** The typing style, in words ("Typing style: Telex"); null when the line is off. */
    var statusText: String? = null
        set(v) { if (field != v) { field = v; invalidate() } }
    var suggestions: List<Suggestion> = emptyList()
        set(v) {
            if (field == v) return
            field = v
            // words coming in: the nudge goes at once (its fold isn't drawn under them), and a finger on it no longer acts
            if (v.isNotEmpty() && nudge.visible) { nudge.hideNow(); if (barTarget < -1) cancelBar() }
            invalidate()
        }
    /** The letters typed so far in the current word and the mode, for the fat-finger model. */
    var wordContext: (() -> Pair<String, Boolean>?)? = null   // null: no fat-finger guessing (password fields)
    /** A word under way: the chances of the next letter (a…z, then the word ending here), from the sentence
     *  (SuggestLM.nextLetters / nextKeys), and whether they are Vietnamese. Touches then go by TapModel. */
    var letterOdds: (() -> Pair<DoubleArray, Boolean>?)? = null
    /** Whether the word so far is finished and no word goes on with this letter (a touch just above the space bar
     *  then types space). */
    var wordEnds: ((String) -> Boolean)? = null
    /** Where the last typed key was touched (dp); taken (set to null) by the controller. */
    var lastTapPoint: Pair<Float, Float>? = null
    var keyRects = KeyRects(ByteArray(0), FloatArray(0)); private set
    val feedback = KeyHaptics(ctx)
    /** A nudge's button (true) or its ✕ (false). */
    var onNudge: ((Nudges.Kind, Boolean) -> Unit)? = null

    companion object {
        /** The strip is shown when suggestions or auto-correct are on; without it the keys start right away. */
        var barOn = false
        /** Settings › number row: a row of digits above the letters. Not on landscape phones (no room) nor under the emoji search. */
        var numberRowOn = false
        fun numberRowShown(compact: Boolean) = numberRowOn && !compact && searchTop == null
        /** Settings > developer key row (Esc, Tab, Ctrl, arrows, / - |) above the keys: same rules as the number row. */
        var devBarOn = false
        fun devBarShown(compact: Boolean) = devBarOn && !compact && searchTop == null
        const val BAR_H = 44f
        const val PILL_H = 38f
        const val LANG_TOP_W = 50f
        /** The corner element's opening plays at most once every 10 minutes (Tony). */
        var markIntroEvery = 600.0
        var tapModelOn = true   // tests: off measures the engine's pick alone
        /** Emoji search: the search field and a row of results take the top instead of the strip (dp). */
        var searchTop: Float? = null
        /** The phone's width in portrait (dp): Pro Max-size phones (428 dp and up) get taller keys, as on iOS. */
        var portraitWidth = 400f
        /** Settings › keyboard size: the keys' height against the measured one (1 at the middle step). */
        var heightScale = 1f
        val tallKeys get() = portraitWidth >= 428
        /** The typing-style line (Settings > show typing style): a band above the strip, not on landscape phones. */
        var statusOn = false
        const val STATUS_H = 14f
        fun statusH(compact: Boolean) = if (statusOn && barOn && !compact && searchTop == null) STATUS_H else 0f
        fun diagH(compact: Boolean) = (if (Diag.on) (if (compact) 30f else 40f) else 0f) + statusH(compact)
        data class Metrics(val top: Float, val keyH: Float, val pitch: Float, val bottom: Float)
        fun metrics(compact: Boolean): Metrics {
            val keyH = (if (tallKeys) 45f else 43f) * heightScale; val pitch = (if (tallKeys) 56f else 54f) * heightScale
            searchTop?.let { t -> return if (compact) Metrics(t, 34f, 40f, 4f) else Metrics(t, keyH, pitch, 3f) }
            val extra = diagH(compact) + (if (barOn) BAR_H else 0f)
            if (compact) return Metrics(8f + extra, 34f, 40f, 4f)
            // Pro Max: rows 51.33 below the keyboard's top edge, 2.67 higher than with a 3 bottom (measured on iOS 26.5)
            if (tallKeys) return Metrics(11f + extra - (if (barOn) 3.67f else 0f), keyH, pitch, 5.67f)
            return Metrics(11f + extra - (if (barOn) 3f else 0f), keyH, pitch, 3f)
        }
        /** Keyboard height in dp. */
        fun keyboardHeight(compact: Boolean): Float { val m = metrics(compact); return m.top + (3 + (if (numberRowShown(compact)) 1 else 0) + (if (devBarShown(compact)) 1 else 0)) * m.pitch + m.keyH + m.bottom }
        /** The height with the strip on, whatever the setting: the emoji keyboard's grid needs that room. */
        fun keyboardHeightWithStrip(compact: Boolean): Float { val on = barOn; barOn = true; return try { keyboardHeight(compact) } finally { barOn = on } }

        val alternateTable: Map<String, List<String>> = mapOf(
            "a" to listOf("a", "ă", "â", "á", "à", "ả", "ã", "ạ"), "e" to listOf("e", "ê", "é", "è", "ẻ", "ẽ", "ẹ"),
            "o" to listOf("o", "ô", "ơ", "ó", "ò", "ỏ", "õ", "ọ"), "u" to listOf("u", "ư", "ú", "ù", "ủ", "ũ", "ụ"),
            "i" to listOf("i", "í", "ì", "ỉ", "ĩ", "ị"), "y" to listOf("y", "ý", "ỳ", "ỷ", "ỹ", "ỵ"), "d" to listOf("d", "đ"),
            "." to listOf(".", ",", "?", "!", "…"), "-" to listOf("-", "–", "—", "•"), "'" to listOf("'", "’", "‘", "`"), "\"" to listOf("\"", "“", "”", "„", "«", "»"),
            "!" to listOf("!", "¡"), "?" to listOf("?", "¿"), "$" to listOf("$", "₫", "€", "£", "¥", "₩", "¢"), "0" to listOf("0", "°"), "&" to listOf("&", "§"),
            "/" to listOf("/", "\\"), "%" to listOf("%", "‰"),
        )
    }

    /** The Ctrl key of the developer row is on: the next key goes out with Ctrl. */
    var ctrlOn = false
        set(v) { if (field != v) { field = v; invalidate() } }
    private class Key(val kind: KeyKind) { val frame = RectF(); var pressed = false }
    private var keys: List<Key> = emptyList()
    private val letterKeys = HashMap<Char, Key>()
    private val d = resources.displayMetrics.density
    private val compact get() = resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE && resources.configuration.smallestScreenWidthDp < 600
    private val compactWidth get() = resources.configuration.screenWidthDp < 600
    /** The VI/EN element sits in the strip's corner (Tony picked the pill); the bottom row is the fallback without a strip. */
    private val langTop get() = barOn && searchTop == null && layer != Layer.NUMPAD
    val mark = LangMark(this, d)
    val nudge = NudgeView(this, ctx, d)

    // touches
    private var pointerId = -1                 // the touch that owns the current key
    private var touchKey: Key? = null
    private var touchStartX = 0f; private var touchStartY = 0f
    private var slideFromLayer = false
    private val handler = Handler(Looper.getMainLooper())
    private var hold: Runnable? = null
    private var repeatCount = 0
    private var cursorMode = false
    private var cursorAnchor = 0f
    private var cursorAnchorY = 0f
    private var lastY = 0f
    private var lastHaptic = 0L
    // popup + alternates
    private var popupKey: Key? = null
    private var alternatesFor: Key? = null
    private var alternates: List<String> = emptyList()
    private var alternateIndex = 0
    private val alternatesRect = RectF()

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG)
    private val text = Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val tmp = RectF()
    private val path = Path()
    private val icons = HashMap<Int, Drawable>()
    /** iOS .semibold (600); Roboto has it from Android 9, medium before. */
    private val semibold: Typeface = if (android.os.Build.VERSION.SDK_INT >= 28) Typeface.create(Typeface.DEFAULT, 600, false) else Typeface.create("sans-serif-medium", Typeface.NORMAL)
    private var lastX = 0f

    init { mark.keyFill = keyColor; rebuild() }

    private fun icon(id: Int): Drawable = icons.getOrPut(id) { ContextCompat.getDrawable(context, id)!!.mutate() }

    // MARK: layout

    private fun rowKinds(): List<List<KeyKind>> {
        fun chars(s: String) = s.map { KeyKind.Char(it.toString()) as KeyKind }
        // The same row in every text field, email and web addresses too (D77, Tony 2026-12-17: the @ . rows dropped
        // the emoji key, and in address bars a tap meant for the space bar typed a dot); @ . / are on the 123 page.
        val bottom = ArrayList<KeyKind>()
        bottom.add(if (layer == Layer.LETTERS) KeyKind.Layer(Layer.NUMBERS) else KeyKind.Layer(Layer.LETTERS))
        bottom.add(KeyKind.Emoji)
        when (sideKey) {
            1 -> bottom.add(KeyKind.Char("."))
            2 -> bottom.add(KeyKind.SideSettings)
            3 -> bottom.add(KeyKind.SideNotes)
            else -> if (showsGlobe) bottom.add(KeyKind.Globe)
        }
        bottom.add(KeyKind.Language)
        bottom.add(KeyKind.Space)
        bottom.add(KeyKind.Return)
        val rows: List<List<KeyKind>> = when (layer) {
            Layer.NUMPAD -> {
                val left: KeyKind? = when (fieldType) { Field.DECIMAL_PAD -> KeyKind.Char(decimalSeparator); Field.PHONE_PAD -> KeyKind.Char("+"); else -> null }
                listOf(chars("123") + (if (numpadReturn) listOf(KeyKind.Return) else emptyList()), chars("456"), chars("789"), listOfNotNull(left) + listOf(KeyKind.Char("0"), KeyKind.Backspace))
            }
            Layer.LETTERS -> listOfNotNull(if (numberRowShown(compact)) chars("1234567890") else null) +
                listOf(chars("qwertyuiop"), chars("asdfghjkl"), listOf(KeyKind.Shift) + chars("zxcvbnm") + listOf(KeyKind.Backspace), bottom)
            // with the number row on, the 123 pages keep the digits on top and take a row more of symbols, so every page
            // is as tall as the letters (Laban Key); the two symbol pages share the symbols of the old three
            Layer.NUMBERS -> if (numberRowShown(compact)) listOf(chars("1234567890"), chars("-/:;()$&@\""), chars("[]{}#%^*+="), listOf<KeyKind>(KeyKind.Layer(Layer.SYMBOLS)) + chars(".,?!'") + listOf(KeyKind.Backspace), bottom)
                else listOf(chars("1234567890"), chars("-/:;()$&@\""), listOf<KeyKind>(KeyKind.Layer(Layer.SYMBOLS)) + chars(".,?!'") + listOf(KeyKind.Backspace), bottom)
            Layer.SYMBOLS -> if (numberRowShown(compact)) listOf(chars("1234567890"), chars("_\\|~<>€£¥•"), chars("`√π÷×¶∆°±≠"), listOf<KeyKind>(KeyKind.Layer(Layer.NUMBERS)) + chars(".,?!'") + listOf(KeyKind.Backspace), bottom)
                else listOf(chars("[]{}#%^*+="), chars("_\\|~<>€£¥•"), listOf<KeyKind>(KeyKind.Layer(Layer.NUMBERS)) + chars(".,?!'") + listOf(KeyKind.Backspace), bottom)
        }
        // the developer row sits on top of the letters and the 123 pages (not the number pad)
        return if (devBarShown(compact) && layer != Layer.NUMPAD) listOf(DevKeys.row.map { KeyKind.Char(it) as KeyKind }) + rows else rows
    }

    /** The number row was turned on or off. */
    fun rebuildKeys() = rebuild()

    private fun rebuild() {
        keys = rowKinds().flatten().map { Key(it) }
        touchKey = null; popupKey = null; alternatesFor = null
        layoutKeys()
        invalidate()
    }

    override fun onSizeChanged(w: Int, h: Int, ow: Int, oh: Int) { layoutKeys() }
    fun relayout() { layoutKeys(); invalidate() }

    /** Positions in dp, like the iOS points they were measured in. */
    private fun layoutKeys() {
        if (width <= 0) return
        val W = width / d
        // a number row adds a row above the letters and the 123 and symbol pages: the rows below it keep their layout
        val numRow = layer != Layer.NUMPAD && numberRowShown(compact)
        val above = (if (numRow) 1 else 0) + (if (layer != Layer.NUMPAD && devBarShown(compact)) 1 else 0)   // rows above the letters: the number row, the developer row
        val m = metrics(compact)
        // measured on the iOS 26.5 system keyboard at 402 and 440 pt: the side margin and the gaps don't scale, the
        // letter keys take the rest; function keys grow with the width
        val s = W / 402
        val side = 6.67f; val gap = 6f
        val key = (W - 2 * side - 9 * gap) / 10
        fun lerp(at402: Float, at440: Float) = at402 + (W - 402) * (at440 - at402) / 38
        val rows = rowKinds()
        if (rows.sumOf { it.size } != keys.size) { keys = rows.flatten().map { Key(it) }; touchKey = null; popupKey = null; alternatesFor = null }   // the number row came or went
        val frames = ArrayList<RectF>()
        val dh = diagH(compact)
        if (layer == Layer.NUMPAD) {   // 3 × 4, the whole height, like the system number pad
            val g = 6 * s; val top = 8f; val bottomPad = 4f
            val n = if (numpadReturn) 4 else 3
            val kw = (W - 2 * side - (n - 1) * g) / n; val kh = (height / d - top - bottomPad - 3 * g) / 4
            for ((r, row) in rows.withIndex()) {
                val cols = if (row.size == 2) listOf(1, 2) else listOf(0, 1, 2)   // number pad: no key bottom left
                for ((i, kind) in row.withIndex()) {
                    if (kind == KeyKind.Return) { val x = side + 3 * (kw + g); frames.add(RectF(x, top, x + kw, top + 4 * kh + 3 * g)); continue }   // the whole height
                    val x = side + cols[i] * (kw + g); val y = top + r * (kh + g); frames.add(RectF(x, y, x + kw, y + kh))
                }
            }
        } else for ((r, row) in rows.withIndex()) {
            val y = m.top + r * m.pitch
            fun rect(x: Float, w: Float) = RectF(x, y, x + w, y + m.keyH)
            when (r - above) {
                -2, -1, 0 -> for (i in row.indices) frames.add(rect(side + i * (key + gap), key))
                1 -> if (row.size == 9) { val x0 = side + (key + gap) / 2; for (i in 0 until 9) frames.add(rect(x0 + i * (key + gap), key)) }
                     else for (i in row.indices) frames.add(rect(side + i * (key + gap), key))
                2 -> {
                    val fn = lerp(45.5f, 50.17f)   // shift and delete
                    frames.add(rect(side, fn))
                    val inner = row.size - 2
                    if (inner == 7) { val x0 = side + (key + gap) * 1.5f; for (i in 0 until 7) frames.add(rect(x0 + i * (key + gap), key)) }
                    else {   // 5 wide punctuation keys between the function keys
                        val left = side + fn + gap * 2.5f; val right = W - side - fn - gap * 2.5f
                        val w = (right - left - (inner - 1) * gap) / inner
                        for (i in 0 until inner) frames.add(rect(left + i * (w + gap), w))
                    }
                    frames.add(rect(W - side - fn, fn))
                }
                else -> {
                    val small = lerp(38.5f, 42.7f)   // 123, emoji, globe: a little narrower than the system keyboard's, the space bar takes the room (Tony and Tuấn: missed the space bar)
                    // icon-only return (arrow / check) is narrow like Laban Key; a text title ("Search", "Send"...) keeps the wide key
                    val ret = if (returnTitle == null || returnIsDone) lerp(57f, 63f) else lerp(93f, 102.33f)   // 123, emoji; return
                    var x = side
                    val fixed = row.count { it !is KeyKind.Char && it != KeyKind.Space && it != KeyKind.Return }
                    val charKeys = row.count { it is KeyKind.Char }
                    val charsAfterSpace = row.dropWhile { it != KeyKind.Space }.count { it is KeyKind.Char }   // a period left of the space bar is already placed
                    val hasSpace = KeyKind.Space in row
                    // without a space bar (URL fields) the extra keys share the room; with one they are small
                    val charW = if (hasSpace) small else (W - 2 * side - ret - fixed * (small + gap) - charKeys * gap) / max(1, charKeys)
                    for (kind in row) when {
                        kind == KeyKind.Space -> { val w = W - side - ret - gap - x - charsAfterSpace * (small + gap); frames.add(rect(x, w)); x += w + gap }
                        kind == KeyKind.Return -> frames.add(rect(W - side - ret, ret))
                        // up in the strip's corner: the bottom row gets its room; inset the side margin from the top and the
                        // left, so it's concentric with the keyboard's corner
                        kind == KeyKind.Language && langTop -> frames.add(RectF(side, dh + side, side + LANG_TOP_W, dh + side + PILL_H))
                        kind is KeyKind.Char -> { frames.add(rect(x, charW)); x += charW + gap }
                        else -> { frames.add(rect(x, small)); x += small + gap }
                    }
                }
            }
        }
        letterKeys.clear()
        val letters = ArrayList<Byte>(); val rects = ArrayList<Float>()
        for ((i, k) in keys.withIndex()) {
            if (i >= frames.size) break
            val f = frames[i]
            k.frame.set(f.left * d, f.top * d, f.right * d, f.bottom * d)
            val kind = k.kind
            if (layer == Layer.LETTERS && kind is KeyKind.Char && kind.c.length == 1 && kind.c[0].isLetter() && kind.c[0].code < 128) {
                letters.add(kind.c[0].code.toByte())
                rects.addAll(listOf(f.left, f.top, f.width(), f.height()))
                letterKeys[kind.c[0]] = k
            }
        }
        keyRects = KeyRects(letters.toByteArray(), rects.toFloatArray())
        tapKeys = keys.map { k -> k.kind to RectF(k.frame.left / d, k.frame.top / d, k.frame.right / d, k.frame.bottom / d) }
    }
    private var tapKeys: List<Pair<KeyKind, RectF>> = emptyList()

    val sideInset get() = 6.67f * d
    private val barVisible get() = barOn && searchTop == null && layer != Layer.NUMPAD
    /** A gear at the strip's right end: the settings one tap away, without going through the emoji panel. */
    var settingsButton = true
        set(v) { if (field != v) { field = v; invalidate() } }
    private val btnW get() = 34 * d
    private fun cellsW(b: RectF) = if (settingsButton) b.width() - btnW else b.width()
    /** The strip: right of the corner element, centred on it (px). */
    private fun barRect(): RectF {
        val dh = diagH(compact); val side = 6.67f
        val barX = side + (if (langTop) LANG_TOP_W + 8 else 0f)
        val barY = if (langTop) dh + side + PILL_H / 2 - (BAR_H - 4) / 2 else dh + 2
        return RectF(barX * d, barY * d, width - side * d, (barY + BAR_H - 4) * d)
    }

    /** The keyboard is up: the mark plays its opening, at most once every 10 minutes (Tony: opening the keyboard many
     *  times in a row, switching apps, must not replay it). Saved, since Android may end the keyboard's process. */
    fun playMarkIntro() {
        if (!langTop) return
        val p = Settings.prefs(context); val now = System.currentTimeMillis()
        if (now - p.getLong("markIntroLastMs", 0L) < markIntroEvery * 1000) return
        p.edit().putLong("markIntroLastMs", now).apply()
        mark.playIntro()
    }

    /** A nudge on the empty strip, opening as the corner mark does. False when it can't show (words in the strip, no strip). */
    fun showNudge(k: Nudges.Kind): Boolean {
        if (suggestions.isNotEmpty() || !barVisible || width == 0 || !isShown) return false   // isShown: not under the emoji keyboard
        nudge.show(k); invalidate(); return true
    }
    val nudgeShown get() = nudge.visible

    // MARK: drawing

    /** The system keys, measured on iOS 26.5 over the keyboard's glass: light (253,255,255) on (217,221,233), dark
     *  ≈ 16.5% white on (23,24,31); Android has no glass, so the same colours, solid. */
    val background get() = theme?.background ?: if (dark) Color.rgb(23, 24, 31) else Color.rgb(217, 221, 233)
    private val brand get() = if (dark) Color.rgb(158, 153, 255) else Color.rgb(79, 69, 229)
    val handButtonColor get() = keyColor   // for the one-handed bar beside the keys
    val handIconColor get() = fg
    private val keyColor get() = theme?.key ?: if (dark) Color.rgb(61, 62, 68) else Color.rgb(253, 255, 255)
    private val pressedColor get() = theme?.pressed ?: if (dark) Color.rgb(97, 98, 103) else Color.rgb(238, 240, 245)
    private val raisedColor get() = theme?.raised ?: if (dark) Color.rgb(107, 107, 107) else Color.WHITE   // popups, the strip's highlighted cell
    private val fg get() = if (dark) Color.WHITE else Color.BLACK
    private val secondary get() = if (dark) Color.argb(153, 255, 255, 255) else Color.argb(153, 60, 60, 67)

    override fun onDraw(c: Canvas) {
        val W = width.toFloat()
        mark.keyFill = keyColor
        if (barVisible) drawBar(c)
        diagnostics?.let { if (searchTop == null) {
            text.color = secondary; text.typeface = Typeface.MONOSPACE; text.textSize = 11 * d
            val lines = it.split("\n")
            for ((i, l) in lines.withIndex()) c.drawText(l, W / 2, (12 + i * 14) * d, text)
        } }
        statusText?.let { s -> if (statusH(compact) > 0f && layer != Layer.NUMPAD) {
            val bg = background
            val contrast = androidx.core.graphics.ColorUtils.calculateContrast(fg, bg or (0xff shl 24))
            text.color = if (contrast >= 4.5) fg else if (androidx.core.graphics.ColorUtils.calculateLuminance(bg) >= 0.179) Color.BLACK else Color.WHITE
            text.typeface = Typeface.DEFAULT; text.textSize = 10.5f * d
            val align = text.textAlign; text.textAlign = Paint.Align.LEFT
            val line = android.text.TextUtils.ellipsize(s, android.text.TextPaint(text), W - 16 * d, android.text.TextUtils.TruncateAt.END).toString()
            c.drawText(line, 8 * d, ((if (Diag.on) 40f else 0f) + STATUS_H - 4f) * d, text)
            text.textAlign = align
        } }
        val r = 8.5f * d
        for (k in keys) {
            if (k.kind == KeyKind.Language && langTop) {   // the corner element draws it (it dims on touch); the key stays a tap area
                mark.draw(c, k.frame.left, k.frame.top, k.frame.height())
                continue
            }
            var bg = keyColor; var tint = fg
            if (k.kind == KeyKind.Return && returnIsBlue) { bg = Color.rgb(0, 122, 255); tint = Color.WHITE }
            if (k.kind == KeyKind.Return && returnIsDone) { bg = if (dark) Color.rgb(48, 209, 88) else Color.rgb(52, 199, 89); tint = Color.WHITE }
            if (k.kind == KeyKind.Language) tint = brand
            if (ctrlOn && (k.kind as? KeyKind.Char)?.c == DevKeys.CTRL) { bg = brand; tint = Color.WHITE }   // Ctrl is on for the next letter
            if (cursorMode) bg = if (dark) Color.rgb(82, 82, 82) else Color.rgb(237, 237, 237)
            if (k.pressed) bg = pressedColor
            // the 1 dp shadow under each key (black at 0.10: the keys are light, like iOS 26)
            fill.color = Color.argb(26, 0, 0, 0)
            tmp.set(k.frame); tmp.offset(0f, d); c.drawRoundRect(tmp, r, r, fill)
            fill.color = bg; c.drawRoundRect(k.frame, r, r, fill)
            drawLabel(c, k, tint)
        }
        popupKey?.let { drawPopup(c, it) }
        alternatesFor?.let { drawAlternates(c) }
    }

    private fun label(kind: KeyKind): Pair<String?, Int?> = when (kind) {
        is KeyKind.Char -> (DevKeys.label(kind.c) ?: (if (shift != Shift.OFF && layer == Layer.LETTERS && kind.c.length == 1) kind.c.uppercase() else kind.c)) to null
        KeyKind.Shift -> null to (if (shift == Shift.LOCKED) R.drawable.ic_capslock else if (shift == Shift.ON) R.drawable.ic_shift_fill else R.drawable.ic_shift)
        KeyKind.Backspace -> null to R.drawable.ic_delete
        KeyKind.Space -> (if (cursorMode) "" else languageTitle) to null
        KeyKind.Return -> if (returnIsDone) null to R.drawable.ic_check else if (returnTitle == null) null to R.drawable.ic_return else returnTitle to null
        KeyKind.Globe -> null to R.drawable.ic_globe
        KeyKind.SideSettings -> null to R.drawable.ic_settings
        KeyKind.SideNotes -> null to R.drawable.ic_notes
        KeyKind.Emoji -> null to R.drawable.ic_emoji
        KeyKind.Language -> languageShort to null
        is KeyKind.Layer -> (when (kind.l) { Layer.LETTERS -> "ABC"; Layer.NUMBERS, Layer.NUMPAD -> "123"; Layer.SYMBOLS -> "#+=" }) to null
    }

    private fun drawLabel(c: Canvas, k: Key, tint: Int) {
        var (t, ic) = label(k.kind)
        if (cursorMode && k.kind is KeyKind.Char) t = ""   // the system keyboard blanks the keys in cursor mode
        if (ic != null) {
            val dr = icon(ic); dr.setTint(tint)
            val sz = (19 * d * 1.25f).toInt()
            val cx = k.frame.centerX().toInt(); val cy = k.frame.centerY().toInt()
            dr.setBounds(cx - sz / 2, cy - sz / 2, cx + sz / 2, cy + sz / 2); dr.draw(c)
            return
        }
        if (t.isNullOrEmpty()) return
        text.color = tint
        when (val kind = k.kind) {
            is KeyKind.Char -> { text.typeface = Typeface.DEFAULT; text.textSize = (if (kind.c.length > 1) 16f else if (layer == Layer.NUMPAD) 26f else if (layer == Layer.LETTERS) 23f else 22f) * d; if (DevKeys.isDev(kind.c)) text.textSize = DevKeys.size(kind.c) * d }
            KeyKind.Space -> { text.typeface = Typeface.DEFAULT; text.textSize = 15 * d
                val maxW = k.frame.width() - 8 * d; while (text.measureText(t) > maxW && text.textSize > 9 * d) text.textSize -= d }
            KeyKind.Language -> { text.typeface = semibold; text.textSize = 16 * d }
            KeyKind.Return -> { text.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL); text.textSize = 16 * d }
            else -> { text.typeface = Typeface.DEFAULT; text.textSize = 16 * d }
        }
        val y = k.frame.centerY() - (text.descent() + text.ascent()) / 2 - d
        c.drawText(t, k.frame.centerX(), y, text)
    }

    /** A cell whose text is longer than the cell: it waits, slides to its end, waits and slides back (a few rounds), then rests cut with an ellipsis. */
    private var marqueeFor: List<Suggestion>? = null
    private var marqueeT0 = 0L
    private var marqueeLive = false
    private fun ellipsize(s: String, avail: Float): String {
        var t = s
        while (t.length > 1 && text.measureText("$t…") > avail) t = t.dropLast(1)
        return t.trimEnd() + "…"
    }
    /** A phrase cell longer than its cell: the whole phrase slides like drawLong; at rest it is cut with an ellipsis, the typed part lighter. */
    private fun drawLongPhrase(c: Canvas, head: String, tail: String, cell: RectF, avail: Float) {
        val tw = text.measureText(head + tail)
        val hw = text.measureText(head)
        val y = cell.centerY() - (text.descent() + text.ascent()) / 2
        val over = tw - avail
        val travel = over / (45f * d) * 1000f
        val pause = 1000f
        val cycle = 2 * (travel + pause)
        val el = (SystemClock.uptimeMillis() - marqueeT0).toFloat()
        val align = text.textAlign
        text.textAlign = Paint.Align.LEFT
        if (el > cycle * 4) {
            var t = tail
            while (t.isNotEmpty() && text.measureText("$head$t…") > avail) t = t.dropLast(1)
            t = t.trimEnd() + "…"
            val x = cell.centerX() - text.measureText(head + t) / 2
            text.color = (fg and 0xFFFFFF) or (0x80 shl 24); c.drawText(head, x, y, text)
            text.color = fg; c.drawText(t, x + hw, y, text)
        } else {
            val k = el % cycle
            val off = when {
                k < pause -> 0f
                k < pause + travel -> (k - pause) / travel * over
                k < 2 * pause + travel -> over
                else -> over - (k - 2 * pause - travel) / travel * over
            }
            val x = cell.left + 4 * d - off
            c.save()
            c.clipRect(cell.left + 4 * d, cell.top, cell.right - 4 * d, cell.bottom)
            text.color = (fg and 0xFFFFFF) or (0x80 shl 24); c.drawText(head, x, y, text)
            text.color = fg; c.drawText(tail, x + hw, y, text)
            c.restore()
            marqueeLive = true
        }
        text.textAlign = align
    }

    private fun drawLong(c: Canvas, s: String, cell: RectF, tw: Float, avail: Float, y: Float) {
        val over = tw - avail
        val travel = over / (45f * d) * 1000f   // ms for one way, 45 dp a second
        val pause = 1000f
        val cycle = 2 * (travel + pause)
        val el = (SystemClock.uptimeMillis() - marqueeT0).toFloat()
        val align = text.textAlign
        text.textAlign = Paint.Align.LEFT
        if (el > cycle * 4) {
            c.drawText(ellipsize(s, avail), cell.left + 4 * d, y, text)
        } else {
            val t = el % cycle
            val off = when {
                t < pause -> 0f
                t < pause + travel -> (t - pause) / travel * over
                t < 2 * pause + travel -> over
                else -> over - (t - 2 * pause - travel) / travel * over
            }
            c.save()
            c.clipRect(cell.left + 4 * d, cell.top, cell.right - 4 * d, cell.bottom)
            c.drawText(s, cell.left + 4 * d - off, y, text)
            c.restore()
            marqueeLive = true
        }
        text.textAlign = align
    }

    private fun drawBar(c: Canvas) {
        val b = barRect()
        if (nudge.visible && suggestions.isEmpty()) { tmp.set(b); tmp.inset(2 * d, 2 * d); nudge.draw(c, tmp); return }
        val ed = edges(b)
        val items = suggestions
        if (items !== marqueeFor) { marqueeFor = items; marqueeT0 = SystemClock.uptimeMillis() }   // a new strip starts its slide from the beginning
        marqueeLive = false
        val vis = visible()
        for (i in 0 until 3) {
            if (!vis[i]) continue
            val it = items.getOrNull(i) ?: continue
            tmp.set(ed[i] + 2 * d, b.top + 2 * d, ed[i + 1] - 2 * d, b.bottom - 2 * d)
            if (it.highlighted) { fill.color = raisedColor; c.drawRoundRect(tmp, 8 * d, 8 * d, fill) }
            text.color = fg; text.typeface = Typeface.DEFAULT; text.textSize = (if (it.kind == Suggestion.Kind.EMOJI) 22 else 17) * d
            if (it.kind == Suggestion.Kind.NOTE) { text.color = (fg and 0xFFFFFF) or (0xC0 shl 24); text.textSize = 14 * d }   // a message: lighter and smaller
            if (it.kind == Suggestion.Kind.TOOL) { var px = text.textSize; while (px > 12 * d && text.measureText(it.text) > tmp.width() - 8 * d) { px -= d; text.textSize = px } }   // the case and accent cells: a smaller size, not a cut
            if (it.kind == Suggestion.Kind.PHRASE && it.dim in 1 until it.text.length) {
                val avail = tmp.width() - 8 * d
                val head = it.text.substring(0, it.dim)
                var tail = it.text.substring(it.dim)
                if (text.measureText(head + tail) > avail && text.measureText("$head…") <= avail) {   // too long: it slides to its end and back
                    drawLongPhrase(c, head, tail, tmp, avail)
                    continue
                }
                if (text.measureText(head + tail) <= avail) {
                    val hw = text.measureText(head); val total = text.measureText(head + tail)
                    val y = tmp.centerY() - (text.descent() + text.ascent()) / 2
                    val x = tmp.centerX() - total / 2
                    text.textAlign = Paint.Align.LEFT
                    text.color = (fg and 0xFFFFFF) or (0x80 shl 24); c.drawText(head, x, y, text)   // the typed part, lighter
                    text.color = fg; c.drawText(tail, x + hw, y, text)
                    text.textAlign = Paint.Align.CENTER
                    continue
                }
            }
            val s = if (it.quoted) "“${it.text}”" else it.text
            val avail = tmp.width() - 8 * d
            val tw = text.measureText(s)
            val y = tmp.centerY() - (text.descent() + text.ascent()) / 2
            if (tw <= avail) c.drawText(s, tmp.centerX(), y, text) else drawLong(c, s, tmp, tw, avail, y)   // too long: it slides
        }
        if (marqueeLive) postInvalidateOnAnimation(b.left.toInt(), b.top.toInt(), b.right.toInt(), b.bottom.toInt())   // keep sliding
        fill.color = (fg and 0xFFFFFF) or (0x2E shl 24)   // 0.18, no line next to a highlighted cell, like the system strip
        val shownCells = (0 until 3).filter { vis[it] }
        for (k in 1 until shownCells.size) {   // a line between neighbours, none next to a highlighted cell
            val a = shownCells[k - 1]; val n = shownCells[k]
            if (items[a].highlighted || items[n].highlighted) continue
            c.drawRect(ed[n] - 0.5f * d, b.top + b.height() * 0.28f, ed[n] + 0.5f * d, b.top + b.height() * 0.72f, fill)
        }
        if (settingsButton) ContextCompat.getDrawable(context, R.drawable.ic_settings)?.mutate()?.let { g ->
            g.setTint((fg and 0xFFFFFF) or (0xA0 shl 24))
            val cx = (b.right - btnW / 2).toInt(); val cy = b.centerY().toInt(); val h = (10 * d).toInt()
            g.setBounds(cx - h, cy - h, cx + h, cy + h); g.draw(c)
        }
    }

    /** The balloon above a pressed letter: the key itself grows upward into a wider bubble. */
    private fun drawPopup(c: Canvas, key: Key) {
        val k = key.frame
        val extra = 13 * d; val bubbleH = 54 * d
        val bubble = RectF(k.left - extra, k.top - bubbleH + 6 * d, k.right + extra, k.top + 6 * d)
        if (bubble.left < d) bubble.offset(d - bubble.left, 0f)
        if (bubble.right > width - d) bubble.offset(width - d - bubble.right, 0f)
        val label = label(key.kind).first ?: return
        fill.color = raisedColor
        fill.setShadowLayer(3 * d, 0f, d, Color.argb(71, 0, 0, 0))
        if (bubble.top < 0) {
            // no room above (top row, no strip): a widened key that grows to the top edge
            tmp.set(bubble.left, 0f, bubble.right, k.bottom)
            c.drawRoundRect(tmp, 10 * d, 10 * d, fill); fill.clearShadowLayer()
            text.color = fg; text.typeface = Typeface.DEFAULT; text.textSize = 30 * d
            c.drawText(label, tmp.centerX(), tmp.top + tmp.height() * 0.35f - (text.descent() + text.ascent()) / 2, text)
            return
        }
        val r = 10 * d; val rk = 8.5f * d; val neck = k.top + 4 * d
        path.reset()
        path.moveTo(bubble.left + r, bubble.top)
        path.lineTo(bubble.right - r, bubble.top)
        path.quadTo(bubble.right, bubble.top, bubble.right, bubble.top + r)
        path.lineTo(bubble.right, bubble.bottom - 10 * d)
        path.cubicTo(bubble.right, bubble.bottom, k.right, neck, k.right, neck + 8 * d)
        path.lineTo(k.right, k.bottom - rk)
        path.quadTo(k.right, k.bottom, k.right - rk, k.bottom)
        path.lineTo(k.left + rk, k.bottom)
        path.quadTo(k.left, k.bottom, k.left, k.bottom - rk)
        path.lineTo(k.left, neck + 8 * d)
        path.cubicTo(k.left, neck, bubble.left, bubble.bottom, bubble.left, bubble.bottom - 10 * d)
        path.lineTo(bubble.left, bubble.top + r)
        path.quadTo(bubble.left, bubble.top, bubble.left + r, bubble.top)
        path.close()
        c.drawPath(path, fill); fill.clearShadowLayer()
        text.color = fg; text.typeface = Typeface.DEFAULT; text.textSize = 38 * d
        c.drawText(label, bubble.centerX(), bubble.top + (bubble.height() - 8 * d) / 2 + 2 * d - (text.descent() + text.ascent()) / 2, text)
    }

    private fun drawAlternates(c: Canvas) {
        fill.color = raisedColor
        fill.setShadowLayer(4 * d, 0f, d, Color.argb(71, 0, 0, 0))
        c.drawRoundRect(alternatesRect, 10 * d, 10 * d, fill); fill.clearShadowLayer()
        val w = 34 * d
        for ((i, s) in alternates.withIndex()) {
            tmp.set(alternatesRect.left + 4 * d + i * w, alternatesRect.top, alternatesRect.left + 4 * d + (i + 1) * w, alternatesRect.bottom)
            if (i == alternateIndex) { fill.color = Color.rgb(0, 122, 255); tmp.inset(d, 5 * d); c.drawRoundRect(tmp, 7 * d, 7 * d, fill); tmp.inset(-d, -5 * d) }
            text.color = if (i == alternateIndex) Color.WHITE else fg; text.typeface = Typeface.DEFAULT; text.textSize = (if (s.length > 2) 16f else 24f) * d
            c.drawText(s, tmp.centerX(), tmp.centerY() - (text.descent() + text.ascent()) / 2, text)
        }
    }

    // MARK: touches

    private fun capAt(x: Float, y: Float): Key? {
        // the space bar's touch area reaches further than its look (up into the gap, down to the keyboard's edge, a bit
        // to the sides) and wins there: a tap that just misses it still types a space
        keys.firstOrNull { it.kind == KeyKind.Space }?.let { sp ->
            tmp.set(sp.frame); tmp.left -= 3 * d; tmp.right += 3 * d; tmp.top -= 8 * d; tmp.bottom += 14 * d
            if (tmp.contains(x, y)) return sp
        }
        for (k in keys) { tmp.set(k.frame); tmp.inset(-3 * d, -5.5f * d); if (tmp.contains(x, y)) return k }
        // the strip is not a key: a tap on an empty strip must never type the letter below
        if (barVisible && y < barRect().bottom) return null
        var best: Key? = null; var bestD = Float.MAX_VALUE
        for (k in keys) {
            tmp.set(k.frame); tmp.inset(-3 * d, -5.5f * d)
            val dx = max(max(tmp.left - x, 0f), x - tmp.right); val dy = max(max(tmp.top - y, 0f), y - tmp.bottom)
            val dist = dx * dx + dy * dy
            if (dist < bestD) { bestD = dist; best = k }
        }
        return if (bestD < (44 * d) * (44 * d)) best else null   // edges and gaps belong to the nearest key, like the system keyboard
    }

    /** The key a touch at (x, y) px types: the key under it (edges and gaps: the nearest); mid-word, the key the sentence
     *  makes likely (TapModel, D65/D66); just above the space bar after a finished word, space; near a letter's border
     *  the letter most likely next (fat-finger). null: no key. */
    private fun keyAt(x: Float, y: Float): Key? {
        val c = capAt(x, y) ?: return null
        val k = c.kind
        if (layer == Layer.LETTERS && tapModelOn && TapModel.competes(k)) letterOdds?.invoke()?.let { (odds, vi) ->
            if (odds.size == 27) {
                val i = TapModel.pick(x / d, y / d, tapKeys, odds, if (vi) TapModel.vietnamese else TapModel.english)
                if (i >= 0) return keys[i]
            }
        }
        // between the bottom letters and the space bar, after a finished word that no word goes on with this letter:
        // space, as on Apple's keyboard (Tony: "thank you" came out "thanknyou")
        if (layer == Layer.LETTERS && k is KeyKind.Char && k.c.length == 1 && k.c[0].isLetter() && y > c.frame.bottom) {
            val sp = keys.firstOrNull { it.kind == KeyKind.Space }
            if (sp != null && y < sp.frame.top && x >= sp.frame.left && x <= sp.frame.right && wordEnds?.invoke(k.c) == true) return sp
        }
        // only on a letter key: a symbol is never swapped for a letter (Tony: . gave n)
        if (k is KeyKind.Char && k.c.length == 1 && k.c[0].isLetter() && layer == Layer.LETTERS && !keyRects.isEmpty) wordContext?.invoke()?.let { (prefix, vi) ->
            Driver.pickLetter(x / d, y / d, prefix.lowercase(), vi, keyRects)?.let { pc -> letterKeys[pc]?.let { return it } }
        }
        return c
    }

    private fun tick() {
        val t = SystemClock.uptimeMillis()
        if (t - lastHaptic <= 40) return
        lastHaptic = t; Diag.haptics++
        TypingFeel.tick(context, this, feedback)   // Settings > typing feel
    }
    private fun press(k: Key, late: Boolean = false) {
        k.pressed = true
        if (k.kind == KeyKind.Language && langTop) mark.pressed()
        if (late) { Diag.late++; return }
        if (haptics) tick()
        if (keySound) feedback.sound() else if (!haptics) feedback.click()
        if (k.kind == KeyKind.Space && spaceFeedback != 0) SpaceFeedback.play(context, spaceFeedback, if (languageShort == "EN") spaceSoundEn else spaceSound)
    }
    private fun release(k: Key) { k.pressed = false }

    override fun onTouchEvent(e: MotionEvent): Boolean {
        when (e.actionMasked) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_POINTER_DOWN -> {
                val i = e.actionIndex; began(e.getPointerId(i), e.getX(i), e.getY(i), e.eventTime)
            }
            MotionEvent.ACTION_MOVE -> { val i = e.findPointerIndex(pointerId); if (i >= 0) moved(e.getX(i), e.getY(i)) }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> {
                val i = e.actionIndex
                if (e.getPointerId(i) == barPointer) barUp(e.getX(i), e.getY(i))
                else if (e.getPointerId(i) == pointerId) touchKey?.let { finish(it) } ?: run { pointerId = -1 }
            }
            MotionEvent.ACTION_CANCEL -> { touchKey?.let { release(it) }; cancelBar(); reset() }
        }
        invalidate()
        return true
    }

    private fun began(id: Int, x: Float, y: Float, eventTime: Long) {
        Diag.touches++
        Diag.touchStart = SystemClock.uptimeMillis()
        Diag.delayMs = max(Diag.delayMs, (Diag.touchStart - eventTime).toDouble())
        if (barVisible && barRect().contains(x, y) && touchKey == null) {   // the strip: picks on lift, like a UIButton
            if (settingsButton && x >= barRect().right - btnW && !(nudge.visible && suggestions.isEmpty())) { barPointer = id; barTarget = -4; return }
            if (nudge.interactive && suggestions.isEmpty()) {
                barTarget = when { nudge.closeRect.contains(x, y) -> -2; nudge.buttonRect.contains(x, y) -> -3; else -> -1 }
                if (barTarget == -3) nudge.press(true)
                if (barTarget != -1) barPointer = id
            } else if (suggestions.isNotEmpty()) { val i = barCell(x); if (visible()[i]) { barPointer = id; barTarget = i } }
            return
        }
        // a new touch while another is down: the earlier key is typed now (fast two-thumb typing). First, as it may
        // change the layer (a symbol after a slide off 123 goes back to ABC): the new touch is on those keys
        touchKey?.let { finish(it) }
        val k = keyAt(x, y) ?: return
        val kind = k.kind
        pointerId = id; touchKey = k; touchStartX = x; touchStartY = y; lastX = x; lastY = y; slideFromLayer = false
        press(k, late = SystemClock.uptimeMillis() - eventTime > 50)
        when (kind) {
            is KeyKind.Char -> {
                if (compactWidth && layer != Layer.NUMPAD) popupKey = k
                startHold(450) { showAlternates(k) }
            }
            KeyKind.Backspace -> { listener?.keyboardDidTap(KeyKind.Backspace); repeatCount = 0; startHold(450) { startRepeat() } }
            KeyKind.Space -> startHold(400) { enterCursorMode(lastX) }
            KeyKind.Shift -> listener?.keyboardDidTap(KeyKind.Shift)
            KeyKind.Emoji -> startHold(500) { listener?.keyboardOneHand(); touchKey?.let { release(it) }; reset() }
            KeyKind.Globe, KeyKind.SideSettings, KeyKind.SideNotes -> startHold(500) { listener?.keyboardGlobeHold(); touchKey?.let { release(it) }; reset() }
            is KeyKind.Layer -> {
                // the system keyboard switches on touch-down and lets you slide onto a symbol
                listener?.keyboardDidTap(kind)
                slideFromLayer = true
                capAt(x, y)?.let { nc -> touchKey = nc; nc.pressed = true }
            }
            else -> {}
        }
    }

    private var barPointer = -1; private var barTarget = -1   // a cell, or -2 the nudge's ✕, -3 its button
    private val measure = Paint(Paint.ANTI_ALIAS_FLAG)
    private val ew get() = 54 * d   // an emoji cell only needs a narrow one

    /** The cells' widths (px), 0 for one not shown. Equal thirds of the room left of the gear; the emoji takes a narrow
     *  cell and the words share the rest; two words with no emoji: a third, then two thirds, so the first (the word
     *  being typed) stays where it is. A single word keeps its third. */
    private fun cellWidths(cw: Float, vis: BooleanArray): FloatArray {
        if (suggestions.size == 1 && suggestions[0].kind == Suggestion.Kind.NOTE) return floatArrayOf(cw, 0f, 0f)   // a message fills the strip
        val s = suggestions.take(3)
        val j = s.indexOfFirst { it.kind == Suggestion.Kind.EMOJI }
        val w = FloatArray(3)
        if (j >= 0 && vis[j]) w[j] = ew
        val words = (0 until 3).filter { vis[it] && it != j }
        val room = if (j >= 0 && vis[j]) cw - ew else cw
        when {
            words.size == 3 -> words.forEach { w[it] = cw / 3 }
            s.size == 1 -> if (words.isNotEmpty()) w[words[0]] = cw / 3
            words.size == 2 && j < 0 -> { w[words[0]] = room / 3; w[words[1]] = room * 2 / 3 }
            words.isNotEmpty() -> words.forEach { w[it] = room / words.size }
        }
        return w
    }

    /** Which of the (up to three) cells the strip shows. A word cut in its cell is useless ("fee…ack" and "fee…cks", or
     *  "nghiêng…" twice, "fee…k is"): the later ones are left out, one at a time, and the first takes their room. Cells keep their numbers, so a pick
     *  still means the same suggestion. */
    private fun visible(): BooleanArray {
        val s = suggestions
        val v = BooleanArray(3) { it < s.size }
        if (width == 0 || s.size < 2) return v
        measure.typeface = Typeface.DEFAULT; measure.textSize = 17 * d
        val cw = cellsW(barRect())
        fun label(i: Int) = if (s[i].quoted) "“${s[i].text}”" else s[i].text
        fun cut(i: Int, w: Float) = measure.measureText(label(i)) > w - 12 * d   // less its insets and the 8 dp the text keeps from the edge
        if (s.size == 3 && s.all { it.kind == Suggestion.Kind.WORD }) {   // a long word to finish: one completion, with the room of two cells
            if ((1..2).any { cut(it, cw / 3) }) v[2] = false
            return v
        }
        while (true) {   // a phrase cut where it stands: the last phrase after the first goes, the rest take its room
            val w = cellWidths(cw, v)
            val anyCut = (0 until s.size).any { v[it] && s[it].kind == Suggestion.Kind.PHRASE && cut(it, w[it]) }
            val last = (s.size - 1 downTo 1).firstOrNull { v[it] && s[it].kind == Suggestion.Kind.PHRASE }
            if (!anyCut || last == null) break
            v[last] = false
        }
        return v
    }
    private fun barCell(x: Float): Int { val ed = edges(barRect()); return if (x < ed[1]) 0 else if (x < ed[2]) 1 else 2 }
    /** The three cells' edges (x, px), from their widths. */
    private fun edges(b: RectF): FloatArray {
        val w = cellWidths(cellsW(b), visible())
        val e = FloatArray(4); e[0] = b.left
        for (i in 0 until 3) e[i + 1] = e[i] + w[i]
        return e
    }
    private fun cancelBar() { barPointer = -1; barTarget = -1; nudge.press(false) }
    /** Lift on the strip: pick the cell the finger went down on if it is still over it (sliding off cancels). */
    private fun barUp(x: Float, y: Float) {
        val i = barTarget; cancelBar()
        val b = barRect(); b.inset(0f, -8 * d)
        when {
            // the ✕ or the button, if that nudge is still there to take it: recorded now, the fold is only the look
            i == -2 && nudge.interactive && nudge.closeRect.contains(x, y) -> { onNudge?.invoke(nudge.kind, false); nudge.fold() }
            i == -3 && nudge.interactive && nudge.buttonRect.contains(x, y) -> { onNudge?.invoke(nudge.kind, true); nudge.fold() }
            i == -4 && b.contains(x, y) && x >= barRect().right - btnW -> listener?.keyboardOpenSettings()
            i >= 0 && b.contains(x, y) && barCell(x) == i && visible()[i] -> listener?.keyboardPickSuggestion(i)
        }
    }

    private fun moved(x: Float, y: Float) {
        lastX = x; lastY = y
        val current = touchKey ?: return
        if (cursorMode) {
            val step = 9 * width / 402f   // 9 dp per character at 402 dp, like iOS (9 pt)
            val n = ((x - cursorAnchor) / step).toInt()
            if (n != 0) { listener?.keyboardMoveCursor(n); cursorAnchor += n * step }
            val stepY = 22 * width / 402f   // 22 dp per line at 402 dp
            val lines = ((y - cursorAnchorY) / stepY).toInt().coerceIn(-3, 3)
            if (lines != 0) { listener?.keyboardMoveCursorLines(lines); cursorAnchorY += lines * stepY; if (haptics) tick() }
            return
        }
        if (alternatesFor != null) { alternateIndex = (((x - alternatesRect.left - 4 * d) / (34 * d)).toInt()).coerceIn(0, alternates.size - 1); return }
        val k = current.kind
        if (k == KeyKind.Backspace || k == KeyKind.Shift) return
        if (!slideFromLayer && hypot(x - touchStartX, y - touchStartY) <= 14 * d) return   // a tap wobbles
        val c = capAt(x, y) ?: return
        if (c === current) return
        tmp.set(c.frame); tmp.inset(2 * d, 2 * d)
        if (!tmp.contains(x, y)) return
        val nk = c.kind
        if (nk == KeyKind.Globe || nk == KeyKind.SideSettings || nk == KeyKind.SideNotes || nk == KeyKind.Backspace || nk == KeyKind.Shift) return
        release(current)
        touchKey = c; c.pressed = true
        cancelHold()
        popupKey = if (nk is KeyKind.Char && compactWidth && layer != Layer.NUMPAD) c else null
        if (nk is KeyKind.Char) startHold(450) { showAlternates(c) }
    }

    /** The touch that owns a key ended (or a newer touch began): type that key. */
    private fun finish(k: Key) {
        Diag.touchUp = SystemClock.uptimeMillis()
        cancelHold()
        release(k)
        popupKey = null
        val wasSlide = slideFromLayer
        if (cursorMode) {
            cursorMode = false
            listener?.keyboardCursorModeEnded()
        } else if (alternatesFor != null) {
            alternates.getOrNull(alternateIndex)?.let { listener?.keyboardInsertAlternate(it) }
            alternatesFor = null
        } else when (val kind = k.kind) {
            KeyKind.Backspace, KeyKind.Shift, is KeyKind.Layer -> {}   // handled on touch-down
            else -> {
                lastTapPoint = touchStartX / d to touchStartY / d
                listener?.keyboardDidTap(kind)
                if (wasSlide && kind is KeyKind.Char) listener?.keyboardDidTap(KeyKind.Layer(Layer.LETTERS))
            }
        }
        reset()
    }

    /** A fresh start when the keyboard appears: no key held (a touch cut off when it last went away must not hold on). */
    fun resetTouches() {
        touchKey?.let { release(it) }
        cancelBar()
        reset()
        invalidate()
    }

    private fun reset() {
        cancelHold()
        pointerId = -1; touchKey = null; slideFromLayer = false
        popupKey = null; alternatesFor = null
        if (cursorMode) { cursorMode = false; listener?.keyboardCursorModeEnded() }
    }

    private fun startHold(ms: Long, f: () -> Unit) { cancelHold(); val r = Runnable { hold = null; f(); invalidate() }; hold = r; handler.postDelayed(r, ms) }
    private fun cancelHold() { hold?.let { handler.removeCallbacks(it) }; hold = null }

    private fun startRepeat() {
        val r = object : Runnable { override fun run() { repeatCount++; listener?.keyboardBackspaceRepeat(repeatCount); handler.postDelayed(this, 90) } }
        hold = r; handler.postDelayed(r, 90)
    }

    private fun enterCursorMode(x: Float) {
        cursorMode = true
        cursorAnchor = x
        cursorAnchorY = lastY
        popupKey = null
        if (haptics) tick()
    }

    private fun showAlternates(k: Key) {
        val kind = k.kind as? KeyKind.Char ?: return
        // the phone pad's + holds * and # (tone dialing), as iOS's phone pad has them
        val list = (if (layer == Layer.NUMPAD && kind.c == "+") listOf("+", "*", "#") else alternateTable[kind.c]) ?: return
        val upper = shift != Shift.OFF && layer == Layer.LETTERS
        popupKey = null
        alternates = list.map { if (upper) it.uppercase() else it }
        alternateIndex = 0
        val w = 34 * d; val h = 46 * d
        val total = alternates.size * w + 8 * d
        var x = k.frame.left - 4 * d
        if (x + total > width - 2 * d) x = width - 2 * d - total
        x = max(2 * d, x)
        alternatesRect.set(x, max(0f, k.frame.top - h - 6 * d), x + total, max(0f, k.frame.top - h - 6 * d) + h)
        alternatesFor = k
        if (haptics) tick()
    }
}
