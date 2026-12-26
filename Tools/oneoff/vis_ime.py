p = "Android/app/src/main/kotlin/app/vikey/ime/VikeyIME.kt"
s = open(p, encoding="utf-8").read()
if "VisualizerView" in s:
    print("[OK] VikeyIME already hooked"); raise SystemExit
s = s.replace("    override fun onCreateInputView(): View {",
    "    private var visualizer: VisualizerView? = null\n\n    override fun onCreateInputView(): View {", 1)
a = "root.addView(keyboard, FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, heightPx()))"
s = s.replace(a, a +
    "\n        visualizer = VisualizerView(this)" +
    "\n        root.addView(visualizer, FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, (26 * resources.displayMetrics.density).toInt(), android.view.Gravity.TOP))", 1)
b = "keyboard.spaceSoundEn = p.getInt(Settings.SPACE_SOUND_EN, 0).coerceIn(0, 11)"
s = s.replace(b, b +
    "\n        visualizer?.style = VisualizerView.Style.values()[p.getInt(Settings.VISUALIZER, 0).coerceIn(0, 4)]" +
    "\n        visualizer?.themeIndex = p.getInt(Settings.VISUALIZER_THEME, 0)", 1)
open(p, "w", encoding="utf-8").write(s)
print("[UP] VikeyIME.kt: visualizer added to root + reads settings")
