p = "Android/app/src/main/kotlin/app/vikey/ime/VisualizerView.kt"
s = open(p, encoding="utf-8").read()
if "usableH" in s:
    print("[OK] TKey already confined"); raise SystemExit

s = s.replace(
"""        val h = height.toFloat()
        val inset = if (mode == 1) h * 0.14f else 0f
        if (mode == 1) canvas.drawRoundRect(0f, 0f, width.toFloat(), h, h / 2f, h / 2f, bgPaint)
        val top0 = inset
        val bot = h - inset
        val bandH = bot - top0
        val midY = (top0 + bot) / 2f""",
"""        val h = height.toFloat()
        // TKey sits above the suggestion words: it draws only in the top slice; Default uses the whole strip
        val usableH = if (mode == 1) h * 0.42f else h
        val inset = if (mode == 1) usableH * 0.14f else 0f
        if (mode == 1) canvas.drawRoundRect(0f, 0f, width.toFloat(), usableH, usableH / 2f, usableH / 2f, bgPaint)
        val top0 = inset
        val bot = usableH - inset
        val bandH = bot - top0
        val midY = (top0 + bot) / 2f""", 1)

s = s.replace(
"""        if (snow) {
            if (!snowReady) seedSnow()
            for (i in 0 until FLAKES) canvas.drawCircle(fx[i], fy[i], fr[i], snowPaint)
        }""",
"""        if (snow) {
            if (!snowReady) seedSnow()
            val snowH = if (mode == 1) usableH else h
            for (i in 0 until FLAKES) if (fy[i] <= snowH) canvas.drawCircle(fx[i], fy[i], fr[i], snowPaint)
        }""", 1)

open(p, "w", encoding="utf-8").write(s)
print("[UP] VisualizerView.kt: TKey confined to the top slice (above suggestions)")
