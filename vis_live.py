p = "Android/app/src/main/kotlin/app/vikey/ime/VikeyIME.kt"
s = open(p, encoding="utf-8").read()
if "applyVisualizer" in s:
    print("[OK] live listener already present"); raise SystemExit

# 1) field + helper, placed right before onCreateInputView (after the visualizer field)
helper = '''
    private val visPrefsListener = android.content.SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
        if (key == Settings.VISUALIZER || key == Settings.VISUALIZER_MODE || key == Settings.VISUALIZER_THEME) applyVisualizer()
    }

    private fun applyVisualizer() {
        val v = visualizer ?: return
        val p = Settings.prefs(this)
        v.style = VisualizerView.Style.values()[p.getInt(Settings.VISUALIZER, 0).coerceIn(0, 4)]
        v.mode = p.getInt(Settings.VISUALIZER_MODE, 0)
        v.themeIndex = p.getInt(Settings.VISUALIZER_THEME, 0)
    }
'''
anchor = "    override fun onCreateInputView(): View {"
s = s.replace(anchor, helper + "\n" + anchor, 1)

# 2) register in onCreate
oc = "override fun onCreate() {"
i = s.find(oc)
if i != -1:
    j = i + len(oc)
    s = s[:j] + "\n        Settings.prefs(this).registerOnSharedPreferenceChangeListener(visPrefsListener)" + s[j:]

# 3) unregister in onDestroy
od = "override fun onDestroy() {"
i = s.find(od)
if i != -1:
    j = i + len(od)
    s = s[:j] + "\n        Settings.prefs(this).unregisterOnSharedPreferenceChangeListener(visPrefsListener)" + s[j:]

open(p, "w", encoding="utf-8").write(s)
print("[UP] VikeyIME.kt: live prefs listener (style/mode/theme apply instantly)")
