#!/usr/bin/env python3
# Try-out room: tapping the Telex/VNI tab switches the typing style at once (like the lessons), but only temporarily:
# leaving the room (or reopening the app after a crash) puts the old typing style back.
# Run in ~/Vikey. Each patch must match exactly once; otherwise it stops and writes nothing. Safe to run again.
import pathlib, sys

ROOT = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else ".")
K = ROOT / "Android/app/src/main/kotlin/app/vikey"
FILES = {"set": K / "ime/Settings.kt", "room": K / "ui/SmartRoomScreen.kt", "main": K / "ui/MainScreen.kt"}

EDITS = {
"set": [(
'    const val SMART_TRIAL = "SmartTrial"   // true only while the try-out room is open; set by the room, never by the user\n',
'    const val SMART_TRIAL = "SmartTrial"   // true only while the try-out room is open; set by the room, never by the user\n'
'    const val TRIAL_STYLE = "TrialStyleBackup"   // Int: the typing style to put back when the try-out room closes (the room may change it for the demo); absent when no room is open\n')],
"room": [
('fun SmartRoomScreen(style: Int, smartOn: Boolean, onStyle: (Int) -> Unit, onSmart',
 'fun SmartRoomScreen(style: Int, smartOn: Boolean, onStyle: (Int) -> Unit, onRestoreStyle: (Int) -> Unit, onSmart'),
('''    DisposableEffect(Unit) {   // the room turns Auto-close marks on for itself only
        val trialPrefs = app.vikey.ime.Settings.prefs(ctx)
        trialPrefs.edit().putBoolean(app.vikey.ime.Settings.SMART_TRIAL, true).apply()
        onDispose { trialPrefs.edit().putBoolean(app.vikey.ime.Settings.SMART_TRIAL, false).apply() }
    }
''',
'''    val startStyle = remember { style }   // the room may change the typing style for the demo; leaving it puts this one back
    DisposableEffect(Unit) {   // the room turns Auto-close marks on for itself only
        val trialPrefs = app.vikey.ime.Settings.prefs(ctx)
        trialPrefs.edit().putBoolean(app.vikey.ime.Settings.SMART_TRIAL, true).putInt(app.vikey.ime.Settings.TRIAL_STYLE, startStyle).apply()
        onDispose {
            trialPrefs.edit().putBoolean(app.vikey.ime.Settings.SMART_TRIAL, false).remove(app.vikey.ime.Settings.TRIAL_STYLE).apply()
            onRestoreStyle(startStyle)
        }
    }
'''),
('    fun focusField() {',
 '''    // the keyboard reads the typing style when an input starts: hide it and bring it back so the new style is the one it types with
    fun restartInput() { field?.let { f -> f.clearFocus(); imm().hideSoftInputFromWindow(f.windowToken, 0); f.postDelayed({ f.requestFocus(); imm().showSoftInput(f, 0) }, 250) } }
    fun focusField() {'''),
('.clickable { tab = i; field?.setText("") }',
 '''.clickable {
                                        tab = i; field?.setText("")
                                        val need = if (i == 1) 3 else 0   // plain VNI, or plain Telex: one tap, as in the lessons
                                        val fits = if (i == 1) (style == 3 || style == 4) else style != 3
                                        if (!fits) { onStyle(need); restartInput() }
                                    }'''),
],
"main": [
('}, { smartMarks = true; save(Settings.SMART_MARKS, true) }, { openFeedback(ctx) },',
 '}, { st -> telexStyle = st; prefs.edit().putInt(Settings.TELEX_STYLE, st).apply() }, { smartMarks = true; save(Settings.SMART_MARKS, true) }, { openFeedback(ctx) },'),
('androidx.compose.runtime.LaunchedEffect(Unit) { Settings.prefs(trialCtx).edit().putBoolean(Settings.SMART_TRIAL, false).apply() }   // a trial left behind by a crash',
 '''androidx.compose.runtime.LaunchedEffect(Unit) {   // a trial left behind by a crash: switch it off and put the typing style back
        val tp = Settings.prefs(trialCtx)
        val backup = tp.getInt(Settings.TRIAL_STYLE, -1)
        val e = tp.edit().putBoolean(Settings.SMART_TRIAL, false).remove(Settings.TRIAL_STYLE)
        if (backup >= 0) { e.putInt(Settings.TELEX_STYLE, backup); telexStyle = backup }
        e.apply()
    }'''),
],
}

def main():
    texts = {}
    for k, p in FILES.items():
        if not p.exists():
            sys.exit("Missing file: %s" % p)
        texts[k] = p.read_text(encoding="utf-8")
    if "TRIAL_STYLE" in texts["set"]:
        print("Already patched, nothing to do."); return
    for k, edits in EDITS.items():
        for old, new in edits:
            n = texts[k].count(old)
            if n != 1:
                sys.exit("STOP: %s: the text to patch matches %d times (need 1):\n%s" % (FILES[k].name, n, old[:120]))
            texts[k] = texts[k].replace(old, new)
    for k, p in FILES.items():
        p.write_text(texts[k], encoding="utf-8", newline="")
        print("Patched", p.relative_to(ROOT))

main()
