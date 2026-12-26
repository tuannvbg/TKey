# 1) VisualizerView: clip everything to its own band, never past it
p1 = "Android/app/src/main/kotlin/app/vikey/ime/VisualizerView.kt"
s = open(p1, encoding="utf-8").read()
if "canvas.clipRect" not in s:
    s = s.replace(
        "    override fun onDraw(canvas: Canvas) {\n        if (style == Style.OFF || width == 0) return\n        ensureShader()",
        "    override fun onDraw(canvas: Canvas) {\n        if (style == Style.OFF || width == 0) return\n        canvas.save()\n        canvas.clipRect(0f, 0f, width.toFloat(), height.toFloat())\n        ensureShader()")
    s = s.replace(
        "        paint.shader = null\n    }\n\n    override fun onDetachedFromWindow()",
        "        paint.shader = null\n        canvas.restore()\n    }\n\n    override fun onDetachedFromWindow()")
    open(p1, "w", encoding="utf-8").write(s)
    print("[UP] VisualizerView.kt: clipped to its band")
else:
    print("[OK] VisualizerView already clips")

# 2) VikeyIME: overlay height = the top dark strip (52 dp)
p2 = "Android/app/src/main/kotlin/app/vikey/ime/VikeyIME.kt"
s = open(p2, encoding="utf-8").read()
old = "(26 * resources.displayMetrics.density).toInt()"
if old in s:
    s = s.replace(old, "(52 * resources.displayMetrics.density).toInt()")
    open(p2, "w", encoding="utf-8").write(s)
    print("[UP] VikeyIME.kt: overlay height -> 52 dp (the black strip)")
elif "(52 * resources.displayMetrics.density).toInt()" in s:
    print("[OK] overlay already 52 dp")
else:
    print("[ERR] overlay height line not found — send the addView line")
