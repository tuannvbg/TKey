p = "Android/app/src/main/kotlin/app/vikey/ime/VisualizerView.kt"
s = open(p, encoding="utf-8").read()
if "enum class Season" in s:
    print("[OK] Season already present"); raise SystemExit
# replace the snow boolean block with a Season enum + particles
s = s.replace(
'''    var snow: Boolean = false
        set(v) {
            if (field != v) {
                field = v
                if (!v && style == Style.OFF) stop() else start()
                invalidate()
            }
        }''',
'''    enum class Season(val id: Int) { NONE(0), SNOW(1), CONFETTI(2), FIREWORKS(3), BLOSSOM(4) }

    var season: Season = Season.NONE
        set(v) {
            if (field != v) {
                field = v
                if (v == Season.NONE && style == Style.OFF) stop() else start()
                snowReady = false
                invalidate()
            }
        }''', 1)

s = s.replace("if (style == Style.OFF && !snow) || width == 0) return",
              "if (style == Style.OFF && season == Season.NONE) || width == 0) return", 1)

s = s.replace(
'''        if (snow && width > 0) {
            val hgt = height.toFloat()
            for (i in 0 until FLAKES) {
                fy[i] += fs[i] * dt
                fx[i] += fs[i] * 0.28f * dt * (if (i % 2 == 0) 1f else -1f)
                if (fy[i] - fr[i] > hgt) { fy[i] = -fr[i]; fx[i] = Math.random().toFloat() * width }
                if (fx[i] < 0f) fx[i] += width
                if (fx[i] > width) fx[i] -= width
            }
        }''',
'''        if (season != Season.NONE && width > 0) {
            if (!snowReady) seedSnow()
            val hgt = height.toFloat()
            for (i in 0 until FLAKES) {
                when (season) {
                    Season.SNOW, Season.BLOSSOM -> {
                        fy[i] += fs[i] * dt
                        fx[i] += Math.sin((last / 1e9 + i) * 2f).toFloat() * fs[i] * 0.4f * dt
                        if (fy[i] - fr[i] > hgt) { fy[i] = -fr[i]; fx[i] = Math.random().toFloat() * width }
                        if (fx[i] < 0f) fx[i] += width
                        if (fx[i] > width) fx[i] -= width
                    }
                    Season.CONFETTI -> {
                        fy[i] += fs[i] * dt; fx[i] += fs[i] * 0.4f * dt * (if (i % 2 == 0) 1f else -1f)
                        fy[i] += 0f
                        if (fy[i] - fr[i] > hgt) { fy[i] = -fr[i]; fx[i] = Math.random().toFloat() * width }
                        if (fx[i] < 0f) fx[i] += width
                        if (fx[i] > width) fx[i] -= width
                    }
                    Season.FIREWORKS -> {
                        if (last % 40 < 20) fy[i] += 0.2f * dt
                    }
                    Season.NONE -> {}
                }
            }
        }''', 1)

s = s.replace(
'''        if (snow) {
            if (!snowReady) seedSnow()
            val snowH = if (mode == 1) usableH else h
            for (i in 0 until FLAKES) if (fy[i] <= snowH) canvas.drawCircle(fx[i], fy[i], fr[i], snowPaint)
        }''',
'''        if (season != Season.NONE) {
            if (!snowReady) seedSnow()
            val lim = if (mode == 1) usableH else h
            val pal = intArrayOf(0xFFFF5252.toInt(), 0xFFFFD740.toInt(), 0xFF69F0AE.toInt(), 0xFF40C4FF.toInt(), 0xFFFF4081.toInt(), 0xFFE040FB.toInt())
            for (i in 0 until FLAKES) {
                if (fy[i] > lim) continue
                when (season) {
                    Season.SNOW -> canvas.drawCircle(fx[i], fy[i], fr[i], snowPaint)
                    Season.BLOSSOM -> {
                        snowPaint.color = 0xFFFFB7D5.toInt()
                        canvas.drawCircle(fx[i], fy[i], fr[i] * 0.9f, snowPaint)
                    }
                    Season.CONFETTI -> {
                        snowPaint.color = pal[i % pal.size]
                        canvas.save(); canvas.translate(fx[i], fy[i]); canvas.rotate((i * 37 + (last / 1_000_000) % 360).toFloat())
                        canvas.drawRect(-fr[i], -fr[i] * 0.5f, fr[i], fr[i] * 0.5f, snowPaint); canvas.restore()
                    }
                    Season.FIREWORKS -> {
                        val a = (140 + 115 * Math.sin((last / 2e8) + i).toFloat())
                        snowPaint.color = pal[i % pal.size]; snowPaint.alpha = a.toInt().coerceIn(0, 255)
                        canvas.drawCircle(fx[i], fy[i], fr[i] * 1.4f, snowPaint); snowPaint.alpha = 255
                    }
                    Season.NONE -> {}
                }
            }
            snowPaint.color = 0xE6FFFFFF.toInt()
        }''', 1)
open(p, "w", encoding="utf-8").write(s)
print("[UP] VisualizerView.kt: Season rendering (snow/confetti/fireworks/blossom)")
